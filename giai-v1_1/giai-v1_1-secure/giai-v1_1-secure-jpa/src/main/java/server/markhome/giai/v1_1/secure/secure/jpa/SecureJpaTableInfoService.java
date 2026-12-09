// Description: Java 25 Spring JPA Service for TableInfo

/*
 *	com.tournamenthouse.mms.MovMemSys
 *
 *	Copyright (c) 2021-2027 Robert Pomedli rpomedli@tournamenthouse.com
 *	
 *	Tournamenthouse International Movement Memory System (MMS) 1.1
 *	
 *	This file and related directories are part of The Tournamenthouse International
 *	Movement Memory System, Version 1.1.
 *	
 *	This file and related directories consist of proprietary software copyright
 *	and owned by Robert Pomedli of Tournamenthouse.com headquartered in Orleans,
 *	Ontario, Canada, and produced in accordance with Canadian Legal requirements.
 *	
 *	All rights reserved. You may not possess, review, reference, or use this
 *	file or the subdirectories below unless authorized in writing by Robert Pomedli.
 *	
 *	Unless required by applicable law or agreed to in writing, software
 *	distributed under the License is distributed on an "AS IS" BASIS,
 *	WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied,
 *	unless required by the Canadian Legal System or international Treaties that
 *	Canada has signed on to.
 *	
 *	See the License for the specific language governing permissions and
 *	limitations under the License.
 *	
 *	This project incorporates and requires the giai-core 1.1 services from Mark
 *	Stephen Sobkow's projects:
 *	
 *		git clone git://github.com/msobkow/server.markhome.giai.giai-core.git
 *	
 *	Tournamenthouse International and Robert Pomedli are granted a Commercial Distribution
 *	License for giai-core by Mark Stephen Sobkow effective 2026-12-01T00:00:00Z as described
 *	by the sample license included with this project source, allowing them to distribute
 *	modified versions of the giai-core source code if they so require.
 *	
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
 *	Service for the SecureTableInfo entities defined in server.markhome.giai.v1_1.secure.secure.jpa
 *	using the SecureTableInfoRepository to access them.
 */
@Service("secure11JpaTableInfoService")
public class SecureJpaTableInfoService {

	@Autowired
	@Qualifier("secure11EntityManagerFactory")
	private LocalContainerEntityManagerFactoryBean secure11EntityManagerFactory;

	@Autowired
	private SecureJpaTableInfoRepository secure11TableInfoRepository;

