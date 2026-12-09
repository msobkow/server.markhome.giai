// Description: Java 25 Spring JPA Service for IndexCol

/*
 *	server.markhome.giai.BusModel
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	server.markhome.giai.busmodel - Guided Intelligence Architecture Implementation v1.1.42 BusModel - Business Model
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *	
 *	Licensed under the GNU General Public License, Version 3.0 or later with classpath exception, or under a Commercial License
 *	purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal
 *	requirements for your product and tool development plans, arrange payment using Canadian legal currency transfer facilities,
 *	and receive your customized Commercial License granting permission to extend and enhance the GNU GPL 3.0 or later licensed
 *	code base that comprises the Guided Intelligence Business Model definition and implementation.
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
import server.markhome.giai.v1_1.fractal.gikb.*;
import server.markhome.giai.v1_1.busmodel.busmodel.*;

/**
 *	Service for the BusModelIndexCol entities defined in server.markhome.giai.v1_1.busmodel.busmodel.jpa
 *	using the BusModelIndexColRepository to access them.
 */
@Service("busmodel11JpaIndexColService")
public class BusModelJpaIndexColService {

	@Autowired
	@Qualifier("busmodel11EntityManagerFactory")
	private LocalContainerEntityManagerFactoryBean busmodel11EntityManagerFactory;

	@Autowired
	private BusModelJpaIndexColRepository busmodel11IndexColRepository;

