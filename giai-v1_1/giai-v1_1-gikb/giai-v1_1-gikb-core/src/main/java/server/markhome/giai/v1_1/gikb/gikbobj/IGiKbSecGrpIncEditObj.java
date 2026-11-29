// Description: Java 25 Instance Edit Object interface for GiKb SecGrpInc.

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

package server.markhome.giai.v1_1.gikb.gikbobj;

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
import server.markhome.giai.v1_1.gikb.gikbprot.*;
import server.markhome.giai.v1_1.gikb.gikb.*;
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;
import server.markhome.giai.v1_1.gikb.gikbprotobj.*;

public interface IGiKbSecGrpIncEditObj
	extends IGiKbSecGrpIncObj
{
	/*
	 *	Get the original for this edition as the base type for the class hierarchy.
	 *
	 *	@return The original, non-modifiable instance as a base IGiKbSecGrpIncObj.
	 */
	IGiKbSecGrpIncObj getOrig();

	/*
	 *	Get the original for this edition cast as the specified type.
	 *
	 *	@return The original, non-modifiable instance cast to a IGiKbSecGrpIncObj.
	 */
	IGiKbSecGrpIncObj getOrigAsSecGrpInc();

	/*
	 *	create() may return a different instance than the
	 *	one used to invoke the operation.  All future references
	 *	should be to the returned instance, not the original
	 *	invoker.  You should lose all references to the original
	 *	invoker.
	 *
	 *	@return The created instance.
	 */
	IGiKbSecGrpIncObj create();

	/*
	 *	Update the instance.
	 */
	GiKbSecGrpIncEditObj update();

	/*
	 *	Delete the instance.
	 */
	GiKbSecGrpIncEditObj deleteInstance();

	/**
	 *	Set the user who created this instance.
	 *
	 *	@param	value	The IGiKbSecUserObj instance who created this instance.
	 */
	void setCreatedBy( IGiKbSecUserObj value );

	/**
	 *	Set the Calendar date-time this instance was created.
	 *
	 *	@param	value	The Calendar value for the create time of the instance.
	 */
	void setCreatedAt( LocalDateTime value );

	/**
	 *	Set the user who updated this instance.
	 *
	 *	@param	value	The IGiKbSecUserObj instance who updated this instance.
	 */
	void setUpdatedBy( IGiKbSecUserObj value );

	/**
	 *	Set the Calendar date-time this instance was updated.
	 *
	 *	@param	value	The Calendar value for the create time of the instance.
	 */
	void setUpdatedAt( LocalDateTime value );

	/**
	 *	Get the IGiKbClusterObj instance referenced by the Cluster key.
	 *
	 *	@return	The IGiKbClusterObj instance referenced by the Cluster key.
	 */
	IGiKbClusterObj getRequiredOwnerCluster();

	/**
	 *	Get the required IGiKbClusterObj instance referenced by the Cluster key.
	 *
	 *	@return	The required IGiKbClusterObj instance referenced by the Cluster key.
	 */
	IGiKbClusterObj getRequiredOwnerCluster( boolean forceRead );

	/**
	 *	Set the IGiKbClusterObj instance referenced by the Cluster key.
	 *
	 *	@param	value	the IGiKbClusterObj instance to be referenced by the Cluster key.
	 */
	void setRequiredOwnerCluster( IGiKbClusterObj value );

	/**
	 *	Get the IGiKbSecGroupObj instance referenced by the Group key.
	 *
	 *	@return	The IGiKbSecGroupObj instance referenced by the Group key.
	 */
	IGiKbSecGroupObj getRequiredContainerGroup();

	/**
	 *	Get the required IGiKbSecGroupObj instance referenced by the Group key.
	 *
	 *	@return	The required IGiKbSecGroupObj instance referenced by the Group key.
	 */
	IGiKbSecGroupObj getRequiredContainerGroup( boolean forceRead );

	/**
	 *	Set the IGiKbSecGroupObj instance referenced by the Group key.
	 *
	 *	@param	value	the IGiKbSecGroupObj instance to be referenced by the Group key.
	 */
	void setRequiredContainerGroup( IGiKbSecGroupObj value );

	/**
	 *	Get the IGiKbSecGroupObj instance referenced by the SubGroup key.
	 *
	 *	@return	The IGiKbSecGroupObj instance referenced by the SubGroup key.
	 */
	IGiKbSecGroupObj getRequiredParentSubGroup();

	/**
	 *	Get the required IGiKbSecGroupObj instance referenced by the SubGroup key.
	 *
	 *	@return	The required IGiKbSecGroupObj instance referenced by the SubGroup key.
	 */
	IGiKbSecGroupObj getRequiredParentSubGroup( boolean forceRead );

	/**
	 *	Set the IGiKbSecGroupObj instance referenced by the SubGroup key.
	 *
	 *	@param	value	the IGiKbSecGroupObj instance to be referenced by the SubGroup key.
	 */
	void setRequiredParentSubGroup( IGiKbSecGroupObj value );

	/**
	 *	Get the required long attribute ClusterId.
	 *
	 *	@return	The required long attribute ClusterId.
	 */
	long getRequiredClusterId();

	/**
	 *	Get the required long attribute SecGrpIncId.
	 *
	 *	@return	The required long attribute SecGrpIncId.
	 */
	long getRequiredSecGrpIncId();

	/**
	 *	Set the required long attribute SecGrpIncId.
	 *
	 *	@param value The required long attribute SecGrpIncId value to be applied.
	 */
	void setRequiredSecGrpIncId(long value);

	/**
	 *	Get the required int attribute SecGroupId.
	 *
	 *	@return	The required int attribute SecGroupId.
	 */
	int getRequiredSecGroupId();

	/**
	 *	Get the required int attribute IncludeGroupId.
	 *
	 *	@return	The required int attribute IncludeGroupId.
	 */
	int getRequiredIncludeGroupId();

	public void copyRecToOrig();
	public void copyOrigToRec();

}
