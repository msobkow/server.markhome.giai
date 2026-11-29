// Description: Java 25 JavaFX Picker of Obj Pane implementation for GelExecutable.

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
 *	GiKbJavaFXGelExecutablePickerPane JavaFX Pick Obj Pane implementation
 *	for GelExecutable.
 */
public class GiKbJavaFXGelExecutablePickerPane
extends CFBorderPane
implements IGiKbJavaFXGelExecutablePaneList
{
	public static String S_FormName = "Choose GelExecutable";
	protected IGiKbJavaFXSchema javafxSchema = null;
	protected Collection<IGiKbGelExecutableObj> javafxDataCollection = null;
	protected ObservableList<IGiKbGelExecutableObj> observableListOfGelExecutable = null;
	protected TableColumn<IGiKbGelExecutableObj, Long> tableColumnGelInstId = null;
	protected TableColumn<IGiKbGelExecutableObj, String> tableColumnSourceText = null;
	protected TableColumn<IGiKbGelExecutableObj, Long> tableColumnGenItemId = null;
	protected TableColumn<IGiKbGelExecutableObj, IGiKbGelInstructionObj> tableColumnLookupChainInst = null;
	protected TableColumn<IGiKbGelExecutableObj, IGiKbGelCallObj> tableColumnLookupFirstInst = null;
	protected TableColumn<IGiKbGelExecutableObj, IGiKbGelCallObj> tableColumnLookupLastInst = null;
	protected TableView<IGiKbGelExecutableObj> dataTable = null;
	protected CFHBox hboxMenu = null;
	public final String S_ColumnNames[] = { "Name" };
	protected ICFFormManager cfFormManager = null;
	protected IGiKbJavaFXGelExecutableChosen invokeWhenChosen = null;
	protected IGiKbGelCacheObj javafxContainer = null;
	protected CFButton buttonCancel = null;
	protected CFButton buttonChooseNone = null;
	protected CFButton buttonChooseSelected = null;
	protected ScrollPane scrollMenu = null;
	public GiKbJavaFXGelExecutablePickerPane( ICFFormManager formManager,
		IGiKbJavaFXSchema argSchema,
		IGiKbGelExecutableObj argFocus,
		IGiKbGelCacheObj argContainer,
		Collection<IGiKbGelExecutableObj> argDataCollection,
		IGiKbJavaFXGelExecutableChosen whenChosen )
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
		dataTable = new TableView<IGiKbGelExecutableObj>();
		tableColumnGelInstId = new TableColumn<IGiKbGelExecutableObj,Long>( "GEL Instruction Id" );
		tableColumnGelInstId.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGelExecutableObj,Long>,ObservableValue<Long> >() {
			public ObservableValue<Long> call( CellDataFeatures<IGiKbGelExecutableObj, Long> p ) {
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
		tableColumnGelInstId.setCellFactory( new Callback<TableColumn<IGiKbGelExecutableObj,Long>,TableCell<IGiKbGelExecutableObj,Long>>() {
			@Override public TableCell<IGiKbGelExecutableObj,Long> call(
				TableColumn<IGiKbGelExecutableObj,Long> arg)
			{
				return new CFInt64TableCell<IGiKbGelExecutableObj>();
			}
		});
		dataTable.getColumns().add( tableColumnGelInstId );
		tableColumnSourceText = new TableColumn<IGiKbGelExecutableObj,String>( "Gel Source Text" );
		tableColumnSourceText.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGelExecutableObj,String>,ObservableValue<String> >() {
			public ObservableValue<String> call( CellDataFeatures<IGiKbGelExecutableObj, String> p ) {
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
		tableColumnSourceText.setCellFactory( new Callback<TableColumn<IGiKbGelExecutableObj,String>,TableCell<IGiKbGelExecutableObj,String>>() {
			@Override public TableCell<IGiKbGelExecutableObj,String> call(
				TableColumn<IGiKbGelExecutableObj,String> arg)
			{
				return new CFTextTableCell<IGiKbGelExecutableObj>();
			}
		});
		dataTable.getColumns().add( tableColumnSourceText );
		tableColumnGenItemId = new TableColumn<IGiKbGelExecutableObj,Long>( "Source Generation Item Id" );
		tableColumnGenItemId.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGelExecutableObj,Long>,ObservableValue<Long> >() {
			public ObservableValue<Long> call( CellDataFeatures<IGiKbGelExecutableObj, Long> p ) {
				IGiKbGelExecutableObj obj = p.getValue();
				if( obj == null ) {
					return( null );
				}
				else {
					long value = obj.getRequiredGenItemId();
					Long wrapped = Long.valueOf( value );
					ReadOnlyObjectWrapper<Long> observable = new ReadOnlyObjectWrapper<Long>();
					observable.setValue( wrapped );
					return( observable );
				}
			}
		});
		tableColumnGenItemId.setCellFactory( new Callback<TableColumn<IGiKbGelExecutableObj,Long>,TableCell<IGiKbGelExecutableObj,Long>>() {
			@Override public TableCell<IGiKbGelExecutableObj,Long> call(
				TableColumn<IGiKbGelExecutableObj,Long> arg)
			{
				return new CFInt64TableCell<IGiKbGelExecutableObj>();
			}
		});
		dataTable.getColumns().add( tableColumnGenItemId );
		tableColumnLookupChainInst = new TableColumn<IGiKbGelExecutableObj, IGiKbGelInstructionObj>( "Chain cached instruction" );
		tableColumnLookupChainInst.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGelExecutableObj,IGiKbGelInstructionObj>,ObservableValue<IGiKbGelInstructionObj> >() {
			public ObservableValue<IGiKbGelInstructionObj> call( CellDataFeatures<IGiKbGelExecutableObj, IGiKbGelInstructionObj> p ) {
				IGiKbGelExecutableObj obj = p.getValue();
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
		tableColumnLookupChainInst.setCellFactory( new Callback<TableColumn<IGiKbGelExecutableObj,IGiKbGelInstructionObj>,TableCell<IGiKbGelExecutableObj,IGiKbGelInstructionObj>>() {
			@Override public TableCell<IGiKbGelExecutableObj,IGiKbGelInstructionObj> call(
				TableColumn<IGiKbGelExecutableObj,IGiKbGelInstructionObj> arg)
			{
				return new CFReferenceTableCell<IGiKbGelExecutableObj,IGiKbGelInstructionObj>();
			}
		});
		dataTable.getColumns().add( tableColumnLookupChainInst );
		tableColumnLookupFirstInst = new TableColumn<IGiKbGelExecutableObj, IGiKbGelCallObj>( "First GEL instruction" );
		tableColumnLookupFirstInst.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGelExecutableObj,IGiKbGelCallObj>,ObservableValue<IGiKbGelCallObj> >() {
			public ObservableValue<IGiKbGelCallObj> call( CellDataFeatures<IGiKbGelExecutableObj, IGiKbGelCallObj> p ) {
				IGiKbGelExecutableObj obj = p.getValue();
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
		tableColumnLookupFirstInst.setCellFactory( new Callback<TableColumn<IGiKbGelExecutableObj,IGiKbGelCallObj>,TableCell<IGiKbGelExecutableObj,IGiKbGelCallObj>>() {
			@Override public TableCell<IGiKbGelExecutableObj,IGiKbGelCallObj> call(
				TableColumn<IGiKbGelExecutableObj,IGiKbGelCallObj> arg)
			{
				return new CFReferenceTableCell<IGiKbGelExecutableObj,IGiKbGelCallObj>();
			}
		});
		dataTable.getColumns().add( tableColumnLookupFirstInst );
		tableColumnLookupLastInst = new TableColumn<IGiKbGelExecutableObj, IGiKbGelCallObj>( "Last GEL instruction" );
		tableColumnLookupLastInst.setCellValueFactory( new Callback<CellDataFeatures<IGiKbGelExecutableObj,IGiKbGelCallObj>,ObservableValue<IGiKbGelCallObj> >() {
			public ObservableValue<IGiKbGelCallObj> call( CellDataFeatures<IGiKbGelExecutableObj, IGiKbGelCallObj> p ) {
				IGiKbGelExecutableObj obj = p.getValue();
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
		tableColumnLookupLastInst.setCellFactory( new Callback<TableColumn<IGiKbGelExecutableObj,IGiKbGelCallObj>,TableCell<IGiKbGelExecutableObj,IGiKbGelCallObj>>() {
			@Override public TableCell<IGiKbGelExecutableObj,IGiKbGelCallObj> call(
				TableColumn<IGiKbGelExecutableObj,IGiKbGelCallObj> arg)
			{
				return new CFReferenceTableCell<IGiKbGelExecutableObj,IGiKbGelCallObj>();
			}
		});
		dataTable.getColumns().add( tableColumnLookupLastInst );
		dataTable.getSelectionModel().selectedItemProperty().addListener(
			new ChangeListener<IGiKbGelExecutableObj>() {
				@Override public void changed( ObservableValue<? extends IGiKbGelExecutableObj> observable,
					IGiKbGelExecutableObj oldValue,
					IGiKbGelExecutableObj newValue )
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
					invokeWhenChosen.choseGelExecutable( null );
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
					IGiKbGelExecutableObj selectedInstance = getJavaFXFocusAsGelExecutable();
					invokeWhenChosen.choseGelExecutable( selectedInstance );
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
		if( ( value == null ) || ( value instanceof IGiKbGelExecutableObj ) ) {
			super.setJavaFXFocus( value );
		}
		else {
			throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
				S_ProcName,
				"value",
				value,
				"IGiKbGelExecutableObj" );
		}
		if( dataTable == null ) {
			return;
		}
	}

	public IGiKbGelExecutableObj getJavaFXFocusAsGelExecutable() {
		return( (IGiKbGelExecutableObj)getJavaFXFocus() );
	}

	public void setJavaFXFocusAsGelExecutable( IGiKbGelExecutableObj value ) {
		setJavaFXFocus( value );
	}

	public class GelExecutableByQualNameComparator
	implements Comparator<IGiKbGelExecutableObj>
	{
		public GelExecutableByQualNameComparator() {
		}

		public int compare( IGiKbGelExecutableObj lhs, IGiKbGelExecutableObj rhs ) {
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

	protected GelExecutableByQualNameComparator compareGelExecutableByQualName = new GelExecutableByQualNameComparator();

	public Collection<IGiKbGelExecutableObj> getJavaFXDataCollection() {
		return( javafxDataCollection );
	}

	public void setJavaFXDataCollection( Collection<IGiKbGelExecutableObj> value ) {
		final String S_ProcName = "setJavaFXDataCollection";
		javafxDataCollection = value;
		observableListOfGelExecutable = FXCollections.observableArrayList();
		if( javafxDataCollection != null ) {
				Iterator<IGiKbGelExecutableObj> iter = javafxDataCollection.iterator();
				while( iter.hasNext() ) {
					observableListOfGelExecutable.add( iter.next() );
				}
				observableListOfGelExecutable.sort( compareGelExecutableByQualName );
		}
		if( dataTable != null ) {
			dataTable.setItems( observableListOfGelExecutable );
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
		IGiKbGelExecutableObj selectedObj = getJavaFXFocusAsGelExecutable();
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

