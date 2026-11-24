
// Description: Java 25 Factory service implementation for HostNode JPA objects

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
 *	Java 25 Factory service implementation for HostNode JPA objects.
 */
public class GiKbJpaHostNodeFactoryService
    implements IGiKbHostNodeFactory
{
    public GiKbJpaHostNodeFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbHostNodePKey newPKey() {
        IGiKbHostNodePKey pkey = new GiKbJpaHostNodePKey();
        return( pkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaHostNodePKey ensurePKey(IGiKbHostNodePKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaHostNodePKey) {
			return( (GiKbJpaHostNodePKey)key );
		}
		else {
			GiKbJpaHostNodePKey mapped = new GiKbJpaHostNodePKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredHostNodeId( key.getRequiredHostNodeId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbHostNodeHPKey newHPKey() {
        IGiKbHostNodeHPKey hpkey = new GiKbJpaHostNodeHPKey();
        return( hpkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaHostNodeHPKey ensureHPKey(IGiKbHostNodeHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof GiKbJpaHostNodeHPKey) {
			return( (GiKbJpaHostNodeHPKey)key );
		}
		else {
			GiKbJpaHostNodeHPKey mapped = new GiKbJpaHostNodeHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredHostNodeId( key.getRequiredHostNodeId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbHostNodeByClusterIdxKey newByClusterIdxKey() {
		IGiKbHostNodeByClusterIdxKey key = new GiKbJpaHostNodeByClusterIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaHostNodeByClusterIdxKey ensureByClusterIdxKey(IGiKbHostNodeByClusterIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaHostNodeByClusterIdxKey) {
			return( (GiKbJpaHostNodeByClusterIdxKey)key );
		}
		else {
			GiKbJpaHostNodeByClusterIdxKey mapped = new GiKbJpaHostNodeByClusterIdxKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbHostNodeByUDescrIdxKey newByUDescrIdxKey() {
		IGiKbHostNodeByUDescrIdxKey key = new GiKbJpaHostNodeByUDescrIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaHostNodeByUDescrIdxKey ensureByUDescrIdxKey(IGiKbHostNodeByUDescrIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaHostNodeByUDescrIdxKey) {
			return( (GiKbJpaHostNodeByUDescrIdxKey)key );
		}
		else {
			GiKbJpaHostNodeByUDescrIdxKey mapped = new GiKbJpaHostNodeByUDescrIdxKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredDescription( key.getRequiredDescription() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbHostNodeByHostNameIdxKey newByHostNameIdxKey() {
		IGiKbHostNodeByHostNameIdxKey key = new GiKbJpaHostNodeByHostNameIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaHostNodeByHostNameIdxKey ensureByHostNameIdxKey(IGiKbHostNodeByHostNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaHostNodeByHostNameIdxKey) {
			return( (GiKbJpaHostNodeByHostNameIdxKey)key );
		}
		else {
			GiKbJpaHostNodeByHostNameIdxKey mapped = new GiKbJpaHostNodeByHostNameIdxKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredHostName( key.getRequiredHostName() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbHostNode newRec() {
        IGiKbHostNode rec = new GiKbJpaHostNode();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaHostNode ensureRec(IGiKbHostNode rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof GiKbJpaHostNode) {
			return( (GiKbJpaHostNode)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IGiKbHostNode.CLASS_CODE: {
					GiKbJpaHostNode mapped = new GiKbJpaHostNode();
					mapped.set(rec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbHostNode",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbHostNode");
			}
		}
	}

    @Override
    public IGiKbHostNodeH newHRec() {
        IGiKbHostNodeH hrec = new GiKbJpaHostNodeH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaHostNodeH ensureHRec(IGiKbHostNodeH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof GiKbJpaHostNodeH) {
			return( (GiKbJpaHostNodeH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IGiKbHostNode.CLASS_CODE: {
					GiKbJpaHostNodeH mapped = new GiKbJpaHostNodeH();
					mapped.set(hrec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbHostNode",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbHostNode");
			}
		}
	}
}
