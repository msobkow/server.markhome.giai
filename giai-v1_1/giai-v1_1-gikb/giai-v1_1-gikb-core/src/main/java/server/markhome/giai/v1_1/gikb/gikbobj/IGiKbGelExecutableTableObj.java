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

public interface IGiKbGelExecutableTableObj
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
	 *	Instantiate a new GelExecutable instance.
	 *
	 *	@return	A new instance.
	 */
	IGiKbGelExecutableObj newInstance();

	/**
	 *	Instantiate a new GelExecutable edition of the specified GelExecutable instance.
	 *
	 *	@return	A new edition.
	 */
	IGiKbGelExecutableEditObj newEditInstance( IGiKbGelExecutableObj orig );

	/**
	 *	Internal use only.
	 */
	IGiKbGelExecutableObj realiseGelExecutable( IGiKbGelExecutableObj Obj );

	/**
	 *	Internal use only.
	 */
	IGiKbGelExecutableObj createGelExecutable( IGiKbGelExecutableObj Obj );

	/**
	 *	Read a GelExecutable-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The GelExecutable-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbGelExecutableObj readGelExecutable( IGiKbGelInstructionPKey pkey );

	/**
	 *	Read a GelExecutable-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The GelExecutable-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbGelExecutableObj readGelExecutable( IGiKbGelInstructionPKey pkey,
		boolean forceRead );

	/**
	 *	Read a GelExecutable-derived instance by it's primary key.
	 *
	 *	@return	The GelExecutable-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbGelExecutableObj readGelExecutable( long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Read a GelExecutable-derived instance by it's primary key.
	 *
	 *	@return	The GelExecutable-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbGelExecutableObj readGelExecutable( long TenantId,
		long GelCacheId,
		long GelInstId,
		boolean forceRead );

	IGiKbGelExecutableObj readCachedGelExecutable( IGiKbGelInstructionPKey pkey );

	public void reallyDeepDisposeGelExecutable( IGiKbGelExecutableObj obj );

	void deepDisposeGelExecutable( IGiKbGelInstructionPKey pkey );

	/**
	 *	Internal use only.
	 */
	IGiKbGelExecutableObj lockGelExecutable( IGiKbGelInstructionPKey pkey );

	/**
	 *	Return a sorted list of all the GelExecutable-derived instances in the database.
	 *
	 *	@return	List of IGiKbGelExecutableObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbGelExecutableObj> readAllGelExecutable();

	/**
	 *	Return a sorted map of all the GelExecutable-derived instances in the database.
	 *
	 *	@return	List of IGiKbGelExecutableObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbGelExecutableObj> readAllGelExecutable( boolean forceRead );

	List<IGiKbGelExecutableObj> readCachedAllGelExecutable();

	/**
	 *	Get the GiKbGelInstructionObj instance for the primary key attributes.
	 *
	 *	@param	TenantId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@return	GiKbGelInstructionObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbGelExecutableObj readGelExecutableByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Get the GiKbGelInstructionObj instance for the primary key attributes.
	 *
	 *	@param	TenantId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@return	GiKbGelInstructionObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbGelExecutableObj readGelExecutableByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbGelInstructionObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGelExecutableObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGelExecutableObj> readGelExecutableByTenantIdx( long TenantId );

	/**
	 *	Get the map of GiKbGelExecutableObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGelExecutableObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGelExecutableObj> readGelExecutableByTenantIdx( long TenantId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbGelInstructionObj instances sorted by their primary keys for the duplicate GelCacheIdx key.
	 *
	 *	@param	TenantId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGelExecutableObj cached instances sorted by their primary keys for the duplicate GelCacheIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGelExecutableObj> readGelExecutableByGelCacheIdx( long TenantId,
		long GelCacheId );

	/**
	 *	Get the map of GiKbGelExecutableObj instances sorted by their primary keys for the duplicate GelCacheIdx key.
	 *
	 *	@param	TenantId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGelExecutableObj cached instances sorted by their primary keys for the duplicate GelCacheIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGelExecutableObj> readGelExecutableByGelCacheIdx( long TenantId,
		long GelCacheId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbGelInstructionObj instances sorted by their primary keys for the duplicate ChainIdx key.
	 *
	 *	@param	ChainInstTenantId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGelExecutableObj cached instances sorted by their primary keys for the duplicate ChainIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGelExecutableObj> readGelExecutableByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	/**
	 *	Get the map of GiKbGelExecutableObj instances sorted by their primary keys for the duplicate ChainIdx key.
	 *
	 *	@param	ChainInstTenantId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGelExecutableObj cached instances sorted by their primary keys for the duplicate ChainIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGelExecutableObj> readGelExecutableByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbGelSequenceObj instances sorted by their primary keys for the duplicate FirstInstIdx key.
	 *
	 *	@param	FirstInstTenantId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@param	FirstInstGelCacheId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@param	FirstInstId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGelExecutableObj cached instances sorted by their primary keys for the duplicate FirstInstIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGelExecutableObj> readGelExecutableByFirstInstIdx( Long FirstInstTenantId,
		Long FirstInstGelCacheId,
		Long FirstInstId );

	/**
	 *	Get the map of GiKbGelExecutableObj instances sorted by their primary keys for the duplicate FirstInstIdx key.
	 *
	 *	@param	FirstInstTenantId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@param	FirstInstGelCacheId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@param	FirstInstId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGelExecutableObj cached instances sorted by their primary keys for the duplicate FirstInstIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGelExecutableObj> readGelExecutableByFirstInstIdx( Long FirstInstTenantId,
		Long FirstInstGelCacheId,
		Long FirstInstId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbGelSequenceObj instances sorted by their primary keys for the duplicate LastInstIdx key.
	 *
	 *	@param	LastInstTenantId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@param	LastInstGelCacheId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@param	LastInstId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGelExecutableObj cached instances sorted by their primary keys for the duplicate LastInstIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGelExecutableObj> readGelExecutableByLastInstIdx( Long LastInstTenantId,
		Long LastInstGelCacheId,
		Long LastInstId );

	/**
	 *	Get the map of GiKbGelExecutableObj instances sorted by their primary keys for the duplicate LastInstIdx key.
	 *
	 *	@param	LastInstTenantId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@param	LastInstGelCacheId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@param	LastInstId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGelExecutableObj cached instances sorted by their primary keys for the duplicate LastInstIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGelExecutableObj> readGelExecutableByLastInstIdx( Long LastInstTenantId,
		Long LastInstGelCacheId,
		Long LastInstId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbGelExecutableObj instances sorted by their primary keys for the duplicate GenItemIdx key.
	 *
	 *	@param	TenantId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGelExecutableObj cached instances sorted by their primary keys for the duplicate GenItemIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGelExecutableObj> readGelExecutableByGenItemIdx( long TenantId,
		long GelCacheId );

	/**
	 *	Get the map of GiKbGelExecutableObj instances sorted by their primary keys for the duplicate GenItemIdx key.
	 *
	 *	@param	TenantId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGelExecutableObj cached instances sorted by their primary keys for the duplicate GenItemIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGelExecutableObj> readGelExecutableByGenItemIdx( long TenantId,
		long GelCacheId,
		boolean forceRead );

	IGiKbGelExecutableObj readCachedGelExecutableByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	List<IGiKbGelExecutableObj> readCachedGelExecutableByTenantIdx( long TenantId );

	List<IGiKbGelExecutableObj> readCachedGelExecutableByGelCacheIdx( long TenantId,
		long GelCacheId );

	List<IGiKbGelExecutableObj> readCachedGelExecutableByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	List<IGiKbGelExecutableObj> readCachedGelExecutableByFirstInstIdx( Long FirstInstTenantId,
		Long FirstInstGelCacheId,
		Long FirstInstId );

	List<IGiKbGelExecutableObj> readCachedGelExecutableByLastInstIdx( Long LastInstTenantId,
		Long LastInstGelCacheId,
		Long LastInstId );

	List<IGiKbGelExecutableObj> readCachedGelExecutableByGenItemIdx( long TenantId,
		long GelCacheId );

	void deepDisposeGelExecutableByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	void deepDisposeGelExecutableByTenantIdx( long TenantId );

	void deepDisposeGelExecutableByGelCacheIdx( long TenantId,
		long GelCacheId );

	void deepDisposeGelExecutableByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	void deepDisposeGelExecutableByFirstInstIdx( Long FirstInstTenantId,
		Long FirstInstGelCacheId,
		Long FirstInstId );

	void deepDisposeGelExecutableByLastInstIdx( Long LastInstTenantId,
		Long LastInstGelCacheId,
		Long LastInstId );

	void deepDisposeGelExecutableByGenItemIdx( long TenantId,
		long GelCacheId );

	/**
	 *	Internal use only.
	 */
	IGiKbGelExecutableObj updateGelExecutable( IGiKbGelExecutableObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteGelExecutable( IGiKbGelExecutableObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelExecutable key attribute of the instance generating the id.
	 */
	void deleteGelExecutableByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GelExecutable key attribute of the instance generating the id.
	 */
	void deleteGelExecutableByTenantIdx( long TenantId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelExecutable key attribute of the instance generating the id.
	 */
	void deleteGelExecutableByGelCacheIdx( long TenantId,
		long GelCacheId );

	/**
	 *	Internal use only.
	 *
	 *	@param	ChainInstTenantId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelExecutable key attribute of the instance generating the id.
	 */
	void deleteGelExecutableByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	/**
	 *	Internal use only.
	 *
	 *	@param	FirstInstTenantId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@param	FirstInstGelCacheId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@param	FirstInstId	The GelExecutable key attribute of the instance generating the id.
	 */
	void deleteGelExecutableByFirstInstIdx( Long FirstInstTenantId,
		Long FirstInstGelCacheId,
		Long FirstInstId );

	/**
	 *	Internal use only.
	 *
	 *	@param	LastInstTenantId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@param	LastInstGelCacheId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@param	LastInstId	The GelExecutable key attribute of the instance generating the id.
	 */
	void deleteGelExecutableByLastInstIdx( Long LastInstTenantId,
		Long LastInstGelCacheId,
		Long LastInstId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GelExecutable key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelExecutable key attribute of the instance generating the id.
	 */
	void deleteGelExecutableByGenItemIdx( long TenantId,
		long GelCacheId );
}
