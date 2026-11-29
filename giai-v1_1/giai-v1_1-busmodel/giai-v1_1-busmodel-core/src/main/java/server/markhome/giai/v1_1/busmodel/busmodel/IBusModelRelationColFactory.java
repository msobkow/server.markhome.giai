
// Description: Java JPA Factory interface for RelationCol.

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
 *	IBusModelRelationColFactory interface for RelationCol
 */
public interface IBusModelRelationColFactory extends IBusModelProtRelationColFactory
{

	/**
	 *	Allocate a primary history key for RelationCol instances.
	 *
	 *	@return	The new instance.
	 */
	IBusModelRelationColHPKey newHPKey();

	/**
	 *	Allocate a protected primary history key for RelationCol instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IBusModelProtRelationColHPKey asProtected(IBusModelRelationColHPKey src);

	/**
	 *	Allocate a public primary history key for RelationCol instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IBusModelPubRelationColHPKey asPublic(IBusModelRelationColHPKey src);

	/**
	 *	Allocate a UNameIdx key over RelationCol instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelRelationColByUNameIdxKey newByUNameIdxKey();

	/**
	 *	Allocate a protected UNameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtRelationColByUNameIdxKey asProtected(IBusModelRelationColByUNameIdxKey src);

	/**
	 *	Allocate a public UNameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubRelationColByUNameIdxKey asPublic(IBusModelRelationColByUNameIdxKey src);

	/**
	 *	Allocate a RelationIdx key over RelationCol instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelRelationColByRelationIdxKey newByRelationIdxKey();

	/**
	 *	Allocate a protected RelationIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtRelationColByRelationIdxKey asProtected(IBusModelRelationColByRelationIdxKey src);

	/**
	 *	Allocate a public RelationIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubRelationColByRelationIdxKey asPublic(IBusModelRelationColByRelationIdxKey src);

	/**
	 *	Allocate a DefSchemaIdx key over RelationCol instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelRelationColByDefSchemaIdxKey newByDefSchemaIdxKey();

	/**
	 *	Allocate a protected DefSchemaIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtRelationColByDefSchemaIdxKey asProtected(IBusModelRelationColByDefSchemaIdxKey src);

	/**
	 *	Allocate a public DefSchemaIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubRelationColByDefSchemaIdxKey asPublic(IBusModelRelationColByDefSchemaIdxKey src);

	/**
	 *	Allocate a FromColIdx key over RelationCol instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelRelationColByFromColIdxKey newByFromColIdxKey();

	/**
	 *	Allocate a protected FromColIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtRelationColByFromColIdxKey asProtected(IBusModelRelationColByFromColIdxKey src);

	/**
	 *	Allocate a public FromColIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubRelationColByFromColIdxKey asPublic(IBusModelRelationColByFromColIdxKey src);

	/**
	 *	Allocate a ToColIdx key over RelationCol instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelRelationColByToColIdxKey newByToColIdxKey();

	/**
	 *	Allocate a protected ToColIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtRelationColByToColIdxKey asProtected(IBusModelRelationColByToColIdxKey src);

	/**
	 *	Allocate a public ToColIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubRelationColByToColIdxKey asPublic(IBusModelRelationColByToColIdxKey src);

	/**
	 *	Allocate a PrevIdx key over RelationCol instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelRelationColByPrevIdxKey newByPrevIdxKey();

	/**
	 *	Allocate a protected PrevIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtRelationColByPrevIdxKey asProtected(IBusModelRelationColByPrevIdxKey src);

	/**
	 *	Allocate a public PrevIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubRelationColByPrevIdxKey asPublic(IBusModelRelationColByPrevIdxKey src);

	/**
	 *	Allocate a NextIdx key over RelationCol instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelRelationColByNextIdxKey newByNextIdxKey();

	/**
	 *	Allocate a protected NextIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtRelationColByNextIdxKey asProtected(IBusModelRelationColByNextIdxKey src);

	/**
	 *	Allocate a public NextIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubRelationColByNextIdxKey asPublic(IBusModelRelationColByNextIdxKey src);

	/**
	 *	Allocate a RelPrevIdx key over RelationCol instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelRelationColByRelPrevIdxKey newByRelPrevIdxKey();

	/**
	 *	Allocate a protected RelPrevIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtRelationColByRelPrevIdxKey asProtected(IBusModelRelationColByRelPrevIdxKey src);

	/**
	 *	Allocate a public RelPrevIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubRelationColByRelPrevIdxKey asPublic(IBusModelRelationColByRelPrevIdxKey src);

	/**
	 *	Allocate a RelNextIdx key over RelationCol instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelRelationColByRelNextIdxKey newByRelNextIdxKey();

	/**
	 *	Allocate a protected RelNextIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtRelationColByRelNextIdxKey asProtected(IBusModelRelationColByRelNextIdxKey src);

	/**
	 *	Allocate a public RelNextIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubRelationColByRelNextIdxKey asPublic(IBusModelRelationColByRelNextIdxKey src);

	/**
	 *	Allocate a RelationCol interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelRelationCol newRec();

	/**
	 *	Allocate a protected RelationCol interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtRelationCol asProtected(IBusModelRelationCol src);

	/**
	 *	Allocate a public RelationCol interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubRelationCol asPublic(IBusModelRelationCol src);

	/**
	 *	Allocate a RelationCol history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelRelationColH newHRec();

	/**
	 *	Allocate a protected RelationCol history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtRelationColH asProtected(IBusModelRelationColH src);

	/**
	 *	Allocate a public RelationCol history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubRelationColH asPublic(IBusModelRelationColH src);

}
