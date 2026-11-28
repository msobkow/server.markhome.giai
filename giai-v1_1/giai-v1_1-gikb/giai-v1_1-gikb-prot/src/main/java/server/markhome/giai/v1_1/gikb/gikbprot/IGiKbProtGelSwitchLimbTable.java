
// Description: Java 25 protlic DbIO interface for GelSwitchLimb.

/*
 *	server.markhome.giai.GiKb
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation 1.1 Fractal GiKb
 *	
 *	Copyright 2016-2027 Mark Stephen Sobkow
 *	
 *	This file is part of the Guided Intelligence Architecture Implementation 1.1 Fractal GiKb.
 *	
 *	Guided Intelligence Architecture Implementation Fractal GiKb is available under dual commercial
 *	license from Mark Stephen Sobkow, or under the terms of the GNU General Public License, Version 3
 *	or later with classpath exception.
 *	
 *	Yorkton Code Fractal GiKb is free software: you can redistribute it and/or
 *	modify it under the terms of the GNU General Public License as published by the Free
 *	Software Foundation, either version 3 of the License, or (at your option) any later version.
 *	
 *	Guided Intelligence Architecture Implementation Fractal GiKb is distributed in the hope that it will be useful,
 *	but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A
 *	PARTICULAR PURPOSE express or implied unless required by Canadian Software Standards or
 *	International Law and Treaties.
 *	
 *	You should have received a copy of the GNU General Public License along with
 *	Guided Intelligence Architecture Implementation Fractal GiKb.  If not, see https://www.gnu.org/licenses/.
 *	
 *	If you wish to modify and use this code without publishing your changes,
 *	or integrate it with proprietary code, please contact Mark Stephen Sobkow
 *	for a commercial license at mark.sobkow@gmail.com
 */

package server.markhome.giai.v1_1.gikb.gikbprot;

import java.lang.reflect.*;
import java.net.*;
import java.rmi.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.giai.v1_1.gikb.gikbpub.*;
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;
import server.markhome.giai.v1_1.gikb.gikbprotobj.*;

/*
 *	GiKbProtGelSwitchLimbTable protlic database interface for GelSwitchLimb has CodeVis Public, meaning that any user interface or referencing schema can access it.
 */
