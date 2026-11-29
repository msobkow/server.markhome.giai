// Description: Java 25 Protected Table Object interface for SecureProt.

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
import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.secure.secureprot.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;

public interface ISecureProtSecSysGrpIncTableObj
{
	public ISecureProtSchemaObj getSchema();
	public void setSchema( ISecureProtSchemaObj value );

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
	 *	Instantiate a new SecSysGrpInc instance.
	 *
	 *	@return	A new instance.
	 */
	ISecureProtSecSysGrpIncObj newInstance();

	/**
	 *	Instantiate a new SecSysGrpInc edition of the specified SecSysGrpInc instance.
	 *
	 *	@return	A new edition.
	 */
	ISecureProtSecSysGrpIncEditObj newEditInstance( ISecureProtSecSysGrpIncObj orig );

	/**
	 *	Construct an appropriate subclass instance based on the specified class code.
	 *
	 *	@param	backingClassCode	The backing store class code used to identify the proposed instance class.
	 *
	 *	@return	ISecureProtSecSysGrpIncEditObj instance, which may be a subclass of a SecSysGrpInc instance.
	 */
	ISecureProtSecSysGrpIncObj constructByClassCode( int backingClassCode );

	/**
	 *	Internal use only.
	 */
	ISecureProtSecSysGrpIncObj realiseSecSysGrpInc( ISecureProtSecSysGrpIncObj Obj );

	/**
	 *	Internal use only.
	 */
	ISecureProtSecSysGrpIncObj createSecSysGrpInc( ISecureProtSecSysGrpIncObj Obj );

	/**
	 *	Read a SecSysGrpInc-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The SecSysGrpInc-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ISecureProtSecSysGrpIncObj readSecSysGrpInc( ISecureProtSecSysGrpIncPKey pkey );

	/**
	 *	Read a SecSysGrpInc-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The SecSysGrpInc-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ISecureProtSecSysGrpIncObj readSecSysGrpInc( ISecureProtSecSysGrpIncPKey pkey,
		boolean forceRead );

	/**
	 *	Read a SecSysGrpInc-derived instance by it's primary key.
	 *
	 *	@return	The SecSysGrpInc-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ISecureProtSecSysGrpIncObj readSecSysGrpInc( ICFKeyHash256 SecSysGrpId,
		String InclName );

	/**
	 *	Read a SecSysGrpInc-derived instance by it's primary key.
	 *
	 *	@return	The SecSysGrpInc-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ISecureProtSecSysGrpIncObj readSecSysGrpInc( ICFKeyHash256 SecSysGrpId,
		String InclName,
		boolean forceRead );

	ISecureProtSecSysGrpIncObj readCachedSecSysGrpInc( ISecureProtSecSysGrpIncPKey pkey );

	public void reallyDeepDisposeSecSysGrpInc( ISecureProtSecSysGrpIncObj obj );

	void deepDisposeSecSysGrpInc( ISecureProtSecSysGrpIncPKey pkey );

	/**
	 *	Internal use only.
	 */
	ISecureProtSecSysGrpIncObj lockSecSysGrpInc( ISecureProtSecSysGrpIncPKey pkey );

