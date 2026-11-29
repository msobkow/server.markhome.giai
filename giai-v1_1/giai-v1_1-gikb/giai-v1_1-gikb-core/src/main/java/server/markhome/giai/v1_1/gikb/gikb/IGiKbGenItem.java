// Description: Java 25 interface for a GenItem record declementation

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
 *	IGiKbGenItem persistence instances have CodeVis Public, meaning that any user interface or referencing schema can access it.
 */
public interface IGiKbGenItem
{
	public static final long TENANTID_MIN_VALUE = 0L;
	public static final long CARTRIDGEID_MIN_VALUE = 0L;
	public static final long ITEMID_MIN_VALUE = 0L;
	public static final short RULETYPEID_MIN_VALUE = (short)0;
	public static final short TOOLSETID_MIN_VALUE = (short)0;
	public static final short SCOPEDEFID_MIN_VALUE = (short)0;
	public static final short GENDEFID_MIN_VALUE = (short)0;
	public static final long GELEXECUTABLETENANTID_MIN_VALUE = 0L;
	public static final long GELEXECUTABLEGELCACHEID_MIN_VALUE = 0L;
	public static final long GELEXECUTABLEID_MIN_VALUE = 0L;
	public static final long PROBETENANTID_MIN_VALUE = 0L;
	public static final long PROBECARTRIDGEID_MIN_VALUE = 0L;
	public static final long PROBEGENITEMID_MIN_VALUE = 0L;
	public static final long ITEMID_MAX_VALUE = 2147483647L;
	public static final short RULETYPEID_MAX_VALUE = (short)32767;
	public static final short TOOLSETID_MAX_VALUE = (short)32767;
	public static final short SCOPEDEFID_MAX_VALUE = (short)32767;
	public static final short GENDEFID_MAX_VALUE = (short)32767;
	public static final long PROBEGENITEMID_MAX_VALUE = 2147483647L;
	public static final long TENANTID_INIT_VALUE = 0L;
	public static final long CARTRIDGEID_INIT_VALUE = 0L;
	public static final long ITEMID_INIT_VALUE = 0L;
	public static final short RULETYPEID_INIT_VALUE = (short)0;
	public static final String NAME_INIT_VALUE = new String( "" );
	public static final short TOOLSETID_INIT_VALUE = (short)0;
	public static final short SCOPEDEFID_INIT_VALUE = (short)0;
	public static final short GENDEFID_INIT_VALUE = (short)0;
	public static final long GELEXECUTABLETENANTID_INIT_VALUE = 0L;
	public static final long GELEXECUTABLEGELCACHEID_INIT_VALUE = 0L;
	public static final long GELEXECUTABLEID_INIT_VALUE = 0L;
	public static final long PROBETENANTID_INIT_VALUE = 0L;
	public static final long PROBECARTRIDGEID_INIT_VALUE = 0L;
	public static final long PROBEGENITEMID_INIT_VALUE = 0L;
	public final static int CLASS_CODE = 0xa920;
	public final static String S_CLASS_CODE = "a920";

	public int getClassCode();

	public IGiKbGenItemPKey getPKey();
	public void setPKey(IGiKbGenItemPKey pkey );
	public IGiKbTenant getRequiredOwnerTenant();

	public void setRequiredOwnerTenant(long argTenantId);

	public void setRequiredOwnerTenant(IGiKbTenant argObj);

	public void setRequiredOwnerTenant(IGiKbProtTenant argObj);

	public void setRequiredOwnerTenant(IGiKbPubTenant argObj);

	public IGiKbRuleCart getRequiredContainerCartridge();

	public void setRequiredContainerCartridge(long argTenantId,
		long argCartridgeId);

	public void setRequiredContainerCartridge(IGiKbRuleCart argObj);

	public void setRequiredContainerCartridge(IGiKbProtRuleCart argObj);

	public void setRequiredContainerCartridge(IGiKbPubRuleCart argObj);

	public long getRequiredTenantId();

	public void setRequiredTenantId(long value);

	public long getRequiredCartridgeId();

