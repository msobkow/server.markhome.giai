// Description: Java 25 Public Schema Object interface for GiKbPub.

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

package server.markhome.giai.v1_1.gikb.gikbpubobj;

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

public interface IGiKbPubSchemaObj
{
	IGiKbPubAuthorization getAuthorization();
	void setAuthorization( IGiKbPubAuthorization value );

	String getSchemaName();

	void setSecClusterName( String value );
	IGiKbPubClusterObj getSecCluster();
	void setSecCluster( IGiKbPubClusterObj value );

	void setSecTenantName( String value );
	IGiKbPubTenantObj getSecTenant();
	void setSecTenant( IGiKbPubTenantObj value );

	void setSecUserName( String value );
	IGiKbPubSecUserObj getSecUser();
	void setSecUser( IGiKbPubSecUserObj value );

	void setSecSessionId( CFDbKeyHash256 value );
	IGiKbPubSecSessionObj getSecSession();
	void setSecSession( IGiKbPubSecSessionObj value );

	void logout();

	void minimizeMemory();

	public IGiKbPubSchema getGiKbPubBackingStore();
	public void setGiKbPubBackingStore(IGiKbPubSchema gikbpubBackingStore);

	/**
	 *	Get the Cluster interface for the schema.
	 *
	 *	@return	The IGiKbPubClusterTableObj interface implementation for the schema.
	 */
	IGiKbPubClusterTableObj getClusterTableObj();

	/**
	 *	Get the DefClass interface for the schema.
	 *
	 *	@return	The IGiKbPubDefClassTableObj interface implementation for the schema.
	 */
	IGiKbPubDefClassTableObj getDefClassTableObj();

	/**
	 *	Get the GelBoilerplate interface for the schema.
	 *
	 *	@return	The IGiKbPubGelBoilerplateTableObj interface implementation for the schema.
	 */
	IGiKbPubGelBoilerplateTableObj getGelBoilerplateTableObj();

	/**
	 *	Get the GelBuiltin interface for the schema.
	 *
	 *	@return	The IGiKbPubGelBuiltinTableObj interface implementation for the schema.
	 */
	IGiKbPubGelBuiltinTableObj getGelBuiltinTableObj();

	/**
	 *	Get the GelCache interface for the schema.
	 *
	 *	@return	The IGiKbPubGelCacheTableObj interface implementation for the schema.
	 */
	IGiKbPubGelCacheTableObj getGelCacheTableObj();

	/**
	 *	Get the GelCall interface for the schema.
	 *
	 *	@return	The IGiKbPubGelCallTableObj interface implementation for the schema.
	 */
	IGiKbPubGelCallTableObj getGelCallTableObj();

	/**
	 *	Get the GelConstrain interface for the schema.
	 *
	 *	@return	The IGiKbPubGelConstrainTableObj interface implementation for the schema.
	 */
	IGiKbPubGelConstrainTableObj getGelConstrainTableObj();

	/**
	 *	Get the GelCounter interface for the schema.
	 *
	 *	@return	The IGiKbPubGelCounterTableObj interface implementation for the schema.
	 */
	IGiKbPubGelCounterTableObj getGelCounterTableObj();

	/**
	 *	Get the GelError interface for the schema.
	 *
	 *	@return	The IGiKbPubGelErrorTableObj interface implementation for the schema.
	 */
	IGiKbPubGelErrorTableObj getGelErrorTableObj();

	/**
	 *	Get the GelExecutable interface for the schema.
	 *
	 *	@return	The IGiKbPubGelExecutableTableObj interface implementation for the schema.
	 */
	IGiKbPubGelExecutableTableObj getGelExecutableTableObj();

	/**
	 *	Get the GelExpansion interface for the schema.
	 *
	 *	@return	The IGiKbPubGelExpansionTableObj interface implementation for the schema.
	 */
	IGiKbPubGelExpansionTableObj getGelExpansionTableObj();

	/**
	 *	Get the GelInstruction interface for the schema.
	 *
	 *	@return	The IGiKbPubGelInstructionTableObj interface implementation for the schema.
	 */
	IGiKbPubGelInstructionTableObj getGelInstructionTableObj();

