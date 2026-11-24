// Description: Java 25 JavaFX Element TabPane implementation for SecUser.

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
 *	GiKbJavaFXSecUserEltTabPane JavaFX Element TabPane implementation
 *	for SecUser.
 */
public class GiKbJavaFXSecUserEltTabPane
extends CFTabPane
implements IGiKbJavaFXSecUserPaneCommon
{
	protected ICFFormManager cfFormManager = null;
	protected IGiKbJavaFXSchema javafxSchema = null;
	protected boolean javafxIsInitializing = true;
	public final String LABEL_TabComponentsSecDevList = "Optional Components Security Device";
	protected CFTab tabComponentsSecDev = null;
	public final String LABEL_TabComponentsSecSessList = "Optional Components Security Session";
	protected CFTab tabComponentsSecSess = null;
	public final String LABEL_TabChildrenSecProxyList = "Optional Children Security Proxy Session";
	protected CFTab tabChildrenSecProxy = null;
	public final String LABEL_TabChildrenSecGrpMembList = "Optional Children Security Group Members";
	protected CFTab tabChildrenSecGrpMemb = null;
	public final String LABEL_TabChildrenTSecGrpMembList = "Optional Children Tenant Security Group Members";
	protected CFTab tabChildrenTSecGrpMemb = null;
	protected CFBorderPane tabViewComponentsSecDevListPane = null;
	protected CFBorderPane tabViewComponentsSecSessListPane = null;
	protected CFBorderPane tabViewChildrenSecProxyListPane = null;
	protected CFBorderPane tabViewChildrenSecGrpMembListPane = null;
	protected CFBorderPane tabViewChildrenTSecGrpMembListPane = null;

	public GiKbJavaFXSecUserEltTabPane( ICFFormManager formManager, IGiKbJavaFXSchema argSchema, IGiKbSecUserObj argFocus ) {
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
		setJavaFXFocusAsSecUser( argFocus );
		// Wire the newly constructed Panes/Tabs to this TabPane
		tabComponentsSecDev = new CFTab();
		tabComponentsSecDev.setText( LABEL_TabComponentsSecDevList );
		tabComponentsSecDev.setContent( getTabViewComponentsSecDevListPane() );
		getTabs().add( tabComponentsSecDev );
		tabComponentsSecSess = new CFTab();
		tabComponentsSecSess.setText( LABEL_TabComponentsSecSessList );
		tabComponentsSecSess.setContent( getTabViewComponentsSecSessListPane() );
		getTabs().add( tabComponentsSecSess );
		tabChildrenSecProxy = new CFTab();
		tabChildrenSecProxy.setText( LABEL_TabChildrenSecProxyList );
		tabChildrenSecProxy.setContent( getTabViewChildrenSecProxyListPane() );
		getTabs().add( tabChildrenSecProxy );
		tabChildrenSecGrpMemb = new CFTab();
		tabChildrenSecGrpMemb.setText( LABEL_TabChildrenSecGrpMembList );
		tabChildrenSecGrpMemb.setContent( getTabViewChildrenSecGrpMembListPane() );
		getTabs().add( tabChildrenSecGrpMemb );
		tabChildrenTSecGrpMemb = new CFTab();
		tabChildrenTSecGrpMemb.setText( LABEL_TabChildrenTSecGrpMembList );
		tabChildrenTSecGrpMemb.setContent( getTabViewChildrenTSecGrpMembListPane() );
		getTabs().add( tabChildrenTSecGrpMemb );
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
		if( ( value == null ) || ( value instanceof IGiKbSecUserObj ) ) {
			super.setJavaFXFocus( value );
		}
		else {
			throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
				S_ProcName,
				"value",
				value,
				"IGiKbSecUserObj" );
		}
	}

	public void setJavaFXFocusAsSecUser( IGiKbSecUserObj value ) {
		setJavaFXFocus( value );
	}

	public IGiKbSecUserObj getJavaFXFocusAsSecUser() {
		return( (IGiKbSecUserObj)getJavaFXFocus() );
	}

	protected class RefreshComponentsSecDevList
	implements ICFRefreshCallback
	{
		public RefreshComponentsSecDevList() {
		}

		public void refreshMe() {
			Collection<IGiKbSecDeviceObj> dataCollection;
			IGiKbSecUserObj focus = (IGiKbSecUserObj)getJavaFXFocusAsSecUser();
			if( focus != null ) {
				dataCollection = focus.getOptionalComponentsSecDev( javafxIsInitializing );
			}
			else {
				dataCollection = null;
			}
			CFBorderPane pane = getTabViewComponentsSecDevListPane();
			IGiKbJavaFXSecDevicePaneList jpList = (IGiKbJavaFXSecDevicePaneList)pane;
			jpList.setJavaFXDataCollection( dataCollection );
		}
	}

	public CFBorderPane getTabViewComponentsSecDevListPane() {
		if( tabViewComponentsSecDevListPane == null ) {
			IGiKbSecUserObj focus = (IGiKbSecUserObj)getJavaFXFocusAsSecUser();
			IGiKbSecUserObj javafxContainer;
			if( ( focus != null ) && ( focus instanceof IGiKbSecUserObj ) ) {
				javafxContainer = (IGiKbSecUserObj)focus;
			}
			else {
				javafxContainer = null;
			}
			tabViewComponentsSecDevListPane = javafxSchema.getSecDeviceFactory().newListPane( cfFormManager, javafxContainer, null, dataCollection, new RefreshComponentsSecDevList(), false );
		}
		return( tabViewComponentsSecDevListPane );
	}

	protected class RefreshComponentsSecSessList
	implements ICFRefreshCallback
	{
		public RefreshComponentsSecSessList() {
		}

		public void refreshMe() {
			Collection<IGiKbSecSessionObj> dataCollection;
			IGiKbSecUserObj focus = (IGiKbSecUserObj)getJavaFXFocusAsSecUser();
			if( focus != null ) {
				dataCollection = focus.getOptionalComponentsSecSess( javafxIsInitializing );
			}
			else {
				dataCollection = null;
			}
			CFBorderPane pane = getTabViewComponentsSecSessListPane();
			IGiKbJavaFXSecSessionPaneList jpList = (IGiKbJavaFXSecSessionPaneList)pane;
			jpList.setJavaFXDataCollection( dataCollection );
		}
	}

	public CFBorderPane getTabViewComponentsSecSessListPane() {
		if( tabViewComponentsSecSessListPane == null ) {
			IGiKbSecUserObj focus = (IGiKbSecUserObj)getJavaFXFocusAsSecUser();
			IGiKbSecUserObj javafxContainer;
			if( ( focus != null ) && ( focus instanceof IGiKbSecUserObj ) ) {
				javafxContainer = (IGiKbSecUserObj)focus;
			}
			else {
				javafxContainer = null;
			}
			tabViewComponentsSecSessListPane = javafxSchema.getSecSessionFactory().newListPane( cfFormManager, javafxContainer, null, dataCollection, new RefreshComponentsSecSessList(), false );
		}
		return( tabViewComponentsSecSessListPane );
	}

	protected class RefreshChildrenSecProxyList
	implements ICFRefreshCallback
	{
		public RefreshChildrenSecProxyList() {
		}

		public void refreshMe() {
			Collection<IGiKbSecSessionObj> dataCollection;
			IGiKbSecUserObj focus = (IGiKbSecUserObj)getJavaFXFocusAsSecUser();
			if( focus != null ) {
				dataCollection = focus.getOptionalChildrenSecProxy( javafxIsInitializing );
			}
			else {
				dataCollection = null;
			}
			CFBorderPane pane = getTabViewChildrenSecProxyListPane();
			IGiKbJavaFXSecSessionPaneList jpList = (IGiKbJavaFXSecSessionPaneList)pane;
			jpList.setJavaFXDataCollection( dataCollection );
		}
	}

	public CFBorderPane getTabViewChildrenSecProxyListPane() {
		if( tabViewChildrenSecProxyListPane == null ) {
			IGiKbSecUserObj focus = (IGiKbSecUserObj)getJavaFXFocusAsSecUser();
			IGiKbSecUserObj javafxContainer;
			if( ( focus != null ) && ( focus instanceof IGiKbSecUserObj ) ) {
				javafxContainer = (IGiKbSecUserObj)focus;
			}
			else {
				javafxContainer = null;
			}
			tabViewChildrenSecProxyListPane = javafxSchema.getSecSessionFactory().newListPane( cfFormManager, javafxContainer, null, dataCollection, new RefreshChildrenSecProxyList(), false );
		}
		return( tabViewChildrenSecProxyListPane );
	}

	protected class RefreshChildrenSecGrpMembList
	implements ICFRefreshCallback
	{
		public RefreshChildrenSecGrpMembList() {
		}

		public void refreshMe() {
			Collection<IGiKbSecGrpMembObj> dataCollection;
			IGiKbSecUserObj focus = (IGiKbSecUserObj)getJavaFXFocusAsSecUser();
			if( focus != null ) {
				dataCollection = focus.getOptionalChildrenSecGrpMemb( javafxIsInitializing );
			}
			else {
				dataCollection = null;
			}
			CFBorderPane pane = getTabViewChildrenSecGrpMembListPane();
			IGiKbJavaFXSecGrpMembPaneList jpList = (IGiKbJavaFXSecGrpMembPaneList)pane;
			jpList.setJavaFXDataCollection( dataCollection );
		}
	}

	public CFBorderPane getTabViewChildrenSecGrpMembListPane() {
		if( tabViewChildrenSecGrpMembListPane == null ) {
			IGiKbSecUserObj focus = (IGiKbSecUserObj)getJavaFXFocusAsSecUser();
			IGiKbSecGroupObj javafxContainer;
			if( ( focus != null ) && ( focus instanceof IGiKbSecGroupObj ) ) {
				javafxContainer = (IGiKbSecGroupObj)focus;
			}
			else {
				javafxContainer = null;
			}
			tabViewChildrenSecGrpMembListPane = javafxSchema.getSecGrpMembFactory().newListPane( cfFormManager, javafxContainer, null, dataCollection, new RefreshChildrenSecGrpMembList(), false );
		}
		return( tabViewChildrenSecGrpMembListPane );
	}

	protected class RefreshChildrenTSecGrpMembList
	implements ICFRefreshCallback
	{
		public RefreshChildrenTSecGrpMembList() {
		}

		public void refreshMe() {
			Collection<IGiKbTSecGrpMembObj> dataCollection;
			IGiKbSecUserObj focus = (IGiKbSecUserObj)getJavaFXFocusAsSecUser();
			if( focus != null ) {
				dataCollection = focus.getOptionalChildrenTSecGrpMemb( javafxIsInitializing );
			}
			else {
				dataCollection = null;
			}
			CFBorderPane pane = getTabViewChildrenTSecGrpMembListPane();
			IGiKbJavaFXTSecGrpMembPaneList jpList = (IGiKbJavaFXTSecGrpMembPaneList)pane;
			jpList.setJavaFXDataCollection( dataCollection );
		}
	}

	public CFBorderPane getTabViewChildrenTSecGrpMembListPane() {
		if( tabViewChildrenTSecGrpMembListPane == null ) {
			IGiKbSecUserObj focus = (IGiKbSecUserObj)getJavaFXFocusAsSecUser();
			IGiKbTSecGroupObj javafxContainer;
			if( ( focus != null ) && ( focus instanceof IGiKbTSecGroupObj ) ) {
				javafxContainer = (IGiKbTSecGroupObj)focus;
			}
			else {
				javafxContainer = null;
			}
			tabViewChildrenTSecGrpMembListPane = javafxSchema.getTSecGrpMembFactory().newListPane( cfFormManager, javafxContainer, null, dataCollection, new RefreshChildrenTSecGrpMembList(), false );
		}
		return( tabViewChildrenTSecGrpMembListPane );
	}

	public void setPaneMode( CFPane.PaneMode value ) {
		CFPane.PaneMode oldMode = getPaneMode();
		super.setPaneMode( value );
		if( tabViewComponentsSecDevListPane != null ) {
			((IGiKbJavaFXSecDevicePaneCommon)tabViewComponentsSecDevListPane).setPaneMode( value );
		}
		if( tabViewComponentsSecSessListPane != null ) {
			((IGiKbJavaFXSecSessionPaneCommon)tabViewComponentsSecSessListPane).setPaneMode( value );
		}
		if( tabViewChildrenSecProxyListPane != null ) {
			((IGiKbJavaFXSecSessionPaneCommon)tabViewChildrenSecProxyListPane).setPaneMode( value );
		}
		if( tabViewChildrenSecGrpMembListPane != null ) {
			((IGiKbJavaFXSecGrpMembPaneCommon)tabViewChildrenSecGrpMembListPane).setPaneMode( value );
		}
		if( tabViewChildrenTSecGrpMembListPane != null ) {
			((IGiKbJavaFXTSecGrpMembPaneCommon)tabViewChildrenTSecGrpMembListPane).setPaneMode( value );
		}
	}
}
