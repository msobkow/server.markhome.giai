
// Description: Java 25 Factory service implementation for SchemaDef JPA objects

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
 *	Java 25 Factory service implementation for SchemaDef JPA objects.
 */
public class BusModelJpaSchemaDefFactoryService
    implements IBusModelSchemaDefFactory
{
    public BusModelJpaSchemaDefFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelSchemaDefByCTenantIdxKey newByCTenantIdxKey() {
		IBusModelSchemaDefByCTenantIdxKey key = new BusModelJpaSchemaDefByCTenantIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaSchemaDefByCTenantIdxKey ensureByCTenantIdxKey(IBusModelSchemaDefByCTenantIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaSchemaDefByCTenantIdxKey) {
			return( (BusModelJpaSchemaDefByCTenantIdxKey)key );
		}
		else {
			BusModelJpaSchemaDefByCTenantIdxKey mapped = new BusModelJpaSchemaDefByCTenantIdxKey();
			mapped.setRequiredCTenantId( key.getRequiredCTenantId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelSchemaDefByMinorVersionIdxKey newByMinorVersionIdxKey() {
		IBusModelSchemaDefByMinorVersionIdxKey key = new BusModelJpaSchemaDefByMinorVersionIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaSchemaDefByMinorVersionIdxKey ensureByMinorVersionIdxKey(IBusModelSchemaDefByMinorVersionIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaSchemaDefByMinorVersionIdxKey) {
			return( (BusModelJpaSchemaDefByMinorVersionIdxKey)key );
		}
		else {
			BusModelJpaSchemaDefByMinorVersionIdxKey mapped = new BusModelJpaSchemaDefByMinorVersionIdxKey();
			mapped.setRequiredMinorVersionId( key.getRequiredMinorVersionId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelSchemaDefByUNameIdxKey newByUNameIdxKey() {
		IBusModelSchemaDefByUNameIdxKey key = new BusModelJpaSchemaDefByUNameIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaSchemaDefByUNameIdxKey ensureByUNameIdxKey(IBusModelSchemaDefByUNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaSchemaDefByUNameIdxKey) {
			return( (BusModelJpaSchemaDefByUNameIdxKey)key );
		}
		else {
			BusModelJpaSchemaDefByUNameIdxKey mapped = new BusModelJpaSchemaDefByUNameIdxKey();
			mapped.setRequiredMinorVersionId( key.getRequiredMinorVersionId() );
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelSchemaDefByAuthEMailIdxKey newByAuthEMailIdxKey() {
		IBusModelSchemaDefByAuthEMailIdxKey key = new BusModelJpaSchemaDefByAuthEMailIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaSchemaDefByAuthEMailIdxKey ensureByAuthEMailIdxKey(IBusModelSchemaDefByAuthEMailIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaSchemaDefByAuthEMailIdxKey) {
			return( (BusModelJpaSchemaDefByAuthEMailIdxKey)key );
		}
		else {
			BusModelJpaSchemaDefByAuthEMailIdxKey mapped = new BusModelJpaSchemaDefByAuthEMailIdxKey();
			mapped.setRequiredCTenantId( key.getRequiredCTenantId() );
			mapped.setRequiredAuthorEMail( key.getRequiredAuthorEMail() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelSchemaDefByProjectURLIdxKey newByProjectURLIdxKey() {
		IBusModelSchemaDefByProjectURLIdxKey key = new BusModelJpaSchemaDefByProjectURLIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaSchemaDefByProjectURLIdxKey ensureByProjectURLIdxKey(IBusModelSchemaDefByProjectURLIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaSchemaDefByProjectURLIdxKey) {
			return( (BusModelJpaSchemaDefByProjectURLIdxKey)key );
		}
		else {
			BusModelJpaSchemaDefByProjectURLIdxKey mapped = new BusModelJpaSchemaDefByProjectURLIdxKey();
			mapped.setRequiredCTenantId( key.getRequiredCTenantId() );
			mapped.setRequiredProjectURL( key.getRequiredProjectURL() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelSchemaDefByPubURIIdxKey newByPubURIIdxKey() {
		IBusModelSchemaDefByPubURIIdxKey key = new BusModelJpaSchemaDefByPubURIIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaSchemaDefByPubURIIdxKey ensureByPubURIIdxKey(IBusModelSchemaDefByPubURIIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaSchemaDefByPubURIIdxKey) {
			return( (BusModelJpaSchemaDefByPubURIIdxKey)key );
		}
		else {
			BusModelJpaSchemaDefByPubURIIdxKey mapped = new BusModelJpaSchemaDefByPubURIIdxKey();
			mapped.setRequiredCTenantId( key.getRequiredCTenantId() );
			mapped.setRequiredPublishURI( key.getRequiredPublishURI() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelSchemaDef newRec() {
        IBusModelSchemaDef rec = new BusModelJpaSchemaDef();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaSchemaDef ensureRec(IBusModelSchemaDef rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof BusModelJpaSchemaDef) {
			return( (BusModelJpaSchemaDef)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IBusModelSchemaDef.CLASS_CODE: {
					BusModelJpaSchemaDef mapped = new BusModelJpaSchemaDef();
					mapped.set(rec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelSchemaDef",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelSchemaDef");
			}
		}
	}

    @Override
    public IBusModelSchemaDefH newHRec() {
        IBusModelSchemaDefH hrec = new BusModelJpaSchemaDefH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaSchemaDefH ensureHRec(IBusModelSchemaDefH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof BusModelJpaSchemaDefH) {
			return( (BusModelJpaSchemaDefH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IBusModelSchemaDef.CLASS_CODE: {
					BusModelJpaSchemaDefH mapped = new BusModelJpaSchemaDefH();
					mapped.set(hrec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelSchemaDef",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelSchemaDef");
			}
		}
	}
}
