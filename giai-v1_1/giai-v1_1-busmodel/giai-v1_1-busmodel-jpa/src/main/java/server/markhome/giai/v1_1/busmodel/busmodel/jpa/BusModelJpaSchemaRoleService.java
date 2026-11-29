// Description: Java 25 Spring JPA Service for SchemaRole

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
 *	Service for the BusModelSchemaRole entities defined in server.markhome.giai.v1_1.busmodel.busmodel.jpa
 *	using the BusModelSchemaRoleRepository to access them.
 */
@Service("busmodel11JpaSchemaRoleService")
public class BusModelJpaSchemaRoleService {

	@Autowired
	@Qualifier("busmodel11EntityManagerFactory")
	private LocalContainerEntityManagerFactoryBean busmodel11EntityManagerFactory;

	@Autowired
	private BusModelJpaSchemaRoleRepository busmodel11SchemaRoleRepository;

	/**
	 *	Create an entity, generating any database keys required along the way.
	 *
	 *		@param	data	The entity to be instantiated; must be a specific instance of BusModelJpaSchemaRole, not a subclass.
	 *
	 *		@return The updated/created entity.
	 */
	@Transactional(propagation = Propagation.REQUIRED,rollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaSchemaRole create(BusModelJpaSchemaRole data) {
		final String S_ProcName = "create";
		if (data == null) {
			return( null );
		}
		ICFKeyHash256 originalRequiredId = data.getRequiredId();
		boolean generatedRequiredId = false;
		if (data.getRequiredContainerScopeDef() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Container",
				"Container",
				"data.requiredContainerScopeDef",
				"data.requiredContainerScopeDef",
				"Scope",
				"Scope",
				null);
		}
		if(data.getRequiredScopeId() == null || data.getRequiredScopeId().isNull()) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredScopeId");
		}
		if(data.getRequiredName() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredName");
		}
		if(data.getRequiredEnables() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredEnables");
		}
		if(data.getRequiredIncludes() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredIncludes");
		}
		if (data.getRequiredContainerSchemaDef() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Container",
				"Container",
				"data.requiredContainerSchemaDef",
				"data.requiredContainerSchemaDef",
				"SchemaDef",
				"SchemaDef",
				null);
		}
		if(data.getRequiredSchemaDefId() == null || data.getRequiredSchemaDefId().isNull()) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredSchemaDefId");
		}
		if(data.getRequiredRoleScope() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredRoleScope");
		}
		try {
			if(data.getPKey() != null && !data.getPKey().isNull() && busmodel11SchemaRoleRepository.existsById(($implCommaIJavaOptAtomType$)data.getPKey())) {
				return( (BusModelJpaSchemaRole)(busmodel11SchemaRoleRepository.findById(($implCommaIJavaOptAtomType$)(data.getPKey())).get()));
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
			return busmodel11SchemaRoleRepository.save(data);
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
	public BusModelJpaSchemaRole update(BusModelJpaSchemaRole data) {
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
		if (data.getRequiredContainerScopeDef() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Container",
				"Container",
				"data.requiredContainerScopeDef",
				"data.requiredContainerScopeDef",
				"Scope",
				"Scope",
				null);
		}
		if(data.getRequiredScopeId() == null || data.getRequiredScopeId().isNull()) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredScopeId");
		}
		if(data.getRequiredName() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredName");
		}
		if(data.getRequiredEnables() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredEnables");
		}
		if(data.getRequiredIncludes() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredIncludes");
		}
		if (data.getRequiredContainerSchemaDef() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Container",
				"Container",
				"data.requiredContainerSchemaDef",
				"data.requiredContainerSchemaDef",
				"SchemaDef",
				"SchemaDef",
				null);
		}
		if(data.getRequiredSchemaDefId() == null || data.getRequiredSchemaDefId().isNull()) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredSchemaDefId");
		}
		if(data.getRequiredRoleScope() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredRoleScope");
		}
		// Ensure the entity exists and that the revision matches
		BusModelJpaSchemaRole existing = busmodel11SchemaRoleRepository.findById(($implCommaIJavaOptAtomType$)(data.getPKey()))
			.orElseThrow(() -> new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey()));
		if (existing.getRequiredRevision() != data.getRequiredRevision()) {
			throw new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey());
		}
		// Apply superior data relationships of BusModelRoleDef to existing object
		existing.setRequiredContainerScopeDef(data.getRequiredContainerScopeDef());
		existing.setOptionalLookupDefSchema(data.getOptionalLookupDefSchema());
		// Apply data columns of BusModelRoleDef to existing object
		existing.setRequiredScopeId(data.getRequiredScopeId());
		existing.setOptionalDefSchemaId(data.getOptionalDefSchemaId());
		existing.setRequiredName(data.getRequiredName());
		existing.setRequiredEnables(data.getRequiredEnables());
		existing.setRequiredIncludes(data.getRequiredIncludes());
		// Apply superior data relationships of BusModelSchemaRole to existing object
		existing.setRequiredContainerSchemaDef(data.getRequiredContainerSchemaDef());
		// Apply data columns of BusModelSchemaRole to existing object
		existing.setRequiredSchemaDefId(data.getRequiredSchemaDefId());
		existing.setRequiredRoleScope(data.getRequiredRoleScope());
		// Update the audit columns
		data.setUpdatedAt(LocalDateTime.now());
		// Save the changes we've made
		return busmodel11SchemaRoleRepository.save(existing);
	}

	/**
	 *	Argument-cored find database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredId
	 *
	 *		@return The retrieved entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaSchemaRole find(@Param("id") ICFKeyHash256 requiredId) {
		return( busmodel11SchemaRoleRepository.get(requiredId));
	}

	/**
	 *	Retrieve all entities from the repository
	 *
	 *		@return The list of retrieved entities, which may be empty
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaSchemaRole> findAll() {
		return( busmodel11SchemaRoleRepository.findAll() );
	}

	// BusModelRoleDef specified index finders

	/**
	 *	Find an entity using the columns of the IBusModelRoleDefByUNameIdxKey as arguments.
	 *
	 *		@param requiredScopeId
	 *		@param requiredName
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaSchemaRole findByUNameIdx(@Param("scopeId") ICFKeyHash256 requiredScopeId,
		@Param("name") String requiredName) {
		return( busmodel11SchemaRoleRepository.findByUNameIdx(requiredScopeId,
			requiredName));
	}

	/**
	 *	IBusModelRoleDefByUNameIdxKey entity finder convenience method for object-cored access.
	 *
	 *		@param key The IBusModelRoleDefByUNameIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaSchemaRole findByUNameIdx(IBusModelRoleDefByUNameIdxKey key) {
		return( busmodel11SchemaRoleRepository.findByUNameIdx(key.getRequiredScopeId(), key.getRequiredName()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IBusModelRoleDefByScopeIdxKey as arguments.
	 *
	 *		@param requiredScopeId
	 *
	 *		@return List&lt;BusModelJpaSchemaRole&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaSchemaRole> findByScopeIdx(@Param("scopeId") ICFKeyHash256 requiredScopeId) {
		return( busmodel11SchemaRoleRepository.findByScopeIdx(requiredScopeId));
	}

	/**
	 *	IBusModelRoleDefByScopeIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IBusModelRoleDefByScopeIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaSchemaRole> findByScopeIdx(IBusModelRoleDefByScopeIdxKey key) {
		return( busmodel11SchemaRoleRepository.findByScopeIdx(key.getRequiredScopeId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IBusModelRoleDefByDefSchemaIdxKey as arguments.
	 *
	 *		@param optionalDefSchemaId
	 *
	 *		@return List&lt;BusModelJpaSchemaRole&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaSchemaRole> findByDefSchemaIdx(@Param("defSchemaId") ICFKeyHash256 optionalDefSchemaId) {
		return( busmodel11SchemaRoleRepository.findByDefSchemaIdx(optionalDefSchemaId));
	}

	/**
	 *	IBusModelRoleDefByDefSchemaIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IBusModelRoleDefByDefSchemaIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaSchemaRole> findByDefSchemaIdx(IBusModelRoleDefByDefSchemaIdxKey key) {
		return( busmodel11SchemaRoleRepository.findByDefSchemaIdx(key.getOptionalDefSchemaId()));
	}

	/**
	 *	Find an entity using the columns of the IBusModelRoleDefByUDefIdxKey as arguments.
	 *
	 *		@param requiredScopeId
	 *		@param optionalDefSchemaId
	 *		@param requiredName
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaSchemaRole findByUDefIdx(@Param("scopeId") ICFKeyHash256 requiredScopeId,
		@Param("defSchemaId") ICFKeyHash256 optionalDefSchemaId,
		@Param("name") String requiredName) {
		return( busmodel11SchemaRoleRepository.findByUDefIdx(requiredScopeId,
			optionalDefSchemaId,
			requiredName));
	}

	/**
	 *	IBusModelRoleDefByUDefIdxKey entity finder convenience method for object-cored access.
	 *
	 *		@param key The IBusModelRoleDefByUDefIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaSchemaRole findByUDefIdx(IBusModelRoleDefByUDefIdxKey key) {
		return( busmodel11SchemaRoleRepository.findByUDefIdx(key.getRequiredScopeId(), key.getOptionalDefSchemaId(), key.getRequiredName()));
	}

	// BusModelSchemaRole specified index finders

	/**
	 *	Find zero or more entities into a List using the columns of the IBusModelSchemaRoleBySchemaIdxKey as arguments.
	 *
	 *		@param requiredSchemaDefId
	 *
	 *		@return List&lt;BusModelJpaSchemaRole&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaSchemaRole> findBySchemaIdx(@Param("schemaDefId") ICFKeyHash256 requiredSchemaDefId) {
		return( busmodel11SchemaRoleRepository.findBySchemaIdx(requiredSchemaDefId));
	}

	/**
	 *	IBusModelSchemaRoleBySchemaIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IBusModelSchemaRoleBySchemaIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaSchemaRole> findBySchemaIdx(IBusModelSchemaRoleBySchemaIdxKey key) {
		return( busmodel11SchemaRoleRepository.findBySchemaIdx(key.getRequiredSchemaDefId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IBusModelSchemaRoleByRoleScopeIdxKey as arguments.
	 *
	 *		@param requiredRoleScope
	 *
	 *		@return List&lt;BusModelJpaSchemaRole&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaSchemaRole> findByRoleScopeIdx(@Param("roleScope") IBusModelPubSchema.RoleScopeEnum requiredRoleScope) {
		return( busmodel11SchemaRoleRepository.findByRoleScopeIdx(requiredRoleScope));
	}

	/**
	 *	IBusModelSchemaRoleByRoleScopeIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IBusModelSchemaRoleByRoleScopeIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaSchemaRole> findByRoleScopeIdx(IBusModelSchemaRoleByRoleScopeIdxKey key) {
		return( busmodel11SchemaRoleRepository.findByRoleScopeIdx(key.getRequiredRoleScope()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IBusModelSchemaRoleBySchRoleScpIdxKey as arguments.
	 *
	 *		@param requiredSchemaDefId
	 *		@param requiredRoleScope
	 *
	 *		@return List&lt;BusModelJpaSchemaRole&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaSchemaRole> findBySchRoleScpIdx(@Param("schemaDefId") ICFKeyHash256 requiredSchemaDefId,
		@Param("roleScope") IBusModelPubSchema.RoleScopeEnum requiredRoleScope) {
		return( busmodel11SchemaRoleRepository.findBySchRoleScpIdx(requiredSchemaDefId,
			requiredRoleScope));
	}

	/**
	 *	IBusModelSchemaRoleBySchRoleScpIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IBusModelSchemaRoleBySchRoleScpIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaSchemaRole> findBySchRoleScpIdx(IBusModelSchemaRoleBySchRoleScpIdxKey key) {
		return( busmodel11SchemaRoleRepository.findBySchRoleScpIdx(key.getRequiredSchemaDefId(), key.getRequiredRoleScope()));
	}

	// BusModelRoleDef specified lock-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaSchemaRole lockByIdIdx(@Param("id") ICFKeyHash256 requiredId) {
		return( busmodel11SchemaRoleRepository.lockByIdIdx(requiredId));
	}

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredScopeId
	 *		@param requiredName
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaSchemaRole lockByUNameIdx(@Param("scopeId") ICFKeyHash256 requiredScopeId,
		@Param("name") String requiredName) {
		return( busmodel11SchemaRoleRepository.lockByUNameIdx(requiredScopeId,
			requiredName));
	}

	/**
	 *	IBusModelRoleDefByUNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaSchemaRole lockByUNameIdx(IBusModelRoleDefByUNameIdxKey key) {
		return( busmodel11SchemaRoleRepository.lockByUNameIdx(key.getRequiredScopeId(), key.getRequiredName()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredScopeId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaSchemaRole> lockByScopeIdx(@Param("scopeId") ICFKeyHash256 requiredScopeId) {
		return( busmodel11SchemaRoleRepository.lockByScopeIdx(requiredScopeId));
	}

	/**
	 *	IBusModelRoleDefByScopeIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaSchemaRole> lockByScopeIdx(IBusModelRoleDefByScopeIdxKey key) {
		return( busmodel11SchemaRoleRepository.lockByScopeIdx(key.getRequiredScopeId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalDefSchemaId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaSchemaRole> lockByDefSchemaIdx(@Param("defSchemaId") ICFKeyHash256 optionalDefSchemaId) {
		return( busmodel11SchemaRoleRepository.lockByDefSchemaIdx(optionalDefSchemaId));
	}

	/**
	 *	IBusModelRoleDefByDefSchemaIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaSchemaRole> lockByDefSchemaIdx(IBusModelRoleDefByDefSchemaIdxKey key) {
		return( busmodel11SchemaRoleRepository.lockByDefSchemaIdx(key.getOptionalDefSchemaId()));
	}

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredScopeId
	 *		@param optionalDefSchemaId
	 *		@param requiredName
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaSchemaRole lockByUDefIdx(@Param("scopeId") ICFKeyHash256 requiredScopeId,
		@Param("defSchemaId") ICFKeyHash256 optionalDefSchemaId,
		@Param("name") String requiredName) {
		return( busmodel11SchemaRoleRepository.lockByUDefIdx(requiredScopeId,
			optionalDefSchemaId,
			requiredName));
	}

	/**
	 *	IBusModelRoleDefByUDefIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaSchemaRole lockByUDefIdx(IBusModelRoleDefByUDefIdxKey key) {
		return( busmodel11SchemaRoleRepository.lockByUDefIdx(key.getRequiredScopeId(), key.getOptionalDefSchemaId(), key.getRequiredName()));
	}

	// BusModelSchemaRole specified lock-by-index methods

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSchemaDefId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaSchemaRole> lockBySchemaIdx(@Param("schemaDefId") ICFKeyHash256 requiredSchemaDefId) {
		return( busmodel11SchemaRoleRepository.lockBySchemaIdx(requiredSchemaDefId));
	}

	/**
	 *	IBusModelSchemaRoleBySchemaIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaSchemaRole> lockBySchemaIdx(IBusModelSchemaRoleBySchemaIdxKey key) {
		return( busmodel11SchemaRoleRepository.lockBySchemaIdx(key.getRequiredSchemaDefId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredRoleScope
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaSchemaRole> lockByRoleScopeIdx(@Param("roleScope") IBusModelPubSchema.RoleScopeEnum requiredRoleScope) {
		return( busmodel11SchemaRoleRepository.lockByRoleScopeIdx(requiredRoleScope));
	}

	/**
	 *	IBusModelSchemaRoleByRoleScopeIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaSchemaRole> lockByRoleScopeIdx(IBusModelSchemaRoleByRoleScopeIdxKey key) {
		return( busmodel11SchemaRoleRepository.lockByRoleScopeIdx(key.getRequiredRoleScope()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSchemaDefId
	 *		@param requiredRoleScope
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaSchemaRole> lockBySchRoleScpIdx(@Param("schemaDefId") ICFKeyHash256 requiredSchemaDefId,
		@Param("roleScope") IBusModelPubSchema.RoleScopeEnum requiredRoleScope) {
		return( busmodel11SchemaRoleRepository.lockBySchRoleScpIdx(requiredSchemaDefId,
			requiredRoleScope));
	}

	/**
	 *	IBusModelSchemaRoleBySchRoleScpIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaSchemaRole> lockBySchRoleScpIdx(IBusModelSchemaRoleBySchRoleScpIdxKey key) {
		return( busmodel11SchemaRoleRepository.lockBySchRoleScpIdx(key.getRequiredSchemaDefId(), key.getRequiredRoleScope()));
	}

	// BusModelRoleDef specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByIdIdx(@Param("id") ICFKeyHash256 requiredId) {
		busmodel11SchemaRoleRepository.deleteByIdIdx(requiredId);
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredScopeId
	 *		@param requiredName
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByUNameIdx(@Param("scopeId") ICFKeyHash256 requiredScopeId,
		@Param("name") String requiredName) {
		busmodel11SchemaRoleRepository.deleteByUNameIdx(requiredScopeId,
			requiredName);
	}

	/**
	 *	IBusModelRoleDefByUNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IBusModelRoleDefByUNameIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByUNameIdx(IBusModelRoleDefByUNameIdxKey key) {
		busmodel11SchemaRoleRepository.deleteByUNameIdx(key.getRequiredScopeId(), key.getRequiredName());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredScopeId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByScopeIdx(@Param("scopeId") ICFKeyHash256 requiredScopeId) {
		busmodel11SchemaRoleRepository.deleteByScopeIdx(requiredScopeId);
	}

	/**
	 *	IBusModelRoleDefByScopeIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IBusModelRoleDefByScopeIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByScopeIdx(IBusModelRoleDefByScopeIdxKey key) {
		busmodel11SchemaRoleRepository.deleteByScopeIdx(key.getRequiredScopeId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalDefSchemaId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByDefSchemaIdx(@Param("defSchemaId") ICFKeyHash256 optionalDefSchemaId) {
		busmodel11SchemaRoleRepository.deleteByDefSchemaIdx(optionalDefSchemaId);
	}

	/**
	 *	IBusModelRoleDefByDefSchemaIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IBusModelRoleDefByDefSchemaIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByDefSchemaIdx(IBusModelRoleDefByDefSchemaIdxKey key) {
		busmodel11SchemaRoleRepository.deleteByDefSchemaIdx(key.getOptionalDefSchemaId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredScopeId
	 *		@param optionalDefSchemaId
	 *		@param requiredName
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByUDefIdx(@Param("scopeId") ICFKeyHash256 requiredScopeId,
		@Param("defSchemaId") ICFKeyHash256 optionalDefSchemaId,
		@Param("name") String requiredName) {
		busmodel11SchemaRoleRepository.deleteByUDefIdx(requiredScopeId,
			optionalDefSchemaId,
			requiredName);
	}

	/**
	 *	IBusModelRoleDefByUDefIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IBusModelRoleDefByUDefIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByUDefIdx(IBusModelRoleDefByUDefIdxKey key) {
		busmodel11SchemaRoleRepository.deleteByUDefIdx(key.getRequiredScopeId(), key.getOptionalDefSchemaId(), key.getRequiredName());
	}

	// BusModelSchemaRole specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSchemaDefId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteBySchemaIdx(@Param("schemaDefId") ICFKeyHash256 requiredSchemaDefId) {
		busmodel11SchemaRoleRepository.deleteBySchemaIdx(requiredSchemaDefId);
	}

	/**
	 *	IBusModelSchemaRoleBySchemaIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IBusModelSchemaRoleBySchemaIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteBySchemaIdx(IBusModelSchemaRoleBySchemaIdxKey key) {
		busmodel11SchemaRoleRepository.deleteBySchemaIdx(key.getRequiredSchemaDefId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredRoleScope
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByRoleScopeIdx(@Param("roleScope") IBusModelPubSchema.RoleScopeEnum requiredRoleScope) {
		busmodel11SchemaRoleRepository.deleteByRoleScopeIdx(requiredRoleScope);
	}

	/**
	 *	IBusModelSchemaRoleByRoleScopeIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IBusModelSchemaRoleByRoleScopeIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByRoleScopeIdx(IBusModelSchemaRoleByRoleScopeIdxKey key) {
		busmodel11SchemaRoleRepository.deleteByRoleScopeIdx(key.getRequiredRoleScope());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSchemaDefId
	 *		@param requiredRoleScope
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteBySchRoleScpIdx(@Param("schemaDefId") ICFKeyHash256 requiredSchemaDefId,
		@Param("roleScope") IBusModelPubSchema.RoleScopeEnum requiredRoleScope) {
		busmodel11SchemaRoleRepository.deleteBySchRoleScpIdx(requiredSchemaDefId,
			requiredRoleScope);
	}

	/**
	 *	IBusModelSchemaRoleBySchRoleScpIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IBusModelSchemaRoleBySchRoleScpIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteBySchRoleScpIdx(IBusModelSchemaRoleBySchRoleScpIdxKey key) {
		busmodel11SchemaRoleRepository.deleteBySchRoleScpIdx(key.getRequiredSchemaDefId(), key.getRequiredRoleScope());
	}

}
