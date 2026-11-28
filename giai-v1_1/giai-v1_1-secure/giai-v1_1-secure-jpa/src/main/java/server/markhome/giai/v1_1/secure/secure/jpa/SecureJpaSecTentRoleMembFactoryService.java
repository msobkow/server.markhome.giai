
// Description: Java 25 Factory service implementation for SecTentRoleMemb JPA objects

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
 *	Java 25 Factory service implementation for SecTentRoleMemb JPA objects.
 */
public class SecureJpaSecTentRoleMembFactoryService
    implements ISecureSecTentRoleMembFactory
{
    public SecureJpaSecTentRoleMembFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
    public ISecureSecTentRoleMembPKey newPKey() {
        ISecureSecTentRoleMembPKey pkey = new SecureJpaSecTentRoleMembPKey();
        return( pkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecTentRoleMembPKey ensurePKey(ISecureSecTentRoleMembPKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureJpaSecTentRoleMembPKey) {
			return( (SecureJpaSecTentRoleMembPKey)key );
		}
		else {
			SecureJpaSecTentRoleMembPKey mapped = new SecureJpaSecTentRoleMembPKey();
			mapped.setRequiredSecTentRoleId( key.getRequiredSecTentRoleId() );
			mapped.setRequiredLoginId( key.getRequiredLoginId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
    public ISecureSecTentRoleMembHPKey newHPKey() {
        ISecureSecTentRoleMembHPKey hpkey = new SecureJpaSecTentRoleMembHPKey();
        return( hpkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecTentRoleMembHPKey ensureHPKey(ISecureSecTentRoleMembHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof SecureJpaSecTentRoleMembHPKey) {
			return( (SecureJpaSecTentRoleMembHPKey)key );
		}
		else {
			SecureJpaSecTentRoleMembHPKey mapped = new SecureJpaSecTentRoleMembHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredSecTentRoleId( key.getRequiredSecTentRoleId() );
			mapped.setRequiredLoginId( key.getRequiredLoginId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
    public ISecureSecTentRoleMembByTentRoleIdxKey newByTentRoleIdxKey() {
		ISecureSecTentRoleMembByTentRoleIdxKey key = new SecureJpaSecTentRoleMembByTentRoleIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecTentRoleMembByTentRoleIdxKey ensureByTentRoleIdxKey(ISecureSecTentRoleMembByTentRoleIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureJpaSecTentRoleMembByTentRoleIdxKey) {
			return( (SecureJpaSecTentRoleMembByTentRoleIdxKey)key );
		}
		else {
			SecureJpaSecTentRoleMembByTentRoleIdxKey mapped = new SecureJpaSecTentRoleMembByTentRoleIdxKey();
			mapped.setRequiredSecTentRoleId( key.getRequiredSecTentRoleId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
    public ISecureSecTentRoleMembByUserIdxKey newByUserIdxKey() {
		ISecureSecTentRoleMembByUserIdxKey key = new SecureJpaSecTentRoleMembByUserIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecTentRoleMembByUserIdxKey ensureByUserIdxKey(ISecureSecTentRoleMembByUserIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureJpaSecTentRoleMembByUserIdxKey) {
			return( (SecureJpaSecTentRoleMembByUserIdxKey)key );
		}
		else {
			SecureJpaSecTentRoleMembByUserIdxKey mapped = new SecureJpaSecTentRoleMembByUserIdxKey();
			mapped.setRequiredLoginId( key.getRequiredLoginId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
    public ISecureSecTentRoleMemb newRec() {
        ISecureSecTentRoleMemb rec = new SecureJpaSecTentRoleMemb();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecTentRoleMemb ensureRec(ISecureSecTentRoleMemb rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof SecureJpaSecTentRoleMemb) {
			return( (SecureJpaSecTentRoleMemb)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case ISecureSecTentRoleMemb.CLASS_CODE: {
					SecureJpaSecTentRoleMemb mapped = new SecureJpaSecTentRoleMemb();
					mapped.set(rec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of SecureSecTentRoleMemb",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of SecureSecTentRoleMemb");
			}
		}
	}

    @Override
    public ISecureSecTentRoleMembH newHRec() {
        ISecureSecTentRoleMembH hrec = new SecureJpaSecTentRoleMembH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecTentRoleMembH ensureHRec(ISecureSecTentRoleMembH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof SecureJpaSecTentRoleMembH) {
			return( (SecureJpaSecTentRoleMembH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case ISecureSecTentRoleMemb.CLASS_CODE: {
					SecureJpaSecTentRoleMembH mapped = new SecureJpaSecTentRoleMembH();
					mapped.set(hrec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of SecureSecTentRoleMemb",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of SecureSecTentRoleMemb");
			}
		}
	}
}
