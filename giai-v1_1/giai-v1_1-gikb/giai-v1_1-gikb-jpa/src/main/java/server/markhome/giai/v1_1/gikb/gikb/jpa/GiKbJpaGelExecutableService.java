// Description: Java 25 Spring JPA Service for GelExecutable

/*
 *	server.markhome.giai.GiKb
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation 1.1 Fractal GiKb
 *	
 *	Copyright 2016-2027 Mark Stephen Sobkow
 *	
 *	This file is part of the Guided Intelligence Architecture Implementation 1.1 Fractal GiKb.
 *	
 *	Guided Intelligence Architecture Implementation Fractal GiKb is available under dual commercial
 *	license from Mark Stephen Sobkow, or under the terms of the GNU General Public License, Version 3
 *	or later with classpath exception.
 *	
 *	Yorkton Code Fractal GiKb is free software: you can redistribute it and/or
 *	modify it under the terms of the GNU General Public License as published by the Free
 *	Software Foundation, either version 3 of the License, or (at your option) any later version.
 *	
 *	Guided Intelligence Architecture Implementation Fractal GiKb is distributed in the hope that it will be useful,
 *	but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A
 *	PARTICULAR PURPOSE express or implied unless required by Canadian Software Standards or
 *	International Law and Treaties.
 *	
 *	You should have received a copy of the GNU General Public License along with
 *	Guided Intelligence Architecture Implementation Fractal GiKb.  If not, see https://www.gnu.org/licenses/.
 *	
 *	If you wish to modify and use this code without publishing your changes,
 *	or integrate it with proprietary code, please contact Mark Stephen Sobkow
 *	for a commercial license at mark.sobkow@gmail.com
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
 *	Service for the GiKbGelExecutable entities defined in server.markhome.giai.v1_1.gikb.gikb.jpa
 *	using the GiKbGelExecutableRepository to access them.
 */
@Service("gikb11JpaGelExecutableService")
public class GiKbJpaGelExecutableService {

	@Autowired
	@Qualifier("gikb11EntityManagerFactory")
	private LocalContainerEntityManagerFactoryBean gikb11EntityManagerFactory;

	@Autowired
	private GiKbJpaGelExecutableRepository gikb11GelExecutableRepository;

