// Description: Java 25 JavaFX Picker of Obj Pane implementation for SecGroupForm.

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
 *	GiKbJavaFXSecGroupFormPickerPane JavaFX Pick Obj Pane implementation
 *	for SecGroupForm.
 */
public class GiKbJavaFXSecGroupFormPickerPane
extends CFBorderPane
implements IGiKbJavaFXSecGroupFormPaneList
{
	public static String S_FormName = "Choose Security Group Form";
	protected IGiKbJavaFXSchema javafxSchema = null;
	protected Collection<IGiKbSecGroupFormObj> javafxDataCollection = null;
	protected ObservableList<IGiKbSecGroupFormObj> observableListOfSecGroupForm = null;
	protected TableColumn<IGiKbSecGroupFormObj, Long> tableColumnSecGroupFormId = null;
	protected TableColumn<IGiKbSecGroupFormObj, IGiKbSecAppObj> tableColumnParentApp = null;
	protected TableColumn<IGiKbSecGroupFormObj, IGiKbSecFormObj> tableColumnParentForm = null;
	protected TableView<IGiKbSecGroupFormObj> dataTable = null;
	protected CFHBox hboxMenu = null;
	public final String S_ColumnNames[] = { "Name" };
	protected ICFFormManager cfFormManager = null;
	protected IGiKbJavaFXSecGroupFormChosen invokeWhenChosen = null;
	protected IGiKbSecGroupObj javafxContainer = null;
	protected CFButton buttonCancel = null;
	protected CFButton buttonChooseNone = null;
	protected CFButton buttonChooseSelected = null;
	protected ScrollPane scrollMenu = null;
	public GiKbJavaFXSecGroupFormPickerPane( ICFFormManager formManager,
		IGiKbJavaFXSchema argSchema,
		IGiKbSecGroupFormObj argFocus,
		IGiKbSecGroupObj argContainer,
		Collection<IGiKbSecGroupFormObj> argDataCollection,
		IGiKbJavaFXSecGroupFormChosen whenChosen )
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
					invokeWhenChosen.choseSecGroupForm( null );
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
					IGiKbSecGroupFormObj selectedInstance = getJavaFXFocusAsSecGroupForm();
					invokeWhenChosen.choseSecGroupForm( selectedInstance );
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
		if( dataTable == null ) {
			return;
		}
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

	public IGiKbSecGroupObj getJavaFXContainer() {
		return( javafxContainer );
	}

	public void setJavaFXContainer( IGiKbSecGroupObj value ) {
		javafxContainer = value;
	}

	public void adjustListButtons() {
		boolean enableState;
		IGiKbSecGroupFormObj selectedObj = getJavaFXFocusAsSecGroupForm();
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

