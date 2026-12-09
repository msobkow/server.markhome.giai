
// Description: Java 25 Factory service implementation for SecUserPWHistory buffers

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
 *	Java 25 Factory service implementation for SecUserPWHistory buffers.
 */
@Service("secure11BuffSecUserPWHistoryFactoryService")
public class SecureBuffSecUserPWHistoryFactoryService
	implements ISecureSecUserPWHistoryFactory
{
	public MovMemSysBuffSecUserPWHistoryFactoryService() {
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
