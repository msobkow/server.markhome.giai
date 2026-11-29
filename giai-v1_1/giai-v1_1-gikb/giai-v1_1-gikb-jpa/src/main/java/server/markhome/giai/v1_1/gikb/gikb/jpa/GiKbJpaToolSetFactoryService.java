
// Description: Java 25 Factory service implementation for ToolSet JPA objects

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
 *	Java 25 Factory service implementation for ToolSet JPA objects.
 */
public class GiKbJpaToolSetFactoryService
    implements IGiKbToolSetFactory
{
    public GiKbJpaToolSetFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbToolSetHPKey newHPKey() {
        IGiKbToolSetHPKey hpkey = new GiKbJpaToolSetHPKey();
        return( hpkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaToolSetHPKey ensureHPKey(IGiKbToolSetHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof GiKbJpaToolSetHPKey) {
			return( (GiKbJpaToolSetHPKey)key );
		}
		else {
			GiKbJpaToolSetHPKey mapped = new GiKbJpaToolSetHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredId( key.getRequiredId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbToolSetByNameIdxKey newByNameIdxKey() {
		IGiKbToolSetByNameIdxKey key = new GiKbJpaToolSetByNameIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaToolSetByNameIdxKey ensureByNameIdxKey(IGiKbToolSetByNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaToolSetByNameIdxKey) {
			return( (GiKbJpaToolSetByNameIdxKey)key );
		}
		else {
			GiKbJpaToolSetByNameIdxKey mapped = new GiKbJpaToolSetByNameIdxKey();
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbToolSetByTool0IdxKey newByTool0IdxKey() {
		IGiKbToolSetByTool0IdxKey key = new GiKbJpaToolSetByTool0IdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaToolSetByTool0IdxKey ensureByTool0IdxKey(IGiKbToolSetByTool0IdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaToolSetByTool0IdxKey) {
			return( (GiKbJpaToolSetByTool0IdxKey)key );
		}
		else {
			GiKbJpaToolSetByTool0IdxKey mapped = new GiKbJpaToolSetByTool0IdxKey();
			mapped.setRequiredToolId0( key.getRequiredToolId0() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbToolSetByTool1IdxKey newByTool1IdxKey() {
		IGiKbToolSetByTool1IdxKey key = new GiKbJpaToolSetByTool1IdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaToolSetByTool1IdxKey ensureByTool1IdxKey(IGiKbToolSetByTool1IdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaToolSetByTool1IdxKey) {
			return( (GiKbJpaToolSetByTool1IdxKey)key );
		}
		else {
			GiKbJpaToolSetByTool1IdxKey mapped = new GiKbJpaToolSetByTool1IdxKey();
			mapped.setOptionalToolId1( key.getOptionalToolId1() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbToolSetByTool2IdxKey newByTool2IdxKey() {
		IGiKbToolSetByTool2IdxKey key = new GiKbJpaToolSetByTool2IdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaToolSetByTool2IdxKey ensureByTool2IdxKey(IGiKbToolSetByTool2IdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaToolSetByTool2IdxKey) {
			return( (GiKbJpaToolSetByTool2IdxKey)key );
		}
		else {
			GiKbJpaToolSetByTool2IdxKey mapped = new GiKbJpaToolSetByTool2IdxKey();
			mapped.setOptionalToolId2( key.getOptionalToolId2() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbToolSetByTool3IdxKey newByTool3IdxKey() {
		IGiKbToolSetByTool3IdxKey key = new GiKbJpaToolSetByTool3IdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaToolSetByTool3IdxKey ensureByTool3IdxKey(IGiKbToolSetByTool3IdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaToolSetByTool3IdxKey) {
			return( (GiKbJpaToolSetByTool3IdxKey)key );
		}
		else {
			GiKbJpaToolSetByTool3IdxKey mapped = new GiKbJpaToolSetByTool3IdxKey();
			mapped.setOptionalToolId3( key.getOptionalToolId3() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbToolSetByTool4IdxKey newByTool4IdxKey() {
		IGiKbToolSetByTool4IdxKey key = new GiKbJpaToolSetByTool4IdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaToolSetByTool4IdxKey ensureByTool4IdxKey(IGiKbToolSetByTool4IdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaToolSetByTool4IdxKey) {
			return( (GiKbJpaToolSetByTool4IdxKey)key );
		}
		else {
			GiKbJpaToolSetByTool4IdxKey mapped = new GiKbJpaToolSetByTool4IdxKey();
			mapped.setOptionalToolId4( key.getOptionalToolId4() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbToolSetByTool5IdxKey newByTool5IdxKey() {
		IGiKbToolSetByTool5IdxKey key = new GiKbJpaToolSetByTool5IdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaToolSetByTool5IdxKey ensureByTool5IdxKey(IGiKbToolSetByTool5IdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaToolSetByTool5IdxKey) {
			return( (GiKbJpaToolSetByTool5IdxKey)key );
		}
		else {
			GiKbJpaToolSetByTool5IdxKey mapped = new GiKbJpaToolSetByTool5IdxKey();
			mapped.setOptionalToolId5( key.getOptionalToolId5() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbToolSetByTool6IdxKey newByTool6IdxKey() {
		IGiKbToolSetByTool6IdxKey key = new GiKbJpaToolSetByTool6IdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaToolSetByTool6IdxKey ensureByTool6IdxKey(IGiKbToolSetByTool6IdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaToolSetByTool6IdxKey) {
			return( (GiKbJpaToolSetByTool6IdxKey)key );
		}
		else {
			GiKbJpaToolSetByTool6IdxKey mapped = new GiKbJpaToolSetByTool6IdxKey();
			mapped.setOptionalToolId6( key.getOptionalToolId6() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbToolSetByTool7IdxKey newByTool7IdxKey() {
		IGiKbToolSetByTool7IdxKey key = new GiKbJpaToolSetByTool7IdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaToolSetByTool7IdxKey ensureByTool7IdxKey(IGiKbToolSetByTool7IdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaToolSetByTool7IdxKey) {
			return( (GiKbJpaToolSetByTool7IdxKey)key );
		}
		else {
			GiKbJpaToolSetByTool7IdxKey mapped = new GiKbJpaToolSetByTool7IdxKey();
			mapped.setOptionalToolId7( key.getOptionalToolId7() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbToolSet newRec() {
        IGiKbToolSet rec = new GiKbJpaToolSet();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaToolSet ensureRec(IGiKbToolSet rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof GiKbJpaToolSet) {
			return( (GiKbJpaToolSet)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IGiKbToolSet.CLASS_CODE: {
					GiKbJpaToolSet mapped = new GiKbJpaToolSet();
					mapped.set(rec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbToolSet",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbToolSet");
			}
		}
	}

    @Override
    public IGiKbToolSetH newHRec() {
        IGiKbToolSetH hrec = new GiKbJpaToolSetH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaToolSetH ensureHRec(IGiKbToolSetH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof GiKbJpaToolSetH) {
			return( (GiKbJpaToolSetH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IGiKbToolSet.CLASS_CODE: {
					GiKbJpaToolSetH mapped = new GiKbJpaToolSetH();
					mapped.set(hrec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbToolSet",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbToolSet");
			}
		}
	}
}
