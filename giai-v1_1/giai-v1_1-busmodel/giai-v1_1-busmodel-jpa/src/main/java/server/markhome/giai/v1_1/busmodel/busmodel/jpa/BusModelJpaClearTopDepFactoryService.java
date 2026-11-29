
// Description: Java 25 Factory service implementation for ClearTopDep JPA objects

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
 *	Java 25 Factory service implementation for ClearTopDep JPA objects.
 */
public class BusModelJpaClearTopDepFactoryService
    implements IBusModelClearTopDepFactory
{
    public BusModelJpaClearTopDepFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelClearTopDepByClrTopDepTblIdxKey newByClrTopDepTblIdxKey() {
		IBusModelClearTopDepByClrTopDepTblIdxKey key = new BusModelJpaClearTopDepByClrTopDepTblIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaClearTopDepByClrTopDepTblIdxKey ensureByClrTopDepTblIdxKey(IBusModelClearTopDepByClrTopDepTblIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaClearTopDepByClrTopDepTblIdxKey) {
			return( (BusModelJpaClearTopDepByClrTopDepTblIdxKey)key );
		}
		else {
			BusModelJpaClearTopDepByClrTopDepTblIdxKey mapped = new BusModelJpaClearTopDepByClrTopDepTblIdxKey();
			mapped.setRequiredTableId( key.getRequiredTableId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelClearTopDepByUNameIdxKey newByUNameIdxKey() {
		IBusModelClearTopDepByUNameIdxKey key = new BusModelJpaClearTopDepByUNameIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaClearTopDepByUNameIdxKey ensureByUNameIdxKey(IBusModelClearTopDepByUNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaClearTopDepByUNameIdxKey) {
			return( (BusModelJpaClearTopDepByUNameIdxKey)key );
		}
		else {
			BusModelJpaClearTopDepByUNameIdxKey mapped = new BusModelJpaClearTopDepByUNameIdxKey();
			mapped.setRequiredTableId( key.getRequiredTableId() );
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelClearTopDepByPrevIdxKey newByPrevIdxKey() {
		IBusModelClearTopDepByPrevIdxKey key = new BusModelJpaClearTopDepByPrevIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaClearTopDepByPrevIdxKey ensureByPrevIdxKey(IBusModelClearTopDepByPrevIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaClearTopDepByPrevIdxKey) {
			return( (BusModelJpaClearTopDepByPrevIdxKey)key );
		}
		else {
			BusModelJpaClearTopDepByPrevIdxKey mapped = new BusModelJpaClearTopDepByPrevIdxKey();
			mapped.setOptionalPrevId( key.getOptionalPrevId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelClearTopDepByNextIdxKey newByNextIdxKey() {
		IBusModelClearTopDepByNextIdxKey key = new BusModelJpaClearTopDepByNextIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaClearTopDepByNextIdxKey ensureByNextIdxKey(IBusModelClearTopDepByNextIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaClearTopDepByNextIdxKey) {
			return( (BusModelJpaClearTopDepByNextIdxKey)key );
		}
		else {
			BusModelJpaClearTopDepByNextIdxKey mapped = new BusModelJpaClearTopDepByNextIdxKey();
			mapped.setOptionalNextId( key.getOptionalNextId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelClearTopDep newRec() {
        IBusModelClearTopDep rec = new BusModelJpaClearTopDep();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaClearTopDep ensureRec(IBusModelClearTopDep rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof BusModelJpaClearTopDep) {
			return( (BusModelJpaClearTopDep)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IBusModelClearTopDep.CLASS_CODE: {
					BusModelJpaClearTopDep mapped = new BusModelJpaClearTopDep();
					mapped.set(rec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelClearTopDep",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelClearTopDep");
			}
		}
	}

    @Override
    public IBusModelClearTopDepH newHRec() {
        IBusModelClearTopDepH hrec = new BusModelJpaClearTopDepH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaClearTopDepH ensureHRec(IBusModelClearTopDepH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof BusModelJpaClearTopDepH) {
			return( (BusModelJpaClearTopDepH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IBusModelClearTopDep.CLASS_CODE: {
					BusModelJpaClearTopDepH mapped = new BusModelJpaClearTopDepH();
					mapped.set(hrec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelClearTopDep",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelClearTopDep");
			}
		}
	}
}
