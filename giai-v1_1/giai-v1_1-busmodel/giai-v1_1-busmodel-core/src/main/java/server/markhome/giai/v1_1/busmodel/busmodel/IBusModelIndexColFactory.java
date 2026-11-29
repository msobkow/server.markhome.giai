
// Description: Java JPA Factory interface for IndexCol.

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
 *	IBusModelIndexColFactory interface for IndexCol
 */
public interface IBusModelIndexColFactory extends IBusModelProtIndexColFactory
{

	/**
	 *	Allocate a primary history key for IndexCol instances.
	 *
	 *	@return	The new instance.
	 */
	IBusModelIndexColHPKey newHPKey();

	/**
	 *	Allocate a protected primary history key for IndexCol instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IBusModelProtIndexColHPKey asProtected(IBusModelIndexColHPKey src);

	/**
	 *	Allocate a public primary history key for IndexCol instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IBusModelPubIndexColHPKey asPublic(IBusModelIndexColHPKey src);

	/**
	 *	Allocate a UNameIdx key over IndexCol instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelIndexColByUNameIdxKey newByUNameIdxKey();

	/**
	 *	Allocate a protected UNameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtIndexColByUNameIdxKey asProtected(IBusModelIndexColByUNameIdxKey src);

	/**
	 *	Allocate a public UNameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubIndexColByUNameIdxKey asPublic(IBusModelIndexColByUNameIdxKey src);

	/**
	 *	Allocate a IndexIdx key over IndexCol instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelIndexColByIndexIdxKey newByIndexIdxKey();

	/**
	 *	Allocate a protected IndexIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtIndexColByIndexIdxKey asProtected(IBusModelIndexColByIndexIdxKey src);

	/**
	 *	Allocate a public IndexIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubIndexColByIndexIdxKey asPublic(IBusModelIndexColByIndexIdxKey src);

	/**
	 *	Allocate a DefSchemaIdx key over IndexCol instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelIndexColByDefSchemaIdxKey newByDefSchemaIdxKey();

	/**
	 *	Allocate a protected DefSchemaIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtIndexColByDefSchemaIdxKey asProtected(IBusModelIndexColByDefSchemaIdxKey src);

	/**
	 *	Allocate a public DefSchemaIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubIndexColByDefSchemaIdxKey asPublic(IBusModelIndexColByDefSchemaIdxKey src);

	/**
	 *	Allocate a ColIdx key over IndexCol instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelIndexColByColIdxKey newByColIdxKey();

	/**
	 *	Allocate a protected ColIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtIndexColByColIdxKey asProtected(IBusModelIndexColByColIdxKey src);

	/**
	 *	Allocate a public ColIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubIndexColByColIdxKey asPublic(IBusModelIndexColByColIdxKey src);

	/**
	 *	Allocate a PrevIdx key over IndexCol instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelIndexColByPrevIdxKey newByPrevIdxKey();

	/**
	 *	Allocate a protected PrevIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtIndexColByPrevIdxKey asProtected(IBusModelIndexColByPrevIdxKey src);

	/**
	 *	Allocate a public PrevIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubIndexColByPrevIdxKey asPublic(IBusModelIndexColByPrevIdxKey src);

	/**
	 *	Allocate a NextIdx key over IndexCol instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelIndexColByNextIdxKey newByNextIdxKey();

	/**
	 *	Allocate a protected NextIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtIndexColByNextIdxKey asProtected(IBusModelIndexColByNextIdxKey src);

	/**
	 *	Allocate a public NextIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubIndexColByNextIdxKey asPublic(IBusModelIndexColByNextIdxKey src);

	/**
	 *	Allocate a IdxPrevIdx key over IndexCol instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelIndexColByIdxPrevIdxKey newByIdxPrevIdxKey();

	/**
	 *	Allocate a protected IdxPrevIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtIndexColByIdxPrevIdxKey asProtected(IBusModelIndexColByIdxPrevIdxKey src);

	/**
	 *	Allocate a public IdxPrevIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubIndexColByIdxPrevIdxKey asPublic(IBusModelIndexColByIdxPrevIdxKey src);

	/**
	 *	Allocate a IdxNextIdx key over IndexCol instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelIndexColByIdxNextIdxKey newByIdxNextIdxKey();

	/**
	 *	Allocate a protected IdxNextIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtIndexColByIdxNextIdxKey asProtected(IBusModelIndexColByIdxNextIdxKey src);

	/**
	 *	Allocate a public IdxNextIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubIndexColByIdxNextIdxKey asPublic(IBusModelIndexColByIdxNextIdxKey src);

	/**
	 *	Allocate a IndexCol interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelIndexCol newRec();

	/**
	 *	Allocate a protected IndexCol interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtIndexCol asProtected(IBusModelIndexCol src);

	/**
	 *	Allocate a public IndexCol interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubIndexCol asPublic(IBusModelIndexCol src);

	/**
	 *	Allocate a IndexCol history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelIndexColH newHRec();

	/**
	 *	Allocate a protected IndexCol history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtIndexColH asProtected(IBusModelIndexColH src);

	/**
	 *	Allocate a public IndexCol history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubIndexColH asPublic(IBusModelIndexColH src);

}
