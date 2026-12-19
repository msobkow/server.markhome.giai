/*
 *	server.markhome.giai.v1_1.ycf - Guided Intelligence Architecture Implementation Yorkton Code Fractal 1.1.42
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *
 *	These files are part of the Guided Intelligence Architecture Implementation Project GiAI Yorkton Code Fractal 1.1.42 tool used to produce
 *	the data storage repositories that GiAI uses to track and manage world-state information.  The tool produces Java JDK 25 compatible source code
 *	with attention to the restrictions imposed by TeaVM to also produce support for JavaScript based clients.  This code base is a direct copy and refactor
 *	pass of the Alpha 20 202611290000 code that was released for Yorkton Code Fractal 2.13.42-alpha20-202611290000; only the names of the packages, directories,
 *	licensing, and virtually everything else has changed, but the essence of how the Fractal operates and provides its functionality is unchanged.  Once this version
 *	successfully runs the knowledge base and models for the GiAI 1.1 systems, Alpha 21 will be released based on this variant of the code, and the code under
 *	The github repository git://github.com/msobkow/server.markhome.giai.giaiycf will be decommissioned and no longer included in the line and source counts for
 *	the project.
 *
 *	The old 2.13 foundation library CFLib and its sub-packages becomes the foundation of the giai-v1_1-ycf-core Service interfaces and implementations; they are
 *	Licensed under the GNU Librery General Public License, Version 3.0 or later, or under a Commercial License purchased from Mark Stephen Sobkow by contacting
 *	him at mark.sobkow@gmai.com negotiating terms to cover your legal requirements for your product and tool development plans, arrange payment using Canadian
 *	legal currency transfer facilities, and receive your customized Commercial License granting permission to extend and enhance the GNU Library GPL 3.0 or
 *	later and GNU GPL 3.0 or later licensed code base.
 *
 *	Most other GiAI code is licensed under the GNU General Public License, Version 3.0 or later, or under a Commercial License purchesed from Mark Sobkow
 *	as described above, with the sole exception of the GiAISecure and GiAIInterNet Schema Definitions and their fractal and hand-written implementations,
 *	which are Licensed under the Apache 2.0 License, as they are used to form the foundations for code used to secure end development applications and systems
 *	according to national and local security considerations, and to access the InterNet according to any security restrictions required by the duly elected
 *	government of the nation in question and the implementation of the security considerations.
 *
 *	In the event that you purchase a Commercial Development License, your License will be terminated if your organization distributes the application
 *	source code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or
 *	if you violate International or Canadian Legal Restrictions on Software Development and Deployment.
 *
 *	In the event that you purchase a Commercial Distribution License, your License will be terminated if your oganization is rebranded, merged, or restructured.
 *
 *	In the event that you purchase a Transferrable Commercial License, your License is only terminated if your organization develops or produces illegal software
 *	tools and technologies according to International Treaty Law, or Laws of the Country of Canada, in accordance with the legal restrictions on Canadian
 *	Application Source Code Development, Deployment, and Distribution.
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
 *	You may obtain a copy of the Open Source Licenses supported at:
 *
    http://gnu.org/
    http://apache.org/
 *
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen
 *	Sobkow for a commercial license at mark.sobkow@gmail.com.
 *
 *	SPDX-License-Identifier: Apache-2.0-or-later
 *	SPDX-License-Identifier: LGPL-3.0-or-later
 *	SPDX-License-Identifier: GPL-3.0-or-later
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-development-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-deployment-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-distribution-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-transferrable-ethical-license
 */

package server.markhome.giai.v1_1.ycf.fcgenkbram;

import java.lang.reflect.*;
import java.net.*;
import java.sql.*;
import java.text.*;
import java.util.*;
import org.msscf.msscf.v2_13.cflib.CFLib.*;
import org.msscf.msscf.v2_13.cflib.CFLib.xml.*;
import org.msscf.msscf.v2_13.cfcore.CFGenKb.*;
import org.msscf.msscf.v2_13.cfcore.CFGenKbObj.*;

