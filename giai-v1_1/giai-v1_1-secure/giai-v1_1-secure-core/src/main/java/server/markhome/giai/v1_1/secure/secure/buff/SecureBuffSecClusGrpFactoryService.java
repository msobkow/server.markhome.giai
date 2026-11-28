
// Description: Java 25 Factory service implementation for SecClusGrp buffers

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
 *	Java 25 Factory service implementation for SecClusGrp buffers.
 */
@Service("secure11BuffSecClusGrpFactoryService")
public class SecureBuffSecClusGrpFactoryService
	implements ISecureSecClusGrpFactory
{
	public SecureBuffSecClusGrpFactoryService() {
	}

	@Override
	public ISecureSecClusGrpHPKey newHPKey() {
		ISecureSecClusGrpHPKey hpkey =
			new SecureBuffSecClusGrpHPKey();
		return( hpkey );
	}

	public SecureBuffSecClusGrpHPKey ensureHPKey(ISecureSecClusGrpHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof SecureBuffSecClusGrpHPKey) {
			return( (SecureBuffSecClusGrpHPKey)key );
		}
		else {
			SecureBuffSecClusGrpHPKey mapped = new SecureBuffSecClusGrpHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredSecClusGrpId( key.getRequiredSecClusGrpId() );
			return( mapped );
		}
	}

	@Override
	public ISecureSecClusGrpByClusterIdxKey newByClusterIdxKey() {
		ISecureSecClusGrpByClusterIdxKey key =
			new SecureBuffSecClusGrpByClusterIdxKey();
		return( key );
	}

	public SecureBuffSecClusGrpByClusterIdxKey ensureByClusterIdxKey(ISecureSecClusGrpByClusterIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureBuffSecClusGrpByClusterIdxKey) {
			return( (SecureBuffSecClusGrpByClusterIdxKey)key );
		}
		else {
			SecureBuffSecClusGrpByClusterIdxKey mapped = new SecureBuffSecClusGrpByClusterIdxKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			return( mapped );
		}
	}

	@Override
	public ISecureSecClusGrpByNameIdxKey newByNameIdxKey() {
		ISecureSecClusGrpByNameIdxKey key =
			new SecureBuffSecClusGrpByNameIdxKey();
		return( key );
	}

	public SecureBuffSecClusGrpByNameIdxKey ensureByNameIdxKey(ISecureSecClusGrpByNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureBuffSecClusGrpByNameIdxKey) {
			return( (SecureBuffSecClusGrpByNameIdxKey)key );
		}
		else {
			SecureBuffSecClusGrpByNameIdxKey mapped = new SecureBuffSecClusGrpByNameIdxKey();
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

	@Override
	public ISecureSecClusGrpByUNameIdxKey newByUNameIdxKey() {
		ISecureSecClusGrpByUNameIdxKey key =
			new SecureBuffSecClusGrpByUNameIdxKey();
		return( key );
	}

	public SecureBuffSecClusGrpByUNameIdxKey ensureByUNameIdxKey(ISecureSecClusGrpByUNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureBuffSecClusGrpByUNameIdxKey) {
			return( (SecureBuffSecClusGrpByUNameIdxKey)key );
		}
		else {
			SecureBuffSecClusGrpByUNameIdxKey mapped = new SecureBuffSecClusGrpByUNameIdxKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

	@Override
	public ISecureSecClusGrp newRec() {
		ISecureSecClusGrp rec =
			new SecureBuffSecClusGrp();
		return( rec );
	}

	public SecureBuffSecClusGrp ensureRec(ISecureSecClusGrp rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof SecureBuffSecClusGrp) {
			return ((SecureBuffSecClusGrp)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case ISecureSecClusGrp.CLASS_CODE: {
					SecureBuffSecClusGrp mapped = new SecureBuffSecClusGrp();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of SecureSecClusGrp",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of SecureSecClusGrp");
			}
		}
	}

	@Override
	public ISecureSecClusGrpH newHRec() {
		ISecureSecClusGrpH hrec =
			new SecureBuffSecClusGrpH();
		return( hrec );
	}

	public SecureBuffSecClusGrpH ensureHRec(ISecureSecClusGrpH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof SecureBuffSecClusGrpH) {
			return ((SecureBuffSecClusGrpH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case ISecureSecClusGrp.CLASS_CODE: {
					SecureBuffSecClusGrpH mapped = new SecureBuffSecClusGrpH();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of SecureSecClusGrp",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of SecureSecClusGrp");
			}
		}
	}
}
