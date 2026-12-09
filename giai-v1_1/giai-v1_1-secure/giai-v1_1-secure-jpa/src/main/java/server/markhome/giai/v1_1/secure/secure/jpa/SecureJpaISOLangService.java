// Description: Java 25 Spring JPA Service for ISOLang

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
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import server.markhome.giai.v1_1.secure.secure.*;
import server.markhome.giai.v1_1.internet.internet.*;
import server.markhome.giai.v1_1.secure.secure.*;

/**
 *	Service for the SecureISOLang entities defined in server.markhome.giai.v1_1.secure.secure.jpa
 *	using the SecureISOLangRepository to access them.
 */
@Service("secure11JpaISOLangService")
public class SecureJpaISOLangService {

	@Autowired
	@Qualifier("secure11EntityManagerFactory")
	private LocalContainerEntityManagerFactoryBean secure11EntityManagerFactory;

	@Autowired
	private SecureJpaISOLangRepository secure11ISOLangRepository;

	/**
	 *	Create an entity, generating any database keys required along the way.
	 *
	 *		@param	data	The entity to be instantiated; must be a specific instance of SecureJpaISOLang, not a subclass.
	 *
	 *		@return The updated/created entity.
	 */
	@Transactional(propagation = Propagation.REQUIRED,rollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaISOLang create(SecureJpaISOLang data) {
		final String S_ProcName = "create";
		if (data == null) {
			return( null );
		}
		short originalRequiredISOLangId = data.getRequiredISOLangId();
		boolean generatedRequiredISOLangId = false;
		if(data.getRequiredISO6392Code() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredISO6392Code");
		}
		if(data.getRequiredEnglishName() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredEnglishName");
		}
		try {
			if(data.getPKey() != null && secure11ISOLangRepository.existsById(($implCommaIJavaOptAtomType$)data.getPKey())) {
				return( (SecureJpaISOLang)(secure11ISOLangRepository.findById(($implCommaIJavaOptAtomType$)(data.getPKey())).get()));
			}
			if (data.getRequiredRevision() <= 0) {
				data.setRequiredRevision(1);
			}
			LocalDateTime now = LocalDateTime.now();
			data.setCreatedAt(now);
			data.setUpdatedAt(now);
			return secure11ISOLangRepository.save(data);
		}
		catch(Exception ex) {
				if(generatedRequiredISOLangId) {
					data.setRequiredISOLangId(originalRequiredISOLangId);
				}
			throw new CFDbException(getClass(),
				S_ProcName,
				ex);
		}
	}

	/**
	 *	Update an existing entity.
	 *
	 *		@param	data	The entity to be updated.
	 *
	 *		@return The updated entity.
	 */
	@Transactional(propagation = Propagation.REQUIRED,rollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaISOLang update(SecureJpaISOLang data) {
		final String S_ProcName = "update";
		if (data == null) {
			return( null );
		}
		if (data.getPKey() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.getPKey()");
		}
		if(data.getRequiredISO6392Code() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredISO6392Code");
		}
		if(data.getRequiredEnglishName() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredEnglishName");
		}
		// Ensure the entity exists and that the revision matches
		SecureJpaISOLang existing = secure11ISOLangRepository.findById(($implCommaIJavaOptAtomType$)(data.getPKey()))
			.orElseThrow(() -> new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey()));
		if (existing.getRequiredRevision() != data.getRequiredRevision()) {
			throw new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey());
		}
		// Apply superior data relationships of SecureISOLang to existing object
		// Apply data columns of SecureISOLang to existing object
		existing.setRequiredISO6392Code(data.getRequiredISO6392Code());
		existing.setOptionalISO6391Code(data.getOptionalISO6391Code());
		existing.setRequiredEnglishName(data.getRequiredEnglishName());
		// Update the audit columns
		data.setUpdatedAt(LocalDateTime.now());
		// Save the changes we've made
		return secure11ISOLangRepository.save(existing);
	}

