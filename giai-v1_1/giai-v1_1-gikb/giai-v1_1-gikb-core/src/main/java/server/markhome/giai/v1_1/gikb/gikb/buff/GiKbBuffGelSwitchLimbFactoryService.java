
// Description: Java 25 Factory service implementation for GelSwitchLimb buffers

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
 *	Java 25 Factory service implementation for GelSwitchLimb buffers.
 */
@Service("gikb11BuffGelSwitchLimbFactoryService")
public class GiKbBuffGelSwitchLimbFactoryService
	implements IGiKbGelSwitchLimbFactory
{
	public GiKbBuffGelSwitchLimbFactoryService() {
	}

    @Override
    public IGiKbGelSwitchLimbPKey newPKey() {
        IGiKbGelSwitchLimbPKey pkey =
            new GiKbBuffGelSwitchLimbPKey();
        return( pkey );
    }

	public GiKbBuffGelSwitchLimbPKey ensurePKey(IGiKbGelSwitchLimbPKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffGelSwitchLimbPKey) {
			return( (GiKbBuffGelSwitchLimbPKey)key );
		}
		else {
			GiKbBuffGelSwitchLimbPKey mapped = new GiKbBuffGelSwitchLimbPKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			mapped.setRequiredGelCacheId( key.getRequiredGelCacheId() );
			mapped.setRequiredGelInstId( key.getRequiredGelInstId() );
			mapped.setRequiredLimbName( key.getRequiredLimbName() );
			return( mapped );
		}
	}

	@Override
	public IGiKbGelSwitchLimbHPKey newHPKey() {
		IGiKbGelSwitchLimbHPKey hpkey =
			new GiKbBuffGelSwitchLimbHPKey();
		return( hpkey );
	}

	public GiKbBuffGelSwitchLimbHPKey ensureHPKey(IGiKbGelSwitchLimbHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof GiKbBuffGelSwitchLimbHPKey) {
			return( (GiKbBuffGelSwitchLimbHPKey)key );
		}
		else {
			GiKbBuffGelSwitchLimbHPKey mapped = new GiKbBuffGelSwitchLimbHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			mapped.setRequiredGelCacheId( key.getRequiredGelCacheId() );
			mapped.setRequiredGelInstId( key.getRequiredGelInstId() );
			mapped.setRequiredLimbName( key.getRequiredLimbName() );
			return( mapped );
		}
	}

	@Override
	public IGiKbGelSwitchLimbByTenantIdxKey newByTenantIdxKey() {
		IGiKbGelSwitchLimbByTenantIdxKey key =
			new GiKbBuffGelSwitchLimbByTenantIdxKey();
		return( key );
	}

	public GiKbBuffGelSwitchLimbByTenantIdxKey ensureByTenantIdxKey(IGiKbGelSwitchLimbByTenantIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffGelSwitchLimbByTenantIdxKey) {
			return( (GiKbBuffGelSwitchLimbByTenantIdxKey)key );
		}
		else {
			GiKbBuffGelSwitchLimbByTenantIdxKey mapped = new GiKbBuffGelSwitchLimbByTenantIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbGelSwitchLimbBySwitchIdxKey newBySwitchIdxKey() {
		IGiKbGelSwitchLimbBySwitchIdxKey key =
			new GiKbBuffGelSwitchLimbBySwitchIdxKey();
		return( key );
	}

	public GiKbBuffGelSwitchLimbBySwitchIdxKey ensureBySwitchIdxKey(IGiKbGelSwitchLimbBySwitchIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffGelSwitchLimbBySwitchIdxKey) {
			return( (GiKbBuffGelSwitchLimbBySwitchIdxKey)key );
		}
		else {
			GiKbBuffGelSwitchLimbBySwitchIdxKey mapped = new GiKbBuffGelSwitchLimbBySwitchIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			mapped.setRequiredGelCacheId( key.getRequiredGelCacheId() );
			mapped.setRequiredGelInstId( key.getRequiredGelInstId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbGelSwitchLimb newRec() {
		IGiKbGelSwitchLimb rec =
			new GiKbBuffGelSwitchLimb();
		return( rec );
	}

	public GiKbBuffGelSwitchLimb ensureRec(IGiKbGelSwitchLimb rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof GiKbBuffGelSwitchLimb) {
			return ((GiKbBuffGelSwitchLimb)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IGiKbGelSwitchLimb.CLASS_CODE: {
					GiKbBuffGelSwitchLimb mapped = new GiKbBuffGelSwitchLimb();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbGelSwitchLimb",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbGelSwitchLimb");
			}
		}
	}

	@Override
	public IGiKbGelSwitchLimbH newHRec() {
		IGiKbGelSwitchLimbH hrec =
			new GiKbBuffGelSwitchLimbH();
		return( hrec );
	}

	public GiKbBuffGelSwitchLimbH ensureHRec(IGiKbGelSwitchLimbH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof GiKbBuffGelSwitchLimbH) {
			return ((GiKbBuffGelSwitchLimbH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IGiKbGelSwitchLimb.CLASS_CODE: {
					GiKbBuffGelSwitchLimbH mapped = new GiKbBuffGelSwitchLimbH();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbGelSwitchLimb",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbGelSwitchLimb");
			}
		}
	}
}
