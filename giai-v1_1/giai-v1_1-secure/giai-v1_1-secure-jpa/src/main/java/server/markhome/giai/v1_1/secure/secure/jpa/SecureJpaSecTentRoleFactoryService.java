
// Description: Java 25 Factory service implementation for SecTentRole JPA objects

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

package server.markhome.giai.v1_1.secure.secure.jpa;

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
import server.markhome.giai.v1_1.secure.secure.*;
import server.markhome.giai.v1_1.secure.secure.jpa.*;
import server.markhome.giai.v1_1.internet.internet.jpa.*;

/*
 *	Java 25 Factory service implementation for SecTentRole JPA objects.
 */
public class SecureJpaSecTentRoleFactoryService
    implements ISecureSecTentRoleFactory
{
    public MovMemSysJpaSecTentRoleFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
    public ISecureSecTentRoleHPKey newHPKey() {
        ISecureSecTentRoleHPKey hpkey = new SecureJpaSecTentRoleHPKey();
        return( hpkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecTentRoleHPKey ensureHPKey(ISecureSecTentRoleHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof SecureJpaSecTentRoleHPKey) {
			return( (SecureJpaSecTentRoleHPKey)key );
		}
		else {
			SecureJpaSecTentRoleHPKey mapped = new SecureJpaSecTentRoleHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredSecTentRoleId( key.getRequiredSecTentRoleId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
    public ISecureSecTentRoleByTenantIdxKey newByTenantIdxKey() {
		ISecureSecTentRoleByTenantIdxKey key = new SecureJpaSecTentRoleByTenantIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecTentRoleByTenantIdxKey ensureByTenantIdxKey(ISecureSecTentRoleByTenantIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureJpaSecTentRoleByTenantIdxKey) {
			return( (SecureJpaSecTentRoleByTenantIdxKey)key );
		}
		else {
			SecureJpaSecTentRoleByTenantIdxKey mapped = new SecureJpaSecTentRoleByTenantIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
    public ISecureSecTentRoleByNameIdxKey newByNameIdxKey() {
		ISecureSecTentRoleByNameIdxKey key = new SecureJpaSecTentRoleByNameIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecTentRoleByNameIdxKey ensureByNameIdxKey(ISecureSecTentRoleByNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureJpaSecTentRoleByNameIdxKey) {
			return( (SecureJpaSecTentRoleByNameIdxKey)key );
		}
		else {
			SecureJpaSecTentRoleByNameIdxKey mapped = new SecureJpaSecTentRoleByNameIdxKey();
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
    public ISecureSecTentRoleByUNameIdxKey newByUNameIdxKey() {
		ISecureSecTentRoleByUNameIdxKey key = new SecureJpaSecTentRoleByUNameIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecTentRoleByUNameIdxKey ensureByUNameIdxKey(ISecureSecTentRoleByUNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureJpaSecTentRoleByUNameIdxKey) {
			return( (SecureJpaSecTentRoleByUNameIdxKey)key );
		}
		else {
			SecureJpaSecTentRoleByUNameIdxKey mapped = new SecureJpaSecTentRoleByUNameIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
    public ISecureSecTentRole newRec() {
        ISecureSecTentRole rec = new SecureJpaSecTentRole();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecTentRole ensureRec(ISecureSecTentRole rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof SecureJpaSecTentRole) {
			return( (SecureJpaSecTentRole)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case ISecureSecTentRole.CLASS_CODE: {
					SecureJpaSecTentRole mapped = new SecureJpaSecTentRole();
					mapped.set(rec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of SecureSecTentRole",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of SecureSecTentRole");
			}
		}
	}

    @Override
    public ISecureSecTentRoleH newHRec() {
        ISecureSecTentRoleH hrec = new SecureJpaSecTentRoleH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecTentRoleH ensureHRec(ISecureSecTentRoleH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof SecureJpaSecTentRoleH) {
			return( (SecureJpaSecTentRoleH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case ISecureSecTentRole.CLASS_CODE: {
					SecureJpaSecTentRoleH mapped = new SecureJpaSecTentRoleH();
					mapped.set(hrec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of SecureSecTentRole",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of SecureSecTentRole");
			}
		}
	}
}
