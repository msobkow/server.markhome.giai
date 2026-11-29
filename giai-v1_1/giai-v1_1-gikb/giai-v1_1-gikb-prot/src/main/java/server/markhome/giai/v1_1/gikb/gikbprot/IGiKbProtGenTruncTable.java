
// Description: Java 25 protlic DbIO interface for GenTrunc.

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
 *	GiKbProtGenTruncTable protlic database interface for GenTrunc has CodeVis Public, meaning that any user interface or referencing schema can access it.
 */
public interface IGiKbProtGenTruncTable
extends IGiKbProtGenRuleTable,
	IGiKbPubGenTruncTable
{
	public static final String TABLE_NAME = "GenTrunc";

	/**
	 *	Create the instance in the database, and update the specified record
	 *	with the assigned primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be created.
	 */
	public IGiKbProtGenTrunc protcreateGenTrunc( IGiKbPubAuthorization Authorization,
		IGiKbProtGenTrunc rec );

	/**
	 *	Create the instance in the database, and update the specified record
	 *	with the assigned primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be created.
	 */
	public IGiKbProtGenTrunc protcreateGenTrunc( IGiKbPubAuthorization Authorization,
		IGiKbPubGenTrunc rec );


	/**
	 *	Update the instance in the database, and update the specified record
	 *	with any calculated changes imposed by the associated stored procedure.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be updated
	 */
	public IGiKbProtGenTrunc protupdateGenTrunc( IGiKbPubAuthorization Authorization,
		IGiKbProtGenTrunc rec );

	/**
	 *	Update the instance in the database, and update the specified record
	 *	with any calculated changes imposed by the associated stored procedure.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be updated
	 */
	public IGiKbProtGenTrunc protupdateGenTrunc( IGiKbPubAuthorization Authorization,
		IGiKbPubGenTrunc rec );


	/**
	 *	Delete the instance from the database.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be deleted.
	 */
	public void protdeleteGenTrunc( IGiKbPubAuthorization Authorization,
		IGiKbProtGenTrunc rec );
	/**
	 *	Delete the GenTrunc instances identified by the key BodyIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	BodyTenantId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	BodyGelCacheId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	BodyGelId	The GenTrunc key attribute of the instance generating the id.
	 */
	public void protdeleteGenTruncByBodyIdx( IGiKbPubAuthorization Authorization,
		Long argBodyTenantId,
		Long argBodyGelCacheId,
		Long argBodyGelId );

	/**
	 *	Delete the GenTrunc instances identified by the key BodyIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGenTruncByBodyIdx( IGiKbPubAuthorization Authorization,
		IGiKbProtGenRuleByBodyIdxKey argKey );
	/**
	 *	Delete the GenTrunc instances identified by the key BodyIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGenTruncByBodyIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGenRuleByBodyIdxKey argKey );
	/**
	 *	Delete the GenTrunc instance identified by the primary key attributes.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	ItemId	The GenTrunc key attribute of the instance generating the id.
	 */
	public void protdeleteGenTruncByItemIdIdx( IGiKbPubAuthorization Authorization,
		long argTenantId,
		long argCartridgeId,
		long argItemId );
	/**
	 *	Delete the GenTrunc instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The primary key identifying the instance to be deleted.
	 */
	public void protdeleteGenTruncByItemIdIdx( IGiKbPubAuthorization Authorization,
		IGiKbProtGenItemPKey argKey );
	/**
	 *	Delete the GenTrunc instances identified by the key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GenTrunc key attribute of the instance generating the id.
	 */
	public void protdeleteGenTruncByTenantIdx( IGiKbPubAuthorization Authorization,
		long argTenantId );

	/**
	 *	Delete the GenTrunc instances identified by the key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGenTruncByTenantIdx( IGiKbPubAuthorization Authorization,
		IGiKbProtGenItemByTenantIdxKey argKey );
	/**
	 *	Delete the GenTrunc instances identified by the key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGenTruncByTenantIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGenItemByTenantIdxKey argKey );
	/**
	 *	Delete the GenTrunc instances identified by the key CartIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenTrunc key attribute of the instance generating the id.
	 */
	public void protdeleteGenTruncByCartIdx( IGiKbPubAuthorization Authorization,
		long argTenantId,
		long argCartridgeId );

	/**
	 *	Delete the GenTrunc instances identified by the key CartIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGenTruncByCartIdx( IGiKbPubAuthorization Authorization,
		IGiKbProtGenItemByCartIdxKey argKey );
	/**
	 *	Delete the GenTrunc instances identified by the key CartIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGenTruncByCartIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGenItemByCartIdxKey argKey );
	/**
	 *	Delete the GenTrunc instances identified by the key RuleTypeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	RuleTypeId	The GenTrunc key attribute of the instance generating the id.
	 */
	public void protdeleteGenTruncByRuleTypeIdx( IGiKbPubAuthorization Authorization,
		short argRuleTypeId );

	/**
	 *	Delete the GenTrunc instances identified by the key RuleTypeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGenTruncByRuleTypeIdx( IGiKbPubAuthorization Authorization,
		IGiKbProtGenItemByRuleTypeIdxKey argKey );
	/**
	 *	Delete the GenTrunc instances identified by the key RuleTypeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGenTruncByRuleTypeIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGenItemByRuleTypeIdxKey argKey );
	/**
	 *	Delete the GenTrunc instances identified by the key ToolSetIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ToolSetId	The GenTrunc key attribute of the instance generating the id.
	 */
	public void protdeleteGenTruncByToolSetIdx( IGiKbPubAuthorization Authorization,
		short argToolSetId );

	/**
	 *	Delete the GenTrunc instances identified by the key ToolSetIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGenTruncByToolSetIdx( IGiKbPubAuthorization Authorization,
		IGiKbProtGenItemByToolSetIdxKey argKey );
	/**
	 *	Delete the GenTrunc instances identified by the key ToolSetIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGenTruncByToolSetIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGenItemByToolSetIdxKey argKey );
	/**
	 *	Delete the GenTrunc instances identified by the key ScopeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ScopeDefId	The GenTrunc key attribute of the instance generating the id.
	 */
	public void protdeleteGenTruncByScopeIdx( IGiKbPubAuthorization Authorization,
		Short argScopeDefId );

	/**
	 *	Delete the GenTrunc instances identified by the key ScopeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGenTruncByScopeIdx( IGiKbPubAuthorization Authorization,
		IGiKbProtGenItemByScopeIdxKey argKey );
	/**
	 *	Delete the GenTrunc instances identified by the key ScopeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGenTruncByScopeIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGenItemByScopeIdxKey argKey );
	/**
	 *	Delete the GenTrunc instances identified by the key GenDefIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	GenDefId	The GenTrunc key attribute of the instance generating the id.
	 */
	public void protdeleteGenTruncByGenDefIdx( IGiKbPubAuthorization Authorization,
		short argGenDefId );

	/**
	 *	Delete the GenTrunc instances identified by the key GenDefIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGenTruncByGenDefIdx( IGiKbPubAuthorization Authorization,
		IGiKbProtGenItemByGenDefIdxKey argKey );
	/**
	 *	Delete the GenTrunc instances identified by the key GenDefIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGenTruncByGenDefIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGenItemByGenDefIdxKey argKey );
	/**
	 *	Delete the GenTrunc instances identified by the key AltIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	Name	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	ToolSetId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	ScopeDefId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	GenDefId	The GenTrunc key attribute of the instance generating the id.
	 */
	public void protdeleteGenTruncByAltIdx( IGiKbPubAuthorization Authorization,
		String argName,
		short argToolSetId,
		Short argScopeDefId,
		short argGenDefId );

	/**
	 *	Delete the GenTrunc instances identified by the key AltIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGenTruncByAltIdx( IGiKbPubAuthorization Authorization,
		IGiKbProtGenItemByAltIdxKey argKey );
	/**
	 *	Delete the GenTrunc instances identified by the key AltIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGenTruncByAltIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGenItemByAltIdxKey argKey );
	/**
	 *	Delete the GenTrunc instances identified by the key GelExecIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	GelExecutableTenantId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableGelCacheId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableId	The GenTrunc key attribute of the instance generating the id.
	 */
	public void protdeleteGenTruncByGelExecIdx( IGiKbPubAuthorization Authorization,
		Long argGelExecutableTenantId,
		Long argGelExecutableGelCacheId,
		Long argGelExecutableId );

	/**
	 *	Delete the GenTrunc instances identified by the key GelExecIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGenTruncByGelExecIdx( IGiKbPubAuthorization Authorization,
		IGiKbProtGenItemByGelExecIdxKey argKey );
	/**
	 *	Delete the GenTrunc instances identified by the key GelExecIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGenTruncByGelExecIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGenItemByGelExecIdxKey argKey );
	/**
	 *	Delete the GenTrunc instances identified by the key ProbeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ProbeTenantId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	ProbeCartridgeId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	ProbeGenItemId	The GenTrunc key attribute of the instance generating the id.
	 */
	public void protdeleteGenTruncByProbeIdx( IGiKbPubAuthorization Authorization,
		Long argProbeTenantId,
		Long argProbeCartridgeId,
		Long argProbeGenItemId );

	/**
	 *	Delete the GenTrunc instances identified by the key ProbeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGenTruncByProbeIdx( IGiKbPubAuthorization Authorization,
		IGiKbProtGenItemByProbeIdxKey argKey );
	/**
	 *	Delete the GenTrunc instances identified by the key ProbeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteGenTruncByProbeIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGenItemByProbeIdxKey argKey );

	/**
	 *	Delete the instance from the database.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be deleted.
	 */
	public void protdeleteGenTrunc( IGiKbPubAuthorization Authorization,
		IGiKbPubGenTrunc rec );


	/**
	 *	Read the derived GenTrunc record instance by protected primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GenTrunc instance to be read.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbProtGenTrunc protreadDerived( IGiKbPubAuthorization Authorization,
		IGiKbProtGenTruncPKey PKey );
	/**
	 *	Read the derived GenTrunc record instance by protected primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GenTrunc instance to be read.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbPubGenTrunc pubreadDerived( IGiKbPubAuthorization Authorization,
		IGiKbProtGenTruncPKey PKey );

	/**
	 *	Read the derived GenTrunc record instance by public primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GenTrunc instance to be read.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbProtGenTrunc protreadDerived( IGiKbPubAuthorization Authorization,
		IGiKbPubGenTruncPKey PKey );


	/**
	 *	Read the derived GenTrunc record instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbProtGenTrunc protreadDerived( IGiKbPubAuthorization Authorization,
		long TenantId,
		long CartridgeId,
		long ItemId );

	/**
	 *	Lock the derived GenTrunc record instance by protected primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GenTrunc instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbProtGenTrunc protlockDerived( IGiKbPubAuthorization Authorization,
		IGiKbProtGenTruncPKey PKey );
	/**
	 *	Lock the derived GenTrunc record instance by protected primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GenTrunc instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbPubGenTrunc publockDerived( IGiKbPubAuthorization Authorization,
		IGiKbProtGenTruncPKey PKey );

	/**
	 *	Lock the derived GenTrunc record instance by public primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GenTrunc instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbProtGenTrunc protlockDerived( IGiKbPubAuthorization Authorization,
		IGiKbPubGenTruncPKey PKey );


	/**
	 *	Read all GenTrunc instances.
	 *
	 *	@param	Authorization	The session authorization information.	
	 *
	 *	@return An array of derived record instances, potentially with 0 elements in the set.
	 */
	public IGiKbProtGenTrunc[] protreadProtAllDerived( IGiKbPubAuthorization Authorization );

	/**
	 *	Read the derived GenTrunc record instance identified by the unique key ItemIdIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	ItemId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbProtGenTrunc protreadDerivedByItemIdIdx( IGiKbPubAuthorization Authorization,
		long TenantId,
		long CartridgeId,
		long ItemId );

	/**
	 *	Read an array of the derived GenTrunc record instances identified by the duplicate key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbProtGenTrunc[] protreadDerivedByTenantIdx( IGiKbPubAuthorization Authorization,
		long TenantId );

	/**
	 *	Read an array of the derived GenTrunc record instances identified by the duplicate key CartIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbProtGenTrunc[] protreadDerivedByCartIdx( IGiKbPubAuthorization Authorization,
		long TenantId,
		long CartridgeId );

	/**
	 *	Read an array of the derived GenTrunc record instances identified by the duplicate key RuleTypeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	RuleTypeId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbProtGenTrunc[] protreadDerivedByRuleTypeIdx( IGiKbPubAuthorization Authorization,
		short RuleTypeId );

	/**
	 *	Read an array of the derived GenTrunc record instances identified by the duplicate key ToolSetIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ToolSetId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbProtGenTrunc[] protreadDerivedByToolSetIdx( IGiKbPubAuthorization Authorization,
		short ToolSetId );

	/**
	 *	Read an array of the derived GenTrunc record instances identified by the duplicate key ScopeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ScopeDefId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbProtGenTrunc[] protreadDerivedByScopeIdx( IGiKbPubAuthorization Authorization,
		Short ScopeDefId );

	/**
	 *	Read an array of the derived GenTrunc record instances identified by the duplicate key GenDefIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	GenDefId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbProtGenTrunc[] protreadDerivedByGenDefIdx( IGiKbPubAuthorization Authorization,
		short GenDefId );

	/**
	 *	Read the derived GenTrunc record instance identified by the unique key AltIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	Name	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	ToolSetId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	ScopeDefId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	GenDefId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbProtGenTrunc protreadDerivedByAltIdx( IGiKbPubAuthorization Authorization,
		String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId );

	/**
	 *	Read an array of the derived GenTrunc record instances identified by the duplicate key GelExecIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	GelExecutableTenantId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableGelCacheId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbProtGenTrunc[] protreadDerivedByGelExecIdx( IGiKbPubAuthorization Authorization,
		Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId );

	/**
	 *	Read an array of the derived GenTrunc record instances identified by the duplicate key ProbeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ProbeTenantId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	ProbeCartridgeId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	ProbeGenItemId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbProtGenTrunc[] protreadDerivedByProbeIdx( IGiKbPubAuthorization Authorization,
		Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId );

	/**
	 *	Read an array of the derived GenTrunc record instances identified by the duplicate key BodyIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	BodyTenantId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	BodyGelCacheId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	BodyGelId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbProtGenTrunc[] protreadDerivedByBodyIdx( IGiKbPubAuthorization Authorization,
		Long BodyTenantId,
		Long BodyGelCacheId,
		Long BodyGelId );

	/**
	 *	Read the specific GenTrunc record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GenTrunc instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGenTrunc protreadRec( IGiKbPubAuthorization Authorization,
		IGiKbProtGenTruncPKey PKey );

	/**
	 *	Read the specific GenTrunc record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GenTrunc instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGenTrunc protreadRec( IGiKbPubAuthorization Authorization,
		IGiKbPubGenTruncPKey PKey );

	/**
	 *	Read the specific GenTrunc record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GenTrunc instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubGenTrunc pubreadRec( IGiKbPubAuthorization Authorization,
		IGiKbProtGenTruncPKey PKey );

	/**
	 *	Read the specific GenTrunc record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GenTrunc instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGenTrunc protreadRec( IGiKbPubAuthorization Authorization,
		long TenantId,
		long CartridgeId,
		long ItemId );

	/**
	 *	Lock the specific GenTrunc record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GenTrunc instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGenTrunc protlockRec( IGiKbPubAuthorization Authorization,
		IGiKbProtGenTruncPKey PKey );

	/**
	 *	Lock the specific GenTrunc record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GenTrunc instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubGenTrunc publockRec( IGiKbPubAuthorization Authorization,
		IGiKbProtGenTruncPKey PKey );

	/**
	 *	Lock the specific GenTrunc record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GenTrunc instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGenTrunc protlockRec( IGiKbPubAuthorization Authorization,
		IGiKbPubGenTruncPKey PKey );

	/**
	 *	Read all the specific GenTrunc record instances.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@return All the specific GenTrunc instances in the database accessible for the Authorization.
	 */
	public IGiKbProtGenTrunc[] protreadAllRec( IGiKbPubAuthorization Authorization );

	/**
	 *	Read the specific GenTrunc record instance identified by the unique key ItemIdIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	ItemId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGenTrunc protreadRecByItemIdIdx( IGiKbPubAuthorization Authorization,
		long TenantId,
		long CartridgeId,
		long ItemId );

	/**
	 *	Read an array of the specific GenTrunc record instances identified by the duplicate key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGenTrunc[] protreadRecByTenantIdx( IGiKbPubAuthorization Authorization,
		long TenantId );

	/**
	 *	Read an array of the specific GenTrunc record instances identified by the duplicate key CartIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGenTrunc[] protreadRecByCartIdx( IGiKbPubAuthorization Authorization,
		long TenantId,
		long CartridgeId );

	/**
	 *	Read an array of the specific GenTrunc record instances identified by the duplicate key RuleTypeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	RuleTypeId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGenTrunc[] protreadRecByRuleTypeIdx( IGiKbPubAuthorization Authorization,
		short RuleTypeId );

	/**
	 *	Read an array of the specific GenTrunc record instances identified by the duplicate key ToolSetIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ToolSetId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGenTrunc[] protreadRecByToolSetIdx( IGiKbPubAuthorization Authorization,
		short ToolSetId );

	/**
	 *	Read an array of the specific GenTrunc record instances identified by the duplicate key ScopeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ScopeDefId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGenTrunc[] protreadRecByScopeIdx( IGiKbPubAuthorization Authorization,
		Short ScopeDefId );

	/**
	 *	Read an array of the specific GenTrunc record instances identified by the duplicate key GenDefIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	GenDefId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGenTrunc[] protreadRecByGenDefIdx( IGiKbPubAuthorization Authorization,
		short GenDefId );

	/**
	 *	Read the specific GenTrunc record instance identified by the unique key AltIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	Name	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	ToolSetId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	ScopeDefId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	GenDefId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGenTrunc protreadRecByAltIdx( IGiKbPubAuthorization Authorization,
		String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId );

	/**
	 *	Read an array of the specific GenTrunc record instances identified by the duplicate key GelExecIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	GelExecutableTenantId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableGelCacheId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGenTrunc[] protreadRecByGelExecIdx( IGiKbPubAuthorization Authorization,
		Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId );

	/**
	 *	Read an array of the specific GenTrunc record instances identified by the duplicate key ProbeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ProbeTenantId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	ProbeCartridgeId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	ProbeGenItemId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGenTrunc[] protreadRecByProbeIdx( IGiKbPubAuthorization Authorization,
		Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId );

	/**
	 *	Read an array of the specific GenTrunc record instances identified by the duplicate key BodyIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	BodyTenantId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	BodyGelCacheId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	BodyGelId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtGenTrunc[] protreadRecByBodyIdx( IGiKbPubAuthorization Authorization,
		Long BodyTenantId,
		Long BodyGelCacheId,
		Long BodyGelId );
}
