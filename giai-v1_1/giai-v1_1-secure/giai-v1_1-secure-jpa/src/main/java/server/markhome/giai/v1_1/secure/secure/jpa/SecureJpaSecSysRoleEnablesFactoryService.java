
// Description: Java 25 Factory service implementation for SecSysRoleEnables JPA objects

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
 *	Java 25 Factory service implementation for SecSysRoleEnables JPA objects.
 */
public class SecureJpaSecSysRoleEnablesFactoryService
    implements ISecureSecSysRoleEnablesFactory
{
    public SecureJpaSecSysRoleEnablesFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
    public ISecureSecSysRoleEnablesPKey newPKey() {
        ISecureSecSysRoleEnablesPKey pkey = new SecureJpaSecSysRoleEnablesPKey();
        return( pkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecSysRoleEnablesPKey ensurePKey(ISecureSecSysRoleEnablesPKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureJpaSecSysRoleEnablesPKey) {
			return( (SecureJpaSecSysRoleEnablesPKey)key );
		}
		else {
			SecureJpaSecSysRoleEnablesPKey mapped = new SecureJpaSecSysRoleEnablesPKey();
			mapped.setRequiredSecSysRoleId( key.getRequiredSecSysRoleId() );
			mapped.setRequiredEnableName( key.getRequiredEnableName() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
    public ISecureSecSysRoleEnablesHPKey newHPKey() {
        ISecureSecSysRoleEnablesHPKey hpkey = new SecureJpaSecSysRoleEnablesHPKey();
        return( hpkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecSysRoleEnablesHPKey ensureHPKey(ISecureSecSysRoleEnablesHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof SecureJpaSecSysRoleEnablesHPKey) {
			return( (SecureJpaSecSysRoleEnablesHPKey)key );
		}
		else {
			SecureJpaSecSysRoleEnablesHPKey mapped = new SecureJpaSecSysRoleEnablesHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredSecSysRoleId( key.getRequiredSecSysRoleId() );
			mapped.setRequiredEnableName( key.getRequiredEnableName() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
    public ISecureSecSysRoleEnablesBySysRoleIdxKey newBySysRoleIdxKey() {
		ISecureSecSysRoleEnablesBySysRoleIdxKey key = new SecureJpaSecSysRoleEnablesBySysRoleIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecSysRoleEnablesBySysRoleIdxKey ensureBySysRoleIdxKey(ISecureSecSysRoleEnablesBySysRoleIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureJpaSecSysRoleEnablesBySysRoleIdxKey) {
			return( (SecureJpaSecSysRoleEnablesBySysRoleIdxKey)key );
		}
		else {
			SecureJpaSecSysRoleEnablesBySysRoleIdxKey mapped = new SecureJpaSecSysRoleEnablesBySysRoleIdxKey();
			mapped.setRequiredSecSysRoleId( key.getRequiredSecSysRoleId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
    public ISecureSecSysRoleEnablesByNameIdxKey newByNameIdxKey() {
		ISecureSecSysRoleEnablesByNameIdxKey key = new SecureJpaSecSysRoleEnablesByNameIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecSysRoleEnablesByNameIdxKey ensureByNameIdxKey(ISecureSecSysRoleEnablesByNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureJpaSecSysRoleEnablesByNameIdxKey) {
			return( (SecureJpaSecSysRoleEnablesByNameIdxKey)key );
		}
		else {
			SecureJpaSecSysRoleEnablesByNameIdxKey mapped = new SecureJpaSecSysRoleEnablesByNameIdxKey();
			mapped.setRequiredEnableName( key.getRequiredEnableName() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
    public ISecureSecSysRoleEnables newRec() {
        ISecureSecSysRoleEnables rec = new SecureJpaSecSysRoleEnables();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecSysRoleEnables ensureRec(ISecureSecSysRoleEnables rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof SecureJpaSecSysRoleEnables) {
			return( (SecureJpaSecSysRoleEnables)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case ISecureSecSysRoleEnables.CLASS_CODE: {
					SecureJpaSecSysRoleEnables mapped = new SecureJpaSecSysRoleEnables();
					mapped.set(rec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of SecureSecSysRoleEnables",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of SecureSecSysRoleEnables");
			}
		}
	}

    @Override
    public ISecureSecSysRoleEnablesH newHRec() {
        ISecureSecSysRoleEnablesH hrec = new SecureJpaSecSysRoleEnablesH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecSysRoleEnablesH ensureHRec(ISecureSecSysRoleEnablesH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof SecureJpaSecSysRoleEnablesH) {
			return( (SecureJpaSecSysRoleEnablesH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case ISecureSecSysRoleEnables.CLASS_CODE: {
					SecureJpaSecSysRoleEnablesH mapped = new SecureJpaSecSysRoleEnablesH();
					mapped.set(hrec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of SecureSecSysRoleEnables",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of SecureSecSysRoleEnables");
			}
		}
	}
}
