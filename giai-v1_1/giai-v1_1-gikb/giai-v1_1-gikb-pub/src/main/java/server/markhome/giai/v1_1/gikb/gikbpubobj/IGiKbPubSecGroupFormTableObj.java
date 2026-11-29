// Description: Java 25 Public Table Object interface for GiKbPub.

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
import server.markhome.giai.v1_1.gikb.gikbpub.*;

public interface IGiKbPubSecGroupFormTableObj
{
	public IGiKbPubSchemaObj getSchema();
	public void setSchema( IGiKbPubSchemaObj value );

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
	 *	Instantiate a new SecGroupForm instance.
	 *
	 *	@return	A new instance.
	 */
	IGiKbPubSecGroupFormObj newInstance();

	/**
	 *	Instantiate a new SecGroupForm edition of the specified SecGroupForm instance.
	 *
	 *	@return	A new edition.
	 */
	IGiKbPubSecGroupFormEditObj newEditInstance( IGiKbPubSecGroupFormObj orig );

	/**
	 *	Construct an appropriate subclass instance based on the specified class code.
	 *
	 *	@param	backingClassCode	The backing store class code used to identify the proposed instance class.
	 *
	 *	@return	IGiKbPubSecGroupFormObj instance, which may be a subclass of a SecGroupForm instance.
	 */
	IGiKbPubSecGroupFormObj constructByClassCode( int backingClassCode );

	/**
	 *	Internal use only.
	 */
	IGiKbPubSecGroupFormObj realiseSecGroupForm( IGiKbPubSecGroupFormObj Obj );

	/**
	 *	Internal use only.
	 */
	IGiKbPubSecGroupFormObj createSecGroupForm( IGiKbPubSecGroupFormObj Obj );

	/**
	 *	Read a SecGroupForm-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The SecGroupForm-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbPubSecGroupFormObj readSecGroupForm( IGiKbPubSecGroupFormPKey pkey );

	/**
	 *	Read a SecGroupForm-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The SecGroupForm-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbPubSecGroupFormObj readSecGroupForm( IGiKbPubSecGroupFormPKey pkey,
		boolean forceRead );

	/**
	 *	Read a SecGroupForm-derived instance by it's primary key.
	 *
	 *	@return	The SecGroupForm-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbPubSecGroupFormObj readSecGroupForm( long ClusterId,
		long SecGroupFormId );

	/**
	 *	Read a SecGroupForm-derived instance by it's primary key.
	 *
	 *	@return	The SecGroupForm-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbPubSecGroupFormObj readSecGroupForm( long ClusterId,
		long SecGroupFormId,
		boolean forceRead );

	IGiKbPubSecGroupFormObj readCachedSecGroupForm( IGiKbPubSecGroupFormPKey pkey );

	public void reallyDeepDisposeSecGroupForm( IGiKbPubSecGroupFormObj obj );

	void deepDisposeSecGroupForm( IGiKbPubSecGroupFormPKey pkey );

	/**
	 *	Internal use only.
	 */
	IGiKbPubSecGroupFormObj lockSecGroupForm( IGiKbPubSecGroupFormPKey pkey );

	/**
	 *	Return a sorted list of all the SecGroupForm-derived instances in the database.
	 *
	 *	@return	List of IGiKbPubSecGroupFormObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbPubSecGroupFormObj> readAllSecGroupForm();

	/**
	 *	Return a sorted map of all the SecGroupForm-derived instances in the database.
	 *
	 *	@return	List of IGiKbPubSecGroupFormObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbPubSecGroupFormObj> readAllSecGroupForm( boolean forceRead );

	List<IGiKbPubSecGroupFormObj> readCachedAllSecGroupForm();

	/**
	 *	Get the GiKbPubSecGroupFormObj instance for the primary key attributes.
	 *
	 *	@param	ClusterId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@param	SecGroupFormId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@return	GiKbPubSecGroupFormObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbPubSecGroupFormObj readSecGroupFormByIdIdx( long ClusterId,
		long SecGroupFormId );

	/**
	 *	Get the GiKbPubSecGroupFormObj instance for the primary key attributes.
	 *
	 *	@param	ClusterId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@param	SecGroupFormId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@return	GiKbPubSecGroupFormObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbPubSecGroupFormObj readSecGroupFormByIdIdx( long ClusterId,
		long SecGroupFormId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbPubSecGroupFormObj instances sorted by their primary keys for the duplicate ClusterIdx key.
	 *
	 *	@param	ClusterId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubSecGroupFormObj cached instances sorted by their primary keys for the duplicate ClusterIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubSecGroupFormObj> readSecGroupFormByClusterIdx( long ClusterId );

	/**
	 *	Get the map of GiKbPubSecGroupFormObj instances sorted by their primary keys for the duplicate ClusterIdx key.
	 *
	 *	@param	ClusterId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubSecGroupFormObj cached instances sorted by their primary keys for the duplicate ClusterIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubSecGroupFormObj> readSecGroupFormByClusterIdx( long ClusterId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbPubSecGroupFormObj instances sorted by their primary keys for the duplicate GroupIdx key.
	 *
	 *	@param	ClusterId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@param	SecGroupId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubSecGroupFormObj cached instances sorted by their primary keys for the duplicate GroupIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubSecGroupFormObj> readSecGroupFormByGroupIdx( long ClusterId,
		int SecGroupId );

	/**
	 *	Get the map of GiKbPubSecGroupFormObj instances sorted by their primary keys for the duplicate GroupIdx key.
	 *
	 *	@param	ClusterId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@param	SecGroupId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubSecGroupFormObj cached instances sorted by their primary keys for the duplicate GroupIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubSecGroupFormObj> readSecGroupFormByGroupIdx( long ClusterId,
		int SecGroupId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbPubSecGroupFormObj instances sorted by their primary keys for the duplicate AppIdx key.
	 *
	 *	@param	ClusterId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@param	SecAppId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubSecGroupFormObj cached instances sorted by their primary keys for the duplicate AppIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubSecGroupFormObj> readSecGroupFormByAppIdx( long ClusterId,
		int SecAppId );

	/**
	 *	Get the map of GiKbPubSecGroupFormObj instances sorted by their primary keys for the duplicate AppIdx key.
	 *
	 *	@param	ClusterId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@param	SecAppId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubSecGroupFormObj cached instances sorted by their primary keys for the duplicate AppIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubSecGroupFormObj> readSecGroupFormByAppIdx( long ClusterId,
		int SecAppId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbPubSecGroupFormObj instances sorted by their primary keys for the duplicate FormIdx key.
	 *
	 *	@param	ClusterId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@param	SecFormId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubSecGroupFormObj cached instances sorted by their primary keys for the duplicate FormIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubSecGroupFormObj> readSecGroupFormByFormIdx( long ClusterId,
		int SecFormId );

	/**
	 *	Get the map of GiKbPubSecGroupFormObj instances sorted by their primary keys for the duplicate FormIdx key.
	 *
	 *	@param	ClusterId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@param	SecFormId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubSecGroupFormObj cached instances sorted by their primary keys for the duplicate FormIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubSecGroupFormObj> readSecGroupFormByFormIdx( long ClusterId,
		int SecFormId,
		boolean forceRead );

	/**
	 *	Get the GiKbPubSecGroupFormObj instance for the unique UFormIdx key.
	 *
	 *	@param	ClusterId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@param	SecGroupId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@param	SecFormId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@return	GiKbPubSecGroupFormObj cached instance for the unique UFormIdx key, or
	 *		null if no such instance exists.
	 */
	IGiKbPubSecGroupFormObj readSecGroupFormByUFormIdx(long ClusterId,
		int SecGroupId,
		int SecFormId );

