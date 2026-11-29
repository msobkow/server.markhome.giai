
// Description: Java 25 Factory service implementation for ClearSubDep1 JPA objects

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
 *	Java 25 Factory service implementation for ClearSubDep1 JPA objects.
 */
public class BusModelJpaClearSubDep1FactoryService
    implements IBusModelClearSubDep1Factory
{
    public BusModelJpaClearSubDep1FactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelClearSubDep1ByClearTopDepIdxKey newByClearTopDepIdxKey() {
		IBusModelClearSubDep1ByClearTopDepIdxKey key = new BusModelJpaClearSubDep1ByClearTopDepIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaClearSubDep1ByClearTopDepIdxKey ensureByClearTopDepIdxKey(IBusModelClearSubDep1ByClearTopDepIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaClearSubDep1ByClearTopDepIdxKey) {
			return( (BusModelJpaClearSubDep1ByClearTopDepIdxKey)key );
		}
		else {
			BusModelJpaClearSubDep1ByClearTopDepIdxKey mapped = new BusModelJpaClearSubDep1ByClearTopDepIdxKey();
			mapped.setRequiredClearTopDepId( key.getRequiredClearTopDepId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelClearSubDep1ByUNameIdxKey newByUNameIdxKey() {
		IBusModelClearSubDep1ByUNameIdxKey key = new BusModelJpaClearSubDep1ByUNameIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaClearSubDep1ByUNameIdxKey ensureByUNameIdxKey(IBusModelClearSubDep1ByUNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaClearSubDep1ByUNameIdxKey) {
			return( (BusModelJpaClearSubDep1ByUNameIdxKey)key );
		}
		else {
			BusModelJpaClearSubDep1ByUNameIdxKey mapped = new BusModelJpaClearSubDep1ByUNameIdxKey();
			mapped.setRequiredClearTopDepId( key.getRequiredClearTopDepId() );
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelClearSubDep1 newRec() {
        IBusModelClearSubDep1 rec = new BusModelJpaClearSubDep1();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaClearSubDep1 ensureRec(IBusModelClearSubDep1 rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof BusModelJpaClearSubDep1) {
			return( (BusModelJpaClearSubDep1)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IBusModelClearSubDep1.CLASS_CODE: {
					BusModelJpaClearSubDep1 mapped = new BusModelJpaClearSubDep1();
					mapped.set(rec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelClearSubDep1",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelClearSubDep1");
			}
		}
	}

    @Override
    public IBusModelClearSubDep1H newHRec() {
        IBusModelClearSubDep1H hrec = new BusModelJpaClearSubDep1H();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaClearSubDep1H ensureHRec(IBusModelClearSubDep1H hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof BusModelJpaClearSubDep1H) {
			return( (BusModelJpaClearSubDep1H)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IBusModelClearSubDep1.CLASS_CODE: {
					BusModelJpaClearSubDep1H mapped = new BusModelJpaClearSubDep1H();
					mapped.set(hrec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelClearSubDep1",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelClearSubDep1");
			}
		}
	}
}
