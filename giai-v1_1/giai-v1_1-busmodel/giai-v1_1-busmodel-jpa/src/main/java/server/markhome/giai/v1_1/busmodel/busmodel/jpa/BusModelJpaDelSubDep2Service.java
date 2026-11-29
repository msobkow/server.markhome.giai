// Description: Java 25 Spring JPA Service for DelSubDep2

/*
 *	server.markhome.giai.BusModel
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model
 *	
 *	Copyright 2016-2027 Mark Stephen Sobkow
 *	
 *	This file is part of the Yorkton Code Fractal Business Model.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model
 *	is available under dual commercial license from Mark Stephen Sobkow, or under the terms
 *	of the GNU General Public License, Version 3 or later with classpath exception.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model is
 *	free software: you can redistribute it and/or modify it under the terms of the GNU General
 *	Public License as published by the Free Software Foundation, either version 3 of the License, or
 *	(at your option) any later version.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model is
 *	distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY; without even
 *	the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE express or
 *	implied unless required by Canadian Software Standards or International Law and Treaties.
 *	
 *	You should have received a copy of the GNU General Public License along with
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model.
 *	If not, see https://www.gnu.org/licenses/.
 *	
 *	If you wish to modify and use this code without publishing your changes, or integrate
 *	it with proprietary code, please contact Mark Stephen Sobkow for a commercial license
 *	at mark.sobkow@gmail.com
 *	
 */

package server.markhome.giai.v1_1.busmodel.busmodel.jpa;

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
import server.markhome.giai.v1_1.secure.secure.*;
import server.markhome.giai.v1_1.internet.internet.*;
import server.markhome.giai.v1_1.busmodel.busmodel.*;

/**
 *	Service for the BusModelDelSubDep2 entities defined in server.markhome.giai.v1_1.busmodel.busmodel.jpa
 *	using the BusModelDelSubDep2Repository to access them.
 */
@Service("busmodel11JpaDelSubDep2Service")
public class BusModelJpaDelSubDep2Service {

	@Autowired
	@Qualifier("busmodel11EntityManagerFactory")
	private LocalContainerEntityManagerFactoryBean busmodel11EntityManagerFactory;

	@Autowired
	private BusModelJpaDelSubDep2Repository busmodel11DelSubDep2Repository;

