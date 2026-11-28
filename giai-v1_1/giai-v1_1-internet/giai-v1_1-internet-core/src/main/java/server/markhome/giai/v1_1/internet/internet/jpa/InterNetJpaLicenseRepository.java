// Description: Java 25 Spring JPA Repository for License

/*
 *	server.markhome.giai.BusModel
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model
 *	
 *	Copyright 2016-2027 Mark Stephen Sobkow
 *	
 *	This file is part of the Yorkton Code Fractal Business Model.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model
 *	is available under dual commercial license from Mark Stephen Sobkow, or under the terms
 *	of the GNU General Public License, Version 3 or later with classpath exception.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model is
 *	free software: you can redistribute it and/or modify it under the terms of the GNU General
 *	Public License as published by the Free Software Foundation, either version 3 of the License, or
 *	(at your option) any later version.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model is
 *	distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY; without even
 *	the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE express or
 *	implied unless required by Canadian Software Standards or International Law and Treaties.
 *	
 *	You should have received a copy of the GNU General Public License along with
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model.
 *	If not, see https://www.gnu.org/licenses/.
 *	
 *	If you wish to modify and use this code without publishing your changes, or integrate
 *	it with proprietary code, please contact Mark Stephen Sobkow for a commercial license
 *	at mark.sobkow@gmail.com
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
import server.markhome.giai.v1_1.internet.internet.*;

/**
 *	JpaRepository for the InterNetJpaLicense entities defined in server.markhome.giai.v1_1.internet.internet.jpa.
 *	The manufactured repositories try to provide a rich, do-it-all interface to the JPA data store, with both object and argument-cored implementations of the interface defined.
 */
@Transactional(readOnly = true)
public interface InterNetJpaLicenseRepository extends JpaRepository<InterNetJpaLicense, $implCommaIJavaOptAtomType$> {

	@Transactional
	@Modifying
	InterNetJpaLicense save(InterNetJpaLicense obj);

