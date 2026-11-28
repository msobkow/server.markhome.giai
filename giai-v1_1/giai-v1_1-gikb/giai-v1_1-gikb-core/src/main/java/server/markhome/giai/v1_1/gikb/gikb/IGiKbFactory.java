// Description: Java 25 interface for a GiKb data object factory.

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

package server.markhome.giai.v1_1.gikb.gikb;

public interface IGiKbFactory
{
	/**
	 *	Get the Cluster Factory interface for the schema.
	 *
	 *	@return	The Cluster Factory interface for the schema.
	 */
	public IGiKbClusterFactory getFactoryCluster();

	/**
	 *	Get the DefClass Factory interface for the schema.
	 *
	 *	@return	The DefClass Factory interface for the schema.
	 */
	public IGiKbDefClassFactory getFactoryDefClass();

	/**
	 *	Get the GelBoilerplate Factory interface for the schema.
	 *
	 *	@return	The GelBoilerplate Factory interface for the schema.
	 */
	public IGiKbGelBoilerplateFactory getFactoryGelBoilerplate();

	/**
	 *	Get the GelBuiltin Factory interface for the schema.
	 *
	 *	@return	The GelBuiltin Factory interface for the schema.
	 */
	public IGiKbGelBuiltinFactory getFactoryGelBuiltin();

	/**
	 *	Get the GelCache Factory interface for the schema.
	 *
	 *	@return	The GelCache Factory interface for the schema.
	 */
	public IGiKbGelCacheFactory getFactoryGelCache();

	/**
	 *	Get the GelCall Factory interface for the schema.
	 *
	 *	@return	The GelCall Factory interface for the schema.
	 */
	public IGiKbGelCallFactory getFactoryGelCall();

	/**
	 *	Get the GelConstrain Factory interface for the schema.
	 *
	 *	@return	The GelConstrain Factory interface for the schema.
	 */
	public IGiKbGelConstrainFactory getFactoryGelConstrain();

	/**
	 *	Get the GelCounter Factory interface for the schema.
	 *
	 *	@return	The GelCounter Factory interface for the schema.
	 */
	public IGiKbGelCounterFactory getFactoryGelCounter();

	/**
	 *	Get the GelError Factory interface for the schema.
	 *
	 *	@return	The GelError Factory interface for the schema.
	 */
	public IGiKbGelErrorFactory getFactoryGelError();

	/**
	 *	Get the GelExecutable Factory interface for the schema.
	 *
	 *	@return	The GelExecutable Factory interface for the schema.
	 */
	public IGiKbGelExecutableFactory getFactoryGelExecutable();

	/**
	 *	Get the GelExpansion Factory interface for the schema.
	 *
	 *	@return	The GelExpansion Factory interface for the schema.
	 */
	public IGiKbGelExpansionFactory getFactoryGelExpansion();

	/**
	 *	Get the GelInstruction Factory interface for the schema.
	 *
	 *	@return	The GelInstruction Factory interface for the schema.
	 */
	public IGiKbGelInstructionFactory getFactoryGelInstruction();

	/**
	 *	Get the GelIterator Factory interface for the schema.
	 *
	 *	@return	The GelIterator Factory interface for the schema.
	 */
	public IGiKbGelIteratorFactory getFactoryGelIterator();

	/**
	 *	Get the GelModifier Factory interface for the schema.
	 *
	 *	@return	The GelModifier Factory interface for the schema.
	 */
	public IGiKbGelModifierFactory getFactoryGelModifier();

	/**
	 *	Get the GelPop Factory interface for the schema.
	 *
	 *	@return	The GelPop Factory interface for the schema.
	 */
	public IGiKbGelPopFactory getFactoryGelPop();

	/**
	 *	Get the GelPrefixLine Factory interface for the schema.
	 *
	 *	@return	The GelPrefixLine Factory interface for the schema.
	 */
	public IGiKbGelPrefixLineFactory getFactoryGelPrefixLine();

	/**
	 *	Get the GelReference Factory interface for the schema.
	 *
	 *	@return	The GelReference Factory interface for the schema.
	 */
	public IGiKbGelReferenceFactory getFactoryGelReference();

	/**
	 *	Get the GelSequence Factory interface for the schema.
	 *
	 *	@return	The GelSequence Factory interface for the schema.
	 */
	public IGiKbGelSequenceFactory getFactoryGelSequence();

	/**
	 *	Get the GelSpread Factory interface for the schema.
	 *
	 *	@return	The GelSpread Factory interface for the schema.
	 */
	public IGiKbGelSpreadFactory getFactoryGelSpread();

	/**
	 *	Get the GelSwitch Factory interface for the schema.
	 *
	 *	@return	The GelSwitch Factory interface for the schema.
	 */
	public IGiKbGelSwitchFactory getFactoryGelSwitch();

	/**
	 *	Get the GelSwitchLimb Factory interface for the schema.
	 *
	 *	@return	The GelSwitchLimb Factory interface for the schema.
	 */
	public IGiKbGelSwitchLimbFactory getFactoryGelSwitchLimb();

	/**
	 *	Get the GenBind Factory interface for the schema.
	 *
	 *	@return	The GenBind Factory interface for the schema.
	 */
	public IGiKbGenBindFactory getFactoryGenBind();

