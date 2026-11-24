
// Description: Java 25 Factory service implementation for Tool JPA objects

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
 *	Java 25 Factory service implementation for Tool JPA objects.
 */
public class GiKbJpaToolFactoryService
    implements IGiKbToolFactory
{
    public GiKbJpaToolFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbToolHPKey newHPKey() {
        IGiKbToolHPKey hpkey = new GiKbJpaToolHPKey();
        return( hpkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaToolHPKey ensureHPKey(IGiKbToolHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof GiKbJpaToolHPKey) {
			return( (GiKbJpaToolHPKey)key );
		}
		else {
			GiKbJpaToolHPKey mapped = new GiKbJpaToolHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredId( key.getRequiredId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbToolByNameIdxKey newByNameIdxKey() {
		IGiKbToolByNameIdxKey key = new GiKbJpaToolByNameIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaToolByNameIdxKey ensureByNameIdxKey(IGiKbToolByNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaToolByNameIdxKey) {
			return( (GiKbJpaToolByNameIdxKey)key );
		}
		else {
			GiKbJpaToolByNameIdxKey mapped = new GiKbJpaToolByNameIdxKey();
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbToolByReplacesIdxKey newByReplacesIdxKey() {
		IGiKbToolByReplacesIdxKey key = new GiKbJpaToolByReplacesIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaToolByReplacesIdxKey ensureByReplacesIdxKey(IGiKbToolByReplacesIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaToolByReplacesIdxKey) {
			return( (GiKbJpaToolByReplacesIdxKey)key );
		}
		else {
			GiKbJpaToolByReplacesIdxKey mapped = new GiKbJpaToolByReplacesIdxKey();
			mapped.setOptionalReplacesId( key.getOptionalReplacesId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbTool newRec() {
        IGiKbTool rec = new GiKbJpaTool();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaTool ensureRec(IGiKbTool rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof GiKbJpaTool) {
			return( (GiKbJpaTool)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IGiKbTool.CLASS_CODE: {
					GiKbJpaTool mapped = new GiKbJpaTool();
					mapped.set(rec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbTool",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbTool");
			}
		}
	}

    @Override
    public IGiKbToolH newHRec() {
        IGiKbToolH hrec = new GiKbJpaToolH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaToolH ensureHRec(IGiKbToolH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof GiKbJpaToolH) {
			return( (GiKbJpaToolH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IGiKbTool.CLASS_CODE: {
					GiKbJpaToolH mapped = new GiKbJpaToolH();
					mapped.set(hrec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbTool",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbTool");
			}
		}
	}
}
