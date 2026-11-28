// Description: Java 25 Protected Schema Object interface for GiKbProt.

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
