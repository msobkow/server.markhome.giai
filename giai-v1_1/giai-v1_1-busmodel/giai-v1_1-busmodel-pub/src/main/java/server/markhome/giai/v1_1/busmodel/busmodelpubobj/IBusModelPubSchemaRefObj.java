// Description: Java 25 Object interface for BusModelPub SchemaRef.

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

package server.markhome.giai.v1_1.busmodel.busmodelpubobj;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.time.*;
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

public interface IBusModelPubSchemaRefObj
	extends IBusModelPubScopeObj
{
	/**
	 *	Move this object up in the chain and refresh the cache.
	 *
	 *	@return	IBusModelPubSchemaRefObj the reference to the moved and refreshed instance.
	 */
	IBusModelPubSchemaRefObj moveUp();

	/**
	 *	Move this object down in the chain and refresh the cache.
	 *
	 *	@return	IBusModelPubSchemaRefObj the reference to the moved and refreshed instance.
	 */
	IBusModelPubSchemaRefObj moveDown();

	/**
	 *	Get the current edition of this SchemaRef instance as a IBusModelPubSchemaRefEditObj.
	 *
	 *	@return	The IBusModelPubSchemaRefEditObj edition of this instance.
	 */
	IBusModelPubSchemaRefEditObj getEditAsSchemaRef();

	/**
	 *	Get the IBusModelPubSchemaRefTableObj table cache which manages this instance.
	 *
	 *	@return	IBusModelPubSchemaRefTableObj table cache which manages this instance.
	 */
	IBusModelPubSchemaRefTableObj getSchemaRefTable();

	/**
	 *	Get the IBusModelPubSchemaRef instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	IBusModelPubSchemaRef instance which currently backs this object.
	 */
	IBusModelPubSchemaRef getSchemaRefRec();

	/**
	 *	Get the required IBusModelPubSchemaDefObj instance referenced by the Schema key.
	 *
	 *	@return	The required IBusModelPubSchemaDefObj instance referenced by the Schema key.
	 */
	IBusModelPubSchemaDefObj getRequiredContainerSchema();

	/**
	 *	Get the required IBusModelPubSchemaDefObj instance referenced by the Schema key.
	 *
	 *	@return	The required IBusModelPubSchemaDefObj instance referenced by the Schema key.
	 */
	IBusModelPubSchemaDefObj getRequiredContainerSchema( boolean forceRead );

	/**
	 *	Get the optional IBusModelPubSchemaDefObj instance referenced by the RefSchema key.
	 *
	 *	@return	The optional IBusModelPubSchemaDefObj instance referenced by the RefSchema key.
	 */
	IBusModelPubSchemaDefObj getOptionalLookupRefSchema();

	/**
	 *	Get the optional IBusModelPubSchemaDefObj instance referenced by the RefSchema key.
	 *
	 *	@return	The optional IBusModelPubSchemaDefObj instance referenced by the RefSchema key.
	 */
	IBusModelPubSchemaDefObj getOptionalLookupRefSchema( boolean forceRead );

	/**
	 *	Get the optional IBusModelPubSchemaRefObj instance referenced by the Prev key.
	 *
	 *	@return	The optional IBusModelPubSchemaRefObj instance referenced by the Prev key.
	 */
	IBusModelPubSchemaRefObj getOptionalLookupPrev();

	/**
	 *	Get the optional IBusModelPubSchemaRefObj instance referenced by the Prev key.
	 *
	 *	@return	The optional IBusModelPubSchemaRefObj instance referenced by the Prev key.
	 */
	IBusModelPubSchemaRefObj getOptionalLookupPrev( boolean forceRead );

	/**
	 *	Get the optional IBusModelPubSchemaRefObj instance referenced by the Next key.
	 *
	 *	@return	The optional IBusModelPubSchemaRefObj instance referenced by the Next key.
	 */
	IBusModelPubSchemaRefObj getOptionalLookupNext();

	/**
	 *	Get the optional IBusModelPubSchemaRefObj instance referenced by the Next key.
	 *
	 *	@return	The optional IBusModelPubSchemaRefObj instance referenced by the Next key.
	 */
	IBusModelPubSchemaRefObj getOptionalLookupNext( boolean forceRead );

	/**
	 *	Get the required CFDbKeyHash384 attribute Id.
	 *
	 *	@return	The required CFDbKeyHash384 attribute Id.
	 */
	CFDbKeyHash384 getRequiredId();

	/**
	 *	Get the required CFDbKeyHash384 attribute SchemaId.
	 *
	 *	@return	The required CFDbKeyHash384 attribute SchemaId.
	 */
	CFDbKeyHash384 getRequiredSchemaId();

	/**
	 *	Get the required String attribute Name.
	 *
	 *	@return	The required String attribute Name.
	 */
	String getRequiredName();

	/**
	 *	Get the required String attribute RefModelName.
	 *
	 *	@return	The required String attribute RefModelName.
	 */
	String getRequiredRefModelName();

	/**
	 *	Get the required String attribute IncludeRoot.
	 *
	 *	@return	The required String attribute IncludeRoot.
	 */
	String getRequiredIncludeRoot();

	/**
	 *	Get the optional CFDbKeyHash384 attribute RefSchemaId.
	 *
	 *	@return	The optional CFDbKeyHash384 attribute RefSchemaId.
	 */
	CFDbKeyHash384 getOptionalRefSchemaId();

	/**
	 *	Get the optional CFDbKeyHash384 attribute PrevId.
	 *
	 *	@return	The optional CFDbKeyHash384 attribute PrevId.
	 */
	CFDbKeyHash384 getOptionalPrevId();

	/**
	 *	Get the optional CFDbKeyHash384 attribute NextId.
	 *
	 *	@return	The optional CFDbKeyHash384 attribute NextId.
	 */
	CFDbKeyHash384 getOptionalNextId();

}
