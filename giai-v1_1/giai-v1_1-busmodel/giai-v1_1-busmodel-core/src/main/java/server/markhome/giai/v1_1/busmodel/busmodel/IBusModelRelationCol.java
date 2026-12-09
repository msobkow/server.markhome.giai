// Description: Java 25 interface for a RelationCol record declementation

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
 *	IBusModelRelationCol persistence instances have CodeVis Public, meaning that any user interface or referencing schema can access it.
 */
public interface IBusModelRelationCol
{
	public static final String S_INIT_CREATED_BY = "0000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash256 INIT_CREATED_BY = CFDbKeyHash256.fromHex(S_INIT_CREATED_BY);
	public static final String S_INIT_UPDATED_BY = "0000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash256 INIT_UPDATED_BY = CFDbKeyHash256.fromHex(S_INIT_UPDATED_BY);
	public static final String S_RELATIONID_INIT_VALUE = "000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash384 RELATIONID_INIT_VALUE = CFDbKeyHash384.fromHex( S_RELATIONID_INIT_VALUE );
	public static final String S_ID_INIT_VALUE = "000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash384 ID_INIT_VALUE = CFDbKeyHash384.fromHex( S_ID_INIT_VALUE );
	public static final String S_DEFSCHEMAID_INIT_VALUE = "000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash384 DEFSCHEMAID_INIT_VALUE = CFDbKeyHash384.fromHex( S_DEFSCHEMAID_INIT_VALUE );
	public static final String NAME_INIT_VALUE = new String( "" );
	public static final String S_FROMCOLID_INIT_VALUE = "000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash384 FROMCOLID_INIT_VALUE = CFDbKeyHash384.fromHex( S_FROMCOLID_INIT_VALUE );
	public static final String S_TOCOLID_INIT_VALUE = "000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash384 TOCOLID_INIT_VALUE = CFDbKeyHash384.fromHex( S_TOCOLID_INIT_VALUE );
	public static final String S_PREVID_INIT_VALUE = "000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash384 PREVID_INIT_VALUE = CFDbKeyHash384.fromHex( S_PREVID_INIT_VALUE );
	public static final String S_NEXTID_INIT_VALUE = "000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash384 NEXTID_INIT_VALUE = CFDbKeyHash384.fromHex( S_NEXTID_INIT_VALUE );
	public final static int CLASS_CODE = 0xa83a;
	public final static String S_CLASS_CODE = "a83a";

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

	public IBusModelRelation getRequiredContainerRelation();

	public void setRequiredContainerRelation(ICFKeyHash384 argRelationId);

	public void setRequiredContainerRelation(IBusModelRelation argObj);

	public void setRequiredContainerRelation(IBusModelProtRelation argObj);

	public void setRequiredContainerRelation(IBusModelPubRelation argObj);

	public IBusModelSchemaDef getOptionalLookupDefSchema();

	public void setOptionalLookupDefSchema(ICFKeyHash384 argDefSchemaId);

	public void setOptionalLookupDefSchema(IBusModelSchemaDef argObj);

	public void setOptionalLookupDefSchema(IBusModelProtSchemaDef argObj);

	public void setOptionalLookupDefSchema(IBusModelPubSchemaDef argObj);

	public IBusModelRelationCol getOptionalLookupPrev();

	public void setOptionalLookupPrev(ICFKeyHash384 argPrevId);

	public void setOptionalLookupPrev(IBusModelRelationCol argObj);

	public void setOptionalLookupPrev(IBusModelProtRelationCol argObj);

	public void setOptionalLookupPrev(IBusModelPubRelationCol argObj);

	public IBusModelRelationCol getOptionalLookupNext();

	public void setOptionalLookupNext(ICFKeyHash384 argNextId);

	public void setOptionalLookupNext(IBusModelRelationCol argObj);

	public void setOptionalLookupNext(IBusModelProtRelationCol argObj);

	public void setOptionalLookupNext(IBusModelPubRelationCol argObj);

	public IBusModelIndexCol getRequiredLookupFromCol();

	public void setRequiredLookupFromCol(ICFKeyHash384 argFromColId);

	public void setRequiredLookupFromCol(IBusModelIndexCol argObj);

	public void setRequiredLookupFromCol(IBusModelProtIndexCol argObj);

	public void setRequiredLookupFromCol(IBusModelPubIndexCol argObj);

	public IBusModelIndexCol getRequiredLookupToCol();

	public void setRequiredLookupToCol(ICFKeyHash384 argToColId);

	public void setRequiredLookupToCol(IBusModelIndexCol argObj);

	public void setRequiredLookupToCol(IBusModelProtIndexCol argObj);

	public void setRequiredLookupToCol(IBusModelPubIndexCol argObj);

	public ICFKeyHash384 getRequiredRelationId();
	public void setRequiredRelationId( ICFKeyHash384 value );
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
	public ICFKeyHash384 getRequiredFromColId();
	public void setRequiredFromColId( ICFKeyHash384 value );
	public ICFKeyHash384 getRequiredToColId();
	public void setRequiredToColId( ICFKeyHash384 value );
	public ICFKeyHash384 getOptionalPrevId();
	public void setOptionalPrevId( ICFKeyHash384 value );
	public ICFKeyHash384 getOptionalNextId();
	public void setOptionalNextId( ICFKeyHash384 value );
	public boolean equals( Object obj );

	public int hashCode();

	public int compareTo( Object obj );

	public void set( IBusModelRelationCol src );

	public void setRelationCol( IBusModelRelationCol src );

	public void set( IBusModelRelationColH src );

	public void setRelationCol( IBusModelRelationColH src );

	public void set( IBusModelProtRelationCol src );

	public void setRelationCol( IBusModelProtRelationCol src );

	public void set( IBusModelProtRelationColH src );

	public void setRelationCol( IBusModelProtRelationColH src );

	public void set( IBusModelPubRelationCol src );

	public void setRelationCol( IBusModelPubRelationCol src );

	public void set( IBusModelPubRelationColH src );

	public void setRelationCol( IBusModelPubRelationColH src );

	public String getXmlAttrFragment();

	public String toString();
}
