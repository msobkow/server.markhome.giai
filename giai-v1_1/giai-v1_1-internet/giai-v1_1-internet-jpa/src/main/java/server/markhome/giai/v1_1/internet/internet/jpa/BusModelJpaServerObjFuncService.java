// Description: Java 25 Spring JPA Service for ServerObjFunc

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
 *	Service for the BusModelServerObjFunc entities defined in server.markhome.giai.v1_1.internet.internet.jpa
 *	using the BusModelServerObjFuncRepository to access them.
 */
@Service("busmodel11JpaServerObjFuncService")
public class BusModelJpaServerObjFuncService {

	@Autowired
	@Qualifier("busmodel11EntityManagerFactory")
	private LocalContainerEntityManagerFactoryBean busmodel11EntityManagerFactory;

	@Autowired
	private BusModelJpaServerObjFuncRepository busmodel11ServerObjFuncRepository;

	/**
	 *	Create an entity, generating any database keys required along the way.
	 *
	 *		@param	data	The entity to be instantiated; must be a specific instance of BusModelJpaServerObjFunc, not a subclass.
	 *
	 *		@return The updated/created entity.
	 */
	@Transactional(propagation = Propagation.REQUIRED,rollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaServerObjFunc create(BusModelJpaServerObjFunc data) {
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
		if (data.getRequiredContainerForTable() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Container",
				"Container",
				"data.requiredContainerForTable",
				"data.requiredContainerForTable",
				"Table",
				"Table",
				null);
		}
		if(data.getRequiredTableId() == null || data.getRequiredTableId().isNull()) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredTableId");
		}
		if(data.getRequiredName() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredName");
		}
		if(data.getRequiredCodeVis() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredCodeVis");
		}
		if(data.getRequiredJMethodBody() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredJMethodBody");
		}
		if(data.getRequiredCppMethodBody() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredCppMethodBody");
		}
		if(data.getRequiredCsMethodBody() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredCsMethodBody");
		}
		try {
			if(data.getPKey() != null && !data.getPKey().isNull() && busmodel11ServerObjFuncRepository.existsById(($implCommaIJavaOptAtomType$)data.getPKey())) {
				return( (BusModelJpaServerObjFunc)(busmodel11ServerObjFuncRepository.findById(($implCommaIJavaOptAtomType$)(data.getPKey())).get()));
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
			return busmodel11ServerObjFuncRepository.save(data);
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
	public BusModelJpaServerObjFunc update(BusModelJpaServerObjFunc data) {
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
		if (data.getRequiredContainerForTable() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Container",
				"Container",
				"data.requiredContainerForTable",
				"data.requiredContainerForTable",
				"Table",
				"Table",
				null);
		}
		if(data.getRequiredTableId() == null || data.getRequiredTableId().isNull()) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredTableId");
		}
		if(data.getRequiredName() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredName");
		}
		if(data.getRequiredCodeVis() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredCodeVis");
		}
		if(data.getRequiredJMethodBody() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredJMethodBody");
		}
		if(data.getRequiredCppMethodBody() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredCppMethodBody");
		}
		if(data.getRequiredCsMethodBody() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredCsMethodBody");
		}
		// Ensure the entity exists and that the revision matches
		BusModelJpaServerObjFunc existing = busmodel11ServerObjFuncRepository.findById(($implCommaIJavaOptAtomType$)(data.getPKey()))
			.orElseThrow(() -> new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey()));
		if (existing.getRequiredRevision() != data.getRequiredRevision()) {
			throw new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey());
		}
		// Apply superior data relationships of BusModelScope to existing object
		existing.setRequiredOwnerTenant(data.getRequiredTenantId());
		// Apply data columns of BusModelScope to existing object
		existing.setRequiredTenantId(data.getRequiredTenantId());
		// Apply superior data relationships of BusModelServerMethod to existing object
		existing.setOptionalLookupDefSchema(data.getOptionalLookupDefSchema());
		existing.setRequiredContainerForTable(data.getRequiredContainerForTable());
		// Apply data columns of BusModelServerMethod to existing object
		existing.setRequiredTableId(data.getRequiredTableId());
		existing.setOptionalDefSchemaId(data.getOptionalDefSchemaId());
		existing.setRequiredName(data.getRequiredName());
		existing.setOptionalShortName(data.getOptionalShortName());
		existing.setOptionalLabel(data.getOptionalLabel());
		existing.setOptionalShortDescription(data.getOptionalShortDescription());
		existing.setOptionalDescription(data.getOptionalDescription());
		existing.setOptionalSuffix(data.getOptionalSuffix());
		existing.setRequiredIsInstanceMethod(data.getRequiredIsInstanceMethod());
		existing.setRequiredIsServerOnly(data.getRequiredIsServerOnly());
		existing.setRequiredCodeVis(data.getRequiredCodeVis());
		existing.setRequiredJMethodBody(data.getRequiredJMethodBody());
		existing.setRequiredCppMethodBody(data.getRequiredCppMethodBody());
		existing.setRequiredCsMethodBody(data.getRequiredCsMethodBody());
		// Apply superior data relationships of BusModelServerObjFunc to existing object
		existing.setOptionalLookupRetTable(data.getOptionalLookupRetTable());
		// Apply data columns of BusModelServerObjFunc to existing object
		existing.setOptionalRetTableId(data.getOptionalRetTableId());
		// Update the audit columns
		data.setUpdatedAt(LocalDateTime.now());
		// Save the changes we've made
		return busmodel11ServerObjFuncRepository.save(existing);
	}

	/**
	 *	Argument-cored find database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredId
	 *
	 *		@return The retrieved entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaServerObjFunc find(@Param("id") ICFKeyHash256 requiredId) {
		return( busmodel11ServerObjFuncRepository.get(requiredId));
	}

	/**
	 *	Retrieve all entities from the repository
	 *
	 *		@return The list of retrieved entities, which may be empty
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaServerObjFunc> findAll() {
		return( busmodel11ServerObjFuncRepository.findAll() );
	}

	// BusModelScope specified index finders

	/**
	 *	Find zero or more entities into a List using the columns of the IBusModelScopeByTenantIdxKey as arguments.
	 *
	 *		@param requiredTenantId
	 *
	 *		@return List&lt;BusModelJpaServerObjFunc&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaServerObjFunc> findByTenantIdx(@Param("tenantId") ICFKeyHash256 requiredTenantId) {
		return( busmodel11ServerObjFuncRepository.findByTenantIdx(requiredTenantId));
	}

	/**
	 *	IBusModelScopeByTenantIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IBusModelScopeByTenantIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaServerObjFunc> findByTenantIdx(IBusModelScopeByTenantIdxKey key) {
		return( busmodel11ServerObjFuncRepository.findByTenantIdx(key.getRequiredTenantId()));
	}

	// BusModelServerMethod specified index finders

	/**
	 *	Find an entity using the columns of the IBusModelServerMethodByUNameIdxKey as arguments.
	 *
	 *		@param requiredTableId
	 *		@param requiredName
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaServerObjFunc findByUNameIdx(@Param("tableId") ICFKeyHash256 requiredTableId,
		@Param("name") String requiredName) {
		return( busmodel11ServerObjFuncRepository.findByUNameIdx(requiredTableId,
			requiredName));
	}

	/**
	 *	IBusModelServerMethodByUNameIdxKey entity finder convenience method for object-cored access.
	 *
	 *		@param key The IBusModelServerMethodByUNameIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaServerObjFunc findByUNameIdx(IBusModelServerMethodByUNameIdxKey key) {
		return( busmodel11ServerObjFuncRepository.findByUNameIdx(key.getRequiredTableId(), key.getRequiredName()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IBusModelServerMethodByMethTableIdxKey as arguments.
	 *
	 *		@param requiredTableId
	 *
	 *		@return List&lt;BusModelJpaServerObjFunc&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaServerObjFunc> findByMethTableIdx(@Param("tableId") ICFKeyHash256 requiredTableId) {
		return( busmodel11ServerObjFuncRepository.findByMethTableIdx(requiredTableId));
	}

	/**
	 *	IBusModelServerMethodByMethTableIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IBusModelServerMethodByMethTableIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaServerObjFunc> findByMethTableIdx(IBusModelServerMethodByMethTableIdxKey key) {
		return( busmodel11ServerObjFuncRepository.findByMethTableIdx(key.getRequiredTableId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IBusModelServerMethodByMethCodeVisIdxKey as arguments.
	 *
	 *		@param requiredCodeVis
	 *
	 *		@return List&lt;BusModelJpaServerObjFunc&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaServerObjFunc> findByMethCodeVisIdx(@Param("codeVis") IBusModelPubSchema.CodeVisibilityEnum requiredCodeVis) {
		return( busmodel11ServerObjFuncRepository.findByMethCodeVisIdx(requiredCodeVis));
	}

	/**
	 *	IBusModelServerMethodByMethCodeVisIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IBusModelServerMethodByMethCodeVisIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaServerObjFunc> findByMethCodeVisIdx(IBusModelServerMethodByMethCodeVisIdxKey key) {
		return( busmodel11ServerObjFuncRepository.findByMethCodeVisIdx(key.getRequiredCodeVis()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IBusModelServerMethodByMethTableVisIdxKey as arguments.
	 *
	 *		@param requiredTableId
	 *		@param requiredCodeVis
	 *
	 *		@return List&lt;BusModelJpaServerObjFunc&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaServerObjFunc> findByMethTableVisIdx(@Param("tableId") ICFKeyHash256 requiredTableId,
		@Param("codeVis") IBusModelPubSchema.CodeVisibilityEnum requiredCodeVis) {
		return( busmodel11ServerObjFuncRepository.findByMethTableVisIdx(requiredTableId,
			requiredCodeVis));
	}

	/**
	 *	IBusModelServerMethodByMethTableVisIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IBusModelServerMethodByMethTableVisIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaServerObjFunc> findByMethTableVisIdx(IBusModelServerMethodByMethTableVisIdxKey key) {
		return( busmodel11ServerObjFuncRepository.findByMethTableVisIdx(key.getRequiredTableId(), key.getRequiredCodeVis()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IBusModelServerMethodByDefSchemaIdxKey as arguments.
	 *
	 *		@param optionalDefSchemaId
	 *
	 *		@return List&lt;BusModelJpaServerObjFunc&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaServerObjFunc> findByDefSchemaIdx(@Param("defSchemaId") ICFKeyHash256 optionalDefSchemaId) {
		return( busmodel11ServerObjFuncRepository.findByDefSchemaIdx(optionalDefSchemaId));
	}

	/**
	 *	IBusModelServerMethodByDefSchemaIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IBusModelServerMethodByDefSchemaIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaServerObjFunc> findByDefSchemaIdx(IBusModelServerMethodByDefSchemaIdxKey key) {
		return( busmodel11ServerObjFuncRepository.findByDefSchemaIdx(key.getOptionalDefSchemaId()));
	}

	// BusModelServerObjFunc specified index finders

	/**
	 *	Find zero or more entities into a List using the columns of the IBusModelServerObjFuncByRetTblIdxKey as arguments.
	 *
	 *		@param optionalRetTableId
	 *
	 *		@return List&lt;BusModelJpaServerObjFunc&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaServerObjFunc> findByRetTblIdx(@Param("retTableId") ICFKeyHash256 optionalRetTableId) {
		return( busmodel11ServerObjFuncRepository.findByRetTblIdx(optionalRetTableId));
	}

	/**
	 *	IBusModelServerObjFuncByRetTblIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IBusModelServerObjFuncByRetTblIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaServerObjFunc> findByRetTblIdx(IBusModelServerObjFuncByRetTblIdxKey key) {
		return( busmodel11ServerObjFuncRepository.findByRetTblIdx(key.getOptionalRetTableId()));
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
	public BusModelJpaServerObjFunc lockByIdIdx(@Param("id") ICFKeyHash256 requiredId) {
		return( busmodel11ServerObjFuncRepository.lockByIdIdx(requiredId));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaServerObjFunc> lockByTenantIdx(@Param("tenantId") ICFKeyHash256 requiredTenantId) {
		return( busmodel11ServerObjFuncRepository.lockByTenantIdx(requiredTenantId));
	}

	/**
	 *	IBusModelScopeByTenantIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaServerObjFunc> lockByTenantIdx(IBusModelScopeByTenantIdxKey key) {
		return( busmodel11ServerObjFuncRepository.lockByTenantIdx(key.getRequiredTenantId()));
	}

	// BusModelServerMethod specified lock-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTableId
	 *		@param requiredName
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaServerObjFunc lockByUNameIdx(@Param("tableId") ICFKeyHash256 requiredTableId,
		@Param("name") String requiredName) {
		return( busmodel11ServerObjFuncRepository.lockByUNameIdx(requiredTableId,
			requiredName));
	}

	/**
	 *	IBusModelServerMethodByUNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaServerObjFunc lockByUNameIdx(IBusModelServerMethodByUNameIdxKey key) {
		return( busmodel11ServerObjFuncRepository.lockByUNameIdx(key.getRequiredTableId(), key.getRequiredName()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTableId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaServerObjFunc> lockByMethTableIdx(@Param("tableId") ICFKeyHash256 requiredTableId) {
		return( busmodel11ServerObjFuncRepository.lockByMethTableIdx(requiredTableId));
	}

	/**
	 *	IBusModelServerMethodByMethTableIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaServerObjFunc> lockByMethTableIdx(IBusModelServerMethodByMethTableIdxKey key) {
		return( busmodel11ServerObjFuncRepository.lockByMethTableIdx(key.getRequiredTableId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredCodeVis
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaServerObjFunc> lockByMethCodeVisIdx(@Param("codeVis") IBusModelPubSchema.CodeVisibilityEnum requiredCodeVis) {
		return( busmodel11ServerObjFuncRepository.lockByMethCodeVisIdx(requiredCodeVis));
	}

	/**
	 *	IBusModelServerMethodByMethCodeVisIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaServerObjFunc> lockByMethCodeVisIdx(IBusModelServerMethodByMethCodeVisIdxKey key) {
		return( busmodel11ServerObjFuncRepository.lockByMethCodeVisIdx(key.getRequiredCodeVis()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTableId
	 *		@param requiredCodeVis
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaServerObjFunc> lockByMethTableVisIdx(@Param("tableId") ICFKeyHash256 requiredTableId,
		@Param("codeVis") IBusModelPubSchema.CodeVisibilityEnum requiredCodeVis) {
		return( busmodel11ServerObjFuncRepository.lockByMethTableVisIdx(requiredTableId,
			requiredCodeVis));
	}

	/**
	 *	IBusModelServerMethodByMethTableVisIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaServerObjFunc> lockByMethTableVisIdx(IBusModelServerMethodByMethTableVisIdxKey key) {
		return( busmodel11ServerObjFuncRepository.lockByMethTableVisIdx(key.getRequiredTableId(), key.getRequiredCodeVis()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalDefSchemaId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaServerObjFunc> lockByDefSchemaIdx(@Param("defSchemaId") ICFKeyHash256 optionalDefSchemaId) {
		return( busmodel11ServerObjFuncRepository.lockByDefSchemaIdx(optionalDefSchemaId));
	}

	/**
	 *	IBusModelServerMethodByDefSchemaIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaServerObjFunc> lockByDefSchemaIdx(IBusModelServerMethodByDefSchemaIdxKey key) {
		return( busmodel11ServerObjFuncRepository.lockByDefSchemaIdx(key.getOptionalDefSchemaId()));
	}

	// BusModelServerObjFunc specified lock-by-index methods

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalRetTableId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaServerObjFunc> lockByRetTblIdx(@Param("retTableId") ICFKeyHash256 optionalRetTableId) {
		return( busmodel11ServerObjFuncRepository.lockByRetTblIdx(optionalRetTableId));
	}

	/**
	 *	IBusModelServerObjFuncByRetTblIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaServerObjFunc> lockByRetTblIdx(IBusModelServerObjFuncByRetTblIdxKey key) {
		return( busmodel11ServerObjFuncRepository.lockByRetTblIdx(key.getOptionalRetTableId()));
	}

	// BusModelScope specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByIdIdx(@Param("id") ICFKeyHash256 requiredId) {
		busmodel11ServerObjFuncRepository.deleteByIdIdx(requiredId);
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByTenantIdx(@Param("tenantId") ICFKeyHash256 requiredTenantId) {
		busmodel11ServerObjFuncRepository.deleteByTenantIdx(requiredTenantId);
	}

	/**
	 *	IBusModelScopeByTenantIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IBusModelScopeByTenantIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByTenantIdx(IBusModelScopeByTenantIdxKey key) {
		busmodel11ServerObjFuncRepository.deleteByTenantIdx(key.getRequiredTenantId());
	}

	// BusModelServerMethod specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTableId
	 *		@param requiredName
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByUNameIdx(@Param("tableId") ICFKeyHash256 requiredTableId,
		@Param("name") String requiredName) {
		busmodel11ServerObjFuncRepository.deleteByUNameIdx(requiredTableId,
			requiredName);
	}

	/**
	 *	IBusModelServerMethodByUNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IBusModelServerMethodByUNameIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByUNameIdx(IBusModelServerMethodByUNameIdxKey key) {
		busmodel11ServerObjFuncRepository.deleteByUNameIdx(key.getRequiredTableId(), key.getRequiredName());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTableId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByMethTableIdx(@Param("tableId") ICFKeyHash256 requiredTableId) {
		busmodel11ServerObjFuncRepository.deleteByMethTableIdx(requiredTableId);
	}

	/**
	 *	IBusModelServerMethodByMethTableIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IBusModelServerMethodByMethTableIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByMethTableIdx(IBusModelServerMethodByMethTableIdxKey key) {
		busmodel11ServerObjFuncRepository.deleteByMethTableIdx(key.getRequiredTableId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredCodeVis
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByMethCodeVisIdx(@Param("codeVis") IBusModelPubSchema.CodeVisibilityEnum requiredCodeVis) {
		busmodel11ServerObjFuncRepository.deleteByMethCodeVisIdx(requiredCodeVis);
	}

	/**
	 *	IBusModelServerMethodByMethCodeVisIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IBusModelServerMethodByMethCodeVisIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByMethCodeVisIdx(IBusModelServerMethodByMethCodeVisIdxKey key) {
		busmodel11ServerObjFuncRepository.deleteByMethCodeVisIdx(key.getRequiredCodeVis());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTableId
	 *		@param requiredCodeVis
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByMethTableVisIdx(@Param("tableId") ICFKeyHash256 requiredTableId,
		@Param("codeVis") IBusModelPubSchema.CodeVisibilityEnum requiredCodeVis) {
		busmodel11ServerObjFuncRepository.deleteByMethTableVisIdx(requiredTableId,
			requiredCodeVis);
	}

	/**
	 *	IBusModelServerMethodByMethTableVisIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IBusModelServerMethodByMethTableVisIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByMethTableVisIdx(IBusModelServerMethodByMethTableVisIdxKey key) {
		busmodel11ServerObjFuncRepository.deleteByMethTableVisIdx(key.getRequiredTableId(), key.getRequiredCodeVis());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalDefSchemaId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByDefSchemaIdx(@Param("defSchemaId") ICFKeyHash256 optionalDefSchemaId) {
		busmodel11ServerObjFuncRepository.deleteByDefSchemaIdx(optionalDefSchemaId);
	}

	/**
	 *	IBusModelServerMethodByDefSchemaIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IBusModelServerMethodByDefSchemaIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByDefSchemaIdx(IBusModelServerMethodByDefSchemaIdxKey key) {
		busmodel11ServerObjFuncRepository.deleteByDefSchemaIdx(key.getOptionalDefSchemaId());
	}

	// BusModelServerObjFunc specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalRetTableId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByRetTblIdx(@Param("retTableId") ICFKeyHash256 optionalRetTableId) {
		busmodel11ServerObjFuncRepository.deleteByRetTblIdx(optionalRetTableId);
	}

	/**
	 *	IBusModelServerObjFuncByRetTblIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IBusModelServerObjFuncByRetTblIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByRetTblIdx(IBusModelServerObjFuncByRetTblIdxKey key) {
		busmodel11ServerObjFuncRepository.deleteByRetTblIdx(key.getOptionalRetTableId());
	}

}