	/**
	 *	Create an entity, generating any database keys required along the way.
	 *
	 *		@param	data	The entity to be instantiated; must be a specific instance of BusModelJpaIndexCol, not a subclass.
	 *
	 *		@return The updated/created entity.
	 */
	@Transactional(propagation = Propagation.REQUIRED,rollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaIndexCol create(BusModelJpaIndexCol data) {
		final String S_ProcName = "create";
		if (data == null) {
			return( null );
		}
		ICFKeyHash384 originalRequiredId = data.getRequiredId();
		boolean generatedRequiredId = false;
		if (data.getRequiredContainerIndex() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Container",
				"Container",
				"data.requiredContainerIndex",
				"data.requiredContainerIndex",
				"Index",
				"Index",
				null);
		}
		if (data.getRequiredLookupColumn() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Lookup",
				"Lookup",
				"data.requiredLookupColumn",
				"data.requiredLookupColumn",
				"Value",
				"Value",
				null);
		}
		if(data.getRequiredIndexId() == null || data.getRequiredIndexId().isNull()) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredIndexId");
		}
		if(data.getRequiredName() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredName");
		}
		if(data.getRequiredColumnId() == null || data.getRequiredColumnId().isNull()) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredColumnId");
		}
		try {
			if(data.getPKey() != null && !data.getPKey().isNull() && busmodel11IndexColRepository.existsById(($implCommaIJavaOptAtomType$)data.getPKey())) {
				return( (BusModelJpaIndexCol)(busmodel11IndexColRepository.findById(($implCommaIJavaOptAtomType$)(data.getPKey())).get()));
			}
			if (data.getRequiredRevision() <= 0) {
				data.setRequiredRevision(1);
			}
			if (data.getRequiredId() == null || data.getRequiredId().isNull()) {
				data.setRequiredId(new CFDbKeyHash384(0));
				generatedRequiredId = true;
			}
			LocalDateTime now = LocalDateTime.now();
			data.setCreatedAt(now);
			data.setUpdatedAt(now);
			return busmodel11IndexColRepository.save(data);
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
	public BusModelJpaIndexCol update(BusModelJpaIndexCol data) {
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
		if (data.getRequiredContainerIndex() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Container",
				"Container",
				"data.requiredContainerIndex",
				"data.requiredContainerIndex",
				"Index",
				"Index",
				null);
		}
		if (data.getRequiredLookupColumn() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Lookup",
				"Lookup",
				"data.requiredLookupColumn",
				"data.requiredLookupColumn",
				"Value",
				"Value",
				null);
		}
		if(data.getRequiredIndexId() == null || data.getRequiredIndexId().isNull()) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredIndexId");
		}
		if(data.getRequiredName() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredName");
		}
		if(data.getRequiredColumnId() == null || data.getRequiredColumnId().isNull()) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredColumnId");
		}
		// Ensure the entity exists and that the revision matches
		BusModelJpaIndexCol existing = busmodel11IndexColRepository.findById(($implCommaIJavaOptAtomType$)(data.getPKey()))
			.orElseThrow(() -> new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey()));
		if (existing.getRequiredRevision() != data.getRequiredRevision()) {
			throw new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey());
		}
		// Apply superior data relationships of BusModelIndexCol to existing object
		existing.setRequiredContainerIndex(data.getRequiredContainerIndex());
		existing.setOptionalLookupDefSchema(data.getOptionalLookupDefSchema());
		existing.setOptionalLookupPrev(data.getOptionalLookupPrev());
		existing.setOptionalLookupNext(data.getOptionalLookupNext());
		existing.setRequiredLookupColumn(data.getRequiredLookupColumn());
		// Apply data columns of BusModelIndexCol to existing object
		existing.setRequiredIndexId(data.getRequiredIndexId());
		existing.setOptionalDefSchemaId(data.getOptionalDefSchemaId());
		existing.setRequiredName(data.getRequiredName());
		existing.setOptionalShortName(data.getOptionalShortName());
		existing.setOptionalLabel(data.getOptionalLabel());
		existing.setOptionalShortDescription(data.getOptionalShortDescription());
		existing.setOptionalDescription(data.getOptionalDescription());
		existing.setRequiredColumnId(data.getRequiredColumnId());
		existing.setRequiredIsAscending(data.getRequiredIsAscending());
		existing.setOptionalPrevId(data.getOptionalPrevId());
		existing.setOptionalNextId(data.getOptionalNextId());
		// Update the audit columns
		data.setUpdatedAt(LocalDateTime.now());
		// Save the changes we've made
		return busmodel11IndexColRepository.save(existing);
	}

	/**
	 *	Argument-cored find database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredId
	 *
	 *		@return The retrieved entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaIndexCol find(@Param("id") ICFKeyHash384 requiredId) {
		return( busmodel11IndexColRepository.get(requiredId));
	}

	/**
	 *	Retrieve all entities from the repository
	 *
	 *		@return The list of retrieved entities, which may be empty
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaIndexCol> findAll() {
		return( busmodel11IndexColRepository.findAll() );
	}

	// BusModelIndexCol specified index finders

	/**
	 *	Find an entity using the columns of the IBusModelIndexColByUNameIdxKey as arguments.
	 *
	 *		@param requiredIndexId
	 *		@param requiredName
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaIndexCol findByUNameIdx(@Param("indexId") ICFKeyHash384 requiredIndexId,
		@Param("name") String requiredName) {
		return( busmodel11IndexColRepository.findByUNameIdx(requiredIndexId,
			requiredName));
	}

	/**
	 *	IBusModelIndexColByUNameIdxKey entity finder convenience method for object-cored access.
	 *
	 *		@param key The IBusModelIndexColByUNameIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaIndexCol findByUNameIdx(IBusModelIndexColByUNameIdxKey key) {
		return( busmodel11IndexColRepository.findByUNameIdx(key.getRequiredIndexId(), key.getRequiredName()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IBusModelIndexColByIndexIdxKey as arguments.
	 *
	 *		@param requiredIndexId
	 *
	 *		@return List&lt;BusModelJpaIndexCol&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaIndexCol> findByIndexIdx(@Param("indexId") ICFKeyHash384 requiredIndexId) {
		return( busmodel11IndexColRepository.findByIndexIdx(requiredIndexId));
	}

	/**
	 *	IBusModelIndexColByIndexIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IBusModelIndexColByIndexIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaIndexCol> findByIndexIdx(IBusModelIndexColByIndexIdxKey key) {
		return( busmodel11IndexColRepository.findByIndexIdx(key.getRequiredIndexId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IBusModelIndexColByDefSchemaIdxKey as arguments.
	 *
	 *		@param optionalDefSchemaId
	 *
	 *		@return List&lt;BusModelJpaIndexCol&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaIndexCol> findByDefSchemaIdx(@Param("defSchemaId") ICFKeyHash384 optionalDefSchemaId) {
		return( busmodel11IndexColRepository.findByDefSchemaIdx(optionalDefSchemaId));
	}

	/**
	 *	IBusModelIndexColByDefSchemaIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IBusModelIndexColByDefSchemaIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaIndexCol> findByDefSchemaIdx(IBusModelIndexColByDefSchemaIdxKey key) {
		return( busmodel11IndexColRepository.findByDefSchemaIdx(key.getOptionalDefSchemaId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IBusModelIndexColByColIdxKey as arguments.
	 *
	 *		@param requiredColumnId
	 *
	 *		@return List&lt;BusModelJpaIndexCol&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaIndexCol> findByColIdx(@Param("columnId") ICFKeyHash384 requiredColumnId) {
		return( busmodel11IndexColRepository.findByColIdx(requiredColumnId));
	}

	/**
	 *	IBusModelIndexColByColIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IBusModelIndexColByColIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaIndexCol> findByColIdx(IBusModelIndexColByColIdxKey key) {
		return( busmodel11IndexColRepository.findByColIdx(key.getRequiredColumnId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IBusModelIndexColByPrevIdxKey as arguments.
	 *
	 *		@param optionalPrevId
	 *
	 *		@return List&lt;BusModelJpaIndexCol&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaIndexCol> findByPrevIdx(@Param("prevId") ICFKeyHash384 optionalPrevId) {
		return( busmodel11IndexColRepository.findByPrevIdx(optionalPrevId));
	}

	/**
	 *	IBusModelIndexColByPrevIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IBusModelIndexColByPrevIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaIndexCol> findByPrevIdx(IBusModelIndexColByPrevIdxKey key) {
		return( busmodel11IndexColRepository.findByPrevIdx(key.getOptionalPrevId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IBusModelIndexColByNextIdxKey as arguments.
	 *
	 *		@param optionalNextId
	 *
	 *		@return List&lt;BusModelJpaIndexCol&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaIndexCol> findByNextIdx(@Param("nextId") ICFKeyHash384 optionalNextId) {
		return( busmodel11IndexColRepository.findByNextIdx(optionalNextId));
	}

	/**
	 *	IBusModelIndexColByNextIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IBusModelIndexColByNextIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaIndexCol> findByNextIdx(IBusModelIndexColByNextIdxKey key) {
		return( busmodel11IndexColRepository.findByNextIdx(key.getOptionalNextId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IBusModelIndexColByIdxPrevIdxKey as arguments.
	 *
	 *		@param requiredIndexId
	 *		@param optionalPrevId
	 *
	 *		@return List&lt;BusModelJpaIndexCol&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaIndexCol> findByIdxPrevIdx(@Param("indexId") ICFKeyHash384 requiredIndexId,
		@Param("prevId") ICFKeyHash384 optionalPrevId) {
		return( busmodel11IndexColRepository.findByIdxPrevIdx(requiredIndexId,
			optionalPrevId));
	}

	/**
	 *	IBusModelIndexColByIdxPrevIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IBusModelIndexColByIdxPrevIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaIndexCol> findByIdxPrevIdx(IBusModelIndexColByIdxPrevIdxKey key) {
		return( busmodel11IndexColRepository.findByIdxPrevIdx(key.getRequiredIndexId(), key.getOptionalPrevId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IBusModelIndexColByIdxNextIdxKey as arguments.
	 *
	 *		@param requiredIndexId
	 *		@param optionalNextId
	 *
	 *		@return List&lt;BusModelJpaIndexCol&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaIndexCol> findByIdxNextIdx(@Param("indexId") ICFKeyHash384 requiredIndexId,
		@Param("nextId") ICFKeyHash384 optionalNextId) {
		return( busmodel11IndexColRepository.findByIdxNextIdx(requiredIndexId,
			optionalNextId));
	}

	/**
	 *	IBusModelIndexColByIdxNextIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IBusModelIndexColByIdxNextIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaIndexCol> findByIdxNextIdx(IBusModelIndexColByIdxNextIdxKey key) {
		return( busmodel11IndexColRepository.findByIdxNextIdx(key.getRequiredIndexId(), key.getOptionalNextId()));
	}

	// BusModelIndexCol specified lock-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaIndexCol lockByIdIdx(@Param("id") ICFKeyHash384 requiredId) {
		return( busmodel11IndexColRepository.lockByIdIdx(requiredId));
	}

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredIndexId
	 *		@param requiredName
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaIndexCol lockByUNameIdx(@Param("indexId") ICFKeyHash384 requiredIndexId,
		@Param("name") String requiredName) {
		return( busmodel11IndexColRepository.lockByUNameIdx(requiredIndexId,
			requiredName));
	}

	/**
	 *	IBusModelIndexColByUNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaIndexCol lockByUNameIdx(IBusModelIndexColByUNameIdxKey key) {
		return( busmodel11IndexColRepository.lockByUNameIdx(key.getRequiredIndexId(), key.getRequiredName()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredIndexId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaIndexCol> lockByIndexIdx(@Param("indexId") ICFKeyHash384 requiredIndexId) {
		return( busmodel11IndexColRepository.lockByIndexIdx(requiredIndexId));
	}

	/**
	 *	IBusModelIndexColByIndexIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaIndexCol> lockByIndexIdx(IBusModelIndexColByIndexIdxKey key) {
		return( busmodel11IndexColRepository.lockByIndexIdx(key.getRequiredIndexId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalDefSchemaId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaIndexCol> lockByDefSchemaIdx(@Param("defSchemaId") ICFKeyHash384 optionalDefSchemaId) {
		return( busmodel11IndexColRepository.lockByDefSchemaIdx(optionalDefSchemaId));
	}

	/**
	 *	IBusModelIndexColByDefSchemaIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaIndexCol> lockByDefSchemaIdx(IBusModelIndexColByDefSchemaIdxKey key) {
		return( busmodel11IndexColRepository.lockByDefSchemaIdx(key.getOptionalDefSchemaId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredColumnId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaIndexCol> lockByColIdx(@Param("columnId") ICFKeyHash384 requiredColumnId) {
		return( busmodel11IndexColRepository.lockByColIdx(requiredColumnId));
	}

	/**
	 *	IBusModelIndexColByColIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaIndexCol> lockByColIdx(IBusModelIndexColByColIdxKey key) {
		return( busmodel11IndexColRepository.lockByColIdx(key.getRequiredColumnId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalPrevId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaIndexCol> lockByPrevIdx(@Param("prevId") ICFKeyHash384 optionalPrevId) {
		return( busmodel11IndexColRepository.lockByPrevIdx(optionalPrevId));
	}

	/**
	 *	IBusModelIndexColByPrevIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaIndexCol> lockByPrevIdx(IBusModelIndexColByPrevIdxKey key) {
		return( busmodel11IndexColRepository.lockByPrevIdx(key.getOptionalPrevId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalNextId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaIndexCol> lockByNextIdx(@Param("nextId") ICFKeyHash384 optionalNextId) {
		return( busmodel11IndexColRepository.lockByNextIdx(optionalNextId));
	}

	/**
	 *	IBusModelIndexColByNextIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaIndexCol> lockByNextIdx(IBusModelIndexColByNextIdxKey key) {
		return( busmodel11IndexColRepository.lockByNextIdx(key.getOptionalNextId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredIndexId
	 *		@param optionalPrevId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaIndexCol> lockByIdxPrevIdx(@Param("indexId") ICFKeyHash384 requiredIndexId,
		@Param("prevId") ICFKeyHash384 optionalPrevId) {
		return( busmodel11IndexColRepository.lockByIdxPrevIdx(requiredIndexId,
			optionalPrevId));
	}

	/**
	 *	IBusModelIndexColByIdxPrevIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaIndexCol> lockByIdxPrevIdx(IBusModelIndexColByIdxPrevIdxKey key) {
		return( busmodel11IndexColRepository.lockByIdxPrevIdx(key.getRequiredIndexId(), key.getOptionalPrevId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredIndexId
	 *		@param optionalNextId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaIndexCol> lockByIdxNextIdx(@Param("indexId") ICFKeyHash384 requiredIndexId,
		@Param("nextId") ICFKeyHash384 optionalNextId) {
		return( busmodel11IndexColRepository.lockByIdxNextIdx(requiredIndexId,
			optionalNextId));
	}

	/**
	 *	IBusModelIndexColByIdxNextIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaIndexCol> lockByIdxNextIdx(IBusModelIndexColByIdxNextIdxKey key) {
		return( busmodel11IndexColRepository.lockByIdxNextIdx(key.getRequiredIndexId(), key.getOptionalNextId()));
	}

	// BusModelIndexCol specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByIdIdx(@Param("id") ICFKeyHash384 requiredId) {
		busmodel11IndexColRepository.deleteByIdIdx(requiredId);
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredIndexId
	 *		@param requiredName
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByUNameIdx(@Param("indexId") ICFKeyHash384 requiredIndexId,
		@Param("name") String requiredName) {
		busmodel11IndexColRepository.deleteByUNameIdx(requiredIndexId,
			requiredName);
	}

	/**
	 *	IBusModelIndexColByUNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IBusModelIndexColByUNameIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByUNameIdx(IBusModelIndexColByUNameIdxKey key) {
		busmodel11IndexColRepository.deleteByUNameIdx(key.getRequiredIndexId(), key.getRequiredName());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredIndexId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByIndexIdx(@Param("indexId") ICFKeyHash384 requiredIndexId) {
		busmodel11IndexColRepository.deleteByIndexIdx(requiredIndexId);
	}

	/**
	 *	IBusModelIndexColByIndexIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IBusModelIndexColByIndexIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByIndexIdx(IBusModelIndexColByIndexIdxKey key) {
		busmodel11IndexColRepository.deleteByIndexIdx(key.getRequiredIndexId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalDefSchemaId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByDefSchemaIdx(@Param("defSchemaId") ICFKeyHash384 optionalDefSchemaId) {
		busmodel11IndexColRepository.deleteByDefSchemaIdx(optionalDefSchemaId);
	}

	/**
	 *	IBusModelIndexColByDefSchemaIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IBusModelIndexColByDefSchemaIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByDefSchemaIdx(IBusModelIndexColByDefSchemaIdxKey key) {
		busmodel11IndexColRepository.deleteByDefSchemaIdx(key.getOptionalDefSchemaId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredColumnId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByColIdx(@Param("columnId") ICFKeyHash384 requiredColumnId) {
		busmodel11IndexColRepository.deleteByColIdx(requiredColumnId);
	}

	/**
	 *	IBusModelIndexColByColIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IBusModelIndexColByColIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByColIdx(IBusModelIndexColByColIdxKey key) {
		busmodel11IndexColRepository.deleteByColIdx(key.getRequiredColumnId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalPrevId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByPrevIdx(@Param("prevId") ICFKeyHash384 optionalPrevId) {
		busmodel11IndexColRepository.deleteByPrevIdx(optionalPrevId);
	}

	/**
	 *	IBusModelIndexColByPrevIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IBusModelIndexColByPrevIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByPrevIdx(IBusModelIndexColByPrevIdxKey key) {
		busmodel11IndexColRepository.deleteByPrevIdx(key.getOptionalPrevId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalNextId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByNextIdx(@Param("nextId") ICFKeyHash384 optionalNextId) {
		busmodel11IndexColRepository.deleteByNextIdx(optionalNextId);
	}

	/**
	 *	IBusModelIndexColByNextIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IBusModelIndexColByNextIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByNextIdx(IBusModelIndexColByNextIdxKey key) {
		busmodel11IndexColRepository.deleteByNextIdx(key.getOptionalNextId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredIndexId
	 *		@param optionalPrevId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByIdxPrevIdx(@Param("indexId") ICFKeyHash384 requiredIndexId,
		@Param("prevId") ICFKeyHash384 optionalPrevId) {
		busmodel11IndexColRepository.deleteByIdxPrevIdx(requiredIndexId,
			optionalPrevId);
	}

	/**
	 *	IBusModelIndexColByIdxPrevIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IBusModelIndexColByIdxPrevIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByIdxPrevIdx(IBusModelIndexColByIdxPrevIdxKey key) {
		busmodel11IndexColRepository.deleteByIdxPrevIdx(key.getRequiredIndexId(), key.getOptionalPrevId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredIndexId
	 *		@param optionalNextId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByIdxNextIdx(@Param("indexId") ICFKeyHash384 requiredIndexId,
		@Param("nextId") ICFKeyHash384 optionalNextId) {
		busmodel11IndexColRepository.deleteByIdxNextIdx(requiredIndexId,
			optionalNextId);
	}

	/**
	 *	IBusModelIndexColByIdxNextIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IBusModelIndexColByIdxNextIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByIdxNextIdx(IBusModelIndexColByIdxNextIdxKey key) {
		busmodel11IndexColRepository.deleteByIdxNextIdx(key.getRequiredIndexId(), key.getOptionalNextId());
	}

}
