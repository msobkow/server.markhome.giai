// Description: Java 25 JavaFX Attribute Pane implementation for GelSpread.

/*
 *	server.markhome.giai.GiKb
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	server.markhome.giai.gikb - Guided Intelligence Architecture Implementation v1.1.42 GiKB - Guided Intelligence Knowledge Base
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *	
 *	Licensed under the GNU General Public License, Version 3.0 or later with classpath exception, or under a Commercial License
 *	purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal
 *	requirements for your product and tool development plans, arrange payment using Canadian legal currency transfer facilities,
 *	and receive your customized Commercial License granting permission to extend and enhance the GNU GPL 3.0 or later licensed
 *	code base that comprises the Guided Intelligence Knowledge Base definition and implementation.
 *	
 *	In the event that you purchase a Commercial Development License, your License will be terminated if your organization distributes the application source
 *	code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or if you violate
 *	International or Canadian Legal Restrictions on Software Development and Deployment.
 *	
 *	In the event that you purchase a Commercial Distribution License, your License will be terminated if your oganization is rebranded, merged, or restructured.
 *	
 *	In the event that you purchase a Transferrable Commercial License, your License is only terminated if your organization develops or produces illegal software
 *	tools and technologies according to International Treaty Law, or Laws of the Country of Canada, in accordance with the legal restrictions on Canadian Application
 *	Source Code Development, Deployment, and Distribution.
 *	
 *	Any one of these Licenses comprises your organization's "License". You may not use these files nor derive variations of them except in compliance with the
 *	License or Commercial License applicable to the source code files in question.
 *	
 *	Samples of the Commercial License permission grants are available at the following URL.  You should also have received samples of the commercial licenses with
 *	this module of application code or configuration and driver data.
 *	
 *		https://msobkow.github.io/mark-stephen-sobkows-licenses/
 *		file:sample-giai-v1_1-ethical-development-license.txt
 *		file:sample-giai-v1_1-ethical-deployment-license.txt
 *		file:sample-giai-v1_1-ethical-distribution-license.txt
 *		file:sample-giai-v1_1-transferrable-ethical-license.txt
 *	
 *	but do not actually grant any permissions to your organization as they have not yet been negotiated for, paid for, or delivered to your organization; they are
 *	only examples of what permissions the Commercial Licenses grant.
 *	
 *	You may obtain a copy of the General Public License at:
 *	
 *		http://gnu.org/
 *	
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *	
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen Sobkow
 *	for a commercial license at mark.sobkow@gmail.com.
 *	
 *	SPDX-License-Identifier: GPL-3.0-or-later
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-development-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-deployment-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-distribution-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-transferrable-ethical-license
 */

package server.markhome.giai.v1_1.gikb.gikbjavafx;

import java.math.*;
import java.time.*;
import java.text.*;
import java.util.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.HPos;
import javafx.geometry.VPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Control;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.Priority;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.Inz;
import server.markhome.cf.javafx.*;
import server.markhome.cf.javafx.CFReferenceEditor.ICFReferenceCallback;
import org.apache.commons.codec.binaryCFCore64;
import server.markhome.giai.v1_1.gikb.gikb.*;
import server.markhome.giai.v1_1.gikb.gikbobj.*;

/**
 *	GiKbJavaFXGelSpreadAttrPane JavaFX Attribute Pane implementation
 *	for GelSpread.
 */
