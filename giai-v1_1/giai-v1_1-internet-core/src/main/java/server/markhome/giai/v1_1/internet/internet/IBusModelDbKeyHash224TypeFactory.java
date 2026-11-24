
// Description: Java JPA Factory interface for DbKeyHash224Type.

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
 *	IBusModelDbKeyHash224TypeFactory interface for DbKeyHash224Type
 */
public interface IBusModelDbKeyHash224TypeFactory extends IBusModelProtDbKeyHash224TypeFactory
{

	/**
	 *	Allocate a SchemaIdx key over DbKeyHash224Type instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelDbKeyHash224TypeBySchemaIdxKey newBySchemaIdxKey();

	/**
	 *	Allocate a protected SchemaIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtDbKeyHash224TypeBySchemaIdxKey asProtected(IBusModelDbKeyHash224TypeBySchemaIdxKey src);

	/**
	 *	Allocate a public SchemaIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubDbKeyHash224TypeBySchemaIdxKey asPublic(IBusModelDbKeyHash224TypeBySchemaIdxKey src);

	/**
	 *	Allocate a DbKeyHash224Type interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelDbKeyHash224Type newRec();

	/**
	 *	Allocate a protected DbKeyHash224Type interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtDbKeyHash224Type asProtected(IBusModelDbKeyHash224Type src);

	/**
	 *	Allocate a public DbKeyHash224Type interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubDbKeyHash224Type asPublic(IBusModelDbKeyHash224Type src);

	/**
	 *	Allocate a DbKeyHash224Type history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelDbKeyHash224TypeH newHRec();

	/**
	 *	Allocate a protected DbKeyHash224Type history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtDbKeyHash224TypeH asProtected(IBusModelDbKeyHash224TypeH src);

	/**
	 *	Allocate a public DbKeyHash224Type history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubDbKeyHash224TypeH asPublic(IBusModelDbKeyHash224TypeH src);

}
