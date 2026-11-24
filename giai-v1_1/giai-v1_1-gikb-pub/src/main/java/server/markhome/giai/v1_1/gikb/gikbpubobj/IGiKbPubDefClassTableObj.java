// Description: Java 25 Public Table Object interface for GiKbPub.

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

package server.markhome.giai.v1_1.gikb.gikbpubobj;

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

public interface IGiKbPubDefClassTableObj
{
	public IGiKbPubSchemaObj getSchema();
	public void setSchema( IGiKbPubSchemaObj value );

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
	IGiKbPubDefClassObj newInstance();

	/**
	 *	Instantiate a new DefClass edition of the specified DefClass instance.
	 *
	 *	@return	A new edition.
	 */
	IGiKbPubDefClassEditObj newEditInstance( IGiKbPubDefClassObj orig );

	/**
	 *	Construct an appropriate subclass instance based on the specified class code.
	 *
	 *	@param	backingClassCode	The backing store class code used to identify the proposed instance class.
	 *
	 *	@return	IGiKbPubDefClassObj instance, which may be a subclass of a DefClass instance.
	 */
	IGiKbPubDefClassObj constructByClassCode( int backingClassCode );

	/**
	 *	Internal use only.
	 */
	IGiKbPubDefClassObj realiseDefClass( IGiKbPubDefClassObj Obj );

	/**
	 *	Internal use only.
	 */
	IGiKbPubDefClassObj createDefClass( IGiKbPubDefClassObj Obj );

	/**
	 *	Read a DefClass-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The DefClass-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbPubDefClassObj readDefClass( Short pkey );

	/**
	 *	Read a DefClass-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The DefClass-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbPubDefClassObj readDefClass( Short pkey,
		boolean forceRead );

	IGiKbPubDefClassObj readCachedDefClass( Short pkey );

	public void reallyDeepDisposeDefClass( IGiKbPubDefClassObj obj );

	void deepDisposeDefClass( Short pkey );

	/**
	 *	Internal use only.
	 */
	IGiKbPubDefClassObj lockDefClass( Short pkey );

	/**
	 *	Return a sorted list of all the DefClass-derived instances in the database.
	 *
	 *	@return	List of IGiKbPubDefClassObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbPubDefClassObj> readAllDefClass();

	/**
	 *	Return a sorted map of all the DefClass-derived instances in the database.
	 *
	 *	@return	List of IGiKbPubDefClassObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbPubDefClassObj> readAllDefClass( boolean forceRead );

	List<IGiKbPubDefClassObj> readCachedAllDefClass();

	/**
	 *	Get the GiKbPubDefClassObj instance for the primary key attributes.
	 *
	 *	@param	Id	The DefClass key attribute of the instance generating the id.
	 *
	 *	@return	GiKbPubDefClassObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbPubDefClassObj readDefClassByIdIdx( short Id );

	/**
	 *	Get the GiKbPubDefClassObj instance for the primary key attributes.
	 *
	 *	@param	Id	The DefClass key attribute of the instance generating the id.
	 *
	 *	@return	GiKbPubDefClassObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbPubDefClassObj readDefClassByIdIdx( short Id,
		boolean forceRead );

	/**
	 *	Get the GiKbPubDefClassObj instance for the unique NameIdx key.
	 *
	 *	@param	Name	The DefClass key attribute of the instance generating the id.
	 *
	 *	@return	GiKbPubDefClassObj cached instance for the unique NameIdx key, or
	 *		null if no such instance exists.
	 */
	IGiKbPubDefClassObj readDefClassByNameIdx(String Name );

	/**
	 *	Get the GiKbPubDefClassObj instance for the unique NameIdx key.
	 *
	 *	@param	Name	The DefClass key attribute of the instance generating the id.
	 *
	 *	@return	GiKbPubDefClassObj refreshed instance for the unique NameIdx key, or
	 *		null if no such instance exists.
	 */
	IGiKbPubDefClassObj readDefClassByNameIdx(String Name,
		boolean forceRead );

	/**
	 *	Get the map of GiKbPubDefClassObj instances sorted by their primary keys for the duplicate BaseIdx key.
	 *
	 *	@param	BaseId	The DefClass key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubDefClassObj cached instances sorted by their primary keys for the duplicate BaseIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubDefClassObj> readDefClassByBaseIdx( Short BaseId );

	/**
	 *	Get the map of GiKbPubDefClassObj instances sorted by their primary keys for the duplicate BaseIdx key.
	 *
	 *	@param	BaseId	The DefClass key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubDefClassObj cached instances sorted by their primary keys for the duplicate BaseIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubDefClassObj> readDefClassByBaseIdx( Short BaseId,
		boolean forceRead );

	IGiKbPubDefClassObj readCachedDefClassByIdIdx( short Id );

	IGiKbPubDefClassObj readCachedDefClassByNameIdx( String Name );

	List<IGiKbPubDefClassObj> readCachedDefClassByBaseIdx( Short BaseId );

	void deepDisposeDefClassByIdIdx( short Id );

	void deepDisposeDefClassByNameIdx( String Name );

	void deepDisposeDefClassByBaseIdx( Short BaseId );

	/**
	 *	Internal use only.
	 */
	IGiKbPubDefClassObj updateDefClass( IGiKbPubDefClassObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteDefClass( IGiKbPubDefClassObj Obj );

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
