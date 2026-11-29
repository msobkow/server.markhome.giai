
// Description: Java JPA Factory interface for DelSubDep3.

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

package server.markhome.giai.v1_1.busmodel.busmodel;

import java.lang.reflect.*;
import java.net.*;
import java.rmi.*;
import java.sql.*;
import java.text.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;

import server.markhome.giai.v1_1.busmodel.busmodelprotobj.*;

/*
 *	IBusModelDelSubDep3Factory interface for DelSubDep3
 */
public interface IBusModelDelSubDep3Factory extends IBusModelProtDelSubDep3Factory
{

	/**
	 *	Allocate a DelSubDep2Idx key over DelSubDep3 instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelDelSubDep3ByDelSubDep2IdxKey newByDelSubDep2IdxKey();

	/**
	 *	Allocate a protected DelSubDep2Idx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtDelSubDep3ByDelSubDep2IdxKey asProtected(IBusModelDelSubDep3ByDelSubDep2IdxKey src);

	/**
	 *	Allocate a public DelSubDep2Idx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubDelSubDep3ByDelSubDep2IdxKey asPublic(IBusModelDelSubDep3ByDelSubDep2IdxKey src);

	/**
	 *	Allocate a UNameIdx key over DelSubDep3 instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelDelSubDep3ByUNameIdxKey newByUNameIdxKey();

	/**
	 *	Allocate a protected UNameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtDelSubDep3ByUNameIdxKey asProtected(IBusModelDelSubDep3ByUNameIdxKey src);

	/**
	 *	Allocate a public UNameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubDelSubDep3ByUNameIdxKey asPublic(IBusModelDelSubDep3ByUNameIdxKey src);

	/**
	 *	Allocate a DelSubDep3 interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelDelSubDep3 newRec();

	/**
	 *	Allocate a protected DelSubDep3 interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtDelSubDep3 asProtected(IBusModelDelSubDep3 src);

	/**
	 *	Allocate a public DelSubDep3 interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubDelSubDep3 asPublic(IBusModelDelSubDep3 src);

	/**
	 *	Allocate a DelSubDep3 history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelDelSubDep3H newHRec();

	/**
	 *	Allocate a protected DelSubDep3 history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtDelSubDep3H asProtected(IBusModelDelSubDep3H src);

	/**
	 *	Allocate a public DelSubDep3 history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubDelSubDep3H asPublic(IBusModelDelSubDep3H src);

}
