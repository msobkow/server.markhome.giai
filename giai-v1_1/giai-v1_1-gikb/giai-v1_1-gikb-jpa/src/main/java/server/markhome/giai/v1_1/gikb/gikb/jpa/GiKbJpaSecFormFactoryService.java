
// Description: Java 25 Factory service implementation for SecForm JPA objects

/*
 *	server.markhome.giai.GiKb
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation 1.1 Fractal GiKb
 *	
 *	Copyright 2016-2027 Mark Stephen Sobkow
 *	
 *	This file is part of the Guided Intelligence Architecture Implementation 1.1 Fractal GiKb.
 *	
 *	Guided Intelligence Architecture Implementation Fractal GiKb is available under dual commercial
 *	license from Mark Stephen Sobkow, or under the terms of the GNU General Public License, Version 3
 *	or later with classpath exception.
 *	
 *	Yorkton Code Fractal GiKb is free software: you can redistribute it and/or
 *	modify it under the terms of the GNU General Public License as published by the Free
 *	Software Foundation, either version 3 of the License, or (at your option) any later version.
 *	
 *	Guided Intelligence Architecture Implementation Fractal GiKb is distributed in the hope that it will be useful,
 *	but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A
 *	PARTICULAR PURPOSE express or implied unless required by Canadian Software Standards or
 *	International Law and Treaties.
 *	
 *	You should have received a copy of the GNU General Public License along with
 *	Guided Intelligence Architecture Implementation Fractal GiKb.  If not, see https://www.gnu.org/licenses/.
 *	
 *	If you wish to modify and use this code without publishing your changes,
 *	or integrate it with proprietary code, please contact Mark Stephen Sobkow
 *	for a commercial license at mark.sobkow@gmail.com
 */

package server.markhome.giai.v1_1.gikb.gikb.jpa;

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
import server.markhome.giai.v1_1.gikb.gikb.*;

/*
 *	Java 25 Factory service implementation for SecForm JPA objects.
 */
public class GiKbJpaSecFormFactoryService
    implements IGiKbSecFormFactory
{
    public GiKbJpaSecFormFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecFormPKey newPKey() {
        IGiKbSecFormPKey pkey = new GiKbJpaSecFormPKey();
        return( pkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecFormPKey ensurePKey(IGiKbSecFormPKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaSecFormPKey) {
			return( (GiKbJpaSecFormPKey)key );
		}
		else {
			GiKbJpaSecFormPKey mapped = new GiKbJpaSecFormPKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredSecFormId( key.getRequiredSecFormId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecFormHPKey newHPKey() {
        IGiKbSecFormHPKey hpkey = new GiKbJpaSecFormHPKey();
        return( hpkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecFormHPKey ensureHPKey(IGiKbSecFormHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof GiKbJpaSecFormHPKey) {
			return( (GiKbJpaSecFormHPKey)key );
		}
		else {
			GiKbJpaSecFormHPKey mapped = new GiKbJpaSecFormHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredSecFormId( key.getRequiredSecFormId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecFormByClusterIdxKey newByClusterIdxKey() {
		IGiKbSecFormByClusterIdxKey key = new GiKbJpaSecFormByClusterIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecFormByClusterIdxKey ensureByClusterIdxKey(IGiKbSecFormByClusterIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaSecFormByClusterIdxKey) {
			return( (GiKbJpaSecFormByClusterIdxKey)key );
		}
		else {
			GiKbJpaSecFormByClusterIdxKey mapped = new GiKbJpaSecFormByClusterIdxKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecFormBySecAppIdxKey newBySecAppIdxKey() {
		IGiKbSecFormBySecAppIdxKey key = new GiKbJpaSecFormBySecAppIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecFormBySecAppIdxKey ensureBySecAppIdxKey(IGiKbSecFormBySecAppIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaSecFormBySecAppIdxKey) {
			return( (GiKbJpaSecFormBySecAppIdxKey)key );
		}
		else {
			GiKbJpaSecFormBySecAppIdxKey mapped = new GiKbJpaSecFormBySecAppIdxKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredSecAppId( key.getRequiredSecAppId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecFormByUJEEServletIdxKey newByUJEEServletIdxKey() {
		IGiKbSecFormByUJEEServletIdxKey key = new GiKbJpaSecFormByUJEEServletIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecFormByUJEEServletIdxKey ensureByUJEEServletIdxKey(IGiKbSecFormByUJEEServletIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaSecFormByUJEEServletIdxKey) {
			return( (GiKbJpaSecFormByUJEEServletIdxKey)key );
		}
		else {
			GiKbJpaSecFormByUJEEServletIdxKey mapped = new GiKbJpaSecFormByUJEEServletIdxKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredSecAppId( key.getRequiredSecAppId() );
			mapped.setRequiredJEEServletMapName( key.getRequiredJEEServletMapName() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecForm newRec() {
        IGiKbSecForm rec = new GiKbJpaSecForm();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecForm ensureRec(IGiKbSecForm rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof GiKbJpaSecForm) {
			return( (GiKbJpaSecForm)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IGiKbSecForm.CLASS_CODE: {
					GiKbJpaSecForm mapped = new GiKbJpaSecForm();
					mapped.set(rec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbSecForm",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbSecForm");
			}
		}
	}

    @Override
    public IGiKbSecFormH newHRec() {
        IGiKbSecFormH hrec = new GiKbJpaSecFormH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecFormH ensureHRec(IGiKbSecFormH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof GiKbJpaSecFormH) {
			return( (GiKbJpaSecFormH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IGiKbSecForm.CLASS_CODE: {
					GiKbJpaSecFormH mapped = new GiKbJpaSecFormH();
					mapped.set(hrec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbSecForm",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbSecForm");
			}
		}
	}
}
