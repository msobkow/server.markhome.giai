
// Description: Java 25 Factory service implementation for UuidType JPA objects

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
 *	Java 25 Factory service implementation for UuidType JPA objects.
 */
public class BusModelJpaUuidTypeFactoryService
    implements IBusModelUuidTypeFactory
{
    public BusModelJpaUuidTypeFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelUuidTypeBySchemaIdxKey newBySchemaIdxKey() {
		IBusModelUuidTypeBySchemaIdxKey key = new BusModelJpaUuidTypeBySchemaIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaUuidTypeBySchemaIdxKey ensureBySchemaIdxKey(IBusModelUuidTypeBySchemaIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaUuidTypeBySchemaIdxKey) {
			return( (BusModelJpaUuidTypeBySchemaIdxKey)key );
		}
		else {
			BusModelJpaUuidTypeBySchemaIdxKey mapped = new BusModelJpaUuidTypeBySchemaIdxKey();
			mapped.setRequiredSchemaDefId( key.getRequiredSchemaDefId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelUuidType newRec() {
        IBusModelUuidType rec = new BusModelJpaUuidType();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaUuidType ensureRec(IBusModelUuidType rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof BusModelJpaUuidType) {
			return( (BusModelJpaUuidType)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IBusModelUuidType.CLASS_CODE: {
					BusModelJpaUuidType mapped = new BusModelJpaUuidType();
					mapped.set(rec);
					return( mapped ); }
				case IBusModelUuidGen.CLASS_CODE: {
					BusModelJpaUuidGen mapped = new BusModelJpaUuidGen();
					mapped.set((IBusModelUuidGen)rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelUuidType",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelUuidType");
			}
		}
	}

    @Override
    public IBusModelUuidTypeH newHRec() {
        IBusModelUuidTypeH hrec = new BusModelJpaUuidTypeH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaUuidTypeH ensureHRec(IBusModelUuidTypeH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof BusModelJpaUuidTypeH) {
			return( (BusModelJpaUuidTypeH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IBusModelUuidType.CLASS_CODE: {
					BusModelJpaUuidTypeH mapped = new BusModelJpaUuidTypeH();
					mapped.set(hrec);
					return( mapped ); }
				case IBusModelUuidGen.CLASS_CODE: {
					BusModelJpaUuidGenH mapped = new BusModelJpaUuidGenH();
					mapped.set((IBusModelUuidGenH)hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelUuidType",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelUuidType");
			}
		}
	}
}
