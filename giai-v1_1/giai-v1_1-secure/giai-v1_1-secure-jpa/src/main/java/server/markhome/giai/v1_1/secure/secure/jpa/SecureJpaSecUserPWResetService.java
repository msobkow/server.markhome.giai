// Description: Java 25 Spring JPA Service for SecUserPWReset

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
 *	Service for the SecureSecUserPWReset entities defined in server.markhome.giai.v1_1.secure.secure.jpa
 *	using the SecureSecUserPWResetRepository to access them.
 */
@Service("secure11JpaSecUserPWResetService")
public class SecureJpaSecUserPWResetService {

	@Autowired
	@Qualifier("secure11EntityManagerFactory")
	private LocalContainerEntityManagerFactoryBean secure11EntityManagerFactory;

	@Autowired
	private SecureJpaSecUserPWResetRepository secure11SecUserPWResetRepository;

	/**
	 *	Create an entity, generating any database keys required along the way.
	 *
	 *		@param	data	The entity to be instantiated; must be a specific instance of SecureJpaSecUserPWReset, not a subclass.
	 *
	 *		@return The updated/created entity.
	 */
	@Transactional(propagation = Propagation.REQUIRED,rollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecUserPWReset create(SecureJpaSecUserPWReset data) {
		final String S_ProcName = "create";
		if (data == null) {
			return( null );
		}
		if (data.getRequiredContainerUser() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Container",
				"Container",
				"data.requiredContainerUser",
				"data.requiredContainerUser",
				"SecUser",
				"SecUser",
				null);
		}
		if(data.getRequiredSentToEMailAddr() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredSentToEMailAddr");
		}
		if(data.getRequiredPasswordResetUuid6() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredPasswordResetUuid6");
		}
		try {
			if(data.getPKey() != null && !data.getPKey().isNull() && secure11SecUserPWResetRepository.existsById(($implCommaIJavaOptAtomType$)data.getPKey())) {
				return( (SecureJpaSecUserPWReset)(secure11SecUserPWResetRepository.findById(($implCommaIJavaOptAtomType$)(data.getPKey())).get()));
			}
			if (data.getRequiredRevision() <= 0) {
				data.setRequiredRevision(1);
			}
			LocalDateTime now = LocalDateTime.now();
			data.setCreatedAt(now);
			data.setUpdatedAt(now);
			return secure11SecUserPWResetRepository.save(data);
		}
		catch(Exception ex) {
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
	public SecureJpaSecUserPWReset update(SecureJpaSecUserPWReset data) {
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
		if (data.getRequiredContainerUser() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Container",
				"Container",
				"data.requiredContainerUser",
				"data.requiredContainerUser",
				"SecUser",
				"SecUser",
				null);
		}
		if(data.getRequiredSentToEMailAddr() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredSentToEMailAddr");
		}
		if(data.getRequiredPasswordResetUuid6() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredPasswordResetUuid6");
		}
		// Ensure the entity exists and that the revision matches
		SecureJpaSecUserPWReset existing = secure11SecUserPWResetRepository.findById(($implCommaIJavaOptAtomType$)(data.getPKey()))
			.orElseThrow(() -> new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey()));
		if (existing.getRequiredRevision() != data.getRequiredRevision()) {
			throw new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey());
		}
		// Apply superior data relationships of SecureSecUserPWReset to existing object
		// Apply data columns of SecureSecUserPWReset to existing object
		existing.setRequiredSentToEMailAddr(data.getRequiredSentToEMailAddr());
		existing.setRequiredPasswordResetUuid6(data.getRequiredPasswordResetUuid6());
		existing.setRequiredNewAccount(data.getRequiredNewAccount());
		// Update the audit columns
		data.setUpdatedAt(LocalDateTime.now());
		// Save the changes we've made
		return secure11SecUserPWResetRepository.save(existing);
	}

	/**
	 *	Argument-cored find database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredSecUserId
	 *
	 *		@return The retrieved entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecUserPWReset find(@Param("secUserId") ICFKeyHash384 requiredSecUserId) {
		return( secure11SecUserPWResetRepository.get(requiredSecUserId));
	}

	/**
	 *	Retrieve all entities from the repository
	 *
	 *		@return The list of retrieved entities, which may be empty
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecUserPWReset> findAll() {
		return( secure11SecUserPWResetRepository.findAll() );
	}

	// SecureSecUserPWReset specified index finders

	/**
	 *	Find an entity using the columns of the ISecureSecUserPWResetByUUuid6IdxKey as arguments.
	 *
	 *		@param requiredPasswordResetUuid6
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecUserPWReset findByUUuid6Idx(@Param("passwordResetUuid6") ICFUuid6 requiredPasswordResetUuid6) {
		return( secure11SecUserPWResetRepository.findByUUuid6Idx(requiredPasswordResetUuid6));
	}

	/**
	 *	ISecureSecUserPWResetByUUuid6IdxKey entity finder convenience method for object-cored access.
	 *
	 *		@param key The ISecureSecUserPWResetByUUuid6IdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecUserPWReset findByUUuid6Idx(ISecureSecUserPWResetByUUuid6IdxKey key) {
		return( secure11SecUserPWResetRepository.findByUUuid6Idx(key.getRequiredPasswordResetUuid6()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the ISecureSecUserPWResetBySentEMAddrIdxKey as arguments.
	 *
	 *		@param requiredSentToEMailAddr
	 *
	 *		@return List&lt;SecureJpaSecUserPWReset&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecUserPWReset> findBySentEMAddrIdx(@Param("sentToEMailAddr") String requiredSentToEMailAddr) {
		return( secure11SecUserPWResetRepository.findBySentEMAddrIdx(requiredSentToEMailAddr));
	}

	/**
	 *	ISecureSecUserPWResetBySentEMAddrIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The ISecureSecUserPWResetBySentEMAddrIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecUserPWReset> findBySentEMAddrIdx(ISecureSecUserPWResetBySentEMAddrIdxKey key) {
		return( secure11SecUserPWResetRepository.findBySentEMAddrIdx(key.getRequiredSentToEMailAddr()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the ISecureSecUserPWResetByNewAcctIdxKey as arguments.
	 *
	 *		@param requiredNewAccount
	 *
	 *		@return List&lt;SecureJpaSecUserPWReset&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecUserPWReset> findByNewAcctIdx(@Param("newAccount") boolean requiredNewAccount) {
		return( secure11SecUserPWResetRepository.findByNewAcctIdx(requiredNewAccount));
	}

	/**
	 *	ISecureSecUserPWResetByNewAcctIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The ISecureSecUserPWResetByNewAcctIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecUserPWReset> findByNewAcctIdx(ISecureSecUserPWResetByNewAcctIdxKey key) {
		return( secure11SecUserPWResetRepository.findByNewAcctIdx(key.getRequiredNewAccount()));
	}

	// SecureSecUserPWReset specified lock-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecUserId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecUserPWReset lockByIdIdx(@Param("secUserId") ICFKeyHash384 requiredSecUserId) {
		return( secure11SecUserPWResetRepository.lockByIdIdx(requiredSecUserId));
	}

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredPasswordResetUuid6
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecUserPWReset lockByUUuid6Idx(@Param("passwordResetUuid6") ICFUuid6 requiredPasswordResetUuid6) {
		return( secure11SecUserPWResetRepository.lockByUUuid6Idx(requiredPasswordResetUuid6));
	}

	/**
	 *	ISecureSecUserPWResetByUUuid6IdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecUserPWReset lockByUUuid6Idx(ISecureSecUserPWResetByUUuid6IdxKey key) {
		return( secure11SecUserPWResetRepository.lockByUUuid6Idx(key.getRequiredPasswordResetUuid6()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSentToEMailAddr
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecUserPWReset> lockBySentEMAddrIdx(@Param("sentToEMailAddr") String requiredSentToEMailAddr) {
		return( secure11SecUserPWResetRepository.lockBySentEMAddrIdx(requiredSentToEMailAddr));
	}

	/**
	 *	ISecureSecUserPWResetBySentEMAddrIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecUserPWReset> lockBySentEMAddrIdx(ISecureSecUserPWResetBySentEMAddrIdxKey key) {
		return( secure11SecUserPWResetRepository.lockBySentEMAddrIdx(key.getRequiredSentToEMailAddr()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredNewAccount
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecUserPWReset> lockByNewAcctIdx(@Param("newAccount") boolean requiredNewAccount) {
		return( secure11SecUserPWResetRepository.lockByNewAcctIdx(requiredNewAccount));
	}

	/**
	 *	ISecureSecUserPWResetByNewAcctIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecUserPWReset> lockByNewAcctIdx(ISecureSecUserPWResetByNewAcctIdxKey key) {
		return( secure11SecUserPWResetRepository.lockByNewAcctIdx(key.getRequiredNewAccount()));
	}

	// SecureSecUserPWReset specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecUserId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteByIdIdx(@Param("secUserId") ICFKeyHash384 requiredSecUserId) {
		secure11SecUserPWResetRepository.deleteByIdIdx(requiredSecUserId);
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredPasswordResetUuid6
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteByUUuid6Idx(@Param("passwordResetUuid6") ICFUuid6 requiredPasswordResetUuid6) {
		secure11SecUserPWResetRepository.deleteByUUuid6Idx(requiredPasswordResetUuid6);
	}

	/**
	 *	ISecureSecUserPWResetByUUuid6IdxKey based lock method for object-cored access.
	 *
	 *		@param key The ISecureSecUserPWResetByUUuid6IdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteByUUuid6Idx(ISecureSecUserPWResetByUUuid6IdxKey key) {
		secure11SecUserPWResetRepository.deleteByUUuid6Idx(key.getRequiredPasswordResetUuid6());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSentToEMailAddr
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteBySentEMAddrIdx(@Param("sentToEMailAddr") String requiredSentToEMailAddr) {
		secure11SecUserPWResetRepository.deleteBySentEMAddrIdx(requiredSentToEMailAddr);
	}

	/**
	 *	ISecureSecUserPWResetBySentEMAddrIdxKey based lock method for object-cored access.
	 *
	 *		@param key The ISecureSecUserPWResetBySentEMAddrIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteBySentEMAddrIdx(ISecureSecUserPWResetBySentEMAddrIdxKey key) {
		secure11SecUserPWResetRepository.deleteBySentEMAddrIdx(key.getRequiredSentToEMailAddr());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredNewAccount
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteByNewAcctIdx(@Param("newAccount") boolean requiredNewAccount) {
		secure11SecUserPWResetRepository.deleteByNewAcctIdx(requiredNewAccount);
	}

	/**
	 *	ISecureSecUserPWResetByNewAcctIdxKey based lock method for object-cored access.
	 *
	 *		@param key The ISecureSecUserPWResetByNewAcctIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteByNewAcctIdx(ISecureSecUserPWResetByNewAcctIdxKey key) {
		secure11SecUserPWResetRepository.deleteByNewAcctIdx(key.getRequiredNewAccount());
	}

}
