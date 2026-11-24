
// Description: Java 25 Factory service implementation for License buffers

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
 *	Java 25 Factory service implementation for License buffers.
 */
@Service("internet11BuffLicenseFactoryService")
public class InterNetBuffLicenseFactoryService
	implements IInterNetLicenseFactory
{
	public InterNetBuffLicenseFactoryService() {
	}

	@Override
	public IInterNetLicenseHPKey newHPKey() {
		IInterNetLicenseHPKey hpkey =
			new InterNetBuffLicenseHPKey();
		return( hpkey );
	}

	public InterNetBuffLicenseHPKey ensureHPKey(IInterNetLicenseHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof InterNetBuffLicenseHPKey) {
			return( (InterNetBuffLicenseHPKey)key );
		}
		else {
			InterNetBuffLicenseHPKey mapped = new InterNetBuffLicenseHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredId( key.getRequiredId() );
			return( mapped );
		}
	}

	@Override
	public IInterNetLicenseByLicnTenantIdxKey newByLicnTenantIdxKey() {
		IInterNetLicenseByLicnTenantIdxKey key =
			new InterNetBuffLicenseByLicnTenantIdxKey();
		return( key );
	}

	public InterNetBuffLicenseByLicnTenantIdxKey ensureByLicnTenantIdxKey(IInterNetLicenseByLicnTenantIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof InterNetBuffLicenseByLicnTenantIdxKey) {
			return( (InterNetBuffLicenseByLicnTenantIdxKey)key );
		}
		else {
			InterNetBuffLicenseByLicnTenantIdxKey mapped = new InterNetBuffLicenseByLicnTenantIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			return( mapped );
		}
	}

	@Override
	public IInterNetLicenseByDomainIdxKey newByDomainIdxKey() {
		IInterNetLicenseByDomainIdxKey key =
			new InterNetBuffLicenseByDomainIdxKey();
		return( key );
	}

	public InterNetBuffLicenseByDomainIdxKey ensureByDomainIdxKey(IInterNetLicenseByDomainIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof InterNetBuffLicenseByDomainIdxKey) {
			return( (InterNetBuffLicenseByDomainIdxKey)key );
		}
		else {
			InterNetBuffLicenseByDomainIdxKey mapped = new InterNetBuffLicenseByDomainIdxKey();
			mapped.setRequiredTopDomainId( key.getRequiredTopDomainId() );
			return( mapped );
		}
	}

	@Override
	public IInterNetLicenseByUNameIdxKey newByUNameIdxKey() {
		IInterNetLicenseByUNameIdxKey key =
			new InterNetBuffLicenseByUNameIdxKey();
		return( key );
	}

	public InterNetBuffLicenseByUNameIdxKey ensureByUNameIdxKey(IInterNetLicenseByUNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof InterNetBuffLicenseByUNameIdxKey) {
			return( (InterNetBuffLicenseByUNameIdxKey)key );
		}
		else {
			InterNetBuffLicenseByUNameIdxKey mapped = new InterNetBuffLicenseByUNameIdxKey();
			mapped.setRequiredTopDomainId( key.getRequiredTopDomainId() );
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

	@Override
	public IInterNetLicense newRec() {
		IInterNetLicense rec =
			new InterNetBuffLicense();
		return( rec );
	}

	public InterNetBuffLicense ensureRec(IInterNetLicense rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof InterNetBuffLicense) {
			return ((InterNetBuffLicense)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IInterNetLicense.CLASS_CODE: {
					InterNetBuffLicense mapped = new InterNetBuffLicense();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of InterNetLicense",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of InterNetLicense");
			}
		}
	}

	@Override
	public IInterNetLicenseH newHRec() {
		IInterNetLicenseH hrec =
			new InterNetBuffLicenseH();
		return( hrec );
	}

	public InterNetBuffLicenseH ensureHRec(IInterNetLicenseH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof InterNetBuffLicenseH) {
			return ((InterNetBuffLicenseH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IInterNetLicense.CLASS_CODE: {
					InterNetBuffLicenseH mapped = new InterNetBuffLicenseH();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of InterNetLicense",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of InterNetLicense");
			}
		}
	}
}
