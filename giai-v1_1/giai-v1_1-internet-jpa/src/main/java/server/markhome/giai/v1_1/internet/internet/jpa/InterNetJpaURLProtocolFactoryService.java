
// Description: Java 25 Factory service implementation for URLProtocol JPA objects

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
 *	Java 25 Factory service implementation for URLProtocol JPA objects.
 */
public class InterNetJpaURLProtocolFactoryService
    implements IInterNetURLProtocolFactory
{
    public BusModelJpaURLProtocolFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
    public IInterNetURLProtocolHPKey newHPKey() {
        IInterNetURLProtocolHPKey hpkey = new InterNetJpaURLProtocolHPKey();
        return( hpkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaURLProtocolHPKey ensureHPKey(IInterNetURLProtocolHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof InterNetJpaURLProtocolHPKey) {
			return( (InterNetJpaURLProtocolHPKey)key );
		}
		else {
			InterNetJpaURLProtocolHPKey mapped = new InterNetJpaURLProtocolHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredURLProtocolId( key.getRequiredURLProtocolId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
    public IInterNetURLProtocolByUNameIdxKey newByUNameIdxKey() {
		IInterNetURLProtocolByUNameIdxKey key = new InterNetJpaURLProtocolByUNameIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaURLProtocolByUNameIdxKey ensureByUNameIdxKey(IInterNetURLProtocolByUNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof InterNetJpaURLProtocolByUNameIdxKey) {
			return( (InterNetJpaURLProtocolByUNameIdxKey)key );
		}
		else {
			InterNetJpaURLProtocolByUNameIdxKey mapped = new InterNetJpaURLProtocolByUNameIdxKey();
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
    public IInterNetURLProtocolByIsSecureIdxKey newByIsSecureIdxKey() {
		IInterNetURLProtocolByIsSecureIdxKey key = new InterNetJpaURLProtocolByIsSecureIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaURLProtocolByIsSecureIdxKey ensureByIsSecureIdxKey(IInterNetURLProtocolByIsSecureIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof InterNetJpaURLProtocolByIsSecureIdxKey) {
			return( (InterNetJpaURLProtocolByIsSecureIdxKey)key );
		}
		else {
			InterNetJpaURLProtocolByIsSecureIdxKey mapped = new InterNetJpaURLProtocolByIsSecureIdxKey();
			mapped.setRequiredIsSecure( key.getRequiredIsSecure() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
    public IInterNetURLProtocol newRec() {
        IInterNetURLProtocol rec = new InterNetJpaURLProtocol();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaURLProtocol ensureRec(IInterNetURLProtocol rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof InterNetJpaURLProtocol) {
			return( (InterNetJpaURLProtocol)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IInterNetURLProtocol.CLASS_CODE: {
					InterNetJpaURLProtocol mapped = new InterNetJpaURLProtocol();
					mapped.set(rec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of InterNetURLProtocol",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of InterNetURLProtocol");
			}
		}
	}

    @Override
    public IInterNetURLProtocolH newHRec() {
        IInterNetURLProtocolH hrec = new InterNetJpaURLProtocolH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaURLProtocolH ensureHRec(IInterNetURLProtocolH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof InterNetJpaURLProtocolH) {
			return( (InterNetJpaURLProtocolH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IInterNetURLProtocol.CLASS_CODE: {
					InterNetJpaURLProtocolH mapped = new InterNetJpaURLProtocolH();
					mapped.set(hrec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of InterNetURLProtocol",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of InterNetURLProtocol");
			}
		}
	}
}
