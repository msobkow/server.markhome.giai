// Description: Java 25 Public Table Object interface for BusModelPub.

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

package server.markhome.giai.v1_1.busmodel.busmodelpubobj;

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
import server.markhome.giai.v1_1.busmodel.busmodelpub.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;

public interface IBusModelPubDbKeyHash384DefTableObj
{
	public IBusModelPubSchemaObj getSchema();
	public void setSchema( IBusModelPubSchemaObj value );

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
	 *	Instantiate a new DbKeyHash384Def instance.
	 *
	 *	@return	A new instance.
	 */
	IBusModelPubDbKeyHash384DefObj newInstance();

	/**
	 *	Instantiate a new DbKeyHash384Def edition of the specified DbKeyHash384Def instance.
	 *
	 *	@return	A new edition.
	 */
	IBusModelPubDbKeyHash384DefEditObj newEditInstance( IBusModelPubDbKeyHash384DefObj orig );

	/**
	 *	Internal use only.
	 */
	IBusModelPubDbKeyHash384DefObj realiseDbKeyHash384Def( IBusModelPubDbKeyHash384DefObj Obj );

	/**
	 *	Internal use only.
	 */
	IBusModelPubDbKeyHash384DefObj createDbKeyHash384Def( IBusModelPubDbKeyHash384DefObj Obj );

	/**
	 *	Read a DbKeyHash384Def-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The DbKeyHash384Def-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IBusModelPubDbKeyHash384DefObj readDbKeyHash384Def( ICFKeyHash256 pkey );

	/**
	 *	Read a DbKeyHash384Def-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The DbKeyHash384Def-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IBusModelPubDbKeyHash384DefObj readDbKeyHash384Def( ICFKeyHash256 pkey,
		boolean forceRead );

	IBusModelPubDbKeyHash384DefObj readCachedDbKeyHash384Def( ICFKeyHash256 pkey );

	public void reallyDeepDisposeDbKeyHash384Def( IBusModelPubDbKeyHash384DefObj obj );

	void deepDisposeDbKeyHash384Def( ICFKeyHash256 pkey );

	/**
	 *	Internal use only.
	 */
	IBusModelPubDbKeyHash384DefObj lockDbKeyHash384Def( ICFKeyHash256 pkey );

	/**
	 *	Return a sorted list of all the DbKeyHash384Def-derived instances in the database.
	 *
	 *	@return	List of IBusModelPubDbKeyHash384DefObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IBusModelPubDbKeyHash384DefObj> readAllDbKeyHash384Def();

	/**
	 *	Return a sorted map of all the DbKeyHash384Def-derived instances in the database.
	 *
	 *	@return	List of IBusModelPubDbKeyHash384DefObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IBusModelPubDbKeyHash384DefObj> readAllDbKeyHash384Def( boolean forceRead );

	List<IBusModelPubDbKeyHash384DefObj> readCachedAllDbKeyHash384Def();

	/**
	 *	Get the BusModelPubValueObj instance for the primary key attributes.
	 *
	 *	@param	Id	The DbKeyHash384Def key attribute of the instance generating the id.
	 *
	 *	@return	BusModelPubValueObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IBusModelPubDbKeyHash384DefObj readDbKeyHash384DefByIdIdx( CFDbKeyHash256 Id );

	/**
	 *	Get the BusModelPubValueObj instance for the primary key attributes.
	 *
	 *	@param	Id	The DbKeyHash384Def key attribute of the instance generating the id.
	 *
	 *	@return	BusModelPubValueObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IBusModelPubDbKeyHash384DefObj readDbKeyHash384DefByIdIdx( CFDbKeyHash256 Id,
		boolean forceRead );

	/**
	 *	Get the BusModelPubValueObj instance for the unique UNameIdx key.
	 *
	 *	@param	ScopeId	The DbKeyHash384Def key attribute of the instance generating the id.
	 *
	 *	@param	Name	The DbKeyHash384Def key attribute of the instance generating the id.
	 *
	 *	@return	BusModelPubValueObj cached instance for the unique UNameIdx key, or
	 *		null if no such instance exists.
	 */
	IBusModelPubDbKeyHash384DefObj readDbKeyHash384DefByUNameIdx( CFDbKeyHash256 ScopeId,
		String Name );

	/**
	 *	Get the BusModelPubValueObj instance for the unique UNameIdx key.
	 *
	 *	@param	ScopeId	The DbKeyHash384Def key attribute of the instance generating the id.
	 *
	 *	@param	Name	The DbKeyHash384Def key attribute of the instance generating the id.
	 *
	 *	@return	BusModelPubValueObj refreshed instance for the unique UNameIdx key, or
	 *		null if no such instance exists.
	 */
	IBusModelPubDbKeyHash384DefObj readDbKeyHash384DefByUNameIdx( CFDbKeyHash256 ScopeId,
		String Name,
		boolean forceRead );

