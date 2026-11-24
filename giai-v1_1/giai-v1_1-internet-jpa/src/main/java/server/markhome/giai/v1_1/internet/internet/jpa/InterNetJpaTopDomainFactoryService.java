
// Description: Java 25 Factory service implementation for TopDomain JPA objects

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
 *	Java 25 Factory service implementation for TopDomain JPA objects.
 */
public class InterNetJpaTopDomainFactoryService
    implements IInterNetTopDomainFactory
{
    public BusModelJpaTopDomainFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
    public IInterNetTopDomainHPKey newHPKey() {
        IInterNetTopDomainHPKey hpkey = new InterNetJpaTopDomainHPKey();
        return( hpkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaTopDomainHPKey ensureHPKey(IInterNetTopDomainHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof InterNetJpaTopDomainHPKey) {
			return( (InterNetJpaTopDomainHPKey)key );
		}
		else {
			InterNetJpaTopDomainHPKey mapped = new InterNetJpaTopDomainHPKey();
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
    public IInterNetTopDomainByTenantIdxKey newByTenantIdxKey() {
		IInterNetTopDomainByTenantIdxKey key = new InterNetJpaTopDomainByTenantIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaTopDomainByTenantIdxKey ensureByTenantIdxKey(IInterNetTopDomainByTenantIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof InterNetJpaTopDomainByTenantIdxKey) {
			return( (InterNetJpaTopDomainByTenantIdxKey)key );
		}
		else {
			InterNetJpaTopDomainByTenantIdxKey mapped = new InterNetJpaTopDomainByTenantIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
    public IInterNetTopDomainByTldIdxKey newByTldIdxKey() {
		IInterNetTopDomainByTldIdxKey key = new InterNetJpaTopDomainByTldIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaTopDomainByTldIdxKey ensureByTldIdxKey(IInterNetTopDomainByTldIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof InterNetJpaTopDomainByTldIdxKey) {
			return( (InterNetJpaTopDomainByTldIdxKey)key );
		}
		else {
			InterNetJpaTopDomainByTldIdxKey mapped = new InterNetJpaTopDomainByTldIdxKey();
			mapped.setRequiredTldId( key.getRequiredTldId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
    public IInterNetTopDomainByNameIdxKey newByNameIdxKey() {
		IInterNetTopDomainByNameIdxKey key = new InterNetJpaTopDomainByNameIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaTopDomainByNameIdxKey ensureByNameIdxKey(IInterNetTopDomainByNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof InterNetJpaTopDomainByNameIdxKey) {
			return( (InterNetJpaTopDomainByNameIdxKey)key );
		}
		else {
			InterNetJpaTopDomainByNameIdxKey mapped = new InterNetJpaTopDomainByNameIdxKey();
			mapped.setRequiredTldId( key.getRequiredTldId() );
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
    public IInterNetTopDomain newRec() {
        IInterNetTopDomain rec = new InterNetJpaTopDomain();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaTopDomain ensureRec(IInterNetTopDomain rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof InterNetJpaTopDomain) {
			return( (InterNetJpaTopDomain)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IInterNetTopDomain.CLASS_CODE: {
					InterNetJpaTopDomain mapped = new InterNetJpaTopDomain();
					mapped.set(rec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of InterNetTopDomain",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of InterNetTopDomain");
			}
		}
	}

    @Override
    public IInterNetTopDomainH newHRec() {
        IInterNetTopDomainH hrec = new InterNetJpaTopDomainH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaTopDomainH ensureHRec(IInterNetTopDomainH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof InterNetJpaTopDomainH) {
			return( (InterNetJpaTopDomainH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IInterNetTopDomain.CLASS_CODE: {
					InterNetJpaTopDomainH mapped = new InterNetJpaTopDomainH();
					mapped.set(hrec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of InterNetTopDomain",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of InterNetTopDomain");
			}
		}
	}
}
