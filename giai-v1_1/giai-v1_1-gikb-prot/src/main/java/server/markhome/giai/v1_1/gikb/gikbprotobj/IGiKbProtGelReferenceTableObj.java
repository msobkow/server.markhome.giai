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

public interface IGiKbProtGelReferenceTableObj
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
	 *	Instantiate a new GelReference instance.
	 *
	 *	@return	A new instance.
	 */
	IGiKbProtGelReferenceObj newInstance();

	/**
	 *	Instantiate a new GelReference edition of the specified GelReference instance.
	 *
	 *	@return	A new edition.
	 */
	IGiKbProtGelReferenceEditObj newEditInstance( IGiKbProtGelReferenceObj orig );

	/**
	 *	Internal use only.
	 */
	IGiKbProtGelReferenceObj realiseGelReference( IGiKbProtGelReferenceObj Obj );

	/**
	 *	Internal use only.
	 */
	IGiKbProtGelReferenceObj createGelReference( IGiKbProtGelReferenceObj Obj );

	/**
	 *	Read a GelReference-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The GelReference-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbProtGelReferenceObj readGelReference( IGiKbProtGelReferencePKey pkey );

	/**
	 *	Read a GelReference-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The GelReference-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbProtGelReferenceObj readGelReference( IGiKbProtGelReferencePKey pkey,
		boolean forceRead );

	/**
	 *	Read a GelReference-derived instance by it's primary key.
	 *
	 *	@return	The GelReference-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbProtGelReferenceObj readGelReference( long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Read a GelReference-derived instance by it's primary key.
	 *
	 *	@return	The GelReference-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbProtGelReferenceObj readGelReference( long TenantId,
		long GelCacheId,
		long GelInstId,
		boolean forceRead );

	IGiKbProtGelReferenceObj readCachedGelReference( IGiKbProtGelReferencePKey pkey );

	public void reallyDeepDisposeGelReference( IGiKbProtGelReferenceObj obj );

	void deepDisposeGelReference( IGiKbProtGelReferencePKey pkey );

	/**
	 *	Internal use only.
	 */
	IGiKbProtGelReferenceObj lockGelReference( IGiKbProtGelReferencePKey pkey );

	/**
	 *	Return a sorted list of all the GelReference-derived instances in the database.
	 *
	 *	@return	List of IGiKbProtGelReferenceObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbProtGelReferenceObj> readAllGelReference();

	/**
	 *	Return a sorted map of all the GelReference-derived instances in the database.
	 *
	 *	@return	List of IGiKbProtGelReferenceObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbProtGelReferenceObj> readAllGelReference( boolean forceRead );

	List<IGiKbProtGelReferenceObj> readCachedAllGelReference();

	/**
	 *	Get the IGiKbProtGelInstructionObj instance for the primary key attributes.
	 *
	 *	@param	TenantId	The GelReference key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelReference key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelReference key attribute of the instance generating the id.
	 *
	 *	@return	IGiKbProtGelInstructionObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbProtGelReferenceObj readGelReferenceByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Get the IGiKbProtGelInstructionObj instance for the primary key attributes.
	 *
	 *	@param	TenantId	The GelReference key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelReference key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelReference key attribute of the instance generating the id.
	 *
	 *	@return	IGiKbProtGelInstructionObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbProtGelReferenceObj readGelReferenceByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId,
		boolean forceRead );

	/**
	 *	Get the map of IGiKbProtGelReferenceObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The GelReference key attribute of the instance generating the id.
	 *
	 *	@return	List of IGiKbProtGelReferenceObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGelReferenceObj> readGelReferenceByTenantIdx( long TenantId );

	/**
	 *	Get the map of IGiKbProtGelReferenceObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The GelReference key attribute of the instance generating the id.
	 *
	 *	@return	List of IGiKbProtGelReferenceObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGelReferenceObj> readGelReferenceByTenantIdx( long TenantId,
		boolean forceRead );

	/**
	 *	Get the map of IGiKbProtGelReferenceObj instances sorted by their primary keys for the duplicate GelCacheIdx key.
	 *
	 *	@param	TenantId	The GelReference key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelReference key attribute of the instance generating the id.
	 *
	 *	@return	List of IGiKbProtGelReferenceObj cached instances sorted by their primary keys for the duplicate GelCacheIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGelReferenceObj> readGelReferenceByGelCacheIdx( long TenantId,
		long GelCacheId );

	/**
	 *	Get the map of IGiKbProtGelReferenceObj instances sorted by their primary keys for the duplicate GelCacheIdx key.
	 *
	 *	@param	TenantId	The GelReference key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelReference key attribute of the instance generating the id.
	 *
	 *	@return	List of IGiKbProtGelReferenceObj cached instances sorted by their primary keys for the duplicate GelCacheIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGelReferenceObj> readGelReferenceByGelCacheIdx( long TenantId,
		long GelCacheId,
		boolean forceRead );

	/**
	 *	Get the map of IGiKbProtGelReferenceObj instances sorted by their primary keys for the duplicate ChainIdx key.
	 *
	 *	@param	ChainInstTenantId	The GelReference key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelReference key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelReference key attribute of the instance generating the id.
	 *
	 *	@return	List of IGiKbProtGelReferenceObj cached instances sorted by their primary keys for the duplicate ChainIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGelReferenceObj> readGelReferenceByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	/**
	 *	Get the map of IGiKbProtGelReferenceObj instances sorted by their primary keys for the duplicate ChainIdx key.
	 *
	 *	@param	ChainInstTenantId	The GelReference key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelReference key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelReference key attribute of the instance generating the id.
	 *
	 *	@return	List of IGiKbProtGelReferenceObj cached instances sorted by their primary keys for the duplicate ChainIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGelReferenceObj> readGelReferenceByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId,
		boolean forceRead );

	/**
	 *	Get the map of List<IGiKbProtGelReferenceObj> instances sorted by their primary keys for the duplicate RemainderIdx key.
	 *
	 *	@param	RemainderTenantId	The GelReference key attribute of the instance generating the id.
	 *
	 *	@param	RemainderGelCacheId	The GelReference key attribute of the instance generating the id.
	 *
	 *	@param	RemainderInstId	The GelReference key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtGelReferenceObj> cached instances sorted by their primary keys for the duplicate RemainderIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGelReferenceObj> readGelReferenceByRemainderIdx( Long RemainderTenantId,
		long RemainderGelCacheId,
		Long RemainderInstId );

	/**
	 *	Get the map of List<IGiKbProtGelReferenceObj> instances sorted by their primary keys for the duplicate RemainderIdx key.
	 *
	 *	@param	RemainderTenantId	The GelReference key attribute of the instance generating the id.
	 *
	 *	@param	RemainderGelCacheId	The GelReference key attribute of the instance generating the id.
	 *
	 *	@param	RemainderInstId	The GelReference key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtGelReferenceObj> cached instances sorted by their primary keys for the duplicate RemainderIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGelReferenceObj> readGelReferenceByRemainderIdx( Long RemainderTenantId,
		long RemainderGelCacheId,
		Long RemainderInstId,
		boolean forceRead );

	IGiKbProtGelInstructionObj readCachedGelReferenceByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	List<List<IGiKbProtGelInstructionObj>> readCachedGelReferenceByTenantIdx( long TenantId );

	List<List<IGiKbProtGelInstructionObj>> readCachedGelReferenceByGelCacheIdx( long TenantId,
		long GelCacheId );

	List<List<IGiKbProtGelInstructionObj>> readCachedGelReferenceByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	List<List<IGiKbProtGelReferenceObj>> readCachedGelReferenceByRemainderIdx( Long RemainderTenantId,
		long RemainderGelCacheId,
		Long RemainderInstId );

	void deepDisposeGelReferenceByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	void deepDisposeGelReferenceByTenantIdx( long TenantId );

	void deepDisposeGelReferenceByGelCacheIdx( long TenantId,
		long GelCacheId );

	void deepDisposeGelReferenceByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	void deepDisposeGelReferenceByRemainderIdx( Long RemainderTenantId,
		long RemainderGelCacheId,
		Long RemainderInstId );

	/**
	 *	Internal use only.
	 */
	IGiKbProtGelReferenceObj updateGelReference( IGiKbProtGelReferenceObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteGelReference( IGiKbProtGelReferenceObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GelReference key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelReference key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelReference key attribute of the instance generating the id.
	 */
	void deleteGelReferenceByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GelReference key attribute of the instance generating the id.
	 */
	void deleteGelReferenceByTenantIdx( long TenantId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GelReference key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelReference key attribute of the instance generating the id.
	 */
	void deleteGelReferenceByGelCacheIdx( long TenantId,
		long GelCacheId );

	/**
	 *	Internal use only.
	 *
	 *	@param	ChainInstTenantId	The GelReference key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelReference key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelReference key attribute of the instance generating the id.
	 */
	void deleteGelReferenceByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	/**
	 *	Internal use only.
	 *
	 *	@param	RemainderTenantId	The GelReference key attribute of the instance generating the id.
	 *
	 *	@param	RemainderGelCacheId	The GelReference key attribute of the instance generating the id.
	 *
	 *	@param	RemainderInstId	The GelReference key attribute of the instance generating the id.
	 */
	void deleteGelReferenceByRemainderIdx( Long RemainderTenantId,
		long RemainderGelCacheId,
		Long RemainderInstId );
}
