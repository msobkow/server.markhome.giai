
// Description: Java 25 Factory service implementation for SecGroupForm buffers

/*
 *	server.markhome.giai.GiKb
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	server.markhome.giai.gikb - Guided Intelligence Architecture Implementation v1.1.42 GiKB - Guided Intelligence Knowledge Base
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *	
 *	Licensed under the GNU General Public License, Version 3.0 or later with classpath exception, or under a Commercial License
 *	purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal
 *	requirements for your product and tool development plans, arrange payment using Canadian legal currency transfer facilities,
 *	and receive your customized Commercial License granting permission to extend and enhance the GNU GPL 3.0 or later licensed
 *	code base that comprises the Guided Intelligence Knowledge Base definition and implementation.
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

package server.markhome.giai.v1_1.gikb.gikb.buff;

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
import server.markhome.giai.v1_1.gikb.gikbpub.*;
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;
import server.markhome.giai.v1_1.gikb.gikbprot.*;
import server.markhome.giai.v1_1.gikb.gikbprotobj.*;
import server.markhome.giai.v1_1.gikb.gikb.*;
import server.markhome.giai.v1_1.gikb.gikbobj.*;

/*
 *	Java 25 Factory service implementation for SecGroupForm buffers.
 */
@Service("gikb11BuffSecGroupFormFactoryService")
public class GiKbBuffSecGroupFormFactoryService
	implements IGiKbSecGroupFormFactory
{
	public GiKbBuffSecGroupFormFactoryService() {
	}

    @Override
    public IGiKbSecGroupFormPKey newPKey() {
        IGiKbSecGroupFormPKey pkey =
            new GiKbBuffSecGroupFormPKey();
        return( pkey );
    }

	public GiKbBuffSecGroupFormPKey ensurePKey(IGiKbSecGroupFormPKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffSecGroupFormPKey) {
			return( (GiKbBuffSecGroupFormPKey)key );
		}
		else {
			GiKbBuffSecGroupFormPKey mapped = new GiKbBuffSecGroupFormPKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredSecGroupFormId( key.getRequiredSecGroupFormId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbSecGroupFormHPKey newHPKey() {
		IGiKbSecGroupFormHPKey hpkey =
			new GiKbBuffSecGroupFormHPKey();
		return( hpkey );
	}

	public GiKbBuffSecGroupFormHPKey ensureHPKey(IGiKbSecGroupFormHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof GiKbBuffSecGroupFormHPKey) {
			return( (GiKbBuffSecGroupFormHPKey)key );
		}
		else {
			GiKbBuffSecGroupFormHPKey mapped = new GiKbBuffSecGroupFormHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredSecGroupFormId( key.getRequiredSecGroupFormId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbSecGroupFormByClusterIdxKey newByClusterIdxKey() {
		IGiKbSecGroupFormByClusterIdxKey key =
			new GiKbBuffSecGroupFormByClusterIdxKey();
		return( key );
	}

	public GiKbBuffSecGroupFormByClusterIdxKey ensureByClusterIdxKey(IGiKbSecGroupFormByClusterIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffSecGroupFormByClusterIdxKey) {
			return( (GiKbBuffSecGroupFormByClusterIdxKey)key );
		}
		else {
			GiKbBuffSecGroupFormByClusterIdxKey mapped = new GiKbBuffSecGroupFormByClusterIdxKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbSecGroupFormByGroupIdxKey newByGroupIdxKey() {
		IGiKbSecGroupFormByGroupIdxKey key =
			new GiKbBuffSecGroupFormByGroupIdxKey();
		return( key );
	}

	public GiKbBuffSecGroupFormByGroupIdxKey ensureByGroupIdxKey(IGiKbSecGroupFormByGroupIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffSecGroupFormByGroupIdxKey) {
			return( (GiKbBuffSecGroupFormByGroupIdxKey)key );
		}
		else {
			GiKbBuffSecGroupFormByGroupIdxKey mapped = new GiKbBuffSecGroupFormByGroupIdxKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredSecGroupId( key.getRequiredSecGroupId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbSecGroupFormByAppIdxKey newByAppIdxKey() {
		IGiKbSecGroupFormByAppIdxKey key =
			new GiKbBuffSecGroupFormByAppIdxKey();
		return( key );
	}

	public GiKbBuffSecGroupFormByAppIdxKey ensureByAppIdxKey(IGiKbSecGroupFormByAppIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffSecGroupFormByAppIdxKey) {
			return( (GiKbBuffSecGroupFormByAppIdxKey)key );
		}
		else {
			GiKbBuffSecGroupFormByAppIdxKey mapped = new GiKbBuffSecGroupFormByAppIdxKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredSecAppId( key.getRequiredSecAppId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbSecGroupFormByFormIdxKey newByFormIdxKey() {
		IGiKbSecGroupFormByFormIdxKey key =
			new GiKbBuffSecGroupFormByFormIdxKey();
		return( key );
	}

	public GiKbBuffSecGroupFormByFormIdxKey ensureByFormIdxKey(IGiKbSecGroupFormByFormIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffSecGroupFormByFormIdxKey) {
			return( (GiKbBuffSecGroupFormByFormIdxKey)key );
		}
		else {
			GiKbBuffSecGroupFormByFormIdxKey mapped = new GiKbBuffSecGroupFormByFormIdxKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredSecFormId( key.getRequiredSecFormId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbSecGroupFormByUFormIdxKey newByUFormIdxKey() {
		IGiKbSecGroupFormByUFormIdxKey key =
			new GiKbBuffSecGroupFormByUFormIdxKey();
		return( key );
	}

	public GiKbBuffSecGroupFormByUFormIdxKey ensureByUFormIdxKey(IGiKbSecGroupFormByUFormIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffSecGroupFormByUFormIdxKey) {
			return( (GiKbBuffSecGroupFormByUFormIdxKey)key );
		}
		else {
			GiKbBuffSecGroupFormByUFormIdxKey mapped = new GiKbBuffSecGroupFormByUFormIdxKey();
			mapped.setRequiredClusterId( key.getRequiredClusterId() );
			mapped.setRequiredSecGroupId( key.getRequiredSecGroupId() );
			mapped.setRequiredSecFormId( key.getRequiredSecFormId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbSecGroupForm newRec() {
		IGiKbSecGroupForm rec =
			new GiKbBuffSecGroupForm();
		return( rec );
	}

	public GiKbBuffSecGroupForm ensureRec(IGiKbSecGroupForm rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof GiKbBuffSecGroupForm) {
			return ((GiKbBuffSecGroupForm)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IGiKbSecGroupForm.CLASS_CODE: {
					GiKbBuffSecGroupForm mapped = new GiKbBuffSecGroupForm();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbSecGroupForm",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbSecGroupForm");
			}
		}
	}

	@Override
	public IGiKbSecGroupFormH newHRec() {
		IGiKbSecGroupFormH hrec =
			new GiKbBuffSecGroupFormH();
		return( hrec );
	}

	public GiKbBuffSecGroupFormH ensureHRec(IGiKbSecGroupFormH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof GiKbBuffSecGroupFormH) {
			return ((GiKbBuffSecGroupFormH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IGiKbSecGroupForm.CLASS_CODE: {
					GiKbBuffSecGroupFormH mapped = new GiKbBuffSecGroupFormH();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbSecGroupForm",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbSecGroupForm");
			}
		}
	}
}
