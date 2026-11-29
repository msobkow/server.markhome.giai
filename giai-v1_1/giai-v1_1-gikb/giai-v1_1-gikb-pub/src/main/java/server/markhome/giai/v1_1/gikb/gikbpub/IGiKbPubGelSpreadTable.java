
// Description: Java 25 public DbIO interface for GelSpread.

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
 *	GiKbPubGelSpreadTable public database interface for GelSpread has CodeVis Public, meaning that any user interface or referencing schema can access it.
 */
public interface IGiKbPubGelSpreadTable
{
	public static final String TABLE_NAME = "GelSpread";

	/**
	 *	Create the instance in the database, and update the specified record
	 *	with the assigned primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be created.
	 */
	public IGiKbPubGelSpread pubcreateGelSpread( IGiKbPubAuthorization Authorization,
		IGiKbPubGelSpread rec );


	/**
	 *	Update the instance in the database, and update the specified record
	 *	with any calculated changes imposed by the associated stored procedure.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be updated
	 */
	public IGiKbPubGelSpread pubupdateGelSpread( IGiKbPubAuthorization Authorization,
		IGiKbPubGelSpread rec );


	/**
	 *	Delete the instance from the database.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be deleted.
	 */
	public void pubdeleteGelSpread( IGiKbPubAuthorization Authorization,
		IGiKbPubGelSpread rec );
	/**
	 *	Delete the GelSpread instances identified by the key BetweenIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpandBetween	The GelSpread key attribute of the instance generating the id.
	 */
	public void pubdeleteGelSpreadByBetweenIdx( IGiKbPubAuthorization Authorization,
		String argExpandBetween );

	/**
	 *	Delete the GelSpread instances identified by the key BetweenIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void pubdeleteGelSpreadByBetweenIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGelSpreadByBetweenIdxKey argKey );
	/**
	 *	Delete the GelSpread instances identified by the key BeforeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpandBefore	The GelSpread key attribute of the instance generating the id.
	 */
	public void pubdeleteGelSpreadByBeforeIdx( IGiKbPubAuthorization Authorization,
		String argExpandBefore );

	/**
	 *	Delete the GelSpread instances identified by the key BeforeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void pubdeleteGelSpreadByBeforeIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGelSpreadByBeforeIdxKey argKey );
	/**
	 *	Delete the GelSpread instances identified by the key FirstIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpandFirst	The GelSpread key attribute of the instance generating the id.
	 */
	public void pubdeleteGelSpreadByFirstIdx( IGiKbPubAuthorization Authorization,
		String argExpandFirst );

	/**
	 *	Delete the GelSpread instances identified by the key FirstIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void pubdeleteGelSpreadByFirstIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGelSpreadByFirstIdxKey argKey );
	/**
	 *	Delete the GelSpread instances identified by the key EachIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpandEach	The GelSpread key attribute of the instance generating the id.
	 */
	public void pubdeleteGelSpreadByEachIdx( IGiKbPubAuthorization Authorization,
		String argExpandEach );

	/**
	 *	Delete the GelSpread instances identified by the key EachIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void pubdeleteGelSpreadByEachIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGelSpreadByEachIdxKey argKey );
	/**
	 *	Delete the GelSpread instances identified by the key LastIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpandLast	The GelSpread key attribute of the instance generating the id.
	 */
	public void pubdeleteGelSpreadByLastIdx( IGiKbPubAuthorization Authorization,
		String argExpandLast );

	/**
	 *	Delete the GelSpread instances identified by the key LastIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void pubdeleteGelSpreadByLastIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGelSpreadByLastIdxKey argKey );
	/**
	 *	Delete the GelSpread instances identified by the key LoneIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpandLone	The GelSpread key attribute of the instance generating the id.
	 */
	public void pubdeleteGelSpreadByLoneIdx( IGiKbPubAuthorization Authorization,
		String argExpandLone );

	/**
	 *	Delete the GelSpread instances identified by the key LoneIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void pubdeleteGelSpreadByLoneIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGelSpreadByLoneIdxKey argKey );
	/**
	 *	Delete the GelSpread instances identified by the key EmptyIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpandEmpty	The GelSpread key attribute of the instance generating the id.
	 */
	public void pubdeleteGelSpreadByEmptyIdx( IGiKbPubAuthorization Authorization,
		String argExpandEmpty );

