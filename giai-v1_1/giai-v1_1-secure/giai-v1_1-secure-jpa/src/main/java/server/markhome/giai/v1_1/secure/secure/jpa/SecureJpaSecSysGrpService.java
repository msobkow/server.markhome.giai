// Description: Java 25 Spring JPA Service for SecSysGrp

/*
 *	server.markhome.giai.BusModel
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	server.markhome.giai.busmodel - Guided Intelligence Architecture Implementation v1.1.42 BusModel - Business Model
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *	
 *	Licensed under the GNU General Public License, Version 3.0 or later with classpath exception, or under a Commercial License
 *	purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal
 *	requirements for your product and tool development plans, arrange payment using Canadian legal currency transfer facilities,
 *	and receive your customized Commercial License granting permission to extend and enhance the GNU GPL 3.0 or later licensed
 *	code base that comprises the Guided Intelligence Business Model definition and implementation.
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
 *	Service for the SecureSecSysGrp entities defined in server.markhome.giai.v1_1.secure.secure.jpa
 *	using the SecureSecSysGrpRepository to access them.
 */
@Service("secure11JpaSecSysGrpService")
public class SecureJpaSecSysGrpService {

	@Autowired
	@Qualifier("secure11EntityManagerFactory")
	private LocalContainerEntityManagerFactoryBean secure11EntityManagerFactory;

	@Autowired
	private SecureJpaSecSysGrpRepository secure11SecSysGrpRepository;

