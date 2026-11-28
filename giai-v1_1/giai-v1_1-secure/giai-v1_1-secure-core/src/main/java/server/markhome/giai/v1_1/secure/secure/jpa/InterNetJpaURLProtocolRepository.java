// Description: Java 25 Spring JPA Repository for URLProtocol

/*
 *	server.markhome.giai.InterNet
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation Internet Essentials
 *	
 *	This file is part of Guided Intelligence Architecture Implementation.
 *	
 *	Licensed under the Apache License, Version 2.0 (the "License"); you may not use this
 *	file except in compliance with the License.  You may obtain a copy of the License at
 *	
 *	http://www.apache.org/licenses/LICENSE-2.0
 *	
 *	Guided Intelligence Architecture Implementation InterNet Essentials is distributed in
 *	the hope that it will be useful, but WITHOUT ANY WARRANTY; without even the implied
 *	warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE express or implied unless
 *	required by Canadian Software Standards or International Law or Treaties.
 *	
 */

package server.markhome.giai.v1_1.internet.internet.jpa;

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

/**
 *	JpaRepository for the InterNetJpaURLProtocol entities defined in server.markhome.giai.v1_1.secure.secure.jpa.
 *	The manufactured repositories try to provide a rich, do-it-all interface to the JPA data store, with both object and argument-cored implementations of the interface defined.
 */
@Transactional(readOnly = true)
public interface InterNetJpaURLProtocolRepository extends JpaRepository<InterNetJpaURLProtocol, $implCommaIJavaOptAtomType$> {

	@Transactional
	@Modifying
	InterNetJpaURLProtocol save(InterNetJpaURLProtocol obj);

	/**
	 *	Argument-cored get database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredURLProtocolId
	 *
	 *		@return The retrieved entity, usually from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from InterNetJpaURLProtocol r where r.requiredURLProtocolId = :uRLProtocolId")
	InterNetJpaURLProtocol get(@Param("uRLProtocolId") int requiredURLProtocolId);

	// InterNetJpaURLProtocol specified index readers

	/**
	 *	Read an entity using the columns of the InterNetURLProtocolByUNameIdxKey as arguments.
	 *
	 *		@param requiredName
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from InterNetJpaURLProtocol r where r.requiredName = :name")
	InterNetJpaURLProtocol findByUNameIdx(@Param("name") String requiredName);

	/**
	 *	InterNetURLProtocolByUNameIdxKey entity reader convenience method for object-cored access.
	 *
	 *		@param key The InterNetURLProtocolByUNameIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	default InterNetJpaURLProtocol findByUNameIdx(IInterNetURLProtocolByUNameIdxKey key) {
		return( findByUNameIdx(key.getRequiredName()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the InterNetURLProtocolByIsSecureIdxKey as arguments.
	 *
	 *		@param requiredIsSecure
	 *
	 *		@return List&lt;InterNetJpaURLProtocol&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from InterNetJpaURLProtocol r where r.requiredIsSecure = :isSecure")
	List<InterNetJpaURLProtocol> findByIsSecureIdx(@Param("isSecure") boolean requiredIsSecure);

	/**
	 *	InterNetURLProtocolByIsSecureIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The InterNetURLProtocolByIsSecureIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<InterNetJpaURLProtocol> findByIsSecureIdx(IInterNetURLProtocolByIsSecureIdxKey key) {
		return( findByIsSecureIdx(key.getRequiredIsSecure()));
	}

	// InterNetJpaURLProtocol specified delete-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredURLProtocolId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from InterNetJpaURLProtocol r where r.requiredURLProtocolId = :uRLProtocolId")
	InterNetJpaURLProtocol lockByIdIdx(@Param("uRLProtocolId") int requiredURLProtocolId);

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredName
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from InterNetJpaURLProtocol r where r.requiredName = :name")
	InterNetJpaURLProtocol lockByUNameIdx(@Param("name") String requiredName);

	/**
	 *	InterNetURLProtocolByUNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	default InterNetJpaURLProtocol lockByUNameIdx(IInterNetURLProtocolByUNameIdxKey key) {
		return( lockByUNameIdx(key.getRequiredName()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredIsSecure
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from InterNetJpaURLProtocol r where r.requiredIsSecure = :isSecure")
	List<InterNetJpaURLProtocol> lockByIsSecureIdx(@Param("isSecure") boolean requiredIsSecure);

	/**
	 *	InterNetURLProtocolByIsSecureIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<InterNetJpaURLProtocol> lockByIsSecureIdx(IInterNetURLProtocolByIsSecureIdxKey key) {
		return( lockByIsSecureIdx(key.getRequiredIsSecure()));
	}

	// InterNetJpaURLProtocol specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredURLProtocolId
	 */
	@Transactional
	@Modifying
	@Query("delete from InterNetJpaURLProtocol r where r.requiredURLProtocolId = :uRLProtocolId")
	void deleteByIdIdx(@Param("uRLProtocolId") int requiredURLProtocolId);

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredName
	 */
	@Transactional
	@Modifying
	@Query("delete from InterNetJpaURLProtocol r where r.requiredName = :name")
	void deleteByUNameIdx(@Param("name") String requiredName);

	/**
	 *	InterNetURLProtocolByUNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The InterNetURLProtocolByUNameIdxKey of the entity to be locked.
	 */
	default void deleteByUNameIdx(IInterNetURLProtocolByUNameIdxKey key) {
		deleteByUNameIdx(key.getRequiredName());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredIsSecure
	 */
	@Transactional
	@Modifying
	@Query("delete from InterNetJpaURLProtocol r where r.requiredIsSecure = :isSecure")
	void deleteByIsSecureIdx(@Param("isSecure") boolean requiredIsSecure);

	/**
	 *	InterNetURLProtocolByIsSecureIdxKey based lock method for object-cored access.
	 *
	 *		@param key The InterNetURLProtocolByIsSecureIdxKey of the entity to be locked.
	 */
	default void deleteByIsSecureIdx(IInterNetURLProtocolByIsSecureIdxKey key) {
		deleteByIsSecureIdx(key.getRequiredIsSecure());
	}

}