	/**
	 *	Delete the GelSpread instances identified by the key EmptyIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void pubdeleteGelSpreadByEmptyIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGelSpreadByEmptyIdxKey argKey );
	/**
	 *	Delete the GelSpread instance identified by the primary key attributes.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelSpread key attribute of the instance generating the id.
	 */
	public void pubdeleteGelSpreadByPIdx( IGiKbPubAuthorization Authorization,
		long argTenantId,
		long argGelCacheId,
		long argGelInstId );
	/**
	 *	Delete the GelSpread instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The primary key identifying the instance to be deleted.
	 */
	public void pubdeleteGelSpreadByPIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGelInstructionPKey argKey );
	/**
	 *	Delete the GelSpread instances identified by the key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelSpread key attribute of the instance generating the id.
	 */
	public void pubdeleteGelSpreadByTenantIdx( IGiKbPubAuthorization Authorization,
		long argTenantId );

	/**
	 *	Delete the GelSpread instances identified by the key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void pubdeleteGelSpreadByTenantIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGelInstructionByTenantIdxKey argKey );
	/**
	 *	Delete the GelSpread instances identified by the key GelCacheIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelSpread key attribute of the instance generating the id.
	 */
	public void pubdeleteGelSpreadByGelCacheIdx( IGiKbPubAuthorization Authorization,
		long argTenantId,
		long argGelCacheId );

	/**
	 *	Delete the GelSpread instances identified by the key GelCacheIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void pubdeleteGelSpreadByGelCacheIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGelInstructionByGelCacheIdxKey argKey );
	/**
	 *	Delete the GelSpread instances identified by the key ChainIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ChainInstTenantId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelSpread key attribute of the instance generating the id.
	 */
	public void pubdeleteGelSpreadByChainIdx( IGiKbPubAuthorization Authorization,
		Long argChainInstTenantId,
		Long argChainInstGelCacheId,
		Long argChainInstGelInstId );

	/**
	 *	Delete the GelSpread instances identified by the key ChainIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void pubdeleteGelSpreadByChainIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubGelInstructionByChainIdxKey argKey );


	/**
	 *	Read the derived GelSpread record instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelSpread instance to be read.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbPubGelSpread pubreadDerived( IGiKbPubAuthorization Authorization,
		IGiKbPubGelSpreadPKey PKey );

	/**
	 *	Read the derived GelSpread record instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbPubGelSpread pubreadDerived( IGiKbPubAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Lock the derived GelSpread record instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelSpread instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbPubGelSpread publockDerived( IGiKbPubAuthorization Authorization,
		IGiKbPubGelSpreadPKey PKey );

	/**
	 *	Read all GelSpread instances.
	 *
	 *	@param	Authorization	The session authorization information.	
	 *
	 *	@return An array of derived record instances, potentially with 0 elements in the set.
	 */
	public IGiKbPubGelSpread[] pubreadPubAllDerived( IGiKbPubAuthorization Authorization );

	/**
	 *	Read the derived GelSpread record instance identified by the unique key PIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbPubGelSpread pubreadDerivedByPIdx( IGiKbPubAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Read an array of the derived GelSpread record instances identified by the duplicate key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbPubGelSpread[] pubreadDerivedByTenantIdx( IGiKbPubAuthorization Authorization,
		long TenantId );

	/**
	 *	Read an array of the derived GelSpread record instances identified by the duplicate key GelCacheIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbPubGelSpread[] pubreadDerivedByGelCacheIdx( IGiKbPubAuthorization Authorization,
		long TenantId,
		long GelCacheId );

	/**
	 *	Read an array of the derived GelSpread record instances identified by the duplicate key ChainIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ChainInstTenantId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbPubGelSpread[] pubreadDerivedByChainIdx( IGiKbPubAuthorization Authorization,
		Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	/**
	 *	Read an array of the derived GelSpread record instances identified by the duplicate key BetweenIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpandBetween	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbPubGelSpread[] pubreadDerivedByBetweenIdx( IGiKbPubAuthorization Authorization,
		String ExpandBetween );

	/**
	 *	Read an array of the derived GelSpread record instances identified by the duplicate key BeforeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpandBefore	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbPubGelSpread[] pubreadDerivedByBeforeIdx( IGiKbPubAuthorization Authorization,
		String ExpandBefore );

	/**
	 *	Read an array of the derived GelSpread record instances identified by the duplicate key FirstIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpandFirst	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbPubGelSpread[] pubreadDerivedByFirstIdx( IGiKbPubAuthorization Authorization,
		String ExpandFirst );

	/**
	 *	Read an array of the derived GelSpread record instances identified by the duplicate key EachIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpandEach	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbPubGelSpread[] pubreadDerivedByEachIdx( IGiKbPubAuthorization Authorization,
		String ExpandEach );

	/**
	 *	Read an array of the derived GelSpread record instances identified by the duplicate key LastIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpandLast	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbPubGelSpread[] pubreadDerivedByLastIdx( IGiKbPubAuthorization Authorization,
		String ExpandLast );

	/**
	 *	Read an array of the derived GelSpread record instances identified by the duplicate key LoneIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpandLone	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbPubGelSpread[] pubreadDerivedByLoneIdx( IGiKbPubAuthorization Authorization,
		String ExpandLone );

	/**
	 *	Read an array of the derived GelSpread record instances identified by the duplicate key EmptyIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpandEmpty	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbPubGelSpread[] pubreadDerivedByEmptyIdx( IGiKbPubAuthorization Authorization,
		String ExpandEmpty );

	/**
	 *	Read the specific GelSpread record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelSpread instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubGelSpread pubreadRec( IGiKbPubAuthorization Authorization,
		IGiKbPubGelSpreadPKey PKey );

	/**
	 *	Read the specific GelSpread record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelSpread instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubGelSpread pubreadRec( IGiKbPubAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Lock the specific GelSpread record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelSpread instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubGelSpread publockRec( IGiKbPubAuthorization Authorization,
		IGiKbPubGelSpreadPKey PKey );

	/**
	 *	Read all the specific GelSpread record instances.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@return All the specific GelSpread instances in the database accessible for the Authorization.
	 */
	public IGiKbPubGelSpread[] pubreadAllRec( IGiKbPubAuthorization Authorization );

	/**
	 *	Read the specific GelSpread record instance identified by the unique key PIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubGelSpread pubreadRecByPIdx( IGiKbPubAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Read an array of the specific GelSpread record instances identified by the duplicate key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubGelSpread[] pubreadRecByTenantIdx( IGiKbPubAuthorization Authorization,
		long TenantId );

	/**
	 *	Read an array of the specific GelSpread record instances identified by the duplicate key GelCacheIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubGelSpread[] pubreadRecByGelCacheIdx( IGiKbPubAuthorization Authorization,
		long TenantId,
		long GelCacheId );

	/**
	 *	Read an array of the specific GelSpread record instances identified by the duplicate key ChainIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ChainInstTenantId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubGelSpread[] pubreadRecByChainIdx( IGiKbPubAuthorization Authorization,
		Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	/**
	 *	Read an array of the specific GelSpread record instances identified by the duplicate key BetweenIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpandBetween	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubGelSpread[] pubreadRecByBetweenIdx( IGiKbPubAuthorization Authorization,
		String ExpandBetween );

	/**
	 *	Read an array of the specific GelSpread record instances identified by the duplicate key BeforeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpandBefore	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubGelSpread[] pubreadRecByBeforeIdx( IGiKbPubAuthorization Authorization,
		String ExpandBefore );

	/**
	 *	Read an array of the specific GelSpread record instances identified by the duplicate key FirstIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpandFirst	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubGelSpread[] pubreadRecByFirstIdx( IGiKbPubAuthorization Authorization,
		String ExpandFirst );

	/**
	 *	Read an array of the specific GelSpread record instances identified by the duplicate key EachIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpandEach	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubGelSpread[] pubreadRecByEachIdx( IGiKbPubAuthorization Authorization,
		String ExpandEach );

	/**
	 *	Read an array of the specific GelSpread record instances identified by the duplicate key LastIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpandLast	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubGelSpread[] pubreadRecByLastIdx( IGiKbPubAuthorization Authorization,
		String ExpandLast );

	/**
	 *	Read an array of the specific GelSpread record instances identified by the duplicate key LoneIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpandLone	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubGelSpread[] pubreadRecByLoneIdx( IGiKbPubAuthorization Authorization,
		String ExpandLone );

	/**
	 *	Read an array of the specific GelSpread record instances identified by the duplicate key EmptyIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpandEmpty	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubGelSpread[] pubreadRecByEmptyIdx( IGiKbPubAuthorization Authorization,
		String ExpandEmpty );
}
