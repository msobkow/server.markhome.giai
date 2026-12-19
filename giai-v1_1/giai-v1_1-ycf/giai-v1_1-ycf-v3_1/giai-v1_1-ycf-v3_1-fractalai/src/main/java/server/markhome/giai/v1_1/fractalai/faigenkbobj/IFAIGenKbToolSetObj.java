/*
 *	server.markhome.giai.v1_1.ycf - Guided Intelligence Architecture Implementation Yorkton Code Fractal 1.1.42
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *
 *	These files are part of the Guided Intelligence Architecture Implementation Project GiAI Yorkton Code Fractal 1.1.42 tool used to produce
 *	the data storage repositories that GiAI uses to track and manage world-state information.  The tool produces Java JDK 25 compatible source code
 *	with attention to the restrictions imposed by TeaVM to also produce support for JavaScript based clients.  This code base is a direct copy and refactor
 *	pass of the Alpha 20 202611290000 code that was released for Yorkton Code Fractal 2.13.42-alpha20-202611290000; only the names of the packages, directories,
 *	licensing, and virtually everything else has changed, but the essence of how the Fractal operates and provides its functionality is unchanged.  Once this version
 *	successfully runs the knowledge base and models for the GiAI 1.1 systems, Alpha 21 will be released based on this variant of the code, and the code under
 *	The github repository git://github.com/msobkow/server.markhome.giai.giaiycf will be decommissioned and no longer included in the line and source counts for
 *	the project.
 *
 *	The old 2.13 foundation library CFLib and its sub-packages becomes the foundation of the giai-v1_1-ycf-core Service interfaces and implementations; they are
 *	Licensed under the GNU Librery General Public License, Version 3.0 or later, or under a Commercial License purchased from Mark Stephen Sobkow by contacting
 *	him at mark.sobkow@gmai.com negotiating terms to cover your legal requirements for your product and tool development plans, arrange payment using Canadian
 *	legal currency transfer facilities, and receive your customized Commercial License granting permission to extend and enhance the GNU Library GPL 3.0 or
 *	later and GNU GPL 3.0 or later licensed code base.
 *
 *	Most other GiAI code is licensed under the GNU General Public License, Version 3.0 or later, or under a Commercial License purchesed from Mark Sobkow
 *	as described above, with the sole exception of the GiAISecure and GiAIInterNet Schema Definitions and their fractal and hand-written implementations,
 *	which are Licensed under the Apache 2.0 License, as they are used to form the foundations for code used to secure end development applications and systems
 *	according to national and local security considerations, and to access the InterNet according to any security restrictions required by the duly elected
 *	government of the nation in question and the implementation of the security considerations.
 *
 *	In the event that you purchase a Commercial Development License, your License will be terminated if your organization distributes the application
 *	source code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or
 *	if you violate International or Canadian Legal Restrictions on Software Development and Deployment.
 *
 *	In the event that you purchase a Commercial Distribution License, your License will be terminated if your oganization is rebranded, merged, or restructured.
 *
 *	In the event that you purchase a Transferrable Commercial License, your License is only terminated if your organization develops or produces illegal software
 *	tools and technologies according to International Treaty Law, or Laws of the Country of Canada, in accordance with the legal restrictions on Canadian
 *	Application Source Code Development, Deployment, and Distribution.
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
 *	You may obtain a copy of the Open Source Licenses supported at:
 *
    http://gnu.org/
    http://apache.org/
 *
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen
 *	Sobkow for a commercial license at mark.sobkow@gmail.com.
 *
 *	SPDX-License-Identifier: Apache-2.0-or-later
 *	SPDX-License-Identifier: LGPL-3.0-or-later
 *	SPDX-License-Identifier: GPL-3.0-or-later
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-development-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-deployment-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-distribution-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-transferrable-ethical-license
 */

package server.markhome.giai.v1_1.ycf.fcgenkbobj;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.util.*;
import org.msscf.msscf.v2_13.cfcore.CFGenKb.*;
import org.msscf.msscf.v2_13.cflib.CFLib.*;
import org.msscf.msscf.v2_13.cflib.CFLib.xml.*;
import org.msscf.msscf.v2_13.cfcore.CFGenKb.*;

