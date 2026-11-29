// Description: Java 25 Spring JPA Service for SecUser

/*
 *	server.markhome.giai.GiKb
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	server.markhome.giai.gikb - Guided Intelligence Architecture Implementation v1.1.42 GiKB - Guided Intelligence Knowledge Base
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *	
 *	Licensed under the GNU General Public License, Version 3.0 or later with classpath exception, or under a Commercial License
 *	purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal
 *	requirements for your product and tool development plans, arrange payment using Canadian legal currency transfer facilities,
 *	and receive your customized Commercial License granting permission to extend and enhance the GNU GPL 3.0 or later licensed
 *	code base that comprises the Guided Intelligence Knowledge Base definition and implementation.
 *	
 *	In the event that you purchase a Commercial Development License, your License will be terminated if your organization distributes the application source
 *	code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or if you violate
 *	International or Canadian Legal Restrictions on Software Development and Deployment.
 *	
 *	In the event that you purchase a Commercial Distribution License, your License will be terminated if your oganization is rebranded, merged, or restructured.
 *	
 *	In the event that you purchase a Transferrable Commercial License, your License is only terminated if your organization develops or produces illegal software
 *	tools and technologies according to International Treaty Law, or Laws of the Country of Canada, in accordance with the legal restrictions on Canadian Application
 *	Source Code Development, Deployment, and Distribution.
 *	
 *	Any one of these Licenses comprises your organization's "License". You may not use these files nor derive variations of them except in compliance with the
 *	License or Commercial License applicable to the source code files in question.
 *	
 *	Samples of the Commercial License permission grants are available at the following URL.  You should also have received samples of the commercial licenses with
 *	this module of application code or configuration and driver data.
 *	
 *		https://msobkow.github.io/mark-stephen-sobkows-licenses/
 *		file:sample-giai-v1_1-ethical-development-license.txt
 *		file:sample-giai-v1_1-ethical-deployment-license.txt
 *		file:sample-giai-v1_1-ethical-distribution-license.txt
 *		file:sample-giai-v1_1-transferrable-ethical-license.txt
 *	
 *	but do not actually grant any permissions to your organization as they have not yet been negotiated for, paid for, or delivered to your organization; they are
 *	only examples of what permissions the Commercial Licenses grant.
 *	
 *	You may obtain a copy of the General Public License at:
 *	
 *		http://gnu.org/
 *	
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *	
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen Sobkow
 *	for a commercial license at mark.sobkow@gmail.com.
 *	
 *	SPDX-License-Identifier: GPL-3.0-or-later
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-development-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-deployment-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-distribution-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-transferrable-ethical-license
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
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import server.markhome.giai.v1_1.gikb.gikb.*;

/**
 *	Service for the GiKbSecUser entities defined in server.markhome.giai.v1_1.gikb.gikb.jpa
 *	using the GiKbSecUserRepository to access them.
 */
@Service("gikb11JpaSecUserService")
public class GiKbJpaSecUserService {

	@Autowired
	@Qualifier("gikb11EntityManagerFactory")
	private LocalContainerEntityManagerFactoryBean gikb11EntityManagerFactory;

	@Autowired
	private GiKbJpaSecUserRepository gikb11SecUserRepository;

