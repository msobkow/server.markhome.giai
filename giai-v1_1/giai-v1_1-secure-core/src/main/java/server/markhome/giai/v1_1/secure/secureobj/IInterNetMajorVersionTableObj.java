// Description: Java 25 Table Object interface for InterNet.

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

package server.markhome.giai.v1_1.secure.secureobj;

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
import server.markhome.giai.v1_1.internet.internet.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.internet.internetprotobj.*;

public interface IInterNetMajorVersionTableObj
{
	public IInterNetSchemaObj getSchema();
	public void setSchema( IInterNetSchemaObj value );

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
	IInterNetMajorVersionObj newInstance();

	/**
	 *	Instantiate a new MajorVersion edition of the specified MajorVersion instance.
	 *
	 *	@return	A new edition.
	 */
	IInterNetMajorVersionEditObj newEditInstance( IInterNetMajorVersionObj orig );

	/**
	 *	Construct an appropriate subclass instance based on the specified class code.
	 *
	 *	@param	backingClassCode	The backing store class code used to identify the proposed instance class.
	 *
	 *	@return	IInterNetMajorVersionObj instance, which may be a subclass of a MajorVersion instance.
	 */
	IInterNetMajorVersionObj constructByClassCode( int backingClassCode );

	/**
	 *	Internal use only.
	 */
	IInterNetMajorVersionObj realiseMajorVersion( IInterNetMajorVersionObj Obj );

	/**
	 *	Internal use only.
	 */
	IInterNetMajorVersionObj createMajorVersion( IInterNetMajorVersionObj Obj );

	/**
	 *	Read a MajorVersion-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The MajorVersion-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IInterNetMajorVersionObj readMajorVersion( $implCommaIJavaOptAtomType$ pkey );

	/**
	 *	Read a MajorVersion-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The MajorVersion-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IInterNetMajorVersionObj readMajorVersion( $implCommaIJavaOptAtomType$ pkey,
		boolean forceRead );

	IInterNetMajorVersionObj readCachedMajorVersion( $implCommaIJavaOptAtomType$ pkey );

	public void reallyDeepDisposeMajorVersion( IInterNetMajorVersionObj obj );

	void deepDisposeMajorVersion( $implCommaIJavaOptAtomType$ pkey );

	/**
	 *	Internal use only.
	 */
	IInterNetMajorVersionObj lockMajorVersion( $implCommaIJavaOptAtomType$ pkey );

	/**
	 *	Return a sorted list of all the MajorVersion-derived instances in the database.
	 *
	 *	@return	List of IInterNetMajorVersionObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IInterNetMajorVersionObj> readAllMajorVersion();

	/**
	 *	Return a sorted map of all the MajorVersion-derived instances in the database.
	 *
	 *	@return	List of IInterNetMajorVersionObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IInterNetMajorVersionObj> readAllMajorVersion( boolean forceRead );

	List<IInterNetMajorVersionObj> readCachedAllMajorVersion();

	/**
	 *	Get the InterNetMajorVersionObj instance for the primary key attributes.
	 *
	 *	@param	Id	The MajorVersion key attribute of the instance generating the id.
	 *
	 *	@return	InterNetMajorVersionObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IInterNetMajorVersionObj readMajorVersionByIdIdx( ICFKeyHash256 Id );

	/**
	 *	Get the InterNetMajorVersionObj instance for the primary key attributes.
	 *
	 *	@param	Id	The MajorVersion key attribute of the instance generating the id.
	 *
	 *	@return	InterNetMajorVersionObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IInterNetMajorVersionObj readMajorVersionByIdIdx( ICFKeyHash256 Id,
		boolean forceRead );

	/**
	 *	Get the map of InterNetMajorVersionObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The MajorVersion key attribute of the instance generating the id.
	 *
	 *	@return	List of InterNetMajorVersionObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetMajorVersionObj> readMajorVersionByTenantIdx( ICFKeyHash256 TenantId );

	/**
	 *	Get the map of InterNetMajorVersionObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The MajorVersion key attribute of the instance generating the id.
	 *
	 *	@return	List of InterNetMajorVersionObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetMajorVersionObj> readMajorVersionByTenantIdx( ICFKeyHash256 TenantId,
		boolean forceRead );

	/**
	 *	Get the map of InterNetMajorVersionObj instances sorted by their primary keys for the duplicate SubProjectIdx key.
	 *
	 *	@param	SubProjectId	The MajorVersion key attribute of the instance generating the id.
	 *
	 *	@return	List of InterNetMajorVersionObj cached instances sorted by their primary keys for the duplicate SubProjectIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetMajorVersionObj> readMajorVersionBySubProjectIdx( ICFKeyHash256 SubProjectId );

	/**
	 *	Get the map of InterNetMajorVersionObj instances sorted by their primary keys for the duplicate SubProjectIdx key.
	 *
	 *	@param	SubProjectId	The MajorVersion key attribute of the instance generating the id.
	 *
	 *	@return	List of InterNetMajorVersionObj cached instances sorted by their primary keys for the duplicate SubProjectIdx key,
	 *		which may be an empty set.
	 */
	List<IInterNetMajorVersionObj> readMajorVersionBySubProjectIdx( ICFKeyHash256 SubProjectId,
		boolean forceRead );

