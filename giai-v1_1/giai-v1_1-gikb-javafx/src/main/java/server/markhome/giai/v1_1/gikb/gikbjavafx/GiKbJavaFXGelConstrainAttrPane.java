// Description: Java 25 JavaFX Attribute Pane implementation for GelConstrain.

/*
 *	server.markhome.giai.GiKb
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation 1.1 Fractal GiKb
 *	
 *	Copyright 2016-2027 Mark Stephen Sobkow
 *	
 *	This file is part of the Guided Intelligence Architecture Implementation 1.1 Fractal GiKb.
 *	
 *	Guided Intelligence Architecture Implementation Fractal GiKb is available under dual commercial
 *	license from Mark Stephen Sobkow, or under the terms of the GNU General Public License, Version 3
 *	or later with classpath exception.
 *	
 *	Yorkton Code Fractal GiKb is free software: you can redistribute it and/or
 *	modify it under the terms of the GNU General Public License as published by the Free
 *	Software Foundation, either version 3 of the License, or (at your option) any later version.
 *	
 *	Guided Intelligence Architecture Implementation Fractal GiKb is distributed in the hope that it will be useful,
 *	but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A
 *	PARTICULAR PURPOSE express or implied unless required by Canadian Software Standards or
 *	International Law and Treaties.
 *	
 *	You should have received a copy of the GNU General Public License along with
 *	Guided Intelligence Architecture Implementation Fractal GiKb.  If not, see https://www.gnu.org/licenses/.
 *	
 *	If you wish to modify and use this code without publishing your changes,
 *	or integrate it with proprietary code, please contact Mark Stephen Sobkow
 *	for a commercial license at mark.sobkow@gmail.com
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
 *	GiKbJavaFXGelConstrainAttrPane JavaFX Attribute Pane implementation
 *	for GelConstrain.
 */
