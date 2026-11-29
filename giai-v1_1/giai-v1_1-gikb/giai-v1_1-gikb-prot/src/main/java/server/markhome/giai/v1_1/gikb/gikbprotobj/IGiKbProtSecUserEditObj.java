// Description: Java 25 Protected Instance Edit Object interface for GiKb SecUser.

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

package server.markhome.giai.v1_1.gikb.gikbprotobj;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;

import server.markhome.giai.v1_1.gikb.gikbpub.*;
import server.markhome.giai.v1_1.gikb.gikbprot.*;
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;

public interface IGiKbProtSecUserEditObj
	extends IGiKbProtSecUserObj
{
	/*
	 *	Get the original for this edition as the base type for the class hierarchy.
	 *
	 *	@return The original, non-modifiable instance as a base IGiKbProtSecUserObj.
	 */
	IGiKbProtSecUserObj getOrig();

	/*
	 *	Get the original for this edition cast as the specified type.
	 *
	 *	@return The original, non-modifiable instance cast to a IGiKbProtSecUserObj.
	 */
	IGiKbProtSecUserObj getOrigAsSecUser();

	/*
	 *	create() may return a different instance than the
	 *	one used to invoke the operation.  All future references
	 *	should be to the returned instance, not the original
	 *	invoker.  You should lose all references to the original
	 *	invoker.
	 *
	 *	@return The created instance.
	 */
	IGiKbProtSecUserObj create();

	/*
	 *	Update the instance.
	 */
	IGiKbProtSecUserEditObj update();

	/*
	 *	Delete the instance.
	 */
	IGiKbProtSecUserEditObj deleteInstance();

	/**
	 *	Set the user who created this instance.
	 *
	 *	@param	value	The IGiKbProtSecUserObj instance who created this instance.
	 */
	void setCreatedBy( IGiKbProtSecUserObj value );

	/**
	 *	Set the Calendar date-time this instance was created.
	 *
	 *	@param	value	The Calendar value for the create time of the instance.
	 */
	void setCreatedAt( LocalDateTime value );

	/**
	 *	Set the user who updated this instance.
	 *
	 *	@param	value	The IGiKbProtSecUserObj instance who updated this instance.
	 */
	void setUpdatedBy( IGiKbProtSecUserObj value );

	/**
	 *	Set the Calendar date-time this instance was updated.
	 *
	 *	@param	value	The Calendar value for the create time of the instance.
	 */
	void setUpdatedAt( LocalDateTime value );

	/**
	 *	Get a list IGiKbProtSecDeviceObj instances referenced by the SecDev key.
	 *
	 *	@return	The (potentially empty) list of IGiKbProtSecDeviceObj instances referenced by the SecDev key.
	 */
	List<IGiKbProtSecDeviceObj> getOptionalComponentsSecDev();

	/**
	 *	Get the IGiKbProtSecDeviceObj instance referenced by the DefDev key.
	 *
	 *	@return	The IGiKbProtSecDeviceObj instance referenced by the DefDev key.
	 */
	IGiKbProtSecDeviceObj getOptionalLookupDefDev();

	/**
	 *	Get the optional IGiKbProtSecDeviceObj instance referenced by the DefDev key.
	 *
	 *	@return	The optional IGiKbProtSecDeviceObj instance referenced by the DefDev key.
	 */
	IGiKbProtSecDeviceObj getOptionalLookupDefDev( boolean forceRead );

	/**
	 *	Set the IGiKbProtSecDeviceObj instance referenced by the DefDev key.
	 *
	 *	@param	value	the IGiKbProtSecDeviceObj instance to be referenced by the DefDev key.
	 */
	void setOptionalLookupDefDev( IGiKbProtSecDeviceObj value );

	/**
	 *	Get a list IGiKbProtSecSessionObj instances referenced by the SecSess key.
	 *
	 *	@return	The (potentially empty) list of IGiKbProtSecSessionObj instances referenced by the SecSess key.
	 */
	List<IGiKbProtSecSessionObj> getOptionalComponentsSecSess();

	/**
	 *	Get a list IGiKbProtSecSessionObj instances referenced by the SecProxy key.
	 *
	 *	@return	The (potentially empty) list of IGiKbProtSecSessionObj instances referenced by the SecProxy key.
	 */
	List<IGiKbProtSecSessionObj> getOptionalChildrenSecProxy();

	/**
	 *	Get a list IGiKbProtSecGrpMembObj instances referenced by the SecGrpMemb key.
	 *
	 *	@return	The (potentially empty) list of IGiKbProtSecGrpMembObj instances referenced by the SecGrpMemb key.
	 */
	List<IGiKbProtSecGrpMembObj> getOptionalChildrenSecGrpMemb();

	/**
	 *	Get a list IGiKbProtTSecGrpMembObj instances referenced by the TSecGrpMemb key.
	 *
	 *	@return	The (potentially empty) list of IGiKbProtTSecGrpMembObj instances referenced by the TSecGrpMemb key.
	 */
	List<IGiKbProtTSecGrpMembObj> getOptionalChildrenTSecGrpMemb();

	/**
	 *	Get the required UUID attribute SecUserId.
	 *
	 *	@return	The required UUID attribute SecUserId.
	 */
	UUID getRequiredSecUserId();

	/**
	 *	Set the required UUID attribute SecUserId.
	 *
	 *	@param value The required UUID attribute SecUserId value to be applied.
	 */
	void setRequiredSecUserId(UUID value);

	/**
	 *	Get the required String attribute LoginId.
	 *
	 *	@return	The required String attribute LoginId.
	 */
	String getRequiredLoginId();

	/**
	 *	Set the required String attribute LoginId.
	 *
	 *	@param value The required String attribute LoginId value to be applied.
	 */
	void setRequiredLoginId(String value);

	/**
	 *	Get the required String attribute EMailAddress.
	 *
	 *	@return	The required String attribute EMailAddress.
	 */
	String getRequiredEMailAddress();

	/**
	 *	Set the required String attribute EMailAddress.
	 *
	 *	@param value The required String attribute EMailAddress value to be applied.
	 */
	void setRequiredEMailAddress(String value);

	/**
	 *	Get the optional UUID attribute EMailConfirmUuid.
	 *
	 *	@return	The optional UUID attribute EMailConfirmUuid.
	 */
	UUID getOptionalEMailConfirmUuid();

	/**
	 *	Set the optional UUID attribute EMailConfirmUuid.
	 *
	 *	@param value The optional UUID attribute EMailConfirmUuid value to be applied.
	 */
	void setOptionalEMailConfirmUuid(UUID value);

	/**
	 *	Get the optional UUID attribute DfltDevUserId.
	 *
	 *	@return	The optional UUID attribute DfltDevUserId.
	 */
	UUID getOptionalDfltDevUserId();

	/**
	 *	Get the optional String attribute DfltDevName.
	 *
	 *	@return	The optional String attribute DfltDevName.
	 */
	String getOptionalDfltDevName();

	/**
	 *	Get the required String attribute PasswordHash.
	 *
	 *	@return	The required String attribute PasswordHash.
	 */
	String getRequiredPasswordHash();

	/**
	 *	Set the required String attribute PasswordHash.
	 *
	 *	@param value The required String attribute PasswordHash value to be applied.
	 */
	void setRequiredPasswordHash(String value);

	/**
	 *	Get the optional UUID attribute PasswordResetUuid.
	 *
	 *	@return	The optional UUID attribute PasswordResetUuid.
	 */
	UUID getOptionalPasswordResetUuid();

	/**
	 *	Set the optional UUID attribute PasswordResetUuid.
	 *
	 *	@param value The optional UUID attribute PasswordResetUuid value to be applied.
	 */
	void setOptionalPasswordResetUuid(UUID value);

	public void copyRecToOrig();
	public void copyOrigToRec();

}
