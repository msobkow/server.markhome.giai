// Description: Java 25 JavaFX Attribute Pane implementation for GelSwitchLimb.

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
 *	GiKbJavaFXGelSwitchLimbAttrPane JavaFX Attribute Pane implementation
 *	for GelSwitchLimb.
 */
public class GiKbJavaFXGelSwitchLimbAttrPane
extends CFGridPane
implements IGiKbJavaFXGelSwitchLimbPaneCommon
{
	protected ICFFormManager cfFormManager = null;
	protected IGiKbJavaFXSchema javafxSchema = null;
	boolean javafxIsInitializing = true;

	protected class SwitchCFLabel
		extends CFLabel
	{
		public SwitchCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GelSwitchLimb.AttrPane.ParentSwitch.EffLabel"));
		}
	}

	protected class CallbackSwitchChosen
	implements IGiKbJavaFXGelSwitchChosen
	{
		public CallbackSwitchChosen() {
		}

		public void choseGelSwitch( IGiKbGelSwitchObj value ) {
			if( javafxReferenceParentSwitch != null ) {
				IGiKbGelSwitchLimbObj cur = getJavaFXFocusAsGelSwitchLimb();
				if( cur != null ) {
					IGiKbGelSwitchLimbEditObj editObj = (IGiKbGelSwitchLimbEditObj)cur.getEdit();
					if( null != editObj ) {
						CFPane.PaneMode curMode = getPaneMode();
						if( ( curMode == CFPane.PaneMode.Add ) || ( curMode == CFPane.PaneMode.Edit ) ) {
							javafxReferenceParentSwitch.setReferencedObject( value );
							editObj.setRequiredParentSwitch( value );
						}
					}
				}
			}
		}
	}

	protected class SwitchReferenceCallback
	implements ICFReferenceCallback
	{
		public void chose( ICFLibAnyObj value ) {
			final String S_ProcName = "chose";
			Node cont;
			IGiKbSchemaObj schemaObj = (IGiKbSchemaObj)javafxSchema.getSchema();
			IGiKbGelSwitchLimbObj focus = getEffJavaFXFocus();
			IGiKbGelSwitchObj referencedObj = (IGiKbGelSwitchObj)javafxReferenceParentSwitch.getReferencedObject();
			java.util.List<IGiKbGelSwitchObj> listOfGelSwitch = null;
			Collection<IGiKbGelSwitchObj> cltn = null;
			CFBorderPane form = javafxSchema.getGelSwitchFactory().newPickerForm( cfFormManager, referencedObj, null, cltn, new CallbackSwitchChosen() );
			((IGiKbJavaFXGelSwitchPaneCommon)form).setPaneMode( CFPane.PaneMode.View );
			cfFormManager.pushForm( form );
		}

		public void view( ICFLibAnyObj value ) {
			final String S_ProcName = "actionPerformed";
			IGiKbGelSwitchLimbObj focus = getEffJavaFXFocus();
			if( focus != null ) {
				IGiKbGelSwitchObj referencedObj = (IGiKbGelSwitchObj)javafxReferenceParentSwitch.getReferencedObject();
				CFBorderPane form = null;
				if( referencedObj != null ) {
					int classCode = referencedObj.getClassCode();
					IGiKbSchema.ClassMapEntry entry = IGiKbSchema.getClassMapByRuntimeClassCode(classCode);
					int backingClassCode = entry.getBackingClassCode();
					if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelSwitch.CLASS_CODE ) {
						form = javafxSchema.getGelSwitchFactory().newAddForm( cfFormManager, referencedObj, null, true );
						IGiKbJavaFXGelSwitchPaneCommon spec = (IGiKbJavaFXGelSwitchPaneCommon)form;
						spec.setJavaFXFocus( referencedObj );
						spec.setPaneMode( CFPane.PaneMode.View );
					}
					else {
						throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
							S_ProcName,
							"javaFXFocus",
							focus,
							"IGiKbGelSwitchObj" );
					}
					cfFormManager.pushForm( form );
				}
			}
		}
	}

	protected class SwitchCFReferenceEditor
		extends CFReferenceEditor
	{
		public SwitchCFReferenceEditor() {
			super( new SwitchReferenceCallback() );
			setFieldNameInzTag( "gikb.javafx.GelSwitchLimb.AttrPane.Switch.EffLabel" );
		}
	}

	protected class LimbNameCFLabel
		extends CFLabel
	{
		public LimbNameCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GelSwitchLimb.AttrPane.LimbName.EffLabel"));
		}
	}

	protected class LimbNameEditor
		extends CFStringEditor
	{
		public LimbNameEditor() {
			super();
			setMaxLen( 127 );
			setFieldNameInzTag( "gikb.javafx.GelSwitchLimb.AttrPane.LimbName.EffLabel" );
		}
	}

	protected class LimbExpansionCFLabel
		extends CFLabel
	{
		public LimbExpansionCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GelSwitchLimb.AttrPane.LimbExpansion.EffLabel"));
		}
	}

	protected class LimbExpansionEditor
		extends CFStringEditor
	{
		public LimbExpansionEditor() {
			super();
			setMaxLen( 127 );
			setFieldNameInzTag( "gikb.javafx.GelSwitchLimb.AttrPane.LimbExpansion.EffLabel" );
		}
	}

	protected IGiKbGelSwitchObj javafxParentSwitchObj = null;
	protected SwitchCFLabel javafxLabelParentSwitch = null;
	protected SwitchCFReferenceEditor javafxReferenceParentSwitch = null;
	protected LimbNameCFLabel javafxLabelLimbName = null;
	protected LimbNameEditor javafxEditorLimbName = null;
	protected LimbExpansionCFLabel javafxLabelLimbExpansion = null;
	protected LimbExpansionEditor javafxEditorLimbExpansion = null;

	public GiKbJavaFXGelSwitchLimbAttrPane( ICFFormManager formManager, IGiKbJavaFXSchema argSchema, IGiKbGelSwitchLimbObj argFocus ) {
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
		setJavaFXFocusAsGelSwitchLimb( argFocus );
		setPadding( new Insets(5) );
		setHgap( 5 );
		setVgap( 5 );
		setAlignment( Pos.CENTER );
		ColumnConstraints column1 = new ColumnConstraints();
		column1.setPercentWidth( 100 );
		getColumnConstraints().addAll( column1 );
		int gridRow = 0;
		label = getJavaFXLabelParentSwitch();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		reference = getJavaFXReferenceParentSwitch();
		setHalignment( reference, HPos.LEFT );
		add( reference, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelLimbName();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorLimbName();
		setHalignment( ctrl, HPos.LEFT );
		add( ctrl, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelLimbExpansion();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorLimbExpansion();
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
		if( ( value == null ) || ( value instanceof IGiKbGelSwitchLimbObj ) ) {
			super.setJavaFXFocus( value );
		}
		else {
			throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
				S_ProcName,
				"value",
				value,
				"IGiKbGelSwitchLimbObj" );
		}
		populateFields();
		adjustComponentEnableStates();
	}

	public IGiKbGelSwitchLimbObj getJavaFXFocusAsGelSwitchLimb() {
		return( (IGiKbGelSwitchLimbObj)getJavaFXFocus() );
	}

	public void setJavaFXFocusAsGelSwitchLimb( IGiKbGelSwitchLimbObj value ) {
		setJavaFXFocus( value );
	}

	public IGiKbGelSwitchLimbObj getEffJavaFXFocus() {
		IGiKbGelSwitchLimbObj eff = (IGiKbGelSwitchLimbObj)getJavaFXFocus();
		if( eff != null ) {
			if( null != eff.getEdit() ) {
				eff = (IGiKbGelSwitchLimbObj)eff.getEdit();
			}
		}
		return( eff );
	}

	public IGiKbGelSwitchObj getJavaFXParentSwitchObj() {
		return( javafxParentSwitchObj );
	}

	public void setJavaFXParentSwitchObj( IGiKbGelSwitchObj value ) {
		javafxParentSwitchObj = value;
	}

	public CFLabel getJavaFXLabelParentSwitch() {
		if( javafxLabelParentSwitch == null ) {
			javafxLabelParentSwitch = new SwitchCFLabel();
		}
		return( javafxLabelParentSwitch );
	}

	public CFReferenceEditor getJavaFXReferenceParentSwitch() {
		if( javafxReferenceParentSwitch == null ) {
			javafxReferenceParentSwitch = new SwitchCFReferenceEditor();
		}
		return( javafxReferenceParentSwitch );
	}

	public void setJavaFXReferenceParentSwitch( SwitchCFReferenceEditor value ) {
		javafxReferenceParentSwitch = value;
	}

	public LimbNameCFLabel getJavaFXLabelLimbName() {
		if( javafxLabelLimbName == null ) {
			javafxLabelLimbName = new LimbNameCFLabel();
		}
		return( javafxLabelLimbName );
	}

	public void setJavaFXLabelLimbName( LimbNameCFLabel value ) {
		javafxLabelLimbName = value;
	}

	public LimbNameEditor getJavaFXEditorLimbName() {
		if( javafxEditorLimbName == null ) {
			javafxEditorLimbName = new LimbNameEditor();
		}
		return( javafxEditorLimbName );
	}

	public void setJavaFXEditorLimbName( LimbNameEditor value ) {
		javafxEditorLimbName = value;
	}

	public LimbExpansionCFLabel getJavaFXLabelLimbExpansion() {
		if( javafxLabelLimbExpansion == null ) {
			javafxLabelLimbExpansion = new LimbExpansionCFLabel();
		}
		return( javafxLabelLimbExpansion );
	}

	public void setJavaFXLabelLimbExpansion( LimbExpansionCFLabel value ) {
		javafxLabelLimbExpansion = value;
	}

	public LimbExpansionEditor getJavaFXEditorLimbExpansion() {
		if( javafxEditorLimbExpansion == null ) {
			javafxEditorLimbExpansion = new LimbExpansionEditor();
		}
		return( javafxEditorLimbExpansion );
	}

	public void setJavaFXEditorLimbExpansion( LimbExpansionEditor value ) {
		javafxEditorLimbExpansion = value;
	}

	public void populateFields()
	{
		IGiKbGelSwitchLimbObj popObj = getEffJavaFXFocus();
		if( getPaneMode() == CFPane.PaneMode.Unknown ) {
			popObj = null;
		}
		if( popObj == null ) {
			javafxParentSwitchObj = null;
		}
		else {
			javafxParentSwitchObj = (IGiKbGelSwitchObj)popObj.getRequiredParentSwitch( javafxIsInitializing );
		}
		if( javafxReferenceParentSwitch != null ) {
			javafxReferenceParentSwitch.setReferencedObject( javafxParentSwitchObj );
		}

		if( popObj == null ) {
			getJavaFXEditorLimbName().setStringValue( null );
		}
		else {
			getJavaFXEditorLimbName().setStringValue( popObj.getRequiredLimbName() );
		}

		if( popObj == null ) {
			getJavaFXEditorLimbExpansion().setStringValue( null );
		}
		else {
			getJavaFXEditorLimbExpansion().setStringValue( popObj.getRequiredLimbExpansion() );
		}
	}

	public void postFields()
	{
		final String S_ProcName = "postFields";
		IGiKbGelSwitchLimbObj focus = getJavaFXFocusAsGelSwitchLimb();
		IGiKbGelSwitchLimbEditObj editObj;
		if( focus != null ) {
			editObj = (IGiKbGelSwitchLimbEditObj)(focus.getEdit());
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

		javafxParentSwitchObj = (IGiKbGelSwitchObj)( javafxReferenceParentSwitch.getReferencedObject() );
		editObj.setRequiredParentSwitch( javafxParentSwitchObj );

		if( getJavaFXEditorLimbExpansion().getStringValue() == null ) {
			editObj.setRequiredLimbExpansion( "" );
		}
		else {
			editObj.setRequiredLimbExpansion( getJavaFXEditorLimbExpansion().getStringValue() );
		}
	}

	public void setPaneMode( CFPane.PaneMode value ) {
		final String S_ProcName = "setPaneMode";
		CFPane.PaneMode oldValue = getPaneMode();
		if( oldValue == value ) {
			return;
		}
		IGiKbGelSwitchLimbObj focus = getJavaFXFocusAsGelSwitchLimb();
		if( ( value != CFPane.PaneMode.Unknown ) && ( value != CFPane.PaneMode.View ) ) {
			if( focus == null ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"javaFXFocus" );
			}
		}
		IGiKbGelSwitchLimbEditObj editObj;
		if( focus != null ) {
			editObj  = (IGiKbGelSwitchLimbEditObj)focus.getEdit();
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
								editObj = (IGiKbGelSwitchLimbEditObj)focus.beginEdit();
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
							editObj = (IGiKbGelSwitchLimbEditObj)focus.beginEdit();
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
							editObj = (IGiKbGelSwitchLimbEditObj)focus.beginEdit();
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
							editObj = (IGiKbGelSwitchLimbEditObj)focus.beginEdit();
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
						focus = (IGiKbGelSwitchLimbObj)editObj.create();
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
								editObj = (IGiKbGelSwitchLimbEditObj)focus.beginEdit();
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
								editObj = (IGiKbGelSwitchLimbEditObj)focus.beginEdit();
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
							editObj = (IGiKbGelSwitchLimbEditObj)focus.beginEdit();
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
			IGiKbGelSwitchLimbObj focus = getJavaFXFocusAsGelSwitchLimb();
			if( focus == null ) {
				isEditing = false;
			}
			else if( null == focus.getEdit() ) {
				isEditing = false;
			}
		}
		if( javafxReferenceParentSwitch != null ) {
			javafxReferenceParentSwitch.setCustomDisable( ! isEditing );
		}
		if( javafxEditorLimbName != null ) {
			javafxEditorLimbName.setDisable( true );
		}
		if( javafxEditorLimbExpansion != null ) {
			javafxEditorLimbExpansion.setDisable( ! isEditing );
		}
	}
}
