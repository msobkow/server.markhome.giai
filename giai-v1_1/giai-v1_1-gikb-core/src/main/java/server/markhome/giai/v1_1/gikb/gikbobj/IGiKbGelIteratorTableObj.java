// Description: Java 25 Table Object interface for GiKb.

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

package server.markhome.giai.v1_1.gikb.gikbobj;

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
import server.markhome.giai.v1_1.gikb.gikbprot.*;
import server.markhome.giai.v1_1.gikb.gikb.*;
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;
import server.markhome.giai.v1_1.gikb.gikbprotobj.*;

public interface IGiKbGelIteratorTableObj
{
	public IGiKbSchemaObj getSchema();
	public void setSchema( IGiKbSchemaObj value );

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
	 *	Instantiate a new GelIterator instance.
	 *
	 *	@return	A new instance.
	 */
	IGiKbGelIteratorObj newInstance();

	/**
	 *	Instantiate a new GelIterator edition of the specified GelIterator instance.
	 *
	 *	@return	A new edition.
	 */
	IGiKbGelIteratorEditObj newEditInstance( IGiKbGelIteratorObj orig );

	/**
	 *	Internal use only.
	 */
	IGiKbGelIteratorObj realiseGelIterator( IGiKbGelIteratorObj Obj );

	/**
	 *	Internal use only.
	 */
	IGiKbGelIteratorObj createGelIterator( IGiKbGelIteratorObj Obj );

	/**
	 *	Read a GelIterator-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The GelIterator-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbGelIteratorObj readGelIterator( IGiKbGelInstructionPKey pkey );

	/**
	 *	Read a GelIterator-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The GelIterator-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbGelIteratorObj readGelIterator( IGiKbGelInstructionPKey pkey,
		boolean forceRead );

	/**
	 *	Read a GelIterator-derived instance by it's primary key.
	 *
	 *	@return	The GelIterator-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbGelIteratorObj readGelIterator( long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Read a GelIterator-derived instance by it's primary key.
	 *
	 *	@return	The GelIterator-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbGelIteratorObj readGelIterator( long TenantId,
		long GelCacheId,
		long GelInstId,
		boolean forceRead );

	IGiKbGelIteratorObj readCachedGelIterator( IGiKbGelInstructionPKey pkey );

	public void reallyDeepDisposeGelIterator( IGiKbGelIteratorObj obj );

	void deepDisposeGelIterator( IGiKbGelInstructionPKey pkey );

	/**
	 *	Internal use only.
	 */
	IGiKbGelIteratorObj lockGelIterator( IGiKbGelInstructionPKey pkey );

