// Description: Java 25 Public Table Object interface for InterNetPub.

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

package server.markhome.giai.v1_1.secure.securepubobj;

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
import server.markhome.giai.v1_1.secure.securepubobj.*;

public interface IInterNetPubTopProjectTableObj
{
	public IInterNetPubSchemaObj getSchema();
	public void setSchema( IInterNetPubSchemaObj value );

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
	 *	Instantiate a new TopProject instance.
	 *
	 *	@return	A new instance.
	 */
	IInterNetPubTopProjectObj newInstance();

	/**
	 *	Instantiate a new TopProject edition of the specified TopProject instance.
	 *
	 *	@return	A new edition.
	 */
	IInterNetPubTopProjectEditObj newEditInstance( IInterNetPubTopProjectObj orig );

	/**
	 *	Construct an appropriate subclass instance based on the specified class code.
	 *
	 *	@param	backingClassCode	The backing store class code used to identify the proposed instance class.
	 *
	 *	@return	IInterNetPubTopProjectObj instance, which may be a subclass of a TopProject instance.
	 */
	IInterNetPubTopProjectObj constructByClassCode( int backingClassCode );

	/**
	 *	Internal use only.
	 */
	IInterNetPubTopProjectObj realiseTopProject( IInterNetPubTopProjectObj Obj );

	/**
	 *	Internal use only.
	 */
	IInterNetPubTopProjectObj createTopProject( IInterNetPubTopProjectObj Obj );

	/**
	 *	Read a TopProject-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The TopProject-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IInterNetPubTopProjectObj readTopProject( ICFKeyHash256 pkey );

	/**
	 *	Read a TopProject-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The TopProject-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IInterNetPubTopProjectObj readTopProject( ICFKeyHash256 pkey,
		boolean forceRead );

	IInterNetPubTopProjectObj readCachedTopProject( ICFKeyHash256 pkey );

	public void reallyDeepDisposeTopProject( IInterNetPubTopProjectObj obj );

	void deepDisposeTopProject( ICFKeyHash256 pkey );

	/**
	 *	Internal use only.
	 */
	IInterNetPubTopProjectObj lockTopProject( ICFKeyHash256 pkey );

	/**
	 *	Return a sorted list of all the TopProject-derived instances in the database.
	 *
	 *	@return	List of IInterNetPubTopProjectObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IInterNetPubTopProjectObj> readAllTopProject();

	/**
	 *	Return a sorted map of all the TopProject-derived instances in the database.
	 *
	 *	@return	List of IInterNetPubTopProjectObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IInterNetPubTopProjectObj> readAllTopProject( boolean forceRead );

	List<IInterNetPubTopProjectObj> readCachedAllTopProject();

	/**
	 *	Get the InterNetPubTopProjectObj instance for the primary key attributes.
	 *
	 *	@param	Id	The TopProject key attribute of the instance generating the id.
	 *
	 *	@return	InterNetPubTopProjectObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IInterNetPubTopProjectObj readTopProjectByIdIdx( CFDbKeyHash256 Id );

	/**
	 *	Get the InterNetPubTopProjectObj instance for the primary key attributes.
	 *
	 *	@param	Id	The TopProject key attribute of the instance generating the id.
	 *
	 *	@return	InterNetPubTopProjectObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IInterNetPubTopProjectObj readTopProjectByIdIdx( CFDbKeyHash256 Id,
		boolean forceRead );

	/**
	 *	Get the map of InterNetPubTopProjectObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The TopProject key attribute of the instance generating the id.
	 *
	 *	@return	List of InterNetPubTopProjectObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetPubTopProjectObj> readTopProjectByTenantIdx( CFDbKeyHash256 TenantId );

	/**
	 *	Get the map of InterNetPubTopProjectObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The TopProject key attribute of the instance generating the id.
	 *
	 *	@return	List of InterNetPubTopProjectObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetPubTopProjectObj> readTopProjectByTenantIdx( CFDbKeyHash256 TenantId,
		boolean forceRead );

	/**
	 *	Get the map of InterNetPubTopProjectObj instances sorted by their primary keys for the duplicate TopDomainIdx key.
	 *
	 *	@param	TopDomainId	The TopProject key attribute of the instance generating the id.
	 *
	 *	@return	List of InterNetPubTopProjectObj cached instances sorted by their primary keys for the duplicate TopDomainIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetPubTopProjectObj> readTopProjectByTopDomainIdx( CFDbKeyHash256 TopDomainId );

	/**
	 *	Get the map of InterNetPubTopProjectObj instances sorted by their primary keys for the duplicate TopDomainIdx key.
	 *
	 *	@param	TopDomainId	The TopProject key attribute of the instance generating the id.
	 *
	 *	@return	List of InterNetPubTopProjectObj cached instances sorted by their primary keys for the duplicate TopDomainIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetPubTopProjectObj> readTopProjectByTopDomainIdx( CFDbKeyHash256 TopDomainId,
		boolean forceRead );

	/**
	 *	Get the InterNetPubTopProjectObj instance for the unique NameIdx key.
	 *
	 *	@param	TopDomainId	The TopProject key attribute of the instance generating the id.
	 *
	 *	@param	Name	The TopProject key attribute of the instance generating the id.
	 *
	 *	@return	InterNetPubTopProjectObj cached instance for the unique NameIdx key, or
	 *		null if no such instance exists.
	 */
	IInterNetPubTopProjectObj readTopProjectByNameIdx(CFDbKeyHash256 TopDomainId,
		String Name );

