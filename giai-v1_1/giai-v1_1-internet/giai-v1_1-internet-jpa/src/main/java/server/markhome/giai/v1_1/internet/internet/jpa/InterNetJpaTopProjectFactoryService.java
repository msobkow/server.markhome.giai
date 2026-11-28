
// Description: Java 25 Factory service implementation for TopProject JPA objects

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

package server.markhome.giai.v1_1.internet.internet.jpa;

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
import server.markhome.giai.v1_1.internet.internet.*;
import server.markhome.giai.v1_1.secure.secure.jpa.*;
import server.markhome.giai.v1_1.internet.internet.jpa.*;

/*
 *	Java 25 Factory service implementation for TopProject JPA objects.
 */
public class InterNetJpaTopProjectFactoryService
    implements IInterNetTopProjectFactory
{
    public BusModelJpaTopProjectFactoryService() { }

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
