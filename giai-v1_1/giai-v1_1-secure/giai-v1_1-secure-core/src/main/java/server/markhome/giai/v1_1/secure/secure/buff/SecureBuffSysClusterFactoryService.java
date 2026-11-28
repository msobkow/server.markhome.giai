
// Description: Java 25 Factory service implementation for SysCluster buffers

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
 *	Java 25 Factory service implementation for SysCluster buffers.
 */
@Service("secure11BuffSysClusterFactoryService")
public class SecureBuffSysClusterFactoryService
	implements ISecureSysClusterFactory
{
	public SecureBuffSysClusterFactoryService() {
	}

	@Override
	public ISecureSysClusterHPKey newHPKey() {
		ISecureSysClusterHPKey hpkey =
			new SecureBuffSysClusterHPKey();
		return( hpkey );
	}

	public SecureBuffSysClusterHPKey ensureHPKey(ISecureSysClusterHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof SecureBuffSysClusterHPKey) {
			return( (SecureBuffSysClusterHPKey)key );
		}
		else {
			SecureBuffSysClusterHPKey mapped = new SecureBuffSysClusterHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredSingletonId( key.getRequiredSingletonId() );
			return( mapped );
		}
	}

	@Override
	public ISecureSysClusterByClusterIdxKey newByClusterIdxKey() {
		ISecureSysClusterByClusterIdxKey key =
			new SecureBuffSysClusterByClusterIdxKey();
		return( key );
	}

	public SecureBuffSysClusterByClusterIdxKey ensureByClusterIdxKey(ISecureSysClusterByClusterIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureBuffSysClusterByClusterIdxKey) {
			return( (SecureBuffSysClusterByClusterIdxKey)key );
		}
		else {
			SecureBuffSysClusterByClusterIdxKey mapped = new SecureBuffSysClusterByClusterIdxKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			return( mapped );
		}
	}

	@Override
	public ISecureSysCluster newRec() {
		ISecureSysCluster rec =
			new SecureBuffSysCluster();
		return( rec );
	}

	public SecureBuffSysCluster ensureRec(ISecureSysCluster rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof SecureBuffSysCluster) {
			return ((SecureBuffSysCluster)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case ISecureSysCluster.CLASS_CODE: {
					SecureBuffSysCluster mapped = new SecureBuffSysCluster();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of SecureSysCluster",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of SecureSysCluster");
			}
		}
	}

	@Override
	public ISecureSysClusterH newHRec() {
		ISecureSysClusterH hrec =
			new SecureBuffSysClusterH();
		return( hrec );
	}

	public SecureBuffSysClusterH ensureHRec(ISecureSysClusterH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof SecureBuffSysClusterH) {
			return ((SecureBuffSysClusterH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case ISecureSysCluster.CLASS_CODE: {
					SecureBuffSysClusterH mapped = new SecureBuffSysClusterH();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of SecureSysCluster",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of SecureSysCluster");
			}
		}
	}
}
