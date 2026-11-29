
// Description: Java 25 public DbIO interface for GenBind.

/*
 *	server.markhome.giai.GiKb
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	server.markhome.giai.gikb - Guided Intelligence Architecture Implementation v1.1.42 GiKB - Guided Intelligence Knowledge Base
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *	
 *	Licensed under the GNU General Public License, Version 3.0 or later with classpath exception, or under a Commercial License
 *	purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal
 *	requirements for your product and tool development plans, arrange payment using Canadian legal currency transfer facilities,
 *	and receive your customized Commercial License granting permission to extend and enhance the GNU GPL 3.0 or later licensed
 *	code base that comprises the Guided Intelligence Knowledge Base definition and implementation.
 *	
 *	In the event that you purchase a Commercial Development License, your License will be terminated if your organization distributes the application source
 *	code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or if you violate
 *	International or Canadian Legal Restrictions on Software Development and Deployment.
 *	
 *	In the event that you purchase a Commercial Distribution License, your License will be terminated if your oganization is rebranded, merged, or restructured.
 *	
 *	In the event that you purchase a Transferrable Commercial License, your License is only terminated if your organization develops or produces illegal software
 *	tools and technologies according to International Treaty Law, or Laws of the Country of Canada, in accordance with the legal restrictions on Canadian Application
 *	Source Code Development, Deployment, and Distribution.
 *	
 *	Any one of these Licenses comprises your organization's "License". You may not use these files nor derive variations of them except in compliance with the
 *	License or Commercial License applicable to the source code files in question.
 *	
 *	Samples of the Commercial License permission grants are available at the following URL.  You should also have received samples of the commercial licenses with
 *	this module of application code or configuration and driver data.
 *	
 *		https://msobkow.github.io/mark-stephen-sobkows-licenses/
 *		file:sample-giai-v1_1-ethical-development-license.txt
 *		file:sample-giai-v1_1-ethical-deployment-license.txt
 *		file:sample-giai-v1_1-ethical-distribution-license.txt
 *		file:sample-giai-v1_1-transferrable-ethical-license.txt
 *	
 *	but do not actually grant any permissions to your organization as they have not yet been negotiated for, paid for, or delivered to your organization; they are
 *	only examples of what permissions the Commercial Licenses grant.
 *	
 *	You may obtain a copy of the General Public License at:
 *	
 *		http://gnu.org/
 *	
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *	
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen Sobkow
 *	for a commercial license at mark.sobkow@gmail.com.
 *	
 *	SPDX-License-Identifier: GPL-3.0-or-later
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-development-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-deployment-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-distribution-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-transferrable-ethical-license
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
 *	GiKbPubGenBindTable public database interface for GenBind has CodeVis Public, meaning that any user interface or referencing schema can access it.
 */
