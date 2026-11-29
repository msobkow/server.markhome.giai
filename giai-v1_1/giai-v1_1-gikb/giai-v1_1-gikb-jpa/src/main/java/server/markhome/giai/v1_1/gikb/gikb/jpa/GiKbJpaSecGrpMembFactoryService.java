
// Description: Java 25 Factory service implementation for SecGrpMemb JPA objects

/*
 *	server.markhome.giai.GiKb
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	server.markhome.giai.gikb - Guided Intelligence Architecture Implementation v1.1.42 GiKB - Guided Intelligence Knowledge Base
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *	
 *	Licensed under the GNU General Public License, Version 3.0 or later with classpath exception, or under a Commercial License
 *	purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal
 *	requirements for your product and tool development plans, arrange payment using Canadian legal currency transfer facilities,
 *	and receive your customized Commercial License granting permission to extend and enhance the GNU GPL 3.0 or later licensed
 *	code base that comprises the Guided Intelligence Knowledge Base definition and implementation.
 *	
 *	In the event that you purchase a Commercial Development License, your License will be terminated if your organization distributes the application source
 *	code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or if you violate
 *	International or Canadian Legal Restrictions on Software Development and Deployment.
 *	
 *	In the event that you purchase a Commercial Distribution License, your License will be terminated if your oganization is rebranded, merged, or restructured.
 *	
 *	In the event that you purchase a Transferrable Commercial License, your License is only terminated if your organization develops or produces illegal software
 *	tools and technologies according to International Treaty Law, or Laws of the Country of Canada, in accordance with the legal restrictions on Canadian Application
 *	Source Code Development, Deployment, and Distribution.
 *	
 *	Any one of these Licenses comprises your organization's "License". You may not use these files nor derive variations of them except in compliance with the
 *	License or Commercial License applicable to the source code files in question.
 *	
 *	Samples of the Commercial License permission grants are available at the following URL.  You should also have received samples of the commercial licenses with
 *	this module of application code or configuration and driver data.
 *	
 *		https://msobkow.github.io/mark-stephen-sobkows-licenses/
 *		file:sample-giai-v1_1-ethical-development-license.txt
 *		file:sample-giai-v1_1-ethical-deployment-license.txt
 *		file:sample-giai-v1_1-ethical-distribution-license.txt
 *		file:sample-giai-v1_1-transferrable-ethical-license.txt
 *	
 *	but do not actually grant any permissions to your organization as they have not yet been negotiated for, paid for, or delivered to your organization; they are
 *	only examples of what permissions the Commercial Licenses grant.
 *	
 *	You may obtain a copy of the General Public License at:
 *	
 *		http://gnu.org/
 *	
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *	
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen Sobkow
 *	for a commercial license at mark.sobkow@gmail.com.
 *	
 *	SPDX-License-Identifier: GPL-3.0-or-later
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-development-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-deployment-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-distribution-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-transferrable-ethical-license
 */

package server.markhome.giai.v1_1.gikb.gikb.jpa;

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
import server.markhome.giai.v1_1.gikb.gikb.*;

/*
 *	Java 25 Factory service implementation for SecGrpMemb JPA objects.
 */
