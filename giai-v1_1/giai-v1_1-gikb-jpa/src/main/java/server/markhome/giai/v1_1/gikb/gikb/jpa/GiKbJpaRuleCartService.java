// Description: Java 25 Spring JPA Service for RuleCart

/*
 *	server.markhome.giai.GiKb
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation 1.1 Fractal GiKb
 *	
 *	Copyright 2016-2027 Mark Stephen Sobkow
 *	
 *	This file is part of the Guided Intelligence Architecture Implementation 1.1 Fractal GiKb.
 *	
 *	Guided Intelligence Architecture Implementation Fractal GiKb is available under dual commercial
 *	license from Mark Stephen Sobkow, or under the terms of the GNU General Public License, Version 3
 *	or later with classpath exception.
 *	
 *	Yorkton Code Fractal GiKb is free software: you can redistribute it and/or
 *	modify it under the terms of the GNU General Public License as published by the Free
 *	Software Foundation, either version 3 of the License, or (at your option) any later version.
 *	
 *	Guided Intelligence Architecture Implementation Fractal GiKb is distributed in the hope that it will be useful,
 *	but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A
 *	PARTICULAR PURPOSE express or implied unless required by Canadian Software Standards or
 *	International Law and Treaties.
 *	
 *	You should have received a copy of the GNU General Public License along with
 *	Guided Intelligence Architecture Implementation Fractal GiKb.  If not, see https://www.gnu.org/licenses/.
 *	
 *	If you wish to modify and use this code without publishing your changes,
 *	or integrate it with proprietary code, please contact Mark Stephen Sobkow
 *	for a commercial license at mark.sobkow@gmail.com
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
 *	Service for the GiKbRuleCart entities defined in server.markhome.giai.v1_1.gikb.gikb.jpa
 *	using the GiKbRuleCartRepository to access them.
 */
@Service("gikb11JpaRuleCartService")
public class GiKbJpaRuleCartService {

	@Autowired
	@Qualifier("gikb11EntityManagerFactory")
	private LocalContainerEntityManagerFactoryBean gikb11EntityManagerFactory;

	@Autowired
	private GiKbJpaRuleCartRepository gikb11RuleCartRepository;

