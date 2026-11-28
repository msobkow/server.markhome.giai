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

public interface IGiKbProtRuleTypeTableObj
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
	 *	Instantiate a new RuleType instance.
	 *
	 *	@return	A new instance.
	 */
	IGiKbProtRuleTypeObj newInstance();

	/**
	 *	Instantiate a new RuleType edition of the specified RuleType instance.
	 *
	 *	@return	A new edition.
	 */
	IGiKbProtRuleTypeEditObj newEditInstance( IGiKbProtRuleTypeObj orig );

	/**
	 *	Construct an appropriate subclass instance based on the specified class code.
	 *
	 *	@param	backingClassCode	The backing store class code used to identify the proposed instance class.
	 *
	 *	@return	IGiKbProtRuleTypeEditObj instance, which may be a subclass of a RuleType instance.
	 */
	IGiKbProtRuleTypeObj constructByClassCode( int backingClassCode );

	/**
	 *	Internal use only.
	 */
	IGiKbProtRuleTypeObj realiseRuleType( IGiKbProtRuleTypeObj Obj );

	/**
	 *	Internal use only.
	 */
	IGiKbProtRuleTypeObj createRuleType( IGiKbProtRuleTypeObj Obj );

	/**
	 *	Read a RuleType-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The RuleType-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbProtRuleTypeObj readRuleType( Short pkey );

	/**
	 *	Read a RuleType-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The RuleType-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbProtRuleTypeObj readRuleType( Short pkey,
		boolean forceRead );

	IGiKbProtRuleTypeObj readCachedRuleType( Short pkey );

	public void reallyDeepDisposeRuleType( IGiKbProtRuleTypeObj obj );

	void deepDisposeRuleType( Short pkey );

	/**
	 *	Internal use only.
	 */
	IGiKbProtRuleTypeObj lockRuleType( Short pkey );

	/**
	 *	Return a sorted list of all the RuleType-derived instances in the database.
	 *
	 *	@return	List of IGiKbProtRuleTypeObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbProtRuleTypeObj> readAllRuleType();

	/**
	 *	Return a sorted map of all the RuleType-derived instances in the database.
	 *
	 *	@return	List of IGiKbProtRuleTypeObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbProtRuleTypeObj> readAllRuleType( boolean forceRead );

	List<IGiKbProtRuleTypeObj> readCachedAllRuleType();

	/**
	 *	Get the IGiKbProtRuleTypeObj instance for the primary key attributes.
	 *
	 *	@param	Id	The RuleType key attribute of the instance generating the id.
	 *
	 *	@return	IGiKbProtRuleTypeObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbProtRuleTypeObj readRuleTypeByIdIdx( short Id );

	/**
	 *	Get the IGiKbProtRuleTypeObj instance for the primary key attributes.
	 *
	 *	@param	Id	The RuleType key attribute of the instance generating the id.
	 *
	 *	@return	IGiKbProtRuleTypeObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbProtRuleTypeObj readRuleTypeByIdIdx( short Id,
		boolean forceRead );

	/**
	 *	Get the IGiKbProtRuleTypeObj instance for the unique NameIdx key.
	 *
	 *	@param	Name	The RuleType key attribute of the instance generating the id.
	 *
	 *	@return	IGiKbProtRuleTypeObj cached instance for the unique NameIdx key, or
	 *		null if no such instance exists.
	 */
	IGiKbProtRuleTypeObj readRuleTypeByNameIdx(String Name );

	/**
	 *	Get the IGiKbProtRuleTypeObj instance for the unique NameIdx key.
	 *
	 *	@param	Name	The RuleType key attribute of the instance generating the id.
	 *
	 *	@return	IGiKbProtRuleTypeObj refreshed instance for the unique NameIdx key, or
	 *		null if no such instance exists.
	 */
	IGiKbProtRuleTypeObj readRuleTypeByNameIdx(String Name,
		boolean forceRead );

	IGiKbProtRuleTypeObj readCachedRuleTypeByIdIdx( short Id );

	IGiKbProtRuleTypeObj readCachedRuleTypeByNameIdx( String Name );

	void deepDisposeRuleTypeByIdIdx( short Id );

	void deepDisposeRuleTypeByNameIdx( String Name );

	/**
	 *	Internal use only.
	 */
	IGiKbProtRuleTypeObj updateRuleType( IGiKbProtRuleTypeObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteRuleType( IGiKbProtRuleTypeObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	Id	The RuleType key attribute of the instance generating the id.
	 */
	void deleteRuleTypeByIdIdx( short Id );

	/**
	 *	Internal use only.
	 *
	 *	@param	Name	The RuleType key attribute of the instance generating the id.
	 */
	void deleteRuleTypeByNameIdx(String Name );
}
