// Description: Java 25 JavaFX List of Obj Pane implementation for GelConstrain.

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
 *	GiKbJavaFXGelConstrainListPane JavaFX List of Obj Pane implementation
 *	for GelConstrain.
 */
public class GiKbJavaFXGelConstrainListPane
extends CFBorderPane
implements IGiKbJavaFXGelConstrainPaneList
{
	public static String S_FormName = "List GelConstrain";
	protected IGiKbJavaFXSchema javafxSchema = null;
	protected Collection<IGiKbGelConstrainObj> javafxDataCollection = null;
	protected ObservableList<IGiKbGelConstrainObj> observableListOfGelConstrain = null;
	protected ScrollPane scrollMenu = null;
	protected CFHBox hboxMenu = null;
	protected CFButton buttonAddGelConstrain = null;
	protected CFButton buttonViewSelected = null;
	protected CFButton buttonEditSelected = null;
	protected CFButton buttonDeleteSelected = null;
	protected TableView<IGiKbGelConstrainObj> dataTable = null;
	protected TableColumn<IGiKbGelConstrainObj, Long> tableColumnGelInstId = null;
	protected TableColumn<IGiKbGelConstrainObj, String> tableColumnSourceText = null;
	protected TableColumn<IGiKbGelConstrainObj, Long> tableColumnHardConstraint = null;
	protected TableColumn<IGiKbGelConstrainObj, String> tableColumnConstrainingName = null;
	protected TableColumn<IGiKbGelConstrainObj, IGiKbGelInstructionObj> tableColumnLookupChainInst = null;
	protected TableColumn<IGiKbGelConstrainObj, IGiKbGelInstructionObj> tableColumnLookupRemainder = null;

	public final String S_ColumnNames[] = { "Name" };
	protected ICFFormManager cfFormManager = null;
	protected boolean javafxIsInitializing = true;
	protected boolean javafxSortByChain = false;
	protected IGiKbGelCacheObj javafxContainer = null;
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


	public GiKbJavaFXGelConstrainListPane( ICFFormManager formManager,
		IGiKbJavaFXSchema argSchema,
		IGiKbGelCacheObj argContainer,
		IGiKbGelConstrainObj argFocus,
		Collection<IGiKbGelConstrainObj> argDataCollection,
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
		dataTable = new TableView<IGiKbGelConstrainObj>();
		tableColumnGelInstId = new TableColumn<IGiKbGelConstrainObj,Long>( "GEL Instruction Id" );
		tableColumnGelInstId.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGelConstrainObj,Long>,ObservableValue<Long> >() {
			public ObservableValue<Long> call( CellDataFeatures<IGiKbGelConstrainObj, Long> p ) {
				IGiKbGelInstructionObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					long value = obj.getRequiredGelInstId();
					Long wrapped = Long.valueOf( value );
					ReadOnlyObjectWrapper<Long> observable = new ReadOnlyObjectWrapper<Long>();
					observable.setValue( wrapped );
					return( observable );
				}
			}
		});
		tableColumnGelInstId.setCellFactory( new Callback<TableColumn<IGiKbGelConstrainObj,Long>,TableCell<IGiKbGelConstrainObj,Long>>() {
			@Override public TableCell<IGiKbGelConstrainObj,Long> call(
				TableColumn<IGiKbGelConstrainObj,Long> arg)
			{
				return new CFInt64TableCell<IGiKbGelConstrainObj>();
			}
		});
		dataTable.getColumns().add( tableColumnGelInstId );
		tableColumnSourceText = new TableColumn<IGiKbGelConstrainObj,String>( "Gel Source Text" );
		tableColumnSourceText.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGelConstrainObj,String>,ObservableValue<String> >() {
			public ObservableValue<String> call( CellDataFeatures<IGiKbGelConstrainObj, String> p ) {
				IGiKbGelInstructionObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					String value = obj.getRequiredSourceText();
					ReadOnlyObjectWrapper<String> observable = new ReadOnlyObjectWrapper<String>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnSourceText.setCellFactory( new Callback<TableColumn<IGiKbGelConstrainObj,String>,TableCell<IGiKbGelConstrainObj,String>>() {
			@Override public TableCell<IGiKbGelConstrainObj,String> call(
				TableColumn<IGiKbGelConstrainObj,String> arg)
			{
				return new CFTextTableCell<IGiKbGelConstrainObj>();
			}
		});
		dataTable.getColumns().add( tableColumnSourceText );
		tableColumnHardConstraint = new TableColumn<IGiKbGelConstrainObj,Long>( "HardConstraint" );
		tableColumnHardConstraint.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGelConstrainObj,Long>,ObservableValue<Long> >() {
			public ObservableValue<Long> call( CellDataFeatures<IGiKbGelConstrainObj, Long> p ) {
				IGiKbGelConstrainObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					Long value = obj.getOptionalHardConstraint();
					ReadOnlyObjectWrapper<Long> observable = new ReadOnlyObjectWrapper<Long>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnHardConstraint.setCellFactory( new Callback<TableColumn<IGiKbGelConstrainObj,Long>,TableCell<IGiKbGelConstrainObj,Long>>() {
			@Override public TableCell<IGiKbGelConstrainObj,Long> call(
				TableColumn<IGiKbGelConstrainObj,Long> arg)
			{
				return new CFInt64TableCell<IGiKbGelConstrainObj>();
			}
		});
		dataTable.getColumns().add( tableColumnHardConstraint );
		tableColumnConstrainingName = new TableColumn<IGiKbGelConstrainObj,String>( "ConstrainingName" );
		tableColumnConstrainingName.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGelConstrainObj,String>,ObservableValue<String> >() {
			public ObservableValue<String> call( CellDataFeatures<IGiKbGelConstrainObj, String> p ) {
				IGiKbGelConstrainObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					String value = obj.getOptionalConstrainingName();
					ReadOnlyObjectWrapper<String> observable = new ReadOnlyObjectWrapper<String>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnConstrainingName.setCellFactory( new Callback<TableColumn<IGiKbGelConstrainObj,String>,TableCell<IGiKbGelConstrainObj,String>>() {
			@Override public TableCell<IGiKbGelConstrainObj,String> call(
				TableColumn<IGiKbGelConstrainObj,String> arg)
			{
				return new CFStringTableCell<IGiKbGelConstrainObj>();
			}
		});
		dataTable.getColumns().add( tableColumnConstrainingName );
		tableColumnLookupChainInst = new TableColumn<IGiKbGelConstrainObj, IGiKbGelInstructionObj>( "Chain cached instruction" );
		tableColumnLookupChainInst.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGelConstrainObj,IGiKbGelInstructionObj>,ObservableValue<IGiKbGelInstructionObj> >() {
			public ObservableValue<IGiKbGelInstructionObj> call( CellDataFeatures<IGiKbGelConstrainObj, IGiKbGelInstructionObj> p ) {
				IGiKbGelConstrainObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					IGiKbGelInstructionObj ref = obj.getOptionalLookupChainInst();
					ReadOnlyObjectWrapper<IGiKbGelInstructionObj> observable = new ReadOnlyObjectWrapper<IGiKbGelInstructionObj>();
					observable.setValue( ref );
					return( observable );
				}
			}
		});
		tableColumnLookupChainInst.setCellFactory( new Callback<TableColumn<IGiKbGelConstrainObj,IGiKbGelInstructionObj>,TableCell<IGiKbGelConstrainObj,IGiKbGelInstructionObj>>() {
			@Override public TableCell<IGiKbGelConstrainObj,IGiKbGelInstructionObj> call(
				TableColumn<IGiKbGelConstrainObj,IGiKbGelInstructionObj> arg)
			{
				return new CFReferenceTableCell<IGiKbGelConstrainObj,IGiKbGelInstructionObj>();
			}
		});
		dataTable.getColumns().add( tableColumnLookupChainInst );
		tableColumnLookupRemainder = new TableColumn<IGiKbGelConstrainObj, IGiKbGelInstructionObj>( "Called GEL Instructions" );
		tableColumnLookupRemainder.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGelConstrainObj,IGiKbGelInstructionObj>,ObservableValue<IGiKbGelInstructionObj> >() {
			public ObservableValue<IGiKbGelInstructionObj> call( CellDataFeatures<IGiKbGelConstrainObj, IGiKbGelInstructionObj> p ) {
				IGiKbGelConstrainObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					IGiKbGelInstructionObj ref = obj.getOptionalLookupRemainder();
					ReadOnlyObjectWrapper<IGiKbGelInstructionObj> observable = new ReadOnlyObjectWrapper<IGiKbGelInstructionObj>();
					observable.setValue( ref );
					return( observable );
				}
			}
		});
		tableColumnLookupRemainder.setCellFactory( new Callback<TableColumn<IGiKbGelConstrainObj,IGiKbGelInstructionObj>,TableCell<IGiKbGelConstrainObj,IGiKbGelInstructionObj>>() {
			@Override public TableCell<IGiKbGelConstrainObj,IGiKbGelInstructionObj> call(
				TableColumn<IGiKbGelConstrainObj,IGiKbGelInstructionObj> arg)
			{
				return new CFReferenceTableCell<IGiKbGelConstrainObj,IGiKbGelInstructionObj>();
			}
		});
		dataTable.getColumns().add( tableColumnLookupRemainder );
		dataTable.getSelectionModel().selectedItemProperty().addListener(
			new ChangeListener<IGiKbGelConstrainObj>() {
				@Override public void changed( ObservableValue<? extends IGiKbGelConstrainObj> observable,
					IGiKbGelConstrainObj oldValue,
					IGiKbGelConstrainObj newValue )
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
		if( observableListOfGelConstrain != null ) {
			dataTable.setItems( observableListOfGelConstrain );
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
		if( ( value == null ) || ( value instanceof IGiKbGelConstrainObj ) ) {
			super.setJavaFXFocus( value );
		}
		else {
			throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
				S_ProcName,
				"value",
				value,
				"IGiKbGelConstrainObj" );
		}
		adjustListButtons();
	}

	public IGiKbGelConstrainObj getJavaFXFocusAsGelConstrain() {
		return( (IGiKbGelConstrainObj)getJavaFXFocus() );
	}

	public void setJavaFXFocusAsGelConstrain( IGiKbGelConstrainObj value ) {
		setJavaFXFocus( value );
	}

	public class GelConstrainByQualNameComparator
	implements Comparator<IGiKbGelConstrainObj>
	{
		public GelConstrainByQualNameComparator() {
		}

		public int compare( IGiKbGelConstrainObj lhs, IGiKbGelConstrainObj rhs ) {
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

	protected GelConstrainByQualNameComparator compareGelConstrainByQualName = new GelConstrainByQualNameComparator();

	public Collection<IGiKbGelConstrainObj> getJavaFXDataCollection() {
		return( javafxDataCollection );
	}

	public void setJavaFXDataCollection( Collection<IGiKbGelConstrainObj> value ) {
		final String S_ProcName = "setJavaFXDataCollection";
		javafxDataCollection = value;
		observableListOfGelConstrain = FXCollections.observableArrayList();
		if( javafxDataCollection != null ) {
				Iterator<IGiKbGelConstrainObj> iter = javafxDataCollection.iterator();
				while( iter.hasNext() ) {
					observableListOfGelConstrain.add( iter.next() );
				}
				observableListOfGelConstrain.sort( compareGelConstrainByQualName );
		}
		if( dataTable != null ) {
			dataTable.setItems( observableListOfGelConstrain );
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
			buttonAddGelConstrain = new CFButton();
			buttonAddGelConstrain.setMinWidth( 200 );
			buttonAddGelConstrain.setText( "Add GelConstrain" );
			buttonAddGelConstrain.setOnAction( new EventHandler<ActionEvent>() {
				@Override public void handle( ActionEvent e ) {
					final String S_ProcName = "handle";
					try {
						IGiKbSchemaObj schemaObj = (IGiKbSchemaObj)javafxSchema.getSchema();
						IGiKbGelConstrainObj obj = (IGiKbGelConstrainObj)schemaObj.getGelConstrainTableObj().newInstance();
						IGiKbGelConstrainEditObj edit = (IGiKbGelConstrainEditObj)( obj.beginEdit() );
						if( edit == null ) {
							throw IYCFNullArgumentException.getService().getInstance( getClass(),
								S_ProcName,
								0,
								"edit" );
						}
								IGiKbTenantObj secTenant = schemaObj.getSecTenant();
								edit.setRequiredOwnerTenant( secTenant );
								IGiKbGelCacheObj container = (IGiKbGelCacheObj)( getJavaFXContainer() );
								if( container == null ) {
									throw IYCFNullArgumentException.getService().getInstance( getClass(),
										S_ProcName,
										0,
										"JavaFXContainer" );
								}
								edit.setRequiredContainerGelCache( container );
						CFBorderPane frame = javafxSchema.getGelConstrainFactory().newAddForm( cfFormManager, obj, getViewEditClosedCallback(), true );
						IGiKbJavaFXGelConstrainPaneCommon jpanelCommon = (IGiKbJavaFXGelConstrainPaneCommon)frame;
						jpanelCommon.setJavaFXFocus( obj );
						jpanelCommon.setPaneMode( CFPane.PaneMode.Add );
						cfFormManager.pushForm( frame );
					}
					catch( Throwable t ) {
						CFConsole.formException( S_FormName, ((CFButton)e.getSource()).getText(), t );
					}
				}
			});
			hboxMenu.getChildren().add( buttonAddGelConstrain );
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
						IGiKbGelConstrainObj selectedInstance = getJavaFXFocusAsGelConstrain();
						if( selectedInstance != null ) {
							int classCode = selectedInstance.getClassCode();
							IGiKbSchema.ClassMapEntry entry = IGiKbSchema.getClassMapByRuntimeClassCode(classCode);
							int backingClassCode = entry.getBackingClassCode();
							if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelConstrain.CLASS_CODE ) {
								CFBorderPane frame = javafxSchema.getGelConstrainFactory().newViewEditForm( cfFormManager, selectedInstance, getViewEditClosedCallback(), false );
								((IGiKbJavaFXGelConstrainPaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else {
								throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
									S_ProcName,
									"selectedInstance",
									selectedInstance,
									"IGiKbGelConstrainObj" );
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
						IGiKbGelConstrainObj selectedInstance = getJavaFXFocusAsGelConstrain();
						if( selectedInstance != null ) {
							int classCode = selectedInstance.getClassCode();
							IGiKbSchema.ClassMapEntry entry = IGiKbSchema.getClassMapByRuntimeClassCode(classCode);
							int backingClassCode = entry.getBackingClassCode();
							if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelConstrain.CLASS_CODE ) {
								CFBorderPane frame = javafxSchema.getGelConstrainFactory().newViewEditForm( cfFormManager, selectedInstance, getViewEditClosedCallback(), false );
								((IGiKbJavaFXGelConstrainPaneCommon)frame).setPaneMode( CFPane.PaneMode.Edit );
								cfFormManager.pushForm( frame );
							}
							else {
								throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
									S_ProcName,
									"selectedInstance",
									selectedInstance,
									"IGiKbGelConstrainObj" );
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
						IGiKbGelConstrainObj selectedInstance = getJavaFXFocusAsGelConstrain();
						if( selectedInstance != null ) {
							int classCode = selectedInstance.getClassCode();
							IGiKbSchema.ClassMapEntry entry = IGiKbSchema.getClassMapByRuntimeClassCode(classCode);
							int backingClassCode = entry.getBackingClassCode();
							if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelConstrain.CLASS_CODE ) {
								CFBorderPane frame = javafxSchema.getGelConstrainFactory().newAskDeleteForm( cfFormManager, selectedInstance, getDeleteCallback() );
								((IGiKbJavaFXGelConstrainPaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else {
								throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
									S_ProcName,
									"selectedInstance",
									selectedInstance,
									"IGiKbGelConstrainObj" );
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

	public IGiKbGelCacheObj getJavaFXContainer() {
		return( javafxContainer );
	}

	public void setJavaFXContainer( IGiKbGelCacheObj value ) {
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
		IGiKbGelConstrainObj selectedObj = getJavaFXFocusAsGelConstrain();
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
		if( buttonAddGelConstrain != null ) {
			buttonAddGelConstrain.setDisable( ! allowAdds );
		}

	}
}
