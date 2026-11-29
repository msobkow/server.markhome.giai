// Description: Java 25 Protected Schema Object interface for GiKbProt.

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

package server.markhome.giai.v1_1.gikb.gikbprotobj;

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
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;

public interface IGiKbProtSchemaObj
{
	IGiKbProtAuthorization getAuthorization();
	void setAuthorization( IGiKbProtAuthorization value );

	String getSchemaName();

	void setSecClusterName( String value );
	IGiKbProtClusterObj getSecCluster();
	void setSecCluster( IGiKbProtClusterObj value );

	void setSecTenantName( String value );
	IGiKbProtTenantObj getSecTenant();
	void setSecTenant( IGiKbProtTenantObj value );

	void setSecUserName( String value );
	IGiKbProtSecUserObj getSecUser();
	void setSecUser( IGiKbProtSecUserObj value );

	void setSecSessionId( CFDbKeyHash256 value );
	IGiKbProtSecSessionObj getSecSession();
	void setSecSession( IGiKbProtSecSessionObj value );

	void logout();

	void minimizeMemory();

	public IGiKbProtSchema getGiKbProtBackingStore();
	public void setGiKbProtBackingStore(IGiKbProtSchema gikbprotBackingStore);

	/**
	 *	Get the Cluster interface for the schema.
	 *
	 *	@return	The IGiKbProtClusterTableObj interface implementation for the schema.
	 */
	IGiKbProtClusterTableObj getClusterTableObj();

	/**
	 *	Get the DefClass interface for the schema.
	 *
	 *	@return	The IGiKbProtDefClassTableObj interface implementation for the schema.
	 */
	IGiKbProtDefClassTableObj getDefClassTableObj();

	/**
	 *	Get the GelBoilerplate interface for the schema.
	 *
	 *	@return	The IGiKbProtGelBoilerplateTableObj interface implementation for the schema.
	 */
	IGiKbProtGelBoilerplateTableObj getGelBoilerplateTableObj();

	/**
	 *	Get the GelBuiltin interface for the schema.
	 *
	 *	@return	The IGiKbProtGelBuiltinTableObj interface implementation for the schema.
	 */
	IGiKbProtGelBuiltinTableObj getGelBuiltinTableObj();

	/**
	 *	Get the GelCache interface for the schema.
	 *
	 *	@return	The IGiKbProtGelCacheTableObj interface implementation for the schema.
	 */
	IGiKbProtGelCacheTableObj getGelCacheTableObj();

	/**
	 *	Get the GelCall interface for the schema.
	 *
	 *	@return	The IGiKbProtGelCallTableObj interface implementation for the schema.
	 */
	IGiKbProtGelCallTableObj getGelCallTableObj();

	/**
	 *	Get the GelConstrain interface for the schema.
	 *
	 *	@return	The IGiKbProtGelConstrainTableObj interface implementation for the schema.
	 */
	IGiKbProtGelConstrainTableObj getGelConstrainTableObj();

	/**
	 *	Get the GelCounter interface for the schema.
	 *
	 *	@return	The IGiKbProtGelCounterTableObj interface implementation for the schema.
	 */
	IGiKbProtGelCounterTableObj getGelCounterTableObj();

	/**
	 *	Get the GelError interface for the schema.
	 *
	 *	@return	The IGiKbProtGelErrorTableObj interface implementation for the schema.
	 */
	IGiKbProtGelErrorTableObj getGelErrorTableObj();

	/**
	 *	Get the GelExecutable interface for the schema.
	 *
	 *	@return	The IGiKbProtGelExecutableTableObj interface implementation for the schema.
	 */
	IGiKbProtGelExecutableTableObj getGelExecutableTableObj();

	/**
	 *	Get the GelExpansion interface for the schema.
	 *
	 *	@return	The IGiKbProtGelExpansionTableObj interface implementation for the schema.
	 */
	IGiKbProtGelExpansionTableObj getGelExpansionTableObj();

	/**
	 *	Get the GelInstruction interface for the schema.
	 *
	 *	@return	The IGiKbProtGelInstructionTableObj interface implementation for the schema.
	 */
	IGiKbProtGelInstructionTableObj getGelInstructionTableObj();

