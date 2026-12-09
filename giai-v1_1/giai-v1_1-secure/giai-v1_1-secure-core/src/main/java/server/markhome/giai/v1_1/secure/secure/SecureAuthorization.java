// Description: Java 25 Secure Private Authorization Implementation

/*
 *	com.tournamenthouse.mms.MovMemSys
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Tournamenthouse International Movement Memory System (MMS) 1.1
 *	
 *	This file and related directories are part of The Tournamenthouse International
 *	Movement Memory System, Version 1.1.
 *	
 *	This file and related directories consist of proprietary software copyright
 *	and owned by Robert Pomedli of Tournamenthouse.com headquartered in Orleans,
 *	Ontario, Canada, and produced in accordance with Canadian Legal requirements.
 *	
 *	All rights reserved. You may not possess, review, reference, or use this
 *	file or the subdirectories below unless authorized in writing by Robert Pomedli.
 *	
 *	Unless required by applicable law or agreed to in writing, software
 *	distributed under the License is distributed on an "AS IS" BASIS,
 *	WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied,
 *	unless required by the Canadian Legal System or international Treaties that
 *	Canada has signed on to.
 *	
 *	See the License for the specific language governing permissions and
 *	limitations under the License.
 *	
 *	This project incorporates and requires the giai-core 1.1 services from Mark
 *	Stephen Sobkow's projects:
 *	
 *		git clone git://github.com/msobkow/server.markhome.giai.giai-core.git
 *	
 *	Tournamenthouse International and Robert Pomedli are granted a Commercial Distribution
 *	License for giai-core by Mark Stephen Sobkow effective 2026-12-01T00:00:00Z as described
 *	by the sample license included with this project source, allowing them to distribute
 *	modified versions of the giai-core source code if they so require.
 *	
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
