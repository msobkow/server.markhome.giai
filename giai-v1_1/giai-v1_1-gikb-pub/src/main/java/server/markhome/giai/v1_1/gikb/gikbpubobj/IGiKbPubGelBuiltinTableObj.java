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

public interface IGiKbPubGelBuiltinTableObj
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
	 *	Instantiate a new GelBuiltin instance.
	 *
	 *	@return	A new instance.
	 */
	IGiKbPubGelBuiltinObj newInstance();

	/**
	 *	Instantiate a new GelBuiltin edition of the specified GelBuiltin instance.
	 *
	 *	@return	A new edition.
	 */
	IGiKbPubGelBuiltinEditObj newEditInstance( IGiKbPubGelBuiltinObj orig );

	/**
	 *	Internal use only.
	 */
	IGiKbPubGelBuiltinObj realiseGelBuiltin( IGiKbPubGelBuiltinObj Obj );

	/**
	 *	Internal use only.
	 */
	IGiKbPubGelBuiltinObj createGelBuiltin( IGiKbPubGelBuiltinObj Obj );

	/**
	 *	Read a GelBuiltin-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The GelBuiltin-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbPubGelBuiltinObj readGelBuiltin( IGiKbPubGelBuiltinPKey pkey );

	/**
	 *	Read a GelBuiltin-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The GelBuiltin-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbPubGelBuiltinObj readGelBuiltin( IGiKbPubGelBuiltinPKey pkey,
		boolean forceRead );

	/**
	 *	Read a GelBuiltin-derived instance by it's primary key.
	 *
	 *	@return	The GelBuiltin-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbPubGelBuiltinObj readGelBuiltin( long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Read a GelBuiltin-derived instance by it's primary key.
	 *
	 *	@return	The GelBuiltin-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbPubGelBuiltinObj readGelBuiltin( long TenantId,
		long GelCacheId,
		long GelInstId,
		boolean forceRead );

	IGiKbPubGelBuiltinObj readCachedGelBuiltin( IGiKbPubGelBuiltinPKey pkey );

	public void reallyDeepDisposeGelBuiltin( IGiKbPubGelBuiltinObj obj );

	void deepDisposeGelBuiltin( IGiKbPubGelBuiltinPKey pkey );

	/**
	 *	Internal use only.
	 */
	IGiKbPubGelBuiltinObj lockGelBuiltin( IGiKbPubGelBuiltinPKey pkey );

	/**
	 *	Return a sorted list of all the GelBuiltin-derived instances in the database.
	 *
	 *	@return	List of IGiKbPubGelBuiltinObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbPubGelBuiltinObj> readAllGelBuiltin();

	/**
	 *	Return a sorted map of all the GelBuiltin-derived instances in the database.
	 *
	 *	@return	List of IGiKbPubGelBuiltinObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbPubGelBuiltinObj> readAllGelBuiltin( boolean forceRead );

	List<IGiKbPubGelBuiltinObj> readCachedAllGelBuiltin();

	/**
	 *	Get the GiKbPubGelInstructionObj instance for the primary key attributes.
	 *
	 *	@param	TenantId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@return	GiKbPubGelInstructionObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbPubGelBuiltinObj readGelBuiltinByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Get the GiKbPubGelInstructionObj instance for the primary key attributes.
	 *
	 *	@param	TenantId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@return	GiKbPubGelInstructionObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbPubGelBuiltinObj readGelBuiltinByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbPubGelInstructionObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelBuiltinObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelBuiltinObj> readGelBuiltinByTenantIdx( long TenantId );

	/**
	 *	Get the map of GiKbPubGelBuiltinObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelBuiltinObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelBuiltinObj> readGelBuiltinByTenantIdx( long TenantId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbPubGelInstructionObj instances sorted by their primary keys for the duplicate GelCacheIdx key.
	 *
	 *	@param	TenantId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelBuiltinObj cached instances sorted by their primary keys for the duplicate GelCacheIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelBuiltinObj> readGelBuiltinByGelCacheIdx( long TenantId,
		long GelCacheId );

	/**
	 *	Get the map of GiKbPubGelBuiltinObj instances sorted by their primary keys for the duplicate GelCacheIdx key.
	 *
	 *	@param	TenantId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelBuiltinObj cached instances sorted by their primary keys for the duplicate GelCacheIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelBuiltinObj> readGelBuiltinByGelCacheIdx( long TenantId,
		long GelCacheId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbPubGelInstructionObj instances sorted by their primary keys for the duplicate ChainIdx key.
	 *
	 *	@param	ChainInstTenantId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelBuiltinObj cached instances sorted by their primary keys for the duplicate ChainIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelBuiltinObj> readGelBuiltinByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	/**
	 *	Get the map of GiKbPubGelBuiltinObj instances sorted by their primary keys for the duplicate ChainIdx key.
	 *
	 *	@param	ChainInstTenantId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelBuiltinObj cached instances sorted by their primary keys for the duplicate ChainIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelBuiltinObj> readGelBuiltinByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId,
		boolean forceRead );

	IGiKbPubGelBuiltinObj readCachedGelBuiltinByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	List<IGiKbPubGelBuiltinObj> readCachedGelBuiltinByTenantIdx( long TenantId );

	List<IGiKbPubGelBuiltinObj> readCachedGelBuiltinByGelCacheIdx( long TenantId,
		long GelCacheId );

	List<IGiKbPubGelBuiltinObj> readCachedGelBuiltinByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	void deepDisposeGelBuiltinByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	void deepDisposeGelBuiltinByTenantIdx( long TenantId );

	void deepDisposeGelBuiltinByGelCacheIdx( long TenantId,
		long GelCacheId );

	void deepDisposeGelBuiltinByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	/**
	 *	Internal use only.
	 */
	IGiKbPubGelBuiltinObj updateGelBuiltin( IGiKbPubGelBuiltinObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteGelBuiltin( IGiKbPubGelBuiltinObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelBuiltin key attribute of the instance generating the id.
	 */
	void deleteGelBuiltinByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GelBuiltin key attribute of the instance generating the id.
	 */
	void deleteGelBuiltinByTenantIdx( long TenantId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelBuiltin key attribute of the instance generating the id.
	 */
	void deleteGelBuiltinByGelCacheIdx( long TenantId,
		long GelCacheId );

	/**
	 *	Internal use only.
	 *
	 *	@param	ChainInstTenantId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelBuiltin key attribute of the instance generating the id.
	 */
	void deleteGelBuiltinByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );
}