	/**
	 *	Get the GelIterator interface for the schema.
	 *
	 *	@return	The IGiKbProtGelIteratorTableObj interface implementation for the schema.
	 */
	IGiKbProtGelIteratorTableObj getGelIteratorTableObj();

	/**
	 *	Get the GelModifier interface for the schema.
	 *
	 *	@return	The IGiKbProtGelModifierTableObj interface implementation for the schema.
	 */
	IGiKbProtGelModifierTableObj getGelModifierTableObj();

	/**
	 *	Get the GelPop interface for the schema.
	 *
	 *	@return	The IGiKbProtGelPopTableObj interface implementation for the schema.
	 */
	IGiKbProtGelPopTableObj getGelPopTableObj();

	/**
	 *	Get the GelPrefixLine interface for the schema.
	 *
	 *	@return	The IGiKbProtGelPrefixLineTableObj interface implementation for the schema.
	 */
	IGiKbProtGelPrefixLineTableObj getGelPrefixLineTableObj();

	/**
	 *	Get the GelReference interface for the schema.
	 *
	 *	@return	The IGiKbProtGelReferenceTableObj interface implementation for the schema.
	 */
	IGiKbProtGelReferenceTableObj getGelReferenceTableObj();

	/**
	 *	Get the GelSequence interface for the schema.
	 *
	 *	@return	The IGiKbProtGelSequenceTableObj interface implementation for the schema.
	 */
	IGiKbProtGelSequenceTableObj getGelSequenceTableObj();

	/**
	 *	Get the GelSpread interface for the schema.
	 *
	 *	@return	The IGiKbProtGelSpreadTableObj interface implementation for the schema.
	 */
	IGiKbProtGelSpreadTableObj getGelSpreadTableObj();

	/**
	 *	Get the GelSwitch interface for the schema.
	 *
	 *	@return	The IGiKbProtGelSwitchTableObj interface implementation for the schema.
	 */
	IGiKbProtGelSwitchTableObj getGelSwitchTableObj();

	/**
	 *	Get the GelSwitchLimb interface for the schema.
	 *
	 *	@return	The IGiKbProtGelSwitchLimbTableObj interface implementation for the schema.
	 */
	IGiKbProtGelSwitchLimbTableObj getGelSwitchLimbTableObj();

	/**
	 *	Get the GenBind interface for the schema.
	 *
	 *	@return	The IGiKbProtGenBindTableObj interface implementation for the schema.
	 */
	IGiKbProtGenBindTableObj getGenBindTableObj();

	/**
	 *	Get the GenFile interface for the schema.
	 *
	 *	@return	The IGiKbProtGenFileTableObj interface implementation for the schema.
	 */
	IGiKbProtGenFileTableObj getGenFileTableObj();

	/**
	 *	Get the GenItem interface for the schema.
	 *
	 *	@return	The IGiKbProtGenItemTableObj interface implementation for the schema.
	 */
	IGiKbProtGenItemTableObj getGenItemTableObj();

	/**
	 *	Get the GenIterator interface for the schema.
	 *
	 *	@return	The IGiKbProtGenIteratorTableObj interface implementation for the schema.
	 */
	IGiKbProtGenIteratorTableObj getGenIteratorTableObj();

	/**
	 *	Get the GenReference interface for the schema.
	 *
	 *	@return	The IGiKbProtGenReferenceTableObj interface implementation for the schema.
	 */
	IGiKbProtGenReferenceTableObj getGenReferenceTableObj();

	/**
	 *	Get the GenRule interface for the schema.
	 *
	 *	@return	The IGiKbProtGenRuleTableObj interface implementation for the schema.
	 */
	IGiKbProtGenRuleTableObj getGenRuleTableObj();

	/**
	 *	Get the GenTrunc interface for the schema.
	 *
	 *	@return	The IGiKbProtGenTruncTableObj interface implementation for the schema.
	 */
	IGiKbProtGenTruncTableObj getGenTruncTableObj();

	/**
	 *	Get the HostNode interface for the schema.
	 *
	 *	@return	The IGiKbProtHostNodeTableObj interface implementation for the schema.
	 */
	IGiKbProtHostNodeTableObj getHostNodeTableObj();

	/**
	 *	Get the RuleCart interface for the schema.
	 *
	 *	@return	The IGiKbProtRuleCartTableObj interface implementation for the schema.
	 */
	IGiKbProtRuleCartTableObj getRuleCartTableObj();

