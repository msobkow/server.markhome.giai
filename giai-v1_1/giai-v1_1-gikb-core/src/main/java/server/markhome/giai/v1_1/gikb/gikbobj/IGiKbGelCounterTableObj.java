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

public interface IGiKbGelCounterTableObj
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
	 *	Instantiate a new GelCounter instance.
	 *
	 *	@return	A new instance.
	 */
	IGiKbGelCounterObj newInstance();

	/**
	 *	Instantiate a new GelCounter edition of the specified GelCounter instance.
	 *
	 *	@return	A new edition.
	 */
	IGiKbGelCounterEditObj newEditInstance( IGiKbGelCounterObj orig );

	/**
	 *	Internal use only.
	 */
	IGiKbGelCounterObj realiseGelCounter( IGiKbGelCounterObj Obj );

	/**
	 *	Internal use only.
	 */
	IGiKbGelCounterObj createGelCounter( IGiKbGelCounterObj Obj );

	/**
	 *	Read a GelCounter-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The GelCounter-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbGelCounterObj readGelCounter( IGiKbGelInstructionPKey pkey );

	/**
	 *	Read a GelCounter-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The GelCounter-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbGelCounterObj readGelCounter( IGiKbGelInstructionPKey pkey,
		boolean forceRead );

	/**
	 *	Read a GelCounter-derived instance by it's primary key.
	 *
	 *	@return	The GelCounter-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbGelCounterObj readGelCounter( long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Read a GelCounter-derived instance by it's primary key.
	 *
	 *	@return	The GelCounter-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbGelCounterObj readGelCounter( long TenantId,
		long GelCacheId,
		long GelInstId,
		boolean forceRead );

	IGiKbGelCounterObj readCachedGelCounter( IGiKbGelInstructionPKey pkey );

	public void reallyDeepDisposeGelCounter( IGiKbGelCounterObj obj );

	void deepDisposeGelCounter( IGiKbGelInstructionPKey pkey );

	/**
	 *	Internal use only.
	 */
	IGiKbGelCounterObj lockGelCounter( IGiKbGelInstructionPKey pkey );

	/**
	 *	Return a sorted list of all the GelCounter-derived instances in the database.
	 *
	 *	@return	List of IGiKbGelCounterObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbGelCounterObj> readAllGelCounter();

	/**
	 *	Return a sorted map of all the GelCounter-derived instances in the database.
	 *
	 *	@return	List of IGiKbGelCounterObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbGelCounterObj> readAllGelCounter( boolean forceRead );

	List<IGiKbGelCounterObj> readCachedAllGelCounter();

	/**
	 *	Get the GiKbGelInstructionObj instance for the primary key attributes.
	 *
	 *	@param	TenantId	The GelCounter key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelCounter key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelCounter key attribute of the instance generating the id.
	 *
	 *	@return	GiKbGelInstructionObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbGelCounterObj readGelCounterByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Get the GiKbGelInstructionObj instance for the primary key attributes.
	 *
	 *	@param	TenantId	The GelCounter key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelCounter key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelCounter key attribute of the instance generating the id.
	 *
	 *	@return	GiKbGelInstructionObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbGelCounterObj readGelCounterByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbGelInstructionObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The GelCounter key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGelCounterObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGelCounterObj> readGelCounterByTenantIdx( long TenantId );

	/**
	 *	Get the map of GiKbGelCounterObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The GelCounter key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGelCounterObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGelCounterObj> readGelCounterByTenantIdx( long TenantId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbGelInstructionObj instances sorted by their primary keys for the duplicate GelCacheIdx key.
	 *
	 *	@param	TenantId	The GelCounter key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelCounter key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGelCounterObj cached instances sorted by their primary keys for the duplicate GelCacheIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGelCounterObj> readGelCounterByGelCacheIdx( long TenantId,
		long GelCacheId );

	/**
	 *	Get the map of GiKbGelCounterObj instances sorted by their primary keys for the duplicate GelCacheIdx key.
	 *
	 *	@param	TenantId	The GelCounter key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelCounter key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGelCounterObj cached instances sorted by their primary keys for the duplicate GelCacheIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGelCounterObj> readGelCounterByGelCacheIdx( long TenantId,
		long GelCacheId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbGelInstructionObj instances sorted by their primary keys for the duplicate ChainIdx key.
	 *
	 *	@param	ChainInstTenantId	The GelCounter key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelCounter key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelCounter key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGelCounterObj cached instances sorted by their primary keys for the duplicate ChainIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGelCounterObj> readGelCounterByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	/**
	 *	Get the map of GiKbGelCounterObj instances sorted by their primary keys for the duplicate ChainIdx key.
	 *
	 *	@param	ChainInstTenantId	The GelCounter key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelCounter key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelCounter key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGelCounterObj cached instances sorted by their primary keys for the duplicate ChainIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGelCounterObj> readGelCounterByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId,
		boolean forceRead );

	IGiKbGelCounterObj readCachedGelCounterByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	List<IGiKbGelCounterObj> readCachedGelCounterByTenantIdx( long TenantId );

	List<IGiKbGelCounterObj> readCachedGelCounterByGelCacheIdx( long TenantId,
		long GelCacheId );

	List<IGiKbGelCounterObj> readCachedGelCounterByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	void deepDisposeGelCounterByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	void deepDisposeGelCounterByTenantIdx( long TenantId );

	void deepDisposeGelCounterByGelCacheIdx( long TenantId,
		long GelCacheId );

	void deepDisposeGelCounterByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	/**
	 *	Internal use only.
	 */
	IGiKbGelCounterObj updateGelCounter( IGiKbGelCounterObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteGelCounter( IGiKbGelCounterObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GelCounter key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelCounter key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelCounter key attribute of the instance generating the id.
	 */
	void deleteGelCounterByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GelCounter key attribute of the instance generating the id.
	 */
	void deleteGelCounterByTenantIdx( long TenantId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GelCounter key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelCounter key attribute of the instance generating the id.
	 */
	void deleteGelCounterByGelCacheIdx( long TenantId,
		long GelCacheId );

	/**
	 *	Internal use only.
	 *
	 *	@param	ChainInstTenantId	The GelCounter key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelCounter key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelCounter key attribute of the instance generating the id.
	 */
	void deleteGelCounterByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );
}
