
// Description: Java 25 Factory service implementation for SecGroup JPA objects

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
 *	Java 25 Factory service implementation for SecGroup JPA objects.
 */
public class GiKbJpaSecGroupFactoryService
    implements IGiKbSecGroupFactory
{
    public GiKbJpaSecGroupFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecGroupPKey newPKey() {
        IGiKbSecGroupPKey pkey = new GiKbJpaSecGroupPKey();
        return( pkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGroupPKey ensurePKey(IGiKbSecGroupPKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaSecGroupPKey) {
			return( (GiKbJpaSecGroupPKey)key );
		}
		else {
			GiKbJpaSecGroupPKey mapped = new GiKbJpaSecGroupPKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredSecGroupId( key.getRequiredSecGroupId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecGroupHPKey newHPKey() {
        IGiKbSecGroupHPKey hpkey = new GiKbJpaSecGroupHPKey();
        return( hpkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGroupHPKey ensureHPKey(IGiKbSecGroupHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof GiKbJpaSecGroupHPKey) {
			return( (GiKbJpaSecGroupHPKey)key );
		}
		else {
			GiKbJpaSecGroupHPKey mapped = new GiKbJpaSecGroupHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredSecGroupId( key.getRequiredSecGroupId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecGroupByClusterIdxKey newByClusterIdxKey() {
		IGiKbSecGroupByClusterIdxKey key = new GiKbJpaSecGroupByClusterIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGroupByClusterIdxKey ensureByClusterIdxKey(IGiKbSecGroupByClusterIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaSecGroupByClusterIdxKey) {
			return( (GiKbJpaSecGroupByClusterIdxKey)key );
		}
		else {
			GiKbJpaSecGroupByClusterIdxKey mapped = new GiKbJpaSecGroupByClusterIdxKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecGroupByClusterVisIdxKey newByClusterVisIdxKey() {
		IGiKbSecGroupByClusterVisIdxKey key = new GiKbJpaSecGroupByClusterVisIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGroupByClusterVisIdxKey ensureByClusterVisIdxKey(IGiKbSecGroupByClusterVisIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaSecGroupByClusterVisIdxKey) {
			return( (GiKbJpaSecGroupByClusterVisIdxKey)key );
		}
		else {
			GiKbJpaSecGroupByClusterVisIdxKey mapped = new GiKbJpaSecGroupByClusterVisIdxKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredIsVisible( key.getRequiredIsVisible() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecGroupByUNameIdxKey newByUNameIdxKey() {
		IGiKbSecGroupByUNameIdxKey key = new GiKbJpaSecGroupByUNameIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGroupByUNameIdxKey ensureByUNameIdxKey(IGiKbSecGroupByUNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaSecGroupByUNameIdxKey) {
			return( (GiKbJpaSecGroupByUNameIdxKey)key );
		}
		else {
			GiKbJpaSecGroupByUNameIdxKey mapped = new GiKbJpaSecGroupByUNameIdxKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecGroup newRec() {
        IGiKbSecGroup rec = new GiKbJpaSecGroup();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGroup ensureRec(IGiKbSecGroup rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof GiKbJpaSecGroup) {
			return( (GiKbJpaSecGroup)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IGiKbSecGroup.CLASS_CODE: {
					GiKbJpaSecGroup mapped = new GiKbJpaSecGroup();
					mapped.set(rec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbSecGroup",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbSecGroup");
			}
		}
	}

    @Override
    public IGiKbSecGroupH newHRec() {
        IGiKbSecGroupH hrec = new GiKbJpaSecGroupH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGroupH ensureHRec(IGiKbSecGroupH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof GiKbJpaSecGroupH) {
			return( (GiKbJpaSecGroupH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IGiKbSecGroup.CLASS_CODE: {
					GiKbJpaSecGroupH mapped = new GiKbJpaSecGroupH();
					mapped.set(hrec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbSecGroup",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbSecGroup");
			}
		}
	}
}
