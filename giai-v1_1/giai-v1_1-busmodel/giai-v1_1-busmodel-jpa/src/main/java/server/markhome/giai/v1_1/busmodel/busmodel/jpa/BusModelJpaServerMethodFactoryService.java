
// Description: Java 25 Factory service implementation for ServerMethod JPA objects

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
 *	Java 25 Factory service implementation for ServerMethod JPA objects.
 */
public class BusModelJpaServerMethodFactoryService
    implements IBusModelServerMethodFactory
{
    public BusModelJpaServerMethodFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelServerMethodByUNameIdxKey newByUNameIdxKey() {
		IBusModelServerMethodByUNameIdxKey key = new BusModelJpaServerMethodByUNameIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaServerMethodByUNameIdxKey ensureByUNameIdxKey(IBusModelServerMethodByUNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaServerMethodByUNameIdxKey) {
			return( (BusModelJpaServerMethodByUNameIdxKey)key );
		}
		else {
			BusModelJpaServerMethodByUNameIdxKey mapped = new BusModelJpaServerMethodByUNameIdxKey();
			mapped.setRequiredTableId( key.getRequiredTableId() );
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelServerMethodByMethTableIdxKey newByMethTableIdxKey() {
		IBusModelServerMethodByMethTableIdxKey key = new BusModelJpaServerMethodByMethTableIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaServerMethodByMethTableIdxKey ensureByMethTableIdxKey(IBusModelServerMethodByMethTableIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaServerMethodByMethTableIdxKey) {
			return( (BusModelJpaServerMethodByMethTableIdxKey)key );
		}
		else {
			BusModelJpaServerMethodByMethTableIdxKey mapped = new BusModelJpaServerMethodByMethTableIdxKey();
			mapped.setRequiredTableId( key.getRequiredTableId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelServerMethodByMethCodeVisIdxKey newByMethCodeVisIdxKey() {
		IBusModelServerMethodByMethCodeVisIdxKey key = new BusModelJpaServerMethodByMethCodeVisIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaServerMethodByMethCodeVisIdxKey ensureByMethCodeVisIdxKey(IBusModelServerMethodByMethCodeVisIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaServerMethodByMethCodeVisIdxKey) {
			return( (BusModelJpaServerMethodByMethCodeVisIdxKey)key );
		}
		else {
			BusModelJpaServerMethodByMethCodeVisIdxKey mapped = new BusModelJpaServerMethodByMethCodeVisIdxKey();
			mapped.setRequiredCodeVis( key.getRequiredCodeVis() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelServerMethodByMethTableVisIdxKey newByMethTableVisIdxKey() {
		IBusModelServerMethodByMethTableVisIdxKey key = new BusModelJpaServerMethodByMethTableVisIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaServerMethodByMethTableVisIdxKey ensureByMethTableVisIdxKey(IBusModelServerMethodByMethTableVisIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaServerMethodByMethTableVisIdxKey) {
			return( (BusModelJpaServerMethodByMethTableVisIdxKey)key );
		}
		else {
			BusModelJpaServerMethodByMethTableVisIdxKey mapped = new BusModelJpaServerMethodByMethTableVisIdxKey();
			mapped.setRequiredTableId( key.getRequiredTableId() );
			mapped.setRequiredCodeVis( key.getRequiredCodeVis() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelServerMethodByDefSchemaIdxKey newByDefSchemaIdxKey() {
		IBusModelServerMethodByDefSchemaIdxKey key = new BusModelJpaServerMethodByDefSchemaIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaServerMethodByDefSchemaIdxKey ensureByDefSchemaIdxKey(IBusModelServerMethodByDefSchemaIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaServerMethodByDefSchemaIdxKey) {
			return( (BusModelJpaServerMethodByDefSchemaIdxKey)key );
		}
		else {
			BusModelJpaServerMethodByDefSchemaIdxKey mapped = new BusModelJpaServerMethodByDefSchemaIdxKey();
			mapped.setOptionalDefSchemaId( key.getOptionalDefSchemaId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelServerMethod newRec() {
        IBusModelServerMethod rec = new BusModelJpaServerMethod();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaServerMethod ensureRec(IBusModelServerMethod rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof BusModelJpaServerMethod) {
			return( (BusModelJpaServerMethod)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IBusModelServerMethod.CLASS_CODE: {
					BusModelJpaServerMethod mapped = new BusModelJpaServerMethod();
					mapped.set(rec);
					return( mapped ); }
				case IBusModelServerObjFunc.CLASS_CODE: {
					BusModelJpaServerObjFunc mapped = new BusModelJpaServerObjFunc();
					mapped.set((IBusModelServerObjFunc)rec);
					return(mapped); }
				case IBusModelServerProc.CLASS_CODE: {
					BusModelJpaServerProc mapped = new BusModelJpaServerProc();
					mapped.set((IBusModelServerProc)rec);
					return(mapped); }
				case IBusModelServerListFunc.CLASS_CODE: {
					BusModelJpaServerListFunc mapped = new BusModelJpaServerListFunc();
					mapped.set((IBusModelServerListFunc)rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelServerMethod",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelServerMethod");
			}
		}
	}

    @Override
    public IBusModelServerMethodH newHRec() {
        IBusModelServerMethodH hrec = new BusModelJpaServerMethodH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaServerMethodH ensureHRec(IBusModelServerMethodH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof BusModelJpaServerMethodH) {
			return( (BusModelJpaServerMethodH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IBusModelServerMethod.CLASS_CODE: {
					BusModelJpaServerMethodH mapped = new BusModelJpaServerMethodH();
					mapped.set(hrec);
					return( mapped ); }
				case IBusModelServerObjFunc.CLASS_CODE: {
					BusModelJpaServerObjFuncH mapped = new BusModelJpaServerObjFuncH();
					mapped.set((IBusModelServerObjFuncH)hrec);
					return(mapped); }
				case IBusModelServerProc.CLASS_CODE: {
					BusModelJpaServerProcH mapped = new BusModelJpaServerProcH();
					mapped.set((IBusModelServerProcH)hrec);
					return(mapped); }
				case IBusModelServerListFunc.CLASS_CODE: {
					BusModelJpaServerListFuncH mapped = new BusModelJpaServerListFuncH();
					mapped.set((IBusModelServerListFuncH)hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelServerMethod",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelServerMethod");
			}
		}
	}
}
