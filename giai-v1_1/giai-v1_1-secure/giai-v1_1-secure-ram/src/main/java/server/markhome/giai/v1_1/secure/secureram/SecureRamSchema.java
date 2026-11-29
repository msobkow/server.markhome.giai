// Description: Java 25 implementation of an in-memory RAM Secure schema.

/*
 *	server.markhome.giai.BusModel
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	server.markhome.giai.busmodel - Guided Intelligence Architecture Implementation v1.1.42 BusModel - Business Model
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *	
 *	Licensed under the GNU General Public License, Version 3.0 or later with classpath exception, or under a Commercial License
 *	purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal
 *	requirements for your product and tool development plans, arrange payment using Canadian legal currency transfer facilities,
 *	and receive your customized Commercial License granting permission to extend and enhance the GNU GPL 3.0 or later licensed
 *	code base that comprises the Guided Intelligence Business Model definition and implementation.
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
	public CFDbKeyHash256 nextClusterIdGen() {
		CFDbKeyHash256 retval = new CFDbKeyHash256(0);
		return( retval );
	}

	@Override
	public CFDbKeyHash256 nextSecSessionIdGen() {
		CFDbKeyHash256 retval = new CFDbKeyHash256(0);
		return( retval );
	}

	@Override
	public CFDbKeyHash256 nextSecUserIdGen() {
		CFDbKeyHash256 retval = new CFDbKeyHash256(0);
		return( retval );
	}

	@Override
	public CFDbKeyHash256 nextTenantIdGen() {
		CFDbKeyHash256 retval = new CFDbKeyHash256(0);
		return( retval );
	}

	@Override
	public CFDbKeyHash256 nextSecSysGrpIdGen() {
		CFDbKeyHash256 retval = new CFDbKeyHash256(0);
		return( retval );
	}

	@Override
	public CFDbKeyHash256 nextSecClusGrpIdGen() {
		CFDbKeyHash256 retval = new CFDbKeyHash256(0);
		return( retval );
	}

	@Override
	public CFDbKeyHash256 nextSecClusRoleIdGen() {
		CFDbKeyHash256 retval = new CFDbKeyHash256(0);
		return( retval );
	}

	@Override
	public CFDbKeyHash256 nextSecTentGrpIdGen() {
		CFDbKeyHash256 retval = new CFDbKeyHash256(0);
		return( retval );
	}

	@Override
	public CFDbKeyHash256 nextSecTentRoleIdGen() {
		CFDbKeyHash256 retval = new CFDbKeyHash256(0);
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
