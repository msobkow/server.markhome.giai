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

public interface IGiKbPubGelSequenceTableObj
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
	 *	Instantiate a new GelSequence instance.
	 *
	 *	@return	A new instance.
	 */
	IGiKbPubGelSequenceObj newInstance();

	/**
	 *	Instantiate a new GelSequence edition of the specified GelSequence instance.
	 *
	 *	@return	A new edition.
	 */
	IGiKbPubGelSequenceEditObj newEditInstance( IGiKbPubGelSequenceObj orig );

	/**
	 *	Internal use only.
	 */
	IGiKbPubGelSequenceObj realiseGelSequence( IGiKbPubGelSequenceObj Obj );

	/**
	 *	Internal use only.
	 */
	IGiKbPubGelSequenceObj createGelSequence( IGiKbPubGelSequenceObj Obj );

	/**
	 *	Read a GelSequence-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The GelSequence-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbPubGelSequenceObj readGelSequence( IGiKbPubGelSequencePKey pkey );

	/**
	 *	Read a GelSequence-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The GelSequence-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbPubGelSequenceObj readGelSequence( IGiKbPubGelSequencePKey pkey,
		boolean forceRead );

	/**
	 *	Read a GelSequence-derived instance by it's primary key.
	 *
	 *	@return	The GelSequence-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbPubGelSequenceObj readGelSequence( long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Read a GelSequence-derived instance by it's primary key.
	 *
	 *	@return	The GelSequence-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbPubGelSequenceObj readGelSequence( long TenantId,
		long GelCacheId,
		long GelInstId,
		boolean forceRead );

	IGiKbPubGelSequenceObj readCachedGelSequence( IGiKbPubGelSequencePKey pkey );

	public void reallyDeepDisposeGelSequence( IGiKbPubGelSequenceObj obj );

	void deepDisposeGelSequence( IGiKbPubGelSequencePKey pkey );

	/**
	 *	Internal use only.
	 */
	IGiKbPubGelSequenceObj lockGelSequence( IGiKbPubGelSequencePKey pkey );

	/**
	 *	Return a sorted list of all the GelSequence-derived instances in the database.
	 *
	 *	@return	List of IGiKbPubGelSequenceObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbPubGelSequenceObj> readAllGelSequence();

	/**
	 *	Return a sorted map of all the GelSequence-derived instances in the database.
	 *
	 *	@return	List of IGiKbPubGelSequenceObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbPubGelSequenceObj> readAllGelSequence( boolean forceRead );

	List<IGiKbPubGelSequenceObj> readCachedAllGelSequence();

	/**
	 *	Get the GiKbPubGelInstructionObj instance for the primary key attributes.
	 *
	 *	@param	TenantId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@return	GiKbPubGelInstructionObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbPubGelSequenceObj readGelSequenceByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Get the GiKbPubGelInstructionObj instance for the primary key attributes.
	 *
	 *	@param	TenantId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@return	GiKbPubGelInstructionObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbPubGelSequenceObj readGelSequenceByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbPubGelInstructionObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelSequenceObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelSequenceObj> readGelSequenceByTenantIdx( long TenantId );

	/**
	 *	Get the map of GiKbPubGelSequenceObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelSequenceObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelSequenceObj> readGelSequenceByTenantIdx( long TenantId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbPubGelInstructionObj instances sorted by their primary keys for the duplicate GelCacheIdx key.
	 *
	 *	@param	TenantId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelSequenceObj cached instances sorted by their primary keys for the duplicate GelCacheIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelSequenceObj> readGelSequenceByGelCacheIdx( long TenantId,
		long GelCacheId );

	/**
	 *	Get the map of GiKbPubGelSequenceObj instances sorted by their primary keys for the duplicate GelCacheIdx key.
	 *
	 *	@param	TenantId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelSequenceObj cached instances sorted by their primary keys for the duplicate GelCacheIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelSequenceObj> readGelSequenceByGelCacheIdx( long TenantId,
		long GelCacheId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbPubGelInstructionObj instances sorted by their primary keys for the duplicate ChainIdx key.
	 *
	 *	@param	ChainInstTenantId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelSequenceObj cached instances sorted by their primary keys for the duplicate ChainIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelSequenceObj> readGelSequenceByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	/**
	 *	Get the map of GiKbPubGelSequenceObj instances sorted by their primary keys for the duplicate ChainIdx key.
	 *
	 *	@param	ChainInstTenantId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelSequenceObj cached instances sorted by their primary keys for the duplicate ChainIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelSequenceObj> readGelSequenceByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbPubGelSequenceObj instances sorted by their primary keys for the duplicate FirstInstIdx key.
	 *
	 *	@param	FirstInstTenantId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@param	FirstInstGelCacheId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@param	FirstInstId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelSequenceObj cached instances sorted by their primary keys for the duplicate FirstInstIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelSequenceObj> readGelSequenceByFirstInstIdx( Long FirstInstTenantId,
		Long FirstInstGelCacheId,
		Long FirstInstId );

	/**
	 *	Get the map of GiKbPubGelSequenceObj instances sorted by their primary keys for the duplicate FirstInstIdx key.
	 *
	 *	@param	FirstInstTenantId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@param	FirstInstGelCacheId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@param	FirstInstId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelSequenceObj cached instances sorted by their primary keys for the duplicate FirstInstIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelSequenceObj> readGelSequenceByFirstInstIdx( Long FirstInstTenantId,
		Long FirstInstGelCacheId,
		Long FirstInstId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbPubGelSequenceObj instances sorted by their primary keys for the duplicate LastInstIdx key.
	 *
	 *	@param	LastInstTenantId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@param	LastInstGelCacheId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@param	LastInstId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelSequenceObj cached instances sorted by their primary keys for the duplicate LastInstIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelSequenceObj> readGelSequenceByLastInstIdx( Long LastInstTenantId,
		Long LastInstGelCacheId,
		Long LastInstId );

	/**
	 *	Get the map of GiKbPubGelSequenceObj instances sorted by their primary keys for the duplicate LastInstIdx key.
	 *
	 *	@param	LastInstTenantId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@param	LastInstGelCacheId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@param	LastInstId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelSequenceObj cached instances sorted by their primary keys for the duplicate LastInstIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelSequenceObj> readGelSequenceByLastInstIdx( Long LastInstTenantId,
		Long LastInstGelCacheId,
		Long LastInstId,
		boolean forceRead );

	IGiKbPubGelSequenceObj readCachedGelSequenceByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	List<IGiKbPubGelSequenceObj> readCachedGelSequenceByTenantIdx( long TenantId );

	List<IGiKbPubGelSequenceObj> readCachedGelSequenceByGelCacheIdx( long TenantId,
		long GelCacheId );

	List<IGiKbPubGelSequenceObj> readCachedGelSequenceByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	List<IGiKbPubGelSequenceObj> readCachedGelSequenceByFirstInstIdx( Long FirstInstTenantId,
		Long FirstInstGelCacheId,
		Long FirstInstId );

	List<IGiKbPubGelSequenceObj> readCachedGelSequenceByLastInstIdx( Long LastInstTenantId,
		Long LastInstGelCacheId,
		Long LastInstId );

	void deepDisposeGelSequenceByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	void deepDisposeGelSequenceByTenantIdx( long TenantId );

	void deepDisposeGelSequenceByGelCacheIdx( long TenantId,
		long GelCacheId );

	void deepDisposeGelSequenceByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	void deepDisposeGelSequenceByFirstInstIdx( Long FirstInstTenantId,
		Long FirstInstGelCacheId,
		Long FirstInstId );

	void deepDisposeGelSequenceByLastInstIdx( Long LastInstTenantId,
		Long LastInstGelCacheId,
		Long LastInstId );

	/**
	 *	Internal use only.
	 */
	IGiKbPubGelSequenceObj updateGelSequence( IGiKbPubGelSequenceObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteGelSequence( IGiKbPubGelSequenceObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelSequence key attribute of the instance generating the id.
	 */
	void deleteGelSequenceByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GelSequence key attribute of the instance generating the id.
	 */
	void deleteGelSequenceByTenantIdx( long TenantId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelSequence key attribute of the instance generating the id.
	 */
	void deleteGelSequenceByGelCacheIdx( long TenantId,
		long GelCacheId );

	/**
	 *	Internal use only.
	 *
	 *	@param	ChainInstTenantId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelSequence key attribute of the instance generating the id.
	 */
	void deleteGelSequenceByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	/**
	 *	Internal use only.
	 *
	 *	@param	FirstInstTenantId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@param	FirstInstGelCacheId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@param	FirstInstId	The GelSequence key attribute of the instance generating the id.
	 */
	void deleteGelSequenceByFirstInstIdx( Long FirstInstTenantId,
		Long FirstInstGelCacheId,
		Long FirstInstId );

	/**
	 *	Internal use only.
	 *
	 *	@param	LastInstTenantId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@param	LastInstGelCacheId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@param	LastInstId	The GelSequence key attribute of the instance generating the id.
	 */
	void deleteGelSequenceByLastInstIdx( Long LastInstTenantId,
		Long LastInstGelCacheId,
		Long LastInstId );
}
