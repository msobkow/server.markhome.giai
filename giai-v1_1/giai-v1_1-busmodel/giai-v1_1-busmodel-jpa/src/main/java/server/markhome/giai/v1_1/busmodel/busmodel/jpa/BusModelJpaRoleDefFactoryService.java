
// Description: Java 25 Factory service implementation for RoleDef JPA objects

/*
 *	server.markhome.giai.BusModel
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model
 *	
 *	Copyright 2016-2027 Mark Stephen Sobkow
 *	
 *	This file is part of the Yorkton Code Fractal Business Model.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model
 *	is available under dual commercial license from Mark Stephen Sobkow, or under the terms
 *	of the GNU General Public License, Version 3 or later with classpath exception.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model is
 *	free software: you can redistribute it and/or modify it under the terms of the GNU General
 *	Public License as published by the Free Software Foundation, either version 3 of the License, or
 *	(at your option) any later version.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model is
 *	distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY; without even
 *	the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE express or
 *	implied unless required by Canadian Software Standards or International Law and Treaties.
 *	
 *	You should have received a copy of the GNU General Public License along with
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model.
 *	If not, see https://www.gnu.org/licenses/.
 *	
 *	If you wish to modify and use this code without publishing your changes, or integrate
 *	it with proprietary code, please contact Mark Stephen Sobkow for a commercial license
 *	at mark.sobkow@gmail.com
 *	
 */

package server.markhome.giai.v1_1.busmodel.busmodel.jpa;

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
import server.markhome.giai.v1_1.secure.secure.*;
import server.markhome.giai.v1_1.internet.internet.*;
import server.markhome.giai.v1_1.busmodel.busmodel.*;
import server.markhome.giai.v1_1.secure.secure.jpa.*;
import server.markhome.giai.v1_1.internet.internet.jpa.*;

/*
 *	Java 25 Factory service implementation for RoleDef JPA objects.
 */
public class BusModelJpaRoleDefFactoryService
    implements IBusModelRoleDefFactory
{
    public BusModelJpaRoleDefFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelRoleDefHPKey newHPKey() {
        IBusModelRoleDefHPKey hpkey = new BusModelJpaRoleDefHPKey();
        return( hpkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaRoleDefHPKey ensureHPKey(IBusModelRoleDefHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof BusModelJpaRoleDefHPKey) {
			return( (BusModelJpaRoleDefHPKey)key );
		}
		else {
			BusModelJpaRoleDefHPKey mapped = new BusModelJpaRoleDefHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredId( key.getRequiredId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelRoleDefByUNameIdxKey newByUNameIdxKey() {
		IBusModelRoleDefByUNameIdxKey key = new BusModelJpaRoleDefByUNameIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaRoleDefByUNameIdxKey ensureByUNameIdxKey(IBusModelRoleDefByUNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaRoleDefByUNameIdxKey) {
			return( (BusModelJpaRoleDefByUNameIdxKey)key );
		}
		else {
			BusModelJpaRoleDefByUNameIdxKey mapped = new BusModelJpaRoleDefByUNameIdxKey();
			mapped.setRequiredScopeId( key.getRequiredScopeId() );
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelRoleDefByScopeIdxKey newByScopeIdxKey() {
		IBusModelRoleDefByScopeIdxKey key = new BusModelJpaRoleDefByScopeIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaRoleDefByScopeIdxKey ensureByScopeIdxKey(IBusModelRoleDefByScopeIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaRoleDefByScopeIdxKey) {
			return( (BusModelJpaRoleDefByScopeIdxKey)key );
		}
		else {
			BusModelJpaRoleDefByScopeIdxKey mapped = new BusModelJpaRoleDefByScopeIdxKey();
			mapped.setRequiredScopeId( key.getRequiredScopeId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelRoleDefByDefSchemaIdxKey newByDefSchemaIdxKey() {
		IBusModelRoleDefByDefSchemaIdxKey key = new BusModelJpaRoleDefByDefSchemaIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaRoleDefByDefSchemaIdxKey ensureByDefSchemaIdxKey(IBusModelRoleDefByDefSchemaIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaRoleDefByDefSchemaIdxKey) {
			return( (BusModelJpaRoleDefByDefSchemaIdxKey)key );
		}
		else {
			BusModelJpaRoleDefByDefSchemaIdxKey mapped = new BusModelJpaRoleDefByDefSchemaIdxKey();
			mapped.setOptionalDefSchemaId( key.getOptionalDefSchemaId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelRoleDefByUDefIdxKey newByUDefIdxKey() {
		IBusModelRoleDefByUDefIdxKey key = new BusModelJpaRoleDefByUDefIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaRoleDefByUDefIdxKey ensureByUDefIdxKey(IBusModelRoleDefByUDefIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaRoleDefByUDefIdxKey) {
			return( (BusModelJpaRoleDefByUDefIdxKey)key );
		}
		else {
			BusModelJpaRoleDefByUDefIdxKey mapped = new BusModelJpaRoleDefByUDefIdxKey();
			mapped.setRequiredScopeId( key.getRequiredScopeId() );
			mapped.setOptionalDefSchemaId( key.getOptionalDefSchemaId() );
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelRoleDef newRec() {
        IBusModelRoleDef rec = new BusModelJpaRoleDef();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaRoleDef ensureRec(IBusModelRoleDef rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof BusModelJpaRoleDef) {
			return( (BusModelJpaRoleDef)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IBusModelRoleDef.CLASS_CODE: {
					BusModelJpaRoleDef mapped = new BusModelJpaRoleDef();
					mapped.set(rec);
					return( mapped ); }
				case IBusModelSchemaRole.CLASS_CODE: {
					BusModelJpaSchemaRole mapped = new BusModelJpaSchemaRole();
					mapped.set((IBusModelSchemaRole)rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelRoleDef",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelRoleDef");
			}
		}
	}

    @Override
    public IBusModelRoleDefH newHRec() {
        IBusModelRoleDefH hrec = new BusModelJpaRoleDefH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaRoleDefH ensureHRec(IBusModelRoleDefH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof BusModelJpaRoleDefH) {
			return( (BusModelJpaRoleDefH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IBusModelRoleDef.CLASS_CODE: {
					BusModelJpaRoleDefH mapped = new BusModelJpaRoleDefH();
					mapped.set(hrec);
					return( mapped ); }
				case IBusModelSchemaRole.CLASS_CODE: {
					BusModelJpaSchemaRoleH mapped = new BusModelJpaSchemaRoleH();
					mapped.set((IBusModelSchemaRoleH)hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelRoleDef",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelRoleDef");
			}
		}
	}
}
