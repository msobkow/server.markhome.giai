
// Description: Java 25 Factory service implementation for SecGrpMemb buffers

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
 *	Java 25 Factory service implementation for SecGrpMemb buffers.
 */
@Service("gikb11BuffSecGrpMembFactoryService")
public class GiKbBuffSecGrpMembFactoryService
	implements IGiKbSecGrpMembFactory
{
	public GiKbBuffSecGrpMembFactoryService() {
	}

    @Override
    public IGiKbSecGrpMembPKey newPKey() {
        IGiKbSecGrpMembPKey pkey =
            new GiKbBuffSecGrpMembPKey();
        return( pkey );
    }

	public GiKbBuffSecGrpMembPKey ensurePKey(IGiKbSecGrpMembPKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffSecGrpMembPKey) {
			return( (GiKbBuffSecGrpMembPKey)key );
		}
		else {
			GiKbBuffSecGrpMembPKey mapped = new GiKbBuffSecGrpMembPKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredSecGrpMembId( key.getRequiredSecGrpMembId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbSecGrpMembHPKey newHPKey() {
		IGiKbSecGrpMembHPKey hpkey =
			new GiKbBuffSecGrpMembHPKey();
		return( hpkey );
	}

	public GiKbBuffSecGrpMembHPKey ensureHPKey(IGiKbSecGrpMembHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof GiKbBuffSecGrpMembHPKey) {
			return( (GiKbBuffSecGrpMembHPKey)key );
		}
		else {
			GiKbBuffSecGrpMembHPKey mapped = new GiKbBuffSecGrpMembHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredSecGrpMembId( key.getRequiredSecGrpMembId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbSecGrpMembByClusterIdxKey newByClusterIdxKey() {
		IGiKbSecGrpMembByClusterIdxKey key =
			new GiKbBuffSecGrpMembByClusterIdxKey();
		return( key );
	}

	public GiKbBuffSecGrpMembByClusterIdxKey ensureByClusterIdxKey(IGiKbSecGrpMembByClusterIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffSecGrpMembByClusterIdxKey) {
			return( (GiKbBuffSecGrpMembByClusterIdxKey)key );
		}
		else {
			GiKbBuffSecGrpMembByClusterIdxKey mapped = new GiKbBuffSecGrpMembByClusterIdxKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbSecGrpMembByGroupIdxKey newByGroupIdxKey() {
		IGiKbSecGrpMembByGroupIdxKey key =
			new GiKbBuffSecGrpMembByGroupIdxKey();
		return( key );
	}

	public GiKbBuffSecGrpMembByGroupIdxKey ensureByGroupIdxKey(IGiKbSecGrpMembByGroupIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffSecGrpMembByGroupIdxKey) {
			return( (GiKbBuffSecGrpMembByGroupIdxKey)key );
		}
		else {
			GiKbBuffSecGrpMembByGroupIdxKey mapped = new GiKbBuffSecGrpMembByGroupIdxKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredSecGroupId( key.getRequiredSecGroupId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbSecGrpMembByUserIdxKey newByUserIdxKey() {
		IGiKbSecGrpMembByUserIdxKey key =
			new GiKbBuffSecGrpMembByUserIdxKey();
		return( key );
	}

	public GiKbBuffSecGrpMembByUserIdxKey ensureByUserIdxKey(IGiKbSecGrpMembByUserIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffSecGrpMembByUserIdxKey) {
			return( (GiKbBuffSecGrpMembByUserIdxKey)key );
		}
		else {
			GiKbBuffSecGrpMembByUserIdxKey mapped = new GiKbBuffSecGrpMembByUserIdxKey();
			mapped.setRequiredSecUserId( key.getRequiredSecUserId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbSecGrpMembByUUserIdxKey newByUUserIdxKey() {
		IGiKbSecGrpMembByUUserIdxKey key =
			new GiKbBuffSecGrpMembByUUserIdxKey();
		return( key );
	}

	public GiKbBuffSecGrpMembByUUserIdxKey ensureByUUserIdxKey(IGiKbSecGrpMembByUUserIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffSecGrpMembByUUserIdxKey) {
			return( (GiKbBuffSecGrpMembByUUserIdxKey)key );
		}
		else {
			GiKbBuffSecGrpMembByUUserIdxKey mapped = new GiKbBuffSecGrpMembByUUserIdxKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredSecGroupId( key.getRequiredSecGroupId() );
			mapped.setRequiredSecUserId( key.getRequiredSecUserId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbSecGrpMemb newRec() {
		IGiKbSecGrpMemb rec =
			new GiKbBuffSecGrpMemb();
		return( rec );
	}

	public GiKbBuffSecGrpMemb ensureRec(IGiKbSecGrpMemb rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof GiKbBuffSecGrpMemb) {
			return ((GiKbBuffSecGrpMemb)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IGiKbSecGrpMemb.CLASS_CODE: {
					GiKbBuffSecGrpMemb mapped = new GiKbBuffSecGrpMemb();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbSecGrpMemb",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbSecGrpMemb");
			}
		}
	}

	@Override
	public IGiKbSecGrpMembH newHRec() {
		IGiKbSecGrpMembH hrec =
			new GiKbBuffSecGrpMembH();
		return( hrec );
	}

	public GiKbBuffSecGrpMembH ensureHRec(IGiKbSecGrpMembH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof GiKbBuffSecGrpMembH) {
			return ((GiKbBuffSecGrpMembH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IGiKbSecGrpMemb.CLASS_CODE: {
					GiKbBuffSecGrpMembH mapped = new GiKbBuffSecGrpMembH();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbSecGrpMemb",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbSecGrpMemb");
			}
		}
	}
}
