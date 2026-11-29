
// Description: Java 25 Factory service implementation for TZDateCol JPA objects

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
 *	Java 25 Factory service implementation for TZDateCol JPA objects.
 */
public class BusModelJpaTZDateColFactoryService
    implements IBusModelTZDateColFactory
{
    public BusModelJpaTZDateColFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelTZDateColByTableIdxKey newByTableIdxKey() {
		IBusModelTZDateColByTableIdxKey key = new BusModelJpaTZDateColByTableIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaTZDateColByTableIdxKey ensureByTableIdxKey(IBusModelTZDateColByTableIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaTZDateColByTableIdxKey) {
			return( (BusModelJpaTZDateColByTableIdxKey)key );
		}
		else {
			BusModelJpaTZDateColByTableIdxKey mapped = new BusModelJpaTZDateColByTableIdxKey();
			mapped.setRequiredTableId( key.getRequiredTableId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelTZDateCol newRec() {
        IBusModelTZDateCol rec = new BusModelJpaTZDateCol();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaTZDateCol ensureRec(IBusModelTZDateCol rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof BusModelJpaTZDateCol) {
			return( (BusModelJpaTZDateCol)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IBusModelTZDateCol.CLASS_CODE: {
					BusModelJpaTZDateCol mapped = new BusModelJpaTZDateCol();
					mapped.set(rec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelTZDateCol",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelTZDateCol");
			}
		}
	}

    @Override
    public IBusModelTZDateColH newHRec() {
        IBusModelTZDateColH hrec = new BusModelJpaTZDateColH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaTZDateColH ensureHRec(IBusModelTZDateColH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof BusModelJpaTZDateColH) {
			return( (BusModelJpaTZDateColH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IBusModelTZDateCol.CLASS_CODE: {
					BusModelJpaTZDateColH mapped = new BusModelJpaTZDateColH();
					mapped.set(hrec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelTZDateCol",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelTZDateCol");
			}
		}
	}
}
