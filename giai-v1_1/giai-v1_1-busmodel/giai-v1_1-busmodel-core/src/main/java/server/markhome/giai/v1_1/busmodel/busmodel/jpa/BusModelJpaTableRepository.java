// Description: Java 25 Spring JPA Repository for Table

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
 *	JpaRepository for the BusModelJpaTable entities defined in server.markhome.giai.v1_1.busmodel.busmodel.jpa.
 *	The manufactured repositories try to provide a rich, do-it-all interface to the JPA data store, with both object and argument-cored implementations of the interface defined.
 */
@Transactional(readOnly = true)
public interface BusModelJpaTableRepository extends JpaRepository<BusModelJpaTable, $implCommaIJavaOptAtomType$> {

	@Transactional
	@Modifying
	BusModelJpaTable save(BusModelJpaTable obj);

	/**
	 *	Argument-cored get database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredId
	 *
	 *		@return The retrieved entity, usually from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from BusModelJpaScope r where r.requiredId = :id")
	BusModelJpaTable get(@Param("id") ICFKeyHash384 requiredId);

	// BusModelJpaScope specified index readers

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelScopeByTenantIdxKey as arguments.
	 *
	 *		@param requiredTenantId
	 *
	 *		@return List&lt;BusModelJpaTable&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaScope r where r.requiredTenantId = :tenantId")
	List<BusModelJpaTable> findByTenantIdx(@Param("tenantId") ICFKeyHash384 requiredTenantId);

	/**
	 *	BusModelScopeByTenantIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelScopeByTenantIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaTable> findByTenantIdx(IBusModelScopeByTenantIdxKey key) {
		return( findByTenantIdx(key.getRequiredTenantId()));
	}

	// BusModelJpaTable specified index readers

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelTableBySchemaDefIdxKey as arguments.
	 *
	 *		@param requiredSchemaDefId
	 *
	 *		@return List&lt;BusModelJpaTable&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaTable r where r.requiredContainerSchemaDef.requiredId = :schemaDefId")
	List<BusModelJpaTable> findBySchemaDefIdx(@Param("schemaDefId") ICFKeyHash384 requiredSchemaDefId);

	/**
	 *	BusModelTableBySchemaDefIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelTableBySchemaDefIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaTable> findBySchemaDefIdx(IBusModelTableBySchemaDefIdxKey key) {
		return( findBySchemaDefIdx(key.getRequiredSchemaDefId()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelTableByCodeVisIdxKey as arguments.
	 *
	 *		@param requiredCodeVis
	 *
	 *		@return List&lt;BusModelJpaTable&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaTable r where r.requiredCodeVis = :codeVis")
	List<BusModelJpaTable> findByCodeVisIdx(@Param("codeVis") IBusModelPubSchema.CodeVisibilityEnum requiredCodeVis);

	/**
	 *	BusModelTableByCodeVisIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelTableByCodeVisIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaTable> findByCodeVisIdx(IBusModelTableByCodeVisIdxKey key) {
		return( findByCodeVisIdx(key.getRequiredCodeVis()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelTableBySchemaCodeVisIdxKey as arguments.
	 *
	 *		@param requiredSchemaDefId
	 *		@param requiredCodeVis
	 *
	 *		@return List&lt;BusModelJpaTable&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaTable r where r.requiredContainerSchemaDef.requiredId = :schemaDefId and r.requiredCodeVis = :codeVis")
	List<BusModelJpaTable> findBySchemaCodeVisIdx(@Param("schemaDefId") ICFKeyHash384 requiredSchemaDefId,
		@Param("codeVis") IBusModelPubSchema.CodeVisibilityEnum requiredCodeVis);

	/**
	 *	BusModelTableBySchemaCodeVisIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelTableBySchemaCodeVisIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaTable> findBySchemaCodeVisIdx(IBusModelTableBySchemaCodeVisIdxKey key) {
		return( findBySchemaCodeVisIdx(key.getRequiredSchemaDefId(), key.getRequiredCodeVis()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelTableByDefSchemaIdxKey as arguments.
	 *
	 *		@param optionalDefSchemaId
	 *
	 *		@return List&lt;BusModelJpaTable&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaTable r where r.optionalLookupDefSchema.requiredId = :defSchemaId")
	List<BusModelJpaTable> findByDefSchemaIdx(@Param("defSchemaId") ICFKeyHash384 optionalDefSchemaId);

	/**
	 *	BusModelTableByDefSchemaIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelTableByDefSchemaIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaTable> findByDefSchemaIdx(IBusModelTableByDefSchemaIdxKey key) {
		return( findByDefSchemaIdx(key.getOptionalDefSchemaId()));
	}

	/**
	 *	Read an entity using the columns of the BusModelTableByUNameIdxKey as arguments.
	 *
	 *		@param requiredSchemaDefId
	 *		@param requiredName
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from BusModelJpaTable r where r.requiredContainerSchemaDef.requiredId = :schemaDefId and r.requiredName = :name")
	BusModelJpaTable findByUNameIdx(@Param("schemaDefId") ICFKeyHash384 requiredSchemaDefId,
		@Param("name") String requiredName);

	/**
	 *	BusModelTableByUNameIdxKey entity reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelTableByUNameIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	default BusModelJpaTable findByUNameIdx(IBusModelTableByUNameIdxKey key) {
		return( findByUNameIdx(key.getRequiredSchemaDefId(), key.getRequiredName()));
	}

	/**
	 *	Read an entity using the columns of the BusModelTableBySchemaCdIdxKey as arguments.
	 *
	 *		@param requiredSchemaDefId
	 *		@param requiredTableClassCode
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from BusModelJpaTable r where r.requiredContainerSchemaDef.requiredId = :schemaDefId and r.requiredTableClassCode = :tableClassCode")
	BusModelJpaTable findBySchemaCdIdx(@Param("schemaDefId") ICFKeyHash384 requiredSchemaDefId,
		@Param("tableClassCode") String requiredTableClassCode);

	/**
	 *	BusModelTableBySchemaCdIdxKey entity reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelTableBySchemaCdIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	default BusModelJpaTable findBySchemaCdIdx(IBusModelTableBySchemaCdIdxKey key) {
		return( findBySchemaCdIdx(key.getRequiredSchemaDefId(), key.getRequiredTableClassCode()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelTableByPrimaryIndexIdxKey as arguments.
	 *
	 *		@param optionalPrimaryIndexId
	 *
	 *		@return List&lt;BusModelJpaTable&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaTable r where r.optionalLookupPrimaryIndex.requiredId = :primaryIndexId")
	List<BusModelJpaTable> findByPrimaryIndexIdx(@Param("primaryIndexId") ICFKeyHash384 optionalPrimaryIndexId);

	/**
	 *	BusModelTableByPrimaryIndexIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelTableByPrimaryIndexIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaTable> findByPrimaryIndexIdx(IBusModelTableByPrimaryIndexIdxKey key) {
		return( findByPrimaryIndexIdx(key.getOptionalPrimaryIndexId()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelTableByLookupIndexIdxKey as arguments.
	 *
	 *		@param optionalLookupIndexId
	 *
	 *		@return List&lt;BusModelJpaTable&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaTable r where r.optionalLookupLookupIndex.requiredId = :lookupIndexId")
	List<BusModelJpaTable> findByLookupIndexIdx(@Param("lookupIndexId") ICFKeyHash384 optionalLookupIndexId);

	/**
	 *	BusModelTableByLookupIndexIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelTableByLookupIndexIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaTable> findByLookupIndexIdx(IBusModelTableByLookupIndexIdxKey key) {
		return( findByLookupIndexIdx(key.getOptionalLookupIndexId()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelTableByAltIndexIdxKey as arguments.
	 *
	 *		@param optionalAltIndexId
	 *
	 *		@return List&lt;BusModelJpaTable&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaTable r where r.optionalLookupAltIndex.requiredId = :altIndexId")
	List<BusModelJpaTable> findByAltIndexIdx(@Param("altIndexId") ICFKeyHash384 optionalAltIndexId);

	/**
	 *	BusModelTableByAltIndexIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelTableByAltIndexIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaTable> findByAltIndexIdx(IBusModelTableByAltIndexIdxKey key) {
		return( findByAltIndexIdx(key.getOptionalAltIndexId()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the BusModelTableByQualTableIdxKey as arguments.
	 *
	 *		@param optionalQualifyingTableId
	 *
	 *		@return List&lt;BusModelJpaTable&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from BusModelJpaTable r where r.optionalLookupQualTable.requiredId = :qualifyingTableId")
	List<BusModelJpaTable> findByQualTableIdx(@Param("qualifyingTableId") ICFKeyHash384 optionalQualifyingTableId);

	/**
	 *	BusModelTableByQualTableIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The BusModelTableByQualTableIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<BusModelJpaTable> findByQualTableIdx(IBusModelTableByQualTableIdxKey key) {
		return( findByQualTableIdx(key.getOptionalQualifyingTableId()));
	}

	// BusModelJpaScope specified delete-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaScope r where r.requiredId = :id")
	BusModelJpaTable lockByIdIdx(@Param("id") ICFKeyHash384 requiredId);

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaScope r where r.requiredTenantId = :tenantId")
	List<BusModelJpaTable> lockByTenantIdx(@Param("tenantId") ICFKeyHash384 requiredTenantId);

	/**
	 *	BusModelScopeByTenantIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaTable> lockByTenantIdx(IBusModelScopeByTenantIdxKey key) {
		return( lockByTenantIdx(key.getRequiredTenantId()));
	}

	// BusModelJpaTable specified delete-by-index methods

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSchemaDefId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaTable r where r.requiredContainerSchemaDef.requiredId = :schemaDefId")
	List<BusModelJpaTable> lockBySchemaDefIdx(@Param("schemaDefId") ICFKeyHash384 requiredSchemaDefId);

	/**
	 *	BusModelTableBySchemaDefIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaTable> lockBySchemaDefIdx(IBusModelTableBySchemaDefIdxKey key) {
		return( lockBySchemaDefIdx(key.getRequiredSchemaDefId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredCodeVis
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaTable r where r.requiredCodeVis = :codeVis")
	List<BusModelJpaTable> lockByCodeVisIdx(@Param("codeVis") IBusModelPubSchema.CodeVisibilityEnum requiredCodeVis);

	/**
	 *	BusModelTableByCodeVisIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaTable> lockByCodeVisIdx(IBusModelTableByCodeVisIdxKey key) {
		return( lockByCodeVisIdx(key.getRequiredCodeVis()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSchemaDefId
	 *		@param requiredCodeVis
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaTable r where r.requiredContainerSchemaDef.requiredId = :schemaDefId and r.requiredCodeVis = :codeVis")
	List<BusModelJpaTable> lockBySchemaCodeVisIdx(@Param("schemaDefId") ICFKeyHash384 requiredSchemaDefId,
		@Param("codeVis") IBusModelPubSchema.CodeVisibilityEnum requiredCodeVis);

	/**
	 *	BusModelTableBySchemaCodeVisIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaTable> lockBySchemaCodeVisIdx(IBusModelTableBySchemaCodeVisIdxKey key) {
		return( lockBySchemaCodeVisIdx(key.getRequiredSchemaDefId(), key.getRequiredCodeVis()));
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
	@Query("select r from BusModelJpaTable r where r.optionalLookupDefSchema.requiredId = :defSchemaId")
	List<BusModelJpaTable> lockByDefSchemaIdx(@Param("defSchemaId") ICFKeyHash384 optionalDefSchemaId);

	/**
	 *	BusModelTableByDefSchemaIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaTable> lockByDefSchemaIdx(IBusModelTableByDefSchemaIdxKey key) {
		return( lockByDefSchemaIdx(key.getOptionalDefSchemaId()));
	}

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSchemaDefId
	 *		@param requiredName
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaTable r where r.requiredContainerSchemaDef.requiredId = :schemaDefId and r.requiredName = :name")
	BusModelJpaTable lockByUNameIdx(@Param("schemaDefId") ICFKeyHash384 requiredSchemaDefId,
		@Param("name") String requiredName);

	/**
	 *	BusModelTableByUNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	default BusModelJpaTable lockByUNameIdx(IBusModelTableByUNameIdxKey key) {
		return( lockByUNameIdx(key.getRequiredSchemaDefId(), key.getRequiredName()));
	}

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSchemaDefId
	 *		@param requiredTableClassCode
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaTable r where r.requiredContainerSchemaDef.requiredId = :schemaDefId and r.requiredTableClassCode = :tableClassCode")
	BusModelJpaTable lockBySchemaCdIdx(@Param("schemaDefId") ICFKeyHash384 requiredSchemaDefId,
		@Param("tableClassCode") String requiredTableClassCode);

	/**
	 *	BusModelTableBySchemaCdIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	default BusModelJpaTable lockBySchemaCdIdx(IBusModelTableBySchemaCdIdxKey key) {
		return( lockBySchemaCdIdx(key.getRequiredSchemaDefId(), key.getRequiredTableClassCode()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalPrimaryIndexId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaTable r where r.optionalLookupPrimaryIndex.requiredId = :primaryIndexId")
	List<BusModelJpaTable> lockByPrimaryIndexIdx(@Param("primaryIndexId") ICFKeyHash384 optionalPrimaryIndexId);

	/**
	 *	BusModelTableByPrimaryIndexIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaTable> lockByPrimaryIndexIdx(IBusModelTableByPrimaryIndexIdxKey key) {
		return( lockByPrimaryIndexIdx(key.getOptionalPrimaryIndexId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalLookupIndexId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaTable r where r.optionalLookupLookupIndex.requiredId = :lookupIndexId")
	List<BusModelJpaTable> lockByLookupIndexIdx(@Param("lookupIndexId") ICFKeyHash384 optionalLookupIndexId);

	/**
	 *	BusModelTableByLookupIndexIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaTable> lockByLookupIndexIdx(IBusModelTableByLookupIndexIdxKey key) {
		return( lockByLookupIndexIdx(key.getOptionalLookupIndexId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalAltIndexId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaTable r where r.optionalLookupAltIndex.requiredId = :altIndexId")
	List<BusModelJpaTable> lockByAltIndexIdx(@Param("altIndexId") ICFKeyHash384 optionalAltIndexId);

	/**
	 *	BusModelTableByAltIndexIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaTable> lockByAltIndexIdx(IBusModelTableByAltIndexIdxKey key) {
		return( lockByAltIndexIdx(key.getOptionalAltIndexId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalQualifyingTableId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from BusModelJpaTable r where r.optionalLookupQualTable.requiredId = :qualifyingTableId")
	List<BusModelJpaTable> lockByQualTableIdx(@Param("qualifyingTableId") ICFKeyHash384 optionalQualifyingTableId);

	/**
	 *	BusModelTableByQualTableIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<BusModelJpaTable> lockByQualTableIdx(IBusModelTableByQualTableIdxKey key) {
		return( lockByQualTableIdx(key.getOptionalQualifyingTableId()));
	}

	// BusModelJpaScope specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredId
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaScope r where r.requiredId = :id")
	void deleteByIdIdx(@Param("id") ICFKeyHash384 requiredId);

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaScope r where r.requiredTenantId = :tenantId")
	void deleteByTenantIdx(@Param("tenantId") ICFKeyHash384 requiredTenantId);

	/**
	 *	BusModelScopeByTenantIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelScopeByTenantIdxKey of the entity to be locked.
	 */
	default void deleteByTenantIdx(IBusModelScopeByTenantIdxKey key) {
		deleteByTenantIdx(key.getRequiredTenantId());
	}

