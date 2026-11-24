
// Description: Java 25 Factory service implementation for TopProject buffers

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
 *	Java 25 Factory service implementation for TopProject buffers.
 */
@Service("internet11BuffTopProjectFactoryService")
public class InterNetBuffTopProjectFactoryService
	implements IInterNetTopProjectFactory
{
	public InterNetBuffTopProjectFactoryService() {
	}

	@Override
	public IInterNetTopProjectHPKey newHPKey() {
		IInterNetTopProjectHPKey hpkey =
			new InterNetBuffTopProjectHPKey();
		return( hpkey );
	}

	public InterNetBuffTopProjectHPKey ensureHPKey(IInterNetTopProjectHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof InterNetBuffTopProjectHPKey) {
			return( (InterNetBuffTopProjectHPKey)key );
		}
		else {
			InterNetBuffTopProjectHPKey mapped = new InterNetBuffTopProjectHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredId( key.getRequiredId() );
			return( mapped );
		}
	}

	@Override
	public IInterNetTopProjectByTenantIdxKey newByTenantIdxKey() {
		IInterNetTopProjectByTenantIdxKey key =
			new InterNetBuffTopProjectByTenantIdxKey();
		return( key );
	}

	public InterNetBuffTopProjectByTenantIdxKey ensureByTenantIdxKey(IInterNetTopProjectByTenantIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof InterNetBuffTopProjectByTenantIdxKey) {
			return( (InterNetBuffTopProjectByTenantIdxKey)key );
		}
		else {
			InterNetBuffTopProjectByTenantIdxKey mapped = new InterNetBuffTopProjectByTenantIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			return( mapped );
		}
	}

	@Override
	public IInterNetTopProjectByTopDomainIdxKey newByTopDomainIdxKey() {
		IInterNetTopProjectByTopDomainIdxKey key =
			new InterNetBuffTopProjectByTopDomainIdxKey();
		return( key );
	}

	public InterNetBuffTopProjectByTopDomainIdxKey ensureByTopDomainIdxKey(IInterNetTopProjectByTopDomainIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof InterNetBuffTopProjectByTopDomainIdxKey) {
			return( (InterNetBuffTopProjectByTopDomainIdxKey)key );
		}
		else {
			InterNetBuffTopProjectByTopDomainIdxKey mapped = new InterNetBuffTopProjectByTopDomainIdxKey();
			mapped.setRequiredTopDomainId( key.getRequiredTopDomainId() );
			return( mapped );
		}
	}

	@Override
	public IInterNetTopProjectByNameIdxKey newByNameIdxKey() {
		IInterNetTopProjectByNameIdxKey key =
			new InterNetBuffTopProjectByNameIdxKey();
		return( key );
	}

	public InterNetBuffTopProjectByNameIdxKey ensureByNameIdxKey(IInterNetTopProjectByNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof InterNetBuffTopProjectByNameIdxKey) {
			return( (InterNetBuffTopProjectByNameIdxKey)key );
		}
		else {
			InterNetBuffTopProjectByNameIdxKey mapped = new InterNetBuffTopProjectByNameIdxKey();
			mapped.setRequiredTopDomainId( key.getRequiredTopDomainId() );
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

	@Override
	public IInterNetTopProject newRec() {
		IInterNetTopProject rec =
			new InterNetBuffTopProject();
		return( rec );
	}

	public InterNetBuffTopProject ensureRec(IInterNetTopProject rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof InterNetBuffTopProject) {
			return ((InterNetBuffTopProject)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IInterNetTopProject.CLASS_CODE: {
					InterNetBuffTopProject mapped = new InterNetBuffTopProject();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of InterNetTopProject",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of InterNetTopProject");
			}
		}
	}

	@Override
	public IInterNetTopProjectH newHRec() {
		IInterNetTopProjectH hrec =
			new InterNetBuffTopProjectH();
		return( hrec );
	}

	public InterNetBuffTopProjectH ensureHRec(IInterNetTopProjectH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof InterNetBuffTopProjectH) {
			return ((InterNetBuffTopProjectH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IInterNetTopProject.CLASS_CODE: {
					InterNetBuffTopProjectH mapped = new InterNetBuffTopProjectH();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of InterNetTopProject",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of InterNetTopProject");
			}
		}
	}
}
