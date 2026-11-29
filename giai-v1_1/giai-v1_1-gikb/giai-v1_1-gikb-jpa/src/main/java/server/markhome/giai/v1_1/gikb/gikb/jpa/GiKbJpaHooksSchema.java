// Description: Java 25 Spring JPA Hooks for GiKb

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
import java.net.InetAddress;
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
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import server.markhome.giai.v1_1.gikb.gikb.*;
import server.markhome.giai.v1_1.gikb.gikb.jpa.*;

/**
 *	Hooks for schema GiKb Spring resources that need to be used by getter-wrappers for AtomicReference members of the multi-threaded wedge between Spring resources and POJO code.
 *	This implementation wraps the Spring singletons instantiated during Spring's boot process for the server.markhome.giai.v1_1.gikb.gikb.jpa package.  It resolves all known standard Spring resources for the LocalContainerEntityManagerFactoryBean, SchemaService, IdGenService, and the GiKb*Repository and GiKb*Service singletons that the POJOs need to invoke.  However, it relies on late-initialization during dynamic instance creation (i.e. new GiKbJpaSchemaHooks()) instead of being initialized as a Spring singleton. As the Spring instance hierarchy is instantiated before any instances of this class are instantiated, the net result bridges the gap between POJO and Spring JPA.
 */
@Service("gikb11JpaHooksSchema")
public class GiKbJpaHooksSchema {

	@Autowired
	@Qualifier("gikb11EntityManagerFactory")
	private LocalContainerEntityManagerFactoryBean gikb11EntityManagerFactory;

	@Autowired
	private GiKbJpaClusterRepository clusterRepository;

	@Autowired
	private GiKbJpaHostNodeRepository hostNodeRepository;

	@Autowired
	private GiKbJpaSecAppRepository secAppRepository;

	@Autowired
	private GiKbJpaSecDeviceRepository secDeviceRepository;

	@Autowired
	private GiKbJpaSecFormRepository secFormRepository;

	@Autowired
	private GiKbJpaSecGroupRepository secGroupRepository;

	@Autowired
	private GiKbJpaSecGroupFormRepository secGroupFormRepository;

	@Autowired
	private GiKbJpaSecGrpIncRepository secGrpIncRepository;

	@Autowired
	private GiKbJpaSecGrpMembRepository secGrpMembRepository;

	@Autowired
	private GiKbJpaSecSessionRepository secSessionRepository;

	@Autowired
	private GiKbJpaSecUserRepository secUserRepository;

	@Autowired
	private GiKbJpaSysClusterRepository sysClusterRepository;

	@Autowired
	private GiKbJpaTenantRepository tenantRepository;

	@Autowired
	private GiKbJpaTSecGroupRepository tSecGroupRepository;

	@Autowired
	private GiKbJpaTSecGrpIncRepository tSecGrpIncRepository;

	@Autowired
	private GiKbJpaTSecGrpMembRepository tSecGrpMembRepository;

	@Autowired
	private GiKbJpaDefClassRepository defClassRepository;

	@Autowired
	private GiKbJpaGelCacheRepository gelCacheRepository;

	@Autowired
	private GiKbJpaGelInstructionRepository gelInstructionRepository;

	@Autowired
	private GiKbJpaGelIteratorRepository gelIteratorRepository;

	@Autowired
	private GiKbJpaGelSpreadRepository gelSpreadRepository;

	@Autowired
	private GiKbJpaGelPopRepository gelPopRepository;

	@Autowired
	private GiKbJpaGelPrefixLineRepository gelPrefixLineRepository;

	@Autowired
	private GiKbJpaGelReferenceRepository gelReferenceRepository;

	@Autowired
	private GiKbJpaGelCallRepository gelCallRepository;

	@Autowired
	private GiKbJpaGelSequenceRepository gelSequenceRepository;

	@Autowired
	private GiKbJpaGelSwitchRepository gelSwitchRepository;

	@Autowired
	private GiKbJpaGelSwitchLimbRepository gelSwitchLimbRepository;

	@Autowired
	private GiKbJpaGenItemRepository genItemRepository;

	@Autowired
	private GiKbJpaGenIteratorRepository genIteratorRepository;

	@Autowired
	private GiKbJpaGenReferenceRepository genReferenceRepository;

	@Autowired
	private GiKbJpaGenRuleRepository genRuleRepository;

	@Autowired
	private GiKbJpaGenTruncRepository genTruncRepository;

	@Autowired
	private GiKbJpaRuleCartRepository ruleCartRepository;

	@Autowired
	private GiKbJpaRuleTypeRepository ruleTypeRepository;

	@Autowired
	private GiKbJpaToolRepository toolRepository;

	@Autowired
	private GiKbJpaToolSetRepository toolSetRepository;

	@Autowired
	private GiKbJpaGelBoilerplateRepository gelBoilerplateRepository;

	@Autowired
	private GiKbJpaGelErrorRepository gelErrorRepository;

