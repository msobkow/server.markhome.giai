
// Description: Java 25 Factory service implementation for ToolSet JPA objects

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
 *	Java 25 Factory service implementation for ToolSet JPA objects.
 */
public class GiKbJpaToolSetFactoryService
    implements IGiKbToolSetFactory
{
    public GiKbJpaToolSetFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbToolSetHPKey newHPKey() {
        IGiKbToolSetHPKey hpkey = new GiKbJpaToolSetHPKey();
        return( hpkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaToolSetHPKey ensureHPKey(IGiKbToolSetHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof GiKbJpaToolSetHPKey) {
			return( (GiKbJpaToolSetHPKey)key );
		}
		else {
			GiKbJpaToolSetHPKey mapped = new GiKbJpaToolSetHPKey();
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
    public IGiKbToolSetByNameIdxKey newByNameIdxKey() {
		IGiKbToolSetByNameIdxKey key = new GiKbJpaToolSetByNameIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaToolSetByNameIdxKey ensureByNameIdxKey(IGiKbToolSetByNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaToolSetByNameIdxKey) {
			return( (GiKbJpaToolSetByNameIdxKey)key );
		}
		else {
			GiKbJpaToolSetByNameIdxKey mapped = new GiKbJpaToolSetByNameIdxKey();
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbToolSetByTool0IdxKey newByTool0IdxKey() {
		IGiKbToolSetByTool0IdxKey key = new GiKbJpaToolSetByTool0IdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaToolSetByTool0IdxKey ensureByTool0IdxKey(IGiKbToolSetByTool0IdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaToolSetByTool0IdxKey) {
			return( (GiKbJpaToolSetByTool0IdxKey)key );
		}
		else {
			GiKbJpaToolSetByTool0IdxKey mapped = new GiKbJpaToolSetByTool0IdxKey();
			mapped.setRequiredToolId0( key.getRequiredToolId0() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbToolSetByTool1IdxKey newByTool1IdxKey() {
		IGiKbToolSetByTool1IdxKey key = new GiKbJpaToolSetByTool1IdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaToolSetByTool1IdxKey ensureByTool1IdxKey(IGiKbToolSetByTool1IdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaToolSetByTool1IdxKey) {
			return( (GiKbJpaToolSetByTool1IdxKey)key );
		}
		else {
			GiKbJpaToolSetByTool1IdxKey mapped = new GiKbJpaToolSetByTool1IdxKey();
			mapped.setOptionalToolId1( key.getOptionalToolId1() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbToolSetByTool2IdxKey newByTool2IdxKey() {
		IGiKbToolSetByTool2IdxKey key = new GiKbJpaToolSetByTool2IdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaToolSetByTool2IdxKey ensureByTool2IdxKey(IGiKbToolSetByTool2IdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaToolSetByTool2IdxKey) {
			return( (GiKbJpaToolSetByTool2IdxKey)key );
		}
		else {
			GiKbJpaToolSetByTool2IdxKey mapped = new GiKbJpaToolSetByTool2IdxKey();
			mapped.setOptionalToolId2( key.getOptionalToolId2() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbToolSetByTool3IdxKey newByTool3IdxKey() {
		IGiKbToolSetByTool3IdxKey key = new GiKbJpaToolSetByTool3IdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaToolSetByTool3IdxKey ensureByTool3IdxKey(IGiKbToolSetByTool3IdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaToolSetByTool3IdxKey) {
			return( (GiKbJpaToolSetByTool3IdxKey)key );
		}
		else {
			GiKbJpaToolSetByTool3IdxKey mapped = new GiKbJpaToolSetByTool3IdxKey();
			mapped.setOptionalToolId3( key.getOptionalToolId3() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbToolSetByTool4IdxKey newByTool4IdxKey() {
		IGiKbToolSetByTool4IdxKey key = new GiKbJpaToolSetByTool4IdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaToolSetByTool4IdxKey ensureByTool4IdxKey(IGiKbToolSetByTool4IdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaToolSetByTool4IdxKey) {
			return( (GiKbJpaToolSetByTool4IdxKey)key );
		}
		else {
			GiKbJpaToolSetByTool4IdxKey mapped = new GiKbJpaToolSetByTool4IdxKey();
			mapped.setOptionalToolId4( key.getOptionalToolId4() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbToolSetByTool5IdxKey newByTool5IdxKey() {
		IGiKbToolSetByTool5IdxKey key = new GiKbJpaToolSetByTool5IdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaToolSetByTool5IdxKey ensureByTool5IdxKey(IGiKbToolSetByTool5IdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaToolSetByTool5IdxKey) {
			return( (GiKbJpaToolSetByTool5IdxKey)key );
		}
		else {
			GiKbJpaToolSetByTool5IdxKey mapped = new GiKbJpaToolSetByTool5IdxKey();
			mapped.setOptionalToolId5( key.getOptionalToolId5() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbToolSetByTool6IdxKey newByTool6IdxKey() {
		IGiKbToolSetByTool6IdxKey key = new GiKbJpaToolSetByTool6IdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaToolSetByTool6IdxKey ensureByTool6IdxKey(IGiKbToolSetByTool6IdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaToolSetByTool6IdxKey) {
			return( (GiKbJpaToolSetByTool6IdxKey)key );
		}
		else {
			GiKbJpaToolSetByTool6IdxKey mapped = new GiKbJpaToolSetByTool6IdxKey();
			mapped.setOptionalToolId6( key.getOptionalToolId6() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbToolSetByTool7IdxKey newByTool7IdxKey() {
		IGiKbToolSetByTool7IdxKey key = new GiKbJpaToolSetByTool7IdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaToolSetByTool7IdxKey ensureByTool7IdxKey(IGiKbToolSetByTool7IdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaToolSetByTool7IdxKey) {
			return( (GiKbJpaToolSetByTool7IdxKey)key );
		}
		else {
			GiKbJpaToolSetByTool7IdxKey mapped = new GiKbJpaToolSetByTool7IdxKey();
			mapped.setOptionalToolId7( key.getOptionalToolId7() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbToolSet newRec() {
        IGiKbToolSet rec = new GiKbJpaToolSet();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaToolSet ensureRec(IGiKbToolSet rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof GiKbJpaToolSet) {
			return( (GiKbJpaToolSet)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IGiKbToolSet.CLASS_CODE: {
					GiKbJpaToolSet mapped = new GiKbJpaToolSet();
					mapped.set(rec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbToolSet",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbToolSet");
			}
		}
	}

    @Override
    public IGiKbToolSetH newHRec() {
        IGiKbToolSetH hrec = new GiKbJpaToolSetH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaToolSetH ensureHRec(IGiKbToolSetH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof GiKbJpaToolSetH) {
			return( (GiKbJpaToolSetH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IGiKbToolSet.CLASS_CODE: {
					GiKbJpaToolSetH mapped = new GiKbJpaToolSetH();
					mapped.set(hrec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbToolSet",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbToolSet");
			}
		}
	}
}
