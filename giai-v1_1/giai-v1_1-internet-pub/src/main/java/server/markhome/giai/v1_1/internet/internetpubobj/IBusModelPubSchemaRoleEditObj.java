// Description: Java 25 Public Instance Edit Object interface for BusModel SchemaRole.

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

package server.markhome.giai.v1_1.internet.internetpubobj;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import org.apache.commons.text.StringEscapeUtils;

import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.internet.internetpub.*;
import server.markhome.giai.v1_1.busmodel.busmodelpub.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;

public interface IBusModelPubSchemaRoleEditObj
	extends IBusModelPubSchemaRoleObj, IBusModelPubRoleDefEditObj
{
	/*
	 *	Get the original for this edition cast as the specified type.
	 *
	 *	@return The original, non-modifiable instance cast to a IBusModelPubSchemaRoleObj.
	 */
	IBusModelPubSchemaRoleObj getOrigAsSchemaRole();

	/**
	 *	Get the IBusModelPubSchemaDefObj instance referenced by the SchemaDef key.
	 *
	 *	@return	The IBusModelPubSchemaDefObj instance referenced by the SchemaDef key.
	 */
	IBusModelPubSchemaDefObj getRequiredContainerSchemaDef();

	/**
	 *	Get the required IBusModelPubSchemaDefObj instance referenced by the SchemaDef key.
	 *
	 *	@return	The required IBusModelPubSchemaDefObj instance referenced by the SchemaDef key.
	 */
	IBusModelPubSchemaDefObj getRequiredContainerSchemaDef( boolean forceRead );

	/**
	 *	Set the IBusModelPubSchemaDefObj instance referenced by the SchemaDef key.
	 *
	 *	@param	value	the IBusModelPubSchemaDefObj instance to be referenced by the SchemaDef key.
	 */
	void setRequiredContainerSchemaDef( IBusModelPubSchemaDefObj value );

	/**
	 *	Get the required CFDbKeyHash256 attribute SchemaDefId.
	 *
	 *	@return	The required CFDbKeyHash256 attribute SchemaDefId.
	 */
	CFDbKeyHash256 getRequiredSchemaDefId();

	/**
	 *	Get the required IBusModelPubSchema.RoleScopeEnum attribute RoleScope.
	 *
	 *	@return	The required IBusModelPubSchema.RoleScopeEnum attribute RoleScope.
	 */
	IBusModelPubSchema.RoleScopeEnum getRequiredRoleScope();

	/**
	 *	Set the required IBusModelPubSchema.RoleScopeEnum attribute RoleScope.
	 *
	 *	@param value The required IBusModelPubSchema.RoleScopeEnum attribute RoleScope value to be applied.
	 */
	void setRequiredRoleScope(IBusModelPubSchema.RoleScopeEnum value);

}
