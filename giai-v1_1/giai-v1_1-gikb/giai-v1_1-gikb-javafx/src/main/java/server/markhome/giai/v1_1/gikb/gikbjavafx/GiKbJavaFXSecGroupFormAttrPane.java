// Description: Java 25 JavaFX Attribute Pane implementation for SecGroupForm.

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
 *	GiKbJavaFXSecGroupFormAttrPane JavaFX Attribute Pane implementation
 *	for SecGroupForm.
 */
public class GiKbJavaFXSecGroupFormAttrPane
extends CFGridPane
implements IGiKbJavaFXSecGroupFormPaneCommon
{
	protected ICFFormManager cfFormManager = null;
	protected IGiKbJavaFXSchema javafxSchema = null;
	boolean javafxIsInitializing = true;

	protected class SecGroupFormAppCFLabel
		extends CFLabel
	{
		public SecGroupFormAppCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.SecGroupForm.AttrPane.ParentApp.EffLabel"));
		}
	}

	protected class CallbackSecGroupFormAppChosen
	implements IGiKbJavaFXSecAppChosen
	{
		public CallbackSecGroupFormAppChosen() {
		}

		public void choseSecApp( IGiKbSecAppObj value ) {
			if( javafxReferenceParentApp != null ) {
				IGiKbSecGroupFormObj cur = getJavaFXFocusAsSecGroupForm();
				if( cur != null ) {
					IGiKbSecGroupFormEditObj editObj = (IGiKbSecGroupFormEditObj)cur.getEdit();
					if( null != editObj ) {
						CFPane.PaneMode curMode = getPaneMode();
						if( ( curMode == CFPane.PaneMode.Add ) || ( curMode == CFPane.PaneMode.Edit ) ) {
							javafxReferenceParentApp.setReferencedObject( value );
							editObj.setRequiredParentApp( value );
						}
					}
				}
			}
		}
	}

	protected class SecGroupFormAppReferenceCallback
	implements ICFReferenceCallback
	{
		public void chose( ICFLibAnyObj value ) {
			final String S_ProcName = "chose";
			Node cont;
			IGiKbSchemaObj schemaObj = (IGiKbSchemaObj)javafxSchema.getSchema();
			IGiKbSecGroupFormObj focus = getEffJavaFXFocus();
			IGiKbSecAppObj referencedObj = (IGiKbSecAppObj)javafxReferenceParentApp.getReferencedObject();
			java.util.List<IGiKbSecAppObj> listOfSecApp = null;
			IGiKbAuthorization auth = schemaObj.getAuthorization();
			CFLibDbKeyHash256 containingClusterId = auth.getSecClusterId();
			listOfSecApp = schemaObj.getSecAppTableObj().readSecAppByClusterIdx( containingClusterId );
			if( listOfSecApp == null ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"listOfSecApp" );
			}
			Collection<IGiKbSecAppObj> cltn = listOfSecApp;
			CFBorderPane form = javafxSchema.getSecAppFactory().newPickerForm( cfFormManager, referencedObj, null, cltn, new CallbackSecGroupFormAppChosen() );
			((IGiKbJavaFXSecAppPaneCommon)form).setPaneMode( CFPane.PaneMode.View );
			cfFormManager.pushForm( form );
		}

		public void view( ICFLibAnyObj value ) {
			final String S_ProcName = "actionPerformed";
			IGiKbSecGroupFormObj focus = getEffJavaFXFocus();
			if( focus != null ) {
				IGiKbSecAppObj referencedObj = (IGiKbSecAppObj)javafxReferenceParentApp.getReferencedObject();
				CFBorderPane form = null;
				if( referencedObj != null ) {
					int classCode = referencedObj.getClassCode();
					IGiKbSchema.ClassMapEntry entry = IGiKbSchema.getClassMapByRuntimeClassCode(classCode);
					int backingClassCode = entry.getBackingClassCode();
					if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbSecApp.CLASS_CODE ) {
						form = javafxSchema.getSecAppFactory().newAddForm( cfFormManager, referencedObj, null, true );
						IGiKbJavaFXSecAppPaneCommon spec = (IGiKbJavaFXSecAppPaneCommon)form;
						spec.setJavaFXFocus( referencedObj );
						spec.setPaneMode( CFPane.PaneMode.View );
					}
					else {
						throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
							S_ProcName,
							"javaFXFocus",
							focus,
							"IGiKbSecAppObj" );
					}
					cfFormManager.pushForm( form );
				}
			}
		}
	}

	protected class SecGroupFormAppCFReferenceEditor
		extends CFReferenceEditor
	{
		public SecGroupFormAppCFReferenceEditor() {
			super( new SecGroupFormAppReferenceCallback() );
			setFieldNameInzTag( "gikb.javafx.SecGroupForm.AttrPane.SecGroupFormApp.EffLabel" );
		}
	}

	protected class SecGroupFormFormCFLabel
		extends CFLabel
	{
		public SecGroupFormFormCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.SecGroupForm.AttrPane.ParentForm.EffLabel"));
		}
	}

	protected class CallbackSecGroupFormFormChosen
	implements IGiKbJavaFXSecFormChosen
	{
		public CallbackSecGroupFormFormChosen() {
		}

		public void choseSecForm( IGiKbSecFormObj value ) {
			if( javafxReferenceParentForm != null ) {
				IGiKbSecGroupFormObj cur = getJavaFXFocusAsSecGroupForm();
				if( cur != null ) {
					IGiKbSecGroupFormEditObj editObj = (IGiKbSecGroupFormEditObj)cur.getEdit();
					if( null != editObj ) {
						CFPane.PaneMode curMode = getPaneMode();
						if( ( curMode == CFPane.PaneMode.Add ) || ( curMode == CFPane.PaneMode.Edit ) ) {
							javafxReferenceParentForm.setReferencedObject( value );
							editObj.setRequiredParentForm( value );
						}
					}
				}
			}
		}
	}

	protected class SecGroupFormFormReferenceCallback
	implements ICFReferenceCallback
	{
		public void chose( ICFLibAnyObj value ) {
			final String S_ProcName = "chose";
			Node cont;
			IGiKbSchemaObj schemaObj = (IGiKbSchemaObj)javafxSchema.getSchema();
			IGiKbSecGroupFormObj focus = getEffJavaFXFocus();
			IGiKbSecFormObj referencedObj = (IGiKbSecFormObj)javafxReferenceParentForm.getReferencedObject();
			java.util.List<IGiKbSecFormObj> listOfSecForm = null;
			Collection<IGiKbSecFormObj> cltn = null;
			CFBorderPane form = javafxSchema.getSecFormFactory().newPickerForm( cfFormManager, referencedObj, null, cltn, new CallbackSecGroupFormFormChosen() );
			((IGiKbJavaFXSecFormPaneCommon)form).setPaneMode( CFPane.PaneMode.View );
			cfFormManager.pushForm( form );
		}

		public void view( ICFLibAnyObj value ) {
			final String S_ProcName = "actionPerformed";
			IGiKbSecGroupFormObj focus = getEffJavaFXFocus();
			if( focus != null ) {
				IGiKbSecFormObj referencedObj = (IGiKbSecFormObj)javafxReferenceParentForm.getReferencedObject();
				CFBorderPane form = null;
				if( referencedObj != null ) {
					int classCode = referencedObj.getClassCode();
					IGiKbSchema.ClassMapEntry entry = IGiKbSchema.getClassMapByRuntimeClassCode(classCode);
					int backingClassCode = entry.getBackingClassCode();
					if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbSecForm.CLASS_CODE ) {
						form = javafxSchema.getSecFormFactory().newAddForm( cfFormManager, referencedObj, null, true );
						IGiKbJavaFXSecFormPaneCommon spec = (IGiKbJavaFXSecFormPaneCommon)form;
						spec.setJavaFXFocus( referencedObj );
						spec.setPaneMode( CFPane.PaneMode.View );
					}
					else {
						throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
							S_ProcName,
							"javaFXFocus",
							focus,
							"IGiKbSecFormObj" );
					}
					cfFormManager.pushForm( form );
				}
			}
		}
	}

	protected class SecGroupFormFormCFReferenceEditor
		extends CFReferenceEditor
	{
		public SecGroupFormFormCFReferenceEditor() {
			super( new SecGroupFormFormReferenceCallback() );
			setFieldNameInzTag( "gikb.javafx.SecGroupForm.AttrPane.SecGroupFormForm.EffLabel" );
		}
	}

	protected class SecGroupFormIdCFLabel
		extends CFLabel
	{
		public SecGroupFormIdCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.SecGroupForm.AttrPane.SecGroupFormId.EffLabel"));
		}
	}

	protected class SecGroupFormIdEditor
		extends CFInt64Editor
	{
		public SecGroupFormIdEditor() {
			super();
			setMinValue( IGiKbSecGroupForm.SECGROUPFORMID_MIN_VALUE );
			setFieldNameInzTag( "gikb.javafx.SecGroupForm.AttrPane.SecGroupFormId.EffLabel" );
		}
	}

	protected IGiKbSecAppObj javafxParentAppObj = null;
	protected SecGroupFormAppCFLabel javafxLabelParentApp = null;
	protected SecGroupFormAppCFReferenceEditor javafxReferenceParentApp = null;
	protected IGiKbSecFormObj javafxParentFormObj = null;
	protected SecGroupFormFormCFLabel javafxLabelParentForm = null;
	protected SecGroupFormFormCFReferenceEditor javafxReferenceParentForm = null;
	protected SecGroupFormIdCFLabel javafxLabelSecGroupFormId = null;
	protected SecGroupFormIdEditor javafxEditorSecGroupFormId = null;

	public GiKbJavaFXSecGroupFormAttrPane( ICFFormManager formManager, IGiKbJavaFXSchema argSchema, IGiKbSecGroupFormObj argFocus ) {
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
		setJavaFXFocusAsSecGroupForm( argFocus );
		setPadding( new Insets(5) );
		setHgap( 5 );
		setVgap( 5 );
		setAlignment( Pos.CENTER );
		ColumnConstraints column1 = new ColumnConstraints();
		column1.setPercentWidth( 100 );
		getColumnConstraints().addAll( column1 );
		int gridRow = 0;
		label = getJavaFXLabelParentApp();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		reference = getJavaFXReferenceParentApp();
		setHalignment( reference, HPos.LEFT );
		add( reference, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelParentForm();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		reference = getJavaFXReferenceParentForm();
		setHalignment( reference, HPos.LEFT );
		add( reference, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelSecGroupFormId();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorSecGroupFormId();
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
		if( ( value == null ) || ( value instanceof IGiKbSecGroupFormObj ) ) {
			super.setJavaFXFocus( value );
		}
		else {
			throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
				S_ProcName,
				"value",
				value,
				"IGiKbSecGroupFormObj" );
		}
		populateFields();
		adjustComponentEnableStates();
	}

	public IGiKbSecGroupFormObj getJavaFXFocusAsSecGroupForm() {
		return( (IGiKbSecGroupFormObj)getJavaFXFocus() );
	}

	public void setJavaFXFocusAsSecGroupForm( IGiKbSecGroupFormObj value ) {
		setJavaFXFocus( value );
	}

	public IGiKbSecGroupFormObj getEffJavaFXFocus() {
		IGiKbSecGroupFormObj eff = (IGiKbSecGroupFormObj)getJavaFXFocus();
		if( eff != null ) {
			if( null != eff.getEdit() ) {
				eff = (IGiKbSecGroupFormObj)eff.getEdit();
			}
		}
		return( eff );
	}

	public IGiKbSecAppObj getJavaFXParentAppObj() {
		return( javafxParentAppObj );
	}

	public void setJavaFXParentAppObj( IGiKbSecAppObj value ) {
		javafxParentAppObj = value;
	}

	public CFLabel getJavaFXLabelParentApp() {
		if( javafxLabelParentApp == null ) {
			javafxLabelParentApp = new SecGroupFormAppCFLabel();
		}
		return( javafxLabelParentApp );
	}

	public CFReferenceEditor getJavaFXReferenceParentApp() {
		if( javafxReferenceParentApp == null ) {
			javafxReferenceParentApp = new SecGroupFormAppCFReferenceEditor();
		}
		return( javafxReferenceParentApp );
	}

	public void setJavaFXReferenceParentApp( SecGroupFormAppCFReferenceEditor value ) {
		javafxReferenceParentApp = value;
	}

	public IGiKbSecFormObj getJavaFXParentFormObj() {
		return( javafxParentFormObj );
	}

	public void setJavaFXParentFormObj( IGiKbSecFormObj value ) {
		javafxParentFormObj = value;
	}

	public CFLabel getJavaFXLabelParentForm() {
		if( javafxLabelParentForm == null ) {
			javafxLabelParentForm = new SecGroupFormFormCFLabel();
		}
		return( javafxLabelParentForm );
	}

	public CFReferenceEditor getJavaFXReferenceParentForm() {
		if( javafxReferenceParentForm == null ) {
			javafxReferenceParentForm = new SecGroupFormFormCFReferenceEditor();
		}
		return( javafxReferenceParentForm );
	}

	public void setJavaFXReferenceParentForm( SecGroupFormFormCFReferenceEditor value ) {
		javafxReferenceParentForm = value;
	}

	public SecGroupFormIdCFLabel getJavaFXLabelSecGroupFormId() {
		if( javafxLabelSecGroupFormId == null ) {
			javafxLabelSecGroupFormId = new SecGroupFormIdCFLabel();
		}
		return( javafxLabelSecGroupFormId );
	}

	public void setJavaFXLabelSecGroupFormId( SecGroupFormIdCFLabel value ) {
		javafxLabelSecGroupFormId = value;
	}

	public SecGroupFormIdEditor getJavaFXEditorSecGroupFormId() {
		if( javafxEditorSecGroupFormId == null ) {
			javafxEditorSecGroupFormId = new SecGroupFormIdEditor();
		}
		return( javafxEditorSecGroupFormId );
	}

	public void setJavaFXEditorSecGroupFormId( SecGroupFormIdEditor value ) {
		javafxEditorSecGroupFormId = value;
	}

	public void populateFields()
	{
		IGiKbSecGroupFormObj popObj = getEffJavaFXFocus();
		if( getPaneMode() == CFPane.PaneMode.Unknown ) {
			popObj = null;
		}
		if( popObj == null ) {
			javafxParentAppObj = null;
		}
		else {
			javafxParentAppObj = (IGiKbSecAppObj)popObj.getRequiredParentApp( javafxIsInitializing );
		}
		if( javafxReferenceParentApp != null ) {
			javafxReferenceParentApp.setReferencedObject( javafxParentAppObj );
		}

		if( popObj == null ) {
			javafxParentFormObj = null;
		}
		else {
			javafxParentFormObj = (IGiKbSecFormObj)popObj.getRequiredParentForm( javafxIsInitializing );
		}
		if( javafxReferenceParentForm != null ) {
			javafxReferenceParentForm.setReferencedObject( javafxParentFormObj );
		}

		if( popObj == null ) {
			getJavaFXEditorSecGroupFormId().setInt64Value( null );
		}
		else {
			getJavaFXEditorSecGroupFormId().setInt64Value( popObj.getRequiredSecGroupFormId() );
		}
	}

	public void postFields()
	{
		final String S_ProcName = "postFields";
		IGiKbSecGroupFormObj focus = getJavaFXFocusAsSecGroupForm();
		IGiKbSecGroupFormEditObj editObj;
		if( focus != null ) {
			editObj = (IGiKbSecGroupFormEditObj)(focus.getEdit());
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

		javafxParentAppObj = (IGiKbSecAppObj)( javafxReferenceParentApp.getReferencedObject() );
		editObj.setRequiredParentApp( javafxParentAppObj );

		javafxParentFormObj = (IGiKbSecFormObj)( javafxReferenceParentForm.getReferencedObject() );
		editObj.setRequiredParentForm( javafxParentFormObj );
	}

	public void setPaneMode( CFPane.PaneMode value ) {
		final String S_ProcName = "setPaneMode";
		CFPane.PaneMode oldValue = getPaneMode();
		if( oldValue == value ) {
			return;
		}
		IGiKbSecGroupFormObj focus = getJavaFXFocusAsSecGroupForm();
		if( ( value != CFPane.PaneMode.Unknown ) && ( value != CFPane.PaneMode.View ) ) {
			if( focus == null ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"javaFXFocus" );
			}
		}
		IGiKbSecGroupFormEditObj editObj;
		if( focus != null ) {
			editObj  = (IGiKbSecGroupFormEditObj)focus.getEdit();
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
								editObj = (IGiKbSecGroupFormEditObj)focus.beginEdit();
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
							editObj = (IGiKbSecGroupFormEditObj)focus.beginEdit();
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
							editObj = (IGiKbSecGroupFormEditObj)focus.beginEdit();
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
							editObj = (IGiKbSecGroupFormEditObj)focus.beginEdit();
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
						focus = (IGiKbSecGroupFormObj)editObj.create();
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
								editObj = (IGiKbSecGroupFormEditObj)focus.beginEdit();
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
								editObj = (IGiKbSecGroupFormEditObj)focus.beginEdit();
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
							editObj = (IGiKbSecGroupFormEditObj)focus.beginEdit();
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
			IGiKbSecGroupFormObj focus = getJavaFXFocusAsSecGroupForm();
			if( focus == null ) {
				isEditing = false;
			}
			else if( null == focus.getEdit() ) {
				isEditing = false;
			}
		}
		if( javafxReferenceParentApp != null ) {
			javafxReferenceParentApp.setCustomDisable( ! isEditing );
		}
		if( javafxReferenceParentForm != null ) {
			javafxReferenceParentForm.setCustomDisable( ! isEditing );
		}
		if( javafxEditorSecGroupFormId != null ) {
			javafxEditorSecGroupFormId.setDisable( true );
		}
	}
}
