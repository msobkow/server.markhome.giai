
// Description: Java 25 Factory service implementation for SecGrpMemb JPA objects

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
 *	Java 25 Factory service implementation for SecGrpMemb JPA objects.
 */
public class GiKbJpaSecGrpMembFactoryService
    implements IGiKbSecGrpMembFactory
{
    public GiKbJpaSecGrpMembFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecGrpMembPKey newPKey() {
        IGiKbSecGrpMembPKey pkey = new GiKbJpaSecGrpMembPKey();
        return( pkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGrpMembPKey ensurePKey(IGiKbSecGrpMembPKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaSecGrpMembPKey) {
			return( (GiKbJpaSecGrpMembPKey)key );
		}
		else {
			GiKbJpaSecGrpMembPKey mapped = new GiKbJpaSecGrpMembPKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredSecGrpMembId( key.getRequiredSecGrpMembId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecGrpMembHPKey newHPKey() {
        IGiKbSecGrpMembHPKey hpkey = new GiKbJpaSecGrpMembHPKey();
        return( hpkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGrpMembHPKey ensureHPKey(IGiKbSecGrpMembHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof GiKbJpaSecGrpMembHPKey) {
			return( (GiKbJpaSecGrpMembHPKey)key );
		}
		else {
			GiKbJpaSecGrpMembHPKey mapped = new GiKbJpaSecGrpMembHPKey();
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
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecGrpMembByClusterIdxKey newByClusterIdxKey() {
		IGiKbSecGrpMembByClusterIdxKey key = new GiKbJpaSecGrpMembByClusterIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGrpMembByClusterIdxKey ensureByClusterIdxKey(IGiKbSecGrpMembByClusterIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaSecGrpMembByClusterIdxKey) {
			return( (GiKbJpaSecGrpMembByClusterIdxKey)key );
		}
		else {
			GiKbJpaSecGrpMembByClusterIdxKey mapped = new GiKbJpaSecGrpMembByClusterIdxKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecGrpMembByGroupIdxKey newByGroupIdxKey() {
		IGiKbSecGrpMembByGroupIdxKey key = new GiKbJpaSecGrpMembByGroupIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGrpMembByGroupIdxKey ensureByGroupIdxKey(IGiKbSecGrpMembByGroupIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaSecGrpMembByGroupIdxKey) {
			return( (GiKbJpaSecGrpMembByGroupIdxKey)key );
		}
		else {
			GiKbJpaSecGrpMembByGroupIdxKey mapped = new GiKbJpaSecGrpMembByGroupIdxKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredSecGroupId( key.getRequiredSecGroupId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecGrpMembByUserIdxKey newByUserIdxKey() {
		IGiKbSecGrpMembByUserIdxKey key = new GiKbJpaSecGrpMembByUserIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGrpMembByUserIdxKey ensureByUserIdxKey(IGiKbSecGrpMembByUserIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaSecGrpMembByUserIdxKey) {
			return( (GiKbJpaSecGrpMembByUserIdxKey)key );
		}
		else {
			GiKbJpaSecGrpMembByUserIdxKey mapped = new GiKbJpaSecGrpMembByUserIdxKey();
			mapped.setRequiredSecUserId( key.getRequiredSecUserId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecGrpMembByUUserIdxKey newByUUserIdxKey() {
		IGiKbSecGrpMembByUUserIdxKey key = new GiKbJpaSecGrpMembByUUserIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGrpMembByUUserIdxKey ensureByUUserIdxKey(IGiKbSecGrpMembByUUserIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaSecGrpMembByUUserIdxKey) {
			return( (GiKbJpaSecGrpMembByUUserIdxKey)key );
		}
		else {
			GiKbJpaSecGrpMembByUUserIdxKey mapped = new GiKbJpaSecGrpMembByUUserIdxKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredSecGroupId( key.getRequiredSecGroupId() );
			mapped.setRequiredSecUserId( key.getRequiredSecUserId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecGrpMemb newRec() {
        IGiKbSecGrpMemb rec = new GiKbJpaSecGrpMemb();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGrpMemb ensureRec(IGiKbSecGrpMemb rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof GiKbJpaSecGrpMemb) {
			return( (GiKbJpaSecGrpMemb)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IGiKbSecGrpMemb.CLASS_CODE: {
					GiKbJpaSecGrpMemb mapped = new GiKbJpaSecGrpMemb();
					mapped.set(rec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbSecGrpMemb",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbSecGrpMemb");
			}
		}
	}

    @Override
    public IGiKbSecGrpMembH newHRec() {
        IGiKbSecGrpMembH hrec = new GiKbJpaSecGrpMembH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGrpMembH ensureHRec(IGiKbSecGrpMembH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof GiKbJpaSecGrpMembH) {
			return( (GiKbJpaSecGrpMembH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IGiKbSecGrpMemb.CLASS_CODE: {
					GiKbJpaSecGrpMembH mapped = new GiKbJpaSecGrpMembH();
					mapped.set(hrec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbSecGrpMemb",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbSecGrpMemb");
			}
		}
	}
}
