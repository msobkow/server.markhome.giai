// Description: Java 25 JavaFX Display Element Factory for TokenDef.

/*
 *	server.markhome.giai.BusModel
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model
 *	
 *	Copyright 2016-2027 Mark Stephen Sobkow
 *	
 *	This file is part of the Yorkton Code Fractal Business Model.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model
 *	is available under dual commercial license from Mark Stephen Sobkow, or under the terms
 *	of the GNU General Public License, Version 3 or later with classpath exception.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model is
 *	free software: you can redistribute it and/or modify it under the terms of the GNU General
 *	Public License as published by the Free Software Foundation, either version 3 of the License, or
 *	(at your option) any later version.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model is
 *	distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY; without even
 *	the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE express or
 *	implied unless required by Canadian Software Standards or International Law and Treaties.
 *	
 *	You should have received a copy of the GNU General Public License along with
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model.
 *	If not, see https://www.gnu.org/licenses/.
 *	
 *	If you wish to modify and use this code without publishing your changes, or integrate
 *	it with proprietary code, please contact Mark Stephen Sobkow for a commercial license
 *	at mark.sobkow@gmail.com
 *	
 */

package server.markhome.giai.v1_1.busmodel.busmodeljavafx;

import java.math.*;
import java.time.*;
import java.text.*;
import java.util.*;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.Inz;
import server.markhome.cf.javafx.*;
import org.apache.commons.codec.binaryCFCore64;
import server.markhome.giai.v1_1.secure.secure.*;
import server.markhome.giai.v1_1.internet.internet.*;
import server.markhome.giai.v1_1.busmodel.busmodel.*;
import server.markhome.giai.v1_1.secure.secureobj.*;
import server.markhome.giai.v1_1.internet.internetobj.*;
import server.markhome.giai.v1_1.busmodel.busmodelobj.*;

/**
 *	BusModelJavaFXTokenDefFactory JavaFX Display Element Factory
 *	for TokenDef.
 */
public class BusModelJavaFXTokenDefFactory
implements IBusModelJavaFXTokenDefFactory
{
	protected IBusModelJavaFXSchema javafxSchema = null;

	public BusModelJavaFXTokenDefFactory( IBusModelJavaFXSchema argSchema ) {
		final String S_ProcName = "construct-schema";
		if( argSchema == null ) {
			throw IYCFNullArgumentException.getService().getInstance( this.getClass(),
				S_ProcName,
				1,
				"argSchema" );
		}
		javafxSchema = argSchema;
	}

	public CFGridPane newAttrPane( ICFFormManager formManager, IBusModelTokenDefObj argFocus ) {
		BusModelJavaFXTokenDefAttrPane retnew = new BusModelJavaFXTokenDefAttrPane( formManager, javafxSchema, argFocus );
		return( retnew );
	}

	public CFBorderPane newListPane( ICFFormManager formManager,
		IBusModelScopeObj argContainer,
		IBusModelTokenDefObj argFocus,
		Collection<IBusModelTokenDefObj> argDataCollection,
		ICFRefreshCallback refreshCallback,
		boolean sortByChain )
	{
		BusModelJavaFXTokenDefListPane retnew = new BusModelJavaFXTokenDefListPane( formManager,
			javafxSchema,
			argContainer,
			argFocus,
			argDataCollection,
			refreshCallback,
			sortByChain );
		return( retnew );
	}

	public CFBorderPane newPickerPane( ICFFormManager formManager,
		IBusModelTokenDefObj argFocus,
		IBusModelScopeObj argContainer,
		Collection<IBusModelTokenDefObj> argDataCollection,
		IBusModelJavaFXTokenDefChosen whenChosen )
	{
		BusModelJavaFXTokenDefPickerPane retnew = new BusModelJavaFXTokenDefPickerPane( formManager,
			javafxSchema,
			argFocus,
			argContainer,
			argDataCollection,
			whenChosen );
		return( retnew );
	}

	public CFTabPane newEltTabPane( ICFFormManager formManager, IBusModelTokenDefObj argFocus ) {
		BusModelJavaFXTokenDefEltTabPane retnew = new BusModelJavaFXTokenDefEltTabPane( formManager, javafxSchema, argFocus );
		return( retnew );
	}

	public CFSplitPane newAddPane( ICFFormManager formManager, IBusModelTokenDefObj argFocus ) {
		BusModelJavaFXTokenDefAddPane retnew = new BusModelJavaFXTokenDefAddPane( formManager, javafxSchema, argFocus );
		return( retnew );
	}

	public CFSplitPane newViewEditPane( ICFFormManager formManager, IBusModelTokenDefObj argFocus ) {
		BusModelJavaFXTokenDefViewEditPane retnew = new BusModelJavaFXTokenDefViewEditPane( formManager, javafxSchema, argFocus );
		return( retnew );
	}

	public CFBorderPane newAskDeleteForm( ICFFormManager formManager, IBusModelTokenDefObj argFocus, ICFDeleteCallback callback ) {
		BusModelJavaFXTokenDefAskDeleteForm retnew = new BusModelJavaFXTokenDefAskDeleteForm( formManager, javafxSchema, argFocus, callback );
		return( retnew );
	}

	public CFBorderPane newPickerForm( ICFFormManager formManager,
		IBusModelTokenDefObj argFocus,
		IBusModelScopeObj argContainer,
		Collection<IBusModelTokenDefObj> argDataCollection,
		IBusModelJavaFXTokenDefChosen whenChosen )
	{
		BusModelJavaFXTokenDefPickerForm retnew = new BusModelJavaFXTokenDefPickerForm( formManager,
			javafxSchema,
			argFocus,
			argContainer,
			argDataCollection,
			whenChosen );
		return( retnew );
	}

	public CFBorderPane newAddForm( ICFFormManager formManager, IBusModelTokenDefObj argFocus, ICFFormClosedCallback closeCallback, boolean allowSave ) {
		BusModelJavaFXTokenDefAddForm retnew = new BusModelJavaFXTokenDefAddForm( formManager, javafxSchema, argFocus, closeCallback, allowSave );
		return( retnew );
	}

	public CFBorderPane newViewEditForm( ICFFormManager formManager, IBusModelTokenDefObj argFocus, ICFFormClosedCallback closeCallback, boolean cameFromAdd ) {
		BusModelJavaFXTokenDefViewEditForm retnew = new BusModelJavaFXTokenDefViewEditForm( formManager, javafxSchema, argFocus, closeCallback, cameFromAdd );
		return( retnew );
	}
}
