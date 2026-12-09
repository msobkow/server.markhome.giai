// Description: Java 25 Public Instance Edit Object interface for BusModel EnumTag.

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
import org.apache.commons.text.StringEscapeUtils;

import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.internet.internetpub.*;
import server.markhome.giai.v1_1.fractal.gikbpub.*;
import server.markhome.giai.v1_1.busmodel.busmodelpub.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.fractal.gikbpubobj.*;

public interface IBusModelPubEnumTagEditObj
	extends IBusModelPubEnumTagObj
{
	/*
	 *	Get the original for this edition as the base type for the class hierarchy.
	 *
	 *	@return The original, non-modifiable instance as a base IBusModelPubEnumTagObj.
	 */
	IBusModelPubEnumTagObj getOrig();

	/*
	 *	Get the original for this edition cast as the specified type.
	 *
	 *	@return The original, non-modifiable instance cast to a IBusModelPubEnumTagObj.
	 */
	IBusModelPubEnumTagObj getOrigAsEnumTag();

	/*
	 *	create() may return a different instance than the
	 *	one used to invoke the operation.  All future references
	 *	should be to the returned instance, not the original
	 *	invoker.  You should lose all references to the original
	 *	invoker.
	 *
	 *	@return The created instance.
	 */
	IBusModelPubEnumTagObj create();

	/*
	 *	Update the instance.
	 */
	IBusModelPubEnumTagEditObj update();

	/*
	 *	Delete the instance.
	 */
	IBusModelPubEnumTagEditObj deleteInstance();

	/**
	 *	Set the user who created this instance.
	 *
	 *	@param	value	The ISecurePubSecUserObj instance who created this instance.
	 */
	void setCreatedBy( ISecurePubSecUserObj value );

	/**
	 *	Set the Calendar date-time this instance was created.
	 *
	 *	@param	value	The Calendar value for the create time of the instance.
	 */
	void setCreatedAt( LocalDateTime value );

	/**
	 *	Set the user who updated this instance.
	 *
	 *	@param	value	The ISecurePubSecUserObj instance who updated this instance.
	 */
	void setUpdatedBy( ISecurePubSecUserObj value );

	/**
	 *	Set the Calendar date-time this instance was updated.
	 *
	 *	@param	value	The Calendar value for the create time of the instance.
	 */
	void setUpdatedAt( LocalDateTime value );

	/**
	 *	Get the IBusModelPubEnumDefObj instance referenced by the EnumDef key.
	 *
	 *	@return	The IBusModelPubEnumDefObj instance referenced by the EnumDef key.
	 */
	IBusModelPubEnumDefObj getRequiredContainerEnumDef();

	/**
	 *	Get the required IBusModelPubEnumDefObj instance referenced by the EnumDef key.
	 *
	 *	@return	The required IBusModelPubEnumDefObj instance referenced by the EnumDef key.
	 */
	IBusModelPubEnumDefObj getRequiredContainerEnumDef( boolean forceRead );

	/**
	 *	Set the IBusModelPubEnumDefObj instance referenced by the EnumDef key.
	 *
	 *	@param	value	the IBusModelPubEnumDefObj instance to be referenced by the EnumDef key.
	 */
	void setRequiredContainerEnumDef( IBusModelPubEnumDefObj value );

	/**
	 *	Get the IBusModelPubSchemaDefObj instance referenced by the DefSchema key.
	 *
	 *	@return	The IBusModelPubSchemaDefObj instance referenced by the DefSchema key.
	 */
	IBusModelPubSchemaDefObj getOptionalLookupDefSchema();

	/**
	 *	Get the optional IBusModelPubSchemaDefObj instance referenced by the DefSchema key.
	 *
	 *	@return	The optional IBusModelPubSchemaDefObj instance referenced by the DefSchema key.
	 */
	IBusModelPubSchemaDefObj getOptionalLookupDefSchema( boolean forceRead );

	/**
	 *	Set the IBusModelPubSchemaDefObj instance referenced by the DefSchema key.
	 *
	 *	@param	value	the IBusModelPubSchemaDefObj instance to be referenced by the DefSchema key.
	 */
	void setOptionalLookupDefSchema( IBusModelPubSchemaDefObj value );

	/**
	 *	Get the IBusModelPubEnumTagObj instance referenced by the Prev key.
	 *
	 *	@return	The IBusModelPubEnumTagObj instance referenced by the Prev key.
	 */
	IBusModelPubEnumTagObj getOptionalLookupPrev();

	/**
	 *	Get the optional IBusModelPubEnumTagObj instance referenced by the Prev key.
	 *
	 *	@return	The optional IBusModelPubEnumTagObj instance referenced by the Prev key.
	 */
	IBusModelPubEnumTagObj getOptionalLookupPrev( boolean forceRead );

	/**
	 *	Set the IBusModelPubEnumTagObj instance referenced by the Prev key.
	 *
	 *	@param	value	the IBusModelPubEnumTagObj instance to be referenced by the Prev key.
	 */
	void setOptionalLookupPrev( IBusModelPubEnumTagObj value );

	/**
	 *	Get the IBusModelPubEnumTagObj instance referenced by the Next key.
	 *
	 *	@return	The IBusModelPubEnumTagObj instance referenced by the Next key.
	 */
	IBusModelPubEnumTagObj getOptionalLookupNext();

	/**
	 *	Get the optional IBusModelPubEnumTagObj instance referenced by the Next key.
	 *
	 *	@return	The optional IBusModelPubEnumTagObj instance referenced by the Next key.
	 */
	IBusModelPubEnumTagObj getOptionalLookupNext( boolean forceRead );

	/**
	 *	Set the IBusModelPubEnumTagObj instance referenced by the Next key.
	 *
	 *	@param	value	the IBusModelPubEnumTagObj instance to be referenced by the Next key.
	 */
	void setOptionalLookupNext( IBusModelPubEnumTagObj value );

	/**
	 *	Get the required CFDbKeyHash384 attribute Id.
	 *
	 *	@return	The required CFDbKeyHash384 attribute Id.
	 */
	CFDbKeyHash384 getRequiredId();

	/**
	 *	Set the required CFDbKeyHash384 attribute Id.
	 *
	 *	@param value The required CFDbKeyHash384 attribute Id value to be applied.
	 */
	void setRequiredId(CFDbKeyHash384 value);

	/**
	 *	Get the optional CFDbKeyHash384 attribute DefSchemaId.
	 *
	 *	@return	The optional CFDbKeyHash384 attribute DefSchemaId.
	 */
	CFDbKeyHash384 getOptionalDefSchemaId();

	/**
	 *	Get the required CFDbKeyHash384 attribute EnumId.
	 *
	 *	@return	The required CFDbKeyHash384 attribute EnumId.
	 */
	CFDbKeyHash384 getRequiredEnumId();

	/**
	 *	Get the optional Short attribute EnumCode.
	 *
	 *	@return	The optional Short attribute EnumCode.
	 */
	Short getOptionalEnumCode();

	/**
	 *	Set the optional Short attribute EnumCode.
	 *
	 *	@param value The optional Short attribute EnumCode value to be applied.
	 */
	void setOptionalEnumCode(Short value);

	/**
	 *	Get the required String attribute Name.
	 *
	 *	@return	The required String attribute Name.
	 */
	String getRequiredName();

	/**
	 *	Set the required String attribute Name.
	 *
	 *	@param value The required String attribute Name value to be applied.
	 */
	void setRequiredName(String value);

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

	public void copyRecToOrig();
	public void copyOrigToRec();

}
