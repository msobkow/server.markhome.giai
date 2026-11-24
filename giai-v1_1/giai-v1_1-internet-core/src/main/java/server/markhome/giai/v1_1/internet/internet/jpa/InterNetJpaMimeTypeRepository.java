// Description: Java 25 Spring JPA Repository for MimeType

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
 *	JpaRepository for the InterNetJpaMimeType entities defined in server.markhome.giai.v1_1.internet.internet.jpa.
 *	The manufactured repositories try to provide a rich, do-it-all interface to the JPA data store, with both object and argument-cored implementations of the interface defined.
 */
@Transactional(readOnly = true)
public interface InterNetJpaMimeTypeRepository extends JpaRepository<InterNetJpaMimeType, $implCommaIJavaOptAtomType$> {

	@Transactional
	@Modifying
	InterNetJpaMimeType save(InterNetJpaMimeType obj);

	/**
	 *	Argument-cored get database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredMimeTypeId
	 *
	 *		@return The retrieved entity, usually from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from InterNetJpaMimeType r where r.requiredMimeTypeId = :mimeTypeId")
	InterNetJpaMimeType get(@Param("mimeTypeId") int requiredMimeTypeId);

	// InterNetJpaMimeType specified index readers

	/**
	 *	Read an entity using the columns of the InterNetMimeTypeByUNameIdxKey as arguments.
	 *
	 *		@param requiredName
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from InterNetJpaMimeType r where r.requiredName = :name")
	InterNetJpaMimeType findByUNameIdx(@Param("name") String requiredName);

	/**
	 *	InterNetMimeTypeByUNameIdxKey entity reader convenience method for object-cored access.
	 *
	 *		@param key The InterNetMimeTypeByUNameIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	default InterNetJpaMimeType findByUNameIdx(IInterNetMimeTypeByUNameIdxKey key) {
		return( findByUNameIdx(key.getRequiredName()));
	}

	// InterNetJpaMimeType specified delete-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredMimeTypeId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from InterNetJpaMimeType r where r.requiredMimeTypeId = :mimeTypeId")
	InterNetJpaMimeType lockByIdIdx(@Param("mimeTypeId") int requiredMimeTypeId);

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredName
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from InterNetJpaMimeType r where r.requiredName = :name")
	InterNetJpaMimeType lockByUNameIdx(@Param("name") String requiredName);

	/**
	 *	InterNetMimeTypeByUNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	default InterNetJpaMimeType lockByUNameIdx(IInterNetMimeTypeByUNameIdxKey key) {
		return( lockByUNameIdx(key.getRequiredName()));
	}

	// InterNetJpaMimeType specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredMimeTypeId
	 */
	@Transactional
	@Modifying
	@Query("delete from InterNetJpaMimeType r where r.requiredMimeTypeId = :mimeTypeId")
	void deleteByIdIdx(@Param("mimeTypeId") int requiredMimeTypeId);

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredName
	 */
	@Transactional
	@Modifying
	@Query("delete from InterNetJpaMimeType r where r.requiredName = :name")
	void deleteByUNameIdx(@Param("name") String requiredName);

	/**
	 *	InterNetMimeTypeByUNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The InterNetMimeTypeByUNameIdxKey of the entity to be locked.
	 */
	default void deleteByUNameIdx(IInterNetMimeTypeByUNameIdxKey key) {
		deleteByUNameIdx(key.getRequiredName());
	}

}
