
// Description: Java 25 Factory service implementation for SecGrpInc buffers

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
 *	Java 25 Factory service implementation for SecGrpInc buffers.
 */
@Service("gikb11BuffSecGrpIncFactoryService")
public class GiKbBuffSecGrpIncFactoryService
	implements IGiKbSecGrpIncFactory
{
	public GiKbBuffSecGrpIncFactoryService() {
	}

    @Override
    public IGiKbSecGrpIncPKey newPKey() {
        IGiKbSecGrpIncPKey pkey =
            new GiKbBuffSecGrpIncPKey();
        return( pkey );
    }

	public GiKbBuffSecGrpIncPKey ensurePKey(IGiKbSecGrpIncPKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffSecGrpIncPKey) {
			return( (GiKbBuffSecGrpIncPKey)key );
		}
		else {
			GiKbBuffSecGrpIncPKey mapped = new GiKbBuffSecGrpIncPKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredSecGrpIncId( key.getRequiredSecGrpIncId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbSecGrpIncHPKey newHPKey() {
		IGiKbSecGrpIncHPKey hpkey =
			new GiKbBuffSecGrpIncHPKey();
		return( hpkey );
	}

	public GiKbBuffSecGrpIncHPKey ensureHPKey(IGiKbSecGrpIncHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof GiKbBuffSecGrpIncHPKey) {
			return( (GiKbBuffSecGrpIncHPKey)key );
		}
		else {
			GiKbBuffSecGrpIncHPKey mapped = new GiKbBuffSecGrpIncHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredSecGrpIncId( key.getRequiredSecGrpIncId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbSecGrpIncByClusterIdxKey newByClusterIdxKey() {
		IGiKbSecGrpIncByClusterIdxKey key =
			new GiKbBuffSecGrpIncByClusterIdxKey();
		return( key );
	}

	public GiKbBuffSecGrpIncByClusterIdxKey ensureByClusterIdxKey(IGiKbSecGrpIncByClusterIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffSecGrpIncByClusterIdxKey) {
			return( (GiKbBuffSecGrpIncByClusterIdxKey)key );
		}
		else {
			GiKbBuffSecGrpIncByClusterIdxKey mapped = new GiKbBuffSecGrpIncByClusterIdxKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbSecGrpIncByGroupIdxKey newByGroupIdxKey() {
		IGiKbSecGrpIncByGroupIdxKey key =
			new GiKbBuffSecGrpIncByGroupIdxKey();
		return( key );
	}

	public GiKbBuffSecGrpIncByGroupIdxKey ensureByGroupIdxKey(IGiKbSecGrpIncByGroupIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffSecGrpIncByGroupIdxKey) {
			return( (GiKbBuffSecGrpIncByGroupIdxKey)key );
		}
		else {
			GiKbBuffSecGrpIncByGroupIdxKey mapped = new GiKbBuffSecGrpIncByGroupIdxKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredSecGroupId( key.getRequiredSecGroupId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbSecGrpIncByIncludeIdxKey newByIncludeIdxKey() {
		IGiKbSecGrpIncByIncludeIdxKey key =
			new GiKbBuffSecGrpIncByIncludeIdxKey();
		return( key );
	}

	public GiKbBuffSecGrpIncByIncludeIdxKey ensureByIncludeIdxKey(IGiKbSecGrpIncByIncludeIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffSecGrpIncByIncludeIdxKey) {
			return( (GiKbBuffSecGrpIncByIncludeIdxKey)key );
		}
		else {
			GiKbBuffSecGrpIncByIncludeIdxKey mapped = new GiKbBuffSecGrpIncByIncludeIdxKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredIncludeGroupId( key.getRequiredIncludeGroupId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbSecGrpIncByUIncludeIdxKey newByUIncludeIdxKey() {
		IGiKbSecGrpIncByUIncludeIdxKey key =
			new GiKbBuffSecGrpIncByUIncludeIdxKey();
		return( key );
	}

	public GiKbBuffSecGrpIncByUIncludeIdxKey ensureByUIncludeIdxKey(IGiKbSecGrpIncByUIncludeIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffSecGrpIncByUIncludeIdxKey) {
			return( (GiKbBuffSecGrpIncByUIncludeIdxKey)key );
		}
		else {
			GiKbBuffSecGrpIncByUIncludeIdxKey mapped = new GiKbBuffSecGrpIncByUIncludeIdxKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredSecGroupId( key.getRequiredSecGroupId() );
			mapped.setRequiredIncludeGroupId( key.getRequiredIncludeGroupId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbSecGrpInc newRec() {
		IGiKbSecGrpInc rec =
			new GiKbBuffSecGrpInc();
		return( rec );
	}

	public GiKbBuffSecGrpInc ensureRec(IGiKbSecGrpInc rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof GiKbBuffSecGrpInc) {
			return ((GiKbBuffSecGrpInc)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IGiKbSecGrpInc.CLASS_CODE: {
					GiKbBuffSecGrpInc mapped = new GiKbBuffSecGrpInc();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbSecGrpInc",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbSecGrpInc");
			}
		}
	}

	@Override
	public IGiKbSecGrpIncH newHRec() {
		IGiKbSecGrpIncH hrec =
			new GiKbBuffSecGrpIncH();
		return( hrec );
	}

	public GiKbBuffSecGrpIncH ensureHRec(IGiKbSecGrpIncH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof GiKbBuffSecGrpIncH) {
			return ((GiKbBuffSecGrpIncH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IGiKbSecGrpInc.CLASS_CODE: {
					GiKbBuffSecGrpIncH mapped = new GiKbBuffSecGrpIncH();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbSecGrpInc",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbSecGrpInc");
			}
		}
	}
}
