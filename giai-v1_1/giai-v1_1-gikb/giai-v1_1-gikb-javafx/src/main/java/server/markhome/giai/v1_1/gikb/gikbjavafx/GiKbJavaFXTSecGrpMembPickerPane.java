// Description: Java 25 JavaFX Picker of Obj Pane implementation for TSecGrpMemb.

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
 *	GiKbJavaFXTSecGrpMembPickerPane JavaFX Pick Obj Pane implementation
 *	for TSecGrpMemb.
 */
public class GiKbJavaFXTSecGrpMembPickerPane
extends CFBorderPane
implements IGiKbJavaFXTSecGrpMembPaneList
{
	public static String S_FormName = "Choose Tenant Security Group Member";
	protected IGiKbJavaFXSchema javafxSchema = null;
	protected Collection<IGiKbTSecGrpMembObj> javafxDataCollection = null;
	protected ObservableList<IGiKbTSecGrpMembObj> observableListOfTSecGrpMemb = null;
	protected TableColumn<IGiKbTSecGrpMembObj, Long> tableColumnTSecGrpMembId = null;
	protected TableColumn<IGiKbTSecGrpMembObj, IGiKbSecUserObj> tableColumnParentUser = null;
	protected TableView<IGiKbTSecGrpMembObj> dataTable = null;
	protected CFHBox hboxMenu = null;
	public final String S_ColumnNames[] = { "Name" };
	protected ICFFormManager cfFormManager = null;
	protected IGiKbJavaFXTSecGrpMembChosen invokeWhenChosen = null;
	protected IGiKbTSecGroupObj javafxContainer = null;
	protected CFButton buttonCancel = null;
	protected CFButton buttonChooseNone = null;
	protected CFButton buttonChooseSelected = null;
	protected ScrollPane scrollMenu = null;
	public GiKbJavaFXTSecGrpMembPickerPane( ICFFormManager formManager,
		IGiKbJavaFXSchema argSchema,
		IGiKbTSecGrpMembObj argFocus,
		IGiKbTSecGroupObj argContainer,
		Collection<IGiKbTSecGrpMembObj> argDataCollection,
		IGiKbJavaFXTSecGrpMembChosen whenChosen )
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
		dataTable = new TableView<IGiKbTSecGrpMembObj>();
		tableColumnTSecGrpMembId = new TableColumn<IGiKbTSecGrpMembObj,Long>( "TSecurity Group Member Id" );
		tableColumnTSecGrpMembId.setCellValueFactory( new Callback<CellDataFeatures<IGiKbTSecGrpMembObj,Long>,ObservableValue<Long> >() {
			public ObservableValue<Long> call( CellDataFeatures<IGiKbTSecGrpMembObj, Long> p ) {
				IGiKbTSecGrpMembObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					long value = obj.getRequiredTSecGrpMembId();
					Long wrapped = Long.valueOf( value );
					ReadOnlyObjectWrapper<Long> observable = new ReadOnlyObjectWrapper<Long>();
					observable.setValue( wrapped );
					return( observable );
				}
			}
		});
		tableColumnTSecGrpMembId.setCellFactory( new Callback<TableColumn<IGiKbTSecGrpMembObj,Long>,TableCell<IGiKbTSecGrpMembObj,Long>>() {
			@Override public TableCell<IGiKbTSecGrpMembObj,Long> call(
				TableColumn<IGiKbTSecGrpMembObj,Long> arg)
			{
				return new CFInt64TableCell<IGiKbTSecGrpMembObj>();
			}
		});
		dataTable.getColumns().add( tableColumnTSecGrpMembId );
		tableColumnParentUser = new TableColumn<IGiKbTSecGrpMembObj, IGiKbSecUserObj>( "User" );
		tableColumnParentUser.setCellValueFactory( new Callback<CellDataFeatures<IGiKbTSecGrpMembObj,IGiKbSecUserObj>,ObservableValue<IGiKbSecUserObj> >() {
			public ObservableValue<IGiKbSecUserObj> call( CellDataFeatures<IGiKbTSecGrpMembObj, IGiKbSecUserObj> p ) {
				IGiKbTSecGrpMembObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					IGiKbSecUserObj ref = obj.getRequiredParentUser();
					ReadOnlyObjectWrapper<IGiKbSecUserObj> observable = new ReadOnlyObjectWrapper<IGiKbSecUserObj>();
					observable.setValue( ref );
					return( observable );
				}
			}
		});
		tableColumnParentUser.setCellFactory( new Callback<TableColumn<IGiKbTSecGrpMembObj,IGiKbSecUserObj>,TableCell<IGiKbTSecGrpMembObj,IGiKbSecUserObj>>() {
			@Override public TableCell<IGiKbTSecGrpMembObj,IGiKbSecUserObj> call(
				TableColumn<IGiKbTSecGrpMembObj,IGiKbSecUserObj> arg)
			{
				return new CFReferenceTableCell<IGiKbTSecGrpMembObj,IGiKbSecUserObj>();
			}
		});
		dataTable.getColumns().add( tableColumnParentUser );
		dataTable.getSelectionModel().selectedItemProperty().addListener(
			new ChangeListener<IGiKbTSecGrpMembObj>() {
				@Override public void changed( ObservableValue<? extends IGiKbTSecGrpMembObj> observable,
					IGiKbTSecGrpMembObj oldValue,
					IGiKbTSecGrpMembObj newValue )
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
					invokeWhenChosen.choseTSecGrpMemb( null );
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
					IGiKbTSecGrpMembObj selectedInstance = getJavaFXFocusAsTSecGrpMemb();
					invokeWhenChosen.choseTSecGrpMemb( selectedInstance );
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
		if( ( value == null ) || ( value instanceof IGiKbTSecGrpMembObj ) ) {
			super.setJavaFXFocus( value );
		}
		else {
			throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
				S_ProcName,
				"value",
				value,
				"IGiKbTSecGrpMembObj" );
		}
		if( dataTable == null ) {
			return;
		}
	}

	public IGiKbTSecGrpMembObj getJavaFXFocusAsTSecGrpMemb() {
		return( (IGiKbTSecGrpMembObj)getJavaFXFocus() );
	}

	public void setJavaFXFocusAsTSecGrpMemb( IGiKbTSecGrpMembObj value ) {
		setJavaFXFocus( value );
	}

	public class TSecGrpMembByQualNameComparator
	implements Comparator<IGiKbTSecGrpMembObj>
	{
		public TSecGrpMembByQualNameComparator() {
		}

		public int compare( IGiKbTSecGrpMembObj lhs, IGiKbTSecGrpMembObj rhs ) {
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

	protected TSecGrpMembByQualNameComparator compareTSecGrpMembByQualName = new TSecGrpMembByQualNameComparator();

	public Collection<IGiKbTSecGrpMembObj> getJavaFXDataCollection() {
		return( javafxDataCollection );
	}

	public void setJavaFXDataCollection( Collection<IGiKbTSecGrpMembObj> value ) {
		final String S_ProcName = "setJavaFXDataCollection";
		javafxDataCollection = value;
		observableListOfTSecGrpMemb = FXCollections.observableArrayList();
		if( javafxDataCollection != null ) {
				Iterator<IGiKbTSecGrpMembObj> iter = javafxDataCollection.iterator();
				while( iter.hasNext() ) {
					observableListOfTSecGrpMemb.add( iter.next() );
				}
				observableListOfTSecGrpMemb.sort( compareTSecGrpMembByQualName );
		}
		if( dataTable != null ) {
			dataTable.setItems( observableListOfTSecGrpMemb );
			// Hack from stackoverflow to fix JavaFX TableView refresh issue
			((TableColumn)dataTable.getColumns().get(0)).setVisible( false );
			((TableColumn)dataTable.getColumns().get(0)).setVisible( true );
		}
	}

	public IGiKbTSecGroupObj getJavaFXContainer() {
		return( javafxContainer );
	}

	public void setJavaFXContainer( IGiKbTSecGroupObj value ) {
		javafxContainer = value;
	}

	public void adjustListButtons() {
		boolean enableState;
		IGiKbTSecGrpMembObj selectedObj = getJavaFXFocusAsTSecGrpMemb();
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

