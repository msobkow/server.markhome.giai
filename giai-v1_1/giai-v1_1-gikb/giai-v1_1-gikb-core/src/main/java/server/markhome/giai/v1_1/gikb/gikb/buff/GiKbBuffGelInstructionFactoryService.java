
// Description: Java 25 Factory service implementation for GelInstruction buffers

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
 *	Java 25 Factory service implementation for GelInstruction buffers.
 */
@Service("gikb11BuffGelInstructionFactoryService")
public class GiKbBuffGelInstructionFactoryService
	implements IGiKbGelInstructionFactory
{
	public GiKbBuffGelInstructionFactoryService() {
	}

    @Override
    public IGiKbGelInstructionPKey newPKey() {
        IGiKbGelInstructionPKey pkey =
            new GiKbBuffGelInstructionPKey();
        return( pkey );
    }

	public GiKbBuffGelInstructionPKey ensurePKey(IGiKbGelInstructionPKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffGelInstructionPKey) {
			return( (GiKbBuffGelInstructionPKey)key );
		}
		else {
			GiKbBuffGelInstructionPKey mapped = new GiKbBuffGelInstructionPKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			mapped.setRequiredGelCacheId( key.getRequiredGelCacheId() );
			mapped.setRequiredGelInstId( key.getRequiredGelInstId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbGelInstructionHPKey newHPKey() {
		IGiKbGelInstructionHPKey hpkey =
			new GiKbBuffGelInstructionHPKey();
		return( hpkey );
	}

	public GiKbBuffGelInstructionHPKey ensureHPKey(IGiKbGelInstructionHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof GiKbBuffGelInstructionHPKey) {
			return( (GiKbBuffGelInstructionHPKey)key );
		}
		else {
			GiKbBuffGelInstructionHPKey mapped = new GiKbBuffGelInstructionHPKey();
			mapped.setAuditClusterId(key.getAuditClusterId());
			mapped.setAuditActionId(key.getAuditActionId());
			mapped.setAuditSessionId(key.getAuditSessionId());
			mapped.setAuditStamp(key.getAuditStamp());
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			mapped.setRequiredGelCacheId( key.getRequiredGelCacheId() );
			mapped.setRequiredGelInstId( key.getRequiredGelInstId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbGelInstructionByTenantIdxKey newByTenantIdxKey() {
		IGiKbGelInstructionByTenantIdxKey key =
			new GiKbBuffGelInstructionByTenantIdxKey();
		return( key );
	}

	public GiKbBuffGelInstructionByTenantIdxKey ensureByTenantIdxKey(IGiKbGelInstructionByTenantIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffGelInstructionByTenantIdxKey) {
			return( (GiKbBuffGelInstructionByTenantIdxKey)key );
		}
		else {
			GiKbBuffGelInstructionByTenantIdxKey mapped = new GiKbBuffGelInstructionByTenantIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbGelInstructionByGelCacheIdxKey newByGelCacheIdxKey() {
		IGiKbGelInstructionByGelCacheIdxKey key =
			new GiKbBuffGelInstructionByGelCacheIdxKey();
		return( key );
	}

	public GiKbBuffGelInstructionByGelCacheIdxKey ensureByGelCacheIdxKey(IGiKbGelInstructionByGelCacheIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffGelInstructionByGelCacheIdxKey) {
			return( (GiKbBuffGelInstructionByGelCacheIdxKey)key );
		}
		else {
			GiKbBuffGelInstructionByGelCacheIdxKey mapped = new GiKbBuffGelInstructionByGelCacheIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			mapped.setRequiredGelCacheId( key.getRequiredGelCacheId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbGelInstructionByChainIdxKey newByChainIdxKey() {
		IGiKbGelInstructionByChainIdxKey key =
			new GiKbBuffGelInstructionByChainIdxKey();
		return( key );
	}

	public GiKbBuffGelInstructionByChainIdxKey ensureByChainIdxKey(IGiKbGelInstructionByChainIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffGelInstructionByChainIdxKey) {
			return( (GiKbBuffGelInstructionByChainIdxKey)key );
		}
		else {
			GiKbBuffGelInstructionByChainIdxKey mapped = new GiKbBuffGelInstructionByChainIdxKey();
			mapped.setOptionalChainInstTenantId( key.getOptionalChainInstTenantId() );
			mapped.setOptionalChainInstGelCacheId( key.getOptionalChainInstGelCacheId() );
			mapped.setOptionalChainInstGelInstId( key.getOptionalChainInstGelInstId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbGelInstruction newRec() {
		IGiKbGelInstruction rec =
			new GiKbBuffGelInstruction();
		return( rec );
	}

	public GiKbBuffGelInstruction ensureRec(IGiKbGelInstruction rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof GiKbBuffGelInstruction) {
			return ((GiKbBuffGelInstruction)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IGiKbGelInstruction.CLASS_CODE: {
					GiKbBuffGelInstruction mapped = new GiKbBuffGelInstruction();
					mapped.set(rec);
					return(mapped); }
				case IGiKbGelIterator.CLASS_CODE: {
					GiKbBuffGelIterator mapped = new GiKbBuffGelIterator();
					mapped.set((IGiKbGelIterator)rec);
					return(mapped); }
				case IGiKbGelSpread.CLASS_CODE: {
					GiKbBuffGelSpread mapped = new GiKbBuffGelSpread();
					mapped.set((IGiKbGelSpread)rec);
					return(mapped); }
				case IGiKbGelPop.CLASS_CODE: {
					GiKbBuffGelPop mapped = new GiKbBuffGelPop();
					mapped.set((IGiKbGelPop)rec);
					return(mapped); }
				case IGiKbGelPrefixLine.CLASS_CODE: {
					GiKbBuffGelPrefixLine mapped = new GiKbBuffGelPrefixLine();
					mapped.set((IGiKbGelPrefixLine)rec);
					return(mapped); }
				case IGiKbGelReference.CLASS_CODE: {
					GiKbBuffGelReference mapped = new GiKbBuffGelReference();
					mapped.set((IGiKbGelReference)rec);
					return(mapped); }
				case IGiKbGelCall.CLASS_CODE: {
					GiKbBuffGelCall mapped = new GiKbBuffGelCall();
					mapped.set((IGiKbGelCall)rec);
					return(mapped); }
				case IGiKbGelSequence.CLASS_CODE: {
					GiKbBuffGelSequence mapped = new GiKbBuffGelSequence();
					mapped.set((IGiKbGelSequence)rec);
					return(mapped); }
				case IGiKbGelExecutable.CLASS_CODE: {
					GiKbBuffGelExecutable mapped = new GiKbBuffGelExecutable();
					mapped.set((IGiKbGelExecutable)rec);
					return(mapped); }
				case IGiKbGelSwitch.CLASS_CODE: {
					GiKbBuffGelSwitch mapped = new GiKbBuffGelSwitch();
					mapped.set((IGiKbGelSwitch)rec);
					return(mapped); }
				case IGiKbGelBoilerplate.CLASS_CODE: {
					GiKbBuffGelBoilerplate mapped = new GiKbBuffGelBoilerplate();
					mapped.set((IGiKbGelBoilerplate)rec);
					return(mapped); }
				case IGiKbGelError.CLASS_CODE: {
					GiKbBuffGelError mapped = new GiKbBuffGelError();
					mapped.set((IGiKbGelError)rec);
					return(mapped); }
				case IGiKbGelBuiltin.CLASS_CODE: {
					GiKbBuffGelBuiltin mapped = new GiKbBuffGelBuiltin();
					mapped.set((IGiKbGelBuiltin)rec);
					return(mapped); }
				case IGiKbGelConstrain.CLASS_CODE: {
					GiKbBuffGelConstrain mapped = new GiKbBuffGelConstrain();
					mapped.set((IGiKbGelConstrain)rec);
					return(mapped); }
				case IGiKbGelCounter.CLASS_CODE: {
					GiKbBuffGelCounter mapped = new GiKbBuffGelCounter();
					mapped.set((IGiKbGelCounter)rec);
					return(mapped); }
				case IGiKbGelExpansion.CLASS_CODE: {
					GiKbBuffGelExpansion mapped = new GiKbBuffGelExpansion();
					mapped.set((IGiKbGelExpansion)rec);
					return(mapped); }
				case IGiKbGelModifier.CLASS_CODE: {
					GiKbBuffGelModifier mapped = new GiKbBuffGelModifier();
					mapped.set((IGiKbGelModifier)rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbGelInstruction",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbGelInstruction");
			}
		}
	}

	@Override
	public IGiKbGelInstructionH newHRec() {
		IGiKbGelInstructionH hrec =
			new GiKbBuffGelInstructionH();
		return( hrec );
	}

	public GiKbBuffGelInstructionH ensureHRec(IGiKbGelInstructionH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof GiKbBuffGelInstructionH) {
			return ((GiKbBuffGelInstructionH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IGiKbGelInstruction.CLASS_CODE: {
					GiKbBuffGelInstructionH mapped = new GiKbBuffGelInstructionH();
					mapped.set(hrec);
					return(mapped); }
				case IGiKbGelIterator.CLASS_CODE: {
					GiKbBuffGelIteratorH mapped = new GiKbBuffGelIteratorH();
					mapped.set((IGiKbGelIteratorH)hrec);
					return(mapped); }
				case IGiKbGelSpread.CLASS_CODE: {
					GiKbBuffGelSpreadH mapped = new GiKbBuffGelSpreadH();
					mapped.set((IGiKbGelSpreadH)hrec);
					return(mapped); }
				case IGiKbGelPop.CLASS_CODE: {
					GiKbBuffGelPopH mapped = new GiKbBuffGelPopH();
					mapped.set((IGiKbGelPopH)hrec);
					return(mapped); }
				case IGiKbGelPrefixLine.CLASS_CODE: {
					GiKbBuffGelPrefixLineH mapped = new GiKbBuffGelPrefixLineH();
					mapped.set((IGiKbGelPrefixLineH)hrec);
					return(mapped); }
				case IGiKbGelReference.CLASS_CODE: {
					GiKbBuffGelReferenceH mapped = new GiKbBuffGelReferenceH();
					mapped.set((IGiKbGelReferenceH)hrec);
					return(mapped); }
				case IGiKbGelCall.CLASS_CODE: {
					GiKbBuffGelCallH mapped = new GiKbBuffGelCallH();
					mapped.set((IGiKbGelCallH)hrec);
					return(mapped); }
				case IGiKbGelSequence.CLASS_CODE: {
					GiKbBuffGelSequenceH mapped = new GiKbBuffGelSequenceH();
					mapped.set((IGiKbGelSequenceH)hrec);
					return(mapped); }
				case IGiKbGelExecutable.CLASS_CODE: {
					GiKbBuffGelExecutableH mapped = new GiKbBuffGelExecutableH();
					mapped.set((IGiKbGelExecutableH)hrec);
					return(mapped); }
				case IGiKbGelSwitch.CLASS_CODE: {
					GiKbBuffGelSwitchH mapped = new GiKbBuffGelSwitchH();
					mapped.set((IGiKbGelSwitchH)hrec);
					return(mapped); }
				case IGiKbGelBoilerplate.CLASS_CODE: {
					GiKbBuffGelBoilerplateH mapped = new GiKbBuffGelBoilerplateH();
					mapped.set((IGiKbGelBoilerplateH)hrec);
					return(mapped); }
				case IGiKbGelError.CLASS_CODE: {
					GiKbBuffGelErrorH mapped = new GiKbBuffGelErrorH();
					mapped.set((IGiKbGelErrorH)hrec);
					return(mapped); }
				case IGiKbGelBuiltin.CLASS_CODE: {
					GiKbBuffGelBuiltinH mapped = new GiKbBuffGelBuiltinH();
					mapped.set((IGiKbGelBuiltinH)hrec);
					return(mapped); }
				case IGiKbGelConstrain.CLASS_CODE: {
					GiKbBuffGelConstrainH mapped = new GiKbBuffGelConstrainH();
					mapped.set((IGiKbGelConstrainH)hrec);
					return(mapped); }
				case IGiKbGelCounter.CLASS_CODE: {
					GiKbBuffGelCounterH mapped = new GiKbBuffGelCounterH();
					mapped.set((IGiKbGelCounterH)hrec);
					return(mapped); }
				case IGiKbGelExpansion.CLASS_CODE: {
					GiKbBuffGelExpansionH mapped = new GiKbBuffGelExpansionH();
					mapped.set((IGiKbGelExpansionH)hrec);
					return(mapped); }
				case IGiKbGelModifier.CLASS_CODE: {
					GiKbBuffGelModifierH mapped = new GiKbBuffGelModifierH();
					mapped.set((IGiKbGelModifierH)hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbGelInstruction",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbGelInstruction");
			}
		}
	}
}
