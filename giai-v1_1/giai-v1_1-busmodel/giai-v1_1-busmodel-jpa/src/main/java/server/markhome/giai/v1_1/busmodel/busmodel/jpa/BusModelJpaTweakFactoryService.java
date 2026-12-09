
// Description: Java 25 Factory service implementation for Tweak JPA objects

/*
 *	server.markhome.giai.BusModel
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	server.markhome.giai.busmodel - Guided Intelligence Architecture Implementation v1.1.42 BusModel - Business Model
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *	
 *	Licensed under the GNU General Public License, Version 3.0 or later with classpath exception, or under a Commercial License
 *	purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal
 *	requirements for your product and tool development plans, arrange payment using Canadian legal currency transfer facilities,
 *	and receive your customized Commercial License granting permission to extend and enhance the GNU GPL 3.0 or later licensed
 *	code base that comprises the Guided Intelligence Business Model definition and implementation.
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

package server.markhome.giai.v1_1.busmodel.busmodel.jpa;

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
import server.markhome.giai.v1_1.fractal.gikb.*;
import server.markhome.giai.v1_1.busmodel.busmodel.*;
import server.markhome.giai.v1_1.secure.secure.jpa.*;
import server.markhome.giai.v1_1.internet.internet.jpa.*;
import server.markhome.giai.v1_1.fractal.gikb.jpa.*;

/*
 *	Java 25 Factory service implementation for Tweak JPA objects.
 */
public class BusModelJpaTweakFactoryService
    implements IBusModelTweakFactory
{
    public BusModelJpaTweakFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelTweakHPKey newHPKey() {
        IBusModelTweakHPKey hpkey = new BusModelJpaTweakHPKey();
        return( hpkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaTweakHPKey ensureHPKey(IBusModelTweakHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof BusModelJpaTweakHPKey) {
			return( (BusModelJpaTweakHPKey)key );
		}
		else {
			BusModelJpaTweakHPKey mapped = new BusModelJpaTweakHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredId( key.getRequiredId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelTweakByUNameIdxKey newByUNameIdxKey() {
		IBusModelTweakByUNameIdxKey key = new BusModelJpaTweakByUNameIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaTweakByUNameIdxKey ensureByUNameIdxKey(IBusModelTweakByUNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaTweakByUNameIdxKey) {
			return( (BusModelJpaTweakByUNameIdxKey)key );
		}
		else {
			BusModelJpaTweakByUNameIdxKey mapped = new BusModelJpaTweakByUNameIdxKey();
			mapped.setRequiredScopeId( key.getRequiredScopeId() );
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelTweakByValTentIdxKey newByValTentIdxKey() {
		IBusModelTweakByValTentIdxKey key = new BusModelJpaTweakByValTentIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaTweakByValTentIdxKey ensureByValTentIdxKey(IBusModelTweakByValTentIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaTweakByValTentIdxKey) {
			return( (BusModelJpaTweakByValTentIdxKey)key );
		}
		else {
			BusModelJpaTweakByValTentIdxKey mapped = new BusModelJpaTweakByValTentIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelTweakByScopeIdxKey newByScopeIdxKey() {
		IBusModelTweakByScopeIdxKey key = new BusModelJpaTweakByScopeIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaTweakByScopeIdxKey ensureByScopeIdxKey(IBusModelTweakByScopeIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaTweakByScopeIdxKey) {
			return( (BusModelJpaTweakByScopeIdxKey)key );
		}
		else {
			BusModelJpaTweakByScopeIdxKey mapped = new BusModelJpaTweakByScopeIdxKey();
			mapped.setRequiredScopeId( key.getRequiredScopeId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelTweakByDefSchemaIdxKey newByDefSchemaIdxKey() {
		IBusModelTweakByDefSchemaIdxKey key = new BusModelJpaTweakByDefSchemaIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaTweakByDefSchemaIdxKey ensureByDefSchemaIdxKey(IBusModelTweakByDefSchemaIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaTweakByDefSchemaIdxKey) {
			return( (BusModelJpaTweakByDefSchemaIdxKey)key );
		}
		else {
			BusModelJpaTweakByDefSchemaIdxKey mapped = new BusModelJpaTweakByDefSchemaIdxKey();
			mapped.setOptionalDefSchemaId( key.getOptionalDefSchemaId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelTweakByUDefIdxKey newByUDefIdxKey() {
		IBusModelTweakByUDefIdxKey key = new BusModelJpaTweakByUDefIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaTweakByUDefIdxKey ensureByUDefIdxKey(IBusModelTweakByUDefIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaTweakByUDefIdxKey) {
			return( (BusModelJpaTweakByUDefIdxKey)key );
		}
		else {
			BusModelJpaTweakByUDefIdxKey mapped = new BusModelJpaTweakByUDefIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			mapped.setRequiredScopeId( key.getRequiredScopeId() );
			mapped.setOptionalDefSchemaTenantId( key.getOptionalDefSchemaTenantId() );
			mapped.setOptionalDefSchemaId( key.getOptionalDefSchemaId() );
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelTweak newRec() {
        IBusModelTweak rec = new BusModelJpaTweak();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaTweak ensureRec(IBusModelTweak rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof BusModelJpaTweak) {
			return( (BusModelJpaTweak)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IBusModelTweak.CLASS_CODE: {
					BusModelJpaTweak mapped = new BusModelJpaTweak();
					mapped.set(rec);
					return( mapped ); }
				case IBusModelTableTweak.CLASS_CODE: {
					BusModelJpaTableTweak mapped = new BusModelJpaTableTweak();
					mapped.set((IBusModelTableTweak)rec);
					return(mapped); }
				case IBusModelSchemaTweak.CLASS_CODE: {
					BusModelJpaSchemaTweak mapped = new BusModelJpaSchemaTweak();
					mapped.set((IBusModelSchemaTweak)rec);
					return(mapped); }
				case IBusModelIndexTweak.CLASS_CODE: {
					BusModelJpaIndexTweak mapped = new BusModelJpaIndexTweak();
					mapped.set((IBusModelIndexTweak)rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelTweak",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelTweak");
			}
		}
	}

    @Override
    public IBusModelTweakH newHRec() {
        IBusModelTweakH hrec = new BusModelJpaTweakH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaTweakH ensureHRec(IBusModelTweakH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof BusModelJpaTweakH) {
			return( (BusModelJpaTweakH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IBusModelTweak.CLASS_CODE: {
					BusModelJpaTweakH mapped = new BusModelJpaTweakH();
					mapped.set(hrec);
					return( mapped ); }
				case IBusModelTableTweak.CLASS_CODE: {
					BusModelJpaTableTweakH mapped = new BusModelJpaTableTweakH();
					mapped.set((IBusModelTableTweakH)hrec);
					return(mapped); }
				case IBusModelSchemaTweak.CLASS_CODE: {
					BusModelJpaSchemaTweakH mapped = new BusModelJpaSchemaTweakH();
					mapped.set((IBusModelSchemaTweakH)hrec);
					return(mapped); }
				case IBusModelIndexTweak.CLASS_CODE: {
					BusModelJpaIndexTweakH mapped = new BusModelJpaIndexTweakH();
					mapped.set((IBusModelIndexTweakH)hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelTweak",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelTweak");
			}
		}
	}
}
