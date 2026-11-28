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

public interface IGiKbToolSetTableObj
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
	 *	Instantiate a new ToolSet instance.
	 *
	 *	@return	A new instance.
	 */
	IGiKbToolSetObj newInstance();

	/**
	 *	Instantiate a new ToolSet edition of the specified ToolSet instance.
	 *
	 *	@return	A new edition.
	 */
	IGiKbToolSetEditObj newEditInstance( IGiKbToolSetObj orig );

	/**
	 *	Construct an appropriate subclass instance based on the specified class code.
	 *
	 *	@param	backingClassCode	The backing store class code used to identify the proposed instance class.
	 *
	 *	@return	IGiKbToolSetObj instance, which may be a subclass of a ToolSet instance.
	 */
	IGiKbToolSetObj constructByClassCode( int backingClassCode );

	/**
	 *	Internal use only.
	 */
	IGiKbToolSetObj realiseToolSet( IGiKbToolSetObj Obj );

	/**
	 *	Internal use only.
	 */
	IGiKbToolSetObj createToolSet( IGiKbToolSetObj Obj );

	/**
	 *	Read a ToolSet-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The ToolSet-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbToolSetObj readToolSet( $implCommaIJavaOptAtomType$ pkey );

	/**
	 *	Read a ToolSet-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The ToolSet-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbToolSetObj readToolSet( $implCommaIJavaOptAtomType$ pkey,
		boolean forceRead );

	IGiKbToolSetObj readCachedToolSet( $implCommaIJavaOptAtomType$ pkey );

	public void reallyDeepDisposeToolSet( IGiKbToolSetObj obj );

	void deepDisposeToolSet( $implCommaIJavaOptAtomType$ pkey );

	/**
	 *	Internal use only.
	 */
	IGiKbToolSetObj lockToolSet( $implCommaIJavaOptAtomType$ pkey );

	/**
	 *	Return a sorted list of all the ToolSet-derived instances in the database.
	 *
	 *	@return	List of IGiKbToolSetObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbToolSetObj> readAllToolSet();

	/**
	 *	Return a sorted map of all the ToolSet-derived instances in the database.
	 *
	 *	@return	List of IGiKbToolSetObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbToolSetObj> readAllToolSet( boolean forceRead );

	List<IGiKbToolSetObj> readCachedAllToolSet();

	/**
	 *	Get the GiKbToolSetObj instance for the primary key attributes.
	 *
	 *	@param	Id	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return	GiKbToolSetObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbToolSetObj readToolSetByIdIdx( short Id );

	/**
	 *	Get the GiKbToolSetObj instance for the primary key attributes.
	 *
	 *	@param	Id	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return	GiKbToolSetObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbToolSetObj readToolSetByIdIdx( short Id,
		boolean forceRead );

	/**
	 *	Get the GiKbToolSetObj instance for the unique NameIdx key.
	 *
	 *	@param	Name	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return	GiKbToolSetObj cached instance for the unique NameIdx key, or
	 *		null if no such instance exists.
	 */
	IGiKbToolSetObj readToolSetByNameIdx(String Name );

	/**
	 *	Get the GiKbToolSetObj instance for the unique NameIdx key.
	 *
	 *	@param	Name	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return	GiKbToolSetObj refreshed instance for the unique NameIdx key, or
	 *		null if no such instance exists.
	 */
	IGiKbToolSetObj readToolSetByNameIdx(String Name,
		boolean forceRead );

	/**
	 *	Get the map of GiKbToolSetObj instances sorted by their primary keys for the duplicate Tool0Idx key.
	 *
	 *	@param	ToolId0	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbToolSetObj cached instances sorted by their primary keys for the duplicate Tool0Idx key,
	 *		which may be an empty set.
	 */
	List<IGiKbToolSetObj> readToolSetByTool0Idx( short ToolId0 );

	/**
	 *	Get the map of GiKbToolSetObj instances sorted by their primary keys for the duplicate Tool0Idx key.
	 *
	 *	@param	ToolId0	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbToolSetObj cached instances sorted by their primary keys for the duplicate Tool0Idx key,
	 *		which may be an empty set.
	 */
	List<IGiKbToolSetObj> readToolSetByTool0Idx( short ToolId0,
		boolean forceRead );

	/**
	 *	Get the map of GiKbToolSetObj instances sorted by their primary keys for the duplicate Tool1Idx key.
	 *
	 *	@param	ToolId1	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbToolSetObj cached instances sorted by their primary keys for the duplicate Tool1Idx key,
	 *		which may be an empty set.
	 */
	List<IGiKbToolSetObj> readToolSetByTool1Idx( Short ToolId1 );

	/**
	 *	Get the map of GiKbToolSetObj instances sorted by their primary keys for the duplicate Tool1Idx key.
	 *
	 *	@param	ToolId1	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbToolSetObj cached instances sorted by their primary keys for the duplicate Tool1Idx key,
	 *		which may be an empty set.
	 */
	List<IGiKbToolSetObj> readToolSetByTool1Idx( Short ToolId1,
		boolean forceRead );

	/**
	 *	Get the map of GiKbToolSetObj instances sorted by their primary keys for the duplicate Tool2Idx key.
	 *
	 *	@param	ToolId2	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbToolSetObj cached instances sorted by their primary keys for the duplicate Tool2Idx key,
	 *		which may be an empty set.
	 */
	List<IGiKbToolSetObj> readToolSetByTool2Idx( Short ToolId2 );

	/**
	 *	Get the map of GiKbToolSetObj instances sorted by their primary keys for the duplicate Tool2Idx key.
	 *
	 *	@param	ToolId2	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbToolSetObj cached instances sorted by their primary keys for the duplicate Tool2Idx key,
	 *		which may be an empty set.
	 */
	List<IGiKbToolSetObj> readToolSetByTool2Idx( Short ToolId2,
		boolean forceRead );

	/**
	 *	Get the map of GiKbToolSetObj instances sorted by their primary keys for the duplicate Tool3Idx key.
	 *
	 *	@param	ToolId3	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbToolSetObj cached instances sorted by their primary keys for the duplicate Tool3Idx key,
	 *		which may be an empty set.
	 */
	List<IGiKbToolSetObj> readToolSetByTool3Idx( Short ToolId3 );

	/**
	 *	Get the map of GiKbToolSetObj instances sorted by their primary keys for the duplicate Tool3Idx key.
	 *
	 *	@param	ToolId3	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbToolSetObj cached instances sorted by their primary keys for the duplicate Tool3Idx key,
	 *		which may be an empty set.
	 */
	List<IGiKbToolSetObj> readToolSetByTool3Idx( Short ToolId3,
		boolean forceRead );

	/**
	 *	Get the map of GiKbToolSetObj instances sorted by their primary keys for the duplicate Tool4Idx key.
	 *
	 *	@param	ToolId4	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbToolSetObj cached instances sorted by their primary keys for the duplicate Tool4Idx key,
	 *		which may be an empty set.
	 */
	List<IGiKbToolSetObj> readToolSetByTool4Idx( Short ToolId4 );

	/**
	 *	Get the map of GiKbToolSetObj instances sorted by their primary keys for the duplicate Tool4Idx key.
	 *
	 *	@param	ToolId4	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbToolSetObj cached instances sorted by their primary keys for the duplicate Tool4Idx key,
	 *		which may be an empty set.
	 */
	List<IGiKbToolSetObj> readToolSetByTool4Idx( Short ToolId4,
		boolean forceRead );

	/**
	 *	Get the map of GiKbToolSetObj instances sorted by their primary keys for the duplicate Tool5Idx key.
	 *
	 *	@param	ToolId5	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbToolSetObj cached instances sorted by their primary keys for the duplicate Tool5Idx key,
	 *		which may be an empty set.
	 */
	List<IGiKbToolSetObj> readToolSetByTool5Idx( Short ToolId5 );

	/**
	 *	Get the map of GiKbToolSetObj instances sorted by their primary keys for the duplicate Tool5Idx key.
	 *
	 *	@param	ToolId5	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbToolSetObj cached instances sorted by their primary keys for the duplicate Tool5Idx key,
	 *		which may be an empty set.
	 */
	List<IGiKbToolSetObj> readToolSetByTool5Idx( Short ToolId5,
		boolean forceRead );

	/**
	 *	Get the map of GiKbToolSetObj instances sorted by their primary keys for the duplicate Tool6Idx key.
	 *
	 *	@param	ToolId6	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbToolSetObj cached instances sorted by their primary keys for the duplicate Tool6Idx key,
	 *		which may be an empty set.
	 */
	List<IGiKbToolSetObj> readToolSetByTool6Idx( Short ToolId6 );

	/**
	 *	Get the map of GiKbToolSetObj instances sorted by their primary keys for the duplicate Tool6Idx key.
	 *
	 *	@param	ToolId6	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbToolSetObj cached instances sorted by their primary keys for the duplicate Tool6Idx key,
	 *		which may be an empty set.
	 */
	List<IGiKbToolSetObj> readToolSetByTool6Idx( Short ToolId6,
		boolean forceRead );

	/**
	 *	Get the map of GiKbToolSetObj instances sorted by their primary keys for the duplicate Tool7Idx key.
	 *
	 *	@param	ToolId7	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbToolSetObj cached instances sorted by their primary keys for the duplicate Tool7Idx key,
	 *		which may be an empty set.
	 */
	List<IGiKbToolSetObj> readToolSetByTool7Idx( Short ToolId7 );

	/**
	 *	Get the map of GiKbToolSetObj instances sorted by their primary keys for the duplicate Tool7Idx key.
	 *
	 *	@param	ToolId7	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbToolSetObj cached instances sorted by their primary keys for the duplicate Tool7Idx key,
	 *		which may be an empty set.
	 */
	List<IGiKbToolSetObj> readToolSetByTool7Idx( Short ToolId7,
		boolean forceRead );

	IGiKbToolSetObj readCachedToolSetByIdIdx( short Id );

	IGiKbToolSetObj readCachedToolSetByNameIdx( String Name );

	List<IGiKbToolSetObj> readCachedToolSetByTool0Idx( short ToolId0 );

	List<IGiKbToolSetObj> readCachedToolSetByTool1Idx( Short ToolId1 );

	List<IGiKbToolSetObj> readCachedToolSetByTool2Idx( Short ToolId2 );

	List<IGiKbToolSetObj> readCachedToolSetByTool3Idx( Short ToolId3 );

	List<IGiKbToolSetObj> readCachedToolSetByTool4Idx( Short ToolId4 );

	List<IGiKbToolSetObj> readCachedToolSetByTool5Idx( Short ToolId5 );

	List<IGiKbToolSetObj> readCachedToolSetByTool6Idx( Short ToolId6 );

	List<IGiKbToolSetObj> readCachedToolSetByTool7Idx( Short ToolId7 );

	void deepDisposeToolSetByIdIdx( short Id );

	void deepDisposeToolSetByNameIdx( String Name );

	void deepDisposeToolSetByTool0Idx( short ToolId0 );

	void deepDisposeToolSetByTool1Idx( Short ToolId1 );

	void deepDisposeToolSetByTool2Idx( Short ToolId2 );

	void deepDisposeToolSetByTool3Idx( Short ToolId3 );

	void deepDisposeToolSetByTool4Idx( Short ToolId4 );

	void deepDisposeToolSetByTool5Idx( Short ToolId5 );

	void deepDisposeToolSetByTool6Idx( Short ToolId6 );

	void deepDisposeToolSetByTool7Idx( Short ToolId7 );

	/**
	 *	Internal use only.
	 */
	IGiKbToolSetObj updateToolSet( IGiKbToolSetObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteToolSet( IGiKbToolSetObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	Id	The ToolSet key attribute of the instance generating the id.
	 */
	void deleteToolSetByIdIdx( short Id );

	/**
	 *	Internal use only.
	 *
	 *	@param	Name	The ToolSet key attribute of the instance generating the id.
	 */
	void deleteToolSetByNameIdx(String Name );

	/**
	 *	Internal use only.
	 *
	 *	@param	ToolId0	The ToolSet key attribute of the instance generating the id.
	 */
	void deleteToolSetByTool0Idx( short ToolId0 );

	/**
	 *	Internal use only.
	 *
	 *	@param	ToolId1	The ToolSet key attribute of the instance generating the id.
	 */
	void deleteToolSetByTool1Idx( Short ToolId1 );

	/**
	 *	Internal use only.
	 *
	 *	@param	ToolId2	The ToolSet key attribute of the instance generating the id.
	 */
	void deleteToolSetByTool2Idx( Short ToolId2 );

	/**
	 *	Internal use only.
	 *
	 *	@param	ToolId3	The ToolSet key attribute of the instance generating the id.
	 */
	void deleteToolSetByTool3Idx( Short ToolId3 );

	/**
	 *	Internal use only.
	 *
	 *	@param	ToolId4	The ToolSet key attribute of the instance generating the id.
	 */
	void deleteToolSetByTool4Idx( Short ToolId4 );

	/**
	 *	Internal use only.
	 *
	 *	@param	ToolId5	The ToolSet key attribute of the instance generating the id.
	 */
	void deleteToolSetByTool5Idx( Short ToolId5 );

	/**
	 *	Internal use only.
	 *
	 *	@param	ToolId6	The ToolSet key attribute of the instance generating the id.
	 */
	void deleteToolSetByTool6Idx( Short ToolId6 );

	/**
	 *	Internal use only.
	 *
	 *	@param	ToolId7	The ToolSet key attribute of the instance generating the id.
	 */
	void deleteToolSetByTool7Idx( Short ToolId7 );
}