	/**
	 *	Get the map of BusModelPubValueObj instances sorted by their primary keys for the duplicate ScopeIdx key.
	 *
	 *	@param	ScopeId	The DbKeyHash384Def key attribute of the instance generating the id.
	 *
	 *	@return	List of BusModelPubDbKeyHash384DefObj cached instances sorted by their primary keys for the duplicate ScopeIdx key,
	 *		which may be an empty set.
	 */
	List<IBusModelPubDbKeyHash384DefObj> readDbKeyHash384DefByScopeIdx( CFDbKeyHash256 ScopeId );

	/**
	 *	Get the map of BusModelPubDbKeyHash384DefObj instances sorted by their primary keys for the duplicate ScopeIdx key.
	 *
	 *	@param	ScopeId	The DbKeyHash384Def key attribute of the instance generating the id.
	 *
	 *	@return	List of BusModelPubDbKeyHash384DefObj cached instances sorted by their primary keys for the duplicate ScopeIdx key,
	 *		which may be an empty set.
	 */
	List<IBusModelPubDbKeyHash384DefObj> readDbKeyHash384DefByScopeIdx( CFDbKeyHash256 ScopeId,
		boolean forceRead );

	/**
	 *	Get the map of BusModelPubValueObj instances sorted by their primary keys for the duplicate DefSchemaIdx key.
	 *
	 *	@param	DefSchemaId	The DbKeyHash384Def key attribute of the instance generating the id.
	 *
	 *	@return	List of BusModelPubDbKeyHash384DefObj cached instances sorted by their primary keys for the duplicate DefSchemaIdx key,
	 *		which may be an empty set.
	 */
	List<IBusModelPubDbKeyHash384DefObj> readDbKeyHash384DefByDefSchemaIdx( CFDbKeyHash256 DefSchemaId );

	/**
	 *	Get the map of BusModelPubDbKeyHash384DefObj instances sorted by their primary keys for the duplicate DefSchemaIdx key.
	 *
	 *	@param	DefSchemaId	The DbKeyHash384Def key attribute of the instance generating the id.
	 *
	 *	@return	List of BusModelPubDbKeyHash384DefObj cached instances sorted by their primary keys for the duplicate DefSchemaIdx key,
	 *		which may be an empty set.
	 */
	List<IBusModelPubDbKeyHash384DefObj> readDbKeyHash384DefByDefSchemaIdx( CFDbKeyHash256 DefSchemaId,
		boolean forceRead );

	/**
	 *	Get the map of BusModelPubValueObj instances sorted by their primary keys for the duplicate PrevIdx key.
	 *
	 *	@param	PrevId	The DbKeyHash384Def key attribute of the instance generating the id.
	 *
	 *	@return	List of BusModelPubDbKeyHash384DefObj cached instances sorted by their primary keys for the duplicate PrevIdx key,
	 *		which may be an empty set.
	 */
	List<IBusModelPubDbKeyHash384DefObj> readDbKeyHash384DefByPrevIdx( CFDbKeyHash256 PrevId );

	/**
	 *	Get the map of BusModelPubDbKeyHash384DefObj instances sorted by their primary keys for the duplicate PrevIdx key.
	 *
	 *	@param	PrevId	The DbKeyHash384Def key attribute of the instance generating the id.
	 *
	 *	@return	List of BusModelPubDbKeyHash384DefObj cached instances sorted by their primary keys for the duplicate PrevIdx key,
	 *		which may be an empty set.
	 */
	List<IBusModelPubDbKeyHash384DefObj> readDbKeyHash384DefByPrevIdx( CFDbKeyHash256 PrevId,
		boolean forceRead );

	/**
	 *	Get the map of BusModelPubValueObj instances sorted by their primary keys for the duplicate NextIdx key.
	 *
	 *	@param	NextId	The DbKeyHash384Def key attribute of the instance generating the id.
	 *
	 *	@return	List of BusModelPubDbKeyHash384DefObj cached instances sorted by their primary keys for the duplicate NextIdx key,
	 *		which may be an empty set.
	 */
	List<IBusModelPubDbKeyHash384DefObj> readDbKeyHash384DefByNextIdx( CFDbKeyHash256 NextId );

