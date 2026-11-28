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

public interface IGiKbPubGelConstrainTableObj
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
	 *	Instantiate a new GelConstrain instance.
	 *
	 *	@return	A new instance.
	 */
	IGiKbPubGelConstrainObj newInstance();

	/**
	 *	Instantiate a new GelConstrain edition of the specified GelConstrain instance.
	 *
	 *	@return	A new edition.
	 */
	IGiKbPubGelConstrainEditObj newEditInstance( IGiKbPubGelConstrainObj orig );

	/**
	 *	Internal use only.
	 */
	IGiKbPubGelConstrainObj realiseGelConstrain( IGiKbPubGelConstrainObj Obj );

	/**
	 *	Internal use only.
	 */
	IGiKbPubGelConstrainObj createGelConstrain( IGiKbPubGelConstrainObj Obj );

	/**
	 *	Read a GelConstrain-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The GelConstrain-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbPubGelConstrainObj readGelConstrain( IGiKbPubGelConstrainPKey pkey );

	/**
	 *	Read a GelConstrain-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The GelConstrain-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbPubGelConstrainObj readGelConstrain( IGiKbPubGelConstrainPKey pkey,
		boolean forceRead );

	/**
	 *	Read a GelConstrain-derived instance by it's primary key.
	 *
	 *	@return	The GelConstrain-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbPubGelConstrainObj readGelConstrain( long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Read a GelConstrain-derived instance by it's primary key.
	 *
	 *	@return	The GelConstrain-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbPubGelConstrainObj readGelConstrain( long TenantId,
		long GelCacheId,
		long GelInstId,
		boolean forceRead );

	IGiKbPubGelConstrainObj readCachedGelConstrain( IGiKbPubGelConstrainPKey pkey );

	public void reallyDeepDisposeGelConstrain( IGiKbPubGelConstrainObj obj );

	void deepDisposeGelConstrain( IGiKbPubGelConstrainPKey pkey );

	/**
	 *	Internal use only.
	 */
	IGiKbPubGelConstrainObj lockGelConstrain( IGiKbPubGelConstrainPKey pkey );

	/**
	 *	Return a sorted list of all the GelConstrain-derived instances in the database.
	 *
	 *	@return	List of IGiKbPubGelConstrainObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbPubGelConstrainObj> readAllGelConstrain();

	/**
	 *	Return a sorted map of all the GelConstrain-derived instances in the database.
	 *
	 *	@return	List of IGiKbPubGelConstrainObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbPubGelConstrainObj> readAllGelConstrain( boolean forceRead );

	List<IGiKbPubGelConstrainObj> readCachedAllGelConstrain();

	/**
	 *	Get the GiKbPubGelInstructionObj instance for the primary key attributes.
	 *
	 *	@param	TenantId	The GelConstrain key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelConstrain key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelConstrain key attribute of the instance generating the id.
	 *
	 *	@return	GiKbPubGelInstructionObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbPubGelConstrainObj readGelConstrainByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Get the GiKbPubGelInstructionObj instance for the primary key attributes.
	 *
	 *	@param	TenantId	The GelConstrain key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelConstrain key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelConstrain key attribute of the instance generating the id.
	 *
	 *	@return	GiKbPubGelInstructionObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbPubGelConstrainObj readGelConstrainByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbPubGelInstructionObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The GelConstrain key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelConstrainObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelConstrainObj> readGelConstrainByTenantIdx( long TenantId );

	/**
	 *	Get the map of GiKbPubGelConstrainObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The GelConstrain key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelConstrainObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelConstrainObj> readGelConstrainByTenantIdx( long TenantId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbPubGelInstructionObj instances sorted by their primary keys for the duplicate GelCacheIdx key.
	 *
	 *	@param	TenantId	The GelConstrain key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelConstrain key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelConstrainObj cached instances sorted by their primary keys for the duplicate GelCacheIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelConstrainObj> readGelConstrainByGelCacheIdx( long TenantId,
		long GelCacheId );

	/**
	 *	Get the map of GiKbPubGelConstrainObj instances sorted by their primary keys for the duplicate GelCacheIdx key.
	 *
	 *	@param	TenantId	The GelConstrain key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelConstrain key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelConstrainObj cached instances sorted by their primary keys for the duplicate GelCacheIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelConstrainObj> readGelConstrainByGelCacheIdx( long TenantId,
		long GelCacheId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbPubGelInstructionObj instances sorted by their primary keys for the duplicate ChainIdx key.
	 *
	 *	@param	ChainInstTenantId	The GelConstrain key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelConstrain key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelConstrain key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelConstrainObj cached instances sorted by their primary keys for the duplicate ChainIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelConstrainObj> readGelConstrainByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	/**
	 *	Get the map of GiKbPubGelConstrainObj instances sorted by their primary keys for the duplicate ChainIdx key.
	 *
	 *	@param	ChainInstTenantId	The GelConstrain key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelConstrain key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelConstrain key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelConstrainObj cached instances sorted by their primary keys for the duplicate ChainIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelConstrainObj> readGelConstrainByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbPubGelConstrainObj instances sorted by their primary keys for the duplicate RemainderIdx key.
	 *
	 *	@param	RemainderTenantId	The GelConstrain key attribute of the instance generating the id.
	 *
	 *	@param	RemainderGelCacheId	The GelConstrain key attribute of the instance generating the id.
	 *
	 *	@param	RemainderInstId	The GelConstrain key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelConstrainObj cached instances sorted by their primary keys for the duplicate RemainderIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelConstrainObj> readGelConstrainByRemainderIdx( Long RemainderTenantId,
		long RemainderGelCacheId,
		Long RemainderInstId );

	/**
	 *	Get the map of GiKbPubGelConstrainObj instances sorted by their primary keys for the duplicate RemainderIdx key.
	 *
	 *	@param	RemainderTenantId	The GelConstrain key attribute of the instance generating the id.
	 *
	 *	@param	RemainderGelCacheId	The GelConstrain key attribute of the instance generating the id.
	 *
	 *	@param	RemainderInstId	The GelConstrain key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelConstrainObj cached instances sorted by their primary keys for the duplicate RemainderIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelConstrainObj> readGelConstrainByRemainderIdx( Long RemainderTenantId,
		long RemainderGelCacheId,
		Long RemainderInstId,
		boolean forceRead );

	IGiKbPubGelConstrainObj readCachedGelConstrainByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	List<IGiKbPubGelConstrainObj> readCachedGelConstrainByTenantIdx( long TenantId );

	List<IGiKbPubGelConstrainObj> readCachedGelConstrainByGelCacheIdx( long TenantId,
		long GelCacheId );

	List<IGiKbPubGelConstrainObj> readCachedGelConstrainByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	List<IGiKbPubGelConstrainObj> readCachedGelConstrainByRemainderIdx( Long RemainderTenantId,
		long RemainderGelCacheId,
		Long RemainderInstId );

	void deepDisposeGelConstrainByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	void deepDisposeGelConstrainByTenantIdx( long TenantId );

	void deepDisposeGelConstrainByGelCacheIdx( long TenantId,
		long GelCacheId );

	void deepDisposeGelConstrainByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	void deepDisposeGelConstrainByRemainderIdx( Long RemainderTenantId,
		long RemainderGelCacheId,
		Long RemainderInstId );

	/**
	 *	Internal use only.
	 */
	IGiKbPubGelConstrainObj updateGelConstrain( IGiKbPubGelConstrainObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteGelConstrain( IGiKbPubGelConstrainObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GelConstrain key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelConstrain key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelConstrain key attribute of the instance generating the id.
	 */
	void deleteGelConstrainByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GelConstrain key attribute of the instance generating the id.
	 */
	void deleteGelConstrainByTenantIdx( long TenantId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GelConstrain key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelConstrain key attribute of the instance generating the id.
	 */
	void deleteGelConstrainByGelCacheIdx( long TenantId,
		long GelCacheId );

	/**
	 *	Internal use only.
	 *
	 *	@param	ChainInstTenantId	The GelConstrain key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelConstrain key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelConstrain key attribute of the instance generating the id.
	 */
	void deleteGelConstrainByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	/**
	 *	Internal use only.
	 *
	 *	@param	RemainderTenantId	The GelConstrain key attribute of the instance generating the id.
	 *
	 *	@param	RemainderGelCacheId	The GelConstrain key attribute of the instance generating the id.
	 *
	 *	@param	RemainderInstId	The GelConstrain key attribute of the instance generating the id.
	 */
	void deleteGelConstrainByRemainderIdx( Long RemainderTenantId,
		long RemainderGelCacheId,
		Long RemainderInstId );
}
