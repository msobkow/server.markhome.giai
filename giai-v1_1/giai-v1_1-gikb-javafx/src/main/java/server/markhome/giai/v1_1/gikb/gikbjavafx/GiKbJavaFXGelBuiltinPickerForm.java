// Description: Java 25 JavaFX Picker Form implementation for GelBuiltin.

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
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.Inz;
import server.markhome.cf.javafx.*;
import org.apache.commons.codec.binaryCFCore64;
import server.markhome.giai.v1_1.gikb.gikb.*;
import server.markhome.giai.v1_1.gikb.gikbobj.*;

/**
 *	GiKbJavaFXGelBuiltinPickerForm JavaFX Picker Form implementation
 *	for GelBuiltin.
 */
public class GiKbJavaFXGelBuiltinPickerForm
extends CFBorderPane
implements IGiKbJavaFXGelBuiltinPaneList,
	ICFForm
{
	protected ICFFormManager cfFormManager = null;
	protected CFBorderPane javafxPickerPane = null;
	protected IGiKbJavaFXSchema javafxSchema = null;
	protected Collection<IGiKbGelBuiltinObj> javafxDataCollection = null;

	public GiKbJavaFXGelBuiltinPickerForm( ICFFormManager formManager,
		IGiKbJavaFXSchema argSchema,
		IGiKbGelBuiltinObj argFocus,
		IGiKbGelCacheObj argContainer,
		Collection<IGiKbGelBuiltinObj> argDataCollection,
		IGiKbJavaFXGelBuiltinChosen whenChosen )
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
		// argFocus is optional; focus may be set later during execution as
		// conditions of the runtime change.
		javafxSchema = argSchema;
		javafxPickerPane = argSchema.getGelBuiltinFactory().newPickerPane( cfFormManager, argFocus, argContainer, argDataCollection, whenChosen );
		setJavaFXFocusAsGelBuiltin( argFocus );
		setJavaFXDataCollection( argDataCollection );
		setJavaFXContainer( argContainer );
		setCenter( javafxPickerPane );
		setPaneMode( CFPane.PaneMode.View );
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

	public void forceCancelAndClose() {
		if( cfFormManager != null ) {
			if( cfFormManager.getCurrentForm() == this ) {
				cfFormManager.closeCurrentForm();
			}
		}
	}

	public IGiKbJavaFXSchema getJavaFXSchema() {
		return( javafxSchema );
	}

	public void setJavaFXFocus( ICFLibAnyObj value ) {
		final String S_ProcName = "setJavaFXFocus";
		if( ( value == null ) || ( value instanceof IGiKbGelBuiltinObj ) ) {
			super.setJavaFXFocus( value );
		}
		else {
			throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
				S_ProcName,
				"value",
				value,
				"IGiKbGelBuiltinObj" );
		}
		((IGiKbJavaFXGelBuiltinPaneCommon)javafxPickerPane).setJavaFXFocus( (IGiKbGelBuiltinObj)value );
	}

	public IGiKbGelBuiltinObj getJavaFXFocusAsGelBuiltin() {
		return( (IGiKbGelBuiltinObj)getJavaFXFocus() );
	}

	public void setJavaFXFocusAsGelBuiltin( IGiKbGelBuiltinObj value ) {
		setJavaFXFocus( value );
	}

	public Collection<IGiKbGelBuiltinObj> getJavaFXDataCollection() {
		IGiKbJavaFXGelBuiltinPaneList jplPicker = (IGiKbJavaFXGelBuiltinPaneList)javafxPickerPane;
		Collection<IGiKbGelBuiltinObj> cltn = jplPicker.getJavaFXDataCollection();
		return( cltn );
	}

	public void setJavaFXDataCollection( Collection<IGiKbGelBuiltinObj> value ) {
		IGiKbJavaFXGelBuiltinPaneList jplPicker = (IGiKbJavaFXGelBuiltinPaneList)javafxPickerPane;
		jplPicker.setJavaFXDataCollection( value );
	}

	public void setPaneMode( CFPane.PaneMode value ) {
		final String S_ProcName = "setPaneMode";
		CFPane.PaneMode oldValue = getPaneMode();
		if( oldValue == value ) {
			return;
		}
		if( value != CFPane.PaneMode.View ) {
			throw IYCFUsageException.getService().getInstance( getClass(),
				S_ProcName,
				Inz.x("cflibjavafx.common.PickerFormModes"),
				Inz.s("cflibjavafx.common.PickerFormModes") );
		}
		super.setPaneMode( value );
		if( javafxPickerPane != null ) {
			IGiKbJavaFXGelBuiltinPaneCommon jpanelCommon = (IGiKbJavaFXGelBuiltinPaneCommon)javafxPickerPane;
			jpanelCommon.setPaneMode( value );
		}
	}

	public IGiKbGelCacheObj getJavaFXContainer() {
		IGiKbJavaFXGelBuiltinPaneList jplPicker = (IGiKbJavaFXGelBuiltinPaneList)javafxPickerPane;
		IGiKbGelCacheObj cnt = jplPicker.getJavaFXContainer();
		return( cnt );
	}

	public void setJavaFXContainer( IGiKbGelCacheObj value ) {
		IGiKbJavaFXGelBuiltinPaneList jplPicker = (IGiKbJavaFXGelBuiltinPaneList)javafxPickerPane;
		jplPicker.setJavaFXContainer( value );
	}
}