	/**
	 *	Get the map of BusModelPubDbKeyHash384DefObj instances sorted by their primary keys for the duplicate NextIdx key.
	 *
	 *	@param	NextId	The DbKeyHash384Def key attribute of the instance generating the id.
	 *
	 *	@return	List of BusModelPubDbKeyHash384DefObj cached instances sorted by their primary keys for the duplicate NextIdx key,
	 *		which may be an empty set.
	 */
	List<IBusModelPubDbKeyHash384DefObj> readDbKeyHash384DefByNextIdx( CFDbKeyHash256 NextId,
		boolean forceRead );

	/**
	 *	Get the map of BusModelPubValueObj instances sorted by their primary keys for the duplicate ContPrevIdx key.
	 *
	 *	@param	ScopeId	The DbKeyHash384Def key attribute of the instance generating the id.
	 *
	 *	@param	PrevId	The DbKeyHash384Def key attribute of the instance generating the id.
	 *
	 *	@return	List of BusModelPubDbKeyHash384DefObj cached instances sorted by their primary keys for the duplicate ContPrevIdx key,
	 *		which may be an empty set.
	 */
	List<IBusModelPubDbKeyHash384DefObj> readDbKeyHash384DefByContPrevIdx( CFDbKeyHash256 ScopeId,
		CFDbKeyHash256 PrevId );

	/**
	 *	Get the map of BusModelPubDbKeyHash384DefObj instances sorted by their primary keys for the duplicate ContPrevIdx key.
	 *
	 *	@param	ScopeId	The DbKeyHash384Def key attribute of the instance generating the id.
	 *
	 *	@param	PrevId	The DbKeyHash384Def key attribute of the instance generating the id.
	 *
	 *	@return	List of BusModelPubDbKeyHash384DefObj cached instances sorted by their primary keys for the duplicate ContPrevIdx key,
	 *		which may be an empty set.
	 */
	List<IBusModelPubDbKeyHash384DefObj> readDbKeyHash384DefByContPrevIdx( CFDbKeyHash256 ScopeId,
		CFDbKeyHash256 PrevId,
		boolean forceRead );

	/**
	 *	Get the map of BusModelPubValueObj instances sorted by their primary keys for the duplicate ContNextIdx key.
	 *
	 *	@param	ScopeId	The DbKeyHash384Def key attribute of the instance generating the id.
	 *
	 *	@param	NextId	The DbKeyHash384Def key attribute of the instance generating the id.
	 *
	 *	@return	List of BusModelPubDbKeyHash384DefObj cached instances sorted by their primary keys for the duplicate ContNextIdx key,
	 *		which may be an empty set.
	 */
	List<IBusModelPubDbKeyHash384DefObj> readDbKeyHash384DefByContNextIdx( CFDbKeyHash256 ScopeId,
		CFDbKeyHash256 NextId );

	/**
	 *	Get the map of BusModelPubDbKeyHash384DefObj instances sorted by their primary keys for the duplicate ContNextIdx key.
	 *
	 *	@param	ScopeId	The DbKeyHash384Def key attribute of the instance generating the id.
	 *
	 *	@param	NextId	The DbKeyHash384Def key attribute of the instance generating the id.
	 *
	 *	@return	List of BusModelPubDbKeyHash384DefObj cached instances sorted by their primary keys for the duplicate ContNextIdx key,
	 *		which may be an empty set.
	 */
	List<IBusModelPubDbKeyHash384DefObj> readDbKeyHash384DefByContNextIdx( CFDbKeyHash256 ScopeId,
		CFDbKeyHash256 NextId,
		boolean forceRead );

	IBusModelPubDbKeyHash384DefObj readCachedDbKeyHash384DefByIdIdx( CFDbKeyHash256 Id );

	IBusModelPubDbKeyHash384DefObj readCachedDbKeyHash384DefByUNameIdx( CFDbKeyHash256 ScopeId,
		String Name );

	List<IBusModelPubDbKeyHash384DefObj> readCachedDbKeyHash384DefByScopeIdx( CFDbKeyHash256 ScopeId );

	List<IBusModelPubDbKeyHash384DefObj> readCachedDbKeyHash384DefByDefSchemaIdx( CFDbKeyHash256 DefSchemaId );

	List<IBusModelPubDbKeyHash384DefObj> readCachedDbKeyHash384DefByPrevIdx( CFDbKeyHash256 PrevId );

	List<IBusModelPubDbKeyHash384DefObj> readCachedDbKeyHash384DefByNextIdx( CFDbKeyHash256 NextId );

	List<IBusModelPubDbKeyHash384DefObj> readCachedDbKeyHash384DefByContPrevIdx( CFDbKeyHash256 ScopeId,
		CFDbKeyHash256 PrevId );

