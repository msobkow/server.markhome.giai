
// Description: Java 25 Factory service implementation for Tenant buffers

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
import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.secure.secureprot.*;
import server.markhome.giai.v1_1.secure.secureprotobj.*;
import server.markhome.giai.v1_1.secure.secure.*;
import server.markhome.giai.v1_1.secure.secureobj.*;

/*
 *	Java 25 Factory service implementation for Tenant buffers.
 */
@Service("secure11BuffTenantFactoryService")
public class SecureBuffTenantFactoryService
	implements ISecureTenantFactory
{
	public BusModelBuffTenantFactoryService() {
	}

	@Override
	public ISecureTenantHPKey newHPKey() {
		ISecureTenantHPKey hpkey =
			new SecureBuffTenantHPKey();
		return( hpkey );
	}

	public SecureBuffTenantHPKey ensureHPKey(ISecureTenantHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof SecureBuffTenantHPKey) {
			return( (SecureBuffTenantHPKey)key );
		}
		else {
			SecureBuffTenantHPKey mapped = new SecureBuffTenantHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredId( key.getRequiredId() );
			return( mapped );
		}
	}

	@Override
	public ISecureTenantByClusterIdxKey newByClusterIdxKey() {
		ISecureTenantByClusterIdxKey key =
			new SecureBuffTenantByClusterIdxKey();
		return( key );
	}

	public SecureBuffTenantByClusterIdxKey ensureByClusterIdxKey(ISecureTenantByClusterIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureBuffTenantByClusterIdxKey) {
			return( (SecureBuffTenantByClusterIdxKey)key );
		}
		else {
			SecureBuffTenantByClusterIdxKey mapped = new SecureBuffTenantByClusterIdxKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			return( mapped );
		}
	}

	@Override
	public ISecureTenantByUNameIdxKey newByUNameIdxKey() {
		ISecureTenantByUNameIdxKey key =
			new SecureBuffTenantByUNameIdxKey();
		return( key );
	}

	public SecureBuffTenantByUNameIdxKey ensureByUNameIdxKey(ISecureTenantByUNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureBuffTenantByUNameIdxKey) {
			return( (SecureBuffTenantByUNameIdxKey)key );
		}
		else {
			SecureBuffTenantByUNameIdxKey mapped = new SecureBuffTenantByUNameIdxKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredTenantName( key.getRequiredTenantName() );
			return( mapped );
		}
	}

	@Override
	public ISecureTenant newRec() {
		ISecureTenant rec =
			new SecureBuffTenant();
		return( rec );
	}

	public SecureBuffTenant ensureRec(ISecureTenant rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof SecureBuffTenant) {
			return ((SecureBuffTenant)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case ISecureTenant.CLASS_CODE: {
					SecureBuffTenant mapped = new SecureBuffTenant();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of SecureTenant",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of SecureTenant");
			}
		}
	}

	@Override
	public ISecureTenantH newHRec() {
		ISecureTenantH hrec =
			new SecureBuffTenantH();
		return( hrec );
	}

	public SecureBuffTenantH ensureHRec(ISecureTenantH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof SecureBuffTenantH) {
			return ((SecureBuffTenantH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case ISecureTenant.CLASS_CODE: {
					SecureBuffTenantH mapped = new SecureBuffTenantH();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of SecureTenant",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of SecureTenant");
			}
		}
	}
}
