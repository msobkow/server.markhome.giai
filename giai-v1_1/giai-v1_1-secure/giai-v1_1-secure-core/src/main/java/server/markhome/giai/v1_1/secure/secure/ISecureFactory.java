// Description: Java 25 interface for a Secure data object factory.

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

package server.markhome.giai.v1_1.secure.secure;

public interface ISecureFactory
{
	/**
	 *	Get the Cluster Factory interface for the schema.
	 *
	 *	@return	The Cluster Factory interface for the schema.
	 */
	public ISecureClusterFactory getFactoryCluster();

	/**
	 *	Get the ISOCcy Factory interface for the schema.
	 *
	 *	@return	The ISOCcy Factory interface for the schema.
	 */
	public ISecureISOCcyFactory getFactoryISOCcy();

	/**
	 *	Get the ISOCtry Factory interface for the schema.
	 *
	 *	@return	The ISOCtry Factory interface for the schema.
	 */
	public ISecureISOCtryFactory getFactoryISOCtry();

	/**
	 *	Get the ISOCtryCcy Factory interface for the schema.
	 *
	 *	@return	The ISOCtryCcy Factory interface for the schema.
	 */
	public ISecureISOCtryCcyFactory getFactoryISOCtryCcy();

	/**
	 *	Get the ISOCtryLang Factory interface for the schema.
	 *
	 *	@return	The ISOCtryLang Factory interface for the schema.
	 */
	public ISecureISOCtryLangFactory getFactoryISOCtryLang();

	/**
	 *	Get the ISOLang Factory interface for the schema.
	 *
	 *	@return	The ISOLang Factory interface for the schema.
	 */
	public ISecureISOLangFactory getFactoryISOLang();

	/**
	 *	Get the ISOTZone Factory interface for the schema.
	 *
	 *	@return	The ISOTZone Factory interface for the schema.
	 */
	public ISecureISOTZoneFactory getFactoryISOTZone();

	/**
	 *	Get the SecClusGrp Factory interface for the schema.
	 *
	 *	@return	The SecClusGrp Factory interface for the schema.
	 */
	public ISecureSecClusGrpFactory getFactorySecClusGrp();

	/**
	 *	Get the SecClusGrpMemb Factory interface for the schema.
	 *
	 *	@return	The SecClusGrpMemb Factory interface for the schema.
	 */
	public ISecureSecClusGrpMembFactory getFactorySecClusGrpMemb();

	/**
	 *	Get the SecClusRole Factory interface for the schema.
	 *
	 *	@return	The SecClusRole Factory interface for the schema.
	 */
	public ISecureSecClusRoleFactory getFactorySecClusRole();

	/**
	 *	Get the SecClusRoleMemb Factory interface for the schema.
	 *
	 *	@return	The SecClusRoleMemb Factory interface for the schema.
	 */
	public ISecureSecClusRoleMembFactory getFactorySecClusRoleMemb();

	/**
	 *	Get the SecSession Factory interface for the schema.
	 *
	 *	@return	The SecSession Factory interface for the schema.
	 */
	public ISecureSecSessionFactory getFactorySecSession();

	/**
	 *	Get the SecSysGrp Factory interface for the schema.
	 *
	 *	@return	The SecSysGrp Factory interface for the schema.
	 */
	public ISecureSecSysGrpFactory getFactorySecSysGrp();

	/**
	 *	Get the SecSysGrpInc Factory interface for the schema.
	 *
	 *	@return	The SecSysGrpInc Factory interface for the schema.
	 */
	public ISecureSecSysGrpIncFactory getFactorySecSysGrpInc();

	/**
	 *	Get the SecSysGrpMemb Factory interface for the schema.
	 *
	 *	@return	The SecSysGrpMemb Factory interface for the schema.
	 */
	public ISecureSecSysGrpMembFactory getFactorySecSysGrpMemb();

	/**
	 *	Get the SecSysRole Factory interface for the schema.
	 *
	 *	@return	The SecSysRole Factory interface for the schema.
	 */
	public ISecureSecSysRoleFactory getFactorySecSysRole();

	/**
	 *	Get the SecSysRoleEnables Factory interface for the schema.
	 *
	 *	@return	The SecSysRoleEnables Factory interface for the schema.
	 */
	public ISecureSecSysRoleEnablesFactory getFactorySecSysRoleEnables();

	/**
	 *	Get the SecSysRoleMemb Factory interface for the schema.
	 *
	 *	@return	The SecSysRoleMemb Factory interface for the schema.
	 */
	public ISecureSecSysRoleMembFactory getFactorySecSysRoleMemb();

	/**
	 *	Get the SecTentGrp Factory interface for the schema.
	 *
	 *	@return	The SecTentGrp Factory interface for the schema.
	 */
	public ISecureSecTentGrpFactory getFactorySecTentGrp();

	/**
	 *	Get the SecTentGrpMemb Factory interface for the schema.
	 *
	 *	@return	The SecTentGrpMemb Factory interface for the schema.
	 */
	public ISecureSecTentGrpMembFactory getFactorySecTentGrpMemb();

	/**
	 *	Get the SecTentRole Factory interface for the schema.
	 *
	 *	@return	The SecTentRole Factory interface for the schema.
	 */
	public ISecureSecTentRoleFactory getFactorySecTentRole();

	/**
	 *	Get the SecTentRoleMemb Factory interface for the schema.
	 *
	 *	@return	The SecTentRoleMemb Factory interface for the schema.
	 */
	public ISecureSecTentRoleMembFactory getFactorySecTentRoleMemb();

	/**
	 *	Get the SecUser Factory interface for the schema.
	 *
	 *	@return	The SecUser Factory interface for the schema.
	 */
	public ISecureSecUserFactory getFactorySecUser();

	/**
	 *	Get the SecUserEMConf Factory interface for the schema.
	 *
	 *	@return	The SecUserEMConf Factory interface for the schema.
	 */
	public ISecureSecUserEMConfFactory getFactorySecUserEMConf();

	/**
	 *	Get the SecUserPWHistory Factory interface for the schema.
	 *
	 *	@return	The SecUserPWHistory Factory interface for the schema.
	 */
	public ISecureSecUserPWHistoryFactory getFactorySecUserPWHistory();

	/**
	 *	Get the SecUserPWReset Factory interface for the schema.
	 *
	 *	@return	The SecUserPWReset Factory interface for the schema.
	 */
	public ISecureSecUserPWResetFactory getFactorySecUserPWReset();

	/**
	 *	Get the SecUserPassword Factory interface for the schema.
	 *
	 *	@return	The SecUserPassword Factory interface for the schema.
	 */
	public ISecureSecUserPasswordFactory getFactorySecUserPassword();

	/**
	 *	Get the SysCluster Factory interface for the schema.
	 *
	 *	@return	The SysCluster Factory interface for the schema.
	 */
	public ISecureSysClusterFactory getFactorySysCluster();

	/**
	 *	Get the TableInfo Factory interface for the schema.
	 *
	 *	@return	The TableInfo Factory interface for the schema.
	 */
	public ISecureTableInfoFactory getFactoryTableInfo();

	/**
	 *	Get the Tenant Factory interface for the schema.
	 *
	 *	@return	The Tenant Factory interface for the schema.
	 */
	public ISecureTenantFactory getFactoryTenant();

}
