// Description: Java 25 JavaFX List of Obj Pane implementation for GelInstruction.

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
 *	GiKbJavaFXGelInstructionListPane JavaFX List of Obj Pane implementation
 *	for GelInstruction.
 */
public class GiKbJavaFXGelInstructionListPane
extends CFBorderPane
implements IGiKbJavaFXGelInstructionPaneList
{
	public static String S_FormName = "List GelInstruction";
	protected IGiKbJavaFXSchema javafxSchema = null;
	protected Collection<IGiKbGelInstructionObj> javafxDataCollection = null;
	protected ObservableList<IGiKbGelInstructionObj> observableListOfGelInstruction = null;
	protected ScrollPane scrollMenu = null;
	protected CFHBox hboxMenu = null;
	protected ScrollPane scrollMenuAdd = null;
	protected CFVBox vboxMenuAdd = null;
	protected CFButton buttonAdd = null;
	protected CFButton buttonCancelAdd = null;
	protected CFButton buttonAddGelInstruction = null;
	protected CFButton buttonAddGelIterator = null;
	protected CFButton buttonAddGelSpread = null;
	protected CFButton buttonAddGelPop = null;
	protected CFButton buttonAddGelPrefixLine = null;
	protected CFButton buttonAddGelReference = null;
	protected CFButton buttonAddGelCall = null;
	protected CFButton buttonAddGelSequence = null;
	protected CFButton buttonAddGelExecutable = null;
	protected CFButton buttonAddGelSwitch = null;
	protected CFButton buttonAddGelBoilerplate = null;
	protected CFButton buttonAddGelError = null;
	protected CFButton buttonAddGelBuiltin = null;
	protected CFButton buttonAddGelConstrain = null;
	protected CFButton buttonAddGelCounter = null;
	protected CFButton buttonAddGelExpansion = null;
	protected CFButton buttonAddGelModifier = null;
	protected CFButton buttonViewSelected = null;
	protected CFButton buttonEditSelected = null;
	protected CFButton buttonDeleteSelected = null;
	protected TableView<IGiKbGelInstructionObj> dataTable = null;
	protected TableColumn<IGiKbGelInstructionObj,String> tableColumnObjKind = null;
	protected TableColumn<IGiKbGelInstructionObj, Long> tableColumnGelInstId = null;
	protected TableColumn<IGiKbGelInstructionObj, String> tableColumnSourceText = null;
	protected TableColumn<IGiKbGelInstructionObj, IGiKbGelInstructionObj> tableColumnLookupChainInst = null;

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


	public GiKbJavaFXGelInstructionListPane( ICFFormManager formManager,
		IGiKbJavaFXSchema argSchema,
		IGiKbGelCacheObj argContainer,
		IGiKbGelInstructionObj argFocus,
		Collection<IGiKbGelInstructionObj> argDataCollection,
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
		dataTable = new TableView<IGiKbGelInstructionObj>();
		tableColumnObjKind = new TableColumn<IGiKbGelInstructionObj,String>( "Class Code" );
		tableColumnObjKind.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGelInstructionObj,String>,ObservableValue<String> >() {
			@Override public ObservableValue<String> call( CellDataFeatures<IGiKbGelInstructionObj, String> p ) {
				IGiKbGelInstructionObj obj = p.getValue();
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
		tableColumnObjKind.setCellFactory( new Callback<TableColumn<IGiKbGelInstructionObj,String>,TableCell<IGiKbGelInstructionObj,String>>() {
			@Override public TableCell<IGiKbGelInstructionObj,String> call(
				TableColumn<IGiKbGelInstructionObj,String> arg)
			{
				return new CFStringTableCell<IGiKbGelInstructionObj>();
			}
		});
		dataTable.getColumns().add( tableColumnObjKind );
		tableColumnGelInstId = new TableColumn<IGiKbGelInstructionObj,Long>( "GEL Instruction Id" );
		tableColumnGelInstId.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGelInstructionObj,Long>,ObservableValue<Long> >() {
			public ObservableValue<Long> call( CellDataFeatures<IGiKbGelInstructionObj, Long> p ) {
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
		tableColumnGelInstId.setCellFactory( new Callback<TableColumn<IGiKbGelInstructionObj,Long>,TableCell<IGiKbGelInstructionObj,Long>>() {
			@Override public TableCell<IGiKbGelInstructionObj,Long> call(
				TableColumn<IGiKbGelInstructionObj,Long> arg)
			{
				return new CFInt64TableCell<IGiKbGelInstructionObj>();
			}
		});
		dataTable.getColumns().add( tableColumnGelInstId );
		tableColumnSourceText = new TableColumn<IGiKbGelInstructionObj,String>( "Gel Source Text" );
		tableColumnSourceText.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGelInstructionObj,String>,ObservableValue<String> >() {
			public ObservableValue<String> call( CellDataFeatures<IGiKbGelInstructionObj, String> p ) {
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
		tableColumnSourceText.setCellFactory( new Callback<TableColumn<IGiKbGelInstructionObj,String>,TableCell<IGiKbGelInstructionObj,String>>() {
			@Override public TableCell<IGiKbGelInstructionObj,String> call(
				TableColumn<IGiKbGelInstructionObj,String> arg)
			{
				return new CFTextTableCell<IGiKbGelInstructionObj>();
			}
		});
		dataTable.getColumns().add( tableColumnSourceText );
		tableColumnLookupChainInst = new TableColumn<IGiKbGelInstructionObj, IGiKbGelInstructionObj>( "Chain cached instruction" );
		tableColumnLookupChainInst.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGelInstructionObj,IGiKbGelInstructionObj>,ObservableValue<IGiKbGelInstructionObj> >() {
			public ObservableValue<IGiKbGelInstructionObj> call( CellDataFeatures<IGiKbGelInstructionObj, IGiKbGelInstructionObj> p ) {
				IGiKbGelInstructionObj obj = p.getValue();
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
		tableColumnLookupChainInst.setCellFactory( new Callback<TableColumn<IGiKbGelInstructionObj,IGiKbGelInstructionObj>,TableCell<IGiKbGelInstructionObj,IGiKbGelInstructionObj>>() {
			@Override public TableCell<IGiKbGelInstructionObj,IGiKbGelInstructionObj> call(
				TableColumn<IGiKbGelInstructionObj,IGiKbGelInstructionObj> arg)
			{
				return new CFReferenceTableCell<IGiKbGelInstructionObj,IGiKbGelInstructionObj>();
			}
		});
		dataTable.getColumns().add( tableColumnLookupChainInst );
		dataTable.getSelectionModel().selectedItemProperty().addListener(
			new ChangeListener<IGiKbGelInstructionObj>() {
				@Override public void changed( ObservableValue<? extends IGiKbGelInstructionObj> observable,
					IGiKbGelInstructionObj oldValue,
					IGiKbGelInstructionObj newValue )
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
		if( observableListOfGelInstruction != null ) {
			dataTable.setItems( observableListOfGelInstruction );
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
		if( ( value == null ) || ( value instanceof IGiKbGelInstructionObj ) ) {
			super.setJavaFXFocus( value );
		}
		else {
			throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
				S_ProcName,
				"value",
				value,
				"IGiKbGelInstructionObj" );
		}
		adjustListButtons();
	}

	public IGiKbGelInstructionObj getJavaFXFocusAsGelInstruction() {
		return( (IGiKbGelInstructionObj)getJavaFXFocus() );
	}

	public void setJavaFXFocusAsGelInstruction( IGiKbGelInstructionObj value ) {
		setJavaFXFocus( value );
	}

	public class GelInstructionByQualNameComparator
	implements Comparator<IGiKbGelInstructionObj>
	{
		public GelInstructionByQualNameComparator() {
		}

		public int compare( IGiKbGelInstructionObj lhs, IGiKbGelInstructionObj rhs ) {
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

	protected GelInstructionByQualNameComparator compareGelInstructionByQualName = new GelInstructionByQualNameComparator();

	public Collection<IGiKbGelInstructionObj> getJavaFXDataCollection() {
		return( javafxDataCollection );
	}

	public void setJavaFXDataCollection( Collection<IGiKbGelInstructionObj> value ) {
		final String S_ProcName = "setJavaFXDataCollection";
		javafxDataCollection = value;
		observableListOfGelInstruction = FXCollections.observableArrayList();
		if( javafxDataCollection != null ) {
				Iterator<IGiKbGelInstructionObj> iter = javafxDataCollection.iterator();
				while( iter.hasNext() ) {
					observableListOfGelInstruction.add( iter.next() );
				}
				observableListOfGelInstruction.sort( compareGelInstructionByQualName );
		}
		if( dataTable != null ) {
			dataTable.setItems( observableListOfGelInstruction );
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
					buttonAddGelInstruction = new CFButton();
					buttonAddGelInstruction.setMinWidth( 200 );
					buttonAddGelInstruction.setText( "Add GelInstruction" );
					buttonAddGelInstruction.setOnAction( new EventHandler<ActionEvent>() {
						@Override public void handle( ActionEvent e ) {
							final String S_ProcName = "handle";
							try {
								IGiKbSchemaObj schemaObj = (IGiKbSchemaObj)javafxSchema.getSchema();
								IGiKbGelInstructionObj obj = (IGiKbGelInstructionObj)schemaObj.getGelInstructionTableObj().newInstance();
								CFBorderPane frame = javafxSchema.getGelInstructionFactory().newAddForm( cfFormManager, obj, getViewEditClosedCallback(), true );
								IGiKbGelInstructionEditObj edit = (IGiKbGelInstructionEditObj)( obj.beginEdit() );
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
								IGiKbJavaFXGelInstructionPaneCommon jpanelCommon = (IGiKbJavaFXGelInstructionPaneCommon)frame;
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
					if( javafxContainer instanceof IGiKbGelCacheObj ) {
						list.add( buttonAddGelInstruction );
					}
					buttonAddGelIterator = new CFButton();
					buttonAddGelIterator.setMinWidth( 200 );
					buttonAddGelIterator.setText( "Add GelIterator" );
					buttonAddGelIterator.setOnAction( new EventHandler<ActionEvent>() {
						@Override public void handle( ActionEvent e ) {
							final String S_ProcName = "handle";
							try {
								IGiKbSchemaObj schemaObj = (IGiKbSchemaObj)javafxSchema.getSchema();
								IGiKbGelIteratorObj obj = (IGiKbGelIteratorObj)schemaObj.getGelIteratorTableObj().newInstance();
								CFBorderPane frame = javafxSchema.getGelIteratorFactory().newAddForm( cfFormManager, obj, getViewEditClosedCallback(), true );
								IGiKbGelIteratorEditObj edit = (IGiKbGelIteratorEditObj)( obj.beginEdit() );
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
								IGiKbJavaFXGelIteratorPaneCommon jpanelCommon = (IGiKbJavaFXGelIteratorPaneCommon)frame;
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
					if( javafxContainer instanceof IGiKbGelCacheObj ) {
						list.add( buttonAddGelIterator );
					}
					buttonAddGelSpread = new CFButton();
					buttonAddGelSpread.setMinWidth( 200 );
					buttonAddGelSpread.setText( "Add GelSpread" );
					buttonAddGelSpread.setOnAction( new EventHandler<ActionEvent>() {
						@Override public void handle( ActionEvent e ) {
							final String S_ProcName = "handle";
							try {
								IGiKbSchemaObj schemaObj = (IGiKbSchemaObj)javafxSchema.getSchema();
								IGiKbGelSpreadObj obj = (IGiKbGelSpreadObj)schemaObj.getGelSpreadTableObj().newInstance();
								CFBorderPane frame = javafxSchema.getGelSpreadFactory().newAddForm( cfFormManager, obj, getViewEditClosedCallback(), true );
								IGiKbGelSpreadEditObj edit = (IGiKbGelSpreadEditObj)( obj.beginEdit() );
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
								IGiKbJavaFXGelSpreadPaneCommon jpanelCommon = (IGiKbJavaFXGelSpreadPaneCommon)frame;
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
					if( javafxContainer instanceof IGiKbGelCacheObj ) {
						list.add( buttonAddGelSpread );
					}
					buttonAddGelPop = new CFButton();
					buttonAddGelPop.setMinWidth( 200 );
					buttonAddGelPop.setText( "Add GelPop" );
					buttonAddGelPop.setOnAction( new EventHandler<ActionEvent>() {
						@Override public void handle( ActionEvent e ) {
							final String S_ProcName = "handle";
							try {
								IGiKbSchemaObj schemaObj = (IGiKbSchemaObj)javafxSchema.getSchema();
								IGiKbGelPopObj obj = (IGiKbGelPopObj)schemaObj.getGelPopTableObj().newInstance();
								CFBorderPane frame = javafxSchema.getGelPopFactory().newAddForm( cfFormManager, obj, getViewEditClosedCallback(), true );
								IGiKbGelPopEditObj edit = (IGiKbGelPopEditObj)( obj.beginEdit() );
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
								IGiKbJavaFXGelPopPaneCommon jpanelCommon = (IGiKbJavaFXGelPopPaneCommon)frame;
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
					if( javafxContainer instanceof IGiKbGelCacheObj ) {
						list.add( buttonAddGelPop );
					}
					buttonAddGelPrefixLine = new CFButton();
					buttonAddGelPrefixLine.setMinWidth( 200 );
					buttonAddGelPrefixLine.setText( "Add GelPrefixLine" );
					buttonAddGelPrefixLine.setOnAction( new EventHandler<ActionEvent>() {
						@Override public void handle( ActionEvent e ) {
							final String S_ProcName = "handle";
							try {
								IGiKbSchemaObj schemaObj = (IGiKbSchemaObj)javafxSchema.getSchema();
								IGiKbGelPrefixLineObj obj = (IGiKbGelPrefixLineObj)schemaObj.getGelPrefixLineTableObj().newInstance();
								CFBorderPane frame = javafxSchema.getGelPrefixLineFactory().newAddForm( cfFormManager, obj, getViewEditClosedCallback(), true );
								IGiKbGelPrefixLineEditObj edit = (IGiKbGelPrefixLineEditObj)( obj.beginEdit() );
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
								IGiKbJavaFXGelPrefixLinePaneCommon jpanelCommon = (IGiKbJavaFXGelPrefixLinePaneCommon)frame;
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
					if( javafxContainer instanceof IGiKbGelCacheObj ) {
						list.add( buttonAddGelPrefixLine );
					}
					buttonAddGelReference = new CFButton();
					buttonAddGelReference.setMinWidth( 200 );
					buttonAddGelReference.setText( "Add GelReference" );
					buttonAddGelReference.setOnAction( new EventHandler<ActionEvent>() {
						@Override public void handle( ActionEvent e ) {
							final String S_ProcName = "handle";
							try {
								IGiKbSchemaObj schemaObj = (IGiKbSchemaObj)javafxSchema.getSchema();
								IGiKbGelReferenceObj obj = (IGiKbGelReferenceObj)schemaObj.getGelReferenceTableObj().newInstance();
								CFBorderPane frame = javafxSchema.getGelReferenceFactory().newAddForm( cfFormManager, obj, getViewEditClosedCallback(), true );
								IGiKbGelReferenceEditObj edit = (IGiKbGelReferenceEditObj)( obj.beginEdit() );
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
								IGiKbJavaFXGelReferencePaneCommon jpanelCommon = (IGiKbJavaFXGelReferencePaneCommon)frame;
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
					if( javafxContainer instanceof IGiKbGelCacheObj ) {
						list.add( buttonAddGelReference );
					}
					buttonAddGelCall = new CFButton();
					buttonAddGelCall.setMinWidth( 200 );
					buttonAddGelCall.setText( "Add GelCall" );
					buttonAddGelCall.setOnAction( new EventHandler<ActionEvent>() {
						@Override public void handle( ActionEvent e ) {
							final String S_ProcName = "handle";
							try {
								IGiKbSchemaObj schemaObj = (IGiKbSchemaObj)javafxSchema.getSchema();
								IGiKbGelCallObj obj = (IGiKbGelCallObj)schemaObj.getGelCallTableObj().newInstance();
								CFBorderPane frame = javafxSchema.getGelCallFactory().newAddForm( cfFormManager, obj, getViewEditClosedCallback(), true );
								IGiKbGelCallEditObj edit = (IGiKbGelCallEditObj)( obj.beginEdit() );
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
								IGiKbJavaFXGelCallPaneCommon jpanelCommon = (IGiKbJavaFXGelCallPaneCommon)frame;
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
					if( javafxContainer instanceof IGiKbGelCacheObj ) {
						list.add( buttonAddGelCall );
					}
					buttonAddGelSequence = new CFButton();
					buttonAddGelSequence.setMinWidth( 200 );
					buttonAddGelSequence.setText( "Add GelSequence" );
					buttonAddGelSequence.setOnAction( new EventHandler<ActionEvent>() {
						@Override public void handle( ActionEvent e ) {
							final String S_ProcName = "handle";
							try {
								IGiKbSchemaObj schemaObj = (IGiKbSchemaObj)javafxSchema.getSchema();
								IGiKbGelSequenceObj obj = (IGiKbGelSequenceObj)schemaObj.getGelSequenceTableObj().newInstance();
								CFBorderPane frame = javafxSchema.getGelSequenceFactory().newAddForm( cfFormManager, obj, getViewEditClosedCallback(), true );
								IGiKbGelSequenceEditObj edit = (IGiKbGelSequenceEditObj)( obj.beginEdit() );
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
								IGiKbJavaFXGelSequencePaneCommon jpanelCommon = (IGiKbJavaFXGelSequencePaneCommon)frame;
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
					if( javafxContainer instanceof IGiKbGelCacheObj ) {
						list.add( buttonAddGelSequence );
					}
					buttonAddGelExecutable = new CFButton();
					buttonAddGelExecutable.setMinWidth( 200 );
					buttonAddGelExecutable.setText( "Add GelExecutable" );
					buttonAddGelExecutable.setOnAction( new EventHandler<ActionEvent>() {
						@Override public void handle( ActionEvent e ) {
							final String S_ProcName = "handle";
							try {
								IGiKbSchemaObj schemaObj = (IGiKbSchemaObj)javafxSchema.getSchema();
								IGiKbGelExecutableObj obj = (IGiKbGelExecutableObj)schemaObj.getGelExecutableTableObj().newInstance();
								CFBorderPane frame = javafxSchema.getGelExecutableFactory().newAddForm( cfFormManager, obj, getViewEditClosedCallback(), true );
								IGiKbGelExecutableEditObj edit = (IGiKbGelExecutableEditObj)( obj.beginEdit() );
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
								IGiKbJavaFXGelExecutablePaneCommon jpanelCommon = (IGiKbJavaFXGelExecutablePaneCommon)frame;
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
					if( javafxContainer instanceof IGiKbGelCacheObj ) {
						list.add( buttonAddGelExecutable );
					}
					buttonAddGelSwitch = new CFButton();
					buttonAddGelSwitch.setMinWidth( 200 );
					buttonAddGelSwitch.setText( "Add GelSwitch" );
					buttonAddGelSwitch.setOnAction( new EventHandler<ActionEvent>() {
						@Override public void handle( ActionEvent e ) {
							final String S_ProcName = "handle";
							try {
								IGiKbSchemaObj schemaObj = (IGiKbSchemaObj)javafxSchema.getSchema();
								IGiKbGelSwitchObj obj = (IGiKbGelSwitchObj)schemaObj.getGelSwitchTableObj().newInstance();
								CFBorderPane frame = javafxSchema.getGelSwitchFactory().newAddForm( cfFormManager, obj, getViewEditClosedCallback(), true );
								IGiKbGelSwitchEditObj edit = (IGiKbGelSwitchEditObj)( obj.beginEdit() );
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
								IGiKbJavaFXGelSwitchPaneCommon jpanelCommon = (IGiKbJavaFXGelSwitchPaneCommon)frame;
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
					if( javafxContainer instanceof IGiKbGelCacheObj ) {
						list.add( buttonAddGelSwitch );
					}
					buttonAddGelBoilerplate = new CFButton();
					buttonAddGelBoilerplate.setMinWidth( 200 );
					buttonAddGelBoilerplate.setText( "Add GelBoilerplate" );
					buttonAddGelBoilerplate.setOnAction( new EventHandler<ActionEvent>() {
						@Override public void handle( ActionEvent e ) {
							final String S_ProcName = "handle";
							try {
								IGiKbSchemaObj schemaObj = (IGiKbSchemaObj)javafxSchema.getSchema();
								IGiKbGelBoilerplateObj obj = (IGiKbGelBoilerplateObj)schemaObj.getGelBoilerplateTableObj().newInstance();
								CFBorderPane frame = javafxSchema.getGelBoilerplateFactory().newAddForm( cfFormManager, obj, getViewEditClosedCallback(), true );
								IGiKbGelBoilerplateEditObj edit = (IGiKbGelBoilerplateEditObj)( obj.beginEdit() );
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
								IGiKbJavaFXGelBoilerplatePaneCommon jpanelCommon = (IGiKbJavaFXGelBoilerplatePaneCommon)frame;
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
					if( javafxContainer instanceof IGiKbGelCacheObj ) {
						list.add( buttonAddGelBoilerplate );
					}
					buttonAddGelError = new CFButton();
					buttonAddGelError.setMinWidth( 200 );
					buttonAddGelError.setText( "Add GelError" );
					buttonAddGelError.setOnAction( new EventHandler<ActionEvent>() {
						@Override public void handle( ActionEvent e ) {
							final String S_ProcName = "handle";
							try {
								IGiKbSchemaObj schemaObj = (IGiKbSchemaObj)javafxSchema.getSchema();
								IGiKbGelErrorObj obj = (IGiKbGelErrorObj)schemaObj.getGelErrorTableObj().newInstance();
								CFBorderPane frame = javafxSchema.getGelErrorFactory().newAddForm( cfFormManager, obj, getViewEditClosedCallback(), true );
								IGiKbGelErrorEditObj edit = (IGiKbGelErrorEditObj)( obj.beginEdit() );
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
								IGiKbJavaFXGelErrorPaneCommon jpanelCommon = (IGiKbJavaFXGelErrorPaneCommon)frame;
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
					if( javafxContainer instanceof IGiKbGelCacheObj ) {
						list.add( buttonAddGelError );
					}
					buttonAddGelBuiltin = new CFButton();
					buttonAddGelBuiltin.setMinWidth( 200 );
					buttonAddGelBuiltin.setText( "Add GelBuiltin" );
					buttonAddGelBuiltin.setOnAction( new EventHandler<ActionEvent>() {
						@Override public void handle( ActionEvent e ) {
							final String S_ProcName = "handle";
							try {
								IGiKbSchemaObj schemaObj = (IGiKbSchemaObj)javafxSchema.getSchema();
								IGiKbGelBuiltinObj obj = (IGiKbGelBuiltinObj)schemaObj.getGelBuiltinTableObj().newInstance();
								CFBorderPane frame = javafxSchema.getGelBuiltinFactory().newAddForm( cfFormManager, obj, getViewEditClosedCallback(), true );
								IGiKbGelBuiltinEditObj edit = (IGiKbGelBuiltinEditObj)( obj.beginEdit() );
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
								IGiKbJavaFXGelBuiltinPaneCommon jpanelCommon = (IGiKbJavaFXGelBuiltinPaneCommon)frame;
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
					if( javafxContainer instanceof IGiKbGelCacheObj ) {
						list.add( buttonAddGelBuiltin );
					}
					buttonAddGelConstrain = new CFButton();
					buttonAddGelConstrain.setMinWidth( 200 );
					buttonAddGelConstrain.setText( "Add GelConstrain" );
					buttonAddGelConstrain.setOnAction( new EventHandler<ActionEvent>() {
						@Override public void handle( ActionEvent e ) {
							final String S_ProcName = "handle";
							try {
								IGiKbSchemaObj schemaObj = (IGiKbSchemaObj)javafxSchema.getSchema();
								IGiKbGelConstrainObj obj = (IGiKbGelConstrainObj)schemaObj.getGelConstrainTableObj().newInstance();
								CFBorderPane frame = javafxSchema.getGelConstrainFactory().newAddForm( cfFormManager, obj, getViewEditClosedCallback(), true );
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
								IGiKbJavaFXGelConstrainPaneCommon jpanelCommon = (IGiKbJavaFXGelConstrainPaneCommon)frame;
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
					if( javafxContainer instanceof IGiKbGelCacheObj ) {
						list.add( buttonAddGelConstrain );
					}
					buttonAddGelCounter = new CFButton();
					buttonAddGelCounter.setMinWidth( 200 );
					buttonAddGelCounter.setText( "Add GelCounter" );
					buttonAddGelCounter.setOnAction( new EventHandler<ActionEvent>() {
						@Override public void handle( ActionEvent e ) {
							final String S_ProcName = "handle";
							try {
								IGiKbSchemaObj schemaObj = (IGiKbSchemaObj)javafxSchema.getSchema();
								IGiKbGelCounterObj obj = (IGiKbGelCounterObj)schemaObj.getGelCounterTableObj().newInstance();
								CFBorderPane frame = javafxSchema.getGelCounterFactory().newAddForm( cfFormManager, obj, getViewEditClosedCallback(), true );
								IGiKbGelCounterEditObj edit = (IGiKbGelCounterEditObj)( obj.beginEdit() );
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
								IGiKbJavaFXGelCounterPaneCommon jpanelCommon = (IGiKbJavaFXGelCounterPaneCommon)frame;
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
					if( javafxContainer instanceof IGiKbGelCacheObj ) {
						list.add( buttonAddGelCounter );
					}
					buttonAddGelExpansion = new CFButton();
					buttonAddGelExpansion.setMinWidth( 200 );
					buttonAddGelExpansion.setText( "Add GelExpansion" );
					buttonAddGelExpansion.setOnAction( new EventHandler<ActionEvent>() {
						@Override public void handle( ActionEvent e ) {
							final String S_ProcName = "handle";
							try {
								IGiKbSchemaObj schemaObj = (IGiKbSchemaObj)javafxSchema.getSchema();
								IGiKbGelExpansionObj obj = (IGiKbGelExpansionObj)schemaObj.getGelExpansionTableObj().newInstance();
								CFBorderPane frame = javafxSchema.getGelExpansionFactory().newAddForm( cfFormManager, obj, getViewEditClosedCallback(), true );
								IGiKbGelExpansionEditObj edit = (IGiKbGelExpansionEditObj)( obj.beginEdit() );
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
								IGiKbJavaFXGelExpansionPaneCommon jpanelCommon = (IGiKbJavaFXGelExpansionPaneCommon)frame;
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
					if( javafxContainer instanceof IGiKbGelCacheObj ) {
						list.add( buttonAddGelExpansion );
					}
					buttonAddGelModifier = new CFButton();
					buttonAddGelModifier.setMinWidth( 200 );
					buttonAddGelModifier.setText( "Add GelModifier" );
					buttonAddGelModifier.setOnAction( new EventHandler<ActionEvent>() {
						@Override public void handle( ActionEvent e ) {
							final String S_ProcName = "handle";
							try {
								IGiKbSchemaObj schemaObj = (IGiKbSchemaObj)javafxSchema.getSchema();
								IGiKbGelModifierObj obj = (IGiKbGelModifierObj)schemaObj.getGelModifierTableObj().newInstance();
								CFBorderPane frame = javafxSchema.getGelModifierFactory().newAddForm( cfFormManager, obj, getViewEditClosedCallback(), true );
								IGiKbGelModifierEditObj edit = (IGiKbGelModifierEditObj)( obj.beginEdit() );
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
								IGiKbJavaFXGelModifierPaneCommon jpanelCommon = (IGiKbJavaFXGelModifierPaneCommon)frame;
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
					if( javafxContainer instanceof IGiKbGelCacheObj ) {
						list.add( buttonAddGelModifier );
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
						IGiKbGelInstructionObj selectedInstance = getJavaFXFocusAsGelInstruction();
						if( selectedInstance != null ) {
							int classCode = selectedInstance.getClassCode();
							IGiKbSchema.ClassMapEntry entry = IGiKbSchema.getClassMapByRuntimeClassCode(classCode);
							int backingClassCode = entry.getBackingClassCode();
							if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelInstruction.CLASS_CODE ) {
								CFBorderPane frame = javafxSchema.getGelInstructionFactory().newViewEditForm( cfFormManager, selectedInstance, getViewEditClosedCallback(), false );
								((IGiKbJavaFXGelInstructionPaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelIterator.CLASS_CODE ) {
								IGiKbGelIteratorObj obj = (IGiKbGelIteratorObj)selectedInstance;
								CFBorderPane frame = javafxSchema.getGelIteratorFactory().newViewEditForm( cfFormManager, obj, getViewEditClosedCallback(), false );
								((IGiKbJavaFXGelIteratorPaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelSpread.CLASS_CODE ) {
								IGiKbGelSpreadObj obj = (IGiKbGelSpreadObj)selectedInstance;
								CFBorderPane frame = javafxSchema.getGelSpreadFactory().newViewEditForm( cfFormManager, obj, getViewEditClosedCallback(), false );
								((IGiKbJavaFXGelSpreadPaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelPop.CLASS_CODE ) {
								IGiKbGelPopObj obj = (IGiKbGelPopObj)selectedInstance;
								CFBorderPane frame = javafxSchema.getGelPopFactory().newViewEditForm( cfFormManager, obj, getViewEditClosedCallback(), false );
								((IGiKbJavaFXGelPopPaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelPrefixLine.CLASS_CODE ) {
								IGiKbGelPrefixLineObj obj = (IGiKbGelPrefixLineObj)selectedInstance;
								CFBorderPane frame = javafxSchema.getGelPrefixLineFactory().newViewEditForm( cfFormManager, obj, getViewEditClosedCallback(), false );
								((IGiKbJavaFXGelPrefixLinePaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelReference.CLASS_CODE ) {
								IGiKbGelReferenceObj obj = (IGiKbGelReferenceObj)selectedInstance;
								CFBorderPane frame = javafxSchema.getGelReferenceFactory().newViewEditForm( cfFormManager, obj, getViewEditClosedCallback(), false );
								((IGiKbJavaFXGelReferencePaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelCall.CLASS_CODE ) {
								IGiKbGelCallObj obj = (IGiKbGelCallObj)selectedInstance;
								CFBorderPane frame = javafxSchema.getGelCallFactory().newViewEditForm( cfFormManager, obj, getViewEditClosedCallback(), false );
								((IGiKbJavaFXGelCallPaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelSequence.CLASS_CODE ) {
								IGiKbGelSequenceObj obj = (IGiKbGelSequenceObj)selectedInstance;
								CFBorderPane frame = javafxSchema.getGelSequenceFactory().newViewEditForm( cfFormManager, obj, getViewEditClosedCallback(), false );
								((IGiKbJavaFXGelSequencePaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelExecutable.CLASS_CODE ) {
								IGiKbGelExecutableObj obj = (IGiKbGelExecutableObj)selectedInstance;
								CFBorderPane frame = javafxSchema.getGelExecutableFactory().newViewEditForm( cfFormManager, obj, getViewEditClosedCallback(), false );
								((IGiKbJavaFXGelExecutablePaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelSwitch.CLASS_CODE ) {
								IGiKbGelSwitchObj obj = (IGiKbGelSwitchObj)selectedInstance;
								CFBorderPane frame = javafxSchema.getGelSwitchFactory().newViewEditForm( cfFormManager, obj, getViewEditClosedCallback(), false );
								((IGiKbJavaFXGelSwitchPaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelBoilerplate.CLASS_CODE ) {
								IGiKbGelBoilerplateObj obj = (IGiKbGelBoilerplateObj)selectedInstance;
								CFBorderPane frame = javafxSchema.getGelBoilerplateFactory().newViewEditForm( cfFormManager, obj, getViewEditClosedCallback(), false );
								((IGiKbJavaFXGelBoilerplatePaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelError.CLASS_CODE ) {
								IGiKbGelErrorObj obj = (IGiKbGelErrorObj)selectedInstance;
								CFBorderPane frame = javafxSchema.getGelErrorFactory().newViewEditForm( cfFormManager, obj, getViewEditClosedCallback(), false );
								((IGiKbJavaFXGelErrorPaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelBuiltin.CLASS_CODE ) {
								IGiKbGelBuiltinObj obj = (IGiKbGelBuiltinObj)selectedInstance;
								CFBorderPane frame = javafxSchema.getGelBuiltinFactory().newViewEditForm( cfFormManager, obj, getViewEditClosedCallback(), false );
								((IGiKbJavaFXGelBuiltinPaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelConstrain.CLASS_CODE ) {
								IGiKbGelConstrainObj obj = (IGiKbGelConstrainObj)selectedInstance;
								CFBorderPane frame = javafxSchema.getGelConstrainFactory().newViewEditForm( cfFormManager, obj, getViewEditClosedCallback(), false );
								((IGiKbJavaFXGelConstrainPaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelCounter.CLASS_CODE ) {
								IGiKbGelCounterObj obj = (IGiKbGelCounterObj)selectedInstance;
								CFBorderPane frame = javafxSchema.getGelCounterFactory().newViewEditForm( cfFormManager, obj, getViewEditClosedCallback(), false );
								((IGiKbJavaFXGelCounterPaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelExpansion.CLASS_CODE ) {
								IGiKbGelExpansionObj obj = (IGiKbGelExpansionObj)selectedInstance;
								CFBorderPane frame = javafxSchema.getGelExpansionFactory().newViewEditForm( cfFormManager, obj, getViewEditClosedCallback(), false );
								((IGiKbJavaFXGelExpansionPaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelModifier.CLASS_CODE ) {
								IGiKbGelModifierObj obj = (IGiKbGelModifierObj)selectedInstance;
								CFBorderPane frame = javafxSchema.getGelModifierFactory().newViewEditForm( cfFormManager, obj, getViewEditClosedCallback(), false );
								((IGiKbJavaFXGelModifierPaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else {
								throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
									S_ProcName,
									"selectedInstance",
									selectedInstance,
									"IGiKbGelInstructionObj, IGiKbGelIteratorObj, IGiKbGelSpreadObj, IGiKbGelPopObj, IGiKbGelPrefixLineObj, IGiKbGelReferenceObj, IGiKbGelCallObj, IGiKbGelSequenceObj, IGiKbGelExecutableObj, IGiKbGelSwitchObj, IGiKbGelBoilerplateObj, IGiKbGelErrorObj, IGiKbGelBuiltinObj, IGiKbGelConstrainObj, IGiKbGelCounterObj, IGiKbGelExpansionObj, IGiKbGelModifierObj" );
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
						IGiKbGelInstructionObj selectedInstance = getJavaFXFocusAsGelInstruction();
						if( selectedInstance != null ) {
							int classCode = selectedInstance.getClassCode();
							IGiKbSchema.ClassMapEntry entry = IGiKbSchema.getClassMapByRuntimeClassCode(classCode);
							int backingClassCode = entry.getBackingClassCode();
							if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelInstruction.CLASS_CODE ) {
								CFBorderPane frame = javafxSchema.getGelInstructionFactory().newViewEditForm( cfFormManager, selectedInstance, getViewEditClosedCallback(), false );
								((IGiKbJavaFXGelInstructionPaneCommon)frame).setPaneMode( CFPane.PaneMode.Edit );
								cfFormManager.pushForm( frame );
							}
							else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelIterator.CLASS_CODE ) {
								IGiKbGelIteratorObj obj = (IGiKbGelIteratorObj)selectedInstance;
								CFBorderPane frame = javafxSchema.getGelIteratorFactory().newViewEditForm( cfFormManager, obj, getViewEditClosedCallback(), false );
								((IGiKbJavaFXGelIteratorPaneCommon)frame).setPaneMode( CFPane.PaneMode.Edit );
								cfFormManager.pushForm( frame );
							}
							else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelSpread.CLASS_CODE ) {
								IGiKbGelSpreadObj obj = (IGiKbGelSpreadObj)selectedInstance;
								CFBorderPane frame = javafxSchema.getGelSpreadFactory().newViewEditForm( cfFormManager, obj, getViewEditClosedCallback(), false );
								((IGiKbJavaFXGelSpreadPaneCommon)frame).setPaneMode( CFPane.PaneMode.Edit );
								cfFormManager.pushForm( frame );
							}
							else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelPop.CLASS_CODE ) {
								IGiKbGelPopObj obj = (IGiKbGelPopObj)selectedInstance;
								CFBorderPane frame = javafxSchema.getGelPopFactory().newViewEditForm( cfFormManager, obj, getViewEditClosedCallback(), false );
								((IGiKbJavaFXGelPopPaneCommon)frame).setPaneMode( CFPane.PaneMode.Edit );
								cfFormManager.pushForm( frame );
							}
							else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelPrefixLine.CLASS_CODE ) {
								IGiKbGelPrefixLineObj obj = (IGiKbGelPrefixLineObj)selectedInstance;
								CFBorderPane frame = javafxSchema.getGelPrefixLineFactory().newViewEditForm( cfFormManager, obj, getViewEditClosedCallback(), false );
								((IGiKbJavaFXGelPrefixLinePaneCommon)frame).setPaneMode( CFPane.PaneMode.Edit );
								cfFormManager.pushForm( frame );
							}
							else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelReference.CLASS_CODE ) {
								IGiKbGelReferenceObj obj = (IGiKbGelReferenceObj)selectedInstance;
								CFBorderPane frame = javafxSchema.getGelReferenceFactory().newViewEditForm( cfFormManager, obj, getViewEditClosedCallback(), false );
								((IGiKbJavaFXGelReferencePaneCommon)frame).setPaneMode( CFPane.PaneMode.Edit );
								cfFormManager.pushForm( frame );
							}
							else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelCall.CLASS_CODE ) {
								IGiKbGelCallObj obj = (IGiKbGelCallObj)selectedInstance;
								CFBorderPane frame = javafxSchema.getGelCallFactory().newViewEditForm( cfFormManager, obj, getViewEditClosedCallback(), false );
								((IGiKbJavaFXGelCallPaneCommon)frame).setPaneMode( CFPane.PaneMode.Edit );
								cfFormManager.pushForm( frame );
							}
							else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelSequence.CLASS_CODE ) {
								IGiKbGelSequenceObj obj = (IGiKbGelSequenceObj)selectedInstance;
								CFBorderPane frame = javafxSchema.getGelSequenceFactory().newViewEditForm( cfFormManager, obj, getViewEditClosedCallback(), false );
								((IGiKbJavaFXGelSequencePaneCommon)frame).setPaneMode( CFPane.PaneMode.Edit );
								cfFormManager.pushForm( frame );
							}
							else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelExecutable.CLASS_CODE ) {
								IGiKbGelExecutableObj obj = (IGiKbGelExecutableObj)selectedInstance;
								CFBorderPane frame = javafxSchema.getGelExecutableFactory().newViewEditForm( cfFormManager, obj, getViewEditClosedCallback(), false );
								((IGiKbJavaFXGelExecutablePaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelSwitch.CLASS_CODE ) {
								IGiKbGelSwitchObj obj = (IGiKbGelSwitchObj)selectedInstance;
								CFBorderPane frame = javafxSchema.getGelSwitchFactory().newViewEditForm( cfFormManager, obj, getViewEditClosedCallback(), false );
								((IGiKbJavaFXGelSwitchPaneCommon)frame).setPaneMode( CFPane.PaneMode.Edit );
								cfFormManager.pushForm( frame );
							}
							else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelBoilerplate.CLASS_CODE ) {
								IGiKbGelBoilerplateObj obj = (IGiKbGelBoilerplateObj)selectedInstance;
								CFBorderPane frame = javafxSchema.getGelBoilerplateFactory().newViewEditForm( cfFormManager, obj, getViewEditClosedCallback(), false );
								((IGiKbJavaFXGelBoilerplatePaneCommon)frame).setPaneMode( CFPane.PaneMode.Edit );
								cfFormManager.pushForm( frame );
							}
							else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelError.CLASS_CODE ) {
								IGiKbGelErrorObj obj = (IGiKbGelErrorObj)selectedInstance;
								CFBorderPane frame = javafxSchema.getGelErrorFactory().newViewEditForm( cfFormManager, obj, getViewEditClosedCallback(), false );
								((IGiKbJavaFXGelErrorPaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelBuiltin.CLASS_CODE ) {
								IGiKbGelBuiltinObj obj = (IGiKbGelBuiltinObj)selectedInstance;
								CFBorderPane frame = javafxSchema.getGelBuiltinFactory().newViewEditForm( cfFormManager, obj, getViewEditClosedCallback(), false );
								((IGiKbJavaFXGelBuiltinPaneCommon)frame).setPaneMode( CFPane.PaneMode.Edit );
								cfFormManager.pushForm( frame );
							}
							else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelConstrain.CLASS_CODE ) {
								IGiKbGelConstrainObj obj = (IGiKbGelConstrainObj)selectedInstance;
								CFBorderPane frame = javafxSchema.getGelConstrainFactory().newViewEditForm( cfFormManager, obj, getViewEditClosedCallback(), false );
								((IGiKbJavaFXGelConstrainPaneCommon)frame).setPaneMode( CFPane.PaneMode.Edit );
								cfFormManager.pushForm( frame );
							}
							else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelCounter.CLASS_CODE ) {
								IGiKbGelCounterObj obj = (IGiKbGelCounterObj)selectedInstance;
								CFBorderPane frame = javafxSchema.getGelCounterFactory().newViewEditForm( cfFormManager, obj, getViewEditClosedCallback(), false );
								((IGiKbJavaFXGelCounterPaneCommon)frame).setPaneMode( CFPane.PaneMode.Edit );
								cfFormManager.pushForm( frame );
							}
							else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelExpansion.CLASS_CODE ) {
								IGiKbGelExpansionObj obj = (IGiKbGelExpansionObj)selectedInstance;
								CFBorderPane frame = javafxSchema.getGelExpansionFactory().newViewEditForm( cfFormManager, obj, getViewEditClosedCallback(), false );
								((IGiKbJavaFXGelExpansionPaneCommon)frame).setPaneMode( CFPane.PaneMode.Edit );
								cfFormManager.pushForm( frame );
							}
							else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelModifier.CLASS_CODE ) {
								IGiKbGelModifierObj obj = (IGiKbGelModifierObj)selectedInstance;
								CFBorderPane frame = javafxSchema.getGelModifierFactory().newViewEditForm( cfFormManager, obj, getViewEditClosedCallback(), false );
								((IGiKbJavaFXGelModifierPaneCommon)frame).setPaneMode( CFPane.PaneMode.Edit );
								cfFormManager.pushForm( frame );
							}
							else {
								throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
									S_ProcName,
									"selectedInstance",
									selectedInstance,
									"IGiKbGelInstructionObj, IGiKbGelIteratorObj, IGiKbGelSpreadObj, IGiKbGelPopObj, IGiKbGelPrefixLineObj, IGiKbGelReferenceObj, IGiKbGelCallObj, IGiKbGelSequenceObj, IGiKbGelExecutableObj, IGiKbGelSwitchObj, IGiKbGelBoilerplateObj, IGiKbGelErrorObj, IGiKbGelBuiltinObj, IGiKbGelConstrainObj, IGiKbGelCounterObj, IGiKbGelExpansionObj, IGiKbGelModifierObj" );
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
						IGiKbGelInstructionObj selectedInstance = getJavaFXFocusAsGelInstruction();
						if( selectedInstance != null ) {
							int classCode = selectedInstance.getClassCode();
							IGiKbSchema.ClassMapEntry entry = IGiKbSchema.getClassMapByRuntimeClassCode(classCode);
							int backingClassCode = entry.getBackingClassCode();
							if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelInstruction.CLASS_CODE ) {
								CFBorderPane frame = javafxSchema.getGelInstructionFactory().newAskDeleteForm( cfFormManager, selectedInstance, getDeleteCallback() );
								((IGiKbJavaFXGelInstructionPaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelIterator.CLASS_CODE ) {
								IGiKbGelIteratorObj obj = (IGiKbGelIteratorObj)selectedInstance;
								CFBorderPane frame = javafxSchema.getGelIteratorFactory().newAskDeleteForm( cfFormManager, obj, getDeleteCallback() );
								((IGiKbJavaFXGelIteratorPaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelSpread.CLASS_CODE ) {
								IGiKbGelSpreadObj obj = (IGiKbGelSpreadObj)selectedInstance;
								CFBorderPane frame = javafxSchema.getGelSpreadFactory().newAskDeleteForm( cfFormManager, obj, getDeleteCallback() );
								((IGiKbJavaFXGelSpreadPaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelPop.CLASS_CODE ) {
								IGiKbGelPopObj obj = (IGiKbGelPopObj)selectedInstance;
								CFBorderPane frame = javafxSchema.getGelPopFactory().newAskDeleteForm( cfFormManager, obj, getDeleteCallback() );
								((IGiKbJavaFXGelPopPaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelPrefixLine.CLASS_CODE ) {
								IGiKbGelPrefixLineObj obj = (IGiKbGelPrefixLineObj)selectedInstance;
								CFBorderPane frame = javafxSchema.getGelPrefixLineFactory().newAskDeleteForm( cfFormManager, obj, getDeleteCallback() );
								((IGiKbJavaFXGelPrefixLinePaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelReference.CLASS_CODE ) {
								IGiKbGelReferenceObj obj = (IGiKbGelReferenceObj)selectedInstance;
								CFBorderPane frame = javafxSchema.getGelReferenceFactory().newAskDeleteForm( cfFormManager, obj, getDeleteCallback() );
								((IGiKbJavaFXGelReferencePaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelCall.CLASS_CODE ) {
								IGiKbGelCallObj obj = (IGiKbGelCallObj)selectedInstance;
								CFBorderPane frame = javafxSchema.getGelCallFactory().newAskDeleteForm( cfFormManager, obj, getDeleteCallback() );
								((IGiKbJavaFXGelCallPaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelSequence.CLASS_CODE ) {
								IGiKbGelSequenceObj obj = (IGiKbGelSequenceObj)selectedInstance;
								CFBorderPane frame = javafxSchema.getGelSequenceFactory().newAskDeleteForm( cfFormManager, obj, getDeleteCallback() );
								((IGiKbJavaFXGelSequencePaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelExecutable.CLASS_CODE ) {
								IGiKbGelExecutableObj obj = (IGiKbGelExecutableObj)selectedInstance;
								CFBorderPane frame = javafxSchema.getGelExecutableFactory().newAskDeleteForm( cfFormManager, obj, getDeleteCallback() );
								((IGiKbJavaFXGelExecutablePaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelSwitch.CLASS_CODE ) {
								IGiKbGelSwitchObj obj = (IGiKbGelSwitchObj)selectedInstance;
								CFBorderPane frame = javafxSchema.getGelSwitchFactory().newAskDeleteForm( cfFormManager, obj, getDeleteCallback() );
								((IGiKbJavaFXGelSwitchPaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelBoilerplate.CLASS_CODE ) {
								IGiKbGelBoilerplateObj obj = (IGiKbGelBoilerplateObj)selectedInstance;
								CFBorderPane frame = javafxSchema.getGelBoilerplateFactory().newAskDeleteForm( cfFormManager, obj, getDeleteCallback() );
								((IGiKbJavaFXGelBoilerplatePaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelError.CLASS_CODE ) {
								IGiKbGelErrorObj obj = (IGiKbGelErrorObj)selectedInstance;
								CFBorderPane frame = javafxSchema.getGelErrorFactory().newAskDeleteForm( cfFormManager, obj, getDeleteCallback() );
								((IGiKbJavaFXGelErrorPaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelBuiltin.CLASS_CODE ) {
								IGiKbGelBuiltinObj obj = (IGiKbGelBuiltinObj)selectedInstance;
								CFBorderPane frame = javafxSchema.getGelBuiltinFactory().newAskDeleteForm( cfFormManager, obj, getDeleteCallback() );
								((IGiKbJavaFXGelBuiltinPaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelConstrain.CLASS_CODE ) {
								IGiKbGelConstrainObj obj = (IGiKbGelConstrainObj)selectedInstance;
								CFBorderPane frame = javafxSchema.getGelConstrainFactory().newAskDeleteForm( cfFormManager, obj, getDeleteCallback() );
								((IGiKbJavaFXGelConstrainPaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelCounter.CLASS_CODE ) {
								IGiKbGelCounterObj obj = (IGiKbGelCounterObj)selectedInstance;
								CFBorderPane frame = javafxSchema.getGelCounterFactory().newAskDeleteForm( cfFormManager, obj, getDeleteCallback() );
								((IGiKbJavaFXGelCounterPaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelExpansion.CLASS_CODE ) {
								IGiKbGelExpansionObj obj = (IGiKbGelExpansionObj)selectedInstance;
								CFBorderPane frame = javafxSchema.getGelExpansionFactory().newAskDeleteForm( cfFormManager, obj, getDeleteCallback() );
								((IGiKbJavaFXGelExpansionPaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelModifier.CLASS_CODE ) {
								IGiKbGelModifierObj obj = (IGiKbGelModifierObj)selectedInstance;
								CFBorderPane frame = javafxSchema.getGelModifierFactory().newAskDeleteForm( cfFormManager, obj, getDeleteCallback() );
								((IGiKbJavaFXGelModifierPaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else {
								throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
									S_ProcName,
									"selectedInstance",
									selectedInstance,
									"IGiKbGelInstructionObj, IGiKbGelIteratorObj, IGiKbGelSpreadObj, IGiKbGelPopObj, IGiKbGelPrefixLineObj, IGiKbGelReferenceObj, IGiKbGelCallObj, IGiKbGelSequenceObj, IGiKbGelExecutableObj, IGiKbGelSwitchObj, IGiKbGelBoilerplateObj, IGiKbGelErrorObj, IGiKbGelBuiltinObj, IGiKbGelConstrainObj, IGiKbGelCounterObj, IGiKbGelExpansionObj, IGiKbGelModifierObj" );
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
		IGiKbGelInstructionObj selectedObj = getJavaFXFocusAsGelInstruction();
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
		if( buttonAddGelInstruction != null ) {
			buttonAddGelInstruction.setDisable( ! allowAdds );
		}

		if( buttonAdd != null ) {
			buttonAdd.setDisable( ! allowAdds );
		}
	}
}
