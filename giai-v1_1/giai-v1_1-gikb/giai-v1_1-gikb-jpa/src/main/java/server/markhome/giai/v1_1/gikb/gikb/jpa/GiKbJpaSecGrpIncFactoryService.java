
// Description: Java 25 Factory service implementation for SecGrpInc JPA objects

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
 *	Java 25 Factory service implementation for SecGrpInc JPA objects.
 */
public class GiKbJpaSecGrpIncFactoryService
    implements IGiKbSecGrpIncFactory
{
    public GiKbJpaSecGrpIncFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecGrpIncPKey newPKey() {
        IGiKbSecGrpIncPKey pkey = new GiKbJpaSecGrpIncPKey();
        return( pkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGrpIncPKey ensurePKey(IGiKbSecGrpIncPKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaSecGrpIncPKey) {
			return( (GiKbJpaSecGrpIncPKey)key );
		}
		else {
			GiKbJpaSecGrpIncPKey mapped = new GiKbJpaSecGrpIncPKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredSecGrpIncId( key.getRequiredSecGrpIncId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecGrpIncHPKey newHPKey() {
        IGiKbSecGrpIncHPKey hpkey = new GiKbJpaSecGrpIncHPKey();
        return( hpkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGrpIncHPKey ensureHPKey(IGiKbSecGrpIncHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof GiKbJpaSecGrpIncHPKey) {
			return( (GiKbJpaSecGrpIncHPKey)key );
		}
		else {
			GiKbJpaSecGrpIncHPKey mapped = new GiKbJpaSecGrpIncHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredSecGrpIncId( key.getRequiredSecGrpIncId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecGrpIncByClusterIdxKey newByClusterIdxKey() {
		IGiKbSecGrpIncByClusterIdxKey key = new GiKbJpaSecGrpIncByClusterIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGrpIncByClusterIdxKey ensureByClusterIdxKey(IGiKbSecGrpIncByClusterIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaSecGrpIncByClusterIdxKey) {
			return( (GiKbJpaSecGrpIncByClusterIdxKey)key );
		}
		else {
			GiKbJpaSecGrpIncByClusterIdxKey mapped = new GiKbJpaSecGrpIncByClusterIdxKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecGrpIncByGroupIdxKey newByGroupIdxKey() {
		IGiKbSecGrpIncByGroupIdxKey key = new GiKbJpaSecGrpIncByGroupIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGrpIncByGroupIdxKey ensureByGroupIdxKey(IGiKbSecGrpIncByGroupIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaSecGrpIncByGroupIdxKey) {
			return( (GiKbJpaSecGrpIncByGroupIdxKey)key );
		}
		else {
			GiKbJpaSecGrpIncByGroupIdxKey mapped = new GiKbJpaSecGrpIncByGroupIdxKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredSecGroupId( key.getRequiredSecGroupId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecGrpIncByIncludeIdxKey newByIncludeIdxKey() {
		IGiKbSecGrpIncByIncludeIdxKey key = new GiKbJpaSecGrpIncByIncludeIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGrpIncByIncludeIdxKey ensureByIncludeIdxKey(IGiKbSecGrpIncByIncludeIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaSecGrpIncByIncludeIdxKey) {
			return( (GiKbJpaSecGrpIncByIncludeIdxKey)key );
		}
		else {
			GiKbJpaSecGrpIncByIncludeIdxKey mapped = new GiKbJpaSecGrpIncByIncludeIdxKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredIncludeGroupId( key.getRequiredIncludeGroupId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecGrpIncByUIncludeIdxKey newByUIncludeIdxKey() {
		IGiKbSecGrpIncByUIncludeIdxKey key = new GiKbJpaSecGrpIncByUIncludeIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGrpIncByUIncludeIdxKey ensureByUIncludeIdxKey(IGiKbSecGrpIncByUIncludeIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaSecGrpIncByUIncludeIdxKey) {
			return( (GiKbJpaSecGrpIncByUIncludeIdxKey)key );
		}
		else {
			GiKbJpaSecGrpIncByUIncludeIdxKey mapped = new GiKbJpaSecGrpIncByUIncludeIdxKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredSecGroupId( key.getRequiredSecGroupId() );
			mapped.setRequiredIncludeGroupId( key.getRequiredIncludeGroupId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecGrpInc newRec() {
        IGiKbSecGrpInc rec = new GiKbJpaSecGrpInc();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGrpInc ensureRec(IGiKbSecGrpInc rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof GiKbJpaSecGrpInc) {
			return( (GiKbJpaSecGrpInc)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IGiKbSecGrpInc.CLASS_CODE: {
					GiKbJpaSecGrpInc mapped = new GiKbJpaSecGrpInc();
					mapped.set(rec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbSecGrpInc",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbSecGrpInc");
			}
		}
	}

    @Override
    public IGiKbSecGrpIncH newHRec() {
        IGiKbSecGrpIncH hrec = new GiKbJpaSecGrpIncH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGrpIncH ensureHRec(IGiKbSecGrpIncH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof GiKbJpaSecGrpIncH) {
			return( (GiKbJpaSecGrpIncH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IGiKbSecGrpInc.CLASS_CODE: {
					GiKbJpaSecGrpIncH mapped = new GiKbJpaSecGrpIncH();
					mapped.set(hrec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbSecGrpInc",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbSecGrpInc");
			}
		}
	}
}
