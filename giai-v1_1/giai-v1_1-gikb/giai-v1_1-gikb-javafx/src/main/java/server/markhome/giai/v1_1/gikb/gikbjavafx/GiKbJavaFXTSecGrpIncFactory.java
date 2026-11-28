// Description: Java 25 JavaFX Display Element Factory for TSecGrpInc.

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
 *	GiKbJavaFXTSecGrpIncFactory JavaFX Display Element Factory
 *	for TSecGrpInc.
 */
public class GiKbJavaFXTSecGrpIncFactory
implements IGiKbJavaFXTSecGrpIncFactory
{
	protected IGiKbJavaFXSchema javafxSchema = null;

	public GiKbJavaFXTSecGrpIncFactory( IGiKbJavaFXSchema argSchema ) {
		final String S_ProcName = "construct-schema";
		if( argSchema == null ) {
			throw IYCFNullArgumentException.getService().getInstance( this.getClass(),
				S_ProcName,
				1,
				"argSchema" );
		}
		javafxSchema = argSchema;
	}

	public CFGridPane newAttrPane( ICFFormManager formManager, IGiKbTSecGrpIncObj argFocus ) {
		GiKbJavaFXTSecGrpIncAttrPane retnew = new GiKbJavaFXTSecGrpIncAttrPane( formManager, javafxSchema, argFocus );
		return( retnew );
	}

	public CFBorderPane newListPane( ICFFormManager formManager,
		IGiKbTSecGroupObj argContainer,
		IGiKbTSecGrpIncObj argFocus,
		Collection<IGiKbTSecGrpIncObj> argDataCollection,
		ICFRefreshCallback refreshCallback,
		boolean sortByChain )
	{
		GiKbJavaFXTSecGrpIncListPane retnew = new GiKbJavaFXTSecGrpIncListPane( formManager,
			javafxSchema,
			argContainer,
			argFocus,
			argDataCollection,
			refreshCallback,
			sortByChain );
		return( retnew );
	}

	public CFBorderPane newPickerPane( ICFFormManager formManager,
		IGiKbTSecGrpIncObj argFocus,
		IGiKbTSecGroupObj argContainer,
		Collection<IGiKbTSecGrpIncObj> argDataCollection,
		IGiKbJavaFXTSecGrpIncChosen whenChosen )
	{
		GiKbJavaFXTSecGrpIncPickerPane retnew = new GiKbJavaFXTSecGrpIncPickerPane( formManager,
			javafxSchema,
			argFocus,
			argContainer,
			argDataCollection,
			whenChosen );
		return( retnew );
	}

	public CFTabPane newEltTabPane( ICFFormManager formManager, IGiKbTSecGrpIncObj argFocus ) {
		GiKbJavaFXTSecGrpIncEltTabPane retnew = new GiKbJavaFXTSecGrpIncEltTabPane( formManager, javafxSchema, argFocus );
		return( retnew );
	}

	public CFSplitPane newAddPane( ICFFormManager formManager, IGiKbTSecGrpIncObj argFocus ) {
		GiKbJavaFXTSecGrpIncAddPane retnew = new GiKbJavaFXTSecGrpIncAddPane( formManager, javafxSchema, argFocus );
		return( retnew );
	}

	public CFSplitPane newViewEditPane( ICFFormManager formManager, IGiKbTSecGrpIncObj argFocus ) {
		GiKbJavaFXTSecGrpIncViewEditPane retnew = new GiKbJavaFXTSecGrpIncViewEditPane( formManager, javafxSchema, argFocus );
		return( retnew );
	}

	public CFBorderPane newAskDeleteForm( ICFFormManager formManager, IGiKbTSecGrpIncObj argFocus, ICFDeleteCallback callback ) {
		GiKbJavaFXTSecGrpIncAskDeleteForm retnew = new GiKbJavaFXTSecGrpIncAskDeleteForm( formManager, javafxSchema, argFocus, callback );
		return( retnew );
	}

	public CFBorderPane newPickerForm( ICFFormManager formManager,
		IGiKbTSecGrpIncObj argFocus,
		IGiKbTSecGroupObj argContainer,
		Collection<IGiKbTSecGrpIncObj> argDataCollection,
		IGiKbJavaFXTSecGrpIncChosen whenChosen )
	{
		GiKbJavaFXTSecGrpIncPickerForm retnew = new GiKbJavaFXTSecGrpIncPickerForm( formManager,
			javafxSchema,
			argFocus,
			argContainer,
			argDataCollection,
			whenChosen );
		return( retnew );
	}

	public CFBorderPane newAddForm( ICFFormManager formManager, IGiKbTSecGrpIncObj argFocus, ICFFormClosedCallback closeCallback, boolean allowSave ) {
		GiKbJavaFXTSecGrpIncAddForm retnew = new GiKbJavaFXTSecGrpIncAddForm( formManager, javafxSchema, argFocus, closeCallback, allowSave );
		return( retnew );
	}

	public CFBorderPane newViewEditForm( ICFFormManager formManager, IGiKbTSecGrpIncObj argFocus, ICFFormClosedCallback closeCallback, boolean cameFromAdd ) {
		GiKbJavaFXTSecGrpIncViewEditForm retnew = new GiKbJavaFXTSecGrpIncViewEditForm( formManager, javafxSchema, argFocus, closeCallback, cameFromAdd );
		return( retnew );
	}
}
