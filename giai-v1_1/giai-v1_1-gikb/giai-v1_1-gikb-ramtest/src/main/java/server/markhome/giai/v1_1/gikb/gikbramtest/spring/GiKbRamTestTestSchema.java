
// Description: Spring Ram storage tests for GiKb for the RamTest program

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

package server.markhome.giai.v1_1.gikb.gikbramtest.spring;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.LocalDateTime;
import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;

import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;

import server.markhome.giai.v1_1.gikb.gikbpub.*;
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;
import server.markhome.giai.v1_1.gikb.gikb.*;
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;
import server.markhome.giai.v1_1.gikb.gikb.buff.*;
import server.markhome.giai.v1_1.gikb.gikbram.*;
import server.markhome.giai.v1_1.gikb.gikbobj.*;

@Service("RamTestGiKb")
public class GiKbRamTestTestSchema {
    
    public String performTests(EntityManager em) {
		StringBuffer messages = new StringBuffer("Starting GiKb tests...\n");
		{
			try {
				LocalDateTime now = LocalDateTime.now();
				CFDbKeyHash256 adminpid = new CFDbKeyHash256("f012301230123012301230123012301230123012301230123012301230123012");
				CFDbKeyHash256 mgrpid =   new CFDbKeyHash256("fabcdabcdabcdabcdabcdabcdabcdabcdabcdabcdabcdabcdabcdabcdabcdabc");
				IGiKbSecUser secUserResults = IGiKbSchema.getBackingGiKb().getTableSecUser().readDerived(null, adminpid);
				if( secUserResults == null ) {
					GiKbBuffSecUser newuser = (GiKbBuffSecUser)(IGiKbSchema.getBackingGiKb().getGiKbFactory().getFactorySecUser().newRec());
					newuser.setCreatedByUserId( adminpid );
					newuser.setCreatedAt( now );
					newuser.setUpdatedByUserId( adminpid );
					newuser.setUpdatedAt( now );
					newuser.setPKey(adminpid);
					newuser.setRequiredSecUserId( adminpid );
					newuser.setRequiredRevision( 1 );
					newuser.setRequiredLoginId( "admin" );
					newuser.setRequiredEMailAddress("admin@localhost");
					
					IGiKbSecUser secUserCreated = IGiKbSchema.getBackingGiKb().getTableSecUser().createSecUser(null, newuser);
					if (secUserCreated == null) {
						messages.append("Error creating secuser admin - null returned\n");
					}
					else {
						messages.append("Created admin user: " + secUserCreated.toString() + "\n");
					}
				}
				else {
					messages.append("Admin user already exists: " + secUserResults.toString() + "\n");
				}
			}
			catch (Exception e) {
				String msg = "ERROR: performTests() Caught and rethrew " + e.getClass().getCanonicalName() + " while modifying or creating the 'admin' user - " + e.getMessage();
				messages.append(msg);
				System.err.println(msg);
				e.printStackTrace(System.err);
			}
		}

		IGiKbCluster[] clusterResults = IGiKbSchema.getBackingGiKb().getTableCluster().readAllDerived(null);
		if (clusterResults == null) {
			messages.append("Erroneously retrieved null for IGiKbSchema.getClusterTable().readAllDerived(null)\n");
		}
		else {
			messages.append("Retrieved " + clusterResults.length + " entities from GiKb.Cluster\n");
		}

		IGiKbHostNode[] hostNodeResults = IGiKbSchema.getBackingGiKb().getTableHostNode().readAllDerived(null);
		if (hostNodeResults == null) {
			messages.append("Erroneously retrieved null for IGiKbSchema.getHostNodeTable().readAllDerived(null)\n");
		}
		else {
			messages.append("Retrieved " + hostNodeResults.length + " entities from GiKb.HostNode\n");
		}

		IGiKbSecApp[] secAppResults = IGiKbSchema.getBackingGiKb().getTableSecApp().readAllDerived(null);
		if (secAppResults == null) {
			messages.append("Erroneously retrieved null for IGiKbSchema.getSecAppTable().readAllDerived(null)\n");
		}
		else {
			messages.append("Retrieved " + secAppResults.length + " entities from GiKb.SecApp\n");
		}

		IGiKbSecDevice[] secDeviceResults = IGiKbSchema.getBackingGiKb().getTableSecDevice().readAllDerived(null);
		if (secDeviceResults == null) {
			messages.append("Erroneously retrieved null for IGiKbSchema.getSecDeviceTable().readAllDerived(null)\n");
		}
		else {
			messages.append("Retrieved " + secDeviceResults.length + " entities from GiKb.SecDevice\n");
		}

		IGiKbSecForm[] secFormResults = IGiKbSchema.getBackingGiKb().getTableSecForm().readAllDerived(null);
		if (secFormResults == null) {
			messages.append("Erroneously retrieved null for IGiKbSchema.getSecFormTable().readAllDerived(null)\n");
		}
		else {
			messages.append("Retrieved " + secFormResults.length + " entities from GiKb.SecForm\n");
		}

		IGiKbSecGroup[] secGroupResults = IGiKbSchema.getBackingGiKb().getTableSecGroup().readAllDerived(null);
		if (secGroupResults == null) {
			messages.append("Erroneously retrieved null for IGiKbSchema.getSecGroupTable().readAllDerived(null)\n");
		}
		else {
			messages.append("Retrieved " + secGroupResults.length + " entities from GiKb.SecGroup\n");
		}

		IGiKbSecGroupForm[] secGroupFormResults = IGiKbSchema.getBackingGiKb().getTableSecGroupForm().readAllDerived(null);
		if (secGroupFormResults == null) {
			messages.append("Erroneously retrieved null for IGiKbSchema.getSecGroupFormTable().readAllDerived(null)\n");
		}
		else {
			messages.append("Retrieved " + secGroupFormResults.length + " entities from GiKb.SecGroupForm\n");
		}

		IGiKbSecGrpInc[] secGrpIncResults = IGiKbSchema.getBackingGiKb().getTableSecGrpInc().readAllDerived(null);
		if (secGrpIncResults == null) {
			messages.append("Erroneously retrieved null for IGiKbSchema.getSecGrpIncTable().readAllDerived(null)\n");
		}
		else {
			messages.append("Retrieved " + secGrpIncResults.length + " entities from GiKb.SecGrpInc\n");
		}

		IGiKbSecGrpMemb[] secGrpMembResults = IGiKbSchema.getBackingGiKb().getTableSecGrpMemb().readAllDerived(null);
		if (secGrpMembResults == null) {
			messages.append("Erroneously retrieved null for IGiKbSchema.getSecGrpMembTable().readAllDerived(null)\n");
		}
		else {
			messages.append("Retrieved " + secGrpMembResults.length + " entities from GiKb.SecGrpMemb\n");
		}

		IGiKbSecSession[] secSessionResults = IGiKbSchema.getBackingGiKb().getTableSecSession().readAllDerived(null);
		if (secSessionResults == null) {
			messages.append("Erroneously retrieved null for IGiKbSchema.getSecSessionTable().readAllDerived(null)\n");
		}
		else {
			messages.append("Retrieved " + secSessionResults.length + " entities from GiKb.SecSession\n");
		}

		IGiKbSecUser[] secUserResults = IGiKbSchema.getBackingGiKb().getTableSecUser().readAllDerived(null);
		if (secUserResults == null) {
			messages.append("Erroneously retrieved null for IGiKbSchema.getSecUserTable().readAllDerived(null)\n");
		}
		else {
			messages.append("Retrieved " + secUserResults.length + " entities from GiKb.SecUser\n");
		}

		IGiKbSysCluster[] sysClusterResults = IGiKbSchema.getBackingGiKb().getTableSysCluster().readAllDerived(null);
		if (sysClusterResults == null) {
			messages.append("Erroneously retrieved null for IGiKbSchema.getSysClusterTable().readAllDerived(null)\n");
		}
		else {
			messages.append("Retrieved " + sysClusterResults.length + " entities from GiKb.SysCluster\n");
		}

		IGiKbTenant[] tenantResults = IGiKbSchema.getBackingGiKb().getTableTenant().readAllDerived(null);
		if (tenantResults == null) {
			messages.append("Erroneously retrieved null for IGiKbSchema.getTenantTable().readAllDerived(null)\n");
		}
		else {
			messages.append("Retrieved " + tenantResults.length + " entities from GiKb.Tenant\n");
		}

		IGiKbTSecGroup[] tSecGroupResults = IGiKbSchema.getBackingGiKb().getTableTSecGroup().readAllDerived(null);
		if (tSecGroupResults == null) {
			messages.append("Erroneously retrieved null for IGiKbSchema.getTSecGroupTable().readAllDerived(null)\n");
		}
		else {
			messages.append("Retrieved " + tSecGroupResults.length + " entities from GiKb.TSecGroup\n");
		}

		IGiKbTSecGrpInc[] tSecGrpIncResults = IGiKbSchema.getBackingGiKb().getTableTSecGrpInc().readAllDerived(null);
		if (tSecGrpIncResults == null) {
			messages.append("Erroneously retrieved null for IGiKbSchema.getTSecGrpIncTable().readAllDerived(null)\n");
		}
		else {
			messages.append("Retrieved " + tSecGrpIncResults.length + " entities from GiKb.TSecGrpInc\n");
		}

		IGiKbTSecGrpMemb[] tSecGrpMembResults = IGiKbSchema.getBackingGiKb().getTableTSecGrpMemb().readAllDerived(null);
		if (tSecGrpMembResults == null) {
			messages.append("Erroneously retrieved null for IGiKbSchema.getTSecGrpMembTable().readAllDerived(null)\n");
		}
		else {
			messages.append("Retrieved " + tSecGrpMembResults.length + " entities from GiKb.TSecGrpMemb\n");
		}

		IGiKbDefClass[] defClassResults = IGiKbSchema.getBackingGiKb().getTableDefClass().readAllDerived(null);
		if (defClassResults == null) {
			messages.append("Erroneously retrieved null for IGiKbSchema.getDefClassTable().readAllDerived(null)\n");
		}
		else {
			messages.append("Retrieved " + defClassResults.length + " entities from GiKb.DefClass\n");
		}

		IGiKbGelCache[] gelCacheResults = IGiKbSchema.getBackingGiKb().getTableGelCache().readAllDerived(null);
		if (gelCacheResults == null) {
			messages.append("Erroneously retrieved null for IGiKbSchema.getGelCacheTable().readAllDerived(null)\n");
		}
		else {
			messages.append("Retrieved " + gelCacheResults.length + " entities from GiKb.GelCache\n");
		}

		IGiKbGelInstruction[] gelInstructionResults = IGiKbSchema.getBackingGiKb().getTableGelInstruction().readAllDerived(null);
		if (gelInstructionResults == null) {
			messages.append("Erroneously retrieved null for IGiKbSchema.getGelInstructionTable().readAllDerived(null)\n");
		}
		else {
			messages.append("Retrieved " + gelInstructionResults.length + " entities from GiKb.GelInstruction\n");
		}

		IGiKbGelIterator[] gelIteratorResults = IGiKbSchema.getBackingGiKb().getTableGelIterator().readAllDerived(null);
		if (gelIteratorResults == null) {
			messages.append("Erroneously retrieved null for IGiKbSchema.getGelIteratorTable().readAllDerived(null)\n");
		}
		else {
			messages.append("Retrieved " + gelIteratorResults.length + " entities from GiKb.GelIterator\n");
		}

		IGiKbGelSpread[] gelSpreadResults = IGiKbSchema.getBackingGiKb().getTableGelSpread().readAllDerived(null);
		if (gelSpreadResults == null) {
			messages.append("Erroneously retrieved null for IGiKbSchema.getGelSpreadTable().readAllDerived(null)\n");
		}
		else {
			messages.append("Retrieved " + gelSpreadResults.length + " entities from GiKb.GelSpread\n");
		}

		IGiKbGelPop[] gelPopResults = IGiKbSchema.getBackingGiKb().getTableGelPop().readAllDerived(null);
		if (gelPopResults == null) {
			messages.append("Erroneously retrieved null for IGiKbSchema.getGelPopTable().readAllDerived(null)\n");
		}
		else {
			messages.append("Retrieved " + gelPopResults.length + " entities from GiKb.GelPop\n");
		}

		IGiKbGelPrefixLine[] gelPrefixLineResults = IGiKbSchema.getBackingGiKb().getTableGelPrefixLine().readAllDerived(null);
		if (gelPrefixLineResults == null) {
			messages.append("Erroneously retrieved null for IGiKbSchema.getGelPrefixLineTable().readAllDerived(null)\n");
		}
		else {
			messages.append("Retrieved " + gelPrefixLineResults.length + " entities from GiKb.GelPrefixLine\n");
		}

		IGiKbGelReference[] gelReferenceResults = IGiKbSchema.getBackingGiKb().getTableGelReference().readAllDerived(null);
		if (gelReferenceResults == null) {
			messages.append("Erroneously retrieved null for IGiKbSchema.getGelReferenceTable().readAllDerived(null)\n");
		}
		else {
			messages.append("Retrieved " + gelReferenceResults.length + " entities from GiKb.GelReference\n");
		}

		IGiKbGelCall[] gelCallResults = IGiKbSchema.getBackingGiKb().getTableGelCall().readAllDerived(null);
		if (gelCallResults == null) {
			messages.append("Erroneously retrieved null for IGiKbSchema.getGelCallTable().readAllDerived(null)\n");
		}
		else {
			messages.append("Retrieved " + gelCallResults.length + " entities from GiKb.GelCall\n");
		}

		IGiKbGelSequence[] gelSequenceResults = IGiKbSchema.getBackingGiKb().getTableGelSequence().readAllDerived(null);
		if (gelSequenceResults == null) {
			messages.append("Erroneously retrieved null for IGiKbSchema.getGelSequenceTable().readAllDerived(null)\n");
		}
		else {
			messages.append("Retrieved " + gelSequenceResults.length + " entities from GiKb.GelSequence\n");
		}

		IGiKbGelSwitch[] gelSwitchResults = IGiKbSchema.getBackingGiKb().getTableGelSwitch().readAllDerived(null);
		if (gelSwitchResults == null) {
			messages.append("Erroneously retrieved null for IGiKbSchema.getGelSwitchTable().readAllDerived(null)\n");
		}
		else {
			messages.append("Retrieved " + gelSwitchResults.length + " entities from GiKb.GelSwitch\n");
		}

		IGiKbGelSwitchLimb[] gelSwitchLimbResults = IGiKbSchema.getBackingGiKb().getTableGelSwitchLimb().readAllDerived(null);
		if (gelSwitchLimbResults == null) {
			messages.append("Erroneously retrieved null for IGiKbSchema.getGelSwitchLimbTable().readAllDerived(null)\n");
		}
		else {
			messages.append("Retrieved " + gelSwitchLimbResults.length + " entities from GiKb.GelSwitchLimb\n");
		}

		IGiKbGenItem[] genItemResults = IGiKbSchema.getBackingGiKb().getTableGenItem().readAllDerived(null);
		if (genItemResults == null) {
			messages.append("Erroneously retrieved null for IGiKbSchema.getGenItemTable().readAllDerived(null)\n");
		}
		else {
			messages.append("Retrieved " + genItemResults.length + " entities from GiKb.GenItem\n");
		}

		IGiKbGenIterator[] genIteratorResults = IGiKbSchema.getBackingGiKb().getTableGenIterator().readAllDerived(null);
		if (genIteratorResults == null) {
			messages.append("Erroneously retrieved null for IGiKbSchema.getGenIteratorTable().readAllDerived(null)\n");
		}
		else {
			messages.append("Retrieved " + genIteratorResults.length + " entities from GiKb.GenIterator\n");
		}

		IGiKbGenReference[] genReferenceResults = IGiKbSchema.getBackingGiKb().getTableGenReference().readAllDerived(null);
		if (genReferenceResults == null) {
			messages.append("Erroneously retrieved null for IGiKbSchema.getGenReferenceTable().readAllDerived(null)\n");
		}
		else {
			messages.append("Retrieved " + genReferenceResults.length + " entities from GiKb.GenReference\n");
		}

		IGiKbGenRule[] genRuleResults = IGiKbSchema.getBackingGiKb().getTableGenRule().readAllDerived(null);
		if (genRuleResults == null) {
			messages.append("Erroneously retrieved null for IGiKbSchema.getGenRuleTable().readAllDerived(null)\n");
		}
		else {
			messages.append("Retrieved " + genRuleResults.length + " entities from GiKb.GenRule\n");
		}

		IGiKbGenTrunc[] genTruncResults = IGiKbSchema.getBackingGiKb().getTableGenTrunc().readAllDerived(null);
		if (genTruncResults == null) {
			messages.append("Erroneously retrieved null for IGiKbSchema.getGenTruncTable().readAllDerived(null)\n");
		}
		else {
			messages.append("Retrieved " + genTruncResults.length + " entities from GiKb.GenTrunc\n");
		}

		IGiKbRuleCart[] ruleCartResults = IGiKbSchema.getBackingGiKb().getTableRuleCart().readAllDerived(null);
		if (ruleCartResults == null) {
			messages.append("Erroneously retrieved null for IGiKbSchema.getRuleCartTable().readAllDerived(null)\n");
		}
		else {
			messages.append("Retrieved " + ruleCartResults.length + " entities from GiKb.RuleCart\n");
		}

		IGiKbRuleType[] ruleTypeResults = IGiKbSchema.getBackingGiKb().getTableRuleType().readAllDerived(null);
		if (ruleTypeResults == null) {
			messages.append("Erroneously retrieved null for IGiKbSchema.getRuleTypeTable().readAllDerived(null)\n");
		}
		else {
			messages.append("Retrieved " + ruleTypeResults.length + " entities from GiKb.RuleType\n");
		}

		IGiKbTool[] toolResults = IGiKbSchema.getBackingGiKb().getTableTool().readAllDerived(null);
		if (toolResults == null) {
			messages.append("Erroneously retrieved null for IGiKbSchema.getToolTable().readAllDerived(null)\n");
		}
		else {
			messages.append("Retrieved " + toolResults.length + " entities from GiKb.Tool\n");
		}

		IGiKbToolSet[] toolSetResults = IGiKbSchema.getBackingGiKb().getTableToolSet().readAllDerived(null);
		if (toolSetResults == null) {
			messages.append("Erroneously retrieved null for IGiKbSchema.getToolSetTable().readAllDerived(null)\n");
		}
		else {
			messages.append("Retrieved " + toolSetResults.length + " entities from GiKb.ToolSet\n");
		}

		IGiKbGelBoilerplate[] gelBoilerplateResults = IGiKbSchema.getBackingGiKb().getTableGelBoilerplate().readAllDerived(null);
		if (gelBoilerplateResults == null) {
			messages.append("Erroneously retrieved null for IGiKbSchema.getGelBoilerplateTable().readAllDerived(null)\n");
		}
		else {
			messages.append("Retrieved " + gelBoilerplateResults.length + " entities from GiKb.GelBoilerplate\n");
		}

		IGiKbGelError[] gelErrorResults = IGiKbSchema.getBackingGiKb().getTableGelError().readAllDerived(null);
		if (gelErrorResults == null) {
			messages.append("Erroneously retrieved null for IGiKbSchema.getGelErrorTable().readAllDerived(null)\n");
		}
		else {
			messages.append("Retrieved " + gelErrorResults.length + " entities from GiKb.GelError\n");
		}

		IGiKbGelBuiltin[] gelBuiltinResults = IGiKbSchema.getBackingGiKb().getTableGelBuiltin().readAllDerived(null);
		if (gelBuiltinResults == null) {
			messages.append("Erroneously retrieved null for IGiKbSchema.getGelBuiltinTable().readAllDerived(null)\n");
		}
		else {
			messages.append("Retrieved " + gelBuiltinResults.length + " entities from GiKb.GelBuiltin\n");
		}

		IGiKbGelConstrain[] gelConstrainResults = IGiKbSchema.getBackingGiKb().getTableGelConstrain().readAllDerived(null);
		if (gelConstrainResults == null) {
			messages.append("Erroneously retrieved null for IGiKbSchema.getGelConstrainTable().readAllDerived(null)\n");
		}
		else {
			messages.append("Retrieved " + gelConstrainResults.length + " entities from GiKb.GelConstrain\n");
		}

		IGiKbGelCounter[] gelCounterResults = IGiKbSchema.getBackingGiKb().getTableGelCounter().readAllDerived(null);
		if (gelCounterResults == null) {
			messages.append("Erroneously retrieved null for IGiKbSchema.getGelCounterTable().readAllDerived(null)\n");
		}
		else {
			messages.append("Retrieved " + gelCounterResults.length + " entities from GiKb.GelCounter\n");
		}

		IGiKbGelExecutable[] gelExecutableResults = IGiKbSchema.getBackingGiKb().getTableGelExecutable().readAllDerived(null);
		if (gelExecutableResults == null) {
			messages.append("Erroneously retrieved null for IGiKbSchema.getGelExecutableTable().readAllDerived(null)\n");
		}
		else {
			messages.append("Retrieved " + gelExecutableResults.length + " entities from GiKb.GelExecutable\n");
		}

		IGiKbGelExpansion[] gelExpansionResults = IGiKbSchema.getBackingGiKb().getTableGelExpansion().readAllDerived(null);
		if (gelExpansionResults == null) {
			messages.append("Erroneously retrieved null for IGiKbSchema.getGelExpansionTable().readAllDerived(null)\n");
		}
		else {
			messages.append("Retrieved " + gelExpansionResults.length + " entities from GiKb.GelExpansion\n");
		}

		IGiKbGelModifier[] gelModifierResults = IGiKbSchema.getBackingGiKb().getTableGelModifier().readAllDerived(null);
		if (gelModifierResults == null) {
			messages.append("Erroneously retrieved null for IGiKbSchema.getGelModifierTable().readAllDerived(null)\n");
		}
		else {
			messages.append("Retrieved " + gelModifierResults.length + " entities from GiKb.GelModifier\n");
		}

		IGiKbGenBind[] genBindResults = IGiKbSchema.getBackingGiKb().getTableGenBind().readAllDerived(null);
		if (genBindResults == null) {
			messages.append("Erroneously retrieved null for IGiKbSchema.getGenBindTable().readAllDerived(null)\n");
		}
		else {
			messages.append("Retrieved " + genBindResults.length + " entities from GiKb.GenBind\n");
		}

		IGiKbGenFile[] genFileResults = IGiKbSchema.getBackingGiKb().getTableGenFile().readAllDerived(null);
		if (genFileResults == null) {
			messages.append("Erroneously retrieved null for IGiKbSchema.getGenFileTable().readAllDerived(null)\n");
		}
		else {
			messages.append("Retrieved " + genFileResults.length + " entities from GiKb.GenFile\n");
		}

		messages.append("GiKb tests complete\n");
		return( messages.toString() );
	}

	// From Google's AI
    /**
     * Computes the SHA-256 hash of a given string and returns it as a hex string.
     *
     * @param text The input string to hash.
     * @return The SHA-256 hash in hexadecimal format.
     */
    public static String computeSHA256(String text) {
        try {
            // Step 1: Get a MessageDigest instance for SHA-256
            MessageDigest digest = MessageDigest.getInstance("SHA-256");

            // Step 2: Convert the input string to bytes using UTF-8 encoding
            byte[] hashBytes = digest.digest(text.getBytes(StandardCharsets.UTF_8));

            // Step 3: Convert the byte array to a hexadecimal string
            StringBuilder hexString = new StringBuilder();
            for (byte b : hashBytes) {
                // Convert byte to hex (ensure two characters per byte)
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) {
                    hexString.append('0');
                }
                hexString.append(hex);
            }

            return hexString.toString();

        } catch (NoSuchAlgorithmException e) {
            // Handle the case where the algorithm is not available (highly unlikely for SHA-256)
            throw new RuntimeException("SHA-256 algorithm not available", e);
        }
    }
}
