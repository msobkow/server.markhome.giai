// Description: Java 25 GiKb Private Authorization Implementation

/*
 *	server.markhome.giai.GiKb
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation 1.1 Fractal GiKb
 *	
 *	Copyright 2016-2027 Mark Stephen Sobkow
 *	
 *	This file is part of the Guided Intelligence Architecture Implementation 1.1 Fractal GiKb.
 *	
 *	Guided Intelligence Architecture Implementation Fractal GiKb is available under dual commercial
 *	license from Mark Stephen Sobkow, or under the terms of the GNU General Public License, Version 3
 *	or later with classpath exception.
 *	
 *	Yorkton Code Fractal GiKb is free software: you can redistribute it and/or
 *	modify it under the terms of the GNU General Public License as published by the Free
 *	Software Foundation, either version 3 of the License, or (at your option) any later version.
 *	
 *	Guided Intelligence Architecture Implementation Fractal GiKb is distributed in the hope that it will be useful,
 *	but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A
 *	PARTICULAR PURPOSE express or implied unless required by Canadian Software Standards or
 *	International Law and Treaties.
 *	
 *	You should have received a copy of the GNU General Public License along with
 *	Guided Intelligence Architecture Implementation Fractal GiKb.  If not, see https://www.gnu.org/licenses/.
 *	
 *	If you wish to modify and use this code without publishing your changes,
 *	or integrate it with proprietary code, please contact Mark Stephen Sobkow
 *	for a commercial license at mark.sobkow@gmail.com
 */

package server.markhome.giai.v1_1.gikb.gikb;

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
import server.markhome.giai.v1_1.gikb.gikbpub.IGiKbPubAuthorization;
import server.markhome.giai.v1_1.gikb.gikbpub.GiKbPubAuthorization;
import server.markhome.giai.v1_1.gikb.gikbprot.IGiKbProtAuthorization;
import server.markhome.giai.v1_1.gikb.gikbprot.GiKbProtAuthorization;
import server.markhome.giai.v1_1.gikb.gikbobj.IGiKbClusterObj;
import server.markhome.giai.v1_1.gikb.gikbobj.IGiKbTenantObj;
import server.markhome.giai.v1_1.gikb.gikbobj.IGiKbSecSessionObj;
import server.markhome.giai.v1_1.gikb.gikbobj.IGiKbSecUserObj;

/*
 *	A GiKbAuthorization is a private authorization ticket
 *	for the system providing services.  Most modern authorizations
 *	are based on OAuth2 tickets, but I haven't gotten there yet.
 */
public class GiKbAuthorization extends GiKbProtAuthorization implements IGiKbAuthorization, Serializable
{
	public GiKbAuthorization() {
		super();
	}

	public GiKbAuthorization(ICFUuid6 authUuid6, CFDbKeyHash256 secSessionId, CFDbKeyHash256 secUserId, CFDbKeyHash256 secClusterId, CFDbKeyHash256 secTenantId) {
		super(authUuid6, secSessionId, secUserId, secClusterId, secTenantId);
	}

	public GiKbAuthorization(IGiKbAuthorization src) {
		super(src);
	}

	public GiKbAuthorization(IGiKbProtAuthorization src) {
		super(src);
	}

	public GiKbAuthorization(IGiKbPubAuthorization src) {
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
	public void setSecCluster(IGiKbClusterObj cluster) {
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
	public void setSecTenant(IGiKbTenantObj tenant) {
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
	public void setSecSession(IGiKbSecSessionObj session) {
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
	public void setSecUser(IGiKbSecUserObj user) {
		if (user == null) {
			this.secUserId = CFDbKeyHash256.nullGet();
		}
		else {
			this.secUserId = new CFDbKeyHash256(user.getRequiredSecUserId());
		}
	}
}
