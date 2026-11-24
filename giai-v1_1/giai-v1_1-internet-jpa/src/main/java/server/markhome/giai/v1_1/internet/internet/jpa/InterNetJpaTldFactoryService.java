
// Description: Java 25 Factory service implementation for Tld JPA objects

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
 *	Java 25 Factory service implementation for Tld JPA objects.
 */
public class InterNetJpaTldFactoryService
    implements IInterNetTldFactory
{
    public BusModelJpaTldFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
    public IInterNetTldHPKey newHPKey() {
        IInterNetTldHPKey hpkey = new InterNetJpaTldHPKey();
        return( hpkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaTldHPKey ensureHPKey(IInterNetTldHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof InterNetJpaTldHPKey) {
			return( (InterNetJpaTldHPKey)key );
		}
		else {
			InterNetJpaTldHPKey mapped = new InterNetJpaTldHPKey();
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
    public IInterNetTldByTenantIdxKey newByTenantIdxKey() {
		IInterNetTldByTenantIdxKey key = new InterNetJpaTldByTenantIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaTldByTenantIdxKey ensureByTenantIdxKey(IInterNetTldByTenantIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof InterNetJpaTldByTenantIdxKey) {
			return( (InterNetJpaTldByTenantIdxKey)key );
		}
		else {
			InterNetJpaTldByTenantIdxKey mapped = new InterNetJpaTldByTenantIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
    public IInterNetTldByNameIdxKey newByNameIdxKey() {
		IInterNetTldByNameIdxKey key = new InterNetJpaTldByNameIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaTldByNameIdxKey ensureByNameIdxKey(IInterNetTldByNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof InterNetJpaTldByNameIdxKey) {
			return( (InterNetJpaTldByNameIdxKey)key );
		}
		else {
			InterNetJpaTldByNameIdxKey mapped = new InterNetJpaTldByNameIdxKey();
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
    public IInterNetTld newRec() {
        IInterNetTld rec = new InterNetJpaTld();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaTld ensureRec(IInterNetTld rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof InterNetJpaTld) {
			return( (InterNetJpaTld)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IInterNetTld.CLASS_CODE: {
					InterNetJpaTld mapped = new InterNetJpaTld();
					mapped.set(rec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of InterNetTld",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of InterNetTld");
			}
		}
	}

    @Override
    public IInterNetTldH newHRec() {
        IInterNetTldH hrec = new InterNetJpaTldH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaTldH ensureHRec(IInterNetTldH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof InterNetJpaTldH) {
			return( (InterNetJpaTldH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IInterNetTld.CLASS_CODE: {
					InterNetJpaTldH mapped = new InterNetJpaTldH();
					mapped.set(hrec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of InterNetTld",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of InterNetTld");
			}
		}
	}
}
