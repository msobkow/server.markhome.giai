// Description: Java 25 Spring JPA Repository for SecApp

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
 *	JpaRepository for the GiKbJpaSecApp entities defined in server.markhome.giai.v1_1.gikb.gikb.jpa.
 *	The manufactured repositories try to provide a rich, do-it-all interface to the JPA data store, with both object and argument-cored implementations of the interface defined.
 */
@Transactional(readOnly = true)
public interface GiKbJpaSecAppRepository extends JpaRepository<GiKbJpaSecApp, GiKbJpaSecAppPKey> {

	@Transactional
	@Modifying
	GiKbJpaSecApp save(GiKbJpaSecApp obj);

	/**
	 *	Argument-cored get database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredClusterId
	 *		@param requiredSecAppId
	 *
	 *		@return The retrieved entity, usually from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from GiKbJpaSecApp r where r.requiredContainerCluster.requiredId = :clusterId and r.pkey.requiredSecAppId = :secAppId")
	GiKbJpaSecApp get(@Param("clusterId") long requiredClusterId,
		@Param("secAppId") int requiredSecAppId);

	/**
	 *	GiKbSecAppPKey based read method for object-cored access.
	 *
	 *		@param key The key of the entity to be read.
	 *
	 *		@return The entity read, usually from the JPA cache, or null if no such entity exists.
	 */
	default GiKbJpaSecApp get(IGiKbSecAppPKey key) {
		return( get(key.getRequiredClusterId(), key.getRequiredSecAppId()));
	}

	// GiKbJpaSecApp specified index readers

	/**
	 *	Read zero or more entities into a List using the columns of the GiKbSecAppByClusterIdxKey as arguments.
	 *
	 *		@param requiredClusterId
	 *
	 *		@return List&lt;GiKbJpaSecApp&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from GiKbJpaSecApp r where r.requiredContainerCluster.requiredId = :clusterId")
	List<GiKbJpaSecApp> findByClusterIdx(@Param("clusterId") long requiredClusterId);

	/**
	 *	GiKbSecAppByClusterIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The GiKbSecAppByClusterIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<GiKbJpaSecApp> findByClusterIdx(IGiKbSecAppByClusterIdxKey key) {
		return( findByClusterIdx(key.getRequiredClusterId()));
	}

	/**
	 *	Read an entity using the columns of the GiKbSecAppByUJEEMountIdxKey as arguments.
	 *
	 *		@param requiredClusterId
	 *		@param requiredJEEMountName
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from GiKbJpaSecApp r where r.requiredContainerCluster.requiredId = :clusterId and r.requiredJEEMountName = :jEEMountName")
	GiKbJpaSecApp findByUJEEMountIdx(@Param("clusterId") long requiredClusterId,
		@Param("jEEMountName") String requiredJEEMountName);

	/**
	 *	GiKbSecAppByUJEEMountIdxKey entity reader convenience method for object-cored access.
	 *
	 *		@param key The GiKbSecAppByUJEEMountIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	default GiKbJpaSecApp findByUJEEMountIdx(IGiKbSecAppByUJEEMountIdxKey key) {
		return( findByUJEEMountIdx(key.getRequiredClusterId(), key.getRequiredJEEMountName()));
	}

	// GiKbJpaSecApp specified delete-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *		@param requiredSecAppId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from GiKbJpaSecApp r where r.requiredContainerCluster.requiredId = :clusterId and r.pkey.requiredSecAppId = :secAppId")
	GiKbJpaSecApp lockByIdIdx(@Param("clusterId") long requiredClusterId,
		@Param("secAppId") int requiredSecAppId);

	/**
	 *	GiKbSecAppByIdIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	default GiKbJpaSecApp lockByIdIdx(IGiKbSecAppPKey key) {
		return( lockByIdIdx(key.getRequiredClusterId(), key.getRequiredSecAppId()));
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
	@Query("select r from GiKbJpaSecApp r where r.requiredContainerCluster.requiredId = :clusterId")
	List<GiKbJpaSecApp> lockByClusterIdx(@Param("clusterId") long requiredClusterId);

	/**
	 *	GiKbSecAppByClusterIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<GiKbJpaSecApp> lockByClusterIdx(IGiKbSecAppByClusterIdxKey key) {
		return( lockByClusterIdx(key.getRequiredClusterId()));
	}

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *		@param requiredJEEMountName
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from GiKbJpaSecApp r where r.requiredContainerCluster.requiredId = :clusterId and r.requiredJEEMountName = :jEEMountName")
	GiKbJpaSecApp lockByUJEEMountIdx(@Param("clusterId") long requiredClusterId,
		@Param("jEEMountName") String requiredJEEMountName);

	/**
	 *	GiKbSecAppByUJEEMountIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	default GiKbJpaSecApp lockByUJEEMountIdx(IGiKbSecAppByUJEEMountIdxKey key) {
		return( lockByUJEEMountIdx(key.getRequiredClusterId(), key.getRequiredJEEMountName()));
	}

	// GiKbJpaSecApp specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *		@param requiredSecAppId
	 */
	@Transactional
	@Modifying
	@Query("delete from GiKbJpaSecApp r where r.requiredContainerCluster.requiredId = :clusterId and r.pkey.requiredSecAppId = :secAppId")
	void deleteByIdIdx(@Param("clusterId") long requiredClusterId,
		@Param("secAppId") int requiredSecAppId);

	/**
	 *	GiKbSecAppByIdIdxKey based lock method for object-cored access.
	 *
	 *		@param key The GiKbSecAppByIdIdxKey of the entity to be locked.
	 */
	default void deleteByIdIdx(IGiKbSecAppPKey key) {
		deleteByIdIdx(key.getRequiredClusterId(), key.getRequiredSecAppId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 */
	@Transactional
	@Modifying
	@Query("delete from GiKbJpaSecApp r where r.requiredContainerCluster.requiredId = :clusterId")
	void deleteByClusterIdx(@Param("clusterId") long requiredClusterId);

	/**
	 *	GiKbSecAppByClusterIdxKey based lock method for object-cored access.
	 *
	 *		@param key The GiKbSecAppByClusterIdxKey of the entity to be locked.
	 */
	default void deleteByClusterIdx(IGiKbSecAppByClusterIdxKey key) {
		deleteByClusterIdx(key.getRequiredClusterId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *		@param requiredJEEMountName
	 */
	@Transactional
	@Modifying
	@Query("delete from GiKbJpaSecApp r where r.requiredContainerCluster.requiredId = :clusterId and r.requiredJEEMountName = :jEEMountName")
	void deleteByUJEEMountIdx(@Param("clusterId") long requiredClusterId,
		@Param("jEEMountName") String requiredJEEMountName);

	/**
	 *	GiKbSecAppByUJEEMountIdxKey based lock method for object-cored access.
	 *
	 *		@param key The GiKbSecAppByUJEEMountIdxKey of the entity to be locked.
	 */
	default void deleteByUJEEMountIdx(IGiKbSecAppByUJEEMountIdxKey key) {
		deleteByUJEEMountIdx(key.getRequiredClusterId(), key.getRequiredJEEMountName());
	}

}
