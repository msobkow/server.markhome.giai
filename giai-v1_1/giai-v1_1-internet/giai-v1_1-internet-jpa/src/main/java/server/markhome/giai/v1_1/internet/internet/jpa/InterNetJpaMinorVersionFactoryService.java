
// Description: Java 25 Factory service implementation for MinorVersion JPA objects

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
 *	Java 25 Factory service implementation for MinorVersion JPA objects.
 */
public class InterNetJpaMinorVersionFactoryService
    implements IInterNetMinorVersionFactory
{
    public BusModelJpaMinorVersionFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
    public IInterNetMinorVersionHPKey newHPKey() {
        IInterNetMinorVersionHPKey hpkey = new InterNetJpaMinorVersionHPKey();
        return( hpkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaMinorVersionHPKey ensureHPKey(IInterNetMinorVersionHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof InterNetJpaMinorVersionHPKey) {
			return( (InterNetJpaMinorVersionHPKey)key );
		}
		else {
			InterNetJpaMinorVersionHPKey mapped = new InterNetJpaMinorVersionHPKey();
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
    public IInterNetMinorVersionByTenantIdxKey newByTenantIdxKey() {
		IInterNetMinorVersionByTenantIdxKey key = new InterNetJpaMinorVersionByTenantIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaMinorVersionByTenantIdxKey ensureByTenantIdxKey(IInterNetMinorVersionByTenantIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof InterNetJpaMinorVersionByTenantIdxKey) {
			return( (InterNetJpaMinorVersionByTenantIdxKey)key );
		}
		else {
			InterNetJpaMinorVersionByTenantIdxKey mapped = new InterNetJpaMinorVersionByTenantIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
    public IInterNetMinorVersionByMajorVerIdxKey newByMajorVerIdxKey() {
		IInterNetMinorVersionByMajorVerIdxKey key = new InterNetJpaMinorVersionByMajorVerIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaMinorVersionByMajorVerIdxKey ensureByMajorVerIdxKey(IInterNetMinorVersionByMajorVerIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof InterNetJpaMinorVersionByMajorVerIdxKey) {
			return( (InterNetJpaMinorVersionByMajorVerIdxKey)key );
		}
		else {
			InterNetJpaMinorVersionByMajorVerIdxKey mapped = new InterNetJpaMinorVersionByMajorVerIdxKey();
			mapped.setRequiredMajorVersionId( key.getRequiredMajorVersionId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
    public IInterNetMinorVersionByNameIdxKey newByNameIdxKey() {
		IInterNetMinorVersionByNameIdxKey key = new InterNetJpaMinorVersionByNameIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaMinorVersionByNameIdxKey ensureByNameIdxKey(IInterNetMinorVersionByNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof InterNetJpaMinorVersionByNameIdxKey) {
			return( (InterNetJpaMinorVersionByNameIdxKey)key );
		}
		else {
			InterNetJpaMinorVersionByNameIdxKey mapped = new InterNetJpaMinorVersionByNameIdxKey();
			mapped.setRequiredMajorVersionId( key.getRequiredMajorVersionId() );
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
    public IInterNetMinorVersion newRec() {
        IInterNetMinorVersion rec = new InterNetJpaMinorVersion();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaMinorVersion ensureRec(IInterNetMinorVersion rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof InterNetJpaMinorVersion) {
			return( (InterNetJpaMinorVersion)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IInterNetMinorVersion.CLASS_CODE: {
					InterNetJpaMinorVersion mapped = new InterNetJpaMinorVersion();
					mapped.set(rec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of InterNetMinorVersion",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of InterNetMinorVersion");
			}
		}
	}

    @Override
    public IInterNetMinorVersionH newHRec() {
        IInterNetMinorVersionH hrec = new InterNetJpaMinorVersionH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaMinorVersionH ensureHRec(IInterNetMinorVersionH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof InterNetJpaMinorVersionH) {
			return( (InterNetJpaMinorVersionH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IInterNetMinorVersion.CLASS_CODE: {
					InterNetJpaMinorVersionH mapped = new InterNetJpaMinorVersionH();
					mapped.set(hrec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of InterNetMinorVersion",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of InterNetMinorVersion");
			}
		}
	}
}