public class GiKbJavaFXGelConstrainAttrPane
extends CFGridPane
implements IGiKbJavaFXGelConstrainPaneCommon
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
				IGiKbGelConstrainObj cur = getJavaFXFocusAsGelConstrain();
				if( cur != null ) {
					IGiKbGelConstrainEditObj editObj = (IGiKbGelConstrainEditObj)cur.getEdit();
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
			IGiKbGelConstrainObj focus = getEffJavaFXFocus();
			IGiKbGelInstructionObj referencedObj = (IGiKbGelInstructionObj)javafxReferenceLookupChainInst.getReferencedObject();
			java.util.List<IGiKbGelInstructionObj> listOfGelInstruction = null;
			Collection<IGiKbGelInstructionObj> cltn = null;
			CFBorderPane form = javafxSchema.getGelInstructionFactory().newPickerForm( cfFormManager, referencedObj, null, cltn, new CallbackChainInstChosen() );
			((IGiKbJavaFXGelInstructionPaneCommon)form).setPaneMode( CFPane.PaneMode.View );
			cfFormManager.pushForm( form );
		}

		public void view( ICFLibAnyObj value ) {
			final String S_ProcName = "actionPerformed";
			IGiKbGelConstrainObj focus = getEffJavaFXFocus();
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

	protected class RemainderCFLabel
		extends CFLabel
	{
		public RemainderCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GelConstrain.AttrPane.LookupRemainder.EffLabel"));
		}
	}

	protected class CallbackRemainderChosen
	implements IGiKbJavaFXGelInstructionChosen
	{
		public CallbackRemainderChosen() {
		}

		public void choseGelInstruction( IGiKbGelInstructionObj value ) {
			if( javafxReferenceLookupRemainder != null ) {
				IGiKbGelConstrainObj cur = getJavaFXFocusAsGelConstrain();
				if( cur != null ) {
					IGiKbGelConstrainEditObj editObj = (IGiKbGelConstrainEditObj)cur.getEdit();
					if( null != editObj ) {
						CFPane.PaneMode curMode = getPaneMode();
						if( ( curMode == CFPane.PaneMode.Add ) || ( curMode == CFPane.PaneMode.Edit ) ) {
							javafxReferenceLookupRemainder.setReferencedObject( value );
							editObj.setOptionalLookupRemainder( value );
						}
					}
				}
			}
		}
	}

	protected class RemainderReferenceCallback
	implements ICFReferenceCallback
	{
		public void chose( ICFLibAnyObj value ) {
			final String S_ProcName = "chose";
			Node cont;
			IGiKbSchemaObj schemaObj = (IGiKbSchemaObj)javafxSchema.getSchema();
			IGiKbGelConstrainObj focus = getEffJavaFXFocus();
			IGiKbGelInstructionObj referencedObj = (IGiKbGelInstructionObj)javafxReferenceLookupRemainder.getReferencedObject();
			java.util.List<IGiKbGelInstructionObj> listOfGelInstruction = null;
			Collection<IGiKbGelInstructionObj> cltn = null;
			CFBorderPane form = javafxSchema.getGelInstructionFactory().newPickerForm( cfFormManager, referencedObj, null, cltn, new CallbackRemainderChosen() );
			((IGiKbJavaFXGelInstructionPaneCommon)form).setPaneMode( CFPane.PaneMode.View );
			cfFormManager.pushForm( form );
		}

		public void view( ICFLibAnyObj value ) {
			final String S_ProcName = "actionPerformed";
			IGiKbGelConstrainObj focus = getEffJavaFXFocus();
			if( focus != null ) {
				IGiKbGelInstructionObj referencedObj = (IGiKbGelInstructionObj)javafxReferenceLookupRemainder.getReferencedObject();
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

	protected class RemainderCFReferenceEditor
		extends CFReferenceEditor
	{
		public RemainderCFReferenceEditor() {
			super( new RemainderReferenceCallback() );
			setFieldNameInzTag( "gikb.javafx.GelConstrain.AttrPane.Remainder.EffLabel" );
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

	protected class HardConstraintCFLabel
		extends CFLabel
	{
		public HardConstraintCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GelConstrain.AttrPane.HardConstraint.EffLabel"));
		}
	}

	protected class HardConstraintEditor
		extends CFInt64Editor
	{
		public HardConstraintEditor() {
			super();
			setFieldNameInzTag( "gikb.javafx.GelConstrain.AttrPane.HardConstraint.EffLabel" );
		}
	}

	protected class ConstrainingNameCFLabel
		extends CFLabel
	{
		public ConstrainingNameCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GelConstrain.AttrPane.ConstrainingName.EffLabel"));
		}
	}

	protected class ConstrainingNameEditor
		extends CFStringEditor
	{
		public ConstrainingNameEditor() {
			super();
			setMaxLen( 127 );
			setFieldNameInzTag( "gikb.javafx.GelConstrain.AttrPane.ConstrainingName.EffLabel" );
		}
	}

	protected IGiKbGelInstructionObj javafxLookupChainInstObj = null;
	protected ChainInstCFLabel javafxLabelLookupChainInst = null;
	protected ChainInstCFReferenceEditor javafxReferenceLookupChainInst = null;
	protected IGiKbGelInstructionObj javafxLookupRemainderObj = null;
	protected RemainderCFLabel javafxLabelLookupRemainder = null;
	protected RemainderCFReferenceEditor javafxReferenceLookupRemainder = null;
	protected GelInstIdCFLabel javafxLabelGelInstId = null;
	protected GelInstIdEditor javafxEditorGelInstId = null;
	protected SourceTextCFLabel javafxLabelSourceText = null;
	protected SourceTextEditor javafxEditorSourceText = null;
	protected HardConstraintCFLabel javafxLabelHardConstraint = null;
	protected HardConstraintEditor javafxEditorHardConstraint = null;
	protected ConstrainingNameCFLabel javafxLabelConstrainingName = null;
	protected ConstrainingNameEditor javafxEditorConstrainingName = null;

	public GiKbJavaFXGelConstrainAttrPane( ICFFormManager formManager, IGiKbJavaFXSchema argSchema, IGiKbGelConstrainObj argFocus ) {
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
		setJavaFXFocusAsGelConstrain( argFocus );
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

		label = getJavaFXLabelLookupRemainder();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		reference = getJavaFXReferenceLookupRemainder();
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

		label = getJavaFXLabelHardConstraint();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorHardConstraint();
		setHalignment( ctrl, HPos.LEFT );
		add( ctrl, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelConstrainingName();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorConstrainingName();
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
		if( ( value == null ) || ( value instanceof IGiKbGelConstrainObj ) ) {
			super.setJavaFXFocus( value );
		}
		else {
			throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
				S_ProcName,
				"value",
				value,
				"IGiKbGelConstrainObj" );
		}
		populateFields();
		adjustComponentEnableStates();
	}

	public IGiKbGelConstrainObj getJavaFXFocusAsGelConstrain() {
		return( (IGiKbGelConstrainObj)getJavaFXFocus() );
	}

	public void setJavaFXFocusAsGelConstrain( IGiKbGelConstrainObj value ) {
		setJavaFXFocus( value );
	}

	public IGiKbGelConstrainObj getEffJavaFXFocus() {
		IGiKbGelConstrainObj eff = (IGiKbGelConstrainObj)getJavaFXFocus();
		if( eff != null ) {
			if( null != eff.getEdit() ) {
				eff = (IGiKbGelConstrainObj)eff.getEdit();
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

	public IGiKbGelInstructionObj getJavaFXLookupRemainderObj() {
		return( javafxLookupRemainderObj );
	}

	public void setJavaFXLookupRemainderObj( IGiKbGelInstructionObj value ) {
		javafxLookupRemainderObj = value;
	}

	public CFLabel getJavaFXLabelLookupRemainder() {
		if( javafxLabelLookupRemainder == null ) {
			javafxLabelLookupRemainder = new RemainderCFLabel();
		}
		return( javafxLabelLookupRemainder );
	}

	public CFReferenceEditor getJavaFXReferenceLookupRemainder() {
		if( javafxReferenceLookupRemainder == null ) {
			javafxReferenceLookupRemainder = new RemainderCFReferenceEditor();
		}
		return( javafxReferenceLookupRemainder );
	}

	public void setJavaFXReferenceLookupRemainder( RemainderCFReferenceEditor value ) {
		javafxReferenceLookupRemainder = value;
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

	public HardConstraintCFLabel getJavaFXLabelHardConstraint() {
		if( javafxLabelHardConstraint == null ) {
			javafxLabelHardConstraint = new HardConstraintCFLabel();
		}
		return( javafxLabelHardConstraint );
	}

	public void setJavaFXLabelHardConstraint( HardConstraintCFLabel value ) {
		javafxLabelHardConstraint = value;
	}

	public HardConstraintEditor getJavaFXEditorHardConstraint() {
		if( javafxEditorHardConstraint == null ) {
			javafxEditorHardConstraint = new HardConstraintEditor();
		}
		return( javafxEditorHardConstraint );
	}

	public void setJavaFXEditorHardConstraint( HardConstraintEditor value ) {
		javafxEditorHardConstraint = value;
	}

	public ConstrainingNameCFLabel getJavaFXLabelConstrainingName() {
		if( javafxLabelConstrainingName == null ) {
			javafxLabelConstrainingName = new ConstrainingNameCFLabel();
		}
		return( javafxLabelConstrainingName );
	}

	public void setJavaFXLabelConstrainingName( ConstrainingNameCFLabel value ) {
		javafxLabelConstrainingName = value;
	}

	public ConstrainingNameEditor getJavaFXEditorConstrainingName() {
		if( javafxEditorConstrainingName == null ) {
			javafxEditorConstrainingName = new ConstrainingNameEditor();
		}
		return( javafxEditorConstrainingName );
	}

	public void setJavaFXEditorConstrainingName( ConstrainingNameEditor value ) {
		javafxEditorConstrainingName = value;
	}

	public void populateFields()
	{
		IGiKbGelConstrainObj popObj = getEffJavaFXFocus();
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
			javafxLookupRemainderObj = null;
		}
		else {
			javafxLookupRemainderObj = (IGiKbGelInstructionObj)popObj.getOptionalLookupRemainder( javafxIsInitializing );
		}
		if( javafxReferenceLookupRemainder != null ) {
			javafxReferenceLookupRemainder.setReferencedObject( javafxLookupRemainderObj );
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
			getJavaFXEditorHardConstraint().setInt64Value( null );
		}
		else {
			getJavaFXEditorHardConstraint().setInt64Value( popObj.getOptionalHardConstraint() );
		}

		if( popObj == null ) {
			getJavaFXEditorConstrainingName().setStringValue( null );
		}
		else {
			getJavaFXEditorConstrainingName().setStringValue( popObj.getOptionalConstrainingName() );
		}
	}

	public void postFields()
	{
		final String S_ProcName = "postFields";
		IGiKbGelConstrainObj focus = getJavaFXFocusAsGelConstrain();
		IGiKbGelConstrainEditObj editObj;
		if( focus != null ) {
			editObj = (IGiKbGelConstrainEditObj)(focus.getEdit());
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

		javafxLookupRemainderObj = (IGiKbGelInstructionObj)( javafxReferenceLookupRemainder.getReferencedObject() );
		editObj.setOptionalLookupRemainder( javafxLookupRemainderObj );

		if( getJavaFXEditorSourceText().getTextValue() == null ) {
			editObj.setRequiredSourceText( "" );
		}
		else {
			editObj.setRequiredSourceText( getJavaFXEditorSourceText().getTextValue() );
		}

		editObj.setOptionalHardConstraint( getJavaFXEditorHardConstraint().getInt64Value() );

		if( ( getJavaFXEditorConstrainingName().getStringValue() != null ) && ( getJavaFXEditorConstrainingName().getStringValue().length() <= 0 ) ) {
			editObj.setOptionalConstrainingName( null );
		}
		else {
			editObj.setOptionalConstrainingName( getJavaFXEditorConstrainingName().getStringValue() );
		}
	}

	public void setPaneMode( CFPane.PaneMode value ) {
		final String S_ProcName = "setPaneMode";
		CFPane.PaneMode oldValue = getPaneMode();
		if( oldValue == value ) {
			return;
		}
		IGiKbGelConstrainObj focus = getJavaFXFocusAsGelConstrain();
		if( ( value != CFPane.PaneMode.Unknown ) && ( value != CFPane.PaneMode.View ) ) {
			if( focus == null ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"javaFXFocus" );
			}
		}
		IGiKbGelConstrainEditObj editObj;
		if( focus != null ) {
			editObj  = (IGiKbGelConstrainEditObj)focus.getEdit();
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
								editObj = (IGiKbGelConstrainEditObj)focus.beginEdit();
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
							editObj = (IGiKbGelConstrainEditObj)focus.beginEdit();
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
							editObj = (IGiKbGelConstrainEditObj)focus.beginEdit();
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
							editObj = (IGiKbGelConstrainEditObj)focus.beginEdit();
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
						focus = (IGiKbGelConstrainObj)editObj.create();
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
								editObj = (IGiKbGelConstrainEditObj)focus.beginEdit();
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
								editObj = (IGiKbGelConstrainEditObj)focus.beginEdit();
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
							editObj = (IGiKbGelConstrainEditObj)focus.beginEdit();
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
			IGiKbGelConstrainObj focus = getJavaFXFocusAsGelConstrain();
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
		if( javafxReferenceLookupRemainder != null ) {
			javafxReferenceLookupRemainder.setCustomDisable( ! isEditing );
		}
		if( javafxEditorGelInstId != null ) {
			javafxEditorGelInstId.setDisable( true );
		}
		if( javafxEditorSourceText != null ) {
			javafxEditorSourceText.setDisable( ! isEditing );
		}
		if( javafxEditorHardConstraint != null ) {
			javafxEditorHardConstraint.setDisable( ! isEditing );
		}
		if( javafxEditorConstrainingName != null ) {
			javafxEditorConstrainingName.setDisable( ! isEditing );
		}
	}
}