	@Autowired
	private GiKbJpaGelBuiltinRepository gelBuiltinRepository;

	@Autowired
	private GiKbJpaGelConstrainRepository gelConstrainRepository;

	@Autowired
	private GiKbJpaGelCounterRepository gelCounterRepository;

	@Autowired
	private GiKbJpaGelExecutableRepository gelExecutableRepository;

	@Autowired
	private GiKbJpaGelExpansionRepository gelExpansionRepository;

	@Autowired
	private GiKbJpaGelModifierRepository gelModifierRepository;

	@Autowired
	private GiKbJpaGenBindRepository genBindRepository;

	@Autowired
	private GiKbJpaGenFileRepository genFileRepository;

	@Autowired
	@Qualifier("gikb11JpaSchemaService")
	private GiKbJpaSchemaService schemaService;

	@Autowired
	@Qualifier("gikb11JpaFactory")
	private GiKbJpaFactoryService factoryService;

	@Autowired
	@Qualifier("GiKb11JpaIdGenService")
	private GiKbJpaIdGenService idGenService;

	@Autowired
	@Qualifier("gikb11JpaClusterService")
	private GiKbJpaClusterService clusterService;

	@Autowired
	@Qualifier("gikb11JpaHostNodeService")
	private GiKbJpaHostNodeService hostNodeService;

	@Autowired
	@Qualifier("gikb11JpaSecAppService")
	private GiKbJpaSecAppService secAppService;

	@Autowired
	@Qualifier("gikb11JpaSecDeviceService")
	private GiKbJpaSecDeviceService secDeviceService;

	@Autowired
	@Qualifier("gikb11JpaSecFormService")
	private GiKbJpaSecFormService secFormService;

	@Autowired
	@Qualifier("gikb11JpaSecGroupService")
	private GiKbJpaSecGroupService secGroupService;

	@Autowired
	@Qualifier("gikb11JpaSecGroupFormService")
	private GiKbJpaSecGroupFormService secGroupFormService;

	@Autowired
	@Qualifier("gikb11JpaSecGrpIncService")
	private GiKbJpaSecGrpIncService secGrpIncService;

	@Autowired
	@Qualifier("gikb11JpaSecGrpMembService")
	private GiKbJpaSecGrpMembService secGrpMembService;

	@Autowired
	@Qualifier("gikb11JpaSecSessionService")
	private GiKbJpaSecSessionService secSessionService;

	@Autowired
	@Qualifier("gikb11JpaSecUserService")
	private GiKbJpaSecUserService secUserService;

	@Autowired
	@Qualifier("gikb11JpaSysClusterService")
	private GiKbJpaSysClusterService sysClusterService;

	@Autowired
	@Qualifier("gikb11JpaTenantService")
	private GiKbJpaTenantService tenantService;

	@Autowired
	@Qualifier("gikb11JpaTSecGroupService")
	private GiKbJpaTSecGroupService tSecGroupService;

	@Autowired
	@Qualifier("gikb11JpaTSecGrpIncService")
	private GiKbJpaTSecGrpIncService tSecGrpIncService;

	@Autowired
	@Qualifier("gikb11JpaTSecGrpMembService")
	private GiKbJpaTSecGrpMembService tSecGrpMembService;

	@Autowired
	@Qualifier("gikb11JpaDefClassService")
	private GiKbJpaDefClassService defClassService;

	@Autowired
	@Qualifier("gikb11JpaGelCacheService")
	private GiKbJpaGelCacheService gelCacheService;

	@Autowired
	@Qualifier("gikb11JpaGelInstructionService")
	private GiKbJpaGelInstructionService gelInstructionService;

	@Autowired
	@Qualifier("gikb11JpaGelIteratorService")
	private GiKbJpaGelIteratorService gelIteratorService;

	@Autowired
	@Qualifier("gikb11JpaGelSpreadService")
	private GiKbJpaGelSpreadService gelSpreadService;

	@Autowired
	@Qualifier("gikb11JpaGelPopService")
	private GiKbJpaGelPopService gelPopService;

	@Autowired
	@Qualifier("gikb11JpaGelPrefixLineService")
	private GiKbJpaGelPrefixLineService gelPrefixLineService;

	@Autowired
	@Qualifier("gikb11JpaGelReferenceService")
	private GiKbJpaGelReferenceService gelReferenceService;

	@Autowired
	@Qualifier("gikb11JpaGelCallService")
	private GiKbJpaGelCallService gelCallService;

	@Autowired
	@Qualifier("gikb11JpaGelSequenceService")
	private GiKbJpaGelSequenceService gelSequenceService;

	@Autowired
	@Qualifier("gikb11JpaGelSwitchService")
	private GiKbJpaGelSwitchService gelSwitchService;

	@Autowired
	@Qualifier("gikb11JpaGelSwitchLimbService")
	private GiKbJpaGelSwitchLimbService gelSwitchLimbService;

