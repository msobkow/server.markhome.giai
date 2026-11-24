
// Description: Java 25 public DbIO interface for GelBuiltin.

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

package server.markhome.giai.v1_1.gikb.gikbpub;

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
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;

/*
 *	GiKbPubGelBuiltinTable public database interface for GelBuiltin has CodeVis Public, meaning that any user interface or referencing schema can access it.
 */
public interface IGiKbPubGelBuiltinTable
{
	public static final String TABLE_NAME = "GelBuiltin";

	/**
	 *	Create the instance in the database, and update the specified record
	 *	with the assigned primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be created.
	 */
	public IGiKbPubGelBuiltin pubcreateGelBuiltin( IGiKbPubAuthorization Authorization,
		IGiKbPubGelBuiltin rec );


	/**
	 *	Update the instance in the database, and update the specified record
	 *	with any calculated changes imposed by the associated stored procedure.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be updated
	 */
	public IGiKbPubGelBuiltin pubupdateGelBuiltin( IGiKbPubAuthorization Authorization,
		IGiKbPubGelBuiltin rec );


	/**
	 *	Delete the instance from the database.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be deleted.
	 */
	public void pubdeleteGelBuiltin( IGiKbPubAuthorization Authorization,
		IGiKbPubGelBuiltin rec );
	/**
	 *	Delete the GelBuiltin instance identified by the primary key attributes.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelBuiltin key attribute of the instance generating the id.
	 */
	public void pubdeleteGelBuiltinByPIdx( IGiKbPubAuthorization Authorization,
		long argTenantId,
		long argGelCacheId,
		long argGelInstId );
	/**
	 *	Delete the GelBuiltin instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The primary key identifying the instance to be deleted.
	 */
	public void pubdeleteGelBuiltinByPIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGelInstructionPKey argKey );
	/**
	 *	Delete the GelBuiltin instances identified by the key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelBuiltin key attribute of the instance generating the id.
	 */
	public void pubdeleteGelBuiltinByTenantIdx( IGiKbPubAuthorization Authorization,
		long argTenantId );

	/**
	 *	Delete the GelBuiltin instances identified by the key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void pubdeleteGelBuiltinByTenantIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGelInstructionByTenantIdxKey argKey );
	/**
	 *	Delete the GelBuiltin instances identified by the key GelCacheIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelBuiltin key attribute of the instance generating the id.
	 */
	public void pubdeleteGelBuiltinByGelCacheIdx( IGiKbPubAuthorization Authorization,
		long argTenantId,
		long argGelCacheId );

	/**
	 *	Delete the GelBuiltin instances identified by the key GelCacheIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void pubdeleteGelBuiltinByGelCacheIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGelInstructionByGelCacheIdxKey argKey );
	/**
	 *	Delete the GelBuiltin instances identified by the key ChainIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ChainInstTenantId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelBuiltin key attribute of the instance generating the id.
	 */
	public void pubdeleteGelBuiltinByChainIdx( IGiKbPubAuthorization Authorization,
		Long argChainInstTenantId,
		Long argChainInstGelCacheId,
		Long argChainInstGelInstId );

	/**
	 *	Delete the GelBuiltin instances identified by the key ChainIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void pubdeleteGelBuiltinByChainIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGelInstructionByChainIdxKey argKey );


	/**
	 *	Read the derived GelBuiltin record instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelBuiltin instance to be read.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbPubGelBuiltin pubreadDerived( IGiKbPubAuthorization Authorization,
		IGiKbPubGelBuiltinPKey PKey );

	/**
	 *	Read the derived GelBuiltin record instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbPubGelBuiltin pubreadDerived( IGiKbPubAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Lock the derived GelBuiltin record instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelBuiltin instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbPubGelBuiltin publockDerived( IGiKbPubAuthorization Authorization,
		IGiKbPubGelBuiltinPKey PKey );

	/**
	 *	Read all GelBuiltin instances.
	 *
	 *	@param	Authorization	The session authorization information.	
	 *
	 *	@return An array of derived record instances, potentially with 0 elements in the set.
	 */
	public IGiKbPubGelBuiltin[] pubreadPubAllDerived( IGiKbPubAuthorization Authorization );

	/**
	 *	Read the derived GelBuiltin record instance identified by the unique key PIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbPubGelBuiltin pubreadDerivedByPIdx( IGiKbPubAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Read an array of the derived GelBuiltin record instances identified by the duplicate key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbPubGelBuiltin[] pubreadDerivedByTenantIdx( IGiKbPubAuthorization Authorization,
		long TenantId );

	/**
	 *	Read an array of the derived GelBuiltin record instances identified by the duplicate key GelCacheIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbPubGelBuiltin[] pubreadDerivedByGelCacheIdx( IGiKbPubAuthorization Authorization,
		long TenantId,
		long GelCacheId );

	/**
	 *	Read an array of the derived GelBuiltin record instances identified by the duplicate key ChainIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ChainInstTenantId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbPubGelBuiltin[] pubreadDerivedByChainIdx( IGiKbPubAuthorization Authorization,
		Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	/**
	 *	Read the specific GelBuiltin record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelBuiltin instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubGelBuiltin pubreadRec( IGiKbPubAuthorization Authorization,
		IGiKbPubGelBuiltinPKey PKey );

	/**
	 *	Read the specific GelBuiltin record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelBuiltin instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubGelBuiltin pubreadRec( IGiKbPubAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Lock the specific GelBuiltin record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelBuiltin instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubGelBuiltin publockRec( IGiKbPubAuthorization Authorization,
		IGiKbPubGelBuiltinPKey PKey );

	/**
	 *	Read all the specific GelBuiltin record instances.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@return All the specific GelBuiltin instances in the database accessible for the Authorization.
	 */
	public IGiKbPubGelBuiltin[] pubreadAllRec( IGiKbPubAuthorization Authorization );

	/**
	 *	Read the specific GelBuiltin record instance identified by the unique key PIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubGelBuiltin pubreadRecByPIdx( IGiKbPubAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Read an array of the specific GelBuiltin record instances identified by the duplicate key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubGelBuiltin[] pubreadRecByTenantIdx( IGiKbPubAuthorization Authorization,
		long TenantId );

	/**
	 *	Read an array of the specific GelBuiltin record instances identified by the duplicate key GelCacheIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubGelBuiltin[] pubreadRecByGelCacheIdx( IGiKbPubAuthorization Authorization,
		long TenantId,
		long GelCacheId );

	/**
	 *	Read an array of the specific GelBuiltin record instances identified by the duplicate key ChainIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ChainInstTenantId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubGelBuiltin[] pubreadRecByChainIdx( IGiKbPubAuthorization Authorization,
		Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );
}
