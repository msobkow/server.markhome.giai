
// Description: Java 25 Factory service implementation for Uuid6Col JPA objects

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
 *	Java 25 Factory service implementation for Uuid6Col JPA objects.
 */
public class BusModelJpaUuid6ColFactoryService
    implements IBusModelUuid6ColFactory
{
    public BusModelJpaUuid6ColFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelUuid6ColByTableIdxKey newByTableIdxKey() {
		IBusModelUuid6ColByTableIdxKey key = new BusModelJpaUuid6ColByTableIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaUuid6ColByTableIdxKey ensureByTableIdxKey(IBusModelUuid6ColByTableIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaUuid6ColByTableIdxKey) {
			return( (BusModelJpaUuid6ColByTableIdxKey)key );
		}
		else {
			BusModelJpaUuid6ColByTableIdxKey mapped = new BusModelJpaUuid6ColByTableIdxKey();
			mapped.setRequiredTableId( key.getRequiredTableId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelUuid6Col newRec() {
        IBusModelUuid6Col rec = new BusModelJpaUuid6Col();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaUuid6Col ensureRec(IBusModelUuid6Col rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof BusModelJpaUuid6Col) {
			return( (BusModelJpaUuid6Col)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IBusModelUuid6Col.CLASS_CODE: {
					BusModelJpaUuid6Col mapped = new BusModelJpaUuid6Col();
					mapped.set(rec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelUuid6Col",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelUuid6Col");
			}
		}
	}

    @Override
    public IBusModelUuid6ColH newHRec() {
        IBusModelUuid6ColH hrec = new BusModelJpaUuid6ColH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaUuid6ColH ensureHRec(IBusModelUuid6ColH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof BusModelJpaUuid6ColH) {
			return( (BusModelJpaUuid6ColH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IBusModelUuid6Col.CLASS_CODE: {
					BusModelJpaUuid6ColH mapped = new BusModelJpaUuid6ColH();
					mapped.set(hrec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelUuid6Col",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelUuid6Col");
			}
		}
	}
}