	/**
	 *	Get the GelIterator interface for the schema.
	 *
	 *	@return	The IGiKbPubGelIteratorTableObj interface implementation for the schema.
	 */
	IGiKbPubGelIteratorTableObj getGelIteratorTableObj();

	/**
	 *	Get the GelModifier interface for the schema.
	 *
	 *	@return	The IGiKbPubGelModifierTableObj interface implementation for the schema.
	 */
	IGiKbPubGelModifierTableObj getGelModifierTableObj();

	/**
	 *	Get the GelPop interface for the schema.
	 *
	 *	@return	The IGiKbPubGelPopTableObj interface implementation for the schema.
	 */
	IGiKbPubGelPopTableObj getGelPopTableObj();

	/**
	 *	Get the GelPrefixLine interface for the schema.
	 *
	 *	@return	The IGiKbPubGelPrefixLineTableObj interface implementation for the schema.
	 */
	IGiKbPubGelPrefixLineTableObj getGelPrefixLineTableObj();

	/**
	 *	Get the GelReference interface for the schema.
	 *
	 *	@return	The IGiKbPubGelReferenceTableObj interface implementation for the schema.
	 */
	IGiKbPubGelReferenceTableObj getGelReferenceTableObj();

	/**
	 *	Get the GelSequence interface for the schema.
	 *
	 *	@return	The IGiKbPubGelSequenceTableObj interface implementation for the schema.
	 */
	IGiKbPubGelSequenceTableObj getGelSequenceTableObj();

	/**
	 *	Get the GelSpread interface for the schema.
	 *
	 *	@return	The IGiKbPubGelSpreadTableObj interface implementation for the schema.
	 */
	IGiKbPubGelSpreadTableObj getGelSpreadTableObj();

	/**
	 *	Get the GelSwitch interface for the schema.
	 *
	 *	@return	The IGiKbPubGelSwitchTableObj interface implementation for the schema.
	 */
	IGiKbPubGelSwitchTableObj getGelSwitchTableObj();

	/**
	 *	Get the GelSwitchLimb interface for the schema.
	 *
	 *	@return	The IGiKbPubGelSwitchLimbTableObj interface implementation for the schema.
	 */
	IGiKbPubGelSwitchLimbTableObj getGelSwitchLimbTableObj();

	/**
	 *	Get the GenBind interface for the schema.
	 *
	 *	@return	The IGiKbPubGenBindTableObj interface implementation for the schema.
	 */
	IGiKbPubGenBindTableObj getGenBindTableObj();

	/**
	 *	Get the GenFile interface for the schema.
	 *
	 *	@return	The IGiKbPubGenFileTableObj interface implementation for the schema.
	 */
	IGiKbPubGenFileTableObj getGenFileTableObj();

	/**
	 *	Get the GenItem interface for the schema.
	 *
	 *	@return	The IGiKbPubGenItemTableObj interface implementation for the schema.
	 */
	IGiKbPubGenItemTableObj getGenItemTableObj();

	/**
	 *	Get the GenIterator interface for the schema.
	 *
	 *	@return	The IGiKbPubGenIteratorTableObj interface implementation for the schema.
	 */
	IGiKbPubGenIteratorTableObj getGenIteratorTableObj();

	/**
	 *	Get the GenReference interface for the schema.
	 *
	 *	@return	The IGiKbPubGenReferenceTableObj interface implementation for the schema.
	 */
	IGiKbPubGenReferenceTableObj getGenReferenceTableObj();

	/**
	 *	Get the GenRule interface for the schema.
	 *
	 *	@return	The IGiKbPubGenRuleTableObj interface implementation for the schema.
	 */
	IGiKbPubGenRuleTableObj getGenRuleTableObj();

	/**
	 *	Get the GenTrunc interface for the schema.
	 *
	 *	@return	The IGiKbPubGenTruncTableObj interface implementation for the schema.
	 */
	IGiKbPubGenTruncTableObj getGenTruncTableObj();

	/**
	 *	Get the HostNode interface for the schema.
	 *
	 *	@return	The IGiKbPubHostNodeTableObj interface implementation for the schema.
	 */
	IGiKbPubHostNodeTableObj getHostNodeTableObj();

	/**
	 *	Get the RuleCart interface for the schema.
	 *
	 *	@return	The IGiKbPubRuleCartTableObj interface implementation for the schema.
	 */
	IGiKbPubRuleCartTableObj getRuleCartTableObj();