public interface IGiKbProtGelSwitchLimbTable
extends IGiKbPubGelSwitchLimbTable
{
	public static final String TABLE_NAME = "GelSwitchLimb";

	/**
	 *	Create the instance in the database, and update the specified record
	 *	with the assigned primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be created.
	 */
	public IGiKbProtGelSwitchLimb protcreateGelSwitchLimb( IGiKbPubAuthorization Authorization,
		IGiKbProtGelSwitchLimb rec );

	/**
	 *	Create the instance in the database, and update the specified record
	 *	with the assigned primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be created.
	 */
	public IGiKbProtGelSwitchLimb protcreateGelSwitchLimb( IGiKbPubAuthorization Authorization,
		IGiKbPubGelSwitchLimb rec );


	/**
	 *	Update the instance in the database, and update the specified record
	 *	with any calculated changes imposed by the associated stored procedure.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be updated
	 */
	public IGiKbProtGelSwitchLimb protupdateGelSwitchLimb( IGiKbPubAuthorization Authorization,
		IGiKbProtGelSwitchLimb rec );

	/**
	 *	Update the instance in the database, and update the specified record
	 *	with any calculated changes imposed by the associated stored procedure.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be updated
	 */
	public IGiKbProtGelSwitchLimb protupdateGelSwitchLimb( IGiKbPubAuthorization Authorization,
		IGiKbPubGelSwitchLimb rec );


	/**
	 *	Delete the instance from the database.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be deleted.
	 */
	public void protdeleteGelSwitchLimb( IGiKbPubAuthorization Authorization,
		IGiKbProtGelSwitchLimb rec );
	/**
	 *	Delete the GelSwitchLimb instance identified by the primary key attributes.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelSwitchLimb key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelSwitchLimb key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelSwitchLimb key attribute of the instance generating the id.
	 *
	 *	@param	LimbName	The GelSwitchLimb key attribute of the instance generating the id.
	 */
	public void protdeleteGelSwitchLimbByPIdx( IGiKbPubAuthorization Authorization,
		long argTenantId,
		long argGelCacheId,
		long argGelInstId,
		String argLimbName );
	/**
	 *	Delete the GelSwitchLimb instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The primary key identifying the instance to be deleted.
	 */
	public void protdeleteGelSwitchLimbByPIdx( IGiKbPubAuthorization Authorization,
		IGiKbProtGelSwitchLimbPKey argKey );
	/**
	 *	Delete the GelSwitchLimb instances identified by the key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelSwitchLimb key attribute of the instance generating the id.
	 */
	public void protdeleteGelSwitchLimbByTenantIdx( IGiKbPubAuthorization Authorization,
		long argTenantId );

	/**
	 *	Delete the GelSwitchLimb instances identified by the key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGelSwitchLimbByTenantIdx( IGiKbPubAuthorization Authorization,
		IGiKbProtGelSwitchLimbByTenantIdxKey argKey );
	/**
	 *	Delete the GelSwitchLimb instances identified by the key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGelSwitchLimbByTenantIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGelSwitchLimbByTenantIdxKey argKey );
	/**
	 *	Delete the GelSwitchLimb instances identified by the key SwitchIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelSwitchLimb key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelSwitchLimb key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelSwitchLimb key attribute of the instance generating the id.
	 */
	public void protdeleteGelSwitchLimbBySwitchIdx( IGiKbPubAuthorization Authorization,
		long argTenantId,
		long argGelCacheId,
		long argGelInstId );

	/**
	 *	Delete the GelSwitchLimb instances identified by the key SwitchIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGelSwitchLimbBySwitchIdx( IGiKbPubAuthorization Authorization,
		IGiKbProtGelSwitchLimbBySwitchIdxKey argKey );
	/**
	 *	Delete the GelSwitchLimb instances identified by the key SwitchIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGelSwitchLimbBySwitchIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGelSwitchLimbBySwitchIdxKey argKey );

	/**
	 *	Delete the instance from the database.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be deleted.
	 */
	public void protdeleteGelSwitchLimb( IGiKbPubAuthorization Authorization,
		IGiKbPubGelSwitchLimb rec );


	/**
	 *	Read the derived GelSwitchLimb record instance by protected primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelSwitchLimb instance to be read.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbProtGelSwitchLimb protreadDerived( IGiKbPubAuthorization Authorization,
		IGiKbProtGelSwitchLimbPKey PKey );
	/**
	 *	Read the derived GelSwitchLimb record instance by protected primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelSwitchLimb instance to be read.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbPubGelSwitchLimb pubreadDerived( IGiKbPubAuthorization Authorization,
		IGiKbProtGelSwitchLimbPKey PKey );

	/**
	 *	Read the derived GelSwitchLimb record instance by public primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelSwitchLimb instance to be read.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbProtGelSwitchLimb protreadDerived( IGiKbPubAuthorization Authorization,
		IGiKbPubGelSwitchLimbPKey PKey );


	/**
	 *	Read the derived GelSwitchLimb record instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbProtGelSwitchLimb protreadDerived( IGiKbPubAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId,
		String LimbName );

	/**
	 *	Lock the derived GelSwitchLimb record instance by protected primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelSwitchLimb instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbProtGelSwitchLimb protlockDerived( IGiKbPubAuthorization Authorization,
		IGiKbProtGelSwitchLimbPKey PKey );
	/**
	 *	Lock the derived GelSwitchLimb record instance by protected primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelSwitchLimb instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbPubGelSwitchLimb publockDerived( IGiKbPubAuthorization Authorization,
		IGiKbProtGelSwitchLimbPKey PKey );

	/**
	 *	Lock the derived GelSwitchLimb record instance by public primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelSwitchLimb instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbProtGelSwitchLimb protlockDerived( IGiKbPubAuthorization Authorization,
		IGiKbPubGelSwitchLimbPKey PKey );


	/**
	 *	Read all GelSwitchLimb instances.
	 *
	 *	@param	Authorization	The session authorization information.	
	 *
	 *	@return An array of derived record instances, potentially with 0 elements in the set.
	 */
	public IGiKbProtGelSwitchLimb[] protreadProtAllDerived( IGiKbPubAuthorization Authorization );

	/**
	 *	Read the derived GelSwitchLimb record instance identified by the unique key PIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelSwitchLimb key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelSwitchLimb key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelSwitchLimb key attribute of the instance generating the id.
	 *
	 *	@param	LimbName	The GelSwitchLimb key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbProtGelSwitchLimb protreadDerivedByPIdx( IGiKbPubAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId,
		String LimbName );

	/**
	 *	Read an array of the derived GelSwitchLimb record instances identified by the duplicate key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelSwitchLimb key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbProtGelSwitchLimb[] protreadDerivedByTenantIdx( IGiKbPubAuthorization Authorization,
		long TenantId );

	/**
	 *	Read an array of the derived GelSwitchLimb record instances identified by the duplicate key SwitchIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelSwitchLimb key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelSwitchLimb key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelSwitchLimb key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbProtGelSwitchLimb[] protreadDerivedBySwitchIdx( IGiKbPubAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Read the specific GelSwitchLimb record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelSwitchLimb instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGelSwitchLimb protreadRec( IGiKbPubAuthorization Authorization,
		IGiKbProtGelSwitchLimbPKey PKey );

	/**
	 *	Read the specific GelSwitchLimb record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelSwitchLimb instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGelSwitchLimb protreadRec( IGiKbPubAuthorization Authorization,
		IGiKbPubGelSwitchLimbPKey PKey );

	/**
	 *	Read the specific GelSwitchLimb record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelSwitchLimb instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubGelSwitchLimb pubreadRec( IGiKbPubAuthorization Authorization,
		IGiKbProtGelSwitchLimbPKey PKey );

	/**
	 *	Read the specific GelSwitchLimb record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelSwitchLimb instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGelSwitchLimb protreadRec( IGiKbPubAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId,
		String LimbName );

	/**
	 *	Lock the specific GelSwitchLimb record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelSwitchLimb instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGelSwitchLimb protlockRec( IGiKbPubAuthorization Authorization,
		IGiKbProtGelSwitchLimbPKey PKey );

	/**
	 *	Lock the specific GelSwitchLimb record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelSwitchLimb instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubGelSwitchLimb publockRec( IGiKbPubAuthorization Authorization,
		IGiKbProtGelSwitchLimbPKey PKey );

	/**
	 *	Lock the specific GelSwitchLimb record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelSwitchLimb instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGelSwitchLimb protlockRec( IGiKbPubAuthorization Authorization,
		IGiKbPubGelSwitchLimbPKey PKey );

	/**
	 *	Read all the specific GelSwitchLimb record instances.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@return All the specific GelSwitchLimb instances in the database accessible for the Authorization.
	 */
	public IGiKbProtGelSwitchLimb[] protreadAllRec( IGiKbPubAuthorization Authorization );

	/**
	 *	Read the specific GelSwitchLimb record instance identified by the unique key PIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelSwitchLimb key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelSwitchLimb key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelSwitchLimb key attribute of the instance generating the id.
	 *
	 *	@param	LimbName	The GelSwitchLimb key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGelSwitchLimb protreadRecByPIdx( IGiKbPubAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId,
		String LimbName );

	/**
	 *	Read an array of the specific GelSwitchLimb record instances identified by the duplicate key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelSwitchLimb key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGelSwitchLimb[] protreadRecByTenantIdx( IGiKbPubAuthorization Authorization,
		long TenantId );

	/**
	 *	Read an array of the specific GelSwitchLimb record instances identified by the duplicate key SwitchIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelSwitchLimb key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelSwitchLimb key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelSwitchLimb key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGelSwitchLimb[] protreadRecBySwitchIdx( IGiKbPubAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId );
}
