
// Description: Java 25 Factory service implementation for SecClusRole JPA objects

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
 *	Java 25 Factory service implementation for SecClusRole JPA objects.
 */
public class SecureJpaSecClusRoleFactoryService
    implements ISecureSecClusRoleFactory
{
    public SecureJpaSecClusRoleFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
    public ISecureSecClusRoleHPKey newHPKey() {
        ISecureSecClusRoleHPKey hpkey = new SecureJpaSecClusRoleHPKey();
        return( hpkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecClusRoleHPKey ensureHPKey(ISecureSecClusRoleHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof SecureJpaSecClusRoleHPKey) {
			return( (SecureJpaSecClusRoleHPKey)key );
		}
		else {
			SecureJpaSecClusRoleHPKey mapped = new SecureJpaSecClusRoleHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredSecClusRoleId( key.getRequiredSecClusRoleId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
    public ISecureSecClusRoleByClusterIdxKey newByClusterIdxKey() {
		ISecureSecClusRoleByClusterIdxKey key = new SecureJpaSecClusRoleByClusterIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecClusRoleByClusterIdxKey ensureByClusterIdxKey(ISecureSecClusRoleByClusterIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureJpaSecClusRoleByClusterIdxKey) {
			return( (SecureJpaSecClusRoleByClusterIdxKey)key );
		}
		else {
			SecureJpaSecClusRoleByClusterIdxKey mapped = new SecureJpaSecClusRoleByClusterIdxKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
    public ISecureSecClusRoleByNameIdxKey newByNameIdxKey() {
		ISecureSecClusRoleByNameIdxKey key = new SecureJpaSecClusRoleByNameIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecClusRoleByNameIdxKey ensureByNameIdxKey(ISecureSecClusRoleByNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureJpaSecClusRoleByNameIdxKey) {
			return( (SecureJpaSecClusRoleByNameIdxKey)key );
		}
		else {
			SecureJpaSecClusRoleByNameIdxKey mapped = new SecureJpaSecClusRoleByNameIdxKey();
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
    public ISecureSecClusRoleByUNameIdxKey newByUNameIdxKey() {
		ISecureSecClusRoleByUNameIdxKey key = new SecureJpaSecClusRoleByUNameIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecClusRoleByUNameIdxKey ensureByUNameIdxKey(ISecureSecClusRoleByUNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureJpaSecClusRoleByUNameIdxKey) {
			return( (SecureJpaSecClusRoleByUNameIdxKey)key );
		}
		else {
			SecureJpaSecClusRoleByUNameIdxKey mapped = new SecureJpaSecClusRoleByUNameIdxKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
    public ISecureSecClusRole newRec() {
        ISecureSecClusRole rec = new SecureJpaSecClusRole();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecClusRole ensureRec(ISecureSecClusRole rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof SecureJpaSecClusRole) {
			return( (SecureJpaSecClusRole)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case ISecureSecClusRole.CLASS_CODE: {
					SecureJpaSecClusRole mapped = new SecureJpaSecClusRole();
					mapped.set(rec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of SecureSecClusRole",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of SecureSecClusRole");
			}
		}
	}

    @Override
    public ISecureSecClusRoleH newHRec() {
        ISecureSecClusRoleH hrec = new SecureJpaSecClusRoleH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecClusRoleH ensureHRec(ISecureSecClusRoleH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof SecureJpaSecClusRoleH) {
			return( (SecureJpaSecClusRoleH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case ISecureSecClusRole.CLASS_CODE: {
					SecureJpaSecClusRoleH mapped = new SecureJpaSecClusRoleH();
					mapped.set(hrec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of SecureSecClusRole",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of SecureSecClusRole");
			}
		}
	}
}
