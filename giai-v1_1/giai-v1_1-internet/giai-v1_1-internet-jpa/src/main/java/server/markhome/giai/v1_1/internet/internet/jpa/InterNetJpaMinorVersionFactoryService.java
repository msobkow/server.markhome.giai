
// Description: Java 25 Factory service implementation for MinorVersion JPA objects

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
 *	Java 25 Factory service implementation for MinorVersion JPA objects.
 */
public class InterNetJpaMinorVersionFactoryService
    implements IInterNetMinorVersionFactory
{
    public MovMemSysJpaMinorVersionFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
    public IInterNetMinorVersionHPKey newHPKey() {
        IInterNetMinorVersionHPKey hpkey = new InterNetJpaMinorVersionHPKey();
        return( hpkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaMinorVersionHPKey ensureHPKey(IInterNetMinorVersionHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof InterNetJpaMinorVersionHPKey) {
			return( (InterNetJpaMinorVersionHPKey)key );
		}
		else {
			InterNetJpaMinorVersionHPKey mapped = new InterNetJpaMinorVersionHPKey();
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
    public IInterNetMinorVersionByTenantIdxKey newByTenantIdxKey() {
		IInterNetMinorVersionByTenantIdxKey key = new InterNetJpaMinorVersionByTenantIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaMinorVersionByTenantIdxKey ensureByTenantIdxKey(IInterNetMinorVersionByTenantIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof InterNetJpaMinorVersionByTenantIdxKey) {
			return( (InterNetJpaMinorVersionByTenantIdxKey)key );
		}
		else {
			InterNetJpaMinorVersionByTenantIdxKey mapped = new InterNetJpaMinorVersionByTenantIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
    public IInterNetMinorVersionByMajorVerIdxKey newByMajorVerIdxKey() {
		IInterNetMinorVersionByMajorVerIdxKey key = new InterNetJpaMinorVersionByMajorVerIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaMinorVersionByMajorVerIdxKey ensureByMajorVerIdxKey(IInterNetMinorVersionByMajorVerIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof InterNetJpaMinorVersionByMajorVerIdxKey) {
			return( (InterNetJpaMinorVersionByMajorVerIdxKey)key );
		}
		else {
			InterNetJpaMinorVersionByMajorVerIdxKey mapped = new InterNetJpaMinorVersionByMajorVerIdxKey();
			mapped.setRequiredMajorVersionId( key.getRequiredMajorVersionId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
    public IInterNetMinorVersionByNameIdxKey newByNameIdxKey() {
		IInterNetMinorVersionByNameIdxKey key = new InterNetJpaMinorVersionByNameIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaMinorVersionByNameIdxKey ensureByNameIdxKey(IInterNetMinorVersionByNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof InterNetJpaMinorVersionByNameIdxKey) {
			return( (InterNetJpaMinorVersionByNameIdxKey)key );
		}
		else {
			InterNetJpaMinorVersionByNameIdxKey mapped = new InterNetJpaMinorVersionByNameIdxKey();
			mapped.setRequiredMajorVersionId( key.getRequiredMajorVersionId() );
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
    public IInterNetMinorVersion newRec() {
        IInterNetMinorVersion rec = new InterNetJpaMinorVersion();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaMinorVersion ensureRec(IInterNetMinorVersion rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof InterNetJpaMinorVersion) {
			return( (InterNetJpaMinorVersion)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IInterNetMinorVersion.CLASS_CODE: {
					InterNetJpaMinorVersion mapped = new InterNetJpaMinorVersion();
					mapped.set(rec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of InterNetMinorVersion",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of InterNetMinorVersion");
			}
		}
	}

    @Override
    public IInterNetMinorVersionH newHRec() {
        IInterNetMinorVersionH hrec = new InterNetJpaMinorVersionH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "internet11TransactionManager")
	public InterNetJpaMinorVersionH ensureHRec(IInterNetMinorVersionH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof InterNetJpaMinorVersionH) {
			return( (InterNetJpaMinorVersionH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IInterNetMinorVersion.CLASS_CODE: {
					InterNetJpaMinorVersionH mapped = new InterNetJpaMinorVersionH();
					mapped.set(hrec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of InterNetMinorVersion",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of InterNetMinorVersion");
			}
		}
	}
}
