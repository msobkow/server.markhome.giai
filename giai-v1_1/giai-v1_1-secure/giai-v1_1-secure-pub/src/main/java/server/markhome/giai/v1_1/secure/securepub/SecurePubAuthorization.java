// Description: Java 25 Secure Public Authorization Implementation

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

package server.markhome.giai.v1_1.secure.securepub;

import java.lang.reflect.*;
import java.io.*;
import java.net.*;
import java.sql.*;
import java.text.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;

/*
 *	A SecurePubAuthorization is a public authorization ticket
 *	for the system providing services.  Most modern authorizations
 *	are based on OAuth2 tickets, but I haven't gotten there yet.
 */
public class SecurePubAuthorization implements ISecurePubAuthorization, Serializable
{
	protected ICFUuid6 authUuid6;
	protected String authUuid6Str;

	protected CFDbKeyHash256 secSessionId;
	protected CFDbKeyHash256 secUserId;
	protected CFDbKeyHash256 secClusterId;
	protected CFDbKeyHash256 secTenantId;

	public SecurePubAuthorization() {
		authUuid6 = CFUuid6.generateUuid6();
		authUuid6Str = authUuid6.toString();
		secSessionId = CFDbKeyHash256.nullGet();
		secUserId = CFDbKeyHash256.nullGet();
		secClusterId = CFDbKeyHash256.nullGet();
		secTenantId = CFDbKeyHash256.nullGet();
	}

	public SecurePubAuthorization(ICFUuid6 authUuid6, CFDbKeyHash256 secSessionId, CFDbKeyHash256 secUserId, CFDbKeyHash256 secClusterId, CFDbKeyHash256 secTenantId) {
		this.authUuid6 = authUuid6;
		this.authUuid6Str = this.authUuid6.toString();
		this.secSessionId = secSessionId;
		this.secUserId = secUserId;
		this.secClusterId = secClusterId;
		this.secTenantId = secTenantId;
	}

	public SecurePubAuthorization(ISecurePubAuthorization src) {
		authUuid6 = new CFUuid6(src.getAuthUuid6().getBytes());
		authUuid6Str = authUuid6.toString();
		secSessionId = new CFDbKeyHash256(src.getSecSessionId());
		secUserId = new CFDbKeyHash256(src.getSecUserId());
		secClusterId = new CFDbKeyHash256(src.getSecClusterId());
		secTenantId = new CFDbKeyHash256(src.getSecTenantId());
	}

	public ICFUuid6 getAuthUuid6() {
		return( authUuid6 );
	}

	public String getAuthUuid6Str() {
		return( authUuid6Str );
	}

	public CFDbKeyHash256 getSecSessionId() {
		return( secSessionId );
	}

	public CFDbKeyHash256 getSecUserId() {
		return( secUserId );
	}

	public CFDbKeyHash256 getSecClusterId() {
		return( secClusterId );
	}

	public CFDbKeyHash256 getSecTenantId() {
		return( secTenantId );
	}
}
