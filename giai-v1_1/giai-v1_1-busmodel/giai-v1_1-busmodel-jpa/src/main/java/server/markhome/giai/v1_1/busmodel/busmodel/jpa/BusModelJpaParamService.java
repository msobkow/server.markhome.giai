// Description: Java 25 Spring JPA Service for Param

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
 *	Service for the BusModelParam entities defined in server.markhome.giai.v1_1.busmodel.busmodel.jpa
 *	using the BusModelParamRepository to access them.
 */
@Service("busmodel11JpaParamService")
public class BusModelJpaParamService {

	@Autowired
	@Qualifier("busmodel11EntityManagerFactory")
	private LocalContainerEntityManagerFactoryBean busmodel11EntityManagerFactory;

	@Autowired
	private BusModelJpaParamRepository busmodel11ParamRepository;

	/**
	 *	Create an entity, generating any database keys required along the way.
	 *
	 *		@param	data	The entity to be instantiated; must be a specific instance of BusModelJpaParam, not a subclass.
	 *
	 *		@return The updated/created entity.
	 */
	@Transactional(propagation = Propagation.REQUIRED,rollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaParam create(BusModelJpaParam data) {
		final String S_ProcName = "create";
		if (data == null) {
			return( null );
		}
		ICFKeyHash384 originalRequiredId = data.getRequiredId();
		boolean generatedRequiredId = false;
		if (data.getRequiredContainerServerMeth() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Container",
				"Container",
				"data.requiredContainerServerMeth",
				"data.requiredContainerServerMeth",
				"ServerMethod",
				"ServerMethod",
				null);
		}
		if (data.getRequiredLookupType() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Lookup",
				"Lookup",
				"data.requiredLookupType",
				"data.requiredLookupType",
				"Value",
				"Value",
				null);
		}
		if(data.getRequiredServerMethodId() == null || data.getRequiredServerMethodId().isNull()) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredServerMethodId");
		}
		if(data.getRequiredName() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredName");
		}
		try {
			if(data.getPKey() != null && !data.getPKey().isNull() && busmodel11ParamRepository.existsById(($implCommaIJavaOptAtomType$)data.getPKey())) {
				return( (BusModelJpaParam)(busmodel11ParamRepository.findById(($implCommaIJavaOptAtomType$)(data.getPKey())).get()));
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
			return busmodel11ParamRepository.save(data);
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
	public BusModelJpaParam update(BusModelJpaParam data) {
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
		if (data.getRequiredContainerServerMeth() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Container",
				"Container",
				"data.requiredContainerServerMeth",
				"data.requiredContainerServerMeth",
				"ServerMethod",
				"ServerMethod",
				null);
		}
		if (data.getRequiredLookupType() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Lookup",
				"Lookup",
				"data.requiredLookupType",
				"data.requiredLookupType",
				"Value",
				"Value",
				null);
		}
		if(data.getRequiredServerMethodId() == null || data.getRequiredServerMethodId().isNull()) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredServerMethodId");
		}
		if(data.getRequiredName() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredName");
		}
		// Ensure the entity exists and that the revision matches
		BusModelJpaParam existing = busmodel11ParamRepository.findById(($implCommaIJavaOptAtomType$)(data.getPKey()))
			.orElseThrow(() -> new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey()));
		if (existing.getRequiredRevision() != data.getRequiredRevision()) {
			throw new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey());
		}
		// Apply superior data relationships of BusModelParam to existing object
		existing.setRequiredContainerServerMeth(data.getRequiredContainerServerMeth());
		existing.setOptionalLookupDefSchema(data.getOptionalLookupDefSchema());
		existing.setOptionalLookupPrev(data.getOptionalLookupPrev());
		existing.setOptionalLookupNext(data.getOptionalLookupNext());
		existing.setRequiredLookupType(data.getRequiredLookupType());
		// Apply data columns of BusModelParam to existing object
		existing.setRequiredServerMethodId(data.getRequiredServerMethodId());
		existing.setOptionalDefSchemaId(data.getOptionalDefSchemaId());
		existing.setRequiredName(data.getRequiredName());
		existing.setOptionalShortDescription(data.getOptionalShortDescription());
		existing.setOptionalDescription(data.getOptionalDescription());
		existing.setRequiredIsNullable(data.getRequiredIsNullable());
		existing.setOptionalTypeId(data.getOptionalTypeId());
		existing.setOptionalPrevId(data.getOptionalPrevId());
		existing.setOptionalNextId(data.getOptionalNextId());
		// Update the audit columns
		data.setUpdatedAt(LocalDateTime.now());
		// Save the changes we've made
		return busmodel11ParamRepository.save(existing);
	}

	/**
	 *	Argument-cored find database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredId
	 *
	 *		@return The retrieved entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaParam find(@Param("id") ICFKeyHash384 requiredId) {
		return( busmodel11ParamRepository.get(requiredId));
	}

	/**
	 *	Retrieve all entities from the repository
	 *
	 *		@return The list of retrieved entities, which may be empty
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaParam> findAll() {
		return( busmodel11ParamRepository.findAll() );
	}

	// BusModelParam specified index finders

	/**
	 *	Find an entity using the columns of the IBusModelParamByUNameIdxKey as arguments.
	 *
	 *		@param requiredServerMethodId
	 *		@param requiredName
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaParam findByUNameIdx(@Param("serverMethodId") ICFKeyHash384 requiredServerMethodId,
		@Param("name") String requiredName) {
		return( busmodel11ParamRepository.findByUNameIdx(requiredServerMethodId,
			requiredName));
	}

	/**
	 *	IBusModelParamByUNameIdxKey entity finder convenience method for object-cored access.
	 *
	 *		@param key The IBusModelParamByUNameIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaParam findByUNameIdx(IBusModelParamByUNameIdxKey key) {
		return( busmodel11ParamRepository.findByUNameIdx(key.getRequiredServerMethodId(), key.getRequiredName()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IBusModelParamByServerMethodIdxKey as arguments.
	 *
	 *		@param requiredServerMethodId
	 *
	 *		@return List&lt;BusModelJpaParam&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaParam> findByServerMethodIdx(@Param("serverMethodId") ICFKeyHash384 requiredServerMethodId) {
		return( busmodel11ParamRepository.findByServerMethodIdx(requiredServerMethodId));
	}

	/**
	 *	IBusModelParamByServerMethodIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IBusModelParamByServerMethodIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaParam> findByServerMethodIdx(IBusModelParamByServerMethodIdxKey key) {
		return( busmodel11ParamRepository.findByServerMethodIdx(key.getRequiredServerMethodId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IBusModelParamByDefSchemaIdxKey as arguments.
	 *
	 *		@param optionalDefSchemaId
	 *
	 *		@return List&lt;BusModelJpaParam&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaParam> findByDefSchemaIdx(@Param("defSchemaId") ICFKeyHash384 optionalDefSchemaId) {
		return( busmodel11ParamRepository.findByDefSchemaIdx(optionalDefSchemaId));
	}

	/**
	 *	IBusModelParamByDefSchemaIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IBusModelParamByDefSchemaIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaParam> findByDefSchemaIdx(IBusModelParamByDefSchemaIdxKey key) {
		return( busmodel11ParamRepository.findByDefSchemaIdx(key.getOptionalDefSchemaId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IBusModelParamByServerTypeIdxKey as arguments.
	 *
	 *		@param optionalTypeId
	 *
	 *		@return List&lt;BusModelJpaParam&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaParam> findByServerTypeIdx(@Param("typeId") ICFKeyHash384 optionalTypeId) {
		return( busmodel11ParamRepository.findByServerTypeIdx(optionalTypeId));
	}

	/**
	 *	IBusModelParamByServerTypeIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IBusModelParamByServerTypeIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaParam> findByServerTypeIdx(IBusModelParamByServerTypeIdxKey key) {
		return( busmodel11ParamRepository.findByServerTypeIdx(key.getOptionalTypeId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IBusModelParamByPrevIdxKey as arguments.
	 *
	 *		@param optionalPrevId
	 *
	 *		@return List&lt;BusModelJpaParam&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaParam> findByPrevIdx(@Param("prevId") ICFKeyHash384 optionalPrevId) {
		return( busmodel11ParamRepository.findByPrevIdx(optionalPrevId));
	}

	/**
	 *	IBusModelParamByPrevIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IBusModelParamByPrevIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaParam> findByPrevIdx(IBusModelParamByPrevIdxKey key) {
		return( busmodel11ParamRepository.findByPrevIdx(key.getOptionalPrevId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IBusModelParamByNextIdxKey as arguments.
	 *
	 *		@param optionalNextId
	 *
	 *		@return List&lt;BusModelJpaParam&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaParam> findByNextIdx(@Param("nextId") ICFKeyHash384 optionalNextId) {
		return( busmodel11ParamRepository.findByNextIdx(optionalNextId));
	}

	/**
	 *	IBusModelParamByNextIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IBusModelParamByNextIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaParam> findByNextIdx(IBusModelParamByNextIdxKey key) {
		return( busmodel11ParamRepository.findByNextIdx(key.getOptionalNextId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IBusModelParamByContPrevIdxKey as arguments.
	 *
	 *		@param requiredServerMethodId
	 *		@param optionalPrevId
	 *
	 *		@return List&lt;BusModelJpaParam&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaParam> findByContPrevIdx(@Param("serverMethodId") ICFKeyHash384 requiredServerMethodId,
		@Param("prevId") ICFKeyHash384 optionalPrevId) {
		return( busmodel11ParamRepository.findByContPrevIdx(requiredServerMethodId,
			optionalPrevId));
	}

	/**
	 *	IBusModelParamByContPrevIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IBusModelParamByContPrevIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaParam> findByContPrevIdx(IBusModelParamByContPrevIdxKey key) {
		return( busmodel11ParamRepository.findByContPrevIdx(key.getRequiredServerMethodId(), key.getOptionalPrevId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IBusModelParamByContNextIdxKey as arguments.
	 *
	 *		@param requiredServerMethodId
	 *		@param optionalNextId
	 *
	 *		@return List&lt;BusModelJpaParam&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaParam> findByContNextIdx(@Param("serverMethodId") ICFKeyHash384 requiredServerMethodId,
		@Param("nextId") ICFKeyHash384 optionalNextId) {
		return( busmodel11ParamRepository.findByContNextIdx(requiredServerMethodId,
			optionalNextId));
	}

	/**
	 *	IBusModelParamByContNextIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IBusModelParamByContNextIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaParam> findByContNextIdx(IBusModelParamByContNextIdxKey key) {
		return( busmodel11ParamRepository.findByContNextIdx(key.getRequiredServerMethodId(), key.getOptionalNextId()));
	}

	// BusModelParam specified lock-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaParam lockByIdIdx(@Param("id") ICFKeyHash384 requiredId) {
		return( busmodel11ParamRepository.lockByIdIdx(requiredId));
	}

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredServerMethodId
	 *		@param requiredName
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaParam lockByUNameIdx(@Param("serverMethodId") ICFKeyHash384 requiredServerMethodId,
		@Param("name") String requiredName) {
		return( busmodel11ParamRepository.lockByUNameIdx(requiredServerMethodId,
			requiredName));
	}

	/**
	 *	IBusModelParamByUNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public BusModelJpaParam lockByUNameIdx(IBusModelParamByUNameIdxKey key) {
		return( busmodel11ParamRepository.lockByUNameIdx(key.getRequiredServerMethodId(), key.getRequiredName()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredServerMethodId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaParam> lockByServerMethodIdx(@Param("serverMethodId") ICFKeyHash384 requiredServerMethodId) {
		return( busmodel11ParamRepository.lockByServerMethodIdx(requiredServerMethodId));
	}

	/**
	 *	IBusModelParamByServerMethodIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaParam> lockByServerMethodIdx(IBusModelParamByServerMethodIdxKey key) {
		return( busmodel11ParamRepository.lockByServerMethodIdx(key.getRequiredServerMethodId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalDefSchemaId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaParam> lockByDefSchemaIdx(@Param("defSchemaId") ICFKeyHash384 optionalDefSchemaId) {
		return( busmodel11ParamRepository.lockByDefSchemaIdx(optionalDefSchemaId));
	}

	/**
	 *	IBusModelParamByDefSchemaIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaParam> lockByDefSchemaIdx(IBusModelParamByDefSchemaIdxKey key) {
		return( busmodel11ParamRepository.lockByDefSchemaIdx(key.getOptionalDefSchemaId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalTypeId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaParam> lockByServerTypeIdx(@Param("typeId") ICFKeyHash384 optionalTypeId) {
		return( busmodel11ParamRepository.lockByServerTypeIdx(optionalTypeId));
	}

	/**
	 *	IBusModelParamByServerTypeIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaParam> lockByServerTypeIdx(IBusModelParamByServerTypeIdxKey key) {
		return( busmodel11ParamRepository.lockByServerTypeIdx(key.getOptionalTypeId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalPrevId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaParam> lockByPrevIdx(@Param("prevId") ICFKeyHash384 optionalPrevId) {
		return( busmodel11ParamRepository.lockByPrevIdx(optionalPrevId));
	}

	/**
	 *	IBusModelParamByPrevIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaParam> lockByPrevIdx(IBusModelParamByPrevIdxKey key) {
		return( busmodel11ParamRepository.lockByPrevIdx(key.getOptionalPrevId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalNextId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaParam> lockByNextIdx(@Param("nextId") ICFKeyHash384 optionalNextId) {
		return( busmodel11ParamRepository.lockByNextIdx(optionalNextId));
	}

	/**
	 *	IBusModelParamByNextIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaParam> lockByNextIdx(IBusModelParamByNextIdxKey key) {
		return( busmodel11ParamRepository.lockByNextIdx(key.getOptionalNextId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredServerMethodId
	 *		@param optionalPrevId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaParam> lockByContPrevIdx(@Param("serverMethodId") ICFKeyHash384 requiredServerMethodId,
		@Param("prevId") ICFKeyHash384 optionalPrevId) {
		return( busmodel11ParamRepository.lockByContPrevIdx(requiredServerMethodId,
			optionalPrevId));
	}

	/**
	 *	IBusModelParamByContPrevIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaParam> lockByContPrevIdx(IBusModelParamByContPrevIdxKey key) {
		return( busmodel11ParamRepository.lockByContPrevIdx(key.getRequiredServerMethodId(), key.getOptionalPrevId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredServerMethodId
	 *		@param optionalNextId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaParam> lockByContNextIdx(@Param("serverMethodId") ICFKeyHash384 requiredServerMethodId,
		@Param("nextId") ICFKeyHash384 optionalNextId) {
		return( busmodel11ParamRepository.lockByContNextIdx(requiredServerMethodId,
			optionalNextId));
	}

	/**
	 *	IBusModelParamByContNextIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public List<BusModelJpaParam> lockByContNextIdx(IBusModelParamByContNextIdxKey key) {
		return( busmodel11ParamRepository.lockByContNextIdx(key.getRequiredServerMethodId(), key.getOptionalNextId()));
	}

	// BusModelParam specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByIdIdx(@Param("id") ICFKeyHash384 requiredId) {
		busmodel11ParamRepository.deleteByIdIdx(requiredId);
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredServerMethodId
	 *		@param requiredName
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByUNameIdx(@Param("serverMethodId") ICFKeyHash384 requiredServerMethodId,
		@Param("name") String requiredName) {
		busmodel11ParamRepository.deleteByUNameIdx(requiredServerMethodId,
			requiredName);
	}

	/**
	 *	IBusModelParamByUNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IBusModelParamByUNameIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByUNameIdx(IBusModelParamByUNameIdxKey key) {
		busmodel11ParamRepository.deleteByUNameIdx(key.getRequiredServerMethodId(), key.getRequiredName());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredServerMethodId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByServerMethodIdx(@Param("serverMethodId") ICFKeyHash384 requiredServerMethodId) {
		busmodel11ParamRepository.deleteByServerMethodIdx(requiredServerMethodId);
	}

	/**
	 *	IBusModelParamByServerMethodIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IBusModelParamByServerMethodIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByServerMethodIdx(IBusModelParamByServerMethodIdxKey key) {
		busmodel11ParamRepository.deleteByServerMethodIdx(key.getRequiredServerMethodId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalDefSchemaId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByDefSchemaIdx(@Param("defSchemaId") ICFKeyHash384 optionalDefSchemaId) {
		busmodel11ParamRepository.deleteByDefSchemaIdx(optionalDefSchemaId);
	}

	/**
	 *	IBusModelParamByDefSchemaIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IBusModelParamByDefSchemaIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByDefSchemaIdx(IBusModelParamByDefSchemaIdxKey key) {
		busmodel11ParamRepository.deleteByDefSchemaIdx(key.getOptionalDefSchemaId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalTypeId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByServerTypeIdx(@Param("typeId") ICFKeyHash384 optionalTypeId) {
		busmodel11ParamRepository.deleteByServerTypeIdx(optionalTypeId);
	}

	/**
	 *	IBusModelParamByServerTypeIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IBusModelParamByServerTypeIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByServerTypeIdx(IBusModelParamByServerTypeIdxKey key) {
		busmodel11ParamRepository.deleteByServerTypeIdx(key.getOptionalTypeId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalPrevId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByPrevIdx(@Param("prevId") ICFKeyHash384 optionalPrevId) {
		busmodel11ParamRepository.deleteByPrevIdx(optionalPrevId);
	}

	/**
	 *	IBusModelParamByPrevIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IBusModelParamByPrevIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByPrevIdx(IBusModelParamByPrevIdxKey key) {
		busmodel11ParamRepository.deleteByPrevIdx(key.getOptionalPrevId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalNextId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByNextIdx(@Param("nextId") ICFKeyHash384 optionalNextId) {
		busmodel11ParamRepository.deleteByNextIdx(optionalNextId);
	}

	/**
	 *	IBusModelParamByNextIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IBusModelParamByNextIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByNextIdx(IBusModelParamByNextIdxKey key) {
		busmodel11ParamRepository.deleteByNextIdx(key.getOptionalNextId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredServerMethodId
	 *		@param optionalPrevId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByContPrevIdx(@Param("serverMethodId") ICFKeyHash384 requiredServerMethodId,
		@Param("prevId") ICFKeyHash384 optionalPrevId) {
		busmodel11ParamRepository.deleteByContPrevIdx(requiredServerMethodId,
			optionalPrevId);
	}

	/**
	 *	IBusModelParamByContPrevIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IBusModelParamByContPrevIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByContPrevIdx(IBusModelParamByContPrevIdxKey key) {
		busmodel11ParamRepository.deleteByContPrevIdx(key.getRequiredServerMethodId(), key.getOptionalPrevId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredServerMethodId
	 *		@param optionalNextId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByContNextIdx(@Param("serverMethodId") ICFKeyHash384 requiredServerMethodId,
		@Param("nextId") ICFKeyHash384 optionalNextId) {
		busmodel11ParamRepository.deleteByContNextIdx(requiredServerMethodId,
			optionalNextId);
	}

	/**
	 *	IBusModelParamByContNextIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IBusModelParamByContNextIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "busmodel11TransactionManager")
	public void deleteByContNextIdx(IBusModelParamByContNextIdxKey key) {
		busmodel11ParamRepository.deleteByContNextIdx(key.getRequiredServerMethodId(), key.getOptionalNextId());
	}

}
