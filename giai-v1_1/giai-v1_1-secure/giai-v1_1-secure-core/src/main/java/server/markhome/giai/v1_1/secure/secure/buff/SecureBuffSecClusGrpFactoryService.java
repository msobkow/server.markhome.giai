
// Description: Java 25 Factory service implementation for SecClusGrp buffers

/*
 *	com.tournamenthouse.mms.MovMemSys
 *
 *	Copyright (c) 2021-2027 Robert Pomedli rpomedli@tournamenthouse.com
 *	
 *	Tournamenthouse International Movement Memory System (MMS) 1.1
 *	
 *	This file and related directories are part of The Tournamenthouse International
 *	Movement Memory System, Version 1.1.
 *	
 *	This file and related directories consist of proprietary software copyright
 *	and owned by Robert Pomedli of Tournamenthouse.com headquartered in Orleans,
 *	Ontario, Canada, and produced in accordance with Canadian Legal requirements.
 *	
 *	All rights reserved. You may not possess, review, reference, or use this
 *	file or the subdirectories below unless authorized in writing by Robert Pomedli.
 *	
 *	Unless required by applicable law or agreed to in writing, software
 *	distributed under the License is distributed on an "AS IS" BASIS,
 *	WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied,
 *	unless required by the Canadian Legal System or international Treaties that
 *	Canada has signed on to.
 *	
 *	See the License for the specific language governing permissions and
 *	limitations under the License.
 *	
 *	This project incorporates and requires the giai-core 1.1 services from Mark
 *	Stephen Sobkow's projects:
 *	
 *		git clone git://github.com/msobkow/server.markhome.giai.giai-core.git
 *	
 *	Tournamenthouse International and Robert Pomedli are granted a Commercial Distribution
 *	License for giai-core by Mark Stephen Sobkow effective 2026-12-01T00:00:00Z as described
 *	by the sample license included with this project source, allowing them to distribute
 *	modified versions of the giai-core source code if they so require.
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
 *	Java 25 Factory service implementation for SecClusGrp buffers.
 */
@Service("secure11BuffSecClusGrpFactoryService")
public class SecureBuffSecClusGrpFactoryService
	implements ISecureSecClusGrpFactory
{
	public MovMemSysBuffSecClusGrpFactoryService() {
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
