// Description: Java 25 JavaFX Attribute Pane implementation for DefClass.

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
 *	GiKbJavaFXDefClassAttrPane JavaFX Attribute Pane implementation
 *	for DefClass.
 */
public class GiKbJavaFXDefClassAttrPane
extends CFGridPane
implements IGiKbJavaFXDefClassPaneCommon
{
	protected ICFFormManager cfFormManager = null;
	protected IGiKbJavaFXSchema javafxSchema = null;
	boolean javafxIsInitializing = true;

	protected class BaseDefClassCFLabel
		extends CFLabel
	{
		public BaseDefClassCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.DefClass.AttrPane.ParentBaseDefClass.EffLabel"));
		}
	}

	protected class CallbackBaseDefClassChosen
	implements IGiKbJavaFXDefClassChosen
	{
		public CallbackBaseDefClassChosen() {
		}

		public void choseDefClass( IGiKbDefClassObj value ) {
			if( javafxReferenceParentBaseDefClass != null ) {
				IGiKbDefClassObj cur = getJavaFXFocusAsDefClass();
				if( cur != null ) {
					IGiKbDefClassEditObj editObj = (IGiKbDefClassEditObj)cur.getEdit();
					if( null != editObj ) {
						CFPane.PaneMode curMode = getPaneMode();
						if( ( curMode == CFPane.PaneMode.Add ) || ( curMode == CFPane.PaneMode.Edit ) ) {
							javafxReferenceParentBaseDefClass.setReferencedObject( value );
							editObj.setOptionalParentBaseDefClass( value );
						}
					}
				}
			}
		}
	}

	protected class BaseDefClassReferenceCallback
	implements ICFReferenceCallback
	{
		public void chose( ICFLibAnyObj value ) {
			final String S_ProcName = "chose";
			Node cont;
			IGiKbSchemaObj schemaObj = (IGiKbSchemaObj)javafxSchema.getSchema();
			IGiKbDefClassObj focus = getEffJavaFXFocus();
			IGiKbDefClassObj referencedObj = (IGiKbDefClassObj)javafxReferenceParentBaseDefClass.getReferencedObject();
			java.util.List<IGiKbDefClassObj> listOfDefClass = null;
			listOfDefClass = schemaObj.getDefClassTableObj().readAllDefClass();
			if( listOfDefClass == null ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"listOfDefClass" );
			}
			Collection<IGiKbDefClassObj> cltn = listOfDefClass;
			CFBorderPane form = javafxSchema.getDefClassFactory().newPickerForm( cfFormManager, referencedObj, null, cltn, new CallbackBaseDefClassChosen() );
			((IGiKbJavaFXDefClassPaneCommon)form).setPaneMode( CFPane.PaneMode.View );
			cfFormManager.pushForm( form );
		}

		public void view( ICFLibAnyObj value ) {
			final String S_ProcName = "actionPerformed";
			IGiKbDefClassObj focus = getEffJavaFXFocus();
			if( focus != null ) {
				IGiKbDefClassObj referencedObj = (IGiKbDefClassObj)javafxReferenceParentBaseDefClass.getReferencedObject();
				CFBorderPane form = null;
				if( referencedObj != null ) {
					int classCode = referencedObj.getClassCode();
					IGiKbSchema.ClassMapEntry entry = IGiKbSchema.getClassMapByRuntimeClassCode(classCode);
					int backingClassCode = entry.getBackingClassCode();
					if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbDefClass.CLASS_CODE ) {
						form = javafxSchema.getDefClassFactory().newAddForm( cfFormManager, referencedObj, null, true );
						IGiKbJavaFXDefClassPaneCommon spec = (IGiKbJavaFXDefClassPaneCommon)form;
						spec.setJavaFXFocus( referencedObj );
						spec.setPaneMode( CFPane.PaneMode.View );
					}
					else {
						throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
							S_ProcName,
							"javaFXFocus",
							focus,
							"IGiKbDefClassObj" );
					}
					cfFormManager.pushForm( form );
				}
			}
		}
	}

	protected class BaseDefClassCFReferenceEditor
		extends CFReferenceEditor
	{
		public BaseDefClassCFReferenceEditor() {
			super( new BaseDefClassReferenceCallback() );
			setFieldNameInzTag( "gikb.javafx.DefClass.AttrPane.BaseDefClass.EffLabel" );
		}
	}

	protected class IdCFLabel
		extends CFLabel
	{
		public IdCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.DefClass.AttrPane.Id.EffLabel"));
		}
	}

	protected class IdEditor
		extends CFInt16Editor
	{
		public IdEditor() {
			super();
			setMinValue( IGiKbDefClass.ID_MIN_VALUE );
			setMaxValue( IGiKbDefClass.ID_MAX_VALUE );
			setFieldNameInzTag( "gikb.javafx.DefClass.AttrPane.Id.EffLabel" );
		}
	}

	protected class NameCFLabel
		extends CFLabel
	{
		public NameCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.DefClass.AttrPane.Name.EffLabel"));
		}
	}

	protected class NameEditor
		extends CFStringEditor
	{
		public NameEditor() {
			super();
			setMaxLen( 32 );
			setFieldNameInzTag( "gikb.javafx.DefClass.AttrPane.Name.EffLabel" );
		}
	}

	protected IGiKbDefClassObj javafxParentBaseDefClassObj = null;
	protected BaseDefClassCFLabel javafxLabelParentBaseDefClass = null;
	protected BaseDefClassCFReferenceEditor javafxReferenceParentBaseDefClass = null;
	protected IdCFLabel javafxLabelId = null;
	protected IdEditor javafxEditorId = null;
	protected NameCFLabel javafxLabelName = null;
	protected NameEditor javafxEditorName = null;

	public GiKbJavaFXDefClassAttrPane( ICFFormManager formManager, IGiKbJavaFXSchema argSchema, IGiKbDefClassObj argFocus ) {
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
		setJavaFXFocusAsDefClass( argFocus );
		setPadding( new Insets(5) );
		setHgap( 5 );
		setVgap( 5 );
		setAlignment( Pos.CENTER );
		ColumnConstraints column1 = new ColumnConstraints();
		column1.setPercentWidth( 100 );
		getColumnConstraints().addAll( column1 );
		int gridRow = 0;
		label = getJavaFXLabelParentBaseDefClass();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		reference = getJavaFXReferenceParentBaseDefClass();
		setHalignment( reference, HPos.LEFT );
		add( reference, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelId();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorId();
		setHalignment( ctrl, HPos.LEFT );
		add( ctrl, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelName();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorName();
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
		if( ( value == null ) || ( value instanceof IGiKbDefClassObj ) ) {
			super.setJavaFXFocus( value );
		}
		else {
			throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
				S_ProcName,
				"value",
				value,
				"IGiKbDefClassObj" );
		}
		populateFields();
		adjustComponentEnableStates();
	}

	public IGiKbDefClassObj getJavaFXFocusAsDefClass() {
		return( (IGiKbDefClassObj)getJavaFXFocus() );
	}

	public void setJavaFXFocusAsDefClass( IGiKbDefClassObj value ) {
		setJavaFXFocus( value );
	}

	public IGiKbDefClassObj getEffJavaFXFocus() {
		IGiKbDefClassObj eff = (IGiKbDefClassObj)getJavaFXFocus();
		if( eff != null ) {
			if( null != eff.getEdit() ) {
				eff = (IGiKbDefClassObj)eff.getEdit();
			}
		}
		return( eff );
	}

	public IGiKbDefClassObj getJavaFXParentBaseDefClassObj() {
		return( javafxParentBaseDefClassObj );
	}

	public void setJavaFXParentBaseDefClassObj( IGiKbDefClassObj value ) {
		javafxParentBaseDefClassObj = value;
	}

	public CFLabel getJavaFXLabelParentBaseDefClass() {
		if( javafxLabelParentBaseDefClass == null ) {
			javafxLabelParentBaseDefClass = new BaseDefClassCFLabel();
		}
		return( javafxLabelParentBaseDefClass );
	}

	public CFReferenceEditor getJavaFXReferenceParentBaseDefClass() {
		if( javafxReferenceParentBaseDefClass == null ) {
			javafxReferenceParentBaseDefClass = new BaseDefClassCFReferenceEditor();
		}
		return( javafxReferenceParentBaseDefClass );
	}

	public void setJavaFXReferenceParentBaseDefClass( BaseDefClassCFReferenceEditor value ) {
		javafxReferenceParentBaseDefClass = value;
	}

	public IdCFLabel getJavaFXLabelId() {
		if( javafxLabelId == null ) {
			javafxLabelId = new IdCFLabel();
		}
		return( javafxLabelId );
	}

	public void setJavaFXLabelId( IdCFLabel value ) {
		javafxLabelId = value;
	}

	public IdEditor getJavaFXEditorId() {
		if( javafxEditorId == null ) {
			javafxEditorId = new IdEditor();
		}
		return( javafxEditorId );
	}

	public void setJavaFXEditorId( IdEditor value ) {
		javafxEditorId = value;
	}

	public NameCFLabel getJavaFXLabelName() {
		if( javafxLabelName == null ) {
			javafxLabelName = new NameCFLabel();
		}
		return( javafxLabelName );
	}

	public void setJavaFXLabelName( NameCFLabel value ) {
		javafxLabelName = value;
	}

	public NameEditor getJavaFXEditorName() {
		if( javafxEditorName == null ) {
			javafxEditorName = new NameEditor();
		}
		return( javafxEditorName );
	}

	public void setJavaFXEditorName( NameEditor value ) {
		javafxEditorName = value;
	}

	public void populateFields()
	{
		IGiKbDefClassObj popObj = getEffJavaFXFocus();
		if( getPaneMode() == CFPane.PaneMode.Unknown ) {
			popObj = null;
		}
		if( popObj == null ) {
			javafxParentBaseDefClassObj = null;
		}
		else {
			javafxParentBaseDefClassObj = (IGiKbDefClassObj)popObj.getOptionalParentBaseDefClass( javafxIsInitializing );
		}
		if( javafxReferenceParentBaseDefClass != null ) {
			javafxReferenceParentBaseDefClass.setReferencedObject( javafxParentBaseDefClassObj );
		}

		if( popObj == null ) {
			getJavaFXEditorId().setInt16Value( null );
		}
		else {
			getJavaFXEditorId().setInt16Value( popObj.getRequiredId() );
		}

		if( popObj == null ) {
			getJavaFXEditorName().setStringValue( null );
		}
		else {
			getJavaFXEditorName().setStringValue( popObj.getRequiredName() );
		}
	}

	public void postFields()
	{
		final String S_ProcName = "postFields";
		IGiKbDefClassObj focus = getJavaFXFocusAsDefClass();
		IGiKbDefClassEditObj editObj;
		if( focus != null ) {
			editObj = (IGiKbDefClassEditObj)(focus.getEdit());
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

		javafxParentBaseDefClassObj = (IGiKbDefClassObj)( javafxReferenceParentBaseDefClass.getReferencedObject() );
		editObj.setOptionalParentBaseDefClass( javafxParentBaseDefClassObj );

		if( getJavaFXEditorName().getStringValue() == null ) {
			editObj.setRequiredName( "" );
		}
		else {
			editObj.setRequiredName( getJavaFXEditorName().getStringValue() );
		}
	}

	public void setPaneMode( CFPane.PaneMode value ) {
		final String S_ProcName = "setPaneMode";
		CFPane.PaneMode oldValue = getPaneMode();
		if( oldValue == value ) {
			return;
		}
		IGiKbDefClassObj focus = getJavaFXFocusAsDefClass();
		if( ( value != CFPane.PaneMode.Unknown ) && ( value != CFPane.PaneMode.View ) ) {
			if( focus == null ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"javaFXFocus" );
			}
		}
		IGiKbDefClassEditObj editObj;
		if( focus != null ) {
			editObj  = (IGiKbDefClassEditObj)focus.getEdit();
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
								editObj = (IGiKbDefClassEditObj)focus.beginEdit();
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
							editObj = (IGiKbDefClassEditObj)focus.beginEdit();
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
							editObj = (IGiKbDefClassEditObj)focus.beginEdit();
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
							editObj = (IGiKbDefClassEditObj)focus.beginEdit();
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
						focus = (IGiKbDefClassObj)editObj.create();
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
								editObj = (IGiKbDefClassEditObj)focus.beginEdit();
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
								editObj = (IGiKbDefClassEditObj)focus.beginEdit();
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
							editObj = (IGiKbDefClassEditObj)focus.beginEdit();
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
			IGiKbDefClassObj focus = getJavaFXFocusAsDefClass();
			if( focus == null ) {
				isEditing = false;
			}
			else if( null == focus.getEdit() ) {
				isEditing = false;
			}
		}
		if( javafxReferenceParentBaseDefClass != null ) {
			javafxReferenceParentBaseDefClass.setCustomDisable( ! isEditing );
		}
		if( javafxEditorId != null ) {
			javafxEditorId.setDisable( true );
		}
		if( javafxEditorName != null ) {
			javafxEditorName.setDisable( ! isEditing );
		}
	}
}
