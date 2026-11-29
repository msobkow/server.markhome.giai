
// Description: Java 25 Factory service implementation for SecGroupForm JPA objects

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
 *	Java 25 Factory service implementation for SecGroupForm JPA objects.
 */
public class GiKbJpaSecGroupFormFactoryService
    implements IGiKbSecGroupFormFactory
{
    public GiKbJpaSecGroupFormFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecGroupFormPKey newPKey() {
        IGiKbSecGroupFormPKey pkey = new GiKbJpaSecGroupFormPKey();
        return( pkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGroupFormPKey ensurePKey(IGiKbSecGroupFormPKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaSecGroupFormPKey) {
			return( (GiKbJpaSecGroupFormPKey)key );
		}
		else {
			GiKbJpaSecGroupFormPKey mapped = new GiKbJpaSecGroupFormPKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredSecGroupFormId( key.getRequiredSecGroupFormId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecGroupFormHPKey newHPKey() {
        IGiKbSecGroupFormHPKey hpkey = new GiKbJpaSecGroupFormHPKey();
        return( hpkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGroupFormHPKey ensureHPKey(IGiKbSecGroupFormHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof GiKbJpaSecGroupFormHPKey) {
			return( (GiKbJpaSecGroupFormHPKey)key );
		}
		else {
			GiKbJpaSecGroupFormHPKey mapped = new GiKbJpaSecGroupFormHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredSecGroupFormId( key.getRequiredSecGroupFormId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecGroupFormByClusterIdxKey newByClusterIdxKey() {
		IGiKbSecGroupFormByClusterIdxKey key = new GiKbJpaSecGroupFormByClusterIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGroupFormByClusterIdxKey ensureByClusterIdxKey(IGiKbSecGroupFormByClusterIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaSecGroupFormByClusterIdxKey) {
			return( (GiKbJpaSecGroupFormByClusterIdxKey)key );
		}
		else {
			GiKbJpaSecGroupFormByClusterIdxKey mapped = new GiKbJpaSecGroupFormByClusterIdxKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecGroupFormByGroupIdxKey newByGroupIdxKey() {
		IGiKbSecGroupFormByGroupIdxKey key = new GiKbJpaSecGroupFormByGroupIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGroupFormByGroupIdxKey ensureByGroupIdxKey(IGiKbSecGroupFormByGroupIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaSecGroupFormByGroupIdxKey) {
			return( (GiKbJpaSecGroupFormByGroupIdxKey)key );
		}
		else {
			GiKbJpaSecGroupFormByGroupIdxKey mapped = new GiKbJpaSecGroupFormByGroupIdxKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredSecGroupId( key.getRequiredSecGroupId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecGroupFormByAppIdxKey newByAppIdxKey() {
		IGiKbSecGroupFormByAppIdxKey key = new GiKbJpaSecGroupFormByAppIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGroupFormByAppIdxKey ensureByAppIdxKey(IGiKbSecGroupFormByAppIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaSecGroupFormByAppIdxKey) {
			return( (GiKbJpaSecGroupFormByAppIdxKey)key );
		}
		else {
			GiKbJpaSecGroupFormByAppIdxKey mapped = new GiKbJpaSecGroupFormByAppIdxKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredSecAppId( key.getRequiredSecAppId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecGroupFormByFormIdxKey newByFormIdxKey() {
		IGiKbSecGroupFormByFormIdxKey key = new GiKbJpaSecGroupFormByFormIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGroupFormByFormIdxKey ensureByFormIdxKey(IGiKbSecGroupFormByFormIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaSecGroupFormByFormIdxKey) {
			return( (GiKbJpaSecGroupFormByFormIdxKey)key );
		}
		else {
			GiKbJpaSecGroupFormByFormIdxKey mapped = new GiKbJpaSecGroupFormByFormIdxKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredSecFormId( key.getRequiredSecFormId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecGroupFormByUFormIdxKey newByUFormIdxKey() {
		IGiKbSecGroupFormByUFormIdxKey key = new GiKbJpaSecGroupFormByUFormIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGroupFormByUFormIdxKey ensureByUFormIdxKey(IGiKbSecGroupFormByUFormIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaSecGroupFormByUFormIdxKey) {
			return( (GiKbJpaSecGroupFormByUFormIdxKey)key );
		}
		else {
			GiKbJpaSecGroupFormByUFormIdxKey mapped = new GiKbJpaSecGroupFormByUFormIdxKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredSecGroupId( key.getRequiredSecGroupId() );
			mapped.setRequiredSecFormId( key.getRequiredSecFormId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbSecGroupForm newRec() {
        IGiKbSecGroupForm rec = new GiKbJpaSecGroupForm();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGroupForm ensureRec(IGiKbSecGroupForm rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof GiKbJpaSecGroupForm) {
			return( (GiKbJpaSecGroupForm)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IGiKbSecGroupForm.CLASS_CODE: {
					GiKbJpaSecGroupForm mapped = new GiKbJpaSecGroupForm();
					mapped.set(rec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbSecGroupForm",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbSecGroupForm");
			}
		}
	}

    @Override
    public IGiKbSecGroupFormH newHRec() {
        IGiKbSecGroupFormH hrec = new GiKbJpaSecGroupFormH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGroupFormH ensureHRec(IGiKbSecGroupFormH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof GiKbJpaSecGroupFormH) {
			return( (GiKbJpaSecGroupFormH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IGiKbSecGroupForm.CLASS_CODE: {
					GiKbJpaSecGroupFormH mapped = new GiKbJpaSecGroupFormH();
					mapped.set(hrec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbSecGroupForm",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbSecGroupForm");
			}
		}
	}
}
