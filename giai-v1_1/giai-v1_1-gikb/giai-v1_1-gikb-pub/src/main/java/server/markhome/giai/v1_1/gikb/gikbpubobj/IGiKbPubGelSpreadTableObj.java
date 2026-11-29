// Description: Java 25 Public Table Object interface for GiKbPub.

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

public interface IGiKbPubGelSpreadTableObj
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
	 *	Instantiate a new GelSpread instance.
	 *
	 *	@return	A new instance.
	 */
	IGiKbPubGelSpreadObj newInstance();

	/**
	 *	Instantiate a new GelSpread edition of the specified GelSpread instance.
	 *
	 *	@return	A new edition.
	 */
	IGiKbPubGelSpreadEditObj newEditInstance( IGiKbPubGelSpreadObj orig );

	/**
	 *	Internal use only.
	 */
	IGiKbPubGelSpreadObj realiseGelSpread( IGiKbPubGelSpreadObj Obj );

	/**
	 *	Internal use only.
	 */
	IGiKbPubGelSpreadObj createGelSpread( IGiKbPubGelSpreadObj Obj );

	/**
	 *	Read a GelSpread-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The GelSpread-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbPubGelSpreadObj readGelSpread( IGiKbPubGelSpreadPKey pkey );

	/**
	 *	Read a GelSpread-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The GelSpread-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbPubGelSpreadObj readGelSpread( IGiKbPubGelSpreadPKey pkey,
		boolean forceRead );

	/**
	 *	Read a GelSpread-derived instance by it's primary key.
	 *
	 *	@return	The GelSpread-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbPubGelSpreadObj readGelSpread( long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Read a GelSpread-derived instance by it's primary key.
	 *
	 *	@return	The GelSpread-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbPubGelSpreadObj readGelSpread( long TenantId,
		long GelCacheId,
		long GelInstId,
		boolean forceRead );

	IGiKbPubGelSpreadObj readCachedGelSpread( IGiKbPubGelSpreadPKey pkey );

	public void reallyDeepDisposeGelSpread( IGiKbPubGelSpreadObj obj );

	void deepDisposeGelSpread( IGiKbPubGelSpreadPKey pkey );

	/**
	 *	Internal use only.
	 */
	IGiKbPubGelSpreadObj lockGelSpread( IGiKbPubGelSpreadPKey pkey );

	/**
	 *	Return a sorted list of all the GelSpread-derived instances in the database.
	 *
	 *	@return	List of IGiKbPubGelSpreadObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbPubGelSpreadObj> readAllGelSpread();

	/**
	 *	Return a sorted map of all the GelSpread-derived instances in the database.
	 *
	 *	@return	List of IGiKbPubGelSpreadObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbPubGelSpreadObj> readAllGelSpread( boolean forceRead );

	List<IGiKbPubGelSpreadObj> readCachedAllGelSpread();

	/**
	 *	Get the GiKbPubGelInstructionObj instance for the primary key attributes.
	 *
	 *	@param	TenantId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@return	GiKbPubGelInstructionObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbPubGelSpreadObj readGelSpreadByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Get the GiKbPubGelInstructionObj instance for the primary key attributes.
	 *
	 *	@param	TenantId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@return	GiKbPubGelInstructionObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbPubGelSpreadObj readGelSpreadByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbPubGelInstructionObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelSpreadObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelSpreadObj> readGelSpreadByTenantIdx( long TenantId );

	/**
	 *	Get the map of GiKbPubGelSpreadObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelSpreadObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelSpreadObj> readGelSpreadByTenantIdx( long TenantId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbPubGelInstructionObj instances sorted by their primary keys for the duplicate GelCacheIdx key.
	 *
	 *	@param	TenantId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelSpreadObj cached instances sorted by their primary keys for the duplicate GelCacheIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelSpreadObj> readGelSpreadByGelCacheIdx( long TenantId,
		long GelCacheId );

	/**
	 *	Get the map of GiKbPubGelSpreadObj instances sorted by their primary keys for the duplicate GelCacheIdx key.
	 *
	 *	@param	TenantId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelSpreadObj cached instances sorted by their primary keys for the duplicate GelCacheIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelSpreadObj> readGelSpreadByGelCacheIdx( long TenantId,
		long GelCacheId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbPubGelInstructionObj instances sorted by their primary keys for the duplicate ChainIdx key.
	 *
	 *	@param	ChainInstTenantId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelSpreadObj cached instances sorted by their primary keys for the duplicate ChainIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelSpreadObj> readGelSpreadByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	/**
	 *	Get the map of GiKbPubGelSpreadObj instances sorted by their primary keys for the duplicate ChainIdx key.
	 *
	 *	@param	ChainInstTenantId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelSpreadObj cached instances sorted by their primary keys for the duplicate ChainIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelSpreadObj> readGelSpreadByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbPubGelSpreadObj instances sorted by their primary keys for the duplicate BetweenIdx key.
	 *
	 *	@param	ExpandBetween	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelSpreadObj cached instances sorted by their primary keys for the duplicate BetweenIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelSpreadObj> readGelSpreadByBetweenIdx( String ExpandBetween );

	/**
	 *	Get the map of GiKbPubGelSpreadObj instances sorted by their primary keys for the duplicate BetweenIdx key.
	 *
	 *	@param	ExpandBetween	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelSpreadObj cached instances sorted by their primary keys for the duplicate BetweenIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelSpreadObj> readGelSpreadByBetweenIdx( String ExpandBetween,
		boolean forceRead );

	/**
	 *	Get the map of GiKbPubGelSpreadObj instances sorted by their primary keys for the duplicate BeforeIdx key.
	 *
	 *	@param	ExpandBefore	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelSpreadObj cached instances sorted by their primary keys for the duplicate BeforeIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelSpreadObj> readGelSpreadByBeforeIdx( String ExpandBefore );

	/**
	 *	Get the map of GiKbPubGelSpreadObj instances sorted by their primary keys for the duplicate BeforeIdx key.
	 *
	 *	@param	ExpandBefore	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelSpreadObj cached instances sorted by their primary keys for the duplicate BeforeIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelSpreadObj> readGelSpreadByBeforeIdx( String ExpandBefore,
		boolean forceRead );

	/**
	 *	Get the map of GiKbPubGelSpreadObj instances sorted by their primary keys for the duplicate FirstIdx key.
	 *
	 *	@param	ExpandFirst	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelSpreadObj cached instances sorted by their primary keys for the duplicate FirstIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelSpreadObj> readGelSpreadByFirstIdx( String ExpandFirst );

	/**
	 *	Get the map of GiKbPubGelSpreadObj instances sorted by their primary keys for the duplicate FirstIdx key.
	 *
	 *	@param	ExpandFirst	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelSpreadObj cached instances sorted by their primary keys for the duplicate FirstIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelSpreadObj> readGelSpreadByFirstIdx( String ExpandFirst,
		boolean forceRead );

	/**
	 *	Get the map of GiKbPubGelSpreadObj instances sorted by their primary keys for the duplicate EachIdx key.
	 *
	 *	@param	ExpandEach	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelSpreadObj cached instances sorted by their primary keys for the duplicate EachIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelSpreadObj> readGelSpreadByEachIdx( String ExpandEach );

	/**
	 *	Get the map of GiKbPubGelSpreadObj instances sorted by their primary keys for the duplicate EachIdx key.
	 *
	 *	@param	ExpandEach	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelSpreadObj cached instances sorted by their primary keys for the duplicate EachIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelSpreadObj> readGelSpreadByEachIdx( String ExpandEach,
		boolean forceRead );

	/**
	 *	Get the map of GiKbPubGelSpreadObj instances sorted by their primary keys for the duplicate LastIdx key.
	 *
	 *	@param	ExpandLast	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelSpreadObj cached instances sorted by their primary keys for the duplicate LastIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelSpreadObj> readGelSpreadByLastIdx( String ExpandLast );

	/**
	 *	Get the map of GiKbPubGelSpreadObj instances sorted by their primary keys for the duplicate LastIdx key.
	 *
	 *	@param	ExpandLast	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelSpreadObj cached instances sorted by their primary keys for the duplicate LastIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelSpreadObj> readGelSpreadByLastIdx( String ExpandLast,
		boolean forceRead );

	/**
	 *	Get the map of GiKbPubGelSpreadObj instances sorted by their primary keys for the duplicate LoneIdx key.
	 *
	 *	@param	ExpandLone	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelSpreadObj cached instances sorted by their primary keys for the duplicate LoneIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelSpreadObj> readGelSpreadByLoneIdx( String ExpandLone );

	/**
	 *	Get the map of GiKbPubGelSpreadObj instances sorted by their primary keys for the duplicate LoneIdx key.
	 *
	 *	@param	ExpandLone	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelSpreadObj cached instances sorted by their primary keys for the duplicate LoneIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelSpreadObj> readGelSpreadByLoneIdx( String ExpandLone,
		boolean forceRead );

	/**
	 *	Get the map of GiKbPubGelSpreadObj instances sorted by their primary keys for the duplicate EmptyIdx key.
	 *
	 *	@param	ExpandEmpty	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelSpreadObj cached instances sorted by their primary keys for the duplicate EmptyIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelSpreadObj> readGelSpreadByEmptyIdx( String ExpandEmpty );

	/**
	 *	Get the map of GiKbPubGelSpreadObj instances sorted by their primary keys for the duplicate EmptyIdx key.
	 *
	 *	@param	ExpandEmpty	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubGelSpreadObj cached instances sorted by their primary keys for the duplicate EmptyIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubGelSpreadObj> readGelSpreadByEmptyIdx( String ExpandEmpty,
		boolean forceRead );

	IGiKbPubGelSpreadObj readCachedGelSpreadByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	List<IGiKbPubGelSpreadObj> readCachedGelSpreadByTenantIdx( long TenantId );

	List<IGiKbPubGelSpreadObj> readCachedGelSpreadByGelCacheIdx( long TenantId,
		long GelCacheId );

	List<IGiKbPubGelSpreadObj> readCachedGelSpreadByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	List<IGiKbPubGelSpreadObj> readCachedGelSpreadByBetweenIdx( String ExpandBetween );

	List<IGiKbPubGelSpreadObj> readCachedGelSpreadByBeforeIdx( String ExpandBefore );

	List<IGiKbPubGelSpreadObj> readCachedGelSpreadByFirstIdx( String ExpandFirst );

	List<IGiKbPubGelSpreadObj> readCachedGelSpreadByEachIdx( String ExpandEach );

	List<IGiKbPubGelSpreadObj> readCachedGelSpreadByLastIdx( String ExpandLast );

	List<IGiKbPubGelSpreadObj> readCachedGelSpreadByLoneIdx( String ExpandLone );

	List<IGiKbPubGelSpreadObj> readCachedGelSpreadByEmptyIdx( String ExpandEmpty );

	void deepDisposeGelSpreadByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	void deepDisposeGelSpreadByTenantIdx( long TenantId );

	void deepDisposeGelSpreadByGelCacheIdx( long TenantId,
		long GelCacheId );

	void deepDisposeGelSpreadByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	void deepDisposeGelSpreadByBetweenIdx( String ExpandBetween );

	void deepDisposeGelSpreadByBeforeIdx( String ExpandBefore );

	void deepDisposeGelSpreadByFirstIdx( String ExpandFirst );

	void deepDisposeGelSpreadByEachIdx( String ExpandEach );

	void deepDisposeGelSpreadByLastIdx( String ExpandLast );

	void deepDisposeGelSpreadByLoneIdx( String ExpandLone );

	void deepDisposeGelSpreadByEmptyIdx( String ExpandEmpty );

	/**
	 *	Internal use only.
	 */
	IGiKbPubGelSpreadObj updateGelSpread( IGiKbPubGelSpreadObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteGelSpread( IGiKbPubGelSpreadObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelSpread key attribute of the instance generating the id.
	 */
	void deleteGelSpreadByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GelSpread key attribute of the instance generating the id.
	 */
	void deleteGelSpreadByTenantIdx( long TenantId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelSpread key attribute of the instance generating the id.
	 */
	void deleteGelSpreadByGelCacheIdx( long TenantId,
		long GelCacheId );

	/**
	 *	Internal use only.
	 *
	 *	@param	ChainInstTenantId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelSpread key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelSpread key attribute of the instance generating the id.
	 */
	void deleteGelSpreadByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	/**
	 *	Internal use only.
	 *
	 *	@param	ExpandBetween	The GelSpread key attribute of the instance generating the id.
	 */
	void deleteGelSpreadByBetweenIdx( String ExpandBetween );

	/**
	 *	Internal use only.
	 *
	 *	@param	ExpandBefore	The GelSpread key attribute of the instance generating the id.
	 */
	void deleteGelSpreadByBeforeIdx( String ExpandBefore );

	/**
	 *	Internal use only.
	 *
	 *	@param	ExpandFirst	The GelSpread key attribute of the instance generating the id.
	 */
	void deleteGelSpreadByFirstIdx( String ExpandFirst );

	/**
	 *	Internal use only.
	 *
	 *	@param	ExpandEach	The GelSpread key attribute of the instance generating the id.
	 */
	void deleteGelSpreadByEachIdx( String ExpandEach );

	/**
	 *	Internal use only.
	 *
	 *	@param	ExpandLast	The GelSpread key attribute of the instance generating the id.
	 */
	void deleteGelSpreadByLastIdx( String ExpandLast );

	/**
	 *	Internal use only.
	 *
	 *	@param	ExpandLone	The GelSpread key attribute of the instance generating the id.
	 */
	void deleteGelSpreadByLoneIdx( String ExpandLone );

	/**
	 *	Internal use only.
	 *
	 *	@param	ExpandEmpty	The GelSpread key attribute of the instance generating the id.
	 */
	void deleteGelSpreadByEmptyIdx( String ExpandEmpty );
}
