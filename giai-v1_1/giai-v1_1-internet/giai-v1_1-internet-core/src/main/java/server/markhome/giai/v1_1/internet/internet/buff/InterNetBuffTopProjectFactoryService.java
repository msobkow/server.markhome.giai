
// Description: Java 25 Factory service implementation for TopProject buffers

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
 *	Java 25 Factory service implementation for TopProject buffers.
 */
@Service("internet11BuffTopProjectFactoryService")
public class InterNetBuffTopProjectFactoryService
	implements IInterNetTopProjectFactory
{
	public MovMemSysBuffTopProjectFactoryService() {
	}

	@Override
	public IInterNetTopProjectHPKey newHPKey() {
		IInterNetTopProjectHPKey hpkey =
			new InterNetBuffTopProjectHPKey();
		return( hpkey );
	}

	public InterNetBuffTopProjectHPKey ensureHPKey(IInterNetTopProjectHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof InterNetBuffTopProjectHPKey) {
			return( (InterNetBuffTopProjectHPKey)key );
		}
		else {
			InterNetBuffTopProjectHPKey mapped = new InterNetBuffTopProjectHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredId( key.getRequiredId() );
			return( mapped );
		}
	}

	@Override
	public IInterNetTopProjectByTenantIdxKey newByTenantIdxKey() {
		IInterNetTopProjectByTenantIdxKey key =
			new InterNetBuffTopProjectByTenantIdxKey();
		return( key );
	}

	public InterNetBuffTopProjectByTenantIdxKey ensureByTenantIdxKey(IInterNetTopProjectByTenantIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof InterNetBuffTopProjectByTenantIdxKey) {
			return( (InterNetBuffTopProjectByTenantIdxKey)key );
		}
		else {
			InterNetBuffTopProjectByTenantIdxKey mapped = new InterNetBuffTopProjectByTenantIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			return( mapped );
		}
	}

	@Override
	public IInterNetTopProjectByTopDomainIdxKey newByTopDomainIdxKey() {
		IInterNetTopProjectByTopDomainIdxKey key =
			new InterNetBuffTopProjectByTopDomainIdxKey();
		return( key );
	}

	public InterNetBuffTopProjectByTopDomainIdxKey ensureByTopDomainIdxKey(IInterNetTopProjectByTopDomainIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof InterNetBuffTopProjectByTopDomainIdxKey) {
			return( (InterNetBuffTopProjectByTopDomainIdxKey)key );
		}
		else {
			InterNetBuffTopProjectByTopDomainIdxKey mapped = new InterNetBuffTopProjectByTopDomainIdxKey();
			mapped.setRequiredTopDomainId( key.getRequiredTopDomainId() );
			return( mapped );
		}
	}

	@Override
	public IInterNetTopProjectByNameIdxKey newByNameIdxKey() {
		IInterNetTopProjectByNameIdxKey key =
			new InterNetBuffTopProjectByNameIdxKey();
		return( key );
	}

	public InterNetBuffTopProjectByNameIdxKey ensureByNameIdxKey(IInterNetTopProjectByNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof InterNetBuffTopProjectByNameIdxKey) {
			return( (InterNetBuffTopProjectByNameIdxKey)key );
		}
		else {
			InterNetBuffTopProjectByNameIdxKey mapped = new InterNetBuffTopProjectByNameIdxKey();
			mapped.setRequiredTopDomainId( key.getRequiredTopDomainId() );
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

	@Override
	public IInterNetTopProject newRec() {
		IInterNetTopProject rec =
			new InterNetBuffTopProject();
		return( rec );
	}

	public InterNetBuffTopProject ensureRec(IInterNetTopProject rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof InterNetBuffTopProject) {
			return ((InterNetBuffTopProject)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IInterNetTopProject.CLASS_CODE: {
					InterNetBuffTopProject mapped = new InterNetBuffTopProject();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of InterNetTopProject",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of InterNetTopProject");
			}
		}
	}

	@Override
	public IInterNetTopProjectH newHRec() {
		IInterNetTopProjectH hrec =
			new InterNetBuffTopProjectH();
		return( hrec );
	}

	public InterNetBuffTopProjectH ensureHRec(IInterNetTopProjectH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof InterNetBuffTopProjectH) {
			return ((InterNetBuffTopProjectH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IInterNetTopProject.CLASS_CODE: {
					InterNetBuffTopProjectH mapped = new InterNetBuffTopProjectH();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of InterNetTopProject",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of InterNetTopProject");
			}
		}
	}
}
