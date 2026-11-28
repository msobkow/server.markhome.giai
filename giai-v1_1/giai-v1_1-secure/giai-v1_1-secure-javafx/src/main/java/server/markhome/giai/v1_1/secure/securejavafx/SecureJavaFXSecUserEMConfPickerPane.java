// Description: Java 25 JavaFX Picker of Obj Pane implementation for SecUserEMConf.

/*
 *	server.markhome.giai.Secure
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation 1.1 Secure - Security Services
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow mark.sobkow@gmail.com
 *	
 *	These files are part of Guided Intelligence Architecture Implementation Security Services.
 *	
 *	Licensed under the Apache License, Version 2.0 (the "License"); you may not use this
 *	file except in compliance with the License.  You may obtain a copy of the License at
 *	
 *	http://www.apache.org/licenses/LICENSE-2.0
 *	
 *	Yorkton Code Fractal Security Services is distributed in the hope that it will be useful,
 *	but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY
 *	or FITNESS FOR A PARTICULAR PURPOSE express or implied unless required by
 *	Canadian Software Standards or International Law or Treaties.
 *	
 *	See the License for the specific language governing permissions and limitations under
 *	the License.
 *	
 */

package server.markhome.giai.v1_1.secure.securejavafx;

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
import server.markhome.giai.v1_1.secure.secure.*;
import server.markhome.giai.v1_1.secure.secureobj.*;

/**
 *	SecureJavaFXSecUserEMConfPickerPane JavaFX Pick Obj Pane implementation
 *	for SecUserEMConf.
 */
