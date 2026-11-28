// Description: Java 25 Public Table Object interface for GiKbPub.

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

package server.markhome.giai.v1_1.gikb.gikbpubobj;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.giai.v1_1.gikb.gikbpub.*;

public interface IGiKbPubGelPopTableObj
{
	public IGiKbPubSchemaObj getSchema();
	public void setSchema( IGiKbPubSchemaObj value );

	public void minimizeMemory();

	public String getTableName();
	public String getTableDbName();

	/**
	 *	Get class code always returns the runtime class code for the objects, which is not stable until the application is done initializing and registering its objects.
	 *
	 *	@return runtime classcode
	 */ 
	public int getClassCode();

	/**
	 *	Get the backing store schema's class code, which is hard-coded into the object hierarchy.
	 *
	 *	@return The hardcoded backing store class code for this object, which is only valid in that schema.
	 */
	// public static int getBackingClassCode();

	Class getObjQualifyingClass();

	/**
	 *	Instantiate a new GelPop instance.
	 *
	 *	@return	A new instance.
	 */
	IGiKbPubGelPopObj newInstance();

	/**
	 *	Instantiate a new GelPop edition of the specified GelPop instance.
	 *
	 *	@return	A new edition.
	 */
	IGiKbPubGelPopEditObj newEditInstance( IGiKbPubGelPopObj orig );

	/**
	 *	Internal use only.
	 */
	IGiKbPubGelPopObj realiseGelPop( IGiKbPubGelPopObj Obj );

	/**
	 *	Internal use only.
	 */
	IGiKbPubGelPopObj createGelPop( IGiKbPubGelPopObj Obj );

	/**
	 *	Read a GelPop-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The GelPop-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbPubGelPopObj readGelPop( IGiKbPubGelPopPKey pkey );

	/**
	 *	Read a GelPop-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The GelPop-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbPubGelPopObj readGelPop( IGiKbPubGelPopPKey pkey,
		boolean forceRead );

	/**
	 *	Read a GelPop-derived instance by it's primary key.
	 *
	 *	@return	The GelPop-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbPubGelPopObj readGelPop( long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Read a GelPop-derived instance by it's primary key.
	 *
	 *	@return	The GelPop-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbPubGelPopObj readGelPop( long TenantId,
		long GelCacheId,
		long GelInstId,
		boolean forceRead );

	IGiKbPubGelPopObj readCachedGelPop( IGiKbPubGelPopPKey pkey );

	public void reallyDeepDisposeGelPop( IGiKbPubGelPopObj obj );

	void deepDisposeGelPop( IGiKbPubGelPopPKey pkey );

	/**
	 *	Internal use only.
	 */
	IGiKbPubGelPopObj lockGelPop( IGiKbPubGelPopPKey pkey );

