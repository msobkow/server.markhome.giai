
// Description: Java 25 Factory service implementation for SchemaRef JPA objects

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
 *	Java 25 Factory service implementation for SchemaRef JPA objects.
 */
public class BusModelJpaSchemaRefFactoryService
    implements IBusModelSchemaRefFactory
{
    public BusModelJpaSchemaRefFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelSchemaRefBySchemaIdxKey newBySchemaIdxKey() {
		IBusModelSchemaRefBySchemaIdxKey key = new BusModelJpaSchemaRefBySchemaIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaSchemaRefBySchemaIdxKey ensureBySchemaIdxKey(IBusModelSchemaRefBySchemaIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaSchemaRefBySchemaIdxKey) {
			return( (BusModelJpaSchemaRefBySchemaIdxKey)key );
		}
		else {
			BusModelJpaSchemaRefBySchemaIdxKey mapped = new BusModelJpaSchemaRefBySchemaIdxKey();
			mapped.setRequiredSchemaId( key.getRequiredSchemaId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelSchemaRefByUNameIdxKey newByUNameIdxKey() {
		IBusModelSchemaRefByUNameIdxKey key = new BusModelJpaSchemaRefByUNameIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaSchemaRefByUNameIdxKey ensureByUNameIdxKey(IBusModelSchemaRefByUNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaSchemaRefByUNameIdxKey) {
			return( (BusModelJpaSchemaRefByUNameIdxKey)key );
		}
		else {
			BusModelJpaSchemaRefByUNameIdxKey mapped = new BusModelJpaSchemaRefByUNameIdxKey();
			mapped.setRequiredSchemaId( key.getRequiredSchemaId() );
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelSchemaRefByRefSchemaIdxKey newByRefSchemaIdxKey() {
		IBusModelSchemaRefByRefSchemaIdxKey key = new BusModelJpaSchemaRefByRefSchemaIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaSchemaRefByRefSchemaIdxKey ensureByRefSchemaIdxKey(IBusModelSchemaRefByRefSchemaIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaSchemaRefByRefSchemaIdxKey) {
			return( (BusModelJpaSchemaRefByRefSchemaIdxKey)key );
		}
		else {
			BusModelJpaSchemaRefByRefSchemaIdxKey mapped = new BusModelJpaSchemaRefByRefSchemaIdxKey();
			mapped.setOptionalRefSchemaId( key.getOptionalRefSchemaId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelSchemaRefByPrevIdxKey newByPrevIdxKey() {
		IBusModelSchemaRefByPrevIdxKey key = new BusModelJpaSchemaRefByPrevIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaSchemaRefByPrevIdxKey ensureByPrevIdxKey(IBusModelSchemaRefByPrevIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaSchemaRefByPrevIdxKey) {
			return( (BusModelJpaSchemaRefByPrevIdxKey)key );
		}
		else {
			BusModelJpaSchemaRefByPrevIdxKey mapped = new BusModelJpaSchemaRefByPrevIdxKey();
			mapped.setOptionalPrevId( key.getOptionalPrevId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelSchemaRefByNextIdxKey newByNextIdxKey() {
		IBusModelSchemaRefByNextIdxKey key = new BusModelJpaSchemaRefByNextIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaSchemaRefByNextIdxKey ensureByNextIdxKey(IBusModelSchemaRefByNextIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaSchemaRefByNextIdxKey) {
			return( (BusModelJpaSchemaRefByNextIdxKey)key );
		}
		else {
			BusModelJpaSchemaRefByNextIdxKey mapped = new BusModelJpaSchemaRefByNextIdxKey();
			mapped.setOptionalNextId( key.getOptionalNextId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelSchemaRef newRec() {
        IBusModelSchemaRef rec = new BusModelJpaSchemaRef();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaSchemaRef ensureRec(IBusModelSchemaRef rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof BusModelJpaSchemaRef) {
			return( (BusModelJpaSchemaRef)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IBusModelSchemaRef.CLASS_CODE: {
					BusModelJpaSchemaRef mapped = new BusModelJpaSchemaRef();
					mapped.set(rec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelSchemaRef",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelSchemaRef");
			}
		}
	}

    @Override
    public IBusModelSchemaRefH newHRec() {
        IBusModelSchemaRefH hrec = new BusModelJpaSchemaRefH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaSchemaRefH ensureHRec(IBusModelSchemaRefH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof BusModelJpaSchemaRefH) {
			return( (BusModelJpaSchemaRefH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IBusModelSchemaRef.CLASS_CODE: {
					BusModelJpaSchemaRefH mapped = new BusModelJpaSchemaRefH();
					mapped.set(hrec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelSchemaRef",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelSchemaRef");
			}
		}
	}
}
