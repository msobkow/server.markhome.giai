
// Description: Java 25 protlic DbIO interface for GelIterator.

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
 *	GiKbProtGelIteratorTable protlic database interface for GelIterator has CodeVis Public, meaning that any user interface or referencing schema can access it.
 */
public interface IGiKbProtGelIteratorTable
extends IGiKbProtGelInstructionTable,
	IGiKbPubGelIteratorTable
{
	public static final String TABLE_NAME = "GelIterator";

	/**
	 *	Create the instance in the database, and update the specified record
	 *	with the assigned primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be created.
	 */
	public IGiKbProtGelIterator protcreateGelIterator( IGiKbPubAuthorization Authorization,
		IGiKbProtGelIterator rec );

	/**
	 *	Create the instance in the database, and update the specified record
	 *	with the assigned primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be created.
	 */
	public IGiKbProtGelIterator protcreateGelIterator( IGiKbPubAuthorization Authorization,
		IGiKbPubGelIterator rec );


	/**
	 *	Update the instance in the database, and update the specified record
	 *	with any calculated changes imposed by the associated stored procedure.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be updated
	 */
	public IGiKbProtGelIterator protupdateGelIterator( IGiKbPubAuthorization Authorization,
		IGiKbProtGelIterator rec );

	/**
	 *	Update the instance in the database, and update the specified record
	 *	with any calculated changes imposed by the associated stored procedure.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be updated
	 */
	public IGiKbProtGelIterator protupdateGelIterator( IGiKbPubAuthorization Authorization,
		IGiKbPubGelIterator rec );


	/**
	 *	Delete the instance from the database.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be deleted.
	 */
	public void protdeleteGelIterator( IGiKbPubAuthorization Authorization,
		IGiKbProtGelIterator rec );
	/**
	 *	Delete the GelIterator instances identified by the key BeforeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpandBefore	The GelIterator key attribute of the instance generating the id.
	 */
	public void protdeleteGelIteratorByBeforeIdx( IGiKbPubAuthorization Authorization,
		String argExpandBefore );

	/**
	 *	Delete the GelIterator instances identified by the key BeforeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGelIteratorByBeforeIdx( IGiKbPubAuthorization Authorization,
		IGiKbProtGelIteratorByBeforeIdxKey argKey );
	/**
	 *	Delete the GelIterator instances identified by the key BeforeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGelIteratorByBeforeIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGelIteratorByBeforeIdxKey argKey );
	/**
	 *	Delete the GelIterator instances identified by the key FirstIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpandFirst	The GelIterator key attribute of the instance generating the id.
	 */
	public void protdeleteGelIteratorByFirstIdx( IGiKbPubAuthorization Authorization,
		String argExpandFirst );

	/**
	 *	Delete the GelIterator instances identified by the key FirstIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGelIteratorByFirstIdx( IGiKbPubAuthorization Authorization,
		IGiKbProtGelIteratorByFirstIdxKey argKey );
	/**
	 *	Delete the GelIterator instances identified by the key FirstIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGelIteratorByFirstIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGelIteratorByFirstIdxKey argKey );
	/**
	 *	Delete the GelIterator instances identified by the key EachIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpandEach	The GelIterator key attribute of the instance generating the id.
	 */
	public void protdeleteGelIteratorByEachIdx( IGiKbPubAuthorization Authorization,
		String argExpandEach );

	/**
	 *	Delete the GelIterator instances identified by the key EachIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGelIteratorByEachIdx( IGiKbPubAuthorization Authorization,
		IGiKbProtGelIteratorByEachIdxKey argKey );
	/**
	 *	Delete the GelIterator instances identified by the key EachIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGelIteratorByEachIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGelIteratorByEachIdxKey argKey );
	/**
	 *	Delete the GelIterator instances identified by the key LastIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpandLast	The GelIterator key attribute of the instance generating the id.
	 */
	public void protdeleteGelIteratorByLastIdx( IGiKbPubAuthorization Authorization,
		String argExpandLast );

	/**
	 *	Delete the GelIterator instances identified by the key LastIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGelIteratorByLastIdx( IGiKbPubAuthorization Authorization,
		IGiKbProtGelIteratorByLastIdxKey argKey );
	/**
	 *	Delete the GelIterator instances identified by the key LastIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGelIteratorByLastIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGelIteratorByLastIdxKey argKey );
	/**
	 *	Delete the GelIterator instances identified by the key LoneIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpandLone	The GelIterator key attribute of the instance generating the id.
	 */
	public void protdeleteGelIteratorByLoneIdx( IGiKbPubAuthorization Authorization,
		String argExpandLone );

	/**
	 *	Delete the GelIterator instances identified by the key LoneIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGelIteratorByLoneIdx( IGiKbPubAuthorization Authorization,
		IGiKbProtGelIteratorByLoneIdxKey argKey );
	/**
	 *	Delete the GelIterator instances identified by the key LoneIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGelIteratorByLoneIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGelIteratorByLoneIdxKey argKey );
	/**
	 *	Delete the GelIterator instances identified by the key EmptyIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpandEmpty	The GelIterator key attribute of the instance generating the id.
	 */
	public void protdeleteGelIteratorByEmptyIdx( IGiKbPubAuthorization Authorization,
		String argExpandEmpty );

	/**
	 *	Delete the GelIterator instances identified by the key EmptyIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGelIteratorByEmptyIdx( IGiKbPubAuthorization Authorization,
		IGiKbProtGelIteratorByEmptyIdxKey argKey );
	/**
	 *	Delete the GelIterator instances identified by the key EmptyIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGelIteratorByEmptyIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGelIteratorByEmptyIdxKey argKey );
	/**
	 *	Delete the GelIterator instance identified by the primary key attributes.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelIterator key attribute of the instance generating the id.
	 */
	public void protdeleteGelIteratorByPIdx( IGiKbPubAuthorization Authorization,
		long argTenantId,
		long argGelCacheId,
		long argGelInstId );
	/**
	 *	Delete the GelIterator instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The primary key identifying the instance to be deleted.
	 */
	public void protdeleteGelIteratorByPIdx( IGiKbPubAuthorization Authorization,
		IGiKbProtGelInstructionPKey argKey );
	/**
	 *	Delete the GelIterator instances identified by the key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelIterator key attribute of the instance generating the id.
	 */
	public void protdeleteGelIteratorByTenantIdx( IGiKbPubAuthorization Authorization,
		long argTenantId );

	/**
	 *	Delete the GelIterator instances identified by the key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGelIteratorByTenantIdx( IGiKbPubAuthorization Authorization,
		IGiKbProtGelInstructionByTenantIdxKey argKey );
	/**
	 *	Delete the GelIterator instances identified by the key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGelIteratorByTenantIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGelInstructionByTenantIdxKey argKey );
	/**
	 *	Delete the GelIterator instances identified by the key GelCacheIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelIterator key attribute of the instance generating the id.
	 */
	public void protdeleteGelIteratorByGelCacheIdx( IGiKbPubAuthorization Authorization,
		long argTenantId,
		long argGelCacheId );

	/**
	 *	Delete the GelIterator instances identified by the key GelCacheIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGelIteratorByGelCacheIdx( IGiKbPubAuthorization Authorization,
		IGiKbProtGelInstructionByGelCacheIdxKey argKey );
	/**
	 *	Delete the GelIterator instances identified by the key GelCacheIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGelIteratorByGelCacheIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGelInstructionByGelCacheIdxKey argKey );
	/**
	 *	Delete the GelIterator instances identified by the key ChainIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ChainInstTenantId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelIterator key attribute of the instance generating the id.
	 */
	public void protdeleteGelIteratorByChainIdx( IGiKbPubAuthorization Authorization,
		Long argChainInstTenantId,
		Long argChainInstGelCacheId,
		Long argChainInstGelInstId );

	/**
	 *	Delete the GelIterator instances identified by the key ChainIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGelIteratorByChainIdx( IGiKbPubAuthorization Authorization,
		IGiKbProtGelInstructionByChainIdxKey argKey );
	/**
	 *	Delete the GelIterator instances identified by the key ChainIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGelIteratorByChainIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGelInstructionByChainIdxKey argKey );

	/**
	 *	Delete the instance from the database.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be deleted.
	 */
	public void protdeleteGelIterator( IGiKbPubAuthorization Authorization,
		IGiKbPubGelIterator rec );


	/**
	 *	Read the derived GelIterator record instance by protected primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelIterator instance to be read.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbProtGelIterator protreadDerived( IGiKbPubAuthorization Authorization,
		IGiKbProtGelIteratorPKey PKey );
	/**
	 *	Read the derived GelIterator record instance by protected primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelIterator instance to be read.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbPubGelIterator pubreadDerived( IGiKbPubAuthorization Authorization,
		IGiKbProtGelIteratorPKey PKey );

	/**
	 *	Read the derived GelIterator record instance by public primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelIterator instance to be read.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbProtGelIterator protreadDerived( IGiKbPubAuthorization Authorization,
		IGiKbPubGelIteratorPKey PKey );


	/**
	 *	Read the derived GelIterator record instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbProtGelIterator protreadDerived( IGiKbPubAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Lock the derived GelIterator record instance by protected primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelIterator instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbProtGelIterator protlockDerived( IGiKbPubAuthorization Authorization,
		IGiKbProtGelIteratorPKey PKey );
	/**
	 *	Lock the derived GelIterator record instance by protected primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelIterator instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbPubGelIterator publockDerived( IGiKbPubAuthorization Authorization,
		IGiKbProtGelIteratorPKey PKey );

	/**
	 *	Lock the derived GelIterator record instance by public primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelIterator instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbProtGelIterator protlockDerived( IGiKbPubAuthorization Authorization,
		IGiKbPubGelIteratorPKey PKey );


	/**
	 *	Read all GelIterator instances.
	 *
	 *	@param	Authorization	The session authorization information.	
	 *
	 *	@return An array of derived record instances, potentially with 0 elements in the set.
	 */
	public IGiKbProtGelIterator[] protreadProtAllDerived( IGiKbPubAuthorization Authorization );

	/**
	 *	Read the derived GelIterator record instance identified by the unique key PIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbProtGelIterator protreadDerivedByPIdx( IGiKbPubAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Read an array of the derived GelIterator record instances identified by the duplicate key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbProtGelIterator[] protreadDerivedByTenantIdx( IGiKbPubAuthorization Authorization,
		long TenantId );

	/**
	 *	Read an array of the derived GelIterator record instances identified by the duplicate key GelCacheIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbProtGelIterator[] protreadDerivedByGelCacheIdx( IGiKbPubAuthorization Authorization,
		long TenantId,
		long GelCacheId );

	/**
	 *	Read an array of the derived GelIterator record instances identified by the duplicate key ChainIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ChainInstTenantId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbProtGelIterator[] protreadDerivedByChainIdx( IGiKbPubAuthorization Authorization,
		Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	/**
	 *	Read an array of the derived GelIterator record instances identified by the duplicate key BeforeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpandBefore	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbProtGelIterator[] protreadDerivedByBeforeIdx( IGiKbPubAuthorization Authorization,
		String ExpandBefore );

	/**
	 *	Read an array of the derived GelIterator record instances identified by the duplicate key FirstIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpandFirst	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbProtGelIterator[] protreadDerivedByFirstIdx( IGiKbPubAuthorization Authorization,
		String ExpandFirst );

	/**
	 *	Read an array of the derived GelIterator record instances identified by the duplicate key EachIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpandEach	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbProtGelIterator[] protreadDerivedByEachIdx( IGiKbPubAuthorization Authorization,
		String ExpandEach );

	/**
	 *	Read an array of the derived GelIterator record instances identified by the duplicate key LastIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpandLast	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbProtGelIterator[] protreadDerivedByLastIdx( IGiKbPubAuthorization Authorization,
		String ExpandLast );

	/**
	 *	Read an array of the derived GelIterator record instances identified by the duplicate key LoneIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpandLone	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbProtGelIterator[] protreadDerivedByLoneIdx( IGiKbPubAuthorization Authorization,
		String ExpandLone );

	/**
	 *	Read an array of the derived GelIterator record instances identified by the duplicate key EmptyIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpandEmpty	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbProtGelIterator[] protreadDerivedByEmptyIdx( IGiKbPubAuthorization Authorization,
		String ExpandEmpty );

	/**
	 *	Read the specific GelIterator record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelIterator instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGelIterator protreadRec( IGiKbPubAuthorization Authorization,
		IGiKbProtGelIteratorPKey PKey );

	/**
	 *	Read the specific GelIterator record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelIterator instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGelIterator protreadRec( IGiKbPubAuthorization Authorization,
		IGiKbPubGelIteratorPKey PKey );

	/**
	 *	Read the specific GelIterator record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelIterator instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubGelIterator pubreadRec( IGiKbPubAuthorization Authorization,
		IGiKbProtGelIteratorPKey PKey );

	/**
	 *	Read the specific GelIterator record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelIterator instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGelIterator protreadRec( IGiKbPubAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Lock the specific GelIterator record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelIterator instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGelIterator protlockRec( IGiKbPubAuthorization Authorization,
		IGiKbProtGelIteratorPKey PKey );

	/**
	 *	Lock the specific GelIterator record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelIterator instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubGelIterator publockRec( IGiKbPubAuthorization Authorization,
		IGiKbProtGelIteratorPKey PKey );

	/**
	 *	Lock the specific GelIterator record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelIterator instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGelIterator protlockRec( IGiKbPubAuthorization Authorization,
		IGiKbPubGelIteratorPKey PKey );

	/**
	 *	Read all the specific GelIterator record instances.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@return All the specific GelIterator instances in the database accessible for the Authorization.
	 */
	public IGiKbProtGelIterator[] protreadAllRec( IGiKbPubAuthorization Authorization );

	/**
	 *	Read the specific GelIterator record instance identified by the unique key PIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGelIterator protreadRecByPIdx( IGiKbPubAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Read an array of the specific GelIterator record instances identified by the duplicate key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGelIterator[] protreadRecByTenantIdx( IGiKbPubAuthorization Authorization,
		long TenantId );

	/**
	 *	Read an array of the specific GelIterator record instances identified by the duplicate key GelCacheIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGelIterator[] protreadRecByGelCacheIdx( IGiKbPubAuthorization Authorization,
		long TenantId,
		long GelCacheId );

	/**
	 *	Read an array of the specific GelIterator record instances identified by the duplicate key ChainIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ChainInstTenantId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGelIterator[] protreadRecByChainIdx( IGiKbPubAuthorization Authorization,
		Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	/**
	 *	Read an array of the specific GelIterator record instances identified by the duplicate key BeforeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpandBefore	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGelIterator[] protreadRecByBeforeIdx( IGiKbPubAuthorization Authorization,
		String ExpandBefore );

	/**
	 *	Read an array of the specific GelIterator record instances identified by the duplicate key FirstIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpandFirst	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGelIterator[] protreadRecByFirstIdx( IGiKbPubAuthorization Authorization,
		String ExpandFirst );

	/**
	 *	Read an array of the specific GelIterator record instances identified by the duplicate key EachIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpandEach	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGelIterator[] protreadRecByEachIdx( IGiKbPubAuthorization Authorization,
		String ExpandEach );

	/**
	 *	Read an array of the specific GelIterator record instances identified by the duplicate key LastIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpandLast	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGelIterator[] protreadRecByLastIdx( IGiKbPubAuthorization Authorization,
		String ExpandLast );

	/**
	 *	Read an array of the specific GelIterator record instances identified by the duplicate key LoneIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpandLone	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGelIterator[] protreadRecByLoneIdx( IGiKbPubAuthorization Authorization,
		String ExpandLone );

	/**
	 *	Read an array of the specific GelIterator record instances identified by the duplicate key EmptyIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpandEmpty	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGelIterator[] protreadRecByEmptyIdx( IGiKbPubAuthorization Authorization,
		String ExpandEmpty );
}
