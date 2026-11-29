// Description: Java 25 Spring JPA Service for GelSwitchLimb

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
 *	Service for the GiKbGelSwitchLimb entities defined in server.markhome.giai.v1_1.gikb.gikb.jpa
 *	using the GiKbGelSwitchLimbRepository to access them.
 */
@Service("gikb11JpaGelSwitchLimbService")
public class GiKbJpaGelSwitchLimbService {

	@Autowired
	@Qualifier("gikb11EntityManagerFactory")
	private LocalContainerEntityManagerFactoryBean gikb11EntityManagerFactory;

	@Autowired
	private GiKbJpaGelSwitchLimbRepository gikb11GelSwitchLimbRepository;

	/**
	 *	Create an entity, generating any database keys required along the way.
	 *
	 *		@param	data	The entity to be instantiated; must be a specific instance of GiKbJpaGelSwitchLimb, not a subclass.
	 *
	 *		@return The updated/created entity.
	 */
	@Transactional(propagation = Propagation.REQUIRED,rollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelSwitchLimb create(GiKbJpaGelSwitchLimb data) {
		final String S_ProcName = "create";
		if (data == null) {
			return( null );
		}
		if (data.getRequiredParentSwitch() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Parent",
				"Parent",
				"data.requiredParentSwitch",
				"data.requiredParentSwitch",
				"GelSwitch",
				"GelSwitch",
				null);
		}
		if (data.getRequiredOwnerTenant() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Owner",
				"Owner",
				"data.requiredOwnerTenant",
				"data.requiredOwnerTenant",
				"Tenant",
				"Tenant",
				null);
		}
		if(data.getRequiredLimbExpansion() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredLimbExpansion");
		}
		try {
			if(data.getPKey() != null && gikb11GelSwitchLimbRepository.existsById((GiKbJpaGelSwitchLimbPKey)data.getPKey())) {
				return( (GiKbJpaGelSwitchLimb)(gikb11GelSwitchLimbRepository.findById((GiKbJpaGelSwitchLimbPKey)(data.getPKey())).get()));
			}
			if (data.getRequiredRevision() <= 0) {
				data.setRequiredRevision(1);
			}
			return gikb11GelSwitchLimbRepository.save(data);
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
	@Transactional(propagation = Propagation.REQUIRED,rollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelSwitchLimb update(GiKbJpaGelSwitchLimb data) {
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
		if (data.getRequiredParentSwitch() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Parent",
				"Parent",
				"data.requiredParentSwitch",
				"data.requiredParentSwitch",
				"GelSwitch",
				"GelSwitch",
				null);
		}
		if (data.getRequiredOwnerTenant() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Owner",
				"Owner",
				"data.requiredOwnerTenant",
				"data.requiredOwnerTenant",
				"Tenant",
				"Tenant",
				null);
		}
		if(data.getRequiredLimbExpansion() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredLimbExpansion");
		}
		// Ensure the entity exists and that the revision matches
		GiKbJpaGelSwitchLimb existing = gikb11GelSwitchLimbRepository.findById((GiKbJpaGelSwitchLimbPKey)(data.getPKey()))
			.orElseThrow(() -> new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey()));
		if (existing.getRequiredRevision() != data.getRequiredRevision()) {
			throw new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey());
		}
		// Apply superior data relationships of GiKbGelSwitchLimb to existing object
		// Apply data columns of GiKbGelSwitchLimb to existing object
		existing.setRequiredLimbExpansion(data.getRequiredLimbExpansion());
		// Save the changes we've made
		return gikb11GelSwitchLimbRepository.save(existing);
	}

	/**
	 *	Argument-cored find database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredTenantId
	 *		@param requiredGelCacheId
	 *		@param requiredGelInstId
	 *		@param requiredLimbName
	 *
	 *		@return The retrieved entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelSwitchLimb find(@Param("tenantId") long requiredTenantId,
		@Param("gelCacheId") long requiredGelCacheId,
		@Param("gelInstId") long requiredGelInstId,
		@Param("limbName") String requiredLimbName) {
		return( gikb11GelSwitchLimbRepository.get(requiredTenantId,
			requiredGelCacheId,
			requiredGelInstId,
			requiredLimbName));
	}

	/**
	 *	IGiKbGelSwitchLimbPKey based find method for object-cored access.
	 *
	 *		@param key The key of the entity to be find.
	 *
	 *		@return The entity find, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelSwitchLimb find(IGiKbGelSwitchLimbPKey key) {
		return( gikb11GelSwitchLimbRepository.get(key.getRequiredTenantId(), key.getRequiredGelCacheId(), key.getRequiredGelInstId(), key.getRequiredLimbName()));
	}

	/**
	 *	Retrieve all entities from the repository
	 *
	 *		@return The list of retrieved entities, which may be empty
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelSwitchLimb> findAll() {
		return( gikb11GelSwitchLimbRepository.findAll() );
	}

	// GiKbGelSwitchLimb specified index finders

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbGelSwitchLimbByTenantIdxKey as arguments.
	 *
	 *		@param requiredTenantId
	 *
	 *		@return List&lt;GiKbJpaGelSwitchLimb&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelSwitchLimb> findByTenantIdx(@Param("tenantId") long requiredTenantId) {
		return( gikb11GelSwitchLimbRepository.findByTenantIdx(requiredTenantId));
	}

	/**
	 *	IGiKbGelSwitchLimbByTenantIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbGelSwitchLimbByTenantIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelSwitchLimb> findByTenantIdx(IGiKbGelSwitchLimbByTenantIdxKey key) {
		return( gikb11GelSwitchLimbRepository.findByTenantIdx(key.getRequiredTenantId()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbGelSwitchLimbBySwitchIdxKey as arguments.
	 *
	 *		@param requiredTenantId
	 *		@param requiredGelCacheId
	 *		@param requiredGelInstId
	 *
	 *		@return List&lt;GiKbJpaGelSwitchLimb&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelSwitchLimb> findBySwitchIdx(@Param("tenantId") long requiredTenantId,
		@Param("gelCacheId") long requiredGelCacheId,
		@Param("gelInstId") long requiredGelInstId) {
		return( gikb11GelSwitchLimbRepository.findBySwitchIdx(requiredTenantId,
			requiredGelCacheId,
			requiredGelInstId));
	}

	/**
	 *	IGiKbGelSwitchLimbBySwitchIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbGelSwitchLimbBySwitchIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelSwitchLimb> findBySwitchIdx(IGiKbGelSwitchLimbBySwitchIdxKey key) {
		return( gikb11GelSwitchLimbRepository.findBySwitchIdx(key.getRequiredTenantId(), key.getRequiredGelCacheId(), key.getRequiredGelInstId()));
	}

	// GiKbGelSwitchLimb specified lock-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *		@param requiredGelCacheId
	 *		@param requiredGelInstId
	 *		@param requiredLimbName
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelSwitchLimb lockByPIdx(@Param("tenantId") long requiredTenantId,
		@Param("gelCacheId") long requiredGelCacheId,
		@Param("gelInstId") long requiredGelInstId,
		@Param("limbName") String requiredLimbName) {
		return( gikb11GelSwitchLimbRepository.lockByPIdx(requiredTenantId,
			requiredGelCacheId,
			requiredGelInstId,
			requiredLimbName));
	}

	/**
	 *	IGiKbGelSwitchLimbPKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaGelSwitchLimb lockByPIdx(IGiKbGelSwitchLimbPKey key) {
		return( gikb11GelSwitchLimbRepository.lockByPIdx(key.getRequiredTenantId(), key.getRequiredGelCacheId(), key.getRequiredGelInstId(), key.getRequiredLimbName()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelSwitchLimb> lockByTenantIdx(@Param("tenantId") long requiredTenantId) {
		return( gikb11GelSwitchLimbRepository.lockByTenantIdx(requiredTenantId));
	}

	/**
	 *	IGiKbGelSwitchLimbByTenantIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelSwitchLimb> lockByTenantIdx(IGiKbGelSwitchLimbByTenantIdxKey key) {
		return( gikb11GelSwitchLimbRepository.lockByTenantIdx(key.getRequiredTenantId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *		@param requiredGelCacheId
	 *		@param requiredGelInstId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelSwitchLimb> lockBySwitchIdx(@Param("tenantId") long requiredTenantId,
		@Param("gelCacheId") long requiredGelCacheId,
		@Param("gelInstId") long requiredGelInstId) {
		return( gikb11GelSwitchLimbRepository.lockBySwitchIdx(requiredTenantId,
			requiredGelCacheId,
			requiredGelInstId));
	}

	/**
	 *	IGiKbGelSwitchLimbBySwitchIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaGelSwitchLimb> lockBySwitchIdx(IGiKbGelSwitchLimbBySwitchIdxKey key) {
		return( gikb11GelSwitchLimbRepository.lockBySwitchIdx(key.getRequiredTenantId(), key.getRequiredGelCacheId(), key.getRequiredGelInstId()));
	}

	// GiKbGelSwitchLimb specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *		@param requiredGelCacheId
	 *		@param requiredGelInstId
	 *		@param requiredLimbName
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByPIdx(@Param("tenantId") long requiredTenantId,
		@Param("gelCacheId") long requiredGelCacheId,
		@Param("gelInstId") long requiredGelInstId,
		@Param("limbName") String requiredLimbName) {
		gikb11GelSwitchLimbRepository.deleteByPIdx(requiredTenantId,
			requiredGelCacheId,
			requiredGelInstId,
			requiredLimbName);
	}

	/**
	 *	IGiKbGelSwitchLimbByPIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbGelSwitchLimbByPIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByPIdx(IGiKbGelSwitchLimbPKey key) {
		gikb11GelSwitchLimbRepository.deleteByPIdx(key.getRequiredTenantId(), key.getRequiredGelCacheId(), key.getRequiredGelInstId(), key.getRequiredLimbName());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByTenantIdx(@Param("tenantId") long requiredTenantId) {
		gikb11GelSwitchLimbRepository.deleteByTenantIdx(requiredTenantId);
	}

	/**
	 *	IGiKbGelSwitchLimbByTenantIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbGelSwitchLimbByTenantIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByTenantIdx(IGiKbGelSwitchLimbByTenantIdxKey key) {
		gikb11GelSwitchLimbRepository.deleteByTenantIdx(key.getRequiredTenantId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *		@param requiredGelCacheId
	 *		@param requiredGelInstId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteBySwitchIdx(@Param("tenantId") long requiredTenantId,
		@Param("gelCacheId") long requiredGelCacheId,
		@Param("gelInstId") long requiredGelInstId) {
		gikb11GelSwitchLimbRepository.deleteBySwitchIdx(requiredTenantId,
			requiredGelCacheId,
			requiredGelInstId);
	}

	/**
	 *	IGiKbGelSwitchLimbBySwitchIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbGelSwitchLimbBySwitchIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteBySwitchIdx(IGiKbGelSwitchLimbBySwitchIdxKey key) {
		gikb11GelSwitchLimbRepository.deleteBySwitchIdx(key.getRequiredTenantId(), key.getRequiredGelCacheId(), key.getRequiredGelInstId());
	}

}
