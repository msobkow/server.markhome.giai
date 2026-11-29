
// Description: Java JPA Factory interface for License.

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

package server.markhome.giai.v1_1.internet.internet;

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

import server.markhome.giai.v1_1.internet.internetprotobj.*;

/*
 *	IInterNetLicenseFactory interface for License
 */
public interface IInterNetLicenseFactory extends IInterNetProtLicenseFactory
{

	/**
	 *	Allocate a primary history key for License instances.
	 *
	 *	@return	The new instance.
	 */
	IInterNetLicenseHPKey newHPKey();

	/**
	 *	Allocate a protected primary history key for License instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IInterNetProtLicenseHPKey asProtected(IInterNetLicenseHPKey src);

	/**
	 *	Allocate a public primary history key for License instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IInterNetPubLicenseHPKey asPublic(IInterNetLicenseHPKey src);

	/**
	 *	Allocate a LicnTenantIdx key over License instances.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetLicenseByLicnTenantIdxKey newByLicnTenantIdxKey();

	/**
	 *	Allocate a protected LicnTenantIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtLicenseByLicnTenantIdxKey asProtected(IInterNetLicenseByLicnTenantIdxKey src);

	/**
	 *	Allocate a public LicnTenantIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubLicenseByLicnTenantIdxKey asPublic(IInterNetLicenseByLicnTenantIdxKey src);

	/**
	 *	Allocate a DomainIdx key over License instances.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetLicenseByDomainIdxKey newByDomainIdxKey();

	/**
	 *	Allocate a protected DomainIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtLicenseByDomainIdxKey asProtected(IInterNetLicenseByDomainIdxKey src);

	/**
	 *	Allocate a public DomainIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubLicenseByDomainIdxKey asPublic(IInterNetLicenseByDomainIdxKey src);

	/**
	 *	Allocate a UNameIdx key over License instances.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetLicenseByUNameIdxKey newByUNameIdxKey();

	/**
	 *	Allocate a protected UNameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtLicenseByUNameIdxKey asProtected(IInterNetLicenseByUNameIdxKey src);

	/**
	 *	Allocate a public UNameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubLicenseByUNameIdxKey asPublic(IInterNetLicenseByUNameIdxKey src);

	/**
	 *	Allocate a License interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetLicense newRec();

	/**
	 *	Allocate a protected License interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtLicense asProtected(IInterNetLicense src);

	/**
	 *	Allocate a public License interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubLicense asPublic(IInterNetLicense src);

	/**
	 *	Allocate a License history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetLicenseH newHRec();

	/**
	 *	Allocate a protected License history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtLicenseH asProtected(IInterNetLicenseH src);

	/**
	 *	Allocate a public License history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubLicenseH asPublic(IInterNetLicenseH src);

}
