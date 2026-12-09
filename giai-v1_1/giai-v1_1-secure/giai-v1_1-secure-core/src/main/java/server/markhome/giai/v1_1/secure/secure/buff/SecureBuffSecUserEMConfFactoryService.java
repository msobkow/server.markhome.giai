
// Description: Java 25 Factory service implementation for SecUserEMConf buffers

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
 *	Java 25 Factory service implementation for SecUserEMConf buffers.
 */
@Service("secure11BuffSecUserEMConfFactoryService")
public class SecureBuffSecUserEMConfFactoryService
	implements ISecureSecUserEMConfFactory
{
	public MovMemSysBuffSecUserEMConfFactoryService() {
	}

	@Override
	public ISecureSecUserEMConfHPKey newHPKey() {
		ISecureSecUserEMConfHPKey hpkey =
			new SecureBuffSecUserEMConfHPKey();
		return( hpkey );
	}

	public SecureBuffSecUserEMConfHPKey ensureHPKey(ISecureSecUserEMConfHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof SecureBuffSecUserEMConfHPKey) {
			return( (SecureBuffSecUserEMConfHPKey)key );
		}
		else {
			SecureBuffSecUserEMConfHPKey mapped = new SecureBuffSecUserEMConfHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredSecUserId( key.getRequiredSecUserId() );
			return( mapped );
		}
	}

	@Override
	public ISecureSecUserEMConfByUUuid6IdxKey newByUUuid6IdxKey() {
		ISecureSecUserEMConfByUUuid6IdxKey key =
			new SecureBuffSecUserEMConfByUUuid6IdxKey();
		return( key );
	}

	public SecureBuffSecUserEMConfByUUuid6IdxKey ensureByUUuid6IdxKey(ISecureSecUserEMConfByUUuid6IdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureBuffSecUserEMConfByUUuid6IdxKey) {
			return( (SecureBuffSecUserEMConfByUUuid6IdxKey)key );
		}
		else {
			SecureBuffSecUserEMConfByUUuid6IdxKey mapped = new SecureBuffSecUserEMConfByUUuid6IdxKey();
			mapped.setRequiredEMConfirmationUuid6( key.getRequiredEMConfirmationUuid6() );
			return( mapped );
		}
	}

	@Override
	public ISecureSecUserEMConfByConfEMAddrIdxKey newByConfEMAddrIdxKey() {
		ISecureSecUserEMConfByConfEMAddrIdxKey key =
			new SecureBuffSecUserEMConfByConfEMAddrIdxKey();
		return( key );
	}

	public SecureBuffSecUserEMConfByConfEMAddrIdxKey ensureByConfEMAddrIdxKey(ISecureSecUserEMConfByConfEMAddrIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureBuffSecUserEMConfByConfEMAddrIdxKey) {
			return( (SecureBuffSecUserEMConfByConfEMAddrIdxKey)key );
		}
		else {
			SecureBuffSecUserEMConfByConfEMAddrIdxKey mapped = new SecureBuffSecUserEMConfByConfEMAddrIdxKey();
			mapped.setRequiredConfirmEMailAddr( key.getRequiredConfirmEMailAddr() );
			return( mapped );
		}
	}

	@Override
	public ISecureSecUserEMConfBySentStampIdxKey newBySentStampIdxKey() {
		ISecureSecUserEMConfBySentStampIdxKey key =
			new SecureBuffSecUserEMConfBySentStampIdxKey();
		return( key );
	}

	public SecureBuffSecUserEMConfBySentStampIdxKey ensureBySentStampIdxKey(ISecureSecUserEMConfBySentStampIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureBuffSecUserEMConfBySentStampIdxKey) {
			return( (SecureBuffSecUserEMConfBySentStampIdxKey)key );
		}
		else {
			SecureBuffSecUserEMConfBySentStampIdxKey mapped = new SecureBuffSecUserEMConfBySentStampIdxKey();
			mapped.setRequiredEMailSentStamp( key.getRequiredEMailSentStamp() );
			return( mapped );
		}
	}

	@Override
	public ISecureSecUserEMConfByNewAcctIdxKey newByNewAcctIdxKey() {
		ISecureSecUserEMConfByNewAcctIdxKey key =
			new SecureBuffSecUserEMConfByNewAcctIdxKey();
		return( key );
	}

	public SecureBuffSecUserEMConfByNewAcctIdxKey ensureByNewAcctIdxKey(ISecureSecUserEMConfByNewAcctIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureBuffSecUserEMConfByNewAcctIdxKey) {
			return( (SecureBuffSecUserEMConfByNewAcctIdxKey)key );
		}
		else {
			SecureBuffSecUserEMConfByNewAcctIdxKey mapped = new SecureBuffSecUserEMConfByNewAcctIdxKey();
			mapped.setRequiredNewAccount( key.getRequiredNewAccount() );
			return( mapped );
		}
	}

	@Override
	public ISecureSecUserEMConf newRec() {
		ISecureSecUserEMConf rec =
			new SecureBuffSecUserEMConf();
		return( rec );
	}

	public SecureBuffSecUserEMConf ensureRec(ISecureSecUserEMConf rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof SecureBuffSecUserEMConf) {
			return ((SecureBuffSecUserEMConf)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case ISecureSecUserEMConf.CLASS_CODE: {
					SecureBuffSecUserEMConf mapped = new SecureBuffSecUserEMConf();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of SecureSecUserEMConf",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of SecureSecUserEMConf");
			}
		}
	}

	@Override
	public ISecureSecUserEMConfH newHRec() {
		ISecureSecUserEMConfH hrec =
			new SecureBuffSecUserEMConfH();
		return( hrec );
	}

	public SecureBuffSecUserEMConfH ensureHRec(ISecureSecUserEMConfH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof SecureBuffSecUserEMConfH) {
			return ((SecureBuffSecUserEMConfH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case ISecureSecUserEMConf.CLASS_CODE: {
					SecureBuffSecUserEMConfH mapped = new SecureBuffSecUserEMConfH();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of SecureSecUserEMConf",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of SecureSecUserEMConf");
			}
		}
	}
}
