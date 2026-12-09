// Description: Java 25 Spring JPA Repository for ISOLang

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

package server.markhome.giai.v1_1.secure.secure.jpa;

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
import server.markhome.giai.v1_1.secure.secure.*;

/**
 *	JpaRepository for the SecureJpaISOLang entities defined in server.markhome.giai.v1_1.secure.secure.jpa.
 *	The manufactured repositories try to provide a rich, do-it-all interface to the JPA data store, with both object and argument-cored implementations of the interface defined.
 */
@Transactional(readOnly = true)
public interface SecureJpaISOLangRepository extends JpaRepository<SecureJpaISOLang, $implCommaIJavaOptAtomType$> {

	@Transactional
	@Modifying
	SecureJpaISOLang save(SecureJpaISOLang obj);

	/**
	 *	Argument-cored get database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredISOLangId
	 *
	 *		@return The retrieved entity, usually from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from SecureJpaISOLang r where r.requiredISOLangId = :iSOLangId")
	SecureJpaISOLang get(@Param("iSOLangId") short requiredISOLangId);

	// SecureJpaISOLang specified index readers

	/**
	 *	Read an entity using the columns of the SecureISOLangByCode3IdxKey as arguments.
	 *
	 *		@param requiredISO6392Code
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	@Query("select r from SecureJpaISOLang r where r.requiredISO6392Code = :iSO6392Code")
	SecureJpaISOLang findByCode3Idx(@Param("iSO6392Code") String requiredISO6392Code);

	/**
	 *	SecureISOLangByCode3IdxKey entity reader convenience method for object-cored access.
	 *
	 *		@param key The SecureISOLangByCode3IdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, typically from the JPA cache, or null if no such entity exists.
	 */
	default SecureJpaISOLang findByCode3Idx(ISecureISOLangByCode3IdxKey key) {
		return( findByCode3Idx(key.getRequiredISO6392Code()));
	}

	/**
	 *	Read zero or more entities into a List using the columns of the SecureISOLangByCode2IdxKey as arguments.
	 *
	 *		@param optionalISO6391Code
	 *
	 *		@return List&lt;SecureJpaISOLang&gt; of the found entities, typically from the JPA cache, or an empty list if no such entities exist.
	 */
	@Query("select r from SecureJpaISOLang r where r.optionalISO6391Code = :iSO6391Code")
	List<SecureJpaISOLang> findByCode2Idx(@Param("iSO6391Code") String optionalISO6391Code);

	/**
	 *	SecureISOLangByCode2IdxKey entity list reader convenience method for object-cored access.
	 *
	 *		@param key The SecureISOLangByCode2IdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty, typically populated from the JPA cache.
	 */
	default List<SecureJpaISOLang> findByCode2Idx(ISecureISOLangByCode2IdxKey key) {
		return( findByCode2Idx(key.getOptionalISO6391Code()));
	}

	// SecureJpaISOLang specified delete-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredISOLangId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from SecureJpaISOLang r where r.requiredISOLangId = :iSOLangId")
	SecureJpaISOLang lockByIdIdx(@Param("iSOLangId") short requiredISOLangId);

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredISO6392Code
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from SecureJpaISOLang r where r.requiredISO6392Code = :iSO6392Code")
	SecureJpaISOLang lockByCode3Idx(@Param("iSO6392Code") String requiredISO6392Code);

	/**
	 *	SecureISOLangByCode3IdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	default SecureJpaISOLang lockByCode3Idx(ISecureISOLangByCode3IdxKey key) {
		return( lockByCode3Idx(key.getRequiredISO6392Code()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalISO6391Code
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional
	@Lock(LockModeType.WRITE)
	@Query("select r from SecureJpaISOLang r where r.optionalISO6391Code = :iSO6391Code")
	List<SecureJpaISOLang> lockByCode2Idx(@Param("iSO6391Code") String optionalISO6391Code);

	/**
	 *	SecureISOLangByCode2IdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	default List<SecureJpaISOLang> lockByCode2Idx(ISecureISOLangByCode2IdxKey key) {
		return( lockByCode2Idx(key.getOptionalISO6391Code()));
	}

	// SecureJpaISOLang specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredISOLangId
	 */
	@Transactional
	@Modifying
	@Query("delete from SecureJpaISOLang r where r.requiredISOLangId = :iSOLangId")
	void deleteByIdIdx(@Param("iSOLangId") short requiredISOLangId);

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredISO6392Code
	 */
	@Transactional
	@Modifying
	@Query("delete from SecureJpaISOLang r where r.requiredISO6392Code = :iSO6392Code")
	void deleteByCode3Idx(@Param("iSO6392Code") String requiredISO6392Code);

	/**
	 *	SecureISOLangByCode3IdxKey based lock method for object-cored access.
	 *
	 *		@param key The SecureISOLangByCode3IdxKey of the entity to be locked.
	 */
	default void deleteByCode3Idx(ISecureISOLangByCode3IdxKey key) {
		deleteByCode3Idx(key.getRequiredISO6392Code());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalISO6391Code
	 */
	@Transactional
	@Modifying
	@Query("delete from SecureJpaISOLang r where r.optionalISO6391Code = :iSO6391Code")
	void deleteByCode2Idx(@Param("iSO6391Code") String optionalISO6391Code);

	/**
	 *	SecureISOLangByCode2IdxKey based lock method for object-cored access.
	 *
	 *		@param key The SecureISOLangByCode2IdxKey of the entity to be locked.
	 */
	default void deleteByCode2Idx(ISecureISOLangByCode2IdxKey key) {
		deleteByCode2Idx(key.getOptionalISO6391Code());
	}

}
