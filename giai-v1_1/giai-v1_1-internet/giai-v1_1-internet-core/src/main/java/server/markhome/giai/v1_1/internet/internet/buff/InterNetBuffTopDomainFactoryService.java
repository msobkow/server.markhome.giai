
// Description: Java 25 Factory service implementation for TopDomain buffers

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
 *	Java 25 Factory service implementation for TopDomain buffers.
 */
@Service("internet11BuffTopDomainFactoryService")
public class InterNetBuffTopDomainFactoryService
	implements IInterNetTopDomainFactory
{
	public MovMemSysBuffTopDomainFactoryService() {
	}

	@Override
	public IInterNetTopDomainHPKey newHPKey() {
		IInterNetTopDomainHPKey hpkey =
			new InterNetBuffTopDomainHPKey();
		return( hpkey );
	}

	public InterNetBuffTopDomainHPKey ensureHPKey(IInterNetTopDomainHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof InterNetBuffTopDomainHPKey) {
			return( (InterNetBuffTopDomainHPKey)key );
		}
		else {
			InterNetBuffTopDomainHPKey mapped = new InterNetBuffTopDomainHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredId( key.getRequiredId() );
			return( mapped );
		}
	}

	@Override
	public IInterNetTopDomainByTenantIdxKey newByTenantIdxKey() {
		IInterNetTopDomainByTenantIdxKey key =
			new InterNetBuffTopDomainByTenantIdxKey();
		return( key );
	}

	public InterNetBuffTopDomainByTenantIdxKey ensureByTenantIdxKey(IInterNetTopDomainByTenantIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof InterNetBuffTopDomainByTenantIdxKey) {
			return( (InterNetBuffTopDomainByTenantIdxKey)key );
		}
		else {
			InterNetBuffTopDomainByTenantIdxKey mapped = new InterNetBuffTopDomainByTenantIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			return( mapped );
		}
	}

	@Override
	public IInterNetTopDomainByTldIdxKey newByTldIdxKey() {
		IInterNetTopDomainByTldIdxKey key =
			new InterNetBuffTopDomainByTldIdxKey();
		return( key );
	}

	public InterNetBuffTopDomainByTldIdxKey ensureByTldIdxKey(IInterNetTopDomainByTldIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof InterNetBuffTopDomainByTldIdxKey) {
			return( (InterNetBuffTopDomainByTldIdxKey)key );
		}
		else {
			InterNetBuffTopDomainByTldIdxKey mapped = new InterNetBuffTopDomainByTldIdxKey();
			mapped.setRequiredTldId( key.getRequiredTldId() );
			return( mapped );
		}
	}

	@Override
	public IInterNetTopDomainByNameIdxKey newByNameIdxKey() {
		IInterNetTopDomainByNameIdxKey key =
			new InterNetBuffTopDomainByNameIdxKey();
		return( key );
	}

	public InterNetBuffTopDomainByNameIdxKey ensureByNameIdxKey(IInterNetTopDomainByNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof InterNetBuffTopDomainByNameIdxKey) {
			return( (InterNetBuffTopDomainByNameIdxKey)key );
		}
		else {
			InterNetBuffTopDomainByNameIdxKey mapped = new InterNetBuffTopDomainByNameIdxKey();
			mapped.setRequiredTldId( key.getRequiredTldId() );
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

	@Override
	public IInterNetTopDomain newRec() {
		IInterNetTopDomain rec =
			new InterNetBuffTopDomain();
		return( rec );
	}

	public InterNetBuffTopDomain ensureRec(IInterNetTopDomain rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof InterNetBuffTopDomain) {
			return ((InterNetBuffTopDomain)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IInterNetTopDomain.CLASS_CODE: {
					InterNetBuffTopDomain mapped = new InterNetBuffTopDomain();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of InterNetTopDomain",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of InterNetTopDomain");
			}
		}
	}

	@Override
	public IInterNetTopDomainH newHRec() {
		IInterNetTopDomainH hrec =
			new InterNetBuffTopDomainH();
		return( hrec );
	}

	public InterNetBuffTopDomainH ensureHRec(IInterNetTopDomainH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof InterNetBuffTopDomainH) {
			return ((InterNetBuffTopDomainH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IInterNetTopDomain.CLASS_CODE: {
					InterNetBuffTopDomainH mapped = new InterNetBuffTopDomainH();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of InterNetTopDomain",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of InterNetTopDomain");
			}
		}
	}
}
