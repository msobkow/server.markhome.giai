// Description: Java 25 Secure Private Authorization Implementation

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

package server.markhome.giai.v1_1.secure.secure;

import java.lang.reflect.*;
import java.io.*;
import java.net.*;
import java.sql.*;
import java.text.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.giai.v1_1.secure.securepub.ISecurePubAuthorization;
import server.markhome.giai.v1_1.secure.securepub.SecurePubAuthorization;
import server.markhome.giai.v1_1.secure.secureprot.ISecureProtAuthorization;
import server.markhome.giai.v1_1.secure.secureprot.SecureProtAuthorization;
import server.markhome.giai.v1_1.secure.secureobj.ISecureClusterObj;
import server.markhome.giai.v1_1.secure.secureobj.ISecureTenantObj;
import server.markhome.giai.v1_1.secure.secureobj.ISecureSecSessionObj;
import server.markhome.giai.v1_1.secure.secureobj.ISecureSecUserObj;

/*
 *	A SecureAuthorization is a private authorization ticket
 *	for the system providing services.  Most modern authorizations
 *	are based on OAuth2 tickets, but I haven't gotten there yet.
 */
public class SecureAuthorization extends SecureProtAuthorization implements ISecureAuthorization, Serializable
{
	public SecureAuthorization() {
		super();
	}

	public SecureAuthorization(ICFUuid6 authUuid6, CFDbKeyHash256 secSessionId, CFDbKeyHash256 secUserId, CFDbKeyHash256 secClusterId, CFDbKeyHash256 secTenantId) {
		super(authUuid6, secSessionId, secUserId, secClusterId, secTenantId);
	}

	public SecureAuthorization(ISecureAuthorization src) {
		super(src);
	}

	public SecureAuthorization(ISecureProtAuthorization src) {
		super(src);
	}

	public SecureAuthorization(ISecurePubAuthorization src) {
		super(src);
	}

	@Override
	public void setAuthUuid6( ICFUuid6 value ) {
		this.authUuid6 = new CFUuid6(value.getBytes());
		this.authUuid6Str = this.authUuid6.toString();
	}

	@Override
	public void setSecClusterId( CFDbKeyHash256 clusterId ) {
		this.secClusterId = new CFDbKeyHash256(clusterId);
	}

	@Override
	public void setSecCluster(ISecureClusterObj cluster) {
		if (cluster == null) {
			this.secClusterId = CFDbKeyHash256.nullGet();
		}
		else {
			this.secClusterId = cluster.getRequiredId();
		}
	}

	@Override
	public void setSecTenantId( CFDbKeyHash256 tenantId ) {
		this.secTenantId = new CFDbKeyHash256(tenantId);
	}

	@Override
	public void setSecTenant(ISecureTenantObj tenant) {
		if (tenant == null) {
			this.secTenantId = CFDbKeyHash256.nullGet();
		}
		else {
			this.secTenantId = new CFDbKeyHash256(tenant.getRequiredId());
		}
	}

	@Override
	public void setSecSessionId( CFDbKeyHash256 sessionId ) {
		this.secSessionId = new CFDbKeyHash256(sessionId);
	}

	@Override
	public void setSecSession(ISecureSecSessionObj session) {
		if (session == null) {
			this.secSessionId = CFDbKeyHash256.nullGet();
		}
		else {
			this.secSessionId = new CFDbKeyHash256(session.getRequiredSecSessionId());
		}
	}

	@Override
	public void setSecUserId( CFDbKeyHash256 userId ) {
		this.secUserId = new CFDbKeyHash256(userId);
	}

	@Override
	public void setSecUser(ISecureSecUserObj user) {
		if (user == null) {
			this.secUserId = CFDbKeyHash256.nullGet();
		}
		else {
			this.secUserId = new CFDbKeyHash256(user.getRequiredSecUserId());
		}
	}
}
