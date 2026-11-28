// Description: Java 25 JavaFX List of Obj Pane implementation for GelSpread.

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
 *	GiKbJavaFXGelSpreadListPane JavaFX List of Obj Pane implementation
 *	for GelSpread.
 */
public class GiKbJavaFXGelSpreadListPane
extends CFBorderPane
implements IGiKbJavaFXGelSpreadPaneList
{
	public static String S_FormName = "List GelSpread";
	protected IGiKbJavaFXSchema javafxSchema = null;
	protected Collection<IGiKbGelSpreadObj> javafxDataCollection = null;
	protected ObservableList<IGiKbGelSpreadObj> observableListOfGelSpread = null;
	protected ScrollPane scrollMenu = null;
	protected CFHBox hboxMenu = null;
	protected CFButton buttonAddGelSpread = null;
	protected CFButton buttonViewSelected = null;
	protected CFButton buttonEditSelected = null;
	protected CFButton buttonDeleteSelected = null;
	protected TableView<IGiKbGelSpreadObj> dataTable = null;
	protected TableColumn<IGiKbGelSpreadObj, Long> tableColumnGelInstId = null;
	protected TableColumn<IGiKbGelSpreadObj, String> tableColumnSourceText = null;
	protected TableColumn<IGiKbGelSpreadObj, String> tableColumnIteratorName = null;
	protected TableColumn<IGiKbGelSpreadObj, String> tableColumnExpandBetween = null;
	protected TableColumn<IGiKbGelSpreadObj, String> tableColumnExpandBefore = null;
	protected TableColumn<IGiKbGelSpreadObj, String> tableColumnExpandFirst = null;
	protected TableColumn<IGiKbGelSpreadObj, String> tableColumnExpandEach = null;
	protected TableColumn<IGiKbGelSpreadObj, String> tableColumnExpandLast = null;
	protected TableColumn<IGiKbGelSpreadObj, String> tableColumnExpandLone = null;
	protected TableColumn<IGiKbGelSpreadObj, String> tableColumnExpandEmpty = null;
	protected TableColumn<IGiKbGelSpreadObj, String> tableColumnExpandAfter = null;
	protected TableColumn<IGiKbGelSpreadObj, IGiKbGelInstructionObj> tableColumnLookupChainInst = null;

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


	public GiKbJavaFXGelSpreadListPane( ICFFormManager formManager,
		IGiKbJavaFXSchema argSchema,
		IGiKbGelCacheObj argContainer,
		IGiKbGelSpreadObj argFocus,
		Collection<IGiKbGelSpreadObj> argDataCollection,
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
		dataTable = new TableView<IGiKbGelSpreadObj>();
		tableColumnGelInstId = new TableColumn<IGiKbGelSpreadObj,Long>( "GEL Instruction Id" );
		tableColumnGelInstId.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGelSpreadObj,Long>,ObservableValue<Long> >() {
			public ObservableValue<Long> call( CellDataFeatures<IGiKbGelSpreadObj, Long> p ) {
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
		tableColumnGelInstId.setCellFactory( new Callback<TableColumn<IGiKbGelSpreadObj,Long>,TableCell<IGiKbGelSpreadObj,Long>>() {
			@Override public TableCell<IGiKbGelSpreadObj,Long> call(
				TableColumn<IGiKbGelSpreadObj,Long> arg)
			{
				return new CFInt64TableCell<IGiKbGelSpreadObj>();
			}
		});
		dataTable.getColumns().add( tableColumnGelInstId );
		tableColumnSourceText = new TableColumn<IGiKbGelSpreadObj,String>( "Gel Source Text" );
		tableColumnSourceText.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGelSpreadObj,String>,ObservableValue<String> >() {
			public ObservableValue<String> call( CellDataFeatures<IGiKbGelSpreadObj, String> p ) {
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
		tableColumnSourceText.setCellFactory( new Callback<TableColumn<IGiKbGelSpreadObj,String>,TableCell<IGiKbGelSpreadObj,String>>() {
			@Override public TableCell<IGiKbGelSpreadObj,String> call(
				TableColumn<IGiKbGelSpreadObj,String> arg)
			{
				return new CFTextTableCell<IGiKbGelSpreadObj>();
			}
		});
		dataTable.getColumns().add( tableColumnSourceText );
		tableColumnIteratorName = new TableColumn<IGiKbGelSpreadObj,String>( "IteratorName" );
		tableColumnIteratorName.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGelSpreadObj,String>,ObservableValue<String> >() {
			public ObservableValue<String> call( CellDataFeatures<IGiKbGelSpreadObj, String> p ) {
				IGiKbGelSpreadObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					String value = obj.getRequiredIteratorName();
					ReadOnlyObjectWrapper<String> observable = new ReadOnlyObjectWrapper<String>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnIteratorName.setCellFactory( new Callback<TableColumn<IGiKbGelSpreadObj,String>,TableCell<IGiKbGelSpreadObj,String>>() {
			@Override public TableCell<IGiKbGelSpreadObj,String> call(
				TableColumn<IGiKbGelSpreadObj,String> arg)
			{
				return new CFStringTableCell<IGiKbGelSpreadObj>();
			}
		});
		dataTable.getColumns().add( tableColumnIteratorName );
		tableColumnExpandBetween = new TableColumn<IGiKbGelSpreadObj,String>( "ExpandBetween" );
		tableColumnExpandBetween.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGelSpreadObj,String>,ObservableValue<String> >() {
			public ObservableValue<String> call( CellDataFeatures<IGiKbGelSpreadObj, String> p ) {
				IGiKbGelSpreadObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					String value = obj.getOptionalExpandBetween();
					ReadOnlyObjectWrapper<String> observable = new ReadOnlyObjectWrapper<String>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnExpandBetween.setCellFactory( new Callback<TableColumn<IGiKbGelSpreadObj,String>,TableCell<IGiKbGelSpreadObj,String>>() {
			@Override public TableCell<IGiKbGelSpreadObj,String> call(
				TableColumn<IGiKbGelSpreadObj,String> arg)
			{
				return new CFStringTableCell<IGiKbGelSpreadObj>();
			}
		});
		dataTable.getColumns().add( tableColumnExpandBetween );
		tableColumnExpandBefore = new TableColumn<IGiKbGelSpreadObj,String>( "ExpandBefore" );
		tableColumnExpandBefore.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGelSpreadObj,String>,ObservableValue<String> >() {
			public ObservableValue<String> call( CellDataFeatures<IGiKbGelSpreadObj, String> p ) {
				IGiKbGelSpreadObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					String value = obj.getOptionalExpandBefore();
					ReadOnlyObjectWrapper<String> observable = new ReadOnlyObjectWrapper<String>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnExpandBefore.setCellFactory( new Callback<TableColumn<IGiKbGelSpreadObj,String>,TableCell<IGiKbGelSpreadObj,String>>() {
			@Override public TableCell<IGiKbGelSpreadObj,String> call(
				TableColumn<IGiKbGelSpreadObj,String> arg)
			{
				return new CFStringTableCell<IGiKbGelSpreadObj>();
			}
		});
		dataTable.getColumns().add( tableColumnExpandBefore );
		tableColumnExpandFirst = new TableColumn<IGiKbGelSpreadObj,String>( "ExpandFirst" );
		tableColumnExpandFirst.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGelSpreadObj,String>,ObservableValue<String> >() {
			public ObservableValue<String> call( CellDataFeatures<IGiKbGelSpreadObj, String> p ) {
				IGiKbGelSpreadObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					String value = obj.getOptionalExpandFirst();
					ReadOnlyObjectWrapper<String> observable = new ReadOnlyObjectWrapper<String>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnExpandFirst.setCellFactory( new Callback<TableColumn<IGiKbGelSpreadObj,String>,TableCell<IGiKbGelSpreadObj,String>>() {
			@Override public TableCell<IGiKbGelSpreadObj,String> call(
				TableColumn<IGiKbGelSpreadObj,String> arg)
			{
				return new CFStringTableCell<IGiKbGelSpreadObj>();
			}
		});
		dataTable.getColumns().add( tableColumnExpandFirst );
		tableColumnExpandEach = new TableColumn<IGiKbGelSpreadObj,String>( "ExpandEach" );
		tableColumnExpandEach.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGelSpreadObj,String>,ObservableValue<String> >() {
			public ObservableValue<String> call( CellDataFeatures<IGiKbGelSpreadObj, String> p ) {
				IGiKbGelSpreadObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					String value = obj.getRequiredExpandEach();
					ReadOnlyObjectWrapper<String> observable = new ReadOnlyObjectWrapper<String>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnExpandEach.setCellFactory( new Callback<TableColumn<IGiKbGelSpreadObj,String>,TableCell<IGiKbGelSpreadObj,String>>() {
			@Override public TableCell<IGiKbGelSpreadObj,String> call(
				TableColumn<IGiKbGelSpreadObj,String> arg)
			{
				return new CFStringTableCell<IGiKbGelSpreadObj>();
			}
		});
		dataTable.getColumns().add( tableColumnExpandEach );
		tableColumnExpandLast = new TableColumn<IGiKbGelSpreadObj,String>( "ExpandLast" );
		tableColumnExpandLast.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGelSpreadObj,String>,ObservableValue<String> >() {
			public ObservableValue<String> call( CellDataFeatures<IGiKbGelSpreadObj, String> p ) {
				IGiKbGelSpreadObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					String value = obj.getOptionalExpandLast();
					ReadOnlyObjectWrapper<String> observable = new ReadOnlyObjectWrapper<String>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnExpandLast.setCellFactory( new Callback<TableColumn<IGiKbGelSpreadObj,String>,TableCell<IGiKbGelSpreadObj,String>>() {
			@Override public TableCell<IGiKbGelSpreadObj,String> call(
				TableColumn<IGiKbGelSpreadObj,String> arg)
			{
				return new CFStringTableCell<IGiKbGelSpreadObj>();
			}
		});
		dataTable.getColumns().add( tableColumnExpandLast );
		tableColumnExpandLone = new TableColumn<IGiKbGelSpreadObj,String>( "ExpandLone" );
		tableColumnExpandLone.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGelSpreadObj,String>,ObservableValue<String> >() {
			public ObservableValue<String> call( CellDataFeatures<IGiKbGelSpreadObj, String> p ) {
				IGiKbGelSpreadObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					String value = obj.getOptionalExpandLone();
					ReadOnlyObjectWrapper<String> observable = new ReadOnlyObjectWrapper<String>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnExpandLone.setCellFactory( new Callback<TableColumn<IGiKbGelSpreadObj,String>,TableCell<IGiKbGelSpreadObj,String>>() {
			@Override public TableCell<IGiKbGelSpreadObj,String> call(
				TableColumn<IGiKbGelSpreadObj,String> arg)
			{
				return new CFStringTableCell<IGiKbGelSpreadObj>();
			}
		});
		dataTable.getColumns().add( tableColumnExpandLone );
		tableColumnExpandEmpty = new TableColumn<IGiKbGelSpreadObj,String>( "ExpandEmpty" );
		tableColumnExpandEmpty.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGelSpreadObj,String>,ObservableValue<String> >() {
			public ObservableValue<String> call( CellDataFeatures<IGiKbGelSpreadObj, String> p ) {
				IGiKbGelSpreadObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					String value = obj.getOptionalExpandEmpty();
					ReadOnlyObjectWrapper<String> observable = new ReadOnlyObjectWrapper<String>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnExpandEmpty.setCellFactory( new Callback<TableColumn<IGiKbGelSpreadObj,String>,TableCell<IGiKbGelSpreadObj,String>>() {
			@Override public TableCell<IGiKbGelSpreadObj,String> call(
				TableColumn<IGiKbGelSpreadObj,String> arg)
			{
				return new CFStringTableCell<IGiKbGelSpreadObj>();
			}
		});
		dataTable.getColumns().add( tableColumnExpandEmpty );
		tableColumnExpandAfter = new TableColumn<IGiKbGelSpreadObj,String>( "ExpandAfter" );
		tableColumnExpandAfter.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGelSpreadObj,String>,ObservableValue<String> >() {
			public ObservableValue<String> call( CellDataFeatures<IGiKbGelSpreadObj, String> p ) {
				IGiKbGelSpreadObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					String value = obj.getOptionalExpandAfter();
					ReadOnlyObjectWrapper<String> observable = new ReadOnlyObjectWrapper<String>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnExpandAfter.setCellFactory( new Callback<TableColumn<IGiKbGelSpreadObj,String>,TableCell<IGiKbGelSpreadObj,String>>() {
			@Override public TableCell<IGiKbGelSpreadObj,String> call(
				TableColumn<IGiKbGelSpreadObj,String> arg)
			{
				return new CFStringTableCell<IGiKbGelSpreadObj>();
			}
		});
		dataTable.getColumns().add( tableColumnExpandAfter );
		tableColumnLookupChainInst = new TableColumn<IGiKbGelSpreadObj, IGiKbGelInstructionObj>( "Chain cached instruction" );
		tableColumnLookupChainInst.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGelSpreadObj,IGiKbGelInstructionObj>,ObservableValue<IGiKbGelInstructionObj> >() {
			public ObservableValue<IGiKbGelInstructionObj> call( CellDataFeatures<IGiKbGelSpreadObj, IGiKbGelInstructionObj> p ) {
				IGiKbGelSpreadObj obj = p.getValue();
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
		tableColumnLookupChainInst.setCellFactory( new Callback<TableColumn<IGiKbGelSpreadObj,IGiKbGelInstructionObj>,TableCell<IGiKbGelSpreadObj,IGiKbGelInstructionObj>>() {
			@Override public TableCell<IGiKbGelSpreadObj,IGiKbGelInstructionObj> call(
				TableColumn<IGiKbGelSpreadObj,IGiKbGelInstructionObj> arg)
			{
				return new CFReferenceTableCell<IGiKbGelSpreadObj,IGiKbGelInstructionObj>();
			}
		});
		dataTable.getColumns().add( tableColumnLookupChainInst );
		dataTable.getSelectionModel().selectedItemProperty().addListener(
			new ChangeListener<IGiKbGelSpreadObj>() {
				@Override public void changed( ObservableValue<? extends IGiKbGelSpreadObj> observable,
					IGiKbGelSpreadObj oldValue,
					IGiKbGelSpreadObj newValue )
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
		if( observableListOfGelSpread != null ) {
			dataTable.setItems( observableListOfGelSpread );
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
		if( ( value == null ) || ( value instanceof IGiKbGelSpreadObj ) ) {
			super.setJavaFXFocus( value );
		}
		else {
			throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
				S_ProcName,
				"value",
				value,
				"IGiKbGelSpreadObj" );
		}
		adjustListButtons();
	}

	public IGiKbGelSpreadObj getJavaFXFocusAsGelSpread() {
		return( (IGiKbGelSpreadObj)getJavaFXFocus() );
	}

	public void setJavaFXFocusAsGelSpread( IGiKbGelSpreadObj value ) {
		setJavaFXFocus( value );
	}

	public class GelSpreadByQualNameComparator
	implements Comparator<IGiKbGelSpreadObj>
	{
		public GelSpreadByQualNameComparator() {
		}

		public int compare( IGiKbGelSpreadObj lhs, IGiKbGelSpreadObj rhs ) {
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

	protected GelSpreadByQualNameComparator compareGelSpreadByQualName = new GelSpreadByQualNameComparator();

	public Collection<IGiKbGelSpreadObj> getJavaFXDataCollection() {
		return( javafxDataCollection );
	}

	public void setJavaFXDataCollection( Collection<IGiKbGelSpreadObj> value ) {
		final String S_ProcName = "setJavaFXDataCollection";
		javafxDataCollection = value;
		observableListOfGelSpread = FXCollections.observableArrayList();
		if( javafxDataCollection != null ) {
				Iterator<IGiKbGelSpreadObj> iter = javafxDataCollection.iterator();
				while( iter.hasNext() ) {
					observableListOfGelSpread.add( iter.next() );
				}
				observableListOfGelSpread.sort( compareGelSpreadByQualName );
		}
		if( dataTable != null ) {
			dataTable.setItems( observableListOfGelSpread );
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
			buttonAddGelSpread = new CFButton();
			buttonAddGelSpread.setMinWidth( 200 );
			buttonAddGelSpread.setText( "Add GelSpread" );
			buttonAddGelSpread.setOnAction( new EventHandler<ActionEvent>() {
				@Override public void handle( ActionEvent e ) {
					final String S_ProcName = "handle";
					try {
						IGiKbSchemaObj schemaObj = (IGiKbSchemaObj)javafxSchema.getSchema();
						IGiKbGelSpreadObj obj = (IGiKbGelSpreadObj)schemaObj.getGelSpreadTableObj().newInstance();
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
						CFBorderPane frame = javafxSchema.getGelSpreadFactory().newAddForm( cfFormManager, obj, getViewEditClosedCallback(), true );
						IGiKbJavaFXGelSpreadPaneCommon jpanelCommon = (IGiKbJavaFXGelSpreadPaneCommon)frame;
						jpanelCommon.setJavaFXFocus( obj );
						jpanelCommon.setPaneMode( CFPane.PaneMode.Add );
						cfFormManager.pushForm( frame );
					}
					catch( Throwable t ) {
						CFConsole.formException( S_FormName, ((CFButton)e.getSource()).getText(), t );
					}
				}
			});
			hboxMenu.getChildren().add( buttonAddGelSpread );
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
						IGiKbGelSpreadObj selectedInstance = getJavaFXFocusAsGelSpread();
						if( selectedInstance != null ) {
							int classCode = selectedInstance.getClassCode();
							IGiKbSchema.ClassMapEntry entry = IGiKbSchema.getClassMapByRuntimeClassCode(classCode);
							int backingClassCode = entry.getBackingClassCode();
							if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelSpread.CLASS_CODE ) {
								CFBorderPane frame = javafxSchema.getGelSpreadFactory().newViewEditForm( cfFormManager, selectedInstance, getViewEditClosedCallback(), false );
								((IGiKbJavaFXGelSpreadPaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else {
								throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
									S_ProcName,
									"selectedInstance",
									selectedInstance,
									"IGiKbGelSpreadObj" );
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
						IGiKbGelSpreadObj selectedInstance = getJavaFXFocusAsGelSpread();
						if( selectedInstance != null ) {
							int classCode = selectedInstance.getClassCode();
							IGiKbSchema.ClassMapEntry entry = IGiKbSchema.getClassMapByRuntimeClassCode(classCode);
							int backingClassCode = entry.getBackingClassCode();
							if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelSpread.CLASS_CODE ) {
								CFBorderPane frame = javafxSchema.getGelSpreadFactory().newViewEditForm( cfFormManager, selectedInstance, getViewEditClosedCallback(), false );
								((IGiKbJavaFXGelSpreadPaneCommon)frame).setPaneMode( CFPane.PaneMode.Edit );
								cfFormManager.pushForm( frame );
							}
							else {
								throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
									S_ProcName,
									"selectedInstance",
									selectedInstance,
									"IGiKbGelSpreadObj" );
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
						IGiKbGelSpreadObj selectedInstance = getJavaFXFocusAsGelSpread();
						if( selectedInstance != null ) {
							int classCode = selectedInstance.getClassCode();
							IGiKbSchema.ClassMapEntry entry = IGiKbSchema.getClassMapByRuntimeClassCode(classCode);
							int backingClassCode = entry.getBackingClassCode();
							if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelSpread.CLASS_CODE ) {
								CFBorderPane frame = javafxSchema.getGelSpreadFactory().newAskDeleteForm( cfFormManager, selectedInstance, getDeleteCallback() );
								((IGiKbJavaFXGelSpreadPaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else {
								throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
									S_ProcName,
									"selectedInstance",
									selectedInstance,
									"IGiKbGelSpreadObj" );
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
		IGiKbGelSpreadObj selectedObj = getJavaFXFocusAsGelSpread();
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
		if( buttonAddGelSpread != null ) {
			buttonAddGelSpread.setDisable( ! allowAdds );
		}

	}
}