	/**
	 *	Argument-cored get database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredId
	 *
	 *		@return The retrieved entity, usually from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from InterNetJpaLicense r where r.requiredId = :id")
	InterNetJpaLicense get(@Param("id") ICFKeyHash256 requiredId);

	// InterNetJpaLicense specified index readers

	/**
	 *	Read zero or more entities into a List using the columns of the InterNetLicenseByLicnTenantIdxKey as arguments.
	 *
	 *		@param requiredTenantId
	 *
	 *		@return List&lt;InterNetJpaLicense&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from InterNetJpaLicense r where r.requiredTenantId = :tenantId")
	List<InterNetJpaLicense> findByLicnTenantIdx(@Param("tenantId") ICFKeyHash256 requiredTenantId);

	/**
	 *	InterNetLicenseByLicnTenantIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The InterNetLicenseByLicnTenantIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<InterNetJpaLicense> findByLicnTenantIdx(IInterNetLicenseByLicnTenantIdxKey key) {
		return( findByLicnTenantIdx(key.getRequiredTenantId()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the InterNetLicenseByDomainIdxKey as arguments.
	 *
	 *		@param requiredTopDomainId
	 *
	 *		@return List&lt;InterNetJpaLicense&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from InterNetJpaLicense r where r.requiredContainerTopDomain.requiredId = :topDomainId")
	List<InterNetJpaLicense> findByDomainIdx(@Param("topDomainId") ICFKeyHash256 requiredTopDomainId);

	/**
	 *	InterNetLicenseByDomainIdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The InterNetLicenseByDomainIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<InterNetJpaLicense> findByDomainIdx(IInterNetLicenseByDomainIdxKey key) {
		return( findByDomainIdx(key.getRequiredTopDomainId()));
	}

	/**
	 *	Read an entity using the columns of the InterNetLicenseByUNameIdxKey as arguments.
	 *
	 *		@param requiredTopDomainId
	 *		@param requiredName
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from InterNetJpaLicense r where r.requiredContainerTopDomain.requiredId = :topDomainId and r.requiredName = :name")
	InterNetJpaLicense findByUNameIdx(@Param("topDomainId") ICFKeyHash256 requiredTopDomainId,
		@Param("name") String requiredName);

	/**
	 *	InterNetLicenseByUNameIdxKey entity reader convenience method for object-cored access.
	 *
	 *		@param key The InterNetLicenseByUNameIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	default InterNetJpaLicense findByUNameIdx(IInterNetLicenseByUNameIdxKey key) {
		return( findByUNameIdx(key.getRequiredTopDomainId(), key.getRequiredName()));
	}

	// InterNetJpaLicense specified delete-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from InterNetJpaLicense r where r.requiredId = :id")
	InterNetJpaLicense lockByIdIdx(@Param("id") ICFKeyHash256 requiredId);

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from InterNetJpaLicense r where r.requiredTenantId = :tenantId")
	List<InterNetJpaLicense> lockByLicnTenantIdx(@Param("tenantId") ICFKeyHash256 requiredTenantId);

	/**
	 *	InterNetLicenseByLicnTenantIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<InterNetJpaLicense> lockByLicnTenantIdx(IInterNetLicenseByLicnTenantIdxKey key) {
		return( lockByLicnTenantIdx(key.getRequiredTenantId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTopDomainId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from InterNetJpaLicense r where r.requiredContainerTopDomain.requiredId = :topDomainId")
	List<InterNetJpaLicense> lockByDomainIdx(@Param("topDomainId") ICFKeyHash256 requiredTopDomainId);

	/**
	 *	InterNetLicenseByDomainIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<InterNetJpaLicense> lockByDomainIdx(IInterNetLicenseByDomainIdxKey key) {
		return( lockByDomainIdx(key.getRequiredTopDomainId()));
	}

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTopDomainId
	 *		@param requiredName
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from InterNetJpaLicense r where r.requiredContainerTopDomain.requiredId = :topDomainId and r.requiredName = :name")
	InterNetJpaLicense lockByUNameIdx(@Param("topDomainId") ICFKeyHash256 requiredTopDomainId,
		@Param("name") String requiredName);

	/**
	 *	InterNetLicenseByUNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	default InterNetJpaLicense lockByUNameIdx(IInterNetLicenseByUNameIdxKey key) {
		return( lockByUNameIdx(key.getRequiredTopDomainId(), key.getRequiredName()));
	}

	// InterNetJpaLicense specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredId
	 */
	@Transactional
	@Modifying
	@Query("delete from InterNetJpaLicense r where r.requiredId = :id")
	void deleteByIdIdx(@Param("id") ICFKeyHash256 requiredId);

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 */
	@Transactional
	@Modifying
	@Query("delete from InterNetJpaLicense r where r.requiredTenantId = :tenantId")
	void deleteByLicnTenantIdx(@Param("tenantId") ICFKeyHash256 requiredTenantId);

	/**
	 *	InterNetLicenseByLicnTenantIdxKey based lock method for object-cored access.
	 *
	 *		@param key The InterNetLicenseByLicnTenantIdxKey of the entity to be locked.
	 */
	default void deleteByLicnTenantIdx(IInterNetLicenseByLicnTenantIdxKey key) {
		deleteByLicnTenantIdx(key.getRequiredTenantId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTopDomainId
	 */
	@Transactional
	@Modifying
	@Query("delete from InterNetJpaLicense r where r.requiredContainerTopDomain.requiredId = :topDomainId")
	void deleteByDomainIdx(@Param("topDomainId") ICFKeyHash256 requiredTopDomainId);

	/**
	 *	InterNetLicenseByDomainIdxKey based lock method for object-cored access.
	 *
	 *		@param key The InterNetLicenseByDomainIdxKey of the entity to be locked.
	 */
	default void deleteByDomainIdx(IInterNetLicenseByDomainIdxKey key) {
		deleteByDomainIdx(key.getRequiredTopDomainId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTopDomainId
	 *		@param requiredName
	 */
	@Transactional
	@Modifying
	@Query("delete from InterNetJpaLicense r where r.requiredContainerTopDomain.requiredId = :topDomainId and r.requiredName = :name")
	void deleteByUNameIdx(@Param("topDomainId") ICFKeyHash256 requiredTopDomainId,
		@Param("name") String requiredName);

	/**
	 *	InterNetLicenseByUNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The InterNetLicenseByUNameIdxKey of the entity to be locked.
	 */
	default void deleteByUNameIdx(IInterNetLicenseByUNameIdxKey key) {
		deleteByUNameIdx(key.getRequiredTopDomainId(), key.getRequiredName());
	}

}