public interface ICFGenKbToolSetObj
	extends ICFLibAnyObj
{
	String getClassCode();
	/**
	 *	Realise this instance of a ToolSet.
	 *
	 *	@return	CFGenKbToolSetObj instance which should be subsequently referenced.
	 */
	ICFGenKbToolSetObj realise();

	/**
	 *	Forget this instance from the cache.
	 *	<p>
	 *	This method should only be invoked by implementation internals.
	 */
	void forget();

	/**
	 *	Re-read this instance by it's primary key.
	 *
	 *	@return	ICFGenKbToolSetObj the reference to the cached or read (realised) instance.
	 */
	ICFGenKbToolSetObj read();

	/**
	 *	Re-read this instance by it's primary key.
	 *
	 *	@return	ICFGenKbToolSetObj the reference to the cached or read (realised) instance.
	 */
	ICFGenKbToolSetObj read( boolean forceRead );

	/**
	 *	Initialize and return a locked edition of this ToolSet instance.
	 *
	 *	@return	The newly locked ICFGenKbToolSetEditObj edition of this instance.
	 */
	ICFGenKbToolSetEditObj beginEdit();

	/**
	 *	End this edition of this ToolSet instance.
	 *
	 *	@throws	CFLibNotSupportedException if you try to end a read-only view.
	 */
	void endEdit();

	/**
	 *	Get the current edition of this ToolSet instance.
	 *
	 *	@return	The ICFGenKbToolSetEditObj edition of this instance.
	 */
	ICFGenKbToolSetEditObj getEdit();

	/**
	 *	Get the current edition of this ToolSet instance as a ICFGenKbToolSetEditObj.
	 *
	 *	@return	The ICFGenKbToolSetEditObj edition of this instance.
	 */
	ICFGenKbToolSetEditObj getEditAsToolSet();

	/**
	 *	Get the ICFGenKbToolSetTableObj table cache which manages this instance.
	 *
	 *	@return	ICFGenKbToolSetTableObj table cache which manages this instance.
	 */
	ICFGenKbToolSetTableObj getToolSetTable();

	/**
	 *	Get the ICFGenKbSchemaObj schema cache which manages this instance.
	 *
	 *	@return	ICFGenKbSchemaObj schema cache which manages this instance.
	 */
	ICFGenKbSchemaObj getSchema();

	/**
	 *	Get the CFGenKbToolSetBuff instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	CFGenKbToolSetBuff instance which currently backs this object.
	 */
	CFGenKbToolSetBuff getBuff();

	/**
	 *	Internal use only.
	 */
	void setBuff( CFGenKbToolSetBuff value );

	/**
	 *	Get the CFGenKbToolSetBuff instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	CFGenKbToolSetBuff instance which currently backs this object.
	 */
	CFGenKbToolSetBuff getToolSetBuff();

	/**
	 *	Get the primary key of this instance.
	 *
	 *	@return	CFGenKbToolSetPKey primary key for this instance.
	 */
	CFGenKbToolSetPKey getPKey();

	/**
	 *	Set the primary key of this instance.
	 *	<p>
	 *	This method should only be invoked by implementation internals.
	 *
	 *	@param CFGenKbToolSetPKey primary key value for this instance.
	 */
	void setPKey( CFGenKbToolSetPKey value );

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
	 *	Get the required ICFGenKbToolObj instance referenced by the Tool0 key.
	 *
	 *	@return	The required ICFGenKbToolObj instance referenced by the Tool0 key.
	 */
	ICFGenKbToolObj getRequiredLookupTool0();

	/**
	 *	Get the required ICFGenKbToolObj instance referenced by the Tool0 key.
	 *
	 *	@return	The required ICFGenKbToolObj instance referenced by the Tool0 key.
	 */
	ICFGenKbToolObj getRequiredLookupTool0( boolean forceRead );

	/**
	 *	Get the optional ICFGenKbToolObj instance referenced by the Tool1 key.
	 *
	 *	@return	The optional ICFGenKbToolObj instance referenced by the Tool1 key.
	 */
	ICFGenKbToolObj getOptionalLookupTool1();

	/**
	 *	Get the optional ICFGenKbToolObj instance referenced by the Tool1 key.
	 *
	 *	@return	The optional ICFGenKbToolObj instance referenced by the Tool1 key.
	 */
	ICFGenKbToolObj getOptionalLookupTool1( boolean forceRead );

	/**
	 *	Get the optional ICFGenKbToolObj instance referenced by the Tool2 key.
	 *
	 *	@return	The optional ICFGenKbToolObj instance referenced by the Tool2 key.
	 */
	ICFGenKbToolObj getOptionalLookupTool2();

	/**
	 *	Get the optional ICFGenKbToolObj instance referenced by the Tool2 key.
	 *
	 *	@return	The optional ICFGenKbToolObj instance referenced by the Tool2 key.
	 */
	ICFGenKbToolObj getOptionalLookupTool2( boolean forceRead );

	/**
	 *	Get the optional ICFGenKbToolObj instance referenced by the Tool3 key.
	 *
	 *	@return	The optional ICFGenKbToolObj instance referenced by the Tool3 key.
	 */
	ICFGenKbToolObj getOptionalLookupTool3();

	/**
	 *	Get the optional ICFGenKbToolObj instance referenced by the Tool3 key.
	 *
	 *	@return	The optional ICFGenKbToolObj instance referenced by the Tool3 key.
	 */
	ICFGenKbToolObj getOptionalLookupTool3( boolean forceRead );

	/**
	 *	Get the optional ICFGenKbToolObj instance referenced by the Tool4 key.
	 *
	 *	@return	The optional ICFGenKbToolObj instance referenced by the Tool4 key.
	 */
	ICFGenKbToolObj getOptionalLookupTool4();

	/**
	 *	Get the optional ICFGenKbToolObj instance referenced by the Tool4 key.
	 *
	 *	@return	The optional ICFGenKbToolObj instance referenced by the Tool4 key.
	 */
	ICFGenKbToolObj getOptionalLookupTool4( boolean forceRead );

	/**
	 *	Get the optional ICFGenKbToolObj instance referenced by the Tool5 key.
	 *
	 *	@return	The optional ICFGenKbToolObj instance referenced by the Tool5 key.
	 */
	ICFGenKbToolObj getOptionalLookupTool5();

	/**
	 *	Get the optional ICFGenKbToolObj instance referenced by the Tool5 key.
	 *
	 *	@return	The optional ICFGenKbToolObj instance referenced by the Tool5 key.
	 */
	ICFGenKbToolObj getOptionalLookupTool5( boolean forceRead );

	/**
	 *	Get the optional ICFGenKbToolObj instance referenced by the Tool6 key.
	 *
	 *	@return	The optional ICFGenKbToolObj instance referenced by the Tool6 key.
	 */
	ICFGenKbToolObj getOptionalLookupTool6();

	/**
	 *	Get the optional ICFGenKbToolObj instance referenced by the Tool6 key.
	 *
	 *	@return	The optional ICFGenKbToolObj instance referenced by the Tool6 key.
	 */
	ICFGenKbToolObj getOptionalLookupTool6( boolean forceRead );

	/**
	 *	Get the optional ICFGenKbToolObj instance referenced by the Tool7 key.
	 *
	 *	@return	The optional ICFGenKbToolObj instance referenced by the Tool7 key.
	 */
	ICFGenKbToolObj getOptionalLookupTool7();

	/**
	 *	Get the optional ICFGenKbToolObj instance referenced by the Tool7 key.
	 *
	 *	@return	The optional ICFGenKbToolObj instance referenced by the Tool7 key.
	 */
	ICFGenKbToolObj getOptionalLookupTool7( boolean forceRead );

	/**
	 *	Internal use only.
	 */
	void copyPKeyToBuff();

	/**
	 *	Internal use only.
	 */
	void copyBuffToPKey();

}fcgenkbobj;
