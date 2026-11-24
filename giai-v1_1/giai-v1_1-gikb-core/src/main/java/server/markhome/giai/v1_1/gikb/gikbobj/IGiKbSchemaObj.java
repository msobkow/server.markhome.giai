// Description: Java 25 Schema Object interface for GiKb.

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
import server.markhome.giai.v1_1.gikb.gikbprotobj.*;

public interface IGiKbSchemaObj
{
	IGiKbAuthorization getAuthorization();
	void setAuthorization( IGiKbAuthorization value );

	String getSchemaName();

	void setSecClusterName( String value );
	IGiKbClusterObj getSecCluster();
	void setSecCluster( IGiKbClusterObj value );

	void setSecTenantName( String value );
	IGiKbTenantObj getSecTenant();
	void setSecTenant( IGiKbTenantObj value );

	void setSecUserName( String value );
	IGiKbSecUserObj getSecUser();
	void setSecUser( IGiKbSecUserObj value );

	void setSecSessionId( CFDbKeyHash256 value );
	IGiKbSecSessionObj getSecSession();
	void setSecSession( IGiKbSecSessionObj value );

	void logout();

	void minimizeMemory();

	public IGiKbSchema getGiKbBackingStore();
	public void setGiKbBackingStore(IGiKbSchema gikbBackingStore);

	/**
	 *	Get the Cluster interface for the schema.
	 *
	 *	@return	The IGiKbClusterTableObj interface implementation for the schema.
	 */
	IGiKbClusterTableObj getClusterTableObj();

	/**
	 *	Get the DefClass interface for the schema.
	 *
	 *	@return	The IGiKbDefClassTableObj interface implementation for the schema.
	 */
	IGiKbDefClassTableObj getDefClassTableObj();

	/**
	 *	Get the GelBoilerplate interface for the schema.
	 *
	 *	@return	The IGiKbGelBoilerplateTableObj interface implementation for the schema.
	 */
	IGiKbGelBoilerplateTableObj getGelBoilerplateTableObj();

	/**
	 *	Get the GelBuiltin interface for the schema.
	 *
	 *	@return	The IGiKbGelBuiltinTableObj interface implementation for the schema.
	 */
	IGiKbGelBuiltinTableObj getGelBuiltinTableObj();

	/**
	 *	Get the GelCache interface for the schema.
	 *
	 *	@return	The IGiKbGelCacheTableObj interface implementation for the schema.
	 */
	IGiKbGelCacheTableObj getGelCacheTableObj();

	/**
	 *	Get the GelCall interface for the schema.
	 *
	 *	@return	The IGiKbGelCallTableObj interface implementation for the schema.
	 */
	IGiKbGelCallTableObj getGelCallTableObj();

	/**
	 *	Get the GelConstrain interface for the schema.
	 *
	 *	@return	The IGiKbGelConstrainTableObj interface implementation for the schema.
	 */
	IGiKbGelConstrainTableObj getGelConstrainTableObj();

	/**
	 *	Get the GelCounter interface for the schema.
	 *
	 *	@return	The IGiKbGelCounterTableObj interface implementation for the schema.
	 */
	IGiKbGelCounterTableObj getGelCounterTableObj();

	/**
	 *	Get the GelError interface for the schema.
	 *
	 *	@return	The IGiKbGelErrorTableObj interface implementation for the schema.
	 */
	IGiKbGelErrorTableObj getGelErrorTableObj();

	/**
	 *	Get the GelExecutable interface for the schema.
	 *
	 *	@return	The IGiKbGelExecutableTableObj interface implementation for the schema.
	 */
	IGiKbGelExecutableTableObj getGelExecutableTableObj();

	/**
	 *	Get the GelExpansion interface for the schema.
	 *
	 *	@return	The IGiKbGelExpansionTableObj interface implementation for the schema.
	 */
	IGiKbGelExpansionTableObj getGelExpansionTableObj();

	/**
	 *	Get the GelInstruction interface for the schema.
	 *
	 *	@return	The IGiKbGelInstructionTableObj interface implementation for the schema.
	 */
	IGiKbGelInstructionTableObj getGelInstructionTableObj();

