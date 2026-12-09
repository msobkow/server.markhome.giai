
// Description: Java 25 Factory service implementation for ISOCtry JPA objects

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
 *	Java 25 Factory service implementation for ISOCtry JPA objects.
 */
public class SecureJpaISOCtryFactoryService
    implements ISecureISOCtryFactory
{
    public MovMemSysJpaISOCtryFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
    public ISecureISOCtryHPKey newHPKey() {
        ISecureISOCtryHPKey hpkey = new SecureJpaISOCtryHPKey();
        return( hpkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaISOCtryHPKey ensureHPKey(ISecureISOCtryHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof SecureJpaISOCtryHPKey) {
			return( (SecureJpaISOCtryHPKey)key );
		}
		else {
			SecureJpaISOCtryHPKey mapped = new SecureJpaISOCtryHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredISOCtryId( key.getRequiredISOCtryId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
    public ISecureISOCtryByISOCodeIdxKey newByISOCodeIdxKey() {
		ISecureISOCtryByISOCodeIdxKey key = new SecureJpaISOCtryByISOCodeIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaISOCtryByISOCodeIdxKey ensureByISOCodeIdxKey(ISecureISOCtryByISOCodeIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureJpaISOCtryByISOCodeIdxKey) {
			return( (SecureJpaISOCtryByISOCodeIdxKey)key );
		}
		else {
			SecureJpaISOCtryByISOCodeIdxKey mapped = new SecureJpaISOCtryByISOCodeIdxKey();
			mapped.setRequiredISOCode( key.getRequiredISOCode() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
    public ISecureISOCtryByNameIdxKey newByNameIdxKey() {
		ISecureISOCtryByNameIdxKey key = new SecureJpaISOCtryByNameIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaISOCtryByNameIdxKey ensureByNameIdxKey(ISecureISOCtryByNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureJpaISOCtryByNameIdxKey) {
			return( (SecureJpaISOCtryByNameIdxKey)key );
		}
		else {
			SecureJpaISOCtryByNameIdxKey mapped = new SecureJpaISOCtryByNameIdxKey();
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
    public ISecureISOCtry newRec() {
        ISecureISOCtry rec = new SecureJpaISOCtry();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaISOCtry ensureRec(ISecureISOCtry rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof SecureJpaISOCtry) {
			return( (SecureJpaISOCtry)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case ISecureISOCtry.CLASS_CODE: {
					SecureJpaISOCtry mapped = new SecureJpaISOCtry();
					mapped.set(rec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of SecureISOCtry",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of SecureISOCtry");
			}
		}
	}

    @Override
    public ISecureISOCtryH newHRec() {
        ISecureISOCtryH hrec = new SecureJpaISOCtryH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaISOCtryH ensureHRec(ISecureISOCtryH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof SecureJpaISOCtryH) {
			return( (SecureJpaISOCtryH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case ISecureISOCtry.CLASS_CODE: {
					SecureJpaISOCtryH mapped = new SecureJpaISOCtryH();
					mapped.set(hrec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of SecureISOCtry",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of SecureISOCtry");
			}
		}
	}
}
