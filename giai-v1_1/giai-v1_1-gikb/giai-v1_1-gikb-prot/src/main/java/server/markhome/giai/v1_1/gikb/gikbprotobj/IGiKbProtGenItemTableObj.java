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

public interface IGiKbProtGenItemTableObj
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
	 *	Instantiate a new GenItem instance.
	 *
	 *	@return	A new instance.
	 */
	IGiKbProtGenItemObj newInstance();

	/**
	 *	Instantiate a new GenItem edition of the specified GenItem instance.
	 *
	 *	@return	A new edition.
	 */
	IGiKbProtGenItemEditObj newEditInstance( IGiKbProtGenItemObj orig );

	/**
	 *	Construct an appropriate subclass instance based on the specified class code.
	 *
	 *	@param	backingClassCode	The backing store class code used to identify the proposed instance class.
	 *
	 *	@return	IGiKbProtGenItemEditObj instance, which may be a subclass of a GenItem instance.
	 */
	IGiKbProtGenItemObj constructByClassCode( int backingClassCode );

	/**
	 *	Internal use only.
	 */
	IGiKbProtGenItemObj realiseGenItem( IGiKbProtGenItemObj Obj );

	/**
	 *	Internal use only.
	 */
	IGiKbProtGenItemObj createGenItem( IGiKbProtGenItemObj Obj );

	/**
	 *	Read a GenItem-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The GenItem-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbProtGenItemObj readGenItem( IGiKbProtGenItemPKey pkey );

	/**
	 *	Read a GenItem-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The GenItem-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbProtGenItemObj readGenItem( IGiKbProtGenItemPKey pkey,
		boolean forceRead );

	/**
	 *	Read a GenItem-derived instance by it's primary key.
	 *
	 *	@return	The GenItem-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbProtGenItemObj readGenItem( long TenantId,
		long CartridgeId,
		long ItemId );

	/**
	 *	Read a GenItem-derived instance by it's primary key.
	 *
	 *	@return	The GenItem-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbProtGenItemObj readGenItem( long TenantId,
		long CartridgeId,
		long ItemId,
		boolean forceRead );

	IGiKbProtGenItemObj readCachedGenItem( IGiKbProtGenItemPKey pkey );

	public void reallyDeepDisposeGenItem( IGiKbProtGenItemObj obj );

	void deepDisposeGenItem( IGiKbProtGenItemPKey pkey );

	/**
	 *	Internal use only.
	 */
	IGiKbProtGenItemObj lockGenItem( IGiKbProtGenItemPKey pkey );

	/**
	 *	Return a sorted list of all the GenItem-derived instances in the database.
	 *
	 *	@return	List of IGiKbProtGenItemObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbProtGenItemObj> readAllGenItem();

	/**
	 *	Return a sorted map of all the GenItem-derived instances in the database.
	 *
	 *	@return	List of IGiKbProtGenItemObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbProtGenItemObj> readAllGenItem( boolean forceRead );

	List<IGiKbProtGenItemObj> readCachedAllGenItem();

	/**
	 *	Get the IGiKbProtGenItemObj instance for the primary key attributes.
	 *
	 *	@param	TenantId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	ItemId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@return	IGiKbProtGenItemObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbProtGenItemObj readGenItemByItemIdIdx( long TenantId,
		long CartridgeId,
		long ItemId );

	/**
	 *	Get the IGiKbProtGenItemObj instance for the primary key attributes.
	 *
	 *	@param	TenantId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	ItemId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@return	IGiKbProtGenItemObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbProtGenItemObj readGenItemByItemIdIdx( long TenantId,
		long CartridgeId,
		long ItemId,
		boolean forceRead );

	/**
	 *	Get the map of List<IGiKbProtGenItemObj> instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtGenItemObj> cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGenItemObj> readGenItemByTenantIdx( long TenantId );

	/**
	 *	Get the map of List<IGiKbProtGenItemObj> instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtGenItemObj> cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGenItemObj> readGenItemByTenantIdx( long TenantId,
		boolean forceRead );

	/**
	 *	Get the map of List<IGiKbProtGenItemObj> instances sorted by their primary keys for the duplicate CartIdx key.
	 *
	 *	@param	TenantId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtGenItemObj> cached instances sorted by their primary keys for the duplicate CartIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGenItemObj> readGenItemByCartIdx( long TenantId,
		long CartridgeId );

	/**
	 *	Get the map of List<IGiKbProtGenItemObj> instances sorted by their primary keys for the duplicate CartIdx key.
	 *
	 *	@param	TenantId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtGenItemObj> cached instances sorted by their primary keys for the duplicate CartIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGenItemObj> readGenItemByCartIdx( long TenantId,
		long CartridgeId,
		boolean forceRead );

	/**
	 *	Get the map of List<IGiKbProtGenItemObj> instances sorted by their primary keys for the duplicate RuleTypeIdx key.
	 *
	 *	@param	RuleTypeId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtGenItemObj> cached instances sorted by their primary keys for the duplicate RuleTypeIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGenItemObj> readGenItemByRuleTypeIdx( short RuleTypeId );

	/**
	 *	Get the map of List<IGiKbProtGenItemObj> instances sorted by their primary keys for the duplicate RuleTypeIdx key.
	 *
	 *	@param	RuleTypeId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtGenItemObj> cached instances sorted by their primary keys for the duplicate RuleTypeIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGenItemObj> readGenItemByRuleTypeIdx( short RuleTypeId,
		boolean forceRead );

	/**
	 *	Get the map of List<IGiKbProtGenItemObj> instances sorted by their primary keys for the duplicate ToolSetIdx key.
	 *
	 *	@param	ToolSetId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtGenItemObj> cached instances sorted by their primary keys for the duplicate ToolSetIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGenItemObj> readGenItemByToolSetIdx( short ToolSetId );

	/**
	 *	Get the map of List<IGiKbProtGenItemObj> instances sorted by their primary keys for the duplicate ToolSetIdx key.
	 *
	 *	@param	ToolSetId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtGenItemObj> cached instances sorted by their primary keys for the duplicate ToolSetIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGenItemObj> readGenItemByToolSetIdx( short ToolSetId,
		boolean forceRead );

	/**
	 *	Get the map of List<IGiKbProtGenItemObj> instances sorted by their primary keys for the duplicate ScopeIdx key.
	 *
	 *	@param	ScopeDefId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtGenItemObj> cached instances sorted by their primary keys for the duplicate ScopeIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGenItemObj> readGenItemByScopeIdx( Short ScopeDefId );

	/**
	 *	Get the map of List<IGiKbProtGenItemObj> instances sorted by their primary keys for the duplicate ScopeIdx key.
	 *
	 *	@param	ScopeDefId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtGenItemObj> cached instances sorted by their primary keys for the duplicate ScopeIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGenItemObj> readGenItemByScopeIdx( Short ScopeDefId,
		boolean forceRead );

	/**
	 *	Get the map of List<IGiKbProtGenItemObj> instances sorted by their primary keys for the duplicate GenDefIdx key.
	 *
	 *	@param	GenDefId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtGenItemObj> cached instances sorted by their primary keys for the duplicate GenDefIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGenItemObj> readGenItemByGenDefIdx( short GenDefId );

	/**
	 *	Get the map of List<IGiKbProtGenItemObj> instances sorted by their primary keys for the duplicate GenDefIdx key.
	 *
	 *	@param	GenDefId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtGenItemObj> cached instances sorted by their primary keys for the duplicate GenDefIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGenItemObj> readGenItemByGenDefIdx( short GenDefId,
		boolean forceRead );

	/**
	 *	Get the IGiKbProtGenItemObj instance for the unique AltIdx key.
	 *
	 *	@param	Name	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	ToolSetId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	ScopeDefId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	GenDefId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@return	IGiKbProtGenItemObj cached instance for the unique AltIdx key, or
	 *		null if no such instance exists.
	 */
	IGiKbProtGenItemObj readGenItemByAltIdx(String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId );

	/**
	 *	Get the IGiKbProtGenItemObj instance for the unique AltIdx key.
	 *
	 *	@param	Name	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	ToolSetId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	ScopeDefId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	GenDefId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@return	IGiKbProtGenItemObj refreshed instance for the unique AltIdx key, or
	 *		null if no such instance exists.
	 */
	IGiKbProtGenItemObj readGenItemByAltIdx(String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId,
		boolean forceRead );

	/**
	 *	Get the map of List<IGiKbProtGenItemObj> instances sorted by their primary keys for the duplicate GelExecIdx key.
	 *
	 *	@param	GelExecutableTenantId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableGelCacheId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtGenItemObj> cached instances sorted by their primary keys for the duplicate GelExecIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGenItemObj> readGenItemByGelExecIdx( Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId );

	/**
	 *	Get the map of List<IGiKbProtGenItemObj> instances sorted by their primary keys for the duplicate GelExecIdx key.
	 *
	 *	@param	GelExecutableTenantId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableGelCacheId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtGenItemObj> cached instances sorted by their primary keys for the duplicate GelExecIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGenItemObj> readGenItemByGelExecIdx( Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId,
		boolean forceRead );

	/**
	 *	Get the map of List<IGiKbProtGenItemObj> instances sorted by their primary keys for the duplicate ProbeIdx key.
	 *
	 *	@param	ProbeTenantId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	ProbeCartridgeId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	ProbeGenItemId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtGenItemObj> cached instances sorted by their primary keys for the duplicate ProbeIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGenItemObj> readGenItemByProbeIdx( Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId );

	/**
	 *	Get the map of List<IGiKbProtGenItemObj> instances sorted by their primary keys for the duplicate ProbeIdx key.
	 *
	 *	@param	ProbeTenantId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	ProbeCartridgeId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	ProbeGenItemId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtGenItemObj> cached instances sorted by their primary keys for the duplicate ProbeIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGenItemObj> readGenItemByProbeIdx( Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId,
		boolean forceRead );

	IGiKbProtGenItemObj readCachedGenItemByItemIdIdx( long TenantId,
		long CartridgeId,
		long ItemId );

	List<List<IGiKbProtGenItemObj>> readCachedGenItemByTenantIdx( long TenantId );

	List<List<IGiKbProtGenItemObj>> readCachedGenItemByCartIdx( long TenantId,
		long CartridgeId );

	List<List<IGiKbProtGenItemObj>> readCachedGenItemByRuleTypeIdx( short RuleTypeId );

	List<List<IGiKbProtGenItemObj>> readCachedGenItemByToolSetIdx( short ToolSetId );

	List<List<IGiKbProtGenItemObj>> readCachedGenItemByScopeIdx( Short ScopeDefId );

	List<List<IGiKbProtGenItemObj>> readCachedGenItemByGenDefIdx( short GenDefId );

	IGiKbProtGenItemObj readCachedGenItemByAltIdx( String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId );

	List<List<IGiKbProtGenItemObj>> readCachedGenItemByGelExecIdx( Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId );

	List<List<IGiKbProtGenItemObj>> readCachedGenItemByProbeIdx( Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId );

	void deepDisposeGenItemByItemIdIdx( long TenantId,
		long CartridgeId,
		long ItemId );

	void deepDisposeGenItemByTenantIdx( long TenantId );

	void deepDisposeGenItemByCartIdx( long TenantId,
		long CartridgeId );

	void deepDisposeGenItemByRuleTypeIdx( short RuleTypeId );

	void deepDisposeGenItemByToolSetIdx( short ToolSetId );

	void deepDisposeGenItemByScopeIdx( Short ScopeDefId );

	void deepDisposeGenItemByGenDefIdx( short GenDefId );

	void deepDisposeGenItemByAltIdx( String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId );

	void deepDisposeGenItemByGelExecIdx( Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId );

	void deepDisposeGenItemByProbeIdx( Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId );

	/**
	 *	Internal use only.
	 */
	IGiKbProtGenItemObj updateGenItem( IGiKbProtGenItemObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteGenItem( IGiKbProtGenItemObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	ItemId	The GenItem key attribute of the instance generating the id.
	 */
	void deleteGenItemByItemIdIdx( long TenantId,
		long CartridgeId,
		long ItemId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GenItem key attribute of the instance generating the id.
	 */
	void deleteGenItemByTenantIdx( long TenantId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenItem key attribute of the instance generating the id.
	 */
	void deleteGenItemByCartIdx( long TenantId,
		long CartridgeId );

	/**
	 *	Internal use only.
	 *
	 *	@param	RuleTypeId	The GenItem key attribute of the instance generating the id.
	 */
	void deleteGenItemByRuleTypeIdx( short RuleTypeId );

	/**
	 *	Internal use only.
	 *
	 *	@param	ToolSetId	The GenItem key attribute of the instance generating the id.
	 */
	void deleteGenItemByToolSetIdx( short ToolSetId );

	/**
	 *	Internal use only.
	 *
	 *	@param	ScopeDefId	The GenItem key attribute of the instance generating the id.
	 */
	void deleteGenItemByScopeIdx( Short ScopeDefId );

	/**
	 *	Internal use only.
	 *
	 *	@param	GenDefId	The GenItem key attribute of the instance generating the id.
	 */
	void deleteGenItemByGenDefIdx( short GenDefId );

	/**
	 *	Internal use only.
	 *
	 *	@param	Name	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	ToolSetId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	ScopeDefId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	GenDefId	The GenItem key attribute of the instance generating the id.
	 */
	void deleteGenItemByAltIdx(String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId );

	/**
	 *	Internal use only.
	 *
	 *	@param	GelExecutableTenantId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableGelCacheId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableId	The GenItem key attribute of the instance generating the id.
	 */
	void deleteGenItemByGelExecIdx( Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId );

	/**
	 *	Internal use only.
	 *
	 *	@param	ProbeTenantId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	ProbeCartridgeId	The GenItem key attribute of the instance generating the id.
	 *
	 *	@param	ProbeGenItemId	The GenItem key attribute of the instance generating the id.
	 */
	void deleteGenItemByProbeIdx( Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId );
}
