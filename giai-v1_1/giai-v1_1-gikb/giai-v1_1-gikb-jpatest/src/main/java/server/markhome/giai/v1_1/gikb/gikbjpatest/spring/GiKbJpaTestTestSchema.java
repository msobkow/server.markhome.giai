
// Description: Spring JPA tests for GiKb for the JpaTest program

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

package server.markhome.giai.v1_1.gikb.gikbjpatest.spring;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;

import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;

import server.markhome.giai.v1_1.gikb.gikbpub.*;
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;
import server.markhome.giai.v1_1.gikb.gikb.*;
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;
import server.markhome.giai.v1_1.gikb.gikb.jpa.*;

@Service("JpaTestGiKb")
public class GiKbJpaTestTestSchema {
    
    @Autowired
    @Qualifier("gikb11EntityManagerFactory")
    private LocalContainerEntityManagerFactoryBean giKb11EntityManagerFactory;
	@Autowired
	private GiKbJpaClusterService giKbClusterService;

	@Autowired
	private GiKbJpaHostNodeService giKbHostNodeService;

	@Autowired
	private GiKbJpaSecAppService giKbSecAppService;

	@Autowired
	private GiKbJpaSecDeviceService giKbSecDeviceService;

	@Autowired
	private GiKbJpaSecFormService giKbSecFormService;

	@Autowired
	private GiKbJpaSecGroupService giKbSecGroupService;

	@Autowired
	private GiKbJpaSecGroupFormService giKbSecGroupFormService;

	@Autowired
	private GiKbJpaSecGrpIncService giKbSecGrpIncService;

	@Autowired
	private GiKbJpaSecGrpMembService giKbSecGrpMembService;

	@Autowired
	private GiKbJpaSecSessionService giKbSecSessionService;

	@Autowired
	private GiKbJpaSecUserService giKbSecUserService;

	@Autowired
	private GiKbJpaSysClusterService giKbSysClusterService;

	@Autowired
	private GiKbJpaTenantService giKbTenantService;

	@Autowired
	private GiKbJpaTSecGroupService giKbTSecGroupService;

	@Autowired
	private GiKbJpaTSecGrpIncService giKbTSecGrpIncService;

	@Autowired
	private GiKbJpaTSecGrpMembService giKbTSecGrpMembService;

	@Autowired
	private GiKbJpaDefClassService giKbDefClassService;

	@Autowired
	private GiKbJpaGelCacheService giKbGelCacheService;

	@Autowired
	private GiKbJpaGelInstructionService giKbGelInstructionService;

	@Autowired
	private GiKbJpaGelIteratorService giKbGelIteratorService;

	@Autowired
	private GiKbJpaGelSpreadService giKbGelSpreadService;

	@Autowired
	private GiKbJpaGelPopService giKbGelPopService;

	@Autowired
	private GiKbJpaGelPrefixLineService giKbGelPrefixLineService;

	@Autowired
	private GiKbJpaGelReferenceService giKbGelReferenceService;

	@Autowired
	private GiKbJpaGelCallService giKbGelCallService;

	@Autowired
	private GiKbJpaGelSequenceService giKbGelSequenceService;

	@Autowired
	private GiKbJpaGelSwitchService giKbGelSwitchService;

	@Autowired
	private GiKbJpaGelSwitchLimbService giKbGelSwitchLimbService;

	@Autowired
	private GiKbJpaGenItemService giKbGenItemService;

	@Autowired
	private GiKbJpaGenIteratorService giKbGenIteratorService;

	@Autowired
	private GiKbJpaGenReferenceService giKbGenReferenceService;

	@Autowired
	private GiKbJpaGenRuleService giKbGenRuleService;

	@Autowired
	private GiKbJpaGenTruncService giKbGenTruncService;

	@Autowired
	private GiKbJpaRuleCartService giKbRuleCartService;

	@Autowired
	private GiKbJpaRuleTypeService giKbRuleTypeService;

	@Autowired
	private GiKbJpaToolService giKbToolService;

	@Autowired
	private GiKbJpaToolSetService giKbToolSetService;

	@Autowired
	private GiKbJpaGelBoilerplateService giKbGelBoilerplateService;

