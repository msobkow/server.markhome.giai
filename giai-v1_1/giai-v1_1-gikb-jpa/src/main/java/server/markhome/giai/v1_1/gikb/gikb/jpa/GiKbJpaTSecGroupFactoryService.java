
// Description: Java 25 Factory service implementation for TSecGroup JPA objects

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
 *	Java 25 Factory service implementation for TSecGroup JPA objects.
 */
public class GiKbJpaTSecGroupFactoryService
    implements IGiKbTSecGroupFactory
{
    public GiKbJpaTSecGroupFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbTSecGroupPKey newPKey() {
        IGiKbTSecGroupPKey pkey = new GiKbJpaTSecGroupPKey();
        return( pkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaTSecGroupPKey ensurePKey(IGiKbTSecGroupPKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaTSecGroupPKey) {
			return( (GiKbJpaTSecGroupPKey)key );
		}
		else {
			GiKbJpaTSecGroupPKey mapped = new GiKbJpaTSecGroupPKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			mapped.setRequiredTSecGroupId( key.getRequiredTSecGroupId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbTSecGroupHPKey newHPKey() {
        IGiKbTSecGroupHPKey hpkey = new GiKbJpaTSecGroupHPKey();
        return( hpkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaTSecGroupHPKey ensureHPKey(IGiKbTSecGroupHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof GiKbJpaTSecGroupHPKey) {
			return( (GiKbJpaTSecGroupHPKey)key );
		}
		else {
			GiKbJpaTSecGroupHPKey mapped = new GiKbJpaTSecGroupHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			mapped.setRequiredTSecGroupId( key.getRequiredTSecGroupId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbTSecGroupByTenantIdxKey newByTenantIdxKey() {
		IGiKbTSecGroupByTenantIdxKey key = new GiKbJpaTSecGroupByTenantIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaTSecGroupByTenantIdxKey ensureByTenantIdxKey(IGiKbTSecGroupByTenantIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaTSecGroupByTenantIdxKey) {
			return( (GiKbJpaTSecGroupByTenantIdxKey)key );
		}
		else {
			GiKbJpaTSecGroupByTenantIdxKey mapped = new GiKbJpaTSecGroupByTenantIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbTSecGroupByTenantVisIdxKey newByTenantVisIdxKey() {
		IGiKbTSecGroupByTenantVisIdxKey key = new GiKbJpaTSecGroupByTenantVisIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaTSecGroupByTenantVisIdxKey ensureByTenantVisIdxKey(IGiKbTSecGroupByTenantVisIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaTSecGroupByTenantVisIdxKey) {
			return( (GiKbJpaTSecGroupByTenantVisIdxKey)key );
		}
		else {
			GiKbJpaTSecGroupByTenantVisIdxKey mapped = new GiKbJpaTSecGroupByTenantVisIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			mapped.setRequiredIsVisible( key.getRequiredIsVisible() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbTSecGroupByUNameIdxKey newByUNameIdxKey() {
		IGiKbTSecGroupByUNameIdxKey key = new GiKbJpaTSecGroupByUNameIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaTSecGroupByUNameIdxKey ensureByUNameIdxKey(IGiKbTSecGroupByUNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaTSecGroupByUNameIdxKey) {
			return( (GiKbJpaTSecGroupByUNameIdxKey)key );
		}
		else {
			GiKbJpaTSecGroupByUNameIdxKey mapped = new GiKbJpaTSecGroupByUNameIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbTSecGroup newRec() {
        IGiKbTSecGroup rec = new GiKbJpaTSecGroup();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaTSecGroup ensureRec(IGiKbTSecGroup rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof GiKbJpaTSecGroup) {
			return( (GiKbJpaTSecGroup)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IGiKbTSecGroup.CLASS_CODE: {
					GiKbJpaTSecGroup mapped = new GiKbJpaTSecGroup();
					mapped.set(rec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbTSecGroup",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbTSecGroup");
			}
		}
	}

    @Override
    public IGiKbTSecGroupH newHRec() {
        IGiKbTSecGroupH hrec = new GiKbJpaTSecGroupH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaTSecGroupH ensureHRec(IGiKbTSecGroupH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof GiKbJpaTSecGroupH) {
			return( (GiKbJpaTSecGroupH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IGiKbTSecGroup.CLASS_CODE: {
					GiKbJpaTSecGroupH mapped = new GiKbJpaTSecGroupH();
					mapped.set(hrec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbTSecGroup",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbTSecGroup");
			}
		}
	}
}
