
// Description: Java 25 DbIO interface for GenBind.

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

package server.markhome.giai.v1_1.gikb.gikb;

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

import server.markhome.giai.v1_1.gikb.gikbprotobj.*;

/*
 *	GiKbGenBindTable database interface for GenBind has CodeVis Public, meaning that any user interface or referencing schema can access it.
 */
public interface IGiKbGenBindTable
{
	public static final String TABLE_NAME = "GenBind";

	/**
	 *	Create the instance in the database, and update the specified record
	 *	with the assigned primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be created.
	 */
	IGiKbGenBind createGenBind( IGiKbAuthorization Authorization,
		IGiKbGenBind rec );


	/**
	 *	Update the instance in the database, and update the specified record
	 *	with any calculated changes imposed by the associated stored procedure.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be updated
	 */
	IGiKbGenBind updateGenBind( IGiKbAuthorization Authorization,
		IGiKbGenBind rec );


	/**
	 *	Delete the instance from the database.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be deleted.
	 */
	void deleteGenBind( IGiKbAuthorization Authorization,
		IGiKbGenBind rec );
	/**
	 *	Delete the GenBind instance identified by the primary key attributes.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@param	ItemId	The GenBind key attribute of the instance generating the id.
	 */
	void deleteGenBindByItemIdIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		long argCartridgeId,
		long argItemId );
	/**
	 *	Delete the GenBind instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The primary key identifying the instance to be deleted.
	 */
	void deleteGenBindByItemIdIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemPKey argKey );
	/**
	 *	Delete the GenBind instances identified by the key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GenBind key attribute of the instance generating the id.
	 */
	void deleteGenBindByTenantIdx( IGiKbAuthorization Authorization,
		long argTenantId );

	/**
	 *	Delete the GenBind instances identified by the key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	void deleteGenBindByTenantIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByTenantIdxKey argKey );
	/**
	 *	Delete the GenBind instances identified by the key CartIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenBind key attribute of the instance generating the id.
	 */
	void deleteGenBindByCartIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		long argCartridgeId );

	/**
	 *	Delete the GenBind instances identified by the key CartIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	void deleteGenBindByCartIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByCartIdxKey argKey );
	/**
	 *	Delete the GenBind instances identified by the key RuleTypeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	RuleTypeId	The GenBind key attribute of the instance generating the id.
	 */
	void deleteGenBindByRuleTypeIdx( IGiKbAuthorization Authorization,
		short argRuleTypeId );

	/**
	 *	Delete the GenBind instances identified by the key RuleTypeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	void deleteGenBindByRuleTypeIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByRuleTypeIdxKey argKey );
	/**
	 *	Delete the GenBind instances identified by the key ToolSetIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ToolSetId	The GenBind key attribute of the instance generating the id.
	 */
	void deleteGenBindByToolSetIdx( IGiKbAuthorization Authorization,
		short argToolSetId );

	/**
	 *	Delete the GenBind instances identified by the key ToolSetIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	void deleteGenBindByToolSetIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByToolSetIdxKey argKey );
	/**
	 *	Delete the GenBind instances identified by the key ScopeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ScopeDefId	The GenBind key attribute of the instance generating the id.
	 */
	void deleteGenBindByScopeIdx( IGiKbAuthorization Authorization,
		Short argScopeDefId );

	/**
	 *	Delete the GenBind instances identified by the key ScopeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	void deleteGenBindByScopeIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByScopeIdxKey argKey );
	/**
	 *	Delete the GenBind instances identified by the key GenDefIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	GenDefId	The GenBind key attribute of the instance generating the id.
	 */
	void deleteGenBindByGenDefIdx( IGiKbAuthorization Authorization,
		short argGenDefId );

	/**
	 *	Delete the GenBind instances identified by the key GenDefIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	void deleteGenBindByGenDefIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByGenDefIdxKey argKey );
	/**
	 *	Delete the GenBind instances identified by the key AltIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	Name	The GenBind key attribute of the instance generating the id.
	 *
	 *	@param	ToolSetId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@param	ScopeDefId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@param	GenDefId	The GenBind key attribute of the instance generating the id.
	 */
	void deleteGenBindByAltIdx( IGiKbAuthorization Authorization,
		String argName,
		short argToolSetId,
		Short argScopeDefId,
		short argGenDefId );

	/**
	 *	Delete the GenBind instances identified by the key AltIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	void deleteGenBindByAltIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByAltIdxKey argKey );
	/**
	 *	Delete the GenBind instances identified by the key GelExecIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	GelExecutableTenantId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableGelCacheId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableId	The GenBind key attribute of the instance generating the id.
	 */
	void deleteGenBindByGelExecIdx( IGiKbAuthorization Authorization,
		Long argGelExecutableTenantId,
		Long argGelExecutableGelCacheId,
		Long argGelExecutableId );

	/**
	 *	Delete the GenBind instances identified by the key GelExecIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	void deleteGenBindByGelExecIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByGelExecIdxKey argKey );
	/**
	 *	Delete the GenBind instances identified by the key ProbeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ProbeTenantId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@param	ProbeCartridgeId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@param	ProbeGenItemId	The GenBind key attribute of the instance generating the id.
	 */
	void deleteGenBindByProbeIdx( IGiKbAuthorization Authorization,
		Long argProbeTenantId,
		Long argProbeCartridgeId,
		Long argProbeGenItemId );

	/**
	 *	Delete the GenBind instances identified by the key ProbeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	void deleteGenBindByProbeIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByProbeIdxKey argKey );


	/**
	 *	Read the derived GenBind record instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GenBind instance to be read.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	IGiKbGenBind readDerived( IGiKbAuthorization Authorization,
		IGiKbGenItemPKey PKey );

	/**
	 *	Read the derived GenBind record instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	IGiKbGenBind readDerived( IGiKbAuthorization Authorization,
		long TenantId,
		long CartridgeId,
		long ItemId );

	/**
	 *	Lock the derived GenBind record instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GenBind instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	IGiKbGenBind lockDerived( IGiKbAuthorization Authorization,
		IGiKbGenItemPKey PKey );

	/**
	 *	Read all GenBind instances.
	 *
	 *	@param	Authorization	The session authorization information.	
	 *
	 *	@return An array of derived record instances, potentially with 0 elements in the set.
	 */
	IGiKbGenBind[] readAllDerived( IGiKbAuthorization Authorization );

	/**
	 *	Read the derived GenBind record instance identified by the unique key ItemIdIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@param	ItemId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 */
	IGiKbGenBind readDerivedByItemIdIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long CartridgeId,
		long ItemId );

	/**
	 *	Read an array of the derived GenBind record instances identified by the duplicate key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	IGiKbGenBind[] readDerivedByTenantIdx( IGiKbAuthorization Authorization,
		long TenantId );

	/**
	 *	Read an array of the derived GenBind record instances identified by the duplicate key CartIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	IGiKbGenBind[] readDerivedByCartIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long CartridgeId );

	/**
	 *	Read an array of the derived GenBind record instances identified by the duplicate key RuleTypeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	RuleTypeId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	IGiKbGenBind[] readDerivedByRuleTypeIdx( IGiKbAuthorization Authorization,
		short RuleTypeId );

	/**
	 *	Read an array of the derived GenBind record instances identified by the duplicate key ToolSetIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ToolSetId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	IGiKbGenBind[] readDerivedByToolSetIdx( IGiKbAuthorization Authorization,
		short ToolSetId );

	/**
	 *	Read an array of the derived GenBind record instances identified by the duplicate key ScopeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ScopeDefId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	IGiKbGenBind[] readDerivedByScopeIdx( IGiKbAuthorization Authorization,
		Short ScopeDefId );

	/**
	 *	Read an array of the derived GenBind record instances identified by the duplicate key GenDefIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	GenDefId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	IGiKbGenBind[] readDerivedByGenDefIdx( IGiKbAuthorization Authorization,
		short GenDefId );

	/**
	 *	Read the derived GenBind record instance identified by the unique key AltIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	Name	The GenBind key attribute of the instance generating the id.
	 *
	 *	@param	ToolSetId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@param	ScopeDefId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@param	GenDefId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 */
	IGiKbGenBind readDerivedByAltIdx( IGiKbAuthorization Authorization,
		String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId );

	/**
	 *	Read an array of the derived GenBind record instances identified by the duplicate key GelExecIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	GelExecutableTenantId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableGelCacheId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	IGiKbGenBind[] readDerivedByGelExecIdx( IGiKbAuthorization Authorization,
		Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId );

	/**
	 *	Read an array of the derived GenBind record instances identified by the duplicate key ProbeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ProbeTenantId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@param	ProbeCartridgeId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@param	ProbeGenItemId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	IGiKbGenBind[] readDerivedByProbeIdx( IGiKbAuthorization Authorization,
		Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId );

	/**
	 *	Read the specific GenBind record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GenBind instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	IGiKbGenBind readRec( IGiKbAuthorization Authorization,
		IGiKbGenItemPKey PKey );

	/**
	 *	Read the specific GenBind record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GenBind instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	IGiKbGenBind readRec( IGiKbAuthorization Authorization,
		long TenantId,
		long CartridgeId,
		long ItemId );

	/**
	 *	Lock the specific GenBind record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GenBind instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	IGiKbGenBind lockRec( IGiKbAuthorization Authorization,
		IGiKbGenItemPKey PKey );

	/**
	 *	Read all the specific GenBind record instances.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@return All the specific GenBind instances in the database accessible for the Authorization.
	 */
	IGiKbGenBind[] readAllRec( IGiKbAuthorization Authorization );

	/**
	 *	Read the specific GenBind record instance identified by the unique key ItemIdIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@param	ItemId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	IGiKbGenBind readRecByItemIdIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long CartridgeId,
		long ItemId );

	/**
	 *	Read an array of the specific GenBind record instances identified by the duplicate key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	IGiKbGenBind[] readRecByTenantIdx( IGiKbAuthorization Authorization,
		long TenantId );

	/**
	 *	Read an array of the specific GenBind record instances identified by the duplicate key CartIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	IGiKbGenBind[] readRecByCartIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long CartridgeId );

	/**
	 *	Read an array of the specific GenBind record instances identified by the duplicate key RuleTypeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	RuleTypeId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	IGiKbGenBind[] readRecByRuleTypeIdx( IGiKbAuthorization Authorization,
		short RuleTypeId );

	/**
	 *	Read an array of the specific GenBind record instances identified by the duplicate key ToolSetIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ToolSetId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	IGiKbGenBind[] readRecByToolSetIdx( IGiKbAuthorization Authorization,
		short ToolSetId );

	/**
	 *	Read an array of the specific GenBind record instances identified by the duplicate key ScopeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ScopeDefId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	IGiKbGenBind[] readRecByScopeIdx( IGiKbAuthorization Authorization,
		Short ScopeDefId );

	/**
	 *	Read an array of the specific GenBind record instances identified by the duplicate key GenDefIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	GenDefId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	IGiKbGenBind[] readRecByGenDefIdx( IGiKbAuthorization Authorization,
		short GenDefId );

	/**
	 *	Read the specific GenBind record instance identified by the unique key AltIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	Name	The GenBind key attribute of the instance generating the id.
	 *
	 *	@param	ToolSetId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@param	ScopeDefId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@param	GenDefId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	IGiKbGenBind readRecByAltIdx( IGiKbAuthorization Authorization,
		String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId );

	/**
	 *	Read an array of the specific GenBind record instances identified by the duplicate key GelExecIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	GelExecutableTenantId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableGelCacheId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	IGiKbGenBind[] readRecByGelExecIdx( IGiKbAuthorization Authorization,
		Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId );

	/**
	 *	Read an array of the specific GenBind record instances identified by the duplicate key ProbeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ProbeTenantId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@param	ProbeCartridgeId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@param	ProbeGenItemId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	IGiKbGenBind[] readRecByProbeIdx( IGiKbAuthorization Authorization,
		Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId );
}
