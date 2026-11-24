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

public interface IGiKbGelInstructionTableObj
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
	 *	Instantiate a new GelInstruction instance.
	 *
	 *	@return	A new instance.
	 */
	IGiKbGelInstructionObj newInstance();

	/**
	 *	Instantiate a new GelInstruction edition of the specified GelInstruction instance.
	 *
	 *	@return	A new edition.
	 */
	IGiKbGelInstructionEditObj newEditInstance( IGiKbGelInstructionObj orig );

	/**
	 *	Construct an appropriate subclass instance based on the specified class code.
	 *
	 *	@param	backingClassCode	The backing store class code used to identify the proposed instance class.
	 *
	 *	@return	IGiKbGelInstructionObj instance, which may be a subclass of a GelInstruction instance.
	 */
	IGiKbGelInstructionObj constructByClassCode( int backingClassCode );

	/**
	 *	Internal use only.
	 */
	IGiKbGelInstructionObj realiseGelInstruction( IGiKbGelInstructionObj Obj );

	/**
	 *	Internal use only.
	 */
	IGiKbGelInstructionObj createGelInstruction( IGiKbGelInstructionObj Obj );

	/**
	 *	Read a GelInstruction-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The GelInstruction-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbGelInstructionObj readGelInstruction( IGiKbGelInstructionPKey pkey );

	/**
	 *	Read a GelInstruction-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The GelInstruction-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbGelInstructionObj readGelInstruction( IGiKbGelInstructionPKey pkey,
		boolean forceRead );

	/**
	 *	Read a GelInstruction-derived instance by it's primary key.
	 *
	 *	@return	The GelInstruction-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbGelInstructionObj readGelInstruction( long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Read a GelInstruction-derived instance by it's primary key.
	 *
	 *	@return	The GelInstruction-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbGelInstructionObj readGelInstruction( long TenantId,
		long GelCacheId,
		long GelInstId,
		boolean forceRead );

	IGiKbGelInstructionObj readCachedGelInstruction( IGiKbGelInstructionPKey pkey );

	public void reallyDeepDisposeGelInstruction( IGiKbGelInstructionObj obj );

	void deepDisposeGelInstruction( IGiKbGelInstructionPKey pkey );

	/**
	 *	Internal use only.
	 */
	IGiKbGelInstructionObj lockGelInstruction( IGiKbGelInstructionPKey pkey );

	/**
	 *	Return a sorted list of all the GelInstruction-derived instances in the database.
	 *
	 *	@return	List of IGiKbGelInstructionObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbGelInstructionObj> readAllGelInstruction();

	/**
	 *	Return a sorted map of all the GelInstruction-derived instances in the database.
	 *
	 *	@return	List of IGiKbGelInstructionObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbGelInstructionObj> readAllGelInstruction( boolean forceRead );

	List<IGiKbGelInstructionObj> readCachedAllGelInstruction();

	/**
	 *	Get the GiKbGelInstructionObj instance for the primary key attributes.
	 *
	 *	@param	TenantId	The GelInstruction key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelInstruction key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelInstruction key attribute of the instance generating the id.
	 *
	 *	@return	GiKbGelInstructionObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbGelInstructionObj readGelInstructionByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Get the GiKbGelInstructionObj instance for the primary key attributes.
	 *
	 *	@param	TenantId	The GelInstruction key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelInstruction key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelInstruction key attribute of the instance generating the id.
	 *
	 *	@return	GiKbGelInstructionObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbGelInstructionObj readGelInstructionByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbGelInstructionObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The GelInstruction key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGelInstructionObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGelInstructionObj> readGelInstructionByTenantIdx( long TenantId );

	/**
	 *	Get the map of GiKbGelInstructionObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The GelInstruction key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGelInstructionObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGelInstructionObj> readGelInstructionByTenantIdx( long TenantId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbGelInstructionObj instances sorted by their primary keys for the duplicate GelCacheIdx key.
	 *
	 *	@param	TenantId	The GelInstruction key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelInstruction key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGelInstructionObj cached instances sorted by their primary keys for the duplicate GelCacheIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGelInstructionObj> readGelInstructionByGelCacheIdx( long TenantId,
		long GelCacheId );

	/**
	 *	Get the map of GiKbGelInstructionObj instances sorted by their primary keys for the duplicate GelCacheIdx key.
	 *
	 *	@param	TenantId	The GelInstruction key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelInstruction key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGelInstructionObj cached instances sorted by their primary keys for the duplicate GelCacheIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGelInstructionObj> readGelInstructionByGelCacheIdx( long TenantId,
		long GelCacheId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbGelInstructionObj instances sorted by their primary keys for the duplicate ChainIdx key.
	 *
	 *	@param	ChainInstTenantId	The GelInstruction key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelInstruction key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelInstruction key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGelInstructionObj cached instances sorted by their primary keys for the duplicate ChainIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGelInstructionObj> readGelInstructionByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	/**
	 *	Get the map of GiKbGelInstructionObj instances sorted by their primary keys for the duplicate ChainIdx key.
	 *
	 *	@param	ChainInstTenantId	The GelInstruction key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelInstruction key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelInstruction key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGelInstructionObj cached instances sorted by their primary keys for the duplicate ChainIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGelInstructionObj> readGelInstructionByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId,
		boolean forceRead );

	IGiKbGelInstructionObj readCachedGelInstructionByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	List<IGiKbGelInstructionObj> readCachedGelInstructionByTenantIdx( long TenantId );

	List<IGiKbGelInstructionObj> readCachedGelInstructionByGelCacheIdx( long TenantId,
		long GelCacheId );

	List<IGiKbGelInstructionObj> readCachedGelInstructionByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	void deepDisposeGelInstructionByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	void deepDisposeGelInstructionByTenantIdx( long TenantId );

	void deepDisposeGelInstructionByGelCacheIdx( long TenantId,
		long GelCacheId );

	void deepDisposeGelInstructionByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	/**
	 *	Internal use only.
	 */
	IGiKbGelInstructionObj updateGelInstruction( IGiKbGelInstructionObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteGelInstruction( IGiKbGelInstructionObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GelInstruction key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelInstruction key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelInstruction key attribute of the instance generating the id.
	 */
	void deleteGelInstructionByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GelInstruction key attribute of the instance generating the id.
	 */
	void deleteGelInstructionByTenantIdx( long TenantId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GelInstruction key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelInstruction key attribute of the instance generating the id.
	 */
	void deleteGelInstructionByGelCacheIdx( long TenantId,
		long GelCacheId );

	/**
	 *	Internal use only.
	 *
	 *	@param	ChainInstTenantId	The GelInstruction key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelInstruction key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelInstruction key attribute of the instance generating the id.
	 */
	void deleteGelInstructionByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );
}
