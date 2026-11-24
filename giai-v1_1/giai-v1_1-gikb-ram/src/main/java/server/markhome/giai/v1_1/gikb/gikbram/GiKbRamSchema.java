// Description: Java 25 implementation of an in-memory RAM GiKb schema.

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
