// Description: Java 25 Spring JPA Service for SecSession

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
 *	Service for the SecureSecSession entities defined in server.markhome.giai.v1_1.secure.secure.jpa
 *	using the SecureSecSessionRepository to access them.
 */
@Service("secure11JpaSecSessionService")
public class SecureJpaSecSessionService {

	@Autowired
	@Qualifier("secure11EntityManagerFactory")
	private LocalContainerEntityManagerFactoryBean secure11EntityManagerFactory;

	@Autowired
	private SecureJpaSecSessionRepository secure11SecSessionRepository;

	/**
	 *	Create an entity, generating any database keys required along the way.
	 *
	 *		@param	data	The entity to be instantiated; must be a specific instance of SecureJpaSecSession, not a subclass.
	 *
	 *		@return The updated/created entity.
	 */
	@Transactional(propagation = Propagation.REQUIRED,rollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecSession create(SecureJpaSecSession data) {
		final String S_ProcName = "create";
		if (data == null) {
			return( null );
		}
		ICFKeyHash384 originalRequiredSecSessionId = data.getRequiredSecSessionId();
		boolean generatedRequiredSecSessionId = false;
		if (data.getRequiredContainerSecUser() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Container",
				"Container",
				"data.requiredContainerSecUser",
				"data.requiredContainerSecUser",
				"SecUser",
				"SecUser",
				null);
		}
		if (data.getRequiredParentSecProxy() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Parent",
				"Parent",
				"data.requiredParentSecProxy",
				"data.requiredParentSecProxy",
				"SecUser",
				"SecUser",
				null);
		}
		if(data.getRequiredSecUserId() == null || data.getRequiredSecUserId().isNull()) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredSecUserId");
		}
		if(data.getRequiredStart() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredStart");
		}
		try {
			if(data.getPKey() != null && !data.getPKey().isNull() && secure11SecSessionRepository.existsById(($implCommaIJavaOptAtomType$)data.getPKey())) {
				return( (SecureJpaSecSession)(secure11SecSessionRepository.findById(($implCommaIJavaOptAtomType$)(data.getPKey())).get()));
			}
			if (data.getRequiredRevision() <= 0) {
				data.setRequiredRevision(1);
			}
			if (data.getRequiredSecSessionId() == null || data.getRequiredSecSessionId().isNull()) {
				data.setRequiredSecSessionId(new CFDbKeyHash384(0));
				generatedRequiredSecSessionId = true;
			}
			return secure11SecSessionRepository.save(data);
		}
		catch(Exception ex) {
				if(generatedRequiredSecSessionId) {
					data.setRequiredSecSessionId(originalRequiredSecSessionId);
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
	public SecureJpaSecSession update(SecureJpaSecSession data) {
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
		if (data.getRequiredContainerSecUser() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Container",
				"Container",
				"data.requiredContainerSecUser",
				"data.requiredContainerSecUser",
				"SecUser",
				"SecUser",
				null);
		}
		if (data.getRequiredParentSecProxy() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Parent",
				"Parent",
				"data.requiredParentSecProxy",
				"data.requiredParentSecProxy",
				"SecUser",
				"SecUser",
				null);
		}
		if(data.getRequiredSecUserId() == null || data.getRequiredSecUserId().isNull()) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredSecUserId");
		}
		if(data.getRequiredStart() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredStart");
		}
		// Ensure the entity exists and that the revision matches
		SecureJpaSecSession existing = secure11SecSessionRepository.findById(($implCommaIJavaOptAtomType$)(data.getPKey()))
			.orElseThrow(() -> new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey()));
		if (existing.getRequiredRevision() != data.getRequiredRevision()) {
			throw new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey());
		}
		// Apply superior data relationships of SecureSecSession to existing object
		existing.setRequiredContainerSecUser(data.getRequiredContainerSecUser());
		existing.setRequiredParentSecProxy(data.getRequiredParentSecProxy());
		// Apply data columns of SecureSecSession to existing object
		existing.setRequiredSecUserId(data.getRequiredSecUserId());
		existing.setRequiredStart(data.getRequiredStart());
		existing.setOptionalFinish(data.getOptionalFinish());
		existing.setOptionalSecProxyId(data.getOptionalSecProxyId());
		// Save the changes we've made
		return secure11SecSessionRepository.save(existing);
	}

	/**
	 *	Argument-cored find database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredSecSessionId
	 *
	 *		@return The retrieved entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecSession find(@Param("secSessionId") ICFKeyHash384 requiredSecSessionId) {
		return( secure11SecSessionRepository.get(requiredSecSessionId));
	}

	/**
	 *	Retrieve all entities from the repository
	 *
	 *		@return The list of retrieved entities, which may be empty
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecSession> findAll() {
		return( secure11SecSessionRepository.findAll() );
	}

	// SecureSecSession specified index finders

	/**
	 *	Find zero or more entities into a List using the columns of the ISecureSecSessionBySecUserIdxKey as arguments.
	 *
	 *		@param requiredSecUserId
	 *
	 *		@return List&lt;SecureJpaSecSession&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecSession> findBySecUserIdx(@Param("secUserId") ICFKeyHash384 requiredSecUserId) {
		return( secure11SecSessionRepository.findBySecUserIdx(requiredSecUserId));
	}

	/**
	 *	ISecureSecSessionBySecUserIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The ISecureSecSessionBySecUserIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecSession> findBySecUserIdx(ISecureSecSessionBySecUserIdxKey key) {
		return( secure11SecSessionRepository.findBySecUserIdx(key.getRequiredSecUserId()));
	}

	/**
	 *	Find an entity using the columns of the ISecureSecSessionByStartIdxKey as arguments.
	 *
	 *		@param requiredSecUserId
	 *		@param requiredStart
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecSession findByStartIdx(@Param("secUserId") ICFKeyHash384 requiredSecUserId,
		@Param("start") LocalDateTime requiredStart) {
		return( secure11SecSessionRepository.findByStartIdx(requiredSecUserId,
			requiredStart));
	}

	/**
	 *	ISecureSecSessionByStartIdxKey entity finder convenience method for object-cored access.
	 *
	 *		@param key The ISecureSecSessionByStartIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecSession findByStartIdx(ISecureSecSessionByStartIdxKey key) {
		return( secure11SecSessionRepository.findByStartIdx(key.getRequiredSecUserId(), key.getRequiredStart()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the ISecureSecSessionByFinishIdxKey as arguments.
	 *
	 *		@param requiredSecUserId
	 *		@param optionalFinish
	 *
	 *		@return List&lt;SecureJpaSecSession&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecSession> findByFinishIdx(@Param("secUserId") ICFKeyHash384 requiredSecUserId,
		@Param("finish") LocalDateTime optionalFinish) {
		return( secure11SecSessionRepository.findByFinishIdx(requiredSecUserId,
			optionalFinish));
	}

	/**
	 *	ISecureSecSessionByFinishIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The ISecureSecSessionByFinishIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecSession> findByFinishIdx(ISecureSecSessionByFinishIdxKey key) {
		return( secure11SecSessionRepository.findByFinishIdx(key.getRequiredSecUserId(), key.getOptionalFinish()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the ISecureSecSessionBySecProxyIdxKey as arguments.
	 *
	 *		@param optionalSecProxyId
	 *
	 *		@return List&lt;SecureJpaSecSession&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecSession> findBySecProxyIdx(@Param("secProxyId") ICFKeyHash384 optionalSecProxyId) {
		return( secure11SecSessionRepository.findBySecProxyIdx(optionalSecProxyId));
	}

	/**
	 *	ISecureSecSessionBySecProxyIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The ISecureSecSessionBySecProxyIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecSession> findBySecProxyIdx(ISecureSecSessionBySecProxyIdxKey key) {
		return( secure11SecSessionRepository.findBySecProxyIdx(key.getOptionalSecProxyId()));
	}

	// SecureSecSession specified lock-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecSessionId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecSession lockByIdIdx(@Param("secSessionId") ICFKeyHash384 requiredSecSessionId) {
		return( secure11SecSessionRepository.lockByIdIdx(requiredSecSessionId));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecUserId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecSession> lockBySecUserIdx(@Param("secUserId") ICFKeyHash384 requiredSecUserId) {
		return( secure11SecSessionRepository.lockBySecUserIdx(requiredSecUserId));
	}

	/**
	 *	ISecureSecSessionBySecUserIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecSession> lockBySecUserIdx(ISecureSecSessionBySecUserIdxKey key) {
		return( secure11SecSessionRepository.lockBySecUserIdx(key.getRequiredSecUserId()));
	}

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecUserId
	 *		@param requiredStart
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecSession lockByStartIdx(@Param("secUserId") ICFKeyHash384 requiredSecUserId,
		@Param("start") LocalDateTime requiredStart) {
		return( secure11SecSessionRepository.lockByStartIdx(requiredSecUserId,
			requiredStart));
	}

	/**
	 *	ISecureSecSessionByStartIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecSession lockByStartIdx(ISecureSecSessionByStartIdxKey key) {
		return( secure11SecSessionRepository.lockByStartIdx(key.getRequiredSecUserId(), key.getRequiredStart()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecUserId
	 *		@param optionalFinish
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecSession> lockByFinishIdx(@Param("secUserId") ICFKeyHash384 requiredSecUserId,
		@Param("finish") LocalDateTime optionalFinish) {
		return( secure11SecSessionRepository.lockByFinishIdx(requiredSecUserId,
			optionalFinish));
	}

	/**
	 *	ISecureSecSessionByFinishIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecSession> lockByFinishIdx(ISecureSecSessionByFinishIdxKey key) {
		return( secure11SecSessionRepository.lockByFinishIdx(key.getRequiredSecUserId(), key.getOptionalFinish()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalSecProxyId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecSession> lockBySecProxyIdx(@Param("secProxyId") ICFKeyHash384 optionalSecProxyId) {
		return( secure11SecSessionRepository.lockBySecProxyIdx(optionalSecProxyId));
	}

	/**
	 *	ISecureSecSessionBySecProxyIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecSession> lockBySecProxyIdx(ISecureSecSessionBySecProxyIdxKey key) {
		return( secure11SecSessionRepository.lockBySecProxyIdx(key.getOptionalSecProxyId()));
	}

	// SecureSecSession specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecSessionId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteByIdIdx(@Param("secSessionId") ICFKeyHash384 requiredSecSessionId) {
		secure11SecSessionRepository.deleteByIdIdx(requiredSecSessionId);
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecUserId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteBySecUserIdx(@Param("secUserId") ICFKeyHash384 requiredSecUserId) {
		secure11SecSessionRepository.deleteBySecUserIdx(requiredSecUserId);
	}

	/**
	 *	ISecureSecSessionBySecUserIdxKey based lock method for object-cored access.
	 *
	 *		@param key The ISecureSecSessionBySecUserIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteBySecUserIdx(ISecureSecSessionBySecUserIdxKey key) {
		secure11SecSessionRepository.deleteBySecUserIdx(key.getRequiredSecUserId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecUserId
	 *		@param requiredStart
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteByStartIdx(@Param("secUserId") ICFKeyHash384 requiredSecUserId,
		@Param("start") LocalDateTime requiredStart) {
		secure11SecSessionRepository.deleteByStartIdx(requiredSecUserId,
			requiredStart);
	}

	/**
	 *	ISecureSecSessionByStartIdxKey based lock method for object-cored access.
	 *
	 *		@param key The ISecureSecSessionByStartIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteByStartIdx(ISecureSecSessionByStartIdxKey key) {
		secure11SecSessionRepository.deleteByStartIdx(key.getRequiredSecUserId(), key.getRequiredStart());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecUserId
	 *		@param optionalFinish
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteByFinishIdx(@Param("secUserId") ICFKeyHash384 requiredSecUserId,
		@Param("finish") LocalDateTime optionalFinish) {
		secure11SecSessionRepository.deleteByFinishIdx(requiredSecUserId,
			optionalFinish);
	}

	/**
	 *	ISecureSecSessionByFinishIdxKey based lock method for object-cored access.
	 *
	 *		@param key The ISecureSecSessionByFinishIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteByFinishIdx(ISecureSecSessionByFinishIdxKey key) {
		secure11SecSessionRepository.deleteByFinishIdx(key.getRequiredSecUserId(), key.getOptionalFinish());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalSecProxyId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteBySecProxyIdx(@Param("secProxyId") ICFKeyHash384 optionalSecProxyId) {
		secure11SecSessionRepository.deleteBySecProxyIdx(optionalSecProxyId);
	}

	/**
	 *	ISecureSecSessionBySecProxyIdxKey based lock method for object-cored access.
	 *
	 *		@param key The ISecureSecSessionBySecProxyIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteBySecProxyIdx(ISecureSecSessionBySecProxyIdxKey key) {
		secure11SecSessionRepository.deleteBySecProxyIdx(key.getOptionalSecProxyId());
	}

}
