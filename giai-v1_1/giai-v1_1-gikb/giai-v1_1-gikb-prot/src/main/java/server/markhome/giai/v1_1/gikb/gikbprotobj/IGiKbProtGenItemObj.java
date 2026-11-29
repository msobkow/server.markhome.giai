// Description: Java 25 Object interface for GiKbProt GenItem.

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

public interface IGiKbProtGenItemObj
	extends ICFAnyObj
{
	/**
	 *	Initially, the class code for an object is IGiKbProtGenItem.CLASS_CODE, but the Obj layer relies on class code translation to map those
	 *	backing store entities to a runtime set of front-facing classcodes that the clients download and use when talking to the server implementing this code base.
	 *
	 *	@return The runtime class code used by this object. Only after the system is fully booted are these values stable and reliable.
	 */
	int getClassCode();
	/**
	 *	Realise this instance of a GenItem.
	 *
	 *	@return	GiKbProtGenItemObj instance which should be subsequently referenced.
	 */
	IGiKbProtGenItemObj realise();

	/**
	 *	Forget this instance from the cache.
	 *	<p>
	 *	This method should only be invoked by implementation internals.
	 */
	void forget();

	/**
	 *	Re-read this instance by it's primary key.
	 *
	 *	@return	IGiKbProtGenItemObj the reference to the cached or read (realised) instance.
	 */
	IGiKbProtGenItemObj read();

	/**
	 *	Re-read this instance by it's primary key.
	 *
	 *	@return	IGiKbProtGenItemObj the reference to the cached or read (realised) instance.
	 */
	IGiKbProtGenItemObj read( boolean forceRead );

	/**
	 *	Initialize and return a locked edition of this GenItem instance.
	 *
	 *	@return	The newly locked IGiKbProtGenItemEditObj edition of this instance.
	 */
	IGiKbProtGenItemEditObj beginEdit();

	/**
	 *	End this edition of this GenItem instance.
	 *
	 *	@throws	CFNotSupportedException if you try to end a read-only view.
	 */
	void endEdit();

	/**
	 *	Get the current edition of this GenItem instance.
	 *
	 *	@return	The IGiKbProtGenItemEditObj edition of this instance.
	 */
	IGiKbProtGenItemEditObj getEdit();

	/**
	 *	Get the current edition of this GenItem instance as a IGiKbProtGenItemEditObj.
	 *
	 *	@return	The IGiKbProtGenItemEditObj edition of this instance.
	 */
	IGiKbProtGenItemEditObj getEditAsGenItem();

	/**
	 *	Get the IGiKbProtGenItemTableObj table cache which manages this instance.
	 *
	 *	@return	IGiKbProtGenItemTableObj table cache which manages this instance.
	 */
	IGiKbProtGenItemTableObj getGenItemTable();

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
	 *	Get the IGiKbProtGenItem instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	IGiKbProtGenItem instance which currently backs this object.
	 */
	IGiKbProtGenItem getRec();

	/**
	 *	Internal use only.
	 */
	void setRec( IGiKbProtGenItem value );

	/**
	 *	Get the IGiKbProtGenItem instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	IGiKbProtGenItem instance which currently backs this object.
	 */
	IGiKbProtGenItem getGenItemRec();

	/**
	 *	Get the primary key of this instance.
	 *
	 *	@return	IGiKbProtGenItemPKey primary key for this instance.
	 */
	IGiKbProtGenItemPKey getPKey();

	/**
	 *	Set the primary key of this instance.
	 *	<p>
	 *	This method should only be invoked by implementation internals.
	 *
	 *	@param IGiKbProtGenItemPKey primary key value for this instance.
	 */
	void setPKey( IGiKbProtGenItemPKey value );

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
	 *	Get the required IGiKbProtTenantObj instance referenced by the Tenant key.
	 *
	 *	@return	The required IGiKbProtTenantObj instance referenced by the Tenant key.
	 */
	IGiKbProtTenantObj getRequiredOwnerTenant();

	/**
	 *	Get the required IGiKbProtTenantObj instance referenced by the Tenant key.
	 *
	 *	@return	The required IGiKbProtTenantObj instance referenced by the Tenant key.
	 */
	IGiKbProtTenantObj getRequiredOwnerTenant( boolean forceRead );

	/**
	 *	Get the required IGiKbProtRuleCartObj instance referenced by the Cartridge key.
	 *
	 *	@return	The required IGiKbProtRuleCartObj instance referenced by the Cartridge key.
	 */
	IGiKbProtRuleCartObj getRequiredContainerCartridge();

	/**
	 *	Get the required IGiKbProtRuleCartObj instance referenced by the Cartridge key.
	 *
	 *	@return	The required IGiKbProtRuleCartObj instance referenced by the Cartridge key.
	 */
	IGiKbProtRuleCartObj getRequiredContainerCartridge( boolean forceRead );

	/**
	 *	Get the required IGiKbProtRuleTypeObj instance referenced by the RuleType key.
	 *
	 *	@return	The required IGiKbProtRuleTypeObj instance referenced by the RuleType key.
	 */
	IGiKbProtRuleTypeObj getRequiredLookupRuleType();

	/**
	 *	Get the required IGiKbProtRuleTypeObj instance referenced by the RuleType key.
	 *
	 *	@return	The required IGiKbProtRuleTypeObj instance referenced by the RuleType key.
	 */
	IGiKbProtRuleTypeObj getRequiredLookupRuleType( boolean forceRead );

	/**
	 *	Get the required IGiKbProtToolSetObj instance referenced by the ToolSet key.
	 *
	 *	@return	The required IGiKbProtToolSetObj instance referenced by the ToolSet key.
	 */
	IGiKbProtToolSetObj getRequiredLookupToolSet();

	/**
	 *	Get the required IGiKbProtToolSetObj instance referenced by the ToolSet key.
	 *
	 *	@return	The required IGiKbProtToolSetObj instance referenced by the ToolSet key.
	 */
	IGiKbProtToolSetObj getRequiredLookupToolSet( boolean forceRead );

	/**
	 *	Get the optional IGiKbProtDefClassObj instance referenced by the ScopeDef key.
	 *
	 *	@return	The optional IGiKbProtDefClassObj instance referenced by the ScopeDef key.
	 */
	IGiKbProtDefClassObj getOptionalLookupScopeDef();

	/**
	 *	Get the optional IGiKbProtDefClassObj instance referenced by the ScopeDef key.
	 *
	 *	@return	The optional IGiKbProtDefClassObj instance referenced by the ScopeDef key.
	 */
	IGiKbProtDefClassObj getOptionalLookupScopeDef( boolean forceRead );

	/**
	 *	Get the required IGiKbProtDefClassObj instance referenced by the GenDef key.
	 *
	 *	@return	The required IGiKbProtDefClassObj instance referenced by the GenDef key.
	 */
	IGiKbProtDefClassObj getRequiredLookupGenDef();

	/**
	 *	Get the required IGiKbProtDefClassObj instance referenced by the GenDef key.
	 *
	 *	@return	The required IGiKbProtDefClassObj instance referenced by the GenDef key.
	 */
	IGiKbProtDefClassObj getRequiredLookupGenDef( boolean forceRead );

	/**
	 *	Get the optional IGiKbProtGelExecutableObj instance referenced by the GelExec key.
	 *
	 *	@return	The optional IGiKbProtGelExecutableObj instance referenced by the GelExec key.
	 */
	IGiKbProtGelExecutableObj getOptionalComponentsGelExec();

	/**
	 *	Get the optional IGiKbProtGelExecutableObj instance referenced by the GelExec key.
	 *
	 *	@return	The optional IGiKbProtGelExecutableObj instance referenced by the GelExec key.
	 */
	IGiKbProtGelExecutableObj getOptionalComponentsGelExec( boolean forceRead );

	/**
	 *	Get the optional IGiKbProtGenItemObj instance referenced by the Probe key.
	 *
	 *	@return	The optional IGiKbProtGenItemObj instance referenced by the Probe key.
	 */
	IGiKbProtGenItemObj getOptionalLookupProbe();

	/**
	 *	Get the optional IGiKbProtGenItemObj instance referenced by the Probe key.
	 *
	 *	@return	The optional IGiKbProtGenItemObj instance referenced by the Probe key.
	 */
	IGiKbProtGenItemObj getOptionalLookupProbe( boolean forceRead );

	/**
	 *	Get the required long attribute TenantId.
	 *
	 *	@return	The required long attribute TenantId.
	 */
	long getRequiredTenantId();

	/**
	 *	Get the required long attribute CartridgeId.
	 *
	 *	@return	The required long attribute CartridgeId.
	 */
	long getRequiredCartridgeId();

	/**
	 *	Get the required long attribute ItemId.
	 *
	 *	@return	The required long attribute ItemId.
	 */
	long getRequiredItemId();

	/**
	 *	Get the required short attribute RuleTypeId.
	 *
	 *	@return	The required short attribute RuleTypeId.
	 */
	short getRequiredRuleTypeId();

	/**
	 *	Get the required String attribute Name.
	 *
	 *	@return	The required String attribute Name.
	 */
	String getRequiredName();

	/**
	 *	Get the required short attribute ToolSetId.
	 *
	 *	@return	The required short attribute ToolSetId.
	 */
	short getRequiredToolSetId();

	/**
	 *	Get the optional Short attribute ScopeDefId.
	 *
	 *	@return	The optional Short attribute ScopeDefId.
	 */
	Short getOptionalScopeDefId();

	/**
	 *	Get the required short attribute GenDefId.
	 *
	 *	@return	The required short attribute GenDefId.
	 */
	short getRequiredGenDefId();

	/**
	 *	Get the optional Long attribute GelExecutableTenantId.
	 *
	 *	@return	The optional Long attribute GelExecutableTenantId.
	 */
	Long getOptionalGelExecutableTenantId();

	/**
	 *	Get the optional Long attribute GelExecutableGelCacheId.
	 *
	 *	@return	The optional Long attribute GelExecutableGelCacheId.
	 */
	Long getOptionalGelExecutableGelCacheId();

	/**
	 *	Get the optional Long attribute GelExecutableId.
	 *
	 *	@return	The optional Long attribute GelExecutableId.
	 */
	Long getOptionalGelExecutableId();

	/**
	 *	Get the optional Long attribute ProbeTenantId.
	 *
	 *	@return	The optional Long attribute ProbeTenantId.
	 */
	Long getOptionalProbeTenantId();

	/**
	 *	Get the optional Long attribute ProbeCartridgeId.
	 *
	 *	@return	The optional Long attribute ProbeCartridgeId.
	 */
	Long getOptionalProbeCartridgeId();

	/**
	 *	Get the optional Long attribute ProbeGenItemId.
	 *
	 *	@return	The optional Long attribute ProbeGenItemId.
	 */
	Long getOptionalProbeGenItemId();

	/**
	 *	Internal use only.
	 */
	void copyPKeyToRec();

	/**
	 *	Internal use only.
	 */
	void copyRecToPKey();

}
