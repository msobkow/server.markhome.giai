// Description: Java 25 JavaFX Display Element Factory for TSecGrpMemb.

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
 *	GiKbJavaFXTSecGrpMembFactory JavaFX Display Element Factory
 *	for TSecGrpMemb.
 */
public class GiKbJavaFXTSecGrpMembFactory
implements IGiKbJavaFXTSecGrpMembFactory
{
	protected IGiKbJavaFXSchema javafxSchema = null;

	public GiKbJavaFXTSecGrpMembFactory( IGiKbJavaFXSchema argSchema ) {
		final String S_ProcName = "construct-schema";
		if( argSchema == null ) {
			throw IYCFNullArgumentException.getService().getInstance( this.getClass(),
				S_ProcName,
				1,
				"argSchema" );
		}
		javafxSchema = argSchema;
	}

	public CFGridPane newAttrPane( ICFFormManager formManager, IGiKbTSecGrpMembObj argFocus ) {
		GiKbJavaFXTSecGrpMembAttrPane retnew = new GiKbJavaFXTSecGrpMembAttrPane( formManager, javafxSchema, argFocus );
		return( retnew );
	}

	public CFBorderPane newListPane( ICFFormManager formManager,
		IGiKbTSecGroupObj argContainer,
		IGiKbTSecGrpMembObj argFocus,
		Collection<IGiKbTSecGrpMembObj> argDataCollection,
		ICFRefreshCallback refreshCallback,
		boolean sortByChain )
	{
		GiKbJavaFXTSecGrpMembListPane retnew = new GiKbJavaFXTSecGrpMembListPane( formManager,
			javafxSchema,
			argContainer,
			argFocus,
			argDataCollection,
			refreshCallback,
			sortByChain );
		return( retnew );
	}

	public CFBorderPane newPickerPane( ICFFormManager formManager,
		IGiKbTSecGrpMembObj argFocus,
		IGiKbTSecGroupObj argContainer,
		Collection<IGiKbTSecGrpMembObj> argDataCollection,
		IGiKbJavaFXTSecGrpMembChosen whenChosen )
	{
		GiKbJavaFXTSecGrpMembPickerPane retnew = new GiKbJavaFXTSecGrpMembPickerPane( formManager,
			javafxSchema,
			argFocus,
			argContainer,
			argDataCollection,
			whenChosen );
		return( retnew );
	}

	public CFTabPane newEltTabPane( ICFFormManager formManager, IGiKbTSecGrpMembObj argFocus ) {
		GiKbJavaFXTSecGrpMembEltTabPane retnew = new GiKbJavaFXTSecGrpMembEltTabPane( formManager, javafxSchema, argFocus );
		return( retnew );
	}

	public CFSplitPane newAddPane( ICFFormManager formManager, IGiKbTSecGrpMembObj argFocus ) {
		GiKbJavaFXTSecGrpMembAddPane retnew = new GiKbJavaFXTSecGrpMembAddPane( formManager, javafxSchema, argFocus );
		return( retnew );
	}

	public CFSplitPane newViewEditPane( ICFFormManager formManager, IGiKbTSecGrpMembObj argFocus ) {
		GiKbJavaFXTSecGrpMembViewEditPane retnew = new GiKbJavaFXTSecGrpMembViewEditPane( formManager, javafxSchema, argFocus );
		return( retnew );
	}

	public CFBorderPane newAskDeleteForm( ICFFormManager formManager, IGiKbTSecGrpMembObj argFocus, ICFDeleteCallback callback ) {
		GiKbJavaFXTSecGrpMembAskDeleteForm retnew = new GiKbJavaFXTSecGrpMembAskDeleteForm( formManager, javafxSchema, argFocus, callback );
		return( retnew );
	}

	public CFBorderPane newPickerForm( ICFFormManager formManager,
		IGiKbTSecGrpMembObj argFocus,
		IGiKbTSecGroupObj argContainer,
		Collection<IGiKbTSecGrpMembObj> argDataCollection,
		IGiKbJavaFXTSecGrpMembChosen whenChosen )
	{
		GiKbJavaFXTSecGrpMembPickerForm retnew = new GiKbJavaFXTSecGrpMembPickerForm( formManager,
			javafxSchema,
			argFocus,
			argContainer,
			argDataCollection,
			whenChosen );
		return( retnew );
	}

	public CFBorderPane newAddForm( ICFFormManager formManager, IGiKbTSecGrpMembObj argFocus, ICFFormClosedCallback closeCallback, boolean allowSave ) {
		GiKbJavaFXTSecGrpMembAddForm retnew = new GiKbJavaFXTSecGrpMembAddForm( formManager, javafxSchema, argFocus, closeCallback, allowSave );
		return( retnew );
	}

	public CFBorderPane newViewEditForm( ICFFormManager formManager, IGiKbTSecGrpMembObj argFocus, ICFFormClosedCallback closeCallback, boolean cameFromAdd ) {
		GiKbJavaFXTSecGrpMembViewEditForm retnew = new GiKbJavaFXTSecGrpMembViewEditForm( formManager, javafxSchema, argFocus, closeCallback, cameFromAdd );
		return( retnew );
	}
}
