
// Description: Java 25 Factory service implementation for Cluster JPA objects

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
 *	Java 25 Factory service implementation for Cluster JPA objects.
 */
public class SecureJpaClusterFactoryService
    implements ISecureClusterFactory
{
    public MovMemSysJpaClusterFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
    public ISecureClusterHPKey newHPKey() {
        ISecureClusterHPKey hpkey = new SecureJpaClusterHPKey();
        return( hpkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaClusterHPKey ensureHPKey(ISecureClusterHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof SecureJpaClusterHPKey) {
			return( (SecureJpaClusterHPKey)key );
		}
		else {
			SecureJpaClusterHPKey mapped = new SecureJpaClusterHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredId( key.getRequiredId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
    public ISecureClusterByUDomNameIdxKey newByUDomNameIdxKey() {
		ISecureClusterByUDomNameIdxKey key = new SecureJpaClusterByUDomNameIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaClusterByUDomNameIdxKey ensureByUDomNameIdxKey(ISecureClusterByUDomNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureJpaClusterByUDomNameIdxKey) {
			return( (SecureJpaClusterByUDomNameIdxKey)key );
		}
		else {
			SecureJpaClusterByUDomNameIdxKey mapped = new SecureJpaClusterByUDomNameIdxKey();
			mapped.setRequiredFullDomName( key.getRequiredFullDomName() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
    public ISecureClusterByUDescrIdxKey newByUDescrIdxKey() {
		ISecureClusterByUDescrIdxKey key = new SecureJpaClusterByUDescrIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaClusterByUDescrIdxKey ensureByUDescrIdxKey(ISecureClusterByUDescrIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureJpaClusterByUDescrIdxKey) {
			return( (SecureJpaClusterByUDescrIdxKey)key );
		}
		else {
			SecureJpaClusterByUDescrIdxKey mapped = new SecureJpaClusterByUDescrIdxKey();
			mapped.setRequiredDescription( key.getRequiredDescription() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
    public ISecureCluster newRec() {
        ISecureCluster rec = new SecureJpaCluster();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaCluster ensureRec(ISecureCluster rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof SecureJpaCluster) {
			return( (SecureJpaCluster)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case ISecureCluster.CLASS_CODE: {
					SecureJpaCluster mapped = new SecureJpaCluster();
					mapped.set(rec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of SecureCluster",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of SecureCluster");
			}
		}
	}

    @Override
    public ISecureClusterH newHRec() {
        ISecureClusterH hrec = new SecureJpaClusterH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaClusterH ensureHRec(ISecureClusterH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof SecureJpaClusterH) {
			return( (SecureJpaClusterH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case ISecureCluster.CLASS_CODE: {
					SecureJpaClusterH mapped = new SecureJpaClusterH();
					mapped.set(hrec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of SecureCluster",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of SecureCluster");
			}
		}
	}
}
