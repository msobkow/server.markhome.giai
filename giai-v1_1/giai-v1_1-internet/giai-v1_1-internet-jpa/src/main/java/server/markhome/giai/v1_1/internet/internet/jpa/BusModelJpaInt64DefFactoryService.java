
// Description: Java 25 Factory service implementation for Int64Def JPA objects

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
 *	Java 25 Factory service implementation for Int64Def JPA objects.
 */
public class BusModelJpaInt64DefFactoryService
    implements IBusModelInt64DefFactory
{
    public BusModelJpaInt64DefFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelInt64Def newRec() {
        IBusModelInt64Def rec = new BusModelJpaInt64Def();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaInt64Def ensureRec(IBusModelInt64Def rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof BusModelJpaInt64Def) {
			return( (BusModelJpaInt64Def)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IBusModelInt64Def.CLASS_CODE: {
					BusModelJpaInt64Def mapped = new BusModelJpaInt64Def();
					mapped.set(rec);
					return( mapped ); }
				case IBusModelInt64Type.CLASS_CODE: {
					BusModelJpaInt64Type mapped = new BusModelJpaInt64Type();
					mapped.set((IBusModelInt64Type)rec);
					return(mapped); }
				case IBusModelId64Gen.CLASS_CODE: {
					BusModelJpaId64Gen mapped = new BusModelJpaId64Gen();
					mapped.set((IBusModelId64Gen)rec);
					return(mapped); }
				case IBusModelInt64Col.CLASS_CODE: {
					BusModelJpaInt64Col mapped = new BusModelJpaInt64Col();
					mapped.set((IBusModelInt64Col)rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelInt64Def",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelInt64Def");
			}
		}
	}

    @Override
    public IBusModelInt64DefH newHRec() {
        IBusModelInt64DefH hrec = new BusModelJpaInt64DefH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaInt64DefH ensureHRec(IBusModelInt64DefH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof BusModelJpaInt64DefH) {
			return( (BusModelJpaInt64DefH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IBusModelInt64Def.CLASS_CODE: {
					BusModelJpaInt64DefH mapped = new BusModelJpaInt64DefH();
					mapped.set(hrec);
					return( mapped ); }
				case IBusModelInt64Type.CLASS_CODE: {
					BusModelJpaInt64TypeH mapped = new BusModelJpaInt64TypeH();
					mapped.set((IBusModelInt64TypeH)hrec);
					return(mapped); }
				case IBusModelId64Gen.CLASS_CODE: {
					BusModelJpaId64GenH mapped = new BusModelJpaId64GenH();
					mapped.set((IBusModelId64GenH)hrec);
					return(mapped); }
				case IBusModelInt64Col.CLASS_CODE: {
					BusModelJpaInt64ColH mapped = new BusModelJpaInt64ColH();
					mapped.set((IBusModelInt64ColH)hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelInt64Def",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelInt64Def");
			}
		}
	}
}
