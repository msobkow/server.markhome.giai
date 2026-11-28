
// Description: Java 25 Factory service implementation for TSecGrpMemb JPA objects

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
 *	Java 25 Factory service implementation for TSecGrpMemb JPA objects.
 */
public class GiKbJpaTSecGrpMembFactoryService
    implements IGiKbTSecGrpMembFactory
{
    public GiKbJpaTSecGrpMembFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbTSecGrpMembPKey newPKey() {
        IGiKbTSecGrpMembPKey pkey = new GiKbJpaTSecGrpMembPKey();
        return( pkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaTSecGrpMembPKey ensurePKey(IGiKbTSecGrpMembPKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaTSecGrpMembPKey) {
			return( (GiKbJpaTSecGrpMembPKey)key );
		}
		else {
			GiKbJpaTSecGrpMembPKey mapped = new GiKbJpaTSecGrpMembPKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			mapped.setRequiredTSecGrpMembId( key.getRequiredTSecGrpMembId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbTSecGrpMembHPKey newHPKey() {
        IGiKbTSecGrpMembHPKey hpkey = new GiKbJpaTSecGrpMembHPKey();
        return( hpkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaTSecGrpMembHPKey ensureHPKey(IGiKbTSecGrpMembHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof GiKbJpaTSecGrpMembHPKey) {
			return( (GiKbJpaTSecGrpMembHPKey)key );
		}
		else {
			GiKbJpaTSecGrpMembHPKey mapped = new GiKbJpaTSecGrpMembHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			mapped.setRequiredTSecGrpMembId( key.getRequiredTSecGrpMembId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbTSecGrpMembByTenantIdxKey newByTenantIdxKey() {
		IGiKbTSecGrpMembByTenantIdxKey key = new GiKbJpaTSecGrpMembByTenantIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaTSecGrpMembByTenantIdxKey ensureByTenantIdxKey(IGiKbTSecGrpMembByTenantIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaTSecGrpMembByTenantIdxKey) {
			return( (GiKbJpaTSecGrpMembByTenantIdxKey)key );
		}
		else {
			GiKbJpaTSecGrpMembByTenantIdxKey mapped = new GiKbJpaTSecGrpMembByTenantIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbTSecGrpMembByGroupIdxKey newByGroupIdxKey() {
		IGiKbTSecGrpMembByGroupIdxKey key = new GiKbJpaTSecGrpMembByGroupIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaTSecGrpMembByGroupIdxKey ensureByGroupIdxKey(IGiKbTSecGrpMembByGroupIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaTSecGrpMembByGroupIdxKey) {
			return( (GiKbJpaTSecGrpMembByGroupIdxKey)key );
		}
		else {
			GiKbJpaTSecGrpMembByGroupIdxKey mapped = new GiKbJpaTSecGrpMembByGroupIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			mapped.setRequiredTSecGroupId( key.getRequiredTSecGroupId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbTSecGrpMembByUserIdxKey newByUserIdxKey() {
		IGiKbTSecGrpMembByUserIdxKey key = new GiKbJpaTSecGrpMembByUserIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaTSecGrpMembByUserIdxKey ensureByUserIdxKey(IGiKbTSecGrpMembByUserIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaTSecGrpMembByUserIdxKey) {
			return( (GiKbJpaTSecGrpMembByUserIdxKey)key );
		}
		else {
			GiKbJpaTSecGrpMembByUserIdxKey mapped = new GiKbJpaTSecGrpMembByUserIdxKey();
			mapped.setRequiredSecUserId( key.getRequiredSecUserId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbTSecGrpMembByUUserIdxKey newByUUserIdxKey() {
		IGiKbTSecGrpMembByUUserIdxKey key = new GiKbJpaTSecGrpMembByUUserIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaTSecGrpMembByUUserIdxKey ensureByUUserIdxKey(IGiKbTSecGrpMembByUUserIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaTSecGrpMembByUUserIdxKey) {
			return( (GiKbJpaTSecGrpMembByUUserIdxKey)key );
		}
		else {
			GiKbJpaTSecGrpMembByUUserIdxKey mapped = new GiKbJpaTSecGrpMembByUUserIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			mapped.setRequiredTSecGroupId( key.getRequiredTSecGroupId() );
			mapped.setRequiredSecUserId( key.getRequiredSecUserId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbTSecGrpMemb newRec() {
        IGiKbTSecGrpMemb rec = new GiKbJpaTSecGrpMemb();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaTSecGrpMemb ensureRec(IGiKbTSecGrpMemb rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof GiKbJpaTSecGrpMemb) {
			return( (GiKbJpaTSecGrpMemb)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IGiKbTSecGrpMemb.CLASS_CODE: {
					GiKbJpaTSecGrpMemb mapped = new GiKbJpaTSecGrpMemb();
					mapped.set(rec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbTSecGrpMemb",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbTSecGrpMemb");
			}
		}
	}

    @Override
    public IGiKbTSecGrpMembH newHRec() {
        IGiKbTSecGrpMembH hrec = new GiKbJpaTSecGrpMembH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaTSecGrpMembH ensureHRec(IGiKbTSecGrpMembH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof GiKbJpaTSecGrpMembH) {
			return( (GiKbJpaTSecGrpMembH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IGiKbTSecGrpMemb.CLASS_CODE: {
					GiKbJpaTSecGrpMembH mapped = new GiKbJpaTSecGrpMembH();
					mapped.set(hrec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbTSecGrpMemb",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbTSecGrpMemb");
			}
		}
	}
}
