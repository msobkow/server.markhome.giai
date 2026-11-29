// Description: Java 25 Spring JPA Service for SecForm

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
 *	Service for the GiKbSecForm entities defined in server.markhome.giai.v1_1.gikb.gikb.jpa
 *	using the GiKbSecFormRepository to access them.
 */
@Service("gikb11JpaSecFormService")
public class GiKbJpaSecFormService {

	@Autowired
	@Qualifier("gikb11EntityManagerFactory")
	private LocalContainerEntityManagerFactoryBean gikb11EntityManagerFactory;

	@Autowired
	private GiKbJpaSecFormRepository gikb11SecFormRepository;

	/**
	 *	Create an entity, generating any database keys required along the way.
	 *
	 *		@param	data	The entity to be instantiated; must be a specific instance of GiKbJpaSecForm, not a subclass.
	 *
	 *		@return The updated/created entity.
	 */
	@Transactional(propagation = Propagation.REQUIRED,rollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecForm create(GiKbJpaSecForm data) {
		final String S_ProcName = "create";
		if (data == null) {
			return( null );
		}
		int originalRequiredSecFormId = data.getPKey().getRequiredSecFormId();
		boolean generatedRequiredSecFormId = false;
		if (data.getRequiredOwnerCluster() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Owner",
				"Owner",
				"data.requiredOwnerCluster",
				"data.requiredOwnerCluster",
				"Cluster",
				"Cluster",
				null);
		}
		if (data.getRequiredContainerApplication() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Container",
				"Container",
				"data.requiredContainerApplication",
				"data.requiredContainerApplication",
				"SecApp",
				"SecApp",
				null);
		}
		if( data.getRequiredSecAppId() < IGiKbSecForm.SECAPPID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getRequiredSecAppId()",
				data.getRequiredSecAppId(),
				IGiKbSecForm.SECAPPID_MIN_VALUE );
		}
		if(data.getRequiredJEEServletMapName() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredJEEServletMapName");
		}
		try {
			if(data.getPKey() != null && gikb11SecFormRepository.existsById((GiKbJpaSecFormPKey)data.getPKey())) {
				return( (GiKbJpaSecForm)(gikb11SecFormRepository.findById((GiKbJpaSecFormPKey)(data.getPKey())).get()));
			}
			if (data.getRequiredRevision() <= 0) {
				data.setRequiredRevision(1);
			}
			LocalDateTime now = LocalDateTime.now();
			data.setCreatedAt(now);
			data.setUpdatedAt(now);
			return gikb11SecFormRepository.save(data);
		}
		catch(Exception ex) {
				if(generatedRequiredSecFormId) {
					data.setRequiredSecFormId(originalRequiredSecFormId);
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
	public GiKbJpaSecForm update(GiKbJpaSecForm data) {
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
		if (data.getRequiredOwnerCluster() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Owner",
				"Owner",
				"data.requiredOwnerCluster",
				"data.requiredOwnerCluster",
				"Cluster",
				"Cluster",
				null);
		}
		if (data.getRequiredContainerApplication() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Container",
				"Container",
				"data.requiredContainerApplication",
				"data.requiredContainerApplication",
				"SecApp",
				"SecApp",
				null);
		}
		if( data.getRequiredSecAppId() < IGiKbSecForm.SECAPPID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getRequiredSecAppId()",
				data.getRequiredSecAppId(),
				IGiKbSecForm.SECAPPID_MIN_VALUE );
		}
		if(data.getRequiredJEEServletMapName() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredJEEServletMapName");
		}
		// Ensure the entity exists and that the revision matches
		GiKbJpaSecForm existing = gikb11SecFormRepository.findById((GiKbJpaSecFormPKey)(data.getPKey()))
			.orElseThrow(() -> new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey()));
		if (existing.getRequiredRevision() != data.getRequiredRevision()) {
			throw new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey());
		}
		// Apply superior data relationships of GiKbSecForm to existing object
		existing.setRequiredContainerApplication(data.getRequiredContainerApplication());
		// Apply data columns of GiKbSecForm to existing object
		existing.setRequiredSecAppId(data.getRequiredSecAppId());
		existing.setRequiredJEEServletMapName(data.getRequiredJEEServletMapName());
		// Update the audit columns
		data.setUpdatedAt(LocalDateTime.now());
		// Save the changes we've made
		return gikb11SecFormRepository.save(existing);
	}

	/**
	 *	Argument-cored find database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredClusterId
	 *		@param requiredSecFormId
	 *
	 *		@return The retrieved entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecForm find(@Param("clusterId") long requiredClusterId,
		@Param("secFormId") int requiredSecFormId) {
		return( gikb11SecFormRepository.get(requiredClusterId,
			requiredSecFormId));
	}

	/**
	 *	IGiKbSecFormPKey based find method for object-cored access.
	 *
	 *		@param key The key of the entity to be find.
	 *
	 *		@return The entity find, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecForm find(IGiKbSecFormPKey key) {
		return( gikb11SecFormRepository.get(key.getRequiredClusterId(), key.getRequiredSecFormId()));
	}

	/**
	 *	Retrieve all entities from the repository
	 *
	 *		@return The list of retrieved entities, which may be empty
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecForm> findAll() {
		return( gikb11SecFormRepository.findAll() );
	}

	// GiKbSecForm specified index finders

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbSecFormByClusterIdxKey as arguments.
	 *
	 *		@param requiredClusterId
	 *
	 *		@return List&lt;GiKbJpaSecForm&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecForm> findByClusterIdx(@Param("clusterId") long requiredClusterId) {
		return( gikb11SecFormRepository.findByClusterIdx(requiredClusterId));
	}

	/**
	 *	IGiKbSecFormByClusterIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbSecFormByClusterIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecForm> findByClusterIdx(IGiKbSecFormByClusterIdxKey key) {
		return( gikb11SecFormRepository.findByClusterIdx(key.getRequiredClusterId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbSecFormBySecAppIdxKey as arguments.
	 *
	 *		@param requiredClusterId
	 *		@param requiredSecAppId
	 *
	 *		@return List&lt;GiKbJpaSecForm&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecForm> findBySecAppIdx(@Param("clusterId") long requiredClusterId,
		@Param("secAppId") int requiredSecAppId) {
		return( gikb11SecFormRepository.findBySecAppIdx(requiredClusterId,
			requiredSecAppId));
	}

	/**
	 *	IGiKbSecFormBySecAppIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbSecFormBySecAppIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecForm> findBySecAppIdx(IGiKbSecFormBySecAppIdxKey key) {
		return( gikb11SecFormRepository.findBySecAppIdx(key.getRequiredClusterId(), key.getRequiredSecAppId()));
	}

	/**
	 *	Find an entity using the columns of the IGiKbSecFormByUJEEServletIdxKey as arguments.
	 *
	 *		@param requiredClusterId
	 *		@param requiredSecAppId
	 *		@param requiredJEEServletMapName
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecForm findByUJEEServletIdx(@Param("clusterId") long requiredClusterId,
		@Param("secAppId") int requiredSecAppId,
		@Param("jEEServletMapName") String requiredJEEServletMapName) {
		return( gikb11SecFormRepository.findByUJEEServletIdx(requiredClusterId,
			requiredSecAppId,
			requiredJEEServletMapName));
	}

	/**
	 *	IGiKbSecFormByUJEEServletIdxKey entity finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbSecFormByUJEEServletIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecForm findByUJEEServletIdx(IGiKbSecFormByUJEEServletIdxKey key) {
		return( gikb11SecFormRepository.findByUJEEServletIdx(key.getRequiredClusterId(), key.getRequiredSecAppId(), key.getRequiredJEEServletMapName()));
	}

	// GiKbSecForm specified lock-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *		@param requiredSecFormId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecForm lockByIdIdx(@Param("clusterId") long requiredClusterId,
		@Param("secFormId") int requiredSecFormId) {
		return( gikb11SecFormRepository.lockByIdIdx(requiredClusterId,
			requiredSecFormId));
	}

	/**
	 *	IGiKbSecFormPKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecForm lockByIdIdx(IGiKbSecFormPKey key) {
		return( gikb11SecFormRepository.lockByIdIdx(key.getRequiredClusterId(), key.getRequiredSecFormId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecForm> lockByClusterIdx(@Param("clusterId") long requiredClusterId) {
		return( gikb11SecFormRepository.lockByClusterIdx(requiredClusterId));
	}

	/**
	 *	IGiKbSecFormByClusterIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecForm> lockByClusterIdx(IGiKbSecFormByClusterIdxKey key) {
		return( gikb11SecFormRepository.lockByClusterIdx(key.getRequiredClusterId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *		@param requiredSecAppId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecForm> lockBySecAppIdx(@Param("clusterId") long requiredClusterId,
		@Param("secAppId") int requiredSecAppId) {
		return( gikb11SecFormRepository.lockBySecAppIdx(requiredClusterId,
			requiredSecAppId));
	}

	/**
	 *	IGiKbSecFormBySecAppIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecForm> lockBySecAppIdx(IGiKbSecFormBySecAppIdxKey key) {
		return( gikb11SecFormRepository.lockBySecAppIdx(key.getRequiredClusterId(), key.getRequiredSecAppId()));
	}

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *		@param requiredSecAppId
	 *		@param requiredJEEServletMapName
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecForm lockByUJEEServletIdx(@Param("clusterId") long requiredClusterId,
		@Param("secAppId") int requiredSecAppId,
		@Param("jEEServletMapName") String requiredJEEServletMapName) {
		return( gikb11SecFormRepository.lockByUJEEServletIdx(requiredClusterId,
			requiredSecAppId,
			requiredJEEServletMapName));
	}

	/**
	 *	IGiKbSecFormByUJEEServletIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecForm lockByUJEEServletIdx(IGiKbSecFormByUJEEServletIdxKey key) {
		return( gikb11SecFormRepository.lockByUJEEServletIdx(key.getRequiredClusterId(), key.getRequiredSecAppId(), key.getRequiredJEEServletMapName()));
	}

	// GiKbSecForm specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *		@param requiredSecFormId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByIdIdx(@Param("clusterId") long requiredClusterId,
		@Param("secFormId") int requiredSecFormId) {
		gikb11SecFormRepository.deleteByIdIdx(requiredClusterId,
			requiredSecFormId);
	}

	/**
	 *	IGiKbSecFormByIdIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbSecFormByIdIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByIdIdx(IGiKbSecFormPKey key) {
		gikb11SecFormRepository.deleteByIdIdx(key.getRequiredClusterId(), key.getRequiredSecFormId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByClusterIdx(@Param("clusterId") long requiredClusterId) {
		gikb11SecFormRepository.deleteByClusterIdx(requiredClusterId);
	}

	/**
	 *	IGiKbSecFormByClusterIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbSecFormByClusterIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByClusterIdx(IGiKbSecFormByClusterIdxKey key) {
		gikb11SecFormRepository.deleteByClusterIdx(key.getRequiredClusterId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *		@param requiredSecAppId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteBySecAppIdx(@Param("clusterId") long requiredClusterId,
		@Param("secAppId") int requiredSecAppId) {
		gikb11SecFormRepository.deleteBySecAppIdx(requiredClusterId,
			requiredSecAppId);
	}

	/**
	 *	IGiKbSecFormBySecAppIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbSecFormBySecAppIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteBySecAppIdx(IGiKbSecFormBySecAppIdxKey key) {
		gikb11SecFormRepository.deleteBySecAppIdx(key.getRequiredClusterId(), key.getRequiredSecAppId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *		@param requiredSecAppId
	 *		@param requiredJEEServletMapName
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByUJEEServletIdx(@Param("clusterId") long requiredClusterId,
		@Param("secAppId") int requiredSecAppId,
		@Param("jEEServletMapName") String requiredJEEServletMapName) {
		gikb11SecFormRepository.deleteByUJEEServletIdx(requiredClusterId,
			requiredSecAppId,
			requiredJEEServletMapName);
	}

	/**
	 *	IGiKbSecFormByUJEEServletIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbSecFormByUJEEServletIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByUJEEServletIdx(IGiKbSecFormByUJEEServletIdxKey key) {
		gikb11SecFormRepository.deleteByUJEEServletIdx(key.getRequiredClusterId(), key.getRequiredSecAppId(), key.getRequiredJEEServletMapName());
	}

}
