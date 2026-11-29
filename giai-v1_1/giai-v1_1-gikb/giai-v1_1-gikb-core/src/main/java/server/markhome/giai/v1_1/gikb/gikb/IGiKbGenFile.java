// Description: Java 25 interface for a GenFile record declementation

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

package server.markhome.giai.v1_1.gikb.gikb;

import java.io.Serializable;
import java.math.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.CFXmlUtil;

import server.markhome.giai.v1_1.gikb.gikbprotobj.*;

/**
 *	IGiKbGenFile persistence instances have CodeVis Public, meaning that any user interface or referencing schema can access it.
 */
public interface IGiKbGenFile
	extends IGiKbGenRule
{
	public static final long SOURCEBUNDLETENANTID_MIN_VALUE = 0L;
	public static final long SOURCEBUNDLEGELCACHEID_MIN_VALUE = 0L;
	public static final long SOURCEBUNDLEGELID_MIN_VALUE = 0L;
	public static final long MODULENAMETENANTID_MIN_VALUE = 0L;
	public static final long MODULENAMEGELCACHEID_MIN_VALUE = 0L;
	public static final long MODULENAMEGELID_MIN_VALUE = 0L;
	public static final long BASEPACKAGETENANTID_MIN_VALUE = 0L;
	public static final long BASEPACKAGEGELCACHEID_MIN_VALUE = 0L;
	public static final long BASEPACKAGEGELID_MIN_VALUE = 0L;
	public static final long SUBPACKAGETENANTID_MIN_VALUE = 0L;
	public static final long SUBPACKAGEGELCACHEID_MIN_VALUE = 0L;
	public static final long SUBPACKAGEGELID_MIN_VALUE = 0L;
	public static final long EXPANSIONCLASSNAMETENANTID_MIN_VALUE = 0L;
	public static final long EXPANSIONCLASSNAMEGELCACHEID_MIN_VALUE = 0L;
	public static final long EXPANSIONCLASSNAMEGELID_MIN_VALUE = 0L;
	public static final long EXPANSIONKEYNAMETENANTID_MIN_VALUE = 0L;
	public static final long EXPANSIONKEYNAMEGELCACHEID_MIN_VALUE = 0L;
	public static final long EXPANSIONKEYNAMEGELID_MIN_VALUE = 0L;
	public static final long EXPANSIONFILENAMETENANTID_MIN_VALUE = 0L;
	public static final long EXPANSIONFILENAMEGELCACHEID_MIN_VALUE = 0L;
	public static final long EXPANSIONFILENAMEGELID_MIN_VALUE = 0L;
	public static final String GENERATEONCE_INIT_VALUE = new String( "" );
	public static final String SOURCEBUNDLE_INIT_VALUE = new String( "" );
	public static final long SOURCEBUNDLETENANTID_INIT_VALUE = 0L;
	public static final long SOURCEBUNDLEGELCACHEID_INIT_VALUE = 0L;
	public static final long SOURCEBUNDLEGELID_INIT_VALUE = 0L;
	public static final String MODULENAME_INIT_VALUE = new String( "" );
	public static final long MODULENAMETENANTID_INIT_VALUE = 0L;
	public static final long MODULENAMEGELCACHEID_INIT_VALUE = 0L;
	public static final long MODULENAMEGELID_INIT_VALUE = 0L;
	public static final String BASEPACKAGENAME_INIT_VALUE = new String( "" );
	public static final long BASEPACKAGETENANTID_INIT_VALUE = 0L;
	public static final long BASEPACKAGEGELCACHEID_INIT_VALUE = 0L;
	public static final long BASEPACKAGEGELID_INIT_VALUE = 0L;
	public static final String SUBPACKAGENAME_INIT_VALUE = new String( "" );
	public static final long SUBPACKAGETENANTID_INIT_VALUE = 0L;
	public static final long SUBPACKAGEGELCACHEID_INIT_VALUE = 0L;
	public static final long SUBPACKAGEGELID_INIT_VALUE = 0L;
	public static final String EXPANSIONCLASSNAME_INIT_VALUE = new String( "" );
	public static final long EXPANSIONCLASSNAMETENANTID_INIT_VALUE = 0L;
	public static final long EXPANSIONCLASSNAMEGELCACHEID_INIT_VALUE = 0L;
	public static final long EXPANSIONCLASSNAMEGELID_INIT_VALUE = 0L;
	public static final String EXPANSIONKEYNAME_INIT_VALUE = new String( "" );
	public static final long EXPANSIONKEYNAMETENANTID_INIT_VALUE = 0L;
	public static final long EXPANSIONKEYNAMEGELCACHEID_INIT_VALUE = 0L;
	public static final long EXPANSIONKEYNAMEGELID_INIT_VALUE = 0L;
	public static final String EXPANSIONFILENAME_INIT_VALUE = new String( "" );
	public static final long EXPANSIONFILENAMETENANTID_INIT_VALUE = 0L;
	public static final long EXPANSIONFILENAMEGELCACHEID_INIT_VALUE = 0L;
	public static final long EXPANSIONFILENAMEGELID_INIT_VALUE = 0L;
	public final static int CLASS_CODE = 0xa932;
	public final static String S_CLASS_CODE = "a932";

	public IGiKbGelExecutable getOptionalComponentsSrcBundleGel();

	public IGiKbGelExecutable getOptionalComponentsBasePackageGel();

	public IGiKbGelExecutable getOptionalComponentsModuleNameGel();

	public IGiKbGelExecutable getOptionalComponentsSubPackageGel();

	public IGiKbGelExecutable getOptionalComponentsExpClassGel();

	public IGiKbGelExecutable getOptionalComponentsExpKeyNameGel();

	public IGiKbGelExecutable getOptionalComponentsExpFileNameGel();

	public String getOptionalGenerateOnce();
	public void setOptionalGenerateOnce( String value );
	public String getOptionalSourceBundle();
	public void setOptionalSourceBundle( String value );
	public Long getOptionalSourceBundleTenantId();
	public void setOptionalSourceBundleTenantId( Long value );
	public Long getOptionalSourceBundleGelCacheId();
	public void setOptionalSourceBundleGelCacheId( Long value );
	public Long getOptionalSourceBundleGelId();
	public void setOptionalSourceBundleGelId( Long value );
	public String getOptionalModuleName();
	public void setOptionalModuleName( String value );
	public Long getOptionalModuleNameTenantId();
	public void setOptionalModuleNameTenantId( Long value );
	public Long getOptionalModuleNameGelCacheId();
	public void setOptionalModuleNameGelCacheId( Long value );
	public Long getOptionalModuleNameGelId();
	public void setOptionalModuleNameGelId( Long value );
	public String getOptionalBasePackageName();
	public void setOptionalBasePackageName( String value );
	public Long getOptionalBasePackageTenantId();
	public void setOptionalBasePackageTenantId( Long value );
	public Long getOptionalBasePackageGelCacheId();
	public void setOptionalBasePackageGelCacheId( Long value );
	public Long getOptionalBasePackageGelId();
	public void setOptionalBasePackageGelId( Long value );
	public String getOptionalSubPackageName();
	public void setOptionalSubPackageName( String value );
	public Long getOptionalSubPackageTenantId();
	public void setOptionalSubPackageTenantId( Long value );
	public Long getOptionalSubPackageGelCacheId();
	public void setOptionalSubPackageGelCacheId( Long value );
	public Long getOptionalSubPackageGelId();
	public void setOptionalSubPackageGelId( Long value );
	public String getOptionalExpansionClassName();
	public void setOptionalExpansionClassName( String value );
	public Long getOptionalExpansionClassNameTenantId();
	public void setOptionalExpansionClassNameTenantId( Long value );
	public Long getOptionalExpansionClassNameGelCacheId();
	public void setOptionalExpansionClassNameGelCacheId( Long value );
	public Long getOptionalExpansionClassNameGelId();
	public void setOptionalExpansionClassNameGelId( Long value );
	public String getOptionalExpansionKeyName();
	public void setOptionalExpansionKeyName( String value );
	public Long getOptionalExpansionKeyNameTenantId();
	public void setOptionalExpansionKeyNameTenantId( Long value );
	public Long getOptionalExpansionKeyNameGelCacheId();
	public void setOptionalExpansionKeyNameGelCacheId( Long value );
	public Long getOptionalExpansionKeyNameGelId();
	public void setOptionalExpansionKeyNameGelId( Long value );
	public String getOptionalExpansionFileName();
	public void setOptionalExpansionFileName( String value );
	public Long getOptionalExpansionFileNameTenantId();
	public void setOptionalExpansionFileNameTenantId( Long value );
	public Long getOptionalExpansionFileNameGelCacheId();
	public void setOptionalExpansionFileNameGelCacheId( Long value );
	public Long getOptionalExpansionFileNameGelId();
	public void setOptionalExpansionFileNameGelId( Long value );
	public boolean equals( Object obj );

	public int hashCode();

	public int compareTo( Object obj );

	public void set( IGiKbGenItem src );

	public void setGenFile( IGiKbGenFile src );

	public void set( IGiKbGenItemH src );

	public void setGenFile( IGiKbGenFileH src );

	public void set( IGiKbProtGenItem src );

	public void setGenFile( IGiKbProtGenFile src );

	public void set( IGiKbProtGenItemH src );

	public void setGenFile( IGiKbProtGenFileH src );

	public void set( IGiKbPubGenItem src );

	public void setGenFile( IGiKbPubGenFile src );

	public void set( IGiKbPubGenItemH src );

	public void setGenFile( IGiKbPubGenFileH src );

	public String getXmlAttrFragment();

	public String toString();
}
