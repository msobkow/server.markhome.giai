// Description: Java 25 Spring JPA Service for SecDevice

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
 *	Service for the GiKbSecDevice entities defined in server.markhome.giai.v1_1.gikb.gikb.jpa
 *	using the GiKbSecDeviceRepository to access them.
 */
@Service("gikb11JpaSecDeviceService")
public class GiKbJpaSecDeviceService {

	@Autowired
	@Qualifier("gikb11EntityManagerFactory")
	private LocalContainerEntityManagerFactoryBean gikb11EntityManagerFactory;

	@Autowired
	private GiKbJpaSecDeviceRepository gikb11SecDeviceRepository;

	/**
	 *	Create an entity, generating any database keys required along the way.
	 *
	 *		@param	data	The entity to be instantiated; must be a specific instance of GiKbJpaSecDevice, not a subclass.
	 *
	 *		@return The updated/created entity.
	 */
	@Transactional(propagation = Propagation.REQUIRED,rollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecDevice create(GiKbJpaSecDevice data) {
		final String S_ProcName = "create";
		if (data == null) {
			return( null );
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
		try {
			if(data.getPKey() != null && gikb11SecDeviceRepository.existsById((GiKbJpaSecDevicePKey)data.getPKey())) {
				return( (GiKbJpaSecDevice)(gikb11SecDeviceRepository.findById((GiKbJpaSecDevicePKey)(data.getPKey())).get()));
			}
			if (data.getRequiredRevision() <= 0) {
				data.setRequiredRevision(1);
			}
			LocalDateTime now = LocalDateTime.now();
			data.setCreatedAt(now);
			data.setUpdatedAt(now);
			return gikb11SecDeviceRepository.save(data);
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
	public GiKbJpaSecDevice update(GiKbJpaSecDevice data) {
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
		// Ensure the entity exists and that the revision matches
		GiKbJpaSecDevice existing = gikb11SecDeviceRepository.findById((GiKbJpaSecDevicePKey)(data.getPKey()))
			.orElseThrow(() -> new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey()));
		if (existing.getRequiredRevision() != data.getRequiredRevision()) {
			throw new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey());
		}
		// Apply superior data relationships of GiKbSecDevice to existing object
		// Apply data columns of GiKbSecDevice to existing object
		existing.setOptionalPubKey(data.getOptionalPubKey());
		// Update the audit columns
		data.setUpdatedAt(LocalDateTime.now());
		// Save the changes we've made
		return gikb11SecDeviceRepository.save(existing);
	}

	/**
	 *	Argument-cored find database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredSecUserId
	 *		@param requiredDevName
	 *
	 *		@return The retrieved entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecDevice find(@Param("secUserId") UUID requiredSecUserId,
		@Param("devName") String requiredDevName) {
		return( gikb11SecDeviceRepository.get(requiredSecUserId,
			requiredDevName));
	}

	/**
	 *	IGiKbSecDevicePKey based find method for object-cored access.
	 *
	 *		@param key The key of the entity to be find.
	 *
	 *		@return The entity find, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecDevice find(IGiKbSecDevicePKey key) {
		return( gikb11SecDeviceRepository.get(key.getRequiredSecUserId(), key.getRequiredDevName()));
	}

	/**
	 *	Retrieve all entities from the repository
	 *
	 *		@return The list of retrieved entities, which may be empty
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecDevice> findAll() {
		return( gikb11SecDeviceRepository.findAll() );
	}

	// GiKbSecDevice specified index finders

	/**
	 *	Find an entity using the columns of the IGiKbSecDeviceByNameIdxKey as arguments.
	 *
	 *		@param requiredSecUserId
	 *		@param requiredDevName
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecDevice findByNameIdx(@Param("secUserId") UUID requiredSecUserId,
		@Param("devName") String requiredDevName) {
		return( gikb11SecDeviceRepository.findByNameIdx(requiredSecUserId,
			requiredDevName));
	}

	/**
	 *	IGiKbSecDeviceByNameIdxKey entity finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbSecDeviceByNameIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecDevice findByNameIdx(IGiKbSecDeviceByNameIdxKey key) {
		return( gikb11SecDeviceRepository.findByNameIdx(key.getRequiredSecUserId(), key.getRequiredDevName()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbSecDeviceByUserIdxKey as arguments.
	 *
	 *		@param requiredSecUserId
	 *
	 *		@return List&lt;GiKbJpaSecDevice&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecDevice> findByUserIdx(@Param("secUserId") UUID requiredSecUserId) {
		return( gikb11SecDeviceRepository.findByUserIdx(requiredSecUserId));
	}

	/**
	 *	IGiKbSecDeviceByUserIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbSecDeviceByUserIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecDevice> findByUserIdx(IGiKbSecDeviceByUserIdxKey key) {
		return( gikb11SecDeviceRepository.findByUserIdx(key.getRequiredSecUserId()));
	}

	// GiKbSecDevice specified lock-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecUserId
	 *		@param requiredDevName
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecDevice lockByIdIdx(@Param("secUserId") UUID requiredSecUserId,
		@Param("devName") String requiredDevName) {
		return( gikb11SecDeviceRepository.lockByIdIdx(requiredSecUserId,
			requiredDevName));
	}

	/**
	 *	IGiKbSecDevicePKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecDevice lockByIdIdx(IGiKbSecDevicePKey key) {
		return( gikb11SecDeviceRepository.lockByIdIdx(key.getRequiredSecUserId(), key.getRequiredDevName()));
	}

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecUserId
	 *		@param requiredDevName
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecDevice lockByNameIdx(@Param("secUserId") UUID requiredSecUserId,
		@Param("devName") String requiredDevName) {
		return( gikb11SecDeviceRepository.lockByNameIdx(requiredSecUserId,
			requiredDevName));
	}

	/**
	 *	IGiKbSecDeviceByNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaSecDevice lockByNameIdx(IGiKbSecDeviceByNameIdxKey key) {
		return( gikb11SecDeviceRepository.lockByNameIdx(key.getRequiredSecUserId(), key.getRequiredDevName()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecUserId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecDevice> lockByUserIdx(@Param("secUserId") UUID requiredSecUserId) {
		return( gikb11SecDeviceRepository.lockByUserIdx(requiredSecUserId));
	}

	/**
	 *	IGiKbSecDeviceByUserIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaSecDevice> lockByUserIdx(IGiKbSecDeviceByUserIdxKey key) {
		return( gikb11SecDeviceRepository.lockByUserIdx(key.getRequiredSecUserId()));
	}

	// GiKbSecDevice specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecUserId
	 *		@param requiredDevName
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByIdIdx(@Param("secUserId") UUID requiredSecUserId,
		@Param("devName") String requiredDevName) {
		gikb11SecDeviceRepository.deleteByIdIdx(requiredSecUserId,
			requiredDevName);
	}

	/**
	 *	IGiKbSecDeviceByIdIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbSecDeviceByIdIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByIdIdx(IGiKbSecDevicePKey key) {
		gikb11SecDeviceRepository.deleteByIdIdx(key.getRequiredSecUserId(), key.getRequiredDevName());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecUserId
	 *		@param requiredDevName
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByNameIdx(@Param("secUserId") UUID requiredSecUserId,
		@Param("devName") String requiredDevName) {
		gikb11SecDeviceRepository.deleteByNameIdx(requiredSecUserId,
			requiredDevName);
	}

	/**
	 *	IGiKbSecDeviceByNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbSecDeviceByNameIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByNameIdx(IGiKbSecDeviceByNameIdxKey key) {
		gikb11SecDeviceRepository.deleteByNameIdx(key.getRequiredSecUserId(), key.getRequiredDevName());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSecUserId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByUserIdx(@Param("secUserId") UUID requiredSecUserId) {
		gikb11SecDeviceRepository.deleteByUserIdx(requiredSecUserId);
	}

	/**
	 *	IGiKbSecDeviceByUserIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbSecDeviceByUserIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByUserIdx(IGiKbSecDeviceByUserIdxKey key) {
		gikb11SecDeviceRepository.deleteByUserIdx(key.getRequiredSecUserId());
	}

}
