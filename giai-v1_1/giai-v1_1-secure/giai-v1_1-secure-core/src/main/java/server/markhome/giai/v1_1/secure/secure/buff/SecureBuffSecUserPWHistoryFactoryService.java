
// Description: Java 25 Factory service implementation for SecUserPWHistory buffers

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
 *	Java 25 Factory service implementation for SecUserPWHistory buffers.
 */
@Service("secure11BuffSecUserPWHistoryFactoryService")
public class SecureBuffSecUserPWHistoryFactoryService
	implements ISecureSecUserPWHistoryFactory
{
	public BusModelBuffSecUserPWHistoryFactoryService() {
	}

    @Override
    public ISecureSecUserPWHistoryPKey newPKey() {
        ISecureSecUserPWHistoryPKey pkey =
            new SecureBuffSecUserPWHistoryPKey();
        return( pkey );
    }

	public SecureBuffSecUserPWHistoryPKey ensurePKey(ISecureSecUserPWHistoryPKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureBuffSecUserPWHistoryPKey) {
			return( (SecureBuffSecUserPWHistoryPKey)key );
		}
		else {
			SecureBuffSecUserPWHistoryPKey mapped = new SecureBuffSecUserPWHistoryPKey();
			mapped.setRequiredSecUserId( key.getRequiredSecUserId() );
			mapped.setRequiredPWSetStamp( key.getRequiredPWSetStamp() );
			return( mapped );
		}
	}

	@Override
	public ISecureSecUserPWHistoryHPKey newHPKey() {
		ISecureSecUserPWHistoryHPKey hpkey =
			new SecureBuffSecUserPWHistoryHPKey();
		return( hpkey );
	}

	public SecureBuffSecUserPWHistoryHPKey ensureHPKey(ISecureSecUserPWHistoryHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof SecureBuffSecUserPWHistoryHPKey) {
			return( (SecureBuffSecUserPWHistoryHPKey)key );
		}
		else {
			SecureBuffSecUserPWHistoryHPKey mapped = new SecureBuffSecUserPWHistoryHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredSecUserId( key.getRequiredSecUserId() );
			mapped.setRequiredPWSetStamp( key.getRequiredPWSetStamp() );
			return( mapped );
		}
	}

	@Override
	public ISecureSecUserPWHistoryByUserIdxKey newByUserIdxKey() {
		ISecureSecUserPWHistoryByUserIdxKey key =
			new SecureBuffSecUserPWHistoryByUserIdxKey();
		return( key );
	}

	public SecureBuffSecUserPWHistoryByUserIdxKey ensureByUserIdxKey(ISecureSecUserPWHistoryByUserIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureBuffSecUserPWHistoryByUserIdxKey) {
			return( (SecureBuffSecUserPWHistoryByUserIdxKey)key );
		}
		else {
			SecureBuffSecUserPWHistoryByUserIdxKey mapped = new SecureBuffSecUserPWHistoryByUserIdxKey();
			mapped.setRequiredSecUserId( key.getRequiredSecUserId() );
			return( mapped );
		}
	}

	@Override
	public ISecureSecUserPWHistoryBySetStampIdxKey newBySetStampIdxKey() {
		ISecureSecUserPWHistoryBySetStampIdxKey key =
			new SecureBuffSecUserPWHistoryBySetStampIdxKey();
		return( key );
	}

	public SecureBuffSecUserPWHistoryBySetStampIdxKey ensureBySetStampIdxKey(ISecureSecUserPWHistoryBySetStampIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureBuffSecUserPWHistoryBySetStampIdxKey) {
			return( (SecureBuffSecUserPWHistoryBySetStampIdxKey)key );
		}
		else {
			SecureBuffSecUserPWHistoryBySetStampIdxKey mapped = new SecureBuffSecUserPWHistoryBySetStampIdxKey();
			mapped.setRequiredPWSetStamp( key.getRequiredPWSetStamp() );
			return( mapped );
		}
	}

	@Override
	public ISecureSecUserPWHistoryByReplacedStampIdxKey newByReplacedStampIdxKey() {
		ISecureSecUserPWHistoryByReplacedStampIdxKey key =
			new SecureBuffSecUserPWHistoryByReplacedStampIdxKey();
		return( key );
	}

	public SecureBuffSecUserPWHistoryByReplacedStampIdxKey ensureByReplacedStampIdxKey(ISecureSecUserPWHistoryByReplacedStampIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureBuffSecUserPWHistoryByReplacedStampIdxKey) {
			return( (SecureBuffSecUserPWHistoryByReplacedStampIdxKey)key );
		}
		else {
			SecureBuffSecUserPWHistoryByReplacedStampIdxKey mapped = new SecureBuffSecUserPWHistoryByReplacedStampIdxKey();
			mapped.setRequiredPWReplacedStamp( key.getRequiredPWReplacedStamp() );
			return( mapped );
		}
	}

	@Override
	public ISecureSecUserPWHistory newRec() {
		ISecureSecUserPWHistory rec =
			new SecureBuffSecUserPWHistory();
		return( rec );
	}

	public SecureBuffSecUserPWHistory ensureRec(ISecureSecUserPWHistory rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof SecureBuffSecUserPWHistory) {
			return ((SecureBuffSecUserPWHistory)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case ISecureSecUserPWHistory.CLASS_CODE: {
					SecureBuffSecUserPWHistory mapped = new SecureBuffSecUserPWHistory();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of SecureSecUserPWHistory",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of SecureSecUserPWHistory");
			}
		}
	}

	@Override
	public ISecureSecUserPWHistoryH newHRec() {
		ISecureSecUserPWHistoryH hrec =
			new SecureBuffSecUserPWHistoryH();
		return( hrec );
	}

	public SecureBuffSecUserPWHistoryH ensureHRec(ISecureSecUserPWHistoryH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof SecureBuffSecUserPWHistoryH) {
			return ((SecureBuffSecUserPWHistoryH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case ISecureSecUserPWHistory.CLASS_CODE: {
					SecureBuffSecUserPWHistoryH mapped = new SecureBuffSecUserPWHistoryH();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of SecureSecUserPWHistory",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of SecureSecUserPWHistory");
			}
		}
	}
}
