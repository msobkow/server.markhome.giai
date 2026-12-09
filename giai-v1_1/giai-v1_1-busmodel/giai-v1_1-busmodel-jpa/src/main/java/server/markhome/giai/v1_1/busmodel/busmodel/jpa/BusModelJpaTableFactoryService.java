
// Description: Java 25 Factory service implementation for Table JPA objects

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
 *	Java 25 Factory service implementation for Table JPA objects.
 */
public class BusModelJpaTableFactoryService
    implements IBusModelTableFactory
{
    public BusModelJpaTableFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelTableBySchemaDefIdxKey newBySchemaDefIdxKey() {
		IBusModelTableBySchemaDefIdxKey key = new BusModelJpaTableBySchemaDefIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaTableBySchemaDefIdxKey ensureBySchemaDefIdxKey(IBusModelTableBySchemaDefIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaTableBySchemaDefIdxKey) {
			return( (BusModelJpaTableBySchemaDefIdxKey)key );
		}
		else {
			BusModelJpaTableBySchemaDefIdxKey mapped = new BusModelJpaTableBySchemaDefIdxKey();
			mapped.setRequiredSchemaDefId( key.getRequiredSchemaDefId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelTableByCodeVisIdxKey newByCodeVisIdxKey() {
		IBusModelTableByCodeVisIdxKey key = new BusModelJpaTableByCodeVisIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaTableByCodeVisIdxKey ensureByCodeVisIdxKey(IBusModelTableByCodeVisIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaTableByCodeVisIdxKey) {
			return( (BusModelJpaTableByCodeVisIdxKey)key );
		}
		else {
			BusModelJpaTableByCodeVisIdxKey mapped = new BusModelJpaTableByCodeVisIdxKey();
			mapped.setRequiredCodeVis( key.getRequiredCodeVis() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelTableBySchemaCodeVisIdxKey newBySchemaCodeVisIdxKey() {
		IBusModelTableBySchemaCodeVisIdxKey key = new BusModelJpaTableBySchemaCodeVisIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaTableBySchemaCodeVisIdxKey ensureBySchemaCodeVisIdxKey(IBusModelTableBySchemaCodeVisIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaTableBySchemaCodeVisIdxKey) {
			return( (BusModelJpaTableBySchemaCodeVisIdxKey)key );
		}
		else {
			BusModelJpaTableBySchemaCodeVisIdxKey mapped = new BusModelJpaTableBySchemaCodeVisIdxKey();
			mapped.setRequiredSchemaDefId( key.getRequiredSchemaDefId() );
			mapped.setRequiredCodeVis( key.getRequiredCodeVis() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelTableByDefSchemaIdxKey newByDefSchemaIdxKey() {
		IBusModelTableByDefSchemaIdxKey key = new BusModelJpaTableByDefSchemaIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaTableByDefSchemaIdxKey ensureByDefSchemaIdxKey(IBusModelTableByDefSchemaIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaTableByDefSchemaIdxKey) {
			return( (BusModelJpaTableByDefSchemaIdxKey)key );
		}
		else {
			BusModelJpaTableByDefSchemaIdxKey mapped = new BusModelJpaTableByDefSchemaIdxKey();
			mapped.setOptionalDefSchemaId( key.getOptionalDefSchemaId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelTableByUNameIdxKey newByUNameIdxKey() {
		IBusModelTableByUNameIdxKey key = new BusModelJpaTableByUNameIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaTableByUNameIdxKey ensureByUNameIdxKey(IBusModelTableByUNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaTableByUNameIdxKey) {
			return( (BusModelJpaTableByUNameIdxKey)key );
		}
		else {
			BusModelJpaTableByUNameIdxKey mapped = new BusModelJpaTableByUNameIdxKey();
			mapped.setRequiredSchemaDefId( key.getRequiredSchemaDefId() );
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelTableBySchemaCdIdxKey newBySchemaCdIdxKey() {
		IBusModelTableBySchemaCdIdxKey key = new BusModelJpaTableBySchemaCdIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaTableBySchemaCdIdxKey ensureBySchemaCdIdxKey(IBusModelTableBySchemaCdIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaTableBySchemaCdIdxKey) {
			return( (BusModelJpaTableBySchemaCdIdxKey)key );
		}
		else {
			BusModelJpaTableBySchemaCdIdxKey mapped = new BusModelJpaTableBySchemaCdIdxKey();
			mapped.setRequiredSchemaDefId( key.getRequiredSchemaDefId() );
			mapped.setRequiredTableClassCode( key.getRequiredTableClassCode() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelTableByPrimaryIndexIdxKey newByPrimaryIndexIdxKey() {
		IBusModelTableByPrimaryIndexIdxKey key = new BusModelJpaTableByPrimaryIndexIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaTableByPrimaryIndexIdxKey ensureByPrimaryIndexIdxKey(IBusModelTableByPrimaryIndexIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaTableByPrimaryIndexIdxKey) {
			return( (BusModelJpaTableByPrimaryIndexIdxKey)key );
		}
		else {
			BusModelJpaTableByPrimaryIndexIdxKey mapped = new BusModelJpaTableByPrimaryIndexIdxKey();
			mapped.setOptionalPrimaryIndexId( key.getOptionalPrimaryIndexId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelTableByLookupIndexIdxKey newByLookupIndexIdxKey() {
		IBusModelTableByLookupIndexIdxKey key = new BusModelJpaTableByLookupIndexIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaTableByLookupIndexIdxKey ensureByLookupIndexIdxKey(IBusModelTableByLookupIndexIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaTableByLookupIndexIdxKey) {
			return( (BusModelJpaTableByLookupIndexIdxKey)key );
		}
		else {
			BusModelJpaTableByLookupIndexIdxKey mapped = new BusModelJpaTableByLookupIndexIdxKey();
			mapped.setOptionalLookupIndexId( key.getOptionalLookupIndexId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelTableByAltIndexIdxKey newByAltIndexIdxKey() {
		IBusModelTableByAltIndexIdxKey key = new BusModelJpaTableByAltIndexIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaTableByAltIndexIdxKey ensureByAltIndexIdxKey(IBusModelTableByAltIndexIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaTableByAltIndexIdxKey) {
			return( (BusModelJpaTableByAltIndexIdxKey)key );
		}
		else {
			BusModelJpaTableByAltIndexIdxKey mapped = new BusModelJpaTableByAltIndexIdxKey();
			mapped.setOptionalAltIndexId( key.getOptionalAltIndexId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelTableByQualTableIdxKey newByQualTableIdxKey() {
		IBusModelTableByQualTableIdxKey key = new BusModelJpaTableByQualTableIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaTableByQualTableIdxKey ensureByQualTableIdxKey(IBusModelTableByQualTableIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaTableByQualTableIdxKey) {
			return( (BusModelJpaTableByQualTableIdxKey)key );
		}
		else {
			BusModelJpaTableByQualTableIdxKey mapped = new BusModelJpaTableByQualTableIdxKey();
			mapped.setOptionalQualifyingTableId( key.getOptionalQualifyingTableId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelTable newRec() {
        IBusModelTable rec = new BusModelJpaTable();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaTable ensureRec(IBusModelTable rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof BusModelJpaTable) {
			return( (BusModelJpaTable)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IBusModelTable.CLASS_CODE: {
					BusModelJpaTable mapped = new BusModelJpaTable();
					mapped.set(rec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelTable",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelTable");
			}
		}
	}

    @Override
    public IBusModelTableH newHRec() {
        IBusModelTableH hrec = new BusModelJpaTableH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaTableH ensureHRec(IBusModelTableH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof BusModelJpaTableH) {
			return( (BusModelJpaTableH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IBusModelTable.CLASS_CODE: {
					BusModelJpaTableH mapped = new BusModelJpaTableH();
					mapped.set(hrec);
					return( mapped ); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelTable",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelTable");
			}
		}
	}
}
