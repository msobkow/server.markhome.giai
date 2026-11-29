
// Description: Java Protected Factory interface for RoleDef.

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
 *	IBusModelProtRoleDefFactory protected interface for RoleDef
 */
public interface IBusModelProtRoleDefFactory extends IBusModelPubRoleDefFactory
{

	/**
	 *	Allocate a protected primary history key for RoleDef instances.
	 *
	 *	@return	The new instance.
	 */
	IBusModelProtRoleDefHPKey newProtHPKey();

	/**
	 *	Allocate a public primary history key for RoleDef instances from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	IBusModelPubRoleDefHPKey asPublic(IBusModelProtRoleDefHPKey src);

	/**
	 *	Allocate a protected UNameIdx key over protected RoleDef instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtRoleDefByUNameIdxKey newProtByUNameIdxKey();

	/**
	 *	Allocate a public UNameIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubRoleDefByUNameIdxKey asPublic(IBusModelProtRoleDefByUNameIdxKey src);

	/**
	 *	Allocate a protected ScopeIdx key over protected RoleDef instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtRoleDefByScopeIdxKey newProtByScopeIdxKey();

	/**
	 *	Allocate a public ScopeIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubRoleDefByScopeIdxKey asPublic(IBusModelProtRoleDefByScopeIdxKey src);

	/**
	 *	Allocate a protected DefSchemaIdx key over protected RoleDef instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtRoleDefByDefSchemaIdxKey newProtByDefSchemaIdxKey();

	/**
	 *	Allocate a public DefSchemaIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubRoleDefByDefSchemaIdxKey asPublic(IBusModelProtRoleDefByDefSchemaIdxKey src);

	/**
	 *	Allocate a protected UDefIdx key over protected RoleDef instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtRoleDefByUDefIdxKey newProtByUDefIdxKey();

	/**
	 *	Allocate a public UDefIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubRoleDefByUDefIdxKey asPublic(IBusModelProtRoleDefByUDefIdxKey src);

	/**
	 *	Allocate a protected RoleDef interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtRoleDef newProtRec();

	/**
	 *	Allocate a public RoleDef interface from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubRoleDef asPublic(IBusModelProtRoleDef src);

	/**
	 *	Allocate a protected RoleDef history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtRoleDefH newProtHRec();

	/**
	 *	Allocate a public RoleDef history interface implementation from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubRoleDefH asPublic(IBusModelProtRoleDefH src);

}
