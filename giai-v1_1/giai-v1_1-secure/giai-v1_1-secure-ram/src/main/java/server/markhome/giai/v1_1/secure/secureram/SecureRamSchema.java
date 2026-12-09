// Description: Java 25 implementation of an in-memory RAM Secure schema.

/*
 *	com.tournamenthouse.mms.MovMemSys
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Tournamenthouse International Movement Memory System (MMS) 1.1
 *	
 *	This file and related directories are part of The Tournamenthouse International
 *	Movement Memory System, Version 1.1.
 *	
 *	This file and related directories consist of proprietary software copyright
 *	and owned by Robert Pomedli of Tournamenthouse.com headquartered in Orleans,
 *	Ontario, Canada, and produced in accordance with Canadian Legal requirements.
 *	
 *	All rights reserved. You may not possess, review, reference, or use this
 *	file or the subdirectories below unless authorized in writing by Robert Pomedli.
 *	
 *	Unless required by applicable law or agreed to in writing, software
 *	distributed under the License is distributed on an "AS IS" BASIS,
 *	WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied,
 *	unless required by the Canadian Legal System or international Treaties that
 *	Canada has signed on to.
 *	
 *	See the License for the specific language governing permissions and
 *	limitations under the License.
 *	
 *	This project incorporates and requires the giai-core 1.1 services from Mark
 *	Stephen Sobkow's projects:
 *	
 *		git clone git://github.com/msobkow/server.markhome.giai.giai-core.git
 *	
 *	Tournamenthouse International and Robert Pomedli are granted a Commercial Distribution
 *	License for giai-core by Mark Stephen Sobkow effective 2026-12-01T00:00:00Z as described
 *	by the sample license included with this project source, allowing them to distribute
 *	modified versions of the giai-core source code if they so require.
 *	
 */

package server.markhome.giai.v1_1.secure.secureram;

import java.lang.reflect.*;
import java.net.*;
import java.sql.*;
import java.text.*;
import java.util.*;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;

import server.markhome.giai.v1_1.secure.secure.*;
import server.markhome.giai.v1_1.secure.secureobj.*;
import server.markhome.giai.v1_1.secure.secure.buff.*;
import server.markhome.giai.v1_1.secure.securesaxloader.*;

import server.markhome.giai.v1_1.secure.secure.buff.SecureBuffSchema;
import server.markhome.giai.v1_1.secure.secure.buff.SecureBuffFactoryService;
import server.markhome.giai.v1_1.internet.internet.buff.InterNetBuffSchema;
import server.markhome.giai.v1_1.internet.internet.buff.InterNetBuffFactoryService;
//import server.markhome.giai.v1_1.secure.securepub.buff.SecurePubBuffFactoryService;

