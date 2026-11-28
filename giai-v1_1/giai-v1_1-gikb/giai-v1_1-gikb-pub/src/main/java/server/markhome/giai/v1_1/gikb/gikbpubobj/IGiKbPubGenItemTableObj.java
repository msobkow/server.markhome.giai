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

public interface IGiKbPubGenItemTableObj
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
	 *	Instantiate a new GenItem instance.
	 *
	 *	@return	A new instance.
	 */
	IGiKbPubGenItemObj newInstance();

	/**
	 *	Instantiate a new GenItem edition of the specified GenItem instance.
	 *
	 *	@return	A new edition.
	 */
	IGiKbPubGenItemEditObj newEditInstance( IGiKbPubGenItemObj orig );

	/**
	 *	Construct an appropriate subclass instance based on the specified class code.
	 *
	 *	@param	backingClassCode	The backing store class code used to identify the proposed instance class.
	 *
	 *	@return	IGiKbPubGenItemObj instance, which may be a subclass of a GenItem instance.
	 */
	IGiKbPubGenItemObj constructByClassCode( int backingClassCode );

	/**
	 *	Internal use only.
	 */
	IGiKbPubGenItemObj realiseGenItem( IGiKbPubGenItemObj Obj );

	/**
	 *	Internal use only.
	 */
	IGiKbPubGenItemObj createGenItem( IGiKbPubGenItemObj Obj );

	/**
	 *	Read a GenItem-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The GenItem-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbPubGenItemObj readGenItem( IGiKbPubGenItemPKey pkey );

	/**
	 *	Read a GenItem-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The GenItem-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbPubGenItemObj readGenItem( IGiKbPubGenItemPKey pkey,
		boolean forceRead );

	/**
	 *	Read a GenItem-derived instance by it's primary key.
	 *
	 *	@return	The GenItem-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbPubGenItemObj readGenItem( long TenantId,
		long CartridgeId,
		long ItemId );

	/**
	 *	Read a GenItem-derived instance by it's primary key.
	 *
	 *	@return	The GenItem-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbPubGenItemObj readGenItem( long TenantId,
		long CartridgeId,
		long ItemId,
		boolean forceRead );

	IGiKbPubGenItemObj readCachedGenItem( IGiKbPubGenItemPKey pkey );

	public void reallyDeepDisposeGenItem( IGiKbPubGenItemObj obj );

	void deepDisposeGenItem( IGiKbPubGenItemPKey pkey );

	/**
	 *	Internal use only.
	 */
	IGiKbPubGenItemObj lockGenItem( IGiKbPubGenItemPKey pkey );

	/**
	 *	Return a sorted list of all the GenItem-derived instances in the database.
	 *
	 *	@return	List of IGiKbPubGenItemObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbPubGenItemObj> readAllGenItem();

	/**
	 *	Return a sorted map of all the GenItem-derived instances in the database.
	 *
	 *	@return	List of IGiKbPubGenItemObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbPubGenItemObj> readAllGenItem( boolean forceRead );

	List<IGiKbPubGenItemObj> readCachedAllGenItem();

	/**
	 *	Get the GiKbPubGenItemObj instance for the primary key attributes.
	 *
	 *	@param	TenantId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	ItemId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@return	GiKbPubGenItemObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbPubGenItemObj readGenItemByItemIdIdx( long TenantId,
		long CartridgeId,
		long ItemId );

	/**
	 *	Get the GiKbPubGenItemObj instance for the primary key attributes.
	 *
	 *	@param	TenantId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	ItemId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@return	GiKbPubGenItemObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbPubGenItemObj readGenItemByItemIdIdx( long TenantId,
		long CartridgeId,
		long ItemId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbPubGenItemObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGenItemObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGenItemObj> readGenItemByTenantIdx( long TenantId );

	/**
	 *	Get the map of GiKbPubGenItemObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGenItemObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGenItemObj> readGenItemByTenantIdx( long TenantId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbPubGenItemObj instances sorted by their primary keys for the duplicate CartIdx key.
	 *
	 *	@param	TenantId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGenItemObj cached instances sorted by their primary keys for the duplicate CartIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGenItemObj> readGenItemByCartIdx( long TenantId,
		long CartridgeId );

	/**
	 *	Get the map of GiKbPubGenItemObj instances sorted by their primary keys for the duplicate CartIdx key.
	 *
	 *	@param	TenantId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGenItemObj cached instances sorted by their primary keys for the duplicate CartIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGenItemObj> readGenItemByCartIdx( long TenantId,
		long CartridgeId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbPubGenItemObj instances sorted by their primary keys for the duplicate RuleTypeIdx key.
	 *
	 *	@param	RuleTypeId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGenItemObj cached instances sorted by their primary keys for the duplicate RuleTypeIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGenItemObj> readGenItemByRuleTypeIdx( short RuleTypeId );

	/**
	 *	Get the map of GiKbPubGenItemObj instances sorted by their primary keys for the duplicate RuleTypeIdx key.
	 *
	 *	@param	RuleTypeId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGenItemObj cached instances sorted by their primary keys for the duplicate RuleTypeIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGenItemObj> readGenItemByRuleTypeIdx( short RuleTypeId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbPubGenItemObj instances sorted by their primary keys for the duplicate ToolSetIdx key.
	 *
	 *	@param	ToolSetId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGenItemObj cached instances sorted by their primary keys for the duplicate ToolSetIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGenItemObj> readGenItemByToolSetIdx( short ToolSetId );

	/**
	 *	Get the map of GiKbPubGenItemObj instances sorted by their primary keys for the duplicate ToolSetIdx key.
	 *
	 *	@param	ToolSetId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGenItemObj cached instances sorted by their primary keys for the duplicate ToolSetIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGenItemObj> readGenItemByToolSetIdx( short ToolSetId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbPubGenItemObj instances sorted by their primary keys for the duplicate ScopeIdx key.
	 *
	 *	@param	ScopeDefId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGenItemObj cached instances sorted by their primary keys for the duplicate ScopeIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGenItemObj> readGenItemByScopeIdx( Short ScopeDefId );

	/**
	 *	Get the map of GiKbPubGenItemObj instances sorted by their primary keys for the duplicate ScopeIdx key.
	 *
	 *	@param	ScopeDefId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGenItemObj cached instances sorted by their primary keys for the duplicate ScopeIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGenItemObj> readGenItemByScopeIdx( Short ScopeDefId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbPubGenItemObj instances sorted by their primary keys for the duplicate GenDefIdx key.
	 *
	 *	@param	GenDefId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGenItemObj cached instances sorted by their primary keys for the duplicate GenDefIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGenItemObj> readGenItemByGenDefIdx( short GenDefId );

	/**
	 *	Get the map of GiKbPubGenItemObj instances sorted by their primary keys for the duplicate GenDefIdx key.
	 *
	 *	@param	GenDefId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGenItemObj cached instances sorted by their primary keys for the duplicate GenDefIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGenItemObj> readGenItemByGenDefIdx( short GenDefId,
		boolean forceRead );

	/**
	 *	Get the GiKbPubGenItemObj instance for the unique AltIdx key.
	 *
	 *	@param	Name	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	ToolSetId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	ScopeDefId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	GenDefId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@return	GiKbPubGenItemObj cached instance for the unique AltIdx key, or
	 *		null if no such instance exists.
	 */
	IGiKbPubGenItemObj readGenItemByAltIdx(String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId );

	/**
	 *	Get the GiKbPubGenItemObj instance for the unique AltIdx key.
	 *
	 *	@param	Name	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	ToolSetId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	ScopeDefId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	GenDefId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@return	GiKbPubGenItemObj refreshed instance for the unique AltIdx key, or
	 *		null if no such instance exists.
	 */
	IGiKbPubGenItemObj readGenItemByAltIdx(String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbPubGenItemObj instances sorted by their primary keys for the duplicate GelExecIdx key.
	 *
	 *	@param	GelExecutableTenantId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableGelCacheId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGenItemObj cached instances sorted by their primary keys for the duplicate GelExecIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGenItemObj> readGenItemByGelExecIdx( Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId );

	/**
	 *	Get the map of GiKbPubGenItemObj instances sorted by their primary keys for the duplicate GelExecIdx key.
	 *
	 *	@param	GelExecutableTenantId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableGelCacheId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGenItemObj cached instances sorted by their primary keys for the duplicate GelExecIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGenItemObj> readGenItemByGelExecIdx( Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbPubGenItemObj instances sorted by their primary keys for the duplicate ProbeIdx key.
	 *
	 *	@param	ProbeTenantId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	ProbeCartridgeId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	ProbeGenItemId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGenItemObj cached instances sorted by their primary keys for the duplicate ProbeIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGenItemObj> readGenItemByProbeIdx( Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId );

	/**
	 *	Get the map of GiKbPubGenItemObj instances sorted by their primary keys for the duplicate ProbeIdx key.
	 *
	 *	@param	ProbeTenantId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	ProbeCartridgeId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	ProbeGenItemId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGenItemObj cached instances sorted by their primary keys for the duplicate ProbeIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGenItemObj> readGenItemByProbeIdx( Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId,
		boolean forceRead );

	IGiKbPubGenItemObj readCachedGenItemByItemIdIdx( long TenantId,
		long CartridgeId,
		long ItemId );

	List<IGiKbPubGenItemObj> readCachedGenItemByTenantIdx( long TenantId );

	List<IGiKbPubGenItemObj> readCachedGenItemByCartIdx( long TenantId,
		long CartridgeId );

	List<IGiKbPubGenItemObj> readCachedGenItemByRuleTypeIdx( short RuleTypeId );

	List<IGiKbPubGenItemObj> readCachedGenItemByToolSetIdx( short ToolSetId );

	List<IGiKbPubGenItemObj> readCachedGenItemByScopeIdx( Short ScopeDefId );

	List<IGiKbPubGenItemObj> readCachedGenItemByGenDefIdx( short GenDefId );

	IGiKbPubGenItemObj readCachedGenItemByAltIdx( String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId );

	List<IGiKbPubGenItemObj> readCachedGenItemByGelExecIdx( Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId );

	List<IGiKbPubGenItemObj> readCachedGenItemByProbeIdx( Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId );

	void deepDisposeGenItemByItemIdIdx( long TenantId,
		long CartridgeId,
		long ItemId );

	void deepDisposeGenItemByTenantIdx( long TenantId );

	void deepDisposeGenItemByCartIdx( long TenantId,
		long CartridgeId );

	void deepDisposeGenItemByRuleTypeIdx( short RuleTypeId );

	void deepDisposeGenItemByToolSetIdx( short ToolSetId );

	void deepDisposeGenItemByScopeIdx( Short ScopeDefId );

	void deepDisposeGenItemByGenDefIdx( short GenDefId );

	void deepDisposeGenItemByAltIdx( String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId );

	void deepDisposeGenItemByGelExecIdx( Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId );

	void deepDisposeGenItemByProbeIdx( Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId );

	/**
	 *	Internal use only.
	 */
	IGiKbPubGenItemObj updateGenItem( IGiKbPubGenItemObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteGenItem( IGiKbPubGenItemObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	ItemId	The GenItem key attribute of the instance generating the id.
	 */
	void deleteGenItemByItemIdIdx( long TenantId,
		long CartridgeId,
		long ItemId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GenItem key attribute of the instance generating the id.
	 */
	void deleteGenItemByTenantIdx( long TenantId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenItem key attribute of the instance generating the id.
	 */
	void deleteGenItemByCartIdx( long TenantId,
		long CartridgeId );

	/**
	 *	Internal use only.
	 *
	 *	@param	RuleTypeId	The GenItem key attribute of the instance generating the id.
	 */
	void deleteGenItemByRuleTypeIdx( short RuleTypeId );

	/**
	 *	Internal use only.
	 *
	 *	@param	ToolSetId	The GenItem key attribute of the instance generating the id.
	 */
	void deleteGenItemByToolSetIdx( short ToolSetId );

	/**
	 *	Internal use only.
	 *
	 *	@param	ScopeDefId	The GenItem key attribute of the instance generating the id.
	 */
	void deleteGenItemByScopeIdx( Short ScopeDefId );

	/**
	 *	Internal use only.
	 *
	 *	@param	GenDefId	The GenItem key attribute of the instance generating the id.
	 */
	void deleteGenItemByGenDefIdx( short GenDefId );

	/**
	 *	Internal use only.
	 *
	 *	@param	Name	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	ToolSetId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	ScopeDefId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	GenDefId	The GenItem key attribute of the instance generating the id.
	 */
	void deleteGenItemByAltIdx(String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId );

	/**
	 *	Internal use only.
	 *
	 *	@param	GelExecutableTenantId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableGelCacheId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableId	The GenItem key attribute of the instance generating the id.
	 */
	void deleteGenItemByGelExecIdx( Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId );

	/**
	 *	Internal use only.
	 *
	 *	@param	ProbeTenantId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	ProbeCartridgeId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	ProbeGenItemId	The GenItem key attribute of the instance generating the id.
	 */
	void deleteGenItemByProbeIdx( Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId );
}
