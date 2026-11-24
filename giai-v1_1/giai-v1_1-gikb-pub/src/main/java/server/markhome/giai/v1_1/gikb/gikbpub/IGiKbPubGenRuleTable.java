
// Description: Java 25 public DbIO interface for GenRule.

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

package server.markhome.giai.v1_1.gikb.gikbpub;

import java.lang.reflect.*;
import java.net.*;
import java.rmi.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;

/*
 *	GiKbPubGenRuleTable public database interface for GenRule has CodeVis Public, meaning that any user interface or referencing schema can access it.
 */
public interface IGiKbPubGenRuleTable
{
	public static final String TABLE_NAME = "GenRule";

	/**
	 *	Create the instance in the database, and update the specified record
	 *	with the assigned primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be created.
	 */
	public IGiKbPubGenRule pubcreateGenRule( IGiKbPubAuthorization Authorization,
		IGiKbPubGenRule rec );


	/**
	 *	Update the instance in the database, and update the specified record
	 *	with any calculated changes imposed by the associated stored procedure.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be updated
	 */
	public IGiKbPubGenRule pubupdateGenRule( IGiKbPubAuthorization Authorization,
		IGiKbPubGenRule rec );


	/**
	 *	Delete the instance from the database.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be deleted.
	 */
	public void pubdeleteGenRule( IGiKbPubAuthorization Authorization,
		IGiKbPubGenRule rec );
	/**
	 *	Delete the GenRule instances identified by the key BodyIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	BodyTenantId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	BodyGelCacheId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	BodyGelId	The GenRule key attribute of the instance generating the id.
	 */
	public void pubdeleteGenRuleByBodyIdx( IGiKbPubAuthorization Authorization,
		Long argBodyTenantId,
		Long argBodyGelCacheId,
		Long argBodyGelId );

