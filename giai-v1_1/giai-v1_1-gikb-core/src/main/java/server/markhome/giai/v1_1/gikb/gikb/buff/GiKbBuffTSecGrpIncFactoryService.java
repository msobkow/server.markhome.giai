
// Description: Java 25 Factory service implementation for TSecGrpInc buffers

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
 *	Java 25 Factory service implementation for TSecGrpInc buffers.
 */
@Service("gikb11BuffTSecGrpIncFactoryService")
public class GiKbBuffTSecGrpIncFactoryService
	implements IGiKbTSecGrpIncFactory
{
	public GiKbBuffTSecGrpIncFactoryService() {
	}

    @Override
    public IGiKbTSecGrpIncPKey newPKey() {
        IGiKbTSecGrpIncPKey pkey =
            new GiKbBuffTSecGrpIncPKey();
        return( pkey );
    }

	public GiKbBuffTSecGrpIncPKey ensurePKey(IGiKbTSecGrpIncPKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffTSecGrpIncPKey) {
			return( (GiKbBuffTSecGrpIncPKey)key );
		}
		else {
			GiKbBuffTSecGrpIncPKey mapped = new GiKbBuffTSecGrpIncPKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			mapped.setRequiredTSecGrpIncId( key.getRequiredTSecGrpIncId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbTSecGrpIncHPKey newHPKey() {
		IGiKbTSecGrpIncHPKey hpkey =
			new GiKbBuffTSecGrpIncHPKey();
		return( hpkey );
	}

	public GiKbBuffTSecGrpIncHPKey ensureHPKey(IGiKbTSecGrpIncHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof GiKbBuffTSecGrpIncHPKey) {
			return( (GiKbBuffTSecGrpIncHPKey)key );
		}
		else {
			GiKbBuffTSecGrpIncHPKey mapped = new GiKbBuffTSecGrpIncHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			mapped.setRequiredTSecGrpIncId( key.getRequiredTSecGrpIncId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbTSecGrpIncByTenantIdxKey newByTenantIdxKey() {
		IGiKbTSecGrpIncByTenantIdxKey key =
			new GiKbBuffTSecGrpIncByTenantIdxKey();
		return( key );
	}

	public GiKbBuffTSecGrpIncByTenantIdxKey ensureByTenantIdxKey(IGiKbTSecGrpIncByTenantIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffTSecGrpIncByTenantIdxKey) {
			return( (GiKbBuffTSecGrpIncByTenantIdxKey)key );
		}
		else {
			GiKbBuffTSecGrpIncByTenantIdxKey mapped = new GiKbBuffTSecGrpIncByTenantIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbTSecGrpIncByGroupIdxKey newByGroupIdxKey() {
		IGiKbTSecGrpIncByGroupIdxKey key =
			new GiKbBuffTSecGrpIncByGroupIdxKey();
		return( key );
	}

	public GiKbBuffTSecGrpIncByGroupIdxKey ensureByGroupIdxKey(IGiKbTSecGrpIncByGroupIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffTSecGrpIncByGroupIdxKey) {
			return( (GiKbBuffTSecGrpIncByGroupIdxKey)key );
		}
		else {
			GiKbBuffTSecGrpIncByGroupIdxKey mapped = new GiKbBuffTSecGrpIncByGroupIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			mapped.setRequiredTSecGroupId( key.getRequiredTSecGroupId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbTSecGrpIncByIncludeIdxKey newByIncludeIdxKey() {
		IGiKbTSecGrpIncByIncludeIdxKey key =
			new GiKbBuffTSecGrpIncByIncludeIdxKey();
		return( key );
	}

	public GiKbBuffTSecGrpIncByIncludeIdxKey ensureByIncludeIdxKey(IGiKbTSecGrpIncByIncludeIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffTSecGrpIncByIncludeIdxKey) {
			return( (GiKbBuffTSecGrpIncByIncludeIdxKey)key );
		}
		else {
			GiKbBuffTSecGrpIncByIncludeIdxKey mapped = new GiKbBuffTSecGrpIncByIncludeIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			mapped.setRequiredIncludeGroupId( key.getRequiredIncludeGroupId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbTSecGrpIncByUIncludeIdxKey newByUIncludeIdxKey() {
		IGiKbTSecGrpIncByUIncludeIdxKey key =
			new GiKbBuffTSecGrpIncByUIncludeIdxKey();
		return( key );
	}

	public GiKbBuffTSecGrpIncByUIncludeIdxKey ensureByUIncludeIdxKey(IGiKbTSecGrpIncByUIncludeIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffTSecGrpIncByUIncludeIdxKey) {
			return( (GiKbBuffTSecGrpIncByUIncludeIdxKey)key );
		}
		else {
			GiKbBuffTSecGrpIncByUIncludeIdxKey mapped = new GiKbBuffTSecGrpIncByUIncludeIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			mapped.setRequiredTSecGroupId( key.getRequiredTSecGroupId() );
			mapped.setRequiredIncludeGroupId( key.getRequiredIncludeGroupId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbTSecGrpInc newRec() {
		IGiKbTSecGrpInc rec =
			new GiKbBuffTSecGrpInc();
		return( rec );
	}

	public GiKbBuffTSecGrpInc ensureRec(IGiKbTSecGrpInc rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof GiKbBuffTSecGrpInc) {
			return ((GiKbBuffTSecGrpInc)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IGiKbTSecGrpInc.CLASS_CODE: {
					GiKbBuffTSecGrpInc mapped = new GiKbBuffTSecGrpInc();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbTSecGrpInc",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbTSecGrpInc");
			}
		}
	}

	@Override
	public IGiKbTSecGrpIncH newHRec() {
		IGiKbTSecGrpIncH hrec =
			new GiKbBuffTSecGrpIncH();
		return( hrec );
	}

	public GiKbBuffTSecGrpIncH ensureHRec(IGiKbTSecGrpIncH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof GiKbBuffTSecGrpIncH) {
			return ((GiKbBuffTSecGrpIncH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IGiKbTSecGrpInc.CLASS_CODE: {
					GiKbBuffTSecGrpIncH mapped = new GiKbBuffTSecGrpIncH();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbTSecGrpInc",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbTSecGrpInc");
			}
		}
	}
}
