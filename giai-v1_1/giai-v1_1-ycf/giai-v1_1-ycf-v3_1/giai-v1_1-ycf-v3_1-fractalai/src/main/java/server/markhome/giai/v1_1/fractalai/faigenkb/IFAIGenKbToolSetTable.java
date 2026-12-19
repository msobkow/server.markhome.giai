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

package server.markhome.giai.v1_1.ycf.fcgenkb;

import java.lang.reflect.*;
import java.net.*;
import java.rmi.*;
import java.sql.*;
import java.text.*;
import java.util.*;
import org.msscf.msscf.v2_13.cflib.CFLib.*;
import org.msscf.msscf.v2_13.cflib.CFLib.xml.*;
import org.msscf.msscf.v2_13.cfcore.CFGenKb.*;

/*
 *	CFGenKbToolSetTable database interface for ToolSet
 */
public interface ICFGenKbToolSetTable
{

	/**
	 *	Create the instance in the database, and update the specified buffer
	 *	with the assigned primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	Buff	The buffer to be created.
	 */
	void createToolSet( CFGenKbAuthorization Authorization,
		CFGenKbToolSetBuff Buff );


	/**
	 *	Update the instance in the database, and update the specified buffer
	 *	with any calculated changes imposed by the associated stored procedure.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	Buff	The buffer to be updated.
	 */
	void updateToolSet( CFGenKbAuthorization Authorization,
		CFGenKbToolSetBuff Buff );


	/**
	 *	Delete the instance from the database.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	Buff	The buffer to be deleted.
	 */
	void deleteToolSet( CFGenKbAuthorization Authorization,
		CFGenKbToolSetBuff Buff );
	/**
	 *	Delete the ToolSet instance identified by the primary key attributes.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argId	The ToolSet key attribute of the instance generating the id.
	 */
	void deleteToolSetByIdIdx( CFGenKbAuthorization Authorization,
		short argId );

	/**
	 *	Delete the ToolSet instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The primary key identifying the instance to be deleted.
	 */
	void deleteToolSetByIdIdx( CFGenKbAuthorization Authorization,
		CFGenKbToolSetPKey argKey );
	/**
	 *	Delete the ToolSet instances identified by the key NameIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argName	The ToolSet key attribute of the instance generating the id.
	 */
	void deleteToolSetByNameIdx( CFGenKbAuthorization Authorization,
		String argName );

	/**
	 *	Delete the ToolSet instances identified by the key NameIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	void deleteToolSetByNameIdx( CFGenKbAuthorization Authorization,
		CFGenKbToolSetByNameIdxKey argKey );
	/**
	 *	Delete the ToolSet instances identified by the key Tool0Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argToolId0	The ToolSet key attribute of the instance generating the id.
	 */
	void deleteToolSetByTool0Idx( CFGenKbAuthorization Authorization,
		short argToolId0 );

	/**
	 *	Delete the ToolSet instances identified by the key Tool0Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	void deleteToolSetByTool0Idx( CFGenKbAuthorization Authorization,
		CFGenKbToolSetByTool0IdxKey argKey );
	/**
	 *	Delete the ToolSet instances identified by the key Tool1Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argToolId1	The ToolSet key attribute of the instance generating the id.
	 */
	void deleteToolSetByTool1Idx( CFGenKbAuthorization Authorization,
		Short argToolId1 );

	/**
	 *	Delete the ToolSet instances identified by the key Tool1Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	void deleteToolSetByTool1Idx( CFGenKbAuthorization Authorization,
		CFGenKbToolSetByTool1IdxKey argKey );
	/**
	 *	Delete the ToolSet instances identified by the key Tool2Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argToolId2	The ToolSet key attribute of the instance generating the id.
	 */
	void deleteToolSetByTool2Idx( CFGenKbAuthorization Authorization,
		Short argToolId2 );

	/**
	 *	Delete the ToolSet instances identified by the key Tool2Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	void deleteToolSetByTool2Idx( CFGenKbAuthorization Authorization,
		CFGenKbToolSetByTool2IdxKey argKey );
	/**
	 *	Delete the ToolSet instances identified by the key Tool3Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argToolId3	The ToolSet key attribute of the instance generating the id.
	 */
	void deleteToolSetByTool3Idx( CFGenKbAuthorization Authorization,
		Short argToolId3 );

	/**
	 *	Delete the ToolSet instances identified by the key Tool3Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	void deleteToolSetByTool3Idx( CFGenKbAuthorization Authorization,
		CFGenKbToolSetByTool3IdxKey argKey );
	/**
	 *	Delete the ToolSet instances identified by the key Tool4Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argToolId4	The ToolSet key attribute of the instance generating the id.
	 */
	void deleteToolSetByTool4Idx( CFGenKbAuthorization Authorization,
		Short argToolId4 );

	/**
	 *	Delete the ToolSet instances identified by the key Tool4Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	void deleteToolSetByTool4Idx( CFGenKbAuthorization Authorization,
		CFGenKbToolSetByTool4IdxKey argKey );
	/**
	 *	Delete the ToolSet instances identified by the key Tool5Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argToolId5	The ToolSet key attribute of the instance generating the id.
	 */
	void deleteToolSetByTool5Idx( CFGenKbAuthorization Authorization,
		Short argToolId5 );

