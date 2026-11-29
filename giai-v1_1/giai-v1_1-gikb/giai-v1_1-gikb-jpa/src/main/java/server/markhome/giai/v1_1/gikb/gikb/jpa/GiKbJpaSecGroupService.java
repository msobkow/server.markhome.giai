// Description: Java 25 Spring JPA Service for SecGroup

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
 *	Service for the GiKbSecGroup entities defined in server.markhome.giai.v1_1.gikb.gikb.jpa
 *	using the GiKbSecGroupRepository to access them.
 */
@Service("gikb11JpaSecGroupService")
public class GiKbJpaSecGroupService {

	@Autowired
	@Qualifier("gikb11EntityManagerFactory")
	private LocalContainerEntityManagerFactoryBean gikb11EntityManagerFactory;

	@Autowired
	private GiKbJpaSecGroupRepository gikb11SecGroupRepository;

	/**
	 *	Create an entity, generating any database keys required along the way.
	 *
	 *		@param	data	The entity to be instantiated; must be a specific instance of GiKbJpaSecGroup, not a subclass.
	 *
	 *		@return The updated/created entity.
	 */
	@Transactional(propagation = Propagation.REQUIRED,rollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGroup create(GiKbJpaSecGroup data) {
		final String S_ProcName = "create";
		if (data == null) {
			return( null );
		}
		int originalRequiredSecGroupId = data.getPKey().getRequiredSecGroupId();
		boolean generatedRequiredSecGroupId = false;
		if (data.getRequiredContainerCluster() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Container",
				"Container",
				"data.requiredContainerCluster",
				"data.requiredContainerCluster",
				"Cluster",
				"Cluster",
				null);
		}
		if(data.getRequiredName() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredName");
		}
		try {
			if(data.getPKey() != null && gikb11SecGroupRepository.existsById((GiKbJpaSecGroupPKey)data.getPKey())) {
				return( (GiKbJpaSecGroup)(gikb11SecGroupRepository.findById((GiKbJpaSecGroupPKey)(data.getPKey())).get()));
			}
			if (data.getRequiredRevision() <= 0) {
				data.setRequiredRevision(1);
			}
			LocalDateTime now = LocalDateTime.now();
			data.setCreatedAt(now);
			data.setUpdatedAt(now);
			return gikb11SecGroupRepository.save(data);
		}
		catch(Exception ex) {
				if(generatedRequiredSecGroupId) {
					data.setRequiredSecGroupId(originalRequiredSecGroupId);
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
	public GiKbJpaSecGroup update(GiKbJpaSecGroup data) {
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
		if (data.getRequiredContainerCluster() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Container",
				"Container",
				"data.requiredContainerCluster",
				"data.requiredContainerCluster",
				"Cluster",
				"Cluster",
				null);
		}
		if(data.getRequiredName() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredName");
		}
		// Ensure the entity exists and that the revision matches
		GiKbJpaSecGroup existing = gikb11SecGroupRepository.findById((GiKbJpaSecGroupPKey)(data.getPKey()))
			.orElseThrow(() -> new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey()));
		if (existing.getRequiredRevision() != data.getRequiredRevision()) {
			throw new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey());
		}
		// Apply superior data relationships of GiKbSecGroup to existing object
		// Apply data columns of GiKbSecGroup to existing object
		existing.setRequiredName(data.getRequiredName());
		existing.setRequiredIsVisible(data.getRequiredIsVisible());
		// Update the audit columns
		data.setUpdatedAt(LocalDateTime.now());
		// Save the changes we've made
		return gikb11SecGroupRepository.save(existing);
	}

