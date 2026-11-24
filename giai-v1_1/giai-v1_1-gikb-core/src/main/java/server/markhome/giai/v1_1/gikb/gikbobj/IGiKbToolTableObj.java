// Description: Java 25 Table Object interface for GiKb.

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

package server.markhome.giai.v1_1.gikb.gikbobj;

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
import server.markhome.giai.v1_1.gikb.gikb.*;
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;
import server.markhome.giai.v1_1.gikb.gikbprotobj.*;

public interface IGiKbToolTableObj
{
	public IGiKbSchemaObj getSchema();
	public void setSchema( IGiKbSchemaObj value );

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
	IGiKbToolObj newInstance();

	/**
	 *	Instantiate a new Tool edition of the specified Tool instance.
	 *
	 *	@return	A new edition.
	 */
	IGiKbToolEditObj newEditInstance( IGiKbToolObj orig );

	/**
	 *	Construct an appropriate subclass instance based on the specified class code.
	 *
	 *	@param	backingClassCode	The backing store class code used to identify the proposed instance class.
	 *
	 *	@return	IGiKbToolObj instance, which may be a subclass of a Tool instance.
	 */
	IGiKbToolObj constructByClassCode( int backingClassCode );

	/**
	 *	Internal use only.
	 */
	IGiKbToolObj realiseTool( IGiKbToolObj Obj );

	/**
	 *	Internal use only.
	 */
	IGiKbToolObj createTool( IGiKbToolObj Obj );

	/**
	 *	Read a Tool-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The Tool-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbToolObj readTool( $implCommaIJavaOptAtomType$ pkey );

	/**
	 *	Read a Tool-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The Tool-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbToolObj readTool( $implCommaIJavaOptAtomType$ pkey,
		boolean forceRead );

	IGiKbToolObj readCachedTool( $implCommaIJavaOptAtomType$ pkey );

	public void reallyDeepDisposeTool( IGiKbToolObj obj );

	void deepDisposeTool( $implCommaIJavaOptAtomType$ pkey );

	/**
	 *	Internal use only.
	 */
	IGiKbToolObj lockTool( $implCommaIJavaOptAtomType$ pkey );

	/**
	 *	Return a sorted list of all the Tool-derived instances in the database.
	 *
	 *	@return	List of IGiKbToolObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbToolObj> readAllTool();

	/**
	 *	Return a sorted map of all the Tool-derived instances in the database.
	 *
	 *	@return	List of IGiKbToolObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbToolObj> readAllTool( boolean forceRead );

	List<IGiKbToolObj> readCachedAllTool();

	/**
	 *	Get the GiKbToolObj instance for the primary key attributes.
	 *
	 *	@param	Id	The Tool key attribute of the instance generating the id.
	 *
	 *	@return	GiKbToolObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbToolObj readToolByIdIdx( short Id );

	/**
	 *	Get the GiKbToolObj instance for the primary key attributes.
	 *
	 *	@param	Id	The Tool key attribute of the instance generating the id.
	 *
	 *	@return	GiKbToolObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbToolObj readToolByIdIdx( short Id,
		boolean forceRead );

	/**
	 *	Get the GiKbToolObj instance for the unique NameIdx key.
	 *
	 *	@param	Name	The Tool key attribute of the instance generating the id.
	 *
	 *	@return	GiKbToolObj cached instance for the unique NameIdx key, or
	 *		null if no such instance exists.
	 */
	IGiKbToolObj readToolByNameIdx(String Name );

	/**
	 *	Get the GiKbToolObj instance for the unique NameIdx key.
	 *
	 *	@param	Name	The Tool key attribute of the instance generating the id.
	 *
	 *	@return	GiKbToolObj refreshed instance for the unique NameIdx key, or
	 *		null if no such instance exists.
	 */
	IGiKbToolObj readToolByNameIdx(String Name,
		boolean forceRead );

	/**
	 *	Get the map of GiKbToolObj instances sorted by their primary keys for the duplicate ReplacesIdx key.
	 *
	 *	@param	ReplacesId	The Tool key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbToolObj cached instances sorted by their primary keys for the duplicate ReplacesIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbToolObj> readToolByReplacesIdx( Short ReplacesId );

	/**
	 *	Get the map of GiKbToolObj instances sorted by their primary keys for the duplicate ReplacesIdx key.
	 *
	 *	@param	ReplacesId	The Tool key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbToolObj cached instances sorted by their primary keys for the duplicate ReplacesIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbToolObj> readToolByReplacesIdx( Short ReplacesId,
		boolean forceRead );

	IGiKbToolObj readCachedToolByIdIdx( short Id );

	IGiKbToolObj readCachedToolByNameIdx( String Name );

	List<IGiKbToolObj> readCachedToolByReplacesIdx( Short ReplacesId );

	void deepDisposeToolByIdIdx( short Id );

	void deepDisposeToolByNameIdx( String Name );

	void deepDisposeToolByReplacesIdx( Short ReplacesId );

	/**
	 *	Internal use only.
	 */
	IGiKbToolObj updateTool( IGiKbToolObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteTool( IGiKbToolObj Obj );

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
