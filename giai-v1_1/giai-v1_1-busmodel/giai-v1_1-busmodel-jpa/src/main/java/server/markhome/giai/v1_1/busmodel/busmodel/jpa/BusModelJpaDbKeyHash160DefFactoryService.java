
// Description: Java 25 Factory service implementation for DbKeyHash160Def JPA objects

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
 *	Java 25 Factory service implementation for DbKeyHash160Def JPA objects.
 */
public class BusModelJpaDbKeyHash160DefFactoryService
    implements IBusModelDbKeyHash160DefFactory
{
    public BusModelJpaDbKeyHash160DefFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelDbKeyHash160Def newRec() {
        IBusModelDbKeyHash160Def rec = new BusModelJpaDbKeyHash160Def();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaDbKeyHash160Def ensureRec(IBusModelDbKeyHash160Def rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof BusModelJpaDbKeyHash160Def) {
			return( (BusModelJpaDbKeyHash160Def)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IBusModelDbKeyHash160Def.CLASS_CODE: {
					BusModelJpaDbKeyHash160Def mapped = new BusModelJpaDbKeyHash160Def();
					mapped.set(rec);
					return( mapped ); }
				case IBusModelDbKeyHash160Col.CLASS_CODE: {
					BusModelJpaDbKeyHash160Col mapped = new BusModelJpaDbKeyHash160Col();
					mapped.set((IBusModelDbKeyHash160Col)rec);
					return(mapped); }
				case IBusModelDbKeyHash160Type.CLASS_CODE: {
					BusModelJpaDbKeyHash160Type mapped = new BusModelJpaDbKeyHash160Type();
					mapped.set((IBusModelDbKeyHash160Type)rec);
					return(mapped); }
				case IBusModelDbKeyHash160Gen.CLASS_CODE: {
					BusModelJpaDbKeyHash160Gen mapped = new BusModelJpaDbKeyHash160Gen();
					mapped.set((IBusModelDbKeyHash160Gen)rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelDbKeyHash160Def",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelDbKeyHash160Def");
			}
		}
	}

    @Override
    public IBusModelDbKeyHash160DefH newHRec() {
        IBusModelDbKeyHash160DefH hrec = new BusModelJpaDbKeyHash160DefH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaDbKeyHash160DefH ensureHRec(IBusModelDbKeyHash160DefH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof BusModelJpaDbKeyHash160DefH) {
			return( (BusModelJpaDbKeyHash160DefH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IBusModelDbKeyHash160Def.CLASS_CODE: {
					BusModelJpaDbKeyHash160DefH mapped = new BusModelJpaDbKeyHash160DefH();
					mapped.set(hrec);
					return( mapped ); }
				case IBusModelDbKeyHash160Col.CLASS_CODE: {
					BusModelJpaDbKeyHash160ColH mapped = new BusModelJpaDbKeyHash160ColH();
					mapped.set((IBusModelDbKeyHash160ColH)hrec);
					return(mapped); }
				case IBusModelDbKeyHash160Type.CLASS_CODE: {
					BusModelJpaDbKeyHash160TypeH mapped = new BusModelJpaDbKeyHash160TypeH();
					mapped.set((IBusModelDbKeyHash160TypeH)hrec);
					return(mapped); }
				case IBusModelDbKeyHash160Gen.CLASS_CODE: {
					BusModelJpaDbKeyHash160GenH mapped = new BusModelJpaDbKeyHash160GenH();
					mapped.set((IBusModelDbKeyHash160GenH)hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelDbKeyHash160Def",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelDbKeyHash160Def");
			}
		}
	}
}
