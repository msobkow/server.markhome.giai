// Description: Java 25 buffer implementation of a GiKb factory service.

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

package server.markhome.giai.v1_1.gikb.gikb.buff;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.CFXmlUtil;
import server.markhome.giai.v1_1.gikb.gikbpub.*;
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;
import server.markhome.giai.v1_1.gikb.gikbprot.*;
import server.markhome.giai.v1_1.gikb.gikbprotobj.*;
import server.markhome.giai.v1_1.gikb.gikb.*;
import server.markhome.giai.v1_1.gikb.gikbobj.*;

@Service("gikb11BuffFactoryService")
public class GiKbBuffFactoryService
	implements IGiKbFactory
{

	@Autowired
	@Qualifier("gikb11BuffClusterFactoryService")
	protected GiKbBuffClusterFactoryService clusterFactoryService;

	@Autowired
	@Qualifier("gikb11BuffDefClassFactoryService")
	protected GiKbBuffDefClassFactoryService defclassFactoryService;

	@Autowired
	@Qualifier("gikb11BuffGelBoilerplateFactoryService")
	protected GiKbBuffGelBoilerplateFactoryService gelboilerplateFactoryService;

	@Autowired
	@Qualifier("gikb11BuffGelBuiltinFactoryService")
	protected GiKbBuffGelBuiltinFactoryService gelbuiltinFactoryService;

	@Autowired
	@Qualifier("gikb11BuffGelCacheFactoryService")
	protected GiKbBuffGelCacheFactoryService gelcacheFactoryService;

	@Autowired
	@Qualifier("gikb11BuffGelCallFactoryService")
	protected GiKbBuffGelCallFactoryService gelcallFactoryService;

	@Autowired
	@Qualifier("gikb11BuffGelConstrainFactoryService")
	protected GiKbBuffGelConstrainFactoryService gelconstrainFactoryService;

	@Autowired
	@Qualifier("gikb11BuffGelCounterFactoryService")
	protected GiKbBuffGelCounterFactoryService gelcounterFactoryService;

	@Autowired
	@Qualifier("gikb11BuffGelErrorFactoryService")
	protected GiKbBuffGelErrorFactoryService gelerrorFactoryService;

	@Autowired
	@Qualifier("gikb11BuffGelExecutableFactoryService")
	protected GiKbBuffGelExecutableFactoryService gelexecutableFactoryService;

	@Autowired
	@Qualifier("gikb11BuffGelExpansionFactoryService")
	protected GiKbBuffGelExpansionFactoryService gelexpansionFactoryService;

	@Autowired
	@Qualifier("gikb11BuffGelInstructionFactoryService")
	protected GiKbBuffGelInstructionFactoryService gelinstructionFactoryService;

	@Autowired
	@Qualifier("gikb11BuffGelIteratorFactoryService")
	protected GiKbBuffGelIteratorFactoryService geliteratorFactoryService;

	@Autowired
	@Qualifier("gikb11BuffGelModifierFactoryService")
	protected GiKbBuffGelModifierFactoryService gelmodifierFactoryService;

	@Autowired
	@Qualifier("gikb11BuffGelPopFactoryService")
	protected GiKbBuffGelPopFactoryService gelpopFactoryService;

	@Autowired
	@Qualifier("gikb11BuffGelPrefixLineFactoryService")
	protected GiKbBuffGelPrefixLineFactoryService gelprefixlineFactoryService;

	@Autowired
	@Qualifier("gikb11BuffGelReferenceFactoryService")
	protected GiKbBuffGelReferenceFactoryService gelreferenceFactoryService;

	@Autowired
	@Qualifier("gikb11BuffGelSequenceFactoryService")
	protected GiKbBuffGelSequenceFactoryService gelsequenceFactoryService;

	@Autowired
	@Qualifier("gikb11BuffGelSpreadFactoryService")
	protected GiKbBuffGelSpreadFactoryService gelspreadFactoryService;

	@Autowired
	@Qualifier("gikb11BuffGelSwitchFactoryService")
	protected GiKbBuffGelSwitchFactoryService gelswitchFactoryService;

	@Autowired
	@Qualifier("gikb11BuffGelSwitchLimbFactoryService")
	protected GiKbBuffGelSwitchLimbFactoryService gelswitchlimbFactoryService;

	@Autowired
	@Qualifier("gikb11BuffGenBindFactoryService")
	protected GiKbBuffGenBindFactoryService genbindFactoryService;

	@Autowired
	@Qualifier("gikb11BuffGenFileFactoryService")
	protected GiKbBuffGenFileFactoryService genfileFactoryService;

	@Autowired
	@Qualifier("gikb11BuffGenItemFactoryService")
	protected GiKbBuffGenItemFactoryService genitemFactoryService;

	@Autowired
	@Qualifier("gikb11BuffGenIteratorFactoryService")
	protected GiKbBuffGenIteratorFactoryService geniteratorFactoryService;

	@Autowired
	@Qualifier("gikb11BuffGenReferenceFactoryService")
	protected GiKbBuffGenReferenceFactoryService genreferenceFactoryService;

	@Autowired
	@Qualifier("gikb11BuffGenRuleFactoryService")
	protected GiKbBuffGenRuleFactoryService genruleFactoryService;

	@Autowired
	@Qualifier("gikb11BuffGenTruncFactoryService")
	protected GiKbBuffGenTruncFactoryService gentruncFactoryService;

	@Autowired
	@Qualifier("gikb11BuffHostNodeFactoryService")
	protected GiKbBuffHostNodeFactoryService hostnodeFactoryService;

	@Autowired
	@Qualifier("gikb11BuffRuleCartFactoryService")
	protected GiKbBuffRuleCartFactoryService rulecartFactoryService;

	@Autowired
	@Qualifier("gikb11BuffRuleTypeFactoryService")
	protected GiKbBuffRuleTypeFactoryService ruletypeFactoryService;

	@Autowired
	@Qualifier("gikb11BuffSecAppFactoryService")
	protected GiKbBuffSecAppFactoryService secappFactoryService;

	@Autowired
	@Qualifier("gikb11BuffSecDeviceFactoryService")
	protected GiKbBuffSecDeviceFactoryService secdeviceFactoryService;

	@Autowired
	@Qualifier("gikb11BuffSecFormFactoryService")
	protected GiKbBuffSecFormFactoryService secformFactoryService;

	@Autowired
	@Qualifier("gikb11BuffSecGroupFactoryService")
	protected GiKbBuffSecGroupFactoryService secgroupFactoryService;

	@Autowired
	@Qualifier("gikb11BuffSecGroupFormFactoryService")
	protected GiKbBuffSecGroupFormFactoryService secgroupformFactoryService;

	@Autowired
	@Qualifier("gikb11BuffSecGrpIncFactoryService")
	protected GiKbBuffSecGrpIncFactoryService secgrpincFactoryService;

	@Autowired
	@Qualifier("gikb11BuffSecGrpMembFactoryService")
	protected GiKbBuffSecGrpMembFactoryService secgrpmembFactoryService;

	@Autowired
	@Qualifier("gikb11BuffSecSessionFactoryService")
	protected GiKbBuffSecSessionFactoryService secsessionFactoryService;

	@Autowired
	@Qualifier("gikb11BuffSecUserFactoryService")
	protected GiKbBuffSecUserFactoryService secuserFactoryService;

	@Autowired
	@Qualifier("gikb11BuffSysClusterFactoryService")
	protected GiKbBuffSysClusterFactoryService sysclusterFactoryService;

	@Autowired
	@Qualifier("gikb11BuffTSecGroupFactoryService")
	protected GiKbBuffTSecGroupFactoryService tsecgroupFactoryService;

	@Autowired
	@Qualifier("gikb11BuffTSecGrpIncFactoryService")
	protected GiKbBuffTSecGrpIncFactoryService tsecgrpincFactoryService;

	@Autowired
	@Qualifier("gikb11BuffTSecGrpMembFactoryService")
	protected GiKbBuffTSecGrpMembFactoryService tsecgrpmembFactoryService;

	@Autowired
	@Qualifier("gikb11BuffTenantFactoryService")
	protected GiKbBuffTenantFactoryService tenantFactoryService;

	@Autowired
	@Qualifier("gikb11BuffToolFactoryService")
	protected GiKbBuffToolFactoryService toolFactoryService;

	@Autowired
	@Qualifier("gikb11BuffToolSetFactoryService")
	protected GiKbBuffToolSetFactoryService toolsetFactoryService;


	public GiKbBuffFactoryService() { }

	@Override
	public IGiKbClusterFactory getFactoryCluster() {
		return(clusterFactoryService);
	}

	public GiKbBuffClusterFactoryService getClusterFactoryService() {
		return(clusterFactoryService);
	}

	@Override
	public IGiKbDefClassFactory getFactoryDefClass() {
		return(defclassFactoryService);
	}

	public GiKbBuffDefClassFactoryService getDefClassFactoryService() {
		return(defclassFactoryService);
	}

	@Override
	public IGiKbGelBoilerplateFactory getFactoryGelBoilerplate() {
		return(gelboilerplateFactoryService);
	}

	public GiKbBuffGelBoilerplateFactoryService getGelBoilerplateFactoryService() {
		return(gelboilerplateFactoryService);
	}

	@Override
	public IGiKbGelBuiltinFactory getFactoryGelBuiltin() {
		return(gelbuiltinFactoryService);
	}

	public GiKbBuffGelBuiltinFactoryService getGelBuiltinFactoryService() {
		return(gelbuiltinFactoryService);
	}

	@Override
	public IGiKbGelCacheFactory getFactoryGelCache() {
		return(gelcacheFactoryService);
	}

	public GiKbBuffGelCacheFactoryService getGelCacheFactoryService() {
		return(gelcacheFactoryService);
	}

	@Override
	public IGiKbGelCallFactory getFactoryGelCall() {
		return(gelcallFactoryService);
	}

	public GiKbBuffGelCallFactoryService getGelCallFactoryService() {
		return(gelcallFactoryService);
	}

	@Override
	public IGiKbGelConstrainFactory getFactoryGelConstrain() {
		return(gelconstrainFactoryService);
	}

	public GiKbBuffGelConstrainFactoryService getGelConstrainFactoryService() {
		return(gelconstrainFactoryService);
	}

	@Override
	public IGiKbGelCounterFactory getFactoryGelCounter() {
		return(gelcounterFactoryService);
	}

	public GiKbBuffGelCounterFactoryService getGelCounterFactoryService() {
		return(gelcounterFactoryService);
	}

	@Override
	public IGiKbGelErrorFactory getFactoryGelError() {
		return(gelerrorFactoryService);
	}

	public GiKbBuffGelErrorFactoryService getGelErrorFactoryService() {
		return(gelerrorFactoryService);
	}

	@Override
	public IGiKbGelExecutableFactory getFactoryGelExecutable() {
		return(gelexecutableFactoryService);
	}

	public GiKbBuffGelExecutableFactoryService getGelExecutableFactoryService() {
		return(gelexecutableFactoryService);
	}

	@Override
	public IGiKbGelExpansionFactory getFactoryGelExpansion() {
		return(gelexpansionFactoryService);
	}

	public GiKbBuffGelExpansionFactoryService getGelExpansionFactoryService() {
		return(gelexpansionFactoryService);
	}

	@Override
	public IGiKbGelInstructionFactory getFactoryGelInstruction() {
		return(gelinstructionFactoryService);
	}

	public GiKbBuffGelInstructionFactoryService getGelInstructionFactoryService() {
		return(gelinstructionFactoryService);
	}

	@Override
	public IGiKbGelIteratorFactory getFactoryGelIterator() {
		return(geliteratorFactoryService);
	}

	public GiKbBuffGelIteratorFactoryService getGelIteratorFactoryService() {
		return(geliteratorFactoryService);
	}

	@Override
	public IGiKbGelModifierFactory getFactoryGelModifier() {
		return(gelmodifierFactoryService);
	}

	public GiKbBuffGelModifierFactoryService getGelModifierFactoryService() {
		return(gelmodifierFactoryService);
	}

	@Override
	public IGiKbGelPopFactory getFactoryGelPop() {
		return(gelpopFactoryService);
	}

	public GiKbBuffGelPopFactoryService getGelPopFactoryService() {
		return(gelpopFactoryService);
	}

	@Override
	public IGiKbGelPrefixLineFactory getFactoryGelPrefixLine() {
		return(gelprefixlineFactoryService);
	}

	public GiKbBuffGelPrefixLineFactoryService getGelPrefixLineFactoryService() {
		return(gelprefixlineFactoryService);
	}

	@Override
	public IGiKbGelReferenceFactory getFactoryGelReference() {
		return(gelreferenceFactoryService);
	}

	public GiKbBuffGelReferenceFactoryService getGelReferenceFactoryService() {
		return(gelreferenceFactoryService);
	}

	@Override
	public IGiKbGelSequenceFactory getFactoryGelSequence() {
		return(gelsequenceFactoryService);
	}

	public GiKbBuffGelSequenceFactoryService getGelSequenceFactoryService() {
		return(gelsequenceFactoryService);
	}

	@Override
	public IGiKbGelSpreadFactory getFactoryGelSpread() {
		return(gelspreadFactoryService);
	}

	public GiKbBuffGelSpreadFactoryService getGelSpreadFactoryService() {
		return(gelspreadFactoryService);
	}

	@Override
	public IGiKbGelSwitchFactory getFactoryGelSwitch() {
		return(gelswitchFactoryService);
	}

	public GiKbBuffGelSwitchFactoryService getGelSwitchFactoryService() {
		return(gelswitchFactoryService);
	}

	@Override
	public IGiKbGelSwitchLimbFactory getFactoryGelSwitchLimb() {
		return(gelswitchlimbFactoryService);
	}

	public GiKbBuffGelSwitchLimbFactoryService getGelSwitchLimbFactoryService() {
		return(gelswitchlimbFactoryService);
	}

	@Override
	public IGiKbGenBindFactory getFactoryGenBind() {
		return(genbindFactoryService);
	}

	public GiKbBuffGenBindFactoryService getGenBindFactoryService() {
		return(genbindFactoryService);
	}

	@Override
	public IGiKbGenFileFactory getFactoryGenFile() {
		return(genfileFactoryService);
	}

	public GiKbBuffGenFileFactoryService getGenFileFactoryService() {
		return(genfileFactoryService);
	}

	@Override
	public IGiKbGenItemFactory getFactoryGenItem() {
		return(genitemFactoryService);
	}

	public GiKbBuffGenItemFactoryService getGenItemFactoryService() {
		return(genitemFactoryService);
	}

	@Override
	public IGiKbGenIteratorFactory getFactoryGenIterator() {
		return(geniteratorFactoryService);
	}

	public GiKbBuffGenIteratorFactoryService getGenIteratorFactoryService() {
		return(geniteratorFactoryService);
	}

	@Override
	public IGiKbGenReferenceFactory getFactoryGenReference() {
		return(genreferenceFactoryService);
	}

	public GiKbBuffGenReferenceFactoryService getGenReferenceFactoryService() {
		return(genreferenceFactoryService);
	}

	@Override
	public IGiKbGenRuleFactory getFactoryGenRule() {
		return(genruleFactoryService);
	}

	public GiKbBuffGenRuleFactoryService getGenRuleFactoryService() {
		return(genruleFactoryService);
	}

	@Override
	public IGiKbGenTruncFactory getFactoryGenTrunc() {
		return(gentruncFactoryService);
	}

	public GiKbBuffGenTruncFactoryService getGenTruncFactoryService() {
		return(gentruncFactoryService);
	}

	@Override
	public IGiKbHostNodeFactory getFactoryHostNode() {
		return(hostnodeFactoryService);
	}

	public GiKbBuffHostNodeFactoryService getHostNodeFactoryService() {
		return(hostnodeFactoryService);
	}

	@Override
	public IGiKbRuleCartFactory getFactoryRuleCart() {
		return(rulecartFactoryService);
	}

	public GiKbBuffRuleCartFactoryService getRuleCartFactoryService() {
		return(rulecartFactoryService);
	}

	@Override
	public IGiKbRuleTypeFactory getFactoryRuleType() {
		return(ruletypeFactoryService);
	}

	public GiKbBuffRuleTypeFactoryService getRuleTypeFactoryService() {
		return(ruletypeFactoryService);
	}

	@Override
	public IGiKbSecAppFactory getFactorySecApp() {
		return(secappFactoryService);
	}

	public GiKbBuffSecAppFactoryService getSecAppFactoryService() {
		return(secappFactoryService);
	}

	@Override
	public IGiKbSecDeviceFactory getFactorySecDevice() {
		return(secdeviceFactoryService);
	}

	public GiKbBuffSecDeviceFactoryService getSecDeviceFactoryService() {
		return(secdeviceFactoryService);
	}

	@Override
	public IGiKbSecFormFactory getFactorySecForm() {
		return(secformFactoryService);
	}

	public GiKbBuffSecFormFactoryService getSecFormFactoryService() {
		return(secformFactoryService);
	}

	@Override
	public IGiKbSecGroupFactory getFactorySecGroup() {
		return(secgroupFactoryService);
	}

	public GiKbBuffSecGroupFactoryService getSecGroupFactoryService() {
		return(secgroupFactoryService);
	}

	@Override
	public IGiKbSecGroupFormFactory getFactorySecGroupForm() {
		return(secgroupformFactoryService);
	}

	public GiKbBuffSecGroupFormFactoryService getSecGroupFormFactoryService() {
		return(secgroupformFactoryService);
	}

	@Override
	public IGiKbSecGrpIncFactory getFactorySecGrpInc() {
		return(secgrpincFactoryService);
	}

	public GiKbBuffSecGrpIncFactoryService getSecGrpIncFactoryService() {
		return(secgrpincFactoryService);
	}

	@Override
	public IGiKbSecGrpMembFactory getFactorySecGrpMemb() {
		return(secgrpmembFactoryService);
	}

	public GiKbBuffSecGrpMembFactoryService getSecGrpMembFactoryService() {
		return(secgrpmembFactoryService);
	}

	@Override
	public IGiKbSecSessionFactory getFactorySecSession() {
		return(secsessionFactoryService);
	}

	public GiKbBuffSecSessionFactoryService getSecSessionFactoryService() {
		return(secsessionFactoryService);
	}

	@Override
	public IGiKbSecUserFactory getFactorySecUser() {
		return(secuserFactoryService);
	}

	public GiKbBuffSecUserFactoryService getSecUserFactoryService() {
		return(secuserFactoryService);
	}

	@Override
	public IGiKbSysClusterFactory getFactorySysCluster() {
		return(sysclusterFactoryService);
	}

	public GiKbBuffSysClusterFactoryService getSysClusterFactoryService() {
		return(sysclusterFactoryService);
	}

	@Override
	public IGiKbTSecGroupFactory getFactoryTSecGroup() {
		return(tsecgroupFactoryService);
	}

	public GiKbBuffTSecGroupFactoryService getTSecGroupFactoryService() {
		return(tsecgroupFactoryService);
	}

	@Override
	public IGiKbTSecGrpIncFactory getFactoryTSecGrpInc() {
		return(tsecgrpincFactoryService);
	}

	public GiKbBuffTSecGrpIncFactoryService getTSecGrpIncFactoryService() {
		return(tsecgrpincFactoryService);
	}

	@Override
	public IGiKbTSecGrpMembFactory getFactoryTSecGrpMemb() {
		return(tsecgrpmembFactoryService);
	}

	public GiKbBuffTSecGrpMembFactoryService getTSecGrpMembFactoryService() {
		return(tsecgrpmembFactoryService);
	}

	@Override
	public IGiKbTenantFactory getFactoryTenant() {
		return(tenantFactoryService);
	}

	public GiKbBuffTenantFactoryService getTenantFactoryService() {
		return(tenantFactoryService);
	}

	@Override
	public IGiKbToolFactory getFactoryTool() {
		return(toolFactoryService);
	}

	public GiKbBuffToolFactoryService getToolFactoryService() {
		return(toolFactoryService);
	}

	@Override
	public IGiKbToolSetFactory getFactoryToolSet() {
		return(toolsetFactoryService);
	}

	public GiKbBuffToolSetFactoryService getToolSetFactoryService() {
		return(toolsetFactoryService);
	}

}