	/**
	 *	Delete the GenRule instances identified by the key BodyIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void pubdeleteGenRuleByBodyIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGenRuleByBodyIdxKey argKey );
	/**
	 *	Delete the GenRule instance identified by the primary key attributes.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	ItemId	The GenRule key attribute of the instance generating the id.
	 */
	public void pubdeleteGenRuleByItemIdIdx( IGiKbPubAuthorization Authorization,
		long argTenantId,
		long argCartridgeId,
		long argItemId );
	/**
	 *	Delete the GenRule instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The primary key identifying the instance to be deleted.
	 */
	public void pubdeleteGenRuleByItemIdIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGenItemPKey argKey );
	/**
	 *	Delete the GenRule instances identified by the key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GenRule key attribute of the instance generating the id.
	 */
	public void pubdeleteGenRuleByTenantIdx( IGiKbPubAuthorization Authorization,
		long argTenantId );

	/**
	 *	Delete the GenRule instances identified by the key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void pubdeleteGenRuleByTenantIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGenItemByTenantIdxKey argKey );
	/**
	 *	Delete the GenRule instances identified by the key CartIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenRule key attribute of the instance generating the id.
	 */
	public void pubdeleteGenRuleByCartIdx( IGiKbPubAuthorization Authorization,
		long argTenantId,
		long argCartridgeId );

	/**
	 *	Delete the GenRule instances identified by the key CartIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void pubdeleteGenRuleByCartIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGenItemByCartIdxKey argKey );
	/**
	 *	Delete the GenRule instances identified by the key RuleTypeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	RuleTypeId	The GenRule key attribute of the instance generating the id.
	 */
	public void pubdeleteGenRuleByRuleTypeIdx( IGiKbPubAuthorization Authorization,
		short argRuleTypeId );

	/**
	 *	Delete the GenRule instances identified by the key RuleTypeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void pubdeleteGenRuleByRuleTypeIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGenItemByRuleTypeIdxKey argKey );
	/**
	 *	Delete the GenRule instances identified by the key ToolSetIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ToolSetId	The GenRule key attribute of the instance generating the id.
	 */
	public void pubdeleteGenRuleByToolSetIdx( IGiKbPubAuthorization Authorization,
		short argToolSetId );

	/**
	 *	Delete the GenRule instances identified by the key ToolSetIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void pubdeleteGenRuleByToolSetIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGenItemByToolSetIdxKey argKey );
	/**
	 *	Delete the GenRule instances identified by the key ScopeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ScopeDefId	The GenRule key attribute of the instance generating the id.
	 */
	public void pubdeleteGenRuleByScopeIdx( IGiKbPubAuthorization Authorization,
		Short argScopeDefId );

	/**
	 *	Delete the GenRule instances identified by the key ScopeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void pubdeleteGenRuleByScopeIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGenItemByScopeIdxKey argKey );
	/**
	 *	Delete the GenRule instances identified by the key GenDefIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	GenDefId	The GenRule key attribute of the instance generating the id.
	 */
	public void pubdeleteGenRuleByGenDefIdx( IGiKbPubAuthorization Authorization,
		short argGenDefId );

	/**
	 *	Delete the GenRule instances identified by the key GenDefIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void pubdeleteGenRuleByGenDefIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGenItemByGenDefIdxKey argKey );
	/**
	 *	Delete the GenRule instances identified by the key AltIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	Name	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	ToolSetId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	ScopeDefId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	GenDefId	The GenRule key attribute of the instance generating the id.
	 */
	public void pubdeleteGenRuleByAltIdx( IGiKbPubAuthorization Authorization,
		String argName,
		short argToolSetId,
		Short argScopeDefId,
		short argGenDefId );

	/**
	 *	Delete the GenRule instances identified by the key AltIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void pubdeleteGenRuleByAltIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGenItemByAltIdxKey argKey );
	/**
	 *	Delete the GenRule instances identified by the key GelExecIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	GelExecutableTenantId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableGelCacheId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableId	The GenRule key attribute of the instance generating the id.
	 */
	public void pubdeleteGenRuleByGelExecIdx( IGiKbPubAuthorization Authorization,
		Long argGelExecutableTenantId,
		Long argGelExecutableGelCacheId,
		Long argGelExecutableId );

	/**
	 *	Delete the GenRule instances identified by the key GelExecIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void pubdeleteGenRuleByGelExecIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGenItemByGelExecIdxKey argKey );
	/**
	 *	Delete the GenRule instances identified by the key ProbeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ProbeTenantId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	ProbeCartridgeId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	ProbeGenItemId	The GenRule key attribute of the instance generating the id.
	 */
	public void pubdeleteGenRuleByProbeIdx( IGiKbPubAuthorization Authorization,
		Long argProbeTenantId,
		Long argProbeCartridgeId,
		Long argProbeGenItemId );

	/**
	 *	Delete the GenRule instances identified by the key ProbeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void pubdeleteGenRuleByProbeIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGenItemByProbeIdxKey argKey );


	/**
	 *	Read the derived GenRule record instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GenRule instance to be read.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbPubGenRule pubreadDerived( IGiKbPubAuthorization Authorization,
		IGiKbPubGenRulePKey PKey );

	/**
	 *	Read the derived GenRule record instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbPubGenRule pubreadDerived( IGiKbPubAuthorization Authorization,
		long TenantId,
		long CartridgeId,
		long ItemId );

	/**
	 *	Lock the derived GenRule record instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GenRule instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbPubGenRule publockDerived( IGiKbPubAuthorization Authorization,
		IGiKbPubGenRulePKey PKey );

	/**
	 *	Read all GenRule instances.
	 *
	 *	@param	Authorization	The session authorization information.	
	 *
	 *	@return An array of derived record instances, potentially with 0 elements in the set.
	 */
	public IGiKbPubGenRule[] pubreadPubAllDerived( IGiKbPubAuthorization Authorization );

	/**
	 *	Read the derived GenRule record instance identified by the unique key ItemIdIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	ItemId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbPubGenRule pubreadDerivedByItemIdIdx( IGiKbPubAuthorization Authorization,
		long TenantId,
		long CartridgeId,
		long ItemId );

	/**
	 *	Read an array of the derived GenRule record instances identified by the duplicate key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbPubGenRule[] pubreadDerivedByTenantIdx( IGiKbPubAuthorization Authorization,
		long TenantId );

	/**
	 *	Read an array of the derived GenRule record instances identified by the duplicate key CartIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbPubGenRule[] pubreadDerivedByCartIdx( IGiKbPubAuthorization Authorization,
		long TenantId,
		long CartridgeId );

	/**
	 *	Read an array of the derived GenRule record instances identified by the duplicate key RuleTypeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	RuleTypeId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbPubGenRule[] pubreadDerivedByRuleTypeIdx( IGiKbPubAuthorization Authorization,
		short RuleTypeId );

	/**
	 *	Read an array of the derived GenRule record instances identified by the duplicate key ToolSetIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ToolSetId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbPubGenRule[] pubreadDerivedByToolSetIdx( IGiKbPubAuthorization Authorization,
		short ToolSetId );

	/**
	 *	Read an array of the derived GenRule record instances identified by the duplicate key ScopeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ScopeDefId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbPubGenRule[] pubreadDerivedByScopeIdx( IGiKbPubAuthorization Authorization,
		Short ScopeDefId );

	/**
	 *	Read an array of the derived GenRule record instances identified by the duplicate key GenDefIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	GenDefId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbPubGenRule[] pubreadDerivedByGenDefIdx( IGiKbPubAuthorization Authorization,
		short GenDefId );

	/**
	 *	Read the derived GenRule record instance identified by the unique key AltIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	Name	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	ToolSetId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	ScopeDefId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	GenDefId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbPubGenRule pubreadDerivedByAltIdx( IGiKbPubAuthorization Authorization,
		String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId );

	/**
	 *	Read an array of the derived GenRule record instances identified by the duplicate key GelExecIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	GelExecutableTenantId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableGelCacheId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbPubGenRule[] pubreadDerivedByGelExecIdx( IGiKbPubAuthorization Authorization,
		Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId );

	/**
	 *	Read an array of the derived GenRule record instances identified by the duplicate key ProbeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ProbeTenantId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	ProbeCartridgeId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	ProbeGenItemId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbPubGenRule[] pubreadDerivedByProbeIdx( IGiKbPubAuthorization Authorization,
		Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId );

	/**
	 *	Read an array of the derived GenRule record instances identified by the duplicate key BodyIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	BodyTenantId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	BodyGelCacheId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	BodyGelId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbPubGenRule[] pubreadDerivedByBodyIdx( IGiKbPubAuthorization Authorization,
		Long BodyTenantId,
		Long BodyGelCacheId,
		Long BodyGelId );

	/**
	 *	Read the specific GenRule record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GenRule instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubGenRule pubreadRec( IGiKbPubAuthorization Authorization,
		IGiKbPubGenRulePKey PKey );

	/**
	 *	Read the specific GenRule record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GenRule instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubGenRule pubreadRec( IGiKbPubAuthorization Authorization,
		long TenantId,
		long CartridgeId,
		long ItemId );

	/**
	 *	Lock the specific GenRule record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GenRule instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubGenRule publockRec( IGiKbPubAuthorization Authorization,
		IGiKbPubGenRulePKey PKey );

	/**
	 *	Read all the specific GenRule record instances.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@return All the specific GenRule instances in the database accessible for the Authorization.
	 */
	public IGiKbPubGenRule[] pubreadAllRec( IGiKbPubAuthorization Authorization );

	/**
	 *	Read the specific GenRule record instance identified by the unique key ItemIdIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	ItemId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubGenRule pubreadRecByItemIdIdx( IGiKbPubAuthorization Authorization,
		long TenantId,
		long CartridgeId,
		long ItemId );

	/**
	 *	Read an array of the specific GenRule record instances identified by the duplicate key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubGenRule[] pubreadRecByTenantIdx( IGiKbPubAuthorization Authorization,
		long TenantId );

	/**
	 *	Read an array of the specific GenRule record instances identified by the duplicate key CartIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubGenRule[] pubreadRecByCartIdx( IGiKbPubAuthorization Authorization,
		long TenantId,
		long CartridgeId );

	/**
	 *	Read an array of the specific GenRule record instances identified by the duplicate key RuleTypeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	RuleTypeId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubGenRule[] pubreadRecByRuleTypeIdx( IGiKbPubAuthorization Authorization,
		short RuleTypeId );

	/**
	 *	Read an array of the specific GenRule record instances identified by the duplicate key ToolSetIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ToolSetId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubGenRule[] pubreadRecByToolSetIdx( IGiKbPubAuthorization Authorization,
		short ToolSetId );

	/**
	 *	Read an array of the specific GenRule record instances identified by the duplicate key ScopeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ScopeDefId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubGenRule[] pubreadRecByScopeIdx( IGiKbPubAuthorization Authorization,
		Short ScopeDefId );

	/**
	 *	Read an array of the specific GenRule record instances identified by the duplicate key GenDefIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	GenDefId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubGenRule[] pubreadRecByGenDefIdx( IGiKbPubAuthorization Authorization,
		short GenDefId );

	/**
	 *	Read the specific GenRule record instance identified by the unique key AltIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	Name	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	ToolSetId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	ScopeDefId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	GenDefId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubGenRule pubreadRecByAltIdx( IGiKbPubAuthorization Authorization,
		String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId );

	/**
	 *	Read an array of the specific GenRule record instances identified by the duplicate key GelExecIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	GelExecutableTenantId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableGelCacheId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubGenRule[] pubreadRecByGelExecIdx( IGiKbPubAuthorization Authorization,
		Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId );

	/**
	 *	Read an array of the specific GenRule record instances identified by the duplicate key ProbeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ProbeTenantId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	ProbeCartridgeId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	ProbeGenItemId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubGenRule[] pubreadRecByProbeIdx( IGiKbPubAuthorization Authorization,
		Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId );

	/**
	 *	Read an array of the specific GenRule record instances identified by the duplicate key BodyIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	BodyTenantId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	BodyGelCacheId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	BodyGelId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubGenRule[] pubreadRecByBodyIdx( IGiKbPubAuthorization Authorization,
		Long BodyTenantId,
		Long BodyGelCacheId,
		Long BodyGelId );
}
