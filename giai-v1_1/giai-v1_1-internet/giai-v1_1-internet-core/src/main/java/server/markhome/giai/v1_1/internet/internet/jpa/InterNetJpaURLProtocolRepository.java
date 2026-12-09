// Description: Java 25 Spring JPA Repository for URLProtocol

/*
 *	com.tournamenthouse.mms.MovMemSys
 *
 *	Copyright (c) 2021-2027 Robert Pomedli rpomedli@tournamenthouse.com
 *	
 *	Tournamenthouse International Movement Memory System (MMS) 1.1
 *	
 *	This file and related directories are part of The Tournamenthouse International
 *	Movement Memory System, Version 1.1.
 *	
 *	This file and related directories consist of proprietary software copyright
 *	and owned by Robert Pomedli of Tournamenthouse.com headquartered in Orleans,
 *	Ontario, Canada, and produced in accordance with Canadian Legal requirements.
 *	
 *	All rights reserved. You may not possess, review, reference, or use this
 *	file or the subdirectories below unless authorized in writing by Robert Pomedli.
 *	
 *	Unless required by applicable law or agreed to in writing, software
 *	distributed under the License is distributed on an "AS IS" BASIS,
 *	WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied,
 *	unless required by the Canadian Legal System or international Treaties that
 *	Canada has signed on to.
 *	
 *	See the License for the specific language governing permissions and
 *	limitations under the License.
 *	
 *	This project incorporates and requires the giai-core 1.1 services from Mark
 *	Stephen Sobkow's projects:
 *	
 *		git clone git://github.com/msobkow/server.markhome.giai.giai-core.git
 *	
 *	Tournamenthouse International and Robert Pomedli are granted a Commercial Distribution
 *	License for giai-core by Mark Stephen Sobkow effective 2026-12-01T00:00:00Z as described
 *	by the sample license included with this project source, allowing them to distribute
 *	modified versions of the giai-core source code if they so require.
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
 *	JpaRepository for the InterNetJpaURLProtocol entities defined in server.markhome.giai.v1_1.internet.internet.jpa.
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
