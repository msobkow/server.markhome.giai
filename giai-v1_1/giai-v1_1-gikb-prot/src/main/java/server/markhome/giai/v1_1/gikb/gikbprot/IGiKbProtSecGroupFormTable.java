
// Description: Java 25 protlic DbIO interface for SecGroupForm.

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
 *	GiKbProtSecGroupFormTable protlic database interface for SecGroupForm has CodeVis Public, meaning that any user interface or referencing schema can access it.
 */
public interface IGiKbProtSecGroupFormTable
extends IGiKbPubSecGroupFormTable
{
	public static final String TABLE_NAME = "SecGroupForm";

	/**
	 *	Create the instance in the database, and update the specified record
	 *	with the assigned primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be created.
	 */
	public IGiKbProtSecGroupForm protcreateSecGroupForm( IGiKbPubAuthorization Authorization,
		IGiKbProtSecGroupForm rec );

	/**
	 *	Create the instance in the database, and update the specified record
	 *	with the assigned primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be created.
	 */
	public IGiKbProtSecGroupForm protcreateSecGroupForm( IGiKbPubAuthorization Authorization,
		IGiKbPubSecGroupForm rec );


	/**
	 *	Update the instance in the database, and update the specified record
	 *	with any calculated changes imposed by the associated stored procedure.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be updated
	 */
	public IGiKbProtSecGroupForm protupdateSecGroupForm( IGiKbPubAuthorization Authorization,
		IGiKbProtSecGroupForm rec );

	/**
	 *	Update the instance in the database, and update the specified record
	 *	with any calculated changes imposed by the associated stored procedure.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be updated
	 */
	public IGiKbProtSecGroupForm protupdateSecGroupForm( IGiKbPubAuthorization Authorization,
		IGiKbPubSecGroupForm rec );


	/**
	 *	Delete the instance from the database.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be deleted.
	 */
	public void protdeleteSecGroupForm( IGiKbPubAuthorization Authorization,
		IGiKbProtSecGroupForm rec );
	/**
	 *	Delete the SecGroupForm instance identified by the primary key attributes.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ClusterId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@param	SecGroupFormId	The SecGroupForm key attribute of the instance generating the id.
	 */
	public void protdeleteSecGroupFormByIdIdx( IGiKbPubAuthorization Authorization,
		long argClusterId,
		long argSecGroupFormId );
	/**
	 *	Delete the SecGroupForm instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The primary key identifying the instance to be deleted.
	 */
	public void protdeleteSecGroupFormByIdIdx( IGiKbPubAuthorization Authorization,
		IGiKbProtSecGroupFormPKey argKey );
	/**
	 *	Delete the SecGroupForm instances identified by the key ClusterIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ClusterId	The SecGroupForm key attribute of the instance generating the id.
	 */
	public void protdeleteSecGroupFormByClusterIdx( IGiKbPubAuthorization Authorization,
		long argClusterId );

	/**
	 *	Delete the SecGroupForm instances identified by the key ClusterIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteSecGroupFormByClusterIdx( IGiKbPubAuthorization Authorization,
		IGiKbProtSecGroupFormByClusterIdxKey argKey );
	/**
	 *	Delete the SecGroupForm instances identified by the key ClusterIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteSecGroupFormByClusterIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubSecGroupFormByClusterIdxKey argKey );
	/**
	 *	Delete the SecGroupForm instances identified by the key GroupIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ClusterId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@param	SecGroupId	The SecGroupForm key attribute of the instance generating the id.
	 */
	public void protdeleteSecGroupFormByGroupIdx( IGiKbPubAuthorization Authorization,
		long argClusterId,
		int argSecGroupId );

	/**
	 *	Delete the SecGroupForm instances identified by the key GroupIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteSecGroupFormByGroupIdx( IGiKbPubAuthorization Authorization,
		IGiKbProtSecGroupFormByGroupIdxKey argKey );
	/**
	 *	Delete the SecGroupForm instances identified by the key GroupIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteSecGroupFormByGroupIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubSecGroupFormByGroupIdxKey argKey );
	/**
	 *	Delete the SecGroupForm instances identified by the key AppIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ClusterId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@param	SecAppId	The SecGroupForm key attribute of the instance generating the id.
	 */
	public void protdeleteSecGroupFormByAppIdx( IGiKbPubAuthorization Authorization,
		long argClusterId,
		int argSecAppId );

	/**
	 *	Delete the SecGroupForm instances identified by the key AppIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteSecGroupFormByAppIdx( IGiKbPubAuthorization Authorization,
		IGiKbProtSecGroupFormByAppIdxKey argKey );
	/**
	 *	Delete the SecGroupForm instances identified by the key AppIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteSecGroupFormByAppIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubSecGroupFormByAppIdxKey argKey );
	/**
	 *	Delete the SecGroupForm instances identified by the key FormIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ClusterId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@param	SecFormId	The SecGroupForm key attribute of the instance generating the id.
	 */
	public void protdeleteSecGroupFormByFormIdx( IGiKbPubAuthorization Authorization,
		long argClusterId,
		int argSecFormId );

	/**
	 *	Delete the SecGroupForm instances identified by the key FormIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteSecGroupFormByFormIdx( IGiKbPubAuthorization Authorization,
		IGiKbProtSecGroupFormByFormIdxKey argKey );
	/**
	 *	Delete the SecGroupForm instances identified by the key FormIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteSecGroupFormByFormIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubSecGroupFormByFormIdxKey argKey );
	/**
	 *	Delete the SecGroupForm instances identified by the key UFormIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ClusterId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@param	SecGroupId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@param	SecFormId	The SecGroupForm key attribute of the instance generating the id.
	 */
	public void protdeleteSecGroupFormByUFormIdx( IGiKbPubAuthorization Authorization,
		long argClusterId,
		int argSecGroupId,
		int argSecFormId );

	/**
	 *	Delete the SecGroupForm instances identified by the key UFormIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteSecGroupFormByUFormIdx( IGiKbPubAuthorization Authorization,
		IGiKbProtSecGroupFormByUFormIdxKey argKey );
	/**
	 *	Delete the SecGroupForm instances identified by the key UFormIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteSecGroupFormByUFormIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubSecGroupFormByUFormIdxKey argKey );

	/**
	 *	Delete the instance from the database.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be deleted.
	 */
	public void protdeleteSecGroupForm( IGiKbPubAuthorization Authorization,
		IGiKbPubSecGroupForm rec );


	/**
	 *	Read the derived SecGroupForm record instance by protected primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the SecGroupForm instance to be read.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbProtSecGroupForm protreadDerived( IGiKbPubAuthorization Authorization,
		IGiKbProtSecGroupFormPKey PKey );
	/**
	 *	Read the derived SecGroupForm record instance by protected primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the SecGroupForm instance to be read.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbPubSecGroupForm pubreadDerived( IGiKbPubAuthorization Authorization,
		IGiKbProtSecGroupFormPKey PKey );

	/**
	 *	Read the derived SecGroupForm record instance by public primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the SecGroupForm instance to be read.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbProtSecGroupForm protreadDerived( IGiKbPubAuthorization Authorization,
		IGiKbPubSecGroupFormPKey PKey );


	/**
	 *	Read the derived SecGroupForm record instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbProtSecGroupForm protreadDerived( IGiKbPubAuthorization Authorization,
		long ClusterId,
		long SecGroupFormId );

	/**
	 *	Lock the derived SecGroupForm record instance by protected primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the SecGroupForm instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbProtSecGroupForm protlockDerived( IGiKbPubAuthorization Authorization,
		IGiKbProtSecGroupFormPKey PKey );
	/**
	 *	Lock the derived SecGroupForm record instance by protected primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the SecGroupForm instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbPubSecGroupForm publockDerived( IGiKbPubAuthorization Authorization,
		IGiKbProtSecGroupFormPKey PKey );

	/**
	 *	Lock the derived SecGroupForm record instance by public primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the SecGroupForm instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbProtSecGroupForm protlockDerived( IGiKbPubAuthorization Authorization,
		IGiKbPubSecGroupFormPKey PKey );


	/**
	 *	Read all SecGroupForm instances.
	 *
	 *	@param	Authorization	The session authorization information.	
	 *
	 *	@return An array of derived record instances, potentially with 0 elements in the set.
	 */
	public IGiKbProtSecGroupForm[] protreadProtAllDerived( IGiKbPubAuthorization Authorization );

	/**
	 *	Read the derived SecGroupForm record instance identified by the unique key IdIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ClusterId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@param	SecGroupFormId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbProtSecGroupForm protreadDerivedByIdIdx( IGiKbPubAuthorization Authorization,
		long ClusterId,
		long SecGroupFormId );

	/**
	 *	Read an array of the derived SecGroupForm record instances identified by the duplicate key ClusterIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ClusterId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbProtSecGroupForm[] protreadDerivedByClusterIdx( IGiKbPubAuthorization Authorization,
		long ClusterId );

	/**
	 *	Read an array of the derived SecGroupForm record instances identified by the duplicate key GroupIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ClusterId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@param	SecGroupId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbProtSecGroupForm[] protreadDerivedByGroupIdx( IGiKbPubAuthorization Authorization,
		long ClusterId,
		int SecGroupId );

	/**
	 *	Read an array of the derived SecGroupForm record instances identified by the duplicate key AppIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ClusterId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@param	SecAppId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbProtSecGroupForm[] protreadDerivedByAppIdx( IGiKbPubAuthorization Authorization,
		long ClusterId,
		int SecAppId );

	/**
	 *	Read an array of the derived SecGroupForm record instances identified by the duplicate key FormIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ClusterId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@param	SecFormId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbProtSecGroupForm[] protreadDerivedByFormIdx( IGiKbPubAuthorization Authorization,
		long ClusterId,
		int SecFormId );

	/**
	 *	Read the derived SecGroupForm record instance identified by the unique key UFormIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ClusterId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@param	SecGroupId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@param	SecFormId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbProtSecGroupForm protreadDerivedByUFormIdx( IGiKbPubAuthorization Authorization,
		long ClusterId,
		int SecGroupId,
		int SecFormId );

	/**
	 *	Read the specific SecGroupForm record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the SecGroupForm instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtSecGroupForm protreadRec( IGiKbPubAuthorization Authorization,
		IGiKbProtSecGroupFormPKey PKey );

	/**
	 *	Read the specific SecGroupForm record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the SecGroupForm instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtSecGroupForm protreadRec( IGiKbPubAuthorization Authorization,
		IGiKbPubSecGroupFormPKey PKey );

	/**
	 *	Read the specific SecGroupForm record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the SecGroupForm instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubSecGroupForm pubreadRec( IGiKbPubAuthorization Authorization,
		IGiKbProtSecGroupFormPKey PKey );

	/**
	 *	Read the specific SecGroupForm record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the SecGroupForm instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtSecGroupForm protreadRec( IGiKbPubAuthorization Authorization,
		long ClusterId,
		long SecGroupFormId );

	/**
	 *	Lock the specific SecGroupForm record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the SecGroupForm instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtSecGroupForm protlockRec( IGiKbPubAuthorization Authorization,
		IGiKbProtSecGroupFormPKey PKey );

	/**
	 *	Lock the specific SecGroupForm record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the SecGroupForm instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubSecGroupForm publockRec( IGiKbPubAuthorization Authorization,
		IGiKbProtSecGroupFormPKey PKey );

	/**
	 *	Lock the specific SecGroupForm record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the SecGroupForm instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtSecGroupForm protlockRec( IGiKbPubAuthorization Authorization,
		IGiKbPubSecGroupFormPKey PKey );

	/**
	 *	Read all the specific SecGroupForm record instances.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@return All the specific SecGroupForm instances in the database accessible for the Authorization.
	 */
	public IGiKbProtSecGroupForm[] protreadAllRec( IGiKbPubAuthorization Authorization );

	/**
	 *	Read the specific SecGroupForm record instance identified by the unique key IdIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ClusterId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@param	SecGroupFormId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtSecGroupForm protreadRecByIdIdx( IGiKbPubAuthorization Authorization,
		long ClusterId,
		long SecGroupFormId );

	/**
	 *	Read an array of the specific SecGroupForm record instances identified by the duplicate key ClusterIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ClusterId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtSecGroupForm[] protreadRecByClusterIdx( IGiKbPubAuthorization Authorization,
		long ClusterId );

	/**
	 *	Read an array of the specific SecGroupForm record instances identified by the duplicate key GroupIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ClusterId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@param	SecGroupId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtSecGroupForm[] protreadRecByGroupIdx( IGiKbPubAuthorization Authorization,
		long ClusterId,
		int SecGroupId );

	/**
	 *	Read an array of the specific SecGroupForm record instances identified by the duplicate key AppIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ClusterId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@param	SecAppId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtSecGroupForm[] protreadRecByAppIdx( IGiKbPubAuthorization Authorization,
		long ClusterId,
		int SecAppId );

	/**
	 *	Read an array of the specific SecGroupForm record instances identified by the duplicate key FormIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ClusterId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@param	SecFormId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtSecGroupForm[] protreadRecByFormIdx( IGiKbPubAuthorization Authorization,
		long ClusterId,
		int SecFormId );

	/**
	 *	Read the specific SecGroupForm record instance identified by the unique key UFormIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ClusterId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@param	SecGroupId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@param	SecFormId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtSecGroupForm protreadRecByUFormIdx( IGiKbPubAuthorization Authorization,
		long ClusterId,
		int SecGroupId,
		int SecFormId );
}
