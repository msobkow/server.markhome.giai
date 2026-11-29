
// Description: Java JPA Factory interface for GenItem.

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

import java.lang.reflect.*;
import java.net.*;
import java.rmi.*;
import java.sql.*;
import java.text.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;

import server.markhome.giai.v1_1.gikb.gikbprotobj.*;

/*
 *	IGiKbGenItemFactory interface for GenItem
 */
public interface IGiKbGenItemFactory extends IGiKbProtGenItemFactory
{

	/**
	 *	Allocate a primary key for GenItem instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGenItemPKey newPKey();

	/**
	 *	Allocate a protected key for GenItem instances from a private key.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGenItemPKey asProtected(IGiKbGenItemPKey src);

	/**
	 *	Allocate a public key for GenItem instances from a private key.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenItemPKey asPublic(IGiKbGenItemPKey src);

	/**
	 *	Allocate a primary history key for GenItem instances.
	 *
	 *	@return	The new instance.
	 */
	IGiKbGenItemHPKey newHPKey();

	/**
	 *	Allocate a protected primary history key for GenItem instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IGiKbProtGenItemHPKey asProtected(IGiKbGenItemHPKey src);

	/**
	 *	Allocate a public primary history key for GenItem instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IGiKbPubGenItemHPKey asPublic(IGiKbGenItemHPKey src);

	/**
	 *	Allocate a TenantIdx key over GenItem instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGenItemByTenantIdxKey newByTenantIdxKey();

	/**
	 *	Allocate a protected TenantIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGenItemByTenantIdxKey asProtected(IGiKbGenItemByTenantIdxKey src);

	/**
	 *	Allocate a public TenantIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenItemByTenantIdxKey asPublic(IGiKbGenItemByTenantIdxKey src);

	/**
	 *	Allocate a CartIdx key over GenItem instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGenItemByCartIdxKey newByCartIdxKey();

	/**
	 *	Allocate a protected CartIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGenItemByCartIdxKey asProtected(IGiKbGenItemByCartIdxKey src);

	/**
	 *	Allocate a public CartIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenItemByCartIdxKey asPublic(IGiKbGenItemByCartIdxKey src);

	/**
	 *	Allocate a RuleTypeIdx key over GenItem instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGenItemByRuleTypeIdxKey newByRuleTypeIdxKey();

	/**
	 *	Allocate a protected RuleTypeIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGenItemByRuleTypeIdxKey asProtected(IGiKbGenItemByRuleTypeIdxKey src);

	/**
	 *	Allocate a public RuleTypeIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenItemByRuleTypeIdxKey asPublic(IGiKbGenItemByRuleTypeIdxKey src);

	/**
	 *	Allocate a ToolSetIdx key over GenItem instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGenItemByToolSetIdxKey newByToolSetIdxKey();

	/**
	 *	Allocate a protected ToolSetIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGenItemByToolSetIdxKey asProtected(IGiKbGenItemByToolSetIdxKey src);

	/**
	 *	Allocate a public ToolSetIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenItemByToolSetIdxKey asPublic(IGiKbGenItemByToolSetIdxKey src);

	/**
	 *	Allocate a ScopeIdx key over GenItem instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGenItemByScopeIdxKey newByScopeIdxKey();

	/**
	 *	Allocate a protected ScopeIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGenItemByScopeIdxKey asProtected(IGiKbGenItemByScopeIdxKey src);

	/**
	 *	Allocate a public ScopeIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenItemByScopeIdxKey asPublic(IGiKbGenItemByScopeIdxKey src);

	/**
	 *	Allocate a GenDefIdx key over GenItem instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGenItemByGenDefIdxKey newByGenDefIdxKey();

	/**
	 *	Allocate a protected GenDefIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGenItemByGenDefIdxKey asProtected(IGiKbGenItemByGenDefIdxKey src);

	/**
	 *	Allocate a public GenDefIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenItemByGenDefIdxKey asPublic(IGiKbGenItemByGenDefIdxKey src);

	/**
	 *	Allocate a AltIdx key over GenItem instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGenItemByAltIdxKey newByAltIdxKey();

	/**
	 *	Allocate a protected AltIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGenItemByAltIdxKey asProtected(IGiKbGenItemByAltIdxKey src);

	/**
	 *	Allocate a public AltIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenItemByAltIdxKey asPublic(IGiKbGenItemByAltIdxKey src);

	/**
	 *	Allocate a GelExecIdx key over GenItem instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGenItemByGelExecIdxKey newByGelExecIdxKey();

	/**
	 *	Allocate a protected GelExecIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGenItemByGelExecIdxKey asProtected(IGiKbGenItemByGelExecIdxKey src);

	/**
	 *	Allocate a public GelExecIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenItemByGelExecIdxKey asPublic(IGiKbGenItemByGelExecIdxKey src);

	/**
	 *	Allocate a ProbeIdx key over GenItem instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGenItemByProbeIdxKey newByProbeIdxKey();

	/**
	 *	Allocate a protected ProbeIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGenItemByProbeIdxKey asProtected(IGiKbGenItemByProbeIdxKey src);

	/**
	 *	Allocate a public ProbeIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenItemByProbeIdxKey asPublic(IGiKbGenItemByProbeIdxKey src);

	/**
	 *	Allocate a GenItem interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGenItem newRec();

	/**
	 *	Allocate a protected GenItem interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGenItem asProtected(IGiKbGenItem src);

	/**
	 *	Allocate a public GenItem interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenItem asPublic(IGiKbGenItem src);

	/**
	 *	Allocate a GenItem history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGenItemH newHRec();

	/**
	 *	Allocate a protected GenItem history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGenItemH asProtected(IGiKbGenItemH src);

	/**
	 *	Allocate a public GenItem history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenItemH asPublic(IGiKbGenItemH src);

}
