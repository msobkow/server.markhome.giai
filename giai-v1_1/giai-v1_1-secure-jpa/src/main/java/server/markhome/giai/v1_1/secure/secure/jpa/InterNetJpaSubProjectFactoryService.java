
// Description: Java 25 Factory service implementation for SubProject JPA objects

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
 *	Java 25 Factory service implementation for SubProject JPA objects.
 */
public class InterNetJpaSubProjectFactoryService
    implements IInterNetSubProjectFactory
{
    public InterNetJpaSubProjectFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
    public IInterNetSubProjectHPKey newHPKey() {
        IInterNetSubProjectHPKey hpkey = new InterNetJpaSubProjectHPKey();
        return( hpkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaSubProjectHPKey ensureHPKey(IInterNetSubProjectHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof InterNetJpaSubProjectHPKey) {
			return( (InterNetJpaSubProjectHPKey)key );
		}
		else {
			InterNetJpaSubProjectHPKey mapped = new InterNetJpaSubProjectHPKey();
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
    public IInterNetSubProjectByTenantIdxKey newByTenantIdxKey() {
		IInterNetSubProjectByTenantIdxKey key = new InterNetJpaSubProjectByTenantIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaSubProjectByTenantIdxKey ensureByTenantIdxKey(IInterNetSubProjectByTenantIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof InterNetJpaSubProjectByTenantIdxKey) {
			return( (InterNetJpaSubProjectByTenantIdxKey)key );
		}
		else {
			InterNetJpaSubProjectByTenantIdxKey mapped = new InterNetJpaSubProjectByTenantIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
    public IInterNetSubProjectByTopProjectIdxKey newByTopProjectIdxKey() {
		IInterNetSubProjectByTopProjectIdxKey key = new InterNetJpaSubProjectByTopProjectIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaSubProjectByTopProjectIdxKey ensureByTopProjectIdxKey(IInterNetSubProjectByTopProjectIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof InterNetJpaSubProjectByTopProjectIdxKey) {
			return( (InterNetJpaSubProjectByTopProjectIdxKey)key );
		}
		else {
			InterNetJpaSubProjectByTopProjectIdxKey mapped = new InterNetJpaSubProjectByTopProjectIdxKey();
			mapped.setRequiredTopProjectId( key.getRequiredTopProjectId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
    public IInterNetSubProjectByNameIdxKey newByNameIdxKey() {
		IInterNetSubProjectByNameIdxKey key = new InterNetJpaSubProjectByNameIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaSubProjectByNameIdxKey ensureByNameIdxKey(IInterNetSubProjectByNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof InterNetJpaSubProjectByNameIdxKey) {
			return( (InterNetJpaSubProjectByNameIdxKey)key );
		}
		else {
			InterNetJpaSubProjectByNameIdxKey mapped = new InterNetJpaSubProjectByNameIdxKey();
			mapped.setRequiredTopProjectId( key.getRequiredTopProjectId() );
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
    public IInterNetSubProject newRec() {
        IInterNetSubProject rec = new InterNetJpaSubProject();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaSubProject ensureRec(IInterNetSubProject rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof InterNetJpaSubProject) {
			return( (InterNetJpaSubProject)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IInterNetSubProject.CLASS_CODE: {
					InterNetJpaSubProject mapped = new InterNetJpaSubProject();
					mapped.set(rec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of InterNetSubProject",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of InterNetSubProject");
			}
		}
	}

    @Override
    public IInterNetSubProjectH newHRec() {
        IInterNetSubProjectH hrec = new InterNetJpaSubProjectH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaSubProjectH ensureHRec(IInterNetSubProjectH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof InterNetJpaSubProjectH) {
			return( (InterNetJpaSubProjectH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IInterNetSubProject.CLASS_CODE: {
					InterNetJpaSubProjectH mapped = new InterNetJpaSubProjectH();
					mapped.set(hrec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of InterNetSubProject",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of InterNetSubProject");
			}
		}
	}
}
