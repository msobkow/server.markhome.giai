// Description: Java 25 JavaFX Attribute Pane implementation for SchemaTweak.

/*
 *	server.markhome.giai.BusModel
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	server.markhome.giai.busmodel - Guided Intelligence Architecture Implementation v1.1.42 BusModel - Business Model
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *	
 *	Licensed under the GNU General Public License, Version 3.0 or later with classpath exception, or under a Commercial License
 *	purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal
 *	requirements for your product and tool development plans, arrange payment using Canadian legal currency transfer facilities,
 *	and receive your customized Commercial License granting permission to extend and enhance the GNU GPL 3.0 or later licensed
 *	code base that comprises the Guided Intelligence Business Model definition and implementation.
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

package server.markhome.giai.v1_1.busmodel.busmodeljavafx;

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
import server.markhome.giai.v1_1.secure.secure.*;
import server.markhome.giai.v1_1.internet.internet.*;
import server.markhome.giai.v1_1.fractal.gikb.*;
import server.markhome.giai.v1_1.busmodel.busmodel.*;
import server.markhome.giai.v1_1.secure.secureobj.*;
import server.markhome.giai.v1_1.internet.internetobj.*;
import server.markhome.giai.v1_1.fractal.gikbobj.*;
import server.markhome.giai.v1_1.busmodel.busmodelobj.*;
import server.markhome.giai.v1_1.secure.securejavafx.*;
import server.markhome.giai.v1_1.internet.internetjavafx.*;
import server.markhome.giai.v1_1.fractal.gikbjavafx.*;

/**
 *	BusModelJavaFXSchemaTweakAttrPane JavaFX Attribute Pane implementation
 *	for SchemaTweak.
 */
