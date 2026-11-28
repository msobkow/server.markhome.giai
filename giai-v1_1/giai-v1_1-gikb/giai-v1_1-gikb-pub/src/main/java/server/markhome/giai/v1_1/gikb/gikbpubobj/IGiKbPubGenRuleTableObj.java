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

public interface IGiKbPubGenRuleTableObj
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
	 *	Instantiate a new GenRule instance.
	 *
	 *	@return	A new instance.
	 */
	IGiKbPubGenRuleObj newInstance();

	/**
	 *	Instantiate a new GenRule edition of the specified GenRule instance.
	 *
	 *	@return	A new edition.
	 */
	IGiKbPubGenRuleEditObj newEditInstance( IGiKbPubGenRuleObj orig );

	/**
	 *	Internal use only.
	 */
	IGiKbPubGenRuleObj realiseGenRule( IGiKbPubGenRuleObj Obj );

	/**
	 *	Internal use only.
	 */
	IGiKbPubGenRuleObj createGenRule( IGiKbPubGenRuleObj Obj );

	/**
	 *	Read a GenRule-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The GenRule-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbPubGenRuleObj readGenRule( IGiKbPubGenRulePKey pkey );

	/**
	 *	Read a GenRule-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The GenRule-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbPubGenRuleObj readGenRule( IGiKbPubGenRulePKey pkey,
		boolean forceRead );

	/**
	 *	Read a GenRule-derived instance by it's primary key.
	 *
	 *	@return	The GenRule-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbPubGenRuleObj readGenRule( long TenantId,
		long CartridgeId,
		long ItemId );

	/**
	 *	Read a GenRule-derived instance by it's primary key.
	 *
	 *	@return	The GenRule-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbPubGenRuleObj readGenRule( long TenantId,
		long CartridgeId,
		long ItemId,
		boolean forceRead );

	IGiKbPubGenRuleObj readCachedGenRule( IGiKbPubGenRulePKey pkey );

	public void reallyDeepDisposeGenRule( IGiKbPubGenRuleObj obj );

	void deepDisposeGenRule( IGiKbPubGenRulePKey pkey );

	/**
	 *	Internal use only.
	 */
	IGiKbPubGenRuleObj lockGenRule( IGiKbPubGenRulePKey pkey );

	/**
	 *	Return a sorted list of all the GenRule-derived instances in the database.
	 *
	 *	@return	List of IGiKbPubGenRuleObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbPubGenRuleObj> readAllGenRule();

	/**
	 *	Return a sorted map of all the GenRule-derived instances in the database.
	 *
	 *	@return	List of IGiKbPubGenRuleObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbPubGenRuleObj> readAllGenRule( boolean forceRead );

	List<IGiKbPubGenRuleObj> readCachedAllGenRule();

	/**
	 *	Get the GiKbPubGenItemObj instance for the primary key attributes.
	 *
	 *	@param	TenantId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	ItemId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@return	GiKbPubGenItemObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbPubGenRuleObj readGenRuleByItemIdIdx( long TenantId,
		long CartridgeId,
		long ItemId );

	/**
	 *	Get the GiKbPubGenItemObj instance for the primary key attributes.
	 *
	 *	@param	TenantId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	ItemId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@return	GiKbPubGenItemObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbPubGenRuleObj readGenRuleByItemIdIdx( long TenantId,
		long CartridgeId,
		long ItemId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbPubGenItemObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGenRuleObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGenRuleObj> readGenRuleByTenantIdx( long TenantId );

	/**
	 *	Get the map of GiKbPubGenRuleObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGenRuleObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGenRuleObj> readGenRuleByTenantIdx( long TenantId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbPubGenItemObj instances sorted by their primary keys for the duplicate CartIdx key.
	 *
	 *	@param	TenantId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGenRuleObj cached instances sorted by their primary keys for the duplicate CartIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGenRuleObj> readGenRuleByCartIdx( long TenantId,
		long CartridgeId );

	/**
	 *	Get the map of GiKbPubGenRuleObj instances sorted by their primary keys for the duplicate CartIdx key.
	 *
	 *	@param	TenantId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGenRuleObj cached instances sorted by their primary keys for the duplicate CartIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGenRuleObj> readGenRuleByCartIdx( long TenantId,
		long CartridgeId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbPubGenItemObj instances sorted by their primary keys for the duplicate RuleTypeIdx key.
	 *
	 *	@param	RuleTypeId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGenRuleObj cached instances sorted by their primary keys for the duplicate RuleTypeIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGenRuleObj> readGenRuleByRuleTypeIdx( short RuleTypeId );

	/**
	 *	Get the map of GiKbPubGenRuleObj instances sorted by their primary keys for the duplicate RuleTypeIdx key.
	 *
	 *	@param	RuleTypeId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGenRuleObj cached instances sorted by their primary keys for the duplicate RuleTypeIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGenRuleObj> readGenRuleByRuleTypeIdx( short RuleTypeId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbPubGenItemObj instances sorted by their primary keys for the duplicate ToolSetIdx key.
	 *
	 *	@param	ToolSetId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGenRuleObj cached instances sorted by their primary keys for the duplicate ToolSetIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGenRuleObj> readGenRuleByToolSetIdx( short ToolSetId );

	/**
	 *	Get the map of GiKbPubGenRuleObj instances sorted by their primary keys for the duplicate ToolSetIdx key.
	 *
	 *	@param	ToolSetId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGenRuleObj cached instances sorted by their primary keys for the duplicate ToolSetIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGenRuleObj> readGenRuleByToolSetIdx( short ToolSetId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbPubGenItemObj instances sorted by their primary keys for the duplicate ScopeIdx key.
	 *
	 *	@param	ScopeDefId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGenRuleObj cached instances sorted by their primary keys for the duplicate ScopeIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGenRuleObj> readGenRuleByScopeIdx( Short ScopeDefId );

	/**
	 *	Get the map of GiKbPubGenRuleObj instances sorted by their primary keys for the duplicate ScopeIdx key.
	 *
	 *	@param	ScopeDefId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGenRuleObj cached instances sorted by their primary keys for the duplicate ScopeIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGenRuleObj> readGenRuleByScopeIdx( Short ScopeDefId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbPubGenItemObj instances sorted by their primary keys for the duplicate GenDefIdx key.
	 *
	 *	@param	GenDefId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGenRuleObj cached instances sorted by their primary keys for the duplicate GenDefIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGenRuleObj> readGenRuleByGenDefIdx( short GenDefId );

	/**
	 *	Get the map of GiKbPubGenRuleObj instances sorted by their primary keys for the duplicate GenDefIdx key.
	 *
	 *	@param	GenDefId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGenRuleObj cached instances sorted by their primary keys for the duplicate GenDefIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGenRuleObj> readGenRuleByGenDefIdx( short GenDefId,
		boolean forceRead );

	/**
	 *	Get the GiKbPubGenItemObj instance for the unique AltIdx key.
	 *
	 *	@param	Name	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	ToolSetId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	ScopeDefId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	GenDefId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@return	GiKbPubGenItemObj cached instance for the unique AltIdx key, or
	 *		null if no such instance exists.
	 */
	IGiKbPubGenRuleObj readGenRuleByAltIdx( String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId );

	/**
	 *	Get the GiKbPubGenItemObj instance for the unique AltIdx key.
	 *
	 *	@param	Name	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	ToolSetId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	ScopeDefId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	GenDefId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@return	GiKbPubGenItemObj refreshed instance for the unique AltIdx key, or
	 *		null if no such instance exists.
	 */
	IGiKbPubGenRuleObj readGenRuleByAltIdx( String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbPubGenItemObj instances sorted by their primary keys for the duplicate GelExecIdx key.
	 *
	 *	@param	GelExecutableTenantId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableGelCacheId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGenRuleObj cached instances sorted by their primary keys for the duplicate GelExecIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGenRuleObj> readGenRuleByGelExecIdx( Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId );

	/**
	 *	Get the map of GiKbPubGenRuleObj instances sorted by their primary keys for the duplicate GelExecIdx key.
	 *
	 *	@param	GelExecutableTenantId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableGelCacheId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGenRuleObj cached instances sorted by their primary keys for the duplicate GelExecIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGenRuleObj> readGenRuleByGelExecIdx( Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbPubGenItemObj instances sorted by their primary keys for the duplicate ProbeIdx key.
	 *
	 *	@param	ProbeTenantId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	ProbeCartridgeId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	ProbeGenItemId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGenRuleObj cached instances sorted by their primary keys for the duplicate ProbeIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGenRuleObj> readGenRuleByProbeIdx( Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId );

	/**
	 *	Get the map of GiKbPubGenRuleObj instances sorted by their primary keys for the duplicate ProbeIdx key.
	 *
	 *	@param	ProbeTenantId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	ProbeCartridgeId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	ProbeGenItemId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGenRuleObj cached instances sorted by their primary keys for the duplicate ProbeIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGenRuleObj> readGenRuleByProbeIdx( Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbPubGenRuleObj instances sorted by their primary keys for the duplicate BodyIdx key.
	 *
	 *	@param	BodyTenantId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	BodyGelCacheId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	BodyGelId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGenRuleObj cached instances sorted by their primary keys for the duplicate BodyIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGenRuleObj> readGenRuleByBodyIdx( Long BodyTenantId,
		Long BodyGelCacheId,
		Long BodyGelId );

	/**
	 *	Get the map of GiKbPubGenRuleObj instances sorted by their primary keys for the duplicate BodyIdx key.
	 *
	 *	@param	BodyTenantId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	BodyGelCacheId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	BodyGelId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGenRuleObj cached instances sorted by their primary keys for the duplicate BodyIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGenRuleObj> readGenRuleByBodyIdx( Long BodyTenantId,
		Long BodyGelCacheId,
		Long BodyGelId,
		boolean forceRead );

	IGiKbPubGenRuleObj readCachedGenRuleByItemIdIdx( long TenantId,
		long CartridgeId,
		long ItemId );

	List<IGiKbPubGenRuleObj> readCachedGenRuleByTenantIdx( long TenantId );

	List<IGiKbPubGenRuleObj> readCachedGenRuleByCartIdx( long TenantId,
		long CartridgeId );

	List<IGiKbPubGenRuleObj> readCachedGenRuleByRuleTypeIdx( short RuleTypeId );

	List<IGiKbPubGenRuleObj> readCachedGenRuleByToolSetIdx( short ToolSetId );

	List<IGiKbPubGenRuleObj> readCachedGenRuleByScopeIdx( Short ScopeDefId );

	List<IGiKbPubGenRuleObj> readCachedGenRuleByGenDefIdx( short GenDefId );

	IGiKbPubGenRuleObj readCachedGenRuleByAltIdx( String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId );

	List<IGiKbPubGenRuleObj> readCachedGenRuleByGelExecIdx( Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId );

	List<IGiKbPubGenRuleObj> readCachedGenRuleByProbeIdx( Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId );

	List<IGiKbPubGenRuleObj> readCachedGenRuleByBodyIdx( Long BodyTenantId,
		Long BodyGelCacheId,
		Long BodyGelId );

	void deepDisposeGenRuleByItemIdIdx( long TenantId,
		long CartridgeId,
		long ItemId );

	void deepDisposeGenRuleByTenantIdx( long TenantId );

	void deepDisposeGenRuleByCartIdx( long TenantId,
		long CartridgeId );

	void deepDisposeGenRuleByRuleTypeIdx( short RuleTypeId );

	void deepDisposeGenRuleByToolSetIdx( short ToolSetId );

	void deepDisposeGenRuleByScopeIdx( Short ScopeDefId );

	void deepDisposeGenRuleByGenDefIdx( short GenDefId );

	void deepDisposeGenRuleByAltIdx( String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId );

	void deepDisposeGenRuleByGelExecIdx( Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId );

	void deepDisposeGenRuleByProbeIdx( Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId );

	void deepDisposeGenRuleByBodyIdx( Long BodyTenantId,
		Long BodyGelCacheId,
		Long BodyGelId );

	/**
	 *	Internal use only.
	 */
	IGiKbPubGenRuleObj updateGenRule( IGiKbPubGenRuleObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteGenRule( IGiKbPubGenRuleObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	ItemId	The GenRule key attribute of the instance generating the id.
	 */
	void deleteGenRuleByItemIdIdx( long TenantId,
		long CartridgeId,
		long ItemId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GenRule key attribute of the instance generating the id.
	 */
	void deleteGenRuleByTenantIdx( long TenantId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenRule key attribute of the instance generating the id.
	 */
	void deleteGenRuleByCartIdx( long TenantId,
		long CartridgeId );

	/**
	 *	Internal use only.
	 *
	 *	@param	RuleTypeId	The GenRule key attribute of the instance generating the id.
	 */
	void deleteGenRuleByRuleTypeIdx( short RuleTypeId );

	/**
	 *	Internal use only.
	 *
	 *	@param	ToolSetId	The GenRule key attribute of the instance generating the id.
	 */
	void deleteGenRuleByToolSetIdx( short ToolSetId );

	/**
	 *	Internal use only.
	 *
	 *	@param	ScopeDefId	The GenRule key attribute of the instance generating the id.
	 */
	void deleteGenRuleByScopeIdx( Short ScopeDefId );

	/**
	 *	Internal use only.
	 *
	 *	@param	GenDefId	The GenRule key attribute of the instance generating the id.
	 */
	void deleteGenRuleByGenDefIdx( short GenDefId );

	/**
	 *	Internal use only.
	 *
	 *	@param	Name	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	ToolSetId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	ScopeDefId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	GenDefId	The GenRule key attribute of the instance generating the id.
	 */
	void deleteGenRuleByAltIdx( String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId );

	/**
	 *	Internal use only.
	 *
	 *	@param	GelExecutableTenantId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableGelCacheId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableId	The GenRule key attribute of the instance generating the id.
	 */
	void deleteGenRuleByGelExecIdx( Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId );

	/**
	 *	Internal use only.
	 *
	 *	@param	ProbeTenantId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	ProbeCartridgeId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	ProbeGenItemId	The GenRule key attribute of the instance generating the id.
	 */
	void deleteGenRuleByProbeIdx( Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId );

	/**
	 *	Internal use only.
	 *
	 *	@param	BodyTenantId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	BodyGelCacheId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	BodyGelId	The GenRule key attribute of the instance generating the id.
	 */
	void deleteGenRuleByBodyIdx( Long BodyTenantId,
		Long BodyGelCacheId,
		Long BodyGelId );
}
