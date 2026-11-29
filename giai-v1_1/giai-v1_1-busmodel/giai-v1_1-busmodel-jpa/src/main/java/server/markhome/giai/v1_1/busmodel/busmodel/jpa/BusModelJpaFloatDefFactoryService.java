
// Description: Java 25 Factory service implementation for FloatDef JPA objects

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
 *	Java 25 Factory service implementation for FloatDef JPA objects.
 */
public class BusModelJpaFloatDefFactoryService
    implements IBusModelFloatDefFactory
{
    public BusModelJpaFloatDefFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelFloatDef newRec() {
        IBusModelFloatDef rec = new BusModelJpaFloatDef();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaFloatDef ensureRec(IBusModelFloatDef rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof BusModelJpaFloatDef) {
			return( (BusModelJpaFloatDef)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IBusModelFloatDef.CLASS_CODE: {
					BusModelJpaFloatDef mapped = new BusModelJpaFloatDef();
					mapped.set(rec);
					return( mapped ); }
				case IBusModelFloatType.CLASS_CODE: {
					BusModelJpaFloatType mapped = new BusModelJpaFloatType();
					mapped.set((IBusModelFloatType)rec);
					return(mapped); }
				case IBusModelFloatCol.CLASS_CODE: {
					BusModelJpaFloatCol mapped = new BusModelJpaFloatCol();
					mapped.set((IBusModelFloatCol)rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelFloatDef",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelFloatDef");
			}
		}
	}

    @Override
    public IBusModelFloatDefH newHRec() {
        IBusModelFloatDefH hrec = new BusModelJpaFloatDefH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaFloatDefH ensureHRec(IBusModelFloatDefH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof BusModelJpaFloatDefH) {
			return( (BusModelJpaFloatDefH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IBusModelFloatDef.CLASS_CODE: {
					BusModelJpaFloatDefH mapped = new BusModelJpaFloatDefH();
					mapped.set(hrec);
					return( mapped ); }
				case IBusModelFloatType.CLASS_CODE: {
					BusModelJpaFloatTypeH mapped = new BusModelJpaFloatTypeH();
					mapped.set((IBusModelFloatTypeH)hrec);
					return(mapped); }
				case IBusModelFloatCol.CLASS_CODE: {
					BusModelJpaFloatColH mapped = new BusModelJpaFloatColH();
					mapped.set((IBusModelFloatColH)hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelFloatDef",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelFloatDef");
			}
		}
	}
}
