// Description: Java 25 JavaFX Display Element Factory for TopProject.

/*
 *	server.markhome.giai.InterNet
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation Internet Essentials
 *	
 *	This file is part of Guided Intelligence Architecture Implementation.
 *	
 *	Licensed under the Apache License, Version 2.0 (the "License"); you may not use this
 *	file except in compliance with the License.  You may obtain a copy of the License at
 *	
 *	http://www.apache.org/licenses/LICENSE-2.0
 *	
 *	Guided Intelligence Architecture Implementation InterNet Essentials is distributed in
 *	the hope that it will be useful, but WITHOUT ANY WARRANTY; without even the implied
 *	warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE express or implied unless
 *	required by Canadian Software Standards or International Law or Treaties.
 *	
 */

package server.markhome.giai.v1_1.internet.internetjavafx;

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
import server.markhome.giai.v1_1.secure.secureobj.*;
import server.markhome.giai.v1_1.internet.internetobj.*;

/**
 *	InterNetJavaFXTopProjectFactory JavaFX Display Element Factory
 *	for TopProject.
 */
public class InterNetJavaFXTopProjectFactory
implements IInterNetJavaFXTopProjectFactory
{
	protected IInterNetJavaFXSchema javafxSchema = null;

	public InterNetJavaFXTopProjectFactory( IInterNetJavaFXSchema argSchema ) {
		final String S_ProcName = "construct-schema";
		if( argSchema == null ) {
			throw IYCFNullArgumentException.getService().getInstance( this.getClass(),
				S_ProcName,
				1,
				"argSchema" );
		}
		javafxSchema = argSchema;
	}

	public CFGridPane newAttrPane( ICFFormManager formManager, IInterNetTopProjectObj argFocus ) {
		InterNetJavaFXTopProjectAttrPane retnew = new InterNetJavaFXTopProjectAttrPane( formManager, javafxSchema, argFocus );
		return( retnew );
	}

	public CFBorderPane newListPane( ICFFormManager formManager,
		IInterNetTopDomainObj argContainer,
		IInterNetTopProjectObj argFocus,
		Collection<IInterNetTopProjectObj> argDataCollection,
		ICFRefreshCallback refreshCallback,
		boolean sortByChain )
	{
		InterNetJavaFXTopProjectListPane retnew = new InterNetJavaFXTopProjectListPane( formManager,
			javafxSchema,
			argContainer,
			argFocus,
			argDataCollection,
			refreshCallback,
			sortByChain );
		return( retnew );
	}

	public CFBorderPane newPickerPane( ICFFormManager formManager,
		IInterNetTopProjectObj argFocus,
		IInterNetTopDomainObj argContainer,
		Collection<IInterNetTopProjectObj> argDataCollection,
		IInterNetJavaFXTopProjectChosen whenChosen )
	{
		InterNetJavaFXTopProjectPickerPane retnew = new InterNetJavaFXTopProjectPickerPane( formManager,
			javafxSchema,
			argFocus,
			argContainer,
			argDataCollection,
			whenChosen );
		return( retnew );
	}

	public CFTabPane newEltTabPane( ICFFormManager formManager, IInterNetTopProjectObj argFocus ) {
		InterNetJavaFXTopProjectEltTabPane retnew = new InterNetJavaFXTopProjectEltTabPane( formManager, javafxSchema, argFocus );
		return( retnew );
	}

	public CFSplitPane newAddPane( ICFFormManager formManager, IInterNetTopProjectObj argFocus ) {
		InterNetJavaFXTopProjectAddPane retnew = new InterNetJavaFXTopProjectAddPane( formManager, javafxSchema, argFocus );
		return( retnew );
	}

	public CFSplitPane newViewEditPane( ICFFormManager formManager, IInterNetTopProjectObj argFocus ) {
		InterNetJavaFXTopProjectViewEditPane retnew = new InterNetJavaFXTopProjectViewEditPane( formManager, javafxSchema, argFocus );
		return( retnew );
	}

	public CFBorderPane newAskDeleteForm( ICFFormManager formManager, IInterNetTopProjectObj argFocus, ICFDeleteCallback callback ) {
		InterNetJavaFXTopProjectAskDeleteForm retnew = new InterNetJavaFXTopProjectAskDeleteForm( formManager, javafxSchema, argFocus, callback );
		return( retnew );
	}

	public CFBorderPane newPickerForm( ICFFormManager formManager,
		IInterNetTopProjectObj argFocus,
		IInterNetTopDomainObj argContainer,
		Collection<IInterNetTopProjectObj> argDataCollection,
		IInterNetJavaFXTopProjectChosen whenChosen )
	{
		InterNetJavaFXTopProjectPickerForm retnew = new InterNetJavaFXTopProjectPickerForm( formManager,
			javafxSchema,
			argFocus,
			argContainer,
			argDataCollection,
			whenChosen );
		return( retnew );
	}

	public CFBorderPane newAddForm( ICFFormManager formManager, IInterNetTopProjectObj argFocus, ICFFormClosedCallback closeCallback, boolean allowSave ) {
		InterNetJavaFXTopProjectAddForm retnew = new InterNetJavaFXTopProjectAddForm( formManager, javafxSchema, argFocus, closeCallback, allowSave );
		return( retnew );
	}

	public CFBorderPane newViewEditForm( ICFFormManager formManager, IInterNetTopProjectObj argFocus, ICFFormClosedCallback closeCallback, boolean cameFromAdd ) {
		InterNetJavaFXTopProjectViewEditForm retnew = new InterNetJavaFXTopProjectViewEditForm( formManager, javafxSchema, argFocus, closeCallback, cameFromAdd );
		return( retnew );
	}
}
