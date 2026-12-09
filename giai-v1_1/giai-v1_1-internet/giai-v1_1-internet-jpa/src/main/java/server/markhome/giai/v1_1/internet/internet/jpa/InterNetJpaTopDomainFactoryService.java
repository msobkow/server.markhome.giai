
// Description: Java 25 Factory service implementation for TopDomain JPA objects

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
 *	Java 25 Factory service implementation for TopDomain JPA objects.
 */
public class InterNetJpaTopDomainFactoryService
    implements IInterNetTopDomainFactory
{
    public MovMemSysJpaTopDomainFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
    public IInterNetTopDomainHPKey newHPKey() {
        IInterNetTopDomainHPKey hpkey = new InterNetJpaTopDomainHPKey();
        return( hpkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaTopDomainHPKey ensureHPKey(IInterNetTopDomainHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof InterNetJpaTopDomainHPKey) {
			return( (InterNetJpaTopDomainHPKey)key );
		}
		else {
			InterNetJpaTopDomainHPKey mapped = new InterNetJpaTopDomainHPKey();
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
    public IInterNetTopDomainByTenantIdxKey newByTenantIdxKey() {
		IInterNetTopDomainByTenantIdxKey key = new InterNetJpaTopDomainByTenantIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaTopDomainByTenantIdxKey ensureByTenantIdxKey(IInterNetTopDomainByTenantIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof InterNetJpaTopDomainByTenantIdxKey) {
			return( (InterNetJpaTopDomainByTenantIdxKey)key );
		}
		else {
			InterNetJpaTopDomainByTenantIdxKey mapped = new InterNetJpaTopDomainByTenantIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
    public IInterNetTopDomainByTldIdxKey newByTldIdxKey() {
		IInterNetTopDomainByTldIdxKey key = new InterNetJpaTopDomainByTldIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaTopDomainByTldIdxKey ensureByTldIdxKey(IInterNetTopDomainByTldIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof InterNetJpaTopDomainByTldIdxKey) {
			return( (InterNetJpaTopDomainByTldIdxKey)key );
		}
		else {
			InterNetJpaTopDomainByTldIdxKey mapped = new InterNetJpaTopDomainByTldIdxKey();
			mapped.setRequiredTldId( key.getRequiredTldId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
    public IInterNetTopDomainByNameIdxKey newByNameIdxKey() {
		IInterNetTopDomainByNameIdxKey key = new InterNetJpaTopDomainByNameIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaTopDomainByNameIdxKey ensureByNameIdxKey(IInterNetTopDomainByNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof InterNetJpaTopDomainByNameIdxKey) {
			return( (InterNetJpaTopDomainByNameIdxKey)key );
		}
		else {
			InterNetJpaTopDomainByNameIdxKey mapped = new InterNetJpaTopDomainByNameIdxKey();
			mapped.setRequiredTldId( key.getRequiredTldId() );
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
    public IInterNetTopDomain newRec() {
        IInterNetTopDomain rec = new InterNetJpaTopDomain();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaTopDomain ensureRec(IInterNetTopDomain rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof InterNetJpaTopDomain) {
			return( (InterNetJpaTopDomain)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IInterNetTopDomain.CLASS_CODE: {
					InterNetJpaTopDomain mapped = new InterNetJpaTopDomain();
					mapped.set(rec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of InterNetTopDomain",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of InterNetTopDomain");
			}
		}
	}

    @Override
    public IInterNetTopDomainH newHRec() {
        IInterNetTopDomainH hrec = new InterNetJpaTopDomainH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaTopDomainH ensureHRec(IInterNetTopDomainH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof InterNetJpaTopDomainH) {
			return( (InterNetJpaTopDomainH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IInterNetTopDomain.CLASS_CODE: {
					InterNetJpaTopDomainH mapped = new InterNetJpaTopDomainH();
					mapped.set(hrec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of InterNetTopDomain",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of InterNetTopDomain");
			}
		}
	}
}
