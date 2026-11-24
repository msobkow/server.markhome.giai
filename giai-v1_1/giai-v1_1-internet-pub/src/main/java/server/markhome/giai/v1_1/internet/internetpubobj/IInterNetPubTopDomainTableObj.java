// Description: Java 25 Public Table Object interface for InterNetPub.

/*
 *	server.markhome.giai.BusModel
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model
 *	
 *	Copyright 2016-2027 Mark Stephen Sobkow
 *	
 *	This file is part of the Yorkton Code Fractal Business Model.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model
 *	is available under dual commercial license from Mark Stephen Sobkow, or under the terms
 *	of the GNU General Public License, Version 3 or later with classpath exception.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model is
 *	free software: you can redistribute it and/or modify it under the terms of the GNU General
 *	Public License as published by the Free Software Foundation, either version 3 of the License, or
 *	(at your option) any later version.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model is
 *	distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY; without even
 *	the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE express or
 *	implied unless required by Canadian Software Standards or International Law and Treaties.
 *	
 *	You should have received a copy of the GNU General Public License along with
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model.
 *	If not, see https://www.gnu.org/licenses/.
 *	
 *	If you wish to modify and use this code without publishing your changes, or integrate
 *	it with proprietary code, please contact Mark Stephen Sobkow for a commercial license
 *	at mark.sobkow@gmail.com
 *	
 */

package server.markhome.giai.v1_1.internet.internetpubobj;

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
import server.markhome.giai.v1_1.internet.internetpub.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;