	/**
	 *	Return a sorted list of all the GelIterator-derived instances in the database.
	 *
	 *	@return	List of IGiKbGelIteratorObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbGelIteratorObj> readAllGelIterator();

	/**
	 *	Return a sorted map of all the GelIterator-derived instances in the database.
	 *
	 *	@return	List of IGiKbGelIteratorObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbGelIteratorObj> readAllGelIterator( boolean forceRead );

	List<IGiKbGelIteratorObj> readCachedAllGelIterator();

	/**
	 *	Get the GiKbGelInstructionObj instance for the primary key attributes.
	 *
	 *	@param	TenantId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@return	GiKbGelInstructionObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbGelIteratorObj readGelIteratorByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Get the GiKbGelInstructionObj instance for the primary key attributes.
	 *
	 *	@param	TenantId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@return	GiKbGelInstructionObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbGelIteratorObj readGelIteratorByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbGelInstructionObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGelIteratorObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGelIteratorObj> readGelIteratorByTenantIdx( long TenantId );

	/**
	 *	Get the map of GiKbGelIteratorObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGelIteratorObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGelIteratorObj> readGelIteratorByTenantIdx( long TenantId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbGelInstructionObj instances sorted by their primary keys for the duplicate GelCacheIdx key.
	 *
	 *	@param	TenantId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGelIteratorObj cached instances sorted by their primary keys for the duplicate GelCacheIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGelIteratorObj> readGelIteratorByGelCacheIdx( long TenantId,
		long GelCacheId );

	/**
	 *	Get the map of GiKbGelIteratorObj instances sorted by their primary keys for the duplicate GelCacheIdx key.
	 *
	 *	@param	TenantId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGelIteratorObj cached instances sorted by their primary keys for the duplicate GelCacheIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGelIteratorObj> readGelIteratorByGelCacheIdx( long TenantId,
		long GelCacheId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbGelInstructionObj instances sorted by their primary keys for the duplicate ChainIdx key.
	 *
	 *	@param	ChainInstTenantId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGelIteratorObj cached instances sorted by their primary keys for the duplicate ChainIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGelIteratorObj> readGelIteratorByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	/**
	 *	Get the map of GiKbGelIteratorObj instances sorted by their primary keys for the duplicate ChainIdx key.
	 *
	 *	@param	ChainInstTenantId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGelIteratorObj cached instances sorted by their primary keys for the duplicate ChainIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGelIteratorObj> readGelIteratorByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbGelIteratorObj instances sorted by their primary keys for the duplicate BeforeIdx key.
	 *
	 *	@param	ExpandBefore	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGelIteratorObj cached instances sorted by their primary keys for the duplicate BeforeIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGelIteratorObj> readGelIteratorByBeforeIdx( String ExpandBefore );

	/**
	 *	Get the map of GiKbGelIteratorObj instances sorted by their primary keys for the duplicate BeforeIdx key.
	 *
	 *	@param	ExpandBefore	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGelIteratorObj cached instances sorted by their primary keys for the duplicate BeforeIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGelIteratorObj> readGelIteratorByBeforeIdx( String ExpandBefore,
		boolean forceRead );

	/**
	 *	Get the map of GiKbGelIteratorObj instances sorted by their primary keys for the duplicate FirstIdx key.
	 *
	 *	@param	ExpandFirst	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGelIteratorObj cached instances sorted by their primary keys for the duplicate FirstIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGelIteratorObj> readGelIteratorByFirstIdx( String ExpandFirst );

	/**
	 *	Get the map of GiKbGelIteratorObj instances sorted by their primary keys for the duplicate FirstIdx key.
	 *
	 *	@param	ExpandFirst	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGelIteratorObj cached instances sorted by their primary keys for the duplicate FirstIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGelIteratorObj> readGelIteratorByFirstIdx( String ExpandFirst,
		boolean forceRead );

	/**
	 *	Get the map of GiKbGelIteratorObj instances sorted by their primary keys for the duplicate EachIdx key.
	 *
	 *	@param	ExpandEach	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGelIteratorObj cached instances sorted by their primary keys for the duplicate EachIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGelIteratorObj> readGelIteratorByEachIdx( String ExpandEach );

	/**
	 *	Get the map of GiKbGelIteratorObj instances sorted by their primary keys for the duplicate EachIdx key.
	 *
	 *	@param	ExpandEach	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGelIteratorObj cached instances sorted by their primary keys for the duplicate EachIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGelIteratorObj> readGelIteratorByEachIdx( String ExpandEach,
		boolean forceRead );

	/**
	 *	Get the map of GiKbGelIteratorObj instances sorted by their primary keys for the duplicate LastIdx key.
	 *
	 *	@param	ExpandLast	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGelIteratorObj cached instances sorted by their primary keys for the duplicate LastIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGelIteratorObj> readGelIteratorByLastIdx( String ExpandLast );

	/**
	 *	Get the map of GiKbGelIteratorObj instances sorted by their primary keys for the duplicate LastIdx key.
	 *
	 *	@param	ExpandLast	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGelIteratorObj cached instances sorted by their primary keys for the duplicate LastIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGelIteratorObj> readGelIteratorByLastIdx( String ExpandLast,
		boolean forceRead );

	/**
	 *	Get the map of GiKbGelIteratorObj instances sorted by their primary keys for the duplicate LoneIdx key.
	 *
	 *	@param	ExpandLone	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGelIteratorObj cached instances sorted by their primary keys for the duplicate LoneIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGelIteratorObj> readGelIteratorByLoneIdx( String ExpandLone );

	/**
	 *	Get the map of GiKbGelIteratorObj instances sorted by their primary keys for the duplicate LoneIdx key.
	 *
	 *	@param	ExpandLone	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGelIteratorObj cached instances sorted by their primary keys for the duplicate LoneIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGelIteratorObj> readGelIteratorByLoneIdx( String ExpandLone,
		boolean forceRead );

	/**
	 *	Get the map of GiKbGelIteratorObj instances sorted by their primary keys for the duplicate EmptyIdx key.
	 *
	 *	@param	ExpandEmpty	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGelIteratorObj cached instances sorted by their primary keys for the duplicate EmptyIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGelIteratorObj> readGelIteratorByEmptyIdx( String ExpandEmpty );

	/**
	 *	Get the map of GiKbGelIteratorObj instances sorted by their primary keys for the duplicate EmptyIdx key.
	 *
	 *	@param	ExpandEmpty	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGelIteratorObj cached instances sorted by their primary keys for the duplicate EmptyIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGelIteratorObj> readGelIteratorByEmptyIdx( String ExpandEmpty,
		boolean forceRead );

	IGiKbGelIteratorObj readCachedGelIteratorByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	List<IGiKbGelIteratorObj> readCachedGelIteratorByTenantIdx( long TenantId );

	List<IGiKbGelIteratorObj> readCachedGelIteratorByGelCacheIdx( long TenantId,
		long GelCacheId );

	List<IGiKbGelIteratorObj> readCachedGelIteratorByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	List<IGiKbGelIteratorObj> readCachedGelIteratorByBeforeIdx( String ExpandBefore );

	List<IGiKbGelIteratorObj> readCachedGelIteratorByFirstIdx( String ExpandFirst );

	List<IGiKbGelIteratorObj> readCachedGelIteratorByEachIdx( String ExpandEach );

	List<IGiKbGelIteratorObj> readCachedGelIteratorByLastIdx( String ExpandLast );

	List<IGiKbGelIteratorObj> readCachedGelIteratorByLoneIdx( String ExpandLone );

	List<IGiKbGelIteratorObj> readCachedGelIteratorByEmptyIdx( String ExpandEmpty );

	void deepDisposeGelIteratorByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	void deepDisposeGelIteratorByTenantIdx( long TenantId );

	void deepDisposeGelIteratorByGelCacheIdx( long TenantId,
		long GelCacheId );

	void deepDisposeGelIteratorByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	void deepDisposeGelIteratorByBeforeIdx( String ExpandBefore );

	void deepDisposeGelIteratorByFirstIdx( String ExpandFirst );

	void deepDisposeGelIteratorByEachIdx( String ExpandEach );

	void deepDisposeGelIteratorByLastIdx( String ExpandLast );

	void deepDisposeGelIteratorByLoneIdx( String ExpandLone );

	void deepDisposeGelIteratorByEmptyIdx( String ExpandEmpty );

	/**
	 *	Internal use only.
	 */
	IGiKbGelIteratorObj updateGelIterator( IGiKbGelIteratorObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteGelIterator( IGiKbGelIteratorObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelIterator key attribute of the instance generating the id.
	 */
	void deleteGelIteratorByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GelIterator key attribute of the instance generating the id.
	 */
	void deleteGelIteratorByTenantIdx( long TenantId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelIterator key attribute of the instance generating the id.
	 */
	void deleteGelIteratorByGelCacheIdx( long TenantId,
		long GelCacheId );

	/**
	 *	Internal use only.
	 *
	 *	@param	ChainInstTenantId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelIterator key attribute of the instance generating the id.
	 */
	void deleteGelIteratorByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	/**
	 *	Internal use only.
	 *
	 *	@param	ExpandBefore	The GelIterator key attribute of the instance generating the id.
	 */
	void deleteGelIteratorByBeforeIdx( String ExpandBefore );

	/**
	 *	Internal use only.
	 *
	 *	@param	ExpandFirst	The GelIterator key attribute of the instance generating the id.
	 */
	void deleteGelIteratorByFirstIdx( String ExpandFirst );

	/**
	 *	Internal use only.
	 *
	 *	@param	ExpandEach	The GelIterator key attribute of the instance generating the id.
	 */
	void deleteGelIteratorByEachIdx( String ExpandEach );

	/**
	 *	Internal use only.
	 *
	 *	@param	ExpandLast	The GelIterator key attribute of the instance generating the id.
	 */
	void deleteGelIteratorByLastIdx( String ExpandLast );

	/**
	 *	Internal use only.
	 *
	 *	@param	ExpandLone	The GelIterator key attribute of the instance generating the id.
	 */
	void deleteGelIteratorByLoneIdx( String ExpandLone );

	/**
	 *	Internal use only.
	 *
	 *	@param	ExpandEmpty	The GelIterator key attribute of the instance generating the id.
	 */
	void deleteGelIteratorByEmptyIdx( String ExpandEmpty );
}
