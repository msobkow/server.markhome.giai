
// Description: Java 25 Factory service implementation for Tenant JPA objects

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
 *	Java 25 Factory service implementation for Tenant JPA objects.
 */
public class GiKbJpaTenantFactoryService
    implements IGiKbTenantFactory
{
    public GiKbJpaTenantFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbTenantHPKey newHPKey() {
        IGiKbTenantHPKey hpkey = new GiKbJpaTenantHPKey();
        return( hpkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaTenantHPKey ensureHPKey(IGiKbTenantHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof GiKbJpaTenantHPKey) {
			return( (GiKbJpaTenantHPKey)key );
		}
		else {
			GiKbJpaTenantHPKey mapped = new GiKbJpaTenantHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredId( key.getRequiredId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbTenantByClusterIdxKey newByClusterIdxKey() {
		IGiKbTenantByClusterIdxKey key = new GiKbJpaTenantByClusterIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaTenantByClusterIdxKey ensureByClusterIdxKey(IGiKbTenantByClusterIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaTenantByClusterIdxKey) {
			return( (GiKbJpaTenantByClusterIdxKey)key );
		}
		else {
			GiKbJpaTenantByClusterIdxKey mapped = new GiKbJpaTenantByClusterIdxKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbTenantByUNameIdxKey newByUNameIdxKey() {
		IGiKbTenantByUNameIdxKey key = new GiKbJpaTenantByUNameIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaTenantByUNameIdxKey ensureByUNameIdxKey(IGiKbTenantByUNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaTenantByUNameIdxKey) {
			return( (GiKbJpaTenantByUNameIdxKey)key );
		}
		else {
			GiKbJpaTenantByUNameIdxKey mapped = new GiKbJpaTenantByUNameIdxKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredTenantName( key.getRequiredTenantName() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbTenant newRec() {
        IGiKbTenant rec = new GiKbJpaTenant();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaTenant ensureRec(IGiKbTenant rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof GiKbJpaTenant) {
			return( (GiKbJpaTenant)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IGiKbTenant.CLASS_CODE: {
					GiKbJpaTenant mapped = new GiKbJpaTenant();
					mapped.set(rec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbTenant",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbTenant");
			}
		}
	}

    @Override
    public IGiKbTenantH newHRec() {
        IGiKbTenantH hrec = new GiKbJpaTenantH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaTenantH ensureHRec(IGiKbTenantH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof GiKbJpaTenantH) {
			return( (GiKbJpaTenantH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IGiKbTenant.CLASS_CODE: {
					GiKbJpaTenantH mapped = new GiKbJpaTenantH();
					mapped.set(hrec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbTenant",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbTenant");
			}
		}
	}
}
