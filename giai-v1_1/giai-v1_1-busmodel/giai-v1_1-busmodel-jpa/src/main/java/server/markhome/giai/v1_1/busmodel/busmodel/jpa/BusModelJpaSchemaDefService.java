// Description: Java 25 Spring JPA Service for SchemaDef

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
 *	Service for the BusModelSchemaDef entities defined in server.markhome.giai.v1_1.busmodel.busmodel.jpa
 *	using the BusModelSchemaDefRepository to access them.
 */
@Service("busmodel11JpaSchemaDefService")
public class BusModelJpaSchemaDefService {

	@Autowired
	@Qualifier("busmodel11EntityManagerFactory")
	private LocalContainerEntityManagerFactoryBean busmodel11EntityManagerFactory;

	@Autowired
	private BusModelJpaSchemaDefRepository busmodel11SchemaDefRepository;

	/**
	 *	Create an entity, generating any database keys required along the way.
	 *
	 *		@param	data	The entity to be instantiated; must be a specific instance of BusModelJpaSchemaDef, not a subclass.
	 *
	 *		@return The updated/created entity.
	 */
	@Transactional(propagation = Propagation.REQUIRED,rollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaSchemaDef create(BusModelJpaSchemaDef data) {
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
		if (data.getRequiredContainerMinorVersion() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Container",
				"Container",
				"data.requiredContainerMinorVersion",
				"data.requiredContainerMinorVersion",
				"MinorVersion",
				"MinorVersion",
				null);
		}
		if (data.getRequiredOwnerCTenant() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Owner",
				"Owner",
				"data.requiredOwnerCTenant",
				"data.requiredOwnerCTenant",
				"Tenant",
				"Tenant",
				null);
		}
		if(data.getRequiredCTenantId() == null || data.getRequiredCTenantId().isNull()) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredCTenantId");
		}
		if(data.getRequiredMinorVersionId() == null || data.getRequiredMinorVersionId().isNull()) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredMinorVersionId");
		}
		if(data.getRequiredName() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredName");
		}
		if(data.getRequiredCopyrightPeriod() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredCopyrightPeriod");
		}
		if(data.getRequiredCopyrightHolder() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredCopyrightHolder");
		}
		if(data.getRequiredAuthorEMail() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredAuthorEMail");
		}
		if(data.getRequiredProjectURL() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredProjectURL");
		}
		if(data.getRequiredPublishURI() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredPublishURI");
		}
		try {
			if(data.getPKey() != null && !data.getPKey().isNull() && busmodel11SchemaDefRepository.existsById(($implCommaIJavaOptAtomType$)data.getPKey())) {
				return( (BusModelJpaSchemaDef)(busmodel11SchemaDefRepository.findById(($implCommaIJavaOptAtomType$)(data.getPKey())).get()));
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
			return busmodel11SchemaDefRepository.save(data);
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
	public BusModelJpaSchemaDef update(BusModelJpaSchemaDef data) {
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
		if (data.getRequiredContainerMinorVersion() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Container",
				"Container",
				"data.requiredContainerMinorVersion",
				"data.requiredContainerMinorVersion",
				"MinorVersion",
				"MinorVersion",
				null);
		}
		if (data.getRequiredOwnerCTenant() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Owner",
				"Owner",
				"data.requiredOwnerCTenant",
				"data.requiredOwnerCTenant",
				"Tenant",
				"Tenant",
				null);
		}
		if(data.getRequiredCTenantId() == null || data.getRequiredCTenantId().isNull()) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredCTenantId");
		}
		if(data.getRequiredMinorVersionId() == null || data.getRequiredMinorVersionId().isNull()) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredMinorVersionId");
		}
		if(data.getRequiredName() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredName");
		}
		if(data.getRequiredCopyrightPeriod() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredCopyrightPeriod");
		}
		if(data.getRequiredCopyrightHolder() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredCopyrightHolder");
		}
		if(data.getRequiredAuthorEMail() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredAuthorEMail");
		}
		if(data.getRequiredProjectURL() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredProjectURL");
		}
		if(data.getRequiredPublishURI() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredPublishURI");
		}
		// Ensure the entity exists and that the revision matches
		BusModelJpaSchemaDef existing = busmodel11SchemaDefRepository.findById(($implCommaIJavaOptAtomType$)(data.getPKey()))
			.orElseThrow(() -> new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey()));
		if (existing.getRequiredRevision() != data.getRequiredRevision()) {
			throw new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey());
		}
		// Apply superior data relationships of BusModelScope to existing object
		existing.setRequiredOwnerTenant(data.getRequiredTenantId());
		// Apply data columns of BusModelScope to existing object
		existing.setRequiredTenantId(data.getRequiredTenantId());
		// Apply superior data relationships of BusModelSchemaDef to existing object
		existing.setRequiredContainerMinorVersion(data.getRequiredMinorVersionId());
		existing.setRequiredOwnerCTenant(data.getRequiredCTenantId());
		// Apply data columns of BusModelSchemaDef to existing object
		existing.setRequiredCTenantId(data.getRequiredCTenantId());
		existing.setRequiredMinorVersionId(data.getRequiredMinorVersionId());
		existing.setRequiredName(data.getRequiredName());
		existing.setOptionalDbName(data.getOptionalDbName());
		existing.setOptionalShortName(data.getOptionalShortName());
		existing.setOptionalLabel(data.getOptionalLabel());
		existing.setOptionalShortDescription(data.getOptionalShortDescription());
		existing.setOptionalDescription(data.getOptionalDescription());
		existing.setRequiredCopyrightPeriod(data.getRequiredCopyrightPeriod());
		existing.setRequiredCopyrightHolder(data.getRequiredCopyrightHolder());
		existing.setRequiredAuthorEMail(data.getRequiredAuthorEMail());
		existing.setRequiredProjectURL(data.getRequiredProjectURL());
		existing.setRequiredPublishURI(data.getRequiredPublishURI());
		// Update the audit columns
		data.setUpdatedAt(LocalDateTime.now());
		// Save the changes we've made
		return busmodel11SchemaDefRepository.save(existing);
	}

	/**
	 *	Argument-cored find database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredId
	 *
	 *		@return The retrieved entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaSchemaDef find(@Param("id") ICFKeyHash256 requiredId) {
		return( busmodel11SchemaDefRepository.get(requiredId));
	}

	/**
	 *	Retrieve all entities from the repository
	 *
	 *		@return The list of retrieved entities, which may be empty
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaSchemaDef> findAll() {
		return( busmodel11SchemaDefRepository.findAll() );
	}

	// BusModelScope specified index finders

	/**
	 *	Find zero or more entities into a List using the columns of the IBusModelScopeByTenantIdxKey as arguments.
	 *
	 *		@param requiredTenantId
	 *
	 *		@return List&lt;BusModelJpaSchemaDef&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaSchemaDef> findByTenantIdx(@Param("tenantId") ICFKeyHash256 requiredTenantId) {
		return( busmodel11SchemaDefRepository.findByTenantIdx(requiredTenantId));
	}

	/**
	 *	IBusModelScopeByTenantIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IBusModelScopeByTenantIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaSchemaDef> findByTenantIdx(IBusModelScopeByTenantIdxKey key) {
		return( busmodel11SchemaDefRepository.findByTenantIdx(key.getRequiredTenantId()));
	}

	// BusModelSchemaDef specified index finders

	/**
	 *	Find zero or more entities into a List using the columns of the IBusModelSchemaDefByCTenantIdxKey as arguments.
	 *
	 *		@param requiredCTenantId
	 *
	 *		@return List&lt;BusModelJpaSchemaDef&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaSchemaDef> findByCTenantIdx(@Param("cTenantId") ICFKeyHash256 requiredCTenantId) {
		return( busmodel11SchemaDefRepository.findByCTenantIdx(requiredCTenantId));
	}

	/**
	 *	IBusModelSchemaDefByCTenantIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IBusModelSchemaDefByCTenantIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaSchemaDef> findByCTenantIdx(IBusModelSchemaDefByCTenantIdxKey key) {
		return( busmodel11SchemaDefRepository.findByCTenantIdx(key.getRequiredCTenantId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IBusModelSchemaDefByMinorVersionIdxKey as arguments.
	 *
	 *		@param requiredMinorVersionId
	 *
	 *		@return List&lt;BusModelJpaSchemaDef&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaSchemaDef> findByMinorVersionIdx(@Param("minorVersionId") ICFKeyHash256 requiredMinorVersionId) {
		return( busmodel11SchemaDefRepository.findByMinorVersionIdx(requiredMinorVersionId));
	}

	/**
	 *	IBusModelSchemaDefByMinorVersionIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IBusModelSchemaDefByMinorVersionIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaSchemaDef> findByMinorVersionIdx(IBusModelSchemaDefByMinorVersionIdxKey key) {
		return( busmodel11SchemaDefRepository.findByMinorVersionIdx(key.getRequiredMinorVersionId()));
	}

	/**
	 *	Find an entity using the columns of the IBusModelSchemaDefByUNameIdxKey as arguments.
	 *
	 *		@param requiredMinorVersionId
	 *		@param requiredName
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaSchemaDef findByUNameIdx(@Param("minorVersionId") ICFKeyHash256 requiredMinorVersionId,
		@Param("name") String requiredName) {
		return( busmodel11SchemaDefRepository.findByUNameIdx(requiredMinorVersionId,
			requiredName));
	}

	/**
	 *	IBusModelSchemaDefByUNameIdxKey entity finder convenience method for object-cored access.
	 *
	 *		@param key The IBusModelSchemaDefByUNameIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaSchemaDef findByUNameIdx(IBusModelSchemaDefByUNameIdxKey key) {
		return( busmodel11SchemaDefRepository.findByUNameIdx(key.getRequiredMinorVersionId(), key.getRequiredName()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IBusModelSchemaDefByAuthEMailIdxKey as arguments.
	 *
	 *		@param requiredCTenantId
	 *		@param requiredAuthorEMail
	 *
	 *		@return List&lt;BusModelJpaSchemaDef&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaSchemaDef> findByAuthEMailIdx(@Param("cTenantId") ICFKeyHash256 requiredCTenantId,
		@Param("authorEMail") String requiredAuthorEMail) {
		return( busmodel11SchemaDefRepository.findByAuthEMailIdx(requiredCTenantId,
			requiredAuthorEMail));
	}

	/**
	 *	IBusModelSchemaDefByAuthEMailIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IBusModelSchemaDefByAuthEMailIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaSchemaDef> findByAuthEMailIdx(IBusModelSchemaDefByAuthEMailIdxKey key) {
		return( busmodel11SchemaDefRepository.findByAuthEMailIdx(key.getRequiredCTenantId(), key.getRequiredAuthorEMail()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IBusModelSchemaDefByProjectURLIdxKey as arguments.
	 *
	 *		@param requiredCTenantId
	 *		@param requiredProjectURL
	 *
	 *		@return List&lt;BusModelJpaSchemaDef&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaSchemaDef> findByProjectURLIdx(@Param("cTenantId") ICFKeyHash256 requiredCTenantId,
		@Param("projectURL") String requiredProjectURL) {
		return( busmodel11SchemaDefRepository.findByProjectURLIdx(requiredCTenantId,
			requiredProjectURL));
	}

	/**
	 *	IBusModelSchemaDefByProjectURLIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IBusModelSchemaDefByProjectURLIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaSchemaDef> findByProjectURLIdx(IBusModelSchemaDefByProjectURLIdxKey key) {
		return( busmodel11SchemaDefRepository.findByProjectURLIdx(key.getRequiredCTenantId(), key.getRequiredProjectURL()));
	}

	/**
	 *	Find an entity using the columns of the IBusModelSchemaDefByPubURIIdxKey as arguments.
	 *
	 *		@param requiredCTenantId
	 *		@param requiredPublishURI
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaSchemaDef findByPubURIIdx(@Param("cTenantId") ICFKeyHash256 requiredCTenantId,
		@Param("publishURI") String requiredPublishURI) {
		return( busmodel11SchemaDefRepository.findByPubURIIdx(requiredCTenantId,
			requiredPublishURI));
	}

	/**
	 *	IBusModelSchemaDefByPubURIIdxKey entity finder convenience method for object-cored access.
	 *
	 *		@param key The IBusModelSchemaDefByPubURIIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaSchemaDef findByPubURIIdx(IBusModelSchemaDefByPubURIIdxKey key) {
		return( busmodel11SchemaDefRepository.findByPubURIIdx(key.getRequiredCTenantId(), key.getRequiredPublishURI()));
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
	public BusModelJpaSchemaDef lockByIdIdx(@Param("id") ICFKeyHash256 requiredId) {
		return( busmodel11SchemaDefRepository.lockByIdIdx(requiredId));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaSchemaDef> lockByTenantIdx(@Param("tenantId") ICFKeyHash256 requiredTenantId) {
		return( busmodel11SchemaDefRepository.lockByTenantIdx(requiredTenantId));
	}

	/**
	 *	IBusModelScopeByTenantIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaSchemaDef> lockByTenantIdx(IBusModelScopeByTenantIdxKey key) {
		return( busmodel11SchemaDefRepository.lockByTenantIdx(key.getRequiredTenantId()));
	}

	// BusModelSchemaDef specified lock-by-index methods

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredCTenantId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaSchemaDef> lockByCTenantIdx(@Param("cTenantId") ICFKeyHash256 requiredCTenantId) {
		return( busmodel11SchemaDefRepository.lockByCTenantIdx(requiredCTenantId));
	}

	/**
	 *	IBusModelSchemaDefByCTenantIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaSchemaDef> lockByCTenantIdx(IBusModelSchemaDefByCTenantIdxKey key) {
		return( busmodel11SchemaDefRepository.lockByCTenantIdx(key.getRequiredCTenantId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredMinorVersionId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaSchemaDef> lockByMinorVersionIdx(@Param("minorVersionId") ICFKeyHash256 requiredMinorVersionId) {
		return( busmodel11SchemaDefRepository.lockByMinorVersionIdx(requiredMinorVersionId));
	}

	/**
	 *	IBusModelSchemaDefByMinorVersionIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaSchemaDef> lockByMinorVersionIdx(IBusModelSchemaDefByMinorVersionIdxKey key) {
		return( busmodel11SchemaDefRepository.lockByMinorVersionIdx(key.getRequiredMinorVersionId()));
	}

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredMinorVersionId
	 *		@param requiredName
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaSchemaDef lockByUNameIdx(@Param("minorVersionId") ICFKeyHash256 requiredMinorVersionId,
		@Param("name") String requiredName) {
		return( busmodel11SchemaDefRepository.lockByUNameIdx(requiredMinorVersionId,
			requiredName));
	}

	/**
	 *	IBusModelSchemaDefByUNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaSchemaDef lockByUNameIdx(IBusModelSchemaDefByUNameIdxKey key) {
		return( busmodel11SchemaDefRepository.lockByUNameIdx(key.getRequiredMinorVersionId(), key.getRequiredName()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredCTenantId
	 *		@param requiredAuthorEMail
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaSchemaDef> lockByAuthEMailIdx(@Param("cTenantId") ICFKeyHash256 requiredCTenantId,
		@Param("authorEMail") String requiredAuthorEMail) {
		return( busmodel11SchemaDefRepository.lockByAuthEMailIdx(requiredCTenantId,
			requiredAuthorEMail));
	}

	/**
	 *	IBusModelSchemaDefByAuthEMailIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaSchemaDef> lockByAuthEMailIdx(IBusModelSchemaDefByAuthEMailIdxKey key) {
		return( busmodel11SchemaDefRepository.lockByAuthEMailIdx(key.getRequiredCTenantId(), key.getRequiredAuthorEMail()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredCTenantId
	 *		@param requiredProjectURL
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaSchemaDef> lockByProjectURLIdx(@Param("cTenantId") ICFKeyHash256 requiredCTenantId,
		@Param("projectURL") String requiredProjectURL) {
		return( busmodel11SchemaDefRepository.lockByProjectURLIdx(requiredCTenantId,
			requiredProjectURL));
	}

	/**
	 *	IBusModelSchemaDefByProjectURLIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaSchemaDef> lockByProjectURLIdx(IBusModelSchemaDefByProjectURLIdxKey key) {
		return( busmodel11SchemaDefRepository.lockByProjectURLIdx(key.getRequiredCTenantId(), key.getRequiredProjectURL()));
	}

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredCTenantId
	 *		@param requiredPublishURI
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaSchemaDef lockByPubURIIdx(@Param("cTenantId") ICFKeyHash256 requiredCTenantId,
		@Param("publishURI") String requiredPublishURI) {
		return( busmodel11SchemaDefRepository.lockByPubURIIdx(requiredCTenantId,
			requiredPublishURI));
	}

	/**
	 *	IBusModelSchemaDefByPubURIIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaSchemaDef lockByPubURIIdx(IBusModelSchemaDefByPubURIIdxKey key) {
		return( busmodel11SchemaDefRepository.lockByPubURIIdx(key.getRequiredCTenantId(), key.getRequiredPublishURI()));
	}

	// BusModelScope specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByIdIdx(@Param("id") ICFKeyHash256 requiredId) {
		busmodel11SchemaDefRepository.deleteByIdIdx(requiredId);
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByTenantIdx(@Param("tenantId") ICFKeyHash256 requiredTenantId) {
		busmodel11SchemaDefRepository.deleteByTenantIdx(requiredTenantId);
	}

	/**
	 *	IBusModelScopeByTenantIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IBusModelScopeByTenantIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByTenantIdx(IBusModelScopeByTenantIdxKey key) {
		busmodel11SchemaDefRepository.deleteByTenantIdx(key.getRequiredTenantId());
	}

	// BusModelSchemaDef specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredCTenantId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByCTenantIdx(@Param("cTenantId") ICFKeyHash256 requiredCTenantId) {
		busmodel11SchemaDefRepository.deleteByCTenantIdx(requiredCTenantId);
	}

	/**
	 *	IBusModelSchemaDefByCTenantIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IBusModelSchemaDefByCTenantIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByCTenantIdx(IBusModelSchemaDefByCTenantIdxKey key) {
		busmodel11SchemaDefRepository.deleteByCTenantIdx(key.getRequiredCTenantId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredMinorVersionId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByMinorVersionIdx(@Param("minorVersionId") ICFKeyHash256 requiredMinorVersionId) {
		busmodel11SchemaDefRepository.deleteByMinorVersionIdx(requiredMinorVersionId);
	}

	/**
	 *	IBusModelSchemaDefByMinorVersionIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IBusModelSchemaDefByMinorVersionIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByMinorVersionIdx(IBusModelSchemaDefByMinorVersionIdxKey key) {
		busmodel11SchemaDefRepository.deleteByMinorVersionIdx(key.getRequiredMinorVersionId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredMinorVersionId
	 *		@param requiredName
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByUNameIdx(@Param("minorVersionId") ICFKeyHash256 requiredMinorVersionId,
		@Param("name") String requiredName) {
		busmodel11SchemaDefRepository.deleteByUNameIdx(requiredMinorVersionId,
			requiredName);
	}

	/**
	 *	IBusModelSchemaDefByUNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IBusModelSchemaDefByUNameIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByUNameIdx(IBusModelSchemaDefByUNameIdxKey key) {
		busmodel11SchemaDefRepository.deleteByUNameIdx(key.getRequiredMinorVersionId(), key.getRequiredName());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredCTenantId
	 *		@param requiredAuthorEMail
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByAuthEMailIdx(@Param("cTenantId") ICFKeyHash256 requiredCTenantId,
		@Param("authorEMail") String requiredAuthorEMail) {
		busmodel11SchemaDefRepository.deleteByAuthEMailIdx(requiredCTenantId,
			requiredAuthorEMail);
	}

	/**
	 *	IBusModelSchemaDefByAuthEMailIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IBusModelSchemaDefByAuthEMailIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByAuthEMailIdx(IBusModelSchemaDefByAuthEMailIdxKey key) {
		busmodel11SchemaDefRepository.deleteByAuthEMailIdx(key.getRequiredCTenantId(), key.getRequiredAuthorEMail());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredCTenantId
	 *		@param requiredProjectURL
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByProjectURLIdx(@Param("cTenantId") ICFKeyHash256 requiredCTenantId,
		@Param("projectURL") String requiredProjectURL) {
		busmodel11SchemaDefRepository.deleteByProjectURLIdx(requiredCTenantId,
			requiredProjectURL);
	}

	/**
	 *	IBusModelSchemaDefByProjectURLIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IBusModelSchemaDefByProjectURLIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByProjectURLIdx(IBusModelSchemaDefByProjectURLIdxKey key) {
		busmodel11SchemaDefRepository.deleteByProjectURLIdx(key.getRequiredCTenantId(), key.getRequiredProjectURL());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredCTenantId
	 *		@param requiredPublishURI
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByPubURIIdx(@Param("cTenantId") ICFKeyHash256 requiredCTenantId,
		@Param("publishURI") String requiredPublishURI) {
		busmodel11SchemaDefRepository.deleteByPubURIIdx(requiredCTenantId,
			requiredPublishURI);
	}

	/**
	 *	IBusModelSchemaDefByPubURIIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IBusModelSchemaDefByPubURIIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByPubURIIdx(IBusModelSchemaDefByPubURIIdxKey key) {
		busmodel11SchemaDefRepository.deleteByPubURIIdx(key.getRequiredCTenantId(), key.getRequiredPublishURI());
	}

}
