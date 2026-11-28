// Description: Java 25 JavaFX Picker of Obj Pane implementation for GenRule.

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
import server.markhome.giai.v1_1.gikb.gikb.*;
import server.markhome.giai.v1_1.gikb.gikbobj.*;

/**
 *	GiKbJavaFXGenRulePickerPane JavaFX Pick Obj Pane implementation
 *	for GenRule.
 */
public class GiKbJavaFXGenRulePickerPane
extends CFBorderPane
implements IGiKbJavaFXGenRulePaneList
{
	public static String S_FormName = "Choose Generation Rule";
	protected IGiKbJavaFXSchema javafxSchema = null;
	protected Collection<IGiKbGenRuleObj> javafxDataCollection = null;
	protected ObservableList<IGiKbGenRuleObj> observableListOfGenRule = null;
	protected TableColumn<IGiKbGenRuleObj,String> tableColumnObjKind = null;
	protected TableColumn<IGiKbGenRuleObj, Long> tableColumnItemId = null;
	protected TableColumn<IGiKbGenRuleObj, String> tableColumnName = null;
	protected TableColumn<IGiKbGenRuleObj, Long> tableColumnGelExecutableTenantId = null;
	protected TableColumn<IGiKbGenRuleObj, Long> tableColumnGelExecutableGelCacheId = null;
	protected TableColumn<IGiKbGenRuleObj, Long> tableColumnGelExecutableId = null;
	protected TableColumn<IGiKbGenRuleObj, String> tableColumnDefinedNear = null;
	protected TableColumn<IGiKbGenRuleObj, String> tableColumnBody = null;
	protected TableColumn<IGiKbGenRuleObj, Long> tableColumnBodyTenantId = null;
	protected TableColumn<IGiKbGenRuleObj, Long> tableColumnBodyGelCacheId = null;
	protected TableColumn<IGiKbGenRuleObj, Long> tableColumnBodyGelId = null;
	protected TableColumn<IGiKbGenRuleObj, IGiKbRuleTypeObj> tableColumnLookupRuleType = null;
	protected TableColumn<IGiKbGenRuleObj, IGiKbToolSetObj> tableColumnLookupToolSet = null;
	protected TableColumn<IGiKbGenRuleObj, IGiKbDefClassObj> tableColumnLookupScopeDef = null;
	protected TableColumn<IGiKbGenRuleObj, IGiKbDefClassObj> tableColumnLookupGenDef = null;
	protected TableColumn<IGiKbGenRuleObj, IGiKbGenItemObj> tableColumnLookupProbe = null;
	protected TableView<IGiKbGenRuleObj> dataTable = null;
	protected CFHBox hboxMenu = null;
	public final String S_ColumnNames[] = { "Name" };
	protected ICFFormManager cfFormManager = null;
	protected IGiKbJavaFXGenRuleChosen invokeWhenChosen = null;
	protected IGiKbRuleCartObj javafxContainer = null;
	protected CFButton buttonCancel = null;
	protected CFButton buttonChooseNone = null;
	protected CFButton buttonChooseSelected = null;
	protected ScrollPane scrollMenu = null;
	public GiKbJavaFXGenRulePickerPane( ICFFormManager formManager,
		IGiKbJavaFXSchema argSchema,
		IGiKbGenRuleObj argFocus,
		IGiKbRuleCartObj argContainer,
		Collection<IGiKbGenRuleObj> argDataCollection,
		IGiKbJavaFXGenRuleChosen whenChosen )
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
		dataTable = new TableView<IGiKbGenRuleObj>();
		tableColumnObjKind = new TableColumn<IGiKbGenRuleObj,String>( "Class Code" );
		tableColumnObjKind.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenRuleObj,String>,ObservableValue<String> >() {
			@Override public ObservableValue<String> call( CellDataFeatures<IGiKbGenRuleObj, String> p ) {
				IGiKbGenRuleObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					int classCode = obj.getClassCode();
					ReadOnlyObjectWrapper<String> observable = new ReadOnlyObjectWrapper<String>();
					observable.setValue( Integer.toString(classCode) );
					return( observable );
				}
			}
		});
		tableColumnObjKind.setCellFactory( new Callback<TableColumn<IGiKbGenRuleObj,String>,TableCell<IGiKbGenRuleObj,String>>() {
			@Override public TableCell<IGiKbGenRuleObj,String> call(
				TableColumn<IGiKbGenRuleObj,String> arg)
			{
				return new CFStringTableCell<IGiKbGenRuleObj>();
			}
		});
		dataTable.getColumns().add( tableColumnObjKind );
		tableColumnItemId = new TableColumn<IGiKbGenRuleObj,Long>( "Item Id" );
		tableColumnItemId.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenRuleObj,Long>,ObservableValue<Long> >() {
			public ObservableValue<Long> call( CellDataFeatures<IGiKbGenRuleObj, Long> p ) {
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
		tableColumnItemId.setCellFactory( new Callback<TableColumn<IGiKbGenRuleObj,Long>,TableCell<IGiKbGenRuleObj,Long>>() {
			@Override public TableCell<IGiKbGenRuleObj,Long> call(
				TableColumn<IGiKbGenRuleObj,Long> arg)
			{
				return new CFInt64TableCell<IGiKbGenRuleObj>();
			}
		});
		dataTable.getColumns().add( tableColumnItemId );
		tableColumnName = new TableColumn<IGiKbGenRuleObj,String>( "Name" );
		tableColumnName.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenRuleObj,String>,ObservableValue<String> >() {
			public ObservableValue<String> call( CellDataFeatures<IGiKbGenRuleObj, String> p ) {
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
		tableColumnName.setCellFactory( new Callback<TableColumn<IGiKbGenRuleObj,String>,TableCell<IGiKbGenRuleObj,String>>() {
			@Override public TableCell<IGiKbGenRuleObj,String> call(
				TableColumn<IGiKbGenRuleObj,String> arg)
			{
				return new CFStringTableCell<IGiKbGenRuleObj>();
			}
		});
		dataTable.getColumns().add( tableColumnName );
		tableColumnGelExecutableTenantId = new TableColumn<IGiKbGenRuleObj,Long>( "GelExecutableTenantId" );
		tableColumnGelExecutableTenantId.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenRuleObj,Long>,ObservableValue<Long> >() {
			public ObservableValue<Long> call( CellDataFeatures<IGiKbGenRuleObj, Long> p ) {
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
		tableColumnGelExecutableTenantId.setCellFactory( new Callback<TableColumn<IGiKbGenRuleObj,Long>,TableCell<IGiKbGenRuleObj,Long>>() {
			@Override public TableCell<IGiKbGenRuleObj,Long> call(
				TableColumn<IGiKbGenRuleObj,Long> arg)
			{
				return new CFInt64TableCell<IGiKbGenRuleObj>();
			}
		});
		dataTable.getColumns().add( tableColumnGelExecutableTenantId );
		tableColumnGelExecutableGelCacheId = new TableColumn<IGiKbGenRuleObj,Long>( "GelCache Id" );
		tableColumnGelExecutableGelCacheId.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenRuleObj,Long>,ObservableValue<Long> >() {
			public ObservableValue<Long> call( CellDataFeatures<IGiKbGenRuleObj, Long> p ) {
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
		tableColumnGelExecutableGelCacheId.setCellFactory( new Callback<TableColumn<IGiKbGenRuleObj,Long>,TableCell<IGiKbGenRuleObj,Long>>() {
			@Override public TableCell<IGiKbGenRuleObj,Long> call(
				TableColumn<IGiKbGenRuleObj,Long> arg)
			{
				return new CFInt64TableCell<IGiKbGenRuleObj>();
			}
		});
		dataTable.getColumns().add( tableColumnGelExecutableGelCacheId );
		tableColumnGelExecutableId = new TableColumn<IGiKbGenRuleObj,Long>( "GEL Executable Id" );
		tableColumnGelExecutableId.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenRuleObj,Long>,ObservableValue<Long> >() {
			public ObservableValue<Long> call( CellDataFeatures<IGiKbGenRuleObj, Long> p ) {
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
		tableColumnGelExecutableId.setCellFactory( new Callback<TableColumn<IGiKbGenRuleObj,Long>,TableCell<IGiKbGenRuleObj,Long>>() {
			@Override public TableCell<IGiKbGenRuleObj,Long> call(
				TableColumn<IGiKbGenRuleObj,Long> arg)
			{
				return new CFInt64TableCell<IGiKbGenRuleObj>();
			}
		});
		dataTable.getColumns().add( tableColumnGelExecutableId );
		tableColumnDefinedNear = new TableColumn<IGiKbGenRuleObj,String>( "Defined Near" );
		tableColumnDefinedNear.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenRuleObj,String>,ObservableValue<String> >() {
			public ObservableValue<String> call( CellDataFeatures<IGiKbGenRuleObj, String> p ) {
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
		tableColumnDefinedNear.setCellFactory( new Callback<TableColumn<IGiKbGenRuleObj,String>,TableCell<IGiKbGenRuleObj,String>>() {
			@Override public TableCell<IGiKbGenRuleObj,String> call(
				TableColumn<IGiKbGenRuleObj,String> arg)
			{
				return new CFStringTableCell<IGiKbGenRuleObj>();
			}
		});
		dataTable.getColumns().add( tableColumnDefinedNear );
		tableColumnBody = new TableColumn<IGiKbGenRuleObj,String>( "Body" );
		tableColumnBody.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenRuleObj,String>,ObservableValue<String> >() {
			public ObservableValue<String> call( CellDataFeatures<IGiKbGenRuleObj, String> p ) {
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
		tableColumnBody.setCellFactory( new Callback<TableColumn<IGiKbGenRuleObj,String>,TableCell<IGiKbGenRuleObj,String>>() {
			@Override public TableCell<IGiKbGenRuleObj,String> call(
				TableColumn<IGiKbGenRuleObj,String> arg)
			{
				return new CFTextTableCell<IGiKbGenRuleObj>();
			}
		});
		dataTable.getColumns().add( tableColumnBody );
		tableColumnBodyTenantId = new TableColumn<IGiKbGenRuleObj,Long>( "BodyTenantId" );
		tableColumnBodyTenantId.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenRuleObj,Long>,ObservableValue<Long> >() {
			public ObservableValue<Long> call( CellDataFeatures<IGiKbGenRuleObj, Long> p ) {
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
		tableColumnBodyTenantId.setCellFactory( new Callback<TableColumn<IGiKbGenRuleObj,Long>,TableCell<IGiKbGenRuleObj,Long>>() {
			@Override public TableCell<IGiKbGenRuleObj,Long> call(
				TableColumn<IGiKbGenRuleObj,Long> arg)
			{
				return new CFInt64TableCell<IGiKbGenRuleObj>();
			}
		});
		dataTable.getColumns().add( tableColumnBodyTenantId );
		tableColumnBodyGelCacheId = new TableColumn<IGiKbGenRuleObj,Long>( "BodyGelCacheId" );
		tableColumnBodyGelCacheId.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenRuleObj,Long>,ObservableValue<Long> >() {
			public ObservableValue<Long> call( CellDataFeatures<IGiKbGenRuleObj, Long> p ) {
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
		tableColumnBodyGelCacheId.setCellFactory( new Callback<TableColumn<IGiKbGenRuleObj,Long>,TableCell<IGiKbGenRuleObj,Long>>() {
			@Override public TableCell<IGiKbGenRuleObj,Long> call(
				TableColumn<IGiKbGenRuleObj,Long> arg)
			{
				return new CFInt64TableCell<IGiKbGenRuleObj>();
			}
		});
		dataTable.getColumns().add( tableColumnBodyGelCacheId );
		tableColumnBodyGelId = new TableColumn<IGiKbGenRuleObj,Long>( "BodyGelId" );
		tableColumnBodyGelId.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenRuleObj,Long>,ObservableValue<Long> >() {
			public ObservableValue<Long> call( CellDataFeatures<IGiKbGenRuleObj, Long> p ) {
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
		tableColumnBodyGelId.setCellFactory( new Callback<TableColumn<IGiKbGenRuleObj,Long>,TableCell<IGiKbGenRuleObj,Long>>() {
			@Override public TableCell<IGiKbGenRuleObj,Long> call(
				TableColumn<IGiKbGenRuleObj,Long> arg)
			{
				return new CFInt64TableCell<IGiKbGenRuleObj>();
			}
		});
		dataTable.getColumns().add( tableColumnBodyGelId );
		tableColumnLookupRuleType = new TableColumn<IGiKbGenRuleObj, IGiKbRuleTypeObj>( "RuleType" );
		tableColumnLookupRuleType.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenRuleObj,IGiKbRuleTypeObj>,ObservableValue<IGiKbRuleTypeObj> >() {
			public ObservableValue<IGiKbRuleTypeObj> call( CellDataFeatures<IGiKbGenRuleObj, IGiKbRuleTypeObj> p ) {
				IGiKbGenRuleObj obj = p.getValue();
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
		tableColumnLookupRuleType.setCellFactory( new Callback<TableColumn<IGiKbGenRuleObj,IGiKbRuleTypeObj>,TableCell<IGiKbGenRuleObj,IGiKbRuleTypeObj>>() {
			@Override public TableCell<IGiKbGenRuleObj,IGiKbRuleTypeObj> call(
				TableColumn<IGiKbGenRuleObj,IGiKbRuleTypeObj> arg)
			{
				return new CFReferenceTableCell<IGiKbGenRuleObj,IGiKbRuleTypeObj>();
			}
		});
		dataTable.getColumns().add( tableColumnLookupRuleType );
		tableColumnLookupToolSet = new TableColumn<IGiKbGenRuleObj, IGiKbToolSetObj>( "ToolSet" );
		tableColumnLookupToolSet.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenRuleObj,IGiKbToolSetObj>,ObservableValue<IGiKbToolSetObj> >() {
			public ObservableValue<IGiKbToolSetObj> call( CellDataFeatures<IGiKbGenRuleObj, IGiKbToolSetObj> p ) {
				IGiKbGenRuleObj obj = p.getValue();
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
		tableColumnLookupToolSet.setCellFactory( new Callback<TableColumn<IGiKbGenRuleObj,IGiKbToolSetObj>,TableCell<IGiKbGenRuleObj,IGiKbToolSetObj>>() {
			@Override public TableCell<IGiKbGenRuleObj,IGiKbToolSetObj> call(
				TableColumn<IGiKbGenRuleObj,IGiKbToolSetObj> arg)
			{
				return new CFReferenceTableCell<IGiKbGenRuleObj,IGiKbToolSetObj>();
			}
		});
		dataTable.getColumns().add( tableColumnLookupToolSet );
		tableColumnLookupScopeDef = new TableColumn<IGiKbGenRuleObj, IGiKbDefClassObj>( "ScopeDef" );
		tableColumnLookupScopeDef.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenRuleObj,IGiKbDefClassObj>,ObservableValue<IGiKbDefClassObj> >() {
			public ObservableValue<IGiKbDefClassObj> call( CellDataFeatures<IGiKbGenRuleObj, IGiKbDefClassObj> p ) {
				IGiKbGenRuleObj obj = p.getValue();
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
		tableColumnLookupScopeDef.setCellFactory( new Callback<TableColumn<IGiKbGenRuleObj,IGiKbDefClassObj>,TableCell<IGiKbGenRuleObj,IGiKbDefClassObj>>() {
			@Override public TableCell<IGiKbGenRuleObj,IGiKbDefClassObj> call(
				TableColumn<IGiKbGenRuleObj,IGiKbDefClassObj> arg)
			{
				return new CFReferenceTableCell<IGiKbGenRuleObj,IGiKbDefClassObj>();
			}
		});
		dataTable.getColumns().add( tableColumnLookupScopeDef );
		tableColumnLookupGenDef = new TableColumn<IGiKbGenRuleObj, IGiKbDefClassObj>( "GenDef" );
		tableColumnLookupGenDef.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenRuleObj,IGiKbDefClassObj>,ObservableValue<IGiKbDefClassObj> >() {
			public ObservableValue<IGiKbDefClassObj> call( CellDataFeatures<IGiKbGenRuleObj, IGiKbDefClassObj> p ) {
				IGiKbGenRuleObj obj = p.getValue();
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
		tableColumnLookupGenDef.setCellFactory( new Callback<TableColumn<IGiKbGenRuleObj,IGiKbDefClassObj>,TableCell<IGiKbGenRuleObj,IGiKbDefClassObj>>() {
			@Override public TableCell<IGiKbGenRuleObj,IGiKbDefClassObj> call(
				TableColumn<IGiKbGenRuleObj,IGiKbDefClassObj> arg)
			{
				return new CFReferenceTableCell<IGiKbGenRuleObj,IGiKbDefClassObj>();
			}
		});
		dataTable.getColumns().add( tableColumnLookupGenDef );
		tableColumnLookupProbe = new TableColumn<IGiKbGenRuleObj, IGiKbGenItemObj>( "GenItem Probe Link" );
		tableColumnLookupProbe.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenRuleObj,IGiKbGenItemObj>,ObservableValue<IGiKbGenItemObj> >() {
			public ObservableValue<IGiKbGenItemObj> call( CellDataFeatures<IGiKbGenRuleObj, IGiKbGenItemObj> p ) {
				IGiKbGenRuleObj obj = p.getValue();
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
		tableColumnLookupProbe.setCellFactory( new Callback<TableColumn<IGiKbGenRuleObj,IGiKbGenItemObj>,TableCell<IGiKbGenRuleObj,IGiKbGenItemObj>>() {
			@Override public TableCell<IGiKbGenRuleObj,IGiKbGenItemObj> call(
				TableColumn<IGiKbGenRuleObj,IGiKbGenItemObj> arg)
			{
				return new CFReferenceTableCell<IGiKbGenRuleObj,IGiKbGenItemObj>();
			}
		});
		dataTable.getColumns().add( tableColumnLookupProbe );
		dataTable.getSelectionModel().selectedItemProperty().addListener(
			new ChangeListener<IGiKbGenRuleObj>() {
				@Override public void changed( ObservableValue<? extends IGiKbGenRuleObj> observable,
					IGiKbGenRuleObj oldValue,
					IGiKbGenRuleObj newValue )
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
					IGiKbSchemaObj schemaObj = (IGiKbSchemaObj)javafxSchema.getSchema();
					if( schemaObj == null ) {
						throw IYCFNullArgumentException.getService().getInstance( getClass(),
							S_ProcName,
							0,
							"schemaObj" );
					}
					invokeWhenChosen.choseGenRule( null );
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
					IGiKbSchemaObj schemaObj = (IGiKbSchemaObj)javafxSchema.getSchema();
					if( schemaObj == null ) {
						throw IYCFNullArgumentException.getService().getInstance( getClass(),
							S_ProcName,
							0,
							"schemaObj" );
					}
					IGiKbGenRuleObj selectedInstance = getJavaFXFocusAsGenRule();
					invokeWhenChosen.choseGenRule( selectedInstance );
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

	public IGiKbJavaFXSchema getJavaFXSchema() {
		return( javafxSchema );
	}

	public void setJavaFXFocus( ICFLibAnyObj value ) {
		final String S_ProcName = "setJavaFXFocus";
		if( ( value == null ) || ( value instanceof IGiKbGenRuleObj ) ) {
			super.setJavaFXFocus( value );
		}
		else {
			throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
				S_ProcName,
				"value",
				value,
				"IGiKbGenRuleObj" );
		}
		if( dataTable == null ) {
			return;
		}
	}

	public IGiKbGenRuleObj getJavaFXFocusAsGenRule() {
		return( (IGiKbGenRuleObj)getJavaFXFocus() );
	}

	public void setJavaFXFocusAsGenRule( IGiKbGenRuleObj value ) {
		setJavaFXFocus( value );
	}

	public class GenRuleByQualNameComparator
	implements Comparator<IGiKbGenRuleObj>
	{
		public GenRuleByQualNameComparator() {
		}

		public int compare( IGiKbGenRuleObj lhs, IGiKbGenRuleObj rhs ) {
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

	protected GenRuleByQualNameComparator compareGenRuleByQualName = new GenRuleByQualNameComparator();

	public Collection<IGiKbGenRuleObj> getJavaFXDataCollection() {
		return( javafxDataCollection );
	}

	public void setJavaFXDataCollection( Collection<IGiKbGenRuleObj> value ) {
		final String S_ProcName = "setJavaFXDataCollection";
		javafxDataCollection = value;
		observableListOfGenRule = FXCollections.observableArrayList();
		if( javafxDataCollection != null ) {
				Iterator<IGiKbGenRuleObj> iter = javafxDataCollection.iterator();
				while( iter.hasNext() ) {
					observableListOfGenRule.add( iter.next() );
				}
				observableListOfGenRule.sort( compareGenRuleByQualName );
		}
		if( dataTable != null ) {
			dataTable.setItems( observableListOfGenRule );
			// Hack from stackoverflow to fix JavaFX TableView refresh issue
			((TableColumn)dataTable.getColumns().get(0)).setVisible( false );
			((TableColumn)dataTable.getColumns().get(0)).setVisible( true );
		}
	}

	public IGiKbRuleCartObj getJavaFXContainer() {
		return( javafxContainer );
	}

	public void setJavaFXContainer( IGiKbRuleCartObj value ) {
		javafxContainer = value;
	}

	public void adjustListButtons() {
		boolean enableState;
		IGiKbGenRuleObj selectedObj = getJavaFXFocusAsGenRule();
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

