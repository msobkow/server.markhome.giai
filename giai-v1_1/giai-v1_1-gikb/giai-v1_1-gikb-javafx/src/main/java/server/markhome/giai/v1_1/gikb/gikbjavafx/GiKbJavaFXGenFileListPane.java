// Description: Java 25 JavaFX List of Obj Pane implementation for GenFile.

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
import java.util.*;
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
import server.markhome.giai.v1_1.gikb.gikb.*;
import server.markhome.giai.v1_1.gikb.gikbobj.*;

/**
 *	GiKbJavaFXGenFileListPane JavaFX List of Obj Pane implementation
 *	for GenFile.
 */
public class GiKbJavaFXGenFileListPane
extends CFBorderPane
implements IGiKbJavaFXGenFilePaneList
{
	public static String S_FormName = "List Generation File";
	protected IGiKbJavaFXSchema javafxSchema = null;
	protected Collection<IGiKbGenFileObj> javafxDataCollection = null;
	protected ObservableList<IGiKbGenFileObj> observableListOfGenFile = null;
	protected ScrollPane scrollMenu = null;
	protected CFHBox hboxMenu = null;
	protected CFButton buttonAddGenFile = null;
	protected CFButton buttonViewSelected = null;
	protected CFButton buttonEditSelected = null;
	protected CFButton buttonDeleteSelected = null;
	protected TableView<IGiKbGenFileObj> dataTable = null;
	protected TableColumn<IGiKbGenFileObj, Long> tableColumnItemId = null;
	protected TableColumn<IGiKbGenFileObj, String> tableColumnName = null;
	protected TableColumn<IGiKbGenFileObj, Long> tableColumnGelExecutableTenantId = null;
	protected TableColumn<IGiKbGenFileObj, Long> tableColumnGelExecutableGelCacheId = null;
	protected TableColumn<IGiKbGenFileObj, Long> tableColumnGelExecutableId = null;
	protected TableColumn<IGiKbGenFileObj, String> tableColumnDefinedNear = null;
	protected TableColumn<IGiKbGenFileObj, String> tableColumnBody = null;
	protected TableColumn<IGiKbGenFileObj, Long> tableColumnBodyTenantId = null;
	protected TableColumn<IGiKbGenFileObj, Long> tableColumnBodyGelCacheId = null;
	protected TableColumn<IGiKbGenFileObj, Long> tableColumnBodyGelId = null;
	protected TableColumn<IGiKbGenFileObj, String> tableColumnGenerateOnce = null;
	protected TableColumn<IGiKbGenFileObj, String> tableColumnSourceBundle = null;
	protected TableColumn<IGiKbGenFileObj, Long> tableColumnSourceBundleTenantId = null;
	protected TableColumn<IGiKbGenFileObj, Long> tableColumnSourceBundleGelCacheId = null;
	protected TableColumn<IGiKbGenFileObj, Long> tableColumnSourceBundleGelId = null;
	protected TableColumn<IGiKbGenFileObj, String> tableColumnModuleName = null;
	protected TableColumn<IGiKbGenFileObj, Long> tableColumnModuleNameTenantId = null;
	protected TableColumn<IGiKbGenFileObj, Long> tableColumnModuleNameGelCacheId = null;
	protected TableColumn<IGiKbGenFileObj, Long> tableColumnModuleNameGelId = null;
	protected TableColumn<IGiKbGenFileObj, String> tableColumnBasePackageName = null;
	protected TableColumn<IGiKbGenFileObj, Long> tableColumnBasePackageTenantId = null;
	protected TableColumn<IGiKbGenFileObj, Long> tableColumnBasePackageGelCacheId = null;
	protected TableColumn<IGiKbGenFileObj, Long> tableColumnBasePackageGelId = null;
	protected TableColumn<IGiKbGenFileObj, String> tableColumnSubPackageName = null;
	protected TableColumn<IGiKbGenFileObj, Long> tableColumnSubPackageTenantId = null;
	protected TableColumn<IGiKbGenFileObj, Long> tableColumnSubPackageGelCacheId = null;
	protected TableColumn<IGiKbGenFileObj, Long> tableColumnSubPackageGelId = null;
	protected TableColumn<IGiKbGenFileObj, String> tableColumnExpansionClassName = null;
	protected TableColumn<IGiKbGenFileObj, Long> tableColumnExpansionClassNameTenantId = null;
	protected TableColumn<IGiKbGenFileObj, Long> tableColumnExpansionClassNameGelCacheId = null;
	protected TableColumn<IGiKbGenFileObj, Long> tableColumnExpansionClassNameGelId = null;
	protected TableColumn<IGiKbGenFileObj, String> tableColumnExpansionKeyName = null;
	protected TableColumn<IGiKbGenFileObj, Long> tableColumnExpansionKeyNameTenantId = null;
	protected TableColumn<IGiKbGenFileObj, Long> tableColumnExpansionKeyNameGelCacheId = null;
	protected TableColumn<IGiKbGenFileObj, Long> tableColumnExpansionKeyNameGelId = null;
	protected TableColumn<IGiKbGenFileObj, String> tableColumnExpansionFileName = null;
	protected TableColumn<IGiKbGenFileObj, Long> tableColumnExpansionFileNameTenantId = null;
	protected TableColumn<IGiKbGenFileObj, Long> tableColumnExpansionFileNameGelCacheId = null;
	protected TableColumn<IGiKbGenFileObj, Long> tableColumnExpansionFileNameGelId = null;
	protected TableColumn<IGiKbGenFileObj, IGiKbRuleTypeObj> tableColumnLookupRuleType = null;
	protected TableColumn<IGiKbGenFileObj, IGiKbToolSetObj> tableColumnLookupToolSet = null;
	protected TableColumn<IGiKbGenFileObj, IGiKbDefClassObj> tableColumnLookupScopeDef = null;
	protected TableColumn<IGiKbGenFileObj, IGiKbDefClassObj> tableColumnLookupGenDef = null;
	protected TableColumn<IGiKbGenFileObj, IGiKbGenItemObj> tableColumnLookupProbe = null;

	public final String S_ColumnNames[] = { "Name" };
	protected ICFFormManager cfFormManager = null;
	protected boolean javafxIsInitializing = true;
	protected boolean javafxSortByChain = false;
	protected IGiKbRuleCartObj javafxContainer = null;
	protected ICFRefreshCallback javafxRefreshCallback = null;
	class ViewEditClosedCallback implements ICFFormClosedCallback {
		public ViewEditClosedCallback() {
		}

		@Override
		public void formClosed( ICFLibAnyObj affectedObject ) {
			if( affectedObject != null ) {
				refreshMe();
			}
		}
	}

	protected ViewEditClosedCallback viewEditClosedCallback = null;

	public ICFFormClosedCallback getViewEditClosedCallback() {
		if( viewEditClosedCallback == null ) {
			viewEditClosedCallback = new ViewEditClosedCallback();
		}
		return( viewEditClosedCallback );
	}

	class DeleteCallback implements ICFDeleteCallback {
		public DeleteCallback() {
		}
		@Override
		public void deleted( ICFLibAnyObj deletedObject ) {
			if( deletedObject != null ) {
				refreshMe();
			}
		}

		@Override
		public void formClosed( ICFLibAnyObj affectedObject ) {
			if( affectedObject != null ) {
				refreshMe();
			}
		}
	}

	protected DeleteCallback deleteCallback = null;

	public ICFDeleteCallback getDeleteCallback() {
		if( deleteCallback == null ) {
			deleteCallback = new DeleteCallback();
		}
		return( deleteCallback );
	}


	public GiKbJavaFXGenFileListPane( ICFFormManager formManager,
		IGiKbJavaFXSchema argSchema,
		IGiKbRuleCartObj argContainer,
		IGiKbGenFileObj argFocus,
		Collection<IGiKbGenFileObj> argDataCollection,
		ICFRefreshCallback refreshCallback,
		boolean sortByChain )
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
		// argFocus is optional; focus may be set later during execution as
		// conditions of the runtime change.
		javafxSchema = argSchema;
		javaFXFocus = argFocus;
		javafxContainer = argContainer;
		javafxRefreshCallback = refreshCallback;
		javafxSortByChain = sortByChain;
		setJavaFXDataCollection( argDataCollection );
		dataTable = new TableView<IGiKbGenFileObj>();
		tableColumnItemId = new TableColumn<IGiKbGenFileObj,Long>( "Item Id" );
		tableColumnItemId.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenFileObj,Long>,ObservableValue<Long> >() {
			public ObservableValue<Long> call( CellDataFeatures<IGiKbGenFileObj, Long> p ) {
				IGiKbGenItemObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					long value = obj.getRequiredItemId();
					Long wrapped = Long.valueOf( value );
					ReadOnlyObjectWrapper<Long> observable = new ReadOnlyObjectWrapper<Long>();
					observable.setValue( wrapped );
					return( observable );
				}
			}
		});
		tableColumnItemId.setCellFactory( new Callback<TableColumn<IGiKbGenFileObj,Long>,TableCell<IGiKbGenFileObj,Long>>() {
			@Override public TableCell<IGiKbGenFileObj,Long> call(
				TableColumn<IGiKbGenFileObj,Long> arg)
			{
				return new CFInt64TableCell<IGiKbGenFileObj>();
			}
		});
		dataTable.getColumns().add( tableColumnItemId );
		tableColumnName = new TableColumn<IGiKbGenFileObj,String>( "Name" );
		tableColumnName.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenFileObj,String>,ObservableValue<String> >() {
			public ObservableValue<String> call( CellDataFeatures<IGiKbGenFileObj, String> p ) {
				IGiKbGenItemObj obj = p.getValue();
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
		tableColumnName.setCellFactory( new Callback<TableColumn<IGiKbGenFileObj,String>,TableCell<IGiKbGenFileObj,String>>() {
			@Override public TableCell<IGiKbGenFileObj,String> call(
				TableColumn<IGiKbGenFileObj,String> arg)
			{
				return new CFStringTableCell<IGiKbGenFileObj>();
			}
		});
		dataTable.getColumns().add( tableColumnName );
		tableColumnGelExecutableTenantId = new TableColumn<IGiKbGenFileObj,Long>( "GelExecutableTenantId" );
		tableColumnGelExecutableTenantId.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenFileObj,Long>,ObservableValue<Long> >() {
			public ObservableValue<Long> call( CellDataFeatures<IGiKbGenFileObj, Long> p ) {
				IGiKbGenItemObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					Long value = obj.getOptionalGelExecutableTenantId();
					ReadOnlyObjectWrapper<Long> observable = new ReadOnlyObjectWrapper<Long>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnGelExecutableTenantId.setCellFactory( new Callback<TableColumn<IGiKbGenFileObj,Long>,TableCell<IGiKbGenFileObj,Long>>() {
			@Override public TableCell<IGiKbGenFileObj,Long> call(
				TableColumn<IGiKbGenFileObj,Long> arg)
			{
				return new CFInt64TableCell<IGiKbGenFileObj>();
			}
		});
		dataTable.getColumns().add( tableColumnGelExecutableTenantId );
		tableColumnGelExecutableGelCacheId = new TableColumn<IGiKbGenFileObj,Long>( "GelCache Id" );
		tableColumnGelExecutableGelCacheId.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenFileObj,Long>,ObservableValue<Long> >() {
			public ObservableValue<Long> call( CellDataFeatures<IGiKbGenFileObj, Long> p ) {
				IGiKbGenItemObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					Long value = obj.getOptionalGelExecutableGelCacheId();
					ReadOnlyObjectWrapper<Long> observable = new ReadOnlyObjectWrapper<Long>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnGelExecutableGelCacheId.setCellFactory( new Callback<TableColumn<IGiKbGenFileObj,Long>,TableCell<IGiKbGenFileObj,Long>>() {
			@Override public TableCell<IGiKbGenFileObj,Long> call(
				TableColumn<IGiKbGenFileObj,Long> arg)
			{
				return new CFInt64TableCell<IGiKbGenFileObj>();
			}
		});
		dataTable.getColumns().add( tableColumnGelExecutableGelCacheId );
		tableColumnGelExecutableId = new TableColumn<IGiKbGenFileObj,Long>( "GEL Executable Id" );
		tableColumnGelExecutableId.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenFileObj,Long>,ObservableValue<Long> >() {
			public ObservableValue<Long> call( CellDataFeatures<IGiKbGenFileObj, Long> p ) {
				IGiKbGenItemObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					Long value = obj.getOptionalGelExecutableId();
					ReadOnlyObjectWrapper<Long> observable = new ReadOnlyObjectWrapper<Long>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnGelExecutableId.setCellFactory( new Callback<TableColumn<IGiKbGenFileObj,Long>,TableCell<IGiKbGenFileObj,Long>>() {
			@Override public TableCell<IGiKbGenFileObj,Long> call(
				TableColumn<IGiKbGenFileObj,Long> arg)
			{
				return new CFInt64TableCell<IGiKbGenFileObj>();
			}
		});
		dataTable.getColumns().add( tableColumnGelExecutableId );
		tableColumnDefinedNear = new TableColumn<IGiKbGenFileObj,String>( "Defined Near" );
		tableColumnDefinedNear.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenFileObj,String>,ObservableValue<String> >() {
			public ObservableValue<String> call( CellDataFeatures<IGiKbGenFileObj, String> p ) {
				IGiKbGenRuleObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					String value = obj.getRequiredDefinedNear();
					ReadOnlyObjectWrapper<String> observable = new ReadOnlyObjectWrapper<String>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnDefinedNear.setCellFactory( new Callback<TableColumn<IGiKbGenFileObj,String>,TableCell<IGiKbGenFileObj,String>>() {
			@Override public TableCell<IGiKbGenFileObj,String> call(
				TableColumn<IGiKbGenFileObj,String> arg)
			{
				return new CFStringTableCell<IGiKbGenFileObj>();
			}
		});
		dataTable.getColumns().add( tableColumnDefinedNear );
		tableColumnBody = new TableColumn<IGiKbGenFileObj,String>( "Body" );
		tableColumnBody.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenFileObj,String>,ObservableValue<String> >() {
			public ObservableValue<String> call( CellDataFeatures<IGiKbGenFileObj, String> p ) {
				IGiKbGenRuleObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					String value = obj.getRequiredBody();
					ReadOnlyObjectWrapper<String> observable = new ReadOnlyObjectWrapper<String>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnBody.setCellFactory( new Callback<TableColumn<IGiKbGenFileObj,String>,TableCell<IGiKbGenFileObj,String>>() {
			@Override public TableCell<IGiKbGenFileObj,String> call(
				TableColumn<IGiKbGenFileObj,String> arg)
			{
				return new CFTextTableCell<IGiKbGenFileObj>();
			}
		});
		dataTable.getColumns().add( tableColumnBody );
		tableColumnBodyTenantId = new TableColumn<IGiKbGenFileObj,Long>( "BodyTenantId" );
		tableColumnBodyTenantId.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenFileObj,Long>,ObservableValue<Long> >() {
			public ObservableValue<Long> call( CellDataFeatures<IGiKbGenFileObj, Long> p ) {
				IGiKbGenRuleObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					Long value = obj.getOptionalBodyTenantId();
					ReadOnlyObjectWrapper<Long> observable = new ReadOnlyObjectWrapper<Long>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnBodyTenantId.setCellFactory( new Callback<TableColumn<IGiKbGenFileObj,Long>,TableCell<IGiKbGenFileObj,Long>>() {
			@Override public TableCell<IGiKbGenFileObj,Long> call(
				TableColumn<IGiKbGenFileObj,Long> arg)
			{
				return new CFInt64TableCell<IGiKbGenFileObj>();
			}
		});
		dataTable.getColumns().add( tableColumnBodyTenantId );
		tableColumnBodyGelCacheId = new TableColumn<IGiKbGenFileObj,Long>( "BodyGelCacheId" );
		tableColumnBodyGelCacheId.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenFileObj,Long>,ObservableValue<Long> >() {
			public ObservableValue<Long> call( CellDataFeatures<IGiKbGenFileObj, Long> p ) {
				IGiKbGenRuleObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					Long value = obj.getOptionalBodyGelCacheId();
					ReadOnlyObjectWrapper<Long> observable = new ReadOnlyObjectWrapper<Long>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnBodyGelCacheId.setCellFactory( new Callback<TableColumn<IGiKbGenFileObj,Long>,TableCell<IGiKbGenFileObj,Long>>() {
			@Override public TableCell<IGiKbGenFileObj,Long> call(
				TableColumn<IGiKbGenFileObj,Long> arg)
			{
				return new CFInt64TableCell<IGiKbGenFileObj>();
			}
		});
		dataTable.getColumns().add( tableColumnBodyGelCacheId );
		tableColumnBodyGelId = new TableColumn<IGiKbGenFileObj,Long>( "BodyGelId" );
		tableColumnBodyGelId.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenFileObj,Long>,ObservableValue<Long> >() {
			public ObservableValue<Long> call( CellDataFeatures<IGiKbGenFileObj, Long> p ) {
				IGiKbGenRuleObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					Long value = obj.getOptionalBodyGelId();
					ReadOnlyObjectWrapper<Long> observable = new ReadOnlyObjectWrapper<Long>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnBodyGelId.setCellFactory( new Callback<TableColumn<IGiKbGenFileObj,Long>,TableCell<IGiKbGenFileObj,Long>>() {
			@Override public TableCell<IGiKbGenFileObj,Long> call(
				TableColumn<IGiKbGenFileObj,Long> arg)
			{
				return new CFInt64TableCell<IGiKbGenFileObj>();
			}
		});
		dataTable.getColumns().add( tableColumnBodyGelId );
		tableColumnGenerateOnce = new TableColumn<IGiKbGenFileObj,String>( "Generate Once" );
		tableColumnGenerateOnce.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenFileObj,String>,ObservableValue<String> >() {
			public ObservableValue<String> call( CellDataFeatures<IGiKbGenFileObj, String> p ) {
				IGiKbGenFileObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					String value = obj.getOptionalGenerateOnce();
					ReadOnlyObjectWrapper<String> observable = new ReadOnlyObjectWrapper<String>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnGenerateOnce.setCellFactory( new Callback<TableColumn<IGiKbGenFileObj,String>,TableCell<IGiKbGenFileObj,String>>() {
			@Override public TableCell<IGiKbGenFileObj,String> call(
				TableColumn<IGiKbGenFileObj,String> arg)
			{
				return new CFStringTableCell<IGiKbGenFileObj>();
			}
		});
		dataTable.getColumns().add( tableColumnGenerateOnce );
		tableColumnSourceBundle = new TableColumn<IGiKbGenFileObj,String>( "Source Bundle" );
		tableColumnSourceBundle.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenFileObj,String>,ObservableValue<String> >() {
			public ObservableValue<String> call( CellDataFeatures<IGiKbGenFileObj, String> p ) {
				IGiKbGenFileObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					String value = obj.getOptionalSourceBundle();
					ReadOnlyObjectWrapper<String> observable = new ReadOnlyObjectWrapper<String>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnSourceBundle.setCellFactory( new Callback<TableColumn<IGiKbGenFileObj,String>,TableCell<IGiKbGenFileObj,String>>() {
			@Override public TableCell<IGiKbGenFileObj,String> call(
				TableColumn<IGiKbGenFileObj,String> arg)
			{
				return new CFStringTableCell<IGiKbGenFileObj>();
			}
		});
		dataTable.getColumns().add( tableColumnSourceBundle );
		tableColumnSourceBundleTenantId = new TableColumn<IGiKbGenFileObj,Long>( "SourceBundleTenantId" );
		tableColumnSourceBundleTenantId.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenFileObj,Long>,ObservableValue<Long> >() {
			public ObservableValue<Long> call( CellDataFeatures<IGiKbGenFileObj, Long> p ) {
				IGiKbGenFileObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					Long value = obj.getOptionalSourceBundleTenantId();
					ReadOnlyObjectWrapper<Long> observable = new ReadOnlyObjectWrapper<Long>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnSourceBundleTenantId.setCellFactory( new Callback<TableColumn<IGiKbGenFileObj,Long>,TableCell<IGiKbGenFileObj,Long>>() {
			@Override public TableCell<IGiKbGenFileObj,Long> call(
				TableColumn<IGiKbGenFileObj,Long> arg)
			{
				return new CFInt64TableCell<IGiKbGenFileObj>();
			}
		});
		dataTable.getColumns().add( tableColumnSourceBundleTenantId );
		tableColumnSourceBundleGelCacheId = new TableColumn<IGiKbGenFileObj,Long>( "SourceBundleGelCacheId" );
		tableColumnSourceBundleGelCacheId.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenFileObj,Long>,ObservableValue<Long> >() {
			public ObservableValue<Long> call( CellDataFeatures<IGiKbGenFileObj, Long> p ) {
				IGiKbGenFileObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					Long value = obj.getOptionalSourceBundleGelCacheId();
					ReadOnlyObjectWrapper<Long> observable = new ReadOnlyObjectWrapper<Long>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnSourceBundleGelCacheId.setCellFactory( new Callback<TableColumn<IGiKbGenFileObj,Long>,TableCell<IGiKbGenFileObj,Long>>() {
			@Override public TableCell<IGiKbGenFileObj,Long> call(
				TableColumn<IGiKbGenFileObj,Long> arg)
			{
				return new CFInt64TableCell<IGiKbGenFileObj>();
			}
		});
		dataTable.getColumns().add( tableColumnSourceBundleGelCacheId );
		tableColumnSourceBundleGelId = new TableColumn<IGiKbGenFileObj,Long>( "SourceBundleGelId" );
		tableColumnSourceBundleGelId.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenFileObj,Long>,ObservableValue<Long> >() {
			public ObservableValue<Long> call( CellDataFeatures<IGiKbGenFileObj, Long> p ) {
				IGiKbGenFileObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					Long value = obj.getOptionalSourceBundleGelId();
					ReadOnlyObjectWrapper<Long> observable = new ReadOnlyObjectWrapper<Long>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnSourceBundleGelId.setCellFactory( new Callback<TableColumn<IGiKbGenFileObj,Long>,TableCell<IGiKbGenFileObj,Long>>() {
			@Override public TableCell<IGiKbGenFileObj,Long> call(
				TableColumn<IGiKbGenFileObj,Long> arg)
			{
				return new CFInt64TableCell<IGiKbGenFileObj>();
			}
		});
		dataTable.getColumns().add( tableColumnSourceBundleGelId );
		tableColumnModuleName = new TableColumn<IGiKbGenFileObj,String>( "ModuleName" );
		tableColumnModuleName.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenFileObj,String>,ObservableValue<String> >() {
			public ObservableValue<String> call( CellDataFeatures<IGiKbGenFileObj, String> p ) {
				IGiKbGenFileObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					String value = obj.getOptionalModuleName();
					ReadOnlyObjectWrapper<String> observable = new ReadOnlyObjectWrapper<String>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnModuleName.setCellFactory( new Callback<TableColumn<IGiKbGenFileObj,String>,TableCell<IGiKbGenFileObj,String>>() {
			@Override public TableCell<IGiKbGenFileObj,String> call(
				TableColumn<IGiKbGenFileObj,String> arg)
			{
				return new CFStringTableCell<IGiKbGenFileObj>();
			}
		});
		dataTable.getColumns().add( tableColumnModuleName );
		tableColumnModuleNameTenantId = new TableColumn<IGiKbGenFileObj,Long>( "ModuleNameTenantId" );
		tableColumnModuleNameTenantId.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenFileObj,Long>,ObservableValue<Long> >() {
			public ObservableValue<Long> call( CellDataFeatures<IGiKbGenFileObj, Long> p ) {
				IGiKbGenFileObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					Long value = obj.getOptionalModuleNameTenantId();
					ReadOnlyObjectWrapper<Long> observable = new ReadOnlyObjectWrapper<Long>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnModuleNameTenantId.setCellFactory( new Callback<TableColumn<IGiKbGenFileObj,Long>,TableCell<IGiKbGenFileObj,Long>>() {
			@Override public TableCell<IGiKbGenFileObj,Long> call(
				TableColumn<IGiKbGenFileObj,Long> arg)
			{
				return new CFInt64TableCell<IGiKbGenFileObj>();
			}
		});
		dataTable.getColumns().add( tableColumnModuleNameTenantId );
		tableColumnModuleNameGelCacheId = new TableColumn<IGiKbGenFileObj,Long>( "ModuleNameGelCacheId" );
		tableColumnModuleNameGelCacheId.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenFileObj,Long>,ObservableValue<Long> >() {
			public ObservableValue<Long> call( CellDataFeatures<IGiKbGenFileObj, Long> p ) {
				IGiKbGenFileObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					Long value = obj.getOptionalModuleNameGelCacheId();
					ReadOnlyObjectWrapper<Long> observable = new ReadOnlyObjectWrapper<Long>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnModuleNameGelCacheId.setCellFactory( new Callback<TableColumn<IGiKbGenFileObj,Long>,TableCell<IGiKbGenFileObj,Long>>() {
			@Override public TableCell<IGiKbGenFileObj,Long> call(
				TableColumn<IGiKbGenFileObj,Long> arg)
			{
				return new CFInt64TableCell<IGiKbGenFileObj>();
			}
		});
		dataTable.getColumns().add( tableColumnModuleNameGelCacheId );
		tableColumnModuleNameGelId = new TableColumn<IGiKbGenFileObj,Long>( "ModuleNameGelId" );
		tableColumnModuleNameGelId.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenFileObj,Long>,ObservableValue<Long> >() {
			public ObservableValue<Long> call( CellDataFeatures<IGiKbGenFileObj, Long> p ) {
				IGiKbGenFileObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					Long value = obj.getOptionalModuleNameGelId();
					ReadOnlyObjectWrapper<Long> observable = new ReadOnlyObjectWrapper<Long>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnModuleNameGelId.setCellFactory( new Callback<TableColumn<IGiKbGenFileObj,Long>,TableCell<IGiKbGenFileObj,Long>>() {
			@Override public TableCell<IGiKbGenFileObj,Long> call(
				TableColumn<IGiKbGenFileObj,Long> arg)
			{
				return new CFInt64TableCell<IGiKbGenFileObj>();
			}
		});
		dataTable.getColumns().add( tableColumnModuleNameGelId );
		tableColumnBasePackageName = new TableColumn<IGiKbGenFileObj,String>( "Base Package Name" );
		tableColumnBasePackageName.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenFileObj,String>,ObservableValue<String> >() {
			public ObservableValue<String> call( CellDataFeatures<IGiKbGenFileObj, String> p ) {
				IGiKbGenFileObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					String value = obj.getOptionalBasePackageName();
					ReadOnlyObjectWrapper<String> observable = new ReadOnlyObjectWrapper<String>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnBasePackageName.setCellFactory( new Callback<TableColumn<IGiKbGenFileObj,String>,TableCell<IGiKbGenFileObj,String>>() {
			@Override public TableCell<IGiKbGenFileObj,String> call(
				TableColumn<IGiKbGenFileObj,String> arg)
			{
				return new CFStringTableCell<IGiKbGenFileObj>();
			}
		});
		dataTable.getColumns().add( tableColumnBasePackageName );
		tableColumnBasePackageTenantId = new TableColumn<IGiKbGenFileObj,Long>( "BasePackageTenantId" );
		tableColumnBasePackageTenantId.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenFileObj,Long>,ObservableValue<Long> >() {
			public ObservableValue<Long> call( CellDataFeatures<IGiKbGenFileObj, Long> p ) {
				IGiKbGenFileObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					Long value = obj.getOptionalBasePackageTenantId();
					ReadOnlyObjectWrapper<Long> observable = new ReadOnlyObjectWrapper<Long>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnBasePackageTenantId.setCellFactory( new Callback<TableColumn<IGiKbGenFileObj,Long>,TableCell<IGiKbGenFileObj,Long>>() {
			@Override public TableCell<IGiKbGenFileObj,Long> call(
				TableColumn<IGiKbGenFileObj,Long> arg)
			{
				return new CFInt64TableCell<IGiKbGenFileObj>();
			}
		});
		dataTable.getColumns().add( tableColumnBasePackageTenantId );
		tableColumnBasePackageGelCacheId = new TableColumn<IGiKbGenFileObj,Long>( "BasePackageGelCacheId" );
		tableColumnBasePackageGelCacheId.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenFileObj,Long>,ObservableValue<Long> >() {
			public ObservableValue<Long> call( CellDataFeatures<IGiKbGenFileObj, Long> p ) {
				IGiKbGenFileObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					Long value = obj.getOptionalBasePackageGelCacheId();
					ReadOnlyObjectWrapper<Long> observable = new ReadOnlyObjectWrapper<Long>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnBasePackageGelCacheId.setCellFactory( new Callback<TableColumn<IGiKbGenFileObj,Long>,TableCell<IGiKbGenFileObj,Long>>() {
			@Override public TableCell<IGiKbGenFileObj,Long> call(
				TableColumn<IGiKbGenFileObj,Long> arg)
			{
				return new CFInt64TableCell<IGiKbGenFileObj>();
			}
		});
		dataTable.getColumns().add( tableColumnBasePackageGelCacheId );
		tableColumnBasePackageGelId = new TableColumn<IGiKbGenFileObj,Long>( "BasePackageGelId" );
		tableColumnBasePackageGelId.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenFileObj,Long>,ObservableValue<Long> >() {
			public ObservableValue<Long> call( CellDataFeatures<IGiKbGenFileObj, Long> p ) {
				IGiKbGenFileObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					Long value = obj.getOptionalBasePackageGelId();
					ReadOnlyObjectWrapper<Long> observable = new ReadOnlyObjectWrapper<Long>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnBasePackageGelId.setCellFactory( new Callback<TableColumn<IGiKbGenFileObj,Long>,TableCell<IGiKbGenFileObj,Long>>() {
			@Override public TableCell<IGiKbGenFileObj,Long> call(
				TableColumn<IGiKbGenFileObj,Long> arg)
			{
				return new CFInt64TableCell<IGiKbGenFileObj>();
			}
		});
		dataTable.getColumns().add( tableColumnBasePackageGelId );
		tableColumnSubPackageName = new TableColumn<IGiKbGenFileObj,String>( "Sub Package Name" );
		tableColumnSubPackageName.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenFileObj,String>,ObservableValue<String> >() {
			public ObservableValue<String> call( CellDataFeatures<IGiKbGenFileObj, String> p ) {
				IGiKbGenFileObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					String value = obj.getOptionalSubPackageName();
					ReadOnlyObjectWrapper<String> observable = new ReadOnlyObjectWrapper<String>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnSubPackageName.setCellFactory( new Callback<TableColumn<IGiKbGenFileObj,String>,TableCell<IGiKbGenFileObj,String>>() {
			@Override public TableCell<IGiKbGenFileObj,String> call(
				TableColumn<IGiKbGenFileObj,String> arg)
			{
				return new CFStringTableCell<IGiKbGenFileObj>();
			}
		});
		dataTable.getColumns().add( tableColumnSubPackageName );
		tableColumnSubPackageTenantId = new TableColumn<IGiKbGenFileObj,Long>( "SubPackageTenantId" );
		tableColumnSubPackageTenantId.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenFileObj,Long>,ObservableValue<Long> >() {
			public ObservableValue<Long> call( CellDataFeatures<IGiKbGenFileObj, Long> p ) {
				IGiKbGenFileObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					Long value = obj.getOptionalSubPackageTenantId();
					ReadOnlyObjectWrapper<Long> observable = new ReadOnlyObjectWrapper<Long>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnSubPackageTenantId.setCellFactory( new Callback<TableColumn<IGiKbGenFileObj,Long>,TableCell<IGiKbGenFileObj,Long>>() {
			@Override public TableCell<IGiKbGenFileObj,Long> call(
				TableColumn<IGiKbGenFileObj,Long> arg)
			{
				return new CFInt64TableCell<IGiKbGenFileObj>();
			}
		});
		dataTable.getColumns().add( tableColumnSubPackageTenantId );
		tableColumnSubPackageGelCacheId = new TableColumn<IGiKbGenFileObj,Long>( "SubPackageGelCacheId" );
		tableColumnSubPackageGelCacheId.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenFileObj,Long>,ObservableValue<Long> >() {
			public ObservableValue<Long> call( CellDataFeatures<IGiKbGenFileObj, Long> p ) {
				IGiKbGenFileObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					Long value = obj.getOptionalSubPackageGelCacheId();
					ReadOnlyObjectWrapper<Long> observable = new ReadOnlyObjectWrapper<Long>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnSubPackageGelCacheId.setCellFactory( new Callback<TableColumn<IGiKbGenFileObj,Long>,TableCell<IGiKbGenFileObj,Long>>() {
			@Override public TableCell<IGiKbGenFileObj,Long> call(
				TableColumn<IGiKbGenFileObj,Long> arg)
			{
				return new CFInt64TableCell<IGiKbGenFileObj>();
			}
		});
		dataTable.getColumns().add( tableColumnSubPackageGelCacheId );
		tableColumnSubPackageGelId = new TableColumn<IGiKbGenFileObj,Long>( "SubPackageGelId" );
		tableColumnSubPackageGelId.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenFileObj,Long>,ObservableValue<Long> >() {
			public ObservableValue<Long> call( CellDataFeatures<IGiKbGenFileObj, Long> p ) {
				IGiKbGenFileObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					Long value = obj.getOptionalSubPackageGelId();
					ReadOnlyObjectWrapper<Long> observable = new ReadOnlyObjectWrapper<Long>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnSubPackageGelId.setCellFactory( new Callback<TableColumn<IGiKbGenFileObj,Long>,TableCell<IGiKbGenFileObj,Long>>() {
			@Override public TableCell<IGiKbGenFileObj,Long> call(
				TableColumn<IGiKbGenFileObj,Long> arg)
			{
				return new CFInt64TableCell<IGiKbGenFileObj>();
			}
		});
		dataTable.getColumns().add( tableColumnSubPackageGelId );
		tableColumnExpansionClassName = new TableColumn<IGiKbGenFileObj,String>( "Expansion Class Name" );
		tableColumnExpansionClassName.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenFileObj,String>,ObservableValue<String> >() {
			public ObservableValue<String> call( CellDataFeatures<IGiKbGenFileObj, String> p ) {
				IGiKbGenFileObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					String value = obj.getOptionalExpansionClassName();
					ReadOnlyObjectWrapper<String> observable = new ReadOnlyObjectWrapper<String>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnExpansionClassName.setCellFactory( new Callback<TableColumn<IGiKbGenFileObj,String>,TableCell<IGiKbGenFileObj,String>>() {
			@Override public TableCell<IGiKbGenFileObj,String> call(
				TableColumn<IGiKbGenFileObj,String> arg)
			{
				return new CFStringTableCell<IGiKbGenFileObj>();
			}
		});
		dataTable.getColumns().add( tableColumnExpansionClassName );
		tableColumnExpansionClassNameTenantId = new TableColumn<IGiKbGenFileObj,Long>( "ExpansionClassNameTenantId" );
		tableColumnExpansionClassNameTenantId.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenFileObj,Long>,ObservableValue<Long> >() {
			public ObservableValue<Long> call( CellDataFeatures<IGiKbGenFileObj, Long> p ) {
				IGiKbGenFileObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					Long value = obj.getOptionalExpansionClassNameTenantId();
					ReadOnlyObjectWrapper<Long> observable = new ReadOnlyObjectWrapper<Long>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnExpansionClassNameTenantId.setCellFactory( new Callback<TableColumn<IGiKbGenFileObj,Long>,TableCell<IGiKbGenFileObj,Long>>() {
			@Override public TableCell<IGiKbGenFileObj,Long> call(
				TableColumn<IGiKbGenFileObj,Long> arg)
			{
				return new CFInt64TableCell<IGiKbGenFileObj>();
			}
		});
		dataTable.getColumns().add( tableColumnExpansionClassNameTenantId );
		tableColumnExpansionClassNameGelCacheId = new TableColumn<IGiKbGenFileObj,Long>( "ExpansionClassNameGelCacheId" );
		tableColumnExpansionClassNameGelCacheId.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenFileObj,Long>,ObservableValue<Long> >() {
			public ObservableValue<Long> call( CellDataFeatures<IGiKbGenFileObj, Long> p ) {
				IGiKbGenFileObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					Long value = obj.getOptionalExpansionClassNameGelCacheId();
					ReadOnlyObjectWrapper<Long> observable = new ReadOnlyObjectWrapper<Long>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnExpansionClassNameGelCacheId.setCellFactory( new Callback<TableColumn<IGiKbGenFileObj,Long>,TableCell<IGiKbGenFileObj,Long>>() {
			@Override public TableCell<IGiKbGenFileObj,Long> call(
				TableColumn<IGiKbGenFileObj,Long> arg)
			{
				return new CFInt64TableCell<IGiKbGenFileObj>();
			}
		});
		dataTable.getColumns().add( tableColumnExpansionClassNameGelCacheId );
		tableColumnExpansionClassNameGelId = new TableColumn<IGiKbGenFileObj,Long>( "ExpansionClassNameGelId" );
		tableColumnExpansionClassNameGelId.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenFileObj,Long>,ObservableValue<Long> >() {
			public ObservableValue<Long> call( CellDataFeatures<IGiKbGenFileObj, Long> p ) {
				IGiKbGenFileObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					Long value = obj.getOptionalExpansionClassNameGelId();
					ReadOnlyObjectWrapper<Long> observable = new ReadOnlyObjectWrapper<Long>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnExpansionClassNameGelId.setCellFactory( new Callback<TableColumn<IGiKbGenFileObj,Long>,TableCell<IGiKbGenFileObj,Long>>() {
			@Override public TableCell<IGiKbGenFileObj,Long> call(
				TableColumn<IGiKbGenFileObj,Long> arg)
			{
				return new CFInt64TableCell<IGiKbGenFileObj>();
			}
		});
		dataTable.getColumns().add( tableColumnExpansionClassNameGelId );
		tableColumnExpansionKeyName = new TableColumn<IGiKbGenFileObj,String>( "Expansion Key Name" );
		tableColumnExpansionKeyName.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenFileObj,String>,ObservableValue<String> >() {
			public ObservableValue<String> call( CellDataFeatures<IGiKbGenFileObj, String> p ) {
				IGiKbGenFileObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					String value = obj.getOptionalExpansionKeyName();
					ReadOnlyObjectWrapper<String> observable = new ReadOnlyObjectWrapper<String>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnExpansionKeyName.setCellFactory( new Callback<TableColumn<IGiKbGenFileObj,String>,TableCell<IGiKbGenFileObj,String>>() {
			@Override public TableCell<IGiKbGenFileObj,String> call(
				TableColumn<IGiKbGenFileObj,String> arg)
			{
				return new CFStringTableCell<IGiKbGenFileObj>();
			}
		});
		dataTable.getColumns().add( tableColumnExpansionKeyName );
		tableColumnExpansionKeyNameTenantId = new TableColumn<IGiKbGenFileObj,Long>( "ExpansionKeyNameTenantId" );
		tableColumnExpansionKeyNameTenantId.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenFileObj,Long>,ObservableValue<Long> >() {
			public ObservableValue<Long> call( CellDataFeatures<IGiKbGenFileObj, Long> p ) {
				IGiKbGenFileObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					Long value = obj.getOptionalExpansionKeyNameTenantId();
					ReadOnlyObjectWrapper<Long> observable = new ReadOnlyObjectWrapper<Long>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnExpansionKeyNameTenantId.setCellFactory( new Callback<TableColumn<IGiKbGenFileObj,Long>,TableCell<IGiKbGenFileObj,Long>>() {
			@Override public TableCell<IGiKbGenFileObj,Long> call(
				TableColumn<IGiKbGenFileObj,Long> arg)
			{
				return new CFInt64TableCell<IGiKbGenFileObj>();
			}
		});
		dataTable.getColumns().add( tableColumnExpansionKeyNameTenantId );
		tableColumnExpansionKeyNameGelCacheId = new TableColumn<IGiKbGenFileObj,Long>( "ExpansionKeyNameGelCacheId" );
		tableColumnExpansionKeyNameGelCacheId.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenFileObj,Long>,ObservableValue<Long> >() {
			public ObservableValue<Long> call( CellDataFeatures<IGiKbGenFileObj, Long> p ) {
				IGiKbGenFileObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					Long value = obj.getOptionalExpansionKeyNameGelCacheId();
					ReadOnlyObjectWrapper<Long> observable = new ReadOnlyObjectWrapper<Long>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnExpansionKeyNameGelCacheId.setCellFactory( new Callback<TableColumn<IGiKbGenFileObj,Long>,TableCell<IGiKbGenFileObj,Long>>() {
			@Override public TableCell<IGiKbGenFileObj,Long> call(
				TableColumn<IGiKbGenFileObj,Long> arg)
			{
				return new CFInt64TableCell<IGiKbGenFileObj>();
			}
		});
		dataTable.getColumns().add( tableColumnExpansionKeyNameGelCacheId );
		tableColumnExpansionKeyNameGelId = new TableColumn<IGiKbGenFileObj,Long>( "ExpansionKeyNameGelId" );
		tableColumnExpansionKeyNameGelId.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenFileObj,Long>,ObservableValue<Long> >() {
			public ObservableValue<Long> call( CellDataFeatures<IGiKbGenFileObj, Long> p ) {
				IGiKbGenFileObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					Long value = obj.getOptionalExpansionKeyNameGelId();
					ReadOnlyObjectWrapper<Long> observable = new ReadOnlyObjectWrapper<Long>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnExpansionKeyNameGelId.setCellFactory( new Callback<TableColumn<IGiKbGenFileObj,Long>,TableCell<IGiKbGenFileObj,Long>>() {
			@Override public TableCell<IGiKbGenFileObj,Long> call(
				TableColumn<IGiKbGenFileObj,Long> arg)
			{
				return new CFInt64TableCell<IGiKbGenFileObj>();
			}
		});
		dataTable.getColumns().add( tableColumnExpansionKeyNameGelId );
		tableColumnExpansionFileName = new TableColumn<IGiKbGenFileObj,String>( "Expansion File Name" );
		tableColumnExpansionFileName.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenFileObj,String>,ObservableValue<String> >() {
			public ObservableValue<String> call( CellDataFeatures<IGiKbGenFileObj, String> p ) {
				IGiKbGenFileObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					String value = obj.getOptionalExpansionFileName();
					ReadOnlyObjectWrapper<String> observable = new ReadOnlyObjectWrapper<String>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnExpansionFileName.setCellFactory( new Callback<TableColumn<IGiKbGenFileObj,String>,TableCell<IGiKbGenFileObj,String>>() {
			@Override public TableCell<IGiKbGenFileObj,String> call(
				TableColumn<IGiKbGenFileObj,String> arg)
			{
				return new CFStringTableCell<IGiKbGenFileObj>();
			}
		});
		dataTable.getColumns().add( tableColumnExpansionFileName );
		tableColumnExpansionFileNameTenantId = new TableColumn<IGiKbGenFileObj,Long>( "ExpansionFileNameTenantId" );
		tableColumnExpansionFileNameTenantId.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenFileObj,Long>,ObservableValue<Long> >() {
			public ObservableValue<Long> call( CellDataFeatures<IGiKbGenFileObj, Long> p ) {
				IGiKbGenFileObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					Long value = obj.getOptionalExpansionFileNameTenantId();
					ReadOnlyObjectWrapper<Long> observable = new ReadOnlyObjectWrapper<Long>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnExpansionFileNameTenantId.setCellFactory( new Callback<TableColumn<IGiKbGenFileObj,Long>,TableCell<IGiKbGenFileObj,Long>>() {
			@Override public TableCell<IGiKbGenFileObj,Long> call(
				TableColumn<IGiKbGenFileObj,Long> arg)
			{
				return new CFInt64TableCell<IGiKbGenFileObj>();
			}
		});
		dataTable.getColumns().add( tableColumnExpansionFileNameTenantId );
		tableColumnExpansionFileNameGelCacheId = new TableColumn<IGiKbGenFileObj,Long>( "ExpansionFileNameGelCacheId" );
		tableColumnExpansionFileNameGelCacheId.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenFileObj,Long>,ObservableValue<Long> >() {
			public ObservableValue<Long> call( CellDataFeatures<IGiKbGenFileObj, Long> p ) {
				IGiKbGenFileObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					Long value = obj.getOptionalExpansionFileNameGelCacheId();
					ReadOnlyObjectWrapper<Long> observable = new ReadOnlyObjectWrapper<Long>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnExpansionFileNameGelCacheId.setCellFactory( new Callback<TableColumn<IGiKbGenFileObj,Long>,TableCell<IGiKbGenFileObj,Long>>() {
			@Override public TableCell<IGiKbGenFileObj,Long> call(
				TableColumn<IGiKbGenFileObj,Long> arg)
			{
				return new CFInt64TableCell<IGiKbGenFileObj>();
			}
		});
		dataTable.getColumns().add( tableColumnExpansionFileNameGelCacheId );
		tableColumnExpansionFileNameGelId = new TableColumn<IGiKbGenFileObj,Long>( "ExpansionFileNameGelId" );
		tableColumnExpansionFileNameGelId.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenFileObj,Long>,ObservableValue<Long> >() {
			public ObservableValue<Long> call( CellDataFeatures<IGiKbGenFileObj, Long> p ) {
				IGiKbGenFileObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					Long value = obj.getOptionalExpansionFileNameGelId();
					ReadOnlyObjectWrapper<Long> observable = new ReadOnlyObjectWrapper<Long>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnExpansionFileNameGelId.setCellFactory( new Callback<TableColumn<IGiKbGenFileObj,Long>,TableCell<IGiKbGenFileObj,Long>>() {
			@Override public TableCell<IGiKbGenFileObj,Long> call(
				TableColumn<IGiKbGenFileObj,Long> arg)
			{
				return new CFInt64TableCell<IGiKbGenFileObj>();
			}
		});
		dataTable.getColumns().add( tableColumnExpansionFileNameGelId );
		tableColumnLookupRuleType = new TableColumn<IGiKbGenFileObj, IGiKbRuleTypeObj>( "RuleType" );
		tableColumnLookupRuleType.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenFileObj,IGiKbRuleTypeObj>,ObservableValue<IGiKbRuleTypeObj> >() {
			public ObservableValue<IGiKbRuleTypeObj> call( CellDataFeatures<IGiKbGenFileObj, IGiKbRuleTypeObj> p ) {
				IGiKbGenFileObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					IGiKbRuleTypeObj ref = obj.getRequiredLookupRuleType();
					ReadOnlyObjectWrapper<IGiKbRuleTypeObj> observable = new ReadOnlyObjectWrapper<IGiKbRuleTypeObj>();
					observable.setValue( ref );
					return( observable );
				}
			}
		});
		tableColumnLookupRuleType.setCellFactory( new Callback<TableColumn<IGiKbGenFileObj,IGiKbRuleTypeObj>,TableCell<IGiKbGenFileObj,IGiKbRuleTypeObj>>() {
			@Override public TableCell<IGiKbGenFileObj,IGiKbRuleTypeObj> call(
				TableColumn<IGiKbGenFileObj,IGiKbRuleTypeObj> arg)
			{
				return new CFReferenceTableCell<IGiKbGenFileObj,IGiKbRuleTypeObj>();
			}
		});
		dataTable.getColumns().add( tableColumnLookupRuleType );
		tableColumnLookupToolSet = new TableColumn<IGiKbGenFileObj, IGiKbToolSetObj>( "ToolSet" );
		tableColumnLookupToolSet.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenFileObj,IGiKbToolSetObj>,ObservableValue<IGiKbToolSetObj> >() {
			public ObservableValue<IGiKbToolSetObj> call( CellDataFeatures<IGiKbGenFileObj, IGiKbToolSetObj> p ) {
				IGiKbGenFileObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					IGiKbToolSetObj ref = obj.getRequiredLookupToolSet();
					ReadOnlyObjectWrapper<IGiKbToolSetObj> observable = new ReadOnlyObjectWrapper<IGiKbToolSetObj>();
					observable.setValue( ref );
					return( observable );
				}
			}
		});
		tableColumnLookupToolSet.setCellFactory( new Callback<TableColumn<IGiKbGenFileObj,IGiKbToolSetObj>,TableCell<IGiKbGenFileObj,IGiKbToolSetObj>>() {
			@Override public TableCell<IGiKbGenFileObj,IGiKbToolSetObj> call(
				TableColumn<IGiKbGenFileObj,IGiKbToolSetObj> arg)
			{
				return new CFReferenceTableCell<IGiKbGenFileObj,IGiKbToolSetObj>();
			}
		});
		dataTable.getColumns().add( tableColumnLookupToolSet );
		tableColumnLookupScopeDef = new TableColumn<IGiKbGenFileObj, IGiKbDefClassObj>( "ScopeDef" );
		tableColumnLookupScopeDef.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenFileObj,IGiKbDefClassObj>,ObservableValue<IGiKbDefClassObj> >() {
			public ObservableValue<IGiKbDefClassObj> call( CellDataFeatures<IGiKbGenFileObj, IGiKbDefClassObj> p ) {
				IGiKbGenFileObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					IGiKbDefClassObj ref = obj.getOptionalLookupScopeDef();
					ReadOnlyObjectWrapper<IGiKbDefClassObj> observable = new ReadOnlyObjectWrapper<IGiKbDefClassObj>();
					observable.setValue( ref );
					return( observable );
				}
			}
		});
		tableColumnLookupScopeDef.setCellFactory( new Callback<TableColumn<IGiKbGenFileObj,IGiKbDefClassObj>,TableCell<IGiKbGenFileObj,IGiKbDefClassObj>>() {
			@Override public TableCell<IGiKbGenFileObj,IGiKbDefClassObj> call(
				TableColumn<IGiKbGenFileObj,IGiKbDefClassObj> arg)
			{
				return new CFReferenceTableCell<IGiKbGenFileObj,IGiKbDefClassObj>();
			}
		});
		dataTable.getColumns().add( tableColumnLookupScopeDef );
		tableColumnLookupGenDef = new TableColumn<IGiKbGenFileObj, IGiKbDefClassObj>( "GenDef" );
		tableColumnLookupGenDef.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenFileObj,IGiKbDefClassObj>,ObservableValue<IGiKbDefClassObj> >() {
			public ObservableValue<IGiKbDefClassObj> call( CellDataFeatures<IGiKbGenFileObj, IGiKbDefClassObj> p ) {
				IGiKbGenFileObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					IGiKbDefClassObj ref = obj.getRequiredLookupGenDef();
					ReadOnlyObjectWrapper<IGiKbDefClassObj> observable = new ReadOnlyObjectWrapper<IGiKbDefClassObj>();
					observable.setValue( ref );
					return( observable );
				}
			}
		});
		tableColumnLookupGenDef.setCellFactory( new Callback<TableColumn<IGiKbGenFileObj,IGiKbDefClassObj>,TableCell<IGiKbGenFileObj,IGiKbDefClassObj>>() {
			@Override public TableCell<IGiKbGenFileObj,IGiKbDefClassObj> call(
				TableColumn<IGiKbGenFileObj,IGiKbDefClassObj> arg)
			{
				return new CFReferenceTableCell<IGiKbGenFileObj,IGiKbDefClassObj>();
			}
		});
		dataTable.getColumns().add( tableColumnLookupGenDef );
		tableColumnLookupProbe = new TableColumn<IGiKbGenFileObj, IGiKbGenItemObj>( "GenItem Probe Link" );
		tableColumnLookupProbe.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenFileObj,IGiKbGenItemObj>,ObservableValue<IGiKbGenItemObj> >() {
			public ObservableValue<IGiKbGenItemObj> call( CellDataFeatures<IGiKbGenFileObj, IGiKbGenItemObj> p ) {
				IGiKbGenFileObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					IGiKbGenItemObj ref = obj.getOptionalLookupProbe();
					ReadOnlyObjectWrapper<IGiKbGenItemObj> observable = new ReadOnlyObjectWrapper<IGiKbGenItemObj>();
					observable.setValue( ref );
					return( observable );
				}
			}
		});
		tableColumnLookupProbe.setCellFactory( new Callback<TableColumn<IGiKbGenFileObj,IGiKbGenItemObj>,TableCell<IGiKbGenFileObj,IGiKbGenItemObj>>() {
			@Override public TableCell<IGiKbGenFileObj,IGiKbGenItemObj> call(
				TableColumn<IGiKbGenFileObj,IGiKbGenItemObj> arg)
			{
				return new CFReferenceTableCell<IGiKbGenFileObj,IGiKbGenItemObj>();
			}
		});
		dataTable.getColumns().add( tableColumnLookupProbe );
		dataTable.getSelectionModel().selectedItemProperty().addListener(
			new ChangeListener<IGiKbGenFileObj>() {
				@Override public void changed( ObservableValue<? extends IGiKbGenFileObj> observable,
					IGiKbGenFileObj oldValue,
					IGiKbGenFileObj newValue )
				{
					setJavaFXFocus( newValue );
				}
			});

		scrollMenu = new ScrollPane();
		scrollMenu.setVbarPolicy( ScrollBarPolicy.NEVER );
		scrollMenu.setHbarPolicy( ScrollBarPolicy.AS_NEEDED );
		scrollMenu.setFitToHeight( true );
		scrollMenu.setContent( getPanelHBoxMenu() );

		setTop( scrollMenu );
		setCenter( dataTable );
		javafxIsInitializing = false;
		if( observableListOfGenFile != null ) {
			dataTable.setItems( observableListOfGenFile );
		}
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

	public IGiKbJavaFXSchema getJavaFXSchema() {
		return( javafxSchema );
	}

	public void setPaneMode( CFPane.PaneMode value ) {
		super.setPaneMode( value );
		adjustListButtons();
	}

	public void setJavaFXFocus( ICFLibAnyObj value ) {
		final String S_ProcName = "setJavaFXFocus";
		if( ( value == null ) || ( value instanceof IGiKbGenFileObj ) ) {
			super.setJavaFXFocus( value );
		}
		else {
			throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
				S_ProcName,
				"value",
				value,
				"IGiKbGenFileObj" );
		}
		adjustListButtons();
	}

	public IGiKbGenFileObj getJavaFXFocusAsGenFile() {
		return( (IGiKbGenFileObj)getJavaFXFocus() );
	}

	public void setJavaFXFocusAsGenFile( IGiKbGenFileObj value ) {
		setJavaFXFocus( value );
	}

	public class GenFileByQualNameComparator
	implements Comparator<IGiKbGenFileObj>
	{
		public GenFileByQualNameComparator() {
		}

		public int compare( IGiKbGenFileObj lhs, IGiKbGenFileObj rhs ) {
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

	protected GenFileByQualNameComparator compareGenFileByQualName = new GenFileByQualNameComparator();

	public Collection<IGiKbGenFileObj> getJavaFXDataCollection() {
		return( javafxDataCollection );
	}

	public void setJavaFXDataCollection( Collection<IGiKbGenFileObj> value ) {
		final String S_ProcName = "setJavaFXDataCollection";
		javafxDataCollection = value;
		observableListOfGenFile = FXCollections.observableArrayList();
		if( javafxDataCollection != null ) {
				Iterator<IGiKbGenFileObj> iter = javafxDataCollection.iterator();
				while( iter.hasNext() ) {
					observableListOfGenFile.add( iter.next() );
				}
				observableListOfGenFile.sort( compareGenFileByQualName );
		}
		if( dataTable != null ) {
			dataTable.setItems( observableListOfGenFile );
			// Hack from stackoverflow to fix JavaFX TableView refresh issue
			((TableColumn)dataTable.getColumns().get(0)).setVisible( false );
			((TableColumn)dataTable.getColumns().get(0)).setVisible( true );
		}
	}

	protected class CompareCFButtonByText
	implements Comparator<CFButton>
	{
		public CompareCFButtonByText() {
		}

		@Override public int compare( CFButton lhs, CFButton rhs ) {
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
				int retval = lhs.getText().compareTo( rhs.getText() );
				return( retval );
			}
		}
	}

	public CFHBox getPanelHBoxMenu() {
		if( hboxMenu == null ) {
			hboxMenu = new CFHBox( 10 );
			buttonAddGenFile = new CFButton();
			buttonAddGenFile.setMinWidth( 200 );
			buttonAddGenFile.setText( "Add Generation File" );
			buttonAddGenFile.setOnAction( new EventHandler<ActionEvent>() {
				@Override public void handle( ActionEvent e ) {
					final String S_ProcName = "handle";
					try {
						IGiKbSchemaObj schemaObj = (IGiKbSchemaObj)javafxSchema.getSchema();
						IGiKbGenFileObj obj = (IGiKbGenFileObj)schemaObj.getGenFileTableObj().newInstance();
						IGiKbGenFileEditObj edit = (IGiKbGenFileEditObj)( obj.beginEdit() );
						if( edit == null ) {
							throw IYCFNullArgumentException.getService().getInstance( getClass(),
								S_ProcName,
								0,
								"edit" );
						}
								IGiKbTenantObj secTenant = schemaObj.getSecTenant();
								edit.setRequiredOwnerTenant( secTenant );
								IGiKbRuleCartObj container = (IGiKbRuleCartObj)( getJavaFXContainer() );
								if( container == null ) {
									throw IYCFNullArgumentException.getService().getInstance( getClass(),
										S_ProcName,
										0,
										"JavaFXContainer" );
								}
								edit.setRequiredContainerCartridge( container );
						CFBorderPane frame = javafxSchema.getGenFileFactory().newAddForm( cfFormManager, obj, getViewEditClosedCallback(), true );
						IGiKbJavaFXGenFilePaneCommon jpanelCommon = (IGiKbJavaFXGenFilePaneCommon)frame;
						jpanelCommon.setJavaFXFocus( obj );
						jpanelCommon.setPaneMode( CFPane.PaneMode.Add );
						cfFormManager.pushForm( frame );
					}
					catch( Throwable t ) {
						CFConsole.formException( S_FormName, ((CFButton)e.getSource()).getText(), t );
					}
				}
			});
			hboxMenu.getChildren().add( buttonAddGenFile );
			buttonViewSelected = new CFButton();
			buttonViewSelected.setMinWidth( 200 );
			buttonViewSelected.setText( "View Selected" );
			buttonViewSelected.setOnAction( new EventHandler<ActionEvent>() {
				@Override public void handle( ActionEvent e ) {
					final String S_ProcName = "handle";
					try {
						IGiKbSchemaObj schemaObj = (IGiKbSchemaObj)javafxSchema.getSchema();
						if( schemaObj == null ) {
							throw IYCFNullArgumentException.getService().getInstance( getClass(),
								S_ProcName,
								0,
								"schemaObj" );
						}
						IGiKbGenFileObj selectedInstance = getJavaFXFocusAsGenFile();
						if( selectedInstance != null ) {
							int classCode = selectedInstance.getClassCode();
							IGiKbSchema.ClassMapEntry entry = IGiKbSchema.getClassMapByRuntimeClassCode(classCode);
							int backingClassCode = entry.getBackingClassCode();
							if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGenFile.CLASS_CODE ) {
								CFBorderPane frame = javafxSchema.getGenFileFactory().newViewEditForm( cfFormManager, selectedInstance, getViewEditClosedCallback(), false );
								((IGiKbJavaFXGenFilePaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else {
								throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
									S_ProcName,
									"selectedInstance",
									selectedInstance,
									"IGiKbGenFileObj" );
							}
						}
					}
					catch( Throwable t ) {
						CFConsole.formException( S_FormName, ((CFButton)e.getSource()).getText(), t );
					}
				}
			});
			hboxMenu.getChildren().add( buttonViewSelected );

			buttonEditSelected = new CFButton();
			buttonEditSelected.setMinWidth( 200 );
			buttonEditSelected.setText( "Edit Selected" );
			buttonEditSelected.setOnAction( new EventHandler<ActionEvent>() {
				@Override public void handle( ActionEvent e ) {
					final String S_ProcName = "handle";
					try {
						IGiKbSchemaObj schemaObj = (IGiKbSchemaObj)javafxSchema.getSchema();
						if( schemaObj == null ) {
							throw IYCFNullArgumentException.getService().getInstance( getClass(),
								S_ProcName,
								0,
								"schemaObj" );
						}
						IGiKbGenFileObj selectedInstance = getJavaFXFocusAsGenFile();
						if( selectedInstance != null ) {
							int classCode = selectedInstance.getClassCode();
							IGiKbSchema.ClassMapEntry entry = IGiKbSchema.getClassMapByRuntimeClassCode(classCode);
							int backingClassCode = entry.getBackingClassCode();
							if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGenFile.CLASS_CODE ) {
								CFBorderPane frame = javafxSchema.getGenFileFactory().newViewEditForm( cfFormManager, selectedInstance, getViewEditClosedCallback(), false );
								((IGiKbJavaFXGenFilePaneCommon)frame).setPaneMode( CFPane.PaneMode.Edit );
								cfFormManager.pushForm( frame );
							}
							else {
								throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
									S_ProcName,
									"selectedInstance",
									selectedInstance,
									"IGiKbGenFileObj" );
							}
						}
					}
					catch( Throwable t ) {
						CFConsole.formException( S_FormName, ((CFButton)e.getSource()).getText(), t );
					}
				}
			});
			hboxMenu.getChildren().add( buttonEditSelected );

			buttonDeleteSelected = new CFButton();
			buttonDeleteSelected.setMinWidth( 200 );
			buttonDeleteSelected.setText( "Delete Selected" );
			buttonDeleteSelected.setOnAction( new EventHandler<ActionEvent>() {
				@Override public void handle( ActionEvent e ) {
					final String S_ProcName = "handle";
					try {
						IGiKbSchemaObj schemaObj = (IGiKbSchemaObj)javafxSchema.getSchema();
						if( schemaObj == null ) {
							throw IYCFNullArgumentException.getService().getInstance( getClass(),
								S_ProcName,
								0,
								"schemaObj" );
						}
						IGiKbGenFileObj selectedInstance = getJavaFXFocusAsGenFile();
						if( selectedInstance != null ) {
							int classCode = selectedInstance.getClassCode();
							IGiKbSchema.ClassMapEntry entry = IGiKbSchema.getClassMapByRuntimeClassCode(classCode);
							int backingClassCode = entry.getBackingClassCode();
							if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGenFile.CLASS_CODE ) {
								CFBorderPane frame = javafxSchema.getGenFileFactory().newAskDeleteForm( cfFormManager, selectedInstance, getDeleteCallback() );
								((IGiKbJavaFXGenFilePaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else {
								throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
									S_ProcName,
									"selectedInstance",
									selectedInstance,
									"IGiKbGenFileObj" );
							}
						}
					}
					catch( Throwable t ) {
						CFConsole.formException( S_FormName, ((CFButton)e.getSource()).getText(), t );
					}
				}
			});
			hboxMenu.getChildren().add( buttonDeleteSelected );

		}
		return( hboxMenu );
	}

	public IGiKbRuleCartObj getJavaFXContainer() {
		return( javafxContainer );
	}

	public void setJavaFXContainer( IGiKbRuleCartObj value ) {
		javafxContainer = value;
	}

	public void refreshMe() {
		if( javafxRefreshCallback != null ) {
			javafxRefreshCallback.refreshMe();
		}
	}

	public void adjustListButtons() {
		boolean enableState;
		boolean inEditState;
		boolean allowAdds;
		boolean inAddMode = false;
		IGiKbGenFileObj selectedObj = getJavaFXFocusAsGenFile();
		CFPane.PaneMode mode = getPaneMode();
		if( mode == CFPane.PaneMode.Edit ) {
			inEditState = true;
			allowAdds = false;
		}
		else {
			inEditState = false;
			if( getJavaFXContainer() != null ) {
				if( getLeft() != null ) {
					allowAdds = false;
					inAddMode = true;
				}
				else {
					allowAdds = true;
				}
			}
			else {
				allowAdds = false;
			}
		}
		if( selectedObj == null ) {
			enableState = false;
		}
		else {
			if( ( ! inAddMode ) && ( ! inEditState ) ) {
				enableState = true;
			}
			else {
				enableState = false;
			}
		}

		if( buttonViewSelected != null ) {
			buttonViewSelected.setDisable( ! enableState );
		}
		if( buttonEditSelected != null ) {
			if( inEditState ) {
				buttonEditSelected.setDisable( true );
			}
			else {
				buttonEditSelected.setDisable( ! enableState );
			}
		}
		if( buttonDeleteSelected != null ) {
			buttonDeleteSelected.setDisable( ! enableState );
		}
		if( buttonAddGenFile != null ) {
			buttonAddGenFile.setDisable( ! allowAdds );
		}

	}
}