	@Autowired
	@Qualifier("gikb11JpaGenItemService")
	private GiKbJpaGenItemService genItemService;

	@Autowired
	@Qualifier("gikb11JpaGenIteratorService")
	private GiKbJpaGenIteratorService genIteratorService;

	@Autowired
	@Qualifier("gikb11JpaGenReferenceService")
	private GiKbJpaGenReferenceService genReferenceService;

	@Autowired
	@Qualifier("gikb11JpaGenRuleService")
	private GiKbJpaGenRuleService genRuleService;

	@Autowired
	@Qualifier("gikb11JpaGenTruncService")
	private GiKbJpaGenTruncService genTruncService;

	@Autowired
	@Qualifier("gikb11JpaRuleCartService")
	private GiKbJpaRuleCartService ruleCartService;

	@Autowired
	@Qualifier("gikb11JpaRuleTypeService")
	private GiKbJpaRuleTypeService ruleTypeService;

	@Autowired
	@Qualifier("gikb11JpaToolService")
	private GiKbJpaToolService toolService;

	@Autowired
	@Qualifier("gikb11JpaToolSetService")
	private GiKbJpaToolSetService toolSetService;

	@Autowired
	@Qualifier("gikb11JpaGelBoilerplateService")
	private GiKbJpaGelBoilerplateService gelBoilerplateService;

	@Autowired
	@Qualifier("gikb11JpaGelErrorService")
	private GiKbJpaGelErrorService gelErrorService;

	@Autowired
	@Qualifier("gikb11JpaGelBuiltinService")
	private GiKbJpaGelBuiltinService gelBuiltinService;

	@Autowired
	@Qualifier("gikb11JpaGelConstrainService")
	private GiKbJpaGelConstrainService gelConstrainService;

	@Autowired
	@Qualifier("gikb11JpaGelCounterService")
	private GiKbJpaGelCounterService gelCounterService;

	@Autowired
	@Qualifier("gikb11JpaGelExecutableService")
	private GiKbJpaGelExecutableService gelExecutableService;

	@Autowired
	@Qualifier("gikb11JpaGelExpansionService")
	private GiKbJpaGelExpansionService gelExpansionService;

	@Autowired
	@Qualifier("gikb11JpaGelModifierService")
	private GiKbJpaGelModifierService gelModifierService;

	@Autowired
	@Qualifier("gikb11JpaGenBindService")
	private GiKbJpaGenBindService genBindService;

	@Autowired
	@Qualifier("gikb11JpaGenFileService")
	private GiKbJpaGenFileService genFileService;

