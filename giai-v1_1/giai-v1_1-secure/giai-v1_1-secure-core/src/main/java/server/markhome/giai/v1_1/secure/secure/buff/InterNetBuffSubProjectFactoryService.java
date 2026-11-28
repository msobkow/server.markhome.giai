
// Description: Java 25 Factory service implementation for SubProject buffers

/*
 *	server.markhome.giai.InterNet
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation Internet Essentials
 *	
 *	This file is part of Guided Intelligence Architecture Implementation.
 *	
 *	Licensed under the Apache License, Version 2.0 (the "License"); you may not use this
 *	file except in compliance with the License.  You may obtain a copy of the License at
 *	
 *	http://www.apache.org/licenses/LICENSE-2.0
 *	
 *	Guided Intelligence Architecture Implementation InterNet Essentials is distributed in
 *	the hope that it will be useful, but WITHOUT ANY WARRANTY; without even the implied
 *	warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE express or implied unless
 *	required by Canadian Software Standards or International Law or Treaties.
 *	
 */

package server.markhome.giai.v1_1.secure.secure.buff;

import java.lang.reflect.*;
import java.net.*;
import java.rmi.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.CFXmlUtil;
import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.internet.internetpub.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.internet.internetprot.*;
import server.markhome.giai.v1_1.internet.internetprotobj.*;
import server.markhome.giai.v1_1.internet.internet.*;
import server.markhome.giai.v1_1.internet.internetobj.*;

/*
 *	Java 25 Factory service implementation for SubProject buffers.
 */
@Service("internet11BuffSubProjectFactoryService")
public class InterNetBuffSubProjectFactoryService
	implements IInterNetSubProjectFactory
{
	public InterNetBuffSubProjectFactoryService() {
	}

	@Override
	public IInterNetSubProjectHPKey newHPKey() {
		IInterNetSubProjectHPKey hpkey =
			new InterNetBuffSubProjectHPKey();
		return( hpkey );
	}

	public InterNetBuffSubProjectHPKey ensureHPKey(IInterNetSubProjectHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof InterNetBuffSubProjectHPKey) {
			return( (InterNetBuffSubProjectHPKey)key );
		}
		else {
			InterNetBuffSubProjectHPKey mapped = new InterNetBuffSubProjectHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredId( key.getRequiredId() );
			return( mapped );
		}
	}

	@Override
	public IInterNetSubProjectByTenantIdxKey newByTenantIdxKey() {
		IInterNetSubProjectByTenantIdxKey key =
			new InterNetBuffSubProjectByTenantIdxKey();
		return( key );
	}

	public InterNetBuffSubProjectByTenantIdxKey ensureByTenantIdxKey(IInterNetSubProjectByTenantIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof InterNetBuffSubProjectByTenantIdxKey) {
			return( (InterNetBuffSubProjectByTenantIdxKey)key );
		}
		else {
			InterNetBuffSubProjectByTenantIdxKey mapped = new InterNetBuffSubProjectByTenantIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			return( mapped );
		}
	}

	@Override
	public IInterNetSubProjectByTopProjectIdxKey newByTopProjectIdxKey() {
		IInterNetSubProjectByTopProjectIdxKey key =
			new InterNetBuffSubProjectByTopProjectIdxKey();
		return( key );
	}

	public InterNetBuffSubProjectByTopProjectIdxKey ensureByTopProjectIdxKey(IInterNetSubProjectByTopProjectIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof InterNetBuffSubProjectByTopProjectIdxKey) {
			return( (InterNetBuffSubProjectByTopProjectIdxKey)key );
		}
		else {
			InterNetBuffSubProjectByTopProjectIdxKey mapped = new InterNetBuffSubProjectByTopProjectIdxKey();
			mapped.setRequiredTopProjectId( key.getRequiredTopProjectId() );
			return( mapped );
		}
	}

	@Override
	public IInterNetSubProjectByNameIdxKey newByNameIdxKey() {
		IInterNetSubProjectByNameIdxKey key =
			new InterNetBuffSubProjectByNameIdxKey();
		return( key );
	}

	public InterNetBuffSubProjectByNameIdxKey ensureByNameIdxKey(IInterNetSubProjectByNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof InterNetBuffSubProjectByNameIdxKey) {
			return( (InterNetBuffSubProjectByNameIdxKey)key );
		}
		else {
			InterNetBuffSubProjectByNameIdxKey mapped = new InterNetBuffSubProjectByNameIdxKey();
			mapped.setRequiredTopProjectId( key.getRequiredTopProjectId() );
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

	@Override
	public IInterNetSubProject newRec() {
		IInterNetSubProject rec =
			new InterNetBuffSubProject();
		return( rec );
	}

	public InterNetBuffSubProject ensureRec(IInterNetSubProject rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof InterNetBuffSubProject) {
			return ((InterNetBuffSubProject)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IInterNetSubProject.CLASS_CODE: {
					InterNetBuffSubProject mapped = new InterNetBuffSubProject();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of InterNetSubProject",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of InterNetSubProject");
			}
		}
	}

	@Override
	public IInterNetSubProjectH newHRec() {
		IInterNetSubProjectH hrec =
			new InterNetBuffSubProjectH();
		return( hrec );
	}

	public InterNetBuffSubProjectH ensureHRec(IInterNetSubProjectH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof InterNetBuffSubProjectH) {
			return ((InterNetBuffSubProjectH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IInterNetSubProject.CLASS_CODE: {
					InterNetBuffSubProjectH mapped = new InterNetBuffSubProjectH();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of InterNetSubProject",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of InterNetSubProject");
			}
		}
	}
}
