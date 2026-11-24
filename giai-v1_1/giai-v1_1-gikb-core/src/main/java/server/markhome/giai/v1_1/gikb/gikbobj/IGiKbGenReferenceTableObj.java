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

public interface IGiKbGenReferenceTableObj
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
	 *	Instantiate a new GenReference instance.
	 *
	 *	@return	A new instance.
	 */
	IGiKbGenReferenceObj newInstance();

	/**
	 *	Instantiate a new GenReference edition of the specified GenReference instance.
	 *
	 *	@return	A new edition.
	 */
	IGiKbGenReferenceEditObj newEditInstance( IGiKbGenReferenceObj orig );

	/**
	 *	Internal use only.
	 */
	IGiKbGenReferenceObj realiseGenReference( IGiKbGenReferenceObj Obj );

	/**
	 *	Internal use only.
	 */
	IGiKbGenReferenceObj createGenReference( IGiKbGenReferenceObj Obj );

	/**
	 *	Read a GenReference-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The GenReference-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbGenReferenceObj readGenReference( IGiKbGenItemPKey pkey );

	/**
	 *	Read a GenReference-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The GenReference-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbGenReferenceObj readGenReference( IGiKbGenItemPKey pkey,
		boolean forceRead );

	/**
	 *	Read a GenReference-derived instance by it's primary key.
	 *
	 *	@return	The GenReference-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbGenReferenceObj readGenReference( long TenantId,
		long CartridgeId,
		long ItemId );

	/**
	 *	Read a GenReference-derived instance by it's primary key.
	 *
	 *	@return	The GenReference-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbGenReferenceObj readGenReference( long TenantId,
		long CartridgeId,
		long ItemId,
		boolean forceRead );

	IGiKbGenReferenceObj readCachedGenReference( IGiKbGenItemPKey pkey );

	public void reallyDeepDisposeGenReference( IGiKbGenReferenceObj obj );

	void deepDisposeGenReference( IGiKbGenItemPKey pkey );

	/**
	 *	Internal use only.
	 */
	IGiKbGenReferenceObj lockGenReference( IGiKbGenItemPKey pkey );

	/**
	 *	Return a sorted list of all the GenReference-derived instances in the database.
	 *
	 *	@return	List of IGiKbGenReferenceObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbGenReferenceObj> readAllGenReference();

	/**
	 *	Return a sorted map of all the GenReference-derived instances in the database.
	 *
	 *	@return	List of IGiKbGenReferenceObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbGenReferenceObj> readAllGenReference( boolean forceRead );

	List<IGiKbGenReferenceObj> readCachedAllGenReference();

	/**
	 *	Get the GiKbGenItemObj instance for the primary key attributes.
	 *
	 *	@param	TenantId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@param	ItemId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@return	GiKbGenItemObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbGenReferenceObj readGenReferenceByItemIdIdx( long TenantId,
		long CartridgeId,
		long ItemId );

	/**
	 *	Get the GiKbGenItemObj instance for the primary key attributes.
	 *
	 *	@param	TenantId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@param	ItemId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@return	GiKbGenItemObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbGenReferenceObj readGenReferenceByItemIdIdx( long TenantId,
		long CartridgeId,
		long ItemId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbGenItemObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGenReferenceObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGenReferenceObj> readGenReferenceByTenantIdx( long TenantId );

	/**
	 *	Get the map of GiKbGenReferenceObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGenReferenceObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGenReferenceObj> readGenReferenceByTenantIdx( long TenantId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbGenItemObj instances sorted by their primary keys for the duplicate CartIdx key.
	 *
	 *	@param	TenantId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGenReferenceObj cached instances sorted by their primary keys for the duplicate CartIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGenReferenceObj> readGenReferenceByCartIdx( long TenantId,
		long CartridgeId );

	/**
	 *	Get the map of GiKbGenReferenceObj instances sorted by their primary keys for the duplicate CartIdx key.
	 *
	 *	@param	TenantId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGenReferenceObj cached instances sorted by their primary keys for the duplicate CartIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGenReferenceObj> readGenReferenceByCartIdx( long TenantId,
		long CartridgeId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbGenItemObj instances sorted by their primary keys for the duplicate RuleTypeIdx key.
	 *
	 *	@param	RuleTypeId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGenReferenceObj cached instances sorted by their primary keys for the duplicate RuleTypeIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGenReferenceObj> readGenReferenceByRuleTypeIdx( short RuleTypeId );

	/**
	 *	Get the map of GiKbGenReferenceObj instances sorted by their primary keys for the duplicate RuleTypeIdx key.
	 *
	 *	@param	RuleTypeId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGenReferenceObj cached instances sorted by their primary keys for the duplicate RuleTypeIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGenReferenceObj> readGenReferenceByRuleTypeIdx( short RuleTypeId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbGenItemObj instances sorted by their primary keys for the duplicate ToolSetIdx key.
	 *
	 *	@param	ToolSetId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGenReferenceObj cached instances sorted by their primary keys for the duplicate ToolSetIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGenReferenceObj> readGenReferenceByToolSetIdx( short ToolSetId );

	/**
	 *	Get the map of GiKbGenReferenceObj instances sorted by their primary keys for the duplicate ToolSetIdx key.
	 *
	 *	@param	ToolSetId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGenReferenceObj cached instances sorted by their primary keys for the duplicate ToolSetIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGenReferenceObj> readGenReferenceByToolSetIdx( short ToolSetId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbGenItemObj instances sorted by their primary keys for the duplicate ScopeIdx key.
	 *
	 *	@param	ScopeDefId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGenReferenceObj cached instances sorted by their primary keys for the duplicate ScopeIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGenReferenceObj> readGenReferenceByScopeIdx( Short ScopeDefId );

	/**
	 *	Get the map of GiKbGenReferenceObj instances sorted by their primary keys for the duplicate ScopeIdx key.
	 *
	 *	@param	ScopeDefId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGenReferenceObj cached instances sorted by their primary keys for the duplicate ScopeIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGenReferenceObj> readGenReferenceByScopeIdx( Short ScopeDefId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbGenItemObj instances sorted by their primary keys for the duplicate GenDefIdx key.
	 *
	 *	@param	GenDefId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGenReferenceObj cached instances sorted by their primary keys for the duplicate GenDefIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGenReferenceObj> readGenReferenceByGenDefIdx( short GenDefId );

	/**
	 *	Get the map of GiKbGenReferenceObj instances sorted by their primary keys for the duplicate GenDefIdx key.
	 *
	 *	@param	GenDefId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGenReferenceObj cached instances sorted by their primary keys for the duplicate GenDefIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGenReferenceObj> readGenReferenceByGenDefIdx( short GenDefId,
		boolean forceRead );

	/**
	 *	Get the GiKbGenItemObj instance for the unique AltIdx key.
	 *
	 *	@param	Name	The GenReference key attribute of the instance generating the id.
	 *
	 *	@param	ToolSetId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@param	ScopeDefId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@param	GenDefId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@return	GiKbGenItemObj cached instance for the unique AltIdx key, or
	 *		null if no such instance exists.
	 */
	IGiKbGenReferenceObj readGenReferenceByAltIdx( String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId );

	/**
	 *	Get the GiKbGenItemObj instance for the unique AltIdx key.
	 *
	 *	@param	Name	The GenReference key attribute of the instance generating the id.
	 *
	 *	@param	ToolSetId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@param	ScopeDefId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@param	GenDefId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@return	GiKbGenItemObj refreshed instance for the unique AltIdx key, or
	 *		null if no such instance exists.
	 */
	IGiKbGenReferenceObj readGenReferenceByAltIdx( String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbGenItemObj instances sorted by their primary keys for the duplicate GelExecIdx key.
	 *
	 *	@param	GelExecutableTenantId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableGelCacheId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGenReferenceObj cached instances sorted by their primary keys for the duplicate GelExecIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGenReferenceObj> readGenReferenceByGelExecIdx( Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId );

	/**
	 *	Get the map of GiKbGenReferenceObj instances sorted by their primary keys for the duplicate GelExecIdx key.
	 *
	 *	@param	GelExecutableTenantId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableGelCacheId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGenReferenceObj cached instances sorted by their primary keys for the duplicate GelExecIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGenReferenceObj> readGenReferenceByGelExecIdx( Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbGenItemObj instances sorted by their primary keys for the duplicate ProbeIdx key.
	 *
	 *	@param	ProbeTenantId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@param	ProbeCartridgeId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@param	ProbeGenItemId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGenReferenceObj cached instances sorted by their primary keys for the duplicate ProbeIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGenReferenceObj> readGenReferenceByProbeIdx( Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId );

	/**
	 *	Get the map of GiKbGenReferenceObj instances sorted by their primary keys for the duplicate ProbeIdx key.
	 *
	 *	@param	ProbeTenantId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@param	ProbeCartridgeId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@param	ProbeGenItemId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGenReferenceObj cached instances sorted by their primary keys for the duplicate ProbeIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGenReferenceObj> readGenReferenceByProbeIdx( Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId,
		boolean forceRead );

	IGiKbGenReferenceObj readCachedGenReferenceByItemIdIdx( long TenantId,
		long CartridgeId,
		long ItemId );

	List<IGiKbGenReferenceObj> readCachedGenReferenceByTenantIdx( long TenantId );

	List<IGiKbGenReferenceObj> readCachedGenReferenceByCartIdx( long TenantId,
		long CartridgeId );

	List<IGiKbGenReferenceObj> readCachedGenReferenceByRuleTypeIdx( short RuleTypeId );

	List<IGiKbGenReferenceObj> readCachedGenReferenceByToolSetIdx( short ToolSetId );

	List<IGiKbGenReferenceObj> readCachedGenReferenceByScopeIdx( Short ScopeDefId );

	List<IGiKbGenReferenceObj> readCachedGenReferenceByGenDefIdx( short GenDefId );

	IGiKbGenReferenceObj readCachedGenReferenceByAltIdx( String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId );

	List<IGiKbGenReferenceObj> readCachedGenReferenceByGelExecIdx( Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId );

	List<IGiKbGenReferenceObj> readCachedGenReferenceByProbeIdx( Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId );

	void deepDisposeGenReferenceByItemIdIdx( long TenantId,
		long CartridgeId,
		long ItemId );

	void deepDisposeGenReferenceByTenantIdx( long TenantId );

	void deepDisposeGenReferenceByCartIdx( long TenantId,
		long CartridgeId );

	void deepDisposeGenReferenceByRuleTypeIdx( short RuleTypeId );

	void deepDisposeGenReferenceByToolSetIdx( short ToolSetId );

	void deepDisposeGenReferenceByScopeIdx( Short ScopeDefId );

	void deepDisposeGenReferenceByGenDefIdx( short GenDefId );

	void deepDisposeGenReferenceByAltIdx( String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId );

	void deepDisposeGenReferenceByGelExecIdx( Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId );

	void deepDisposeGenReferenceByProbeIdx( Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId );

	/**
	 *	Internal use only.
	 */
	IGiKbGenReferenceObj updateGenReference( IGiKbGenReferenceObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteGenReference( IGiKbGenReferenceObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@param	ItemId	The GenReference key attribute of the instance generating the id.
	 */
	void deleteGenReferenceByItemIdIdx( long TenantId,
		long CartridgeId,
		long ItemId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GenReference key attribute of the instance generating the id.
	 */
	void deleteGenReferenceByTenantIdx( long TenantId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenReference key attribute of the instance generating the id.
	 */
	void deleteGenReferenceByCartIdx( long TenantId,
		long CartridgeId );

	/**
	 *	Internal use only.
	 *
	 *	@param	RuleTypeId	The GenReference key attribute of the instance generating the id.
	 */
	void deleteGenReferenceByRuleTypeIdx( short RuleTypeId );

	/**
	 *	Internal use only.
	 *
	 *	@param	ToolSetId	The GenReference key attribute of the instance generating the id.
	 */
	void deleteGenReferenceByToolSetIdx( short ToolSetId );

	/**
	 *	Internal use only.
	 *
	 *	@param	ScopeDefId	The GenReference key attribute of the instance generating the id.
	 */
	void deleteGenReferenceByScopeIdx( Short ScopeDefId );

	/**
	 *	Internal use only.
	 *
	 *	@param	GenDefId	The GenReference key attribute of the instance generating the id.
	 */
	void deleteGenReferenceByGenDefIdx( short GenDefId );

	/**
	 *	Internal use only.
	 *
	 *	@param	Name	The GenReference key attribute of the instance generating the id.
	 *
	 *	@param	ToolSetId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@param	ScopeDefId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@param	GenDefId	The GenReference key attribute of the instance generating the id.
	 */
	void deleteGenReferenceByAltIdx( String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId );

	/**
	 *	Internal use only.
	 *
	 *	@param	GelExecutableTenantId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableGelCacheId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableId	The GenReference key attribute of the instance generating the id.
	 */
	void deleteGenReferenceByGelExecIdx( Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId );

	/**
	 *	Internal use only.
	 *
	 *	@param	ProbeTenantId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@param	ProbeCartridgeId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@param	ProbeGenItemId	The GenReference key attribute of the instance generating the id.
	 */
	void deleteGenReferenceByProbeIdx( Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId );
}
