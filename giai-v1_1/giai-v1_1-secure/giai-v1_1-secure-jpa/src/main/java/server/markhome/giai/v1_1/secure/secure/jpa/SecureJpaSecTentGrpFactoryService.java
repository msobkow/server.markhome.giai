
// Description: Java 25 Factory service implementation for SecTentGrp JPA objects

/*
 *	server.markhome.giai.BusModel
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model
 *	
 *	Copyright 2016-2027 Mark Stephen Sobkow
 *	
 *	This file is part of the Yorkton Code Fractal Business Model.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model
 *	is available under dual commercial license from Mark Stephen Sobkow, or under the terms
 *	of the GNU General Public License, Version 3 or later with classpath exception.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model is
 *	free software: you can redistribute it and/or modify it under the terms of the GNU General
 *	Public License as published by the Free Software Foundation, either version 3 of the License, or
 *	(at your option) any later version.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model is
 *	distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY; without even
 *	the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE express or
 *	implied unless required by Canadian Software Standards or International Law and Treaties.
 *	
 *	You should have received a copy of the GNU General Public License along with
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model.
 *	If not, see https://www.gnu.org/licenses/.
 *	
 *	If you wish to modify and use this code without publishing your changes, or integrate
 *	it with proprietary code, please contact Mark Stephen Sobkow for a commercial license
 *	at mark.sobkow@gmail.com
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
import server.markhome.giai.v1_1.internet.internet.*;
import server.markhome.giai.v1_1.secure.secure.*;
import server.markhome.giai.v1_1.secure.secure.jpa.*;
import server.markhome.giai.v1_1.internet.internet.jpa.*;

/*
 *	Java 25 Factory service implementation for SecTentGrp JPA objects.
 */
public class SecureJpaSecTentGrpFactoryService
    implements ISecureSecTentGrpFactory
{
    public BusModelJpaSecTentGrpFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
    public ISecureSecTentGrpHPKey newHPKey() {
        ISecureSecTentGrpHPKey hpkey = new SecureJpaSecTentGrpHPKey();
        return( hpkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecTentGrpHPKey ensureHPKey(ISecureSecTentGrpHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof SecureJpaSecTentGrpHPKey) {
			return( (SecureJpaSecTentGrpHPKey)key );
		}
		else {
			SecureJpaSecTentGrpHPKey mapped = new SecureJpaSecTentGrpHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredSecTentGrpId( key.getRequiredSecTentGrpId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
    public ISecureSecTentGrpByTenantIdxKey newByTenantIdxKey() {
		ISecureSecTentGrpByTenantIdxKey key = new SecureJpaSecTentGrpByTenantIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecTentGrpByTenantIdxKey ensureByTenantIdxKey(ISecureSecTentGrpByTenantIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureJpaSecTentGrpByTenantIdxKey) {
			return( (SecureJpaSecTentGrpByTenantIdxKey)key );
		}
		else {
			SecureJpaSecTentGrpByTenantIdxKey mapped = new SecureJpaSecTentGrpByTenantIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
    public ISecureSecTentGrpByNameIdxKey newByNameIdxKey() {
		ISecureSecTentGrpByNameIdxKey key = new SecureJpaSecTentGrpByNameIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecTentGrpByNameIdxKey ensureByNameIdxKey(ISecureSecTentGrpByNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureJpaSecTentGrpByNameIdxKey) {
			return( (SecureJpaSecTentGrpByNameIdxKey)key );
		}
		else {
			SecureJpaSecTentGrpByNameIdxKey mapped = new SecureJpaSecTentGrpByNameIdxKey();
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
    public ISecureSecTentGrpByUNameIdxKey newByUNameIdxKey() {
		ISecureSecTentGrpByUNameIdxKey key = new SecureJpaSecTentGrpByUNameIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecTentGrpByUNameIdxKey ensureByUNameIdxKey(ISecureSecTentGrpByUNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureJpaSecTentGrpByUNameIdxKey) {
			return( (SecureJpaSecTentGrpByUNameIdxKey)key );
		}
		else {
			SecureJpaSecTentGrpByUNameIdxKey mapped = new SecureJpaSecTentGrpByUNameIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
    public ISecureSecTentGrp newRec() {
        ISecureSecTentGrp rec = new SecureJpaSecTentGrp();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecTentGrp ensureRec(ISecureSecTentGrp rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof SecureJpaSecTentGrp) {
			return( (SecureJpaSecTentGrp)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case ISecureSecTentGrp.CLASS_CODE: {
					SecureJpaSecTentGrp mapped = new SecureJpaSecTentGrp();
					mapped.set(rec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of SecureSecTentGrp",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of SecureSecTentGrp");
			}
		}
	}

    @Override
    public ISecureSecTentGrpH newHRec() {
        ISecureSecTentGrpH hrec = new SecureJpaSecTentGrpH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecTentGrpH ensureHRec(ISecureSecTentGrpH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof SecureJpaSecTentGrpH) {
			return( (SecureJpaSecTentGrpH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case ISecureSecTentGrp.CLASS_CODE: {
					SecureJpaSecTentGrpH mapped = new SecureJpaSecTentGrpH();
					mapped.set(hrec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of SecureSecTentGrp",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of SecureSecTentGrp");
			}
		}
	}
}