	/**
	 *	Get the InterNetPubTopProjectObj instance for the unique NameIdx key.
	 *
	 *	@param	TopDomainId	The TopProject key attribute of the instance generating the id.
	 *
	 *	@param	Name	The TopProject key attribute of the instance generating the id.
	 *
	 *	@return	InterNetPubTopProjectObj refreshed instance for the unique NameIdx key, or
	 *		null if no such instance exists.
	 */
	IInterNetPubTopProjectObj readTopProjectByNameIdx(CFDbKeyHash256 TopDomainId,
		String Name,
		boolean forceRead );

	IInterNetPubTopProjectObj readCachedTopProjectByIdIdx( CFDbKeyHash256 Id );

	List<IInterNetPubTopProjectObj> readCachedTopProjectByTenantIdx( CFDbKeyHash256 TenantId );

	List<IInterNetPubTopProjectObj> readCachedTopProjectByTopDomainIdx( CFDbKeyHash256 TopDomainId );

	IInterNetPubTopProjectObj readCachedTopProjectByNameIdx( CFDbKeyHash256 TopDomainId,
		String Name );

	void deepDisposeTopProjectByIdIdx( CFDbKeyHash256 Id );

	void deepDisposeTopProjectByTenantIdx( CFDbKeyHash256 TenantId );

	void deepDisposeTopProjectByTopDomainIdx( CFDbKeyHash256 TopDomainId );

	void deepDisposeTopProjectByNameIdx( CFDbKeyHash256 TopDomainId,
		String Name );

	/**
	 *	Internal use only.
	 */
	IInterNetPubTopProjectObj updateTopProject( IInterNetPubTopProjectObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteTopProject( IInterNetPubTopProjectObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	Id	The TopProject key attribute of the instance generating the id.
	 */
	void deleteTopProjectByIdIdx( CFDbKeyHash256 Id );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The TopProject key attribute of the instance generating the id.
	 */
	void deleteTopProjectByTenantIdx( CFDbKeyHash256 TenantId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TopDomainId	The TopProject key attribute of the instance generating the id.
	 */
	void deleteTopProjectByTopDomainIdx( CFDbKeyHash256 TopDomainId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TopDomainId	The TopProject key attribute of the instance generating the id.
	 *
	 *	@param	Name	The TopProject key attribute of the instance generating the id.
	 */
	void deleteTopProjectByNameIdx(CFDbKeyHash256 TopDomainId,
		String Name );
}
