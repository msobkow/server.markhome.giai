
// Description: Java 25 Factory service implementation for TextDef JPA objects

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
 *	Java 25 Factory service implementation for TextDef JPA objects.
 */
public class BusModelJpaTextDefFactoryService
    implements IBusModelTextDefFactory
{
    public BusModelJpaTextDefFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelTextDef newRec() {
        IBusModelTextDef rec = new BusModelJpaTextDef();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaTextDef ensureRec(IBusModelTextDef rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof BusModelJpaTextDef) {
			return( (BusModelJpaTextDef)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IBusModelTextDef.CLASS_CODE: {
					BusModelJpaTextDef mapped = new BusModelJpaTextDef();
					mapped.set(rec);
					return( mapped ); }
				case IBusModelTextType.CLASS_CODE: {
					BusModelJpaTextType mapped = new BusModelJpaTextType();
					mapped.set((IBusModelTextType)rec);
					return(mapped); }
				case IBusModelTextCol.CLASS_CODE: {
					BusModelJpaTextCol mapped = new BusModelJpaTextCol();
					mapped.set((IBusModelTextCol)rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelTextDef",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelTextDef");
			}
		}
	}

    @Override
    public IBusModelTextDefH newHRec() {
        IBusModelTextDefH hrec = new BusModelJpaTextDefH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaTextDefH ensureHRec(IBusModelTextDefH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof BusModelJpaTextDefH) {
			return( (BusModelJpaTextDefH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IBusModelTextDef.CLASS_CODE: {
					BusModelJpaTextDefH mapped = new BusModelJpaTextDefH();
					mapped.set(hrec);
					return( mapped ); }
				case IBusModelTextType.CLASS_CODE: {
					BusModelJpaTextTypeH mapped = new BusModelJpaTextTypeH();
					mapped.set((IBusModelTextTypeH)hrec);
					return(mapped); }
				case IBusModelTextCol.CLASS_CODE: {
					BusModelJpaTextColH mapped = new BusModelJpaTextColH();
					mapped.set((IBusModelTextColH)hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelTextDef",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelTextDef");
			}
		}
	}
}