public class GiKbJpaSecGrpMembFactoryService
    implements IGiKbSecGrpMembFactory
{
    public GiKbJpaSecGrpMembFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecGrpMembPKey newPKey() {
        IGiKbSecGrpMembPKey pkey = new GiKbJpaSecGrpMembPKey();
        return( pkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGrpMembPKey ensurePKey(IGiKbSecGrpMembPKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaSecGrpMembPKey) {
			return( (GiKbJpaSecGrpMembPKey)key );
		}
		else {
			GiKbJpaSecGrpMembPKey mapped = new GiKbJpaSecGrpMembPKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredSecGrpMembId( key.getRequiredSecGrpMembId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecGrpMembHPKey newHPKey() {
        IGiKbSecGrpMembHPKey hpkey = new GiKbJpaSecGrpMembHPKey();
        return( hpkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGrpMembHPKey ensureHPKey(IGiKbSecGrpMembHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof GiKbJpaSecGrpMembHPKey) {
			return( (GiKbJpaSecGrpMembHPKey)key );
		}
		else {
			GiKbJpaSecGrpMembHPKey mapped = new GiKbJpaSecGrpMembHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredSecGrpMembId( key.getRequiredSecGrpMembId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecGrpMembByClusterIdxKey newByClusterIdxKey() {
		IGiKbSecGrpMembByClusterIdxKey key = new GiKbJpaSecGrpMembByClusterIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGrpMembByClusterIdxKey ensureByClusterIdxKey(IGiKbSecGrpMembByClusterIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaSecGrpMembByClusterIdxKey) {
			return( (GiKbJpaSecGrpMembByClusterIdxKey)key );
		}
		else {
			GiKbJpaSecGrpMembByClusterIdxKey mapped = new GiKbJpaSecGrpMembByClusterIdxKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecGrpMembByGroupIdxKey newByGroupIdxKey() {
		IGiKbSecGrpMembByGroupIdxKey key = new GiKbJpaSecGrpMembByGroupIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGrpMembByGroupIdxKey ensureByGroupIdxKey(IGiKbSecGrpMembByGroupIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaSecGrpMembByGroupIdxKey) {
			return( (GiKbJpaSecGrpMembByGroupIdxKey)key );
		}
		else {
			GiKbJpaSecGrpMembByGroupIdxKey mapped = new GiKbJpaSecGrpMembByGroupIdxKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredSecGroupId( key.getRequiredSecGroupId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecGrpMembByUserIdxKey newByUserIdxKey() {
		IGiKbSecGrpMembByUserIdxKey key = new GiKbJpaSecGrpMembByUserIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGrpMembByUserIdxKey ensureByUserIdxKey(IGiKbSecGrpMembByUserIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaSecGrpMembByUserIdxKey) {
			return( (GiKbJpaSecGrpMembByUserIdxKey)key );
		}
		else {
			GiKbJpaSecGrpMembByUserIdxKey mapped = new GiKbJpaSecGrpMembByUserIdxKey();
			mapped.setRequiredSecUserId( key.getRequiredSecUserId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecGrpMembByUUserIdxKey newByUUserIdxKey() {
		IGiKbSecGrpMembByUUserIdxKey key = new GiKbJpaSecGrpMembByUUserIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGrpMembByUUserIdxKey ensureByUUserIdxKey(IGiKbSecGrpMembByUUserIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaSecGrpMembByUUserIdxKey) {
			return( (GiKbJpaSecGrpMembByUUserIdxKey)key );
		}
		else {
			GiKbJpaSecGrpMembByUUserIdxKey mapped = new GiKbJpaSecGrpMembByUUserIdxKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredSecGroupId( key.getRequiredSecGroupId() );
			mapped.setRequiredSecUserId( key.getRequiredSecUserId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecGrpMemb newRec() {
        IGiKbSecGrpMemb rec = new GiKbJpaSecGrpMemb();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGrpMemb ensureRec(IGiKbSecGrpMemb rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof GiKbJpaSecGrpMemb) {
			return( (GiKbJpaSecGrpMemb)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IGiKbSecGrpMemb.CLASS_CODE: {
					GiKbJpaSecGrpMemb mapped = new GiKbJpaSecGrpMemb();
					mapped.set(rec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbSecGrpMemb",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbSecGrpMemb");
			}
		}
	}

    @Override
    public IGiKbSecGrpMembH newHRec() {
        IGiKbSecGrpMembH hrec = new GiKbJpaSecGrpMembH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGrpMembH ensureHRec(IGiKbSecGrpMembH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof GiKbJpaSecGrpMembH) {
			return( (GiKbJpaSecGrpMembH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IGiKbSecGrpMemb.CLASS_CODE: {
					GiKbJpaSecGrpMembH mapped = new GiKbJpaSecGrpMembH();
					mapped.set(hrec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbSecGrpMemb",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbSecGrpMemb");
			}
		}
	}
}