public interface IInterNetPubTopDomainTableObj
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
	 *	Instantiate a new TopDomain instance.
	 *
	 *	@return	A new instance.
	 */
	IInterNetPubTopDomainObj newInstance();

	/**
	 *	Instantiate a new TopDomain edition of the specified TopDomain instance.
	 *
	 *	@return	A new edition.
	 */
	IInterNetPubTopDomainEditObj newEditInstance( IInterNetPubTopDomainObj orig );

	/**
	 *	Construct an appropriate subclass instance based on the specified class code.
	 *
	 *	@param	backingClassCode	The backing store class code used to identify the proposed instance class.
	 *
	 *	@return	IInterNetPubTopDomainObj instance, which may be a subclass of a TopDomain instance.
	 */
	IInterNetPubTopDomainObj constructByClassCode( int backingClassCode );

	/**
	 *	Internal use only.
	 */
	IInterNetPubTopDomainObj realiseTopDomain( IInterNetPubTopDomainObj Obj );

	/**
	 *	Internal use only.
	 */
	IInterNetPubTopDomainObj createTopDomain( IInterNetPubTopDomainObj Obj );

	/**
	 *	Read a TopDomain-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The TopDomain-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IInterNetPubTopDomainObj readTopDomain( ICFKeyHash256 pkey );

	/**
	 *	Read a TopDomain-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The TopDomain-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IInterNetPubTopDomainObj readTopDomain( ICFKeyHash256 pkey,
		boolean forceRead );

	IInterNetPubTopDomainObj readCachedTopDomain( ICFKeyHash256 pkey );

	public void reallyDeepDisposeTopDomain( IInterNetPubTopDomainObj obj );

	void deepDisposeTopDomain( ICFKeyHash256 pkey );

	/**
	 *	Internal use only.
	 */
	IInterNetPubTopDomainObj lockTopDomain( ICFKeyHash256 pkey );

	/**
	 *	Return a sorted list of all the TopDomain-derived instances in the database.
	 *
	 *	@return	List of IInterNetPubTopDomainObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IInterNetPubTopDomainObj> readAllTopDomain();

	/**
	 *	Return a sorted map of all the TopDomain-derived instances in the database.
	 *
	 *	@return	List of IInterNetPubTopDomainObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IInterNetPubTopDomainObj> readAllTopDomain( boolean forceRead );

	List<IInterNetPubTopDomainObj> readCachedAllTopDomain();

	/**
	 *	Get the InterNetPubTopDomainObj instance for the primary key attributes.
	 *
	 *	@param	Id	The TopDomain key attribute of the instance generating the id.
	 *
	 *	@return	InterNetPubTopDomainObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IInterNetPubTopDomainObj readTopDomainByIdIdx( CFDbKeyHash256 Id );

	/**
	 *	Get the InterNetPubTopDomainObj instance for the primary key attributes.
	 *
	 *	@param	Id	The TopDomain key attribute of the instance generating the id.
	 *
	 *	@return	InterNetPubTopDomainObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IInterNetPubTopDomainObj readTopDomainByIdIdx( CFDbKeyHash256 Id,
		boolean forceRead );

	/**
	 *	Get the map of InterNetPubTopDomainObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The TopDomain key attribute of the instance generating the id.
	 *
	 *	@return	List of InterNetPubTopDomainObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetPubTopDomainObj> readTopDomainByTenantIdx( CFDbKeyHash256 TenantId );

	/**
	 *	Get the map of InterNetPubTopDomainObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The TopDomain key attribute of the instance generating the id.
	 *
	 *	@return	List of InterNetPubTopDomainObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetPubTopDomainObj> readTopDomainByTenantIdx( CFDbKeyHash256 TenantId,
		boolean forceRead );

	/**
	 *	Get the map of InterNetPubTopDomainObj instances sorted by their primary keys for the duplicate TldIdx key.
	 *
	 *	@param	TldId	The TopDomain key attribute of the instance generating the id.
	 *
	 *	@return	List of InterNetPubTopDomainObj cached instances sorted by their primary keys for the duplicate TldIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetPubTopDomainObj> readTopDomainByTldIdx( CFDbKeyHash256 TldId );

	/**
	 *	Get the map of InterNetPubTopDomainObj instances sorted by their primary keys for the duplicate TldIdx key.
	 *
	 *	@param	TldId	The TopDomain key attribute of the instance generating the id.
	 *
	 *	@return	List of InterNetPubTopDomainObj cached instances sorted by their primary keys for the duplicate TldIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetPubTopDomainObj> readTopDomainByTldIdx( CFDbKeyHash256 TldId,
		boolean forceRead );

	/**
	 *	Get the InterNetPubTopDomainObj instance for the unique NameIdx key.
	 *
	 *	@param	TldId	The TopDomain key attribute of the instance generating the id.
	 *
	 *	@param	Name	The TopDomain key attribute of the instance generating the id.
	 *
	 *	@return	InterNetPubTopDomainObj cached instance for the unique NameIdx key, or
	 *		null if no such instance exists.
	 */
	IInterNetPubTopDomainObj readTopDomainByNameIdx(CFDbKeyHash256 TldId,
		String Name );

	/**
	 *	Get the InterNetPubTopDomainObj instance for the unique NameIdx key.
	 *
	 *	@param	TldId	The TopDomain key attribute of the instance generating the id.
	 *
	 *	@param	Name	The TopDomain key attribute of the instance generating the id.
	 *
	 *	@return	InterNetPubTopDomainObj refreshed instance for the unique NameIdx key, or
	 *		null if no such instance exists.
	 */
	IInterNetPubTopDomainObj readTopDomainByNameIdx(CFDbKeyHash256 TldId,
		String Name,
		boolean forceRead );

	IInterNetPubTopDomainObj readCachedTopDomainByIdIdx( CFDbKeyHash256 Id );

	List<IInterNetPubTopDomainObj> readCachedTopDomainByTenantIdx( CFDbKeyHash256 TenantId );

	List<IInterNetPubTopDomainObj> readCachedTopDomainByTldIdx( CFDbKeyHash256 TldId );

	IInterNetPubTopDomainObj readCachedTopDomainByNameIdx( CFDbKeyHash256 TldId,
		String Name );

	void deepDisposeTopDomainByIdIdx( CFDbKeyHash256 Id );

	void deepDisposeTopDomainByTenantIdx( CFDbKeyHash256 TenantId );

	void deepDisposeTopDomainByTldIdx( CFDbKeyHash256 TldId );

	void deepDisposeTopDomainByNameIdx( CFDbKeyHash256 TldId,
		String Name );

	/**
	 *	Internal use only.
	 */
	IInterNetPubTopDomainObj updateTopDomain( IInterNetPubTopDomainObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteTopDomain( IInterNetPubTopDomainObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	Id	The TopDomain key attribute of the instance generating the id.
	 */
	void deleteTopDomainByIdIdx( CFDbKeyHash256 Id );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The TopDomain key attribute of the instance generating the id.
	 */
	void deleteTopDomainByTenantIdx( CFDbKeyHash256 TenantId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TldId	The TopDomain key attribute of the instance generating the id.
	 */
	void deleteTopDomainByTldIdx( CFDbKeyHash256 TldId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TldId	The TopDomain key attribute of the instance generating the id.
	 *
	 *	@param	Name	The TopDomain key attribute of the instance generating the id.
	 */
	void deleteTopDomainByNameIdx(CFDbKeyHash256 TldId,
		String Name );
}
