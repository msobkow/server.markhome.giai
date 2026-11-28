// Description: Java 25 JavaFX Display Element Factory for TopDomain.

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
 *	InterNetJavaFXTopDomainFactory JavaFX Display Element Factory
 *	for TopDomain.
 */
public class InterNetJavaFXTopDomainFactory
implements IInterNetJavaFXTopDomainFactory
{
	protected IInterNetJavaFXSchema javafxSchema = null;

	public InterNetJavaFXTopDomainFactory( IInterNetJavaFXSchema argSchema ) {
		final String S_ProcName = "construct-schema";
		if( argSchema == null ) {
			throw IYCFNullArgumentException.getService().getInstance( this.getClass(),
				S_ProcName,
				1,
				"argSchema" );
		}
		javafxSchema = argSchema;
	}

	public CFGridPane newAttrPane( ICFFormManager formManager, IInterNetTopDomainObj argFocus ) {
		InterNetJavaFXTopDomainAttrPane retnew = new InterNetJavaFXTopDomainAttrPane( formManager, javafxSchema, argFocus );
		return( retnew );
	}

	public CFBorderPane newListPane( ICFFormManager formManager,
		IInterNetTldObj argContainer,
		IInterNetTopDomainObj argFocus,
		Collection<IInterNetTopDomainObj> argDataCollection,
		ICFRefreshCallback refreshCallback,
		boolean sortByChain )
	{
		InterNetJavaFXTopDomainListPane retnew = new InterNetJavaFXTopDomainListPane( formManager,
			javafxSchema,
			argContainer,
			argFocus,
			argDataCollection,
			refreshCallback,
			sortByChain );
		return( retnew );
	}

	public CFBorderPane newPickerPane( ICFFormManager formManager,
		IInterNetTopDomainObj argFocus,
		IInterNetTldObj argContainer,
		Collection<IInterNetTopDomainObj> argDataCollection,
		IInterNetJavaFXTopDomainChosen whenChosen )
	{
		InterNetJavaFXTopDomainPickerPane retnew = new InterNetJavaFXTopDomainPickerPane( formManager,
			javafxSchema,
			argFocus,
			argContainer,
			argDataCollection,
			whenChosen );
		return( retnew );
	}

	public CFTabPane newEltTabPane( ICFFormManager formManager, IInterNetTopDomainObj argFocus ) {
		InterNetJavaFXTopDomainEltTabPane retnew = new InterNetJavaFXTopDomainEltTabPane( formManager, javafxSchema, argFocus );
		return( retnew );
	}

	public CFSplitPane newAddPane( ICFFormManager formManager, IInterNetTopDomainObj argFocus ) {
		InterNetJavaFXTopDomainAddPane retnew = new InterNetJavaFXTopDomainAddPane( formManager, javafxSchema, argFocus );
		return( retnew );
	}

	public CFSplitPane newViewEditPane( ICFFormManager formManager, IInterNetTopDomainObj argFocus ) {
		InterNetJavaFXTopDomainViewEditPane retnew = new InterNetJavaFXTopDomainViewEditPane( formManager, javafxSchema, argFocus );
		return( retnew );
	}

	public CFBorderPane newAskDeleteForm( ICFFormManager formManager, IInterNetTopDomainObj argFocus, ICFDeleteCallback callback ) {
		InterNetJavaFXTopDomainAskDeleteForm retnew = new InterNetJavaFXTopDomainAskDeleteForm( formManager, javafxSchema, argFocus, callback );
		return( retnew );
	}

	public CFBorderPane newPickerForm( ICFFormManager formManager,
		IInterNetTopDomainObj argFocus,
		IInterNetTldObj argContainer,
		Collection<IInterNetTopDomainObj> argDataCollection,
		IInterNetJavaFXTopDomainChosen whenChosen )
	{
		InterNetJavaFXTopDomainPickerForm retnew = new InterNetJavaFXTopDomainPickerForm( formManager,
			javafxSchema,
			argFocus,
			argContainer,
			argDataCollection,
			whenChosen );
		return( retnew );
	}

	public CFBorderPane newAddForm( ICFFormManager formManager, IInterNetTopDomainObj argFocus, ICFFormClosedCallback closeCallback, boolean allowSave ) {
		InterNetJavaFXTopDomainAddForm retnew = new InterNetJavaFXTopDomainAddForm( formManager, javafxSchema, argFocus, closeCallback, allowSave );
		return( retnew );
	}

	public CFBorderPane newViewEditForm( ICFFormManager formManager, IInterNetTopDomainObj argFocus, ICFFormClosedCallback closeCallback, boolean cameFromAdd ) {
		InterNetJavaFXTopDomainViewEditForm retnew = new InterNetJavaFXTopDomainViewEditForm( formManager, javafxSchema, argFocus, closeCallback, cameFromAdd );
		return( retnew );
	}
}
