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

public interface IGiKbGelSwitchLimbTableObj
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
	 *	Instantiate a new GelSwitchLimb instance.
	 *
	 *	@return	A new instance.
	 */
	IGiKbGelSwitchLimbObj newInstance();

	/**
	 *	Instantiate a new GelSwitchLimb edition of the specified GelSwitchLimb instance.
	 *
	 *	@return	A new edition.
	 */
	IGiKbGelSwitchLimbEditObj newEditInstance( IGiKbGelSwitchLimbObj orig );

	/**
	 *	Construct an appropriate subclass instance based on the specified class code.
	 *
	 *	@param	backingClassCode	The backing store class code used to identify the proposed instance class.
	 *
	 *	@return	IGiKbGelSwitchLimbObj instance, which may be a subclass of a GelSwitchLimb instance.
	 */
	IGiKbGelSwitchLimbObj constructByClassCode( int backingClassCode );

	/**
	 *	Internal use only.
	 */
	IGiKbGelSwitchLimbObj realiseGelSwitchLimb( IGiKbGelSwitchLimbObj Obj );

	/**
	 *	Internal use only.
	 */
	IGiKbGelSwitchLimbObj createGelSwitchLimb( IGiKbGelSwitchLimbObj Obj );

	/**
	 *	Read a GelSwitchLimb-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The GelSwitchLimb-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbGelSwitchLimbObj readGelSwitchLimb( IGiKbGelSwitchLimbPKey pkey );

	/**
	 *	Read a GelSwitchLimb-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The GelSwitchLimb-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbGelSwitchLimbObj readGelSwitchLimb( IGiKbGelSwitchLimbPKey pkey,
		boolean forceRead );

	/**
	 *	Read a GelSwitchLimb-derived instance by it's primary key.
	 *
	 *	@return	The GelSwitchLimb-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbGelSwitchLimbObj readGelSwitchLimb( long TenantId,
		long GelCacheId,
		long GelInstId,
		String LimbName );

	/**
	 *	Read a GelSwitchLimb-derived instance by it's primary key.
	 *
	 *	@return	The GelSwitchLimb-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbGelSwitchLimbObj readGelSwitchLimb( long TenantId,
		long GelCacheId,
		long GelInstId,
		String LimbName,
		boolean forceRead );

	IGiKbGelSwitchLimbObj readCachedGelSwitchLimb( IGiKbGelSwitchLimbPKey pkey );

	public void reallyDeepDisposeGelSwitchLimb( IGiKbGelSwitchLimbObj obj );

	void deepDisposeGelSwitchLimb( IGiKbGelSwitchLimbPKey pkey );

	/**
	 *	Internal use only.
	 */
	IGiKbGelSwitchLimbObj lockGelSwitchLimb( IGiKbGelSwitchLimbPKey pkey );

	/**
	 *	Return a sorted list of all the GelSwitchLimb-derived instances in the database.
	 *
	 *	@return	List of IGiKbGelSwitchLimbObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbGelSwitchLimbObj> readAllGelSwitchLimb();

	/**
	 *	Return a sorted map of all the GelSwitchLimb-derived instances in the database.
	 *
	 *	@return	List of IGiKbGelSwitchLimbObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbGelSwitchLimbObj> readAllGelSwitchLimb( boolean forceRead );

	List<IGiKbGelSwitchLimbObj> readCachedAllGelSwitchLimb();

	/**
	 *	Get the GiKbGelSwitchLimbObj instance for the primary key attributes.
	 *
	 *	@param	TenantId	The GelSwitchLimb key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelSwitchLimb key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelSwitchLimb key attribute of the instance generating the id.
	 *
	 *	@param	LimbName	The GelSwitchLimb key attribute of the instance generating the id.
	 *
	 *	@return	GiKbGelSwitchLimbObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbGelSwitchLimbObj readGelSwitchLimbByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId,
		String LimbName );

	/**
	 *	Get the GiKbGelSwitchLimbObj instance for the primary key attributes.
	 *
	 *	@param	TenantId	The GelSwitchLimb key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelSwitchLimb key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelSwitchLimb key attribute of the instance generating the id.
	 *
	 *	@param	LimbName	The GelSwitchLimb key attribute of the instance generating the id.
	 *
	 *	@return	GiKbGelSwitchLimbObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbGelSwitchLimbObj readGelSwitchLimbByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId,
		String LimbName,
		boolean forceRead );

	/**
	 *	Get the map of GiKbGelSwitchLimbObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The GelSwitchLimb key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGelSwitchLimbObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGelSwitchLimbObj> readGelSwitchLimbByTenantIdx( long TenantId );

	/**
	 *	Get the map of GiKbGelSwitchLimbObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The GelSwitchLimb key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGelSwitchLimbObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGelSwitchLimbObj> readGelSwitchLimbByTenantIdx( long TenantId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbGelSwitchLimbObj instances sorted by their primary keys for the duplicate SwitchIdx key.
	 *
	 *	@param	TenantId	The GelSwitchLimb key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelSwitchLimb key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelSwitchLimb key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGelSwitchLimbObj cached instances sorted by their primary keys for the duplicate SwitchIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGelSwitchLimbObj> readGelSwitchLimbBySwitchIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Get the map of GiKbGelSwitchLimbObj instances sorted by their primary keys for the duplicate SwitchIdx key.
	 *
	 *	@param	TenantId	The GelSwitchLimb key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelSwitchLimb key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelSwitchLimb key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGelSwitchLimbObj cached instances sorted by their primary keys for the duplicate SwitchIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGelSwitchLimbObj> readGelSwitchLimbBySwitchIdx( long TenantId,
		long GelCacheId,
		long GelInstId,
		boolean forceRead );

	IGiKbGelSwitchLimbObj readCachedGelSwitchLimbByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId,
		String LimbName );

	List<IGiKbGelSwitchLimbObj> readCachedGelSwitchLimbByTenantIdx( long TenantId );

	List<IGiKbGelSwitchLimbObj> readCachedGelSwitchLimbBySwitchIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	void deepDisposeGelSwitchLimbByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId,
		String LimbName );

	void deepDisposeGelSwitchLimbByTenantIdx( long TenantId );

	void deepDisposeGelSwitchLimbBySwitchIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Internal use only.
	 */
	IGiKbGelSwitchLimbObj updateGelSwitchLimb( IGiKbGelSwitchLimbObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteGelSwitchLimb( IGiKbGelSwitchLimbObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GelSwitchLimb key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelSwitchLimb key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelSwitchLimb key attribute of the instance generating the id.
	 *
	 *	@param	LimbName	The GelSwitchLimb key attribute of the instance generating the id.
	 */
	void deleteGelSwitchLimbByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId,
		String LimbName );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GelSwitchLimb key attribute of the instance generating the id.
	 */
	void deleteGelSwitchLimbByTenantIdx( long TenantId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GelSwitchLimb key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelSwitchLimb key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelSwitchLimb key attribute of the instance generating the id.
	 */
	void deleteGelSwitchLimbBySwitchIdx( long TenantId,
		long GelCacheId,
		long GelInstId );
}
