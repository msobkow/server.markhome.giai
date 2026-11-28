
// Description: Spring Ram storage tests for GiKb for the RamTest program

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