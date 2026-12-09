
// Description: Java 25 Factory service implementation for SecSysRoleMemb JPA objects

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
 *	Java 25 Factory service implementation for SecSysRoleMemb JPA objects.
 */
public class SecureJpaSecSysRoleMembFactoryService
    implements ISecureSecSysRoleMembFactory
{
    public MovMemSysJpaSecSysRoleMembFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
    public ISecureSecSysRoleMembPKey newPKey() {
        ISecureSecSysRoleMembPKey pkey = new SecureJpaSecSysRoleMembPKey();
        return( pkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecSysRoleMembPKey ensurePKey(ISecureSecSysRoleMembPKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureJpaSecSysRoleMembPKey) {
			return( (SecureJpaSecSysRoleMembPKey)key );
		}
		else {
			SecureJpaSecSysRoleMembPKey mapped = new SecureJpaSecSysRoleMembPKey();
			mapped.setRequiredSecSysRoleId( key.getRequiredSecSysRoleId() );
			mapped.setRequiredLoginId( key.getRequiredLoginId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
    public ISecureSecSysRoleMembHPKey newHPKey() {
        ISecureSecSysRoleMembHPKey hpkey = new SecureJpaSecSysRoleMembHPKey();
        return( hpkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecSysRoleMembHPKey ensureHPKey(ISecureSecSysRoleMembHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof SecureJpaSecSysRoleMembHPKey) {
			return( (SecureJpaSecSysRoleMembHPKey)key );
		}
		else {
			SecureJpaSecSysRoleMembHPKey mapped = new SecureJpaSecSysRoleMembHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredSecSysRoleId( key.getRequiredSecSysRoleId() );
			mapped.setRequiredLoginId( key.getRequiredLoginId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
    public ISecureSecSysRoleMembBySysRoleIdxKey newBySysRoleIdxKey() {
		ISecureSecSysRoleMembBySysRoleIdxKey key = new SecureJpaSecSysRoleMembBySysRoleIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecSysRoleMembBySysRoleIdxKey ensureBySysRoleIdxKey(ISecureSecSysRoleMembBySysRoleIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureJpaSecSysRoleMembBySysRoleIdxKey) {
			return( (SecureJpaSecSysRoleMembBySysRoleIdxKey)key );
		}
		else {
			SecureJpaSecSysRoleMembBySysRoleIdxKey mapped = new SecureJpaSecSysRoleMembBySysRoleIdxKey();
			mapped.setRequiredSecSysRoleId( key.getRequiredSecSysRoleId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
    public ISecureSecSysRoleMembByLoginIdxKey newByLoginIdxKey() {
		ISecureSecSysRoleMembByLoginIdxKey key = new SecureJpaSecSysRoleMembByLoginIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecSysRoleMembByLoginIdxKey ensureByLoginIdxKey(ISecureSecSysRoleMembByLoginIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureJpaSecSysRoleMembByLoginIdxKey) {
			return( (SecureJpaSecSysRoleMembByLoginIdxKey)key );
		}
		else {
			SecureJpaSecSysRoleMembByLoginIdxKey mapped = new SecureJpaSecSysRoleMembByLoginIdxKey();
			mapped.setRequiredLoginId( key.getRequiredLoginId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
    public ISecureSecSysRoleMemb newRec() {
        ISecureSecSysRoleMemb rec = new SecureJpaSecSysRoleMemb();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecSysRoleMemb ensureRec(ISecureSecSysRoleMemb rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof SecureJpaSecSysRoleMemb) {
			return( (SecureJpaSecSysRoleMemb)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case ISecureSecSysRoleMemb.CLASS_CODE: {
					SecureJpaSecSysRoleMemb mapped = new SecureJpaSecSysRoleMemb();
					mapped.set(rec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of SecureSecSysRoleMemb",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of SecureSecSysRoleMemb");
			}
		}
	}

    @Override
    public ISecureSecSysRoleMembH newHRec() {
        ISecureSecSysRoleMembH hrec = new SecureJpaSecSysRoleMembH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecSysRoleMembH ensureHRec(ISecureSecSysRoleMembH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof SecureJpaSecSysRoleMembH) {
			return( (SecureJpaSecSysRoleMembH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case ISecureSecSysRoleMemb.CLASS_CODE: {
					SecureJpaSecSysRoleMembH mapped = new SecureJpaSecSysRoleMembH();
					mapped.set(hrec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of SecureSecSysRoleMemb",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of SecureSecSysRoleMemb");
			}
		}
	}
}
