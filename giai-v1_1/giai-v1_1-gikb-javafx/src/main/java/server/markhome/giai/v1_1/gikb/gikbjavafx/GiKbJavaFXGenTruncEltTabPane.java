// Description: Java 25 JavaFX Element TabPane implementation for GenTrunc.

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
 *	GiKbJavaFXGenTruncEltTabPane JavaFX Element TabPane implementation
 *	for GenTrunc.
 */
public class GiKbJavaFXGenTruncEltTabPane
extends CFTabPane
implements IGiKbJavaFXGenTruncPaneCommon
{
	protected ICFFormManager cfFormManager = null;
	protected IGiKbJavaFXSchema javafxSchema = null;
	protected boolean javafxIsInitializing = true;
	public final String LABEL_TabComponentsGelExecAttr = "Optional Components GEL Executable";
	protected CFTab tabComponentsGelExec = null;
	public final String LABEL_TabComponentsBodyGelAttr = "Optional Components GEL Executable";
	protected CFTab tabComponentsBodyGel = null;
	protected ScrollPane tabViewComponentsGelExecAttrScrollPane = null;
	protected CFGridPane tabViewComponentsGelExecAttrPane = null;
	protected ScrollPane tabViewComponentsBodyGelAttrScrollPane = null;
	protected CFGridPane tabViewComponentsBodyGelAttrPane = null;

	public GiKbJavaFXGenTruncEltTabPane( ICFFormManager formManager, IGiKbJavaFXSchema argSchema, IGiKbGenTruncObj argFocus ) {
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
		setJavaFXFocusAsGenTrunc( argFocus );
		// Wire the newly constructed Panes/Tabs to this TabPane
		tabComponentsGelExec = new CFTab();
		tabComponentsGelExec.setText( LABEL_TabComponentsGelExecAttr );
		tabComponentsGelExec.setContent( getTabViewComponentsGelExecAttrScrollPane() );
		getTabs().add( tabComponentsGelExec );
		tabComponentsBodyGel = new CFTab();
		tabComponentsBodyGel.setText( LABEL_TabComponentsBodyGelAttr );
		tabComponentsBodyGel.setContent( getTabViewComponentsBodyGelAttrScrollPane() );
		getTabs().add( tabComponentsBodyGel );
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
		if( ( value == null ) || ( value instanceof IGiKbGenTruncObj ) ) {
			super.setJavaFXFocus( value );
		}
		else {
			throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
				S_ProcName,
				"value",
				value,
				"IGiKbGenTruncObj" );
		}
	}

	public void setJavaFXFocusAsGenTrunc( IGiKbGenTruncObj value ) {
		setJavaFXFocus( value );
	}

	public IGiKbGenTruncObj getJavaFXFocusAsGenTrunc() {
		return( (IGiKbGenTruncObj)getJavaFXFocus() );
	}

	public ScrollPane getTabViewComponentsGelExecAttrScrollPane() {
		if( tabViewComponentsGelExecAttrScrollPane == null ) {
			IGiKbGenTruncObj focus = (IGiKbGenTruncObj)getJavaFXFocusAsGenTrunc();
			IGiKbGelExecutableObj refGelExec =
				( focus != null )
					? focus.getOptionalComponentsGelExec()
					: null;
			tabViewComponentsGelExecAttrPane = javafxSchema.getGelExecutableFactory().newAttrPane( cfFormManager, refGelExec );
			tabViewComponentsGelExecAttrScrollPane = new ScrollPane();
			tabViewComponentsGelExecAttrScrollPane.setFitToWidth( true );
			tabViewComponentsGelExecAttrScrollPane.setHbarPolicy( ScrollBarPolicy.NEVER );
			tabViewComponentsGelExecAttrScrollPane.setVbarPolicy( ScrollBarPolicy.AS_NEEDED );
			tabViewComponentsGelExecAttrScrollPane.setContent( tabViewComponentsGelExecAttrPane );
		}
		return( tabViewComponentsGelExecAttrScrollPane );
	}

	public ScrollPane getTabViewComponentsBodyGelAttrScrollPane() {
		if( tabViewComponentsBodyGelAttrScrollPane == null ) {
			IGiKbGenTruncObj focus = (IGiKbGenTruncObj)getJavaFXFocusAsGenTrunc();
			IGiKbGelExecutableObj refBodyGel =
				( focus != null )
					? focus.getOptionalComponentsBodyGel()
					: null;
			tabViewComponentsBodyGelAttrPane = javafxSchema.getGelExecutableFactory().newAttrPane( cfFormManager, refBodyGel );
			tabViewComponentsBodyGelAttrScrollPane = new ScrollPane();
			tabViewComponentsBodyGelAttrScrollPane.setFitToWidth( true );
			tabViewComponentsBodyGelAttrScrollPane.setHbarPolicy( ScrollBarPolicy.NEVER );
			tabViewComponentsBodyGelAttrScrollPane.setVbarPolicy( ScrollBarPolicy.AS_NEEDED );
			tabViewComponentsBodyGelAttrScrollPane.setContent( tabViewComponentsBodyGelAttrPane );
		}
		return( tabViewComponentsBodyGelAttrScrollPane );
	}

	public void setPaneMode( CFPane.PaneMode value ) {
		CFPane.PaneMode oldMode = getPaneMode();
		super.setPaneMode( value );
	if( tabViewComponentsGelExecAttrPane != null ) {
		((IGiKbJavaFXGelExecutablePaneCommon)tabViewComponentsGelExecAttrPane).setPaneMode( CFPane.PaneMode.View );
	}
	if( tabViewComponentsBodyGelAttrPane != null ) {
		((IGiKbJavaFXGelExecutablePaneCommon)tabViewComponentsBodyGelAttrPane).setPaneMode( CFPane.PaneMode.View );
	}
	}
}
