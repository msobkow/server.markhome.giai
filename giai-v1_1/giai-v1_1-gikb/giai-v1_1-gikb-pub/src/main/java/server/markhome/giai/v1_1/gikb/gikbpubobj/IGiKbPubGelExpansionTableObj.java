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

public interface IGiKbPubGelExpansionTableObj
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
	 *	Instantiate a new GelExpansion instance.
	 *
	 *	@return	A new instance.
	 */
	IGiKbPubGelExpansionObj newInstance();

	/**
	 *	Instantiate a new GelExpansion edition of the specified GelExpansion instance.
	 *
	 *	@return	A new edition.
	 */
	IGiKbPubGelExpansionEditObj newEditInstance( IGiKbPubGelExpansionObj orig );

	/**
	 *	Internal use only.
	 */
	IGiKbPubGelExpansionObj realiseGelExpansion( IGiKbPubGelExpansionObj Obj );

	/**
	 *	Internal use only.
	 */
	IGiKbPubGelExpansionObj createGelExpansion( IGiKbPubGelExpansionObj Obj );

	/**
	 *	Read a GelExpansion-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The GelExpansion-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbPubGelExpansionObj readGelExpansion( IGiKbPubGelExpansionPKey pkey );

	/**
	 *	Read a GelExpansion-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The GelExpansion-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbPubGelExpansionObj readGelExpansion( IGiKbPubGelExpansionPKey pkey,
		boolean forceRead );

	/**
	 *	Read a GelExpansion-derived instance by it's primary key.
	 *
	 *	@return	The GelExpansion-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbPubGelExpansionObj readGelExpansion( long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Read a GelExpansion-derived instance by it's primary key.
	 *
	 *	@return	The GelExpansion-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbPubGelExpansionObj readGelExpansion( long TenantId,
		long GelCacheId,
		long GelInstId,
		boolean forceRead );

	IGiKbPubGelExpansionObj readCachedGelExpansion( IGiKbPubGelExpansionPKey pkey );

	public void reallyDeepDisposeGelExpansion( IGiKbPubGelExpansionObj obj );

	void deepDisposeGelExpansion( IGiKbPubGelExpansionPKey pkey );

	/**
	 *	Internal use only.
	 */
	IGiKbPubGelExpansionObj lockGelExpansion( IGiKbPubGelExpansionPKey pkey );

	/**
	 *	Return a sorted list of all the GelExpansion-derived instances in the database.
	 *
	 *	@return	List of IGiKbPubGelExpansionObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbPubGelExpansionObj> readAllGelExpansion();

	/**
	 *	Return a sorted map of all the GelExpansion-derived instances in the database.
	 *
	 *	@return	List of IGiKbPubGelExpansionObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbPubGelExpansionObj> readAllGelExpansion( boolean forceRead );

	List<IGiKbPubGelExpansionObj> readCachedAllGelExpansion();

	/**
	 *	Get the GiKbPubGelInstructionObj instance for the primary key attributes.
	 *
	 *	@param	TenantId	The GelExpansion key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelExpansion key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelExpansion key attribute of the instance generating the id.
	 *
	 *	@return	GiKbPubGelInstructionObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbPubGelExpansionObj readGelExpansionByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Get the GiKbPubGelInstructionObj instance for the primary key attributes.
	 *
	 *	@param	TenantId	The GelExpansion key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelExpansion key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelExpansion key attribute of the instance generating the id.
	 *
	 *	@return	GiKbPubGelInstructionObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbPubGelExpansionObj readGelExpansionByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbPubGelInstructionObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The GelExpansion key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelExpansionObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelExpansionObj> readGelExpansionByTenantIdx( long TenantId );

	/**
	 *	Get the map of GiKbPubGelExpansionObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The GelExpansion key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelExpansionObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelExpansionObj> readGelExpansionByTenantIdx( long TenantId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbPubGelInstructionObj instances sorted by their primary keys for the duplicate GelCacheIdx key.
	 *
	 *	@param	TenantId	The GelExpansion key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelExpansion key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelExpansionObj cached instances sorted by their primary keys for the duplicate GelCacheIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelExpansionObj> readGelExpansionByGelCacheIdx( long TenantId,
		long GelCacheId );

	/**
	 *	Get the map of GiKbPubGelExpansionObj instances sorted by their primary keys for the duplicate GelCacheIdx key.
	 *
	 *	@param	TenantId	The GelExpansion key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelExpansion key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelExpansionObj cached instances sorted by their primary keys for the duplicate GelCacheIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelExpansionObj> readGelExpansionByGelCacheIdx( long TenantId,
		long GelCacheId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbPubGelInstructionObj instances sorted by their primary keys for the duplicate ChainIdx key.
	 *
	 *	@param	ChainInstTenantId	The GelExpansion key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelExpansion key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelExpansion key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelExpansionObj cached instances sorted by their primary keys for the duplicate ChainIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelExpansionObj> readGelExpansionByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	/**
	 *	Get the map of GiKbPubGelExpansionObj instances sorted by their primary keys for the duplicate ChainIdx key.
	 *
	 *	@param	ChainInstTenantId	The GelExpansion key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelExpansion key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelExpansion key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelExpansionObj cached instances sorted by their primary keys for the duplicate ChainIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelExpansionObj> readGelExpansionByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId,
		boolean forceRead );

	IGiKbPubGelExpansionObj readCachedGelExpansionByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	List<IGiKbPubGelExpansionObj> readCachedGelExpansionByTenantIdx( long TenantId );

	List<IGiKbPubGelExpansionObj> readCachedGelExpansionByGelCacheIdx( long TenantId,
		long GelCacheId );

	List<IGiKbPubGelExpansionObj> readCachedGelExpansionByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	void deepDisposeGelExpansionByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	void deepDisposeGelExpansionByTenantIdx( long TenantId );

	void deepDisposeGelExpansionByGelCacheIdx( long TenantId,
		long GelCacheId );

	void deepDisposeGelExpansionByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	/**
	 *	Internal use only.
	 */
	IGiKbPubGelExpansionObj updateGelExpansion( IGiKbPubGelExpansionObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteGelExpansion( IGiKbPubGelExpansionObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GelExpansion key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelExpansion key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelExpansion key attribute of the instance generating the id.
	 */
	void deleteGelExpansionByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GelExpansion key attribute of the instance generating the id.
	 */
	void deleteGelExpansionByTenantIdx( long TenantId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GelExpansion key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelExpansion key attribute of the instance generating the id.
	 */
	void deleteGelExpansionByGelCacheIdx( long TenantId,
		long GelCacheId );

	/**
	 *	Internal use only.
	 *
	 *	@param	ChainInstTenantId	The GelExpansion key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelExpansion key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelExpansion key attribute of the instance generating the id.
	 */
	void deleteGelExpansionByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );
}
