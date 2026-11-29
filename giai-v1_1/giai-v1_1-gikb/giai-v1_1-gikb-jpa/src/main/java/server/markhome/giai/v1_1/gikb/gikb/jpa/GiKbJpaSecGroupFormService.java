// Description: Java 25 Spring JPA Service for SecGroupForm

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
 *	Service for the GiKbSecGroupForm entities defined in server.markhome.giai.v1_1.gikb.gikb.jpa
 *	using the GiKbSecGroupFormRepository to access them.
 */
@Service("gikb11JpaSecGroupFormService")
public class GiKbJpaSecGroupFormService {

	@Autowired
	@Qualifier("gikb11EntityManagerFactory")
	private LocalContainerEntityManagerFactoryBean gikb11EntityManagerFactory;

	@Autowired
	private GiKbJpaSecGroupFormRepository gikb11SecGroupFormRepository;

	/**
	 *	Create an entity, generating any database keys required along the way.
	 *
	 *		@param	data	The entity to be instantiated; must be a specific instance of GiKbJpaSecGroupForm, not a subclass.
	 *
	 *		@return The updated/created entity.
	 */
	@Transactional(propagation = Propagation.REQUIRED,rollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGroupForm create(GiKbJpaSecGroupForm data) {
		final String S_ProcName = "create";
		if (data == null) {
			return( null );
		}
		long originalRequiredSecGroupFormId = data.getPKey().getRequiredSecGroupFormId();
		boolean generatedRequiredSecGroupFormId = false;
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
		if (data.getRequiredParentApp() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Parent",
				"Parent",
				"data.requiredParentApp",
				"data.requiredParentApp",
				"SecApp",
				"SecApp",
				null);
		}
		if (data.getRequiredParentForm() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Parent",
				"Parent",
				"data.requiredParentForm",
				"data.requiredParentForm",
				"SecForm",
				"SecForm",
				null);
		}
		if( data.getRequiredSecGroupId() < IGiKbSecGroupForm.SECGROUPID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getRequiredSecGroupId()",
				data.getRequiredSecGroupId(),
				IGiKbSecGroupForm.SECGROUPID_MIN_VALUE );
		}
		if( data.getRequiredSecAppId() < IGiKbSecGroupForm.SECAPPID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getRequiredSecAppId()",
				data.getRequiredSecAppId(),
				IGiKbSecGroupForm.SECAPPID_MIN_VALUE );
		}
		if( data.getRequiredSecFormId() < IGiKbSecGroupForm.SECFORMID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getRequiredSecFormId()",
				data.getRequiredSecFormId(),
				IGiKbSecGroupForm.SECFORMID_MIN_VALUE );
		}
		try {
			if(data.getPKey() != null && gikb11SecGroupFormRepository.existsById((GiKbJpaSecGroupFormPKey)data.getPKey())) {
				return( (GiKbJpaSecGroupForm)(gikb11SecGroupFormRepository.findById((GiKbJpaSecGroupFormPKey)(data.getPKey())).get()));
			}
			if (data.getRequiredRevision() <= 0) {
				data.setRequiredRevision(1);
			}
			LocalDateTime now = LocalDateTime.now();
			data.setCreatedAt(now);
			data.setUpdatedAt(now);
			return gikb11SecGroupFormRepository.save(data);
		}
		catch(Exception ex) {
				if(generatedRequiredSecGroupFormId) {
					data.setRequiredSecGroupFormId(originalRequiredSecGroupFormId);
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
	public GiKbJpaSecGroupForm update(GiKbJpaSecGroupForm data) {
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
		if (data.getRequiredParentApp() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Parent",
				"Parent",
				"data.requiredParentApp",
				"data.requiredParentApp",
				"SecApp",
				"SecApp",
				null);
		}
		if (data.getRequiredParentForm() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Parent",
				"Parent",
				"data.requiredParentForm",
				"data.requiredParentForm",
				"SecForm",
				"SecForm",
				null);
		}
		if( data.getRequiredSecGroupId() < IGiKbSecGroupForm.SECGROUPID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getRequiredSecGroupId()",
				data.getRequiredSecGroupId(),
				IGiKbSecGroupForm.SECGROUPID_MIN_VALUE );
		}
		if( data.getRequiredSecAppId() < IGiKbSecGroupForm.SECAPPID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getRequiredSecAppId()",
				data.getRequiredSecAppId(),
				IGiKbSecGroupForm.SECAPPID_MIN_VALUE );
		}
		if( data.getRequiredSecFormId() < IGiKbSecGroupForm.SECFORMID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getRequiredSecFormId()",
				data.getRequiredSecFormId(),
				IGiKbSecGroupForm.SECFORMID_MIN_VALUE );
		}
		// Ensure the entity exists and that the revision matches
		GiKbJpaSecGroupForm existing = gikb11SecGroupFormRepository.findById((GiKbJpaSecGroupFormPKey)(data.getPKey()))
			.orElseThrow(() -> new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey()));
		if (existing.getRequiredRevision() != data.getRequiredRevision()) {
			throw new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey());
		}
		// Apply superior data relationships of GiKbSecGroupForm to existing object
		existing.setRequiredContainerGroup(data.getRequiredContainerGroup());
		existing.setRequiredParentApp(data.getRequiredParentApp());
		existing.setRequiredParentForm(data.getRequiredParentForm());
		// Apply data columns of GiKbSecGroupForm to existing object
		existing.setRequiredSecGroupId(data.getRequiredSecGroupId());
		existing.setRequiredSecAppId(data.getRequiredSecAppId());
		existing.setRequiredSecFormId(data.getRequiredSecFormId());
		// Update the audit columns
		data.setUpdatedAt(LocalDateTime.now());
		// Save the changes we've made
		return gikb11SecGroupFormRepository.save(existing);
	}

	/**
	 *	Argument-cored find database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredClusterId
	 *		@param requiredSecGroupFormId
	 *
	 *		@return The retrieved entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGroupForm find(@Param("clusterId") long requiredClusterId,
		@Param("secGroupFormId") long requiredSecGroupFormId) {
		return( gikb11SecGroupFormRepository.get(requiredClusterId,
			requiredSecGroupFormId));
	}

	/**
	 *	IGiKbSecGroupFormPKey based find method for object-cored access.
	 *
	 *		@param key The key of the entity to be find.
	 *
	 *		@return The entity find, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGroupForm find(IGiKbSecGroupFormPKey key) {
		return( gikb11SecGroupFormRepository.get(key.getRequiredClusterId(), key.getRequiredSecGroupFormId()));
	}

	/**
	 *	Retrieve all entities from the repository
	 *
	 *		@return The list of retrieved entities, which may be empty
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecGroupForm> findAll() {
		return( gikb11SecGroupFormRepository.findAll() );
	}

	// GiKbSecGroupForm specified index finders

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbSecGroupFormByClusterIdxKey as arguments.
	 *
	 *		@param requiredClusterId
	 *
	 *		@return List&lt;GiKbJpaSecGroupForm&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecGroupForm> findByClusterIdx(@Param("clusterId") long requiredClusterId) {
		return( gikb11SecGroupFormRepository.findByClusterIdx(requiredClusterId));
	}

	/**
	 *	IGiKbSecGroupFormByClusterIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbSecGroupFormByClusterIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecGroupForm> findByClusterIdx(IGiKbSecGroupFormByClusterIdxKey key) {
		return( gikb11SecGroupFormRepository.findByClusterIdx(key.getRequiredClusterId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbSecGroupFormByGroupIdxKey as arguments.
	 *
	 *		@param requiredClusterId
	 *		@param requiredSecGroupId
	 *
	 *		@return List&lt;GiKbJpaSecGroupForm&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecGroupForm> findByGroupIdx(@Param("clusterId") long requiredClusterId,
		@Param("secGroupId") int requiredSecGroupId) {
		return( gikb11SecGroupFormRepository.findByGroupIdx(requiredClusterId,
			requiredSecGroupId));
	}

	/**
	 *	IGiKbSecGroupFormByGroupIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbSecGroupFormByGroupIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecGroupForm> findByGroupIdx(IGiKbSecGroupFormByGroupIdxKey key) {
		return( gikb11SecGroupFormRepository.findByGroupIdx(key.getRequiredClusterId(), key.getRequiredSecGroupId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbSecGroupFormByAppIdxKey as arguments.
	 *
	 *		@param requiredClusterId
	 *		@param requiredSecAppId
	 *
	 *		@return List&lt;GiKbJpaSecGroupForm&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecGroupForm> findByAppIdx(@Param("clusterId") long requiredClusterId,
		@Param("secAppId") int requiredSecAppId) {
		return( gikb11SecGroupFormRepository.findByAppIdx(requiredClusterId,
			requiredSecAppId));
	}

	/**
	 *	IGiKbSecGroupFormByAppIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbSecGroupFormByAppIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecGroupForm> findByAppIdx(IGiKbSecGroupFormByAppIdxKey key) {
		return( gikb11SecGroupFormRepository.findByAppIdx(key.getRequiredClusterId(), key.getRequiredSecAppId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbSecGroupFormByFormIdxKey as arguments.
	 *
	 *		@param requiredClusterId
	 *		@param requiredSecFormId
	 *
	 *		@return List&lt;GiKbJpaSecGroupForm&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecGroupForm> findByFormIdx(@Param("clusterId") long requiredClusterId,
		@Param("secFormId") int requiredSecFormId) {
		return( gikb11SecGroupFormRepository.findByFormIdx(requiredClusterId,
			requiredSecFormId));
	}

	/**
	 *	IGiKbSecGroupFormByFormIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbSecGroupFormByFormIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecGroupForm> findByFormIdx(IGiKbSecGroupFormByFormIdxKey key) {
		return( gikb11SecGroupFormRepository.findByFormIdx(key.getRequiredClusterId(), key.getRequiredSecFormId()));
	}

	/**
	 *	Find an entity using the columns of the IGiKbSecGroupFormByUFormIdxKey as arguments.
	 *
	 *		@param requiredClusterId
	 *		@param requiredSecGroupId
	 *		@param requiredSecFormId
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGroupForm findByUFormIdx(@Param("clusterId") long requiredClusterId,
		@Param("secGroupId") int requiredSecGroupId,
		@Param("secFormId") int requiredSecFormId) {
		return( gikb11SecGroupFormRepository.findByUFormIdx(requiredClusterId,
			requiredSecGroupId,
			requiredSecFormId));
	}

	/**
	 *	IGiKbSecGroupFormByUFormIdxKey entity finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbSecGroupFormByUFormIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGroupForm findByUFormIdx(IGiKbSecGroupFormByUFormIdxKey key) {
		return( gikb11SecGroupFormRepository.findByUFormIdx(key.getRequiredClusterId(), key.getRequiredSecGroupId(), key.getRequiredSecFormId()));
	}

	// GiKbSecGroupForm specified lock-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *		@param requiredSecGroupFormId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGroupForm lockByIdIdx(@Param("clusterId") long requiredClusterId,
		@Param("secGroupFormId") long requiredSecGroupFormId) {
		return( gikb11SecGroupFormRepository.lockByIdIdx(requiredClusterId,
			requiredSecGroupFormId));
	}

	/**
	 *	IGiKbSecGroupFormPKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGroupForm lockByIdIdx(IGiKbSecGroupFormPKey key) {
		return( gikb11SecGroupFormRepository.lockByIdIdx(key.getRequiredClusterId(), key.getRequiredSecGroupFormId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecGroupForm> lockByClusterIdx(@Param("clusterId") long requiredClusterId) {
		return( gikb11SecGroupFormRepository.lockByClusterIdx(requiredClusterId));
	}

	/**
	 *	IGiKbSecGroupFormByClusterIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecGroupForm> lockByClusterIdx(IGiKbSecGroupFormByClusterIdxKey key) {
		return( gikb11SecGroupFormRepository.lockByClusterIdx(key.getRequiredClusterId()));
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
	public List<GiKbJpaSecGroupForm> lockByGroupIdx(@Param("clusterId") long requiredClusterId,
		@Param("secGroupId") int requiredSecGroupId) {
		return( gikb11SecGroupFormRepository.lockByGroupIdx(requiredClusterId,
			requiredSecGroupId));
	}

	/**
	 *	IGiKbSecGroupFormByGroupIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecGroupForm> lockByGroupIdx(IGiKbSecGroupFormByGroupIdxKey key) {
		return( gikb11SecGroupFormRepository.lockByGroupIdx(key.getRequiredClusterId(), key.getRequiredSecGroupId()));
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
	public List<GiKbJpaSecGroupForm> lockByAppIdx(@Param("clusterId") long requiredClusterId,
		@Param("secAppId") int requiredSecAppId) {
		return( gikb11SecGroupFormRepository.lockByAppIdx(requiredClusterId,
			requiredSecAppId));
	}

	/**
	 *	IGiKbSecGroupFormByAppIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecGroupForm> lockByAppIdx(IGiKbSecGroupFormByAppIdxKey key) {
		return( gikb11SecGroupFormRepository.lockByAppIdx(key.getRequiredClusterId(), key.getRequiredSecAppId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *		@param requiredSecFormId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecGroupForm> lockByFormIdx(@Param("clusterId") long requiredClusterId,
		@Param("secFormId") int requiredSecFormId) {
		return( gikb11SecGroupFormRepository.lockByFormIdx(requiredClusterId,
			requiredSecFormId));
	}

	/**
	 *	IGiKbSecGroupFormByFormIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecGroupForm> lockByFormIdx(IGiKbSecGroupFormByFormIdxKey key) {
		return( gikb11SecGroupFormRepository.lockByFormIdx(key.getRequiredClusterId(), key.getRequiredSecFormId()));
	}

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *		@param requiredSecGroupId
	 *		@param requiredSecFormId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGroupForm lockByUFormIdx(@Param("clusterId") long requiredClusterId,
		@Param("secGroupId") int requiredSecGroupId,
		@Param("secFormId") int requiredSecFormId) {
		return( gikb11SecGroupFormRepository.lockByUFormIdx(requiredClusterId,
			requiredSecGroupId,
			requiredSecFormId));
	}

	/**
	 *	IGiKbSecGroupFormByUFormIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecGroupForm lockByUFormIdx(IGiKbSecGroupFormByUFormIdxKey key) {
		return( gikb11SecGroupFormRepository.lockByUFormIdx(key.getRequiredClusterId(), key.getRequiredSecGroupId(), key.getRequiredSecFormId()));
	}

	// GiKbSecGroupForm specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *		@param requiredSecGroupFormId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByIdIdx(@Param("clusterId") long requiredClusterId,
		@Param("secGroupFormId") long requiredSecGroupFormId) {
		gikb11SecGroupFormRepository.deleteByIdIdx(requiredClusterId,
			requiredSecGroupFormId);
	}

	/**
	 *	IGiKbSecGroupFormByIdIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbSecGroupFormByIdIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByIdIdx(IGiKbSecGroupFormPKey key) {
		gikb11SecGroupFormRepository.deleteByIdIdx(key.getRequiredClusterId(), key.getRequiredSecGroupFormId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByClusterIdx(@Param("clusterId") long requiredClusterId) {
		gikb11SecGroupFormRepository.deleteByClusterIdx(requiredClusterId);
	}

	/**
	 *	IGiKbSecGroupFormByClusterIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbSecGroupFormByClusterIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByClusterIdx(IGiKbSecGroupFormByClusterIdxKey key) {
		gikb11SecGroupFormRepository.deleteByClusterIdx(key.getRequiredClusterId());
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
		gikb11SecGroupFormRepository.deleteByGroupIdx(requiredClusterId,
			requiredSecGroupId);
	}

	/**
	 *	IGiKbSecGroupFormByGroupIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbSecGroupFormByGroupIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByGroupIdx(IGiKbSecGroupFormByGroupIdxKey key) {
		gikb11SecGroupFormRepository.deleteByGroupIdx(key.getRequiredClusterId(), key.getRequiredSecGroupId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *		@param requiredSecAppId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByAppIdx(@Param("clusterId") long requiredClusterId,
		@Param("secAppId") int requiredSecAppId) {
		gikb11SecGroupFormRepository.deleteByAppIdx(requiredClusterId,
			requiredSecAppId);
	}

	/**
	 *	IGiKbSecGroupFormByAppIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbSecGroupFormByAppIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByAppIdx(IGiKbSecGroupFormByAppIdxKey key) {
		gikb11SecGroupFormRepository.deleteByAppIdx(key.getRequiredClusterId(), key.getRequiredSecAppId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *		@param requiredSecFormId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByFormIdx(@Param("clusterId") long requiredClusterId,
		@Param("secFormId") int requiredSecFormId) {
		gikb11SecGroupFormRepository.deleteByFormIdx(requiredClusterId,
			requiredSecFormId);
	}

	/**
	 *	IGiKbSecGroupFormByFormIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbSecGroupFormByFormIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByFormIdx(IGiKbSecGroupFormByFormIdxKey key) {
		gikb11SecGroupFormRepository.deleteByFormIdx(key.getRequiredClusterId(), key.getRequiredSecFormId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredClusterId
	 *		@param requiredSecGroupId
	 *		@param requiredSecFormId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByUFormIdx(@Param("clusterId") long requiredClusterId,
		@Param("secGroupId") int requiredSecGroupId,
		@Param("secFormId") int requiredSecFormId) {
		gikb11SecGroupFormRepository.deleteByUFormIdx(requiredClusterId,
			requiredSecGroupId,
			requiredSecFormId);
	}

	/**
	 *	IGiKbSecGroupFormByUFormIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbSecGroupFormByUFormIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByUFormIdx(IGiKbSecGroupFormByUFormIdxKey key) {
		gikb11SecGroupFormRepository.deleteByUFormIdx(key.getRequiredClusterId(), key.getRequiredSecGroupId(), key.getRequiredSecFormId());
	}

}
