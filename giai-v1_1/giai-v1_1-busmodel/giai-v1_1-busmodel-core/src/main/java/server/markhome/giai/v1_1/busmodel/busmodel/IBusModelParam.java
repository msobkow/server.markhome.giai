// Description: Java 25 interface for a Param record declementation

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
 *	IBusModelParam persistence instances have CodeVis Public, meaning that any user interface or referencing schema can access it.
 */
public interface IBusModelParam
{
	public static final String S_INIT_CREATED_BY = "0000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash256 INIT_CREATED_BY = CFDbKeyHash256.fromHex(S_INIT_CREATED_BY);
	public static final String S_INIT_UPDATED_BY = "0000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash256 INIT_UPDATED_BY = CFDbKeyHash256.fromHex(S_INIT_UPDATED_BY);
	public static final String S_SERVERMETHODID_INIT_VALUE = "000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash384 SERVERMETHODID_INIT_VALUE = CFDbKeyHash384.fromHex( S_SERVERMETHODID_INIT_VALUE );
	public static final String S_ID_INIT_VALUE = "000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash384 ID_INIT_VALUE = CFDbKeyHash384.fromHex( S_ID_INIT_VALUE );
	public static final String S_DEFSCHEMAID_INIT_VALUE = "000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash384 DEFSCHEMAID_INIT_VALUE = CFDbKeyHash384.fromHex( S_DEFSCHEMAID_INIT_VALUE );
	public static final String NAME_INIT_VALUE = new String( "" );
	public final static boolean ISNULLABLE_INIT_VALUE = false;
	public static final String S_TYPEID_INIT_VALUE = "000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash384 TYPEID_INIT_VALUE = CFDbKeyHash384.fromHex( S_TYPEID_INIT_VALUE );
	public static final String S_PREVID_INIT_VALUE = "000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash384 PREVID_INIT_VALUE = CFDbKeyHash384.fromHex( S_PREVID_INIT_VALUE );
	public static final String S_NEXTID_INIT_VALUE = "000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash384 NEXTID_INIT_VALUE = CFDbKeyHash384.fromHex( S_NEXTID_INIT_VALUE );
	public final static int CLASS_CODE = 0xa833;
	public final static String S_CLASS_CODE = "a833";

	public int getClassCode();

	public CFDbKeyHash256 getCreatedByUserId();

	public void setCreatedByUserId( CFDbKeyHash256 value );

	public LocalDateTime getCreatedAt();

	public void setCreatedAt( LocalDateTime value );

	public CFDbKeyHash256 getUpdatedByUserId();

	public void setUpdatedByUserId( CFDbKeyHash256 value );

	public LocalDateTime getUpdatedAt();

	public void setUpdatedAt( LocalDateTime value );

	public $implCommaIJavaOptAtomType$ getPKey();
	public void setPKey($implCommaIJavaOptAtomType$ requiredId);
	public ICFKeyHash384 getRequiredId();
	public void setRequiredId( ICFKeyHash384 value );
	public int getRequiredRevision();
	public void setRequiredRevision( int value );

	public IBusModelServerMethod getRequiredContainerServerMeth();

	public void setRequiredContainerServerMeth(ICFKeyHash384 argServerMethodId);

	public void setRequiredContainerServerMeth(IBusModelServerMethod argObj);

	public void setRequiredContainerServerMeth(IBusModelProtServerMethod argObj);

	public void setRequiredContainerServerMeth(IBusModelPubServerMethod argObj);

	public IBusModelSchemaDef getOptionalLookupDefSchema();

	public void setOptionalLookupDefSchema(ICFKeyHash384 argDefSchemaId);

	public void setOptionalLookupDefSchema(IBusModelSchemaDef argObj);

	public void setOptionalLookupDefSchema(IBusModelProtSchemaDef argObj);

	public void setOptionalLookupDefSchema(IBusModelPubSchemaDef argObj);

	public IBusModelParam getOptionalLookupPrev();

	public void setOptionalLookupPrev(ICFKeyHash384 argPrevId);

	public void setOptionalLookupPrev(IBusModelParam argObj);

	public void setOptionalLookupPrev(IBusModelProtParam argObj);

	public void setOptionalLookupPrev(IBusModelPubParam argObj);

	public IBusModelParam getOptionalLookupNext();

	public void setOptionalLookupNext(ICFKeyHash384 argNextId);

	public void setOptionalLookupNext(IBusModelParam argObj);

	public void setOptionalLookupNext(IBusModelProtParam argObj);

	public void setOptionalLookupNext(IBusModelPubParam argObj);

	public IBusModelValue getRequiredLookupType();

	public void setRequiredLookupType(ICFKeyHash384 argTypeId);

	public void setRequiredLookupType(IBusModelValue argObj);

	public void setRequiredLookupType(IBusModelProtValue argObj);

	public void setRequiredLookupType(IBusModelPubValue argObj);

	public ICFKeyHash384 getRequiredServerMethodId();
	public void setRequiredServerMethodId( ICFKeyHash384 value );
	public ICFKeyHash384 getOptionalDefSchemaId();
	public void setOptionalDefSchemaId( ICFKeyHash384 value );
	public String getRequiredName();
	public void setRequiredName( String value );
	public String getOptionalShortDescription();
	public void setOptionalShortDescription( String value );
	public String getOptionalDescription();
	public void setOptionalDescription( String value );
	public boolean getRequiredIsNullable();
	public void setRequiredIsNullable( boolean value );
	public ICFKeyHash384 getOptionalTypeId();
	public void setOptionalTypeId( ICFKeyHash384 value );
	public ICFKeyHash384 getOptionalPrevId();
	public void setOptionalPrevId( ICFKeyHash384 value );
	public ICFKeyHash384 getOptionalNextId();
	public void setOptionalNextId( ICFKeyHash384 value );
	public boolean equals( Object obj );

	public int hashCode();

	public int compareTo( Object obj );

	public void set( IBusModelParam src );

	public void setParam( IBusModelParam src );

	public void set( IBusModelParamH src );

	public void setParam( IBusModelParamH src );

	public void set( IBusModelProtParam src );

	public void setParam( IBusModelProtParam src );

	public void set( IBusModelProtParamH src );

	public void setParam( IBusModelProtParamH src );

	public void set( IBusModelPubParam src );

	public void setParam( IBusModelPubParam src );

	public void set( IBusModelPubParamH src );

	public void setParam( IBusModelPubParamH src );

	public String getXmlAttrFragment();

	public String toString();
}