	/**
	 *	Delete the ToolSet instances identified by the key Tool5Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	void deleteToolSetByTool5Idx( CFGenKbAuthorization Authorization,
		CFGenKbToolSetByTool5IdxKey argKey );
	/**
	 *	Delete the ToolSet instances identified by the key Tool6Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argToolId6	The ToolSet key attribute of the instance generating the id.
	 */
	void deleteToolSetByTool6Idx( CFGenKbAuthorization Authorization,
		Short argToolId6 );

	/**
	 *	Delete the ToolSet instances identified by the key Tool6Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	void deleteToolSetByTool6Idx( CFGenKbAuthorization Authorization,
		CFGenKbToolSetByTool6IdxKey argKey );
	/**
	 *	Delete the ToolSet instances identified by the key Tool7Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argToolId7	The ToolSet key attribute of the instance generating the id.
	 */
	void deleteToolSetByTool7Idx( CFGenKbAuthorization Authorization,
		Short argToolId7 );

	/**
	 *	Delete the ToolSet instances identified by the key Tool7Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	void deleteToolSetByTool7Idx( CFGenKbAuthorization Authorization,
		CFGenKbToolSetByTool7IdxKey argKey );


	/**
	 *	Read the derived ToolSet buffer instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the ToolSet instance to be read.
	 *
	 *	@return The buffer instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	CFGenKbToolSetBuff readDerived( CFGenKbAuthorization Authorization,
		CFGenKbToolSetPKey PKey );

	/**
	 *	Lock the derived ToolSet buffer instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the ToolSet instance to be locked.
	 *
	 *	@return The buffer instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	CFGenKbToolSetBuff lockDerived( CFGenKbAuthorization Authorization,
		CFGenKbToolSetPKey PKey );

	/**
	 *	Read all ToolSet instances.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@return An array of derived buffer instances, potentially with 0 elements in the set.
	 */
	CFGenKbToolSetBuff[] readAllDerived( CFGenKbAuthorization Authorization );

	/**
	 *	Read the derived ToolSet buffer instance identified by the unique key IdIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argId	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return The buffer instance for the specified key, or null if there is
	 *		no such existing key value.
	 */
	CFGenKbToolSetBuff readDerivedByIdIdx( CFGenKbAuthorization Authorization,
		short Id );

	/**
	 *	Read the derived ToolSet buffer instance identified by the unique key NameIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argName	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return The buffer instance for the specified key, or null if there is
	 *		no such existing key value.
	 */
	CFGenKbToolSetBuff readDerivedByNameIdx( CFGenKbAuthorization Authorization,
		String Name );

	/**
	 *	Read an array of the derived ToolSet buffer instances identified by the duplicate key Tool0Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argToolId0	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return An array of derived buffer instances for the specified key, potentially with 0 elements in the set.
	 */
	CFGenKbToolSetBuff[] readDerivedByTool0Idx( CFGenKbAuthorization Authorization,
		short ToolId0 );

	/**
	 *	Read an array of the derived ToolSet buffer instances identified by the duplicate key Tool1Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argToolId1	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return An array of derived buffer instances for the specified key, potentially with 0 elements in the set.
	 */
	CFGenKbToolSetBuff[] readDerivedByTool1Idx( CFGenKbAuthorization Authorization,
		Short ToolId1 );

	/**
	 *	Read an array of the derived ToolSet buffer instances identified by the duplicate key Tool2Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argToolId2	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return An array of derived buffer instances for the specified key, potentially with 0 elements in the set.
	 */
	CFGenKbToolSetBuff[] readDerivedByTool2Idx( CFGenKbAuthorization Authorization,
		Short ToolId2 );

	/**
	 *	Read an array of the derived ToolSet buffer instances identified by the duplicate key Tool3Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argToolId3	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return An array of derived buffer instances for the specified key, potentially with 0 elements in the set.
	 */
	CFGenKbToolSetBuff[] readDerivedByTool3Idx( CFGenKbAuthorization Authorization,
		Short ToolId3 );

	/**
	 *	Read an array of the derived ToolSet buffer instances identified by the duplicate key Tool4Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argToolId4	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return An array of derived buffer instances for the specified key, potentially with 0 elements in the set.
	 */
	CFGenKbToolSetBuff[] readDerivedByTool4Idx( CFGenKbAuthorization Authorization,
		Short ToolId4 );

	/**
	 *	Read an array of the derived ToolSet buffer instances identified by the duplicate key Tool5Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argToolId5	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return An array of derived buffer instances for the specified key, potentially with 0 elements in the set.
	 */
	CFGenKbToolSetBuff[] readDerivedByTool5Idx( CFGenKbAuthorization Authorization,
		Short ToolId5 );

	/**
	 *	Read an array of the derived ToolSet buffer instances identified by the duplicate key Tool6Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argToolId6	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return An array of derived buffer instances for the specified key, potentially with 0 elements in the set.
	 */
	CFGenKbToolSetBuff[] readDerivedByTool6Idx( CFGenKbAuthorization Authorization,
		Short ToolId6 );

