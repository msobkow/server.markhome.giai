// Description: Java 25 interface for a Relation record declementation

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
 *	IBusModelRelation persistence instances have CodeVis Public, meaning that any user interface or referencing schema can access it.
 */
public interface IBusModelRelation
	extends IBusModelScope
{
	public static final IBusModelPubSchema.RelationTypeEnum RELATIONTYPE_MIN_VALUE = IBusModelPubSchema.RelationTypeEnum.Unknown;
	public static final IBusModelPubSchema.CodeVisibilityEnum CODEVIS_MIN_VALUE = IBusModelPubSchema.CodeVisibilityEnum.Public;
	public static final IBusModelPubSchema.RelationTypeEnum RELATIONTYPE_MAX_VALUE = IBusModelPubSchema.RelationTypeEnum.Children;
	public static final IBusModelPubSchema.CodeVisibilityEnum CODEVIS_MAX_VALUE = IBusModelPubSchema.CodeVisibilityEnum.Private;
	public static final String S_TABLEID_INIT_VALUE = "000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash384 TABLEID_INIT_VALUE = CFDbKeyHash384.fromHex( S_TABLEID_INIT_VALUE );
	public static final String S_DEFSCHEMAID_INIT_VALUE = "000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash384 DEFSCHEMAID_INIT_VALUE = CFDbKeyHash384.fromHex( S_DEFSCHEMAID_INIT_VALUE );
	public static final String NAME_INIT_VALUE = new String( "" );
	public static final IBusModelPubSchema.RelationTypeEnum RELATIONTYPE_INIT_VALUE = IBusModelPubSchema.ordinalToRelationTypeEnum( 0 );
	public static final String S_FROMINDEXID_INIT_VALUE = "000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash384 FROMINDEXID_INIT_VALUE = CFDbKeyHash384.fromHex( S_FROMINDEXID_INIT_VALUE );
	public static final String S_TOTABLEID_INIT_VALUE = "000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash384 TOTABLEID_INIT_VALUE = CFDbKeyHash384.fromHex( S_TOTABLEID_INIT_VALUE );
	public static final String S_TOINDEXID_INIT_VALUE = "000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash384 TOINDEXID_INIT_VALUE = CFDbKeyHash384.fromHex( S_TOINDEXID_INIT_VALUE );
	public final static boolean ISREQUIRED_INIT_VALUE = false;
	public final static boolean ISXSDCONTAINER_INIT_VALUE = false;
	public final static boolean ISLATERESOLVER_INIT_VALUE = false;
	public final static boolean ALLOWADDENDUM_INIT_VALUE = false;
	public static final String S_NARROWEDID_INIT_VALUE = "000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash384 NARROWEDID_INIT_VALUE = CFDbKeyHash384.fromHex( S_NARROWEDID_INIT_VALUE );
	public static final IBusModelPubSchema.CodeVisibilityEnum CODEVIS_INIT_VALUE = IBusModelPubSchema.ordinalToCodeVisibilityEnum( 0 );
	public final static int CLASS_CODE = 0xa839;
	public final static String S_CLASS_CODE = "a839";

	public IBusModelSchemaDef getOptionalLookupDefSchema();

	public void setOptionalLookupDefSchema(ICFKeyHash384 argDefSchemaId);

	public void setOptionalLookupDefSchema(IBusModelSchemaDef argObj);

	public void setOptionalLookupDefSchema(IBusModelProtSchemaDef argObj);

	public void setOptionalLookupDefSchema(IBusModelPubSchemaDef argObj);

	public IBusModelTable getRequiredContainerFromTable();

	public void setRequiredContainerFromTable(ICFKeyHash384 argTableId);

	public void setRequiredContainerFromTable(IBusModelTable argObj);

	public void setRequiredContainerFromTable(IBusModelProtTable argObj);

	public void setRequiredContainerFromTable(IBusModelPubTable argObj);

	public IBusModelIndex getRequiredLookupFromIndex();

	public void setRequiredLookupFromIndex(ICFKeyHash384 argFromIndexId);

	public void setRequiredLookupFromIndex(IBusModelIndex argObj);

	public void setRequiredLookupFromIndex(IBusModelProtIndex argObj);

	public void setRequiredLookupFromIndex(IBusModelPubIndex argObj);

	public IBusModelTable getRequiredLookupToTable();

	public void setRequiredLookupToTable(ICFKeyHash384 argToTableId);

	public void setRequiredLookupToTable(IBusModelTable argObj);

	public void setRequiredLookupToTable(IBusModelProtTable argObj);

	public void setRequiredLookupToTable(IBusModelPubTable argObj);

	public IBusModelIndex getRequiredLookupToIndex();

	public void setRequiredLookupToIndex(ICFKeyHash384 argToIndexId);

	public void setRequiredLookupToIndex(IBusModelIndex argObj);

	public void setRequiredLookupToIndex(IBusModelProtIndex argObj);

	public void setRequiredLookupToIndex(IBusModelPubIndex argObj);

	public IBusModelRelation getOptionalLookupNarrowed();

	public void setOptionalLookupNarrowed(ICFKeyHash384 argNarrowedId);

	public void setOptionalLookupNarrowed(IBusModelRelation argObj);

	public void setOptionalLookupNarrowed(IBusModelProtRelation argObj);

	public void setOptionalLookupNarrowed(IBusModelPubRelation argObj);

	public List<IBusModelRelationCol> getOptionalComponentsColumns();

	public List<IBusModelPopTopDep> getOptionalComponentsPopDep();

	public ICFKeyHash384 getRequiredTableId();
	public void setRequiredTableId( ICFKeyHash384 value );
	public ICFKeyHash384 getOptionalDefSchemaId();
	public void setOptionalDefSchemaId( ICFKeyHash384 value );
	public String getRequiredName();
	public void setRequiredName( String value );
	public String getOptionalShortName();
	public void setOptionalShortName( String value );
	public String getOptionalLabel();
	public void setOptionalLabel( String value );
	public String getOptionalShortDescription();
	public void setOptionalShortDescription( String value );
	public String getOptionalDescription();
	public void setOptionalDescription( String value );
	public IBusModelPubSchema.RelationTypeEnum getRequiredRelationType();
	public void setRequiredRelationType( IBusModelPubSchema.RelationTypeEnum value );
	public String getOptionalDbName();
	public void setOptionalDbName( String value );
	public String getOptionalSuffix();
	public void setOptionalSuffix( String value );
	public ICFKeyHash384 getRequiredFromIndexId();
	public void setRequiredFromIndexId( ICFKeyHash384 value );
	public ICFKeyHash384 getRequiredToTableId();
	public void setRequiredToTableId( ICFKeyHash384 value );
	public ICFKeyHash384 getRequiredToIndexId();
	public void setRequiredToIndexId( ICFKeyHash384 value );
	public boolean getRequiredIsRequired();
	public void setRequiredIsRequired( boolean value );
	public boolean getRequiredIsXsdContainer();
	public void setRequiredIsXsdContainer( boolean value );
	public boolean getRequiredIsLateResolver();
	public void setRequiredIsLateResolver( boolean value );
	public boolean getRequiredAllowAddendum();
	public void setRequiredAllowAddendum( boolean value );
	public ICFKeyHash384 getOptionalNarrowedId();
	public void setOptionalNarrowedId( ICFKeyHash384 value );
	public IBusModelPubSchema.CodeVisibilityEnum getRequiredCodeVis();
	public void setRequiredCodeVis( IBusModelPubSchema.CodeVisibilityEnum value );
	public boolean equals( Object obj );

	public int hashCode();

	public int compareTo( Object obj );

	public void set( IBusModelScope src );

	public void setRelation( IBusModelRelation src );

	public void set( IBusModelScopeH src );

	public void setRelation( IBusModelRelationH src );

	public void set( IBusModelProtScope src );

	public void setRelation( IBusModelProtRelation src );

	public void set( IBusModelProtScopeH src );

	public void setRelation( IBusModelProtRelationH src );

	public void set( IBusModelPubScope src );

	public void setRelation( IBusModelPubRelation src );

	public void set( IBusModelPubScopeH src );

	public void setRelation( IBusModelPubRelationH src );

	public String getXmlAttrFragment();

	public String toString();
}
