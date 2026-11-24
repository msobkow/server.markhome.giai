
// Description: Java 25 Factory service implementation for SysCluster JPA objects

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
 *	Java 25 Factory service implementation for SysCluster JPA objects.
 */
public class GiKbJpaSysClusterFactoryService
    implements IGiKbSysClusterFactory
{
    public GiKbJpaSysClusterFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSysClusterHPKey newHPKey() {
        IGiKbSysClusterHPKey hpkey = new GiKbJpaSysClusterHPKey();
        return( hpkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSysClusterHPKey ensureHPKey(IGiKbSysClusterHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof GiKbJpaSysClusterHPKey) {
			return( (GiKbJpaSysClusterHPKey)key );
		}
		else {
			GiKbJpaSysClusterHPKey mapped = new GiKbJpaSysClusterHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredSingletonId( key.getRequiredSingletonId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSysClusterByClusterIdxKey newByClusterIdxKey() {
		IGiKbSysClusterByClusterIdxKey key = new GiKbJpaSysClusterByClusterIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSysClusterByClusterIdxKey ensureByClusterIdxKey(IGiKbSysClusterByClusterIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaSysClusterByClusterIdxKey) {
			return( (GiKbJpaSysClusterByClusterIdxKey)key );
		}
		else {
			GiKbJpaSysClusterByClusterIdxKey mapped = new GiKbJpaSysClusterByClusterIdxKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSysCluster newRec() {
        IGiKbSysCluster rec = new GiKbJpaSysCluster();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSysCluster ensureRec(IGiKbSysCluster rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof GiKbJpaSysCluster) {
			return( (GiKbJpaSysCluster)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IGiKbSysCluster.CLASS_CODE: {
					GiKbJpaSysCluster mapped = new GiKbJpaSysCluster();
					mapped.set(rec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbSysCluster",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbSysCluster");
			}
		}
	}

    @Override
    public IGiKbSysClusterH newHRec() {
        IGiKbSysClusterH hrec = new GiKbJpaSysClusterH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSysClusterH ensureHRec(IGiKbSysClusterH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof GiKbJpaSysClusterH) {
			return( (GiKbJpaSysClusterH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IGiKbSysCluster.CLASS_CODE: {
					GiKbJpaSysClusterH mapped = new GiKbJpaSysClusterH();
					mapped.set(hrec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbSysCluster",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbSysCluster");
			}
		}
	}
}
