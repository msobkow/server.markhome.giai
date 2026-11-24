// Description: Java 25 Secure Public Authorization Implementation

/*
 *	server.markhome.giai.Secure
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation 1.1 Secure - Security Services
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow mark.sobkow@gmail.com
 *	
 *	These files are part of Guided Intelligence Architecture Implementation Security Services.
 *	
 *	Licensed under the Apache License, Version 2.0 (the "License"); you may not use this
 *	file except in compliance with the License.  You may obtain a copy of the License at
 *	
 *	http://www.apache.org/licenses/LICENSE-2.0
 *	
 *	Yorkton Code Fractal Security Services is distributed in the hope that it will be useful,
 *	but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY
 *	or FITNESS FOR A PARTICULAR PURPOSE express or implied unless required by
 *	Canadian Software Standards or International Law or Treaties.
 *	
 *	See the License for the specific language governing permissions and limitations under
 *	the License.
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
