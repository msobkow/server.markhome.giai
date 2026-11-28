// Description: Java 25 Protected Table Object interface for GiKbProt.

/*
 *	server.markhome.giai.GiKb
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation 1.1 Fractal GiKb
 *	
 *	Copyright 2016-2027 Mark Stephen Sobkow
 *	
 *	This file is part of the Guided Intelligence Architecture Implementation 1.1 Fractal GiKb.
 *	
 *	Guided Intelligence Architecture Implementation Fractal GiKb is available under dual commercial
 *	license from Mark Stephen Sobkow, or under the terms of the GNU General Public License, Version 3
 *	or later with classpath exception.
 *	
 *	Yorkton Code Fractal GiKb is free software: you can redistribute it and/or
 *	modify it under the terms of the GNU General Public License as published by the Free
 *	Software Foundation, either version 3 of the License, or (at your option) any later version.
 *	
 *	Guided Intelligence Architecture Implementation Fractal GiKb is distributed in the hope that it will be useful,
 *	but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A
 *	PARTICULAR PURPOSE express or implied unless required by Canadian Software Standards or
 *	International Law and Treaties.
 *	
 *	You should have received a copy of the GNU General Public License along with
 *	Guided Intelligence Architecture Implementation Fractal GiKb.  If not, see https://www.gnu.org/licenses/.
 *	
 *	If you wish to modify and use this code without publishing your changes,
 *	or integrate it with proprietary code, please contact Mark Stephen Sobkow
 *	for a commercial license at mark.sobkow@gmail.com
 */

package server.markhome.giai.v1_1.gikb.gikbprotobj;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.giai.v1_1.gikb.gikbpub.*;
import server.markhome.giai.v1_1.gikb.gikbprot.*;
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;

public interface IGiKbProtDefClassTableObj
{
	public IGiKbProtSchemaObj getSchema();
	public void setSchema( IGiKbProtSchemaObj value );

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
	 *	Instantiate a new DefClass instance.
	 *
	 *	@return	A new instance.
	 */
	IGiKbProtDefClassObj newInstance();

	/**
	 *	Instantiate a new DefClass edition of the specified DefClass instance.
	 *
	 *	@return	A new edition.
	 */
	IGiKbProtDefClassEditObj newEditInstance( IGiKbProtDefClassObj orig );

	/**
	 *	Construct an appropriate subclass instance based on the specified class code.
	 *
	 *	@param	backingClassCode	The backing store class code used to identify the proposed instance class.
	 *
	 *	@return	IGiKbProtDefClassEditObj instance, which may be a subclass of a DefClass instance.
	 */
	IGiKbProtDefClassObj constructByClassCode( int backingClassCode );

	/**
	 *	Internal use only.
	 */
	IGiKbProtDefClassObj realiseDefClass( IGiKbProtDefClassObj Obj );

	/**
	 *	Internal use only.
	 */
	IGiKbProtDefClassObj createDefClass( IGiKbProtDefClassObj Obj );

	/**
	 *	Read a DefClass-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The DefClass-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbProtDefClassObj readDefClass( Short pkey );

	/**
	 *	Read a DefClass-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The DefClass-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbProtDefClassObj readDefClass( Short pkey,
		boolean forceRead );

	IGiKbProtDefClassObj readCachedDefClass( Short pkey );

	public void reallyDeepDisposeDefClass( IGiKbProtDefClassObj obj );

	void deepDisposeDefClass( Short pkey );

	/**
	 *	Internal use only.
	 */
	IGiKbProtDefClassObj lockDefClass( Short pkey );

	/**
	 *	Return a sorted list of all the DefClass-derived instances in the database.
	 *
	 *	@return	List of IGiKbProtDefClassObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbProtDefClassObj> readAllDefClass();

	/**
	 *	Return a sorted map of all the DefClass-derived instances in the database.
	 *
	 *	@return	List of IGiKbProtDefClassObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbProtDefClassObj> readAllDefClass( boolean forceRead );

	List<IGiKbProtDefClassObj> readCachedAllDefClass();

	/**
	 *	Get the IGiKbProtDefClassObj instance for the primary key attributes.
	 *
	 *	@param	Id	The DefClass key attribute of the instance generating the id.
	 *
	 *	@return	IGiKbProtDefClassObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbProtDefClassObj readDefClassByIdIdx( short Id );

	/**
	 *	Get the IGiKbProtDefClassObj instance for the primary key attributes.
	 *
	 *	@param	Id	The DefClass key attribute of the instance generating the id.
	 *
	 *	@return	IGiKbProtDefClassObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbProtDefClassObj readDefClassByIdIdx( short Id,
		boolean forceRead );

	/**
	 *	Get the IGiKbProtDefClassObj instance for the unique NameIdx key.
	 *
	 *	@param	Name	The DefClass key attribute of the instance generating the id.
	 *
	 *	@return	IGiKbProtDefClassObj cached instance for the unique NameIdx key, or
	 *		null if no such instance exists.
	 */
	IGiKbProtDefClassObj readDefClassByNameIdx(String Name );

	/**
	 *	Get the IGiKbProtDefClassObj instance for the unique NameIdx key.
	 *
	 *	@param	Name	The DefClass key attribute of the instance generating the id.
	 *
	 *	@return	IGiKbProtDefClassObj refreshed instance for the unique NameIdx key, or
	 *		null if no such instance exists.
	 */
	IGiKbProtDefClassObj readDefClassByNameIdx(String Name,
		boolean forceRead );

	/**
	 *	Get the map of List<IGiKbProtDefClassObj> instances sorted by their primary keys for the duplicate BaseIdx key.
	 *
	 *	@param	BaseId	The DefClass key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtDefClassObj> cached instances sorted by their primary keys for the duplicate BaseIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtDefClassObj> readDefClassByBaseIdx( Short BaseId );

	/**
	 *	Get the map of List<IGiKbProtDefClassObj> instances sorted by their primary keys for the duplicate BaseIdx key.
	 *
	 *	@param	BaseId	The DefClass key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtDefClassObj> cached instances sorted by their primary keys for the duplicate BaseIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtDefClassObj> readDefClassByBaseIdx( Short BaseId,
		boolean forceRead );

	IGiKbProtDefClassObj readCachedDefClassByIdIdx( short Id );

	IGiKbProtDefClassObj readCachedDefClassByNameIdx( String Name );

	List<List<IGiKbProtDefClassObj>> readCachedDefClassByBaseIdx( Short BaseId );

	void deepDisposeDefClassByIdIdx( short Id );

	void deepDisposeDefClassByNameIdx( String Name );

	void deepDisposeDefClassByBaseIdx( Short BaseId );

	/**
	 *	Internal use only.
	 */
	IGiKbProtDefClassObj updateDefClass( IGiKbProtDefClassObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteDefClass( IGiKbProtDefClassObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	Id	The DefClass key attribute of the instance generating the id.
	 */
	void deleteDefClassByIdIdx( short Id );

	/**
	 *	Internal use only.
	 *
	 *	@param	Name	The DefClass key attribute of the instance generating the id.
	 */
	void deleteDefClassByNameIdx(String Name );

	/**
	 *	Internal use only.
	 *
	 *	@param	BaseId	The DefClass key attribute of the instance generating the id.
	 */
	void deleteDefClassByBaseIdx( Short BaseId );
}
