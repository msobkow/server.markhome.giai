
// Description: Java JPA Factory interface for Int16Type.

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
 *	IBusModelInt16TypeFactory interface for Int16Type
 */
public interface IBusModelInt16TypeFactory extends IBusModelProtInt16TypeFactory
{

	/**
	 *	Allocate a SchemaIdx key over Int16Type instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelInt16TypeBySchemaIdxKey newBySchemaIdxKey();

	/**
	 *	Allocate a protected SchemaIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtInt16TypeBySchemaIdxKey asProtected(IBusModelInt16TypeBySchemaIdxKey src);

	/**
	 *	Allocate a public SchemaIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubInt16TypeBySchemaIdxKey asPublic(IBusModelInt16TypeBySchemaIdxKey src);

	/**
	 *	Allocate a Int16Type interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelInt16Type newRec();

	/**
	 *	Allocate a protected Int16Type interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtInt16Type asProtected(IBusModelInt16Type src);

	/**
	 *	Allocate a public Int16Type interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubInt16Type asPublic(IBusModelInt16Type src);

	/**
	 *	Allocate a Int16Type history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelInt16TypeH newHRec();

	/**
	 *	Allocate a protected Int16Type history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtInt16TypeH asProtected(IBusModelInt16TypeH src);

	/**
	 *	Allocate a public Int16Type history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubInt16TypeH asPublic(IBusModelInt16TypeH src);

}
