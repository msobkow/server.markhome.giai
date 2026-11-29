// Description: Java 25 Spring JPA Repository for ToolSet

/*
 *	server.markhome.giai.GiKb
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	server.markhome.giai.gikb - Guided Intelligence Architecture Implementation v1.1.42 GiKB - Guided Intelligence Knowledge Base
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *	
 *	Licensed under the GNU General Public License, Version 3.0 or later with classpath exception, or under a Commercial License
 *	purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal
 *	requirements for your product and tool development plans, arrange payment using Canadian legal currency transfer facilities,
 *	and receive your customized Commercial License granting permission to extend and enhance the GNU GPL 3.0 or later licensed
 *	code base that comprises the Guided Intelligence Knowledge Base definition and implementation.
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

package server.markhome.giai.v1_1.gikb.gikb.jpa;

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
import server.markhome.giai.v1_1.gikb.gikb.*;

/**
 *	JpaRepository for the GiKbJpaToolSet entities defined in server.markhome.giai.v1_1.gikb.gikb.jpa.
 *	The manufactured repositories try to provide a rich, do-it-all interface to the JPA data store, with both object and argument-cored implementations of the interface defined.
 */
@Transactional(readOnly = true)
public interface GiKbJpaToolSetRepository extends JpaRepository<GiKbJpaToolSet, $implCommaIJavaOptAtomType$> {

	@Transactional
	@Modifying
	GiKbJpaToolSet save(GiKbJpaToolSet obj);

