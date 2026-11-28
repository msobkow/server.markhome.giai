
// Description: Java 25 DbIO interface for GelSpread.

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

package server.markhome.giai.v1_1.gikb.gikb;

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

import server.markhome.giai.v1_1.gikb.gikbprotobj.*;

/*
 *	GiKbGelSpreadTable database interface for GelSpread has CodeVis Public, meaning that any user interface or referencing schema can access it.
 */
public interface IGiKbGelSpreadTable
{
	public static final String TABLE_NAME = "GelSpread";

	/**
	 *	Create the instance in the database, and update the specified record
	 *	with the assigned primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be created.
	 */
	IGiKbGelSpread createGelSpread( IGiKbAuthorization Authorization,
		IGiKbGelSpread rec );


	/**
	 *	Update the instance in the database, and update the specified record
	 *	with any calculated changes imposed by the associated stored procedure.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be updated
	 */
	IGiKbGelSpread updateGelSpread( IGiKbAuthorization Authorization,
		IGiKbGelSpread rec );


	/**
	 *	Delete the instance from the database.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be deleted.
	 */
	void deleteGelSpread( IGiKbAuthorization Authorization,
		IGiKbGelSpread rec );
	/**
	 *	Delete the GelSpread instances identified by the key BetweenIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpandBetween	The GelSpread key attribute of the instance generating the id.
	 */
	void deleteGelSpreadByBetweenIdx( IGiKbAuthorization Authorization,
		String argExpandBetween );

	/**
	 *	Delete the GelSpread instances identified by the key BetweenIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	void deleteGelSpreadByBetweenIdx( IGiKbAuthorization Authorization,
		IGiKbGelSpreadByBetweenIdxKey argKey );
	/**
	 *	Delete the GelSpread instances identified by the key BeforeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpandBefore	The GelSpread key attribute of the instance generating the id.
	 */
	void deleteGelSpreadByBeforeIdx( IGiKbAuthorization Authorization,
		String argExpandBefore );

	/**
	 *	Delete the GelSpread instances identified by the key BeforeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	void deleteGelSpreadByBeforeIdx( IGiKbAuthorization Authorization,
		IGiKbGelSpreadByBeforeIdxKey argKey );
	/**
	 *	Delete the GelSpread instances identified by the key FirstIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpandFirst	The GelSpread key attribute of the instance generating the id.
	 */
	void deleteGelSpreadByFirstIdx( IGiKbAuthorization Authorization,
		String argExpandFirst );

	/**
	 *	Delete the GelSpread instances identified by the key FirstIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	void deleteGelSpreadByFirstIdx( IGiKbAuthorization Authorization,
		IGiKbGelSpreadByFirstIdxKey argKey );
	/**
	 *	Delete the GelSpread instances identified by the key EachIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpandEach	The GelSpread key attribute of the instance generating the id.
	 */
	void deleteGelSpreadByEachIdx( IGiKbAuthorization Authorization,
		String argExpandEach );

	/**
	 *	Delete the GelSpread instances identified by the key EachIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	void deleteGelSpreadByEachIdx( IGiKbAuthorization Authorization,
		IGiKbGelSpreadByEachIdxKey argKey );
	/**
	 *	Delete the GelSpread instances identified by the key LastIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpandLast	The GelSpread key attribute of the instance generating the id.
	 */
	void deleteGelSpreadByLastIdx( IGiKbAuthorization Authorization,
		String argExpandLast );

	/**
	 *	Delete the GelSpread instances identified by the key LastIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	void deleteGelSpreadByLastIdx( IGiKbAuthorization Authorization,
		IGiKbGelSpreadByLastIdxKey argKey );
	/**
	 *	Delete the GelSpread instances identified by the key LoneIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpandLone	The GelSpread key attribute of the instance generating the id.
	 */
	void deleteGelSpreadByLoneIdx( IGiKbAuthorization Authorization,
		String argExpandLone );

	/**
	 *	Delete the GelSpread instances identified by the key LoneIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	void deleteGelSpreadByLoneIdx( IGiKbAuthorization Authorization,
		IGiKbGelSpreadByLoneIdxKey argKey );
	/**
	 *	Delete the GelSpread instances identified by the key EmptyIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpandEmpty	The GelSpread key attribute of the instance generating the id.
	 */
	void deleteGelSpreadByEmptyIdx( IGiKbAuthorization Authorization,
		String argExpandEmpty );

