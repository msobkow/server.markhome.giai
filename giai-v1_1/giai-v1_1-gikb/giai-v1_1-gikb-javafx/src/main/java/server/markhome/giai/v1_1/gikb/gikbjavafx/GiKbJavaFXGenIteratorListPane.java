// Description: Java 25 JavaFX List of Obj Pane implementation for GenIterator.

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
 *	GiKbJavaFXGenIteratorListPane JavaFX List of Obj Pane implementation
 *	for GenIterator.
 */
public class GiKbJavaFXGenIteratorListPane
extends CFBorderPane
implements IGiKbJavaFXGenIteratorPaneList
{
	public static String S_FormName = "List Generation Iterator";
	protected IGiKbJavaFXSchema javafxSchema = null;
	protected Collection<IGiKbGenIteratorObj> javafxDataCollection = null;
	protected ObservableList<IGiKbGenIteratorObj> observableListOfGenIterator = null;
	protected ScrollPane scrollMenu = null;
	protected CFHBox hboxMenu = null;
	protected CFButton buttonAddGenIterator = null;
	protected CFButton buttonViewSelected = null;
	protected CFButton buttonEditSelected = null;
	protected CFButton buttonDeleteSelected = null;
	protected TableView<IGiKbGenIteratorObj> dataTable = null;
	protected TableColumn<IGiKbGenIteratorObj, Long> tableColumnItemId = null;
	protected TableColumn<IGiKbGenIteratorObj, String> tableColumnName = null;
	protected TableColumn<IGiKbGenIteratorObj, Long> tableColumnGelExecutableTenantId = null;
	protected TableColumn<IGiKbGenIteratorObj, Long> tableColumnGelExecutableGelCacheId = null;
	protected TableColumn<IGiKbGenIteratorObj, Long> tableColumnGelExecutableId = null;
	protected TableColumn<IGiKbGenIteratorObj, IGiKbRuleTypeObj> tableColumnLookupRuleType = null;
	protected TableColumn<IGiKbGenIteratorObj, IGiKbToolSetObj> tableColumnLookupToolSet = null;
	protected TableColumn<IGiKbGenIteratorObj, IGiKbDefClassObj> tableColumnLookupScopeDef = null;
	protected TableColumn<IGiKbGenIteratorObj, IGiKbDefClassObj> tableColumnLookupGenDef = null;
	protected TableColumn<IGiKbGenIteratorObj, IGiKbGenItemObj> tableColumnLookupProbe = null;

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


	public GiKbJavaFXGenIteratorListPane( ICFFormManager formManager,
		IGiKbJavaFXSchema argSchema,
		IGiKbRuleCartObj argContainer,
		IGiKbGenIteratorObj argFocus,
		Collection<IGiKbGenIteratorObj> argDataCollection,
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
		dataTable = new TableView<IGiKbGenIteratorObj>();
		tableColumnItemId = new TableColumn<IGiKbGenIteratorObj,Long>( "Item Id" );
		tableColumnItemId.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenIteratorObj,Long>,ObservableValue<Long> >() {
			public ObservableValue<Long> call( CellDataFeatures<IGiKbGenIteratorObj, Long> p ) {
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
		tableColumnItemId.setCellFactory( new Callback<TableColumn<IGiKbGenIteratorObj,Long>,TableCell<IGiKbGenIteratorObj,Long>>() {
			@Override public TableCell<IGiKbGenIteratorObj,Long> call(
				TableColumn<IGiKbGenIteratorObj,Long> arg)
			{
				return new CFInt64TableCell<IGiKbGenIteratorObj>();
			}
		});
		dataTable.getColumns().add( tableColumnItemId );
		tableColumnName = new TableColumn<IGiKbGenIteratorObj,String>( "Name" );
		tableColumnName.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenIteratorObj,String>,ObservableValue<String> >() {
			public ObservableValue<String> call( CellDataFeatures<IGiKbGenIteratorObj, String> p ) {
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
		tableColumnName.setCellFactory( new Callback<TableColumn<IGiKbGenIteratorObj,String>,TableCell<IGiKbGenIteratorObj,String>>() {
			@Override public TableCell<IGiKbGenIteratorObj,String> call(
				TableColumn<IGiKbGenIteratorObj,String> arg)
			{
				return new CFStringTableCell<IGiKbGenIteratorObj>();
			}
		});
		dataTable.getColumns().add( tableColumnName );
		tableColumnGelExecutableTenantId = new TableColumn<IGiKbGenIteratorObj,Long>( "GelExecutableTenantId" );
		tableColumnGelExecutableTenantId.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenIteratorObj,Long>,ObservableValue<Long> >() {
			public ObservableValue<Long> call( CellDataFeatures<IGiKbGenIteratorObj, Long> p ) {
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
		tableColumnGelExecutableTenantId.setCellFactory( new Callback<TableColumn<IGiKbGenIteratorObj,Long>,TableCell<IGiKbGenIteratorObj,Long>>() {
			@Override public TableCell<IGiKbGenIteratorObj,Long> call(
				TableColumn<IGiKbGenIteratorObj,Long> arg)
			{
				return new CFInt64TableCell<IGiKbGenIteratorObj>();
			}
		});
		dataTable.getColumns().add( tableColumnGelExecutableTenantId );
		tableColumnGelExecutableGelCacheId = new TableColumn<IGiKbGenIteratorObj,Long>( "GelCache Id" );
		tableColumnGelExecutableGelCacheId.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenIteratorObj,Long>,ObservableValue<Long> >() {
			public ObservableValue<Long> call( CellDataFeatures<IGiKbGenIteratorObj, Long> p ) {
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
		tableColumnGelExecutableGelCacheId.setCellFactory( new Callback<TableColumn<IGiKbGenIteratorObj,Long>,TableCell<IGiKbGenIteratorObj,Long>>() {
			@Override public TableCell<IGiKbGenIteratorObj,Long> call(
				TableColumn<IGiKbGenIteratorObj,Long> arg)
			{
				return new CFInt64TableCell<IGiKbGenIteratorObj>();
			}
		});
		dataTable.getColumns().add( tableColumnGelExecutableGelCacheId );
		tableColumnGelExecutableId = new TableColumn<IGiKbGenIteratorObj,Long>( "GEL Executable Id" );
		tableColumnGelExecutableId.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenIteratorObj,Long>,ObservableValue<Long> >() {
			public ObservableValue<Long> call( CellDataFeatures<IGiKbGenIteratorObj, Long> p ) {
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
		tableColumnGelExecutableId.setCellFactory( new Callback<TableColumn<IGiKbGenIteratorObj,Long>,TableCell<IGiKbGenIteratorObj,Long>>() {
			@Override public TableCell<IGiKbGenIteratorObj,Long> call(
				TableColumn<IGiKbGenIteratorObj,Long> arg)
			{
				return new CFInt64TableCell<IGiKbGenIteratorObj>();
			}
		});
		dataTable.getColumns().add( tableColumnGelExecutableId );
		tableColumnLookupRuleType = new TableColumn<IGiKbGenIteratorObj, IGiKbRuleTypeObj>( "RuleType" );
		tableColumnLookupRuleType.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenIteratorObj,IGiKbRuleTypeObj>,ObservableValue<IGiKbRuleTypeObj> >() {
			public ObservableValue<IGiKbRuleTypeObj> call( CellDataFeatures<IGiKbGenIteratorObj, IGiKbRuleTypeObj> p ) {
				IGiKbGenIteratorObj obj = p.getValue();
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
		tableColumnLookupRuleType.setCellFactory( new Callback<TableColumn<IGiKbGenIteratorObj,IGiKbRuleTypeObj>,TableCell<IGiKbGenIteratorObj,IGiKbRuleTypeObj>>() {
			@Override public TableCell<IGiKbGenIteratorObj,IGiKbRuleTypeObj> call(
				TableColumn<IGiKbGenIteratorObj,IGiKbRuleTypeObj> arg)
			{
				return new CFReferenceTableCell<IGiKbGenIteratorObj,IGiKbRuleTypeObj>();
			}
		});
		dataTable.getColumns().add( tableColumnLookupRuleType );
		tableColumnLookupToolSet = new TableColumn<IGiKbGenIteratorObj, IGiKbToolSetObj>( "ToolSet" );
		tableColumnLookupToolSet.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenIteratorObj,IGiKbToolSetObj>,ObservableValue<IGiKbToolSetObj> >() {
			public ObservableValue<IGiKbToolSetObj> call( CellDataFeatures<IGiKbGenIteratorObj, IGiKbToolSetObj> p ) {
				IGiKbGenIteratorObj obj = p.getValue();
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
		tableColumnLookupToolSet.setCellFactory( new Callback<TableColumn<IGiKbGenIteratorObj,IGiKbToolSetObj>,TableCell<IGiKbGenIteratorObj,IGiKbToolSetObj>>() {
			@Override public TableCell<IGiKbGenIteratorObj,IGiKbToolSetObj> call(
				TableColumn<IGiKbGenIteratorObj,IGiKbToolSetObj> arg)
			{
				return new CFReferenceTableCell<IGiKbGenIteratorObj,IGiKbToolSetObj>();
			}
		});
		dataTable.getColumns().add( tableColumnLookupToolSet );
		tableColumnLookupScopeDef = new TableColumn<IGiKbGenIteratorObj, IGiKbDefClassObj>( "ScopeDef" );
		tableColumnLookupScopeDef.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenIteratorObj,IGiKbDefClassObj>,ObservableValue<IGiKbDefClassObj> >() {
			public ObservableValue<IGiKbDefClassObj> call( CellDataFeatures<IGiKbGenIteratorObj, IGiKbDefClassObj> p ) {
				IGiKbGenIteratorObj obj = p.getValue();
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
		tableColumnLookupScopeDef.setCellFactory( new Callback<TableColumn<IGiKbGenIteratorObj,IGiKbDefClassObj>,TableCell<IGiKbGenIteratorObj,IGiKbDefClassObj>>() {
			@Override public TableCell<IGiKbGenIteratorObj,IGiKbDefClassObj> call(
				TableColumn<IGiKbGenIteratorObj,IGiKbDefClassObj> arg)
			{
				return new CFReferenceTableCell<IGiKbGenIteratorObj,IGiKbDefClassObj>();
			}
		});
		dataTable.getColumns().add( tableColumnLookupScopeDef );
		tableColumnLookupGenDef = new TableColumn<IGiKbGenIteratorObj, IGiKbDefClassObj>( "GenDef" );
		tableColumnLookupGenDef.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenIteratorObj,IGiKbDefClassObj>,ObservableValue<IGiKbDefClassObj> >() {
			public ObservableValue<IGiKbDefClassObj> call( CellDataFeatures<IGiKbGenIteratorObj, IGiKbDefClassObj> p ) {
				IGiKbGenIteratorObj obj = p.getValue();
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
		tableColumnLookupGenDef.setCellFactory( new Callback<TableColumn<IGiKbGenIteratorObj,IGiKbDefClassObj>,TableCell<IGiKbGenIteratorObj,IGiKbDefClassObj>>() {
			@Override public TableCell<IGiKbGenIteratorObj,IGiKbDefClassObj> call(
				TableColumn<IGiKbGenIteratorObj,IGiKbDefClassObj> arg)
			{
				return new CFReferenceTableCell<IGiKbGenIteratorObj,IGiKbDefClassObj>();
			}
		});
		dataTable.getColumns().add( tableColumnLookupGenDef );
		tableColumnLookupProbe = new TableColumn<IGiKbGenIteratorObj, IGiKbGenItemObj>( "GenItem Probe Link" );
		tableColumnLookupProbe.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGenIteratorObj,IGiKbGenItemObj>,ObservableValue<IGiKbGenItemObj> >() {
			public ObservableValue<IGiKbGenItemObj> call( CellDataFeatures<IGiKbGenIteratorObj, IGiKbGenItemObj> p ) {
				IGiKbGenIteratorObj obj = p.getValue();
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
		tableColumnLookupProbe.setCellFactory( new Callback<TableColumn<IGiKbGenIteratorObj,IGiKbGenItemObj>,TableCell<IGiKbGenIteratorObj,IGiKbGenItemObj>>() {
			@Override public TableCell<IGiKbGenIteratorObj,IGiKbGenItemObj> call(
				TableColumn<IGiKbGenIteratorObj,IGiKbGenItemObj> arg)
			{
				return new CFReferenceTableCell<IGiKbGenIteratorObj,IGiKbGenItemObj>();
			}
		});
		dataTable.getColumns().add( tableColumnLookupProbe );
		dataTable.getSelectionModel().selectedItemProperty().addListener(
			new ChangeListener<IGiKbGenIteratorObj>() {
				@Override public void changed( ObservableValue<? extends IGiKbGenIteratorObj> observable,
					IGiKbGenIteratorObj oldValue,
					IGiKbGenIteratorObj newValue )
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
		if( observableListOfGenIterator != null ) {
			dataTable.setItems( observableListOfGenIterator );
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
		if( ( value == null ) || ( value instanceof IGiKbGenIteratorObj ) ) {
			super.setJavaFXFocus( value );
		}
		else {
			throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
				S_ProcName,
				"value",
				value,
				"IGiKbGenIteratorObj" );
		}
		adjustListButtons();
	}

	public IGiKbGenIteratorObj getJavaFXFocusAsGenIterator() {
		return( (IGiKbGenIteratorObj)getJavaFXFocus() );
	}

	public void setJavaFXFocusAsGenIterator( IGiKbGenIteratorObj value ) {
		setJavaFXFocus( value );
	}

	public class GenIteratorByQualNameComparator
	implements Comparator<IGiKbGenIteratorObj>
	{
		public GenIteratorByQualNameComparator() {
		}

		public int compare( IGiKbGenIteratorObj lhs, IGiKbGenIteratorObj rhs ) {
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

	protected GenIteratorByQualNameComparator compareGenIteratorByQualName = new GenIteratorByQualNameComparator();

	public Collection<IGiKbGenIteratorObj> getJavaFXDataCollection() {
		return( javafxDataCollection );
	}

	public void setJavaFXDataCollection( Collection<IGiKbGenIteratorObj> value ) {
		final String S_ProcName = "setJavaFXDataCollection";
		javafxDataCollection = value;
		observableListOfGenIterator = FXCollections.observableArrayList();
		if( javafxDataCollection != null ) {
				Iterator<IGiKbGenIteratorObj> iter = javafxDataCollection.iterator();
				while( iter.hasNext() ) {
					observableListOfGenIterator.add( iter.next() );
				}
				observableListOfGenIterator.sort( compareGenIteratorByQualName );
		}
		if( dataTable != null ) {
			dataTable.setItems( observableListOfGenIterator );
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
			buttonAddGenIterator = new CFButton();
			buttonAddGenIterator.setMinWidth( 200 );
			buttonAddGenIterator.setText( "Add Generation Iterator" );
			buttonAddGenIterator.setOnAction( new EventHandler<ActionEvent>() {
				@Override public void handle( ActionEvent e ) {
					final String S_ProcName = "handle";
					try {
						IGiKbSchemaObj schemaObj = (IGiKbSchemaObj)javafxSchema.getSchema();
						IGiKbGenIteratorObj obj = (IGiKbGenIteratorObj)schemaObj.getGenIteratorTableObj().newInstance();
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
						CFBorderPane frame = javafxSchema.getGenIteratorFactory().newAddForm( cfFormManager, obj, getViewEditClosedCallback(), true );
						IGiKbJavaFXGenIteratorPaneCommon jpanelCommon = (IGiKbJavaFXGenIteratorPaneCommon)frame;
						jpanelCommon.setJavaFXFocus( obj );
						jpanelCommon.setPaneMode( CFPane.PaneMode.Add );
						cfFormManager.pushForm( frame );
					}
					catch( Throwable t ) {
						CFConsole.formException( S_FormName, ((CFButton)e.getSource()).getText(), t );
					}
				}
			});
			hboxMenu.getChildren().add( buttonAddGenIterator );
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
						IGiKbGenIteratorObj selectedInstance = getJavaFXFocusAsGenIterator();
						if( selectedInstance != null ) {
							int classCode = selectedInstance.getClassCode();
							IGiKbSchema.ClassMapEntry entry = IGiKbSchema.getClassMapByRuntimeClassCode(classCode);
							int backingClassCode = entry.getBackingClassCode();
							if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGenIterator.CLASS_CODE ) {
								CFBorderPane frame = javafxSchema.getGenIteratorFactory().newViewEditForm( cfFormManager, selectedInstance, getViewEditClosedCallback(), false );
								((IGiKbJavaFXGenIteratorPaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else {
								throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
									S_ProcName,
									"selectedInstance",
									selectedInstance,
									"IGiKbGenIteratorObj" );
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
						IGiKbGenIteratorObj selectedInstance = getJavaFXFocusAsGenIterator();
						if( selectedInstance != null ) {
							int classCode = selectedInstance.getClassCode();
							IGiKbSchema.ClassMapEntry entry = IGiKbSchema.getClassMapByRuntimeClassCode(classCode);
							int backingClassCode = entry.getBackingClassCode();
							if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGenIterator.CLASS_CODE ) {
								CFBorderPane frame = javafxSchema.getGenIteratorFactory().newViewEditForm( cfFormManager, selectedInstance, getViewEditClosedCallback(), false );
								((IGiKbJavaFXGenIteratorPaneCommon)frame).setPaneMode( CFPane.PaneMode.Edit );
								cfFormManager.pushForm( frame );
							}
							else {
								throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
									S_ProcName,
									"selectedInstance",
									selectedInstance,
									"IGiKbGenIteratorObj" );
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
						IGiKbGenIteratorObj selectedInstance = getJavaFXFocusAsGenIterator();
						if( selectedInstance != null ) {
							int classCode = selectedInstance.getClassCode();
							IGiKbSchema.ClassMapEntry entry = IGiKbSchema.getClassMapByRuntimeClassCode(classCode);
							int backingClassCode = entry.getBackingClassCode();
							if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGenIterator.CLASS_CODE ) {
								CFBorderPane frame = javafxSchema.getGenIteratorFactory().newAskDeleteForm( cfFormManager, selectedInstance, getDeleteCallback() );
								((IGiKbJavaFXGenIteratorPaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else {
								throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
									S_ProcName,
									"selectedInstance",
									selectedInstance,
									"IGiKbGenIteratorObj" );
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
		IGiKbGenIteratorObj selectedObj = getJavaFXFocusAsGenIterator();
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
		if( buttonAddGenIterator != null ) {
			buttonAddGenIterator.setDisable( ! allowAdds );
		}

	}
}
