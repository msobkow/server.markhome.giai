// Description: Java 25 JavaFX List of Obj Pane implementation for GelCall.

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
 *	GiKbJavaFXGelCallListPane JavaFX List of Obj Pane implementation
 *	for GelCall.
 */
public class GiKbJavaFXGelCallListPane
extends CFBorderPane
implements IGiKbJavaFXGelCallPaneList
{
	public static String S_FormName = "List GelCall";
	protected IGiKbJavaFXSchema javafxSchema = null;
	protected Collection<IGiKbGelCallObj> javafxDataCollection = null;
	protected ObservableList<IGiKbGelCallObj> observableListOfGelCall = null;
	protected ScrollPane scrollMenu = null;
	protected CFHBox hboxMenu = null;
	protected CFButton buttonAddGelCall = null;
	protected CFButton buttonViewSelected = null;
	protected CFButton buttonEditSelected = null;
	protected CFButton buttonDeleteSelected = null;
	protected TableView<IGiKbGelCallObj> dataTable = null;
	protected TableColumn<IGiKbGelCallObj, Long> tableColumnGelInstId = null;
	protected TableColumn<IGiKbGelCallObj, String> tableColumnSourceText = null;
	protected TableColumn<IGiKbGelCallObj, IGiKbGelSequenceObj> tableColumnParentSeqInst = null;
	protected TableColumn<IGiKbGelCallObj, IGiKbGelInstructionObj> tableColumnLookupChainInst = null;
	protected TableColumn<IGiKbGelCallObj, IGiKbGelInstructionObj> tableColumnLookupCallInst = null;
	protected TableColumn<IGiKbGelCallObj, IGiKbGelCallObj> tableColumnLookupPrevInst = null;
	protected TableColumn<IGiKbGelCallObj, IGiKbGelCallObj> tableColumnLookupNextInst = null;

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


	public GiKbJavaFXGelCallListPane( ICFFormManager formManager,
		IGiKbJavaFXSchema argSchema,
		IGiKbGelCacheObj argContainer,
		IGiKbGelCallObj argFocus,
		Collection<IGiKbGelCallObj> argDataCollection,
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
		dataTable = new TableView<IGiKbGelCallObj>();
		tableColumnGelInstId = new TableColumn<IGiKbGelCallObj,Long>( "GEL Instruction Id" );
		tableColumnGelInstId.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGelCallObj,Long>,ObservableValue<Long> >() {
			public ObservableValue<Long> call( CellDataFeatures<IGiKbGelCallObj, Long> p ) {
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
		tableColumnGelInstId.setCellFactory( new Callback<TableColumn<IGiKbGelCallObj,Long>,TableCell<IGiKbGelCallObj,Long>>() {
			@Override public TableCell<IGiKbGelCallObj,Long> call(
				TableColumn<IGiKbGelCallObj,Long> arg)
			{
				return new CFInt64TableCell<IGiKbGelCallObj>();
			}
		});
		dataTable.getColumns().add( tableColumnGelInstId );
		tableColumnSourceText = new TableColumn<IGiKbGelCallObj,String>( "Gel Source Text" );
		tableColumnSourceText.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGelCallObj,String>,ObservableValue<String> >() {
			public ObservableValue<String> call( CellDataFeatures<IGiKbGelCallObj, String> p ) {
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
		tableColumnSourceText.setCellFactory( new Callback<TableColumn<IGiKbGelCallObj,String>,TableCell<IGiKbGelCallObj,String>>() {
			@Override public TableCell<IGiKbGelCallObj,String> call(
				TableColumn<IGiKbGelCallObj,String> arg)
			{
				return new CFTextTableCell<IGiKbGelCallObj>();
			}
		});
		dataTable.getColumns().add( tableColumnSourceText );
		tableColumnParentSeqInst = new TableColumn<IGiKbGelCallObj, IGiKbGelSequenceObj>( "Parent Sequence Instruction" );
		tableColumnParentSeqInst.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGelCallObj,IGiKbGelSequenceObj>,ObservableValue<IGiKbGelSequenceObj> >() {
			public ObservableValue<IGiKbGelSequenceObj> call( CellDataFeatures<IGiKbGelCallObj, IGiKbGelSequenceObj> p ) {
				IGiKbGelCallObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					IGiKbGelSequenceObj ref = obj.getOptionalParentSeqInst();
					ReadOnlyObjectWrapper<IGiKbGelSequenceObj> observable = new ReadOnlyObjectWrapper<IGiKbGelSequenceObj>();
					observable.setValue( ref );
					return( observable );
				}
			}
		});
		tableColumnParentSeqInst.setCellFactory( new Callback<TableColumn<IGiKbGelCallObj,IGiKbGelSequenceObj>,TableCell<IGiKbGelCallObj,IGiKbGelSequenceObj>>() {
			@Override public TableCell<IGiKbGelCallObj,IGiKbGelSequenceObj> call(
				TableColumn<IGiKbGelCallObj,IGiKbGelSequenceObj> arg)
			{
				return new CFReferenceTableCell<IGiKbGelCallObj,IGiKbGelSequenceObj>();
			}
		});
		dataTable.getColumns().add( tableColumnParentSeqInst );
		tableColumnLookupChainInst = new TableColumn<IGiKbGelCallObj, IGiKbGelInstructionObj>( "Chain cached instruction" );
		tableColumnLookupChainInst.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGelCallObj,IGiKbGelInstructionObj>,ObservableValue<IGiKbGelInstructionObj> >() {
			public ObservableValue<IGiKbGelInstructionObj> call( CellDataFeatures<IGiKbGelCallObj, IGiKbGelInstructionObj> p ) {
				IGiKbGelCallObj obj = p.getValue();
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
		tableColumnLookupChainInst.setCellFactory( new Callback<TableColumn<IGiKbGelCallObj,IGiKbGelInstructionObj>,TableCell<IGiKbGelCallObj,IGiKbGelInstructionObj>>() {
			@Override public TableCell<IGiKbGelCallObj,IGiKbGelInstructionObj> call(
				TableColumn<IGiKbGelCallObj,IGiKbGelInstructionObj> arg)
			{
				return new CFReferenceTableCell<IGiKbGelCallObj,IGiKbGelInstructionObj>();
			}
		});
		dataTable.getColumns().add( tableColumnLookupChainInst );
		tableColumnLookupCallInst = new TableColumn<IGiKbGelCallObj, IGiKbGelInstructionObj>( "Call cached instruction" );
		tableColumnLookupCallInst.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGelCallObj,IGiKbGelInstructionObj>,ObservableValue<IGiKbGelInstructionObj> >() {
			public ObservableValue<IGiKbGelInstructionObj> call( CellDataFeatures<IGiKbGelCallObj, IGiKbGelInstructionObj> p ) {
				IGiKbGelCallObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					IGiKbGelInstructionObj ref = obj.getOptionalLookupCallInst();
					ReadOnlyObjectWrapper<IGiKbGelInstructionObj> observable = new ReadOnlyObjectWrapper<IGiKbGelInstructionObj>();
					observable.setValue( ref );
					return( observable );
				}
			}
		});
		tableColumnLookupCallInst.setCellFactory( new Callback<TableColumn<IGiKbGelCallObj,IGiKbGelInstructionObj>,TableCell<IGiKbGelCallObj,IGiKbGelInstructionObj>>() {
			@Override public TableCell<IGiKbGelCallObj,IGiKbGelInstructionObj> call(
				TableColumn<IGiKbGelCallObj,IGiKbGelInstructionObj> arg)
			{
				return new CFReferenceTableCell<IGiKbGelCallObj,IGiKbGelInstructionObj>();
			}
		});
		dataTable.getColumns().add( tableColumnLookupCallInst );
		tableColumnLookupPrevInst = new TableColumn<IGiKbGelCallObj, IGiKbGelCallObj>( "Prev call instruction" );
		tableColumnLookupPrevInst.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGelCallObj,IGiKbGelCallObj>,ObservableValue<IGiKbGelCallObj> >() {
			public ObservableValue<IGiKbGelCallObj> call( CellDataFeatures<IGiKbGelCallObj, IGiKbGelCallObj> p ) {
				IGiKbGelCallObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					IGiKbGelCallObj ref = obj.getOptionalLookupPrevInst();
					ReadOnlyObjectWrapper<IGiKbGelCallObj> observable = new ReadOnlyObjectWrapper<IGiKbGelCallObj>();
					observable.setValue( ref );
					return( observable );
				}
			}
		});
		tableColumnLookupPrevInst.setCellFactory( new Callback<TableColumn<IGiKbGelCallObj,IGiKbGelCallObj>,TableCell<IGiKbGelCallObj,IGiKbGelCallObj>>() {
			@Override public TableCell<IGiKbGelCallObj,IGiKbGelCallObj> call(
				TableColumn<IGiKbGelCallObj,IGiKbGelCallObj> arg)
			{
				return new CFReferenceTableCell<IGiKbGelCallObj,IGiKbGelCallObj>();
			}
		});
		dataTable.getColumns().add( tableColumnLookupPrevInst );
		tableColumnLookupNextInst = new TableColumn<IGiKbGelCallObj, IGiKbGelCallObj>( "Next call instruction" );
		tableColumnLookupNextInst.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGelCallObj,IGiKbGelCallObj>,ObservableValue<IGiKbGelCallObj> >() {
			public ObservableValue<IGiKbGelCallObj> call( CellDataFeatures<IGiKbGelCallObj, IGiKbGelCallObj> p ) {
				IGiKbGelCallObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					IGiKbGelCallObj ref = obj.getOptionalLookupNextInst();
					ReadOnlyObjectWrapper<IGiKbGelCallObj> observable = new ReadOnlyObjectWrapper<IGiKbGelCallObj>();
					observable.setValue( ref );
					return( observable );
				}
			}
		});
		tableColumnLookupNextInst.setCellFactory( new Callback<TableColumn<IGiKbGelCallObj,IGiKbGelCallObj>,TableCell<IGiKbGelCallObj,IGiKbGelCallObj>>() {
			@Override public TableCell<IGiKbGelCallObj,IGiKbGelCallObj> call(
				TableColumn<IGiKbGelCallObj,IGiKbGelCallObj> arg)
			{
				return new CFReferenceTableCell<IGiKbGelCallObj,IGiKbGelCallObj>();
			}
		});
		dataTable.getColumns().add( tableColumnLookupNextInst );
		dataTable.getSelectionModel().selectedItemProperty().addListener(
			new ChangeListener<IGiKbGelCallObj>() {
				@Override public void changed( ObservableValue<? extends IGiKbGelCallObj> observable,
					IGiKbGelCallObj oldValue,
					IGiKbGelCallObj newValue )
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
		if( observableListOfGelCall != null ) {
			dataTable.setItems( observableListOfGelCall );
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
		if( ( value == null ) || ( value instanceof IGiKbGelCallObj ) ) {
			super.setJavaFXFocus( value );
		}
		else {
			throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
				S_ProcName,
				"value",
				value,
				"IGiKbGelCallObj" );
		}
		adjustListButtons();
	}

	public IGiKbGelCallObj getJavaFXFocusAsGelCall() {
		return( (IGiKbGelCallObj)getJavaFXFocus() );
	}

	public void setJavaFXFocusAsGelCall( IGiKbGelCallObj value ) {
		setJavaFXFocus( value );
	}

	public class GelCallByQualNameComparator
	implements Comparator<IGiKbGelCallObj>
	{
		public GelCallByQualNameComparator() {
		}

		public int compare( IGiKbGelCallObj lhs, IGiKbGelCallObj rhs ) {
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

	protected GelCallByQualNameComparator compareGelCallByQualName = new GelCallByQualNameComparator();

	public Collection<IGiKbGelCallObj> getJavaFXDataCollection() {
		return( javafxDataCollection );
	}

	public void setJavaFXDataCollection( Collection<IGiKbGelCallObj> value ) {
		final String S_ProcName = "setJavaFXDataCollection";
		javafxDataCollection = value;
		observableListOfGelCall = FXCollections.observableArrayList();
		if( javafxDataCollection != null ) {
				Iterator<IGiKbGelCallObj> iter = javafxDataCollection.iterator();
				while( iter.hasNext() ) {
					observableListOfGelCall.add( iter.next() );
				}
				observableListOfGelCall.sort( compareGelCallByQualName );
		}
		if( dataTable != null ) {
			dataTable.setItems( observableListOfGelCall );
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
			buttonAddGelCall = new CFButton();
			buttonAddGelCall.setMinWidth( 200 );
			buttonAddGelCall.setText( "Add GelCall" );
			buttonAddGelCall.setOnAction( new EventHandler<ActionEvent>() {
				@Override public void handle( ActionEvent e ) {
					final String S_ProcName = "handle";
					try {
						IGiKbSchemaObj schemaObj = (IGiKbSchemaObj)javafxSchema.getSchema();
						IGiKbGelCallObj obj = (IGiKbGelCallObj)schemaObj.getGelCallTableObj().newInstance();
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
						CFBorderPane frame = javafxSchema.getGelCallFactory().newAddForm( cfFormManager, obj, getViewEditClosedCallback(), true );
						IGiKbJavaFXGelCallPaneCommon jpanelCommon = (IGiKbJavaFXGelCallPaneCommon)frame;
						jpanelCommon.setJavaFXFocus( obj );
						jpanelCommon.setPaneMode( CFPane.PaneMode.Add );
						cfFormManager.pushForm( frame );
					}
					catch( Throwable t ) {
						CFConsole.formException( S_FormName, ((CFButton)e.getSource()).getText(), t );
					}
				}
			});
			hboxMenu.getChildren().add( buttonAddGelCall );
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
						IGiKbGelCallObj selectedInstance = getJavaFXFocusAsGelCall();
						if( selectedInstance != null ) {
							int classCode = selectedInstance.getClassCode();
							IGiKbSchema.ClassMapEntry entry = IGiKbSchema.getClassMapByRuntimeClassCode(classCode);
							int backingClassCode = entry.getBackingClassCode();
							if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelCall.CLASS_CODE ) {
								CFBorderPane frame = javafxSchema.getGelCallFactory().newViewEditForm( cfFormManager, selectedInstance, getViewEditClosedCallback(), false );
								((IGiKbJavaFXGelCallPaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else {
								throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
									S_ProcName,
									"selectedInstance",
									selectedInstance,
									"IGiKbGelCallObj" );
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
						IGiKbGelCallObj selectedInstance = getJavaFXFocusAsGelCall();
						if( selectedInstance != null ) {
							int classCode = selectedInstance.getClassCode();
							IGiKbSchema.ClassMapEntry entry = IGiKbSchema.getClassMapByRuntimeClassCode(classCode);
							int backingClassCode = entry.getBackingClassCode();
							if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelCall.CLASS_CODE ) {
								CFBorderPane frame = javafxSchema.getGelCallFactory().newViewEditForm( cfFormManager, selectedInstance, getViewEditClosedCallback(), false );
								((IGiKbJavaFXGelCallPaneCommon)frame).setPaneMode( CFPane.PaneMode.Edit );
								cfFormManager.pushForm( frame );
							}
							else {
								throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
									S_ProcName,
									"selectedInstance",
									selectedInstance,
									"IGiKbGelCallObj" );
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
						IGiKbGelCallObj selectedInstance = getJavaFXFocusAsGelCall();
						if( selectedInstance != null ) {
							int classCode = selectedInstance.getClassCode();
							IGiKbSchema.ClassMapEntry entry = IGiKbSchema.getClassMapByRuntimeClassCode(classCode);
							int backingClassCode = entry.getBackingClassCode();
							if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGelCall.CLASS_CODE ) {
								CFBorderPane frame = javafxSchema.getGelCallFactory().newAskDeleteForm( cfFormManager, selectedInstance, getDeleteCallback() );
								((IGiKbJavaFXGelCallPaneCommon)frame).setPaneMode( CFPane.PaneMode.View );
								cfFormManager.pushForm( frame );
							}
							else {
								throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
									S_ProcName,
									"selectedInstance",
									selectedInstance,
									"IGiKbGelCallObj" );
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
		IGiKbGelCallObj selectedObj = getJavaFXFocusAsGelCall();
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
		if( buttonAddGelCall != null ) {
			buttonAddGelCall.setDisable( ! allowAdds );
		}

	}
}
