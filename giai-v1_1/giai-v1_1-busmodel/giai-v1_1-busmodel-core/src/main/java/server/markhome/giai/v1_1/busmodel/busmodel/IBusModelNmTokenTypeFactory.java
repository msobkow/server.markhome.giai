
// Description: Java JPA Factory interface for NmTokenType.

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
 *	IBusModelNmTokenTypeFactory interface for NmTokenType
 */
public interface IBusModelNmTokenTypeFactory extends IBusModelProtNmTokenTypeFactory
{

	/**
	 *	Allocate a SchemaIdx key over NmTokenType instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelNmTokenTypeBySchemaIdxKey newBySchemaIdxKey();

	/**
	 *	Allocate a protected SchemaIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtNmTokenTypeBySchemaIdxKey asProtected(IBusModelNmTokenTypeBySchemaIdxKey src);

	/**
	 *	Allocate a public SchemaIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubNmTokenTypeBySchemaIdxKey asPublic(IBusModelNmTokenTypeBySchemaIdxKey src);

	/**
	 *	Allocate a NmTokenType interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelNmTokenType newRec();

	/**
	 *	Allocate a protected NmTokenType interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtNmTokenType asProtected(IBusModelNmTokenType src);

	/**
	 *	Allocate a public NmTokenType interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubNmTokenType asPublic(IBusModelNmTokenType src);

	/**
	 *	Allocate a NmTokenType history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelNmTokenTypeH newHRec();

	/**
	 *	Allocate a protected NmTokenType history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtNmTokenTypeH asProtected(IBusModelNmTokenTypeH src);

	/**
	 *	Allocate a public NmTokenType history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubNmTokenTypeH asPublic(IBusModelNmTokenTypeH src);

}
