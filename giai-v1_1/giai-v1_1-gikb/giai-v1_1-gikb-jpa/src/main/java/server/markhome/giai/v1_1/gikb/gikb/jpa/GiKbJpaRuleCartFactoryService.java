
// Description: Java 25 Factory service implementation for RuleCart JPA objects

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
 *	Java 25 Factory service implementation for RuleCart JPA objects.
 */
public class GiKbJpaRuleCartFactoryService
    implements IGiKbRuleCartFactory
{
    public GiKbJpaRuleCartFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbRuleCartPKey newPKey() {
        IGiKbRuleCartPKey pkey = new GiKbJpaRuleCartPKey();
        return( pkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaRuleCartPKey ensurePKey(IGiKbRuleCartPKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaRuleCartPKey) {
			return( (GiKbJpaRuleCartPKey)key );
		}
		else {
			GiKbJpaRuleCartPKey mapped = new GiKbJpaRuleCartPKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			mapped.setRequiredId( key.getRequiredId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbRuleCartHPKey newHPKey() {
        IGiKbRuleCartHPKey hpkey = new GiKbJpaRuleCartHPKey();
        return( hpkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaRuleCartHPKey ensureHPKey(IGiKbRuleCartHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof GiKbJpaRuleCartHPKey) {
			return( (GiKbJpaRuleCartHPKey)key );
		}
		else {
			GiKbJpaRuleCartHPKey mapped = new GiKbJpaRuleCartHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			mapped.setRequiredId( key.getRequiredId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbRuleCartByTenantIdxKey newByTenantIdxKey() {
		IGiKbRuleCartByTenantIdxKey key = new GiKbJpaRuleCartByTenantIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaRuleCartByTenantIdxKey ensureByTenantIdxKey(IGiKbRuleCartByTenantIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaRuleCartByTenantIdxKey) {
			return( (GiKbJpaRuleCartByTenantIdxKey)key );
		}
		else {
			GiKbJpaRuleCartByTenantIdxKey mapped = new GiKbJpaRuleCartByTenantIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbRuleCartByNameIdxKey newByNameIdxKey() {
		IGiKbRuleCartByNameIdxKey key = new GiKbJpaRuleCartByNameIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaRuleCartByNameIdxKey ensureByNameIdxKey(IGiKbRuleCartByNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaRuleCartByNameIdxKey) {
			return( (GiKbJpaRuleCartByNameIdxKey)key );
		}
		else {
			GiKbJpaRuleCartByNameIdxKey mapped = new GiKbJpaRuleCartByNameIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbRuleCart newRec() {
        IGiKbRuleCart rec = new GiKbJpaRuleCart();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaRuleCart ensureRec(IGiKbRuleCart rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof GiKbJpaRuleCart) {
			return( (GiKbJpaRuleCart)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IGiKbRuleCart.CLASS_CODE: {
					GiKbJpaRuleCart mapped = new GiKbJpaRuleCart();
					mapped.set(rec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbRuleCart",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbRuleCart");
			}
		}
	}

    @Override
    public IGiKbRuleCartH newHRec() {
        IGiKbRuleCartH hrec = new GiKbJpaRuleCartH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaRuleCartH ensureHRec(IGiKbRuleCartH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof GiKbJpaRuleCartH) {
			return( (GiKbJpaRuleCartH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IGiKbRuleCart.CLASS_CODE: {
					GiKbJpaRuleCartH mapped = new GiKbJpaRuleCartH();
					mapped.set(hrec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbRuleCart",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbRuleCart");
			}
		}
	}
}
