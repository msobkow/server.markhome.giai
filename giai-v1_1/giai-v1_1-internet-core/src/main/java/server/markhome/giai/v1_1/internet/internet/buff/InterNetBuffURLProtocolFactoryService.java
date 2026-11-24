
// Description: Java 25 Factory service implementation for URLProtocol buffers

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
 *	Java 25 Factory service implementation for URLProtocol buffers.
 */
@Service("internet11BuffURLProtocolFactoryService")
public class InterNetBuffURLProtocolFactoryService
	implements IInterNetURLProtocolFactory
{
	public BusModelBuffURLProtocolFactoryService() {
	}

	@Override
	public IInterNetURLProtocolHPKey newHPKey() {
		IInterNetURLProtocolHPKey hpkey =
			new InterNetBuffURLProtocolHPKey();
		return( hpkey );
	}

	public InterNetBuffURLProtocolHPKey ensureHPKey(IInterNetURLProtocolHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof InterNetBuffURLProtocolHPKey) {
			return( (InterNetBuffURLProtocolHPKey)key );
		}
		else {
			InterNetBuffURLProtocolHPKey mapped = new InterNetBuffURLProtocolHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredURLProtocolId( key.getRequiredURLProtocolId() );
			return( mapped );
		}
	}

	@Override
	public IInterNetURLProtocolByUNameIdxKey newByUNameIdxKey() {
		IInterNetURLProtocolByUNameIdxKey key =
			new InterNetBuffURLProtocolByUNameIdxKey();
		return( key );
	}

	public InterNetBuffURLProtocolByUNameIdxKey ensureByUNameIdxKey(IInterNetURLProtocolByUNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof InterNetBuffURLProtocolByUNameIdxKey) {
			return( (InterNetBuffURLProtocolByUNameIdxKey)key );
		}
		else {
			InterNetBuffURLProtocolByUNameIdxKey mapped = new InterNetBuffURLProtocolByUNameIdxKey();
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

	@Override
	public IInterNetURLProtocolByIsSecureIdxKey newByIsSecureIdxKey() {
		IInterNetURLProtocolByIsSecureIdxKey key =
			new InterNetBuffURLProtocolByIsSecureIdxKey();
		return( key );
	}

	public InterNetBuffURLProtocolByIsSecureIdxKey ensureByIsSecureIdxKey(IInterNetURLProtocolByIsSecureIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof InterNetBuffURLProtocolByIsSecureIdxKey) {
			return( (InterNetBuffURLProtocolByIsSecureIdxKey)key );
		}
		else {
			InterNetBuffURLProtocolByIsSecureIdxKey mapped = new InterNetBuffURLProtocolByIsSecureIdxKey();
			mapped.setRequiredIsSecure( key.getRequiredIsSecure() );
			return( mapped );
		}
	}

	@Override
	public IInterNetURLProtocol newRec() {
		IInterNetURLProtocol rec =
			new InterNetBuffURLProtocol();
		return( rec );
	}

	public InterNetBuffURLProtocol ensureRec(IInterNetURLProtocol rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof InterNetBuffURLProtocol) {
			return ((InterNetBuffURLProtocol)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IInterNetURLProtocol.CLASS_CODE: {
					InterNetBuffURLProtocol mapped = new InterNetBuffURLProtocol();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of InterNetURLProtocol",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of InterNetURLProtocol");
			}
		}
	}

	@Override
	public IInterNetURLProtocolH newHRec() {
		IInterNetURLProtocolH hrec =
			new InterNetBuffURLProtocolH();
		return( hrec );
	}

	public InterNetBuffURLProtocolH ensureHRec(IInterNetURLProtocolH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof InterNetBuffURLProtocolH) {
			return ((InterNetBuffURLProtocolH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IInterNetURLProtocol.CLASS_CODE: {
					InterNetBuffURLProtocolH mapped = new InterNetBuffURLProtocolH();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of InterNetURLProtocol",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of InterNetURLProtocol");
			}
		}
	}
}
