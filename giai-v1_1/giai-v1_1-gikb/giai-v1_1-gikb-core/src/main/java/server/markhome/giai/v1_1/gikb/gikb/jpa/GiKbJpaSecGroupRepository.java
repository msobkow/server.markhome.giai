// Description: Java 25 Spring JPA Repository for SecGroup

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
 *	JpaRepository for the GiKbJpaSecGroup entities defined in server.markhome.giai.v1_1.gikb.gikb.jpa.
 *	The manufactured repositories try to provide a rich, do-it-all interface to the JPA data store, with both object and argument-cored implementations of the interface defined.
 */
@Transactional(readOnly = true)
public interface GiKbJpaSecGroupRepository extends JpaRepository<GiKbJpaSecGroup, GiKbJpaSecGroupPKey> {

	@Transactional
	@Modifying
	GiKbJpaSecGroup save(GiKbJpaSecGroup obj);

	/**
	 *	Argument-cored get database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredClusterId
	 *		@param requiredSecGroupId
	 *
	 *		@return The retrieved entity, usually from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from GiKbJpaSecGroup r where r.requiredContainerCluster.requiredId = :clusterId and r.pkey.requiredSecGroupId = :secGroupId")
	GiKbJpaSecGroup get(@Param("clusterId") long requiredClusterId,
		@Param("secGroupId") int requiredSecGroupId);

	/**
	 *	GiKbSecGroupPKey based read method for object-cored access.
	 *
	 *		@param key The key of the entity to be read.
	 *
	 *		@return The entity read, usually from the JPA cache, or null if no such entity exists.
	 */
	default GiKbJpaSecGroup get(IGiKbSecGroupPKey key) {
		return( get(key.getRequiredClusterId(), key.getRequiredSecGroupId()));
	}

	// GiKbJpaSecGroup specified index readers

	/**
	 *	Read zero or more entities into a List using the columns of the GiKbSecGroupByClusterIdxKey as arguments.
	 *
	 *		@param requiredClusterId
	 *
	 *		@return List&lt;GiKbJpaSecGroup&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from GiKbJpaSecGroup r where r.requiredContainerCluster.requiredId = :clusterId")
	List<GiKbJpaSecGroup> findByClusterIdx(@Param("clusterId") long requiredClusterId);

	/**
	 *	GiKbSecGroupByClusterIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The GiKbSecGroupByClusterIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<GiKbJpaSecGroup> findByClusterIdx(IGiKbSecGroupByClusterIdxKey key) {
		return( findByClusterIdx(key.getRequiredClusterId()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the GiKbSecGroupByClusterVisIdxKey as arguments.
	 *
	 *		@param requiredClusterId
	 *		@param requiredIsVisible
	 *
	 *		@return List&lt;GiKbJpaSecGroup&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from GiKbJpaSecGroup r where r.requiredContainerCluster.requiredId = :clusterId and r.requiredIsVisible = :isVisible")
	List<GiKbJpaSecGroup> findByClusterVisIdx(@Param("clusterId") long requiredClusterId,
		@Param("isVisible") boolean requiredIsVisible);

	/**
	 *	GiKbSecGroupByClusterVisIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The GiKbSecGroupByClusterVisIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<GiKbJpaSecGroup> findByClusterVisIdx(IGiKbSecGroupByClusterVisIdxKey key) {
		return( findByClusterVisIdx(key.getRequiredClusterId(), key.getRequiredIsVisible()));
	}

	/**
	 *	Read an entity using the columns of the GiKbSecGroupByUNameIdxKey as arguments.
	 *
	 *		@param requiredClusterId
	 *		@param requiredName
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from GiKbJpaSecGroup r where r.requiredContainerCluster.requiredId = :clusterId and r.requiredName = :name")
	GiKbJpaSecGroup findByUNameIdx(@Param("clusterId") long requiredClusterId,
		@Param("name") String requiredName);

	/**
	 *	GiKbSecGroupByUNameIdxKey entity reader convenience method for object-cored access.
	 *
	 *		@param key The GiKbSecGroupByUNameIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	default GiKbJpaSecGroup findByUNameIdx(IGiKbSecGroupByUNameIdxKey key) {
		return( findByUNameIdx(key.getRequiredClusterId(), key.getRequiredName()));
	}

	// GiKbJpaSecGroup specified delete-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *		@param requiredSecGroupId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from GiKbJpaSecGroup r where r.requiredContainerCluster.requiredId = :clusterId and r.pkey.requiredSecGroupId = :secGroupId")
	GiKbJpaSecGroup lockByIdIdx(@Param("clusterId") long requiredClusterId,
		@Param("secGroupId") int requiredSecGroupId);

	/**
	 *	GiKbSecGroupByIdIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	default GiKbJpaSecGroup lockByIdIdx(IGiKbSecGroupPKey key) {
		return( lockByIdIdx(key.getRequiredClusterId(), key.getRequiredSecGroupId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from GiKbJpaSecGroup r where r.requiredContainerCluster.requiredId = :clusterId")
	List<GiKbJpaSecGroup> lockByClusterIdx(@Param("clusterId") long requiredClusterId);

	/**
	 *	GiKbSecGroupByClusterIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<GiKbJpaSecGroup> lockByClusterIdx(IGiKbSecGroupByClusterIdxKey key) {
		return( lockByClusterIdx(key.getRequiredClusterId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *		@param requiredIsVisible
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from GiKbJpaSecGroup r where r.requiredContainerCluster.requiredId = :clusterId and r.requiredIsVisible = :isVisible")
	List<GiKbJpaSecGroup> lockByClusterVisIdx(@Param("clusterId") long requiredClusterId,
		@Param("isVisible") boolean requiredIsVisible);

	/**
	 *	GiKbSecGroupByClusterVisIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<GiKbJpaSecGroup> lockByClusterVisIdx(IGiKbSecGroupByClusterVisIdxKey key) {
		return( lockByClusterVisIdx(key.getRequiredClusterId(), key.getRequiredIsVisible()));
	}

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *		@param requiredName
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from GiKbJpaSecGroup r where r.requiredContainerCluster.requiredId = :clusterId and r.requiredName = :name")
	GiKbJpaSecGroup lockByUNameIdx(@Param("clusterId") long requiredClusterId,
		@Param("name") String requiredName);

	/**
	 *	GiKbSecGroupByUNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	default GiKbJpaSecGroup lockByUNameIdx(IGiKbSecGroupByUNameIdxKey key) {
		return( lockByUNameIdx(key.getRequiredClusterId(), key.getRequiredName()));
	}

	// GiKbJpaSecGroup specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *		@param requiredSecGroupId
	 */
	@Transactional
	@Modifying
	@Query("delete from GiKbJpaSecGroup r where r.requiredContainerCluster.requiredId = :clusterId and r.pkey.requiredSecGroupId = :secGroupId")
	void deleteByIdIdx(@Param("clusterId") long requiredClusterId,
		@Param("secGroupId") int requiredSecGroupId);

