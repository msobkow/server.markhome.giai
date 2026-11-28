// Description: Java 25 JavaFX Display Element Factory Interface for MajorVersion.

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
 *	IInterNetJavaFXMajorVersionFactory JavaFX Display Element Factory Interface
 *	for MajorVersion.
 */
public interface IInterNetJavaFXMajorVersionFactory
{
	public CFGridPane newAttrPane( ICFFormManager formManager, IInterNetMajorVersionObj javaFXFocus );

	public CFBorderPane newListPane( ICFFormManager formManager,
		IInterNetSubProjectObj argContainer,
		IInterNetMajorVersionObj argFocus,
		Collection<IInterNetMajorVersionObj> argDataCollection,
		ICFRefreshCallback refreshCallback,
		boolean sortByChain );

	public CFBorderPane newPickerPane( ICFFormManager formManager,
		IInterNetMajorVersionObj argFocus,
		IInterNetSubProjectObj argContainer,
		Collection<IInterNetMajorVersionObj> argDataCollection,
		IInterNetJavaFXMajorVersionChosen whenChosen );

	public CFTabPane newEltTabPane( ICFFormManager formManger, IInterNetMajorVersionObj javaFXFocus );

	public CFBorderPane newAskDeleteForm( ICFFormManager formManager, IInterNetMajorVersionObj javaFXFocus, ICFDeleteCallback callback );

	public CFSplitPane newAddPane( ICFFormManager formManger, IInterNetMajorVersionObj javaFXFocus );

	public CFSplitPane newViewEditPane( ICFFormManager formManger, IInterNetMajorVersionObj javaFXFocus );

	public CFBorderPane newPickerForm( ICFFormManager formManager,
		IInterNetMajorVersionObj javaFXFocus,
		IInterNetSubProjectObj argContainer,
		Collection<IInterNetMajorVersionObj> argDataCollection,
		IInterNetJavaFXMajorVersionChosen whenChosen );

	public CFBorderPane newAddForm( ICFFormManager formManager, IInterNetMajorVersionObj javaFXFocus, ICFFormClosedCallback closeCallback, boolean allowSave );

	public CFBorderPane newViewEditForm( ICFFormManager formManager, IInterNetMajorVersionObj javaFXFocus, ICFFormClosedCallback closeCallback, boolean cameFromAdd );
}
