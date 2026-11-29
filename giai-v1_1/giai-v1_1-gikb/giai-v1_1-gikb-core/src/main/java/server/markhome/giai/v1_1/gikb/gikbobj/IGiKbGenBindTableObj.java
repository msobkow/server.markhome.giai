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

public interface IGiKbGenBindTableObj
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
	 *	Instantiate a new GenBind instance.
	 *
	 *	@return	A new instance.
	 */
	IGiKbGenBindObj newInstance();

	/**
	 *	Instantiate a new GenBind edition of the specified GenBind instance.
	 *
	 *	@return	A new edition.
	 */
	IGiKbGenBindEditObj newEditInstance( IGiKbGenBindObj orig );

	/**
	 *	Internal use only.
	 */
	IGiKbGenBindObj realiseGenBind( IGiKbGenBindObj Obj );

	/**
	 *	Internal use only.
	 */
	IGiKbGenBindObj createGenBind( IGiKbGenBindObj Obj );

	/**
	 *	Read a GenBind-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The GenBind-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbGenBindObj readGenBind( IGiKbGenItemPKey pkey );

	/**
	 *	Read a GenBind-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The GenBind-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbGenBindObj readGenBind( IGiKbGenItemPKey pkey,
		boolean forceRead );

	/**
	 *	Read a GenBind-derived instance by it's primary key.
	 *
	 *	@return	The GenBind-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbGenBindObj readGenBind( long TenantId,
		long CartridgeId,
		long ItemId );

	/**
	 *	Read a GenBind-derived instance by it's primary key.
	 *
	 *	@return	The GenBind-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbGenBindObj readGenBind( long TenantId,
		long CartridgeId,
		long ItemId,
		boolean forceRead );

	IGiKbGenBindObj readCachedGenBind( IGiKbGenItemPKey pkey );

	public void reallyDeepDisposeGenBind( IGiKbGenBindObj obj );

	void deepDisposeGenBind( IGiKbGenItemPKey pkey );

	/**
	 *	Internal use only.
	 */
	IGiKbGenBindObj lockGenBind( IGiKbGenItemPKey pkey );

	/**
	 *	Return a sorted list of all the GenBind-derived instances in the database.
	 *
	 *	@return	List of IGiKbGenBindObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbGenBindObj> readAllGenBind();

	/**
	 *	Return a sorted map of all the GenBind-derived instances in the database.
	 *
	 *	@return	List of IGiKbGenBindObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbGenBindObj> readAllGenBind( boolean forceRead );

	List<IGiKbGenBindObj> readCachedAllGenBind();

	/**
	 *	Get the GiKbGenItemObj instance for the primary key attributes.
	 *
	 *	@param	TenantId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@param	ItemId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@return	GiKbGenItemObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbGenBindObj readGenBindByItemIdIdx( long TenantId,
		long CartridgeId,
		long ItemId );

	/**
	 *	Get the GiKbGenItemObj instance for the primary key attributes.
	 *
	 *	@param	TenantId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@param	ItemId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@return	GiKbGenItemObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbGenBindObj readGenBindByItemIdIdx( long TenantId,
		long CartridgeId,
		long ItemId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbGenItemObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGenBindObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGenBindObj> readGenBindByTenantIdx( long TenantId );

	/**
	 *	Get the map of GiKbGenBindObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGenBindObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGenBindObj> readGenBindByTenantIdx( long TenantId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbGenItemObj instances sorted by their primary keys for the duplicate CartIdx key.
	 *
	 *	@param	TenantId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGenBindObj cached instances sorted by their primary keys for the duplicate CartIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGenBindObj> readGenBindByCartIdx( long TenantId,
		long CartridgeId );

	/**
	 *	Get the map of GiKbGenBindObj instances sorted by their primary keys for the duplicate CartIdx key.
	 *
	 *	@param	TenantId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGenBindObj cached instances sorted by their primary keys for the duplicate CartIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGenBindObj> readGenBindByCartIdx( long TenantId,
		long CartridgeId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbGenItemObj instances sorted by their primary keys for the duplicate RuleTypeIdx key.
	 *
	 *	@param	RuleTypeId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGenBindObj cached instances sorted by their primary keys for the duplicate RuleTypeIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGenBindObj> readGenBindByRuleTypeIdx( short RuleTypeId );

	/**
	 *	Get the map of GiKbGenBindObj instances sorted by their primary keys for the duplicate RuleTypeIdx key.
	 *
	 *	@param	RuleTypeId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGenBindObj cached instances sorted by their primary keys for the duplicate RuleTypeIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGenBindObj> readGenBindByRuleTypeIdx( short RuleTypeId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbGenItemObj instances sorted by their primary keys for the duplicate ToolSetIdx key.
	 *
	 *	@param	ToolSetId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGenBindObj cached instances sorted by their primary keys for the duplicate ToolSetIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGenBindObj> readGenBindByToolSetIdx( short ToolSetId );

	/**
	 *	Get the map of GiKbGenBindObj instances sorted by their primary keys for the duplicate ToolSetIdx key.
	 *
	 *	@param	ToolSetId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGenBindObj cached instances sorted by their primary keys for the duplicate ToolSetIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGenBindObj> readGenBindByToolSetIdx( short ToolSetId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbGenItemObj instances sorted by their primary keys for the duplicate ScopeIdx key.
	 *
	 *	@param	ScopeDefId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGenBindObj cached instances sorted by their primary keys for the duplicate ScopeIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGenBindObj> readGenBindByScopeIdx( Short ScopeDefId );

	/**
	 *	Get the map of GiKbGenBindObj instances sorted by their primary keys for the duplicate ScopeIdx key.
	 *
	 *	@param	ScopeDefId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGenBindObj cached instances sorted by their primary keys for the duplicate ScopeIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGenBindObj> readGenBindByScopeIdx( Short ScopeDefId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbGenItemObj instances sorted by their primary keys for the duplicate GenDefIdx key.
	 *
	 *	@param	GenDefId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGenBindObj cached instances sorted by their primary keys for the duplicate GenDefIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGenBindObj> readGenBindByGenDefIdx( short GenDefId );

	/**
	 *	Get the map of GiKbGenBindObj instances sorted by their primary keys for the duplicate GenDefIdx key.
	 *
	 *	@param	GenDefId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGenBindObj cached instances sorted by their primary keys for the duplicate GenDefIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGenBindObj> readGenBindByGenDefIdx( short GenDefId,
		boolean forceRead );

	/**
	 *	Get the GiKbGenItemObj instance for the unique AltIdx key.
	 *
	 *	@param	Name	The GenBind key attribute of the instance generating the id.
	 *
	 *	@param	ToolSetId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@param	ScopeDefId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@param	GenDefId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@return	GiKbGenItemObj cached instance for the unique AltIdx key, or
	 *		null if no such instance exists.
	 */
	IGiKbGenBindObj readGenBindByAltIdx( String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId );

	/**
	 *	Get the GiKbGenItemObj instance for the unique AltIdx key.
	 *
	 *	@param	Name	The GenBind key attribute of the instance generating the id.
	 *
	 *	@param	ToolSetId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@param	ScopeDefId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@param	GenDefId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@return	GiKbGenItemObj refreshed instance for the unique AltIdx key, or
	 *		null if no such instance exists.
	 */
	IGiKbGenBindObj readGenBindByAltIdx( String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbGenItemObj instances sorted by their primary keys for the duplicate GelExecIdx key.
	 *
	 *	@param	GelExecutableTenantId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableGelCacheId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGenBindObj cached instances sorted by their primary keys for the duplicate GelExecIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGenBindObj> readGenBindByGelExecIdx( Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId );

	/**
	 *	Get the map of GiKbGenBindObj instances sorted by their primary keys for the duplicate GelExecIdx key.
	 *
	 *	@param	GelExecutableTenantId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableGelCacheId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGenBindObj cached instances sorted by their primary keys for the duplicate GelExecIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGenBindObj> readGenBindByGelExecIdx( Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbGenItemObj instances sorted by their primary keys for the duplicate ProbeIdx key.
	 *
	 *	@param	ProbeTenantId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@param	ProbeCartridgeId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@param	ProbeGenItemId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGenBindObj cached instances sorted by their primary keys for the duplicate ProbeIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGenBindObj> readGenBindByProbeIdx( Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId );

	/**
	 *	Get the map of GiKbGenBindObj instances sorted by their primary keys for the duplicate ProbeIdx key.
	 *
	 *	@param	ProbeTenantId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@param	ProbeCartridgeId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@param	ProbeGenItemId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbGenBindObj cached instances sorted by their primary keys for the duplicate ProbeIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbGenBindObj> readGenBindByProbeIdx( Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId,
		boolean forceRead );

	IGiKbGenBindObj readCachedGenBindByItemIdIdx( long TenantId,
		long CartridgeId,
		long ItemId );

	List<IGiKbGenBindObj> readCachedGenBindByTenantIdx( long TenantId );

	List<IGiKbGenBindObj> readCachedGenBindByCartIdx( long TenantId,
		long CartridgeId );

	List<IGiKbGenBindObj> readCachedGenBindByRuleTypeIdx( short RuleTypeId );

	List<IGiKbGenBindObj> readCachedGenBindByToolSetIdx( short ToolSetId );

	List<IGiKbGenBindObj> readCachedGenBindByScopeIdx( Short ScopeDefId );

	List<IGiKbGenBindObj> readCachedGenBindByGenDefIdx( short GenDefId );

	IGiKbGenBindObj readCachedGenBindByAltIdx( String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId );

	List<IGiKbGenBindObj> readCachedGenBindByGelExecIdx( Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId );

	List<IGiKbGenBindObj> readCachedGenBindByProbeIdx( Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId );

	void deepDisposeGenBindByItemIdIdx( long TenantId,
		long CartridgeId,
		long ItemId );

	void deepDisposeGenBindByTenantIdx( long TenantId );

	void deepDisposeGenBindByCartIdx( long TenantId,
		long CartridgeId );

	void deepDisposeGenBindByRuleTypeIdx( short RuleTypeId );

	void deepDisposeGenBindByToolSetIdx( short ToolSetId );

	void deepDisposeGenBindByScopeIdx( Short ScopeDefId );

	void deepDisposeGenBindByGenDefIdx( short GenDefId );

	void deepDisposeGenBindByAltIdx( String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId );

	void deepDisposeGenBindByGelExecIdx( Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId );

	void deepDisposeGenBindByProbeIdx( Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId );

	/**
	 *	Internal use only.
	 */
	IGiKbGenBindObj updateGenBind( IGiKbGenBindObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteGenBind( IGiKbGenBindObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@param	ItemId	The GenBind key attribute of the instance generating the id.
	 */
	void deleteGenBindByItemIdIdx( long TenantId,
		long CartridgeId,
		long ItemId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GenBind key attribute of the instance generating the id.
	 */
	void deleteGenBindByTenantIdx( long TenantId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenBind key attribute of the instance generating the id.
	 */
	void deleteGenBindByCartIdx( long TenantId,
		long CartridgeId );

	/**
	 *	Internal use only.
	 *
	 *	@param	RuleTypeId	The GenBind key attribute of the instance generating the id.
	 */
	void deleteGenBindByRuleTypeIdx( short RuleTypeId );

	/**
	 *	Internal use only.
	 *
	 *	@param	ToolSetId	The GenBind key attribute of the instance generating the id.
	 */
	void deleteGenBindByToolSetIdx( short ToolSetId );

	/**
	 *	Internal use only.
	 *
	 *	@param	ScopeDefId	The GenBind key attribute of the instance generating the id.
	 */
	void deleteGenBindByScopeIdx( Short ScopeDefId );

	/**
	 *	Internal use only.
	 *
	 *	@param	GenDefId	The GenBind key attribute of the instance generating the id.
	 */
	void deleteGenBindByGenDefIdx( short GenDefId );

	/**
	 *	Internal use only.
	 *
	 *	@param	Name	The GenBind key attribute of the instance generating the id.
	 *
	 *	@param	ToolSetId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@param	ScopeDefId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@param	GenDefId	The GenBind key attribute of the instance generating the id.
	 */
	void deleteGenBindByAltIdx( String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId );

	/**
	 *	Internal use only.
	 *
	 *	@param	GelExecutableTenantId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableGelCacheId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableId	The GenBind key attribute of the instance generating the id.
	 */
	void deleteGenBindByGelExecIdx( Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId );

	/**
	 *	Internal use only.
	 *
	 *	@param	ProbeTenantId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@param	ProbeCartridgeId	The GenBind key attribute of the instance generating the id.
	 *
	 *	@param	ProbeGenItemId	The GenBind key attribute of the instance generating the id.
	 */
	void deleteGenBindByProbeIdx( Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId );
}
