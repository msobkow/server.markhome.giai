// Description: Java 25 Spring JPA Repository for HostNode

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
 *	JpaRepository for the GiKbJpaHostNode entities defined in server.markhome.giai.v1_1.gikb.gikb.jpa.
 *	The manufactured repositories try to provide a rich, do-it-all interface to the JPA data store, with both object and argument-cored implementations of the interface defined.
 */
@Transactional(readOnly = true)
public interface GiKbJpaHostNodeRepository extends JpaRepository<GiKbJpaHostNode, GiKbJpaHostNodePKey> {

	@Transactional
	@Modifying
	GiKbJpaHostNode save(GiKbJpaHostNode obj);

	/**
	 *	Argument-cored get database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredClusterId
	 *		@param requiredHostNodeId
	 *
	 *		@return The retrieved entity, usually from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from GiKbJpaHostNode r where r.requiredContainerCluster.requiredId = :clusterId and r.pkey.requiredHostNodeId = :hostNodeId")
	GiKbJpaHostNode get(@Param("clusterId") long requiredClusterId,
		@Param("hostNodeId") long requiredHostNodeId);

	/**
	 *	GiKbHostNodePKey based read method for object-cored access.
	 *
	 *		@param key The key of the entity to be read.
	 *
	 *		@return The entity read, usually from the JPA cache, or null if no such entity exists.
	 */
	default GiKbJpaHostNode get(IGiKbHostNodePKey key) {
		return( get(key.getRequiredClusterId(), key.getRequiredHostNodeId()));
	}

	// GiKbJpaHostNode specified index readers

	/**
	 *	Read zero or more entities into a List using the columns of the GiKbHostNodeByClusterIdxKey as arguments.
	 *
	 *		@param requiredClusterId
	 *
	 *		@return List&lt;GiKbJpaHostNode&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from GiKbJpaHostNode r where r.requiredContainerCluster.requiredId = :clusterId")
	List<GiKbJpaHostNode> findByClusterIdx(@Param("clusterId") long requiredClusterId);

	/**
	 *	GiKbHostNodeByClusterIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The GiKbHostNodeByClusterIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<GiKbJpaHostNode> findByClusterIdx(IGiKbHostNodeByClusterIdxKey key) {
		return( findByClusterIdx(key.getRequiredClusterId()));
	}

	/**
	 *	Read an entity using the columns of the GiKbHostNodeByUDescrIdxKey as arguments.
	 *
	 *		@param requiredClusterId
	 *		@param requiredDescription
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from GiKbJpaHostNode r where r.requiredContainerCluster.requiredId = :clusterId and r.requiredDescription = :description")
	GiKbJpaHostNode findByUDescrIdx(@Param("clusterId") long requiredClusterId,
		@Param("description") String requiredDescription);

	/**
	 *	GiKbHostNodeByUDescrIdxKey entity reader convenience method for object-cored access.
	 *
	 *		@param key The GiKbHostNodeByUDescrIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	default GiKbJpaHostNode findByUDescrIdx(IGiKbHostNodeByUDescrIdxKey key) {
		return( findByUDescrIdx(key.getRequiredClusterId(), key.getRequiredDescription()));
	}

	/**
	 *	Read an entity using the columns of the GiKbHostNodeByHostNameIdxKey as arguments.
	 *
	 *		@param requiredClusterId
	 *		@param requiredHostName
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from GiKbJpaHostNode r where r.requiredContainerCluster.requiredId = :clusterId and r.requiredHostName = :hostName")
	GiKbJpaHostNode findByHostNameIdx(@Param("clusterId") long requiredClusterId,
		@Param("hostName") String requiredHostName);

	/**
	 *	GiKbHostNodeByHostNameIdxKey entity reader convenience method for object-cored access.
	 *
	 *		@param key The GiKbHostNodeByHostNameIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	default GiKbJpaHostNode findByHostNameIdx(IGiKbHostNodeByHostNameIdxKey key) {
		return( findByHostNameIdx(key.getRequiredClusterId(), key.getRequiredHostName()));
	}

	// GiKbJpaHostNode specified delete-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *		@param requiredHostNodeId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from GiKbJpaHostNode r where r.requiredContainerCluster.requiredId = :clusterId and r.pkey.requiredHostNodeId = :hostNodeId")
	GiKbJpaHostNode lockByIdIdx(@Param("clusterId") long requiredClusterId,
		@Param("hostNodeId") long requiredHostNodeId);

	/**
	 *	GiKbHostNodeByIdIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	default GiKbJpaHostNode lockByIdIdx(IGiKbHostNodePKey key) {
		return( lockByIdIdx(key.getRequiredClusterId(), key.getRequiredHostNodeId()));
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
	@Query("select r from GiKbJpaHostNode r where r.requiredContainerCluster.requiredId = :clusterId")
	List<GiKbJpaHostNode> lockByClusterIdx(@Param("clusterId") long requiredClusterId);

	/**
	 *	GiKbHostNodeByClusterIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<GiKbJpaHostNode> lockByClusterIdx(IGiKbHostNodeByClusterIdxKey key) {
		return( lockByClusterIdx(key.getRequiredClusterId()));
	}

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *		@param requiredDescription
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from GiKbJpaHostNode r where r.requiredContainerCluster.requiredId = :clusterId and r.requiredDescription = :description")
	GiKbJpaHostNode lockByUDescrIdx(@Param("clusterId") long requiredClusterId,
		@Param("description") String requiredDescription);

	/**
	 *	GiKbHostNodeByUDescrIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	default GiKbJpaHostNode lockByUDescrIdx(IGiKbHostNodeByUDescrIdxKey key) {
		return( lockByUDescrIdx(key.getRequiredClusterId(), key.getRequiredDescription()));
	}

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *		@param requiredHostName
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from GiKbJpaHostNode r where r.requiredContainerCluster.requiredId = :clusterId and r.requiredHostName = :hostName")
	GiKbJpaHostNode lockByHostNameIdx(@Param("clusterId") long requiredClusterId,
		@Param("hostName") String requiredHostName);

	/**
	 *	GiKbHostNodeByHostNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	default GiKbJpaHostNode lockByHostNameIdx(IGiKbHostNodeByHostNameIdxKey key) {
		return( lockByHostNameIdx(key.getRequiredClusterId(), key.getRequiredHostName()));
	}

	// GiKbJpaHostNode specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *		@param requiredHostNodeId
	 */
	@Transactional
	@Modifying
	@Query("delete from GiKbJpaHostNode r where r.requiredContainerCluster.requiredId = :clusterId and r.pkey.requiredHostNodeId = :hostNodeId")
	void deleteByIdIdx(@Param("clusterId") long requiredClusterId,
		@Param("hostNodeId") long requiredHostNodeId);

