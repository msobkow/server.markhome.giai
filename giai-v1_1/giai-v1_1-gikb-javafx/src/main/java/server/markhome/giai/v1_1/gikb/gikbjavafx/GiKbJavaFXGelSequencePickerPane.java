// Description: Java 25 JavaFX Picker of Obj Pane implementation for GelSequence.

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
 *	GiKbJavaFXGelSequencePickerPane JavaFX Pick Obj Pane implementation
 *	for GelSequence.
 */
public class GiKbJavaFXGelSequencePickerPane
extends CFBorderPane
implements IGiKbJavaFXGelSequencePaneList
{
	public static String S_FormName = "Choose GelSequence";
	protected IGiKbJavaFXSchema javafxSchema = null;
	protected Collection<IGiKbGelSequenceObj> javafxDataCollection = null;
	protected ObservableList<IGiKbGelSequenceObj> observableListOfGelSequence = null;
	protected TableColumn<IGiKbGelSequenceObj,String> tableColumnObjKind = null;
	protected TableColumn<IGiKbGelSequenceObj, Long> tableColumnGelInstId = null;
	protected TableColumn<IGiKbGelSequenceObj, String> tableColumnSourceText = null;
	protected TableColumn<IGiKbGelSequenceObj, IGiKbGelInstructionObj> tableColumnLookupChainInst = null;
	protected TableColumn<IGiKbGelSequenceObj, IGiKbGelCallObj> tableColumnLookupFirstInst = null;
	protected TableColumn<IGiKbGelSequenceObj, IGiKbGelCallObj> tableColumnLookupLastInst = null;
	protected TableView<IGiKbGelSequenceObj> dataTable = null;
	protected CFHBox hboxMenu = null;
	public final String S_ColumnNames[] = { "Name" };
	protected ICFFormManager cfFormManager = null;
	protected IGiKbJavaFXGelSequenceChosen invokeWhenChosen = null;
	protected IGiKbGelCacheObj javafxContainer = null;
	protected CFButton buttonCancel = null;
	protected CFButton buttonChooseNone = null;
	protected CFButton buttonChooseSelected = null;
	protected ScrollPane scrollMenu = null;
	public GiKbJavaFXGelSequencePickerPane( ICFFormManager formManager,
		IGiKbJavaFXSchema argSchema,
		IGiKbGelSequenceObj argFocus,
		IGiKbGelCacheObj argContainer,
		Collection<IGiKbGelSequenceObj> argDataCollection,
		IGiKbJavaFXGelSequenceChosen whenChosen )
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
		dataTable = new TableView<IGiKbGelSequenceObj>();
		tableColumnObjKind = new TableColumn<IGiKbGelSequenceObj,String>( "Class Code" );
		tableColumnObjKind.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGelSequenceObj,String>,ObservableValue<String> >() {
			@Override public ObservableValue<String> call( CellDataFeatures<IGiKbGelSequenceObj, String> p ) {
				IGiKbGelSequenceObj obj = p.getValue();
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
		tableColumnObjKind.setCellFactory( new Callback<TableColumn<IGiKbGelSequenceObj,String>,TableCell<IGiKbGelSequenceObj,String>>() {
			@Override public TableCell<IGiKbGelSequenceObj,String> call(
				TableColumn<IGiKbGelSequenceObj,String> arg)
			{
				return new CFStringTableCell<IGiKbGelSequenceObj>();
			}
		});
		dataTable.getColumns().add( tableColumnObjKind );
		tableColumnGelInstId = new TableColumn<IGiKbGelSequenceObj,Long>( "GEL Instruction Id" );
		tableColumnGelInstId.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGelSequenceObj,Long>,ObservableValue<Long> >() {
			public ObservableValue<Long> call( CellDataFeatures<IGiKbGelSequenceObj, Long> p ) {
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
		tableColumnGelInstId.setCellFactory( new Callback<TableColumn<IGiKbGelSequenceObj,Long>,TableCell<IGiKbGelSequenceObj,Long>>() {
			@Override public TableCell<IGiKbGelSequenceObj,Long> call(
				TableColumn<IGiKbGelSequenceObj,Long> arg)
			{
				return new CFInt64TableCell<IGiKbGelSequenceObj>();
			}
		});
		dataTable.getColumns().add( tableColumnGelInstId );
		tableColumnSourceText = new TableColumn<IGiKbGelSequenceObj,String>( "Gel Source Text" );
		tableColumnSourceText.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGelSequenceObj,String>,ObservableValue<String> >() {
			public ObservableValue<String> call( CellDataFeatures<IGiKbGelSequenceObj, String> p ) {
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
		tableColumnSourceText.setCellFactory( new Callback<TableColumn<IGiKbGelSequenceObj,String>,TableCell<IGiKbGelSequenceObj,String>>() {
			@Override public TableCell<IGiKbGelSequenceObj,String> call(
				TableColumn<IGiKbGelSequenceObj,String> arg)
			{
				return new CFTextTableCell<IGiKbGelSequenceObj>();
			}
		});
		dataTable.getColumns().add( tableColumnSourceText );
		tableColumnLookupChainInst = new TableColumn<IGiKbGelSequenceObj, IGiKbGelInstructionObj>( "Chain cached instruction" );
		tableColumnLookupChainInst.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGelSequenceObj,IGiKbGelInstructionObj>,ObservableValue<IGiKbGelInstructionObj> >() {
			public ObservableValue<IGiKbGelInstructionObj> call( CellDataFeatures<IGiKbGelSequenceObj, IGiKbGelInstructionObj> p ) {
				IGiKbGelSequenceObj obj = p.getValue();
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
		tableColumnLookupChainInst.setCellFactory( new Callback<TableColumn<IGiKbGelSequenceObj,IGiKbGelInstructionObj>,TableCell<IGiKbGelSequenceObj,IGiKbGelInstructionObj>>() {
			@Override public TableCell<IGiKbGelSequenceObj,IGiKbGelInstructionObj> call(
				TableColumn<IGiKbGelSequenceObj,IGiKbGelInstructionObj> arg)
			{
				return new CFReferenceTableCell<IGiKbGelSequenceObj,IGiKbGelInstructionObj>();
			}
		});
		dataTable.getColumns().add( tableColumnLookupChainInst );
		tableColumnLookupFirstInst = new TableColumn<IGiKbGelSequenceObj, IGiKbGelCallObj>( "First GEL instruction" );
		tableColumnLookupFirstInst.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGelSequenceObj,IGiKbGelCallObj>,ObservableValue<IGiKbGelCallObj> >() {
			public ObservableValue<IGiKbGelCallObj> call( CellDataFeatures<IGiKbGelSequenceObj, IGiKbGelCallObj> p ) {
				IGiKbGelSequenceObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					IGiKbGelCallObj ref = obj.getOptionalLookupFirstInst();
					ReadOnlyObjectWrapper<IGiKbGelCallObj> observable = new ReadOnlyObjectWrapper<IGiKbGelCallObj>();
					observable.setValue( ref );
					return( observable );
				}
			}
		});
		tableColumnLookupFirstInst.setCellFactory( new Callback<TableColumn<IGiKbGelSequenceObj,IGiKbGelCallObj>,TableCell<IGiKbGelSequenceObj,IGiKbGelCallObj>>() {
			@Override public TableCell<IGiKbGelSequenceObj,IGiKbGelCallObj> call(
				TableColumn<IGiKbGelSequenceObj,IGiKbGelCallObj> arg)
			{
				return new CFReferenceTableCell<IGiKbGelSequenceObj,IGiKbGelCallObj>();
			}
		});
		dataTable.getColumns().add( tableColumnLookupFirstInst );
		tableColumnLookupLastInst = new TableColumn<IGiKbGelSequenceObj, IGiKbGelCallObj>( "Last GEL instruction" );
		tableColumnLookupLastInst.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGelSequenceObj,IGiKbGelCallObj>,ObservableValue<IGiKbGelCallObj> >() {
			public ObservableValue<IGiKbGelCallObj> call( CellDataFeatures<IGiKbGelSequenceObj, IGiKbGelCallObj> p ) {
				IGiKbGelSequenceObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					IGiKbGelCallObj ref = obj.getOptionalLookupLastInst();
					ReadOnlyObjectWrapper<IGiKbGelCallObj> observable = new ReadOnlyObjectWrapper<IGiKbGelCallObj>();
					observable.setValue( ref );
					return( observable );
				}
			}
		});
		tableColumnLookupLastInst.setCellFactory( new Callback<TableColumn<IGiKbGelSequenceObj,IGiKbGelCallObj>,TableCell<IGiKbGelSequenceObj,IGiKbGelCallObj>>() {
			@Override public TableCell<IGiKbGelSequenceObj,IGiKbGelCallObj> call(
				TableColumn<IGiKbGelSequenceObj,IGiKbGelCallObj> arg)
			{
				return new CFReferenceTableCell<IGiKbGelSequenceObj,IGiKbGelCallObj>();
			}
		});
		dataTable.getColumns().add( tableColumnLookupLastInst );
		dataTable.getSelectionModel().selectedItemProperty().addListener(
			new ChangeListener<IGiKbGelSequenceObj>() {
				@Override public void changed( ObservableValue<? extends IGiKbGelSequenceObj> observable,
					IGiKbGelSequenceObj oldValue,
					IGiKbGelSequenceObj newValue )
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
					invokeWhenChosen.choseGelSequence( null );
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
					IGiKbGelSequenceObj selectedInstance = getJavaFXFocusAsGelSequence();
					invokeWhenChosen.choseGelSequence( selectedInstance );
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
		if( ( value == null ) || ( value instanceof IGiKbGelSequenceObj ) ) {
			super.setJavaFXFocus( value );
		}
		else {
			throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
				S_ProcName,
				"value",
				value,
				"IGiKbGelSequenceObj" );
		}
		if( dataTable == null ) {
			return;
		}
	}

	public IGiKbGelSequenceObj getJavaFXFocusAsGelSequence() {
		return( (IGiKbGelSequenceObj)getJavaFXFocus() );
	}

	public void setJavaFXFocusAsGelSequence( IGiKbGelSequenceObj value ) {
		setJavaFXFocus( value );
	}

	public class GelSequenceByQualNameComparator
	implements Comparator<IGiKbGelSequenceObj>
	{
		public GelSequenceByQualNameComparator() {
		}

		public int compare( IGiKbGelSequenceObj lhs, IGiKbGelSequenceObj rhs ) {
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

	protected GelSequenceByQualNameComparator compareGelSequenceByQualName = new GelSequenceByQualNameComparator();

	public Collection<IGiKbGelSequenceObj> getJavaFXDataCollection() {
		return( javafxDataCollection );
	}

	public void setJavaFXDataCollection( Collection<IGiKbGelSequenceObj> value ) {
		final String S_ProcName = "setJavaFXDataCollection";
		javafxDataCollection = value;
		observableListOfGelSequence = FXCollections.observableArrayList();
		if( javafxDataCollection != null ) {
				Iterator<IGiKbGelSequenceObj> iter = javafxDataCollection.iterator();
				while( iter.hasNext() ) {
					observableListOfGelSequence.add( iter.next() );
				}
				observableListOfGelSequence.sort( compareGelSequenceByQualName );
		}
		if( dataTable != null ) {
			dataTable.setItems( observableListOfGelSequence );
			// Hack from stackoverflow to fix JavaFX TableView refresh issue
			((TableColumn)dataTable.getColumns().get(0)).setVisible( false );
			((TableColumn)dataTable.getColumns().get(0)).setVisible( true );
		}
	}

	public IGiKbGelCacheObj getJavaFXContainer() {
		return( javafxContainer );
	}

	public void setJavaFXContainer( IGiKbGelCacheObj value ) {
		javafxContainer = value;
	}

	public void adjustListButtons() {
		boolean enableState;
		IGiKbGelSequenceObj selectedObj = getJavaFXFocusAsGelSequence();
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

