// Description: Java 25 Spring JPA Service for ToolSet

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
 *	Service for the GiKbToolSet entities defined in server.markhome.giai.v1_1.gikb.gikb.jpa
 *	using the GiKbToolSetRepository to access them.
 */
@Service("gikb11JpaToolSetService")
public class GiKbJpaToolSetService {

	@Autowired
	@Qualifier("gikb11EntityManagerFactory")
	private LocalContainerEntityManagerFactoryBean gikb11EntityManagerFactory;

	@Autowired
	private GiKbJpaToolSetRepository gikb11ToolSetRepository;

	/**
	 *	Create an entity, generating any database keys required along the way.
	 *
	 *		@param	data	The entity to be instantiated; must be a specific instance of GiKbJpaToolSet, not a subclass.
	 *
	 *		@return The updated/created entity.
	 */
	@Transactional(propagation = Propagation.REQUIRED,rollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaToolSet create(GiKbJpaToolSet data) {
		final String S_ProcName = "create";
		if (data == null) {
			return( null );
		}
		short originalRequiredId = data.getRequiredId();
		boolean generatedRequiredId = false;
		if (data.getRequiredLookupTool0() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Lookup",
				"Lookup",
				"data.requiredLookupTool0",
				"data.requiredLookupTool0",
				"Tool",
				"Tool",
				null);
		}
		if(data.getRequiredName() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredName");
		}
		if( data.getRequiredToolId0() < IGiKbToolSet.TOOLID0_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getRequiredToolId0()",
				data.getRequiredToolId0(),
				IGiKbToolSet.TOOLID0_MIN_VALUE );
		}
		if( data.getRequiredToolId0() > IGiKbToolSet.TOOLID0_MAX_VALUE ) {
			throw new CFArgumentOverflowException( getClass(),
				S_ProcName,
				0,
				"getRequiredToolId0()",
				data.getRequiredToolId0(),
				IGiKbToolSet.TOOLID0_MAX_VALUE );
		}
		if( data.getOptionalToolId1() != null && data.getOptionalToolId1().compareTo(IGiKbToolSet.TOOLID1_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalToolId1()",
				data.getOptionalToolId1(),
				IGiKbToolSet.TOOLID1_MIN_VALUE );
		}
		if( data.getOptionalToolId1() != null && data.getOptionalToolId1().compareTo(IGiKbToolSet.TOOLID1_MAX_VALUE) > 0) {
			throw new CFArgumentOverflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalToolId1()",
				data.getOptionalToolId1(),
				IGiKbToolSet.TOOLID1_MAX_VALUE );
		}
		if( data.getOptionalToolId2() != null && data.getOptionalToolId2().compareTo(IGiKbToolSet.TOOLID2_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalToolId2()",
				data.getOptionalToolId2(),
				IGiKbToolSet.TOOLID2_MIN_VALUE );
		}
		if( data.getOptionalToolId2() != null && data.getOptionalToolId2().compareTo(IGiKbToolSet.TOOLID2_MAX_VALUE) > 0) {
			throw new CFArgumentOverflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalToolId2()",
				data.getOptionalToolId2(),
				IGiKbToolSet.TOOLID2_MAX_VALUE );
		}
		if( data.getOptionalToolId3() != null && data.getOptionalToolId3().compareTo(IGiKbToolSet.TOOLID3_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalToolId3()",
				data.getOptionalToolId3(),
				IGiKbToolSet.TOOLID3_MIN_VALUE );
		}
		if( data.getOptionalToolId3() != null && data.getOptionalToolId3().compareTo(IGiKbToolSet.TOOLID3_MAX_VALUE) > 0) {
			throw new CFArgumentOverflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalToolId3()",
				data.getOptionalToolId3(),
				IGiKbToolSet.TOOLID3_MAX_VALUE );
		}
		if( data.getOptionalToolId4() != null && data.getOptionalToolId4().compareTo(IGiKbToolSet.TOOLID4_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalToolId4()",
				data.getOptionalToolId4(),
				IGiKbToolSet.TOOLID4_MIN_VALUE );
		}
		if( data.getOptionalToolId4() != null && data.getOptionalToolId4().compareTo(IGiKbToolSet.TOOLID4_MAX_VALUE) > 0) {
			throw new CFArgumentOverflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalToolId4()",
				data.getOptionalToolId4(),
				IGiKbToolSet.TOOLID4_MAX_VALUE );
		}
		if( data.getOptionalToolId5() != null && data.getOptionalToolId5().compareTo(IGiKbToolSet.TOOLID5_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalToolId5()",
				data.getOptionalToolId5(),
				IGiKbToolSet.TOOLID5_MIN_VALUE );
		}
		if( data.getOptionalToolId5() != null && data.getOptionalToolId5().compareTo(IGiKbToolSet.TOOLID5_MAX_VALUE) > 0) {
			throw new CFArgumentOverflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalToolId5()",
				data.getOptionalToolId5(),
				IGiKbToolSet.TOOLID5_MAX_VALUE );
		}
		if( data.getOptionalToolId6() != null && data.getOptionalToolId6().compareTo(IGiKbToolSet.TOOLID6_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalToolId6()",
				data.getOptionalToolId6(),
				IGiKbToolSet.TOOLID6_MIN_VALUE );
		}
		if( data.getOptionalToolId6() != null && data.getOptionalToolId6().compareTo(IGiKbToolSet.TOOLID6_MAX_VALUE) > 0) {
			throw new CFArgumentOverflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalToolId6()",
				data.getOptionalToolId6(),
				IGiKbToolSet.TOOLID6_MAX_VALUE );
		}
		if( data.getOptionalToolId7() != null && data.getOptionalToolId7().compareTo(IGiKbToolSet.TOOLID7_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalToolId7()",
				data.getOptionalToolId7(),
				IGiKbToolSet.TOOLID7_MIN_VALUE );
		}
		if( data.getOptionalToolId7() != null && data.getOptionalToolId7().compareTo(IGiKbToolSet.TOOLID7_MAX_VALUE) > 0) {
			throw new CFArgumentOverflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalToolId7()",
				data.getOptionalToolId7(),
				IGiKbToolSet.TOOLID7_MAX_VALUE );
		}
		try {
			if(data.getPKey() != null && gikb11ToolSetRepository.existsById(($implCommaIJavaOptAtomType$)data.getPKey())) {
				return( (GiKbJpaToolSet)(gikb11ToolSetRepository.findById(($implCommaIJavaOptAtomType$)(data.getPKey())).get()));
			}
			if (data.getRequiredRevision() <= 0) {
				data.setRequiredRevision(1);
			}
			return gikb11ToolSetRepository.save(data);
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
	public GiKbJpaToolSet update(GiKbJpaToolSet data) {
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
		if (data.getRequiredLookupTool0() == null) {
			throw new CFUnresolvedRelationException(getClass(),
				S_ProcName,
				"Lookup",
				"Lookup",
				"data.requiredLookupTool0",
				"data.requiredLookupTool0",
				"Tool",
				"Tool",
				null);
		}
		if(data.getRequiredName() == null) {
			throw new CFNullArgumentException(getClass(),
				S_ProcName,
				0,
				"data.requiredName");
		}
		if( data.getRequiredToolId0() < IGiKbToolSet.TOOLID0_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getRequiredToolId0()",
				data.getRequiredToolId0(),
				IGiKbToolSet.TOOLID0_MIN_VALUE );
		}
		if( data.getRequiredToolId0() > IGiKbToolSet.TOOLID0_MAX_VALUE ) {
			throw new CFArgumentOverflowException( getClass(),
				S_ProcName,
				0,
				"getRequiredToolId0()",
				data.getRequiredToolId0(),
				IGiKbToolSet.TOOLID0_MAX_VALUE );
		}
		if( data.getOptionalToolId1() != null && data.getOptionalToolId1().compareTo(IGiKbToolSet.TOOLID1_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalToolId1()",
				data.getOptionalToolId1(),
				IGiKbToolSet.TOOLID1_MIN_VALUE );
		}
		if( data.getOptionalToolId1() != null && data.getOptionalToolId1().compareTo(IGiKbToolSet.TOOLID1_MAX_VALUE) > 0) {
			throw new CFArgumentOverflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalToolId1()",
				data.getOptionalToolId1(),
				IGiKbToolSet.TOOLID1_MAX_VALUE );
		}
		if( data.getOptionalToolId2() != null && data.getOptionalToolId2().compareTo(IGiKbToolSet.TOOLID2_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalToolId2()",
				data.getOptionalToolId2(),
				IGiKbToolSet.TOOLID2_MIN_VALUE );
		}
		if( data.getOptionalToolId2() != null && data.getOptionalToolId2().compareTo(IGiKbToolSet.TOOLID2_MAX_VALUE) > 0) {
			throw new CFArgumentOverflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalToolId2()",
				data.getOptionalToolId2(),
				IGiKbToolSet.TOOLID2_MAX_VALUE );
		}
		if( data.getOptionalToolId3() != null && data.getOptionalToolId3().compareTo(IGiKbToolSet.TOOLID3_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalToolId3()",
				data.getOptionalToolId3(),
				IGiKbToolSet.TOOLID3_MIN_VALUE );
		}
		if( data.getOptionalToolId3() != null && data.getOptionalToolId3().compareTo(IGiKbToolSet.TOOLID3_MAX_VALUE) > 0) {
			throw new CFArgumentOverflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalToolId3()",
				data.getOptionalToolId3(),
				IGiKbToolSet.TOOLID3_MAX_VALUE );
		}
		if( data.getOptionalToolId4() != null && data.getOptionalToolId4().compareTo(IGiKbToolSet.TOOLID4_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalToolId4()",
				data.getOptionalToolId4(),
				IGiKbToolSet.TOOLID4_MIN_VALUE );
		}
		if( data.getOptionalToolId4() != null && data.getOptionalToolId4().compareTo(IGiKbToolSet.TOOLID4_MAX_VALUE) > 0) {
			throw new CFArgumentOverflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalToolId4()",
				data.getOptionalToolId4(),
				IGiKbToolSet.TOOLID4_MAX_VALUE );
		}
		if( data.getOptionalToolId5() != null && data.getOptionalToolId5().compareTo(IGiKbToolSet.TOOLID5_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalToolId5()",
				data.getOptionalToolId5(),
				IGiKbToolSet.TOOLID5_MIN_VALUE );
		}
		if( data.getOptionalToolId5() != null && data.getOptionalToolId5().compareTo(IGiKbToolSet.TOOLID5_MAX_VALUE) > 0) {
			throw new CFArgumentOverflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalToolId5()",
				data.getOptionalToolId5(),
				IGiKbToolSet.TOOLID5_MAX_VALUE );
		}
		if( data.getOptionalToolId6() != null && data.getOptionalToolId6().compareTo(IGiKbToolSet.TOOLID6_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalToolId6()",
				data.getOptionalToolId6(),
				IGiKbToolSet.TOOLID6_MIN_VALUE );
		}
		if( data.getOptionalToolId6() != null && data.getOptionalToolId6().compareTo(IGiKbToolSet.TOOLID6_MAX_VALUE) > 0) {
			throw new CFArgumentOverflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalToolId6()",
				data.getOptionalToolId6(),
				IGiKbToolSet.TOOLID6_MAX_VALUE );
		}
		if( data.getOptionalToolId7() != null && data.getOptionalToolId7().compareTo(IGiKbToolSet.TOOLID7_MIN_VALUE) < 0) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalToolId7()",
				data.getOptionalToolId7(),
				IGiKbToolSet.TOOLID7_MIN_VALUE );
		}
		if( data.getOptionalToolId7() != null && data.getOptionalToolId7().compareTo(IGiKbToolSet.TOOLID7_MAX_VALUE) > 0) {
			throw new CFArgumentOverflowException( getClass(),
				S_ProcName,
				0,
				"getOptionalToolId7()",
				data.getOptionalToolId7(),
				IGiKbToolSet.TOOLID7_MAX_VALUE );
		}
		// Ensure the entity exists and that the revision matches
		GiKbJpaToolSet existing = gikb11ToolSetRepository.findById(($implCommaIJavaOptAtomType$)(data.getPKey()))
			.orElseThrow(() -> new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey()));
		if (existing.getRequiredRevision() != data.getRequiredRevision()) {
			throw new CFCollisionDetectedException(getClass(), S_ProcName, data.getPKey());
		}
		// Apply superior data relationships of GiKbToolSet to existing object
		existing.setRequiredLookupTool0(data.getRequiredLookupTool0());
		existing.setOptionalLookupTool1(data.getOptionalLookupTool1());
		existing.setOptionalLookupTool2(data.getOptionalLookupTool2());
		existing.setOptionalLookupTool3(data.getOptionalLookupTool3());
		existing.setOptionalLookupTool4(data.getOptionalLookupTool4());
		existing.setOptionalLookupTool5(data.getOptionalLookupTool5());
		existing.setOptionalLookupTool6(data.getOptionalLookupTool6());
		existing.setOptionalLookupTool7(data.getOptionalLookupTool7());
		// Apply data columns of GiKbToolSet to existing object
		existing.setRequiredName(data.getRequiredName());
		existing.setOptionalDescr(data.getOptionalDescr());
		existing.setOptionalRevisionString(data.getOptionalRevisionString());
		existing.setRequiredIsSupported(data.getRequiredIsSupported());
		existing.setRequiredGenerate(data.getRequiredGenerate());
		existing.setRequiredToolId0(data.getRequiredToolId0());
		existing.setOptionalToolId1(data.getOptionalToolId1());
		existing.setOptionalToolId2(data.getOptionalToolId2());
		existing.setOptionalToolId3(data.getOptionalToolId3());
		existing.setOptionalToolId4(data.getOptionalToolId4());
		existing.setOptionalToolId5(data.getOptionalToolId5());
		existing.setOptionalToolId6(data.getOptionalToolId6());
		existing.setOptionalToolId7(data.getOptionalToolId7());
		// Save the changes we've made
		return gikb11ToolSetRepository.save(existing);
	}

	/**
	 *	Argument-cored find database instance for compatibility with the current MSS code factory code base.
	 *
	 *		@param requiredId
	 *
	 *		@return The retrieved entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaToolSet find(@Param("id") short requiredId) {
		return( gikb11ToolSetRepository.get(requiredId));
	}

	/**
	 *	Retrieve all entities from the repository
	 *
	 *		@return The list of retrieved entities, which may be empty
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaToolSet> findAll() {
		return( gikb11ToolSetRepository.findAll() );
	}

	// GiKbToolSet specified index finders

	/**
	 *	Find an entity using the columns of the IGiKbToolSetByNameIdxKey as arguments.
	 *
	 *		@param requiredName
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaToolSet findByNameIdx(@Param("name") String requiredName) {
		return( gikb11ToolSetRepository.findByNameIdx(requiredName));
	}

	/**
	 *	IGiKbToolSetByNameIdxKey entity finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbToolSetByNameIdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaToolSet findByNameIdx(IGiKbToolSetByNameIdxKey key) {
		return( gikb11ToolSetRepository.findByNameIdx(key.getRequiredName()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbToolSetByTool0IdxKey as arguments.
	 *
	 *		@param requiredToolId0
	 *
	 *		@return List&lt;GiKbJpaToolSet&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaToolSet> findByTool0Idx(@Param("toolId0") short requiredToolId0) {
		return( gikb11ToolSetRepository.findByTool0Idx(requiredToolId0));
	}

	/**
	 *	IGiKbToolSetByTool0IdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbToolSetByTool0IdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaToolSet> findByTool0Idx(IGiKbToolSetByTool0IdxKey key) {
		return( gikb11ToolSetRepository.findByTool0Idx(key.getRequiredToolId0()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbToolSetByTool1IdxKey as arguments.
	 *
	 *		@param optionalToolId1
	 *
	 *		@return List&lt;GiKbJpaToolSet&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaToolSet> findByTool1Idx(@Param("toolId1") Short optionalToolId1) {
		return( gikb11ToolSetRepository.findByTool1Idx(optionalToolId1));
	}

	/**
	 *	IGiKbToolSetByTool1IdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbToolSetByTool1IdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaToolSet> findByTool1Idx(IGiKbToolSetByTool1IdxKey key) {
		return( gikb11ToolSetRepository.findByTool1Idx(key.getOptionalToolId1()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbToolSetByTool2IdxKey as arguments.
	 *
	 *		@param optionalToolId2
	 *
	 *		@return List&lt;GiKbJpaToolSet&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaToolSet> findByTool2Idx(@Param("toolId2") Short optionalToolId2) {
		return( gikb11ToolSetRepository.findByTool2Idx(optionalToolId2));
	}

	/**
	 *	IGiKbToolSetByTool2IdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbToolSetByTool2IdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaToolSet> findByTool2Idx(IGiKbToolSetByTool2IdxKey key) {
		return( gikb11ToolSetRepository.findByTool2Idx(key.getOptionalToolId2()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbToolSetByTool3IdxKey as arguments.
	 *
	 *		@param optionalToolId3
	 *
	 *		@return List&lt;GiKbJpaToolSet&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaToolSet> findByTool3Idx(@Param("toolId3") Short optionalToolId3) {
		return( gikb11ToolSetRepository.findByTool3Idx(optionalToolId3));
	}

	/**
	 *	IGiKbToolSetByTool3IdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbToolSetByTool3IdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaToolSet> findByTool3Idx(IGiKbToolSetByTool3IdxKey key) {
		return( gikb11ToolSetRepository.findByTool3Idx(key.getOptionalToolId3()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbToolSetByTool4IdxKey as arguments.
	 *
	 *		@param optionalToolId4
	 *
	 *		@return List&lt;GiKbJpaToolSet&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaToolSet> findByTool4Idx(@Param("toolId4") Short optionalToolId4) {
		return( gikb11ToolSetRepository.findByTool4Idx(optionalToolId4));
	}

	/**
	 *	IGiKbToolSetByTool4IdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbToolSetByTool4IdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaToolSet> findByTool4Idx(IGiKbToolSetByTool4IdxKey key) {
		return( gikb11ToolSetRepository.findByTool4Idx(key.getOptionalToolId4()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbToolSetByTool5IdxKey as arguments.
	 *
	 *		@param optionalToolId5
	 *
	 *		@return List&lt;GiKbJpaToolSet&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaToolSet> findByTool5Idx(@Param("toolId5") Short optionalToolId5) {
		return( gikb11ToolSetRepository.findByTool5Idx(optionalToolId5));
	}

	/**
	 *	IGiKbToolSetByTool5IdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbToolSetByTool5IdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaToolSet> findByTool5Idx(IGiKbToolSetByTool5IdxKey key) {
		return( gikb11ToolSetRepository.findByTool5Idx(key.getOptionalToolId5()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbToolSetByTool6IdxKey as arguments.
	 *
	 *		@param optionalToolId6
	 *
	 *		@return List&lt;GiKbJpaToolSet&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaToolSet> findByTool6Idx(@Param("toolId6") Short optionalToolId6) {
		return( gikb11ToolSetRepository.findByTool6Idx(optionalToolId6));
	}

	/**
	 *	IGiKbToolSetByTool6IdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbToolSetByTool6IdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaToolSet> findByTool6Idx(IGiKbToolSetByTool6IdxKey key) {
		return( gikb11ToolSetRepository.findByTool6Idx(key.getOptionalToolId6()));
	}

	/**
	 *	Find zero or more entities into a List using the columns of the IGiKbToolSetByTool7IdxKey as arguments.
	 *
	 *		@param optionalToolId7
	 *
	 *		@return List&lt;GiKbJpaToolSet&gt; of the found entities, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaToolSet> findByTool7Idx(@Param("toolId7") Short optionalToolId7) {
		return( gikb11ToolSetRepository.findByTool7Idx(optionalToolId7));
	}

	/**
	 *	IGiKbToolSetByTool7IdxKey entity list finder convenience method for object-cored access.
	 *
	 *		@param key The IGiKbToolSetByTool7IdxKey instance to use for the query arguments.
	 *
	 *		@return The found entity list, which may be empty.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaToolSet> findByTool7Idx(IGiKbToolSetByTool7IdxKey key) {
		return( gikb11ToolSetRepository.findByTool7Idx(key.getOptionalToolId7()));
	}

	// GiKbToolSet specified lock-by-index methods

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredId
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaToolSet lockByIdIdx(@Param("id") short requiredId) {
		return( gikb11ToolSetRepository.lockByIdIdx(requiredId));
	}

	/**
	 *	Argument-cored lock database entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredName
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaToolSet lockByNameIdx(@Param("name") String requiredName) {
		return( gikb11ToolSetRepository.lockByNameIdx(requiredName));
	}

	/**
	 *	IGiKbToolSetByNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return The locked entity, refreshed from the data store, or null if no such entity exists.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public GiKbJpaToolSet lockByNameIdx(IGiKbToolSetByNameIdxKey key) {
		return( gikb11ToolSetRepository.lockByNameIdx(key.getRequiredName()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredToolId0
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaToolSet> lockByTool0Idx(@Param("toolId0") short requiredToolId0) {
		return( gikb11ToolSetRepository.lockByTool0Idx(requiredToolId0));
	}

	/**
	 *	IGiKbToolSetByTool0IdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaToolSet> lockByTool0Idx(IGiKbToolSetByTool0IdxKey key) {
		return( gikb11ToolSetRepository.lockByTool0Idx(key.getRequiredToolId0()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalToolId1
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaToolSet> lockByTool1Idx(@Param("toolId1") Short optionalToolId1) {
		return( gikb11ToolSetRepository.lockByTool1Idx(optionalToolId1));
	}

	/**
	 *	IGiKbToolSetByTool1IdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaToolSet> lockByTool1Idx(IGiKbToolSetByTool1IdxKey key) {
		return( gikb11ToolSetRepository.lockByTool1Idx(key.getOptionalToolId1()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalToolId2
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaToolSet> lockByTool2Idx(@Param("toolId2") Short optionalToolId2) {
		return( gikb11ToolSetRepository.lockByTool2Idx(optionalToolId2));
	}

	/**
	 *	IGiKbToolSetByTool2IdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaToolSet> lockByTool2Idx(IGiKbToolSetByTool2IdxKey key) {
		return( gikb11ToolSetRepository.lockByTool2Idx(key.getOptionalToolId2()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalToolId3
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaToolSet> lockByTool3Idx(@Param("toolId3") Short optionalToolId3) {
		return( gikb11ToolSetRepository.lockByTool3Idx(optionalToolId3));
	}

	/**
	 *	IGiKbToolSetByTool3IdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaToolSet> lockByTool3Idx(IGiKbToolSetByTool3IdxKey key) {
		return( gikb11ToolSetRepository.lockByTool3Idx(key.getOptionalToolId3()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalToolId4
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaToolSet> lockByTool4Idx(@Param("toolId4") Short optionalToolId4) {
		return( gikb11ToolSetRepository.lockByTool4Idx(optionalToolId4));
	}

	/**
	 *	IGiKbToolSetByTool4IdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaToolSet> lockByTool4Idx(IGiKbToolSetByTool4IdxKey key) {
		return( gikb11ToolSetRepository.lockByTool4Idx(key.getOptionalToolId4()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalToolId5
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaToolSet> lockByTool5Idx(@Param("toolId5") Short optionalToolId5) {
		return( gikb11ToolSetRepository.lockByTool5Idx(optionalToolId5));
	}

	/**
	 *	IGiKbToolSetByTool5IdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaToolSet> lockByTool5Idx(IGiKbToolSetByTool5IdxKey key) {
		return( gikb11ToolSetRepository.lockByTool5Idx(key.getOptionalToolId5()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalToolId6
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaToolSet> lockByTool6Idx(@Param("toolId6") Short optionalToolId6) {
		return( gikb11ToolSetRepository.lockByTool6Idx(optionalToolId6));
	}

	/**
	 *	IGiKbToolSetByTool6IdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaToolSet> lockByTool6Idx(IGiKbToolSetByTool6IdxKey key) {
		return( gikb11ToolSetRepository.lockByTool6Idx(key.getOptionalToolId6()));
	}

	/**
	 *	Argument-cored lock database instance for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity locks, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalToolId7
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaToolSet> lockByTool7Idx(@Param("toolId7") Short optionalToolId7) {
		return( gikb11ToolSetRepository.lockByTool7Idx(optionalToolId7));
	}

	/**
	 *	IGiKbToolSetByTool7IdxKey based lock method for object-cored access.
	 *
	 *		@param key The key of the entity to be locked.
	 *
	 *		@return A list of locked entities, refreshed from the data store, or an empty list if no such entities exist.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public List<GiKbJpaToolSet> lockByTool7Idx(IGiKbToolSetByTool7IdxKey key) {
		return( gikb11ToolSetRepository.lockByTool7Idx(key.getOptionalToolId7()));
	}

	// GiKbToolSet specified delete-by-index methods

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredId
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByIdIdx(@Param("id") short requiredId) {
		gikb11ToolSetRepository.deleteByIdIdx(requiredId);
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredName
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByNameIdx(@Param("name") String requiredName) {
		gikb11ToolSetRepository.deleteByNameIdx(requiredName);
	}

	/**
	 *	IGiKbToolSetByNameIdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbToolSetByNameIdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByNameIdx(IGiKbToolSetByNameIdxKey key) {
		gikb11ToolSetRepository.deleteByNameIdx(key.getRequiredName());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param requiredToolId0
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByTool0Idx(@Param("toolId0") short requiredToolId0) {
		gikb11ToolSetRepository.deleteByTool0Idx(requiredToolId0);
	}

	/**
	 *	IGiKbToolSetByTool0IdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbToolSetByTool0IdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByTool0Idx(IGiKbToolSetByTool0IdxKey key) {
		gikb11ToolSetRepository.deleteByTool0Idx(key.getRequiredToolId0());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalToolId1
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByTool1Idx(@Param("toolId1") Short optionalToolId1) {
		gikb11ToolSetRepository.deleteByTool1Idx(optionalToolId1);
	}

	/**
	 *	IGiKbToolSetByTool1IdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbToolSetByTool1IdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByTool1Idx(IGiKbToolSetByTool1IdxKey key) {
		gikb11ToolSetRepository.deleteByTool1Idx(key.getOptionalToolId1());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalToolId2
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByTool2Idx(@Param("toolId2") Short optionalToolId2) {
		gikb11ToolSetRepository.deleteByTool2Idx(optionalToolId2);
	}

	/**
	 *	IGiKbToolSetByTool2IdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbToolSetByTool2IdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByTool2Idx(IGiKbToolSetByTool2IdxKey key) {
		gikb11ToolSetRepository.deleteByTool2Idx(key.getOptionalToolId2());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalToolId3
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByTool3Idx(@Param("toolId3") Short optionalToolId3) {
		gikb11ToolSetRepository.deleteByTool3Idx(optionalToolId3);
	}

	/**
	 *	IGiKbToolSetByTool3IdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbToolSetByTool3IdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByTool3Idx(IGiKbToolSetByTool3IdxKey key) {
		gikb11ToolSetRepository.deleteByTool3Idx(key.getOptionalToolId3());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalToolId4
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByTool4Idx(@Param("toolId4") Short optionalToolId4) {
		gikb11ToolSetRepository.deleteByTool4Idx(optionalToolId4);
	}

	/**
	 *	IGiKbToolSetByTool4IdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbToolSetByTool4IdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByTool4Idx(IGiKbToolSetByTool4IdxKey key) {
		gikb11ToolSetRepository.deleteByTool4Idx(key.getOptionalToolId4());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalToolId5
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByTool5Idx(@Param("toolId5") Short optionalToolId5) {
		gikb11ToolSetRepository.deleteByTool5Idx(optionalToolId5);
	}

	/**
	 *	IGiKbToolSetByTool5IdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbToolSetByTool5IdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByTool5Idx(IGiKbToolSetByTool5IdxKey key) {
		gikb11ToolSetRepository.deleteByTool5Idx(key.getOptionalToolId5());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalToolId6
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByTool6Idx(@Param("toolId6") Short optionalToolId6) {
		gikb11ToolSetRepository.deleteByTool6Idx(optionalToolId6);
	}

	/**
	 *	IGiKbToolSetByTool6IdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbToolSetByTool6IdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByTool6Idx(IGiKbToolSetByTool6IdxKey key) {
		gikb11ToolSetRepository.deleteByTool6Idx(key.getOptionalToolId6());
	}

	/**
	 *	Argument-cored delete entity for compatibility with the current MSS code factory code base, uses @Transactional to acquire a JPA entity lock, which may or may not imply an actual database lock during the transaction.
	 *
	 *		@param optionalToolId7
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByTool7Idx(@Param("toolId7") Short optionalToolId7) {
		gikb11ToolSetRepository.deleteByTool7Idx(optionalToolId7);
	}

	/**
	 *	IGiKbToolSetByTool7IdxKey based lock method for object-cored access.
	 *
	 *		@param key The IGiKbToolSetByTool7IdxKey of the entity to be locked.
	 */
	@Transactional(propagation = Propagation.REQUIRED, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
	public void deleteByTool7Idx(IGiKbToolSetByTool7IdxKey key) {
		gikb11ToolSetRepository.deleteByTool7Idx(key.getOptionalToolId7());
	}

}
