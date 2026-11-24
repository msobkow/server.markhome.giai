// Description: Java 25 Protected Table Object interface for InterNetProt.

/*
 *	server.markhome.giai.InterNet
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation Internet Essentials
 *	
 *	This file is part of Guided Intelligence Architecture Implementation.
 *	
 *	Licensed under the Apache License, Version 2.0 (the "License"); you may not use this
 *	file except in compliance with the License.  You may obtain a copy of the License at
 *	
 *	http://www.apache.org/licenses/LICENSE-2.0
 *	
 *	Guided Intelligence Architecture Implementation InterNet Essentials is distributed in
 *	the hope that it will be useful, but WITHOUT ANY WARRANTY; without even the implied
 *	warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE express or implied unless
 *	required by Canadian Software Standards or International Law or Treaties.
 *	
 */

package server.markhome.giai.v1_1.secure.secureprotobj;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.internet.internetpub.*;
import server.markhome.giai.v1_1.internet.internetprot.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;

public interface IInterNetProtSubProjectTableObj
{
	public IInterNetProtSchemaObj getSchema();
	public void setSchema( IInterNetProtSchemaObj value );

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
	 *	Instantiate a new SubProject instance.
	 *
	 *	@return	A new instance.
	 */
	IInterNetProtSubProjectObj newInstance();

	/**
	 *	Instantiate a new SubProject edition of the specified SubProject instance.
	 *
	 *	@return	A new edition.
	 */
	IInterNetProtSubProjectEditObj newEditInstance( IInterNetProtSubProjectObj orig );

	/**
	 *	Construct an appropriate subclass instance based on the specified class code.
	 *
	 *	@param	backingClassCode	The backing store class code used to identify the proposed instance class.
	 *
	 *	@return	IInterNetProtSubProjectEditObj instance, which may be a subclass of a SubProject instance.
	 */
	IInterNetProtSubProjectObj constructByClassCode( int backingClassCode );

	/**
	 *	Internal use only.
	 */
	IInterNetProtSubProjectObj realiseSubProject( IInterNetProtSubProjectObj Obj );

	/**
	 *	Internal use only.
	 */
	IInterNetProtSubProjectObj createSubProject( IInterNetProtSubProjectObj Obj );

	/**
	 *	Read a SubProject-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The SubProject-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IInterNetProtSubProjectObj readSubProject( CFDbKeyHash256 pkey );

	/**
	 *	Read a SubProject-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The SubProject-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IInterNetProtSubProjectObj readSubProject( CFDbKeyHash256 pkey,
		boolean forceRead );

	IInterNetProtSubProjectObj readCachedSubProject( CFDbKeyHash256 pkey );

	public void reallyDeepDisposeSubProject( IInterNetProtSubProjectObj obj );

	void deepDisposeSubProject( CFDbKeyHash256 pkey );

	/**
	 *	Internal use only.
	 */
	IInterNetProtSubProjectObj lockSubProject( CFDbKeyHash256 pkey );

