// Description: Java 25 JavaFX Display Element Factory for MimeType.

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
 *	InterNetJavaFXMimeTypeFactory JavaFX Display Element Factory
 *	for MimeType.
 */
public class InterNetJavaFXMimeTypeFactory
implements IInterNetJavaFXMimeTypeFactory
{
	protected IInterNetJavaFXSchema javafxSchema = null;

	public InterNetJavaFXMimeTypeFactory( IInterNetJavaFXSchema argSchema ) {
		final String S_ProcName = "construct-schema";
		if( argSchema == null ) {
			throw IYCFNullArgumentException.getService().getInstance( this.getClass(),
				S_ProcName,
				1,
				"argSchema" );
		}
		javafxSchema = argSchema;
	}

	public CFGridPane newAttrPane( ICFFormManager formManager, IInterNetMimeTypeObj argFocus ) {
		InterNetJavaFXMimeTypeAttrPane retnew = new InterNetJavaFXMimeTypeAttrPane( formManager, javafxSchema, argFocus );
		return( retnew );
	}

	public CFBorderPane newListPane( ICFFormManager formManager,
		ICFLibAnyObj argContainer,
		IInterNetMimeTypeObj argFocus,
		Collection<IInterNetMimeTypeObj> argDataCollection,
		ICFRefreshCallback refreshCallback,
		boolean sortByChain )
	{
		InterNetJavaFXMimeTypeListPane retnew = new InterNetJavaFXMimeTypeListPane( formManager,
			javafxSchema,
			argContainer,
			argFocus,
			argDataCollection,
			refreshCallback,
			sortByChain );
		return( retnew );
	}

	public CFBorderPane newPickerPane( ICFFormManager formManager,
		IInterNetMimeTypeObj argFocus,
		ICFLibAnyObj argContainer,
		Collection<IInterNetMimeTypeObj> argDataCollection,
		IInterNetJavaFXMimeTypeChosen whenChosen )
	{
		InterNetJavaFXMimeTypePickerPane retnew = new InterNetJavaFXMimeTypePickerPane( formManager,
			javafxSchema,
			argFocus,
			argContainer,
			argDataCollection,
			whenChosen );
		return( retnew );
	}

	public CFTabPane newEltTabPane( ICFFormManager formManager, IInterNetMimeTypeObj argFocus ) {
		InterNetJavaFXMimeTypeEltTabPane retnew = new InterNetJavaFXMimeTypeEltTabPane( formManager, javafxSchema, argFocus );
		return( retnew );
	}

	public CFSplitPane newAddPane( ICFFormManager formManager, IInterNetMimeTypeObj argFocus ) {
		InterNetJavaFXMimeTypeAddPane retnew = new InterNetJavaFXMimeTypeAddPane( formManager, javafxSchema, argFocus );
		return( retnew );
	}

	public CFSplitPane newViewEditPane( ICFFormManager formManager, IInterNetMimeTypeObj argFocus ) {
		InterNetJavaFXMimeTypeViewEditPane retnew = new InterNetJavaFXMimeTypeViewEditPane( formManager, javafxSchema, argFocus );
		return( retnew );
	}

	public CFBorderPane newAskDeleteForm( ICFFormManager formManager, IInterNetMimeTypeObj argFocus, ICFDeleteCallback callback ) {
		InterNetJavaFXMimeTypeAskDeleteForm retnew = new InterNetJavaFXMimeTypeAskDeleteForm( formManager, javafxSchema, argFocus, callback );
		return( retnew );
	}

	public CFBorderPane newFinderForm( ICFFormManager formManager ) {
		InterNetJavaFXMimeTypeFinderForm retnew = new InterNetJavaFXMimeTypeFinderForm( formManager, javafxSchema );
		return( retnew );
	}

	public CFBorderPane newPickerForm( ICFFormManager formManager,
		IInterNetMimeTypeObj argFocus,
		ICFLibAnyObj argContainer,
		Collection<IInterNetMimeTypeObj> argDataCollection,
		IInterNetJavaFXMimeTypeChosen whenChosen )
	{
		InterNetJavaFXMimeTypePickerForm retnew = new InterNetJavaFXMimeTypePickerForm( formManager,
			javafxSchema,
			argFocus,
			argContainer,
			argDataCollection,
			whenChosen );
		return( retnew );
	}

	public CFBorderPane newAddForm( ICFFormManager formManager, IInterNetMimeTypeObj argFocus, ICFFormClosedCallback closeCallback, boolean allowSave ) {
		InterNetJavaFXMimeTypeAddForm retnew = new InterNetJavaFXMimeTypeAddForm( formManager, javafxSchema, argFocus, closeCallback, allowSave );
		return( retnew );
	}

	public CFBorderPane newViewEditForm( ICFFormManager formManager, IInterNetMimeTypeObj argFocus, ICFFormClosedCallback closeCallback, boolean cameFromAdd ) {
		InterNetJavaFXMimeTypeViewEditForm retnew = new InterNetJavaFXMimeTypeViewEditForm( formManager, javafxSchema, argFocus, closeCallback, cameFromAdd );
		return( retnew );
	}
}
