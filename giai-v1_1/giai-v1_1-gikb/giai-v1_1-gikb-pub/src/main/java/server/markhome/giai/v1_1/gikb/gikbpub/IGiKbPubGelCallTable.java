
// Description: Java 25 public DbIO interface for GelCall.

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
 *	GiKbPubGelCallTable public database interface for GelCall has CodeVis Public, meaning that any user interface or referencing schema can access it.
 */
public interface IGiKbPubGelCallTable
{
	public static final String TABLE_NAME = "GelCall";

	/**
	 *	Create the instance in the database, and update the specified record
	 *	with the assigned primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be created.
	 */
	public IGiKbPubGelCall pubcreateGelCall( IGiKbPubAuthorization Authorization,
		IGiKbPubGelCall rec );


	/**
	 *	Update the instance in the database, and update the specified record
	 *	with any calculated changes imposed by the associated stored procedure.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be updated
	 */
	public IGiKbPubGelCall pubupdateGelCall( IGiKbPubAuthorization Authorization,
		IGiKbPubGelCall rec );


	/**
	 *	Delete the instance from the database.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be deleted.
	 */
	public void pubdeleteGelCall( IGiKbPubAuthorization Authorization,
		IGiKbPubGelCall rec );
	/**
	 *	Delete the GelCall instances identified by the key CacheIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelCall key attribute of the instance generating the id.
	 */
	public void pubdeleteGelCallByCacheIdx( IGiKbPubAuthorization Authorization,
		long argTenantId,
		long argGelCacheId );

	/**
	 *	Delete the GelCall instances identified by the key CacheIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void pubdeleteGelCallByCacheIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGelCallByCacheIdxKey argKey );
	/**
	 *	Delete the GelCall instances identified by the key SeqIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	SeqInstTenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	SeqInstGelCacheId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	SeqInstId	The GelCall key attribute of the instance generating the id.
	 */
	public void pubdeleteGelCallBySeqIdx( IGiKbPubAuthorization Authorization,
		Long argSeqInstTenantId,
		Long argSeqInstGelCacheId,
		Long argSeqInstId );

	/**
	 *	Delete the GelCall instances identified by the key SeqIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void pubdeleteGelCallBySeqIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGelCallBySeqIdxKey argKey );
	/**
	 *	Delete the GelCall instances identified by the key CallInstIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	CallInstTenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	CallInstGelCacheId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	CallInstId	The GelCall key attribute of the instance generating the id.
	 */
	public void pubdeleteGelCallByCallInstIdx( IGiKbPubAuthorization Authorization,
		Long argCallInstTenantId,
		Long argCallInstGelCacheId,
		Long argCallInstId );

	/**
	 *	Delete the GelCall instances identified by the key CallInstIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void pubdeleteGelCallByCallInstIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGelCallByCallInstIdxKey argKey );
	/**
	 *	Delete the GelCall instances identified by the key PrevInstIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PrevInstTenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	PrevInstGelCacheId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	PrevInstGelInstId	The GelCall key attribute of the instance generating the id.
	 */
	public void pubdeleteGelCallByPrevInstIdx( IGiKbPubAuthorization Authorization,
		Long argPrevInstTenantId,
		Long argPrevInstGelCacheId,
		Long argPrevInstGelInstId );

	/**
	 *	Delete the GelCall instances identified by the key PrevInstIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void pubdeleteGelCallByPrevInstIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGelCallByPrevInstIdxKey argKey );
	/**
	 *	Delete the GelCall instances identified by the key NextInstIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	NextInstTenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	NextInstGelCacheId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	NextInstGelInstId	The GelCall key attribute of the instance generating the id.
	 */
	public void pubdeleteGelCallByNextInstIdx( IGiKbPubAuthorization Authorization,
		Long argNextInstTenantId,
		Long argNextInstGelCacheId,
		Long argNextInstGelInstId );

