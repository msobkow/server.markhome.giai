// Description: Java 25 Instance Edit Object interface for InterNet TableInfo.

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

package server.markhome.giai.v1_1.secure.secureobj;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;

public interface IInterNetTableInfoEditObj
	extends IInterNetTableInfoObj, ISecureTableInfoEditObj
{
	/*
	 *	create() may return a different instance than the
	 *	one used to invoke the operation.  All future references
	 *	should be to the returned instance, not the original
	 *	invoker.  You should lose all references to the original
	 *	invoker.
	 *
	 *	@return The created instance.
	 */
	ISecureTableInfoObj create();

	/*
	 *	Update the instance.
	 */
	SecureTableInfoEditObj update();

	/**
	 *	Get the ISecureTableInfoObj instance referenced by the SuperRef key.
	 *
	 *	@return	The ISecureTableInfoObj instance referenced by the SuperRef key.
	 */
	ISecureTableInfoObj getOptionalParentSuperRef();

	/**
	 *	Get the optional ISecureTableInfoObj instance referenced by the SuperRef key.
	 *
	 *	@return	The optional ISecureTableInfoObj instance referenced by the SuperRef key.
	 */
	ISecureTableInfoObj getOptionalParentSuperRef( boolean forceRead );

	/**
	 *	Set the ISecureTableInfoObj instance referenced by the SuperRef key.
	 *
	 *	@param	value	the ISecureTableInfoObj instance to be referenced by the SuperRef key.
	 */
	void setOptionalParentSuperRef( ISecureTableInfoObj value );

	/**
	 *	Get a list ISecureTableInfoObj instances referenced by the SubRefs key.
	 *
	 *	@return	The (potentially empty) list of ISecureTableInfoObj instances referenced by the SubRefs key.
	 */
	List<ISecureTableInfoObj> getOptionalChildrenSubRefs();

	public void copyRecToOrig();
	public void copyOrigToRec();

}
