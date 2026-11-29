// Description: Java 25 Schema Object implementation for GiKb.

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

package server.markhome.giai.v1_1.gikb.gikbobj;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.giai.v1_1.gikb.gikbpub.*;
import server.markhome.giai.v1_1.gikb.gikbprot.*;
import server.markhome.giai.v1_1.gikb.gikb.*;
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;
import server.markhome.giai.v1_1.gikb.gikbprotobj.*;

public class GiKbSchemaObj
	implements IGiKbSchemaObj
{
	public static final String SCHEMA_NAME = IGiKbSchema.SCHEMA_NAME;
	public static final String SCHEMA_DBNAME = IGiKbSchema.DBSCHEMA_NAME;
	protected IGiKbAuthorization authorization = null;
	protected String secClusterName = "system";
	protected String secTenantName = "system";
	protected String secUserName = "system";
	protected IGiKbClusterObj secCluster = null;
	protected CFDbKeyHash256 secClusterId = null;
	protected IGiKbTenantObj secTenant = null;
	protected CFDbKeyHash256 secTenantId = null;
	protected IGiKbSecUserObj secUser = null;
	protected CFDbKeyHash256 secSessionUserId = null;
	protected IGiKbSecSessionObj secSession = null;
	protected CFDbKeyHash256 secSessionSessionId = null;
	protected String schemaDbName = SCHEMA_DBNAME;
	protected String lowerDbSchemaName = SCHEMA_DBNAME.toLowerCase();

	protected IGiKbSchema gikbBackingStore;
	protected IGiKbClusterTableObj clusterTableObj;
	protected IGiKbDefClassTableObj defClassTableObj;
	protected IGiKbGelBoilerplateTableObj gelBoilerplateTableObj;
	protected IGiKbGelBuiltinTableObj gelBuiltinTableObj;
	protected IGiKbGelCacheTableObj gelCacheTableObj;
	protected IGiKbGelCallTableObj gelCallTableObj;
	protected IGiKbGelConstrainTableObj gelConstrainTableObj;
	protected IGiKbGelCounterTableObj gelCounterTableObj;
	protected IGiKbGelErrorTableObj gelErrorTableObj;
	protected IGiKbGelExecutableTableObj gelExecutableTableObj;
	protected IGiKbGelExpansionTableObj gelExpansionTableObj;
	protected IGiKbGelInstructionTableObj gelInstructionTableObj;
	protected IGiKbGelIteratorTableObj gelIteratorTableObj;
	protected IGiKbGelModifierTableObj gelModifierTableObj;
	protected IGiKbGelPopTableObj gelPopTableObj;
	protected IGiKbGelPrefixLineTableObj gelPrefixLineTableObj;
	protected IGiKbGelReferenceTableObj gelReferenceTableObj;
	protected IGiKbGelSequenceTableObj gelSequenceTableObj;
	protected IGiKbGelSpreadTableObj gelSpreadTableObj;
	protected IGiKbGelSwitchTableObj gelSwitchTableObj;
	protected IGiKbGelSwitchLimbTableObj gelSwitchLimbTableObj;
	protected IGiKbGenBindTableObj genBindTableObj;
	protected IGiKbGenFileTableObj genFileTableObj;
	protected IGiKbGenItemTableObj genItemTableObj;
	protected IGiKbGenIteratorTableObj genIteratorTableObj;
	protected IGiKbGenReferenceTableObj genReferenceTableObj;
	protected IGiKbGenRuleTableObj genRuleTableObj;
	protected IGiKbGenTruncTableObj genTruncTableObj;
	protected IGiKbHostNodeTableObj hostNodeTableObj;
	protected IGiKbRuleCartTableObj ruleCartTableObj;
	protected IGiKbRuleTypeTableObj ruleTypeTableObj;
	protected IGiKbSecAppTableObj secAppTableObj;
	protected IGiKbSecDeviceTableObj secDeviceTableObj;
	protected IGiKbSecFormTableObj secFormTableObj;
	protected IGiKbSecGroupTableObj secGroupTableObj;
	protected IGiKbSecGroupFormTableObj secGroupFormTableObj;
	protected IGiKbSecGrpIncTableObj secGrpIncTableObj;
	protected IGiKbSecGrpMembTableObj secGrpMembTableObj;
	protected IGiKbSecSessionTableObj secSessionTableObj;
	protected IGiKbSecUserTableObj secUserTableObj;
	protected IGiKbSysClusterTableObj sysClusterTableObj;
	protected IGiKbTSecGroupTableObj tSecGroupTableObj;
	protected IGiKbTSecGrpIncTableObj tSecGrpIncTableObj;
	protected IGiKbTSecGrpMembTableObj tSecGrpMembTableObj;
	protected IGiKbTenantTableObj tenantTableObj;
	protected IGiKbToolTableObj toolTableObj;
	protected IGiKbToolSetTableObj toolSetTableObj;

	public GiKbSchemaObj() {

		gikbBackingStore = null;
		clusterTableObj = new GiKbClusterTableObj( this );
		defClassTableObj = new GiKbDefClassTableObj( this );
		gelBoilerplateTableObj = new GiKbGelBoilerplateTableObj( this );
		gelBuiltinTableObj = new GiKbGelBuiltinTableObj( this );
		gelCacheTableObj = new GiKbGelCacheTableObj( this );
		gelCallTableObj = new GiKbGelCallTableObj( this );
		gelConstrainTableObj = new GiKbGelConstrainTableObj( this );
		gelCounterTableObj = new GiKbGelCounterTableObj( this );
		gelErrorTableObj = new GiKbGelErrorTableObj( this );
		gelExecutableTableObj = new GiKbGelExecutableTableObj( this );
		gelExpansionTableObj = new GiKbGelExpansionTableObj( this );
		gelInstructionTableObj = new GiKbGelInstructionTableObj( this );
		gelIteratorTableObj = new GiKbGelIteratorTableObj( this );
		gelModifierTableObj = new GiKbGelModifierTableObj( this );
		gelPopTableObj = new GiKbGelPopTableObj( this );
		gelPrefixLineTableObj = new GiKbGelPrefixLineTableObj( this );
		gelReferenceTableObj = new GiKbGelReferenceTableObj( this );
		gelSequenceTableObj = new GiKbGelSequenceTableObj( this );
		gelSpreadTableObj = new GiKbGelSpreadTableObj( this );
		gelSwitchTableObj = new GiKbGelSwitchTableObj( this );
		gelSwitchLimbTableObj = new GiKbGelSwitchLimbTableObj( this );
		genBindTableObj = new GiKbGenBindTableObj( this );
		genFileTableObj = new GiKbGenFileTableObj( this );
		genItemTableObj = new GiKbGenItemTableObj( this );
		genIteratorTableObj = new GiKbGenIteratorTableObj( this );
		genReferenceTableObj = new GiKbGenReferenceTableObj( this );
		genRuleTableObj = new GiKbGenRuleTableObj( this );
		genTruncTableObj = new GiKbGenTruncTableObj( this );
		hostNodeTableObj = new GiKbHostNodeTableObj( this );
		ruleCartTableObj = new GiKbRuleCartTableObj( this );
		ruleTypeTableObj = new GiKbRuleTypeTableObj( this );
		secAppTableObj = new GiKbSecAppTableObj( this );
		secDeviceTableObj = new GiKbSecDeviceTableObj( this );
		secFormTableObj = new GiKbSecFormTableObj( this );
		secGroupTableObj = new GiKbSecGroupTableObj( this );
		secGroupFormTableObj = new GiKbSecGroupFormTableObj( this );
		secGrpIncTableObj = new GiKbSecGrpIncTableObj( this );
		secGrpMembTableObj = new GiKbSecGrpMembTableObj( this );
		secSessionTableObj = new GiKbSecSessionTableObj( this );
		secUserTableObj = new GiKbSecUserTableObj( this );
		sysClusterTableObj = new GiKbSysClusterTableObj( this );
		tSecGroupTableObj = new GiKbTSecGroupTableObj( this );
		tSecGrpIncTableObj = new GiKbTSecGrpIncTableObj( this );
		tSecGrpMembTableObj = new GiKbTSecGrpMembTableObj( this );
		tenantTableObj = new GiKbTenantTableObj( this );
		toolTableObj = new GiKbToolTableObj( this );
		toolSetTableObj = new GiKbToolSetTableObj( this );
		}

	public void setSecClusterName( String value ) {
		if( ( value == null ) || ( value.length() <= 0 ) ) {
			throw new CFNullArgumentException( getClass(),
				"setClusterName",
				1,
				"value" );
		}
		secClusterName = value;
		secCluster = null;
	}

	public String getSecClusterName() {
		return( secClusterName );
	}

	public IGiKbClusterObj getSecCluster() {
		if( secCluster == null ) {
			if( authorization != null ) {
				secCluster = getClusterTableObj().readClusterByIdIdx( authorization.getSecClusterId() );
			}
			else {
				secCluster = getClusterTableObj().readClusterByUDomNameIdx( secClusterName );
				if( secCluster == null && secClusterId != null && !secClusterId.isNull() ) {
					secCluster = getClusterTableObj().readClusterByIdIdx( secClusterId );
				}
			}
			if( secCluster != null ) {
				secClusterName = secCluster.getRequiredFullDomName();
				secClusterId = secCluster.getRequiredId();
				if( authorization != null ) {
					authorization.setSecCluster( secCluster );
				}
			}
		}
		return( secCluster );
	}

	public void setSecCluster( IGiKbClusterObj value ) {
		secCluster = value;
		if( secCluster == null ) {
			return;
		}
		secClusterId = secCluster.getRequiredId();
		secClusterName = secCluster.getRequiredFullDomName();
		if( authorization != null ) {
			authorization.setSecCluster( secCluster );
		}
	}

	public CFDbKeyHash256 getSecClusterId() {
		return( secClusterId );
	}

	public void setSecTenantName( String value ) {
		if( ( value == null ) || ( value.length() <= 0 ) ) {
			throw new CFNullArgumentException( getClass(),
				"setTenantName",
				1,
				"value" );
		}
		secTenantName = value;
		secTenant = null;
	}

	public String getSecTenantName() {
		return( secTenantName );
	}

	public IGiKbTenantObj getSecTenant() {
		if( secTenant == null ) {
			if( authorization != null ) {
				secTenant = getTenantTableObj().readTenantByIdIdx( authorization.getSecTenantId() );
			}
			else {
				secTenant = getTenantTableObj().readTenantByUNameIdx( getSecCluster().getRequiredId(), secTenantName );
				if( ( secTenant == null && secTenantId != null && !secTenantId.isNull() ) ) {
					secTenant = getTenantTableObj().readTenantByIdIdx( secTenantId );
				}
			}
			if( secTenant != null ) {
				secTenantName = secTenant.getRequiredTenantName();
				secTenantId = secTenant.getRequiredId();
				if( authorization != null ) {
					authorization.setSecTenant( secTenant );
				}
			}
		}
		return( secTenant );
	}

	public void setSecTenant( IGiKbTenantObj value ) {
		secTenant = value;
		if( secTenant == null ) {
			return;
		}
		secTenantId = secTenant.getRequiredId();
		secTenantName = secTenant.getRequiredTenantName();
		if( authorization != null ) {
			authorization.setSecTenant( secTenant );
		}
	}

	public CFDbKeyHash256 getSecTenantId() {
		return( secTenantId );
	}

	public void setSecUserName( String value ) {
		if( ( value == null ) || ( value.length() <= 0 ) ) {
			throw new CFNullArgumentException( getClass(),
				"setUserName",
				1,
				"value" );
		}
		secUserName = value;
		secUser = null;
	}

	public String getSecUserName() {
		return( secUserName );
	}

	public IGiKbSecUserObj getSecUser() {
		if( secUser == null ) {
			if( authorization != null ) {
				secUser = getSecUserTableObj().readSecUserByIdIdx( authorization.getSecUserId() );
			}
			else {
				secUser = getSecUserTableObj().readSecUserByULoginIdx( secUserName );
				if( ( secUser == null ) && ( secSessionUserId != null ) ) {
					secUser = getSecUserTableObj().readSecUserByIdIdx( secSessionUserId );
				}
			}
			if( secUser != null ) {
				secUserName = secUser.getRequiredLoginId();
				secSessionUserId = secUser.getRequiredSecUserId();
			}
		}
		return( secUser );
	}

	public void setSecUser( IGiKbSecUserObj value ) {
		secUser = value;
		if( secUser != null ) {
			secUserName = secUser.getRequiredLoginId();
			secSessionUserId = secUser.getRequiredSecUserId();
		}
	}
	public IGiKbSecSessionObj getSecSession() {
		if( secSession == null ) {
			if( authorization != null ) {
				secSession = getSecSessionTableObj().readSecSessionByIdIdx( authorization.getSecSessionId() );
			}
			else if( secSessionSessionId != null ) {
				secSession = getSecSessionTableObj().readSecSessionByIdIdx( secSessionSessionId );
			}
			if( secSession != null ) {
				secSessionSessionId = secSession.getRequiredSecSessionId();
				secSessionUserId = secSession.getRequiredSecUserId();
			}
		}
		return( secSession );
	}

	public void setSecSession( IGiKbSecSessionObj value ) {
		secSession = value;
		if( secSession == null ) {
			return;
		}
		secSessionSessionId = secSession.getRequiredSecSessionId();
		secSessionUserId = secSession.getRequiredSecUserId();
		if( authorization != null ) {
			authorization.setSecSession( secSession );
		}
	}

	public void setSecSessionId( CFDbKeyHash256 value ) {
		secSessionSessionId = value;
	}

	public CFDbKeyHash256 getSecSessionSessionId() {
		return( secSessionSessionId );
	}

	public CFDbKeyHash256 getSecSessionUserId() {
		return( secSessionUserId );
	}

	public IGiKbAuthorization getAuthorization() {
		return( authorization );
	}

	public void setAuthorization( IGiKbAuthorization value ) {
		authorization = value;
	}

	@Override
	public IGiKbSchema getGiKbBackingStore() {
		return( gikbBackingStore );
	}

	@Override
	public void setGiKbBackingStore(IGiKbSchema gikbBackingStore) {
		if (gikbBackingStore == null) {
			throw new CFNullArgumentException(getClass(), "setGiKbBackingStore", 1, "gikbBackingStore");
		}
		this.gikbBackingStore = gikbBackingStore;
	}

	public String getSchemaName() {
		return( SCHEMA_NAME );
	}

	public void minimizeMemory() {
		if( clusterTableObj != null ) {
			clusterTableObj.minimizeMemory();
		}
		if( defClassTableObj != null ) {
			defClassTableObj.minimizeMemory();
		}
		if( gelBoilerplateTableObj != null ) {
			gelBoilerplateTableObj.minimizeMemory();
		}
		if( gelBuiltinTableObj != null ) {
			gelBuiltinTableObj.minimizeMemory();
		}
		if( gelCacheTableObj != null ) {
			gelCacheTableObj.minimizeMemory();
		}
		if( gelCallTableObj != null ) {
			gelCallTableObj.minimizeMemory();
		}
		if( gelConstrainTableObj != null ) {
			gelConstrainTableObj.minimizeMemory();
		}
		if( gelCounterTableObj != null ) {
			gelCounterTableObj.minimizeMemory();
		}
		if( gelErrorTableObj != null ) {
			gelErrorTableObj.minimizeMemory();
		}
		if( gelExecutableTableObj != null ) {
			gelExecutableTableObj.minimizeMemory();
		}
		if( gelExpansionTableObj != null ) {
			gelExpansionTableObj.minimizeMemory();
		}
		if( gelInstructionTableObj != null ) {
			gelInstructionTableObj.minimizeMemory();
		}
		if( gelIteratorTableObj != null ) {
			gelIteratorTableObj.minimizeMemory();
		}
		if( gelModifierTableObj != null ) {
			gelModifierTableObj.minimizeMemory();
		}
		if( gelPopTableObj != null ) {
			gelPopTableObj.minimizeMemory();
		}
		if( gelPrefixLineTableObj != null ) {
			gelPrefixLineTableObj.minimizeMemory();
		}
		if( gelReferenceTableObj != null ) {
			gelReferenceTableObj.minimizeMemory();
		}
		if( gelSequenceTableObj != null ) {
			gelSequenceTableObj.minimizeMemory();
		}
		if( gelSpreadTableObj != null ) {
			gelSpreadTableObj.minimizeMemory();
		}
		if( gelSwitchTableObj != null ) {
			gelSwitchTableObj.minimizeMemory();
		}
		if( gelSwitchLimbTableObj != null ) {
			gelSwitchLimbTableObj.minimizeMemory();
		}
		if( genBindTableObj != null ) {
			genBindTableObj.minimizeMemory();
		}
		if( genFileTableObj != null ) {
			genFileTableObj.minimizeMemory();
		}
		if( genItemTableObj != null ) {
			genItemTableObj.minimizeMemory();
		}
		if( genIteratorTableObj != null ) {
			genIteratorTableObj.minimizeMemory();
		}
		if( genReferenceTableObj != null ) {
			genReferenceTableObj.minimizeMemory();
		}
		if( genRuleTableObj != null ) {
			genRuleTableObj.minimizeMemory();
		}
		if( genTruncTableObj != null ) {
			genTruncTableObj.minimizeMemory();
		}
		if( hostNodeTableObj != null ) {
			hostNodeTableObj.minimizeMemory();
		}
		if( ruleCartTableObj != null ) {
			ruleCartTableObj.minimizeMemory();
		}
		if( ruleTypeTableObj != null ) {
			ruleTypeTableObj.minimizeMemory();
		}
		if( secAppTableObj != null ) {
			secAppTableObj.minimizeMemory();
		}
		if( secDeviceTableObj != null ) {
			secDeviceTableObj.minimizeMemory();
		}
		if( secFormTableObj != null ) {
			secFormTableObj.minimizeMemory();
		}
		if( secGroupTableObj != null ) {
			secGroupTableObj.minimizeMemory();
		}
		if( secGroupFormTableObj != null ) {
			secGroupFormTableObj.minimizeMemory();
		}
		if( secGrpIncTableObj != null ) {
			secGrpIncTableObj.minimizeMemory();
		}
		if( secGrpMembTableObj != null ) {
			secGrpMembTableObj.minimizeMemory();
		}
		if( secSessionTableObj != null ) {
			secSessionTableObj.minimizeMemory();
		}
		if( secUserTableObj != null ) {
			secUserTableObj.minimizeMemory();
		}
		if( sysClusterTableObj != null ) {
			sysClusterTableObj.minimizeMemory();
		}
		if( tSecGroupTableObj != null ) {
			tSecGroupTableObj.minimizeMemory();
		}
		if( tSecGrpIncTableObj != null ) {
			tSecGrpIncTableObj.minimizeMemory();
		}
		if( tSecGrpMembTableObj != null ) {
			tSecGrpMembTableObj.minimizeMemory();
		}
		if( tenantTableObj != null ) {
			tenantTableObj.minimizeMemory();
		}
		if( toolTableObj != null ) {
			toolTableObj.minimizeMemory();
		}
		if( toolSetTableObj != null ) {
			toolSetTableObj.minimizeMemory();
		}
	}

	public void logout() {
		if( authorization == null ) {
			return;
		}
		setAuthorization( null );
		CFDbKeyHash256 secSessionId = authorization.getSecSessionId();
		if( secSessionId != null ) {
			IGiKbSecSessionObj secSession = getSecSessionTableObj().readSecSessionByIdIdx( secSessionId );
			if( secSession != null ) {
				if( secSession.getOptionalFinish() == null ) {
					IGiKbSecSessionEditObj editSecSession = secSession.beginEdit();
					editSecSession.setOptionalFinish( LocalDateTime.now() );
					editSecSession.update();
					editSecSession = null;
				}
			}
		}
	}

	public IGiKbClusterTableObj getClusterTableObj() {
		return( clusterTableObj );
	}

	public IGiKbDefClassTableObj getDefClassTableObj() {
		return( defClassTableObj );
	}

	public IGiKbGelBoilerplateTableObj getGelBoilerplateTableObj() {
		return( gelBoilerplateTableObj );
	}

	public IGiKbGelBuiltinTableObj getGelBuiltinTableObj() {
		return( gelBuiltinTableObj );
	}

	public IGiKbGelCacheTableObj getGelCacheTableObj() {
		return( gelCacheTableObj );
	}

	public IGiKbGelCallTableObj getGelCallTableObj() {
		return( gelCallTableObj );
	}

	public IGiKbGelConstrainTableObj getGelConstrainTableObj() {
		return( gelConstrainTableObj );
	}

	public IGiKbGelCounterTableObj getGelCounterTableObj() {
		return( gelCounterTableObj );
	}

	public IGiKbGelErrorTableObj getGelErrorTableObj() {
		return( gelErrorTableObj );
	}

	public IGiKbGelExecutableTableObj getGelExecutableTableObj() {
		return( gelExecutableTableObj );
	}

	public IGiKbGelExpansionTableObj getGelExpansionTableObj() {
		return( gelExpansionTableObj );
	}

	public IGiKbGelInstructionTableObj getGelInstructionTableObj() {
		return( gelInstructionTableObj );
	}

	public IGiKbGelIteratorTableObj getGelIteratorTableObj() {
		return( gelIteratorTableObj );
	}

	public IGiKbGelModifierTableObj getGelModifierTableObj() {
		return( gelModifierTableObj );
	}

	public IGiKbGelPopTableObj getGelPopTableObj() {
		return( gelPopTableObj );
	}

	public IGiKbGelPrefixLineTableObj getGelPrefixLineTableObj() {
		return( gelPrefixLineTableObj );
	}

	public IGiKbGelReferenceTableObj getGelReferenceTableObj() {
		return( gelReferenceTableObj );
	}

	public IGiKbGelSequenceTableObj getGelSequenceTableObj() {
		return( gelSequenceTableObj );
	}

	public IGiKbGelSpreadTableObj getGelSpreadTableObj() {
		return( gelSpreadTableObj );
	}

	public IGiKbGelSwitchTableObj getGelSwitchTableObj() {
		return( gelSwitchTableObj );
	}

	public IGiKbGelSwitchLimbTableObj getGelSwitchLimbTableObj() {
		return( gelSwitchLimbTableObj );
	}

	public IGiKbGenBindTableObj getGenBindTableObj() {
		return( genBindTableObj );
	}

	public IGiKbGenFileTableObj getGenFileTableObj() {
		return( genFileTableObj );
	}

	public IGiKbGenItemTableObj getGenItemTableObj() {
		return( genItemTableObj );
	}

	public IGiKbGenIteratorTableObj getGenIteratorTableObj() {
		return( genIteratorTableObj );
	}

	public IGiKbGenReferenceTableObj getGenReferenceTableObj() {
		return( genReferenceTableObj );
	}

	public IGiKbGenRuleTableObj getGenRuleTableObj() {
		return( genRuleTableObj );
	}

	public IGiKbGenTruncTableObj getGenTruncTableObj() {
		return( genTruncTableObj );
	}

	public IGiKbHostNodeTableObj getHostNodeTableObj() {
		return( hostNodeTableObj );
	}

	public IGiKbRuleCartTableObj getRuleCartTableObj() {
		return( ruleCartTableObj );
	}

	public IGiKbRuleTypeTableObj getRuleTypeTableObj() {
		return( ruleTypeTableObj );
	}

	public IGiKbSecAppTableObj getSecAppTableObj() {
		return( secAppTableObj );
	}

	public IGiKbSecDeviceTableObj getSecDeviceTableObj() {
		return( secDeviceTableObj );
	}

	public IGiKbSecFormTableObj getSecFormTableObj() {
		return( secFormTableObj );
	}

	public IGiKbSecGroupTableObj getSecGroupTableObj() {
		return( secGroupTableObj );
	}

	public IGiKbSecGroupFormTableObj getSecGroupFormTableObj() {
		return( secGroupFormTableObj );
	}

	public IGiKbSecGrpIncTableObj getSecGrpIncTableObj() {
		return( secGrpIncTableObj );
	}

	public IGiKbSecGrpMembTableObj getSecGrpMembTableObj() {
		return( secGrpMembTableObj );
	}

	public IGiKbSecSessionTableObj getSecSessionTableObj() {
		return( secSessionTableObj );
	}

	public IGiKbSecUserTableObj getSecUserTableObj() {
		return( secUserTableObj );
	}

	public IGiKbSysClusterTableObj getSysClusterTableObj() {
		return( sysClusterTableObj );
	}

	public IGiKbTSecGroupTableObj getTSecGroupTableObj() {
		return( tSecGroupTableObj );
	}

	public IGiKbTSecGrpIncTableObj getTSecGrpIncTableObj() {
		return( tSecGrpIncTableObj );
	}

	public IGiKbTSecGrpMembTableObj getTSecGrpMembTableObj() {
		return( tSecGrpMembTableObj );
	}

	public IGiKbTenantTableObj getTenantTableObj() {
		return( tenantTableObj );
	}

	public IGiKbToolTableObj getToolTableObj() {
		return( toolTableObj );
	}

	public IGiKbToolSetTableObj getToolSetTableObj() {
		return( toolSetTableObj );
	}
}