	/**
	 *	Create an entity, generating any database keys required along the way.
	 *
	 *		@param	data	The entity to be instantiated; must be a specific instance of GiKbJpaRuleCart, not a subclass.
	 *
	 *		@return The updated/created entity.
	 */
	@Transactional(propagation = Propagation.REQUIRED,rollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaRuleCart create(GiKbJpaRuleCart data) {
		final String S_ProcName = "create";
		if (data == null) {
			return( null );
		}
		long originalRequiredId = data.getPKey().getRequiredId();
		boolean generatedRequiredId = false;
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
			if(data.getPKey() != null && gikb11RuleCartRepository.existsById((GiKbJpaRuleCartPKey)data.getPKey())) {
				return( (GiKbJpaRuleCart)(gikb11RuleCartRepository.findById((GiKbJpaRuleCartPKey)(data.getPKey())).get()));
			}
			if (data.getRequiredRevision() <= 0) {
				data.setRequiredRevision(1);
			}
			return gikb11RuleCartRepository.save(data);
		}
		catch(Exception ex) {
				if(generatedRequiredId) {
					data.setRequiredId(originalRequiredId);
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
	public GiKbJpaRuleCart update(GiKbJpaRuleCart data) {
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
		GiKbJpaRuleCart existing = gikb11RuleCartRepository.findById((GiKbJpaRuleCartPKey)(data.getPKey()))
			.orElseThrow(() -> new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey()));
		if (existing.getRequiredRevision() != data.getRequiredRevision()) {
			throw new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey());
		}
		// Apply superior data relationships of GiKbRuleCart to existing object
		// Apply data columns of GiKbRuleCart to existing object
		existing.setRequiredName(data.getRequiredName());
		existing.setOptionalDescr(data.getOptionalDescr());
		existing.setOptionalRevisionString(data.getOptionalRevisionString());
		// Save the changes we've made
		return gikb11RuleCartRepository.save(existing);
	}

	/**
	 *	Argument-cored find database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredTenantId
	 *		@param requiredId
	 *
	 *		@return The retrieved entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaRuleCart find(@Param("tenantId") long requiredTenantId,
		@Param("id") long requiredId) {
		return( gikb11RuleCartRepository.get(requiredTenantId,
			requiredId));
	}

	/**
	 *	IGiKbRuleCartPKey based find method for object-cored access.
	 *
	 *		@param key The key of the entity to be find.
	 *
	 *		@return The entity find, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaRuleCart find(IGiKbRuleCartPKey key) {
		return( gikb11RuleCartRepository.get(key.getRequiredTenantId(), key.getRequiredId()));
	}

	/**
	 *	Retrieve all entities from the repository
	 *
	 *		@return The list of retrieved entities, which may be empty
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaRuleCart> findAll() {
		return( gikb11RuleCartRepository.findAll() );
	}

	// GiKbRuleCart specified index finders

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbRuleCartByTenantIdxKey as arguments.
	 *
	 *		@param requiredTenantId
	 *
	 *		@return List&lt;GiKbJpaRuleCart&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaRuleCart> findByTenantIdx(@Param("tenantId") long requiredTenantId) {
		return( gikb11RuleCartRepository.findByTenantIdx(requiredTenantId));
	}

	/**
	 *	IGiKbRuleCartByTenantIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbRuleCartByTenantIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaRuleCart> findByTenantIdx(IGiKbRuleCartByTenantIdxKey key) {
		return( gikb11RuleCartRepository.findByTenantIdx(key.getRequiredTenantId()));
	}

	/**
	 *	Find an entity using the columns of the IGiKbRuleCartByNameIdxKey as arguments.
	 *
	 *		@param requiredTenantId
	 *		@param requiredName
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaRuleCart findByNameIdx(@Param("tenantId") long requiredTenantId,
		@Param("name") String requiredName) {
		return( gikb11RuleCartRepository.findByNameIdx(requiredTenantId,
			requiredName));
	}

	/**
	 *	IGiKbRuleCartByNameIdxKey entity finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbRuleCartByNameIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaRuleCart findByNameIdx(IGiKbRuleCartByNameIdxKey key) {
		return( gikb11RuleCartRepository.findByNameIdx(key.getRequiredTenantId(), key.getRequiredName()));
	}

	// GiKbRuleCart specified lock-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *		@param requiredId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaRuleCart lockByIdIdx(@Param("tenantId") long requiredTenantId,
		@Param("id") long requiredId) {
		return( gikb11RuleCartRepository.lockByIdIdx(requiredTenantId,
			requiredId));
	}

	/**
	 *	IGiKbRuleCartPKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaRuleCart lockByIdIdx(IGiKbRuleCartPKey key) {
		return( gikb11RuleCartRepository.lockByIdIdx(key.getRequiredTenantId(), key.getRequiredId()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaRuleCart> lockByTenantIdx(@Param("tenantId") long requiredTenantId) {
		return( gikb11RuleCartRepository.lockByTenantIdx(requiredTenantId));
	}

	/**
	 *	IGiKbRuleCartByTenantIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaRuleCart> lockByTenantIdx(IGiKbRuleCartByTenantIdxKey key) {
		return( gikb11RuleCartRepository.lockByTenantIdx(key.getRequiredTenantId()));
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
	public GiKbJpaRuleCart lockByNameIdx(@Param("tenantId") long requiredTenantId,
		@Param("name") String requiredName) {
		return( gikb11RuleCartRepository.lockByNameIdx(requiredTenantId,
			requiredName));
	}

	/**
	 *	IGiKbRuleCartByNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaRuleCart lockByNameIdx(IGiKbRuleCartByNameIdxKey key) {
		return( gikb11RuleCartRepository.lockByNameIdx(key.getRequiredTenantId(), key.getRequiredName()));
	}

	// GiKbRuleCart specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *		@param requiredId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByIdIdx(@Param("tenantId") long requiredTenantId,
		@Param("id") long requiredId) {
		gikb11RuleCartRepository.deleteByIdIdx(requiredTenantId,
			requiredId);
	}

	/**
	 *	IGiKbRuleCartByIdIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbRuleCartByIdIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByIdIdx(IGiKbRuleCartPKey key) {
		gikb11RuleCartRepository.deleteByIdIdx(key.getRequiredTenantId(), key.getRequiredId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByTenantIdx(@Param("tenantId") long requiredTenantId) {
		gikb11RuleCartRepository.deleteByTenantIdx(requiredTenantId);
	}

	/**
	 *	IGiKbRuleCartByTenantIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbRuleCartByTenantIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByTenantIdx(IGiKbRuleCartByTenantIdxKey key) {
		gikb11RuleCartRepository.deleteByTenantIdx(key.getRequiredTenantId());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTenantId
	 *		@param requiredName
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByNameIdx(@Param("tenantId") long requiredTenantId,
		@Param("name") String requiredName) {
		gikb11RuleCartRepository.deleteByNameIdx(requiredTenantId,
			requiredName);
	}

	/**
	 *	IGiKbRuleCartByNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbRuleCartByNameIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByNameIdx(IGiKbRuleCartByNameIdxKey key) {
		gikb11RuleCartRepository.deleteByNameIdx(key.getRequiredTenantId(), key.getRequiredName());
	}

}
