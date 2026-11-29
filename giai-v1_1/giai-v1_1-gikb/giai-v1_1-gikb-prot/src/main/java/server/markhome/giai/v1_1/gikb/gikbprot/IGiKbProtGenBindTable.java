
// Description: Java 25 protlic DbIO interface for GenBind.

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
 *	GiKbProtGenBindTable protlic database interface for GenBind has CodeVis Public, meaning that any user interface or referencing schema can access it.
 */
public interface IGiKbProtGenBindTable
extends IGiKbProtGenItemTable,
	IGiKbPubGenBindTable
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
	public IGiKbProtGenBind protcreateGenBind( IGiKbPubAuthorization Authorization,
		IGiKbProtGenBind rec );

	/**
	 *	Create the instance in the database, and update the specified record
	 *	with the assigned primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be created.
	 */
	public IGiKbProtGenBind protcreateGenBind( IGiKbPubAuthorization Authorization,
		IGiKbPubGenBind rec );


	/**
	 *	Update the instance in the database, and update the specified record
	 *	with any calculated changes imposed by the associated stored procedure.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be updated
	 */
	public IGiKbProtGenBind protupdateGenBind( IGiKbPubAuthorization Authorization,
		IGiKbProtGenBind rec );

	/**
	 *	Update the instance in the database, and update the specified record
	 *	with any calculated changes imposed by the associated stored procedure.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be updated
	 */
	public IGiKbProtGenBind protupdateGenBind( IGiKbPubAuthorization Authorization,
		IGiKbPubGenBind rec );


	/**
	 *	Delete the instance from the database.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be deleted.
	 */
	public void protdeleteGenBind( IGiKbPubAuthorization Authorization,
		IGiKbProtGenBind rec );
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
	public void protdeleteGenBindByItemIdIdx( IGiKbPubAuthorization Authorization,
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
	public void protdeleteGenBindByItemIdIdx( IGiKbPubAuthorization Authorization,
		IGiKbProtGenItemPKey argKey );
	/**
	 *	Delete the GenBind instances identified by the key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GenBind key attribute of the instance generating the id.
	 */
	public void protdeleteGenBindByTenantIdx( IGiKbPubAuthorization Authorization,
		long argTenantId );

	/**
	 *	Delete the GenBind instances identified by the key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGenBindByTenantIdx( IGiKbPubAuthorization Authorization,
		IGiKbProtGenItemByTenantIdxKey argKey );
	/**
	 *	Delete the GenBind instances identified by the key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGenBindByTenantIdx( IGiKbPubAuthorization Authorization,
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
	public void protdeleteGenBindByCartIdx( IGiKbPubAuthorization Authorization,
		long argTenantId,
		long argCartridgeId );

	/**
	 *	Delete the GenBind instances identified by the key CartIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGenBindByCartIdx( IGiKbPubAuthorization Authorization,
		IGiKbProtGenItemByCartIdxKey argKey );
	/**
	 *	Delete the GenBind instances identified by the key CartIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGenBindByCartIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGenItemByCartIdxKey argKey );
	/**
	 *	Delete the GenBind instances identified by the key RuleTypeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	RuleTypeId	The GenBind key attribute of the instance generating the id.
	 */
	public void protdeleteGenBindByRuleTypeIdx( IGiKbPubAuthorization Authorization,
		short argRuleTypeId );

	/**
	 *	Delete the GenBind instances identified by the key RuleTypeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGenBindByRuleTypeIdx( IGiKbPubAuthorization Authorization,
		IGiKbProtGenItemByRuleTypeIdxKey argKey );
	/**
	 *	Delete the GenBind instances identified by the key RuleTypeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGenBindByRuleTypeIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGenItemByRuleTypeIdxKey argKey );
	/**
	 *	Delete the GenBind instances identified by the key ToolSetIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ToolSetId	The GenBind key attribute of the instance generating the id.
	 */
	public void protdeleteGenBindByToolSetIdx( IGiKbPubAuthorization Authorization,
		short argToolSetId );

	/**
	 *	Delete the GenBind instances identified by the key ToolSetIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGenBindByToolSetIdx( IGiKbPubAuthorization Authorization,
		IGiKbProtGenItemByToolSetIdxKey argKey );
	/**
	 *	Delete the GenBind instances identified by the key ToolSetIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGenBindByToolSetIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGenItemByToolSetIdxKey argKey );
	/**
	 *	Delete the GenBind instances identified by the key ScopeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ScopeDefId	The GenBind key attribute of the instance generating the id.
	 */
	public void protdeleteGenBindByScopeIdx( IGiKbPubAuthorization Authorization,
		Short argScopeDefId );

	/**
	 *	Delete the GenBind instances identified by the key ScopeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGenBindByScopeIdx( IGiKbPubAuthorization Authorization,
		IGiKbProtGenItemByScopeIdxKey argKey );
	/**
	 *	Delete the GenBind instances identified by the key ScopeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGenBindByScopeIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGenItemByScopeIdxKey argKey );
	/**
	 *	Delete the GenBind instances identified by the key GenDefIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	GenDefId	The GenBind key attribute of the instance generating the id.
	 */
	public void protdeleteGenBindByGenDefIdx( IGiKbPubAuthorization Authorization,
		short argGenDefId );

	/**
	 *	Delete the GenBind instances identified by the key GenDefIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGenBindByGenDefIdx( IGiKbPubAuthorization Authorization,
		IGiKbProtGenItemByGenDefIdxKey argKey );
	/**
	 *	Delete the GenBind instances identified by the key GenDefIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGenBindByGenDefIdx( IGiKbPubAuthorization Authorization,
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
	public void protdeleteGenBindByAltIdx( IGiKbPubAuthorization Authorization,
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
	public void protdeleteGenBindByAltIdx( IGiKbPubAuthorization Authorization,
		IGiKbProtGenItemByAltIdxKey argKey );
	/**
	 *	Delete the GenBind instances identified by the key AltIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGenBindByAltIdx( IGiKbPubAuthorization Authorization,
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
	public void protdeleteGenBindByGelExecIdx( IGiKbPubAuthorization Authorization,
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
	public void protdeleteGenBindByGelExecIdx( IGiKbPubAuthorization Authorization,
		IGiKbProtGenItemByGelExecIdxKey argKey );
	/**
	 *	Delete the GenBind instances identified by the key GelExecIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGenBindByGelExecIdx( IGiKbPubAuthorization Authorization,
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
	public void protdeleteGenBindByProbeIdx( IGiKbPubAuthorization Authorization,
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
	public void protdeleteGenBindByProbeIdx( IGiKbPubAuthorization Authorization,
		IGiKbProtGenItemByProbeIdxKey argKey );
	/**
	 *	Delete the GenBind instances identified by the key ProbeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGenBindByProbeIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGenItemByProbeIdxKey argKey );

	/**
	 *	Delete the instance from the database.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be deleted.
	 */
	public void protdeleteGenBind( IGiKbPubAuthorization Authorization,
		IGiKbPubGenBind rec );


	/**
	 *	Read the derived GenBind record instance by protected primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GenBind instance to be read.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbProtGenBind protreadDerived( IGiKbPubAuthorization Authorization,
		IGiKbProtGenBindPKey PKey );
	/**
	 *	Read the derived GenBind record instance by protected primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GenBind instance to be read.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbPubGenBind pubreadDerived( IGiKbPubAuthorization Authorization,
		IGiKbProtGenBindPKey PKey );

	/**
	 *	Read the derived GenBind record instance by public primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GenBind instance to be read.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbProtGenBind protreadDerived( IGiKbPubAuthorization Authorization,
		IGiKbPubGenBindPKey PKey );


	/**
	 *	Read the derived GenBind record instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbProtGenBind protreadDerived( IGiKbPubAuthorization Authorization,
		long TenantId,
		long CartridgeId,
		long ItemId );

	/**
	 *	Lock the derived GenBind record instance by protected primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GenBind instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbProtGenBind protlockDerived( IGiKbPubAuthorization Authorization,
		IGiKbProtGenBindPKey PKey );
	/**
	 *	Lock the derived GenBind record instance by protected primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GenBind instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbPubGenBind publockDerived( IGiKbPubAuthorization Authorization,
		IGiKbProtGenBindPKey PKey );

	/**
	 *	Lock the derived GenBind record instance by public primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GenBind instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbProtGenBind protlockDerived( IGiKbPubAuthorization Authorization,
		IGiKbPubGenBindPKey PKey );


	/**
	 *	Read all GenBind instances.
	 *
	 *	@param	Authorization	The session authorization information.	
	 *
	 *	@return An array of derived record instances, potentially with 0 elements in the set.
	 */
	public IGiKbProtGenBind[] protreadProtAllDerived( IGiKbPubAuthorization Authorization );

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
	public IGiKbProtGenBind protreadDerivedByItemIdIdx( IGiKbPubAuthorization Authorization,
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
	public IGiKbProtGenBind[] protreadDerivedByTenantIdx( IGiKbPubAuthorization Authorization,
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
	public IGiKbProtGenBind[] protreadDerivedByCartIdx( IGiKbPubAuthorization Authorization,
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
	public IGiKbProtGenBind[] protreadDerivedByRuleTypeIdx( IGiKbPubAuthorization Authorization,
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
	public IGiKbProtGenBind[] protreadDerivedByToolSetIdx( IGiKbPubAuthorization Authorization,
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
	public IGiKbProtGenBind[] protreadDerivedByScopeIdx( IGiKbPubAuthorization Authorization,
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
	public IGiKbProtGenBind[] protreadDerivedByGenDefIdx( IGiKbPubAuthorization Authorization,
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
	public IGiKbProtGenBind protreadDerivedByAltIdx( IGiKbPubAuthorization Authorization,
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
	public IGiKbProtGenBind[] protreadDerivedByGelExecIdx( IGiKbPubAuthorization Authorization,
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
	public IGiKbProtGenBind[] protreadDerivedByProbeIdx( IGiKbPubAuthorization Authorization,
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
	public IGiKbProtGenBind protreadRec( IGiKbPubAuthorization Authorization,
		IGiKbProtGenBindPKey PKey );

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
	public IGiKbProtGenBind protreadRec( IGiKbPubAuthorization Authorization,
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
		IGiKbProtGenBindPKey PKey );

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
	public IGiKbProtGenBind protreadRec( IGiKbPubAuthorization Authorization,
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
	public IGiKbProtGenBind protlockRec( IGiKbPubAuthorization Authorization,
		IGiKbProtGenBindPKey PKey );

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
		IGiKbProtGenBindPKey PKey );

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
	public IGiKbProtGenBind protlockRec( IGiKbPubAuthorization Authorization,
		IGiKbPubGenBindPKey PKey );

	/**
	 *	Read all the specific GenBind record instances.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@return All the specific GenBind instances in the database accessible for the Authorization.
	 */
	public IGiKbProtGenBind[] protreadAllRec( IGiKbPubAuthorization Authorization );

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
	public IGiKbProtGenBind protreadRecByItemIdIdx( IGiKbPubAuthorization Authorization,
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
	public IGiKbProtGenBind[] protreadRecByTenantIdx( IGiKbPubAuthorization Authorization,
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
	public IGiKbProtGenBind[] protreadRecByCartIdx( IGiKbPubAuthorization Authorization,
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
	public IGiKbProtGenBind[] protreadRecByRuleTypeIdx( IGiKbPubAuthorization Authorization,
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
	public IGiKbProtGenBind[] protreadRecByToolSetIdx( IGiKbPubAuthorization Authorization,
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
	public IGiKbProtGenBind[] protreadRecByScopeIdx( IGiKbPubAuthorization Authorization,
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
	public IGiKbProtGenBind[] protreadRecByGenDefIdx( IGiKbPubAuthorization Authorization,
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
	public IGiKbProtGenBind protreadRecByAltIdx( IGiKbPubAuthorization Authorization,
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
	public IGiKbProtGenBind[] protreadRecByGelExecIdx( IGiKbPubAuthorization Authorization,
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
	public IGiKbProtGenBind[] protreadRecByProbeIdx( IGiKbPubAuthorization Authorization,
		Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId );
}