	/**
	 *	Argument-cored get database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredId
	 *
	 *		@return The retrieved entity, usually from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from GiKbJpaToolSet r where r.requiredId = :id")
	GiKbJpaToolSet get(@Param("id") short requiredId);

	// GiKbJpaToolSet specified index readers

	/**
	 *	Read an entity using the columns of the GiKbToolSetByNameIdxKey as arguments.
	 *
	 *		@param requiredName
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from GiKbJpaToolSet r where r.requiredName = :name")
	GiKbJpaToolSet findByNameIdx(@Param("name") String requiredName);

	/**
	 *	GiKbToolSetByNameIdxKey entity reader convenience method for object-cored access.
	 *
	 *		@param key The GiKbToolSetByNameIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	default GiKbJpaToolSet findByNameIdx(IGiKbToolSetByNameIdxKey key) {
		return( findByNameIdx(key.getRequiredName()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the GiKbToolSetByTool0IdxKey as arguments.
	 *
	 *		@param requiredToolId0
	 *
	 *		@return List&lt;GiKbJpaToolSet&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from GiKbJpaToolSet r where r.requiredLookupTool0.requiredId = :toolId0")
	List<GiKbJpaToolSet> findByTool0Idx(@Param("toolId0") short requiredToolId0);

	/**
	 *	GiKbToolSetByTool0IdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The GiKbToolSetByTool0IdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<GiKbJpaToolSet> findByTool0Idx(IGiKbToolSetByTool0IdxKey key) {
		return( findByTool0Idx(key.getRequiredToolId0()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the GiKbToolSetByTool1IdxKey as arguments.
	 *
	 *		@param optionalToolId1
	 *
	 *		@return List&lt;GiKbJpaToolSet&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from GiKbJpaToolSet r where r.optionalLookupTool1.requiredId = :toolId1")
	List<GiKbJpaToolSet> findByTool1Idx(@Param("toolId1") Short optionalToolId1);

	/**
	 *	GiKbToolSetByTool1IdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The GiKbToolSetByTool1IdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<GiKbJpaToolSet> findByTool1Idx(IGiKbToolSetByTool1IdxKey key) {
		return( findByTool1Idx(key.getOptionalToolId1()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the GiKbToolSetByTool2IdxKey as arguments.
	 *
	 *		@param optionalToolId2
	 *
	 *		@return List&lt;GiKbJpaToolSet&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from GiKbJpaToolSet r where r.optionalLookupTool2.requiredId = :toolId2")
	List<GiKbJpaToolSet> findByTool2Idx(@Param("toolId2") Short optionalToolId2);

	/**
	 *	GiKbToolSetByTool2IdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The GiKbToolSetByTool2IdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<GiKbJpaToolSet> findByTool2Idx(IGiKbToolSetByTool2IdxKey key) {
		return( findByTool2Idx(key.getOptionalToolId2()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the GiKbToolSetByTool3IdxKey as arguments.
	 *
	 *		@param optionalToolId3
	 *
	 *		@return List&lt;GiKbJpaToolSet&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from GiKbJpaToolSet r where r.optionalLookupTool3.requiredId = :toolId3")
	List<GiKbJpaToolSet> findByTool3Idx(@Param("toolId3") Short optionalToolId3);

	/**
	 *	GiKbToolSetByTool3IdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The GiKbToolSetByTool3IdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<GiKbJpaToolSet> findByTool3Idx(IGiKbToolSetByTool3IdxKey key) {
		return( findByTool3Idx(key.getOptionalToolId3()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the GiKbToolSetByTool4IdxKey as arguments.
	 *
	 *		@param optionalToolId4
	 *
	 *		@return List&lt;GiKbJpaToolSet&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from GiKbJpaToolSet r where r.optionalLookupTool4.requiredId = :toolId4")
	List<GiKbJpaToolSet> findByTool4Idx(@Param("toolId4") Short optionalToolId4);

	/**
	 *	GiKbToolSetByTool4IdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The GiKbToolSetByTool4IdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<GiKbJpaToolSet> findByTool4Idx(IGiKbToolSetByTool4IdxKey key) {
		return( findByTool4Idx(key.getOptionalToolId4()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the GiKbToolSetByTool5IdxKey as arguments.
	 *
	 *		@param optionalToolId5
	 *
	 *		@return List&lt;GiKbJpaToolSet&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from GiKbJpaToolSet r where r.optionalLookupTool5.requiredId = :toolId5")
	List<GiKbJpaToolSet> findByTool5Idx(@Param("toolId5") Short optionalToolId5);

	/**
	 *	GiKbToolSetByTool5IdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The GiKbToolSetByTool5IdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<GiKbJpaToolSet> findByTool5Idx(IGiKbToolSetByTool5IdxKey key) {
		return( findByTool5Idx(key.getOptionalToolId5()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the GiKbToolSetByTool6IdxKey as arguments.
	 *
	 *		@param optionalToolId6
	 *
	 *		@return List&lt;GiKbJpaToolSet&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from GiKbJpaToolSet r where r.optionalLookupTool6.requiredId = :toolId6")
	List<GiKbJpaToolSet> findByTool6Idx(@Param("toolId6") Short optionalToolId6);

	/**
	 *	GiKbToolSetByTool6IdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The GiKbToolSetByTool6IdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<GiKbJpaToolSet> findByTool6Idx(IGiKbToolSetByTool6IdxKey key) {
		return( findByTool6Idx(key.getOptionalToolId6()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the GiKbToolSetByTool7IdxKey as arguments.
	 *
	 *		@param optionalToolId7
	 *
	 *		@return List&lt;GiKbJpaToolSet&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from GiKbJpaToolSet r where r.optionalLookupTool7.requiredId = :toolId7")
	List<GiKbJpaToolSet> findByTool7Idx(@Param("toolId7") Short optionalToolId7);

	/**
	 *	GiKbToolSetByTool7IdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The GiKbToolSetByTool7IdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<GiKbJpaToolSet> findByTool7Idx(IGiKbToolSetByTool7IdxKey key) {
		return( findByTool7Idx(key.getOptionalToolId7()));
	}

	// GiKbJpaToolSet specified delete-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from GiKbJpaToolSet r where r.requiredId = :id")
	GiKbJpaToolSet lockByIdIdx(@Param("id") short requiredId);

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredName
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from GiKbJpaToolSet r where r.requiredName = :name")
	GiKbJpaToolSet lockByNameIdx(@Param("name") String requiredName);

	/**
	 *	GiKbToolSetByNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	default GiKbJpaToolSet lockByNameIdx(IGiKbToolSetByNameIdxKey key) {
		return( lockByNameIdx(key.getRequiredName()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredToolId0
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from GiKbJpaToolSet r where r.requiredLookupTool0.requiredId = :toolId0")
	List<GiKbJpaToolSet> lockByTool0Idx(@Param("toolId0") short requiredToolId0);

	/**
	 *	GiKbToolSetByTool0IdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<GiKbJpaToolSet> lockByTool0Idx(IGiKbToolSetByTool0IdxKey key) {
		return( lockByTool0Idx(key.getRequiredToolId0()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalToolId1
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from GiKbJpaToolSet r where r.optionalLookupTool1.requiredId = :toolId1")
	List<GiKbJpaToolSet> lockByTool1Idx(@Param("toolId1") Short optionalToolId1);

	/**
	 *	GiKbToolSetByTool1IdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<GiKbJpaToolSet> lockByTool1Idx(IGiKbToolSetByTool1IdxKey key) {
		return( lockByTool1Idx(key.getOptionalToolId1()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalToolId2
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from GiKbJpaToolSet r where r.optionalLookupTool2.requiredId = :toolId2")
	List<GiKbJpaToolSet> lockByTool2Idx(@Param("toolId2") Short optionalToolId2);

	/**
	 *	GiKbToolSetByTool2IdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<GiKbJpaToolSet> lockByTool2Idx(IGiKbToolSetByTool2IdxKey key) {
		return( lockByTool2Idx(key.getOptionalToolId2()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalToolId3
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from GiKbJpaToolSet r where r.optionalLookupTool3.requiredId = :toolId3")
	List<GiKbJpaToolSet> lockByTool3Idx(@Param("toolId3") Short optionalToolId3);

	/**
	 *	GiKbToolSetByTool3IdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<GiKbJpaToolSet> lockByTool3Idx(IGiKbToolSetByTool3IdxKey key) {
		return( lockByTool3Idx(key.getOptionalToolId3()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalToolId4
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from GiKbJpaToolSet r where r.optionalLookupTool4.requiredId = :toolId4")
	List<GiKbJpaToolSet> lockByTool4Idx(@Param("toolId4") Short optionalToolId4);

	/**
	 *	GiKbToolSetByTool4IdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<GiKbJpaToolSet> lockByTool4Idx(IGiKbToolSetByTool4IdxKey key) {
		return( lockByTool4Idx(key.getOptionalToolId4()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalToolId5
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from GiKbJpaToolSet r where r.optionalLookupTool5.requiredId = :toolId5")
	List<GiKbJpaToolSet> lockByTool5Idx(@Param("toolId5") Short optionalToolId5);

	/**
	 *	GiKbToolSetByTool5IdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<GiKbJpaToolSet> lockByTool5Idx(IGiKbToolSetByTool5IdxKey key) {
		return( lockByTool5Idx(key.getOptionalToolId5()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalToolId6
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from GiKbJpaToolSet r where r.optionalLookupTool6.requiredId = :toolId6")
	List<GiKbJpaToolSet> lockByTool6Idx(@Param("toolId6") Short optionalToolId6);

	/**
	 *	GiKbToolSetByTool6IdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<GiKbJpaToolSet> lockByTool6Idx(IGiKbToolSetByTool6IdxKey key) {
		return( lockByTool6Idx(key.getOptionalToolId6()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalToolId7
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from GiKbJpaToolSet r where r.optionalLookupTool7.requiredId = :toolId7")
	List<GiKbJpaToolSet> lockByTool7Idx(@Param("toolId7") Short optionalToolId7);

	/**
	 *	GiKbToolSetByTool7IdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<GiKbJpaToolSet> lockByTool7Idx(IGiKbToolSetByTool7IdxKey key) {
		return( lockByTool7Idx(key.getOptionalToolId7()));
	}

	// GiKbJpaToolSet specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredId
	 */
	@Transactional
	@Modifying
	@Query("delete from GiKbJpaToolSet r where r.requiredId = :id")
	void deleteByIdIdx(@Param("id") short requiredId);

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredName
	 */
	@Transactional
	@Modifying
	@Query("delete from GiKbJpaToolSet r where r.requiredName = :name")
	void deleteByNameIdx(@Param("name") String requiredName);

