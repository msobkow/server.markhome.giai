
// Description: Java 25 Factory service implementation for License JPA objects

/*
 *	server.markhome.giai.InterNet
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation Internet Essentials
 *	
 *	This file is part of Guided Intelligence Architecture Implementation.
 *	
 *	Licensed under the Apache License, Version 2.0 (the "License"); you may not use this
 *	file except in compliance with the License.  You may obtain a copy of the License at
 *	
 *	http://www.apache.org/licenses/LICENSE-2.0
 *	
 *	Guided Intelligence Architecture Implementation InterNet Essentials is distributed in
 *	the hope that it will be useful, but WITHOUT ANY WARRANTY; without even the implied
 *	warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE express or implied unless
 *	required by Canadian Software Standards or International Law or Treaties.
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
import server.markhome.giai.v1_1.secure.secure.*;
import server.markhome.giai.v1_1.secure.secure.jpa.*;

/*
 *	Java 25 Factory service implementation for License JPA objects.
 */
public class InterNetJpaLicenseFactoryService
    implements IInterNetLicenseFactory
{
    public InterNetJpaLicenseFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
    public IInterNetLicenseHPKey newHPKey() {
        IInterNetLicenseHPKey hpkey = new InterNetJpaLicenseHPKey();
        return( hpkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaLicenseHPKey ensureHPKey(IInterNetLicenseHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof InterNetJpaLicenseHPKey) {
			return( (InterNetJpaLicenseHPKey)key );
		}
		else {
			InterNetJpaLicenseHPKey mapped = new InterNetJpaLicenseHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredId( key.getRequiredId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
    public IInterNetLicenseByLicnTenantIdxKey newByLicnTenantIdxKey() {
		IInterNetLicenseByLicnTenantIdxKey key = new InterNetJpaLicenseByLicnTenantIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaLicenseByLicnTenantIdxKey ensureByLicnTenantIdxKey(IInterNetLicenseByLicnTenantIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof InterNetJpaLicenseByLicnTenantIdxKey) {
			return( (InterNetJpaLicenseByLicnTenantIdxKey)key );
		}
		else {
			InterNetJpaLicenseByLicnTenantIdxKey mapped = new InterNetJpaLicenseByLicnTenantIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
    public IInterNetLicenseByDomainIdxKey newByDomainIdxKey() {
		IInterNetLicenseByDomainIdxKey key = new InterNetJpaLicenseByDomainIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaLicenseByDomainIdxKey ensureByDomainIdxKey(IInterNetLicenseByDomainIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof InterNetJpaLicenseByDomainIdxKey) {
			return( (InterNetJpaLicenseByDomainIdxKey)key );
		}
		else {
			InterNetJpaLicenseByDomainIdxKey mapped = new InterNetJpaLicenseByDomainIdxKey();
			mapped.setRequiredTopDomainId( key.getRequiredTopDomainId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
    public IInterNetLicenseByUNameIdxKey newByUNameIdxKey() {
		IInterNetLicenseByUNameIdxKey key = new InterNetJpaLicenseByUNameIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaLicenseByUNameIdxKey ensureByUNameIdxKey(IInterNetLicenseByUNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof InterNetJpaLicenseByUNameIdxKey) {
			return( (InterNetJpaLicenseByUNameIdxKey)key );
		}
		else {
			InterNetJpaLicenseByUNameIdxKey mapped = new InterNetJpaLicenseByUNameIdxKey();
			mapped.setRequiredTopDomainId( key.getRequiredTopDomainId() );
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
    public IInterNetLicense newRec() {
        IInterNetLicense rec = new InterNetJpaLicense();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaLicense ensureRec(IInterNetLicense rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof InterNetJpaLicense) {
			return( (InterNetJpaLicense)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IInterNetLicense.CLASS_CODE: {
					InterNetJpaLicense mapped = new InterNetJpaLicense();
					mapped.set(rec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of InterNetLicense",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of InterNetLicense");
			}
		}
	}

    @Override
    public IInterNetLicenseH newHRec() {
        IInterNetLicenseH hrec = new InterNetJpaLicenseH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaLicenseH ensureHRec(IInterNetLicenseH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof InterNetJpaLicenseH) {
			return( (InterNetJpaLicenseH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IInterNetLicense.CLASS_CODE: {
					InterNetJpaLicenseH mapped = new InterNetJpaLicenseH();
					mapped.set(hrec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of InterNetLicense",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of InterNetLicense");
			}
		}
	}
}
