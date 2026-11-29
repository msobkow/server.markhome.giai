// Description: Java 25 implementation of an in-memory RAM GiKb schema.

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

package server.markhome.giai.v1_1.gikb.gikbram;

import java.lang.reflect.*;
import java.net.*;
import java.sql.*;
import java.text.*;
import java.util.*;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;

import server.markhome.giai.v1_1.gikb.gikb.*;
import server.markhome.giai.v1_1.gikb.gikbobj.*;
import server.markhome.giai.v1_1.gikb.gikb.buff.*;
import server.markhome.giai.v1_1.gikb.gikbsaxloader.*;

//import server.markhome.giai.v1_1.gikb.gikbpub.buff.GiKbPubBuffFactoryService;

public class GiKbRamSchema
	extends GiKbBuffSchema
	implements IGiKbSchema
{
	protected short nextDefClassIdGenValue = 1;
	protected short nextRuleTypeIdGenValue = 1;
	protected short nextToolIdGenValue = 1;
	protected short nextToolSetIdGenValue = 1;
	protected long nextClusterIdGenValue = 1;
	protected long nextTenantIdGenValue = 1;


	public GiKbRamSchema() {
		super();
		tableCluster = new GiKbRamClusterTable( this );
		tableDefClass = new GiKbRamDefClassTable( this );
		tableGelBoilerplate = new GiKbRamGelBoilerplateTable( this );
		tableGelBuiltin = new GiKbRamGelBuiltinTable( this );
		tableGelCache = new GiKbRamGelCacheTable( this );
		tableGelCall = new GiKbRamGelCallTable( this );
		tableGelConstrain = new GiKbRamGelConstrainTable( this );
		tableGelCounter = new GiKbRamGelCounterTable( this );
		tableGelError = new GiKbRamGelErrorTable( this );
		tableGelExecutable = new GiKbRamGelExecutableTable( this );
		tableGelExpansion = new GiKbRamGelExpansionTable( this );
		tableGelInstruction = new GiKbRamGelInstructionTable( this );
		tableGelIterator = new GiKbRamGelIteratorTable( this );
		tableGelModifier = new GiKbRamGelModifierTable( this );
		tableGelPop = new GiKbRamGelPopTable( this );
		tableGelPrefixLine = new GiKbRamGelPrefixLineTable( this );
		tableGelReference = new GiKbRamGelReferenceTable( this );
		tableGelSequence = new GiKbRamGelSequenceTable( this );
		tableGelSpread = new GiKbRamGelSpreadTable( this );
		tableGelSwitch = new GiKbRamGelSwitchTable( this );
		tableGelSwitchLimb = new GiKbRamGelSwitchLimbTable( this );
		tableGenBind = new GiKbRamGenBindTable( this );
		tableGenFile = new GiKbRamGenFileTable( this );
		tableGenItem = new GiKbRamGenItemTable( this );
		tableGenIterator = new GiKbRamGenIteratorTable( this );
		tableGenReference = new GiKbRamGenReferenceTable( this );
		tableGenRule = new GiKbRamGenRuleTable( this );
		tableGenTrunc = new GiKbRamGenTruncTable( this );
		tableHostNode = new GiKbRamHostNodeTable( this );
		tableRuleCart = new GiKbRamRuleCartTable( this );
		tableRuleType = new GiKbRamRuleTypeTable( this );
		tableSecApp = new GiKbRamSecAppTable( this );
		tableSecDevice = new GiKbRamSecDeviceTable( this );
		tableSecForm = new GiKbRamSecFormTable( this );
		tableSecGroup = new GiKbRamSecGroupTable( this );
		tableSecGroupForm = new GiKbRamSecGroupFormTable( this );
		tableSecGrpInc = new GiKbRamSecGrpIncTable( this );
		tableSecGrpMemb = new GiKbRamSecGrpMembTable( this );
		tableSecSession = new GiKbRamSecSessionTable( this );
		tableSecUser = new GiKbRamSecUserTable( this );
		tableSysCluster = new GiKbRamSysClusterTable( this );
		tableTSecGroup = new GiKbRamTSecGroupTable( this );
		tableTSecGrpInc = new GiKbRamTSecGrpIncTable( this );
		tableTSecGrpMemb = new GiKbRamTSecGrpMembTable( this );
		tableTenant = new GiKbRamTenantTable( this );
		tableTool = new GiKbRamToolTable( this );
		tableToolSet = new GiKbRamToolSetTable( this );
	}

	@Override
	public IGiKbSchema newSchema() {
		throw new CFMustOverrideException( getClass(), "newSchema" );
	}

	@Override
	public short nextDefClassIdGen() {
		short next = nextDefClassIdGenValue++;
		return( next );
	}

	@Override
	public short nextRuleTypeIdGen() {
		short next = nextRuleTypeIdGenValue++;
		return( next );
	}

	@Override
	public short nextToolIdGen() {
		short next = nextToolIdGenValue++;
		return( next );
	}

	@Override
	public short nextToolSetIdGen() {
		short next = nextToolSetIdGenValue++;
		return( next );
	}

	@Override
	public long nextClusterIdGen() {
		long next = nextClusterIdGenValue++;
		return( next );
	}

	@Override
	public long nextTenantIdGen() {
		long next = nextTenantIdGenValue++;
		return( next );
	}

	@Override
	public UUID nextSecSessionIdGen() {
		UUID next = UUID.randomUUID();
		return( next );
	}

	@Override
	public UUID nextSecUserIdGen() {
		UUID next = UUID.randomUUID();
		return( next );
	}

	public String fileImport( GiKbAuthorization Authorization,
		String fileName,
		String fileContent )
	{
		final String S_ProcName = "fileImport";
		if( ( fileName == null ) || ( fileName.length() <= 0 ) ) {
			throw new CFNullArgumentException( getClass(),
				S_ProcName,
				1,
				"fileName" );
		}
		if( ( fileContent == null ) || ( fileContent.length() <= 0 ) ) {
			throw new CFNullArgumentException( getClass(),
				S_ProcName,
				2,
				"fileContent" );
		}

		GiKbSaxLoader saxLoader = new GiKbSaxLoader();
		IGiKbSchemaObj schemaObj = new GiKbSchemaObj();
		schemaObj.setGiKbBackingStore( this );
		saxLoader.setSchemaObj( schemaObj );
		IGiKbClusterObj useCluster = schemaObj.getClusterTableObj().readClusterByIdIdx( Authorization.getSecClusterId() );
		IGiKbTenantObj useTenant = schemaObj.getTenantTableObj().readTenantByIdIdx( Authorization.getSecTenantId() );
		CFCachedMessageLog runlog = new CFCachedMessageLog();
		saxLoader.setLog( runlog );
		saxLoader.setUseCluster( useCluster );
		saxLoader.setUseTenant( useTenant );
		saxLoader.parseStringContents( fileContent );
		String logFileContent = runlog.getCacheContents();
		if( logFileContent == null ) {
			logFileContent = "";
		}

		return( logFileContent );
	}

		
	@Override
	public void wireTableTableInstances() {
		if (tableCluster == null || !(tableCluster instanceof GiKbRamClusterTable)) {
			tableCluster = new GiKbRamClusterTable(this);
		}
		if (tableHostNode == null || !(tableHostNode instanceof GiKbRamHostNodeTable)) {
			tableHostNode = new GiKbRamHostNodeTable(this);
		}
		if (tableSecApp == null || !(tableSecApp instanceof GiKbRamSecAppTable)) {
			tableSecApp = new GiKbRamSecAppTable(this);
		}
		if (tableSecDevice == null || !(tableSecDevice instanceof GiKbRamSecDeviceTable)) {
			tableSecDevice = new GiKbRamSecDeviceTable(this);
		}
		if (tableSecForm == null || !(tableSecForm instanceof GiKbRamSecFormTable)) {
			tableSecForm = new GiKbRamSecFormTable(this);
		}
		if (tableSecGroup == null || !(tableSecGroup instanceof GiKbRamSecGroupTable)) {
			tableSecGroup = new GiKbRamSecGroupTable(this);
		}
		if (tableSecGroupForm == null || !(tableSecGroupForm instanceof GiKbRamSecGroupFormTable)) {
			tableSecGroupForm = new GiKbRamSecGroupFormTable(this);
		}
		if (tableSecGrpInc == null || !(tableSecGrpInc instanceof GiKbRamSecGrpIncTable)) {
			tableSecGrpInc = new GiKbRamSecGrpIncTable(this);
		}
		if (tableSecGrpMemb == null || !(tableSecGrpMemb instanceof GiKbRamSecGrpMembTable)) {
			tableSecGrpMemb = new GiKbRamSecGrpMembTable(this);
		}
		if (tableSecSession == null || !(tableSecSession instanceof GiKbRamSecSessionTable)) {
			tableSecSession = new GiKbRamSecSessionTable(this);
		}
		if (tableSecUser == null || !(tableSecUser instanceof GiKbRamSecUserTable)) {
			tableSecUser = new GiKbRamSecUserTable(this);
		}
		if (tableSysCluster == null || !(tableSysCluster instanceof GiKbRamSysClusterTable)) {
			tableSysCluster = new GiKbRamSysClusterTable(this);
		}
		if (tableTenant == null || !(tableTenant instanceof GiKbRamTenantTable)) {
			tableTenant = new GiKbRamTenantTable(this);
		}
		if (tableTSecGroup == null || !(tableTSecGroup instanceof GiKbRamTSecGroupTable)) {
			tableTSecGroup = new GiKbRamTSecGroupTable(this);
		}
		if (tableTSecGrpInc == null || !(tableTSecGrpInc instanceof GiKbRamTSecGrpIncTable)) {
			tableTSecGrpInc = new GiKbRamTSecGrpIncTable(this);
		}
		if (tableTSecGrpMemb == null || !(tableTSecGrpMemb instanceof GiKbRamTSecGrpMembTable)) {
			tableTSecGrpMemb = new GiKbRamTSecGrpMembTable(this);
		}
		if (tableDefClass == null || !(tableDefClass instanceof GiKbRamDefClassTable)) {
			tableDefClass = new GiKbRamDefClassTable(this);
		}
		if (tableGelCache == null || !(tableGelCache instanceof GiKbRamGelCacheTable)) {
			tableGelCache = new GiKbRamGelCacheTable(this);
		}
		if (tableGelInstruction == null || !(tableGelInstruction instanceof GiKbRamGelInstructionTable)) {
			tableGelInstruction = new GiKbRamGelInstructionTable(this);
		}
		if (tableGelIterator == null || !(tableGelIterator instanceof GiKbRamGelIteratorTable)) {
			tableGelIterator = new GiKbRamGelIteratorTable(this);
		}
		if (tableGelSpread == null || !(tableGelSpread instanceof GiKbRamGelSpreadTable)) {
			tableGelSpread = new GiKbRamGelSpreadTable(this);
		}
		if (tableGelPop == null || !(tableGelPop instanceof GiKbRamGelPopTable)) {
			tableGelPop = new GiKbRamGelPopTable(this);
		}
		if (tableGelPrefixLine == null || !(tableGelPrefixLine instanceof GiKbRamGelPrefixLineTable)) {
			tableGelPrefixLine = new GiKbRamGelPrefixLineTable(this);
		}
		if (tableGelReference == null || !(tableGelReference instanceof GiKbRamGelReferenceTable)) {
			tableGelReference = new GiKbRamGelReferenceTable(this);
		}
		if (tableGelCall == null || !(tableGelCall instanceof GiKbRamGelCallTable)) {
			tableGelCall = new GiKbRamGelCallTable(this);
		}
		if (tableGelSequence == null || !(tableGelSequence instanceof GiKbRamGelSequenceTable)) {
			tableGelSequence = new GiKbRamGelSequenceTable(this);
		}
		if (tableGelSwitch == null || !(tableGelSwitch instanceof GiKbRamGelSwitchTable)) {
			tableGelSwitch = new GiKbRamGelSwitchTable(this);
		}
		if (tableGelSwitchLimb == null || !(tableGelSwitchLimb instanceof GiKbRamGelSwitchLimbTable)) {
			tableGelSwitchLimb = new GiKbRamGelSwitchLimbTable(this);
		}
		if (tableGenItem == null || !(tableGenItem instanceof GiKbRamGenItemTable)) {
			tableGenItem = new GiKbRamGenItemTable(this);
		}
		if (tableGenIterator == null || !(tableGenIterator instanceof GiKbRamGenIteratorTable)) {
			tableGenIterator = new GiKbRamGenIteratorTable(this);
		}
		if (tableGenReference == null || !(tableGenReference instanceof GiKbRamGenReferenceTable)) {
			tableGenReference = new GiKbRamGenReferenceTable(this);
		}
		if (tableGenRule == null || !(tableGenRule instanceof GiKbRamGenRuleTable)) {
			tableGenRule = new GiKbRamGenRuleTable(this);
		}
		if (tableGenTrunc == null || !(tableGenTrunc instanceof GiKbRamGenTruncTable)) {
			tableGenTrunc = new GiKbRamGenTruncTable(this);
		}
		if (tableRuleCart == null || !(tableRuleCart instanceof GiKbRamRuleCartTable)) {
			tableRuleCart = new GiKbRamRuleCartTable(this);
		}
		if (tableRuleType == null || !(tableRuleType instanceof GiKbRamRuleTypeTable)) {
			tableRuleType = new GiKbRamRuleTypeTable(this);
		}
		if (tableTool == null || !(tableTool instanceof GiKbRamToolTable)) {
			tableTool = new GiKbRamToolTable(this);
		}
		if (tableToolSet == null || !(tableToolSet instanceof GiKbRamToolSetTable)) {
			tableToolSet = new GiKbRamToolSetTable(this);
		}
		if (tableGelBoilerplate == null || !(tableGelBoilerplate instanceof GiKbRamGelBoilerplateTable)) {
			tableGelBoilerplate = new GiKbRamGelBoilerplateTable(this);
		}
		if (tableGelError == null || !(tableGelError instanceof GiKbRamGelErrorTable)) {
			tableGelError = new GiKbRamGelErrorTable(this);
		}
		if (tableGelBuiltin == null || !(tableGelBuiltin instanceof GiKbRamGelBuiltinTable)) {
			tableGelBuiltin = new GiKbRamGelBuiltinTable(this);
		}
		if (tableGelConstrain == null || !(tableGelConstrain instanceof GiKbRamGelConstrainTable)) {
			tableGelConstrain = new GiKbRamGelConstrainTable(this);
		}
		if (tableGelCounter == null || !(tableGelCounter instanceof GiKbRamGelCounterTable)) {
			tableGelCounter = new GiKbRamGelCounterTable(this);
		}
		if (tableGelExecutable == null || !(tableGelExecutable instanceof GiKbRamGelExecutableTable)) {
			tableGelExecutable = new GiKbRamGelExecutableTable(this);
		}
		if (tableGelExpansion == null || !(tableGelExpansion instanceof GiKbRamGelExpansionTable)) {
			tableGelExpansion = new GiKbRamGelExpansionTable(this);
		}
		if (tableGelModifier == null || !(tableGelModifier instanceof GiKbRamGelModifierTable)) {
			tableGelModifier = new GiKbRamGelModifierTable(this);
		}
		if (tableGenBind == null || !(tableGenBind instanceof GiKbRamGenBindTable)) {
			tableGenBind = new GiKbRamGenBindTable(this);
		}
		if (tableGenFile == null || !(tableGenFile instanceof GiKbRamGenFileTable)) {
			tableGenFile = new GiKbRamGenFileTable(this);
		}
	}
}
