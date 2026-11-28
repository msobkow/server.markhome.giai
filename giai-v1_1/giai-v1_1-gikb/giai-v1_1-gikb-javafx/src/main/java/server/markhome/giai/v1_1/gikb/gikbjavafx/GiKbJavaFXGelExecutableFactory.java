// Description: Java 25 JavaFX Display Element Factory for GelExecutable.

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
 *	GiKbJavaFXGelExecutableFactory JavaFX Display Element Factory
 *	for GelExecutable.
 */
public class GiKbJavaFXGelExecutableFactory
implements IGiKbJavaFXGelExecutableFactory
{
	protected IGiKbJavaFXSchema javafxSchema = null;

	public GiKbJavaFXGelExecutableFactory( IGiKbJavaFXSchema argSchema ) {
		final String S_ProcName = "construct-schema";
		if( argSchema == null ) {
			throw IYCFNullArgumentException.getService().getInstance( this.getClass(),
				S_ProcName,
				1,
				"argSchema" );
		}
		javafxSchema = argSchema;
	}

	public CFGridPane newAttrPane( ICFFormManager formManager, IGiKbGelExecutableObj argFocus ) {
		GiKbJavaFXGelExecutableAttrPane retnew = new GiKbJavaFXGelExecutableAttrPane( formManager, javafxSchema, argFocus );
		return( retnew );
	}

	public CFBorderPane newListPane( ICFFormManager formManager,
		IGiKbGelCacheObj argContainer,
		IGiKbGelExecutableObj argFocus,
		Collection<IGiKbGelExecutableObj> argDataCollection,
		ICFRefreshCallback refreshCallback,
		boolean sortByChain )
	{
		GiKbJavaFXGelExecutableListPane retnew = new GiKbJavaFXGelExecutableListPane( formManager,
			javafxSchema,
			argContainer,
			argFocus,
			argDataCollection,
			refreshCallback,
			sortByChain );
		return( retnew );
	}

	public CFBorderPane newPickerPane( ICFFormManager formManager,
		IGiKbGelExecutableObj argFocus,
		IGiKbGelCacheObj argContainer,
		Collection<IGiKbGelExecutableObj> argDataCollection,
		IGiKbJavaFXGelExecutableChosen whenChosen )
	{
		GiKbJavaFXGelExecutablePickerPane retnew = new GiKbJavaFXGelExecutablePickerPane( formManager,
			javafxSchema,
			argFocus,
			argContainer,
			argDataCollection,
			whenChosen );
		return( retnew );
	}

	public CFTabPane newEltTabPane( ICFFormManager formManager, IGiKbGelExecutableObj argFocus ) {
		GiKbJavaFXGelExecutableEltTabPane retnew = new GiKbJavaFXGelExecutableEltTabPane( formManager, javafxSchema, argFocus );
		return( retnew );
	}

	public CFSplitPane newAddPane( ICFFormManager formManager, IGiKbGelExecutableObj argFocus ) {
		GiKbJavaFXGelExecutableAddPane retnew = new GiKbJavaFXGelExecutableAddPane( formManager, javafxSchema, argFocus );
		return( retnew );
	}

	public CFSplitPane newViewEditPane( ICFFormManager formManager, IGiKbGelExecutableObj argFocus ) {
		GiKbJavaFXGelExecutableViewEditPane retnew = new GiKbJavaFXGelExecutableViewEditPane( formManager, javafxSchema, argFocus );
		return( retnew );
	}

	public CFBorderPane newAskDeleteForm( ICFFormManager formManager, IGiKbGelExecutableObj argFocus, ICFDeleteCallback callback ) {
		GiKbJavaFXGelExecutableAskDeleteForm retnew = new GiKbJavaFXGelExecutableAskDeleteForm( formManager, javafxSchema, argFocus, callback );
		return( retnew );
	}

	public CFBorderPane newPickerForm( ICFFormManager formManager,
		IGiKbGelExecutableObj argFocus,
		IGiKbGelCacheObj argContainer,
		Collection<IGiKbGelExecutableObj> argDataCollection,
		IGiKbJavaFXGelExecutableChosen whenChosen )
	{
		GiKbJavaFXGelExecutablePickerForm retnew = new GiKbJavaFXGelExecutablePickerForm( formManager,
			javafxSchema,
			argFocus,
			argContainer,
			argDataCollection,
			whenChosen );
		return( retnew );
	}

	public CFBorderPane newAddForm( ICFFormManager formManager, IGiKbGelExecutableObj argFocus, ICFFormClosedCallback closeCallback, boolean allowSave ) {
		GiKbJavaFXGelExecutableAddForm retnew = new GiKbJavaFXGelExecutableAddForm( formManager, javafxSchema, argFocus, closeCallback, allowSave );
		return( retnew );
	}

	public CFBorderPane newViewEditForm( ICFFormManager formManager, IGiKbGelExecutableObj argFocus, ICFFormClosedCallback closeCallback, boolean cameFromAdd ) {
		GiKbJavaFXGelExecutableViewEditForm retnew = new GiKbJavaFXGelExecutableViewEditForm( formManager, javafxSchema, argFocus, closeCallback, cameFromAdd );
		return( retnew );
	}
}
