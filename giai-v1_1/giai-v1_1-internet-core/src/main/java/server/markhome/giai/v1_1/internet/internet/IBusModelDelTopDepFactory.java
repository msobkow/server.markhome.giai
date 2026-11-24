
// Description: Java JPA Factory interface for DelTopDep.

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

package server.markhome.giai.v1_1.internet.internet;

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
 *	IBusModelDelTopDepFactory interface for DelTopDep
 */
public interface IBusModelDelTopDepFactory extends IBusModelProtDelTopDepFactory
{

	/**
	 *	Allocate a DelTopDepTblIdx key over DelTopDep instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelDelTopDepByDelTopDepTblIdxKey newByDelTopDepTblIdxKey();

	/**
	 *	Allocate a protected DelTopDepTblIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtDelTopDepByDelTopDepTblIdxKey asProtected(IBusModelDelTopDepByDelTopDepTblIdxKey src);

	/**
	 *	Allocate a public DelTopDepTblIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubDelTopDepByDelTopDepTblIdxKey asPublic(IBusModelDelTopDepByDelTopDepTblIdxKey src);

	/**
	 *	Allocate a UNameIdx key over DelTopDep instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelDelTopDepByUNameIdxKey newByUNameIdxKey();

	/**
	 *	Allocate a protected UNameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtDelTopDepByUNameIdxKey asProtected(IBusModelDelTopDepByUNameIdxKey src);

	/**
	 *	Allocate a public UNameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubDelTopDepByUNameIdxKey asPublic(IBusModelDelTopDepByUNameIdxKey src);

	/**
	 *	Allocate a PrevIdx key over DelTopDep instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelDelTopDepByPrevIdxKey newByPrevIdxKey();

	/**
	 *	Allocate a protected PrevIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtDelTopDepByPrevIdxKey asProtected(IBusModelDelTopDepByPrevIdxKey src);

	/**
	 *	Allocate a public PrevIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubDelTopDepByPrevIdxKey asPublic(IBusModelDelTopDepByPrevIdxKey src);

	/**
	 *	Allocate a NextIdx key over DelTopDep instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelDelTopDepByNextIdxKey newByNextIdxKey();

	/**
	 *	Allocate a protected NextIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtDelTopDepByNextIdxKey asProtected(IBusModelDelTopDepByNextIdxKey src);

	/**
	 *	Allocate a public NextIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubDelTopDepByNextIdxKey asPublic(IBusModelDelTopDepByNextIdxKey src);

	/**
	 *	Allocate a DelTopDep interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelDelTopDep newRec();

	/**
	 *	Allocate a protected DelTopDep interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtDelTopDep asProtected(IBusModelDelTopDep src);

	/**
	 *	Allocate a public DelTopDep interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubDelTopDep asPublic(IBusModelDelTopDep src);

	/**
	 *	Allocate a DelTopDep history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelDelTopDepH newHRec();

	/**
	 *	Allocate a protected DelTopDep history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtDelTopDepH asProtected(IBusModelDelTopDepH src);

	/**
	 *	Allocate a public DelTopDep history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubDelTopDepH asPublic(IBusModelDelTopDepH src);

}
