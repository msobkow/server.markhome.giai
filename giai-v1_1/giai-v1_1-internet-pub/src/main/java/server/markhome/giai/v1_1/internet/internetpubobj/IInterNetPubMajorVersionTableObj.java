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

public interface IInterNetPubMajorVersionTableObj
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
	 *	Instantiate a new MajorVersion instance.
	 *
	 *	@return	A new instance.
	 */
	IInterNetPubMajorVersionObj newInstance();

	/**
	 *	Instantiate a new MajorVersion edition of the specified MajorVersion instance.
	 *
	 *	@return	A new edition.
	 */
	IInterNetPubMajorVersionEditObj newEditInstance( IInterNetPubMajorVersionObj orig );

	/**
	 *	Construct an appropriate subclass instance based on the specified class code.
	 *
	 *	@param	backingClassCode	The backing store class code used to identify the proposed instance class.
	 *
	 *	@return	IInterNetPubMajorVersionObj instance, which may be a subclass of a MajorVersion instance.
	 */
	IInterNetPubMajorVersionObj constructByClassCode( int backingClassCode );

	/**
	 *	Internal use only.
	 */
	IInterNetPubMajorVersionObj realiseMajorVersion( IInterNetPubMajorVersionObj Obj );

	/**
	 *	Internal use only.
	 */
	IInterNetPubMajorVersionObj createMajorVersion( IInterNetPubMajorVersionObj Obj );

	/**
	 *	Read a MajorVersion-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The MajorVersion-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IInterNetPubMajorVersionObj readMajorVersion( ICFKeyHash256 pkey );

	/**
	 *	Read a MajorVersion-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The MajorVersion-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IInterNetPubMajorVersionObj readMajorVersion( ICFKeyHash256 pkey,
		boolean forceRead );

	IInterNetPubMajorVersionObj readCachedMajorVersion( ICFKeyHash256 pkey );

	public void reallyDeepDisposeMajorVersion( IInterNetPubMajorVersionObj obj );

	void deepDisposeMajorVersion( ICFKeyHash256 pkey );

	/**
	 *	Internal use only.
	 */
	IInterNetPubMajorVersionObj lockMajorVersion( ICFKeyHash256 pkey );

	/**
	 *	Return a sorted list of all the MajorVersion-derived instances in the database.
	 *
	 *	@return	List of IInterNetPubMajorVersionObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IInterNetPubMajorVersionObj> readAllMajorVersion();

	/**
	 *	Return a sorted map of all the MajorVersion-derived instances in the database.
	 *
	 *	@return	List of IInterNetPubMajorVersionObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IInterNetPubMajorVersionObj> readAllMajorVersion( boolean forceRead );

	List<IInterNetPubMajorVersionObj> readCachedAllMajorVersion();

	/**
	 *	Get the InterNetPubMajorVersionObj instance for the primary key attributes.
	 *
	 *	@param	Id	The MajorVersion key attribute of the instance generating the id.
	 *
	 *	@return	InterNetPubMajorVersionObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IInterNetPubMajorVersionObj readMajorVersionByIdIdx( CFDbKeyHash256 Id );

	/**
	 *	Get the InterNetPubMajorVersionObj instance for the primary key attributes.
	 *
	 *	@param	Id	The MajorVersion key attribute of the instance generating the id.
	 *
	 *	@return	InterNetPubMajorVersionObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IInterNetPubMajorVersionObj readMajorVersionByIdIdx( CFDbKeyHash256 Id,
		boolean forceRead );

	/**
	 *	Get the map of InterNetPubMajorVersionObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The MajorVersion key attribute of the instance generating the id.
	 *
	 *	@return	List of InterNetPubMajorVersionObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetPubMajorVersionObj> readMajorVersionByTenantIdx( CFDbKeyHash256 TenantId );

	/**
	 *	Get the map of InterNetPubMajorVersionObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The MajorVersion key attribute of the instance generating the id.
	 *
	 *	@return	List of InterNetPubMajorVersionObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetPubMajorVersionObj> readMajorVersionByTenantIdx( CFDbKeyHash256 TenantId,
		boolean forceRead );

	/**
	 *	Get the map of InterNetPubMajorVersionObj instances sorted by their primary keys for the duplicate SubProjectIdx key.
	 *
	 *	@param	SubProjectId	The MajorVersion key attribute of the instance generating the id.
	 *
	 *	@return	List of InterNetPubMajorVersionObj cached instances sorted by their primary keys for the duplicate SubProjectIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetPubMajorVersionObj> readMajorVersionBySubProjectIdx( CFDbKeyHash256 SubProjectId );

	/**
	 *	Get the map of InterNetPubMajorVersionObj instances sorted by their primary keys for the duplicate SubProjectIdx key.
	 *
	 *	@param	SubProjectId	The MajorVersion key attribute of the instance generating the id.
	 *
	 *	@return	List of InterNetPubMajorVersionObj cached instances sorted by their primary keys for the duplicate SubProjectIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetPubMajorVersionObj> readMajorVersionBySubProjectIdx( CFDbKeyHash256 SubProjectId,
		boolean forceRead );

	/**
	 *	Get the InterNetPubMajorVersionObj instance for the unique NameIdx key.
	 *
	 *	@param	SubProjectId	The MajorVersion key attribute of the instance generating the id.
	 *
	 *	@param	Name	The MajorVersion key attribute of the instance generating the id.
	 *
	 *	@return	InterNetPubMajorVersionObj cached instance for the unique NameIdx key, or
	 *		null if no such instance exists.
	 */
	IInterNetPubMajorVersionObj readMajorVersionByNameIdx(CFDbKeyHash256 SubProjectId,
		String Name );

	/**
	 *	Get the InterNetPubMajorVersionObj instance for the unique NameIdx key.
	 *
	 *	@param	SubProjectId	The MajorVersion key attribute of the instance generating the id.
	 *
	 *	@param	Name	The MajorVersion key attribute of the instance generating the id.
	 *
	 *	@return	InterNetPubMajorVersionObj refreshed instance for the unique NameIdx key, or
	 *		null if no such instance exists.
	 */
	IInterNetPubMajorVersionObj readMajorVersionByNameIdx(CFDbKeyHash256 SubProjectId,
		String Name,
		boolean forceRead );

	IInterNetPubMajorVersionObj readCachedMajorVersionByIdIdx( CFDbKeyHash256 Id );

	List<IInterNetPubMajorVersionObj> readCachedMajorVersionByTenantIdx( CFDbKeyHash256 TenantId );

	List<IInterNetPubMajorVersionObj> readCachedMajorVersionBySubProjectIdx( CFDbKeyHash256 SubProjectId );

	IInterNetPubMajorVersionObj readCachedMajorVersionByNameIdx( CFDbKeyHash256 SubProjectId,
		String Name );

	void deepDisposeMajorVersionByIdIdx( CFDbKeyHash256 Id );

	void deepDisposeMajorVersionByTenantIdx( CFDbKeyHash256 TenantId );

	void deepDisposeMajorVersionBySubProjectIdx( CFDbKeyHash256 SubProjectId );

	void deepDisposeMajorVersionByNameIdx( CFDbKeyHash256 SubProjectId,
		String Name );

	/**
	 *	Internal use only.
	 */
	IInterNetPubMajorVersionObj updateMajorVersion( IInterNetPubMajorVersionObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteMajorVersion( IInterNetPubMajorVersionObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	Id	The MajorVersion key attribute of the instance generating the id.
	 */
	void deleteMajorVersionByIdIdx( CFDbKeyHash256 Id );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The MajorVersion key attribute of the instance generating the id.
	 */
	void deleteMajorVersionByTenantIdx( CFDbKeyHash256 TenantId );

	/**
	 *	Internal use only.
	 *
	 *	@param	SubProjectId	The MajorVersion key attribute of the instance generating the id.
	 */
	void deleteMajorVersionBySubProjectIdx( CFDbKeyHash256 SubProjectId );

	/**
	 *	Internal use only.
	 *
	 *	@param	SubProjectId	The MajorVersion key attribute of the instance generating the id.
	 *
	 *	@param	Name	The MajorVersion key attribute of the instance generating the id.
	 */
	void deleteMajorVersionByNameIdx(CFDbKeyHash256 SubProjectId,
		String Name );
}
