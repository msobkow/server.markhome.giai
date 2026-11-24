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

public interface IGiKbProtSecAppTableObj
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
	 *	Instantiate a new SecApp instance.
	 *
	 *	@return	A new instance.
	 */
	IGiKbProtSecAppObj newInstance();

	/**
	 *	Instantiate a new SecApp edition of the specified SecApp instance.
	 *
	 *	@return	A new edition.
	 */
	IGiKbProtSecAppEditObj newEditInstance( IGiKbProtSecAppObj orig );

	/**
	 *	Construct an appropriate subclass instance based on the specified class code.
	 *
	 *	@param	backingClassCode	The backing store class code used to identify the proposed instance class.
	 *
	 *	@return	IGiKbProtSecAppEditObj instance, which may be a subclass of a SecApp instance.
	 */
	IGiKbProtSecAppObj constructByClassCode( int backingClassCode );

	/**
	 *	Internal use only.
	 */
	IGiKbProtSecAppObj realiseSecApp( IGiKbProtSecAppObj Obj );

	/**
	 *	Internal use only.
	 */
	IGiKbProtSecAppObj createSecApp( IGiKbProtSecAppObj Obj );

	/**
	 *	Read a SecApp-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The SecApp-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbProtSecAppObj readSecApp( IGiKbProtSecAppPKey pkey );

	/**
	 *	Read a SecApp-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The SecApp-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbProtSecAppObj readSecApp( IGiKbProtSecAppPKey pkey,
		boolean forceRead );

	/**
	 *	Read a SecApp-derived instance by it's primary key.
	 *
	 *	@return	The SecApp-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbProtSecAppObj readSecApp( long ClusterId,
		int SecAppId );

	/**
	 *	Read a SecApp-derived instance by it's primary key.
	 *
	 *	@return	The SecApp-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbProtSecAppObj readSecApp( long ClusterId,
		int SecAppId,
		boolean forceRead );

	IGiKbProtSecAppObj readCachedSecApp( IGiKbProtSecAppPKey pkey );

	public void reallyDeepDisposeSecApp( IGiKbProtSecAppObj obj );

	void deepDisposeSecApp( IGiKbProtSecAppPKey pkey );

	/**
	 *	Internal use only.
	 */
	IGiKbProtSecAppObj lockSecApp( IGiKbProtSecAppPKey pkey );

	/**
	 *	Return a sorted list of all the SecApp-derived instances in the database.
	 *
	 *	@return	List of IGiKbProtSecAppObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbProtSecAppObj> readAllSecApp();

	/**
	 *	Return a sorted map of all the SecApp-derived instances in the database.
	 *
	 *	@return	List of IGiKbProtSecAppObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbProtSecAppObj> readAllSecApp( boolean forceRead );

	List<IGiKbProtSecAppObj> readCachedAllSecApp();

	/**
	 *	Get the IGiKbProtSecAppObj instance for the primary key attributes.
	 *
	 *	@param	ClusterId	The SecApp key attribute of the instance generating the id.
	 *
	 *	@param	SecAppId	The SecApp key attribute of the instance generating the id.
	 *
	 *	@return	IGiKbProtSecAppObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbProtSecAppObj readSecAppByIdIdx( long ClusterId,
		int SecAppId );

	/**
	 *	Get the IGiKbProtSecAppObj instance for the primary key attributes.
	 *
	 *	@param	ClusterId	The SecApp key attribute of the instance generating the id.
	 *
	 *	@param	SecAppId	The SecApp key attribute of the instance generating the id.
	 *
	 *	@return	IGiKbProtSecAppObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbProtSecAppObj readSecAppByIdIdx( long ClusterId,
		int SecAppId,
		boolean forceRead );

	/**
	 *	Get the map of List<IGiKbProtSecAppObj> instances sorted by their primary keys for the duplicate ClusterIdx key.
	 *
	 *	@param	ClusterId	The SecApp key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtSecAppObj> cached instances sorted by their primary keys for the duplicate ClusterIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtSecAppObj> readSecAppByClusterIdx( long ClusterId );

	/**
	 *	Get the map of List<IGiKbProtSecAppObj> instances sorted by their primary keys for the duplicate ClusterIdx key.
	 *
	 *	@param	ClusterId	The SecApp key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtSecAppObj> cached instances sorted by their primary keys for the duplicate ClusterIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtSecAppObj> readSecAppByClusterIdx( long ClusterId,
		boolean forceRead );

	/**
	 *	Get the IGiKbProtSecAppObj instance for the unique UJEEMountIdx key.
	 *
	 *	@param	ClusterId	The SecApp key attribute of the instance generating the id.
	 *
	 *	@param	JEEMountName	The SecApp key attribute of the instance generating the id.
	 *
	 *	@return	IGiKbProtSecAppObj cached instance for the unique UJEEMountIdx key, or
	 *		null if no such instance exists.
	 */
	IGiKbProtSecAppObj readSecAppByUJEEMountIdx(long ClusterId,
		String JEEMountName );

	/**
	 *	Get the IGiKbProtSecAppObj instance for the unique UJEEMountIdx key.
	 *
	 *	@param	ClusterId	The SecApp key attribute of the instance generating the id.
	 *
	 *	@param	JEEMountName	The SecApp key attribute of the instance generating the id.
	 *
	 *	@return	IGiKbProtSecAppObj refreshed instance for the unique UJEEMountIdx key, or
	 *		null if no such instance exists.
	 */
	IGiKbProtSecAppObj readSecAppByUJEEMountIdx(long ClusterId,
		String JEEMountName,
		boolean forceRead );

	IGiKbProtSecAppObj readCachedSecAppByIdIdx( long ClusterId,
		int SecAppId );

	List<List<IGiKbProtSecAppObj>> readCachedSecAppByClusterIdx( long ClusterId );

	IGiKbProtSecAppObj readCachedSecAppByUJEEMountIdx( long ClusterId,
		String JEEMountName );

	void deepDisposeSecAppByIdIdx( long ClusterId,
		int SecAppId );

	void deepDisposeSecAppByClusterIdx( long ClusterId );

	void deepDisposeSecAppByUJEEMountIdx( long ClusterId,
		String JEEMountName );

	/**
	 *	Internal use only.
	 */
	IGiKbProtSecAppObj updateSecApp( IGiKbProtSecAppObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteSecApp( IGiKbProtSecAppObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	ClusterId	The SecApp key attribute of the instance generating the id.
	 *
	 *	@param	SecAppId	The SecApp key attribute of the instance generating the id.
	 */
	void deleteSecAppByIdIdx( long ClusterId,
		int SecAppId );

	/**
	 *	Internal use only.
	 *
	 *	@param	ClusterId	The SecApp key attribute of the instance generating the id.
	 */
	void deleteSecAppByClusterIdx( long ClusterId );

	/**
	 *	Internal use only.
	 *
	 *	@param	ClusterId	The SecApp key attribute of the instance generating the id.
	 *
	 *	@param	JEEMountName	The SecApp key attribute of the instance generating the id.
	 */
	void deleteSecAppByUJEEMountIdx(long ClusterId,
		String JEEMountName );
}
