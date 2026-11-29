
// Description: Java 25 Factory service implementation for GenFile buffers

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

package server.markhome.giai.v1_1.gikb.gikb.buff;

import java.lang.reflect.*;
import java.net.*;
import java.rmi.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.CFXmlUtil;
import server.markhome.giai.v1_1.gikb.gikbpub.*;
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;
import server.markhome.giai.v1_1.gikb.gikbprot.*;
import server.markhome.giai.v1_1.gikb.gikbprotobj.*;
import server.markhome.giai.v1_1.gikb.gikb.*;
import server.markhome.giai.v1_1.gikb.gikbobj.*;

/*
 *	Java 25 Factory service implementation for GenFile buffers.
 */
@Service("gikb11BuffGenFileFactoryService")
public class GiKbBuffGenFileFactoryService
	implements IGiKbGenFileFactory
{
	public GiKbBuffGenFileFactoryService() {
	}

	@Override
	public IGiKbGenFileByXSrcBundleKey newByXSrcBundleKey() {
		IGiKbGenFileByXSrcBundleKey key =
			new GiKbBuffGenFileByXSrcBundleKey();
		return( key );
	}

	public GiKbBuffGenFileByXSrcBundleKey ensureByXSrcBundleKey(IGiKbGenFileByXSrcBundleKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffGenFileByXSrcBundleKey) {
			return( (GiKbBuffGenFileByXSrcBundleKey)key );
		}
		else {
			GiKbBuffGenFileByXSrcBundleKey mapped = new GiKbBuffGenFileByXSrcBundleKey();
			mapped.setOptionalSourceBundleTenantId( key.getOptionalSourceBundleTenantId() );
			mapped.setOptionalSourceBundleGelCacheId( key.getOptionalSourceBundleGelCacheId() );
			mapped.setOptionalSourceBundleGelId( key.getOptionalSourceBundleGelId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbGenFileByXModNameKey newByXModNameKey() {
		IGiKbGenFileByXModNameKey key =
			new GiKbBuffGenFileByXModNameKey();
		return( key );
	}

	public GiKbBuffGenFileByXModNameKey ensureByXModNameKey(IGiKbGenFileByXModNameKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffGenFileByXModNameKey) {
			return( (GiKbBuffGenFileByXModNameKey)key );
		}
		else {
			GiKbBuffGenFileByXModNameKey mapped = new GiKbBuffGenFileByXModNameKey();
			mapped.setOptionalModuleNameTenantId( key.getOptionalModuleNameTenantId() );
			mapped.setOptionalModuleNameGelCacheId( key.getOptionalModuleNameGelCacheId() );
			mapped.setOptionalModuleNameGelId( key.getOptionalModuleNameGelId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbGenFileByXBasePkgKey newByXBasePkgKey() {
		IGiKbGenFileByXBasePkgKey key =
			new GiKbBuffGenFileByXBasePkgKey();
		return( key );
	}

	public GiKbBuffGenFileByXBasePkgKey ensureByXBasePkgKey(IGiKbGenFileByXBasePkgKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffGenFileByXBasePkgKey) {
			return( (GiKbBuffGenFileByXBasePkgKey)key );
		}
		else {
			GiKbBuffGenFileByXBasePkgKey mapped = new GiKbBuffGenFileByXBasePkgKey();
			mapped.setOptionalBasePackageTenantId( key.getOptionalBasePackageTenantId() );
			mapped.setOptionalBasePackageGelCacheId( key.getOptionalBasePackageGelCacheId() );
			mapped.setOptionalBasePackageGelId( key.getOptionalBasePackageGelId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbGenFileByXSubPkgKey newByXSubPkgKey() {
		IGiKbGenFileByXSubPkgKey key =
			new GiKbBuffGenFileByXSubPkgKey();
		return( key );
	}

	public GiKbBuffGenFileByXSubPkgKey ensureByXSubPkgKey(IGiKbGenFileByXSubPkgKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffGenFileByXSubPkgKey) {
			return( (GiKbBuffGenFileByXSubPkgKey)key );
		}
		else {
			GiKbBuffGenFileByXSubPkgKey mapped = new GiKbBuffGenFileByXSubPkgKey();
			mapped.setOptionalSubPackageTenantId( key.getOptionalSubPackageTenantId() );
			mapped.setOptionalSubPackageGelCacheId( key.getOptionalSubPackageGelCacheId() );
			mapped.setOptionalSubPackageGelId( key.getOptionalSubPackageGelId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbGenFileByXExpClsNameKey newByXExpClsNameKey() {
		IGiKbGenFileByXExpClsNameKey key =
			new GiKbBuffGenFileByXExpClsNameKey();
		return( key );
	}

	public GiKbBuffGenFileByXExpClsNameKey ensureByXExpClsNameKey(IGiKbGenFileByXExpClsNameKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffGenFileByXExpClsNameKey) {
			return( (GiKbBuffGenFileByXExpClsNameKey)key );
		}
		else {
			GiKbBuffGenFileByXExpClsNameKey mapped = new GiKbBuffGenFileByXExpClsNameKey();
			mapped.setOptionalExpansionClassNameTenantId( key.getOptionalExpansionClassNameTenantId() );
			mapped.setOptionalExpansionClassNameGelCacheId( key.getOptionalExpansionClassNameGelCacheId() );
			mapped.setOptionalExpansionClassNameGelId( key.getOptionalExpansionClassNameGelId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbGenFileByXExpKeyNameKey newByXExpKeyNameKey() {
		IGiKbGenFileByXExpKeyNameKey key =
			new GiKbBuffGenFileByXExpKeyNameKey();
		return( key );
	}

	public GiKbBuffGenFileByXExpKeyNameKey ensureByXExpKeyNameKey(IGiKbGenFileByXExpKeyNameKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffGenFileByXExpKeyNameKey) {
			return( (GiKbBuffGenFileByXExpKeyNameKey)key );
		}
		else {
			GiKbBuffGenFileByXExpKeyNameKey mapped = new GiKbBuffGenFileByXExpKeyNameKey();
			mapped.setOptionalExpansionKeyNameTenantId( key.getOptionalExpansionKeyNameTenantId() );
			mapped.setOptionalExpansionKeyNameGelCacheId( key.getOptionalExpansionKeyNameGelCacheId() );
			mapped.setOptionalExpansionKeyNameGelId( key.getOptionalExpansionKeyNameGelId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbGenFileByXExpFileNameKey newByXExpFileNameKey() {
		IGiKbGenFileByXExpFileNameKey key =
			new GiKbBuffGenFileByXExpFileNameKey();
		return( key );
	}

	public GiKbBuffGenFileByXExpFileNameKey ensureByXExpFileNameKey(IGiKbGenFileByXExpFileNameKey key) {
		if (key == null) {
			return( null );
		}
		else if (key instanceof GiKbBuffGenFileByXExpFileNameKey) {
			return( (GiKbBuffGenFileByXExpFileNameKey)key );
		}
		else {
			GiKbBuffGenFileByXExpFileNameKey mapped = new GiKbBuffGenFileByXExpFileNameKey();
			mapped.setOptionalExpansionFileNameTenantId( key.getOptionalExpansionFileNameTenantId() );
			mapped.setOptionalExpansionFileNameGelCacheId( key.getOptionalExpansionFileNameGelCacheId() );
			mapped.setOptionalExpansionFileNameGelId( key.getOptionalExpansionFileNameGelId() );
			return( mapped );
		}
	}

	@Override
	public IGiKbGenFile newRec() {
		IGiKbGenFile rec =
			new GiKbBuffGenFile();
		return( rec );
	}

	public GiKbBuffGenFile ensureRec(IGiKbGenFile rec) {
		if( rec == null ) {
			return( null );
		}
		else if (rec instanceof GiKbBuffGenFile) {
			return ((GiKbBuffGenFile)rec);
		}
		else {	
			switch (rec.getClassCode()) {
				case IGiKbGenFile.CLASS_CODE: {
					GiKbBuffGenFile mapped = new GiKbBuffGenFile();
					mapped.set(rec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureRec",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbGenFile",
						"Unsupported class code " + rec.getClassCode() + " is not a derivative of GiKbGenFile");
			}
		}
	}

	@Override
	public IGiKbGenFileH newHRec() {
		IGiKbGenFileH hrec =
			new GiKbBuffGenFileH();
		return( hrec );
	}

	public GiKbBuffGenFileH ensureHRec(IGiKbGenFileH hrec) {
		if( hrec == null ) {
			return( null );
		}
		else if (hrec instanceof GiKbBuffGenFileH) {
			return ((GiKbBuffGenFileH)hrec);
		}
		else {	
			switch (hrec.getClassCode()) {
				case IGiKbGenFile.CLASS_CODE: {
					GiKbBuffGenFileH mapped = new GiKbBuffGenFileH();
					mapped.set(hrec);
					return(mapped); }
				default:
					throw new CFUnsupportedClassException(getClass(), "ensureHRec",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbGenFile",
						"Unsupported class code " + hrec.getClassCode() + " is not a derivative of GiKbGenFile");
			}
		}
	}
}
