// Description: Java 25 Protected Table Object interface for InterNetProt.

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

package server.markhome.giai.v1_1.internet.internetprotobj;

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
import server.markhome.giai.v1_1.internet.internetprot.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;

public interface IInterNetProtTopProjectTableObj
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
	 *	Instantiate a new TopProject instance.
	 *
	 *	@return	A new instance.
	 */
	IInterNetProtTopProjectObj newInstance();

	/**
	 *	Instantiate a new TopProject edition of the specified TopProject instance.
	 *
	 *	@return	A new edition.
	 */
	IInterNetProtTopProjectEditObj newEditInstance( IInterNetProtTopProjectObj orig );

	/**
	 *	Construct an appropriate subclass instance based on the specified class code.
	 *
	 *	@param	backingClassCode	The backing store class code used to identify the proposed instance class.
	 *
	 *	@return	IInterNetProtTopProjectEditObj instance, which may be a subclass of a TopProject instance.
	 */
	IInterNetProtTopProjectObj constructByClassCode( int backingClassCode );

	/**
	 *	Internal use only.
	 */
	IInterNetProtTopProjectObj realiseTopProject( IInterNetProtTopProjectObj Obj );

	/**
	 *	Internal use only.
	 */
	IInterNetProtTopProjectObj createTopProject( IInterNetProtTopProjectObj Obj );

	/**
	 *	Read a TopProject-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The TopProject-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IInterNetProtTopProjectObj readTopProject( CFDbKeyHash256 pkey );

	/**
	 *	Read a TopProject-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The TopProject-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IInterNetProtTopProjectObj readTopProject( CFDbKeyHash256 pkey,
		boolean forceRead );

	IInterNetProtTopProjectObj readCachedTopProject( CFDbKeyHash256 pkey );

	public void reallyDeepDisposeTopProject( IInterNetProtTopProjectObj obj );

	void deepDisposeTopProject( CFDbKeyHash256 pkey );

	/**
	 *	Internal use only.
	 */
	IInterNetProtTopProjectObj lockTopProject( CFDbKeyHash256 pkey );

	/**
	 *	Return a sorted list of all the TopProject-derived instances in the database.
	 *
	 *	@return	List of IInterNetProtTopProjectObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IInterNetProtTopProjectObj> readAllTopProject();

	/**
	 *	Return a sorted map of all the TopProject-derived instances in the database.
	 *
	 *	@return	List of IInterNetProtTopProjectObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IInterNetProtTopProjectObj> readAllTopProject( boolean forceRead );

	List<IInterNetProtTopProjectObj> readCachedAllTopProject();

	/**
	 *	Get the IInterNetProtTopProjectObj instance for the primary key attributes.
	 *
	 *	@param	Id	The TopProject key attribute of the instance generating the id.
	 *
	 *	@return	IInterNetProtTopProjectObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IInterNetProtTopProjectObj readTopProjectByIdIdx( ICFKeyHash256 Id );

	/**
	 *	Get the IInterNetProtTopProjectObj instance for the primary key attributes.
	 *
	 *	@param	Id	The TopProject key attribute of the instance generating the id.
	 *
	 *	@return	IInterNetProtTopProjectObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IInterNetProtTopProjectObj readTopProjectByIdIdx( ICFKeyHash256 Id,
		boolean forceRead );

	/**
	 *	Get the map of List<IInterNetProtTopProjectObj> instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The TopProject key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IInterNetProtTopProjectObj> cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetProtTopProjectObj> readTopProjectByTenantIdx( ICFKeyHash256 TenantId );

	/**
	 *	Get the map of List<IInterNetProtTopProjectObj> instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The TopProject key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IInterNetProtTopProjectObj> cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetProtTopProjectObj> readTopProjectByTenantIdx( ICFKeyHash256 TenantId,
		boolean forceRead );

	/**
	 *	Get the map of List<IInterNetProtTopProjectObj> instances sorted by their primary keys for the duplicate TopDomainIdx key.
	 *
	 *	@param	TopDomainId	The TopProject key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IInterNetProtTopProjectObj> cached instances sorted by their primary keys for the duplicate TopDomainIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetProtTopProjectObj> readTopProjectByTopDomainIdx( ICFKeyHash256 TopDomainId );

	/**
	 *	Get the map of List<IInterNetProtTopProjectObj> instances sorted by their primary keys for the duplicate TopDomainIdx key.
	 *
	 *	@param	TopDomainId	The TopProject key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IInterNetProtTopProjectObj> cached instances sorted by their primary keys for the duplicate TopDomainIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetProtTopProjectObj> readTopProjectByTopDomainIdx( ICFKeyHash256 TopDomainId,
		boolean forceRead );

	/**
	 *	Get the IInterNetProtTopProjectObj instance for the unique NameIdx key.
	 *
	 *	@param	TopDomainId	The TopProject key attribute of the instance generating the id.
	 *
	 *	@param	Name	The TopProject key attribute of the instance generating the id.
	 *
	 *	@return	IInterNetProtTopProjectObj cached instance for the unique NameIdx key, or
	 *		null if no such instance exists.
	 */
	IInterNetProtTopProjectObj readTopProjectByNameIdx(ICFKeyHash256 TopDomainId,
		String Name );

	/**
	 *	Get the IInterNetProtTopProjectObj instance for the unique NameIdx key.
	 *
	 *	@param	TopDomainId	The TopProject key attribute of the instance generating the id.
	 *
	 *	@param	Name	The TopProject key attribute of the instance generating the id.
	 *
	 *	@return	IInterNetProtTopProjectObj refreshed instance for the unique NameIdx key, or
	 *		null if no such instance exists.
	 */
	IInterNetProtTopProjectObj readTopProjectByNameIdx(ICFKeyHash256 TopDomainId,
		String Name,
		boolean forceRead );

	IInterNetProtTopProjectObj readCachedTopProjectByIdIdx( ICFKeyHash256 Id );

	List<List<IInterNetProtTopProjectObj>> readCachedTopProjectByTenantIdx( ICFKeyHash256 TenantId );

	List<List<IInterNetProtTopProjectObj>> readCachedTopProjectByTopDomainIdx( ICFKeyHash256 TopDomainId );

	IInterNetProtTopProjectObj readCachedTopProjectByNameIdx( ICFKeyHash256 TopDomainId,
		String Name );

	void deepDisposeTopProjectByIdIdx( ICFKeyHash256 Id );

	void deepDisposeTopProjectByTenantIdx( ICFKeyHash256 TenantId );

	void deepDisposeTopProjectByTopDomainIdx( ICFKeyHash256 TopDomainId );

	void deepDisposeTopProjectByNameIdx( ICFKeyHash256 TopDomainId,
		String Name );

	/**
	 *	Internal use only.
	 */
	IInterNetProtTopProjectObj updateTopProject( IInterNetProtTopProjectObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteTopProject( IInterNetProtTopProjectObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	Id	The TopProject key attribute of the instance generating the id.
	 */
	void deleteTopProjectByIdIdx( ICFKeyHash256 Id );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The TopProject key attribute of the instance generating the id.
	 */
	void deleteTopProjectByTenantIdx( ICFKeyHash256 TenantId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TopDomainId	The TopProject key attribute of the instance generating the id.
	 */
	void deleteTopProjectByTopDomainIdx( ICFKeyHash256 TopDomainId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TopDomainId	The TopProject key attribute of the instance generating the id.
	 *
	 *	@param	Name	The TopProject key attribute of the instance generating the id.
	 */
	void deleteTopProjectByNameIdx(ICFKeyHash256 TopDomainId,
		String Name );
}