	/**
	 *	Return a sorted list of all the GelPop-derived instances in the database.
	 *
	 *	@return	List of IGiKbPubGelPopObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbPubGelPopObj> readAllGelPop();

	/**
	 *	Return a sorted map of all the GelPop-derived instances in the database.
	 *
	 *	@return	List of IGiKbPubGelPopObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbPubGelPopObj> readAllGelPop( boolean forceRead );

	List<IGiKbPubGelPopObj> readCachedAllGelPop();

	/**
	 *	Get the GiKbPubGelInstructionObj instance for the primary key attributes.
	 *
	 *	@param	TenantId	The GelPop key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelPop key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelPop key attribute of the instance generating the id.
	 *
	 *	@return	GiKbPubGelInstructionObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbPubGelPopObj readGelPopByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Get the GiKbPubGelInstructionObj instance for the primary key attributes.
	 *
	 *	@param	TenantId	The GelPop key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelPop key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelPop key attribute of the instance generating the id.
	 *
	 *	@return	GiKbPubGelInstructionObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbPubGelPopObj readGelPopByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbPubGelInstructionObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The GelPop key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelPopObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelPopObj> readGelPopByTenantIdx( long TenantId );

	/**
	 *	Get the map of GiKbPubGelPopObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The GelPop key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelPopObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelPopObj> readGelPopByTenantIdx( long TenantId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbPubGelInstructionObj instances sorted by their primary keys for the duplicate GelCacheIdx key.
	 *
	 *	@param	TenantId	The GelPop key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelPop key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelPopObj cached instances sorted by their primary keys for the duplicate GelCacheIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelPopObj> readGelPopByGelCacheIdx( long TenantId,
		long GelCacheId );

	/**
	 *	Get the map of GiKbPubGelPopObj instances sorted by their primary keys for the duplicate GelCacheIdx key.
	 *
	 *	@param	TenantId	The GelPop key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelPop key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelPopObj cached instances sorted by their primary keys for the duplicate GelCacheIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelPopObj> readGelPopByGelCacheIdx( long TenantId,
		long GelCacheId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbPubGelInstructionObj instances sorted by their primary keys for the duplicate ChainIdx key.
	 *
	 *	@param	ChainInstTenantId	The GelPop key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelPop key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelPop key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelPopObj cached instances sorted by their primary keys for the duplicate ChainIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelPopObj> readGelPopByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	/**
	 *	Get the map of GiKbPubGelPopObj instances sorted by their primary keys for the duplicate ChainIdx key.
	 *
	 *	@param	ChainInstTenantId	The GelPop key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelPop key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelPop key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelPopObj cached instances sorted by their primary keys for the duplicate ChainIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelPopObj> readGelPopByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbPubGelPopObj instances sorted by their primary keys for the duplicate RemainderIdx key.
	 *
	 *	@param	RemainderTenantId	The GelPop key attribute of the instance generating the id.
	 *
	 *	@param	RemainderGelCacheId	The GelPop key attribute of the instance generating the id.
	 *
	 *	@param	RemainderInstId	The GelPop key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelPopObj cached instances sorted by their primary keys for the duplicate RemainderIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelPopObj> readGelPopByRemainderIdx( Long RemainderTenantId,
		long RemainderGelCacheId,
		Long RemainderInstId );

	/**
	 *	Get the map of GiKbPubGelPopObj instances sorted by their primary keys for the duplicate RemainderIdx key.
	 *
	 *	@param	RemainderTenantId	The GelPop key attribute of the instance generating the id.
	 *
	 *	@param	RemainderGelCacheId	The GelPop key attribute of the instance generating the id.
	 *
	 *	@param	RemainderInstId	The GelPop key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelPopObj cached instances sorted by their primary keys for the duplicate RemainderIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelPopObj> readGelPopByRemainderIdx( Long RemainderTenantId,
		long RemainderGelCacheId,
		Long RemainderInstId,
		boolean forceRead );

	IGiKbPubGelPopObj readCachedGelPopByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	List<IGiKbPubGelPopObj> readCachedGelPopByTenantIdx( long TenantId );

	List<IGiKbPubGelPopObj> readCachedGelPopByGelCacheIdx( long TenantId,
		long GelCacheId );

	List<IGiKbPubGelPopObj> readCachedGelPopByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	List<IGiKbPubGelPopObj> readCachedGelPopByRemainderIdx( Long RemainderTenantId,
		long RemainderGelCacheId,
		Long RemainderInstId );

	void deepDisposeGelPopByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	void deepDisposeGelPopByTenantIdx( long TenantId );

	void deepDisposeGelPopByGelCacheIdx( long TenantId,
		long GelCacheId );

	void deepDisposeGelPopByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	void deepDisposeGelPopByRemainderIdx( Long RemainderTenantId,
		long RemainderGelCacheId,
		Long RemainderInstId );

	/**
	 *	Internal use only.
	 */
	IGiKbPubGelPopObj updateGelPop( IGiKbPubGelPopObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteGelPop( IGiKbPubGelPopObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GelPop key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelPop key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelPop key attribute of the instance generating the id.
	 */
	void deleteGelPopByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GelPop key attribute of the instance generating the id.
	 */
	void deleteGelPopByTenantIdx( long TenantId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GelPop key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelPop key attribute of the instance generating the id.
	 */
	void deleteGelPopByGelCacheIdx( long TenantId,
		long GelCacheId );

	/**
	 *	Internal use only.
	 *
	 *	@param	ChainInstTenantId	The GelPop key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelPop key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelPop key attribute of the instance generating the id.
	 */
	void deleteGelPopByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	/**
	 *	Internal use only.
	 *
	 *	@param	RemainderTenantId	The GelPop key attribute of the instance generating the id.
	 *
	 *	@param	RemainderGelCacheId	The GelPop key attribute of the instance generating the id.
	 *
	 *	@param	RemainderInstId	The GelPop key attribute of the instance generating the id.
	 */
	void deleteGelPopByRemainderIdx( Long RemainderTenantId,
		long RemainderGelCacheId,
		Long RemainderInstId );
}
