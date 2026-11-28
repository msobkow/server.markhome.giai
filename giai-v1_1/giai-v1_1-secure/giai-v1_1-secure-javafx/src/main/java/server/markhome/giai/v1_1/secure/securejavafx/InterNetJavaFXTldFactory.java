// Description: Java 25 JavaFX Display Element Factory for Tld.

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
 *	InterNetJavaFXTldFactory JavaFX Display Element Factory
 *	for Tld.
 */
public class InterNetJavaFXTldFactory
implements IInterNetJavaFXTldFactory
{
	protected IInterNetJavaFXSchema javafxSchema = null;

	public InterNetJavaFXTldFactory( IInterNetJavaFXSchema argSchema ) {
		final String S_ProcName = "construct-schema";
		if( argSchema == null ) {
			throw IYCFNullArgumentException.getService().getInstance( this.getClass(),
				S_ProcName,
				1,
				"argSchema" );
		}
		javafxSchema = argSchema;
	}

	public CFGridPane newAttrPane( ICFFormManager formManager, IInterNetTldObj argFocus ) {
		InterNetJavaFXTldAttrPane retnew = new InterNetJavaFXTldAttrPane( formManager, javafxSchema, argFocus );
		return( retnew );
	}

	public CFBorderPane newListPane( ICFFormManager formManager,
		ISecureTenantObj argContainer,
		IInterNetTldObj argFocus,
		Collection<IInterNetTldObj> argDataCollection,
		ICFRefreshCallback refreshCallback,
		boolean sortByChain )
	{
		InterNetJavaFXTldListPane retnew = new InterNetJavaFXTldListPane( formManager,
			javafxSchema,
			argContainer,
			argFocus,
			argDataCollection,
			refreshCallback,
			sortByChain );
		return( retnew );
	}

	public CFBorderPane newPickerPane( ICFFormManager formManager,
		IInterNetTldObj argFocus,
		ISecureTenantObj argContainer,
		Collection<IInterNetTldObj> argDataCollection,
		IInterNetJavaFXTldChosen whenChosen )
	{
		InterNetJavaFXTldPickerPane retnew = new InterNetJavaFXTldPickerPane( formManager,
			javafxSchema,
			argFocus,
			argContainer,
			argDataCollection,
			whenChosen );
		return( retnew );
	}

	public CFTabPane newEltTabPane( ICFFormManager formManager, IInterNetTldObj argFocus ) {
		InterNetJavaFXTldEltTabPane retnew = new InterNetJavaFXTldEltTabPane( formManager, javafxSchema, argFocus );
		return( retnew );
	}

	public CFSplitPane newAddPane( ICFFormManager formManager, IInterNetTldObj argFocus ) {
		InterNetJavaFXTldAddPane retnew = new InterNetJavaFXTldAddPane( formManager, javafxSchema, argFocus );
		return( retnew );
	}

	public CFSplitPane newViewEditPane( ICFFormManager formManager, IInterNetTldObj argFocus ) {
		InterNetJavaFXTldViewEditPane retnew = new InterNetJavaFXTldViewEditPane( formManager, javafxSchema, argFocus );
		return( retnew );
	}

	public CFBorderPane newAskDeleteForm( ICFFormManager formManager, IInterNetTldObj argFocus, ICFDeleteCallback callback ) {
		InterNetJavaFXTldAskDeleteForm retnew = new InterNetJavaFXTldAskDeleteForm( formManager, javafxSchema, argFocus, callback );
		return( retnew );
	}

	public CFBorderPane newFinderForm( ICFFormManager formManager ) {
		InterNetJavaFXTldFinderForm retnew = new InterNetJavaFXTldFinderForm( formManager, javafxSchema );
		return( retnew );
	}

	public CFBorderPane newPickerForm( ICFFormManager formManager,
		IInterNetTldObj argFocus,
		ISecureTenantObj argContainer,
		Collection<IInterNetTldObj> argDataCollection,
		IInterNetJavaFXTldChosen whenChosen )
	{
		InterNetJavaFXTldPickerForm retnew = new InterNetJavaFXTldPickerForm( formManager,
			javafxSchema,
			argFocus,
			argContainer,
			argDataCollection,
			whenChosen );
		return( retnew );
	}

	public CFBorderPane newAddForm( ICFFormManager formManager, IInterNetTldObj argFocus, ICFFormClosedCallback closeCallback, boolean allowSave ) {
		InterNetJavaFXTldAddForm retnew = new InterNetJavaFXTldAddForm( formManager, javafxSchema, argFocus, closeCallback, allowSave );
		return( retnew );
	}

	public CFBorderPane newViewEditForm( ICFFormManager formManager, IInterNetTldObj argFocus, ICFFormClosedCallback closeCallback, boolean cameFromAdd ) {
		InterNetJavaFXTldViewEditForm retnew = new InterNetJavaFXTldViewEditForm( formManager, javafxSchema, argFocus, closeCallback, cameFromAdd );
		return( retnew );
	}
}
