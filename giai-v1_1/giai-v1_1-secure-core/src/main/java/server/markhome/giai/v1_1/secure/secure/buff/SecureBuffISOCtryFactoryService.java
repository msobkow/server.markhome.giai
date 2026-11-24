
// Description: Java 25 Factory service implementation for ISOCtry buffers

/*
 *	server.markhome.giai.Secure
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation 1.1 Secure - Security Services
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow mark.sobkow@gmail.com
 *	
 *	These files are part of Guided Intelligence Architecture Implementation Security Services.
 *	
 *	Licensed under the Apache License, Version 2.0 (the "License"); you may not use this
 *	file except in compliance with the License.  You may obtain a copy of the License at
 *	
 *	http://www.apache.org/licenses/LICENSE-2.0
 *	
 *	Yorkton Code Fractal Security Services is distributed in the hope that it will be useful,
 *	but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY
 *	or FITNESS FOR A PARTICULAR PURPOSE express or implied unless required by
 *	Canadian Software Standards or International Law or Treaties.
 *	
 *	See the License for the specific language governing permissions and limitations under
 *	the License.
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
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.secure.secureprot.*;
import server.markhome.giai.v1_1.secure.secureprotobj.*;
import server.markhome.giai.v1_1.secure.secure.*;
import server.markhome.giai.v1_1.secure.secureobj.*;

/*
 *	Java 25 Factory service implementation for ISOCtry buffers.
 */
@Service("secure11BuffISOCtryFactoryService")
public class SecureBuffISOCtryFactoryService
	implements ISecureISOCtryFactory
{
	public SecureBuffISOCtryFactoryService() {
	}

	@Override
	public ISecureISOCtryHPKey newHPKey() {
		ISecureISOCtryHPKey hpkey =
			new SecureBuffISOCtryHPKey();
		return( hpkey );
	}

	public SecureBuffISOCtryHPKey ensureHPKey(ISecureISOCtryHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof SecureBuffISOCtryHPKey) {
			return( (SecureBuffISOCtryHPKey)key );
		}
		else {
			SecureBuffISOCtryHPKey mapped = new SecureBuffISOCtryHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredISOCtryId( key.getRequiredISOCtryId() );
			return( mapped );
		}
	}

	@Override
	public ISecureISOCtryByISOCodeIdxKey newByISOCodeIdxKey() {
		ISecureISOCtryByISOCodeIdxKey key =
			new SecureBuffISOCtryByISOCodeIdxKey();
		return( key );
	}

	public SecureBuffISOCtryByISOCodeIdxKey ensureByISOCodeIdxKey(ISecureISOCtryByISOCodeIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureBuffISOCtryByISOCodeIdxKey) {
			return( (SecureBuffISOCtryByISOCodeIdxKey)key );
		}
		else {
			SecureBuffISOCtryByISOCodeIdxKey mapped = new SecureBuffISOCtryByISOCodeIdxKey();
			mapped.setRequiredISOCode( key.getRequiredISOCode() );
			return( mapped );
		}
	}

	@Override
	public ISecureISOCtryByNameIdxKey newByNameIdxKey() {
		ISecureISOCtryByNameIdxKey key =
			new SecureBuffISOCtryByNameIdxKey();
		return( key );
	}

	public SecureBuffISOCtryByNameIdxKey ensureByNameIdxKey(ISecureISOCtryByNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureBuffISOCtryByNameIdxKey) {
			return( (SecureBuffISOCtryByNameIdxKey)key );
		}
		else {
			SecureBuffISOCtryByNameIdxKey mapped = new SecureBuffISOCtryByNameIdxKey();
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

	@Override
	public ISecureISOCtry newRec() {
		ISecureISOCtry rec =
			new SecureBuffISOCtry();
		return( rec );
	}

	public SecureBuffISOCtry ensureRec(ISecureISOCtry rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof SecureBuffISOCtry) {
			return ((SecureBuffISOCtry)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case ISecureISOCtry.CLASS_CODE: {
					SecureBuffISOCtry mapped = new SecureBuffISOCtry();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of SecureISOCtry",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of SecureISOCtry");
			}
		}
	}

	@Override
	public ISecureISOCtryH newHRec() {
		ISecureISOCtryH hrec =
			new SecureBuffISOCtryH();
		return( hrec );
	}

	public SecureBuffISOCtryH ensureHRec(ISecureISOCtryH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof SecureBuffISOCtryH) {
			return ((SecureBuffISOCtryH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case ISecureISOCtry.CLASS_CODE: {
					SecureBuffISOCtryH mapped = new SecureBuffISOCtryH();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of SecureISOCtry",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of SecureISOCtry");
			}
		}
	}
}