	@Autowired
	private GiKbJpaGelErrorService giKbGelErrorService;

	@Autowired
	private GiKbJpaGelBuiltinService giKbGelBuiltinService;

	@Autowired
	private GiKbJpaGelConstrainService giKbGelConstrainService;

	@Autowired
	private GiKbJpaGelCounterService giKbGelCounterService;

	@Autowired
	private GiKbJpaGelExecutableService giKbGelExecutableService;

	@Autowired
	private GiKbJpaGelExpansionService giKbGelExpansionService;

	@Autowired
	private GiKbJpaGelModifierService giKbGelModifierService;

	@Autowired
	private GiKbJpaGenBindService giKbGenBindService;

	@Autowired
	private GiKbJpaGenFileService giKbGenFileService;

    @Transactional(propagation = Propagation.REQUIRES_NEW, noRollbackFor = NoResultException.class, transactionManager = "gikb11TransactionManager")
    // @PersistenceContext(unitName = "GiKb11PU")
    public String performTests(EntityManager em) {
		StringBuffer messages = new StringBuffer("Starting GiKb tests...\n");
		List<?> clusterResults = giKbClusterService.findAll();
		if (clusterResults == null) {
			messages.append("Erroneously retrieved null for GiKbClusterService.findAll()\n");
		}
		else {
			messages.append("Retrieved " + clusterResults.size() + " entities from GiKb.Cluster\n");
		}

		List<?> hostNodeResults = giKbHostNodeService.findAll();
		if (hostNodeResults == null) {
			messages.append("Erroneously retrieved null for GiKbHostNodeService.findAll()\n");
		}
		else {
			messages.append("Retrieved " + hostNodeResults.size() + " entities from GiKb.HostNode\n");
		}

		List<?> secAppResults = giKbSecAppService.findAll();
		if (secAppResults == null) {
			messages.append("Erroneously retrieved null for GiKbSecAppService.findAll()\n");
		}
		else {
			messages.append("Retrieved " + secAppResults.size() + " entities from GiKb.SecApp\n");
		}

		List<?> secDeviceResults = giKbSecDeviceService.findAll();
		if (secDeviceResults == null) {
			messages.append("Erroneously retrieved null for GiKbSecDeviceService.findAll()\n");
		}
		else {
			messages.append("Retrieved " + secDeviceResults.size() + " entities from GiKb.SecDevice\n");
		}

		List<?> secFormResults = giKbSecFormService.findAll();
		if (secFormResults == null) {
			messages.append("Erroneously retrieved null for GiKbSecFormService.findAll()\n");
		}
		else {
			messages.append("Retrieved " + secFormResults.size() + " entities from GiKb.SecForm\n");
		}

		List<?> secGroupResults = giKbSecGroupService.findAll();
		if (secGroupResults == null) {
			messages.append("Erroneously retrieved null for GiKbSecGroupService.findAll()\n");
		}
		else {
			messages.append("Retrieved " + secGroupResults.size() + " entities from GiKb.SecGroup\n");
		}

		List<?> secGroupFormResults = giKbSecGroupFormService.findAll();
		if (secGroupFormResults == null) {
			messages.append("Erroneously retrieved null for GiKbSecGroupFormService.findAll()\n");
		}
		else {
			messages.append("Retrieved " + secGroupFormResults.size() + " entities from GiKb.SecGroupForm\n");
		}

		List<?> secGrpIncResults = giKbSecGrpIncService.findAll();
		if (secGrpIncResults == null) {
			messages.append("Erroneously retrieved null for GiKbSecGrpIncService.findAll()\n");
		}
		else {
			messages.append("Retrieved " + secGrpIncResults.size() + " entities from GiKb.SecGrpInc\n");
		}

		List<?> secGrpMembResults = giKbSecGrpMembService.findAll();
		if (secGrpMembResults == null) {
			messages.append("Erroneously retrieved null for GiKbSecGrpMembService.findAll()\n");
		}
		else {
			messages.append("Retrieved " + secGrpMembResults.size() + " entities from GiKb.SecGrpMemb\n");
		}

		List<?> secSessionResults = giKbSecSessionService.findAll();
		if (secSessionResults == null) {
			messages.append("Erroneously retrieved null for GiKbSecSessionService.findAll()\n");
		}
		else {
			messages.append("Retrieved " + secSessionResults.size() + " entities from GiKb.SecSession\n");
		}

		List<?> secUserResults = giKbSecUserService.findAll();
		if (secUserResults == null) {
			messages.append("Erroneously retrieved null for GiKbSecUserService.findAll()\n");
		}
		else {
			messages.append("Retrieved " + secUserResults.size() + " entities from GiKb.SecUser\n");
		}

		List<?> sysClusterResults = giKbSysClusterService.findAll();
		if (sysClusterResults == null) {
			messages.append("Erroneously retrieved null for GiKbSysClusterService.findAll()\n");
		}
		else {
			messages.append("Retrieved " + sysClusterResults.size() + " entities from GiKb.SysCluster\n");
		}

		List<?> tenantResults = giKbTenantService.findAll();
		if (tenantResults == null) {
			messages.append("Erroneously retrieved null for GiKbTenantService.findAll()\n");
		}
		else {
			messages.append("Retrieved " + tenantResults.size() + " entities from GiKb.Tenant\n");
		}

		List<?> tSecGroupResults = giKbTSecGroupService.findAll();
		if (tSecGroupResults == null) {
			messages.append("Erroneously retrieved null for GiKbTSecGroupService.findAll()\n");
		}
		else {
			messages.append("Retrieved " + tSecGroupResults.size() + " entities from GiKb.TSecGroup\n");
		}

		List<?> tSecGrpIncResults = giKbTSecGrpIncService.findAll();
		if (tSecGrpIncResults == null) {
			messages.append("Erroneously retrieved null for GiKbTSecGrpIncService.findAll()\n");
		}
		else {
			messages.append("Retrieved " + tSecGrpIncResults.size() + " entities from GiKb.TSecGrpInc\n");
		}

		List<?> tSecGrpMembResults = giKbTSecGrpMembService.findAll();
		if (tSecGrpMembResults == null) {
			messages.append("Erroneously retrieved null for GiKbTSecGrpMembService.findAll()\n");
		}
		else {
			messages.append("Retrieved " + tSecGrpMembResults.size() + " entities from GiKb.TSecGrpMemb\n");
		}

		List<?> defClassResults = giKbDefClassService.findAll();
		if (defClassResults == null) {
			messages.append("Erroneously retrieved null for GiKbDefClassService.findAll()\n");
		}
		else {
			messages.append("Retrieved " + defClassResults.size() + " entities from GiKb.DefClass\n");
		}

		List<?> gelCacheResults = giKbGelCacheService.findAll();
		if (gelCacheResults == null) {
			messages.append("Erroneously retrieved null for GiKbGelCacheService.findAll()\n");
		}
		else {
			messages.append("Retrieved " + gelCacheResults.size() + " entities from GiKb.GelCache\n");
		}

		List<?> gelInstructionResults = giKbGelInstructionService.findAll();
		if (gelInstructionResults == null) {
			messages.append("Erroneously retrieved null for GiKbGelInstructionService.findAll()\n");
		}
		else {
			messages.append("Retrieved " + gelInstructionResults.size() + " entities from GiKb.GelInstruction\n");
		}

		List<?> gelIteratorResults = giKbGelIteratorService.findAll();
		if (gelIteratorResults == null) {
			messages.append("Erroneously retrieved null for GiKbGelIteratorService.findAll()\n");
		}
		else {
			messages.append("Retrieved " + gelIteratorResults.size() + " entities from GiKb.GelIterator\n");
		}

		List<?> gelSpreadResults = giKbGelSpreadService.findAll();
		if (gelSpreadResults == null) {
			messages.append("Erroneously retrieved null for GiKbGelSpreadService.findAll()\n");
		}
		else {
			messages.append("Retrieved " + gelSpreadResults.size() + " entities from GiKb.GelSpread\n");
		}

		List<?> gelPopResults = giKbGelPopService.findAll();
		if (gelPopResults == null) {
			messages.append("Erroneously retrieved null for GiKbGelPopService.findAll()\n");
		}
		else {
			messages.append("Retrieved " + gelPopResults.size() + " entities from GiKb.GelPop\n");
		}

		List<?> gelPrefixLineResults = giKbGelPrefixLineService.findAll();
		if (gelPrefixLineResults == null) {
			messages.append("Erroneously retrieved null for GiKbGelPrefixLineService.findAll()\n");
		}
		else {
			messages.append("Retrieved " + gelPrefixLineResults.size() + " entities from GiKb.GelPrefixLine\n");
		}

		List<?> gelReferenceResults = giKbGelReferenceService.findAll();
		if (gelReferenceResults == null) {
			messages.append("Erroneously retrieved null for GiKbGelReferenceService.findAll()\n");
		}
		else {
			messages.append("Retrieved " + gelReferenceResults.size() + " entities from GiKb.GelReference\n");
		}

		List<?> gelCallResults = giKbGelCallService.findAll();
		if (gelCallResults == null) {
			messages.append("Erroneously retrieved null for GiKbGelCallService.findAll()\n");
		}
		else {
			messages.append("Retrieved " + gelCallResults.size() + " entities from GiKb.GelCall\n");
		}

		List<?> gelSequenceResults = giKbGelSequenceService.findAll();
		if (gelSequenceResults == null) {
			messages.append("Erroneously retrieved null for GiKbGelSequenceService.findAll()\n");
		}
		else {
			messages.append("Retrieved " + gelSequenceResults.size() + " entities from GiKb.GelSequence\n");
		}

		List<?> gelSwitchResults = giKbGelSwitchService.findAll();
		if (gelSwitchResults == null) {
			messages.append("Erroneously retrieved null for GiKbGelSwitchService.findAll()\n");
		}
		else {
			messages.append("Retrieved " + gelSwitchResults.size() + " entities from GiKb.GelSwitch\n");
		}

		List<?> gelSwitchLimbResults = giKbGelSwitchLimbService.findAll();
		if (gelSwitchLimbResults == null) {
			messages.append("Erroneously retrieved null for GiKbGelSwitchLimbService.findAll()\n");
		}
		else {
			messages.append("Retrieved " + gelSwitchLimbResults.size() + " entities from GiKb.GelSwitchLimb\n");
		}

		List<?> genItemResults = giKbGenItemService.findAll();
		if (genItemResults == null) {
			messages.append("Erroneously retrieved null for GiKbGenItemService.findAll()\n");
		}
		else {
			messages.append("Retrieved " + genItemResults.size() + " entities from GiKb.GenItem\n");
		}

		List<?> genIteratorResults = giKbGenIteratorService.findAll();
		if (genIteratorResults == null) {
			messages.append("Erroneously retrieved null for GiKbGenIteratorService.findAll()\n");
		}
		else {
			messages.append("Retrieved " + genIteratorResults.size() + " entities from GiKb.GenIterator\n");
		}

		List<?> genReferenceResults = giKbGenReferenceService.findAll();
		if (genReferenceResults == null) {
			messages.append("Erroneously retrieved null for GiKbGenReferenceService.findAll()\n");
		}
		else {
			messages.append("Retrieved " + genReferenceResults.size() + " entities from GiKb.GenReference\n");
		}

		List<?> genRuleResults = giKbGenRuleService.findAll();
		if (genRuleResults == null) {
			messages.append("Erroneously retrieved null for GiKbGenRuleService.findAll()\n");
		}
		else {
			messages.append("Retrieved " + genRuleResults.size() + " entities from GiKb.GenRule\n");
		}

		List<?> genTruncResults = giKbGenTruncService.findAll();
		if (genTruncResults == null) {
			messages.append("Erroneously retrieved null for GiKbGenTruncService.findAll()\n");
		}
		else {
			messages.append("Retrieved " + genTruncResults.size() + " entities from GiKb.GenTrunc\n");
		}

		List<?> ruleCartResults = giKbRuleCartService.findAll();
		if (ruleCartResults == null) {
			messages.append("Erroneously retrieved null for GiKbRuleCartService.findAll()\n");
		}
		else {
			messages.append("Retrieved " + ruleCartResults.size() + " entities from GiKb.RuleCart\n");
		}

		List<?> ruleTypeResults = giKbRuleTypeService.findAll();
		if (ruleTypeResults == null) {
			messages.append("Erroneously retrieved null for GiKbRuleTypeService.findAll()\n");
		}
		else {
			messages.append("Retrieved " + ruleTypeResults.size() + " entities from GiKb.RuleType\n");
		}

		List<?> toolResults = giKbToolService.findAll();
		if (toolResults == null) {
			messages.append("Erroneously retrieved null for GiKbToolService.findAll()\n");
		}
		else {
			messages.append("Retrieved " + toolResults.size() + " entities from GiKb.Tool\n");
		}

		List<?> toolSetResults = giKbToolSetService.findAll();
		if (toolSetResults == null) {
			messages.append("Erroneously retrieved null for GiKbToolSetService.findAll()\n");
		}
		else {
			messages.append("Retrieved " + toolSetResults.size() + " entities from GiKb.ToolSet\n");
		}

		List<?> gelBoilerplateResults = giKbGelBoilerplateService.findAll();
		if (gelBoilerplateResults == null) {
			messages.append("Erroneously retrieved null for GiKbGelBoilerplateService.findAll()\n");
		}
		else {
			messages.append("Retrieved " + gelBoilerplateResults.size() + " entities from GiKb.GelBoilerplate\n");
		}

		List<?> gelErrorResults = giKbGelErrorService.findAll();
		if (gelErrorResults == null) {
			messages.append("Erroneously retrieved null for GiKbGelErrorService.findAll()\n");
		}
		else {
			messages.append("Retrieved " + gelErrorResults.size() + " entities from GiKb.GelError\n");
		}

		List<?> gelBuiltinResults = giKbGelBuiltinService.findAll();
		if (gelBuiltinResults == null) {
			messages.append("Erroneously retrieved null for GiKbGelBuiltinService.findAll()\n");
		}
		else {
			messages.append("Retrieved " + gelBuiltinResults.size() + " entities from GiKb.GelBuiltin\n");
		}

		List<?> gelConstrainResults = giKbGelConstrainService.findAll();
		if (gelConstrainResults == null) {
			messages.append("Erroneously retrieved null for GiKbGelConstrainService.findAll()\n");
		}
		else {
			messages.append("Retrieved " + gelConstrainResults.size() + " entities from GiKb.GelConstrain\n");
		}

		List<?> gelCounterResults = giKbGelCounterService.findAll();
		if (gelCounterResults == null) {
			messages.append("Erroneously retrieved null for GiKbGelCounterService.findAll()\n");
		}
		else {
			messages.append("Retrieved " + gelCounterResults.size() + " entities from GiKb.GelCounter\n");
		}

		List<?> gelExecutableResults = giKbGelExecutableService.findAll();
		if (gelExecutableResults == null) {
			messages.append("Erroneously retrieved null for GiKbGelExecutableService.findAll()\n");
		}
		else {
			messages.append("Retrieved " + gelExecutableResults.size() + " entities from GiKb.GelExecutable\n");
		}

		List<?> gelExpansionResults = giKbGelExpansionService.findAll();
		if (gelExpansionResults == null) {
			messages.append("Erroneously retrieved null for GiKbGelExpansionService.findAll()\n");
		}
		else {
			messages.append("Retrieved " + gelExpansionResults.size() + " entities from GiKb.GelExpansion\n");
		}

		List<?> gelModifierResults = giKbGelModifierService.findAll();
		if (gelModifierResults == null) {
			messages.append("Erroneously retrieved null for GiKbGelModifierService.findAll()\n");
		}
		else {
			messages.append("Retrieved " + gelModifierResults.size() + " entities from GiKb.GelModifier\n");
		}

		List<?> genBindResults = giKbGenBindService.findAll();
		if (genBindResults == null) {
			messages.append("Erroneously retrieved null for GiKbGenBindService.findAll()\n");
		}
		else {
			messages.append("Retrieved " + genBindResults.size() + " entities from GiKb.GenBind\n");
		}

		List<?> genFileResults = giKbGenFileService.findAll();
		if (genFileResults == null) {
			messages.append("Erroneously retrieved null for GiKbGenFileService.findAll()\n");
		}
		else {
			messages.append("Retrieved " + genFileResults.size() + " entities from GiKb.GenFile\n");
		}

		messages.append("GiKb tests complete\n");
		return( messages.toString() );
	}
}
