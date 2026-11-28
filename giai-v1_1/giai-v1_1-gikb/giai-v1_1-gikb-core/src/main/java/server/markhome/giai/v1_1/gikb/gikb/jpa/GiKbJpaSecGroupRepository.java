// Description: Java 25 Spring JPA Repository for SecGroup

/*
 *	server.markhome.giai.GiKb
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation 1.1 Fractal GiKb
 *	
 *	Copyright 2016-2027 Mark Stephen Sobkow
 *	
 *	This file is part of the Guided Intelligence Architecture Implementation 1.1 Fractal GiKb.
 *	
 *	Guided Intelligence Architecture Implementation Fractal GiKb is available under dual commercial
 *	license from Mark Stephen Sobkow, or under the terms of the GNU General Public License, Version 3
 *	or later with classpath exception.
 *	
 *	Yorkton Code Fractal GiKb is free software: you can redistribute it and/or
 *	modify it under the terms of the GNU General Public License as published by the Free
 *	Software Foundation, either version 3 of the License, or (at your option) any later version.
 *	
 *	Guided Intelligence Architecture Implementation Fractal GiKb is distributed in the hope that it will be useful,
 *	but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A
 *	PARTICULAR PURPOSE express or implied unless required by Canadian Software Standards or
 *	International Law and Treaties.
 *	
 *	You should have received a copy of the GNU General Public License along with
 *	Guided Intelligence Architecture Implementation Fractal GiKb.  If not, see https://www.gnu.org/licenses/.
 *	
 *	If you wish to modify and use this code without publishing your changes,
 *	or integrate it with proprietary code, please contact Mark Stephen Sobkow
 *	for a commercial license at mark.sobkow@gmail.com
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
