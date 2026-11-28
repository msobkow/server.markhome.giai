// Description: Java 25 JavaFX Picker of Obj Pane implementation for Tool.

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
 *	GiKbJavaFXToolPickerPane JavaFX Pick Obj Pane implementation
 *	for Tool.
 */
public class GiKbJavaFXToolPickerPane
extends CFBorderPane
implements IGiKbJavaFXToolPaneList
{
	public static String S_FormName = "Choose Tool";
	protected IGiKbJavaFXSchema javafxSchema = null;
	protected Collection<IGiKbToolObj> javafxDataCollection = null;
	protected ObservableList<IGiKbToolObj> observableListOfTool = null;
	protected TableColumn<IGiKbToolObj, Short> tableColumnId = null;
	protected TableColumn<IGiKbToolObj, String> tableColumnName = null;
	protected TableColumn<IGiKbToolObj, Boolean> tableColumnIsSupported = null;
	protected TableColumn<IGiKbToolObj, IGiKbToolObj> tableColumnLookupReplaces = null;
	protected TableView<IGiKbToolObj> dataTable = null;
	protected CFHBox hboxMenu = null;
	public final String S_ColumnNames[] = { "Name" };
	protected ICFFormManager cfFormManager = null;
	protected IGiKbJavaFXToolChosen invokeWhenChosen = null;
	protected ICFLibAnyObj javafxContainer = null;
	protected CFButton buttonCancel = null;
	protected CFButton buttonChooseNone = null;
	protected CFButton buttonChooseSelected = null;
	protected ScrollPane scrollMenu = null;
	public GiKbJavaFXToolPickerPane( ICFFormManager formManager,
		IGiKbJavaFXSchema argSchema,
		IGiKbToolObj argFocus,
		ICFLibAnyObj argContainer,
		Collection<IGiKbToolObj> argDataCollection,
		IGiKbJavaFXToolChosen whenChosen )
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
		dataTable = new TableView<IGiKbToolObj>();
		tableColumnId = new TableColumn<IGiKbToolObj,Short>( "Id" );
		tableColumnId.setCellValueFactory( new Callback<CellDataFeatures<IGiKbToolObj,Short>,ObservableValue<Short> >() {
			public ObservableValue<Short> call( CellDataFeatures<IGiKbToolObj, Short> p ) {
				IGiKbToolObj obj = p.getValue();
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
		tableColumnId.setCellFactory( new Callback<TableColumn<IGiKbToolObj,Short>,TableCell<IGiKbToolObj,Short>>() {
			@Override public TableCell<IGiKbToolObj,Short> call(
				TableColumn<IGiKbToolObj,Short> arg)
			{
				return new CFInt16TableCell<IGiKbToolObj>();
			}
		});
		dataTable.getColumns().add( tableColumnId );
		tableColumnName = new TableColumn<IGiKbToolObj,String>( "Name" );
		tableColumnName.setCellValueFactory( new Callback<CellDataFeatures<IGiKbToolObj,String>,ObservableValue<String> >() {
			public ObservableValue<String> call( CellDataFeatures<IGiKbToolObj, String> p ) {
				IGiKbToolObj obj = p.getValue();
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
		tableColumnName.setCellFactory( new Callback<TableColumn<IGiKbToolObj,String>,TableCell<IGiKbToolObj,String>>() {
			@Override public TableCell<IGiKbToolObj,String> call(
				TableColumn<IGiKbToolObj,String> arg)
			{
				return new CFStringTableCell<IGiKbToolObj>();
			}
		});
		dataTable.getColumns().add( tableColumnName );
		tableColumnIsSupported = new TableColumn<IGiKbToolObj,Boolean>( "Is Supported" );
		tableColumnIsSupported.setCellValueFactory( new Callback<CellDataFeatures<IGiKbToolObj,Boolean>,ObservableValue<Boolean> >() {
			public ObservableValue<Boolean> call( CellDataFeatures<IGiKbToolObj, Boolean> p ) {
				IGiKbToolObj obj = p.getValue();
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
		tableColumnIsSupported.setCellFactory( new Callback<TableColumn<IGiKbToolObj,Boolean>,TableCell<IGiKbToolObj,Boolean>>() {
			@Override public TableCell<IGiKbToolObj,Boolean> call(
				TableColumn<IGiKbToolObj,Boolean> arg)
			{
				return new CFBoolTableCell<IGiKbToolObj>();
			}
		});
		dataTable.getColumns().add( tableColumnIsSupported );
		tableColumnLookupReplaces = new TableColumn<IGiKbToolObj, IGiKbToolObj>( "Replaces" );
		tableColumnLookupReplaces.setCellValueFactory( new Callback<CellDataFeatures<IGiKbToolObj,IGiKbToolObj>,ObservableValue<IGiKbToolObj> >() {
			public ObservableValue<IGiKbToolObj> call( CellDataFeatures<IGiKbToolObj, IGiKbToolObj> p ) {
				IGiKbToolObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					IGiKbToolObj ref = obj.getOptionalLookupReplaces();
					ReadOnlyObjectWrapper<IGiKbToolObj> observable = new ReadOnlyObjectWrapper<IGiKbToolObj>();
					observable.setValue( ref );
					return( observable );
				}
			}
		});
		tableColumnLookupReplaces.setCellFactory( new Callback<TableColumn<IGiKbToolObj,IGiKbToolObj>,TableCell<IGiKbToolObj,IGiKbToolObj>>() {
			@Override public TableCell<IGiKbToolObj,IGiKbToolObj> call(
				TableColumn<IGiKbToolObj,IGiKbToolObj> arg)
			{
				return new CFReferenceTableCell<IGiKbToolObj,IGiKbToolObj>();
			}
		});
		dataTable.getColumns().add( tableColumnLookupReplaces );
		dataTable.getSelectionModel().selectedItemProperty().addListener(
			new ChangeListener<IGiKbToolObj>() {
				@Override public void changed( ObservableValue<? extends IGiKbToolObj> observable,
					IGiKbToolObj oldValue,
					IGiKbToolObj newValue )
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
					invokeWhenChosen.choseTool( null );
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
					IGiKbToolObj selectedInstance = getJavaFXFocusAsTool();
					invokeWhenChosen.choseTool( selectedInstance );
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
		if( ( value == null ) || ( value instanceof IGiKbToolObj ) ) {
			super.setJavaFXFocus( value );
		}
		else {
			throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
				S_ProcName,
				"value",
				value,
				"IGiKbToolObj" );
		}
		if( dataTable == null ) {
			return;
		}
	}

	public IGiKbToolObj getJavaFXFocusAsTool() {
		return( (IGiKbToolObj)getJavaFXFocus() );
	}

	public void setJavaFXFocusAsTool( IGiKbToolObj value ) {
		setJavaFXFocus( value );
	}

	public class ToolByQualNameComparator
	implements Comparator<IGiKbToolObj>
	{
		public ToolByQualNameComparator() {
		}

		public int compare( IGiKbToolObj lhs, IGiKbToolObj rhs ) {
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

	protected ToolByQualNameComparator compareToolByQualName = new ToolByQualNameComparator();

	public Collection<IGiKbToolObj> getJavaFXDataCollection() {
		return( javafxDataCollection );
	}

	public void setJavaFXDataCollection( Collection<IGiKbToolObj> value ) {
		final String S_ProcName = "setJavaFXDataCollection";
		javafxDataCollection = value;
		observableListOfTool = FXCollections.observableArrayList();
		if( javafxDataCollection != null ) {
				Iterator<IGiKbToolObj> iter = javafxDataCollection.iterator();
				while( iter.hasNext() ) {
					observableListOfTool.add( iter.next() );
				}
				observableListOfTool.sort( compareToolByQualName );
		}
		if( dataTable != null ) {
			dataTable.setItems( observableListOfTool );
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
		IGiKbToolObj selectedObj = getJavaFXFocusAsTool();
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

