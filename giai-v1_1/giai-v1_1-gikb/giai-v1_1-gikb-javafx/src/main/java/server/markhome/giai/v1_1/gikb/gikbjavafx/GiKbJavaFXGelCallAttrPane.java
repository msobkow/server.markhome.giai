// Description: Java 25 JavaFX Attribute Pane implementation for GelCall.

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
 *	GiKbJavaFXGelCallAttrPane JavaFX Attribute Pane implementation
 *	for GelCall.
 */
public class GiKbJavaFXGelCallAttrPane
extends CFGridPane
implements IGiKbJavaFXGelCallPaneCommon
{
	protected ICFFormManager cfFormManager = null;
	protected IGiKbJavaFXSchema javafxSchema = null;
	boolean javafxIsInitializing = true;

	protected class SeqInstCFLabel
		extends CFLabel
	{
		public SeqInstCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GelCall.AttrPane.ParentSeqInst.EffLabel"));
		}
	}

	protected class CallbackSeqInstChosen
	implements IGiKbJavaFXGelSequenceChosen
	{
		public CallbackSeqInstChosen() {
		}

		public void choseGelSequence( IGiKbGelSequenceObj value ) {
			if( javafxReferenceParentSeqInst != null ) {
				IGiKbGelCallObj cur = getJavaFXFocusAsGelCall();
				if( cur != null ) {
					IGiKbGelCallEditObj editObj = (IGiKbGelCallEditObj)cur.getEdit();
					if( null != editObj ) {
						CFPane.PaneMode curMode = getPaneMode();
						if( ( curMode == CFPane.PaneMode.Add ) || ( curMode == CFPane.PaneMode.Edit ) ) {
							javafxReferenceParentSeqInst.setReferencedObject( value );
							editObj.setOptionalParentSeqInst( value );
						}
					}
				}
			}
		}
	}

	protected class SeqInstReferenceCallback
	implements ICFReferenceCallback
	{
		public void chose( ICFLibAnyObj value ) {
			final String S_ProcName = "chose";
			Node cont;
			IGiKbSchemaObj schemaObj = (IGiKbSchemaObj)javafxSchema.getSchema();
			IGiKbGelCallObj focus = getEffJavaFXFocus();
			IGiKbGelSequenceObj referencedObj = (IGiKbGelSequenceObj)javafxReferenceParentSeqInst.getReferencedObject();
			java.util.List<IGiKbGelSequenceObj> listOfGelSequence = null;
			Collection<IGiKbGelSequenceObj> cltn = null;
			CFBorderPane form = javafxSchema.getGelSequenceFactory().newPickerForm( cfFormManager, referencedObj, null, cltn, new CallbackSeqInstChosen() );
			((IGiKbJavaFXGelSequencePaneCommon)form).setPaneMode( CFPane.PaneMode.View );
			cfFormManager.pushForm( form );
		}

		public void view( ICFLibAnyObj value ) {
			final String S_ProcName = "actionPerformed";
			IGiKbGelCallObj focus = getEffJavaFXFocus();
			if( focus != null ) {
				IGiKbGelSequenceObj referencedObj = (IGiKbGelSequenceObj)javafxReferenceParentSeqInst.getReferencedObject();
				CFBorderPane form = null;
				if( referencedObj != null ) {
					int classCode = referencedObj.getClassCode();
					IGiKbSchema.ClassMapEntry entry = IGiKbSchema.getClassMapByRuntimeClassCode(classCode);
					int backingClassCode = entry.getBackingClassCode();
					if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelSequence.CLASS_CODE ) {
						form = javafxSchema.getGelSequenceFactory().newAddForm( cfFormManager, referencedObj, null, true );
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
					else {
						throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
							S_ProcName,
							"javaFXFocus",
							focus,
							"IGiKbGelSequenceObj, IGiKbGelExecutableObj" );
					}
					cfFormManager.pushForm( form );
				}
			}
		}
	}

	protected class SeqInstCFReferenceEditor
		extends CFReferenceEditor
	{
		public SeqInstCFReferenceEditor() {
			super( new SeqInstReferenceCallback() );
			setFieldNameInzTag( "gikb.javafx.GelCall.AttrPane.SeqInst.EffLabel" );
		}
	}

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
				IGiKbGelCallObj cur = getJavaFXFocusAsGelCall();
				if( cur != null ) {
					IGiKbGelCallEditObj editObj = (IGiKbGelCallEditObj)cur.getEdit();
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
			IGiKbGelCallObj focus = getEffJavaFXFocus();
			IGiKbGelInstructionObj referencedObj = (IGiKbGelInstructionObj)javafxReferenceLookupChainInst.getReferencedObject();
			java.util.List<IGiKbGelInstructionObj> listOfGelInstruction = null;
			Collection<IGiKbGelInstructionObj> cltn = null;
			CFBorderPane form = javafxSchema.getGelInstructionFactory().newPickerForm( cfFormManager, referencedObj, null, cltn, new CallbackChainInstChosen() );
			((IGiKbJavaFXGelInstructionPaneCommon)form).setPaneMode( CFPane.PaneMode.View );
			cfFormManager.pushForm( form );
		}

		public void view( ICFLibAnyObj value ) {
			final String S_ProcName = "actionPerformed";
			IGiKbGelCallObj focus = getEffJavaFXFocus();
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

	protected class CallInstCFLabel
		extends CFLabel
	{
		public CallInstCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GelCall.AttrPane.LookupCallInst.EffLabel"));
		}
	}

	protected class CallbackCallInstChosen
	implements IGiKbJavaFXGelInstructionChosen
	{
		public CallbackCallInstChosen() {
		}

		public void choseGelInstruction( IGiKbGelInstructionObj value ) {
			if( javafxReferenceLookupCallInst != null ) {
				IGiKbGelCallObj cur = getJavaFXFocusAsGelCall();
				if( cur != null ) {
					IGiKbGelCallEditObj editObj = (IGiKbGelCallEditObj)cur.getEdit();
					if( null != editObj ) {
						CFPane.PaneMode curMode = getPaneMode();
						if( ( curMode == CFPane.PaneMode.Add ) || ( curMode == CFPane.PaneMode.Edit ) ) {
							javafxReferenceLookupCallInst.setReferencedObject( value );
							editObj.setOptionalLookupCallInst( value );
						}
					}
				}
			}
		}
	}

	protected class CallInstReferenceCallback
	implements ICFReferenceCallback
	{
		public void chose( ICFLibAnyObj value ) {
			final String S_ProcName = "chose";
			Node cont;
			IGiKbSchemaObj schemaObj = (IGiKbSchemaObj)javafxSchema.getSchema();
			IGiKbGelCallObj focus = getEffJavaFXFocus();
			IGiKbGelInstructionObj referencedObj = (IGiKbGelInstructionObj)javafxReferenceLookupCallInst.getReferencedObject();
			java.util.List<IGiKbGelInstructionObj> listOfGelInstruction = null;
			Collection<IGiKbGelInstructionObj> cltn = null;
			CFBorderPane form = javafxSchema.getGelInstructionFactory().newPickerForm( cfFormManager, referencedObj, null, cltn, new CallbackCallInstChosen() );
			((IGiKbJavaFXGelInstructionPaneCommon)form).setPaneMode( CFPane.PaneMode.View );
			cfFormManager.pushForm( form );
		}

		public void view( ICFLibAnyObj value ) {
			final String S_ProcName = "actionPerformed";
			IGiKbGelCallObj focus = getEffJavaFXFocus();
			if( focus != null ) {
				IGiKbGelInstructionObj referencedObj = (IGiKbGelInstructionObj)javafxReferenceLookupCallInst.getReferencedObject();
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

	protected class CallInstCFReferenceEditor
		extends CFReferenceEditor
	{
		public CallInstCFReferenceEditor() {
			super( new CallInstReferenceCallback() );
			setFieldNameInzTag( "gikb.javafx.GelCall.AttrPane.CallInst.EffLabel" );
		}
	}

	protected class PrevInstCFLabel
		extends CFLabel
	{
		public PrevInstCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GelCall.AttrPane.LookupPrevInst.EffLabel"));
		}
	}

	protected class CallbackPrevInstChosen
	implements IGiKbJavaFXGelCallChosen
	{
		public CallbackPrevInstChosen() {
		}

		public void choseGelCall( IGiKbGelCallObj value ) {
			if( javafxReferenceLookupPrevInst != null ) {
				IGiKbGelCallObj cur = getJavaFXFocusAsGelCall();
				if( cur != null ) {
					IGiKbGelCallEditObj editObj = (IGiKbGelCallEditObj)cur.getEdit();
					if( null != editObj ) {
						CFPane.PaneMode curMode = getPaneMode();
						if( ( curMode == CFPane.PaneMode.Add ) || ( curMode == CFPane.PaneMode.Edit ) ) {
							javafxReferenceLookupPrevInst.setReferencedObject( value );
							editObj.setOptionalLookupPrevInst( value );
						}
					}
				}
			}
		}
	}

	protected class PrevInstReferenceCallback
	implements ICFReferenceCallback
	{
		public void chose( ICFLibAnyObj value ) {
			final String S_ProcName = "chose";
			Node cont;
			IGiKbSchemaObj schemaObj = (IGiKbSchemaObj)javafxSchema.getSchema();
			IGiKbGelCallObj focus = getEffJavaFXFocus();
			IGiKbGelCallObj referencedObj = (IGiKbGelCallObj)javafxReferenceLookupPrevInst.getReferencedObject();
			java.util.List<IGiKbGelCallObj> listOfGelCall = null;
			Collection<IGiKbGelCallObj> cltn = null;
			CFBorderPane form = javafxSchema.getGelCallFactory().newPickerForm( cfFormManager, referencedObj, null, cltn, new CallbackPrevInstChosen() );
			((IGiKbJavaFXGelCallPaneCommon)form).setPaneMode( CFPane.PaneMode.View );
			cfFormManager.pushForm( form );
		}

		public void view( ICFLibAnyObj value ) {
			final String S_ProcName = "actionPerformed";
			IGiKbGelCallObj focus = getEffJavaFXFocus();
			if( focus != null ) {
				IGiKbGelCallObj referencedObj = (IGiKbGelCallObj)javafxReferenceLookupPrevInst.getReferencedObject();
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

	protected class PrevInstCFReferenceEditor
		extends CFReferenceEditor
	{
		public PrevInstCFReferenceEditor() {
			super( new PrevInstReferenceCallback() );
			setFieldNameInzTag( "gikb.javafx.GelCall.AttrPane.PrevInst.EffLabel" );
		}
	}

	protected class NextInstCFLabel
		extends CFLabel
	{
		public NextInstCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GelCall.AttrPane.LookupNextInst.EffLabel"));
		}
	}

	protected class CallbackNextInstChosen
	implements IGiKbJavaFXGelCallChosen
	{
		public CallbackNextInstChosen() {
		}

		public void choseGelCall( IGiKbGelCallObj value ) {
			if( javafxReferenceLookupNextInst != null ) {
				IGiKbGelCallObj cur = getJavaFXFocusAsGelCall();
				if( cur != null ) {
					IGiKbGelCallEditObj editObj = (IGiKbGelCallEditObj)cur.getEdit();
					if( null != editObj ) {
						CFPane.PaneMode curMode = getPaneMode();
						if( ( curMode == CFPane.PaneMode.Add ) || ( curMode == CFPane.PaneMode.Edit ) ) {
							javafxReferenceLookupNextInst.setReferencedObject( value );
							editObj.setOptionalLookupNextInst( value );
						}
					}
				}
			}
		}
	}

	protected class NextInstReferenceCallback
	implements ICFReferenceCallback
	{
		public void chose( ICFLibAnyObj value ) {
			final String S_ProcName = "chose";
			Node cont;
			IGiKbSchemaObj schemaObj = (IGiKbSchemaObj)javafxSchema.getSchema();
			IGiKbGelCallObj focus = getEffJavaFXFocus();
			IGiKbGelCallObj referencedObj = (IGiKbGelCallObj)javafxReferenceLookupNextInst.getReferencedObject();
			java.util.List<IGiKbGelCallObj> listOfGelCall = null;
			Collection<IGiKbGelCallObj> cltn = null;
			CFBorderPane form = javafxSchema.getGelCallFactory().newPickerForm( cfFormManager, referencedObj, null, cltn, new CallbackNextInstChosen() );
			((IGiKbJavaFXGelCallPaneCommon)form).setPaneMode( CFPane.PaneMode.View );
			cfFormManager.pushForm( form );
		}

		public void view( ICFLibAnyObj value ) {
			final String S_ProcName = "actionPerformed";
			IGiKbGelCallObj focus = getEffJavaFXFocus();
			if( focus != null ) {
				IGiKbGelCallObj referencedObj = (IGiKbGelCallObj)javafxReferenceLookupNextInst.getReferencedObject();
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

	protected class NextInstCFReferenceEditor
		extends CFReferenceEditor
	{
		public NextInstCFReferenceEditor() {
			super( new NextInstReferenceCallback() );
			setFieldNameInzTag( "gikb.javafx.GelCall.AttrPane.NextInst.EffLabel" );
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

	protected IGiKbGelSequenceObj javafxParentSeqInstObj = null;
	protected SeqInstCFLabel javafxLabelParentSeqInst = null;
	protected SeqInstCFReferenceEditor javafxReferenceParentSeqInst = null;
	protected IGiKbGelInstructionObj javafxLookupChainInstObj = null;
	protected ChainInstCFLabel javafxLabelLookupChainInst = null;
	protected ChainInstCFReferenceEditor javafxReferenceLookupChainInst = null;
	protected IGiKbGelInstructionObj javafxLookupCallInstObj = null;
	protected CallInstCFLabel javafxLabelLookupCallInst = null;
	protected CallInstCFReferenceEditor javafxReferenceLookupCallInst = null;
	protected IGiKbGelCallObj javafxLookupPrevInstObj = null;
	protected PrevInstCFLabel javafxLabelLookupPrevInst = null;
	protected PrevInstCFReferenceEditor javafxReferenceLookupPrevInst = null;
	protected IGiKbGelCallObj javafxLookupNextInstObj = null;
	protected NextInstCFLabel javafxLabelLookupNextInst = null;
	protected NextInstCFReferenceEditor javafxReferenceLookupNextInst = null;
	protected GelInstIdCFLabel javafxLabelGelInstId = null;
	protected GelInstIdEditor javafxEditorGelInstId = null;
	protected SourceTextCFLabel javafxLabelSourceText = null;
	protected SourceTextEditor javafxEditorSourceText = null;

	public GiKbJavaFXGelCallAttrPane( ICFFormManager formManager, IGiKbJavaFXSchema argSchema, IGiKbGelCallObj argFocus ) {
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
		setJavaFXFocusAsGelCall( argFocus );
		setPadding( new Insets(5) );
		setHgap( 5 );
		setVgap( 5 );
		setAlignment( Pos.CENTER );
		ColumnConstraints column1 = new ColumnConstraints();
		column1.setPercentWidth( 100 );
		getColumnConstraints().addAll( column1 );
		int gridRow = 0;
		label = getJavaFXLabelParentSeqInst();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		reference = getJavaFXReferenceParentSeqInst();
		setHalignment( reference, HPos.LEFT );
		add( reference, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelLookupChainInst();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		reference = getJavaFXReferenceLookupChainInst();
		setHalignment( reference, HPos.LEFT );
		add( reference, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelLookupCallInst();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		reference = getJavaFXReferenceLookupCallInst();
		setHalignment( reference, HPos.LEFT );
		add( reference, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelLookupPrevInst();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		reference = getJavaFXReferenceLookupPrevInst();
		setHalignment( reference, HPos.LEFT );
		add( reference, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelLookupNextInst();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		reference = getJavaFXReferenceLookupNextInst();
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
		if( ( value == null ) || ( value instanceof IGiKbGelCallObj ) ) {
			super.setJavaFXFocus( value );
		}
		else {
			throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
				S_ProcName,
				"value",
				value,
				"IGiKbGelCallObj" );
		}
		populateFields();
		adjustComponentEnableStates();
	}

	public IGiKbGelCallObj getJavaFXFocusAsGelCall() {
		return( (IGiKbGelCallObj)getJavaFXFocus() );
	}

	public void setJavaFXFocusAsGelCall( IGiKbGelCallObj value ) {
		setJavaFXFocus( value );
	}

	public IGiKbGelCallObj getEffJavaFXFocus() {
		IGiKbGelCallObj eff = (IGiKbGelCallObj)getJavaFXFocus();
		if( eff != null ) {
			if( null != eff.getEdit() ) {
				eff = (IGiKbGelCallObj)eff.getEdit();
			}
		}
		return( eff );
	}

	public IGiKbGelSequenceObj getJavaFXParentSeqInstObj() {
		return( javafxParentSeqInstObj );
	}

	public void setJavaFXParentSeqInstObj( IGiKbGelSequenceObj value ) {
		javafxParentSeqInstObj = value;
	}

	public CFLabel getJavaFXLabelParentSeqInst() {
		if( javafxLabelParentSeqInst == null ) {
			javafxLabelParentSeqInst = new SeqInstCFLabel();
		}
		return( javafxLabelParentSeqInst );
	}

	public CFReferenceEditor getJavaFXReferenceParentSeqInst() {
		if( javafxReferenceParentSeqInst == null ) {
			javafxReferenceParentSeqInst = new SeqInstCFReferenceEditor();
		}
		return( javafxReferenceParentSeqInst );
	}

	public void setJavaFXReferenceParentSeqInst( SeqInstCFReferenceEditor value ) {
		javafxReferenceParentSeqInst = value;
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

	public IGiKbGelInstructionObj getJavaFXLookupCallInstObj() {
		return( javafxLookupCallInstObj );
	}

	public void setJavaFXLookupCallInstObj( IGiKbGelInstructionObj value ) {
		javafxLookupCallInstObj = value;
	}

	public CFLabel getJavaFXLabelLookupCallInst() {
		if( javafxLabelLookupCallInst == null ) {
			javafxLabelLookupCallInst = new CallInstCFLabel();
		}
		return( javafxLabelLookupCallInst );
	}

	public CFReferenceEditor getJavaFXReferenceLookupCallInst() {
		if( javafxReferenceLookupCallInst == null ) {
			javafxReferenceLookupCallInst = new CallInstCFReferenceEditor();
		}
		return( javafxReferenceLookupCallInst );
	}

	public void setJavaFXReferenceLookupCallInst( CallInstCFReferenceEditor value ) {
		javafxReferenceLookupCallInst = value;
	}

	public IGiKbGelCallObj getJavaFXLookupPrevInstObj() {
		return( javafxLookupPrevInstObj );
	}

	public void setJavaFXLookupPrevInstObj( IGiKbGelCallObj value ) {
		javafxLookupPrevInstObj = value;
	}

	public CFLabel getJavaFXLabelLookupPrevInst() {
		if( javafxLabelLookupPrevInst == null ) {
			javafxLabelLookupPrevInst = new PrevInstCFLabel();
		}
		return( javafxLabelLookupPrevInst );
	}

	public CFReferenceEditor getJavaFXReferenceLookupPrevInst() {
		if( javafxReferenceLookupPrevInst == null ) {
			javafxReferenceLookupPrevInst = new PrevInstCFReferenceEditor();
		}
		return( javafxReferenceLookupPrevInst );
	}

	public void setJavaFXReferenceLookupPrevInst( PrevInstCFReferenceEditor value ) {
		javafxReferenceLookupPrevInst = value;
	}

	public IGiKbGelCallObj getJavaFXLookupNextInstObj() {
		return( javafxLookupNextInstObj );
	}

	public void setJavaFXLookupNextInstObj( IGiKbGelCallObj value ) {
		javafxLookupNextInstObj = value;
	}

	public CFLabel getJavaFXLabelLookupNextInst() {
		if( javafxLabelLookupNextInst == null ) {
			javafxLabelLookupNextInst = new NextInstCFLabel();
		}
		return( javafxLabelLookupNextInst );
	}

	public CFReferenceEditor getJavaFXReferenceLookupNextInst() {
		if( javafxReferenceLookupNextInst == null ) {
			javafxReferenceLookupNextInst = new NextInstCFReferenceEditor();
		}
		return( javafxReferenceLookupNextInst );
	}

	public void setJavaFXReferenceLookupNextInst( NextInstCFReferenceEditor value ) {
		javafxReferenceLookupNextInst = value;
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

	public void populateFields()
	{
		IGiKbGelCallObj popObj = getEffJavaFXFocus();
		if( getPaneMode() == CFPane.PaneMode.Unknown ) {
			popObj = null;
		}
		if( popObj == null ) {
			javafxParentSeqInstObj = null;
		}
		else {
			javafxParentSeqInstObj = (IGiKbGelSequenceObj)popObj.getOptionalParentSeqInst( javafxIsInitializing );
		}
		if( javafxReferenceParentSeqInst != null ) {
			javafxReferenceParentSeqInst.setReferencedObject( javafxParentSeqInstObj );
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
			javafxLookupCallInstObj = null;
		}
		else {
			javafxLookupCallInstObj = (IGiKbGelInstructionObj)popObj.getOptionalLookupCallInst( javafxIsInitializing );
		}
		if( javafxReferenceLookupCallInst != null ) {
			javafxReferenceLookupCallInst.setReferencedObject( javafxLookupCallInstObj );
		}

		if( popObj == null ) {
			javafxLookupPrevInstObj = null;
		}
		else {
			javafxLookupPrevInstObj = (IGiKbGelCallObj)popObj.getOptionalLookupPrevInst( javafxIsInitializing );
		}
		if( javafxReferenceLookupPrevInst != null ) {
			javafxReferenceLookupPrevInst.setReferencedObject( javafxLookupPrevInstObj );
		}

		if( popObj == null ) {
			javafxLookupNextInstObj = null;
		}
		else {
			javafxLookupNextInstObj = (IGiKbGelCallObj)popObj.getOptionalLookupNextInst( javafxIsInitializing );
		}
		if( javafxReferenceLookupNextInst != null ) {
			javafxReferenceLookupNextInst.setReferencedObject( javafxLookupNextInstObj );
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
	}

	public void postFields()
	{
		final String S_ProcName = "postFields";
		IGiKbGelCallObj focus = getJavaFXFocusAsGelCall();
		IGiKbGelCallEditObj editObj;
		if( focus != null ) {
			editObj = (IGiKbGelCallEditObj)(focus.getEdit());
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

		javafxParentSeqInstObj = (IGiKbGelSequenceObj)( javafxReferenceParentSeqInst.getReferencedObject() );
		editObj.setOptionalParentSeqInst( javafxParentSeqInstObj );

		javafxLookupChainInstObj = (IGiKbGelInstructionObj)( javafxReferenceLookupChainInst.getReferencedObject() );
		editObj.setOptionalLookupChainInst( javafxLookupChainInstObj );

		javafxLookupCallInstObj = (IGiKbGelInstructionObj)( javafxReferenceLookupCallInst.getReferencedObject() );
		editObj.setOptionalLookupCallInst( javafxLookupCallInstObj );

		javafxLookupPrevInstObj = (IGiKbGelCallObj)( javafxReferenceLookupPrevInst.getReferencedObject() );
		editObj.setOptionalLookupPrevInst( javafxLookupPrevInstObj );

		javafxLookupNextInstObj = (IGiKbGelCallObj)( javafxReferenceLookupNextInst.getReferencedObject() );
		editObj.setOptionalLookupNextInst( javafxLookupNextInstObj );

		if( getJavaFXEditorSourceText().getTextValue() == null ) {
			editObj.setRequiredSourceText( "" );
		}
		else {
			editObj.setRequiredSourceText( getJavaFXEditorSourceText().getTextValue() );
		}
	}

	public void setPaneMode( CFPane.PaneMode value ) {
		final String S_ProcName = "setPaneMode";
		CFPane.PaneMode oldValue = getPaneMode();
		if( oldValue == value ) {
			return;
		}
		IGiKbGelCallObj focus = getJavaFXFocusAsGelCall();
		if( ( value != CFPane.PaneMode.Unknown ) && ( value != CFPane.PaneMode.View ) ) {
			if( focus == null ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"javaFXFocus" );
			}
		}
		IGiKbGelCallEditObj editObj;
		if( focus != null ) {
			editObj  = (IGiKbGelCallEditObj)focus.getEdit();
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
								editObj = (IGiKbGelCallEditObj)focus.beginEdit();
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
							editObj = (IGiKbGelCallEditObj)focus.beginEdit();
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
							editObj = (IGiKbGelCallEditObj)focus.beginEdit();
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
							editObj = (IGiKbGelCallEditObj)focus.beginEdit();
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
						focus = (IGiKbGelCallObj)editObj.create();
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
								editObj = (IGiKbGelCallEditObj)focus.beginEdit();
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
								editObj = (IGiKbGelCallEditObj)focus.beginEdit();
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
							editObj = (IGiKbGelCallEditObj)focus.beginEdit();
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
			IGiKbGelCallObj focus = getJavaFXFocusAsGelCall();
			if( focus == null ) {
				isEditing = false;
			}
			else if( null == focus.getEdit() ) {
				isEditing = false;
			}
		}
		if( javafxReferenceParentSeqInst != null ) {
			javafxReferenceParentSeqInst.setCustomDisable( ! isEditing );
		}
		if( javafxReferenceLookupChainInst != null ) {
			javafxReferenceLookupChainInst.setCustomDisable( ! isEditing );
		}
		if( javafxReferenceLookupCallInst != null ) {
			javafxReferenceLookupCallInst.setCustomDisable( ! isEditing );
		}
		if( javafxReferenceLookupPrevInst != null ) {
			javafxReferenceLookupPrevInst.setCustomDisable( ! isEditing );
		}
		if( javafxReferenceLookupNextInst != null ) {
			javafxReferenceLookupNextInst.setCustomDisable( ! isEditing );
		}
		if( javafxEditorGelInstId != null ) {
			javafxEditorGelInstId.setDisable( true );
		}
		if( javafxEditorSourceText != null ) {
			javafxEditorSourceText.setDisable( ! isEditing );
		}
	}
}
