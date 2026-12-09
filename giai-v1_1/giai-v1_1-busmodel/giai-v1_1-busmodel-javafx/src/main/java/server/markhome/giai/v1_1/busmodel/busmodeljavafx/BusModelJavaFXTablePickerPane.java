// Description: Java 25 JavaFX Picker of Obj Pane implementation for Table.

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
import java.util.List;
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Parent;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.ScrollPane.ScrollBarPolicy;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableColumn.CellDataFeatures;
import javafx.scene.control.TableView;
import javafx.util.Callback;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.Inz;
import server.markhome.cf.javafx.*;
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
 *	BusModelJavaFXTablePickerPane JavaFX Pick Obj Pane implementation
 *	for Table.
 */
public class BusModelJavaFXTablePickerPane
extends CFBorderPane
implements IBusModelJavaFXTablePaneList
{
	public static String S_FormName = "Choose Table";
	protected IBusModelJavaFXSchema javafxSchema = null;
	protected Collection<IBusModelTableObj> javafxDataCollection = null;
	protected ObservableList<IBusModelTableObj> observableListOfTable = null;
	protected TableColumn<IBusModelTableObj, ICFKeyHash384> tableColumnId = null;
	protected TableColumn<IBusModelTableObj, String> tableColumnName = null;
	protected TableColumn<IBusModelTableObj, String> tableColumnDbName = null;
	protected TableColumn<IBusModelTableObj, String> tableColumnShortName = null;
	protected TableColumn<IBusModelTableObj, String> tableColumnLabel = null;
	protected TableColumn<IBusModelTableObj, String> tableColumnShortDescription = null;
	protected TableColumn<IBusModelTableObj, String> tableColumnDescription = null;
	protected TableColumn<IBusModelTableObj, Boolean> tableColumnPageData = null;
	protected TableColumn<IBusModelTableObj, String> tableColumnTableClassCode = null;
	protected TableColumn<IBusModelTableObj, Boolean> tableColumnIsInstantiable = null;
	protected TableColumn<IBusModelTableObj, Boolean> tableColumnHasHistory = null;
	protected TableColumn<IBusModelTableObj, Boolean> tableColumnHasAuditColumns = null;
	protected TableColumn<IBusModelTableObj, Boolean> tableColumnIsMutable = null;
	protected TableColumn<IBusModelTableObj, Boolean> tableColumnIsServerOnly = null;
	protected TableColumn<IBusModelTableObj, IBusModelPubSchema.LoaderBehaviourEnum> tableColumnLoaderBehaviour = null;
	protected TableColumn<IBusModelTableObj, IBusModelPubSchema.SecScopeEnum> tableColumnSecScope = null;
	protected TableColumn<IBusModelTableObj, IBusModelPubSchema.CodeVisibilityEnum> tableColumnCodeVis = null;
	protected TableColumn<IBusModelTableObj, IBusModelSchemaDefObj> tableColumnLookupDefSchema = null;
	protected TableColumn<IBusModelTableObj, IBusModelIndexObj> tableColumnLookupLookupIndex = null;
	protected TableColumn<IBusModelTableObj, IBusModelIndexObj> tableColumnLookupAltIndex = null;
	protected TableColumn<IBusModelTableObj, IBusModelTableObj> tableColumnLookupQualTable = null;
	protected TableColumn<IBusModelTableObj, IBusModelIndexObj> tableColumnLookupPrimaryIndex = null;
	protected TableView<IBusModelTableObj> dataTable = null;
	protected CFHBox hboxMenu = null;
	public final String S_ColumnNames[] = { "Name" };
	protected ICFFormManager cfFormManager = null;
	protected IBusModelJavaFXTableChosen invokeWhenChosen = null;
	protected IBusModelSchemaDefObj javafxContainer = null;
	protected CFButton buttonCancel = null;
	protected CFButton buttonChooseNone = null;
	protected CFButton buttonChooseSelected = null;
	protected ScrollPane scrollMenu = null;
	public BusModelJavaFXTablePickerPane( ICFFormManager formManager,
		IBusModelJavaFXSchema argSchema,
		IBusModelTableObj argFocus,
		IBusModelSchemaDefObj argContainer,
		Collection<IBusModelTableObj> argDataCollection,
		IBusModelJavaFXTableChosen whenChosen )
	{
		super();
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
		if( whenChosen == null ) {
			throw IYCFNullArgumentException.getService().getInstance( getClass(),
				S_ProcName,
				6,
				"whenChosen" );
		}
		invokeWhenChosen = whenChosen;
		// argFocus is optional; focus may be set later during execution as
		// conditions of the runtime change.
		javafxSchema = argSchema;
		javaFXFocus = argFocus;
		javafxContainer = argContainer;
		setJavaFXDataCollection( argDataCollection );
		dataTable = new TableView<IBusModelTableObj>();
		tableColumnId = new TableColumn<IBusModelTableObj,ICFKeyHash384>( "Id" );
		tableColumnId.setCellValueFactory( new Callback<CellDataFeatures<IBusModelTableObj,ICFKeyHash384>,ObservableValue<ICFKeyHash384> >() {
			public ObservableValue<ICFKeyHash384> call( CellDataFeatures<IBusModelTableObj, ICFKeyHash384> p ) {
				IBusModelScopeObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					ICFKeyHash384 value = obj.getRequiredId();
					ReadOnlyObjectWrapper<ICFKeyHash384> observable = new ReadOnlyObjectWrapper<ICFKeyHash384>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnId.setCellFactory( new Callback<TableColumn<IBusModelTableObj,ICFKeyHash384>,TableCell<IBusModelTableObj,ICFKeyHash384>>() {
			@Override public TableCell<IBusModelTableObj,ICFKeyHash384> call(
				TableColumn<IBusModelTableObj,ICFKeyHash384> arg)
			{
				return new CFDbKeyHash384TableCell<IBusModelTableObj>();
			}
		});
		dataTable.getColumns().add( tableColumnId );
		tableColumnName = new TableColumn<IBusModelTableObj,String>( "Name" );
		tableColumnName.setCellValueFactory( new Callback<CellDataFeatures<IBusModelTableObj,String>,ObservableValue<String> >() {
			public ObservableValue<String> call( CellDataFeatures<IBusModelTableObj, String> p ) {
				IBusModelTableObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					String value = obj.getRequiredName();
					ReadOnlyObjectWrapper<String> observable = new ReadOnlyObjectWrapper<String>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnName.setCellFactory( new Callback<TableColumn<IBusModelTableObj,String>,TableCell<IBusModelTableObj,String>>() {
			@Override public TableCell<IBusModelTableObj,String> call(
				TableColumn<IBusModelTableObj,String> arg)
			{
				return new CFStringTableCell<IBusModelTableObj>();
			}
		});
		dataTable.getColumns().add( tableColumnName );
		tableColumnDbName = new TableColumn<IBusModelTableObj,String>( "Db Name" );
		tableColumnDbName.setCellValueFactory( new Callback<CellDataFeatures<IBusModelTableObj,String>,ObservableValue<String> >() {
			public ObservableValue<String> call( CellDataFeatures<IBusModelTableObj, String> p ) {
				IBusModelTableObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					String value = obj.getOptionalDbName();
					ReadOnlyObjectWrapper<String> observable = new ReadOnlyObjectWrapper<String>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnDbName.setCellFactory( new Callback<TableColumn<IBusModelTableObj,String>,TableCell<IBusModelTableObj,String>>() {
			@Override public TableCell<IBusModelTableObj,String> call(
				TableColumn<IBusModelTableObj,String> arg)
			{
				return new CFStringTableCell<IBusModelTableObj>();
			}
		});
		dataTable.getColumns().add( tableColumnDbName );
		tableColumnShortName = new TableColumn<IBusModelTableObj,String>( "Short Name" );
		tableColumnShortName.setCellValueFactory( new Callback<CellDataFeatures<IBusModelTableObj,String>,ObservableValue<String> >() {
			public ObservableValue<String> call( CellDataFeatures<IBusModelTableObj, String> p ) {
				IBusModelTableObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					String value = obj.getOptionalShortName();
					ReadOnlyObjectWrapper<String> observable = new ReadOnlyObjectWrapper<String>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnShortName.setCellFactory( new Callback<TableColumn<IBusModelTableObj,String>,TableCell<IBusModelTableObj,String>>() {
			@Override public TableCell<IBusModelTableObj,String> call(
				TableColumn<IBusModelTableObj,String> arg)
			{
				return new CFStringTableCell<IBusModelTableObj>();
			}
		});
		dataTable.getColumns().add( tableColumnShortName );
		tableColumnLabel = new TableColumn<IBusModelTableObj,String>( "Label" );
		tableColumnLabel.setCellValueFactory( new Callback<CellDataFeatures<IBusModelTableObj,String>,ObservableValue<String> >() {
			public ObservableValue<String> call( CellDataFeatures<IBusModelTableObj, String> p ) {
				IBusModelTableObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					String value = obj.getOptionalLabel();
					ReadOnlyObjectWrapper<String> observable = new ReadOnlyObjectWrapper<String>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnLabel.setCellFactory( new Callback<TableColumn<IBusModelTableObj,String>,TableCell<IBusModelTableObj,String>>() {
			@Override public TableCell<IBusModelTableObj,String> call(
				TableColumn<IBusModelTableObj,String> arg)
			{
				return new CFStringTableCell<IBusModelTableObj>();
			}
		});
		dataTable.getColumns().add( tableColumnLabel );
		tableColumnShortDescription = new TableColumn<IBusModelTableObj,String>( "Short Description" );
		tableColumnShortDescription.setCellValueFactory( new Callback<CellDataFeatures<IBusModelTableObj,String>,ObservableValue<String> >() {
			public ObservableValue<String> call( CellDataFeatures<IBusModelTableObj, String> p ) {
				IBusModelTableObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					String value = obj.getOptionalShortDescription();
					ReadOnlyObjectWrapper<String> observable = new ReadOnlyObjectWrapper<String>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnShortDescription.setCellFactory( new Callback<TableColumn<IBusModelTableObj,String>,TableCell<IBusModelTableObj,String>>() {
			@Override public TableCell<IBusModelTableObj,String> call(
				TableColumn<IBusModelTableObj,String> arg)
			{
				return new CFStringTableCell<IBusModelTableObj>();
			}
		});
		dataTable.getColumns().add( tableColumnShortDescription );
		tableColumnDescription = new TableColumn<IBusModelTableObj,String>( "Description" );
		tableColumnDescription.setCellValueFactory( new Callback<CellDataFeatures<IBusModelTableObj,String>,ObservableValue<String> >() {
			public ObservableValue<String> call( CellDataFeatures<IBusModelTableObj, String> p ) {
				IBusModelTableObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					String value = obj.getOptionalDescription();
					ReadOnlyObjectWrapper<String> observable = new ReadOnlyObjectWrapper<String>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnDescription.setCellFactory( new Callback<TableColumn<IBusModelTableObj,String>,TableCell<IBusModelTableObj,String>>() {
			@Override public TableCell<IBusModelTableObj,String> call(
				TableColumn<IBusModelTableObj,String> arg)
			{
				return new CFStringTableCell<IBusModelTableObj>();
			}
		});
		dataTable.getColumns().add( tableColumnDescription );
		tableColumnPageData = new TableColumn<IBusModelTableObj,Boolean>( "PageData" );
		tableColumnPageData.setCellValueFactory( new Callback<CellDataFeatures<IBusModelTableObj,Boolean>,ObservableValue<Boolean> >() {
			public ObservableValue<Boolean> call( CellDataFeatures<IBusModelTableObj, Boolean> p ) {
				IBusModelTableObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					boolean value = obj.getRequiredPageData();
					Boolean wrapped = Boolean.valueOf( value );
					ReadOnlyObjectWrapper<Boolean> observable = new ReadOnlyObjectWrapper<Boolean>();
					observable.setValue( wrapped );
					return( observable );
				}
			}
		});
		tableColumnPageData.setCellFactory( new Callback<TableColumn<IBusModelTableObj,Boolean>,TableCell<IBusModelTableObj,Boolean>>() {
			@Override public TableCell<IBusModelTableObj,Boolean> call(
				TableColumn<IBusModelTableObj,Boolean> arg)
			{
				return new CFBoolTableCell<IBusModelTableObj>();
			}
		});
		dataTable.getColumns().add( tableColumnPageData );
		tableColumnTableClassCode = new TableColumn<IBusModelTableObj,String>( "Table Class Code" );
		tableColumnTableClassCode.setCellValueFactory( new Callback<CellDataFeatures<IBusModelTableObj,String>,ObservableValue<String> >() {
			public ObservableValue<String> call( CellDataFeatures<IBusModelTableObj, String> p ) {
				IBusModelTableObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					String value = obj.getRequiredTableClassCode();
					ReadOnlyObjectWrapper<String> observable = new ReadOnlyObjectWrapper<String>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnTableClassCode.setCellFactory( new Callback<TableColumn<IBusModelTableObj,String>,TableCell<IBusModelTableObj,String>>() {
			@Override public TableCell<IBusModelTableObj,String> call(
				TableColumn<IBusModelTableObj,String> arg)
			{
				return new CFStringTableCell<IBusModelTableObj>();
			}
		});
		dataTable.getColumns().add( tableColumnTableClassCode );
		tableColumnIsInstantiable = new TableColumn<IBusModelTableObj,Boolean>( "Is Instantiable" );
		tableColumnIsInstantiable.setCellValueFactory( new Callback<CellDataFeatures<IBusModelTableObj,Boolean>,ObservableValue<Boolean> >() {
			public ObservableValue<Boolean> call( CellDataFeatures<IBusModelTableObj, Boolean> p ) {
				IBusModelTableObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					boolean value = obj.getRequiredIsInstantiable();
					Boolean wrapped = Boolean.valueOf( value );
					ReadOnlyObjectWrapper<Boolean> observable = new ReadOnlyObjectWrapper<Boolean>();
					observable.setValue( wrapped );
					return( observable );
				}
			}
		});
		tableColumnIsInstantiable.setCellFactory( new Callback<TableColumn<IBusModelTableObj,Boolean>,TableCell<IBusModelTableObj,Boolean>>() {
			@Override public TableCell<IBusModelTableObj,Boolean> call(
				TableColumn<IBusModelTableObj,Boolean> arg)
			{
				return new CFBoolTableCell<IBusModelTableObj>();
			}
		});
		dataTable.getColumns().add( tableColumnIsInstantiable );
		tableColumnHasHistory = new TableColumn<IBusModelTableObj,Boolean>( "Has History" );
		tableColumnHasHistory.setCellValueFactory( new Callback<CellDataFeatures<IBusModelTableObj,Boolean>,ObservableValue<Boolean> >() {
			public ObservableValue<Boolean> call( CellDataFeatures<IBusModelTableObj, Boolean> p ) {
				IBusModelTableObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					boolean value = obj.getRequiredHasHistory();
					Boolean wrapped = Boolean.valueOf( value );
					ReadOnlyObjectWrapper<Boolean> observable = new ReadOnlyObjectWrapper<Boolean>();
					observable.setValue( wrapped );
					return( observable );
				}
			}
		});
		tableColumnHasHistory.setCellFactory( new Callback<TableColumn<IBusModelTableObj,Boolean>,TableCell<IBusModelTableObj,Boolean>>() {
			@Override public TableCell<IBusModelTableObj,Boolean> call(
				TableColumn<IBusModelTableObj,Boolean> arg)
			{
				return new CFBoolTableCell<IBusModelTableObj>();
			}
		});
		dataTable.getColumns().add( tableColumnHasHistory );
		tableColumnHasAuditColumns = new TableColumn<IBusModelTableObj,Boolean>( "Has Audit Columns" );
		tableColumnHasAuditColumns.setCellValueFactory( new Callback<CellDataFeatures<IBusModelTableObj,Boolean>,ObservableValue<Boolean> >() {
			public ObservableValue<Boolean> call( CellDataFeatures<IBusModelTableObj, Boolean> p ) {
				IBusModelTableObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					boolean value = obj.getRequiredHasAuditColumns();
					Boolean wrapped = Boolean.valueOf( value );
					ReadOnlyObjectWrapper<Boolean> observable = new ReadOnlyObjectWrapper<Boolean>();
					observable.setValue( wrapped );
					return( observable );
				}
			}
		});
		tableColumnHasAuditColumns.setCellFactory( new Callback<TableColumn<IBusModelTableObj,Boolean>,TableCell<IBusModelTableObj,Boolean>>() {
			@Override public TableCell<IBusModelTableObj,Boolean> call(
				TableColumn<IBusModelTableObj,Boolean> arg)
			{
				return new CFBoolTableCell<IBusModelTableObj>();
			}
		});
		dataTable.getColumns().add( tableColumnHasAuditColumns );
		tableColumnIsMutable = new TableColumn<IBusModelTableObj,Boolean>( "Is Mutable" );
		tableColumnIsMutable.setCellValueFactory( new Callback<CellDataFeatures<IBusModelTableObj,Boolean>,ObservableValue<Boolean> >() {
			public ObservableValue<Boolean> call( CellDataFeatures<IBusModelTableObj, Boolean> p ) {
				IBusModelTableObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					boolean value = obj.getRequiredIsMutable();
					Boolean wrapped = Boolean.valueOf( value );
					ReadOnlyObjectWrapper<Boolean> observable = new ReadOnlyObjectWrapper<Boolean>();
					observable.setValue( wrapped );
					return( observable );
				}
			}
		});
		tableColumnIsMutable.setCellFactory( new Callback<TableColumn<IBusModelTableObj,Boolean>,TableCell<IBusModelTableObj,Boolean>>() {
			@Override public TableCell<IBusModelTableObj,Boolean> call(
				TableColumn<IBusModelTableObj,Boolean> arg)
			{
				return new CFBoolTableCell<IBusModelTableObj>();
			}
		});
		dataTable.getColumns().add( tableColumnIsMutable );
		tableColumnIsServerOnly = new TableColumn<IBusModelTableObj,Boolean>( "Is Server Table Only" );
		tableColumnIsServerOnly.setCellValueFactory( new Callback<CellDataFeatures<IBusModelTableObj,Boolean>,ObservableValue<Boolean> >() {
			public ObservableValue<Boolean> call( CellDataFeatures<IBusModelTableObj, Boolean> p ) {
				IBusModelTableObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					boolean value = obj.getRequiredIsServerOnly();
					Boolean wrapped = Boolean.valueOf( value );
					ReadOnlyObjectWrapper<Boolean> observable = new ReadOnlyObjectWrapper<Boolean>();
					observable.setValue( wrapped );
					return( observable );
				}
			}
		});
		tableColumnIsServerOnly.setCellFactory( new Callback<TableColumn<IBusModelTableObj,Boolean>,TableCell<IBusModelTableObj,Boolean>>() {
			@Override public TableCell<IBusModelTableObj,Boolean> call(
				TableColumn<IBusModelTableObj,Boolean> arg)
			{
				return new CFBoolTableCell<IBusModelTableObj>();
			}
		});
		dataTable.getColumns().add( tableColumnIsServerOnly );
		tableColumnLoaderBehaviour = new TableColumn<IBusModelTableObj,IBusModelPubSchema.LoaderBehaviourEnum>( "Loader Behaviour" );
		tableColumnLoaderBehaviour.setCellValueFactory( new Callback<CellDataFeatures<IBusModelTableObj,IBusModelPubSchema.LoaderBehaviourEnum>,ObservableValue<IBusModelPubSchema.LoaderBehaviourEnum> >() {
			public ObservableValue<IBusModelPubSchema.LoaderBehaviourEnum> call( CellDataFeatures<IBusModelTableObj, IBusModelPubSchema.LoaderBehaviourEnum> p ) {
				IBusModelTableObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					IBusModelPubSchema.LoaderBehaviourEnum value = obj.getRequiredLoaderBehaviour();
					ReadOnlyObjectWrapper<IBusModelPubSchema.LoaderBehaviourEnum> observable = new ReadOnlyObjectWrapper<IBusModelPubSchema.LoaderBehaviourEnum>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnLoaderBehaviour.setCellFactory( new Callback<TableColumn<IBusModelTableObj,IBusModelPubSchema.LoaderBehaviourEnum>,TableCell<IBusModelTableObj,IBusModelPubSchema.LoaderBehaviourEnum>>() {
			@Override public TableCell<IBusModelTableObj,IBusModelPubSchema.LoaderBehaviourEnum> call(
				TableColumn<IBusModelTableObj,IBusModelPubSchema.LoaderBehaviourEnum> arg)
			{
				return new CFEnumTableCell<IBusModelTableObj,IBusModelSchema.LoaderBehaviourEnum>();
			}
		});
		dataTable.getColumns().add( tableColumnLoaderBehaviour );
		tableColumnSecScope = new TableColumn<IBusModelTableObj,IBusModelPubSchema.SecScopeEnum>( "Security Scope" );
		tableColumnSecScope.setCellValueFactory( new Callback<CellDataFeatures<IBusModelTableObj,IBusModelPubSchema.SecScopeEnum>,ObservableValue<IBusModelPubSchema.SecScopeEnum> >() {
			public ObservableValue<IBusModelPubSchema.SecScopeEnum> call( CellDataFeatures<IBusModelTableObj, IBusModelPubSchema.SecScopeEnum> p ) {
				IBusModelTableObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					IBusModelPubSchema.SecScopeEnum value = obj.getRequiredSecScope();
					ReadOnlyObjectWrapper<IBusModelPubSchema.SecScopeEnum> observable = new ReadOnlyObjectWrapper<IBusModelPubSchema.SecScopeEnum>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnSecScope.setCellFactory( new Callback<TableColumn<IBusModelTableObj,IBusModelPubSchema.SecScopeEnum>,TableCell<IBusModelTableObj,IBusModelPubSchema.SecScopeEnum>>() {
			@Override public TableCell<IBusModelTableObj,IBusModelPubSchema.SecScopeEnum> call(
				TableColumn<IBusModelTableObj,IBusModelPubSchema.SecScopeEnum> arg)
			{
				return new CFEnumTableCell<IBusModelTableObj,IBusModelSchema.SecScopeEnum>();
			}
		});
		dataTable.getColumns().add( tableColumnSecScope );
		tableColumnCodeVis = new TableColumn<IBusModelTableObj,IBusModelPubSchema.CodeVisibilityEnum>( "Table Code Visibility" );
		tableColumnCodeVis.setCellValueFactory( new Callback<CellDataFeatures<IBusModelTableObj,IBusModelPubSchema.CodeVisibilityEnum>,ObservableValue<IBusModelPubSchema.CodeVisibilityEnum> >() {
			public ObservableValue<IBusModelPubSchema.CodeVisibilityEnum> call( CellDataFeatures<IBusModelTableObj, IBusModelPubSchema.CodeVisibilityEnum> p ) {
				IBusModelTableObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					IBusModelPubSchema.CodeVisibilityEnum value = obj.getRequiredCodeVis();
					ReadOnlyObjectWrapper<IBusModelPubSchema.CodeVisibilityEnum> observable = new ReadOnlyObjectWrapper<IBusModelPubSchema.CodeVisibilityEnum>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnCodeVis.setCellFactory( new Callback<TableColumn<IBusModelTableObj,IBusModelPubSchema.CodeVisibilityEnum>,TableCell<IBusModelTableObj,IBusModelPubSchema.CodeVisibilityEnum>>() {
			@Override public TableCell<IBusModelTableObj,IBusModelPubSchema.CodeVisibilityEnum> call(
				TableColumn<IBusModelTableObj,IBusModelPubSchema.CodeVisibilityEnum> arg)
			{
				return new CFEnumTableCell<IBusModelTableObj,IBusModelSchema.CodeVisibilityEnum>();
			}
		});
		dataTable.getColumns().add( tableColumnCodeVis );
		tableColumnLookupDefSchema = new TableColumn<IBusModelTableObj, IBusModelSchemaDefObj>( "Defining Schema Definition" );
		tableColumnLookupDefSchema.setCellValueFactory( new Callback<CellDataFeatures<IBusModelTableObj,IBusModelSchemaDefObj>,ObservableValue<IBusModelSchemaDefObj> >() {
			public ObservableValue<IBusModelSchemaDefObj> call( CellDataFeatures<IBusModelTableObj, IBusModelSchemaDefObj> p ) {
				IBusModelTableObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					IBusModelSchemaDefObj ref = obj.getOptionalLookupDefSchema();
					ReadOnlyObjectWrapper<IBusModelSchemaDefObj> observable = new ReadOnlyObjectWrapper<IBusModelSchemaDefObj>();
					observable.setValue( ref );
					return( observable );
				}
			}
		});
		tableColumnLookupDefSchema.setCellFactory( new Callback<TableColumn<IBusModelTableObj,IBusModelSchemaDefObj>,TableCell<IBusModelTableObj,IBusModelSchemaDefObj>>() {
			@Override public TableCell<IBusModelTableObj,IBusModelSchemaDefObj> call(
				TableColumn<IBusModelTableObj,IBusModelSchemaDefObj> arg)
			{
				return new CFReferenceTableCell<IBusModelTableObj,IBusModelSchemaDefObj>();
			}
		});
		dataTable.getColumns().add( tableColumnLookupDefSchema );
		tableColumnLookupLookupIndex = new TableColumn<IBusModelTableObj, IBusModelIndexObj>( "Lookup Index" );
		tableColumnLookupLookupIndex.setCellValueFactory( new Callback<CellDataFeatures<IBusModelTableObj,IBusModelIndexObj>,ObservableValue<IBusModelIndexObj> >() {
			public ObservableValue<IBusModelIndexObj> call( CellDataFeatures<IBusModelTableObj, IBusModelIndexObj> p ) {
				IBusModelTableObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					IBusModelIndexObj ref = obj.getOptionalLookupLookupIndex();
					ReadOnlyObjectWrapper<IBusModelIndexObj> observable = new ReadOnlyObjectWrapper<IBusModelIndexObj>();
					observable.setValue( ref );
					return( observable );
				}
			}
		});
		tableColumnLookupLookupIndex.setCellFactory( new Callback<TableColumn<IBusModelTableObj,IBusModelIndexObj>,TableCell<IBusModelTableObj,IBusModelIndexObj>>() {
			@Override public TableCell<IBusModelTableObj,IBusModelIndexObj> call(
				TableColumn<IBusModelTableObj,IBusModelIndexObj> arg)
			{
				return new CFReferenceTableCell<IBusModelTableObj,IBusModelIndexObj>();
			}
		});
		dataTable.getColumns().add( tableColumnLookupLookupIndex );
		tableColumnLookupAltIndex = new TableColumn<IBusModelTableObj, IBusModelIndexObj>( "Alt Index" );
		tableColumnLookupAltIndex.setCellValueFactory( new Callback<CellDataFeatures<IBusModelTableObj,IBusModelIndexObj>,ObservableValue<IBusModelIndexObj> >() {
			public ObservableValue<IBusModelIndexObj> call( CellDataFeatures<IBusModelTableObj, IBusModelIndexObj> p ) {
				IBusModelTableObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					IBusModelIndexObj ref = obj.getOptionalLookupAltIndex();
					ReadOnlyObjectWrapper<IBusModelIndexObj> observable = new ReadOnlyObjectWrapper<IBusModelIndexObj>();
					observable.setValue( ref );
					return( observable );
				}
			}
		});
		tableColumnLookupAltIndex.setCellFactory( new Callback<TableColumn<IBusModelTableObj,IBusModelIndexObj>,TableCell<IBusModelTableObj,IBusModelIndexObj>>() {
			@Override public TableCell<IBusModelTableObj,IBusModelIndexObj> call(
				TableColumn<IBusModelTableObj,IBusModelIndexObj> arg)
			{
				return new CFReferenceTableCell<IBusModelTableObj,IBusModelIndexObj>();
			}
		});
		dataTable.getColumns().add( tableColumnLookupAltIndex );
		tableColumnLookupQualTable = new TableColumn<IBusModelTableObj, IBusModelTableObj>( "Qualifying Table" );
		tableColumnLookupQualTable.setCellValueFactory( new Callback<CellDataFeatures<IBusModelTableObj,IBusModelTableObj>,ObservableValue<IBusModelTableObj> >() {
			public ObservableValue<IBusModelTableObj> call( CellDataFeatures<IBusModelTableObj, IBusModelTableObj> p ) {
				IBusModelTableObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					IBusModelTableObj ref = obj.getOptionalLookupQualTable();
					ReadOnlyObjectWrapper<IBusModelTableObj> observable = new ReadOnlyObjectWrapper<IBusModelTableObj>();
					observable.setValue( ref );
					return( observable );
				}
			}
		});
		tableColumnLookupQualTable.setCellFactory( new Callback<TableColumn<IBusModelTableObj,IBusModelTableObj>,TableCell<IBusModelTableObj,IBusModelTableObj>>() {
			@Override public TableCell<IBusModelTableObj,IBusModelTableObj> call(
				TableColumn<IBusModelTableObj,IBusModelTableObj> arg)
			{
				return new CFReferenceTableCell<IBusModelTableObj,IBusModelTableObj>();
			}
		});
		dataTable.getColumns().add( tableColumnLookupQualTable );
		tableColumnLookupPrimaryIndex = new TableColumn<IBusModelTableObj, IBusModelIndexObj>( "Primary Index" );
		tableColumnLookupPrimaryIndex.setCellValueFactory( new Callback<CellDataFeatures<IBusModelTableObj,IBusModelIndexObj>,ObservableValue<IBusModelIndexObj> >() {
			public ObservableValue<IBusModelIndexObj> call( CellDataFeatures<IBusModelTableObj, IBusModelIndexObj> p ) {
				IBusModelTableObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					IBusModelIndexObj ref = obj.getOptionalLookupPrimaryIndex();
					ReadOnlyObjectWrapper<IBusModelIndexObj> observable = new ReadOnlyObjectWrapper<IBusModelIndexObj>();
					observable.setValue( ref );
					return( observable );
				}
			}
		});
		tableColumnLookupPrimaryIndex.setCellFactory( new Callback<TableColumn<IBusModelTableObj,IBusModelIndexObj>,TableCell<IBusModelTableObj,IBusModelIndexObj>>() {
			@Override public TableCell<IBusModelTableObj,IBusModelIndexObj> call(
				TableColumn<IBusModelTableObj,IBusModelIndexObj> arg)
			{
				return new CFReferenceTableCell<IBusModelTableObj,IBusModelIndexObj>();
			}
		});
		dataTable.getColumns().add( tableColumnLookupPrimaryIndex );
		dataTable.getSelectionModel().selectedItemProperty().addListener(
			new ChangeListener<IBusModelTableObj>() {
				@Override public void changed( ObservableValue<? extends IBusModelTableObj> observable,
					IBusModelTableObj oldValue,
					IBusModelTableObj newValue )
				{
					setJavaFXFocus( newValue );
					if( buttonChooseSelected != null ) {
						if( newValue != null ) {
							buttonChooseSelected.setDisable( false );
						}
						else {
							buttonChooseSelected.setDisable( true );
						}
					}
				}
			});
		hboxMenu = new CFHBox( 10 );
		buttonCancel = new CFButton();
		buttonCancel.setMinWidth( 200 );
		buttonCancel.setText( "Cancel" );
		buttonCancel.setOnAction( new EventHandler<ActionEvent>() {
			@Override public void handle( ActionEvent e ) {
				final String S_ProcName = "handle";
				try {
					cfFormManager.closeCurrentForm();
				}
				catch( Throwable t ) {
					CFConsole.formException( S_FormName, ((CFButton)e.getSource()).getText(), t );
				}
			}
		});
		hboxMenu.getChildren().add( buttonCancel );
		buttonChooseNone = new CFButton();
		buttonChooseNone.setMinWidth( 200 );
		buttonChooseNone.setText( "ChooseNone" );
		buttonChooseNone.setOnAction( new EventHandler<ActionEvent>() {
			@Override public void handle( ActionEvent e ) {
				final String S_ProcName = "handle";
				try {
					IBusModelSchemaObj schemaObj = (IBusModelSchemaObj)javafxSchema.getSchema();
					if( schemaObj == null ) {
						throw IYCFNullArgumentException.getService().getInstance( getClass(),
							S_ProcName,
							0,
							"schemaObj" );
					}
					invokeWhenChosen.choseTable( null );
					cfFormManager.closeCurrentForm();
				}
				catch( Throwable t ) {
					CFConsole.formException( S_FormName, ((CFButton)e.getSource()).getText(), t );
				}
			}
		});
		hboxMenu.getChildren().add( buttonChooseNone );
		buttonChooseSelected = new CFButton();
		buttonChooseSelected.setMinWidth( 200 );
		buttonChooseSelected.setText( "ChooseSelected" );
		buttonChooseSelected.setOnAction( new EventHandler<ActionEvent>() {
			@Override public void handle( ActionEvent e ) {
				final String S_ProcName = "handle";
				try {
					IBusModelSchemaObj schemaObj = (IBusModelSchemaObj)javafxSchema.getSchema();
					if( schemaObj == null ) {
						throw IYCFNullArgumentException.getService().getInstance( getClass(),
							S_ProcName,
							0,
							"schemaObj" );
					}
					IBusModelTableObj selectedInstance = getJavaFXFocusAsTable();
					invokeWhenChosen.choseTable( selectedInstance );
					cfFormManager.closeCurrentForm();
				}
				catch( Throwable t ) {
					CFConsole.formException( S_FormName, ((CFButton)e.getSource()).getText(), t );
				}
			}
		});
		hboxMenu.getChildren().add( buttonChooseSelected );
		if( argFocus != null ) {
			dataTable.getSelectionModel().select( argFocus );
		}

		scrollMenu = new ScrollPane();
		scrollMenu.setVbarPolicy( ScrollBarPolicy.NEVER );
		scrollMenu.setHbarPolicy( ScrollBarPolicy.AS_NEEDED );
		scrollMenu.setFitToHeight( true );
		scrollMenu.setContent( hboxMenu );

		setTop( scrollMenu );
		setCenter( dataTable );
		adjustListButtons();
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
		if( ( value == null ) || ( value instanceof IBusModelTableObj ) ) {
			super.setJavaFXFocus( value );
		}
		else {
			throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
				S_ProcName,
				"value",
				value,
				"IBusModelTableObj" );
		}
		if( dataTable == null ) {
			return;
		}
	}

	public IBusModelTableObj getJavaFXFocusAsTable() {
		return( (IBusModelTableObj)getJavaFXFocus() );
	}

	public void setJavaFXFocusAsTable( IBusModelTableObj value ) {
		setJavaFXFocus( value );
	}

	public class TableByQualNameComparator
	implements Comparator<IBusModelTableObj>
	{
		public TableByQualNameComparator() {
		}

		public int compare( IBusModelTableObj lhs, IBusModelTableObj rhs ) {
			if( lhs == null ) {
				if( rhs == null ) {
					return( 0 );
				}
				else {
					return( -1 );
				}
			}
			else if( rhs == null ) {
				return( 1 );
			}
			else {
				String lhsValue = lhs.getObjQualifiedName();
				String rhsValue = rhs.getObjQualifiedName();
				if( lhsValue == null ) {
					if( rhsValue == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhsValue == null ) {
					return( 1 );
				}
				else {
					return( lhsValue.compareTo( rhsValue ) );
				}
			}
		}
	}

	protected TableByQualNameComparator compareTableByQualName = new TableByQualNameComparator();

	public Collection<IBusModelTableObj> getJavaFXDataCollection() {
		return( javafxDataCollection );
	}

	public void setJavaFXDataCollection( Collection<IBusModelTableObj> value ) {
		final String S_ProcName = "setJavaFXDataCollection";
		javafxDataCollection = value;
		observableListOfTable = FXCollections.observableArrayList();
		if( javafxDataCollection != null ) {
				Iterator<IBusModelTableObj> iter = javafxDataCollection.iterator();
				while( iter.hasNext() ) {
					observableListOfTable.add( iter.next() );
				}
				observableListOfTable.sort( compareTableByQualName );
		}
		if( dataTable != null ) {
			dataTable.setItems( observableListOfTable );
			// Hack from stackoverflow to fix JavaFX TableView refresh issue
			((TableColumn)dataTable.getColumns().get(0)).setVisible( false );
			((TableColumn)dataTable.getColumns().get(0)).setVisible( true );
		}
	}

	public IBusModelSchemaDefObj getJavaFXContainer() {
		return( javafxContainer );
	}

	public void setJavaFXContainer( IBusModelSchemaDefObj value ) {
		javafxContainer = value;
	}

	public void adjustListButtons() {
		boolean enableState;
		IBusModelTableObj selectedObj = getJavaFXFocusAsTable();
		if( selectedObj == null ) {
			enableState = false;
		}
		else {
			enableState = true;
		}

		if( buttonChooseSelected != null ) {
			buttonChooseSelected.setDisable( ! enableState );
		}
		if( buttonChooseNone != null ) {
			buttonChooseNone.setDisable( false );
		}
		if( buttonCancel != null ) {
			buttonCancel.setDisable( false );
		}

	}
}

