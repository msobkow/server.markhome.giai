
// Description: Java 25 Factory service implementation for Param JPA objects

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
 *	Java 25 Factory service implementation for Param JPA objects.
 */
public class BusModelJpaParamFactoryService
    implements IBusModelParamFactory
{
    public BusModelJpaParamFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelParamHPKey newHPKey() {
        IBusModelParamHPKey hpkey = new BusModelJpaParamHPKey();
        return( hpkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaParamHPKey ensureHPKey(IBusModelParamHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof BusModelJpaParamHPKey) {
			return( (BusModelJpaParamHPKey)key );
		}
		else {
			BusModelJpaParamHPKey mapped = new BusModelJpaParamHPKey();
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
    public IBusModelParamByUNameIdxKey newByUNameIdxKey() {
		IBusModelParamByUNameIdxKey key = new BusModelJpaParamByUNameIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaParamByUNameIdxKey ensureByUNameIdxKey(IBusModelParamByUNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaParamByUNameIdxKey) {
			return( (BusModelJpaParamByUNameIdxKey)key );
		}
		else {
			BusModelJpaParamByUNameIdxKey mapped = new BusModelJpaParamByUNameIdxKey();
			mapped.setRequiredServerMethodId( key.getRequiredServerMethodId() );
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelParamByServerMethodIdxKey newByServerMethodIdxKey() {
		IBusModelParamByServerMethodIdxKey key = new BusModelJpaParamByServerMethodIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaParamByServerMethodIdxKey ensureByServerMethodIdxKey(IBusModelParamByServerMethodIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaParamByServerMethodIdxKey) {
			return( (BusModelJpaParamByServerMethodIdxKey)key );
		}
		else {
			BusModelJpaParamByServerMethodIdxKey mapped = new BusModelJpaParamByServerMethodIdxKey();
			mapped.setRequiredServerMethodId( key.getRequiredServerMethodId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelParamByDefSchemaIdxKey newByDefSchemaIdxKey() {
		IBusModelParamByDefSchemaIdxKey key = new BusModelJpaParamByDefSchemaIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaParamByDefSchemaIdxKey ensureByDefSchemaIdxKey(IBusModelParamByDefSchemaIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaParamByDefSchemaIdxKey) {
			return( (BusModelJpaParamByDefSchemaIdxKey)key );
		}
		else {
			BusModelJpaParamByDefSchemaIdxKey mapped = new BusModelJpaParamByDefSchemaIdxKey();
			mapped.setOptionalDefSchemaId( key.getOptionalDefSchemaId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelParamByServerTypeIdxKey newByServerTypeIdxKey() {
		IBusModelParamByServerTypeIdxKey key = new BusModelJpaParamByServerTypeIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaParamByServerTypeIdxKey ensureByServerTypeIdxKey(IBusModelParamByServerTypeIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaParamByServerTypeIdxKey) {
			return( (BusModelJpaParamByServerTypeIdxKey)key );
		}
		else {
			BusModelJpaParamByServerTypeIdxKey mapped = new BusModelJpaParamByServerTypeIdxKey();
			mapped.setOptionalTypeId( key.getOptionalTypeId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelParamByPrevIdxKey newByPrevIdxKey() {
		IBusModelParamByPrevIdxKey key = new BusModelJpaParamByPrevIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaParamByPrevIdxKey ensureByPrevIdxKey(IBusModelParamByPrevIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaParamByPrevIdxKey) {
			return( (BusModelJpaParamByPrevIdxKey)key );
		}
		else {
			BusModelJpaParamByPrevIdxKey mapped = new BusModelJpaParamByPrevIdxKey();
			mapped.setOptionalPrevId( key.getOptionalPrevId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelParamByNextIdxKey newByNextIdxKey() {
		IBusModelParamByNextIdxKey key = new BusModelJpaParamByNextIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaParamByNextIdxKey ensureByNextIdxKey(IBusModelParamByNextIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaParamByNextIdxKey) {
			return( (BusModelJpaParamByNextIdxKey)key );
		}
		else {
			BusModelJpaParamByNextIdxKey mapped = new BusModelJpaParamByNextIdxKey();
			mapped.setOptionalNextId( key.getOptionalNextId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelParamByContPrevIdxKey newByContPrevIdxKey() {
		IBusModelParamByContPrevIdxKey key = new BusModelJpaParamByContPrevIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaParamByContPrevIdxKey ensureByContPrevIdxKey(IBusModelParamByContPrevIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaParamByContPrevIdxKey) {
			return( (BusModelJpaParamByContPrevIdxKey)key );
		}
		else {
			BusModelJpaParamByContPrevIdxKey mapped = new BusModelJpaParamByContPrevIdxKey();
			mapped.setRequiredServerMethodId( key.getRequiredServerMethodId() );
			mapped.setOptionalPrevId( key.getOptionalPrevId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelParamByContNextIdxKey newByContNextIdxKey() {
		IBusModelParamByContNextIdxKey key = new BusModelJpaParamByContNextIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaParamByContNextIdxKey ensureByContNextIdxKey(IBusModelParamByContNextIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaParamByContNextIdxKey) {
			return( (BusModelJpaParamByContNextIdxKey)key );
		}
		else {
			BusModelJpaParamByContNextIdxKey mapped = new BusModelJpaParamByContNextIdxKey();
			mapped.setRequiredServerMethodId( key.getRequiredServerMethodId() );
			mapped.setOptionalNextId( key.getOptionalNextId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelParam newRec() {
        IBusModelParam rec = new BusModelJpaParam();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaParam ensureRec(IBusModelParam rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof BusModelJpaParam) {
			return( (BusModelJpaParam)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IBusModelParam.CLASS_CODE: {
					BusModelJpaParam mapped = new BusModelJpaParam();
					mapped.set(rec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelParam",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelParam");
			}
		}
	}

    @Override
    public IBusModelParamH newHRec() {
        IBusModelParamH hrec = new BusModelJpaParamH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaParamH ensureHRec(IBusModelParamH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof BusModelJpaParamH) {
			return( (BusModelJpaParamH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IBusModelParam.CLASS_CODE: {
					BusModelJpaParamH mapped = new BusModelJpaParamH();
					mapped.set(hrec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelParam",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelParam");
			}
		}
	}
}
