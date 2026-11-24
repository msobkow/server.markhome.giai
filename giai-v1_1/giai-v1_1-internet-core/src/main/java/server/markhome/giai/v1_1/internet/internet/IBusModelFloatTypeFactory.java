
// Description: Java JPA Factory interface for FloatType.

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
 *	IBusModelFloatTypeFactory interface for FloatType
 */
public interface IBusModelFloatTypeFactory extends IBusModelProtFloatTypeFactory
{

	/**
	 *	Allocate a SchemaIdx key over FloatType instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelFloatTypeBySchemaIdxKey newBySchemaIdxKey();

	/**
	 *	Allocate a protected SchemaIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtFloatTypeBySchemaIdxKey asProtected(IBusModelFloatTypeBySchemaIdxKey src);

	/**
	 *	Allocate a public SchemaIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubFloatTypeBySchemaIdxKey asPublic(IBusModelFloatTypeBySchemaIdxKey src);

	/**
	 *	Allocate a FloatType interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelFloatType newRec();

	/**
	 *	Allocate a protected FloatType interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtFloatType asProtected(IBusModelFloatType src);

	/**
	 *	Allocate a public FloatType interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubFloatType asPublic(IBusModelFloatType src);

	/**
	 *	Allocate a FloatType history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelFloatTypeH newHRec();

	/**
	 *	Allocate a protected FloatType history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtFloatTypeH asProtected(IBusModelFloatTypeH src);

	/**
	 *	Allocate a public FloatType history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubFloatTypeH asPublic(IBusModelFloatTypeH src);

}