public class GiKbJavaFXGelSpreadAttrPane
extends CFGridPane
implements IGiKbJavaFXGelSpreadPaneCommon
{
	protected ICFFormManager cfFormManager = null;
	protected IGiKbJavaFXSchema javafxSchema = null;
	boolean javafxIsInitializing = true;

	protected class ChainInstCFLabel
		extends CFLabel
	{
		public ChainInstCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GelInstruction.AttrPane.LookupChainInst.EffLabel"));
		}
	}

	protected class CallbackChainInstChosen
	implements IGiKbJavaFXGelInstructionChosen
	{
		public CallbackChainInstChosen() {
		}

		public void choseGelInstruction( IGiKbGelInstructionObj value ) {
			if( javafxReferenceLookupChainInst != null ) {
				IGiKbGelSpreadObj cur = getJavaFXFocusAsGelSpread();
				if( cur != null ) {
					IGiKbGelSpreadEditObj editObj = (IGiKbGelSpreadEditObj)cur.getEdit();
					if( null != editObj ) {
						CFPane.PaneMode curMode = getPaneMode();
						if( ( curMode == CFPane.PaneMode.Add ) || ( curMode == CFPane.PaneMode.Edit ) ) {
							javafxReferenceLookupChainInst.setReferencedObject( value );
							editObj.setOptionalLookupChainInst( value );
						}
					}
				}
			}
		}
	}

	protected class ChainInstReferenceCallback
	implements ICFReferenceCallback
	{
		public void chose( ICFLibAnyObj value ) {
			final String S_ProcName = "chose";
			Node cont;
			IGiKbSchemaObj schemaObj = (IGiKbSchemaObj)javafxSchema.getSchema();
			IGiKbGelSpreadObj focus = getEffJavaFXFocus();
			IGiKbGelInstructionObj referencedObj = (IGiKbGelInstructionObj)javafxReferenceLookupChainInst.getReferencedObject();
			java.util.List<IGiKbGelInstructionObj> listOfGelInstruction = null;
			Collection<IGiKbGelInstructionObj> cltn = null;
			CFBorderPane form = javafxSchema.getGelInstructionFactory().newPickerForm( cfFormManager, referencedObj, null, cltn, new CallbackChainInstChosen() );
			((IGiKbJavaFXGelInstructionPaneCommon)form).setPaneMode( CFPane.PaneMode.View );
			cfFormManager.pushForm( form );
		}

		public void view( ICFLibAnyObj value ) {
			final String S_ProcName = "actionPerformed";
			IGiKbGelSpreadObj focus = getEffJavaFXFocus();
			if( focus != null ) {
				IGiKbGelInstructionObj referencedObj = (IGiKbGelInstructionObj)javafxReferenceLookupChainInst.getReferencedObject();
				CFBorderPane form = null;
				if( referencedObj != null ) {
					int classCode = referencedObj.getClassCode();
					IGiKbSchema.ClassMapEntry entry = IGiKbSchema.getClassMapByRuntimeClassCode(classCode);
					int backingClassCode = entry.getBackingClassCode();
					if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelInstruction.CLASS_CODE ) {
						form = javafxSchema.getGelInstructionFactory().newAddForm( cfFormManager, referencedObj, null, true );
						IGiKbJavaFXGelInstructionPaneCommon spec = (IGiKbJavaFXGelInstructionPaneCommon)form;
						spec.setJavaFXFocus( referencedObj );
						spec.setPaneMode( CFPane.PaneMode.View );
					}
					else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelIterator.CLASS_CODE ) {
						IGiKbGelIteratorObj obj = (IGiKbGelIteratorObj)referencedObj;
						form = javafxSchema.getGelIteratorFactory().newAddForm( cfFormManager, obj, null, true );
						IGiKbJavaFXGelIteratorPaneCommon spec = (IGiKbJavaFXGelIteratorPaneCommon)form;
						spec.setJavaFXFocus( referencedObj );
						spec.setPaneMode( CFPane.PaneMode.View );
					}
					else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelSpread.CLASS_CODE ) {
						IGiKbGelSpreadObj obj = (IGiKbGelSpreadObj)referencedObj;
						form = javafxSchema.getGelSpreadFactory().newAddForm( cfFormManager, obj, null, true );
						IGiKbJavaFXGelSpreadPaneCommon spec = (IGiKbJavaFXGelSpreadPaneCommon)form;
						spec.setJavaFXFocus( referencedObj );
						spec.setPaneMode( CFPane.PaneMode.View );
					}
					else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelPop.CLASS_CODE ) {
						IGiKbGelPopObj obj = (IGiKbGelPopObj)referencedObj;
						form = javafxSchema.getGelPopFactory().newAddForm( cfFormManager, obj, null, true );
						IGiKbJavaFXGelPopPaneCommon spec = (IGiKbJavaFXGelPopPaneCommon)form;
						spec.setJavaFXFocus( referencedObj );
						spec.setPaneMode( CFPane.PaneMode.View );
					}
					else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelPrefixLine.CLASS_CODE ) {
						IGiKbGelPrefixLineObj obj = (IGiKbGelPrefixLineObj)referencedObj;
						form = javafxSchema.getGelPrefixLineFactory().newAddForm( cfFormManager, obj, null, true );
						IGiKbJavaFXGelPrefixLinePaneCommon spec = (IGiKbJavaFXGelPrefixLinePaneCommon)form;
						spec.setJavaFXFocus( referencedObj );
						spec.setPaneMode( CFPane.PaneMode.View );
					}
					else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelReference.CLASS_CODE ) {
						IGiKbGelReferenceObj obj = (IGiKbGelReferenceObj)referencedObj;
						form = javafxSchema.getGelReferenceFactory().newAddForm( cfFormManager, obj, null, true );
						IGiKbJavaFXGelReferencePaneCommon spec = (IGiKbJavaFXGelReferencePaneCommon)form;
						spec.setJavaFXFocus( referencedObj );
						spec.setPaneMode( CFPane.PaneMode.View );
					}
					else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelCall.CLASS_CODE ) {
						IGiKbGelCallObj obj = (IGiKbGelCallObj)referencedObj;
						form = javafxSchema.getGelCallFactory().newAddForm( cfFormManager, obj, null, true );
						IGiKbJavaFXGelCallPaneCommon spec = (IGiKbJavaFXGelCallPaneCommon)form;
						spec.setJavaFXFocus( referencedObj );
						spec.setPaneMode( CFPane.PaneMode.View );
					}
					else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelSequence.CLASS_CODE ) {
						IGiKbGelSequenceObj obj = (IGiKbGelSequenceObj)referencedObj;
						form = javafxSchema.getGelSequenceFactory().newAddForm( cfFormManager, obj, null, true );
						IGiKbJavaFXGelSequencePaneCommon spec = (IGiKbJavaFXGelSequencePaneCommon)form;
						spec.setJavaFXFocus( referencedObj );
						spec.setPaneMode( CFPane.PaneMode.View );
					}
					else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelExecutable.CLASS_CODE ) {
						IGiKbGelExecutableObj obj = (IGiKbGelExecutableObj)referencedObj;
						form = javafxSchema.getGelExecutableFactory().newAddForm( cfFormManager, obj, null, true );
						IGiKbJavaFXGelExecutablePaneCommon spec = (IGiKbJavaFXGelExecutablePaneCommon)form;
						spec.setJavaFXFocus( referencedObj );
						spec.setPaneMode( CFPane.PaneMode.View );
					}
					else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelSwitch.CLASS_CODE ) {
						IGiKbGelSwitchObj obj = (IGiKbGelSwitchObj)referencedObj;
						form = javafxSchema.getGelSwitchFactory().newAddForm( cfFormManager, obj, null, true );
						IGiKbJavaFXGelSwitchPaneCommon spec = (IGiKbJavaFXGelSwitchPaneCommon)form;
						spec.setJavaFXFocus( referencedObj );
						spec.setPaneMode( CFPane.PaneMode.View );
					}
					else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelBoilerplate.CLASS_CODE ) {
						IGiKbGelBoilerplateObj obj = (IGiKbGelBoilerplateObj)referencedObj;
						form = javafxSchema.getGelBoilerplateFactory().newAddForm( cfFormManager, obj, null, true );
						IGiKbJavaFXGelBoilerplatePaneCommon spec = (IGiKbJavaFXGelBoilerplatePaneCommon)form;
						spec.setJavaFXFocus( referencedObj );
						spec.setPaneMode( CFPane.PaneMode.View );
					}
					else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelError.CLASS_CODE ) {
						IGiKbGelErrorObj obj = (IGiKbGelErrorObj)referencedObj;
						form = javafxSchema.getGelErrorFactory().newAddForm( cfFormManager, obj, null, true );
						IGiKbJavaFXGelErrorPaneCommon spec = (IGiKbJavaFXGelErrorPaneCommon)form;
						spec.setJavaFXFocus( referencedObj );
						spec.setPaneMode( CFPane.PaneMode.View );
					}
					else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelBuiltin.CLASS_CODE ) {
						IGiKbGelBuiltinObj obj = (IGiKbGelBuiltinObj)referencedObj;
						form = javafxSchema.getGelBuiltinFactory().newAddForm( cfFormManager, obj, null, true );
						IGiKbJavaFXGelBuiltinPaneCommon spec = (IGiKbJavaFXGelBuiltinPaneCommon)form;
						spec.setJavaFXFocus( referencedObj );
						spec.setPaneMode( CFPane.PaneMode.View );
					}
					else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelConstrain.CLASS_CODE ) {
						IGiKbGelConstrainObj obj = (IGiKbGelConstrainObj)referencedObj;
						form = javafxSchema.getGelConstrainFactory().newAddForm( cfFormManager, obj, null, true );
						IGiKbJavaFXGelConstrainPaneCommon spec = (IGiKbJavaFXGelConstrainPaneCommon)form;
						spec.setJavaFXFocus( referencedObj );
						spec.setPaneMode( CFPane.PaneMode.View );
					}
					else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelCounter.CLASS_CODE ) {
						IGiKbGelCounterObj obj = (IGiKbGelCounterObj)referencedObj;
						form = javafxSchema.getGelCounterFactory().newAddForm( cfFormManager, obj, null, true );
						IGiKbJavaFXGelCounterPaneCommon spec = (IGiKbJavaFXGelCounterPaneCommon)form;
						spec.setJavaFXFocus( referencedObj );
						spec.setPaneMode( CFPane.PaneMode.View );
					}
					else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelExpansion.CLASS_CODE ) {
						IGiKbGelExpansionObj obj = (IGiKbGelExpansionObj)referencedObj;
						form = javafxSchema.getGelExpansionFactory().newAddForm( cfFormManager, obj, null, true );
						IGiKbJavaFXGelExpansionPaneCommon spec = (IGiKbJavaFXGelExpansionPaneCommon)form;
						spec.setJavaFXFocus( referencedObj );
						spec.setPaneMode( CFPane.PaneMode.View );
					}
					else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelModifier.CLASS_CODE ) {
						IGiKbGelModifierObj obj = (IGiKbGelModifierObj)referencedObj;
						form = javafxSchema.getGelModifierFactory().newAddForm( cfFormManager, obj, null, true );
						IGiKbJavaFXGelModifierPaneCommon spec = (IGiKbJavaFXGelModifierPaneCommon)form;
						spec.setJavaFXFocus( referencedObj );
						spec.setPaneMode( CFPane.PaneMode.View );
					}
					else {
						throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
							S_ProcName,
							"javaFXFocus",
							focus,
							"IGiKbGelInstructionObj, IGiKbGelIteratorObj, IGiKbGelSpreadObj, IGiKbGelPopObj, IGiKbGelPrefixLineObj, IGiKbGelReferenceObj, IGiKbGelCallObj, IGiKbGelSequenceObj, IGiKbGelExecutableObj, IGiKbGelSwitchObj, IGiKbGelBoilerplateObj, IGiKbGelErrorObj, IGiKbGelBuiltinObj, IGiKbGelConstrainObj, IGiKbGelCounterObj, IGiKbGelExpansionObj, IGiKbGelModifierObj" );
					}
					cfFormManager.pushForm( form );
				}
			}
		}
	}

	protected class ChainInstCFReferenceEditor
		extends CFReferenceEditor
	{
		public ChainInstCFReferenceEditor() {
			super( new ChainInstReferenceCallback() );
			setFieldNameInzTag( "gikb.javafx.GelInstruction.AttrPane.ChainInst.EffLabel" );
		}
	}

	protected class GelInstIdCFLabel
		extends CFLabel
	{
		public GelInstIdCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GelInstruction.AttrPane.GelInstId.EffLabel"));
		}
	}

	protected class GelInstIdEditor
		extends CFInt64Editor
	{
		public GelInstIdEditor() {
			super();
			setMinValue( IGiKbGelInstruction.GELINSTID_MIN_VALUE );
			setFieldNameInzTag( "gikb.javafx.GelInstruction.AttrPane.GelInstId.EffLabel" );
		}
	}

	protected class SourceTextCFLabel
		extends CFLabel
	{
		public SourceTextCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GelInstruction.AttrPane.SourceText.EffLabel"));
		}
	}

	protected class SourceTextEditor
		extends CFTextEditor
	{
		public SourceTextEditor() {
			super();
			setMaxLen( 2000000 );
			setFieldNameInzTag( "gikb.javafx.GelInstruction.AttrPane.SourceText.EffLabel" );
			setPrefHeight( 10 * 20 );
			setMinHeight( 10 * 20 );
		}
	}

	protected class IteratorNameCFLabel
		extends CFLabel
	{
		public IteratorNameCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GelSpread.AttrPane.IteratorName.EffLabel"));
		}
	}

	protected class IteratorNameEditor
		extends CFStringEditor
	{
		public IteratorNameEditor() {
			super();
			setMaxLen( 127 );
			setFieldNameInzTag( "gikb.javafx.GelSpread.AttrPane.IteratorName.EffLabel" );
		}
	}

	protected class ExpandBetweenCFLabel
		extends CFLabel
	{
		public ExpandBetweenCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GelSpread.AttrPane.ExpandBetween.EffLabel"));
		}
	}

	protected class ExpandBetweenEditor
		extends CFStringEditor
	{
		public ExpandBetweenEditor() {
			super();
			setMaxLen( 127 );
			setFieldNameInzTag( "gikb.javafx.GelSpread.AttrPane.ExpandBetween.EffLabel" );
		}
	}

	protected class ExpandBeforeCFLabel
		extends CFLabel
	{
		public ExpandBeforeCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GelSpread.AttrPane.ExpandBefore.EffLabel"));
		}
	}

	protected class ExpandBeforeEditor
		extends CFStringEditor
	{
		public ExpandBeforeEditor() {
			super();
			setMaxLen( 127 );
			setFieldNameInzTag( "gikb.javafx.GelSpread.AttrPane.ExpandBefore.EffLabel" );
		}
	}

	protected class ExpandFirstCFLabel
		extends CFLabel
	{
		public ExpandFirstCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GelSpread.AttrPane.ExpandFirst.EffLabel"));
		}
	}

	protected class ExpandFirstEditor
		extends CFStringEditor
	{
		public ExpandFirstEditor() {
			super();
			setMaxLen( 127 );
			setFieldNameInzTag( "gikb.javafx.GelSpread.AttrPane.ExpandFirst.EffLabel" );
		}
	}

	protected class ExpandEachCFLabel
		extends CFLabel
	{
		public ExpandEachCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GelSpread.AttrPane.ExpandEach.EffLabel"));
		}
	}

	protected class ExpandEachEditor
		extends CFStringEditor
	{
		public ExpandEachEditor() {
			super();
			setMaxLen( 127 );
			setFieldNameInzTag( "gikb.javafx.GelSpread.AttrPane.ExpandEach.EffLabel" );
		}
	}

	protected class ExpandLastCFLabel
		extends CFLabel
	{
		public ExpandLastCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GelSpread.AttrPane.ExpandLast.EffLabel"));
		}
	}

	protected class ExpandLastEditor
		extends CFStringEditor
	{
		public ExpandLastEditor() {
			super();
			setMaxLen( 127 );
			setFieldNameInzTag( "gikb.javafx.GelSpread.AttrPane.ExpandLast.EffLabel" );
		}
	}

	protected class ExpandLoneCFLabel
		extends CFLabel
	{
		public ExpandLoneCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GelSpread.AttrPane.ExpandLone.EffLabel"));
		}
	}

	protected class ExpandLoneEditor
		extends CFStringEditor
	{
		public ExpandLoneEditor() {
			super();
			setMaxLen( 127 );
			setFieldNameInzTag( "gikb.javafx.GelSpread.AttrPane.ExpandLone.EffLabel" );
		}
	}

	protected class ExpandEmptyCFLabel
		extends CFLabel
	{
		public ExpandEmptyCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GelSpread.AttrPane.ExpandEmpty.EffLabel"));
		}
	}

	protected class ExpandEmptyEditor
		extends CFStringEditor
	{
		public ExpandEmptyEditor() {
			super();
			setMaxLen( 127 );
			setFieldNameInzTag( "gikb.javafx.GelSpread.AttrPane.ExpandEmpty.EffLabel" );
		}
	}

	protected class ExpandAfterCFLabel
		extends CFLabel
	{
		public ExpandAfterCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GelSpread.AttrPane.ExpandAfter.EffLabel"));
		}
	}

	protected class ExpandAfterEditor
		extends CFStringEditor
	{
		public ExpandAfterEditor() {
			super();
			setMaxLen( 127 );
			setFieldNameInzTag( "gikb.javafx.GelSpread.AttrPane.ExpandAfter.EffLabel" );
		}
	}

	protected IGiKbGelInstructionObj javafxLookupChainInstObj = null;
	protected ChainInstCFLabel javafxLabelLookupChainInst = null;
	protected ChainInstCFReferenceEditor javafxReferenceLookupChainInst = null;
	protected GelInstIdCFLabel javafxLabelGelInstId = null;
	protected GelInstIdEditor javafxEditorGelInstId = null;
	protected SourceTextCFLabel javafxLabelSourceText = null;
	protected SourceTextEditor javafxEditorSourceText = null;
	protected IteratorNameCFLabel javafxLabelIteratorName = null;
	protected IteratorNameEditor javafxEditorIteratorName = null;
	protected ExpandBetweenCFLabel javafxLabelExpandBetween = null;
	protected ExpandBetweenEditor javafxEditorExpandBetween = null;
	protected ExpandBeforeCFLabel javafxLabelExpandBefore = null;
	protected ExpandBeforeEditor javafxEditorExpandBefore = null;
	protected ExpandFirstCFLabel javafxLabelExpandFirst = null;
	protected ExpandFirstEditor javafxEditorExpandFirst = null;
	protected ExpandEachCFLabel javafxLabelExpandEach = null;
	protected ExpandEachEditor javafxEditorExpandEach = null;
	protected ExpandLastCFLabel javafxLabelExpandLast = null;
	protected ExpandLastEditor javafxEditorExpandLast = null;
	protected ExpandLoneCFLabel javafxLabelExpandLone = null;
	protected ExpandLoneEditor javafxEditorExpandLone = null;
	protected ExpandEmptyCFLabel javafxLabelExpandEmpty = null;
	protected ExpandEmptyEditor javafxEditorExpandEmpty = null;
	protected ExpandAfterCFLabel javafxLabelExpandAfter = null;
	protected ExpandAfterEditor javafxEditorExpandAfter = null;

	public GiKbJavaFXGelSpreadAttrPane( ICFFormManager formManager, IGiKbJavaFXSchema argSchema, IGiKbGelSpreadObj argFocus ) {
		super();
		Control ctrl;
		CFLabel label;
		CFReferenceEditor reference;
		final String S_ProcName = "construct-schema-focus";
		if( formManager == null ) {
			throw IYCFNullArgumentException.getService().getInstance( getClass(),
				S_ProcName,
				1,
				"formManager" );
		}
		cfFormManager = formManager;
		if( argSchema == null ) {
			throw IYCFNullArgumentException.getService().getInstance( getClass(),
				S_ProcName,
				2,
				"argSchema" );
		}
		// argFocus is optional; focus may be set later during execution as
		// conditions of the runtime change.
		javafxSchema = argSchema;
		setJavaFXFocusAsGelSpread( argFocus );
		setPadding( new Insets(5) );
		setHgap( 5 );
		setVgap( 5 );
		setAlignment( Pos.CENTER );
		ColumnConstraints column1 = new ColumnConstraints();
		column1.setPercentWidth( 100 );
		getColumnConstraints().addAll( column1 );
		int gridRow = 0;
		label = getJavaFXLabelLookupChainInst();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		reference = getJavaFXReferenceLookupChainInst();
		setHalignment( reference, HPos.LEFT );
		add( reference, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelGelInstId();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorGelInstId();
		setHalignment( ctrl, HPos.LEFT );
		add( ctrl, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelSourceText();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorSourceText();
		setHalignment( ctrl, HPos.LEFT );
		add( ctrl, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelIteratorName();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorIteratorName();
		setHalignment( ctrl, HPos.LEFT );
		add( ctrl, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelExpandBetween();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorExpandBetween();
		setHalignment( ctrl, HPos.LEFT );
		add( ctrl, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelExpandBefore();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorExpandBefore();
		setHalignment( ctrl, HPos.LEFT );
		add( ctrl, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelExpandFirst();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorExpandFirst();
		setHalignment( ctrl, HPos.LEFT );
		add( ctrl, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelExpandEach();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorExpandEach();
		setHalignment( ctrl, HPos.LEFT );
		add( ctrl, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelExpandLast();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorExpandLast();
		setHalignment( ctrl, HPos.LEFT );
		add( ctrl, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelExpandLone();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorExpandLone();
		setHalignment( ctrl, HPos.LEFT );
		add( ctrl, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelExpandEmpty();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorExpandEmpty();
		setHalignment( ctrl, HPos.LEFT );
		add( ctrl, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelExpandAfter();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorExpandAfter();
		setHalignment( ctrl, HPos.LEFT );
		add( ctrl, 0, gridRow );
		gridRow ++;

		populateFields();
		adjustComponentEnableStates();
		javafxIsInitializing = false;
	}

	public ICFFormManager getCFFormManager() {
		return( cfFormManager );
	}

	public void setCFFormManager( ICFFormManager value ) {
		final String S_ProcName = "setCFFormManager";
		if( value == null ) {
			throw IYCFNullArgumentException.getService().getInstance( getClass(),
				S_ProcName,
				1,
				"value" );
		}
		cfFormManager = value;
	}

	public IGiKbJavaFXSchema getJavaFXSchema() {
		return( javafxSchema );
	}

	public void setJavaFXFocus( ICFLibAnyObj value ) {
		final String S_ProcName = "setJavaFXFocus";
		if( ( value == null ) || ( value instanceof IGiKbGelSpreadObj ) ) {
			super.setJavaFXFocus( value );
		}
		else {
			throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
				S_ProcName,
				"value",
				value,
				"IGiKbGelSpreadObj" );
		}
		populateFields();
		adjustComponentEnableStates();
	}

	public IGiKbGelSpreadObj getJavaFXFocusAsGelSpread() {
		return( (IGiKbGelSpreadObj)getJavaFXFocus() );
	}

	public void setJavaFXFocusAsGelSpread( IGiKbGelSpreadObj value ) {
		setJavaFXFocus( value );
	}

	public IGiKbGelSpreadObj getEffJavaFXFocus() {
		IGiKbGelSpreadObj eff = (IGiKbGelSpreadObj)getJavaFXFocus();
		if( eff != null ) {
			if( null != eff.getEdit() ) {
				eff = (IGiKbGelSpreadObj)eff.getEdit();
			}
		}
		return( eff );
	}

	public IGiKbGelInstructionObj getJavaFXLookupChainInstObj() {
		return( javafxLookupChainInstObj );
	}

	public void setJavaFXLookupChainInstObj( IGiKbGelInstructionObj value ) {
		javafxLookupChainInstObj = value;
	}

	public CFLabel getJavaFXLabelLookupChainInst() {
		if( javafxLabelLookupChainInst == null ) {
			javafxLabelLookupChainInst = new ChainInstCFLabel();
		}
		return( javafxLabelLookupChainInst );
	}

	public CFReferenceEditor getJavaFXReferenceLookupChainInst() {
		if( javafxReferenceLookupChainInst == null ) {
			javafxReferenceLookupChainInst = new ChainInstCFReferenceEditor();
		}
		return( javafxReferenceLookupChainInst );
	}

	public void setJavaFXReferenceLookupChainInst( ChainInstCFReferenceEditor value ) {
		javafxReferenceLookupChainInst = value;
	}

	public GelInstIdCFLabel getJavaFXLabelGelInstId() {
		if( javafxLabelGelInstId == null ) {
			javafxLabelGelInstId = new GelInstIdCFLabel();
		}
		return( javafxLabelGelInstId );
	}

	public void setJavaFXLabelGelInstId( GelInstIdCFLabel value ) {
		javafxLabelGelInstId = value;
	}

	public GelInstIdEditor getJavaFXEditorGelInstId() {
		if( javafxEditorGelInstId == null ) {
			javafxEditorGelInstId = new GelInstIdEditor();
		}
		return( javafxEditorGelInstId );
	}

	public void setJavaFXEditorGelInstId( GelInstIdEditor value ) {
		javafxEditorGelInstId = value;
	}

	public SourceTextCFLabel getJavaFXLabelSourceText() {
		if( javafxLabelSourceText == null ) {
			javafxLabelSourceText = new SourceTextCFLabel();
		}
		return( javafxLabelSourceText );
	}

	public void setJavaFXLabelSourceText( SourceTextCFLabel value ) {
		javafxLabelSourceText = value;
	}

	public SourceTextEditor getJavaFXEditorSourceText() {
		if( javafxEditorSourceText == null ) {
			javafxEditorSourceText = new SourceTextEditor();
		}
		return( javafxEditorSourceText );
	}

	public void setJavaFXEditorSourceText( SourceTextEditor value ) {
		javafxEditorSourceText = value;
	}

	public IteratorNameCFLabel getJavaFXLabelIteratorName() {
		if( javafxLabelIteratorName == null ) {
			javafxLabelIteratorName = new IteratorNameCFLabel();
		}
		return( javafxLabelIteratorName );
	}

	public void setJavaFXLabelIteratorName( IteratorNameCFLabel value ) {
		javafxLabelIteratorName = value;
	}

	public IteratorNameEditor getJavaFXEditorIteratorName() {
		if( javafxEditorIteratorName == null ) {
			javafxEditorIteratorName = new IteratorNameEditor();
		}
		return( javafxEditorIteratorName );
	}

	public void setJavaFXEditorIteratorName( IteratorNameEditor value ) {
		javafxEditorIteratorName = value;
	}

	public ExpandBetweenCFLabel getJavaFXLabelExpandBetween() {
		if( javafxLabelExpandBetween == null ) {
			javafxLabelExpandBetween = new ExpandBetweenCFLabel();
		}
		return( javafxLabelExpandBetween );
	}

	public void setJavaFXLabelExpandBetween( ExpandBetweenCFLabel value ) {
		javafxLabelExpandBetween = value;
	}

	public ExpandBetweenEditor getJavaFXEditorExpandBetween() {
		if( javafxEditorExpandBetween == null ) {
			javafxEditorExpandBetween = new ExpandBetweenEditor();
		}
		return( javafxEditorExpandBetween );
	}

	public void setJavaFXEditorExpandBetween( ExpandBetweenEditor value ) {
		javafxEditorExpandBetween = value;
	}

	public ExpandBeforeCFLabel getJavaFXLabelExpandBefore() {
		if( javafxLabelExpandBefore == null ) {
			javafxLabelExpandBefore = new ExpandBeforeCFLabel();
		}
		return( javafxLabelExpandBefore );
	}

	public void setJavaFXLabelExpandBefore( ExpandBeforeCFLabel value ) {
		javafxLabelExpandBefore = value;
	}

	public ExpandBeforeEditor getJavaFXEditorExpandBefore() {
		if( javafxEditorExpandBefore == null ) {
			javafxEditorExpandBefore = new ExpandBeforeEditor();
		}
		return( javafxEditorExpandBefore );
	}

	public void setJavaFXEditorExpandBefore( ExpandBeforeEditor value ) {
		javafxEditorExpandBefore = value;
	}

	public ExpandFirstCFLabel getJavaFXLabelExpandFirst() {
		if( javafxLabelExpandFirst == null ) {
			javafxLabelExpandFirst = new ExpandFirstCFLabel();
		}
		return( javafxLabelExpandFirst );
	}

	public void setJavaFXLabelExpandFirst( ExpandFirstCFLabel value ) {
		javafxLabelExpandFirst = value;
	}

	public ExpandFirstEditor getJavaFXEditorExpandFirst() {
		if( javafxEditorExpandFirst == null ) {
			javafxEditorExpandFirst = new ExpandFirstEditor();
		}
		return( javafxEditorExpandFirst );
	}

	public void setJavaFXEditorExpandFirst( ExpandFirstEditor value ) {
		javafxEditorExpandFirst = value;
	}

	public ExpandEachCFLabel getJavaFXLabelExpandEach() {
		if( javafxLabelExpandEach == null ) {
			javafxLabelExpandEach = new ExpandEachCFLabel();
		}
		return( javafxLabelExpandEach );
	}

	public void setJavaFXLabelExpandEach( ExpandEachCFLabel value ) {
		javafxLabelExpandEach = value;
	}

	public ExpandEachEditor getJavaFXEditorExpandEach() {
		if( javafxEditorExpandEach == null ) {
			javafxEditorExpandEach = new ExpandEachEditor();
		}
		return( javafxEditorExpandEach );
	}

	public void setJavaFXEditorExpandEach( ExpandEachEditor value ) {
		javafxEditorExpandEach = value;
	}

	public ExpandLastCFLabel getJavaFXLabelExpandLast() {
		if( javafxLabelExpandLast == null ) {
			javafxLabelExpandLast = new ExpandLastCFLabel();
		}
		return( javafxLabelExpandLast );
	}

	public void setJavaFXLabelExpandLast( ExpandLastCFLabel value ) {
		javafxLabelExpandLast = value;
	}

	public ExpandLastEditor getJavaFXEditorExpandLast() {
		if( javafxEditorExpandLast == null ) {
			javafxEditorExpandLast = new ExpandLastEditor();
		}
		return( javafxEditorExpandLast );
	}

	public void setJavaFXEditorExpandLast( ExpandLastEditor value ) {
		javafxEditorExpandLast = value;
	}

	public ExpandLoneCFLabel getJavaFXLabelExpandLone() {
		if( javafxLabelExpandLone == null ) {
			javafxLabelExpandLone = new ExpandLoneCFLabel();
		}
		return( javafxLabelExpandLone );
	}

	public void setJavaFXLabelExpandLone( ExpandLoneCFLabel value ) {
		javafxLabelExpandLone = value;
	}

	public ExpandLoneEditor getJavaFXEditorExpandLone() {
		if( javafxEditorExpandLone == null ) {
			javafxEditorExpandLone = new ExpandLoneEditor();
		}
		return( javafxEditorExpandLone );
	}

	public void setJavaFXEditorExpandLone( ExpandLoneEditor value ) {
		javafxEditorExpandLone = value;
	}

	public ExpandEmptyCFLabel getJavaFXLabelExpandEmpty() {
		if( javafxLabelExpandEmpty == null ) {
			javafxLabelExpandEmpty = new ExpandEmptyCFLabel();
		}
		return( javafxLabelExpandEmpty );
	}

	public void setJavaFXLabelExpandEmpty( ExpandEmptyCFLabel value ) {
		javafxLabelExpandEmpty = value;
	}

	public ExpandEmptyEditor getJavaFXEditorExpandEmpty() {
		if( javafxEditorExpandEmpty == null ) {
			javafxEditorExpandEmpty = new ExpandEmptyEditor();
		}
		return( javafxEditorExpandEmpty );
	}

	public void setJavaFXEditorExpandEmpty( ExpandEmptyEditor value ) {
		javafxEditorExpandEmpty = value;
	}

	public ExpandAfterCFLabel getJavaFXLabelExpandAfter() {
		if( javafxLabelExpandAfter == null ) {
			javafxLabelExpandAfter = new ExpandAfterCFLabel();
		}
		return( javafxLabelExpandAfter );
	}

	public void setJavaFXLabelExpandAfter( ExpandAfterCFLabel value ) {
		javafxLabelExpandAfter = value;
	}

	public ExpandAfterEditor getJavaFXEditorExpandAfter() {
		if( javafxEditorExpandAfter == null ) {
			javafxEditorExpandAfter = new ExpandAfterEditor();
		}
		return( javafxEditorExpandAfter );
	}

	public void setJavaFXEditorExpandAfter( ExpandAfterEditor value ) {
		javafxEditorExpandAfter = value;
	}

	public void populateFields()
	{
		IGiKbGelSpreadObj popObj = getEffJavaFXFocus();
		if( getPaneMode() == CFPane.PaneMode.Unknown ) {
			popObj = null;
		}
		if( popObj == null ) {
			javafxLookupChainInstObj = null;
		}
		else {
			javafxLookupChainInstObj = (IGiKbGelInstructionObj)popObj.getOptionalLookupChainInst( javafxIsInitializing );
		}
		if( javafxReferenceLookupChainInst != null ) {
			javafxReferenceLookupChainInst.setReferencedObject( javafxLookupChainInstObj );
		}

		if( popObj == null ) {
			getJavaFXEditorGelInstId().setInt64Value( null );
		}
		else {
			getJavaFXEditorGelInstId().setInt64Value( popObj.getRequiredGelInstId() );
		}

		if( popObj == null ) {
			getJavaFXEditorSourceText().setTextValue( null );
		}
		else {
			getJavaFXEditorSourceText().setTextValue( popObj.getRequiredSourceText() );
		}

		if( popObj == null ) {
			getJavaFXEditorIteratorName().setStringValue( null );
		}
		else {
			getJavaFXEditorIteratorName().setStringValue( popObj.getRequiredIteratorName() );
		}

		if( popObj == null ) {
			getJavaFXEditorExpandBetween().setStringValue( null );
		}
		else {
			getJavaFXEditorExpandBetween().setStringValue( popObj.getOptionalExpandBetween() );
		}

		if( popObj == null ) {
			getJavaFXEditorExpandBefore().setStringValue( null );
		}
		else {
			getJavaFXEditorExpandBefore().setStringValue( popObj.getOptionalExpandBefore() );
		}

		if( popObj == null ) {
			getJavaFXEditorExpandFirst().setStringValue( null );
		}
		else {
			getJavaFXEditorExpandFirst().setStringValue( popObj.getOptionalExpandFirst() );
		}

		if( popObj == null ) {
			getJavaFXEditorExpandEach().setStringValue( null );
		}
		else {
			getJavaFXEditorExpandEach().setStringValue( popObj.getRequiredExpandEach() );
		}

		if( popObj == null ) {
			getJavaFXEditorExpandLast().setStringValue( null );
		}
		else {
			getJavaFXEditorExpandLast().setStringValue( popObj.getOptionalExpandLast() );
		}

		if( popObj == null ) {
			getJavaFXEditorExpandLone().setStringValue( null );
		}
		else {
			getJavaFXEditorExpandLone().setStringValue( popObj.getOptionalExpandLone() );
		}

		if( popObj == null ) {
			getJavaFXEditorExpandEmpty().setStringValue( null );
		}
		else {
			getJavaFXEditorExpandEmpty().setStringValue( popObj.getOptionalExpandEmpty() );
		}

		if( popObj == null ) {
			getJavaFXEditorExpandAfter().setStringValue( null );
		}
		else {
			getJavaFXEditorExpandAfter().setStringValue( popObj.getOptionalExpandAfter() );
		}
	}

	public void postFields()
	{
		final String S_ProcName = "postFields";
		IGiKbGelSpreadObj focus = getJavaFXFocusAsGelSpread();
		IGiKbGelSpreadEditObj editObj;
		if( focus != null ) {
			editObj = (IGiKbGelSpreadEditObj)(focus.getEdit());
		}
		else {
			editObj = null;
		}
		if( editObj == null ) {
			throw IYCFUsageException.getService().getInstance( getClass(),
				S_ProcName,
				Inz.s("cflibjavafx.common.PaneIsUnfocusedOrNotEditing"),
				Inz.x("cflibjavafx.common.PaneIsUnfocusedOrNotEditing") );
		}

		javafxLookupChainInstObj = (IGiKbGelInstructionObj)( javafxReferenceLookupChainInst.getReferencedObject() );
		editObj.setOptionalLookupChainInst( javafxLookupChainInstObj );

		if( getJavaFXEditorSourceText().getTextValue() == null ) {
			editObj.setRequiredSourceText( "" );
		}
		else {
			editObj.setRequiredSourceText( getJavaFXEditorSourceText().getTextValue() );
		}

		if( getJavaFXEditorIteratorName().getStringValue() == null ) {
			editObj.setRequiredIteratorName( "" );
		}
		else {
			editObj.setRequiredIteratorName( getJavaFXEditorIteratorName().getStringValue() );
		}

		if( ( getJavaFXEditorExpandBetween().getStringValue() != null ) && ( getJavaFXEditorExpandBetween().getStringValue().length() <= 0 ) ) {
			editObj.setOptionalExpandBetween( null );
		}
		else {
			editObj.setOptionalExpandBetween( getJavaFXEditorExpandBetween().getStringValue() );
		}

		if( ( getJavaFXEditorExpandBefore().getStringValue() != null ) && ( getJavaFXEditorExpandBefore().getStringValue().length() <= 0 ) ) {
			editObj.setOptionalExpandBefore( null );
		}
		else {
			editObj.setOptionalExpandBefore( getJavaFXEditorExpandBefore().getStringValue() );
		}

		if( ( getJavaFXEditorExpandFirst().getStringValue() != null ) && ( getJavaFXEditorExpandFirst().getStringValue().length() <= 0 ) ) {
			editObj.setOptionalExpandFirst( null );
		}
		else {
			editObj.setOptionalExpandFirst( getJavaFXEditorExpandFirst().getStringValue() );
		}

		if( getJavaFXEditorExpandEach().getStringValue() == null ) {
			editObj.setRequiredExpandEach( "" );
		}
		else {
			editObj.setRequiredExpandEach( getJavaFXEditorExpandEach().getStringValue() );
		}

		if( ( getJavaFXEditorExpandLast().getStringValue() != null ) && ( getJavaFXEditorExpandLast().getStringValue().length() <= 0 ) ) {
			editObj.setOptionalExpandLast( null );
		}
		else {
			editObj.setOptionalExpandLast( getJavaFXEditorExpandLast().getStringValue() );
		}

		if( ( getJavaFXEditorExpandLone().getStringValue() != null ) && ( getJavaFXEditorExpandLone().getStringValue().length() <= 0 ) ) {
			editObj.setOptionalExpandLone( null );
		}
		else {
			editObj.setOptionalExpandLone( getJavaFXEditorExpandLone().getStringValue() );
		}

		if( ( getJavaFXEditorExpandEmpty().getStringValue() != null ) && ( getJavaFXEditorExpandEmpty().getStringValue().length() <= 0 ) ) {
			editObj.setOptionalExpandEmpty( null );
		}
		else {
			editObj.setOptionalExpandEmpty( getJavaFXEditorExpandEmpty().getStringValue() );
		}

		if( ( getJavaFXEditorExpandAfter().getStringValue() != null ) && ( getJavaFXEditorExpandAfter().getStringValue().length() <= 0 ) ) {
			editObj.setOptionalExpandAfter( null );
		}
		else {
			editObj.setOptionalExpandAfter( getJavaFXEditorExpandAfter().getStringValue() );
		}
	}

	public void setPaneMode( CFPane.PaneMode value ) {
		final String S_ProcName = "setPaneMode";
		CFPane.PaneMode oldValue = getPaneMode();
		if( oldValue == value ) {
			return;
		}
		IGiKbGelSpreadObj focus = getJavaFXFocusAsGelSpread();
		if( ( value != CFPane.PaneMode.Unknown ) && ( value != CFPane.PaneMode.View ) ) {
			if( focus == null ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"javaFXFocus" );
			}
		}
		IGiKbGelSpreadEditObj editObj;
		if( focus != null ) {
			editObj  = (IGiKbGelSpreadEditObj)focus.getEdit();
		}
		else {
			editObj = null;
		}
		switch( value ) {
			case Unknown:
				switch( oldValue ) {
					case Unknown:
						break;
					default:
						if( editObj != null ) {
							editObj.endEdit();
							editObj = null;
						}
						break;
				}
				break;
			case Add:
				switch( oldValue ) {
					case Unknown:
					case Add:
					case View:
						if( editObj == null ) {
							if( focus != null ) {
								if( ! focus.getIsNew() ) {
									throw IYCFUsageException.getService().getInstance( getClass(),
										S_ProcName,
										Inz.x("cflibjavafx.common.MustBeNew"),
										Inz.s("cflibjavafx.common.MustBeNew") );
								}
								editObj = (IGiKbGelSpreadEditObj)focus.beginEdit();
								if( editObj == null ) {
									throw IYCFUsageException.getService().getInstance( getClass(),
										S_ProcName,
										Inz.x("cflibjavafx.common.ExpectedBeginEditToReturnNewEdition"),
										Inz.s("cflibjavafx.common.ExpectedBeginEditToReturnNewEdition") );
								}
							}
							else {
								throw IYCFNullArgumentException.getService().getInstance( getClass(),
									S_ProcName,
									0,
									"focus" );
							}
						}
						break;
					case Edit:
						throw IYCFUsageException.getService().getInstance( getClass(),
							S_ProcName,
							Inz.x("cflibjavafx.common.CannotTransitionEditToAdd"),
							Inz.s("cflibjavafx.common.CannotTransitionEditToAdd") );
					case Update:
						if( ( editObj == null ) || ( ! editObj.getIsNew() ) ) {
							throw IYCFUsageException.getService().getInstance( getClass(),
								S_ProcName,
								Inz.x("cflibjavafx.common.CannotTransitionUpdateToAdd"),
								Inz.s("cflibjavafx.common.CannotTransitionUpdateToAdd") );
						}
						break;
					case Delete:
						throw IYCFUsageException.getService().getInstance( getClass(),
							S_ProcName,
							Inz.x("cflibjavafx.common.CannotTransitionDeleteToAdd"),
							Inz.s("cflibjavafx.common.CannotTransitionDeleteToAdd") );
					default:
						throw IYCFUsageException.getService().getInstance( getClass(),
							S_ProcName,
							Inz.x("cflibjavafx.common.CannotTransitionDefaultToAdd"),
							Inz.s("cflibjavafx.common.CannotTransitionDefaultToAdd") );
				}
				break;
			case View:
				switch( oldValue ) {
					case Unknown:
						break;
					case View:
						break;
					case Edit:
						break;
					case Update:
						break;
					case Delete:
						break;
					default:
						throw IYCFUsageException.getService().getInstance( getClass(),
							S_ProcName,
							String.format(Inz.x("cflibjavafx.common.CannotTransitionOldValueToView"), oldValue),
							String.format(Inz.s("cflibjavafx.common.CannotTransitionOldValueToView"), oldValue) );
				}
				if( editObj != null ) {
					editObj.endEdit();
					editObj = null;
				}
				break;
			case Edit:
				switch( oldValue ) {
					case Unknown:
						if( editObj == null ) {
							editObj = (IGiKbGelSpreadEditObj)focus.beginEdit();
							if( editObj == null ) {
								throw IYCFUsageException.getService().getInstance( getClass(),
									S_ProcName,
									Inz.x("cflibjavafx.common.ExpectedBeginEditToReturnNewEdition"),
									Inz.s("cflibjavafx.common.ExpectedBeginEditToReturnNewEdition") );
							}
						}
						break;
					case View:
						if( editObj == null ) {
							editObj = (IGiKbGelSpreadEditObj)focus.beginEdit();
							if( editObj == null ) {
								throw IYCFUsageException.getService().getInstance( getClass(),
									S_ProcName,
									Inz.x("cflibjavafx.common.ExpectedBeginEditToReturnNewEdition"),
									Inz.s("cflibjavafx.common.ExpectedBeginEditToReturnNewEdition") );
							}
						}
						break;
					case Edit:
						if( editObj == null ) {
							editObj = (IGiKbGelSpreadEditObj)focus.beginEdit();
							if( editObj == null ) {
								throw IYCFUsageException.getService().getInstance( getClass(),
									S_ProcName,
									Inz.x("cflibjavafx.common.ExpectedBeginEditToReturnNewEdition"),
									Inz.s("cflibjavafx.common.ExpectedBeginEditToReturnNewEdition") );
							}
						}
						break;
					case Update:
						if( editObj == null ) {
							throw IYCFUsageException.getService().getInstance( getClass(),
								S_ProcName,
								String.format(Inz.x("cflibjavafx.common.CannotTransitionOldValueToEdit"), oldValue),
								String.format(Inz.s("cflibjavafx.common.CannotTransitionOldValueToEdit"), oldValue) );
						}
						break;
					default:
						throw IYCFUsageException.getService().getInstance( getClass(),
							S_ProcName,
							String.format(Inz.x("cflibjavafx.common.CannotTransitionOldValueToEdit"), oldValue),
							String.format(Inz.s("cflibjavafx.common.CannotTransitionOldValueToEdit"), oldValue) );
				}
				break;
			case Update:
				if( ( oldValue != CFPane.PaneMode.Edit ) && ( oldValue != CFPane.PaneMode.Add ) ) {
					throw IYCFUsageException.getService().getInstance( getClass(),
						S_ProcName,
						String.format(Inz.x("cflibjavafx.common.CannotTransitionOldValueToUpdate"), oldValue),
						String.format(Inz.s("cflibjavafx.common.CannotTransitionOldValueToUpdate"), oldValue) );
				}
				super.setPaneMode( value );
				if( editObj != null ) {
					postFields();
					if( editObj.getIsNew() ) {
						focus = (IGiKbGelSpreadObj)editObj.create();
						setJavaFXFocus( focus );
					}
					else {
						editObj.update();
					}
					editObj = null;
				}
				setPaneMode( CFPane.PaneMode.View );
				break;
			case Delete:
				switch( oldValue ) {
					case View:
						if( focus != null ) {
							if( editObj == null ) {
								editObj = (IGiKbGelSpreadEditObj)focus.beginEdit();
								if( editObj == null ) {
								throw IYCFUsageException.getService().getInstance( getClass(),
									S_ProcName,
									Inz.x("cflibjavafx.common.ExpectedBeginEditToReturnNewEdition"),
									Inz.s("cflibjavafx.common.ExpectedBeginEditToReturnNewEdition") );
								}
							}
						}
						break;
					case Edit:
						if( focus != null ) {
							if( editObj == null ) {
								editObj = (IGiKbGelSpreadEditObj)focus.beginEdit();
								if( editObj == null ) {
								throw IYCFUsageException.getService().getInstance( getClass(),
									S_ProcName,
									Inz.x("cflibjavafx.common.ExpectedBeginEditToReturnNewEdition"),
									Inz.s("cflibjavafx.common.ExpectedBeginEditToReturnNewEdition") );
								}
							}
						}
						break;
					case Update:
						throw IYCFUsageException.getService().getInstance( getClass(),
							S_ProcName,
							String.format(Inz.x("cflibjavafx.common.CannotTransitionOldValueToDelete"), oldValue),
							String.format(Inz.s("cflibjavafx.common.CannotTransitionOldValueToDelete"), oldValue) );
					case Delete:
						if( editObj == null ) {
							editObj = (IGiKbGelSpreadEditObj)focus.beginEdit();
							if( editObj == null ) {
								throw IYCFUsageException.getService().getInstance( getClass(),
									S_ProcName,
									Inz.x("cflibjavafx.common.ExpectedBeginEditToReturnNewEdition"),
									Inz.s("cflibjavafx.common.ExpectedBeginEditToReturnNewEdition") );
							}
						}
						break;
					default:
						throw IYCFUsageException.getService().getInstance( getClass(),
							S_ProcName,
							String.format(Inz.x("cflibjavafx.common.CannotTransitionOldValueToDelete"), oldValue),
							String.format(Inz.s("cflibjavafx.common.CannotTransitionOldValueToDelete"), oldValue) );
				}
				editObj.deleteInstance();
				editObj = null;
				setJavaFXFocus( null );
				setPaneMode( CFPane.PaneMode.Unknown );
				break;
			default:
				switch( oldValue ) {
					case Unknown:
						break;
					default:
						if( editObj != null ) {
							editObj.endEdit();
							editObj = null;
						}
						break;
				}
				break;
		}
		super.setPaneMode( value );
		populateFields();
		adjustComponentEnableStates();
	}

	public void adjustComponentEnableStates() {
		CFPane.PaneMode mode = getPaneMode();
		boolean isEditing;
		switch( mode ) {
			case Unknown:
			case View:
			case Delete:
				isEditing = false;
				break;
			case Add:
			case Edit:
			case Update:
				isEditing = true;
				break;
			default:
				isEditing = false;
				break;
		}
		if( isEditing ) {
			IGiKbGelSpreadObj focus = getJavaFXFocusAsGelSpread();
			if( focus == null ) {
				isEditing = false;
			}
			else if( null == focus.getEdit() ) {
				isEditing = false;
			}
		}
		if( javafxReferenceLookupChainInst != null ) {
			javafxReferenceLookupChainInst.setCustomDisable( ! isEditing );
		}
		if( javafxEditorGelInstId != null ) {
			javafxEditorGelInstId.setDisable( true );
		}
		if( javafxEditorSourceText != null ) {
			javafxEditorSourceText.setDisable( ! isEditing );
		}
		if( javafxEditorIteratorName != null ) {
			javafxEditorIteratorName.setDisable( ! isEditing );
		}
		if( javafxEditorExpandBetween != null ) {
			javafxEditorExpandBetween.setDisable( ! isEditing );
		}
		if( javafxEditorExpandBefore != null ) {
			javafxEditorExpandBefore.setDisable( ! isEditing );
		}
		if( javafxEditorExpandFirst != null ) {
			javafxEditorExpandFirst.setDisable( ! isEditing );
		}
		if( javafxEditorExpandEach != null ) {
			javafxEditorExpandEach.setDisable( ! isEditing );
		}
		if( javafxEditorExpandLast != null ) {
			javafxEditorExpandLast.setDisable( ! isEditing );
		}
		if( javafxEditorExpandLone != null ) {
			javafxEditorExpandLone.setDisable( ! isEditing );
		}
		if( javafxEditorExpandEmpty != null ) {
			javafxEditorExpandEmpty.setDisable( ! isEditing );
		}
		if( javafxEditorExpandAfter != null ) {
			javafxEditorExpandAfter.setDisable( ! isEditing );
		}
	}
}
