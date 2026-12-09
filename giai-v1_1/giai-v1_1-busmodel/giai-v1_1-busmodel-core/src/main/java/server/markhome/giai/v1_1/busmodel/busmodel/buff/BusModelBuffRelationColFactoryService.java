
// Description: Java 25 Factory service implementation for RelationCol buffers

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
 *	Java 25 Factory service implementation for RelationCol buffers.
 */
@Service("busmodel11BuffRelationColFactoryService")
public class BusModelBuffRelationColFactoryService
	implements IBusModelRelationColFactory
{
	public BusModelBuffRelationColFactoryService() {
	}

	@Override
	public IBusModelRelationColHPKey newHPKey() {
		IBusModelRelationColHPKey hpkey =
			new BusModelBuffRelationColHPKey();
		return( hpkey );
	}

	public BusModelBuffRelationColHPKey ensureHPKey(IBusModelRelationColHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof BusModelBuffRelationColHPKey) {
			return( (BusModelBuffRelationColHPKey)key );
		}
		else {
			BusModelBuffRelationColHPKey mapped = new BusModelBuffRelationColHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredId( key.getRequiredId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelRelationColByUNameIdxKey newByUNameIdxKey() {
		IBusModelRelationColByUNameIdxKey key =
			new BusModelBuffRelationColByUNameIdxKey();
		return( key );
	}

	public BusModelBuffRelationColByUNameIdxKey ensureByUNameIdxKey(IBusModelRelationColByUNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffRelationColByUNameIdxKey) {
			return( (BusModelBuffRelationColByUNameIdxKey)key );
		}
		else {
			BusModelBuffRelationColByUNameIdxKey mapped = new BusModelBuffRelationColByUNameIdxKey();
			mapped.setRequiredRelationId( key.getRequiredRelationId() );
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

	@Override
	public IBusModelRelationColByRelationIdxKey newByRelationIdxKey() {
		IBusModelRelationColByRelationIdxKey key =
			new BusModelBuffRelationColByRelationIdxKey();
		return( key );
	}

	public BusModelBuffRelationColByRelationIdxKey ensureByRelationIdxKey(IBusModelRelationColByRelationIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffRelationColByRelationIdxKey) {
			return( (BusModelBuffRelationColByRelationIdxKey)key );
		}
		else {
			BusModelBuffRelationColByRelationIdxKey mapped = new BusModelBuffRelationColByRelationIdxKey();
			mapped.setRequiredRelationId( key.getRequiredRelationId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelRelationColByDefSchemaIdxKey newByDefSchemaIdxKey() {
		IBusModelRelationColByDefSchemaIdxKey key =
			new BusModelBuffRelationColByDefSchemaIdxKey();
		return( key );
	}

	public BusModelBuffRelationColByDefSchemaIdxKey ensureByDefSchemaIdxKey(IBusModelRelationColByDefSchemaIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffRelationColByDefSchemaIdxKey) {
			return( (BusModelBuffRelationColByDefSchemaIdxKey)key );
		}
		else {
			BusModelBuffRelationColByDefSchemaIdxKey mapped = new BusModelBuffRelationColByDefSchemaIdxKey();
			mapped.setOptionalDefSchemaId( key.getOptionalDefSchemaId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelRelationColByFromColIdxKey newByFromColIdxKey() {
		IBusModelRelationColByFromColIdxKey key =
			new BusModelBuffRelationColByFromColIdxKey();
		return( key );
	}

	public BusModelBuffRelationColByFromColIdxKey ensureByFromColIdxKey(IBusModelRelationColByFromColIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffRelationColByFromColIdxKey) {
			return( (BusModelBuffRelationColByFromColIdxKey)key );
		}
		else {
			BusModelBuffRelationColByFromColIdxKey mapped = new BusModelBuffRelationColByFromColIdxKey();
			mapped.setRequiredFromColId( key.getRequiredFromColId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelRelationColByToColIdxKey newByToColIdxKey() {
		IBusModelRelationColByToColIdxKey key =
			new BusModelBuffRelationColByToColIdxKey();
		return( key );
	}

	public BusModelBuffRelationColByToColIdxKey ensureByToColIdxKey(IBusModelRelationColByToColIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffRelationColByToColIdxKey) {
			return( (BusModelBuffRelationColByToColIdxKey)key );
		}
		else {
			BusModelBuffRelationColByToColIdxKey mapped = new BusModelBuffRelationColByToColIdxKey();
			mapped.setRequiredToColId( key.getRequiredToColId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelRelationColByPrevIdxKey newByPrevIdxKey() {
		IBusModelRelationColByPrevIdxKey key =
			new BusModelBuffRelationColByPrevIdxKey();
		return( key );
	}

	public BusModelBuffRelationColByPrevIdxKey ensureByPrevIdxKey(IBusModelRelationColByPrevIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffRelationColByPrevIdxKey) {
			return( (BusModelBuffRelationColByPrevIdxKey)key );
		}
		else {
			BusModelBuffRelationColByPrevIdxKey mapped = new BusModelBuffRelationColByPrevIdxKey();
			mapped.setOptionalPrevId( key.getOptionalPrevId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelRelationColByNextIdxKey newByNextIdxKey() {
		IBusModelRelationColByNextIdxKey key =
			new BusModelBuffRelationColByNextIdxKey();
		return( key );
	}

	public BusModelBuffRelationColByNextIdxKey ensureByNextIdxKey(IBusModelRelationColByNextIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffRelationColByNextIdxKey) {
			return( (BusModelBuffRelationColByNextIdxKey)key );
		}
		else {
			BusModelBuffRelationColByNextIdxKey mapped = new BusModelBuffRelationColByNextIdxKey();
			mapped.setOptionalNextId( key.getOptionalNextId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelRelationColByRelPrevIdxKey newByRelPrevIdxKey() {
		IBusModelRelationColByRelPrevIdxKey key =
			new BusModelBuffRelationColByRelPrevIdxKey();
		return( key );
	}

	public BusModelBuffRelationColByRelPrevIdxKey ensureByRelPrevIdxKey(IBusModelRelationColByRelPrevIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffRelationColByRelPrevIdxKey) {
			return( (BusModelBuffRelationColByRelPrevIdxKey)key );
		}
		else {
			BusModelBuffRelationColByRelPrevIdxKey mapped = new BusModelBuffRelationColByRelPrevIdxKey();
			mapped.setRequiredRelationId( key.getRequiredRelationId() );
			mapped.setOptionalPrevId( key.getOptionalPrevId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelRelationColByRelNextIdxKey newByRelNextIdxKey() {
		IBusModelRelationColByRelNextIdxKey key =
			new BusModelBuffRelationColByRelNextIdxKey();
		return( key );
	}

	public BusModelBuffRelationColByRelNextIdxKey ensureByRelNextIdxKey(IBusModelRelationColByRelNextIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffRelationColByRelNextIdxKey) {
			return( (BusModelBuffRelationColByRelNextIdxKey)key );
		}
		else {
			BusModelBuffRelationColByRelNextIdxKey mapped = new BusModelBuffRelationColByRelNextIdxKey();
			mapped.setRequiredRelationId( key.getRequiredRelationId() );
			mapped.setOptionalNextId( key.getOptionalNextId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelRelationCol newRec() {
		IBusModelRelationCol rec =
			new BusModelBuffRelationCol();
		return( rec );
	}

	public BusModelBuffRelationCol ensureRec(IBusModelRelationCol rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof BusModelBuffRelationCol) {
			return ((BusModelBuffRelationCol)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IBusModelRelationCol.CLASS_CODE: {
					BusModelBuffRelationCol mapped = new BusModelBuffRelationCol();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelRelationCol",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelRelationCol");
			}
		}
	}

	@Override
	public IBusModelRelationColH newHRec() {
		IBusModelRelationColH hrec =
			new BusModelBuffRelationColH();
		return( hrec );
	}

	public BusModelBuffRelationColH ensureHRec(IBusModelRelationColH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof BusModelBuffRelationColH) {
			return ((BusModelBuffRelationColH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IBusModelRelationCol.CLASS_CODE: {
					BusModelBuffRelationColH mapped = new BusModelBuffRelationColH();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelRelationCol",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelRelationCol");
			}
		}
	}
}
