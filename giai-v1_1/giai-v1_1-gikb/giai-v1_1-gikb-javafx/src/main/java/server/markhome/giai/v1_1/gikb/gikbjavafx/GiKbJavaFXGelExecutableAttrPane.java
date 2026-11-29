// Description: Java 25 JavaFX Attribute Pane implementation for GelExecutable.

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
 *	GiKbJavaFXGelExecutableAttrPane JavaFX Attribute Pane implementation
 *	for GelExecutable.
 */
public class GiKbJavaFXGelExecutableAttrPane
extends CFGridPane
implements IGiKbJavaFXGelExecutablePaneCommon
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
				IGiKbGelExecutableObj cur = getJavaFXFocusAsGelExecutable();
				if( cur != null ) {
					IGiKbGelExecutableEditObj editObj = (IGiKbGelExecutableEditObj)cur.getEdit();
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
			IGiKbGelExecutableObj focus = getEffJavaFXFocus();
			IGiKbGelInstructionObj referencedObj = (IGiKbGelInstructionObj)javafxReferenceLookupChainInst.getReferencedObject();
			java.util.List<IGiKbGelInstructionObj> listOfGelInstruction = null;
			Collection<IGiKbGelInstructionObj> cltn = null;
			CFBorderPane form = javafxSchema.getGelInstructionFactory().newPickerForm( cfFormManager, referencedObj, null, cltn, new CallbackChainInstChosen() );
			((IGiKbJavaFXGelInstructionPaneCommon)form).setPaneMode( CFPane.PaneMode.View );
			cfFormManager.pushForm( form );
		}

		public void view( ICFLibAnyObj value ) {
			final String S_ProcName = "actionPerformed";
			IGiKbGelExecutableObj focus = getEffJavaFXFocus();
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

	protected class FirstInstCFLabel
		extends CFLabel
	{
		public FirstInstCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GelSequence.AttrPane.LookupFirstInst.EffLabel"));
		}
	}

	protected class CallbackFirstInstChosen
	implements IGiKbJavaFXGelCallChosen
	{
		public CallbackFirstInstChosen() {
		}

		public void choseGelCall( IGiKbGelCallObj value ) {
			if( javafxReferenceLookupFirstInst != null ) {
				IGiKbGelExecutableObj cur = getJavaFXFocusAsGelExecutable();
				if( cur != null ) {
					IGiKbGelExecutableEditObj editObj = (IGiKbGelExecutableEditObj)cur.getEdit();
					if( null != editObj ) {
						CFPane.PaneMode curMode = getPaneMode();
						if( ( curMode == CFPane.PaneMode.Add ) || ( curMode == CFPane.PaneMode.Edit ) ) {
							javafxReferenceLookupFirstInst.setReferencedObject( value );
							editObj.setOptionalLookupFirstInst( value );
						}
					}
				}
			}
		}
	}

	protected class FirstInstReferenceCallback
	implements ICFReferenceCallback
	{
		public void chose( ICFLibAnyObj value ) {
			final String S_ProcName = "chose";
			Node cont;
			IGiKbSchemaObj schemaObj = (IGiKbSchemaObj)javafxSchema.getSchema();
			IGiKbGelExecutableObj focus = getEffJavaFXFocus();
			IGiKbGelCallObj referencedObj = (IGiKbGelCallObj)javafxReferenceLookupFirstInst.getReferencedObject();
			java.util.List<IGiKbGelCallObj> listOfGelCall = null;
			Collection<IGiKbGelCallObj> cltn = null;
			CFBorderPane form = javafxSchema.getGelCallFactory().newPickerForm( cfFormManager, referencedObj, null, cltn, new CallbackFirstInstChosen() );
			((IGiKbJavaFXGelCallPaneCommon)form).setPaneMode( CFPane.PaneMode.View );
			cfFormManager.pushForm( form );
		}

		public void view( ICFLibAnyObj value ) {
			final String S_ProcName = "actionPerformed";
			IGiKbGelExecutableObj focus = getEffJavaFXFocus();
			if( focus != null ) {
				IGiKbGelCallObj referencedObj = (IGiKbGelCallObj)javafxReferenceLookupFirstInst.getReferencedObject();
				CFBorderPane form = null;
				if( referencedObj != null ) {
					int classCode = referencedObj.getClassCode();
					IGiKbSchema.ClassMapEntry entry = IGiKbSchema.getClassMapByRuntimeClassCode(classCode);
					int backingClassCode = entry.getBackingClassCode();
					if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelCall.CLASS_CODE ) {
						form = javafxSchema.getGelCallFactory().newAddForm( cfFormManager, referencedObj, null, true );
						IGiKbJavaFXGelCallPaneCommon spec = (IGiKbJavaFXGelCallPaneCommon)form;
						spec.setJavaFXFocus( referencedObj );
						spec.setPaneMode( CFPane.PaneMode.View );
					}
					else {
						throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
							S_ProcName,
							"javaFXFocus",
							focus,
							"IGiKbGelCallObj" );
					}
					cfFormManager.pushForm( form );
				}
			}
		}
	}

	protected class FirstInstCFReferenceEditor
		extends CFReferenceEditor
	{
		public FirstInstCFReferenceEditor() {
			super( new FirstInstReferenceCallback() );
			setFieldNameInzTag( "gikb.javafx.GelSequence.AttrPane.FirstInst.EffLabel" );
		}
	}

	protected class LastInstCFLabel
		extends CFLabel
	{
		public LastInstCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GelSequence.AttrPane.LookupLastInst.EffLabel"));
		}
	}

	protected class CallbackLastInstChosen
	implements IGiKbJavaFXGelCallChosen
	{
		public CallbackLastInstChosen() {
		}

		public void choseGelCall( IGiKbGelCallObj value ) {
			if( javafxReferenceLookupLastInst != null ) {
				IGiKbGelExecutableObj cur = getJavaFXFocusAsGelExecutable();
				if( cur != null ) {
					IGiKbGelExecutableEditObj editObj = (IGiKbGelExecutableEditObj)cur.getEdit();
					if( null != editObj ) {
						CFPane.PaneMode curMode = getPaneMode();
						if( ( curMode == CFPane.PaneMode.Add ) || ( curMode == CFPane.PaneMode.Edit ) ) {
							javafxReferenceLookupLastInst.setReferencedObject( value );
							editObj.setOptionalLookupLastInst( value );
						}
					}
				}
			}
		}
	}

	protected class LastInstReferenceCallback
	implements ICFReferenceCallback
	{
		public void chose( ICFLibAnyObj value ) {
			final String S_ProcName = "chose";
			Node cont;
			IGiKbSchemaObj schemaObj = (IGiKbSchemaObj)javafxSchema.getSchema();
			IGiKbGelExecutableObj focus = getEffJavaFXFocus();
			IGiKbGelCallObj referencedObj = (IGiKbGelCallObj)javafxReferenceLookupLastInst.getReferencedObject();
			java.util.List<IGiKbGelCallObj> listOfGelCall = null;
			Collection<IGiKbGelCallObj> cltn = null;
			CFBorderPane form = javafxSchema.getGelCallFactory().newPickerForm( cfFormManager, referencedObj, null, cltn, new CallbackLastInstChosen() );
			((IGiKbJavaFXGelCallPaneCommon)form).setPaneMode( CFPane.PaneMode.View );
			cfFormManager.pushForm( form );
		}

		public void view( ICFLibAnyObj value ) {
			final String S_ProcName = "actionPerformed";
			IGiKbGelExecutableObj focus = getEffJavaFXFocus();
			if( focus != null ) {
				IGiKbGelCallObj referencedObj = (IGiKbGelCallObj)javafxReferenceLookupLastInst.getReferencedObject();
				CFBorderPane form = null;
				if( referencedObj != null ) {
					int classCode = referencedObj.getClassCode();
					IGiKbSchema.ClassMapEntry entry = IGiKbSchema.getClassMapByRuntimeClassCode(classCode);
					int backingClassCode = entry.getBackingClassCode();
					if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelCall.CLASS_CODE ) {
						form = javafxSchema.getGelCallFactory().newAddForm( cfFormManager, referencedObj, null, true );
						IGiKbJavaFXGelCallPaneCommon spec = (IGiKbJavaFXGelCallPaneCommon)form;
						spec.setJavaFXFocus( referencedObj );
						spec.setPaneMode( CFPane.PaneMode.View );
					}
					else {
						throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
							S_ProcName,
							"javaFXFocus",
							focus,
							"IGiKbGelCallObj" );
					}
					cfFormManager.pushForm( form );
				}
			}
		}
	}

	protected class LastInstCFReferenceEditor
		extends CFReferenceEditor
	{
		public LastInstCFReferenceEditor() {
			super( new LastInstReferenceCallback() );
			setFieldNameInzTag( "gikb.javafx.GelSequence.AttrPane.LastInst.EffLabel" );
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

	protected class GenItemIdCFLabel
		extends CFLabel
	{
		public GenItemIdCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GelExecutable.AttrPane.GenItemId.EffLabel"));
		}
	}

	protected class GenItemIdEditor
		extends CFInt64Editor
	{
		public GenItemIdEditor() {
			super();
			setMinValue( IGiKbGelExecutable.GENITEMID_MIN_VALUE );
			setMaxValue( IGiKbGelExecutable.GENITEMID_MAX_VALUE );
			setFieldNameInzTag( "gikb.javafx.GelExecutable.AttrPane.GenItemId.EffLabel" );
		}
	}

	protected IGiKbGelInstructionObj javafxLookupChainInstObj = null;
	protected ChainInstCFLabel javafxLabelLookupChainInst = null;
	protected ChainInstCFReferenceEditor javafxReferenceLookupChainInst = null;
	protected IGiKbGelCallObj javafxLookupFirstInstObj = null;
	protected FirstInstCFLabel javafxLabelLookupFirstInst = null;
	protected FirstInstCFReferenceEditor javafxReferenceLookupFirstInst = null;
	protected IGiKbGelCallObj javafxLookupLastInstObj = null;
	protected LastInstCFLabel javafxLabelLookupLastInst = null;
	protected LastInstCFReferenceEditor javafxReferenceLookupLastInst = null;
	protected GelInstIdCFLabel javafxLabelGelInstId = null;
	protected GelInstIdEditor javafxEditorGelInstId = null;
	protected SourceTextCFLabel javafxLabelSourceText = null;
	protected SourceTextEditor javafxEditorSourceText = null;
	protected GenItemIdCFLabel javafxLabelGenItemId = null;
	protected GenItemIdEditor javafxEditorGenItemId = null;

	public GiKbJavaFXGelExecutableAttrPane( ICFFormManager formManager, IGiKbJavaFXSchema argSchema, IGiKbGelExecutableObj argFocus ) {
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
		setJavaFXFocusAsGelExecutable( argFocus );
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

		label = getJavaFXLabelLookupFirstInst();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		reference = getJavaFXReferenceLookupFirstInst();
		setHalignment( reference, HPos.LEFT );
		add( reference, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelLookupLastInst();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		reference = getJavaFXReferenceLookupLastInst();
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

		label = getJavaFXLabelGenItemId();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorGenItemId();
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
		if( ( value == null ) || ( value instanceof IGiKbGelExecutableObj ) ) {
			super.setJavaFXFocus( value );
		}
		else {
			throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
				S_ProcName,
				"value",
				value,
				"IGiKbGelExecutableObj" );
		}
		populateFields();
		adjustComponentEnableStates();
	}

	public IGiKbGelExecutableObj getJavaFXFocusAsGelExecutable() {
		return( (IGiKbGelExecutableObj)getJavaFXFocus() );
	}

	public void setJavaFXFocusAsGelExecutable( IGiKbGelExecutableObj value ) {
		setJavaFXFocus( value );
	}

	public IGiKbGelExecutableObj getEffJavaFXFocus() {
		IGiKbGelExecutableObj eff = (IGiKbGelExecutableObj)getJavaFXFocus();
		if( eff != null ) {
			if( null != eff.getEdit() ) {
				eff = (IGiKbGelExecutableObj)eff.getEdit();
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

	public IGiKbGelCallObj getJavaFXLookupFirstInstObj() {
		return( javafxLookupFirstInstObj );
	}

	public void setJavaFXLookupFirstInstObj( IGiKbGelCallObj value ) {
		javafxLookupFirstInstObj = value;
	}

	public CFLabel getJavaFXLabelLookupFirstInst() {
		if( javafxLabelLookupFirstInst == null ) {
			javafxLabelLookupFirstInst = new FirstInstCFLabel();
		}
		return( javafxLabelLookupFirstInst );
	}

	public CFReferenceEditor getJavaFXReferenceLookupFirstInst() {
		if( javafxReferenceLookupFirstInst == null ) {
			javafxReferenceLookupFirstInst = new FirstInstCFReferenceEditor();
		}
		return( javafxReferenceLookupFirstInst );
	}

	public void setJavaFXReferenceLookupFirstInst( FirstInstCFReferenceEditor value ) {
		javafxReferenceLookupFirstInst = value;
	}

	public IGiKbGelCallObj getJavaFXLookupLastInstObj() {
		return( javafxLookupLastInstObj );
	}

	public void setJavaFXLookupLastInstObj( IGiKbGelCallObj value ) {
		javafxLookupLastInstObj = value;
	}

	public CFLabel getJavaFXLabelLookupLastInst() {
		if( javafxLabelLookupLastInst == null ) {
			javafxLabelLookupLastInst = new LastInstCFLabel();
		}
		return( javafxLabelLookupLastInst );
	}

	public CFReferenceEditor getJavaFXReferenceLookupLastInst() {
		if( javafxReferenceLookupLastInst == null ) {
			javafxReferenceLookupLastInst = new LastInstCFReferenceEditor();
		}
		return( javafxReferenceLookupLastInst );
	}

	public void setJavaFXReferenceLookupLastInst( LastInstCFReferenceEditor value ) {
		javafxReferenceLookupLastInst = value;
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

	public GenItemIdCFLabel getJavaFXLabelGenItemId() {
		if( javafxLabelGenItemId == null ) {
			javafxLabelGenItemId = new GenItemIdCFLabel();
		}
		return( javafxLabelGenItemId );
	}

	public void setJavaFXLabelGenItemId( GenItemIdCFLabel value ) {
		javafxLabelGenItemId = value;
	}

	public GenItemIdEditor getJavaFXEditorGenItemId() {
		if( javafxEditorGenItemId == null ) {
			javafxEditorGenItemId = new GenItemIdEditor();
		}
		return( javafxEditorGenItemId );
	}

	public void setJavaFXEditorGenItemId( GenItemIdEditor value ) {
		javafxEditorGenItemId = value;
	}

	public void populateFields()
	{
		IGiKbGelExecutableObj popObj = getEffJavaFXFocus();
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
			javafxLookupFirstInstObj = null;
		}
		else {
			javafxLookupFirstInstObj = (IGiKbGelCallObj)popObj.getOptionalLookupFirstInst( javafxIsInitializing );
		}
		if( javafxReferenceLookupFirstInst != null ) {
			javafxReferenceLookupFirstInst.setReferencedObject( javafxLookupFirstInstObj );
		}

		if( popObj == null ) {
			javafxLookupLastInstObj = null;
		}
		else {
			javafxLookupLastInstObj = (IGiKbGelCallObj)popObj.getOptionalLookupLastInst( javafxIsInitializing );
		}
		if( javafxReferenceLookupLastInst != null ) {
			javafxReferenceLookupLastInst.setReferencedObject( javafxLookupLastInstObj );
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
			getJavaFXEditorGenItemId().setInt64Value( null );
		}
		else {
			getJavaFXEditorGenItemId().setInt64Value( popObj.getRequiredGenItemId() );
		}
	}

	public void postFields()
	{
		final String S_ProcName = "postFields";
		IGiKbGelExecutableObj focus = getJavaFXFocusAsGelExecutable();
		IGiKbGelExecutableEditObj editObj;
		if( focus != null ) {
			editObj = (IGiKbGelExecutableEditObj)(focus.getEdit());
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

		javafxLookupFirstInstObj = (IGiKbGelCallObj)( javafxReferenceLookupFirstInst.getReferencedObject() );
		editObj.setOptionalLookupFirstInst( javafxLookupFirstInstObj );

		javafxLookupLastInstObj = (IGiKbGelCallObj)( javafxReferenceLookupLastInst.getReferencedObject() );
		editObj.setOptionalLookupLastInst( javafxLookupLastInstObj );

		if( getJavaFXEditorSourceText().getTextValue() == null ) {
			editObj.setRequiredSourceText( "" );
		}
		else {
			editObj.setRequiredSourceText( getJavaFXEditorSourceText().getTextValue() );
		}

		editObj.setRequiredGenItemId( getJavaFXEditorGenItemId().getInt64Value() );
	}

	public void setPaneMode( CFPane.PaneMode value ) {
		final String S_ProcName = "setPaneMode";
		CFPane.PaneMode oldValue = getPaneMode();
		if( oldValue == value ) {
			return;
		}
		IGiKbGelExecutableObj focus = getJavaFXFocusAsGelExecutable();
		if( ( value != CFPane.PaneMode.Unknown ) && ( value != CFPane.PaneMode.View ) ) {
			if( focus == null ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"javaFXFocus" );
			}
		}
		IGiKbGelExecutableEditObj editObj;
		if( focus != null ) {
			editObj  = (IGiKbGelExecutableEditObj)focus.getEdit();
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
								editObj = (IGiKbGelExecutableEditObj)focus.beginEdit();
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
							editObj = (IGiKbGelExecutableEditObj)focus.beginEdit();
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
							editObj = (IGiKbGelExecutableEditObj)focus.beginEdit();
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
							editObj = (IGiKbGelExecutableEditObj)focus.beginEdit();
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
						focus = (IGiKbGelExecutableObj)editObj.create();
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
								editObj = (IGiKbGelExecutableEditObj)focus.beginEdit();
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
								editObj = (IGiKbGelExecutableEditObj)focus.beginEdit();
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
							editObj = (IGiKbGelExecutableEditObj)focus.beginEdit();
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
			IGiKbGelExecutableObj focus = getJavaFXFocusAsGelExecutable();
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
		if( javafxReferenceLookupFirstInst != null ) {
			javafxReferenceLookupFirstInst.setCustomDisable( ! isEditing );
		}
		if( javafxReferenceLookupLastInst != null ) {
			javafxReferenceLookupLastInst.setCustomDisable( ! isEditing );
		}
		if( javafxEditorGelInstId != null ) {
			javafxEditorGelInstId.setDisable( true );
		}
		if( javafxEditorSourceText != null ) {
			javafxEditorSourceText.setDisable( ! isEditing );
		}
		if( javafxEditorGenItemId != null ) {
			javafxEditorGenItemId.setDisable( ! isEditing );
		}
	}
}
