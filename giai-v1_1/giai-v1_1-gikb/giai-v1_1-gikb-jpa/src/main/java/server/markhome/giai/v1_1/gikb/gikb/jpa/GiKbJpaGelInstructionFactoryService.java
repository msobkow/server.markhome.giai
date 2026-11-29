
// Description: Java 25 Factory service implementation for GelInstruction JPA objects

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

package server.markhome.giai.v1_1.gikb.gikb.jpa;

import java.lang.reflect.*;
import java.net.*;
import java.rmi.*;
import java.sql.*;
import java.text.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.giai.v1_1.gikb.gikb.*;

/*
 *	Java 25 Factory service implementation for GelInstruction JPA objects.
 */
public class GiKbJpaGelInstructionFactoryService
    implements IGiKbGelInstructionFactory
{
    public GiKbJpaGelInstructionFactoryService() { }

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGelInstructionPKey newPKey() {
        IGiKbGelInstructionPKey pkey = new GiKbJpaGelInstructionPKey();
        return( pkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelInstructionPKey ensurePKey(IGiKbGelInstructionPKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaGelInstructionPKey) {
			return( (GiKbJpaGelInstructionPKey)key );
		}
		else {
			GiKbJpaGelInstructionPKey mapped = new GiKbJpaGelInstructionPKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			mapped.setRequiredGelCacheId( key.getRequiredGelCacheId() );
			mapped.setRequiredGelInstId( key.getRequiredGelInstId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGelInstructionHPKey newHPKey() {
        IGiKbGelInstructionHPKey hpkey = new GiKbJpaGelInstructionHPKey();
        return( hpkey );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelInstructionHPKey ensureHPKey(IGiKbGelInstructionHPKey key) {
		if (key == null) {
			return( null );
		}
		else if( key instanceof GiKbJpaGelInstructionHPKey) {
			return( (GiKbJpaGelInstructionHPKey)key );
		}
		else {
			GiKbJpaGelInstructionHPKey mapped = new GiKbJpaGelInstructionHPKey();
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
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGelInstructionByTenantIdxKey newByTenantIdxKey() {
		IGiKbGelInstructionByTenantIdxKey key = new GiKbJpaGelInstructionByTenantIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelInstructionByTenantIdxKey ensureByTenantIdxKey(IGiKbGelInstructionByTenantIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaGelInstructionByTenantIdxKey) {
			return( (GiKbJpaGelInstructionByTenantIdxKey)key );
		}
		else {
			GiKbJpaGelInstructionByTenantIdxKey mapped = new GiKbJpaGelInstructionByTenantIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGelInstructionByGelCacheIdxKey newByGelCacheIdxKey() {
		IGiKbGelInstructionByGelCacheIdxKey key = new GiKbJpaGelInstructionByGelCacheIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelInstructionByGelCacheIdxKey ensureByGelCacheIdxKey(IGiKbGelInstructionByGelCacheIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaGelInstructionByGelCacheIdxKey) {
			return( (GiKbJpaGelInstructionByGelCacheIdxKey)key );
		}
		else {
			GiKbJpaGelInstructionByGelCacheIdxKey mapped = new GiKbJpaGelInstructionByGelCacheIdxKey();
			mapped.setRequiredTenantId( key.getRequiredTenantId() );
			mapped.setRequiredGelCacheId( key.getRequiredGelCacheId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGelInstructionByChainIdxKey newByChainIdxKey() {
		IGiKbGelInstructionByChainIdxKey key = new GiKbJpaGelInstructionByChainIdxKey();
	return( key );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelInstructionByChainIdxKey ensureByChainIdxKey(IGiKbGelInstructionByChainIdxKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbJpaGelInstructionByChainIdxKey) {
			return( (GiKbJpaGelInstructionByChainIdxKey)key );
		}
		else {
			GiKbJpaGelInstructionByChainIdxKey mapped = new GiKbJpaGelInstructionByChainIdxKey();
			mapped.setOptionalChainInstTenantId( key.getOptionalChainInstTenantId() );
			mapped.setOptionalChainInstGelCacheId( key.getOptionalChainInstGelCacheId() );
			mapped.setOptionalChainInstGelInstId( key.getOptionalChainInstGelInstId() );
			return( mapped );
		}
	}

    @Override
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    public IGiKbGelInstruction newRec() {
        IGiKbGelInstruction rec = new GiKbJpaGelInstruction();
        return( rec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelInstruction ensureRec(IGiKbGelInstruction rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof GiKbJpaGelInstruction) {
			return( (GiKbJpaGelInstruction)rec );
		}
		else {
			switch(rec.getClassCode()) {
				case IGiKbGelInstruction.CLASS_CODE: {
					GiKbJpaGelInstruction mapped = new GiKbJpaGelInstruction();
					mapped.set(rec);
					return( mapped ); }
				case IGiKbGelIterator.CLASS_CODE: {
					GiKbJpaGelIterator mapped = new GiKbJpaGelIterator();
					mapped.set((IGiKbGelIterator)rec);
					return(mapped); }
				case IGiKbGelSpread.CLASS_CODE: {
					GiKbJpaGelSpread mapped = new GiKbJpaGelSpread();
					mapped.set((IGiKbGelSpread)rec);
					return(mapped); }
				case IGiKbGelPop.CLASS_CODE: {
					GiKbJpaGelPop mapped = new GiKbJpaGelPop();
					mapped.set((IGiKbGelPop)rec);
					return(mapped); }
				case IGiKbGelPrefixLine.CLASS_CODE: {
					GiKbJpaGelPrefixLine mapped = new GiKbJpaGelPrefixLine();
					mapped.set((IGiKbGelPrefixLine)rec);
					return(mapped); }
				case IGiKbGelReference.CLASS_CODE: {
					GiKbJpaGelReference mapped = new GiKbJpaGelReference();
					mapped.set((IGiKbGelReference)rec);
					return(mapped); }
				case IGiKbGelCall.CLASS_CODE: {
					GiKbJpaGelCall mapped = new GiKbJpaGelCall();
					mapped.set((IGiKbGelCall)rec);
					return(mapped); }
				case IGiKbGelSequence.CLASS_CODE: {
					GiKbJpaGelSequence mapped = new GiKbJpaGelSequence();
					mapped.set((IGiKbGelSequence)rec);
					return(mapped); }
				case IGiKbGelExecutable.CLASS_CODE: {
					GiKbJpaGelExecutable mapped = new GiKbJpaGelExecutable();
					mapped.set((IGiKbGelExecutable)rec);
					return(mapped); }
				case IGiKbGelSwitch.CLASS_CODE: {
					GiKbJpaGelSwitch mapped = new GiKbJpaGelSwitch();
					mapped.set((IGiKbGelSwitch)rec);
					return(mapped); }
				case IGiKbGelBoilerplate.CLASS_CODE: {
					GiKbJpaGelBoilerplate mapped = new GiKbJpaGelBoilerplate();
					mapped.set((IGiKbGelBoilerplate)rec);
					return(mapped); }
				case IGiKbGelError.CLASS_CODE: {
					GiKbJpaGelError mapped = new GiKbJpaGelError();
					mapped.set((IGiKbGelError)rec);
					return(mapped); }
				case IGiKbGelBuiltin.CLASS_CODE: {
					GiKbJpaGelBuiltin mapped = new GiKbJpaGelBuiltin();
					mapped.set((IGiKbGelBuiltin)rec);
					return(mapped); }
				case IGiKbGelConstrain.CLASS_CODE: {
					GiKbJpaGelConstrain mapped = new GiKbJpaGelConstrain();
					mapped.set((IGiKbGelConstrain)rec);
					return(mapped); }
				case IGiKbGelCounter.CLASS_CODE: {
					GiKbJpaGelCounter mapped = new GiKbJpaGelCounter();
					mapped.set((IGiKbGelCounter)rec);
					return(mapped); }
				case IGiKbGelExpansion.CLASS_CODE: {
					GiKbJpaGelExpansion mapped = new GiKbJpaGelExpansion();
					mapped.set((IGiKbGelExpansion)rec);
					return(mapped); }
				case IGiKbGelModifier.CLASS_CODE: {
					GiKbJpaGelModifier mapped = new GiKbJpaGelModifier();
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
        IGiKbGelInstructionH hrec = new GiKbJpaGelInstructionH();
        return( hrec );
    }

	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelInstructionH ensureHRec(IGiKbGelInstructionH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof GiKbJpaGelInstructionH) {
			return( (GiKbJpaGelInstructionH)hrec );
		}
		else {
			switch(hrec.getClassCode()) {
				case IGiKbGelInstruction.CLASS_CODE: {
					GiKbJpaGelInstructionH mapped = new GiKbJpaGelInstructionH();
					mapped.set(hrec);
					return( mapped ); }
				case IGiKbGelIterator.CLASS_CODE: {
					GiKbJpaGelIteratorH mapped = new GiKbJpaGelIteratorH();
					mapped.set((IGiKbGelIteratorH)hrec);
					return(mapped); }
				case IGiKbGelSpread.CLASS_CODE: {
					GiKbJpaGelSpreadH mapped = new GiKbJpaGelSpreadH();
					mapped.set((IGiKbGelSpreadH)hrec);
					return(mapped); }
				case IGiKbGelPop.CLASS_CODE: {
					GiKbJpaGelPopH mapped = new GiKbJpaGelPopH();
					mapped.set((IGiKbGelPopH)hrec);
					return(mapped); }
				case IGiKbGelPrefixLine.CLASS_CODE: {
					GiKbJpaGelPrefixLineH mapped = new GiKbJpaGelPrefixLineH();
					mapped.set((IGiKbGelPrefixLineH)hrec);
					return(mapped); }
				case IGiKbGelReference.CLASS_CODE: {
					GiKbJpaGelReferenceH mapped = new GiKbJpaGelReferenceH();
					mapped.set((IGiKbGelReferenceH)hrec);
					return(mapped); }
				case IGiKbGelCall.CLASS_CODE: {
					GiKbJpaGelCallH mapped = new GiKbJpaGelCallH();
					mapped.set((IGiKbGelCallH)hrec);
					return(mapped); }
				case IGiKbGelSequence.CLASS_CODE: {
					GiKbJpaGelSequenceH mapped = new GiKbJpaGelSequenceH();
					mapped.set((IGiKbGelSequenceH)hrec);
					return(mapped); }
				case IGiKbGelExecutable.CLASS_CODE: {
					GiKbJpaGelExecutableH mapped = new GiKbJpaGelExecutableH();
					mapped.set((IGiKbGelExecutableH)hrec);
					return(mapped); }
				case IGiKbGelSwitch.CLASS_CODE: {
					GiKbJpaGelSwitchH mapped = new GiKbJpaGelSwitchH();
					mapped.set((IGiKbGelSwitchH)hrec);
					return(mapped); }
				case IGiKbGelBoilerplate.CLASS_CODE: {
					GiKbJpaGelBoilerplateH mapped = new GiKbJpaGelBoilerplateH();
					mapped.set((IGiKbGelBoilerplateH)hrec);
					return(mapped); }
				case IGiKbGelError.CLASS_CODE: {
					GiKbJpaGelErrorH mapped = new GiKbJpaGelErrorH();
					mapped.set((IGiKbGelErrorH)hrec);
					return(mapped); }
				case IGiKbGelBuiltin.CLASS_CODE: {
					GiKbJpaGelBuiltinH mapped = new GiKbJpaGelBuiltinH();
					mapped.set((IGiKbGelBuiltinH)hrec);
					return(mapped); }
				case IGiKbGelConstrain.CLASS_CODE: {
					GiKbJpaGelConstrainH mapped = new GiKbJpaGelConstrainH();
					mapped.set((IGiKbGelConstrainH)hrec);
					return(mapped); }
				case IGiKbGelCounter.CLASS_CODE: {
					GiKbJpaGelCounterH mapped = new GiKbJpaGelCounterH();
					mapped.set((IGiKbGelCounterH)hrec);
					return(mapped); }
				case IGiKbGelExpansion.CLASS_CODE: {
					GiKbJpaGelExpansionH mapped = new GiKbJpaGelExpansionH();
					mapped.set((IGiKbGelExpansionH)hrec);
					return(mapped); }
				case IGiKbGelModifier.CLASS_CODE: {
					GiKbJpaGelModifierH mapped = new GiKbJpaGelModifierH();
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
