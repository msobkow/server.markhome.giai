
// Description: Java 25 Factory service implementation for SecSession buffers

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
 *	Java 25 Factory service implementation for SecSession buffers.
 */
@Service("secure11BuffSecSessionFactoryService")
public class SecureBuffSecSessionFactoryService
	implements ISecureSecSessionFactory
{
	public BusModelBuffSecSessionFactoryService() {
	}

	@Override
	public ISecureSecSessionHPKey newHPKey() {
		ISecureSecSessionHPKey hpkey =
			new SecureBuffSecSessionHPKey();
		return( hpkey );
	}

	public SecureBuffSecSessionHPKey ensureHPKey(ISecureSecSessionHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof SecureBuffSecSessionHPKey) {
			return( (SecureBuffSecSessionHPKey)key );
		}
		else {
			SecureBuffSecSessionHPKey mapped = new SecureBuffSecSessionHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredSecSessionId( key.getRequiredSecSessionId() );
			return( mapped );
		}
	}

	@Override
	public ISecureSecSessionBySecUserIdxKey newBySecUserIdxKey() {
		ISecureSecSessionBySecUserIdxKey key =
			new SecureBuffSecSessionBySecUserIdxKey();
		return( key );
	}

	public SecureBuffSecSessionBySecUserIdxKey ensureBySecUserIdxKey(ISecureSecSessionBySecUserIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureBuffSecSessionBySecUserIdxKey) {
			return( (SecureBuffSecSessionBySecUserIdxKey)key );
		}
		else {
			SecureBuffSecSessionBySecUserIdxKey mapped = new SecureBuffSecSessionBySecUserIdxKey();
			mapped.setRequiredSecUserId( key.getRequiredSecUserId() );
			return( mapped );
		}
	}

	@Override
	public ISecureSecSessionByStartIdxKey newByStartIdxKey() {
		ISecureSecSessionByStartIdxKey key =
			new SecureBuffSecSessionByStartIdxKey();
		return( key );
	}

	public SecureBuffSecSessionByStartIdxKey ensureByStartIdxKey(ISecureSecSessionByStartIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureBuffSecSessionByStartIdxKey) {
			return( (SecureBuffSecSessionByStartIdxKey)key );
		}
		else {
			SecureBuffSecSessionByStartIdxKey mapped = new SecureBuffSecSessionByStartIdxKey();
			mapped.setRequiredSecUserId( key.getRequiredSecUserId() );
			mapped.setRequiredStart( key.getRequiredStart() );
			return( mapped );
		}
	}

	@Override
	public ISecureSecSessionByFinishIdxKey newByFinishIdxKey() {
		ISecureSecSessionByFinishIdxKey key =
			new SecureBuffSecSessionByFinishIdxKey();
		return( key );
	}

	public SecureBuffSecSessionByFinishIdxKey ensureByFinishIdxKey(ISecureSecSessionByFinishIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureBuffSecSessionByFinishIdxKey) {
			return( (SecureBuffSecSessionByFinishIdxKey)key );
		}
		else {
			SecureBuffSecSessionByFinishIdxKey mapped = new SecureBuffSecSessionByFinishIdxKey();
			mapped.setRequiredSecUserId( key.getRequiredSecUserId() );
			mapped.setOptionalFinish( key.getOptionalFinish() );
			return( mapped );
		}
	}

	@Override
	public ISecureSecSessionBySecProxyIdxKey newBySecProxyIdxKey() {
		ISecureSecSessionBySecProxyIdxKey key =
			new SecureBuffSecSessionBySecProxyIdxKey();
		return( key );
	}

	public SecureBuffSecSessionBySecProxyIdxKey ensureBySecProxyIdxKey(ISecureSecSessionBySecProxyIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureBuffSecSessionBySecProxyIdxKey) {
			return( (SecureBuffSecSessionBySecProxyIdxKey)key );
		}
		else {
			SecureBuffSecSessionBySecProxyIdxKey mapped = new SecureBuffSecSessionBySecProxyIdxKey();
			mapped.setOptionalSecProxyId( key.getOptionalSecProxyId() );
			return( mapped );
		}
	}

	@Override
	public ISecureSecSession newRec() {
		ISecureSecSession rec =
			new SecureBuffSecSession();
		return( rec );
	}

	public SecureBuffSecSession ensureRec(ISecureSecSession rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof SecureBuffSecSession) {
			return ((SecureBuffSecSession)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case ISecureSecSession.CLASS_CODE: {
					SecureBuffSecSession mapped = new SecureBuffSecSession();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of SecureSecSession",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of SecureSecSession");
			}
		}
	}

	@Override
	public ISecureSecSessionH newHRec() {
		ISecureSecSessionH hrec =
			new SecureBuffSecSessionH();
		return( hrec );
	}

	public SecureBuffSecSessionH ensureHRec(ISecureSecSessionH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof SecureBuffSecSessionH) {
			return ((SecureBuffSecSessionH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case ISecureSecSession.CLASS_CODE: {
					SecureBuffSecSessionH mapped = new SecureBuffSecSessionH();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of SecureSecSession",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of SecureSecSession");
			}
		}
	}
}
