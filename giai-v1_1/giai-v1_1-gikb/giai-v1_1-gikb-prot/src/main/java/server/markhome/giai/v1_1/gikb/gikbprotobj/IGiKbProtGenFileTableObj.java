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

public interface IGiKbProtGenFileTableObj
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
	 *	Instantiate a new GenFile instance.
	 *
	 *	@return	A new instance.
	 */
	IGiKbProtGenFileObj newInstance();

	/**
	 *	Instantiate a new GenFile edition of the specified GenFile instance.
	 *
	 *	@return	A new edition.
	 */
	IGiKbProtGenFileEditObj newEditInstance( IGiKbProtGenFileObj orig );

	/**
	 *	Internal use only.
	 */
	IGiKbProtGenFileObj realiseGenFile( IGiKbProtGenFileObj Obj );

	/**
	 *	Internal use only.
	 */
	IGiKbProtGenFileObj createGenFile( IGiKbProtGenFileObj Obj );

	/**
	 *	Read a GenFile-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The GenFile-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbProtGenFileObj readGenFile( IGiKbProtGenFilePKey pkey );

	/**
	 *	Read a GenFile-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The GenFile-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbProtGenFileObj readGenFile( IGiKbProtGenFilePKey pkey,
		boolean forceRead );

	/**
	 *	Read a GenFile-derived instance by it's primary key.
	 *
	 *	@return	The GenFile-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbProtGenFileObj readGenFile( long TenantId,
		long CartridgeId,
		long ItemId );

	/**
	 *	Read a GenFile-derived instance by it's primary key.
	 *
	 *	@return	The GenFile-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbProtGenFileObj readGenFile( long TenantId,
		long CartridgeId,
		long ItemId,
		boolean forceRead );

	IGiKbProtGenFileObj readCachedGenFile( IGiKbProtGenFilePKey pkey );

	public void reallyDeepDisposeGenFile( IGiKbProtGenFileObj obj );

	void deepDisposeGenFile( IGiKbProtGenFilePKey pkey );

	/**
	 *	Internal use only.
	 */
	IGiKbProtGenFileObj lockGenFile( IGiKbProtGenFilePKey pkey );

	/**
	 *	Return a sorted list of all the GenFile-derived instances in the database.
	 *
	 *	@return	List of IGiKbProtGenFileObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbProtGenFileObj> readAllGenFile();

	/**
	 *	Return a sorted map of all the GenFile-derived instances in the database.
	 *
	 *	@return	List of IGiKbProtGenFileObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbProtGenFileObj> readAllGenFile( boolean forceRead );

	List<IGiKbProtGenFileObj> readCachedAllGenFile();

	/**
	 *	Get the IGiKbProtGenItemObj instance for the primary key attributes.
	 *
	 *	@param	TenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ItemId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return	IGiKbProtGenItemObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbProtGenFileObj readGenFileByItemIdIdx( long TenantId,
		long CartridgeId,
		long ItemId );

	/**
	 *	Get the IGiKbProtGenItemObj instance for the primary key attributes.
	 *
	 *	@param	TenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ItemId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return	IGiKbProtGenItemObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbProtGenFileObj readGenFileByItemIdIdx( long TenantId,
		long CartridgeId,
		long ItemId,
		boolean forceRead );

	/**
	 *	Get the map of IGiKbProtGenFileObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return	List of IGiKbProtGenFileObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGenFileObj> readGenFileByTenantIdx( long TenantId );

	/**
	 *	Get the map of IGiKbProtGenFileObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	TenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return	List of IGiKbProtGenFileObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGenFileObj> readGenFileByTenantIdx( long TenantId,
		boolean forceRead );

	/**
	 *	Get the map of IGiKbProtGenFileObj instances sorted by their primary keys for the duplicate CartIdx key.
	 *
	 *	@param	TenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return	List of IGiKbProtGenFileObj cached instances sorted by their primary keys for the duplicate CartIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGenFileObj> readGenFileByCartIdx( long TenantId,
		long CartridgeId );

	/**
	 *	Get the map of IGiKbProtGenFileObj instances sorted by their primary keys for the duplicate CartIdx key.
	 *
	 *	@param	TenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return	List of IGiKbProtGenFileObj cached instances sorted by their primary keys for the duplicate CartIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGenFileObj> readGenFileByCartIdx( long TenantId,
		long CartridgeId,
		boolean forceRead );

	/**
	 *	Get the map of IGiKbProtGenFileObj instances sorted by their primary keys for the duplicate RuleTypeIdx key.
	 *
	 *	@param	RuleTypeId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return	List of IGiKbProtGenFileObj cached instances sorted by their primary keys for the duplicate RuleTypeIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGenFileObj> readGenFileByRuleTypeIdx( short RuleTypeId );

	/**
	 *	Get the map of IGiKbProtGenFileObj instances sorted by their primary keys for the duplicate RuleTypeIdx key.
	 *
	 *	@param	RuleTypeId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return	List of IGiKbProtGenFileObj cached instances sorted by their primary keys for the duplicate RuleTypeIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGenFileObj> readGenFileByRuleTypeIdx( short RuleTypeId,
		boolean forceRead );

	/**
	 *	Get the map of IGiKbProtGenFileObj instances sorted by their primary keys for the duplicate ToolSetIdx key.
	 *
	 *	@param	ToolSetId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return	List of IGiKbProtGenFileObj cached instances sorted by their primary keys for the duplicate ToolSetIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGenFileObj> readGenFileByToolSetIdx( short ToolSetId );

	/**
	 *	Get the map of IGiKbProtGenFileObj instances sorted by their primary keys for the duplicate ToolSetIdx key.
	 *
	 *	@param	ToolSetId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return	List of IGiKbProtGenFileObj cached instances sorted by their primary keys for the duplicate ToolSetIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGenFileObj> readGenFileByToolSetIdx( short ToolSetId,
		boolean forceRead );

	/**
	 *	Get the map of IGiKbProtGenFileObj instances sorted by their primary keys for the duplicate ScopeIdx key.
	 *
	 *	@param	ScopeDefId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return	List of IGiKbProtGenFileObj cached instances sorted by their primary keys for the duplicate ScopeIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGenFileObj> readGenFileByScopeIdx( Short ScopeDefId );

	/**
	 *	Get the map of IGiKbProtGenFileObj instances sorted by their primary keys for the duplicate ScopeIdx key.
	 *
	 *	@param	ScopeDefId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return	List of IGiKbProtGenFileObj cached instances sorted by their primary keys for the duplicate ScopeIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGenFileObj> readGenFileByScopeIdx( Short ScopeDefId,
		boolean forceRead );

	/**
	 *	Get the map of IGiKbProtGenFileObj instances sorted by their primary keys for the duplicate GenDefIdx key.
	 *
	 *	@param	GenDefId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return	List of IGiKbProtGenFileObj cached instances sorted by their primary keys for the duplicate GenDefIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGenFileObj> readGenFileByGenDefIdx( short GenDefId );

	/**
	 *	Get the map of IGiKbProtGenFileObj instances sorted by their primary keys for the duplicate GenDefIdx key.
	 *
	 *	@param	GenDefId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return	List of IGiKbProtGenFileObj cached instances sorted by their primary keys for the duplicate GenDefIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGenFileObj> readGenFileByGenDefIdx( short GenDefId,
		boolean forceRead );

	/**
	 *	Get the IGiKbProtGenItemObj instance for the unique AltIdx key.
	 *
	 *	@param	Name	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ToolSetId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ScopeDefId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	GenDefId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return	IGiKbProtGenItemObj cached instance for the unique AltIdx key, or
	 *		null if no such instance exists.
	 */
	IGiKbProtGenFileObj readGenFileByAltIdx( String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId );

	/**
	 *	Get the IGiKbProtGenItemObj instance for the unique AltIdx key.
	 *
	 *	@param	Name	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ToolSetId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ScopeDefId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	GenDefId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return	IGiKbProtGenItemObj refreshed instance for the unique AltIdx key, or
	 *		null if no such instance exists.
	 */
	IGiKbProtGenFileObj readGenFileByAltIdx( String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId,
		boolean forceRead );

	/**
	 *	Get the map of IGiKbProtGenFileObj instances sorted by their primary keys for the duplicate GelExecIdx key.
	 *
	 *	@param	GelExecutableTenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableGelCacheId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return	List of IGiKbProtGenFileObj cached instances sorted by their primary keys for the duplicate GelExecIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGenFileObj> readGenFileByGelExecIdx( Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId );

	/**
	 *	Get the map of IGiKbProtGenFileObj instances sorted by their primary keys for the duplicate GelExecIdx key.
	 *
	 *	@param	GelExecutableTenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableGelCacheId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return	List of IGiKbProtGenFileObj cached instances sorted by their primary keys for the duplicate GelExecIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGenFileObj> readGenFileByGelExecIdx( Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId,
		boolean forceRead );

	/**
	 *	Get the map of IGiKbProtGenFileObj instances sorted by their primary keys for the duplicate ProbeIdx key.
	 *
	 *	@param	ProbeTenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ProbeCartridgeId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ProbeGenItemId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return	List of IGiKbProtGenFileObj cached instances sorted by their primary keys for the duplicate ProbeIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGenFileObj> readGenFileByProbeIdx( Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId );

	/**
	 *	Get the map of IGiKbProtGenFileObj instances sorted by their primary keys for the duplicate ProbeIdx key.
	 *
	 *	@param	ProbeTenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ProbeCartridgeId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ProbeGenItemId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return	List of IGiKbProtGenFileObj cached instances sorted by their primary keys for the duplicate ProbeIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGenFileObj> readGenFileByProbeIdx( Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId,
		boolean forceRead );

	/**
	 *	Get the map of IGiKbProtGenFileObj instances sorted by their primary keys for the duplicate BodyIdx key.
	 *
	 *	@param	BodyTenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	BodyGelCacheId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	BodyGelId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return	List of IGiKbProtGenFileObj cached instances sorted by their primary keys for the duplicate BodyIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGenFileObj> readGenFileByBodyIdx( Long BodyTenantId,
		Long BodyGelCacheId,
		Long BodyGelId );

	/**
	 *	Get the map of IGiKbProtGenFileObj instances sorted by their primary keys for the duplicate BodyIdx key.
	 *
	 *	@param	BodyTenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	BodyGelCacheId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	BodyGelId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return	List of IGiKbProtGenFileObj cached instances sorted by their primary keys for the duplicate BodyIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGenFileObj> readGenFileByBodyIdx( Long BodyTenantId,
		Long BodyGelCacheId,
		Long BodyGelId,
		boolean forceRead );

	/**
	 *	Get the map of List<IGiKbProtGenFileObj> instances sorted by their primary keys for the duplicate XSrcBundle key.
	 *
	 *	@param	SourceBundleTenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	SourceBundleGelCacheId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	SourceBundleGelId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtGenFileObj> cached instances sorted by their primary keys for the duplicate XSrcBundle key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGenFileObj> readGenFileByXSrcBundle( Long SourceBundleTenantId,
		Long SourceBundleGelCacheId,
		Long SourceBundleGelId );

	/**
	 *	Get the map of List<IGiKbProtGenFileObj> instances sorted by their primary keys for the duplicate XSrcBundle key.
	 *
	 *	@param	SourceBundleTenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	SourceBundleGelCacheId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	SourceBundleGelId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtGenFileObj> cached instances sorted by their primary keys for the duplicate XSrcBundle key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGenFileObj> readGenFileByXSrcBundle( Long SourceBundleTenantId,
		Long SourceBundleGelCacheId,
		Long SourceBundleGelId,
		boolean forceRead );

	/**
	 *	Get the map of List<IGiKbProtGenFileObj> instances sorted by their primary keys for the duplicate XModName key.
	 *
	 *	@param	ModuleNameTenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ModuleNameGelCacheId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ModuleNameGelId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtGenFileObj> cached instances sorted by their primary keys for the duplicate XModName key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGenFileObj> readGenFileByXModName( Long ModuleNameTenantId,
		Long ModuleNameGelCacheId,
		Long ModuleNameGelId );

	/**
	 *	Get the map of List<IGiKbProtGenFileObj> instances sorted by their primary keys for the duplicate XModName key.
	 *
	 *	@param	ModuleNameTenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ModuleNameGelCacheId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ModuleNameGelId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtGenFileObj> cached instances sorted by their primary keys for the duplicate XModName key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGenFileObj> readGenFileByXModName( Long ModuleNameTenantId,
		Long ModuleNameGelCacheId,
		Long ModuleNameGelId,
		boolean forceRead );

	/**
	 *	Get the map of List<IGiKbProtGenFileObj> instances sorted by their primary keys for the duplicate XBasePkg key.
	 *
	 *	@param	BasePackageTenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	BasePackageGelCacheId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	BasePackageGelId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtGenFileObj> cached instances sorted by their primary keys for the duplicate XBasePkg key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGenFileObj> readGenFileByXBasePkg( Long BasePackageTenantId,
		Long BasePackageGelCacheId,
		Long BasePackageGelId );

	/**
	 *	Get the map of List<IGiKbProtGenFileObj> instances sorted by their primary keys for the duplicate XBasePkg key.
	 *
	 *	@param	BasePackageTenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	BasePackageGelCacheId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	BasePackageGelId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtGenFileObj> cached instances sorted by their primary keys for the duplicate XBasePkg key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGenFileObj> readGenFileByXBasePkg( Long BasePackageTenantId,
		Long BasePackageGelCacheId,
		Long BasePackageGelId,
		boolean forceRead );

	/**
	 *	Get the map of List<IGiKbProtGenFileObj> instances sorted by their primary keys for the duplicate XSubPkg key.
	 *
	 *	@param	SubPackageTenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	SubPackageGelCacheId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	SubPackageGelId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtGenFileObj> cached instances sorted by their primary keys for the duplicate XSubPkg key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGenFileObj> readGenFileByXSubPkg( Long SubPackageTenantId,
		Long SubPackageGelCacheId,
		Long SubPackageGelId );

	/**
	 *	Get the map of List<IGiKbProtGenFileObj> instances sorted by their primary keys for the duplicate XSubPkg key.
	 *
	 *	@param	SubPackageTenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	SubPackageGelCacheId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	SubPackageGelId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtGenFileObj> cached instances sorted by their primary keys for the duplicate XSubPkg key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGenFileObj> readGenFileByXSubPkg( Long SubPackageTenantId,
		Long SubPackageGelCacheId,
		Long SubPackageGelId,
		boolean forceRead );

	/**
	 *	Get the map of List<IGiKbProtGenFileObj> instances sorted by their primary keys for the duplicate XExpClsName key.
	 *
	 *	@param	ExpansionClassNameTenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ExpansionClassNameGelCacheId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ExpansionClassNameGelId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtGenFileObj> cached instances sorted by their primary keys for the duplicate XExpClsName key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGenFileObj> readGenFileByXExpClsName( Long ExpansionClassNameTenantId,
		Long ExpansionClassNameGelCacheId,
		Long ExpansionClassNameGelId );

	/**
	 *	Get the map of List<IGiKbProtGenFileObj> instances sorted by their primary keys for the duplicate XExpClsName key.
	 *
	 *	@param	ExpansionClassNameTenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ExpansionClassNameGelCacheId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ExpansionClassNameGelId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtGenFileObj> cached instances sorted by their primary keys for the duplicate XExpClsName key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGenFileObj> readGenFileByXExpClsName( Long ExpansionClassNameTenantId,
		Long ExpansionClassNameGelCacheId,
		Long ExpansionClassNameGelId,
		boolean forceRead );

	/**
	 *	Get the map of List<IGiKbProtGenFileObj> instances sorted by their primary keys for the duplicate XExpKeyName key.
	 *
	 *	@param	ExpansionKeyNameTenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ExpansionKeyNameGelCacheId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ExpansionKeyNameGelId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtGenFileObj> cached instances sorted by their primary keys for the duplicate XExpKeyName key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGenFileObj> readGenFileByXExpKeyName( Long ExpansionKeyNameTenantId,
		Long ExpansionKeyNameGelCacheId,
		Long ExpansionKeyNameGelId );

	/**
	 *	Get the map of List<IGiKbProtGenFileObj> instances sorted by their primary keys for the duplicate XExpKeyName key.
	 *
	 *	@param	ExpansionKeyNameTenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ExpansionKeyNameGelCacheId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ExpansionKeyNameGelId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtGenFileObj> cached instances sorted by their primary keys for the duplicate XExpKeyName key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGenFileObj> readGenFileByXExpKeyName( Long ExpansionKeyNameTenantId,
		Long ExpansionKeyNameGelCacheId,
		Long ExpansionKeyNameGelId,
		boolean forceRead );

	/**
	 *	Get the map of List<IGiKbProtGenFileObj> instances sorted by their primary keys for the duplicate XExpFileName key.
	 *
	 *	@param	ExpansionFileNameTenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ExpansionFileNameGelCacheId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ExpansionFileNameGelId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtGenFileObj> cached instances sorted by their primary keys for the duplicate XExpFileName key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGenFileObj> readGenFileByXExpFileName( Long ExpansionFileNameTenantId,
		Long ExpansionFileNameGelCacheId,
		Long ExpansionFileNameGelId );

	/**
	 *	Get the map of List<IGiKbProtGenFileObj> instances sorted by their primary keys for the duplicate XExpFileName key.
	 *
	 *	@param	ExpansionFileNameTenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ExpansionFileNameGelCacheId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ExpansionFileNameGelId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtGenFileObj> cached instances sorted by their primary keys for the duplicate XExpFileName key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtGenFileObj> readGenFileByXExpFileName( Long ExpansionFileNameTenantId,
		Long ExpansionFileNameGelCacheId,
		Long ExpansionFileNameGelId,
		boolean forceRead );

	IGiKbProtGenItemObj readCachedGenFileByItemIdIdx( long TenantId,
		long CartridgeId,
		long ItemId );

	List<List<IGiKbProtGenItemObj>> readCachedGenFileByTenantIdx( long TenantId );

	List<List<IGiKbProtGenItemObj>> readCachedGenFileByCartIdx( long TenantId,
		long CartridgeId );

	List<List<IGiKbProtGenItemObj>> readCachedGenFileByRuleTypeIdx( short RuleTypeId );

	List<List<IGiKbProtGenItemObj>> readCachedGenFileByToolSetIdx( short ToolSetId );

	List<List<IGiKbProtGenItemObj>> readCachedGenFileByScopeIdx( Short ScopeDefId );

	List<List<IGiKbProtGenItemObj>> readCachedGenFileByGenDefIdx( short GenDefId );

	IGiKbProtGenItemObj readCachedGenFileByAltIdx( String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId );

	List<List<IGiKbProtGenItemObj>> readCachedGenFileByGelExecIdx( Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId );

	List<List<IGiKbProtGenItemObj>> readCachedGenFileByProbeIdx( Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId );

	List<List<IGiKbProtGenRuleObj>> readCachedGenFileByBodyIdx( Long BodyTenantId,
		Long BodyGelCacheId,
		Long BodyGelId );

	List<List<IGiKbProtGenFileObj>> readCachedGenFileByXSrcBundle( Long SourceBundleTenantId,
		Long SourceBundleGelCacheId,
		Long SourceBundleGelId );

	List<List<IGiKbProtGenFileObj>> readCachedGenFileByXModName( Long ModuleNameTenantId,
		Long ModuleNameGelCacheId,
		Long ModuleNameGelId );

	List<List<IGiKbProtGenFileObj>> readCachedGenFileByXBasePkg( Long BasePackageTenantId,
		Long BasePackageGelCacheId,
		Long BasePackageGelId );

	List<List<IGiKbProtGenFileObj>> readCachedGenFileByXSubPkg( Long SubPackageTenantId,
		Long SubPackageGelCacheId,
		Long SubPackageGelId );

	List<List<IGiKbProtGenFileObj>> readCachedGenFileByXExpClsName( Long ExpansionClassNameTenantId,
		Long ExpansionClassNameGelCacheId,
		Long ExpansionClassNameGelId );

	List<List<IGiKbProtGenFileObj>> readCachedGenFileByXExpKeyName( Long ExpansionKeyNameTenantId,
		Long ExpansionKeyNameGelCacheId,
		Long ExpansionKeyNameGelId );

	List<List<IGiKbProtGenFileObj>> readCachedGenFileByXExpFileName( Long ExpansionFileNameTenantId,
		Long ExpansionFileNameGelCacheId,
		Long ExpansionFileNameGelId );

	void deepDisposeGenFileByItemIdIdx( long TenantId,
		long CartridgeId,
		long ItemId );

	void deepDisposeGenFileByTenantIdx( long TenantId );

	void deepDisposeGenFileByCartIdx( long TenantId,
		long CartridgeId );

	void deepDisposeGenFileByRuleTypeIdx( short RuleTypeId );

	void deepDisposeGenFileByToolSetIdx( short ToolSetId );

	void deepDisposeGenFileByScopeIdx( Short ScopeDefId );

	void deepDisposeGenFileByGenDefIdx( short GenDefId );

	void deepDisposeGenFileByAltIdx( String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId );

	void deepDisposeGenFileByGelExecIdx( Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId );

	void deepDisposeGenFileByProbeIdx( Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId );

	void deepDisposeGenFileByBodyIdx( Long BodyTenantId,
		Long BodyGelCacheId,
		Long BodyGelId );

	void deepDisposeGenFileByXSrcBundle( Long SourceBundleTenantId,
		Long SourceBundleGelCacheId,
		Long SourceBundleGelId );

	void deepDisposeGenFileByXModName( Long ModuleNameTenantId,
		Long ModuleNameGelCacheId,
		Long ModuleNameGelId );

	void deepDisposeGenFileByXBasePkg( Long BasePackageTenantId,
		Long BasePackageGelCacheId,
		Long BasePackageGelId );

	void deepDisposeGenFileByXSubPkg( Long SubPackageTenantId,
		Long SubPackageGelCacheId,
		Long SubPackageGelId );

	void deepDisposeGenFileByXExpClsName( Long ExpansionClassNameTenantId,
		Long ExpansionClassNameGelCacheId,
		Long ExpansionClassNameGelId );

	void deepDisposeGenFileByXExpKeyName( Long ExpansionKeyNameTenantId,
		Long ExpansionKeyNameGelCacheId,
		Long ExpansionKeyNameGelId );

	void deepDisposeGenFileByXExpFileName( Long ExpansionFileNameTenantId,
		Long ExpansionFileNameGelCacheId,
		Long ExpansionFileNameGelId );

	/**
	 *	Internal use only.
	 */
	IGiKbProtGenFileObj updateGenFile( IGiKbProtGenFileObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteGenFile( IGiKbProtGenFileObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ItemId	The GenFile key attribute of the instance generating the id.
	 */
	void deleteGenFileByItemIdIdx( long TenantId,
		long CartridgeId,
		long ItemId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GenFile key attribute of the instance generating the id.
	 */
	void deleteGenFileByTenantIdx( long TenantId );

	/**
	 *	Internal use only.
	 *
	 *	@param	TenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenFile key attribute of the instance generating the id.
	 */
	void deleteGenFileByCartIdx( long TenantId,
		long CartridgeId );

	/**
	 *	Internal use only.
	 *
	 *	@param	RuleTypeId	The GenFile key attribute of the instance generating the id.
	 */
	void deleteGenFileByRuleTypeIdx( short RuleTypeId );

	/**
	 *	Internal use only.
	 *
	 *	@param	ToolSetId	The GenFile key attribute of the instance generating the id.
	 */
	void deleteGenFileByToolSetIdx( short ToolSetId );

	/**
	 *	Internal use only.
	 *
	 *	@param	ScopeDefId	The GenFile key attribute of the instance generating the id.
	 */
	void deleteGenFileByScopeIdx( Short ScopeDefId );

	/**
	 *	Internal use only.
	 *
	 *	@param	GenDefId	The GenFile key attribute of the instance generating the id.
	 */
	void deleteGenFileByGenDefIdx( short GenDefId );

	/**
	 *	Internal use only.
	 *
	 *	@param	Name	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ToolSetId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ScopeDefId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	GenDefId	The GenFile key attribute of the instance generating the id.
	 */
	void deleteGenFileByAltIdx( String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId );

	/**
	 *	Internal use only.
	 *
	 *	@param	GelExecutableTenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableGelCacheId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableId	The GenFile key attribute of the instance generating the id.
	 */
	void deleteGenFileByGelExecIdx( Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId );

	/**
	 *	Internal use only.
	 *
	 *	@param	ProbeTenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ProbeCartridgeId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ProbeGenItemId	The GenFile key attribute of the instance generating the id.
	 */
	void deleteGenFileByProbeIdx( Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId );

	/**
	 *	Internal use only.
	 *
	 *	@param	BodyTenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	BodyGelCacheId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	BodyGelId	The GenFile key attribute of the instance generating the id.
	 */
	void deleteGenFileByBodyIdx( Long BodyTenantId,
		Long BodyGelCacheId,
		Long BodyGelId );

	/**
	 *	Internal use only.
	 *
	 *	@param	SourceBundleTenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	SourceBundleGelCacheId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	SourceBundleGelId	The GenFile key attribute of the instance generating the id.
	 */
	void deleteGenFileByXSrcBundle( Long SourceBundleTenantId,
		Long SourceBundleGelCacheId,
		Long SourceBundleGelId );

	/**
	 *	Internal use only.
	 *
	 *	@param	ModuleNameTenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ModuleNameGelCacheId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ModuleNameGelId	The GenFile key attribute of the instance generating the id.
	 */
	void deleteGenFileByXModName( Long ModuleNameTenantId,
		Long ModuleNameGelCacheId,
		Long ModuleNameGelId );

	/**
	 *	Internal use only.
	 *
	 *	@param	BasePackageTenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	BasePackageGelCacheId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	BasePackageGelId	The GenFile key attribute of the instance generating the id.
	 */
	void deleteGenFileByXBasePkg( Long BasePackageTenantId,
		Long BasePackageGelCacheId,
		Long BasePackageGelId );

	/**
	 *	Internal use only.
	 *
	 *	@param	SubPackageTenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	SubPackageGelCacheId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	SubPackageGelId	The GenFile key attribute of the instance generating the id.
	 */
	void deleteGenFileByXSubPkg( Long SubPackageTenantId,
		Long SubPackageGelCacheId,
		Long SubPackageGelId );

	/**
	 *	Internal use only.
	 *
	 *	@param	ExpansionClassNameTenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ExpansionClassNameGelCacheId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ExpansionClassNameGelId	The GenFile key attribute of the instance generating the id.
	 */
	void deleteGenFileByXExpClsName( Long ExpansionClassNameTenantId,
		Long ExpansionClassNameGelCacheId,
		Long ExpansionClassNameGelId );

	/**
	 *	Internal use only.
	 *
	 *	@param	ExpansionKeyNameTenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ExpansionKeyNameGelCacheId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ExpansionKeyNameGelId	The GenFile key attribute of the instance generating the id.
	 */
	void deleteGenFileByXExpKeyName( Long ExpansionKeyNameTenantId,
		Long ExpansionKeyNameGelCacheId,
		Long ExpansionKeyNameGelId );

	/**
	 *	Internal use only.
	 *
	 *	@param	ExpansionFileNameTenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ExpansionFileNameGelCacheId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ExpansionFileNameGelId	The GenFile key attribute of the instance generating the id.
	 */
	void deleteGenFileByXExpFileName( Long ExpansionFileNameTenantId,
		Long ExpansionFileNameGelCacheId,
		Long ExpansionFileNameGelId );
}
