// Description: Java 25 Table Object interface for GiKb.

/*
 *	server.markhome.giai.GiKb
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation 1.1 Fractal GiKb
 *	
 *	Copyright 2016-2027 Mark Stephen Sobkow
 *	
 *	This file is part of the Guided Intelligence Architecture Implementation 1.1 Fractal GiKb.
 *	
 *	Guided Intelligence Architecture Implementation Fractal GiKb is available under dual commercial
 *	license from Mark Stephen Sobkow, or under the terms of the GNU General Public License, Version 3
 *	or later with classpath exception.
 *	
 *	Yorkton Code Fractal GiKb is free software: you can redistribute it and/or
 *	modify it under the terms of the GNU General Public License as published by the Free
 *	Software Foundation, either version 3 of the License, or (at your option) any later version.
 *	
 *	Guided Intelligence Architecture Implementation Fractal GiKb is distributed in the hope that it will be useful,
 *	but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A
 *	PARTICULAR PURPOSE express or implied unless required by Canadian Software Standards or
 *	International Law and Treaties.
 *	
 *	You should have received a copy of the GNU General Public License along with
 *	Guided Intelligence Architecture Implementation Fractal GiKb.  If not, see https://www.gnu.org/licenses/.
 *	
 *	If you wish to modify and use this code without publishing your changes,
 *	or integrate it with proprietary code, please contact Mark Stephen Sobkow
 *	for a commercial license at mark.sobkow@gmail.com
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
import server.markhome.giai.v1_1.gikb.gikbpub.*;
import server.markhome.giai.v1_1.gikb.gikbprot.*;
import server.markhome.giai.v1_1.gikb.gikb.*;
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;
import server.markhome.giai.v1_1.gikb.gikbprotobj.*;

public interface IGiKbSecGroupFormTableObj
{
	public IGiKbSchemaObj getSchema();
	public void setSchema( IGiKbSchemaObj value );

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
	IGiKbSecGroupFormObj newInstance();

	/**
	 *	Instantiate a new SecGroupForm edition of the specified SecGroupForm instance.
	 *
	 *	@return	A new edition.
	 */
	IGiKbSecGroupFormEditObj newEditInstance( IGiKbSecGroupFormObj orig );

	/**
	 *	Construct an appropriate subclass instance based on the specified class code.
	 *
	 *	@param	backingClassCode	The backing store class code used to identify the proposed instance class.
	 *
	 *	@return	IGiKbSecGroupFormObj instance, which may be a subclass of a SecGroupForm instance.
	 */
	IGiKbSecGroupFormObj constructByClassCode( int backingClassCode );

	/**
	 *	Internal use only.
	 */
	IGiKbSecGroupFormObj realiseSecGroupForm( IGiKbSecGroupFormObj Obj );

	/**
	 *	Internal use only.
	 */
	IGiKbSecGroupFormObj createSecGroupForm( IGiKbSecGroupFormObj Obj );

	/**
	 *	Read a SecGroupForm-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The SecGroupForm-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbSecGroupFormObj readSecGroupForm( IGiKbSecGroupFormPKey pkey );

	/**
	 *	Read a SecGroupForm-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The SecGroupForm-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbSecGroupFormObj readSecGroupForm( IGiKbSecGroupFormPKey pkey,
		boolean forceRead );

	/**
	 *	Read a SecGroupForm-derived instance by it's primary key.
	 *
	 *	@return	The SecGroupForm-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbSecGroupFormObj readSecGroupForm( long ClusterId,
		long SecGroupFormId );

	/**
	 *	Read a SecGroupForm-derived instance by it's primary key.
	 *
	 *	@return	The SecGroupForm-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbSecGroupFormObj readSecGroupForm( long ClusterId,
		long SecGroupFormId,
		boolean forceRead );

	IGiKbSecGroupFormObj readCachedSecGroupForm( IGiKbSecGroupFormPKey pkey );

	public void reallyDeepDisposeSecGroupForm( IGiKbSecGroupFormObj obj );

	void deepDisposeSecGroupForm( IGiKbSecGroupFormPKey pkey );

	/**
	 *	Internal use only.
	 */
	IGiKbSecGroupFormObj lockSecGroupForm( IGiKbSecGroupFormPKey pkey );

	/**
	 *	Return a sorted list of all the SecGroupForm-derived instances in the database.
	 *
	 *	@return	List of IGiKbSecGroupFormObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbSecGroupFormObj> readAllSecGroupForm();

	/**
	 *	Return a sorted map of all the SecGroupForm-derived instances in the database.
	 *
	 *	@return	List of IGiKbSecGroupFormObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbSecGroupFormObj> readAllSecGroupForm( boolean forceRead );

	List<IGiKbSecGroupFormObj> readCachedAllSecGroupForm();

	/**
	 *	Get the GiKbSecGroupFormObj instance for the primary key attributes.
	 *
	 *	@param	ClusterId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@param	SecGroupFormId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@return	GiKbSecGroupFormObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbSecGroupFormObj readSecGroupFormByIdIdx( long ClusterId,
		long SecGroupFormId );

	/**
	 *	Get the GiKbSecGroupFormObj instance for the primary key attributes.
	 *
	 *	@param	ClusterId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@param	SecGroupFormId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@return	GiKbSecGroupFormObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbSecGroupFormObj readSecGroupFormByIdIdx( long ClusterId,
		long SecGroupFormId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbSecGroupFormObj instances sorted by their primary keys for the duplicate ClusterIdx key.
	 *
	 *	@param	ClusterId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbSecGroupFormObj cached instances sorted by their primary keys for the duplicate ClusterIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbSecGroupFormObj> readSecGroupFormByClusterIdx( long ClusterId );

	/**
	 *	Get the map of GiKbSecGroupFormObj instances sorted by their primary keys for the duplicate ClusterIdx key.
	 *
	 *	@param	ClusterId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbSecGroupFormObj cached instances sorted by their primary keys for the duplicate ClusterIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbSecGroupFormObj> readSecGroupFormByClusterIdx( long ClusterId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbSecGroupFormObj instances sorted by their primary keys for the duplicate GroupIdx key.
	 *
	 *	@param	ClusterId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@param	SecGroupId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbSecGroupFormObj cached instances sorted by their primary keys for the duplicate GroupIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbSecGroupFormObj> readSecGroupFormByGroupIdx( long ClusterId,
		int SecGroupId );

	/**
	 *	Get the map of GiKbSecGroupFormObj instances sorted by their primary keys for the duplicate GroupIdx key.
	 *
	 *	@param	ClusterId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@param	SecGroupId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbSecGroupFormObj cached instances sorted by their primary keys for the duplicate GroupIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbSecGroupFormObj> readSecGroupFormByGroupIdx( long ClusterId,
		int SecGroupId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbSecGroupFormObj instances sorted by their primary keys for the duplicate AppIdx key.
	 *
	 *	@param	ClusterId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@param	SecAppId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbSecGroupFormObj cached instances sorted by their primary keys for the duplicate AppIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbSecGroupFormObj> readSecGroupFormByAppIdx( long ClusterId,
		int SecAppId );

	/**
	 *	Get the map of GiKbSecGroupFormObj instances sorted by their primary keys for the duplicate AppIdx key.
	 *
	 *	@param	ClusterId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@param	SecAppId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbSecGroupFormObj cached instances sorted by their primary keys for the duplicate AppIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbSecGroupFormObj> readSecGroupFormByAppIdx( long ClusterId,
		int SecAppId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbSecGroupFormObj instances sorted by their primary keys for the duplicate FormIdx key.
	 *
	 *	@param	ClusterId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@param	SecFormId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbSecGroupFormObj cached instances sorted by their primary keys for the duplicate FormIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbSecGroupFormObj> readSecGroupFormByFormIdx( long ClusterId,
		int SecFormId );

	/**
	 *	Get the map of GiKbSecGroupFormObj instances sorted by their primary keys for the duplicate FormIdx key.
	 *
	 *	@param	ClusterId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@param	SecFormId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbSecGroupFormObj cached instances sorted by their primary keys for the duplicate FormIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbSecGroupFormObj> readSecGroupFormByFormIdx( long ClusterId,
		int SecFormId,
		boolean forceRead );

	/**
	 *	Get the GiKbSecGroupFormObj instance for the unique UFormIdx key.
	 *
	 *	@param	ClusterId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@param	SecGroupId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@param	SecFormId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@return	GiKbSecGroupFormObj cached instance for the unique UFormIdx key, or
	 *		null if no such instance exists.
	 */
	IGiKbSecGroupFormObj readSecGroupFormByUFormIdx(long ClusterId,
		int SecGroupId,
		int SecFormId );

	/**
	 *	Get the GiKbSecGroupFormObj instance for the unique UFormIdx key.
	 *
	 *	@param	ClusterId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@param	SecGroupId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@param	SecFormId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@return	GiKbSecGroupFormObj refreshed instance for the unique UFormIdx key, or
	 *		null if no such instance exists.
	 */
	IGiKbSecGroupFormObj readSecGroupFormByUFormIdx(long ClusterId,
		int SecGroupId,
		int SecFormId,
		boolean forceRead );

	IGiKbSecGroupFormObj readCachedSecGroupFormByIdIdx( long ClusterId,
		long SecGroupFormId );

	List<IGiKbSecGroupFormObj> readCachedSecGroupFormByClusterIdx( long ClusterId );

	List<IGiKbSecGroupFormObj> readCachedSecGroupFormByGroupIdx( long ClusterId,
		int SecGroupId );

	List<IGiKbSecGroupFormObj> readCachedSecGroupFormByAppIdx( long ClusterId,
		int SecAppId );

	List<IGiKbSecGroupFormObj> readCachedSecGroupFormByFormIdx( long ClusterId,
		int SecFormId );

	IGiKbSecGroupFormObj readCachedSecGroupFormByUFormIdx( long ClusterId,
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
	IGiKbSecGroupFormObj updateSecGroupForm( IGiKbSecGroupFormObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteSecGroupForm( IGiKbSecGroupFormObj Obj );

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
