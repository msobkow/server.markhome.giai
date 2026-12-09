// Description: Java 25 Spring JPA Service for SecUserPWHistory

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
 *	Service for the SecureSecUserPWHistory entities defined in server.markhome.giai.v1_1.secure.secure.jpa
 *	using the SecureSecUserPWHistoryRepository to access them.
 */
@Service("secure11JpaSecUserPWHistoryService")
public class SecureJpaSecUserPWHistoryService {

	@Autowired
	@Qualifier("secure11EntityManagerFactory")
	private LocalContainerEntityManagerFactoryBean secure11EntityManagerFactory;

	@Autowired
	private SecureJpaSecUserPWHistoryRepository secure11SecUserPWHistoryRepository;

	/**
	 *	Create an entity, generating any database keys required along the way.
	 *
	 *		@param	data	The entity to be instantiated; must be a specific instance of SecureJpaSecUserPWHistory, not a subclass.
	 *
	 *		@return The updated/created entity.
	 */
	@Transactional(propagation = Propagation.REQUIRED,rollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecUserPWHistory create(SecureJpaSecUserPWHistory data) {
		final String S_ProcName = "create";
		if (data == null) {
			return( null );
		}
		if(data.getRequiredPWReplacedStamp() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredPWReplacedStamp");
		}
		if(data.getRequiredPasswordHash() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredPasswordHash");
		}
		try {
			if(data.getPKey() != null && secure11SecUserPWHistoryRepository.existsById((SecureJpaSecUserPWHistoryPKey)data.getPKey())) {
				return( (SecureJpaSecUserPWHistory)(secure11SecUserPWHistoryRepository.findById((SecureJpaSecUserPWHistoryPKey)(data.getPKey())).get()));
			}
			if (data.getRequiredRevision() <= 0) {
				data.setRequiredRevision(1);
			}
			return secure11SecUserPWHistoryRepository.save(data);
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
	public SecureJpaSecUserPWHistory update(SecureJpaSecUserPWHistory data) {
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
		if(data.getRequiredPWReplacedStamp() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredPWReplacedStamp");
		}
		if(data.getRequiredPasswordHash() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredPasswordHash");
		}
		// Ensure the entity exists and that the revision matches
		SecureJpaSecUserPWHistory existing = secure11SecUserPWHistoryRepository.findById((SecureJpaSecUserPWHistoryPKey)(data.getPKey()))
			.orElseThrow(() -> new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey()));
		if (existing.getRequiredRevision() != data.getRequiredRevision()) {
			throw new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey());
		}
		// Apply superior data relationships of SecureSecUserPWHistory to existing object
		// Apply data columns of SecureSecUserPWHistory to existing object
		existing.setRequiredPWReplacedStamp(data.getRequiredPWReplacedStamp());
		existing.setRequiredPasswordHash(data.getRequiredPasswordHash());
		// Save the changes we've made
		return secure11SecUserPWHistoryRepository.save(existing);
	}

	/**
	 *	Argument-cored find database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredSecUserId
	 *		@param requiredPWSetStamp
	 *
	 *		@return The retrieved entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecUserPWHistory find(@Param("secUserId") ICFKeyHash384 requiredSecUserId,
		@Param("pWSetStamp") LocalDateTime requiredPWSetStamp) {
		return( secure11SecUserPWHistoryRepository.get(requiredSecUserId,
			requiredPWSetStamp));
	}

	/**
	 *	ISecureSecUserPWHistoryPKey based find method for object-cored access.
	 *
	 *		@param key The key of the entity to be find.
	 *
	 *		@return The entity find, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecUserPWHistory find(ISecureSecUserPWHistoryPKey key) {
		return( secure11SecUserPWHistoryRepository.get(key.getRequiredSecUserId(), key.getRequiredPWSetStamp()));
	}

	/**
	 *	Retrieve all entities from the repository
	 *
	 *		@return The list of retrieved entities, which may be empty
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecUserPWHistory> findAll() {
		return( secure11SecUserPWHistoryRepository.findAll() );
	}

	// SecureSecUserPWHistory specified index finders

	/**
	 *	Find an entity using the columns of the ISecureSecUserPWHistoryByUserIdxKey as arguments.
	 *
	 *		@param requiredSecUserId
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecUserPWHistory findByUserIdx(@Param("secUserId") ICFKeyHash384 requiredSecUserId) {
		return( secure11SecUserPWHistoryRepository.findByUserIdx(requiredSecUserId));
	}

	/**
	 *	ISecureSecUserPWHistoryByUserIdxKey entity finder convenience method for object-cored access.
	 *
	 *		@param key The ISecureSecUserPWHistoryByUserIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecUserPWHistory findByUserIdx(ISecureSecUserPWHistoryByUserIdxKey key) {
		return( secure11SecUserPWHistoryRepository.findByUserIdx(key.getRequiredSecUserId()));
	}

	/**
	 *	Find an entity using the columns of the ISecureSecUserPWHistoryBySetStampIdxKey as arguments.
	 *
	 *		@param requiredPWSetStamp
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecUserPWHistory findBySetStampIdx(@Param("pWSetStamp") LocalDateTime requiredPWSetStamp) {
		return( secure11SecUserPWHistoryRepository.findBySetStampIdx(requiredPWSetStamp));
	}

	/**
	 *	ISecureSecUserPWHistoryBySetStampIdxKey entity finder convenience method for object-cored access.
	 *
	 *		@param key The ISecureSecUserPWHistoryBySetStampIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecUserPWHistory findBySetStampIdx(ISecureSecUserPWHistoryBySetStampIdxKey key) {
		return( secure11SecUserPWHistoryRepository.findBySetStampIdx(key.getRequiredPWSetStamp()));
	}

	/**
	 *	Find an entity using the columns of the ISecureSecUserPWHistoryByReplacedStampIdxKey as arguments.
	 *
	 *		@param requiredPWReplacedStamp
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecUserPWHistory findByReplacedStampIdx(@Param("pWReplacedStamp") LocalDateTime requiredPWReplacedStamp) {
		return( secure11SecUserPWHistoryRepository.findByReplacedStampIdx(requiredPWReplacedStamp));
	}

	/**
	 *	ISecureSecUserPWHistoryByReplacedStampIdxKey entity finder convenience method for object-cored access.
	 *
	 *		@param key The ISecureSecUserPWHistoryByReplacedStampIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecUserPWHistory findByReplacedStampIdx(ISecureSecUserPWHistoryByReplacedStampIdxKey key) {
		return( secure11SecUserPWHistoryRepository.findByReplacedStampIdx(key.getRequiredPWReplacedStamp()));
	}

	// SecureSecUserPWHistory specified lock-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecUserId
	 *		@param requiredPWSetStamp
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecUserPWHistory lockByIdIdx(@Param("secUserId") ICFKeyHash384 requiredSecUserId,
		@Param("pWSetStamp") LocalDateTime requiredPWSetStamp) {
		return( secure11SecUserPWHistoryRepository.lockByIdIdx(requiredSecUserId,
			requiredPWSetStamp));
	}

	/**
	 *	ISecureSecUserPWHistoryPKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecUserPWHistory lockByIdIdx(ISecureSecUserPWHistoryPKey key) {
		return( secure11SecUserPWHistoryRepository.lockByIdIdx(key.getRequiredSecUserId(), key.getRequiredPWSetStamp()));
	}

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecUserId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecUserPWHistory lockByUserIdx(@Param("secUserId") ICFKeyHash384 requiredSecUserId) {
		return( secure11SecUserPWHistoryRepository.lockByUserIdx(requiredSecUserId));
	}

	/**
	 *	ISecureSecUserPWHistoryByUserIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecUserPWHistory lockByUserIdx(ISecureSecUserPWHistoryByUserIdxKey key) {
		return( secure11SecUserPWHistoryRepository.lockByUserIdx(key.getRequiredSecUserId()));
	}

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredPWSetStamp
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecUserPWHistory lockBySetStampIdx(@Param("pWSetStamp") LocalDateTime requiredPWSetStamp) {
		return( secure11SecUserPWHistoryRepository.lockBySetStampIdx(requiredPWSetStamp));
	}

	/**
	 *	ISecureSecUserPWHistoryBySetStampIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecUserPWHistory lockBySetStampIdx(ISecureSecUserPWHistoryBySetStampIdxKey key) {
		return( secure11SecUserPWHistoryRepository.lockBySetStampIdx(key.getRequiredPWSetStamp()));
	}

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredPWReplacedStamp
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecUserPWHistory lockByReplacedStampIdx(@Param("pWReplacedStamp") LocalDateTime requiredPWReplacedStamp) {
		return( secure11SecUserPWHistoryRepository.lockByReplacedStampIdx(requiredPWReplacedStamp));
	}

	/**
	 *	ISecureSecUserPWHistoryByReplacedStampIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecUserPWHistory lockByReplacedStampIdx(ISecureSecUserPWHistoryByReplacedStampIdxKey key) {
		return( secure11SecUserPWHistoryRepository.lockByReplacedStampIdx(key.getRequiredPWReplacedStamp()));
	}

	// SecureSecUserPWHistory specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecUserId
	 *		@param requiredPWSetStamp
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteByIdIdx(@Param("secUserId") ICFKeyHash384 requiredSecUserId,
		@Param("pWSetStamp") LocalDateTime requiredPWSetStamp) {
		secure11SecUserPWHistoryRepository.deleteByIdIdx(requiredSecUserId,
			requiredPWSetStamp);
	}

	/**
	 *	ISecureSecUserPWHistoryByIdIdxKey based lock method for object-cored access.
	 *
	 *		@param key The ISecureSecUserPWHistoryByIdIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteByIdIdx(ISecureSecUserPWHistoryPKey key) {
		secure11SecUserPWHistoryRepository.deleteByIdIdx(key.getRequiredSecUserId(), key.getRequiredPWSetStamp());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecUserId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteByUserIdx(@Param("secUserId") ICFKeyHash384 requiredSecUserId) {
		secure11SecUserPWHistoryRepository.deleteByUserIdx(requiredSecUserId);
	}

	/**
	 *	ISecureSecUserPWHistoryByUserIdxKey based lock method for object-cored access.
	 *
	 *		@param key The ISecureSecUserPWHistoryByUserIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteByUserIdx(ISecureSecUserPWHistoryByUserIdxKey key) {
		secure11SecUserPWHistoryRepository.deleteByUserIdx(key.getRequiredSecUserId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredPWSetStamp
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteBySetStampIdx(@Param("pWSetStamp") LocalDateTime requiredPWSetStamp) {
		secure11SecUserPWHistoryRepository.deleteBySetStampIdx(requiredPWSetStamp);
	}

	/**
	 *	ISecureSecUserPWHistoryBySetStampIdxKey based lock method for object-cored access.
	 *
	 *		@param key The ISecureSecUserPWHistoryBySetStampIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteBySetStampIdx(ISecureSecUserPWHistoryBySetStampIdxKey key) {
		secure11SecUserPWHistoryRepository.deleteBySetStampIdx(key.getRequiredPWSetStamp());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredPWReplacedStamp
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteByReplacedStampIdx(@Param("pWReplacedStamp") LocalDateTime requiredPWReplacedStamp) {
		secure11SecUserPWHistoryRepository.deleteByReplacedStampIdx(requiredPWReplacedStamp);
	}

	/**
	 *	ISecureSecUserPWHistoryByReplacedStampIdxKey based lock method for object-cored access.
	 *
	 *		@param key The ISecureSecUserPWHistoryByReplacedStampIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteByReplacedStampIdx(ISecureSecUserPWHistoryByReplacedStampIdxKey key) {
		secure11SecUserPWHistoryRepository.deleteByReplacedStampIdx(key.getRequiredPWReplacedStamp());
	}

}
