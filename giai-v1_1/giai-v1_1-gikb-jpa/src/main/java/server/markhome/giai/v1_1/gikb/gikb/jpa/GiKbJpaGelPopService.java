// Description: Java 25 Spring JPA Service for GelPop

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
 *	Service for the GiKbGelPop entities defined in server.markhome.giai.v1_1.gikb.gikb.jpa
 *	using the GiKbGelPopRepository to access them.
 */
@Service("gikb11JpaGelPopService")
public class GiKbJpaGelPopService {

	@Autowired
	@Qualifier("gikb11EntityManagerFactory")
	private LocalContainerEntityManagerFactoryBean gikb11EntityManagerFactory;

	@Autowired
	private GiKbJpaGelPopRepository gikb11GelPopRepository;

	/**
	 *	Create an entity, generating any database keys required along the way.
	 *
	 *		@param	data	The entity to be instantiated; must be a specific instance of GiKbJpaGelPop, not a subclass.
	 *
	 *		@return The updated/created entity.
	 */
	@Transactional(propagation = Propagation.REQUIRED,rollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelPop create(GiKbJpaGelPop data) {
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
		if(data.getRequiredGoalTypeName() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredGoalTypeName");
		}
		if( data.getOptionalRemainderTenantId() != null && data.getOptionalRemainderTenantId().compareTo(IGiKbGelPop.REMAINDERTENANTID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalRemainderTenantId()",
				data.getOptionalRemainderTenantId(),
				IGiKbGelPop.REMAINDERTENANTID_MIN_VALUE );
		}
		if( data.getRequiredRemainderGelCacheId() < IGiKbGelPop.REMAINDERGELCACHEID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getRequiredRemainderGelCacheId()",
				data.getRequiredRemainderGelCacheId(),
				IGiKbGelPop.REMAINDERGELCACHEID_MIN_VALUE );
		}
		if( data.getOptionalRemainderInstId() != null && data.getOptionalRemainderInstId().compareTo(IGiKbGelPop.REMAINDERINSTID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalRemainderInstId()",
				data.getOptionalRemainderInstId(),
				IGiKbGelPop.REMAINDERINSTID_MIN_VALUE );
		}
		try {
			if(data.getPKey() != null && gikb11GelPopRepository.existsById((GiKbJpaGelInstructionPKey)data.getPKey())) {
				return( (GiKbJpaGelPop)(gikb11GelPopRepository.findById((GiKbJpaGelInstructionPKey)(data.getPKey())).get()));
			}
			if (data.getRequiredRevision() <= 0) {
				data.setRequiredRevision(1);
			}
			return gikb11GelPopRepository.save(data);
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
	public GiKbJpaGelPop update(GiKbJpaGelPop data) {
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
		if(data.getRequiredGoalTypeName() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredGoalTypeName");
		}
		if( data.getOptionalRemainderTenantId() != null && data.getOptionalRemainderTenantId().compareTo(IGiKbGelPop.REMAINDERTENANTID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalRemainderTenantId()",
				data.getOptionalRemainderTenantId(),
				IGiKbGelPop.REMAINDERTENANTID_MIN_VALUE );
		}
		if( data.getRequiredRemainderGelCacheId() < IGiKbGelPop.REMAINDERGELCACHEID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getRequiredRemainderGelCacheId()",
				data.getRequiredRemainderGelCacheId(),
				IGiKbGelPop.REMAINDERGELCACHEID_MIN_VALUE );
		}
		if( data.getOptionalRemainderInstId() != null && data.getOptionalRemainderInstId().compareTo(IGiKbGelPop.REMAINDERINSTID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalRemainderInstId()",
				data.getOptionalRemainderInstId(),
				IGiKbGelPop.REMAINDERINSTID_MIN_VALUE );
		}
		// Ensure the entity exists and that the revision matches
		GiKbJpaGelPop existing = gikb11GelPopRepository.findById((GiKbJpaGelInstructionPKey)(data.getPKey()))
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
		// Apply superior data relationships of GiKbGelPop to existing object
		existing.setOptionalLookupRemainder(data.getOptionalLookupRemainder());
		// Apply data columns of GiKbGelPop to existing object
		existing.setRequiredGoalTypeName(data.getRequiredGoalTypeName());
		existing.setOptionalRemainderTenantId(data.getOptionalRemainderTenantId());
		existing.setRequiredRemainderGelCacheId(data.getRequiredRemainderGelCacheId());
		existing.setOptionalRemainderInstId(data.getOptionalRemainderInstId());
		// Save the changes we've made
		return gikb11GelPopRepository.save(existing);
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
	public GiKbJpaGelPop find(@Param("tenantId") long requiredTenantId,
		@Param("gelCacheId") long requiredGelCacheId,
		@Param("gelInstId") long requiredGelInstId) {
		return( gikb11GelPopRepository.get(requiredTenantId,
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
	public GiKbJpaGelPop find(IGiKbGelInstructionPKey key) {
		return( gikb11GelPopRepository.get(key.getRequiredTenantId(), key.getRequiredGelCacheId(), key.getRequiredGelInstId()));
	}

	/**
	 *	Retrieve all entities from the repository
	 *
	 *		@return The list of retrieved entities, which may be empty
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelPop> findAll() {
		return( gikb11GelPopRepository.findAll() );
	}

	// GiKbGelInstruction specified index finders

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbGelInstructionByTenantIdxKey as arguments.
	 *
	 *		@param requiredTenantId
	 *
	 *		@return List&lt;GiKbJpaGelPop&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelPop> findByTenantIdx(@Param("tenantId") long requiredTenantId) {
		return( gikb11GelPopRepository.findByTenantIdx(requiredTenantId));
	}

	/**
	 *	IGiKbGelInstructionByTenantIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbGelInstructionByTenantIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelPop> findByTenantIdx(IGiKbGelInstructionByTenantIdxKey key) {
		return( gikb11GelPopRepository.findByTenantIdx(key.getRequiredTenantId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbGelInstructionByGelCacheIdxKey as arguments.
	 *
	 *		@param requiredTenantId
	 *		@param requiredGelCacheId
	 *
	 *		@return List&lt;GiKbJpaGelPop&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelPop> findByGelCacheIdx(@Param("tenantId") long requiredTenantId,
		@Param("gelCacheId") long requiredGelCacheId) {
		return( gikb11GelPopRepository.findByGelCacheIdx(requiredTenantId,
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
	public List<GiKbJpaGelPop> findByGelCacheIdx(IGiKbGelInstructionByGelCacheIdxKey key) {
		return( gikb11GelPopRepository.findByGelCacheIdx(key.getRequiredTenantId(), key.getRequiredGelCacheId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbGelInstructionByChainIdxKey as arguments.
	 *
	 *		@param optionalChainInstTenantId
	 *		@param optionalChainInstGelCacheId
	 *		@param optionalChainInstGelInstId
	 *
	 *		@return List&lt;GiKbJpaGelPop&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelPop> findByChainIdx(@Param("chainInstTenantId") Long optionalChainInstTenantId,
		@Param("chainInstGelCacheId") Long optionalChainInstGelCacheId,
		@Param("chainInstGelInstId") Long optionalChainInstGelInstId) {
		return( gikb11GelPopRepository.findByChainIdx(optionalChainInstTenantId,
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
	public List<GiKbJpaGelPop> findByChainIdx(IGiKbGelInstructionByChainIdxKey key) {
		return( gikb11GelPopRepository.findByChainIdx(key.getOptionalChainInstTenantId(), key.getOptionalChainInstGelCacheId(), key.getOptionalChainInstGelInstId()));
	}

	// GiKbGelPop specified index finders

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbGelPopByRemainderIdxKey as arguments.
	 *
	 *		@param optionalRemainderTenantId
	 *		@param requiredRemainderGelCacheId
	 *		@param optionalRemainderInstId
	 *
	 *		@return List&lt;GiKbJpaGelPop&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelPop> findByRemainderIdx(@Param("remainderTenantId") Long optionalRemainderTenantId,
		@Param("remainderGelCacheId") long requiredRemainderGelCacheId,
		@Param("remainderInstId") Long optionalRemainderInstId) {
		return( gikb11GelPopRepository.findByRemainderIdx(optionalRemainderTenantId,
			requiredRemainderGelCacheId,
			optionalRemainderInstId));
	}

	/**
	 *	IGiKbGelPopByRemainderIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbGelPopByRemainderIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelPop> findByRemainderIdx(IGiKbGelPopByRemainderIdxKey key) {
		return( gikb11GelPopRepository.findByRemainderIdx(key.getOptionalRemainderTenantId(), key.getRequiredRemainderGelCacheId(), key.getOptionalRemainderInstId()));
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
	public GiKbJpaGelPop lockByPIdx(@Param("tenantId") long requiredTenantId,
		@Param("gelCacheId") long requiredGelCacheId,
		@Param("gelInstId") long requiredGelInstId) {
		return( gikb11GelPopRepository.lockByPIdx(requiredTenantId,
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
	public GiKbJpaGelPop lockByPIdx(IGiKbGelInstructionPKey key) {
		return( gikb11GelPopRepository.lockByPIdx(key.getRequiredTenantId(), key.getRequiredGelCacheId(), key.getRequiredGelInstId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelPop> lockByTenantIdx(@Param("tenantId") long requiredTenantId) {
		return( gikb11GelPopRepository.lockByTenantIdx(requiredTenantId));
	}

	/**
	 *	IGiKbGelInstructionByTenantIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelPop> lockByTenantIdx(IGiKbGelInstructionByTenantIdxKey key) {
		return( gikb11GelPopRepository.lockByTenantIdx(key.getRequiredTenantId()));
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
	public List<GiKbJpaGelPop> lockByGelCacheIdx(@Param("tenantId") long requiredTenantId,
		@Param("gelCacheId") long requiredGelCacheId) {
		return( gikb11GelPopRepository.lockByGelCacheIdx(requiredTenantId,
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
	public List<GiKbJpaGelPop> lockByGelCacheIdx(IGiKbGelInstructionByGelCacheIdxKey key) {
		return( gikb11GelPopRepository.lockByGelCacheIdx(key.getRequiredTenantId(), key.getRequiredGelCacheId()));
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
	public List<GiKbJpaGelPop> lockByChainIdx(@Param("chainInstTenantId") Long optionalChainInstTenantId,
		@Param("chainInstGelCacheId") Long optionalChainInstGelCacheId,
		@Param("chainInstGelInstId") Long optionalChainInstGelInstId) {
		return( gikb11GelPopRepository.lockByChainIdx(optionalChainInstTenantId,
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
	public List<GiKbJpaGelPop> lockByChainIdx(IGiKbGelInstructionByChainIdxKey key) {
		return( gikb11GelPopRepository.lockByChainIdx(key.getOptionalChainInstTenantId(), key.getOptionalChainInstGelCacheId(), key.getOptionalChainInstGelInstId()));
	}

	// GiKbGelPop specified lock-by-index methods

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalRemainderTenantId
	 *		@param requiredRemainderGelCacheId
	 *		@param optionalRemainderInstId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelPop> lockByRemainderIdx(@Param("remainderTenantId") Long optionalRemainderTenantId,
		@Param("remainderGelCacheId") long requiredRemainderGelCacheId,
		@Param("remainderInstId") Long optionalRemainderInstId) {
		return( gikb11GelPopRepository.lockByRemainderIdx(optionalRemainderTenantId,
			requiredRemainderGelCacheId,
			optionalRemainderInstId));
	}

	/**
	 *	IGiKbGelPopByRemainderIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelPop> lockByRemainderIdx(IGiKbGelPopByRemainderIdxKey key) {
		return( gikb11GelPopRepository.lockByRemainderIdx(key.getOptionalRemainderTenantId(), key.getRequiredRemainderGelCacheId(), key.getOptionalRemainderInstId()));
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
		gikb11GelPopRepository.deleteByPIdx(requiredTenantId,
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
		gikb11GelPopRepository.deleteByPIdx(key.getRequiredTenantId(), key.getRequiredGelCacheId(), key.getRequiredGelInstId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByTenantIdx(@Param("tenantId") long requiredTenantId) {
		gikb11GelPopRepository.deleteByTenantIdx(requiredTenantId);
	}

	/**
	 *	IGiKbGelInstructionByTenantIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbGelInstructionByTenantIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByTenantIdx(IGiKbGelInstructionByTenantIdxKey key) {
		gikb11GelPopRepository.deleteByTenantIdx(key.getRequiredTenantId());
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
		gikb11GelPopRepository.deleteByGelCacheIdx(requiredTenantId,
			requiredGelCacheId);
	}

	/**
	 *	IGiKbGelInstructionByGelCacheIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbGelInstructionByGelCacheIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByGelCacheIdx(IGiKbGelInstructionByGelCacheIdxKey key) {
		gikb11GelPopRepository.deleteByGelCacheIdx(key.getRequiredTenantId(), key.getRequiredGelCacheId());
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
		gikb11GelPopRepository.deleteByChainIdx(optionalChainInstTenantId,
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
		gikb11GelPopRepository.deleteByChainIdx(key.getOptionalChainInstTenantId(), key.getOptionalChainInstGelCacheId(), key.getOptionalChainInstGelInstId());
	}

	// GiKbGelPop specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalRemainderTenantId
	 *		@param requiredRemainderGelCacheId
	 *		@param optionalRemainderInstId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByRemainderIdx(@Param("remainderTenantId") Long optionalRemainderTenantId,
		@Param("remainderGelCacheId") long requiredRemainderGelCacheId,
		@Param("remainderInstId") Long optionalRemainderInstId) {
		gikb11GelPopRepository.deleteByRemainderIdx(optionalRemainderTenantId,
			requiredRemainderGelCacheId,
			optionalRemainderInstId);
	}

	/**
	 *	IGiKbGelPopByRemainderIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbGelPopByRemainderIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByRemainderIdx(IGiKbGelPopByRemainderIdxKey key) {
		gikb11GelPopRepository.deleteByRemainderIdx(key.getOptionalRemainderTenantId(), key.getRequiredRemainderGelCacheId(), key.getOptionalRemainderInstId());
	}

}
