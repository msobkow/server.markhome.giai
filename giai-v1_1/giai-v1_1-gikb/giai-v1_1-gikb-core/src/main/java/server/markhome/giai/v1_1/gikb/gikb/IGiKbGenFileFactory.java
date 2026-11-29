
// Description: Java JPA Factory interface for GenFile.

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
 *	IGiKbGenFileFactory interface for GenFile
 */
public interface IGiKbGenFileFactory extends IGiKbProtGenFileFactory
{

	/**
	 *	Allocate a XSrcBundle key over GenFile instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGenFileByXSrcBundleKey newByXSrcBundleKey();

	/**
	 *	Allocate a protected XSrcBundle key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGenFileByXSrcBundleKey asProtected(IGiKbGenFileByXSrcBundleKey src);

	/**
	 *	Allocate a public XSrcBundle key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenFileByXSrcBundleKey asPublic(IGiKbGenFileByXSrcBundleKey src);

	/**
	 *	Allocate a XModName key over GenFile instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGenFileByXModNameKey newByXModNameKey();

	/**
	 *	Allocate a protected XModName key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGenFileByXModNameKey asProtected(IGiKbGenFileByXModNameKey src);

	/**
	 *	Allocate a public XModName key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenFileByXModNameKey asPublic(IGiKbGenFileByXModNameKey src);

	/**
	 *	Allocate a XBasePkg key over GenFile instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGenFileByXBasePkgKey newByXBasePkgKey();

	/**
	 *	Allocate a protected XBasePkg key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGenFileByXBasePkgKey asProtected(IGiKbGenFileByXBasePkgKey src);

	/**
	 *	Allocate a public XBasePkg key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenFileByXBasePkgKey asPublic(IGiKbGenFileByXBasePkgKey src);

	/**
	 *	Allocate a XSubPkg key over GenFile instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGenFileByXSubPkgKey newByXSubPkgKey();

	/**
	 *	Allocate a protected XSubPkg key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGenFileByXSubPkgKey asProtected(IGiKbGenFileByXSubPkgKey src);

	/**
	 *	Allocate a public XSubPkg key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenFileByXSubPkgKey asPublic(IGiKbGenFileByXSubPkgKey src);

	/**
	 *	Allocate a XExpClsName key over GenFile instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGenFileByXExpClsNameKey newByXExpClsNameKey();

	/**
	 *	Allocate a protected XExpClsName key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGenFileByXExpClsNameKey asProtected(IGiKbGenFileByXExpClsNameKey src);

	/**
	 *	Allocate a public XExpClsName key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenFileByXExpClsNameKey asPublic(IGiKbGenFileByXExpClsNameKey src);

	/**
	 *	Allocate a XExpKeyName key over GenFile instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGenFileByXExpKeyNameKey newByXExpKeyNameKey();

	/**
	 *	Allocate a protected XExpKeyName key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGenFileByXExpKeyNameKey asProtected(IGiKbGenFileByXExpKeyNameKey src);

	/**
	 *	Allocate a public XExpKeyName key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenFileByXExpKeyNameKey asPublic(IGiKbGenFileByXExpKeyNameKey src);

	/**
	 *	Allocate a XExpFileName key over GenFile instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGenFileByXExpFileNameKey newByXExpFileNameKey();

	/**
	 *	Allocate a protected XExpFileName key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGenFileByXExpFileNameKey asProtected(IGiKbGenFileByXExpFileNameKey src);

	/**
	 *	Allocate a public XExpFileName key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenFileByXExpFileNameKey asPublic(IGiKbGenFileByXExpFileNameKey src);

	/**
	 *	Allocate a GenFile interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGenFile newRec();

	/**
	 *	Allocate a protected GenFile interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGenFile asProtected(IGiKbGenFile src);

	/**
	 *	Allocate a public GenFile interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenFile asPublic(IGiKbGenFile src);

	/**
	 *	Allocate a GenFile history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbGenFileH newHRec();

	/**
	 *	Allocate a protected GenFile history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtGenFileH asProtected(IGiKbGenFileH src);

	/**
	 *	Allocate a public GenFile history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubGenFileH asPublic(IGiKbGenFileH src);

}
