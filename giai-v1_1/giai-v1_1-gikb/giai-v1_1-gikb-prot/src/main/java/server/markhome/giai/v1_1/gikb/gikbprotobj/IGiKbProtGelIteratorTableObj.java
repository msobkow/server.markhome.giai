// Description: Java 25 Protected Table Object interface for GiKbProt.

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

package server.markhome.giai.v1_1.gikb.gikbprotobj;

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
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;

public interface IGiKbProtGelIteratorTableObj
{
	public IGiKbProtSchemaObj getSchema();
	public void setSchema( IGiKbProtSchemaObj value );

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
	 *	Instantiate a new GelIterator instance.
	 *
	 *	@return	A new instance.
	 */
	IGiKbProtGelIteratorObj newInstance();

	/**
	 *	Instantiate a new GelIterator edition of the specified GelIterator instance.
	 *
	 *	@return	A new edition.
	 */
	IGiKbProtGelIteratorEditObj newEditInstance( IGiKbProtGelIteratorObj orig );

	/**
	 *	Internal use only.
	 */
	IGiKbProtGelIteratorObj realiseGelIterator( IGiKbProtGelIteratorObj Obj );

	/**
	 *	Internal use only.
	 */
	IGiKbProtGelIteratorObj createGelIterator( IGiKbProtGelIteratorObj Obj );

	/**
	 *	Read a GelIterator-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The GelIterator-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbProtGelIteratorObj readGelIterator( IGiKbProtGelIteratorPKey pkey );

	/**
	 *	Read a GelIterator-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The GelIterator-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbProtGelIteratorObj readGelIterator( IGiKbProtGelIteratorPKey pkey,
		boolean forceRead );

	/**
	 *	Read a GelIterator-derived instance by it's primary key.
	 *
	 *	@return	The GelIterator-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbProtGelIteratorObj readGelIterator( long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Read a GelIterator-derived instance by it's primary key.
	 *
	 *	@return	The GelIterator-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbProtGelIteratorObj readGelIterator( long TenantId,
		long GelCacheId,
		long GelInstId,
		boolean forceRead );

	IGiKbProtGelIteratorObj readCachedGelIterator( IGiKbProtGelIteratorPKey pkey );

	public void reallyDeepDisposeGelIterator( IGiKbProtGelIteratorObj obj );

	void deepDisposeGelIterator( IGiKbProtGelIteratorPKey pkey );

	/**
	 *	Internal use only.
	 */
	IGiKbProtGelIteratorObj lockGelIterator( IGiKbProtGelIteratorPKey pkey );