public interface IGiKbPubGenBindTable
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
	public IGiKbPubGenBind pubcreateGenBind( IGiKbPubAuthorization Authorization,
		IGiKbPubGenBind rec );


	/**
	 *	Update the instance in the database, and update the specified record
	 *	with any calculated changes imposed by the associated stored procedure.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be updated
	 */
	public IGiKbPubGenBind pubupdateGenBind( IGiKbPubAuthorization Authorization,
		IGiKbPubGenBind rec );


	/**
	 *	Delete the instance from the database.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be deleted.
	 */
	public void pubdeleteGenBind( IGiKbPubAuthorization Authorization,
		IGiKbPubGenBind rec );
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
	public void pubdeleteGenBindByItemIdIdx( IGiKbPubAuthorization Authorization,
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
	public void pubdeleteGenBindByItemIdIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGenItemPKey argKey );
	/**
	 *	Delete the GenBind instances identified by the key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GenBind key attribute of the instance generating the id.
	 */
	public void pubdeleteGenBindByTenantIdx( IGiKbPubAuthorization Authorization,
		long argTenantId );

	/**
	 *	Delete the GenBind instances identified by the key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void pubdeleteGenBindByTenantIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGenItemByTenantIdxKey argKey );
	/**
	 *	Delete the GenBind instances identified by the key CartIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenBind key attribute of the instance generating the id.
	 */
	public void pubdeleteGenBindByCartIdx( IGiKbPubAuthorization Authorization,
		long argTenantId,
		long argCartridgeId );

	/**
	 *	Delete the GenBind instances identified by the key CartIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void pubdeleteGenBindByCartIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGenItemByCartIdxKey argKey );
	/**
	 *	Delete the GenBind instances identified by the key RuleTypeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	RuleTypeId	The GenBind key attribute of the instance generating the id.
	 */
	public void pubdeleteGenBindByRuleTypeIdx( IGiKbPubAuthorization Authorization,
		short argRuleTypeId );

	/**
	 *	Delete the GenBind instances identified by the key RuleTypeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void pubdeleteGenBindByRuleTypeIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGenItemByRuleTypeIdxKey argKey );
	/**
	 *	Delete the GenBind instances identified by the key ToolSetIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ToolSetId	The GenBind key attribute of the instance generating the id.
	 */
	public void pubdeleteGenBindByToolSetIdx( IGiKbPubAuthorization Authorization,
		short argToolSetId );

	/**
	 *	Delete the GenBind instances identified by the key ToolSetIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void pubdeleteGenBindByToolSetIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGenItemByToolSetIdxKey argKey );
	/**
	 *	Delete the GenBind instances identified by the key ScopeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ScopeDefId	The GenBind key attribute of the instance generating the id.
	 */
	public void pubdeleteGenBindByScopeIdx( IGiKbPubAuthorization Authorization,
		Short argScopeDefId );

	/**
	 *	Delete the GenBind instances identified by the key ScopeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void pubdeleteGenBindByScopeIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGenItemByScopeIdxKey argKey );
	/**
	 *	Delete the GenBind instances identified by the key GenDefIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	GenDefId	The GenBind key attribute of the instance generating the id.
	 */
	public void pubdeleteGenBindByGenDefIdx( IGiKbPubAuthorization Authorization,
		short argGenDefId );

	/**
	 *	Delete the GenBind instances identified by the key GenDefIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void pubdeleteGenBindByGenDefIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGenItemByGenDefIdxKey argKey );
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
	public void pubdeleteGenBindByAltIdx( IGiKbPubAuthorization Authorization,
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
	public void pubdeleteGenBindByAltIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGenItemByAltIdxKey argKey );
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
	public void pubdeleteGenBindByGelExecIdx( IGiKbPubAuthorization Authorization,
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
	public void pubdeleteGenBindByGelExecIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGenItemByGelExecIdxKey argKey );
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
	public void pubdeleteGenBindByProbeIdx( IGiKbPubAuthorization Authorization,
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
	public void pubdeleteGenBindByProbeIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGenItemByProbeIdxKey argKey );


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
	public IGiKbPubGenBind pubreadDerived( IGiKbPubAuthorization Authorization,
		IGiKbPubGenBindPKey PKey );

	/**
	 *	Read the derived GenBind record instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbPubGenBind pubreadDerived( IGiKbPubAuthorization Authorization,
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
	public IGiKbPubGenBind publockDerived( IGiKbPubAuthorization Authorization,
		IGiKbPubGenBindPKey PKey );

	/**
	 *	Read all GenBind instances.
	 *
	 *	@param	Authorization	The session authorization information.	
	 *
	 *	@return An array of derived record instances, potentially with 0 elements in the set.
	 */
	public IGiKbPubGenBind[] pubreadPubAllDerived( IGiKbPubAuthorization Authorization );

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
	public IGiKbPubGenBind pubreadDerivedByItemIdIdx( IGiKbPubAuthorization Authorization,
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
	public IGiKbPubGenBind[] pubreadDerivedByTenantIdx( IGiKbPubAuthorization Authorization,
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
	public IGiKbPubGenBind[] pubreadDerivedByCartIdx( IGiKbPubAuthorization Authorization,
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
	public IGiKbPubGenBind[] pubreadDerivedByRuleTypeIdx( IGiKbPubAuthorization Authorization,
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
	public IGiKbPubGenBind[] pubreadDerivedByToolSetIdx( IGiKbPubAuthorization Authorization,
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
	public IGiKbPubGenBind[] pubreadDerivedByScopeIdx( IGiKbPubAuthorization Authorization,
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
	public IGiKbPubGenBind[] pubreadDerivedByGenDefIdx( IGiKbPubAuthorization Authorization,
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
	public IGiKbPubGenBind pubreadDerivedByAltIdx( IGiKbPubAuthorization Authorization,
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
	public IGiKbPubGenBind[] pubreadDerivedByGelExecIdx( IGiKbPubAuthorization Authorization,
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
	public IGiKbPubGenBind[] pubreadDerivedByProbeIdx( IGiKbPubAuthorization Authorization,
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
	public IGiKbPubGenBind pubreadRec( IGiKbPubAuthorization Authorization,
		IGiKbPubGenBindPKey PKey );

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
	public IGiKbPubGenBind pubreadRec( IGiKbPubAuthorization Authorization,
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
	public IGiKbPubGenBind publockRec( IGiKbPubAuthorization Authorization,
		IGiKbPubGenBindPKey PKey );

	/**
	 *	Read all the specific GenBind record instances.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@return All the specific GenBind instances in the database accessible for the Authorization.
	 */
	public IGiKbPubGenBind[] pubreadAllRec( IGiKbPubAuthorization Authorization );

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
	public IGiKbPubGenBind pubreadRecByItemIdIdx( IGiKbPubAuthorization Authorization,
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
	public IGiKbPubGenBind[] pubreadRecByTenantIdx( IGiKbPubAuthorization Authorization,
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
	public IGiKbPubGenBind[] pubreadRecByCartIdx( IGiKbPubAuthorization Authorization,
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
	public IGiKbPubGenBind[] pubreadRecByRuleTypeIdx( IGiKbPubAuthorization Authorization,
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
	public IGiKbPubGenBind[] pubreadRecByToolSetIdx( IGiKbPubAuthorization Authorization,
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
	public IGiKbPubGenBind[] pubreadRecByScopeIdx( IGiKbPubAuthorization Authorization,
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
	public IGiKbPubGenBind[] pubreadRecByGenDefIdx( IGiKbPubAuthorization Authorization,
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
	public IGiKbPubGenBind pubreadRecByAltIdx( IGiKbPubAuthorization Authorization,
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
	public IGiKbPubGenBind[] pubreadRecByGelExecIdx( IGiKbPubAuthorization Authorization,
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
	public IGiKbPubGenBind[] pubreadRecByProbeIdx( IGiKbPubAuthorization Authorization,
		Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId );
}