public class SecureRamSchema
	extends SecureBuffSchema
	implements ISecureSchema
{
	protected short nextISOCcyIdGenValue = 1;
	protected short nextISOCtryIdGenValue = 1;
	protected short nextISOLangIdGenValue = 1;
	protected short nextISOTZoneIdGenValue = 1;
	protected int nextTableInfoIdGenValue = 1;


	public SecureRamSchema() {
		super();
		tableCluster = new SecureRamClusterTable( this );
		tableISOCcy = new SecureRamISOCcyTable( this );
		tableISOCtry = new SecureRamISOCtryTable( this );
		tableISOCtryCcy = new SecureRamISOCtryCcyTable( this );
		tableISOCtryLang = new SecureRamISOCtryLangTable( this );
		tableISOLang = new SecureRamISOLangTable( this );
		tableISOTZone = new SecureRamISOTZoneTable( this );
		tableSecClusGrp = new SecureRamSecClusGrpTable( this );
		tableSecClusGrpMemb = new SecureRamSecClusGrpMembTable( this );
		tableSecClusRole = new SecureRamSecClusRoleTable( this );
		tableSecClusRoleMemb = new SecureRamSecClusRoleMembTable( this );
		tableSecSession = new SecureRamSecSessionTable( this );
		tableSecSysGrp = new SecureRamSecSysGrpTable( this );
		tableSecSysGrpInc = new SecureRamSecSysGrpIncTable( this );
		tableSecSysGrpMemb = new SecureRamSecSysGrpMembTable( this );
		tableSecSysRole = new SecureRamSecSysRoleTable( this );
		tableSecSysRoleEnables = new SecureRamSecSysRoleEnablesTable( this );
		tableSecSysRoleMemb = new SecureRamSecSysRoleMembTable( this );
		tableSecTentGrp = new SecureRamSecTentGrpTable( this );
		tableSecTentGrpMemb = new SecureRamSecTentGrpMembTable( this );
		tableSecTentRole = new SecureRamSecTentRoleTable( this );
		tableSecTentRoleMemb = new SecureRamSecTentRoleMembTable( this );
		tableSecUser = new SecureRamSecUserTable( this );
		tableSecUserEMConf = new SecureRamSecUserEMConfTable( this );
		tableSecUserPWHistory = new SecureRamSecUserPWHistoryTable( this );
		tableSecUserPWReset = new SecureRamSecUserPWResetTable( this );
		tableSecUserPassword = new SecureRamSecUserPasswordTable( this );
		tableSysCluster = new SecureRamSysClusterTable( this );
		tableTableInfo = new SecureRamTableInfoTable( this );
		tableTenant = new SecureRamTenantTable( this );
	}

	@Override
	public ISecureSchema newSchema() {
		throw new CFMustOverrideException( getClass(), "newSchema" );
	}

	@Override
	public short nextISOCcyIdGen() {
		short next = nextISOCcyIdGenValue++;
		return( next );
	}

	@Override
	public short nextISOCtryIdGen() {
		short next = nextISOCtryIdGenValue++;
		return( next );
	}

	@Override
	public short nextISOLangIdGen() {
		short next = nextISOLangIdGenValue++;
		return( next );
	}

	@Override
	public short nextISOTZoneIdGen() {
		short next = nextISOTZoneIdGenValue++;
		return( next );
	}

	@Override
	public int nextTableInfoIdGen() {
		int next = nextTableInfoIdGenValue++;
		return( next );
	}

	@Override
	public CFDbKeyHash384 nextClusterIdGen() {
		CFDbKeyHash384 retval = new CFDbKeyHash384(0);
		return( retval );
	}

	@Override
	public CFDbKeyHash384 nextSecSessionIdGen() {
		CFDbKeyHash384 retval = new CFDbKeyHash384(0);
		return( retval );
	}

	@Override
	public CFDbKeyHash384 nextSecUserIdGen() {
		CFDbKeyHash384 retval = new CFDbKeyHash384(0);
		return( retval );
	}

	@Override
	public CFDbKeyHash384 nextTenantIdGen() {
		CFDbKeyHash384 retval = new CFDbKeyHash384(0);
		return( retval );
	}

	@Override
	public CFDbKeyHash384 nextSecSysGrpIdGen() {
		CFDbKeyHash384 retval = new CFDbKeyHash384(0);
		return( retval );
	}

	@Override
	public CFDbKeyHash384 nextSecClusGrpIdGen() {
		CFDbKeyHash384 retval = new CFDbKeyHash384(0);
		return( retval );
	}

	@Override
	public CFDbKeyHash384 nextSecClusRoleIdGen() {
		CFDbKeyHash384 retval = new CFDbKeyHash384(0);
		return( retval );
	}

	@Override
	public CFDbKeyHash384 nextSecTentGrpIdGen() {
		CFDbKeyHash384 retval = new CFDbKeyHash384(0);
		return( retval );
	}

	@Override
	public CFDbKeyHash384 nextSecTentRoleIdGen() {
		CFDbKeyHash384 retval = new CFDbKeyHash384(0);
		return( retval );
	}

	public String fileImport( SecureAuthorization Authorization,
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

		SecureSaxLoader saxLoader = new SecureSaxLoader();
		ISecureSchemaObj schemaObj = new SecureSchemaObj();
		schemaObj.setSecureBackingStore( this );
		saxLoader.setSchemaObj( schemaObj );
		ISecureClusterObj useCluster = schemaObj.getClusterTableObj().readClusterByIdIdx( Authorization.getSecClusterId() );
		ISecureTenantObj useTenant = schemaObj.getTenantTableObj().readTenantByIdIdx( Authorization.getSecTenantId() );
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
		if (tableCluster == null || !(tableCluster instanceof SecureRamClusterTable)) {
			tableCluster = new SecureRamClusterTable(this);
		}
		if (tableTenant == null || !(tableTenant instanceof SecureRamTenantTable)) {
			tableTenant = new SecureRamTenantTable(this);
		}
		if (tableTableInfo == null || !(tableTableInfo instanceof SecureRamTableInfoTable)) {
			tableTableInfo = new SecureRamTableInfoTable(this);
		}
		if (tableISOCcy == null || !(tableISOCcy instanceof SecureRamISOCcyTable)) {
			tableISOCcy = new SecureRamISOCcyTable(this);
		}
		if (tableISOCtry == null || !(tableISOCtry instanceof SecureRamISOCtryTable)) {
			tableISOCtry = new SecureRamISOCtryTable(this);
		}
		if (tableISOCtryCcy == null || !(tableISOCtryCcy instanceof SecureRamISOCtryCcyTable)) {
			tableISOCtryCcy = new SecureRamISOCtryCcyTable(this);
		}
		if (tableISOCtryLang == null || !(tableISOCtryLang instanceof SecureRamISOCtryLangTable)) {
			tableISOCtryLang = new SecureRamISOCtryLangTable(this);
		}
		if (tableISOLang == null || !(tableISOLang instanceof SecureRamISOLangTable)) {
			tableISOLang = new SecureRamISOLangTable(this);
		}
		if (tableISOTZone == null || !(tableISOTZone instanceof SecureRamISOTZoneTable)) {
			tableISOTZone = new SecureRamISOTZoneTable(this);
		}
		if (tableSecUser == null || !(tableSecUser instanceof SecureRamSecUserTable)) {
			tableSecUser = new SecureRamSecUserTable(this);
		}
		if (tableSecUserPassword == null || !(tableSecUserPassword instanceof SecureRamSecUserPasswordTable)) {
			tableSecUserPassword = new SecureRamSecUserPasswordTable(this);
		}
		if (tableSecUserEMConf == null || !(tableSecUserEMConf instanceof SecureRamSecUserEMConfTable)) {
			tableSecUserEMConf = new SecureRamSecUserEMConfTable(this);
		}
		if (tableSecUserPWReset == null || !(tableSecUserPWReset instanceof SecureRamSecUserPWResetTable)) {
			tableSecUserPWReset = new SecureRamSecUserPWResetTable(this);
		}
		if (tableSecUserPWHistory == null || !(tableSecUserPWHistory instanceof SecureRamSecUserPWHistoryTable)) {
			tableSecUserPWHistory = new SecureRamSecUserPWHistoryTable(this);
		}
		if (tableSecSysGrp == null || !(tableSecSysGrp instanceof SecureRamSecSysGrpTable)) {
			tableSecSysGrp = new SecureRamSecSysGrpTable(this);
		}
		if (tableSecSysGrpInc == null || !(tableSecSysGrpInc instanceof SecureRamSecSysGrpIncTable)) {
			tableSecSysGrpInc = new SecureRamSecSysGrpIncTable(this);
		}
		if (tableSecSysGrpMemb == null || !(tableSecSysGrpMemb instanceof SecureRamSecSysGrpMembTable)) {
			tableSecSysGrpMemb = new SecureRamSecSysGrpMembTable(this);
		}
		if (tableSecClusGrp == null || !(tableSecClusGrp instanceof SecureRamSecClusGrpTable)) {
			tableSecClusGrp = new SecureRamSecClusGrpTable(this);
		}
		if (tableSecClusGrpMemb == null || !(tableSecClusGrpMemb instanceof SecureRamSecClusGrpMembTable)) {
			tableSecClusGrpMemb = new SecureRamSecClusGrpMembTable(this);
		}
		if (tableSecTentGrp == null || !(tableSecTentGrp instanceof SecureRamSecTentGrpTable)) {
			tableSecTentGrp = new SecureRamSecTentGrpTable(this);
		}
		if (tableSecTentGrpMemb == null || !(tableSecTentGrpMemb instanceof SecureRamSecTentGrpMembTable)) {
			tableSecTentGrpMemb = new SecureRamSecTentGrpMembTable(this);
		}
		if (tableSecSysRole == null || !(tableSecSysRole instanceof SecureRamSecSysRoleTable)) {
			tableSecSysRole = new SecureRamSecSysRoleTable(this);
		}
		if (tableSecSysRoleEnables == null || !(tableSecSysRoleEnables instanceof SecureRamSecSysRoleEnablesTable)) {
			tableSecSysRoleEnables = new SecureRamSecSysRoleEnablesTable(this);
		}
		if (tableSecSysRoleMemb == null || !(tableSecSysRoleMemb instanceof SecureRamSecSysRoleMembTable)) {
			tableSecSysRoleMemb = new SecureRamSecSysRoleMembTable(this);
		}
		if (tableSecClusRole == null || !(tableSecClusRole instanceof SecureRamSecClusRoleTable)) {
			tableSecClusRole = new SecureRamSecClusRoleTable(this);
		}
		if (tableSecClusRoleMemb == null || !(tableSecClusRoleMemb instanceof SecureRamSecClusRoleMembTable)) {
			tableSecClusRoleMemb = new SecureRamSecClusRoleMembTable(this);
		}
		if (tableSecTentRole == null || !(tableSecTentRole instanceof SecureRamSecTentRoleTable)) {
			tableSecTentRole = new SecureRamSecTentRoleTable(this);
		}
		if (tableSecTentRoleMemb == null || !(tableSecTentRoleMemb instanceof SecureRamSecTentRoleMembTable)) {
			tableSecTentRoleMemb = new SecureRamSecTentRoleMembTable(this);
		}
		if (tableSecSession == null || !(tableSecSession instanceof SecureRamSecSessionTable)) {
			tableSecSession = new SecureRamSecSessionTable(this);
		}
		if (tableSysCluster == null || !(tableSysCluster instanceof SecureRamSysClusterTable)) {
			tableSysCluster = new SecureRamSysClusterTable(this);
		}
	}
}
