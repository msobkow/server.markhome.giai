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

public interface IInterNetPubMinorVersionTableObj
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
	 *	Instantiate a new MinorVersion instance.
	 *
	 *	@return	A new instance.
	 */
	IInterNetPubMinorVersionObj newInstance();

	/**
	 *	Instantiate a new MinorVersion edition of the specified MinorVersion instance.
	 *
	 *	@return	A new edition.
	 */
	IInterNetPubMinorVersionEditObj newEditInstance( IInterNetPubMinorVersionObj orig );

	/**
	 *	Construct an appropriate subclass instance based on the specified class code.
	 *
	 *	@param	backingClassCode	The backing store class code used to identify the proposed instance class.
	 *
	 *	@return	IInterNetPubMinorVersionObj instance, which may be a subclass of a MinorVersion instance.
	 */
	IInterNetPubMinorVersionObj constructByClassCode( int backingClassCode );

	/**
	 *	Internal use only.
	 */
	IInterNetPubMinorVersionObj realiseMinorVersion( IInterNetPubMinorVersionObj Obj );

	/**
	 *	Internal use only.
	 */
	IInterNetPubMinorVersionObj createMinorVersion( IInterNetPubMinorVersionObj Obj );

	/**
	 *	Read a MinorVersion-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The MinorVersion-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IInterNetPubMinorVersionObj readMinorVersion( ICFKeyHash256 pkey );

	/**
	 *	Read a MinorVersion-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The MinorVersion-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IInterNetPubMinorVersionObj readMinorVersion( ICFKeyHash256 pkey,
		boolean forceRead );

	IInterNetPubMinorVersionObj readCachedMinorVersion( ICFKeyHash256 pkey );

	public void reallyDeepDisposeMinorVersion( IInterNetPubMinorVersionObj obj );

	void deepDisposeMinorVersion( ICFKeyHash256 pkey );

	/**
	 *	Internal use only.
	 */
	IInterNetPubMinorVersionObj lockMinorVersion( ICFKeyHash256 pkey );

	/**
	 *	Return a sorted list of all the MinorVersion-derived instances in the database.
	 *
	 *	@return	List of IInterNetPubMinorVersionObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IInterNetPubMinorVersionObj> readAllMinorVersion();

	/**
	 *	Return a sorted map of all the MinorVersion-derived instances in the database.
	 *
	 *	@return	List of IInterNetPubMinorVersionObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IInterNetPubMinorVersionObj> readAllMinorVersion( boolean forceRead );

	List<IInterNetPubMinorVersionObj> readCachedAllMinorVersion();

	/**
	 *	Get the InterNetPubMinorVersionObj instance for the primary key attributes.
	 *
	 *	@param	Id	The MinorVersion key attribute of the instance generating the id.
	 *
	 *	@return	InterNetPubMinorVersionObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IInterNetPubMinorVersionObj readMinorVersionByIdIdx( CFDbKeyHash256 Id );

	/**
	 *	Get the InterNetPubMinorVersionObj instance for the primary key attributes.
	 *
	 *	@param	Id	The MinorVersion key attribute of the instance generating the id.
	 *
	 *	@return	InterNetPubMinorVersionObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IInterNetPubMinorVersionObj readMinorVersionByIdIdx( CFDbKeyHash256 Id,
		boolean forceRead );

	/**
	 *	Get the map of InterNetPubMinorVersionObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The MinorVersion key attribute of the instance generating the id.
	 *
	 *	@return	List of InterNetPubMinorVersionObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetPubMinorVersionObj> readMinorVersionByTenantIdx( CFDbKeyHash256 TenantId );

	/**
	 *	Get the map of InterNetPubMinorVersionObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The MinorVersion key attribute of the instance generating the id.
	 *
	 *	@return	List of InterNetPubMinorVersionObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetPubMinorVersionObj> readMinorVersionByTenantIdx( CFDbKeyHash256 TenantId,
		boolean forceRead );

	/**
	 *	Get the map of InterNetPubMinorVersionObj instances sorted by their primary keys for the duplicate MajorVerIdx key.
	 *
	 *	@param	MajorVersionId	The MinorVersion key attribute of the instance generating the id.
	 *
	 *	@return	List of InterNetPubMinorVersionObj cached instances sorted by their primary keys for the duplicate MajorVerIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetPubMinorVersionObj> readMinorVersionByMajorVerIdx( CFDbKeyHash256 MajorVersionId );

	/**
	 *	Get the map of InterNetPubMinorVersionObj instances sorted by their primary keys for the duplicate MajorVerIdx key.
	 *
	 *	@param	MajorVersionId	The MinorVersion key attribute of the instance generating the id.
	 *
	 *	@return	List of InterNetPubMinorVersionObj cached instances sorted by their primary keys for the duplicate MajorVerIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetPubMinorVersionObj> readMinorVersionByMajorVerIdx( CFDbKeyHash256 MajorVersionId,
		boolean forceRead );

	/**
	 *	Get the InterNetPubMinorVersionObj instance for the unique NameIdx key.
	 *
	 *	@param	MajorVersionId	The MinorVersion key attribute of the instance generating the id.
	 *
	 *	@param	Name	The MinorVersion key attribute of the instance generating the id.
	 *
	 *	@return	InterNetPubMinorVersionObj cached instance for the unique NameIdx key, or
	 *		null if no such instance exists.
	 */
	IInterNetPubMinorVersionObj readMinorVersionByNameIdx(CFDbKeyHash256 MajorVersionId,
		String Name );

	/**
	 *	Get the InterNetPubMinorVersionObj instance for the unique NameIdx key.
	 *
	 *	@param	MajorVersionId	The MinorVersion key attribute of the instance generating the id.
	 *
	 *	@param	Name	The MinorVersion key attribute of the instance generating the id.
	 *
	 *	@return	InterNetPubMinorVersionObj refreshed instance for the unique NameIdx key, or
	 *		null if no such instance exists.
	 */
	IInterNetPubMinorVersionObj readMinorVersionByNameIdx(CFDbKeyHash256 MajorVersionId,
		String Name,
		boolean forceRead );

	IInterNetPubMinorVersionObj readCachedMinorVersionByIdIdx( CFDbKeyHash256 Id );

	List<IInterNetPubMinorVersionObj> readCachedMinorVersionByTenantIdx( CFDbKeyHash256 TenantId );

	List<IInterNetPubMinorVersionObj> readCachedMinorVersionByMajorVerIdx( CFDbKeyHash256 MajorVersionId );

	IInterNetPubMinorVersionObj readCachedMinorVersionByNameIdx( CFDbKeyHash256 MajorVersionId,
		String Name );

	void deepDisposeMinorVersionByIdIdx( CFDbKeyHash256 Id );

	void deepDisposeMinorVersionByTenantIdx( CFDbKeyHash256 TenantId );

	void deepDisposeMinorVersionByMajorVerIdx( CFDbKeyHash256 MajorVersionId );

	void deepDisposeMinorVersionByNameIdx( CFDbKeyHash256 MajorVersionId,
		String Name );

	/**
	 *	Internal use only.
	 */
	IInterNetPubMinorVersionObj updateMinorVersion( IInterNetPubMinorVersionObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteMinorVersion( IInterNetPubMinorVersionObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	Id	The MinorVersion key attribute of the instance generating the id.
	 */
	void deleteMinorVersionByIdIdx( CFDbKeyHash256 Id );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The MinorVersion key attribute of the instance generating the id.
	 */
	void deleteMinorVersionByTenantIdx( CFDbKeyHash256 TenantId );

	/**
	 *	Internal use only.
	 *
	 *	@param	MajorVersionId	The MinorVersion key attribute of the instance generating the id.
	 */
	void deleteMinorVersionByMajorVerIdx( CFDbKeyHash256 MajorVersionId );

	/**
	 *	Internal use only.
	 *
	 *	@param	MajorVersionId	The MinorVersion key attribute of the instance generating the id.
	 *
	 *	@param	Name	The MinorVersion key attribute of the instance generating the id.
	 */
	void deleteMinorVersionByNameIdx(CFDbKeyHash256 MajorVersionId,
		String Name );
}
