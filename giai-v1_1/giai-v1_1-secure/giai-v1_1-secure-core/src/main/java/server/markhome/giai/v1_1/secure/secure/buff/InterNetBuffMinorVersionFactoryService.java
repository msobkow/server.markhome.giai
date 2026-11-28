
// Description: Java 25 Factory service implementation for MinorVersion buffers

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
 *	Java 25 Factory service implementation for MinorVersion buffers.
 */
@Service("internet11BuffMinorVersionFactoryService")
public class InterNetBuffMinorVersionFactoryService
	implements IInterNetMinorVersionFactory
{
	public InterNetBuffMinorVersionFactoryService() {
	}

	@Override
	public IInterNetMinorVersionHPKey newHPKey() {
		IInterNetMinorVersionHPKey hpkey =
			new InterNetBuffMinorVersionHPKey();
		return( hpkey );
	}

	public InterNetBuffMinorVersionHPKey ensureHPKey(IInterNetMinorVersionHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof InterNetBuffMinorVersionHPKey) {
			return( (InterNetBuffMinorVersionHPKey)key );
		}
		else {
			InterNetBuffMinorVersionHPKey mapped = new InterNetBuffMinorVersionHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredId( key.getRequiredId() );
			return( mapped );
		}
	}

	@Override
	public IInterNetMinorVersionByTenantIdxKey newByTenantIdxKey() {
		IInterNetMinorVersionByTenantIdxKey key =
			new InterNetBuffMinorVersionByTenantIdxKey();
		return( key );
	}

	public InterNetBuffMinorVersionByTenantIdxKey ensureByTenantIdxKey(IInterNetMinorVersionByTenantIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof InterNetBuffMinorVersionByTenantIdxKey) {
			return( (InterNetBuffMinorVersionByTenantIdxKey)key );
		}
		else {
			InterNetBuffMinorVersionByTenantIdxKey mapped = new InterNetBuffMinorVersionByTenantIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			return( mapped );
		}
	}

	@Override
	public IInterNetMinorVersionByMajorVerIdxKey newByMajorVerIdxKey() {
		IInterNetMinorVersionByMajorVerIdxKey key =
			new InterNetBuffMinorVersionByMajorVerIdxKey();
		return( key );
	}

	public InterNetBuffMinorVersionByMajorVerIdxKey ensureByMajorVerIdxKey(IInterNetMinorVersionByMajorVerIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof InterNetBuffMinorVersionByMajorVerIdxKey) {
			return( (InterNetBuffMinorVersionByMajorVerIdxKey)key );
		}
		else {
			InterNetBuffMinorVersionByMajorVerIdxKey mapped = new InterNetBuffMinorVersionByMajorVerIdxKey();
			mapped.setRequiredMajorVersionId( key.getRequiredMajorVersionId() );
			return( mapped );
		}
	}

	@Override
	public IInterNetMinorVersionByNameIdxKey newByNameIdxKey() {
		IInterNetMinorVersionByNameIdxKey key =
			new InterNetBuffMinorVersionByNameIdxKey();
		return( key );
	}

	public InterNetBuffMinorVersionByNameIdxKey ensureByNameIdxKey(IInterNetMinorVersionByNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof InterNetBuffMinorVersionByNameIdxKey) {
			return( (InterNetBuffMinorVersionByNameIdxKey)key );
		}
		else {
			InterNetBuffMinorVersionByNameIdxKey mapped = new InterNetBuffMinorVersionByNameIdxKey();
			mapped.setRequiredMajorVersionId( key.getRequiredMajorVersionId() );
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

	@Override
	public IInterNetMinorVersion newRec() {
		IInterNetMinorVersion rec =
			new InterNetBuffMinorVersion();
		return( rec );
	}

	public InterNetBuffMinorVersion ensureRec(IInterNetMinorVersion rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof InterNetBuffMinorVersion) {
			return ((InterNetBuffMinorVersion)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IInterNetMinorVersion.CLASS_CODE: {
					InterNetBuffMinorVersion mapped = new InterNetBuffMinorVersion();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of InterNetMinorVersion",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of InterNetMinorVersion");
			}
		}
	}

	@Override
	public IInterNetMinorVersionH newHRec() {
		IInterNetMinorVersionH hrec =
			new InterNetBuffMinorVersionH();
		return( hrec );
	}

	public InterNetBuffMinorVersionH ensureHRec(IInterNetMinorVersionH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof InterNetBuffMinorVersionH) {
			return ((InterNetBuffMinorVersionH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IInterNetMinorVersion.CLASS_CODE: {
					InterNetBuffMinorVersionH mapped = new InterNetBuffMinorVersionH();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of InterNetMinorVersion",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of InterNetMinorVersion");
			}
		}
	}
}