	/**
	 *	Get the RuleType interface for the schema.
	 *
	 *	@return	The IGiKbProtRuleTypeTableObj interface implementation for the schema.
	 */
	IGiKbProtRuleTypeTableObj getRuleTypeTableObj();

	/**
	 *	Get the SecApp interface for the schema.
	 *
	 *	@return	The IGiKbProtSecAppTableObj interface implementation for the schema.
	 */
	IGiKbProtSecAppTableObj getSecAppTableObj();

	/**
	 *	Get the SecDevice interface for the schema.
	 *
	 *	@return	The IGiKbProtSecDeviceTableObj interface implementation for the schema.
	 */
	IGiKbProtSecDeviceTableObj getSecDeviceTableObj();

	/**
	 *	Get the SecForm interface for the schema.
	 *
	 *	@return	The IGiKbProtSecFormTableObj interface implementation for the schema.
	 */
	IGiKbProtSecFormTableObj getSecFormTableObj();

	/**
	 *	Get the SecGroup interface for the schema.
	 *
	 *	@return	The IGiKbProtSecGroupTableObj interface implementation for the schema.
	 */
	IGiKbProtSecGroupTableObj getSecGroupTableObj();

	/**
	 *	Get the SecGroupForm interface for the schema.
	 *
	 *	@return	The IGiKbProtSecGroupFormTableObj interface implementation for the schema.
	 */
	IGiKbProtSecGroupFormTableObj getSecGroupFormTableObj();

	/**
	 *	Get the SecGrpInc interface for the schema.
	 *
	 *	@return	The IGiKbProtSecGrpIncTableObj interface implementation for the schema.
	 */
	IGiKbProtSecGrpIncTableObj getSecGrpIncTableObj();

	/**
	 *	Get the SecGrpMemb interface for the schema.
	 *
	 *	@return	The IGiKbProtSecGrpMembTableObj interface implementation for the schema.
	 */
	IGiKbProtSecGrpMembTableObj getSecGrpMembTableObj();

	/**
	 *	Get the SecSession interface for the schema.
	 *
	 *	@return	The IGiKbProtSecSessionTableObj interface implementation for the schema.
	 */
	IGiKbProtSecSessionTableObj getSecSessionTableObj();

	/**
	 *	Get the SecUser interface for the schema.
	 *
	 *	@return	The IGiKbProtSecUserTableObj interface implementation for the schema.
	 */
	IGiKbProtSecUserTableObj getSecUserTableObj();

	/**
	 *	Get the SysCluster interface for the schema.
	 *
	 *	@return	The IGiKbProtSysClusterTableObj interface implementation for the schema.
	 */
	IGiKbProtSysClusterTableObj getSysClusterTableObj();

	/**
	 *	Get the TSecGroup interface for the schema.
	 *
	 *	@return	The IGiKbProtTSecGroupTableObj interface implementation for the schema.
	 */
	IGiKbProtTSecGroupTableObj getTSecGroupTableObj();

	/**
	 *	Get the TSecGrpInc interface for the schema.
	 *
	 *	@return	The IGiKbProtTSecGrpIncTableObj interface implementation for the schema.
	 */
	IGiKbProtTSecGrpIncTableObj getTSecGrpIncTableObj();

	/**
	 *	Get the TSecGrpMemb interface for the schema.
	 *
	 *	@return	The IGiKbProtTSecGrpMembTableObj interface implementation for the schema.
	 */
	IGiKbProtTSecGrpMembTableObj getTSecGrpMembTableObj();

	/**
	 *	Get the Tenant interface for the schema.
	 *
	 *	@return	The IGiKbProtTenantTableObj interface implementation for the schema.
	 */
	IGiKbProtTenantTableObj getTenantTableObj();

	/**
	 *	Get the Tool interface for the schema.
	 *
	 *	@return	The IGiKbProtToolTableObj interface implementation for the schema.
	 */
	IGiKbProtToolTableObj getToolTableObj();

	/**
	 *	Get the ToolSet interface for the schema.
	 *
	 *	@return	The IGiKbProtToolSetTableObj interface implementation for the schema.
	 */
	IGiKbProtToolSetTableObj getToolSetTableObj();
}
