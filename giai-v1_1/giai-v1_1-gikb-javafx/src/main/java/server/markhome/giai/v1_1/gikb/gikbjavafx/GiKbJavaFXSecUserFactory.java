// Description: Java 25 JavaFX Display Element Factory for SecUser.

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
 *	GiKbJavaFXSecUserFactory JavaFX Display Element Factory
 *	for SecUser.
 */
public class GiKbJavaFXSecUserFactory
implements IGiKbJavaFXSecUserFactory
{
	protected IGiKbJavaFXSchema javafxSchema = null;

	public GiKbJavaFXSecUserFactory( IGiKbJavaFXSchema argSchema ) {
		final String S_ProcName = "construct-schema";
		if( argSchema == null ) {
			throw IYCFNullArgumentException.getService().getInstance( this.getClass(),
				S_ProcName,
				1,
				"argSchema" );
		}
		javafxSchema = argSchema;
	}

	public CFGridPane newAttrPane( ICFFormManager formManager, IGiKbSecUserObj argFocus ) {
		GiKbJavaFXSecUserAttrPane retnew = new GiKbJavaFXSecUserAttrPane( formManager, javafxSchema, argFocus );
		return( retnew );
	}

	public CFBorderPane newListPane( ICFFormManager formManager,
		ICFLibAnyObj argContainer,
		IGiKbSecUserObj argFocus,
		Collection<IGiKbSecUserObj> argDataCollection,
		ICFRefreshCallback refreshCallback,
		boolean sortByChain )
	{
		GiKbJavaFXSecUserListPane retnew = new GiKbJavaFXSecUserListPane( formManager,
			javafxSchema,
			argContainer,
			argFocus,
			argDataCollection,
			refreshCallback,
			sortByChain );
		return( retnew );
	}

	public CFBorderPane newPickerPane( ICFFormManager formManager,
		IGiKbSecUserObj argFocus,
		ICFLibAnyObj argContainer,
		Collection<IGiKbSecUserObj> argDataCollection,
		IGiKbJavaFXSecUserChosen whenChosen )
	{
		GiKbJavaFXSecUserPickerPane retnew = new GiKbJavaFXSecUserPickerPane( formManager,
			javafxSchema,
			argFocus,
			argContainer,
			argDataCollection,
			whenChosen );
		return( retnew );
	}

	public CFTabPane newEltTabPane( ICFFormManager formManager, IGiKbSecUserObj argFocus ) {
		GiKbJavaFXSecUserEltTabPane retnew = new GiKbJavaFXSecUserEltTabPane( formManager, javafxSchema, argFocus );
		return( retnew );
	}

	public CFSplitPane newAddPane( ICFFormManager formManager, IGiKbSecUserObj argFocus ) {
		GiKbJavaFXSecUserAddPane retnew = new GiKbJavaFXSecUserAddPane( formManager, javafxSchema, argFocus );
		return( retnew );
	}

	public CFSplitPane newViewEditPane( ICFFormManager formManager, IGiKbSecUserObj argFocus ) {
		GiKbJavaFXSecUserViewEditPane retnew = new GiKbJavaFXSecUserViewEditPane( formManager, javafxSchema, argFocus );
		return( retnew );
	}

	public CFBorderPane newAskDeleteForm( ICFFormManager formManager, IGiKbSecUserObj argFocus, ICFDeleteCallback callback ) {
		GiKbJavaFXSecUserAskDeleteForm retnew = new GiKbJavaFXSecUserAskDeleteForm( formManager, javafxSchema, argFocus, callback );
		return( retnew );
	}

	public CFBorderPane newFinderForm( ICFFormManager formManager ) {
		GiKbJavaFXSecUserFinderForm retnew = new GiKbJavaFXSecUserFinderForm( formManager, javafxSchema );
		return( retnew );
	}

	public CFBorderPane newPickerForm( ICFFormManager formManager,
		IGiKbSecUserObj argFocus,
		ICFLibAnyObj argContainer,
		Collection<IGiKbSecUserObj> argDataCollection,
		IGiKbJavaFXSecUserChosen whenChosen )
	{
		GiKbJavaFXSecUserPickerForm retnew = new GiKbJavaFXSecUserPickerForm( formManager,
			javafxSchema,
			argFocus,
			argContainer,
			argDataCollection,
			whenChosen );
		return( retnew );
	}

	public CFBorderPane newAddForm( ICFFormManager formManager, IGiKbSecUserObj argFocus, ICFFormClosedCallback closeCallback, boolean allowSave ) {
		GiKbJavaFXSecUserAddForm retnew = new GiKbJavaFXSecUserAddForm( formManager, javafxSchema, argFocus, closeCallback, allowSave );
		return( retnew );
	}

	public CFBorderPane newViewEditForm( ICFFormManager formManager, IGiKbSecUserObj argFocus, ICFFormClosedCallback closeCallback, boolean cameFromAdd ) {
		GiKbJavaFXSecUserViewEditForm retnew = new GiKbJavaFXSecUserViewEditForm( formManager, javafxSchema, argFocus, closeCallback, cameFromAdd );
		return( retnew );
	}
}
