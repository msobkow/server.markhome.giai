// Description: Java 25 Object interface for GiKb GenFile.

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
import com.github.msobkow.cfcore.MssCF.MssCFEngine;
import com.github.msobkow.cfcore.MssCF.MssCFGelCompiler;
import com.github.msobkow.cfcore.MssCF.MssCFGenContext;

public interface IGiKbGenFileObj
	extends IGiKbGenRuleObj
{
	/**
	 *	Get the current edition of this GenFile instance as a IGiKbGenFileEditObj.
	 *
	 *	@return	The IGiKbGenFileEditObj edition of this instance.
	 */
	IGiKbGenFileEditObj getEditAsGenFile();

	/**
	 *	Get the IGiKbGenFileTableObj table cache which manages this instance.
	 *
	 *	@return	IGiKbGenFileTableObj table cache which manages this instance.
	 */
	IGiKbGenFileTableObj getGenFileTable();

	/**
	 *	Get the IGiKbGenFile instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	IGiKbGenFile instance which currently backs this object.
	 */
	IGiKbGenFile getGenFileRec();

	/**
	 *	Get the optional IGiKbGelExecutableObj instance referenced by the SrcBundleGel key.
	 *
	 *	@return	The optional IGiKbGelExecutableObj instance referenced by the SrcBundleGel key.
	 */
	IGiKbGelExecutableObj getOptionalComponentsSrcBundleGel();

	/**
	 *	Get the optional IGiKbGelExecutableObj instance referenced by the SrcBundleGel key.
	 *
	 *	@return	The optional IGiKbGelExecutableObj instance referenced by the SrcBundleGel key.
	 */
	IGiKbGelExecutableObj getOptionalComponentsSrcBundleGel( boolean forceRead );

	/**
	 *	Get the optional IGiKbGelExecutableObj instance referenced by the BasePackageGel key.
	 *
	 *	@return	The optional IGiKbGelExecutableObj instance referenced by the BasePackageGel key.
	 */
	IGiKbGelExecutableObj getOptionalComponentsBasePackageGel();

	/**
	 *	Get the optional IGiKbGelExecutableObj instance referenced by the BasePackageGel key.
	 *
	 *	@return	The optional IGiKbGelExecutableObj instance referenced by the BasePackageGel key.
	 */
	IGiKbGelExecutableObj getOptionalComponentsBasePackageGel( boolean forceRead );

	/**
	 *	Get the optional IGiKbGelExecutableObj instance referenced by the ModuleNameGel key.
	 *
	 *	@return	The optional IGiKbGelExecutableObj instance referenced by the ModuleNameGel key.
	 */
	IGiKbGelExecutableObj getOptionalComponentsModuleNameGel();

	/**
	 *	Get the optional IGiKbGelExecutableObj instance referenced by the ModuleNameGel key.
	 *
	 *	@return	The optional IGiKbGelExecutableObj instance referenced by the ModuleNameGel key.
	 */
	IGiKbGelExecutableObj getOptionalComponentsModuleNameGel( boolean forceRead );

	/**
	 *	Get the optional IGiKbGelExecutableObj instance referenced by the SubPackageGel key.
	 *
	 *	@return	The optional IGiKbGelExecutableObj instance referenced by the SubPackageGel key.
	 */
	IGiKbGelExecutableObj getOptionalComponentsSubPackageGel();

	/**
	 *	Get the optional IGiKbGelExecutableObj instance referenced by the SubPackageGel key.
	 *
	 *	@return	The optional IGiKbGelExecutableObj instance referenced by the SubPackageGel key.
	 */
	IGiKbGelExecutableObj getOptionalComponentsSubPackageGel( boolean forceRead );

	/**
	 *	Get the optional IGiKbGelExecutableObj instance referenced by the ExpClassGel key.
	 *
	 *	@return	The optional IGiKbGelExecutableObj instance referenced by the ExpClassGel key.
	 */
	IGiKbGelExecutableObj getOptionalComponentsExpClassGel();

	/**
	 *	Get the optional IGiKbGelExecutableObj instance referenced by the ExpClassGel key.
	 *
	 *	@return	The optional IGiKbGelExecutableObj instance referenced by the ExpClassGel key.
	 */
	IGiKbGelExecutableObj getOptionalComponentsExpClassGel( boolean forceRead );

	/**
	 *	Get the optional IGiKbGelExecutableObj instance referenced by the ExpKeyNameGel key.
	 *
	 *	@return	The optional IGiKbGelExecutableObj instance referenced by the ExpKeyNameGel key.
	 */
	IGiKbGelExecutableObj getOptionalComponentsExpKeyNameGel();

	/**
	 *	Get the optional IGiKbGelExecutableObj instance referenced by the ExpKeyNameGel key.
	 *
	 *	@return	The optional IGiKbGelExecutableObj instance referenced by the ExpKeyNameGel key.
	 */
	IGiKbGelExecutableObj getOptionalComponentsExpKeyNameGel( boolean forceRead );

	/**
	 *	Get the optional IGiKbGelExecutableObj instance referenced by the ExpFileNameGel key.
	 *
	 *	@return	The optional IGiKbGelExecutableObj instance referenced by the ExpFileNameGel key.
	 */
	IGiKbGelExecutableObj getOptionalComponentsExpFileNameGel();

	/**
	 *	Get the optional IGiKbGelExecutableObj instance referenced by the ExpFileNameGel key.
	 *
	 *	@return	The optional IGiKbGelExecutableObj instance referenced by the ExpFileNameGel key.
	 */
	IGiKbGelExecutableObj getOptionalComponentsExpFileNameGel( boolean forceRead );

	/**
	 *	Get the required long attribute TenantId.
	 *
	 *	@return	The required long attribute TenantId.
	 */
	long getRequiredTenantId();

	/**
	 *	Get the required long attribute CartridgeId.
	 *
	 *	@return	The required long attribute CartridgeId.
	 */
	long getRequiredCartridgeId();

	/**
	 *	Get the required long attribute ItemId.
	 *
	 *	@return	The required long attribute ItemId.
	 */
	long getRequiredItemId();

	/**
	 *	Get the optional String attribute GenerateOnce.
	 *
	 *	@return	The optional String attribute GenerateOnce.
	 */
	String getOptionalGenerateOnce();

	/**
	 *	Get the optional String attribute SourceBundle.
	 *
	 *	@return	The optional String attribute SourceBundle.
	 */
	String getOptionalSourceBundle();

	/**
	 *	Get the optional Long attribute SourceBundleTenantId.
	 *
	 *	@return	The optional Long attribute SourceBundleTenantId.
	 */
	Long getOptionalSourceBundleTenantId();

	/**
	 *	Get the optional Long attribute SourceBundleGelCacheId.
	 *
	 *	@return	The optional Long attribute SourceBundleGelCacheId.
	 */
	Long getOptionalSourceBundleGelCacheId();

	/**
	 *	Get the optional Long attribute SourceBundleGelId.
	 *
	 *	@return	The optional Long attribute SourceBundleGelId.
	 */
	Long getOptionalSourceBundleGelId();

	/**
	 *	Get the optional String attribute ModuleName.
	 *
	 *	@return	The optional String attribute ModuleName.
	 */
	String getOptionalModuleName();

	/**
	 *	Get the optional Long attribute ModuleNameTenantId.
	 *
	 *	@return	The optional Long attribute ModuleNameTenantId.
	 */
	Long getOptionalModuleNameTenantId();

	/**
	 *	Get the optional Long attribute ModuleNameGelCacheId.
	 *
	 *	@return	The optional Long attribute ModuleNameGelCacheId.
	 */
	Long getOptionalModuleNameGelCacheId();

	/**
	 *	Get the optional Long attribute ModuleNameGelId.
	 *
	 *	@return	The optional Long attribute ModuleNameGelId.
	 */
	Long getOptionalModuleNameGelId();

	/**
	 *	Get the optional String attribute BasePackageName.
	 *
	 *	@return	The optional String attribute BasePackageName.
	 */
	String getOptionalBasePackageName();

	/**
	 *	Get the optional Long attribute BasePackageTenantId.
	 *
	 *	@return	The optional Long attribute BasePackageTenantId.
	 */
	Long getOptionalBasePackageTenantId();

	/**
	 *	Get the optional Long attribute BasePackageGelCacheId.
	 *
	 *	@return	The optional Long attribute BasePackageGelCacheId.
	 */
	Long getOptionalBasePackageGelCacheId();

	/**
	 *	Get the optional Long attribute BasePackageGelId.
	 *
	 *	@return	The optional Long attribute BasePackageGelId.
	 */
	Long getOptionalBasePackageGelId();

	/**
	 *	Get the optional String attribute SubPackageName.
	 *
	 *	@return	The optional String attribute SubPackageName.
	 */
	String getOptionalSubPackageName();

	/**
	 *	Get the optional Long attribute SubPackageTenantId.
	 *
	 *	@return	The optional Long attribute SubPackageTenantId.
	 */
	Long getOptionalSubPackageTenantId();

	/**
	 *	Get the optional Long attribute SubPackageGelCacheId.
	 *
	 *	@return	The optional Long attribute SubPackageGelCacheId.
	 */
	Long getOptionalSubPackageGelCacheId();

	/**
	 *	Get the optional Long attribute SubPackageGelId.
	 *
	 *	@return	The optional Long attribute SubPackageGelId.
	 */
	Long getOptionalSubPackageGelId();

	/**
	 *	Get the optional String attribute ExpansionClassName.
	 *
	 *	@return	The optional String attribute ExpansionClassName.
	 */
	String getOptionalExpansionClassName();

	/**
	 *	Get the optional Long attribute ExpansionClassNameTenantId.
	 *
	 *	@return	The optional Long attribute ExpansionClassNameTenantId.
	 */
	Long getOptionalExpansionClassNameTenantId();

	/**
	 *	Get the optional Long attribute ExpansionClassNameGelCacheId.
	 *
	 *	@return	The optional Long attribute ExpansionClassNameGelCacheId.
	 */
	Long getOptionalExpansionClassNameGelCacheId();

	/**
	 *	Get the optional Long attribute ExpansionClassNameGelId.
	 *
	 *	@return	The optional Long attribute ExpansionClassNameGelId.
	 */
	Long getOptionalExpansionClassNameGelId();

	/**
	 *	Get the optional String attribute ExpansionKeyName.
	 *
	 *	@return	The optional String attribute ExpansionKeyName.
	 */
	String getOptionalExpansionKeyName();

	/**
	 *	Get the optional Long attribute ExpansionKeyNameTenantId.
	 *
	 *	@return	The optional Long attribute ExpansionKeyNameTenantId.
	 */
	Long getOptionalExpansionKeyNameTenantId();

	/**
	 *	Get the optional Long attribute ExpansionKeyNameGelCacheId.
	 *
	 *	@return	The optional Long attribute ExpansionKeyNameGelCacheId.
	 */
	Long getOptionalExpansionKeyNameGelCacheId();

	/**
	 *	Get the optional Long attribute ExpansionKeyNameGelId.
	 *
	 *	@return	The optional Long attribute ExpansionKeyNameGelId.
	 */
	Long getOptionalExpansionKeyNameGelId();

	/**
	 *	Get the optional String attribute ExpansionFileName.
	 *
	 *	@return	The optional String attribute ExpansionFileName.
	 */
	String getOptionalExpansionFileName();

	/**
	 *	Get the optional Long attribute ExpansionFileNameTenantId.
	 *
	 *	@return	The optional Long attribute ExpansionFileNameTenantId.
	 */
	Long getOptionalExpansionFileNameTenantId();

	/**
	 *	Get the optional Long attribute ExpansionFileNameGelCacheId.
	 *
	 *	@return	The optional Long attribute ExpansionFileNameGelCacheId.
	 */
	Long getOptionalExpansionFileNameGelCacheId();

	/**
	 *	Get the optional Long attribute ExpansionFileNameGelId.
	 *
	 *	@return	The optional Long attribute ExpansionFileNameGelId.
	 */
	Long getOptionalExpansionFileNameGelId();

}