	/**
	 *	Argument-cored find database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredISOLangId
	 *
	 *		@return The retrieved entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaISOLang find(@Param("iSOLangId") short requiredISOLangId) {
		return( secure11ISOLangRepository.get(requiredISOLangId));
	}

	/**
	 *	Retrieve all entities from the repository
	 *
	 *		@return The list of retrieved entities, which may be empty
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaISOLang> findAll() {
		return( secure11ISOLangRepository.findAll() );
	}

	// SecureISOLang specified index finders

	/**
	 *	Find an entity using the columns of the ISecureISOLangByCode3IdxKey as arguments.
	 *
	 *		@param requiredISO6392Code
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaISOLang findByCode3Idx(@Param("iSO6392Code") String requiredISO6392Code) {
		return( secure11ISOLangRepository.findByCode3Idx(requiredISO6392Code));
	}

	/**
	 *	ISecureISOLangByCode3IdxKey entity finder convenience method for object-cored access.
	 *
	 *		@param key The ISecureISOLangByCode3IdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaISOLang findByCode3Idx(ISecureISOLangByCode3IdxKey key) {
		return( secure11ISOLangRepository.findByCode3Idx(key.getRequiredISO6392Code()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the ISecureISOLangByCode2IdxKey as arguments.
	 *
	 *		@param optionalISO6391Code
	 *
	 *		@return List&lt;SecureJpaISOLang&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaISOLang> findByCode2Idx(@Param("iSO6391Code") String optionalISO6391Code) {
		return( secure11ISOLangRepository.findByCode2Idx(optionalISO6391Code));
	}

	/**
	 *	ISecureISOLangByCode2IdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The ISecureISOLangByCode2IdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaISOLang> findByCode2Idx(ISecureISOLangByCode2IdxKey key) {
		return( secure11ISOLangRepository.findByCode2Idx(key.getOptionalISO6391Code()));
	}

	// SecureISOLang specified lock-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredISOLangId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaISOLang lockByIdIdx(@Param("iSOLangId") short requiredISOLangId) {
		return( secure11ISOLangRepository.lockByIdIdx(requiredISOLangId));
	}

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredISO6392Code
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaISOLang lockByCode3Idx(@Param("iSO6392Code") String requiredISO6392Code) {
		return( secure11ISOLangRepository.lockByCode3Idx(requiredISO6392Code));
	}

	/**
	 *	ISecureISOLangByCode3IdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaISOLang lockByCode3Idx(ISecureISOLangByCode3IdxKey key) {
		return( secure11ISOLangRepository.lockByCode3Idx(key.getRequiredISO6392Code()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalISO6391Code
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaISOLang> lockByCode2Idx(@Param("iSO6391Code") String optionalISO6391Code) {
		return( secure11ISOLangRepository.lockByCode2Idx(optionalISO6391Code));
	}

	/**
	 *	ISecureISOLangByCode2IdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaISOLang> lockByCode2Idx(ISecureISOLangByCode2IdxKey key) {
		return( secure11ISOLangRepository.lockByCode2Idx(key.getOptionalISO6391Code()));
	}

	// SecureISOLang specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredISOLangId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteByIdIdx(@Param("iSOLangId") short requiredISOLangId) {
		secure11ISOLangRepository.deleteByIdIdx(requiredISOLangId);
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredISO6392Code
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteByCode3Idx(@Param("iSO6392Code") String requiredISO6392Code) {
		secure11ISOLangRepository.deleteByCode3Idx(requiredISO6392Code);
	}

	/**
	 *	ISecureISOLangByCode3IdxKey based lock method for object-cored access.
	 *
	 *		@param key The ISecureISOLangByCode3IdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteByCode3Idx(ISecureISOLangByCode3IdxKey key) {
		secure11ISOLangRepository.deleteByCode3Idx(key.getRequiredISO6392Code());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalISO6391Code
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteByCode2Idx(@Param("iSO6391Code") String optionalISO6391Code) {
		secure11ISOLangRepository.deleteByCode2Idx(optionalISO6391Code);
	}

	/**
	 *	ISecureISOLangByCode2IdxKey based lock method for object-cored access.
	 *
	 *		@param key The ISecureISOLangByCode2IdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteByCode2Idx(ISecureISOLangByCode2IdxKey key) {
		secure11ISOLangRepository.deleteByCode2Idx(key.getOptionalISO6391Code());
	}

}
