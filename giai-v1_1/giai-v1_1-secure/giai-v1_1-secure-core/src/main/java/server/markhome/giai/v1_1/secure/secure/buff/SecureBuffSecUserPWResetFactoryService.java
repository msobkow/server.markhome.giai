
// Description: Java 25 Factory service implementation for SecUserPWReset buffers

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
 *	Java 25 Factory service implementation for SecUserPWReset buffers.
 */
@Service("secure11BuffSecUserPWResetFactoryService")
public class SecureBuffSecUserPWResetFactoryService
	implements ISecureSecUserPWResetFactory
{
	public BusModelBuffSecUserPWResetFactoryService() {
	}

	@Override
	public ISecureSecUserPWResetHPKey newHPKey() {
		ISecureSecUserPWResetHPKey hpkey =
			new SecureBuffSecUserPWResetHPKey();
		return( hpkey );
	}

	public SecureBuffSecUserPWResetHPKey ensureHPKey(ISecureSecUserPWResetHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof SecureBuffSecUserPWResetHPKey) {
			return( (SecureBuffSecUserPWResetHPKey)key );
		}
		else {
			SecureBuffSecUserPWResetHPKey mapped = new SecureBuffSecUserPWResetHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredSecUserId( key.getRequiredSecUserId() );
			return( mapped );
		}
	}

	@Override
	public ISecureSecUserPWResetByUUuid6IdxKey newByUUuid6IdxKey() {
		ISecureSecUserPWResetByUUuid6IdxKey key =
			new SecureBuffSecUserPWResetByUUuid6IdxKey();
		return( key );
	}

	public SecureBuffSecUserPWResetByUUuid6IdxKey ensureByUUuid6IdxKey(ISecureSecUserPWResetByUUuid6IdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureBuffSecUserPWResetByUUuid6IdxKey) {
			return( (SecureBuffSecUserPWResetByUUuid6IdxKey)key );
		}
		else {
			SecureBuffSecUserPWResetByUUuid6IdxKey mapped = new SecureBuffSecUserPWResetByUUuid6IdxKey();
			mapped.setRequiredPasswordResetUuid6( key.getRequiredPasswordResetUuid6() );
			return( mapped );
		}
	}

	@Override
	public ISecureSecUserPWResetBySentEMAddrIdxKey newBySentEMAddrIdxKey() {
		ISecureSecUserPWResetBySentEMAddrIdxKey key =
			new SecureBuffSecUserPWResetBySentEMAddrIdxKey();
		return( key );
	}

	public SecureBuffSecUserPWResetBySentEMAddrIdxKey ensureBySentEMAddrIdxKey(ISecureSecUserPWResetBySentEMAddrIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureBuffSecUserPWResetBySentEMAddrIdxKey) {
			return( (SecureBuffSecUserPWResetBySentEMAddrIdxKey)key );
		}
		else {
			SecureBuffSecUserPWResetBySentEMAddrIdxKey mapped = new SecureBuffSecUserPWResetBySentEMAddrIdxKey();
			mapped.setRequiredSentToEMailAddr( key.getRequiredSentToEMailAddr() );
			return( mapped );
		}
	}

	@Override
	public ISecureSecUserPWResetByNewAcctIdxKey newByNewAcctIdxKey() {
		ISecureSecUserPWResetByNewAcctIdxKey key =
			new SecureBuffSecUserPWResetByNewAcctIdxKey();
		return( key );
	}

	public SecureBuffSecUserPWResetByNewAcctIdxKey ensureByNewAcctIdxKey(ISecureSecUserPWResetByNewAcctIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureBuffSecUserPWResetByNewAcctIdxKey) {
			return( (SecureBuffSecUserPWResetByNewAcctIdxKey)key );
		}
		else {
			SecureBuffSecUserPWResetByNewAcctIdxKey mapped = new SecureBuffSecUserPWResetByNewAcctIdxKey();
			mapped.setRequiredNewAccount( key.getRequiredNewAccount() );
			return( mapped );
		}
	}

	@Override
	public ISecureSecUserPWReset newRec() {
		ISecureSecUserPWReset rec =
			new SecureBuffSecUserPWReset();
		return( rec );
	}

	public SecureBuffSecUserPWReset ensureRec(ISecureSecUserPWReset rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof SecureBuffSecUserPWReset) {
			return ((SecureBuffSecUserPWReset)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case ISecureSecUserPWReset.CLASS_CODE: {
					SecureBuffSecUserPWReset mapped = new SecureBuffSecUserPWReset();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of SecureSecUserPWReset",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of SecureSecUserPWReset");
			}
		}
	}

	@Override
	public ISecureSecUserPWResetH newHRec() {
		ISecureSecUserPWResetH hrec =
			new SecureBuffSecUserPWResetH();
		return( hrec );
	}

	public SecureBuffSecUserPWResetH ensureHRec(ISecureSecUserPWResetH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof SecureBuffSecUserPWResetH) {
			return ((SecureBuffSecUserPWResetH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case ISecureSecUserPWReset.CLASS_CODE: {
					SecureBuffSecUserPWResetH mapped = new SecureBuffSecUserPWResetH();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of SecureSecUserPWReset",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of SecureSecUserPWReset");
			}
		}
	}
}
