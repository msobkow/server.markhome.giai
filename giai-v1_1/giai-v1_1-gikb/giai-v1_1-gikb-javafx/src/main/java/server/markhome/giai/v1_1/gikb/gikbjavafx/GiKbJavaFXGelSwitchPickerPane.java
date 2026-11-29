// Description: Java 25 JavaFX Picker of Obj Pane implementation for GelSwitch.

/*
 *	server.markhome.giai.GiKb
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	server.markhome.giai.gikb - Guided Intelligence Architecture Implementation v1.1.42 GiKB - Guided Intelligence Knowledge Base
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *	
 *	Licensed under the GNU General Public License, Version 3.0 or later with classpath exception, or under a Commercial License
 *	purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal
 *	requirements for your product and tool development plans, arrange payment using Canadian legal currency transfer facilities,
 *	and receive your customized Commercial License granting permission to extend and enhance the GNU GPL 3.0 or later licensed
 *	code base that comprises the Guided Intelligence Knowledge Base definition and implementation.
 *	
 *	In the event that you purchase a Commercial Development License, your License will be terminated if your organization distributes the application source
 *	code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or if you violate
 *	International or Canadian Legal Restrictions on Software Development and Deployment.
 *	
 *	In the event that you purchase a Commercial Distribution License, your License will be terminated if your oganization is rebranded, merged, or restructured.
 *	
 *	In the event that you purchase a Transferrable Commercial License, your License is only terminated if your organization develops or produces illegal software
 *	tools and technologies according to International Treaty Law, or Laws of the Country of Canada, in accordance with the legal restrictions on Canadian Application
 *	Source Code Development, Deployment, and Distribution.
 *	
 *	Any one of these Licenses comprises your organization's "License". You may not use these files nor derive variations of them except in compliance with the
 *	License or Commercial License applicable to the source code files in question.
 *	
 *	Samples of the Commercial License permission grants are available at the following URL.  You should also have received samples of the commercial licenses with
 *	this module of application code or configuration and driver data.
 *	
 *		https://msobkow.github.io/mark-stephen-sobkows-licenses/
 *		file:sample-giai-v1_1-ethical-development-license.txt
 *		file:sample-giai-v1_1-ethical-deployment-license.txt
 *		file:sample-giai-v1_1-ethical-distribution-license.txt
 *		file:sample-giai-v1_1-transferrable-ethical-license.txt
 *	
 *	but do not actually grant any permissions to your organization as they have not yet been negotiated for, paid for, or delivered to your organization; they are
 *	only examples of what permissions the Commercial Licenses grant.
 *	
 *	You may obtain a copy of the General Public License at:
 *	
 *		http://gnu.org/
 *	
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *	
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen Sobkow
 *	for a commercial license at mark.sobkow@gmail.com.
 *	
 *	SPDX-License-Identifier: GPL-3.0-or-later
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-development-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-deployment-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-distribution-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-transferrable-ethical-license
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
 *	GiKbJavaFXGelSwitchPickerPane JavaFX Pick Obj Pane implementation
 *	for GelSwitch.
 */
