
// Description: Java 25 Factory service implementation for SecUser JPA objects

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
 *	Java 25 Factory service implementation for SecUser JPA objects.
 */
public class GiKbJpaSecUserFactoryService
    implements IGiKbSecUserFactory
{
    public GiKbJpaSecUserFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecUserHPKey newHPKey() {
        IGiKbSecUserHPKey hpkey = new GiKbJpaSecUserHPKey();
        return( hpkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecUserHPKey ensureHPKey(IGiKbSecUserHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof GiKbJpaSecUserHPKey) {
			return( (GiKbJpaSecUserHPKey)key );
		}
		else {
			GiKbJpaSecUserHPKey mapped = new GiKbJpaSecUserHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredSecUserId( key.getRequiredSecUserId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecUserByULoginIdxKey newByULoginIdxKey() {
		IGiKbSecUserByULoginIdxKey key = new GiKbJpaSecUserByULoginIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecUserByULoginIdxKey ensureByULoginIdxKey(IGiKbSecUserByULoginIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaSecUserByULoginIdxKey) {
			return( (GiKbJpaSecUserByULoginIdxKey)key );
		}
		else {
			GiKbJpaSecUserByULoginIdxKey mapped = new GiKbJpaSecUserByULoginIdxKey();
			mapped.setRequiredLoginId( key.getRequiredLoginId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecUserByEMConfIdxKey newByEMConfIdxKey() {
		IGiKbSecUserByEMConfIdxKey key = new GiKbJpaSecUserByEMConfIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecUserByEMConfIdxKey ensureByEMConfIdxKey(IGiKbSecUserByEMConfIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaSecUserByEMConfIdxKey) {
			return( (GiKbJpaSecUserByEMConfIdxKey)key );
		}
		else {
			GiKbJpaSecUserByEMConfIdxKey mapped = new GiKbJpaSecUserByEMConfIdxKey();
			mapped.setOptionalEMailConfirmUuid( key.getOptionalEMailConfirmUuid() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecUserByPwdResetIdxKey newByPwdResetIdxKey() {
		IGiKbSecUserByPwdResetIdxKey key = new GiKbJpaSecUserByPwdResetIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecUserByPwdResetIdxKey ensureByPwdResetIdxKey(IGiKbSecUserByPwdResetIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaSecUserByPwdResetIdxKey) {
			return( (GiKbJpaSecUserByPwdResetIdxKey)key );
		}
		else {
			GiKbJpaSecUserByPwdResetIdxKey mapped = new GiKbJpaSecUserByPwdResetIdxKey();
			mapped.setOptionalPasswordResetUuid( key.getOptionalPasswordResetUuid() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecUserByDefDevIdxKey newByDefDevIdxKey() {
		IGiKbSecUserByDefDevIdxKey key = new GiKbJpaSecUserByDefDevIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecUserByDefDevIdxKey ensureByDefDevIdxKey(IGiKbSecUserByDefDevIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaSecUserByDefDevIdxKey) {
			return( (GiKbJpaSecUserByDefDevIdxKey)key );
		}
		else {
			GiKbJpaSecUserByDefDevIdxKey mapped = new GiKbJpaSecUserByDefDevIdxKey();
			mapped.setOptionalDfltDevUserId( key.getOptionalDfltDevUserId() );
			mapped.setOptionalDfltDevName( key.getOptionalDfltDevName() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecUser newRec() {
        IGiKbSecUser rec = new GiKbJpaSecUser();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecUser ensureRec(IGiKbSecUser rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof GiKbJpaSecUser) {
			return( (GiKbJpaSecUser)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IGiKbSecUser.CLASS_CODE: {
					GiKbJpaSecUser mapped = new GiKbJpaSecUser();
					mapped.set(rec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbSecUser",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbSecUser");
			}
		}
	}

    @Override
    public IGiKbSecUserH newHRec() {
        IGiKbSecUserH hrec = new GiKbJpaSecUserH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecUserH ensureHRec(IGiKbSecUserH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof GiKbJpaSecUserH) {
			return( (GiKbJpaSecUserH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IGiKbSecUser.CLASS_CODE: {
					GiKbJpaSecUserH mapped = new GiKbJpaSecUserH();
					mapped.set(hrec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbSecUser",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbSecUser");
			}
		}
	}
}
