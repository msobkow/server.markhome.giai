// Description: Java 25 Spring JPA Service for DelTopDep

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
 *	Service for the BusModelDelTopDep entities defined in server.markhome.giai.v1_1.busmodel.busmodel.jpa
 *	using the BusModelDelTopDepRepository to access them.
 */
@Service("busmodel11JpaDelTopDepService")
public class BusModelJpaDelTopDepService {

	@Autowired
	@Qualifier("busmodel11EntityManagerFactory")
	private LocalContainerEntityManagerFactoryBean busmodel11EntityManagerFactory;

	@Autowired
	private BusModelJpaDelTopDepRepository busmodel11DelTopDepRepository;

	/**
	 *	Create an entity, generating any database keys required along the way.
	 *
	 *		@param	data	The entity to be instantiated; must be a specific instance of BusModelJpaDelTopDep, not a subclass.
	 *
	 *		@return The updated/created entity.
	 */
	@Transactional(propagation = Propagation.REQUIRED,rollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaDelTopDep create(BusModelJpaDelTopDep data) {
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
		if (data.getRequiredContainerTable() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Container",
				"Container",
				"data.requiredContainerTable",
				"data.requiredContainerTable",
				"Table",
				"Table",
				null);
		}
		if(data.getRequiredName() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredName");
		}
		if(data.getRequiredTableId() == null || data.getRequiredTableId().isNull()) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredTableId");
		}
		try {
			if(data.getPKey() != null && !data.getPKey().isNull() && busmodel11DelTopDepRepository.existsById(($implCommaIJavaOptAtomType$)data.getPKey())) {
				return( (BusModelJpaDelTopDep)(busmodel11DelTopDepRepository.findById(($implCommaIJavaOptAtomType$)(data.getPKey())).get()));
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
			return busmodel11DelTopDepRepository.save(data);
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
	public BusModelJpaDelTopDep update(BusModelJpaDelTopDep data) {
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
		if (data.getRequiredContainerTable() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Container",
				"Container",
				"data.requiredContainerTable",
				"data.requiredContainerTable",
				"Table",
				"Table",
				null);
		}
		if(data.getRequiredName() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredName");
		}
		if(data.getRequiredTableId() == null || data.getRequiredTableId().isNull()) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredTableId");
		}
		// Ensure the entity exists and that the revision matches
		BusModelJpaDelTopDep existing = busmodel11DelTopDepRepository.findById(($implCommaIJavaOptAtomType$)(data.getPKey()))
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
		// Apply superior data relationships of BusModelDelTopDep to existing object
		existing.setRequiredContainerTable(data.getRequiredContainerTable());
		existing.setOptionalLookupPrev(data.getOptionalLookupPrev());
		existing.setOptionalLookupNext(data.getOptionalLookupNext());
		// Apply data columns of BusModelDelTopDep to existing object
		existing.setRequiredName(data.getRequiredName());
		existing.setRequiredTableId(data.getRequiredTableId());
		existing.setOptionalPrevId(data.getOptionalPrevId());
		existing.setOptionalNextId(data.getOptionalNextId());
		// Update the audit columns
		data.setUpdatedAt(LocalDateTime.now());
		// Save the changes we've made
		return busmodel11DelTopDepRepository.save(existing);
	}