	/**
	 *	Create an entity, generating any database keys required along the way.
	 *
	 *		@param	data	The entity to be instantiated; must be a specific instance of SecureJpaTableInfo, not a subclass.
	 *
	 *		@return The updated/created entity.
	 */
	@Transactional(propagation = Propagation.REQUIRED,rollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaTableInfo create(SecureJpaTableInfo data) {
		final String S_ProcName = "create";
		if (data == null) {
			return( null );
		}
		int originalRequiredTableInfoId = data.getRequiredTableInfoId();
		boolean generatedRequiredTableInfoId = false;
		if(data.getRequiredSchemaName() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredSchemaName");
		}
		if(data.getRequiredTableName() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredTableName");
		}
		if( data.getRequiredBackingClassCode() < ISecureTableInfo.BACKINGCLASSCODE_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getRequiredBackingClassCode()",
				data.getRequiredBackingClassCode(),
				ISecureTableInfo.BACKINGCLASSCODE_MIN_VALUE );
		}
		if( data.getRequiredRuntimeClassCode() < ISecureTableInfo.RUNTIMECLASSCODE_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getRequiredRuntimeClassCode()",
				data.getRequiredRuntimeClassCode(),
				ISecureTableInfo.RUNTIMECLASSCODE_MIN_VALUE );
		}
		if(data.getRequiredSecScopeName() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredSecScopeName");
		}
		if(data.getRequiredCodeVis() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredCodeVis");
		}
		try {
			if(data.getPKey() != null && secure11TableInfoRepository.existsById(($implCommaIJavaOptAtomType$)data.getPKey())) {
				return( (SecureJpaTableInfo)(secure11TableInfoRepository.findById(($implCommaIJavaOptAtomType$)(data.getPKey())).get()));
			}
			if (data.getRequiredRevision() <= 0) {
				data.setRequiredRevision(1);
			}
			return secure11TableInfoRepository.save(data);
		}
		catch(Exception ex) {
				if(generatedRequiredTableInfoId) {
					data.setRequiredTableInfoId(originalRequiredTableInfoId);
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
	public SecureJpaTableInfo update(SecureJpaTableInfo data) {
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
		if(data.getRequiredSchemaName() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredSchemaName");
		}
		if(data.getRequiredTableName() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredTableName");
		}
		if( data.getRequiredBackingClassCode() < ISecureTableInfo.BACKINGCLASSCODE_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getRequiredBackingClassCode()",
				data.getRequiredBackingClassCode(),
				ISecureTableInfo.BACKINGCLASSCODE_MIN_VALUE );
		}
		if( data.getRequiredRuntimeClassCode() < ISecureTableInfo.RUNTIMECLASSCODE_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getRequiredRuntimeClassCode()",
				data.getRequiredRuntimeClassCode(),
				ISecureTableInfo.RUNTIMECLASSCODE_MIN_VALUE );
		}
		if(data.getRequiredSecScopeName() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredSecScopeName");
		}
		if(data.getRequiredCodeVis() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredCodeVis");
		}
		// Ensure the entity exists and that the revision matches
		SecureJpaTableInfo existing = secure11TableInfoRepository.findById(($implCommaIJavaOptAtomType$)(data.getPKey()))
			.orElseThrow(() -> new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey()));
		if (existing.getRequiredRevision() != data.getRequiredRevision()) {
			throw new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey());
		}
		// Apply superior data relationships of SecureTableInfo to existing object
		existing.setOptionalParentSuperRef(data.getOptionalParentSuperRef());
		// Apply data columns of SecureTableInfo to existing object
		existing.setRequiredSchemaName(data.getRequiredSchemaName());
		existing.setRequiredTableName(data.getRequiredTableName());
		existing.setOptionalSuperName(data.getOptionalSuperName());
		existing.setRequiredBackingClassCode(data.getRequiredBackingClassCode());
		existing.setRequiredRuntimeClassCode(data.getRequiredRuntimeClassCode());
		existing.setRequiredHasHistory(data.getRequiredHasHistory());
		existing.setRequiredIsMutable(data.getRequiredIsMutable());
		existing.setRequiredSecScopeName(data.getRequiredSecScopeName());
		existing.setRequiredCodeVis(data.getRequiredCodeVis());
		// Save the changes we've made
		return secure11TableInfoRepository.save(existing);
	}

	/**
	 *	Argument-cored find database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredTableInfoId
	 *
	 *		@return The retrieved entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaTableInfo find(@Param("tableInfoId") int requiredTableInfoId) {
		return( secure11TableInfoRepository.get(requiredTableInfoId));
	}

	/**
	 *	Retrieve all entities from the repository
	 *
	 *		@return The list of retrieved entities, which may be empty
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaTableInfo> findAll() {
		return( secure11TableInfoRepository.findAll() );
	}

	// SecureTableInfo specified index finders

	/**
	 *	Find an entity using the columns of the ISecureTableInfoByTableNameIdxKey as arguments.
	 *
	 *		@param requiredTableName
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaTableInfo findByTableNameIdx(@Param("tableName") String requiredTableName) {
		return( secure11TableInfoRepository.findByTableNameIdx(requiredTableName));
	}

	/**
	 *	ISecureTableInfoByTableNameIdxKey entity finder convenience method for object-cored access.
	 *
	 *		@param key The ISecureTableInfoByTableNameIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaTableInfo findByTableNameIdx(ISecureTableInfoByTableNameIdxKey key) {
		return( secure11TableInfoRepository.findByTableNameIdx(key.getRequiredTableName()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the ISecureTableInfoBySuperNameIdxKey as arguments.
	 *
	 *		@param optionalSuperName
	 *
	 *		@return List&lt;SecureJpaTableInfo&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaTableInfo> findBySuperNameIdx(@Param("superName") String optionalSuperName) {
		return( secure11TableInfoRepository.findBySuperNameIdx(optionalSuperName));
	}

	/**
	 *	ISecureTableInfoBySuperNameIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The ISecureTableInfoBySuperNameIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaTableInfo> findBySuperNameIdx(ISecureTableInfoBySuperNameIdxKey key) {
		return( secure11TableInfoRepository.findBySuperNameIdx(key.getOptionalSuperName()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the ISecureTableInfoBySchemaNameIdxKey as arguments.
	 *
	 *		@param requiredSchemaName
	 *
	 *		@return List&lt;SecureJpaTableInfo&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaTableInfo> findBySchemaNameIdx(@Param("schemaName") String requiredSchemaName) {
		return( secure11TableInfoRepository.findBySchemaNameIdx(requiredSchemaName));
	}

	/**
	 *	ISecureTableInfoBySchemaNameIdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The ISecureTableInfoBySchemaNameIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaTableInfo> findBySchemaNameIdx(ISecureTableInfoBySchemaNameIdxKey key) {
		return( secure11TableInfoRepository.findBySchemaNameIdx(key.getRequiredSchemaName()));
	}

	/**
	 *	Find an entity using the columns of the ISecureTableInfoBySchemaBkCodeIdxKey as arguments.
	 *
	 *		@param requiredSchemaName
	 *		@param requiredBackingClassCode
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaTableInfo findBySchemaBkCodeIdx(@Param("schemaName") String requiredSchemaName,
		@Param("backingClassCode") int requiredBackingClassCode) {
		return( secure11TableInfoRepository.findBySchemaBkCodeIdx(requiredSchemaName,
			requiredBackingClassCode));
	}

	/**
	 *	ISecureTableInfoBySchemaBkCodeIdxKey entity finder convenience method for object-cored access.
	 *
	 *		@param key The ISecureTableInfoBySchemaBkCodeIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaTableInfo findBySchemaBkCodeIdx(ISecureTableInfoBySchemaBkCodeIdxKey key) {
		return( secure11TableInfoRepository.findBySchemaBkCodeIdx(key.getRequiredSchemaName(), key.getRequiredBackingClassCode()));
	}

	/**
	 *	Find an entity using the columns of the ISecureTableInfoBySchemaRTCodeIdxKey as arguments.
	 *
	 *		@param requiredRuntimeClassCode
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaTableInfo findBySchemaRTCodeIdx(@Param("runtimeClassCode") int requiredRuntimeClassCode) {
		return( secure11TableInfoRepository.findBySchemaRTCodeIdx(requiredRuntimeClassCode));
	}

	/**
	 *	ISecureTableInfoBySchemaRTCodeIdxKey entity finder convenience method for object-cored access.
	 *
	 *		@param key The ISecureTableInfoBySchemaRTCodeIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaTableInfo findBySchemaRTCodeIdx(ISecureTableInfoBySchemaRTCodeIdxKey key) {
		return( secure11TableInfoRepository.findBySchemaRTCodeIdx(key.getRequiredRuntimeClassCode()));
	}

	// SecureTableInfo specified lock-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTableInfoId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaTableInfo lockByIdIdx(@Param("tableInfoId") int requiredTableInfoId) {
		return( secure11TableInfoRepository.lockByIdIdx(requiredTableInfoId));
	}

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTableName
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaTableInfo lockByTableNameIdx(@Param("tableName") String requiredTableName) {
		return( secure11TableInfoRepository.lockByTableNameIdx(requiredTableName));
	}

	/**
	 *	ISecureTableInfoByTableNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaTableInfo lockByTableNameIdx(ISecureTableInfoByTableNameIdxKey key) {
		return( secure11TableInfoRepository.lockByTableNameIdx(key.getRequiredTableName()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalSuperName
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaTableInfo> lockBySuperNameIdx(@Param("superName") String optionalSuperName) {
		return( secure11TableInfoRepository.lockBySuperNameIdx(optionalSuperName));
	}

	/**
	 *	ISecureTableInfoBySuperNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaTableInfo> lockBySuperNameIdx(ISecureTableInfoBySuperNameIdxKey key) {
		return( secure11TableInfoRepository.lockBySuperNameIdx(key.getOptionalSuperName()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSchemaName
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaTableInfo> lockBySchemaNameIdx(@Param("schemaName") String requiredSchemaName) {
		return( secure11TableInfoRepository.lockBySchemaNameIdx(requiredSchemaName));
	}

	/**
	 *	ISecureTableInfoBySchemaNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public List<SecureJpaTableInfo> lockBySchemaNameIdx(ISecureTableInfoBySchemaNameIdxKey key) {
		return( secure11TableInfoRepository.lockBySchemaNameIdx(key.getRequiredSchemaName()));
	}

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSchemaName
	 *		@param requiredBackingClassCode
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaTableInfo lockBySchemaBkCodeIdx(@Param("schemaName") String requiredSchemaName,
		@Param("backingClassCode") int requiredBackingClassCode) {
		return( secure11TableInfoRepository.lockBySchemaBkCodeIdx(requiredSchemaName,
			requiredBackingClassCode));
	}

	/**
	 *	ISecureTableInfoBySchemaBkCodeIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaTableInfo lockBySchemaBkCodeIdx(ISecureTableInfoBySchemaBkCodeIdxKey key) {
		return( secure11TableInfoRepository.lockBySchemaBkCodeIdx(key.getRequiredSchemaName(), key.getRequiredBackingClassCode()));
	}

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredRuntimeClassCode
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaTableInfo lockBySchemaRTCodeIdx(@Param("runtimeClassCode") int requiredRuntimeClassCode) {
		return( secure11TableInfoRepository.lockBySchemaRTCodeIdx(requiredRuntimeClassCode));
	}

	/**
	 *	ISecureTableInfoBySchemaRTCodeIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public SecureJpaTableInfo lockBySchemaRTCodeIdx(ISecureTableInfoBySchemaRTCodeIdxKey key) {
		return( secure11TableInfoRepository.lockBySchemaRTCodeIdx(key.getRequiredRuntimeClassCode()));
	}

	// SecureTableInfo specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTableInfoId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteByIdIdx(@Param("tableInfoId") int requiredTableInfoId) {
		secure11TableInfoRepository.deleteByIdIdx(requiredTableInfoId);
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredTableName
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteByTableNameIdx(@Param("tableName") String requiredTableName) {
		secure11TableInfoRepository.deleteByTableNameIdx(requiredTableName);
	}

	/**
	 *	ISecureTableInfoByTableNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The ISecureTableInfoByTableNameIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteByTableNameIdx(ISecureTableInfoByTableNameIdxKey key) {
		secure11TableInfoRepository.deleteByTableNameIdx(key.getRequiredTableName());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalSuperName
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteBySuperNameIdx(@Param("superName") String optionalSuperName) {
		secure11TableInfoRepository.deleteBySuperNameIdx(optionalSuperName);
	}

	/**
	 *	ISecureTableInfoBySuperNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The ISecureTableInfoBySuperNameIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteBySuperNameIdx(ISecureTableInfoBySuperNameIdxKey key) {
		secure11TableInfoRepository.deleteBySuperNameIdx(key.getOptionalSuperName());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSchemaName
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteBySchemaNameIdx(@Param("schemaName") String requiredSchemaName) {
		secure11TableInfoRepository.deleteBySchemaNameIdx(requiredSchemaName);
	}

	/**
	 *	ISecureTableInfoBySchemaNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The ISecureTableInfoBySchemaNameIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteBySchemaNameIdx(ISecureTableInfoBySchemaNameIdxKey key) {
		secure11TableInfoRepository.deleteBySchemaNameIdx(key.getRequiredSchemaName());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredSchemaName
	 *		@param requiredBackingClassCode
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteBySchemaBkCodeIdx(@Param("schemaName") String requiredSchemaName,
		@Param("backingClassCode") int requiredBackingClassCode) {
		secure11TableInfoRepository.deleteBySchemaBkCodeIdx(requiredSchemaName,
			requiredBackingClassCode);
	}

	/**
	 *	ISecureTableInfoBySchemaBkCodeIdxKey based lock method for object-cored access.
	 *
	 *		@param key The ISecureTableInfoBySchemaBkCodeIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteBySchemaBkCodeIdx(ISecureTableInfoBySchemaBkCodeIdxKey key) {
		secure11TableInfoRepository.deleteBySchemaBkCodeIdx(key.getRequiredSchemaName(), key.getRequiredBackingClassCode());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredRuntimeClassCode
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteBySchemaRTCodeIdx(@Param("runtimeClassCode") int requiredRuntimeClassCode) {
		secure11TableInfoRepository.deleteBySchemaRTCodeIdx(requiredRuntimeClassCode);
	}

	/**
	 *	ISecureTableInfoBySchemaRTCodeIdxKey based lock method for object-cored access.
	 *
	 *		@param key The ISecureTableInfoBySchemaRTCodeIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "secure11TransactionManager")
	public void deleteBySchemaRTCodeIdx(ISecureTableInfoBySchemaRTCodeIdxKey key) {
		secure11TableInfoRepository.deleteBySchemaRTCodeIdx(key.getRequiredRuntimeClassCode());
	}

}
