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

public interface IGiKbProtSecFormTableObj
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
	 *	Instantiate a new SecForm instance.
	 *
	 *	@return	A new instance.
	 */
	IGiKbProtSecFormObj newInstance();

	/**
	 *	Instantiate a new SecForm edition of the specified SecForm instance.
	 *
	 *	@return	A new edition.
	 */
	IGiKbProtSecFormEditObj newEditInstance( IGiKbProtSecFormObj orig );

	/**
	 *	Construct an appropriate subclass instance based on the specified class code.
	 *
	 *	@param	backingClassCode	The backing store class code used to identify the proposed instance class.
	 *
	 *	@return	IGiKbProtSecFormEditObj instance, which may be a subclass of a SecForm instance.
	 */
	IGiKbProtSecFormObj constructByClassCode( int backingClassCode );

	/**
	 *	Internal use only.
	 */
	IGiKbProtSecFormObj realiseSecForm( IGiKbProtSecFormObj Obj );

	/**
	 *	Internal use only.
	 */
	IGiKbProtSecFormObj createSecForm( IGiKbProtSecFormObj Obj );

	/**
	 *	Read a SecForm-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The SecForm-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbProtSecFormObj readSecForm( IGiKbProtSecFormPKey pkey );

	/**
	 *	Read a SecForm-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The SecForm-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbProtSecFormObj readSecForm( IGiKbProtSecFormPKey pkey,
		boolean forceRead );

	/**
	 *	Read a SecForm-derived instance by it's primary key.
	 *
	 *	@return	The SecForm-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbProtSecFormObj readSecForm( long ClusterId,
		int SecFormId );

	/**
	 *	Read a SecForm-derived instance by it's primary key.
	 *
	 *	@return	The SecForm-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbProtSecFormObj readSecForm( long ClusterId,
		int SecFormId,
		boolean forceRead );

	IGiKbProtSecFormObj readCachedSecForm( IGiKbProtSecFormPKey pkey );

	public void reallyDeepDisposeSecForm( IGiKbProtSecFormObj obj );

	void deepDisposeSecForm( IGiKbProtSecFormPKey pkey );

	/**
	 *	Internal use only.
	 */
	IGiKbProtSecFormObj lockSecForm( IGiKbProtSecFormPKey pkey );

	/**
	 *	Return a sorted list of all the SecForm-derived instances in the database.
	 *
	 *	@return	List of IGiKbProtSecFormObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbProtSecFormObj> readAllSecForm();

	/**
	 *	Return a sorted map of all the SecForm-derived instances in the database.
	 *
	 *	@return	List of IGiKbProtSecFormObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbProtSecFormObj> readAllSecForm( boolean forceRead );

	List<IGiKbProtSecFormObj> readCachedAllSecForm();

	/**
	 *	Get the IGiKbProtSecFormObj instance for the primary key attributes.
	 *
	 *	@param	ClusterId	The SecForm key attribute of the instance generating the id.
	 *
	 *	@param	SecFormId	The SecForm key attribute of the instance generating the id.
	 *
	 *	@return	IGiKbProtSecFormObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbProtSecFormObj readSecFormByIdIdx( long ClusterId,
		int SecFormId );

	/**
	 *	Get the IGiKbProtSecFormObj instance for the primary key attributes.
	 *
	 *	@param	ClusterId	The SecForm key attribute of the instance generating the id.
	 *
	 *	@param	SecFormId	The SecForm key attribute of the instance generating the id.
	 *
	 *	@return	IGiKbProtSecFormObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbProtSecFormObj readSecFormByIdIdx( long ClusterId,
		int SecFormId,
		boolean forceRead );

	/**
	 *	Get the map of List<IGiKbProtSecFormObj> instances sorted by their primary keys for the duplicate ClusterIdx key.
	 *
	 *	@param	ClusterId	The SecForm key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtSecFormObj> cached instances sorted by their primary keys for the duplicate ClusterIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtSecFormObj> readSecFormByClusterIdx( long ClusterId );

	/**
	 *	Get the map of List<IGiKbProtSecFormObj> instances sorted by their primary keys for the duplicate ClusterIdx key.
	 *
	 *	@param	ClusterId	The SecForm key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtSecFormObj> cached instances sorted by their primary keys for the duplicate ClusterIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtSecFormObj> readSecFormByClusterIdx( long ClusterId,
		boolean forceRead );

	/**
	 *	Get the map of List<IGiKbProtSecFormObj> instances sorted by their primary keys for the duplicate SecAppIdx key.
	 *
	 *	@param	ClusterId	The SecForm key attribute of the instance generating the id.
	 *
	 *	@param	SecAppId	The SecForm key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtSecFormObj> cached instances sorted by their primary keys for the duplicate SecAppIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtSecFormObj> readSecFormBySecAppIdx( long ClusterId,
		int SecAppId );

	/**
	 *	Get the map of List<IGiKbProtSecFormObj> instances sorted by their primary keys for the duplicate SecAppIdx key.
	 *
	 *	@param	ClusterId	The SecForm key attribute of the instance generating the id.
	 *
	 *	@param	SecAppId	The SecForm key attribute of the instance generating the id.
	 *
	 *	@return	List of List<IGiKbProtSecFormObj> cached instances sorted by their primary keys for the duplicate SecAppIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbProtSecFormObj> readSecFormBySecAppIdx( long ClusterId,
		int SecAppId,
		boolean forceRead );

	/**
	 *	Get the IGiKbProtSecFormObj instance for the unique UJEEServletIdx key.
	 *
	 *	@param	ClusterId	The SecForm key attribute of the instance generating the id.
	 *
	 *	@param	SecAppId	The SecForm key attribute of the instance generating the id.
	 *
	 *	@param	JEEServletMapName	The SecForm key attribute of the instance generating the id.
	 *
	 *	@return	IGiKbProtSecFormObj cached instance for the unique UJEEServletIdx key, or
	 *		null if no such instance exists.
	 */
	IGiKbProtSecFormObj readSecFormByUJEEServletIdx(long ClusterId,
		int SecAppId,
		String JEEServletMapName );

	/**
	 *	Get the IGiKbProtSecFormObj instance for the unique UJEEServletIdx key.
	 *
	 *	@param	ClusterId	The SecForm key attribute of the instance generating the id.
	 *
	 *	@param	SecAppId	The SecForm key attribute of the instance generating the id.
	 *
	 *	@param	JEEServletMapName	The SecForm key attribute of the instance generating the id.
	 *
	 *	@return	IGiKbProtSecFormObj refreshed instance for the unique UJEEServletIdx key, or
	 *		null if no such instance exists.
	 */
	IGiKbProtSecFormObj readSecFormByUJEEServletIdx(long ClusterId,
		int SecAppId,
		String JEEServletMapName,
		boolean forceRead );

	IGiKbProtSecFormObj readCachedSecFormByIdIdx( long ClusterId,
		int SecFormId );

	List<List<IGiKbProtSecFormObj>> readCachedSecFormByClusterIdx( long ClusterId );

	List<List<IGiKbProtSecFormObj>> readCachedSecFormBySecAppIdx( long ClusterId,
		int SecAppId );

	IGiKbProtSecFormObj readCachedSecFormByUJEEServletIdx( long ClusterId,
		int SecAppId,
		String JEEServletMapName );

	void deepDisposeSecFormByIdIdx( long ClusterId,
		int SecFormId );

	void deepDisposeSecFormByClusterIdx( long ClusterId );

	void deepDisposeSecFormBySecAppIdx( long ClusterId,
		int SecAppId );

	void deepDisposeSecFormByUJEEServletIdx( long ClusterId,
		int SecAppId,
		String JEEServletMapName );

	/**
	 *	Internal use only.
	 */
	IGiKbProtSecFormObj updateSecForm( IGiKbProtSecFormObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteSecForm( IGiKbProtSecFormObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	ClusterId	The SecForm key attribute of the instance generating the id.
	 *
	 *	@param	SecFormId	The SecForm key attribute of the instance generating the id.
	 */
	void deleteSecFormByIdIdx( long ClusterId,
		int SecFormId );

	/**
	 *	Internal use only.
	 *
	 *	@param	ClusterId	The SecForm key attribute of the instance generating the id.
	 */
	void deleteSecFormByClusterIdx( long ClusterId );

	/**
	 *	Internal use only.
	 *
	 *	@param	ClusterId	The SecForm key attribute of the instance generating the id.
	 *
	 *	@param	SecAppId	The SecForm key attribute of the instance generating the id.
	 */
	void deleteSecFormBySecAppIdx( long ClusterId,
		int SecAppId );

	/**
	 *	Internal use only.
	 *
	 *	@param	ClusterId	The SecForm key attribute of the instance generating the id.
	 *
	 *	@param	SecAppId	The SecForm key attribute of the instance generating the id.
	 *
	 *	@param	JEEServletMapName	The SecForm key attribute of the instance generating the id.
	 */
	void deleteSecFormByUJEEServletIdx(long ClusterId,
		int SecAppId,
		String JEEServletMapName );
}
