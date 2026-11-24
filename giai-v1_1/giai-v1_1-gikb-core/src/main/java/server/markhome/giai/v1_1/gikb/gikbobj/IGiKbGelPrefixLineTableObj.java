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

public interface IGiKbGelPrefixLineTableObj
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
	 *	Instantiate a new GelPrefixLine instance.
	 *
	 *	@return	A new instance.
	 */
	IGiKbGelPrefixLineObj newInstance();

	/**
	 *	Instantiate a new GelPrefixLine edition of the specified GelPrefixLine instance.
	 *
	 *	@return	A new edition.
	 */
	IGiKbGelPrefixLineEditObj newEditInstance( IGiKbGelPrefixLineObj orig );

	/**
	 *	Internal use only.
	 */
	IGiKbGelPrefixLineObj realiseGelPrefixLine( IGiKbGelPrefixLineObj Obj );

	/**
	 *	Internal use only.
	 */
	IGiKbGelPrefixLineObj createGelPrefixLine( IGiKbGelPrefixLineObj Obj );

	/**
	 *	Read a GelPrefixLine-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The GelPrefixLine-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbGelPrefixLineObj readGelPrefixLine( IGiKbGelInstructionPKey pkey );

	/**
	 *	Read a GelPrefixLine-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The GelPrefixLine-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbGelPrefixLineObj readGelPrefixLine( IGiKbGelInstructionPKey pkey,
		boolean forceRead );

	/**
	 *	Read a GelPrefixLine-derived instance by it's primary key.
	 *
	 *	@return	The GelPrefixLine-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbGelPrefixLineObj readGelPrefixLine( long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Read a GelPrefixLine-derived instance by it's primary key.
	 *
	 *	@return	The GelPrefixLine-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbGelPrefixLineObj readGelPrefixLine( long TenantId,
		long GelCacheId,
		long GelInstId,
		boolean forceRead );

	IGiKbGelPrefixLineObj readCachedGelPrefixLine( IGiKbGelInstructionPKey pkey );

	public void reallyDeepDisposeGelPrefixLine( IGiKbGelPrefixLineObj obj );

	void deepDisposeGelPrefixLine( IGiKbGelInstructionPKey pkey );

	/**
	 *	Internal use only.
	 */
	IGiKbGelPrefixLineObj lockGelPrefixLine( IGiKbGelInstructionPKey pkey );

	/**
	 *	Return a sorted list of all the GelPrefixLine-derived instances in the database.
	 *
	 *	@return	List of IGiKbGelPrefixLineObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbGelPrefixLineObj> readAllGelPrefixLine();

	/**
	 *	Return a sorted map of all the GelPrefixLine-derived instances in the database.
	 *
	 *	@return	List of IGiKbGelPrefixLineObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbGelPrefixLineObj> readAllGelPrefixLine( boolean forceRead );

	List<IGiKbGelPrefixLineObj> readCachedAllGelPrefixLine();

	/**
	 *	Get the GiKbGelInstructionObj instance for the primary key attributes.
	 *
	 *	@param	TenantId	The GelPrefixLine key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelPrefixLine key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelPrefixLine key attribute of the instance generating the id.
	 *
	 *	@return	GiKbGelInstructionObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbGelPrefixLineObj readGelPrefixLineByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Get the GiKbGelInstructionObj instance for the primary key attributes.
	 *
	 *	@param	TenantId	The GelPrefixLine key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelPrefixLine key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelPrefixLine key attribute of the instance generating the id.
	 *
	 *	@return	GiKbGelInstructionObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbGelPrefixLineObj readGelPrefixLineByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbGelInstructionObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The GelPrefixLine key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGelPrefixLineObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGelPrefixLineObj> readGelPrefixLineByTenantIdx( long TenantId );

	/**
	 *	Get the map of GiKbGelPrefixLineObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The GelPrefixLine key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGelPrefixLineObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGelPrefixLineObj> readGelPrefixLineByTenantIdx( long TenantId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbGelInstructionObj instances sorted by their primary keys for the duplicate GelCacheIdx key.
	 *
	 *	@param	TenantId	The GelPrefixLine key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelPrefixLine key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGelPrefixLineObj cached instances sorted by their primary keys for the duplicate GelCacheIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGelPrefixLineObj> readGelPrefixLineByGelCacheIdx( long TenantId,
		long GelCacheId );

	/**
	 *	Get the map of GiKbGelPrefixLineObj instances sorted by their primary keys for the duplicate GelCacheIdx key.
	 *
	 *	@param	TenantId	The GelPrefixLine key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelPrefixLine key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGelPrefixLineObj cached instances sorted by their primary keys for the duplicate GelCacheIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGelPrefixLineObj> readGelPrefixLineByGelCacheIdx( long TenantId,
		long GelCacheId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbGelInstructionObj instances sorted by their primary keys for the duplicate ChainIdx key.
	 *
	 *	@param	ChainInstTenantId	The GelPrefixLine key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelPrefixLine key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelPrefixLine key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGelPrefixLineObj cached instances sorted by their primary keys for the duplicate ChainIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGelPrefixLineObj> readGelPrefixLineByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	/**
	 *	Get the map of GiKbGelPrefixLineObj instances sorted by their primary keys for the duplicate ChainIdx key.
	 *
	 *	@param	ChainInstTenantId	The GelPrefixLine key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelPrefixLine key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelPrefixLine key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGelPrefixLineObj cached instances sorted by their primary keys for the duplicate ChainIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGelPrefixLineObj> readGelPrefixLineByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbGelPrefixLineObj instances sorted by their primary keys for the duplicate RemainderIdx key.
	 *
	 *	@param	RemainderTenantId	The GelPrefixLine key attribute of the instance generating the id.
	 *
	 *	@param	RemainderGelCacheId	The GelPrefixLine key attribute of the instance generating the id.
	 *
	 *	@param	RemainderInstId	The GelPrefixLine key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGelPrefixLineObj cached instances sorted by their primary keys for the duplicate RemainderIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGelPrefixLineObj> readGelPrefixLineByRemainderIdx( Long RemainderTenantId,
		long RemainderGelCacheId,
		Long RemainderInstId );

	/**
	 *	Get the map of GiKbGelPrefixLineObj instances sorted by their primary keys for the duplicate RemainderIdx key.
	 *
	 *	@param	RemainderTenantId	The GelPrefixLine key attribute of the instance generating the id.
	 *
	 *	@param	RemainderGelCacheId	The GelPrefixLine key attribute of the instance generating the id.
	 *
	 *	@param	RemainderInstId	The GelPrefixLine key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGelPrefixLineObj cached instances sorted by their primary keys for the duplicate RemainderIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGelPrefixLineObj> readGelPrefixLineByRemainderIdx( Long RemainderTenantId,
		long RemainderGelCacheId,
		Long RemainderInstId,
		boolean forceRead );

	IGiKbGelPrefixLineObj readCachedGelPrefixLineByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	List<IGiKbGelPrefixLineObj> readCachedGelPrefixLineByTenantIdx( long TenantId );

	List<IGiKbGelPrefixLineObj> readCachedGelPrefixLineByGelCacheIdx( long TenantId,
		long GelCacheId );

	List<IGiKbGelPrefixLineObj> readCachedGelPrefixLineByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	List<IGiKbGelPrefixLineObj> readCachedGelPrefixLineByRemainderIdx( Long RemainderTenantId,
		long RemainderGelCacheId,
		Long RemainderInstId );

	void deepDisposeGelPrefixLineByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	void deepDisposeGelPrefixLineByTenantIdx( long TenantId );

	void deepDisposeGelPrefixLineByGelCacheIdx( long TenantId,
		long GelCacheId );

	void deepDisposeGelPrefixLineByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	void deepDisposeGelPrefixLineByRemainderIdx( Long RemainderTenantId,
		long RemainderGelCacheId,
		Long RemainderInstId );

	/**
	 *	Internal use only.
	 */
	IGiKbGelPrefixLineObj updateGelPrefixLine( IGiKbGelPrefixLineObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteGelPrefixLine( IGiKbGelPrefixLineObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GelPrefixLine key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelPrefixLine key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelPrefixLine key attribute of the instance generating the id.
	 */
	void deleteGelPrefixLineByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GelPrefixLine key attribute of the instance generating the id.
	 */
	void deleteGelPrefixLineByTenantIdx( long TenantId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GelPrefixLine key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelPrefixLine key attribute of the instance generating the id.
	 */
	void deleteGelPrefixLineByGelCacheIdx( long TenantId,
		long GelCacheId );

	/**
	 *	Internal use only.
	 *
	 *	@param	ChainInstTenantId	The GelPrefixLine key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelPrefixLine key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelPrefixLine key attribute of the instance generating the id.
	 */
	void deleteGelPrefixLineByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	/**
	 *	Internal use only.
	 *
	 *	@param	RemainderTenantId	The GelPrefixLine key attribute of the instance generating the id.
	 *
	 *	@param	RemainderGelCacheId	The GelPrefixLine key attribute of the instance generating the id.
	 *
	 *	@param	RemainderInstId	The GelPrefixLine key attribute of the instance generating the id.
	 */
	void deleteGelPrefixLineByRemainderIdx( Long RemainderTenantId,
		long RemainderGelCacheId,
		Long RemainderInstId );
}