	List<IBusModelPubDbKeyHash384DefObj> readCachedDbKeyHash384DefByContNextIdx( CFDbKeyHash256 ScopeId,
		CFDbKeyHash256 NextId );

	void deepDisposeDbKeyHash384DefByIdIdx( CFDbKeyHash256 Id );

	void deepDisposeDbKeyHash384DefByUNameIdx( CFDbKeyHash256 ScopeId,
		String Name );

	void deepDisposeDbKeyHash384DefByScopeIdx( CFDbKeyHash256 ScopeId );

	void deepDisposeDbKeyHash384DefByDefSchemaIdx( CFDbKeyHash256 DefSchemaId );

	void deepDisposeDbKeyHash384DefByPrevIdx( CFDbKeyHash256 PrevId );

	void deepDisposeDbKeyHash384DefByNextIdx( CFDbKeyHash256 NextId );

	void deepDisposeDbKeyHash384DefByContPrevIdx( CFDbKeyHash256 ScopeId,
		CFDbKeyHash256 PrevId );

	void deepDisposeDbKeyHash384DefByContNextIdx( CFDbKeyHash256 ScopeId,
		CFDbKeyHash256 NextId );

	/**
	 *	Internal use only.
	 */
	IBusModelPubDbKeyHash384DefObj updateDbKeyHash384Def( IBusModelPubDbKeyHash384DefObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteDbKeyHash384Def( IBusModelPubDbKeyHash384DefObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	Id	The DbKeyHash384Def key attribute of the instance generating the id.
	 */
	void deleteDbKeyHash384DefByIdIdx( CFDbKeyHash256 Id );

	/**
	 *	Internal use only.
	 *
	 *	@param	ScopeId	The DbKeyHash384Def key attribute of the instance generating the id.
	 *
	 *	@param	Name	The DbKeyHash384Def key attribute of the instance generating the id.
	 */
	void deleteDbKeyHash384DefByUNameIdx( CFDbKeyHash256 ScopeId,
		String Name );

	/**
	 *	Internal use only.
	 *
	 *	@param	ScopeId	The DbKeyHash384Def key attribute of the instance generating the id.
	 */
	void deleteDbKeyHash384DefByScopeIdx( CFDbKeyHash256 ScopeId );

	/**
	 *	Internal use only.
	 *
	 *	@param	DefSchemaId	The DbKeyHash384Def key attribute of the instance generating the id.
	 */
	void deleteDbKeyHash384DefByDefSchemaIdx( CFDbKeyHash256 DefSchemaId );

	/**
	 *	Internal use only.
	 *
	 *	@param	PrevId	The DbKeyHash384Def key attribute of the instance generating the id.
	 */
	void deleteDbKeyHash384DefByPrevIdx( CFDbKeyHash256 PrevId );

	/**
	 *	Internal use only.
	 *
	 *	@param	NextId	The DbKeyHash384Def key attribute of the instance generating the id.
	 */
	void deleteDbKeyHash384DefByNextIdx( CFDbKeyHash256 NextId );

	/**
	 *	Internal use only.
	 *
	 *	@param	ScopeId	The DbKeyHash384Def key attribute of the instance generating the id.
	 *
	 *	@param	PrevId	The DbKeyHash384Def key attribute of the instance generating the id.
	 */
	void deleteDbKeyHash384DefByContPrevIdx( CFDbKeyHash256 ScopeId,
		CFDbKeyHash256 PrevId );

	/**
	 *	Internal use only.
	 *
	 *	@param	ScopeId	The DbKeyHash384Def key attribute of the instance generating the id.
	 *
	 *	@param	NextId	The DbKeyHash384Def key attribute of the instance generating the id.
	 */
	void deleteDbKeyHash384DefByContNextIdx( CFDbKeyHash256 ScopeId,
		CFDbKeyHash256 NextId );

	/**
	 *	Move the BusModelPubDbKeyHash384DefObj instance up in the chain.  The instance is always refreshed.
	 *
	 *	@return	BusModelPubDbKeyHash384DefObj refreshed cache instance.
	 */
	IBusModelPubDbKeyHash384DefObj moveUpDbKeyHash384Def( IBusModelPubDbKeyHash384DefObj Obj );

	/**
	 *	Move the BusModelPubDbKeyHash384DefObj instance down in the chain.  The instance is always refreshed.
	 *
	 *	@return	BusModelPubDbKeyHash384DefObj refreshed cache instance.
	 */
	IBusModelPubDbKeyHash384DefObj moveDownDbKeyHash384Def( IBusModelPubDbKeyHash384DefObj Obj );
}
