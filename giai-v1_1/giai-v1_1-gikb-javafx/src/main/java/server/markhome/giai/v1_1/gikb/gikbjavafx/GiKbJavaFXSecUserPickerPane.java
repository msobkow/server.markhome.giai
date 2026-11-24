// Description: Java 25 JavaFX Picker of Obj Pane implementation for SecUser.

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
 *	GiKbJavaFXSecUserPickerPane JavaFX Pick Obj Pane implementation
 *	for SecUser.
 */
public class GiKbJavaFXSecUserPickerPane
extends CFBorderPane
implements IGiKbJavaFXSecUserPaneList
{
	public static String S_FormName = "Choose Security User";
	protected IGiKbJavaFXSchema javafxSchema = null;
	protected Collection<IGiKbSecUserObj> javafxDataCollection = null;
	protected ObservableList<IGiKbSecUserObj> observableListOfSecUser = null;
	protected TableColumn<IGiKbSecUserObj, UUID> tableColumnSecUserId = null;
	protected TableColumn<IGiKbSecUserObj, String> tableColumnLoginId = null;
	protected TableColumn<IGiKbSecUserObj, String> tableColumnEMailAddress = null;
	protected TableColumn<IGiKbSecUserObj, UUID> tableColumnEMailConfirmUuid = null;
	protected TableColumn<IGiKbSecUserObj, String> tableColumnPasswordHash = null;
	protected TableColumn<IGiKbSecUserObj, UUID> tableColumnPasswordResetUuid = null;
	protected TableColumn<IGiKbSecUserObj, IGiKbSecDeviceObj> tableColumnLookupDefDev = null;
	protected TableView<IGiKbSecUserObj> dataTable = null;
	protected CFHBox hboxMenu = null;
	public final String S_ColumnNames[] = { "Name" };
	protected ICFFormManager cfFormManager = null;
	protected IGiKbJavaFXSecUserChosen invokeWhenChosen = null;
	protected ICFLibAnyObj javafxContainer = null;
	protected CFButton buttonCancel = null;
	protected CFButton buttonChooseNone = null;
	protected CFButton buttonChooseSelected = null;
	protected ScrollPane scrollMenu = null;
	public GiKbJavaFXSecUserPickerPane( ICFFormManager formManager,
		IGiKbJavaFXSchema argSchema,
		IGiKbSecUserObj argFocus,
		ICFLibAnyObj argContainer,
		Collection<IGiKbSecUserObj> argDataCollection,
		IGiKbJavaFXSecUserChosen whenChosen )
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
		dataTable = new TableView<IGiKbSecUserObj>();
		tableColumnSecUserId = new TableColumn<IGiKbSecUserObj,UUID>( "Security User Id" );
		tableColumnSecUserId.setCellValueFactory( new Callback<CellDataFeatures<IGiKbSecUserObj,UUID>,ObservableValue<UUID> >() {
			public ObservableValue<UUID> call( CellDataFeatures<IGiKbSecUserObj, UUID> p ) {
				IGiKbSecUserObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					UUID value = obj.getRequiredSecUserId();
					ReadOnlyObjectWrapper<UUID> observable = new ReadOnlyObjectWrapper<UUID>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnSecUserId.setCellFactory( new Callback<TableColumn<IGiKbSecUserObj,UUID>,TableCell<IGiKbSecUserObj,UUID>>() {
			@Override public TableCell<IGiKbSecUserObj,UUID> call(
				TableColumn<IGiKbSecUserObj,UUID> arg)
			{
				return new CFUuidTableCell<IGiKbSecUserObj>();
			}
		});
		dataTable.getColumns().add( tableColumnSecUserId );
		tableColumnLoginId = new TableColumn<IGiKbSecUserObj,String>( "Login Id" );
		tableColumnLoginId.setCellValueFactory( new Callback<CellDataFeatures<IGiKbSecUserObj,String>,ObservableValue<String> >() {
			public ObservableValue<String> call( CellDataFeatures<IGiKbSecUserObj, String> p ) {
				IGiKbSecUserObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					String value = obj.getRequiredLoginId();
					ReadOnlyObjectWrapper<String> observable = new ReadOnlyObjectWrapper<String>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnLoginId.setCellFactory( new Callback<TableColumn<IGiKbSecUserObj,String>,TableCell<IGiKbSecUserObj,String>>() {
			@Override public TableCell<IGiKbSecUserObj,String> call(
				TableColumn<IGiKbSecUserObj,String> arg)
			{
				return new CFStringTableCell<IGiKbSecUserObj>();
			}
		});
		dataTable.getColumns().add( tableColumnLoginId );
		tableColumnEMailAddress = new TableColumn<IGiKbSecUserObj,String>( "EMail Address" );
		tableColumnEMailAddress.setCellValueFactory( new Callback<CellDataFeatures<IGiKbSecUserObj,String>,ObservableValue<String> >() {
			public ObservableValue<String> call( CellDataFeatures<IGiKbSecUserObj, String> p ) {
				IGiKbSecUserObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					String value = obj.getRequiredEMailAddress();
					ReadOnlyObjectWrapper<String> observable = new ReadOnlyObjectWrapper<String>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnEMailAddress.setCellFactory( new Callback<TableColumn<IGiKbSecUserObj,String>,TableCell<IGiKbSecUserObj,String>>() {
			@Override public TableCell<IGiKbSecUserObj,String> call(
				TableColumn<IGiKbSecUserObj,String> arg)
			{
				return new CFStringTableCell<IGiKbSecUserObj>();
			}
		});
		dataTable.getColumns().add( tableColumnEMailAddress );
		tableColumnEMailConfirmUuid = new TableColumn<IGiKbSecUserObj,UUID>( "EMail Confirm UUID" );
		tableColumnEMailConfirmUuid.setCellValueFactory( new Callback<CellDataFeatures<IGiKbSecUserObj,UUID>,ObservableValue<UUID> >() {
			public ObservableValue<UUID> call( CellDataFeatures<IGiKbSecUserObj, UUID> p ) {
				IGiKbSecUserObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					UUID value = obj.getOptionalEMailConfirmUuid();
					ReadOnlyObjectWrapper<UUID> observable = new ReadOnlyObjectWrapper<UUID>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnEMailConfirmUuid.setCellFactory( new Callback<TableColumn<IGiKbSecUserObj,UUID>,TableCell<IGiKbSecUserObj,UUID>>() {
			@Override public TableCell<IGiKbSecUserObj,UUID> call(
				TableColumn<IGiKbSecUserObj,UUID> arg)
			{
				return new CFUuidTableCell<IGiKbSecUserObj>();
			}
		});
		dataTable.getColumns().add( tableColumnEMailConfirmUuid );
		tableColumnPasswordHash = new TableColumn<IGiKbSecUserObj,String>( "Password Hash" );
		tableColumnPasswordHash.setCellValueFactory( new Callback<CellDataFeatures<IGiKbSecUserObj,String>,ObservableValue<String> >() {
			public ObservableValue<String> call( CellDataFeatures<IGiKbSecUserObj, String> p ) {
				IGiKbSecUserObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					String value = obj.getRequiredPasswordHash();
					ReadOnlyObjectWrapper<String> observable = new ReadOnlyObjectWrapper<String>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnPasswordHash.setCellFactory( new Callback<TableColumn<IGiKbSecUserObj,String>,TableCell<IGiKbSecUserObj,String>>() {
			@Override public TableCell<IGiKbSecUserObj,String> call(
				TableColumn<IGiKbSecUserObj,String> arg)
			{
				return new CFStringTableCell<IGiKbSecUserObj>();
			}
		});
		dataTable.getColumns().add( tableColumnPasswordHash );
		tableColumnPasswordResetUuid = new TableColumn<IGiKbSecUserObj,UUID>( "Password Reset UUID" );
		tableColumnPasswordResetUuid.setCellValueFactory( new Callback<CellDataFeatures<IGiKbSecUserObj,UUID>,ObservableValue<UUID> >() {
			public ObservableValue<UUID> call( CellDataFeatures<IGiKbSecUserObj, UUID> p ) {
				IGiKbSecUserObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					UUID value = obj.getOptionalPasswordResetUuid();
					ReadOnlyObjectWrapper<UUID> observable = new ReadOnlyObjectWrapper<UUID>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnPasswordResetUuid.setCellFactory( new Callback<TableColumn<IGiKbSecUserObj,UUID>,TableCell<IGiKbSecUserObj,UUID>>() {
			@Override public TableCell<IGiKbSecUserObj,UUID> call(
				TableColumn<IGiKbSecUserObj,UUID> arg)
			{
				return new CFUuidTableCell<IGiKbSecUserObj>();
			}
		});
		dataTable.getColumns().add( tableColumnPasswordResetUuid );
		tableColumnLookupDefDev = new TableColumn<IGiKbSecUserObj, IGiKbSecDeviceObj>( "Default Security Device" );
		tableColumnLookupDefDev.setCellValueFactory( new Callback<CellDataFeatures<IGiKbSecUserObj,IGiKbSecDeviceObj>,ObservableValue<IGiKbSecDeviceObj> >() {
			public ObservableValue<IGiKbSecDeviceObj> call( CellDataFeatures<IGiKbSecUserObj, IGiKbSecDeviceObj> p ) {
				IGiKbSecUserObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					IGiKbSecDeviceObj ref = obj.getOptionalLookupDefDev();
					ReadOnlyObjectWrapper<IGiKbSecDeviceObj> observable = new ReadOnlyObjectWrapper<IGiKbSecDeviceObj>();
					observable.setValue( ref );
					return( observable );
				}
			}
		});
		tableColumnLookupDefDev.setCellFactory( new Callback<TableColumn<IGiKbSecUserObj,IGiKbSecDeviceObj>,TableCell<IGiKbSecUserObj,IGiKbSecDeviceObj>>() {
			@Override public TableCell<IGiKbSecUserObj,IGiKbSecDeviceObj> call(
				TableColumn<IGiKbSecUserObj,IGiKbSecDeviceObj> arg)
			{
				return new CFReferenceTableCell<IGiKbSecUserObj,IGiKbSecDeviceObj>();
			}
		});
		dataTable.getColumns().add( tableColumnLookupDefDev );
		dataTable.getSelectionModel().selectedItemProperty().addListener(
			new ChangeListener<IGiKbSecUserObj>() {
				@Override public void changed( ObservableValue<? extends IGiKbSecUserObj> observable,
					IGiKbSecUserObj oldValue,
					IGiKbSecUserObj newValue )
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
					invokeWhenChosen.choseSecUser( null );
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
					IGiKbSecUserObj selectedInstance = getJavaFXFocusAsSecUser();
					invokeWhenChosen.choseSecUser( selectedInstance );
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
		if( ( value == null ) || ( value instanceof IGiKbSecUserObj ) ) {
			super.setJavaFXFocus( value );
		}
		else {
			throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
				S_ProcName,
				"value",
				value,
				"IGiKbSecUserObj" );
		}
		if( dataTable == null ) {
			return;
		}
	}

	public IGiKbSecUserObj getJavaFXFocusAsSecUser() {
		return( (IGiKbSecUserObj)getJavaFXFocus() );
	}

	public void setJavaFXFocusAsSecUser( IGiKbSecUserObj value ) {
		setJavaFXFocus( value );
	}

	public class SecUserByQualNameComparator
	implements Comparator<IGiKbSecUserObj>
	{
		public SecUserByQualNameComparator() {
		}

		public int compare( IGiKbSecUserObj lhs, IGiKbSecUserObj rhs ) {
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

	protected SecUserByQualNameComparator compareSecUserByQualName = new SecUserByQualNameComparator();

	public Collection<IGiKbSecUserObj> getJavaFXDataCollection() {
		return( javafxDataCollection );
	}

	public void setJavaFXDataCollection( Collection<IGiKbSecUserObj> value ) {
		final String S_ProcName = "setJavaFXDataCollection";
		javafxDataCollection = value;
		observableListOfSecUser = FXCollections.observableArrayList();
		if( javafxDataCollection != null ) {
				Iterator<IGiKbSecUserObj> iter = javafxDataCollection.iterator();
				while( iter.hasNext() ) {
					observableListOfSecUser.add( iter.next() );
				}
				observableListOfSecUser.sort( compareSecUserByQualName );
		}
		if( dataTable != null ) {
			dataTable.setItems( observableListOfSecUser );
			// Hack from stackoverflow to fix JavaFX TableView refresh issue
			((TableColumn)dataTable.getColumns().get(0)).setVisible( false );
			((TableColumn)dataTable.getColumns().get(0)).setVisible( true );
		}
	}

	public ICFLibAnyObj getJavaFXContainer() {
		return( javafxContainer );
	}

	public void setJavaFXContainer( ICFLibAnyObj value ) {
		javafxContainer = value;
	}

	public void adjustListButtons() {
		boolean enableState;
		IGiKbSecUserObj selectedObj = getJavaFXFocusAsSecUser();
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