public class CFGenKbRamSchema
	extends CFGenKbSchema
	implements ICFGenKbSchema
{
		protected short nextDefClassIdGenValue = 1;
		protected short nextRuleTypeIdGenValue = 1;
		protected short nextToolIdGenValue = 1;
		protected short nextToolSetIdGenValue = 1;
		protected long nextClusterIdGenValue = 1;
		protected long nextTenantIdGenValue = 1;


	public CFGenKbRamSchema() {
		super();
		tableCluster = new CFGenKbRamClusterTable( this );
		tableDefClass = new CFGenKbRamDefClassTable( this );
		tableGelBoilerplate = new CFGenKbRamGelBoilerplateTable( this );
		tableGelBuiltin = new CFGenKbRamGelBuiltinTable( this );
		tableGelCache = new CFGenKbRamGelCacheTable( this );
		tableGelCall = new CFGenKbRamGelCallTable( this );
		tableGelConstrain = new CFGenKbRamGelConstrainTable( this );
		tableGelCounter = new CFGenKbRamGelCounterTable( this );
		tableGelError = new CFGenKbRamGelErrorTable( this );
		tableGelExecutable = new CFGenKbRamGelExecutableTable( this );
		tableGelExpansion = new CFGenKbRamGelExpansionTable( this );
		tableGelInstruction = new CFGenKbRamGelInstructionTable( this );
		tableGelIterator = new CFGenKbRamGelIteratorTable( this );
		tableGelModifier = new CFGenKbRamGelModifierTable( this );
		tableGelPop = new CFGenKbRamGelPopTable( this );
		tableGelPushContext = new CFGenKbRamGelPushContextTable( this );
		tableGelPopContext = new CFGenKbRamGelPopContextTable( this );
		tableGelPrefixLine = new CFGenKbRamGelPrefixLineTable( this );
		tableGelReference = new CFGenKbRamGelReferenceTable( this );
		tableGelSequence = new CFGenKbRamGelSequenceTable( this );
		tableGelSpread = new CFGenKbRamGelSpreadTable( this );
		tableGelSwitch = new CFGenKbRamGelSwitchTable( this );
		tableGelSwitchLimb = new CFGenKbRamGelSwitchLimbTable( this );
		tableGenBind = new CFGenKbRamGenBindTable( this );
		tableGenFile = new CFGenKbRamGenFileTable( this );
		tableGenItem = new CFGenKbRamGenItemTable( this );
		tableGenIterator = new CFGenKbRamGenIteratorTable( this );
		tableGenReference = new CFGenKbRamGenReferenceTable( this );
		tableGenRule = new CFGenKbRamGenRuleTable( this );
		tableGenTrunc = new CFGenKbRamGenTruncTable( this );
		tableHostNode = new CFGenKbRamHostNodeTable( this );
		tableRuleCart = new CFGenKbRamRuleCartTable( this );
		tableRuleType = new CFGenKbRamRuleTypeTable( this );
		tableSecApp = new CFGenKbRamSecAppTable( this );
		tableSecDevice = new CFGenKbRamSecDeviceTable( this );
		tableSecForm = new CFGenKbRamSecFormTable( this );
		tableSecGroup = new CFGenKbRamSecGroupTable( this );
		tableSecGroupForm = new CFGenKbRamSecGroupFormTable( this );
		tableSecGrpInc = new CFGenKbRamSecGrpIncTable( this );
		tableSecGrpMemb = new CFGenKbRamSecGrpMembTable( this );
		tableSecSession = new CFGenKbRamSecSessionTable( this );
		tableSecUser = new CFGenKbRamSecUserTable( this );
		tableSysCluster = new CFGenKbRamSysClusterTable( this );
		tableTSecGroup = new CFGenKbRamTSecGroupTable( this );
		tableTSecGrpInc = new CFGenKbRamTSecGrpIncTable( this );
		tableTSecGrpMemb = new CFGenKbRamTSecGrpMembTable( this );
		tableTenant = new CFGenKbRamTenantTable( this );
		tableTool = new CFGenKbRamToolTable( this );
		tableToolSet = new CFGenKbRamToolSetTable( this );
	}

	protected boolean sessConnected = false;

	public boolean isConnected() {
		return( sessConnected );
	}

	public boolean connect() {
		if( sessConnected ) {
			return( false );
		}
		else {
			sessConnected = true;
			tranOpen = false;
			return( true );
		}
	}

	public boolean connect( String username, String password ) {
		final String S_ProcName = "connect";
		if( ( username == null ) || ( username.length() <= 0 ) ) {
			throw new CFLibNullArgumentException( getClass(),
				S_ProcName,
				1,
				"username" );
		}
		if( password == null ) {
			throw new CFLibNullArgumentException( getClass(),
				S_ProcName,
				2,
				"password" );
		}
		if( ! username.equals( "system" ) ) {
			throw new CFLibRuntimeException( getClass(),
				S_ProcName,
				"Only 'system' is authorized to use a RAM database" );
		}
		if( sessConnected ) {
			return( false );
		}
		else {
			sessConnected = true;
			tranOpen = false;
			return( true );
		}
	}

	public boolean connect( String loginId, String password, String clusterName, String tenantName ) {
		final String S_ProcName = "connect";
		if( ( loginId == null ) || ( loginId.length() <= 0 ) ) {
			throw new CFLibNullArgumentException( getClass(),
				S_ProcName,
				1,
				"loginId" );
		}
		if( password == null ) {
			throw new CFLibNullArgumentException( getClass(),
				S_ProcName,
				2,
				"password" );
		}
		if( clusterName == null ) {
			throw new CFLibNullArgumentException( getClass(),
				S_ProcName,
				3,
				"clusterName" );
		}
		if( tenantName == null ) {
			throw new CFLibNullArgumentException( getClass(),
				S_ProcName,
				4,
				"tenantName" );
		}
		if( ! loginId.equals( "system" ) ) {
			throw new CFLibRuntimeException( getClass(),
				S_ProcName,
				"Only 'system' is authorized to use a RAM database" );
		}
		if( ! clusterName.equals( "system" ) ) {
			throw new CFLibRuntimeException( getClass(),
				S_ProcName,
				"Only the 'system' Cluster is authorized to use a RAM database" );
		}
		if( ! tenantName.equals( "system" ) ) {
			throw new CFLibRuntimeException( getClass(),
				S_ProcName,
				"Only the 'system' Tenant is authorized to use a RAM database" );
		}
		if( sessConnected ) {
			return( false );
		}
		else {
			sessConnected = true;
			tranOpen = false;
			return( true );
		}
	}

	public void disconnect( boolean doCommit ) {
		tranOpen = false;
		sessConnected = false;
	}

	//	Transactions are not supported, so pretend there is always one open

	protected boolean tranOpen = false;

	public boolean isTransactionOpen() {
		return( tranOpen );
	}

	public boolean beginTransaction() {
		if( tranOpen ) {
			return( false );
		}
		tranOpen = true;
		return( true );
	}

	public void commit() {
		tranOpen = false;
	}

	public void rollback() {
		tranOpen = false;
	}

	public ICFGenKbSchema newSchema() {
		throw new CFLibMustOverrideException( getClass(), "newSchema" );
	}

	public short nextDefClassIdGen() {
		short next = nextDefClassIdGenValue++;
		return( next );
	}

	public short nextRuleTypeIdGen() {
		short next = nextRuleTypeIdGenValue++;
		return( next );
	}

	public short nextToolIdGen() {
		short next = nextToolIdGenValue++;
		return( next );
	}

	public short nextToolSetIdGen() {
		short next = nextToolSetIdGenValue++;
		return( next );
	}

	public long nextClusterIdGen() {
		long next = nextClusterIdGenValue++;
		return( next );
	}

	public long nextTenantIdGen() {
		long next = nextTenantIdGenValue++;
		return( next );
	}

	public UUID nextSecSessionIdGen() {
		UUID next = UUID.randomUUID();
		return( next );
	}

	public UUID nextSecUserIdGen() {
		UUID next = UUID.randomUUID();
		return( next );
	}

	public void releasePreparedStatements() {
	}
}fcgenkbram;
