// Description: Java 25 Table Object interface for GiKb.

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

package server.markhome.giai.v1_1.gikb.gikbobj;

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
import server.markhome.giai.v1_1.gikb.gikb.*;
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;
import server.markhome.giai.v1_1.gikb.gikbprotobj.*;

public interface IGiKbGenTruncTableObj
{
	public IGiKbSchemaObj getSchema();
	public void setSchema( IGiKbSchemaObj value );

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
	 *	Instantiate a new GenTrunc instance.
	 *
	 *	@return	A new instance.
	 */
	IGiKbGenTruncObj newInstance();

	/**
	 *	Instantiate a new GenTrunc edition of the specified GenTrunc instance.
	 *
	 *	@return	A new edition.
	 */
	IGiKbGenTruncEditObj newEditInstance( IGiKbGenTruncObj orig );

	/**
	 *	Internal use only.
	 */
	IGiKbGenTruncObj realiseGenTrunc( IGiKbGenTruncObj Obj );

	/**
	 *	Internal use only.
	 */
	IGiKbGenTruncObj createGenTrunc( IGiKbGenTruncObj Obj );

	/**
	 *	Read a GenTrunc-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The GenTrunc-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbGenTruncObj readGenTrunc( IGiKbGenItemPKey pkey );

	/**
	 *	Read a GenTrunc-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The GenTrunc-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbGenTruncObj readGenTrunc( IGiKbGenItemPKey pkey,
		boolean forceRead );

	/**
	 *	Read a GenTrunc-derived instance by it's primary key.
	 *
	 *	@return	The GenTrunc-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbGenTruncObj readGenTrunc( long TenantId,
		long CartridgeId,
		long ItemId );

	/**
	 *	Read a GenTrunc-derived instance by it's primary key.
	 *
	 *	@return	The GenTrunc-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbGenTruncObj readGenTrunc( long TenantId,
		long CartridgeId,
		long ItemId,
		boolean forceRead );

	IGiKbGenTruncObj readCachedGenTrunc( IGiKbGenItemPKey pkey );

	public void reallyDeepDisposeGenTrunc( IGiKbGenTruncObj obj );

	void deepDisposeGenTrunc( IGiKbGenItemPKey pkey );

	/**
	 *	Internal use only.
	 */
	IGiKbGenTruncObj lockGenTrunc( IGiKbGenItemPKey pkey );

	/**
	 *	Return a sorted list of all the GenTrunc-derived instances in the database.
	 *
	 *	@return	List of IGiKbGenTruncObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbGenTruncObj> readAllGenTrunc();

	/**
	 *	Return a sorted map of all the GenTrunc-derived instances in the database.
	 *
	 *	@return	List of IGiKbGenTruncObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbGenTruncObj> readAllGenTrunc( boolean forceRead );

	List<IGiKbGenTruncObj> readCachedAllGenTrunc();

	/**
	 *	Get the GiKbGenItemObj instance for the primary key attributes.
	 *
	 *	@param	TenantId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	ItemId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@return	GiKbGenItemObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbGenTruncObj readGenTruncByItemIdIdx( long TenantId,
		long CartridgeId,
		long ItemId );

	/**
	 *	Get the GiKbGenItemObj instance for the primary key attributes.
	 *
	 *	@param	TenantId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	ItemId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@return	GiKbGenItemObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbGenTruncObj readGenTruncByItemIdIdx( long TenantId,
		long CartridgeId,
		long ItemId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbGenItemObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGenTruncObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGenTruncObj> readGenTruncByTenantIdx( long TenantId );

	/**
	 *	Get the map of GiKbGenTruncObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGenTruncObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGenTruncObj> readGenTruncByTenantIdx( long TenantId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbGenItemObj instances sorted by their primary keys for the duplicate CartIdx key.
	 *
	 *	@param	TenantId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGenTruncObj cached instances sorted by their primary keys for the duplicate CartIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGenTruncObj> readGenTruncByCartIdx( long TenantId,
		long CartridgeId );

	/**
	 *	Get the map of GiKbGenTruncObj instances sorted by their primary keys for the duplicate CartIdx key.
	 *
	 *	@param	TenantId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGenTruncObj cached instances sorted by their primary keys for the duplicate CartIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGenTruncObj> readGenTruncByCartIdx( long TenantId,
		long CartridgeId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbGenItemObj instances sorted by their primary keys for the duplicate RuleTypeIdx key.
	 *
	 *	@param	RuleTypeId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGenTruncObj cached instances sorted by their primary keys for the duplicate RuleTypeIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGenTruncObj> readGenTruncByRuleTypeIdx( short RuleTypeId );

	/**
	 *	Get the map of GiKbGenTruncObj instances sorted by their primary keys for the duplicate RuleTypeIdx key.
	 *
	 *	@param	RuleTypeId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGenTruncObj cached instances sorted by their primary keys for the duplicate RuleTypeIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGenTruncObj> readGenTruncByRuleTypeIdx( short RuleTypeId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbGenItemObj instances sorted by their primary keys for the duplicate ToolSetIdx key.
	 *
	 *	@param	ToolSetId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGenTruncObj cached instances sorted by their primary keys for the duplicate ToolSetIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGenTruncObj> readGenTruncByToolSetIdx( short ToolSetId );

	/**
	 *	Get the map of GiKbGenTruncObj instances sorted by their primary keys for the duplicate ToolSetIdx key.
	 *
	 *	@param	ToolSetId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGenTruncObj cached instances sorted by their primary keys for the duplicate ToolSetIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGenTruncObj> readGenTruncByToolSetIdx( short ToolSetId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbGenItemObj instances sorted by their primary keys for the duplicate ScopeIdx key.
	 *
	 *	@param	ScopeDefId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGenTruncObj cached instances sorted by their primary keys for the duplicate ScopeIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGenTruncObj> readGenTruncByScopeIdx( Short ScopeDefId );

	/**
	 *	Get the map of GiKbGenTruncObj instances sorted by their primary keys for the duplicate ScopeIdx key.
	 *
	 *	@param	ScopeDefId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGenTruncObj cached instances sorted by their primary keys for the duplicate ScopeIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGenTruncObj> readGenTruncByScopeIdx( Short ScopeDefId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbGenItemObj instances sorted by their primary keys for the duplicate GenDefIdx key.
	 *
	 *	@param	GenDefId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGenTruncObj cached instances sorted by their primary keys for the duplicate GenDefIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGenTruncObj> readGenTruncByGenDefIdx( short GenDefId );

	/**
	 *	Get the map of GiKbGenTruncObj instances sorted by their primary keys for the duplicate GenDefIdx key.
	 *
	 *	@param	GenDefId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGenTruncObj cached instances sorted by their primary keys for the duplicate GenDefIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGenTruncObj> readGenTruncByGenDefIdx( short GenDefId,
		boolean forceRead );

	/**
	 *	Get the GiKbGenItemObj instance for the unique AltIdx key.
	 *
	 *	@param	Name	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	ToolSetId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	ScopeDefId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	GenDefId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@return	GiKbGenItemObj cached instance for the unique AltIdx key, or
	 *		null if no such instance exists.
	 */
	IGiKbGenTruncObj readGenTruncByAltIdx( String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId );

	/**
	 *	Get the GiKbGenItemObj instance for the unique AltIdx key.
	 *
	 *	@param	Name	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	ToolSetId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	ScopeDefId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	GenDefId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@return	GiKbGenItemObj refreshed instance for the unique AltIdx key, or
	 *		null if no such instance exists.
	 */
	IGiKbGenTruncObj readGenTruncByAltIdx( String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbGenItemObj instances sorted by their primary keys for the duplicate GelExecIdx key.
	 *
	 *	@param	GelExecutableTenantId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableGelCacheId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGenTruncObj cached instances sorted by their primary keys for the duplicate GelExecIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGenTruncObj> readGenTruncByGelExecIdx( Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId );

	/**
	 *	Get the map of GiKbGenTruncObj instances sorted by their primary keys for the duplicate GelExecIdx key.
	 *
	 *	@param	GelExecutableTenantId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableGelCacheId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGenTruncObj cached instances sorted by their primary keys for the duplicate GelExecIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGenTruncObj> readGenTruncByGelExecIdx( Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbGenItemObj instances sorted by their primary keys for the duplicate ProbeIdx key.
	 *
	 *	@param	ProbeTenantId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	ProbeCartridgeId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	ProbeGenItemId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGenTruncObj cached instances sorted by their primary keys for the duplicate ProbeIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGenTruncObj> readGenTruncByProbeIdx( Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId );

	/**
	 *	Get the map of GiKbGenTruncObj instances sorted by their primary keys for the duplicate ProbeIdx key.
	 *
	 *	@param	ProbeTenantId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	ProbeCartridgeId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	ProbeGenItemId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGenTruncObj cached instances sorted by their primary keys for the duplicate ProbeIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGenTruncObj> readGenTruncByProbeIdx( Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbGenRuleObj instances sorted by their primary keys for the duplicate BodyIdx key.
	 *
	 *	@param	BodyTenantId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	BodyGelCacheId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	BodyGelId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGenTruncObj cached instances sorted by their primary keys for the duplicate BodyIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGenTruncObj> readGenTruncByBodyIdx( Long BodyTenantId,
		Long BodyGelCacheId,
		Long BodyGelId );

	/**
	 *	Get the map of GiKbGenTruncObj instances sorted by their primary keys for the duplicate BodyIdx key.
	 *
	 *	@param	BodyTenantId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	BodyGelCacheId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	BodyGelId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGenTruncObj cached instances sorted by their primary keys for the duplicate BodyIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGenTruncObj> readGenTruncByBodyIdx( Long BodyTenantId,
		Long BodyGelCacheId,
		Long BodyGelId,
		boolean forceRead );

	IGiKbGenTruncObj readCachedGenTruncByItemIdIdx( long TenantId,
		long CartridgeId,
		long ItemId );

	List<IGiKbGenTruncObj> readCachedGenTruncByTenantIdx( long TenantId );

	List<IGiKbGenTruncObj> readCachedGenTruncByCartIdx( long TenantId,
		long CartridgeId );

	List<IGiKbGenTruncObj> readCachedGenTruncByRuleTypeIdx( short RuleTypeId );

	List<IGiKbGenTruncObj> readCachedGenTruncByToolSetIdx( short ToolSetId );

	List<IGiKbGenTruncObj> readCachedGenTruncByScopeIdx( Short ScopeDefId );

	List<IGiKbGenTruncObj> readCachedGenTruncByGenDefIdx( short GenDefId );

	IGiKbGenTruncObj readCachedGenTruncByAltIdx( String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId );

	List<IGiKbGenTruncObj> readCachedGenTruncByGelExecIdx( Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId );

	List<IGiKbGenTruncObj> readCachedGenTruncByProbeIdx( Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId );

	List<IGiKbGenTruncObj> readCachedGenTruncByBodyIdx( Long BodyTenantId,
		Long BodyGelCacheId,
		Long BodyGelId );

	void deepDisposeGenTruncByItemIdIdx( long TenantId,
		long CartridgeId,
		long ItemId );

	void deepDisposeGenTruncByTenantIdx( long TenantId );

	void deepDisposeGenTruncByCartIdx( long TenantId,
		long CartridgeId );

	void deepDisposeGenTruncByRuleTypeIdx( short RuleTypeId );

	void deepDisposeGenTruncByToolSetIdx( short ToolSetId );

	void deepDisposeGenTruncByScopeIdx( Short ScopeDefId );

	void deepDisposeGenTruncByGenDefIdx( short GenDefId );

	void deepDisposeGenTruncByAltIdx( String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId );

	void deepDisposeGenTruncByGelExecIdx( Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId );

	void deepDisposeGenTruncByProbeIdx( Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId );

	void deepDisposeGenTruncByBodyIdx( Long BodyTenantId,
		Long BodyGelCacheId,
		Long BodyGelId );

	/**
	 *	Internal use only.
	 */
	IGiKbGenTruncObj updateGenTrunc( IGiKbGenTruncObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteGenTrunc( IGiKbGenTruncObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	ItemId	The GenTrunc key attribute of the instance generating the id.
	 */
	void deleteGenTruncByItemIdIdx( long TenantId,
		long CartridgeId,
		long ItemId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GenTrunc key attribute of the instance generating the id.
	 */
	void deleteGenTruncByTenantIdx( long TenantId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenTrunc key attribute of the instance generating the id.
	 */
	void deleteGenTruncByCartIdx( long TenantId,
		long CartridgeId );

	/**
	 *	Internal use only.
	 *
	 *	@param	RuleTypeId	The GenTrunc key attribute of the instance generating the id.
	 */
	void deleteGenTruncByRuleTypeIdx( short RuleTypeId );

	/**
	 *	Internal use only.
	 *
	 *	@param	ToolSetId	The GenTrunc key attribute of the instance generating the id.
	 */
	void deleteGenTruncByToolSetIdx( short ToolSetId );

	/**
	 *	Internal use only.
	 *
	 *	@param	ScopeDefId	The GenTrunc key attribute of the instance generating the id.
	 */
	void deleteGenTruncByScopeIdx( Short ScopeDefId );

	/**
	 *	Internal use only.
	 *
	 *	@param	GenDefId	The GenTrunc key attribute of the instance generating the id.
	 */
	void deleteGenTruncByGenDefIdx( short GenDefId );

	/**
	 *	Internal use only.
	 *
	 *	@param	Name	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	ToolSetId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	ScopeDefId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	GenDefId	The GenTrunc key attribute of the instance generating the id.
	 */
	void deleteGenTruncByAltIdx( String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId );

	/**
	 *	Internal use only.
	 *
	 *	@param	GelExecutableTenantId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableGelCacheId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableId	The GenTrunc key attribute of the instance generating the id.
	 */
	void deleteGenTruncByGelExecIdx( Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId );

	/**
	 *	Internal use only.
	 *
	 *	@param	ProbeTenantId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	ProbeCartridgeId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	ProbeGenItemId	The GenTrunc key attribute of the instance generating the id.
	 */
	void deleteGenTruncByProbeIdx( Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId );

	/**
	 *	Internal use only.
	 *
	 *	@param	BodyTenantId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	BodyGelCacheId	The GenTrunc key attribute of the instance generating the id.
	 *
	 *	@param	BodyGelId	The GenTrunc key attribute of the instance generating the id.
	 */
	void deleteGenTruncByBodyIdx( Long BodyTenantId,
		Long BodyGelCacheId,
		Long BodyGelId );
}