	// BusModelJpaTable specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSchemaDefId
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaTable r where r.requiredContainerSchemaDef.requiredId = :schemaDefId")
	void deleteBySchemaDefIdx(@Param("schemaDefId") ICFKeyHash384 requiredSchemaDefId);

	/**
	 *	BusModelTableBySchemaDefIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelTableBySchemaDefIdxKey of the entity to be locked.
	 */
	default void deleteBySchemaDefIdx(IBusModelTableBySchemaDefIdxKey key) {
		deleteBySchemaDefIdx(key.getRequiredSchemaDefId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredCodeVis
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaTable r where r.requiredCodeVis = :codeVis")
	void deleteByCodeVisIdx(@Param("codeVis") IBusModelPubSchema.CodeVisibilityEnum requiredCodeVis);

	/**
	 *	BusModelTableByCodeVisIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelTableByCodeVisIdxKey of the entity to be locked.
	 */
	default void deleteByCodeVisIdx(IBusModelTableByCodeVisIdxKey key) {
		deleteByCodeVisIdx(key.getRequiredCodeVis());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSchemaDefId
	 *		@param requiredCodeVis
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaTable r where r.requiredContainerSchemaDef.requiredId = :schemaDefId and r.requiredCodeVis = :codeVis")
	void deleteBySchemaCodeVisIdx(@Param("schemaDefId") ICFKeyHash384 requiredSchemaDefId,
		@Param("codeVis") IBusModelPubSchema.CodeVisibilityEnum requiredCodeVis);

	/**
	 *	BusModelTableBySchemaCodeVisIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelTableBySchemaCodeVisIdxKey of the entity to be locked.
	 */
	default void deleteBySchemaCodeVisIdx(IBusModelTableBySchemaCodeVisIdxKey key) {
		deleteBySchemaCodeVisIdx(key.getRequiredSchemaDefId(), key.getRequiredCodeVis());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalDefSchemaId
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaTable r where r.optionalLookupDefSchema.requiredId = :defSchemaId")
	void deleteByDefSchemaIdx(@Param("defSchemaId") ICFKeyHash384 optionalDefSchemaId);

	/**
	 *	BusModelTableByDefSchemaIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelTableByDefSchemaIdxKey of the entity to be locked.
	 */
	default void deleteByDefSchemaIdx(IBusModelTableByDefSchemaIdxKey key) {
		deleteByDefSchemaIdx(key.getOptionalDefSchemaId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSchemaDefId
	 *		@param requiredName
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaTable r where r.requiredContainerSchemaDef.requiredId = :schemaDefId and r.requiredName = :name")
	void deleteByUNameIdx(@Param("schemaDefId") ICFKeyHash384 requiredSchemaDefId,
		@Param("name") String requiredName);

	/**
	 *	BusModelTableByUNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelTableByUNameIdxKey of the entity to be locked.
	 */
	default void deleteByUNameIdx(IBusModelTableByUNameIdxKey key) {
		deleteByUNameIdx(key.getRequiredSchemaDefId(), key.getRequiredName());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSchemaDefId
	 *		@param requiredTableClassCode
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaTable r where r.requiredContainerSchemaDef.requiredId = :schemaDefId and r.requiredTableClassCode = :tableClassCode")
	void deleteBySchemaCdIdx(@Param("schemaDefId") ICFKeyHash384 requiredSchemaDefId,
		@Param("tableClassCode") String requiredTableClassCode);

	/**
	 *	BusModelTableBySchemaCdIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelTableBySchemaCdIdxKey of the entity to be locked.
	 */
	default void deleteBySchemaCdIdx(IBusModelTableBySchemaCdIdxKey key) {
		deleteBySchemaCdIdx(key.getRequiredSchemaDefId(), key.getRequiredTableClassCode());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalPrimaryIndexId
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaTable r where r.optionalLookupPrimaryIndex.requiredId = :primaryIndexId")
	void deleteByPrimaryIndexIdx(@Param("primaryIndexId") ICFKeyHash384 optionalPrimaryIndexId);

	/**
	 *	BusModelTableByPrimaryIndexIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelTableByPrimaryIndexIdxKey of the entity to be locked.
	 */
	default void deleteByPrimaryIndexIdx(IBusModelTableByPrimaryIndexIdxKey key) {
		deleteByPrimaryIndexIdx(key.getOptionalPrimaryIndexId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalLookupIndexId
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaTable r where r.optionalLookupLookupIndex.requiredId = :lookupIndexId")
	void deleteByLookupIndexIdx(@Param("lookupIndexId") ICFKeyHash384 optionalLookupIndexId);

	/**
	 *	BusModelTableByLookupIndexIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelTableByLookupIndexIdxKey of the entity to be locked.
	 */
	default void deleteByLookupIndexIdx(IBusModelTableByLookupIndexIdxKey key) {
		deleteByLookupIndexIdx(key.getOptionalLookupIndexId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalAltIndexId
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaTable r where r.optionalLookupAltIndex.requiredId = :altIndexId")
	void deleteByAltIndexIdx(@Param("altIndexId") ICFKeyHash384 optionalAltIndexId);

	/**
	 *	BusModelTableByAltIndexIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelTableByAltIndexIdxKey of the entity to be locked.
	 */
	default void deleteByAltIndexIdx(IBusModelTableByAltIndexIdxKey key) {
		deleteByAltIndexIdx(key.getOptionalAltIndexId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalQualifyingTableId
	 */
	@Transactional
	@Modifying
	@Query("delete from BusModelJpaTable r where r.optionalLookupQualTable.requiredId = :qualifyingTableId")
	void deleteByQualTableIdx(@Param("qualifyingTableId") ICFKeyHash384 optionalQualifyingTableId);

	/**
	 *	BusModelTableByQualTableIdxKey based lock method for object-cored access.
	 *
	 *		@param key The BusModelTableByQualTableIdxKey of the entity to be locked.
	 */
	default void deleteByQualTableIdx(IBusModelTableByQualTableIdxKey key) {
		deleteByQualTableIdx(key.getOptionalQualifyingTableId());
	}

}
