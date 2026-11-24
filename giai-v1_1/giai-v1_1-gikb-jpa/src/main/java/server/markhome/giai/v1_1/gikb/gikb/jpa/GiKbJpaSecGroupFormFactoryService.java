
// Description: Java 25 Factory service implementation for SecGroupForm JPA objects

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
 *	Java 25 Factory service implementation for SecGroupForm JPA objects.
 */
public class GiKbJpaSecGroupFormFactoryService
    implements IGiKbSecGroupFormFactory
{
    public GiKbJpaSecGroupFormFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecGroupFormPKey newPKey() {
        IGiKbSecGroupFormPKey pkey = new GiKbJpaSecGroupFormPKey();
        return( pkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGroupFormPKey ensurePKey(IGiKbSecGroupFormPKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaSecGroupFormPKey) {
			return( (GiKbJpaSecGroupFormPKey)key );
		}
		else {
			GiKbJpaSecGroupFormPKey mapped = new GiKbJpaSecGroupFormPKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredSecGroupFormId( key.getRequiredSecGroupFormId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecGroupFormHPKey newHPKey() {
        IGiKbSecGroupFormHPKey hpkey = new GiKbJpaSecGroupFormHPKey();
        return( hpkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGroupFormHPKey ensureHPKey(IGiKbSecGroupFormHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof GiKbJpaSecGroupFormHPKey) {
			return( (GiKbJpaSecGroupFormHPKey)key );
		}
		else {
			GiKbJpaSecGroupFormHPKey mapped = new GiKbJpaSecGroupFormHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredSecGroupFormId( key.getRequiredSecGroupFormId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecGroupFormByClusterIdxKey newByClusterIdxKey() {
		IGiKbSecGroupFormByClusterIdxKey key = new GiKbJpaSecGroupFormByClusterIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGroupFormByClusterIdxKey ensureByClusterIdxKey(IGiKbSecGroupFormByClusterIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaSecGroupFormByClusterIdxKey) {
			return( (GiKbJpaSecGroupFormByClusterIdxKey)key );
		}
		else {
			GiKbJpaSecGroupFormByClusterIdxKey mapped = new GiKbJpaSecGroupFormByClusterIdxKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecGroupFormByGroupIdxKey newByGroupIdxKey() {
		IGiKbSecGroupFormByGroupIdxKey key = new GiKbJpaSecGroupFormByGroupIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGroupFormByGroupIdxKey ensureByGroupIdxKey(IGiKbSecGroupFormByGroupIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaSecGroupFormByGroupIdxKey) {
			return( (GiKbJpaSecGroupFormByGroupIdxKey)key );
		}
		else {
			GiKbJpaSecGroupFormByGroupIdxKey mapped = new GiKbJpaSecGroupFormByGroupIdxKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredSecGroupId( key.getRequiredSecGroupId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecGroupFormByAppIdxKey newByAppIdxKey() {
		IGiKbSecGroupFormByAppIdxKey key = new GiKbJpaSecGroupFormByAppIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGroupFormByAppIdxKey ensureByAppIdxKey(IGiKbSecGroupFormByAppIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaSecGroupFormByAppIdxKey) {
			return( (GiKbJpaSecGroupFormByAppIdxKey)key );
		}
		else {
			GiKbJpaSecGroupFormByAppIdxKey mapped = new GiKbJpaSecGroupFormByAppIdxKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredSecAppId( key.getRequiredSecAppId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecGroupFormByFormIdxKey newByFormIdxKey() {
		IGiKbSecGroupFormByFormIdxKey key = new GiKbJpaSecGroupFormByFormIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGroupFormByFormIdxKey ensureByFormIdxKey(IGiKbSecGroupFormByFormIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaSecGroupFormByFormIdxKey) {
			return( (GiKbJpaSecGroupFormByFormIdxKey)key );
		}
		else {
			GiKbJpaSecGroupFormByFormIdxKey mapped = new GiKbJpaSecGroupFormByFormIdxKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredSecFormId( key.getRequiredSecFormId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecGroupFormByUFormIdxKey newByUFormIdxKey() {
		IGiKbSecGroupFormByUFormIdxKey key = new GiKbJpaSecGroupFormByUFormIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGroupFormByUFormIdxKey ensureByUFormIdxKey(IGiKbSecGroupFormByUFormIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaSecGroupFormByUFormIdxKey) {
			return( (GiKbJpaSecGroupFormByUFormIdxKey)key );
		}
		else {
			GiKbJpaSecGroupFormByUFormIdxKey mapped = new GiKbJpaSecGroupFormByUFormIdxKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredSecGroupId( key.getRequiredSecGroupId() );
			mapped.setRequiredSecFormId( key.getRequiredSecFormId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecGroupForm newRec() {
        IGiKbSecGroupForm rec = new GiKbJpaSecGroupForm();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGroupForm ensureRec(IGiKbSecGroupForm rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof GiKbJpaSecGroupForm) {
			return( (GiKbJpaSecGroupForm)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IGiKbSecGroupForm.CLASS_CODE: {
					GiKbJpaSecGroupForm mapped = new GiKbJpaSecGroupForm();
					mapped.set(rec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbSecGroupForm",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbSecGroupForm");
			}
		}
	}

    @Override
    public IGiKbSecGroupFormH newHRec() {
        IGiKbSecGroupFormH hrec = new GiKbJpaSecGroupFormH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGroupFormH ensureHRec(IGiKbSecGroupFormH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof GiKbJpaSecGroupFormH) {
			return( (GiKbJpaSecGroupFormH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IGiKbSecGroupForm.CLASS_CODE: {
					GiKbJpaSecGroupFormH mapped = new GiKbJpaSecGroupFormH();
					mapped.set(hrec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbSecGroupForm",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbSecGroupForm");
			}
		}
	}
}