public class GiKbJavaFXGelSwitchPickerPane
extends CFBorderPane
implements IGiKbJavaFXGelSwitchPaneList
{
	public static String S_FormName = "Choose GelSwitch";
	protected IGiKbJavaFXSchema javafxSchema = null;
	protected Collection<IGiKbGelSwitchObj> javafxDataCollection = null;
	protected ObservableList<IGiKbGelSwitchObj> observableListOfGelSwitch = null;
	protected TableColumn<IGiKbGelSwitchObj, Long> tableColumnGelInstId = null;
	protected TableColumn<IGiKbGelSwitchObj, String> tableColumnSourceText = null;
	protected TableColumn<IGiKbGelSwitchObj, String> tableColumnValueExpansion = null;
	protected TableColumn<IGiKbGelSwitchObj, String> tableColumnNilExpansion = null;
	protected TableColumn<IGiKbGelSwitchObj, String> tableColumnEmptyExpansion = null;
	protected TableColumn<IGiKbGelSwitchObj, String> tableColumnDefaultExpansion = null;
	protected TableColumn<IGiKbGelSwitchObj, IGiKbGelInstructionObj> tableColumnLookupChainInst = null;
	protected TableView<IGiKbGelSwitchObj> dataTable = null;
	protected CFHBox hboxMenu = null;
	public final String S_ColumnNames[] = { "Name" };
	protected ICFFormManager cfFormManager = null;
	protected IGiKbJavaFXGelSwitchChosen invokeWhenChosen = null;
	protected IGiKbGelCacheObj javafxContainer = null;
	protected CFButton buttonCancel = null;
	protected CFButton buttonChooseNone = null;
	protected CFButton buttonChooseSelected = null;
	protected ScrollPane scrollMenu = null;
	public GiKbJavaFXGelSwitchPickerPane( ICFFormManager formManager,
		IGiKbJavaFXSchema argSchema,
		IGiKbGelSwitchObj argFocus,
		IGiKbGelCacheObj argContainer,
		Collection<IGiKbGelSwitchObj> argDataCollection,
		IGiKbJavaFXGelSwitchChosen whenChosen )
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
		dataTable = new TableView<IGiKbGelSwitchObj>();
		tableColumnGelInstId = new TableColumn<IGiKbGelSwitchObj,Long>( "GEL Instruction Id" );
		tableColumnGelInstId.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGelSwitchObj,Long>,ObservableValue<Long> >() {
			public ObservableValue<Long> call( CellDataFeatures<IGiKbGelSwitchObj, Long> p ) {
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
		tableColumnGelInstId.setCellFactory( new Callback<TableColumn<IGiKbGelSwitchObj,Long>,TableCell<IGiKbGelSwitchObj,Long>>() {
			@Override public TableCell<IGiKbGelSwitchObj,Long> call(
				TableColumn<IGiKbGelSwitchObj,Long> arg)
			{
				return new CFInt64TableCell<IGiKbGelSwitchObj>();
			}
		});
		dataTable.getColumns().add( tableColumnGelInstId );
		tableColumnSourceText = new TableColumn<IGiKbGelSwitchObj,String>( "Gel Source Text" );
		tableColumnSourceText.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGelSwitchObj,String>,ObservableValue<String> >() {
			public ObservableValue<String> call( CellDataFeatures<IGiKbGelSwitchObj, String> p ) {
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
		tableColumnSourceText.setCellFactory( new Callback<TableColumn<IGiKbGelSwitchObj,String>,TableCell<IGiKbGelSwitchObj,String>>() {
			@Override public TableCell<IGiKbGelSwitchObj,String> call(
				TableColumn<IGiKbGelSwitchObj,String> arg)
			{
				return new CFTextTableCell<IGiKbGelSwitchObj>();
			}
		});
		dataTable.getColumns().add( tableColumnSourceText );
		tableColumnValueExpansion = new TableColumn<IGiKbGelSwitchObj,String>( "ValueExpansion" );
		tableColumnValueExpansion.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGelSwitchObj,String>,ObservableValue<String> >() {
			public ObservableValue<String> call( CellDataFeatures<IGiKbGelSwitchObj, String> p ) {
				IGiKbGelSwitchObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					String value = obj.getRequiredValueExpansion();
					ReadOnlyObjectWrapper<String> observable = new ReadOnlyObjectWrapper<String>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnValueExpansion.setCellFactory( new Callback<TableColumn<IGiKbGelSwitchObj,String>,TableCell<IGiKbGelSwitchObj,String>>() {
			@Override public TableCell<IGiKbGelSwitchObj,String> call(
				TableColumn<IGiKbGelSwitchObj,String> arg)
			{
				return new CFStringTableCell<IGiKbGelSwitchObj>();
			}
		});
		dataTable.getColumns().add( tableColumnValueExpansion );
		tableColumnNilExpansion = new TableColumn<IGiKbGelSwitchObj,String>( "NilExpansion" );
		tableColumnNilExpansion.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGelSwitchObj,String>,ObservableValue<String> >() {
			public ObservableValue<String> call( CellDataFeatures<IGiKbGelSwitchObj, String> p ) {
				IGiKbGelSwitchObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					String value = obj.getOptionalNilExpansion();
					ReadOnlyObjectWrapper<String> observable = new ReadOnlyObjectWrapper<String>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnNilExpansion.setCellFactory( new Callback<TableColumn<IGiKbGelSwitchObj,String>,TableCell<IGiKbGelSwitchObj,String>>() {
			@Override public TableCell<IGiKbGelSwitchObj,String> call(
				TableColumn<IGiKbGelSwitchObj,String> arg)
			{
				return new CFStringTableCell<IGiKbGelSwitchObj>();
			}
		});
		dataTable.getColumns().add( tableColumnNilExpansion );
		tableColumnEmptyExpansion = new TableColumn<IGiKbGelSwitchObj,String>( "EmptyExpansion" );
		tableColumnEmptyExpansion.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGelSwitchObj,String>,ObservableValue<String> >() {
			public ObservableValue<String> call( CellDataFeatures<IGiKbGelSwitchObj, String> p ) {
				IGiKbGelSwitchObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					String value = obj.getOptionalEmptyExpansion();
					ReadOnlyObjectWrapper<String> observable = new ReadOnlyObjectWrapper<String>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnEmptyExpansion.setCellFactory( new Callback<TableColumn<IGiKbGelSwitchObj,String>,TableCell<IGiKbGelSwitchObj,String>>() {
			@Override public TableCell<IGiKbGelSwitchObj,String> call(
				TableColumn<IGiKbGelSwitchObj,String> arg)
			{
				return new CFStringTableCell<IGiKbGelSwitchObj>();
			}
		});
		dataTable.getColumns().add( tableColumnEmptyExpansion );
		tableColumnDefaultExpansion = new TableColumn<IGiKbGelSwitchObj,String>( "DefaultExpansion" );
		tableColumnDefaultExpansion.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGelSwitchObj,String>,ObservableValue<String> >() {
			public ObservableValue<String> call( CellDataFeatures<IGiKbGelSwitchObj, String> p ) {
				IGiKbGelSwitchObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					String value = obj.getRequiredDefaultExpansion();
					ReadOnlyObjectWrapper<String> observable = new ReadOnlyObjectWrapper<String>();
					observable.setValue( value );
					return( observable );
				}
			}
		});
		tableColumnDefaultExpansion.setCellFactory( new Callback<TableColumn<IGiKbGelSwitchObj,String>,TableCell<IGiKbGelSwitchObj,String>>() {
			@Override public TableCell<IGiKbGelSwitchObj,String> call(
				TableColumn<IGiKbGelSwitchObj,String> arg)
			{
				return new CFStringTableCell<IGiKbGelSwitchObj>();
			}
		});
		dataTable.getColumns().add( tableColumnDefaultExpansion );
		tableColumnLookupChainInst = new TableColumn<IGiKbGelSwitchObj, IGiKbGelInstructionObj>( "Chain cached instruction" );
		tableColumnLookupChainInst.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGelSwitchObj,IGiKbGelInstructionObj>,ObservableValue<IGiKbGelInstructionObj> >() {
			public ObservableValue<IGiKbGelInstructionObj> call( CellDataFeatures<IGiKbGelSwitchObj, IGiKbGelInstructionObj> p ) {
				IGiKbGelSwitchObj obj = p.getValue();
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
		tableColumnLookupChainInst.setCellFactory( new Callback<TableColumn<IGiKbGelSwitchObj,IGiKbGelInstructionObj>,TableCell<IGiKbGelSwitchObj,IGiKbGelInstructionObj>>() {
			@Override public TableCell<IGiKbGelSwitchObj,IGiKbGelInstructionObj> call(
				TableColumn<IGiKbGelSwitchObj,IGiKbGelInstructionObj> arg)
			{
				return new CFReferenceTableCell<IGiKbGelSwitchObj,IGiKbGelInstructionObj>();
			}
		});
		dataTable.getColumns().add( tableColumnLookupChainInst );
		dataTable.getSelectionModel().selectedItemProperty().addListener(
			new ChangeListener<IGiKbGelSwitchObj>() {
				@Override public void changed( ObservableValue<? extends IGiKbGelSwitchObj> observable,
					IGiKbGelSwitchObj oldValue,
					IGiKbGelSwitchObj newValue )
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
					invokeWhenChosen.choseGelSwitch( null );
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
					IGiKbGelSwitchObj selectedInstance = getJavaFXFocusAsGelSwitch();
					invokeWhenChosen.choseGelSwitch( selectedInstance );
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
		if( ( value == null ) || ( value instanceof IGiKbGelSwitchObj ) ) {
			super.setJavaFXFocus( value );
		}
		else {
			throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
				S_ProcName,
				"value",
				value,
				"IGiKbGelSwitchObj" );
		}
		if( dataTable == null ) {
			return;
		}
	}

	public IGiKbGelSwitchObj getJavaFXFocusAsGelSwitch() {
		return( (IGiKbGelSwitchObj)getJavaFXFocus() );
	}

	public void setJavaFXFocusAsGelSwitch( IGiKbGelSwitchObj value ) {
		setJavaFXFocus( value );
	}

	public class GelSwitchByQualNameComparator
	implements Comparator<IGiKbGelSwitchObj>
	{
		public GelSwitchByQualNameComparator() {
		}

		public int compare( IGiKbGelSwitchObj lhs, IGiKbGelSwitchObj rhs ) {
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

	protected GelSwitchByQualNameComparator compareGelSwitchByQualName = new GelSwitchByQualNameComparator();

	public Collection<IGiKbGelSwitchObj> getJavaFXDataCollection() {
		return( javafxDataCollection );
	}

	public void setJavaFXDataCollection( Collection<IGiKbGelSwitchObj> value ) {
		final String S_ProcName = "setJavaFXDataCollection";
		javafxDataCollection = value;
		observableListOfGelSwitch = FXCollections.observableArrayList();
		if( javafxDataCollection != null ) {
				Iterator<IGiKbGelSwitchObj> iter = javafxDataCollection.iterator();
				while( iter.hasNext() ) {
					observableListOfGelSwitch.add( iter.next() );
				}
				observableListOfGelSwitch.sort( compareGelSwitchByQualName );
		}
		if( dataTable != null ) {
			dataTable.setItems( observableListOfGelSwitch );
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
		IGiKbGelSwitchObj selectedObj = getJavaFXFocusAsGelSwitch();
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