	/**
	 *	Argument-cored find database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredClusterId
	 *		@param requiredSecGroupId
	 *
	 *		@return The retrieved entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGroup find(@Param("clusterId") long requiredClusterId,
		@Param("secGroupId") int requiredSecGroupId) {
		return( gikb11SecGroupRepository.get(requiredClusterId,
			requiredSecGroupId));
	}

	/**
	 *	IGiKbSecGroupPKey based find method for object-cored access.
	 *
	 *		@param key The key of the entity to be find.
	 *
	 *		@return The entity find, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGroup find(IGiKbSecGroupPKey key) {
		return( gikb11SecGroupRepository.get(key.getRequiredClusterId(), key.getRequiredSecGroupId()));
	}

	/**
	 *	Retrieve all entities from the repository
	 *
	 *		@return The list of retrieved entities, which may be empty
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecGroup> findAll() {
		return( gikb11SecGroupRepository.findAll() );
	}

	// GiKbSecGroup specified index finders

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbSecGroupByClusterIdxKey as arguments.
	 *
	 *		@param requiredClusterId
	 *
	 *		@return List&lt;GiKbJpaSecGroup&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecGroup> findByClusterIdx(@Param("clusterId") long requiredClusterId) {
		return( gikb11SecGroupRepository.findByClusterIdx(requiredClusterId));
	}

	/**
	 *	IGiKbSecGroupByClusterIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbSecGroupByClusterIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecGroup> findByClusterIdx(IGiKbSecGroupByClusterIdxKey key) {
		return( gikb11SecGroupRepository.findByClusterIdx(key.getRequiredClusterId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbSecGroupByClusterVisIdxKey as arguments.
	 *
	 *		@param requiredClusterId
	 *		@param requiredIsVisible
	 *
	 *		@return List&lt;GiKbJpaSecGroup&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecGroup> findByClusterVisIdx(@Param("clusterId") long requiredClusterId,
		@Param("isVisible") boolean requiredIsVisible) {
		return( gikb11SecGroupRepository.findByClusterVisIdx(requiredClusterId,
			requiredIsVisible));
	}

	/**
	 *	IGiKbSecGroupByClusterVisIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbSecGroupByClusterVisIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecGroup> findByClusterVisIdx(IGiKbSecGroupByClusterVisIdxKey key) {
		return( gikb11SecGroupRepository.findByClusterVisIdx(key.getRequiredClusterId(), key.getRequiredIsVisible()));
	}

	/**
	 *	Find an entity using the columns of the IGiKbSecGroupByUNameIdxKey as arguments.
	 *
	 *		@param requiredClusterId
	 *		@param requiredName
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGroup findByUNameIdx(@Param("clusterId") long requiredClusterId,
		@Param("name") String requiredName) {
		return( gikb11SecGroupRepository.findByUNameIdx(requiredClusterId,
			requiredName));
	}

	/**
	 *	IGiKbSecGroupByUNameIdxKey entity finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbSecGroupByUNameIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGroup findByUNameIdx(IGiKbSecGroupByUNameIdxKey key) {
		return( gikb11SecGroupRepository.findByUNameIdx(key.getRequiredClusterId(), key.getRequiredName()));
	}

	// GiKbSecGroup specified lock-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *		@param requiredSecGroupId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGroup lockByIdIdx(@Param("clusterId") long requiredClusterId,
		@Param("secGroupId") int requiredSecGroupId) {
		return( gikb11SecGroupRepository.lockByIdIdx(requiredClusterId,
			requiredSecGroupId));
	}

	/**
	 *	IGiKbSecGroupPKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGroup lockByIdIdx(IGiKbSecGroupPKey key) {
		return( gikb11SecGroupRepository.lockByIdIdx(key.getRequiredClusterId(), key.getRequiredSecGroupId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecGroup> lockByClusterIdx(@Param("clusterId") long requiredClusterId) {
		return( gikb11SecGroupRepository.lockByClusterIdx(requiredClusterId));
	}

	/**
	 *	IGiKbSecGroupByClusterIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecGroup> lockByClusterIdx(IGiKbSecGroupByClusterIdxKey key) {
		return( gikb11SecGroupRepository.lockByClusterIdx(key.getRequiredClusterId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *		@param requiredIsVisible
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecGroup> lockByClusterVisIdx(@Param("clusterId") long requiredClusterId,
		@Param("isVisible") boolean requiredIsVisible) {
		return( gikb11SecGroupRepository.lockByClusterVisIdx(requiredClusterId,
			requiredIsVisible));
	}

	/**
	 *	IGiKbSecGroupByClusterVisIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecGroup> lockByClusterVisIdx(IGiKbSecGroupByClusterVisIdxKey key) {
		return( gikb11SecGroupRepository.lockByClusterVisIdx(key.getRequiredClusterId(), key.getRequiredIsVisible()));
	}

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *		@param requiredName
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGroup lockByUNameIdx(@Param("clusterId") long requiredClusterId,
		@Param("name") String requiredName) {
		return( gikb11SecGroupRepository.lockByUNameIdx(requiredClusterId,
			requiredName));
	}

	/**
	 *	IGiKbSecGroupByUNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGroup lockByUNameIdx(IGiKbSecGroupByUNameIdxKey key) {
		return( gikb11SecGroupRepository.lockByUNameIdx(key.getRequiredClusterId(), key.getRequiredName()));
	}

	// GiKbSecGroup specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *		@param requiredSecGroupId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByIdIdx(@Param("clusterId") long requiredClusterId,
		@Param("secGroupId") int requiredSecGroupId) {
		gikb11SecGroupRepository.deleteByIdIdx(requiredClusterId,
			requiredSecGroupId);
	}

	/**
	 *	IGiKbSecGroupByIdIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbSecGroupByIdIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByIdIdx(IGiKbSecGroupPKey key) {
		gikb11SecGroupRepository.deleteByIdIdx(key.getRequiredClusterId(), key.getRequiredSecGroupId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByClusterIdx(@Param("clusterId") long requiredClusterId) {
		gikb11SecGroupRepository.deleteByClusterIdx(requiredClusterId);
	}

	/**
	 *	IGiKbSecGroupByClusterIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbSecGroupByClusterIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByClusterIdx(IGiKbSecGroupByClusterIdxKey key) {
		gikb11SecGroupRepository.deleteByClusterIdx(key.getRequiredClusterId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *		@param requiredIsVisible
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByClusterVisIdx(@Param("clusterId") long requiredClusterId,
		@Param("isVisible") boolean requiredIsVisible) {
		gikb11SecGroupRepository.deleteByClusterVisIdx(requiredClusterId,
			requiredIsVisible);
	}

	/**
	 *	IGiKbSecGroupByClusterVisIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbSecGroupByClusterVisIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByClusterVisIdx(IGiKbSecGroupByClusterVisIdxKey key) {
		gikb11SecGroupRepository.deleteByClusterVisIdx(key.getRequiredClusterId(), key.getRequiredIsVisible());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *		@param requiredName
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByUNameIdx(@Param("clusterId") long requiredClusterId,
		@Param("name") String requiredName) {
		gikb11SecGroupRepository.deleteByUNameIdx(requiredClusterId,
			requiredName);
	}

	/**
	 *	IGiKbSecGroupByUNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbSecGroupByUNameIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByUNameIdx(IGiKbSecGroupByUNameIdxKey key) {
		gikb11SecGroupRepository.deleteByUNameIdx(key.getRequiredClusterId(), key.getRequiredName());
	}

}
