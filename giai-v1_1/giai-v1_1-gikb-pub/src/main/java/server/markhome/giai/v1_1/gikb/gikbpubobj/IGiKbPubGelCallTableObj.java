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

public interface IGiKbPubGelCallTableObj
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
	 *	Instantiate a new GelCall instance.
	 *
	 *	@return	A new instance.
	 */
	IGiKbPubGelCallObj newInstance();

	/**
	 *	Instantiate a new GelCall edition of the specified GelCall instance.
	 *
	 *	@return	A new edition.
	 */
	IGiKbPubGelCallEditObj newEditInstance( IGiKbPubGelCallObj orig );

	/**
	 *	Internal use only.
	 */
	IGiKbPubGelCallObj realiseGelCall( IGiKbPubGelCallObj Obj );

	/**
	 *	Internal use only.
	 */
	IGiKbPubGelCallObj createGelCall( IGiKbPubGelCallObj Obj );

	/**
	 *	Read a GelCall-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The GelCall-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbPubGelCallObj readGelCall( IGiKbPubGelCallPKey pkey );

	/**
	 *	Read a GelCall-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The GelCall-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbPubGelCallObj readGelCall( IGiKbPubGelCallPKey pkey,
		boolean forceRead );

	/**
	 *	Read a GelCall-derived instance by it's primary key.
	 *
	 *	@return	The GelCall-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbPubGelCallObj readGelCall( long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Read a GelCall-derived instance by it's primary key.
	 *
	 *	@return	The GelCall-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbPubGelCallObj readGelCall( long TenantId,
		long GelCacheId,
		long GelInstId,
		boolean forceRead );

	IGiKbPubGelCallObj readCachedGelCall( IGiKbPubGelCallPKey pkey );

	public void reallyDeepDisposeGelCall( IGiKbPubGelCallObj obj );

	void deepDisposeGelCall( IGiKbPubGelCallPKey pkey );

	/**
	 *	Internal use only.
	 */
	IGiKbPubGelCallObj lockGelCall( IGiKbPubGelCallPKey pkey );

	/**
	 *	Return a sorted list of all the GelCall-derived instances in the database.
	 *
	 *	@return	List of IGiKbPubGelCallObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbPubGelCallObj> readAllGelCall();

	/**
	 *	Return a sorted map of all the GelCall-derived instances in the database.
	 *
	 *	@return	List of IGiKbPubGelCallObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbPubGelCallObj> readAllGelCall( boolean forceRead );

	List<IGiKbPubGelCallObj> readCachedAllGelCall();

	/**
	 *	Get the GiKbPubGelInstructionObj instance for the primary key attributes.
	 *
	 *	@param	TenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@return	GiKbPubGelInstructionObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbPubGelCallObj readGelCallByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Get the GiKbPubGelInstructionObj instance for the primary key attributes.
	 *
	 *	@param	TenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@return	GiKbPubGelInstructionObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbPubGelCallObj readGelCallByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbPubGelInstructionObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelCallObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelCallObj> readGelCallByTenantIdx( long TenantId );

	/**
	 *	Get the map of GiKbPubGelCallObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelCallObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelCallObj> readGelCallByTenantIdx( long TenantId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbPubGelInstructionObj instances sorted by their primary keys for the duplicate GelCacheIdx key.
	 *
	 *	@param	TenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelCallObj cached instances sorted by their primary keys for the duplicate GelCacheIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelCallObj> readGelCallByGelCacheIdx( long TenantId,
		long GelCacheId );

	/**
	 *	Get the map of GiKbPubGelCallObj instances sorted by their primary keys for the duplicate GelCacheIdx key.
	 *
	 *	@param	TenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelCallObj cached instances sorted by their primary keys for the duplicate GelCacheIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelCallObj> readGelCallByGelCacheIdx( long TenantId,
		long GelCacheId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbPubGelInstructionObj instances sorted by their primary keys for the duplicate ChainIdx key.
	 *
	 *	@param	ChainInstTenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelCallObj cached instances sorted by their primary keys for the duplicate ChainIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelCallObj> readGelCallByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	/**
	 *	Get the map of GiKbPubGelCallObj instances sorted by their primary keys for the duplicate ChainIdx key.
	 *
	 *	@param	ChainInstTenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelCallObj cached instances sorted by their primary keys for the duplicate ChainIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelCallObj> readGelCallByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbPubGelCallObj instances sorted by their primary keys for the duplicate CacheIdx key.
	 *
	 *	@param	TenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelCallObj cached instances sorted by their primary keys for the duplicate CacheIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelCallObj> readGelCallByCacheIdx( long TenantId,
		long GelCacheId );

	/**
	 *	Get the map of GiKbPubGelCallObj instances sorted by their primary keys for the duplicate CacheIdx key.
	 *
	 *	@param	TenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelCallObj cached instances sorted by their primary keys for the duplicate CacheIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelCallObj> readGelCallByCacheIdx( long TenantId,
		long GelCacheId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbPubGelCallObj instances sorted by their primary keys for the duplicate SeqIdx key.
	 *
	 *	@param	SeqInstTenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	SeqInstGelCacheId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	SeqInstId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelCallObj cached instances sorted by their primary keys for the duplicate SeqIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelCallObj> readGelCallBySeqIdx( Long SeqInstTenantId,
		Long SeqInstGelCacheId,
		Long SeqInstId );

	/**
	 *	Get the map of GiKbPubGelCallObj instances sorted by their primary keys for the duplicate SeqIdx key.
	 *
	 *	@param	SeqInstTenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	SeqInstGelCacheId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	SeqInstId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelCallObj cached instances sorted by their primary keys for the duplicate SeqIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelCallObj> readGelCallBySeqIdx( Long SeqInstTenantId,
		Long SeqInstGelCacheId,
		Long SeqInstId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbPubGelCallObj instances sorted by their primary keys for the duplicate CallInstIdx key.
	 *
	 *	@param	CallInstTenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	CallInstGelCacheId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	CallInstId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelCallObj cached instances sorted by their primary keys for the duplicate CallInstIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelCallObj> readGelCallByCallInstIdx( Long CallInstTenantId,
		Long CallInstGelCacheId,
		Long CallInstId );

	/**
	 *	Get the map of GiKbPubGelCallObj instances sorted by their primary keys for the duplicate CallInstIdx key.
	 *
	 *	@param	CallInstTenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	CallInstGelCacheId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	CallInstId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelCallObj cached instances sorted by their primary keys for the duplicate CallInstIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelCallObj> readGelCallByCallInstIdx( Long CallInstTenantId,
		Long CallInstGelCacheId,
		Long CallInstId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbPubGelCallObj instances sorted by their primary keys for the duplicate PrevInstIdx key.
	 *
	 *	@param	PrevInstTenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	PrevInstGelCacheId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	PrevInstGelInstId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelCallObj cached instances sorted by their primary keys for the duplicate PrevInstIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelCallObj> readGelCallByPrevInstIdx( Long PrevInstTenantId,
		Long PrevInstGelCacheId,
		Long PrevInstGelInstId );

	/**
	 *	Get the map of GiKbPubGelCallObj instances sorted by their primary keys for the duplicate PrevInstIdx key.
	 *
	 *	@param	PrevInstTenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	PrevInstGelCacheId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	PrevInstGelInstId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelCallObj cached instances sorted by their primary keys for the duplicate PrevInstIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelCallObj> readGelCallByPrevInstIdx( Long PrevInstTenantId,
		Long PrevInstGelCacheId,
		Long PrevInstGelInstId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbPubGelCallObj instances sorted by their primary keys for the duplicate NextInstIdx key.
	 *
	 *	@param	NextInstTenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	NextInstGelCacheId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	NextInstGelInstId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelCallObj cached instances sorted by their primary keys for the duplicate NextInstIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelCallObj> readGelCallByNextInstIdx( Long NextInstTenantId,
		Long NextInstGelCacheId,
		Long NextInstGelInstId );

	/**
	 *	Get the map of GiKbPubGelCallObj instances sorted by their primary keys for the duplicate NextInstIdx key.
	 *
	 *	@param	NextInstTenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	NextInstGelCacheId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	NextInstGelInstId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelCallObj cached instances sorted by their primary keys for the duplicate NextInstIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelCallObj> readGelCallByNextInstIdx( Long NextInstTenantId,
		Long NextInstGelCacheId,
		Long NextInstGelInstId,
		boolean forceRead );

	IGiKbPubGelCallObj readCachedGelCallByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	List<IGiKbPubGelCallObj> readCachedGelCallByTenantIdx( long TenantId );

	List<IGiKbPubGelCallObj> readCachedGelCallByGelCacheIdx( long TenantId,
		long GelCacheId );

	List<IGiKbPubGelCallObj> readCachedGelCallByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	List<IGiKbPubGelCallObj> readCachedGelCallByCacheIdx( long TenantId,
		long GelCacheId );

	List<IGiKbPubGelCallObj> readCachedGelCallBySeqIdx( Long SeqInstTenantId,
		Long SeqInstGelCacheId,
		Long SeqInstId );

	List<IGiKbPubGelCallObj> readCachedGelCallByCallInstIdx( Long CallInstTenantId,
		Long CallInstGelCacheId,
		Long CallInstId );

	List<IGiKbPubGelCallObj> readCachedGelCallByPrevInstIdx( Long PrevInstTenantId,
		Long PrevInstGelCacheId,
		Long PrevInstGelInstId );

	List<IGiKbPubGelCallObj> readCachedGelCallByNextInstIdx( Long NextInstTenantId,
		Long NextInstGelCacheId,
		Long NextInstGelInstId );

	void deepDisposeGelCallByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	void deepDisposeGelCallByTenantIdx( long TenantId );

	void deepDisposeGelCallByGelCacheIdx( long TenantId,
		long GelCacheId );

	void deepDisposeGelCallByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	void deepDisposeGelCallByCacheIdx( long TenantId,
		long GelCacheId );

	void deepDisposeGelCallBySeqIdx( Long SeqInstTenantId,
		Long SeqInstGelCacheId,
		Long SeqInstId );

	void deepDisposeGelCallByCallInstIdx( Long CallInstTenantId,
		Long CallInstGelCacheId,
		Long CallInstId );

	void deepDisposeGelCallByPrevInstIdx( Long PrevInstTenantId,
		Long PrevInstGelCacheId,
		Long PrevInstGelInstId );

	void deepDisposeGelCallByNextInstIdx( Long NextInstTenantId,
		Long NextInstGelCacheId,
		Long NextInstGelInstId );

	/**
	 *	Internal use only.
	 */
	IGiKbPubGelCallObj updateGelCall( IGiKbPubGelCallObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteGelCall( IGiKbPubGelCallObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelCall key attribute of the instance generating the id.
	 */
	void deleteGelCallByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GelCall key attribute of the instance generating the id.
	 */
	void deleteGelCallByTenantIdx( long TenantId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelCall key attribute of the instance generating the id.
	 */
	void deleteGelCallByGelCacheIdx( long TenantId,
		long GelCacheId );

	/**
	 *	Internal use only.
	 *
	 *	@param	ChainInstTenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelCall key attribute of the instance generating the id.
	 */
	void deleteGelCallByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelCall key attribute of the instance generating the id.
	 */
	void deleteGelCallByCacheIdx( long TenantId,
		long GelCacheId );

	/**
	 *	Internal use only.
	 *
	 *	@param	SeqInstTenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	SeqInstGelCacheId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	SeqInstId	The GelCall key attribute of the instance generating the id.
	 */
	void deleteGelCallBySeqIdx( Long SeqInstTenantId,
		Long SeqInstGelCacheId,
		Long SeqInstId );

	/**
	 *	Internal use only.
	 *
	 *	@param	CallInstTenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	CallInstGelCacheId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	CallInstId	The GelCall key attribute of the instance generating the id.
	 */
	void deleteGelCallByCallInstIdx( Long CallInstTenantId,
		Long CallInstGelCacheId,
		Long CallInstId );

	/**
	 *	Internal use only.
	 *
	 *	@param	PrevInstTenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	PrevInstGelCacheId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	PrevInstGelInstId	The GelCall key attribute of the instance generating the id.
	 */
	void deleteGelCallByPrevInstIdx( Long PrevInstTenantId,
		Long PrevInstGelCacheId,
		Long PrevInstGelInstId );

	/**
	 *	Internal use only.
	 *
	 *	@param	NextInstTenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	NextInstGelCacheId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	NextInstGelInstId	The GelCall key attribute of the instance generating the id.
	 */
	void deleteGelCallByNextInstIdx( Long NextInstTenantId,
		Long NextInstGelCacheId,
		Long NextInstGelInstId );
}
