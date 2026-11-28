// Description: Java 25 JavaFX Attribute Pane implementation for SecUser.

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
 *	GiKbJavaFXSecUserAttrPane JavaFX Attribute Pane implementation
 *	for SecUser.
 */
public class GiKbJavaFXSecUserAttrPane
extends CFGridPane
implements IGiKbJavaFXSecUserPaneCommon
{
	protected ICFFormManager cfFormManager = null;
	protected IGiKbJavaFXSchema javafxSchema = null;
	boolean javafxIsInitializing = true;

	protected class SecUserDefDevCFLabel
		extends CFLabel
	{
		public SecUserDefDevCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.SecUser.AttrPane.LookupDefDev.EffLabel"));
		}
	}

	protected class CallbackSecUserDefDevChosen
	implements IGiKbJavaFXSecDeviceChosen
	{
		public CallbackSecUserDefDevChosen() {
		}

		public void choseSecDevice( IGiKbSecDeviceObj value ) {
			if( javafxReferenceLookupDefDev != null ) {
				IGiKbSecUserObj cur = getJavaFXFocusAsSecUser();
				if( cur != null ) {
					IGiKbSecUserEditObj editObj = (IGiKbSecUserEditObj)cur.getEdit();
					if( null != editObj ) {
						CFPane.PaneMode curMode = getPaneMode();
						if( ( curMode == CFPane.PaneMode.Add ) || ( curMode == CFPane.PaneMode.Edit ) ) {
							javafxReferenceLookupDefDev.setReferencedObject( value );
							editObj.setOptionalLookupDefDev( value );
						}
					}
				}
			}
		}
	}

	protected class SecUserDefDevReferenceCallback
	implements ICFReferenceCallback
	{
		public void chose( ICFLibAnyObj value ) {
			final String S_ProcName = "chose";
			Node cont;
			IGiKbSchemaObj schemaObj = (IGiKbSchemaObj)javafxSchema.getSchema();
			IGiKbSecUserObj focus = getEffJavaFXFocus();
			IGiKbSecDeviceObj referencedObj = (IGiKbSecDeviceObj)javafxReferenceLookupDefDev.getReferencedObject();
			java.util.List<IGiKbSecDeviceObj> listOfSecDevice = null;
			Collection<IGiKbSecDeviceObj> cltn = null;
			CFBorderPane form = javafxSchema.getSecDeviceFactory().newPickerForm( cfFormManager, referencedObj, null, cltn, new CallbackSecUserDefDevChosen() );
			((IGiKbJavaFXSecDevicePaneCommon)form).setPaneMode( CFPane.PaneMode.View );
			cfFormManager.pushForm( form );
		}

		public void view( ICFLibAnyObj value ) {
			final String S_ProcName = "actionPerformed";
			IGiKbSecUserObj focus = getEffJavaFXFocus();
			if( focus != null ) {
				IGiKbSecDeviceObj referencedObj = (IGiKbSecDeviceObj)javafxReferenceLookupDefDev.getReferencedObject();
				CFBorderPane form = null;
				if( referencedObj != null ) {
					int classCode = referencedObj.getClassCode();
					IGiKbSchema.ClassMapEntry entry = IGiKbSchema.getClassMapByRuntimeClassCode(classCode);
					int backingClassCode = entry.getBackingClassCode();
					if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbSecDevice.CLASS_CODE ) {
						form = javafxSchema.getSecDeviceFactory().newAddForm( cfFormManager, referencedObj, null, true );
						IGiKbJavaFXSecDevicePaneCommon spec = (IGiKbJavaFXSecDevicePaneCommon)form;
						spec.setJavaFXFocus( referencedObj );
						spec.setPaneMode( CFPane.PaneMode.View );
					}
					else {
						throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
							S_ProcName,
							"javaFXFocus",
							focus,
							"IGiKbSecDeviceObj" );
					}
					cfFormManager.pushForm( form );
				}
			}
		}
	}

	protected class SecUserDefDevCFReferenceEditor
		extends CFReferenceEditor
	{
		public SecUserDefDevCFReferenceEditor() {
			super( new SecUserDefDevReferenceCallback() );
			setFieldNameInzTag( "gikb.javafx.SecUser.AttrPane.SecUserDefDev.EffLabel" );
		}
	}

	protected class SecUserIdCFLabel
		extends CFLabel
	{
		public SecUserIdCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.SecUser.AttrPane.SecUserId.EffLabel"));
		}
	}

	protected class SecUserIdEditor
		extends CFUuidEditor
	{
		public SecUserIdEditor() {
			super();
			setFieldNameInzTag( "gikb.javafx.SecUser.AttrPane.SecUserId.EffLabel" );
		}
	}

	protected class LoginIdCFLabel
		extends CFLabel
	{
		public LoginIdCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.SecUser.AttrPane.LoginId.EffLabel"));
		}
	}

	protected class LoginIdEditor
		extends CFStringEditor
	{
		public LoginIdEditor() {
			super();
			setMaxLen( 32 );
			setFieldNameInzTag( "gikb.javafx.SecUser.AttrPane.LoginId.EffLabel" );
		}
	}

	protected class EMailAddressCFLabel
		extends CFLabel
	{
		public EMailAddressCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.SecUser.AttrPane.EMailAddress.EffLabel"));
		}
	}

	protected class EMailAddressEditor
		extends CFStringEditor
	{
		public EMailAddressEditor() {
			super();
			setMaxLen( 192 );
			setFieldNameInzTag( "gikb.javafx.SecUser.AttrPane.EMailAddress.EffLabel" );
		}
	}

	protected class EMailConfirmUuidCFLabel
		extends CFLabel
	{
		public EMailConfirmUuidCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.SecUser.AttrPane.EMailConfirmUuid.EffLabel"));
		}
	}

	protected class EMailConfirmUuidEditor
		extends CFUuidEditor
	{
		public EMailConfirmUuidEditor() {
			super();
			setFieldNameInzTag( "gikb.javafx.SecUser.AttrPane.EMailConfirmUuid.EffLabel" );
		}
	}

	protected class PasswordHashCFLabel
		extends CFLabel
	{
		public PasswordHashCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.SecUser.AttrPane.PasswordHash.EffLabel"));
		}
	}

	protected class PasswordHashEditor
		extends CFStringEditor
	{
		public PasswordHashEditor() {
			super();
			setMaxLen( 256 );
			setFieldNameInzTag( "gikb.javafx.SecUser.AttrPane.PasswordHash.EffLabel" );
		}
	}

	protected class PasswordResetUuidCFLabel
		extends CFLabel
	{
		public PasswordResetUuidCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.SecUser.AttrPane.PasswordResetUuid.EffLabel"));
		}
	}

	protected class PasswordResetUuidEditor
		extends CFUuidEditor
	{
		public PasswordResetUuidEditor() {
			super();
			setFieldNameInzTag( "gikb.javafx.SecUser.AttrPane.PasswordResetUuid.EffLabel" );
		}
	}

	protected IGiKbSecDeviceObj javafxLookupDefDevObj = null;
	protected SecUserDefDevCFLabel javafxLabelLookupDefDev = null;
	protected SecUserDefDevCFReferenceEditor javafxReferenceLookupDefDev = null;
	protected SecUserIdCFLabel javafxLabelSecUserId = null;
	protected SecUserIdEditor javafxEditorSecUserId = null;
	protected LoginIdCFLabel javafxLabelLoginId = null;
	protected LoginIdEditor javafxEditorLoginId = null;
	protected EMailAddressCFLabel javafxLabelEMailAddress = null;
	protected EMailAddressEditor javafxEditorEMailAddress = null;
	protected EMailConfirmUuidCFLabel javafxLabelEMailConfirmUuid = null;
	protected EMailConfirmUuidEditor javafxEditorEMailConfirmUuid = null;
	protected PasswordHashCFLabel javafxLabelPasswordHash = null;
	protected PasswordHashEditor javafxEditorPasswordHash = null;
	protected PasswordResetUuidCFLabel javafxLabelPasswordResetUuid = null;
	protected PasswordResetUuidEditor javafxEditorPasswordResetUuid = null;

	public GiKbJavaFXSecUserAttrPane( ICFFormManager formManager, IGiKbJavaFXSchema argSchema, IGiKbSecUserObj argFocus ) {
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
		setJavaFXFocusAsSecUser( argFocus );
		setPadding( new Insets(5) );
		setHgap( 5 );
		setVgap( 5 );
		setAlignment( Pos.CENTER );
		ColumnConstraints column1 = new ColumnConstraints();
		column1.setPercentWidth( 100 );
		getColumnConstraints().addAll( column1 );
		int gridRow = 0;
		label = getJavaFXLabelLookupDefDev();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		reference = getJavaFXReferenceLookupDefDev();
		setHalignment( reference, HPos.LEFT );
		add( reference, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelSecUserId();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorSecUserId();
		setHalignment( ctrl, HPos.LEFT );
		add( ctrl, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelLoginId();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorLoginId();
		setHalignment( ctrl, HPos.LEFT );
		add( ctrl, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelEMailAddress();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorEMailAddress();
		setHalignment( ctrl, HPos.LEFT );
		add( ctrl, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelEMailConfirmUuid();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorEMailConfirmUuid();
		setHalignment( ctrl, HPos.LEFT );
		add( ctrl, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelPasswordHash();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorPasswordHash();
		setHalignment( ctrl, HPos.LEFT );
		add( ctrl, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelPasswordResetUuid();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorPasswordResetUuid();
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
		if( ( value == null ) || ( value instanceof IGiKbSecUserObj ) ) {
			super.setJavaFXFocus( value );
		}
		else {
			throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
				S_ProcName,
				"value",
				value,
				"IGiKbSecUserObj" );
		}
		populateFields();
		adjustComponentEnableStates();
	}

	public IGiKbSecUserObj getJavaFXFocusAsSecUser() {
		return( (IGiKbSecUserObj)getJavaFXFocus() );
	}

	public void setJavaFXFocusAsSecUser( IGiKbSecUserObj value ) {
		setJavaFXFocus( value );
	}

	public IGiKbSecUserObj getEffJavaFXFocus() {
		IGiKbSecUserObj eff = (IGiKbSecUserObj)getJavaFXFocus();
		if( eff != null ) {
			if( null != eff.getEdit() ) {
				eff = (IGiKbSecUserObj)eff.getEdit();
			}
		}
		return( eff );
	}

	public IGiKbSecDeviceObj getJavaFXLookupDefDevObj() {
		return( javafxLookupDefDevObj );
	}

	public void setJavaFXLookupDefDevObj( IGiKbSecDeviceObj value ) {
		javafxLookupDefDevObj = value;
	}

	public CFLabel getJavaFXLabelLookupDefDev() {
		if( javafxLabelLookupDefDev == null ) {
			javafxLabelLookupDefDev = new SecUserDefDevCFLabel();
		}
		return( javafxLabelLookupDefDev );
	}

	public CFReferenceEditor getJavaFXReferenceLookupDefDev() {
		if( javafxReferenceLookupDefDev == null ) {
			javafxReferenceLookupDefDev = new SecUserDefDevCFReferenceEditor();
		}
		return( javafxReferenceLookupDefDev );
	}

	public void setJavaFXReferenceLookupDefDev( SecUserDefDevCFReferenceEditor value ) {
		javafxReferenceLookupDefDev = value;
	}

	public SecUserIdCFLabel getJavaFXLabelSecUserId() {
		if( javafxLabelSecUserId == null ) {
			javafxLabelSecUserId = new SecUserIdCFLabel();
		}
		return( javafxLabelSecUserId );
	}

	public void setJavaFXLabelSecUserId( SecUserIdCFLabel value ) {
		javafxLabelSecUserId = value;
	}

	public SecUserIdEditor getJavaFXEditorSecUserId() {
		if( javafxEditorSecUserId == null ) {
			javafxEditorSecUserId = new SecUserIdEditor();
		}
		return( javafxEditorSecUserId );
	}

	public void setJavaFXEditorSecUserId( SecUserIdEditor value ) {
		javafxEditorSecUserId = value;
	}

	public LoginIdCFLabel getJavaFXLabelLoginId() {
		if( javafxLabelLoginId == null ) {
			javafxLabelLoginId = new LoginIdCFLabel();
		}
		return( javafxLabelLoginId );
	}

	public void setJavaFXLabelLoginId( LoginIdCFLabel value ) {
		javafxLabelLoginId = value;
	}

	public LoginIdEditor getJavaFXEditorLoginId() {
		if( javafxEditorLoginId == null ) {
			javafxEditorLoginId = new LoginIdEditor();
		}
		return( javafxEditorLoginId );
	}

	public void setJavaFXEditorLoginId( LoginIdEditor value ) {
		javafxEditorLoginId = value;
	}

	public EMailAddressCFLabel getJavaFXLabelEMailAddress() {
		if( javafxLabelEMailAddress == null ) {
			javafxLabelEMailAddress = new EMailAddressCFLabel();
		}
		return( javafxLabelEMailAddress );
	}

	public void setJavaFXLabelEMailAddress( EMailAddressCFLabel value ) {
		javafxLabelEMailAddress = value;
	}

	public EMailAddressEditor getJavaFXEditorEMailAddress() {
		if( javafxEditorEMailAddress == null ) {
			javafxEditorEMailAddress = new EMailAddressEditor();
		}
		return( javafxEditorEMailAddress );
	}

	public void setJavaFXEditorEMailAddress( EMailAddressEditor value ) {
		javafxEditorEMailAddress = value;
	}

	public EMailConfirmUuidCFLabel getJavaFXLabelEMailConfirmUuid() {
		if( javafxLabelEMailConfirmUuid == null ) {
			javafxLabelEMailConfirmUuid = new EMailConfirmUuidCFLabel();
		}
		return( javafxLabelEMailConfirmUuid );
	}

	public void setJavaFXLabelEMailConfirmUuid( EMailConfirmUuidCFLabel value ) {
		javafxLabelEMailConfirmUuid = value;
	}

	public EMailConfirmUuidEditor getJavaFXEditorEMailConfirmUuid() {
		if( javafxEditorEMailConfirmUuid == null ) {
			javafxEditorEMailConfirmUuid = new EMailConfirmUuidEditor();
		}
		return( javafxEditorEMailConfirmUuid );
	}

	public void setJavaFXEditorEMailConfirmUuid( EMailConfirmUuidEditor value ) {
		javafxEditorEMailConfirmUuid = value;
	}

	public PasswordHashCFLabel getJavaFXLabelPasswordHash() {
		if( javafxLabelPasswordHash == null ) {
			javafxLabelPasswordHash = new PasswordHashCFLabel();
		}
		return( javafxLabelPasswordHash );
	}

	public void setJavaFXLabelPasswordHash( PasswordHashCFLabel value ) {
		javafxLabelPasswordHash = value;
	}

	public PasswordHashEditor getJavaFXEditorPasswordHash() {
		if( javafxEditorPasswordHash == null ) {
			javafxEditorPasswordHash = new PasswordHashEditor();
		}
		return( javafxEditorPasswordHash );
	}

	public void setJavaFXEditorPasswordHash( PasswordHashEditor value ) {
		javafxEditorPasswordHash = value;
	}

	public PasswordResetUuidCFLabel getJavaFXLabelPasswordResetUuid() {
		if( javafxLabelPasswordResetUuid == null ) {
			javafxLabelPasswordResetUuid = new PasswordResetUuidCFLabel();
		}
		return( javafxLabelPasswordResetUuid );
	}

	public void setJavaFXLabelPasswordResetUuid( PasswordResetUuidCFLabel value ) {
		javafxLabelPasswordResetUuid = value;
	}

	public PasswordResetUuidEditor getJavaFXEditorPasswordResetUuid() {
		if( javafxEditorPasswordResetUuid == null ) {
			javafxEditorPasswordResetUuid = new PasswordResetUuidEditor();
		}
		return( javafxEditorPasswordResetUuid );
	}

	public void setJavaFXEditorPasswordResetUuid( PasswordResetUuidEditor value ) {
		javafxEditorPasswordResetUuid = value;
	}

	public void populateFields()
	{
		IGiKbSecUserObj popObj = getEffJavaFXFocus();
		if( getPaneMode() == CFPane.PaneMode.Unknown ) {
			popObj = null;
		}
		if( popObj == null ) {
			javafxLookupDefDevObj = null;
		}
		else {
			javafxLookupDefDevObj = (IGiKbSecDeviceObj)popObj.getOptionalLookupDefDev( javafxIsInitializing );
		}
		if( javafxReferenceLookupDefDev != null ) {
			javafxReferenceLookupDefDev.setReferencedObject( javafxLookupDefDevObj );
		}

		if( popObj == null ) {
			getJavaFXEditorSecUserId().setUuidValue( null );
		}
		else {
			getJavaFXEditorSecUserId().setUuidValue( popObj.getRequiredSecUserId() );
		}

		if( popObj == null ) {
			getJavaFXEditorLoginId().setStringValue( null );
		}
		else {
			getJavaFXEditorLoginId().setStringValue( popObj.getRequiredLoginId() );
		}

		if( popObj == null ) {
			getJavaFXEditorEMailAddress().setStringValue( null );
		}
		else {
			getJavaFXEditorEMailAddress().setStringValue( popObj.getRequiredEMailAddress() );
		}

		if( popObj == null ) {
			getJavaFXEditorEMailConfirmUuid().setUuidValue( null );
		}
		else {
			getJavaFXEditorEMailConfirmUuid().setUuidValue( popObj.getOptionalEMailConfirmUuid() );
		}

		if( popObj == null ) {
			getJavaFXEditorPasswordHash().setStringValue( null );
		}
		else {
			getJavaFXEditorPasswordHash().setStringValue( popObj.getRequiredPasswordHash() );
		}

		if( popObj == null ) {
			getJavaFXEditorPasswordResetUuid().setUuidValue( null );
		}
		else {
			getJavaFXEditorPasswordResetUuid().setUuidValue( popObj.getOptionalPasswordResetUuid() );
		}
	}

	public void postFields()
	{
		final String S_ProcName = "postFields";
		IGiKbSecUserObj focus = getJavaFXFocusAsSecUser();
		IGiKbSecUserEditObj editObj;
		if( focus != null ) {
			editObj = (IGiKbSecUserEditObj)(focus.getEdit());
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

		javafxLookupDefDevObj = (IGiKbSecDeviceObj)( javafxReferenceLookupDefDev.getReferencedObject() );
		editObj.setOptionalLookupDefDev( javafxLookupDefDevObj );

		if( getJavaFXEditorLoginId().getStringValue() == null ) {
			editObj.setRequiredLoginId( "" );
		}
		else {
			editObj.setRequiredLoginId( getJavaFXEditorLoginId().getStringValue() );
		}

		if( getJavaFXEditorEMailAddress().getStringValue() == null ) {
			editObj.setRequiredEMailAddress( "" );
		}
		else {
			editObj.setRequiredEMailAddress( getJavaFXEditorEMailAddress().getStringValue() );
		}

		editObj.setOptionalEMailConfirmUuid( getJavaFXEditorEMailConfirmUuid().getUuidValue() );

		if( getJavaFXEditorPasswordHash().getStringValue() == null ) {
			editObj.setRequiredPasswordHash( "" );
		}
		else {
			editObj.setRequiredPasswordHash( getJavaFXEditorPasswordHash().getStringValue() );
		}

		editObj.setOptionalPasswordResetUuid( getJavaFXEditorPasswordResetUuid().getUuidValue() );
	}

	public void setPaneMode( CFPane.PaneMode value ) {
		final String S_ProcName = "setPaneMode";
		CFPane.PaneMode oldValue = getPaneMode();
		if( oldValue == value ) {
			return;
		}
		IGiKbSecUserObj focus = getJavaFXFocusAsSecUser();
		if( ( value != CFPane.PaneMode.Unknown ) && ( value != CFPane.PaneMode.View ) ) {
			if( focus == null ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"javaFXFocus" );
			}
		}
		IGiKbSecUserEditObj editObj;
		if( focus != null ) {
			editObj  = (IGiKbSecUserEditObj)focus.getEdit();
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
								editObj = (IGiKbSecUserEditObj)focus.beginEdit();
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
							editObj = (IGiKbSecUserEditObj)focus.beginEdit();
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
							editObj = (IGiKbSecUserEditObj)focus.beginEdit();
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
							editObj = (IGiKbSecUserEditObj)focus.beginEdit();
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
						focus = (IGiKbSecUserObj)editObj.create();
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
								editObj = (IGiKbSecUserEditObj)focus.beginEdit();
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
								editObj = (IGiKbSecUserEditObj)focus.beginEdit();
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
							editObj = (IGiKbSecUserEditObj)focus.beginEdit();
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
			IGiKbSecUserObj focus = getJavaFXFocusAsSecUser();
			if( focus == null ) {
				isEditing = false;
			}
			else if( null == focus.getEdit() ) {
				isEditing = false;
			}
		}
		if( javafxReferenceLookupDefDev != null ) {
			javafxReferenceLookupDefDev.setCustomDisable( ! isEditing );
		}
		if( javafxEditorSecUserId != null ) {
			javafxEditorSecUserId.setDisable( true );
		}
		if( javafxEditorLoginId != null ) {
			javafxEditorLoginId.setDisable( ! isEditing );
		}
		if( javafxEditorEMailAddress != null ) {
			javafxEditorEMailAddress.setDisable( ! isEditing );
		}
		if( javafxEditorEMailConfirmUuid != null ) {
			javafxEditorEMailConfirmUuid.setDisable( ! isEditing );
		}
		if( javafxEditorPasswordHash != null ) {
			javafxEditorPasswordHash.setDisable( ! isEditing );
		}
		if( javafxEditorPasswordResetUuid != null ) {
			javafxEditorPasswordResetUuid.setDisable( ! isEditing );
		}
	}
}
