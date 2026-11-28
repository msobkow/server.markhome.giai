// Description: Java 25 Public Table Object interface for GiKbPub.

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

public interface IGiKbPubSecFormTableObj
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
	 *	Instantiate a new SecForm instance.
	 *
	 *	@return	A new instance.
	 */
	IGiKbPubSecFormObj newInstance();

	/**
	 *	Instantiate a new SecForm edition of the specified SecForm instance.
	 *
	 *	@return	A new edition.
	 */
	IGiKbPubSecFormEditObj newEditInstance( IGiKbPubSecFormObj orig );

	/**
	 *	Construct an appropriate subclass instance based on the specified class code.
	 *
	 *	@param	backingClassCode	The backing store class code used to identify the proposed instance class.
	 *
	 *	@return	IGiKbPubSecFormObj instance, which may be a subclass of a SecForm instance.
	 */
	IGiKbPubSecFormObj constructByClassCode( int backingClassCode );

	/**
	 *	Internal use only.
	 */
	IGiKbPubSecFormObj realiseSecForm( IGiKbPubSecFormObj Obj );

	/**
	 *	Internal use only.
	 */
	IGiKbPubSecFormObj createSecForm( IGiKbPubSecFormObj Obj );

	/**
	 *	Read a SecForm-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The SecForm-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbPubSecFormObj readSecForm( IGiKbPubSecFormPKey pkey );

	/**
	 *	Read a SecForm-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The SecForm-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbPubSecFormObj readSecForm( IGiKbPubSecFormPKey pkey,
		boolean forceRead );

	/**
	 *	Read a SecForm-derived instance by it's primary key.
	 *
	 *	@return	The SecForm-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbPubSecFormObj readSecForm( long ClusterId,
		int SecFormId );

	/**
	 *	Read a SecForm-derived instance by it's primary key.
	 *
	 *	@return	The SecForm-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	IGiKbPubSecFormObj readSecForm( long ClusterId,
		int SecFormId,
		boolean forceRead );

	IGiKbPubSecFormObj readCachedSecForm( IGiKbPubSecFormPKey pkey );

	public void reallyDeepDisposeSecForm( IGiKbPubSecFormObj obj );

	void deepDisposeSecForm( IGiKbPubSecFormPKey pkey );

	/**
	 *	Internal use only.
	 */
	IGiKbPubSecFormObj lockSecForm( IGiKbPubSecFormPKey pkey );

	/**
	 *	Return a sorted list of all the SecForm-derived instances in the database.
	 *
	 *	@return	List of IGiKbPubSecFormObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbPubSecFormObj> readAllSecForm();

	/**
	 *	Return a sorted map of all the SecForm-derived instances in the database.
	 *
	 *	@return	List of IGiKbPubSecFormObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<IGiKbPubSecFormObj> readAllSecForm( boolean forceRead );

	List<IGiKbPubSecFormObj> readCachedAllSecForm();

	/**
	 *	Get the GiKbPubSecFormObj instance for the primary key attributes.
	 *
	 *	@param	ClusterId	The SecForm key attribute of the instance generating the id.
	 *
	 *	@param	SecFormId	The SecForm key attribute of the instance generating the id.
	 *
	 *	@return	GiKbPubSecFormObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbPubSecFormObj readSecFormByIdIdx( long ClusterId,
		int SecFormId );

	/**
	 *	Get the GiKbPubSecFormObj instance for the primary key attributes.
	 *
	 *	@param	ClusterId	The SecForm key attribute of the instance generating the id.
	 *
	 *	@param	SecFormId	The SecForm key attribute of the instance generating the id.
	 *
	 *	@return	GiKbPubSecFormObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	IGiKbPubSecFormObj readSecFormByIdIdx( long ClusterId,
		int SecFormId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbPubSecFormObj instances sorted by their primary keys for the duplicate ClusterIdx key.
	 *
	 *	@param	ClusterId	The SecForm key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubSecFormObj cached instances sorted by their primary keys for the duplicate ClusterIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubSecFormObj> readSecFormByClusterIdx( long ClusterId );

	/**
	 *	Get the map of GiKbPubSecFormObj instances sorted by their primary keys for the duplicate ClusterIdx key.
	 *
	 *	@param	ClusterId	The SecForm key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubSecFormObj cached instances sorted by their primary keys for the duplicate ClusterIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubSecFormObj> readSecFormByClusterIdx( long ClusterId,
		boolean forceRead );

	/**
	 *	Get the map of GiKbPubSecFormObj instances sorted by their primary keys for the duplicate SecAppIdx key.
	 *
	 *	@param	ClusterId	The SecForm key attribute of the instance generating the id.
	 *
	 *	@param	SecAppId	The SecForm key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubSecFormObj cached instances sorted by their primary keys for the duplicate SecAppIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubSecFormObj> readSecFormBySecAppIdx( long ClusterId,
		int SecAppId );

	/**
	 *	Get the map of GiKbPubSecFormObj instances sorted by their primary keys for the duplicate SecAppIdx key.
	 *
	 *	@param	ClusterId	The SecForm key attribute of the instance generating the id.
	 *
	 *	@param	SecAppId	The SecForm key attribute of the instance generating the id.
	 *
	 *	@return	List of GiKbPubSecFormObj cached instances sorted by their primary keys for the duplicate SecAppIdx key,
	 *		which may be an empty set.
	 */
	List<IGiKbPubSecFormObj> readSecFormBySecAppIdx( long ClusterId,
		int SecAppId,
		boolean forceRead );

	/**
	 *	Get the GiKbPubSecFormObj instance for the unique UJEEServletIdx key.
	 *
	 *	@param	ClusterId	The SecForm key attribute of the instance generating the id.
	 *
	 *	@param	SecAppId	The SecForm key attribute of the instance generating the id.
	 *
	 *	@param	JEEServletMapName	The SecForm key attribute of the instance generating the id.
	 *
	 *	@return	GiKbPubSecFormObj cached instance for the unique UJEEServletIdx key, or
	 *		null if no such instance exists.
	 */
	IGiKbPubSecFormObj readSecFormByUJEEServletIdx(long ClusterId,
		int SecAppId,
		String JEEServletMapName );

	/**
	 *	Get the GiKbPubSecFormObj instance for the unique UJEEServletIdx key.
	 *
	 *	@param	ClusterId	The SecForm key attribute of the instance generating the id.
	 *
	 *	@param	SecAppId	The SecForm key attribute of the instance generating the id.
	 *
	 *	@param	JEEServletMapName	The SecForm key attribute of the instance generating the id.
	 *
	 *	@return	GiKbPubSecFormObj refreshed instance for the unique UJEEServletIdx key, or
	 *		null if no such instance exists.
	 */
	IGiKbPubSecFormObj readSecFormByUJEEServletIdx(long ClusterId,
		int SecAppId,
		String JEEServletMapName,
		boolean forceRead );

	IGiKbPubSecFormObj readCachedSecFormByIdIdx( long ClusterId,
		int SecFormId );

	List<IGiKbPubSecFormObj> readCachedSecFormByClusterIdx( long ClusterId );

	List<IGiKbPubSecFormObj> readCachedSecFormBySecAppIdx( long ClusterId,
		int SecAppId );

	IGiKbPubSecFormObj readCachedSecFormByUJEEServletIdx( long ClusterId,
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
	IGiKbPubSecFormObj updateSecForm( IGiKbPubSecFormObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteSecForm( IGiKbPubSecFormObj Obj );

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
