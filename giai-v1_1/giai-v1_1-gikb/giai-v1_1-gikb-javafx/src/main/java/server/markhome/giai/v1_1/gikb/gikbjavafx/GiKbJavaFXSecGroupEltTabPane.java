// Description: Java 25 JavaFX Element TabPane implementation for SecGroup.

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
 *	GiKbJavaFXSecGroupEltTabPane JavaFX Element TabPane implementation
 *	for SecGroup.
 */
public class GiKbJavaFXSecGroupEltTabPane
extends CFTabPane
implements IGiKbJavaFXSecGroupPaneCommon
{
	protected ICFFormManager cfFormManager = null;
	protected IGiKbJavaFXSchema javafxSchema = null;
	protected boolean javafxIsInitializing = true;
	public final String LABEL_TabComponentsIncludeList = "Optional Components Sub Group";
	protected CFTab tabComponentsInclude = null;
	public final String LABEL_TabComponentsMemberList = "Optional Components Group Member";
	protected CFTab tabComponentsMember = null;
	public final String LABEL_TabChildrenIncByGroupList = "Required Children Included By Group";
	protected CFTab tabChildrenIncByGroup = null;
	public final String LABEL_TabComponentsFormList = "Optional Components Group Form Permission";
	protected CFTab tabComponentsForm = null;
	protected CFBorderPane tabViewComponentsIncludeListPane = null;
	protected CFBorderPane tabViewComponentsMemberListPane = null;
	protected CFBorderPane tabViewChildrenIncByGroupListPane = null;
	protected CFBorderPane tabViewComponentsFormListPane = null;

	public GiKbJavaFXSecGroupEltTabPane( ICFFormManager formManager, IGiKbJavaFXSchema argSchema, IGiKbSecGroupObj argFocus ) {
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
		setJavaFXFocusAsSecGroup( argFocus );
		// Wire the newly constructed Panes/Tabs to this TabPane
		tabComponentsInclude = new CFTab();
		tabComponentsInclude.setText( LABEL_TabComponentsIncludeList );
		tabComponentsInclude.setContent( getTabViewComponentsIncludeListPane() );
		getTabs().add( tabComponentsInclude );
		tabComponentsMember = new CFTab();
		tabComponentsMember.setText( LABEL_TabComponentsMemberList );
		tabComponentsMember.setContent( getTabViewComponentsMemberListPane() );
		getTabs().add( tabComponentsMember );
		tabChildrenIncByGroup = new CFTab();
		tabChildrenIncByGroup.setText( LABEL_TabChildrenIncByGroupList );
		tabChildrenIncByGroup.setContent( getTabViewChildrenIncByGroupListPane() );
		getTabs().add( tabChildrenIncByGroup );
		tabComponentsForm = new CFTab();
		tabComponentsForm.setText( LABEL_TabComponentsFormList );
		tabComponentsForm.setContent( getTabViewComponentsFormListPane() );
		getTabs().add( tabComponentsForm );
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
		if( ( value == null ) || ( value instanceof IGiKbSecGroupObj ) ) {
			super.setJavaFXFocus( value );
		}
		else {
			throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
				S_ProcName,
				"value",
				value,
				"IGiKbSecGroupObj" );
		}
	}

	public void setJavaFXFocusAsSecGroup( IGiKbSecGroupObj value ) {
		setJavaFXFocus( value );
	}

	public IGiKbSecGroupObj getJavaFXFocusAsSecGroup() {
		return( (IGiKbSecGroupObj)getJavaFXFocus() );
	}

	protected class RefreshComponentsIncludeList
	implements ICFRefreshCallback
	{
		public RefreshComponentsIncludeList() {
		}

		public void refreshMe() {
			Collection<IGiKbSecGrpIncObj> dataCollection;
			IGiKbSecGroupObj focus = (IGiKbSecGroupObj)getJavaFXFocusAsSecGroup();
			if( focus != null ) {
				dataCollection = focus.getOptionalComponentsInclude( javafxIsInitializing );
			}
			else {
				dataCollection = null;
			}
			CFBorderPane pane = getTabViewComponentsIncludeListPane();
			IGiKbJavaFXSecGrpIncPaneList jpList = (IGiKbJavaFXSecGrpIncPaneList)pane;
			jpList.setJavaFXDataCollection( dataCollection );
		}
	}

	public CFBorderPane getTabViewComponentsIncludeListPane() {
		if( tabViewComponentsIncludeListPane == null ) {
			IGiKbSecGroupObj focus = (IGiKbSecGroupObj)getJavaFXFocusAsSecGroup();
			IGiKbSecGroupObj javafxContainer;
			if( ( focus != null ) && ( focus instanceof IGiKbSecGroupObj ) ) {
				javafxContainer = (IGiKbSecGroupObj)focus;
			}
			else {
				javafxContainer = null;
			}
			tabViewComponentsIncludeListPane = javafxSchema.getSecGrpIncFactory().newListPane( cfFormManager, javafxContainer, null, dataCollection, new RefreshComponentsIncludeList(), false );
		}
		return( tabViewComponentsIncludeListPane );
	}

	protected class RefreshComponentsMemberList
	implements ICFRefreshCallback
	{
		public RefreshComponentsMemberList() {
		}

		public void refreshMe() {
			Collection<IGiKbSecGrpMembObj> dataCollection;
			IGiKbSecGroupObj focus = (IGiKbSecGroupObj)getJavaFXFocusAsSecGroup();
			if( focus != null ) {
				dataCollection = focus.getOptionalComponentsMember( javafxIsInitializing );
			}
			else {
				dataCollection = null;
			}
			CFBorderPane pane = getTabViewComponentsMemberListPane();
			IGiKbJavaFXSecGrpMembPaneList jpList = (IGiKbJavaFXSecGrpMembPaneList)pane;
			jpList.setJavaFXDataCollection( dataCollection );
		}
	}

	public CFBorderPane getTabViewComponentsMemberListPane() {
		if( tabViewComponentsMemberListPane == null ) {
			IGiKbSecGroupObj focus = (IGiKbSecGroupObj)getJavaFXFocusAsSecGroup();
			IGiKbSecGroupObj javafxContainer;
			if( ( focus != null ) && ( focus instanceof IGiKbSecGroupObj ) ) {
				javafxContainer = (IGiKbSecGroupObj)focus;
			}
			else {
				javafxContainer = null;
			}
			tabViewComponentsMemberListPane = javafxSchema.getSecGrpMembFactory().newListPane( cfFormManager, javafxContainer, null, dataCollection, new RefreshComponentsMemberList(), false );
		}
		return( tabViewComponentsMemberListPane );
	}

	protected class RefreshChildrenIncByGroupList
	implements ICFRefreshCallback
	{
		public RefreshChildrenIncByGroupList() {
		}

		public void refreshMe() {
			Collection<IGiKbSecGrpIncObj> dataCollection;
			IGiKbSecGroupObj focus = (IGiKbSecGroupObj)getJavaFXFocusAsSecGroup();
			if( focus != null ) {
				dataCollection = focus.getRequiredChildrenIncByGroup( javafxIsInitializing );
			}
			else {
				dataCollection = null;
			}
			CFBorderPane pane = getTabViewChildrenIncByGroupListPane();
			IGiKbJavaFXSecGrpIncPaneList jpList = (IGiKbJavaFXSecGrpIncPaneList)pane;
			jpList.setJavaFXDataCollection( dataCollection );
		}
	}

	public CFBorderPane getTabViewChildrenIncByGroupListPane() {
		if( tabViewChildrenIncByGroupListPane == null ) {
			IGiKbSecGroupObj focus = (IGiKbSecGroupObj)getJavaFXFocusAsSecGroup();
			IGiKbSecGroupObj javafxContainer;
			if( ( focus != null ) && ( focus instanceof IGiKbSecGroupObj ) ) {
				javafxContainer = (IGiKbSecGroupObj)focus;
			}
			else {
				javafxContainer = null;
			}
			tabViewChildrenIncByGroupListPane = javafxSchema.getSecGrpIncFactory().newListPane( cfFormManager, javafxContainer, null, dataCollection, new RefreshChildrenIncByGroupList(), false );
		}
		return( tabViewChildrenIncByGroupListPane );
	}

	protected class RefreshComponentsFormList
	implements ICFRefreshCallback
	{
		public RefreshComponentsFormList() {
		}

		public void refreshMe() {
			Collection<IGiKbSecGroupFormObj> dataCollection;
			IGiKbSecGroupObj focus = (IGiKbSecGroupObj)getJavaFXFocusAsSecGroup();
			if( focus != null ) {
				dataCollection = focus.getOptionalComponentsForm( javafxIsInitializing );
			}
			else {
				dataCollection = null;
			}
			CFBorderPane pane = getTabViewComponentsFormListPane();
			IGiKbJavaFXSecGroupFormPaneList jpList = (IGiKbJavaFXSecGroupFormPaneList)pane;
			jpList.setJavaFXDataCollection( dataCollection );
		}
	}

	public CFBorderPane getTabViewComponentsFormListPane() {
		if( tabViewComponentsFormListPane == null ) {
			IGiKbSecGroupObj focus = (IGiKbSecGroupObj)getJavaFXFocusAsSecGroup();
			IGiKbSecGroupObj javafxContainer;
			if( ( focus != null ) && ( focus instanceof IGiKbSecGroupObj ) ) {
				javafxContainer = (IGiKbSecGroupObj)focus;
			}
			else {
				javafxContainer = null;
			}
			tabViewComponentsFormListPane = javafxSchema.getSecGroupFormFactory().newListPane( cfFormManager, javafxContainer, null, dataCollection, new RefreshComponentsFormList(), false );
		}
		return( tabViewComponentsFormListPane );
	}

	public void setPaneMode( CFPane.PaneMode value ) {
		CFPane.PaneMode oldMode = getPaneMode();
		super.setPaneMode( value );
		if( tabViewComponentsIncludeListPane != null ) {
			((IGiKbJavaFXSecGrpIncPaneCommon)tabViewComponentsIncludeListPane).setPaneMode( value );
		}
		if( tabViewComponentsMemberListPane != null ) {
			((IGiKbJavaFXSecGrpMembPaneCommon)tabViewComponentsMemberListPane).setPaneMode( value );
		}
		if( tabViewChildrenIncByGroupListPane != null ) {
			((IGiKbJavaFXSecGrpIncPaneCommon)tabViewChildrenIncByGroupListPane).setPaneMode( value );
		}
		if( tabViewComponentsFormListPane != null ) {
			((IGiKbJavaFXSecGroupFormPaneCommon)tabViewComponentsFormListPane).setPaneMode( value );
		}
	}
}
