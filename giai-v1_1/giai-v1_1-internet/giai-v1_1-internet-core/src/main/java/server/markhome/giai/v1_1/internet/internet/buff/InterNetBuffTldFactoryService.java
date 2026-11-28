
// Description: Java 25 Factory service implementation for Tld buffers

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
 *	Java 25 Factory service implementation for Tld buffers.
 */
@Service("internet11BuffTldFactoryService")
public class InterNetBuffTldFactoryService
	implements IInterNetTldFactory
{
	public BusModelBuffTldFactoryService() {
	}

	@Override
	public IInterNetTldHPKey newHPKey() {
		IInterNetTldHPKey hpkey =
			new InterNetBuffTldHPKey();
		return( hpkey );
	}

	public InterNetBuffTldHPKey ensureHPKey(IInterNetTldHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof InterNetBuffTldHPKey) {
			return( (InterNetBuffTldHPKey)key );
		}
		else {
			InterNetBuffTldHPKey mapped = new InterNetBuffTldHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredId( key.getRequiredId() );
			return( mapped );
		}
	}

	@Override
	public IInterNetTldByTenantIdxKey newByTenantIdxKey() {
		IInterNetTldByTenantIdxKey key =
			new InterNetBuffTldByTenantIdxKey();
		return( key );
	}

	public InterNetBuffTldByTenantIdxKey ensureByTenantIdxKey(IInterNetTldByTenantIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof InterNetBuffTldByTenantIdxKey) {
			return( (InterNetBuffTldByTenantIdxKey)key );
		}
		else {
			InterNetBuffTldByTenantIdxKey mapped = new InterNetBuffTldByTenantIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			return( mapped );
		}
	}

	@Override
	public IInterNetTldByNameIdxKey newByNameIdxKey() {
		IInterNetTldByNameIdxKey key =
			new InterNetBuffTldByNameIdxKey();
		return( key );
	}

	public InterNetBuffTldByNameIdxKey ensureByNameIdxKey(IInterNetTldByNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof InterNetBuffTldByNameIdxKey) {
			return( (InterNetBuffTldByNameIdxKey)key );
		}
		else {
			InterNetBuffTldByNameIdxKey mapped = new InterNetBuffTldByNameIdxKey();
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

	@Override
	public IInterNetTld newRec() {
		IInterNetTld rec =
			new InterNetBuffTld();
		return( rec );
	}

	public InterNetBuffTld ensureRec(IInterNetTld rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof InterNetBuffTld) {
			return ((InterNetBuffTld)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IInterNetTld.CLASS_CODE: {
					InterNetBuffTld mapped = new InterNetBuffTld();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of InterNetTld",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of InterNetTld");
			}
		}
	}

	@Override
	public IInterNetTldH newHRec() {
		IInterNetTldH hrec =
			new InterNetBuffTldH();
		return( hrec );
	}

	public InterNetBuffTldH ensureHRec(IInterNetTldH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof InterNetBuffTldH) {
			return ((InterNetBuffTldH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IInterNetTld.CLASS_CODE: {
					InterNetBuffTldH mapped = new InterNetBuffTldH();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of InterNetTld",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of InterNetTld");
			}
		}
	}
}