	/**
	 *	Argument-cored find database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredId
	 *
	 *		@return The retrieved entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaDelTopDep find(@Param("id") ICFKeyHash256 requiredId) {
		return( busmodel11DelTopDepRepository.get(requiredId));
	}

	/**
	 *	Retrieve all entities from the repository
	 *
	 *		@return The list of retrieved entities, which may be empty
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaDelTopDep> findAll() {
		return( busmodel11DelTopDepRepository.findAll() );
	}

	// BusModelScope specified index finders

	/**
	 *	Find zero or more entities into a List using the columns of the IBusModelScopeByTenantIdxKey as arguments.
	 *
	 *		@param requiredTenantId
	 *
	 *		@return List&lt;BusModelJpaDelTopDep&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaDelTopDep> findByTenantIdx(@Param("tenantId") ICFKeyHash256 requiredTenantId) {
		return( busmodel11DelTopDepRepository.findByTenantIdx(requiredTenantId));
	}

	/**
	 *	IBusModelScopeByTenantIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IBusModelScopeByTenantIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaDelTopDep> findByTenantIdx(IBusModelScopeByTenantIdxKey key) {
		return( busmodel11DelTopDepRepository.findByTenantIdx(key.getRequiredTenantId()));
	}

	// BusModelDelDep specified index finders

	/**
	 *	Find zero or more entities into a List using the columns of the IBusModelDelDepByDefSchemaIdxKey as arguments.
	 *
	 *		@param optionalDefSchemaId
	 *
	 *		@return List&lt;BusModelJpaDelTopDep&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaDelTopDep> findByDefSchemaIdx(@Param("defSchemaId") ICFKeyHash256 optionalDefSchemaId) {
		return( busmodel11DelTopDepRepository.findByDefSchemaIdx(optionalDefSchemaId));
	}

	/**
	 *	IBusModelDelDepByDefSchemaIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IBusModelDelDepByDefSchemaIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaDelTopDep> findByDefSchemaIdx(IBusModelDelDepByDefSchemaIdxKey key) {
		return( busmodel11DelTopDepRepository.findByDefSchemaIdx(key.getOptionalDefSchemaId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IBusModelDelDepByDelDepIdxKey as arguments.
	 *
	 *		@param requiredRelationId
	 *
	 *		@return List&lt;BusModelJpaDelTopDep&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaDelTopDep> findByDelDepIdx(@Param("relationId") ICFKeyHash256 requiredRelationId) {
		return( busmodel11DelTopDepRepository.findByDelDepIdx(requiredRelationId));
	}

	/**
	 *	IBusModelDelDepByDelDepIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IBusModelDelDepByDelDepIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaDelTopDep> findByDelDepIdx(IBusModelDelDepByDelDepIdxKey key) {
		return( busmodel11DelTopDepRepository.findByDelDepIdx(key.getRequiredRelationId()));
	}

	// BusModelDelTopDep specified index finders

	/**
	 *	Find zero or more entities into a List using the columns of the IBusModelDelTopDepByDelTopDepTblIdxKey as arguments.
	 *
	 *		@param requiredTableId
	 *
	 *		@return List&lt;BusModelJpaDelTopDep&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaDelTopDep> findByDelTopDepTblIdx(@Param("tableId") ICFKeyHash256 requiredTableId) {
		return( busmodel11DelTopDepRepository.findByDelTopDepTblIdx(requiredTableId));
	}

	/**
	 *	IBusModelDelTopDepByDelTopDepTblIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IBusModelDelTopDepByDelTopDepTblIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaDelTopDep> findByDelTopDepTblIdx(IBusModelDelTopDepByDelTopDepTblIdxKey key) {
		return( busmodel11DelTopDepRepository.findByDelTopDepTblIdx(key.getRequiredTableId()));
	}

	/**
	 *	Find an entity using the columns of the IBusModelDelTopDepByUNameIdxKey as arguments.
	 *
	 *		@param requiredTableId
	 *		@param requiredName
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaDelTopDep findByUNameIdx(@Param("tableId") ICFKeyHash256 requiredTableId,
		@Param("name") String requiredName) {
		return( busmodel11DelTopDepRepository.findByUNameIdx(requiredTableId,
			requiredName));
	}

	/**
	 *	IBusModelDelTopDepByUNameIdxKey entity finder convenience method for object-cored access.
	 *
	 *		@param key The IBusModelDelTopDepByUNameIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaDelTopDep findByUNameIdx(IBusModelDelTopDepByUNameIdxKey key) {
		return( busmodel11DelTopDepRepository.findByUNameIdx(key.getRequiredTableId(), key.getRequiredName()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IBusModelDelTopDepByPrevIdxKey as arguments.
	 *
	 *		@param optionalPrevId
	 *
	 *		@return List&lt;BusModelJpaDelTopDep&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaDelTopDep> findByPrevIdx(@Param("prevId") ICFKeyHash256 optionalPrevId) {
		return( busmodel11DelTopDepRepository.findByPrevIdx(optionalPrevId));
	}

	/**
	 *	IBusModelDelTopDepByPrevIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IBusModelDelTopDepByPrevIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaDelTopDep> findByPrevIdx(IBusModelDelTopDepByPrevIdxKey key) {
		return( busmodel11DelTopDepRepository.findByPrevIdx(key.getOptionalPrevId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IBusModelDelTopDepByNextIdxKey as arguments.
	 *
	 *		@param optionalNextId
	 *
	 *		@return List&lt;BusModelJpaDelTopDep&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaDelTopDep> findByNextIdx(@Param("nextId") ICFKeyHash256 optionalNextId) {
		return( busmodel11DelTopDepRepository.findByNextIdx(optionalNextId));
	}

	/**
	 *	IBusModelDelTopDepByNextIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IBusModelDelTopDepByNextIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaDelTopDep> findByNextIdx(IBusModelDelTopDepByNextIdxKey key) {
		return( busmodel11DelTopDepRepository.findByNextIdx(key.getOptionalNextId()));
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
	public BusModelJpaDelTopDep lockByIdIdx(@Param("id") ICFKeyHash256 requiredId) {
		return( busmodel11DelTopDepRepository.lockByIdIdx(requiredId));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaDelTopDep> lockByTenantIdx(@Param("tenantId") ICFKeyHash256 requiredTenantId) {
		return( busmodel11DelTopDepRepository.lockByTenantIdx(requiredTenantId));
	}

	/**
	 *	IBusModelScopeByTenantIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaDelTopDep> lockByTenantIdx(IBusModelScopeByTenantIdxKey key) {
		return( busmodel11DelTopDepRepository.lockByTenantIdx(key.getRequiredTenantId()));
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
	public List<BusModelJpaDelTopDep> lockByDefSchemaIdx(@Param("defSchemaId") ICFKeyHash256 optionalDefSchemaId) {
		return( busmodel11DelTopDepRepository.lockByDefSchemaIdx(optionalDefSchemaId));
	}

	/**
	 *	IBusModelDelDepByDefSchemaIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaDelTopDep> lockByDefSchemaIdx(IBusModelDelDepByDefSchemaIdxKey key) {
		return( busmodel11DelTopDepRepository.lockByDefSchemaIdx(key.getOptionalDefSchemaId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredRelationId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaDelTopDep> lockByDelDepIdx(@Param("relationId") ICFKeyHash256 requiredRelationId) {
		return( busmodel11DelTopDepRepository.lockByDelDepIdx(requiredRelationId));
	}

	/**
	 *	IBusModelDelDepByDelDepIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaDelTopDep> lockByDelDepIdx(IBusModelDelDepByDelDepIdxKey key) {
		return( busmodel11DelTopDepRepository.lockByDelDepIdx(key.getRequiredRelationId()));
	}

	// BusModelDelTopDep specified lock-by-index methods

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTableId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaDelTopDep> lockByDelTopDepTblIdx(@Param("tableId") ICFKeyHash256 requiredTableId) {
		return( busmodel11DelTopDepRepository.lockByDelTopDepTblIdx(requiredTableId));
	}

	/**
	 *	IBusModelDelTopDepByDelTopDepTblIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaDelTopDep> lockByDelTopDepTblIdx(IBusModelDelTopDepByDelTopDepTblIdxKey key) {
		return( busmodel11DelTopDepRepository.lockByDelTopDepTblIdx(key.getRequiredTableId()));
	}

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTableId
	 *		@param requiredName
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaDelTopDep lockByUNameIdx(@Param("tableId") ICFKeyHash256 requiredTableId,
		@Param("name") String requiredName) {
		return( busmodel11DelTopDepRepository.lockByUNameIdx(requiredTableId,
			requiredName));
	}

	/**
	 *	IBusModelDelTopDepByUNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaDelTopDep lockByUNameIdx(IBusModelDelTopDepByUNameIdxKey key) {
		return( busmodel11DelTopDepRepository.lockByUNameIdx(key.getRequiredTableId(), key.getRequiredName()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalPrevId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaDelTopDep> lockByPrevIdx(@Param("prevId") ICFKeyHash256 optionalPrevId) {
		return( busmodel11DelTopDepRepository.lockByPrevIdx(optionalPrevId));
	}

	/**
	 *	IBusModelDelTopDepByPrevIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaDelTopDep> lockByPrevIdx(IBusModelDelTopDepByPrevIdxKey key) {
		return( busmodel11DelTopDepRepository.lockByPrevIdx(key.getOptionalPrevId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalNextId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaDelTopDep> lockByNextIdx(@Param("nextId") ICFKeyHash256 optionalNextId) {
		return( busmodel11DelTopDepRepository.lockByNextIdx(optionalNextId));
	}

	/**
	 *	IBusModelDelTopDepByNextIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaDelTopDep> lockByNextIdx(IBusModelDelTopDepByNextIdxKey key) {
		return( busmodel11DelTopDepRepository.lockByNextIdx(key.getOptionalNextId()));
	}

	// BusModelScope specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByIdIdx(@Param("id") ICFKeyHash256 requiredId) {
		busmodel11DelTopDepRepository.deleteByIdIdx(requiredId);
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByTenantIdx(@Param("tenantId") ICFKeyHash256 requiredTenantId) {
		busmodel11DelTopDepRepository.deleteByTenantIdx(requiredTenantId);
	}

	/**
	 *	IBusModelScopeByTenantIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IBusModelScopeByTenantIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByTenantIdx(IBusModelScopeByTenantIdxKey key) {
		busmodel11DelTopDepRepository.deleteByTenantIdx(key.getRequiredTenantId());
	}

	// BusModelDelDep specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalDefSchemaId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByDefSchemaIdx(@Param("defSchemaId") ICFKeyHash256 optionalDefSchemaId) {
		busmodel11DelTopDepRepository.deleteByDefSchemaIdx(optionalDefSchemaId);
	}

	/**
	 *	IBusModelDelDepByDefSchemaIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IBusModelDelDepByDefSchemaIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByDefSchemaIdx(IBusModelDelDepByDefSchemaIdxKey key) {
		busmodel11DelTopDepRepository.deleteByDefSchemaIdx(key.getOptionalDefSchemaId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredRelationId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByDelDepIdx(@Param("relationId") ICFKeyHash256 requiredRelationId) {
		busmodel11DelTopDepRepository.deleteByDelDepIdx(requiredRelationId);
	}

	/**
	 *	IBusModelDelDepByDelDepIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IBusModelDelDepByDelDepIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByDelDepIdx(IBusModelDelDepByDelDepIdxKey key) {
		busmodel11DelTopDepRepository.deleteByDelDepIdx(key.getRequiredRelationId());
	}

	// BusModelDelTopDep specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTableId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByDelTopDepTblIdx(@Param("tableId") ICFKeyHash256 requiredTableId) {
		busmodel11DelTopDepRepository.deleteByDelTopDepTblIdx(requiredTableId);
	}

	/**
	 *	IBusModelDelTopDepByDelTopDepTblIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IBusModelDelTopDepByDelTopDepTblIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByDelTopDepTblIdx(IBusModelDelTopDepByDelTopDepTblIdxKey key) {
		busmodel11DelTopDepRepository.deleteByDelTopDepTblIdx(key.getRequiredTableId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTableId
	 *		@param requiredName
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByUNameIdx(@Param("tableId") ICFKeyHash256 requiredTableId,
		@Param("name") String requiredName) {
		busmodel11DelTopDepRepository.deleteByUNameIdx(requiredTableId,
			requiredName);
	}

	/**
	 *	IBusModelDelTopDepByUNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IBusModelDelTopDepByUNameIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByUNameIdx(IBusModelDelTopDepByUNameIdxKey key) {
		busmodel11DelTopDepRepository.deleteByUNameIdx(key.getRequiredTableId(), key.getRequiredName());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalPrevId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByPrevIdx(@Param("prevId") ICFKeyHash256 optionalPrevId) {
		busmodel11DelTopDepRepository.deleteByPrevIdx(optionalPrevId);
	}

	/**
	 *	IBusModelDelTopDepByPrevIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IBusModelDelTopDepByPrevIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByPrevIdx(IBusModelDelTopDepByPrevIdxKey key) {
		busmodel11DelTopDepRepository.deleteByPrevIdx(key.getOptionalPrevId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalNextId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByNextIdx(@Param("nextId") ICFKeyHash256 optionalNextId) {
		busmodel11DelTopDepRepository.deleteByNextIdx(optionalNextId);
	}

	/**
	 *	IBusModelDelTopDepByNextIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IBusModelDelTopDepByNextIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByNextIdx(IBusModelDelTopDepByNextIdxKey key) {
		busmodel11DelTopDepRepository.deleteByNextIdx(key.getOptionalNextId());
	}

}
