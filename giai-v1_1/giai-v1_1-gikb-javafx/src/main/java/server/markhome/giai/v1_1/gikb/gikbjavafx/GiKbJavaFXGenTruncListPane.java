// Description: Java 25 JavaFX List of Obj Pane implementation for GenTrunc.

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
 *	GiKbJavaFXGenTruncListPane JavaFX List of Obj Pane implementation
 *	for GenTrunc.
 */
public class GiKbJavaFXGenTruncListPane
extends CFBorderPane
implements IGiKbJavaFXGenTruncPaneList
{
	public static String S_FormName = "List Generation Truncation";
	protected IGiKbJavaFXSchema javafxSchema = null;
	protected Collection<IGiKbGenTruncObj> javafxDataCollection = null;
	protected ObservableList<IGiKbGenTruncObj> observableListOfGenTrunc = null;
	protected ScrollPane scrollMenu = null;
	protected CFHBox hboxMenu = null;
	protected CFButton buttonAddGenTrunc = null;
	protected CFButton buttonViewSelected = null;
	protected CFButton buttonEditSelected = null;
	protected CFButton buttonDeleteSelected = null;
	protected TableView<IGiKbGenTruncObj> dataTable = null;
	protected TableColumn<IGiKbGenTruncObj, Long> tableColumnItemId = null;
	protected TableColumn<IGiKbGenTruncObj, String> tableColumnName = null;
	protected TableColumn<IGiKbGenTruncObj, Long> tableColumnGelExecutableTenantId = null;
	protected TableColumn<IGiKbGenTruncObj, Long> tableColumnGelExecutableGelCacheId = null;
	protected TableColumn<IGiKbGenTruncObj, Long> tableColumnGelExecutableId = null;
	protected TableColumn<IGiKbGenTruncObj, String> tableColumnDefinedNear = null;
	protected TableColumn<IGiKbGenTruncObj, String> tableColumnBody = null;
	protected TableColumn<IGiKbGenTruncObj, Long> tableColumnBodyTenantId = null;
	protected TableColumn<IGiKbGenTruncObj, Long> tableColumnBodyGelCacheId = null;
	protected TableColumn<IGiKbGenTruncObj, Long> tableColumnBodyGelId = null;
	protected TableColumn<IGiKbGenTruncObj, Integer> tableColumnTruncateAt = null;
	protected TableColumn<IGiKbGenTruncObj, IGiKbRuleTypeObj> tableColumnLookupRuleType = null;
	protected TableColumn<IGiKbGenTruncObj, IGiKbToolSetObj> tableColumnLookupToolSet = null;
	protected TableColumn<IGiKbGenTruncObj, IGiKbDefClassObj> tableColumnLookupScopeDef = null;
	protected TableColumn<IGiKbGenTruncObj, IGiKbDefClassObj> tableColumnLookupGenDef = null;
	protected TableColumn<IGiKbGenTruncObj, IGiKbGenItemObj> tableColumnLookupProbe = null;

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


	public GiKbJavaFXGenTruncListPane( ICFFormManager formManager,
		IGiKbJavaFXSchema argSchema,
		IGiKbRuleCartObj argContainer,
		IGiKbGenTruncObj argFocus,
		Collection<IGiKbGenTruncObj> argDataCollection,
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
		dataTable = new TableView<IGiKbGenTruncObj>();
		tableColumnItemId = new TableColumn<IGiKbGenTruncObj,Long>( "Item Id" );
		tableColumnItemId.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenTruncObj,Long>,ObservableValue<Long> >() {
			public ObservableValue<Long> call( CellDataFeatures<IGiKbGenTruncObj, Long> p ) {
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
		tableColumnItemId.setCellFactory( new Callback<TableColumn<IGiKbGenTruncObj,Long>,TableCell<IGiKbGenTruncObj,Long>>() {
			@Override public TableCell<IGiKbGenTruncObj,Long> call(
				TableColumn<IGiKbGenTruncObj,Long> arg)
			{
				return new CFInt64TableCell<IGiKbGenTruncObj>();
			}
		});
		dataTable.getColumns().add( tableColumnItemId );
		tableColumnName = new TableColumn<IGiKbGenTruncObj,String>( "Name" );
		tableColumnName.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenTruncObj,String>,ObservableValue<String> >() {
			public ObservableValue<String> call( CellDataFeatures<IGiKbGenTruncObj, String> p ) {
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
		tableColumnName.setCellFactory( new Callback<TableColumn<IGiKbGenTruncObj,String>,TableCell<IGiKbGenTruncObj,String>>() {
			@Override public TableCell<IGiKbGenTruncObj,String> call(
				TableColumn<IGiKbGenTruncObj,String> arg)
			{
				return new CFStringTableCell<IGiKbGenTruncObj>();
			}
		});
		dataTable.getColumns().add( tableColumnName );
		tableColumnGelExecutableTenantId = new TableColumn<IGiKbGenTruncObj,Long>( "GelExecutableTenantId" );
		tableColumnGelExecutableTenantId.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenTruncObj,Long>,ObservableValue<Long> >() {
			public ObservableValue<Long> call( CellDataFeatures<IGiKbGenTruncObj, Long> p ) {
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
		tableColumnGelExecutableTenantId.setCellFactory( new Callback<TableColumn<IGiKbGenTruncObj,Long>,TableCell<IGiKbGenTruncObj,Long>>() {
			@Override public TableCell<IGiKbGenTruncObj,Long> call(
				TableColumn<IGiKbGenTruncObj,Long> arg)
			{
				return new CFInt64TableCell<IGiKbGenTruncObj>();
			}
		});
		dataTable.getColumns().add( tableColumnGelExecutableTenantId );
		tableColumnGelExecutableGelCacheId = new TableColumn<IGiKbGenTruncObj,Long>( "GelCache Id" );
		tableColumnGelExecutableGelCacheId.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenTruncObj,Long>,ObservableValue<Long> >() {
			public ObservableValue<Long> call( CellDataFeatures<IGiKbGenTruncObj, Long> p ) {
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
		tableColumnGelExecutableGelCacheId.setCellFactory( new Callback<TableColumn<IGiKbGenTruncObj,Long>,TableCell<IGiKbGenTruncObj,Long>>() {
			@Override public TableCell<IGiKbGenTruncObj,Long> call(
				TableColumn<IGiKbGenTruncObj,Long> arg)
			{
				return new CFInt64TableCell<IGiKbGenTruncObj>();
			}
		});
		dataTable.getColumns().add( tableColumnGelExecutableGelCacheId );
		tableColumnGelExecutableId = new TableColumn<IGiKbGenTruncObj,Long>( "GEL Executable Id" );
		tableColumnGelExecutableId.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenTruncObj,Long>,ObservableValue<Long> >() {
			public ObservableValue<Long> call( CellDataFeatures<IGiKbGenTruncObj, Long> p ) {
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
		tableColumnGelExecutableId.setCellFactory( new Callback<TableColumn<IGiKbGenTruncObj,Long>,TableCell<IGiKbGenTruncObj,Long>>() {
			@Override public TableCell<IGiKbGenTruncObj,Long> call(
				TableColumn<IGiKbGenTruncObj,Long> arg)
			{
				return new CFInt64TableCell<IGiKbGenTruncObj>();
			}
		});
		dataTable.getColumns().add( tableColumnGelExecutableId );
		tableColumnDefinedNear = new TableColumn<IGiKbGenTruncObj,String>( "Defined Near" );
		tableColumnDefinedNear.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenTruncObj,String>,ObservableValue<String> >() {
			public ObservableValue<String> call( CellDataFeatures<IGiKbGenTruncObj, String> p ) {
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
		tableColumnDefinedNear.setCellFactory( new Callback<TableColumn<IGiKbGenTruncObj,String>,TableCell<IGiKbGenTruncObj,String>>() {
			@Override public TableCell<IGiKbGenTruncObj,String> call(
				TableColumn<IGiKbGenTruncObj,String> arg)
			{
				return new CFStringTableCell<IGiKbGenTruncObj>();
			}
		});
		dataTable.getColumns().add( tableColumnDefinedNear );
		tableColumnBody = new TableColumn<IGiKbGenTruncObj,String>( "Body" );
		tableColumnBody.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenTruncObj,String>,ObservableValue<String> >() {
			public ObservableValue<String> call( CellDataFeatures<IGiKbGenTruncObj, String> p ) {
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
		tableColumnBody.setCellFactory( new Callback<TableColumn<IGiKbGenTruncObj,String>,TableCell<IGiKbGenTruncObj,String>>() {
			@Override public TableCell<IGiKbGenTruncObj,String> call(
				TableColumn<IGiKbGenTruncObj,String> arg)
			{
				return new CFTextTableCell<IGiKbGenTruncObj>();
			}
		});
		dataTable.getColumns().add( tableColumnBody );
		tableColumnBodyTenantId = new TableColumn<IGiKbGenTruncObj,Long>( "BodyTenantId" );
		tableColumnBodyTenantId.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenTruncObj,Long>,ObservableValue<Long> >() {
			public ObservableValue<Long> call( CellDataFeatures<IGiKbGenTruncObj, Long> p ) {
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
		tableColumnBodyTenantId.setCellFactory( new Callback<TableColumn<IGiKbGenTruncObj,Long>,TableCell<IGiKbGenTruncObj,Long>>() {
			@Override public TableCell<IGiKbGenTruncObj,Long> call(
				TableColumn<IGiKbGenTruncObj,Long> arg)
			{
				return new CFInt64TableCell<IGiKbGenTruncObj>();
			}
		});
		dataTable.getColumns().add( tableColumnBodyTenantId );
		tableColumnBodyGelCacheId = new TableColumn<IGiKbGenTruncObj,Long>( "BodyGelCacheId" );
		tableColumnBodyGelCacheId.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenTruncObj,Long>,ObservableValue<Long> >() {
			public ObservableValue<Long> call( CellDataFeatures<IGiKbGenTruncObj, Long> p ) {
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
		tableColumnBodyGelCacheId.setCellFactory( new Callback<TableColumn<IGiKbGenTruncObj,Long>,TableCell<IGiKbGenTruncObj,Long>>() {
			@Override public TableCell<IGiKbGenTruncObj,Long> call(
				TableColumn<IGiKbGenTruncObj,Long> arg)
			{
				return new CFInt64TableCell<IGiKbGenTruncObj>();
			}
		});
		dataTable.getColumns().add( tableColumnBodyGelCacheId );
		tableColumnBodyGelId = new TableColumn<IGiKbGenTruncObj,Long>( "BodyGelId" );
		tableColumnBodyGelId.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenTruncObj,Long>,ObservableValue<Long> >() {
			public ObservableValue<Long> call( CellDataFeatures<IGiKbGenTruncObj, Long> p ) {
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
		tableColumnBodyGelId.setCellFactory( new Callback<TableColumn<IGiKbGenTruncObj,Long>,TableCell<IGiKbGenTruncObj,Long>>() {
			@Override public TableCell<IGiKbGenTruncObj,Long> call(
				TableColumn<IGiKbGenTruncObj,Long> arg)
			{
				return new CFInt64TableCell<IGiKbGenTruncObj>();
			}
		});
		dataTable.getColumns().add( tableColumnBodyGelId );
		tableColumnTruncateAt = new TableColumn<IGiKbGenTruncObj,Integer>( "Truncate At" );
		tableColumnTruncateAt.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenTruncObj,Integer>,ObservableValue<Integer> >() {
			public ObservableValue<Integer> call( CellDataFeatures<IGiKbGenTruncObj, Integer> p ) {
				IGiKbGenTruncObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					int value = obj.getRequiredTruncateAt();
					Integer wrapped = Integer.valueOf( value );
					ReadOnlyObjectWrapper<Integer> observable = new ReadOnlyObjectWrapper<Integer>();
					observable.setValue( wrapped );
					return( observable );
				}
			}
		});
		tableColumnTruncateAt.setCellFactory( new Callback<TableColumn<IGiKbGenTruncObj,Integer>,TableCell<IGiKbGenTruncObj,Integer>>() {
			@Override public TableCell<IGiKbGenTruncObj,Integer> call(
				TableColumn<IGiKbGenTruncObj,Integer> arg)
			{
				return new CFInt32TableCell<IGiKbGenTruncObj>();
			}
		});
		dataTable.getColumns().add( tableColumnTruncateAt );
		tableColumnLookupRuleType = new TableColumn<IGiKbGenTruncObj, IGiKbRuleTypeObj>( "RuleType" );
		tableColumnLookupRuleType.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenTruncObj,IGiKbRuleTypeObj>,ObservableValue<IGiKbRuleTypeObj> >() {
			public ObservableValue<IGiKbRuleTypeObj> call( CellDataFeatures<IGiKbGenTruncObj, IGiKbRuleTypeObj> p ) {
				IGiKbGenTruncObj obj = p.getValue();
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
		tableColumnLookupRuleType.setCellFactory( new Callback<TableColumn<IGiKbGenTruncObj,IGiKbRuleTypeObj>,TableCell<IGiKbGenTruncObj,IGiKbRuleTypeObj>>() {
			@Override public TableCell<IGiKbGenTruncObj,IGiKbRuleTypeObj> call(
				TableColumn<IGiKbGenTruncObj,IGiKbRuleTypeObj> arg)
			{
				return new CFReferenceTableCell<IGiKbGenTruncObj,IGiKbRuleTypeObj>();
			}
		});
		dataTable.getColumns().add( tableColumnLookupRuleType );
		tableColumnLookupToolSet = new TableColumn<IGiKbGenTruncObj, IGiKbToolSetObj>( "ToolSet" );
		tableColumnLookupToolSet.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenTruncObj,IGiKbToolSetObj>,ObservableValue<IGiKbToolSetObj> >() {
			public ObservableValue<IGiKbToolSetObj> call( CellDataFeatures<IGiKbGenTruncObj, IGiKbToolSetObj> p ) {
				IGiKbGenTruncObj obj = p.getValue();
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
		tableColumnLookupToolSet.setCellFactory( new Callback<TableColumn<IGiKbGenTruncObj,IGiKbToolSetObj>,TableCell<IGiKbGenTruncObj,IGiKbToolSetObj>>() {
			@Override public TableCell<IGiKbGenTruncObj,IGiKbToolSetObj> call(
				TableColumn<IGiKbGenTruncObj,IGiKbToolSetObj> arg)
			{
				return new CFReferenceTableCell<IGiKbGenTruncObj,IGiKbToolSetObj>();
			}
		});
		dataTable.getColumns().add( tableColumnLookupToolSet );
		tableColumnLookupScopeDef = new TableColumn<IGiKbGenTruncObj, IGiKbDefClassObj>( "ScopeDef" );
		tableColumnLookupScopeDef.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenTruncObj,IGiKbDefClassObj>,ObservableValue<IGiKbDefClassObj> >() {
			public ObservableValue<IGiKbDefClassObj> call( CellDataFeatures<IGiKbGenTruncObj, IGiKbDefClassObj> p ) {
				IGiKbGenTruncObj obj = p.getValue();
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
		tableColumnLookupScopeDef.setCellFactory( new Callback<TableColumn<IGiKbGenTruncObj,IGiKbDefClassObj>,TableCell<IGiKbGenTruncObj,IGiKbDefClassObj>>() {
			@Override public TableCell<IGiKbGenTruncObj,IGiKbDefClassObj> call(
				TableColumn<IGiKbGenTruncObj,IGiKbDefClassObj> arg)
			{
				return new CFReferenceTableCell<IGiKbGenTruncObj,IGiKbDefClassObj>();
			}
		});
		dataTable.getColumns().add( tableColumnLookupScopeDef );
		tableColumnLookupGenDef = new TableColumn<IGiKbGenTruncObj, IGiKbDefClassObj>( "GenDef" );
		tableColumnLookupGenDef.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenTruncObj,IGiKbDefClassObj>,ObservableValue<IGiKbDefClassObj> >() {
			public ObservableValue<IGiKbDefClassObj> call( CellDataFeatures<IGiKbGenTruncObj, IGiKbDefClassObj> p ) {
				IGiKbGenTruncObj obj = p.getValue();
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
		tableColumnLookupGenDef.setCellFactory( new Callback<TableColumn<IGiKbGenTruncObj,IGiKbDefClassObj>,TableCell<IGiKbGenTruncObj,IGiKbDefClassObj>>() {
			@Override public TableCell<IGiKbGenTruncObj,IGiKbDefClassObj> call(
				TableColumn<IGiKbGenTruncObj,IGiKbDefClassObj> arg)
			{
				return new CFReferenceTableCell<IGiKbGenTruncObj,IGiKbDefClassObj>();
			}
		});
		dataTable.getColumns().add( tableColumnLookupGenDef );
		tableColumnLookupProbe = new TableColumn<IGiKbGenTruncObj, IGiKbGenItemObj>( "GenItem Probe Link" );
		tableColumnLookupProbe.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenTruncObj,IGiKbGenItemObj>,ObservableValue<IGiKbGenItemObj> >() {
			public ObservableValue<IGiKbGenItemObj> call( CellDataFeatures<IGiKbGenTruncObj, IGiKbGenItemObj> p ) {
				IGiKbGenTruncObj obj = p.getValue();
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
		tableColumnLookupProbe.setCellFactory( new Callback<TableColumn<IGiKbGenTruncObj,IGiKbGenItemObj>,TableCell<IGiKbGenTruncObj,IGiKbGenItemObj>>() {
			@Override public TableCell<IGiKbGenTruncObj,IGiKbGenItemObj> call(
				TableColumn<IGiKbGenTruncObj,IGiKbGenItemObj> arg)
			{
				return new CFReferenceTableCell<IGiKbGenTruncObj,IGiKbGenItemObj>();
			}
		});
		dataTable.getColumns().add( tableColumnLookupProbe );
		dataTable.getSelectionModel().selectedItemProperty().addListener(
			new ChangeListener<IGiKbGenTruncObj>() {
				@Override public void changed( ObservableValue<? extends IGiKbGenTruncObj> observable,
					IGiKbGenTruncObj oldValue,
					IGiKbGenTruncObj newValue )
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
		if( observableListOfGenTrunc != null ) {
			dataTable.setItems( observableListOfGenTrunc );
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
		if( ( value == null ) || ( value instanceof IGiKbGenTruncObj ) ) {
			super.setJavaFXFocus( value );
		}
		else {
			throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
				S_ProcName,
				"value",
				value,
				"IGiKbGenTruncObj" );
		}
		adjustListButtons();
	}

	public IGiKbGenTruncObj getJavaFXFocusAsGenTrunc() {
		return( (IGiKbGenTruncObj)getJavaFXFocus() );
	}

	public void setJavaFXFocusAsGenTrunc( IGiKbGenTruncObj value ) {
		setJavaFXFocus( value );
	}

	public class GenTruncByQualNameComparator
	implements Comparator<IGiKbGenTruncObj>
	{
		public GenTruncByQualNameComparator() {
		}

		public int compare( IGiKbGenTruncObj lhs, IGiKbGenTruncObj rhs ) {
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

	protected GenTruncByQualNameComparator compareGenTruncByQualName = new GenTruncByQualNameComparator();

	public Collection<IGiKbGenTruncObj> getJavaFXDataCollection() {
		return( javafxDataCollection );
	}

	public void setJavaFXDataCollection( Collection<IGiKbGenTruncObj> value ) {
		final String S_ProcName = "setJavaFXDataCollection";
		javafxDataCollection = value;
		observableListOfGenTrunc = FXCollections.observableArrayList();
		if( javafxDataCollection != null ) {
				Iterator<IGiKbGenTruncObj> iter = javafxDataCollection.iterator();
				while( iter.hasNext() ) {
					observableListOfGenTrunc.add( iter.next() );
				}
				observableListOfGenTrunc.sort( compareGenTruncByQualName );
		}
		if( dataTable != null ) {
			dataTable.setItems( observableListOfGenTrunc );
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
			buttonAddGenTrunc = new CFButton();
			buttonAddGenTrunc.setMinWidth( 200 );
			buttonAddGenTrunc.setText( "Add Generation Truncation" );
			buttonAddGenTrunc.setOnAction( new EventHandler<ActionEvent>() {
				@Override public void handle( ActionEvent e ) {
					final String S_ProcName = "handle";
					try {
						IGiKbSchemaObj schemaObj = (IGiKbSchemaObj)javafxSchema.getSchema();
						IGiKbGenTruncObj obj = (IGiKbGenTruncObj)schemaObj.getGenTruncTableObj().newInstance();
						IGiKbGenTruncEditObj edit = (IGiKbGenTruncEditObj)( obj.beginEdit() );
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
						CFBorderPane frame = javafxSchema.getGenTruncFactory().newAddForm( cfFormManager, obj, getViewEditClosedCallback(), true );
						IGiKbJavaFXGenTruncPaneCommon jpanelCommon = (IGiKbJavaFXGenTruncPaneCommon)frame;
						jpanelCommon.setJavaFXFocus( obj );
						jpanelCommon.setPaneMode( CFPane.PaneMode.Add );
						cfFormManager.pushForm( frame );
					}
					catch( Throwable t ) {
						CFConsole.formException( S_FormName, ((CFButton)e.getSource()).getText(), t );
					}
				}
			});
			hboxMenu.getChildren().add( buttonAddGenTrunc );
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
						IGiKbGenTruncObj selectedInstance = getJavaFXFocusAsGenTrunc();
						if( selectedInstance != null ) {
							int classCode = selectedInstance.getClassCode();
							IGiKbSchema.ClassMapEntry entry = IGiKbSchema.getClassMapByRuntimeClassCode(classCode);
							int backingClassCode = entry.getBackingClassCode();
							if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGenTrunc.CLASS_CODE ) {
								CFBorderPane frame = javafxSchema.getGenTruncFactory().newViewEditForm( cfFormManager, selectedInstance, getViewEditClosedCallback(), false );
								((IGiKbJavaFXGenTruncPaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else {
								throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
									S_ProcName,
									"selectedInstance",
									selectedInstance,
									"IGiKbGenTruncObj" );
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
						IGiKbGenTruncObj selectedInstance = getJavaFXFocusAsGenTrunc();
						if( selectedInstance != null ) {
							int classCode = selectedInstance.getClassCode();
							IGiKbSchema.ClassMapEntry entry = IGiKbSchema.getClassMapByRuntimeClassCode(classCode);
							int backingClassCode = entry.getBackingClassCode();
							if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGenTrunc.CLASS_CODE ) {
								CFBorderPane frame = javafxSchema.getGenTruncFactory().newViewEditForm( cfFormManager, selectedInstance, getViewEditClosedCallback(), false );
								((IGiKbJavaFXGenTruncPaneCommon)frame).setPaneMode( CFPane.PaneMode.Edit );
								cfFormManager.pushForm( frame );
							}
							else {
								throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
									S_ProcName,
									"selectedInstance",
									selectedInstance,
									"IGiKbGenTruncObj" );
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
						IGiKbGenTruncObj selectedInstance = getJavaFXFocusAsGenTrunc();
						if( selectedInstance != null ) {
							int classCode = selectedInstance.getClassCode();
							IGiKbSchema.ClassMapEntry entry = IGiKbSchema.getClassMapByRuntimeClassCode(classCode);
							int backingClassCode = entry.getBackingClassCode();
							if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGenTrunc.CLASS_CODE ) {
								CFBorderPane frame = javafxSchema.getGenTruncFactory().newAskDeleteForm( cfFormManager, selectedInstance, getDeleteCallback() );
								((IGiKbJavaFXGenTruncPaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else {
								throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
									S_ProcName,
									"selectedInstance",
									selectedInstance,
									"IGiKbGenTruncObj" );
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
		IGiKbGenTruncObj selectedObj = getJavaFXFocusAsGenTrunc();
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
		if( buttonAddGenTrunc != null ) {
			buttonAddGenTrunc.setDisable( ! allowAdds );
		}

	}
}
