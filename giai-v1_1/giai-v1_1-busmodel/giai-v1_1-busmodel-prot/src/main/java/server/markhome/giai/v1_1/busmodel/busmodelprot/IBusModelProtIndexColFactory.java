
// Description: Java Protected Factory interface for IndexCol.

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

package server.markhome.giai.v1_1.busmodel.busmodelprot;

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
import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.internet.internetpub.*;
import server.markhome.giai.v1_1.busmodel.busmodelpub.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.busmodel.busmodelpubobj.*;
import server.markhome.giai.v1_1.busmodel.busmodelprotobj.*;

/*
 *	IBusModelProtIndexColFactory protected interface for IndexCol
 */
public interface IBusModelProtIndexColFactory extends IBusModelPubIndexColFactory
{

	/**
	 *	Allocate a protected primary history key for IndexCol instances.
	 *
	 *	@return	The new instance.
	 */
	IBusModelProtIndexColHPKey newProtHPKey();

	/**
	 *	Allocate a public primary history key for IndexCol instances from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	IBusModelPubIndexColHPKey asPublic(IBusModelProtIndexColHPKey src);

	/**
	 *	Allocate a protected UNameIdx key over protected IndexCol instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtIndexColByUNameIdxKey newProtByUNameIdxKey();

	/**
	 *	Allocate a public UNameIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubIndexColByUNameIdxKey asPublic(IBusModelProtIndexColByUNameIdxKey src);

	/**
	 *	Allocate a protected IndexIdx key over protected IndexCol instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtIndexColByIndexIdxKey newProtByIndexIdxKey();

	/**
	 *	Allocate a public IndexIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubIndexColByIndexIdxKey asPublic(IBusModelProtIndexColByIndexIdxKey src);

	/**
	 *	Allocate a protected DefSchemaIdx key over protected IndexCol instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtIndexColByDefSchemaIdxKey newProtByDefSchemaIdxKey();

	/**
	 *	Allocate a public DefSchemaIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubIndexColByDefSchemaIdxKey asPublic(IBusModelProtIndexColByDefSchemaIdxKey src);

	/**
	 *	Allocate a protected ColIdx key over protected IndexCol instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtIndexColByColIdxKey newProtByColIdxKey();

	/**
	 *	Allocate a public ColIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubIndexColByColIdxKey asPublic(IBusModelProtIndexColByColIdxKey src);

	/**
	 *	Allocate a protected PrevIdx key over protected IndexCol instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtIndexColByPrevIdxKey newProtByPrevIdxKey();

	/**
	 *	Allocate a public PrevIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubIndexColByPrevIdxKey asPublic(IBusModelProtIndexColByPrevIdxKey src);

	/**
	 *	Allocate a protected NextIdx key over protected IndexCol instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtIndexColByNextIdxKey newProtByNextIdxKey();

	/**
	 *	Allocate a public NextIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubIndexColByNextIdxKey asPublic(IBusModelProtIndexColByNextIdxKey src);

	/**
	 *	Allocate a protected IdxPrevIdx key over protected IndexCol instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtIndexColByIdxPrevIdxKey newProtByIdxPrevIdxKey();

	/**
	 *	Allocate a public IdxPrevIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubIndexColByIdxPrevIdxKey asPublic(IBusModelProtIndexColByIdxPrevIdxKey src);

	/**
	 *	Allocate a protected IdxNextIdx key over protected IndexCol instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtIndexColByIdxNextIdxKey newProtByIdxNextIdxKey();

	/**
	 *	Allocate a public IdxNextIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubIndexColByIdxNextIdxKey asPublic(IBusModelProtIndexColByIdxNextIdxKey src);

	/**
	 *	Allocate a protected IndexCol interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtIndexCol newProtRec();

	/**
	 *	Allocate a public IndexCol interface from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubIndexCol asPublic(IBusModelProtIndexCol src);

	/**
	 *	Allocate a protected IndexCol history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtIndexColH newProtHRec();

	/**
	 *	Allocate a public IndexCol history interface implementation from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubIndexColH asPublic(IBusModelProtIndexColH src);

}
