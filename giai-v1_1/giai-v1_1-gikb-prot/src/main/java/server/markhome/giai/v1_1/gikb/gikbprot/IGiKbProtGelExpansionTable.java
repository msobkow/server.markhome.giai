
// Description: Java 25 protlic DbIO interface for GelExpansion.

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
 *	GiKbProtGelExpansionTable protlic database interface for GelExpansion has CodeVis Public, meaning that any user interface or referencing schema can access it.
 */
public interface IGiKbProtGelExpansionTable
extends IGiKbProtGelInstructionTable,
	IGiKbPubGelExpansionTable
{
	public static final String TABLE_NAME = "GelExpansion";

	/**
	 *	Create the instance in the database, and update the specified record
	 *	with the assigned primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be created.
	 */
	public IGiKbProtGelExpansion protcreateGelExpansion( IGiKbPubAuthorization Authorization,
		IGiKbProtGelExpansion rec );

	/**
	 *	Create the instance in the database, and update the specified record
	 *	with the assigned primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be created.
	 */
	public IGiKbProtGelExpansion protcreateGelExpansion( IGiKbPubAuthorization Authorization,
		IGiKbPubGelExpansion rec );


	/**
	 *	Update the instance in the database, and update the specified record
	 *	with any calculated changes imposed by the associated stored procedure.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be updated
	 */
	public IGiKbProtGelExpansion protupdateGelExpansion( IGiKbPubAuthorization Authorization,
		IGiKbProtGelExpansion rec );

	/**
	 *	Update the instance in the database, and update the specified record
	 *	with any calculated changes imposed by the associated stored procedure.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be updated
	 */
	public IGiKbProtGelExpansion protupdateGelExpansion( IGiKbPubAuthorization Authorization,
		IGiKbPubGelExpansion rec );


	/**
	 *	Delete the instance from the database.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be deleted.
	 */
	public void protdeleteGelExpansion( IGiKbPubAuthorization Authorization,
		IGiKbProtGelExpansion rec );
	/**
	 *	Delete the GelExpansion instance identified by the primary key attributes.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelExpansion key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelExpansion key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelExpansion key attribute of the instance generating the id.
	 */
	public void protdeleteGelExpansionByPIdx( IGiKbPubAuthorization Authorization,
		long argTenantId,
		long argGelCacheId,
		long argGelInstId );
	/**
	 *	Delete the GelExpansion instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The primary key identifying the instance to be deleted.
	 */
	public void protdeleteGelExpansionByPIdx( IGiKbPubAuthorization Authorization,
		IGiKbProtGelInstructionPKey argKey );
	/**
	 *	Delete the GelExpansion instances identified by the key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelExpansion key attribute of the instance generating the id.
	 */
	public void protdeleteGelExpansionByTenantIdx( IGiKbPubAuthorization Authorization,
		long argTenantId );

	/**
	 *	Delete the GelExpansion instances identified by the key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGelExpansionByTenantIdx( IGiKbPubAuthorization Authorization,
		IGiKbProtGelInstructionByTenantIdxKey argKey );
	/**
	 *	Delete the GelExpansion instances identified by the key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGelExpansionByTenantIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGelInstructionByTenantIdxKey argKey );
	/**
	 *	Delete the GelExpansion instances identified by the key GelCacheIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelExpansion key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelExpansion key attribute of the instance generating the id.
	 */
	public void protdeleteGelExpansionByGelCacheIdx( IGiKbPubAuthorization Authorization,
		long argTenantId,
		long argGelCacheId );

	/**
	 *	Delete the GelExpansion instances identified by the key GelCacheIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGelExpansionByGelCacheIdx( IGiKbPubAuthorization Authorization,
		IGiKbProtGelInstructionByGelCacheIdxKey argKey );
	/**
	 *	Delete the GelExpansion instances identified by the key GelCacheIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGelExpansionByGelCacheIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGelInstructionByGelCacheIdxKey argKey );
	/**
	 *	Delete the GelExpansion instances identified by the key ChainIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ChainInstTenantId	The GelExpansion key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelExpansion key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelExpansion key attribute of the instance generating the id.
	 */
	public void protdeleteGelExpansionByChainIdx( IGiKbPubAuthorization Authorization,
		Long argChainInstTenantId,
		Long argChainInstGelCacheId,
		Long argChainInstGelInstId );

	/**
	 *	Delete the GelExpansion instances identified by the key ChainIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGelExpansionByChainIdx( IGiKbPubAuthorization Authorization,
		IGiKbProtGelInstructionByChainIdxKey argKey );
	/**
	 *	Delete the GelExpansion instances identified by the key ChainIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGelExpansionByChainIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGelInstructionByChainIdxKey argKey );

	/**
	 *	Delete the instance from the database.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be deleted.
	 */
	public void protdeleteGelExpansion( IGiKbPubAuthorization Authorization,
		IGiKbPubGelExpansion rec );


	/**
	 *	Read the derived GelExpansion record instance by protected primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelExpansion instance to be read.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbProtGelExpansion protreadDerived( IGiKbPubAuthorization Authorization,
		IGiKbProtGelExpansionPKey PKey );
	/**
	 *	Read the derived GelExpansion record instance by protected primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelExpansion instance to be read.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbPubGelExpansion pubreadDerived( IGiKbPubAuthorization Authorization,
		IGiKbProtGelExpansionPKey PKey );

	/**
	 *	Read the derived GelExpansion record instance by public primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelExpansion instance to be read.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbProtGelExpansion protreadDerived( IGiKbPubAuthorization Authorization,
		IGiKbPubGelExpansionPKey PKey );


	/**
	 *	Read the derived GelExpansion record instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbProtGelExpansion protreadDerived( IGiKbPubAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Lock the derived GelExpansion record instance by protected primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelExpansion instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbProtGelExpansion protlockDerived( IGiKbPubAuthorization Authorization,
		IGiKbProtGelExpansionPKey PKey );
	/**
	 *	Lock the derived GelExpansion record instance by protected primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelExpansion instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbPubGelExpansion publockDerived( IGiKbPubAuthorization Authorization,
		IGiKbProtGelExpansionPKey PKey );

	/**
	 *	Lock the derived GelExpansion record instance by public primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelExpansion instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbProtGelExpansion protlockDerived( IGiKbPubAuthorization Authorization,
		IGiKbPubGelExpansionPKey PKey );


	/**
	 *	Read all GelExpansion instances.
	 *
	 *	@param	Authorization	The session authorization information.	
	 *
	 *	@return An array of derived record instances, potentially with 0 elements in the set.
	 */
	public IGiKbProtGelExpansion[] protreadProtAllDerived( IGiKbPubAuthorization Authorization );

	/**
	 *	Read the derived GelExpansion record instance identified by the unique key PIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelExpansion key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelExpansion key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelExpansion key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbProtGelExpansion protreadDerivedByPIdx( IGiKbPubAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Read an array of the derived GelExpansion record instances identified by the duplicate key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelExpansion key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbProtGelExpansion[] protreadDerivedByTenantIdx( IGiKbPubAuthorization Authorization,
		long TenantId );

	/**
	 *	Read an array of the derived GelExpansion record instances identified by the duplicate key GelCacheIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelExpansion key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelExpansion key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbProtGelExpansion[] protreadDerivedByGelCacheIdx( IGiKbPubAuthorization Authorization,
		long TenantId,
		long GelCacheId );

	/**
	 *	Read an array of the derived GelExpansion record instances identified by the duplicate key ChainIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ChainInstTenantId	The GelExpansion key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelExpansion key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelExpansion key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbProtGelExpansion[] protreadDerivedByChainIdx( IGiKbPubAuthorization Authorization,
		Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	/**
	 *	Read the specific GelExpansion record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelExpansion instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGelExpansion protreadRec( IGiKbPubAuthorization Authorization,
		IGiKbProtGelExpansionPKey PKey );

	/**
	 *	Read the specific GelExpansion record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelExpansion instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGelExpansion protreadRec( IGiKbPubAuthorization Authorization,
		IGiKbPubGelExpansionPKey PKey );

	/**
	 *	Read the specific GelExpansion record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelExpansion instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubGelExpansion pubreadRec( IGiKbPubAuthorization Authorization,
		IGiKbProtGelExpansionPKey PKey );

	/**
	 *	Read the specific GelExpansion record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelExpansion instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGelExpansion protreadRec( IGiKbPubAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Lock the specific GelExpansion record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelExpansion instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGelExpansion protlockRec( IGiKbPubAuthorization Authorization,
		IGiKbProtGelExpansionPKey PKey );

	/**
	 *	Lock the specific GelExpansion record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelExpansion instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubGelExpansion publockRec( IGiKbPubAuthorization Authorization,
		IGiKbProtGelExpansionPKey PKey );

	/**
	 *	Lock the specific GelExpansion record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelExpansion instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGelExpansion protlockRec( IGiKbPubAuthorization Authorization,
		IGiKbPubGelExpansionPKey PKey );

	/**
	 *	Read all the specific GelExpansion record instances.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@return All the specific GelExpansion instances in the database accessible for the Authorization.
	 */
	public IGiKbProtGelExpansion[] protreadAllRec( IGiKbPubAuthorization Authorization );

	/**
	 *	Read the specific GelExpansion record instance identified by the unique key PIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelExpansion key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelExpansion key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelExpansion key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGelExpansion protreadRecByPIdx( IGiKbPubAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Read an array of the specific GelExpansion record instances identified by the duplicate key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelExpansion key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGelExpansion[] protreadRecByTenantIdx( IGiKbPubAuthorization Authorization,
		long TenantId );

	/**
	 *	Read an array of the specific GelExpansion record instances identified by the duplicate key GelCacheIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelExpansion key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelExpansion key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGelExpansion[] protreadRecByGelCacheIdx( IGiKbPubAuthorization Authorization,
		long TenantId,
		long GelCacheId );

	/**
	 *	Read an array of the specific GelExpansion record instances identified by the duplicate key ChainIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ChainInstTenantId	The GelExpansion key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelExpansion key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelExpansion key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGelExpansion[] protreadRecByChainIdx( IGiKbPubAuthorization Authorization,
		Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );
}
