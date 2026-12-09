
// Description: Java 25 Factory service implementation for EnumTag JPA objects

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
 *	Java 25 Factory service implementation for EnumTag JPA objects.
 */
public class BusModelJpaEnumTagFactoryService
    implements IBusModelEnumTagFactory
{
    public BusModelJpaEnumTagFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelEnumTagHPKey newHPKey() {
        IBusModelEnumTagHPKey hpkey = new BusModelJpaEnumTagHPKey();
        return( hpkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaEnumTagHPKey ensureHPKey(IBusModelEnumTagHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof BusModelJpaEnumTagHPKey) {
			return( (BusModelJpaEnumTagHPKey)key );
		}
		else {
			BusModelJpaEnumTagHPKey mapped = new BusModelJpaEnumTagHPKey();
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
    public IBusModelEnumTagByEnumIdxKey newByEnumIdxKey() {
		IBusModelEnumTagByEnumIdxKey key = new BusModelJpaEnumTagByEnumIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaEnumTagByEnumIdxKey ensureByEnumIdxKey(IBusModelEnumTagByEnumIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaEnumTagByEnumIdxKey) {
			return( (BusModelJpaEnumTagByEnumIdxKey)key );
		}
		else {
			BusModelJpaEnumTagByEnumIdxKey mapped = new BusModelJpaEnumTagByEnumIdxKey();
			mapped.setRequiredEnumId( key.getRequiredEnumId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelEnumTagByDefSchemaIdxKey newByDefSchemaIdxKey() {
		IBusModelEnumTagByDefSchemaIdxKey key = new BusModelJpaEnumTagByDefSchemaIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaEnumTagByDefSchemaIdxKey ensureByDefSchemaIdxKey(IBusModelEnumTagByDefSchemaIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaEnumTagByDefSchemaIdxKey) {
			return( (BusModelJpaEnumTagByDefSchemaIdxKey)key );
		}
		else {
			BusModelJpaEnumTagByDefSchemaIdxKey mapped = new BusModelJpaEnumTagByDefSchemaIdxKey();
			mapped.setOptionalDefSchemaId( key.getOptionalDefSchemaId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelEnumTagByEnumNameIdxKey newByEnumNameIdxKey() {
		IBusModelEnumTagByEnumNameIdxKey key = new BusModelJpaEnumTagByEnumNameIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaEnumTagByEnumNameIdxKey ensureByEnumNameIdxKey(IBusModelEnumTagByEnumNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaEnumTagByEnumNameIdxKey) {
			return( (BusModelJpaEnumTagByEnumNameIdxKey)key );
		}
		else {
			BusModelJpaEnumTagByEnumNameIdxKey mapped = new BusModelJpaEnumTagByEnumNameIdxKey();
			mapped.setRequiredEnumId( key.getRequiredEnumId() );
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelEnumTagByPrevIdxKey newByPrevIdxKey() {
		IBusModelEnumTagByPrevIdxKey key = new BusModelJpaEnumTagByPrevIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaEnumTagByPrevIdxKey ensureByPrevIdxKey(IBusModelEnumTagByPrevIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaEnumTagByPrevIdxKey) {
			return( (BusModelJpaEnumTagByPrevIdxKey)key );
		}
		else {
			BusModelJpaEnumTagByPrevIdxKey mapped = new BusModelJpaEnumTagByPrevIdxKey();
			mapped.setOptionalPrevId( key.getOptionalPrevId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelEnumTagByNextIdxKey newByNextIdxKey() {
		IBusModelEnumTagByNextIdxKey key = new BusModelJpaEnumTagByNextIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaEnumTagByNextIdxKey ensureByNextIdxKey(IBusModelEnumTagByNextIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaEnumTagByNextIdxKey) {
			return( (BusModelJpaEnumTagByNextIdxKey)key );
		}
		else {
			BusModelJpaEnumTagByNextIdxKey mapped = new BusModelJpaEnumTagByNextIdxKey();
			mapped.setOptionalNextId( key.getOptionalNextId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelEnumTag newRec() {
        IBusModelEnumTag rec = new BusModelJpaEnumTag();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaEnumTag ensureRec(IBusModelEnumTag rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof BusModelJpaEnumTag) {
			return( (BusModelJpaEnumTag)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IBusModelEnumTag.CLASS_CODE: {
					BusModelJpaEnumTag mapped = new BusModelJpaEnumTag();
					mapped.set(rec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelEnumTag",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelEnumTag");
			}
		}
	}

    @Override
    public IBusModelEnumTagH newHRec() {
        IBusModelEnumTagH hrec = new BusModelJpaEnumTagH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaEnumTagH ensureHRec(IBusModelEnumTagH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof BusModelJpaEnumTagH) {
			return( (BusModelJpaEnumTagH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IBusModelEnumTag.CLASS_CODE: {
					BusModelJpaEnumTagH mapped = new BusModelJpaEnumTagH();
					mapped.set(hrec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelEnumTag",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelEnumTag");
			}
		}
	}
}
