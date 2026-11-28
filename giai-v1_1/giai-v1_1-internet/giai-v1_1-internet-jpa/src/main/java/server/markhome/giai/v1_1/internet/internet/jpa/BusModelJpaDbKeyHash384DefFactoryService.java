
// Description: Java 25 Factory service implementation for DbKeyHash384Def JPA objects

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
 *	Java 25 Factory service implementation for DbKeyHash384Def JPA objects.
 */
public class BusModelJpaDbKeyHash384DefFactoryService
    implements IBusModelDbKeyHash384DefFactory
{
    public BusModelJpaDbKeyHash384DefFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelDbKeyHash384Def newRec() {
        IBusModelDbKeyHash384Def rec = new BusModelJpaDbKeyHash384Def();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaDbKeyHash384Def ensureRec(IBusModelDbKeyHash384Def rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof BusModelJpaDbKeyHash384Def) {
			return( (BusModelJpaDbKeyHash384Def)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IBusModelDbKeyHash384Def.CLASS_CODE: {
					BusModelJpaDbKeyHash384Def mapped = new BusModelJpaDbKeyHash384Def();
					mapped.set(rec);
					return( mapped ); }
				case IBusModelDbKeyHash384Col.CLASS_CODE: {
					BusModelJpaDbKeyHash384Col mapped = new BusModelJpaDbKeyHash384Col();
					mapped.set((IBusModelDbKeyHash384Col)rec);
					return(mapped); }
				case IBusModelDbKeyHash384Type.CLASS_CODE: {
					BusModelJpaDbKeyHash384Type mapped = new BusModelJpaDbKeyHash384Type();
					mapped.set((IBusModelDbKeyHash384Type)rec);
					return(mapped); }
				case IBusModelDbKeyHash384Gen.CLASS_CODE: {
					BusModelJpaDbKeyHash384Gen mapped = new BusModelJpaDbKeyHash384Gen();
					mapped.set((IBusModelDbKeyHash384Gen)rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelDbKeyHash384Def",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelDbKeyHash384Def");
			}
		}
	}

    @Override
    public IBusModelDbKeyHash384DefH newHRec() {
        IBusModelDbKeyHash384DefH hrec = new BusModelJpaDbKeyHash384DefH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaDbKeyHash384DefH ensureHRec(IBusModelDbKeyHash384DefH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof BusModelJpaDbKeyHash384DefH) {
			return( (BusModelJpaDbKeyHash384DefH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IBusModelDbKeyHash384Def.CLASS_CODE: {
					BusModelJpaDbKeyHash384DefH mapped = new BusModelJpaDbKeyHash384DefH();
					mapped.set(hrec);
					return( mapped ); }
				case IBusModelDbKeyHash384Col.CLASS_CODE: {
					BusModelJpaDbKeyHash384ColH mapped = new BusModelJpaDbKeyHash384ColH();
					mapped.set((IBusModelDbKeyHash384ColH)hrec);
					return(mapped); }
				case IBusModelDbKeyHash384Type.CLASS_CODE: {
					BusModelJpaDbKeyHash384TypeH mapped = new BusModelJpaDbKeyHash384TypeH();
					mapped.set((IBusModelDbKeyHash384TypeH)hrec);
					return(mapped); }
				case IBusModelDbKeyHash384Gen.CLASS_CODE: {
					BusModelJpaDbKeyHash384GenH mapped = new BusModelJpaDbKeyHash384GenH();
					mapped.set((IBusModelDbKeyHash384GenH)hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelDbKeyHash384Def",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelDbKeyHash384Def");
			}
		}
	}
}
