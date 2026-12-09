
// Description: Java Protected Factory interface for Param.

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
 *	IBusModelProtParamFactory protected interface for Param
 */
public interface IBusModelProtParamFactory extends IBusModelPubParamFactory
{

	/**
	 *	Allocate a protected primary history key for Param instances.
	 *
	 *	@return	The new instance.
	 */
	IBusModelProtParamHPKey newProtHPKey();

	/**
	 *	Allocate a public primary history key for Param instances from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	IBusModelPubParamHPKey asPublic(IBusModelProtParamHPKey src);

	/**
	 *	Allocate a protected UNameIdx key over protected Param instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtParamByUNameIdxKey newProtByUNameIdxKey();

	/**
	 *	Allocate a public UNameIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubParamByUNameIdxKey asPublic(IBusModelProtParamByUNameIdxKey src);

	/**
	 *	Allocate a protected ServerMethodIdx key over protected Param instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtParamByServerMethodIdxKey newProtByServerMethodIdxKey();

	/**
	 *	Allocate a public ServerMethodIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubParamByServerMethodIdxKey asPublic(IBusModelProtParamByServerMethodIdxKey src);

	/**
	 *	Allocate a protected DefSchemaIdx key over protected Param instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtParamByDefSchemaIdxKey newProtByDefSchemaIdxKey();

	/**
	 *	Allocate a public DefSchemaIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubParamByDefSchemaIdxKey asPublic(IBusModelProtParamByDefSchemaIdxKey src);

	/**
	 *	Allocate a protected ServerTypeIdx key over protected Param instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtParamByServerTypeIdxKey newProtByServerTypeIdxKey();

	/**
	 *	Allocate a public ServerTypeIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubParamByServerTypeIdxKey asPublic(IBusModelProtParamByServerTypeIdxKey src);

	/**
	 *	Allocate a protected PrevIdx key over protected Param instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtParamByPrevIdxKey newProtByPrevIdxKey();

	/**
	 *	Allocate a public PrevIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubParamByPrevIdxKey asPublic(IBusModelProtParamByPrevIdxKey src);

	/**
	 *	Allocate a protected NextIdx key over protected Param instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtParamByNextIdxKey newProtByNextIdxKey();

	/**
	 *	Allocate a public NextIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubParamByNextIdxKey asPublic(IBusModelProtParamByNextIdxKey src);

	/**
	 *	Allocate a protected ContPrevIdx key over protected Param instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtParamByContPrevIdxKey newProtByContPrevIdxKey();

	/**
	 *	Allocate a public ContPrevIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubParamByContPrevIdxKey asPublic(IBusModelProtParamByContPrevIdxKey src);

	/**
	 *	Allocate a protected ContNextIdx key over protected Param instances.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtParamByContNextIdxKey newProtByContNextIdxKey();

	/**
	 *	Allocate a public ContNextIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubParamByContNextIdxKey asPublic(IBusModelProtParamByContNextIdxKey src);

	/**
	 *	Allocate a protected Param interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtParam newProtRec();

	/**
	 *	Allocate a public Param interface from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubParam asPublic(IBusModelProtParam src);

	/**
	 *	Allocate a protected Param history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelProtParamH newProtHRec();

	/**
	 *	Allocate a public Param history interface implementation from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public IBusModelPubParamH asPublic(IBusModelProtParamH src);

}
