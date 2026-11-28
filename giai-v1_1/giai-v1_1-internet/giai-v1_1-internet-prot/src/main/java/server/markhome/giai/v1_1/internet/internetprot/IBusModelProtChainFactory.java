
// Description: Java Protected Factory interface for Chain.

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

package server.markhome.giai.v1_1.internet.internetprot;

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
 *	IBusModelProtChainFactory protected interface for Chain
 */
public interface IBusModelProtChainFactory extends IBusModelPubChainFactory
{

	/**
	 *	Allocate a protected primary history key for Chain instances.
	 *
	 *	@return	The new instance.
	 */
	IBusModelProtChainHPKey newProtHPKey();

	/**
	 *	Allocate a public primary history key for Chain instances from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	IBusModelPubChainHPKey asPublic(IBusModelProtChainHPKey src);

	/**
	 *	Allocate a protected ChainTableIdx key over protected Chain instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtChainByChainTableIdxKey newProtByChainTableIdxKey();

	/**
	 *	Allocate a public ChainTableIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubChainByChainTableIdxKey asPublic(IBusModelProtChainByChainTableIdxKey src);

	/**
	 *	Allocate a protected DefSchemaIdx key over protected Chain instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtChainByDefSchemaIdxKey newProtByDefSchemaIdxKey();

	/**
	 *	Allocate a public DefSchemaIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubChainByDefSchemaIdxKey asPublic(IBusModelProtChainByDefSchemaIdxKey src);

	/**
	 *	Allocate a protected UNameIdx key over protected Chain instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtChainByUNameIdxKey newProtByUNameIdxKey();

	/**
	 *	Allocate a public UNameIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubChainByUNameIdxKey asPublic(IBusModelProtChainByUNameIdxKey src);

	/**
	 *	Allocate a protected PrevRelIdx key over protected Chain instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtChainByPrevRelIdxKey newProtByPrevRelIdxKey();

	/**
	 *	Allocate a public PrevRelIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubChainByPrevRelIdxKey asPublic(IBusModelProtChainByPrevRelIdxKey src);

	/**
	 *	Allocate a protected NextRelIdx key over protected Chain instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtChainByNextRelIdxKey newProtByNextRelIdxKey();

	/**
	 *	Allocate a public NextRelIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubChainByNextRelIdxKey asPublic(IBusModelProtChainByNextRelIdxKey src);

	/**
	 *	Allocate a protected Chain interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtChain newProtRec();

	/**
	 *	Allocate a public Chain interface from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubChain asPublic(IBusModelProtChain src);

	/**
	 *	Allocate a protected Chain history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtChainH newProtHRec();

	/**
	 *	Allocate a public Chain history interface implementation from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubChainH asPublic(IBusModelProtChainH src);

}
