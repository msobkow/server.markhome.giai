
// Description: Java 25 Factory service implementation for Tld JPA objects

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
 *	Java 25 Factory service implementation for Tld JPA objects.
 */
public class InterNetJpaTldFactoryService
    implements IInterNetTldFactory
{
    public InterNetJpaTldFactoryService() { }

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
