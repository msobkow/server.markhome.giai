
// Description: Java 25 Factory service implementation for TSecGrpInc JPA objects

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
 *	Java 25 Factory service implementation for TSecGrpInc JPA objects.
 */
public class GiKbJpaTSecGrpIncFactoryService
    implements IGiKbTSecGrpIncFactory
{
    public GiKbJpaTSecGrpIncFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbTSecGrpIncPKey newPKey() {
        IGiKbTSecGrpIncPKey pkey = new GiKbJpaTSecGrpIncPKey();
        return( pkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaTSecGrpIncPKey ensurePKey(IGiKbTSecGrpIncPKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaTSecGrpIncPKey) {
			return( (GiKbJpaTSecGrpIncPKey)key );
		}
		else {
			GiKbJpaTSecGrpIncPKey mapped = new GiKbJpaTSecGrpIncPKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			mapped.setRequiredTSecGrpIncId( key.getRequiredTSecGrpIncId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbTSecGrpIncHPKey newHPKey() {
        IGiKbTSecGrpIncHPKey hpkey = new GiKbJpaTSecGrpIncHPKey();
        return( hpkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaTSecGrpIncHPKey ensureHPKey(IGiKbTSecGrpIncHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof GiKbJpaTSecGrpIncHPKey) {
			return( (GiKbJpaTSecGrpIncHPKey)key );
		}
		else {
			GiKbJpaTSecGrpIncHPKey mapped = new GiKbJpaTSecGrpIncHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			mapped.setRequiredTSecGrpIncId( key.getRequiredTSecGrpIncId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbTSecGrpIncByTenantIdxKey newByTenantIdxKey() {
		IGiKbTSecGrpIncByTenantIdxKey key = new GiKbJpaTSecGrpIncByTenantIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaTSecGrpIncByTenantIdxKey ensureByTenantIdxKey(IGiKbTSecGrpIncByTenantIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaTSecGrpIncByTenantIdxKey) {
			return( (GiKbJpaTSecGrpIncByTenantIdxKey)key );
		}
		else {
			GiKbJpaTSecGrpIncByTenantIdxKey mapped = new GiKbJpaTSecGrpIncByTenantIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbTSecGrpIncByGroupIdxKey newByGroupIdxKey() {
		IGiKbTSecGrpIncByGroupIdxKey key = new GiKbJpaTSecGrpIncByGroupIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaTSecGrpIncByGroupIdxKey ensureByGroupIdxKey(IGiKbTSecGrpIncByGroupIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaTSecGrpIncByGroupIdxKey) {
			return( (GiKbJpaTSecGrpIncByGroupIdxKey)key );
		}
		else {
			GiKbJpaTSecGrpIncByGroupIdxKey mapped = new GiKbJpaTSecGrpIncByGroupIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			mapped.setRequiredTSecGroupId( key.getRequiredTSecGroupId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbTSecGrpIncByIncludeIdxKey newByIncludeIdxKey() {
		IGiKbTSecGrpIncByIncludeIdxKey key = new GiKbJpaTSecGrpIncByIncludeIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaTSecGrpIncByIncludeIdxKey ensureByIncludeIdxKey(IGiKbTSecGrpIncByIncludeIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaTSecGrpIncByIncludeIdxKey) {
			return( (GiKbJpaTSecGrpIncByIncludeIdxKey)key );
		}
		else {
			GiKbJpaTSecGrpIncByIncludeIdxKey mapped = new GiKbJpaTSecGrpIncByIncludeIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			mapped.setRequiredIncludeGroupId( key.getRequiredIncludeGroupId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbTSecGrpIncByUIncludeIdxKey newByUIncludeIdxKey() {
		IGiKbTSecGrpIncByUIncludeIdxKey key = new GiKbJpaTSecGrpIncByUIncludeIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaTSecGrpIncByUIncludeIdxKey ensureByUIncludeIdxKey(IGiKbTSecGrpIncByUIncludeIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaTSecGrpIncByUIncludeIdxKey) {
			return( (GiKbJpaTSecGrpIncByUIncludeIdxKey)key );
		}
		else {
			GiKbJpaTSecGrpIncByUIncludeIdxKey mapped = new GiKbJpaTSecGrpIncByUIncludeIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			mapped.setRequiredTSecGroupId( key.getRequiredTSecGroupId() );
			mapped.setRequiredIncludeGroupId( key.getRequiredIncludeGroupId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbTSecGrpInc newRec() {
        IGiKbTSecGrpInc rec = new GiKbJpaTSecGrpInc();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaTSecGrpInc ensureRec(IGiKbTSecGrpInc rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof GiKbJpaTSecGrpInc) {
			return( (GiKbJpaTSecGrpInc)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IGiKbTSecGrpInc.CLASS_CODE: {
					GiKbJpaTSecGrpInc mapped = new GiKbJpaTSecGrpInc();
					mapped.set(rec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbTSecGrpInc",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbTSecGrpInc");
			}
		}
	}

    @Override
    public IGiKbTSecGrpIncH newHRec() {
        IGiKbTSecGrpIncH hrec = new GiKbJpaTSecGrpIncH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaTSecGrpIncH ensureHRec(IGiKbTSecGrpIncH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof GiKbJpaTSecGrpIncH) {
			return( (GiKbJpaTSecGrpIncH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IGiKbTSecGrpInc.CLASS_CODE: {
					GiKbJpaTSecGrpIncH mapped = new GiKbJpaTSecGrpIncH();
					mapped.set(hrec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbTSecGrpInc",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbTSecGrpInc");
			}
		}
	}
}