	/**
	 *	Create an entity, generating any database keys required along the way.
	 *
	 *		@param	data	The entity to be instantiated; must be a specific instance of SecureJpaSecSysGrp, not a subclass.
	 *
	 *		@return The updated/created entity.
	 */
	@Transactional(propagation = Propagation.REQUIRED,rollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecSysGrp create(SecureJpaSecSysGrp data) {
		final String S_ProcName = "create";
		if (data == null) {
			return( null );
		}
		ICFKeyHash256 originalRequiredSecSysGrpId = data.getRequiredSecSysGrpId();
		boolean generatedRequiredSecSysGrpId = false;
		if(data.getRequiredName() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredName");
		}
		if(data.getRequiredSecLevel() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredSecLevel");
		}
		try {
			if(data.getPKey() != null && !data.getPKey().isNull() && secure11SecSysGrpRepository.existsById(($implCommaIJavaOptAtomType$)data.getPKey())) {
				return( (SecureJpaSecSysGrp)(secure11SecSysGrpRepository.findById(($implCommaIJavaOptAtomType$)(data.getPKey())).get()));
			}
			if (data.getRequiredRevision() <= 0) {
				data.setRequiredRevision(1);
			}
			if (data.getRequiredSecSysGrpId() == null || data.getRequiredSecSysGrpId().isNull()) {
				data.setRequiredSecSysGrpId(new CFDbKeyHash256(0));
				generatedRequiredSecSysGrpId = true;
			}
			LocalDateTime now = LocalDateTime.now();
			data.setCreatedAt(now);
			data.setUpdatedAt(now);
			return secure11SecSysGrpRepository.save(data);
		}
		catch(Exception ex) {
				if(generatedRequiredSecSysGrpId) {
					data.setRequiredSecSysGrpId(originalRequiredSecSysGrpId);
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
	public SecureJpaSecSysGrp update(SecureJpaSecSysGrp data) {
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
		if(data.getRequiredName() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredName");
		}
		if(data.getRequiredSecLevel() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredSecLevel");
		}
		// Ensure the entity exists and that the revision matches
		SecureJpaSecSysGrp existing = secure11SecSysGrpRepository.findById(($implCommaIJavaOptAtomType$)(data.getPKey()))
			.orElseThrow(() -> new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey()));
		if (existing.getRequiredRevision() != data.getRequiredRevision()) {
			throw new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey());
		}
		// Apply superior data relationships of SecureSecSysGrp to existing object
		// Apply data columns of SecureSecSysGrp to existing object
		existing.setRequiredName(data.getRequiredName());
		existing.setRequiredSecLevel(data.getRequiredSecLevel());
		// Update the audit columns
		data.setUpdatedAt(LocalDateTime.now());
		// Save the changes we've made
		return secure11SecSysGrpRepository.save(existing);
	}

	/**
	 *	Argument-cored find database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredSecSysGrpId
	 *
	 *		@return The retrieved entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecSysGrp find(@Param("secSysGrpId") ICFKeyHash256 requiredSecSysGrpId) {
		return( secure11SecSysGrpRepository.get(requiredSecSysGrpId));
	}

	/**
	 *	Retrieve all entities from the repository
	 *
	 *		@return The list of retrieved entities, which may be empty
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecSysGrp> findAll() {
		return( secure11SecSysGrpRepository.findAll() );
	}

	// SecureSecSysGrp specified index finders

	/**
	 *	Find an entity using the columns of the ISecureSecSysGrpByUNameIdxKey as arguments.
	 *
	 *		@param requiredName
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecSysGrp findByUNameIdx(@Param("name") String requiredName) {
		return( secure11SecSysGrpRepository.findByUNameIdx(requiredName));
	}

	/**
	 *	ISecureSecSysGrpByUNameIdxKey entity finder convenience method for object-cored access.
	 *
	 *		@param key The ISecureSecSysGrpByUNameIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecSysGrp findByUNameIdx(ISecureSecSysGrpByUNameIdxKey key) {
		return( secure11SecSysGrpRepository.findByUNameIdx(key.getRequiredName()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the ISecureSecSysGrpBySecLevelIdxKey as arguments.
	 *
	 *		@param requiredSecLevel
	 *
	 *		@return List&lt;SecureJpaSecSysGrp&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecSysGrp> findBySecLevelIdx(@Param("secLevel") ISecurePubSchema.SecLevelEnum requiredSecLevel) {
		return( secure11SecSysGrpRepository.findBySecLevelIdx(requiredSecLevel));
	}

	/**
	 *	ISecureSecSysGrpBySecLevelIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The ISecureSecSysGrpBySecLevelIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecSysGrp> findBySecLevelIdx(ISecureSecSysGrpBySecLevelIdxKey key) {
		return( secure11SecSysGrpRepository.findBySecLevelIdx(key.getRequiredSecLevel()));
	}

	// SecureSecSysGrp specified lock-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecSysGrpId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecSysGrp lockByIdIdx(@Param("secSysGrpId") ICFKeyHash256 requiredSecSysGrpId) {
		return( secure11SecSysGrpRepository.lockByIdIdx(requiredSecSysGrpId));
	}

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredName
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecSysGrp lockByUNameIdx(@Param("name") String requiredName) {
		return( secure11SecSysGrpRepository.lockByUNameIdx(requiredName));
	}

	/**
	 *	ISecureSecSysGrpByUNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaSecSysGrp lockByUNameIdx(ISecureSecSysGrpByUNameIdxKey key) {
		return( secure11SecSysGrpRepository.lockByUNameIdx(key.getRequiredName()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecLevel
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecSysGrp> lockBySecLevelIdx(@Param("secLevel") ISecurePubSchema.SecLevelEnum requiredSecLevel) {
		return( secure11SecSysGrpRepository.lockBySecLevelIdx(requiredSecLevel));
	}

	/**
	 *	ISecureSecSysGrpBySecLevelIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaSecSysGrp> lockBySecLevelIdx(ISecureSecSysGrpBySecLevelIdxKey key) {
		return( secure11SecSysGrpRepository.lockBySecLevelIdx(key.getRequiredSecLevel()));
	}

	// SecureSecSysGrp specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecSysGrpId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteByIdIdx(@Param("secSysGrpId") ICFKeyHash256 requiredSecSysGrpId) {
		secure11SecSysGrpRepository.deleteByIdIdx(requiredSecSysGrpId);
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredName
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteByUNameIdx(@Param("name") String requiredName) {
		secure11SecSysGrpRepository.deleteByUNameIdx(requiredName);
	}

	/**
	 *	ISecureSecSysGrpByUNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The ISecureSecSysGrpByUNameIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteByUNameIdx(ISecureSecSysGrpByUNameIdxKey key) {
		secure11SecSysGrpRepository.deleteByUNameIdx(key.getRequiredName());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecLevel
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteBySecLevelIdx(@Param("secLevel") ISecurePubSchema.SecLevelEnum requiredSecLevel) {
		secure11SecSysGrpRepository.deleteBySecLevelIdx(requiredSecLevel);
	}

	/**
	 *	ISecureSecSysGrpBySecLevelIdxKey based lock method for object-cored access.
	 *
	 *		@param key The ISecureSecSysGrpBySecLevelIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteBySecLevelIdx(ISecureSecSysGrpBySecLevelIdxKey key) {
		secure11SecSysGrpRepository.deleteBySecLevelIdx(key.getRequiredSecLevel());
	}

}
