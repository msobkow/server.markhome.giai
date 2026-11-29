
// Description: Java JPA Factory interface for ToolSet.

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
 *	IGiKbToolSetFactory interface for ToolSet
 */
public interface IGiKbToolSetFactory extends IGiKbProtToolSetFactory
{

	/**
	 *	Allocate a primary history key for ToolSet instances.
	 *
	 *	@return	The new instance.
	 */
	IGiKbToolSetHPKey newHPKey();

	/**
	 *	Allocate a protected primary history key for ToolSet instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IGiKbProtToolSetHPKey asProtected(IGiKbToolSetHPKey src);

	/**
	 *	Allocate a public primary history key for ToolSet instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IGiKbPubToolSetHPKey asPublic(IGiKbToolSetHPKey src);

	/**
	 *	Allocate a NameIdx key over ToolSet instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbToolSetByNameIdxKey newByNameIdxKey();

	/**
	 *	Allocate a protected NameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtToolSetByNameIdxKey asProtected(IGiKbToolSetByNameIdxKey src);

	/**
	 *	Allocate a public NameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubToolSetByNameIdxKey asPublic(IGiKbToolSetByNameIdxKey src);

	/**
	 *	Allocate a Tool0Idx key over ToolSet instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbToolSetByTool0IdxKey newByTool0IdxKey();

	/**
	 *	Allocate a protected Tool0Idx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtToolSetByTool0IdxKey asProtected(IGiKbToolSetByTool0IdxKey src);

	/**
	 *	Allocate a public Tool0Idx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubToolSetByTool0IdxKey asPublic(IGiKbToolSetByTool0IdxKey src);

	/**
	 *	Allocate a Tool1Idx key over ToolSet instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbToolSetByTool1IdxKey newByTool1IdxKey();

	/**
	 *	Allocate a protected Tool1Idx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtToolSetByTool1IdxKey asProtected(IGiKbToolSetByTool1IdxKey src);

	/**
	 *	Allocate a public Tool1Idx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubToolSetByTool1IdxKey asPublic(IGiKbToolSetByTool1IdxKey src);

	/**
	 *	Allocate a Tool2Idx key over ToolSet instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbToolSetByTool2IdxKey newByTool2IdxKey();

	/**
	 *	Allocate a protected Tool2Idx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtToolSetByTool2IdxKey asProtected(IGiKbToolSetByTool2IdxKey src);

	/**
	 *	Allocate a public Tool2Idx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubToolSetByTool2IdxKey asPublic(IGiKbToolSetByTool2IdxKey src);

	/**
	 *	Allocate a Tool3Idx key over ToolSet instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbToolSetByTool3IdxKey newByTool3IdxKey();

	/**
	 *	Allocate a protected Tool3Idx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtToolSetByTool3IdxKey asProtected(IGiKbToolSetByTool3IdxKey src);

	/**
	 *	Allocate a public Tool3Idx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubToolSetByTool3IdxKey asPublic(IGiKbToolSetByTool3IdxKey src);

	/**
	 *	Allocate a Tool4Idx key over ToolSet instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbToolSetByTool4IdxKey newByTool4IdxKey();

	/**
	 *	Allocate a protected Tool4Idx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtToolSetByTool4IdxKey asProtected(IGiKbToolSetByTool4IdxKey src);

	/**
	 *	Allocate a public Tool4Idx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubToolSetByTool4IdxKey asPublic(IGiKbToolSetByTool4IdxKey src);

	/**
	 *	Allocate a Tool5Idx key over ToolSet instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbToolSetByTool5IdxKey newByTool5IdxKey();

	/**
	 *	Allocate a protected Tool5Idx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtToolSetByTool5IdxKey asProtected(IGiKbToolSetByTool5IdxKey src);

	/**
	 *	Allocate a public Tool5Idx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubToolSetByTool5IdxKey asPublic(IGiKbToolSetByTool5IdxKey src);

	/**
	 *	Allocate a Tool6Idx key over ToolSet instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbToolSetByTool6IdxKey newByTool6IdxKey();

	/**
	 *	Allocate a protected Tool6Idx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtToolSetByTool6IdxKey asProtected(IGiKbToolSetByTool6IdxKey src);

	/**
	 *	Allocate a public Tool6Idx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubToolSetByTool6IdxKey asPublic(IGiKbToolSetByTool6IdxKey src);

	/**
	 *	Allocate a Tool7Idx key over ToolSet instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbToolSetByTool7IdxKey newByTool7IdxKey();

	/**
	 *	Allocate a protected Tool7Idx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtToolSetByTool7IdxKey asProtected(IGiKbToolSetByTool7IdxKey src);

	/**
	 *	Allocate a public Tool7Idx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubToolSetByTool7IdxKey asPublic(IGiKbToolSetByTool7IdxKey src);

	/**
	 *	Allocate a ToolSet interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbToolSet newRec();

	/**
	 *	Allocate a protected ToolSet interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtToolSet asProtected(IGiKbToolSet src);

	/**
	 *	Allocate a public ToolSet interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubToolSet asPublic(IGiKbToolSet src);

	/**
	 *	Allocate a ToolSet history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbToolSetH newHRec();

	/**
	 *	Allocate a protected ToolSet history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtToolSetH asProtected(IGiKbToolSetH src);

	/**
	 *	Allocate a public ToolSet history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubToolSetH asPublic(IGiKbToolSetH src);

}
