// Description: Java 25 Instance Edit Object interface for GiKb GelInstruction.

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
import com.github.msobkow.cfcore.MssCF.MssCFEngine;
import com.github.msobkow.cfcore.MssCF.MssCFGenContext;

public interface IGiKbGelInstructionEditObj
	extends IGiKbGelInstructionObj
{
	/*
	 *	Get the original for this edition as the base type for the class hierarchy.
	 *
	 *	@return The original, non-modifiable instance as a base IGiKbGelInstructionObj.
	 */
	IGiKbGelInstructionObj getOrig();

	/*
	 *	Get the original for this edition cast as the specified type.
	 *
	 *	@return The original, non-modifiable instance cast to a IGiKbGelInstructionObj.
	 */
	IGiKbGelInstructionObj getOrigAsGelInstruction();

	/*
	 *	create() may return a different instance than the
	 *	one used to invoke the operation.  All future references
	 *	should be to the returned instance, not the original
	 *	invoker.  You should lose all references to the original
	 *	invoker.
	 *
	 *	@return The created instance.
	 */
	IGiKbGelInstructionObj create();

	/*
	 *	Update the instance.
	 */
	GiKbGelInstructionEditObj update();

	/*
	 *	Delete the instance.
	 */
	GiKbGelInstructionEditObj deleteInstance();

	/**
	 *	Get the IGiKbTenantObj instance referenced by the Tenant key.
	 *
	 *	@return	The IGiKbTenantObj instance referenced by the Tenant key.
	 */
	IGiKbTenantObj getRequiredOwnerTenant();

	/**
	 *	Get the required IGiKbTenantObj instance referenced by the Tenant key.
	 *
	 *	@return	The required IGiKbTenantObj instance referenced by the Tenant key.
	 */
	IGiKbTenantObj getRequiredOwnerTenant( boolean forceRead );

	/**
	 *	Set the IGiKbTenantObj instance referenced by the Tenant key.
	 *
	 *	@param	value	the IGiKbTenantObj instance to be referenced by the Tenant key.
	 */
	void setRequiredOwnerTenant( IGiKbTenantObj value );

	/**
	 *	Get the IGiKbGelCacheObj instance referenced by the GelCache key.
	 *
	 *	@return	The IGiKbGelCacheObj instance referenced by the GelCache key.
	 */
	IGiKbGelCacheObj getRequiredContainerGelCache();

	/**
	 *	Get the required IGiKbGelCacheObj instance referenced by the GelCache key.
	 *
	 *	@return	The required IGiKbGelCacheObj instance referenced by the GelCache key.
	 */
	IGiKbGelCacheObj getRequiredContainerGelCache( boolean forceRead );

	/**
	 *	Set the IGiKbGelCacheObj instance referenced by the GelCache key.
	 *
	 *	@param	value	the IGiKbGelCacheObj instance to be referenced by the GelCache key.
	 */
	void setRequiredContainerGelCache( IGiKbGelCacheObj value );

	/**
	 *	Get the IGiKbGelInstructionObj instance referenced by the ChainInst key.
	 *
	 *	@return	The IGiKbGelInstructionObj instance referenced by the ChainInst key.
	 */
	IGiKbGelInstructionObj getOptionalLookupChainInst();

	/**
	 *	Get the optional IGiKbGelInstructionObj instance referenced by the ChainInst key.
	 *
	 *	@return	The optional IGiKbGelInstructionObj instance referenced by the ChainInst key.
	 */
	IGiKbGelInstructionObj getOptionalLookupChainInst( boolean forceRead );

	/**
	 *	Set the IGiKbGelInstructionObj instance referenced by the ChainInst key.
	 *
	 *	@param	value	the IGiKbGelInstructionObj instance to be referenced by the ChainInst key.
	 */
	void setOptionalLookupChainInst( IGiKbGelInstructionObj value );

	/**
	 *	Get the required long attribute TenantId.
	 *
	 *	@return	The required long attribute TenantId.
	 */
	long getRequiredTenantId();

	/**
	 *	Get the required long attribute GelCacheId.
	 *
	 *	@return	The required long attribute GelCacheId.
	 */
	long getRequiredGelCacheId();

	/**
	 *	Get the required long attribute GelInstId.
	 *
	 *	@return	The required long attribute GelInstId.
	 */
	long getRequiredGelInstId();

	/**
	 *	Set the required long attribute GelInstId.
	 *
	 *	@param value The required long attribute GelInstId value to be applied.
	 */
	void setRequiredGelInstId(long value);

	/**
	 *	Get the optional Long attribute ChainInstTenantId.
	 *
	 *	@return	The optional Long attribute ChainInstTenantId.
	 */
	Long getOptionalChainInstTenantId();

	/**
	 *	Get the optional Long attribute ChainInstGelCacheId.
	 *
	 *	@return	The optional Long attribute ChainInstGelCacheId.
	 */
	Long getOptionalChainInstGelCacheId();

	/**
	 *	Get the optional Long attribute ChainInstGelInstId.
	 *
	 *	@return	The optional Long attribute ChainInstGelInstId.
	 */
	Long getOptionalChainInstGelInstId();

	/**
	 *	Get the required String attribute SourceText.
	 *
	 *	@return	The required String attribute SourceText.
	 */
	String getRequiredSourceText();

	/**
	 *	Set the required String attribute SourceText.
	 *
	 *	@param value The required String attribute SourceText value to be applied.
	 */
	void setRequiredSourceText(String value);

	public void copyRecToOrig();
	public void copyOrigToRec();

}