	/**
	 *	Get the GiKbPubSecGroupFormObj instance for the unique UFormIdx key.
	 *
	 *	@param	ClusterId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@param	SecGroupId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@param	SecFormId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@return	GiKbPubSecGroupFormObj refreshed instance for the unique UFormIdx key, or
	 *		null if no such instance exists.
	 */
	IGiKbPubSecGroupFormObj readSecGroupFormByUFormIdx(long ClusterId,
		int SecGroupId,
		int SecFormId,
		boolean forceRead );

	IGiKbPubSecGroupFormObj readCachedSecGroupFormByIdIdx( long ClusterId,
		long SecGroupFormId );

	List<IGiKbPubSecGroupFormObj> readCachedSecGroupFormByClusterIdx( long ClusterId );

	List<IGiKbPubSecGroupFormObj> readCachedSecGroupFormByGroupIdx( long ClusterId,
		int SecGroupId );

	List<IGiKbPubSecGroupFormObj> readCachedSecGroupFormByAppIdx( long ClusterId,
		int SecAppId );

	List<IGiKbPubSecGroupFormObj> readCachedSecGroupFormByFormIdx( long ClusterId,
		int SecFormId );

	IGiKbPubSecGroupFormObj readCachedSecGroupFormByUFormIdx( long ClusterId,
		int SecGroupId,
		int SecFormId );

	void deepDisposeSecGroupFormByIdIdx( long ClusterId,
		long SecGroupFormId );

	void deepDisposeSecGroupFormByClusterIdx( long ClusterId );

	void deepDisposeSecGroupFormByGroupIdx( long ClusterId,
		int SecGroupId );

	void deepDisposeSecGroupFormByAppIdx( long ClusterId,
		int SecAppId );

	void deepDisposeSecGroupFormByFormIdx( long ClusterId,
		int SecFormId );

	void deepDisposeSecGroupFormByUFormIdx( long ClusterId,
		int SecGroupId,
		int SecFormId );

	/**
	 *	Internal use only.
	 */
	IGiKbPubSecGroupFormObj updateSecGroupForm( IGiKbPubSecGroupFormObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteSecGroupForm( IGiKbPubSecGroupFormObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	ClusterId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@param	SecGroupFormId	The SecGroupForm key attribute of the instance generating the id.
	 */
	void deleteSecGroupFormByIdIdx( long ClusterId,
		long SecGroupFormId );

	/**
	 *	Internal use only.
	 *
	 *	@param	ClusterId	The SecGroupForm key attribute of the instance generating the id.
	 */
	void deleteSecGroupFormByClusterIdx( long ClusterId );

	/**
	 *	Internal use only.
	 *
	 *	@param	ClusterId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@param	SecGroupId	The SecGroupForm key attribute of the instance generating the id.
	 */
	void deleteSecGroupFormByGroupIdx( long ClusterId,
		int SecGroupId );

	/**
	 *	Internal use only.
	 *
	 *	@param	ClusterId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@param	SecAppId	The SecGroupForm key attribute of the instance generating the id.
	 */
	void deleteSecGroupFormByAppIdx( long ClusterId,
		int SecAppId );

	/**
	 *	Internal use only.
	 *
	 *	@param	ClusterId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@param	SecFormId	The SecGroupForm key attribute of the instance generating the id.
	 */
	void deleteSecGroupFormByFormIdx( long ClusterId,
		int SecFormId );

	/**
	 *	Internal use only.
	 *
	 *	@param	ClusterId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@param	SecGroupId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@param	SecFormId	The SecGroupForm key attribute of the instance generating the id.
	 */
	void deleteSecGroupFormByUFormIdx(long ClusterId,
		int SecGroupId,
		int SecFormId );
}
