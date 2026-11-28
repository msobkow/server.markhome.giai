
// Description: Java 25 Factory service implementation for SecSession JPA objects

/*
 *	server.markhome.giai.Secure
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation 1.1 Secure - Security Services
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow mark.sobkow@gmail.com
 *	
 *	These files are part of Guided Intelligence Architecture Implementation Security Services.
 *	
 *	Licensed under the Apache License, Version 2.0 (the "License"); you may not use this
 *	file except in compliance with the License.  You may obtain a copy of the License at
 *	
 *	http://www.apache.org/licenses/LICENSE-2.0
 *	
 *	Yorkton Code Fractal Security Services is distributed in the hope that it will be useful,
 *	but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY
 *	or FITNESS FOR A PARTICULAR PURPOSE express or implied unless required by
 *	Canadian Software Standards or International Law or Treaties.
 *	
 *	See the License for the specific language governing permissions and limitations under
 *	the License.
 *	
 */

package server.markhome.giai.v1_1.secure.secure.jpa;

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
import server.markhome.giai.v1_1.secure.secure.*;

/*
 *	Java 25 Factory service implementation for SecSession JPA objects.
 */
public class SecureJpaSecSessionFactoryService
    implements ISecureSecSessionFactory
{
    public SecureJpaSecSessionFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
    public ISecureSecSessionHPKey newHPKey() {
        ISecureSecSessionHPKey hpkey = new SecureJpaSecSessionHPKey();
        return( hpkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecSessionHPKey ensureHPKey(ISecureSecSessionHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof SecureJpaSecSessionHPKey) {
			return( (SecureJpaSecSessionHPKey)key );
		}
		else {
			SecureJpaSecSessionHPKey mapped = new SecureJpaSecSessionHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredSecSessionId( key.getRequiredSecSessionId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
    public ISecureSecSessionBySecUserIdxKey newBySecUserIdxKey() {
		ISecureSecSessionBySecUserIdxKey key = new SecureJpaSecSessionBySecUserIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecSessionBySecUserIdxKey ensureBySecUserIdxKey(ISecureSecSessionBySecUserIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureJpaSecSessionBySecUserIdxKey) {
			return( (SecureJpaSecSessionBySecUserIdxKey)key );
		}
		else {
			SecureJpaSecSessionBySecUserIdxKey mapped = new SecureJpaSecSessionBySecUserIdxKey();
			mapped.setRequiredSecUserId( key.getRequiredSecUserId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
    public ISecureSecSessionByStartIdxKey newByStartIdxKey() {
		ISecureSecSessionByStartIdxKey key = new SecureJpaSecSessionByStartIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecSessionByStartIdxKey ensureByStartIdxKey(ISecureSecSessionByStartIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureJpaSecSessionByStartIdxKey) {
			return( (SecureJpaSecSessionByStartIdxKey)key );
		}
		else {
			SecureJpaSecSessionByStartIdxKey mapped = new SecureJpaSecSessionByStartIdxKey();
			mapped.setRequiredSecUserId( key.getRequiredSecUserId() );
			mapped.setRequiredStart( key.getRequiredStart() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
    public ISecureSecSessionByFinishIdxKey newByFinishIdxKey() {
		ISecureSecSessionByFinishIdxKey key = new SecureJpaSecSessionByFinishIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecSessionByFinishIdxKey ensureByFinishIdxKey(ISecureSecSessionByFinishIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureJpaSecSessionByFinishIdxKey) {
			return( (SecureJpaSecSessionByFinishIdxKey)key );
		}
		else {
			SecureJpaSecSessionByFinishIdxKey mapped = new SecureJpaSecSessionByFinishIdxKey();
			mapped.setRequiredSecUserId( key.getRequiredSecUserId() );
			mapped.setOptionalFinish( key.getOptionalFinish() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
    public ISecureSecSessionBySecProxyIdxKey newBySecProxyIdxKey() {
		ISecureSecSessionBySecProxyIdxKey key = new SecureJpaSecSessionBySecProxyIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecSessionBySecProxyIdxKey ensureBySecProxyIdxKey(ISecureSecSessionBySecProxyIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureJpaSecSessionBySecProxyIdxKey) {
			return( (SecureJpaSecSessionBySecProxyIdxKey)key );
		}
		else {
			SecureJpaSecSessionBySecProxyIdxKey mapped = new SecureJpaSecSessionBySecProxyIdxKey();
			mapped.setOptionalSecProxyId( key.getOptionalSecProxyId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
    public ISecureSecSession newRec() {
        ISecureSecSession rec = new SecureJpaSecSession();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecSession ensureRec(ISecureSecSession rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof SecureJpaSecSession) {
			return( (SecureJpaSecSession)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case ISecureSecSession.CLASS_CODE: {
					SecureJpaSecSession mapped = new SecureJpaSecSession();
					mapped.set(rec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of SecureSecSession",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of SecureSecSession");
			}
		}
	}

    @Override
    public ISecureSecSessionH newHRec() {
        ISecureSecSessionH hrec = new SecureJpaSecSessionH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecSessionH ensureHRec(ISecureSecSessionH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof SecureJpaSecSessionH) {
			return( (SecureJpaSecSessionH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case ISecureSecSession.CLASS_CODE: {
					SecureJpaSecSessionH mapped = new SecureJpaSecSessionH();
					mapped.set(hrec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of SecureSecSession",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of SecureSecSession");
			}
		}
	}
}