public class BusModelJavaFXSchemaTweakAttrPane
extends CFGridPane
implements IBusModelJavaFXSchemaTweakPaneCommon
{
	protected ICFFormManager cfFormManager = null;
	protected IBusModelJavaFXSchema javafxSchema = null;
	boolean javafxIsInitializing = true;

	protected class DefSchemaCFLabel
		extends CFLabel
	{
		public DefSchemaCFLabel() {
			super();
			setText(Inz.s("busmodel.javafx.Tweak.AttrPane.LookupDefSchema.EffLabel"));
		}
	}

	protected class CallbackDefSchemaChosen
	implements IBusModelJavaFXSchemaDefChosen
	{
		public CallbackDefSchemaChosen() {
		}

		public void choseSchemaDef( IBusModelSchemaDefObj value ) {
			if( javafxReferenceLookupDefSchema != null ) {
				IBusModelSchemaTweakObj cur = getJavaFXFocusAsSchemaTweak();
				if( cur != null ) {
					IBusModelSchemaTweakEditObj editObj = (IBusModelSchemaTweakEditObj)cur.getEdit();
					if( null != editObj ) {
						CFPane.PaneMode curMode = getPaneMode();
						if( ( curMode == CFPane.PaneMode.Add ) || ( curMode == CFPane.PaneMode.Edit ) ) {
							javafxReferenceLookupDefSchema.setReferencedObject( value );
							editObj.setOptionalLookupDefSchema( value );
						}
					}
				}
			}
		}
	}

	protected class DefSchemaReferenceCallback
	implements ICFReferenceCallback
	{
		public void chose( ICFLibAnyObj value ) {
			final String S_ProcName = "chose";
			Node cont;
			IBusModelSchemaObj schemaObj = (IBusModelSchemaObj)javafxSchema.getSchema();
			IBusModelSchemaTweakObj focus = getEffJavaFXFocus();
			IBusModelSchemaDefObj referencedObj = (IBusModelSchemaDefObj)javafxReferenceLookupDefSchema.getReferencedObject();
			java.util.List<IBusModelSchemaDefObj> listOfSchemaDef = null;
			Collection<IBusModelSchemaDefObj> cltn = null;
			CFBorderPane form = javafxSchema.getSchemaDefFactory().newPickerForm( cfFormManager, referencedObj, null, cltn, new CallbackDefSchemaChosen() );
			((IBusModelJavaFXSchemaDefPaneCommon)form).setPaneMode( CFPane.PaneMode.View );
			cfFormManager.pushForm( form );
		}

		public void view( ICFLibAnyObj value ) {
			final String S_ProcName = "actionPerformed";
			IBusModelSchemaTweakObj focus = getEffJavaFXFocus();
			if( focus != null ) {
				IBusModelSchemaDefObj referencedObj = (IBusModelSchemaDefObj)javafxReferenceLookupDefSchema.getReferencedObject();
				CFBorderPane form = null;
				if( referencedObj != null ) {
					int classCode = referencedObj.getClassCode();
					ISecureSchema.ClassMapEntry entry = IBusModelSchema.getClassMapByRuntimeClassCode(classCode);
					int backingClassCode = entry.getBackingClassCode();
					if( entry.getSchemaName().equals("BusModel") && backingClassCode == IBusModelSchemaDef.CLASS_CODE ) {
						form = javafxSchema.getSchemaDefFactory().newAddForm( cfFormManager, referencedObj, null, true );
						IBusModelJavaFXSchemaDefPaneCommon spec = (IBusModelJavaFXSchemaDefPaneCommon)form;
						spec.setJavaFXFocus( referencedObj );
						spec.setPaneMode( CFPane.PaneMode.View );
					}
					else {
						throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
							S_ProcName,
							"javaFXFocus",
							focus,
							"IBusModelSchemaDefObj" );
					}
					cfFormManager.pushForm( form );
				}
			}
		}
	}

	protected class DefSchemaCFReferenceEditor
		extends CFReferenceEditor
	{
		public DefSchemaCFReferenceEditor() {
			super( new DefSchemaReferenceCallback() );
			setFieldNameInzTag( "busmodel.javafx.Tweak.AttrPane.DefSchema.EffLabel" );
		}
	}

	protected class TenantIdCFLabel
		extends CFLabel
	{
		public TenantIdCFLabel() {
			super();
			setText(Inz.s("busmodel.javafx.Tweak.AttrPane.TenantId.EffLabel"));
		}
	}

	protected class TenantIdEditor
		extends CFDbKeyHash384Editor
	{
		public TenantIdEditor() {
			super();
			setFieldNameInzTag( "busmodel.javafx.Tweak.AttrPane.TenantId.EffLabel" );
		}
	}

	protected class IdCFLabel
		extends CFLabel
	{
		public IdCFLabel() {
			super();
			setText(Inz.s("busmodel.javafx.Tweak.AttrPane.Id.EffLabel"));
		}
	}

	protected class IdEditor
		extends CFDbKeyHash384Editor
	{
		public IdEditor() {
			super();
			setFieldNameInzTag( "busmodel.javafx.Tweak.AttrPane.Id.EffLabel" );
		}
	}

	protected class DefSchemaTenantIdCFLabel
		extends CFLabel
	{
		public DefSchemaTenantIdCFLabel() {
			super();
			setText(Inz.s("busmodel.javafx.Tweak.AttrPane.DefSchemaTenantId.EffLabel"));
		}
	}

	protected class DefSchemaTenantIdEditor
		extends CFDbKeyHash384Editor
	{
		public DefSchemaTenantIdEditor() {
			super();
			setFieldNameInzTag( "busmodel.javafx.Tweak.AttrPane.DefSchemaTenantId.EffLabel" );
		}
	}

	protected class NameCFLabel
		extends CFLabel
	{
		public NameCFLabel() {
			super();
			setText(Inz.s("busmodel.javafx.Tweak.AttrPane.Name.EffLabel"));
		}
	}

	protected class NameEditor
		extends CFStringEditor
	{
		public NameEditor() {
			super();
			setMaxLen( 192 );
			setFieldNameInzTag( "busmodel.javafx.Tweak.AttrPane.Name.EffLabel" );
		}
	}

	protected class ReplacesInheritedCFLabel
		extends CFLabel
	{
		public ReplacesInheritedCFLabel() {
			super();
			setText(Inz.s("busmodel.javafx.Tweak.AttrPane.ReplacesInherited.EffLabel"));
		}
	}

	protected class ReplacesInheritedEditor
		extends CFBoolEditor
	{
		public ReplacesInheritedEditor() {
			super();
			setIsNullable( false );
			setFieldNameInzTag( "busmodel.javafx.Tweak.AttrPane.ReplacesInherited.EffLabel" );
		}
	}

	protected class TweakGelTextCFLabel
		extends CFLabel
	{
		public TweakGelTextCFLabel() {
			super();
			setText(Inz.s("busmodel.javafx.Tweak.AttrPane.TweakGelText.EffLabel"));
		}
	}

	protected class TweakGelTextEditor
		extends CFTextEditor
	{
		public TweakGelTextEditor() {
			super();
			setMaxLen( 2000000 );
			setFieldNameInzTag( "busmodel.javafx.Tweak.AttrPane.TweakGelText.EffLabel" );
			setPrefHeight( 10 * 20 );
			setMinHeight( 10 * 20 );
		}
	}

	protected IBusModelSchemaDefObj javafxLookupDefSchemaObj = null;
	protected DefSchemaCFLabel javafxLabelLookupDefSchema = null;
	protected DefSchemaCFReferenceEditor javafxReferenceLookupDefSchema = null;
	protected TenantIdCFLabel javafxLabelTenantId = null;
	protected TenantIdEditor javafxEditorTenantId = null;
	protected IdCFLabel javafxLabelId = null;
	protected IdEditor javafxEditorId = null;
	protected DefSchemaTenantIdCFLabel javafxLabelDefSchemaTenantId = null;
	protected DefSchemaTenantIdEditor javafxEditorDefSchemaTenantId = null;
	protected NameCFLabel javafxLabelName = null;
	protected NameEditor javafxEditorName = null;
	protected ReplacesInheritedCFLabel javafxLabelReplacesInherited = null;
	protected ReplacesInheritedEditor javafxEditorReplacesInherited = null;
	protected TweakGelTextCFLabel javafxLabelTweakGelText = null;
	protected TweakGelTextEditor javafxEditorTweakGelText = null;

	public BusModelJavaFXSchemaTweakAttrPane( ICFFormManager formManager, IBusModelJavaFXSchema argSchema, IBusModelSchemaTweakObj argFocus ) {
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
		setJavaFXFocusAsSchemaTweak( argFocus );
		setPadding( new Insets(5) );
		setHgap( 5 );
		setVgap( 5 );
		setAlignment( Pos.CENTER );
		ColumnConstraints column1 = new ColumnConstraints();
		column1.setPercentWidth( 100 );
		getColumnConstraints().addAll( column1 );
		int gridRow = 0;
		label = getJavaFXLabelLookupDefSchema();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		reference = getJavaFXReferenceLookupDefSchema();
		setHalignment( reference, HPos.LEFT );
		add( reference, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelTenantId();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorTenantId();
		setHalignment( ctrl, HPos.LEFT );
		add( ctrl, 0, gridRow );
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

		label = getJavaFXLabelDefSchemaTenantId();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorDefSchemaTenantId();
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

		label = getJavaFXLabelReplacesInherited();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorReplacesInherited();
		setHalignment( ctrl, HPos.LEFT );
		add( ctrl, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelTweakGelText();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorTweakGelText();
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

	public IBusModelJavaFXSchema getJavaFXSchema() {
		return( javafxSchema );
	}

	public void setJavaFXFocus( ICFLibAnyObj value ) {
		final String S_ProcName = "setJavaFXFocus";
		if( ( value == null ) || ( value instanceof IBusModelSchemaTweakObj ) ) {
			super.setJavaFXFocus( value );
		}
		else {
			throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
				S_ProcName,
				"value",
				value,
				"IBusModelSchemaTweakObj" );
		}
		populateFields();
		adjustComponentEnableStates();
	}

	public IBusModelSchemaTweakObj getJavaFXFocusAsSchemaTweak() {
		return( (IBusModelSchemaTweakObj)getJavaFXFocus() );
	}

	public void setJavaFXFocusAsSchemaTweak( IBusModelSchemaTweakObj value ) {
		setJavaFXFocus( value );
	}

	public IBusModelSchemaTweakObj getEffJavaFXFocus() {
		IBusModelSchemaTweakObj eff = (IBusModelSchemaTweakObj)getJavaFXFocus();
		if( eff != null ) {
			if( null != eff.getEdit() ) {
				eff = (IBusModelSchemaTweakObj)eff.getEdit();
			}
		}
		return( eff );
	}

	public IBusModelSchemaDefObj getJavaFXLookupDefSchemaObj() {
		return( javafxLookupDefSchemaObj );
	}

	public void setJavaFXLookupDefSchemaObj( IBusModelSchemaDefObj value ) {
		javafxLookupDefSchemaObj = value;
	}

	public CFLabel getJavaFXLabelLookupDefSchema() {
		if( javafxLabelLookupDefSchema == null ) {
			javafxLabelLookupDefSchema = new DefSchemaCFLabel();
		}
		return( javafxLabelLookupDefSchema );
	}

	public CFReferenceEditor getJavaFXReferenceLookupDefSchema() {
		if( javafxReferenceLookupDefSchema == null ) {
			javafxReferenceLookupDefSchema = new DefSchemaCFReferenceEditor();
		}
		return( javafxReferenceLookupDefSchema );
	}

	public void setJavaFXReferenceLookupDefSchema( DefSchemaCFReferenceEditor value ) {
		javafxReferenceLookupDefSchema = value;
	}

	public TenantIdCFLabel getJavaFXLabelTenantId() {
		if( javafxLabelTenantId == null ) {
			javafxLabelTenantId = new TenantIdCFLabel();
		}
		return( javafxLabelTenantId );
	}

	public void setJavaFXLabelTenantId( TenantIdCFLabel value ) {
		javafxLabelTenantId = value;
	}

	public TenantIdEditor getJavaFXEditorTenantId() {
		if( javafxEditorTenantId == null ) {
			javafxEditorTenantId = new TenantIdEditor();
		}
		return( javafxEditorTenantId );
	}

	public void setJavaFXEditorTenantId( TenantIdEditor value ) {
		javafxEditorTenantId = value;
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

	public DefSchemaTenantIdCFLabel getJavaFXLabelDefSchemaTenantId() {
		if( javafxLabelDefSchemaTenantId == null ) {
			javafxLabelDefSchemaTenantId = new DefSchemaTenantIdCFLabel();
		}
		return( javafxLabelDefSchemaTenantId );
	}

	public void setJavaFXLabelDefSchemaTenantId( DefSchemaTenantIdCFLabel value ) {
		javafxLabelDefSchemaTenantId = value;
	}

	public DefSchemaTenantIdEditor getJavaFXEditorDefSchemaTenantId() {
		if( javafxEditorDefSchemaTenantId == null ) {
			javafxEditorDefSchemaTenantId = new DefSchemaTenantIdEditor();
		}
		return( javafxEditorDefSchemaTenantId );
	}

	public void setJavaFXEditorDefSchemaTenantId( DefSchemaTenantIdEditor value ) {
		javafxEditorDefSchemaTenantId = value;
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

	public ReplacesInheritedCFLabel getJavaFXLabelReplacesInherited() {
		if( javafxLabelReplacesInherited == null ) {
			javafxLabelReplacesInherited = new ReplacesInheritedCFLabel();
		}
		return( javafxLabelReplacesInherited );
	}

	public void setJavaFXLabelReplacesInherited( ReplacesInheritedCFLabel value ) {
		javafxLabelReplacesInherited = value;
	}

	public ReplacesInheritedEditor getJavaFXEditorReplacesInherited() {
		if( javafxEditorReplacesInherited == null ) {
			javafxEditorReplacesInherited = new ReplacesInheritedEditor();
		}
		return( javafxEditorReplacesInherited );
	}

	public void setJavaFXEditorReplacesInherited( ReplacesInheritedEditor value ) {
		javafxEditorReplacesInherited = value;
	}

	public TweakGelTextCFLabel getJavaFXLabelTweakGelText() {
		if( javafxLabelTweakGelText == null ) {
			javafxLabelTweakGelText = new TweakGelTextCFLabel();
		}
		return( javafxLabelTweakGelText );
	}

	public void setJavaFXLabelTweakGelText( TweakGelTextCFLabel value ) {
		javafxLabelTweakGelText = value;
	}

	public TweakGelTextEditor getJavaFXEditorTweakGelText() {
		if( javafxEditorTweakGelText == null ) {
			javafxEditorTweakGelText = new TweakGelTextEditor();
		}
		return( javafxEditorTweakGelText );
	}

	public void setJavaFXEditorTweakGelText( TweakGelTextEditor value ) {
		javafxEditorTweakGelText = value;
	}

	public void populateFields()
	{
		IBusModelSchemaTweakObj popObj = getEffJavaFXFocus();
		if( getPaneMode() == CFPane.PaneMode.Unknown ) {
			popObj = null;
		}
		if( popObj == null ) {
			javafxLookupDefSchemaObj = null;
		}
		else {
			javafxLookupDefSchemaObj = (IBusModelSchemaDefObj)popObj.getOptionalLookupDefSchema( javafxIsInitializing );
		}
		if( javafxReferenceLookupDefSchema != null ) {
			javafxReferenceLookupDefSchema.setReferencedObject( javafxLookupDefSchemaObj );
		}

		if( popObj == null ) {
			getJavaFXEditorTenantId().setDbKeyHash384Value( null );
		}
		else {
			getJavaFXEditorTenantId().setDbKeyHash384Value( popObj.getRequiredTenantId() );
		}

		if( popObj == null ) {
			getJavaFXEditorId().setDbKeyHash384Value( null );
		}
		else {
			getJavaFXEditorId().setDbKeyHash384Value( popObj.getRequiredId() );
		}

		if( popObj == null ) {
			getJavaFXEditorDefSchemaTenantId().setDbKeyHash384Value( null );
		}
		else {
			getJavaFXEditorDefSchemaTenantId().setDbKeyHash384Value( popObj.getOptionalDefSchemaTenantId() );
		}

		if( popObj == null ) {
			getJavaFXEditorName().setStringValue( null );
		}
		else {
			getJavaFXEditorName().setStringValue( popObj.getRequiredName() );
		}

		if( popObj == null ) {
			getJavaFXEditorReplacesInherited().setBooleanValue( null );
		}
		else {
			getJavaFXEditorReplacesInherited().setBooleanValue( popObj.getRequiredReplacesInherited() );
		}

		if( popObj == null ) {
			getJavaFXEditorTweakGelText().setTextValue( null );
		}
		else {
			getJavaFXEditorTweakGelText().setTextValue( popObj.getRequiredTweakGelText() );
		}
	}

	public void postFields()
	{
		final String S_ProcName = "postFields";
		IBusModelSchemaTweakObj focus = getJavaFXFocusAsSchemaTweak();
		IBusModelSchemaTweakEditObj editObj;
		if( focus != null ) {
			editObj = (IBusModelSchemaTweakEditObj)(focus.getEdit());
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

		javafxLookupDefSchemaObj = (IBusModelSchemaDefObj)( javafxReferenceLookupDefSchema.getReferencedObject() );
		editObj.setOptionalLookupDefSchema( javafxLookupDefSchemaObj );

		editObj.setRequiredTenantId( getJavaFXEditorTenantId().getDbKeyHash384Value() );

		editObj.setOptionalDefSchemaTenantId( getJavaFXEditorDefSchemaTenantId().getDbKeyHash384Value() );

		if( getJavaFXEditorName().getStringValue() == null ) {
			editObj.setRequiredName( "" );
		}
		else {
			editObj.setRequiredName( getJavaFXEditorName().getStringValue() );
		}

		editObj.setRequiredReplacesInherited( getJavaFXEditorReplacesInherited().getBooleanValue() );

		if( getJavaFXEditorTweakGelText().getTextValue() == null ) {
			editObj.setRequiredTweakGelText( "" );
		}
		else {
			editObj.setRequiredTweakGelText( getJavaFXEditorTweakGelText().getTextValue() );
		}
	}

	public void setPaneMode( CFPane.PaneMode value ) {
		final String S_ProcName = "setPaneMode";
		CFPane.PaneMode oldValue = getPaneMode();
		if( oldValue == value ) {
			return;
		}
		IBusModelSchemaTweakObj focus = getJavaFXFocusAsSchemaTweak();
		if( ( value != CFPane.PaneMode.Unknown ) && ( value != CFPane.PaneMode.View ) ) {
			if( focus == null ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"javaFXFocus" );
			}
		}
		IBusModelSchemaTweakEditObj editObj;
		if( focus != null ) {
			editObj  = (IBusModelSchemaTweakEditObj)focus.getEdit();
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
								editObj = (IBusModelSchemaTweakEditObj)focus.beginEdit();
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
							editObj = (IBusModelSchemaTweakEditObj)focus.beginEdit();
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
							editObj = (IBusModelSchemaTweakEditObj)focus.beginEdit();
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
							editObj = (IBusModelSchemaTweakEditObj)focus.beginEdit();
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
						focus = (IBusModelSchemaTweakObj)editObj.create();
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
								editObj = (IBusModelSchemaTweakEditObj)focus.beginEdit();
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
								editObj = (IBusModelSchemaTweakEditObj)focus.beginEdit();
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
							editObj = (IBusModelSchemaTweakEditObj)focus.beginEdit();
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
			IBusModelSchemaTweakObj focus = getJavaFXFocusAsSchemaTweak();
			if( focus == null ) {
				isEditing = false;
			}
			else if( null == focus.getEdit() ) {
				isEditing = false;
			}
		}
		if( javafxReferenceLookupDefSchema != null ) {
			javafxReferenceLookupDefSchema.setCustomDisable( ! isEditing );
		}
		if( javafxEditorTenantId != null ) {
			javafxEditorTenantId.setDisable( ! isEditing );
		}
		if( javafxEditorId != null ) {
			javafxEditorId.setDisable( true );
		}
		if( javafxEditorDefSchemaTenantId != null ) {
			javafxEditorDefSchemaTenantId.setDisable( ! isEditing );
		}
		if( javafxEditorName != null ) {
			javafxEditorName.setDisable( ! isEditing );
		}
		if( javafxEditorReplacesInherited != null ) {
			javafxEditorReplacesInherited.setDisable( ! isEditing );
		}
		if( javafxEditorTweakGelText != null ) {
			javafxEditorTweakGelText.setDisable( ! isEditing );
		}
	}
}
