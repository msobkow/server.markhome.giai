// Description: Java 25 implementation of a GenFile buffer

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

package server.markhome.giai.v1_1.gikb.gikb.buff;

import java.lang.reflect.*;
import java.io.*;
import java.math.*;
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
import server.markhome.cf.CFXmlUtil;
import server.markhome.giai.v1_1.gikb.gikbpub.*;
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;
import server.markhome.giai.v1_1.gikb.gikbprot.*;
import server.markhome.giai.v1_1.gikb.gikbprotobj.*;
import server.markhome.giai.v1_1.gikb.gikb.*;
import server.markhome.giai.v1_1.gikb.gikbobj.*;

public class GiKbBuffGenFile
	extends GiKbBuffGenRule
	implements IGiKbGenFile
{
	protected String optionalGenerateOnce;
	protected String optionalSourceBundle;
	protected Long optionalSourceBundleTenantId;
	protected Long optionalSourceBundleGelCacheId;
	protected Long optionalSourceBundleGelId;
	protected String optionalModuleName;
	protected Long optionalModuleNameTenantId;
	protected Long optionalModuleNameGelCacheId;
	protected Long optionalModuleNameGelId;
	protected String optionalBasePackageName;
	protected Long optionalBasePackageTenantId;
	protected Long optionalBasePackageGelCacheId;
	protected Long optionalBasePackageGelId;
	protected String optionalSubPackageName;
	protected Long optionalSubPackageTenantId;
	protected Long optionalSubPackageGelCacheId;
	protected Long optionalSubPackageGelId;
	protected String optionalExpansionClassName;
	protected Long optionalExpansionClassNameTenantId;
	protected Long optionalExpansionClassNameGelCacheId;
	protected Long optionalExpansionClassNameGelId;
	protected String optionalExpansionKeyName;
	protected Long optionalExpansionKeyNameTenantId;
	protected Long optionalExpansionKeyNameGelCacheId;
	protected Long optionalExpansionKeyNameGelId;
	protected String optionalExpansionFileName;
	protected Long optionalExpansionFileNameTenantId;
	protected Long optionalExpansionFileNameGelCacheId;
	protected Long optionalExpansionFileNameGelId;

	public GiKbBuffGenFile() {
		super();
		optionalGenerateOnce = null;
		optionalSourceBundle = null;
		optionalSourceBundleTenantId = null;
		optionalSourceBundleGelCacheId = null;
		optionalSourceBundleGelId = null;
		optionalModuleName = null;
		optionalModuleNameTenantId = null;
		optionalModuleNameGelCacheId = null;
		optionalModuleNameGelId = null;
		optionalBasePackageName = null;
		optionalBasePackageTenantId = null;
		optionalBasePackageGelCacheId = null;
		optionalBasePackageGelId = null;
		optionalSubPackageName = null;
		optionalSubPackageTenantId = null;
		optionalSubPackageGelCacheId = null;
		optionalSubPackageGelId = null;
		optionalExpansionClassName = null;
		optionalExpansionClassNameTenantId = null;
		optionalExpansionClassNameGelCacheId = null;
		optionalExpansionClassNameGelId = null;
		optionalExpansionKeyName = null;
		optionalExpansionKeyNameTenantId = null;
		optionalExpansionKeyNameGelCacheId = null;
		optionalExpansionKeyNameGelId = null;
		optionalExpansionFileName = null;
		optionalExpansionFileNameTenantId = null;
		optionalExpansionFileNameGelCacheId = null;
		optionalExpansionFileNameGelId = null;
	}

	@Override
	public int getClassCode() {
		return( IGiKbGenFile.CLASS_CODE );
	}

	@Override
	public IGiKbGelExecutable getOptionalComponentsSrcBundleGel() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalComponentsSrcBundleGel", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbGelExecutableTable targetTable = targetBackingGiKb.getTableGelExecutable();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalComponentsSrcBundleGel", 0, "IGiKbSchema.getBackingGiKb().getTableGelExecutable()");
		}
		IGiKbGelExecutable targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getOptionalSourceBundleTenantId(), getOptionalSourceBundleGelCacheId(), getOptionalSourceBundleGelId());
		return(targetRec);
	}

	@Override
	public IGiKbGelExecutable getOptionalComponentsSrcBundleGel() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalComponentsSrcBundleGel", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbGelExecutableTable targetTable = targetBackingGiKb.getTableGelExecutable();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalComponentsSrcBundleGel", 0, "IGiKbSchema.getBackingGiKb().getTableGelExecutable()");
		}
		IGiKbGelExecutable targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getOptionalSourceBundleTenantId(), getOptionalSourceBundleGelCacheId(), getOptionalSourceBundleGelId());
		return(targetRec);
	}

	@Override
	public IGiKbGelExecutable getOptionalComponentsSrcBundleGel() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalComponentsSrcBundleGel", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbGelExecutableTable targetTable = targetBackingGiKb.getTableGelExecutable();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalComponentsSrcBundleGel", 0, "IGiKbSchema.getBackingGiKb().getTableGelExecutable()");
		}
		IGiKbPubGelExecutable targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getOptionalSourceBundleTenantId(), getOptionalSourceBundleGelCacheId(), getOptionalSourceBundleGelId());
		return(targetRec);
	}

	@Override
	public IGiKbGelExecutable getOptionalComponentsBasePackageGel() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalComponentsBasePackageGel", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbGelExecutableTable targetTable = targetBackingGiKb.getTableGelExecutable();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalComponentsBasePackageGel", 0, "IGiKbSchema.getBackingGiKb().getTableGelExecutable()");
		}
		IGiKbGelExecutable targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getOptionalBasePackageTenantId(), getOptionalBasePackageGelCacheId(), getOptionalBasePackageGelId());
		return(targetRec);
	}

	@Override
	public IGiKbGelExecutable getOptionalComponentsBasePackageGel() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalComponentsBasePackageGel", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbGelExecutableTable targetTable = targetBackingGiKb.getTableGelExecutable();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalComponentsBasePackageGel", 0, "IGiKbSchema.getBackingGiKb().getTableGelExecutable()");
		}
		IGiKbGelExecutable targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getOptionalBasePackageTenantId(), getOptionalBasePackageGelCacheId(), getOptionalBasePackageGelId());
		return(targetRec);
	}

	@Override
	public IGiKbGelExecutable getOptionalComponentsBasePackageGel() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalComponentsBasePackageGel", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbGelExecutableTable targetTable = targetBackingGiKb.getTableGelExecutable();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalComponentsBasePackageGel", 0, "IGiKbSchema.getBackingGiKb().getTableGelExecutable()");
		}
		IGiKbPubGelExecutable targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getOptionalBasePackageTenantId(), getOptionalBasePackageGelCacheId(), getOptionalBasePackageGelId());
		return(targetRec);
	}

	@Override
	public IGiKbGelExecutable getOptionalComponentsModuleNameGel() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalComponentsModuleNameGel", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbGelExecutableTable targetTable = targetBackingGiKb.getTableGelExecutable();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalComponentsModuleNameGel", 0, "IGiKbSchema.getBackingGiKb().getTableGelExecutable()");
		}
		IGiKbGelExecutable targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getOptionalModuleNameTenantId(), getOptionalModuleNameGelCacheId(), getOptionalModuleNameGelId());
		return(targetRec);
	}

	@Override
	public IGiKbGelExecutable getOptionalComponentsModuleNameGel() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalComponentsModuleNameGel", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbGelExecutableTable targetTable = targetBackingGiKb.getTableGelExecutable();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalComponentsModuleNameGel", 0, "IGiKbSchema.getBackingGiKb().getTableGelExecutable()");
		}
		IGiKbGelExecutable targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getOptionalModuleNameTenantId(), getOptionalModuleNameGelCacheId(), getOptionalModuleNameGelId());
		return(targetRec);
	}

	@Override
	public IGiKbGelExecutable getOptionalComponentsModuleNameGel() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalComponentsModuleNameGel", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbGelExecutableTable targetTable = targetBackingGiKb.getTableGelExecutable();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalComponentsModuleNameGel", 0, "IGiKbSchema.getBackingGiKb().getTableGelExecutable()");
		}
		IGiKbPubGelExecutable targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getOptionalModuleNameTenantId(), getOptionalModuleNameGelCacheId(), getOptionalModuleNameGelId());
		return(targetRec);
	}

	@Override
	public IGiKbGelExecutable getOptionalComponentsSubPackageGel() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalComponentsSubPackageGel", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbGelExecutableTable targetTable = targetBackingGiKb.getTableGelExecutable();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalComponentsSubPackageGel", 0, "IGiKbSchema.getBackingGiKb().getTableGelExecutable()");
		}
		IGiKbGelExecutable targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getOptionalSubPackageTenantId(), getOptionalSubPackageGelCacheId(), getOptionalSubPackageGelId());
		return(targetRec);
	}

	@Override
	public IGiKbGelExecutable getOptionalComponentsSubPackageGel() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalComponentsSubPackageGel", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbGelExecutableTable targetTable = targetBackingGiKb.getTableGelExecutable();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalComponentsSubPackageGel", 0, "IGiKbSchema.getBackingGiKb().getTableGelExecutable()");
		}
		IGiKbGelExecutable targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getOptionalSubPackageTenantId(), getOptionalSubPackageGelCacheId(), getOptionalSubPackageGelId());
		return(targetRec);
	}

	@Override
	public IGiKbGelExecutable getOptionalComponentsSubPackageGel() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalComponentsSubPackageGel", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbGelExecutableTable targetTable = targetBackingGiKb.getTableGelExecutable();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalComponentsSubPackageGel", 0, "IGiKbSchema.getBackingGiKb().getTableGelExecutable()");
		}
		IGiKbPubGelExecutable targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getOptionalSubPackageTenantId(), getOptionalSubPackageGelCacheId(), getOptionalSubPackageGelId());
		return(targetRec);
	}

	@Override
	public IGiKbGelExecutable getOptionalComponentsExpClassGel() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalComponentsExpClassGel", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbGelExecutableTable targetTable = targetBackingGiKb.getTableGelExecutable();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalComponentsExpClassGel", 0, "IGiKbSchema.getBackingGiKb().getTableGelExecutable()");
		}
		IGiKbGelExecutable targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getOptionalExpansionClassNameTenantId(), getOptionalExpansionClassNameGelCacheId(), getOptionalExpansionClassNameGelId());
		return(targetRec);
	}

	@Override
	public IGiKbGelExecutable getOptionalComponentsExpClassGel() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalComponentsExpClassGel", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbGelExecutableTable targetTable = targetBackingGiKb.getTableGelExecutable();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalComponentsExpClassGel", 0, "IGiKbSchema.getBackingGiKb().getTableGelExecutable()");
		}
		IGiKbGelExecutable targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getOptionalExpansionClassNameTenantId(), getOptionalExpansionClassNameGelCacheId(), getOptionalExpansionClassNameGelId());
		return(targetRec);
	}

	@Override
	public IGiKbGelExecutable getOptionalComponentsExpClassGel() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalComponentsExpClassGel", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbGelExecutableTable targetTable = targetBackingGiKb.getTableGelExecutable();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalComponentsExpClassGel", 0, "IGiKbSchema.getBackingGiKb().getTableGelExecutable()");
		}
		IGiKbPubGelExecutable targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getOptionalExpansionClassNameTenantId(), getOptionalExpansionClassNameGelCacheId(), getOptionalExpansionClassNameGelId());
		return(targetRec);
	}

	@Override
	public IGiKbGelExecutable getOptionalComponentsExpKeyNameGel() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalComponentsExpKeyNameGel", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbGelExecutableTable targetTable = targetBackingGiKb.getTableGelExecutable();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalComponentsExpKeyNameGel", 0, "IGiKbSchema.getBackingGiKb().getTableGelExecutable()");
		}
		IGiKbGelExecutable targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getOptionalExpansionKeyNameTenantId(), getOptionalExpansionKeyNameGelCacheId(), getOptionalExpansionKeyNameGelId());
		return(targetRec);
	}

	@Override
	public IGiKbGelExecutable getOptionalComponentsExpKeyNameGel() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalComponentsExpKeyNameGel", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbGelExecutableTable targetTable = targetBackingGiKb.getTableGelExecutable();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalComponentsExpKeyNameGel", 0, "IGiKbSchema.getBackingGiKb().getTableGelExecutable()");
		}
		IGiKbGelExecutable targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getOptionalExpansionKeyNameTenantId(), getOptionalExpansionKeyNameGelCacheId(), getOptionalExpansionKeyNameGelId());
		return(targetRec);
	}

	@Override
	public IGiKbGelExecutable getOptionalComponentsExpKeyNameGel() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalComponentsExpKeyNameGel", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbGelExecutableTable targetTable = targetBackingGiKb.getTableGelExecutable();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalComponentsExpKeyNameGel", 0, "IGiKbSchema.getBackingGiKb().getTableGelExecutable()");
		}
		IGiKbPubGelExecutable targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getOptionalExpansionKeyNameTenantId(), getOptionalExpansionKeyNameGelCacheId(), getOptionalExpansionKeyNameGelId());
		return(targetRec);
	}

	@Override
	public IGiKbGelExecutable getOptionalComponentsExpFileNameGel() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalComponentsExpFileNameGel", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbGelExecutableTable targetTable = targetBackingGiKb.getTableGelExecutable();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalComponentsExpFileNameGel", 0, "IGiKbSchema.getBackingGiKb().getTableGelExecutable()");
		}
		IGiKbGelExecutable targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getOptionalExpansionFileNameTenantId(), getOptionalExpansionFileNameGelCacheId(), getOptionalExpansionFileNameGelId());
		return(targetRec);
	}

	@Override
	public IGiKbGelExecutable getOptionalComponentsExpFileNameGel() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalComponentsExpFileNameGel", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbGelExecutableTable targetTable = targetBackingGiKb.getTableGelExecutable();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalComponentsExpFileNameGel", 0, "IGiKbSchema.getBackingGiKb().getTableGelExecutable()");
		}
		IGiKbGelExecutable targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getOptionalExpansionFileNameTenantId(), getOptionalExpansionFileNameGelCacheId(), getOptionalExpansionFileNameGelId());
		return(targetRec);
	}

	@Override
	public IGiKbGelExecutable getOptionalComponentsExpFileNameGel() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalComponentsExpFileNameGel", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbGelExecutableTable targetTable = targetBackingGiKb.getTableGelExecutable();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalComponentsExpFileNameGel", 0, "IGiKbSchema.getBackingGiKb().getTableGelExecutable()");
		}
		IGiKbPubGelExecutable targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getOptionalExpansionFileNameTenantId(), getOptionalExpansionFileNameGelCacheId(), getOptionalExpansionFileNameGelId());
		return(targetRec);
	}

	@Override
	public String getOptionalGenerateOnce() {
		return(optionalGenerateOnce);
	}

	public void setOptionalGenerateOnce( String value ) {
		if( value != null && value.length() > 8 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setOptionalGenerateOnce",
				1,
				"value.length()",
				value.length(),
				8 );
		}
		optionalGenerateOnce = value;
	}

	@Override
	public String getOptionalSourceBundle() {
		return(optionalSourceBundle);
	}

	public void setOptionalSourceBundle( String value ) {
		if( value != null && value.length() > 1024 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setOptionalSourceBundle",
				1,
				"value.length()",
				value.length(),
				1024 );
		}
		optionalSourceBundle = value;
	}

	@Override
	public Long getOptionalSourceBundleTenantId() {
		return(optionalSourceBundleTenantId);
	}

	@Override
	public void setOptionalSourceBundleTenantId( Long value ) {
		if( value < IGiKbPubGenFile.SOURCEBUNDLETENANTID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalSourceBundleTenantId",
				1,
				"value",
				value,
				IGiKbPubGenFile.SOURCEBUNDLETENANTID_MIN_VALUE );
		}
		optionalSourceBundleTenantId = value;
	}

	@Override
	public Long getOptionalSourceBundleGelCacheId() {
		return(optionalSourceBundleGelCacheId);
	}

	@Override
	public void setOptionalSourceBundleGelCacheId( Long value ) {
		if( value < IGiKbPubGenFile.SOURCEBUNDLEGELCACHEID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalSourceBundleGelCacheId",
				1,
				"value",
				value,
				IGiKbPubGenFile.SOURCEBUNDLEGELCACHEID_MIN_VALUE );
		}
		optionalSourceBundleGelCacheId = value;
	}

	@Override
	public Long getOptionalSourceBundleGelId() {
		return(optionalSourceBundleGelId);
	}

	@Override
	public void setOptionalSourceBundleGelId( Long value ) {
		if( value < IGiKbPubGenFile.SOURCEBUNDLEGELID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalSourceBundleGelId",
				1,
				"value",
				value,
				IGiKbPubGenFile.SOURCEBUNDLEGELID_MIN_VALUE );
		}
		optionalSourceBundleGelId = value;
	}

	@Override
	public String getOptionalModuleName() {
		return(optionalModuleName);
	}

	public void setOptionalModuleName( String value ) {
		if( value != null && value.length() > 1024 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setOptionalModuleName",
				1,
				"value.length()",
				value.length(),
				1024 );
		}
		optionalModuleName = value;
	}

	@Override
	public Long getOptionalModuleNameTenantId() {
		return(optionalModuleNameTenantId);
	}

	@Override
	public void setOptionalModuleNameTenantId( Long value ) {
		if( value < IGiKbPubGenFile.MODULENAMETENANTID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalModuleNameTenantId",
				1,
				"value",
				value,
				IGiKbPubGenFile.MODULENAMETENANTID_MIN_VALUE );
		}
		optionalModuleNameTenantId = value;
	}

	@Override
	public Long getOptionalModuleNameGelCacheId() {
		return(optionalModuleNameGelCacheId);
	}

	@Override
	public void setOptionalModuleNameGelCacheId( Long value ) {
		if( value < IGiKbPubGenFile.MODULENAMEGELCACHEID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalModuleNameGelCacheId",
				1,
				"value",
				value,
				IGiKbPubGenFile.MODULENAMEGELCACHEID_MIN_VALUE );
		}
		optionalModuleNameGelCacheId = value;
	}

	@Override
	public Long getOptionalModuleNameGelId() {
		return(optionalModuleNameGelId);
	}

	@Override
	public void setOptionalModuleNameGelId( Long value ) {
		if( value < IGiKbPubGenFile.MODULENAMEGELID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalModuleNameGelId",
				1,
				"value",
				value,
				IGiKbPubGenFile.MODULENAMEGELID_MIN_VALUE );
		}
		optionalModuleNameGelId = value;
	}

	@Override
	public String getOptionalBasePackageName() {
		return(optionalBasePackageName);
	}

	public void setOptionalBasePackageName( String value ) {
		if( value != null && value.length() > 1024 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setOptionalBasePackageName",
				1,
				"value.length()",
				value.length(),
				1024 );
		}
		optionalBasePackageName = value;
	}

	@Override
	public Long getOptionalBasePackageTenantId() {
		return(optionalBasePackageTenantId);
	}

	@Override
	public void setOptionalBasePackageTenantId( Long value ) {
		if( value < IGiKbPubGenFile.BASEPACKAGETENANTID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalBasePackageTenantId",
				1,
				"value",
				value,
				IGiKbPubGenFile.BASEPACKAGETENANTID_MIN_VALUE );
		}
		optionalBasePackageTenantId = value;
	}

	@Override
	public Long getOptionalBasePackageGelCacheId() {
		return(optionalBasePackageGelCacheId);
	}

	@Override
	public void setOptionalBasePackageGelCacheId( Long value ) {
		if( value < IGiKbPubGenFile.BASEPACKAGEGELCACHEID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalBasePackageGelCacheId",
				1,
				"value",
				value,
				IGiKbPubGenFile.BASEPACKAGEGELCACHEID_MIN_VALUE );
		}
		optionalBasePackageGelCacheId = value;
	}

	@Override
	public Long getOptionalBasePackageGelId() {
		return(optionalBasePackageGelId);
	}

	@Override
	public void setOptionalBasePackageGelId( Long value ) {
		if( value < IGiKbPubGenFile.BASEPACKAGEGELID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalBasePackageGelId",
				1,
				"value",
				value,
				IGiKbPubGenFile.BASEPACKAGEGELID_MIN_VALUE );
		}
		optionalBasePackageGelId = value;
	}

	@Override
	public String getOptionalSubPackageName() {
		return(optionalSubPackageName);
	}

	public void setOptionalSubPackageName( String value ) {
		if( value != null && value.length() > 1024 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setOptionalSubPackageName",
				1,
				"value.length()",
				value.length(),
				1024 );
		}
		optionalSubPackageName = value;
	}

	@Override
	public Long getOptionalSubPackageTenantId() {
		return(optionalSubPackageTenantId);
	}

	@Override
	public void setOptionalSubPackageTenantId( Long value ) {
		if( value < IGiKbPubGenFile.SUBPACKAGETENANTID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalSubPackageTenantId",
				1,
				"value",
				value,
				IGiKbPubGenFile.SUBPACKAGETENANTID_MIN_VALUE );
		}
		optionalSubPackageTenantId = value;
	}

	@Override
	public Long getOptionalSubPackageGelCacheId() {
		return(optionalSubPackageGelCacheId);
	}

	@Override
	public void setOptionalSubPackageGelCacheId( Long value ) {
		if( value < IGiKbPubGenFile.SUBPACKAGEGELCACHEID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalSubPackageGelCacheId",
				1,
				"value",
				value,
				IGiKbPubGenFile.SUBPACKAGEGELCACHEID_MIN_VALUE );
		}
		optionalSubPackageGelCacheId = value;
	}

	@Override
	public Long getOptionalSubPackageGelId() {
		return(optionalSubPackageGelId);
	}

	@Override
	public void setOptionalSubPackageGelId( Long value ) {
		if( value < IGiKbPubGenFile.SUBPACKAGEGELID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalSubPackageGelId",
				1,
				"value",
				value,
				IGiKbPubGenFile.SUBPACKAGEGELID_MIN_VALUE );
		}
		optionalSubPackageGelId = value;
	}

	@Override
	public String getOptionalExpansionClassName() {
		return(optionalExpansionClassName);
	}

	public void setOptionalExpansionClassName( String value ) {
		if( value != null && value.length() > 1024 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setOptionalExpansionClassName",
				1,
				"value.length()",
				value.length(),
				1024 );
		}
		optionalExpansionClassName = value;
	}

	@Override
	public Long getOptionalExpansionClassNameTenantId() {
		return(optionalExpansionClassNameTenantId);
	}

	@Override
	public void setOptionalExpansionClassNameTenantId( Long value ) {
		if( value < IGiKbPubGenFile.EXPANSIONCLASSNAMETENANTID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalExpansionClassNameTenantId",
				1,
				"value",
				value,
				IGiKbPubGenFile.EXPANSIONCLASSNAMETENANTID_MIN_VALUE );
		}
		optionalExpansionClassNameTenantId = value;
	}

	@Override
	public Long getOptionalExpansionClassNameGelCacheId() {
		return(optionalExpansionClassNameGelCacheId);
	}

	@Override
	public void setOptionalExpansionClassNameGelCacheId( Long value ) {
		if( value < IGiKbPubGenFile.EXPANSIONCLASSNAMEGELCACHEID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalExpansionClassNameGelCacheId",
				1,
				"value",
				value,
				IGiKbPubGenFile.EXPANSIONCLASSNAMEGELCACHEID_MIN_VALUE );
		}
		optionalExpansionClassNameGelCacheId = value;
	}

	@Override
	public Long getOptionalExpansionClassNameGelId() {
		return(optionalExpansionClassNameGelId);
	}

	@Override
	public void setOptionalExpansionClassNameGelId( Long value ) {
		if( value < IGiKbPubGenFile.EXPANSIONCLASSNAMEGELID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalExpansionClassNameGelId",
				1,
				"value",
				value,
				IGiKbPubGenFile.EXPANSIONCLASSNAMEGELID_MIN_VALUE );
		}
		optionalExpansionClassNameGelId = value;
	}

	@Override
	public String getOptionalExpansionKeyName() {
		return(optionalExpansionKeyName);
	}

	public void setOptionalExpansionKeyName( String value ) {
		if( value != null && value.length() > 1024 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setOptionalExpansionKeyName",
				1,
				"value.length()",
				value.length(),
				1024 );
		}
		optionalExpansionKeyName = value;
	}

	@Override
	public Long getOptionalExpansionKeyNameTenantId() {
		return(optionalExpansionKeyNameTenantId);
	}

	@Override
	public void setOptionalExpansionKeyNameTenantId( Long value ) {
		if( value < IGiKbPubGenFile.EXPANSIONKEYNAMETENANTID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalExpansionKeyNameTenantId",
				1,
				"value",
				value,
				IGiKbPubGenFile.EXPANSIONKEYNAMETENANTID_MIN_VALUE );
		}
		optionalExpansionKeyNameTenantId = value;
	}

	@Override
	public Long getOptionalExpansionKeyNameGelCacheId() {
		return(optionalExpansionKeyNameGelCacheId);
	}

	@Override
	public void setOptionalExpansionKeyNameGelCacheId( Long value ) {
		if( value < IGiKbPubGenFile.EXPANSIONKEYNAMEGELCACHEID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalExpansionKeyNameGelCacheId",
				1,
				"value",
				value,
				IGiKbPubGenFile.EXPANSIONKEYNAMEGELCACHEID_MIN_VALUE );
		}
		optionalExpansionKeyNameGelCacheId = value;
	}

	@Override
	public Long getOptionalExpansionKeyNameGelId() {
		return(optionalExpansionKeyNameGelId);
	}

	@Override
	public void setOptionalExpansionKeyNameGelId( Long value ) {
		if( value < IGiKbPubGenFile.EXPANSIONKEYNAMEGELID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalExpansionKeyNameGelId",
				1,
				"value",
				value,
				IGiKbPubGenFile.EXPANSIONKEYNAMEGELID_MIN_VALUE );
		}
		optionalExpansionKeyNameGelId = value;
	}

	@Override
	public String getOptionalExpansionFileName() {
		return(optionalExpansionFileName);
	}

	public void setOptionalExpansionFileName( String value ) {
		if( value != null && value.length() > 1024 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setOptionalExpansionFileName",
				1,
				"value.length()",
				value.length(),
				1024 );
		}
		optionalExpansionFileName = value;
	}

	@Override
	public Long getOptionalExpansionFileNameTenantId() {
		return(optionalExpansionFileNameTenantId);
	}

	@Override
	public void setOptionalExpansionFileNameTenantId( Long value ) {
		if( value < IGiKbPubGenFile.EXPANSIONFILENAMETENANTID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalExpansionFileNameTenantId",
				1,
				"value",
				value,
				IGiKbPubGenFile.EXPANSIONFILENAMETENANTID_MIN_VALUE );
		}
		optionalExpansionFileNameTenantId = value;
	}

	@Override
	public Long getOptionalExpansionFileNameGelCacheId() {
		return(optionalExpansionFileNameGelCacheId);
	}

	@Override
	public void setOptionalExpansionFileNameGelCacheId( Long value ) {
		if( value < IGiKbPubGenFile.EXPANSIONFILENAMEGELCACHEID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalExpansionFileNameGelCacheId",
				1,
				"value",
				value,
				IGiKbPubGenFile.EXPANSIONFILENAMEGELCACHEID_MIN_VALUE );
		}
		optionalExpansionFileNameGelCacheId = value;
	}

	@Override
	public Long getOptionalExpansionFileNameGelId() {
		return(optionalExpansionFileNameGelId);
	}

	@Override
	public void setOptionalExpansionFileNameGelId( Long value ) {
		if( value < IGiKbPubGenFile.EXPANSIONFILENAMEGELID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalExpansionFileNameGelId",
				1,
				"value",
				value,
				IGiKbPubGenFile.EXPANSIONFILENAMEGELID_MIN_VALUE );
		}
		optionalExpansionFileNameGelId = value;
	}

	@Override
	public boolean equals( Object obj ) {
		if( obj == null ) {
			return( false );
		}
		else if( obj instanceof IGiKbGenFile rhs ) {
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredCartridgeId() != rhs.getRequiredCartridgeId() ) {
				return( false );
			}
			if( getRequiredItemId() != rhs.getRequiredItemId() ) {
				return( false );
			}
			if( getOptionalGenerateOnce() != null ) {
				if( rhs.getOptionalGenerateOnce() != null ) {
					if( ! getOptionalGenerateOnce().equals( rhs.getOptionalGenerateOnce() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalGenerateOnce() != null ) {
					return( false );
				}
			}
			if( getOptionalSourceBundle() != null ) {
				if( rhs.getOptionalSourceBundle() != null ) {
					if( ! getOptionalSourceBundle().equals( rhs.getOptionalSourceBundle() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSourceBundle() != null ) {
					return( false );
				}
			}
			if( getOptionalSourceBundleTenantId() != null ) {
				if( rhs.getOptionalSourceBundleTenantId() != null ) {
					if( ! getOptionalSourceBundleTenantId().equals( rhs.getOptionalSourceBundleTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSourceBundleTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalSourceBundleGelCacheId() != null ) {
				if( rhs.getOptionalSourceBundleGelCacheId() != null ) {
					if( ! getOptionalSourceBundleGelCacheId().equals( rhs.getOptionalSourceBundleGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSourceBundleGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalSourceBundleGelId() != null ) {
				if( rhs.getOptionalSourceBundleGelId() != null ) {
					if( ! getOptionalSourceBundleGelId().equals( rhs.getOptionalSourceBundleGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSourceBundleGelId() != null ) {
					return( false );
				}
			}
			if( getOptionalModuleName() != null ) {
				if( rhs.getOptionalModuleName() != null ) {
					if( ! getOptionalModuleName().equals( rhs.getOptionalModuleName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalModuleName() != null ) {
					return( false );
				}
			}
			if( getOptionalModuleNameTenantId() != null ) {
				if( rhs.getOptionalModuleNameTenantId() != null ) {
					if( ! getOptionalModuleNameTenantId().equals( rhs.getOptionalModuleNameTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalModuleNameTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalModuleNameGelCacheId() != null ) {
				if( rhs.getOptionalModuleNameGelCacheId() != null ) {
					if( ! getOptionalModuleNameGelCacheId().equals( rhs.getOptionalModuleNameGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalModuleNameGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalModuleNameGelId() != null ) {
				if( rhs.getOptionalModuleNameGelId() != null ) {
					if( ! getOptionalModuleNameGelId().equals( rhs.getOptionalModuleNameGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalModuleNameGelId() != null ) {
					return( false );
				}
			}
			if( getOptionalBasePackageName() != null ) {
				if( rhs.getOptionalBasePackageName() != null ) {
					if( ! getOptionalBasePackageName().equals( rhs.getOptionalBasePackageName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalBasePackageName() != null ) {
					return( false );
				}
			}
			if( getOptionalBasePackageTenantId() != null ) {
				if( rhs.getOptionalBasePackageTenantId() != null ) {
					if( ! getOptionalBasePackageTenantId().equals( rhs.getOptionalBasePackageTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalBasePackageTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalBasePackageGelCacheId() != null ) {
				if( rhs.getOptionalBasePackageGelCacheId() != null ) {
					if( ! getOptionalBasePackageGelCacheId().equals( rhs.getOptionalBasePackageGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalBasePackageGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalBasePackageGelId() != null ) {
				if( rhs.getOptionalBasePackageGelId() != null ) {
					if( ! getOptionalBasePackageGelId().equals( rhs.getOptionalBasePackageGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalBasePackageGelId() != null ) {
					return( false );
				}
			}
			if( getOptionalSubPackageName() != null ) {
				if( rhs.getOptionalSubPackageName() != null ) {
					if( ! getOptionalSubPackageName().equals( rhs.getOptionalSubPackageName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSubPackageName() != null ) {
					return( false );
				}
			}
			if( getOptionalSubPackageTenantId() != null ) {
				if( rhs.getOptionalSubPackageTenantId() != null ) {
					if( ! getOptionalSubPackageTenantId().equals( rhs.getOptionalSubPackageTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSubPackageTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalSubPackageGelCacheId() != null ) {
				if( rhs.getOptionalSubPackageGelCacheId() != null ) {
					if( ! getOptionalSubPackageGelCacheId().equals( rhs.getOptionalSubPackageGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSubPackageGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalSubPackageGelId() != null ) {
				if( rhs.getOptionalSubPackageGelId() != null ) {
					if( ! getOptionalSubPackageGelId().equals( rhs.getOptionalSubPackageGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSubPackageGelId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionClassName() != null ) {
				if( rhs.getOptionalExpansionClassName() != null ) {
					if( ! getOptionalExpansionClassName().equals( rhs.getOptionalExpansionClassName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionClassName() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionClassNameTenantId() != null ) {
				if( rhs.getOptionalExpansionClassNameTenantId() != null ) {
					if( ! getOptionalExpansionClassNameTenantId().equals( rhs.getOptionalExpansionClassNameTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionClassNameTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionClassNameGelCacheId() != null ) {
				if( rhs.getOptionalExpansionClassNameGelCacheId() != null ) {
					if( ! getOptionalExpansionClassNameGelCacheId().equals( rhs.getOptionalExpansionClassNameGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionClassNameGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionClassNameGelId() != null ) {
				if( rhs.getOptionalExpansionClassNameGelId() != null ) {
					if( ! getOptionalExpansionClassNameGelId().equals( rhs.getOptionalExpansionClassNameGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionClassNameGelId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionKeyName() != null ) {
				if( rhs.getOptionalExpansionKeyName() != null ) {
					if( ! getOptionalExpansionKeyName().equals( rhs.getOptionalExpansionKeyName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyName() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionKeyNameTenantId() != null ) {
				if( rhs.getOptionalExpansionKeyNameTenantId() != null ) {
					if( ! getOptionalExpansionKeyNameTenantId().equals( rhs.getOptionalExpansionKeyNameTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyNameTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionKeyNameGelCacheId() != null ) {
				if( rhs.getOptionalExpansionKeyNameGelCacheId() != null ) {
					if( ! getOptionalExpansionKeyNameGelCacheId().equals( rhs.getOptionalExpansionKeyNameGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyNameGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionKeyNameGelId() != null ) {
				if( rhs.getOptionalExpansionKeyNameGelId() != null ) {
					if( ! getOptionalExpansionKeyNameGelId().equals( rhs.getOptionalExpansionKeyNameGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyNameGelId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionFileName() != null ) {
				if( rhs.getOptionalExpansionFileName() != null ) {
					if( ! getOptionalExpansionFileName().equals( rhs.getOptionalExpansionFileName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileName() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionFileNameTenantId() != null ) {
				if( rhs.getOptionalExpansionFileNameTenantId() != null ) {
					if( ! getOptionalExpansionFileNameTenantId().equals( rhs.getOptionalExpansionFileNameTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionFileNameGelCacheId() != null ) {
				if( rhs.getOptionalExpansionFileNameGelCacheId() != null ) {
					if( ! getOptionalExpansionFileNameGelCacheId().equals( rhs.getOptionalExpansionFileNameGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionFileNameGelId() != null ) {
				if( rhs.getOptionalExpansionFileNameGelId() != null ) {
					if( ! getOptionalExpansionFileNameGelId().equals( rhs.getOptionalExpansionFileNameGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameGelId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbGenFileH rhs ) {
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredCartridgeId() != rhs.getRequiredCartridgeId() ) {
				return( false );
			}
			if( getRequiredItemId() != rhs.getRequiredItemId() ) {
				return( false );
			}
			if( getOptionalGenerateOnce() != null ) {
				if( rhs.getOptionalGenerateOnce() != null ) {
					if( ! getOptionalGenerateOnce().equals( rhs.getOptionalGenerateOnce() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalGenerateOnce() != null ) {
					return( false );
				}
			}
			if( getOptionalSourceBundle() != null ) {
				if( rhs.getOptionalSourceBundle() != null ) {
					if( ! getOptionalSourceBundle().equals( rhs.getOptionalSourceBundle() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSourceBundle() != null ) {
					return( false );
				}
			}
			if( getOptionalSourceBundleTenantId() != null ) {
				if( rhs.getOptionalSourceBundleTenantId() != null ) {
					if( ! getOptionalSourceBundleTenantId().equals( rhs.getOptionalSourceBundleTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSourceBundleTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalSourceBundleGelCacheId() != null ) {
				if( rhs.getOptionalSourceBundleGelCacheId() != null ) {
					if( ! getOptionalSourceBundleGelCacheId().equals( rhs.getOptionalSourceBundleGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSourceBundleGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalSourceBundleGelId() != null ) {
				if( rhs.getOptionalSourceBundleGelId() != null ) {
					if( ! getOptionalSourceBundleGelId().equals( rhs.getOptionalSourceBundleGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSourceBundleGelId() != null ) {
					return( false );
				}
			}
			if( getOptionalModuleName() != null ) {
				if( rhs.getOptionalModuleName() != null ) {
					if( ! getOptionalModuleName().equals( rhs.getOptionalModuleName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalModuleName() != null ) {
					return( false );
				}
			}
			if( getOptionalModuleNameTenantId() != null ) {
				if( rhs.getOptionalModuleNameTenantId() != null ) {
					if( ! getOptionalModuleNameTenantId().equals( rhs.getOptionalModuleNameTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalModuleNameTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalModuleNameGelCacheId() != null ) {
				if( rhs.getOptionalModuleNameGelCacheId() != null ) {
					if( ! getOptionalModuleNameGelCacheId().equals( rhs.getOptionalModuleNameGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalModuleNameGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalModuleNameGelId() != null ) {
				if( rhs.getOptionalModuleNameGelId() != null ) {
					if( ! getOptionalModuleNameGelId().equals( rhs.getOptionalModuleNameGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalModuleNameGelId() != null ) {
					return( false );
				}
			}
			if( getOptionalBasePackageName() != null ) {
				if( rhs.getOptionalBasePackageName() != null ) {
					if( ! getOptionalBasePackageName().equals( rhs.getOptionalBasePackageName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalBasePackageName() != null ) {
					return( false );
				}
			}
			if( getOptionalBasePackageTenantId() != null ) {
				if( rhs.getOptionalBasePackageTenantId() != null ) {
					if( ! getOptionalBasePackageTenantId().equals( rhs.getOptionalBasePackageTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalBasePackageTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalBasePackageGelCacheId() != null ) {
				if( rhs.getOptionalBasePackageGelCacheId() != null ) {
					if( ! getOptionalBasePackageGelCacheId().equals( rhs.getOptionalBasePackageGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalBasePackageGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalBasePackageGelId() != null ) {
				if( rhs.getOptionalBasePackageGelId() != null ) {
					if( ! getOptionalBasePackageGelId().equals( rhs.getOptionalBasePackageGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalBasePackageGelId() != null ) {
					return( false );
				}
			}
			if( getOptionalSubPackageName() != null ) {
				if( rhs.getOptionalSubPackageName() != null ) {
					if( ! getOptionalSubPackageName().equals( rhs.getOptionalSubPackageName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSubPackageName() != null ) {
					return( false );
				}
			}
			if( getOptionalSubPackageTenantId() != null ) {
				if( rhs.getOptionalSubPackageTenantId() != null ) {
					if( ! getOptionalSubPackageTenantId().equals( rhs.getOptionalSubPackageTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSubPackageTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalSubPackageGelCacheId() != null ) {
				if( rhs.getOptionalSubPackageGelCacheId() != null ) {
					if( ! getOptionalSubPackageGelCacheId().equals( rhs.getOptionalSubPackageGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSubPackageGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalSubPackageGelId() != null ) {
				if( rhs.getOptionalSubPackageGelId() != null ) {
					if( ! getOptionalSubPackageGelId().equals( rhs.getOptionalSubPackageGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSubPackageGelId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionClassName() != null ) {
				if( rhs.getOptionalExpansionClassName() != null ) {
					if( ! getOptionalExpansionClassName().equals( rhs.getOptionalExpansionClassName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionClassName() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionClassNameTenantId() != null ) {
				if( rhs.getOptionalExpansionClassNameTenantId() != null ) {
					if( ! getOptionalExpansionClassNameTenantId().equals( rhs.getOptionalExpansionClassNameTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionClassNameTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionClassNameGelCacheId() != null ) {
				if( rhs.getOptionalExpansionClassNameGelCacheId() != null ) {
					if( ! getOptionalExpansionClassNameGelCacheId().equals( rhs.getOptionalExpansionClassNameGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionClassNameGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionClassNameGelId() != null ) {
				if( rhs.getOptionalExpansionClassNameGelId() != null ) {
					if( ! getOptionalExpansionClassNameGelId().equals( rhs.getOptionalExpansionClassNameGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionClassNameGelId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionKeyName() != null ) {
				if( rhs.getOptionalExpansionKeyName() != null ) {
					if( ! getOptionalExpansionKeyName().equals( rhs.getOptionalExpansionKeyName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyName() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionKeyNameTenantId() != null ) {
				if( rhs.getOptionalExpansionKeyNameTenantId() != null ) {
					if( ! getOptionalExpansionKeyNameTenantId().equals( rhs.getOptionalExpansionKeyNameTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyNameTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionKeyNameGelCacheId() != null ) {
				if( rhs.getOptionalExpansionKeyNameGelCacheId() != null ) {
					if( ! getOptionalExpansionKeyNameGelCacheId().equals( rhs.getOptionalExpansionKeyNameGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyNameGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionKeyNameGelId() != null ) {
				if( rhs.getOptionalExpansionKeyNameGelId() != null ) {
					if( ! getOptionalExpansionKeyNameGelId().equals( rhs.getOptionalExpansionKeyNameGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyNameGelId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionFileName() != null ) {
				if( rhs.getOptionalExpansionFileName() != null ) {
					if( ! getOptionalExpansionFileName().equals( rhs.getOptionalExpansionFileName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileName() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionFileNameTenantId() != null ) {
				if( rhs.getOptionalExpansionFileNameTenantId() != null ) {
					if( ! getOptionalExpansionFileNameTenantId().equals( rhs.getOptionalExpansionFileNameTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionFileNameGelCacheId() != null ) {
				if( rhs.getOptionalExpansionFileNameGelCacheId() != null ) {
					if( ! getOptionalExpansionFileNameGelCacheId().equals( rhs.getOptionalExpansionFileNameGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionFileNameGelId() != null ) {
				if( rhs.getOptionalExpansionFileNameGelId() != null ) {
					if( ! getOptionalExpansionFileNameGelId().equals( rhs.getOptionalExpansionFileNameGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameGelId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbGenItemHPKey ) {
			IGiKbGenItemHPKey rhs = (IGiKbGenItemHPKey)obj;
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredCartridgeId() != rhs.getRequiredCartridgeId() ) {
				return( false );
			}
			if( getRequiredItemId() != rhs.getRequiredItemId() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbGenFileByXSrcBundleKey rhs ) {
			if( getOptionalSourceBundleTenantId() != null ) {
				if( rhs.getOptionalSourceBundleTenantId() != null ) {
					if( ! getOptionalSourceBundleTenantId().equals( rhs.getOptionalSourceBundleTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSourceBundleTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalSourceBundleGelCacheId() != null ) {
				if( rhs.getOptionalSourceBundleGelCacheId() != null ) {
					if( ! getOptionalSourceBundleGelCacheId().equals( rhs.getOptionalSourceBundleGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSourceBundleGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalSourceBundleGelId() != null ) {
				if( rhs.getOptionalSourceBundleGelId() != null ) {
					if( ! getOptionalSourceBundleGelId().equals( rhs.getOptionalSourceBundleGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSourceBundleGelId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbGenFileByXModNameKey rhs ) {
			if( getOptionalModuleNameTenantId() != null ) {
				if( rhs.getOptionalModuleNameTenantId() != null ) {
					if( ! getOptionalModuleNameTenantId().equals( rhs.getOptionalModuleNameTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalModuleNameTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalModuleNameGelCacheId() != null ) {
				if( rhs.getOptionalModuleNameGelCacheId() != null ) {
					if( ! getOptionalModuleNameGelCacheId().equals( rhs.getOptionalModuleNameGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalModuleNameGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalModuleNameGelId() != null ) {
				if( rhs.getOptionalModuleNameGelId() != null ) {
					if( ! getOptionalModuleNameGelId().equals( rhs.getOptionalModuleNameGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalModuleNameGelId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbGenFileByXBasePkgKey rhs ) {
			if( getOptionalBasePackageTenantId() != null ) {
				if( rhs.getOptionalBasePackageTenantId() != null ) {
					if( ! getOptionalBasePackageTenantId().equals( rhs.getOptionalBasePackageTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalBasePackageTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalBasePackageGelCacheId() != null ) {
				if( rhs.getOptionalBasePackageGelCacheId() != null ) {
					if( ! getOptionalBasePackageGelCacheId().equals( rhs.getOptionalBasePackageGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalBasePackageGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalBasePackageGelId() != null ) {
				if( rhs.getOptionalBasePackageGelId() != null ) {
					if( ! getOptionalBasePackageGelId().equals( rhs.getOptionalBasePackageGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalBasePackageGelId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbGenFileByXSubPkgKey rhs ) {
			if( getOptionalSubPackageTenantId() != null ) {
				if( rhs.getOptionalSubPackageTenantId() != null ) {
					if( ! getOptionalSubPackageTenantId().equals( rhs.getOptionalSubPackageTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSubPackageTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalSubPackageGelCacheId() != null ) {
				if( rhs.getOptionalSubPackageGelCacheId() != null ) {
					if( ! getOptionalSubPackageGelCacheId().equals( rhs.getOptionalSubPackageGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSubPackageGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalSubPackageGelId() != null ) {
				if( rhs.getOptionalSubPackageGelId() != null ) {
					if( ! getOptionalSubPackageGelId().equals( rhs.getOptionalSubPackageGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSubPackageGelId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbGenFileByXExpClsNameKey rhs ) {
			if( getOptionalExpansionClassNameTenantId() != null ) {
				if( rhs.getOptionalExpansionClassNameTenantId() != null ) {
					if( ! getOptionalExpansionClassNameTenantId().equals( rhs.getOptionalExpansionClassNameTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionClassNameTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionClassNameGelCacheId() != null ) {
				if( rhs.getOptionalExpansionClassNameGelCacheId() != null ) {
					if( ! getOptionalExpansionClassNameGelCacheId().equals( rhs.getOptionalExpansionClassNameGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionClassNameGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionClassNameGelId() != null ) {
				if( rhs.getOptionalExpansionClassNameGelId() != null ) {
					if( ! getOptionalExpansionClassNameGelId().equals( rhs.getOptionalExpansionClassNameGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionClassNameGelId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbGenFileByXExpKeyNameKey rhs ) {
			if( getOptionalExpansionKeyNameTenantId() != null ) {
				if( rhs.getOptionalExpansionKeyNameTenantId() != null ) {
					if( ! getOptionalExpansionKeyNameTenantId().equals( rhs.getOptionalExpansionKeyNameTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyNameTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionKeyNameGelCacheId() != null ) {
				if( rhs.getOptionalExpansionKeyNameGelCacheId() != null ) {
					if( ! getOptionalExpansionKeyNameGelCacheId().equals( rhs.getOptionalExpansionKeyNameGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyNameGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionKeyNameGelId() != null ) {
				if( rhs.getOptionalExpansionKeyNameGelId() != null ) {
					if( ! getOptionalExpansionKeyNameGelId().equals( rhs.getOptionalExpansionKeyNameGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyNameGelId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbGenFileByXExpFileNameKey rhs ) {
			if( getOptionalExpansionFileNameTenantId() != null ) {
				if( rhs.getOptionalExpansionFileNameTenantId() != null ) {
					if( ! getOptionalExpansionFileNameTenantId().equals( rhs.getOptionalExpansionFileNameTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionFileNameGelCacheId() != null ) {
				if( rhs.getOptionalExpansionFileNameGelCacheId() != null ) {
					if( ! getOptionalExpansionFileNameGelCacheId().equals( rhs.getOptionalExpansionFileNameGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionFileNameGelId() != null ) {
				if( rhs.getOptionalExpansionFileNameGelId() != null ) {
					if( ! getOptionalExpansionFileNameGelId().equals( rhs.getOptionalExpansionFileNameGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameGelId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbProtGenFile rhs ) {
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredCartridgeId() != rhs.getRequiredCartridgeId() ) {
				return( false );
			}
			if( getRequiredItemId() != rhs.getRequiredItemId() ) {
				return( false );
			}
			if( getOptionalGenerateOnce() != null ) {
				if( rhs.getOptionalGenerateOnce() != null ) {
					if( ! getOptionalGenerateOnce().equals( rhs.getOptionalGenerateOnce() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalGenerateOnce() != null ) {
					return( false );
				}
			}
			if( getOptionalSourceBundle() != null ) {
				if( rhs.getOptionalSourceBundle() != null ) {
					if( ! getOptionalSourceBundle().equals( rhs.getOptionalSourceBundle() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSourceBundle() != null ) {
					return( false );
				}
			}
			if( getOptionalSourceBundleTenantId() != null ) {
				if( rhs.getOptionalSourceBundleTenantId() != null ) {
					if( ! getOptionalSourceBundleTenantId().equals( rhs.getOptionalSourceBundleTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSourceBundleTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalSourceBundleGelCacheId() != null ) {
				if( rhs.getOptionalSourceBundleGelCacheId() != null ) {
					if( ! getOptionalSourceBundleGelCacheId().equals( rhs.getOptionalSourceBundleGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSourceBundleGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalSourceBundleGelId() != null ) {
				if( rhs.getOptionalSourceBundleGelId() != null ) {
					if( ! getOptionalSourceBundleGelId().equals( rhs.getOptionalSourceBundleGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSourceBundleGelId() != null ) {
					return( false );
				}
			}
			if( getOptionalModuleName() != null ) {
				if( rhs.getOptionalModuleName() != null ) {
					if( ! getOptionalModuleName().equals( rhs.getOptionalModuleName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalModuleName() != null ) {
					return( false );
				}
			}
			if( getOptionalModuleNameTenantId() != null ) {
				if( rhs.getOptionalModuleNameTenantId() != null ) {
					if( ! getOptionalModuleNameTenantId().equals( rhs.getOptionalModuleNameTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalModuleNameTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalModuleNameGelCacheId() != null ) {
				if( rhs.getOptionalModuleNameGelCacheId() != null ) {
					if( ! getOptionalModuleNameGelCacheId().equals( rhs.getOptionalModuleNameGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalModuleNameGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalModuleNameGelId() != null ) {
				if( rhs.getOptionalModuleNameGelId() != null ) {
					if( ! getOptionalModuleNameGelId().equals( rhs.getOptionalModuleNameGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalModuleNameGelId() != null ) {
					return( false );
				}
			}
			if( getOptionalBasePackageName() != null ) {
				if( rhs.getOptionalBasePackageName() != null ) {
					if( ! getOptionalBasePackageName().equals( rhs.getOptionalBasePackageName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalBasePackageName() != null ) {
					return( false );
				}
			}
			if( getOptionalBasePackageTenantId() != null ) {
				if( rhs.getOptionalBasePackageTenantId() != null ) {
					if( ! getOptionalBasePackageTenantId().equals( rhs.getOptionalBasePackageTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalBasePackageTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalBasePackageGelCacheId() != null ) {
				if( rhs.getOptionalBasePackageGelCacheId() != null ) {
					if( ! getOptionalBasePackageGelCacheId().equals( rhs.getOptionalBasePackageGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalBasePackageGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalBasePackageGelId() != null ) {
				if( rhs.getOptionalBasePackageGelId() != null ) {
					if( ! getOptionalBasePackageGelId().equals( rhs.getOptionalBasePackageGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalBasePackageGelId() != null ) {
					return( false );
				}
			}
			if( getOptionalSubPackageName() != null ) {
				if( rhs.getOptionalSubPackageName() != null ) {
					if( ! getOptionalSubPackageName().equals( rhs.getOptionalSubPackageName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSubPackageName() != null ) {
					return( false );
				}
			}
			if( getOptionalSubPackageTenantId() != null ) {
				if( rhs.getOptionalSubPackageTenantId() != null ) {
					if( ! getOptionalSubPackageTenantId().equals( rhs.getOptionalSubPackageTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSubPackageTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalSubPackageGelCacheId() != null ) {
				if( rhs.getOptionalSubPackageGelCacheId() != null ) {
					if( ! getOptionalSubPackageGelCacheId().equals( rhs.getOptionalSubPackageGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSubPackageGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalSubPackageGelId() != null ) {
				if( rhs.getOptionalSubPackageGelId() != null ) {
					if( ! getOptionalSubPackageGelId().equals( rhs.getOptionalSubPackageGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSubPackageGelId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionClassName() != null ) {
				if( rhs.getOptionalExpansionClassName() != null ) {
					if( ! getOptionalExpansionClassName().equals( rhs.getOptionalExpansionClassName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionClassName() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionClassNameTenantId() != null ) {
				if( rhs.getOptionalExpansionClassNameTenantId() != null ) {
					if( ! getOptionalExpansionClassNameTenantId().equals( rhs.getOptionalExpansionClassNameTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionClassNameTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionClassNameGelCacheId() != null ) {
				if( rhs.getOptionalExpansionClassNameGelCacheId() != null ) {
					if( ! getOptionalExpansionClassNameGelCacheId().equals( rhs.getOptionalExpansionClassNameGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionClassNameGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionClassNameGelId() != null ) {
				if( rhs.getOptionalExpansionClassNameGelId() != null ) {
					if( ! getOptionalExpansionClassNameGelId().equals( rhs.getOptionalExpansionClassNameGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionClassNameGelId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionKeyName() != null ) {
				if( rhs.getOptionalExpansionKeyName() != null ) {
					if( ! getOptionalExpansionKeyName().equals( rhs.getOptionalExpansionKeyName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyName() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionKeyNameTenantId() != null ) {
				if( rhs.getOptionalExpansionKeyNameTenantId() != null ) {
					if( ! getOptionalExpansionKeyNameTenantId().equals( rhs.getOptionalExpansionKeyNameTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyNameTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionKeyNameGelCacheId() != null ) {
				if( rhs.getOptionalExpansionKeyNameGelCacheId() != null ) {
					if( ! getOptionalExpansionKeyNameGelCacheId().equals( rhs.getOptionalExpansionKeyNameGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyNameGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionKeyNameGelId() != null ) {
				if( rhs.getOptionalExpansionKeyNameGelId() != null ) {
					if( ! getOptionalExpansionKeyNameGelId().equals( rhs.getOptionalExpansionKeyNameGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyNameGelId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionFileName() != null ) {
				if( rhs.getOptionalExpansionFileName() != null ) {
					if( ! getOptionalExpansionFileName().equals( rhs.getOptionalExpansionFileName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileName() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionFileNameTenantId() != null ) {
				if( rhs.getOptionalExpansionFileNameTenantId() != null ) {
					if( ! getOptionalExpansionFileNameTenantId().equals( rhs.getOptionalExpansionFileNameTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionFileNameGelCacheId() != null ) {
				if( rhs.getOptionalExpansionFileNameGelCacheId() != null ) {
					if( ! getOptionalExpansionFileNameGelCacheId().equals( rhs.getOptionalExpansionFileNameGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionFileNameGelId() != null ) {
				if( rhs.getOptionalExpansionFileNameGelId() != null ) {
					if( ! getOptionalExpansionFileNameGelId().equals( rhs.getOptionalExpansionFileNameGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameGelId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbProtGenFileH rhs ) {
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredCartridgeId() != rhs.getRequiredCartridgeId() ) {
				return( false );
			}
			if( getRequiredItemId() != rhs.getRequiredItemId() ) {
				return( false );
			}
			if( getOptionalGenerateOnce() != null ) {
				if( rhs.getOptionalGenerateOnce() != null ) {
					if( ! getOptionalGenerateOnce().equals( rhs.getOptionalGenerateOnce() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalGenerateOnce() != null ) {
					return( false );
				}
			}
			if( getOptionalSourceBundle() != null ) {
				if( rhs.getOptionalSourceBundle() != null ) {
					if( ! getOptionalSourceBundle().equals( rhs.getOptionalSourceBundle() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSourceBundle() != null ) {
					return( false );
				}
			}
			if( getOptionalSourceBundleTenantId() != null ) {
				if( rhs.getOptionalSourceBundleTenantId() != null ) {
					if( ! getOptionalSourceBundleTenantId().equals( rhs.getOptionalSourceBundleTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSourceBundleTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalSourceBundleGelCacheId() != null ) {
				if( rhs.getOptionalSourceBundleGelCacheId() != null ) {
					if( ! getOptionalSourceBundleGelCacheId().equals( rhs.getOptionalSourceBundleGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSourceBundleGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalSourceBundleGelId() != null ) {
				if( rhs.getOptionalSourceBundleGelId() != null ) {
					if( ! getOptionalSourceBundleGelId().equals( rhs.getOptionalSourceBundleGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSourceBundleGelId() != null ) {
					return( false );
				}
			}
			if( getOptionalModuleName() != null ) {
				if( rhs.getOptionalModuleName() != null ) {
					if( ! getOptionalModuleName().equals( rhs.getOptionalModuleName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalModuleName() != null ) {
					return( false );
				}
			}
			if( getOptionalModuleNameTenantId() != null ) {
				if( rhs.getOptionalModuleNameTenantId() != null ) {
					if( ! getOptionalModuleNameTenantId().equals( rhs.getOptionalModuleNameTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalModuleNameTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalModuleNameGelCacheId() != null ) {
				if( rhs.getOptionalModuleNameGelCacheId() != null ) {
					if( ! getOptionalModuleNameGelCacheId().equals( rhs.getOptionalModuleNameGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalModuleNameGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalModuleNameGelId() != null ) {
				if( rhs.getOptionalModuleNameGelId() != null ) {
					if( ! getOptionalModuleNameGelId().equals( rhs.getOptionalModuleNameGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalModuleNameGelId() != null ) {
					return( false );
				}
			}
			if( getOptionalBasePackageName() != null ) {
				if( rhs.getOptionalBasePackageName() != null ) {
					if( ! getOptionalBasePackageName().equals( rhs.getOptionalBasePackageName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalBasePackageName() != null ) {
					return( false );
				}
			}
			if( getOptionalBasePackageTenantId() != null ) {
				if( rhs.getOptionalBasePackageTenantId() != null ) {
					if( ! getOptionalBasePackageTenantId().equals( rhs.getOptionalBasePackageTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalBasePackageTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalBasePackageGelCacheId() != null ) {
				if( rhs.getOptionalBasePackageGelCacheId() != null ) {
					if( ! getOptionalBasePackageGelCacheId().equals( rhs.getOptionalBasePackageGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalBasePackageGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalBasePackageGelId() != null ) {
				if( rhs.getOptionalBasePackageGelId() != null ) {
					if( ! getOptionalBasePackageGelId().equals( rhs.getOptionalBasePackageGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalBasePackageGelId() != null ) {
					return( false );
				}
			}
			if( getOptionalSubPackageName() != null ) {
				if( rhs.getOptionalSubPackageName() != null ) {
					if( ! getOptionalSubPackageName().equals( rhs.getOptionalSubPackageName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSubPackageName() != null ) {
					return( false );
				}
			}
			if( getOptionalSubPackageTenantId() != null ) {
				if( rhs.getOptionalSubPackageTenantId() != null ) {
					if( ! getOptionalSubPackageTenantId().equals( rhs.getOptionalSubPackageTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSubPackageTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalSubPackageGelCacheId() != null ) {
				if( rhs.getOptionalSubPackageGelCacheId() != null ) {
					if( ! getOptionalSubPackageGelCacheId().equals( rhs.getOptionalSubPackageGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSubPackageGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalSubPackageGelId() != null ) {
				if( rhs.getOptionalSubPackageGelId() != null ) {
					if( ! getOptionalSubPackageGelId().equals( rhs.getOptionalSubPackageGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSubPackageGelId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionClassName() != null ) {
				if( rhs.getOptionalExpansionClassName() != null ) {
					if( ! getOptionalExpansionClassName().equals( rhs.getOptionalExpansionClassName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionClassName() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionClassNameTenantId() != null ) {
				if( rhs.getOptionalExpansionClassNameTenantId() != null ) {
					if( ! getOptionalExpansionClassNameTenantId().equals( rhs.getOptionalExpansionClassNameTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionClassNameTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionClassNameGelCacheId() != null ) {
				if( rhs.getOptionalExpansionClassNameGelCacheId() != null ) {
					if( ! getOptionalExpansionClassNameGelCacheId().equals( rhs.getOptionalExpansionClassNameGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionClassNameGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionClassNameGelId() != null ) {
				if( rhs.getOptionalExpansionClassNameGelId() != null ) {
					if( ! getOptionalExpansionClassNameGelId().equals( rhs.getOptionalExpansionClassNameGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionClassNameGelId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionKeyName() != null ) {
				if( rhs.getOptionalExpansionKeyName() != null ) {
					if( ! getOptionalExpansionKeyName().equals( rhs.getOptionalExpansionKeyName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyName() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionKeyNameTenantId() != null ) {
				if( rhs.getOptionalExpansionKeyNameTenantId() != null ) {
					if( ! getOptionalExpansionKeyNameTenantId().equals( rhs.getOptionalExpansionKeyNameTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyNameTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionKeyNameGelCacheId() != null ) {
				if( rhs.getOptionalExpansionKeyNameGelCacheId() != null ) {
					if( ! getOptionalExpansionKeyNameGelCacheId().equals( rhs.getOptionalExpansionKeyNameGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyNameGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionKeyNameGelId() != null ) {
				if( rhs.getOptionalExpansionKeyNameGelId() != null ) {
					if( ! getOptionalExpansionKeyNameGelId().equals( rhs.getOptionalExpansionKeyNameGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyNameGelId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionFileName() != null ) {
				if( rhs.getOptionalExpansionFileName() != null ) {
					if( ! getOptionalExpansionFileName().equals( rhs.getOptionalExpansionFileName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileName() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionFileNameTenantId() != null ) {
				if( rhs.getOptionalExpansionFileNameTenantId() != null ) {
					if( ! getOptionalExpansionFileNameTenantId().equals( rhs.getOptionalExpansionFileNameTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionFileNameGelCacheId() != null ) {
				if( rhs.getOptionalExpansionFileNameGelCacheId() != null ) {
					if( ! getOptionalExpansionFileNameGelCacheId().equals( rhs.getOptionalExpansionFileNameGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionFileNameGelId() != null ) {
				if( rhs.getOptionalExpansionFileNameGelId() != null ) {
					if( ! getOptionalExpansionFileNameGelId().equals( rhs.getOptionalExpansionFileNameGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameGelId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbProtGenItemHPKey rhs ) {
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredCartridgeId() != rhs.getRequiredCartridgeId() ) {
				return( false );
			}
			if( getRequiredItemId() != rhs.getRequiredItemId() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbGenFileByXSrcBundleKey rhs ) {
			if( getOptionalSourceBundleTenantId() != null ) {
				if( rhs.getOptionalSourceBundleTenantId() != null ) {
					if( ! getOptionalSourceBundleTenantId().equals( rhs.getOptionalSourceBundleTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSourceBundleTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalSourceBundleGelCacheId() != null ) {
				if( rhs.getOptionalSourceBundleGelCacheId() != null ) {
					if( ! getOptionalSourceBundleGelCacheId().equals( rhs.getOptionalSourceBundleGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSourceBundleGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalSourceBundleGelId() != null ) {
				if( rhs.getOptionalSourceBundleGelId() != null ) {
					if( ! getOptionalSourceBundleGelId().equals( rhs.getOptionalSourceBundleGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSourceBundleGelId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbGenFileByXModNameKey rhs ) {
			if( getOptionalModuleNameTenantId() != null ) {
				if( rhs.getOptionalModuleNameTenantId() != null ) {
					if( ! getOptionalModuleNameTenantId().equals( rhs.getOptionalModuleNameTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalModuleNameTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalModuleNameGelCacheId() != null ) {
				if( rhs.getOptionalModuleNameGelCacheId() != null ) {
					if( ! getOptionalModuleNameGelCacheId().equals( rhs.getOptionalModuleNameGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalModuleNameGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalModuleNameGelId() != null ) {
				if( rhs.getOptionalModuleNameGelId() != null ) {
					if( ! getOptionalModuleNameGelId().equals( rhs.getOptionalModuleNameGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalModuleNameGelId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbGenFileByXBasePkgKey rhs ) {
			if( getOptionalBasePackageTenantId() != null ) {
				if( rhs.getOptionalBasePackageTenantId() != null ) {
					if( ! getOptionalBasePackageTenantId().equals( rhs.getOptionalBasePackageTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalBasePackageTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalBasePackageGelCacheId() != null ) {
				if( rhs.getOptionalBasePackageGelCacheId() != null ) {
					if( ! getOptionalBasePackageGelCacheId().equals( rhs.getOptionalBasePackageGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalBasePackageGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalBasePackageGelId() != null ) {
				if( rhs.getOptionalBasePackageGelId() != null ) {
					if( ! getOptionalBasePackageGelId().equals( rhs.getOptionalBasePackageGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalBasePackageGelId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbGenFileByXSubPkgKey rhs ) {
			if( getOptionalSubPackageTenantId() != null ) {
				if( rhs.getOptionalSubPackageTenantId() != null ) {
					if( ! getOptionalSubPackageTenantId().equals( rhs.getOptionalSubPackageTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSubPackageTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalSubPackageGelCacheId() != null ) {
				if( rhs.getOptionalSubPackageGelCacheId() != null ) {
					if( ! getOptionalSubPackageGelCacheId().equals( rhs.getOptionalSubPackageGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSubPackageGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalSubPackageGelId() != null ) {
				if( rhs.getOptionalSubPackageGelId() != null ) {
					if( ! getOptionalSubPackageGelId().equals( rhs.getOptionalSubPackageGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSubPackageGelId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbGenFileByXExpClsNameKey rhs ) {
			if( getOptionalExpansionClassNameTenantId() != null ) {
				if( rhs.getOptionalExpansionClassNameTenantId() != null ) {
					if( ! getOptionalExpansionClassNameTenantId().equals( rhs.getOptionalExpansionClassNameTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionClassNameTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionClassNameGelCacheId() != null ) {
				if( rhs.getOptionalExpansionClassNameGelCacheId() != null ) {
					if( ! getOptionalExpansionClassNameGelCacheId().equals( rhs.getOptionalExpansionClassNameGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionClassNameGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionClassNameGelId() != null ) {
				if( rhs.getOptionalExpansionClassNameGelId() != null ) {
					if( ! getOptionalExpansionClassNameGelId().equals( rhs.getOptionalExpansionClassNameGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionClassNameGelId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbGenFileByXExpKeyNameKey rhs ) {
			if( getOptionalExpansionKeyNameTenantId() != null ) {
				if( rhs.getOptionalExpansionKeyNameTenantId() != null ) {
					if( ! getOptionalExpansionKeyNameTenantId().equals( rhs.getOptionalExpansionKeyNameTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyNameTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionKeyNameGelCacheId() != null ) {
				if( rhs.getOptionalExpansionKeyNameGelCacheId() != null ) {
					if( ! getOptionalExpansionKeyNameGelCacheId().equals( rhs.getOptionalExpansionKeyNameGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyNameGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionKeyNameGelId() != null ) {
				if( rhs.getOptionalExpansionKeyNameGelId() != null ) {
					if( ! getOptionalExpansionKeyNameGelId().equals( rhs.getOptionalExpansionKeyNameGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyNameGelId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbGenFileByXExpFileNameKey rhs ) {
			if( getOptionalExpansionFileNameTenantId() != null ) {
				if( rhs.getOptionalExpansionFileNameTenantId() != null ) {
					if( ! getOptionalExpansionFileNameTenantId().equals( rhs.getOptionalExpansionFileNameTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionFileNameGelCacheId() != null ) {
				if( rhs.getOptionalExpansionFileNameGelCacheId() != null ) {
					if( ! getOptionalExpansionFileNameGelCacheId().equals( rhs.getOptionalExpansionFileNameGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionFileNameGelId() != null ) {
				if( rhs.getOptionalExpansionFileNameGelId() != null ) {
					if( ! getOptionalExpansionFileNameGelId().equals( rhs.getOptionalExpansionFileNameGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameGelId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbPubGenFile rhs ) {
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredCartridgeId() != rhs.getRequiredCartridgeId() ) {
				return( false );
			}
			if( getRequiredItemId() != rhs.getRequiredItemId() ) {
				return( false );
			}
			if( getOptionalGenerateOnce() != null ) {
				if( rhs.getOptionalGenerateOnce() != null ) {
					if( ! getOptionalGenerateOnce().equals( rhs.getOptionalGenerateOnce() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalGenerateOnce() != null ) {
					return( false );
				}
			}
			if( getOptionalSourceBundle() != null ) {
				if( rhs.getOptionalSourceBundle() != null ) {
					if( ! getOptionalSourceBundle().equals( rhs.getOptionalSourceBundle() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSourceBundle() != null ) {
					return( false );
				}
			}
			if( getOptionalSourceBundleTenantId() != null ) {
				if( rhs.getOptionalSourceBundleTenantId() != null ) {
					if( ! getOptionalSourceBundleTenantId().equals( rhs.getOptionalSourceBundleTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSourceBundleTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalSourceBundleGelCacheId() != null ) {
				if( rhs.getOptionalSourceBundleGelCacheId() != null ) {
					if( ! getOptionalSourceBundleGelCacheId().equals( rhs.getOptionalSourceBundleGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSourceBundleGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalSourceBundleGelId() != null ) {
				if( rhs.getOptionalSourceBundleGelId() != null ) {
					if( ! getOptionalSourceBundleGelId().equals( rhs.getOptionalSourceBundleGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSourceBundleGelId() != null ) {
					return( false );
				}
			}
			if( getOptionalModuleName() != null ) {
				if( rhs.getOptionalModuleName() != null ) {
					if( ! getOptionalModuleName().equals( rhs.getOptionalModuleName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalModuleName() != null ) {
					return( false );
				}
			}
			if( getOptionalModuleNameTenantId() != null ) {
				if( rhs.getOptionalModuleNameTenantId() != null ) {
					if( ! getOptionalModuleNameTenantId().equals( rhs.getOptionalModuleNameTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalModuleNameTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalModuleNameGelCacheId() != null ) {
				if( rhs.getOptionalModuleNameGelCacheId() != null ) {
					if( ! getOptionalModuleNameGelCacheId().equals( rhs.getOptionalModuleNameGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalModuleNameGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalModuleNameGelId() != null ) {
				if( rhs.getOptionalModuleNameGelId() != null ) {
					if( ! getOptionalModuleNameGelId().equals( rhs.getOptionalModuleNameGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalModuleNameGelId() != null ) {
					return( false );
				}
			}
			if( getOptionalBasePackageName() != null ) {
				if( rhs.getOptionalBasePackageName() != null ) {
					if( ! getOptionalBasePackageName().equals( rhs.getOptionalBasePackageName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalBasePackageName() != null ) {
					return( false );
				}
			}
			if( getOptionalBasePackageTenantId() != null ) {
				if( rhs.getOptionalBasePackageTenantId() != null ) {
					if( ! getOptionalBasePackageTenantId().equals( rhs.getOptionalBasePackageTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalBasePackageTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalBasePackageGelCacheId() != null ) {
				if( rhs.getOptionalBasePackageGelCacheId() != null ) {
					if( ! getOptionalBasePackageGelCacheId().equals( rhs.getOptionalBasePackageGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalBasePackageGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalBasePackageGelId() != null ) {
				if( rhs.getOptionalBasePackageGelId() != null ) {
					if( ! getOptionalBasePackageGelId().equals( rhs.getOptionalBasePackageGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalBasePackageGelId() != null ) {
					return( false );
				}
			}
			if( getOptionalSubPackageName() != null ) {
				if( rhs.getOptionalSubPackageName() != null ) {
					if( ! getOptionalSubPackageName().equals( rhs.getOptionalSubPackageName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSubPackageName() != null ) {
					return( false );
				}
			}
			if( getOptionalSubPackageTenantId() != null ) {
				if( rhs.getOptionalSubPackageTenantId() != null ) {
					if( ! getOptionalSubPackageTenantId().equals( rhs.getOptionalSubPackageTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSubPackageTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalSubPackageGelCacheId() != null ) {
				if( rhs.getOptionalSubPackageGelCacheId() != null ) {
					if( ! getOptionalSubPackageGelCacheId().equals( rhs.getOptionalSubPackageGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSubPackageGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalSubPackageGelId() != null ) {
				if( rhs.getOptionalSubPackageGelId() != null ) {
					if( ! getOptionalSubPackageGelId().equals( rhs.getOptionalSubPackageGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSubPackageGelId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionClassName() != null ) {
				if( rhs.getOptionalExpansionClassName() != null ) {
					if( ! getOptionalExpansionClassName().equals( rhs.getOptionalExpansionClassName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionClassName() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionClassNameTenantId() != null ) {
				if( rhs.getOptionalExpansionClassNameTenantId() != null ) {
					if( ! getOptionalExpansionClassNameTenantId().equals( rhs.getOptionalExpansionClassNameTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionClassNameTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionClassNameGelCacheId() != null ) {
				if( rhs.getOptionalExpansionClassNameGelCacheId() != null ) {
					if( ! getOptionalExpansionClassNameGelCacheId().equals( rhs.getOptionalExpansionClassNameGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionClassNameGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionClassNameGelId() != null ) {
				if( rhs.getOptionalExpansionClassNameGelId() != null ) {
					if( ! getOptionalExpansionClassNameGelId().equals( rhs.getOptionalExpansionClassNameGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionClassNameGelId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionKeyName() != null ) {
				if( rhs.getOptionalExpansionKeyName() != null ) {
					if( ! getOptionalExpansionKeyName().equals( rhs.getOptionalExpansionKeyName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyName() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionKeyNameTenantId() != null ) {
				if( rhs.getOptionalExpansionKeyNameTenantId() != null ) {
					if( ! getOptionalExpansionKeyNameTenantId().equals( rhs.getOptionalExpansionKeyNameTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyNameTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionKeyNameGelCacheId() != null ) {
				if( rhs.getOptionalExpansionKeyNameGelCacheId() != null ) {
					if( ! getOptionalExpansionKeyNameGelCacheId().equals( rhs.getOptionalExpansionKeyNameGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyNameGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionKeyNameGelId() != null ) {
				if( rhs.getOptionalExpansionKeyNameGelId() != null ) {
					if( ! getOptionalExpansionKeyNameGelId().equals( rhs.getOptionalExpansionKeyNameGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyNameGelId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionFileName() != null ) {
				if( rhs.getOptionalExpansionFileName() != null ) {
					if( ! getOptionalExpansionFileName().equals( rhs.getOptionalExpansionFileName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileName() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionFileNameTenantId() != null ) {
				if( rhs.getOptionalExpansionFileNameTenantId() != null ) {
					if( ! getOptionalExpansionFileNameTenantId().equals( rhs.getOptionalExpansionFileNameTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionFileNameGelCacheId() != null ) {
				if( rhs.getOptionalExpansionFileNameGelCacheId() != null ) {
					if( ! getOptionalExpansionFileNameGelCacheId().equals( rhs.getOptionalExpansionFileNameGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionFileNameGelId() != null ) {
				if( rhs.getOptionalExpansionFileNameGelId() != null ) {
					if( ! getOptionalExpansionFileNameGelId().equals( rhs.getOptionalExpansionFileNameGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameGelId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbPubGenFileH rhs ) {
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredCartridgeId() != rhs.getRequiredCartridgeId() ) {
				return( false );
			}
			if( getRequiredItemId() != rhs.getRequiredItemId() ) {
				return( false );
			}
			if( getOptionalGenerateOnce() != null ) {
				if( rhs.getOptionalGenerateOnce() != null ) {
					if( ! getOptionalGenerateOnce().equals( rhs.getOptionalGenerateOnce() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalGenerateOnce() != null ) {
					return( false );
				}
			}
			if( getOptionalSourceBundle() != null ) {
				if( rhs.getOptionalSourceBundle() != null ) {
					if( ! getOptionalSourceBundle().equals( rhs.getOptionalSourceBundle() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSourceBundle() != null ) {
					return( false );
				}
			}
			if( getOptionalSourceBundleTenantId() != null ) {
				if( rhs.getOptionalSourceBundleTenantId() != null ) {
					if( ! getOptionalSourceBundleTenantId().equals( rhs.getOptionalSourceBundleTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSourceBundleTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalSourceBundleGelCacheId() != null ) {
				if( rhs.getOptionalSourceBundleGelCacheId() != null ) {
					if( ! getOptionalSourceBundleGelCacheId().equals( rhs.getOptionalSourceBundleGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSourceBundleGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalSourceBundleGelId() != null ) {
				if( rhs.getOptionalSourceBundleGelId() != null ) {
					if( ! getOptionalSourceBundleGelId().equals( rhs.getOptionalSourceBundleGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSourceBundleGelId() != null ) {
					return( false );
				}
			}
			if( getOptionalModuleName() != null ) {
				if( rhs.getOptionalModuleName() != null ) {
					if( ! getOptionalModuleName().equals( rhs.getOptionalModuleName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalModuleName() != null ) {
					return( false );
				}
			}
			if( getOptionalModuleNameTenantId() != null ) {
				if( rhs.getOptionalModuleNameTenantId() != null ) {
					if( ! getOptionalModuleNameTenantId().equals( rhs.getOptionalModuleNameTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalModuleNameTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalModuleNameGelCacheId() != null ) {
				if( rhs.getOptionalModuleNameGelCacheId() != null ) {
					if( ! getOptionalModuleNameGelCacheId().equals( rhs.getOptionalModuleNameGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalModuleNameGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalModuleNameGelId() != null ) {
				if( rhs.getOptionalModuleNameGelId() != null ) {
					if( ! getOptionalModuleNameGelId().equals( rhs.getOptionalModuleNameGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalModuleNameGelId() != null ) {
					return( false );
				}
			}
			if( getOptionalBasePackageName() != null ) {
				if( rhs.getOptionalBasePackageName() != null ) {
					if( ! getOptionalBasePackageName().equals( rhs.getOptionalBasePackageName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalBasePackageName() != null ) {
					return( false );
				}
			}
			if( getOptionalBasePackageTenantId() != null ) {
				if( rhs.getOptionalBasePackageTenantId() != null ) {
					if( ! getOptionalBasePackageTenantId().equals( rhs.getOptionalBasePackageTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalBasePackageTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalBasePackageGelCacheId() != null ) {
				if( rhs.getOptionalBasePackageGelCacheId() != null ) {
					if( ! getOptionalBasePackageGelCacheId().equals( rhs.getOptionalBasePackageGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalBasePackageGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalBasePackageGelId() != null ) {
				if( rhs.getOptionalBasePackageGelId() != null ) {
					if( ! getOptionalBasePackageGelId().equals( rhs.getOptionalBasePackageGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalBasePackageGelId() != null ) {
					return( false );
				}
			}
			if( getOptionalSubPackageName() != null ) {
				if( rhs.getOptionalSubPackageName() != null ) {
					if( ! getOptionalSubPackageName().equals( rhs.getOptionalSubPackageName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSubPackageName() != null ) {
					return( false );
				}
			}
			if( getOptionalSubPackageTenantId() != null ) {
				if( rhs.getOptionalSubPackageTenantId() != null ) {
					if( ! getOptionalSubPackageTenantId().equals( rhs.getOptionalSubPackageTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSubPackageTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalSubPackageGelCacheId() != null ) {
				if( rhs.getOptionalSubPackageGelCacheId() != null ) {
					if( ! getOptionalSubPackageGelCacheId().equals( rhs.getOptionalSubPackageGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSubPackageGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalSubPackageGelId() != null ) {
				if( rhs.getOptionalSubPackageGelId() != null ) {
					if( ! getOptionalSubPackageGelId().equals( rhs.getOptionalSubPackageGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSubPackageGelId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionClassName() != null ) {
				if( rhs.getOptionalExpansionClassName() != null ) {
					if( ! getOptionalExpansionClassName().equals( rhs.getOptionalExpansionClassName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionClassName() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionClassNameTenantId() != null ) {
				if( rhs.getOptionalExpansionClassNameTenantId() != null ) {
					if( ! getOptionalExpansionClassNameTenantId().equals( rhs.getOptionalExpansionClassNameTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionClassNameTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionClassNameGelCacheId() != null ) {
				if( rhs.getOptionalExpansionClassNameGelCacheId() != null ) {
					if( ! getOptionalExpansionClassNameGelCacheId().equals( rhs.getOptionalExpansionClassNameGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionClassNameGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionClassNameGelId() != null ) {
				if( rhs.getOptionalExpansionClassNameGelId() != null ) {
					if( ! getOptionalExpansionClassNameGelId().equals( rhs.getOptionalExpansionClassNameGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionClassNameGelId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionKeyName() != null ) {
				if( rhs.getOptionalExpansionKeyName() != null ) {
					if( ! getOptionalExpansionKeyName().equals( rhs.getOptionalExpansionKeyName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyName() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionKeyNameTenantId() != null ) {
				if( rhs.getOptionalExpansionKeyNameTenantId() != null ) {
					if( ! getOptionalExpansionKeyNameTenantId().equals( rhs.getOptionalExpansionKeyNameTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyNameTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionKeyNameGelCacheId() != null ) {
				if( rhs.getOptionalExpansionKeyNameGelCacheId() != null ) {
					if( ! getOptionalExpansionKeyNameGelCacheId().equals( rhs.getOptionalExpansionKeyNameGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyNameGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionKeyNameGelId() != null ) {
				if( rhs.getOptionalExpansionKeyNameGelId() != null ) {
					if( ! getOptionalExpansionKeyNameGelId().equals( rhs.getOptionalExpansionKeyNameGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyNameGelId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionFileName() != null ) {
				if( rhs.getOptionalExpansionFileName() != null ) {
					if( ! getOptionalExpansionFileName().equals( rhs.getOptionalExpansionFileName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileName() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionFileNameTenantId() != null ) {
				if( rhs.getOptionalExpansionFileNameTenantId() != null ) {
					if( ! getOptionalExpansionFileNameTenantId().equals( rhs.getOptionalExpansionFileNameTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionFileNameGelCacheId() != null ) {
				if( rhs.getOptionalExpansionFileNameGelCacheId() != null ) {
					if( ! getOptionalExpansionFileNameGelCacheId().equals( rhs.getOptionalExpansionFileNameGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionFileNameGelId() != null ) {
				if( rhs.getOptionalExpansionFileNameGelId() != null ) {
					if( ! getOptionalExpansionFileNameGelId().equals( rhs.getOptionalExpansionFileNameGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameGelId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbPubGenItemHPKey rhs ) {
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredCartridgeId() != rhs.getRequiredCartridgeId() ) {
				return( false );
			}
			if( getRequiredItemId() != rhs.getRequiredItemId() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbGenFileByXSrcBundleKey rhs ) {
			if( getOptionalSourceBundleTenantId() != null ) {
				if( rhs.getOptionalSourceBundleTenantId() != null ) {
					if( ! getOptionalSourceBundleTenantId().equals( rhs.getOptionalSourceBundleTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSourceBundleTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalSourceBundleGelCacheId() != null ) {
				if( rhs.getOptionalSourceBundleGelCacheId() != null ) {
					if( ! getOptionalSourceBundleGelCacheId().equals( rhs.getOptionalSourceBundleGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSourceBundleGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalSourceBundleGelId() != null ) {
				if( rhs.getOptionalSourceBundleGelId() != null ) {
					if( ! getOptionalSourceBundleGelId().equals( rhs.getOptionalSourceBundleGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSourceBundleGelId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbGenFileByXModNameKey rhs ) {
			if( getOptionalModuleNameTenantId() != null ) {
				if( rhs.getOptionalModuleNameTenantId() != null ) {
					if( ! getOptionalModuleNameTenantId().equals( rhs.getOptionalModuleNameTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalModuleNameTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalModuleNameGelCacheId() != null ) {
				if( rhs.getOptionalModuleNameGelCacheId() != null ) {
					if( ! getOptionalModuleNameGelCacheId().equals( rhs.getOptionalModuleNameGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalModuleNameGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalModuleNameGelId() != null ) {
				if( rhs.getOptionalModuleNameGelId() != null ) {
					if( ! getOptionalModuleNameGelId().equals( rhs.getOptionalModuleNameGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalModuleNameGelId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbGenFileByXBasePkgKey rhs ) {
			if( getOptionalBasePackageTenantId() != null ) {
				if( rhs.getOptionalBasePackageTenantId() != null ) {
					if( ! getOptionalBasePackageTenantId().equals( rhs.getOptionalBasePackageTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalBasePackageTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalBasePackageGelCacheId() != null ) {
				if( rhs.getOptionalBasePackageGelCacheId() != null ) {
					if( ! getOptionalBasePackageGelCacheId().equals( rhs.getOptionalBasePackageGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalBasePackageGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalBasePackageGelId() != null ) {
				if( rhs.getOptionalBasePackageGelId() != null ) {
					if( ! getOptionalBasePackageGelId().equals( rhs.getOptionalBasePackageGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalBasePackageGelId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbGenFileByXSubPkgKey rhs ) {
			if( getOptionalSubPackageTenantId() != null ) {
				if( rhs.getOptionalSubPackageTenantId() != null ) {
					if( ! getOptionalSubPackageTenantId().equals( rhs.getOptionalSubPackageTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSubPackageTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalSubPackageGelCacheId() != null ) {
				if( rhs.getOptionalSubPackageGelCacheId() != null ) {
					if( ! getOptionalSubPackageGelCacheId().equals( rhs.getOptionalSubPackageGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSubPackageGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalSubPackageGelId() != null ) {
				if( rhs.getOptionalSubPackageGelId() != null ) {
					if( ! getOptionalSubPackageGelId().equals( rhs.getOptionalSubPackageGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSubPackageGelId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbGenFileByXExpClsNameKey rhs ) {
			if( getOptionalExpansionClassNameTenantId() != null ) {
				if( rhs.getOptionalExpansionClassNameTenantId() != null ) {
					if( ! getOptionalExpansionClassNameTenantId().equals( rhs.getOptionalExpansionClassNameTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionClassNameTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionClassNameGelCacheId() != null ) {
				if( rhs.getOptionalExpansionClassNameGelCacheId() != null ) {
					if( ! getOptionalExpansionClassNameGelCacheId().equals( rhs.getOptionalExpansionClassNameGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionClassNameGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionClassNameGelId() != null ) {
				if( rhs.getOptionalExpansionClassNameGelId() != null ) {
					if( ! getOptionalExpansionClassNameGelId().equals( rhs.getOptionalExpansionClassNameGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionClassNameGelId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbGenFileByXExpKeyNameKey rhs ) {
			if( getOptionalExpansionKeyNameTenantId() != null ) {
				if( rhs.getOptionalExpansionKeyNameTenantId() != null ) {
					if( ! getOptionalExpansionKeyNameTenantId().equals( rhs.getOptionalExpansionKeyNameTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyNameTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionKeyNameGelCacheId() != null ) {
				if( rhs.getOptionalExpansionKeyNameGelCacheId() != null ) {
					if( ! getOptionalExpansionKeyNameGelCacheId().equals( rhs.getOptionalExpansionKeyNameGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyNameGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionKeyNameGelId() != null ) {
				if( rhs.getOptionalExpansionKeyNameGelId() != null ) {
					if( ! getOptionalExpansionKeyNameGelId().equals( rhs.getOptionalExpansionKeyNameGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyNameGelId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbGenFileByXExpFileNameKey rhs ) {
			if( getOptionalExpansionFileNameTenantId() != null ) {
				if( rhs.getOptionalExpansionFileNameTenantId() != null ) {
					if( ! getOptionalExpansionFileNameTenantId().equals( rhs.getOptionalExpansionFileNameTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionFileNameGelCacheId() != null ) {
				if( rhs.getOptionalExpansionFileNameGelCacheId() != null ) {
					if( ! getOptionalExpansionFileNameGelCacheId().equals( rhs.getOptionalExpansionFileNameGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionFileNameGelId() != null ) {
				if( rhs.getOptionalExpansionFileNameGelId() != null ) {
					if( ! getOptionalExpansionFileNameGelId().equals( rhs.getOptionalExpansionFileNameGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameGelId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else {
			boolean retval = super.equals( obj );
			return( retval );
		}
	}

	@Override
	public int hashCode() {
		int hashCode = super.hashCode();
		if( getOptionalGenerateOnce() != null ) {
			hashCode = hashCode + getOptionalGenerateOnce().hashCode();
		}
		if( getOptionalSourceBundle() != null ) {
			hashCode = hashCode + getOptionalSourceBundle().hashCode();
		}
		if( getOptionalSourceBundleTenantId() != null ) {
			hashCode = hashCode + getOptionalSourceBundleTenantId().hashCode();
		}
		if( getOptionalSourceBundleGelCacheId() != null ) {
			hashCode = hashCode + getOptionalSourceBundleGelCacheId().hashCode();
		}
		if( getOptionalSourceBundleGelId() != null ) {
			hashCode = hashCode + getOptionalSourceBundleGelId().hashCode();
		}
		if( getOptionalModuleName() != null ) {
			hashCode = hashCode + getOptionalModuleName().hashCode();
		}
		if( getOptionalModuleNameTenantId() != null ) {
			hashCode = hashCode + getOptionalModuleNameTenantId().hashCode();
		}
		if( getOptionalModuleNameGelCacheId() != null ) {
			hashCode = hashCode + getOptionalModuleNameGelCacheId().hashCode();
		}
		if( getOptionalModuleNameGelId() != null ) {
			hashCode = hashCode + getOptionalModuleNameGelId().hashCode();
		}
		if( getOptionalBasePackageName() != null ) {
			hashCode = hashCode + getOptionalBasePackageName().hashCode();
		}
		if( getOptionalBasePackageTenantId() != null ) {
			hashCode = hashCode + getOptionalBasePackageTenantId().hashCode();
		}
		if( getOptionalBasePackageGelCacheId() != null ) {
			hashCode = hashCode + getOptionalBasePackageGelCacheId().hashCode();
		}
		if( getOptionalBasePackageGelId() != null ) {
			hashCode = hashCode + getOptionalBasePackageGelId().hashCode();
		}
		if( getOptionalSubPackageName() != null ) {
			hashCode = hashCode + getOptionalSubPackageName().hashCode();
		}
		if( getOptionalSubPackageTenantId() != null ) {
			hashCode = hashCode + getOptionalSubPackageTenantId().hashCode();
		}
		if( getOptionalSubPackageGelCacheId() != null ) {
			hashCode = hashCode + getOptionalSubPackageGelCacheId().hashCode();
		}
		if( getOptionalSubPackageGelId() != null ) {
			hashCode = hashCode + getOptionalSubPackageGelId().hashCode();
		}
		if( getOptionalExpansionClassName() != null ) {
			hashCode = hashCode + getOptionalExpansionClassName().hashCode();
		}
		if( getOptionalExpansionClassNameTenantId() != null ) {
			hashCode = hashCode + getOptionalExpansionClassNameTenantId().hashCode();
		}
		if( getOptionalExpansionClassNameGelCacheId() != null ) {
			hashCode = hashCode + getOptionalExpansionClassNameGelCacheId().hashCode();
		}
		if( getOptionalExpansionClassNameGelId() != null ) {
			hashCode = hashCode + getOptionalExpansionClassNameGelId().hashCode();
		}
		if( getOptionalExpansionKeyName() != null ) {
			hashCode = hashCode + getOptionalExpansionKeyName().hashCode();
		}
		if( getOptionalExpansionKeyNameTenantId() != null ) {
			hashCode = hashCode + getOptionalExpansionKeyNameTenantId().hashCode();
		}
		if( getOptionalExpansionKeyNameGelCacheId() != null ) {
			hashCode = hashCode + getOptionalExpansionKeyNameGelCacheId().hashCode();
		}
		if( getOptionalExpansionKeyNameGelId() != null ) {
			hashCode = hashCode + getOptionalExpansionKeyNameGelId().hashCode();
		}
		if( getOptionalExpansionFileName() != null ) {
			hashCode = hashCode + getOptionalExpansionFileName().hashCode();
		}
		if( getOptionalExpansionFileNameTenantId() != null ) {
			hashCode = hashCode + getOptionalExpansionFileNameTenantId().hashCode();
		}
		if( getOptionalExpansionFileNameGelCacheId() != null ) {
			hashCode = hashCode + getOptionalExpansionFileNameGelCacheId().hashCode();
		}
		if( getOptionalExpansionFileNameGelId() != null ) {
			hashCode = hashCode + getOptionalExpansionFileNameGelId().hashCode();
		}
		return( hashCode & 0x7fffffff );
	}

	@Override
	public int compareTo( Object obj ) {
		int cmp;
		if( obj == null ) {
			return( -1 );
		}
		else if( obj instanceof IGiKbGenFile rhs ) {
			cmp = super.compareTo( rhs );
			if( cmp != 0 ) {
				return( cmp );
			}
			if( getOptionalGenerateOnce() != null ) {
				if( rhs.getOptionalGenerateOnce() != null ) {
					cmp = getOptionalGenerateOnce().compareTo( rhs.getOptionalGenerateOnce() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalGenerateOnce() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSourceBundle() != null ) {
				if( rhs.getOptionalSourceBundle() != null ) {
					cmp = getOptionalSourceBundle().compareTo( rhs.getOptionalSourceBundle() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSourceBundle() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSourceBundleTenantId() != null ) {
				Long lhsSourceBundleTenantId = getOptionalSourceBundleTenantId();
				if( rhs.getOptionalSourceBundleTenantId() != null ) {
					Long rhsSourceBundleTenantId = rhs.getOptionalSourceBundleTenantId();
					cmp = lhsSourceBundleTenantId.compareTo( rhsSourceBundleTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSourceBundleTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSourceBundleGelCacheId() != null ) {
				Long lhsSourceBundleGelCacheId = getOptionalSourceBundleGelCacheId();
				if( rhs.getOptionalSourceBundleGelCacheId() != null ) {
					Long rhsSourceBundleGelCacheId = rhs.getOptionalSourceBundleGelCacheId();
					cmp = lhsSourceBundleGelCacheId.compareTo( rhsSourceBundleGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSourceBundleGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSourceBundleGelId() != null ) {
				Long lhsSourceBundleGelId = getOptionalSourceBundleGelId();
				if( rhs.getOptionalSourceBundleGelId() != null ) {
					Long rhsSourceBundleGelId = rhs.getOptionalSourceBundleGelId();
					cmp = lhsSourceBundleGelId.compareTo( rhsSourceBundleGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSourceBundleGelId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalModuleName() != null ) {
				if( rhs.getOptionalModuleName() != null ) {
					cmp = getOptionalModuleName().compareTo( rhs.getOptionalModuleName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalModuleName() != null ) {
					return( -1 );
				}
			}
			if( getOptionalModuleNameTenantId() != null ) {
				Long lhsModuleNameTenantId = getOptionalModuleNameTenantId();
				if( rhs.getOptionalModuleNameTenantId() != null ) {
					Long rhsModuleNameTenantId = rhs.getOptionalModuleNameTenantId();
					cmp = lhsModuleNameTenantId.compareTo( rhsModuleNameTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalModuleNameTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalModuleNameGelCacheId() != null ) {
				Long lhsModuleNameGelCacheId = getOptionalModuleNameGelCacheId();
				if( rhs.getOptionalModuleNameGelCacheId() != null ) {
					Long rhsModuleNameGelCacheId = rhs.getOptionalModuleNameGelCacheId();
					cmp = lhsModuleNameGelCacheId.compareTo( rhsModuleNameGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalModuleNameGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalModuleNameGelId() != null ) {
				Long lhsModuleNameGelId = getOptionalModuleNameGelId();
				if( rhs.getOptionalModuleNameGelId() != null ) {
					Long rhsModuleNameGelId = rhs.getOptionalModuleNameGelId();
					cmp = lhsModuleNameGelId.compareTo( rhsModuleNameGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalModuleNameGelId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalBasePackageName() != null ) {
				if( rhs.getOptionalBasePackageName() != null ) {
					cmp = getOptionalBasePackageName().compareTo( rhs.getOptionalBasePackageName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalBasePackageName() != null ) {
					return( -1 );
				}
			}
			if( getOptionalBasePackageTenantId() != null ) {
				Long lhsBasePackageTenantId = getOptionalBasePackageTenantId();
				if( rhs.getOptionalBasePackageTenantId() != null ) {
					Long rhsBasePackageTenantId = rhs.getOptionalBasePackageTenantId();
					cmp = lhsBasePackageTenantId.compareTo( rhsBasePackageTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalBasePackageTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalBasePackageGelCacheId() != null ) {
				Long lhsBasePackageGelCacheId = getOptionalBasePackageGelCacheId();
				if( rhs.getOptionalBasePackageGelCacheId() != null ) {
					Long rhsBasePackageGelCacheId = rhs.getOptionalBasePackageGelCacheId();
					cmp = lhsBasePackageGelCacheId.compareTo( rhsBasePackageGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalBasePackageGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalBasePackageGelId() != null ) {
				Long lhsBasePackageGelId = getOptionalBasePackageGelId();
				if( rhs.getOptionalBasePackageGelId() != null ) {
					Long rhsBasePackageGelId = rhs.getOptionalBasePackageGelId();
					cmp = lhsBasePackageGelId.compareTo( rhsBasePackageGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalBasePackageGelId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSubPackageName() != null ) {
				if( rhs.getOptionalSubPackageName() != null ) {
					cmp = getOptionalSubPackageName().compareTo( rhs.getOptionalSubPackageName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSubPackageName() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSubPackageTenantId() != null ) {
				Long lhsSubPackageTenantId = getOptionalSubPackageTenantId();
				if( rhs.getOptionalSubPackageTenantId() != null ) {
					Long rhsSubPackageTenantId = rhs.getOptionalSubPackageTenantId();
					cmp = lhsSubPackageTenantId.compareTo( rhsSubPackageTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSubPackageTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSubPackageGelCacheId() != null ) {
				Long lhsSubPackageGelCacheId = getOptionalSubPackageGelCacheId();
				if( rhs.getOptionalSubPackageGelCacheId() != null ) {
					Long rhsSubPackageGelCacheId = rhs.getOptionalSubPackageGelCacheId();
					cmp = lhsSubPackageGelCacheId.compareTo( rhsSubPackageGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSubPackageGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSubPackageGelId() != null ) {
				Long lhsSubPackageGelId = getOptionalSubPackageGelId();
				if( rhs.getOptionalSubPackageGelId() != null ) {
					Long rhsSubPackageGelId = rhs.getOptionalSubPackageGelId();
					cmp = lhsSubPackageGelId.compareTo( rhsSubPackageGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSubPackageGelId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionClassName() != null ) {
				if( rhs.getOptionalExpansionClassName() != null ) {
					cmp = getOptionalExpansionClassName().compareTo( rhs.getOptionalExpansionClassName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionClassName() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionClassNameTenantId() != null ) {
				Long lhsExpansionClassNameTenantId = getOptionalExpansionClassNameTenantId();
				if( rhs.getOptionalExpansionClassNameTenantId() != null ) {
					Long rhsExpansionClassNameTenantId = rhs.getOptionalExpansionClassNameTenantId();
					cmp = lhsExpansionClassNameTenantId.compareTo( rhsExpansionClassNameTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionClassNameTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionClassNameGelCacheId() != null ) {
				Long lhsExpansionClassNameGelCacheId = getOptionalExpansionClassNameGelCacheId();
				if( rhs.getOptionalExpansionClassNameGelCacheId() != null ) {
					Long rhsExpansionClassNameGelCacheId = rhs.getOptionalExpansionClassNameGelCacheId();
					cmp = lhsExpansionClassNameGelCacheId.compareTo( rhsExpansionClassNameGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionClassNameGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionClassNameGelId() != null ) {
				Long lhsExpansionClassNameGelId = getOptionalExpansionClassNameGelId();
				if( rhs.getOptionalExpansionClassNameGelId() != null ) {
					Long rhsExpansionClassNameGelId = rhs.getOptionalExpansionClassNameGelId();
					cmp = lhsExpansionClassNameGelId.compareTo( rhsExpansionClassNameGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionClassNameGelId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionKeyName() != null ) {
				if( rhs.getOptionalExpansionKeyName() != null ) {
					cmp = getOptionalExpansionKeyName().compareTo( rhs.getOptionalExpansionKeyName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyName() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionKeyNameTenantId() != null ) {
				Long lhsExpansionKeyNameTenantId = getOptionalExpansionKeyNameTenantId();
				if( rhs.getOptionalExpansionKeyNameTenantId() != null ) {
					Long rhsExpansionKeyNameTenantId = rhs.getOptionalExpansionKeyNameTenantId();
					cmp = lhsExpansionKeyNameTenantId.compareTo( rhsExpansionKeyNameTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyNameTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionKeyNameGelCacheId() != null ) {
				Long lhsExpansionKeyNameGelCacheId = getOptionalExpansionKeyNameGelCacheId();
				if( rhs.getOptionalExpansionKeyNameGelCacheId() != null ) {
					Long rhsExpansionKeyNameGelCacheId = rhs.getOptionalExpansionKeyNameGelCacheId();
					cmp = lhsExpansionKeyNameGelCacheId.compareTo( rhsExpansionKeyNameGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyNameGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionKeyNameGelId() != null ) {
				Long lhsExpansionKeyNameGelId = getOptionalExpansionKeyNameGelId();
				if( rhs.getOptionalExpansionKeyNameGelId() != null ) {
					Long rhsExpansionKeyNameGelId = rhs.getOptionalExpansionKeyNameGelId();
					cmp = lhsExpansionKeyNameGelId.compareTo( rhsExpansionKeyNameGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyNameGelId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionFileName() != null ) {
				if( rhs.getOptionalExpansionFileName() != null ) {
					cmp = getOptionalExpansionFileName().compareTo( rhs.getOptionalExpansionFileName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileName() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionFileNameTenantId() != null ) {
				Long lhsExpansionFileNameTenantId = getOptionalExpansionFileNameTenantId();
				if( rhs.getOptionalExpansionFileNameTenantId() != null ) {
					Long rhsExpansionFileNameTenantId = rhs.getOptionalExpansionFileNameTenantId();
					cmp = lhsExpansionFileNameTenantId.compareTo( rhsExpansionFileNameTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionFileNameGelCacheId() != null ) {
				Long lhsExpansionFileNameGelCacheId = getOptionalExpansionFileNameGelCacheId();
				if( rhs.getOptionalExpansionFileNameGelCacheId() != null ) {
					Long rhsExpansionFileNameGelCacheId = rhs.getOptionalExpansionFileNameGelCacheId();
					cmp = lhsExpansionFileNameGelCacheId.compareTo( rhsExpansionFileNameGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionFileNameGelId() != null ) {
				Long lhsExpansionFileNameGelId = getOptionalExpansionFileNameGelId();
				if( rhs.getOptionalExpansionFileNameGelId() != null ) {
					Long rhsExpansionFileNameGelId = rhs.getOptionalExpansionFileNameGelId();
					cmp = lhsExpansionFileNameGelId.compareTo( rhsExpansionFileNameGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameGelId() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbGenItemHPKey rhs ) {
			if( getRequiredRevision() < rhs.getRequiredRevision() ) {
				return( -1 );
			}
			else if( getRequiredRevision() > rhs.getRequiredRevision() ) {
				return( 1 );
			}
			if( getRequiredTenantId() < rhs.getRequiredTenantId() ) {
				return( -1 );
			}
			else if( getRequiredTenantId() > rhs.getRequiredTenantId() ) {
				return( 1 );
			}
			if( getRequiredCartridgeId() < rhs.getRequiredCartridgeId() ) {
				return( -1 );
			}
			else if( getRequiredCartridgeId() > rhs.getRequiredCartridgeId() ) {
				return( 1 );
			}
			if( getRequiredItemId() < rhs.getRequiredItemId() ) {
				return( -1 );
			}
			else if( getRequiredItemId() > rhs.getRequiredItemId() ) {
				return( 1 );
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbGenFileH rhs ) {
			cmp = super.compareTo( rhs );
			if( cmp != 0 ) {
				return( cmp );
			}
			if( getOptionalGenerateOnce() != null ) {
				if( rhs.getOptionalGenerateOnce() != null ) {
					cmp = getOptionalGenerateOnce().compareTo( rhs.getOptionalGenerateOnce() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalGenerateOnce() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSourceBundle() != null ) {
				if( rhs.getOptionalSourceBundle() != null ) {
					cmp = getOptionalSourceBundle().compareTo( rhs.getOptionalSourceBundle() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSourceBundle() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSourceBundleTenantId() != null ) {
				Long lhsSourceBundleTenantId = getOptionalSourceBundleTenantId();
				if( rhs.getOptionalSourceBundleTenantId() != null ) {
					Long rhsSourceBundleTenantId = rhs.getOptionalSourceBundleTenantId();
					cmp = lhsSourceBundleTenantId.compareTo( rhsSourceBundleTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSourceBundleTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSourceBundleGelCacheId() != null ) {
				Long lhsSourceBundleGelCacheId = getOptionalSourceBundleGelCacheId();
				if( rhs.getOptionalSourceBundleGelCacheId() != null ) {
					Long rhsSourceBundleGelCacheId = rhs.getOptionalSourceBundleGelCacheId();
					cmp = lhsSourceBundleGelCacheId.compareTo( rhsSourceBundleGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSourceBundleGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSourceBundleGelId() != null ) {
				Long lhsSourceBundleGelId = getOptionalSourceBundleGelId();
				if( rhs.getOptionalSourceBundleGelId() != null ) {
					Long rhsSourceBundleGelId = rhs.getOptionalSourceBundleGelId();
					cmp = lhsSourceBundleGelId.compareTo( rhsSourceBundleGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSourceBundleGelId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalModuleName() != null ) {
				if( rhs.getOptionalModuleName() != null ) {
					cmp = getOptionalModuleName().compareTo( rhs.getOptionalModuleName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalModuleName() != null ) {
					return( -1 );
				}
			}
			if( getOptionalModuleNameTenantId() != null ) {
				Long lhsModuleNameTenantId = getOptionalModuleNameTenantId();
				if( rhs.getOptionalModuleNameTenantId() != null ) {
					Long rhsModuleNameTenantId = rhs.getOptionalModuleNameTenantId();
					cmp = lhsModuleNameTenantId.compareTo( rhsModuleNameTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalModuleNameTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalModuleNameGelCacheId() != null ) {
				Long lhsModuleNameGelCacheId = getOptionalModuleNameGelCacheId();
				if( rhs.getOptionalModuleNameGelCacheId() != null ) {
					Long rhsModuleNameGelCacheId = rhs.getOptionalModuleNameGelCacheId();
					cmp = lhsModuleNameGelCacheId.compareTo( rhsModuleNameGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalModuleNameGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalModuleNameGelId() != null ) {
				Long lhsModuleNameGelId = getOptionalModuleNameGelId();
				if( rhs.getOptionalModuleNameGelId() != null ) {
					Long rhsModuleNameGelId = rhs.getOptionalModuleNameGelId();
					cmp = lhsModuleNameGelId.compareTo( rhsModuleNameGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalModuleNameGelId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalBasePackageName() != null ) {
				if( rhs.getOptionalBasePackageName() != null ) {
					cmp = getOptionalBasePackageName().compareTo( rhs.getOptionalBasePackageName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalBasePackageName() != null ) {
					return( -1 );
				}
			}
			if( getOptionalBasePackageTenantId() != null ) {
				Long lhsBasePackageTenantId = getOptionalBasePackageTenantId();
				if( rhs.getOptionalBasePackageTenantId() != null ) {
					Long rhsBasePackageTenantId = rhs.getOptionalBasePackageTenantId();
					cmp = lhsBasePackageTenantId.compareTo( rhsBasePackageTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalBasePackageTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalBasePackageGelCacheId() != null ) {
				Long lhsBasePackageGelCacheId = getOptionalBasePackageGelCacheId();
				if( rhs.getOptionalBasePackageGelCacheId() != null ) {
					Long rhsBasePackageGelCacheId = rhs.getOptionalBasePackageGelCacheId();
					cmp = lhsBasePackageGelCacheId.compareTo( rhsBasePackageGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalBasePackageGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalBasePackageGelId() != null ) {
				Long lhsBasePackageGelId = getOptionalBasePackageGelId();
				if( rhs.getOptionalBasePackageGelId() != null ) {
					Long rhsBasePackageGelId = rhs.getOptionalBasePackageGelId();
					cmp = lhsBasePackageGelId.compareTo( rhsBasePackageGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalBasePackageGelId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSubPackageName() != null ) {
				if( rhs.getOptionalSubPackageName() != null ) {
					cmp = getOptionalSubPackageName().compareTo( rhs.getOptionalSubPackageName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSubPackageName() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSubPackageTenantId() != null ) {
				Long lhsSubPackageTenantId = getOptionalSubPackageTenantId();
				if( rhs.getOptionalSubPackageTenantId() != null ) {
					Long rhsSubPackageTenantId = rhs.getOptionalSubPackageTenantId();
					cmp = lhsSubPackageTenantId.compareTo( rhsSubPackageTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSubPackageTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSubPackageGelCacheId() != null ) {
				Long lhsSubPackageGelCacheId = getOptionalSubPackageGelCacheId();
				if( rhs.getOptionalSubPackageGelCacheId() != null ) {
					Long rhsSubPackageGelCacheId = rhs.getOptionalSubPackageGelCacheId();
					cmp = lhsSubPackageGelCacheId.compareTo( rhsSubPackageGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSubPackageGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSubPackageGelId() != null ) {
				Long lhsSubPackageGelId = getOptionalSubPackageGelId();
				if( rhs.getOptionalSubPackageGelId() != null ) {
					Long rhsSubPackageGelId = rhs.getOptionalSubPackageGelId();
					cmp = lhsSubPackageGelId.compareTo( rhsSubPackageGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSubPackageGelId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionClassName() != null ) {
				if( rhs.getOptionalExpansionClassName() != null ) {
					cmp = getOptionalExpansionClassName().compareTo( rhs.getOptionalExpansionClassName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionClassName() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionClassNameTenantId() != null ) {
				Long lhsExpansionClassNameTenantId = getOptionalExpansionClassNameTenantId();
				if( rhs.getOptionalExpansionClassNameTenantId() != null ) {
					Long rhsExpansionClassNameTenantId = rhs.getOptionalExpansionClassNameTenantId();
					cmp = lhsExpansionClassNameTenantId.compareTo( rhsExpansionClassNameTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionClassNameTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionClassNameGelCacheId() != null ) {
				Long lhsExpansionClassNameGelCacheId = getOptionalExpansionClassNameGelCacheId();
				if( rhs.getOptionalExpansionClassNameGelCacheId() != null ) {
					Long rhsExpansionClassNameGelCacheId = rhs.getOptionalExpansionClassNameGelCacheId();
					cmp = lhsExpansionClassNameGelCacheId.compareTo( rhsExpansionClassNameGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionClassNameGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionClassNameGelId() != null ) {
				Long lhsExpansionClassNameGelId = getOptionalExpansionClassNameGelId();
				if( rhs.getOptionalExpansionClassNameGelId() != null ) {
					Long rhsExpansionClassNameGelId = rhs.getOptionalExpansionClassNameGelId();
					cmp = lhsExpansionClassNameGelId.compareTo( rhsExpansionClassNameGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionClassNameGelId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionKeyName() != null ) {
				if( rhs.getOptionalExpansionKeyName() != null ) {
					cmp = getOptionalExpansionKeyName().compareTo( rhs.getOptionalExpansionKeyName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyName() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionKeyNameTenantId() != null ) {
				Long lhsExpansionKeyNameTenantId = getOptionalExpansionKeyNameTenantId();
				if( rhs.getOptionalExpansionKeyNameTenantId() != null ) {
					Long rhsExpansionKeyNameTenantId = rhs.getOptionalExpansionKeyNameTenantId();
					cmp = lhsExpansionKeyNameTenantId.compareTo( rhsExpansionKeyNameTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyNameTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionKeyNameGelCacheId() != null ) {
				Long lhsExpansionKeyNameGelCacheId = getOptionalExpansionKeyNameGelCacheId();
				if( rhs.getOptionalExpansionKeyNameGelCacheId() != null ) {
					Long rhsExpansionKeyNameGelCacheId = rhs.getOptionalExpansionKeyNameGelCacheId();
					cmp = lhsExpansionKeyNameGelCacheId.compareTo( rhsExpansionKeyNameGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyNameGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionKeyNameGelId() != null ) {
				Long lhsExpansionKeyNameGelId = getOptionalExpansionKeyNameGelId();
				if( rhs.getOptionalExpansionKeyNameGelId() != null ) {
					Long rhsExpansionKeyNameGelId = rhs.getOptionalExpansionKeyNameGelId();
					cmp = lhsExpansionKeyNameGelId.compareTo( rhsExpansionKeyNameGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyNameGelId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionFileName() != null ) {
				if( rhs.getOptionalExpansionFileName() != null ) {
					cmp = getOptionalExpansionFileName().compareTo( rhs.getOptionalExpansionFileName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileName() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionFileNameTenantId() != null ) {
				Long lhsExpansionFileNameTenantId = getOptionalExpansionFileNameTenantId();
				if( rhs.getOptionalExpansionFileNameTenantId() != null ) {
					Long rhsExpansionFileNameTenantId = rhs.getOptionalExpansionFileNameTenantId();
					cmp = lhsExpansionFileNameTenantId.compareTo( rhsExpansionFileNameTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionFileNameGelCacheId() != null ) {
				Long lhsExpansionFileNameGelCacheId = getOptionalExpansionFileNameGelCacheId();
				if( rhs.getOptionalExpansionFileNameGelCacheId() != null ) {
					Long rhsExpansionFileNameGelCacheId = rhs.getOptionalExpansionFileNameGelCacheId();
					cmp = lhsExpansionFileNameGelCacheId.compareTo( rhsExpansionFileNameGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionFileNameGelId() != null ) {
				Long lhsExpansionFileNameGelId = getOptionalExpansionFileNameGelId();
				if( rhs.getOptionalExpansionFileNameGelId() != null ) {
					Long rhsExpansionFileNameGelId = rhs.getOptionalExpansionFileNameGelId();
					cmp = lhsExpansionFileNameGelId.compareTo( rhsExpansionFileNameGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameGelId() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbGenFileByXSrcBundleKey rhs ) {
			if( getOptionalSourceBundleTenantId() != null ) {
				Long lhsSourceBundleTenantId = getOptionalSourceBundleTenantId();
				if( rhs.getOptionalSourceBundleTenantId() != null ) {
					Long rhsSourceBundleTenantId = rhs.getOptionalSourceBundleTenantId();
					cmp = lhsSourceBundleTenantId.compareTo( rhsSourceBundleTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSourceBundleTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSourceBundleGelCacheId() != null ) {
				Long lhsSourceBundleGelCacheId = getOptionalSourceBundleGelCacheId();
				if( rhs.getOptionalSourceBundleGelCacheId() != null ) {
					Long rhsSourceBundleGelCacheId = rhs.getOptionalSourceBundleGelCacheId();
					cmp = lhsSourceBundleGelCacheId.compareTo( rhsSourceBundleGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSourceBundleGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSourceBundleGelId() != null ) {
				Long lhsSourceBundleGelId = getOptionalSourceBundleGelId();
				if( rhs.getOptionalSourceBundleGelId() != null ) {
					Long rhsSourceBundleGelId = rhs.getOptionalSourceBundleGelId();
					cmp = lhsSourceBundleGelId.compareTo( rhsSourceBundleGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSourceBundleGelId() != null ) {
					return( -1 );
				}
			}			return( 0 );
		}
		else if( obj instanceof IGiKbGenFileByXModNameKey rhs ) {
			if( getOptionalModuleNameTenantId() != null ) {
				Long lhsModuleNameTenantId = getOptionalModuleNameTenantId();
				if( rhs.getOptionalModuleNameTenantId() != null ) {
					Long rhsModuleNameTenantId = rhs.getOptionalModuleNameTenantId();
					cmp = lhsModuleNameTenantId.compareTo( rhsModuleNameTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalModuleNameTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalModuleNameGelCacheId() != null ) {
				Long lhsModuleNameGelCacheId = getOptionalModuleNameGelCacheId();
				if( rhs.getOptionalModuleNameGelCacheId() != null ) {
					Long rhsModuleNameGelCacheId = rhs.getOptionalModuleNameGelCacheId();
					cmp = lhsModuleNameGelCacheId.compareTo( rhsModuleNameGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalModuleNameGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalModuleNameGelId() != null ) {
				Long lhsModuleNameGelId = getOptionalModuleNameGelId();
				if( rhs.getOptionalModuleNameGelId() != null ) {
					Long rhsModuleNameGelId = rhs.getOptionalModuleNameGelId();
					cmp = lhsModuleNameGelId.compareTo( rhsModuleNameGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalModuleNameGelId() != null ) {
					return( -1 );
				}
			}			return( 0 );
		}
		else if( obj instanceof IGiKbGenFileByXBasePkgKey rhs ) {
			if( getOptionalBasePackageTenantId() != null ) {
				Long lhsBasePackageTenantId = getOptionalBasePackageTenantId();
				if( rhs.getOptionalBasePackageTenantId() != null ) {
					Long rhsBasePackageTenantId = rhs.getOptionalBasePackageTenantId();
					cmp = lhsBasePackageTenantId.compareTo( rhsBasePackageTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalBasePackageTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalBasePackageGelCacheId() != null ) {
				Long lhsBasePackageGelCacheId = getOptionalBasePackageGelCacheId();
				if( rhs.getOptionalBasePackageGelCacheId() != null ) {
					Long rhsBasePackageGelCacheId = rhs.getOptionalBasePackageGelCacheId();
					cmp = lhsBasePackageGelCacheId.compareTo( rhsBasePackageGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalBasePackageGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalBasePackageGelId() != null ) {
				Long lhsBasePackageGelId = getOptionalBasePackageGelId();
				if( rhs.getOptionalBasePackageGelId() != null ) {
					Long rhsBasePackageGelId = rhs.getOptionalBasePackageGelId();
					cmp = lhsBasePackageGelId.compareTo( rhsBasePackageGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalBasePackageGelId() != null ) {
					return( -1 );
				}
			}			return( 0 );
		}
		else if( obj instanceof IGiKbGenFileByXSubPkgKey rhs ) {
			if( getOptionalSubPackageTenantId() != null ) {
				Long lhsSubPackageTenantId = getOptionalSubPackageTenantId();
				if( rhs.getOptionalSubPackageTenantId() != null ) {
					Long rhsSubPackageTenantId = rhs.getOptionalSubPackageTenantId();
					cmp = lhsSubPackageTenantId.compareTo( rhsSubPackageTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSubPackageTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSubPackageGelCacheId() != null ) {
				Long lhsSubPackageGelCacheId = getOptionalSubPackageGelCacheId();
				if( rhs.getOptionalSubPackageGelCacheId() != null ) {
					Long rhsSubPackageGelCacheId = rhs.getOptionalSubPackageGelCacheId();
					cmp = lhsSubPackageGelCacheId.compareTo( rhsSubPackageGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSubPackageGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSubPackageGelId() != null ) {
				Long lhsSubPackageGelId = getOptionalSubPackageGelId();
				if( rhs.getOptionalSubPackageGelId() != null ) {
					Long rhsSubPackageGelId = rhs.getOptionalSubPackageGelId();
					cmp = lhsSubPackageGelId.compareTo( rhsSubPackageGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSubPackageGelId() != null ) {
					return( -1 );
				}
			}			return( 0 );
		}
		else if( obj instanceof IGiKbGenFileByXExpClsNameKey rhs ) {
			if( getOptionalExpansionClassNameTenantId() != null ) {
				Long lhsExpansionClassNameTenantId = getOptionalExpansionClassNameTenantId();
				if( rhs.getOptionalExpansionClassNameTenantId() != null ) {
					Long rhsExpansionClassNameTenantId = rhs.getOptionalExpansionClassNameTenantId();
					cmp = lhsExpansionClassNameTenantId.compareTo( rhsExpansionClassNameTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionClassNameTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionClassNameGelCacheId() != null ) {
				Long lhsExpansionClassNameGelCacheId = getOptionalExpansionClassNameGelCacheId();
				if( rhs.getOptionalExpansionClassNameGelCacheId() != null ) {
					Long rhsExpansionClassNameGelCacheId = rhs.getOptionalExpansionClassNameGelCacheId();
					cmp = lhsExpansionClassNameGelCacheId.compareTo( rhsExpansionClassNameGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionClassNameGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionClassNameGelId() != null ) {
				Long lhsExpansionClassNameGelId = getOptionalExpansionClassNameGelId();
				if( rhs.getOptionalExpansionClassNameGelId() != null ) {
					Long rhsExpansionClassNameGelId = rhs.getOptionalExpansionClassNameGelId();
					cmp = lhsExpansionClassNameGelId.compareTo( rhsExpansionClassNameGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionClassNameGelId() != null ) {
					return( -1 );
				}
			}			return( 0 );
		}
		else if( obj instanceof IGiKbGenFileByXExpKeyNameKey rhs ) {
			if( getOptionalExpansionKeyNameTenantId() != null ) {
				Long lhsExpansionKeyNameTenantId = getOptionalExpansionKeyNameTenantId();
				if( rhs.getOptionalExpansionKeyNameTenantId() != null ) {
					Long rhsExpansionKeyNameTenantId = rhs.getOptionalExpansionKeyNameTenantId();
					cmp = lhsExpansionKeyNameTenantId.compareTo( rhsExpansionKeyNameTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyNameTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionKeyNameGelCacheId() != null ) {
				Long lhsExpansionKeyNameGelCacheId = getOptionalExpansionKeyNameGelCacheId();
				if( rhs.getOptionalExpansionKeyNameGelCacheId() != null ) {
					Long rhsExpansionKeyNameGelCacheId = rhs.getOptionalExpansionKeyNameGelCacheId();
					cmp = lhsExpansionKeyNameGelCacheId.compareTo( rhsExpansionKeyNameGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyNameGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionKeyNameGelId() != null ) {
				Long lhsExpansionKeyNameGelId = getOptionalExpansionKeyNameGelId();
				if( rhs.getOptionalExpansionKeyNameGelId() != null ) {
					Long rhsExpansionKeyNameGelId = rhs.getOptionalExpansionKeyNameGelId();
					cmp = lhsExpansionKeyNameGelId.compareTo( rhsExpansionKeyNameGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyNameGelId() != null ) {
					return( -1 );
				}
			}			return( 0 );
		}
		else if( obj instanceof IGiKbGenFileByXExpFileNameKey rhs ) {
			if( getOptionalExpansionFileNameTenantId() != null ) {
				Long lhsExpansionFileNameTenantId = getOptionalExpansionFileNameTenantId();
				if( rhs.getOptionalExpansionFileNameTenantId() != null ) {
					Long rhsExpansionFileNameTenantId = rhs.getOptionalExpansionFileNameTenantId();
					cmp = lhsExpansionFileNameTenantId.compareTo( rhsExpansionFileNameTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionFileNameGelCacheId() != null ) {
				Long lhsExpansionFileNameGelCacheId = getOptionalExpansionFileNameGelCacheId();
				if( rhs.getOptionalExpansionFileNameGelCacheId() != null ) {
					Long rhsExpansionFileNameGelCacheId = rhs.getOptionalExpansionFileNameGelCacheId();
					cmp = lhsExpansionFileNameGelCacheId.compareTo( rhsExpansionFileNameGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionFileNameGelId() != null ) {
				Long lhsExpansionFileNameGelId = getOptionalExpansionFileNameGelId();
				if( rhs.getOptionalExpansionFileNameGelId() != null ) {
					Long rhsExpansionFileNameGelId = rhs.getOptionalExpansionFileNameGelId();
					cmp = lhsExpansionFileNameGelId.compareTo( rhsExpansionFileNameGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameGelId() != null ) {
					return( -1 );
				}
			}			return( 0 );
		}
		else if( obj instanceof IGiKbProtGenFile rhs ) {
			cmp = super.compareTo( rhs );
			if( cmp != 0 ) {
				return( cmp );
			}
			if( getOptionalGenerateOnce() != null ) {
				if( rhs.getOptionalGenerateOnce() != null ) {
					cmp = getOptionalGenerateOnce().compareTo( rhs.getOptionalGenerateOnce() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalGenerateOnce() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSourceBundle() != null ) {
				if( rhs.getOptionalSourceBundle() != null ) {
					cmp = getOptionalSourceBundle().compareTo( rhs.getOptionalSourceBundle() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSourceBundle() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSourceBundleTenantId() != null ) {
				Long lhsSourceBundleTenantId = getOptionalSourceBundleTenantId();
				if( rhs.getOptionalSourceBundleTenantId() != null ) {
					Long rhsSourceBundleTenantId = rhs.getOptionalSourceBundleTenantId();
					cmp = lhsSourceBundleTenantId.compareTo( rhsSourceBundleTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSourceBundleTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSourceBundleGelCacheId() != null ) {
				Long lhsSourceBundleGelCacheId = getOptionalSourceBundleGelCacheId();
				if( rhs.getOptionalSourceBundleGelCacheId() != null ) {
					Long rhsSourceBundleGelCacheId = rhs.getOptionalSourceBundleGelCacheId();
					cmp = lhsSourceBundleGelCacheId.compareTo( rhsSourceBundleGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSourceBundleGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSourceBundleGelId() != null ) {
				Long lhsSourceBundleGelId = getOptionalSourceBundleGelId();
				if( rhs.getOptionalSourceBundleGelId() != null ) {
					Long rhsSourceBundleGelId = rhs.getOptionalSourceBundleGelId();
					cmp = lhsSourceBundleGelId.compareTo( rhsSourceBundleGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSourceBundleGelId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalModuleName() != null ) {
				if( rhs.getOptionalModuleName() != null ) {
					cmp = getOptionalModuleName().compareTo( rhs.getOptionalModuleName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalModuleName() != null ) {
					return( -1 );
				}
			}
			if( getOptionalModuleNameTenantId() != null ) {
				Long lhsModuleNameTenantId = getOptionalModuleNameTenantId();
				if( rhs.getOptionalModuleNameTenantId() != null ) {
					Long rhsModuleNameTenantId = rhs.getOptionalModuleNameTenantId();
					cmp = lhsModuleNameTenantId.compareTo( rhsModuleNameTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalModuleNameTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalModuleNameGelCacheId() != null ) {
				Long lhsModuleNameGelCacheId = getOptionalModuleNameGelCacheId();
				if( rhs.getOptionalModuleNameGelCacheId() != null ) {
					Long rhsModuleNameGelCacheId = rhs.getOptionalModuleNameGelCacheId();
					cmp = lhsModuleNameGelCacheId.compareTo( rhsModuleNameGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalModuleNameGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalModuleNameGelId() != null ) {
				Long lhsModuleNameGelId = getOptionalModuleNameGelId();
				if( rhs.getOptionalModuleNameGelId() != null ) {
					Long rhsModuleNameGelId = rhs.getOptionalModuleNameGelId();
					cmp = lhsModuleNameGelId.compareTo( rhsModuleNameGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalModuleNameGelId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalBasePackageName() != null ) {
				if( rhs.getOptionalBasePackageName() != null ) {
					cmp = getOptionalBasePackageName().compareTo( rhs.getOptionalBasePackageName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalBasePackageName() != null ) {
					return( -1 );
				}
			}
			if( getOptionalBasePackageTenantId() != null ) {
				Long lhsBasePackageTenantId = getOptionalBasePackageTenantId();
				if( rhs.getOptionalBasePackageTenantId() != null ) {
					Long rhsBasePackageTenantId = rhs.getOptionalBasePackageTenantId();
					cmp = lhsBasePackageTenantId.compareTo( rhsBasePackageTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalBasePackageTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalBasePackageGelCacheId() != null ) {
				Long lhsBasePackageGelCacheId = getOptionalBasePackageGelCacheId();
				if( rhs.getOptionalBasePackageGelCacheId() != null ) {
					Long rhsBasePackageGelCacheId = rhs.getOptionalBasePackageGelCacheId();
					cmp = lhsBasePackageGelCacheId.compareTo( rhsBasePackageGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalBasePackageGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalBasePackageGelId() != null ) {
				Long lhsBasePackageGelId = getOptionalBasePackageGelId();
				if( rhs.getOptionalBasePackageGelId() != null ) {
					Long rhsBasePackageGelId = rhs.getOptionalBasePackageGelId();
					cmp = lhsBasePackageGelId.compareTo( rhsBasePackageGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalBasePackageGelId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSubPackageName() != null ) {
				if( rhs.getOptionalSubPackageName() != null ) {
					cmp = getOptionalSubPackageName().compareTo( rhs.getOptionalSubPackageName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSubPackageName() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSubPackageTenantId() != null ) {
				Long lhsSubPackageTenantId = getOptionalSubPackageTenantId();
				if( rhs.getOptionalSubPackageTenantId() != null ) {
					Long rhsSubPackageTenantId = rhs.getOptionalSubPackageTenantId();
					cmp = lhsSubPackageTenantId.compareTo( rhsSubPackageTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSubPackageTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSubPackageGelCacheId() != null ) {
				Long lhsSubPackageGelCacheId = getOptionalSubPackageGelCacheId();
				if( rhs.getOptionalSubPackageGelCacheId() != null ) {
					Long rhsSubPackageGelCacheId = rhs.getOptionalSubPackageGelCacheId();
					cmp = lhsSubPackageGelCacheId.compareTo( rhsSubPackageGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSubPackageGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSubPackageGelId() != null ) {
				Long lhsSubPackageGelId = getOptionalSubPackageGelId();
				if( rhs.getOptionalSubPackageGelId() != null ) {
					Long rhsSubPackageGelId = rhs.getOptionalSubPackageGelId();
					cmp = lhsSubPackageGelId.compareTo( rhsSubPackageGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSubPackageGelId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionClassName() != null ) {
				if( rhs.getOptionalExpansionClassName() != null ) {
					cmp = getOptionalExpansionClassName().compareTo( rhs.getOptionalExpansionClassName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionClassName() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionClassNameTenantId() != null ) {
				Long lhsExpansionClassNameTenantId = getOptionalExpansionClassNameTenantId();
				if( rhs.getOptionalExpansionClassNameTenantId() != null ) {
					Long rhsExpansionClassNameTenantId = rhs.getOptionalExpansionClassNameTenantId();
					cmp = lhsExpansionClassNameTenantId.compareTo( rhsExpansionClassNameTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionClassNameTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionClassNameGelCacheId() != null ) {
				Long lhsExpansionClassNameGelCacheId = getOptionalExpansionClassNameGelCacheId();
				if( rhs.getOptionalExpansionClassNameGelCacheId() != null ) {
					Long rhsExpansionClassNameGelCacheId = rhs.getOptionalExpansionClassNameGelCacheId();
					cmp = lhsExpansionClassNameGelCacheId.compareTo( rhsExpansionClassNameGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionClassNameGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionClassNameGelId() != null ) {
				Long lhsExpansionClassNameGelId = getOptionalExpansionClassNameGelId();
				if( rhs.getOptionalExpansionClassNameGelId() != null ) {
					Long rhsExpansionClassNameGelId = rhs.getOptionalExpansionClassNameGelId();
					cmp = lhsExpansionClassNameGelId.compareTo( rhsExpansionClassNameGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionClassNameGelId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionKeyName() != null ) {
				if( rhs.getOptionalExpansionKeyName() != null ) {
					cmp = getOptionalExpansionKeyName().compareTo( rhs.getOptionalExpansionKeyName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyName() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionKeyNameTenantId() != null ) {
				Long lhsExpansionKeyNameTenantId = getOptionalExpansionKeyNameTenantId();
				if( rhs.getOptionalExpansionKeyNameTenantId() != null ) {
					Long rhsExpansionKeyNameTenantId = rhs.getOptionalExpansionKeyNameTenantId();
					cmp = lhsExpansionKeyNameTenantId.compareTo( rhsExpansionKeyNameTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyNameTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionKeyNameGelCacheId() != null ) {
				Long lhsExpansionKeyNameGelCacheId = getOptionalExpansionKeyNameGelCacheId();
				if( rhs.getOptionalExpansionKeyNameGelCacheId() != null ) {
					Long rhsExpansionKeyNameGelCacheId = rhs.getOptionalExpansionKeyNameGelCacheId();
					cmp = lhsExpansionKeyNameGelCacheId.compareTo( rhsExpansionKeyNameGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyNameGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionKeyNameGelId() != null ) {
				Long lhsExpansionKeyNameGelId = getOptionalExpansionKeyNameGelId();
				if( rhs.getOptionalExpansionKeyNameGelId() != null ) {
					Long rhsExpansionKeyNameGelId = rhs.getOptionalExpansionKeyNameGelId();
					cmp = lhsExpansionKeyNameGelId.compareTo( rhsExpansionKeyNameGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyNameGelId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionFileName() != null ) {
				if( rhs.getOptionalExpansionFileName() != null ) {
					cmp = getOptionalExpansionFileName().compareTo( rhs.getOptionalExpansionFileName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileName() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionFileNameTenantId() != null ) {
				Long lhsExpansionFileNameTenantId = getOptionalExpansionFileNameTenantId();
				if( rhs.getOptionalExpansionFileNameTenantId() != null ) {
					Long rhsExpansionFileNameTenantId = rhs.getOptionalExpansionFileNameTenantId();
					cmp = lhsExpansionFileNameTenantId.compareTo( rhsExpansionFileNameTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionFileNameGelCacheId() != null ) {
				Long lhsExpansionFileNameGelCacheId = getOptionalExpansionFileNameGelCacheId();
				if( rhs.getOptionalExpansionFileNameGelCacheId() != null ) {
					Long rhsExpansionFileNameGelCacheId = rhs.getOptionalExpansionFileNameGelCacheId();
					cmp = lhsExpansionFileNameGelCacheId.compareTo( rhsExpansionFileNameGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionFileNameGelId() != null ) {
				Long lhsExpansionFileNameGelId = getOptionalExpansionFileNameGelId();
				if( rhs.getOptionalExpansionFileNameGelId() != null ) {
					Long rhsExpansionFileNameGelId = rhs.getOptionalExpansionFileNameGelId();
					cmp = lhsExpansionFileNameGelId.compareTo( rhsExpansionFileNameGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameGelId() != null ) {
					return( -1 );
				}
			}
			return( 0 );
 		}
		else if( obj instanceof IGiKbProtGenItemHPKey rhs ) {
			if( getRequiredRevision() < rhs.getRequiredRevision() ) {
				return( -1 );
			}
			else if( getRequiredRevision() > rhs.getRequiredRevision() ) {
				return( 1 );
			}
			if( getRequiredTenantId() < rhs.getRequiredTenantId() ) {
				return( -1 );
			}
			else if( getRequiredTenantId() > rhs.getRequiredTenantId() ) {
				return( 1 );
			}
			if( getRequiredCartridgeId() < rhs.getRequiredCartridgeId() ) {
				return( -1 );
			}
			else if( getRequiredCartridgeId() > rhs.getRequiredCartridgeId() ) {
				return( 1 );
			}
			if( getRequiredItemId() < rhs.getRequiredItemId() ) {
				return( -1 );
			}
			else if( getRequiredItemId() > rhs.getRequiredItemId() ) {
				return( 1 );
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbProtGenFileH rhs ) {
			cmp = super.compareTo( rhs );
			if( cmp != 0 ) {
				return( cmp );
			}
			if( getOptionalGenerateOnce() != null ) {
				if( rhs.getOptionalGenerateOnce() != null ) {
					cmp = getOptionalGenerateOnce().compareTo( rhs.getOptionalGenerateOnce() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalGenerateOnce() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSourceBundle() != null ) {
				if( rhs.getOptionalSourceBundle() != null ) {
					cmp = getOptionalSourceBundle().compareTo( rhs.getOptionalSourceBundle() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSourceBundle() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSourceBundleTenantId() != null ) {
				Long lhsSourceBundleTenantId = getOptionalSourceBundleTenantId();
				if( rhs.getOptionalSourceBundleTenantId() != null ) {
					Long rhsSourceBundleTenantId = rhs.getOptionalSourceBundleTenantId();
					cmp = lhsSourceBundleTenantId.compareTo( rhsSourceBundleTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSourceBundleTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSourceBundleGelCacheId() != null ) {
				Long lhsSourceBundleGelCacheId = getOptionalSourceBundleGelCacheId();
				if( rhs.getOptionalSourceBundleGelCacheId() != null ) {
					Long rhsSourceBundleGelCacheId = rhs.getOptionalSourceBundleGelCacheId();
					cmp = lhsSourceBundleGelCacheId.compareTo( rhsSourceBundleGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSourceBundleGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSourceBundleGelId() != null ) {
				Long lhsSourceBundleGelId = getOptionalSourceBundleGelId();
				if( rhs.getOptionalSourceBundleGelId() != null ) {
					Long rhsSourceBundleGelId = rhs.getOptionalSourceBundleGelId();
					cmp = lhsSourceBundleGelId.compareTo( rhsSourceBundleGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSourceBundleGelId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalModuleName() != null ) {
				if( rhs.getOptionalModuleName() != null ) {
					cmp = getOptionalModuleName().compareTo( rhs.getOptionalModuleName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalModuleName() != null ) {
					return( -1 );
				}
			}
			if( getOptionalModuleNameTenantId() != null ) {
				Long lhsModuleNameTenantId = getOptionalModuleNameTenantId();
				if( rhs.getOptionalModuleNameTenantId() != null ) {
					Long rhsModuleNameTenantId = rhs.getOptionalModuleNameTenantId();
					cmp = lhsModuleNameTenantId.compareTo( rhsModuleNameTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalModuleNameTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalModuleNameGelCacheId() != null ) {
				Long lhsModuleNameGelCacheId = getOptionalModuleNameGelCacheId();
				if( rhs.getOptionalModuleNameGelCacheId() != null ) {
					Long rhsModuleNameGelCacheId = rhs.getOptionalModuleNameGelCacheId();
					cmp = lhsModuleNameGelCacheId.compareTo( rhsModuleNameGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalModuleNameGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalModuleNameGelId() != null ) {
				Long lhsModuleNameGelId = getOptionalModuleNameGelId();
				if( rhs.getOptionalModuleNameGelId() != null ) {
					Long rhsModuleNameGelId = rhs.getOptionalModuleNameGelId();
					cmp = lhsModuleNameGelId.compareTo( rhsModuleNameGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalModuleNameGelId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalBasePackageName() != null ) {
				if( rhs.getOptionalBasePackageName() != null ) {
					cmp = getOptionalBasePackageName().compareTo( rhs.getOptionalBasePackageName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalBasePackageName() != null ) {
					return( -1 );
				}
			}
			if( getOptionalBasePackageTenantId() != null ) {
				Long lhsBasePackageTenantId = getOptionalBasePackageTenantId();
				if( rhs.getOptionalBasePackageTenantId() != null ) {
					Long rhsBasePackageTenantId = rhs.getOptionalBasePackageTenantId();
					cmp = lhsBasePackageTenantId.compareTo( rhsBasePackageTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalBasePackageTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalBasePackageGelCacheId() != null ) {
				Long lhsBasePackageGelCacheId = getOptionalBasePackageGelCacheId();
				if( rhs.getOptionalBasePackageGelCacheId() != null ) {
					Long rhsBasePackageGelCacheId = rhs.getOptionalBasePackageGelCacheId();
					cmp = lhsBasePackageGelCacheId.compareTo( rhsBasePackageGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalBasePackageGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalBasePackageGelId() != null ) {
				Long lhsBasePackageGelId = getOptionalBasePackageGelId();
				if( rhs.getOptionalBasePackageGelId() != null ) {
					Long rhsBasePackageGelId = rhs.getOptionalBasePackageGelId();
					cmp = lhsBasePackageGelId.compareTo( rhsBasePackageGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalBasePackageGelId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSubPackageName() != null ) {
				if( rhs.getOptionalSubPackageName() != null ) {
					cmp = getOptionalSubPackageName().compareTo( rhs.getOptionalSubPackageName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSubPackageName() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSubPackageTenantId() != null ) {
				Long lhsSubPackageTenantId = getOptionalSubPackageTenantId();
				if( rhs.getOptionalSubPackageTenantId() != null ) {
					Long rhsSubPackageTenantId = rhs.getOptionalSubPackageTenantId();
					cmp = lhsSubPackageTenantId.compareTo( rhsSubPackageTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSubPackageTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSubPackageGelCacheId() != null ) {
				Long lhsSubPackageGelCacheId = getOptionalSubPackageGelCacheId();
				if( rhs.getOptionalSubPackageGelCacheId() != null ) {
					Long rhsSubPackageGelCacheId = rhs.getOptionalSubPackageGelCacheId();
					cmp = lhsSubPackageGelCacheId.compareTo( rhsSubPackageGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSubPackageGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSubPackageGelId() != null ) {
				Long lhsSubPackageGelId = getOptionalSubPackageGelId();
				if( rhs.getOptionalSubPackageGelId() != null ) {
					Long rhsSubPackageGelId = rhs.getOptionalSubPackageGelId();
					cmp = lhsSubPackageGelId.compareTo( rhsSubPackageGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSubPackageGelId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionClassName() != null ) {
				if( rhs.getOptionalExpansionClassName() != null ) {
					cmp = getOptionalExpansionClassName().compareTo( rhs.getOptionalExpansionClassName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionClassName() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionClassNameTenantId() != null ) {
				Long lhsExpansionClassNameTenantId = getOptionalExpansionClassNameTenantId();
				if( rhs.getOptionalExpansionClassNameTenantId() != null ) {
					Long rhsExpansionClassNameTenantId = rhs.getOptionalExpansionClassNameTenantId();
					cmp = lhsExpansionClassNameTenantId.compareTo( rhsExpansionClassNameTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionClassNameTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionClassNameGelCacheId() != null ) {
				Long lhsExpansionClassNameGelCacheId = getOptionalExpansionClassNameGelCacheId();
				if( rhs.getOptionalExpansionClassNameGelCacheId() != null ) {
					Long rhsExpansionClassNameGelCacheId = rhs.getOptionalExpansionClassNameGelCacheId();
					cmp = lhsExpansionClassNameGelCacheId.compareTo( rhsExpansionClassNameGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionClassNameGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionClassNameGelId() != null ) {
				Long lhsExpansionClassNameGelId = getOptionalExpansionClassNameGelId();
				if( rhs.getOptionalExpansionClassNameGelId() != null ) {
					Long rhsExpansionClassNameGelId = rhs.getOptionalExpansionClassNameGelId();
					cmp = lhsExpansionClassNameGelId.compareTo( rhsExpansionClassNameGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionClassNameGelId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionKeyName() != null ) {
				if( rhs.getOptionalExpansionKeyName() != null ) {
					cmp = getOptionalExpansionKeyName().compareTo( rhs.getOptionalExpansionKeyName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyName() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionKeyNameTenantId() != null ) {
				Long lhsExpansionKeyNameTenantId = getOptionalExpansionKeyNameTenantId();
				if( rhs.getOptionalExpansionKeyNameTenantId() != null ) {
					Long rhsExpansionKeyNameTenantId = rhs.getOptionalExpansionKeyNameTenantId();
					cmp = lhsExpansionKeyNameTenantId.compareTo( rhsExpansionKeyNameTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyNameTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionKeyNameGelCacheId() != null ) {
				Long lhsExpansionKeyNameGelCacheId = getOptionalExpansionKeyNameGelCacheId();
				if( rhs.getOptionalExpansionKeyNameGelCacheId() != null ) {
					Long rhsExpansionKeyNameGelCacheId = rhs.getOptionalExpansionKeyNameGelCacheId();
					cmp = lhsExpansionKeyNameGelCacheId.compareTo( rhsExpansionKeyNameGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyNameGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionKeyNameGelId() != null ) {
				Long lhsExpansionKeyNameGelId = getOptionalExpansionKeyNameGelId();
				if( rhs.getOptionalExpansionKeyNameGelId() != null ) {
					Long rhsExpansionKeyNameGelId = rhs.getOptionalExpansionKeyNameGelId();
					cmp = lhsExpansionKeyNameGelId.compareTo( rhsExpansionKeyNameGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyNameGelId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionFileName() != null ) {
				if( rhs.getOptionalExpansionFileName() != null ) {
					cmp = getOptionalExpansionFileName().compareTo( rhs.getOptionalExpansionFileName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileName() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionFileNameTenantId() != null ) {
				Long lhsExpansionFileNameTenantId = getOptionalExpansionFileNameTenantId();
				if( rhs.getOptionalExpansionFileNameTenantId() != null ) {
					Long rhsExpansionFileNameTenantId = rhs.getOptionalExpansionFileNameTenantId();
					cmp = lhsExpansionFileNameTenantId.compareTo( rhsExpansionFileNameTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionFileNameGelCacheId() != null ) {
				Long lhsExpansionFileNameGelCacheId = getOptionalExpansionFileNameGelCacheId();
				if( rhs.getOptionalExpansionFileNameGelCacheId() != null ) {
					Long rhsExpansionFileNameGelCacheId = rhs.getOptionalExpansionFileNameGelCacheId();
					cmp = lhsExpansionFileNameGelCacheId.compareTo( rhsExpansionFileNameGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionFileNameGelId() != null ) {
				Long lhsExpansionFileNameGelId = getOptionalExpansionFileNameGelId();
				if( rhs.getOptionalExpansionFileNameGelId() != null ) {
					Long rhsExpansionFileNameGelId = rhs.getOptionalExpansionFileNameGelId();
					cmp = lhsExpansionFileNameGelId.compareTo( rhsExpansionFileNameGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameGelId() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbProtGenFileByXSrcBundleKey rhs ) {
			if( getOptionalSourceBundleTenantId() != null ) {
				Long lhsSourceBundleTenantId = getOptionalSourceBundleTenantId();
				if( rhs.getOptionalSourceBundleTenantId() != null ) {
					Long rhsSourceBundleTenantId = rhs.getOptionalSourceBundleTenantId();
					cmp = lhsSourceBundleTenantId.compareTo( rhsSourceBundleTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSourceBundleTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSourceBundleGelCacheId() != null ) {
				Long lhsSourceBundleGelCacheId = getOptionalSourceBundleGelCacheId();
				if( rhs.getOptionalSourceBundleGelCacheId() != null ) {
					Long rhsSourceBundleGelCacheId = rhs.getOptionalSourceBundleGelCacheId();
					cmp = lhsSourceBundleGelCacheId.compareTo( rhsSourceBundleGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSourceBundleGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSourceBundleGelId() != null ) {
				Long lhsSourceBundleGelId = getOptionalSourceBundleGelId();
				if( rhs.getOptionalSourceBundleGelId() != null ) {
					Long rhsSourceBundleGelId = rhs.getOptionalSourceBundleGelId();
					cmp = lhsSourceBundleGelId.compareTo( rhsSourceBundleGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSourceBundleGelId() != null ) {
					return( -1 );
				}
			}			return( 0 );
		}
		else if( obj instanceof IGiKbProtGenFileByXModNameKey rhs ) {
			if( getOptionalModuleNameTenantId() != null ) {
				Long lhsModuleNameTenantId = getOptionalModuleNameTenantId();
				if( rhs.getOptionalModuleNameTenantId() != null ) {
					Long rhsModuleNameTenantId = rhs.getOptionalModuleNameTenantId();
					cmp = lhsModuleNameTenantId.compareTo( rhsModuleNameTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalModuleNameTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalModuleNameGelCacheId() != null ) {
				Long lhsModuleNameGelCacheId = getOptionalModuleNameGelCacheId();
				if( rhs.getOptionalModuleNameGelCacheId() != null ) {
					Long rhsModuleNameGelCacheId = rhs.getOptionalModuleNameGelCacheId();
					cmp = lhsModuleNameGelCacheId.compareTo( rhsModuleNameGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalModuleNameGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalModuleNameGelId() != null ) {
				Long lhsModuleNameGelId = getOptionalModuleNameGelId();
				if( rhs.getOptionalModuleNameGelId() != null ) {
					Long rhsModuleNameGelId = rhs.getOptionalModuleNameGelId();
					cmp = lhsModuleNameGelId.compareTo( rhsModuleNameGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalModuleNameGelId() != null ) {
					return( -1 );
				}
			}			return( 0 );
		}
		else if( obj instanceof IGiKbProtGenFileByXBasePkgKey rhs ) {
			if( getOptionalBasePackageTenantId() != null ) {
				Long lhsBasePackageTenantId = getOptionalBasePackageTenantId();
				if( rhs.getOptionalBasePackageTenantId() != null ) {
					Long rhsBasePackageTenantId = rhs.getOptionalBasePackageTenantId();
					cmp = lhsBasePackageTenantId.compareTo( rhsBasePackageTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalBasePackageTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalBasePackageGelCacheId() != null ) {
				Long lhsBasePackageGelCacheId = getOptionalBasePackageGelCacheId();
				if( rhs.getOptionalBasePackageGelCacheId() != null ) {
					Long rhsBasePackageGelCacheId = rhs.getOptionalBasePackageGelCacheId();
					cmp = lhsBasePackageGelCacheId.compareTo( rhsBasePackageGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalBasePackageGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalBasePackageGelId() != null ) {
				Long lhsBasePackageGelId = getOptionalBasePackageGelId();
				if( rhs.getOptionalBasePackageGelId() != null ) {
					Long rhsBasePackageGelId = rhs.getOptionalBasePackageGelId();
					cmp = lhsBasePackageGelId.compareTo( rhsBasePackageGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalBasePackageGelId() != null ) {
					return( -1 );
				}
			}			return( 0 );
		}
		else if( obj instanceof IGiKbProtGenFileByXSubPkgKey rhs ) {
			if( getOptionalSubPackageTenantId() != null ) {
				Long lhsSubPackageTenantId = getOptionalSubPackageTenantId();
				if( rhs.getOptionalSubPackageTenantId() != null ) {
					Long rhsSubPackageTenantId = rhs.getOptionalSubPackageTenantId();
					cmp = lhsSubPackageTenantId.compareTo( rhsSubPackageTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSubPackageTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSubPackageGelCacheId() != null ) {
				Long lhsSubPackageGelCacheId = getOptionalSubPackageGelCacheId();
				if( rhs.getOptionalSubPackageGelCacheId() != null ) {
					Long rhsSubPackageGelCacheId = rhs.getOptionalSubPackageGelCacheId();
					cmp = lhsSubPackageGelCacheId.compareTo( rhsSubPackageGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSubPackageGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSubPackageGelId() != null ) {
				Long lhsSubPackageGelId = getOptionalSubPackageGelId();
				if( rhs.getOptionalSubPackageGelId() != null ) {
					Long rhsSubPackageGelId = rhs.getOptionalSubPackageGelId();
					cmp = lhsSubPackageGelId.compareTo( rhsSubPackageGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSubPackageGelId() != null ) {
					return( -1 );
				}
			}			return( 0 );
		}
		else if( obj instanceof IGiKbProtGenFileByXExpClsNameKey rhs ) {
			if( getOptionalExpansionClassNameTenantId() != null ) {
				Long lhsExpansionClassNameTenantId = getOptionalExpansionClassNameTenantId();
				if( rhs.getOptionalExpansionClassNameTenantId() != null ) {
					Long rhsExpansionClassNameTenantId = rhs.getOptionalExpansionClassNameTenantId();
					cmp = lhsExpansionClassNameTenantId.compareTo( rhsExpansionClassNameTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionClassNameTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionClassNameGelCacheId() != null ) {
				Long lhsExpansionClassNameGelCacheId = getOptionalExpansionClassNameGelCacheId();
				if( rhs.getOptionalExpansionClassNameGelCacheId() != null ) {
					Long rhsExpansionClassNameGelCacheId = rhs.getOptionalExpansionClassNameGelCacheId();
					cmp = lhsExpansionClassNameGelCacheId.compareTo( rhsExpansionClassNameGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionClassNameGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionClassNameGelId() != null ) {
				Long lhsExpansionClassNameGelId = getOptionalExpansionClassNameGelId();
				if( rhs.getOptionalExpansionClassNameGelId() != null ) {
					Long rhsExpansionClassNameGelId = rhs.getOptionalExpansionClassNameGelId();
					cmp = lhsExpansionClassNameGelId.compareTo( rhsExpansionClassNameGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionClassNameGelId() != null ) {
					return( -1 );
				}
			}			return( 0 );
		}
		else if( obj instanceof IGiKbProtGenFileByXExpKeyNameKey rhs ) {
			if( getOptionalExpansionKeyNameTenantId() != null ) {
				Long lhsExpansionKeyNameTenantId = getOptionalExpansionKeyNameTenantId();
				if( rhs.getOptionalExpansionKeyNameTenantId() != null ) {
					Long rhsExpansionKeyNameTenantId = rhs.getOptionalExpansionKeyNameTenantId();
					cmp = lhsExpansionKeyNameTenantId.compareTo( rhsExpansionKeyNameTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyNameTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionKeyNameGelCacheId() != null ) {
				Long lhsExpansionKeyNameGelCacheId = getOptionalExpansionKeyNameGelCacheId();
				if( rhs.getOptionalExpansionKeyNameGelCacheId() != null ) {
					Long rhsExpansionKeyNameGelCacheId = rhs.getOptionalExpansionKeyNameGelCacheId();
					cmp = lhsExpansionKeyNameGelCacheId.compareTo( rhsExpansionKeyNameGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyNameGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionKeyNameGelId() != null ) {
				Long lhsExpansionKeyNameGelId = getOptionalExpansionKeyNameGelId();
				if( rhs.getOptionalExpansionKeyNameGelId() != null ) {
					Long rhsExpansionKeyNameGelId = rhs.getOptionalExpansionKeyNameGelId();
					cmp = lhsExpansionKeyNameGelId.compareTo( rhsExpansionKeyNameGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyNameGelId() != null ) {
					return( -1 );
				}
			}			return( 0 );
		}
		else if( obj instanceof IGiKbProtGenFileByXExpFileNameKey rhs ) {
			if( getOptionalExpansionFileNameTenantId() != null ) {
				Long lhsExpansionFileNameTenantId = getOptionalExpansionFileNameTenantId();
				if( rhs.getOptionalExpansionFileNameTenantId() != null ) {
					Long rhsExpansionFileNameTenantId = rhs.getOptionalExpansionFileNameTenantId();
					cmp = lhsExpansionFileNameTenantId.compareTo( rhsExpansionFileNameTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionFileNameGelCacheId() != null ) {
				Long lhsExpansionFileNameGelCacheId = getOptionalExpansionFileNameGelCacheId();
				if( rhs.getOptionalExpansionFileNameGelCacheId() != null ) {
					Long rhsExpansionFileNameGelCacheId = rhs.getOptionalExpansionFileNameGelCacheId();
					cmp = lhsExpansionFileNameGelCacheId.compareTo( rhsExpansionFileNameGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionFileNameGelId() != null ) {
				Long lhsExpansionFileNameGelId = getOptionalExpansionFileNameGelId();
				if( rhs.getOptionalExpansionFileNameGelId() != null ) {
					Long rhsExpansionFileNameGelId = rhs.getOptionalExpansionFileNameGelId();
					cmp = lhsExpansionFileNameGelId.compareTo( rhsExpansionFileNameGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameGelId() != null ) {
					return( -1 );
				}
			}			return( 0 );
		}
		else if( obj instanceof IGiKbPubGenFile rhs ) {
			cmp = super.compareTo( rhs );
			if( cmp != 0 ) {
				return( cmp );
			}
			if( getOptionalGenerateOnce() != null ) {
				if( rhs.getOptionalGenerateOnce() != null ) {
					cmp = getOptionalGenerateOnce().compareTo( rhs.getOptionalGenerateOnce() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalGenerateOnce() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSourceBundle() != null ) {
				if( rhs.getOptionalSourceBundle() != null ) {
					cmp = getOptionalSourceBundle().compareTo( rhs.getOptionalSourceBundle() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSourceBundle() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSourceBundleTenantId() != null ) {
				Long lhsSourceBundleTenantId = getOptionalSourceBundleTenantId();
				if( rhs.getOptionalSourceBundleTenantId() != null ) {
					Long rhsSourceBundleTenantId = rhs.getOptionalSourceBundleTenantId();
					cmp = lhsSourceBundleTenantId.compareTo( rhsSourceBundleTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSourceBundleTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSourceBundleGelCacheId() != null ) {
				Long lhsSourceBundleGelCacheId = getOptionalSourceBundleGelCacheId();
				if( rhs.getOptionalSourceBundleGelCacheId() != null ) {
					Long rhsSourceBundleGelCacheId = rhs.getOptionalSourceBundleGelCacheId();
					cmp = lhsSourceBundleGelCacheId.compareTo( rhsSourceBundleGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSourceBundleGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSourceBundleGelId() != null ) {
				Long lhsSourceBundleGelId = getOptionalSourceBundleGelId();
				if( rhs.getOptionalSourceBundleGelId() != null ) {
					Long rhsSourceBundleGelId = rhs.getOptionalSourceBundleGelId();
					cmp = lhsSourceBundleGelId.compareTo( rhsSourceBundleGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSourceBundleGelId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalModuleName() != null ) {
				if( rhs.getOptionalModuleName() != null ) {
					cmp = getOptionalModuleName().compareTo( rhs.getOptionalModuleName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalModuleName() != null ) {
					return( -1 );
				}
			}
			if( getOptionalModuleNameTenantId() != null ) {
				Long lhsModuleNameTenantId = getOptionalModuleNameTenantId();
				if( rhs.getOptionalModuleNameTenantId() != null ) {
					Long rhsModuleNameTenantId = rhs.getOptionalModuleNameTenantId();
					cmp = lhsModuleNameTenantId.compareTo( rhsModuleNameTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalModuleNameTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalModuleNameGelCacheId() != null ) {
				Long lhsModuleNameGelCacheId = getOptionalModuleNameGelCacheId();
				if( rhs.getOptionalModuleNameGelCacheId() != null ) {
					Long rhsModuleNameGelCacheId = rhs.getOptionalModuleNameGelCacheId();
					cmp = lhsModuleNameGelCacheId.compareTo( rhsModuleNameGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalModuleNameGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalModuleNameGelId() != null ) {
				Long lhsModuleNameGelId = getOptionalModuleNameGelId();
				if( rhs.getOptionalModuleNameGelId() != null ) {
					Long rhsModuleNameGelId = rhs.getOptionalModuleNameGelId();
					cmp = lhsModuleNameGelId.compareTo( rhsModuleNameGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalModuleNameGelId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalBasePackageName() != null ) {
				if( rhs.getOptionalBasePackageName() != null ) {
					cmp = getOptionalBasePackageName().compareTo( rhs.getOptionalBasePackageName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalBasePackageName() != null ) {
					return( -1 );
				}
			}
			if( getOptionalBasePackageTenantId() != null ) {
				Long lhsBasePackageTenantId = getOptionalBasePackageTenantId();
				if( rhs.getOptionalBasePackageTenantId() != null ) {
					Long rhsBasePackageTenantId = rhs.getOptionalBasePackageTenantId();
					cmp = lhsBasePackageTenantId.compareTo( rhsBasePackageTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalBasePackageTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalBasePackageGelCacheId() != null ) {
				Long lhsBasePackageGelCacheId = getOptionalBasePackageGelCacheId();
				if( rhs.getOptionalBasePackageGelCacheId() != null ) {
					Long rhsBasePackageGelCacheId = rhs.getOptionalBasePackageGelCacheId();
					cmp = lhsBasePackageGelCacheId.compareTo( rhsBasePackageGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalBasePackageGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalBasePackageGelId() != null ) {
				Long lhsBasePackageGelId = getOptionalBasePackageGelId();
				if( rhs.getOptionalBasePackageGelId() != null ) {
					Long rhsBasePackageGelId = rhs.getOptionalBasePackageGelId();
					cmp = lhsBasePackageGelId.compareTo( rhsBasePackageGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalBasePackageGelId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSubPackageName() != null ) {
				if( rhs.getOptionalSubPackageName() != null ) {
					cmp = getOptionalSubPackageName().compareTo( rhs.getOptionalSubPackageName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSubPackageName() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSubPackageTenantId() != null ) {
				Long lhsSubPackageTenantId = getOptionalSubPackageTenantId();
				if( rhs.getOptionalSubPackageTenantId() != null ) {
					Long rhsSubPackageTenantId = rhs.getOptionalSubPackageTenantId();
					cmp = lhsSubPackageTenantId.compareTo( rhsSubPackageTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSubPackageTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSubPackageGelCacheId() != null ) {
				Long lhsSubPackageGelCacheId = getOptionalSubPackageGelCacheId();
				if( rhs.getOptionalSubPackageGelCacheId() != null ) {
					Long rhsSubPackageGelCacheId = rhs.getOptionalSubPackageGelCacheId();
					cmp = lhsSubPackageGelCacheId.compareTo( rhsSubPackageGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSubPackageGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSubPackageGelId() != null ) {
				Long lhsSubPackageGelId = getOptionalSubPackageGelId();
				if( rhs.getOptionalSubPackageGelId() != null ) {
					Long rhsSubPackageGelId = rhs.getOptionalSubPackageGelId();
					cmp = lhsSubPackageGelId.compareTo( rhsSubPackageGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSubPackageGelId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionClassName() != null ) {
				if( rhs.getOptionalExpansionClassName() != null ) {
					cmp = getOptionalExpansionClassName().compareTo( rhs.getOptionalExpansionClassName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionClassName() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionClassNameTenantId() != null ) {
				Long lhsExpansionClassNameTenantId = getOptionalExpansionClassNameTenantId();
				if( rhs.getOptionalExpansionClassNameTenantId() != null ) {
					Long rhsExpansionClassNameTenantId = rhs.getOptionalExpansionClassNameTenantId();
					cmp = lhsExpansionClassNameTenantId.compareTo( rhsExpansionClassNameTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionClassNameTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionClassNameGelCacheId() != null ) {
				Long lhsExpansionClassNameGelCacheId = getOptionalExpansionClassNameGelCacheId();
				if( rhs.getOptionalExpansionClassNameGelCacheId() != null ) {
					Long rhsExpansionClassNameGelCacheId = rhs.getOptionalExpansionClassNameGelCacheId();
					cmp = lhsExpansionClassNameGelCacheId.compareTo( rhsExpansionClassNameGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionClassNameGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionClassNameGelId() != null ) {
				Long lhsExpansionClassNameGelId = getOptionalExpansionClassNameGelId();
				if( rhs.getOptionalExpansionClassNameGelId() != null ) {
					Long rhsExpansionClassNameGelId = rhs.getOptionalExpansionClassNameGelId();
					cmp = lhsExpansionClassNameGelId.compareTo( rhsExpansionClassNameGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionClassNameGelId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionKeyName() != null ) {
				if( rhs.getOptionalExpansionKeyName() != null ) {
					cmp = getOptionalExpansionKeyName().compareTo( rhs.getOptionalExpansionKeyName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyName() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionKeyNameTenantId() != null ) {
				Long lhsExpansionKeyNameTenantId = getOptionalExpansionKeyNameTenantId();
				if( rhs.getOptionalExpansionKeyNameTenantId() != null ) {
					Long rhsExpansionKeyNameTenantId = rhs.getOptionalExpansionKeyNameTenantId();
					cmp = lhsExpansionKeyNameTenantId.compareTo( rhsExpansionKeyNameTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyNameTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionKeyNameGelCacheId() != null ) {
				Long lhsExpansionKeyNameGelCacheId = getOptionalExpansionKeyNameGelCacheId();
				if( rhs.getOptionalExpansionKeyNameGelCacheId() != null ) {
					Long rhsExpansionKeyNameGelCacheId = rhs.getOptionalExpansionKeyNameGelCacheId();
					cmp = lhsExpansionKeyNameGelCacheId.compareTo( rhsExpansionKeyNameGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyNameGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionKeyNameGelId() != null ) {
				Long lhsExpansionKeyNameGelId = getOptionalExpansionKeyNameGelId();
				if( rhs.getOptionalExpansionKeyNameGelId() != null ) {
					Long rhsExpansionKeyNameGelId = rhs.getOptionalExpansionKeyNameGelId();
					cmp = lhsExpansionKeyNameGelId.compareTo( rhsExpansionKeyNameGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyNameGelId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionFileName() != null ) {
				if( rhs.getOptionalExpansionFileName() != null ) {
					cmp = getOptionalExpansionFileName().compareTo( rhs.getOptionalExpansionFileName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileName() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionFileNameTenantId() != null ) {
				Long lhsExpansionFileNameTenantId = getOptionalExpansionFileNameTenantId();
				if( rhs.getOptionalExpansionFileNameTenantId() != null ) {
					Long rhsExpansionFileNameTenantId = rhs.getOptionalExpansionFileNameTenantId();
					cmp = lhsExpansionFileNameTenantId.compareTo( rhsExpansionFileNameTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionFileNameGelCacheId() != null ) {
				Long lhsExpansionFileNameGelCacheId = getOptionalExpansionFileNameGelCacheId();
				if( rhs.getOptionalExpansionFileNameGelCacheId() != null ) {
					Long rhsExpansionFileNameGelCacheId = rhs.getOptionalExpansionFileNameGelCacheId();
					cmp = lhsExpansionFileNameGelCacheId.compareTo( rhsExpansionFileNameGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionFileNameGelId() != null ) {
				Long lhsExpansionFileNameGelId = getOptionalExpansionFileNameGelId();
				if( rhs.getOptionalExpansionFileNameGelId() != null ) {
					Long rhsExpansionFileNameGelId = rhs.getOptionalExpansionFileNameGelId();
					cmp = lhsExpansionFileNameGelId.compareTo( rhsExpansionFileNameGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameGelId() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbPubGenItemHPKey rhs ) {
			if( getRequiredRevision() < rhs.getRequiredRevision() ) {
				return( -1 );
			}
			else if( getRequiredRevision() > rhs.getRequiredRevision() ) {
				return( 1 );
			}
			if( getRequiredTenantId() < rhs.getRequiredTenantId() ) {
				return( -1 );
			}
			else if( getRequiredTenantId() > rhs.getRequiredTenantId() ) {
				return( 1 );
			}
			if( getRequiredCartridgeId() < rhs.getRequiredCartridgeId() ) {
				return( -1 );
			}
			else if( getRequiredCartridgeId() > rhs.getRequiredCartridgeId() ) {
				return( 1 );
			}
			if( getRequiredItemId() < rhs.getRequiredItemId() ) {
				return( -1 );
			}
			else if( getRequiredItemId() > rhs.getRequiredItemId() ) {
				return( 1 );
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbPubGenFileH rhs ) {
			cmp = super.compareTo( rhs );
			if( cmp != 0 ) {
				return( cmp );
			}
			if( getOptionalGenerateOnce() != null ) {
				if( rhs.getOptionalGenerateOnce() != null ) {
					cmp = getOptionalGenerateOnce().compareTo( rhs.getOptionalGenerateOnce() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalGenerateOnce() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSourceBundle() != null ) {
				if( rhs.getOptionalSourceBundle() != null ) {
					cmp = getOptionalSourceBundle().compareTo( rhs.getOptionalSourceBundle() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSourceBundle() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSourceBundleTenantId() != null ) {
				Long lhsSourceBundleTenantId = getOptionalSourceBundleTenantId();
				if( rhs.getOptionalSourceBundleTenantId() != null ) {
					Long rhsSourceBundleTenantId = rhs.getOptionalSourceBundleTenantId();
					cmp = lhsSourceBundleTenantId.compareTo( rhsSourceBundleTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSourceBundleTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSourceBundleGelCacheId() != null ) {
				Long lhsSourceBundleGelCacheId = getOptionalSourceBundleGelCacheId();
				if( rhs.getOptionalSourceBundleGelCacheId() != null ) {
					Long rhsSourceBundleGelCacheId = rhs.getOptionalSourceBundleGelCacheId();
					cmp = lhsSourceBundleGelCacheId.compareTo( rhsSourceBundleGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSourceBundleGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSourceBundleGelId() != null ) {
				Long lhsSourceBundleGelId = getOptionalSourceBundleGelId();
				if( rhs.getOptionalSourceBundleGelId() != null ) {
					Long rhsSourceBundleGelId = rhs.getOptionalSourceBundleGelId();
					cmp = lhsSourceBundleGelId.compareTo( rhsSourceBundleGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSourceBundleGelId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalModuleName() != null ) {
				if( rhs.getOptionalModuleName() != null ) {
					cmp = getOptionalModuleName().compareTo( rhs.getOptionalModuleName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalModuleName() != null ) {
					return( -1 );
				}
			}
			if( getOptionalModuleNameTenantId() != null ) {
				Long lhsModuleNameTenantId = getOptionalModuleNameTenantId();
				if( rhs.getOptionalModuleNameTenantId() != null ) {
					Long rhsModuleNameTenantId = rhs.getOptionalModuleNameTenantId();
					cmp = lhsModuleNameTenantId.compareTo( rhsModuleNameTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalModuleNameTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalModuleNameGelCacheId() != null ) {
				Long lhsModuleNameGelCacheId = getOptionalModuleNameGelCacheId();
				if( rhs.getOptionalModuleNameGelCacheId() != null ) {
					Long rhsModuleNameGelCacheId = rhs.getOptionalModuleNameGelCacheId();
					cmp = lhsModuleNameGelCacheId.compareTo( rhsModuleNameGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalModuleNameGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalModuleNameGelId() != null ) {
				Long lhsModuleNameGelId = getOptionalModuleNameGelId();
				if( rhs.getOptionalModuleNameGelId() != null ) {
					Long rhsModuleNameGelId = rhs.getOptionalModuleNameGelId();
					cmp = lhsModuleNameGelId.compareTo( rhsModuleNameGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalModuleNameGelId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalBasePackageName() != null ) {
				if( rhs.getOptionalBasePackageName() != null ) {
					cmp = getOptionalBasePackageName().compareTo( rhs.getOptionalBasePackageName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalBasePackageName() != null ) {
					return( -1 );
				}
			}
			if( getOptionalBasePackageTenantId() != null ) {
				Long lhsBasePackageTenantId = getOptionalBasePackageTenantId();
				if( rhs.getOptionalBasePackageTenantId() != null ) {
					Long rhsBasePackageTenantId = rhs.getOptionalBasePackageTenantId();
					cmp = lhsBasePackageTenantId.compareTo( rhsBasePackageTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalBasePackageTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalBasePackageGelCacheId() != null ) {
				Long lhsBasePackageGelCacheId = getOptionalBasePackageGelCacheId();
				if( rhs.getOptionalBasePackageGelCacheId() != null ) {
					Long rhsBasePackageGelCacheId = rhs.getOptionalBasePackageGelCacheId();
					cmp = lhsBasePackageGelCacheId.compareTo( rhsBasePackageGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalBasePackageGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalBasePackageGelId() != null ) {
				Long lhsBasePackageGelId = getOptionalBasePackageGelId();
				if( rhs.getOptionalBasePackageGelId() != null ) {
					Long rhsBasePackageGelId = rhs.getOptionalBasePackageGelId();
					cmp = lhsBasePackageGelId.compareTo( rhsBasePackageGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalBasePackageGelId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSubPackageName() != null ) {
				if( rhs.getOptionalSubPackageName() != null ) {
					cmp = getOptionalSubPackageName().compareTo( rhs.getOptionalSubPackageName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSubPackageName() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSubPackageTenantId() != null ) {
				Long lhsSubPackageTenantId = getOptionalSubPackageTenantId();
				if( rhs.getOptionalSubPackageTenantId() != null ) {
					Long rhsSubPackageTenantId = rhs.getOptionalSubPackageTenantId();
					cmp = lhsSubPackageTenantId.compareTo( rhsSubPackageTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSubPackageTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSubPackageGelCacheId() != null ) {
				Long lhsSubPackageGelCacheId = getOptionalSubPackageGelCacheId();
				if( rhs.getOptionalSubPackageGelCacheId() != null ) {
					Long rhsSubPackageGelCacheId = rhs.getOptionalSubPackageGelCacheId();
					cmp = lhsSubPackageGelCacheId.compareTo( rhsSubPackageGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSubPackageGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSubPackageGelId() != null ) {
				Long lhsSubPackageGelId = getOptionalSubPackageGelId();
				if( rhs.getOptionalSubPackageGelId() != null ) {
					Long rhsSubPackageGelId = rhs.getOptionalSubPackageGelId();
					cmp = lhsSubPackageGelId.compareTo( rhsSubPackageGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSubPackageGelId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionClassName() != null ) {
				if( rhs.getOptionalExpansionClassName() != null ) {
					cmp = getOptionalExpansionClassName().compareTo( rhs.getOptionalExpansionClassName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionClassName() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionClassNameTenantId() != null ) {
				Long lhsExpansionClassNameTenantId = getOptionalExpansionClassNameTenantId();
				if( rhs.getOptionalExpansionClassNameTenantId() != null ) {
					Long rhsExpansionClassNameTenantId = rhs.getOptionalExpansionClassNameTenantId();
					cmp = lhsExpansionClassNameTenantId.compareTo( rhsExpansionClassNameTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionClassNameTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionClassNameGelCacheId() != null ) {
				Long lhsExpansionClassNameGelCacheId = getOptionalExpansionClassNameGelCacheId();
				if( rhs.getOptionalExpansionClassNameGelCacheId() != null ) {
					Long rhsExpansionClassNameGelCacheId = rhs.getOptionalExpansionClassNameGelCacheId();
					cmp = lhsExpansionClassNameGelCacheId.compareTo( rhsExpansionClassNameGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionClassNameGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionClassNameGelId() != null ) {
				Long lhsExpansionClassNameGelId = getOptionalExpansionClassNameGelId();
				if( rhs.getOptionalExpansionClassNameGelId() != null ) {
					Long rhsExpansionClassNameGelId = rhs.getOptionalExpansionClassNameGelId();
					cmp = lhsExpansionClassNameGelId.compareTo( rhsExpansionClassNameGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionClassNameGelId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionKeyName() != null ) {
				if( rhs.getOptionalExpansionKeyName() != null ) {
					cmp = getOptionalExpansionKeyName().compareTo( rhs.getOptionalExpansionKeyName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyName() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionKeyNameTenantId() != null ) {
				Long lhsExpansionKeyNameTenantId = getOptionalExpansionKeyNameTenantId();
				if( rhs.getOptionalExpansionKeyNameTenantId() != null ) {
					Long rhsExpansionKeyNameTenantId = rhs.getOptionalExpansionKeyNameTenantId();
					cmp = lhsExpansionKeyNameTenantId.compareTo( rhsExpansionKeyNameTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyNameTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionKeyNameGelCacheId() != null ) {
				Long lhsExpansionKeyNameGelCacheId = getOptionalExpansionKeyNameGelCacheId();
				if( rhs.getOptionalExpansionKeyNameGelCacheId() != null ) {
					Long rhsExpansionKeyNameGelCacheId = rhs.getOptionalExpansionKeyNameGelCacheId();
					cmp = lhsExpansionKeyNameGelCacheId.compareTo( rhsExpansionKeyNameGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyNameGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionKeyNameGelId() != null ) {
				Long lhsExpansionKeyNameGelId = getOptionalExpansionKeyNameGelId();
				if( rhs.getOptionalExpansionKeyNameGelId() != null ) {
					Long rhsExpansionKeyNameGelId = rhs.getOptionalExpansionKeyNameGelId();
					cmp = lhsExpansionKeyNameGelId.compareTo( rhsExpansionKeyNameGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyNameGelId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionFileName() != null ) {
				if( rhs.getOptionalExpansionFileName() != null ) {
					cmp = getOptionalExpansionFileName().compareTo( rhs.getOptionalExpansionFileName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileName() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionFileNameTenantId() != null ) {
				Long lhsExpansionFileNameTenantId = getOptionalExpansionFileNameTenantId();
				if( rhs.getOptionalExpansionFileNameTenantId() != null ) {
					Long rhsExpansionFileNameTenantId = rhs.getOptionalExpansionFileNameTenantId();
					cmp = lhsExpansionFileNameTenantId.compareTo( rhsExpansionFileNameTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionFileNameGelCacheId() != null ) {
				Long lhsExpansionFileNameGelCacheId = getOptionalExpansionFileNameGelCacheId();
				if( rhs.getOptionalExpansionFileNameGelCacheId() != null ) {
					Long rhsExpansionFileNameGelCacheId = rhs.getOptionalExpansionFileNameGelCacheId();
					cmp = lhsExpansionFileNameGelCacheId.compareTo( rhsExpansionFileNameGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionFileNameGelId() != null ) {
				Long lhsExpansionFileNameGelId = getOptionalExpansionFileNameGelId();
				if( rhs.getOptionalExpansionFileNameGelId() != null ) {
					Long rhsExpansionFileNameGelId = rhs.getOptionalExpansionFileNameGelId();
					cmp = lhsExpansionFileNameGelId.compareTo( rhsExpansionFileNameGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameGelId() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbPubGenFileByXSrcBundleKey rhs ) {
			if( getOptionalSourceBundleTenantId() != null ) {
				Long lhsSourceBundleTenantId = getOptionalSourceBundleTenantId();
				if( rhs.getOptionalSourceBundleTenantId() != null ) {
					Long rhsSourceBundleTenantId = rhs.getOptionalSourceBundleTenantId();
					cmp = lhsSourceBundleTenantId.compareTo( rhsSourceBundleTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSourceBundleTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSourceBundleGelCacheId() != null ) {
				Long lhsSourceBundleGelCacheId = getOptionalSourceBundleGelCacheId();
				if( rhs.getOptionalSourceBundleGelCacheId() != null ) {
					Long rhsSourceBundleGelCacheId = rhs.getOptionalSourceBundleGelCacheId();
					cmp = lhsSourceBundleGelCacheId.compareTo( rhsSourceBundleGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSourceBundleGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSourceBundleGelId() != null ) {
				Long lhsSourceBundleGelId = getOptionalSourceBundleGelId();
				if( rhs.getOptionalSourceBundleGelId() != null ) {
					Long rhsSourceBundleGelId = rhs.getOptionalSourceBundleGelId();
					cmp = lhsSourceBundleGelId.compareTo( rhsSourceBundleGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSourceBundleGelId() != null ) {
					return( -1 );
				}
			}			return( 0 );
		}
		else if( obj instanceof IGiKbPubGenFileByXModNameKey rhs ) {
			if( getOptionalModuleNameTenantId() != null ) {
				Long lhsModuleNameTenantId = getOptionalModuleNameTenantId();
				if( rhs.getOptionalModuleNameTenantId() != null ) {
					Long rhsModuleNameTenantId = rhs.getOptionalModuleNameTenantId();
					cmp = lhsModuleNameTenantId.compareTo( rhsModuleNameTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalModuleNameTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalModuleNameGelCacheId() != null ) {
				Long lhsModuleNameGelCacheId = getOptionalModuleNameGelCacheId();
				if( rhs.getOptionalModuleNameGelCacheId() != null ) {
					Long rhsModuleNameGelCacheId = rhs.getOptionalModuleNameGelCacheId();
					cmp = lhsModuleNameGelCacheId.compareTo( rhsModuleNameGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalModuleNameGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalModuleNameGelId() != null ) {
				Long lhsModuleNameGelId = getOptionalModuleNameGelId();
				if( rhs.getOptionalModuleNameGelId() != null ) {
					Long rhsModuleNameGelId = rhs.getOptionalModuleNameGelId();
					cmp = lhsModuleNameGelId.compareTo( rhsModuleNameGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalModuleNameGelId() != null ) {
					return( -1 );
				}
			}			return( 0 );
		}
		else if( obj instanceof IGiKbPubGenFileByXBasePkgKey rhs ) {
			if( getOptionalBasePackageTenantId() != null ) {
				Long lhsBasePackageTenantId = getOptionalBasePackageTenantId();
				if( rhs.getOptionalBasePackageTenantId() != null ) {
					Long rhsBasePackageTenantId = rhs.getOptionalBasePackageTenantId();
					cmp = lhsBasePackageTenantId.compareTo( rhsBasePackageTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalBasePackageTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalBasePackageGelCacheId() != null ) {
				Long lhsBasePackageGelCacheId = getOptionalBasePackageGelCacheId();
				if( rhs.getOptionalBasePackageGelCacheId() != null ) {
					Long rhsBasePackageGelCacheId = rhs.getOptionalBasePackageGelCacheId();
					cmp = lhsBasePackageGelCacheId.compareTo( rhsBasePackageGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalBasePackageGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalBasePackageGelId() != null ) {
				Long lhsBasePackageGelId = getOptionalBasePackageGelId();
				if( rhs.getOptionalBasePackageGelId() != null ) {
					Long rhsBasePackageGelId = rhs.getOptionalBasePackageGelId();
					cmp = lhsBasePackageGelId.compareTo( rhsBasePackageGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalBasePackageGelId() != null ) {
					return( -1 );
				}
			}			return( 0 );
		}
		else if( obj instanceof IGiKbPubGenFileByXSubPkgKey rhs ) {
			if( getOptionalSubPackageTenantId() != null ) {
				Long lhsSubPackageTenantId = getOptionalSubPackageTenantId();
				if( rhs.getOptionalSubPackageTenantId() != null ) {
					Long rhsSubPackageTenantId = rhs.getOptionalSubPackageTenantId();
					cmp = lhsSubPackageTenantId.compareTo( rhsSubPackageTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSubPackageTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSubPackageGelCacheId() != null ) {
				Long lhsSubPackageGelCacheId = getOptionalSubPackageGelCacheId();
				if( rhs.getOptionalSubPackageGelCacheId() != null ) {
					Long rhsSubPackageGelCacheId = rhs.getOptionalSubPackageGelCacheId();
					cmp = lhsSubPackageGelCacheId.compareTo( rhsSubPackageGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSubPackageGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSubPackageGelId() != null ) {
				Long lhsSubPackageGelId = getOptionalSubPackageGelId();
				if( rhs.getOptionalSubPackageGelId() != null ) {
					Long rhsSubPackageGelId = rhs.getOptionalSubPackageGelId();
					cmp = lhsSubPackageGelId.compareTo( rhsSubPackageGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSubPackageGelId() != null ) {
					return( -1 );
				}
			}			return( 0 );
		}
		else if( obj instanceof IGiKbPubGenFileByXExpClsNameKey rhs ) {
			if( getOptionalExpansionClassNameTenantId() != null ) {
				Long lhsExpansionClassNameTenantId = getOptionalExpansionClassNameTenantId();
				if( rhs.getOptionalExpansionClassNameTenantId() != null ) {
					Long rhsExpansionClassNameTenantId = rhs.getOptionalExpansionClassNameTenantId();
					cmp = lhsExpansionClassNameTenantId.compareTo( rhsExpansionClassNameTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionClassNameTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionClassNameGelCacheId() != null ) {
				Long lhsExpansionClassNameGelCacheId = getOptionalExpansionClassNameGelCacheId();
				if( rhs.getOptionalExpansionClassNameGelCacheId() != null ) {
					Long rhsExpansionClassNameGelCacheId = rhs.getOptionalExpansionClassNameGelCacheId();
					cmp = lhsExpansionClassNameGelCacheId.compareTo( rhsExpansionClassNameGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionClassNameGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionClassNameGelId() != null ) {
				Long lhsExpansionClassNameGelId = getOptionalExpansionClassNameGelId();
				if( rhs.getOptionalExpansionClassNameGelId() != null ) {
					Long rhsExpansionClassNameGelId = rhs.getOptionalExpansionClassNameGelId();
					cmp = lhsExpansionClassNameGelId.compareTo( rhsExpansionClassNameGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionClassNameGelId() != null ) {
					return( -1 );
				}
			}			return( 0 );
		}
		else if( obj instanceof IGiKbPubGenFileByXExpKeyNameKey rhs ) {
			if( getOptionalExpansionKeyNameTenantId() != null ) {
				Long lhsExpansionKeyNameTenantId = getOptionalExpansionKeyNameTenantId();
				if( rhs.getOptionalExpansionKeyNameTenantId() != null ) {
					Long rhsExpansionKeyNameTenantId = rhs.getOptionalExpansionKeyNameTenantId();
					cmp = lhsExpansionKeyNameTenantId.compareTo( rhsExpansionKeyNameTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyNameTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionKeyNameGelCacheId() != null ) {
				Long lhsExpansionKeyNameGelCacheId = getOptionalExpansionKeyNameGelCacheId();
				if( rhs.getOptionalExpansionKeyNameGelCacheId() != null ) {
					Long rhsExpansionKeyNameGelCacheId = rhs.getOptionalExpansionKeyNameGelCacheId();
					cmp = lhsExpansionKeyNameGelCacheId.compareTo( rhsExpansionKeyNameGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyNameGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionKeyNameGelId() != null ) {
				Long lhsExpansionKeyNameGelId = getOptionalExpansionKeyNameGelId();
				if( rhs.getOptionalExpansionKeyNameGelId() != null ) {
					Long rhsExpansionKeyNameGelId = rhs.getOptionalExpansionKeyNameGelId();
					cmp = lhsExpansionKeyNameGelId.compareTo( rhsExpansionKeyNameGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionKeyNameGelId() != null ) {
					return( -1 );
				}
			}			return( 0 );
		}
		else if( obj instanceof IGiKbPubGenFileByXExpFileNameKey rhs ) {
			if( getOptionalExpansionFileNameTenantId() != null ) {
				Long lhsExpansionFileNameTenantId = getOptionalExpansionFileNameTenantId();
				if( rhs.getOptionalExpansionFileNameTenantId() != null ) {
					Long rhsExpansionFileNameTenantId = rhs.getOptionalExpansionFileNameTenantId();
					cmp = lhsExpansionFileNameTenantId.compareTo( rhsExpansionFileNameTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionFileNameGelCacheId() != null ) {
				Long lhsExpansionFileNameGelCacheId = getOptionalExpansionFileNameGelCacheId();
				if( rhs.getOptionalExpansionFileNameGelCacheId() != null ) {
					Long rhsExpansionFileNameGelCacheId = rhs.getOptionalExpansionFileNameGelCacheId();
					cmp = lhsExpansionFileNameGelCacheId.compareTo( rhsExpansionFileNameGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionFileNameGelId() != null ) {
				Long lhsExpansionFileNameGelId = getOptionalExpansionFileNameGelId();
				if( rhs.getOptionalExpansionFileNameGelId() != null ) {
					Long rhsExpansionFileNameGelId = rhs.getOptionalExpansionFileNameGelId();
					cmp = lhsExpansionFileNameGelId.compareTo( rhsExpansionFileNameGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameGelId() != null ) {
					return( -1 );
				}
			}			return( 0 );
		}
		else {
			cmp = super.compareTo( obj );
			return( cmp );
		}
	}

	@Override
	public void set( IGiKbGenItem src ) {
		if( src instanceof GiKbBuffGenFile ) {
			setGenFile( (GiKbBuffGenFile)src );
		}
		else {
			throw new CFUnsupportedClassException( getClass(),
				"compareTo",
				"src",
				src,
				"GiKbBuffGenFile" );
		}
	}

	@Override
	public void setGenFile( IGiKbGenFile src ) {
		super.setGenRule( src );
		setOptionalGenerateOnce(src.getOptionalGenerateOnce());
		setOptionalSourceBundle(src.getOptionalSourceBundle());
		setOptionalSourceBundleTenantId(src.getOptionalSourceBundleTenantId());
		setOptionalSourceBundleGelCacheId(src.getOptionalSourceBundleGelCacheId());
		setOptionalSourceBundleGelId(src.getOptionalSourceBundleGelId());
		setOptionalModuleName(src.getOptionalModuleName());
		setOptionalModuleNameTenantId(src.getOptionalModuleNameTenantId());
		setOptionalModuleNameGelCacheId(src.getOptionalModuleNameGelCacheId());
		setOptionalModuleNameGelId(src.getOptionalModuleNameGelId());
		setOptionalBasePackageName(src.getOptionalBasePackageName());
		setOptionalBasePackageTenantId(src.getOptionalBasePackageTenantId());
		setOptionalBasePackageGelCacheId(src.getOptionalBasePackageGelCacheId());
		setOptionalBasePackageGelId(src.getOptionalBasePackageGelId());
		setOptionalSubPackageName(src.getOptionalSubPackageName());
		setOptionalSubPackageTenantId(src.getOptionalSubPackageTenantId());
		setOptionalSubPackageGelCacheId(src.getOptionalSubPackageGelCacheId());
		setOptionalSubPackageGelId(src.getOptionalSubPackageGelId());
		setOptionalExpansionClassName(src.getOptionalExpansionClassName());
		setOptionalExpansionClassNameTenantId(src.getOptionalExpansionClassNameTenantId());
		setOptionalExpansionClassNameGelCacheId(src.getOptionalExpansionClassNameGelCacheId());
		setOptionalExpansionClassNameGelId(src.getOptionalExpansionClassNameGelId());
		setOptionalExpansionKeyName(src.getOptionalExpansionKeyName());
		setOptionalExpansionKeyNameTenantId(src.getOptionalExpansionKeyNameTenantId());
		setOptionalExpansionKeyNameGelCacheId(src.getOptionalExpansionKeyNameGelCacheId());
		setOptionalExpansionKeyNameGelId(src.getOptionalExpansionKeyNameGelId());
		setOptionalExpansionFileName(src.getOptionalExpansionFileName());
		setOptionalExpansionFileNameTenantId(src.getOptionalExpansionFileNameTenantId());
		setOptionalExpansionFileNameGelCacheId(src.getOptionalExpansionFileNameGelCacheId());
		setOptionalExpansionFileNameGelId(src.getOptionalExpansionFileNameGelId());
	}

	@Override
	public void set( IGiKbGenItemH src ) {
		if( src instanceof IGiKbGenFileH ) {
			setGenFile( (IGiKbGenFileH)src );
		}
		else {
			throw new CFUnsupportedClassException( getClass(),
					"set",
					"src",
					src,
					"IGiKbGenFileH" );
		}
	}

	@Override
	public void setGenFile( IGiKbGenFileH src ) {
		super.setGenRule( src );
		setOptionalGenerateOnce(src.getOptionalGenerateOnce());
		setOptionalSourceBundle(src.getOptionalSourceBundle());
		setOptionalSourceBundleTenantId(src.getOptionalSourceBundleTenantId());
		setOptionalSourceBundleGelCacheId(src.getOptionalSourceBundleGelCacheId());
		setOptionalSourceBundleGelId(src.getOptionalSourceBundleGelId());
		setOptionalModuleName(src.getOptionalModuleName());
		setOptionalModuleNameTenantId(src.getOptionalModuleNameTenantId());
		setOptionalModuleNameGelCacheId(src.getOptionalModuleNameGelCacheId());
		setOptionalModuleNameGelId(src.getOptionalModuleNameGelId());
		setOptionalBasePackageName(src.getOptionalBasePackageName());
		setOptionalBasePackageTenantId(src.getOptionalBasePackageTenantId());
		setOptionalBasePackageGelCacheId(src.getOptionalBasePackageGelCacheId());
		setOptionalBasePackageGelId(src.getOptionalBasePackageGelId());
		setOptionalSubPackageName(src.getOptionalSubPackageName());
		setOptionalSubPackageTenantId(src.getOptionalSubPackageTenantId());
		setOptionalSubPackageGelCacheId(src.getOptionalSubPackageGelCacheId());
		setOptionalSubPackageGelId(src.getOptionalSubPackageGelId());
		setOptionalExpansionClassName(src.getOptionalExpansionClassName());
		setOptionalExpansionClassNameTenantId(src.getOptionalExpansionClassNameTenantId());
		setOptionalExpansionClassNameGelCacheId(src.getOptionalExpansionClassNameGelCacheId());
		setOptionalExpansionClassNameGelId(src.getOptionalExpansionClassNameGelId());
		setOptionalExpansionKeyName(src.getOptionalExpansionKeyName());
		setOptionalExpansionKeyNameTenantId(src.getOptionalExpansionKeyNameTenantId());
		setOptionalExpansionKeyNameGelCacheId(src.getOptionalExpansionKeyNameGelCacheId());
		setOptionalExpansionKeyNameGelId(src.getOptionalExpansionKeyNameGelId());
		setOptionalExpansionFileName(src.getOptionalExpansionFileName());
		setOptionalExpansionFileNameTenantId(src.getOptionalExpansionFileNameTenantId());
		setOptionalExpansionFileNameGelCacheId(src.getOptionalExpansionFileNameGelCacheId());
		setOptionalExpansionFileNameGelId(src.getOptionalExpansionFileNameGelId());
	}

	@Override
	public void set( IGiKbProtGenItem src ) {
		if( src instanceof GiKbProtBuffGenFile ) {
			setGenFile( (GiKbProtBuffGenFile)src );
		}
		else {
			throw new CFUnsupportedClassException( getClass(),
				"compareTo",
				"src",
				src,
				"GiKbProtBuffGenFile" );
		}
	}

	@Override
	public void setGenFile( IGiKbProtGenFile src ) {
		super.setGenRule( src );
		setOptionalGenerateOnce(src.getOptionalGenerateOnce());
		setOptionalSourceBundle(src.getOptionalSourceBundle());
		setOptionalSourceBundleTenantId(src.getOptionalSourceBundleTenantId());
		setOptionalSourceBundleGelCacheId(src.getOptionalSourceBundleGelCacheId());
		setOptionalSourceBundleGelId(src.getOptionalSourceBundleGelId());
		setOptionalModuleName(src.getOptionalModuleName());
		setOptionalModuleNameTenantId(src.getOptionalModuleNameTenantId());
		setOptionalModuleNameGelCacheId(src.getOptionalModuleNameGelCacheId());
		setOptionalModuleNameGelId(src.getOptionalModuleNameGelId());
		setOptionalBasePackageName(src.getOptionalBasePackageName());
		setOptionalBasePackageTenantId(src.getOptionalBasePackageTenantId());
		setOptionalBasePackageGelCacheId(src.getOptionalBasePackageGelCacheId());
		setOptionalBasePackageGelId(src.getOptionalBasePackageGelId());
		setOptionalSubPackageName(src.getOptionalSubPackageName());
		setOptionalSubPackageTenantId(src.getOptionalSubPackageTenantId());
		setOptionalSubPackageGelCacheId(src.getOptionalSubPackageGelCacheId());
		setOptionalSubPackageGelId(src.getOptionalSubPackageGelId());
		setOptionalExpansionClassName(src.getOptionalExpansionClassName());
		setOptionalExpansionClassNameTenantId(src.getOptionalExpansionClassNameTenantId());
		setOptionalExpansionClassNameGelCacheId(src.getOptionalExpansionClassNameGelCacheId());
		setOptionalExpansionClassNameGelId(src.getOptionalExpansionClassNameGelId());
		setOptionalExpansionKeyName(src.getOptionalExpansionKeyName());
		setOptionalExpansionKeyNameTenantId(src.getOptionalExpansionKeyNameTenantId());
		setOptionalExpansionKeyNameGelCacheId(src.getOptionalExpansionKeyNameGelCacheId());
		setOptionalExpansionKeyNameGelId(src.getOptionalExpansionKeyNameGelId());
		setOptionalExpansionFileName(src.getOptionalExpansionFileName());
		setOptionalExpansionFileNameTenantId(src.getOptionalExpansionFileNameTenantId());
		setOptionalExpansionFileNameGelCacheId(src.getOptionalExpansionFileNameGelCacheId());
		setOptionalExpansionFileNameGelId(src.getOptionalExpansionFileNameGelId());
	}

	@Override
	public void set( IGiKbProtGenItemH src ) {
		if( src instanceof IGiKbProtGenFileH ) {
			setGenFile( (IGiKbProtGenFileH)src );
		}
		else {
			throw new CFUnsupportedClassException( getClass(),
					"set",
					"src",
					src,
					"IGiKbProtGenFileH" );
		}
	}

	@Override
	public void setGenFile( IGiKbProtGenFileH src ) {
		super.setGenRule( src );
		setOptionalGenerateOnce(src.getOptionalGenerateOnce());
		setOptionalSourceBundle(src.getOptionalSourceBundle());
		setOptionalSourceBundleTenantId(src.getOptionalSourceBundleTenantId());
		setOptionalSourceBundleGelCacheId(src.getOptionalSourceBundleGelCacheId());
		setOptionalSourceBundleGelId(src.getOptionalSourceBundleGelId());
		setOptionalModuleName(src.getOptionalModuleName());
		setOptionalModuleNameTenantId(src.getOptionalModuleNameTenantId());
		setOptionalModuleNameGelCacheId(src.getOptionalModuleNameGelCacheId());
		setOptionalModuleNameGelId(src.getOptionalModuleNameGelId());
		setOptionalBasePackageName(src.getOptionalBasePackageName());
		setOptionalBasePackageTenantId(src.getOptionalBasePackageTenantId());
		setOptionalBasePackageGelCacheId(src.getOptionalBasePackageGelCacheId());
		setOptionalBasePackageGelId(src.getOptionalBasePackageGelId());
		setOptionalSubPackageName(src.getOptionalSubPackageName());
		setOptionalSubPackageTenantId(src.getOptionalSubPackageTenantId());
		setOptionalSubPackageGelCacheId(src.getOptionalSubPackageGelCacheId());
		setOptionalSubPackageGelId(src.getOptionalSubPackageGelId());
		setOptionalExpansionClassName(src.getOptionalExpansionClassName());
		setOptionalExpansionClassNameTenantId(src.getOptionalExpansionClassNameTenantId());
		setOptionalExpansionClassNameGelCacheId(src.getOptionalExpansionClassNameGelCacheId());
		setOptionalExpansionClassNameGelId(src.getOptionalExpansionClassNameGelId());
		setOptionalExpansionKeyName(src.getOptionalExpansionKeyName());
		setOptionalExpansionKeyNameTenantId(src.getOptionalExpansionKeyNameTenantId());
		setOptionalExpansionKeyNameGelCacheId(src.getOptionalExpansionKeyNameGelCacheId());
		setOptionalExpansionKeyNameGelId(src.getOptionalExpansionKeyNameGelId());
		setOptionalExpansionFileName(src.getOptionalExpansionFileName());
		setOptionalExpansionFileNameTenantId(src.getOptionalExpansionFileNameTenantId());
		setOptionalExpansionFileNameGelCacheId(src.getOptionalExpansionFileNameGelCacheId());
		setOptionalExpansionFileNameGelId(src.getOptionalExpansionFileNameGelId());
	}

	@Override
	public void set( IGiKbPubGenItem src ) {
		if( src instanceof GiKbPubBuffGenFile ) {
			setGenFile( (GiKbPubBuffGenFile)src );
		}
		else {
			throw new CFUnsupportedClassException( getClass(),
				"compareTo",
				"src",
				src,
				"GiKbPubBuffGenFile" );
		}
	}

	@Override
	public void setGenFile( IGiKbPubGenFile src ) {
		super.setGenRule( src );
		setOptionalGenerateOnce(src.getOptionalGenerateOnce());
		setOptionalSourceBundle(src.getOptionalSourceBundle());
		setOptionalSourceBundleTenantId(src.getOptionalSourceBundleTenantId());
		setOptionalSourceBundleGelCacheId(src.getOptionalSourceBundleGelCacheId());
		setOptionalSourceBundleGelId(src.getOptionalSourceBundleGelId());
		setOptionalModuleName(src.getOptionalModuleName());
		setOptionalModuleNameTenantId(src.getOptionalModuleNameTenantId());
		setOptionalModuleNameGelCacheId(src.getOptionalModuleNameGelCacheId());
		setOptionalModuleNameGelId(src.getOptionalModuleNameGelId());
		setOptionalBasePackageName(src.getOptionalBasePackageName());
		setOptionalBasePackageTenantId(src.getOptionalBasePackageTenantId());
		setOptionalBasePackageGelCacheId(src.getOptionalBasePackageGelCacheId());
		setOptionalBasePackageGelId(src.getOptionalBasePackageGelId());
		setOptionalSubPackageName(src.getOptionalSubPackageName());
		setOptionalSubPackageTenantId(src.getOptionalSubPackageTenantId());
		setOptionalSubPackageGelCacheId(src.getOptionalSubPackageGelCacheId());
		setOptionalSubPackageGelId(src.getOptionalSubPackageGelId());
		setOptionalExpansionClassName(src.getOptionalExpansionClassName());
		setOptionalExpansionClassNameTenantId(src.getOptionalExpansionClassNameTenantId());
		setOptionalExpansionClassNameGelCacheId(src.getOptionalExpansionClassNameGelCacheId());
		setOptionalExpansionClassNameGelId(src.getOptionalExpansionClassNameGelId());
		setOptionalExpansionKeyName(src.getOptionalExpansionKeyName());
		setOptionalExpansionKeyNameTenantId(src.getOptionalExpansionKeyNameTenantId());
		setOptionalExpansionKeyNameGelCacheId(src.getOptionalExpansionKeyNameGelCacheId());
		setOptionalExpansionKeyNameGelId(src.getOptionalExpansionKeyNameGelId());
		setOptionalExpansionFileName(src.getOptionalExpansionFileName());
		setOptionalExpansionFileNameTenantId(src.getOptionalExpansionFileNameTenantId());
		setOptionalExpansionFileNameGelCacheId(src.getOptionalExpansionFileNameGelCacheId());
		setOptionalExpansionFileNameGelId(src.getOptionalExpansionFileNameGelId());
	}

	@Override
	public void set( IGiKbPubGenItemH src ) {
		if( src instanceof IGiKbPubGenFileH ) {
			setGenFile( (IGiKbPubGenFileH)src );
		}
		else {
			throw new CFUnsupportedClassException( getClass(),
					"set",
					"src",
					src,
					"IGiKbPubGenFileH" );
		}
	}

	@Override
	public void setGenFile( IGiKbPubGenFileH src ) {
		super.setGenRule( src );
		setOptionalGenerateOnce(src.getOptionalGenerateOnce());
		setOptionalSourceBundle(src.getOptionalSourceBundle());
		setOptionalSourceBundleTenantId(src.getOptionalSourceBundleTenantId());
		setOptionalSourceBundleGelCacheId(src.getOptionalSourceBundleGelCacheId());
		setOptionalSourceBundleGelId(src.getOptionalSourceBundleGelId());
		setOptionalModuleName(src.getOptionalModuleName());
		setOptionalModuleNameTenantId(src.getOptionalModuleNameTenantId());
		setOptionalModuleNameGelCacheId(src.getOptionalModuleNameGelCacheId());
		setOptionalModuleNameGelId(src.getOptionalModuleNameGelId());
		setOptionalBasePackageName(src.getOptionalBasePackageName());
		setOptionalBasePackageTenantId(src.getOptionalBasePackageTenantId());
		setOptionalBasePackageGelCacheId(src.getOptionalBasePackageGelCacheId());
		setOptionalBasePackageGelId(src.getOptionalBasePackageGelId());
		setOptionalSubPackageName(src.getOptionalSubPackageName());
		setOptionalSubPackageTenantId(src.getOptionalSubPackageTenantId());
		setOptionalSubPackageGelCacheId(src.getOptionalSubPackageGelCacheId());
		setOptionalSubPackageGelId(src.getOptionalSubPackageGelId());
		setOptionalExpansionClassName(src.getOptionalExpansionClassName());
		setOptionalExpansionClassNameTenantId(src.getOptionalExpansionClassNameTenantId());
		setOptionalExpansionClassNameGelCacheId(src.getOptionalExpansionClassNameGelCacheId());
		setOptionalExpansionClassNameGelId(src.getOptionalExpansionClassNameGelId());
		setOptionalExpansionKeyName(src.getOptionalExpansionKeyName());
		setOptionalExpansionKeyNameTenantId(src.getOptionalExpansionKeyNameTenantId());
		setOptionalExpansionKeyNameGelCacheId(src.getOptionalExpansionKeyNameGelCacheId());
		setOptionalExpansionKeyNameGelId(src.getOptionalExpansionKeyNameGelId());
		setOptionalExpansionFileName(src.getOptionalExpansionFileName());
		setOptionalExpansionFileNameTenantId(src.getOptionalExpansionFileNameTenantId());
		setOptionalExpansionFileNameGelCacheId(src.getOptionalExpansionFileNameGelCacheId());
		setOptionalExpansionFileNameGelId(src.getOptionalExpansionFileNameGelId());
	}

	@Override
	public String getXmlAttrFragment() {
		String ret = super.getXmlAttrFragment() 
			+ " RequiredTenantId=" + "\"" + Long.toString( getRequiredTenantId() ) + "\""
			+ " RequiredCartridgeId=" + "\"" + Long.toString( getRequiredCartridgeId() ) + "\""
			+ " RequiredItemId=" + "\"" + Long.toString( getRequiredItemId() ) + "\""
			+ " OptionalGenerateOnce=" + ( ( getOptionalGenerateOnce() == null ) ? "null" : "\"" + StringEscapeUtils.escapeXml11( getOptionalGenerateOnce() ) + "\"" )
			+ " OptionalSourceBundle=" + ( ( getOptionalSourceBundle() == null ) ? "null" : "\"" + StringEscapeUtils.escapeXml11( getOptionalSourceBundle() ) + "\"" )
			+ " OptionalSourceBundleTenantId=" + ( ( getOptionalSourceBundleTenantId() == null ) ? "null" : "\"" + getOptionalSourceBundleTenantId().toString() + "\"" )
			+ " OptionalSourceBundleGelCacheId=" + ( ( getOptionalSourceBundleGelCacheId() == null ) ? "null" : "\"" + getOptionalSourceBundleGelCacheId().toString() + "\"" )
			+ " OptionalSourceBundleGelId=" + ( ( getOptionalSourceBundleGelId() == null ) ? "null" : "\"" + getOptionalSourceBundleGelId().toString() + "\"" )
			+ " OptionalModuleName=" + ( ( getOptionalModuleName() == null ) ? "null" : "\"" + StringEscapeUtils.escapeXml11( getOptionalModuleName() ) + "\"" )
			+ " OptionalModuleNameTenantId=" + ( ( getOptionalModuleNameTenantId() == null ) ? "null" : "\"" + getOptionalModuleNameTenantId().toString() + "\"" )
			+ " OptionalModuleNameGelCacheId=" + ( ( getOptionalModuleNameGelCacheId() == null ) ? "null" : "\"" + getOptionalModuleNameGelCacheId().toString() + "\"" )
			+ " OptionalModuleNameGelId=" + ( ( getOptionalModuleNameGelId() == null ) ? "null" : "\"" + getOptionalModuleNameGelId().toString() + "\"" )
			+ " OptionalBasePackageName=" + ( ( getOptionalBasePackageName() == null ) ? "null" : "\"" + StringEscapeUtils.escapeXml11( getOptionalBasePackageName() ) + "\"" )
			+ " OptionalBasePackageTenantId=" + ( ( getOptionalBasePackageTenantId() == null ) ? "null" : "\"" + getOptionalBasePackageTenantId().toString() + "\"" )
			+ " OptionalBasePackageGelCacheId=" + ( ( getOptionalBasePackageGelCacheId() == null ) ? "null" : "\"" + getOptionalBasePackageGelCacheId().toString() + "\"" )
			+ " OptionalBasePackageGelId=" + ( ( getOptionalBasePackageGelId() == null ) ? "null" : "\"" + getOptionalBasePackageGelId().toString() + "\"" )
			+ " OptionalSubPackageName=" + ( ( getOptionalSubPackageName() == null ) ? "null" : "\"" + StringEscapeUtils.escapeXml11( getOptionalSubPackageName() ) + "\"" )
			+ " OptionalSubPackageTenantId=" + ( ( getOptionalSubPackageTenantId() == null ) ? "null" : "\"" + getOptionalSubPackageTenantId().toString() + "\"" )
			+ " OptionalSubPackageGelCacheId=" + ( ( getOptionalSubPackageGelCacheId() == null ) ? "null" : "\"" + getOptionalSubPackageGelCacheId().toString() + "\"" )
			+ " OptionalSubPackageGelId=" + ( ( getOptionalSubPackageGelId() == null ) ? "null" : "\"" + getOptionalSubPackageGelId().toString() + "\"" )
			+ " OptionalExpansionClassName=" + ( ( getOptionalExpansionClassName() == null ) ? "null" : "\"" + StringEscapeUtils.escapeXml11( getOptionalExpansionClassName() ) + "\"" )
			+ " OptionalExpansionClassNameTenantId=" + ( ( getOptionalExpansionClassNameTenantId() == null ) ? "null" : "\"" + getOptionalExpansionClassNameTenantId().toString() + "\"" )
			+ " OptionalExpansionClassNameGelCacheId=" + ( ( getOptionalExpansionClassNameGelCacheId() == null ) ? "null" : "\"" + getOptionalExpansionClassNameGelCacheId().toString() + "\"" )
			+ " OptionalExpansionClassNameGelId=" + ( ( getOptionalExpansionClassNameGelId() == null ) ? "null" : "\"" + getOptionalExpansionClassNameGelId().toString() + "\"" )
			+ " OptionalExpansionKeyName=" + ( ( getOptionalExpansionKeyName() == null ) ? "null" : "\"" + StringEscapeUtils.escapeXml11( getOptionalExpansionKeyName() ) + "\"" )
			+ " OptionalExpansionKeyNameTenantId=" + ( ( getOptionalExpansionKeyNameTenantId() == null ) ? "null" : "\"" + getOptionalExpansionKeyNameTenantId().toString() + "\"" )
			+ " OptionalExpansionKeyNameGelCacheId=" + ( ( getOptionalExpansionKeyNameGelCacheId() == null ) ? "null" : "\"" + getOptionalExpansionKeyNameGelCacheId().toString() + "\"" )
			+ " OptionalExpansionKeyNameGelId=" + ( ( getOptionalExpansionKeyNameGelId() == null ) ? "null" : "\"" + getOptionalExpansionKeyNameGelId().toString() + "\"" )
			+ " OptionalExpansionFileName=" + ( ( getOptionalExpansionFileName() == null ) ? "null" : "\"" + StringEscapeUtils.escapeXml11( getOptionalExpansionFileName() ) + "\"" )
			+ " OptionalExpansionFileNameTenantId=" + ( ( getOptionalExpansionFileNameTenantId() == null ) ? "null" : "\"" + getOptionalExpansionFileNameTenantId().toString() + "\"" )
			+ " OptionalExpansionFileNameGelCacheId=" + ( ( getOptionalExpansionFileNameGelCacheId() == null ) ? "null" : "\"" + getOptionalExpansionFileNameGelCacheId().toString() + "\"" )
			+ " OptionalExpansionFileNameGelId=" + ( ( getOptionalExpansionFileNameGelId() == null ) ? "null" : "\"" + getOptionalExpansionFileNameGelId().toString() + "\"" );
		return( ret );
	}

	@Override
	public String toString() {
		String ret = "<GiKbBuffGenFile" + getXmlAttrFragment() + "/>";
		return( ret );
	}
}
