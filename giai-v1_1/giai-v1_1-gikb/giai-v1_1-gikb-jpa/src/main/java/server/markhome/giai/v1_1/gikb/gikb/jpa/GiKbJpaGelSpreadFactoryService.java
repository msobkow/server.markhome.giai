
// Description: Java 25 Factory service implementation for GelSpread JPA objects

/*
 *	server.markhome.giai.GiKb
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation 1.1 Fractal GiKb
 *	
 *	Copyright 2016-2027 Mark Stephen Sobkow
 *	
 *	This file is part of the Guided Intelligence Architecture Implementation 1.1 Fractal GiKb.
 *	
 *	Guided Intelligence Architecture Implementation Fractal GiKb is available under dual commercial
 *	license from Mark Stephen Sobkow, or under the terms of the GNU General Public License, Version 3
 *	or later with classpath exception.
 *	
 *	Yorkton Code Fractal GiKb is free software: you can redistribute it and/or
 *	modify it under the terms of the GNU General Public License as published by the Free
 *	Software Foundation, either version 3 of the License, or (at your option) any later version.
 *	
 *	Guided Intelligence Architecture Implementation Fractal GiKb is distributed in the hope that it will be useful,
 *	but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A
 *	PARTICULAR PURPOSE express or implied unless required by Canadian Software Standards or
 *	International Law and Treaties.
 *	
 *	You should have received a copy of the GNU General Public License along with
 *	Guided Intelligence Architecture Implementation Fractal GiKb.  If not, see https://www.gnu.org/licenses/.
 *	
 *	If you wish to modify and use this code without publishing your changes,
 *	or integrate it with proprietary code, please contact Mark Stephen Sobkow
 *	for a commercial license at mark.sobkow@gmail.com
 */

package server.markhome.giai.v1_1.gikb.gikb.jpa;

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
import server.markhome.giai.v1_1.gikb.gikb.*;

/*
 *	Java 25 Factory service implementation for GelSpread JPA objects.
 */
public class GiKbJpaGelSpreadFactoryService
    implements IGiKbGelSpreadFactory
{
    public GiKbJpaGelSpreadFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGelSpreadByBetweenIdxKey newByBetweenIdxKey() {
		IGiKbGelSpreadByBetweenIdxKey key = new GiKbJpaGelSpreadByBetweenIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelSpreadByBetweenIdxKey ensureByBetweenIdxKey(IGiKbGelSpreadByBetweenIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaGelSpreadByBetweenIdxKey) {
			return( (GiKbJpaGelSpreadByBetweenIdxKey)key );
		}
		else {
			GiKbJpaGelSpreadByBetweenIdxKey mapped = new GiKbJpaGelSpreadByBetweenIdxKey();
			mapped.setOptionalExpandBetween( key.getOptionalExpandBetween() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGelSpreadByBeforeIdxKey newByBeforeIdxKey() {
		IGiKbGelSpreadByBeforeIdxKey key = new GiKbJpaGelSpreadByBeforeIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelSpreadByBeforeIdxKey ensureByBeforeIdxKey(IGiKbGelSpreadByBeforeIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaGelSpreadByBeforeIdxKey) {
			return( (GiKbJpaGelSpreadByBeforeIdxKey)key );
		}
		else {
			GiKbJpaGelSpreadByBeforeIdxKey mapped = new GiKbJpaGelSpreadByBeforeIdxKey();
			mapped.setOptionalExpandBefore( key.getOptionalExpandBefore() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGelSpreadByFirstIdxKey newByFirstIdxKey() {
		IGiKbGelSpreadByFirstIdxKey key = new GiKbJpaGelSpreadByFirstIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelSpreadByFirstIdxKey ensureByFirstIdxKey(IGiKbGelSpreadByFirstIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaGelSpreadByFirstIdxKey) {
			return( (GiKbJpaGelSpreadByFirstIdxKey)key );
		}
		else {
			GiKbJpaGelSpreadByFirstIdxKey mapped = new GiKbJpaGelSpreadByFirstIdxKey();
			mapped.setOptionalExpandFirst( key.getOptionalExpandFirst() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGelSpreadByEachIdxKey newByEachIdxKey() {
		IGiKbGelSpreadByEachIdxKey key = new GiKbJpaGelSpreadByEachIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelSpreadByEachIdxKey ensureByEachIdxKey(IGiKbGelSpreadByEachIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaGelSpreadByEachIdxKey) {
			return( (GiKbJpaGelSpreadByEachIdxKey)key );
		}
		else {
			GiKbJpaGelSpreadByEachIdxKey mapped = new GiKbJpaGelSpreadByEachIdxKey();
			mapped.setRequiredExpandEach( key.getRequiredExpandEach() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGelSpreadByLastIdxKey newByLastIdxKey() {
		IGiKbGelSpreadByLastIdxKey key = new GiKbJpaGelSpreadByLastIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelSpreadByLastIdxKey ensureByLastIdxKey(IGiKbGelSpreadByLastIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaGelSpreadByLastIdxKey) {
			return( (GiKbJpaGelSpreadByLastIdxKey)key );
		}
		else {
			GiKbJpaGelSpreadByLastIdxKey mapped = new GiKbJpaGelSpreadByLastIdxKey();
			mapped.setOptionalExpandLast( key.getOptionalExpandLast() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGelSpreadByLoneIdxKey newByLoneIdxKey() {
		IGiKbGelSpreadByLoneIdxKey key = new GiKbJpaGelSpreadByLoneIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelSpreadByLoneIdxKey ensureByLoneIdxKey(IGiKbGelSpreadByLoneIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaGelSpreadByLoneIdxKey) {
			return( (GiKbJpaGelSpreadByLoneIdxKey)key );
		}
		else {
			GiKbJpaGelSpreadByLoneIdxKey mapped = new GiKbJpaGelSpreadByLoneIdxKey();
			mapped.setOptionalExpandLone( key.getOptionalExpandLone() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGelSpreadByEmptyIdxKey newByEmptyIdxKey() {
		IGiKbGelSpreadByEmptyIdxKey key = new GiKbJpaGelSpreadByEmptyIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelSpreadByEmptyIdxKey ensureByEmptyIdxKey(IGiKbGelSpreadByEmptyIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaGelSpreadByEmptyIdxKey) {
			return( (GiKbJpaGelSpreadByEmptyIdxKey)key );
		}
		else {
			GiKbJpaGelSpreadByEmptyIdxKey mapped = new GiKbJpaGelSpreadByEmptyIdxKey();
			mapped.setOptionalExpandEmpty( key.getOptionalExpandEmpty() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGelSpread newRec() {
        IGiKbGelSpread rec = new GiKbJpaGelSpread();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelSpread ensureRec(IGiKbGelSpread rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof GiKbJpaGelSpread) {
			return( (GiKbJpaGelSpread)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IGiKbGelSpread.CLASS_CODE: {
					GiKbJpaGelSpread mapped = new GiKbJpaGelSpread();
					mapped.set(rec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbGelSpread",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbGelSpread");
			}
		}
	}

    @Override
    public IGiKbGelSpreadH newHRec() {
        IGiKbGelSpreadH hrec = new GiKbJpaGelSpreadH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelSpreadH ensureHRec(IGiKbGelSpreadH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof GiKbJpaGelSpreadH) {
			return( (GiKbJpaGelSpreadH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IGiKbGelSpread.CLASS_CODE: {
					GiKbJpaGelSpreadH mapped = new GiKbJpaGelSpreadH();
					mapped.set(hrec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbGelSpread",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbGelSpread");
			}
		}
	}
}
