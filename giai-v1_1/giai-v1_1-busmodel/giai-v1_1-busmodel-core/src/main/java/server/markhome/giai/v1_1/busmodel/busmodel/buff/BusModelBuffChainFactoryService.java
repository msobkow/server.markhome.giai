
// Description: Java 25 Factory service implementation for Chain buffers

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
 *	Java 25 Factory service implementation for Chain buffers.
 */
@Service("busmodel11BuffChainFactoryService")
public class BusModelBuffChainFactoryService
	implements IBusModelChainFactory
{
	public BusModelBuffChainFactoryService() {
	}

	@Override
	public IBusModelChainHPKey newHPKey() {
		IBusModelChainHPKey hpkey =
			new BusModelBuffChainHPKey();
		return( hpkey );
	}

	public BusModelBuffChainHPKey ensureHPKey(IBusModelChainHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof BusModelBuffChainHPKey) {
			return( (BusModelBuffChainHPKey)key );
		}
		else {
			BusModelBuffChainHPKey mapped = new BusModelBuffChainHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredId( key.getRequiredId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelChainByChainTableIdxKey newByChainTableIdxKey() {
		IBusModelChainByChainTableIdxKey key =
			new BusModelBuffChainByChainTableIdxKey();
		return( key );
	}

	public BusModelBuffChainByChainTableIdxKey ensureByChainTableIdxKey(IBusModelChainByChainTableIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffChainByChainTableIdxKey) {
			return( (BusModelBuffChainByChainTableIdxKey)key );
		}
		else {
			BusModelBuffChainByChainTableIdxKey mapped = new BusModelBuffChainByChainTableIdxKey();
			mapped.setRequiredTableId( key.getRequiredTableId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelChainByDefSchemaIdxKey newByDefSchemaIdxKey() {
		IBusModelChainByDefSchemaIdxKey key =
			new BusModelBuffChainByDefSchemaIdxKey();
		return( key );
	}

	public BusModelBuffChainByDefSchemaIdxKey ensureByDefSchemaIdxKey(IBusModelChainByDefSchemaIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffChainByDefSchemaIdxKey) {
			return( (BusModelBuffChainByDefSchemaIdxKey)key );
		}
		else {
			BusModelBuffChainByDefSchemaIdxKey mapped = new BusModelBuffChainByDefSchemaIdxKey();
			mapped.setOptionalDefSchemaId( key.getOptionalDefSchemaId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelChainByUNameIdxKey newByUNameIdxKey() {
		IBusModelChainByUNameIdxKey key =
			new BusModelBuffChainByUNameIdxKey();
		return( key );
	}

	public BusModelBuffChainByUNameIdxKey ensureByUNameIdxKey(IBusModelChainByUNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffChainByUNameIdxKey) {
			return( (BusModelBuffChainByUNameIdxKey)key );
		}
		else {
			BusModelBuffChainByUNameIdxKey mapped = new BusModelBuffChainByUNameIdxKey();
			mapped.setRequiredTableId( key.getRequiredTableId() );
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

	@Override
	public IBusModelChainByPrevRelIdxKey newByPrevRelIdxKey() {
		IBusModelChainByPrevRelIdxKey key =
			new BusModelBuffChainByPrevRelIdxKey();
		return( key );
	}

	public BusModelBuffChainByPrevRelIdxKey ensureByPrevRelIdxKey(IBusModelChainByPrevRelIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffChainByPrevRelIdxKey) {
			return( (BusModelBuffChainByPrevRelIdxKey)key );
		}
		else {
			BusModelBuffChainByPrevRelIdxKey mapped = new BusModelBuffChainByPrevRelIdxKey();
			mapped.setRequiredPrevRelationId( key.getRequiredPrevRelationId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelChainByNextRelIdxKey newByNextRelIdxKey() {
		IBusModelChainByNextRelIdxKey key =
			new BusModelBuffChainByNextRelIdxKey();
		return( key );
	}

	public BusModelBuffChainByNextRelIdxKey ensureByNextRelIdxKey(IBusModelChainByNextRelIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffChainByNextRelIdxKey) {
			return( (BusModelBuffChainByNextRelIdxKey)key );
		}
		else {
			BusModelBuffChainByNextRelIdxKey mapped = new BusModelBuffChainByNextRelIdxKey();
			mapped.setRequiredNextRelationId( key.getRequiredNextRelationId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelChain newRec() {
		IBusModelChain rec =
			new BusModelBuffChain();
		return( rec );
	}

	public BusModelBuffChain ensureRec(IBusModelChain rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof BusModelBuffChain) {
			return ((BusModelBuffChain)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IBusModelChain.CLASS_CODE: {
					BusModelBuffChain mapped = new BusModelBuffChain();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelChain",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelChain");
			}
		}
	}

	@Override
	public IBusModelChainH newHRec() {
		IBusModelChainH hrec =
			new BusModelBuffChainH();
		return( hrec );
	}

	public BusModelBuffChainH ensureHRec(IBusModelChainH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof BusModelBuffChainH) {
			return ((BusModelBuffChainH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IBusModelChain.CLASS_CODE: {
					BusModelBuffChainH mapped = new BusModelBuffChainH();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelChain",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelChain");
			}
		}
	}
}
