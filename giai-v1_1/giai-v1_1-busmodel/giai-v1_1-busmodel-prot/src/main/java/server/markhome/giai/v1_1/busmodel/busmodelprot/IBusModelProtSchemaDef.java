// Description: Java 25 protected interface for a SchemaDef record implementation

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

package server.markhome.giai.v1_1.busmodel.busmodelprot;

import java.io.Serializable;
import java.math.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.CFXmlUtil;
import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.internet.internetpub.*;
import server.markhome.giai.v1_1.fractal.gikbpub.*;
import server.markhome.giai.v1_1.busmodel.busmodelpub.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.fractal.gikbpubobj.*;
import server.markhome.giai.v1_1.busmodel.busmodelpubobj.*;
import server.markhome.giai.v1_1.busmodel.busmodelprotobj.*;

/**
 *	IBusModelProtSchemaDef persistence instances have CodeVis Public, meaning that any user interface or referencing schema can access it.
 */
public interface IBusModelProtSchemaDef
	extends IBusModelProtScope
{
	public static final String S_CTENANTID_INIT_VALUE = "000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash384 CTENANTID_INIT_VALUE = CFDbKeyHash384.fromHex( S_CTENANTID_INIT_VALUE );
	public static final String S_MINORVERSIONID_INIT_VALUE = "000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash384 MINORVERSIONID_INIT_VALUE = CFDbKeyHash384.fromHex( S_MINORVERSIONID_INIT_VALUE );
	public static final String NAME_INIT_VALUE = new String( "" );
	public static final String COPYRIGHTPERIOD_INIT_VALUE = new String( "2020" );
	public static final String COPYRIGHTHOLDER_INIT_VALUE = new String( "YourNameHere" );
	public static final String AUTHOREMAIL_INIT_VALUE = new String( "" );
	public static final String PROJECTURL_INIT_VALUE = new String( "" );
	public static final String PUBLISHURI_INIT_VALUE = new String( "" );
	public final static int CLASS_CODE = 0xa802;
	public final static String S_CLASS_CODE = "a802";

	public IInterNetProtMinorVersion getRequiredContainerMinorVersion();

	public void setRequiredContainerMinorVersion(ICFKeyHash384 argMinorVersionId);

	public void setRequiredContainerMinorVersion(IInterNetPubMinorVersion argObj);

	public ISecureProtTenant getRequiredOwnerCTenant();

	public void setRequiredOwnerCTenant(ICFKeyHash384 argCTenantId);

	public void setRequiredOwnerCTenant(ISecurePubTenant argObj);

	public List<IBusModelProtTable> getOptionalComponentsTables();

	public List<IBusModelProtValue> getOptionalComponentsTypes();

	public List<IBusModelProtSchemaRef> getOptionalComponentsSchemaRefs();

	public List<IBusModelProtTweak> getOptionalComponentsTweaks();

	public List<IBusModelProtSchemaRole> getOptionalComponentsRoles();

	public ICFKeyHash384 getRequiredCTenantId();
	public void setRequiredCTenantId( ICFKeyHash384 value );
	public ICFKeyHash384 getRequiredMinorVersionId();
	public void setRequiredMinorVersionId( ICFKeyHash384 value );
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
	public String getRequiredCopyrightPeriod();
	public void setRequiredCopyrightPeriod( String value );
	public String getRequiredCopyrightHolder();
	public void setRequiredCopyrightHolder( String value );
	public String getRequiredAuthorEMail();
	public void setRequiredAuthorEMail( String value );
	public String getRequiredProjectURL();
	public void setRequiredProjectURL( String value );
	public String getRequiredPublishURI();
	public void setRequiredPublishURI( String value );
	public boolean equals( Object obj );

	public int hashCode();

	public int compareTo( Object obj );

	public void set( IBusModelProtScope src );

	public void setSchemaDef( IBusModelProtSchemaDef src );

	public void set( IBusModelProtScopeH src );

	public void setSchemaDef( IBusModelProtSchemaDefH src );

	public void set( IBusModelPubScope src );

	public void setSchemaDef( IBusModelPubSchemaDef src );

	public void set( IBusModelPubScopeH src );

	public void setSchemaDef( IBusModelPubSchemaDefH src );

	public String getXmlAttrFragment();

	public String toString();
}
