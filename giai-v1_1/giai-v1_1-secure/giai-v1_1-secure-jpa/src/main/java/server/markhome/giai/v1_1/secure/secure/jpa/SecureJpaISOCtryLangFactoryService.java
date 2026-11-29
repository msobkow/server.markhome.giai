
// Description: Java 25 Factory service implementation for ISOCtryLang JPA objects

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
import server.markhome.giai.v1_1.internet.internet.*;
import server.markhome.giai.v1_1.secure.secure.*;
import server.markhome.giai.v1_1.secure.secure.jpa.*;
import server.markhome.giai.v1_1.internet.internet.jpa.*;

/*
 *	Java 25 Factory service implementation for ISOCtryLang JPA objects.
 */
public class SecureJpaISOCtryLangFactoryService
    implements ISecureISOCtryLangFactory
{
    public BusModelJpaISOCtryLangFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
    public ISecureISOCtryLangPKey newPKey() {
        ISecureISOCtryLangPKey pkey = new SecureJpaISOCtryLangPKey();
        return( pkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaISOCtryLangPKey ensurePKey(ISecureISOCtryLangPKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureJpaISOCtryLangPKey) {
			return( (SecureJpaISOCtryLangPKey)key );
		}
		else {
			SecureJpaISOCtryLangPKey mapped = new SecureJpaISOCtryLangPKey();
			mapped.setRequiredISOCtryId( key.getRequiredISOCtryId() );
			mapped.setRequiredISOLangId( key.getRequiredISOLangId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
    public ISecureISOCtryLangHPKey newHPKey() {
        ISecureISOCtryLangHPKey hpkey = new SecureJpaISOCtryLangHPKey();
        return( hpkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaISOCtryLangHPKey ensureHPKey(ISecureISOCtryLangHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof SecureJpaISOCtryLangHPKey) {
			return( (SecureJpaISOCtryLangHPKey)key );
		}
		else {
			SecureJpaISOCtryLangHPKey mapped = new SecureJpaISOCtryLangHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredISOCtryId( key.getRequiredISOCtryId() );
			mapped.setRequiredISOLangId( key.getRequiredISOLangId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
    public ISecureISOCtryLangByCtryIdxKey newByCtryIdxKey() {
		ISecureISOCtryLangByCtryIdxKey key = new SecureJpaISOCtryLangByCtryIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaISOCtryLangByCtryIdxKey ensureByCtryIdxKey(ISecureISOCtryLangByCtryIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureJpaISOCtryLangByCtryIdxKey) {
			return( (SecureJpaISOCtryLangByCtryIdxKey)key );
		}
		else {
			SecureJpaISOCtryLangByCtryIdxKey mapped = new SecureJpaISOCtryLangByCtryIdxKey();
			mapped.setRequiredISOCtryId( key.getRequiredISOCtryId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
    public ISecureISOCtryLangByLangIdxKey newByLangIdxKey() {
		ISecureISOCtryLangByLangIdxKey key = new SecureJpaISOCtryLangByLangIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaISOCtryLangByLangIdxKey ensureByLangIdxKey(ISecureISOCtryLangByLangIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureJpaISOCtryLangByLangIdxKey) {
			return( (SecureJpaISOCtryLangByLangIdxKey)key );
		}
		else {
			SecureJpaISOCtryLangByLangIdxKey mapped = new SecureJpaISOCtryLangByLangIdxKey();
			mapped.setRequiredISOLangId( key.getRequiredISOLangId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
    public ISecureISOCtryLang newRec() {
        ISecureISOCtryLang rec = new SecureJpaISOCtryLang();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaISOCtryLang ensureRec(ISecureISOCtryLang rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof SecureJpaISOCtryLang) {
			return( (SecureJpaISOCtryLang)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case ISecureISOCtryLang.CLASS_CODE: {
					SecureJpaISOCtryLang mapped = new SecureJpaISOCtryLang();
					mapped.set(rec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of SecureISOCtryLang",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of SecureISOCtryLang");
			}
		}
	}

    @Override
    public ISecureISOCtryLangH newHRec() {
        ISecureISOCtryLangH hrec = new SecureJpaISOCtryLangH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaISOCtryLangH ensureHRec(ISecureISOCtryLangH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof SecureJpaISOCtryLangH) {
			return( (SecureJpaISOCtryLangH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case ISecureISOCtryLang.CLASS_CODE: {
					SecureJpaISOCtryLangH mapped = new SecureJpaISOCtryLangH();
					mapped.set(hrec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of SecureISOCtryLang",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of SecureISOCtryLang");
			}
		}
	}
}
