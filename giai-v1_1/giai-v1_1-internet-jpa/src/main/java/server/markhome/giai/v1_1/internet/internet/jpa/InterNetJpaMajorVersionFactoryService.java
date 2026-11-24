
// Description: Java 25 Factory service implementation for MajorVersion JPA objects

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
 *	Java 25 Factory service implementation for MajorVersion JPA objects.
 */
public class InterNetJpaMajorVersionFactoryService
    implements IInterNetMajorVersionFactory
{
    public BusModelJpaMajorVersionFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
    public IInterNetMajorVersionHPKey newHPKey() {
        IInterNetMajorVersionHPKey hpkey = new InterNetJpaMajorVersionHPKey();
        return( hpkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaMajorVersionHPKey ensureHPKey(IInterNetMajorVersionHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof InterNetJpaMajorVersionHPKey) {
			return( (InterNetJpaMajorVersionHPKey)key );
		}
		else {
			InterNetJpaMajorVersionHPKey mapped = new InterNetJpaMajorVersionHPKey();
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
    public IInterNetMajorVersionByTenantIdxKey newByTenantIdxKey() {
		IInterNetMajorVersionByTenantIdxKey key = new InterNetJpaMajorVersionByTenantIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaMajorVersionByTenantIdxKey ensureByTenantIdxKey(IInterNetMajorVersionByTenantIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof InterNetJpaMajorVersionByTenantIdxKey) {
			return( (InterNetJpaMajorVersionByTenantIdxKey)key );
		}
		else {
			InterNetJpaMajorVersionByTenantIdxKey mapped = new InterNetJpaMajorVersionByTenantIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
    public IInterNetMajorVersionBySubProjectIdxKey newBySubProjectIdxKey() {
		IInterNetMajorVersionBySubProjectIdxKey key = new InterNetJpaMajorVersionBySubProjectIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaMajorVersionBySubProjectIdxKey ensureBySubProjectIdxKey(IInterNetMajorVersionBySubProjectIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof InterNetJpaMajorVersionBySubProjectIdxKey) {
			return( (InterNetJpaMajorVersionBySubProjectIdxKey)key );
		}
		else {
			InterNetJpaMajorVersionBySubProjectIdxKey mapped = new InterNetJpaMajorVersionBySubProjectIdxKey();
			mapped.setRequiredSubProjectId( key.getRequiredSubProjectId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
    public IInterNetMajorVersionByNameIdxKey newByNameIdxKey() {
		IInterNetMajorVersionByNameIdxKey key = new InterNetJpaMajorVersionByNameIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaMajorVersionByNameIdxKey ensureByNameIdxKey(IInterNetMajorVersionByNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof InterNetJpaMajorVersionByNameIdxKey) {
			return( (InterNetJpaMajorVersionByNameIdxKey)key );
		}
		else {
			InterNetJpaMajorVersionByNameIdxKey mapped = new InterNetJpaMajorVersionByNameIdxKey();
			mapped.setRequiredSubProjectId( key.getRequiredSubProjectId() );
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
    public IInterNetMajorVersion newRec() {
        IInterNetMajorVersion rec = new InterNetJpaMajorVersion();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaMajorVersion ensureRec(IInterNetMajorVersion rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof InterNetJpaMajorVersion) {
			return( (InterNetJpaMajorVersion)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IInterNetMajorVersion.CLASS_CODE: {
					InterNetJpaMajorVersion mapped = new InterNetJpaMajorVersion();
					mapped.set(rec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of InterNetMajorVersion",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of InterNetMajorVersion");
			}
		}
	}

    @Override
    public IInterNetMajorVersionH newHRec() {
        IInterNetMajorVersionH hrec = new InterNetJpaMajorVersionH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaMajorVersionH ensureHRec(IInterNetMajorVersionH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof InterNetJpaMajorVersionH) {
			return( (InterNetJpaMajorVersionH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IInterNetMajorVersion.CLASS_CODE: {
					InterNetJpaMajorVersionH mapped = new InterNetJpaMajorVersionH();
					mapped.set(hrec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of InterNetMajorVersion",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of InterNetMajorVersion");
			}
		}
	}
}