	/**
	 *	Get the GenFile Factory interface for the schema.
	 *
	 *	@return	The GenFile Factory interface for the schema.
	 */
	public IGiKbGenFileFactory getFactoryGenFile();

	/**
	 *	Get the GenItem Factory interface for the schema.
	 *
	 *	@return	The GenItem Factory interface for the schema.
	 */
	public IGiKbGenItemFactory getFactoryGenItem();

	/**
	 *	Get the GenIterator Factory interface for the schema.
	 *
	 *	@return	The GenIterator Factory interface for the schema.
	 */
	public IGiKbGenIteratorFactory getFactoryGenIterator();

	/**
	 *	Get the GenReference Factory interface for the schema.
	 *
	 *	@return	The GenReference Factory interface for the schema.
	 */
	public IGiKbGenReferenceFactory getFactoryGenReference();

	/**
	 *	Get the GenRule Factory interface for the schema.
	 *
	 *	@return	The GenRule Factory interface for the schema.
	 */
	public IGiKbGenRuleFactory getFactoryGenRule();

	/**
	 *	Get the GenTrunc Factory interface for the schema.
	 *
	 *	@return	The GenTrunc Factory interface for the schema.
	 */
	public IGiKbGenTruncFactory getFactoryGenTrunc();

	/**
	 *	Get the HostNode Factory interface for the schema.
	 *
	 *	@return	The HostNode Factory interface for the schema.
	 */
	public IGiKbHostNodeFactory getFactoryHostNode();

	/**
	 *	Get the RuleCart Factory interface for the schema.
	 *
	 *	@return	The RuleCart Factory interface for the schema.
	 */
	public IGiKbRuleCartFactory getFactoryRuleCart();

	/**
	 *	Get the RuleType Factory interface for the schema.
	 *
	 *	@return	The RuleType Factory interface for the schema.
	 */
	public IGiKbRuleTypeFactory getFactoryRuleType();

	/**
	 *	Get the SecApp Factory interface for the schema.
	 *
	 *	@return	The SecApp Factory interface for the schema.
	 */
	public IGiKbSecAppFactory getFactorySecApp();

	/**
	 *	Get the SecDevice Factory interface for the schema.
	 *
	 *	@return	The SecDevice Factory interface for the schema.
	 */
	public IGiKbSecDeviceFactory getFactorySecDevice();

	/**
	 *	Get the SecForm Factory interface for the schema.
	 *
	 *	@return	The SecForm Factory interface for the schema.
	 */
	public IGiKbSecFormFactory getFactorySecForm();

	/**
	 *	Get the SecGroup Factory interface for the schema.
	 *
	 *	@return	The SecGroup Factory interface for the schema.
	 */
	public IGiKbSecGroupFactory getFactorySecGroup();

	/**
	 *	Get the SecGroupForm Factory interface for the schema.
	 *
	 *	@return	The SecGroupForm Factory interface for the schema.
	 */
	public IGiKbSecGroupFormFactory getFactorySecGroupForm();

	/**
	 *	Get the SecGrpInc Factory interface for the schema.
	 *
	 *	@return	The SecGrpInc Factory interface for the schema.
	 */
	public IGiKbSecGrpIncFactory getFactorySecGrpInc();

	/**
	 *	Get the SecGrpMemb Factory interface for the schema.
	 *
	 *	@return	The SecGrpMemb Factory interface for the schema.
	 */
	public IGiKbSecGrpMembFactory getFactorySecGrpMemb();

	/**
	 *	Get the SecSession Factory interface for the schema.
	 *
	 *	@return	The SecSession Factory interface for the schema.
	 */
	public IGiKbSecSessionFactory getFactorySecSession();

	/**
	 *	Get the SecUser Factory interface for the schema.
	 *
	 *	@return	The SecUser Factory interface for the schema.
	 */
	public IGiKbSecUserFactory getFactorySecUser();

	/**
	 *	Get the SysCluster Factory interface for the schema.
	 *
	 *	@return	The SysCluster Factory interface for the schema.
	 */
	public IGiKbSysClusterFactory getFactorySysCluster();

	/**
	 *	Get the TSecGroup Factory interface for the schema.
	 *
	 *	@return	The TSecGroup Factory interface for the schema.
	 */
	public IGiKbTSecGroupFactory getFactoryTSecGroup();

	/**
	 *	Get the TSecGrpInc Factory interface for the schema.
	 *
	 *	@return	The TSecGrpInc Factory interface for the schema.
	 */
	public IGiKbTSecGrpIncFactory getFactoryTSecGrpInc();

	/**
	 *	Get the TSecGrpMemb Factory interface for the schema.
	 *
	 *	@return	The TSecGrpMemb Factory interface for the schema.
	 */
	public IGiKbTSecGrpMembFactory getFactoryTSecGrpMemb();

	/**
	 *	Get the Tenant Factory interface for the schema.
	 *
	 *	@return	The Tenant Factory interface for the schema.
	 */
	public IGiKbTenantFactory getFactoryTenant();

	/**
	 *	Get the Tool Factory interface for the schema.
	 *
	 *	@return	The Tool Factory interface for the schema.
	 */
	public IGiKbToolFactory getFactoryTool();

	/**
	 *	Get the ToolSet Factory interface for the schema.
	 *
	 *	@return	The ToolSet Factory interface for the schema.
	 */
	public IGiKbToolSetFactory getFactoryToolSet();

}
