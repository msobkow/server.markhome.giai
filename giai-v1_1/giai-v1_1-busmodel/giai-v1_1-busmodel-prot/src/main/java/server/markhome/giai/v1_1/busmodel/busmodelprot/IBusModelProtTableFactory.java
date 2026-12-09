
// Description: Java Protected Factory interface for Table.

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

package server.markhome.giai.v1_1.busmodel.busmodelprot;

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
import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.internet.internetpub.*;
import server.markhome.giai.v1_1.fractal.gikbpub.*;
import server.markhome.giai.v1_1.busmodel.busmodelpub.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.fractal.gikbpubobj.*;
import server.markhome.giai.v1_1.busmodel.busmodelpubobj.*;
import server.markhome.giai.v1_1.busmodel.busmodelprotobj.*;

/*
 *	IBusModelProtTableFactory protected interface for Table
 */
public interface IBusModelProtTableFactory extends IBusModelPubTableFactory
{

	/**
	 *	Allocate a protected SchemaDefIdx key over protected Table instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtTableBySchemaDefIdxKey newProtBySchemaDefIdxKey();

	/**
	 *	Allocate a public SchemaDefIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubTableBySchemaDefIdxKey asPublic(IBusModelProtTableBySchemaDefIdxKey src);

	/**
	 *	Allocate a protected CodeVisIdx key over protected Table instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtTableByCodeVisIdxKey newProtByCodeVisIdxKey();

	/**
	 *	Allocate a public CodeVisIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubTableByCodeVisIdxKey asPublic(IBusModelProtTableByCodeVisIdxKey src);

	/**
	 *	Allocate a protected SchemaCodeVisIdx key over protected Table instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtTableBySchemaCodeVisIdxKey newProtBySchemaCodeVisIdxKey();

	/**
	 *	Allocate a public SchemaCodeVisIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubTableBySchemaCodeVisIdxKey asPublic(IBusModelProtTableBySchemaCodeVisIdxKey src);

	/**
	 *	Allocate a protected DefSchemaIdx key over protected Table instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtTableByDefSchemaIdxKey newProtByDefSchemaIdxKey();

	/**
	 *	Allocate a public DefSchemaIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubTableByDefSchemaIdxKey asPublic(IBusModelProtTableByDefSchemaIdxKey src);

	/**
	 *	Allocate a protected UNameIdx key over protected Table instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtTableByUNameIdxKey newProtByUNameIdxKey();

	/**
	 *	Allocate a public UNameIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubTableByUNameIdxKey asPublic(IBusModelProtTableByUNameIdxKey src);

	/**
	 *	Allocate a protected SchemaCdIdx key over protected Table instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtTableBySchemaCdIdxKey newProtBySchemaCdIdxKey();

	/**
	 *	Allocate a public SchemaCdIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubTableBySchemaCdIdxKey asPublic(IBusModelProtTableBySchemaCdIdxKey src);

	/**
	 *	Allocate a protected PrimaryIndexIdx key over protected Table instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtTableByPrimaryIndexIdxKey newProtByPrimaryIndexIdxKey();

	/**
	 *	Allocate a public PrimaryIndexIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubTableByPrimaryIndexIdxKey asPublic(IBusModelProtTableByPrimaryIndexIdxKey src);

	/**
	 *	Allocate a protected LookupIndexIdx key over protected Table instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtTableByLookupIndexIdxKey newProtByLookupIndexIdxKey();

	/**
	 *	Allocate a public LookupIndexIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubTableByLookupIndexIdxKey asPublic(IBusModelProtTableByLookupIndexIdxKey src);

	/**
	 *	Allocate a protected AltIndexIdx key over protected Table instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtTableByAltIndexIdxKey newProtByAltIndexIdxKey();

	/**
	 *	Allocate a public AltIndexIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubTableByAltIndexIdxKey asPublic(IBusModelProtTableByAltIndexIdxKey src);

	/**
	 *	Allocate a protected QualTableIdx key over protected Table instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtTableByQualTableIdxKey newProtByQualTableIdxKey();

	/**
	 *	Allocate a public QualTableIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubTableByQualTableIdxKey asPublic(IBusModelProtTableByQualTableIdxKey src);

	/**
	 *	Allocate a protected Table interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtTable newProtRec();

	/**
	 *	Allocate a public Table interface from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubTable asPublic(IBusModelProtTable src);

	/**
	 *	Allocate a protected Table history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtTableH newProtHRec();

	/**
	 *	Allocate a public Table history interface implementation from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubTableH asPublic(IBusModelProtTableH src);

}
