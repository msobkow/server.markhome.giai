
// Description: Java 25 Factory service implementation for License buffers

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
 *	Java 25 Factory service implementation for License buffers.
 */
@Service("internet11BuffLicenseFactoryService")
public class InterNetBuffLicenseFactoryService
	implements IInterNetLicenseFactory
{
	public BusModelBuffLicenseFactoryService() {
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
