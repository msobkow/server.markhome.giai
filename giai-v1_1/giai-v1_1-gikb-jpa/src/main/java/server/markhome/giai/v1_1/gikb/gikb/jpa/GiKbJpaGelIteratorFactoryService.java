
// Description: Java 25 Factory service implementation for GelIterator JPA objects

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
 *	Java 25 Factory service implementation for GelIterator JPA objects.
 */
public class GiKbJpaGelIteratorFactoryService
    implements IGiKbGelIteratorFactory
{
    public GiKbJpaGelIteratorFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGelIteratorByBeforeIdxKey newByBeforeIdxKey() {
		IGiKbGelIteratorByBeforeIdxKey key = new GiKbJpaGelIteratorByBeforeIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelIteratorByBeforeIdxKey ensureByBeforeIdxKey(IGiKbGelIteratorByBeforeIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaGelIteratorByBeforeIdxKey) {
			return( (GiKbJpaGelIteratorByBeforeIdxKey)key );
		}
		else {
			GiKbJpaGelIteratorByBeforeIdxKey mapped = new GiKbJpaGelIteratorByBeforeIdxKey();
			mapped.setOptionalExpandBefore( key.getOptionalExpandBefore() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGelIteratorByFirstIdxKey newByFirstIdxKey() {
		IGiKbGelIteratorByFirstIdxKey key = new GiKbJpaGelIteratorByFirstIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelIteratorByFirstIdxKey ensureByFirstIdxKey(IGiKbGelIteratorByFirstIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaGelIteratorByFirstIdxKey) {
			return( (GiKbJpaGelIteratorByFirstIdxKey)key );
		}
		else {
			GiKbJpaGelIteratorByFirstIdxKey mapped = new GiKbJpaGelIteratorByFirstIdxKey();
			mapped.setOptionalExpandFirst( key.getOptionalExpandFirst() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGelIteratorByEachIdxKey newByEachIdxKey() {
		IGiKbGelIteratorByEachIdxKey key = new GiKbJpaGelIteratorByEachIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelIteratorByEachIdxKey ensureByEachIdxKey(IGiKbGelIteratorByEachIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaGelIteratorByEachIdxKey) {
			return( (GiKbJpaGelIteratorByEachIdxKey)key );
		}
		else {
			GiKbJpaGelIteratorByEachIdxKey mapped = new GiKbJpaGelIteratorByEachIdxKey();
			mapped.setRequiredExpandEach( key.getRequiredExpandEach() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGelIteratorByLastIdxKey newByLastIdxKey() {
		IGiKbGelIteratorByLastIdxKey key = new GiKbJpaGelIteratorByLastIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelIteratorByLastIdxKey ensureByLastIdxKey(IGiKbGelIteratorByLastIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaGelIteratorByLastIdxKey) {
			return( (GiKbJpaGelIteratorByLastIdxKey)key );
		}
		else {
			GiKbJpaGelIteratorByLastIdxKey mapped = new GiKbJpaGelIteratorByLastIdxKey();
			mapped.setOptionalExpandLast( key.getOptionalExpandLast() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGelIteratorByLoneIdxKey newByLoneIdxKey() {
		IGiKbGelIteratorByLoneIdxKey key = new GiKbJpaGelIteratorByLoneIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelIteratorByLoneIdxKey ensureByLoneIdxKey(IGiKbGelIteratorByLoneIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaGelIteratorByLoneIdxKey) {
			return( (GiKbJpaGelIteratorByLoneIdxKey)key );
		}
		else {
			GiKbJpaGelIteratorByLoneIdxKey mapped = new GiKbJpaGelIteratorByLoneIdxKey();
			mapped.setOptionalExpandLone( key.getOptionalExpandLone() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGelIteratorByEmptyIdxKey newByEmptyIdxKey() {
		IGiKbGelIteratorByEmptyIdxKey key = new GiKbJpaGelIteratorByEmptyIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelIteratorByEmptyIdxKey ensureByEmptyIdxKey(IGiKbGelIteratorByEmptyIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaGelIteratorByEmptyIdxKey) {
			return( (GiKbJpaGelIteratorByEmptyIdxKey)key );
		}
		else {
			GiKbJpaGelIteratorByEmptyIdxKey mapped = new GiKbJpaGelIteratorByEmptyIdxKey();
			mapped.setOptionalExpandEmpty( key.getOptionalExpandEmpty() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGelIterator newRec() {
        IGiKbGelIterator rec = new GiKbJpaGelIterator();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelIterator ensureRec(IGiKbGelIterator rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof GiKbJpaGelIterator) {
			return( (GiKbJpaGelIterator)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IGiKbGelIterator.CLASS_CODE: {
					GiKbJpaGelIterator mapped = new GiKbJpaGelIterator();
					mapped.set(rec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbGelIterator",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbGelIterator");
			}
		}
	}

    @Override
    public IGiKbGelIteratorH newHRec() {
        IGiKbGelIteratorH hrec = new GiKbJpaGelIteratorH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelIteratorH ensureHRec(IGiKbGelIteratorH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof GiKbJpaGelIteratorH) {
			return( (GiKbJpaGelIteratorH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IGiKbGelIterator.CLASS_CODE: {
					GiKbJpaGelIteratorH mapped = new GiKbJpaGelIteratorH();
					mapped.set(hrec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbGelIterator",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbGelIterator");
			}
		}
	}
}
