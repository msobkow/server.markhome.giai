
// Description: Java JPA Factory interface for TableInfo.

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

import server.markhome.giai.v1_1.secure.secureprotobj.*;

/*
 *	ISecureTableInfoFactory interface for TableInfo
 */
public interface ISecureTableInfoFactory extends ISecureProtTableInfoFactory
{

	/**
	 *	Allocate a primary history key for TableInfo instances.
	 *
	 *	@return	The new instance.
	 */
	ISecureTableInfoHPKey newHPKey();

	/**
	 *	Allocate a protected primary history key for TableInfo instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	ISecureProtTableInfoHPKey asProtected(ISecureTableInfoHPKey src);

	/**
	 *	Allocate a public primary history key for TableInfo instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	ISecurePubTableInfoHPKey asPublic(ISecureTableInfoHPKey src);

	/**
	 *	Allocate a TableNameIdx key over TableInfo instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureTableInfoByTableNameIdxKey newByTableNameIdxKey();

	/**
	 *	Allocate a protected TableNameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtTableInfoByTableNameIdxKey asProtected(ISecureTableInfoByTableNameIdxKey src);

	/**
	 *	Allocate a public TableNameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubTableInfoByTableNameIdxKey asPublic(ISecureTableInfoByTableNameIdxKey src);

	/**
	 *	Allocate a SuperNameIdx key over TableInfo instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureTableInfoBySuperNameIdxKey newBySuperNameIdxKey();

	/**
	 *	Allocate a protected SuperNameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtTableInfoBySuperNameIdxKey asProtected(ISecureTableInfoBySuperNameIdxKey src);

	/**
	 *	Allocate a public SuperNameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubTableInfoBySuperNameIdxKey asPublic(ISecureTableInfoBySuperNameIdxKey src);

	/**
	 *	Allocate a SchemaNameIdx key over TableInfo instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureTableInfoBySchemaNameIdxKey newBySchemaNameIdxKey();

	/**
	 *	Allocate a protected SchemaNameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtTableInfoBySchemaNameIdxKey asProtected(ISecureTableInfoBySchemaNameIdxKey src);

	/**
	 *	Allocate a public SchemaNameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubTableInfoBySchemaNameIdxKey asPublic(ISecureTableInfoBySchemaNameIdxKey src);

	/**
	 *	Allocate a SchemaBkCodeIdx key over TableInfo instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureTableInfoBySchemaBkCodeIdxKey newBySchemaBkCodeIdxKey();

	/**
	 *	Allocate a protected SchemaBkCodeIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtTableInfoBySchemaBkCodeIdxKey asProtected(ISecureTableInfoBySchemaBkCodeIdxKey src);

	/**
	 *	Allocate a public SchemaBkCodeIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubTableInfoBySchemaBkCodeIdxKey asPublic(ISecureTableInfoBySchemaBkCodeIdxKey src);

	/**
	 *	Allocate a SchemaRTCodeIdx key over TableInfo instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureTableInfoBySchemaRTCodeIdxKey newBySchemaRTCodeIdxKey();

	/**
	 *	Allocate a protected SchemaRTCodeIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtTableInfoBySchemaRTCodeIdxKey asProtected(ISecureTableInfoBySchemaRTCodeIdxKey src);

	/**
	 *	Allocate a public SchemaRTCodeIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubTableInfoBySchemaRTCodeIdxKey asPublic(ISecureTableInfoBySchemaRTCodeIdxKey src);

	/**
	 *	Allocate a TableInfo interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public ISecureTableInfo newRec();

	/**
	 *	Allocate a protected TableInfo interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtTableInfo asProtected(ISecureTableInfo src);

	/**
	 *	Allocate a public TableInfo interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubTableInfo asPublic(ISecureTableInfo src);

	/**
	 *	Allocate a TableInfo history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public ISecureTableInfoH newHRec();

	/**
	 *	Allocate a protected TableInfo history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtTableInfoH asProtected(ISecureTableInfoH src);

	/**
	 *	Allocate a public TableInfo history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubTableInfoH asPublic(ISecureTableInfoH src);

}
