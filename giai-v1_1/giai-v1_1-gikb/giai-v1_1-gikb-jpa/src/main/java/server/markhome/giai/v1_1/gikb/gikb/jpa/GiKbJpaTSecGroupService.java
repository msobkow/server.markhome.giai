// Description: Java 25 Spring JPA Service for TSecGroup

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
 *	Service for the GiKbTSecGroup entities defined in server.markhome.giai.v1_1.gikb.gikb.jpa
 *	using the GiKbTSecGroupRepository to access them.
 */
@Service("gikb11JpaTSecGroupService")
public class GiKbJpaTSecGroupService {

	@Autowired
	@Qualifier("gikb11EntityManagerFactory")
	private LocalContainerEntityManagerFactoryBean gikb11EntityManagerFactory;

	@Autowired
	private GiKbJpaTSecGroupRepository gikb11TSecGroupRepository;

	/**
	 *	Create an entity, generating any database keys required along the way.
	 *
	 *		@param	data	The entity to be instantiated; must be a specific instance of GiKbJpaTSecGroup, not a subclass.
	 *
	 *		@return The updated/created entity.
	 */
	@Transactional(propagation = Propagation.REQUIRED,rollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaTSecGroup create(GiKbJpaTSecGroup data) {
		final String S_ProcName = "create";
		if (data == null) {
			return( null );
		}
		int originalRequiredTSecGroupId = data.getPKey().getRequiredTSecGroupId();
		boolean generatedRequiredTSecGroupId = false;
		if (data.getRequiredContainerTenant() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Container",
				"Container",
				"data.requiredContainerTenant",
				"data.requiredContainerTenant",
				"Tenant",
				"Tenant",
				null);
		}
		if(data.getRequiredName() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredName");
		}
		try {
			if(data.getPKey() != null && gikb11TSecGroupRepository.existsById((GiKbJpaTSecGroupPKey)data.getPKey())) {
				return( (GiKbJpaTSecGroup)(gikb11TSecGroupRepository.findById((GiKbJpaTSecGroupPKey)(data.getPKey())).get()));
			}
			if (data.getRequiredRevision() <= 0) {
				data.setRequiredRevision(1);
			}
			LocalDateTime now = LocalDateTime.now();
			data.setCreatedAt(now);
			data.setUpdatedAt(now);
			return gikb11TSecGroupRepository.save(data);
		}
		catch(Exception ex) {
				if(generatedRequiredTSecGroupId) {
					data.setRequiredTSecGroupId(originalRequiredTSecGroupId);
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
	public GiKbJpaTSecGroup update(GiKbJpaTSecGroup data) {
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
		if (data.getRequiredContainerTenant() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Container",
				"Container",
				"data.requiredContainerTenant",
				"data.requiredContainerTenant",
				"Tenant",
				"Tenant",
				null);
		}
		if(data.getRequiredName() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredName");
		}
		// Ensure the entity exists and that the revision matches
		GiKbJpaTSecGroup existing = gikb11TSecGroupRepository.findById((GiKbJpaTSecGroupPKey)(data.getPKey()))
			.orElseThrow(() -> new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey()));
		if (existing.getRequiredRevision() != data.getRequiredRevision()) {
			throw new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey());
		}
		// Apply superior data relationships of GiKbTSecGroup to existing object
		// Apply data columns of GiKbTSecGroup to existing object
		existing.setRequiredName(data.getRequiredName());
		existing.setRequiredIsVisible(data.getRequiredIsVisible());
		// Update the audit columns
		data.setUpdatedAt(LocalDateTime.now());
		// Save the changes we've made
		return gikb11TSecGroupRepository.save(existing);
	}

