// Description: Java 25 JavaFX Picker of Obj Pane implementation for RuleCart.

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
 *	GiKbJavaFXRuleCartPickerPane JavaFX Pick Obj Pane implementation
 *	for RuleCart.
 */
public class GiKbJavaFXRuleCartPickerPane
extends CFBorderPane
implements IGiKbJavaFXRuleCartPaneList
{
	public static String S_FormName = "Choose Rule Cartridge";
	protected IGiKbJavaFXSchema javafxSchema = null;
	protected Collection<IGiKbRuleCartObj> javafxDataCollection = null;
	protected ObservableList<IGiKbRuleCartObj> observableListOfRuleCart = null;
	protected TableColumn<IGiKbRuleCartObj, Long> tableColumnId = null;
	protected TableColumn<IGiKbRuleCartObj, String> tableColumnName = null;
	protected TableColumn<IGiKbRuleCartObj, String> tableColumnDescr = null;
	protected TableColumn<IGiKbRuleCartObj, String> tableColumnRevisionString = null;
	protected TableView<IGiKbRuleCartObj> dataTable = null;
	protected CFHBox hboxMenu = null;
	public final String S_ColumnNames[] = { "Name" };
	protected ICFFormManager cfFormManager = null;
	protected IGiKbJavaFXRuleCartChosen invokeWhenChosen = null;
	protected IGiKbTenantObj javafxContainer = null;
	protected CFButton buttonCancel = null;
	protected CFButton buttonChooseNone = null;
	protected CFButton buttonChooseSelected = null;
	protected ScrollPane scrollMenu = null;
	public GiKbJavaFXRuleCartPickerPane( ICFFormManager formManager,
		IGiKbJavaFXSchema argSchema,
		IGiKbRuleCartObj argFocus,
		IGiKbTenantObj argContainer,
		Collection<IGiKbRuleCartObj> argDataCollection,
		IGiKbJavaFXRuleCartChosen whenChosen )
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
		dataTable = new TableView<IGiKbRuleCartObj>();
		tableColumnId = new TableColumn<IGiKbRuleCartObj,Long>( "Id" );
		tableColumnId.setCellValueFactory( new Callback<CellDataFeatures<IGiKbRuleCartObj,Long>,ObservableValue<Long> >() {
			public ObservableValue<Long> call( CellDataFeatures<IGiKbRuleCartObj, Long> p ) {
				IGiKbRuleCartObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					long value = obj.getRequiredId();
					Long wrapped = Long.valueOf( value );
					ReadOnlyObjectWrapper<Long> observable = new ReadOnlyObjectWrapper<Long>();
					observable.setValue( wrapped );
					return( observable );
				}
			}
		});
		tableColumnId.setCellFactory( new Callback<TableColumn<IGiKbRuleCartObj,Long>,TableCell<IGiKbRuleCartObj,Long>>() {
			@Override public TableCell<IGiKbRuleCartObj,Long> call(
				TableColumn<IGiKbRuleCartObj,Long> arg)
			{
				return new CFInt64TableCell<IGiKbRuleCartObj>();
			}
		});
		dataTable.getColumns().add( tableColumnId );
		tableColumnName = new TableColumn<IGiKbRuleCartObj,String>( "Name" );
		tableColumnName.setCellValueFactory( new Callback<CellDataFeatures<IGiKbRuleCartObj,String>,ObservableValue<String> >() {
			public ObservableValue<String> call( CellDataFeatures<IGiKbRuleCartObj, String> p ) {
				IGiKbRuleCartObj obj = p.getValue();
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
		tableColumnName.setCellFactory( new Callback<TableColumn<IGiKbRuleCartObj,String>,TableCell<IGiKbRuleCartObj,String>>() {
			@Override public TableCell<IGiKbRuleCartObj,String> call(
				TableColumn<IGiKbRuleCartObj,String> arg)
			{
				return new CFStringTableCell<IGiKbRuleCartObj>();
			}
		});
		dataTable.getColumns().add( tableColumnName );
		tableColumnDescr = new TableColumn<IGiKbRuleCartObj,String>( "Description" );
		tableColumnDescr.setCellValueFactory( new Callback<CellDataFeatures<IGiKbRuleCartObj,String>,ObservableValue<String> >() {
			public ObservableValue<String> call( CellDataFeatures<IGiKbRuleCartObj, String> p ) {
				IGiKbRuleCartObj obj = p.getValue();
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
		tableColumnDescr.setCellFactory( new Callback<TableColumn<IGiKbRuleCartObj,String>,TableCell<IGiKbRuleCartObj,String>>() {
			@Override public TableCell<IGiKbRuleCartObj,String> call(
				TableColumn<IGiKbRuleCartObj,String> arg)
			{
				return new CFStringTableCell<IGiKbRuleCartObj>();
			}
		});
		dataTable.getColumns().add( tableColumnDescr );
		tableColumnRevisionString = new TableColumn<IGiKbRuleCartObj,String>( "Revision String" );
		tableColumnRevisionString.setCellValueFactory( new Callback<CellDataFeatures<IGiKbRuleCartObj,String>,ObservableValue<String> >() {
			public ObservableValue<String> call( CellDataFeatures<IGiKbRuleCartObj, String> p ) {
				IGiKbRuleCartObj obj = p.getValue();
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
		tableColumnRevisionString.setCellFactory( new Callback<TableColumn<IGiKbRuleCartObj,String>,TableCell<IGiKbRuleCartObj,String>>() {
			@Override public TableCell<IGiKbRuleCartObj,String> call(
				TableColumn<IGiKbRuleCartObj,String> arg)
			{
				return new CFStringTableCell<IGiKbRuleCartObj>();
			}
		});
		dataTable.getColumns().add( tableColumnRevisionString );
		dataTable.getSelectionModel().selectedItemProperty().addListener(
			new ChangeListener<IGiKbRuleCartObj>() {
				@Override public void changed( ObservableValue<? extends IGiKbRuleCartObj> observable,
					IGiKbRuleCartObj oldValue,
					IGiKbRuleCartObj newValue )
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
					invokeWhenChosen.choseRuleCart( null );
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
					IGiKbRuleCartObj selectedInstance = getJavaFXFocusAsRuleCart();
					invokeWhenChosen.choseRuleCart( selectedInstance );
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
		if( ( value == null ) || ( value instanceof IGiKbRuleCartObj ) ) {
			super.setJavaFXFocus( value );
		}
		else {
			throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
				S_ProcName,
				"value",
				value,
				"IGiKbRuleCartObj" );
		}
		if( dataTable == null ) {
			return;
		}
	}

	public IGiKbRuleCartObj getJavaFXFocusAsRuleCart() {
		return( (IGiKbRuleCartObj)getJavaFXFocus() );
	}

	public void setJavaFXFocusAsRuleCart( IGiKbRuleCartObj value ) {
		setJavaFXFocus( value );
	}

	public class RuleCartByQualNameComparator
	implements Comparator<IGiKbRuleCartObj>
	{
		public RuleCartByQualNameComparator() {
		}

		public int compare( IGiKbRuleCartObj lhs, IGiKbRuleCartObj rhs ) {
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

	protected RuleCartByQualNameComparator compareRuleCartByQualName = new RuleCartByQualNameComparator();

	public Collection<IGiKbRuleCartObj> getJavaFXDataCollection() {
		return( javafxDataCollection );
	}

	public void setJavaFXDataCollection( Collection<IGiKbRuleCartObj> value ) {
		final String S_ProcName = "setJavaFXDataCollection";
		javafxDataCollection = value;
		observableListOfRuleCart = FXCollections.observableArrayList();
		if( javafxDataCollection != null ) {
				Iterator<IGiKbRuleCartObj> iter = javafxDataCollection.iterator();
				while( iter.hasNext() ) {
					observableListOfRuleCart.add( iter.next() );
				}
				observableListOfRuleCart.sort( compareRuleCartByQualName );
		}
		if( dataTable != null ) {
			dataTable.setItems( observableListOfRuleCart );
			// Hack from stackoverflow to fix JavaFX TableView refresh issue
			((TableColumn)dataTable.getColumns().get(0)).setVisible( false );
			((TableColumn)dataTable.getColumns().get(0)).setVisible( true );
		}
	}

	public IGiKbTenantObj getJavaFXContainer() {
		return( javafxContainer );
	}

	public void setJavaFXContainer( IGiKbTenantObj value ) {
		javafxContainer = value;
	}

	public void adjustListButtons() {
		boolean enableState;
		IGiKbRuleCartObj selectedObj = getJavaFXFocusAsRuleCart();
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

