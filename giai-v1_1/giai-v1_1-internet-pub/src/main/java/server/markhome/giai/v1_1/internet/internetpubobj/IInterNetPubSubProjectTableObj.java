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

public interface IInterNetPubSubProjectTableObj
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
	 *	Instantiate a new SubProject instance.
	 *
	 *	@return	A new instance.
	 */
	IInterNetPubSubProjectObj newInstance();

	/**
	 *	Instantiate a new SubProject edition of the specified SubProject instance.
	 *
	 *	@return	A new edition.
	 */
	IInterNetPubSubProjectEditObj newEditInstance( IInterNetPubSubProjectObj orig );

	/**
	 *	Construct an appropriate subclass instance based on the specified class code.
	 *
	 *	@param	backingClassCode	The backing store class code used to identify the proposed instance class.
	 *
	 *	@return	IInterNetPubSubProjectObj instance, which may be a subclass of a SubProject instance.
	 */
	IInterNetPubSubProjectObj constructByClassCode( int backingClassCode );

	/**
	 *	Internal use only.
	 */
	IInterNetPubSubProjectObj realiseSubProject( IInterNetPubSubProjectObj Obj );

	/**
	 *	Internal use only.
	 */
	IInterNetPubSubProjectObj createSubProject( IInterNetPubSubProjectObj Obj );

	/**
	 *	Read a SubProject-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The SubProject-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IInterNetPubSubProjectObj readSubProject( ICFKeyHash256 pkey );

	/**
	 *	Read a SubProject-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The SubProject-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IInterNetPubSubProjectObj readSubProject( ICFKeyHash256 pkey,
		boolean forceRead );

	IInterNetPubSubProjectObj readCachedSubProject( ICFKeyHash256 pkey );

	public void reallyDeepDisposeSubProject( IInterNetPubSubProjectObj obj );

	void deepDisposeSubProject( ICFKeyHash256 pkey );

	/**
	 *	Internal use only.
	 */
	IInterNetPubSubProjectObj lockSubProject( ICFKeyHash256 pkey );

	/**
	 *	Return a sorted list of all the SubProject-derived instances in the database.
	 *
	 *	@return	List of IInterNetPubSubProjectObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IInterNetPubSubProjectObj> readAllSubProject();

	/**
	 *	Return a sorted map of all the SubProject-derived instances in the database.
	 *
	 *	@return	List of IInterNetPubSubProjectObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IInterNetPubSubProjectObj> readAllSubProject( boolean forceRead );

	List<IInterNetPubSubProjectObj> readCachedAllSubProject();

	/**
	 *	Get the InterNetPubSubProjectObj instance for the primary key attributes.
	 *
	 *	@param	Id	The SubProject key attribute of the instance generating the id.
	 *
	 *	@return	InterNetPubSubProjectObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IInterNetPubSubProjectObj readSubProjectByIdIdx( CFDbKeyHash256 Id );

	/**
	 *	Get the InterNetPubSubProjectObj instance for the primary key attributes.
	 *
	 *	@param	Id	The SubProject key attribute of the instance generating the id.
	 *
	 *	@return	InterNetPubSubProjectObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IInterNetPubSubProjectObj readSubProjectByIdIdx( CFDbKeyHash256 Id,
		boolean forceRead );

	/**
	 *	Get the map of InterNetPubSubProjectObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The SubProject key attribute of the instance generating the id.
	 *
	 *	@return	List of InterNetPubSubProjectObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetPubSubProjectObj> readSubProjectByTenantIdx( CFDbKeyHash256 TenantId );

	/**
	 *	Get the map of InterNetPubSubProjectObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The SubProject key attribute of the instance generating the id.
	 *
	 *	@return	List of InterNetPubSubProjectObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetPubSubProjectObj> readSubProjectByTenantIdx( CFDbKeyHash256 TenantId,
		boolean forceRead );

	/**
	 *	Get the map of InterNetPubSubProjectObj instances sorted by their primary keys for the duplicate TopProjectIdx key.
	 *
	 *	@param	TopProjectId	The SubProject key attribute of the instance generating the id.
	 *
	 *	@return	List of InterNetPubSubProjectObj cached instances sorted by their primary keys for the duplicate TopProjectIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetPubSubProjectObj> readSubProjectByTopProjectIdx( CFDbKeyHash256 TopProjectId );

	/**
	 *	Get the map of InterNetPubSubProjectObj instances sorted by their primary keys for the duplicate TopProjectIdx key.
	 *
	 *	@param	TopProjectId	The SubProject key attribute of the instance generating the id.
	 *
	 *	@return	List of InterNetPubSubProjectObj cached instances sorted by their primary keys for the duplicate TopProjectIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetPubSubProjectObj> readSubProjectByTopProjectIdx( CFDbKeyHash256 TopProjectId,
		boolean forceRead );

	/**
	 *	Get the InterNetPubSubProjectObj instance for the unique NameIdx key.
	 *
	 *	@param	TopProjectId	The SubProject key attribute of the instance generating the id.
	 *
	 *	@param	Name	The SubProject key attribute of the instance generating the id.
	 *
	 *	@return	InterNetPubSubProjectObj cached instance for the unique NameIdx key, or
	 *		null if no such instance exists.
	 */
	IInterNetPubSubProjectObj readSubProjectByNameIdx(CFDbKeyHash256 TopProjectId,
		String Name );

	/**
	 *	Get the InterNetPubSubProjectObj instance for the unique NameIdx key.
	 *
	 *	@param	TopProjectId	The SubProject key attribute of the instance generating the id.
	 *
	 *	@param	Name	The SubProject key attribute of the instance generating the id.
	 *
	 *	@return	InterNetPubSubProjectObj refreshed instance for the unique NameIdx key, or
	 *		null if no such instance exists.
	 */
	IInterNetPubSubProjectObj readSubProjectByNameIdx(CFDbKeyHash256 TopProjectId,
		String Name,
		boolean forceRead );

	IInterNetPubSubProjectObj readCachedSubProjectByIdIdx( CFDbKeyHash256 Id );

	List<IInterNetPubSubProjectObj> readCachedSubProjectByTenantIdx( CFDbKeyHash256 TenantId );

	List<IInterNetPubSubProjectObj> readCachedSubProjectByTopProjectIdx( CFDbKeyHash256 TopProjectId );

	IInterNetPubSubProjectObj readCachedSubProjectByNameIdx( CFDbKeyHash256 TopProjectId,
		String Name );

	void deepDisposeSubProjectByIdIdx( CFDbKeyHash256 Id );

	void deepDisposeSubProjectByTenantIdx( CFDbKeyHash256 TenantId );

	void deepDisposeSubProjectByTopProjectIdx( CFDbKeyHash256 TopProjectId );

	void deepDisposeSubProjectByNameIdx( CFDbKeyHash256 TopProjectId,
		String Name );

	/**
	 *	Internal use only.
	 */
	IInterNetPubSubProjectObj updateSubProject( IInterNetPubSubProjectObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteSubProject( IInterNetPubSubProjectObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	Id	The SubProject key attribute of the instance generating the id.
	 */
	void deleteSubProjectByIdIdx( CFDbKeyHash256 Id );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The SubProject key attribute of the instance generating the id.
	 */
	void deleteSubProjectByTenantIdx( CFDbKeyHash256 TenantId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TopProjectId	The SubProject key attribute of the instance generating the id.
	 */
	void deleteSubProjectByTopProjectIdx( CFDbKeyHash256 TopProjectId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TopProjectId	The SubProject key attribute of the instance generating the id.
	 *
	 *	@param	Name	The SubProject key attribute of the instance generating the id.
	 */
	void deleteSubProjectByNameIdx(CFDbKeyHash256 TopProjectId,
		String Name );
}
