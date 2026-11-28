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

public interface IGiKbProtSysClusterTableObj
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
	 *	Instantiate a new SysCluster instance.
	 *
	 *	@return	A new instance.
	 */
	IGiKbProtSysClusterObj newInstance();

	/**
	 *	Instantiate a new SysCluster edition of the specified SysCluster instance.
	 *
	 *	@return	A new edition.
	 */
	IGiKbProtSysClusterEditObj newEditInstance( IGiKbProtSysClusterObj orig );

	/**
	 *	Construct an appropriate subclass instance based on the specified class code.
	 *
	 *	@param	backingClassCode	The backing store class code used to identify the proposed instance class.
	 *
	 *	@return	IGiKbProtSysClusterEditObj instance, which may be a subclass of a SysCluster instance.
	 */
	IGiKbProtSysClusterObj constructByClassCode( int backingClassCode );

	/**
	 *	Internal use only.
	 */
	IGiKbProtSysClusterObj realiseSysCluster( IGiKbProtSysClusterObj Obj );

	/**
	 *	Internal use only.
	 */
	IGiKbProtSysClusterObj createSysCluster( IGiKbProtSysClusterObj Obj );

	/**
	 *	Read a SysCluster-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The SysCluster-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbProtSysClusterObj readSysCluster( Integer pkey );

	/**
	 *	Read a SysCluster-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The SysCluster-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbProtSysClusterObj readSysCluster( Integer pkey,
		boolean forceRead );

	IGiKbProtSysClusterObj readCachedSysCluster( Integer pkey );

	public void reallyDeepDisposeSysCluster( IGiKbProtSysClusterObj obj );

	void deepDisposeSysCluster( Integer pkey );

	/**
	 *	Internal use only.
	 */
	IGiKbProtSysClusterObj lockSysCluster( Integer pkey );

	/**
	 *	Return a sorted list of all the SysCluster-derived instances in the database.
	 *
	 *	@return	List of IGiKbProtSysClusterObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbProtSysClusterObj> readAllSysCluster();

	/**
	 *	Return a sorted map of all the SysCluster-derived instances in the database.
	 *
	 *	@return	List of IGiKbProtSysClusterObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbProtSysClusterObj> readAllSysCluster( boolean forceRead );

	List<IGiKbProtSysClusterObj> readCachedAllSysCluster();

	/**
	 *	Get the IGiKbProtSysClusterObj instance for the primary key attributes.
	 *
	 *	@param	SingletonId	The SysCluster key attribute of the instance generating the id.
	 *
	 *	@return	IGiKbProtSysClusterObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbProtSysClusterObj readSysClusterByIdIdx( int SingletonId );

	/**
	 *	Get the IGiKbProtSysClusterObj instance for the primary key attributes.
	 *
	 *	@param	SingletonId	The SysCluster key attribute of the instance generating the id.
	 *
	 *	@return	IGiKbProtSysClusterObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbProtSysClusterObj readSysClusterByIdIdx( int SingletonId,
		boolean forceRead );

	/**
	 *	Get the map of List<IGiKbProtSysClusterObj> instances sorted by their primary keys for the duplicate ClusterIdx key.
	 *
	 *	@param	ClusterId	The SysCluster key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtSysClusterObj> cached instances sorted by their primary keys for the duplicate ClusterIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtSysClusterObj> readSysClusterByClusterIdx( long ClusterId );

	/**
	 *	Get the map of List<IGiKbProtSysClusterObj> instances sorted by their primary keys for the duplicate ClusterIdx key.
	 *
	 *	@param	ClusterId	The SysCluster key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtSysClusterObj> cached instances sorted by their primary keys for the duplicate ClusterIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtSysClusterObj> readSysClusterByClusterIdx( long ClusterId,
		boolean forceRead );

	IGiKbProtSysClusterObj readCachedSysClusterByIdIdx( int SingletonId );

	List<List<IGiKbProtSysClusterObj>> readCachedSysClusterByClusterIdx( long ClusterId );

	void deepDisposeSysClusterByIdIdx( int SingletonId );

	void deepDisposeSysClusterByClusterIdx( long ClusterId );

	/**
	 *	Internal use only.
	 */
	IGiKbProtSysClusterObj updateSysCluster( IGiKbProtSysClusterObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteSysCluster( IGiKbProtSysClusterObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	SingletonId	The SysCluster key attribute of the instance generating the id.
	 */
	void deleteSysClusterByIdIdx( int SingletonId );

	/**
	 *	Internal use only.
	 *
	 *	@param	ClusterId	The SysCluster key attribute of the instance generating the id.
	 */
	void deleteSysClusterByClusterIdx( long ClusterId );
}
