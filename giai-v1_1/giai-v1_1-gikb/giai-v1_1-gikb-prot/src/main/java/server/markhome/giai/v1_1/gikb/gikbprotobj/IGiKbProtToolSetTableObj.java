// Description: Java 25 Protected Table Object interface for GiKbProt.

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

public interface IGiKbProtToolSetTableObj
{
	public IGiKbProtSchemaObj getSchema();
	public void setSchema( IGiKbProtSchemaObj value );

	public void minimizeMemory();

	public String getTableName();
	public String getTableDbName();

	/**
	 *	Get class code always returns the runtime class code for the objects, which is not stable until the application is done initializing and registering its objects.
	 *
	 *	@return runtime classcode
	 */ 
	public int getClassCode();

	/**
	 *	Get the backing store schema's class code, which is hard-coded into the object hierarchy.
	 *
	 *	@return The hardcoded backing store class code for this object, which is only valid in that schema.
	 */
	// public static int getBackingClassCode();

	Class getObjQualifyingClass();

	/**
	 *	Instantiate a new ToolSet instance.
	 *
	 *	@return	A new instance.
	 */
	IGiKbProtToolSetObj newInstance();

	/**
	 *	Instantiate a new ToolSet edition of the specified ToolSet instance.
	 *
	 *	@return	A new edition.
	 */
	IGiKbProtToolSetEditObj newEditInstance( IGiKbProtToolSetObj orig );

	/**
	 *	Construct an appropriate subclass instance based on the specified class code.
	 *
	 *	@param	backingClassCode	The backing store class code used to identify the proposed instance class.
	 *
	 *	@return	IGiKbProtToolSetEditObj instance, which may be a subclass of a ToolSet instance.
	 */
	IGiKbProtToolSetObj constructByClassCode( int backingClassCode );

	/**
	 *	Internal use only.
	 */
	IGiKbProtToolSetObj realiseToolSet( IGiKbProtToolSetObj Obj );

	/**
	 *	Internal use only.
	 */
	IGiKbProtToolSetObj createToolSet( IGiKbProtToolSetObj Obj );

	/**
	 *	Read a ToolSet-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The ToolSet-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbProtToolSetObj readToolSet( Short pkey );

	/**
	 *	Read a ToolSet-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The ToolSet-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbProtToolSetObj readToolSet( Short pkey,
		boolean forceRead );

	IGiKbProtToolSetObj readCachedToolSet( Short pkey );

	public void reallyDeepDisposeToolSet( IGiKbProtToolSetObj obj );

	void deepDisposeToolSet( Short pkey );

	/**
	 *	Internal use only.
	 */
	IGiKbProtToolSetObj lockToolSet( Short pkey );

	/**
	 *	Return a sorted list of all the ToolSet-derived instances in the database.
	 *
	 *	@return	List of IGiKbProtToolSetObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbProtToolSetObj> readAllToolSet();

	/**
	 *	Return a sorted map of all the ToolSet-derived instances in the database.
	 *
	 *	@return	List of IGiKbProtToolSetObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbProtToolSetObj> readAllToolSet( boolean forceRead );

	List<IGiKbProtToolSetObj> readCachedAllToolSet();

	/**
	 *	Get the IGiKbProtToolSetObj instance for the primary key attributes.
	 *
	 *	@param	Id	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return	IGiKbProtToolSetObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbProtToolSetObj readToolSetByIdIdx( short Id );

	/**
	 *	Get the IGiKbProtToolSetObj instance for the primary key attributes.
	 *
	 *	@param	Id	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return	IGiKbProtToolSetObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbProtToolSetObj readToolSetByIdIdx( short Id,
		boolean forceRead );

	/**
	 *	Get the IGiKbProtToolSetObj instance for the unique NameIdx key.
	 *
	 *	@param	Name	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return	IGiKbProtToolSetObj cached instance for the unique NameIdx key, or
	 *		null if no such instance exists.
	 */
	IGiKbProtToolSetObj readToolSetByNameIdx(String Name );

	/**
	 *	Get the IGiKbProtToolSetObj instance for the unique NameIdx key.
	 *
	 *	@param	Name	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return	IGiKbProtToolSetObj refreshed instance for the unique NameIdx key, or
	 *		null if no such instance exists.
	 */
	IGiKbProtToolSetObj readToolSetByNameIdx(String Name,
		boolean forceRead );

