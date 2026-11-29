// Description: Java 25 Spring JPA Service for GelSequence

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
 *	Service for the GiKbGelSequence entities defined in server.markhome.giai.v1_1.gikb.gikb.jpa
 *	using the GiKbGelSequenceRepository to access them.
 */
@Service("gikb11JpaGelSequenceService")
public class GiKbJpaGelSequenceService {

	@Autowired
	@Qualifier("gikb11EntityManagerFactory")
	private LocalContainerEntityManagerFactoryBean gikb11EntityManagerFactory;

	@Autowired
	private GiKbJpaGelSequenceRepository gikb11GelSequenceRepository;

	/**
	 *	Create an entity, generating any database keys required along the way.
	 *
	 *		@param	data	The entity to be instantiated; must be a specific instance of GiKbJpaGelSequence, not a subclass.
	 *
	 *		@return The updated/created entity.
	 */
	@Transactional(propagation = Propagation.REQUIRED,rollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelSequence create(GiKbJpaGelSequence data) {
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
		if( data.getOptionalFirstInstTenantId() != null && data.getOptionalFirstInstTenantId().compareTo(IGiKbGelSequence.FIRSTINSTTENANTID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalFirstInstTenantId()",
				data.getOptionalFirstInstTenantId(),
				IGiKbGelSequence.FIRSTINSTTENANTID_MIN_VALUE );
		}
		if( data.getOptionalFirstInstGelCacheId() != null && data.getOptionalFirstInstGelCacheId().compareTo(IGiKbGelSequence.FIRSTINSTGELCACHEID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalFirstInstGelCacheId()",
				data.getOptionalFirstInstGelCacheId(),
				IGiKbGelSequence.FIRSTINSTGELCACHEID_MIN_VALUE );
		}
		if( data.getOptionalFirstInstId() != null && data.getOptionalFirstInstId().compareTo(IGiKbGelSequence.FIRSTINSTID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalFirstInstId()",
				data.getOptionalFirstInstId(),
				IGiKbGelSequence.FIRSTINSTID_MIN_VALUE );
		}
		if( data.getOptionalLastInstTenantId() != null && data.getOptionalLastInstTenantId().compareTo(IGiKbGelSequence.LASTINSTTENANTID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalLastInstTenantId()",
				data.getOptionalLastInstTenantId(),
				IGiKbGelSequence.LASTINSTTENANTID_MIN_VALUE );
		}
		if( data.getOptionalLastInstGelCacheId() != null && data.getOptionalLastInstGelCacheId().compareTo(IGiKbGelSequence.LASTINSTGELCACHEID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalLastInstGelCacheId()",
				data.getOptionalLastInstGelCacheId(),
				IGiKbGelSequence.LASTINSTGELCACHEID_MIN_VALUE );
		}
		if( data.getOptionalLastInstId() != null && data.getOptionalLastInstId().compareTo(IGiKbGelSequence.LASTINSTID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalLastInstId()",
				data.getOptionalLastInstId(),
				IGiKbGelSequence.LASTINSTID_MIN_VALUE );
		}
		try {
			if(data.getPKey() != null && gikb11GelSequenceRepository.existsById((GiKbJpaGelInstructionPKey)data.getPKey())) {
				return( (GiKbJpaGelSequence)(gikb11GelSequenceRepository.findById((GiKbJpaGelInstructionPKey)(data.getPKey())).get()));
			}
			if (data.getRequiredRevision() <= 0) {
				data.setRequiredRevision(1);
			}
			return gikb11GelSequenceRepository.save(data);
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
	public GiKbJpaGelSequence update(GiKbJpaGelSequence data) {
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
		if( data.getOptionalFirstInstTenantId() != null && data.getOptionalFirstInstTenantId().compareTo(IGiKbGelSequence.FIRSTINSTTENANTID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalFirstInstTenantId()",
				data.getOptionalFirstInstTenantId(),
				IGiKbGelSequence.FIRSTINSTTENANTID_MIN_VALUE );
		}
		if( data.getOptionalFirstInstGelCacheId() != null && data.getOptionalFirstInstGelCacheId().compareTo(IGiKbGelSequence.FIRSTINSTGELCACHEID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalFirstInstGelCacheId()",
				data.getOptionalFirstInstGelCacheId(),
				IGiKbGelSequence.FIRSTINSTGELCACHEID_MIN_VALUE );
		}
		if( data.getOptionalFirstInstId() != null && data.getOptionalFirstInstId().compareTo(IGiKbGelSequence.FIRSTINSTID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalFirstInstId()",
				data.getOptionalFirstInstId(),
				IGiKbGelSequence.FIRSTINSTID_MIN_VALUE );
		}
		if( data.getOptionalLastInstTenantId() != null && data.getOptionalLastInstTenantId().compareTo(IGiKbGelSequence.LASTINSTTENANTID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalLastInstTenantId()",
				data.getOptionalLastInstTenantId(),
				IGiKbGelSequence.LASTINSTTENANTID_MIN_VALUE );
		}
		if( data.getOptionalLastInstGelCacheId() != null && data.getOptionalLastInstGelCacheId().compareTo(IGiKbGelSequence.LASTINSTGELCACHEID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalLastInstGelCacheId()",
				data.getOptionalLastInstGelCacheId(),
				IGiKbGelSequence.LASTINSTGELCACHEID_MIN_VALUE );
		}
		if( data.getOptionalLastInstId() != null && data.getOptionalLastInstId().compareTo(IGiKbGelSequence.LASTINSTID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalLastInstId()",
				data.getOptionalLastInstId(),
				IGiKbGelSequence.LASTINSTID_MIN_VALUE );
		}
		// Ensure the entity exists and that the revision matches
		GiKbJpaGelSequence existing = gikb11GelSequenceRepository.findById((GiKbJpaGelInstructionPKey)(data.getPKey()))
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
		// Apply superior data relationships of GiKbGelSequence to existing object
		existing.setOptionalLookupFirstInst(data.getOptionalLookupFirstInst());
		existing.setOptionalLookupLastInst(data.getOptionalLookupLastInst());
		// Apply data columns of GiKbGelSequence to existing object
		existing.setOptionalFirstInstTenantId(data.getOptionalFirstInstTenantId());
		existing.setOptionalFirstInstGelCacheId(data.getOptionalFirstInstGelCacheId());
		existing.setOptionalFirstInstId(data.getOptionalFirstInstId());
		existing.setOptionalLastInstTenantId(data.getOptionalLastInstTenantId());
		existing.setOptionalLastInstGelCacheId(data.getOptionalLastInstGelCacheId());
		existing.setOptionalLastInstId(data.getOptionalLastInstId());
		// Save the changes we've made
		return gikb11GelSequenceRepository.save(existing);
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
	public GiKbJpaGelSequence find(@Param("tenantId") long requiredTenantId,
		@Param("gelCacheId") long requiredGelCacheId,
		@Param("gelInstId") long requiredGelInstId) {
		return( gikb11GelSequenceRepository.get(requiredTenantId,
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
	public GiKbJpaGelSequence find(IGiKbGelInstructionPKey key) {
		return( gikb11GelSequenceRepository.get(key.getRequiredTenantId(), key.getRequiredGelCacheId(), key.getRequiredGelInstId()));
	}

	/**
	 *	Retrieve all entities from the repository
	 *
	 *		@return The list of retrieved entities, which may be empty
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelSequence> findAll() {
		return( gikb11GelSequenceRepository.findAll() );
	}

	// GiKbGelInstruction specified index finders

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbGelInstructionByTenantIdxKey as arguments.
	 *
	 *		@param requiredTenantId
	 *
	 *		@return List&lt;GiKbJpaGelSequence&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelSequence> findByTenantIdx(@Param("tenantId") long requiredTenantId) {
		return( gikb11GelSequenceRepository.findByTenantIdx(requiredTenantId));
	}

	/**
	 *	IGiKbGelInstructionByTenantIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbGelInstructionByTenantIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelSequence> findByTenantIdx(IGiKbGelInstructionByTenantIdxKey key) {
		return( gikb11GelSequenceRepository.findByTenantIdx(key.getRequiredTenantId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbGelInstructionByGelCacheIdxKey as arguments.
	 *
	 *		@param requiredTenantId
	 *		@param requiredGelCacheId
	 *
	 *		@return List&lt;GiKbJpaGelSequence&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelSequence> findByGelCacheIdx(@Param("tenantId") long requiredTenantId,
		@Param("gelCacheId") long requiredGelCacheId) {
		return( gikb11GelSequenceRepository.findByGelCacheIdx(requiredTenantId,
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
	public List<GiKbJpaGelSequence> findByGelCacheIdx(IGiKbGelInstructionByGelCacheIdxKey key) {
		return( gikb11GelSequenceRepository.findByGelCacheIdx(key.getRequiredTenantId(), key.getRequiredGelCacheId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbGelInstructionByChainIdxKey as arguments.
	 *
	 *		@param optionalChainInstTenantId
	 *		@param optionalChainInstGelCacheId
	 *		@param optionalChainInstGelInstId
	 *
	 *		@return List&lt;GiKbJpaGelSequence&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelSequence> findByChainIdx(@Param("chainInstTenantId") Long optionalChainInstTenantId,
		@Param("chainInstGelCacheId") Long optionalChainInstGelCacheId,
		@Param("chainInstGelInstId") Long optionalChainInstGelInstId) {
		return( gikb11GelSequenceRepository.findByChainIdx(optionalChainInstTenantId,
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
	public List<GiKbJpaGelSequence> findByChainIdx(IGiKbGelInstructionByChainIdxKey key) {
		return( gikb11GelSequenceRepository.findByChainIdx(key.getOptionalChainInstTenantId(), key.getOptionalChainInstGelCacheId(), key.getOptionalChainInstGelInstId()));
	}

	// GiKbGelSequence specified index finders

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbGelSequenceByFirstInstIdxKey as arguments.
	 *
	 *		@param optionalFirstInstTenantId
	 *		@param optionalFirstInstGelCacheId
	 *		@param optionalFirstInstId
	 *
	 *		@return List&lt;GiKbJpaGelSequence&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelSequence> findByFirstInstIdx(@Param("firstInstTenantId") Long optionalFirstInstTenantId,
		@Param("firstInstGelCacheId") Long optionalFirstInstGelCacheId,
		@Param("firstInstId") Long optionalFirstInstId) {
		return( gikb11GelSequenceRepository.findByFirstInstIdx(optionalFirstInstTenantId,
			optionalFirstInstGelCacheId,
			optionalFirstInstId));
	}

	/**
	 *	IGiKbGelSequenceByFirstInstIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbGelSequenceByFirstInstIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelSequence> findByFirstInstIdx(IGiKbGelSequenceByFirstInstIdxKey key) {
		return( gikb11GelSequenceRepository.findByFirstInstIdx(key.getOptionalFirstInstTenantId(), key.getOptionalFirstInstGelCacheId(), key.getOptionalFirstInstId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbGelSequenceByLastInstIdxKey as arguments.
	 *
	 *		@param optionalLastInstTenantId
	 *		@param optionalLastInstGelCacheId
	 *		@param optionalLastInstId
	 *
	 *		@return List&lt;GiKbJpaGelSequence&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelSequence> findByLastInstIdx(@Param("lastInstTenantId") Long optionalLastInstTenantId,
		@Param("lastInstGelCacheId") Long optionalLastInstGelCacheId,
		@Param("lastInstId") Long optionalLastInstId) {
		return( gikb11GelSequenceRepository.findByLastInstIdx(optionalLastInstTenantId,
			optionalLastInstGelCacheId,
			optionalLastInstId));
	}

	/**
	 *	IGiKbGelSequenceByLastInstIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbGelSequenceByLastInstIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelSequence> findByLastInstIdx(IGiKbGelSequenceByLastInstIdxKey key) {
		return( gikb11GelSequenceRepository.findByLastInstIdx(key.getOptionalLastInstTenantId(), key.getOptionalLastInstGelCacheId(), key.getOptionalLastInstId()));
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
	public GiKbJpaGelSequence lockByPIdx(@Param("tenantId") long requiredTenantId,
		@Param("gelCacheId") long requiredGelCacheId,
		@Param("gelInstId") long requiredGelInstId) {
		return( gikb11GelSequenceRepository.lockByPIdx(requiredTenantId,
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
	public GiKbJpaGelSequence lockByPIdx(IGiKbGelInstructionPKey key) {
		return( gikb11GelSequenceRepository.lockByPIdx(key.getRequiredTenantId(), key.getRequiredGelCacheId(), key.getRequiredGelInstId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelSequence> lockByTenantIdx(@Param("tenantId") long requiredTenantId) {
		return( gikb11GelSequenceRepository.lockByTenantIdx(requiredTenantId));
	}

	/**
	 *	IGiKbGelInstructionByTenantIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelSequence> lockByTenantIdx(IGiKbGelInstructionByTenantIdxKey key) {
		return( gikb11GelSequenceRepository.lockByTenantIdx(key.getRequiredTenantId()));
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
	public List<GiKbJpaGelSequence> lockByGelCacheIdx(@Param("tenantId") long requiredTenantId,
		@Param("gelCacheId") long requiredGelCacheId) {
		return( gikb11GelSequenceRepository.lockByGelCacheIdx(requiredTenantId,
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
	public List<GiKbJpaGelSequence> lockByGelCacheIdx(IGiKbGelInstructionByGelCacheIdxKey key) {
		return( gikb11GelSequenceRepository.lockByGelCacheIdx(key.getRequiredTenantId(), key.getRequiredGelCacheId()));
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
	public List<GiKbJpaGelSequence> lockByChainIdx(@Param("chainInstTenantId") Long optionalChainInstTenantId,
		@Param("chainInstGelCacheId") Long optionalChainInstGelCacheId,
		@Param("chainInstGelInstId") Long optionalChainInstGelInstId) {
		return( gikb11GelSequenceRepository.lockByChainIdx(optionalChainInstTenantId,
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
	public List<GiKbJpaGelSequence> lockByChainIdx(IGiKbGelInstructionByChainIdxKey key) {
		return( gikb11GelSequenceRepository.lockByChainIdx(key.getOptionalChainInstTenantId(), key.getOptionalChainInstGelCacheId(), key.getOptionalChainInstGelInstId()));
	}

	// GiKbGelSequence specified lock-by-index methods

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalFirstInstTenantId
	 *		@param optionalFirstInstGelCacheId
	 *		@param optionalFirstInstId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelSequence> lockByFirstInstIdx(@Param("firstInstTenantId") Long optionalFirstInstTenantId,
		@Param("firstInstGelCacheId") Long optionalFirstInstGelCacheId,
		@Param("firstInstId") Long optionalFirstInstId) {
		return( gikb11GelSequenceRepository.lockByFirstInstIdx(optionalFirstInstTenantId,
			optionalFirstInstGelCacheId,
			optionalFirstInstId));
	}

	/**
	 *	IGiKbGelSequenceByFirstInstIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelSequence> lockByFirstInstIdx(IGiKbGelSequenceByFirstInstIdxKey key) {
		return( gikb11GelSequenceRepository.lockByFirstInstIdx(key.getOptionalFirstInstTenantId(), key.getOptionalFirstInstGelCacheId(), key.getOptionalFirstInstId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalLastInstTenantId
	 *		@param optionalLastInstGelCacheId
	 *		@param optionalLastInstId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelSequence> lockByLastInstIdx(@Param("lastInstTenantId") Long optionalLastInstTenantId,
		@Param("lastInstGelCacheId") Long optionalLastInstGelCacheId,
		@Param("lastInstId") Long optionalLastInstId) {
		return( gikb11GelSequenceRepository.lockByLastInstIdx(optionalLastInstTenantId,
			optionalLastInstGelCacheId,
			optionalLastInstId));
	}

	/**
	 *	IGiKbGelSequenceByLastInstIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelSequence> lockByLastInstIdx(IGiKbGelSequenceByLastInstIdxKey key) {
		return( gikb11GelSequenceRepository.lockByLastInstIdx(key.getOptionalLastInstTenantId(), key.getOptionalLastInstGelCacheId(), key.getOptionalLastInstId()));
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
		gikb11GelSequenceRepository.deleteByPIdx(requiredTenantId,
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
		gikb11GelSequenceRepository.deleteByPIdx(key.getRequiredTenantId(), key.getRequiredGelCacheId(), key.getRequiredGelInstId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByTenantIdx(@Param("tenantId") long requiredTenantId) {
		gikb11GelSequenceRepository.deleteByTenantIdx(requiredTenantId);
	}

	/**
	 *	IGiKbGelInstructionByTenantIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbGelInstructionByTenantIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByTenantIdx(IGiKbGelInstructionByTenantIdxKey key) {
		gikb11GelSequenceRepository.deleteByTenantIdx(key.getRequiredTenantId());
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
		gikb11GelSequenceRepository.deleteByGelCacheIdx(requiredTenantId,
			requiredGelCacheId);
	}

	/**
	 *	IGiKbGelInstructionByGelCacheIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbGelInstructionByGelCacheIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByGelCacheIdx(IGiKbGelInstructionByGelCacheIdxKey key) {
		gikb11GelSequenceRepository.deleteByGelCacheIdx(key.getRequiredTenantId(), key.getRequiredGelCacheId());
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
		gikb11GelSequenceRepository.deleteByChainIdx(optionalChainInstTenantId,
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
		gikb11GelSequenceRepository.deleteByChainIdx(key.getOptionalChainInstTenantId(), key.getOptionalChainInstGelCacheId(), key.getOptionalChainInstGelInstId());
	}

	// GiKbGelSequence specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalFirstInstTenantId
	 *		@param optionalFirstInstGelCacheId
	 *		@param optionalFirstInstId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByFirstInstIdx(@Param("firstInstTenantId") Long optionalFirstInstTenantId,
		@Param("firstInstGelCacheId") Long optionalFirstInstGelCacheId,
		@Param("firstInstId") Long optionalFirstInstId) {
		gikb11GelSequenceRepository.deleteByFirstInstIdx(optionalFirstInstTenantId,
			optionalFirstInstGelCacheId,
			optionalFirstInstId);
	}

	/**
	 *	IGiKbGelSequenceByFirstInstIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbGelSequenceByFirstInstIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByFirstInstIdx(IGiKbGelSequenceByFirstInstIdxKey key) {
		gikb11GelSequenceRepository.deleteByFirstInstIdx(key.getOptionalFirstInstTenantId(), key.getOptionalFirstInstGelCacheId(), key.getOptionalFirstInstId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalLastInstTenantId
	 *		@param optionalLastInstGelCacheId
	 *		@param optionalLastInstId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByLastInstIdx(@Param("lastInstTenantId") Long optionalLastInstTenantId,
		@Param("lastInstGelCacheId") Long optionalLastInstGelCacheId,
		@Param("lastInstId") Long optionalLastInstId) {
		gikb11GelSequenceRepository.deleteByLastInstIdx(optionalLastInstTenantId,
			optionalLastInstGelCacheId,
			optionalLastInstId);
	}

	/**
	 *	IGiKbGelSequenceByLastInstIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbGelSequenceByLastInstIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByLastInstIdx(IGiKbGelSequenceByLastInstIdxKey key) {
		gikb11GelSequenceRepository.deleteByLastInstIdx(key.getOptionalLastInstTenantId(), key.getOptionalLastInstGelCacheId(), key.getOptionalLastInstId());
	}

}
