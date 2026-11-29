
// Description: Java 25 protlic DbIO interface for ToolSet.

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

package server.markhome.giai.v1_1.gikb.gikbprot;

import java.lang.reflect.*;
import java.net.*;
import java.rmi.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.giai.v1_1.gikb.gikbpub.*;
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;
import server.markhome.giai.v1_1.gikb.gikbprotobj.*;

/*
 *	GiKbProtToolSetTable protlic database interface for ToolSet has CodeVis Public, meaning that any user interface or referencing schema can access it.
 */
public interface IGiKbProtToolSetTable
extends IGiKbPubToolSetTable
{
	public static final String TABLE_NAME = "ToolSet";

	/**
	 *	Create the instance in the database, and update the specified record
	 *	with the assigned primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be created.
	 */
	public IGiKbProtToolSet protcreateToolSet( IGiKbPubAuthorization Authorization,
		IGiKbProtToolSet rec );

	/**
	 *	Create the instance in the database, and update the specified record
	 *	with the assigned primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be created.
	 */
	public IGiKbProtToolSet protcreateToolSet( IGiKbPubAuthorization Authorization,
		IGiKbPubToolSet rec );


	/**
	 *	Update the instance in the database, and update the specified record
	 *	with any calculated changes imposed by the associated stored procedure.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be updated
	 */
	public IGiKbProtToolSet protupdateToolSet( IGiKbPubAuthorization Authorization,
		IGiKbProtToolSet rec );

	/**
	 *	Update the instance in the database, and update the specified record
	 *	with any calculated changes imposed by the associated stored procedure.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be updated
	 */
	public IGiKbProtToolSet protupdateToolSet( IGiKbPubAuthorization Authorization,
		IGiKbPubToolSet rec );


	/**
	 *	Delete the instance from the database.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be deleted.
	 */
	public void protdeleteToolSet( IGiKbPubAuthorization Authorization,
		IGiKbProtToolSet rec );
	/**
	 *	Delete the ToolSet instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The primary key identifying the instance to be deleted.
	 */
	public void protdeleteToolSetByIdIdx( IGiKbPubAuthorization Authorization,
		Short argKey );
	/**
	 *	Delete the ToolSet instances identified by the key NameIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	Name	The ToolSet key attribute of the instance generating the id.
	 */
	public void protdeleteToolSetByNameIdx( IGiKbPubAuthorization Authorization,
		String argName );

	/**
	 *	Delete the ToolSet instances identified by the key NameIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteToolSetByNameIdx( IGiKbPubAuthorization Authorization,
		IGiKbProtToolSetByNameIdxKey argKey );
	/**
	 *	Delete the ToolSet instances identified by the key NameIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteToolSetByNameIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubToolSetByNameIdxKey argKey );
	/**
	 *	Delete the ToolSet instances identified by the key Tool0Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ToolId0	The ToolSet key attribute of the instance generating the id.
	 */
	public void protdeleteToolSetByTool0Idx( IGiKbPubAuthorization Authorization,
		short argToolId0 );

	/**
	 *	Delete the ToolSet instances identified by the key Tool0Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteToolSetByTool0Idx( IGiKbPubAuthorization Authorization,
		IGiKbProtToolSetByTool0IdxKey argKey );
	/**
	 *	Delete the ToolSet instances identified by the key Tool0Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteToolSetByTool0Idx( IGiKbPubAuthorization Authorization,
		IGiKbPubToolSetByTool0IdxKey argKey );
	/**
	 *	Delete the ToolSet instances identified by the key Tool1Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ToolId1	The ToolSet key attribute of the instance generating the id.
	 */
	public void protdeleteToolSetByTool1Idx( IGiKbPubAuthorization Authorization,
		Short argToolId1 );

	/**
	 *	Delete the ToolSet instances identified by the key Tool1Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteToolSetByTool1Idx( IGiKbPubAuthorization Authorization,
		IGiKbProtToolSetByTool1IdxKey argKey );
	/**
	 *	Delete the ToolSet instances identified by the key Tool1Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteToolSetByTool1Idx( IGiKbPubAuthorization Authorization,
		IGiKbPubToolSetByTool1IdxKey argKey );
	/**
	 *	Delete the ToolSet instances identified by the key Tool2Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ToolId2	The ToolSet key attribute of the instance generating the id.
	 */
	public void protdeleteToolSetByTool2Idx( IGiKbPubAuthorization Authorization,
		Short argToolId2 );

	/**
	 *	Delete the ToolSet instances identified by the key Tool2Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteToolSetByTool2Idx( IGiKbPubAuthorization Authorization,
		IGiKbProtToolSetByTool2IdxKey argKey );
	/**
	 *	Delete the ToolSet instances identified by the key Tool2Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteToolSetByTool2Idx( IGiKbPubAuthorization Authorization,
		IGiKbPubToolSetByTool2IdxKey argKey );
	/**
	 *	Delete the ToolSet instances identified by the key Tool3Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ToolId3	The ToolSet key attribute of the instance generating the id.
	 */
	public void protdeleteToolSetByTool3Idx( IGiKbPubAuthorization Authorization,
		Short argToolId3 );

	/**
	 *	Delete the ToolSet instances identified by the key Tool3Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteToolSetByTool3Idx( IGiKbPubAuthorization Authorization,
		IGiKbProtToolSetByTool3IdxKey argKey );
	/**
	 *	Delete the ToolSet instances identified by the key Tool3Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteToolSetByTool3Idx( IGiKbPubAuthorization Authorization,
		IGiKbPubToolSetByTool3IdxKey argKey );
	/**
	 *	Delete the ToolSet instances identified by the key Tool4Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ToolId4	The ToolSet key attribute of the instance generating the id.
	 */
	public void protdeleteToolSetByTool4Idx( IGiKbPubAuthorization Authorization,
		Short argToolId4 );

	/**
	 *	Delete the ToolSet instances identified by the key Tool4Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteToolSetByTool4Idx( IGiKbPubAuthorization Authorization,
		IGiKbProtToolSetByTool4IdxKey argKey );
	/**
	 *	Delete the ToolSet instances identified by the key Tool4Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteToolSetByTool4Idx( IGiKbPubAuthorization Authorization,
		IGiKbPubToolSetByTool4IdxKey argKey );
	/**
	 *	Delete the ToolSet instances identified by the key Tool5Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ToolId5	The ToolSet key attribute of the instance generating the id.
	 */
	public void protdeleteToolSetByTool5Idx( IGiKbPubAuthorization Authorization,
		Short argToolId5 );

	/**
	 *	Delete the ToolSet instances identified by the key Tool5Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteToolSetByTool5Idx( IGiKbPubAuthorization Authorization,
		IGiKbProtToolSetByTool5IdxKey argKey );
	/**
	 *	Delete the ToolSet instances identified by the key Tool5Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteToolSetByTool5Idx( IGiKbPubAuthorization Authorization,
		IGiKbPubToolSetByTool5IdxKey argKey );
	/**
	 *	Delete the ToolSet instances identified by the key Tool6Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ToolId6	The ToolSet key attribute of the instance generating the id.
	 */
	public void protdeleteToolSetByTool6Idx( IGiKbPubAuthorization Authorization,
		Short argToolId6 );

	/**
	 *	Delete the ToolSet instances identified by the key Tool6Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteToolSetByTool6Idx( IGiKbPubAuthorization Authorization,
		IGiKbProtToolSetByTool6IdxKey argKey );
	/**
	 *	Delete the ToolSet instances identified by the key Tool6Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteToolSetByTool6Idx( IGiKbPubAuthorization Authorization,
		IGiKbPubToolSetByTool6IdxKey argKey );
	/**
	 *	Delete the ToolSet instances identified by the key Tool7Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ToolId7	The ToolSet key attribute of the instance generating the id.
	 */
	public void protdeleteToolSetByTool7Idx( IGiKbPubAuthorization Authorization,
		Short argToolId7 );

	/**
	 *	Delete the ToolSet instances identified by the key Tool7Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteToolSetByTool7Idx( IGiKbPubAuthorization Authorization,
		IGiKbProtToolSetByTool7IdxKey argKey );
	/**
	 *	Delete the ToolSet instances identified by the key Tool7Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteToolSetByTool7Idx( IGiKbPubAuthorization Authorization,
		IGiKbPubToolSetByTool7IdxKey argKey );

	/**
	 *	Delete the instance from the database.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be deleted.
	 */
	public void protdeleteToolSet( IGiKbPubAuthorization Authorization,
		IGiKbPubToolSet rec );


	/**
	 *	Read the derived ToolSet record instance by protected primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the ToolSet instance to be read.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbProtToolSet protreadDerived( IGiKbPubAuthorization Authorization,
		Short PKey );

	/**
	 *	Lock the derived ToolSet record instance by protected primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the ToolSet instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbProtToolSet protlockDerived( IGiKbPubAuthorization Authorization,
		Short PKey );

	/**
	 *	Read all ToolSet instances.
	 *
	 *	@param	Authorization	The session authorization information.	
	 *
	 *	@return An array of derived record instances, potentially with 0 elements in the set.
	 */
	public IGiKbProtToolSet[] protreadProtAllDerived( IGiKbPubAuthorization Authorization );

	/**
	 *	Read the derived ToolSet record instance identified by the unique key IdIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	Id	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbProtToolSet protreadDerivedByIdIdx( IGiKbPubAuthorization Authorization,
		short Id );

	/**
	 *	Read the derived ToolSet record instance identified by the unique key NameIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	Name	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbProtToolSet protreadDerivedByNameIdx( IGiKbPubAuthorization Authorization,
		String Name );

	/**
	 *	Read an array of the derived ToolSet record instances identified by the duplicate key Tool0Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ToolId0	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbProtToolSet[] protreadDerivedByTool0Idx( IGiKbPubAuthorization Authorization,
		short ToolId0 );

	/**
	 *	Read an array of the derived ToolSet record instances identified by the duplicate key Tool1Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ToolId1	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbProtToolSet[] protreadDerivedByTool1Idx( IGiKbPubAuthorization Authorization,
		Short ToolId1 );

	/**
	 *	Read an array of the derived ToolSet record instances identified by the duplicate key Tool2Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ToolId2	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbProtToolSet[] protreadDerivedByTool2Idx( IGiKbPubAuthorization Authorization,
		Short ToolId2 );

	/**
	 *	Read an array of the derived ToolSet record instances identified by the duplicate key Tool3Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ToolId3	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbProtToolSet[] protreadDerivedByTool3Idx( IGiKbPubAuthorization Authorization,
		Short ToolId3 );

	/**
	 *	Read an array of the derived ToolSet record instances identified by the duplicate key Tool4Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ToolId4	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbProtToolSet[] protreadDerivedByTool4Idx( IGiKbPubAuthorization Authorization,
		Short ToolId4 );

	/**
	 *	Read an array of the derived ToolSet record instances identified by the duplicate key Tool5Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ToolId5	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbProtToolSet[] protreadDerivedByTool5Idx( IGiKbPubAuthorization Authorization,
		Short ToolId5 );

	/**
	 *	Read an array of the derived ToolSet record instances identified by the duplicate key Tool6Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ToolId6	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbProtToolSet[] protreadDerivedByTool6Idx( IGiKbPubAuthorization Authorization,
		Short ToolId6 );

	/**
	 *	Read an array of the derived ToolSet record instances identified by the duplicate key Tool7Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ToolId7	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbProtToolSet[] protreadDerivedByTool7Idx( IGiKbPubAuthorization Authorization,
		Short ToolId7 );

	/**
	 *	Read the specific ToolSet record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the ToolSet instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtToolSet protreadRec( IGiKbPubAuthorization Authorization,
		Short PKey );

	/**
	 *	Lock the specific ToolSet record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the ToolSet instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtToolSet protlockRec( IGiKbPubAuthorization Authorization,
		Short PKey );

	/**
	 *	Read all the specific ToolSet record instances.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@return All the specific ToolSet instances in the database accessible for the Authorization.
	 */
	public IGiKbProtToolSet[] protreadAllRec( IGiKbPubAuthorization Authorization );

	/**
	 *	Read the specific ToolSet record instance identified by the unique key IdIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	Id	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtToolSet protreadRecByIdIdx( IGiKbPubAuthorization Authorization,
		short Id );

	/**
	 *	Read the specific ToolSet record instance identified by the unique key NameIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	Name	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtToolSet protreadRecByNameIdx( IGiKbPubAuthorization Authorization,
		String Name );

	/**
	 *	Read an array of the specific ToolSet record instances identified by the duplicate key Tool0Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ToolId0	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtToolSet[] protreadRecByTool0Idx( IGiKbPubAuthorization Authorization,
		short ToolId0 );

	/**
	 *	Read an array of the specific ToolSet record instances identified by the duplicate key Tool1Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ToolId1	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtToolSet[] protreadRecByTool1Idx( IGiKbPubAuthorization Authorization,
		Short ToolId1 );

	/**
	 *	Read an array of the specific ToolSet record instances identified by the duplicate key Tool2Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ToolId2	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtToolSet[] protreadRecByTool2Idx( IGiKbPubAuthorization Authorization,
		Short ToolId2 );

	/**
	 *	Read an array of the specific ToolSet record instances identified by the duplicate key Tool3Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ToolId3	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtToolSet[] protreadRecByTool3Idx( IGiKbPubAuthorization Authorization,
		Short ToolId3 );

	/**
	 *	Read an array of the specific ToolSet record instances identified by the duplicate key Tool4Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ToolId4	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtToolSet[] protreadRecByTool4Idx( IGiKbPubAuthorization Authorization,
		Short ToolId4 );

	/**
	 *	Read an array of the specific ToolSet record instances identified by the duplicate key Tool5Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ToolId5	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtToolSet[] protreadRecByTool5Idx( IGiKbPubAuthorization Authorization,
		Short ToolId5 );

	/**
	 *	Read an array of the specific ToolSet record instances identified by the duplicate key Tool6Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ToolId6	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtToolSet[] protreadRecByTool6Idx( IGiKbPubAuthorization Authorization,
		Short ToolId6 );

	/**
	 *	Read an array of the specific ToolSet record instances identified by the duplicate key Tool7Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ToolId7	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtToolSet[] protreadRecByTool7Idx( IGiKbPubAuthorization Authorization,
		Short ToolId7 );
}
