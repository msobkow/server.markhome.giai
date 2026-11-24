
// Description: Java 25 protlic DbIO interface for GenItem.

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

package server.markhome.giai.v1_1.gikb.gikbprot;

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
import server.markhome.cf.dbutil.*;
import server.markhome.giai.v1_1.gikb.gikbpub.*;
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;
import server.markhome.giai.v1_1.gikb.gikbprotobj.*;

/*
 *	GiKbProtGenItemTable protlic database interface for GenItem has CodeVis Public, meaning that any user interface or referencing schema can access it.
 */
public interface IGiKbProtGenItemTable
extends IGiKbPubGenItemTable
{
	public static final String TABLE_NAME = "GenItem";

	/**
	 *	Create the instance in the database, and update the specified record
	 *	with the assigned primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be created.
	 */
	public IGiKbProtGenItem protcreateGenItem( IGiKbPubAuthorization Authorization,
		IGiKbProtGenItem rec );

	/**
	 *	Create the instance in the database, and update the specified record
	 *	with the assigned primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be created.
	 */
	public IGiKbProtGenItem protcreateGenItem( IGiKbPubAuthorization Authorization,
		IGiKbPubGenItem rec );


	/**
	 *	Update the instance in the database, and update the specified record
	 *	with any calculated changes imposed by the associated stored procedure.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be updated
	 */
	public IGiKbProtGenItem protupdateGenItem( IGiKbPubAuthorization Authorization,
		IGiKbProtGenItem rec );

	/**
	 *	Update the instance in the database, and update the specified record
	 *	with any calculated changes imposed by the associated stored procedure.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be updated
	 */
	public IGiKbProtGenItem protupdateGenItem( IGiKbPubAuthorization Authorization,
		IGiKbPubGenItem rec );


	/**
	 *	Delete the instance from the database.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be deleted.
	 */
	public void protdeleteGenItem( IGiKbPubAuthorization Authorization,
		IGiKbProtGenItem rec );
	/**
	 *	Delete the GenItem instance identified by the primary key attributes.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	ItemId	The GenItem key attribute of the instance generating the id.
	 */
	public void protdeleteGenItemByItemIdIdx( IGiKbPubAuthorization Authorization,
		long argTenantId,
		long argCartridgeId,
		long argItemId );
	/**
	 *	Delete the GenItem instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The primary key identifying the instance to be deleted.
	 */
	public void protdeleteGenItemByItemIdIdx( IGiKbPubAuthorization Authorization,
		IGiKbProtGenItemPKey argKey );
	/**
	 *	Delete the GenItem instances identified by the key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GenItem key attribute of the instance generating the id.
	 */
	public void protdeleteGenItemByTenantIdx( IGiKbPubAuthorization Authorization,
		long argTenantId );

	/**
	 *	Delete the GenItem instances identified by the key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGenItemByTenantIdx( IGiKbPubAuthorization Authorization,
		IGiKbProtGenItemByTenantIdxKey argKey );
	/**
	 *	Delete the GenItem instances identified by the key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGenItemByTenantIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGenItemByTenantIdxKey argKey );
	/**
	 *	Delete the GenItem instances identified by the key CartIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenItem key attribute of the instance generating the id.
	 */
	public void protdeleteGenItemByCartIdx( IGiKbPubAuthorization Authorization,
		long argTenantId,
		long argCartridgeId );

	/**
	 *	Delete the GenItem instances identified by the key CartIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGenItemByCartIdx( IGiKbPubAuthorization Authorization,
		IGiKbProtGenItemByCartIdxKey argKey );
	/**
	 *	Delete the GenItem instances identified by the key CartIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGenItemByCartIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGenItemByCartIdxKey argKey );
	/**
	 *	Delete the GenItem instances identified by the key RuleTypeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	RuleTypeId	The GenItem key attribute of the instance generating the id.
	 */
	public void protdeleteGenItemByRuleTypeIdx( IGiKbPubAuthorization Authorization,
		short argRuleTypeId );

	/**
	 *	Delete the GenItem instances identified by the key RuleTypeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGenItemByRuleTypeIdx( IGiKbPubAuthorization Authorization,
		IGiKbProtGenItemByRuleTypeIdxKey argKey );
	/**
	 *	Delete the GenItem instances identified by the key RuleTypeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGenItemByRuleTypeIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGenItemByRuleTypeIdxKey argKey );
	/**
	 *	Delete the GenItem instances identified by the key ToolSetIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ToolSetId	The GenItem key attribute of the instance generating the id.
	 */
	public void protdeleteGenItemByToolSetIdx( IGiKbPubAuthorization Authorization,
		short argToolSetId );

	/**
	 *	Delete the GenItem instances identified by the key ToolSetIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGenItemByToolSetIdx( IGiKbPubAuthorization Authorization,
		IGiKbProtGenItemByToolSetIdxKey argKey );
	/**
	 *	Delete the GenItem instances identified by the key ToolSetIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGenItemByToolSetIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGenItemByToolSetIdxKey argKey );
	/**
	 *	Delete the GenItem instances identified by the key ScopeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ScopeDefId	The GenItem key attribute of the instance generating the id.
	 */
	public void protdeleteGenItemByScopeIdx( IGiKbPubAuthorization Authorization,
		Short argScopeDefId );

	/**
	 *	Delete the GenItem instances identified by the key ScopeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGenItemByScopeIdx( IGiKbPubAuthorization Authorization,
		IGiKbProtGenItemByScopeIdxKey argKey );
	/**
	 *	Delete the GenItem instances identified by the key ScopeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGenItemByScopeIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGenItemByScopeIdxKey argKey );
	/**
	 *	Delete the GenItem instances identified by the key GenDefIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	GenDefId	The GenItem key attribute of the instance generating the id.
	 */
	public void protdeleteGenItemByGenDefIdx( IGiKbPubAuthorization Authorization,
		short argGenDefId );

	/**
	 *	Delete the GenItem instances identified by the key GenDefIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGenItemByGenDefIdx( IGiKbPubAuthorization Authorization,
		IGiKbProtGenItemByGenDefIdxKey argKey );
	/**
	 *	Delete the GenItem instances identified by the key GenDefIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGenItemByGenDefIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGenItemByGenDefIdxKey argKey );
	/**
	 *	Delete the GenItem instances identified by the key AltIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	Name	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	ToolSetId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	ScopeDefId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	GenDefId	The GenItem key attribute of the instance generating the id.
	 */
	public void protdeleteGenItemByAltIdx( IGiKbPubAuthorization Authorization,
		String argName,
		short argToolSetId,
		Short argScopeDefId,
		short argGenDefId );

	/**
	 *	Delete the GenItem instances identified by the key AltIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGenItemByAltIdx( IGiKbPubAuthorization Authorization,
		IGiKbProtGenItemByAltIdxKey argKey );
	/**
	 *	Delete the GenItem instances identified by the key AltIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGenItemByAltIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGenItemByAltIdxKey argKey );
	/**
	 *	Delete the GenItem instances identified by the key GelExecIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	GelExecutableTenantId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableGelCacheId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableId	The GenItem key attribute of the instance generating the id.
	 */
	public void protdeleteGenItemByGelExecIdx( IGiKbPubAuthorization Authorization,
		Long argGelExecutableTenantId,
		Long argGelExecutableGelCacheId,
		Long argGelExecutableId );

	/**
	 *	Delete the GenItem instances identified by the key GelExecIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGenItemByGelExecIdx( IGiKbPubAuthorization Authorization,
		IGiKbProtGenItemByGelExecIdxKey argKey );
	/**
	 *	Delete the GenItem instances identified by the key GelExecIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGenItemByGelExecIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGenItemByGelExecIdxKey argKey );
	/**
	 *	Delete the GenItem instances identified by the key ProbeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ProbeTenantId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	ProbeCartridgeId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	ProbeGenItemId	The GenItem key attribute of the instance generating the id.
	 */
	public void protdeleteGenItemByProbeIdx( IGiKbPubAuthorization Authorization,
		Long argProbeTenantId,
		Long argProbeCartridgeId,
		Long argProbeGenItemId );

	/**
	 *	Delete the GenItem instances identified by the key ProbeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGenItemByProbeIdx( IGiKbPubAuthorization Authorization,
		IGiKbProtGenItemByProbeIdxKey argKey );
	/**
	 *	Delete the GenItem instances identified by the key ProbeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGenItemByProbeIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGenItemByProbeIdxKey argKey );

	/**
	 *	Delete the instance from the database.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be deleted.
	 */
	public void protdeleteGenItem( IGiKbPubAuthorization Authorization,
		IGiKbPubGenItem rec );


	/**
	 *	Read the derived GenItem record instance by protected primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GenItem instance to be read.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbProtGenItem protreadDerived( IGiKbPubAuthorization Authorization,
		IGiKbProtGenItemPKey PKey );
	/**
	 *	Read the derived GenItem record instance by protected primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GenItem instance to be read.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbPubGenItem pubreadDerived( IGiKbPubAuthorization Authorization,
		IGiKbProtGenItemPKey PKey );

	/**
	 *	Read the derived GenItem record instance by public primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GenItem instance to be read.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbProtGenItem protreadDerived( IGiKbPubAuthorization Authorization,
		IGiKbPubGenItemPKey PKey );


	/**
	 *	Read the derived GenItem record instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbProtGenItem protreadDerived( IGiKbPubAuthorization Authorization,
		long TenantId,
		long CartridgeId,
		long ItemId );

	/**
	 *	Lock the derived GenItem record instance by protected primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GenItem instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbProtGenItem protlockDerived( IGiKbPubAuthorization Authorization,
		IGiKbProtGenItemPKey PKey );
	/**
	 *	Lock the derived GenItem record instance by protected primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GenItem instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbPubGenItem publockDerived( IGiKbPubAuthorization Authorization,
		IGiKbProtGenItemPKey PKey );

	/**
	 *	Lock the derived GenItem record instance by public primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GenItem instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbProtGenItem protlockDerived( IGiKbPubAuthorization Authorization,
		IGiKbPubGenItemPKey PKey );


	/**
	 *	Read all GenItem instances.
	 *
	 *	@param	Authorization	The session authorization information.	
	 *
	 *	@return An array of derived record instances, potentially with 0 elements in the set.
	 */
	public IGiKbProtGenItem[] protreadProtAllDerived( IGiKbPubAuthorization Authorization );

	/**
	 *	Read the derived GenItem record instance identified by the unique key ItemIdIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	ItemId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbProtGenItem protreadDerivedByItemIdIdx( IGiKbPubAuthorization Authorization,
		long TenantId,
		long CartridgeId,
		long ItemId );

	/**
	 *	Read an array of the derived GenItem record instances identified by the duplicate key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbProtGenItem[] protreadDerivedByTenantIdx( IGiKbPubAuthorization Authorization,
		long TenantId );

	/**
	 *	Read an array of the derived GenItem record instances identified by the duplicate key CartIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbProtGenItem[] protreadDerivedByCartIdx( IGiKbPubAuthorization Authorization,
		long TenantId,
		long CartridgeId );

	/**
	 *	Read an array of the derived GenItem record instances identified by the duplicate key RuleTypeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	RuleTypeId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbProtGenItem[] protreadDerivedByRuleTypeIdx( IGiKbPubAuthorization Authorization,
		short RuleTypeId );

	/**
	 *	Read an array of the derived GenItem record instances identified by the duplicate key ToolSetIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ToolSetId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbProtGenItem[] protreadDerivedByToolSetIdx( IGiKbPubAuthorization Authorization,
		short ToolSetId );

	/**
	 *	Read an array of the derived GenItem record instances identified by the duplicate key ScopeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ScopeDefId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbProtGenItem[] protreadDerivedByScopeIdx( IGiKbPubAuthorization Authorization,
		Short ScopeDefId );

	/**
	 *	Read an array of the derived GenItem record instances identified by the duplicate key GenDefIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	GenDefId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbProtGenItem[] protreadDerivedByGenDefIdx( IGiKbPubAuthorization Authorization,
		short GenDefId );

	/**
	 *	Read the derived GenItem record instance identified by the unique key AltIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	Name	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	ToolSetId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	ScopeDefId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	GenDefId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbProtGenItem protreadDerivedByAltIdx( IGiKbPubAuthorization Authorization,
		String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId );

	/**
	 *	Read an array of the derived GenItem record instances identified by the duplicate key GelExecIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	GelExecutableTenantId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableGelCacheId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbProtGenItem[] protreadDerivedByGelExecIdx( IGiKbPubAuthorization Authorization,
		Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId );

	/**
	 *	Read an array of the derived GenItem record instances identified by the duplicate key ProbeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ProbeTenantId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	ProbeCartridgeId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	ProbeGenItemId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbProtGenItem[] protreadDerivedByProbeIdx( IGiKbPubAuthorization Authorization,
		Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId );

	/**
	 *	Read the specific GenItem record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GenItem instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGenItem protreadRec( IGiKbPubAuthorization Authorization,
		IGiKbProtGenItemPKey PKey );

	/**
	 *	Read the specific GenItem record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GenItem instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGenItem protreadRec( IGiKbPubAuthorization Authorization,
		IGiKbPubGenItemPKey PKey );

	/**
	 *	Read the specific GenItem record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GenItem instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubGenItem pubreadRec( IGiKbPubAuthorization Authorization,
		IGiKbProtGenItemPKey PKey );

	/**
	 *	Read the specific GenItem record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GenItem instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGenItem protreadRec( IGiKbPubAuthorization Authorization,
		long TenantId,
		long CartridgeId,
		long ItemId );

	/**
	 *	Lock the specific GenItem record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GenItem instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGenItem protlockRec( IGiKbPubAuthorization Authorization,
		IGiKbProtGenItemPKey PKey );

	/**
	 *	Lock the specific GenItem record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GenItem instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubGenItem publockRec( IGiKbPubAuthorization Authorization,
		IGiKbProtGenItemPKey PKey );

	/**
	 *	Lock the specific GenItem record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GenItem instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGenItem protlockRec( IGiKbPubAuthorization Authorization,
		IGiKbPubGenItemPKey PKey );

	/**
	 *	Read all the specific GenItem record instances.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@return All the specific GenItem instances in the database accessible for the Authorization.
	 */
	public IGiKbProtGenItem[] protreadAllRec( IGiKbPubAuthorization Authorization );

	/**
	 *	Read the specific GenItem record instance identified by the unique key ItemIdIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	ItemId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGenItem protreadRecByItemIdIdx( IGiKbPubAuthorization Authorization,
		long TenantId,
		long CartridgeId,
		long ItemId );

	/**
	 *	Read an array of the specific GenItem record instances identified by the duplicate key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGenItem[] protreadRecByTenantIdx( IGiKbPubAuthorization Authorization,
		long TenantId );

	/**
	 *	Read an array of the specific GenItem record instances identified by the duplicate key CartIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGenItem[] protreadRecByCartIdx( IGiKbPubAuthorization Authorization,
		long TenantId,
		long CartridgeId );

	/**
	 *	Read an array of the specific GenItem record instances identified by the duplicate key RuleTypeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	RuleTypeId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGenItem[] protreadRecByRuleTypeIdx( IGiKbPubAuthorization Authorization,
		short RuleTypeId );

	/**
	 *	Read an array of the specific GenItem record instances identified by the duplicate key ToolSetIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ToolSetId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGenItem[] protreadRecByToolSetIdx( IGiKbPubAuthorization Authorization,
		short ToolSetId );

	/**
	 *	Read an array of the specific GenItem record instances identified by the duplicate key ScopeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ScopeDefId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGenItem[] protreadRecByScopeIdx( IGiKbPubAuthorization Authorization,
		Short ScopeDefId );

	/**
	 *	Read an array of the specific GenItem record instances identified by the duplicate key GenDefIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	GenDefId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGenItem[] protreadRecByGenDefIdx( IGiKbPubAuthorization Authorization,
		short GenDefId );

	/**
	 *	Read the specific GenItem record instance identified by the unique key AltIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	Name	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	ToolSetId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	ScopeDefId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	GenDefId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGenItem protreadRecByAltIdx( IGiKbPubAuthorization Authorization,
		String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId );

	/**
	 *	Read an array of the specific GenItem record instances identified by the duplicate key GelExecIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	GelExecutableTenantId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableGelCacheId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGenItem[] protreadRecByGelExecIdx( IGiKbPubAuthorization Authorization,
		Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId );

	/**
	 *	Read an array of the specific GenItem record instances identified by the duplicate key ProbeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ProbeTenantId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	ProbeCartridgeId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	ProbeGenItemId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGenItem[] protreadRecByProbeIdx( IGiKbPubAuthorization Authorization,
		Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId );
}