	/**
	 *	Get the map of List<IGiKbProtToolSetObj> instances sorted by their primary keys for the duplicate Tool0Idx key.
	 *
	 *	@param	ToolId0	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtToolSetObj> cached instances sorted by their primary keys for the duplicate Tool0Idx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtToolSetObj> readToolSetByTool0Idx( short ToolId0 );

	/**
	 *	Get the map of List<IGiKbProtToolSetObj> instances sorted by their primary keys for the duplicate Tool0Idx key.
	 *
	 *	@param	ToolId0	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtToolSetObj> cached instances sorted by their primary keys for the duplicate Tool0Idx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtToolSetObj> readToolSetByTool0Idx( short ToolId0,
		boolean forceRead );

	/**
	 *	Get the map of List<IGiKbProtToolSetObj> instances sorted by their primary keys for the duplicate Tool1Idx key.
	 *
	 *	@param	ToolId1	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtToolSetObj> cached instances sorted by their primary keys for the duplicate Tool1Idx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtToolSetObj> readToolSetByTool1Idx( Short ToolId1 );

	/**
	 *	Get the map of List<IGiKbProtToolSetObj> instances sorted by their primary keys for the duplicate Tool1Idx key.
	 *
	 *	@param	ToolId1	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtToolSetObj> cached instances sorted by their primary keys for the duplicate Tool1Idx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtToolSetObj> readToolSetByTool1Idx( Short ToolId1,
		boolean forceRead );

	/**
	 *	Get the map of List<IGiKbProtToolSetObj> instances sorted by their primary keys for the duplicate Tool2Idx key.
	 *
	 *	@param	ToolId2	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtToolSetObj> cached instances sorted by their primary keys for the duplicate Tool2Idx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtToolSetObj> readToolSetByTool2Idx( Short ToolId2 );

	/**
	 *	Get the map of List<IGiKbProtToolSetObj> instances sorted by their primary keys for the duplicate Tool2Idx key.
	 *
	 *	@param	ToolId2	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtToolSetObj> cached instances sorted by their primary keys for the duplicate Tool2Idx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtToolSetObj> readToolSetByTool2Idx( Short ToolId2,
		boolean forceRead );

	/**
	 *	Get the map of List<IGiKbProtToolSetObj> instances sorted by their primary keys for the duplicate Tool3Idx key.
	 *
	 *	@param	ToolId3	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtToolSetObj> cached instances sorted by their primary keys for the duplicate Tool3Idx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtToolSetObj> readToolSetByTool3Idx( Short ToolId3 );

	/**
	 *	Get the map of List<IGiKbProtToolSetObj> instances sorted by their primary keys for the duplicate Tool3Idx key.
	 *
	 *	@param	ToolId3	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtToolSetObj> cached instances sorted by their primary keys for the duplicate Tool3Idx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtToolSetObj> readToolSetByTool3Idx( Short ToolId3,
		boolean forceRead );

	/**
	 *	Get the map of List<IGiKbProtToolSetObj> instances sorted by their primary keys for the duplicate Tool4Idx key.
	 *
	 *	@param	ToolId4	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtToolSetObj> cached instances sorted by their primary keys for the duplicate Tool4Idx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtToolSetObj> readToolSetByTool4Idx( Short ToolId4 );

	/**
	 *	Get the map of List<IGiKbProtToolSetObj> instances sorted by their primary keys for the duplicate Tool4Idx key.
	 *
	 *	@param	ToolId4	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtToolSetObj> cached instances sorted by their primary keys for the duplicate Tool4Idx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtToolSetObj> readToolSetByTool4Idx( Short ToolId4,
		boolean forceRead );

	/**
	 *	Get the map of List<IGiKbProtToolSetObj> instances sorted by their primary keys for the duplicate Tool5Idx key.
	 *
	 *	@param	ToolId5	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtToolSetObj> cached instances sorted by their primary keys for the duplicate Tool5Idx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtToolSetObj> readToolSetByTool5Idx( Short ToolId5 );

	/**
	 *	Get the map of List<IGiKbProtToolSetObj> instances sorted by their primary keys for the duplicate Tool5Idx key.
	 *
	 *	@param	ToolId5	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtToolSetObj> cached instances sorted by their primary keys for the duplicate Tool5Idx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtToolSetObj> readToolSetByTool5Idx( Short ToolId5,
		boolean forceRead );

	/**
	 *	Get the map of List<IGiKbProtToolSetObj> instances sorted by their primary keys for the duplicate Tool6Idx key.
	 *
	 *	@param	ToolId6	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtToolSetObj> cached instances sorted by their primary keys for the duplicate Tool6Idx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtToolSetObj> readToolSetByTool6Idx( Short ToolId6 );

	/**
	 *	Get the map of List<IGiKbProtToolSetObj> instances sorted by their primary keys for the duplicate Tool6Idx key.
	 *
	 *	@param	ToolId6	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtToolSetObj> cached instances sorted by their primary keys for the duplicate Tool6Idx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtToolSetObj> readToolSetByTool6Idx( Short ToolId6,
		boolean forceRead );

	/**
	 *	Get the map of List<IGiKbProtToolSetObj> instances sorted by their primary keys for the duplicate Tool7Idx key.
	 *
	 *	@param	ToolId7	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtToolSetObj> cached instances sorted by their primary keys for the duplicate Tool7Idx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtToolSetObj> readToolSetByTool7Idx( Short ToolId7 );

	/**
	 *	Get the map of List<IGiKbProtToolSetObj> instances sorted by their primary keys for the duplicate Tool7Idx key.
	 *
	 *	@param	ToolId7	The ToolSet key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtToolSetObj> cached instances sorted by their primary keys for the duplicate Tool7Idx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtToolSetObj> readToolSetByTool7Idx( Short ToolId7,
		boolean forceRead );

	IGiKbProtToolSetObj readCachedToolSetByIdIdx( short Id );

	IGiKbProtToolSetObj readCachedToolSetByNameIdx( String Name );

	List<List<IGiKbProtToolSetObj>> readCachedToolSetByTool0Idx( short ToolId0 );

	List<List<IGiKbProtToolSetObj>> readCachedToolSetByTool1Idx( Short ToolId1 );

	List<List<IGiKbProtToolSetObj>> readCachedToolSetByTool2Idx( Short ToolId2 );

	List<List<IGiKbProtToolSetObj>> readCachedToolSetByTool3Idx( Short ToolId3 );

	List<List<IGiKbProtToolSetObj>> readCachedToolSetByTool4Idx( Short ToolId4 );

	List<List<IGiKbProtToolSetObj>> readCachedToolSetByTool5Idx( Short ToolId5 );

	List<List<IGiKbProtToolSetObj>> readCachedToolSetByTool6Idx( Short ToolId6 );

	List<List<IGiKbProtToolSetObj>> readCachedToolSetByTool7Idx( Short ToolId7 );

	void deepDisposeToolSetByIdIdx( short Id );

	void deepDisposeToolSetByNameIdx( String Name );

	void deepDisposeToolSetByTool0Idx( short ToolId0 );

	void deepDisposeToolSetByTool1Idx( Short ToolId1 );

	void deepDisposeToolSetByTool2Idx( Short ToolId2 );

	void deepDisposeToolSetByTool3Idx( Short ToolId3 );

	void deepDisposeToolSetByTool4Idx( Short ToolId4 );

	void deepDisposeToolSetByTool5Idx( Short ToolId5 );

	void deepDisposeToolSetByTool6Idx( Short ToolId6 );

	void deepDisposeToolSetByTool7Idx( Short ToolId7 );

	/**
	 *	Internal use only.
	 */
	IGiKbProtToolSetObj updateToolSet( IGiKbProtToolSetObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteToolSet( IGiKbProtToolSetObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	Id	The ToolSet key attribute of the instance generating the id.
	 */
	void deleteToolSetByIdIdx( short Id );

	/**
	 *	Internal use only.
	 *
	 *	@param	Name	The ToolSet key attribute of the instance generating the id.
	 */
	void deleteToolSetByNameIdx(String Name );

	/**
	 *	Internal use only.
	 *
	 *	@param	ToolId0	The ToolSet key attribute of the instance generating the id.
	 */
	void deleteToolSetByTool0Idx( short ToolId0 );

	/**
	 *	Internal use only.
	 *
	 *	@param	ToolId1	The ToolSet key attribute of the instance generating the id.
	 */
	void deleteToolSetByTool1Idx( Short ToolId1 );

	/**
	 *	Internal use only.
	 *
	 *	@param	ToolId2	The ToolSet key attribute of the instance generating the id.
	 */
	void deleteToolSetByTool2Idx( Short ToolId2 );

	/**
	 *	Internal use only.
	 *
	 *	@param	ToolId3	The ToolSet key attribute of the instance generating the id.
	 */
	void deleteToolSetByTool3Idx( Short ToolId3 );

	/**
	 *	Internal use only.
	 *
	 *	@param	ToolId4	The ToolSet key attribute of the instance generating the id.
	 */
	void deleteToolSetByTool4Idx( Short ToolId4 );

	/**
	 *	Internal use only.
	 *
	 *	@param	ToolId5	The ToolSet key attribute of the instance generating the id.
	 */
	void deleteToolSetByTool5Idx( Short ToolId5 );

	/**
	 *	Internal use only.
	 *
	 *	@param	ToolId6	The ToolSet key attribute of the instance generating the id.
	 */
	void deleteToolSetByTool6Idx( Short ToolId6 );

	/**
	 *	Internal use only.
	 *
	 *	@param	ToolId7	The ToolSet key attribute of the instance generating the id.
	 */
	void deleteToolSetByTool7Idx( Short ToolId7 );
}