	/**
	 *	Get the GelIterator interface for the schema.
	 *
	 *	@return	The IGiKbGelIteratorTableObj interface implementation for the schema.
	 */
	IGiKbGelIteratorTableObj getGelIteratorTableObj();

	/**
	 *	Get the GelModifier interface for the schema.
	 *
	 *	@return	The IGiKbGelModifierTableObj interface implementation for the schema.
	 */
	IGiKbGelModifierTableObj getGelModifierTableObj();

	/**
	 *	Get the GelPop interface for the schema.
	 *
	 *	@return	The IGiKbGelPopTableObj interface implementation for the schema.
	 */
	IGiKbGelPopTableObj getGelPopTableObj();

	/**
	 *	Get the GelPrefixLine interface for the schema.
	 *
	 *	@return	The IGiKbGelPrefixLineTableObj interface implementation for the schema.
	 */
	IGiKbGelPrefixLineTableObj getGelPrefixLineTableObj();

	/**
	 *	Get the GelReference interface for the schema.
	 *
	 *	@return	The IGiKbGelReferenceTableObj interface implementation for the schema.
	 */
	IGiKbGelReferenceTableObj getGelReferenceTableObj();

	/**
	 *	Get the GelSequence interface for the schema.
	 *
	 *	@return	The IGiKbGelSequenceTableObj interface implementation for the schema.
	 */
	IGiKbGelSequenceTableObj getGelSequenceTableObj();

	/**
	 *	Get the GelSpread interface for the schema.
	 *
	 *	@return	The IGiKbGelSpreadTableObj interface implementation for the schema.
	 */
	IGiKbGelSpreadTableObj getGelSpreadTableObj();

	/**
	 *	Get the GelSwitch interface for the schema.
	 *
	 *	@return	The IGiKbGelSwitchTableObj interface implementation for the schema.
	 */
	IGiKbGelSwitchTableObj getGelSwitchTableObj();

	/**
	 *	Get the GelSwitchLimb interface for the schema.
	 *
	 *	@return	The IGiKbGelSwitchLimbTableObj interface implementation for the schema.
	 */
	IGiKbGelSwitchLimbTableObj getGelSwitchLimbTableObj();

	/**
	 *	Get the GenBind interface for the schema.
	 *
	 *	@return	The IGiKbGenBindTableObj interface implementation for the schema.
	 */
	IGiKbGenBindTableObj getGenBindTableObj();

	/**
	 *	Get the GenFile interface for the schema.
	 *
	 *	@return	The IGiKbGenFileTableObj interface implementation for the schema.
	 */
	IGiKbGenFileTableObj getGenFileTableObj();

	/**
	 *	Get the GenItem interface for the schema.
	 *
	 *	@return	The IGiKbGenItemTableObj interface implementation for the schema.
	 */
	IGiKbGenItemTableObj getGenItemTableObj();

	/**
	 *	Get the GenIterator interface for the schema.
	 *
	 *	@return	The IGiKbGenIteratorTableObj interface implementation for the schema.
	 */
	IGiKbGenIteratorTableObj getGenIteratorTableObj();

	/**
	 *	Get the GenReference interface for the schema.
	 *
	 *	@return	The IGiKbGenReferenceTableObj interface implementation for the schema.
	 */
	IGiKbGenReferenceTableObj getGenReferenceTableObj();

	/**
	 *	Get the GenRule interface for the schema.
	 *
	 *	@return	The IGiKbGenRuleTableObj interface implementation for the schema.
	 */
	IGiKbGenRuleTableObj getGenRuleTableObj();

	/**
	 *	Get the GenTrunc interface for the schema.
	 *
	 *	@return	The IGiKbGenTruncTableObj interface implementation for the schema.
	 */
	IGiKbGenTruncTableObj getGenTruncTableObj();

	/**
	 *	Get the HostNode interface for the schema.
	 *
	 *	@return	The IGiKbHostNodeTableObj interface implementation for the schema.
	 */
	IGiKbHostNodeTableObj getHostNodeTableObj();

