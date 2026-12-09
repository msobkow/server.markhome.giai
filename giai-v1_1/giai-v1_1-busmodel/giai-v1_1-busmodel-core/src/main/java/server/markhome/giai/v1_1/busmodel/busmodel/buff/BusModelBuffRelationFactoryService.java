
// Description: Java 25 Factory service implementation for Relation buffers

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
 *	Java 25 Factory service implementation for Relation buffers.
 */
@Service("busmodel11BuffRelationFactoryService")
public class BusModelBuffRelationFactoryService
	implements IBusModelRelationFactory
{
	public BusModelBuffRelationFactoryService() {
	}

	@Override
	public IBusModelRelationByUNameIdxKey newByUNameIdxKey() {
		IBusModelRelationByUNameIdxKey key =
			new BusModelBuffRelationByUNameIdxKey();
		return( key );
	}

	public BusModelBuffRelationByUNameIdxKey ensureByUNameIdxKey(IBusModelRelationByUNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffRelationByUNameIdxKey) {
			return( (BusModelBuffRelationByUNameIdxKey)key );
		}
		else {
			BusModelBuffRelationByUNameIdxKey mapped = new BusModelBuffRelationByUNameIdxKey();
			mapped.setRequiredTableId( key.getRequiredTableId() );
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

	@Override
	public IBusModelRelationByRelTableIdxKey newByRelTableIdxKey() {
		IBusModelRelationByRelTableIdxKey key =
			new BusModelBuffRelationByRelTableIdxKey();
		return( key );
	}

	public BusModelBuffRelationByRelTableIdxKey ensureByRelTableIdxKey(IBusModelRelationByRelTableIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffRelationByRelTableIdxKey) {
			return( (BusModelBuffRelationByRelTableIdxKey)key );
		}
		else {
			BusModelBuffRelationByRelTableIdxKey mapped = new BusModelBuffRelationByRelTableIdxKey();
			mapped.setRequiredTableId( key.getRequiredTableId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelRelationByRelCodeVisIdxKey newByRelCodeVisIdxKey() {
		IBusModelRelationByRelCodeVisIdxKey key =
			new BusModelBuffRelationByRelCodeVisIdxKey();
		return( key );
	}

	public BusModelBuffRelationByRelCodeVisIdxKey ensureByRelCodeVisIdxKey(IBusModelRelationByRelCodeVisIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffRelationByRelCodeVisIdxKey) {
			return( (BusModelBuffRelationByRelCodeVisIdxKey)key );
		}
		else {
			BusModelBuffRelationByRelCodeVisIdxKey mapped = new BusModelBuffRelationByRelCodeVisIdxKey();
			mapped.setRequiredCodeVis( key.getRequiredCodeVis() );
			return( mapped );
		}
	}

	@Override
	public IBusModelRelationByRelTableCodeVisXKey newByRelTableCodeVisXKey() {
		IBusModelRelationByRelTableCodeVisXKey key =
			new BusModelBuffRelationByRelTableCodeVisXKey();
		return( key );
	}

	public BusModelBuffRelationByRelTableCodeVisXKey ensureByRelTableCodeVisXKey(IBusModelRelationByRelTableCodeVisXKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffRelationByRelTableCodeVisXKey) {
			return( (BusModelBuffRelationByRelTableCodeVisXKey)key );
		}
		else {
			BusModelBuffRelationByRelTableCodeVisXKey mapped = new BusModelBuffRelationByRelTableCodeVisXKey();
			mapped.setRequiredTableId( key.getRequiredTableId() );
			mapped.setRequiredCodeVis( key.getRequiredCodeVis() );
			return( mapped );
		}
	}

	@Override
	public IBusModelRelationByDefSchemaIdxKey newByDefSchemaIdxKey() {
		IBusModelRelationByDefSchemaIdxKey key =
			new BusModelBuffRelationByDefSchemaIdxKey();
		return( key );
	}

	public BusModelBuffRelationByDefSchemaIdxKey ensureByDefSchemaIdxKey(IBusModelRelationByDefSchemaIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffRelationByDefSchemaIdxKey) {
			return( (BusModelBuffRelationByDefSchemaIdxKey)key );
		}
		else {
			BusModelBuffRelationByDefSchemaIdxKey mapped = new BusModelBuffRelationByDefSchemaIdxKey();
			mapped.setOptionalDefSchemaId( key.getOptionalDefSchemaId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelRelationByFromKeyIdxKey newByFromKeyIdxKey() {
		IBusModelRelationByFromKeyIdxKey key =
			new BusModelBuffRelationByFromKeyIdxKey();
		return( key );
	}

	public BusModelBuffRelationByFromKeyIdxKey ensureByFromKeyIdxKey(IBusModelRelationByFromKeyIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffRelationByFromKeyIdxKey) {
			return( (BusModelBuffRelationByFromKeyIdxKey)key );
		}
		else {
			BusModelBuffRelationByFromKeyIdxKey mapped = new BusModelBuffRelationByFromKeyIdxKey();
			mapped.setRequiredFromIndexId( key.getRequiredFromIndexId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelRelationByToTblIdxKey newByToTblIdxKey() {
		IBusModelRelationByToTblIdxKey key =
			new BusModelBuffRelationByToTblIdxKey();
		return( key );
	}

	public BusModelBuffRelationByToTblIdxKey ensureByToTblIdxKey(IBusModelRelationByToTblIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffRelationByToTblIdxKey) {
			return( (BusModelBuffRelationByToTblIdxKey)key );
		}
		else {
			BusModelBuffRelationByToTblIdxKey mapped = new BusModelBuffRelationByToTblIdxKey();
			mapped.setRequiredToTableId( key.getRequiredToTableId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelRelationByToKeyIdxKey newByToKeyIdxKey() {
		IBusModelRelationByToKeyIdxKey key =
			new BusModelBuffRelationByToKeyIdxKey();
		return( key );
	}

	public BusModelBuffRelationByToKeyIdxKey ensureByToKeyIdxKey(IBusModelRelationByToKeyIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffRelationByToKeyIdxKey) {
			return( (BusModelBuffRelationByToKeyIdxKey)key );
		}
		else {
			BusModelBuffRelationByToKeyIdxKey mapped = new BusModelBuffRelationByToKeyIdxKey();
			mapped.setRequiredToIndexId( key.getRequiredToIndexId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelRelationByNarrowedIdxKey newByNarrowedIdxKey() {
		IBusModelRelationByNarrowedIdxKey key =
			new BusModelBuffRelationByNarrowedIdxKey();
		return( key );
	}

	public BusModelBuffRelationByNarrowedIdxKey ensureByNarrowedIdxKey(IBusModelRelationByNarrowedIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof BusModelBuffRelationByNarrowedIdxKey) {
			return( (BusModelBuffRelationByNarrowedIdxKey)key );
		}
		else {
			BusModelBuffRelationByNarrowedIdxKey mapped = new BusModelBuffRelationByNarrowedIdxKey();
			mapped.setOptionalNarrowedId( key.getOptionalNarrowedId() );
			return( mapped );
		}
	}

	@Override
	public IBusModelRelation newRec() {
		IBusModelRelation rec =
			new BusModelBuffRelation();
		return( rec );
	}

	public BusModelBuffRelation ensureRec(IBusModelRelation rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof BusModelBuffRelation) {
			return ((BusModelBuffRelation)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IBusModelRelation.CLASS_CODE: {
					BusModelBuffRelation mapped = new BusModelBuffRelation();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelRelation",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of BusModelRelation");
			}
		}
	}

	@Override
	public IBusModelRelationH newHRec() {
		IBusModelRelationH hrec =
			new BusModelBuffRelationH();
		return( hrec );
	}

	public BusModelBuffRelationH ensureHRec(IBusModelRelationH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof BusModelBuffRelationH) {
			return ((BusModelBuffRelationH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IBusModelRelation.CLASS_CODE: {
					BusModelBuffRelationH mapped = new BusModelBuffRelationH();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelRelation",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of BusModelRelation");
			}
		}
	}
}
