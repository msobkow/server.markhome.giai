// Description: Java 25 Spring JPA Service for RelationCol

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
 *	Service for the BusModelRelationCol entities defined in server.markhome.giai.v1_1.busmodel.busmodel.jpa
 *	using the BusModelRelationColRepository to access them.
 */
@Service("busmodel11JpaRelationColService")
public class BusModelJpaRelationColService {

	@Autowired
	@Qualifier("busmodel11EntityManagerFactory")
	private LocalContainerEntityManagerFactoryBean busmodel11EntityManagerFactory;

	@Autowired
	private BusModelJpaRelationColRepository busmodel11RelationColRepository;

	/**
	 *	Create an entity, generating any database keys required along the way.
	 *
	 *		@param	data	The entity to be instantiated; must be a specific instance of BusModelJpaRelationCol, not a subclass.
	 *
	 *		@return The updated/created entity.
	 */
	@Transactional(propagation = Propagation.REQUIRED,rollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaRelationCol create(BusModelJpaRelationCol data) {
		final String S_ProcName = "create";
		if (data == null) {
			return( null );
		}
		ICFKeyHash384 originalRequiredId = data.getRequiredId();
		boolean generatedRequiredId = false;
		if (data.getRequiredContainerRelation() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Container",
				"Container",
				"data.requiredContainerRelation",
				"data.requiredContainerRelation",
				"Relation",
				"Relation",
				null);
		}
		if (data.getRequiredLookupFromCol() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Lookup",
				"Lookup",
				"data.requiredLookupFromCol",
				"data.requiredLookupFromCol",
				"IndexCol",
				"IndexCol",
				null);
		}
		if (data.getRequiredLookupToCol() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Lookup",
				"Lookup",
				"data.requiredLookupToCol",
				"data.requiredLookupToCol",
				"IndexCol",
				"IndexCol",
				null);
		}
		if(data.getRequiredRelationId() == null || data.getRequiredRelationId().isNull()) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredRelationId");
		}
		if(data.getRequiredName() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredName");
		}
		if(data.getRequiredFromColId() == null || data.getRequiredFromColId().isNull()) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredFromColId");
		}
		if(data.getRequiredToColId() == null || data.getRequiredToColId().isNull()) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredToColId");
		}
		try {
			if(data.getPKey() != null && !data.getPKey().isNull() && busmodel11RelationColRepository.existsById(($implCommaIJavaOptAtomType$)data.getPKey())) {
				return( (BusModelJpaRelationCol)(busmodel11RelationColRepository.findById(($implCommaIJavaOptAtomType$)(data.getPKey())).get()));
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
			return busmodel11RelationColRepository.save(data);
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
	public BusModelJpaRelationCol update(BusModelJpaRelationCol data) {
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
		if (data.getRequiredContainerRelation() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Container",
				"Container",
				"data.requiredContainerRelation",
				"data.requiredContainerRelation",
				"Relation",
				"Relation",
				null);
		}
		if (data.getRequiredLookupFromCol() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Lookup",
				"Lookup",
				"data.requiredLookupFromCol",
				"data.requiredLookupFromCol",
				"IndexCol",
				"IndexCol",
				null);
		}
		if (data.getRequiredLookupToCol() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Lookup",
				"Lookup",
				"data.requiredLookupToCol",
				"data.requiredLookupToCol",
				"IndexCol",
				"IndexCol",
				null);
		}
		if(data.getRequiredRelationId() == null || data.getRequiredRelationId().isNull()) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredRelationId");
		}
		if(data.getRequiredName() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredName");
		}
		if(data.getRequiredFromColId() == null || data.getRequiredFromColId().isNull()) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredFromColId");
		}
		if(data.getRequiredToColId() == null || data.getRequiredToColId().isNull()) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredToColId");
		}
		// Ensure the entity exists and that the revision matches
		BusModelJpaRelationCol existing = busmodel11RelationColRepository.findById(($implCommaIJavaOptAtomType$)(data.getPKey()))
			.orElseThrow(() -> new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey()));
		if (existing.getRequiredRevision() != data.getRequiredRevision()) {
			throw new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey());
		}
		// Apply superior data relationships of BusModelRelationCol to existing object
		existing.setRequiredContainerRelation(data.getRequiredContainerRelation());
		existing.setOptionalLookupDefSchema(data.getOptionalLookupDefSchema());
		existing.setOptionalLookupPrev(data.getOptionalLookupPrev());
		existing.setOptionalLookupNext(data.getOptionalLookupNext());
		existing.setRequiredLookupFromCol(data.getRequiredLookupFromCol());
		existing.setRequiredLookupToCol(data.getRequiredLookupToCol());
		// Apply data columns of BusModelRelationCol to existing object
		existing.setRequiredRelationId(data.getRequiredRelationId());
		existing.setOptionalDefSchemaId(data.getOptionalDefSchemaId());
		existing.setRequiredName(data.getRequiredName());
		existing.setOptionalShortName(data.getOptionalShortName());
		existing.setOptionalLabel(data.getOptionalLabel());
		existing.setOptionalShortDescription(data.getOptionalShortDescription());
		existing.setOptionalDescription(data.getOptionalDescription());
		existing.setRequiredFromColId(data.getRequiredFromColId());
		existing.setRequiredToColId(data.getRequiredToColId());
		existing.setOptionalPrevId(data.getOptionalPrevId());
		existing.setOptionalNextId(data.getOptionalNextId());
		// Update the audit columns
		data.setUpdatedAt(LocalDateTime.now());
		// Save the changes we've made
		return busmodel11RelationColRepository.save(existing);
	}

	/**
	 *	Argument-cored find database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredId
	 *
	 *		@return The retrieved entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaRelationCol find(@Param("id") ICFKeyHash384 requiredId) {
		return( busmodel11RelationColRepository.get(requiredId));
	}

	/**
	 *	Retrieve all entities from the repository
	 *
	 *		@return The list of retrieved entities, which may be empty
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaRelationCol> findAll() {
		return( busmodel11RelationColRepository.findAll() );
	}

	// BusModelRelationCol specified index finders

	/**
	 *	Find an entity using the columns of the IBusModelRelationColByUNameIdxKey as arguments.
	 *
	 *		@param requiredRelationId
	 *		@param requiredName
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaRelationCol findByUNameIdx(@Param("relationId") ICFKeyHash384 requiredRelationId,
		@Param("name") String requiredName) {
		return( busmodel11RelationColRepository.findByUNameIdx(requiredRelationId,
			requiredName));
	}

	/**
	 *	IBusModelRelationColByUNameIdxKey entity finder convenience method for object-cored access.
	 *
	 *		@param key The IBusModelRelationColByUNameIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaRelationCol findByUNameIdx(IBusModelRelationColByUNameIdxKey key) {
		return( busmodel11RelationColRepository.findByUNameIdx(key.getRequiredRelationId(), key.getRequiredName()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IBusModelRelationColByRelationIdxKey as arguments.
	 *
	 *		@param requiredRelationId
	 *
	 *		@return List&lt;BusModelJpaRelationCol&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaRelationCol> findByRelationIdx(@Param("relationId") ICFKeyHash384 requiredRelationId) {
		return( busmodel11RelationColRepository.findByRelationIdx(requiredRelationId));
	}

	/**
	 *	IBusModelRelationColByRelationIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IBusModelRelationColByRelationIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaRelationCol> findByRelationIdx(IBusModelRelationColByRelationIdxKey key) {
		return( busmodel11RelationColRepository.findByRelationIdx(key.getRequiredRelationId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IBusModelRelationColByDefSchemaIdxKey as arguments.
	 *
	 *		@param optionalDefSchemaId
	 *
	 *		@return List&lt;BusModelJpaRelationCol&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaRelationCol> findByDefSchemaIdx(@Param("defSchemaId") ICFKeyHash384 optionalDefSchemaId) {
		return( busmodel11RelationColRepository.findByDefSchemaIdx(optionalDefSchemaId));
	}

	/**
	 *	IBusModelRelationColByDefSchemaIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IBusModelRelationColByDefSchemaIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaRelationCol> findByDefSchemaIdx(IBusModelRelationColByDefSchemaIdxKey key) {
		return( busmodel11RelationColRepository.findByDefSchemaIdx(key.getOptionalDefSchemaId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IBusModelRelationColByFromColIdxKey as arguments.
	 *
	 *		@param requiredFromColId
	 *
	 *		@return List&lt;BusModelJpaRelationCol&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaRelationCol> findByFromColIdx(@Param("fromColId") ICFKeyHash384 requiredFromColId) {
		return( busmodel11RelationColRepository.findByFromColIdx(requiredFromColId));
	}

	/**
	 *	IBusModelRelationColByFromColIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IBusModelRelationColByFromColIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaRelationCol> findByFromColIdx(IBusModelRelationColByFromColIdxKey key) {
		return( busmodel11RelationColRepository.findByFromColIdx(key.getRequiredFromColId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IBusModelRelationColByToColIdxKey as arguments.
	 *
	 *		@param requiredToColId
	 *
	 *		@return List&lt;BusModelJpaRelationCol&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaRelationCol> findByToColIdx(@Param("toColId") ICFKeyHash384 requiredToColId) {
		return( busmodel11RelationColRepository.findByToColIdx(requiredToColId));
	}

	/**
	 *	IBusModelRelationColByToColIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IBusModelRelationColByToColIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaRelationCol> findByToColIdx(IBusModelRelationColByToColIdxKey key) {
		return( busmodel11RelationColRepository.findByToColIdx(key.getRequiredToColId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IBusModelRelationColByPrevIdxKey as arguments.
	 *
	 *		@param optionalPrevId
	 *
	 *		@return List&lt;BusModelJpaRelationCol&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaRelationCol> findByPrevIdx(@Param("prevId") ICFKeyHash384 optionalPrevId) {
		return( busmodel11RelationColRepository.findByPrevIdx(optionalPrevId));
	}

	/**
	 *	IBusModelRelationColByPrevIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IBusModelRelationColByPrevIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaRelationCol> findByPrevIdx(IBusModelRelationColByPrevIdxKey key) {
		return( busmodel11RelationColRepository.findByPrevIdx(key.getOptionalPrevId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IBusModelRelationColByNextIdxKey as arguments.
	 *
	 *		@param optionalNextId
	 *
	 *		@return List&lt;BusModelJpaRelationCol&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaRelationCol> findByNextIdx(@Param("nextId") ICFKeyHash384 optionalNextId) {
		return( busmodel11RelationColRepository.findByNextIdx(optionalNextId));
	}

	/**
	 *	IBusModelRelationColByNextIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IBusModelRelationColByNextIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaRelationCol> findByNextIdx(IBusModelRelationColByNextIdxKey key) {
		return( busmodel11RelationColRepository.findByNextIdx(key.getOptionalNextId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IBusModelRelationColByRelPrevIdxKey as arguments.
	 *
	 *		@param requiredRelationId
	 *		@param optionalPrevId
	 *
	 *		@return List&lt;BusModelJpaRelationCol&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaRelationCol> findByRelPrevIdx(@Param("relationId") ICFKeyHash384 requiredRelationId,
		@Param("prevId") ICFKeyHash384 optionalPrevId) {
		return( busmodel11RelationColRepository.findByRelPrevIdx(requiredRelationId,
			optionalPrevId));
	}

	/**
	 *	IBusModelRelationColByRelPrevIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IBusModelRelationColByRelPrevIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaRelationCol> findByRelPrevIdx(IBusModelRelationColByRelPrevIdxKey key) {
		return( busmodel11RelationColRepository.findByRelPrevIdx(key.getRequiredRelationId(), key.getOptionalPrevId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IBusModelRelationColByRelNextIdxKey as arguments.
	 *
	 *		@param requiredRelationId
	 *		@param optionalNextId
	 *
	 *		@return List&lt;BusModelJpaRelationCol&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaRelationCol> findByRelNextIdx(@Param("relationId") ICFKeyHash384 requiredRelationId,
		@Param("nextId") ICFKeyHash384 optionalNextId) {
		return( busmodel11RelationColRepository.findByRelNextIdx(requiredRelationId,
			optionalNextId));
	}

	/**
	 *	IBusModelRelationColByRelNextIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IBusModelRelationColByRelNextIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaRelationCol> findByRelNextIdx(IBusModelRelationColByRelNextIdxKey key) {
		return( busmodel11RelationColRepository.findByRelNextIdx(key.getRequiredRelationId(), key.getOptionalNextId()));
	}

	// BusModelRelationCol specified lock-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaRelationCol lockByIdIdx(@Param("id") ICFKeyHash384 requiredId) {
		return( busmodel11RelationColRepository.lockByIdIdx(requiredId));
	}

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredRelationId
	 *		@param requiredName
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaRelationCol lockByUNameIdx(@Param("relationId") ICFKeyHash384 requiredRelationId,
		@Param("name") String requiredName) {
		return( busmodel11RelationColRepository.lockByUNameIdx(requiredRelationId,
			requiredName));
	}

	/**
	 *	IBusModelRelationColByUNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaRelationCol lockByUNameIdx(IBusModelRelationColByUNameIdxKey key) {
		return( busmodel11RelationColRepository.lockByUNameIdx(key.getRequiredRelationId(), key.getRequiredName()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredRelationId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaRelationCol> lockByRelationIdx(@Param("relationId") ICFKeyHash384 requiredRelationId) {
		return( busmodel11RelationColRepository.lockByRelationIdx(requiredRelationId));
	}

	/**
	 *	IBusModelRelationColByRelationIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaRelationCol> lockByRelationIdx(IBusModelRelationColByRelationIdxKey key) {
		return( busmodel11RelationColRepository.lockByRelationIdx(key.getRequiredRelationId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalDefSchemaId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaRelationCol> lockByDefSchemaIdx(@Param("defSchemaId") ICFKeyHash384 optionalDefSchemaId) {
		return( busmodel11RelationColRepository.lockByDefSchemaIdx(optionalDefSchemaId));
	}

	/**
	 *	IBusModelRelationColByDefSchemaIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaRelationCol> lockByDefSchemaIdx(IBusModelRelationColByDefSchemaIdxKey key) {
		return( busmodel11RelationColRepository.lockByDefSchemaIdx(key.getOptionalDefSchemaId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredFromColId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaRelationCol> lockByFromColIdx(@Param("fromColId") ICFKeyHash384 requiredFromColId) {
		return( busmodel11RelationColRepository.lockByFromColIdx(requiredFromColId));
	}

	/**
	 *	IBusModelRelationColByFromColIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaRelationCol> lockByFromColIdx(IBusModelRelationColByFromColIdxKey key) {
		return( busmodel11RelationColRepository.lockByFromColIdx(key.getRequiredFromColId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredToColId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaRelationCol> lockByToColIdx(@Param("toColId") ICFKeyHash384 requiredToColId) {
		return( busmodel11RelationColRepository.lockByToColIdx(requiredToColId));
	}

	/**
	 *	IBusModelRelationColByToColIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaRelationCol> lockByToColIdx(IBusModelRelationColByToColIdxKey key) {
		return( busmodel11RelationColRepository.lockByToColIdx(key.getRequiredToColId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalPrevId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaRelationCol> lockByPrevIdx(@Param("prevId") ICFKeyHash384 optionalPrevId) {
		return( busmodel11RelationColRepository.lockByPrevIdx(optionalPrevId));
	}

	/**
	 *	IBusModelRelationColByPrevIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaRelationCol> lockByPrevIdx(IBusModelRelationColByPrevIdxKey key) {
		return( busmodel11RelationColRepository.lockByPrevIdx(key.getOptionalPrevId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalNextId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaRelationCol> lockByNextIdx(@Param("nextId") ICFKeyHash384 optionalNextId) {
		return( busmodel11RelationColRepository.lockByNextIdx(optionalNextId));
	}

	/**
	 *	IBusModelRelationColByNextIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaRelationCol> lockByNextIdx(IBusModelRelationColByNextIdxKey key) {
		return( busmodel11RelationColRepository.lockByNextIdx(key.getOptionalNextId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredRelationId
	 *		@param optionalPrevId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaRelationCol> lockByRelPrevIdx(@Param("relationId") ICFKeyHash384 requiredRelationId,
		@Param("prevId") ICFKeyHash384 optionalPrevId) {
		return( busmodel11RelationColRepository.lockByRelPrevIdx(requiredRelationId,
			optionalPrevId));
	}

	/**
	 *	IBusModelRelationColByRelPrevIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaRelationCol> lockByRelPrevIdx(IBusModelRelationColByRelPrevIdxKey key) {
		return( busmodel11RelationColRepository.lockByRelPrevIdx(key.getRequiredRelationId(), key.getOptionalPrevId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredRelationId
	 *		@param optionalNextId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaRelationCol> lockByRelNextIdx(@Param("relationId") ICFKeyHash384 requiredRelationId,
		@Param("nextId") ICFKeyHash384 optionalNextId) {
		return( busmodel11RelationColRepository.lockByRelNextIdx(requiredRelationId,
			optionalNextId));
	}

	/**
	 *	IBusModelRelationColByRelNextIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaRelationCol> lockByRelNextIdx(IBusModelRelationColByRelNextIdxKey key) {
		return( busmodel11RelationColRepository.lockByRelNextIdx(key.getRequiredRelationId(), key.getOptionalNextId()));
	}

	// BusModelRelationCol specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByIdIdx(@Param("id") ICFKeyHash384 requiredId) {
		busmodel11RelationColRepository.deleteByIdIdx(requiredId);
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredRelationId
	 *		@param requiredName
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByUNameIdx(@Param("relationId") ICFKeyHash384 requiredRelationId,
		@Param("name") String requiredName) {
		busmodel11RelationColRepository.deleteByUNameIdx(requiredRelationId,
			requiredName);
	}

	/**
	 *	IBusModelRelationColByUNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IBusModelRelationColByUNameIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByUNameIdx(IBusModelRelationColByUNameIdxKey key) {
		busmodel11RelationColRepository.deleteByUNameIdx(key.getRequiredRelationId(), key.getRequiredName());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredRelationId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByRelationIdx(@Param("relationId") ICFKeyHash384 requiredRelationId) {
		busmodel11RelationColRepository.deleteByRelationIdx(requiredRelationId);
	}

	/**
	 *	IBusModelRelationColByRelationIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IBusModelRelationColByRelationIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByRelationIdx(IBusModelRelationColByRelationIdxKey key) {
		busmodel11RelationColRepository.deleteByRelationIdx(key.getRequiredRelationId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalDefSchemaId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByDefSchemaIdx(@Param("defSchemaId") ICFKeyHash384 optionalDefSchemaId) {
		busmodel11RelationColRepository.deleteByDefSchemaIdx(optionalDefSchemaId);
	}

	/**
	 *	IBusModelRelationColByDefSchemaIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IBusModelRelationColByDefSchemaIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByDefSchemaIdx(IBusModelRelationColByDefSchemaIdxKey key) {
		busmodel11RelationColRepository.deleteByDefSchemaIdx(key.getOptionalDefSchemaId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredFromColId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByFromColIdx(@Param("fromColId") ICFKeyHash384 requiredFromColId) {
		busmodel11RelationColRepository.deleteByFromColIdx(requiredFromColId);
	}

	/**
	 *	IBusModelRelationColByFromColIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IBusModelRelationColByFromColIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByFromColIdx(IBusModelRelationColByFromColIdxKey key) {
		busmodel11RelationColRepository.deleteByFromColIdx(key.getRequiredFromColId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredToColId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByToColIdx(@Param("toColId") ICFKeyHash384 requiredToColId) {
		busmodel11RelationColRepository.deleteByToColIdx(requiredToColId);
	}

	/**
	 *	IBusModelRelationColByToColIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IBusModelRelationColByToColIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByToColIdx(IBusModelRelationColByToColIdxKey key) {
		busmodel11RelationColRepository.deleteByToColIdx(key.getRequiredToColId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalPrevId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByPrevIdx(@Param("prevId") ICFKeyHash384 optionalPrevId) {
		busmodel11RelationColRepository.deleteByPrevIdx(optionalPrevId);
	}

	/**
	 *	IBusModelRelationColByPrevIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IBusModelRelationColByPrevIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByPrevIdx(IBusModelRelationColByPrevIdxKey key) {
		busmodel11RelationColRepository.deleteByPrevIdx(key.getOptionalPrevId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalNextId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByNextIdx(@Param("nextId") ICFKeyHash384 optionalNextId) {
		busmodel11RelationColRepository.deleteByNextIdx(optionalNextId);
	}

	/**
	 *	IBusModelRelationColByNextIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IBusModelRelationColByNextIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByNextIdx(IBusModelRelationColByNextIdxKey key) {
		busmodel11RelationColRepository.deleteByNextIdx(key.getOptionalNextId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredRelationId
	 *		@param optionalPrevId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByRelPrevIdx(@Param("relationId") ICFKeyHash384 requiredRelationId,
		@Param("prevId") ICFKeyHash384 optionalPrevId) {
		busmodel11RelationColRepository.deleteByRelPrevIdx(requiredRelationId,
			optionalPrevId);
	}

	/**
	 *	IBusModelRelationColByRelPrevIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IBusModelRelationColByRelPrevIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByRelPrevIdx(IBusModelRelationColByRelPrevIdxKey key) {
		busmodel11RelationColRepository.deleteByRelPrevIdx(key.getRequiredRelationId(), key.getOptionalPrevId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredRelationId
	 *		@param optionalNextId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByRelNextIdx(@Param("relationId") ICFKeyHash384 requiredRelationId,
		@Param("nextId") ICFKeyHash384 optionalNextId) {
		busmodel11RelationColRepository.deleteByRelNextIdx(requiredRelationId,
			optionalNextId);
	}

	/**
	 *	IBusModelRelationColByRelNextIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IBusModelRelationColByRelNextIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByRelNextIdx(IBusModelRelationColByRelNextIdxKey key) {
		busmodel11RelationColRepository.deleteByRelNextIdx(key.getRequiredRelationId(), key.getOptionalNextId());
	}

}
