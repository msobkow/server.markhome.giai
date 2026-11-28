
// Description: Java 25 Factory service implementation for TZTimestampType JPA objects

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

package server.markhome.giai.v1_1.internet.internet.jpa;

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
import server.markhome.giai.v1_1.internet.internet.*;
import server.markhome.giai.v1_1.secure.secure.jpa.*;
import server.markhome.giai.v1_1.internet.internet.jpa.*;

/*
 *	Java 25 Factory service implementation for TZTimestampType JPA objects.
 */
public class BusModelJpaTZTimestampTypeFactoryService
    implements IBusModelTZTimestampTypeFactory
{
    public BusModelJpaTZTimestampTypeFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelTZTimestampTypeBySchemaIdxKey newBySchemaIdxKey() {
		IBusModelTZTimestampTypeBySchemaIdxKey key = new BusModelJpaTZTimestampTypeBySchemaIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaTZTimestampTypeBySchemaIdxKey ensureBySchemaIdxKey(IBusModelTZTimestampTypeBySchemaIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaTZTimestampTypeBySchemaIdxKey) {
			return( (BusModelJpaTZTimestampTypeBySchemaIdxKey)key );
		}
		else {
			BusModelJpaTZTimestampTypeBySchemaIdxKey mapped = new BusModelJpaTZTimestampTypeBySchemaIdxKey();
			mapped.setRequiredSchemaDefId( key.getRequiredSchemaDefId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelTZTimestampType newRec() {
        IBusModelTZTimestampType rec = new BusModelJpaTZTimestampType();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaTZTimestampType ensureRec(IBusModelTZTimestampType rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof BusModelJpaTZTimestampType) {
			return( (BusModelJpaTZTimestampType)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IBusModelTZTimestampType.CLASS_CODE: {
					BusModelJpaTZTimestampType mapped = new BusModelJpaTZTimestampType();
					mapped.set(rec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelTZTimestampType",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelTZTimestampType");
			}
		}
	}

    @Override
    public IBusModelTZTimestampTypeH newHRec() {
        IBusModelTZTimestampTypeH hrec = new BusModelJpaTZTimestampTypeH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaTZTimestampTypeH ensureHRec(IBusModelTZTimestampTypeH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof BusModelJpaTZTimestampTypeH) {
			return( (BusModelJpaTZTimestampTypeH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IBusModelTZTimestampType.CLASS_CODE: {
					BusModelJpaTZTimestampTypeH mapped = new BusModelJpaTZTimestampTypeH();
					mapped.set(hrec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelTZTimestampType",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelTZTimestampType");
			}
		}
	}
}
