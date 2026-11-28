// Description: Java 25 JavaFX Element TabPane implementation for GelExecutable.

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
 *	GiKbJavaFXGelExecutableEltTabPane JavaFX Element TabPane implementation
 *	for GelExecutable.
 */
public class GiKbJavaFXGelExecutableEltTabPane
extends CFTabPane
implements IGiKbJavaFXGelExecutablePaneCommon
{
	protected ICFFormManager cfFormManager = null;
	protected IGiKbJavaFXSchema javafxSchema = null;
	protected boolean javafxIsInitializing = true;
	public final String LABEL_TabChildrenCallsList = "Optional Children GEL Call Instructions";
	protected CFTab tabChildrenCalls = null;
	protected CFBorderPane tabViewChildrenCallsListPane = null;

	public GiKbJavaFXGelExecutableEltTabPane( ICFFormManager formManager, IGiKbJavaFXSchema argSchema, IGiKbGelExecutableObj argFocus ) {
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
		setJavaFXFocusAsGelExecutable( argFocus );
		// Wire the newly constructed Panes/Tabs to this TabPane
		tabChildrenCalls = new CFTab();
		tabChildrenCalls.setText( LABEL_TabChildrenCallsList );
		tabChildrenCalls.setContent( getTabViewChildrenCallsListPane() );
		getTabs().add( tabChildrenCalls );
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
	}

	public void setJavaFXFocusAsGelExecutable( IGiKbGelExecutableObj value ) {
		setJavaFXFocus( value );
	}

	public IGiKbGelExecutableObj getJavaFXFocusAsGelExecutable() {
		return( (IGiKbGelExecutableObj)getJavaFXFocus() );
	}

	protected class RefreshChildrenCallsList
	implements ICFRefreshCallback
	{
		public RefreshChildrenCallsList() {
		}

		public void refreshMe() {
			Collection<IGiKbGelCallObj> dataCollection;
			IGiKbGelExecutableObj focus = (IGiKbGelExecutableObj)getJavaFXFocusAsGelExecutable();
			if( focus != null ) {
				dataCollection = focus.getOptionalChildrenCalls( javafxIsInitializing );
			}
			else {
				dataCollection = null;
			}
			CFBorderPane pane = getTabViewChildrenCallsListPane();
			IGiKbJavaFXGelCallPaneList jpList = (IGiKbJavaFXGelCallPaneList)pane;
			jpList.setJavaFXDataCollection( dataCollection );
		}
	}

	public CFBorderPane getTabViewChildrenCallsListPane() {
		if( tabViewChildrenCallsListPane == null ) {
			IGiKbGelExecutableObj focus = (IGiKbGelExecutableObj)getJavaFXFocusAsGelExecutable();
			IGiKbGelCacheObj javafxContainer;
			if( ( focus != null ) && ( focus instanceof IGiKbGelCacheObj ) ) {
				javafxContainer = (IGiKbGelCacheObj)focus;
			}
			else {
				javafxContainer = null;
			}
			tabViewChildrenCallsListPane = javafxSchema.getGelCallFactory().newListPane( cfFormManager, javafxContainer, null, dataCollection, new RefreshChildrenCallsList(), false );
		}
		return( tabViewChildrenCallsListPane );
	}

	public void setPaneMode( CFPane.PaneMode value ) {
		CFPane.PaneMode oldMode = getPaneMode();
		super.setPaneMode( value );
		if( tabViewChildrenCallsListPane != null ) {
			((IGiKbJavaFXGelCallPaneCommon)tabViewChildrenCallsListPane).setPaneMode( value );
		}
	}
}