	/**
	 *	Delete the GelSpread instances identified by the key EmptyIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	void deleteGelSpreadByEmptyIdx( IGiKbAuthorization Authorization,
		IGiKbGelSpreadByEmptyIdxKey argKey );
	/**
	 *	Delete the GelSpread instance identified by the primary key attributes.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelSpread key attribute of the instance generating the id.
	 */
	void deleteGelSpreadByPIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		long argGelCacheId,
		long argGelInstId );
	/**
	 *	Delete the GelSpread instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The primary key identifying the instance to be deleted.
	 */
	void deleteGelSpreadByPIdx( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey argKey );
	/**
	 *	Delete the GelSpread instances identified by the key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelSpread key attribute of the instance generating the id.
	 */
	void deleteGelSpreadByTenantIdx( IGiKbAuthorization Authorization,
		long argTenantId );

	/**
	 *	Delete the GelSpread instances identified by the key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	void deleteGelSpreadByTenantIdx( IGiKbAuthorization Authorization,
		IGiKbGelInstructionByTenantIdxKey argKey );
	/**
	 *	Delete the GelSpread instances identified by the key GelCacheIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelSpread key attribute of the instance generating the id.
	 */
	void deleteGelSpreadByGelCacheIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		long argGelCacheId );

	/**
	 *	Delete the GelSpread instances identified by the key GelCacheIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	void deleteGelSpreadByGelCacheIdx( IGiKbAuthorization Authorization,
		IGiKbGelInstructionByGelCacheIdxKey argKey );
	/**
	 *	Delete the GelSpread instances identified by the key ChainIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ChainInstTenantId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelSpread key attribute of the instance generating the id.
	 */
	void deleteGelSpreadByChainIdx( IGiKbAuthorization Authorization,
		Long argChainInstTenantId,
		Long argChainInstGelCacheId,
		Long argChainInstGelInstId );

	/**
	 *	Delete the GelSpread instances identified by the key ChainIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	void deleteGelSpreadByChainIdx( IGiKbAuthorization Authorization,
		IGiKbGelInstructionByChainIdxKey argKey );


	/**
	 *	Read the derived GelSpread record instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelSpread instance to be read.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	IGiKbGelSpread readDerived( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey PKey );

	/**
	 *	Read the derived GelSpread record instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	IGiKbGelSpread readDerived( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Lock the derived GelSpread record instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelSpread instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	IGiKbGelSpread lockDerived( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey PKey );

	/**
	 *	Read all GelSpread instances.
	 *
	 *	@param	Authorization	The session authorization information.	
	 *
	 *	@return An array of derived record instances, potentially with 0 elements in the set.
	 */
	IGiKbGelSpread[] readAllDerived( IGiKbAuthorization Authorization );

	/**
	 *	Read the derived GelSpread record instance identified by the unique key PIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 */
	IGiKbGelSpread readDerivedByPIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Read an array of the derived GelSpread record instances identified by the duplicate key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	IGiKbGelSpread[] readDerivedByTenantIdx( IGiKbAuthorization Authorization,
		long TenantId );

	/**
	 *	Read an array of the derived GelSpread record instances identified by the duplicate key GelCacheIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	IGiKbGelSpread[] readDerivedByGelCacheIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId );

	/**
	 *	Read an array of the derived GelSpread record instances identified by the duplicate key ChainIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ChainInstTenantId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	IGiKbGelSpread[] readDerivedByChainIdx( IGiKbAuthorization Authorization,
		Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	/**
	 *	Read an array of the derived GelSpread record instances identified by the duplicate key BetweenIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpandBetween	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	IGiKbGelSpread[] readDerivedByBetweenIdx( IGiKbAuthorization Authorization,
		String ExpandBetween );

	/**
	 *	Read an array of the derived GelSpread record instances identified by the duplicate key BeforeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpandBefore	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	IGiKbGelSpread[] readDerivedByBeforeIdx( IGiKbAuthorization Authorization,
		String ExpandBefore );

	/**
	 *	Read an array of the derived GelSpread record instances identified by the duplicate key FirstIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpandFirst	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	IGiKbGelSpread[] readDerivedByFirstIdx( IGiKbAuthorization Authorization,
		String ExpandFirst );

	/**
	 *	Read an array of the derived GelSpread record instances identified by the duplicate key EachIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpandEach	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	IGiKbGelSpread[] readDerivedByEachIdx( IGiKbAuthorization Authorization,
		String ExpandEach );

	/**
	 *	Read an array of the derived GelSpread record instances identified by the duplicate key LastIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpandLast	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	IGiKbGelSpread[] readDerivedByLastIdx( IGiKbAuthorization Authorization,
		String ExpandLast );

	/**
	 *	Read an array of the derived GelSpread record instances identified by the duplicate key LoneIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpandLone	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	IGiKbGelSpread[] readDerivedByLoneIdx( IGiKbAuthorization Authorization,
		String ExpandLone );

	/**
	 *	Read an array of the derived GelSpread record instances identified by the duplicate key EmptyIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpandEmpty	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	IGiKbGelSpread[] readDerivedByEmptyIdx( IGiKbAuthorization Authorization,
		String ExpandEmpty );

	/**
	 *	Read the specific GelSpread record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelSpread instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	IGiKbGelSpread readRec( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey PKey );

	/**
	 *	Read the specific GelSpread record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelSpread instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	IGiKbGelSpread readRec( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Lock the specific GelSpread record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelSpread instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	IGiKbGelSpread lockRec( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey PKey );

	/**
	 *	Read all the specific GelSpread record instances.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@return All the specific GelSpread instances in the database accessible for the Authorization.
	 */
	IGiKbGelSpread[] readAllRec( IGiKbAuthorization Authorization );

	/**
	 *	Read the specific GelSpread record instance identified by the unique key PIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	IGiKbGelSpread readRecByPIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Read an array of the specific GelSpread record instances identified by the duplicate key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	IGiKbGelSpread[] readRecByTenantIdx( IGiKbAuthorization Authorization,
		long TenantId );

	/**
	 *	Read an array of the specific GelSpread record instances identified by the duplicate key GelCacheIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	IGiKbGelSpread[] readRecByGelCacheIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId );

	/**
	 *	Read an array of the specific GelSpread record instances identified by the duplicate key ChainIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ChainInstTenantId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	IGiKbGelSpread[] readRecByChainIdx( IGiKbAuthorization Authorization,
		Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	/**
	 *	Read an array of the specific GelSpread record instances identified by the duplicate key BetweenIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpandBetween	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	IGiKbGelSpread[] readRecByBetweenIdx( IGiKbAuthorization Authorization,
		String ExpandBetween );

	/**
	 *	Read an array of the specific GelSpread record instances identified by the duplicate key BeforeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpandBefore	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	IGiKbGelSpread[] readRecByBeforeIdx( IGiKbAuthorization Authorization,
		String ExpandBefore );

	/**
	 *	Read an array of the specific GelSpread record instances identified by the duplicate key FirstIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpandFirst	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	IGiKbGelSpread[] readRecByFirstIdx( IGiKbAuthorization Authorization,
		String ExpandFirst );

	/**
	 *	Read an array of the specific GelSpread record instances identified by the duplicate key EachIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpandEach	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	IGiKbGelSpread[] readRecByEachIdx( IGiKbAuthorization Authorization,
		String ExpandEach );

	/**
	 *	Read an array of the specific GelSpread record instances identified by the duplicate key LastIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpandLast	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	IGiKbGelSpread[] readRecByLastIdx( IGiKbAuthorization Authorization,
		String ExpandLast );

	/**
	 *	Read an array of the specific GelSpread record instances identified by the duplicate key LoneIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpandLone	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	IGiKbGelSpread[] readRecByLoneIdx( IGiKbAuthorization Authorization,
		String ExpandLone );

	/**
	 *	Read an array of the specific GelSpread record instances identified by the duplicate key EmptyIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpandEmpty	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	IGiKbGelSpread[] readRecByEmptyIdx( IGiKbAuthorization Authorization,
		String ExpandEmpty );
}