	/**
	 *	Return a sorted list of all the SubProject-derived instances in the database.
	 *
	 *	@return	List of IInterNetProtSubProjectObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IInterNetProtSubProjectObj> readAllSubProject();

	/**
	 *	Return a sorted map of all the SubProject-derived instances in the database.
	 *
	 *	@return	List of IInterNetProtSubProjectObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IInterNetProtSubProjectObj> readAllSubProject( boolean forceRead );

	List<IInterNetProtSubProjectObj> readCachedAllSubProject();

	/**
	 *	Get the IInterNetProtSubProjectObj instance for the primary key attributes.
	 *
	 *	@param	Id	The SubProject key attribute of the instance generating the id.
	 *
	 *	@return	IInterNetProtSubProjectObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IInterNetProtSubProjectObj readSubProjectByIdIdx( ICFKeyHash256 Id );

	/**
	 *	Get the IInterNetProtSubProjectObj instance for the primary key attributes.
	 *
	 *	@param	Id	The SubProject key attribute of the instance generating the id.
	 *
	 *	@return	IInterNetProtSubProjectObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IInterNetProtSubProjectObj readSubProjectByIdIdx( ICFKeyHash256 Id,
		boolean forceRead );

	/**
	 *	Get the map of List<IInterNetProtSubProjectObj> instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The SubProject key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IInterNetProtSubProjectObj> cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetProtSubProjectObj> readSubProjectByTenantIdx( ICFKeyHash256 TenantId );

	/**
	 *	Get the map of List<IInterNetProtSubProjectObj> instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The SubProject key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IInterNetProtSubProjectObj> cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetProtSubProjectObj> readSubProjectByTenantIdx( ICFKeyHash256 TenantId,
		boolean forceRead );

	/**
	 *	Get the map of List<IInterNetProtSubProjectObj> instances sorted by their primary keys for the duplicate TopProjectIdx key.
	 *
	 *	@param	TopProjectId	The SubProject key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IInterNetProtSubProjectObj> cached instances sorted by their primary keys for the duplicate TopProjectIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetProtSubProjectObj> readSubProjectByTopProjectIdx( ICFKeyHash256 TopProjectId );

	/**
	 *	Get the map of List<IInterNetProtSubProjectObj> instances sorted by their primary keys for the duplicate TopProjectIdx key.
	 *
	 *	@param	TopProjectId	The SubProject key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IInterNetProtSubProjectObj> cached instances sorted by their primary keys for the duplicate TopProjectIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetProtSubProjectObj> readSubProjectByTopProjectIdx( ICFKeyHash256 TopProjectId,
		boolean forceRead );

	/**
	 *	Get the IInterNetProtSubProjectObj instance for the unique NameIdx key.
	 *
	 *	@param	TopProjectId	The SubProject key attribute of the instance generating the id.
	 *
	 *	@param	Name	The SubProject key attribute of the instance generating the id.
	 *
	 *	@return	IInterNetProtSubProjectObj cached instance for the unique NameIdx key, or
	 *		null if no such instance exists.
	 */
	IInterNetProtSubProjectObj readSubProjectByNameIdx(ICFKeyHash256 TopProjectId,
		String Name );

	/**
	 *	Get the IInterNetProtSubProjectObj instance for the unique NameIdx key.
	 *
	 *	@param	TopProjectId	The SubProject key attribute of the instance generating the id.
	 *
	 *	@param	Name	The SubProject key attribute of the instance generating the id.
	 *
	 *	@return	IInterNetProtSubProjectObj refreshed instance for the unique NameIdx key, or
	 *		null if no such instance exists.
	 */
	IInterNetProtSubProjectObj readSubProjectByNameIdx(ICFKeyHash256 TopProjectId,
		String Name,
		boolean forceRead );

	IInterNetProtSubProjectObj readCachedSubProjectByIdIdx( ICFKeyHash256 Id );

	List<List<IInterNetProtSubProjectObj>> readCachedSubProjectByTenantIdx( ICFKeyHash256 TenantId );

	List<List<IInterNetProtSubProjectObj>> readCachedSubProjectByTopProjectIdx( ICFKeyHash256 TopProjectId );

	IInterNetProtSubProjectObj readCachedSubProjectByNameIdx( ICFKeyHash256 TopProjectId,
		String Name );

	void deepDisposeSubProjectByIdIdx( ICFKeyHash256 Id );

	void deepDisposeSubProjectByTenantIdx( ICFKeyHash256 TenantId );

	void deepDisposeSubProjectByTopProjectIdx( ICFKeyHash256 TopProjectId );

	void deepDisposeSubProjectByNameIdx( ICFKeyHash256 TopProjectId,
		String Name );

	/**
	 *	Internal use only.
	 */
	IInterNetProtSubProjectObj updateSubProject( IInterNetProtSubProjectObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteSubProject( IInterNetProtSubProjectObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	Id	The SubProject key attribute of the instance generating the id.
	 */
	void deleteSubProjectByIdIdx( ICFKeyHash256 Id );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The SubProject key attribute of the instance generating the id.
	 */
	void deleteSubProjectByTenantIdx( ICFKeyHash256 TenantId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TopProjectId	The SubProject key attribute of the instance generating the id.
	 */
	void deleteSubProjectByTopProjectIdx( ICFKeyHash256 TopProjectId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TopProjectId	The SubProject key attribute of the instance generating the id.
	 *
	 *	@param	Name	The SubProject key attribute of the instance generating the id.
	 */
	void deleteSubProjectByNameIdx(ICFKeyHash256 TopProjectId,
		String Name );
}
