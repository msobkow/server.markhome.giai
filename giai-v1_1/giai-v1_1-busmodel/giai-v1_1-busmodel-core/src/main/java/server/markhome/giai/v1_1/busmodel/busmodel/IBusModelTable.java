// Description: Java 25 interface for a Table record declementation

/*
 *	server.markhome.giai.BusModel
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	server.markhome.giai.busmodel - Guided Intelligence Architecture Implementation v1.1.42 BusModel - Business Model
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *	
 *	Licensed under the GNU General Public License, Version 3.0 or later with classpath exception, or under a Commercial License
 *	purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal
 *	requirements for your product and tool development plans, arrange payment using Canadian legal currency transfer facilities,
 *	and receive your customized Commercial License granting permission to extend and enhance the GNU GPL 3.0 or later licensed
 *	code base that comprises the Guided Intelligence Business Model definition and implementation.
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

package server.markhome.giai.v1_1.busmodel.busmodel;

import java.io.Serializable;
import java.math.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.CFXmlUtil;

import server.markhome.giai.v1_1.busmodel.busmodelprotobj.*;

/**
 *	IBusModelTable persistence instances have CodeVis Public, meaning that any user interface or referencing schema can access it.
 */
public interface IBusModelTable
	extends IBusModelScope
{
	public static final IBusModelPubSchema.LoaderBehaviourEnum LOADERBEHAVIOUR_MIN_VALUE = IBusModelPubSchema.LoaderBehaviourEnum.Insert;
	public static final IBusModelPubSchema.SecScopeEnum SECSCOPE_MIN_VALUE = IBusModelPubSchema.SecScopeEnum.None;
	public static final IBusModelPubSchema.CodeVisibilityEnum CODEVIS_MIN_VALUE = IBusModelPubSchema.CodeVisibilityEnum.Public;
	public static final IBusModelPubSchema.LoaderBehaviourEnum LOADERBEHAVIOUR_MAX_VALUE = IBusModelPubSchema.LoaderBehaviourEnum.Replace;
	public static final IBusModelPubSchema.SecScopeEnum SECSCOPE_MAX_VALUE = IBusModelPubSchema.SecScopeEnum.TenantGroup;
	public static final IBusModelPubSchema.CodeVisibilityEnum CODEVIS_MAX_VALUE = IBusModelPubSchema.CodeVisibilityEnum.Private;
	public static final String S_SCHEMADEFID_INIT_VALUE = "000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash384 SCHEMADEFID_INIT_VALUE = CFDbKeyHash384.fromHex( S_SCHEMADEFID_INIT_VALUE );
	public static final String S_DEFSCHEMAID_INIT_VALUE = "000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash384 DEFSCHEMAID_INIT_VALUE = CFDbKeyHash384.fromHex( S_DEFSCHEMAID_INIT_VALUE );
	public static final String NAME_INIT_VALUE = new String( "" );
	public final static boolean PAGEDATA_INIT_VALUE = false;
	public static final String S_PRIMARYINDEXID_INIT_VALUE = "000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash384 PRIMARYINDEXID_INIT_VALUE = CFDbKeyHash384.fromHex( S_PRIMARYINDEXID_INIT_VALUE );
	public static final String TABLECLASSCODE_INIT_VALUE = new String( "" );
	public static final String S_LOOKUPINDEXID_INIT_VALUE = "000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash384 LOOKUPINDEXID_INIT_VALUE = CFDbKeyHash384.fromHex( S_LOOKUPINDEXID_INIT_VALUE );
	public static final String S_ALTINDEXID_INIT_VALUE = "000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash384 ALTINDEXID_INIT_VALUE = CFDbKeyHash384.fromHex( S_ALTINDEXID_INIT_VALUE );
	public static final String S_QUALIFYINGTABLEID_INIT_VALUE = "000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash384 QUALIFYINGTABLEID_INIT_VALUE = CFDbKeyHash384.fromHex( S_QUALIFYINGTABLEID_INIT_VALUE );
	public final static boolean ISINSTANTIABLE_INIT_VALUE = true;
	public final static boolean HASHISTORY_INIT_VALUE = false;
	public final static boolean HASAUDITCOLUMNS_INIT_VALUE = false;
	public final static boolean ISMUTABLE_INIT_VALUE = false;
	public final static boolean ISSERVERONLY_INIT_VALUE = false;
	public static final IBusModelPubSchema.LoaderBehaviourEnum LOADERBEHAVIOUR_INIT_VALUE = IBusModelPubSchema.ordinalToLoaderBehaviourEnum( 0 );
	public static final IBusModelPubSchema.SecScopeEnum SECSCOPE_INIT_VALUE = IBusModelPubSchema.ordinalToSecScopeEnum( 0 );
	public static final IBusModelPubSchema.CodeVisibilityEnum CODEVIS_INIT_VALUE = IBusModelPubSchema.ordinalToCodeVisibilityEnum( 0 );
	public final static int CLASS_CODE = 0xa807;
	public final static String S_CLASS_CODE = "a807";

	public IBusModelSchemaDef getRequiredContainerSchemaDef();

	public void setRequiredContainerSchemaDef(ICFKeyHash384 argSchemaDefId);

	public void setRequiredContainerSchemaDef(IBusModelSchemaDef argObj);

	public void setRequiredContainerSchemaDef(IBusModelProtSchemaDef argObj);

	public void setRequiredContainerSchemaDef(IBusModelPubSchemaDef argObj);

	public IBusModelSchemaDef getOptionalLookupDefSchema();

	public void setOptionalLookupDefSchema(ICFKeyHash384 argDefSchemaId);

	public void setOptionalLookupDefSchema(IBusModelSchemaDef argObj);

	public void setOptionalLookupDefSchema(IBusModelProtSchemaDef argObj);

	public void setOptionalLookupDefSchema(IBusModelPubSchemaDef argObj);

	public IBusModelIndex getOptionalLookupLookupIndex();

	public void setOptionalLookupLookupIndex(ICFKeyHash384 argLookupIndexId);

	public void setOptionalLookupLookupIndex(IBusModelIndex argObj);

	public void setOptionalLookupLookupIndex(IBusModelProtIndex argObj);

	public void setOptionalLookupLookupIndex(IBusModelPubIndex argObj);

	public IBusModelIndex getOptionalLookupAltIndex();

	public void setOptionalLookupAltIndex(ICFKeyHash384 argAltIndexId);

	public void setOptionalLookupAltIndex(IBusModelIndex argObj);

	public void setOptionalLookupAltIndex(IBusModelProtIndex argObj);

	public void setOptionalLookupAltIndex(IBusModelPubIndex argObj);

	public IBusModelTable getOptionalLookupQualTable();

	public void setOptionalLookupQualTable(ICFKeyHash384 argQualifyingTableId);

	public void setOptionalLookupQualTable(IBusModelTable argObj);

	public void setOptionalLookupQualTable(IBusModelProtTable argObj);

	public void setOptionalLookupQualTable(IBusModelPubTable argObj);

	public IBusModelIndex getOptionalLookupPrimaryIndex();

	public void setOptionalLookupPrimaryIndex(ICFKeyHash384 argPrimaryIndexId);

	public void setOptionalLookupPrimaryIndex(IBusModelIndex argObj);

	public void setOptionalLookupPrimaryIndex(IBusModelProtIndex argObj);

	public void setOptionalLookupPrimaryIndex(IBusModelPubIndex argObj);

	public List<IBusModelRelation> getOptionalComponentsRelation();

	public List<IBusModelIndex> getOptionalComponentsIndex();

	public List<IBusModelValue> getOptionalComponentsColumns();

	public List<IBusModelRelation> getOptionalChildrenReverseRelations();

	public List<IBusModelChain> getOptionalComponentsChains();

	public List<IBusModelDelTopDep> getOptionalComponentsDelDep();

	public List<IBusModelClearTopDep> getOptionalComponentsClearDep();

	public List<IBusModelServerMethod> getOptionalComponentsServerMethods();

	public List<IBusModelTweak> getOptionalComponentsTweaks();

	public ICFKeyHash384 getRequiredSchemaDefId();
	public void setRequiredSchemaDefId( ICFKeyHash384 value );
	public ICFKeyHash384 getOptionalDefSchemaId();
	public void setOptionalDefSchemaId( ICFKeyHash384 value );
	public String getRequiredName();
	public void setRequiredName( String value );
	public String getOptionalDbName();
	public void setOptionalDbName( String value );
	public String getOptionalShortName();
	public void setOptionalShortName( String value );
	public String getOptionalLabel();
	public void setOptionalLabel( String value );
	public String getOptionalShortDescription();
	public void setOptionalShortDescription( String value );
	public String getOptionalDescription();
	public void setOptionalDescription( String value );
	public boolean getRequiredPageData();
	public void setRequiredPageData( boolean value );
	public ICFKeyHash384 getOptionalPrimaryIndexId();
	public void setOptionalPrimaryIndexId( ICFKeyHash384 value );
	public String getRequiredTableClassCode();
	public void setRequiredTableClassCode( String value );
	public ICFKeyHash384 getOptionalLookupIndexId();
	public void setOptionalLookupIndexId( ICFKeyHash384 value );
	public ICFKeyHash384 getOptionalAltIndexId();
	public void setOptionalAltIndexId( ICFKeyHash384 value );
	public ICFKeyHash384 getOptionalQualifyingTableId();
	public void setOptionalQualifyingTableId( ICFKeyHash384 value );
	public boolean getRequiredIsInstantiable();
	public void setRequiredIsInstantiable( boolean value );
	public boolean getRequiredHasHistory();
	public void setRequiredHasHistory( boolean value );
	public boolean getRequiredHasAuditColumns();
	public void setRequiredHasAuditColumns( boolean value );
	public boolean getRequiredIsMutable();
	public void setRequiredIsMutable( boolean value );
	public boolean getRequiredIsServerOnly();
	public void setRequiredIsServerOnly( boolean value );
	public IBusModelPubSchema.LoaderBehaviourEnum getRequiredLoaderBehaviour();
	public void setRequiredLoaderBehaviour( IBusModelPubSchema.LoaderBehaviourEnum value );
	public IBusModelPubSchema.SecScopeEnum getRequiredSecScope();
	public void setRequiredSecScope( IBusModelPubSchema.SecScopeEnum value );
	public IBusModelPubSchema.CodeVisibilityEnum getRequiredCodeVis();
	public void setRequiredCodeVis( IBusModelPubSchema.CodeVisibilityEnum value );
	public boolean equals( Object obj );

	public int hashCode();

	public int compareTo( Object obj );

	public void set( IBusModelScope src );

	public void setTable( IBusModelTable src );

	public void set( IBusModelScopeH src );

	public void setTable( IBusModelTableH src );

	public void set( IBusModelProtScope src );

	public void setTable( IBusModelProtTable src );

	public void set( IBusModelProtScopeH src );

	public void setTable( IBusModelProtTableH src );

	public void set( IBusModelPubScope src );

	public void setTable( IBusModelPubTable src );

	public void set( IBusModelPubScopeH src );

	public void setTable( IBusModelPubTableH src );

	public String getXmlAttrFragment();

	public String toString();
}
