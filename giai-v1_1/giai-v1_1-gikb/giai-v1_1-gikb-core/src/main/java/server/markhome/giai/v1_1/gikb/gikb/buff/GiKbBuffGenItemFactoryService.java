
// Description: Java 25 Factory service implementation for GenItem buffers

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
 *	Java 25 Factory service implementation for GenItem buffers.
 */
@Service("gikb11BuffGenItemFactoryService")
public class GiKbBuffGenItemFactoryService
	implements IGiKbGenItemFactory
{
	public GiKbBuffGenItemFactoryService() {
	}

    @Override
    public IGiKbGenItemPKey newPKey() {
        IGiKbGenItemPKey pkey =
            new GiKbBuffGenItemPKey();
        return( pkey );
    }

	public GiKbBuffGenItemPKey ensurePKey(IGiKbGenItemPKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffGenItemPKey) {
			return( (GiKbBuffGenItemPKey)key );
		}
		else {
			GiKbBuffGenItemPKey mapped = new GiKbBuffGenItemPKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			mapped.setRequiredCartridgeId( key.getRequiredCartridgeId() );
			mapped.setRequiredItemId( key.getRequiredItemId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbGenItemHPKey newHPKey() {
		IGiKbGenItemHPKey hpkey =
			new GiKbBuffGenItemHPKey();
		return( hpkey );
	}

	public GiKbBuffGenItemHPKey ensureHPKey(IGiKbGenItemHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof GiKbBuffGenItemHPKey) {
			return( (GiKbBuffGenItemHPKey)key );
		}
		else {
			GiKbBuffGenItemHPKey mapped = new GiKbBuffGenItemHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			mapped.setRequiredCartridgeId( key.getRequiredCartridgeId() );
			mapped.setRequiredItemId( key.getRequiredItemId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbGenItemByTenantIdxKey newByTenantIdxKey() {
		IGiKbGenItemByTenantIdxKey key =
			new GiKbBuffGenItemByTenantIdxKey();
		return( key );
	}

	public GiKbBuffGenItemByTenantIdxKey ensureByTenantIdxKey(IGiKbGenItemByTenantIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffGenItemByTenantIdxKey) {
			return( (GiKbBuffGenItemByTenantIdxKey)key );
		}
		else {
			GiKbBuffGenItemByTenantIdxKey mapped = new GiKbBuffGenItemByTenantIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbGenItemByCartIdxKey newByCartIdxKey() {
		IGiKbGenItemByCartIdxKey key =
			new GiKbBuffGenItemByCartIdxKey();
		return( key );
	}

	public GiKbBuffGenItemByCartIdxKey ensureByCartIdxKey(IGiKbGenItemByCartIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffGenItemByCartIdxKey) {
			return( (GiKbBuffGenItemByCartIdxKey)key );
		}
		else {
			GiKbBuffGenItemByCartIdxKey mapped = new GiKbBuffGenItemByCartIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			mapped.setRequiredCartridgeId( key.getRequiredCartridgeId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbGenItemByRuleTypeIdxKey newByRuleTypeIdxKey() {
		IGiKbGenItemByRuleTypeIdxKey key =
			new GiKbBuffGenItemByRuleTypeIdxKey();
		return( key );
	}

	public GiKbBuffGenItemByRuleTypeIdxKey ensureByRuleTypeIdxKey(IGiKbGenItemByRuleTypeIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffGenItemByRuleTypeIdxKey) {
			return( (GiKbBuffGenItemByRuleTypeIdxKey)key );
		}
		else {
			GiKbBuffGenItemByRuleTypeIdxKey mapped = new GiKbBuffGenItemByRuleTypeIdxKey();
			mapped.setRequiredRuleTypeId( key.getRequiredRuleTypeId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbGenItemByToolSetIdxKey newByToolSetIdxKey() {
		IGiKbGenItemByToolSetIdxKey key =
			new GiKbBuffGenItemByToolSetIdxKey();
		return( key );
	}

	public GiKbBuffGenItemByToolSetIdxKey ensureByToolSetIdxKey(IGiKbGenItemByToolSetIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffGenItemByToolSetIdxKey) {
			return( (GiKbBuffGenItemByToolSetIdxKey)key );
		}
		else {
			GiKbBuffGenItemByToolSetIdxKey mapped = new GiKbBuffGenItemByToolSetIdxKey();
			mapped.setRequiredToolSetId( key.getRequiredToolSetId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbGenItemByScopeIdxKey newByScopeIdxKey() {
		IGiKbGenItemByScopeIdxKey key =
			new GiKbBuffGenItemByScopeIdxKey();
		return( key );
	}

	public GiKbBuffGenItemByScopeIdxKey ensureByScopeIdxKey(IGiKbGenItemByScopeIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffGenItemByScopeIdxKey) {
			return( (GiKbBuffGenItemByScopeIdxKey)key );
		}
		else {
			GiKbBuffGenItemByScopeIdxKey mapped = new GiKbBuffGenItemByScopeIdxKey();
			mapped.setOptionalScopeDefId( key.getOptionalScopeDefId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbGenItemByGenDefIdxKey newByGenDefIdxKey() {
		IGiKbGenItemByGenDefIdxKey key =
			new GiKbBuffGenItemByGenDefIdxKey();
		return( key );
	}

	public GiKbBuffGenItemByGenDefIdxKey ensureByGenDefIdxKey(IGiKbGenItemByGenDefIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffGenItemByGenDefIdxKey) {
			return( (GiKbBuffGenItemByGenDefIdxKey)key );
		}
		else {
			GiKbBuffGenItemByGenDefIdxKey mapped = new GiKbBuffGenItemByGenDefIdxKey();
			mapped.setRequiredGenDefId( key.getRequiredGenDefId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbGenItemByAltIdxKey newByAltIdxKey() {
		IGiKbGenItemByAltIdxKey key =
			new GiKbBuffGenItemByAltIdxKey();
		return( key );
	}

	public GiKbBuffGenItemByAltIdxKey ensureByAltIdxKey(IGiKbGenItemByAltIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffGenItemByAltIdxKey) {
			return( (GiKbBuffGenItemByAltIdxKey)key );
		}
		else {
			GiKbBuffGenItemByAltIdxKey mapped = new GiKbBuffGenItemByAltIdxKey();
			mapped.setRequiredName( key.getRequiredName() );
			mapped.setRequiredToolSetId( key.getRequiredToolSetId() );
			mapped.setOptionalScopeDefId( key.getOptionalScopeDefId() );
			mapped.setRequiredGenDefId( key.getRequiredGenDefId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbGenItemByGelExecIdxKey newByGelExecIdxKey() {
		IGiKbGenItemByGelExecIdxKey key =
			new GiKbBuffGenItemByGelExecIdxKey();
		return( key );
	}

	public GiKbBuffGenItemByGelExecIdxKey ensureByGelExecIdxKey(IGiKbGenItemByGelExecIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffGenItemByGelExecIdxKey) {
			return( (GiKbBuffGenItemByGelExecIdxKey)key );
		}
		else {
			GiKbBuffGenItemByGelExecIdxKey mapped = new GiKbBuffGenItemByGelExecIdxKey();
			mapped.setOptionalGelExecutableTenantId( key.getOptionalGelExecutableTenantId() );
			mapped.setOptionalGelExecutableGelCacheId( key.getOptionalGelExecutableGelCacheId() );
			mapped.setOptionalGelExecutableId( key.getOptionalGelExecutableId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbGenItemByProbeIdxKey newByProbeIdxKey() {
		IGiKbGenItemByProbeIdxKey key =
			new GiKbBuffGenItemByProbeIdxKey();
		return( key );
	}

	public GiKbBuffGenItemByProbeIdxKey ensureByProbeIdxKey(IGiKbGenItemByProbeIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffGenItemByProbeIdxKey) {
			return( (GiKbBuffGenItemByProbeIdxKey)key );
		}
		else {
			GiKbBuffGenItemByProbeIdxKey mapped = new GiKbBuffGenItemByProbeIdxKey();
			mapped.setOptionalProbeTenantId( key.getOptionalProbeTenantId() );
			mapped.setOptionalProbeCartridgeId( key.getOptionalProbeCartridgeId() );
			mapped.setOptionalProbeGenItemId( key.getOptionalProbeGenItemId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbGenItem newRec() {
		IGiKbGenItem rec =
			new GiKbBuffGenItem();
		return( rec );
	}

	public GiKbBuffGenItem ensureRec(IGiKbGenItem rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof GiKbBuffGenItem) {
			return ((GiKbBuffGenItem)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IGiKbGenItem.CLASS_CODE: {
					GiKbBuffGenItem mapped = new GiKbBuffGenItem();
					mapped.set(rec);
					return(mapped); }
				case IGiKbGenIterator.CLASS_CODE: {
					GiKbBuffGenIterator mapped = new GiKbBuffGenIterator();
					mapped.set((IGiKbGenIterator)rec);
					return(mapped); }
				case IGiKbGenReference.CLASS_CODE: {
					GiKbBuffGenReference mapped = new GiKbBuffGenReference();
					mapped.set((IGiKbGenReference)rec);
					return(mapped); }
				case IGiKbGenRule.CLASS_CODE: {
					GiKbBuffGenRule mapped = new GiKbBuffGenRule();
					mapped.set((IGiKbGenRule)rec);
					return(mapped); }
				case IGiKbGenTrunc.CLASS_CODE: {
					GiKbBuffGenTrunc mapped = new GiKbBuffGenTrunc();
					mapped.set((IGiKbGenTrunc)rec);
					return(mapped); }
				case IGiKbGenFile.CLASS_CODE: {
					GiKbBuffGenFile mapped = new GiKbBuffGenFile();
					mapped.set((IGiKbGenFile)rec);
					return(mapped); }
				case IGiKbGenBind.CLASS_CODE: {
					GiKbBuffGenBind mapped = new GiKbBuffGenBind();
					mapped.set((IGiKbGenBind)rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbGenItem",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbGenItem");
			}
		}
	}

	@Override
	public IGiKbGenItemH newHRec() {
		IGiKbGenItemH hrec =
			new GiKbBuffGenItemH();
		return( hrec );
	}

	public GiKbBuffGenItemH ensureHRec(IGiKbGenItemH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof GiKbBuffGenItemH) {
			return ((GiKbBuffGenItemH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IGiKbGenItem.CLASS_CODE: {
					GiKbBuffGenItemH mapped = new GiKbBuffGenItemH();
					mapped.set(hrec);
					return(mapped); }
				case IGiKbGenIterator.CLASS_CODE: {
					GiKbBuffGenIteratorH mapped = new GiKbBuffGenIteratorH();
					mapped.set((IGiKbGenIteratorH)hrec);
					return(mapped); }
				case IGiKbGenReference.CLASS_CODE: {
					GiKbBuffGenReferenceH mapped = new GiKbBuffGenReferenceH();
					mapped.set((IGiKbGenReferenceH)hrec);
					return(mapped); }
				case IGiKbGenRule.CLASS_CODE: {
					GiKbBuffGenRuleH mapped = new GiKbBuffGenRuleH();
					mapped.set((IGiKbGenRuleH)hrec);
					return(mapped); }
				case IGiKbGenTrunc.CLASS_CODE: {
					GiKbBuffGenTruncH mapped = new GiKbBuffGenTruncH();
					mapped.set((IGiKbGenTruncH)hrec);
					return(mapped); }
				case IGiKbGenFile.CLASS_CODE: {
					GiKbBuffGenFileH mapped = new GiKbBuffGenFileH();
					mapped.set((IGiKbGenFileH)hrec);
					return(mapped); }
				case IGiKbGenBind.CLASS_CODE: {
					GiKbBuffGenBindH mapped = new GiKbBuffGenBindH();
					mapped.set((IGiKbGenBindH)hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbGenItem",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbGenItem");
			}
		}
	}
}
