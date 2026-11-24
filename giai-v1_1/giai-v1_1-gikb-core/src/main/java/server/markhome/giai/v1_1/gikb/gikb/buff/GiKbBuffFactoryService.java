// Description: Java 25 buffer implementation of a GiKb factory service.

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
