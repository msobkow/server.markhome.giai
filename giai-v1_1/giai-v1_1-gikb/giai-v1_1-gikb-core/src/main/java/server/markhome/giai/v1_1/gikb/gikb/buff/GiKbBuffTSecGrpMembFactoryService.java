
// Description: Java 25 Factory service implementation for TSecGrpMemb buffers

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

package server.markhome.giai.v1_1.gikb.gikb.buff;

import java.lang.reflect.*;
import java.net.*;
import java.rmi.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.CFXmlUtil;
import server.markhome.giai.v1_1.gikb.gikbpub.*;
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;
import server.markhome.giai.v1_1.gikb.gikbprot.*;
import server.markhome.giai.v1_1.gikb.gikbprotobj.*;
import server.markhome.giai.v1_1.gikb.gikb.*;
import server.markhome.giai.v1_1.gikb.gikbobj.*;

/*
 *	Java 25 Factory service implementation for TSecGrpMemb buffers.
 */
@Service("gikb11BuffTSecGrpMembFactoryService")
public class GiKbBuffTSecGrpMembFactoryService
	implements IGiKbTSecGrpMembFactory
{
	public GiKbBuffTSecGrpMembFactoryService() {
	}

    @Override
    public IGiKbTSecGrpMembPKey newPKey() {
        IGiKbTSecGrpMembPKey pkey =
            new GiKbBuffTSecGrpMembPKey();
        return( pkey );
    }

	public GiKbBuffTSecGrpMembPKey ensurePKey(IGiKbTSecGrpMembPKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffTSecGrpMembPKey) {
			return( (GiKbBuffTSecGrpMembPKey)key );
		}
		else {
			GiKbBuffTSecGrpMembPKey mapped = new GiKbBuffTSecGrpMembPKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			mapped.setRequiredTSecGrpMembId( key.getRequiredTSecGrpMembId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbTSecGrpMembHPKey newHPKey() {
		IGiKbTSecGrpMembHPKey hpkey =
			new GiKbBuffTSecGrpMembHPKey();
		return( hpkey );
	}

	public GiKbBuffTSecGrpMembHPKey ensureHPKey(IGiKbTSecGrpMembHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof GiKbBuffTSecGrpMembHPKey) {
			return( (GiKbBuffTSecGrpMembHPKey)key );
		}
		else {
			GiKbBuffTSecGrpMembHPKey mapped = new GiKbBuffTSecGrpMembHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			mapped.setRequiredTSecGrpMembId( key.getRequiredTSecGrpMembId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbTSecGrpMembByTenantIdxKey newByTenantIdxKey() {
		IGiKbTSecGrpMembByTenantIdxKey key =
			new GiKbBuffTSecGrpMembByTenantIdxKey();
		return( key );
	}

	public GiKbBuffTSecGrpMembByTenantIdxKey ensureByTenantIdxKey(IGiKbTSecGrpMembByTenantIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffTSecGrpMembByTenantIdxKey) {
			return( (GiKbBuffTSecGrpMembByTenantIdxKey)key );
		}
		else {
			GiKbBuffTSecGrpMembByTenantIdxKey mapped = new GiKbBuffTSecGrpMembByTenantIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbTSecGrpMembByGroupIdxKey newByGroupIdxKey() {
		IGiKbTSecGrpMembByGroupIdxKey key =
			new GiKbBuffTSecGrpMembByGroupIdxKey();
		return( key );
	}

	public GiKbBuffTSecGrpMembByGroupIdxKey ensureByGroupIdxKey(IGiKbTSecGrpMembByGroupIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffTSecGrpMembByGroupIdxKey) {
			return( (GiKbBuffTSecGrpMembByGroupIdxKey)key );
		}
		else {
			GiKbBuffTSecGrpMembByGroupIdxKey mapped = new GiKbBuffTSecGrpMembByGroupIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			mapped.setRequiredTSecGroupId( key.getRequiredTSecGroupId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbTSecGrpMembByUserIdxKey newByUserIdxKey() {
		IGiKbTSecGrpMembByUserIdxKey key =
			new GiKbBuffTSecGrpMembByUserIdxKey();
		return( key );
	}

	public GiKbBuffTSecGrpMembByUserIdxKey ensureByUserIdxKey(IGiKbTSecGrpMembByUserIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffTSecGrpMembByUserIdxKey) {
			return( (GiKbBuffTSecGrpMembByUserIdxKey)key );
		}
		else {
			GiKbBuffTSecGrpMembByUserIdxKey mapped = new GiKbBuffTSecGrpMembByUserIdxKey();
			mapped.setRequiredSecUserId( key.getRequiredSecUserId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbTSecGrpMembByUUserIdxKey newByUUserIdxKey() {
		IGiKbTSecGrpMembByUUserIdxKey key =
			new GiKbBuffTSecGrpMembByUUserIdxKey();
		return( key );
	}

	public GiKbBuffTSecGrpMembByUUserIdxKey ensureByUUserIdxKey(IGiKbTSecGrpMembByUUserIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffTSecGrpMembByUUserIdxKey) {
			return( (GiKbBuffTSecGrpMembByUUserIdxKey)key );
		}
		else {
			GiKbBuffTSecGrpMembByUUserIdxKey mapped = new GiKbBuffTSecGrpMembByUUserIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			mapped.setRequiredTSecGroupId( key.getRequiredTSecGroupId() );
			mapped.setRequiredSecUserId( key.getRequiredSecUserId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbTSecGrpMemb newRec() {
		IGiKbTSecGrpMemb rec =
			new GiKbBuffTSecGrpMemb();
		return( rec );
	}

	public GiKbBuffTSecGrpMemb ensureRec(IGiKbTSecGrpMemb rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof GiKbBuffTSecGrpMemb) {
			return ((GiKbBuffTSecGrpMemb)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IGiKbTSecGrpMemb.CLASS_CODE: {
					GiKbBuffTSecGrpMemb mapped = new GiKbBuffTSecGrpMemb();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbTSecGrpMemb",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbTSecGrpMemb");
			}
		}
	}

	@Override
	public IGiKbTSecGrpMembH newHRec() {
		IGiKbTSecGrpMembH hrec =
			new GiKbBuffTSecGrpMembH();
		return( hrec );
	}

	public GiKbBuffTSecGrpMembH ensureHRec(IGiKbTSecGrpMembH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof GiKbBuffTSecGrpMembH) {
			return ((GiKbBuffTSecGrpMembH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IGiKbTSecGrpMemb.CLASS_CODE: {
					GiKbBuffTSecGrpMembH mapped = new GiKbBuffTSecGrpMembH();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbTSecGrpMemb",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbTSecGrpMemb");
			}
		}
	}
}
