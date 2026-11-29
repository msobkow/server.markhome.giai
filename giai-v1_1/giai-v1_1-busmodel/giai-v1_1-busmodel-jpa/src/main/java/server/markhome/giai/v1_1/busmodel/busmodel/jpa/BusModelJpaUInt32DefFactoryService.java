
// Description: Java 25 Factory service implementation for UInt32Def JPA objects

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
 *	Java 25 Factory service implementation for UInt32Def JPA objects.
 */
public class BusModelJpaUInt32DefFactoryService
    implements IBusModelUInt32DefFactory
{
    public BusModelJpaUInt32DefFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelUInt32Def newRec() {
        IBusModelUInt32Def rec = new BusModelJpaUInt32Def();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaUInt32Def ensureRec(IBusModelUInt32Def rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof BusModelJpaUInt32Def) {
			return( (BusModelJpaUInt32Def)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IBusModelUInt32Def.CLASS_CODE: {
					BusModelJpaUInt32Def mapped = new BusModelJpaUInt32Def();
					mapped.set(rec);
					return( mapped ); }
				case IBusModelUInt32Type.CLASS_CODE: {
					BusModelJpaUInt32Type mapped = new BusModelJpaUInt32Type();
					mapped.set((IBusModelUInt32Type)rec);
					return(mapped); }
				case IBusModelUInt32Col.CLASS_CODE: {
					BusModelJpaUInt32Col mapped = new BusModelJpaUInt32Col();
					mapped.set((IBusModelUInt32Col)rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelUInt32Def",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelUInt32Def");
			}
		}
	}

    @Override
    public IBusModelUInt32DefH newHRec() {
        IBusModelUInt32DefH hrec = new BusModelJpaUInt32DefH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaUInt32DefH ensureHRec(IBusModelUInt32DefH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof BusModelJpaUInt32DefH) {
			return( (BusModelJpaUInt32DefH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IBusModelUInt32Def.CLASS_CODE: {
					BusModelJpaUInt32DefH mapped = new BusModelJpaUInt32DefH();
					mapped.set(hrec);
					return( mapped ); }
				case IBusModelUInt32Type.CLASS_CODE: {
					BusModelJpaUInt32TypeH mapped = new BusModelJpaUInt32TypeH();
					mapped.set((IBusModelUInt32TypeH)hrec);
					return(mapped); }
				case IBusModelUInt32Col.CLASS_CODE: {
					BusModelJpaUInt32ColH mapped = new BusModelJpaUInt32ColH();
					mapped.set((IBusModelUInt32ColH)hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelUInt32Def",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelUInt32Def");
			}
		}
	}
}
