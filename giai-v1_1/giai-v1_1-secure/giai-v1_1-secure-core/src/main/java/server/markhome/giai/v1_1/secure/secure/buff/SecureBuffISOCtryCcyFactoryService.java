
// Description: Java 25 Factory service implementation for ISOCtryCcy buffers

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
 *	Java 25 Factory service implementation for ISOCtryCcy buffers.
 */
@Service("secure11BuffISOCtryCcyFactoryService")
public class SecureBuffISOCtryCcyFactoryService
	implements ISecureISOCtryCcyFactory
{
	public MovMemSysBuffISOCtryCcyFactoryService() {
	}

    @Override
    public ISecureISOCtryCcyPKey newPKey() {
        ISecureISOCtryCcyPKey pkey =
            new SecureBuffISOCtryCcyPKey();
        return( pkey );
    }

	public SecureBuffISOCtryCcyPKey ensurePKey(ISecureISOCtryCcyPKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureBuffISOCtryCcyPKey) {
			return( (SecureBuffISOCtryCcyPKey)key );
		}
		else {
			SecureBuffISOCtryCcyPKey mapped = new SecureBuffISOCtryCcyPKey();
			mapped.setRequiredISOCtryId( key.getRequiredISOCtryId() );
			mapped.setRequiredISOCcyId( key.getRequiredISOCcyId() );
			return( mapped );
		}
	}

	@Override
	public ISecureISOCtryCcyHPKey newHPKey() {
		ISecureISOCtryCcyHPKey hpkey =
			new SecureBuffISOCtryCcyHPKey();
		return( hpkey );
	}

	public SecureBuffISOCtryCcyHPKey ensureHPKey(ISecureISOCtryCcyHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof SecureBuffISOCtryCcyHPKey) {
			return( (SecureBuffISOCtryCcyHPKey)key );
		}
		else {
			SecureBuffISOCtryCcyHPKey mapped = new SecureBuffISOCtryCcyHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredISOCtryId( key.getRequiredISOCtryId() );
			mapped.setRequiredISOCcyId( key.getRequiredISOCcyId() );
			return( mapped );
		}
	}

	@Override
	public ISecureISOCtryCcyByCtryIdxKey newByCtryIdxKey() {
		ISecureISOCtryCcyByCtryIdxKey key =
			new SecureBuffISOCtryCcyByCtryIdxKey();
		return( key );
	}

	public SecureBuffISOCtryCcyByCtryIdxKey ensureByCtryIdxKey(ISecureISOCtryCcyByCtryIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureBuffISOCtryCcyByCtryIdxKey) {
			return( (SecureBuffISOCtryCcyByCtryIdxKey)key );
		}
		else {
			SecureBuffISOCtryCcyByCtryIdxKey mapped = new SecureBuffISOCtryCcyByCtryIdxKey();
			mapped.setRequiredISOCtryId( key.getRequiredISOCtryId() );
			return( mapped );
		}
	}

	@Override
	public ISecureISOCtryCcyByCcyIdxKey newByCcyIdxKey() {
		ISecureISOCtryCcyByCcyIdxKey key =
			new SecureBuffISOCtryCcyByCcyIdxKey();
		return( key );
	}

	public SecureBuffISOCtryCcyByCcyIdxKey ensureByCcyIdxKey(ISecureISOCtryCcyByCcyIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureBuffISOCtryCcyByCcyIdxKey) {
			return( (SecureBuffISOCtryCcyByCcyIdxKey)key );
		}
		else {
			SecureBuffISOCtryCcyByCcyIdxKey mapped = new SecureBuffISOCtryCcyByCcyIdxKey();
			mapped.setRequiredISOCcyId( key.getRequiredISOCcyId() );
			return( mapped );
		}
	}

	@Override
	public ISecureISOCtryCcy newRec() {
		ISecureISOCtryCcy rec =
			new SecureBuffISOCtryCcy();
		return( rec );
	}

	public SecureBuffISOCtryCcy ensureRec(ISecureISOCtryCcy rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof SecureBuffISOCtryCcy) {
			return ((SecureBuffISOCtryCcy)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case ISecureISOCtryCcy.CLASS_CODE: {
					SecureBuffISOCtryCcy mapped = new SecureBuffISOCtryCcy();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of SecureISOCtryCcy",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of SecureISOCtryCcy");
			}
		}
	}

	@Override
	public ISecureISOCtryCcyH newHRec() {
		ISecureISOCtryCcyH hrec =
			new SecureBuffISOCtryCcyH();
		return( hrec );
	}

	public SecureBuffISOCtryCcyH ensureHRec(ISecureISOCtryCcyH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof SecureBuffISOCtryCcyH) {
			return ((SecureBuffISOCtryCcyH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case ISecureISOCtryCcy.CLASS_CODE: {
					SecureBuffISOCtryCcyH mapped = new SecureBuffISOCtryCcyH();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of SecureISOCtryCcy",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of SecureISOCtryCcy");
			}
		}
	}
}
