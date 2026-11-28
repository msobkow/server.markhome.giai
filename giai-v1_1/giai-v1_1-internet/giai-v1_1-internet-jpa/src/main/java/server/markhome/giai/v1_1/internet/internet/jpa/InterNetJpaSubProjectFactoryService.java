
// Description: Java 25 Factory service implementation for SubProject JPA objects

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
 *	Java 25 Factory service implementation for SubProject JPA objects.
 */
public class InterNetJpaSubProjectFactoryService
    implements IInterNetSubProjectFactory
{
    public BusModelJpaSubProjectFactoryService() { }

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