	/**
	 *	Create an entity, generating any database keys required along the way.
	 *
	 *		@param	data	The entity to be instantiated; must be a specific instance of GiKbJpaSecUser, not a subclass.
	 *
	 *		@return The updated/created entity.
	 */
	@Transactional(propagation = Propagation.REQUIRED,rollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecUser create(GiKbJpaSecUser data) {
		final String S_ProcName = "create";
		if (data == null) {
			return( null );
		}
		UUID originalRequiredSecUserId = data.getRequiredSecUserId();
		boolean generatedRequiredSecUserId = false;
		if(data.getRequiredLoginId() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredLoginId");
		}
		if(data.getRequiredEMailAddress() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredEMailAddress");
		}
		if(data.getRequiredPasswordHash() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredPasswordHash");
		}
		try {
			if(data.getPKey() != null && gikb11SecUserRepository.existsById(($implCommaIJavaOptAtomType$)data.getPKey())) {
				return( (GiKbJpaSecUser)(gikb11SecUserRepository.findById(($implCommaIJavaOptAtomType$)(data.getPKey())).get()));
			}
			if (data.getRequiredRevision() <= 0) {
				data.setRequiredRevision(1);
			}
			if (data.getRequiredSecUserId() == null) {
				data.setRequiredSecUserId(UUID.randomUUID());
				generatedRequiredSecUserId = true;
			}
			LocalDateTime now = LocalDateTime.now();
			data.setCreatedAt(now);
			data.setUpdatedAt(now);
			return gikb11SecUserRepository.save(data);
		}
		catch(Exception ex) {
				if(generatedRequiredSecUserId) {
					data.setRequiredSecUserId(originalRequiredSecUserId);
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
	@Transactional(propagation = Propagation.REQUIRED,rollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecUser update(GiKbJpaSecUser data) {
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
		if(data.getRequiredLoginId() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredLoginId");
		}
		if(data.getRequiredEMailAddress() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredEMailAddress");
		}
		if(data.getRequiredPasswordHash() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredPasswordHash");
		}
		// Ensure the entity exists and that the revision matches
		GiKbJpaSecUser existing = gikb11SecUserRepository.findById(($implCommaIJavaOptAtomType$)(data.getPKey()))
			.orElseThrow(() -> new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey()));
		if (existing.getRequiredRevision() != data.getRequiredRevision()) {
			throw new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey());
		}
		// Apply superior data relationships of GiKbSecUser to existing object
		existing.setOptionalLookupDefDev(data.getOptionalLookupDefDev());
		// Apply data columns of GiKbSecUser to existing object
		existing.setRequiredLoginId(data.getRequiredLoginId());
		existing.setRequiredEMailAddress(data.getRequiredEMailAddress());
		existing.setOptionalEMailConfirmUuid(data.getOptionalEMailConfirmUuid());
		existing.setOptionalDfltDevUserId(data.getOptionalDfltDevUserId());
		existing.setOptionalDfltDevName(data.getOptionalDfltDevName());
		existing.setRequiredPasswordHash(data.getRequiredPasswordHash());
		existing.setOptionalPasswordResetUuid(data.getOptionalPasswordResetUuid());
		// Update the audit columns
		data.setUpdatedAt(LocalDateTime.now());
		// Save the changes we've made
		return gikb11SecUserRepository.save(existing);
	}

	/**
	 *	Argument-cored find database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredSecUserId
	 *
	 *		@return The retrieved entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecUser find(@Param("secUserId") UUID requiredSecUserId) {
		return( gikb11SecUserRepository.get(requiredSecUserId));
	}

	/**
	 *	Retrieve all entities from the repository
	 *
	 *		@return The list of retrieved entities, which may be empty
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecUser> findAll() {
		return( gikb11SecUserRepository.findAll() );
	}

	// GiKbSecUser specified index finders

	/**
	 *	Find an entity using the columns of the IGiKbSecUserByULoginIdxKey as arguments.
	 *
	 *		@param requiredLoginId
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecUser findByULoginIdx(@Param("loginId") String requiredLoginId) {
		return( gikb11SecUserRepository.findByULoginIdx(requiredLoginId));
	}

	/**
	 *	IGiKbSecUserByULoginIdxKey entity finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbSecUserByULoginIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecUser findByULoginIdx(IGiKbSecUserByULoginIdxKey key) {
		return( gikb11SecUserRepository.findByULoginIdx(key.getRequiredLoginId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbSecUserByEMConfIdxKey as arguments.
	 *
	 *		@param optionalEMailConfirmUuid
	 *
	 *		@return List&lt;GiKbJpaSecUser&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecUser> findByEMConfIdx(@Param("eMailConfirmUuid") UUID optionalEMailConfirmUuid) {
		return( gikb11SecUserRepository.findByEMConfIdx(optionalEMailConfirmUuid));
	}

	/**
	 *	IGiKbSecUserByEMConfIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbSecUserByEMConfIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecUser> findByEMConfIdx(IGiKbSecUserByEMConfIdxKey key) {
		return( gikb11SecUserRepository.findByEMConfIdx(key.getOptionalEMailConfirmUuid()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbSecUserByPwdResetIdxKey as arguments.
	 *
	 *		@param optionalPasswordResetUuid
	 *
	 *		@return List&lt;GiKbJpaSecUser&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecUser> findByPwdResetIdx(@Param("passwordResetUuid") UUID optionalPasswordResetUuid) {
		return( gikb11SecUserRepository.findByPwdResetIdx(optionalPasswordResetUuid));
	}

	/**
	 *	IGiKbSecUserByPwdResetIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbSecUserByPwdResetIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecUser> findByPwdResetIdx(IGiKbSecUserByPwdResetIdxKey key) {
		return( gikb11SecUserRepository.findByPwdResetIdx(key.getOptionalPasswordResetUuid()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbSecUserByDefDevIdxKey as arguments.
	 *
	 *		@param optionalDfltDevUserId
	 *		@param optionalDfltDevName
	 *
	 *		@return List&lt;GiKbJpaSecUser&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecUser> findByDefDevIdx(@Param("dfltDevUserId") UUID optionalDfltDevUserId,
		@Param("dfltDevName") String optionalDfltDevName) {
		return( gikb11SecUserRepository.findByDefDevIdx(optionalDfltDevUserId,
			optionalDfltDevName));
	}

	/**
	 *	IGiKbSecUserByDefDevIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbSecUserByDefDevIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecUser> findByDefDevIdx(IGiKbSecUserByDefDevIdxKey key) {
		return( gikb11SecUserRepository.findByDefDevIdx(key.getOptionalDfltDevUserId(), key.getOptionalDfltDevName()));
	}

	// GiKbSecUser specified lock-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecUserId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecUser lockByIdIdx(@Param("secUserId") UUID requiredSecUserId) {
		return( gikb11SecUserRepository.lockByIdIdx(requiredSecUserId));
	}

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredLoginId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecUser lockByULoginIdx(@Param("loginId") String requiredLoginId) {
		return( gikb11SecUserRepository.lockByULoginIdx(requiredLoginId));
	}

	/**
	 *	IGiKbSecUserByULoginIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecUser lockByULoginIdx(IGiKbSecUserByULoginIdxKey key) {
		return( gikb11SecUserRepository.lockByULoginIdx(key.getRequiredLoginId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalEMailConfirmUuid
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecUser> lockByEMConfIdx(@Param("eMailConfirmUuid") UUID optionalEMailConfirmUuid) {
		return( gikb11SecUserRepository.lockByEMConfIdx(optionalEMailConfirmUuid));
	}

	/**
	 *	IGiKbSecUserByEMConfIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecUser> lockByEMConfIdx(IGiKbSecUserByEMConfIdxKey key) {
		return( gikb11SecUserRepository.lockByEMConfIdx(key.getOptionalEMailConfirmUuid()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalPasswordResetUuid
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecUser> lockByPwdResetIdx(@Param("passwordResetUuid") UUID optionalPasswordResetUuid) {
		return( gikb11SecUserRepository.lockByPwdResetIdx(optionalPasswordResetUuid));
	}

	/**
	 *	IGiKbSecUserByPwdResetIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecUser> lockByPwdResetIdx(IGiKbSecUserByPwdResetIdxKey key) {
		return( gikb11SecUserRepository.lockByPwdResetIdx(key.getOptionalPasswordResetUuid()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalDfltDevUserId
	 *		@param optionalDfltDevName
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecUser> lockByDefDevIdx(@Param("dfltDevUserId") UUID optionalDfltDevUserId,
		@Param("dfltDevName") String optionalDfltDevName) {
		return( gikb11SecUserRepository.lockByDefDevIdx(optionalDfltDevUserId,
			optionalDfltDevName));
	}

	/**
	 *	IGiKbSecUserByDefDevIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecUser> lockByDefDevIdx(IGiKbSecUserByDefDevIdxKey key) {
		return( gikb11SecUserRepository.lockByDefDevIdx(key.getOptionalDfltDevUserId(), key.getOptionalDfltDevName()));
	}

	// GiKbSecUser specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecUserId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByIdIdx(@Param("secUserId") UUID requiredSecUserId) {
		gikb11SecUserRepository.deleteByIdIdx(requiredSecUserId);
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredLoginId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByULoginIdx(@Param("loginId") String requiredLoginId) {
		gikb11SecUserRepository.deleteByULoginIdx(requiredLoginId);
	}

	/**
	 *	IGiKbSecUserByULoginIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbSecUserByULoginIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByULoginIdx(IGiKbSecUserByULoginIdxKey key) {
		gikb11SecUserRepository.deleteByULoginIdx(key.getRequiredLoginId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalEMailConfirmUuid
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByEMConfIdx(@Param("eMailConfirmUuid") UUID optionalEMailConfirmUuid) {
		gikb11SecUserRepository.deleteByEMConfIdx(optionalEMailConfirmUuid);
	}

	/**
	 *	IGiKbSecUserByEMConfIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbSecUserByEMConfIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByEMConfIdx(IGiKbSecUserByEMConfIdxKey key) {
		gikb11SecUserRepository.deleteByEMConfIdx(key.getOptionalEMailConfirmUuid());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalPasswordResetUuid
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByPwdResetIdx(@Param("passwordResetUuid") UUID optionalPasswordResetUuid) {
		gikb11SecUserRepository.deleteByPwdResetIdx(optionalPasswordResetUuid);
	}

	/**
	 *	IGiKbSecUserByPwdResetIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbSecUserByPwdResetIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByPwdResetIdx(IGiKbSecUserByPwdResetIdxKey key) {
		gikb11SecUserRepository.deleteByPwdResetIdx(key.getOptionalPasswordResetUuid());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalDfltDevUserId
	 *		@param optionalDfltDevName
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByDefDevIdx(@Param("dfltDevUserId") UUID optionalDfltDevUserId,
		@Param("dfltDevName") String optionalDfltDevName) {
		gikb11SecUserRepository.deleteByDefDevIdx(optionalDfltDevUserId,
			optionalDfltDevName);
	}

	/**
	 *	IGiKbSecUserByDefDevIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbSecUserByDefDevIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByDefDevIdx(IGiKbSecUserByDefDevIdxKey key) {
		gikb11SecUserRepository.deleteByDefDevIdx(key.getOptionalDfltDevUserId(), key.getOptionalDfltDevName());
	}

}
