
// Description: Java 25 Factory service implementation for MimeType JPA objects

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
 *	Java 25 Factory service implementation for MimeType JPA objects.
 */
public class InterNetJpaMimeTypeFactoryService
    implements IInterNetMimeTypeFactory
{
    public InterNetJpaMimeTypeFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
    public IInterNetMimeTypeHPKey newHPKey() {
        IInterNetMimeTypeHPKey hpkey = new InterNetJpaMimeTypeHPKey();
        return( hpkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaMimeTypeHPKey ensureHPKey(IInterNetMimeTypeHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof InterNetJpaMimeTypeHPKey) {
			return( (InterNetJpaMimeTypeHPKey)key );
		}
		else {
			InterNetJpaMimeTypeHPKey mapped = new InterNetJpaMimeTypeHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredMimeTypeId( key.getRequiredMimeTypeId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
    public IInterNetMimeTypeByUNameIdxKey newByUNameIdxKey() {
		IInterNetMimeTypeByUNameIdxKey key = new InterNetJpaMimeTypeByUNameIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaMimeTypeByUNameIdxKey ensureByUNameIdxKey(IInterNetMimeTypeByUNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof InterNetJpaMimeTypeByUNameIdxKey) {
			return( (InterNetJpaMimeTypeByUNameIdxKey)key );
		}
		else {
			InterNetJpaMimeTypeByUNameIdxKey mapped = new InterNetJpaMimeTypeByUNameIdxKey();
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
    public IInterNetMimeType newRec() {
        IInterNetMimeType rec = new InterNetJpaMimeType();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaMimeType ensureRec(IInterNetMimeType rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof InterNetJpaMimeType) {
			return( (InterNetJpaMimeType)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IInterNetMimeType.CLASS_CODE: {
					InterNetJpaMimeType mapped = new InterNetJpaMimeType();
					mapped.set(rec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of InterNetMimeType",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of InterNetMimeType");
			}
		}
	}

    @Override
    public IInterNetMimeTypeH newHRec() {
        IInterNetMimeTypeH hrec = new InterNetJpaMimeTypeH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaMimeTypeH ensureHRec(IInterNetMimeTypeH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof InterNetJpaMimeTypeH) {
			return( (InterNetJpaMimeTypeH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IInterNetMimeType.CLASS_CODE: {
					InterNetJpaMimeTypeH mapped = new InterNetJpaMimeTypeH();
					mapped.set(hrec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of InterNetMimeType",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of InterNetMimeType");
			}
		}
	}
}
