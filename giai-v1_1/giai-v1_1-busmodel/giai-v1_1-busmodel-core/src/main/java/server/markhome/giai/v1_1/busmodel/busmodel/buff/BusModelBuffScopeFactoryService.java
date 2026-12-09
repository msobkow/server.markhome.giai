
// Description: Java 25 Factory service implementation for Scope buffers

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

package server.markhome.giai.v1_1.busmodel.busmodel.buff;

import java.lang.reflect.*;
import java.net.*;
import java.rmi.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.CFXmlUtil;
import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.internet.internetpub.*;
import server.markhome.giai.v1_1.fractal.gikbpub.*;
import server.markhome.giai.v1_1.busmodel.busmodelpub.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.fractal.gikbpubobj.*;
import server.markhome.giai.v1_1.busmodel.busmodelpubobj.*;
import server.markhome.giai.v1_1.busmodel.busmodelprot.*;
import server.markhome.giai.v1_1.busmodel.busmodelprotobj.*;
import server.markhome.giai.v1_1.busmodel.busmodel.*;
import server.markhome.giai.v1_1.busmodel.busmodelobj.*;

/*
 *	Java 25 Factory service implementation for Scope buffers.
 */
@Service("busmodel11BuffScopeFactoryService")
public class BusModelBuffScopeFactoryService
	implements IBusModelScopeFactory
{
	public BusModelBuffScopeFactoryService() {
	}

	@Override
	public IBusModelScopeHPKey newHPKey() {
		IBusModelScopeHPKey hpkey =
			new BusModelBuffScopeHPKey();
		return( hpkey );
	}

	public BusModelBuffScopeHPKey ensureHPKey(IBusModelScopeHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof BusModelBuffScopeHPKey) {
			return( (BusModelBuffScopeHPKey)key );
		}
		else {
			BusModelBuffScopeHPKey mapped = new BusModelBuffScopeHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredId( key.getRequiredId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelScopeByTenantIdxKey newByTenantIdxKey() {
		IBusModelScopeByTenantIdxKey key =
			new BusModelBuffScopeByTenantIdxKey();
		return( key );
	}

	public BusModelBuffScopeByTenantIdxKey ensureByTenantIdxKey(IBusModelScopeByTenantIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffScopeByTenantIdxKey) {
			return( (BusModelBuffScopeByTenantIdxKey)key );
		}
		else {
			BusModelBuffScopeByTenantIdxKey mapped = new BusModelBuffScopeByTenantIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelScope newRec() {
		IBusModelScope rec =
			new BusModelBuffScope();
		return( rec );
	}

	public BusModelBuffScope ensureRec(IBusModelScope rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof BusModelBuffScope) {
			return ((BusModelBuffScope)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IBusModelScope.CLASS_CODE: {
					BusModelBuffScope mapped = new BusModelBuffScope();
					mapped.set(rec);
					return(mapped); }
				case IBusModelSchemaDef.CLASS_CODE: {
					BusModelBuffSchemaDef mapped = new BusModelBuffSchemaDef();
					mapped.set((IBusModelSchemaDef)rec);
					return(mapped); }
				case IBusModelSchemaRef.CLASS_CODE: {
					BusModelBuffSchemaRef mapped = new BusModelBuffSchemaRef();
					mapped.set((IBusModelSchemaRef)rec);
					return(mapped); }
				case IBusModelServerMethod.CLASS_CODE: {
					BusModelBuffServerMethod mapped = new BusModelBuffServerMethod();
					mapped.set((IBusModelServerMethod)rec);
					return(mapped); }
				case IBusModelServerObjFunc.CLASS_CODE: {
					BusModelBuffServerObjFunc mapped = new BusModelBuffServerObjFunc();
					mapped.set((IBusModelServerObjFunc)rec);
					return(mapped); }
				case IBusModelServerProc.CLASS_CODE: {
					BusModelBuffServerProc mapped = new BusModelBuffServerProc();
					mapped.set((IBusModelServerProc)rec);
					return(mapped); }
				case IBusModelServerListFunc.CLASS_CODE: {
					BusModelBuffServerListFunc mapped = new BusModelBuffServerListFunc();
					mapped.set((IBusModelServerListFunc)rec);
					return(mapped); }
				case IBusModelTable.CLASS_CODE: {
					BusModelBuffTable mapped = new BusModelBuffTable();
					mapped.set((IBusModelTable)rec);
					return(mapped); }
				case IBusModelClearDep.CLASS_CODE: {
					BusModelBuffClearDep mapped = new BusModelBuffClearDep();
					mapped.set((IBusModelClearDep)rec);
					return(mapped); }
				case IBusModelClearSubDep1.CLASS_CODE: {
					BusModelBuffClearSubDep1 mapped = new BusModelBuffClearSubDep1();
					mapped.set((IBusModelClearSubDep1)rec);
					return(mapped); }
				case IBusModelClearSubDep2.CLASS_CODE: {
					BusModelBuffClearSubDep2 mapped = new BusModelBuffClearSubDep2();
					mapped.set((IBusModelClearSubDep2)rec);
					return(mapped); }
				case IBusModelClearSubDep3.CLASS_CODE: {
					BusModelBuffClearSubDep3 mapped = new BusModelBuffClearSubDep3();
					mapped.set((IBusModelClearSubDep3)rec);
					return(mapped); }
				case IBusModelClearTopDep.CLASS_CODE: {
					BusModelBuffClearTopDep mapped = new BusModelBuffClearTopDep();
					mapped.set((IBusModelClearTopDep)rec);
					return(mapped); }
				case IBusModelDelDep.CLASS_CODE: {
					BusModelBuffDelDep mapped = new BusModelBuffDelDep();
					mapped.set((IBusModelDelDep)rec);
					return(mapped); }
				case IBusModelDelSubDep1.CLASS_CODE: {
					BusModelBuffDelSubDep1 mapped = new BusModelBuffDelSubDep1();
					mapped.set((IBusModelDelSubDep1)rec);
					return(mapped); }
				case IBusModelDelSubDep2.CLASS_CODE: {
					BusModelBuffDelSubDep2 mapped = new BusModelBuffDelSubDep2();
					mapped.set((IBusModelDelSubDep2)rec);
					return(mapped); }
				case IBusModelDelSubDep3.CLASS_CODE: {
					BusModelBuffDelSubDep3 mapped = new BusModelBuffDelSubDep3();
					mapped.set((IBusModelDelSubDep3)rec);
					return(mapped); }
				case IBusModelDelTopDep.CLASS_CODE: {
					BusModelBuffDelTopDep mapped = new BusModelBuffDelTopDep();
					mapped.set((IBusModelDelTopDep)rec);
					return(mapped); }
				case IBusModelIndex.CLASS_CODE: {
					BusModelBuffIndex mapped = new BusModelBuffIndex();
					mapped.set((IBusModelIndex)rec);
					return(mapped); }
				case IBusModelPopDep.CLASS_CODE: {
					BusModelBuffPopDep mapped = new BusModelBuffPopDep();
					mapped.set((IBusModelPopDep)rec);
					return(mapped); }
				case IBusModelPopSubDep1.CLASS_CODE: {
					BusModelBuffPopSubDep1 mapped = new BusModelBuffPopSubDep1();
					mapped.set((IBusModelPopSubDep1)rec);
					return(mapped); }
				case IBusModelPopSubDep2.CLASS_CODE: {
					BusModelBuffPopSubDep2 mapped = new BusModelBuffPopSubDep2();
					mapped.set((IBusModelPopSubDep2)rec);
					return(mapped); }
				case IBusModelPopSubDep3.CLASS_CODE: {
					BusModelBuffPopSubDep3 mapped = new BusModelBuffPopSubDep3();
					mapped.set((IBusModelPopSubDep3)rec);
					return(mapped); }
				case IBusModelPopTopDep.CLASS_CODE: {
					BusModelBuffPopTopDep mapped = new BusModelBuffPopTopDep();
					mapped.set((IBusModelPopTopDep)rec);
					return(mapped); }
				case IBusModelRelation.CLASS_CODE: {
					BusModelBuffRelation mapped = new BusModelBuffRelation();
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
		IBusModelScopeH hrec =
			new BusModelBuffScopeH();
		return( hrec );
	}

	public BusModelBuffScopeH ensureHRec(IBusModelScopeH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof BusModelBuffScopeH) {
			return ((BusModelBuffScopeH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IBusModelScope.CLASS_CODE: {
					BusModelBuffScopeH mapped = new BusModelBuffScopeH();
					mapped.set(hrec);
					return(mapped); }
				case IBusModelSchemaDef.CLASS_CODE: {
					BusModelBuffSchemaDefH mapped = new BusModelBuffSchemaDefH();
					mapped.set((IBusModelSchemaDefH)hrec);
					return(mapped); }
				case IBusModelSchemaRef.CLASS_CODE: {
					BusModelBuffSchemaRefH mapped = new BusModelBuffSchemaRefH();
					mapped.set((IBusModelSchemaRefH)hrec);
					return(mapped); }
				case IBusModelServerMethod.CLASS_CODE: {
					BusModelBuffServerMethodH mapped = new BusModelBuffServerMethodH();
					mapped.set((IBusModelServerMethodH)hrec);
					return(mapped); }
				case IBusModelServerObjFunc.CLASS_CODE: {
					BusModelBuffServerObjFuncH mapped = new BusModelBuffServerObjFuncH();
					mapped.set((IBusModelServerObjFuncH)hrec);
					return(mapped); }
				case IBusModelServerProc.CLASS_CODE: {
					BusModelBuffServerProcH mapped = new BusModelBuffServerProcH();
					mapped.set((IBusModelServerProcH)hrec);
					return(mapped); }
				case IBusModelServerListFunc.CLASS_CODE: {
					BusModelBuffServerListFuncH mapped = new BusModelBuffServerListFuncH();
					mapped.set((IBusModelServerListFuncH)hrec);
					return(mapped); }
				case IBusModelTable.CLASS_CODE: {
					BusModelBuffTableH mapped = new BusModelBuffTableH();
					mapped.set((IBusModelTableH)hrec);
					return(mapped); }
				case IBusModelClearDep.CLASS_CODE: {
					BusModelBuffClearDepH mapped = new BusModelBuffClearDepH();
					mapped.set((IBusModelClearDepH)hrec);
					return(mapped); }
				case IBusModelClearSubDep1.CLASS_CODE: {
					BusModelBuffClearSubDep1H mapped = new BusModelBuffClearSubDep1H();
					mapped.set((IBusModelClearSubDep1H)hrec);
					return(mapped); }
				case IBusModelClearSubDep2.CLASS_CODE: {
					BusModelBuffClearSubDep2H mapped = new BusModelBuffClearSubDep2H();
					mapped.set((IBusModelClearSubDep2H)hrec);
					return(mapped); }
				case IBusModelClearSubDep3.CLASS_CODE: {
					BusModelBuffClearSubDep3H mapped = new BusModelBuffClearSubDep3H();
					mapped.set((IBusModelClearSubDep3H)hrec);
					return(mapped); }
				case IBusModelClearTopDep.CLASS_CODE: {
					BusModelBuffClearTopDepH mapped = new BusModelBuffClearTopDepH();
					mapped.set((IBusModelClearTopDepH)hrec);
					return(mapped); }
				case IBusModelDelDep.CLASS_CODE: {
					BusModelBuffDelDepH mapped = new BusModelBuffDelDepH();
					mapped.set((IBusModelDelDepH)hrec);
					return(mapped); }
				case IBusModelDelSubDep1.CLASS_CODE: {
					BusModelBuffDelSubDep1H mapped = new BusModelBuffDelSubDep1H();
					mapped.set((IBusModelDelSubDep1H)hrec);
					return(mapped); }
				case IBusModelDelSubDep2.CLASS_CODE: {
					BusModelBuffDelSubDep2H mapped = new BusModelBuffDelSubDep2H();
					mapped.set((IBusModelDelSubDep2H)hrec);
					return(mapped); }
				case IBusModelDelSubDep3.CLASS_CODE: {
					BusModelBuffDelSubDep3H mapped = new BusModelBuffDelSubDep3H();
					mapped.set((IBusModelDelSubDep3H)hrec);
					return(mapped); }
				case IBusModelDelTopDep.CLASS_CODE: {
					BusModelBuffDelTopDepH mapped = new BusModelBuffDelTopDepH();
					mapped.set((IBusModelDelTopDepH)hrec);
					return(mapped); }
				case IBusModelIndex.CLASS_CODE: {
					BusModelBuffIndexH mapped = new BusModelBuffIndexH();
					mapped.set((IBusModelIndexH)hrec);
					return(mapped); }
				case IBusModelPopDep.CLASS_CODE: {
					BusModelBuffPopDepH mapped = new BusModelBuffPopDepH();
					mapped.set((IBusModelPopDepH)hrec);
					return(mapped); }
				case IBusModelPopSubDep1.CLASS_CODE: {
					BusModelBuffPopSubDep1H mapped = new BusModelBuffPopSubDep1H();
					mapped.set((IBusModelPopSubDep1H)hrec);
					return(mapped); }
				case IBusModelPopSubDep2.CLASS_CODE: {
					BusModelBuffPopSubDep2H mapped = new BusModelBuffPopSubDep2H();
					mapped.set((IBusModelPopSubDep2H)hrec);
					return(mapped); }
				case IBusModelPopSubDep3.CLASS_CODE: {
					BusModelBuffPopSubDep3H mapped = new BusModelBuffPopSubDep3H();
					mapped.set((IBusModelPopSubDep3H)hrec);
					return(mapped); }
				case IBusModelPopTopDep.CLASS_CODE: {
					BusModelBuffPopTopDepH mapped = new BusModelBuffPopTopDepH();
					mapped.set((IBusModelPopTopDepH)hrec);
					return(mapped); }
				case IBusModelRelation.CLASS_CODE: {
					BusModelBuffRelationH mapped = new BusModelBuffRelationH();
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
