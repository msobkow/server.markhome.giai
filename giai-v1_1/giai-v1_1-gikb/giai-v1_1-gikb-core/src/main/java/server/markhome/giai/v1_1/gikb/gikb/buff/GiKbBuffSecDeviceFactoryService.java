
// Description: Java 25 Factory service implementation for SecDevice buffers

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
 *	Java 25 Factory service implementation for SecDevice buffers.
 */
@Service("gikb11BuffSecDeviceFactoryService")
public class GiKbBuffSecDeviceFactoryService
	implements IGiKbSecDeviceFactory
{
	public GiKbBuffSecDeviceFactoryService() {
	}

    @Override
    public IGiKbSecDevicePKey newPKey() {
        IGiKbSecDevicePKey pkey =
            new GiKbBuffSecDevicePKey();
        return( pkey );
    }

	public GiKbBuffSecDevicePKey ensurePKey(IGiKbSecDevicePKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffSecDevicePKey) {
			return( (GiKbBuffSecDevicePKey)key );
		}
		else {
			GiKbBuffSecDevicePKey mapped = new GiKbBuffSecDevicePKey();
			mapped.setRequiredSecUserId( key.getRequiredSecUserId() );
			mapped.setRequiredDevName( key.getRequiredDevName() );
			return( mapped );
		}
	}

	@Override
	public IGiKbSecDeviceHPKey newHPKey() {
		IGiKbSecDeviceHPKey hpkey =
			new GiKbBuffSecDeviceHPKey();
		return( hpkey );
	}

	public GiKbBuffSecDeviceHPKey ensureHPKey(IGiKbSecDeviceHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof GiKbBuffSecDeviceHPKey) {
			return( (GiKbBuffSecDeviceHPKey)key );
		}
		else {
			GiKbBuffSecDeviceHPKey mapped = new GiKbBuffSecDeviceHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredSecUserId( key.getRequiredSecUserId() );
			mapped.setRequiredDevName( key.getRequiredDevName() );
			return( mapped );
		}
	}

	@Override
	public IGiKbSecDeviceByNameIdxKey newByNameIdxKey() {
		IGiKbSecDeviceByNameIdxKey key =
			new GiKbBuffSecDeviceByNameIdxKey();
		return( key );
	}

	public GiKbBuffSecDeviceByNameIdxKey ensureByNameIdxKey(IGiKbSecDeviceByNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffSecDeviceByNameIdxKey) {
			return( (GiKbBuffSecDeviceByNameIdxKey)key );
		}
		else {
			GiKbBuffSecDeviceByNameIdxKey mapped = new GiKbBuffSecDeviceByNameIdxKey();
			mapped.setRequiredSecUserId( key.getRequiredSecUserId() );
			mapped.setRequiredDevName( key.getRequiredDevName() );
			return( mapped );
		}
	}

	@Override
	public IGiKbSecDeviceByUserIdxKey newByUserIdxKey() {
		IGiKbSecDeviceByUserIdxKey key =
			new GiKbBuffSecDeviceByUserIdxKey();
		return( key );
	}

	public GiKbBuffSecDeviceByUserIdxKey ensureByUserIdxKey(IGiKbSecDeviceByUserIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffSecDeviceByUserIdxKey) {
			return( (GiKbBuffSecDeviceByUserIdxKey)key );
		}
		else {
			GiKbBuffSecDeviceByUserIdxKey mapped = new GiKbBuffSecDeviceByUserIdxKey();
			mapped.setRequiredSecUserId( key.getRequiredSecUserId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbSecDevice newRec() {
		IGiKbSecDevice rec =
			new GiKbBuffSecDevice();
		return( rec );
	}

	public GiKbBuffSecDevice ensureRec(IGiKbSecDevice rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof GiKbBuffSecDevice) {
			return ((GiKbBuffSecDevice)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IGiKbSecDevice.CLASS_CODE: {
					GiKbBuffSecDevice mapped = new GiKbBuffSecDevice();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbSecDevice",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbSecDevice");
			}
		}
	}

	@Override
	public IGiKbSecDeviceH newHRec() {
		IGiKbSecDeviceH hrec =
			new GiKbBuffSecDeviceH();
		return( hrec );
	}

	public GiKbBuffSecDeviceH ensureHRec(IGiKbSecDeviceH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof GiKbBuffSecDeviceH) {
			return ((GiKbBuffSecDeviceH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IGiKbSecDevice.CLASS_CODE: {
					GiKbBuffSecDeviceH mapped = new GiKbBuffSecDeviceH();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbSecDevice",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbSecDevice");
			}
		}
	}
}
