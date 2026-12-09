
// Description: Java 25 Factory service implementation for SubProject JPA objects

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

package server.markhome.giai.v1_1.internet.internet.jpa;

import java.lang.reflect.*;
import java.net.*;
import java.rmi.*;
import java.sql.*;
import java.text.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.giai.v1_1.secure.secure.*;
import server.markhome.giai.v1_1.internet.internet.*;
import server.markhome.giai.v1_1.internet.internet.*;
import server.markhome.giai.v1_1.secure.secure.jpa.*;
import server.markhome.giai.v1_1.internet.internet.jpa.*;

/*
 *	Java 25 Factory service implementation for SubProject JPA objects.
 */
public class InterNetJpaSubProjectFactoryService
    implements IInterNetSubProjectFactory
{
    public MovMemSysJpaSubProjectFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
    public IInterNetSubProjectHPKey newHPKey() {
        IInterNetSubProjectHPKey hpkey = new InterNetJpaSubProjectHPKey();
        return( hpkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaSubProjectHPKey ensureHPKey(IInterNetSubProjectHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof InterNetJpaSubProjectHPKey) {
			return( (InterNetJpaSubProjectHPKey)key );
		}
		else {
			InterNetJpaSubProjectHPKey mapped = new InterNetJpaSubProjectHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredId( key.getRequiredId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
    public IInterNetSubProjectByTenantIdxKey newByTenantIdxKey() {
		IInterNetSubProjectByTenantIdxKey key = new InterNetJpaSubProjectByTenantIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaSubProjectByTenantIdxKey ensureByTenantIdxKey(IInterNetSubProjectByTenantIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof InterNetJpaSubProjectByTenantIdxKey) {
			return( (InterNetJpaSubProjectByTenantIdxKey)key );
		}
		else {
			InterNetJpaSubProjectByTenantIdxKey mapped = new InterNetJpaSubProjectByTenantIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
    public IInterNetSubProjectByTopProjectIdxKey newByTopProjectIdxKey() {
		IInterNetSubProjectByTopProjectIdxKey key = new InterNetJpaSubProjectByTopProjectIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaSubProjectByTopProjectIdxKey ensureByTopProjectIdxKey(IInterNetSubProjectByTopProjectIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof InterNetJpaSubProjectByTopProjectIdxKey) {
			return( (InterNetJpaSubProjectByTopProjectIdxKey)key );
		}
		else {
			InterNetJpaSubProjectByTopProjectIdxKey mapped = new InterNetJpaSubProjectByTopProjectIdxKey();
			mapped.setRequiredTopProjectId( key.getRequiredTopProjectId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
    public IInterNetSubProjectByNameIdxKey newByNameIdxKey() {
		IInterNetSubProjectByNameIdxKey key = new InterNetJpaSubProjectByNameIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaSubProjectByNameIdxKey ensureByNameIdxKey(IInterNetSubProjectByNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof InterNetJpaSubProjectByNameIdxKey) {
			return( (InterNetJpaSubProjectByNameIdxKey)key );
		}
		else {
			InterNetJpaSubProjectByNameIdxKey mapped = new InterNetJpaSubProjectByNameIdxKey();
			mapped.setRequiredTopProjectId( key.getRequiredTopProjectId() );
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
    public IInterNetSubProject newRec() {
        IInterNetSubProject rec = new InterNetJpaSubProject();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaSubProject ensureRec(IInterNetSubProject rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof InterNetJpaSubProject) {
			return( (InterNetJpaSubProject)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IInterNetSubProject.CLASS_CODE: {
					InterNetJpaSubProject mapped = new InterNetJpaSubProject();
					mapped.set(rec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of InterNetSubProject",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of InterNetSubProject");
			}
		}
	}

    @Override
    public IInterNetSubProjectH newHRec() {
        IInterNetSubProjectH hrec = new InterNetJpaSubProjectH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaSubProjectH ensureHRec(IInterNetSubProjectH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof InterNetJpaSubProjectH) {
			return( (InterNetJpaSubProjectH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IInterNetSubProject.CLASS_CODE: {
					InterNetJpaSubProjectH mapped = new InterNetJpaSubProjectH();
					mapped.set(hrec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of InterNetSubProject",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of InterNetSubProject");
			}
		}
	}
}
