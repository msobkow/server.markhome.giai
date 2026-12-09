
// Description: Java 25 Factory service implementation for URLProtocol buffers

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

package server.markhome.giai.v1_1.internet.internet.buff;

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
import server.markhome.giai.v1_1.internet.internetpub.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.internet.internetprot.*;
import server.markhome.giai.v1_1.internet.internetprotobj.*;
import server.markhome.giai.v1_1.internet.internet.*;
import server.markhome.giai.v1_1.internet.internetobj.*;

/*
 *	Java 25 Factory service implementation for URLProtocol buffers.
 */
@Service("internet11BuffURLProtocolFactoryService")
public class InterNetBuffURLProtocolFactoryService
	implements IInterNetURLProtocolFactory
{
	public MovMemSysBuffURLProtocolFactoryService() {
	}

	@Override
	public IInterNetURLProtocolHPKey newHPKey() {
		IInterNetURLProtocolHPKey hpkey =
			new InterNetBuffURLProtocolHPKey();
		return( hpkey );
	}

	public InterNetBuffURLProtocolHPKey ensureHPKey(IInterNetURLProtocolHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof InterNetBuffURLProtocolHPKey) {
			return( (InterNetBuffURLProtocolHPKey)key );
		}
		else {
			InterNetBuffURLProtocolHPKey mapped = new InterNetBuffURLProtocolHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredURLProtocolId( key.getRequiredURLProtocolId() );
			return( mapped );
		}
	}

	@Override
	public IInterNetURLProtocolByUNameIdxKey newByUNameIdxKey() {
		IInterNetURLProtocolByUNameIdxKey key =
			new InterNetBuffURLProtocolByUNameIdxKey();
		return( key );
	}

	public InterNetBuffURLProtocolByUNameIdxKey ensureByUNameIdxKey(IInterNetURLProtocolByUNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof InterNetBuffURLProtocolByUNameIdxKey) {
			return( (InterNetBuffURLProtocolByUNameIdxKey)key );
		}
		else {
			InterNetBuffURLProtocolByUNameIdxKey mapped = new InterNetBuffURLProtocolByUNameIdxKey();
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

	@Override
	public IInterNetURLProtocolByIsSecureIdxKey newByIsSecureIdxKey() {
		IInterNetURLProtocolByIsSecureIdxKey key =
			new InterNetBuffURLProtocolByIsSecureIdxKey();
		return( key );
	}

	public InterNetBuffURLProtocolByIsSecureIdxKey ensureByIsSecureIdxKey(IInterNetURLProtocolByIsSecureIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof InterNetBuffURLProtocolByIsSecureIdxKey) {
			return( (InterNetBuffURLProtocolByIsSecureIdxKey)key );
		}
		else {
			InterNetBuffURLProtocolByIsSecureIdxKey mapped = new InterNetBuffURLProtocolByIsSecureIdxKey();
			mapped.setRequiredIsSecure( key.getRequiredIsSecure() );
			return( mapped );
		}
	}

	@Override
	public IInterNetURLProtocol newRec() {
		IInterNetURLProtocol rec =
			new InterNetBuffURLProtocol();
		return( rec );
	}

	public InterNetBuffURLProtocol ensureRec(IInterNetURLProtocol rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof InterNetBuffURLProtocol) {
			return ((InterNetBuffURLProtocol)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IInterNetURLProtocol.CLASS_CODE: {
					InterNetBuffURLProtocol mapped = new InterNetBuffURLProtocol();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of InterNetURLProtocol",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of InterNetURLProtocol");
			}
		}
	}

	@Override
	public IInterNetURLProtocolH newHRec() {
		IInterNetURLProtocolH hrec =
			new InterNetBuffURLProtocolH();
		return( hrec );
	}

	public InterNetBuffURLProtocolH ensureHRec(IInterNetURLProtocolH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof InterNetBuffURLProtocolH) {
			return ((InterNetBuffURLProtocolH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IInterNetURLProtocol.CLASS_CODE: {
					InterNetBuffURLProtocolH mapped = new InterNetBuffURLProtocolH();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of InterNetURLProtocol",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of InterNetURLProtocol");
			}
		}
	}
}
