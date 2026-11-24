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

public interface IGiKbProtGelSwitchTableObj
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
	 *	Instantiate a new GelSwitch instance.
	 *
	 *	@return	A new instance.
	 */
	IGiKbProtGelSwitchObj newInstance();

	/**
	 *	Instantiate a new GelSwitch edition of the specified GelSwitch instance.
	 *
	 *	@return	A new edition.
	 */
	IGiKbProtGelSwitchEditObj newEditInstance( IGiKbProtGelSwitchObj orig );

	/**
	 *	Internal use only.
	 */
	IGiKbProtGelSwitchObj realiseGelSwitch( IGiKbProtGelSwitchObj Obj );

	/**
	 *	Internal use only.
	 */
	IGiKbProtGelSwitchObj createGelSwitch( IGiKbProtGelSwitchObj Obj );

	/**
	 *	Read a GelSwitch-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The GelSwitch-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbProtGelSwitchObj readGelSwitch( IGiKbProtGelSwitchPKey pkey );

	/**
	 *	Read a GelSwitch-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The GelSwitch-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbProtGelSwitchObj readGelSwitch( IGiKbProtGelSwitchPKey pkey,
		boolean forceRead );

	/**
	 *	Read a GelSwitch-derived instance by it's primary key.
	 *
	 *	@return	The GelSwitch-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbProtGelSwitchObj readGelSwitch( long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Read a GelSwitch-derived instance by it's primary key.
	 *
	 *	@return	The GelSwitch-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbProtGelSwitchObj readGelSwitch( long TenantId,
		long GelCacheId,
		long GelInstId,
		boolean forceRead );

	IGiKbProtGelSwitchObj readCachedGelSwitch( IGiKbProtGelSwitchPKey pkey );

	public void reallyDeepDisposeGelSwitch( IGiKbProtGelSwitchObj obj );

	void deepDisposeGelSwitch( IGiKbProtGelSwitchPKey pkey );

	/**
	 *	Internal use only.
	 */
	IGiKbProtGelSwitchObj lockGelSwitch( IGiKbProtGelSwitchPKey pkey );

	/**
	 *	Return a sorted list of all the GelSwitch-derived instances in the database.
	 *
	 *	@return	List of IGiKbProtGelSwitchObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbProtGelSwitchObj> readAllGelSwitch();

	/**
	 *	Return a sorted map of all the GelSwitch-derived instances in the database.
	 *
	 *	@return	List of IGiKbProtGelSwitchObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbProtGelSwitchObj> readAllGelSwitch( boolean forceRead );

	List<IGiKbProtGelSwitchObj> readCachedAllGelSwitch();

	/**
	 *	Get the IGiKbProtGelInstructionObj instance for the primary key attributes.
	 *
	 *	@param	TenantId	The GelSwitch key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelSwitch key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelSwitch key attribute of the instance generating the id.
	 *
	 *	@return	IGiKbProtGelInstructionObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbProtGelSwitchObj readGelSwitchByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Get the IGiKbProtGelInstructionObj instance for the primary key attributes.
	 *
	 *	@param	TenantId	The GelSwitch key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelSwitch key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelSwitch key attribute of the instance generating the id.
	 *
	 *	@return	IGiKbProtGelInstructionObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbProtGelSwitchObj readGelSwitchByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId,
		boolean forceRead );

	/**
	 *	Get the map of IGiKbProtGelSwitchObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The GelSwitch key attribute of the instance generating the id.
	 *
	 *	@return	List of IGiKbProtGelSwitchObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGelSwitchObj> readGelSwitchByTenantIdx( long TenantId );

	/**
	 *	Get the map of IGiKbProtGelSwitchObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The GelSwitch key attribute of the instance generating the id.
	 *
	 *	@return	List of IGiKbProtGelSwitchObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGelSwitchObj> readGelSwitchByTenantIdx( long TenantId,
		boolean forceRead );

	/**
	 *	Get the map of IGiKbProtGelSwitchObj instances sorted by their primary keys for the duplicate GelCacheIdx key.
	 *
	 *	@param	TenantId	The GelSwitch key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelSwitch key attribute of the instance generating the id.
	 *
	 *	@return	List of IGiKbProtGelSwitchObj cached instances sorted by their primary keys for the duplicate GelCacheIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGelSwitchObj> readGelSwitchByGelCacheIdx( long TenantId,
		long GelCacheId );

	/**
	 *	Get the map of IGiKbProtGelSwitchObj instances sorted by their primary keys for the duplicate GelCacheIdx key.
	 *
	 *	@param	TenantId	The GelSwitch key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelSwitch key attribute of the instance generating the id.
	 *
	 *	@return	List of IGiKbProtGelSwitchObj cached instances sorted by their primary keys for the duplicate GelCacheIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGelSwitchObj> readGelSwitchByGelCacheIdx( long TenantId,
		long GelCacheId,
		boolean forceRead );

	/**
	 *	Get the map of IGiKbProtGelSwitchObj instances sorted by their primary keys for the duplicate ChainIdx key.
	 *
	 *	@param	ChainInstTenantId	The GelSwitch key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelSwitch key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelSwitch key attribute of the instance generating the id.
	 *
	 *	@return	List of IGiKbProtGelSwitchObj cached instances sorted by their primary keys for the duplicate ChainIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGelSwitchObj> readGelSwitchByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	/**
	 *	Get the map of IGiKbProtGelSwitchObj instances sorted by their primary keys for the duplicate ChainIdx key.
	 *
	 *	@param	ChainInstTenantId	The GelSwitch key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelSwitch key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelSwitch key attribute of the instance generating the id.
	 *
	 *	@return	List of IGiKbProtGelSwitchObj cached instances sorted by their primary keys for the duplicate ChainIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGelSwitchObj> readGelSwitchByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId,
		boolean forceRead );

	IGiKbProtGelInstructionObj readCachedGelSwitchByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	List<List<IGiKbProtGelInstructionObj>> readCachedGelSwitchByTenantIdx( long TenantId );

	List<List<IGiKbProtGelInstructionObj>> readCachedGelSwitchByGelCacheIdx( long TenantId,
		long GelCacheId );

	List<List<IGiKbProtGelInstructionObj>> readCachedGelSwitchByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	void deepDisposeGelSwitchByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	void deepDisposeGelSwitchByTenantIdx( long TenantId );

	void deepDisposeGelSwitchByGelCacheIdx( long TenantId,
		long GelCacheId );

	void deepDisposeGelSwitchByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	/**
	 *	Internal use only.
	 */
	IGiKbProtGelSwitchObj updateGelSwitch( IGiKbProtGelSwitchObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteGelSwitch( IGiKbProtGelSwitchObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GelSwitch key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelSwitch key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelSwitch key attribute of the instance generating the id.
	 */
	void deleteGelSwitchByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GelSwitch key attribute of the instance generating the id.
	 */
	void deleteGelSwitchByTenantIdx( long TenantId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GelSwitch key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelSwitch key attribute of the instance generating the id.
	 */
	void deleteGelSwitchByGelCacheIdx( long TenantId,
		long GelCacheId );

	/**
	 *	Internal use only.
	 *
	 *	@param	ChainInstTenantId	The GelSwitch key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelSwitch key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelSwitch key attribute of the instance generating the id.
	 */
	void deleteGelSwitchByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );
}
