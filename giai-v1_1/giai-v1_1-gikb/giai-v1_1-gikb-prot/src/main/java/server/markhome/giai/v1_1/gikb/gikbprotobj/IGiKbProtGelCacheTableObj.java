// Description: Java 25 Protected Table Object interface for GiKbProt.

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

package server.markhome.giai.v1_1.gikb.gikbprotobj;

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
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;

public interface IGiKbProtGelCacheTableObj
{
	public IGiKbProtSchemaObj getSchema();
	public void setSchema( IGiKbProtSchemaObj value );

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
	 *	Instantiate a new GelCache instance.
	 *
	 *	@return	A new instance.
	 */
	IGiKbProtGelCacheObj newInstance();

	/**
	 *	Instantiate a new GelCache edition of the specified GelCache instance.
	 *
	 *	@return	A new edition.
	 */
	IGiKbProtGelCacheEditObj newEditInstance( IGiKbProtGelCacheObj orig );

	/**
	 *	Construct an appropriate subclass instance based on the specified class code.
	 *
	 *	@param	backingClassCode	The backing store class code used to identify the proposed instance class.
	 *
	 *	@return	IGiKbProtGelCacheEditObj instance, which may be a subclass of a GelCache instance.
	 */
	IGiKbProtGelCacheObj constructByClassCode( int backingClassCode );

	/**
	 *	Internal use only.
	 */
	IGiKbProtGelCacheObj realiseGelCache( IGiKbProtGelCacheObj Obj );

	/**
	 *	Internal use only.
	 */
	IGiKbProtGelCacheObj createGelCache( IGiKbProtGelCacheObj Obj );

	/**
	 *	Read a GelCache-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The GelCache-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbProtGelCacheObj readGelCache( IGiKbProtGelCachePKey pkey );

	/**
	 *	Read a GelCache-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The GelCache-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbProtGelCacheObj readGelCache( IGiKbProtGelCachePKey pkey,
		boolean forceRead );

	/**
	 *	Read a GelCache-derived instance by it's primary key.
	 *
	 *	@return	The GelCache-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbProtGelCacheObj readGelCache( long TenantId,
		long GelCacheId );

	/**
	 *	Read a GelCache-derived instance by it's primary key.
	 *
	 *	@return	The GelCache-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbProtGelCacheObj readGelCache( long TenantId,
		long GelCacheId,
		boolean forceRead );

	IGiKbProtGelCacheObj readCachedGelCache( IGiKbProtGelCachePKey pkey );

	public void reallyDeepDisposeGelCache( IGiKbProtGelCacheObj obj );

	void deepDisposeGelCache( IGiKbProtGelCachePKey pkey );

	/**
	 *	Internal use only.
	 */
	IGiKbProtGelCacheObj lockGelCache( IGiKbProtGelCachePKey pkey );

	/**
	 *	Return a sorted list of all the GelCache-derived instances in the database.
	 *
	 *	@return	List of IGiKbProtGelCacheObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbProtGelCacheObj> readAllGelCache();

	/**
	 *	Return a sorted map of all the GelCache-derived instances in the database.
	 *
	 *	@return	List of IGiKbProtGelCacheObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbProtGelCacheObj> readAllGelCache( boolean forceRead );

	List<IGiKbProtGelCacheObj> readCachedAllGelCache();

	/**
	 *	Get the IGiKbProtGelCacheObj instance for the primary key attributes.
	 *
	 *	@param	TenantId	The GelCache key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelCache key attribute of the instance generating the id.
	 *
	 *	@return	IGiKbProtGelCacheObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbProtGelCacheObj readGelCacheByIdIdx( long TenantId,
		long GelCacheId );

	/**
	 *	Get the IGiKbProtGelCacheObj instance for the primary key attributes.
	 *
	 *	@param	TenantId	The GelCache key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelCache key attribute of the instance generating the id.
	 *
	 *	@return	IGiKbProtGelCacheObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbProtGelCacheObj readGelCacheByIdIdx( long TenantId,
		long GelCacheId,
		boolean forceRead );

	/**
	 *	Get the map of List<IGiKbProtGelCacheObj> instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The GelCache key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtGelCacheObj> cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGelCacheObj> readGelCacheByTenantIdx( long TenantId );

	/**
	 *	Get the map of List<IGiKbProtGelCacheObj> instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The GelCache key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtGelCacheObj> cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGelCacheObj> readGelCacheByTenantIdx( long TenantId,
		boolean forceRead );

	/**
	 *	Get the IGiKbProtGelCacheObj instance for the unique AltIdx key.
	 *
	 *	@param	TenantId	The GelCache key attribute of the instance generating the id.
	 *
	 *	@param	CacheName	The GelCache key attribute of the instance generating the id.
	 *
	 *	@return	IGiKbProtGelCacheObj cached instance for the unique AltIdx key, or
	 *		null if no such instance exists.
	 */
	IGiKbProtGelCacheObj readGelCacheByAltIdx(long TenantId,
		String CacheName );

	/**
	 *	Get the IGiKbProtGelCacheObj instance for the unique AltIdx key.
	 *
	 *	@param	TenantId	The GelCache key attribute of the instance generating the id.
	 *
	 *	@param	CacheName	The GelCache key attribute of the instance generating the id.
	 *
	 *	@return	IGiKbProtGelCacheObj refreshed instance for the unique AltIdx key, or
	 *		null if no such instance exists.
	 */
	IGiKbProtGelCacheObj readGelCacheByAltIdx(long TenantId,
		String CacheName,
		boolean forceRead );

	IGiKbProtGelCacheObj readCachedGelCacheByIdIdx( long TenantId,
		long GelCacheId );

	List<List<IGiKbProtGelCacheObj>> readCachedGelCacheByTenantIdx( long TenantId );

	IGiKbProtGelCacheObj readCachedGelCacheByAltIdx( long TenantId,
		String CacheName );

	void deepDisposeGelCacheByIdIdx( long TenantId,
		long GelCacheId );

	void deepDisposeGelCacheByTenantIdx( long TenantId );

	void deepDisposeGelCacheByAltIdx( long TenantId,
		String CacheName );

	/**
	 *	Internal use only.
	 */
	IGiKbProtGelCacheObj updateGelCache( IGiKbProtGelCacheObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteGelCache( IGiKbProtGelCacheObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GelCache key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelCache key attribute of the instance generating the id.
	 */
	void deleteGelCacheByIdIdx( long TenantId,
		long GelCacheId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GelCache key attribute of the instance generating the id.
	 */
	void deleteGelCacheByTenantIdx( long TenantId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GelCache key attribute of the instance generating the id.
	 *
	 *	@param	CacheName	The GelCache key attribute of the instance generating the id.
	 */
	void deleteGelCacheByAltIdx(long TenantId,
		String CacheName );
}
