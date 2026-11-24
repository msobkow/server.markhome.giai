
// Description: Java 25 Factory service implementation for ISOTZone buffers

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
 *	Java 25 Factory service implementation for ISOTZone buffers.
 */
@Service("secure11BuffISOTZoneFactoryService")
public class SecureBuffISOTZoneFactoryService
	implements ISecureISOTZoneFactory
{
	public SecureBuffISOTZoneFactoryService() {
	}

	@Override
	public ISecureISOTZoneHPKey newHPKey() {
		ISecureISOTZoneHPKey hpkey =
			new SecureBuffISOTZoneHPKey();
		return( hpkey );
	}

	public SecureBuffISOTZoneHPKey ensureHPKey(ISecureISOTZoneHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof SecureBuffISOTZoneHPKey) {
			return( (SecureBuffISOTZoneHPKey)key );
		}
		else {
			SecureBuffISOTZoneHPKey mapped = new SecureBuffISOTZoneHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredISOTZoneId( key.getRequiredISOTZoneId() );
			return( mapped );
		}
	}

	@Override
	public ISecureISOTZoneByOffsetIdxKey newByOffsetIdxKey() {
		ISecureISOTZoneByOffsetIdxKey key =
			new SecureBuffISOTZoneByOffsetIdxKey();
		return( key );
	}

	public SecureBuffISOTZoneByOffsetIdxKey ensureByOffsetIdxKey(ISecureISOTZoneByOffsetIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureBuffISOTZoneByOffsetIdxKey) {
			return( (SecureBuffISOTZoneByOffsetIdxKey)key );
		}
		else {
			SecureBuffISOTZoneByOffsetIdxKey mapped = new SecureBuffISOTZoneByOffsetIdxKey();
			mapped.setRequiredTZHourOffset( key.getRequiredTZHourOffset() );
			mapped.setRequiredTZMinOffset( key.getRequiredTZMinOffset() );
			return( mapped );
		}
	}

	@Override
	public ISecureISOTZoneByUTZNameIdxKey newByUTZNameIdxKey() {
		ISecureISOTZoneByUTZNameIdxKey key =
			new SecureBuffISOTZoneByUTZNameIdxKey();
		return( key );
	}

	public SecureBuffISOTZoneByUTZNameIdxKey ensureByUTZNameIdxKey(ISecureISOTZoneByUTZNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureBuffISOTZoneByUTZNameIdxKey) {
			return( (SecureBuffISOTZoneByUTZNameIdxKey)key );
		}
		else {
			SecureBuffISOTZoneByUTZNameIdxKey mapped = new SecureBuffISOTZoneByUTZNameIdxKey();
			mapped.setRequiredTZName( key.getRequiredTZName() );
			return( mapped );
		}
	}

	@Override
	public ISecureISOTZoneByIso8601IdxKey newByIso8601IdxKey() {
		ISecureISOTZoneByIso8601IdxKey key =
			new SecureBuffISOTZoneByIso8601IdxKey();
		return( key );
	}

	public SecureBuffISOTZoneByIso8601IdxKey ensureByIso8601IdxKey(ISecureISOTZoneByIso8601IdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureBuffISOTZoneByIso8601IdxKey) {
			return( (SecureBuffISOTZoneByIso8601IdxKey)key );
		}
		else {
			SecureBuffISOTZoneByIso8601IdxKey mapped = new SecureBuffISOTZoneByIso8601IdxKey();
			mapped.setRequiredIso8601( key.getRequiredIso8601() );
			return( mapped );
		}
	}

	@Override
	public ISecureISOTZone newRec() {
		ISecureISOTZone rec =
			new SecureBuffISOTZone();
		return( rec );
	}

	public SecureBuffISOTZone ensureRec(ISecureISOTZone rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof SecureBuffISOTZone) {
			return ((SecureBuffISOTZone)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case ISecureISOTZone.CLASS_CODE: {
					SecureBuffISOTZone mapped = new SecureBuffISOTZone();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of SecureISOTZone",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of SecureISOTZone");
			}
		}
	}

	@Override
	public ISecureISOTZoneH newHRec() {
		ISecureISOTZoneH hrec =
			new SecureBuffISOTZoneH();
		return( hrec );
	}

	public SecureBuffISOTZoneH ensureHRec(ISecureISOTZoneH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof SecureBuffISOTZoneH) {
			return ((SecureBuffISOTZoneH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case ISecureISOTZone.CLASS_CODE: {
					SecureBuffISOTZoneH mapped = new SecureBuffISOTZoneH();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of SecureISOTZone",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of SecureISOTZone");
			}
		}
	}
}