	/**
	 *	Get the InterNetMajorVersionObj instance for the unique NameIdx key.
	 *
	 *	@param	SubProjectId	The MajorVersion key attribute of the instance generating the id.
	 *
	 *	@param	Name	The MajorVersion key attribute of the instance generating the id.
	 *
	 *	@return	InterNetMajorVersionObj cached instance for the unique NameIdx key, or
	 *		null if no such instance exists.
	 */
	IInterNetMajorVersionObj readMajorVersionByNameIdx(ICFKeyHash256 SubProjectId,
		String Name );

	/**
	 *	Get the InterNetMajorVersionObj instance for the unique NameIdx key.
	 *
	 *	@param	SubProjectId	The MajorVersion key attribute of the instance generating the id.
	 *
	 *	@param	Name	The MajorVersion key attribute of the instance generating the id.
	 *
	 *	@return	InterNetMajorVersionObj refreshed instance for the unique NameIdx key, or
	 *		null if no such instance exists.
	 */
	IInterNetMajorVersionObj readMajorVersionByNameIdx(ICFKeyHash256 SubProjectId,
		String Name,
		boolean forceRead );

	IInterNetMajorVersionObj readCachedMajorVersionByIdIdx( ICFKeyHash256 Id );

	List<IInterNetMajorVersionObj> readCachedMajorVersionByTenantIdx( ICFKeyHash256 TenantId );

	List<IInterNetMajorVersionObj> readCachedMajorVersionBySubProjectIdx( ICFKeyHash256 SubProjectId );

	IInterNetMajorVersionObj readCachedMajorVersionByNameIdx( ICFKeyHash256 SubProjectId,
		String Name );

	void deepDisposeMajorVersionByIdIdx( ICFKeyHash256 Id );

	void deepDisposeMajorVersionByTenantIdx( ICFKeyHash256 TenantId );

	void deepDisposeMajorVersionBySubProjectIdx( ICFKeyHash256 SubProjectId );

	void deepDisposeMajorVersionByNameIdx( ICFKeyHash256 SubProjectId,
		String Name );

	/**
	 *	Internal use only.
	 */
	IInterNetMajorVersionObj updateMajorVersion( IInterNetMajorVersionObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteMajorVersion( IInterNetMajorVersionObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	Id	The MajorVersion key attribute of the instance generating the id.
	 */
	void deleteMajorVersionByIdIdx( ICFKeyHash256 Id );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The MajorVersion key attribute of the instance generating the id.
	 */
	void deleteMajorVersionByTenantIdx( ICFKeyHash256 TenantId );

	/**
	 *	Internal use only.
	 *
	 *	@param	SubProjectId	The MajorVersion key attribute of the instance generating the id.
	 */
	void deleteMajorVersionBySubProjectIdx( ICFKeyHash256 SubProjectId );

	/**
	 *	Internal use only.
	 *
	 *	@param	SubProjectId	The MajorVersion key attribute of the instance generating the id.
	 *
	 *	@param	Name	The MajorVersion key attribute of the instance generating the id.
	 */
	void deleteMajorVersionByNameIdx(ICFKeyHash256 SubProjectId,
		String Name );
}
