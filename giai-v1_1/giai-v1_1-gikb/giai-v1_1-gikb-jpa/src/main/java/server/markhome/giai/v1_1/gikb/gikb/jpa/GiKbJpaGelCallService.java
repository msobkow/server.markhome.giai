// Description: Java 25 Spring JPA Service for GelCall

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

import java.io.Serializable;
import java.math.*;
import java.time.*;
import java.util.*;
import jakarta.persistence.*;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.CFXmlUtil;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import server.markhome.giai.v1_1.gikb.gikb.*;

/**
 *	Service for the GiKbGelCall entities defined in server.markhome.giai.v1_1.gikb.gikb.jpa
 *	using the GiKbGelCallRepository to access them.
 */
@Service("gikb11JpaGelCallService")
public class GiKbJpaGelCallService {

	@Autowired
	@Qualifier("gikb11EntityManagerFactory")
	private LocalContainerEntityManagerFactoryBean gikb11EntityManagerFactory;

	@Autowired
	private GiKbJpaGelCallRepository gikb11GelCallRepository;

	/**
	 *	Create an entity, generating any database keys required along the way.
	 *
	 *		@param	data	The entity to be instantiated; must be a specific instance of GiKbJpaGelCall, not a subclass.
	 *
	 *		@return The updated/created entity.
	 */
	@Transactional(propagation = Propagation.REQUIRED,rollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelCall create(GiKbJpaGelCall data) {
		final String S_ProcName = "create";
		if (data == null) {
			return( null );
		}
		long originalRequiredGelInstId = data.getPKey().getRequiredGelInstId();
		boolean generatedRequiredGelInstId = false;
		if (data.getRequiredOwnerTenant() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Owner",
				"Owner",
				"data.requiredOwnerTenant",
				"data.requiredOwnerTenant",
				"Tenant",
				"Tenant",
				null);
		}
		if (data.getRequiredContainerGelCache() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Container",
				"Container",
				"data.requiredContainerGelCache",
				"data.requiredContainerGelCache",
				"GelCache",
				"GelCache",
				null);
		}
		if( data.getOptionalChainInstTenantId() != null && data.getOptionalChainInstTenantId().compareTo(IGiKbGelInstruction.CHAININSTTENANTID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalChainInstTenantId()",
				data.getOptionalChainInstTenantId(),
				IGiKbGelInstruction.CHAININSTTENANTID_MIN_VALUE );
		}
		if( data.getOptionalChainInstGelCacheId() != null && data.getOptionalChainInstGelCacheId().compareTo(IGiKbGelInstruction.CHAININSTGELCACHEID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalChainInstGelCacheId()",
				data.getOptionalChainInstGelCacheId(),
				IGiKbGelInstruction.CHAININSTGELCACHEID_MIN_VALUE );
		}
		if( data.getOptionalChainInstGelInstId() != null && data.getOptionalChainInstGelInstId().compareTo(IGiKbGelInstruction.CHAININSTGELINSTID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalChainInstGelInstId()",
				data.getOptionalChainInstGelInstId(),
				IGiKbGelInstruction.CHAININSTGELINSTID_MIN_VALUE );
		}
		if(data.getRequiredSourceText() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredSourceText");
		}
		if( data.getOptionalSeqInstTenantId() != null && data.getOptionalSeqInstTenantId().compareTo(IGiKbGelCall.SEQINSTTENANTID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalSeqInstTenantId()",
				data.getOptionalSeqInstTenantId(),
				IGiKbGelCall.SEQINSTTENANTID_MIN_VALUE );
		}
		if( data.getOptionalSeqInstGelCacheId() != null && data.getOptionalSeqInstGelCacheId().compareTo(IGiKbGelCall.SEQINSTGELCACHEID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalSeqInstGelCacheId()",
				data.getOptionalSeqInstGelCacheId(),
				IGiKbGelCall.SEQINSTGELCACHEID_MIN_VALUE );
		}
		if( data.getOptionalSeqInstId() != null && data.getOptionalSeqInstId().compareTo(IGiKbGelCall.SEQINSTID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalSeqInstId()",
				data.getOptionalSeqInstId(),
				IGiKbGelCall.SEQINSTID_MIN_VALUE );
		}
		if( data.getOptionalCallInstTenantId() != null && data.getOptionalCallInstTenantId().compareTo(IGiKbGelCall.CALLINSTTENANTID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalCallInstTenantId()",
				data.getOptionalCallInstTenantId(),
				IGiKbGelCall.CALLINSTTENANTID_MIN_VALUE );
		}
		if( data.getOptionalCallInstGelCacheId() != null && data.getOptionalCallInstGelCacheId().compareTo(IGiKbGelCall.CALLINSTGELCACHEID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalCallInstGelCacheId()",
				data.getOptionalCallInstGelCacheId(),
				IGiKbGelCall.CALLINSTGELCACHEID_MIN_VALUE );
		}
		if( data.getOptionalCallInstId() != null && data.getOptionalCallInstId().compareTo(IGiKbGelCall.CALLINSTID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalCallInstId()",
				data.getOptionalCallInstId(),
				IGiKbGelCall.CALLINSTID_MIN_VALUE );
		}
		if( data.getOptionalPrevInstTenantId() != null && data.getOptionalPrevInstTenantId().compareTo(IGiKbGelCall.PREVINSTTENANTID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalPrevInstTenantId()",
				data.getOptionalPrevInstTenantId(),
				IGiKbGelCall.PREVINSTTENANTID_MIN_VALUE );
		}
		if( data.getOptionalPrevInstGelCacheId() != null && data.getOptionalPrevInstGelCacheId().compareTo(IGiKbGelCall.PREVINSTGELCACHEID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalPrevInstGelCacheId()",
				data.getOptionalPrevInstGelCacheId(),
				IGiKbGelCall.PREVINSTGELCACHEID_MIN_VALUE );
		}
		if( data.getOptionalPrevInstGelInstId() != null && data.getOptionalPrevInstGelInstId().compareTo(IGiKbGelCall.PREVINSTGELINSTID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalPrevInstGelInstId()",
				data.getOptionalPrevInstGelInstId(),
				IGiKbGelCall.PREVINSTGELINSTID_MIN_VALUE );
		}
		if( data.getOptionalNextInstTenantId() != null && data.getOptionalNextInstTenantId().compareTo(IGiKbGelCall.NEXTINSTTENANTID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalNextInstTenantId()",
				data.getOptionalNextInstTenantId(),
				IGiKbGelCall.NEXTINSTTENANTID_MIN_VALUE );
		}
		if( data.getOptionalNextInstGelCacheId() != null && data.getOptionalNextInstGelCacheId().compareTo(IGiKbGelCall.NEXTINSTGELCACHEID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalNextInstGelCacheId()",
				data.getOptionalNextInstGelCacheId(),
				IGiKbGelCall.NEXTINSTGELCACHEID_MIN_VALUE );
		}
		if( data.getOptionalNextInstGelInstId() != null && data.getOptionalNextInstGelInstId().compareTo(IGiKbGelCall.NEXTINSTGELINSTID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalNextInstGelInstId()",
				data.getOptionalNextInstGelInstId(),
				IGiKbGelCall.NEXTINSTGELINSTID_MIN_VALUE );
		}
		try {
			if(data.getPKey() != null && gikb11GelCallRepository.existsById((GiKbJpaGelInstructionPKey)data.getPKey())) {
				return( (GiKbJpaGelCall)(gikb11GelCallRepository.findById((GiKbJpaGelInstructionPKey)(data.getPKey())).get()));
			}
			if (data.getRequiredRevision() <= 0) {
				data.setRequiredRevision(1);
			}
			return gikb11GelCallRepository.save(data);
		}
		catch(Exception ex) {
				if(generatedRequiredGelInstId) {
					data.setRequiredGelInstId(originalRequiredGelInstId);
				}
			throw new CFDbException(getClass(),
				S_ProcName,
				ex);
		}
	}

	/**
	 *	Update an existing entity.
	 *
	 *		@param	data	The entity to be updated.
	 *
	 *		@return The updated entity.
	 */
	@Transactional(propagation = Propagation.REQUIRED,rollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelCall update(GiKbJpaGelCall data) {
		final String S_ProcName = "update";
		if (data == null) {
			return( null );
		}
		if (data.getPKey() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.getPKey()");
		}
		if (data.getRequiredOwnerTenant() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Owner",
				"Owner",
				"data.requiredOwnerTenant",
				"data.requiredOwnerTenant",
				"Tenant",
				"Tenant",
				null);
		}
		if (data.getRequiredContainerGelCache() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Container",
				"Container",
				"data.requiredContainerGelCache",
				"data.requiredContainerGelCache",
				"GelCache",
				"GelCache",
				null);
		}
		if( data.getOptionalChainInstTenantId() != null && data.getOptionalChainInstTenantId().compareTo(IGiKbGelInstruction.CHAININSTTENANTID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalChainInstTenantId()",
				data.getOptionalChainInstTenantId(),
				IGiKbGelInstruction.CHAININSTTENANTID_MIN_VALUE );
		}
		if( data.getOptionalChainInstGelCacheId() != null && data.getOptionalChainInstGelCacheId().compareTo(IGiKbGelInstruction.CHAININSTGELCACHEID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalChainInstGelCacheId()",
				data.getOptionalChainInstGelCacheId(),
				IGiKbGelInstruction.CHAININSTGELCACHEID_MIN_VALUE );
		}
		if( data.getOptionalChainInstGelInstId() != null && data.getOptionalChainInstGelInstId().compareTo(IGiKbGelInstruction.CHAININSTGELINSTID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalChainInstGelInstId()",
				data.getOptionalChainInstGelInstId(),
				IGiKbGelInstruction.CHAININSTGELINSTID_MIN_VALUE );
		}
		if(data.getRequiredSourceText() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredSourceText");
		}
		if( data.getOptionalSeqInstTenantId() != null && data.getOptionalSeqInstTenantId().compareTo(IGiKbGelCall.SEQINSTTENANTID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalSeqInstTenantId()",
				data.getOptionalSeqInstTenantId(),
				IGiKbGelCall.SEQINSTTENANTID_MIN_VALUE );
		}
		if( data.getOptionalSeqInstGelCacheId() != null && data.getOptionalSeqInstGelCacheId().compareTo(IGiKbGelCall.SEQINSTGELCACHEID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalSeqInstGelCacheId()",
				data.getOptionalSeqInstGelCacheId(),
				IGiKbGelCall.SEQINSTGELCACHEID_MIN_VALUE );
		}
		if( data.getOptionalSeqInstId() != null && data.getOptionalSeqInstId().compareTo(IGiKbGelCall.SEQINSTID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalSeqInstId()",
				data.getOptionalSeqInstId(),
				IGiKbGelCall.SEQINSTID_MIN_VALUE );
		}
		if( data.getOptionalCallInstTenantId() != null && data.getOptionalCallInstTenantId().compareTo(IGiKbGelCall.CALLINSTTENANTID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalCallInstTenantId()",
				data.getOptionalCallInstTenantId(),
				IGiKbGelCall.CALLINSTTENANTID_MIN_VALUE );
		}
		if( data.getOptionalCallInstGelCacheId() != null && data.getOptionalCallInstGelCacheId().compareTo(IGiKbGelCall.CALLINSTGELCACHEID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalCallInstGelCacheId()",
				data.getOptionalCallInstGelCacheId(),
				IGiKbGelCall.CALLINSTGELCACHEID_MIN_VALUE );
		}
		if( data.getOptionalCallInstId() != null && data.getOptionalCallInstId().compareTo(IGiKbGelCall.CALLINSTID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalCallInstId()",
				data.getOptionalCallInstId(),
				IGiKbGelCall.CALLINSTID_MIN_VALUE );
		}
		if( data.getOptionalPrevInstTenantId() != null && data.getOptionalPrevInstTenantId().compareTo(IGiKbGelCall.PREVINSTTENANTID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalPrevInstTenantId()",
				data.getOptionalPrevInstTenantId(),
				IGiKbGelCall.PREVINSTTENANTID_MIN_VALUE );
		}
		if( data.getOptionalPrevInstGelCacheId() != null && data.getOptionalPrevInstGelCacheId().compareTo(IGiKbGelCall.PREVINSTGELCACHEID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalPrevInstGelCacheId()",
				data.getOptionalPrevInstGelCacheId(),
				IGiKbGelCall.PREVINSTGELCACHEID_MIN_VALUE );
		}
		if( data.getOptionalPrevInstGelInstId() != null && data.getOptionalPrevInstGelInstId().compareTo(IGiKbGelCall.PREVINSTGELINSTID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalPrevInstGelInstId()",
				data.getOptionalPrevInstGelInstId(),
				IGiKbGelCall.PREVINSTGELINSTID_MIN_VALUE );
		}
		if( data.getOptionalNextInstTenantId() != null && data.getOptionalNextInstTenantId().compareTo(IGiKbGelCall.NEXTINSTTENANTID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalNextInstTenantId()",
				data.getOptionalNextInstTenantId(),
				IGiKbGelCall.NEXTINSTTENANTID_MIN_VALUE );
		}
		if( data.getOptionalNextInstGelCacheId() != null && data.getOptionalNextInstGelCacheId().compareTo(IGiKbGelCall.NEXTINSTGELCACHEID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalNextInstGelCacheId()",
				data.getOptionalNextInstGelCacheId(),
				IGiKbGelCall.NEXTINSTGELCACHEID_MIN_VALUE );
		}
		if( data.getOptionalNextInstGelInstId() != null && data.getOptionalNextInstGelInstId().compareTo(IGiKbGelCall.NEXTINSTGELINSTID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalNextInstGelInstId()",
				data.getOptionalNextInstGelInstId(),
				IGiKbGelCall.NEXTINSTGELINSTID_MIN_VALUE );
		}
		// Ensure the entity exists and that the revision matches
		GiKbJpaGelCall existing = gikb11GelCallRepository.findById((GiKbJpaGelInstructionPKey)(data.getPKey()))
			.orElseThrow(() -> new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey()));
		if (existing.getRequiredRevision() != data.getRequiredRevision()) {
			throw new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey());
		}
		// Apply superior data relationships of GiKbGelInstruction to existing object
		existing.setOptionalLookupChainInst(data.getOptionalLookupChainInst());
		// Apply data columns of GiKbGelInstruction to existing object
		existing.setOptionalChainInstTenantId(data.getOptionalChainInstTenantId());
		existing.setOptionalChainInstGelCacheId(data.getOptionalChainInstGelCacheId());
		existing.setOptionalChainInstGelInstId(data.getOptionalChainInstGelInstId());
		existing.setRequiredSourceText(data.getRequiredSourceText());
		// Apply superior data relationships of GiKbGelCall to existing object
		existing.setOptionalParentSeqInst(data.getOptionalParentSeqInst());
		existing.setOptionalLookupCallInst(data.getOptionalLookupCallInst());
		existing.setOptionalLookupPrevInst(data.getOptionalLookupPrevInst());
		existing.setOptionalLookupNextInst(data.getOptionalLookupNextInst());
		// Apply data columns of GiKbGelCall to existing object
		existing.setOptionalSeqInstTenantId(data.getOptionalSeqInstTenantId());
		existing.setOptionalSeqInstGelCacheId(data.getOptionalSeqInstGelCacheId());
		existing.setOptionalSeqInstId(data.getOptionalSeqInstId());
		existing.setOptionalCallInstTenantId(data.getOptionalCallInstTenantId());
		existing.setOptionalCallInstGelCacheId(data.getOptionalCallInstGelCacheId());
		existing.setOptionalCallInstId(data.getOptionalCallInstId());
		existing.setOptionalPrevInstTenantId(data.getOptionalPrevInstTenantId());
		existing.setOptionalPrevInstGelCacheId(data.getOptionalPrevInstGelCacheId());
		existing.setOptionalPrevInstGelInstId(data.getOptionalPrevInstGelInstId());
		existing.setOptionalNextInstTenantId(data.getOptionalNextInstTenantId());
		existing.setOptionalNextInstGelCacheId(data.getOptionalNextInstGelCacheId());
		existing.setOptionalNextInstGelInstId(data.getOptionalNextInstGelInstId());
		// Save the changes we've made
		return gikb11GelCallRepository.save(existing);
	}

	/**
	 *	Argument-cored find database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredTenantId
	 *		@param requiredGelCacheId
	 *		@param requiredGelInstId
	 *
	 *		@return The retrieved entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelCall find(@Param("tenantId") long requiredTenantId,
		@Param("gelCacheId") long requiredGelCacheId,
		@Param("gelInstId") long requiredGelInstId) {
		return( gikb11GelCallRepository.get(requiredTenantId,
			requiredGelCacheId,
			requiredGelInstId));
	}

	/**
	 *	IGiKbGelInstructionPKey based find method for object-cored access.
	 *
	 *		@param key The key of the entity to be find.
	 *
	 *		@return The entity find, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelCall find(IGiKbGelInstructionPKey key) {
		return( gikb11GelCallRepository.get(key.getRequiredTenantId(), key.getRequiredGelCacheId(), key.getRequiredGelInstId()));
	}

	/**
	 *	Retrieve all entities from the repository
	 *
	 *		@return The list of retrieved entities, which may be empty
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelCall> findAll() {
		return( gikb11GelCallRepository.findAll() );
	}

	// GiKbGelInstruction specified index finders

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbGelInstructionByTenantIdxKey as arguments.
	 *
	 *		@param requiredTenantId
	 *
	 *		@return List&lt;GiKbJpaGelCall&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelCall> findByTenantIdx(@Param("tenantId") long requiredTenantId) {
		return( gikb11GelCallRepository.findByTenantIdx(requiredTenantId));
	}

	/**
	 *	IGiKbGelInstructionByTenantIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbGelInstructionByTenantIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelCall> findByTenantIdx(IGiKbGelInstructionByTenantIdxKey key) {
		return( gikb11GelCallRepository.findByTenantIdx(key.getRequiredTenantId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbGelInstructionByGelCacheIdxKey as arguments.
	 *
	 *		@param requiredTenantId
	 *		@param requiredGelCacheId
	 *
	 *		@return List&lt;GiKbJpaGelCall&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelCall> findByGelCacheIdx(@Param("tenantId") long requiredTenantId,
		@Param("gelCacheId") long requiredGelCacheId) {
		return( gikb11GelCallRepository.findByGelCacheIdx(requiredTenantId,
			requiredGelCacheId));
	}

	/**
	 *	IGiKbGelInstructionByGelCacheIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbGelInstructionByGelCacheIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelCall> findByGelCacheIdx(IGiKbGelInstructionByGelCacheIdxKey key) {
		return( gikb11GelCallRepository.findByGelCacheIdx(key.getRequiredTenantId(), key.getRequiredGelCacheId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbGelInstructionByChainIdxKey as arguments.
	 *
	 *		@param optionalChainInstTenantId
	 *		@param optionalChainInstGelCacheId
	 *		@param optionalChainInstGelInstId
	 *
	 *		@return List&lt;GiKbJpaGelCall&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelCall> findByChainIdx(@Param("chainInstTenantId") Long optionalChainInstTenantId,
		@Param("chainInstGelCacheId") Long optionalChainInstGelCacheId,
		@Param("chainInstGelInstId") Long optionalChainInstGelInstId) {
		return( gikb11GelCallRepository.findByChainIdx(optionalChainInstTenantId,
			optionalChainInstGelCacheId,
			optionalChainInstGelInstId));
	}

	/**
	 *	IGiKbGelInstructionByChainIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbGelInstructionByChainIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelCall> findByChainIdx(IGiKbGelInstructionByChainIdxKey key) {
		return( gikb11GelCallRepository.findByChainIdx(key.getOptionalChainInstTenantId(), key.getOptionalChainInstGelCacheId(), key.getOptionalChainInstGelInstId()));
	}

	// GiKbGelCall specified index finders

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbGelCallByCacheIdxKey as arguments.
	 *
	 *		@param requiredTenantId
	 *		@param requiredGelCacheId
	 *
	 *		@return List&lt;GiKbJpaGelCall&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelCall> findByCacheIdx(@Param("tenantId") long requiredTenantId,
		@Param("gelCacheId") long requiredGelCacheId) {
		return( gikb11GelCallRepository.findByCacheIdx(requiredTenantId,
			requiredGelCacheId));
	}

	/**
	 *	IGiKbGelCallByCacheIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbGelCallByCacheIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelCall> findByCacheIdx(IGiKbGelCallByCacheIdxKey key) {
		return( gikb11GelCallRepository.findByCacheIdx(key.getRequiredTenantId(), key.getRequiredGelCacheId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbGelCallBySeqIdxKey as arguments.
	 *
	 *		@param optionalSeqInstTenantId
	 *		@param optionalSeqInstGelCacheId
	 *		@param optionalSeqInstId
	 *
	 *		@return List&lt;GiKbJpaGelCall&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelCall> findBySeqIdx(@Param("seqInstTenantId") Long optionalSeqInstTenantId,
		@Param("seqInstGelCacheId") Long optionalSeqInstGelCacheId,
		@Param("seqInstId") Long optionalSeqInstId) {
		return( gikb11GelCallRepository.findBySeqIdx(optionalSeqInstTenantId,
			optionalSeqInstGelCacheId,
			optionalSeqInstId));
	}

	/**
	 *	IGiKbGelCallBySeqIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbGelCallBySeqIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelCall> findBySeqIdx(IGiKbGelCallBySeqIdxKey key) {
		return( gikb11GelCallRepository.findBySeqIdx(key.getOptionalSeqInstTenantId(), key.getOptionalSeqInstGelCacheId(), key.getOptionalSeqInstId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbGelCallByCallInstIdxKey as arguments.
	 *
	 *		@param optionalCallInstTenantId
	 *		@param optionalCallInstGelCacheId
	 *		@param optionalCallInstId
	 *
	 *		@return List&lt;GiKbJpaGelCall&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelCall> findByCallInstIdx(@Param("callInstTenantId") Long optionalCallInstTenantId,
		@Param("callInstGelCacheId") Long optionalCallInstGelCacheId,
		@Param("callInstId") Long optionalCallInstId) {
		return( gikb11GelCallRepository.findByCallInstIdx(optionalCallInstTenantId,
			optionalCallInstGelCacheId,
			optionalCallInstId));
	}

	/**
	 *	IGiKbGelCallByCallInstIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbGelCallByCallInstIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelCall> findByCallInstIdx(IGiKbGelCallByCallInstIdxKey key) {
		return( gikb11GelCallRepository.findByCallInstIdx(key.getOptionalCallInstTenantId(), key.getOptionalCallInstGelCacheId(), key.getOptionalCallInstId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbGelCallByPrevInstIdxKey as arguments.
	 *
	 *		@param optionalPrevInstTenantId
	 *		@param optionalPrevInstGelCacheId
	 *		@param optionalPrevInstGelInstId
	 *
	 *		@return List&lt;GiKbJpaGelCall&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelCall> findByPrevInstIdx(@Param("prevInstTenantId") Long optionalPrevInstTenantId,
		@Param("prevInstGelCacheId") Long optionalPrevInstGelCacheId,
		@Param("prevInstGelInstId") Long optionalPrevInstGelInstId) {
		return( gikb11GelCallRepository.findByPrevInstIdx(optionalPrevInstTenantId,
			optionalPrevInstGelCacheId,
			optionalPrevInstGelInstId));
	}

	/**
	 *	IGiKbGelCallByPrevInstIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbGelCallByPrevInstIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelCall> findByPrevInstIdx(IGiKbGelCallByPrevInstIdxKey key) {
		return( gikb11GelCallRepository.findByPrevInstIdx(key.getOptionalPrevInstTenantId(), key.getOptionalPrevInstGelCacheId(), key.getOptionalPrevInstGelInstId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbGelCallByNextInstIdxKey as arguments.
	 *
	 *		@param optionalNextInstTenantId
	 *		@param optionalNextInstGelCacheId
	 *		@param optionalNextInstGelInstId
	 *
	 *		@return List&lt;GiKbJpaGelCall&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelCall> findByNextInstIdx(@Param("nextInstTenantId") Long optionalNextInstTenantId,
		@Param("nextInstGelCacheId") Long optionalNextInstGelCacheId,
		@Param("nextInstGelInstId") Long optionalNextInstGelInstId) {
		return( gikb11GelCallRepository.findByNextInstIdx(optionalNextInstTenantId,
			optionalNextInstGelCacheId,
			optionalNextInstGelInstId));
	}

	/**
	 *	IGiKbGelCallByNextInstIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbGelCallByNextInstIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelCall> findByNextInstIdx(IGiKbGelCallByNextInstIdxKey key) {
		return( gikb11GelCallRepository.findByNextInstIdx(key.getOptionalNextInstTenantId(), key.getOptionalNextInstGelCacheId(), key.getOptionalNextInstGelInstId()));
	}

	// GiKbGelInstruction specified lock-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *		@param requiredGelCacheId
	 *		@param requiredGelInstId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelCall lockByPIdx(@Param("tenantId") long requiredTenantId,
		@Param("gelCacheId") long requiredGelCacheId,
		@Param("gelInstId") long requiredGelInstId) {
		return( gikb11GelCallRepository.lockByPIdx(requiredTenantId,
			requiredGelCacheId,
			requiredGelInstId));
	}

	/**
	 *	IGiKbGelInstructionPKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelCall lockByPIdx(IGiKbGelInstructionPKey key) {
		return( gikb11GelCallRepository.lockByPIdx(key.getRequiredTenantId(), key.getRequiredGelCacheId(), key.getRequiredGelInstId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelCall> lockByTenantIdx(@Param("tenantId") long requiredTenantId) {
		return( gikb11GelCallRepository.lockByTenantIdx(requiredTenantId));
	}

	/**
	 *	IGiKbGelInstructionByTenantIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelCall> lockByTenantIdx(IGiKbGelInstructionByTenantIdxKey key) {
		return( gikb11GelCallRepository.lockByTenantIdx(key.getRequiredTenantId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *		@param requiredGelCacheId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelCall> lockByGelCacheIdx(@Param("tenantId") long requiredTenantId,
		@Param("gelCacheId") long requiredGelCacheId) {
		return( gikb11GelCallRepository.lockByGelCacheIdx(requiredTenantId,
			requiredGelCacheId));
	}

	/**
	 *	IGiKbGelInstructionByGelCacheIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelCall> lockByGelCacheIdx(IGiKbGelInstructionByGelCacheIdxKey key) {
		return( gikb11GelCallRepository.lockByGelCacheIdx(key.getRequiredTenantId(), key.getRequiredGelCacheId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalChainInstTenantId
	 *		@param optionalChainInstGelCacheId
	 *		@param optionalChainInstGelInstId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelCall> lockByChainIdx(@Param("chainInstTenantId") Long optionalChainInstTenantId,
		@Param("chainInstGelCacheId") Long optionalChainInstGelCacheId,
		@Param("chainInstGelInstId") Long optionalChainInstGelInstId) {
		return( gikb11GelCallRepository.lockByChainIdx(optionalChainInstTenantId,
			optionalChainInstGelCacheId,
			optionalChainInstGelInstId));
	}

	/**
	 *	IGiKbGelInstructionByChainIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelCall> lockByChainIdx(IGiKbGelInstructionByChainIdxKey key) {
		return( gikb11GelCallRepository.lockByChainIdx(key.getOptionalChainInstTenantId(), key.getOptionalChainInstGelCacheId(), key.getOptionalChainInstGelInstId()));
	}

	// GiKbGelCall specified lock-by-index methods

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *		@param requiredGelCacheId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelCall> lockByCacheIdx(@Param("tenantId") long requiredTenantId,
		@Param("gelCacheId") long requiredGelCacheId) {
		return( gikb11GelCallRepository.lockByCacheIdx(requiredTenantId,
			requiredGelCacheId));
	}

	/**
	 *	IGiKbGelCallByCacheIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelCall> lockByCacheIdx(IGiKbGelCallByCacheIdxKey key) {
		return( gikb11GelCallRepository.lockByCacheIdx(key.getRequiredTenantId(), key.getRequiredGelCacheId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalSeqInstTenantId
	 *		@param optionalSeqInstGelCacheId
	 *		@param optionalSeqInstId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelCall> lockBySeqIdx(@Param("seqInstTenantId") Long optionalSeqInstTenantId,
		@Param("seqInstGelCacheId") Long optionalSeqInstGelCacheId,
		@Param("seqInstId") Long optionalSeqInstId) {
		return( gikb11GelCallRepository.lockBySeqIdx(optionalSeqInstTenantId,
			optionalSeqInstGelCacheId,
			optionalSeqInstId));
	}

	/**
	 *	IGiKbGelCallBySeqIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelCall> lockBySeqIdx(IGiKbGelCallBySeqIdxKey key) {
		return( gikb11GelCallRepository.lockBySeqIdx(key.getOptionalSeqInstTenantId(), key.getOptionalSeqInstGelCacheId(), key.getOptionalSeqInstId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalCallInstTenantId
	 *		@param optionalCallInstGelCacheId
	 *		@param optionalCallInstId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelCall> lockByCallInstIdx(@Param("callInstTenantId") Long optionalCallInstTenantId,
		@Param("callInstGelCacheId") Long optionalCallInstGelCacheId,
		@Param("callInstId") Long optionalCallInstId) {
		return( gikb11GelCallRepository.lockByCallInstIdx(optionalCallInstTenantId,
			optionalCallInstGelCacheId,
			optionalCallInstId));
	}

	/**
	 *	IGiKbGelCallByCallInstIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelCall> lockByCallInstIdx(IGiKbGelCallByCallInstIdxKey key) {
		return( gikb11GelCallRepository.lockByCallInstIdx(key.getOptionalCallInstTenantId(), key.getOptionalCallInstGelCacheId(), key.getOptionalCallInstId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalPrevInstTenantId
	 *		@param optionalPrevInstGelCacheId
	 *		@param optionalPrevInstGelInstId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelCall> lockByPrevInstIdx(@Param("prevInstTenantId") Long optionalPrevInstTenantId,
		@Param("prevInstGelCacheId") Long optionalPrevInstGelCacheId,
		@Param("prevInstGelInstId") Long optionalPrevInstGelInstId) {
		return( gikb11GelCallRepository.lockByPrevInstIdx(optionalPrevInstTenantId,
			optionalPrevInstGelCacheId,
			optionalPrevInstGelInstId));
	}

	/**
	 *	IGiKbGelCallByPrevInstIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelCall> lockByPrevInstIdx(IGiKbGelCallByPrevInstIdxKey key) {
		return( gikb11GelCallRepository.lockByPrevInstIdx(key.getOptionalPrevInstTenantId(), key.getOptionalPrevInstGelCacheId(), key.getOptionalPrevInstGelInstId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalNextInstTenantId
	 *		@param optionalNextInstGelCacheId
	 *		@param optionalNextInstGelInstId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelCall> lockByNextInstIdx(@Param("nextInstTenantId") Long optionalNextInstTenantId,
		@Param("nextInstGelCacheId") Long optionalNextInstGelCacheId,
		@Param("nextInstGelInstId") Long optionalNextInstGelInstId) {
		return( gikb11GelCallRepository.lockByNextInstIdx(optionalNextInstTenantId,
			optionalNextInstGelCacheId,
			optionalNextInstGelInstId));
	}

	/**
	 *	IGiKbGelCallByNextInstIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelCall> lockByNextInstIdx(IGiKbGelCallByNextInstIdxKey key) {
		return( gikb11GelCallRepository.lockByNextInstIdx(key.getOptionalNextInstTenantId(), key.getOptionalNextInstGelCacheId(), key.getOptionalNextInstGelInstId()));
	}

	// GiKbGelInstruction specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *		@param requiredGelCacheId
	 *		@param requiredGelInstId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByPIdx(@Param("tenantId") long requiredTenantId,
		@Param("gelCacheId") long requiredGelCacheId,
		@Param("gelInstId") long requiredGelInstId) {
		gikb11GelCallRepository.deleteByPIdx(requiredTenantId,
			requiredGelCacheId,
			requiredGelInstId);
	}

	/**
	 *	IGiKbGelInstructionByPIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbGelInstructionByPIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByPIdx(IGiKbGelInstructionPKey key) {
		gikb11GelCallRepository.deleteByPIdx(key.getRequiredTenantId(), key.getRequiredGelCacheId(), key.getRequiredGelInstId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByTenantIdx(@Param("tenantId") long requiredTenantId) {
		gikb11GelCallRepository.deleteByTenantIdx(requiredTenantId);
	}

	/**
	 *	IGiKbGelInstructionByTenantIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbGelInstructionByTenantIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByTenantIdx(IGiKbGelInstructionByTenantIdxKey key) {
		gikb11GelCallRepository.deleteByTenantIdx(key.getRequiredTenantId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *		@param requiredGelCacheId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByGelCacheIdx(@Param("tenantId") long requiredTenantId,
		@Param("gelCacheId") long requiredGelCacheId) {
		gikb11GelCallRepository.deleteByGelCacheIdx(requiredTenantId,
			requiredGelCacheId);
	}

	/**
	 *	IGiKbGelInstructionByGelCacheIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbGelInstructionByGelCacheIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByGelCacheIdx(IGiKbGelInstructionByGelCacheIdxKey key) {
		gikb11GelCallRepository.deleteByGelCacheIdx(key.getRequiredTenantId(), key.getRequiredGelCacheId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalChainInstTenantId
	 *		@param optionalChainInstGelCacheId
	 *		@param optionalChainInstGelInstId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByChainIdx(@Param("chainInstTenantId") Long optionalChainInstTenantId,
		@Param("chainInstGelCacheId") Long optionalChainInstGelCacheId,
		@Param("chainInstGelInstId") Long optionalChainInstGelInstId) {
		gikb11GelCallRepository.deleteByChainIdx(optionalChainInstTenantId,
			optionalChainInstGelCacheId,
			optionalChainInstGelInstId);
	}

	/**
	 *	IGiKbGelInstructionByChainIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbGelInstructionByChainIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByChainIdx(IGiKbGelInstructionByChainIdxKey key) {
		gikb11GelCallRepository.deleteByChainIdx(key.getOptionalChainInstTenantId(), key.getOptionalChainInstGelCacheId(), key.getOptionalChainInstGelInstId());
	}

	// GiKbGelCall specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *		@param requiredGelCacheId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByCacheIdx(@Param("tenantId") long requiredTenantId,
		@Param("gelCacheId") long requiredGelCacheId) {
		gikb11GelCallRepository.deleteByCacheIdx(requiredTenantId,
			requiredGelCacheId);
	}

	/**
	 *	IGiKbGelCallByCacheIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbGelCallByCacheIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByCacheIdx(IGiKbGelCallByCacheIdxKey key) {
		gikb11GelCallRepository.deleteByCacheIdx(key.getRequiredTenantId(), key.getRequiredGelCacheId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalSeqInstTenantId
	 *		@param optionalSeqInstGelCacheId
	 *		@param optionalSeqInstId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteBySeqIdx(@Param("seqInstTenantId") Long optionalSeqInstTenantId,
		@Param("seqInstGelCacheId") Long optionalSeqInstGelCacheId,
		@Param("seqInstId") Long optionalSeqInstId) {
		gikb11GelCallRepository.deleteBySeqIdx(optionalSeqInstTenantId,
			optionalSeqInstGelCacheId,
			optionalSeqInstId);
	}

	/**
	 *	IGiKbGelCallBySeqIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbGelCallBySeqIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteBySeqIdx(IGiKbGelCallBySeqIdxKey key) {
		gikb11GelCallRepository.deleteBySeqIdx(key.getOptionalSeqInstTenantId(), key.getOptionalSeqInstGelCacheId(), key.getOptionalSeqInstId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalCallInstTenantId
	 *		@param optionalCallInstGelCacheId
	 *		@param optionalCallInstId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByCallInstIdx(@Param("callInstTenantId") Long optionalCallInstTenantId,
		@Param("callInstGelCacheId") Long optionalCallInstGelCacheId,
		@Param("callInstId") Long optionalCallInstId) {
		gikb11GelCallRepository.deleteByCallInstIdx(optionalCallInstTenantId,
			optionalCallInstGelCacheId,
			optionalCallInstId);
	}

	/**
	 *	IGiKbGelCallByCallInstIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbGelCallByCallInstIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByCallInstIdx(IGiKbGelCallByCallInstIdxKey key) {
		gikb11GelCallRepository.deleteByCallInstIdx(key.getOptionalCallInstTenantId(), key.getOptionalCallInstGelCacheId(), key.getOptionalCallInstId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalPrevInstTenantId
	 *		@param optionalPrevInstGelCacheId
	 *		@param optionalPrevInstGelInstId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByPrevInstIdx(@Param("prevInstTenantId") Long optionalPrevInstTenantId,
		@Param("prevInstGelCacheId") Long optionalPrevInstGelCacheId,
		@Param("prevInstGelInstId") Long optionalPrevInstGelInstId) {
		gikb11GelCallRepository.deleteByPrevInstIdx(optionalPrevInstTenantId,
			optionalPrevInstGelCacheId,
			optionalPrevInstGelInstId);
	}

	/**
	 *	IGiKbGelCallByPrevInstIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbGelCallByPrevInstIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByPrevInstIdx(IGiKbGelCallByPrevInstIdxKey key) {
		gikb11GelCallRepository.deleteByPrevInstIdx(key.getOptionalPrevInstTenantId(), key.getOptionalPrevInstGelCacheId(), key.getOptionalPrevInstGelInstId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalNextInstTenantId
	 *		@param optionalNextInstGelCacheId
	 *		@param optionalNextInstGelInstId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByNextInstIdx(@Param("nextInstTenantId") Long optionalNextInstTenantId,
		@Param("nextInstGelCacheId") Long optionalNextInstGelCacheId,
		@Param("nextInstGelInstId") Long optionalNextInstGelInstId) {
		gikb11GelCallRepository.deleteByNextInstIdx(optionalNextInstTenantId,
			optionalNextInstGelCacheId,
			optionalNextInstGelInstId);
	}

	/**
	 *	IGiKbGelCallByNextInstIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbGelCallByNextInstIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByNextInstIdx(IGiKbGelCallByNextInstIdxKey key) {
		gikb11GelCallRepository.deleteByNextInstIdx(key.getOptionalNextInstTenantId(), key.getOptionalNextInstGelCacheId(), key.getOptionalNextInstGelInstId());
	}

}
