
// Description: Java 25 Factory service implementation for ToolSet buffers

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
 *	Java 25 Factory service implementation for ToolSet buffers.
 */
@Service("gikb11BuffToolSetFactoryService")
public class GiKbBuffToolSetFactoryService
	implements IGiKbToolSetFactory
{
	public GiKbBuffToolSetFactoryService() {
	}

	@Override
	public IGiKbToolSetHPKey newHPKey() {
		IGiKbToolSetHPKey hpkey =
			new GiKbBuffToolSetHPKey();
		return( hpkey );
	}

	public GiKbBuffToolSetHPKey ensureHPKey(IGiKbToolSetHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof GiKbBuffToolSetHPKey) {
			return( (GiKbBuffToolSetHPKey)key );
		}
		else {
			GiKbBuffToolSetHPKey mapped = new GiKbBuffToolSetHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredId( key.getRequiredId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbToolSetByNameIdxKey newByNameIdxKey() {
		IGiKbToolSetByNameIdxKey key =
			new GiKbBuffToolSetByNameIdxKey();
		return( key );
	}

	public GiKbBuffToolSetByNameIdxKey ensureByNameIdxKey(IGiKbToolSetByNameIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffToolSetByNameIdxKey) {
			return( (GiKbBuffToolSetByNameIdxKey)key );
		}
		else {
			GiKbBuffToolSetByNameIdxKey mapped = new GiKbBuffToolSetByNameIdxKey();
			mapped.setRequiredName( key.getRequiredName() );
			return( mapped );
		}
	}

	@Override
	public IGiKbToolSetByTool0IdxKey newByTool0IdxKey() {
		IGiKbToolSetByTool0IdxKey key =
			new GiKbBuffToolSetByTool0IdxKey();
		return( key );
	}

	public GiKbBuffToolSetByTool0IdxKey ensureByTool0IdxKey(IGiKbToolSetByTool0IdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffToolSetByTool0IdxKey) {
			return( (GiKbBuffToolSetByTool0IdxKey)key );
		}
		else {
			GiKbBuffToolSetByTool0IdxKey mapped = new GiKbBuffToolSetByTool0IdxKey();
			mapped.setRequiredToolId0( key.getRequiredToolId0() );
			return( mapped );
		}
	}

	@Override
	public IGiKbToolSetByTool1IdxKey newByTool1IdxKey() {
		IGiKbToolSetByTool1IdxKey key =
			new GiKbBuffToolSetByTool1IdxKey();
		return( key );
	}

	public GiKbBuffToolSetByTool1IdxKey ensureByTool1IdxKey(IGiKbToolSetByTool1IdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffToolSetByTool1IdxKey) {
			return( (GiKbBuffToolSetByTool1IdxKey)key );
		}
		else {
			GiKbBuffToolSetByTool1IdxKey mapped = new GiKbBuffToolSetByTool1IdxKey();
			mapped.setOptionalToolId1( key.getOptionalToolId1() );
			return( mapped );
		}
	}

	@Override
	public IGiKbToolSetByTool2IdxKey newByTool2IdxKey() {
		IGiKbToolSetByTool2IdxKey key =
			new GiKbBuffToolSetByTool2IdxKey();
		return( key );
	}

	public GiKbBuffToolSetByTool2IdxKey ensureByTool2IdxKey(IGiKbToolSetByTool2IdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffToolSetByTool2IdxKey) {
			return( (GiKbBuffToolSetByTool2IdxKey)key );
		}
		else {
			GiKbBuffToolSetByTool2IdxKey mapped = new GiKbBuffToolSetByTool2IdxKey();
			mapped.setOptionalToolId2( key.getOptionalToolId2() );
			return( mapped );
		}
	}

	@Override
	public IGiKbToolSetByTool3IdxKey newByTool3IdxKey() {
		IGiKbToolSetByTool3IdxKey key =
			new GiKbBuffToolSetByTool3IdxKey();
		return( key );
	}

	public GiKbBuffToolSetByTool3IdxKey ensureByTool3IdxKey(IGiKbToolSetByTool3IdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffToolSetByTool3IdxKey) {
			return( (GiKbBuffToolSetByTool3IdxKey)key );
		}
		else {
			GiKbBuffToolSetByTool3IdxKey mapped = new GiKbBuffToolSetByTool3IdxKey();
			mapped.setOptionalToolId3( key.getOptionalToolId3() );
			return( mapped );
		}
	}

	@Override
	public IGiKbToolSetByTool4IdxKey newByTool4IdxKey() {
		IGiKbToolSetByTool4IdxKey key =
			new GiKbBuffToolSetByTool4IdxKey();
		return( key );
	}

	public GiKbBuffToolSetByTool4IdxKey ensureByTool4IdxKey(IGiKbToolSetByTool4IdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffToolSetByTool4IdxKey) {
			return( (GiKbBuffToolSetByTool4IdxKey)key );
		}
		else {
			GiKbBuffToolSetByTool4IdxKey mapped = new GiKbBuffToolSetByTool4IdxKey();
			mapped.setOptionalToolId4( key.getOptionalToolId4() );
			return( mapped );
		}
	}

	@Override
	public IGiKbToolSetByTool5IdxKey newByTool5IdxKey() {
		IGiKbToolSetByTool5IdxKey key =
			new GiKbBuffToolSetByTool5IdxKey();
		return( key );
	}

	public GiKbBuffToolSetByTool5IdxKey ensureByTool5IdxKey(IGiKbToolSetByTool5IdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffToolSetByTool5IdxKey) {
			return( (GiKbBuffToolSetByTool5IdxKey)key );
		}
		else {
			GiKbBuffToolSetByTool5IdxKey mapped = new GiKbBuffToolSetByTool5IdxKey();
			mapped.setOptionalToolId5( key.getOptionalToolId5() );
			return( mapped );
		}
	}

	@Override
	public IGiKbToolSetByTool6IdxKey newByTool6IdxKey() {
		IGiKbToolSetByTool6IdxKey key =
			new GiKbBuffToolSetByTool6IdxKey();
		return( key );
	}

	public GiKbBuffToolSetByTool6IdxKey ensureByTool6IdxKey(IGiKbToolSetByTool6IdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffToolSetByTool6IdxKey) {
			return( (GiKbBuffToolSetByTool6IdxKey)key );
		}
		else {
			GiKbBuffToolSetByTool6IdxKey mapped = new GiKbBuffToolSetByTool6IdxKey();
			mapped.setOptionalToolId6( key.getOptionalToolId6() );
			return( mapped );
		}
	}

	@Override
	public IGiKbToolSetByTool7IdxKey newByTool7IdxKey() {
		IGiKbToolSetByTool7IdxKey key =
			new GiKbBuffToolSetByTool7IdxKey();
		return( key );
	}

	public GiKbBuffToolSetByTool7IdxKey ensureByTool7IdxKey(IGiKbToolSetByTool7IdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffToolSetByTool7IdxKey) {
			return( (GiKbBuffToolSetByTool7IdxKey)key );
		}
		else {
			GiKbBuffToolSetByTool7IdxKey mapped = new GiKbBuffToolSetByTool7IdxKey();
			mapped.setOptionalToolId7( key.getOptionalToolId7() );
			return( mapped );
		}
	}

	@Override
	public IGiKbToolSet newRec() {
		IGiKbToolSet rec =
			new GiKbBuffToolSet();
		return( rec );
	}

	public GiKbBuffToolSet ensureRec(IGiKbToolSet rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof GiKbBuffToolSet) {
			return ((GiKbBuffToolSet)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IGiKbToolSet.CLASS_CODE: {
					GiKbBuffToolSet mapped = new GiKbBuffToolSet();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbToolSet",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbToolSet");
			}
		}
	}

	@Override
	public IGiKbToolSetH newHRec() {
		IGiKbToolSetH hrec =
			new GiKbBuffToolSetH();
		return( hrec );
	}

	public GiKbBuffToolSetH ensureHRec(IGiKbToolSetH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof GiKbBuffToolSetH) {
			return ((GiKbBuffToolSetH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IGiKbToolSet.CLASS_CODE: {
					GiKbBuffToolSetH mapped = new GiKbBuffToolSetH();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbToolSet",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbToolSet");
			}
		}
	}
}
