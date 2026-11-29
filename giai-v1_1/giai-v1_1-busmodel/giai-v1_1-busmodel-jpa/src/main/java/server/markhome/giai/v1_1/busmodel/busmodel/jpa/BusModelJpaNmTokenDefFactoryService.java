
// Description: Java 25 Factory service implementation for NmTokenDef JPA objects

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
 *	Java 25 Factory service implementation for NmTokenDef JPA objects.
 */
public class BusModelJpaNmTokenDefFactoryService
    implements IBusModelNmTokenDefFactory
{
    public BusModelJpaNmTokenDefFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelNmTokenDef newRec() {
        IBusModelNmTokenDef rec = new BusModelJpaNmTokenDef();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaNmTokenDef ensureRec(IBusModelNmTokenDef rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof BusModelJpaNmTokenDef) {
			return( (BusModelJpaNmTokenDef)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IBusModelNmTokenDef.CLASS_CODE: {
					BusModelJpaNmTokenDef mapped = new BusModelJpaNmTokenDef();
					mapped.set(rec);
					return( mapped ); }
				case IBusModelNmTokenType.CLASS_CODE: {
					BusModelJpaNmTokenType mapped = new BusModelJpaNmTokenType();
					mapped.set((IBusModelNmTokenType)rec);
					return(mapped); }
				case IBusModelNmTokenCol.CLASS_CODE: {
					BusModelJpaNmTokenCol mapped = new BusModelJpaNmTokenCol();
					mapped.set((IBusModelNmTokenCol)rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelNmTokenDef",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelNmTokenDef");
			}
		}
	}

    @Override
    public IBusModelNmTokenDefH newHRec() {
        IBusModelNmTokenDefH hrec = new BusModelJpaNmTokenDefH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaNmTokenDefH ensureHRec(IBusModelNmTokenDefH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof BusModelJpaNmTokenDefH) {
			return( (BusModelJpaNmTokenDefH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IBusModelNmTokenDef.CLASS_CODE: {
					BusModelJpaNmTokenDefH mapped = new BusModelJpaNmTokenDefH();
					mapped.set(hrec);
					return( mapped ); }
				case IBusModelNmTokenType.CLASS_CODE: {
					BusModelJpaNmTokenTypeH mapped = new BusModelJpaNmTokenTypeH();
					mapped.set((IBusModelNmTokenTypeH)hrec);
					return(mapped); }
				case IBusModelNmTokenCol.CLASS_CODE: {
					BusModelJpaNmTokenColH mapped = new BusModelJpaNmTokenColH();
					mapped.set((IBusModelNmTokenColH)hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelNmTokenDef",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelNmTokenDef");
			}
		}
	}
}
