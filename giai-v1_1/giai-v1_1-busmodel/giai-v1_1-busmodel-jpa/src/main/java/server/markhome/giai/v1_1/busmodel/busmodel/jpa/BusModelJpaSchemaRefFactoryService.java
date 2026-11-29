
// Description: Java 25 Factory service implementation for SchemaRef JPA objects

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
 *	Java 25 Factory service implementation for SchemaRef JPA objects.
 */
public class BusModelJpaSchemaRefFactoryService
    implements IBusModelSchemaRefFactory
{
    public BusModelJpaSchemaRefFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelSchemaRefBySchemaIdxKey newBySchemaIdxKey() {
		IBusModelSchemaRefBySchemaIdxKey key = new BusModelJpaSchemaRefBySchemaIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaSchemaRefBySchemaIdxKey ensureBySchemaIdxKey(IBusModelSchemaRefBySchemaIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaSchemaRefBySchemaIdxKey) {
			return( (BusModelJpaSchemaRefBySchemaIdxKey)key );
		}
		else {
			BusModelJpaSchemaRefBySchemaIdxKey mapped = new BusModelJpaSchemaRefBySchemaIdxKey();
			mapped.setRequiredSchemaId( key.getRequiredSchemaId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelSchemaRefByUNameIdxKey newByUNameIdxKey() {
		IBusModelSchemaRefByUNameIdxKey key = new BusModelJpaSchemaRefByUNameIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaSchemaRefByUNameIdxKey ensureByUNameIdxKey(IBusModelSchemaRefByUNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaSchemaRefByUNameIdxKey) {
			return( (BusModelJpaSchemaRefByUNameIdxKey)key );
		}
		else {
			BusModelJpaSchemaRefByUNameIdxKey mapped = new BusModelJpaSchemaRefByUNameIdxKey();
			mapped.setRequiredSchemaId( key.getRequiredSchemaId() );
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelSchemaRefByRefSchemaIdxKey newByRefSchemaIdxKey() {
		IBusModelSchemaRefByRefSchemaIdxKey key = new BusModelJpaSchemaRefByRefSchemaIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaSchemaRefByRefSchemaIdxKey ensureByRefSchemaIdxKey(IBusModelSchemaRefByRefSchemaIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaSchemaRefByRefSchemaIdxKey) {
			return( (BusModelJpaSchemaRefByRefSchemaIdxKey)key );
		}
		else {
			BusModelJpaSchemaRefByRefSchemaIdxKey mapped = new BusModelJpaSchemaRefByRefSchemaIdxKey();
			mapped.setOptionalRefSchemaId( key.getOptionalRefSchemaId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelSchemaRefByPrevIdxKey newByPrevIdxKey() {
		IBusModelSchemaRefByPrevIdxKey key = new BusModelJpaSchemaRefByPrevIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaSchemaRefByPrevIdxKey ensureByPrevIdxKey(IBusModelSchemaRefByPrevIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaSchemaRefByPrevIdxKey) {
			return( (BusModelJpaSchemaRefByPrevIdxKey)key );
		}
		else {
			BusModelJpaSchemaRefByPrevIdxKey mapped = new BusModelJpaSchemaRefByPrevIdxKey();
			mapped.setOptionalPrevId( key.getOptionalPrevId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelSchemaRefByNextIdxKey newByNextIdxKey() {
		IBusModelSchemaRefByNextIdxKey key = new BusModelJpaSchemaRefByNextIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaSchemaRefByNextIdxKey ensureByNextIdxKey(IBusModelSchemaRefByNextIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaSchemaRefByNextIdxKey) {
			return( (BusModelJpaSchemaRefByNextIdxKey)key );
		}
		else {
			BusModelJpaSchemaRefByNextIdxKey mapped = new BusModelJpaSchemaRefByNextIdxKey();
			mapped.setOptionalNextId( key.getOptionalNextId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelSchemaRef newRec() {
        IBusModelSchemaRef rec = new BusModelJpaSchemaRef();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaSchemaRef ensureRec(IBusModelSchemaRef rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof BusModelJpaSchemaRef) {
			return( (BusModelJpaSchemaRef)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IBusModelSchemaRef.CLASS_CODE: {
					BusModelJpaSchemaRef mapped = new BusModelJpaSchemaRef();
					mapped.set(rec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelSchemaRef",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelSchemaRef");
			}
		}
	}

    @Override
    public IBusModelSchemaRefH newHRec() {
        IBusModelSchemaRefH hrec = new BusModelJpaSchemaRefH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaSchemaRefH ensureHRec(IBusModelSchemaRefH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof BusModelJpaSchemaRefH) {
			return( (BusModelJpaSchemaRefH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IBusModelSchemaRef.CLASS_CODE: {
					BusModelJpaSchemaRefH mapped = new BusModelJpaSchemaRefH();
					mapped.set(hrec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelSchemaRef",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelSchemaRef");
			}
		}
	}
}