	/**
	 *	Get the RuleType interface for the schema.
	 *
	 *	@return	The IGiKbPubRuleTypeTableObj interface implementation for the schema.
	 */
	IGiKbPubRuleTypeTableObj getRuleTypeTableObj();

	/**
	 *	Get the SecApp interface for the schema.
	 *
	 *	@return	The IGiKbPubSecAppTableObj interface implementation for the schema.
	 */
	IGiKbPubSecAppTableObj getSecAppTableObj();

	/**
	 *	Get the SecDevice interface for the schema.
	 *
	 *	@return	The IGiKbPubSecDeviceTableObj interface implementation for the schema.
	 */
	IGiKbPubSecDeviceTableObj getSecDeviceTableObj();

	/**
	 *	Get the SecForm interface for the schema.
	 *
	 *	@return	The IGiKbPubSecFormTableObj interface implementation for the schema.
	 */
	IGiKbPubSecFormTableObj getSecFormTableObj();

	/**
	 *	Get the SecGroup interface for the schema.
	 *
	 *	@return	The IGiKbPubSecGroupTableObj interface implementation for the schema.
	 */
	IGiKbPubSecGroupTableObj getSecGroupTableObj();

	/**
	 *	Get the SecGroupForm interface for the schema.
	 *
	 *	@return	The IGiKbPubSecGroupFormTableObj interface implementation for the schema.
	 */
	IGiKbPubSecGroupFormTableObj getSecGroupFormTableObj();

	/**
	 *	Get the SecGrpInc interface for the schema.
	 *
	 *	@return	The IGiKbPubSecGrpIncTableObj interface implementation for the schema.
	 */
	IGiKbPubSecGrpIncTableObj getSecGrpIncTableObj();

	/**
	 *	Get the SecGrpMemb interface for the schema.
	 *
	 *	@return	The IGiKbPubSecGrpMembTableObj interface implementation for the schema.
	 */
	IGiKbPubSecGrpMembTableObj getSecGrpMembTableObj();

	/**
	 *	Get the SecSession interface for the schema.
	 *
	 *	@return	The IGiKbPubSecSessionTableObj interface implementation for the schema.
	 */
	IGiKbPubSecSessionTableObj getSecSessionTableObj();

	/**
	 *	Get the SecUser interface for the schema.
	 *
	 *	@return	The IGiKbPubSecUserTableObj interface implementation for the schema.
	 */
	IGiKbPubSecUserTableObj getSecUserTableObj();

	/**
	 *	Get the SysCluster interface for the schema.
	 *
	 *	@return	The IGiKbPubSysClusterTableObj interface implementation for the schema.
	 */
	IGiKbPubSysClusterTableObj getSysClusterTableObj();

	/**
	 *	Get the TSecGroup interface for the schema.
	 *
	 *	@return	The IGiKbPubTSecGroupTableObj interface implementation for the schema.
	 */
	IGiKbPubTSecGroupTableObj getTSecGroupTableObj();

	/**
	 *	Get the TSecGrpInc interface for the schema.
	 *
	 *	@return	The IGiKbPubTSecGrpIncTableObj interface implementation for the schema.
	 */
	IGiKbPubTSecGrpIncTableObj getTSecGrpIncTableObj();

	/**
	 *	Get the TSecGrpMemb interface for the schema.
	 *
	 *	@return	The IGiKbPubTSecGrpMembTableObj interface implementation for the schema.
	 */
	IGiKbPubTSecGrpMembTableObj getTSecGrpMembTableObj();

	/**
	 *	Get the Tenant interface for the schema.
	 *
	 *	@return	The IGiKbPubTenantTableObj interface implementation for the schema.
	 */
	IGiKbPubTenantTableObj getTenantTableObj();

	/**
	 *	Get the Tool interface for the schema.
	 *
	 *	@return	The IGiKbPubToolTableObj interface implementation for the schema.
	 */
	IGiKbPubToolTableObj getToolTableObj();

	/**
	 *	Get the ToolSet interface for the schema.
	 *
	 *	@return	The IGiKbPubToolSetTableObj interface implementation for the schema.
	 */
	IGiKbPubToolSetTableObj getToolSetTableObj();
}
