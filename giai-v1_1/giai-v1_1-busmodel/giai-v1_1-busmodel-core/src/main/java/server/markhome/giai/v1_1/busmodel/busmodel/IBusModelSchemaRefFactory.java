
// Description: Java JPA Factory interface for SchemaRef.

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
 *	IBusModelSchemaRefFactory interface for SchemaRef
 */
public interface IBusModelSchemaRefFactory extends IBusModelProtSchemaRefFactory
{

	/**
	 *	Allocate a SchemaIdx key over SchemaRef instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelSchemaRefBySchemaIdxKey newBySchemaIdxKey();

	/**
	 *	Allocate a protected SchemaIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtSchemaRefBySchemaIdxKey asProtected(IBusModelSchemaRefBySchemaIdxKey src);

	/**
	 *	Allocate a public SchemaIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubSchemaRefBySchemaIdxKey asPublic(IBusModelSchemaRefBySchemaIdxKey src);

	/**
	 *	Allocate a UNameIdx key over SchemaRef instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelSchemaRefByUNameIdxKey newByUNameIdxKey();

	/**
	 *	Allocate a protected UNameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtSchemaRefByUNameIdxKey asProtected(IBusModelSchemaRefByUNameIdxKey src);

	/**
	 *	Allocate a public UNameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubSchemaRefByUNameIdxKey asPublic(IBusModelSchemaRefByUNameIdxKey src);

	/**
	 *	Allocate a RefSchemaIdx key over SchemaRef instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelSchemaRefByRefSchemaIdxKey newByRefSchemaIdxKey();

	/**
	 *	Allocate a protected RefSchemaIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtSchemaRefByRefSchemaIdxKey asProtected(IBusModelSchemaRefByRefSchemaIdxKey src);

	/**
	 *	Allocate a public RefSchemaIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubSchemaRefByRefSchemaIdxKey asPublic(IBusModelSchemaRefByRefSchemaIdxKey src);

	/**
	 *	Allocate a PrevIdx key over SchemaRef instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelSchemaRefByPrevIdxKey newByPrevIdxKey();

	/**
	 *	Allocate a protected PrevIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtSchemaRefByPrevIdxKey asProtected(IBusModelSchemaRefByPrevIdxKey src);

	/**
	 *	Allocate a public PrevIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubSchemaRefByPrevIdxKey asPublic(IBusModelSchemaRefByPrevIdxKey src);

	/**
	 *	Allocate a NextIdx key over SchemaRef instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelSchemaRefByNextIdxKey newByNextIdxKey();

	/**
	 *	Allocate a protected NextIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtSchemaRefByNextIdxKey asProtected(IBusModelSchemaRefByNextIdxKey src);

	/**
	 *	Allocate a public NextIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubSchemaRefByNextIdxKey asPublic(IBusModelSchemaRefByNextIdxKey src);

	/**
	 *	Allocate a SchemaRef interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelSchemaRef newRec();

	/**
	 *	Allocate a protected SchemaRef interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtSchemaRef asProtected(IBusModelSchemaRef src);

	/**
	 *	Allocate a public SchemaRef interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubSchemaRef asPublic(IBusModelSchemaRef src);

	/**
	 *	Allocate a SchemaRef history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelSchemaRefH newHRec();

	/**
	 *	Allocate a protected SchemaRef history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtSchemaRefH asProtected(IBusModelSchemaRefH src);

	/**
	 *	Allocate a public SchemaRef history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubSchemaRefH asPublic(IBusModelSchemaRefH src);

}