	/**
	 *	Return a sorted list of all the GelIterator-derived instances in the database.
	 *
	 *	@return	List of IGiKbProtGelIteratorObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbProtGelIteratorObj> readAllGelIterator();

	/**
	 *	Return a sorted map of all the GelIterator-derived instances in the database.
	 *
	 *	@return	List of IGiKbProtGelIteratorObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbProtGelIteratorObj> readAllGelIterator( boolean forceRead );

	List<IGiKbProtGelIteratorObj> readCachedAllGelIterator();

	/**
	 *	Get the IGiKbProtGelInstructionObj instance for the primary key attributes.
	 *
	 *	@param	TenantId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@return	IGiKbProtGelInstructionObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbProtGelIteratorObj readGelIteratorByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Get the IGiKbProtGelInstructionObj instance for the primary key attributes.
	 *
	 *	@param	TenantId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@return	IGiKbProtGelInstructionObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbProtGelIteratorObj readGelIteratorByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId,
		boolean forceRead );

	/**
	 *	Get the map of IGiKbProtGelIteratorObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@return	List of IGiKbProtGelIteratorObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGelIteratorObj> readGelIteratorByTenantIdx( long TenantId );

	/**
	 *	Get the map of IGiKbProtGelIteratorObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@return	List of IGiKbProtGelIteratorObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGelIteratorObj> readGelIteratorByTenantIdx( long TenantId,
		boolean forceRead );

	/**
	 *	Get the map of IGiKbProtGelIteratorObj instances sorted by their primary keys for the duplicate GelCacheIdx key.
	 *
	 *	@param	TenantId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@return	List of IGiKbProtGelIteratorObj cached instances sorted by their primary keys for the duplicate GelCacheIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGelIteratorObj> readGelIteratorByGelCacheIdx( long TenantId,
		long GelCacheId );

	/**
	 *	Get the map of IGiKbProtGelIteratorObj instances sorted by their primary keys for the duplicate GelCacheIdx key.
	 *
	 *	@param	TenantId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@return	List of IGiKbProtGelIteratorObj cached instances sorted by their primary keys for the duplicate GelCacheIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGelIteratorObj> readGelIteratorByGelCacheIdx( long TenantId,
		long GelCacheId,
		boolean forceRead );

	/**
	 *	Get the map of IGiKbProtGelIteratorObj instances sorted by their primary keys for the duplicate ChainIdx key.
	 *
	 *	@param	ChainInstTenantId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@return	List of IGiKbProtGelIteratorObj cached instances sorted by their primary keys for the duplicate ChainIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGelIteratorObj> readGelIteratorByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	/**
	 *	Get the map of IGiKbProtGelIteratorObj instances sorted by their primary keys for the duplicate ChainIdx key.
	 *
	 *	@param	ChainInstTenantId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@return	List of IGiKbProtGelIteratorObj cached instances sorted by their primary keys for the duplicate ChainIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGelIteratorObj> readGelIteratorByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId,
		boolean forceRead );

	/**
	 *	Get the map of List<IGiKbProtGelIteratorObj> instances sorted by their primary keys for the duplicate BeforeIdx key.
	 *
	 *	@param	ExpandBefore	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtGelIteratorObj> cached instances sorted by their primary keys for the duplicate BeforeIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGelIteratorObj> readGelIteratorByBeforeIdx( String ExpandBefore );

	/**
	 *	Get the map of List<IGiKbProtGelIteratorObj> instances sorted by their primary keys for the duplicate BeforeIdx key.
	 *
	 *	@param	ExpandBefore	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtGelIteratorObj> cached instances sorted by their primary keys for the duplicate BeforeIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGelIteratorObj> readGelIteratorByBeforeIdx( String ExpandBefore,
		boolean forceRead );

	/**
	 *	Get the map of List<IGiKbProtGelIteratorObj> instances sorted by their primary keys for the duplicate FirstIdx key.
	 *
	 *	@param	ExpandFirst	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtGelIteratorObj> cached instances sorted by their primary keys for the duplicate FirstIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGelIteratorObj> readGelIteratorByFirstIdx( String ExpandFirst );

	/**
	 *	Get the map of List<IGiKbProtGelIteratorObj> instances sorted by their primary keys for the duplicate FirstIdx key.
	 *
	 *	@param	ExpandFirst	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtGelIteratorObj> cached instances sorted by their primary keys for the duplicate FirstIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGelIteratorObj> readGelIteratorByFirstIdx( String ExpandFirst,
		boolean forceRead );

	/**
	 *	Get the map of List<IGiKbProtGelIteratorObj> instances sorted by their primary keys for the duplicate EachIdx key.
	 *
	 *	@param	ExpandEach	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtGelIteratorObj> cached instances sorted by their primary keys for the duplicate EachIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGelIteratorObj> readGelIteratorByEachIdx( String ExpandEach );

	/**
	 *	Get the map of List<IGiKbProtGelIteratorObj> instances sorted by their primary keys for the duplicate EachIdx key.
	 *
	 *	@param	ExpandEach	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtGelIteratorObj> cached instances sorted by their primary keys for the duplicate EachIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGelIteratorObj> readGelIteratorByEachIdx( String ExpandEach,
		boolean forceRead );

	/**
	 *	Get the map of List<IGiKbProtGelIteratorObj> instances sorted by their primary keys for the duplicate LastIdx key.
	 *
	 *	@param	ExpandLast	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtGelIteratorObj> cached instances sorted by their primary keys for the duplicate LastIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGelIteratorObj> readGelIteratorByLastIdx( String ExpandLast );

	/**
	 *	Get the map of List<IGiKbProtGelIteratorObj> instances sorted by their primary keys for the duplicate LastIdx key.
	 *
	 *	@param	ExpandLast	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtGelIteratorObj> cached instances sorted by their primary keys for the duplicate LastIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGelIteratorObj> readGelIteratorByLastIdx( String ExpandLast,
		boolean forceRead );

	/**
	 *	Get the map of List<IGiKbProtGelIteratorObj> instances sorted by their primary keys for the duplicate LoneIdx key.
	 *
	 *	@param	ExpandLone	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtGelIteratorObj> cached instances sorted by their primary keys for the duplicate LoneIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGelIteratorObj> readGelIteratorByLoneIdx( String ExpandLone );

	/**
	 *	Get the map of List<IGiKbProtGelIteratorObj> instances sorted by their primary keys for the duplicate LoneIdx key.
	 *
	 *	@param	ExpandLone	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtGelIteratorObj> cached instances sorted by their primary keys for the duplicate LoneIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGelIteratorObj> readGelIteratorByLoneIdx( String ExpandLone,
		boolean forceRead );

	/**
	 *	Get the map of List<IGiKbProtGelIteratorObj> instances sorted by their primary keys for the duplicate EmptyIdx key.
	 *
	 *	@param	ExpandEmpty	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtGelIteratorObj> cached instances sorted by their primary keys for the duplicate EmptyIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGelIteratorObj> readGelIteratorByEmptyIdx( String ExpandEmpty );

	/**
	 *	Get the map of List<IGiKbProtGelIteratorObj> instances sorted by their primary keys for the duplicate EmptyIdx key.
	 *
	 *	@param	ExpandEmpty	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtGelIteratorObj> cached instances sorted by their primary keys for the duplicate EmptyIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGelIteratorObj> readGelIteratorByEmptyIdx( String ExpandEmpty,
		boolean forceRead );

	IGiKbProtGelInstructionObj readCachedGelIteratorByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	List<List<IGiKbProtGelInstructionObj>> readCachedGelIteratorByTenantIdx( long TenantId );

	List<List<IGiKbProtGelInstructionObj>> readCachedGelIteratorByGelCacheIdx( long TenantId,
		long GelCacheId );

	List<List<IGiKbProtGelInstructionObj>> readCachedGelIteratorByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	List<List<IGiKbProtGelIteratorObj>> readCachedGelIteratorByBeforeIdx( String ExpandBefore );

	List<List<IGiKbProtGelIteratorObj>> readCachedGelIteratorByFirstIdx( String ExpandFirst );

	List<List<IGiKbProtGelIteratorObj>> readCachedGelIteratorByEachIdx( String ExpandEach );

	List<List<IGiKbProtGelIteratorObj>> readCachedGelIteratorByLastIdx( String ExpandLast );

	List<List<IGiKbProtGelIteratorObj>> readCachedGelIteratorByLoneIdx( String ExpandLone );

	List<List<IGiKbProtGelIteratorObj>> readCachedGelIteratorByEmptyIdx( String ExpandEmpty );

	void deepDisposeGelIteratorByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	void deepDisposeGelIteratorByTenantIdx( long TenantId );

	void deepDisposeGelIteratorByGelCacheIdx( long TenantId,
		long GelCacheId );

	void deepDisposeGelIteratorByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	void deepDisposeGelIteratorByBeforeIdx( String ExpandBefore );

	void deepDisposeGelIteratorByFirstIdx( String ExpandFirst );

	void deepDisposeGelIteratorByEachIdx( String ExpandEach );

	void deepDisposeGelIteratorByLastIdx( String ExpandLast );

	void deepDisposeGelIteratorByLoneIdx( String ExpandLone );

	void deepDisposeGelIteratorByEmptyIdx( String ExpandEmpty );

	/**
	 *	Internal use only.
	 */
	IGiKbProtGelIteratorObj updateGelIterator( IGiKbProtGelIteratorObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteGelIterator( IGiKbProtGelIteratorObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelIterator key attribute of the instance generating the id.
	 */
	void deleteGelIteratorByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GelIterator key attribute of the instance generating the id.
	 */
	void deleteGelIteratorByTenantIdx( long TenantId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelIterator key attribute of the instance generating the id.
	 */
	void deleteGelIteratorByGelCacheIdx( long TenantId,
		long GelCacheId );

	/**
	 *	Internal use only.
	 *
	 *	@param	ChainInstTenantId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelIterator key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelIterator key attribute of the instance generating the id.
	 */
	void deleteGelIteratorByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	/**
	 *	Internal use only.
	 *
	 *	@param	ExpandBefore	The GelIterator key attribute of the instance generating the id.
	 */
	void deleteGelIteratorByBeforeIdx( String ExpandBefore );

	/**
	 *	Internal use only.
	 *
	 *	@param	ExpandFirst	The GelIterator key attribute of the instance generating the id.
	 */
	void deleteGelIteratorByFirstIdx( String ExpandFirst );

	/**
	 *	Internal use only.
	 *
	 *	@param	ExpandEach	The GelIterator key attribute of the instance generating the id.
	 */
	void deleteGelIteratorByEachIdx( String ExpandEach );

	/**
	 *	Internal use only.
	 *
	 *	@param	ExpandLast	The GelIterator key attribute of the instance generating the id.
	 */
	void deleteGelIteratorByLastIdx( String ExpandLast );

	/**
	 *	Internal use only.
	 *
	 *	@param	ExpandLone	The GelIterator key attribute of the instance generating the id.
	 */
	void deleteGelIteratorByLoneIdx( String ExpandLone );

	/**
	 *	Internal use only.
	 *
	 *	@param	ExpandEmpty	The GelIterator key attribute of the instance generating the id.
	 */
	void deleteGelIteratorByEmptyIdx( String ExpandEmpty );
}