	/**
	 *	Create an entity, generating any database keys required along the way.
	 *
	 *		@param	data	The entity to be instantiated; must be a specific instance of GiKbJpaGelExecutable, not a subclass.
	 *
	 *		@return The updated/created entity.
	 */
	@Transactional(propagation = Propagation.REQUIRED,rollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelExecutable create(GiKbJpaGelExecutable data) {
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
		if( data.getRequiredGenItemId() < IGiKbGelExecutable.GENITEMID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getRequiredGenItemId()",
				data.getRequiredGenItemId(),
				IGiKbGelExecutable.GENITEMID_MIN_VALUE );
		}
		if( data.getRequiredGenItemId() > IGiKbGelExecutable.GENITEMID_MAX_VALUE ) {
			throw new CFArgumentOverflowException( getClass(),
				S_ProcName,
				0,
				"getRequiredGenItemId()",
				data.getRequiredGenItemId(),
				IGiKbGelExecutable.GENITEMID_MAX_VALUE );
		}
		try {
			if(data.getPKey() != null && gikb11GelExecutableRepository.existsById((GiKbJpaGelInstructionPKey)data.getPKey())) {
				return( (GiKbJpaGelExecutable)(gikb11GelExecutableRepository.findById((GiKbJpaGelInstructionPKey)(data.getPKey())).get()));
			}
			if (data.getRequiredRevision() <= 0) {
				data.setRequiredRevision(1);
			}
			return gikb11GelExecutableRepository.save(data);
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
	public GiKbJpaGelExecutable update(GiKbJpaGelExecutable data) {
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
		if( data.getRequiredGenItemId() < IGiKbGelExecutable.GENITEMID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getRequiredGenItemId()",
				data.getRequiredGenItemId(),
				IGiKbGelExecutable.GENITEMID_MIN_VALUE );
		}
		if( data.getRequiredGenItemId() > IGiKbGelExecutable.GENITEMID_MAX_VALUE ) {
			throw new CFArgumentOverflowException( getClass(),
				S_ProcName,
				0,
				"getRequiredGenItemId()",
				data.getRequiredGenItemId(),
				IGiKbGelExecutable.GENITEMID_MAX_VALUE );
		}
		// Ensure the entity exists and that the revision matches
		GiKbJpaGelExecutable existing = gikb11GelExecutableRepository.findById((GiKbJpaGelInstructionPKey)(data.getPKey()))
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
		// Apply superior data relationships of GiKbGelExecutable to existing object
		// Apply data columns of GiKbGelExecutable to existing object
		existing.setRequiredGenItemId(data.getRequiredGenItemId());
		// Save the changes we've made
		return gikb11GelExecutableRepository.save(existing);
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
	public GiKbJpaGelExecutable find(@Param("tenantId") long requiredTenantId,
		@Param("gelCacheId") long requiredGelCacheId,
		@Param("gelInstId") long requiredGelInstId) {
		return( gikb11GelExecutableRepository.get(requiredTenantId,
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
	public GiKbJpaGelExecutable find(IGiKbGelInstructionPKey key) {
		return( gikb11GelExecutableRepository.get(key.getRequiredTenantId(), key.getRequiredGelCacheId(), key.getRequiredGelInstId()));
	}

	/**
	 *	Retrieve all entities from the repository
	 *
	 *		@return The list of retrieved entities, which may be empty
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelExecutable> findAll() {
		return( gikb11GelExecutableRepository.findAll() );
	}

	// GiKbGelInstruction specified index finders

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbGelInstructionByTenantIdxKey as arguments.
	 *
	 *		@param requiredTenantId
	 *
	 *		@return List&lt;GiKbJpaGelExecutable&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelExecutable> findByTenantIdx(@Param("tenantId") long requiredTenantId) {
		return( gikb11GelExecutableRepository.findByTenantIdx(requiredTenantId));
	}

	/**
	 *	IGiKbGelInstructionByTenantIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbGelInstructionByTenantIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelExecutable> findByTenantIdx(IGiKbGelInstructionByTenantIdxKey key) {
		return( gikb11GelExecutableRepository.findByTenantIdx(key.getRequiredTenantId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbGelInstructionByGelCacheIdxKey as arguments.
	 *
	 *		@param requiredTenantId
	 *		@param requiredGelCacheId
	 *
	 *		@return List&lt;GiKbJpaGelExecutable&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelExecutable> findByGelCacheIdx(@Param("tenantId") long requiredTenantId,
		@Param("gelCacheId") long requiredGelCacheId) {
		return( gikb11GelExecutableRepository.findByGelCacheIdx(requiredTenantId,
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
	public List<GiKbJpaGelExecutable> findByGelCacheIdx(IGiKbGelInstructionByGelCacheIdxKey key) {
		return( gikb11GelExecutableRepository.findByGelCacheIdx(key.getRequiredTenantId(), key.getRequiredGelCacheId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbGelInstructionByChainIdxKey as arguments.
	 *
	 *		@param optionalChainInstTenantId
	 *		@param optionalChainInstGelCacheId
	 *		@param optionalChainInstGelInstId
	 *
	 *		@return List&lt;GiKbJpaGelExecutable&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelExecutable> findByChainIdx(@Param("chainInstTenantId") Long optionalChainInstTenantId,
		@Param("chainInstGelCacheId") Long optionalChainInstGelCacheId,
		@Param("chainInstGelInstId") Long optionalChainInstGelInstId) {
		return( gikb11GelExecutableRepository.findByChainIdx(optionalChainInstTenantId,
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
	public List<GiKbJpaGelExecutable> findByChainIdx(IGiKbGelInstructionByChainIdxKey key) {
		return( gikb11GelExecutableRepository.findByChainIdx(key.getOptionalChainInstTenantId(), key.getOptionalChainInstGelCacheId(), key.getOptionalChainInstGelInstId()));
	}

	// GiKbGelSequence specified index finders

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbGelSequenceByFirstInstIdxKey as arguments.
	 *
	 *		@param optionalFirstInstTenantId
	 *		@param optionalFirstInstGelCacheId
	 *		@param optionalFirstInstId
	 *
	 *		@return List&lt;GiKbJpaGelExecutable&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelExecutable> findByFirstInstIdx(@Param("firstInstTenantId") Long optionalFirstInstTenantId,
		@Param("firstInstGelCacheId") Long optionalFirstInstGelCacheId,
		@Param("firstInstId") Long optionalFirstInstId) {
		return( gikb11GelExecutableRepository.findByFirstInstIdx(optionalFirstInstTenantId,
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
	public List<GiKbJpaGelExecutable> findByFirstInstIdx(IGiKbGelSequenceByFirstInstIdxKey key) {
		return( gikb11GelExecutableRepository.findByFirstInstIdx(key.getOptionalFirstInstTenantId(), key.getOptionalFirstInstGelCacheId(), key.getOptionalFirstInstId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbGelSequenceByLastInstIdxKey as arguments.
	 *
	 *		@param optionalLastInstTenantId
	 *		@param optionalLastInstGelCacheId
	 *		@param optionalLastInstId
	 *
	 *		@return List&lt;GiKbJpaGelExecutable&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelExecutable> findByLastInstIdx(@Param("lastInstTenantId") Long optionalLastInstTenantId,
		@Param("lastInstGelCacheId") Long optionalLastInstGelCacheId,
		@Param("lastInstId") Long optionalLastInstId) {
		return( gikb11GelExecutableRepository.findByLastInstIdx(optionalLastInstTenantId,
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
	public List<GiKbJpaGelExecutable> findByLastInstIdx(IGiKbGelSequenceByLastInstIdxKey key) {
		return( gikb11GelExecutableRepository.findByLastInstIdx(key.getOptionalLastInstTenantId(), key.getOptionalLastInstGelCacheId(), key.getOptionalLastInstId()));
	}

	// GiKbGelExecutable specified index finders

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbGelExecutableByGenItemIdxKey as arguments.
	 *
	 *		@param requiredTenantId
	 *		@param requiredGelCacheId
	 *
	 *		@return List&lt;GiKbJpaGelExecutable&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelExecutable> findByGenItemIdx(@Param("tenantId") long requiredTenantId,
		@Param("gelCacheId") long requiredGelCacheId) {
		return( gikb11GelExecutableRepository.findByGenItemIdx(requiredTenantId,
			requiredGelCacheId));
	}

	/**
	 *	IGiKbGelExecutableByGenItemIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbGelExecutableByGenItemIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelExecutable> findByGenItemIdx(IGiKbGelExecutableByGenItemIdxKey key) {
		return( gikb11GelExecutableRepository.findByGenItemIdx(key.getRequiredTenantId(), key.getRequiredGelCacheId()));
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
	public GiKbJpaGelExecutable lockByPIdx(@Param("tenantId") long requiredTenantId,
		@Param("gelCacheId") long requiredGelCacheId,
		@Param("gelInstId") long requiredGelInstId) {
		return( gikb11GelExecutableRepository.lockByPIdx(requiredTenantId,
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
	public GiKbJpaGelExecutable lockByPIdx(IGiKbGelInstructionPKey key) {
		return( gikb11GelExecutableRepository.lockByPIdx(key.getRequiredTenantId(), key.getRequiredGelCacheId(), key.getRequiredGelInstId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelExecutable> lockByTenantIdx(@Param("tenantId") long requiredTenantId) {
		return( gikb11GelExecutableRepository.lockByTenantIdx(requiredTenantId));
	}

	/**
	 *	IGiKbGelInstructionByTenantIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelExecutable> lockByTenantIdx(IGiKbGelInstructionByTenantIdxKey key) {
		return( gikb11GelExecutableRepository.lockByTenantIdx(key.getRequiredTenantId()));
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
	public List<GiKbJpaGelExecutable> lockByGelCacheIdx(@Param("tenantId") long requiredTenantId,
		@Param("gelCacheId") long requiredGelCacheId) {
		return( gikb11GelExecutableRepository.lockByGelCacheIdx(requiredTenantId,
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
	public List<GiKbJpaGelExecutable> lockByGelCacheIdx(IGiKbGelInstructionByGelCacheIdxKey key) {
		return( gikb11GelExecutableRepository.lockByGelCacheIdx(key.getRequiredTenantId(), key.getRequiredGelCacheId()));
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
	public List<GiKbJpaGelExecutable> lockByChainIdx(@Param("chainInstTenantId") Long optionalChainInstTenantId,
		@Param("chainInstGelCacheId") Long optionalChainInstGelCacheId,
		@Param("chainInstGelInstId") Long optionalChainInstGelInstId) {
		return( gikb11GelExecutableRepository.lockByChainIdx(optionalChainInstTenantId,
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
	public List<GiKbJpaGelExecutable> lockByChainIdx(IGiKbGelInstructionByChainIdxKey key) {
		return( gikb11GelExecutableRepository.lockByChainIdx(key.getOptionalChainInstTenantId(), key.getOptionalChainInstGelCacheId(), key.getOptionalChainInstGelInstId()));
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
	public List<GiKbJpaGelExecutable> lockByFirstInstIdx(@Param("firstInstTenantId") Long optionalFirstInstTenantId,
		@Param("firstInstGelCacheId") Long optionalFirstInstGelCacheId,
		@Param("firstInstId") Long optionalFirstInstId) {
		return( gikb11GelExecutableRepository.lockByFirstInstIdx(optionalFirstInstTenantId,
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
	public List<GiKbJpaGelExecutable> lockByFirstInstIdx(IGiKbGelSequenceByFirstInstIdxKey key) {
		return( gikb11GelExecutableRepository.lockByFirstInstIdx(key.getOptionalFirstInstTenantId(), key.getOptionalFirstInstGelCacheId(), key.getOptionalFirstInstId()));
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
	public List<GiKbJpaGelExecutable> lockByLastInstIdx(@Param("lastInstTenantId") Long optionalLastInstTenantId,
		@Param("lastInstGelCacheId") Long optionalLastInstGelCacheId,
		@Param("lastInstId") Long optionalLastInstId) {
		return( gikb11GelExecutableRepository.lockByLastInstIdx(optionalLastInstTenantId,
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
	public List<GiKbJpaGelExecutable> lockByLastInstIdx(IGiKbGelSequenceByLastInstIdxKey key) {
		return( gikb11GelExecutableRepository.lockByLastInstIdx(key.getOptionalLastInstTenantId(), key.getOptionalLastInstGelCacheId(), key.getOptionalLastInstId()));
	}

	// GiKbGelExecutable specified lock-by-index methods

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *		@param requiredGelCacheId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelExecutable> lockByGenItemIdx(@Param("tenantId") long requiredTenantId,
		@Param("gelCacheId") long requiredGelCacheId) {
		return( gikb11GelExecutableRepository.lockByGenItemIdx(requiredTenantId,
			requiredGelCacheId));
	}

	/**
	 *	IGiKbGelExecutableByGenItemIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelExecutable> lockByGenItemIdx(IGiKbGelExecutableByGenItemIdxKey key) {
		return( gikb11GelExecutableRepository.lockByGenItemIdx(key.getRequiredTenantId(), key.getRequiredGelCacheId()));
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
		gikb11GelExecutableRepository.deleteByPIdx(requiredTenantId,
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
		gikb11GelExecutableRepository.deleteByPIdx(key.getRequiredTenantId(), key.getRequiredGelCacheId(), key.getRequiredGelInstId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByTenantIdx(@Param("tenantId") long requiredTenantId) {
		gikb11GelExecutableRepository.deleteByTenantIdx(requiredTenantId);
	}

	/**
	 *	IGiKbGelInstructionByTenantIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbGelInstructionByTenantIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByTenantIdx(IGiKbGelInstructionByTenantIdxKey key) {
		gikb11GelExecutableRepository.deleteByTenantIdx(key.getRequiredTenantId());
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
		gikb11GelExecutableRepository.deleteByGelCacheIdx(requiredTenantId,
			requiredGelCacheId);
	}

	/**
	 *	IGiKbGelInstructionByGelCacheIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbGelInstructionByGelCacheIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByGelCacheIdx(IGiKbGelInstructionByGelCacheIdxKey key) {
		gikb11GelExecutableRepository.deleteByGelCacheIdx(key.getRequiredTenantId(), key.getRequiredGelCacheId());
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
		gikb11GelExecutableRepository.deleteByChainIdx(optionalChainInstTenantId,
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
		gikb11GelExecutableRepository.deleteByChainIdx(key.getOptionalChainInstTenantId(), key.getOptionalChainInstGelCacheId(), key.getOptionalChainInstGelInstId());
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
		gikb11GelExecutableRepository.deleteByFirstInstIdx(optionalFirstInstTenantId,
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
		gikb11GelExecutableRepository.deleteByFirstInstIdx(key.getOptionalFirstInstTenantId(), key.getOptionalFirstInstGelCacheId(), key.getOptionalFirstInstId());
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
		gikb11GelExecutableRepository.deleteByLastInstIdx(optionalLastInstTenantId,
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
		gikb11GelExecutableRepository.deleteByLastInstIdx(key.getOptionalLastInstTenantId(), key.getOptionalLastInstGelCacheId(), key.getOptionalLastInstId());
	}

	// GiKbGelExecutable specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *		@param requiredGelCacheId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByGenItemIdx(@Param("tenantId") long requiredTenantId,
		@Param("gelCacheId") long requiredGelCacheId) {
		gikb11GelExecutableRepository.deleteByGenItemIdx(requiredTenantId,
			requiredGelCacheId);
	}

	/**
	 *	IGiKbGelExecutableByGenItemIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbGelExecutableByGenItemIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByGenItemIdx(IGiKbGelExecutableByGenItemIdxKey key) {
		gikb11GelExecutableRepository.deleteByGenItemIdx(key.getRequiredTenantId(), key.getRequiredGelCacheId());
	}

}
