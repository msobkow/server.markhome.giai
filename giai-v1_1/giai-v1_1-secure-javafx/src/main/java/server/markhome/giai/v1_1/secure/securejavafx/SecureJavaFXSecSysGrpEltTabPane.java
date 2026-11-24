// Description: Java 25 JavaFX Element TabPane implementation for SecSysGrp.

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
import javafx.scene.Parent;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.ScrollPane.ScrollBarPolicy;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.Inz;
import server.markhome.cf.javafx.*;
import org.apache.commons.codec.binaryCFCore64;
import server.markhome.giai.v1_1.secure.secure.*;
import server.markhome.giai.v1_1.secure.secureobj.*;

/**
 *	SecureJavaFXSecSysGrpEltTabPane JavaFX Element TabPane implementation
 *	for SecSysGrp.
 */
public class SecureJavaFXSecSysGrpEltTabPane
extends CFTabPane
implements ISecureJavaFXSecSysGrpPaneCommon
{
	protected ICFFormManager cfFormManager = null;
	protected ISecureJavaFXSchema javafxSchema = null;
	protected boolean javafxIsInitializing = true;
	public final String LABEL_TabComponentsImplSysRoleAttr = "Optional Components Implements role";
	protected CFTab tabComponentsImplSysRole = null;
	public final String LABEL_TabComponentsIncByGrpList = "Optional Components Included by Group";
	protected CFTab tabComponentsIncByGrp = null;
	public final String LABEL_TabChildrenMembByGrpList = "Optional Children Members of Group";
	protected CFTab tabChildrenMembByGrp = null;
	public final String LABEL_TabComponentsImplClusGrpList = "Optional Components Implements cluster group";
	protected CFTab tabComponentsImplClusGrp = null;
	public final String LABEL_TabComponentsImplTentGrpList = "Optional Components Implements tenant group";
	protected CFTab tabComponentsImplTentGrp = null;
	public final String LABEL_TabComponentsImplClusRoleList = "Optional Components Implements cluster role";
	protected CFTab tabComponentsImplClusRole = null;
	public final String LABEL_TabComponentsImplTentRoleList = "Optional Components Implements tenant role";
	protected CFTab tabComponentsImplTentRole = null;
	public final String LABEL_TabChildrenSysGrpByNameList = "Optional Children SysGroup by Name";
	protected CFTab tabChildrenSysGrpByName = null;
	public final String LABEL_TabChildrenRoleByEnableNameList = "Optional Children System Role by Name";
	protected CFTab tabChildrenRoleByEnableName = null;
	protected ScrollPane tabViewComponentsImplSysRoleAttrScrollPane = null;
	protected CFGridPane tabViewComponentsImplSysRoleAttrPane = null;
	protected CFBorderPane tabViewComponentsIncByGrpListPane = null;
	protected CFBorderPane tabViewChildrenMembByGrpListPane = null;
	protected CFBorderPane tabViewComponentsImplClusGrpListPane = null;
	protected CFBorderPane tabViewComponentsImplTentGrpListPane = null;
	protected CFBorderPane tabViewComponentsImplClusRoleListPane = null;
	protected CFBorderPane tabViewComponentsImplTentRoleListPane = null;
	protected CFBorderPane tabViewChildrenSysGrpByNameListPane = null;
	protected CFBorderPane tabViewChildrenRoleByEnableNameListPane = null;

	public SecureJavaFXSecSysGrpEltTabPane( ICFFormManager formManager, ISecureJavaFXSchema argSchema, ISecureSecSysGrpObj argFocus ) {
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
		setJavaFXFocusAsSecSysGrp( argFocus );
		// Wire the newly constructed Panes/Tabs to this TabPane
		tabComponentsImplSysRole = new CFTab();
		tabComponentsImplSysRole.setText( LABEL_TabComponentsImplSysRoleAttr );
		tabComponentsImplSysRole.setContent( getTabViewComponentsImplSysRoleAttrScrollPane() );
		getTabs().add( tabComponentsImplSysRole );
		tabComponentsIncByGrp = new CFTab();
		tabComponentsIncByGrp.setText( LABEL_TabComponentsIncByGrpList );
		tabComponentsIncByGrp.setContent( getTabViewComponentsIncByGrpListPane() );
		getTabs().add( tabComponentsIncByGrp );
		tabChildrenMembByGrp = new CFTab();
		tabChildrenMembByGrp.setText( LABEL_TabChildrenMembByGrpList );
		tabChildrenMembByGrp.setContent( getTabViewChildrenMembByGrpListPane() );
		getTabs().add( tabChildrenMembByGrp );
		tabComponentsImplClusGrp = new CFTab();
		tabComponentsImplClusGrp.setText( LABEL_TabComponentsImplClusGrpList );
		tabComponentsImplClusGrp.setContent( getTabViewComponentsImplClusGrpListPane() );
		getTabs().add( tabComponentsImplClusGrp );
		tabComponentsImplTentGrp = new CFTab();
		tabComponentsImplTentGrp.setText( LABEL_TabComponentsImplTentGrpList );
		tabComponentsImplTentGrp.setContent( getTabViewComponentsImplTentGrpListPane() );
		getTabs().add( tabComponentsImplTentGrp );
		tabComponentsImplClusRole = new CFTab();
		tabComponentsImplClusRole.setText( LABEL_TabComponentsImplClusRoleList );
		tabComponentsImplClusRole.setContent( getTabViewComponentsImplClusRoleListPane() );
		getTabs().add( tabComponentsImplClusRole );
		tabComponentsImplTentRole = new CFTab();
		tabComponentsImplTentRole.setText( LABEL_TabComponentsImplTentRoleList );
		tabComponentsImplTentRole.setContent( getTabViewComponentsImplTentRoleListPane() );
		getTabs().add( tabComponentsImplTentRole );
		tabChildrenSysGrpByName = new CFTab();
		tabChildrenSysGrpByName.setText( LABEL_TabChildrenSysGrpByNameList );
		tabChildrenSysGrpByName.setContent( getTabViewChildrenSysGrpByNameListPane() );
		getTabs().add( tabChildrenSysGrpByName );
		tabChildrenRoleByEnableName = new CFTab();
		tabChildrenRoleByEnableName.setText( LABEL_TabChildrenRoleByEnableNameList );
		tabChildrenRoleByEnableName.setContent( getTabViewChildrenRoleByEnableNameListPane() );
		getTabs().add( tabChildrenRoleByEnableName );
		javafxIsInitializing = false;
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
		if( ( value == null ) || ( value instanceof ISecureSecSysGrpObj ) ) {
			super.setJavaFXFocus( value );
		}
		else {
			throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
				S_ProcName,
				"value",
				value,
				"ISecureSecSysGrpObj" );
		}
	}

	public void setJavaFXFocusAsSecSysGrp( ISecureSecSysGrpObj value ) {
		setJavaFXFocus( value );
	}

	public ISecureSecSysGrpObj getJavaFXFocusAsSecSysGrp() {
		return( (ISecureSecSysGrpObj)getJavaFXFocus() );
	}

	public ScrollPane getTabViewComponentsImplSysRoleAttrScrollPane() {
		if( tabViewComponentsImplSysRoleAttrScrollPane == null ) {
			ISecureSecSysGrpObj focus = (ISecureSecSysGrpObj)getJavaFXFocusAsSecSysGrp();
			ISecureSecSysRoleObj refImplSysRole =
				( focus != null )
					? focus.getOptionalComponentsImplSysRole()
					: null;
			tabViewComponentsImplSysRoleAttrPane = javafxSchema.getSecSysRoleFactory().newAttrPane( cfFormManager, refImplSysRole );
			tabViewComponentsImplSysRoleAttrScrollPane = new ScrollPane();
			tabViewComponentsImplSysRoleAttrScrollPane.setFitToWidth( true );
			tabViewComponentsImplSysRoleAttrScrollPane.setHbarPolicy( ScrollBarPolicy.NEVER );
			tabViewComponentsImplSysRoleAttrScrollPane.setVbarPolicy( ScrollBarPolicy.AS_NEEDED );
			tabViewComponentsImplSysRoleAttrScrollPane.setContent( tabViewComponentsImplSysRoleAttrPane );
		}
		return( tabViewComponentsImplSysRoleAttrScrollPane );
	}

	protected class RefreshComponentsIncByGrpList
	implements ICFRefreshCallback
	{
		public RefreshComponentsIncByGrpList() {
		}

		public void refreshMe() {
			Collection<ISecureSecSysGrpIncObj> dataCollection;
			ISecureSecSysGrpObj focus = (ISecureSecSysGrpObj)getJavaFXFocusAsSecSysGrp();
			if( focus != null ) {
				dataCollection = focus.getOptionalComponentsIncByGrp( javafxIsInitializing );
			}
			else {
				dataCollection = null;
			}
			CFBorderPane pane = getTabViewComponentsIncByGrpListPane();
			ISecureJavaFXSecSysGrpIncPaneList jpList = (ISecureJavaFXSecSysGrpIncPaneList)pane;
			jpList.setJavaFXDataCollection( dataCollection );
		}
	}

	public CFBorderPane getTabViewComponentsIncByGrpListPane() {
		if( tabViewComponentsIncByGrpListPane == null ) {
			ISecureSecSysGrpObj focus = (ISecureSecSysGrpObj)getJavaFXFocusAsSecSysGrp();
			ISecureSecSysGrpObj javafxContainer;
			if( ( focus != null ) && ( focus instanceof ISecureSecSysGrpObj ) ) {
				javafxContainer = (ISecureSecSysGrpObj)focus;
			}
			else {
				javafxContainer = null;
			}
			tabViewComponentsIncByGrpListPane = javafxSchema.getSecSysGrpIncFactory().newListPane( cfFormManager, javafxContainer, null, dataCollection, new RefreshComponentsIncByGrpList(), false );
		}
		return( tabViewComponentsIncByGrpListPane );
	}

	protected class RefreshChildrenMembByGrpList
	implements ICFRefreshCallback
	{
		public RefreshChildrenMembByGrpList() {
		}

		public void refreshMe() {
			Collection<ISecureSecSysGrpMembObj> dataCollection;
			ISecureSecSysGrpObj focus = (ISecureSecSysGrpObj)getJavaFXFocusAsSecSysGrp();
			if( focus != null ) {
				dataCollection = focus.getOptionalChildrenMembByGrp( javafxIsInitializing );
			}
			else {
				dataCollection = null;
			}
			CFBorderPane pane = getTabViewChildrenMembByGrpListPane();
			ISecureJavaFXSecSysGrpMembPaneList jpList = (ISecureJavaFXSecSysGrpMembPaneList)pane;
			jpList.setJavaFXDataCollection( dataCollection );
		}
	}

	public CFBorderPane getTabViewChildrenMembByGrpListPane() {
		if( tabViewChildrenMembByGrpListPane == null ) {
			ISecureSecSysGrpObj focus = (ISecureSecSysGrpObj)getJavaFXFocusAsSecSysGrp();
			ISecureSecSysGrpObj javafxContainer;
			if( ( focus != null ) && ( focus instanceof ISecureSecSysGrpObj ) ) {
				javafxContainer = (ISecureSecSysGrpObj)focus;
			}
			else {
				javafxContainer = null;
			}
			tabViewChildrenMembByGrpListPane = javafxSchema.getSecSysGrpMembFactory().newListPane( cfFormManager, javafxContainer, null, dataCollection, new RefreshChildrenMembByGrpList(), false );
		}
		return( tabViewChildrenMembByGrpListPane );
	}

	protected class RefreshComponentsImplClusGrpList
	implements ICFRefreshCallback
	{
		public RefreshComponentsImplClusGrpList() {
		}

		public void refreshMe() {
			Collection<ISecureSecClusGrpObj> dataCollection;
			ISecureSecSysGrpObj focus = (ISecureSecSysGrpObj)getJavaFXFocusAsSecSysGrp();
			if( focus != null ) {
				dataCollection = focus.getOptionalComponentsImplClusGrp( javafxIsInitializing );
			}
			else {
				dataCollection = null;
			}
			CFBorderPane pane = getTabViewComponentsImplClusGrpListPane();
			ISecureJavaFXSecClusGrpPaneList jpList = (ISecureJavaFXSecClusGrpPaneList)pane;
			jpList.setJavaFXDataCollection( dataCollection );
		}
	}

	public CFBorderPane getTabViewComponentsImplClusGrpListPane() {
		if( tabViewComponentsImplClusGrpListPane == null ) {
			ISecureSecSysGrpObj focus = (ISecureSecSysGrpObj)getJavaFXFocusAsSecSysGrp();
			ISecureSecSysGrpObj javafxContainer;
			if( ( focus != null ) && ( focus instanceof ISecureSecSysGrpObj ) ) {
				javafxContainer = (ISecureSecSysGrpObj)focus;
			}
			else {
				javafxContainer = null;
			}
			tabViewComponentsImplClusGrpListPane = javafxSchema.getSecClusGrpFactory().newListPane( cfFormManager, javafxContainer, null, dataCollection, new RefreshComponentsImplClusGrpList(), false );
		}
		return( tabViewComponentsImplClusGrpListPane );
	}

	protected class RefreshComponentsImplTentGrpList
	implements ICFRefreshCallback
	{
		public RefreshComponentsImplTentGrpList() {
		}

		public void refreshMe() {
			Collection<ISecureSecTentGrpObj> dataCollection;
			ISecureSecSysGrpObj focus = (ISecureSecSysGrpObj)getJavaFXFocusAsSecSysGrp();
			if( focus != null ) {
				dataCollection = focus.getOptionalComponentsImplTentGrp( javafxIsInitializing );
			}
			else {
				dataCollection = null;
			}
			CFBorderPane pane = getTabViewComponentsImplTentGrpListPane();
			ISecureJavaFXSecTentGrpPaneList jpList = (ISecureJavaFXSecTentGrpPaneList)pane;
			jpList.setJavaFXDataCollection( dataCollection );
		}
	}

	public CFBorderPane getTabViewComponentsImplTentGrpListPane() {
		if( tabViewComponentsImplTentGrpListPane == null ) {
			ISecureSecSysGrpObj focus = (ISecureSecSysGrpObj)getJavaFXFocusAsSecSysGrp();
			ISecureSecSysGrpObj javafxContainer;
			if( ( focus != null ) && ( focus instanceof ISecureSecSysGrpObj ) ) {
				javafxContainer = (ISecureSecSysGrpObj)focus;
			}
			else {
				javafxContainer = null;
			}
			tabViewComponentsImplTentGrpListPane = javafxSchema.getSecTentGrpFactory().newListPane( cfFormManager, javafxContainer, null, dataCollection, new RefreshComponentsImplTentGrpList(), false );
		}
		return( tabViewComponentsImplTentGrpListPane );
	}

	protected class RefreshComponentsImplClusRoleList
	implements ICFRefreshCallback
	{
		public RefreshComponentsImplClusRoleList() {
		}

		public void refreshMe() {
			Collection<ISecureSecClusRoleObj> dataCollection;
			ISecureSecSysGrpObj focus = (ISecureSecSysGrpObj)getJavaFXFocusAsSecSysGrp();
			if( focus != null ) {
				dataCollection = focus.getOptionalComponentsImplClusRole( javafxIsInitializing );
			}
			else {
				dataCollection = null;
			}
			CFBorderPane pane = getTabViewComponentsImplClusRoleListPane();
			ISecureJavaFXSecClusRolePaneList jpList = (ISecureJavaFXSecClusRolePaneList)pane;
			jpList.setJavaFXDataCollection( dataCollection );
		}
	}

	public CFBorderPane getTabViewComponentsImplClusRoleListPane() {
		if( tabViewComponentsImplClusRoleListPane == null ) {
			ISecureSecSysGrpObj focus = (ISecureSecSysGrpObj)getJavaFXFocusAsSecSysGrp();
			ISecureSecSysGrpObj javafxContainer;
			if( ( focus != null ) && ( focus instanceof ISecureSecSysGrpObj ) ) {
				javafxContainer = (ISecureSecSysGrpObj)focus;
			}
			else {
				javafxContainer = null;
			}
			tabViewComponentsImplClusRoleListPane = javafxSchema.getSecClusRoleFactory().newListPane( cfFormManager, javafxContainer, null, dataCollection, new RefreshComponentsImplClusRoleList(), false );
		}
		return( tabViewComponentsImplClusRoleListPane );
	}

	protected class RefreshComponentsImplTentRoleList
	implements ICFRefreshCallback
	{
		public RefreshComponentsImplTentRoleList() {
		}

		public void refreshMe() {
			Collection<ISecureSecTentRoleObj> dataCollection;
			ISecureSecSysGrpObj focus = (ISecureSecSysGrpObj)getJavaFXFocusAsSecSysGrp();
			if( focus != null ) {
				dataCollection = focus.getOptionalComponentsImplTentRole( javafxIsInitializing );
			}
			else {
				dataCollection = null;
			}
			CFBorderPane pane = getTabViewComponentsImplTentRoleListPane();
			ISecureJavaFXSecTentRolePaneList jpList = (ISecureJavaFXSecTentRolePaneList)pane;
			jpList.setJavaFXDataCollection( dataCollection );
		}
	}

	public CFBorderPane getTabViewComponentsImplTentRoleListPane() {
		if( tabViewComponentsImplTentRoleListPane == null ) {
			ISecureSecSysGrpObj focus = (ISecureSecSysGrpObj)getJavaFXFocusAsSecSysGrp();
			ISecureSecSysGrpObj javafxContainer;
			if( ( focus != null ) && ( focus instanceof ISecureSecSysGrpObj ) ) {
				javafxContainer = (ISecureSecSysGrpObj)focus;
			}
			else {
				javafxContainer = null;
			}
			tabViewComponentsImplTentRoleListPane = javafxSchema.getSecTentRoleFactory().newListPane( cfFormManager, javafxContainer, null, dataCollection, new RefreshComponentsImplTentRoleList(), false );
		}
		return( tabViewComponentsImplTentRoleListPane );
	}

	protected class RefreshChildrenSysGrpByNameList
	implements ICFRefreshCallback
	{
		public RefreshChildrenSysGrpByNameList() {
		}

		public void refreshMe() {
			Collection<ISecureSecSysGrpIncObj> dataCollection;
			ISecureSecSysGrpObj focus = (ISecureSecSysGrpObj)getJavaFXFocusAsSecSysGrp();
			if( focus != null ) {
				dataCollection = focus.getOptionalChildrenSysGrpByName( javafxIsInitializing );
			}
			else {
				dataCollection = null;
			}
			CFBorderPane pane = getTabViewChildrenSysGrpByNameListPane();
			ISecureJavaFXSecSysGrpIncPaneList jpList = (ISecureJavaFXSecSysGrpIncPaneList)pane;
			jpList.setJavaFXDataCollection( dataCollection );
		}
	}

	public CFBorderPane getTabViewChildrenSysGrpByNameListPane() {
		if( tabViewChildrenSysGrpByNameListPane == null ) {
			ISecureSecSysGrpObj focus = (ISecureSecSysGrpObj)getJavaFXFocusAsSecSysGrp();
			ISecureSecSysGrpObj javafxContainer;
			if( ( focus != null ) && ( focus instanceof ISecureSecSysGrpObj ) ) {
				javafxContainer = (ISecureSecSysGrpObj)focus;
			}
			else {
				javafxContainer = null;
			}
			tabViewChildrenSysGrpByNameListPane = javafxSchema.getSecSysGrpIncFactory().newListPane( cfFormManager, javafxContainer, null, dataCollection, new RefreshChildrenSysGrpByNameList(), false );
		}
		return( tabViewChildrenSysGrpByNameListPane );
	}

	protected class RefreshChildrenRoleByEnableNameList
	implements ICFRefreshCallback
	{
		public RefreshChildrenRoleByEnableNameList() {
		}

		public void refreshMe() {
			Collection<ISecureSecSysRoleEnablesObj> dataCollection;
			ISecureSecSysGrpObj focus = (ISecureSecSysGrpObj)getJavaFXFocusAsSecSysGrp();
			if( focus != null ) {
				dataCollection = focus.getOptionalChildrenRoleByEnableName( javafxIsInitializing );
			}
			else {
				dataCollection = null;
			}
			CFBorderPane pane = getTabViewChildrenRoleByEnableNameListPane();
			ISecureJavaFXSecSysRoleEnablesPaneList jpList = (ISecureJavaFXSecSysRoleEnablesPaneList)pane;
			jpList.setJavaFXDataCollection( dataCollection );
		}
	}

	public CFBorderPane getTabViewChildrenRoleByEnableNameListPane() {
		if( tabViewChildrenRoleByEnableNameListPane == null ) {
			ISecureSecSysGrpObj focus = (ISecureSecSysGrpObj)getJavaFXFocusAsSecSysGrp();
			ISecureSecSysRoleObj javafxContainer;
			if( ( focus != null ) && ( focus instanceof ISecureSecSysRoleObj ) ) {
				javafxContainer = (ISecureSecSysRoleObj)focus;
			}
			else {
				javafxContainer = null;
			}
			tabViewChildrenRoleByEnableNameListPane = javafxSchema.getSecSysRoleEnablesFactory().newListPane( cfFormManager, javafxContainer, null, dataCollection, new RefreshChildrenRoleByEnableNameList(), false );
		}
		return( tabViewChildrenRoleByEnableNameListPane );
	}

	public void setPaneMode( CFPane.PaneMode value ) {
		CFPane.PaneMode oldMode = getPaneMode();
		super.setPaneMode( value );
	if( tabViewComponentsImplSysRoleAttrPane != null ) {
		((ISecureJavaFXSecSysRolePaneCommon)tabViewComponentsImplSysRoleAttrPane).setPaneMode( CFPane.PaneMode.View );
	}
		if( tabViewComponentsIncByGrpListPane != null ) {
			((ISecureJavaFXSecSysGrpIncPaneCommon)tabViewComponentsIncByGrpListPane).setPaneMode( value );
		}
		if( tabViewChildrenMembByGrpListPane != null ) {
			((ISecureJavaFXSecSysGrpMembPaneCommon)tabViewChildrenMembByGrpListPane).setPaneMode( value );
		}
		if( tabViewComponentsImplClusGrpListPane != null ) {
			((ISecureJavaFXSecClusGrpPaneCommon)tabViewComponentsImplClusGrpListPane).setPaneMode( value );
		}
		if( tabViewComponentsImplTentGrpListPane != null ) {
			((ISecureJavaFXSecTentGrpPaneCommon)tabViewComponentsImplTentGrpListPane).setPaneMode( value );
		}
		if( tabViewComponentsImplClusRoleListPane != null ) {
			((ISecureJavaFXSecClusRolePaneCommon)tabViewComponentsImplClusRoleListPane).setPaneMode( value );
		}
		if( tabViewComponentsImplTentRoleListPane != null ) {
			((ISecureJavaFXSecTentRolePaneCommon)tabViewComponentsImplTentRoleListPane).setPaneMode( value );
		}
		if( tabViewChildrenSysGrpByNameListPane != null ) {
			((ISecureJavaFXSecSysGrpIncPaneCommon)tabViewChildrenSysGrpByNameListPane).setPaneMode( value );
		}
		if( tabViewChildrenRoleByEnableNameListPane != null ) {
			((ISecureJavaFXSecSysRoleEnablesPaneCommon)tabViewChildrenRoleByEnableNameListPane).setPaneMode( value );
		}
	}
}
