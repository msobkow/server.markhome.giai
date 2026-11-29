
// Description: Java JPA Factory interface for Relation.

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
 *	IBusModelRelationFactory interface for Relation
 */
public interface IBusModelRelationFactory extends IBusModelProtRelationFactory
{

	/**
	 *	Allocate a UNameIdx key over Relation instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelRelationByUNameIdxKey newByUNameIdxKey();

	/**
	 *	Allocate a protected UNameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtRelationByUNameIdxKey asProtected(IBusModelRelationByUNameIdxKey src);

	/**
	 *	Allocate a public UNameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubRelationByUNameIdxKey asPublic(IBusModelRelationByUNameIdxKey src);

	/**
	 *	Allocate a RelTableIdx key over Relation instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelRelationByRelTableIdxKey newByRelTableIdxKey();

	/**
	 *	Allocate a protected RelTableIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtRelationByRelTableIdxKey asProtected(IBusModelRelationByRelTableIdxKey src);

	/**
	 *	Allocate a public RelTableIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubRelationByRelTableIdxKey asPublic(IBusModelRelationByRelTableIdxKey src);

	/**
	 *	Allocate a RelCodeVisIdx key over Relation instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelRelationByRelCodeVisIdxKey newByRelCodeVisIdxKey();

	/**
	 *	Allocate a protected RelCodeVisIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtRelationByRelCodeVisIdxKey asProtected(IBusModelRelationByRelCodeVisIdxKey src);

	/**
	 *	Allocate a public RelCodeVisIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubRelationByRelCodeVisIdxKey asPublic(IBusModelRelationByRelCodeVisIdxKey src);

	/**
	 *	Allocate a RelTableCodeVisX key over Relation instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelRelationByRelTableCodeVisXKey newByRelTableCodeVisXKey();

	/**
	 *	Allocate a protected RelTableCodeVisX key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtRelationByRelTableCodeVisXKey asProtected(IBusModelRelationByRelTableCodeVisXKey src);

	/**
	 *	Allocate a public RelTableCodeVisX key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubRelationByRelTableCodeVisXKey asPublic(IBusModelRelationByRelTableCodeVisXKey src);

	/**
	 *	Allocate a DefSchemaIdx key over Relation instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelRelationByDefSchemaIdxKey newByDefSchemaIdxKey();

	/**
	 *	Allocate a protected DefSchemaIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtRelationByDefSchemaIdxKey asProtected(IBusModelRelationByDefSchemaIdxKey src);

	/**
	 *	Allocate a public DefSchemaIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubRelationByDefSchemaIdxKey asPublic(IBusModelRelationByDefSchemaIdxKey src);

	/**
	 *	Allocate a FromKeyIdx key over Relation instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelRelationByFromKeyIdxKey newByFromKeyIdxKey();

	/**
	 *	Allocate a protected FromKeyIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtRelationByFromKeyIdxKey asProtected(IBusModelRelationByFromKeyIdxKey src);

	/**
	 *	Allocate a public FromKeyIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubRelationByFromKeyIdxKey asPublic(IBusModelRelationByFromKeyIdxKey src);

	/**
	 *	Allocate a ToTblIdx key over Relation instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelRelationByToTblIdxKey newByToTblIdxKey();

	/**
	 *	Allocate a protected ToTblIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtRelationByToTblIdxKey asProtected(IBusModelRelationByToTblIdxKey src);

	/**
	 *	Allocate a public ToTblIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubRelationByToTblIdxKey asPublic(IBusModelRelationByToTblIdxKey src);

	/**
	 *	Allocate a ToKeyIdx key over Relation instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelRelationByToKeyIdxKey newByToKeyIdxKey();

	/**
	 *	Allocate a protected ToKeyIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtRelationByToKeyIdxKey asProtected(IBusModelRelationByToKeyIdxKey src);

	/**
	 *	Allocate a public ToKeyIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubRelationByToKeyIdxKey asPublic(IBusModelRelationByToKeyIdxKey src);

	/**
	 *	Allocate a NarrowedIdx key over Relation instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelRelationByNarrowedIdxKey newByNarrowedIdxKey();

	/**
	 *	Allocate a protected NarrowedIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtRelationByNarrowedIdxKey asProtected(IBusModelRelationByNarrowedIdxKey src);

	/**
	 *	Allocate a public NarrowedIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubRelationByNarrowedIdxKey asPublic(IBusModelRelationByNarrowedIdxKey src);

	/**
	 *	Allocate a Relation interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelRelation newRec();

	/**
	 *	Allocate a protected Relation interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtRelation asProtected(IBusModelRelation src);

	/**
	 *	Allocate a public Relation interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubRelation asPublic(IBusModelRelation src);

	/**
	 *	Allocate a Relation history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelRelationH newHRec();

	/**
	 *	Allocate a protected Relation history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtRelationH asProtected(IBusModelRelationH src);

	/**
	 *	Allocate a public Relation history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubRelationH asPublic(IBusModelRelationH src);

}