	/**
	 *	Delete the GelCall instances identified by the key NextInstIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void pubdeleteGelCallByNextInstIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGelCallByNextInstIdxKey argKey );
	/**
	 *	Delete the GelCall instance identified by the primary key attributes.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelCall key attribute of the instance generating the id.
	 */
	public void pubdeleteGelCallByPIdx( IGiKbPubAuthorization Authorization,
		long argTenantId,
		long argGelCacheId,
		long argGelInstId );
	/**
	 *	Delete the GelCall instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The primary key identifying the instance to be deleted.
	 */
	public void pubdeleteGelCallByPIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGelInstructionPKey argKey );
	/**
	 *	Delete the GelCall instances identified by the key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelCall key attribute of the instance generating the id.
	 */
	public void pubdeleteGelCallByTenantIdx( IGiKbPubAuthorization Authorization,
		long argTenantId );

	/**
	 *	Delete the GelCall instances identified by the key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void pubdeleteGelCallByTenantIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGelInstructionByTenantIdxKey argKey );
	/**
	 *	Delete the GelCall instances identified by the key GelCacheIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelCall key attribute of the instance generating the id.
	 */
	public void pubdeleteGelCallByGelCacheIdx( IGiKbPubAuthorization Authorization,
		long argTenantId,
		long argGelCacheId );

	/**
	 *	Delete the GelCall instances identified by the key GelCacheIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void pubdeleteGelCallByGelCacheIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGelInstructionByGelCacheIdxKey argKey );
	/**
	 *	Delete the GelCall instances identified by the key ChainIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ChainInstTenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelCall key attribute of the instance generating the id.
	 */
	public void pubdeleteGelCallByChainIdx( IGiKbPubAuthorization Authorization,
		Long argChainInstTenantId,
		Long argChainInstGelCacheId,
		Long argChainInstGelInstId );

	/**
	 *	Delete the GelCall instances identified by the key ChainIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void pubdeleteGelCallByChainIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGelInstructionByChainIdxKey argKey );


	/**
	 *	Read the derived GelCall record instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelCall instance to be read.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbPubGelCall pubreadDerived( IGiKbPubAuthorization Authorization,
		IGiKbPubGelCallPKey PKey );

	/**
	 *	Read the derived GelCall record instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbPubGelCall pubreadDerived( IGiKbPubAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Lock the derived GelCall record instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelCall instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbPubGelCall publockDerived( IGiKbPubAuthorization Authorization,
		IGiKbPubGelCallPKey PKey );

	/**
	 *	Read all GelCall instances.
	 *
	 *	@param	Authorization	The session authorization information.	
	 *
	 *	@return An array of derived record instances, potentially with 0 elements in the set.
	 */
	public IGiKbPubGelCall[] pubreadPubAllDerived( IGiKbPubAuthorization Authorization );

	/**
	 *	Read the derived GelCall record instance identified by the unique key PIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbPubGelCall pubreadDerivedByPIdx( IGiKbPubAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Read an array of the derived GelCall record instances identified by the duplicate key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbPubGelCall[] pubreadDerivedByTenantIdx( IGiKbPubAuthorization Authorization,
		long TenantId );

	/**
	 *	Read an array of the derived GelCall record instances identified by the duplicate key GelCacheIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbPubGelCall[] pubreadDerivedByGelCacheIdx( IGiKbPubAuthorization Authorization,
		long TenantId,
		long GelCacheId );

	/**
	 *	Read an array of the derived GelCall record instances identified by the duplicate key ChainIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ChainInstTenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbPubGelCall[] pubreadDerivedByChainIdx( IGiKbPubAuthorization Authorization,
		Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	/**
	 *	Read an array of the derived GelCall record instances identified by the duplicate key CacheIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbPubGelCall[] pubreadDerivedByCacheIdx( IGiKbPubAuthorization Authorization,
		long TenantId,
		long GelCacheId );

	/**
	 *	Read an array of the derived GelCall record instances identified by the duplicate key SeqIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	SeqInstTenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	SeqInstGelCacheId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	SeqInstId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbPubGelCall[] pubreadDerivedBySeqIdx( IGiKbPubAuthorization Authorization,
		Long SeqInstTenantId,
		Long SeqInstGelCacheId,
		Long SeqInstId );

	/**
	 *	Read an array of the derived GelCall record instances identified by the duplicate key CallInstIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	CallInstTenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	CallInstGelCacheId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	CallInstId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbPubGelCall[] pubreadDerivedByCallInstIdx( IGiKbPubAuthorization Authorization,
		Long CallInstTenantId,
		Long CallInstGelCacheId,
		Long CallInstId );

	/**
	 *	Read an array of the derived GelCall record instances identified by the duplicate key PrevInstIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PrevInstTenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	PrevInstGelCacheId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	PrevInstGelInstId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbPubGelCall[] pubreadDerivedByPrevInstIdx( IGiKbPubAuthorization Authorization,
		Long PrevInstTenantId,
		Long PrevInstGelCacheId,
		Long PrevInstGelInstId );

	/**
	 *	Read an array of the derived GelCall record instances identified by the duplicate key NextInstIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	NextInstTenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	NextInstGelCacheId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	NextInstGelInstId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbPubGelCall[] pubreadDerivedByNextInstIdx( IGiKbPubAuthorization Authorization,
		Long NextInstTenantId,
		Long NextInstGelCacheId,
		Long NextInstGelInstId );

	/**
	 *	Read the specific GelCall record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelCall instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubGelCall pubreadRec( IGiKbPubAuthorization Authorization,
		IGiKbPubGelCallPKey PKey );

	/**
	 *	Read the specific GelCall record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelCall instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubGelCall pubreadRec( IGiKbPubAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Lock the specific GelCall record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelCall instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubGelCall publockRec( IGiKbPubAuthorization Authorization,
		IGiKbPubGelCallPKey PKey );

	/**
	 *	Read all the specific GelCall record instances.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@return All the specific GelCall instances in the database accessible for the Authorization.
	 */
	public IGiKbPubGelCall[] pubreadAllRec( IGiKbPubAuthorization Authorization );

	/**
	 *	Read the specific GelCall record instance identified by the unique key PIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubGelCall pubreadRecByPIdx( IGiKbPubAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Read an array of the specific GelCall record instances identified by the duplicate key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubGelCall[] pubreadRecByTenantIdx( IGiKbPubAuthorization Authorization,
		long TenantId );

	/**
	 *	Read an array of the specific GelCall record instances identified by the duplicate key GelCacheIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubGelCall[] pubreadRecByGelCacheIdx( IGiKbPubAuthorization Authorization,
		long TenantId,
		long GelCacheId );

	/**
	 *	Read an array of the specific GelCall record instances identified by the duplicate key ChainIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ChainInstTenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubGelCall[] pubreadRecByChainIdx( IGiKbPubAuthorization Authorization,
		Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	/**
	 *	Read an array of the specific GelCall record instances identified by the duplicate key CacheIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubGelCall[] pubreadRecByCacheIdx( IGiKbPubAuthorization Authorization,
		long TenantId,
		long GelCacheId );

	/**
	 *	Read an array of the specific GelCall record instances identified by the duplicate key SeqIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	SeqInstTenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	SeqInstGelCacheId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	SeqInstId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubGelCall[] pubreadRecBySeqIdx( IGiKbPubAuthorization Authorization,
		Long SeqInstTenantId,
		Long SeqInstGelCacheId,
		Long SeqInstId );

	/**
	 *	Read an array of the specific GelCall record instances identified by the duplicate key CallInstIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	CallInstTenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	CallInstGelCacheId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	CallInstId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubGelCall[] pubreadRecByCallInstIdx( IGiKbPubAuthorization Authorization,
		Long CallInstTenantId,
		Long CallInstGelCacheId,
		Long CallInstId );

	/**
	 *	Read an array of the specific GelCall record instances identified by the duplicate key PrevInstIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PrevInstTenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	PrevInstGelCacheId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	PrevInstGelInstId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubGelCall[] pubreadRecByPrevInstIdx( IGiKbPubAuthorization Authorization,
		Long PrevInstTenantId,
		Long PrevInstGelCacheId,
		Long PrevInstGelInstId );

	/**
	 *	Read an array of the specific GelCall record instances identified by the duplicate key NextInstIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	NextInstTenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	NextInstGelCacheId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	NextInstGelInstId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubGelCall[] pubreadRecByNextInstIdx( IGiKbPubAuthorization Authorization,
		Long NextInstTenantId,
		Long NextInstGelCacheId,
		Long NextInstGelInstId );
}
