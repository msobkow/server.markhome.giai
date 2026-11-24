// Description: Java 25 JavaFX Picker of Obj Pane implementation for GelSwitchLimb.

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
 *	GiKbJavaFXGelSwitchLimbPickerPane JavaFX Pick Obj Pane implementation
 *	for GelSwitchLimb.
 */
public class GiKbJavaFXGelSwitchLimbPickerPane
extends CFBorderPane
implements IGiKbJavaFXGelSwitchLimbPaneList
{
	public static String S_FormName = "Choose GelSwitchLimb";
	protected IGiKbJavaFXSchema javafxSchema = null;
	protected Collection<IGiKbGelSwitchLimbObj> javafxDataCollection = null;
	protected ObservableList<IGiKbGelSwitchLimbObj> observableListOfGelSwitchLimb = null;
	protected TableColumn<IGiKbGelSwitchLimbObj, String> tableColumnLimbName = null;
	protected TableColumn<IGiKbGelSwitchLimbObj, String> tableColumnLimbExpansion = null;
	protected TableColumn<IGiKbGelSwitchLimbObj, IGiKbGelSwitchObj> tableColumnParentSwitch = null;
	protected TableView<IGiKbGelSwitchLimbObj> dataTable = null;
	protected CFHBox hboxMenu = null;
	public final String S_ColumnNames[] = { "Name" };
	protected ICFFormManager cfFormManager = null;
	protected IGiKbJavaFXGelSwitchLimbChosen invokeWhenChosen = null;
	protected ICFLibAnyObj javafxContainer = null;
	protected CFButton buttonCancel = null;
	protected CFButton buttonChooseNone = null;
	protected CFButton buttonChooseSelected = null;
	protected ScrollPane scrollMenu = null;
	public GiKbJavaFXGelSwitchLimbPickerPane( ICFFormManager formManager,
		IGiKbJavaFXSchema argSchema,
		IGiKbGelSwitchLimbObj argFocus,
		ICFLibAnyObj argContainer,
		Collection<IGiKbGelSwitchLimbObj> argDataCollection,
		IGiKbJavaFXGelSwitchLimbChosen whenChosen )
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
		dataTable = new TableView<IGiKbGelSwitchLimbObj>();
		tableColumnLimbName = new TableColumn<IGiKbGelSwitchLimbObj,String>( "LimbName" );
		tableColumnLimbName.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGelSwitchLimbObj,String>,ObservableValue<String> >() {
			public ObservableValue<String> call( CellDataFeatures<IGiKbGelSwitchLimbObj, String> p ) {
				IGiKbGelSwitchLimbObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					String value = obj.getRequiredLimbName();
					ReadOnlyObjectWrapper<String> observable = new ReadOnlyObjectWrapper<String>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnLimbName.setCellFactory( new Callback<TableColumn<IGiKbGelSwitchLimbObj,String>,TableCell<IGiKbGelSwitchLimbObj,String>>() {
			@Override public TableCell<IGiKbGelSwitchLimbObj,String> call(
				TableColumn<IGiKbGelSwitchLimbObj,String> arg)
			{
				return new CFStringTableCell<IGiKbGelSwitchLimbObj>();
			}
		});
		dataTable.getColumns().add( tableColumnLimbName );
		tableColumnLimbExpansion = new TableColumn<IGiKbGelSwitchLimbObj,String>( "LimbExpansion" );
		tableColumnLimbExpansion.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGelSwitchLimbObj,String>,ObservableValue<String> >() {
			public ObservableValue<String> call( CellDataFeatures<IGiKbGelSwitchLimbObj, String> p ) {
				IGiKbGelSwitchLimbObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					String value = obj.getRequiredLimbExpansion();
					ReadOnlyObjectWrapper<String> observable = new ReadOnlyObjectWrapper<String>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnLimbExpansion.setCellFactory( new Callback<TableColumn<IGiKbGelSwitchLimbObj,String>,TableCell<IGiKbGelSwitchLimbObj,String>>() {
			@Override public TableCell<IGiKbGelSwitchLimbObj,String> call(
				TableColumn<IGiKbGelSwitchLimbObj,String> arg)
			{
				return new CFStringTableCell<IGiKbGelSwitchLimbObj>();
			}
		});
		dataTable.getColumns().add( tableColumnLimbExpansion );
		tableColumnParentSwitch = new TableColumn<IGiKbGelSwitchLimbObj, IGiKbGelSwitchObj>( "Switch" );
		tableColumnParentSwitch.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGelSwitchLimbObj,IGiKbGelSwitchObj>,ObservableValue<IGiKbGelSwitchObj> >() {
			public ObservableValue<IGiKbGelSwitchObj> call( CellDataFeatures<IGiKbGelSwitchLimbObj, IGiKbGelSwitchObj> p ) {
				IGiKbGelSwitchLimbObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					IGiKbGelSwitchObj ref = obj.getRequiredParentSwitch();
					ReadOnlyObjectWrapper<IGiKbGelSwitchObj> observable = new ReadOnlyObjectWrapper<IGiKbGelSwitchObj>();
					observable.setValue( ref );
					return( observable );
				}
			}
		});
		tableColumnParentSwitch.setCellFactory( new Callback<TableColumn<IGiKbGelSwitchLimbObj,IGiKbGelSwitchObj>,TableCell<IGiKbGelSwitchLimbObj,IGiKbGelSwitchObj>>() {
			@Override public TableCell<IGiKbGelSwitchLimbObj,IGiKbGelSwitchObj> call(
				TableColumn<IGiKbGelSwitchLimbObj,IGiKbGelSwitchObj> arg)
			{
				return new CFReferenceTableCell<IGiKbGelSwitchLimbObj,IGiKbGelSwitchObj>();
			}
		});
		dataTable.getColumns().add( tableColumnParentSwitch );
		dataTable.getSelectionModel().selectedItemProperty().addListener(
			new ChangeListener<IGiKbGelSwitchLimbObj>() {
				@Override public void changed( ObservableValue<? extends IGiKbGelSwitchLimbObj> observable,
					IGiKbGelSwitchLimbObj oldValue,
					IGiKbGelSwitchLimbObj newValue )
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
					invokeWhenChosen.choseGelSwitchLimb( null );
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
					IGiKbGelSwitchLimbObj selectedInstance = getJavaFXFocusAsGelSwitchLimb();
					invokeWhenChosen.choseGelSwitchLimb( selectedInstance );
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
		if( ( value == null ) || ( value instanceof IGiKbGelSwitchLimbObj ) ) {
			super.setJavaFXFocus( value );
		}
		else {
			throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
				S_ProcName,
				"value",
				value,
				"IGiKbGelSwitchLimbObj" );
		}
		if( dataTable == null ) {
			return;
		}
	}

	public IGiKbGelSwitchLimbObj getJavaFXFocusAsGelSwitchLimb() {
		return( (IGiKbGelSwitchLimbObj)getJavaFXFocus() );
	}

	public void setJavaFXFocusAsGelSwitchLimb( IGiKbGelSwitchLimbObj value ) {
		setJavaFXFocus( value );
	}

	public class GelSwitchLimbByQualNameComparator
	implements Comparator<IGiKbGelSwitchLimbObj>
	{
		public GelSwitchLimbByQualNameComparator() {
		}

		public int compare( IGiKbGelSwitchLimbObj lhs, IGiKbGelSwitchLimbObj rhs ) {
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

	protected GelSwitchLimbByQualNameComparator compareGelSwitchLimbByQualName = new GelSwitchLimbByQualNameComparator();

	public Collection<IGiKbGelSwitchLimbObj> getJavaFXDataCollection() {
		return( javafxDataCollection );
	}

	public void setJavaFXDataCollection( Collection<IGiKbGelSwitchLimbObj> value ) {
		final String S_ProcName = "setJavaFXDataCollection";
		javafxDataCollection = value;
		observableListOfGelSwitchLimb = FXCollections.observableArrayList();
		if( javafxDataCollection != null ) {
				Iterator<IGiKbGelSwitchLimbObj> iter = javafxDataCollection.iterator();
				while( iter.hasNext() ) {
					observableListOfGelSwitchLimb.add( iter.next() );
				}
				observableListOfGelSwitchLimb.sort( compareGelSwitchLimbByQualName );
		}
		if( dataTable != null ) {
			dataTable.setItems( observableListOfGelSwitchLimb );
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
		IGiKbGelSwitchLimbObj selectedObj = getJavaFXFocusAsGelSwitchLimb();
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

