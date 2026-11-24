
// Description: Java 25 Factory service implementation for GelSwitchLimb JPA objects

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
 *	Java 25 Factory service implementation for GelSwitchLimb JPA objects.
 */
public class GiKbJpaGelSwitchLimbFactoryService
    implements IGiKbGelSwitchLimbFactory
{
    public GiKbJpaGelSwitchLimbFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGelSwitchLimbPKey newPKey() {
        IGiKbGelSwitchLimbPKey pkey = new GiKbJpaGelSwitchLimbPKey();
        return( pkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelSwitchLimbPKey ensurePKey(IGiKbGelSwitchLimbPKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaGelSwitchLimbPKey) {
			return( (GiKbJpaGelSwitchLimbPKey)key );
		}
		else {
			GiKbJpaGelSwitchLimbPKey mapped = new GiKbJpaGelSwitchLimbPKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			mapped.setRequiredGelCacheId( key.getRequiredGelCacheId() );
			mapped.setRequiredGelInstId( key.getRequiredGelInstId() );
			mapped.setRequiredLimbName( key.getRequiredLimbName() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGelSwitchLimbHPKey newHPKey() {
        IGiKbGelSwitchLimbHPKey hpkey = new GiKbJpaGelSwitchLimbHPKey();
        return( hpkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelSwitchLimbHPKey ensureHPKey(IGiKbGelSwitchLimbHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof GiKbJpaGelSwitchLimbHPKey) {
			return( (GiKbJpaGelSwitchLimbHPKey)key );
		}
		else {
			GiKbJpaGelSwitchLimbHPKey mapped = new GiKbJpaGelSwitchLimbHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			mapped.setRequiredGelCacheId( key.getRequiredGelCacheId() );
			mapped.setRequiredGelInstId( key.getRequiredGelInstId() );
			mapped.setRequiredLimbName( key.getRequiredLimbName() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGelSwitchLimbByTenantIdxKey newByTenantIdxKey() {
		IGiKbGelSwitchLimbByTenantIdxKey key = new GiKbJpaGelSwitchLimbByTenantIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelSwitchLimbByTenantIdxKey ensureByTenantIdxKey(IGiKbGelSwitchLimbByTenantIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaGelSwitchLimbByTenantIdxKey) {
			return( (GiKbJpaGelSwitchLimbByTenantIdxKey)key );
		}
		else {
			GiKbJpaGelSwitchLimbByTenantIdxKey mapped = new GiKbJpaGelSwitchLimbByTenantIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGelSwitchLimbBySwitchIdxKey newBySwitchIdxKey() {
		IGiKbGelSwitchLimbBySwitchIdxKey key = new GiKbJpaGelSwitchLimbBySwitchIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelSwitchLimbBySwitchIdxKey ensureBySwitchIdxKey(IGiKbGelSwitchLimbBySwitchIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaGelSwitchLimbBySwitchIdxKey) {
			return( (GiKbJpaGelSwitchLimbBySwitchIdxKey)key );
		}
		else {
			GiKbJpaGelSwitchLimbBySwitchIdxKey mapped = new GiKbJpaGelSwitchLimbBySwitchIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			mapped.setRequiredGelCacheId( key.getRequiredGelCacheId() );
			mapped.setRequiredGelInstId( key.getRequiredGelInstId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGelSwitchLimb newRec() {
        IGiKbGelSwitchLimb rec = new GiKbJpaGelSwitchLimb();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelSwitchLimb ensureRec(IGiKbGelSwitchLimb rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof GiKbJpaGelSwitchLimb) {
			return( (GiKbJpaGelSwitchLimb)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IGiKbGelSwitchLimb.CLASS_CODE: {
					GiKbJpaGelSwitchLimb mapped = new GiKbJpaGelSwitchLimb();
					mapped.set(rec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbGelSwitchLimb",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbGelSwitchLimb");
			}
		}
	}

    @Override
    public IGiKbGelSwitchLimbH newHRec() {
        IGiKbGelSwitchLimbH hrec = new GiKbJpaGelSwitchLimbH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelSwitchLimbH ensureHRec(IGiKbGelSwitchLimbH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof GiKbJpaGelSwitchLimbH) {
			return( (GiKbJpaGelSwitchLimbH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IGiKbGelSwitchLimb.CLASS_CODE: {
					GiKbJpaGelSwitchLimbH mapped = new GiKbJpaGelSwitchLimbH();
					mapped.set(hrec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbGelSwitchLimb",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbGelSwitchLimb");
			}
		}
	}
}