public class SecureJavaFXSecUserEMConfPickerPane
extends CFBorderPane
implements ISecureJavaFXSecUserEMConfPaneList
{
	public static String S_FormName = "Choose Email confirmation";
	protected ISecureJavaFXSchema javafxSchema = null;
	protected Collection<ISecureSecUserEMConfObj> javafxDataCollection = null;
	protected ObservableList<ISecureSecUserEMConfObj> observableListOfSecUserEMConf = null;
	protected TableColumn<ISecureSecUserEMConfObj, String> tableColumnConfirmEMailAddr = null;
	protected TableColumn<ISecureSecUserEMConfObj, LocalDateTime> tableColumnEMailSentStamp = null;
	protected TableColumn<ISecureSecUserEMConfObj, ICFUuid6> tableColumnEMConfirmationUuid6 = null;
	protected TableColumn<ISecureSecUserEMConfObj, Boolean> tableColumnNewAccount = null;
	protected TableView<ISecureSecUserEMConfObj> dataTable = null;
	protected CFHBox hboxMenu = null;
	public final String S_ColumnNames[] = { "Name" };
	protected ICFFormManager cfFormManager = null;
	protected ISecureJavaFXSecUserEMConfChosen invokeWhenChosen = null;
	protected ISecureSecUserObj javafxContainer = null;
	protected CFButton buttonCancel = null;
	protected CFButton buttonChooseNone = null;
	protected CFButton buttonChooseSelected = null;
	protected ScrollPane scrollMenu = null;
	public SecureJavaFXSecUserEMConfPickerPane( ICFFormManager formManager,
		ISecureJavaFXSchema argSchema,
		ISecureSecUserEMConfObj argFocus,
		ISecureSecUserObj argContainer,
		Collection<ISecureSecUserEMConfObj> argDataCollection,
		ISecureJavaFXSecUserEMConfChosen whenChosen )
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
		dataTable = new TableView<ISecureSecUserEMConfObj>();
		tableColumnConfirmEMailAddr = new TableColumn<ISecureSecUserEMConfObj,String>( "Confirm EMail Address" );
		tableColumnConfirmEMailAddr.setCellValueFactory( new Callback<CellDataFeatures<ISecureSecUserEMConfObj,String>,ObservableValue<String> >() {
			public ObservableValue<String> call( CellDataFeatures<ISecureSecUserEMConfObj, String> p ) {
				ISecureSecUserEMConfObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					String value = obj.getRequiredConfirmEMailAddr();
					ReadOnlyObjectWrapper<String> observable = new ReadOnlyObjectWrapper<String>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnConfirmEMailAddr.setCellFactory( new Callback<TableColumn<ISecureSecUserEMConfObj,String>,TableCell<ISecureSecUserEMConfObj,String>>() {
			@Override public TableCell<ISecureSecUserEMConfObj,String> call(
				TableColumn<ISecureSecUserEMConfObj,String> arg)
			{
				return new CFStringTableCell<ISecureSecUserEMConfObj>();
			}
		});
		dataTable.getColumns().add( tableColumnConfirmEMailAddr );
		tableColumnEMailSentStamp = new TableColumn<ISecureSecUserEMConfObj,LocalDateTime>( "Confirmation EMail Sent At" );
		tableColumnEMailSentStamp.setCellValueFactory( new Callback<CellDataFeatures<ISecureSecUserEMConfObj,LocalDateTime>,ObservableValue<LocalDateTime> >() {
			public ObservableValue<LocalDateTime> call( CellDataFeatures<ISecureSecUserEMConfObj, LocalDateTime> p ) {
				ISecureSecUserEMConfObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					LocalDateTime value = obj.getRequiredEMailSentStamp();
					ReadOnlyObjectWrapper<LocalDateTime> observable = new ReadOnlyObjectWrapper<LocalDateTime>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnEMailSentStamp.setCellFactory( new Callback<TableColumn<ISecureSecUserEMConfObj,LocalDateTime>,TableCell<ISecureSecUserEMConfObj,LocalDateTime>>() {
			@Override public TableCell<ISecureSecUserEMConfObj,LocalDateTime> call(
				TableColumn<ISecureSecUserEMConfObj,LocalDateTime> arg)
			{
				return new CFTimestampTableCell<ISecureSecUserEMConfObj>();
			}
		});
		dataTable.getColumns().add( tableColumnEMailSentStamp );
		tableColumnEMConfirmationUuid6 = new TableColumn<ISecureSecUserEMConfObj,ICFUuid6>( "EMail Confirmation UUID6" );
		tableColumnEMConfirmationUuid6.setCellValueFactory( new Callback<CellDataFeatures<ISecureSecUserEMConfObj,ICFUuid6>,ObservableValue<ICFUuid6> >() {
			public ObservableValue<ICFUuid6> call( CellDataFeatures<ISecureSecUserEMConfObj, ICFUuid6> p ) {
				ISecureSecUserEMConfObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					ICFUuid6 value = obj.getRequiredEMConfirmationUuid6();
					ReadOnlyObjectWrapper<ICFUuid6> observable = new ReadOnlyObjectWrapper<ICFUuid6>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnEMConfirmationUuid6.setCellFactory( new Callback<TableColumn<ISecureSecUserEMConfObj,ICFUuid6>,TableCell<ISecureSecUserEMConfObj,ICFUuid6>>() {
			@Override public TableCell<ISecureSecUserEMConfObj,ICFUuid6> call(
				TableColumn<ISecureSecUserEMConfObj,ICFUuid6> arg)
			{
				return new CFUuid6TableCell<ISecureSecUserEMConfObj>();
			}
		});
		dataTable.getColumns().add( tableColumnEMConfirmationUuid6 );
		tableColumnNewAccount = new TableColumn<ISecureSecUserEMConfObj,Boolean>( "Confirmation email is for new account?" );
		tableColumnNewAccount.setCellValueFactory( new Callback<CellDataFeatures<ISecureSecUserEMConfObj,Boolean>,ObservableValue<Boolean> >() {
			public ObservableValue<Boolean> call( CellDataFeatures<ISecureSecUserEMConfObj, Boolean> p ) {
				ISecureSecUserEMConfObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					boolean value = obj.getRequiredNewAccount();
					Boolean wrapped = Boolean.valueOf( value );
					ReadOnlyObjectWrapper<Boolean> observable = new ReadOnlyObjectWrapper<Boolean>();
					observable.setValue( wrapped );
					return( observable );
				}
			}
		});
		tableColumnNewAccount.setCellFactory( new Callback<TableColumn<ISecureSecUserEMConfObj,Boolean>,TableCell<ISecureSecUserEMConfObj,Boolean>>() {
			@Override public TableCell<ISecureSecUserEMConfObj,Boolean> call(
				TableColumn<ISecureSecUserEMConfObj,Boolean> arg)
			{
				return new CFBoolTableCell<ISecureSecUserEMConfObj>();
			}
		});
		dataTable.getColumns().add( tableColumnNewAccount );
		dataTable.getSelectionModel().selectedItemProperty().addListener(
			new ChangeListener<ISecureSecUserEMConfObj>() {
				@Override public void changed( ObservableValue<? extends ISecureSecUserEMConfObj> observable,
					ISecureSecUserEMConfObj oldValue,
					ISecureSecUserEMConfObj newValue )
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
					ISecureSchemaObj schemaObj = (ISecureSchemaObj)javafxSchema.getSchema();
					if( schemaObj == null ) {
						throw IYCFNullArgumentException.getService().getInstance( getClass(),
							S_ProcName,
							0,
							"schemaObj" );
					}
					invokeWhenChosen.choseSecUserEMConf( null );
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
					ISecureSchemaObj schemaObj = (ISecureSchemaObj)javafxSchema.getSchema();
					if( schemaObj == null ) {
						throw IYCFNullArgumentException.getService().getInstance( getClass(),
							S_ProcName,
							0,
							"schemaObj" );
					}
					ISecureSecUserEMConfObj selectedInstance = getJavaFXFocusAsSecUserEMConf();
					invokeWhenChosen.choseSecUserEMConf( selectedInstance );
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

	public ISecureJavaFXSchema getJavaFXSchema() {
		return( javafxSchema );
	}

	public void setJavaFXFocus( ICFLibAnyObj value ) {
		final String S_ProcName = "setJavaFXFocus";
		if( ( value == null ) || ( value instanceof ISecureSecUserEMConfObj ) ) {
			super.setJavaFXFocus( value );
		}
		else {
			throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
				S_ProcName,
				"value",
				value,
				"ISecureSecUserEMConfObj" );
		}
		if( dataTable == null ) {
			return;
		}
	}

	public ISecureSecUserEMConfObj getJavaFXFocusAsSecUserEMConf() {
		return( (ISecureSecUserEMConfObj)getJavaFXFocus() );
	}

	public void setJavaFXFocusAsSecUserEMConf( ISecureSecUserEMConfObj value ) {
		setJavaFXFocus( value );
	}

	public class SecUserEMConfByQualNameComparator
	implements Comparator<ISecureSecUserEMConfObj>
	{
		public SecUserEMConfByQualNameComparator() {
		}

		public int compare( ISecureSecUserEMConfObj lhs, ISecureSecUserEMConfObj rhs ) {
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

	protected SecUserEMConfByQualNameComparator compareSecUserEMConfByQualName = new SecUserEMConfByQualNameComparator();

	public Collection<ISecureSecUserEMConfObj> getJavaFXDataCollection() {
		return( javafxDataCollection );
	}

	public void setJavaFXDataCollection( Collection<ISecureSecUserEMConfObj> value ) {
		final String S_ProcName = "setJavaFXDataCollection";
		javafxDataCollection = value;
		observableListOfSecUserEMConf = FXCollections.observableArrayList();
		if( javafxDataCollection != null ) {
				Iterator<ISecureSecUserEMConfObj> iter = javafxDataCollection.iterator();
				while( iter.hasNext() ) {
					observableListOfSecUserEMConf.add( iter.next() );
				}
				observableListOfSecUserEMConf.sort( compareSecUserEMConfByQualName );
		}
		if( dataTable != null ) {
			dataTable.setItems( observableListOfSecUserEMConf );
			// Hack from stackoverflow to fix JavaFX TableView refresh issue
			((TableColumn)dataTable.getColumns().get(0)).setVisible( false );
			((TableColumn)dataTable.getColumns().get(0)).setVisible( true );
		}
	}

	public ISecureSecUserObj getJavaFXContainer() {
		return( javafxContainer );
	}

	public void setJavaFXContainer( ISecureSecUserObj value ) {
		javafxContainer = value;
	}

	public void adjustListButtons() {
		boolean enableState;
		ISecureSecUserEMConfObj selectedObj = getJavaFXFocusAsSecUserEMConf();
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

