
// Description: Java 25 Factory service implementation for TopProject JPA objects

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
 *	Java 25 Factory service implementation for TopProject JPA objects.
 */
public class InterNetJpaTopProjectFactoryService
    implements IInterNetTopProjectFactory
{
    public InterNetJpaTopProjectFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
    public IInterNetTopProjectHPKey newHPKey() {
        IInterNetTopProjectHPKey hpkey = new InterNetJpaTopProjectHPKey();
        return( hpkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaTopProjectHPKey ensureHPKey(IInterNetTopProjectHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof InterNetJpaTopProjectHPKey) {
			return( (InterNetJpaTopProjectHPKey)key );
		}
		else {
			InterNetJpaTopProjectHPKey mapped = new InterNetJpaTopProjectHPKey();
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
    public IInterNetTopProjectByTenantIdxKey newByTenantIdxKey() {
		IInterNetTopProjectByTenantIdxKey key = new InterNetJpaTopProjectByTenantIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaTopProjectByTenantIdxKey ensureByTenantIdxKey(IInterNetTopProjectByTenantIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof InterNetJpaTopProjectByTenantIdxKey) {
			return( (InterNetJpaTopProjectByTenantIdxKey)key );
		}
		else {
			InterNetJpaTopProjectByTenantIdxKey mapped = new InterNetJpaTopProjectByTenantIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
    public IInterNetTopProjectByTopDomainIdxKey newByTopDomainIdxKey() {
		IInterNetTopProjectByTopDomainIdxKey key = new InterNetJpaTopProjectByTopDomainIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaTopProjectByTopDomainIdxKey ensureByTopDomainIdxKey(IInterNetTopProjectByTopDomainIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof InterNetJpaTopProjectByTopDomainIdxKey) {
			return( (InterNetJpaTopProjectByTopDomainIdxKey)key );
		}
		else {
			InterNetJpaTopProjectByTopDomainIdxKey mapped = new InterNetJpaTopProjectByTopDomainIdxKey();
			mapped.setRequiredTopDomainId( key.getRequiredTopDomainId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
    public IInterNetTopProjectByNameIdxKey newByNameIdxKey() {
		IInterNetTopProjectByNameIdxKey key = new InterNetJpaTopProjectByNameIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaTopProjectByNameIdxKey ensureByNameIdxKey(IInterNetTopProjectByNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof InterNetJpaTopProjectByNameIdxKey) {
			return( (InterNetJpaTopProjectByNameIdxKey)key );
		}
		else {
			InterNetJpaTopProjectByNameIdxKey mapped = new InterNetJpaTopProjectByNameIdxKey();
			mapped.setRequiredTopDomainId( key.getRequiredTopDomainId() );
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
    public IInterNetTopProject newRec() {
        IInterNetTopProject rec = new InterNetJpaTopProject();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaTopProject ensureRec(IInterNetTopProject rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof InterNetJpaTopProject) {
			return( (InterNetJpaTopProject)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IInterNetTopProject.CLASS_CODE: {
					InterNetJpaTopProject mapped = new InterNetJpaTopProject();
					mapped.set(rec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of InterNetTopProject",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of InterNetTopProject");
			}
		}
	}

    @Override
    public IInterNetTopProjectH newHRec() {
        IInterNetTopProjectH hrec = new InterNetJpaTopProjectH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaTopProjectH ensureHRec(IInterNetTopProjectH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof InterNetJpaTopProjectH) {
			return( (InterNetJpaTopProjectH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IInterNetTopProject.CLASS_CODE: {
					InterNetJpaTopProjectH mapped = new InterNetJpaTopProjectH();
					mapped.set(hrec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of InterNetTopProject",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of InterNetTopProject");
			}
		}
	}
}
