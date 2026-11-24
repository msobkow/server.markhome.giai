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

public interface IGiKbPubToolTableObj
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
	 *	Instantiate a new Tool instance.
	 *
	 *	@return	A new instance.
	 */
	IGiKbPubToolObj newInstance();

	/**
	 *	Instantiate a new Tool edition of the specified Tool instance.
	 *
	 *	@return	A new edition.
	 */
	IGiKbPubToolEditObj newEditInstance( IGiKbPubToolObj orig );

	/**
	 *	Construct an appropriate subclass instance based on the specified class code.
	 *
	 *	@param	backingClassCode	The backing store class code used to identify the proposed instance class.
	 *
	 *	@return	IGiKbPubToolObj instance, which may be a subclass of a Tool instance.
	 */
	IGiKbPubToolObj constructByClassCode( int backingClassCode );

	/**
	 *	Internal use only.
	 */
	IGiKbPubToolObj realiseTool( IGiKbPubToolObj Obj );

	/**
	 *	Internal use only.
	 */
	IGiKbPubToolObj createTool( IGiKbPubToolObj Obj );

	/**
	 *	Read a Tool-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The Tool-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbPubToolObj readTool( Short pkey );

	/**
	 *	Read a Tool-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The Tool-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbPubToolObj readTool( Short pkey,
		boolean forceRead );

	IGiKbPubToolObj readCachedTool( Short pkey );

	public void reallyDeepDisposeTool( IGiKbPubToolObj obj );

	void deepDisposeTool( Short pkey );

	/**
	 *	Internal use only.
	 */
	IGiKbPubToolObj lockTool( Short pkey );

	/**
	 *	Return a sorted list of all the Tool-derived instances in the database.
	 *
	 *	@return	List of IGiKbPubToolObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbPubToolObj> readAllTool();

	/**
	 *	Return a sorted map of all the Tool-derived instances in the database.
	 *
	 *	@return	List of IGiKbPubToolObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbPubToolObj> readAllTool( boolean forceRead );

	List<IGiKbPubToolObj> readCachedAllTool();

	/**
	 *	Get the GiKbPubToolObj instance for the primary key attributes.
	 *
	 *	@param	Id	The Tool key attribute of the instance generating the id.
	 *
	 *	@return	GiKbPubToolObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbPubToolObj readToolByIdIdx( short Id );

	/**
	 *	Get the GiKbPubToolObj instance for the primary key attributes.
	 *
	 *	@param	Id	The Tool key attribute of the instance generating the id.
	 *
	 *	@return	GiKbPubToolObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbPubToolObj readToolByIdIdx( short Id,
		boolean forceRead );

	/**
	 *	Get the GiKbPubToolObj instance for the unique NameIdx key.
	 *
	 *	@param	Name	The Tool key attribute of the instance generating the id.
	 *
	 *	@return	GiKbPubToolObj cached instance for the unique NameIdx key, or
	 *		null if no such instance exists.
	 */
	IGiKbPubToolObj readToolByNameIdx(String Name );

	/**
	 *	Get the GiKbPubToolObj instance for the unique NameIdx key.
	 *
	 *	@param	Name	The Tool key attribute of the instance generating the id.
	 *
	 *	@return	GiKbPubToolObj refreshed instance for the unique NameIdx key, or
	 *		null if no such instance exists.
	 */
	IGiKbPubToolObj readToolByNameIdx(String Name,
		boolean forceRead );

	/**
	 *	Get the map of GiKbPubToolObj instances sorted by their primary keys for the duplicate ReplacesIdx key.
	 *
	 *	@param	ReplacesId	The Tool key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubToolObj cached instances sorted by their primary keys for the duplicate ReplacesIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubToolObj> readToolByReplacesIdx( Short ReplacesId );

	/**
	 *	Get the map of GiKbPubToolObj instances sorted by their primary keys for the duplicate ReplacesIdx key.
	 *
	 *	@param	ReplacesId	The Tool key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubToolObj cached instances sorted by their primary keys for the duplicate ReplacesIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubToolObj> readToolByReplacesIdx( Short ReplacesId,
		boolean forceRead );

	IGiKbPubToolObj readCachedToolByIdIdx( short Id );

	IGiKbPubToolObj readCachedToolByNameIdx( String Name );

	List<IGiKbPubToolObj> readCachedToolByReplacesIdx( Short ReplacesId );

	void deepDisposeToolByIdIdx( short Id );

	void deepDisposeToolByNameIdx( String Name );

	void deepDisposeToolByReplacesIdx( Short ReplacesId );

	/**
	 *	Internal use only.
	 */
	IGiKbPubToolObj updateTool( IGiKbPubToolObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteTool( IGiKbPubToolObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	Id	The Tool key attribute of the instance generating the id.
	 */
	void deleteToolByIdIdx( short Id );

	/**
	 *	Internal use only.
	 *
	 *	@param	Name	The Tool key attribute of the instance generating the id.
	 */
	void deleteToolByNameIdx(String Name );

	/**
	 *	Internal use only.
	 *
	 *	@param	ReplacesId	The Tool key attribute of the instance generating the id.
	 */
	void deleteToolByReplacesIdx( Short ReplacesId );
}
