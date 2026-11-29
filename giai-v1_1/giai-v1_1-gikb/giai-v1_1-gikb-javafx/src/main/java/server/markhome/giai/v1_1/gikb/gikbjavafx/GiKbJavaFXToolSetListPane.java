// Description: Java 25 JavaFX List of Obj Pane implementation for ToolSet.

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
 *	GiKbJavaFXToolSetListPane JavaFX List of Obj Pane implementation
 *	for ToolSet.
 */
public class GiKbJavaFXToolSetListPane
extends CFBorderPane
implements IGiKbJavaFXToolSetPaneList
{
	public static String S_FormName = "List Tool Set";
	protected IGiKbJavaFXSchema javafxSchema = null;
	protected Collection<IGiKbToolSetObj> javafxDataCollection = null;
	protected ObservableList<IGiKbToolSetObj> observableListOfToolSet = null;
	protected ScrollPane scrollMenu = null;
	protected CFHBox hboxMenu = null;
	protected CFButton buttonAddToolSet = null;
	protected CFButton buttonViewSelected = null;
	protected CFButton buttonEditSelected = null;
	protected CFButton buttonDeleteSelected = null;
	protected TableView<IGiKbToolSetObj> dataTable = null;
	protected TableColumn<IGiKbToolSetObj, Short> tableColumnId = null;
	protected TableColumn<IGiKbToolSetObj, String> tableColumnName = null;
	protected TableColumn<IGiKbToolSetObj, String> tableColumnDescr = null;
	protected TableColumn<IGiKbToolSetObj, String> tableColumnRevisionString = null;
	protected TableColumn<IGiKbToolSetObj, Boolean> tableColumnIsSupported = null;
	protected TableColumn<IGiKbToolSetObj, Boolean> tableColumnGenerate = null;
	protected TableColumn<IGiKbToolSetObj, IGiKbToolObj> tableColumnLookupTool0 = null;
	protected TableColumn<IGiKbToolSetObj, IGiKbToolObj> tableColumnLookupTool1 = null;
	protected TableColumn<IGiKbToolSetObj, IGiKbToolObj> tableColumnLookupTool2 = null;
	protected TableColumn<IGiKbToolSetObj, IGiKbToolObj> tableColumnLookupTool3 = null;
	protected TableColumn<IGiKbToolSetObj, IGiKbToolObj> tableColumnLookupTool4 = null;
	protected TableColumn<IGiKbToolSetObj, IGiKbToolObj> tableColumnLookupTool5 = null;
	protected TableColumn<IGiKbToolSetObj, IGiKbToolObj> tableColumnLookupTool6 = null;
	protected TableColumn<IGiKbToolSetObj, IGiKbToolObj> tableColumnLookupTool7 = null;

	public final String S_ColumnNames[] = { "Name" };
	protected ICFFormManager cfFormManager = null;
	protected boolean javafxIsInitializing = true;
	protected boolean javafxSortByChain = false;
	protected ICFLibAnyObj javafxContainer = null;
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


	public GiKbJavaFXToolSetListPane( ICFFormManager formManager,
		IGiKbJavaFXSchema argSchema,
		ICFLibAnyObj argContainer,
		IGiKbToolSetObj argFocus,
		Collection<IGiKbToolSetObj> argDataCollection,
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
		dataTable = new TableView<IGiKbToolSetObj>();
		tableColumnId = new TableColumn<IGiKbToolSetObj,Short>( "Id" );
		tableColumnId.setCellValueFactory( new Callback<CellDataFeatures<IGiKbToolSetObj,Short>,ObservableValue<Short> >() {
			public ObservableValue<Short> call( CellDataFeatures<IGiKbToolSetObj, Short> p ) {
				IGiKbToolSetObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					short value = obj.getRequiredId();
					Short wrapped = Short.valueOf( value );
					ReadOnlyObjectWrapper<Short> observable = new ReadOnlyObjectWrapper<Short>();
					observable.setValue( wrapped );
					return( observable );
				}
			}
		});
		tableColumnId.setCellFactory( new Callback<TableColumn<IGiKbToolSetObj,Short>,TableCell<IGiKbToolSetObj,Short>>() {
			@Override public TableCell<IGiKbToolSetObj,Short> call(
				TableColumn<IGiKbToolSetObj,Short> arg)
			{
				return new CFInt16TableCell<IGiKbToolSetObj>();
			}
		});
		dataTable.getColumns().add( tableColumnId );
		tableColumnName = new TableColumn<IGiKbToolSetObj,String>( "Name" );
		tableColumnName.setCellValueFactory( new Callback<CellDataFeatures<IGiKbToolSetObj,String>,ObservableValue<String> >() {
			public ObservableValue<String> call( CellDataFeatures<IGiKbToolSetObj, String> p ) {
				IGiKbToolSetObj obj = p.getValue();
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
		tableColumnName.setCellFactory( new Callback<TableColumn<IGiKbToolSetObj,String>,TableCell<IGiKbToolSetObj,String>>() {
			@Override public TableCell<IGiKbToolSetObj,String> call(
				TableColumn<IGiKbToolSetObj,String> arg)
			{
				return new CFStringTableCell<IGiKbToolSetObj>();
			}
		});
		dataTable.getColumns().add( tableColumnName );
		tableColumnDescr = new TableColumn<IGiKbToolSetObj,String>( "Description" );
		tableColumnDescr.setCellValueFactory( new Callback<CellDataFeatures<IGiKbToolSetObj,String>,ObservableValue<String> >() {
			public ObservableValue<String> call( CellDataFeatures<IGiKbToolSetObj, String> p ) {
				IGiKbToolSetObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					String value = obj.getOptionalDescr();
					ReadOnlyObjectWrapper<String> observable = new ReadOnlyObjectWrapper<String>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnDescr.setCellFactory( new Callback<TableColumn<IGiKbToolSetObj,String>,TableCell<IGiKbToolSetObj,String>>() {
			@Override public TableCell<IGiKbToolSetObj,String> call(
				TableColumn<IGiKbToolSetObj,String> arg)
			{
				return new CFStringTableCell<IGiKbToolSetObj>();
			}
		});
		dataTable.getColumns().add( tableColumnDescr );
		tableColumnRevisionString = new TableColumn<IGiKbToolSetObj,String>( "Revision String" );
		tableColumnRevisionString.setCellValueFactory( new Callback<CellDataFeatures<IGiKbToolSetObj,String>,ObservableValue<String> >() {
			public ObservableValue<String> call( CellDataFeatures<IGiKbToolSetObj, String> p ) {
				IGiKbToolSetObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					String value = obj.getOptionalRevisionString();
					ReadOnlyObjectWrapper<String> observable = new ReadOnlyObjectWrapper<String>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnRevisionString.setCellFactory( new Callback<TableColumn<IGiKbToolSetObj,String>,TableCell<IGiKbToolSetObj,String>>() {
			@Override public TableCell<IGiKbToolSetObj,String> call(
				TableColumn<IGiKbToolSetObj,String> arg)
			{
				return new CFStringTableCell<IGiKbToolSetObj>();
			}
		});
		dataTable.getColumns().add( tableColumnRevisionString );
		tableColumnIsSupported = new TableColumn<IGiKbToolSetObj,Boolean>( "Is Supported" );
		tableColumnIsSupported.setCellValueFactory( new Callback<CellDataFeatures<IGiKbToolSetObj,Boolean>,ObservableValue<Boolean> >() {
			public ObservableValue<Boolean> call( CellDataFeatures<IGiKbToolSetObj, Boolean> p ) {
				IGiKbToolSetObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					boolean value = obj.getRequiredIsSupported();
					Boolean wrapped = Boolean.valueOf( value );
					ReadOnlyObjectWrapper<Boolean> observable = new ReadOnlyObjectWrapper<Boolean>();
					observable.setValue( wrapped );
					return( observable );
				}
			}
		});
		tableColumnIsSupported.setCellFactory( new Callback<TableColumn<IGiKbToolSetObj,Boolean>,TableCell<IGiKbToolSetObj,Boolean>>() {
			@Override public TableCell<IGiKbToolSetObj,Boolean> call(
				TableColumn<IGiKbToolSetObj,Boolean> arg)
			{
				return new CFBoolTableCell<IGiKbToolSetObj>();
			}
		});
		dataTable.getColumns().add( tableColumnIsSupported );
		tableColumnGenerate = new TableColumn<IGiKbToolSetObj,Boolean>( "Generate" );
		tableColumnGenerate.setCellValueFactory( new Callback<CellDataFeatures<IGiKbToolSetObj,Boolean>,ObservableValue<Boolean> >() {
			public ObservableValue<Boolean> call( CellDataFeatures<IGiKbToolSetObj, Boolean> p ) {
				IGiKbToolSetObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					boolean value = obj.getRequiredGenerate();
					Boolean wrapped = Boolean.valueOf( value );
					ReadOnlyObjectWrapper<Boolean> observable = new ReadOnlyObjectWrapper<Boolean>();
					observable.setValue( wrapped );
					return( observable );
				}
			}
		});
		tableColumnGenerate.setCellFactory( new Callback<TableColumn<IGiKbToolSetObj,Boolean>,TableCell<IGiKbToolSetObj,Boolean>>() {
			@Override public TableCell<IGiKbToolSetObj,Boolean> call(
				TableColumn<IGiKbToolSetObj,Boolean> arg)
			{
				return new CFBoolTableCell<IGiKbToolSetObj>();
			}
		});
		dataTable.getColumns().add( tableColumnGenerate );
		tableColumnLookupTool0 = new TableColumn<IGiKbToolSetObj, IGiKbToolObj>( "Tool0" );
		tableColumnLookupTool0.setCellValueFactory( new Callback<CellDataFeatures<IGiKbToolSetObj,IGiKbToolObj>,ObservableValue<IGiKbToolObj> >() {
			public ObservableValue<IGiKbToolObj> call( CellDataFeatures<IGiKbToolSetObj, IGiKbToolObj> p ) {
				IGiKbToolSetObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					IGiKbToolObj ref = obj.getRequiredLookupTool0();
					ReadOnlyObjectWrapper<IGiKbToolObj> observable = new ReadOnlyObjectWrapper<IGiKbToolObj>();
					observable.setValue( ref );
					return( observable );
				}
			}
		});
		tableColumnLookupTool0.setCellFactory( new Callback<TableColumn<IGiKbToolSetObj,IGiKbToolObj>,TableCell<IGiKbToolSetObj,IGiKbToolObj>>() {
			@Override public TableCell<IGiKbToolSetObj,IGiKbToolObj> call(
				TableColumn<IGiKbToolSetObj,IGiKbToolObj> arg)
			{
				return new CFReferenceTableCell<IGiKbToolSetObj,IGiKbToolObj>();
			}
		});
		dataTable.getColumns().add( tableColumnLookupTool0 );
		tableColumnLookupTool1 = new TableColumn<IGiKbToolSetObj, IGiKbToolObj>( "Tool1" );
		tableColumnLookupTool1.setCellValueFactory( new Callback<CellDataFeatures<IGiKbToolSetObj,IGiKbToolObj>,ObservableValue<IGiKbToolObj> >() {
			public ObservableValue<IGiKbToolObj> call( CellDataFeatures<IGiKbToolSetObj, IGiKbToolObj> p ) {
				IGiKbToolSetObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					IGiKbToolObj ref = obj.getOptionalLookupTool1();
					ReadOnlyObjectWrapper<IGiKbToolObj> observable = new ReadOnlyObjectWrapper<IGiKbToolObj>();
					observable.setValue( ref );
					return( observable );
				}
			}
		});
		tableColumnLookupTool1.setCellFactory( new Callback<TableColumn<IGiKbToolSetObj,IGiKbToolObj>,TableCell<IGiKbToolSetObj,IGiKbToolObj>>() {
			@Override public TableCell<IGiKbToolSetObj,IGiKbToolObj> call(
				TableColumn<IGiKbToolSetObj,IGiKbToolObj> arg)
			{
				return new CFReferenceTableCell<IGiKbToolSetObj,IGiKbToolObj>();
			}
		});
		dataTable.getColumns().add( tableColumnLookupTool1 );
		tableColumnLookupTool2 = new TableColumn<IGiKbToolSetObj, IGiKbToolObj>( "Tool2" );
		tableColumnLookupTool2.setCellValueFactory( new Callback<CellDataFeatures<IGiKbToolSetObj,IGiKbToolObj>,ObservableValue<IGiKbToolObj> >() {
			public ObservableValue<IGiKbToolObj> call( CellDataFeatures<IGiKbToolSetObj, IGiKbToolObj> p ) {
				IGiKbToolSetObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					IGiKbToolObj ref = obj.getOptionalLookupTool2();
					ReadOnlyObjectWrapper<IGiKbToolObj> observable = new ReadOnlyObjectWrapper<IGiKbToolObj>();
					observable.setValue( ref );
					return( observable );
				}
			}
		});
		tableColumnLookupTool2.setCellFactory( new Callback<TableColumn<IGiKbToolSetObj,IGiKbToolObj>,TableCell<IGiKbToolSetObj,IGiKbToolObj>>() {
			@Override public TableCell<IGiKbToolSetObj,IGiKbToolObj> call(
				TableColumn<IGiKbToolSetObj,IGiKbToolObj> arg)
			{
				return new CFReferenceTableCell<IGiKbToolSetObj,IGiKbToolObj>();
			}
		});
		dataTable.getColumns().add( tableColumnLookupTool2 );
		tableColumnLookupTool3 = new TableColumn<IGiKbToolSetObj, IGiKbToolObj>( "Tool3" );
		tableColumnLookupTool3.setCellValueFactory( new Callback<CellDataFeatures<IGiKbToolSetObj,IGiKbToolObj>,ObservableValue<IGiKbToolObj> >() {
			public ObservableValue<IGiKbToolObj> call( CellDataFeatures<IGiKbToolSetObj, IGiKbToolObj> p ) {
				IGiKbToolSetObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					IGiKbToolObj ref = obj.getOptionalLookupTool3();
					ReadOnlyObjectWrapper<IGiKbToolObj> observable = new ReadOnlyObjectWrapper<IGiKbToolObj>();
					observable.setValue( ref );
					return( observable );
				}
			}
		});
		tableColumnLookupTool3.setCellFactory( new Callback<TableColumn<IGiKbToolSetObj,IGiKbToolObj>,TableCell<IGiKbToolSetObj,IGiKbToolObj>>() {
			@Override public TableCell<IGiKbToolSetObj,IGiKbToolObj> call(
				TableColumn<IGiKbToolSetObj,IGiKbToolObj> arg)
			{
				return new CFReferenceTableCell<IGiKbToolSetObj,IGiKbToolObj>();
			}
		});
		dataTable.getColumns().add( tableColumnLookupTool3 );
		tableColumnLookupTool4 = new TableColumn<IGiKbToolSetObj, IGiKbToolObj>( "Tool4" );
		tableColumnLookupTool4.setCellValueFactory( new Callback<CellDataFeatures<IGiKbToolSetObj,IGiKbToolObj>,ObservableValue<IGiKbToolObj> >() {
			public ObservableValue<IGiKbToolObj> call( CellDataFeatures<IGiKbToolSetObj, IGiKbToolObj> p ) {
				IGiKbToolSetObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					IGiKbToolObj ref = obj.getOptionalLookupTool4();
					ReadOnlyObjectWrapper<IGiKbToolObj> observable = new ReadOnlyObjectWrapper<IGiKbToolObj>();
					observable.setValue( ref );
					return( observable );
				}
			}
		});
		tableColumnLookupTool4.setCellFactory( new Callback<TableColumn<IGiKbToolSetObj,IGiKbToolObj>,TableCell<IGiKbToolSetObj,IGiKbToolObj>>() {
			@Override public TableCell<IGiKbToolSetObj,IGiKbToolObj> call(
				TableColumn<IGiKbToolSetObj,IGiKbToolObj> arg)
			{
				return new CFReferenceTableCell<IGiKbToolSetObj,IGiKbToolObj>();
			}
		});
		dataTable.getColumns().add( tableColumnLookupTool4 );
		tableColumnLookupTool5 = new TableColumn<IGiKbToolSetObj, IGiKbToolObj>( "Tool5" );
		tableColumnLookupTool5.setCellValueFactory( new Callback<CellDataFeatures<IGiKbToolSetObj,IGiKbToolObj>,ObservableValue<IGiKbToolObj> >() {
			public ObservableValue<IGiKbToolObj> call( CellDataFeatures<IGiKbToolSetObj, IGiKbToolObj> p ) {
				IGiKbToolSetObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					IGiKbToolObj ref = obj.getOptionalLookupTool5();
					ReadOnlyObjectWrapper<IGiKbToolObj> observable = new ReadOnlyObjectWrapper<IGiKbToolObj>();
					observable.setValue( ref );
					return( observable );
				}
			}
		});
		tableColumnLookupTool5.setCellFactory( new Callback<TableColumn<IGiKbToolSetObj,IGiKbToolObj>,TableCell<IGiKbToolSetObj,IGiKbToolObj>>() {
			@Override public TableCell<IGiKbToolSetObj,IGiKbToolObj> call(
				TableColumn<IGiKbToolSetObj,IGiKbToolObj> arg)
			{
				return new CFReferenceTableCell<IGiKbToolSetObj,IGiKbToolObj>();
			}
		});
		dataTable.getColumns().add( tableColumnLookupTool5 );
		tableColumnLookupTool6 = new TableColumn<IGiKbToolSetObj, IGiKbToolObj>( "Tool6" );
		tableColumnLookupTool6.setCellValueFactory( new Callback<CellDataFeatures<IGiKbToolSetObj,IGiKbToolObj>,ObservableValue<IGiKbToolObj> >() {
			public ObservableValue<IGiKbToolObj> call( CellDataFeatures<IGiKbToolSetObj, IGiKbToolObj> p ) {
				IGiKbToolSetObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					IGiKbToolObj ref = obj.getOptionalLookupTool6();
					ReadOnlyObjectWrapper<IGiKbToolObj> observable = new ReadOnlyObjectWrapper<IGiKbToolObj>();
					observable.setValue( ref );
					return( observable );
				}
			}
		});
		tableColumnLookupTool6.setCellFactory( new Callback<TableColumn<IGiKbToolSetObj,IGiKbToolObj>,TableCell<IGiKbToolSetObj,IGiKbToolObj>>() {
			@Override public TableCell<IGiKbToolSetObj,IGiKbToolObj> call(
				TableColumn<IGiKbToolSetObj,IGiKbToolObj> arg)
			{
				return new CFReferenceTableCell<IGiKbToolSetObj,IGiKbToolObj>();
			}
		});
		dataTable.getColumns().add( tableColumnLookupTool6 );
		tableColumnLookupTool7 = new TableColumn<IGiKbToolSetObj, IGiKbToolObj>( "Tool7" );
		tableColumnLookupTool7.setCellValueFactory( new Callback<CellDataFeatures<IGiKbToolSetObj,IGiKbToolObj>,ObservableValue<IGiKbToolObj> >() {
			public ObservableValue<IGiKbToolObj> call( CellDataFeatures<IGiKbToolSetObj, IGiKbToolObj> p ) {
				IGiKbToolSetObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					IGiKbToolObj ref = obj.getOptionalLookupTool7();
					ReadOnlyObjectWrapper<IGiKbToolObj> observable = new ReadOnlyObjectWrapper<IGiKbToolObj>();
					observable.setValue( ref );
					return( observable );
				}
			}
		});
		tableColumnLookupTool7.setCellFactory( new Callback<TableColumn<IGiKbToolSetObj,IGiKbToolObj>,TableCell<IGiKbToolSetObj,IGiKbToolObj>>() {
			@Override public TableCell<IGiKbToolSetObj,IGiKbToolObj> call(
				TableColumn<IGiKbToolSetObj,IGiKbToolObj> arg)
			{
				return new CFReferenceTableCell<IGiKbToolSetObj,IGiKbToolObj>();
			}
		});
		dataTable.getColumns().add( tableColumnLookupTool7 );
		dataTable.getSelectionModel().selectedItemProperty().addListener(
			new ChangeListener<IGiKbToolSetObj>() {
				@Override public void changed( ObservableValue<? extends IGiKbToolSetObj> observable,
					IGiKbToolSetObj oldValue,
					IGiKbToolSetObj newValue )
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
		if( observableListOfToolSet != null ) {
			dataTable.setItems( observableListOfToolSet );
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
		if( ( value == null ) || ( value instanceof IGiKbToolSetObj ) ) {
			super.setJavaFXFocus( value );
		}
		else {
			throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
				S_ProcName,
				"value",
				value,
				"IGiKbToolSetObj" );
		}
		adjustListButtons();
	}

	public IGiKbToolSetObj getJavaFXFocusAsToolSet() {
		return( (IGiKbToolSetObj)getJavaFXFocus() );
	}

	public void setJavaFXFocusAsToolSet( IGiKbToolSetObj value ) {
		setJavaFXFocus( value );
	}

	public class ToolSetByQualNameComparator
	implements Comparator<IGiKbToolSetObj>
	{
		public ToolSetByQualNameComparator() {
		}

		public int compare( IGiKbToolSetObj lhs, IGiKbToolSetObj rhs ) {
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

	protected ToolSetByQualNameComparator compareToolSetByQualName = new ToolSetByQualNameComparator();

	public Collection<IGiKbToolSetObj> getJavaFXDataCollection() {
		return( javafxDataCollection );
	}

	public void setJavaFXDataCollection( Collection<IGiKbToolSetObj> value ) {
		final String S_ProcName = "setJavaFXDataCollection";
		javafxDataCollection = value;
		observableListOfToolSet = FXCollections.observableArrayList();
		if( javafxDataCollection != null ) {
				Iterator<IGiKbToolSetObj> iter = javafxDataCollection.iterator();
				while( iter.hasNext() ) {
					observableListOfToolSet.add( iter.next() );
				}
				observableListOfToolSet.sort( compareToolSetByQualName );
		}
		if( dataTable != null ) {
			dataTable.setItems( observableListOfToolSet );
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
			buttonAddToolSet = new CFButton();
			buttonAddToolSet.setMinWidth( 200 );
			buttonAddToolSet.setText( "Add Tool Set" );
			buttonAddToolSet.setOnAction( new EventHandler<ActionEvent>() {
				@Override public void handle( ActionEvent e ) {
					final String S_ProcName = "handle";
					try {
						IGiKbSchemaObj schemaObj = (IGiKbSchemaObj)javafxSchema.getSchema();
						IGiKbToolSetObj obj = (IGiKbToolSetObj)schemaObj.getToolSetTableObj().newInstance();
						IGiKbToolSetEditObj edit = (IGiKbToolSetEditObj)( obj.beginEdit() );
						if( edit == null ) {
							throw IYCFNullArgumentException.getService().getInstance( getClass(),
								S_ProcName,
								0,
								"edit" );
						}
						CFBorderPane frame = javafxSchema.getToolSetFactory().newAddForm( cfFormManager, obj, getViewEditClosedCallback(), true );
						IGiKbJavaFXToolSetPaneCommon jpanelCommon = (IGiKbJavaFXToolSetPaneCommon)frame;
						jpanelCommon.setJavaFXFocus( obj );
						jpanelCommon.setPaneMode( CFPane.PaneMode.Add );
						cfFormManager.pushForm( frame );
					}
					catch( Throwable t ) {
						CFConsole.formException( S_FormName, ((CFButton)e.getSource()).getText(), t );
					}
				}
			});
			hboxMenu.getChildren().add( buttonAddToolSet );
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
						IGiKbToolSetObj selectedInstance = getJavaFXFocusAsToolSet();
						if( selectedInstance != null ) {
							int classCode = selectedInstance.getClassCode();
							IGiKbSchema.ClassMapEntry entry = IGiKbSchema.getClassMapByRuntimeClassCode(classCode);
							int backingClassCode = entry.getBackingClassCode();
							if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbToolSet.CLASS_CODE ) {
								CFBorderPane frame = javafxSchema.getToolSetFactory().newViewEditForm( cfFormManager, selectedInstance, getViewEditClosedCallback(), false );
								((IGiKbJavaFXToolSetPaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else {
								throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
									S_ProcName,
									"selectedInstance",
									selectedInstance,
									"IGiKbToolSetObj" );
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
						IGiKbToolSetObj selectedInstance = getJavaFXFocusAsToolSet();
						if( selectedInstance != null ) {
							int classCode = selectedInstance.getClassCode();
							IGiKbSchema.ClassMapEntry entry = IGiKbSchema.getClassMapByRuntimeClassCode(classCode);
							int backingClassCode = entry.getBackingClassCode();
							if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbToolSet.CLASS_CODE ) {
								CFBorderPane frame = javafxSchema.getToolSetFactory().newViewEditForm( cfFormManager, selectedInstance, getViewEditClosedCallback(), false );
								((IGiKbJavaFXToolSetPaneCommon)frame).setPaneMode( CFPane.PaneMode.Edit );
								cfFormManager.pushForm( frame );
							}
							else {
								throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
									S_ProcName,
									"selectedInstance",
									selectedInstance,
									"IGiKbToolSetObj" );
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
						IGiKbToolSetObj selectedInstance = getJavaFXFocusAsToolSet();
						if( selectedInstance != null ) {
							int classCode = selectedInstance.getClassCode();
							IGiKbSchema.ClassMapEntry entry = IGiKbSchema.getClassMapByRuntimeClassCode(classCode);
							int backingClassCode = entry.getBackingClassCode();
							if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbToolSet.CLASS_CODE ) {
								CFBorderPane frame = javafxSchema.getToolSetFactory().newAskDeleteForm( cfFormManager, selectedInstance, getDeleteCallback() );
								((IGiKbJavaFXToolSetPaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else {
								throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
									S_ProcName,
									"selectedInstance",
									selectedInstance,
									"IGiKbToolSetObj" );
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

	public ICFLibAnyObj getJavaFXContainer() {
		return( javafxContainer );
	}

	public void setJavaFXContainer( ICFLibAnyObj value ) {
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
		IGiKbToolSetObj selectedObj = getJavaFXFocusAsToolSet();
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
		if( buttonAddToolSet != null ) {
			buttonAddToolSet.setDisable( ! allowAdds );
		}

	}
}