	/**
	 *	GiKbToolSetByNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The GiKbToolSetByNameIdxKey of the entity to be locked.
	 */
	default void deleteByNameIdx(IGiKbToolSetByNameIdxKey key) {
		deleteByNameIdx(key.getRequiredName());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredToolId0
	 */
	@Transactional
	@Modifying
	@Query("delete from GiKbJpaToolSet r where r.requiredLookupTool0.requiredId = :toolId0")
	void deleteByTool0Idx(@Param("toolId0") short requiredToolId0);

	/**
	 *	GiKbToolSetByTool0IdxKey based lock method for object-cored access.
	 *
	 *		@param key The GiKbToolSetByTool0IdxKey of the entity to be locked.
	 */
	default void deleteByTool0Idx(IGiKbToolSetByTool0IdxKey key) {
		deleteByTool0Idx(key.getRequiredToolId0());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalToolId1
	 */
	@Transactional
	@Modifying
	@Query("delete from GiKbJpaToolSet r where r.optionalLookupTool1.requiredId = :toolId1")
	void deleteByTool1Idx(@Param("toolId1") Short optionalToolId1);

	/**
	 *	GiKbToolSetByTool1IdxKey based lock method for object-cored access.
	 *
	 *		@param key The GiKbToolSetByTool1IdxKey of the entity to be locked.
	 */
	default void deleteByTool1Idx(IGiKbToolSetByTool1IdxKey key) {
		deleteByTool1Idx(key.getOptionalToolId1());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalToolId2
	 */
	@Transactional
	@Modifying
	@Query("delete from GiKbJpaToolSet r where r.optionalLookupTool2.requiredId = :toolId2")
	void deleteByTool2Idx(@Param("toolId2") Short optionalToolId2);

	/**
	 *	GiKbToolSetByTool2IdxKey based lock method for object-cored access.
	 *
	 *		@param key The GiKbToolSetByTool2IdxKey of the entity to be locked.
	 */
	default void deleteByTool2Idx(IGiKbToolSetByTool2IdxKey key) {
		deleteByTool2Idx(key.getOptionalToolId2());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalToolId3
	 */
	@Transactional
	@Modifying
	@Query("delete from GiKbJpaToolSet r where r.optionalLookupTool3.requiredId = :toolId3")
	void deleteByTool3Idx(@Param("toolId3") Short optionalToolId3);

	/**
	 *	GiKbToolSetByTool3IdxKey based lock method for object-cored access.
	 *
	 *		@param key The GiKbToolSetByTool3IdxKey of the entity to be locked.
	 */
	default void deleteByTool3Idx(IGiKbToolSetByTool3IdxKey key) {
		deleteByTool3Idx(key.getOptionalToolId3());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalToolId4
	 */
	@Transactional
	@Modifying
	@Query("delete from GiKbJpaToolSet r where r.optionalLookupTool4.requiredId = :toolId4")
	void deleteByTool4Idx(@Param("toolId4") Short optionalToolId4);

	/**
	 *	GiKbToolSetByTool4IdxKey based lock method for object-cored access.
	 *
	 *		@param key The GiKbToolSetByTool4IdxKey of the entity to be locked.
	 */
	default void deleteByTool4Idx(IGiKbToolSetByTool4IdxKey key) {
		deleteByTool4Idx(key.getOptionalToolId4());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalToolId5
	 */
	@Transactional
	@Modifying
	@Query("delete from GiKbJpaToolSet r where r.optionalLookupTool5.requiredId = :toolId5")
	void deleteByTool5Idx(@Param("toolId5") Short optionalToolId5);

	/**
	 *	GiKbToolSetByTool5IdxKey based lock method for object-cored access.
	 *
	 *		@param key The GiKbToolSetByTool5IdxKey of the entity to be locked.
	 */
	default void deleteByTool5Idx(IGiKbToolSetByTool5IdxKey key) {
		deleteByTool5Idx(key.getOptionalToolId5());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalToolId6
	 */
	@Transactional
	@Modifying
	@Query("delete from GiKbJpaToolSet r where r.optionalLookupTool6.requiredId = :toolId6")
	void deleteByTool6Idx(@Param("toolId6") Short optionalToolId6);

	/**
	 *	GiKbToolSetByTool6IdxKey based lock method for object-cored access.
	 *
	 *		@param key The GiKbToolSetByTool6IdxKey of the entity to be locked.
	 */
	default void deleteByTool6Idx(IGiKbToolSetByTool6IdxKey key) {
		deleteByTool6Idx(key.getOptionalToolId6());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalToolId7
	 */
	@Transactional
	@Modifying
	@Query("delete from GiKbJpaToolSet r where r.optionalLookupTool7.requiredId = :toolId7")
	void deleteByTool7Idx(@Param("toolId7") Short optionalToolId7);

	/**
	 *	GiKbToolSetByTool7IdxKey based lock method for object-cored access.
	 *
	 *		@param key The GiKbToolSetByTool7IdxKey of the entity to be locked.
	 */
	default void deleteByTool7Idx(IGiKbToolSetByTool7IdxKey key) {
		deleteByTool7Idx(key.getOptionalToolId7());
	}

}
