
// Description: Java JPA Factory interface for SchemaTweak.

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
 *	IBusModelSchemaTweakFactory interface for SchemaTweak
 */
public interface IBusModelSchemaTweakFactory extends IBusModelProtSchemaTweakFactory
{

	/**
	 *	Allocate a SchemaIdx key over SchemaTweak instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelSchemaTweakBySchemaIdxKey newBySchemaIdxKey();

	/**
	 *	Allocate a protected SchemaIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtSchemaTweakBySchemaIdxKey asProtected(IBusModelSchemaTweakBySchemaIdxKey src);

	/**
	 *	Allocate a public SchemaIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubSchemaTweakBySchemaIdxKey asPublic(IBusModelSchemaTweakBySchemaIdxKey src);

	/**
	 *	Allocate a SchemaTweak interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelSchemaTweak newRec();

	/**
	 *	Allocate a protected SchemaTweak interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtSchemaTweak asProtected(IBusModelSchemaTweak src);

	/**
	 *	Allocate a public SchemaTweak interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubSchemaTweak asPublic(IBusModelSchemaTweak src);

	/**
	 *	Allocate a SchemaTweak history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelSchemaTweakH newHRec();

	/**
	 *	Allocate a protected SchemaTweak history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtSchemaTweakH asProtected(IBusModelSchemaTweakH src);

	/**
	 *	Allocate a public SchemaTweak history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubSchemaTweakH asPublic(IBusModelSchemaTweakH src);

}