	public void setRequiredCartridgeId(long value);

	public long getRequiredItemId();

	public void setRequiredItemId(long value);

	public int getRequiredRevision();
	public void setRequiredRevision( int value );

	public IGiKbRuleType getRequiredLookupRuleType();

	public void setRequiredLookupRuleType(short argRuleTypeId);

	public void setRequiredLookupRuleType(IGiKbRuleType argObj);

	public void setRequiredLookupRuleType(IGiKbProtRuleType argObj);

	public void setRequiredLookupRuleType(IGiKbPubRuleType argObj);

	public IGiKbToolSet getRequiredLookupToolSet();

	public void setRequiredLookupToolSet(short argToolSetId);

	public void setRequiredLookupToolSet(IGiKbToolSet argObj);

	public void setRequiredLookupToolSet(IGiKbProtToolSet argObj);

	public void setRequiredLookupToolSet(IGiKbPubToolSet argObj);

	public IGiKbDefClass getOptionalLookupScopeDef();

	public void setOptionalLookupScopeDef(Short argScopeDefId);

	public void setOptionalLookupScopeDef(IGiKbDefClass argObj);

	public void setOptionalLookupScopeDef(IGiKbProtDefClass argObj);

	public void setOptionalLookupScopeDef(IGiKbPubDefClass argObj);

	public IGiKbDefClass getRequiredLookupGenDef();

	public void setRequiredLookupGenDef(short argGenDefId);

	public void setRequiredLookupGenDef(IGiKbDefClass argObj);

	public void setRequiredLookupGenDef(IGiKbProtDefClass argObj);

	public void setRequiredLookupGenDef(IGiKbPubDefClass argObj);

	public IGiKbGenItem getOptionalLookupProbe();

	public void setOptionalLookupProbe(Long argProbeTenantId,
		Long argProbeCartridgeId,
		Long argProbeGenItemId);

	public void setOptionalLookupProbe(IGiKbGenItem argObj);

	public void setOptionalLookupProbe(IGiKbProtGenItem argObj);

	public void setOptionalLookupProbe(IGiKbPubGenItem argObj);

	public IGiKbGelExecutable getOptionalComponentsGelExec();

	public short getRequiredRuleTypeId();
	public void setRequiredRuleTypeId( short value );
	public String getRequiredName();
	public void setRequiredName( String value );
	public short getRequiredToolSetId();
	public void setRequiredToolSetId( short value );
	public Short getOptionalScopeDefId();
	public void setOptionalScopeDefId( Short value );
	public short getRequiredGenDefId();
	public void setRequiredGenDefId( short value );
	public Long getOptionalGelExecutableTenantId();
	public void setOptionalGelExecutableTenantId( Long value );
	public Long getOptionalGelExecutableGelCacheId();
	public void setOptionalGelExecutableGelCacheId( Long value );
	public Long getOptionalGelExecutableId();
	public void setOptionalGelExecutableId( Long value );
	public Long getOptionalProbeTenantId();
	public void setOptionalProbeTenantId( Long value );
	public Long getOptionalProbeCartridgeId();
	public void setOptionalProbeCartridgeId( Long value );
	public Long getOptionalProbeGenItemId();
	public void setOptionalProbeGenItemId( Long value );
	public boolean equals( Object obj );

	public int hashCode();

	public int compareTo( Object obj );

	public void set( IGiKbGenItem src );

	public void setGenItem( IGiKbGenItem src );

	public void set( IGiKbGenItemH src );

	public void setGenItem( IGiKbGenItemH src );

	public void set( IGiKbProtGenItem src );

	public void setGenItem( IGiKbProtGenItem src );

	public void set( IGiKbProtGenItemH src );

	public void setGenItem( IGiKbProtGenItemH src );

	public void set( IGiKbPubGenItem src );

	public void setGenItem( IGiKbPubGenItem src );

	public void set( IGiKbPubGenItemH src );

	public void setGenItem( IGiKbPubGenItemH src );

	public String getXmlAttrFragment();

	public String toString();
}