	public LocalContainerEntityManagerFactoryBean getEntityManagerFactoryBean() {
		if ( gikb11EntityManagerFactory == null ) {
			// Dynamically resolve the repository by qualifier name
			throw new CFNotImplementedYetException( getClass(), "getEntityManagerFactoryBean",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( gikb11EntityManagerFactory );
	}

	public GiKbJpaSchemaService getSchemaService() {
		if ( schemaService == null ) {
			// Dynamically resolve the repository by qualifier name
			throw new CFNotImplementedYetException( getClass(), "getSchemaService",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( schemaService );
	}

	public GiKbJpaFactoryService getFactoryService() {
		if ( factoryService == null ) {
			// Dynamically resolve the factory by qualifier name
			throw new CFNotImplementedYetException( getClass(), "getFactoryService",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( factoryService );
	}

	public GiKbJpaIdGenService getIdGenService() {
		if ( idGenService == null ) {
			// Dynamically resolve the repository by qualifier name
			throw new CFNotImplementedYetException( getClass(), "getIdGenService",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( idGenService );
	}

	public GiKbJpaClusterRepository getClusterRepository() {
		if ( clusterRepository == null ) {
			// Dynamically resolve the repository by interface type
			throw new CFNotImplementedYetException( getClass(), "getClusterRepository",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( clusterRepository );
	}

	public GiKbJpaHostNodeRepository getHostNodeRepository() {
		if ( hostNodeRepository == null ) {
			// Dynamically resolve the repository by interface type
			throw new CFNotImplementedYetException( getClass(), "getHostNodeRepository",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( hostNodeRepository );
	}

	public GiKbJpaSecAppRepository getSecAppRepository() {
		if ( secAppRepository == null ) {
			// Dynamically resolve the repository by interface type
			throw new CFNotImplementedYetException( getClass(), "getSecAppRepository",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( secAppRepository );
	}

	public GiKbJpaSecDeviceRepository getSecDeviceRepository() {
		if ( secDeviceRepository == null ) {
			// Dynamically resolve the repository by interface type
			throw new CFNotImplementedYetException( getClass(), "getSecDeviceRepository",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( secDeviceRepository );
	}

	public GiKbJpaSecFormRepository getSecFormRepository() {
		if ( secFormRepository == null ) {
			// Dynamically resolve the repository by interface type
			throw new CFNotImplementedYetException( getClass(), "getSecFormRepository",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( secFormRepository );
	}

	public GiKbJpaSecGroupRepository getSecGroupRepository() {
		if ( secGroupRepository == null ) {
			// Dynamically resolve the repository by interface type
			throw new CFNotImplementedYetException( getClass(), "getSecGroupRepository",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( secGroupRepository );
	}

	public GiKbJpaSecGroupFormRepository getSecGroupFormRepository() {
		if ( secGroupFormRepository == null ) {
			// Dynamically resolve the repository by interface type
			throw new CFNotImplementedYetException( getClass(), "getSecGroupFormRepository",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( secGroupFormRepository );
	}

	public GiKbJpaSecGrpIncRepository getSecGrpIncRepository() {
		if ( secGrpIncRepository == null ) {
			// Dynamically resolve the repository by interface type
			throw new CFNotImplementedYetException( getClass(), "getSecGrpIncRepository",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( secGrpIncRepository );
	}

	public GiKbJpaSecGrpMembRepository getSecGrpMembRepository() {
		if ( secGrpMembRepository == null ) {
			// Dynamically resolve the repository by interface type
			throw new CFNotImplementedYetException( getClass(), "getSecGrpMembRepository",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( secGrpMembRepository );
	}

	public GiKbJpaSecSessionRepository getSecSessionRepository() {
		if ( secSessionRepository == null ) {
			// Dynamically resolve the repository by interface type
			throw new CFNotImplementedYetException( getClass(), "getSecSessionRepository",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( secSessionRepository );
	}

	public GiKbJpaSecUserRepository getSecUserRepository() {
		if ( secUserRepository == null ) {
			// Dynamically resolve the repository by interface type
			throw new CFNotImplementedYetException( getClass(), "getSecUserRepository",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( secUserRepository );
	}

	public GiKbJpaSysClusterRepository getSysClusterRepository() {
		if ( sysClusterRepository == null ) {
			// Dynamically resolve the repository by interface type
			throw new CFNotImplementedYetException( getClass(), "getSysClusterRepository",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( sysClusterRepository );
	}

	public GiKbJpaTenantRepository getTenantRepository() {
		if ( tenantRepository == null ) {
			// Dynamically resolve the repository by interface type
			throw new CFNotImplementedYetException( getClass(), "getTenantRepository",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( tenantRepository );
	}

	public GiKbJpaTSecGroupRepository getTSecGroupRepository() {
		if ( tSecGroupRepository == null ) {
			// Dynamically resolve the repository by interface type
			throw new CFNotImplementedYetException( getClass(), "getTSecGroupRepository",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( tSecGroupRepository );
	}

	public GiKbJpaTSecGrpIncRepository getTSecGrpIncRepository() {
		if ( tSecGrpIncRepository == null ) {
			// Dynamically resolve the repository by interface type
			throw new CFNotImplementedYetException( getClass(), "getTSecGrpIncRepository",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( tSecGrpIncRepository );
	}

	public GiKbJpaTSecGrpMembRepository getTSecGrpMembRepository() {
		if ( tSecGrpMembRepository == null ) {
			// Dynamically resolve the repository by interface type
			throw new CFNotImplementedYetException( getClass(), "getTSecGrpMembRepository",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( tSecGrpMembRepository );
	}

	public GiKbJpaDefClassRepository getDefClassRepository() {
		if ( defClassRepository == null ) {
			// Dynamically resolve the repository by interface type
			throw new CFNotImplementedYetException( getClass(), "getDefClassRepository",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( defClassRepository );
	}

	public GiKbJpaGelCacheRepository getGelCacheRepository() {
		if ( gelCacheRepository == null ) {
			// Dynamically resolve the repository by interface type
			throw new CFNotImplementedYetException( getClass(), "getGelCacheRepository",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( gelCacheRepository );
	}

	public GiKbJpaGelInstructionRepository getGelInstructionRepository() {
		if ( gelInstructionRepository == null ) {
			// Dynamically resolve the repository by interface type
			throw new CFNotImplementedYetException( getClass(), "getGelInstructionRepository",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( gelInstructionRepository );
	}

	public GiKbJpaGelIteratorRepository getGelIteratorRepository() {
		if ( gelIteratorRepository == null ) {
			// Dynamically resolve the repository by interface type
			throw new CFNotImplementedYetException( getClass(), "getGelIteratorRepository",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( gelIteratorRepository );
	}

	public GiKbJpaGelSpreadRepository getGelSpreadRepository() {
		if ( gelSpreadRepository == null ) {
			// Dynamically resolve the repository by interface type
			throw new CFNotImplementedYetException( getClass(), "getGelSpreadRepository",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( gelSpreadRepository );
	}

	public GiKbJpaGelPopRepository getGelPopRepository() {
		if ( gelPopRepository == null ) {
			// Dynamically resolve the repository by interface type
			throw new CFNotImplementedYetException( getClass(), "getGelPopRepository",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( gelPopRepository );
	}

	public GiKbJpaGelPrefixLineRepository getGelPrefixLineRepository() {
		if ( gelPrefixLineRepository == null ) {
			// Dynamically resolve the repository by interface type
			throw new CFNotImplementedYetException( getClass(), "getGelPrefixLineRepository",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( gelPrefixLineRepository );
	}

	public GiKbJpaGelReferenceRepository getGelReferenceRepository() {
		if ( gelReferenceRepository == null ) {
			// Dynamically resolve the repository by interface type
			throw new CFNotImplementedYetException( getClass(), "getGelReferenceRepository",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( gelReferenceRepository );
	}

	public GiKbJpaGelCallRepository getGelCallRepository() {
		if ( gelCallRepository == null ) {
			// Dynamically resolve the repository by interface type
			throw new CFNotImplementedYetException( getClass(), "getGelCallRepository",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( gelCallRepository );
	}

	public GiKbJpaGelSequenceRepository getGelSequenceRepository() {
		if ( gelSequenceRepository == null ) {
			// Dynamically resolve the repository by interface type
			throw new CFNotImplementedYetException( getClass(), "getGelSequenceRepository",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( gelSequenceRepository );
	}

	public GiKbJpaGelSwitchRepository getGelSwitchRepository() {
		if ( gelSwitchRepository == null ) {
			// Dynamically resolve the repository by interface type
			throw new CFNotImplementedYetException( getClass(), "getGelSwitchRepository",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( gelSwitchRepository );
	}

	public GiKbJpaGelSwitchLimbRepository getGelSwitchLimbRepository() {
		if ( gelSwitchLimbRepository == null ) {
			// Dynamically resolve the repository by interface type
			throw new CFNotImplementedYetException( getClass(), "getGelSwitchLimbRepository",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( gelSwitchLimbRepository );
	}

	public GiKbJpaGenItemRepository getGenItemRepository() {
		if ( genItemRepository == null ) {
			// Dynamically resolve the repository by interface type
			throw new CFNotImplementedYetException( getClass(), "getGenItemRepository",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( genItemRepository );
	}

	public GiKbJpaGenIteratorRepository getGenIteratorRepository() {
		if ( genIteratorRepository == null ) {
			// Dynamically resolve the repository by interface type
			throw new CFNotImplementedYetException( getClass(), "getGenIteratorRepository",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( genIteratorRepository );
	}

	public GiKbJpaGenReferenceRepository getGenReferenceRepository() {
		if ( genReferenceRepository == null ) {
			// Dynamically resolve the repository by interface type
			throw new CFNotImplementedYetException( getClass(), "getGenReferenceRepository",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( genReferenceRepository );
	}

	public GiKbJpaGenRuleRepository getGenRuleRepository() {
		if ( genRuleRepository == null ) {
			// Dynamically resolve the repository by interface type
			throw new CFNotImplementedYetException( getClass(), "getGenRuleRepository",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( genRuleRepository );
	}

	public GiKbJpaGenTruncRepository getGenTruncRepository() {
		if ( genTruncRepository == null ) {
			// Dynamically resolve the repository by interface type
			throw new CFNotImplementedYetException( getClass(), "getGenTruncRepository",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( genTruncRepository );
	}

	public GiKbJpaRuleCartRepository getRuleCartRepository() {
		if ( ruleCartRepository == null ) {
			// Dynamically resolve the repository by interface type
			throw new CFNotImplementedYetException( getClass(), "getRuleCartRepository",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( ruleCartRepository );
	}

	public GiKbJpaRuleTypeRepository getRuleTypeRepository() {
		if ( ruleTypeRepository == null ) {
			// Dynamically resolve the repository by interface type
			throw new CFNotImplementedYetException( getClass(), "getRuleTypeRepository",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( ruleTypeRepository );
	}

	public GiKbJpaToolRepository getToolRepository() {
		if ( toolRepository == null ) {
			// Dynamically resolve the repository by interface type
			throw new CFNotImplementedYetException( getClass(), "getToolRepository",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( toolRepository );
	}

	public GiKbJpaToolSetRepository getToolSetRepository() {
		if ( toolSetRepository == null ) {
			// Dynamically resolve the repository by interface type
			throw new CFNotImplementedYetException( getClass(), "getToolSetRepository",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( toolSetRepository );
	}

	public GiKbJpaGelBoilerplateRepository getGelBoilerplateRepository() {
		if ( gelBoilerplateRepository == null ) {
			// Dynamically resolve the repository by interface type
			throw new CFNotImplementedYetException( getClass(), "getGelBoilerplateRepository",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( gelBoilerplateRepository );
	}

	public GiKbJpaGelErrorRepository getGelErrorRepository() {
		if ( gelErrorRepository == null ) {
			// Dynamically resolve the repository by interface type
			throw new CFNotImplementedYetException( getClass(), "getGelErrorRepository",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( gelErrorRepository );
	}

	public GiKbJpaGelBuiltinRepository getGelBuiltinRepository() {
		if ( gelBuiltinRepository == null ) {
			// Dynamically resolve the repository by interface type
			throw new CFNotImplementedYetException( getClass(), "getGelBuiltinRepository",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( gelBuiltinRepository );
	}

	public GiKbJpaGelConstrainRepository getGelConstrainRepository() {
		if ( gelConstrainRepository == null ) {
			// Dynamically resolve the repository by interface type
			throw new CFNotImplementedYetException( getClass(), "getGelConstrainRepository",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( gelConstrainRepository );
	}

	public GiKbJpaGelCounterRepository getGelCounterRepository() {
		if ( gelCounterRepository == null ) {
			// Dynamically resolve the repository by interface type
			throw new CFNotImplementedYetException( getClass(), "getGelCounterRepository",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( gelCounterRepository );
	}

	public GiKbJpaGelExecutableRepository getGelExecutableRepository() {
		if ( gelExecutableRepository == null ) {
			// Dynamically resolve the repository by interface type
			throw new CFNotImplementedYetException( getClass(), "getGelExecutableRepository",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( gelExecutableRepository );
	}

	public GiKbJpaGelExpansionRepository getGelExpansionRepository() {
		if ( gelExpansionRepository == null ) {
			// Dynamically resolve the repository by interface type
			throw new CFNotImplementedYetException( getClass(), "getGelExpansionRepository",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( gelExpansionRepository );
	}

	public GiKbJpaGelModifierRepository getGelModifierRepository() {
		if ( gelModifierRepository == null ) {
			// Dynamically resolve the repository by interface type
			throw new CFNotImplementedYetException( getClass(), "getGelModifierRepository",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( gelModifierRepository );
	}

	public GiKbJpaGenBindRepository getGenBindRepository() {
		if ( genBindRepository == null ) {
			// Dynamically resolve the repository by interface type
			throw new CFNotImplementedYetException( getClass(), "getGenBindRepository",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( genBindRepository );
	}

	public GiKbJpaGenFileRepository getGenFileRepository() {
		if ( genFileRepository == null ) {
			// Dynamically resolve the repository by interface type
			throw new CFNotImplementedYetException( getClass(), "getGenFileRepository",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( genFileRepository );
	}

	public GiKbJpaClusterService getClusterService() {
		if ( clusterService == null ) {
			// Dynamically resolve the repository by qualifier name
			throw new CFNotImplementedYetException( getClass(), "getClusterService",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( clusterService );
	}

	public GiKbJpaHostNodeService getHostNodeService() {
		if ( hostNodeService == null ) {
			// Dynamically resolve the repository by qualifier name
			throw new CFNotImplementedYetException( getClass(), "getHostNodeService",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( hostNodeService );
	}

	public GiKbJpaSecAppService getSecAppService() {
		if ( secAppService == null ) {
			// Dynamically resolve the repository by qualifier name
			throw new CFNotImplementedYetException( getClass(), "getSecAppService",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( secAppService );
	}

	public GiKbJpaSecDeviceService getSecDeviceService() {
		if ( secDeviceService == null ) {
			// Dynamically resolve the repository by qualifier name
			throw new CFNotImplementedYetException( getClass(), "getSecDeviceService",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( secDeviceService );
	}

	public GiKbJpaSecFormService getSecFormService() {
		if ( secFormService == null ) {
			// Dynamically resolve the repository by qualifier name
			throw new CFNotImplementedYetException( getClass(), "getSecFormService",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( secFormService );
	}

	public GiKbJpaSecGroupService getSecGroupService() {
		if ( secGroupService == null ) {
			// Dynamically resolve the repository by qualifier name
			throw new CFNotImplementedYetException( getClass(), "getSecGroupService",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( secGroupService );
	}

	public GiKbJpaSecGroupFormService getSecGroupFormService() {
		if ( secGroupFormService == null ) {
			// Dynamically resolve the repository by qualifier name
			throw new CFNotImplementedYetException( getClass(), "getSecGroupFormService",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( secGroupFormService );
	}

	public GiKbJpaSecGrpIncService getSecGrpIncService() {
		if ( secGrpIncService == null ) {
			// Dynamically resolve the repository by qualifier name
			throw new CFNotImplementedYetException( getClass(), "getSecGrpIncService",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( secGrpIncService );
	}

	public GiKbJpaSecGrpMembService getSecGrpMembService() {
		if ( secGrpMembService == null ) {
			// Dynamically resolve the repository by qualifier name
			throw new CFNotImplementedYetException( getClass(), "getSecGrpMembService",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( secGrpMembService );
	}

	public GiKbJpaSecSessionService getSecSessionService() {
		if ( secSessionService == null ) {
			// Dynamically resolve the repository by qualifier name
			throw new CFNotImplementedYetException( getClass(), "getSecSessionService",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( secSessionService );
	}

	public GiKbJpaSecUserService getSecUserService() {
		if ( secUserService == null ) {
			// Dynamically resolve the repository by qualifier name
			throw new CFNotImplementedYetException( getClass(), "getSecUserService",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( secUserService );
	}

	public GiKbJpaSysClusterService getSysClusterService() {
		if ( sysClusterService == null ) {
			// Dynamically resolve the repository by qualifier name
			throw new CFNotImplementedYetException( getClass(), "getSysClusterService",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( sysClusterService );
	}

	public GiKbJpaTenantService getTenantService() {
		if ( tenantService == null ) {
			// Dynamically resolve the repository by qualifier name
			throw new CFNotImplementedYetException( getClass(), "getTenantService",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( tenantService );
	}

	public GiKbJpaTSecGroupService getTSecGroupService() {
		if ( tSecGroupService == null ) {
			// Dynamically resolve the repository by qualifier name
			throw new CFNotImplementedYetException( getClass(), "getTSecGroupService",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( tSecGroupService );
	}

	public GiKbJpaTSecGrpIncService getTSecGrpIncService() {
		if ( tSecGrpIncService == null ) {
			// Dynamically resolve the repository by qualifier name
			throw new CFNotImplementedYetException( getClass(), "getTSecGrpIncService",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( tSecGrpIncService );
	}

	public GiKbJpaTSecGrpMembService getTSecGrpMembService() {
		if ( tSecGrpMembService == null ) {
			// Dynamically resolve the repository by qualifier name
			throw new CFNotImplementedYetException( getClass(), "getTSecGrpMembService",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( tSecGrpMembService );
	}

	public GiKbJpaDefClassService getDefClassService() {
		if ( defClassService == null ) {
			// Dynamically resolve the repository by qualifier name
			throw new CFNotImplementedYetException( getClass(), "getDefClassService",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( defClassService );
	}

	public GiKbJpaGelCacheService getGelCacheService() {
		if ( gelCacheService == null ) {
			// Dynamically resolve the repository by qualifier name
			throw new CFNotImplementedYetException( getClass(), "getGelCacheService",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( gelCacheService );
	}

	public GiKbJpaGelInstructionService getGelInstructionService() {
		if ( gelInstructionService == null ) {
			// Dynamically resolve the repository by qualifier name
			throw new CFNotImplementedYetException( getClass(), "getGelInstructionService",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( gelInstructionService );
	}

	public GiKbJpaGelIteratorService getGelIteratorService() {
		if ( gelIteratorService == null ) {
			// Dynamically resolve the repository by qualifier name
			throw new CFNotImplementedYetException( getClass(), "getGelIteratorService",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( gelIteratorService );
	}

	public GiKbJpaGelSpreadService getGelSpreadService() {
		if ( gelSpreadService == null ) {
			// Dynamically resolve the repository by qualifier name
			throw new CFNotImplementedYetException( getClass(), "getGelSpreadService",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( gelSpreadService );
	}

	public GiKbJpaGelPopService getGelPopService() {
		if ( gelPopService == null ) {
			// Dynamically resolve the repository by qualifier name
			throw new CFNotImplementedYetException( getClass(), "getGelPopService",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( gelPopService );
	}

	public GiKbJpaGelPrefixLineService getGelPrefixLineService() {
		if ( gelPrefixLineService == null ) {
			// Dynamically resolve the repository by qualifier name
			throw new CFNotImplementedYetException( getClass(), "getGelPrefixLineService",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( gelPrefixLineService );
	}

	public GiKbJpaGelReferenceService getGelReferenceService() {
		if ( gelReferenceService == null ) {
			// Dynamically resolve the repository by qualifier name
			throw new CFNotImplementedYetException( getClass(), "getGelReferenceService",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( gelReferenceService );
	}

	public GiKbJpaGelCallService getGelCallService() {
		if ( gelCallService == null ) {
			// Dynamically resolve the repository by qualifier name
			throw new CFNotImplementedYetException( getClass(), "getGelCallService",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( gelCallService );
	}

	public GiKbJpaGelSequenceService getGelSequenceService() {
		if ( gelSequenceService == null ) {
			// Dynamically resolve the repository by qualifier name
			throw new CFNotImplementedYetException( getClass(), "getGelSequenceService",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( gelSequenceService );
	}

	public GiKbJpaGelSwitchService getGelSwitchService() {
		if ( gelSwitchService == null ) {
			// Dynamically resolve the repository by qualifier name
			throw new CFNotImplementedYetException( getClass(), "getGelSwitchService",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( gelSwitchService );
	}

	public GiKbJpaGelSwitchLimbService getGelSwitchLimbService() {
		if ( gelSwitchLimbService == null ) {
			// Dynamically resolve the repository by qualifier name
			throw new CFNotImplementedYetException( getClass(), "getGelSwitchLimbService",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( gelSwitchLimbService );
	}

	public GiKbJpaGenItemService getGenItemService() {
		if ( genItemService == null ) {
			// Dynamically resolve the repository by qualifier name
			throw new CFNotImplementedYetException( getClass(), "getGenItemService",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( genItemService );
	}

	public GiKbJpaGenIteratorService getGenIteratorService() {
		if ( genIteratorService == null ) {
			// Dynamically resolve the repository by qualifier name
			throw new CFNotImplementedYetException( getClass(), "getGenIteratorService",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( genIteratorService );
	}

	public GiKbJpaGenReferenceService getGenReferenceService() {
		if ( genReferenceService == null ) {
			// Dynamically resolve the repository by qualifier name
			throw new CFNotImplementedYetException( getClass(), "getGenReferenceService",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( genReferenceService );
	}

	public GiKbJpaGenRuleService getGenRuleService() {
		if ( genRuleService == null ) {
			// Dynamically resolve the repository by qualifier name
			throw new CFNotImplementedYetException( getClass(), "getGenRuleService",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( genRuleService );
	}

	public GiKbJpaGenTruncService getGenTruncService() {
		if ( genTruncService == null ) {
			// Dynamically resolve the repository by qualifier name
			throw new CFNotImplementedYetException( getClass(), "getGenTruncService",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( genTruncService );
	}

	public GiKbJpaRuleCartService getRuleCartService() {
		if ( ruleCartService == null ) {
			// Dynamically resolve the repository by qualifier name
			throw new CFNotImplementedYetException( getClass(), "getRuleCartService",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( ruleCartService );
	}

	public GiKbJpaRuleTypeService getRuleTypeService() {
		if ( ruleTypeService == null ) {
			// Dynamically resolve the repository by qualifier name
			throw new CFNotImplementedYetException( getClass(), "getRuleTypeService",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( ruleTypeService );
	}

	public GiKbJpaToolService getToolService() {
		if ( toolService == null ) {
			// Dynamically resolve the repository by qualifier name
			throw new CFNotImplementedYetException( getClass(), "getToolService",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( toolService );
	}

	public GiKbJpaToolSetService getToolSetService() {
		if ( toolSetService == null ) {
			// Dynamically resolve the repository by qualifier name
			throw new CFNotImplementedYetException( getClass(), "getToolSetService",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( toolSetService );
	}

	public GiKbJpaGelBoilerplateService getGelBoilerplateService() {
		if ( gelBoilerplateService == null ) {
			// Dynamically resolve the repository by qualifier name
			throw new CFNotImplementedYetException( getClass(), "getGelBoilerplateService",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( gelBoilerplateService );
	}

	public GiKbJpaGelErrorService getGelErrorService() {
		if ( gelErrorService == null ) {
			// Dynamically resolve the repository by qualifier name
			throw new CFNotImplementedYetException( getClass(), "getGelErrorService",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( gelErrorService );
	}

	public GiKbJpaGelBuiltinService getGelBuiltinService() {
		if ( gelBuiltinService == null ) {
			// Dynamically resolve the repository by qualifier name
			throw new CFNotImplementedYetException( getClass(), "getGelBuiltinService",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( gelBuiltinService );
	}

	public GiKbJpaGelConstrainService getGelConstrainService() {
		if ( gelConstrainService == null ) {
			// Dynamically resolve the repository by qualifier name
			throw new CFNotImplementedYetException( getClass(), "getGelConstrainService",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( gelConstrainService );
	}

	public GiKbJpaGelCounterService getGelCounterService() {
		if ( gelCounterService == null ) {
			// Dynamically resolve the repository by qualifier name
			throw new CFNotImplementedYetException( getClass(), "getGelCounterService",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( gelCounterService );
	}

	public GiKbJpaGelExecutableService getGelExecutableService() {
		if ( gelExecutableService == null ) {
			// Dynamically resolve the repository by qualifier name
			throw new CFNotImplementedYetException( getClass(), "getGelExecutableService",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( gelExecutableService );
	}

	public GiKbJpaGelExpansionService getGelExpansionService() {
		if ( gelExpansionService == null ) {
			// Dynamically resolve the repository by qualifier name
			throw new CFNotImplementedYetException( getClass(), "getGelExpansionService",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( gelExpansionService );
	}

	public GiKbJpaGelModifierService getGelModifierService() {
		if ( gelModifierService == null ) {
			// Dynamically resolve the repository by qualifier name
			throw new CFNotImplementedYetException( getClass(), "getGelModifierService",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( gelModifierService );
	}

	public GiKbJpaGenBindService getGenBindService() {
		if ( genBindService == null ) {
			// Dynamically resolve the repository by qualifier name
			throw new CFNotImplementedYetException( getClass(), "getGenBindService",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( genBindService );
	}

	public GiKbJpaGenFileService getGenFileService() {
		if ( genFileService == null ) {
			// Dynamically resolve the repository by qualifier name
			throw new CFNotImplementedYetException( getClass(), "getGenFileService",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either",
				"ERROR - do not know how to dynamically resolve Spring beans from POJO code yet and AspectJ did not resolve it either" );
		}
		return( genFileService );
	}
}
