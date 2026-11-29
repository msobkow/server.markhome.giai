// Description: Java 25 Table Object interface for Secure.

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
import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.secure.secureprot.*;
import server.markhome.giai.v1_1.secure.secure.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.secure.secureprotobj.*;

public interface ISecureSecTentRoleMembTableObj
{
	public ISecureSchemaObj getSchema();
	public void setSchema( ISecureSchemaObj value );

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
	 *	Instantiate a new SecTentRoleMemb instance.
	 *
	 *	@return	A new instance.
	 */
	ISecureSecTentRoleMembObj newInstance();

	/**
	 *	Instantiate a new SecTentRoleMemb edition of the specified SecTentRoleMemb instance.
	 *
	 *	@return	A new edition.
	 */
	ISecureSecTentRoleMembEditObj newEditInstance( ISecureSecTentRoleMembObj orig );

	/**
	 *	Construct an appropriate subclass instance based on the specified class code.
	 *
	 *	@param	backingClassCode	The backing store class code used to identify the proposed instance class.
	 *
	 *	@return	ISecureSecTentRoleMembObj instance, which may be a subclass of a SecTentRoleMemb instance.
	 */
	ISecureSecTentRoleMembObj constructByClassCode( int backingClassCode );

	/**
	 *	Internal use only.
	 */
	ISecureSecTentRoleMembObj realiseSecTentRoleMemb( ISecureSecTentRoleMembObj Obj );

	/**
	 *	Internal use only.
	 */
	ISecureSecTentRoleMembObj createSecTentRoleMemb( ISecureSecTentRoleMembObj Obj );

	/**
	 *	Read a SecTentRoleMemb-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The SecTentRoleMemb-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ISecureSecTentRoleMembObj readSecTentRoleMemb( ISecureSecTentRoleMembPKey pkey );

	/**
	 *	Read a SecTentRoleMemb-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The SecTentRoleMemb-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ISecureSecTentRoleMembObj readSecTentRoleMemb( ISecureSecTentRoleMembPKey pkey,
		boolean forceRead );

	/**
	 *	Read a SecTentRoleMemb-derived instance by it's primary key.
	 *
	 *	@return	The SecTentRoleMemb-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ISecureSecTentRoleMembObj readSecTentRoleMemb( ICFKeyHash256 SecTentRoleId,
		String LoginId );

	/**
	 *	Read a SecTentRoleMemb-derived instance by it's primary key.
	 *
	 *	@return	The SecTentRoleMemb-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ISecureSecTentRoleMembObj readSecTentRoleMemb( ICFKeyHash256 SecTentRoleId,
		String LoginId,
		boolean forceRead );

	ISecureSecTentRoleMembObj readCachedSecTentRoleMemb( ISecureSecTentRoleMembPKey pkey );

	public void reallyDeepDisposeSecTentRoleMemb( ISecureSecTentRoleMembObj obj );

	void deepDisposeSecTentRoleMemb( ISecureSecTentRoleMembPKey pkey );

	/**
	 *	Internal use only.
	 */
	ISecureSecTentRoleMembObj lockSecTentRoleMemb( ISecureSecTentRoleMembPKey pkey );