	/**
	 *	GiKbHostNodeByIdIdxKey based lock method for object-cored access.
	 *
	 *		@param key The GiKbHostNodeByIdIdxKey of the entity to be locked.
	 */
	default void deleteByIdIdx(IGiKbHostNodePKey key) {
		deleteByIdIdx(key.getRequiredClusterId(), key.getRequiredHostNodeId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 */
	@Transactional
	@Modifying
	@Query("delete from GiKbJpaHostNode r where r.requiredContainerCluster.requiredId = :clusterId")
	void deleteByClusterIdx(@Param("clusterId") long requiredClusterId);

	/**
	 *	GiKbHostNodeByClusterIdxKey based lock method for object-cored access.
	 *
	 *		@param key The GiKbHostNodeByClusterIdxKey of the entity to be locked.
	 */
	default void deleteByClusterIdx(IGiKbHostNodeByClusterIdxKey key) {
		deleteByClusterIdx(key.getRequiredClusterId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *		@param requiredDescription
	 */
	@Transactional
	@Modifying
	@Query("delete from GiKbJpaHostNode r where r.requiredContainerCluster.requiredId = :clusterId and r.requiredDescription = :description")
	void deleteByUDescrIdx(@Param("clusterId") long requiredClusterId,
		@Param("description") String requiredDescription);

	/**
	 *	GiKbHostNodeByUDescrIdxKey based lock method for object-cored access.
	 *
	 *		@param key The GiKbHostNodeByUDescrIdxKey of the entity to be locked.
	 */
	default void deleteByUDescrIdx(IGiKbHostNodeByUDescrIdxKey key) {
		deleteByUDescrIdx(key.getRequiredClusterId(), key.getRequiredDescription());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *		@param requiredHostName
	 */
	@Transactional
	@Modifying
	@Query("delete from GiKbJpaHostNode r where r.requiredContainerCluster.requiredId = :clusterId and r.requiredHostName = :hostName")
	void deleteByHostNameIdx(@Param("clusterId") long requiredClusterId,
		@Param("hostName") String requiredHostName);

	/**
	 *	GiKbHostNodeByHostNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The GiKbHostNodeByHostNameIdxKey of the entity to be locked.
	 */
	default void deleteByHostNameIdx(IGiKbHostNodeByHostNameIdxKey key) {
		deleteByHostNameIdx(key.getRequiredClusterId(), key.getRequiredHostName());
	}

}
