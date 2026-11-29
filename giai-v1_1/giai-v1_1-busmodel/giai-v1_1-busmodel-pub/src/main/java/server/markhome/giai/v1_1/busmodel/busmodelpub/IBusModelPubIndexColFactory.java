
// Description: Java Public Factory interface for IndexCol.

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

package server.markhome.giai.v1_1.busmodel.busmodelpub;

import java.lang.reflect.*;
import java.net.*;
import java.rmi.*;
import java.sql.*;
import java.text.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.internet.internetpub.*;

/*
 *	IBusModelPubIndexColFactory public interface for IndexCol
 */
public interface IBusModelPubIndexColFactory
{

	/**
	 *	Allocate a public primary history key for IndexCol instances.
	 *
	 *	@return	The new instance.
	 */
	IBusModelPubIndexColHPKey newPubHPKey();

	/**
	 *	Allocate a public UNameIdx key over public IndexCol instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubIndexColByUNameIdxKey newPubByUNameIdxKey();

	/**
	 *	Allocate a public IndexIdx key over public IndexCol instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubIndexColByIndexIdxKey newPubByIndexIdxKey();

	/**
	 *	Allocate a public DefSchemaIdx key over public IndexCol instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubIndexColByDefSchemaIdxKey newPubByDefSchemaIdxKey();

	/**
	 *	Allocate a public ColIdx key over public IndexCol instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubIndexColByColIdxKey newPubByColIdxKey();

	/**
	 *	Allocate a public PrevIdx key over public IndexCol instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubIndexColByPrevIdxKey newPubByPrevIdxKey();

	/**
	 *	Allocate a public NextIdx key over public IndexCol instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubIndexColByNextIdxKey newPubByNextIdxKey();

	/**
	 *	Allocate a public IdxPrevIdx key over public IndexCol instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubIndexColByIdxPrevIdxKey newPubByIdxPrevIdxKey();

	/**
	 *	Allocate a public IdxNextIdx key over public IndexCol instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubIndexColByIdxNextIdxKey newPubByIdxNextIdxKey();

	/**
	 *	Allocate a public IndexCol interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubIndexCol newPubRec();

	/**
	 *	Allocate a public IndexCol history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubIndexColH newPubHRec();

}
