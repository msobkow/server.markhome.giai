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

public interface IGiKbPubGelModifierTableObj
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
	 *	Instantiate a new GelModifier instance.
	 *
	 *	@return	A new instance.
	 */
	IGiKbPubGelModifierObj newInstance();

	/**
	 *	Instantiate a new GelModifier edition of the specified GelModifier instance.
	 *
	 *	@return	A new edition.
	 */
	IGiKbPubGelModifierEditObj newEditInstance( IGiKbPubGelModifierObj orig );

	/**
	 *	Internal use only.
	 */
	IGiKbPubGelModifierObj realiseGelModifier( IGiKbPubGelModifierObj Obj );

	/**
	 *	Internal use only.
	 */
	IGiKbPubGelModifierObj createGelModifier( IGiKbPubGelModifierObj Obj );

	/**
	 *	Read a GelModifier-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The GelModifier-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbPubGelModifierObj readGelModifier( IGiKbPubGelModifierPKey pkey );

	/**
	 *	Read a GelModifier-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The GelModifier-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbPubGelModifierObj readGelModifier( IGiKbPubGelModifierPKey pkey,
		boolean forceRead );

	/**
	 *	Read a GelModifier-derived instance by it's primary key.
	 *
	 *	@return	The GelModifier-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbPubGelModifierObj readGelModifier( long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Read a GelModifier-derived instance by it's primary key.
	 *
	 *	@return	The GelModifier-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbPubGelModifierObj readGelModifier( long TenantId,
		long GelCacheId,
		long GelInstId,
		boolean forceRead );

	IGiKbPubGelModifierObj readCachedGelModifier( IGiKbPubGelModifierPKey pkey );

	public void reallyDeepDisposeGelModifier( IGiKbPubGelModifierObj obj );

	void deepDisposeGelModifier( IGiKbPubGelModifierPKey pkey );

	/**
	 *	Internal use only.
	 */
	IGiKbPubGelModifierObj lockGelModifier( IGiKbPubGelModifierPKey pkey );

	/**
	 *	Return a sorted list of all the GelModifier-derived instances in the database.
	 *
	 *	@return	List of IGiKbPubGelModifierObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbPubGelModifierObj> readAllGelModifier();

	/**
	 *	Return a sorted map of all the GelModifier-derived instances in the database.
	 *
	 *	@return	List of IGiKbPubGelModifierObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbPubGelModifierObj> readAllGelModifier( boolean forceRead );

	List<IGiKbPubGelModifierObj> readCachedAllGelModifier();

	/**
	 *	Get the GiKbPubGelInstructionObj instance for the primary key attributes.
	 *
	 *	@param	TenantId	The GelModifier key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelModifier key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelModifier key attribute of the instance generating the id.
	 *
	 *	@return	GiKbPubGelInstructionObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbPubGelModifierObj readGelModifierByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Get the GiKbPubGelInstructionObj instance for the primary key attributes.
	 *
	 *	@param	TenantId	The GelModifier key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelModifier key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelModifier key attribute of the instance generating the id.
	 *
	 *	@return	GiKbPubGelInstructionObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbPubGelModifierObj readGelModifierByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbPubGelInstructionObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The GelModifier key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelModifierObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelModifierObj> readGelModifierByTenantIdx( long TenantId );

	/**
	 *	Get the map of GiKbPubGelModifierObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The GelModifier key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelModifierObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelModifierObj> readGelModifierByTenantIdx( long TenantId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbPubGelInstructionObj instances sorted by their primary keys for the duplicate GelCacheIdx key.
	 *
	 *	@param	TenantId	The GelModifier key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelModifier key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelModifierObj cached instances sorted by their primary keys for the duplicate GelCacheIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelModifierObj> readGelModifierByGelCacheIdx( long TenantId,
		long GelCacheId );

	/**
	 *	Get the map of GiKbPubGelModifierObj instances sorted by their primary keys for the duplicate GelCacheIdx key.
	 *
	 *	@param	TenantId	The GelModifier key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelModifier key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelModifierObj cached instances sorted by their primary keys for the duplicate GelCacheIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelModifierObj> readGelModifierByGelCacheIdx( long TenantId,
		long GelCacheId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbPubGelInstructionObj instances sorted by their primary keys for the duplicate ChainIdx key.
	 *
	 *	@param	ChainInstTenantId	The GelModifier key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelModifier key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelModifier key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelModifierObj cached instances sorted by their primary keys for the duplicate ChainIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelModifierObj> readGelModifierByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	/**
	 *	Get the map of GiKbPubGelModifierObj instances sorted by their primary keys for the duplicate ChainIdx key.
	 *
	 *	@param	ChainInstTenantId	The GelModifier key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelModifier key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelModifier key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelModifierObj cached instances sorted by their primary keys for the duplicate ChainIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelModifierObj> readGelModifierByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbPubGelModifierObj instances sorted by their primary keys for the duplicate RemainderIdx key.
	 *
	 *	@param	RemainderTenantId	The GelModifier key attribute of the instance generating the id.
	 *
	 *	@param	RemainderGelCacheId	The GelModifier key attribute of the instance generating the id.
	 *
	 *	@param	RemainderInstId	The GelModifier key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelModifierObj cached instances sorted by their primary keys for the duplicate RemainderIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelModifierObj> readGelModifierByRemainderIdx( Long RemainderTenantId,
		long RemainderGelCacheId,
		Long RemainderInstId );

	/**
	 *	Get the map of GiKbPubGelModifierObj instances sorted by their primary keys for the duplicate RemainderIdx key.
	 *
	 *	@param	RemainderTenantId	The GelModifier key attribute of the instance generating the id.
	 *
	 *	@param	RemainderGelCacheId	The GelModifier key attribute of the instance generating the id.
	 *
	 *	@param	RemainderInstId	The GelModifier key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelModifierObj cached instances sorted by their primary keys for the duplicate RemainderIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelModifierObj> readGelModifierByRemainderIdx( Long RemainderTenantId,
		long RemainderGelCacheId,
		Long RemainderInstId,
		boolean forceRead );

	IGiKbPubGelModifierObj readCachedGelModifierByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	List<IGiKbPubGelModifierObj> readCachedGelModifierByTenantIdx( long TenantId );

	List<IGiKbPubGelModifierObj> readCachedGelModifierByGelCacheIdx( long TenantId,
		long GelCacheId );

	List<IGiKbPubGelModifierObj> readCachedGelModifierByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	List<IGiKbPubGelModifierObj> readCachedGelModifierByRemainderIdx( Long RemainderTenantId,
		long RemainderGelCacheId,
		Long RemainderInstId );

	void deepDisposeGelModifierByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	void deepDisposeGelModifierByTenantIdx( long TenantId );

	void deepDisposeGelModifierByGelCacheIdx( long TenantId,
		long GelCacheId );

	void deepDisposeGelModifierByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	void deepDisposeGelModifierByRemainderIdx( Long RemainderTenantId,
		long RemainderGelCacheId,
		Long RemainderInstId );

	/**
	 *	Internal use only.
	 */
	IGiKbPubGelModifierObj updateGelModifier( IGiKbPubGelModifierObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteGelModifier( IGiKbPubGelModifierObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GelModifier key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelModifier key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelModifier key attribute of the instance generating the id.
	 */
	void deleteGelModifierByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GelModifier key attribute of the instance generating the id.
	 */
	void deleteGelModifierByTenantIdx( long TenantId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GelModifier key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelModifier key attribute of the instance generating the id.
	 */
	void deleteGelModifierByGelCacheIdx( long TenantId,
		long GelCacheId );

	/**
	 *	Internal use only.
	 *
	 *	@param	ChainInstTenantId	The GelModifier key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelModifier key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelModifier key attribute of the instance generating the id.
	 */
	void deleteGelModifierByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	/**
	 *	Internal use only.
	 *
	 *	@param	RemainderTenantId	The GelModifier key attribute of the instance generating the id.
	 *
	 *	@param	RemainderGelCacheId	The GelModifier key attribute of the instance generating the id.
	 *
	 *	@param	RemainderInstId	The GelModifier key attribute of the instance generating the id.
	 */
	void deleteGelModifierByRemainderIdx( Long RemainderTenantId,
		long RemainderGelCacheId,
		Long RemainderInstId );
}
