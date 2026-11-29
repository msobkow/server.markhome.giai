// Description: Java 25 Spring JPA Service for SecGrpInc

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
 *	Service for the GiKbSecGrpInc entities defined in server.markhome.giai.v1_1.gikb.gikb.jpa
 *	using the GiKbSecGrpIncRepository to access them.
 */
@Service("gikb11JpaSecGrpIncService")
public class GiKbJpaSecGrpIncService {

	@Autowired
	@Qualifier("gikb11EntityManagerFactory")
	private LocalContainerEntityManagerFactoryBean gikb11EntityManagerFactory;

	@Autowired
	private GiKbJpaSecGrpIncRepository gikb11SecGrpIncRepository;

	/**
	 *	Create an entity, generating any database keys required along the way.
	 *
	 *		@param	data	The entity to be instantiated; must be a specific instance of GiKbJpaSecGrpInc, not a subclass.
	 *
	 *		@return The updated/created entity.
	 */
	@Transactional(propagation = Propagation.REQUIRED,rollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGrpInc create(GiKbJpaSecGrpInc data) {
		final String S_ProcName = "create";
		if (data == null) {
			return( null );
		}
		long originalRequiredSecGrpIncId = data.getPKey().getRequiredSecGrpIncId();
		boolean generatedRequiredSecGrpIncId = false;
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
		if (data.getRequiredContainerGroup() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Container",
				"Container",
				"data.requiredContainerGroup",
				"data.requiredContainerGroup",
				"SecGroup",
				"SecGroup",
				null);
		}
		if (data.getRequiredParentSubGroup() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Parent",
				"Parent",
				"data.requiredParentSubGroup",
				"data.requiredParentSubGroup",
				"SecGroup",
				"SecGroup",
				null);
		}
		if( data.getRequiredSecGroupId() < IGiKbSecGrpInc.SECGROUPID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getRequiredSecGroupId()",
				data.getRequiredSecGroupId(),
				IGiKbSecGrpInc.SECGROUPID_MIN_VALUE );
		}
		if( data.getRequiredIncludeGroupId() < IGiKbSecGrpInc.INCLUDEGROUPID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getRequiredIncludeGroupId()",
				data.getRequiredIncludeGroupId(),
				IGiKbSecGrpInc.INCLUDEGROUPID_MIN_VALUE );
		}
		try {
			if(data.getPKey() != null && gikb11SecGrpIncRepository.existsById((GiKbJpaSecGrpIncPKey)data.getPKey())) {
				return( (GiKbJpaSecGrpInc)(gikb11SecGrpIncRepository.findById((GiKbJpaSecGrpIncPKey)(data.getPKey())).get()));
			}
			if (data.getRequiredRevision() <= 0) {
				data.setRequiredRevision(1);
			}
			LocalDateTime now = LocalDateTime.now();
			data.setCreatedAt(now);
			data.setUpdatedAt(now);
			return gikb11SecGrpIncRepository.save(data);
		}
		catch(Exception ex) {
				if(generatedRequiredSecGrpIncId) {
					data.setRequiredSecGrpIncId(originalRequiredSecGrpIncId);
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
	public GiKbJpaSecGrpInc update(GiKbJpaSecGrpInc data) {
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
		if (data.getRequiredContainerGroup() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Container",
				"Container",
				"data.requiredContainerGroup",
				"data.requiredContainerGroup",
				"SecGroup",
				"SecGroup",
				null);
		}
		if (data.getRequiredParentSubGroup() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Parent",
				"Parent",
				"data.requiredParentSubGroup",
				"data.requiredParentSubGroup",
				"SecGroup",
				"SecGroup",
				null);
		}
		if( data.getRequiredSecGroupId() < IGiKbSecGrpInc.SECGROUPID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getRequiredSecGroupId()",
				data.getRequiredSecGroupId(),
				IGiKbSecGrpInc.SECGROUPID_MIN_VALUE );
		}
		if( data.getRequiredIncludeGroupId() < IGiKbSecGrpInc.INCLUDEGROUPID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getRequiredIncludeGroupId()",
				data.getRequiredIncludeGroupId(),
				IGiKbSecGrpInc.INCLUDEGROUPID_MIN_VALUE );
		}
		// Ensure the entity exists and that the revision matches
		GiKbJpaSecGrpInc existing = gikb11SecGrpIncRepository.findById((GiKbJpaSecGrpIncPKey)(data.getPKey()))
			.orElseThrow(() -> new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey()));
		if (existing.getRequiredRevision() != data.getRequiredRevision()) {
			throw new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey());
		}
		// Apply superior data relationships of GiKbSecGrpInc to existing object
		existing.setRequiredContainerGroup(data.getRequiredContainerGroup());
		existing.setRequiredParentSubGroup(data.getRequiredParentSubGroup());
		// Apply data columns of GiKbSecGrpInc to existing object
		existing.setRequiredSecGroupId(data.getRequiredSecGroupId());
		existing.setRequiredIncludeGroupId(data.getRequiredIncludeGroupId());
		// Update the audit columns
		data.setUpdatedAt(LocalDateTime.now());
		// Save the changes we've made
		return gikb11SecGrpIncRepository.save(existing);
	}

	/**
	 *	Argument-cored find database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredClusterId
	 *		@param requiredSecGrpIncId
	 *
	 *		@return The retrieved entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGrpInc find(@Param("clusterId") long requiredClusterId,
		@Param("secGrpIncId") long requiredSecGrpIncId) {
		return( gikb11SecGrpIncRepository.get(requiredClusterId,
			requiredSecGrpIncId));
	}

	/**
	 *	IGiKbSecGrpIncPKey based find method for object-cored access.
	 *
	 *		@param key The key of the entity to be find.
	 *
	 *		@return The entity find, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGrpInc find(IGiKbSecGrpIncPKey key) {
		return( gikb11SecGrpIncRepository.get(key.getRequiredClusterId(), key.getRequiredSecGrpIncId()));
	}

	/**
	 *	Retrieve all entities from the repository
	 *
	 *		@return The list of retrieved entities, which may be empty
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecGrpInc> findAll() {
		return( gikb11SecGrpIncRepository.findAll() );
	}

	// GiKbSecGrpInc specified index finders

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbSecGrpIncByClusterIdxKey as arguments.
	 *
	 *		@param requiredClusterId
	 *
	 *		@return List&lt;GiKbJpaSecGrpInc&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecGrpInc> findByClusterIdx(@Param("clusterId") long requiredClusterId) {
		return( gikb11SecGrpIncRepository.findByClusterIdx(requiredClusterId));
	}

	/**
	 *	IGiKbSecGrpIncByClusterIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbSecGrpIncByClusterIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecGrpInc> findByClusterIdx(IGiKbSecGrpIncByClusterIdxKey key) {
		return( gikb11SecGrpIncRepository.findByClusterIdx(key.getRequiredClusterId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbSecGrpIncByGroupIdxKey as arguments.
	 *
	 *		@param requiredClusterId
	 *		@param requiredSecGroupId
	 *
	 *		@return List&lt;GiKbJpaSecGrpInc&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecGrpInc> findByGroupIdx(@Param("clusterId") long requiredClusterId,
		@Param("secGroupId") int requiredSecGroupId) {
		return( gikb11SecGrpIncRepository.findByGroupIdx(requiredClusterId,
			requiredSecGroupId));
	}

	/**
	 *	IGiKbSecGrpIncByGroupIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbSecGrpIncByGroupIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecGrpInc> findByGroupIdx(IGiKbSecGrpIncByGroupIdxKey key) {
		return( gikb11SecGrpIncRepository.findByGroupIdx(key.getRequiredClusterId(), key.getRequiredSecGroupId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbSecGrpIncByIncludeIdxKey as arguments.
	 *
	 *		@param requiredClusterId
	 *		@param requiredIncludeGroupId
	 *
	 *		@return List&lt;GiKbJpaSecGrpInc&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecGrpInc> findByIncludeIdx(@Param("clusterId") long requiredClusterId,
		@Param("includeGroupId") int requiredIncludeGroupId) {
		return( gikb11SecGrpIncRepository.findByIncludeIdx(requiredClusterId,
			requiredIncludeGroupId));
	}

	/**
	 *	IGiKbSecGrpIncByIncludeIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbSecGrpIncByIncludeIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecGrpInc> findByIncludeIdx(IGiKbSecGrpIncByIncludeIdxKey key) {
		return( gikb11SecGrpIncRepository.findByIncludeIdx(key.getRequiredClusterId(), key.getRequiredIncludeGroupId()));
	}

	/**
	 *	Find an entity using the columns of the IGiKbSecGrpIncByUIncludeIdxKey as arguments.
	 *
	 *		@param requiredClusterId
	 *		@param requiredSecGroupId
	 *		@param requiredIncludeGroupId
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGrpInc findByUIncludeIdx(@Param("clusterId") long requiredClusterId,
		@Param("secGroupId") int requiredSecGroupId,
		@Param("includeGroupId") int requiredIncludeGroupId) {
		return( gikb11SecGrpIncRepository.findByUIncludeIdx(requiredClusterId,
			requiredSecGroupId,
			requiredIncludeGroupId));
	}

	/**
	 *	IGiKbSecGrpIncByUIncludeIdxKey entity finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbSecGrpIncByUIncludeIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGrpInc findByUIncludeIdx(IGiKbSecGrpIncByUIncludeIdxKey key) {
		return( gikb11SecGrpIncRepository.findByUIncludeIdx(key.getRequiredClusterId(), key.getRequiredSecGroupId(), key.getRequiredIncludeGroupId()));
	}

	// GiKbSecGrpInc specified lock-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *		@param requiredSecGrpIncId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGrpInc lockByIdIdx(@Param("clusterId") long requiredClusterId,
		@Param("secGrpIncId") long requiredSecGrpIncId) {
		return( gikb11SecGrpIncRepository.lockByIdIdx(requiredClusterId,
			requiredSecGrpIncId));
	}

	/**
	 *	IGiKbSecGrpIncPKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGrpInc lockByIdIdx(IGiKbSecGrpIncPKey key) {
		return( gikb11SecGrpIncRepository.lockByIdIdx(key.getRequiredClusterId(), key.getRequiredSecGrpIncId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecGrpInc> lockByClusterIdx(@Param("clusterId") long requiredClusterId) {
		return( gikb11SecGrpIncRepository.lockByClusterIdx(requiredClusterId));
	}

	/**
	 *	IGiKbSecGrpIncByClusterIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecGrpInc> lockByClusterIdx(IGiKbSecGrpIncByClusterIdxKey key) {
		return( gikb11SecGrpIncRepository.lockByClusterIdx(key.getRequiredClusterId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *		@param requiredSecGroupId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecGrpInc> lockByGroupIdx(@Param("clusterId") long requiredClusterId,
		@Param("secGroupId") int requiredSecGroupId) {
		return( gikb11SecGrpIncRepository.lockByGroupIdx(requiredClusterId,
			requiredSecGroupId));
	}

	/**
	 *	IGiKbSecGrpIncByGroupIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecGrpInc> lockByGroupIdx(IGiKbSecGrpIncByGroupIdxKey key) {
		return( gikb11SecGrpIncRepository.lockByGroupIdx(key.getRequiredClusterId(), key.getRequiredSecGroupId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *		@param requiredIncludeGroupId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecGrpInc> lockByIncludeIdx(@Param("clusterId") long requiredClusterId,
		@Param("includeGroupId") int requiredIncludeGroupId) {
		return( gikb11SecGrpIncRepository.lockByIncludeIdx(requiredClusterId,
			requiredIncludeGroupId));
	}

	/**
	 *	IGiKbSecGrpIncByIncludeIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecGrpInc> lockByIncludeIdx(IGiKbSecGrpIncByIncludeIdxKey key) {
		return( gikb11SecGrpIncRepository.lockByIncludeIdx(key.getRequiredClusterId(), key.getRequiredIncludeGroupId()));
	}

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *		@param requiredSecGroupId
	 *		@param requiredIncludeGroupId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGrpInc lockByUIncludeIdx(@Param("clusterId") long requiredClusterId,
		@Param("secGroupId") int requiredSecGroupId,
		@Param("includeGroupId") int requiredIncludeGroupId) {
		return( gikb11SecGrpIncRepository.lockByUIncludeIdx(requiredClusterId,
			requiredSecGroupId,
			requiredIncludeGroupId));
	}

	/**
	 *	IGiKbSecGrpIncByUIncludeIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGrpInc lockByUIncludeIdx(IGiKbSecGrpIncByUIncludeIdxKey key) {
		return( gikb11SecGrpIncRepository.lockByUIncludeIdx(key.getRequiredClusterId(), key.getRequiredSecGroupId(), key.getRequiredIncludeGroupId()));
	}

	// GiKbSecGrpInc specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *		@param requiredSecGrpIncId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByIdIdx(@Param("clusterId") long requiredClusterId,
		@Param("secGrpIncId") long requiredSecGrpIncId) {
		gikb11SecGrpIncRepository.deleteByIdIdx(requiredClusterId,
			requiredSecGrpIncId);
	}

	/**
	 *	IGiKbSecGrpIncByIdIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbSecGrpIncByIdIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByIdIdx(IGiKbSecGrpIncPKey key) {
		gikb11SecGrpIncRepository.deleteByIdIdx(key.getRequiredClusterId(), key.getRequiredSecGrpIncId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByClusterIdx(@Param("clusterId") long requiredClusterId) {
		gikb11SecGrpIncRepository.deleteByClusterIdx(requiredClusterId);
	}

	/**
	 *	IGiKbSecGrpIncByClusterIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbSecGrpIncByClusterIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByClusterIdx(IGiKbSecGrpIncByClusterIdxKey key) {
		gikb11SecGrpIncRepository.deleteByClusterIdx(key.getRequiredClusterId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *		@param requiredSecGroupId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByGroupIdx(@Param("clusterId") long requiredClusterId,
		@Param("secGroupId") int requiredSecGroupId) {
		gikb11SecGrpIncRepository.deleteByGroupIdx(requiredClusterId,
			requiredSecGroupId);
	}

	/**
	 *	IGiKbSecGrpIncByGroupIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbSecGrpIncByGroupIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByGroupIdx(IGiKbSecGrpIncByGroupIdxKey key) {
		gikb11SecGrpIncRepository.deleteByGroupIdx(key.getRequiredClusterId(), key.getRequiredSecGroupId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *		@param requiredIncludeGroupId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByIncludeIdx(@Param("clusterId") long requiredClusterId,
		@Param("includeGroupId") int requiredIncludeGroupId) {
		gikb11SecGrpIncRepository.deleteByIncludeIdx(requiredClusterId,
			requiredIncludeGroupId);
	}

	/**
	 *	IGiKbSecGrpIncByIncludeIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbSecGrpIncByIncludeIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByIncludeIdx(IGiKbSecGrpIncByIncludeIdxKey key) {
		gikb11SecGrpIncRepository.deleteByIncludeIdx(key.getRequiredClusterId(), key.getRequiredIncludeGroupId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *		@param requiredSecGroupId
	 *		@param requiredIncludeGroupId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByUIncludeIdx(@Param("clusterId") long requiredClusterId,
		@Param("secGroupId") int requiredSecGroupId,
		@Param("includeGroupId") int requiredIncludeGroupId) {
		gikb11SecGrpIncRepository.deleteByUIncludeIdx(requiredClusterId,
			requiredSecGroupId,
			requiredIncludeGroupId);
	}

	/**
	 *	IGiKbSecGrpIncByUIncludeIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbSecGrpIncByUIncludeIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByUIncludeIdx(IGiKbSecGrpIncByUIncludeIdxKey key) {
		gikb11SecGrpIncRepository.deleteByUIncludeIdx(key.getRequiredClusterId(), key.getRequiredSecGroupId(), key.getRequiredIncludeGroupId());
	}

}
