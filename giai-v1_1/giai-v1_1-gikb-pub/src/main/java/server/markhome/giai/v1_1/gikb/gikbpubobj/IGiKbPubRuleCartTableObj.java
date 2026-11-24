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

public interface IGiKbPubRuleCartTableObj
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
	 *	Instantiate a new RuleCart instance.
	 *
	 *	@return	A new instance.
	 */
	IGiKbPubRuleCartObj newInstance();

	/**
	 *	Instantiate a new RuleCart edition of the specified RuleCart instance.
	 *
	 *	@return	A new edition.
	 */
	IGiKbPubRuleCartEditObj newEditInstance( IGiKbPubRuleCartObj orig );

	/**
	 *	Construct an appropriate subclass instance based on the specified class code.
	 *
	 *	@param	backingClassCode	The backing store class code used to identify the proposed instance class.
	 *
	 *	@return	IGiKbPubRuleCartObj instance, which may be a subclass of a RuleCart instance.
	 */
	IGiKbPubRuleCartObj constructByClassCode( int backingClassCode );

	/**
	 *	Internal use only.
	 */
	IGiKbPubRuleCartObj realiseRuleCart( IGiKbPubRuleCartObj Obj );

	/**
	 *	Internal use only.
	 */
	IGiKbPubRuleCartObj createRuleCart( IGiKbPubRuleCartObj Obj );

	/**
	 *	Read a RuleCart-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The RuleCart-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbPubRuleCartObj readRuleCart( IGiKbPubRuleCartPKey pkey );

	/**
	 *	Read a RuleCart-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The RuleCart-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbPubRuleCartObj readRuleCart( IGiKbPubRuleCartPKey pkey,
		boolean forceRead );

	/**
	 *	Read a RuleCart-derived instance by it's primary key.
	 *
	 *	@return	The RuleCart-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbPubRuleCartObj readRuleCart( long TenantId,
		long Id );

	/**
	 *	Read a RuleCart-derived instance by it's primary key.
	 *
	 *	@return	The RuleCart-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbPubRuleCartObj readRuleCart( long TenantId,
		long Id,
		boolean forceRead );

	IGiKbPubRuleCartObj readCachedRuleCart( IGiKbPubRuleCartPKey pkey );

	public void reallyDeepDisposeRuleCart( IGiKbPubRuleCartObj obj );

	void deepDisposeRuleCart( IGiKbPubRuleCartPKey pkey );

	/**
	 *	Internal use only.
	 */
	IGiKbPubRuleCartObj lockRuleCart( IGiKbPubRuleCartPKey pkey );

	/**
	 *	Return a sorted list of all the RuleCart-derived instances in the database.
	 *
	 *	@return	List of IGiKbPubRuleCartObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbPubRuleCartObj> readAllRuleCart();

	/**
	 *	Return a sorted map of all the RuleCart-derived instances in the database.
	 *
	 *	@return	List of IGiKbPubRuleCartObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbPubRuleCartObj> readAllRuleCart( boolean forceRead );

	List<IGiKbPubRuleCartObj> readCachedAllRuleCart();

	/**
	 *	Get the GiKbPubRuleCartObj instance for the primary key attributes.
	 *
	 *	@param	TenantId	The RuleCart key attribute of the instance generating the id.
	 *
	 *	@param	Id	The RuleCart key attribute of the instance generating the id.
	 *
	 *	@return	GiKbPubRuleCartObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbPubRuleCartObj readRuleCartByIdIdx( long TenantId,
		long Id );

	/**
	 *	Get the GiKbPubRuleCartObj instance for the primary key attributes.
	 *
	 *	@param	TenantId	The RuleCart key attribute of the instance generating the id.
	 *
	 *	@param	Id	The RuleCart key attribute of the instance generating the id.
	 *
	 *	@return	GiKbPubRuleCartObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbPubRuleCartObj readRuleCartByIdIdx( long TenantId,
		long Id,
		boolean forceRead );

	/**
	 *	Get the map of GiKbPubRuleCartObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The RuleCart key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubRuleCartObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubRuleCartObj> readRuleCartByTenantIdx( long TenantId );

	/**
	 *	Get the map of GiKbPubRuleCartObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The RuleCart key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubRuleCartObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubRuleCartObj> readRuleCartByTenantIdx( long TenantId,
		boolean forceRead );

	/**
	 *	Get the GiKbPubRuleCartObj instance for the unique NameIdx key.
	 *
	 *	@param	TenantId	The RuleCart key attribute of the instance generating the id.
	 *
	 *	@param	Name	The RuleCart key attribute of the instance generating the id.
	 *
	 *	@return	GiKbPubRuleCartObj cached instance for the unique NameIdx key, or
	 *		null if no such instance exists.
	 */
	IGiKbPubRuleCartObj readRuleCartByNameIdx(long TenantId,
		String Name );

	/**
	 *	Get the GiKbPubRuleCartObj instance for the unique NameIdx key.
	 *
	 *	@param	TenantId	The RuleCart key attribute of the instance generating the id.
	 *
	 *	@param	Name	The RuleCart key attribute of the instance generating the id.
	 *
	 *	@return	GiKbPubRuleCartObj refreshed instance for the unique NameIdx key, or
	 *		null if no such instance exists.
	 */
	IGiKbPubRuleCartObj readRuleCartByNameIdx(long TenantId,
		String Name,
		boolean forceRead );

	IGiKbPubRuleCartObj readCachedRuleCartByIdIdx( long TenantId,
		long Id );

	List<IGiKbPubRuleCartObj> readCachedRuleCartByTenantIdx( long TenantId );

	IGiKbPubRuleCartObj readCachedRuleCartByNameIdx( long TenantId,
		String Name );

	void deepDisposeRuleCartByIdIdx( long TenantId,
		long Id );

	void deepDisposeRuleCartByTenantIdx( long TenantId );

	void deepDisposeRuleCartByNameIdx( long TenantId,
		String Name );

	/**
	 *	Internal use only.
	 */
	IGiKbPubRuleCartObj updateRuleCart( IGiKbPubRuleCartObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteRuleCart( IGiKbPubRuleCartObj Obj );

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
