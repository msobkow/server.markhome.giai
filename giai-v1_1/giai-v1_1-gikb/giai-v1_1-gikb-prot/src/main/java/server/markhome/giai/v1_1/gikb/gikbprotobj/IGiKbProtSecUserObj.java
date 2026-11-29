// Description: Java 25 Object interface for GiKbProt SecUser.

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

public interface IGiKbProtSecUserObj
	extends ICFAnyObj
{
	/**
	 *	Initially, the class code for an object is IGiKbProtSecUser.CLASS_CODE, but the Obj layer relies on class code translation to map those
	 *	backing store entities to a runtime set of front-facing classcodes that the clients download and use when talking to the server implementing this code base.
	 *
	 *	@return The runtime class code used by this object. Only after the system is fully booted are these values stable and reliable.
	 */
	int getClassCode();
	/**
	 *	Get the user who created this instance.
	 *
	 *	@return	The IGiKbProtSecUserObj instance who created this instance.
	 */
	IGiKbProtSecUserObj getCreatedBy();

	/**
	 *	Get the LocalDateTime this instance was created.
	 *
	 *	@return	The LocalDateTime value for the creation time of the instance.
	 */
	LocalDateTime getCreatedAt();

	/**
	 *	Get the user who updated this instance.
	 *
	 *	@return	The IGiKbProtSecUserObj instance who updated this instance.
	 */
	IGiKbProtSecUserObj getUpdatedBy();

	/**
	 *	Get the LocalDateTime date-time this instance was updated.
	 *
	 *	@return	The LocalDateTime value for the create time of the instance.
	 */
	LocalDateTime getUpdatedAt();
	/**
	 *	Realise this instance of a SecUser.
	 *
	 *	@return	GiKbProtSecUserObj instance which should be subsequently referenced.
	 */
	IGiKbProtSecUserObj realise();

	/**
	 *	Forget this instance from the cache.
	 *	<p>
	 *	This method should only be invoked by implementation internals.
	 */
	void forget();

	/**
	 *	Re-read this instance by it's primary key.
	 *
	 *	@return	IGiKbProtSecUserObj the reference to the cached or read (realised) instance.
	 */
	IGiKbProtSecUserObj read();

	/**
	 *	Re-read this instance by it's primary key.
	 *
	 *	@return	IGiKbProtSecUserObj the reference to the cached or read (realised) instance.
	 */
	IGiKbProtSecUserObj read( boolean forceRead );

	/**
	 *	Initialize and return a locked edition of this SecUser instance.
	 *
	 *	@return	The newly locked IGiKbProtSecUserEditObj edition of this instance.
	 */
	IGiKbProtSecUserEditObj beginEdit();

	/**
	 *	End this edition of this SecUser instance.
	 *
	 *	@throws	CFNotSupportedException if you try to end a read-only view.
	 */
	void endEdit();

	/**
	 *	Get the current edition of this SecUser instance.
	 *
	 *	@return	The IGiKbProtSecUserEditObj edition of this instance.
	 */
	IGiKbProtSecUserEditObj getEdit();

	/**
	 *	Get the current edition of this SecUser instance as a IGiKbProtSecUserEditObj.
	 *
	 *	@return	The IGiKbProtSecUserEditObj edition of this instance.
	 */
	IGiKbProtSecUserEditObj getEditAsSecUser();

	/**
	 *	Get the IGiKbProtSecUserTableObj table cache which manages this instance.
	 *
	 *	@return	IGiKbProtSecUserTableObj table cache which manages this instance.
	 */
	IGiKbProtSecUserTableObj getSecUserTable();

	/**
	 *	Get the IGiKbProtSchemaObj schema cache which manages this instance.
	 *
	 *	@return	IGiKbProtSchemaObj schema cache which manages this instance.
	 */
	IGiKbProtSchemaObj getSchema();

	/**
	 *	Set the IGiKbProtSchemaObj schema cache which manages this instance.
	 *	Should only be used to install overloads of the buff implementation wired specifically to a transport implementation
	 *	that eventually hits a server running a JPA backend.
	 *
	 *	@param schema	IGiKbProtSchemaObj schema cache which manages this instance.
	 */
	void setSchema(IGiKbProtSchemaObj schema);

	/**
	 *	Get the IGiKbProtSecUser instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	IGiKbProtSecUser instance which currently backs this object.
	 */
	IGiKbProtSecUser getRec();

	/**
	 *	Internal use only.
	 */
	void setRec( IGiKbProtSecUser value );

	/**
	 *	Get the IGiKbProtSecUser instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	IGiKbProtSecUser instance which currently backs this object.
	 */
	IGiKbProtSecUser getSecUserRec();

	/**
	 *	Get the primary key of this instance.
	 *
	 *	@return	UUID primary key for this instance.
	 */
	UUID getPKey();

	/**
	 *	Set the primary key of this instance.
	 *	<p>
	 *	This method should only be invoked by implementation internals.
	 *
	 *	@param UUID primary key value for this instance.
	 */
	void setPKey( UUID value );

	/**
	 *	Is this a new instance?
	 *
	 *	@return	True if this is a new instance, otherwise false if it has
	 *		been read, locked, or created.
	 */
	boolean getIsNew();

	/**
	 *	Indicate whether this is a new instance.
	 *	<p>
	 *	This method should only be used by implementation internals.
	 *
	 *	@param	True if this is a new instance, otherwise false.
	 */
	void setIsNew( boolean value );

	/**
	 *	Get the array of optional IGiKbProtSecDeviceObj array of instances referenced by the SecDev key.
	 *
	 *	@return	The optional IGiKbProtSecDeviceObj[] array of instances referenced by the SecDev key.
	 */
	List<IGiKbProtSecDeviceObj> getOptionalComponentsSecDev();

	/**
	 *	Get the array of optional IGiKbProtSecDeviceObj array of instances referenced by the SecDev key.
	 *
	 *	@return	The optional IGiKbProtSecDeviceObj[] array of instances referenced by the SecDev key.
	 */
	List<IGiKbProtSecDeviceObj> getOptionalComponentsSecDev( boolean forceRead );

	/**
	 *	Get the optional IGiKbProtSecDeviceObj instance referenced by the DefDev key.
	 *
	 *	@return	The optional IGiKbProtSecDeviceObj instance referenced by the DefDev key.
	 */
	IGiKbProtSecDeviceObj getOptionalLookupDefDev();

	/**
	 *	Get the optional IGiKbProtSecDeviceObj instance referenced by the DefDev key.
	 *
	 *	@return	The optional IGiKbProtSecDeviceObj instance referenced by the DefDev key.
	 */
	IGiKbProtSecDeviceObj getOptionalLookupDefDev( boolean forceRead );

	/**
	 *	Get the array of optional IGiKbProtSecSessionObj array of instances referenced by the SecSess key.
	 *
	 *	@return	The optional IGiKbProtSecSessionObj[] array of instances referenced by the SecSess key.
	 */
	List<IGiKbProtSecSessionObj> getOptionalComponentsSecSess();

	/**
	 *	Get the array of optional IGiKbProtSecSessionObj array of instances referenced by the SecSess key.
	 *
	 *	@return	The optional IGiKbProtSecSessionObj[] array of instances referenced by the SecSess key.
	 */
	List<IGiKbProtSecSessionObj> getOptionalComponentsSecSess( boolean forceRead );

	/**
	 *	Get the array of optional IGiKbProtSecSessionObj array of instances referenced by the SecProxy key.
	 *
	 *	@return	The optional IGiKbProtSecSessionObj[] array of instances referenced by the SecProxy key.
	 */
	List<IGiKbProtSecSessionObj> getOptionalChildrenSecProxy();

	/**
	 *	Get the array of optional IGiKbProtSecSessionObj array of instances referenced by the SecProxy key.
	 *
	 *	@return	The optional IGiKbProtSecSessionObj[] array of instances referenced by the SecProxy key.
	 */
	List<IGiKbProtSecSessionObj> getOptionalChildrenSecProxy( boolean forceRead );

	/**
	 *	Get the array of optional IGiKbProtSecGrpMembObj array of instances referenced by the SecGrpMemb key.
	 *
	 *	@return	The optional IGiKbProtSecGrpMembObj[] array of instances referenced by the SecGrpMemb key.
	 */
	List<IGiKbProtSecGrpMembObj> getOptionalChildrenSecGrpMemb();

	/**
	 *	Get the array of optional IGiKbProtSecGrpMembObj array of instances referenced by the SecGrpMemb key.
	 *
	 *	@return	The optional IGiKbProtSecGrpMembObj[] array of instances referenced by the SecGrpMemb key.
	 */
	List<IGiKbProtSecGrpMembObj> getOptionalChildrenSecGrpMemb( boolean forceRead );

	/**
	 *	Get the array of optional IGiKbProtTSecGrpMembObj array of instances referenced by the TSecGrpMemb key.
	 *
	 *	@return	The optional IGiKbProtTSecGrpMembObj[] array of instances referenced by the TSecGrpMemb key.
	 */
	List<IGiKbProtTSecGrpMembObj> getOptionalChildrenTSecGrpMemb();

	/**
	 *	Get the array of optional IGiKbProtTSecGrpMembObj array of instances referenced by the TSecGrpMemb key.
	 *
	 *	@return	The optional IGiKbProtTSecGrpMembObj[] array of instances referenced by the TSecGrpMemb key.
	 */
	List<IGiKbProtTSecGrpMembObj> getOptionalChildrenTSecGrpMemb( boolean forceRead );

	/**
	 *	Get the required UUID attribute SecUserId.
	 *
	 *	@return	The required UUID attribute SecUserId.
	 */
	UUID getRequiredSecUserId();

	/**
	 *	Get the required String attribute LoginId.
	 *
	 *	@return	The required String attribute LoginId.
	 */
	String getRequiredLoginId();

	/**
	 *	Get the required String attribute EMailAddress.
	 *
	 *	@return	The required String attribute EMailAddress.
	 */
	String getRequiredEMailAddress();

	/**
	 *	Get the optional UUID attribute EMailConfirmUuid.
	 *
	 *	@return	The optional UUID attribute EMailConfirmUuid.
	 */
	UUID getOptionalEMailConfirmUuid();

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
	 *	Get the optional UUID attribute PasswordResetUuid.
	 *
	 *	@return	The optional UUID attribute PasswordResetUuid.
	 */
	UUID getOptionalPasswordResetUuid();

	/**
	 *	Internal use only.
	 */
	void copyPKeyToRec();

	/**
	 *	Internal use only.
	 */
	void copyRecToPKey();

}
