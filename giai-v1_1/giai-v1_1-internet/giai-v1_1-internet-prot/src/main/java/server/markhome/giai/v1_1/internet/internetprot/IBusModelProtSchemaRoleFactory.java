
// Description: Java Protected Factory interface for SchemaRole.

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
 *	IBusModelProtSchemaRoleFactory protected interface for SchemaRole
 */
public interface IBusModelProtSchemaRoleFactory extends IBusModelPubSchemaRoleFactory
{

	/**
	 *	Allocate a protected SchemaIdx key over protected SchemaRole instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtSchemaRoleBySchemaIdxKey newProtBySchemaIdxKey();

	/**
	 *	Allocate a public SchemaIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubSchemaRoleBySchemaIdxKey asPublic(IBusModelProtSchemaRoleBySchemaIdxKey src);

	/**
	 *	Allocate a protected RoleScopeIdx key over protected SchemaRole instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtSchemaRoleByRoleScopeIdxKey newProtByRoleScopeIdxKey();

	/**
	 *	Allocate a public RoleScopeIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubSchemaRoleByRoleScopeIdxKey asPublic(IBusModelProtSchemaRoleByRoleScopeIdxKey src);

	/**
	 *	Allocate a protected SchRoleScpIdx key over protected SchemaRole instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtSchemaRoleBySchRoleScpIdxKey newProtBySchRoleScpIdxKey();

	/**
	 *	Allocate a public SchRoleScpIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubSchemaRoleBySchRoleScpIdxKey asPublic(IBusModelProtSchemaRoleBySchRoleScpIdxKey src);

	/**
	 *	Allocate a protected SchemaRole interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtSchemaRole newProtRec();

	/**
	 *	Allocate a public SchemaRole interface from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubSchemaRole asPublic(IBusModelProtSchemaRole src);

	/**
	 *	Allocate a protected SchemaRole history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtSchemaRoleH newProtHRec();

	/**
	 *	Allocate a public SchemaRole history interface implementation from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubSchemaRoleH asPublic(IBusModelProtSchemaRoleH src);

}