	/**
	 *	Return a sorted list of all the SecTentRoleMemb-derived instances in the database.
	 *
	 *	@return	List of ISecureSecTentRoleMembObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<ISecureSecTentRoleMembObj> readAllSecTentRoleMemb();

	/**
	 *	Return a sorted map of all the SecTentRoleMemb-derived instances in the database.
	 *
	 *	@return	List of ISecureSecTentRoleMembObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<ISecureSecTentRoleMembObj> readAllSecTentRoleMemb( boolean forceRead );

	List<ISecureSecTentRoleMembObj> readCachedAllSecTentRoleMemb();

	/**
	 *	Get the SecureSecTentRoleMembObj instance for the primary key attributes.
	 *
	 *	@param	SecTentRoleId	The SecTentRoleMemb key attribute of the instance generating the id.
	 *
	 *	@param	LoginId	The SecTentRoleMemb key attribute of the instance generating the id.
	 *
	 *	@return	SecureSecTentRoleMembObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	ISecureSecTentRoleMembObj readSecTentRoleMembByIdIdx( ICFKeyHash256 SecTentRoleId,
		String LoginId );

	/**
	 *	Get the SecureSecTentRoleMembObj instance for the primary key attributes.
	 *
	 *	@param	SecTentRoleId	The SecTentRoleMemb key attribute of the instance generating the id.
	 *
	 *	@param	LoginId	The SecTentRoleMemb key attribute of the instance generating the id.
	 *
	 *	@return	SecureSecTentRoleMembObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	ISecureSecTentRoleMembObj readSecTentRoleMembByIdIdx( ICFKeyHash256 SecTentRoleId,
		String LoginId,
		boolean forceRead );

	/**
	 *	Get the map of SecureSecTentRoleMembObj instances sorted by their primary keys for the duplicate TentRoleIdx key.
	 *
	 *	@param	SecTentRoleId	The SecTentRoleMemb key attribute of the instance generating the id.
	 *
	 *	@return	List of SecureSecTentRoleMembObj cached instances sorted by their primary keys for the duplicate TentRoleIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureSecTentRoleMembObj> readSecTentRoleMembByTentRoleIdx( ICFKeyHash256 SecTentRoleId );

	/**
	 *	Get the map of SecureSecTentRoleMembObj instances sorted by their primary keys for the duplicate TentRoleIdx key.
	 *
	 *	@param	SecTentRoleId	The SecTentRoleMemb key attribute of the instance generating the id.
	 *
	 *	@return	List of SecureSecTentRoleMembObj cached instances sorted by their primary keys for the duplicate TentRoleIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureSecTentRoleMembObj> readSecTentRoleMembByTentRoleIdx( ICFKeyHash256 SecTentRoleId,
		boolean forceRead );

	/**
	 *	Get the map of SecureSecTentRoleMembObj instances sorted by their primary keys for the duplicate UserIdx key.
	 *
	 *	@param	LoginId	The SecTentRoleMemb key attribute of the instance generating the id.
	 *
	 *	@return	List of SecureSecTentRoleMembObj cached instances sorted by their primary keys for the duplicate UserIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureSecTentRoleMembObj> readSecTentRoleMembByUserIdx( String LoginId );

	/**
	 *	Get the map of SecureSecTentRoleMembObj instances sorted by their primary keys for the duplicate UserIdx key.
	 *
	 *	@param	LoginId	The SecTentRoleMemb key attribute of the instance generating the id.
	 *
	 *	@return	List of SecureSecTentRoleMembObj cached instances sorted by their primary keys for the duplicate UserIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureSecTentRoleMembObj> readSecTentRoleMembByUserIdx( String LoginId,
		boolean forceRead );

	ISecureSecTentRoleMembObj readCachedSecTentRoleMembByIdIdx( ICFKeyHash256 SecTentRoleId,
		String LoginId );

	List<ISecureSecTentRoleMembObj> readCachedSecTentRoleMembByTentRoleIdx( ICFKeyHash256 SecTentRoleId );

	List<ISecureSecTentRoleMembObj> readCachedSecTentRoleMembByUserIdx( String LoginId );

	void deepDisposeSecTentRoleMembByIdIdx( ICFKeyHash256 SecTentRoleId,
		String LoginId );

	void deepDisposeSecTentRoleMembByTentRoleIdx( ICFKeyHash256 SecTentRoleId );

	void deepDisposeSecTentRoleMembByUserIdx( String LoginId );

	/**
	 *	Internal use only.
	 */
	ISecureSecTentRoleMembObj updateSecTentRoleMemb( ISecureSecTentRoleMembObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteSecTentRoleMemb( ISecureSecTentRoleMembObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	SecTentRoleId	The SecTentRoleMemb key attribute of the instance generating the id.
	 *
	 *	@param	LoginId	The SecTentRoleMemb key attribute of the instance generating the id.
	 */
	void deleteSecTentRoleMembByIdIdx( ICFKeyHash256 SecTentRoleId,
		String LoginId );

	/**
	 *	Internal use only.
	 *
	 *	@param	SecTentRoleId	The SecTentRoleMemb key attribute of the instance generating the id.
	 */
	void deleteSecTentRoleMembByTentRoleIdx( ICFKeyHash256 SecTentRoleId );

	/**
	 *	Internal use only.
	 *
	 *	@param	LoginId	The SecTentRoleMemb key attribute of the instance generating the id.
	 */
	void deleteSecTentRoleMembByUserIdx( String LoginId );
}
