
// Description: Java 25 Factory service implementation for GenItem JPA objects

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
 *	Java 25 Factory service implementation for GenItem JPA objects.
 */
public class GiKbJpaGenItemFactoryService
    implements IGiKbGenItemFactory
{
    public GiKbJpaGenItemFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGenItemPKey newPKey() {
        IGiKbGenItemPKey pkey = new GiKbJpaGenItemPKey();
        return( pkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGenItemPKey ensurePKey(IGiKbGenItemPKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaGenItemPKey) {
			return( (GiKbJpaGenItemPKey)key );
		}
		else {
			GiKbJpaGenItemPKey mapped = new GiKbJpaGenItemPKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			mapped.setRequiredCartridgeId( key.getRequiredCartridgeId() );
			mapped.setRequiredItemId( key.getRequiredItemId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGenItemHPKey newHPKey() {
        IGiKbGenItemHPKey hpkey = new GiKbJpaGenItemHPKey();
        return( hpkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGenItemHPKey ensureHPKey(IGiKbGenItemHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof GiKbJpaGenItemHPKey) {
			return( (GiKbJpaGenItemHPKey)key );
		}
		else {
			GiKbJpaGenItemHPKey mapped = new GiKbJpaGenItemHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			mapped.setRequiredCartridgeId( key.getRequiredCartridgeId() );
			mapped.setRequiredItemId( key.getRequiredItemId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGenItemByTenantIdxKey newByTenantIdxKey() {
		IGiKbGenItemByTenantIdxKey key = new GiKbJpaGenItemByTenantIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGenItemByTenantIdxKey ensureByTenantIdxKey(IGiKbGenItemByTenantIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaGenItemByTenantIdxKey) {
			return( (GiKbJpaGenItemByTenantIdxKey)key );
		}
		else {
			GiKbJpaGenItemByTenantIdxKey mapped = new GiKbJpaGenItemByTenantIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGenItemByCartIdxKey newByCartIdxKey() {
		IGiKbGenItemByCartIdxKey key = new GiKbJpaGenItemByCartIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGenItemByCartIdxKey ensureByCartIdxKey(IGiKbGenItemByCartIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaGenItemByCartIdxKey) {
			return( (GiKbJpaGenItemByCartIdxKey)key );
		}
		else {
			GiKbJpaGenItemByCartIdxKey mapped = new GiKbJpaGenItemByCartIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			mapped.setRequiredCartridgeId( key.getRequiredCartridgeId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGenItemByRuleTypeIdxKey newByRuleTypeIdxKey() {
		IGiKbGenItemByRuleTypeIdxKey key = new GiKbJpaGenItemByRuleTypeIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGenItemByRuleTypeIdxKey ensureByRuleTypeIdxKey(IGiKbGenItemByRuleTypeIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaGenItemByRuleTypeIdxKey) {
			return( (GiKbJpaGenItemByRuleTypeIdxKey)key );
		}
		else {
			GiKbJpaGenItemByRuleTypeIdxKey mapped = new GiKbJpaGenItemByRuleTypeIdxKey();
			mapped.setRequiredRuleTypeId( key.getRequiredRuleTypeId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGenItemByToolSetIdxKey newByToolSetIdxKey() {
		IGiKbGenItemByToolSetIdxKey key = new GiKbJpaGenItemByToolSetIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGenItemByToolSetIdxKey ensureByToolSetIdxKey(IGiKbGenItemByToolSetIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaGenItemByToolSetIdxKey) {
			return( (GiKbJpaGenItemByToolSetIdxKey)key );
		}
		else {
			GiKbJpaGenItemByToolSetIdxKey mapped = new GiKbJpaGenItemByToolSetIdxKey();
			mapped.setRequiredToolSetId( key.getRequiredToolSetId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGenItemByScopeIdxKey newByScopeIdxKey() {
		IGiKbGenItemByScopeIdxKey key = new GiKbJpaGenItemByScopeIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGenItemByScopeIdxKey ensureByScopeIdxKey(IGiKbGenItemByScopeIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaGenItemByScopeIdxKey) {
			return( (GiKbJpaGenItemByScopeIdxKey)key );
		}
		else {
			GiKbJpaGenItemByScopeIdxKey mapped = new GiKbJpaGenItemByScopeIdxKey();
			mapped.setOptionalScopeDefId( key.getOptionalScopeDefId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGenItemByGenDefIdxKey newByGenDefIdxKey() {
		IGiKbGenItemByGenDefIdxKey key = new GiKbJpaGenItemByGenDefIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGenItemByGenDefIdxKey ensureByGenDefIdxKey(IGiKbGenItemByGenDefIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaGenItemByGenDefIdxKey) {
			return( (GiKbJpaGenItemByGenDefIdxKey)key );
		}
		else {
			GiKbJpaGenItemByGenDefIdxKey mapped = new GiKbJpaGenItemByGenDefIdxKey();
			mapped.setRequiredGenDefId( key.getRequiredGenDefId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGenItemByAltIdxKey newByAltIdxKey() {
		IGiKbGenItemByAltIdxKey key = new GiKbJpaGenItemByAltIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGenItemByAltIdxKey ensureByAltIdxKey(IGiKbGenItemByAltIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaGenItemByAltIdxKey) {
			return( (GiKbJpaGenItemByAltIdxKey)key );
		}
		else {
			GiKbJpaGenItemByAltIdxKey mapped = new GiKbJpaGenItemByAltIdxKey();
			mapped.setRequiredName( key.getRequiredName() );
			mapped.setRequiredToolSetId( key.getRequiredToolSetId() );
			mapped.setOptionalScopeDefId( key.getOptionalScopeDefId() );
			mapped.setRequiredGenDefId( key.getRequiredGenDefId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGenItemByGelExecIdxKey newByGelExecIdxKey() {
		IGiKbGenItemByGelExecIdxKey key = new GiKbJpaGenItemByGelExecIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGenItemByGelExecIdxKey ensureByGelExecIdxKey(IGiKbGenItemByGelExecIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaGenItemByGelExecIdxKey) {
			return( (GiKbJpaGenItemByGelExecIdxKey)key );
		}
		else {
			GiKbJpaGenItemByGelExecIdxKey mapped = new GiKbJpaGenItemByGelExecIdxKey();
			mapped.setOptionalGelExecutableTenantId( key.getOptionalGelExecutableTenantId() );
			mapped.setOptionalGelExecutableGelCacheId( key.getOptionalGelExecutableGelCacheId() );
			mapped.setOptionalGelExecutableId( key.getOptionalGelExecutableId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGenItemByProbeIdxKey newByProbeIdxKey() {
		IGiKbGenItemByProbeIdxKey key = new GiKbJpaGenItemByProbeIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGenItemByProbeIdxKey ensureByProbeIdxKey(IGiKbGenItemByProbeIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaGenItemByProbeIdxKey) {
			return( (GiKbJpaGenItemByProbeIdxKey)key );
		}
		else {
			GiKbJpaGenItemByProbeIdxKey mapped = new GiKbJpaGenItemByProbeIdxKey();
			mapped.setOptionalProbeTenantId( key.getOptionalProbeTenantId() );
			mapped.setOptionalProbeCartridgeId( key.getOptionalProbeCartridgeId() );
			mapped.setOptionalProbeGenItemId( key.getOptionalProbeGenItemId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGenItem newRec() {
        IGiKbGenItem rec = new GiKbJpaGenItem();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGenItem ensureRec(IGiKbGenItem rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof GiKbJpaGenItem) {
			return( (GiKbJpaGenItem)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IGiKbGenItem.CLASS_CODE: {
					GiKbJpaGenItem mapped = new GiKbJpaGenItem();
					mapped.set(rec);
					return( mapped ); }
				case IGiKbGenIterator.CLASS_CODE: {
					GiKbJpaGenIterator mapped = new GiKbJpaGenIterator();
					mapped.set((IGiKbGenIterator)rec);
					return(mapped); }
				case IGiKbGenReference.CLASS_CODE: {
					GiKbJpaGenReference mapped = new GiKbJpaGenReference();
					mapped.set((IGiKbGenReference)rec);
					return(mapped); }
				case IGiKbGenRule.CLASS_CODE: {
					GiKbJpaGenRule mapped = new GiKbJpaGenRule();
					mapped.set((IGiKbGenRule)rec);
					return(mapped); }
				case IGiKbGenTrunc.CLASS_CODE: {
					GiKbJpaGenTrunc mapped = new GiKbJpaGenTrunc();
					mapped.set((IGiKbGenTrunc)rec);
					return(mapped); }
				case IGiKbGenFile.CLASS_CODE: {
					GiKbJpaGenFile mapped = new GiKbJpaGenFile();
					mapped.set((IGiKbGenFile)rec);
					return(mapped); }
				case IGiKbGenBind.CLASS_CODE: {
					GiKbJpaGenBind mapped = new GiKbJpaGenBind();
					mapped.set((IGiKbGenBind)rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbGenItem",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbGenItem");
			}
		}
	}

    @Override
    public IGiKbGenItemH newHRec() {
        IGiKbGenItemH hrec = new GiKbJpaGenItemH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGenItemH ensureHRec(IGiKbGenItemH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof GiKbJpaGenItemH) {
			return( (GiKbJpaGenItemH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IGiKbGenItem.CLASS_CODE: {
					GiKbJpaGenItemH mapped = new GiKbJpaGenItemH();
					mapped.set(hrec);
					return( mapped ); }
				case IGiKbGenIterator.CLASS_CODE: {
					GiKbJpaGenIteratorH mapped = new GiKbJpaGenIteratorH();
					mapped.set((IGiKbGenIteratorH)hrec);
					return(mapped); }
				case IGiKbGenReference.CLASS_CODE: {
					GiKbJpaGenReferenceH mapped = new GiKbJpaGenReferenceH();
					mapped.set((IGiKbGenReferenceH)hrec);
					return(mapped); }
				case IGiKbGenRule.CLASS_CODE: {
					GiKbJpaGenRuleH mapped = new GiKbJpaGenRuleH();
					mapped.set((IGiKbGenRuleH)hrec);
					return(mapped); }
				case IGiKbGenTrunc.CLASS_CODE: {
					GiKbJpaGenTruncH mapped = new GiKbJpaGenTruncH();
					mapped.set((IGiKbGenTruncH)hrec);
					return(mapped); }
				case IGiKbGenFile.CLASS_CODE: {
					GiKbJpaGenFileH mapped = new GiKbJpaGenFileH();
					mapped.set((IGiKbGenFileH)hrec);
					return(mapped); }
				case IGiKbGenBind.CLASS_CODE: {
					GiKbJpaGenBindH mapped = new GiKbJpaGenBindH();
					mapped.set((IGiKbGenBindH)hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbGenItem",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbGenItem");
			}
		}
	}
}
