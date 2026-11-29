
// Description: Java 25 Factory service implementation for ISOLang buffers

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

package server.markhome.giai.v1_1.secure.secure.buff;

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
import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.secure.secureprot.*;
import server.markhome.giai.v1_1.secure.secureprotobj.*;
import server.markhome.giai.v1_1.secure.secure.*;
import server.markhome.giai.v1_1.secure.secureobj.*;

/*
 *	Java 25 Factory service implementation for ISOLang buffers.
 */
@Service("secure11BuffISOLangFactoryService")
public class SecureBuffISOLangFactoryService
	implements ISecureISOLangFactory
{
	public BusModelBuffISOLangFactoryService() {
	}

	@Override
	public ISecureISOLangHPKey newHPKey() {
		ISecureISOLangHPKey hpkey =
			new SecureBuffISOLangHPKey();
		return( hpkey );
	}

	public SecureBuffISOLangHPKey ensureHPKey(ISecureISOLangHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof SecureBuffISOLangHPKey) {
			return( (SecureBuffISOLangHPKey)key );
		}
		else {
			SecureBuffISOLangHPKey mapped = new SecureBuffISOLangHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredISOLangId( key.getRequiredISOLangId() );
			return( mapped );
		}
	}

	@Override
	public ISecureISOLangByCode3IdxKey newByCode3IdxKey() {
		ISecureISOLangByCode3IdxKey key =
			new SecureBuffISOLangByCode3IdxKey();
		return( key );
	}

	public SecureBuffISOLangByCode3IdxKey ensureByCode3IdxKey(ISecureISOLangByCode3IdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureBuffISOLangByCode3IdxKey) {
			return( (SecureBuffISOLangByCode3IdxKey)key );
		}
		else {
			SecureBuffISOLangByCode3IdxKey mapped = new SecureBuffISOLangByCode3IdxKey();
			mapped.setRequiredISO6392Code( key.getRequiredISO6392Code() );
			return( mapped );
		}
	}

	@Override
	public ISecureISOLangByCode2IdxKey newByCode2IdxKey() {
		ISecureISOLangByCode2IdxKey key =
			new SecureBuffISOLangByCode2IdxKey();
		return( key );
	}

	public SecureBuffISOLangByCode2IdxKey ensureByCode2IdxKey(ISecureISOLangByCode2IdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof SecureBuffISOLangByCode2IdxKey) {
			return( (SecureBuffISOLangByCode2IdxKey)key );
		}
		else {
			SecureBuffISOLangByCode2IdxKey mapped = new SecureBuffISOLangByCode2IdxKey();
			mapped.setOptionalISO6391Code( key.getOptionalISO6391Code() );
			return( mapped );
		}
	}

	@Override
	public ISecureISOLang newRec() {
		ISecureISOLang rec =
			new SecureBuffISOLang();
		return( rec );
	}

	public SecureBuffISOLang ensureRec(ISecureISOLang rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof SecureBuffISOLang) {
			return ((SecureBuffISOLang)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case ISecureISOLang.CLASS_CODE: {
					SecureBuffISOLang mapped = new SecureBuffISOLang();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of SecureISOLang",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of SecureISOLang");
			}
		}
	}

	@Override
	public ISecureISOLangH newHRec() {
		ISecureISOLangH hrec =
			new SecureBuffISOLangH();
		return( hrec );
	}

	public SecureBuffISOLangH ensureHRec(ISecureISOLangH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof SecureBuffISOLangH) {
			return ((SecureBuffISOLangH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case ISecureISOLang.CLASS_CODE: {
					SecureBuffISOLangH mapped = new SecureBuffISOLangH();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of SecureISOLang",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of SecureISOLang");
			}
		}
	}
}
