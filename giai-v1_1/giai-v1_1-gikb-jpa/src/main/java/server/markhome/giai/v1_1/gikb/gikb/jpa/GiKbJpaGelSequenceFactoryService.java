
// Description: Java 25 Factory service implementation for GelSequence JPA objects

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
 *	Java 25 Factory service implementation for GelSequence JPA objects.
 */
public class GiKbJpaGelSequenceFactoryService
    implements IGiKbGelSequenceFactory
{
    public GiKbJpaGelSequenceFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGelSequenceByFirstInstIdxKey newByFirstInstIdxKey() {
		IGiKbGelSequenceByFirstInstIdxKey key = new GiKbJpaGelSequenceByFirstInstIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelSequenceByFirstInstIdxKey ensureByFirstInstIdxKey(IGiKbGelSequenceByFirstInstIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaGelSequenceByFirstInstIdxKey) {
			return( (GiKbJpaGelSequenceByFirstInstIdxKey)key );
		}
		else {
			GiKbJpaGelSequenceByFirstInstIdxKey mapped = new GiKbJpaGelSequenceByFirstInstIdxKey();
			mapped.setOptionalFirstInstTenantId( key.getOptionalFirstInstTenantId() );
			mapped.setOptionalFirstInstGelCacheId( key.getOptionalFirstInstGelCacheId() );
			mapped.setOptionalFirstInstId( key.getOptionalFirstInstId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGelSequenceByLastInstIdxKey newByLastInstIdxKey() {
		IGiKbGelSequenceByLastInstIdxKey key = new GiKbJpaGelSequenceByLastInstIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelSequenceByLastInstIdxKey ensureByLastInstIdxKey(IGiKbGelSequenceByLastInstIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaGelSequenceByLastInstIdxKey) {
			return( (GiKbJpaGelSequenceByLastInstIdxKey)key );
		}
		else {
			GiKbJpaGelSequenceByLastInstIdxKey mapped = new GiKbJpaGelSequenceByLastInstIdxKey();
			mapped.setOptionalLastInstTenantId( key.getOptionalLastInstTenantId() );
			mapped.setOptionalLastInstGelCacheId( key.getOptionalLastInstGelCacheId() );
			mapped.setOptionalLastInstId( key.getOptionalLastInstId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGelSequence newRec() {
        IGiKbGelSequence rec = new GiKbJpaGelSequence();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelSequence ensureRec(IGiKbGelSequence rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof GiKbJpaGelSequence) {
			return( (GiKbJpaGelSequence)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IGiKbGelSequence.CLASS_CODE: {
					GiKbJpaGelSequence mapped = new GiKbJpaGelSequence();
					mapped.set(rec);
					return( mapped ); }
				case IGiKbGelExecutable.CLASS_CODE: {
					GiKbJpaGelExecutable mapped = new GiKbJpaGelExecutable();
					mapped.set((IGiKbGelExecutable)rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbGelSequence",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbGelSequence");
			}
		}
	}

    @Override
    public IGiKbGelSequenceH newHRec() {
        IGiKbGelSequenceH hrec = new GiKbJpaGelSequenceH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelSequenceH ensureHRec(IGiKbGelSequenceH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof GiKbJpaGelSequenceH) {
			return( (GiKbJpaGelSequenceH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IGiKbGelSequence.CLASS_CODE: {
					GiKbJpaGelSequenceH mapped = new GiKbJpaGelSequenceH();
					mapped.set(hrec);
					return( mapped ); }
				case IGiKbGelExecutable.CLASS_CODE: {
					GiKbJpaGelExecutableH mapped = new GiKbJpaGelExecutableH();
					mapped.set((IGiKbGelExecutableH)hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbGelSequence",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbGelSequence");
			}
		}
	}
}
