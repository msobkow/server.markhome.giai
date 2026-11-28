
// Description: Java 25 Factory service implementation for MajorVersion buffers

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

package server.markhome.giai.v1_1.internet.internet.buff;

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
import server.markhome.giai.v1_1.internet.internetpub.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.internet.internetprot.*;
import server.markhome.giai.v1_1.internet.internetprotobj.*;
import server.markhome.giai.v1_1.internet.internet.*;
import server.markhome.giai.v1_1.internet.internetobj.*;

/*
 *	Java 25 Factory service implementation for MajorVersion buffers.
 */
@Service("internet11BuffMajorVersionFactoryService")
public class InterNetBuffMajorVersionFactoryService
	implements IInterNetMajorVersionFactory
{
	public BusModelBuffMajorVersionFactoryService() {
	}

	@Override
	public IInterNetMajorVersionHPKey newHPKey() {
		IInterNetMajorVersionHPKey hpkey =
			new InterNetBuffMajorVersionHPKey();
		return( hpkey );
	}

	public InterNetBuffMajorVersionHPKey ensureHPKey(IInterNetMajorVersionHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof InterNetBuffMajorVersionHPKey) {
			return( (InterNetBuffMajorVersionHPKey)key );
		}
		else {
			InterNetBuffMajorVersionHPKey mapped = new InterNetBuffMajorVersionHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredId( key.getRequiredId() );
			return( mapped );
		}
	}

	@Override
	public IInterNetMajorVersionByTenantIdxKey newByTenantIdxKey() {
		IInterNetMajorVersionByTenantIdxKey key =
			new InterNetBuffMajorVersionByTenantIdxKey();
		return( key );
	}

	public InterNetBuffMajorVersionByTenantIdxKey ensureByTenantIdxKey(IInterNetMajorVersionByTenantIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof InterNetBuffMajorVersionByTenantIdxKey) {
			return( (InterNetBuffMajorVersionByTenantIdxKey)key );
		}
		else {
			InterNetBuffMajorVersionByTenantIdxKey mapped = new InterNetBuffMajorVersionByTenantIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			return( mapped );
		}
	}

	@Override
	public IInterNetMajorVersionBySubProjectIdxKey newBySubProjectIdxKey() {
		IInterNetMajorVersionBySubProjectIdxKey key =
			new InterNetBuffMajorVersionBySubProjectIdxKey();
		return( key );
	}

	public InterNetBuffMajorVersionBySubProjectIdxKey ensureBySubProjectIdxKey(IInterNetMajorVersionBySubProjectIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof InterNetBuffMajorVersionBySubProjectIdxKey) {
			return( (InterNetBuffMajorVersionBySubProjectIdxKey)key );
		}
		else {
			InterNetBuffMajorVersionBySubProjectIdxKey mapped = new InterNetBuffMajorVersionBySubProjectIdxKey();
			mapped.setRequiredSubProjectId( key.getRequiredSubProjectId() );
			return( mapped );
		}
	}

	@Override
	public IInterNetMajorVersionByNameIdxKey newByNameIdxKey() {
		IInterNetMajorVersionByNameIdxKey key =
			new InterNetBuffMajorVersionByNameIdxKey();
		return( key );
	}

	public InterNetBuffMajorVersionByNameIdxKey ensureByNameIdxKey(IInterNetMajorVersionByNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof InterNetBuffMajorVersionByNameIdxKey) {
			return( (InterNetBuffMajorVersionByNameIdxKey)key );
		}
		else {
			InterNetBuffMajorVersionByNameIdxKey mapped = new InterNetBuffMajorVersionByNameIdxKey();
			mapped.setRequiredSubProjectId( key.getRequiredSubProjectId() );
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

	@Override
	public IInterNetMajorVersion newRec() {
		IInterNetMajorVersion rec =
			new InterNetBuffMajorVersion();
		return( rec );
	}

	public InterNetBuffMajorVersion ensureRec(IInterNetMajorVersion rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof InterNetBuffMajorVersion) {
			return ((InterNetBuffMajorVersion)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IInterNetMajorVersion.CLASS_CODE: {
					InterNetBuffMajorVersion mapped = new InterNetBuffMajorVersion();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of InterNetMajorVersion",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of InterNetMajorVersion");
			}
		}
	}

	@Override
	public IInterNetMajorVersionH newHRec() {
		IInterNetMajorVersionH hrec =
			new InterNetBuffMajorVersionH();
		return( hrec );
	}

	public InterNetBuffMajorVersionH ensureHRec(IInterNetMajorVersionH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof InterNetBuffMajorVersionH) {
			return ((InterNetBuffMajorVersionH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IInterNetMajorVersion.CLASS_CODE: {
					InterNetBuffMajorVersionH mapped = new InterNetBuffMajorVersionH();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of InterNetMajorVersion",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of InterNetMajorVersion");
			}
		}
	}
}
