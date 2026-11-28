
// Description: Java 25 Factory service implementation for GelCall JPA objects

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
 *	Java 25 Factory service implementation for GelCall JPA objects.
 */
public class GiKbJpaGelCallFactoryService
    implements IGiKbGelCallFactory
{
    public GiKbJpaGelCallFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGelCallByCacheIdxKey newByCacheIdxKey() {
		IGiKbGelCallByCacheIdxKey key = new GiKbJpaGelCallByCacheIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelCallByCacheIdxKey ensureByCacheIdxKey(IGiKbGelCallByCacheIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaGelCallByCacheIdxKey) {
			return( (GiKbJpaGelCallByCacheIdxKey)key );
		}
		else {
			GiKbJpaGelCallByCacheIdxKey mapped = new GiKbJpaGelCallByCacheIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			mapped.setRequiredGelCacheId( key.getRequiredGelCacheId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGelCallBySeqIdxKey newBySeqIdxKey() {
		IGiKbGelCallBySeqIdxKey key = new GiKbJpaGelCallBySeqIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelCallBySeqIdxKey ensureBySeqIdxKey(IGiKbGelCallBySeqIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaGelCallBySeqIdxKey) {
			return( (GiKbJpaGelCallBySeqIdxKey)key );
		}
		else {
			GiKbJpaGelCallBySeqIdxKey mapped = new GiKbJpaGelCallBySeqIdxKey();
			mapped.setOptionalSeqInstTenantId( key.getOptionalSeqInstTenantId() );
			mapped.setOptionalSeqInstGelCacheId( key.getOptionalSeqInstGelCacheId() );
			mapped.setOptionalSeqInstId( key.getOptionalSeqInstId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGelCallByCallInstIdxKey newByCallInstIdxKey() {
		IGiKbGelCallByCallInstIdxKey key = new GiKbJpaGelCallByCallInstIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelCallByCallInstIdxKey ensureByCallInstIdxKey(IGiKbGelCallByCallInstIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaGelCallByCallInstIdxKey) {
			return( (GiKbJpaGelCallByCallInstIdxKey)key );
		}
		else {
			GiKbJpaGelCallByCallInstIdxKey mapped = new GiKbJpaGelCallByCallInstIdxKey();
			mapped.setOptionalCallInstTenantId( key.getOptionalCallInstTenantId() );
			mapped.setOptionalCallInstGelCacheId( key.getOptionalCallInstGelCacheId() );
			mapped.setOptionalCallInstId( key.getOptionalCallInstId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGelCallByPrevInstIdxKey newByPrevInstIdxKey() {
		IGiKbGelCallByPrevInstIdxKey key = new GiKbJpaGelCallByPrevInstIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelCallByPrevInstIdxKey ensureByPrevInstIdxKey(IGiKbGelCallByPrevInstIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaGelCallByPrevInstIdxKey) {
			return( (GiKbJpaGelCallByPrevInstIdxKey)key );
		}
		else {
			GiKbJpaGelCallByPrevInstIdxKey mapped = new GiKbJpaGelCallByPrevInstIdxKey();
			mapped.setOptionalPrevInstTenantId( key.getOptionalPrevInstTenantId() );
			mapped.setOptionalPrevInstGelCacheId( key.getOptionalPrevInstGelCacheId() );
			mapped.setOptionalPrevInstGelInstId( key.getOptionalPrevInstGelInstId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGelCallByNextInstIdxKey newByNextInstIdxKey() {
		IGiKbGelCallByNextInstIdxKey key = new GiKbJpaGelCallByNextInstIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelCallByNextInstIdxKey ensureByNextInstIdxKey(IGiKbGelCallByNextInstIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaGelCallByNextInstIdxKey) {
			return( (GiKbJpaGelCallByNextInstIdxKey)key );
		}
		else {
			GiKbJpaGelCallByNextInstIdxKey mapped = new GiKbJpaGelCallByNextInstIdxKey();
			mapped.setOptionalNextInstTenantId( key.getOptionalNextInstTenantId() );
			mapped.setOptionalNextInstGelCacheId( key.getOptionalNextInstGelCacheId() );
			mapped.setOptionalNextInstGelInstId( key.getOptionalNextInstGelInstId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGelCall newRec() {
        IGiKbGelCall rec = new GiKbJpaGelCall();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelCall ensureRec(IGiKbGelCall rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof GiKbJpaGelCall) {
			return( (GiKbJpaGelCall)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IGiKbGelCall.CLASS_CODE: {
					GiKbJpaGelCall mapped = new GiKbJpaGelCall();
					mapped.set(rec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbGelCall",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbGelCall");
			}
		}
	}

    @Override
    public IGiKbGelCallH newHRec() {
        IGiKbGelCallH hrec = new GiKbJpaGelCallH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelCallH ensureHRec(IGiKbGelCallH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof GiKbJpaGelCallH) {
			return( (GiKbJpaGelCallH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IGiKbGelCall.CLASS_CODE: {
					GiKbJpaGelCallH mapped = new GiKbJpaGelCallH();
					mapped.set(hrec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbGelCall",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbGelCall");
			}
		}
	}
}
