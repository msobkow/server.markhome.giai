// Description: Java 25 JavaFX Display Element Factory for ServerListFunc.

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
 *	BusModelJavaFXServerListFuncFactory JavaFX Display Element Factory
 *	for ServerListFunc.
 */
public class BusModelJavaFXServerListFuncFactory
implements IBusModelJavaFXServerListFuncFactory
{
	protected IBusModelJavaFXSchema javafxSchema = null;

	public BusModelJavaFXServerListFuncFactory( IBusModelJavaFXSchema argSchema ) {
		final String S_ProcName = "construct-schema";
		if( argSchema == null ) {
			throw IYCFNullArgumentException.getService().getInstance( this.getClass(),
				S_ProcName,
				1,
				"argSchema" );
		}
		javafxSchema = argSchema;
	}

	public CFGridPane newAttrPane( ICFFormManager formManager, IBusModelServerListFuncObj argFocus ) {
		BusModelJavaFXServerListFuncAttrPane retnew = new BusModelJavaFXServerListFuncAttrPane( formManager, javafxSchema, argFocus );
		return( retnew );
	}

	public CFBorderPane newListPane( ICFFormManager formManager,
		IBusModelTableObj argContainer,
		IBusModelServerListFuncObj argFocus,
		Collection<IBusModelServerListFuncObj> argDataCollection,
		ICFRefreshCallback refreshCallback,
		boolean sortByChain )
	{
		BusModelJavaFXServerListFuncListPane retnew = new BusModelJavaFXServerListFuncListPane( formManager,
			javafxSchema,
			argContainer,
			argFocus,
			argDataCollection,
			refreshCallback,
			sortByChain );
		return( retnew );
	}

	public CFBorderPane newPickerPane( ICFFormManager formManager,
		IBusModelServerListFuncObj argFocus,
		IBusModelTableObj argContainer,
		Collection<IBusModelServerListFuncObj> argDataCollection,
		IBusModelJavaFXServerListFuncChosen whenChosen )
	{
		BusModelJavaFXServerListFuncPickerPane retnew = new BusModelJavaFXServerListFuncPickerPane( formManager,
			javafxSchema,
			argFocus,
			argContainer,
			argDataCollection,
			whenChosen );
		return( retnew );
	}

	public CFTabPane newEltTabPane( ICFFormManager formManager, IBusModelServerListFuncObj argFocus ) {
		BusModelJavaFXServerListFuncEltTabPane retnew = new BusModelJavaFXServerListFuncEltTabPane( formManager, javafxSchema, argFocus );
		return( retnew );
	}

	public CFSplitPane newAddPane( ICFFormManager formManager, IBusModelServerListFuncObj argFocus ) {
		BusModelJavaFXServerListFuncAddPane retnew = new BusModelJavaFXServerListFuncAddPane( formManager, javafxSchema, argFocus );
		return( retnew );
	}

	public CFSplitPane newViewEditPane( ICFFormManager formManager, IBusModelServerListFuncObj argFocus ) {
		BusModelJavaFXServerListFuncViewEditPane retnew = new BusModelJavaFXServerListFuncViewEditPane( formManager, javafxSchema, argFocus );
		return( retnew );
	}

	public CFBorderPane newAskDeleteForm( ICFFormManager formManager, IBusModelServerListFuncObj argFocus, ICFDeleteCallback callback ) {
		BusModelJavaFXServerListFuncAskDeleteForm retnew = new BusModelJavaFXServerListFuncAskDeleteForm( formManager, javafxSchema, argFocus, callback );
		return( retnew );
	}

	public CFBorderPane newPickerForm( ICFFormManager formManager,
		IBusModelServerListFuncObj argFocus,
		IBusModelTableObj argContainer,
		Collection<IBusModelServerListFuncObj> argDataCollection,
		IBusModelJavaFXServerListFuncChosen whenChosen )
	{
		BusModelJavaFXServerListFuncPickerForm retnew = new BusModelJavaFXServerListFuncPickerForm( formManager,
			javafxSchema,
			argFocus,
			argContainer,
			argDataCollection,
			whenChosen );
		return( retnew );
	}

	public CFBorderPane newAddForm( ICFFormManager formManager, IBusModelServerListFuncObj argFocus, ICFFormClosedCallback closeCallback, boolean allowSave ) {
		BusModelJavaFXServerListFuncAddForm retnew = new BusModelJavaFXServerListFuncAddForm( formManager, javafxSchema, argFocus, closeCallback, allowSave );
		return( retnew );
	}

	public CFBorderPane newViewEditForm( ICFFormManager formManager, IBusModelServerListFuncObj argFocus, ICFFormClosedCallback closeCallback, boolean cameFromAdd ) {
		BusModelJavaFXServerListFuncViewEditForm retnew = new BusModelJavaFXServerListFuncViewEditForm( formManager, javafxSchema, argFocus, closeCallback, cameFromAdd );
		return( retnew );
	}
}
