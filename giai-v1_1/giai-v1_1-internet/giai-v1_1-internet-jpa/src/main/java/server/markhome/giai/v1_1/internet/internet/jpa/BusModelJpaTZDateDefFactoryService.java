
// Description: Java 25 Factory service implementation for TZDateDef JPA objects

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
 *	Java 25 Factory service implementation for TZDateDef JPA objects.
 */
public class BusModelJpaTZDateDefFactoryService
    implements IBusModelTZDateDefFactory
{
    public BusModelJpaTZDateDefFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelTZDateDef newRec() {
        IBusModelTZDateDef rec = new BusModelJpaTZDateDef();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaTZDateDef ensureRec(IBusModelTZDateDef rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof BusModelJpaTZDateDef) {
			return( (BusModelJpaTZDateDef)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IBusModelTZDateDef.CLASS_CODE: {
					BusModelJpaTZDateDef mapped = new BusModelJpaTZDateDef();
					mapped.set(rec);
					return( mapped ); }
				case IBusModelTZDateType.CLASS_CODE: {
					BusModelJpaTZDateType mapped = new BusModelJpaTZDateType();
					mapped.set((IBusModelTZDateType)rec);
					return(mapped); }
				case IBusModelTZDateCol.CLASS_CODE: {
					BusModelJpaTZDateCol mapped = new BusModelJpaTZDateCol();
					mapped.set((IBusModelTZDateCol)rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelTZDateDef",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelTZDateDef");
			}
		}
	}

    @Override
    public IBusModelTZDateDefH newHRec() {
        IBusModelTZDateDefH hrec = new BusModelJpaTZDateDefH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaTZDateDefH ensureHRec(IBusModelTZDateDefH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof BusModelJpaTZDateDefH) {
			return( (BusModelJpaTZDateDefH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IBusModelTZDateDef.CLASS_CODE: {
					BusModelJpaTZDateDefH mapped = new BusModelJpaTZDateDefH();
					mapped.set(hrec);
					return( mapped ); }
				case IBusModelTZDateType.CLASS_CODE: {
					BusModelJpaTZDateTypeH mapped = new BusModelJpaTZDateTypeH();
					mapped.set((IBusModelTZDateTypeH)hrec);
					return(mapped); }
				case IBusModelTZDateCol.CLASS_CODE: {
					BusModelJpaTZDateColH mapped = new BusModelJpaTZDateColH();
					mapped.set((IBusModelTZDateColH)hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelTZDateDef",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelTZDateDef");
			}
		}
	}
}