	/**
	 *	Create an entity, generating any database keys required along the way.
	 *
	 *		@param	data	The entity to be instantiated; must be a specific instance of BusModelJpaDelSubDep2, not a subclass.
	 *
	 *		@return The updated/created entity.
	 */
	@Transactional(propagation = Propagation.REQUIRED,rollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaDelSubDep2 create(BusModelJpaDelSubDep2 data) {
		final String S_ProcName = "create";
		if (data == null) {
			return( null );
		}
		ICFKeyHash256 originalRequiredId = data.getRequiredId();
		boolean generatedRequiredId = false;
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
		if(data.getRequiredTenantId() == null || data.getRequiredTenantId().isNull()) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredTenantId");
		}
		if (data.getRequiredLookupRelation() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Lookup",
				"Lookup",
				"data.requiredLookupRelation",
				"data.requiredLookupRelation",
				"Relation",
				"Relation",
				null);
		}
		if(data.getRequiredRelationId() == null || data.getRequiredRelationId().isNull()) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredRelationId");
		}
		if (data.getRequiredContainerDelSubDep1() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Container",
				"Container",
				"data.requiredContainerDelSubDep1",
				"data.requiredContainerDelSubDep1",
				"DelSubDep1",
				"DelSubDep1",
				null);
		}
		if(data.getRequiredDelSubDep1Id() == null || data.getRequiredDelSubDep1Id().isNull()) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredDelSubDep1Id");
		}
		if(data.getRequiredName() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredName");
		}
		try {
			if(data.getPKey() != null && !data.getPKey().isNull() && busmodel11DelSubDep2Repository.existsById(($implCommaIJavaOptAtomType$)data.getPKey())) {
				return( (BusModelJpaDelSubDep2)(busmodel11DelSubDep2Repository.findById(($implCommaIJavaOptAtomType$)(data.getPKey())).get()));
			}
			if (data.getRequiredRevision() <= 0) {
				data.setRequiredRevision(1);
			}
			if (data.getRequiredId() == null || data.getRequiredId().isNull()) {
				data.setRequiredId(new CFDbKeyHash256(0));
				generatedRequiredId = true;
			}
			LocalDateTime now = LocalDateTime.now();
			data.setCreatedAt(now);
			data.setUpdatedAt(now);
			return busmodel11DelSubDep2Repository.save(data);
		}
		catch(Exception ex) {
				if(generatedRequiredId) {
					data.setRequiredId(originalRequiredId);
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
	@Transactional(propagation = Propagation.REQUIRED,rollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaDelSubDep2 update(BusModelJpaDelSubDep2 data) {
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
		if(data.getRequiredTenantId() == null || data.getRequiredTenantId().isNull()) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredTenantId");
		}
		if (data.getRequiredLookupRelation() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Lookup",
				"Lookup",
				"data.requiredLookupRelation",
				"data.requiredLookupRelation",
				"Relation",
				"Relation",
				null);
		}
		if(data.getRequiredRelationId() == null || data.getRequiredRelationId().isNull()) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredRelationId");
		}
		if (data.getRequiredContainerDelSubDep1() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Container",
				"Container",
				"data.requiredContainerDelSubDep1",
				"data.requiredContainerDelSubDep1",
				"DelSubDep1",
				"DelSubDep1",
				null);
		}
		if(data.getRequiredDelSubDep1Id() == null || data.getRequiredDelSubDep1Id().isNull()) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredDelSubDep1Id");
		}
		if(data.getRequiredName() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredName");
		}
		// Ensure the entity exists and that the revision matches
		BusModelJpaDelSubDep2 existing = busmodel11DelSubDep2Repository.findById(($implCommaIJavaOptAtomType$)(data.getPKey()))
			.orElseThrow(() -> new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey()));
		if (existing.getRequiredRevision() != data.getRequiredRevision()) {
			throw new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey());
		}
		// Apply superior data relationships of BusModelScope to existing object
		existing.setRequiredOwnerTenant(data.getRequiredTenantId());
		// Apply data columns of BusModelScope to existing object
		existing.setRequiredTenantId(data.getRequiredTenantId());
		// Apply superior data relationships of BusModelDelDep to existing object
		existing.setRequiredLookupRelation(data.getRequiredLookupRelation());
		existing.setOptionalLookupDefSchema(data.getOptionalLookupDefSchema());
		// Apply data columns of BusModelDelDep to existing object
		existing.setOptionalDefSchemaId(data.getOptionalDefSchemaId());
		existing.setRequiredRelationId(data.getRequiredRelationId());
		// Apply superior data relationships of BusModelDelSubDep2 to existing object
		existing.setRequiredContainerDelSubDep1(data.getRequiredContainerDelSubDep1());
		// Apply data columns of BusModelDelSubDep2 to existing object
		existing.setRequiredDelSubDep1Id(data.getRequiredDelSubDep1Id());
		existing.setRequiredName(data.getRequiredName());
		// Update the audit columns
		data.setUpdatedAt(LocalDateTime.now());
		// Save the changes we've made
		return busmodel11DelSubDep2Repository.save(existing);
	}

	/**
	 *	Argument-cored find database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredId
	 *
	 *		@return The retrieved entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaDelSubDep2 find(@Param("id") ICFKeyHash256 requiredId) {
		return( busmodel11DelSubDep2Repository.get(requiredId));
	}

	/**
	 *	Retrieve all entities from the repository
	 *
	 *		@return The list of retrieved entities, which may be empty
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaDelSubDep2> findAll() {
		return( busmodel11DelSubDep2Repository.findAll() );
	}

	// BusModelScope specified index finders

	/**
	 *	Find zero or more entities into a List using the columns of the IBusModelScopeByTenantIdxKey as arguments.
	 *
	 *		@param requiredTenantId
	 *
	 *		@return List&lt;BusModelJpaDelSubDep2&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaDelSubDep2> findByTenantIdx(@Param("tenantId") ICFKeyHash256 requiredTenantId) {
		return( busmodel11DelSubDep2Repository.findByTenantIdx(requiredTenantId));
	}

	/**
	 *	IBusModelScopeByTenantIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IBusModelScopeByTenantIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaDelSubDep2> findByTenantIdx(IBusModelScopeByTenantIdxKey key) {
		return( busmodel11DelSubDep2Repository.findByTenantIdx(key.getRequiredTenantId()));
	}

	// BusModelDelDep specified index finders

	/**
	 *	Find zero or more entities into a List using the columns of the IBusModelDelDepByDefSchemaIdxKey as arguments.
	 *
	 *		@param optionalDefSchemaId
	 *
	 *		@return List&lt;BusModelJpaDelSubDep2&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaDelSubDep2> findByDefSchemaIdx(@Param("defSchemaId") ICFKeyHash256 optionalDefSchemaId) {
		return( busmodel11DelSubDep2Repository.findByDefSchemaIdx(optionalDefSchemaId));
	}

	/**
	 *	IBusModelDelDepByDefSchemaIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IBusModelDelDepByDefSchemaIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaDelSubDep2> findByDefSchemaIdx(IBusModelDelDepByDefSchemaIdxKey key) {
		return( busmodel11DelSubDep2Repository.findByDefSchemaIdx(key.getOptionalDefSchemaId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IBusModelDelDepByDelDepIdxKey as arguments.
	 *
	 *		@param requiredRelationId
	 *
	 *		@return List&lt;BusModelJpaDelSubDep2&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaDelSubDep2> findByDelDepIdx(@Param("relationId") ICFKeyHash256 requiredRelationId) {
		return( busmodel11DelSubDep2Repository.findByDelDepIdx(requiredRelationId));
	}

	/**
	 *	IBusModelDelDepByDelDepIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IBusModelDelDepByDelDepIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaDelSubDep2> findByDelDepIdx(IBusModelDelDepByDelDepIdxKey key) {
		return( busmodel11DelSubDep2Repository.findByDelDepIdx(key.getRequiredRelationId()));
	}

	// BusModelDelSubDep2 specified index finders

	/**
	 *	Find zero or more entities into a List using the columns of the IBusModelDelSubDep2ByContDelDep1IdxKey as arguments.
	 *
	 *		@param requiredDelSubDep1Id
	 *
	 *		@return List&lt;BusModelJpaDelSubDep2&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaDelSubDep2> findByContDelDep1Idx(@Param("delSubDep1Id") ICFKeyHash256 requiredDelSubDep1Id) {
		return( busmodel11DelSubDep2Repository.findByContDelDep1Idx(requiredDelSubDep1Id));
	}

	/**
	 *	IBusModelDelSubDep2ByContDelDep1IdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IBusModelDelSubDep2ByContDelDep1IdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaDelSubDep2> findByContDelDep1Idx(IBusModelDelSubDep2ByContDelDep1IdxKey key) {
		return( busmodel11DelSubDep2Repository.findByContDelDep1Idx(key.getRequiredDelSubDep1Id()));
	}

	/**
	 *	Find an entity using the columns of the IBusModelDelSubDep2ByUNameIdxKey as arguments.
	 *
	 *		@param requiredDelSubDep1Id
	 *		@param requiredName
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaDelSubDep2 findByUNameIdx(@Param("delSubDep1Id") ICFKeyHash256 requiredDelSubDep1Id,
		@Param("name") String requiredName) {
		return( busmodel11DelSubDep2Repository.findByUNameIdx(requiredDelSubDep1Id,
			requiredName));
	}

	/**
	 *	IBusModelDelSubDep2ByUNameIdxKey entity finder convenience method for object-cored access.
	 *
	 *		@param key The IBusModelDelSubDep2ByUNameIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaDelSubDep2 findByUNameIdx(IBusModelDelSubDep2ByUNameIdxKey key) {
		return( busmodel11DelSubDep2Repository.findByUNameIdx(key.getRequiredDelSubDep1Id(), key.getRequiredName()));
	}

	// BusModelScope specified lock-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaDelSubDep2 lockByIdIdx(@Param("id") ICFKeyHash256 requiredId) {
		return( busmodel11DelSubDep2Repository.lockByIdIdx(requiredId));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaDelSubDep2> lockByTenantIdx(@Param("tenantId") ICFKeyHash256 requiredTenantId) {
		return( busmodel11DelSubDep2Repository.lockByTenantIdx(requiredTenantId));
	}

	/**
	 *	IBusModelScopeByTenantIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaDelSubDep2> lockByTenantIdx(IBusModelScopeByTenantIdxKey key) {
		return( busmodel11DelSubDep2Repository.lockByTenantIdx(key.getRequiredTenantId()));
	}

	// BusModelDelDep specified lock-by-index methods

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalDefSchemaId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaDelSubDep2> lockByDefSchemaIdx(@Param("defSchemaId") ICFKeyHash256 optionalDefSchemaId) {
		return( busmodel11DelSubDep2Repository.lockByDefSchemaIdx(optionalDefSchemaId));
	}

	/**
	 *	IBusModelDelDepByDefSchemaIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaDelSubDep2> lockByDefSchemaIdx(IBusModelDelDepByDefSchemaIdxKey key) {
		return( busmodel11DelSubDep2Repository.lockByDefSchemaIdx(key.getOptionalDefSchemaId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredRelationId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaDelSubDep2> lockByDelDepIdx(@Param("relationId") ICFKeyHash256 requiredRelationId) {
		return( busmodel11DelSubDep2Repository.lockByDelDepIdx(requiredRelationId));
	}

	/**
	 *	IBusModelDelDepByDelDepIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaDelSubDep2> lockByDelDepIdx(IBusModelDelDepByDelDepIdxKey key) {
		return( busmodel11DelSubDep2Repository.lockByDelDepIdx(key.getRequiredRelationId()));
	}

	// BusModelDelSubDep2 specified lock-by-index methods

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredDelSubDep1Id
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaDelSubDep2> lockByContDelDep1Idx(@Param("delSubDep1Id") ICFKeyHash256 requiredDelSubDep1Id) {
		return( busmodel11DelSubDep2Repository.lockByContDelDep1Idx(requiredDelSubDep1Id));
	}

	/**
	 *	IBusModelDelSubDep2ByContDelDep1IdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaDelSubDep2> lockByContDelDep1Idx(IBusModelDelSubDep2ByContDelDep1IdxKey key) {
		return( busmodel11DelSubDep2Repository.lockByContDelDep1Idx(key.getRequiredDelSubDep1Id()));
	}

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredDelSubDep1Id
	 *		@param requiredName
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaDelSubDep2 lockByUNameIdx(@Param("delSubDep1Id") ICFKeyHash256 requiredDelSubDep1Id,
		@Param("name") String requiredName) {
		return( busmodel11DelSubDep2Repository.lockByUNameIdx(requiredDelSubDep1Id,
			requiredName));
	}

	/**
	 *	IBusModelDelSubDep2ByUNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaDelSubDep2 lockByUNameIdx(IBusModelDelSubDep2ByUNameIdxKey key) {
		return( busmodel11DelSubDep2Repository.lockByUNameIdx(key.getRequiredDelSubDep1Id(), key.getRequiredName()));
	}

	// BusModelScope specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByIdIdx(@Param("id") ICFKeyHash256 requiredId) {
		busmodel11DelSubDep2Repository.deleteByIdIdx(requiredId);
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByTenantIdx(@Param("tenantId") ICFKeyHash256 requiredTenantId) {
		busmodel11DelSubDep2Repository.deleteByTenantIdx(requiredTenantId);
	}

	/**
	 *	IBusModelScopeByTenantIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IBusModelScopeByTenantIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByTenantIdx(IBusModelScopeByTenantIdxKey key) {
		busmodel11DelSubDep2Repository.deleteByTenantIdx(key.getRequiredTenantId());
	}

	// BusModelDelDep specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalDefSchemaId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByDefSchemaIdx(@Param("defSchemaId") ICFKeyHash256 optionalDefSchemaId) {
		busmodel11DelSubDep2Repository.deleteByDefSchemaIdx(optionalDefSchemaId);
	}

	/**
	 *	IBusModelDelDepByDefSchemaIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IBusModelDelDepByDefSchemaIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByDefSchemaIdx(IBusModelDelDepByDefSchemaIdxKey key) {
		busmodel11DelSubDep2Repository.deleteByDefSchemaIdx(key.getOptionalDefSchemaId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredRelationId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByDelDepIdx(@Param("relationId") ICFKeyHash256 requiredRelationId) {
		busmodel11DelSubDep2Repository.deleteByDelDepIdx(requiredRelationId);
	}

	/**
	 *	IBusModelDelDepByDelDepIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IBusModelDelDepByDelDepIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByDelDepIdx(IBusModelDelDepByDelDepIdxKey key) {
		busmodel11DelSubDep2Repository.deleteByDelDepIdx(key.getRequiredRelationId());
	}

	// BusModelDelSubDep2 specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredDelSubDep1Id
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByContDelDep1Idx(@Param("delSubDep1Id") ICFKeyHash256 requiredDelSubDep1Id) {
		busmodel11DelSubDep2Repository.deleteByContDelDep1Idx(requiredDelSubDep1Id);
	}

	/**
	 *	IBusModelDelSubDep2ByContDelDep1IdxKey based lock method for object-cored access.
	 *
	 *		@param key The IBusModelDelSubDep2ByContDelDep1IdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByContDelDep1Idx(IBusModelDelSubDep2ByContDelDep1IdxKey key) {
		busmodel11DelSubDep2Repository.deleteByContDelDep1Idx(key.getRequiredDelSubDep1Id());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredDelSubDep1Id
	 *		@param requiredName
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByUNameIdx(@Param("delSubDep1Id") ICFKeyHash256 requiredDelSubDep1Id,
		@Param("name") String requiredName) {
		busmodel11DelSubDep2Repository.deleteByUNameIdx(requiredDelSubDep1Id,
			requiredName);
	}

	/**
	 *	IBusModelDelSubDep2ByUNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IBusModelDelSubDep2ByUNameIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByUNameIdx(IBusModelDelSubDep2ByUNameIdxKey key) {
		busmodel11DelSubDep2Repository.deleteByUNameIdx(key.getRequiredDelSubDep1Id(), key.getRequiredName());
	}

}
