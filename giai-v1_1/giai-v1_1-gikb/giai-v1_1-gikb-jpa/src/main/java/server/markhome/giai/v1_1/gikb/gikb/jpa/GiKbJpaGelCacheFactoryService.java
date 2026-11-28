
// Description: Java 25 Factory service implementation for GelCache JPA objects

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
 *	Java 25 Factory service implementation for GelCache JPA objects.
 */
public class GiKbJpaGelCacheFactoryService
    implements IGiKbGelCacheFactory
{
    public GiKbJpaGelCacheFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGelCachePKey newPKey() {
        IGiKbGelCachePKey pkey = new GiKbJpaGelCachePKey();
        return( pkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelCachePKey ensurePKey(IGiKbGelCachePKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaGelCachePKey) {
			return( (GiKbJpaGelCachePKey)key );
		}
		else {
			GiKbJpaGelCachePKey mapped = new GiKbJpaGelCachePKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			mapped.setRequiredGelCacheId( key.getRequiredGelCacheId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGelCacheHPKey newHPKey() {
        IGiKbGelCacheHPKey hpkey = new GiKbJpaGelCacheHPKey();
        return( hpkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelCacheHPKey ensureHPKey(IGiKbGelCacheHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof GiKbJpaGelCacheHPKey) {
			return( (GiKbJpaGelCacheHPKey)key );
		}
		else {
			GiKbJpaGelCacheHPKey mapped = new GiKbJpaGelCacheHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			mapped.setRequiredGelCacheId( key.getRequiredGelCacheId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGelCacheByTenantIdxKey newByTenantIdxKey() {
		IGiKbGelCacheByTenantIdxKey key = new GiKbJpaGelCacheByTenantIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelCacheByTenantIdxKey ensureByTenantIdxKey(IGiKbGelCacheByTenantIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaGelCacheByTenantIdxKey) {
			return( (GiKbJpaGelCacheByTenantIdxKey)key );
		}
		else {
			GiKbJpaGelCacheByTenantIdxKey mapped = new GiKbJpaGelCacheByTenantIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGelCacheByAltIdxKey newByAltIdxKey() {
		IGiKbGelCacheByAltIdxKey key = new GiKbJpaGelCacheByAltIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelCacheByAltIdxKey ensureByAltIdxKey(IGiKbGelCacheByAltIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaGelCacheByAltIdxKey) {
			return( (GiKbJpaGelCacheByAltIdxKey)key );
		}
		else {
			GiKbJpaGelCacheByAltIdxKey mapped = new GiKbJpaGelCacheByAltIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			mapped.setRequiredCacheName( key.getRequiredCacheName() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGelCache newRec() {
        IGiKbGelCache rec = new GiKbJpaGelCache();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelCache ensureRec(IGiKbGelCache rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof GiKbJpaGelCache) {
			return( (GiKbJpaGelCache)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IGiKbGelCache.CLASS_CODE: {
					GiKbJpaGelCache mapped = new GiKbJpaGelCache();
					mapped.set(rec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbGelCache",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbGelCache");
			}
		}
	}

    @Override
    public IGiKbGelCacheH newHRec() {
        IGiKbGelCacheH hrec = new GiKbJpaGelCacheH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelCacheH ensureHRec(IGiKbGelCacheH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof GiKbJpaGelCacheH) {
			return( (GiKbJpaGelCacheH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IGiKbGelCache.CLASS_CODE: {
					GiKbJpaGelCacheH mapped = new GiKbJpaGelCacheH();
					mapped.set(hrec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbGelCache",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbGelCache");
			}
		}
	}
}
