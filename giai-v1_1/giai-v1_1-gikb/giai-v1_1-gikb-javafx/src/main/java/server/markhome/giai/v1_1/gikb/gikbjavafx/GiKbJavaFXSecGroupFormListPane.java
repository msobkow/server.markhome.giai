// Description: Java 25 JavaFX List of Obj Pane implementation for SecGroupForm.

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
 *	GiKbJavaFXSecGroupFormListPane JavaFX List of Obj Pane implementation
 *	for SecGroupForm.
 */
public class GiKbJavaFXSecGroupFormListPane
extends CFBorderPane
implements IGiKbJavaFXSecGroupFormPaneList
{
	public static String S_FormName = "List Security Group Form";
	protected IGiKbJavaFXSchema javafxSchema = null;
	protected Collection<IGiKbSecGroupFormObj> javafxDataCollection = null;
	protected ObservableList<IGiKbSecGroupFormObj> observableListOfSecGroupForm = null;
	protected ScrollPane scrollMenu = null;
	protected CFHBox hboxMenu = null;
	protected CFButton buttonAddSecGroupForm = null;
	protected CFButton buttonViewSelected = null;
	protected CFButton buttonEditSelected = null;
	protected CFButton buttonDeleteSelected = null;
	protected TableView<IGiKbSecGroupFormObj> dataTable = null;
	protected TableColumn<IGiKbSecGroupFormObj, Long> tableColumnSecGroupFormId = null;
	protected TableColumn<IGiKbSecGroupFormObj, IGiKbSecAppObj> tableColumnParentApp = null;
	protected TableColumn<IGiKbSecGroupFormObj, IGiKbSecFormObj> tableColumnParentForm = null;

	public final String S_ColumnNames[] = { "Name" };
	protected ICFFormManager cfFormManager = null;
	protected boolean javafxIsInitializing = true;
	protected boolean javafxSortByChain = false;
	protected IGiKbSecGroupObj javafxContainer = null;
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


	public GiKbJavaFXSecGroupFormListPane( ICFFormManager formManager,
		IGiKbJavaFXSchema argSchema,
		IGiKbSecGroupObj argContainer,
		IGiKbSecGroupFormObj argFocus,
		Collection<IGiKbSecGroupFormObj> argDataCollection,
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
		dataTable = new TableView<IGiKbSecGroupFormObj>();
		tableColumnSecGroupFormId = new TableColumn<IGiKbSecGroupFormObj,Long>( "Security Group Form Id" );
		tableColumnSecGroupFormId.setCellValueFactory( new Callback<CellDataFeatures<IGiKbSecGroupFormObj,Long>,ObservableValue<Long> >() {
			public ObservableValue<Long> call( CellDataFeatures<IGiKbSecGroupFormObj, Long> p ) {
				IGiKbSecGroupFormObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					long value = obj.getRequiredSecGroupFormId();
					Long wrapped = Long.valueOf( value );
					ReadOnlyObjectWrapper<Long> observable = new ReadOnlyObjectWrapper<Long>();
					observable.setValue( wrapped );
					return( observable );
				}
			}
		});
		tableColumnSecGroupFormId.setCellFactory( new Callback<TableColumn<IGiKbSecGroupFormObj,Long>,TableCell<IGiKbSecGroupFormObj,Long>>() {
			@Override public TableCell<IGiKbSecGroupFormObj,Long> call(
				TableColumn<IGiKbSecGroupFormObj,Long> arg)
			{
				return new CFInt64TableCell<IGiKbSecGroupFormObj>();
			}
		});
		dataTable.getColumns().add( tableColumnSecGroupFormId );
		tableColumnParentApp = new TableColumn<IGiKbSecGroupFormObj, IGiKbSecAppObj>( "App" );
		tableColumnParentApp.setCellValueFactory( new Callback<CellDataFeatures<IGiKbSecGroupFormObj,IGiKbSecAppObj>,ObservableValue<IGiKbSecAppObj> >() {
			public ObservableValue<IGiKbSecAppObj> call( CellDataFeatures<IGiKbSecGroupFormObj, IGiKbSecAppObj> p ) {
				IGiKbSecGroupFormObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					IGiKbSecAppObj ref = obj.getRequiredParentApp();
					ReadOnlyObjectWrapper<IGiKbSecAppObj> observable = new ReadOnlyObjectWrapper<IGiKbSecAppObj>();
					observable.setValue( ref );
					return( observable );
				}
			}
		});
		tableColumnParentApp.setCellFactory( new Callback<TableColumn<IGiKbSecGroupFormObj,IGiKbSecAppObj>,TableCell<IGiKbSecGroupFormObj,IGiKbSecAppObj>>() {
			@Override public TableCell<IGiKbSecGroupFormObj,IGiKbSecAppObj> call(
				TableColumn<IGiKbSecGroupFormObj,IGiKbSecAppObj> arg)
			{
				return new CFReferenceTableCell<IGiKbSecGroupFormObj,IGiKbSecAppObj>();
			}
		});
		dataTable.getColumns().add( tableColumnParentApp );
		tableColumnParentForm = new TableColumn<IGiKbSecGroupFormObj, IGiKbSecFormObj>( "Form" );
		tableColumnParentForm.setCellValueFactory( new Callback<CellDataFeatures<IGiKbSecGroupFormObj,IGiKbSecFormObj>,ObservableValue<IGiKbSecFormObj> >() {
			public ObservableValue<IGiKbSecFormObj> call( CellDataFeatures<IGiKbSecGroupFormObj, IGiKbSecFormObj> p ) {
				IGiKbSecGroupFormObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					IGiKbSecFormObj ref = obj.getRequiredParentForm();
					ReadOnlyObjectWrapper<IGiKbSecFormObj> observable = new ReadOnlyObjectWrapper<IGiKbSecFormObj>();
					observable.setValue( ref );
					return( observable );
				}
			}
		});
		tableColumnParentForm.setCellFactory( new Callback<TableColumn<IGiKbSecGroupFormObj,IGiKbSecFormObj>,TableCell<IGiKbSecGroupFormObj,IGiKbSecFormObj>>() {
			@Override public TableCell<IGiKbSecGroupFormObj,IGiKbSecFormObj> call(
				TableColumn<IGiKbSecGroupFormObj,IGiKbSecFormObj> arg)
			{
				return new CFReferenceTableCell<IGiKbSecGroupFormObj,IGiKbSecFormObj>();
			}
		});
		dataTable.getColumns().add( tableColumnParentForm );
		dataTable.getSelectionModel().selectedItemProperty().addListener(
			new ChangeListener<IGiKbSecGroupFormObj>() {
				@Override public void changed( ObservableValue<? extends IGiKbSecGroupFormObj> observable,
					IGiKbSecGroupFormObj oldValue,
					IGiKbSecGroupFormObj newValue )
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
		if( observableListOfSecGroupForm != null ) {
			dataTable.setItems( observableListOfSecGroupForm );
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
		if( ( value == null ) || ( value instanceof IGiKbSecGroupFormObj ) ) {
			super.setJavaFXFocus( value );
		}
		else {
			throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
				S_ProcName,
				"value",
				value,
				"IGiKbSecGroupFormObj" );
		}
		adjustListButtons();
	}

	public IGiKbSecGroupFormObj getJavaFXFocusAsSecGroupForm() {
		return( (IGiKbSecGroupFormObj)getJavaFXFocus() );
	}

	public void setJavaFXFocusAsSecGroupForm( IGiKbSecGroupFormObj value ) {
		setJavaFXFocus( value );
	}

	public class SecGroupFormByQualNameComparator
	implements Comparator<IGiKbSecGroupFormObj>
	{
		public SecGroupFormByQualNameComparator() {
		}

		public int compare( IGiKbSecGroupFormObj lhs, IGiKbSecGroupFormObj rhs ) {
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

	protected SecGroupFormByQualNameComparator compareSecGroupFormByQualName = new SecGroupFormByQualNameComparator();

	public Collection<IGiKbSecGroupFormObj> getJavaFXDataCollection() {
		return( javafxDataCollection );
	}

	public void setJavaFXDataCollection( Collection<IGiKbSecGroupFormObj> value ) {
		final String S_ProcName = "setJavaFXDataCollection";
		javafxDataCollection = value;
		observableListOfSecGroupForm = FXCollections.observableArrayList();
		if( javafxDataCollection != null ) {
				Iterator<IGiKbSecGroupFormObj> iter = javafxDataCollection.iterator();
				while( iter.hasNext() ) {
					observableListOfSecGroupForm.add( iter.next() );
				}
				observableListOfSecGroupForm.sort( compareSecGroupFormByQualName );
		}
		if( dataTable != null ) {
			dataTable.setItems( observableListOfSecGroupForm );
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
			buttonAddSecGroupForm = new CFButton();
			buttonAddSecGroupForm.setMinWidth( 200 );
			buttonAddSecGroupForm.setText( "Add Security Group Form" );
			buttonAddSecGroupForm.setOnAction( new EventHandler<ActionEvent>() {
				@Override public void handle( ActionEvent e ) {
					final String S_ProcName = "handle";
					try {
						IGiKbSchemaObj schemaObj = (IGiKbSchemaObj)javafxSchema.getSchema();
						IGiKbSecGroupFormObj obj = (IGiKbSecGroupFormObj)schemaObj.getSecGroupFormTableObj().newInstance();
						IGiKbSecGroupFormEditObj edit = (IGiKbSecGroupFormEditObj)( obj.beginEdit() );
						if( edit == null ) {
							throw IYCFNullArgumentException.getService().getInstance( getClass(),
								S_ProcName,
								0,
								"edit" );
						}
								IGiKbClusterObj secCluster = schemaObj.getSecCluster();
								edit.setRequiredOwnerCluster( secCluster );
								IGiKbSecGroupObj container = (IGiKbSecGroupObj)( getJavaFXContainer() );
								if( container == null ) {
									throw IYCFNullArgumentException.getService().getInstance( getClass(),
										S_ProcName,
										0,
										"JavaFXContainer" );
								}
								edit.setRequiredContainerGroup( container );
						CFBorderPane frame = javafxSchema.getSecGroupFormFactory().newAddForm( cfFormManager, obj, getViewEditClosedCallback(), true );
						IGiKbJavaFXSecGroupFormPaneCommon jpanelCommon = (IGiKbJavaFXSecGroupFormPaneCommon)frame;
						jpanelCommon.setJavaFXFocus( obj );
						jpanelCommon.setPaneMode( CFPane.PaneMode.Add );
						cfFormManager.pushForm( frame );
					}
					catch( Throwable t ) {
						CFConsole.formException( S_FormName, ((CFButton)e.getSource()).getText(), t );
					}
				}
			});
			hboxMenu.getChildren().add( buttonAddSecGroupForm );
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
						IGiKbSecGroupFormObj selectedInstance = getJavaFXFocusAsSecGroupForm();
						if( selectedInstance != null ) {
							int classCode = selectedInstance.getClassCode();
							IGiKbSchema.ClassMapEntry entry = IGiKbSchema.getClassMapByRuntimeClassCode(classCode);
							int backingClassCode = entry.getBackingClassCode();
							if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbSecGroupForm.CLASS_CODE ) {
								CFBorderPane frame = javafxSchema.getSecGroupFormFactory().newViewEditForm( cfFormManager, selectedInstance, getViewEditClosedCallback(), false );
								((IGiKbJavaFXSecGroupFormPaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else {
								throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
									S_ProcName,
									"selectedInstance",
									selectedInstance,
									"IGiKbSecGroupFormObj" );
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
						IGiKbSecGroupFormObj selectedInstance = getJavaFXFocusAsSecGroupForm();
						if( selectedInstance != null ) {
							int classCode = selectedInstance.getClassCode();
							IGiKbSchema.ClassMapEntry entry = IGiKbSchema.getClassMapByRuntimeClassCode(classCode);
							int backingClassCode = entry.getBackingClassCode();
							if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbSecGroupForm.CLASS_CODE ) {
								CFBorderPane frame = javafxSchema.getSecGroupFormFactory().newViewEditForm( cfFormManager, selectedInstance, getViewEditClosedCallback(), false );
								((IGiKbJavaFXSecGroupFormPaneCommon)frame).setPaneMode( CFPane.PaneMode.Edit );
								cfFormManager.pushForm( frame );
							}
							else {
								throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
									S_ProcName,
									"selectedInstance",
									selectedInstance,
									"IGiKbSecGroupFormObj" );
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
						IGiKbSecGroupFormObj selectedInstance = getJavaFXFocusAsSecGroupForm();
						if( selectedInstance != null ) {
							int classCode = selectedInstance.getClassCode();
							IGiKbSchema.ClassMapEntry entry = IGiKbSchema.getClassMapByRuntimeClassCode(classCode);
							int backingClassCode = entry.getBackingClassCode();
							if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbSecGroupForm.CLASS_CODE ) {
								CFBorderPane frame = javafxSchema.getSecGroupFormFactory().newAskDeleteForm( cfFormManager, selectedInstance, getDeleteCallback() );
								((IGiKbJavaFXSecGroupFormPaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else {
								throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
									S_ProcName,
									"selectedInstance",
									selectedInstance,
									"IGiKbSecGroupFormObj" );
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

	public IGiKbSecGroupObj getJavaFXContainer() {
		return( javafxContainer );
	}

	public void setJavaFXContainer( IGiKbSecGroupObj value ) {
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
		IGiKbSecGroupFormObj selectedObj = getJavaFXFocusAsSecGroupForm();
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
		if( buttonAddSecGroupForm != null ) {
			buttonAddSecGroupForm.setDisable( ! allowAdds );
		}

	}
}
