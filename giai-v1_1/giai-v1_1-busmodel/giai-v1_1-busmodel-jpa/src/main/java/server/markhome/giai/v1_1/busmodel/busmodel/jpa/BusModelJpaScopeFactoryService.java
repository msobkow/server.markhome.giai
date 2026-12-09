
// Description: Java 25 Factory service implementation for Scope JPA objects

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
 *	Java 25 Factory service implementation for Scope JPA objects.
 */
public class BusModelJpaScopeFactoryService
    implements IBusModelScopeFactory
{
    public BusModelJpaScopeFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelScopeHPKey newHPKey() {
        IBusModelScopeHPKey hpkey = new BusModelJpaScopeHPKey();
        return( hpkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaScopeHPKey ensureHPKey(IBusModelScopeHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof BusModelJpaScopeHPKey) {
			return( (BusModelJpaScopeHPKey)key );
		}
		else {
			BusModelJpaScopeHPKey mapped = new BusModelJpaScopeHPKey();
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
    public IBusModelScopeByTenantIdxKey newByTenantIdxKey() {
		IBusModelScopeByTenantIdxKey key = new BusModelJpaScopeByTenantIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaScopeByTenantIdxKey ensureByTenantIdxKey(IBusModelScopeByTenantIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelJpaScopeByTenantIdxKey) {
			return( (BusModelJpaScopeByTenantIdxKey)key );
		}
		else {
			BusModelJpaScopeByTenantIdxKey mapped = new BusModelJpaScopeByTenantIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
    public IBusModelScope newRec() {
        IBusModelScope rec = new BusModelJpaScope();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaScope ensureRec(IBusModelScope rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof BusModelJpaScope) {
			return( (BusModelJpaScope)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IBusModelScope.CLASS_CODE: {
					BusModelJpaScope mapped = new BusModelJpaScope();
					mapped.set(rec);
					return( mapped ); }
				case IBusModelSchemaDef.CLASS_CODE: {
					BusModelJpaSchemaDef mapped = new BusModelJpaSchemaDef();
					mapped.set((IBusModelSchemaDef)rec);
					return(mapped); }
				case IBusModelSchemaRef.CLASS_CODE: {
					BusModelJpaSchemaRef mapped = new BusModelJpaSchemaRef();
					mapped.set((IBusModelSchemaRef)rec);
					return(mapped); }
				case IBusModelServerMethod.CLASS_CODE: {
					BusModelJpaServerMethod mapped = new BusModelJpaServerMethod();
					mapped.set((IBusModelServerMethod)rec);
					return(mapped); }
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
				case IBusModelTable.CLASS_CODE: {
					BusModelJpaTable mapped = new BusModelJpaTable();
					mapped.set((IBusModelTable)rec);
					return(mapped); }
				case IBusModelClearDep.CLASS_CODE: {
					BusModelJpaClearDep mapped = new BusModelJpaClearDep();
					mapped.set((IBusModelClearDep)rec);
					return(mapped); }
				case IBusModelClearSubDep1.CLASS_CODE: {
					BusModelJpaClearSubDep1 mapped = new BusModelJpaClearSubDep1();
					mapped.set((IBusModelClearSubDep1)rec);
					return(mapped); }
				case IBusModelClearSubDep2.CLASS_CODE: {
					BusModelJpaClearSubDep2 mapped = new BusModelJpaClearSubDep2();
					mapped.set((IBusModelClearSubDep2)rec);
					return(mapped); }
				case IBusModelClearSubDep3.CLASS_CODE: {
					BusModelJpaClearSubDep3 mapped = new BusModelJpaClearSubDep3();
					mapped.set((IBusModelClearSubDep3)rec);
					return(mapped); }
				case IBusModelClearTopDep.CLASS_CODE: {
					BusModelJpaClearTopDep mapped = new BusModelJpaClearTopDep();
					mapped.set((IBusModelClearTopDep)rec);
					return(mapped); }
				case IBusModelDelDep.CLASS_CODE: {
					BusModelJpaDelDep mapped = new BusModelJpaDelDep();
					mapped.set((IBusModelDelDep)rec);
					return(mapped); }
				case IBusModelDelSubDep1.CLASS_CODE: {
					BusModelJpaDelSubDep1 mapped = new BusModelJpaDelSubDep1();
					mapped.set((IBusModelDelSubDep1)rec);
					return(mapped); }
				case IBusModelDelSubDep2.CLASS_CODE: {
					BusModelJpaDelSubDep2 mapped = new BusModelJpaDelSubDep2();
					mapped.set((IBusModelDelSubDep2)rec);
					return(mapped); }
				case IBusModelDelSubDep3.CLASS_CODE: {
					BusModelJpaDelSubDep3 mapped = new BusModelJpaDelSubDep3();
					mapped.set((IBusModelDelSubDep3)rec);
					return(mapped); }
				case IBusModelDelTopDep.CLASS_CODE: {
					BusModelJpaDelTopDep mapped = new BusModelJpaDelTopDep();
					mapped.set((IBusModelDelTopDep)rec);
					return(mapped); }
				case IBusModelIndex.CLASS_CODE: {
					BusModelJpaIndex mapped = new BusModelJpaIndex();
					mapped.set((IBusModelIndex)rec);
					return(mapped); }
				case IBusModelPopDep.CLASS_CODE: {
					BusModelJpaPopDep mapped = new BusModelJpaPopDep();
					mapped.set((IBusModelPopDep)rec);
					return(mapped); }
				case IBusModelPopSubDep1.CLASS_CODE: {
					BusModelJpaPopSubDep1 mapped = new BusModelJpaPopSubDep1();
					mapped.set((IBusModelPopSubDep1)rec);
					return(mapped); }
				case IBusModelPopSubDep2.CLASS_CODE: {
					BusModelJpaPopSubDep2 mapped = new BusModelJpaPopSubDep2();
					mapped.set((IBusModelPopSubDep2)rec);
					return(mapped); }
				case IBusModelPopSubDep3.CLASS_CODE: {
					BusModelJpaPopSubDep3 mapped = new BusModelJpaPopSubDep3();
					mapped.set((IBusModelPopSubDep3)rec);
					return(mapped); }
				case IBusModelPopTopDep.CLASS_CODE: {
					BusModelJpaPopTopDep mapped = new BusModelJpaPopTopDep();
					mapped.set((IBusModelPopTopDep)rec);
					return(mapped); }
				case IBusModelRelation.CLASS_CODE: {
					BusModelJpaRelation mapped = new BusModelJpaRelation();
					mapped.set((IBusModelRelation)rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelScope",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelScope");
			}
		}
	}

    @Override
    public IBusModelScopeH newHRec() {
        IBusModelScopeH hrec = new BusModelJpaScopeH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaScopeH ensureHRec(IBusModelScopeH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof BusModelJpaScopeH) {
			return( (BusModelJpaScopeH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IBusModelScope.CLASS_CODE: {
					BusModelJpaScopeH mapped = new BusModelJpaScopeH();
					mapped.set(hrec);
					return( mapped ); }
				case IBusModelSchemaDef.CLASS_CODE: {
					BusModelJpaSchemaDefH mapped = new BusModelJpaSchemaDefH();
					mapped.set((IBusModelSchemaDefH)hrec);
					return(mapped); }
				case IBusModelSchemaRef.CLASS_CODE: {
					BusModelJpaSchemaRefH mapped = new BusModelJpaSchemaRefH();
					mapped.set((IBusModelSchemaRefH)hrec);
					return(mapped); }
				case IBusModelServerMethod.CLASS_CODE: {
					BusModelJpaServerMethodH mapped = new BusModelJpaServerMethodH();
					mapped.set((IBusModelServerMethodH)hrec);
					return(mapped); }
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
				case IBusModelTable.CLASS_CODE: {
					BusModelJpaTableH mapped = new BusModelJpaTableH();
					mapped.set((IBusModelTableH)hrec);
					return(mapped); }
				case IBusModelClearDep.CLASS_CODE: {
					BusModelJpaClearDepH mapped = new BusModelJpaClearDepH();
					mapped.set((IBusModelClearDepH)hrec);
					return(mapped); }
				case IBusModelClearSubDep1.CLASS_CODE: {
					BusModelJpaClearSubDep1H mapped = new BusModelJpaClearSubDep1H();
					mapped.set((IBusModelClearSubDep1H)hrec);
					return(mapped); }
				case IBusModelClearSubDep2.CLASS_CODE: {
					BusModelJpaClearSubDep2H mapped = new BusModelJpaClearSubDep2H();
					mapped.set((IBusModelClearSubDep2H)hrec);
					return(mapped); }
				case IBusModelClearSubDep3.CLASS_CODE: {
					BusModelJpaClearSubDep3H mapped = new BusModelJpaClearSubDep3H();
					mapped.set((IBusModelClearSubDep3H)hrec);
					return(mapped); }
				case IBusModelClearTopDep.CLASS_CODE: {
					BusModelJpaClearTopDepH mapped = new BusModelJpaClearTopDepH();
					mapped.set((IBusModelClearTopDepH)hrec);
					return(mapped); }
				case IBusModelDelDep.CLASS_CODE: {
					BusModelJpaDelDepH mapped = new BusModelJpaDelDepH();
					mapped.set((IBusModelDelDepH)hrec);
					return(mapped); }
				case IBusModelDelSubDep1.CLASS_CODE: {
					BusModelJpaDelSubDep1H mapped = new BusModelJpaDelSubDep1H();
					mapped.set((IBusModelDelSubDep1H)hrec);
					return(mapped); }
				case IBusModelDelSubDep2.CLASS_CODE: {
					BusModelJpaDelSubDep2H mapped = new BusModelJpaDelSubDep2H();
					mapped.set((IBusModelDelSubDep2H)hrec);
					return(mapped); }
				case IBusModelDelSubDep3.CLASS_CODE: {
					BusModelJpaDelSubDep3H mapped = new BusModelJpaDelSubDep3H();
					mapped.set((IBusModelDelSubDep3H)hrec);
					return(mapped); }
				case IBusModelDelTopDep.CLASS_CODE: {
					BusModelJpaDelTopDepH mapped = new BusModelJpaDelTopDepH();
					mapped.set((IBusModelDelTopDepH)hrec);
					return(mapped); }
				case IBusModelIndex.CLASS_CODE: {
					BusModelJpaIndexH mapped = new BusModelJpaIndexH();
					mapped.set((IBusModelIndexH)hrec);
					return(mapped); }
				case IBusModelPopDep.CLASS_CODE: {
					BusModelJpaPopDepH mapped = new BusModelJpaPopDepH();
					mapped.set((IBusModelPopDepH)hrec);
					return(mapped); }
				case IBusModelPopSubDep1.CLASS_CODE: {
					BusModelJpaPopSubDep1H mapped = new BusModelJpaPopSubDep1H();
					mapped.set((IBusModelPopSubDep1H)hrec);
					return(mapped); }
				case IBusModelPopSubDep2.CLASS_CODE: {
					BusModelJpaPopSubDep2H mapped = new BusModelJpaPopSubDep2H();
					mapped.set((IBusModelPopSubDep2H)hrec);
					return(mapped); }
				case IBusModelPopSubDep3.CLASS_CODE: {
					BusModelJpaPopSubDep3H mapped = new BusModelJpaPopSubDep3H();
					mapped.set((IBusModelPopSubDep3H)hrec);
					return(mapped); }
				case IBusModelPopTopDep.CLASS_CODE: {
					BusModelJpaPopTopDepH mapped = new BusModelJpaPopTopDepH();
					mapped.set((IBusModelPopTopDepH)hrec);
					return(mapped); }
				case IBusModelRelation.CLASS_CODE: {
					BusModelJpaRelationH mapped = new BusModelJpaRelationH();
					mapped.set((IBusModelRelationH)hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelScope",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelScope");
			}
		}
	}
}
