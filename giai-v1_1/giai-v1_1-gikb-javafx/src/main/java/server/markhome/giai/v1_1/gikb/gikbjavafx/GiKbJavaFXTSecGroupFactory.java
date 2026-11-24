// Description: Java 25 JavaFX Display Element Factory for TSecGroup.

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
 *	GiKbJavaFXTSecGroupFactory JavaFX Display Element Factory
 *	for TSecGroup.
 */
public class GiKbJavaFXTSecGroupFactory
implements IGiKbJavaFXTSecGroupFactory
{
	protected IGiKbJavaFXSchema javafxSchema = null;

	public GiKbJavaFXTSecGroupFactory( IGiKbJavaFXSchema argSchema ) {
		final String S_ProcName = "construct-schema";
		if( argSchema == null ) {
			throw IYCFNullArgumentException.getService().getInstance( this.getClass(),
				S_ProcName,
				1,
				"argSchema" );
		}
		javafxSchema = argSchema;
	}

	public CFGridPane newAttrPane( ICFFormManager formManager, IGiKbTSecGroupObj argFocus ) {
		GiKbJavaFXTSecGroupAttrPane retnew = new GiKbJavaFXTSecGroupAttrPane( formManager, javafxSchema, argFocus );
		return( retnew );
	}

	public CFBorderPane newListPane( ICFFormManager formManager,
		IGiKbTenantObj argContainer,
		IGiKbTSecGroupObj argFocus,
		Collection<IGiKbTSecGroupObj> argDataCollection,
		ICFRefreshCallback refreshCallback,
		boolean sortByChain )
	{
		GiKbJavaFXTSecGroupListPane retnew = new GiKbJavaFXTSecGroupListPane( formManager,
			javafxSchema,
			argContainer,
			argFocus,
			argDataCollection,
			refreshCallback,
			sortByChain );
		return( retnew );
	}

	public CFBorderPane newPickerPane( ICFFormManager formManager,
		IGiKbTSecGroupObj argFocus,
		IGiKbTenantObj argContainer,
		Collection<IGiKbTSecGroupObj> argDataCollection,
		IGiKbJavaFXTSecGroupChosen whenChosen )
	{
		GiKbJavaFXTSecGroupPickerPane retnew = new GiKbJavaFXTSecGroupPickerPane( formManager,
			javafxSchema,
			argFocus,
			argContainer,
			argDataCollection,
			whenChosen );
		return( retnew );
	}

	public CFTabPane newEltTabPane( ICFFormManager formManager, IGiKbTSecGroupObj argFocus ) {
		GiKbJavaFXTSecGroupEltTabPane retnew = new GiKbJavaFXTSecGroupEltTabPane( formManager, javafxSchema, argFocus );
		return( retnew );
	}

	public CFSplitPane newAddPane( ICFFormManager formManager, IGiKbTSecGroupObj argFocus ) {
		GiKbJavaFXTSecGroupAddPane retnew = new GiKbJavaFXTSecGroupAddPane( formManager, javafxSchema, argFocus );
		return( retnew );
	}

	public CFSplitPane newViewEditPane( ICFFormManager formManager, IGiKbTSecGroupObj argFocus ) {
		GiKbJavaFXTSecGroupViewEditPane retnew = new GiKbJavaFXTSecGroupViewEditPane( formManager, javafxSchema, argFocus );
		return( retnew );
	}

	public CFBorderPane newAskDeleteForm( ICFFormManager formManager, IGiKbTSecGroupObj argFocus, ICFDeleteCallback callback ) {
		GiKbJavaFXTSecGroupAskDeleteForm retnew = new GiKbJavaFXTSecGroupAskDeleteForm( formManager, javafxSchema, argFocus, callback );
		return( retnew );
	}

	public CFBorderPane newFinderForm( ICFFormManager formManager ) {
		GiKbJavaFXTSecGroupFinderForm retnew = new GiKbJavaFXTSecGroupFinderForm( formManager, javafxSchema );
		return( retnew );
	}

	public CFBorderPane newPickerForm( ICFFormManager formManager,
		IGiKbTSecGroupObj argFocus,
		IGiKbTenantObj argContainer,
		Collection<IGiKbTSecGroupObj> argDataCollection,
		IGiKbJavaFXTSecGroupChosen whenChosen )
	{
		GiKbJavaFXTSecGroupPickerForm retnew = new GiKbJavaFXTSecGroupPickerForm( formManager,
			javafxSchema,
			argFocus,
			argContainer,
			argDataCollection,
			whenChosen );
		return( retnew );
	}

	public CFBorderPane newAddForm( ICFFormManager formManager, IGiKbTSecGroupObj argFocus, ICFFormClosedCallback closeCallback, boolean allowSave ) {
		GiKbJavaFXTSecGroupAddForm retnew = new GiKbJavaFXTSecGroupAddForm( formManager, javafxSchema, argFocus, closeCallback, allowSave );
		return( retnew );
	}

	public CFBorderPane newViewEditForm( ICFFormManager formManager, IGiKbTSecGroupObj argFocus, ICFFormClosedCallback closeCallback, boolean cameFromAdd ) {
		GiKbJavaFXTSecGroupViewEditForm retnew = new GiKbJavaFXTSecGroupViewEditForm( formManager, javafxSchema, argFocus, closeCallback, cameFromAdd );
		return( retnew );
	}
}
