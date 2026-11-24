// Description: Java 25 JavaFX Element TabPane implementation for Cluster.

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
import javafx.scene.Parent;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.ScrollPane.ScrollBarPolicy;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.Inz;
import server.markhome.cf.javafx.*;
import org.apache.commons.codec.binaryCFCore64;
import server.markhome.giai.v1_1.gikb.gikb.*;
import server.markhome.giai.v1_1.gikb.gikbobj.*;

/**
 *	GiKbJavaFXClusterEltTabPane JavaFX Element TabPane implementation
 *	for Cluster.
 */
public class GiKbJavaFXClusterEltTabPane
extends CFTabPane
implements IGiKbJavaFXClusterPaneCommon
{
	protected ICFFormManager cfFormManager = null;
	protected IGiKbJavaFXSchema javafxSchema = null;
	protected boolean javafxIsInitializing = true;
	public final String LABEL_TabComponentsHostNodeList = "Optional Components Host Node";
	protected CFTab tabComponentsHostNode = null;
	public final String LABEL_TabComponentsTenantList = "Optional Components Tenant";
	protected CFTab tabComponentsTenant = null;
	public final String LABEL_TabComponentsSecAppList = "Optional Components Security Application";
	protected CFTab tabComponentsSecApp = null;
	public final String LABEL_TabComponentsSecGroupList = "Optional Components Security Group";
	protected CFTab tabComponentsSecGroup = null;
	public final String LABEL_TabComponentsSysClusterList = "Optional Components System Cluster";
	protected CFTab tabComponentsSysCluster = null;
	protected CFBorderPane tabViewComponentsHostNodeListPane = null;
	protected CFBorderPane tabViewComponentsTenantListPane = null;
	protected CFBorderPane tabViewComponentsSecAppListPane = null;
	protected CFBorderPane tabViewComponentsSecGroupListPane = null;
	protected CFBorderPane tabViewComponentsSysClusterListPane = null;

	public GiKbJavaFXClusterEltTabPane( ICFFormManager formManager, IGiKbJavaFXSchema argSchema, IGiKbClusterObj argFocus ) {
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
		setJavaFXFocusAsCluster( argFocus );
		// Wire the newly constructed Panes/Tabs to this TabPane
		tabComponentsHostNode = new CFTab();
		tabComponentsHostNode.setText( LABEL_TabComponentsHostNodeList );
		tabComponentsHostNode.setContent( getTabViewComponentsHostNodeListPane() );
		getTabs().add( tabComponentsHostNode );
		tabComponentsTenant = new CFTab();
		tabComponentsTenant.setText( LABEL_TabComponentsTenantList );
		tabComponentsTenant.setContent( getTabViewComponentsTenantListPane() );
		getTabs().add( tabComponentsTenant );
		tabComponentsSecApp = new CFTab();
		tabComponentsSecApp.setText( LABEL_TabComponentsSecAppList );
		tabComponentsSecApp.setContent( getTabViewComponentsSecAppListPane() );
		getTabs().add( tabComponentsSecApp );
		tabComponentsSecGroup = new CFTab();
		tabComponentsSecGroup.setText( LABEL_TabComponentsSecGroupList );
		tabComponentsSecGroup.setContent( getTabViewComponentsSecGroupListPane() );
		getTabs().add( tabComponentsSecGroup );
		tabComponentsSysCluster = new CFTab();
		tabComponentsSysCluster.setText( LABEL_TabComponentsSysClusterList );
		tabComponentsSysCluster.setContent( getTabViewComponentsSysClusterListPane() );
		getTabs().add( tabComponentsSysCluster );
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

	public IGiKbJavaFXSchema getJavaFXSchema() {
		return( javafxSchema );
	}

	public void setJavaFXFocus( ICFLibAnyObj value ) {
		final String S_ProcName = "setJavaFXFocus";
		if( ( value == null ) || ( value instanceof IGiKbClusterObj ) ) {
			super.setJavaFXFocus( value );
		}
		else {
			throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
				S_ProcName,
				"value",
				value,
				"IGiKbClusterObj" );
		}
	}

	public void setJavaFXFocusAsCluster( IGiKbClusterObj value ) {
		setJavaFXFocus( value );
	}

	public IGiKbClusterObj getJavaFXFocusAsCluster() {
		return( (IGiKbClusterObj)getJavaFXFocus() );
	}

	protected class RefreshComponentsHostNodeList
	implements ICFRefreshCallback
	{
		public RefreshComponentsHostNodeList() {
		}

		public void refreshMe() {
			Collection<IGiKbHostNodeObj> dataCollection;
			IGiKbClusterObj focus = (IGiKbClusterObj)getJavaFXFocusAsCluster();
			if( focus != null ) {
				dataCollection = focus.getOptionalComponentsHostNode( javafxIsInitializing );
			}
			else {
				dataCollection = null;
			}
			CFBorderPane pane = getTabViewComponentsHostNodeListPane();
			IGiKbJavaFXHostNodePaneList jpList = (IGiKbJavaFXHostNodePaneList)pane;
			jpList.setJavaFXDataCollection( dataCollection );
		}
	}

	public CFBorderPane getTabViewComponentsHostNodeListPane() {
		if( tabViewComponentsHostNodeListPane == null ) {
			IGiKbClusterObj focus = (IGiKbClusterObj)getJavaFXFocusAsCluster();
			IGiKbClusterObj javafxContainer;
			if( ( focus != null ) && ( focus instanceof IGiKbClusterObj ) ) {
				javafxContainer = (IGiKbClusterObj)focus;
			}
			else {
				javafxContainer = null;
			}
			tabViewComponentsHostNodeListPane = javafxSchema.getHostNodeFactory().newListPane( cfFormManager, javafxContainer, null, dataCollection, new RefreshComponentsHostNodeList(), false );
		}
		return( tabViewComponentsHostNodeListPane );
	}

	protected class RefreshComponentsTenantList
	implements ICFRefreshCallback
	{
		public RefreshComponentsTenantList() {
		}

		public void refreshMe() {
			Collection<IGiKbTenantObj> dataCollection;
			IGiKbClusterObj focus = (IGiKbClusterObj)getJavaFXFocusAsCluster();
			if( focus != null ) {
				dataCollection = focus.getOptionalComponentsTenant( javafxIsInitializing );
			}
			else {
				dataCollection = null;
			}
			CFBorderPane pane = getTabViewComponentsTenantListPane();
			IGiKbJavaFXTenantPaneList jpList = (IGiKbJavaFXTenantPaneList)pane;
			jpList.setJavaFXDataCollection( dataCollection );
		}
	}

	public CFBorderPane getTabViewComponentsTenantListPane() {
		if( tabViewComponentsTenantListPane == null ) {
			IGiKbClusterObj focus = (IGiKbClusterObj)getJavaFXFocusAsCluster();
			IGiKbClusterObj javafxContainer;
			if( ( focus != null ) && ( focus instanceof IGiKbClusterObj ) ) {
				javafxContainer = (IGiKbClusterObj)focus;
			}
			else {
				javafxContainer = null;
			}
			tabViewComponentsTenantListPane = javafxSchema.getTenantFactory().newListPane( cfFormManager, javafxContainer, null, dataCollection, new RefreshComponentsTenantList(), false );
		}
		return( tabViewComponentsTenantListPane );
	}

	protected class RefreshComponentsSecAppList
	implements ICFRefreshCallback
	{
		public RefreshComponentsSecAppList() {
		}

		public void refreshMe() {
			Collection<IGiKbSecAppObj> dataCollection;
			IGiKbClusterObj focus = (IGiKbClusterObj)getJavaFXFocusAsCluster();
			if( focus != null ) {
				dataCollection = focus.getOptionalComponentsSecApp( javafxIsInitializing );
			}
			else {
				dataCollection = null;
			}
			CFBorderPane pane = getTabViewComponentsSecAppListPane();
			IGiKbJavaFXSecAppPaneList jpList = (IGiKbJavaFXSecAppPaneList)pane;
			jpList.setJavaFXDataCollection( dataCollection );
		}
	}

	public CFBorderPane getTabViewComponentsSecAppListPane() {
		if( tabViewComponentsSecAppListPane == null ) {
			IGiKbClusterObj focus = (IGiKbClusterObj)getJavaFXFocusAsCluster();
			IGiKbClusterObj javafxContainer;
			if( ( focus != null ) && ( focus instanceof IGiKbClusterObj ) ) {
				javafxContainer = (IGiKbClusterObj)focus;
			}
			else {
				javafxContainer = null;
			}
			tabViewComponentsSecAppListPane = javafxSchema.getSecAppFactory().newListPane( cfFormManager, javafxContainer, null, dataCollection, new RefreshComponentsSecAppList(), false );
		}
		return( tabViewComponentsSecAppListPane );
	}

	protected class RefreshComponentsSecGroupList
	implements ICFRefreshCallback
	{
		public RefreshComponentsSecGroupList() {
		}

		public void refreshMe() {
			Collection<IGiKbSecGroupObj> dataCollection;
			IGiKbClusterObj focus = (IGiKbClusterObj)getJavaFXFocusAsCluster();
			if( focus != null ) {
				dataCollection = focus.getOptionalComponentsSecGroup( javafxIsInitializing );
			}
			else {
				dataCollection = null;
			}
			CFBorderPane pane = getTabViewComponentsSecGroupListPane();
			IGiKbJavaFXSecGroupPaneList jpList = (IGiKbJavaFXSecGroupPaneList)pane;
			jpList.setJavaFXDataCollection( dataCollection );
		}
	}

	public CFBorderPane getTabViewComponentsSecGroupListPane() {
		if( tabViewComponentsSecGroupListPane == null ) {
			IGiKbClusterObj focus = (IGiKbClusterObj)getJavaFXFocusAsCluster();
			IGiKbClusterObj javafxContainer;
			if( ( focus != null ) && ( focus instanceof IGiKbClusterObj ) ) {
				javafxContainer = (IGiKbClusterObj)focus;
			}
			else {
				javafxContainer = null;
			}
			tabViewComponentsSecGroupListPane = javafxSchema.getSecGroupFactory().newListPane( cfFormManager, javafxContainer, null, dataCollection, new RefreshComponentsSecGroupList(), false );
		}
		return( tabViewComponentsSecGroupListPane );
	}

	protected class RefreshComponentsSysClusterList
	implements ICFRefreshCallback
	{
		public RefreshComponentsSysClusterList() {
		}

		public void refreshMe() {
			Collection<IGiKbSysClusterObj> dataCollection;
			IGiKbClusterObj focus = (IGiKbClusterObj)getJavaFXFocusAsCluster();
			if( focus != null ) {
				dataCollection = focus.getOptionalComponentsSysCluster( javafxIsInitializing );
			}
			else {
				dataCollection = null;
			}
			CFBorderPane pane = getTabViewComponentsSysClusterListPane();
			IGiKbJavaFXSysClusterPaneList jpList = (IGiKbJavaFXSysClusterPaneList)pane;
			jpList.setJavaFXDataCollection( dataCollection );
		}
	}

	public CFBorderPane getTabViewComponentsSysClusterListPane() {
		if( tabViewComponentsSysClusterListPane == null ) {
			IGiKbClusterObj focus = (IGiKbClusterObj)getJavaFXFocusAsCluster();
			IGiKbClusterObj javafxContainer;
			if( ( focus != null ) && ( focus instanceof IGiKbClusterObj ) ) {
				javafxContainer = (IGiKbClusterObj)focus;
			}
			else {
				javafxContainer = null;
			}
			tabViewComponentsSysClusterListPane = javafxSchema.getSysClusterFactory().newListPane( cfFormManager, javafxContainer, null, dataCollection, new RefreshComponentsSysClusterList(), false );
		}
		return( tabViewComponentsSysClusterListPane );
	}

	public void setPaneMode( CFPane.PaneMode value ) {
		CFPane.PaneMode oldMode = getPaneMode();
		super.setPaneMode( value );
		if( tabViewComponentsHostNodeListPane != null ) {
			((IGiKbJavaFXHostNodePaneCommon)tabViewComponentsHostNodeListPane).setPaneMode( value );
		}
		if( tabViewComponentsTenantListPane != null ) {
			((IGiKbJavaFXTenantPaneCommon)tabViewComponentsTenantListPane).setPaneMode( value );
		}
		if( tabViewComponentsSecAppListPane != null ) {
			((IGiKbJavaFXSecAppPaneCommon)tabViewComponentsSecAppListPane).setPaneMode( value );
		}
		if( tabViewComponentsSecGroupListPane != null ) {
			((IGiKbJavaFXSecGroupPaneCommon)tabViewComponentsSecGroupListPane).setPaneMode( value );
		}
		if( tabViewComponentsSysClusterListPane != null ) {
			((IGiKbJavaFXSysClusterPaneCommon)tabViewComponentsSysClusterListPane).setPaneMode( value );
		}
	}
}
