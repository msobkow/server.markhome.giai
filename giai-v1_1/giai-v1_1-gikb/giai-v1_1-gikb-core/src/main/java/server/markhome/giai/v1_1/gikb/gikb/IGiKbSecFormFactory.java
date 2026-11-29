
// Description: Java JPA Factory interface for SecForm.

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
 *	IGiKbSecFormFactory interface for SecForm
 */
public interface IGiKbSecFormFactory extends IGiKbProtSecFormFactory
{

	/**
	 *	Allocate a primary key for SecForm instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecFormPKey newPKey();

	/**
	 *	Allocate a protected key for SecForm instances from a private key.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecFormPKey asProtected(IGiKbSecFormPKey src);

	/**
	 *	Allocate a public key for SecForm instances from a private key.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecFormPKey asPublic(IGiKbSecFormPKey src);

	/**
	 *	Allocate a primary history key for SecForm instances.
	 *
	 *	@return	The new instance.
	 */
	IGiKbSecFormHPKey newHPKey();

	/**
	 *	Allocate a protected primary history key for SecForm instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IGiKbProtSecFormHPKey asProtected(IGiKbSecFormHPKey src);

	/**
	 *	Allocate a public primary history key for SecForm instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IGiKbPubSecFormHPKey asPublic(IGiKbSecFormHPKey src);

	/**
	 *	Allocate a ClusterIdx key over SecForm instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecFormByClusterIdxKey newByClusterIdxKey();

	/**
	 *	Allocate a protected ClusterIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecFormByClusterIdxKey asProtected(IGiKbSecFormByClusterIdxKey src);

	/**
	 *	Allocate a public ClusterIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecFormByClusterIdxKey asPublic(IGiKbSecFormByClusterIdxKey src);

	/**
	 *	Allocate a SecAppIdx key over SecForm instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecFormBySecAppIdxKey newBySecAppIdxKey();

	/**
	 *	Allocate a protected SecAppIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecFormBySecAppIdxKey asProtected(IGiKbSecFormBySecAppIdxKey src);

	/**
	 *	Allocate a public SecAppIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecFormBySecAppIdxKey asPublic(IGiKbSecFormBySecAppIdxKey src);

	/**
	 *	Allocate a UJEEServletIdx key over SecForm instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecFormByUJEEServletIdxKey newByUJEEServletIdxKey();

	/**
	 *	Allocate a protected UJEEServletIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecFormByUJEEServletIdxKey asProtected(IGiKbSecFormByUJEEServletIdxKey src);

	/**
	 *	Allocate a public UJEEServletIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecFormByUJEEServletIdxKey asPublic(IGiKbSecFormByUJEEServletIdxKey src);

	/**
	 *	Allocate a SecForm interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecForm newRec();

	/**
	 *	Allocate a protected SecForm interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecForm asProtected(IGiKbSecForm src);

	/**
	 *	Allocate a public SecForm interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecForm asPublic(IGiKbSecForm src);

	/**
	 *	Allocate a SecForm history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecFormH newHRec();

	/**
	 *	Allocate a protected SecForm history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecFormH asProtected(IGiKbSecFormH src);

	/**
	 *	Allocate a public SecForm history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecFormH asPublic(IGiKbSecFormH src);

}