	/**
	 *	Get the RuleCart interface for the schema.
	 *
	 *	@return	The IGiKbRuleCartTableObj interface implementation for the schema.
	 */
	IGiKbRuleCartTableObj getRuleCartTableObj();

	/**
	 *	Get the RuleType interface for the schema.
	 *
	 *	@return	The IGiKbRuleTypeTableObj interface implementation for the schema.
	 */
	IGiKbRuleTypeTableObj getRuleTypeTableObj();

	/**
	 *	Get the SecApp interface for the schema.
	 *
	 *	@return	The IGiKbSecAppTableObj interface implementation for the schema.
	 */
	IGiKbSecAppTableObj getSecAppTableObj();

	/**
	 *	Get the SecDevice interface for the schema.
	 *
	 *	@return	The IGiKbSecDeviceTableObj interface implementation for the schema.
	 */
	IGiKbSecDeviceTableObj getSecDeviceTableObj();

	/**
	 *	Get the SecForm interface for the schema.
	 *
	 *	@return	The IGiKbSecFormTableObj interface implementation for the schema.
	 */
	IGiKbSecFormTableObj getSecFormTableObj();

	/**
	 *	Get the SecGroup interface for the schema.
	 *
	 *	@return	The IGiKbSecGroupTableObj interface implementation for the schema.
	 */
	IGiKbSecGroupTableObj getSecGroupTableObj();

	/**
	 *	Get the SecGroupForm interface for the schema.
	 *
	 *	@return	The IGiKbSecGroupFormTableObj interface implementation for the schema.
	 */
	IGiKbSecGroupFormTableObj getSecGroupFormTableObj();

	/**
	 *	Get the SecGrpInc interface for the schema.
	 *
	 *	@return	The IGiKbSecGrpIncTableObj interface implementation for the schema.
	 */
	IGiKbSecGrpIncTableObj getSecGrpIncTableObj();

	/**
	 *	Get the SecGrpMemb interface for the schema.
	 *
	 *	@return	The IGiKbSecGrpMembTableObj interface implementation for the schema.
	 */
	IGiKbSecGrpMembTableObj getSecGrpMembTableObj();

	/**
	 *	Get the SecSession interface for the schema.
	 *
	 *	@return	The IGiKbSecSessionTableObj interface implementation for the schema.
	 */
	IGiKbSecSessionTableObj getSecSessionTableObj();

	/**
	 *	Get the SecUser interface for the schema.
	 *
	 *	@return	The IGiKbSecUserTableObj interface implementation for the schema.
	 */
	IGiKbSecUserTableObj getSecUserTableObj();

	/**
	 *	Get the SysCluster interface for the schema.
	 *
	 *	@return	The IGiKbSysClusterTableObj interface implementation for the schema.
	 */
	IGiKbSysClusterTableObj getSysClusterTableObj();

	/**
	 *	Get the TSecGroup interface for the schema.
	 *
	 *	@return	The IGiKbTSecGroupTableObj interface implementation for the schema.
	 */
	IGiKbTSecGroupTableObj getTSecGroupTableObj();

	/**
	 *	Get the TSecGrpInc interface for the schema.
	 *
	 *	@return	The IGiKbTSecGrpIncTableObj interface implementation for the schema.
	 */
	IGiKbTSecGrpIncTableObj getTSecGrpIncTableObj();

	/**
	 *	Get the TSecGrpMemb interface for the schema.
	 *
	 *	@return	The IGiKbTSecGrpMembTableObj interface implementation for the schema.
	 */
	IGiKbTSecGrpMembTableObj getTSecGrpMembTableObj();

	/**
	 *	Get the Tenant interface for the schema.
	 *
	 *	@return	The IGiKbTenantTableObj interface implementation for the schema.
	 */
	IGiKbTenantTableObj getTenantTableObj();

	/**
	 *	Get the Tool interface for the schema.
	 *
	 *	@return	The IGiKbToolTableObj interface implementation for the schema.
	 */
	IGiKbToolTableObj getToolTableObj();

	/**
	 *	Get the ToolSet interface for the schema.
	 *
	 *	@return	The IGiKbToolSetTableObj interface implementation for the schema.
	 */
	IGiKbToolSetTableObj getToolSetTableObj();
}
