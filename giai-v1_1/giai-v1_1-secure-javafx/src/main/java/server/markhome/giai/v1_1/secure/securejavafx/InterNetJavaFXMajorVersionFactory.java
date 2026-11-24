// Description: Java 25 JavaFX Display Element Factory for MajorVersion.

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
 *	InterNetJavaFXMajorVersionFactory JavaFX Display Element Factory
 *	for MajorVersion.
 */
public class InterNetJavaFXMajorVersionFactory
implements IInterNetJavaFXMajorVersionFactory
{
	protected IInterNetJavaFXSchema javafxSchema = null;

	public InterNetJavaFXMajorVersionFactory( IInterNetJavaFXSchema argSchema ) {
		final String S_ProcName = "construct-schema";
		if( argSchema == null ) {
			throw IYCFNullArgumentException.getService().getInstance( this.getClass(),
				S_ProcName,
				1,
				"argSchema" );
		}
		javafxSchema = argSchema;
	}

	public CFGridPane newAttrPane( ICFFormManager formManager, IInterNetMajorVersionObj argFocus ) {
		InterNetJavaFXMajorVersionAttrPane retnew = new InterNetJavaFXMajorVersionAttrPane( formManager, javafxSchema, argFocus );
		return( retnew );
	}

	public CFBorderPane newListPane( ICFFormManager formManager,
		IInterNetSubProjectObj argContainer,
		IInterNetMajorVersionObj argFocus,
		Collection<IInterNetMajorVersionObj> argDataCollection,
		ICFRefreshCallback refreshCallback,
		boolean sortByChain )
	{
		InterNetJavaFXMajorVersionListPane retnew = new InterNetJavaFXMajorVersionListPane( formManager,
			javafxSchema,
			argContainer,
			argFocus,
			argDataCollection,
			refreshCallback,
			sortByChain );
		return( retnew );
	}

	public CFBorderPane newPickerPane( ICFFormManager formManager,
		IInterNetMajorVersionObj argFocus,
		IInterNetSubProjectObj argContainer,
		Collection<IInterNetMajorVersionObj> argDataCollection,
		IInterNetJavaFXMajorVersionChosen whenChosen )
	{
		InterNetJavaFXMajorVersionPickerPane retnew = new InterNetJavaFXMajorVersionPickerPane( formManager,
			javafxSchema,
			argFocus,
			argContainer,
			argDataCollection,
			whenChosen );
		return( retnew );
	}

	public CFTabPane newEltTabPane( ICFFormManager formManager, IInterNetMajorVersionObj argFocus ) {
		InterNetJavaFXMajorVersionEltTabPane retnew = new InterNetJavaFXMajorVersionEltTabPane( formManager, javafxSchema, argFocus );
		return( retnew );
	}

	public CFSplitPane newAddPane( ICFFormManager formManager, IInterNetMajorVersionObj argFocus ) {
		InterNetJavaFXMajorVersionAddPane retnew = new InterNetJavaFXMajorVersionAddPane( formManager, javafxSchema, argFocus );
		return( retnew );
	}

	public CFSplitPane newViewEditPane( ICFFormManager formManager, IInterNetMajorVersionObj argFocus ) {
		InterNetJavaFXMajorVersionViewEditPane retnew = new InterNetJavaFXMajorVersionViewEditPane( formManager, javafxSchema, argFocus );
		return( retnew );
	}

	public CFBorderPane newAskDeleteForm( ICFFormManager formManager, IInterNetMajorVersionObj argFocus, ICFDeleteCallback callback ) {
		InterNetJavaFXMajorVersionAskDeleteForm retnew = new InterNetJavaFXMajorVersionAskDeleteForm( formManager, javafxSchema, argFocus, callback );
		return( retnew );
	}

	public CFBorderPane newPickerForm( ICFFormManager formManager,
		IInterNetMajorVersionObj argFocus,
		IInterNetSubProjectObj argContainer,
		Collection<IInterNetMajorVersionObj> argDataCollection,
		IInterNetJavaFXMajorVersionChosen whenChosen )
	{
		InterNetJavaFXMajorVersionPickerForm retnew = new InterNetJavaFXMajorVersionPickerForm( formManager,
			javafxSchema,
			argFocus,
			argContainer,
			argDataCollection,
			whenChosen );
		return( retnew );
	}

	public CFBorderPane newAddForm( ICFFormManager formManager, IInterNetMajorVersionObj argFocus, ICFFormClosedCallback closeCallback, boolean allowSave ) {
		InterNetJavaFXMajorVersionAddForm retnew = new InterNetJavaFXMajorVersionAddForm( formManager, javafxSchema, argFocus, closeCallback, allowSave );
		return( retnew );
	}

	public CFBorderPane newViewEditForm( ICFFormManager formManager, IInterNetMajorVersionObj argFocus, ICFFormClosedCallback closeCallback, boolean cameFromAdd ) {
		InterNetJavaFXMajorVersionViewEditForm retnew = new InterNetJavaFXMajorVersionViewEditForm( formManager, javafxSchema, argFocus, closeCallback, cameFromAdd );
		return( retnew );
	}
}
