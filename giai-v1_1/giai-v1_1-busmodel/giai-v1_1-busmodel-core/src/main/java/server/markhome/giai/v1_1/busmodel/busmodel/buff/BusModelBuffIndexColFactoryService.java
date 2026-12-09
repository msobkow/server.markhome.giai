
// Description: Java 25 Factory service implementation for IndexCol buffers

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
 *	Java 25 Factory service implementation for IndexCol buffers.
 */
@Service("busmodel11BuffIndexColFactoryService")
public class BusModelBuffIndexColFactoryService
	implements IBusModelIndexColFactory
{
	public BusModelBuffIndexColFactoryService() {
	}

	@Override
	public IBusModelIndexColHPKey newHPKey() {
		IBusModelIndexColHPKey hpkey =
			new BusModelBuffIndexColHPKey();
		return( hpkey );
	}

	public BusModelBuffIndexColHPKey ensureHPKey(IBusModelIndexColHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof BusModelBuffIndexColHPKey) {
			return( (BusModelBuffIndexColHPKey)key );
		}
		else {
			BusModelBuffIndexColHPKey mapped = new BusModelBuffIndexColHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredId( key.getRequiredId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelIndexColByUNameIdxKey newByUNameIdxKey() {
		IBusModelIndexColByUNameIdxKey key =
			new BusModelBuffIndexColByUNameIdxKey();
		return( key );
	}

	public BusModelBuffIndexColByUNameIdxKey ensureByUNameIdxKey(IBusModelIndexColByUNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffIndexColByUNameIdxKey) {
			return( (BusModelBuffIndexColByUNameIdxKey)key );
		}
		else {
			BusModelBuffIndexColByUNameIdxKey mapped = new BusModelBuffIndexColByUNameIdxKey();
			mapped.setRequiredIndexId( key.getRequiredIndexId() );
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

	@Override
	public IBusModelIndexColByIndexIdxKey newByIndexIdxKey() {
		IBusModelIndexColByIndexIdxKey key =
			new BusModelBuffIndexColByIndexIdxKey();
		return( key );
	}

	public BusModelBuffIndexColByIndexIdxKey ensureByIndexIdxKey(IBusModelIndexColByIndexIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffIndexColByIndexIdxKey) {
			return( (BusModelBuffIndexColByIndexIdxKey)key );
		}
		else {
			BusModelBuffIndexColByIndexIdxKey mapped = new BusModelBuffIndexColByIndexIdxKey();
			mapped.setRequiredIndexId( key.getRequiredIndexId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelIndexColByDefSchemaIdxKey newByDefSchemaIdxKey() {
		IBusModelIndexColByDefSchemaIdxKey key =
			new BusModelBuffIndexColByDefSchemaIdxKey();
		return( key );
	}

	public BusModelBuffIndexColByDefSchemaIdxKey ensureByDefSchemaIdxKey(IBusModelIndexColByDefSchemaIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffIndexColByDefSchemaIdxKey) {
			return( (BusModelBuffIndexColByDefSchemaIdxKey)key );
		}
		else {
			BusModelBuffIndexColByDefSchemaIdxKey mapped = new BusModelBuffIndexColByDefSchemaIdxKey();
			mapped.setOptionalDefSchemaId( key.getOptionalDefSchemaId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelIndexColByColIdxKey newByColIdxKey() {
		IBusModelIndexColByColIdxKey key =
			new BusModelBuffIndexColByColIdxKey();
		return( key );
	}

	public BusModelBuffIndexColByColIdxKey ensureByColIdxKey(IBusModelIndexColByColIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffIndexColByColIdxKey) {
			return( (BusModelBuffIndexColByColIdxKey)key );
		}
		else {
			BusModelBuffIndexColByColIdxKey mapped = new BusModelBuffIndexColByColIdxKey();
			mapped.setRequiredColumnId( key.getRequiredColumnId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelIndexColByPrevIdxKey newByPrevIdxKey() {
		IBusModelIndexColByPrevIdxKey key =
			new BusModelBuffIndexColByPrevIdxKey();
		return( key );
	}

	public BusModelBuffIndexColByPrevIdxKey ensureByPrevIdxKey(IBusModelIndexColByPrevIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffIndexColByPrevIdxKey) {
			return( (BusModelBuffIndexColByPrevIdxKey)key );
		}
		else {
			BusModelBuffIndexColByPrevIdxKey mapped = new BusModelBuffIndexColByPrevIdxKey();
			mapped.setOptionalPrevId( key.getOptionalPrevId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelIndexColByNextIdxKey newByNextIdxKey() {
		IBusModelIndexColByNextIdxKey key =
			new BusModelBuffIndexColByNextIdxKey();
		return( key );
	}

	public BusModelBuffIndexColByNextIdxKey ensureByNextIdxKey(IBusModelIndexColByNextIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffIndexColByNextIdxKey) {
			return( (BusModelBuffIndexColByNextIdxKey)key );
		}
		else {
			BusModelBuffIndexColByNextIdxKey mapped = new BusModelBuffIndexColByNextIdxKey();
			mapped.setOptionalNextId( key.getOptionalNextId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelIndexColByIdxPrevIdxKey newByIdxPrevIdxKey() {
		IBusModelIndexColByIdxPrevIdxKey key =
			new BusModelBuffIndexColByIdxPrevIdxKey();
		return( key );
	}

	public BusModelBuffIndexColByIdxPrevIdxKey ensureByIdxPrevIdxKey(IBusModelIndexColByIdxPrevIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffIndexColByIdxPrevIdxKey) {
			return( (BusModelBuffIndexColByIdxPrevIdxKey)key );
		}
		else {
			BusModelBuffIndexColByIdxPrevIdxKey mapped = new BusModelBuffIndexColByIdxPrevIdxKey();
			mapped.setRequiredIndexId( key.getRequiredIndexId() );
			mapped.setOptionalPrevId( key.getOptionalPrevId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelIndexColByIdxNextIdxKey newByIdxNextIdxKey() {
		IBusModelIndexColByIdxNextIdxKey key =
			new BusModelBuffIndexColByIdxNextIdxKey();
		return( key );
	}

	public BusModelBuffIndexColByIdxNextIdxKey ensureByIdxNextIdxKey(IBusModelIndexColByIdxNextIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffIndexColByIdxNextIdxKey) {
			return( (BusModelBuffIndexColByIdxNextIdxKey)key );
		}
		else {
			BusModelBuffIndexColByIdxNextIdxKey mapped = new BusModelBuffIndexColByIdxNextIdxKey();
			mapped.setRequiredIndexId( key.getRequiredIndexId() );
			mapped.setOptionalNextId( key.getOptionalNextId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelIndexCol newRec() {
		IBusModelIndexCol rec =
			new BusModelBuffIndexCol();
		return( rec );
	}

	public BusModelBuffIndexCol ensureRec(IBusModelIndexCol rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof BusModelBuffIndexCol) {
			return ((BusModelBuffIndexCol)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IBusModelIndexCol.CLASS_CODE: {
					BusModelBuffIndexCol mapped = new BusModelBuffIndexCol();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelIndexCol",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelIndexCol");
			}
		}
	}

	@Override
	public IBusModelIndexColH newHRec() {
		IBusModelIndexColH hrec =
			new BusModelBuffIndexColH();
		return( hrec );
	}

	public BusModelBuffIndexColH ensureHRec(IBusModelIndexColH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof BusModelBuffIndexColH) {
			return ((BusModelBuffIndexColH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IBusModelIndexCol.CLASS_CODE: {
					BusModelBuffIndexColH mapped = new BusModelBuffIndexColH();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelIndexCol",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelIndexCol");
			}
		}
	}
}
