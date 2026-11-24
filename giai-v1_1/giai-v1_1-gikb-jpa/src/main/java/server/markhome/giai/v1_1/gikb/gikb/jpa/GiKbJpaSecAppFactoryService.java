
// Description: Java 25 Factory service implementation for SecApp JPA objects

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
 *	Java 25 Factory service implementation for SecApp JPA objects.
 */
public class GiKbJpaSecAppFactoryService
    implements IGiKbSecAppFactory
{
    public GiKbJpaSecAppFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecAppPKey newPKey() {
        IGiKbSecAppPKey pkey = new GiKbJpaSecAppPKey();
        return( pkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecAppPKey ensurePKey(IGiKbSecAppPKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaSecAppPKey) {
			return( (GiKbJpaSecAppPKey)key );
		}
		else {
			GiKbJpaSecAppPKey mapped = new GiKbJpaSecAppPKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredSecAppId( key.getRequiredSecAppId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecAppHPKey newHPKey() {
        IGiKbSecAppHPKey hpkey = new GiKbJpaSecAppHPKey();
        return( hpkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecAppHPKey ensureHPKey(IGiKbSecAppHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof GiKbJpaSecAppHPKey) {
			return( (GiKbJpaSecAppHPKey)key );
		}
		else {
			GiKbJpaSecAppHPKey mapped = new GiKbJpaSecAppHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredSecAppId( key.getRequiredSecAppId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecAppByClusterIdxKey newByClusterIdxKey() {
		IGiKbSecAppByClusterIdxKey key = new GiKbJpaSecAppByClusterIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecAppByClusterIdxKey ensureByClusterIdxKey(IGiKbSecAppByClusterIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaSecAppByClusterIdxKey) {
			return( (GiKbJpaSecAppByClusterIdxKey)key );
		}
		else {
			GiKbJpaSecAppByClusterIdxKey mapped = new GiKbJpaSecAppByClusterIdxKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecAppByUJEEMountIdxKey newByUJEEMountIdxKey() {
		IGiKbSecAppByUJEEMountIdxKey key = new GiKbJpaSecAppByUJEEMountIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecAppByUJEEMountIdxKey ensureByUJEEMountIdxKey(IGiKbSecAppByUJEEMountIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaSecAppByUJEEMountIdxKey) {
			return( (GiKbJpaSecAppByUJEEMountIdxKey)key );
		}
		else {
			GiKbJpaSecAppByUJEEMountIdxKey mapped = new GiKbJpaSecAppByUJEEMountIdxKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredJEEMountName( key.getRequiredJEEMountName() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecApp newRec() {
        IGiKbSecApp rec = new GiKbJpaSecApp();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecApp ensureRec(IGiKbSecApp rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof GiKbJpaSecApp) {
			return( (GiKbJpaSecApp)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IGiKbSecApp.CLASS_CODE: {
					GiKbJpaSecApp mapped = new GiKbJpaSecApp();
					mapped.set(rec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbSecApp",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbSecApp");
			}
		}
	}

    @Override
    public IGiKbSecAppH newHRec() {
        IGiKbSecAppH hrec = new GiKbJpaSecAppH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecAppH ensureHRec(IGiKbSecAppH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof GiKbJpaSecAppH) {
			return( (GiKbJpaSecAppH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IGiKbSecApp.CLASS_CODE: {
					GiKbJpaSecAppH mapped = new GiKbJpaSecAppH();
					mapped.set(hrec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbSecApp",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbSecApp");
			}
		}
	}
}
