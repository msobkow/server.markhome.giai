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

public interface ISecureSecClusGrpMembTableObj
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
	 *	Instantiate a new SecClusGrpMemb instance.
	 *
	 *	@return	A new instance.
	 */
	ISecureSecClusGrpMembObj newInstance();

	/**
	 *	Instantiate a new SecClusGrpMemb edition of the specified SecClusGrpMemb instance.
	 *
	 *	@return	A new edition.
	 */
	ISecureSecClusGrpMembEditObj newEditInstance( ISecureSecClusGrpMembObj orig );

	/**
	 *	Construct an appropriate subclass instance based on the specified class code.
	 *
	 *	@param	backingClassCode	The backing store class code used to identify the proposed instance class.
	 *
	 *	@return	ISecureSecClusGrpMembObj instance, which may be a subclass of a SecClusGrpMemb instance.
	 */
	ISecureSecClusGrpMembObj constructByClassCode( int backingClassCode );

	/**
	 *	Internal use only.
	 */
	ISecureSecClusGrpMembObj realiseSecClusGrpMemb( ISecureSecClusGrpMembObj Obj );

	/**
	 *	Internal use only.
	 */
	ISecureSecClusGrpMembObj createSecClusGrpMemb( ISecureSecClusGrpMembObj Obj );

	/**
	 *	Read a SecClusGrpMemb-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The SecClusGrpMemb-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ISecureSecClusGrpMembObj readSecClusGrpMemb( ISecureSecClusGrpMembPKey pkey );

	/**
	 *	Read a SecClusGrpMemb-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The SecClusGrpMemb-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ISecureSecClusGrpMembObj readSecClusGrpMemb( ISecureSecClusGrpMembPKey pkey,
		boolean forceRead );

	/**
	 *	Read a SecClusGrpMemb-derived instance by it's primary key.
	 *
	 *	@return	The SecClusGrpMemb-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ISecureSecClusGrpMembObj readSecClusGrpMemb( ICFKeyHash256 SecClusGrpId,
		String LoginId );

	/**
	 *	Read a SecClusGrpMemb-derived instance by it's primary key.
	 *
	 *	@return	The SecClusGrpMemb-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ISecureSecClusGrpMembObj readSecClusGrpMemb( ICFKeyHash256 SecClusGrpId,
		String LoginId,
		boolean forceRead );

	ISecureSecClusGrpMembObj readCachedSecClusGrpMemb( ISecureSecClusGrpMembPKey pkey );

	public void reallyDeepDisposeSecClusGrpMemb( ISecureSecClusGrpMembObj obj );

	void deepDisposeSecClusGrpMemb( ISecureSecClusGrpMembPKey pkey );

	/**
	 *	Internal use only.
	 */
	ISecureSecClusGrpMembObj lockSecClusGrpMemb( ISecureSecClusGrpMembPKey pkey );

	/**
	 *	Return a sorted list of all the SecClusGrpMemb-derived instances in the database.
	 *
	 *	@return	List of ISecureSecClusGrpMembObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<ISecureSecClusGrpMembObj> readAllSecClusGrpMemb();

	/**
	 *	Return a sorted map of all the SecClusGrpMemb-derived instances in the database.
	 *
	 *	@return	List of ISecureSecClusGrpMembObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<ISecureSecClusGrpMembObj> readAllSecClusGrpMemb( boolean forceRead );

	List<ISecureSecClusGrpMembObj> readCachedAllSecClusGrpMemb();

	/**
	 *	Get the SecureSecClusGrpMembObj instance for the primary key attributes.
	 *
	 *	@param	SecClusGrpId	The SecClusGrpMemb key attribute of the instance generating the id.
	 *
	 *	@param	LoginId	The SecClusGrpMemb key attribute of the instance generating the id.
	 *
	 *	@return	SecureSecClusGrpMembObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	ISecureSecClusGrpMembObj readSecClusGrpMembByIdIdx( ICFKeyHash256 SecClusGrpId,
		String LoginId );

	/**
	 *	Get the SecureSecClusGrpMembObj instance for the primary key attributes.
	 *
	 *	@param	SecClusGrpId	The SecClusGrpMemb key attribute of the instance generating the id.
	 *
	 *	@param	LoginId	The SecClusGrpMemb key attribute of the instance generating the id.
	 *
	 *	@return	SecureSecClusGrpMembObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	ISecureSecClusGrpMembObj readSecClusGrpMembByIdIdx( ICFKeyHash256 SecClusGrpId,
		String LoginId,
		boolean forceRead );

	/**
	 *	Get the map of SecureSecClusGrpMembObj instances sorted by their primary keys for the duplicate ClusGrpIdx key.
	 *
	 *	@param	SecClusGrpId	The SecClusGrpMemb key attribute of the instance generating the id.
	 *
	 *	@return	List of SecureSecClusGrpMembObj cached instances sorted by their primary keys for the duplicate ClusGrpIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureSecClusGrpMembObj> readSecClusGrpMembByClusGrpIdx( ICFKeyHash256 SecClusGrpId );

	/**
	 *	Get the map of SecureSecClusGrpMembObj instances sorted by their primary keys for the duplicate ClusGrpIdx key.
	 *
	 *	@param	SecClusGrpId	The SecClusGrpMemb key attribute of the instance generating the id.
	 *
	 *	@return	List of SecureSecClusGrpMembObj cached instances sorted by their primary keys for the duplicate ClusGrpIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureSecClusGrpMembObj> readSecClusGrpMembByClusGrpIdx( ICFKeyHash256 SecClusGrpId,
		boolean forceRead );

	/**
	 *	Get the map of SecureSecClusGrpMembObj instances sorted by their primary keys for the duplicate LoginIdx key.
	 *
	 *	@param	LoginId	The SecClusGrpMemb key attribute of the instance generating the id.
	 *
	 *	@return	List of SecureSecClusGrpMembObj cached instances sorted by their primary keys for the duplicate LoginIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureSecClusGrpMembObj> readSecClusGrpMembByLoginIdx( String LoginId );

	/**
	 *	Get the map of SecureSecClusGrpMembObj instances sorted by their primary keys for the duplicate LoginIdx key.
	 *
	 *	@param	LoginId	The SecClusGrpMemb key attribute of the instance generating the id.
	 *
	 *	@return	List of SecureSecClusGrpMembObj cached instances sorted by their primary keys for the duplicate LoginIdx key,
	 *		which may be an empty set.
	 */
	List<ISecureSecClusGrpMembObj> readSecClusGrpMembByLoginIdx( String LoginId,
		boolean forceRead );

	ISecureSecClusGrpMembObj readCachedSecClusGrpMembByIdIdx( ICFKeyHash256 SecClusGrpId,
		String LoginId );

	List<ISecureSecClusGrpMembObj> readCachedSecClusGrpMembByClusGrpIdx( ICFKeyHash256 SecClusGrpId );

	List<ISecureSecClusGrpMembObj> readCachedSecClusGrpMembByLoginIdx( String LoginId );

	void deepDisposeSecClusGrpMembByIdIdx( ICFKeyHash256 SecClusGrpId,
		String LoginId );

	void deepDisposeSecClusGrpMembByClusGrpIdx( ICFKeyHash256 SecClusGrpId );

	void deepDisposeSecClusGrpMembByLoginIdx( String LoginId );

	/**
	 *	Internal use only.
	 */
	ISecureSecClusGrpMembObj updateSecClusGrpMemb( ISecureSecClusGrpMembObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteSecClusGrpMemb( ISecureSecClusGrpMembObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	SecClusGrpId	The SecClusGrpMemb key attribute of the instance generating the id.
	 *
	 *	@param	LoginId	The SecClusGrpMemb key attribute of the instance generating the id.
	 */
	void deleteSecClusGrpMembByIdIdx( ICFKeyHash256 SecClusGrpId,
		String LoginId );

	/**
	 *	Internal use only.
	 *
	 *	@param	SecClusGrpId	The SecClusGrpMemb key attribute of the instance generating the id.
	 */
	void deleteSecClusGrpMembByClusGrpIdx( ICFKeyHash256 SecClusGrpId );

	/**
	 *	Internal use only.
	 *
	 *	@param	LoginId	The SecClusGrpMemb key attribute of the instance generating the id.
	 */
	void deleteSecClusGrpMembByLoginIdx( String LoginId );
}
