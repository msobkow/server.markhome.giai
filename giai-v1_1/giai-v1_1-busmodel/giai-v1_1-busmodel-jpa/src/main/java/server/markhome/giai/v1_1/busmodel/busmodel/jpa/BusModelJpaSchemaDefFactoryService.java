
// Description: Java 25 Factory service implementation for SchemaDef JPA objects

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
 *	Java 25 Factory service implementation for SchemaDef JPA objects.
 */
public class BusModelJpaSchemaDefFactoryService
    implements IBusModelSchemaDefFactory
{
    public BusModelJpaSchemaDefFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelSchemaDefByCTenantIdxKey newByCTenantIdxKey() {
		IBusModelSchemaDefByCTenantIdxKey key = new BusModelJpaSchemaDefByCTenantIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaSchemaDefByCTenantIdxKey ensureByCTenantIdxKey(IBusModelSchemaDefByCTenantIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaSchemaDefByCTenantIdxKey) {
			return( (BusModelJpaSchemaDefByCTenantIdxKey)key );
		}
		else {
			BusModelJpaSchemaDefByCTenantIdxKey mapped = new BusModelJpaSchemaDefByCTenantIdxKey();
			mapped.setRequiredCTenantId( key.getRequiredCTenantId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelSchemaDefByMinorVersionIdxKey newByMinorVersionIdxKey() {
		IBusModelSchemaDefByMinorVersionIdxKey key = new BusModelJpaSchemaDefByMinorVersionIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaSchemaDefByMinorVersionIdxKey ensureByMinorVersionIdxKey(IBusModelSchemaDefByMinorVersionIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaSchemaDefByMinorVersionIdxKey) {
			return( (BusModelJpaSchemaDefByMinorVersionIdxKey)key );
		}
		else {
			BusModelJpaSchemaDefByMinorVersionIdxKey mapped = new BusModelJpaSchemaDefByMinorVersionIdxKey();
			mapped.setRequiredMinorVersionId( key.getRequiredMinorVersionId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelSchemaDefByUNameIdxKey newByUNameIdxKey() {
		IBusModelSchemaDefByUNameIdxKey key = new BusModelJpaSchemaDefByUNameIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaSchemaDefByUNameIdxKey ensureByUNameIdxKey(IBusModelSchemaDefByUNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaSchemaDefByUNameIdxKey) {
			return( (BusModelJpaSchemaDefByUNameIdxKey)key );
		}
		else {
			BusModelJpaSchemaDefByUNameIdxKey mapped = new BusModelJpaSchemaDefByUNameIdxKey();
			mapped.setRequiredMinorVersionId( key.getRequiredMinorVersionId() );
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelSchemaDefByAuthEMailIdxKey newByAuthEMailIdxKey() {
		IBusModelSchemaDefByAuthEMailIdxKey key = new BusModelJpaSchemaDefByAuthEMailIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaSchemaDefByAuthEMailIdxKey ensureByAuthEMailIdxKey(IBusModelSchemaDefByAuthEMailIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaSchemaDefByAuthEMailIdxKey) {
			return( (BusModelJpaSchemaDefByAuthEMailIdxKey)key );
		}
		else {
			BusModelJpaSchemaDefByAuthEMailIdxKey mapped = new BusModelJpaSchemaDefByAuthEMailIdxKey();
			mapped.setRequiredCTenantId( key.getRequiredCTenantId() );
			mapped.setRequiredAuthorEMail( key.getRequiredAuthorEMail() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelSchemaDefByProjectURLIdxKey newByProjectURLIdxKey() {
		IBusModelSchemaDefByProjectURLIdxKey key = new BusModelJpaSchemaDefByProjectURLIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaSchemaDefByProjectURLIdxKey ensureByProjectURLIdxKey(IBusModelSchemaDefByProjectURLIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaSchemaDefByProjectURLIdxKey) {
			return( (BusModelJpaSchemaDefByProjectURLIdxKey)key );
		}
		else {
			BusModelJpaSchemaDefByProjectURLIdxKey mapped = new BusModelJpaSchemaDefByProjectURLIdxKey();
			mapped.setRequiredCTenantId( key.getRequiredCTenantId() );
			mapped.setRequiredProjectURL( key.getRequiredProjectURL() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelSchemaDefByPubURIIdxKey newByPubURIIdxKey() {
		IBusModelSchemaDefByPubURIIdxKey key = new BusModelJpaSchemaDefByPubURIIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaSchemaDefByPubURIIdxKey ensureByPubURIIdxKey(IBusModelSchemaDefByPubURIIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaSchemaDefByPubURIIdxKey) {
			return( (BusModelJpaSchemaDefByPubURIIdxKey)key );
		}
		else {
			BusModelJpaSchemaDefByPubURIIdxKey mapped = new BusModelJpaSchemaDefByPubURIIdxKey();
			mapped.setRequiredCTenantId( key.getRequiredCTenantId() );
			mapped.setRequiredPublishURI( key.getRequiredPublishURI() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelSchemaDef newRec() {
        IBusModelSchemaDef rec = new BusModelJpaSchemaDef();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaSchemaDef ensureRec(IBusModelSchemaDef rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof BusModelJpaSchemaDef) {
			return( (BusModelJpaSchemaDef)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IBusModelSchemaDef.CLASS_CODE: {
					BusModelJpaSchemaDef mapped = new BusModelJpaSchemaDef();
					mapped.set(rec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelSchemaDef",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelSchemaDef");
			}
		}
	}

    @Override
    public IBusModelSchemaDefH newHRec() {
        IBusModelSchemaDefH hrec = new BusModelJpaSchemaDefH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaSchemaDefH ensureHRec(IBusModelSchemaDefH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof BusModelJpaSchemaDefH) {
			return( (BusModelJpaSchemaDefH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IBusModelSchemaDef.CLASS_CODE: {
					BusModelJpaSchemaDefH mapped = new BusModelJpaSchemaDefH();
					mapped.set(hrec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelSchemaDef",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelSchemaDef");
			}
		}
	}
}
