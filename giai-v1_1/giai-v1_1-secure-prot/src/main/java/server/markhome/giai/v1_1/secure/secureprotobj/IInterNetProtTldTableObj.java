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

public interface IInterNetProtTldTableObj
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
	 *	Instantiate a new Tld instance.
	 *
	 *	@return	A new instance.
	 */
	IInterNetProtTldObj newInstance();

	/**
	 *	Instantiate a new Tld edition of the specified Tld instance.
	 *
	 *	@return	A new edition.
	 */
	IInterNetProtTldEditObj newEditInstance( IInterNetProtTldObj orig );

	/**
	 *	Construct an appropriate subclass instance based on the specified class code.
	 *
	 *	@param	backingClassCode	The backing store class code used to identify the proposed instance class.
	 *
	 *	@return	IInterNetProtTldEditObj instance, which may be a subclass of a Tld instance.
	 */
	IInterNetProtTldObj constructByClassCode( int backingClassCode );

	/**
	 *	Internal use only.
	 */
	IInterNetProtTldObj realiseTld( IInterNetProtTldObj Obj );

	/**
	 *	Internal use only.
	 */
	IInterNetProtTldObj createTld( IInterNetProtTldObj Obj );

	/**
	 *	Read a Tld-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The Tld-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IInterNetProtTldObj readTld( CFDbKeyHash256 pkey );

	/**
	 *	Read a Tld-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The Tld-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IInterNetProtTldObj readTld( CFDbKeyHash256 pkey,
		boolean forceRead );

	IInterNetProtTldObj readCachedTld( CFDbKeyHash256 pkey );

	public void reallyDeepDisposeTld( IInterNetProtTldObj obj );

	void deepDisposeTld( CFDbKeyHash256 pkey );

	/**
	 *	Internal use only.
	 */
	IInterNetProtTldObj lockTld( CFDbKeyHash256 pkey );

	/**
	 *	Return a sorted list of all the Tld-derived instances in the database.
	 *
	 *	@return	List of IInterNetProtTldObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IInterNetProtTldObj> readAllTld();

	/**
	 *	Return a sorted map of all the Tld-derived instances in the database.
	 *
	 *	@return	List of IInterNetProtTldObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IInterNetProtTldObj> readAllTld( boolean forceRead );

	List<IInterNetProtTldObj> readCachedAllTld();

	/**
	 *	Get the IInterNetProtTldObj instance for the primary key attributes.
	 *
	 *	@param	Id	The Tld key attribute of the instance generating the id.
	 *
	 *	@return	IInterNetProtTldObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IInterNetProtTldObj readTldByIdIdx( ICFKeyHash256 Id );

	/**
	 *	Get the IInterNetProtTldObj instance for the primary key attributes.
	 *
	 *	@param	Id	The Tld key attribute of the instance generating the id.
	 *
	 *	@return	IInterNetProtTldObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IInterNetProtTldObj readTldByIdIdx( ICFKeyHash256 Id,
		boolean forceRead );

	/**
	 *	Get the map of List<IInterNetProtTldObj> instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The Tld key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IInterNetProtTldObj> cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetProtTldObj> readTldByTenantIdx( ICFKeyHash256 TenantId );

	/**
	 *	Get the map of List<IInterNetProtTldObj> instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The Tld key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IInterNetProtTldObj> cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetProtTldObj> readTldByTenantIdx( ICFKeyHash256 TenantId,
		boolean forceRead );

	/**
	 *	Get the IInterNetProtTldObj instance for the unique NameIdx key.
	 *
	 *	@param	Name	The Tld key attribute of the instance generating the id.
	 *
	 *	@return	IInterNetProtTldObj cached instance for the unique NameIdx key, or
	 *		null if no such instance exists.
	 */
	IInterNetProtTldObj readTldByNameIdx(String Name );

	/**
	 *	Get the IInterNetProtTldObj instance for the unique NameIdx key.
	 *
	 *	@param	Name	The Tld key attribute of the instance generating the id.
	 *
	 *	@return	IInterNetProtTldObj refreshed instance for the unique NameIdx key, or
	 *		null if no such instance exists.
	 */
	IInterNetProtTldObj readTldByNameIdx(String Name,
		boolean forceRead );

	IInterNetProtTldObj readCachedTldByIdIdx( ICFKeyHash256 Id );

	List<List<IInterNetProtTldObj>> readCachedTldByTenantIdx( ICFKeyHash256 TenantId );

	IInterNetProtTldObj readCachedTldByNameIdx( String Name );

	void deepDisposeTldByIdIdx( ICFKeyHash256 Id );

	void deepDisposeTldByTenantIdx( ICFKeyHash256 TenantId );

	void deepDisposeTldByNameIdx( String Name );

	/**
	 *	Internal use only.
	 */
	IInterNetProtTldObj updateTld( IInterNetProtTldObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteTld( IInterNetProtTldObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	Id	The Tld key attribute of the instance generating the id.
	 */
	void deleteTldByIdIdx( ICFKeyHash256 Id );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The Tld key attribute of the instance generating the id.
	 */
	void deleteTldByTenantIdx( ICFKeyHash256 TenantId );

	/**
	 *	Internal use only.
	 *
	 *	@param	Name	The Tld key attribute of the instance generating the id.
	 */
	void deleteTldByNameIdx(String Name );
}
