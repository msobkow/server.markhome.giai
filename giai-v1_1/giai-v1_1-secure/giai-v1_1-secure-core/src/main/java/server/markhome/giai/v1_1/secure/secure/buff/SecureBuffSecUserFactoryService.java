
// Description: Java 25 Factory service implementation for SecUser buffers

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
 *	Java 25 Factory service implementation for SecUser buffers.
 */
@Service("secure11BuffSecUserFactoryService")
public class SecureBuffSecUserFactoryService
	implements ISecureSecUserFactory
{
	public SecureBuffSecUserFactoryService() {
	}

	@Override
	public ISecureSecUserHPKey newHPKey() {
		ISecureSecUserHPKey hpkey =
			new SecureBuffSecUserHPKey();
		return( hpkey );
	}

	public SecureBuffSecUserHPKey ensureHPKey(ISecureSecUserHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof SecureBuffSecUserHPKey) {
			return( (SecureBuffSecUserHPKey)key );
		}
		else {
			SecureBuffSecUserHPKey mapped = new SecureBuffSecUserHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredSecUserId( key.getRequiredSecUserId() );
			return( mapped );
		}
	}

	@Override
	public ISecureSecUserByULoginIdxKey newByULoginIdxKey() {
		ISecureSecUserByULoginIdxKey key =
			new SecureBuffSecUserByULoginIdxKey();
		return( key );
	}

	public SecureBuffSecUserByULoginIdxKey ensureByULoginIdxKey(ISecureSecUserByULoginIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureBuffSecUserByULoginIdxKey) {
			return( (SecureBuffSecUserByULoginIdxKey)key );
		}
		else {
			SecureBuffSecUserByULoginIdxKey mapped = new SecureBuffSecUserByULoginIdxKey();
			mapped.setRequiredLoginId( key.getRequiredLoginId() );
			return( mapped );
		}
	}

	@Override
	public ISecureSecUserByEMAddrIdxKey newByEMAddrIdxKey() {
		ISecureSecUserByEMAddrIdxKey key =
			new SecureBuffSecUserByEMAddrIdxKey();
		return( key );
	}

	public SecureBuffSecUserByEMAddrIdxKey ensureByEMAddrIdxKey(ISecureSecUserByEMAddrIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureBuffSecUserByEMAddrIdxKey) {
			return( (SecureBuffSecUserByEMAddrIdxKey)key );
		}
		else {
			SecureBuffSecUserByEMAddrIdxKey mapped = new SecureBuffSecUserByEMAddrIdxKey();
			mapped.setRequiredEMailAddress( key.getRequiredEMailAddress() );
			return( mapped );
		}
	}

	@Override
	public ISecureSecUser newRec() {
		ISecureSecUser rec =
			new SecureBuffSecUser();
		return( rec );
	}

	public SecureBuffSecUser ensureRec(ISecureSecUser rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof SecureBuffSecUser) {
			return ((SecureBuffSecUser)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case ISecureSecUser.CLASS_CODE: {
					SecureBuffSecUser mapped = new SecureBuffSecUser();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of SecureSecUser",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of SecureSecUser");
			}
		}
	}

	@Override
	public ISecureSecUserH newHRec() {
		ISecureSecUserH hrec =
			new SecureBuffSecUserH();
		return( hrec );
	}

	public SecureBuffSecUserH ensureHRec(ISecureSecUserH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof SecureBuffSecUserH) {
			return ((SecureBuffSecUserH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case ISecureSecUser.CLASS_CODE: {
					SecureBuffSecUserH mapped = new SecureBuffSecUserH();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of SecureSecUser",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of SecureSecUser");
			}
		}
	}
}
