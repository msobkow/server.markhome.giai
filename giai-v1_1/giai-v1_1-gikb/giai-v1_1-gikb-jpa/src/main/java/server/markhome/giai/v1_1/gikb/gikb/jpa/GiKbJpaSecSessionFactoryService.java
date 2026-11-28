
// Description: Java 25 Factory service implementation for SecSession JPA objects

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
 *	Java 25 Factory service implementation for SecSession JPA objects.
 */
public class GiKbJpaSecSessionFactoryService
    implements IGiKbSecSessionFactory
{
    public GiKbJpaSecSessionFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecSessionHPKey newHPKey() {
        IGiKbSecSessionHPKey hpkey = new GiKbJpaSecSessionHPKey();
        return( hpkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecSessionHPKey ensureHPKey(IGiKbSecSessionHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof GiKbJpaSecSessionHPKey) {
			return( (GiKbJpaSecSessionHPKey)key );
		}
		else {
			GiKbJpaSecSessionHPKey mapped = new GiKbJpaSecSessionHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredSecSessionId( key.getRequiredSecSessionId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecSessionBySecUserIdxKey newBySecUserIdxKey() {
		IGiKbSecSessionBySecUserIdxKey key = new GiKbJpaSecSessionBySecUserIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecSessionBySecUserIdxKey ensureBySecUserIdxKey(IGiKbSecSessionBySecUserIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaSecSessionBySecUserIdxKey) {
			return( (GiKbJpaSecSessionBySecUserIdxKey)key );
		}
		else {
			GiKbJpaSecSessionBySecUserIdxKey mapped = new GiKbJpaSecSessionBySecUserIdxKey();
			mapped.setRequiredSecUserId( key.getRequiredSecUserId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecSessionBySecDevIdxKey newBySecDevIdxKey() {
		IGiKbSecSessionBySecDevIdxKey key = new GiKbJpaSecSessionBySecDevIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecSessionBySecDevIdxKey ensureBySecDevIdxKey(IGiKbSecSessionBySecDevIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaSecSessionBySecDevIdxKey) {
			return( (GiKbJpaSecSessionBySecDevIdxKey)key );
		}
		else {
			GiKbJpaSecSessionBySecDevIdxKey mapped = new GiKbJpaSecSessionBySecDevIdxKey();
			mapped.setRequiredSecUserId( key.getRequiredSecUserId() );
			mapped.setOptionalSecDevName( key.getOptionalSecDevName() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecSessionByStartIdxKey newByStartIdxKey() {
		IGiKbSecSessionByStartIdxKey key = new GiKbJpaSecSessionByStartIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecSessionByStartIdxKey ensureByStartIdxKey(IGiKbSecSessionByStartIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaSecSessionByStartIdxKey) {
			return( (GiKbJpaSecSessionByStartIdxKey)key );
		}
		else {
			GiKbJpaSecSessionByStartIdxKey mapped = new GiKbJpaSecSessionByStartIdxKey();
			mapped.setRequiredSecUserId( key.getRequiredSecUserId() );
			mapped.setRequiredStart( key.getRequiredStart() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecSessionByFinishIdxKey newByFinishIdxKey() {
		IGiKbSecSessionByFinishIdxKey key = new GiKbJpaSecSessionByFinishIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecSessionByFinishIdxKey ensureByFinishIdxKey(IGiKbSecSessionByFinishIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaSecSessionByFinishIdxKey) {
			return( (GiKbJpaSecSessionByFinishIdxKey)key );
		}
		else {
			GiKbJpaSecSessionByFinishIdxKey mapped = new GiKbJpaSecSessionByFinishIdxKey();
			mapped.setRequiredSecUserId( key.getRequiredSecUserId() );
			mapped.setOptionalFinish( key.getOptionalFinish() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecSessionBySecProxyIdxKey newBySecProxyIdxKey() {
		IGiKbSecSessionBySecProxyIdxKey key = new GiKbJpaSecSessionBySecProxyIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecSessionBySecProxyIdxKey ensureBySecProxyIdxKey(IGiKbSecSessionBySecProxyIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaSecSessionBySecProxyIdxKey) {
			return( (GiKbJpaSecSessionBySecProxyIdxKey)key );
		}
		else {
			GiKbJpaSecSessionBySecProxyIdxKey mapped = new GiKbJpaSecSessionBySecProxyIdxKey();
			mapped.setOptionalSecProxyId( key.getOptionalSecProxyId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecSession newRec() {
        IGiKbSecSession rec = new GiKbJpaSecSession();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecSession ensureRec(IGiKbSecSession rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof GiKbJpaSecSession) {
			return( (GiKbJpaSecSession)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IGiKbSecSession.CLASS_CODE: {
					GiKbJpaSecSession mapped = new GiKbJpaSecSession();
					mapped.set(rec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbSecSession",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbSecSession");
			}
		}
	}

    @Override
    public IGiKbSecSessionH newHRec() {
        IGiKbSecSessionH hrec = new GiKbJpaSecSessionH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecSessionH ensureHRec(IGiKbSecSessionH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof GiKbJpaSecSessionH) {
			return( (GiKbJpaSecSessionH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IGiKbSecSession.CLASS_CODE: {
					GiKbJpaSecSessionH mapped = new GiKbJpaSecSessionH();
					mapped.set(hrec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbSecSession",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbSecSession");
			}
		}
	}
}
