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

public interface IInterNetProtTopDomainTableObj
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
	 *	Instantiate a new TopDomain instance.
	 *
	 *	@return	A new instance.
	 */
	IInterNetProtTopDomainObj newInstance();

	/**
	 *	Instantiate a new TopDomain edition of the specified TopDomain instance.
	 *
	 *	@return	A new edition.
	 */
	IInterNetProtTopDomainEditObj newEditInstance( IInterNetProtTopDomainObj orig );

	/**
	 *	Construct an appropriate subclass instance based on the specified class code.
	 *
	 *	@param	backingClassCode	The backing store class code used to identify the proposed instance class.
	 *
	 *	@return	IInterNetProtTopDomainEditObj instance, which may be a subclass of a TopDomain instance.
	 */
	IInterNetProtTopDomainObj constructByClassCode( int backingClassCode );

	/**
	 *	Internal use only.
	 */
	IInterNetProtTopDomainObj realiseTopDomain( IInterNetProtTopDomainObj Obj );

	/**
	 *	Internal use only.
	 */
	IInterNetProtTopDomainObj createTopDomain( IInterNetProtTopDomainObj Obj );

	/**
	 *	Read a TopDomain-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The TopDomain-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IInterNetProtTopDomainObj readTopDomain( CFDbKeyHash256 pkey );

	/**
	 *	Read a TopDomain-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The TopDomain-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IInterNetProtTopDomainObj readTopDomain( CFDbKeyHash256 pkey,
		boolean forceRead );

	IInterNetProtTopDomainObj readCachedTopDomain( CFDbKeyHash256 pkey );

	public void reallyDeepDisposeTopDomain( IInterNetProtTopDomainObj obj );

	void deepDisposeTopDomain( CFDbKeyHash256 pkey );

	/**
	 *	Internal use only.
	 */
	IInterNetProtTopDomainObj lockTopDomain( CFDbKeyHash256 pkey );

	/**
	 *	Return a sorted list of all the TopDomain-derived instances in the database.
	 *
	 *	@return	List of IInterNetProtTopDomainObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IInterNetProtTopDomainObj> readAllTopDomain();

	/**
	 *	Return a sorted map of all the TopDomain-derived instances in the database.
	 *
	 *	@return	List of IInterNetProtTopDomainObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IInterNetProtTopDomainObj> readAllTopDomain( boolean forceRead );

	List<IInterNetProtTopDomainObj> readCachedAllTopDomain();

	/**
	 *	Get the IInterNetProtTopDomainObj instance for the primary key attributes.
	 *
	 *	@param	Id	The TopDomain key attribute of the instance generating the id.
	 *
	 *	@return	IInterNetProtTopDomainObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IInterNetProtTopDomainObj readTopDomainByIdIdx( ICFKeyHash256 Id );

	/**
	 *	Get the IInterNetProtTopDomainObj instance for the primary key attributes.
	 *
	 *	@param	Id	The TopDomain key attribute of the instance generating the id.
	 *
	 *	@return	IInterNetProtTopDomainObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IInterNetProtTopDomainObj readTopDomainByIdIdx( ICFKeyHash256 Id,
		boolean forceRead );

	/**
	 *	Get the map of List<IInterNetProtTopDomainObj> instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The TopDomain key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IInterNetProtTopDomainObj> cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetProtTopDomainObj> readTopDomainByTenantIdx( ICFKeyHash256 TenantId );

	/**
	 *	Get the map of List<IInterNetProtTopDomainObj> instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The TopDomain key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IInterNetProtTopDomainObj> cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetProtTopDomainObj> readTopDomainByTenantIdx( ICFKeyHash256 TenantId,
		boolean forceRead );

	/**
	 *	Get the map of List<IInterNetProtTopDomainObj> instances sorted by their primary keys for the duplicate TldIdx key.
	 *
	 *	@param	TldId	The TopDomain key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IInterNetProtTopDomainObj> cached instances sorted by their primary keys for the duplicate TldIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetProtTopDomainObj> readTopDomainByTldIdx( ICFKeyHash256 TldId );

	/**
	 *	Get the map of List<IInterNetProtTopDomainObj> instances sorted by their primary keys for the duplicate TldIdx key.
	 *
	 *	@param	TldId	The TopDomain key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IInterNetProtTopDomainObj> cached instances sorted by their primary keys for the duplicate TldIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetProtTopDomainObj> readTopDomainByTldIdx( ICFKeyHash256 TldId,
		boolean forceRead );

	/**
	 *	Get the IInterNetProtTopDomainObj instance for the unique NameIdx key.
	 *
	 *	@param	TldId	The TopDomain key attribute of the instance generating the id.
	 *
	 *	@param	Name	The TopDomain key attribute of the instance generating the id.
	 *
	 *	@return	IInterNetProtTopDomainObj cached instance for the unique NameIdx key, or
	 *		null if no such instance exists.
	 */
	IInterNetProtTopDomainObj readTopDomainByNameIdx(ICFKeyHash256 TldId,
		String Name );

	/**
	 *	Get the IInterNetProtTopDomainObj instance for the unique NameIdx key.
	 *
	 *	@param	TldId	The TopDomain key attribute of the instance generating the id.
	 *
	 *	@param	Name	The TopDomain key attribute of the instance generating the id.
	 *
	 *	@return	IInterNetProtTopDomainObj refreshed instance for the unique NameIdx key, or
	 *		null if no such instance exists.
	 */
	IInterNetProtTopDomainObj readTopDomainByNameIdx(ICFKeyHash256 TldId,
		String Name,
		boolean forceRead );

	IInterNetProtTopDomainObj readCachedTopDomainByIdIdx( ICFKeyHash256 Id );

	List<List<IInterNetProtTopDomainObj>> readCachedTopDomainByTenantIdx( ICFKeyHash256 TenantId );

	List<List<IInterNetProtTopDomainObj>> readCachedTopDomainByTldIdx( ICFKeyHash256 TldId );

	IInterNetProtTopDomainObj readCachedTopDomainByNameIdx( ICFKeyHash256 TldId,
		String Name );

	void deepDisposeTopDomainByIdIdx( ICFKeyHash256 Id );

	void deepDisposeTopDomainByTenantIdx( ICFKeyHash256 TenantId );

	void deepDisposeTopDomainByTldIdx( ICFKeyHash256 TldId );

	void deepDisposeTopDomainByNameIdx( ICFKeyHash256 TldId,
		String Name );

	/**
	 *	Internal use only.
	 */
	IInterNetProtTopDomainObj updateTopDomain( IInterNetProtTopDomainObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteTopDomain( IInterNetProtTopDomainObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	Id	The TopDomain key attribute of the instance generating the id.
	 */
	void deleteTopDomainByIdIdx( ICFKeyHash256 Id );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The TopDomain key attribute of the instance generating the id.
	 */
	void deleteTopDomainByTenantIdx( ICFKeyHash256 TenantId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TldId	The TopDomain key attribute of the instance generating the id.
	 */
	void deleteTopDomainByTldIdx( ICFKeyHash256 TldId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TldId	The TopDomain key attribute of the instance generating the id.
	 *
	 *	@param	Name	The TopDomain key attribute of the instance generating the id.
	 */
	void deleteTopDomainByNameIdx(ICFKeyHash256 TldId,
		String Name );
}
