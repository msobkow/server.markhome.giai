// Description: Java 25 Spring JPA Service for ISOTZone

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
 *	Service for the SecureISOTZone entities defined in server.markhome.giai.v1_1.secure.secure.jpa
 *	using the SecureISOTZoneRepository to access them.
 */
@Service("secure11JpaISOTZoneService")
public class SecureJpaISOTZoneService {

	@Autowired
	@Qualifier("secure11EntityManagerFactory")
	private LocalContainerEntityManagerFactoryBean secure11EntityManagerFactory;

	@Autowired
	private SecureJpaISOTZoneRepository secure11ISOTZoneRepository;

	/**
	 *	Create an entity, generating any database keys required along the way.
	 *
	 *		@param	data	The entity to be instantiated; must be a specific instance of SecureJpaISOTZone, not a subclass.
	 *
	 *		@return The updated/created entity.
	 */
	@Transactional(propagation = Propagation.REQUIRED,rollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaISOTZone create(SecureJpaISOTZone data) {
		final String S_ProcName = "create";
		if (data == null) {
			return( null );
		}
		short originalRequiredISOTZoneId = data.getRequiredISOTZoneId();
		boolean generatedRequiredISOTZoneId = false;
		if(data.getRequiredIso8601() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredIso8601");
		}
		if(data.getRequiredTZName() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredTZName");
		}
		if( data.getRequiredTZHourOffset() < ISecureISOTZone.TZHOUROFFSET_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getRequiredTZHourOffset()",
				data.getRequiredTZHourOffset(),
				ISecureISOTZone.TZHOUROFFSET_MIN_VALUE );
		}
		if( data.getRequiredTZHourOffset() > ISecureISOTZone.TZHOUROFFSET_MAX_VALUE ) {
			throw new CFArgumentOverflowException( getClass(),
				S_ProcName,
				0,
				"getRequiredTZHourOffset()",
				data.getRequiredTZHourOffset(),
				ISecureISOTZone.TZHOUROFFSET_MAX_VALUE );
		}
		if( data.getRequiredTZMinOffset() < ISecureISOTZone.TZMINOFFSET_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getRequiredTZMinOffset()",
				data.getRequiredTZMinOffset(),
				ISecureISOTZone.TZMINOFFSET_MIN_VALUE );
		}
		if( data.getRequiredTZMinOffset() > ISecureISOTZone.TZMINOFFSET_MAX_VALUE ) {
			throw new CFArgumentOverflowException( getClass(),
				S_ProcName,
				0,
				"getRequiredTZMinOffset()",
				data.getRequiredTZMinOffset(),
				ISecureISOTZone.TZMINOFFSET_MAX_VALUE );
		}
		if(data.getRequiredDescription() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredDescription");
		}
		try {
			if(data.getPKey() != null && secure11ISOTZoneRepository.existsById(($implCommaIJavaOptAtomType$)data.getPKey())) {
				return( (SecureJpaISOTZone)(secure11ISOTZoneRepository.findById(($implCommaIJavaOptAtomType$)(data.getPKey())).get()));
			}
			if (data.getRequiredRevision() <= 0) {
				data.setRequiredRevision(1);
			}
			LocalDateTime now = LocalDateTime.now();
			data.setCreatedAt(now);
			data.setUpdatedAt(now);
			return secure11ISOTZoneRepository.save(data);
		}
		catch(Exception ex) {
				if(generatedRequiredISOTZoneId) {
					data.setRequiredISOTZoneId(originalRequiredISOTZoneId);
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
	public SecureJpaISOTZone update(SecureJpaISOTZone data) {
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
		if(data.getRequiredIso8601() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredIso8601");
		}
		if(data.getRequiredTZName() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredTZName");
		}
		if( data.getRequiredTZHourOffset() < ISecureISOTZone.TZHOUROFFSET_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getRequiredTZHourOffset()",
				data.getRequiredTZHourOffset(),
				ISecureISOTZone.TZHOUROFFSET_MIN_VALUE );
		}
		if( data.getRequiredTZHourOffset() > ISecureISOTZone.TZHOUROFFSET_MAX_VALUE ) {
			throw new CFArgumentOverflowException( getClass(),
				S_ProcName,
				0,
				"getRequiredTZHourOffset()",
				data.getRequiredTZHourOffset(),
				ISecureISOTZone.TZHOUROFFSET_MAX_VALUE );
		}
		if( data.getRequiredTZMinOffset() < ISecureISOTZone.TZMINOFFSET_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getRequiredTZMinOffset()",
				data.getRequiredTZMinOffset(),
				ISecureISOTZone.TZMINOFFSET_MIN_VALUE );
		}
		if( data.getRequiredTZMinOffset() > ISecureISOTZone.TZMINOFFSET_MAX_VALUE ) {
			throw new CFArgumentOverflowException( getClass(),
				S_ProcName,
				0,
				"getRequiredTZMinOffset()",
				data.getRequiredTZMinOffset(),
				ISecureISOTZone.TZMINOFFSET_MAX_VALUE );
		}
		if(data.getRequiredDescription() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredDescription");
		}
		// Ensure the entity exists and that the revision matches
		SecureJpaISOTZone existing = secure11ISOTZoneRepository.findById(($implCommaIJavaOptAtomType$)(data.getPKey()))
			.orElseThrow(() -> new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey()));
		if (existing.getRequiredRevision() != data.getRequiredRevision()) {
			throw new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey());
		}
		// Apply superior data relationships of SecureISOTZone to existing object
		// Apply data columns of SecureISOTZone to existing object
		existing.setRequiredIso8601(data.getRequiredIso8601());
		existing.setRequiredTZName(data.getRequiredTZName());
		existing.setRequiredTZHourOffset(data.getRequiredTZHourOffset());
		existing.setRequiredTZMinOffset(data.getRequiredTZMinOffset());
		existing.setRequiredDescription(data.getRequiredDescription());
		existing.setRequiredVisible(data.getRequiredVisible());
		// Update the audit columns
		data.setUpdatedAt(LocalDateTime.now());
		// Save the changes we've made
		return secure11ISOTZoneRepository.save(existing);
	}

	/**
	 *	Argument-cored find database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredISOTZoneId
	 *
	 *		@return The retrieved entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaISOTZone find(@Param("iSOTZoneId") short requiredISOTZoneId) {
		return( secure11ISOTZoneRepository.get(requiredISOTZoneId));
	}

	/**
	 *	Retrieve all entities from the repository
	 *
	 *		@return The list of retrieved entities, which may be empty
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaISOTZone> findAll() {
		return( secure11ISOTZoneRepository.findAll() );
	}

	// SecureISOTZone specified index finders

	/**
	 *	Find zero or more entities into a List using the columns of the ISecureISOTZoneByOffsetIdxKey as arguments.
	 *
	 *		@param requiredTZHourOffset
	 *		@param requiredTZMinOffset
	 *
	 *		@return List&lt;SecureJpaISOTZone&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaISOTZone> findByOffsetIdx(@Param("tZHourOffset") short requiredTZHourOffset,
		@Param("tZMinOffset") short requiredTZMinOffset) {
		return( secure11ISOTZoneRepository.findByOffsetIdx(requiredTZHourOffset,
			requiredTZMinOffset));
	}

	/**
	 *	ISecureISOTZoneByOffsetIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The ISecureISOTZoneByOffsetIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaISOTZone> findByOffsetIdx(ISecureISOTZoneByOffsetIdxKey key) {
		return( secure11ISOTZoneRepository.findByOffsetIdx(key.getRequiredTZHourOffset(), key.getRequiredTZMinOffset()));
	}

	/**
	 *	Find an entity using the columns of the ISecureISOTZoneByUTZNameIdxKey as arguments.
	 *
	 *		@param requiredTZName
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaISOTZone findByUTZNameIdx(@Param("tZName") String requiredTZName) {
		return( secure11ISOTZoneRepository.findByUTZNameIdx(requiredTZName));
	}

	/**
	 *	ISecureISOTZoneByUTZNameIdxKey entity finder convenience method for object-cored access.
	 *
	 *		@param key The ISecureISOTZoneByUTZNameIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaISOTZone findByUTZNameIdx(ISecureISOTZoneByUTZNameIdxKey key) {
		return( secure11ISOTZoneRepository.findByUTZNameIdx(key.getRequiredTZName()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the ISecureISOTZoneByIso8601IdxKey as arguments.
	 *
	 *		@param requiredIso8601
	 *
	 *		@return List&lt;SecureJpaISOTZone&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaISOTZone> findByIso8601Idx(@Param("iso8601") String requiredIso8601) {
		return( secure11ISOTZoneRepository.findByIso8601Idx(requiredIso8601));
	}

	/**
	 *	ISecureISOTZoneByIso8601IdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The ISecureISOTZoneByIso8601IdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaISOTZone> findByIso8601Idx(ISecureISOTZoneByIso8601IdxKey key) {
		return( secure11ISOTZoneRepository.findByIso8601Idx(key.getRequiredIso8601()));
	}

	// SecureISOTZone specified lock-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredISOTZoneId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaISOTZone lockByIdIdx(@Param("iSOTZoneId") short requiredISOTZoneId) {
		return( secure11ISOTZoneRepository.lockByIdIdx(requiredISOTZoneId));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTZHourOffset
	 *		@param requiredTZMinOffset
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaISOTZone> lockByOffsetIdx(@Param("tZHourOffset") short requiredTZHourOffset,
		@Param("tZMinOffset") short requiredTZMinOffset) {
		return( secure11ISOTZoneRepository.lockByOffsetIdx(requiredTZHourOffset,
			requiredTZMinOffset));
	}

	/**
	 *	ISecureISOTZoneByOffsetIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaISOTZone> lockByOffsetIdx(ISecureISOTZoneByOffsetIdxKey key) {
		return( secure11ISOTZoneRepository.lockByOffsetIdx(key.getRequiredTZHourOffset(), key.getRequiredTZMinOffset()));
	}

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTZName
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaISOTZone lockByUTZNameIdx(@Param("tZName") String requiredTZName) {
		return( secure11ISOTZoneRepository.lockByUTZNameIdx(requiredTZName));
	}

	/**
	 *	ISecureISOTZoneByUTZNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaISOTZone lockByUTZNameIdx(ISecureISOTZoneByUTZNameIdxKey key) {
		return( secure11ISOTZoneRepository.lockByUTZNameIdx(key.getRequiredTZName()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredIso8601
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaISOTZone> lockByIso8601Idx(@Param("iso8601") String requiredIso8601) {
		return( secure11ISOTZoneRepository.lockByIso8601Idx(requiredIso8601));
	}

	/**
	 *	ISecureISOTZoneByIso8601IdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaISOTZone> lockByIso8601Idx(ISecureISOTZoneByIso8601IdxKey key) {
		return( secure11ISOTZoneRepository.lockByIso8601Idx(key.getRequiredIso8601()));
	}

	// SecureISOTZone specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredISOTZoneId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteByIdIdx(@Param("iSOTZoneId") short requiredISOTZoneId) {
		secure11ISOTZoneRepository.deleteByIdIdx(requiredISOTZoneId);
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTZHourOffset
	 *		@param requiredTZMinOffset
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteByOffsetIdx(@Param("tZHourOffset") short requiredTZHourOffset,
		@Param("tZMinOffset") short requiredTZMinOffset) {
		secure11ISOTZoneRepository.deleteByOffsetIdx(requiredTZHourOffset,
			requiredTZMinOffset);
	}

	/**
	 *	ISecureISOTZoneByOffsetIdxKey based lock method for object-cored access.
	 *
	 *		@param key The ISecureISOTZoneByOffsetIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteByOffsetIdx(ISecureISOTZoneByOffsetIdxKey key) {
		secure11ISOTZoneRepository.deleteByOffsetIdx(key.getRequiredTZHourOffset(), key.getRequiredTZMinOffset());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTZName
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteByUTZNameIdx(@Param("tZName") String requiredTZName) {
		secure11ISOTZoneRepository.deleteByUTZNameIdx(requiredTZName);
	}

	/**
	 *	ISecureISOTZoneByUTZNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The ISecureISOTZoneByUTZNameIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteByUTZNameIdx(ISecureISOTZoneByUTZNameIdxKey key) {
		secure11ISOTZoneRepository.deleteByUTZNameIdx(key.getRequiredTZName());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredIso8601
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteByIso8601Idx(@Param("iso8601") String requiredIso8601) {
		secure11ISOTZoneRepository.deleteByIso8601Idx(requiredIso8601);
	}

	/**
	 *	ISecureISOTZoneByIso8601IdxKey based lock method for object-cored access.
	 *
	 *		@param key The ISecureISOTZoneByIso8601IdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteByIso8601Idx(ISecureISOTZoneByIso8601IdxKey key) {
		secure11ISOTZoneRepository.deleteByIso8601Idx(key.getRequiredIso8601());
	}

}