	/**
	 *	Return a sorted list of all the SecSysGrpInc-derived instances in the database.
	 *
	 *	@return	List of ISecureProtSecSysGrpIncObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<ISecureProtSecSysGrpIncObj> readAllSecSysGrpInc();

	/**
	 *	Return a sorted map of all the SecSysGrpInc-derived instances in the database.
	 *
	 *	@return	List of ISecureProtSecSysGrpIncObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<ISecureProtSecSysGrpIncObj> readAllSecSysGrpInc( boolean forceRead );

	List<ISecureProtSecSysGrpIncObj> readCachedAllSecSysGrpInc();

	/**
	 *	Get the ISecureProtSecSysGrpIncObj instance for the primary key attributes.
	 *
	 *	@param	SecSysGrpId	The SecSysGrpInc key attribute of the instance generating the id.
	 *
	 *	@param	InclName	The SecSysGrpInc key attribute of the instance generating the id.
	 *
	 *	@return	ISecureProtSecSysGrpIncObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	ISecureProtSecSysGrpIncObj readSecSysGrpIncByIdIdx( ICFKeyHash256 SecSysGrpId,
		String InclName );

	/**
	 *	Get the ISecureProtSecSysGrpIncObj instance for the primary key attributes.
	 *
	 *	@param	SecSysGrpId	The SecSysGrpInc key attribute of the instance generating the id.
	 *
	 *	@param	InclName	The SecSysGrpInc key attribute of the instance generating the id.
	 *
	 *	@return	ISecureProtSecSysGrpIncObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	ISecureProtSecSysGrpIncObj readSecSysGrpIncByIdIdx( ICFKeyHash256 SecSysGrpId,
		String InclName,
		boolean forceRead );

	/**
	 *	Get the map of List<ISecureProtSecSysGrpIncObj> instances sorted by their primary keys for the duplicate SysGrpIdx key.
	 *
	 *	@param	SecSysGrpId	The SecSysGrpInc key attribute of the instance generating the id.
	 *
	 *	@return	List of List<ISecureProtSecSysGrpIncObj> cached instances sorted by their primary keys for the duplicate SysGrpIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureProtSecSysGrpIncObj> readSecSysGrpIncBySysGrpIdx( ICFKeyHash256 SecSysGrpId );

	/**
	 *	Get the map of List<ISecureProtSecSysGrpIncObj> instances sorted by their primary keys for the duplicate SysGrpIdx key.
	 *
	 *	@param	SecSysGrpId	The SecSysGrpInc key attribute of the instance generating the id.
	 *
	 *	@return	List of List<ISecureProtSecSysGrpIncObj> cached instances sorted by their primary keys for the duplicate SysGrpIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureProtSecSysGrpIncObj> readSecSysGrpIncBySysGrpIdx( ICFKeyHash256 SecSysGrpId,
		boolean forceRead );

	/**
	 *	Get the map of List<ISecureProtSecSysGrpIncObj> instances sorted by their primary keys for the duplicate NameIdx key.
	 *
	 *	@param	InclName	The SecSysGrpInc key attribute of the instance generating the id.
	 *
	 *	@return	List of List<ISecureProtSecSysGrpIncObj> cached instances sorted by their primary keys for the duplicate NameIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureProtSecSysGrpIncObj> readSecSysGrpIncByNameIdx( String InclName );

	/**
	 *	Get the map of List<ISecureProtSecSysGrpIncObj> instances sorted by their primary keys for the duplicate NameIdx key.
	 *
	 *	@param	InclName	The SecSysGrpInc key attribute of the instance generating the id.
	 *
	 *	@return	List of List<ISecureProtSecSysGrpIncObj> cached instances sorted by their primary keys for the duplicate NameIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureProtSecSysGrpIncObj> readSecSysGrpIncByNameIdx( String InclName,
		boolean forceRead );

	ISecureProtSecSysGrpIncObj readCachedSecSysGrpIncByIdIdx( ICFKeyHash256 SecSysGrpId,
		String InclName );

	List<List<ISecureProtSecSysGrpIncObj>> readCachedSecSysGrpIncBySysGrpIdx( ICFKeyHash256 SecSysGrpId );

	List<List<ISecureProtSecSysGrpIncObj>> readCachedSecSysGrpIncByNameIdx( String InclName );

	void deepDisposeSecSysGrpIncByIdIdx( ICFKeyHash256 SecSysGrpId,
		String InclName );

	void deepDisposeSecSysGrpIncBySysGrpIdx( ICFKeyHash256 SecSysGrpId );

	void deepDisposeSecSysGrpIncByNameIdx( String InclName );

	/**
	 *	Internal use only.
	 */
	ISecureProtSecSysGrpIncObj updateSecSysGrpInc( ISecureProtSecSysGrpIncObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteSecSysGrpInc( ISecureProtSecSysGrpIncObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	SecSysGrpId	The SecSysGrpInc key attribute of the instance generating the id.
	 *
	 *	@param	InclName	The SecSysGrpInc key attribute of the instance generating the id.
	 */
	void deleteSecSysGrpIncByIdIdx( ICFKeyHash256 SecSysGrpId,
		String InclName );

	/**
	 *	Internal use only.
	 *
	 *	@param	SecSysGrpId	The SecSysGrpInc key attribute of the instance generating the id.
	 */
	void deleteSecSysGrpIncBySysGrpIdx( ICFKeyHash256 SecSysGrpId );

	/**
	 *	Internal use only.
	 *
	 *	@param	InclName	The SecSysGrpInc key attribute of the instance generating the id.
	 */
	void deleteSecSysGrpIncByNameIdx( String InclName );
}
