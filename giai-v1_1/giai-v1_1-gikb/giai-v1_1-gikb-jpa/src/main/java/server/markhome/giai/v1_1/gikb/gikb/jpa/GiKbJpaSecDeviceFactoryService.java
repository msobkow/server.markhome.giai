
// Description: Java 25 Factory service implementation for SecDevice JPA objects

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

package server.markhome.giai.v1_1.gikb.gikb.jpa;

import java.lang.reflect.*;
import java.net.*;
import java.rmi.*;
import java.sql.*;
import java.text.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.giai.v1_1.gikb.gikb.*;

/*
 *	Java 25 Factory service implementation for SecDevice JPA objects.
 */
public class GiKbJpaSecDeviceFactoryService
    implements IGiKbSecDeviceFactory
{
    public GiKbJpaSecDeviceFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecDevicePKey newPKey() {
        IGiKbSecDevicePKey pkey = new GiKbJpaSecDevicePKey();
        return( pkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecDevicePKey ensurePKey(IGiKbSecDevicePKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaSecDevicePKey) {
			return( (GiKbJpaSecDevicePKey)key );
		}
		else {
			GiKbJpaSecDevicePKey mapped = new GiKbJpaSecDevicePKey();
			mapped.setRequiredSecUserId( key.getRequiredSecUserId() );
			mapped.setRequiredDevName( key.getRequiredDevName() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecDeviceHPKey newHPKey() {
        IGiKbSecDeviceHPKey hpkey = new GiKbJpaSecDeviceHPKey();
        return( hpkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecDeviceHPKey ensureHPKey(IGiKbSecDeviceHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof GiKbJpaSecDeviceHPKey) {
			return( (GiKbJpaSecDeviceHPKey)key );
		}
		else {
			GiKbJpaSecDeviceHPKey mapped = new GiKbJpaSecDeviceHPKey();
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
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecDeviceByNameIdxKey newByNameIdxKey() {
		IGiKbSecDeviceByNameIdxKey key = new GiKbJpaSecDeviceByNameIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecDeviceByNameIdxKey ensureByNameIdxKey(IGiKbSecDeviceByNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaSecDeviceByNameIdxKey) {
			return( (GiKbJpaSecDeviceByNameIdxKey)key );
		}
		else {
			GiKbJpaSecDeviceByNameIdxKey mapped = new GiKbJpaSecDeviceByNameIdxKey();
			mapped.setRequiredSecUserId( key.getRequiredSecUserId() );
			mapped.setRequiredDevName( key.getRequiredDevName() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecDeviceByUserIdxKey newByUserIdxKey() {
		IGiKbSecDeviceByUserIdxKey key = new GiKbJpaSecDeviceByUserIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecDeviceByUserIdxKey ensureByUserIdxKey(IGiKbSecDeviceByUserIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaSecDeviceByUserIdxKey) {
			return( (GiKbJpaSecDeviceByUserIdxKey)key );
		}
		else {
			GiKbJpaSecDeviceByUserIdxKey mapped = new GiKbJpaSecDeviceByUserIdxKey();
			mapped.setRequiredSecUserId( key.getRequiredSecUserId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecDevice newRec() {
        IGiKbSecDevice rec = new GiKbJpaSecDevice();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecDevice ensureRec(IGiKbSecDevice rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof GiKbJpaSecDevice) {
			return( (GiKbJpaSecDevice)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IGiKbSecDevice.CLASS_CODE: {
					GiKbJpaSecDevice mapped = new GiKbJpaSecDevice();
					mapped.set(rec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbSecDevice",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbSecDevice");
			}
		}
	}

    @Override
    public IGiKbSecDeviceH newHRec() {
        IGiKbSecDeviceH hrec = new GiKbJpaSecDeviceH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecDeviceH ensureHRec(IGiKbSecDeviceH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof GiKbJpaSecDeviceH) {
			return( (GiKbJpaSecDeviceH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IGiKbSecDevice.CLASS_CODE: {
					GiKbJpaSecDeviceH mapped = new GiKbJpaSecDeviceH();
					mapped.set(hrec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbSecDevice",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbSecDevice");
			}
		}
	}
}
