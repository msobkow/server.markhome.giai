
// Description: Java 25 Factory service implementation for SecTentGrp JPA objects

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
 *	Java 25 Factory service implementation for SecTentGrp JPA objects.
 */
public class SecureJpaSecTentGrpFactoryService
    implements ISecureSecTentGrpFactory
{
    public MovMemSysJpaSecTentGrpFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
    public ISecureSecTentGrpHPKey newHPKey() {
        ISecureSecTentGrpHPKey hpkey = new SecureJpaSecTentGrpHPKey();
        return( hpkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecTentGrpHPKey ensureHPKey(ISecureSecTentGrpHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof SecureJpaSecTentGrpHPKey) {
			return( (SecureJpaSecTentGrpHPKey)key );
		}
		else {
			SecureJpaSecTentGrpHPKey mapped = new SecureJpaSecTentGrpHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredSecTentGrpId( key.getRequiredSecTentGrpId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
    public ISecureSecTentGrpByTenantIdxKey newByTenantIdxKey() {
		ISecureSecTentGrpByTenantIdxKey key = new SecureJpaSecTentGrpByTenantIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecTentGrpByTenantIdxKey ensureByTenantIdxKey(ISecureSecTentGrpByTenantIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureJpaSecTentGrpByTenantIdxKey) {
			return( (SecureJpaSecTentGrpByTenantIdxKey)key );
		}
		else {
			SecureJpaSecTentGrpByTenantIdxKey mapped = new SecureJpaSecTentGrpByTenantIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
    public ISecureSecTentGrpByNameIdxKey newByNameIdxKey() {
		ISecureSecTentGrpByNameIdxKey key = new SecureJpaSecTentGrpByNameIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecTentGrpByNameIdxKey ensureByNameIdxKey(ISecureSecTentGrpByNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureJpaSecTentGrpByNameIdxKey) {
			return( (SecureJpaSecTentGrpByNameIdxKey)key );
		}
		else {
			SecureJpaSecTentGrpByNameIdxKey mapped = new SecureJpaSecTentGrpByNameIdxKey();
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
    public ISecureSecTentGrpByUNameIdxKey newByUNameIdxKey() {
		ISecureSecTentGrpByUNameIdxKey key = new SecureJpaSecTentGrpByUNameIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecTentGrpByUNameIdxKey ensureByUNameIdxKey(ISecureSecTentGrpByUNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureJpaSecTentGrpByUNameIdxKey) {
			return( (SecureJpaSecTentGrpByUNameIdxKey)key );
		}
		else {
			SecureJpaSecTentGrpByUNameIdxKey mapped = new SecureJpaSecTentGrpByUNameIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
    public ISecureSecTentGrp newRec() {
        ISecureSecTentGrp rec = new SecureJpaSecTentGrp();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecTentGrp ensureRec(ISecureSecTentGrp rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof SecureJpaSecTentGrp) {
			return( (SecureJpaSecTentGrp)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case ISecureSecTentGrp.CLASS_CODE: {
					SecureJpaSecTentGrp mapped = new SecureJpaSecTentGrp();
					mapped.set(rec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of SecureSecTentGrp",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of SecureSecTentGrp");
			}
		}
	}

    @Override
    public ISecureSecTentGrpH newHRec() {
        ISecureSecTentGrpH hrec = new SecureJpaSecTentGrpH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecTentGrpH ensureHRec(ISecureSecTentGrpH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof SecureJpaSecTentGrpH) {
			return( (SecureJpaSecTentGrpH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case ISecureSecTentGrp.CLASS_CODE: {
					SecureJpaSecTentGrpH mapped = new SecureJpaSecTentGrpH();
					mapped.set(hrec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of SecureSecTentGrp",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of SecureSecTentGrp");
			}
		}
	}
}
