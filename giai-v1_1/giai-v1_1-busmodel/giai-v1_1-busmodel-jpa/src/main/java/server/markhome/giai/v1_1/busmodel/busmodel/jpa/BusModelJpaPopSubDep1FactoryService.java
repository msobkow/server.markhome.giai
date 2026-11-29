
// Description: Java 25 Factory service implementation for PopSubDep1 JPA objects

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
 *	Java 25 Factory service implementation for PopSubDep1 JPA objects.
 */
public class BusModelJpaPopSubDep1FactoryService
    implements IBusModelPopSubDep1Factory
{
    public BusModelJpaPopSubDep1FactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelPopSubDep1ByPopTopDepIdxKey newByPopTopDepIdxKey() {
		IBusModelPopSubDep1ByPopTopDepIdxKey key = new BusModelJpaPopSubDep1ByPopTopDepIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaPopSubDep1ByPopTopDepIdxKey ensureByPopTopDepIdxKey(IBusModelPopSubDep1ByPopTopDepIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaPopSubDep1ByPopTopDepIdxKey) {
			return( (BusModelJpaPopSubDep1ByPopTopDepIdxKey)key );
		}
		else {
			BusModelJpaPopSubDep1ByPopTopDepIdxKey mapped = new BusModelJpaPopSubDep1ByPopTopDepIdxKey();
			mapped.setRequiredPopTopDepId( key.getRequiredPopTopDepId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelPopSubDep1ByUNameIdxKey newByUNameIdxKey() {
		IBusModelPopSubDep1ByUNameIdxKey key = new BusModelJpaPopSubDep1ByUNameIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaPopSubDep1ByUNameIdxKey ensureByUNameIdxKey(IBusModelPopSubDep1ByUNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaPopSubDep1ByUNameIdxKey) {
			return( (BusModelJpaPopSubDep1ByUNameIdxKey)key );
		}
		else {
			BusModelJpaPopSubDep1ByUNameIdxKey mapped = new BusModelJpaPopSubDep1ByUNameIdxKey();
			mapped.setRequiredPopTopDepId( key.getRequiredPopTopDepId() );
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelPopSubDep1 newRec() {
        IBusModelPopSubDep1 rec = new BusModelJpaPopSubDep1();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaPopSubDep1 ensureRec(IBusModelPopSubDep1 rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof BusModelJpaPopSubDep1) {
			return( (BusModelJpaPopSubDep1)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IBusModelPopSubDep1.CLASS_CODE: {
					BusModelJpaPopSubDep1 mapped = new BusModelJpaPopSubDep1();
					mapped.set(rec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelPopSubDep1",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelPopSubDep1");
			}
		}
	}

    @Override
    public IBusModelPopSubDep1H newHRec() {
        IBusModelPopSubDep1H hrec = new BusModelJpaPopSubDep1H();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaPopSubDep1H ensureHRec(IBusModelPopSubDep1H hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof BusModelJpaPopSubDep1H) {
			return( (BusModelJpaPopSubDep1H)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IBusModelPopSubDep1.CLASS_CODE: {
					BusModelJpaPopSubDep1H mapped = new BusModelJpaPopSubDep1H();
					mapped.set(hrec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelPopSubDep1",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelPopSubDep1");
			}
		}
	}
}
