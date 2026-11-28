
// Description: Java 25 Factory service implementation for GelConstrain JPA objects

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
 *	Java 25 Factory service implementation for GelConstrain JPA objects.
 */
public class GiKbJpaGelConstrainFactoryService
    implements IGiKbGelConstrainFactory
{
    public GiKbJpaGelConstrainFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGelConstrainByRemainderIdxKey newByRemainderIdxKey() {
		IGiKbGelConstrainByRemainderIdxKey key = new GiKbJpaGelConstrainByRemainderIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelConstrainByRemainderIdxKey ensureByRemainderIdxKey(IGiKbGelConstrainByRemainderIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaGelConstrainByRemainderIdxKey) {
			return( (GiKbJpaGelConstrainByRemainderIdxKey)key );
		}
		else {
			GiKbJpaGelConstrainByRemainderIdxKey mapped = new GiKbJpaGelConstrainByRemainderIdxKey();
			mapped.setOptionalRemainderTenantId( key.getOptionalRemainderTenantId() );
			mapped.setRequiredRemainderGelCacheId( key.getRequiredRemainderGelCacheId() );
			mapped.setOptionalRemainderInstId( key.getOptionalRemainderInstId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGelConstrain newRec() {
        IGiKbGelConstrain rec = new GiKbJpaGelConstrain();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelConstrain ensureRec(IGiKbGelConstrain rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof GiKbJpaGelConstrain) {
			return( (GiKbJpaGelConstrain)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IGiKbGelConstrain.CLASS_CODE: {
					GiKbJpaGelConstrain mapped = new GiKbJpaGelConstrain();
					mapped.set(rec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbGelConstrain",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbGelConstrain");
			}
		}
	}

    @Override
    public IGiKbGelConstrainH newHRec() {
        IGiKbGelConstrainH hrec = new GiKbJpaGelConstrainH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelConstrainH ensureHRec(IGiKbGelConstrainH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof GiKbJpaGelConstrainH) {
			return( (GiKbJpaGelConstrainH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IGiKbGelConstrain.CLASS_CODE: {
					GiKbJpaGelConstrainH mapped = new GiKbJpaGelConstrainH();
					mapped.set(hrec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbGelConstrain",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbGelConstrain");
			}
		}
	}
}
