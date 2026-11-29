// Description: Java 25 JPA implementation of a GiKb factory service.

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
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import server.markhome.giai.v1_1.gikb.gikb.*;

/**
 *	JPA Factory Services for schema GiKb as specified by IGiKbFactory.
 */
@Service("gikb11JpaFactoryService")
public class GiKbJpaFactoryService
	implements IGiKbFactory
{

	@Autowired
	@Qualifier("gikb11JpaClusterFactoryService")
	protected GiKbJpaClusterFactoryService clusterFactoryService;

	@Autowired
	@Qualifier("gikb11JpaHostNodeFactoryService")
	protected GiKbJpaHostNodeFactoryService hostnodeFactoryService;

	@Autowired
	@Qualifier("gikb11JpaSecAppFactoryService")
	protected GiKbJpaSecAppFactoryService secappFactoryService;

	@Autowired
	@Qualifier("gikb11JpaSecDeviceFactoryService")
	protected GiKbJpaSecDeviceFactoryService secdeviceFactoryService;

	@Autowired
	@Qualifier("gikb11JpaSecFormFactoryService")
	protected GiKbJpaSecFormFactoryService secformFactoryService;

	@Autowired
	@Qualifier("gikb11JpaSecGroupFactoryService")
	protected GiKbJpaSecGroupFactoryService secgroupFactoryService;

	@Autowired
	@Qualifier("gikb11JpaSecGroupFormFactoryService")
	protected GiKbJpaSecGroupFormFactoryService secgroupformFactoryService;

	@Autowired
	@Qualifier("gikb11JpaSecGrpIncFactoryService")
	protected GiKbJpaSecGrpIncFactoryService secgrpincFactoryService;

	@Autowired
	@Qualifier("gikb11JpaSecGrpMembFactoryService")
	protected GiKbJpaSecGrpMembFactoryService secgrpmembFactoryService;

	@Autowired
	@Qualifier("gikb11JpaSecSessionFactoryService")
	protected GiKbJpaSecSessionFactoryService secsessionFactoryService;

	@Autowired
	@Qualifier("gikb11JpaSecUserFactoryService")
	protected GiKbJpaSecUserFactoryService secuserFactoryService;

	@Autowired
	@Qualifier("gikb11JpaSysClusterFactoryService")
	protected GiKbJpaSysClusterFactoryService sysclusterFactoryService;

	@Autowired
	@Qualifier("gikb11JpaTenantFactoryService")
	protected GiKbJpaTenantFactoryService tenantFactoryService;

	@Autowired
	@Qualifier("gikb11JpaTSecGroupFactoryService")
	protected GiKbJpaTSecGroupFactoryService tsecgroupFactoryService;

	@Autowired
	@Qualifier("gikb11JpaTSecGrpIncFactoryService")
	protected GiKbJpaTSecGrpIncFactoryService tsecgrpincFactoryService;

	@Autowired
	@Qualifier("gikb11JpaTSecGrpMembFactoryService")
	protected GiKbJpaTSecGrpMembFactoryService tsecgrpmembFactoryService;

	@Autowired
	@Qualifier("gikb11JpaDefClassFactoryService")
	protected GiKbJpaDefClassFactoryService defclassFactoryService;

	@Autowired
	@Qualifier("gikb11JpaGelCacheFactoryService")
	protected GiKbJpaGelCacheFactoryService gelcacheFactoryService;

	@Autowired
	@Qualifier("gikb11JpaGelInstructionFactoryService")
	protected GiKbJpaGelInstructionFactoryService gelinstructionFactoryService;

	@Autowired
	@Qualifier("gikb11JpaGelIteratorFactoryService")
	protected GiKbJpaGelIteratorFactoryService geliteratorFactoryService;

	@Autowired
	@Qualifier("gikb11JpaGelSpreadFactoryService")
	protected GiKbJpaGelSpreadFactoryService gelspreadFactoryService;

	@Autowired
	@Qualifier("gikb11JpaGelPopFactoryService")
	protected GiKbJpaGelPopFactoryService gelpopFactoryService;

	@Autowired
	@Qualifier("gikb11JpaGelPrefixLineFactoryService")
	protected GiKbJpaGelPrefixLineFactoryService gelprefixlineFactoryService;

	@Autowired
	@Qualifier("gikb11JpaGelReferenceFactoryService")
	protected GiKbJpaGelReferenceFactoryService gelreferenceFactoryService;

	@Autowired
	@Qualifier("gikb11JpaGelCallFactoryService")
	protected GiKbJpaGelCallFactoryService gelcallFactoryService;

	@Autowired
	@Qualifier("gikb11JpaGelSequenceFactoryService")
	protected GiKbJpaGelSequenceFactoryService gelsequenceFactoryService;

	@Autowired
	@Qualifier("gikb11JpaGelSwitchFactoryService")
	protected GiKbJpaGelSwitchFactoryService gelswitchFactoryService;

	@Autowired
	@Qualifier("gikb11JpaGelSwitchLimbFactoryService")
	protected GiKbJpaGelSwitchLimbFactoryService gelswitchlimbFactoryService;

	@Autowired
	@Qualifier("gikb11JpaGenItemFactoryService")
	protected GiKbJpaGenItemFactoryService genitemFactoryService;

	@Autowired
	@Qualifier("gikb11JpaGenIteratorFactoryService")
	protected GiKbJpaGenIteratorFactoryService geniteratorFactoryService;

	@Autowired
	@Qualifier("gikb11JpaGenReferenceFactoryService")
	protected GiKbJpaGenReferenceFactoryService genreferenceFactoryService;

	@Autowired
	@Qualifier("gikb11JpaGenRuleFactoryService")
	protected GiKbJpaGenRuleFactoryService genruleFactoryService;

	@Autowired
	@Qualifier("gikb11JpaGenTruncFactoryService")
	protected GiKbJpaGenTruncFactoryService gentruncFactoryService;

	@Autowired
	@Qualifier("gikb11JpaRuleCartFactoryService")
	protected GiKbJpaRuleCartFactoryService rulecartFactoryService;

	@Autowired
	@Qualifier("gikb11JpaRuleTypeFactoryService")
	protected GiKbJpaRuleTypeFactoryService ruletypeFactoryService;

	@Autowired
	@Qualifier("gikb11JpaToolFactoryService")
	protected GiKbJpaToolFactoryService toolFactoryService;

	@Autowired
	@Qualifier("gikb11JpaToolSetFactoryService")
	protected GiKbJpaToolSetFactoryService toolsetFactoryService;

	@Autowired
	@Qualifier("gikb11JpaGelBoilerplateFactoryService")
	protected GiKbJpaGelBoilerplateFactoryService gelboilerplateFactoryService;

	@Autowired
	@Qualifier("gikb11JpaGelErrorFactoryService")
	protected GiKbJpaGelErrorFactoryService gelerrorFactoryService;

	@Autowired
	@Qualifier("gikb11JpaGelBuiltinFactoryService")
	protected GiKbJpaGelBuiltinFactoryService gelbuiltinFactoryService;

	@Autowired
	@Qualifier("gikb11JpaGelConstrainFactoryService")
	protected GiKbJpaGelConstrainFactoryService gelconstrainFactoryService;

	@Autowired
	@Qualifier("gikb11JpaGelCounterFactoryService")
	protected GiKbJpaGelCounterFactoryService gelcounterFactoryService;

	@Autowired
	@Qualifier("gikb11JpaGelExecutableFactoryService")
	protected GiKbJpaGelExecutableFactoryService gelexecutableFactoryService;

	@Autowired
	@Qualifier("gikb11JpaGelExpansionFactoryService")
	protected GiKbJpaGelExpansionFactoryService gelexpansionFactoryService;

	@Autowired
	@Qualifier("gikb11JpaGelModifierFactoryService")
	protected GiKbJpaGelModifierFactoryService gelmodifierFactoryService;

	@Autowired
	@Qualifier("gikb11JpaGenBindFactoryService")
	protected GiKbJpaGenBindFactoryService genbindFactoryService;

	@Autowired
	@Qualifier("gikb11JpaGenFileFactoryService")
	protected GiKbJpaGenFileFactoryService genfileFactoryService;


	public GiKbJpaFactoryService() { }

	@Override
	public IGiKbClusterFactory getFactoryCluster() {
		return(clusterFactoryService);
	}

	public GiKbJpaClusterFactoryService getClusterFactoryService() {
		return(clusterFactoryService);
	}

	@Override
	public IGiKbHostNodeFactory getFactoryHostNode() {
		return(hostnodeFactoryService);
	}

	public GiKbJpaHostNodeFactoryService getHostNodeFactoryService() {
		return(hostnodeFactoryService);
	}

	@Override
	public IGiKbSecAppFactory getFactorySecApp() {
		return(secappFactoryService);
	}

	public GiKbJpaSecAppFactoryService getSecAppFactoryService() {
		return(secappFactoryService);
	}

	@Override
	public IGiKbSecDeviceFactory getFactorySecDevice() {
		return(secdeviceFactoryService);
	}

	public GiKbJpaSecDeviceFactoryService getSecDeviceFactoryService() {
		return(secdeviceFactoryService);
	}

	@Override
	public IGiKbSecFormFactory getFactorySecForm() {
		return(secformFactoryService);
	}

	public GiKbJpaSecFormFactoryService getSecFormFactoryService() {
		return(secformFactoryService);
	}

	@Override
	public IGiKbSecGroupFactory getFactorySecGroup() {
		return(secgroupFactoryService);
	}

	public GiKbJpaSecGroupFactoryService getSecGroupFactoryService() {
		return(secgroupFactoryService);
	}

	@Override
	public IGiKbSecGroupFormFactory getFactorySecGroupForm() {
		return(secgroupformFactoryService);
	}

	public GiKbJpaSecGroupFormFactoryService getSecGroupFormFactoryService() {
		return(secgroupformFactoryService);
	}

	@Override
	public IGiKbSecGrpIncFactory getFactorySecGrpInc() {
		return(secgrpincFactoryService);
	}

	public GiKbJpaSecGrpIncFactoryService getSecGrpIncFactoryService() {
		return(secgrpincFactoryService);
	}

	@Override
	public IGiKbSecGrpMembFactory getFactorySecGrpMemb() {
		return(secgrpmembFactoryService);
	}

	public GiKbJpaSecGrpMembFactoryService getSecGrpMembFactoryService() {
		return(secgrpmembFactoryService);
	}

	@Override
	public IGiKbSecSessionFactory getFactorySecSession() {
		return(secsessionFactoryService);
	}

	public GiKbJpaSecSessionFactoryService getSecSessionFactoryService() {
		return(secsessionFactoryService);
	}

	@Override
	public IGiKbSecUserFactory getFactorySecUser() {
		return(secuserFactoryService);
	}

	public GiKbJpaSecUserFactoryService getSecUserFactoryService() {
		return(secuserFactoryService);
	}

	@Override
	public IGiKbSysClusterFactory getFactorySysCluster() {
		return(sysclusterFactoryService);
	}

	public GiKbJpaSysClusterFactoryService getSysClusterFactoryService() {
		return(sysclusterFactoryService);
	}

	@Override
	public IGiKbTenantFactory getFactoryTenant() {
		return(tenantFactoryService);
	}

	public GiKbJpaTenantFactoryService getTenantFactoryService() {
		return(tenantFactoryService);
	}

	@Override
	public IGiKbTSecGroupFactory getFactoryTSecGroup() {
		return(tsecgroupFactoryService);
	}

	public GiKbJpaTSecGroupFactoryService getTSecGroupFactoryService() {
		return(tsecgroupFactoryService);
	}

	@Override
	public IGiKbTSecGrpIncFactory getFactoryTSecGrpInc() {
		return(tsecgrpincFactoryService);
	}

	public GiKbJpaTSecGrpIncFactoryService getTSecGrpIncFactoryService() {
		return(tsecgrpincFactoryService);
	}

	@Override
	public IGiKbTSecGrpMembFactory getFactoryTSecGrpMemb() {
		return(tsecgrpmembFactoryService);
	}

	public GiKbJpaTSecGrpMembFactoryService getTSecGrpMembFactoryService() {
		return(tsecgrpmembFactoryService);
	}

	@Override
	public IGiKbDefClassFactory getFactoryDefClass() {
		return(defclassFactoryService);
	}

	public GiKbJpaDefClassFactoryService getDefClassFactoryService() {
		return(defclassFactoryService);
	}

	@Override
	public IGiKbGelCacheFactory getFactoryGelCache() {
		return(gelcacheFactoryService);
	}

	public GiKbJpaGelCacheFactoryService getGelCacheFactoryService() {
		return(gelcacheFactoryService);
	}

	@Override
	public IGiKbGelInstructionFactory getFactoryGelInstruction() {
		return(gelinstructionFactoryService);
	}

	public GiKbJpaGelInstructionFactoryService getGelInstructionFactoryService() {
		return(gelinstructionFactoryService);
	}

	@Override
	public IGiKbGelIteratorFactory getFactoryGelIterator() {
		return(geliteratorFactoryService);
	}

	public GiKbJpaGelIteratorFactoryService getGelIteratorFactoryService() {
		return(geliteratorFactoryService);
	}

	@Override
	public IGiKbGelSpreadFactory getFactoryGelSpread() {
		return(gelspreadFactoryService);
	}

	public GiKbJpaGelSpreadFactoryService getGelSpreadFactoryService() {
		return(gelspreadFactoryService);
	}

	@Override
	public IGiKbGelPopFactory getFactoryGelPop() {
		return(gelpopFactoryService);
	}

	public GiKbJpaGelPopFactoryService getGelPopFactoryService() {
		return(gelpopFactoryService);
	}

	@Override
	public IGiKbGelPrefixLineFactory getFactoryGelPrefixLine() {
		return(gelprefixlineFactoryService);
	}

	public GiKbJpaGelPrefixLineFactoryService getGelPrefixLineFactoryService() {
		return(gelprefixlineFactoryService);
	}

	@Override
	public IGiKbGelReferenceFactory getFactoryGelReference() {
		return(gelreferenceFactoryService);
	}

	public GiKbJpaGelReferenceFactoryService getGelReferenceFactoryService() {
		return(gelreferenceFactoryService);
	}

	@Override
	public IGiKbGelCallFactory getFactoryGelCall() {
		return(gelcallFactoryService);
	}

	public GiKbJpaGelCallFactoryService getGelCallFactoryService() {
		return(gelcallFactoryService);
	}

	@Override
	public IGiKbGelSequenceFactory getFactoryGelSequence() {
		return(gelsequenceFactoryService);
	}

	public GiKbJpaGelSequenceFactoryService getGelSequenceFactoryService() {
		return(gelsequenceFactoryService);
	}

	@Override
	public IGiKbGelSwitchFactory getFactoryGelSwitch() {
		return(gelswitchFactoryService);
	}

	public GiKbJpaGelSwitchFactoryService getGelSwitchFactoryService() {
		return(gelswitchFactoryService);
	}

	@Override
	public IGiKbGelSwitchLimbFactory getFactoryGelSwitchLimb() {
		return(gelswitchlimbFactoryService);
	}

	public GiKbJpaGelSwitchLimbFactoryService getGelSwitchLimbFactoryService() {
		return(gelswitchlimbFactoryService);
	}

	@Override
	public IGiKbGenItemFactory getFactoryGenItem() {
		return(genitemFactoryService);
	}

	public GiKbJpaGenItemFactoryService getGenItemFactoryService() {
		return(genitemFactoryService);
	}

	@Override
	public IGiKbGenIteratorFactory getFactoryGenIterator() {
		return(geniteratorFactoryService);
	}

	public GiKbJpaGenIteratorFactoryService getGenIteratorFactoryService() {
		return(geniteratorFactoryService);
	}

	@Override
	public IGiKbGenReferenceFactory getFactoryGenReference() {
		return(genreferenceFactoryService);
	}

	public GiKbJpaGenReferenceFactoryService getGenReferenceFactoryService() {
		return(genreferenceFactoryService);
	}

	@Override
	public IGiKbGenRuleFactory getFactoryGenRule() {
		return(genruleFactoryService);
	}

	public GiKbJpaGenRuleFactoryService getGenRuleFactoryService() {
		return(genruleFactoryService);
	}

	@Override
	public IGiKbGenTruncFactory getFactoryGenTrunc() {
		return(gentruncFactoryService);
	}

	public GiKbJpaGenTruncFactoryService getGenTruncFactoryService() {
		return(gentruncFactoryService);
	}

	@Override
	public IGiKbRuleCartFactory getFactoryRuleCart() {
		return(rulecartFactoryService);
	}

	public GiKbJpaRuleCartFactoryService getRuleCartFactoryService() {
		return(rulecartFactoryService);
	}

	@Override
	public IGiKbRuleTypeFactory getFactoryRuleType() {
		return(ruletypeFactoryService);
	}

	public GiKbJpaRuleTypeFactoryService getRuleTypeFactoryService() {
		return(ruletypeFactoryService);
	}

	@Override
	public IGiKbToolFactory getFactoryTool() {
		return(toolFactoryService);
	}

	public GiKbJpaToolFactoryService getToolFactoryService() {
		return(toolFactoryService);
	}

	@Override
	public IGiKbToolSetFactory getFactoryToolSet() {
		return(toolsetFactoryService);
	}

	public GiKbJpaToolSetFactoryService getToolSetFactoryService() {
		return(toolsetFactoryService);
	}

	@Override
	public IGiKbGelBoilerplateFactory getFactoryGelBoilerplate() {
		return(gelboilerplateFactoryService);
	}

	public GiKbJpaGelBoilerplateFactoryService getGelBoilerplateFactoryService() {
		return(gelboilerplateFactoryService);
	}

	@Override
	public IGiKbGelErrorFactory getFactoryGelError() {
		return(gelerrorFactoryService);
	}

	public GiKbJpaGelErrorFactoryService getGelErrorFactoryService() {
		return(gelerrorFactoryService);
	}

	@Override
	public IGiKbGelBuiltinFactory getFactoryGelBuiltin() {
		return(gelbuiltinFactoryService);
	}

	public GiKbJpaGelBuiltinFactoryService getGelBuiltinFactoryService() {
		return(gelbuiltinFactoryService);
	}

	@Override
	public IGiKbGelConstrainFactory getFactoryGelConstrain() {
		return(gelconstrainFactoryService);
	}

	public GiKbJpaGelConstrainFactoryService getGelConstrainFactoryService() {
		return(gelconstrainFactoryService);
	}

	@Override
	public IGiKbGelCounterFactory getFactoryGelCounter() {
		return(gelcounterFactoryService);
	}

	public GiKbJpaGelCounterFactoryService getGelCounterFactoryService() {
		return(gelcounterFactoryService);
	}

	@Override
	public IGiKbGelExecutableFactory getFactoryGelExecutable() {
		return(gelexecutableFactoryService);
	}

	public GiKbJpaGelExecutableFactoryService getGelExecutableFactoryService() {
		return(gelexecutableFactoryService);
	}

	@Override
	public IGiKbGelExpansionFactory getFactoryGelExpansion() {
		return(gelexpansionFactoryService);
	}

	public GiKbJpaGelExpansionFactoryService getGelExpansionFactoryService() {
		return(gelexpansionFactoryService);
	}

	@Override
	public IGiKbGelModifierFactory getFactoryGelModifier() {
		return(gelmodifierFactoryService);
	}

	public GiKbJpaGelModifierFactoryService getGelModifierFactoryService() {
		return(gelmodifierFactoryService);
	}

	@Override
	public IGiKbGenBindFactory getFactoryGenBind() {
		return(genbindFactoryService);
	}

	public GiKbJpaGenBindFactoryService getGenBindFactoryService() {
		return(genbindFactoryService);
	}

	@Override
	public IGiKbGenFileFactory getFactoryGenFile() {
		return(genfileFactoryService);
	}

	public GiKbJpaGenFileFactoryService getGenFileFactoryService() {
		return(genfileFactoryService);
	}

}