	/**
	 *	Argument-cored find database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredTenantId
	 *		@param requiredTSecGroupId
	 *
	 *		@return The retrieved entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaTSecGroup find(@Param("tenantId") long requiredTenantId,
		@Param("tSecGroupId") int requiredTSecGroupId) {
		return( gikb11TSecGroupRepository.get(requiredTenantId,
			requiredTSecGroupId));
	}

	/**
	 *	IGiKbTSecGroupPKey based find method for object-cored access.
	 *
	 *		@param key The key of the entity to be find.
	 *
	 *		@return The entity find, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaTSecGroup find(IGiKbTSecGroupPKey key) {
		return( gikb11TSecGroupRepository.get(key.getRequiredTenantId(), key.getRequiredTSecGroupId()));
	}

	/**
	 *	Retrieve all entities from the repository
	 *
	 *		@return The list of retrieved entities, which may be empty
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaTSecGroup> findAll() {
		return( gikb11TSecGroupRepository.findAll() );
	}

	// GiKbTSecGroup specified index finders

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbTSecGroupByTenantIdxKey as arguments.
	 *
	 *		@param requiredTenantId
	 *
	 *		@return List&lt;GiKbJpaTSecGroup&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaTSecGroup> findByTenantIdx(@Param("tenantId") long requiredTenantId) {
		return( gikb11TSecGroupRepository.findByTenantIdx(requiredTenantId));
	}

	/**
	 *	IGiKbTSecGroupByTenantIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbTSecGroupByTenantIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaTSecGroup> findByTenantIdx(IGiKbTSecGroupByTenantIdxKey key) {
		return( gikb11TSecGroupRepository.findByTenantIdx(key.getRequiredTenantId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbTSecGroupByTenantVisIdxKey as arguments.
	 *
	 *		@param requiredTenantId
	 *		@param requiredIsVisible
	 *
	 *		@return List&lt;GiKbJpaTSecGroup&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaTSecGroup> findByTenantVisIdx(@Param("tenantId") long requiredTenantId,
		@Param("isVisible") boolean requiredIsVisible) {
		return( gikb11TSecGroupRepository.findByTenantVisIdx(requiredTenantId,
			requiredIsVisible));
	}

	/**
	 *	IGiKbTSecGroupByTenantVisIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbTSecGroupByTenantVisIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaTSecGroup> findByTenantVisIdx(IGiKbTSecGroupByTenantVisIdxKey key) {
		return( gikb11TSecGroupRepository.findByTenantVisIdx(key.getRequiredTenantId(), key.getRequiredIsVisible()));
	}

	/**
	 *	Find an entity using the columns of the IGiKbTSecGroupByUNameIdxKey as arguments.
	 *
	 *		@param requiredTenantId
	 *		@param requiredName
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaTSecGroup findByUNameIdx(@Param("tenantId") long requiredTenantId,
		@Param("name") String requiredName) {
		return( gikb11TSecGroupRepository.findByUNameIdx(requiredTenantId,
			requiredName));
	}

	/**
	 *	IGiKbTSecGroupByUNameIdxKey entity finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbTSecGroupByUNameIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaTSecGroup findByUNameIdx(IGiKbTSecGroupByUNameIdxKey key) {
		return( gikb11TSecGroupRepository.findByUNameIdx(key.getRequiredTenantId(), key.getRequiredName()));
	}

	// GiKbTSecGroup specified lock-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *		@param requiredTSecGroupId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaTSecGroup lockByIdIdx(@Param("tenantId") long requiredTenantId,
		@Param("tSecGroupId") int requiredTSecGroupId) {
		return( gikb11TSecGroupRepository.lockByIdIdx(requiredTenantId,
			requiredTSecGroupId));
	}

	/**
	 *	IGiKbTSecGroupPKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaTSecGroup lockByIdIdx(IGiKbTSecGroupPKey key) {
		return( gikb11TSecGroupRepository.lockByIdIdx(key.getRequiredTenantId(), key.getRequiredTSecGroupId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaTSecGroup> lockByTenantIdx(@Param("tenantId") long requiredTenantId) {
		return( gikb11TSecGroupRepository.lockByTenantIdx(requiredTenantId));
	}

	/**
	 *	IGiKbTSecGroupByTenantIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaTSecGroup> lockByTenantIdx(IGiKbTSecGroupByTenantIdxKey key) {
		return( gikb11TSecGroupRepository.lockByTenantIdx(key.getRequiredTenantId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *		@param requiredIsVisible
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaTSecGroup> lockByTenantVisIdx(@Param("tenantId") long requiredTenantId,
		@Param("isVisible") boolean requiredIsVisible) {
		return( gikb11TSecGroupRepository.lockByTenantVisIdx(requiredTenantId,
			requiredIsVisible));
	}

	/**
	 *	IGiKbTSecGroupByTenantVisIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaTSecGroup> lockByTenantVisIdx(IGiKbTSecGroupByTenantVisIdxKey key) {
		return( gikb11TSecGroupRepository.lockByTenantVisIdx(key.getRequiredTenantId(), key.getRequiredIsVisible()));
	}

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *		@param requiredName
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaTSecGroup lockByUNameIdx(@Param("tenantId") long requiredTenantId,
		@Param("name") String requiredName) {
		return( gikb11TSecGroupRepository.lockByUNameIdx(requiredTenantId,
			requiredName));
	}

	/**
	 *	IGiKbTSecGroupByUNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaTSecGroup lockByUNameIdx(IGiKbTSecGroupByUNameIdxKey key) {
		return( gikb11TSecGroupRepository.lockByUNameIdx(key.getRequiredTenantId(), key.getRequiredName()));
	}

	// GiKbTSecGroup specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *		@param requiredTSecGroupId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByIdIdx(@Param("tenantId") long requiredTenantId,
		@Param("tSecGroupId") int requiredTSecGroupId) {
		gikb11TSecGroupRepository.deleteByIdIdx(requiredTenantId,
			requiredTSecGroupId);
	}

	/**
	 *	IGiKbTSecGroupByIdIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbTSecGroupByIdIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByIdIdx(IGiKbTSecGroupPKey key) {
		gikb11TSecGroupRepository.deleteByIdIdx(key.getRequiredTenantId(), key.getRequiredTSecGroupId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByTenantIdx(@Param("tenantId") long requiredTenantId) {
		gikb11TSecGroupRepository.deleteByTenantIdx(requiredTenantId);
	}

	/**
	 *	IGiKbTSecGroupByTenantIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbTSecGroupByTenantIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByTenantIdx(IGiKbTSecGroupByTenantIdxKey key) {
		gikb11TSecGroupRepository.deleteByTenantIdx(key.getRequiredTenantId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *		@param requiredIsVisible
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByTenantVisIdx(@Param("tenantId") long requiredTenantId,
		@Param("isVisible") boolean requiredIsVisible) {
		gikb11TSecGroupRepository.deleteByTenantVisIdx(requiredTenantId,
			requiredIsVisible);
	}

	/**
	 *	IGiKbTSecGroupByTenantVisIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbTSecGroupByTenantVisIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByTenantVisIdx(IGiKbTSecGroupByTenantVisIdxKey key) {
		gikb11TSecGroupRepository.deleteByTenantVisIdx(key.getRequiredTenantId(), key.getRequiredIsVisible());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *		@param requiredName
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByUNameIdx(@Param("tenantId") long requiredTenantId,
		@Param("name") String requiredName) {
		gikb11TSecGroupRepository.deleteByUNameIdx(requiredTenantId,
			requiredName);
	}

	/**
	 *	IGiKbTSecGroupByUNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbTSecGroupByUNameIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByUNameIdx(IGiKbTSecGroupByUNameIdxKey key) {
		gikb11TSecGroupRepository.deleteByUNameIdx(key.getRequiredTenantId(), key.getRequiredName());
	}

}
