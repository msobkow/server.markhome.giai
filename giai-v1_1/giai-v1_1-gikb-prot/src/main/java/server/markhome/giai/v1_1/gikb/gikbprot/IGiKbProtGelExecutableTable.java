
// Description: Java 25 protlic DbIO interface for GelExecutable.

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
 *	GiKbProtGelExecutableTable protlic database interface for GelExecutable has CodeVis Public, meaning that any user interface or referencing schema can access it.
 */
public interface IGiKbProtGelExecutableTable
extends IGiKbProtGelSequenceTable,
	IGiKbPubGelExecutableTable
{
	public static final String TABLE_NAME = "GelExecutable";

	/**
	 *	Create the instance in the database, and update the specified record
	 *	with the assigned primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be created.
	 */
	public IGiKbProtGelExecutable protcreateGelExecutable( IGiKbPubAuthorization Authorization,
		IGiKbProtGelExecutable rec );

	/**
	 *	Create the instance in the database, and update the specified record
	 *	with the assigned primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be created.
	 */
	public IGiKbProtGelExecutable protcreateGelExecutable( IGiKbPubAuthorization Authorization,
		IGiKbPubGelExecutable rec );


	/**
	 *	Update the instance in the database, and update the specified record
	 *	with any calculated changes imposed by the associated stored procedure.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be updated
	 */
	public IGiKbProtGelExecutable protupdateGelExecutable( IGiKbPubAuthorization Authorization,
		IGiKbProtGelExecutable rec );

	/**
	 *	Update the instance in the database, and update the specified record
	 *	with any calculated changes imposed by the associated stored procedure.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be updated
	 */
	public IGiKbProtGelExecutable protupdateGelExecutable( IGiKbPubAuthorization Authorization,
		IGiKbPubGelExecutable rec );


	/**
	 *	Delete the instance from the database.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be deleted.
	 */
	public void protdeleteGelExecutable( IGiKbPubAuthorization Authorization,
		IGiKbProtGelExecutable rec );
	/**
	 *	Delete the GelExecutable instances identified by the key GenItemIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelExecutable key attribute of the instance generating the id.
	 */
	public void protdeleteGelExecutableByGenItemIdx( IGiKbPubAuthorization Authorization,
		long argTenantId,
		long argGelCacheId );

	/**
	 *	Delete the GelExecutable instances identified by the key GenItemIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGelExecutableByGenItemIdx( IGiKbPubAuthorization Authorization,
		IGiKbProtGelExecutableByGenItemIdxKey argKey );
	/**
	 *	Delete the GelExecutable instances identified by the key GenItemIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGelExecutableByGenItemIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGelExecutableByGenItemIdxKey argKey );
	/**
	 *	Delete the GelExecutable instances identified by the key FirstInstIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	FirstInstTenantId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@param	FirstInstGelCacheId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@param	FirstInstId	The GelExecutable key attribute of the instance generating the id.
	 */
	public void protdeleteGelExecutableByFirstInstIdx( IGiKbPubAuthorization Authorization,
		Long argFirstInstTenantId,
		Long argFirstInstGelCacheId,
		Long argFirstInstId );

	/**
	 *	Delete the GelExecutable instances identified by the key FirstInstIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGelExecutableByFirstInstIdx( IGiKbPubAuthorization Authorization,
		IGiKbProtGelSequenceByFirstInstIdxKey argKey );
	/**
	 *	Delete the GelExecutable instances identified by the key FirstInstIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGelExecutableByFirstInstIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGelSequenceByFirstInstIdxKey argKey );
	/**
	 *	Delete the GelExecutable instances identified by the key LastInstIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	LastInstTenantId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@param	LastInstGelCacheId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@param	LastInstId	The GelExecutable key attribute of the instance generating the id.
	 */
	public void protdeleteGelExecutableByLastInstIdx( IGiKbPubAuthorization Authorization,
		Long argLastInstTenantId,
		Long argLastInstGelCacheId,
		Long argLastInstId );

	/**
	 *	Delete the GelExecutable instances identified by the key LastInstIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGelExecutableByLastInstIdx( IGiKbPubAuthorization Authorization,
		IGiKbProtGelSequenceByLastInstIdxKey argKey );
	/**
	 *	Delete the GelExecutable instances identified by the key LastInstIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGelExecutableByLastInstIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGelSequenceByLastInstIdxKey argKey );
	/**
	 *	Delete the GelExecutable instance identified by the primary key attributes.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelExecutable key attribute of the instance generating the id.
	 */
	public void protdeleteGelExecutableByPIdx( IGiKbPubAuthorization Authorization,
		long argTenantId,
		long argGelCacheId,
		long argGelInstId );
	/**
	 *	Delete the GelExecutable instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The primary key identifying the instance to be deleted.
	 */
	public void protdeleteGelExecutableByPIdx( IGiKbPubAuthorization Authorization,
		IGiKbProtGelInstructionPKey argKey );
	/**
	 *	Delete the GelExecutable instances identified by the key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelExecutable key attribute of the instance generating the id.
	 */
	public void protdeleteGelExecutableByTenantIdx( IGiKbPubAuthorization Authorization,
		long argTenantId );

	/**
	 *	Delete the GelExecutable instances identified by the key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGelExecutableByTenantIdx( IGiKbPubAuthorization Authorization,
		IGiKbProtGelInstructionByTenantIdxKey argKey );
	/**
	 *	Delete the GelExecutable instances identified by the key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGelExecutableByTenantIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGelInstructionByTenantIdxKey argKey );
	/**
	 *	Delete the GelExecutable instances identified by the key GelCacheIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelExecutable key attribute of the instance generating the id.
	 */
	public void protdeleteGelExecutableByGelCacheIdx( IGiKbPubAuthorization Authorization,
		long argTenantId,
		long argGelCacheId );

	/**
	 *	Delete the GelExecutable instances identified by the key GelCacheIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGelExecutableByGelCacheIdx( IGiKbPubAuthorization Authorization,
		IGiKbProtGelInstructionByGelCacheIdxKey argKey );
	/**
	 *	Delete the GelExecutable instances identified by the key GelCacheIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGelExecutableByGelCacheIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGelInstructionByGelCacheIdxKey argKey );
	/**
	 *	Delete the GelExecutable instances identified by the key ChainIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ChainInstTenantId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelExecutable key attribute of the instance generating the id.
	 */
	public void protdeleteGelExecutableByChainIdx( IGiKbPubAuthorization Authorization,
		Long argChainInstTenantId,
		Long argChainInstGelCacheId,
		Long argChainInstGelInstId );

	/**
	 *	Delete the GelExecutable instances identified by the key ChainIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGelExecutableByChainIdx( IGiKbPubAuthorization Authorization,
		IGiKbProtGelInstructionByChainIdxKey argKey );
	/**
	 *	Delete the GelExecutable instances identified by the key ChainIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGelExecutableByChainIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGelInstructionByChainIdxKey argKey );

	/**
	 *	Delete the instance from the database.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be deleted.
	 */
	public void protdeleteGelExecutable( IGiKbPubAuthorization Authorization,
		IGiKbPubGelExecutable rec );


	/**
	 *	Read the derived GelExecutable record instance by protected primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelExecutable instance to be read.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbProtGelExecutable protreadDerived( IGiKbPubAuthorization Authorization,
		IGiKbProtGelExecutablePKey PKey );
	/**
	 *	Read the derived GelExecutable record instance by protected primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelExecutable instance to be read.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbPubGelExecutable pubreadDerived( IGiKbPubAuthorization Authorization,
		IGiKbProtGelExecutablePKey PKey );

	/**
	 *	Read the derived GelExecutable record instance by public primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelExecutable instance to be read.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbProtGelExecutable protreadDerived( IGiKbPubAuthorization Authorization,
		IGiKbPubGelExecutablePKey PKey );


	/**
	 *	Read the derived GelExecutable record instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbProtGelExecutable protreadDerived( IGiKbPubAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Lock the derived GelExecutable record instance by protected primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelExecutable instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbProtGelExecutable protlockDerived( IGiKbPubAuthorization Authorization,
		IGiKbProtGelExecutablePKey PKey );
	/**
	 *	Lock the derived GelExecutable record instance by protected primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelExecutable instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbPubGelExecutable publockDerived( IGiKbPubAuthorization Authorization,
		IGiKbProtGelExecutablePKey PKey );

	/**
	 *	Lock the derived GelExecutable record instance by public primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelExecutable instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbProtGelExecutable protlockDerived( IGiKbPubAuthorization Authorization,
		IGiKbPubGelExecutablePKey PKey );


	/**
	 *	Read all GelExecutable instances.
	 *
	 *	@param	Authorization	The session authorization information.	
	 *
	 *	@return An array of derived record instances, potentially with 0 elements in the set.
	 */
	public IGiKbProtGelExecutable[] protreadProtAllDerived( IGiKbPubAuthorization Authorization );

	/**
	 *	Read the derived GelExecutable record instance identified by the unique key PIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbProtGelExecutable protreadDerivedByPIdx( IGiKbPubAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Read an array of the derived GelExecutable record instances identified by the duplicate key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbProtGelExecutable[] protreadDerivedByTenantIdx( IGiKbPubAuthorization Authorization,
		long TenantId );

	/**
	 *	Read an array of the derived GelExecutable record instances identified by the duplicate key GelCacheIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbProtGelExecutable[] protreadDerivedByGelCacheIdx( IGiKbPubAuthorization Authorization,
		long TenantId,
		long GelCacheId );

	/**
	 *	Read an array of the derived GelExecutable record instances identified by the duplicate key ChainIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ChainInstTenantId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbProtGelExecutable[] protreadDerivedByChainIdx( IGiKbPubAuthorization Authorization,
		Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	/**
	 *	Read an array of the derived GelExecutable record instances identified by the duplicate key FirstInstIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	FirstInstTenantId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@param	FirstInstGelCacheId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@param	FirstInstId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbProtGelExecutable[] protreadDerivedByFirstInstIdx( IGiKbPubAuthorization Authorization,
		Long FirstInstTenantId,
		Long FirstInstGelCacheId,
		Long FirstInstId );

	/**
	 *	Read an array of the derived GelExecutable record instances identified by the duplicate key LastInstIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	LastInstTenantId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@param	LastInstGelCacheId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@param	LastInstId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbProtGelExecutable[] protreadDerivedByLastInstIdx( IGiKbPubAuthorization Authorization,
		Long LastInstTenantId,
		Long LastInstGelCacheId,
		Long LastInstId );

	/**
	 *	Read an array of the derived GelExecutable record instances identified by the duplicate key GenItemIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbProtGelExecutable[] protreadDerivedByGenItemIdx( IGiKbPubAuthorization Authorization,
		long TenantId,
		long GelCacheId );

	/**
	 *	Read the specific GelExecutable record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelExecutable instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGelExecutable protreadRec( IGiKbPubAuthorization Authorization,
		IGiKbProtGelExecutablePKey PKey );

	/**
	 *	Read the specific GelExecutable record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelExecutable instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGelExecutable protreadRec( IGiKbPubAuthorization Authorization,
		IGiKbPubGelExecutablePKey PKey );

	/**
	 *	Read the specific GelExecutable record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelExecutable instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubGelExecutable pubreadRec( IGiKbPubAuthorization Authorization,
		IGiKbProtGelExecutablePKey PKey );

	/**
	 *	Read the specific GelExecutable record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelExecutable instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGelExecutable protreadRec( IGiKbPubAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Lock the specific GelExecutable record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelExecutable instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGelExecutable protlockRec( IGiKbPubAuthorization Authorization,
		IGiKbProtGelExecutablePKey PKey );

	/**
	 *	Lock the specific GelExecutable record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelExecutable instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubGelExecutable publockRec( IGiKbPubAuthorization Authorization,
		IGiKbProtGelExecutablePKey PKey );

	/**
	 *	Lock the specific GelExecutable record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelExecutable instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGelExecutable protlockRec( IGiKbPubAuthorization Authorization,
		IGiKbPubGelExecutablePKey PKey );

	/**
	 *	Read all the specific GelExecutable record instances.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@return All the specific GelExecutable instances in the database accessible for the Authorization.
	 */
	public IGiKbProtGelExecutable[] protreadAllRec( IGiKbPubAuthorization Authorization );

	/**
	 *	Read the specific GelExecutable record instance identified by the unique key PIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGelExecutable protreadRecByPIdx( IGiKbPubAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Read an array of the specific GelExecutable record instances identified by the duplicate key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGelExecutable[] protreadRecByTenantIdx( IGiKbPubAuthorization Authorization,
		long TenantId );

	/**
	 *	Read an array of the specific GelExecutable record instances identified by the duplicate key GelCacheIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGelExecutable[] protreadRecByGelCacheIdx( IGiKbPubAuthorization Authorization,
		long TenantId,
		long GelCacheId );

	/**
	 *	Read an array of the specific GelExecutable record instances identified by the duplicate key ChainIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ChainInstTenantId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGelExecutable[] protreadRecByChainIdx( IGiKbPubAuthorization Authorization,
		Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	/**
	 *	Read an array of the specific GelExecutable record instances identified by the duplicate key FirstInstIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	FirstInstTenantId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@param	FirstInstGelCacheId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@param	FirstInstId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGelExecutable[] protreadRecByFirstInstIdx( IGiKbPubAuthorization Authorization,
		Long FirstInstTenantId,
		Long FirstInstGelCacheId,
		Long FirstInstId );

	/**
	 *	Read an array of the specific GelExecutable record instances identified by the duplicate key LastInstIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	LastInstTenantId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@param	LastInstGelCacheId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@param	LastInstId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGelExecutable[] protreadRecByLastInstIdx( IGiKbPubAuthorization Authorization,
		Long LastInstTenantId,
		Long LastInstGelCacheId,
		Long LastInstId );

	/**
	 *	Read an array of the specific GelExecutable record instances identified by the duplicate key GenItemIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGelExecutable[] protreadRecByGenItemIdx( IGiKbPubAuthorization Authorization,
		long TenantId,
		long GelCacheId );
}
