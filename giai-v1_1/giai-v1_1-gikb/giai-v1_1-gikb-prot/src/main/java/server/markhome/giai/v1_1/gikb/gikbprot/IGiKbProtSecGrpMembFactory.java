
// Description: Java Protected Factory interface for SecGrpMemb.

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

package server.markhome.giai.v1_1.gikb.gikbprot;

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
import server.markhome.giai.v1_1.gikb.gikbpub.*;
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;
import server.markhome.giai.v1_1.gikb.gikbprotobj.*;

/*
 *	IGiKbProtSecGrpMembFactory protected interface for SecGrpMemb
 */
public interface IGiKbProtSecGrpMembFactory extends IGiKbPubSecGrpMembFactory
{

	/**
	 *	Allocate a primary key for SecGrpMemb instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecGrpMembPKey newProtPKey();

	/**
	 *	Allocate a public key for SecGrpMemb instances from a protected key.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecGrpMembPKey asPublic(IGiKbProtSecGrpMembPKey src);

	/**
	 *	Allocate a protected primary history key for SecGrpMemb instances.
	 *
	 *	@return	The new instance.
	 */
	IGiKbProtSecGrpMembHPKey newProtHPKey();

	/**
	 *	Allocate a public primary history key for SecGrpMemb instances from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	IGiKbPubSecGrpMembHPKey asPublic(IGiKbProtSecGrpMembHPKey src);

	/**
	 *	Allocate a protected ClusterIdx key over protected SecGrpMemb instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecGrpMembByClusterIdxKey newProtByClusterIdxKey();

	/**
	 *	Allocate a public ClusterIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecGrpMembByClusterIdxKey asPublic(IGiKbProtSecGrpMembByClusterIdxKey src);

	/**
	 *	Allocate a protected GroupIdx key over protected SecGrpMemb instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecGrpMembByGroupIdxKey newProtByGroupIdxKey();

	/**
	 *	Allocate a public GroupIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecGrpMembByGroupIdxKey asPublic(IGiKbProtSecGrpMembByGroupIdxKey src);

	/**
	 *	Allocate a protected UserIdx key over protected SecGrpMemb instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecGrpMembByUserIdxKey newProtByUserIdxKey();

	/**
	 *	Allocate a public UserIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecGrpMembByUserIdxKey asPublic(IGiKbProtSecGrpMembByUserIdxKey src);

	/**
	 *	Allocate a protected UUserIdx key over protected SecGrpMemb instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecGrpMembByUUserIdxKey newProtByUUserIdxKey();

	/**
	 *	Allocate a public UUserIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecGrpMembByUUserIdxKey asPublic(IGiKbProtSecGrpMembByUUserIdxKey src);

	/**
	 *	Allocate a protected SecGrpMemb interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecGrpMemb newProtRec();

	/**
	 *	Allocate a public SecGrpMemb interface from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecGrpMemb asPublic(IGiKbProtSecGrpMemb src);

	/**
	 *	Allocate a protected SecGrpMemb history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecGrpMembH newProtHRec();

	/**
	 *	Allocate a public SecGrpMemb history interface implementation from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecGrpMembH asPublic(IGiKbProtSecGrpMembH src);

}