	/**
	 *	GiKbSecGroupByIdIdxKey based lock method for object-cored access.
	 *
	 *		@param key The GiKbSecGroupByIdIdxKey of the entity to be locked.
	 */
	default void deleteByIdIdx(IGiKbSecGroupPKey key) {
		deleteByIdIdx(key.getRequiredClusterId(), key.getRequiredSecGroupId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 */
	@Transactional
	@Modifying
	@Query("delete from GiKbJpaSecGroup r where r.requiredContainerCluster.requiredId = :clusterId")
	void deleteByClusterIdx(@Param("clusterId") long requiredClusterId);

	/**
	 *	GiKbSecGroupByClusterIdxKey based lock method for object-cored access.
	 *
	 *		@param key The GiKbSecGroupByClusterIdxKey of the entity to be locked.
	 */
	default void deleteByClusterIdx(IGiKbSecGroupByClusterIdxKey key) {
		deleteByClusterIdx(key.getRequiredClusterId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *		@param requiredIsVisible
	 */
	@Transactional
	@Modifying
	@Query("delete from GiKbJpaSecGroup r where r.requiredContainerCluster.requiredId = :clusterId and r.requiredIsVisible = :isVisible")
	void deleteByClusterVisIdx(@Param("clusterId") long requiredClusterId,
		@Param("isVisible") boolean requiredIsVisible);

	/**
	 *	GiKbSecGroupByClusterVisIdxKey based lock method for object-cored access.
	 *
	 *		@param key The GiKbSecGroupByClusterVisIdxKey of the entity to be locked.
	 */
	default void deleteByClusterVisIdx(IGiKbSecGroupByClusterVisIdxKey key) {
		deleteByClusterVisIdx(key.getRequiredClusterId(), key.getRequiredIsVisible());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *		@param requiredName
	 */
	@Transactional
	@Modifying
	@Query("delete from GiKbJpaSecGroup r where r.requiredContainerCluster.requiredId = :clusterId and r.requiredName = :name")
	void deleteByUNameIdx(@Param("clusterId") long requiredClusterId,
		@Param("name") String requiredName);

	/**
	 *	GiKbSecGroupByUNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The GiKbSecGroupByUNameIdxKey of the entity to be locked.
	 */
	default void deleteByUNameIdx(IGiKbSecGroupByUNameIdxKey key) {
		deleteByUNameIdx(key.getRequiredClusterId(), key.getRequiredName());
	}

}
