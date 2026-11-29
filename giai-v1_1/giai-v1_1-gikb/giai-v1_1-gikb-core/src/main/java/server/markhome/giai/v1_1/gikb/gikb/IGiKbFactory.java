// Description: Java 25 interface for a GiKb data object factory.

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
