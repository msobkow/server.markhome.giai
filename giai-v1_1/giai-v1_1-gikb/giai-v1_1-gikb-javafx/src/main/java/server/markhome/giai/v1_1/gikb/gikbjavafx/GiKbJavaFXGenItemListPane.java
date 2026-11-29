// Description: Java 25 JavaFX List of Obj Pane implementation for GenItem.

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
 *	GiKbJavaFXGenItemListPane JavaFX List of Obj Pane implementation
 *	for GenItem.
 */
public class GiKbJavaFXGenItemListPane
extends CFBorderPane
implements IGiKbJavaFXGenItemPaneList
{
	public static String S_FormName = "List Generation Item";
	protected IGiKbJavaFXSchema javafxSchema = null;
	protected Collection<IGiKbGenItemObj> javafxDataCollection = null;
	protected ObservableList<IGiKbGenItemObj> observableListOfGenItem = null;
	protected ScrollPane scrollMenu = null;
	protected CFHBox hboxMenu = null;
	protected ScrollPane scrollMenuAdd = null;
	protected CFVBox vboxMenuAdd = null;
	protected CFButton buttonAdd = null;
	protected CFButton buttonCancelAdd = null;
	protected CFButton buttonAddGenItem = null;
	protected CFButton buttonAddGenIterator = null;
	protected CFButton buttonAddGenReference = null;
	protected CFButton buttonAddGenRule = null;
	protected CFButton buttonAddGenTrunc = null;
	protected CFButton buttonAddGenFile = null;
	protected CFButton buttonAddGenBind = null;
	protected CFButton buttonViewSelected = null;
	protected CFButton buttonEditSelected = null;
	protected CFButton buttonDeleteSelected = null;
	protected TableView<IGiKbGenItemObj> dataTable = null;
	protected TableColumn<IGiKbGenItemObj,String> tableColumnObjKind = null;
	protected TableColumn<IGiKbGenItemObj, Long> tableColumnItemId = null;
	protected TableColumn<IGiKbGenItemObj, String> tableColumnName = null;
	protected TableColumn<IGiKbGenItemObj, Long> tableColumnGelExecutableTenantId = null;
	protected TableColumn<IGiKbGenItemObj, Long> tableColumnGelExecutableGelCacheId = null;
	protected TableColumn<IGiKbGenItemObj, Long> tableColumnGelExecutableId = null;
	protected TableColumn<IGiKbGenItemObj, IGiKbRuleTypeObj> tableColumnLookupRuleType = null;
	protected TableColumn<IGiKbGenItemObj, IGiKbToolSetObj> tableColumnLookupToolSet = null;
	protected TableColumn<IGiKbGenItemObj, IGiKbDefClassObj> tableColumnLookupScopeDef = null;
	protected TableColumn<IGiKbGenItemObj, IGiKbDefClassObj> tableColumnLookupGenDef = null;
	protected TableColumn<IGiKbGenItemObj, IGiKbGenItemObj> tableColumnLookupProbe = null;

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


	public GiKbJavaFXGenItemListPane( ICFFormManager formManager,
		IGiKbJavaFXSchema argSchema,
		IGiKbRuleCartObj argContainer,
		IGiKbGenItemObj argFocus,
		Collection<IGiKbGenItemObj> argDataCollection,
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
		dataTable = new TableView<IGiKbGenItemObj>();
		tableColumnObjKind = new TableColumn<IGiKbGenItemObj,String>( "Class Code" );
		tableColumnObjKind.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenItemObj,String>,ObservableValue<String> >() {
			@Override public ObservableValue<String> call( CellDataFeatures<IGiKbGenItemObj, String> p ) {
				IGiKbGenItemObj obj = p.getValue();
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
		tableColumnObjKind.setCellFactory( new Callback<TableColumn<IGiKbGenItemObj,String>,TableCell<IGiKbGenItemObj,String>>() {
			@Override public TableCell<IGiKbGenItemObj,String> call(
				TableColumn<IGiKbGenItemObj,String> arg)
			{
				return new CFStringTableCell<IGiKbGenItemObj>();
			}
		});
		dataTable.getColumns().add( tableColumnObjKind );
		tableColumnItemId = new TableColumn<IGiKbGenItemObj,Long>( "Item Id" );
		tableColumnItemId.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenItemObj,Long>,ObservableValue<Long> >() {
			public ObservableValue<Long> call( CellDataFeatures<IGiKbGenItemObj, Long> p ) {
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
		tableColumnItemId.setCellFactory( new Callback<TableColumn<IGiKbGenItemObj,Long>,TableCell<IGiKbGenItemObj,Long>>() {
			@Override public TableCell<IGiKbGenItemObj,Long> call(
				TableColumn<IGiKbGenItemObj,Long> arg)
			{
				return new CFInt64TableCell<IGiKbGenItemObj>();
			}
		});
		dataTable.getColumns().add( tableColumnItemId );
		tableColumnName = new TableColumn<IGiKbGenItemObj,String>( "Name" );
		tableColumnName.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenItemObj,String>,ObservableValue<String> >() {
			public ObservableValue<String> call( CellDataFeatures<IGiKbGenItemObj, String> p ) {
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
		tableColumnName.setCellFactory( new Callback<TableColumn<IGiKbGenItemObj,String>,TableCell<IGiKbGenItemObj,String>>() {
			@Override public TableCell<IGiKbGenItemObj,String> call(
				TableColumn<IGiKbGenItemObj,String> arg)
			{
				return new CFStringTableCell<IGiKbGenItemObj>();
			}
		});
		dataTable.getColumns().add( tableColumnName );
		tableColumnGelExecutableTenantId = new TableColumn<IGiKbGenItemObj,Long>( "GelExecutableTenantId" );
		tableColumnGelExecutableTenantId.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenItemObj,Long>,ObservableValue<Long> >() {
			public ObservableValue<Long> call( CellDataFeatures<IGiKbGenItemObj, Long> p ) {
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
		tableColumnGelExecutableTenantId.setCellFactory( new Callback<TableColumn<IGiKbGenItemObj,Long>,TableCell<IGiKbGenItemObj,Long>>() {
			@Override public TableCell<IGiKbGenItemObj,Long> call(
				TableColumn<IGiKbGenItemObj,Long> arg)
			{
				return new CFInt64TableCell<IGiKbGenItemObj>();
			}
		});
		dataTable.getColumns().add( tableColumnGelExecutableTenantId );
		tableColumnGelExecutableGelCacheId = new TableColumn<IGiKbGenItemObj,Long>( "GelCache Id" );
		tableColumnGelExecutableGelCacheId.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenItemObj,Long>,ObservableValue<Long> >() {
			public ObservableValue<Long> call( CellDataFeatures<IGiKbGenItemObj, Long> p ) {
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
		tableColumnGelExecutableGelCacheId.setCellFactory( new Callback<TableColumn<IGiKbGenItemObj,Long>,TableCell<IGiKbGenItemObj,Long>>() {
			@Override public TableCell<IGiKbGenItemObj,Long> call(
				TableColumn<IGiKbGenItemObj,Long> arg)
			{
				return new CFInt64TableCell<IGiKbGenItemObj>();
			}
		});
		dataTable.getColumns().add( tableColumnGelExecutableGelCacheId );
		tableColumnGelExecutableId = new TableColumn<IGiKbGenItemObj,Long>( "GEL Executable Id" );
		tableColumnGelExecutableId.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenItemObj,Long>,ObservableValue<Long> >() {
			public ObservableValue<Long> call( CellDataFeatures<IGiKbGenItemObj, Long> p ) {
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
		tableColumnGelExecutableId.setCellFactory( new Callback<TableColumn<IGiKbGenItemObj,Long>,TableCell<IGiKbGenItemObj,Long>>() {
			@Override public TableCell<IGiKbGenItemObj,Long> call(
				TableColumn<IGiKbGenItemObj,Long> arg)
			{
				return new CFInt64TableCell<IGiKbGenItemObj>();
			}
		});
		dataTable.getColumns().add( tableColumnGelExecutableId );
		tableColumnLookupRuleType = new TableColumn<IGiKbGenItemObj, IGiKbRuleTypeObj>( "RuleType" );
		tableColumnLookupRuleType.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenItemObj,IGiKbRuleTypeObj>,ObservableValue<IGiKbRuleTypeObj> >() {
			public ObservableValue<IGiKbRuleTypeObj> call( CellDataFeatures<IGiKbGenItemObj, IGiKbRuleTypeObj> p ) {
				IGiKbGenItemObj obj = p.getValue();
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
		tableColumnLookupRuleType.setCellFactory( new Callback<TableColumn<IGiKbGenItemObj,IGiKbRuleTypeObj>,TableCell<IGiKbGenItemObj,IGiKbRuleTypeObj>>() {
			@Override public TableCell<IGiKbGenItemObj,IGiKbRuleTypeObj> call(
				TableColumn<IGiKbGenItemObj,IGiKbRuleTypeObj> arg)
			{
				return new CFReferenceTableCell<IGiKbGenItemObj,IGiKbRuleTypeObj>();
			}
		});
		dataTable.getColumns().add( tableColumnLookupRuleType );
		tableColumnLookupToolSet = new TableColumn<IGiKbGenItemObj, IGiKbToolSetObj>( "ToolSet" );
		tableColumnLookupToolSet.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenItemObj,IGiKbToolSetObj>,ObservableValue<IGiKbToolSetObj> >() {
			public ObservableValue<IGiKbToolSetObj> call( CellDataFeatures<IGiKbGenItemObj, IGiKbToolSetObj> p ) {
				IGiKbGenItemObj obj = p.getValue();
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
		tableColumnLookupToolSet.setCellFactory( new Callback<TableColumn<IGiKbGenItemObj,IGiKbToolSetObj>,TableCell<IGiKbGenItemObj,IGiKbToolSetObj>>() {
			@Override public TableCell<IGiKbGenItemObj,IGiKbToolSetObj> call(
				TableColumn<IGiKbGenItemObj,IGiKbToolSetObj> arg)
			{
				return new CFReferenceTableCell<IGiKbGenItemObj,IGiKbToolSetObj>();
			}
		});
		dataTable.getColumns().add( tableColumnLookupToolSet );
		tableColumnLookupScopeDef = new TableColumn<IGiKbGenItemObj, IGiKbDefClassObj>( "ScopeDef" );
		tableColumnLookupScopeDef.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenItemObj,IGiKbDefClassObj>,ObservableValue<IGiKbDefClassObj> >() {
			public ObservableValue<IGiKbDefClassObj> call( CellDataFeatures<IGiKbGenItemObj, IGiKbDefClassObj> p ) {
				IGiKbGenItemObj obj = p.getValue();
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
		tableColumnLookupScopeDef.setCellFactory( new Callback<TableColumn<IGiKbGenItemObj,IGiKbDefClassObj>,TableCell<IGiKbGenItemObj,IGiKbDefClassObj>>() {
			@Override public TableCell<IGiKbGenItemObj,IGiKbDefClassObj> call(
				TableColumn<IGiKbGenItemObj,IGiKbDefClassObj> arg)
			{
				return new CFReferenceTableCell<IGiKbGenItemObj,IGiKbDefClassObj>();
			}
		});
		dataTable.getColumns().add( tableColumnLookupScopeDef );
		tableColumnLookupGenDef = new TableColumn<IGiKbGenItemObj, IGiKbDefClassObj>( "GenDef" );
		tableColumnLookupGenDef.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenItemObj,IGiKbDefClassObj>,ObservableValue<IGiKbDefClassObj> >() {
			public ObservableValue<IGiKbDefClassObj> call( CellDataFeatures<IGiKbGenItemObj, IGiKbDefClassObj> p ) {
				IGiKbGenItemObj obj = p.getValue();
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
		tableColumnLookupGenDef.setCellFactory( new Callback<TableColumn<IGiKbGenItemObj,IGiKbDefClassObj>,TableCell<IGiKbGenItemObj,IGiKbDefClassObj>>() {
			@Override public TableCell<IGiKbGenItemObj,IGiKbDefClassObj> call(
				TableColumn<IGiKbGenItemObj,IGiKbDefClassObj> arg)
			{
				return new CFReferenceTableCell<IGiKbGenItemObj,IGiKbDefClassObj>();
			}
		});
		dataTable.getColumns().add( tableColumnLookupGenDef );
		tableColumnLookupProbe = new TableColumn<IGiKbGenItemObj, IGiKbGenItemObj>( "GenItem Probe Link" );
		tableColumnLookupProbe.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenItemObj,IGiKbGenItemObj>,ObservableValue<IGiKbGenItemObj> >() {
			public ObservableValue<IGiKbGenItemObj> call( CellDataFeatures<IGiKbGenItemObj, IGiKbGenItemObj> p ) {
				IGiKbGenItemObj obj = p.getValue();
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
		tableColumnLookupProbe.setCellFactory( new Callback<TableColumn<IGiKbGenItemObj,IGiKbGenItemObj>,TableCell<IGiKbGenItemObj,IGiKbGenItemObj>>() {
			@Override public TableCell<IGiKbGenItemObj,IGiKbGenItemObj> call(
				TableColumn<IGiKbGenItemObj,IGiKbGenItemObj> arg)
			{
				return new CFReferenceTableCell<IGiKbGenItemObj,IGiKbGenItemObj>();
			}
		});
		dataTable.getColumns().add( tableColumnLookupProbe );
		dataTable.getSelectionModel().selectedItemProperty().addListener(
			new ChangeListener<IGiKbGenItemObj>() {
				@Override public void changed( ObservableValue<? extends IGiKbGenItemObj> observable,
					IGiKbGenItemObj oldValue,
					IGiKbGenItemObj newValue )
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
		if( observableListOfGenItem != null ) {
			dataTable.setItems( observableListOfGenItem );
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
		if( ( value == null ) || ( value instanceof IGiKbGenItemObj ) ) {
			super.setJavaFXFocus( value );
		}
		else {
			throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
				S_ProcName,
				"value",
				value,
				"IGiKbGenItemObj" );
		}
		adjustListButtons();
	}

	public IGiKbGenItemObj getJavaFXFocusAsGenItem() {
		return( (IGiKbGenItemObj)getJavaFXFocus() );
	}

	public void setJavaFXFocusAsGenItem( IGiKbGenItemObj value ) {
		setJavaFXFocus( value );
	}

	public class GenItemByQualNameComparator
	implements Comparator<IGiKbGenItemObj>
	{
		public GenItemByQualNameComparator() {
		}

		public int compare( IGiKbGenItemObj lhs, IGiKbGenItemObj rhs ) {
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

	protected GenItemByQualNameComparator compareGenItemByQualName = new GenItemByQualNameComparator();

	public Collection<IGiKbGenItemObj> getJavaFXDataCollection() {
		return( javafxDataCollection );
	}

	public void setJavaFXDataCollection( Collection<IGiKbGenItemObj> value ) {
		final String S_ProcName = "setJavaFXDataCollection";
		javafxDataCollection = value;
		observableListOfGenItem = FXCollections.observableArrayList();
		if( javafxDataCollection != null ) {
				Iterator<IGiKbGenItemObj> iter = javafxDataCollection.iterator();
				while( iter.hasNext() ) {
					observableListOfGenItem.add( iter.next() );
				}
				observableListOfGenItem.sort( compareGenItemByQualName );
		}
		if( dataTable != null ) {
			dataTable.setItems( observableListOfGenItem );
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
				LinkedList<CFButton> list = new LinkedList<CFButton>();

				vboxMenuAdd = new CFVBox( 10 );
					buttonAddGenItem = new CFButton();
					buttonAddGenItem.setMinWidth( 200 );
					buttonAddGenItem.setText( "Add Generation Item" );
					buttonAddGenItem.setOnAction( new EventHandler<ActionEvent>() {
						@Override public void handle( ActionEvent e ) {
							final String S_ProcName = "handle";
							try {
								IGiKbSchemaObj schemaObj = (IGiKbSchemaObj)javafxSchema.getSchema();
								IGiKbGenItemObj obj = (IGiKbGenItemObj)schemaObj.getGenItemTableObj().newInstance();
								CFBorderPane frame = javafxSchema.getGenItemFactory().newAddForm( cfFormManager, obj, getViewEditClosedCallback(), true );
								IGiKbGenItemEditObj edit = (IGiKbGenItemEditObj)( obj.beginEdit() );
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
								IGiKbJavaFXGenItemPaneCommon jpanelCommon = (IGiKbJavaFXGenItemPaneCommon)frame;
								jpanelCommon.setJavaFXFocus( obj );
								jpanelCommon.setPaneMode( CFPane.PaneMode.Add );
								cfFormManager.pushForm( frame );
								setLeft( null );
								adjustListButtons();
							}
							catch( Throwable t ) {
								CFConsole.formException( S_FormName, ((CFButton)e.getSource()).getText(), t );
							}
						}
					});
					if( javafxContainer instanceof IGiKbRuleCartObj ) {
						list.add( buttonAddGenItem );
					}
					buttonAddGenIterator = new CFButton();
					buttonAddGenIterator.setMinWidth( 200 );
					buttonAddGenIterator.setText( "Add Generation Iterator" );
					buttonAddGenIterator.setOnAction( new EventHandler<ActionEvent>() {
						@Override public void handle( ActionEvent e ) {
							final String S_ProcName = "handle";
							try {
								IGiKbSchemaObj schemaObj = (IGiKbSchemaObj)javafxSchema.getSchema();
								IGiKbGenIteratorObj obj = (IGiKbGenIteratorObj)schemaObj.getGenIteratorTableObj().newInstance();
								CFBorderPane frame = javafxSchema.getGenIteratorFactory().newAddForm( cfFormManager, obj, getViewEditClosedCallback(), true );
								IGiKbGenIteratorEditObj edit = (IGiKbGenIteratorEditObj)( obj.beginEdit() );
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
								IGiKbJavaFXGenIteratorPaneCommon jpanelCommon = (IGiKbJavaFXGenIteratorPaneCommon)frame;
								jpanelCommon.setJavaFXFocus( obj );
								jpanelCommon.setPaneMode( CFPane.PaneMode.Add );
								cfFormManager.pushForm( frame );
								setLeft( null );
								adjustListButtons();
							}
							catch( Throwable t ) {
								CFConsole.formException( S_FormName, ((CFButton)e.getSource()).getText(), t );
							}
						}
					});
					if( javafxContainer instanceof IGiKbRuleCartObj ) {
						list.add( buttonAddGenIterator );
					}
					buttonAddGenReference = new CFButton();
					buttonAddGenReference.setMinWidth( 200 );
					buttonAddGenReference.setText( "Add Generation Reference" );
					buttonAddGenReference.setOnAction( new EventHandler<ActionEvent>() {
						@Override public void handle( ActionEvent e ) {
							final String S_ProcName = "handle";
							try {
								IGiKbSchemaObj schemaObj = (IGiKbSchemaObj)javafxSchema.getSchema();
								IGiKbGenReferenceObj obj = (IGiKbGenReferenceObj)schemaObj.getGenReferenceTableObj().newInstance();
								CFBorderPane frame = javafxSchema.getGenReferenceFactory().newAddForm( cfFormManager, obj, getViewEditClosedCallback(), true );
								IGiKbGenReferenceEditObj edit = (IGiKbGenReferenceEditObj)( obj.beginEdit() );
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
								IGiKbJavaFXGenReferencePaneCommon jpanelCommon = (IGiKbJavaFXGenReferencePaneCommon)frame;
								jpanelCommon.setJavaFXFocus( obj );
								jpanelCommon.setPaneMode( CFPane.PaneMode.Add );
								cfFormManager.pushForm( frame );
								setLeft( null );
								adjustListButtons();
							}
							catch( Throwable t ) {
								CFConsole.formException( S_FormName, ((CFButton)e.getSource()).getText(), t );
							}
						}
					});
					if( javafxContainer instanceof IGiKbRuleCartObj ) {
						list.add( buttonAddGenReference );
					}
					buttonAddGenRule = new CFButton();
					buttonAddGenRule.setMinWidth( 200 );
					buttonAddGenRule.setText( "Add Generation Rule" );
					buttonAddGenRule.setOnAction( new EventHandler<ActionEvent>() {
						@Override public void handle( ActionEvent e ) {
							final String S_ProcName = "handle";
							try {
								IGiKbSchemaObj schemaObj = (IGiKbSchemaObj)javafxSchema.getSchema();
								IGiKbGenRuleObj obj = (IGiKbGenRuleObj)schemaObj.getGenRuleTableObj().newInstance();
								CFBorderPane frame = javafxSchema.getGenRuleFactory().newAddForm( cfFormManager, obj, getViewEditClosedCallback(), true );
								IGiKbGenRuleEditObj edit = (IGiKbGenRuleEditObj)( obj.beginEdit() );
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
								IGiKbJavaFXGenRulePaneCommon jpanelCommon = (IGiKbJavaFXGenRulePaneCommon)frame;
								jpanelCommon.setJavaFXFocus( obj );
								jpanelCommon.setPaneMode( CFPane.PaneMode.Add );
								cfFormManager.pushForm( frame );
								setLeft( null );
								adjustListButtons();
							}
							catch( Throwable t ) {
								CFConsole.formException( S_FormName, ((CFButton)e.getSource()).getText(), t );
							}
						}
					});
					if( javafxContainer instanceof IGiKbRuleCartObj ) {
						list.add( buttonAddGenRule );
					}
					buttonAddGenTrunc = new CFButton();
					buttonAddGenTrunc.setMinWidth( 200 );
					buttonAddGenTrunc.setText( "Add Generation Truncation" );
					buttonAddGenTrunc.setOnAction( new EventHandler<ActionEvent>() {
						@Override public void handle( ActionEvent e ) {
							final String S_ProcName = "handle";
							try {
								IGiKbSchemaObj schemaObj = (IGiKbSchemaObj)javafxSchema.getSchema();
								IGiKbGenTruncObj obj = (IGiKbGenTruncObj)schemaObj.getGenTruncTableObj().newInstance();
								CFBorderPane frame = javafxSchema.getGenTruncFactory().newAddForm( cfFormManager, obj, getViewEditClosedCallback(), true );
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
								IGiKbJavaFXGenTruncPaneCommon jpanelCommon = (IGiKbJavaFXGenTruncPaneCommon)frame;
								jpanelCommon.setJavaFXFocus( obj );
								jpanelCommon.setPaneMode( CFPane.PaneMode.Add );
								cfFormManager.pushForm( frame );
								setLeft( null );
								adjustListButtons();
							}
							catch( Throwable t ) {
								CFConsole.formException( S_FormName, ((CFButton)e.getSource()).getText(), t );
							}
						}
					});
					if( javafxContainer instanceof IGiKbRuleCartObj ) {
						list.add( buttonAddGenTrunc );
					}
					buttonAddGenFile = new CFButton();
					buttonAddGenFile.setMinWidth( 200 );
					buttonAddGenFile.setText( "Add Generation File" );
					buttonAddGenFile.setOnAction( new EventHandler<ActionEvent>() {
						@Override public void handle( ActionEvent e ) {
							final String S_ProcName = "handle";
							try {
								IGiKbSchemaObj schemaObj = (IGiKbSchemaObj)javafxSchema.getSchema();
								IGiKbGenFileObj obj = (IGiKbGenFileObj)schemaObj.getGenFileTableObj().newInstance();
								CFBorderPane frame = javafxSchema.getGenFileFactory().newAddForm( cfFormManager, obj, getViewEditClosedCallback(), true );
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
								IGiKbJavaFXGenFilePaneCommon jpanelCommon = (IGiKbJavaFXGenFilePaneCommon)frame;
								jpanelCommon.setJavaFXFocus( obj );
								jpanelCommon.setPaneMode( CFPane.PaneMode.Add );
								cfFormManager.pushForm( frame );
								setLeft( null );
								adjustListButtons();
							}
							catch( Throwable t ) {
								CFConsole.formException( S_FormName, ((CFButton)e.getSource()).getText(), t );
							}
						}
					});
					if( javafxContainer instanceof IGiKbRuleCartObj ) {
						list.add( buttonAddGenFile );
					}
					buttonAddGenBind = new CFButton();
					buttonAddGenBind.setMinWidth( 200 );
					buttonAddGenBind.setText( "Add Generation Binding" );
					buttonAddGenBind.setOnAction( new EventHandler<ActionEvent>() {
						@Override public void handle( ActionEvent e ) {
							final String S_ProcName = "handle";
							try {
								IGiKbSchemaObj schemaObj = (IGiKbSchemaObj)javafxSchema.getSchema();
								IGiKbGenBindObj obj = (IGiKbGenBindObj)schemaObj.getGenBindTableObj().newInstance();
								CFBorderPane frame = javafxSchema.getGenBindFactory().newAddForm( cfFormManager, obj, getViewEditClosedCallback(), true );
								IGiKbGenBindEditObj edit = (IGiKbGenBindEditObj)( obj.beginEdit() );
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
								IGiKbJavaFXGenBindPaneCommon jpanelCommon = (IGiKbJavaFXGenBindPaneCommon)frame;
								jpanelCommon.setJavaFXFocus( obj );
								jpanelCommon.setPaneMode( CFPane.PaneMode.Add );
								cfFormManager.pushForm( frame );
								setLeft( null );
								adjustListButtons();
							}
							catch( Throwable t ) {
								CFConsole.formException( S_FormName, ((CFButton)e.getSource()).getText(), t );
							}
						}
					});
					if( javafxContainer instanceof IGiKbRuleCartObj ) {
						list.add( buttonAddGenBind );
					}

				int len = list.size();
				CFButton arr[] = new CFButton[len];
				Iterator<CFButton> iter = list.iterator();
				int idx = 0;
				while( iter.hasNext() ) {
					arr[idx++] = iter.next();
				}
				Arrays.sort( arr, new CompareCFButtonByText() );
				for( idx = 0; idx < len; idx ++ ) {
					vboxMenuAdd.getChildren().add( arr[idx] );
				}

				buttonCancelAdd = new CFButton();
				buttonCancelAdd.setMinWidth( 200 );
				buttonCancelAdd.setText( "Cancel Add..." );
				buttonCancelAdd.setOnAction( new EventHandler<ActionEvent>() {
					@Override public void handle( ActionEvent e ) {
						final String S_ProcName = "handle";
						try {
							setLeft( null );
							adjustListButtons();
						}
						catch( Throwable t ) {
							CFConsole.formException( S_FormName, ((CFButton)e.getSource()).getText(), t );
						}
					}
				});
				vboxMenuAdd.getChildren().add( buttonCancelAdd );

				scrollMenuAdd = new ScrollPane();
				scrollMenuAdd.setMinWidth( 240 );
				scrollMenuAdd.setMaxWidth( 240 );
				scrollMenuAdd.setFitToWidth( true );
				scrollMenuAdd.setHbarPolicy( ScrollBarPolicy.NEVER );
				scrollMenuAdd.setVbarPolicy( ScrollBarPolicy.AS_NEEDED );
				scrollMenuAdd.setContent( vboxMenuAdd );

			buttonAdd = new CFButton();
			buttonAdd.setMinWidth( 200 );
			buttonAdd.setText( "Add..." );
			buttonAdd.setOnAction( new EventHandler<ActionEvent>() {
				@Override public void handle( ActionEvent e ) {
					final String S_ProcName = "handle";
					try {
						setLeft( scrollMenuAdd );
						adjustListButtons();
					}
					catch( Throwable t ) {
						CFConsole.formException( S_FormName, ((CFButton)e.getSource()).getText(), t );
					}
				}
			});
			hboxMenu.getChildren().add( buttonAdd );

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
						IGiKbGenItemObj selectedInstance = getJavaFXFocusAsGenItem();
						if( selectedInstance != null ) {
							int classCode = selectedInstance.getClassCode();
							IGiKbSchema.ClassMapEntry entry = IGiKbSchema.getClassMapByRuntimeClassCode(classCode);
							int backingClassCode = entry.getBackingClassCode();
							if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGenItem.CLASS_CODE ) {
								CFBorderPane frame = javafxSchema.getGenItemFactory().newViewEditForm( cfFormManager, selectedInstance, getViewEditClosedCallback(), false );
								((IGiKbJavaFXGenItemPaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGenIterator.CLASS_CODE ) {
								IGiKbGenIteratorObj obj = (IGiKbGenIteratorObj)selectedInstance;
								CFBorderPane frame = javafxSchema.getGenIteratorFactory().newViewEditForm( cfFormManager, obj, getViewEditClosedCallback(), false );
								((IGiKbJavaFXGenIteratorPaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGenReference.CLASS_CODE ) {
								IGiKbGenReferenceObj obj = (IGiKbGenReferenceObj)selectedInstance;
								CFBorderPane frame = javafxSchema.getGenReferenceFactory().newViewEditForm( cfFormManager, obj, getViewEditClosedCallback(), false );
								((IGiKbJavaFXGenReferencePaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGenRule.CLASS_CODE ) {
								IGiKbGenRuleObj obj = (IGiKbGenRuleObj)selectedInstance;
								CFBorderPane frame = javafxSchema.getGenRuleFactory().newViewEditForm( cfFormManager, obj, getViewEditClosedCallback(), false );
								((IGiKbJavaFXGenRulePaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGenTrunc.CLASS_CODE ) {
								IGiKbGenTruncObj obj = (IGiKbGenTruncObj)selectedInstance;
								CFBorderPane frame = javafxSchema.getGenTruncFactory().newViewEditForm( cfFormManager, obj, getViewEditClosedCallback(), false );
								((IGiKbJavaFXGenTruncPaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGenFile.CLASS_CODE ) {
								IGiKbGenFileObj obj = (IGiKbGenFileObj)selectedInstance;
								CFBorderPane frame = javafxSchema.getGenFileFactory().newViewEditForm( cfFormManager, obj, getViewEditClosedCallback(), false );
								((IGiKbJavaFXGenFilePaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGenBind.CLASS_CODE ) {
								IGiKbGenBindObj obj = (IGiKbGenBindObj)selectedInstance;
								CFBorderPane frame = javafxSchema.getGenBindFactory().newViewEditForm( cfFormManager, obj, getViewEditClosedCallback(), false );
								((IGiKbJavaFXGenBindPaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else {
								throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
									S_ProcName,
									"selectedInstance",
									selectedInstance,
									"IGiKbGenItemObj, IGiKbGenIteratorObj, IGiKbGenReferenceObj, IGiKbGenRuleObj, IGiKbGenTruncObj, IGiKbGenFileObj, IGiKbGenBindObj" );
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
						IGiKbGenItemObj selectedInstance = getJavaFXFocusAsGenItem();
						if( selectedInstance != null ) {
							int classCode = selectedInstance.getClassCode();
							IGiKbSchema.ClassMapEntry entry = IGiKbSchema.getClassMapByRuntimeClassCode(classCode);
							int backingClassCode = entry.getBackingClassCode();
							if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGenItem.CLASS_CODE ) {
								CFBorderPane frame = javafxSchema.getGenItemFactory().newViewEditForm( cfFormManager, selectedInstance, getViewEditClosedCallback(), false );
								((IGiKbJavaFXGenItemPaneCommon)frame).setPaneMode( CFPane.PaneMode.Edit );
								cfFormManager.pushForm( frame );
							}
							else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGenIterator.CLASS_CODE ) {
								IGiKbGenIteratorObj obj = (IGiKbGenIteratorObj)selectedInstance;
								CFBorderPane frame = javafxSchema.getGenIteratorFactory().newViewEditForm( cfFormManager, obj, getViewEditClosedCallback(), false );
								((IGiKbJavaFXGenIteratorPaneCommon)frame).setPaneMode( CFPane.PaneMode.Edit );
								cfFormManager.pushForm( frame );
							}
							else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGenReference.CLASS_CODE ) {
								IGiKbGenReferenceObj obj = (IGiKbGenReferenceObj)selectedInstance;
								CFBorderPane frame = javafxSchema.getGenReferenceFactory().newViewEditForm( cfFormManager, obj, getViewEditClosedCallback(), false );
								((IGiKbJavaFXGenReferencePaneCommon)frame).setPaneMode( CFPane.PaneMode.Edit );
								cfFormManager.pushForm( frame );
							}
							else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGenRule.CLASS_CODE ) {
								IGiKbGenRuleObj obj = (IGiKbGenRuleObj)selectedInstance;
								CFBorderPane frame = javafxSchema.getGenRuleFactory().newViewEditForm( cfFormManager, obj, getViewEditClosedCallback(), false );
								((IGiKbJavaFXGenRulePaneCommon)frame).setPaneMode( CFPane.PaneMode.Edit );
								cfFormManager.pushForm( frame );
							}
							else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGenTrunc.CLASS_CODE ) {
								IGiKbGenTruncObj obj = (IGiKbGenTruncObj)selectedInstance;
								CFBorderPane frame = javafxSchema.getGenTruncFactory().newViewEditForm( cfFormManager, obj, getViewEditClosedCallback(), false );
								((IGiKbJavaFXGenTruncPaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGenFile.CLASS_CODE ) {
								IGiKbGenFileObj obj = (IGiKbGenFileObj)selectedInstance;
								CFBorderPane frame = javafxSchema.getGenFileFactory().newViewEditForm( cfFormManager, obj, getViewEditClosedCallback(), false );
								((IGiKbJavaFXGenFilePaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGenBind.CLASS_CODE ) {
								IGiKbGenBindObj obj = (IGiKbGenBindObj)selectedInstance;
								CFBorderPane frame = javafxSchema.getGenBindFactory().newViewEditForm( cfFormManager, obj, getViewEditClosedCallback(), false );
								((IGiKbJavaFXGenBindPaneCommon)frame).setPaneMode( CFPane.PaneMode.Edit );
								cfFormManager.pushForm( frame );
							}
							else {
								throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
									S_ProcName,
									"selectedInstance",
									selectedInstance,
									"IGiKbGenItemObj, IGiKbGenIteratorObj, IGiKbGenReferenceObj, IGiKbGenRuleObj, IGiKbGenTruncObj, IGiKbGenFileObj, IGiKbGenBindObj" );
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
						IGiKbGenItemObj selectedInstance = getJavaFXFocusAsGenItem();
						if( selectedInstance != null ) {
							int classCode = selectedInstance.getClassCode();
							IGiKbSchema.ClassMapEntry entry = IGiKbSchema.getClassMapByRuntimeClassCode(classCode);
							int backingClassCode = entry.getBackingClassCode();
							if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGenItem.CLASS_CODE ) {
								CFBorderPane frame = javafxSchema.getGenItemFactory().newAskDeleteForm( cfFormManager, selectedInstance, getDeleteCallback() );
								((IGiKbJavaFXGenItemPaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGenIterator.CLASS_CODE ) {
								IGiKbGenIteratorObj obj = (IGiKbGenIteratorObj)selectedInstance;
								CFBorderPane frame = javafxSchema.getGenIteratorFactory().newAskDeleteForm( cfFormManager, obj, getDeleteCallback() );
								((IGiKbJavaFXGenIteratorPaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGenReference.CLASS_CODE ) {
								IGiKbGenReferenceObj obj = (IGiKbGenReferenceObj)selectedInstance;
								CFBorderPane frame = javafxSchema.getGenReferenceFactory().newAskDeleteForm( cfFormManager, obj, getDeleteCallback() );
								((IGiKbJavaFXGenReferencePaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGenRule.CLASS_CODE ) {
								IGiKbGenRuleObj obj = (IGiKbGenRuleObj)selectedInstance;
								CFBorderPane frame = javafxSchema.getGenRuleFactory().newAskDeleteForm( cfFormManager, obj, getDeleteCallback() );
								((IGiKbJavaFXGenRulePaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGenTrunc.CLASS_CODE ) {
								IGiKbGenTruncObj obj = (IGiKbGenTruncObj)selectedInstance;
								CFBorderPane frame = javafxSchema.getGenTruncFactory().newAskDeleteForm( cfFormManager, obj, getDeleteCallback() );
								((IGiKbJavaFXGenTruncPaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGenFile.CLASS_CODE ) {
								IGiKbGenFileObj obj = (IGiKbGenFileObj)selectedInstance;
								CFBorderPane frame = javafxSchema.getGenFileFactory().newAskDeleteForm( cfFormManager, obj, getDeleteCallback() );
								((IGiKbJavaFXGenFilePaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGenBind.CLASS_CODE ) {
								IGiKbGenBindObj obj = (IGiKbGenBindObj)selectedInstance;
								CFBorderPane frame = javafxSchema.getGenBindFactory().newAskDeleteForm( cfFormManager, obj, getDeleteCallback() );
								((IGiKbJavaFXGenBindPaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else {
								throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
									S_ProcName,
									"selectedInstance",
									selectedInstance,
									"IGiKbGenItemObj, IGiKbGenIteratorObj, IGiKbGenReferenceObj, IGiKbGenRuleObj, IGiKbGenTruncObj, IGiKbGenFileObj, IGiKbGenBindObj" );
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
		IGiKbGenItemObj selectedObj = getJavaFXFocusAsGenItem();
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
		if( buttonAddGenItem != null ) {
			buttonAddGenItem.setDisable( ! allowAdds );
		}

		if( buttonAdd != null ) {
			buttonAdd.setDisable( ! allowAdds );
		}
	}
}
