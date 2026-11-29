
// Description: Java JPA Factory interface for Table.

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

package server.markhome.giai.v1_1.busmodel.busmodel;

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

import server.markhome.giai.v1_1.busmodel.busmodelprotobj.*;

/*
 *	IBusModelTableFactory interface for Table
 */
public interface IBusModelTableFactory extends IBusModelProtTableFactory
{

	/**
	 *	Allocate a SchemaDefIdx key over Table instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelTableBySchemaDefIdxKey newBySchemaDefIdxKey();

	/**
	 *	Allocate a protected SchemaDefIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtTableBySchemaDefIdxKey asProtected(IBusModelTableBySchemaDefIdxKey src);

	/**
	 *	Allocate a public SchemaDefIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubTableBySchemaDefIdxKey asPublic(IBusModelTableBySchemaDefIdxKey src);

	/**
	 *	Allocate a CodeVisIdx key over Table instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelTableByCodeVisIdxKey newByCodeVisIdxKey();

	/**
	 *	Allocate a protected CodeVisIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtTableByCodeVisIdxKey asProtected(IBusModelTableByCodeVisIdxKey src);

	/**
	 *	Allocate a public CodeVisIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubTableByCodeVisIdxKey asPublic(IBusModelTableByCodeVisIdxKey src);

	/**
	 *	Allocate a SchemaCodeVisIdx key over Table instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelTableBySchemaCodeVisIdxKey newBySchemaCodeVisIdxKey();

	/**
	 *	Allocate a protected SchemaCodeVisIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtTableBySchemaCodeVisIdxKey asProtected(IBusModelTableBySchemaCodeVisIdxKey src);

	/**
	 *	Allocate a public SchemaCodeVisIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubTableBySchemaCodeVisIdxKey asPublic(IBusModelTableBySchemaCodeVisIdxKey src);

	/**
	 *	Allocate a DefSchemaIdx key over Table instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelTableByDefSchemaIdxKey newByDefSchemaIdxKey();

	/**
	 *	Allocate a protected DefSchemaIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtTableByDefSchemaIdxKey asProtected(IBusModelTableByDefSchemaIdxKey src);

	/**
	 *	Allocate a public DefSchemaIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubTableByDefSchemaIdxKey asPublic(IBusModelTableByDefSchemaIdxKey src);

	/**
	 *	Allocate a UNameIdx key over Table instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelTableByUNameIdxKey newByUNameIdxKey();

	/**
	 *	Allocate a protected UNameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtTableByUNameIdxKey asProtected(IBusModelTableByUNameIdxKey src);

	/**
	 *	Allocate a public UNameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubTableByUNameIdxKey asPublic(IBusModelTableByUNameIdxKey src);

	/**
	 *	Allocate a SchemaCdIdx key over Table instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelTableBySchemaCdIdxKey newBySchemaCdIdxKey();

	/**
	 *	Allocate a protected SchemaCdIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtTableBySchemaCdIdxKey asProtected(IBusModelTableBySchemaCdIdxKey src);

	/**
	 *	Allocate a public SchemaCdIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubTableBySchemaCdIdxKey asPublic(IBusModelTableBySchemaCdIdxKey src);

	/**
	 *	Allocate a PrimaryIndexIdx key over Table instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelTableByPrimaryIndexIdxKey newByPrimaryIndexIdxKey();

	/**
	 *	Allocate a protected PrimaryIndexIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtTableByPrimaryIndexIdxKey asProtected(IBusModelTableByPrimaryIndexIdxKey src);

	/**
	 *	Allocate a public PrimaryIndexIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubTableByPrimaryIndexIdxKey asPublic(IBusModelTableByPrimaryIndexIdxKey src);

	/**
	 *	Allocate a LookupIndexIdx key over Table instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelTableByLookupIndexIdxKey newByLookupIndexIdxKey();

	/**
	 *	Allocate a protected LookupIndexIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtTableByLookupIndexIdxKey asProtected(IBusModelTableByLookupIndexIdxKey src);

	/**
	 *	Allocate a public LookupIndexIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubTableByLookupIndexIdxKey asPublic(IBusModelTableByLookupIndexIdxKey src);

	/**
	 *	Allocate a AltIndexIdx key over Table instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelTableByAltIndexIdxKey newByAltIndexIdxKey();

	/**
	 *	Allocate a protected AltIndexIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtTableByAltIndexIdxKey asProtected(IBusModelTableByAltIndexIdxKey src);

	/**
	 *	Allocate a public AltIndexIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubTableByAltIndexIdxKey asPublic(IBusModelTableByAltIndexIdxKey src);

	/**
	 *	Allocate a QualTableIdx key over Table instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelTableByQualTableIdxKey newByQualTableIdxKey();

	/**
	 *	Allocate a protected QualTableIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtTableByQualTableIdxKey asProtected(IBusModelTableByQualTableIdxKey src);

	/**
	 *	Allocate a public QualTableIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubTableByQualTableIdxKey asPublic(IBusModelTableByQualTableIdxKey src);

	/**
	 *	Allocate a Table interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelTable newRec();

	/**
	 *	Allocate a protected Table interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtTable asProtected(IBusModelTable src);

	/**
	 *	Allocate a public Table interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubTable asPublic(IBusModelTable src);

	/**
	 *	Allocate a Table history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelTableH newHRec();

	/**
	 *	Allocate a protected Table history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtTableH asProtected(IBusModelTableH src);

	/**
	 *	Allocate a public Table history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubTableH asPublic(IBusModelTableH src);

}
