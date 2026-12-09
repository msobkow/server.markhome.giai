
// Description: Java 25 Factory service implementation for ISOCcy buffers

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
 *	Java 25 Factory service implementation for ISOCcy buffers.
 */
@Service("secure11BuffISOCcyFactoryService")
public class SecureBuffISOCcyFactoryService
	implements ISecureISOCcyFactory
{
	public MovMemSysBuffISOCcyFactoryService() {
	}

	@Override
	public ISecureISOCcyHPKey newHPKey() {
		ISecureISOCcyHPKey hpkey =
			new SecureBuffISOCcyHPKey();
		return( hpkey );
	}

	public SecureBuffISOCcyHPKey ensureHPKey(ISecureISOCcyHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof SecureBuffISOCcyHPKey) {
			return( (SecureBuffISOCcyHPKey)key );
		}
		else {
			SecureBuffISOCcyHPKey mapped = new SecureBuffISOCcyHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredISOCcyId( key.getRequiredISOCcyId() );
			return( mapped );
		}
	}

	@Override
	public ISecureISOCcyByCcyCdIdxKey newByCcyCdIdxKey() {
		ISecureISOCcyByCcyCdIdxKey key =
			new SecureBuffISOCcyByCcyCdIdxKey();
		return( key );
	}

	public SecureBuffISOCcyByCcyCdIdxKey ensureByCcyCdIdxKey(ISecureISOCcyByCcyCdIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureBuffISOCcyByCcyCdIdxKey) {
			return( (SecureBuffISOCcyByCcyCdIdxKey)key );
		}
		else {
			SecureBuffISOCcyByCcyCdIdxKey mapped = new SecureBuffISOCcyByCcyCdIdxKey();
			mapped.setRequiredISOCode( key.getRequiredISOCode() );
			return( mapped );
		}
	}

	@Override
	public ISecureISOCcyByCcyNmIdxKey newByCcyNmIdxKey() {
		ISecureISOCcyByCcyNmIdxKey key =
			new SecureBuffISOCcyByCcyNmIdxKey();
		return( key );
	}

	public SecureBuffISOCcyByCcyNmIdxKey ensureByCcyNmIdxKey(ISecureISOCcyByCcyNmIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureBuffISOCcyByCcyNmIdxKey) {
			return( (SecureBuffISOCcyByCcyNmIdxKey)key );
		}
		else {
			SecureBuffISOCcyByCcyNmIdxKey mapped = new SecureBuffISOCcyByCcyNmIdxKey();
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

	@Override
	public ISecureISOCcy newRec() {
		ISecureISOCcy rec =
			new SecureBuffISOCcy();
		return( rec );
	}

	public SecureBuffISOCcy ensureRec(ISecureISOCcy rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof SecureBuffISOCcy) {
			return ((SecureBuffISOCcy)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case ISecureISOCcy.CLASS_CODE: {
					SecureBuffISOCcy mapped = new SecureBuffISOCcy();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of SecureISOCcy",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of SecureISOCcy");
			}
		}
	}

	@Override
	public ISecureISOCcyH newHRec() {
		ISecureISOCcyH hrec =
			new SecureBuffISOCcyH();
		return( hrec );
	}

	public SecureBuffISOCcyH ensureHRec(ISecureISOCcyH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof SecureBuffISOCcyH) {
			return ((SecureBuffISOCcyH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case ISecureISOCcy.CLASS_CODE: {
					SecureBuffISOCcyH mapped = new SecureBuffISOCcyH();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of SecureISOCcy",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of SecureISOCcy");
			}
		}
	}
}