	/**
	 *	Read an array of the derived ToolSet buffer instances identified by the duplicate key Tool7Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argToolId7	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return An array of derived buffer instances for the specified key, potentially with 0 elements in the set.
	 */
	CFGenKbToolSetBuff[] readDerivedByTool7Idx( CFGenKbAuthorization Authorization,
		Short ToolId7 );

	/**
	 *	Read the specific ToolSet buffer instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the ToolSet instance to be locked.
	 *
	 *	@return The buffer instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFLibNotSupportedException thrown by client-side implementations.
	 */
	CFGenKbToolSetBuff readBuff( CFGenKbAuthorization Authorization,
		CFGenKbToolSetPKey PKey );

	/**
	 *	Lock the specific ToolSet buffer instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the ToolSet instance to be locked.
	 *
	 *	@return The buffer instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFLibNotSupportedException thrown by client-side implementations.
	 */
	CFGenKbToolSetBuff lockBuff( CFGenKbAuthorization Authorization,
		CFGenKbToolSetPKey PKey );

	/**
	 *	Read all the specific ToolSet buffer instances.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@return All the specific ToolSet instances in the database accessible for the Authorization.
	 */
	CFGenKbToolSetBuff[] readAllBuff( CFGenKbAuthorization Authorization );

	/**
	 *	Read the specific ToolSet buffer instance identified by the unique key IdIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argId	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return The buffer instance for the specified key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFLibNotSupportedException thrown by client-side implementations.
	 */
	CFGenKbToolSetBuff readBuffByIdIdx( CFGenKbAuthorization Authorization,
		short Id );

	/**
	 *	Read the specific ToolSet buffer instance identified by the unique key NameIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argName	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return The buffer instance for the specified key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFLibNotSupportedException thrown by client-side implementations.
	 */
	CFGenKbToolSetBuff readBuffByNameIdx( CFGenKbAuthorization Authorization,
		String Name );

	/**
	 *	Read an array of the specific ToolSet buffer instances identified by the duplicate key Tool0Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argToolId0	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return An array of derived buffer instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFLibNotSupportedException thrown by client-side implementations.
	 */
	CFGenKbToolSetBuff[] readBuffByTool0Idx( CFGenKbAuthorization Authorization,
		short ToolId0 );

	/**
	 *	Read an array of the specific ToolSet buffer instances identified by the duplicate key Tool1Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argToolId1	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return An array of derived buffer instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFLibNotSupportedException thrown by client-side implementations.
	 */
	CFGenKbToolSetBuff[] readBuffByTool1Idx( CFGenKbAuthorization Authorization,
		Short ToolId1 );

	/**
	 *	Read an array of the specific ToolSet buffer instances identified by the duplicate key Tool2Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argToolId2	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return An array of derived buffer instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFLibNotSupportedException thrown by client-side implementations.
	 */
	CFGenKbToolSetBuff[] readBuffByTool2Idx( CFGenKbAuthorization Authorization,
		Short ToolId2 );

	/**
	 *	Read an array of the specific ToolSet buffer instances identified by the duplicate key Tool3Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argToolId3	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return An array of derived buffer instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFLibNotSupportedException thrown by client-side implementations.
	 */
	CFGenKbToolSetBuff[] readBuffByTool3Idx( CFGenKbAuthorization Authorization,
		Short ToolId3 );

	/**
	 *	Read an array of the specific ToolSet buffer instances identified by the duplicate key Tool4Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argToolId4	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return An array of derived buffer instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFLibNotSupportedException thrown by client-side implementations.
	 */
	CFGenKbToolSetBuff[] readBuffByTool4Idx( CFGenKbAuthorization Authorization,
		Short ToolId4 );

	/**
	 *	Read an array of the specific ToolSet buffer instances identified by the duplicate key Tool5Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argToolId5	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return An array of derived buffer instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFLibNotSupportedException thrown by client-side implementations.
	 */
	CFGenKbToolSetBuff[] readBuffByTool5Idx( CFGenKbAuthorization Authorization,
		Short ToolId5 );

	/**
	 *	Read an array of the specific ToolSet buffer instances identified by the duplicate key Tool6Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argToolId6	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return An array of derived buffer instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFLibNotSupportedException thrown by client-side implementations.
	 */
	CFGenKbToolSetBuff[] readBuffByTool6Idx( CFGenKbAuthorization Authorization,
		Short ToolId6 );

	/**
	 *	Read an array of the specific ToolSet buffer instances identified by the duplicate key Tool7Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argToolId7	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return An array of derived buffer instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFLibNotSupportedException thrown by client-side implementations.
	 */
	CFGenKbToolSetBuff[] readBuffByTool7Idx( CFGenKbAuthorization Authorization,
		Short ToolId7 );

	/**
	 *	Release any prepared statements allocated by this instance.
	 *
	 *	@throws CFLibNotSupportedException thrown by client-side implementations.
	 */
	void releasePreparedStatements();
}fcgenkb;
