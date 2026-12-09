// Description: Java 25 Spring JPA Repository for SchemaRole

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
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;
import server.markhome.giai.v1_1.secure.secure.*;
import server.markhome.giai.v1_1.internet.internet.*;
import server.markhome.giai.v1_1.fractal.gikb.*;
import server.markhome.giai.v1_1.busmodel.busmodel.*;

/**
 *	JpaRepository for the BusModelJpaSchemaRole entities defined in server.markhome.giai.v1_1.busmodel.busmodel.jpa.
 *	The manufactured repositories try to provide a rich, do-it-all interface to the JPA data store, with both object and argument-cored implementations of the interface defined.
 */
@Transactional(readOnly = true)
public interface BusModelJpaSchemaRoleRepository extends JpaRepository<BusModelJpaSchemaRole, $implCommaIJavaOptAtomType$> {

	@Transactional
	@Modifying
	BusModelJpaSchemaRole save(BusModelJpaSchemaRole obj);

	/**
	 *	Argument-cored get database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredId
	 *
	 *		@return The retrieved entity, usually from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from BusModelJpaRoleDef r where r.requiredId = :id")
	BusModelJpaSchemaRole get(@Param("id") ICFKeyHash384 requiredId);

	// BusModelJpaRoleDef specified index readers

	/**
	 *	Read an entity using the columns of the BusModelRoleDefByUNameIdxKey as arguments.
	 *
	 *		@param requiredScopeId
	 *		@param requiredName
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from BusModelJpaRoleDef r where r.requiredContainerScopeDef.requiredId = :scopeId and r.requiredName = :name")
	BusModelJpaSchemaRole findByUNameIdx(@Param("scopeId") ICFKeyHash384 requiredScopeId,
		@Param("name") String requiredName);

	/**
	 *	BusModelRoleDefByUNameIdxKey entity reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelRoleDefByUNameIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	default BusModelJpaSchemaRole findByUNameIdx(IBusModelRoleDefByUNameIdxKey key) {
		return( findByUNameIdx(key.getRequiredScopeId(), key.getRequiredName()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelRoleDefByScopeIdxKey as arguments.
	 *
	 *		@param requiredScopeId
	 *
	 *		@return List&lt;BusModelJpaSchemaRole&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaRoleDef r where r.requiredContainerScopeDef.requiredId = :scopeId")
	List<BusModelJpaSchemaRole> findByScopeIdx(@Param("scopeId") ICFKeyHash384 requiredScopeId);

	/**
	 *	BusModelRoleDefByScopeIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelRoleDefByScopeIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaSchemaRole> findByScopeIdx(IBusModelRoleDefByScopeIdxKey key) {
		return( findByScopeIdx(key.getRequiredScopeId()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelRoleDefByDefSchemaIdxKey as arguments.
	 *
	 *		@param optionalDefSchemaId
	 *
	 *		@return List&lt;BusModelJpaSchemaRole&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaRoleDef r where r.optionalLookupDefSchema.requiredId = :defSchemaId")
	List<BusModelJpaSchemaRole> findByDefSchemaIdx(@Param("defSchemaId") ICFKeyHash384 optionalDefSchemaId);

	/**
	 *	BusModelRoleDefByDefSchemaIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelRoleDefByDefSchemaIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaSchemaRole> findByDefSchemaIdx(IBusModelRoleDefByDefSchemaIdxKey key) {
		return( findByDefSchemaIdx(key.getOptionalDefSchemaId()));
	}

	/**
	 *	Read an entity using the columns of the BusModelRoleDefByUDefIdxKey as arguments.
	 *
	 *		@param requiredScopeId
	 *		@param optionalDefSchemaId
	 *		@param requiredName
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from BusModelJpaRoleDef r where r.requiredContainerScopeDef.requiredId = :scopeId and r.optionalLookupDefSchema.requiredId = :defSchemaId and r.requiredName = :name")
	BusModelJpaSchemaRole findByUDefIdx(@Param("scopeId") ICFKeyHash384 requiredScopeId,
		@Param("defSchemaId") ICFKeyHash384 optionalDefSchemaId,
		@Param("name") String requiredName);

	/**
	 *	BusModelRoleDefByUDefIdxKey entity reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelRoleDefByUDefIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	default BusModelJpaSchemaRole findByUDefIdx(IBusModelRoleDefByUDefIdxKey key) {
		return( findByUDefIdx(key.getRequiredScopeId(), key.getOptionalDefSchemaId(), key.getRequiredName()));
	}

	// BusModelJpaSchemaRole specified index readers

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelSchemaRoleBySchemaIdxKey as arguments.
	 *
	 *		@param requiredSchemaDefId
	 *
	 *		@return List&lt;BusModelJpaSchemaRole&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaSchemaRole r where r.requiredContainerSchemaDef.requiredId = :schemaDefId")
	List<BusModelJpaSchemaRole> findBySchemaIdx(@Param("schemaDefId") ICFKeyHash384 requiredSchemaDefId);

	/**
	 *	BusModelSchemaRoleBySchemaIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelSchemaRoleBySchemaIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaSchemaRole> findBySchemaIdx(IBusModelSchemaRoleBySchemaIdxKey key) {
		return( findBySchemaIdx(key.getRequiredSchemaDefId()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelSchemaRoleByRoleScopeIdxKey as arguments.
	 *
	 *		@param requiredRoleScope
	 *
	 *		@return List&lt;BusModelJpaSchemaRole&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaSchemaRole r where r.requiredRoleScope = :roleScope")
	List<BusModelJpaSchemaRole> findByRoleScopeIdx(@Param("roleScope") IBusModelPubSchema.RoleScopeEnum requiredRoleScope);

	/**
	 *	BusModelSchemaRoleByRoleScopeIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelSchemaRoleByRoleScopeIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaSchemaRole> findByRoleScopeIdx(IBusModelSchemaRoleByRoleScopeIdxKey key) {
		return( findByRoleScopeIdx(key.getRequiredRoleScope()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelSchemaRoleBySchRoleScpIdxKey as arguments.
	 *
	 *		@param requiredSchemaDefId
	 *		@param requiredRoleScope
	 *
	 *		@return List&lt;BusModelJpaSchemaRole&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaSchemaRole r where r.requiredContainerSchemaDef.requiredId = :schemaDefId and r.requiredRoleScope = :roleScope")
	List<BusModelJpaSchemaRole> findBySchRoleScpIdx(@Param("schemaDefId") ICFKeyHash384 requiredSchemaDefId,
		@Param("roleScope") IBusModelPubSchema.RoleScopeEnum requiredRoleScope);

	/**
	 *	BusModelSchemaRoleBySchRoleScpIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelSchemaRoleBySchRoleScpIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaSchemaRole> findBySchRoleScpIdx(IBusModelSchemaRoleBySchRoleScpIdxKey key) {
		return( findBySchRoleScpIdx(key.getRequiredSchemaDefId(), key.getRequiredRoleScope()));
	}

	// BusModelJpaRoleDef specified delete-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaRoleDef r where r.requiredId = :id")
	BusModelJpaSchemaRole lockByIdIdx(@Param("id") ICFKeyHash384 requiredId);

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredScopeId
	 *		@param requiredName
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaRoleDef r where r.requiredContainerScopeDef.requiredId = :scopeId and r.requiredName = :name")
	BusModelJpaSchemaRole lockByUNameIdx(@Param("scopeId") ICFKeyHash384 requiredScopeId,
		@Param("name") String requiredName);

	/**
	 *	BusModelRoleDefByUNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	default BusModelJpaSchemaRole lockByUNameIdx(IBusModelRoleDefByUNameIdxKey key) {
		return( lockByUNameIdx(key.getRequiredScopeId(), key.getRequiredName()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredScopeId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaRoleDef r where r.requiredContainerScopeDef.requiredId = :scopeId")
	List<BusModelJpaSchemaRole> lockByScopeIdx(@Param("scopeId") ICFKeyHash384 requiredScopeId);

	/**
	 *	BusModelRoleDefByScopeIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaSchemaRole> lockByScopeIdx(IBusModelRoleDefByScopeIdxKey key) {
		return( lockByScopeIdx(key.getRequiredScopeId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalDefSchemaId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaRoleDef r where r.optionalLookupDefSchema.requiredId = :defSchemaId")
	List<BusModelJpaSchemaRole> lockByDefSchemaIdx(@Param("defSchemaId") ICFKeyHash384 optionalDefSchemaId);

	/**
	 *	BusModelRoleDefByDefSchemaIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaSchemaRole> lockByDefSchemaIdx(IBusModelRoleDefByDefSchemaIdxKey key) {
		return( lockByDefSchemaIdx(key.getOptionalDefSchemaId()));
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
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaRoleDef r where r.requiredContainerScopeDef.requiredId = :scopeId and r.optionalLookupDefSchema.requiredId = :defSchemaId and r.requiredName = :name")
	BusModelJpaSchemaRole lockByUDefIdx(@Param("scopeId") ICFKeyHash384 requiredScopeId,
		@Param("defSchemaId") ICFKeyHash384 optionalDefSchemaId,
		@Param("name") String requiredName);

	/**
	 *	BusModelRoleDefByUDefIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	default BusModelJpaSchemaRole lockByUDefIdx(IBusModelRoleDefByUDefIdxKey key) {
		return( lockByUDefIdx(key.getRequiredScopeId(), key.getOptionalDefSchemaId(), key.getRequiredName()));
	}

	// BusModelJpaSchemaRole specified delete-by-index methods

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSchemaDefId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaSchemaRole r where r.requiredContainerSchemaDef.requiredId = :schemaDefId")
	List<BusModelJpaSchemaRole> lockBySchemaIdx(@Param("schemaDefId") ICFKeyHash384 requiredSchemaDefId);

	/**
	 *	BusModelSchemaRoleBySchemaIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaSchemaRole> lockBySchemaIdx(IBusModelSchemaRoleBySchemaIdxKey key) {
		return( lockBySchemaIdx(key.getRequiredSchemaDefId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredRoleScope
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaSchemaRole r where r.requiredRoleScope = :roleScope")
	List<BusModelJpaSchemaRole> lockByRoleScopeIdx(@Param("roleScope") IBusModelPubSchema.RoleScopeEnum requiredRoleScope);

	/**
	 *	BusModelSchemaRoleByRoleScopeIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaSchemaRole> lockByRoleScopeIdx(IBusModelSchemaRoleByRoleScopeIdxKey key) {
		return( lockByRoleScopeIdx(key.getRequiredRoleScope()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSchemaDefId
	 *		@param requiredRoleScope
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaSchemaRole r where r.requiredContainerSchemaDef.requiredId = :schemaDefId and r.requiredRoleScope = :roleScope")
	List<BusModelJpaSchemaRole> lockBySchRoleScpIdx(@Param("schemaDefId") ICFKeyHash384 requiredSchemaDefId,
		@Param("roleScope") IBusModelPubSchema.RoleScopeEnum requiredRoleScope);

	/**
	 *	BusModelSchemaRoleBySchRoleScpIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaSchemaRole> lockBySchRoleScpIdx(IBusModelSchemaRoleBySchRoleScpIdxKey key) {
		return( lockBySchRoleScpIdx(key.getRequiredSchemaDefId(), key.getRequiredRoleScope()));
	}

	// BusModelJpaRoleDef specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredId
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaRoleDef r where r.requiredId = :id")
	void deleteByIdIdx(@Param("id") ICFKeyHash384 requiredId);

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredScopeId
	 *		@param requiredName
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaRoleDef r where r.requiredContainerScopeDef.requiredId = :scopeId and r.requiredName = :name")
	void deleteByUNameIdx(@Param("scopeId") ICFKeyHash384 requiredScopeId,
		@Param("name") String requiredName);

	/**
	 *	BusModelRoleDefByUNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelRoleDefByUNameIdxKey of the entity to be locked.
	 */
	default void deleteByUNameIdx(IBusModelRoleDefByUNameIdxKey key) {
		deleteByUNameIdx(key.getRequiredScopeId(), key.getRequiredName());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredScopeId
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaRoleDef r where r.requiredContainerScopeDef.requiredId = :scopeId")
	void deleteByScopeIdx(@Param("scopeId") ICFKeyHash384 requiredScopeId);

	/**
	 *	BusModelRoleDefByScopeIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelRoleDefByScopeIdxKey of the entity to be locked.
	 */
	default void deleteByScopeIdx(IBusModelRoleDefByScopeIdxKey key) {
		deleteByScopeIdx(key.getRequiredScopeId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalDefSchemaId
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaRoleDef r where r.optionalLookupDefSchema.requiredId = :defSchemaId")
	void deleteByDefSchemaIdx(@Param("defSchemaId") ICFKeyHash384 optionalDefSchemaId);

	/**
	 *	BusModelRoleDefByDefSchemaIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelRoleDefByDefSchemaIdxKey of the entity to be locked.
	 */
	default void deleteByDefSchemaIdx(IBusModelRoleDefByDefSchemaIdxKey key) {
		deleteByDefSchemaIdx(key.getOptionalDefSchemaId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredScopeId
	 *		@param optionalDefSchemaId
	 *		@param requiredName
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaRoleDef r where r.requiredContainerScopeDef.requiredId = :scopeId and r.optionalLookupDefSchema.requiredId = :defSchemaId and r.requiredName = :name")
	void deleteByUDefIdx(@Param("scopeId") ICFKeyHash384 requiredScopeId,
		@Param("defSchemaId") ICFKeyHash384 optionalDefSchemaId,
		@Param("name") String requiredName);

	/**
	 *	BusModelRoleDefByUDefIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelRoleDefByUDefIdxKey of the entity to be locked.
	 */
	default void deleteByUDefIdx(IBusModelRoleDefByUDefIdxKey key) {
		deleteByUDefIdx(key.getRequiredScopeId(), key.getOptionalDefSchemaId(), key.getRequiredName());
	}

	// BusModelJpaSchemaRole specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSchemaDefId
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaSchemaRole r where r.requiredContainerSchemaDef.requiredId = :schemaDefId")
	void deleteBySchemaIdx(@Param("schemaDefId") ICFKeyHash384 requiredSchemaDefId);

	/**
	 *	BusModelSchemaRoleBySchemaIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelSchemaRoleBySchemaIdxKey of the entity to be locked.
	 */
	default void deleteBySchemaIdx(IBusModelSchemaRoleBySchemaIdxKey key) {
		deleteBySchemaIdx(key.getRequiredSchemaDefId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredRoleScope
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaSchemaRole r where r.requiredRoleScope = :roleScope")
	void deleteByRoleScopeIdx(@Param("roleScope") IBusModelPubSchema.RoleScopeEnum requiredRoleScope);

	/**
	 *	BusModelSchemaRoleByRoleScopeIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelSchemaRoleByRoleScopeIdxKey of the entity to be locked.
	 */
	default void deleteByRoleScopeIdx(IBusModelSchemaRoleByRoleScopeIdxKey key) {
		deleteByRoleScopeIdx(key.getRequiredRoleScope());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSchemaDefId
	 *		@param requiredRoleScope
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaSchemaRole r where r.requiredContainerSchemaDef.requiredId = :schemaDefId and r.requiredRoleScope = :roleScope")
	void deleteBySchRoleScpIdx(@Param("schemaDefId") ICFKeyHash384 requiredSchemaDefId,
		@Param("roleScope") IBusModelPubSchema.RoleScopeEnum requiredRoleScope);

	/**
	 *	BusModelSchemaRoleBySchRoleScpIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelSchemaRoleBySchRoleScpIdxKey of the entity to be locked.
	 */
	default void deleteBySchRoleScpIdx(IBusModelSchemaRoleBySchRoleScpIdxKey key) {
		deleteBySchRoleScpIdx(key.getRequiredSchemaDefId(), key.getRequiredRoleScope());
	}

}
