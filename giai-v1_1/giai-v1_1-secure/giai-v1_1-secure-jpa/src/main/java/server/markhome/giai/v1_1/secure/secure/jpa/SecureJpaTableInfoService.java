// Description: Java 25 Spring JPA Service for TableInfo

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

package server.markhome.giai.v1_1.secure.secure.jpa;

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
import server.markhome.giai.v1_1.secure.secure.*;

/**
 *	Service for the SecureTableInfo entities defined in server.markhome.giai.v1_1.secure.secure.jpa
 *	using the SecureTableInfoRepository to access them.
 */
@Service("secure11JpaTableInfoService")
public class SecureJpaTableInfoService {

	@Autowired
	@Qualifier("secure11EntityManagerFactory")
	private LocalContainerEntityManagerFactoryBean secure11EntityManagerFactory;

	@Autowired
	private SecureJpaTableInfoRepository secure11TableInfoRepository;

	/**
	 *	Create an entity, generating any database keys required along the way.
	 *
	 *		@param	data	The entity to be instantiated; must be a specific instance of SecureJpaTableInfo, not a subclass.
	 *
	 *		@return The updated/created entity.
	 */
	@Transactional(propagation = Propagation.REQUIRED,rollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaTableInfo create(SecureJpaTableInfo data) {
		final String S_ProcName = "create";
		if (data == null) {
			return( null );
		}
		int originalRequiredTableInfoId = data.getRequiredTableInfoId();
		boolean generatedRequiredTableInfoId = false;
		if(data.getRequiredSchemaName() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredSchemaName");
		}
		if(data.getRequiredTableName() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredTableName");
		}
		if( data.getRequiredBackingClassCode() < ISecureTableInfo.BACKINGCLASSCODE_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getRequiredBackingClassCode()",
				data.getRequiredBackingClassCode(),
				ISecureTableInfo.BACKINGCLASSCODE_MIN_VALUE );
		}
		if( data.getRequiredRuntimeClassCode() < ISecureTableInfo.RUNTIMECLASSCODE_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getRequiredRuntimeClassCode()",
				data.getRequiredRuntimeClassCode(),
				ISecureTableInfo.RUNTIMECLASSCODE_MIN_VALUE );
		}
		if(data.getRequiredSecScopeName() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredSecScopeName");
		}
		if(data.getRequiredCodeVis() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredCodeVis");
		}
		try {
			if(data.getPKey() != null && secure11TableInfoRepository.existsById(($implCommaIJavaOptAtomType$)data.getPKey())) {
				return( (SecureJpaTableInfo)(secure11TableInfoRepository.findById(($implCommaIJavaOptAtomType$)(data.getPKey())).get()));
			}
			if (data.getRequiredRevision() <= 0) {
				data.setRequiredRevision(1);
			}
			return secure11TableInfoRepository.save(data);
		}
		catch(Exception ex) {
				if(generatedRequiredTableInfoId) {
					data.setRequiredTableInfoId(originalRequiredTableInfoId);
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
	@Transactional(propagation = Propagation.REQUIRED,rollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaTableInfo update(SecureJpaTableInfo data) {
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
		if(data.getRequiredSchemaName() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredSchemaName");
		}
		if(data.getRequiredTableName() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredTableName");
		}
		if( data.getRequiredBackingClassCode() < ISecureTableInfo.BACKINGCLASSCODE_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getRequiredBackingClassCode()",
				data.getRequiredBackingClassCode(),
				ISecureTableInfo.BACKINGCLASSCODE_MIN_VALUE );
		}
		if( data.getRequiredRuntimeClassCode() < ISecureTableInfo.RUNTIMECLASSCODE_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getRequiredRuntimeClassCode()",
				data.getRequiredRuntimeClassCode(),
				ISecureTableInfo.RUNTIMECLASSCODE_MIN_VALUE );
		}
		if(data.getRequiredSecScopeName() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredSecScopeName");
		}
		if(data.getRequiredCodeVis() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredCodeVis");
		}
		// Ensure the entity exists and that the revision matches
		SecureJpaTableInfo existing = secure11TableInfoRepository.findById(($implCommaIJavaOptAtomType$)(data.getPKey()))
			.orElseThrow(() -> new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey()));
		if (existing.getRequiredRevision() != data.getRequiredRevision()) {
			throw new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey());
		}
		// Apply superior data relationships of SecureTableInfo to existing object
		existing.setOptionalParentSuperRef(data.getOptionalParentSuperRef());
		// Apply data columns of SecureTableInfo to existing object
		existing.setRequiredSchemaName(data.getRequiredSchemaName());
		existing.setRequiredTableName(data.getRequiredTableName());
		existing.setOptionalSuperName(data.getOptionalSuperName());
		existing.setRequiredBackingClassCode(data.getRequiredBackingClassCode());
		existing.setRequiredRuntimeClassCode(data.getRequiredRuntimeClassCode());
		existing.setRequiredHasHistory(data.getRequiredHasHistory());
		existing.setRequiredIsMutable(data.getRequiredIsMutable());
		existing.setRequiredSecScopeName(data.getRequiredSecScopeName());
		existing.setRequiredCodeVis(data.getRequiredCodeVis());
		// Save the changes we've made
		return secure11TableInfoRepository.save(existing);
	}

	/**
	 *	Argument-cored find database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredTableInfoId
	 *
	 *		@return The retrieved entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaTableInfo find(@Param("tableInfoId") int requiredTableInfoId) {
		return( secure11TableInfoRepository.get(requiredTableInfoId));
	}

	/**
	 *	Retrieve all entities from the repository
	 *
	 *		@return The list of retrieved entities, which may be empty
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaTableInfo> findAll() {
		return( secure11TableInfoRepository.findAll() );
	}

	// SecureTableInfo specified index finders

	/**
	 *	Find an entity using the columns of the ISecureTableInfoByTableNameIdxKey as arguments.
	 *
	 *		@param requiredTableName
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaTableInfo findByTableNameIdx(@Param("tableName") String requiredTableName) {
		return( secure11TableInfoRepository.findByTableNameIdx(requiredTableName));
	}

	/**
	 *	ISecureTableInfoByTableNameIdxKey entity finder convenience method for object-cored access.
	 *
	 *		@param key The ISecureTableInfoByTableNameIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaTableInfo findByTableNameIdx(ISecureTableInfoByTableNameIdxKey key) {
		return( secure11TableInfoRepository.findByTableNameIdx(key.getRequiredTableName()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the ISecureTableInfoBySuperNameIdxKey as arguments.
	 *
	 *		@param optionalSuperName
	 *
	 *		@return List&lt;SecureJpaTableInfo&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaTableInfo> findBySuperNameIdx(@Param("superName") String optionalSuperName) {
		return( secure11TableInfoRepository.findBySuperNameIdx(optionalSuperName));
	}

	/**
	 *	ISecureTableInfoBySuperNameIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The ISecureTableInfoBySuperNameIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaTableInfo> findBySuperNameIdx(ISecureTableInfoBySuperNameIdxKey key) {
		return( secure11TableInfoRepository.findBySuperNameIdx(key.getOptionalSuperName()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the ISecureTableInfoBySchemaNameIdxKey as arguments.
	 *
	 *		@param requiredSchemaName
	 *
	 *		@return List&lt;SecureJpaTableInfo&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaTableInfo> findBySchemaNameIdx(@Param("schemaName") String requiredSchemaName) {
		return( secure11TableInfoRepository.findBySchemaNameIdx(requiredSchemaName));
	}

	/**
	 *	ISecureTableInfoBySchemaNameIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The ISecureTableInfoBySchemaNameIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaTableInfo> findBySchemaNameIdx(ISecureTableInfoBySchemaNameIdxKey key) {
		return( secure11TableInfoRepository.findBySchemaNameIdx(key.getRequiredSchemaName()));
	}

	/**
	 *	Find an entity using the columns of the ISecureTableInfoBySchemaBkCodeIdxKey as arguments.
	 *
	 *		@param requiredSchemaName
	 *		@param requiredBackingClassCode
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaTableInfo findBySchemaBkCodeIdx(@Param("schemaName") String requiredSchemaName,
		@Param("backingClassCode") int requiredBackingClassCode) {
		return( secure11TableInfoRepository.findBySchemaBkCodeIdx(requiredSchemaName,
			requiredBackingClassCode));
	}

	/**
	 *	ISecureTableInfoBySchemaBkCodeIdxKey entity finder convenience method for object-cored access.
	 *
	 *		@param key The ISecureTableInfoBySchemaBkCodeIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaTableInfo findBySchemaBkCodeIdx(ISecureTableInfoBySchemaBkCodeIdxKey key) {
		return( secure11TableInfoRepository.findBySchemaBkCodeIdx(key.getRequiredSchemaName(), key.getRequiredBackingClassCode()));
	}

	/**
	 *	Find an entity using the columns of the ISecureTableInfoBySchemaRTCodeIdxKey as arguments.
	 *
	 *		@param requiredRuntimeClassCode
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaTableInfo findBySchemaRTCodeIdx(@Param("runtimeClassCode") int requiredRuntimeClassCode) {
		return( secure11TableInfoRepository.findBySchemaRTCodeIdx(requiredRuntimeClassCode));
	}

	/**
	 *	ISecureTableInfoBySchemaRTCodeIdxKey entity finder convenience method for object-cored access.
	 *
	 *		@param key The ISecureTableInfoBySchemaRTCodeIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaTableInfo findBySchemaRTCodeIdx(ISecureTableInfoBySchemaRTCodeIdxKey key) {
		return( secure11TableInfoRepository.findBySchemaRTCodeIdx(key.getRequiredRuntimeClassCode()));
	}

	// SecureTableInfo specified lock-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTableInfoId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaTableInfo lockByIdIdx(@Param("tableInfoId") int requiredTableInfoId) {
		return( secure11TableInfoRepository.lockByIdIdx(requiredTableInfoId));
	}

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTableName
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaTableInfo lockByTableNameIdx(@Param("tableName") String requiredTableName) {
		return( secure11TableInfoRepository.lockByTableNameIdx(requiredTableName));
	}

	/**
	 *	ISecureTableInfoByTableNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaTableInfo lockByTableNameIdx(ISecureTableInfoByTableNameIdxKey key) {
		return( secure11TableInfoRepository.lockByTableNameIdx(key.getRequiredTableName()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalSuperName
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaTableInfo> lockBySuperNameIdx(@Param("superName") String optionalSuperName) {
		return( secure11TableInfoRepository.lockBySuperNameIdx(optionalSuperName));
	}

	/**
	 *	ISecureTableInfoBySuperNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaTableInfo> lockBySuperNameIdx(ISecureTableInfoBySuperNameIdxKey key) {
		return( secure11TableInfoRepository.lockBySuperNameIdx(key.getOptionalSuperName()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSchemaName
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaTableInfo> lockBySchemaNameIdx(@Param("schemaName") String requiredSchemaName) {
		return( secure11TableInfoRepository.lockBySchemaNameIdx(requiredSchemaName));
	}

	/**
	 *	ISecureTableInfoBySchemaNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaTableInfo> lockBySchemaNameIdx(ISecureTableInfoBySchemaNameIdxKey key) {
		return( secure11TableInfoRepository.lockBySchemaNameIdx(key.getRequiredSchemaName()));
	}

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSchemaName
	 *		@param requiredBackingClassCode
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaTableInfo lockBySchemaBkCodeIdx(@Param("schemaName") String requiredSchemaName,
		@Param("backingClassCode") int requiredBackingClassCode) {
		return( secure11TableInfoRepository.lockBySchemaBkCodeIdx(requiredSchemaName,
			requiredBackingClassCode));
	}

	/**
	 *	ISecureTableInfoBySchemaBkCodeIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaTableInfo lockBySchemaBkCodeIdx(ISecureTableInfoBySchemaBkCodeIdxKey key) {
		return( secure11TableInfoRepository.lockBySchemaBkCodeIdx(key.getRequiredSchemaName(), key.getRequiredBackingClassCode()));
	}

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredRuntimeClassCode
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaTableInfo lockBySchemaRTCodeIdx(@Param("runtimeClassCode") int requiredRuntimeClassCode) {
		return( secure11TableInfoRepository.lockBySchemaRTCodeIdx(requiredRuntimeClassCode));
	}

	/**
	 *	ISecureTableInfoBySchemaRTCodeIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaTableInfo lockBySchemaRTCodeIdx(ISecureTableInfoBySchemaRTCodeIdxKey key) {
		return( secure11TableInfoRepository.lockBySchemaRTCodeIdx(key.getRequiredRuntimeClassCode()));
	}

	// SecureTableInfo specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTableInfoId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteByIdIdx(@Param("tableInfoId") int requiredTableInfoId) {
		secure11TableInfoRepository.deleteByIdIdx(requiredTableInfoId);
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTableName
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteByTableNameIdx(@Param("tableName") String requiredTableName) {
		secure11TableInfoRepository.deleteByTableNameIdx(requiredTableName);
	}

	/**
	 *	ISecureTableInfoByTableNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The ISecureTableInfoByTableNameIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteByTableNameIdx(ISecureTableInfoByTableNameIdxKey key) {
		secure11TableInfoRepository.deleteByTableNameIdx(key.getRequiredTableName());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalSuperName
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteBySuperNameIdx(@Param("superName") String optionalSuperName) {
		secure11TableInfoRepository.deleteBySuperNameIdx(optionalSuperName);
	}

	/**
	 *	ISecureTableInfoBySuperNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The ISecureTableInfoBySuperNameIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteBySuperNameIdx(ISecureTableInfoBySuperNameIdxKey key) {
		secure11TableInfoRepository.deleteBySuperNameIdx(key.getOptionalSuperName());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSchemaName
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteBySchemaNameIdx(@Param("schemaName") String requiredSchemaName) {
		secure11TableInfoRepository.deleteBySchemaNameIdx(requiredSchemaName);
	}

	/**
	 *	ISecureTableInfoBySchemaNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The ISecureTableInfoBySchemaNameIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteBySchemaNameIdx(ISecureTableInfoBySchemaNameIdxKey key) {
		secure11TableInfoRepository.deleteBySchemaNameIdx(key.getRequiredSchemaName());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSchemaName
	 *		@param requiredBackingClassCode
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteBySchemaBkCodeIdx(@Param("schemaName") String requiredSchemaName,
		@Param("backingClassCode") int requiredBackingClassCode) {
		secure11TableInfoRepository.deleteBySchemaBkCodeIdx(requiredSchemaName,
			requiredBackingClassCode);
	}

	/**
	 *	ISecureTableInfoBySchemaBkCodeIdxKey based lock method for object-cored access.
	 *
	 *		@param key The ISecureTableInfoBySchemaBkCodeIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteBySchemaBkCodeIdx(ISecureTableInfoBySchemaBkCodeIdxKey key) {
		secure11TableInfoRepository.deleteBySchemaBkCodeIdx(key.getRequiredSchemaName(), key.getRequiredBackingClassCode());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredRuntimeClassCode
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteBySchemaRTCodeIdx(@Param("runtimeClassCode") int requiredRuntimeClassCode) {
		secure11TableInfoRepository.deleteBySchemaRTCodeIdx(requiredRuntimeClassCode);
	}

	/**
	 *	ISecureTableInfoBySchemaRTCodeIdxKey based lock method for object-cored access.
	 *
	 *		@param key The ISecureTableInfoBySchemaRTCodeIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteBySchemaRTCodeIdx(ISecureTableInfoBySchemaRTCodeIdxKey key) {
		secure11TableInfoRepository.deleteBySchemaRTCodeIdx(key.getRequiredRuntimeClassCode());
	}

}
