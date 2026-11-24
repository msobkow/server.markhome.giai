// Description: Java 25 Spring JPA Service for DefClass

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
 *	Service for the GiKbDefClass entities defined in server.markhome.giai.v1_1.gikb.gikb.jpa
 *	using the GiKbDefClassRepository to access them.
 */
@Service("gikb11JpaDefClassService")
public class GiKbJpaDefClassService {

	@Autowired
	@Qualifier("gikb11EntityManagerFactory")
	private LocalContainerEntityManagerFactoryBean gikb11EntityManagerFactory;

	@Autowired
	private GiKbJpaDefClassRepository gikb11DefClassRepository;

	/**
	 *	Create an entity, generating any database keys required along the way.
	 *
	 *		@param	data	The entity to be instantiated; must be a specific instance of GiKbJpaDefClass, not a subclass.
	 *
	 *		@return The updated/created entity.
	 */
	@Transactional(propagation = Propagation.REQUIRED,rollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaDefClass create(GiKbJpaDefClass data) {
		final String S_ProcName = "create";
		if (data == null) {
			return( null );
		}
		short originalRequiredId = data.getRequiredId();
		boolean generatedRequiredId = false;
		if(data.getRequiredName() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredName");
		}
		if( data.getOptionalBaseId() != null && data.getOptionalBaseId().compareTo(IGiKbDefClass.BASEID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalBaseId()",
				data.getOptionalBaseId(),
				IGiKbDefClass.BASEID_MIN_VALUE );
		}
		if( data.getOptionalBaseId() != null && data.getOptionalBaseId().compareTo(IGiKbDefClass.BASEID_MAX_VALUE) > 0) {
			throw new CFArgumentOverflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalBaseId()",
				data.getOptionalBaseId(),
				IGiKbDefClass.BASEID_MAX_VALUE );
		}
		try {
			if(data.getPKey() != null && gikb11DefClassRepository.existsById(($implCommaIJavaOptAtomType$)data.getPKey())) {
				return( (GiKbJpaDefClass)(gikb11DefClassRepository.findById(($implCommaIJavaOptAtomType$)(data.getPKey())).get()));
			}
			if (data.getRequiredRevision() <= 0) {
				data.setRequiredRevision(1);
			}
			return gikb11DefClassRepository.save(data);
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
	public GiKbJpaDefClass update(GiKbJpaDefClass data) {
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
		if( data.getOptionalBaseId() != null && data.getOptionalBaseId().compareTo(IGiKbDefClass.BASEID_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalBaseId()",
				data.getOptionalBaseId(),
				IGiKbDefClass.BASEID_MIN_VALUE );
		}
		if( data.getOptionalBaseId() != null && data.getOptionalBaseId().compareTo(IGiKbDefClass.BASEID_MAX_VALUE) > 0) {
			throw new CFArgumentOverflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalBaseId()",
				data.getOptionalBaseId(),
				IGiKbDefClass.BASEID_MAX_VALUE );
		}
		// Ensure the entity exists and that the revision matches
		GiKbJpaDefClass existing = gikb11DefClassRepository.findById(($implCommaIJavaOptAtomType$)(data.getPKey()))
			.orElseThrow(() -> new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey()));
		if (existing.getRequiredRevision() != data.getRequiredRevision()) {
			throw new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey());
		}
		// Apply superior data relationships of GiKbDefClass to existing object
		existing.setOptionalParentBaseDefClass(data.getOptionalParentBaseDefClass());
		// Apply data columns of GiKbDefClass to existing object
		existing.setRequiredName(data.getRequiredName());
		existing.setOptionalBaseId(data.getOptionalBaseId());
		// Save the changes we've made
		return gikb11DefClassRepository.save(existing);
	}

	/**
	 *	Argument-cored find database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredId
	 *
	 *		@return The retrieved entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaDefClass find(@Param("id") short requiredId) {
		return( gikb11DefClassRepository.get(requiredId));
	}

	/**
	 *	Retrieve all entities from the repository
	 *
	 *		@return The list of retrieved entities, which may be empty
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaDefClass> findAll() {
		return( gikb11DefClassRepository.findAll() );
	}

	// GiKbDefClass specified index finders

	/**
	 *	Find an entity using the columns of the IGiKbDefClassByNameIdxKey as arguments.
	 *
	 *		@param requiredName
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaDefClass findByNameIdx(@Param("name") String requiredName) {
		return( gikb11DefClassRepository.findByNameIdx(requiredName));
	}

	/**
	 *	IGiKbDefClassByNameIdxKey entity finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbDefClassByNameIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaDefClass findByNameIdx(IGiKbDefClassByNameIdxKey key) {
		return( gikb11DefClassRepository.findByNameIdx(key.getRequiredName()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbDefClassByBaseIdxKey as arguments.
	 *
	 *		@param optionalBaseId
	 *
	 *		@return List&lt;GiKbJpaDefClass&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaDefClass> findByBaseIdx(@Param("baseId") Short optionalBaseId) {
		return( gikb11DefClassRepository.findByBaseIdx(optionalBaseId));
	}

	/**
	 *	IGiKbDefClassByBaseIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbDefClassByBaseIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaDefClass> findByBaseIdx(IGiKbDefClassByBaseIdxKey key) {
		return( gikb11DefClassRepository.findByBaseIdx(key.getOptionalBaseId()));
	}

	// GiKbDefClass specified lock-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaDefClass lockByIdIdx(@Param("id") short requiredId) {
		return( gikb11DefClassRepository.lockByIdIdx(requiredId));
	}

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredName
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaDefClass lockByNameIdx(@Param("name") String requiredName) {
		return( gikb11DefClassRepository.lockByNameIdx(requiredName));
	}

	/**
	 *	IGiKbDefClassByNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaDefClass lockByNameIdx(IGiKbDefClassByNameIdxKey key) {
		return( gikb11DefClassRepository.lockByNameIdx(key.getRequiredName()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalBaseId
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaDefClass> lockByBaseIdx(@Param("baseId") Short optionalBaseId) {
		return( gikb11DefClassRepository.lockByBaseIdx(optionalBaseId));
	}

	/**
	 *	IGiKbDefClassByBaseIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaDefClass> lockByBaseIdx(IGiKbDefClassByBaseIdxKey key) {
		return( gikb11DefClassRepository.lockByBaseIdx(key.getOptionalBaseId()));
	}

	// GiKbDefClass specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByIdIdx(@Param("id") short requiredId) {
		gikb11DefClassRepository.deleteByIdIdx(requiredId);
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredName
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByNameIdx(@Param("name") String requiredName) {
		gikb11DefClassRepository.deleteByNameIdx(requiredName);
	}

	/**
	 *	IGiKbDefClassByNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbDefClassByNameIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByNameIdx(IGiKbDefClassByNameIdxKey key) {
		gikb11DefClassRepository.deleteByNameIdx(key.getRequiredName());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalBaseId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByBaseIdx(@Param("baseId") Short optionalBaseId) {
		gikb11DefClassRepository.deleteByBaseIdx(optionalBaseId);
	}

	/**
	 *	IGiKbDefClassByBaseIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbDefClassByBaseIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByBaseIdx(IGiKbDefClassByBaseIdxKey key) {
		gikb11DefClassRepository.deleteByBaseIdx(key.getOptionalBaseId());
	}

}
