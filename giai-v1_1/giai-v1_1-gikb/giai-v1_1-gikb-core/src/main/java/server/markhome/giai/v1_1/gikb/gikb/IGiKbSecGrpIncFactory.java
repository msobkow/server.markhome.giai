
// Description: Java JPA Factory interface for SecGrpInc.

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
 *	IGiKbSecGrpIncFactory interface for SecGrpInc
 */
public interface IGiKbSecGrpIncFactory extends IGiKbProtSecGrpIncFactory
{

	/**
	 *	Allocate a primary key for SecGrpInc instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecGrpIncPKey newPKey();

	/**
	 *	Allocate a protected key for SecGrpInc instances from a private key.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecGrpIncPKey asProtected(IGiKbSecGrpIncPKey src);

	/**
	 *	Allocate a public key for SecGrpInc instances from a private key.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecGrpIncPKey asPublic(IGiKbSecGrpIncPKey src);

	/**
	 *	Allocate a primary history key for SecGrpInc instances.
	 *
	 *	@return	The new instance.
	 */
	IGiKbSecGrpIncHPKey newHPKey();

	/**
	 *	Allocate a protected primary history key for SecGrpInc instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IGiKbProtSecGrpIncHPKey asProtected(IGiKbSecGrpIncHPKey src);

	/**
	 *	Allocate a public primary history key for SecGrpInc instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IGiKbPubSecGrpIncHPKey asPublic(IGiKbSecGrpIncHPKey src);

	/**
	 *	Allocate a ClusterIdx key over SecGrpInc instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecGrpIncByClusterIdxKey newByClusterIdxKey();

	/**
	 *	Allocate a protected ClusterIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecGrpIncByClusterIdxKey asProtected(IGiKbSecGrpIncByClusterIdxKey src);

	/**
	 *	Allocate a public ClusterIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecGrpIncByClusterIdxKey asPublic(IGiKbSecGrpIncByClusterIdxKey src);

	/**
	 *	Allocate a GroupIdx key over SecGrpInc instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecGrpIncByGroupIdxKey newByGroupIdxKey();

	/**
	 *	Allocate a protected GroupIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecGrpIncByGroupIdxKey asProtected(IGiKbSecGrpIncByGroupIdxKey src);

	/**
	 *	Allocate a public GroupIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecGrpIncByGroupIdxKey asPublic(IGiKbSecGrpIncByGroupIdxKey src);

	/**
	 *	Allocate a IncludeIdx key over SecGrpInc instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecGrpIncByIncludeIdxKey newByIncludeIdxKey();

	/**
	 *	Allocate a protected IncludeIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecGrpIncByIncludeIdxKey asProtected(IGiKbSecGrpIncByIncludeIdxKey src);

	/**
	 *	Allocate a public IncludeIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecGrpIncByIncludeIdxKey asPublic(IGiKbSecGrpIncByIncludeIdxKey src);

	/**
	 *	Allocate a UIncludeIdx key over SecGrpInc instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecGrpIncByUIncludeIdxKey newByUIncludeIdxKey();

	/**
	 *	Allocate a protected UIncludeIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecGrpIncByUIncludeIdxKey asProtected(IGiKbSecGrpIncByUIncludeIdxKey src);

	/**
	 *	Allocate a public UIncludeIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecGrpIncByUIncludeIdxKey asPublic(IGiKbSecGrpIncByUIncludeIdxKey src);

	/**
	 *	Allocate a SecGrpInc interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecGrpInc newRec();

	/**
	 *	Allocate a protected SecGrpInc interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecGrpInc asProtected(IGiKbSecGrpInc src);

	/**
	 *	Allocate a public SecGrpInc interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecGrpInc asPublic(IGiKbSecGrpInc src);

	/**
	 *	Allocate a SecGrpInc history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecGrpIncH newHRec();

	/**
	 *	Allocate a protected SecGrpInc history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecGrpIncH asProtected(IGiKbSecGrpIncH src);

	/**
	 *	Allocate a public SecGrpInc history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecGrpIncH asPublic(IGiKbSecGrpIncH src);

}
