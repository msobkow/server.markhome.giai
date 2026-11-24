
// Description: Java 25 Factory service implementation for DbKeyHash256Type JPA objects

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
 *	Java 25 Factory service implementation for DbKeyHash256Type JPA objects.
 */
public class BusModelJpaDbKeyHash256TypeFactoryService
    implements IBusModelDbKeyHash256TypeFactory
{
    public BusModelJpaDbKeyHash256TypeFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelDbKeyHash256TypeBySchemaIdxKey newBySchemaIdxKey() {
		IBusModelDbKeyHash256TypeBySchemaIdxKey key = new BusModelJpaDbKeyHash256TypeBySchemaIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaDbKeyHash256TypeBySchemaIdxKey ensureBySchemaIdxKey(IBusModelDbKeyHash256TypeBySchemaIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaDbKeyHash256TypeBySchemaIdxKey) {
			return( (BusModelJpaDbKeyHash256TypeBySchemaIdxKey)key );
		}
		else {
			BusModelJpaDbKeyHash256TypeBySchemaIdxKey mapped = new BusModelJpaDbKeyHash256TypeBySchemaIdxKey();
			mapped.setRequiredSchemaDefId( key.getRequiredSchemaDefId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelDbKeyHash256Type newRec() {
        IBusModelDbKeyHash256Type rec = new BusModelJpaDbKeyHash256Type();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaDbKeyHash256Type ensureRec(IBusModelDbKeyHash256Type rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof BusModelJpaDbKeyHash256Type) {
			return( (BusModelJpaDbKeyHash256Type)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IBusModelDbKeyHash256Type.CLASS_CODE: {
					BusModelJpaDbKeyHash256Type mapped = new BusModelJpaDbKeyHash256Type();
					mapped.set(rec);
					return( mapped ); }
				case IBusModelDbKeyHash256Gen.CLASS_CODE: {
					BusModelJpaDbKeyHash256Gen mapped = new BusModelJpaDbKeyHash256Gen();
					mapped.set((IBusModelDbKeyHash256Gen)rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelDbKeyHash256Type",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelDbKeyHash256Type");
			}
		}
	}

    @Override
    public IBusModelDbKeyHash256TypeH newHRec() {
        IBusModelDbKeyHash256TypeH hrec = new BusModelJpaDbKeyHash256TypeH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaDbKeyHash256TypeH ensureHRec(IBusModelDbKeyHash256TypeH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof BusModelJpaDbKeyHash256TypeH) {
			return( (BusModelJpaDbKeyHash256TypeH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IBusModelDbKeyHash256Type.CLASS_CODE: {
					BusModelJpaDbKeyHash256TypeH mapped = new BusModelJpaDbKeyHash256TypeH();
					mapped.set(hrec);
					return( mapped ); }
				case IBusModelDbKeyHash256Gen.CLASS_CODE: {
					BusModelJpaDbKeyHash256GenH mapped = new BusModelJpaDbKeyHash256GenH();
					mapped.set((IBusModelDbKeyHash256GenH)hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelDbKeyHash256Type",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelDbKeyHash256Type");
			}
		}
	}
}
