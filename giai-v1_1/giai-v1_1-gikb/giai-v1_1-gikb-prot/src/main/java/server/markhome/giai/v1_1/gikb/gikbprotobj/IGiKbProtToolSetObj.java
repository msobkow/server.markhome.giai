// Description: Java 25 Object interface for GiKbProt ToolSet.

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

public interface IGiKbProtToolSetObj
	extends ICFAnyObj
{
	/**
	 *	Initially, the class code for an object is IGiKbProtToolSet.CLASS_CODE, but the Obj layer relies on class code translation to map those
	 *	backing store entities to a runtime set of front-facing classcodes that the clients download and use when talking to the server implementing this code base.
	 *
	 *	@return The runtime class code used by this object. Only after the system is fully booted are these values stable and reliable.
	 */
	int getClassCode();
	/**
	 *	Realise this instance of a ToolSet.
	 *
	 *	@return	GiKbProtToolSetObj instance which should be subsequently referenced.
	 */
	IGiKbProtToolSetObj realise();

	/**
	 *	Forget this instance from the cache.
	 *	<p>
	 *	This method should only be invoked by implementation internals.
	 */
	void forget();

	/**
	 *	Re-read this instance by it's primary key.
	 *
	 *	@return	IGiKbProtToolSetObj the reference to the cached or read (realised) instance.
	 */
	IGiKbProtToolSetObj read();

	/**
	 *	Re-read this instance by it's primary key.
	 *
	 *	@return	IGiKbProtToolSetObj the reference to the cached or read (realised) instance.
	 */
	IGiKbProtToolSetObj read( boolean forceRead );

	/**
	 *	Initialize and return a locked edition of this ToolSet instance.
	 *
	 *	@return	The newly locked IGiKbProtToolSetEditObj edition of this instance.
	 */
	IGiKbProtToolSetEditObj beginEdit();

	/**
	 *	End this edition of this ToolSet instance.
	 *
	 *	@throws	CFNotSupportedException if you try to end a read-only view.
	 */
	void endEdit();

	/**
	 *	Get the current edition of this ToolSet instance.
	 *
	 *	@return	The IGiKbProtToolSetEditObj edition of this instance.
	 */
	IGiKbProtToolSetEditObj getEdit();

	/**
	 *	Get the current edition of this ToolSet instance as a IGiKbProtToolSetEditObj.
	 *
	 *	@return	The IGiKbProtToolSetEditObj edition of this instance.
	 */
	IGiKbProtToolSetEditObj getEditAsToolSet();

	/**
	 *	Get the IGiKbProtToolSetTableObj table cache which manages this instance.
	 *
	 *	@return	IGiKbProtToolSetTableObj table cache which manages this instance.
	 */
	IGiKbProtToolSetTableObj getToolSetTable();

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
	 *	Get the IGiKbProtToolSet instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	IGiKbProtToolSet instance which currently backs this object.
	 */
	IGiKbProtToolSet getRec();

	/**
	 *	Internal use only.
	 */
	void setRec( IGiKbProtToolSet value );

	/**
	 *	Get the IGiKbProtToolSet instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	IGiKbProtToolSet instance which currently backs this object.
	 */
	IGiKbProtToolSet getToolSetRec();

	/**
	 *	Get the primary key of this instance.
	 *
	 *	@return	Short primary key for this instance.
	 */
	Short getPKey();

	/**
	 *	Set the primary key of this instance.
	 *	<p>
	 *	This method should only be invoked by implementation internals.
	 *
	 *	@param Short primary key value for this instance.
	 */
	void setPKey( Short value );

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
	 *	Get the required IGiKbProtToolObj instance referenced by the Tool0 key.
	 *
	 *	@return	The required IGiKbProtToolObj instance referenced by the Tool0 key.
	 */
	IGiKbProtToolObj getRequiredLookupTool0();

	/**
	 *	Get the required IGiKbProtToolObj instance referenced by the Tool0 key.
	 *
	 *	@return	The required IGiKbProtToolObj instance referenced by the Tool0 key.
	 */
	IGiKbProtToolObj getRequiredLookupTool0( boolean forceRead );

	/**
	 *	Get the optional IGiKbProtToolObj instance referenced by the Tool1 key.
	 *
	 *	@return	The optional IGiKbProtToolObj instance referenced by the Tool1 key.
	 */
	IGiKbProtToolObj getOptionalLookupTool1();

	/**
	 *	Get the optional IGiKbProtToolObj instance referenced by the Tool1 key.
	 *
	 *	@return	The optional IGiKbProtToolObj instance referenced by the Tool1 key.
	 */
	IGiKbProtToolObj getOptionalLookupTool1( boolean forceRead );

	/**
	 *	Get the optional IGiKbProtToolObj instance referenced by the Tool2 key.
	 *
	 *	@return	The optional IGiKbProtToolObj instance referenced by the Tool2 key.
	 */
	IGiKbProtToolObj getOptionalLookupTool2();

	/**
	 *	Get the optional IGiKbProtToolObj instance referenced by the Tool2 key.
	 *
	 *	@return	The optional IGiKbProtToolObj instance referenced by the Tool2 key.
	 */
	IGiKbProtToolObj getOptionalLookupTool2( boolean forceRead );

	/**
	 *	Get the optional IGiKbProtToolObj instance referenced by the Tool3 key.
	 *
	 *	@return	The optional IGiKbProtToolObj instance referenced by the Tool3 key.
	 */
	IGiKbProtToolObj getOptionalLookupTool3();

	/**
	 *	Get the optional IGiKbProtToolObj instance referenced by the Tool3 key.
	 *
	 *	@return	The optional IGiKbProtToolObj instance referenced by the Tool3 key.
	 */
	IGiKbProtToolObj getOptionalLookupTool3( boolean forceRead );

	/**
	 *	Get the optional IGiKbProtToolObj instance referenced by the Tool4 key.
	 *
	 *	@return	The optional IGiKbProtToolObj instance referenced by the Tool4 key.
	 */
	IGiKbProtToolObj getOptionalLookupTool4();

	/**
	 *	Get the optional IGiKbProtToolObj instance referenced by the Tool4 key.
	 *
	 *	@return	The optional IGiKbProtToolObj instance referenced by the Tool4 key.
	 */
	IGiKbProtToolObj getOptionalLookupTool4( boolean forceRead );

	/**
	 *	Get the optional IGiKbProtToolObj instance referenced by the Tool5 key.
	 *
	 *	@return	The optional IGiKbProtToolObj instance referenced by the Tool5 key.
	 */
	IGiKbProtToolObj getOptionalLookupTool5();

	/**
	 *	Get the optional IGiKbProtToolObj instance referenced by the Tool5 key.
	 *
	 *	@return	The optional IGiKbProtToolObj instance referenced by the Tool5 key.
	 */
	IGiKbProtToolObj getOptionalLookupTool5( boolean forceRead );

	/**
	 *	Get the optional IGiKbProtToolObj instance referenced by the Tool6 key.
	 *
	 *	@return	The optional IGiKbProtToolObj instance referenced by the Tool6 key.
	 */
	IGiKbProtToolObj getOptionalLookupTool6();

	/**
	 *	Get the optional IGiKbProtToolObj instance referenced by the Tool6 key.
	 *
	 *	@return	The optional IGiKbProtToolObj instance referenced by the Tool6 key.
	 */
	IGiKbProtToolObj getOptionalLookupTool6( boolean forceRead );

	/**
	 *	Get the optional IGiKbProtToolObj instance referenced by the Tool7 key.
	 *
	 *	@return	The optional IGiKbProtToolObj instance referenced by the Tool7 key.
	 */
	IGiKbProtToolObj getOptionalLookupTool7();

	/**
	 *	Get the optional IGiKbProtToolObj instance referenced by the Tool7 key.
	 *
	 *	@return	The optional IGiKbProtToolObj instance referenced by the Tool7 key.
	 */
	IGiKbProtToolObj getOptionalLookupTool7( boolean forceRead );

	/**
	 *	Get the required short attribute Id.
	 *
	 *	@return	The required short attribute Id.
	 */
	short getRequiredId();

	/**
	 *	Get the required String attribute Name.
	 *
	 *	@return	The required String attribute Name.
	 */
	String getRequiredName();

	/**
	 *	Get the optional String attribute Descr.
	 *
	 *	@return	The optional String attribute Descr.
	 */
	String getOptionalDescr();

	/**
	 *	Get the optional String attribute RevisionString.
	 *
	 *	@return	The optional String attribute RevisionString.
	 */
	String getOptionalRevisionString();

	/**
	 *	Get the required boolean attribute IsSupported.
	 *
	 *	@return	The required boolean attribute IsSupported.
	 */
	boolean getRequiredIsSupported();

	/**
	 *	Get the required boolean attribute Generate.
	 *
	 *	@return	The required boolean attribute Generate.
	 */
	boolean getRequiredGenerate();

	/**
	 *	Get the required short attribute ToolId0.
	 *
	 *	@return	The required short attribute ToolId0.
	 */
	short getRequiredToolId0();

	/**
	 *	Get the optional Short attribute ToolId1.
	 *
	 *	@return	The optional Short attribute ToolId1.
	 */
	Short getOptionalToolId1();

	/**
	 *	Get the optional Short attribute ToolId2.
	 *
	 *	@return	The optional Short attribute ToolId2.
	 */
	Short getOptionalToolId2();

	/**
	 *	Get the optional Short attribute ToolId3.
	 *
	 *	@return	The optional Short attribute ToolId3.
	 */
	Short getOptionalToolId3();

	/**
	 *	Get the optional Short attribute ToolId4.
	 *
	 *	@return	The optional Short attribute ToolId4.
	 */
	Short getOptionalToolId4();

	/**
	 *	Get the optional Short attribute ToolId5.
	 *
	 *	@return	The optional Short attribute ToolId5.
	 */
	Short getOptionalToolId5();

	/**
	 *	Get the optional Short attribute ToolId6.
	 *
	 *	@return	The optional Short attribute ToolId6.
	 */
	Short getOptionalToolId6();

	/**
	 *	Get the optional Short attribute ToolId7.
	 *
	 *	@return	The optional Short attribute ToolId7.
	 */
	Short getOptionalToolId7();

	/**
	 *	Internal use only.
	 */
	void copyPKeyToRec();

	/**
	 *	Internal use only.
	 */
	void copyRecToPKey();

}
