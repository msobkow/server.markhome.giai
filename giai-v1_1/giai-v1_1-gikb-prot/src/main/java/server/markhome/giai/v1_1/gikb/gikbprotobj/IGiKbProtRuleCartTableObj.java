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

public interface IGiKbProtRuleCartTableObj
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
	 *	Instantiate a new RuleCart instance.
	 *
	 *	@return	A new instance.
	 */
	IGiKbProtRuleCartObj newInstance();

	/**
	 *	Instantiate a new RuleCart edition of the specified RuleCart instance.
	 *
	 *	@return	A new edition.
	 */
	IGiKbProtRuleCartEditObj newEditInstance( IGiKbProtRuleCartObj orig );

	/**
	 *	Construct an appropriate subclass instance based on the specified class code.
	 *
	 *	@param	backingClassCode	The backing store class code used to identify the proposed instance class.
	 *
	 *	@return	IGiKbProtRuleCartEditObj instance, which may be a subclass of a RuleCart instance.
	 */
	IGiKbProtRuleCartObj constructByClassCode( int backingClassCode );

	/**
	 *	Internal use only.
	 */
	IGiKbProtRuleCartObj realiseRuleCart( IGiKbProtRuleCartObj Obj );

	/**
	 *	Internal use only.
	 */
	IGiKbProtRuleCartObj createRuleCart( IGiKbProtRuleCartObj Obj );

	/**
	 *	Read a RuleCart-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The RuleCart-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbProtRuleCartObj readRuleCart( IGiKbProtRuleCartPKey pkey );

	/**
	 *	Read a RuleCart-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The RuleCart-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbProtRuleCartObj readRuleCart( IGiKbProtRuleCartPKey pkey,
		boolean forceRead );

	/**
	 *	Read a RuleCart-derived instance by it's primary key.
	 *
	 *	@return	The RuleCart-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbProtRuleCartObj readRuleCart( long TenantId,
		long Id );

	/**
	 *	Read a RuleCart-derived instance by it's primary key.
	 *
	 *	@return	The RuleCart-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbProtRuleCartObj readRuleCart( long TenantId,
		long Id,
		boolean forceRead );

	IGiKbProtRuleCartObj readCachedRuleCart( IGiKbProtRuleCartPKey pkey );

	public void reallyDeepDisposeRuleCart( IGiKbProtRuleCartObj obj );

	void deepDisposeRuleCart( IGiKbProtRuleCartPKey pkey );

	/**
	 *	Internal use only.
	 */
	IGiKbProtRuleCartObj lockRuleCart( IGiKbProtRuleCartPKey pkey );

	/**
	 *	Return a sorted list of all the RuleCart-derived instances in the database.
	 *
	 *	@return	List of IGiKbProtRuleCartObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbProtRuleCartObj> readAllRuleCart();

	/**
	 *	Return a sorted map of all the RuleCart-derived instances in the database.
	 *
	 *	@return	List of IGiKbProtRuleCartObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbProtRuleCartObj> readAllRuleCart( boolean forceRead );

	List<IGiKbProtRuleCartObj> readCachedAllRuleCart();

	/**
	 *	Get the IGiKbProtRuleCartObj instance for the primary key attributes.
	 *
	 *	@param	TenantId	The RuleCart key attribute of the instance generating the id.
	 *
	 *	@param	Id	The RuleCart key attribute of the instance generating the id.
	 *
	 *	@return	IGiKbProtRuleCartObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbProtRuleCartObj readRuleCartByIdIdx( long TenantId,
		long Id );

	/**
	 *	Get the IGiKbProtRuleCartObj instance for the primary key attributes.
	 *
	 *	@param	TenantId	The RuleCart key attribute of the instance generating the id.
	 *
	 *	@param	Id	The RuleCart key attribute of the instance generating the id.
	 *
	 *	@return	IGiKbProtRuleCartObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbProtRuleCartObj readRuleCartByIdIdx( long TenantId,
		long Id,
		boolean forceRead );

	/**
	 *	Get the map of List<IGiKbProtRuleCartObj> instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The RuleCart key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtRuleCartObj> cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtRuleCartObj> readRuleCartByTenantIdx( long TenantId );

	/**
	 *	Get the map of List<IGiKbProtRuleCartObj> instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The RuleCart key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtRuleCartObj> cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtRuleCartObj> readRuleCartByTenantIdx( long TenantId,
		boolean forceRead );

	/**
	 *	Get the IGiKbProtRuleCartObj instance for the unique NameIdx key.
	 *
	 *	@param	TenantId	The RuleCart key attribute of the instance generating the id.
	 *
	 *	@param	Name	The RuleCart key attribute of the instance generating the id.
	 *
	 *	@return	IGiKbProtRuleCartObj cached instance for the unique NameIdx key, or
	 *		null if no such instance exists.
	 */
	IGiKbProtRuleCartObj readRuleCartByNameIdx(long TenantId,
		String Name );

	/**
	 *	Get the IGiKbProtRuleCartObj instance for the unique NameIdx key.
	 *
	 *	@param	TenantId	The RuleCart key attribute of the instance generating the id.
	 *
	 *	@param	Name	The RuleCart key attribute of the instance generating the id.
	 *
	 *	@return	IGiKbProtRuleCartObj refreshed instance for the unique NameIdx key, or
	 *		null if no such instance exists.
	 */
	IGiKbProtRuleCartObj readRuleCartByNameIdx(long TenantId,
		String Name,
		boolean forceRead );

	IGiKbProtRuleCartObj readCachedRuleCartByIdIdx( long TenantId,
		long Id );

	List<List<IGiKbProtRuleCartObj>> readCachedRuleCartByTenantIdx( long TenantId );

	IGiKbProtRuleCartObj readCachedRuleCartByNameIdx( long TenantId,
		String Name );

	void deepDisposeRuleCartByIdIdx( long TenantId,
		long Id );

	void deepDisposeRuleCartByTenantIdx( long TenantId );

	void deepDisposeRuleCartByNameIdx( long TenantId,
		String Name );

	/**
	 *	Internal use only.
	 */
	IGiKbProtRuleCartObj updateRuleCart( IGiKbProtRuleCartObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteRuleCart( IGiKbProtRuleCartObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The RuleCart key attribute of the instance generating the id.
	 *
	 *	@param	Id	The RuleCart key attribute of the instance generating the id.
	 */
	void deleteRuleCartByIdIdx( long TenantId,
		long Id );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The RuleCart key attribute of the instance generating the id.
	 */
	void deleteRuleCartByTenantIdx( long TenantId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The RuleCart key attribute of the instance generating the id.
	 *
	 *	@param	Name	The RuleCart key attribute of the instance generating the id.
	 */
	void deleteRuleCartByNameIdx(long TenantId,
		String Name );
}
