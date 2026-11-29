// Description: Java 25 Public Instance Edit Object interface for GiKb SecGroupForm.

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

package server.markhome.giai.v1_1.gikb.gikbpubobj;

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

import server.markhome.giai.v1_1.gikb.gikbpub.*;

public interface IGiKbPubSecGroupFormEditObj
	extends IGiKbPubSecGroupFormObj
{
	/*
	 *	Get the original for this edition as the base type for the class hierarchy.
	 *
	 *	@return The original, non-modifiable instance as a base IGiKbPubSecGroupFormObj.
	 */
	IGiKbPubSecGroupFormObj getOrig();

	/*
	 *	Get the original for this edition cast as the specified type.
	 *
	 *	@return The original, non-modifiable instance cast to a IGiKbPubSecGroupFormObj.
	 */
	IGiKbPubSecGroupFormObj getOrigAsSecGroupForm();

	/*
	 *	create() may return a different instance than the
	 *	one used to invoke the operation.  All future references
	 *	should be to the returned instance, not the original
	 *	invoker.  You should lose all references to the original
	 *	invoker.
	 *
	 *	@return The created instance.
	 */
	IGiKbPubSecGroupFormObj create();

	/*
	 *	Update the instance.
	 */
	IGiKbPubSecGroupFormEditObj update();

	/*
	 *	Delete the instance.
	 */
	IGiKbPubSecGroupFormEditObj deleteInstance();

	/**
	 *	Set the user who created this instance.
	 *
	 *	@param	value	The IGiKbPubSecUserObj instance who created this instance.
	 */
	void setCreatedBy( IGiKbPubSecUserObj value );

	/**
	 *	Set the Calendar date-time this instance was created.
	 *
	 *	@param	value	The Calendar value for the create time of the instance.
	 */
	void setCreatedAt( LocalDateTime value );

	/**
	 *	Set the user who updated this instance.
	 *
	 *	@param	value	The IGiKbPubSecUserObj instance who updated this instance.
	 */
	void setUpdatedBy( IGiKbPubSecUserObj value );

	/**
	 *	Set the Calendar date-time this instance was updated.
	 *
	 *	@param	value	The Calendar value for the create time of the instance.
	 */
	void setUpdatedAt( LocalDateTime value );

	/**
	 *	Get the IGiKbPubClusterObj instance referenced by the Cluster key.
	 *
	 *	@return	The IGiKbPubClusterObj instance referenced by the Cluster key.
	 */
	IGiKbPubClusterObj getRequiredOwnerCluster();

	/**
	 *	Get the required IGiKbPubClusterObj instance referenced by the Cluster key.
	 *
	 *	@return	The required IGiKbPubClusterObj instance referenced by the Cluster key.
	 */
	IGiKbPubClusterObj getRequiredOwnerCluster( boolean forceRead );

	/**
	 *	Set the IGiKbPubClusterObj instance referenced by the Cluster key.
	 *
	 *	@param	value	the IGiKbPubClusterObj instance to be referenced by the Cluster key.
	 */
	void setRequiredOwnerCluster( IGiKbPubClusterObj value );

	/**
	 *	Get the IGiKbPubSecGroupObj instance referenced by the Group key.
	 *
	 *	@return	The IGiKbPubSecGroupObj instance referenced by the Group key.
	 */
	IGiKbPubSecGroupObj getRequiredContainerGroup();

	/**
	 *	Get the required IGiKbPubSecGroupObj instance referenced by the Group key.
	 *
	 *	@return	The required IGiKbPubSecGroupObj instance referenced by the Group key.
	 */
	IGiKbPubSecGroupObj getRequiredContainerGroup( boolean forceRead );

	/**
	 *	Set the IGiKbPubSecGroupObj instance referenced by the Group key.
	 *
	 *	@param	value	the IGiKbPubSecGroupObj instance to be referenced by the Group key.
	 */
	void setRequiredContainerGroup( IGiKbPubSecGroupObj value );

	/**
	 *	Get the IGiKbPubSecAppObj instance referenced by the App key.
	 *
	 *	@return	The IGiKbPubSecAppObj instance referenced by the App key.
	 */
	IGiKbPubSecAppObj getRequiredParentApp();

	/**
	 *	Get the required IGiKbPubSecAppObj instance referenced by the App key.
	 *
	 *	@return	The required IGiKbPubSecAppObj instance referenced by the App key.
	 */
	IGiKbPubSecAppObj getRequiredParentApp( boolean forceRead );

	/**
	 *	Set the IGiKbPubSecAppObj instance referenced by the App key.
	 *
	 *	@param	value	the IGiKbPubSecAppObj instance to be referenced by the App key.
	 */
	void setRequiredParentApp( IGiKbPubSecAppObj value );

	/**
	 *	Get the IGiKbPubSecFormObj instance referenced by the Form key.
	 *
	 *	@return	The IGiKbPubSecFormObj instance referenced by the Form key.
	 */
	IGiKbPubSecFormObj getRequiredParentForm();

	/**
	 *	Get the required IGiKbPubSecFormObj instance referenced by the Form key.
	 *
	 *	@return	The required IGiKbPubSecFormObj instance referenced by the Form key.
	 */
	IGiKbPubSecFormObj getRequiredParentForm( boolean forceRead );

	/**
	 *	Set the IGiKbPubSecFormObj instance referenced by the Form key.
	 *
	 *	@param	value	the IGiKbPubSecFormObj instance to be referenced by the Form key.
	 */
	void setRequiredParentForm( IGiKbPubSecFormObj value );

	/**
	 *	Get the required long attribute ClusterId.
	 *
	 *	@return	The required long attribute ClusterId.
	 */
	long getRequiredClusterId();

	/**
	 *	Get the required long attribute SecGroupFormId.
	 *
	 *	@return	The required long attribute SecGroupFormId.
	 */
	long getRequiredSecGroupFormId();

	/**
	 *	Set the required long attribute SecGroupFormId.
	 *
	 *	@param value The required long attribute SecGroupFormId value to be applied.
	 */
	void setRequiredSecGroupFormId(long value);

	/**
	 *	Get the required int attribute SecGroupId.
	 *
	 *	@return	The required int attribute SecGroupId.
	 */
	int getRequiredSecGroupId();

	/**
	 *	Get the required int attribute SecAppId.
	 *
	 *	@return	The required int attribute SecAppId.
	 */
	int getRequiredSecAppId();

	/**
	 *	Get the required int attribute SecFormId.
	 *
	 *	@return	The required int attribute SecFormId.
	 */
	int getRequiredSecFormId();

	public void copyRecToOrig();
	public void copyOrigToRec();

}
