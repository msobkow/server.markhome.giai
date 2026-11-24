
// Description: Java 25 public DbIO interface for Tool.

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

package server.markhome.giai.v1_1.gikb.gikbpub;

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
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;

/*
 *	GiKbPubToolTable public database interface for Tool has CodeVis Public, meaning that any user interface or referencing schema can access it.
 */
public interface IGiKbPubToolTable
{
	public static final String TABLE_NAME = "Tool";

	/**
	 *	Create the instance in the database, and update the specified record
	 *	with the assigned primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be created.
	 */
	public IGiKbPubTool pubcreateTool( IGiKbPubAuthorization Authorization,
		IGiKbPubTool rec );


	/**
	 *	Update the instance in the database, and update the specified record
	 *	with any calculated changes imposed by the associated stored procedure.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be updated
	 */
	public IGiKbPubTool pubupdateTool( IGiKbPubAuthorization Authorization,
		IGiKbPubTool rec );


	/**
	 *	Delete the instance from the database.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be deleted.
	 */
	public void pubdeleteTool( IGiKbPubAuthorization Authorization,
		IGiKbPubTool rec );
	/**
	 *	Delete the Tool instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The primary key identifying the instance to be deleted.
	 */
	public void pubdeleteToolByIdIdx( IGiKbPubAuthorization Authorization,
		Short argKey );
	/**
	 *	Delete the Tool instances identified by the key NameIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	Name	The Tool key attribute of the instance generating the id.
	 */
	public void pubdeleteToolByNameIdx( IGiKbPubAuthorization Authorization,
		String argName );

	/**
	 *	Delete the Tool instances identified by the key NameIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void pubdeleteToolByNameIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubToolByNameIdxKey argKey );
	/**
	 *	Delete the Tool instances identified by the key ReplacesIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ReplacesId	The Tool key attribute of the instance generating the id.
	 */
	public void pubdeleteToolByReplacesIdx( IGiKbPubAuthorization Authorization,
		Short argReplacesId );

	/**
	 *	Delete the Tool instances identified by the key ReplacesIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void pubdeleteToolByReplacesIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubToolByReplacesIdxKey argKey );


	/**
	 *	Read the derived Tool record instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the Tool instance to be read.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbPubTool pubreadDerived( IGiKbPubAuthorization Authorization,
		Short PKey );

	/**
	 *	Lock the derived Tool record instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the Tool instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbPubTool publockDerived( IGiKbPubAuthorization Authorization,
		Short PKey );

	/**
	 *	Read all Tool instances.
	 *
	 *	@param	Authorization	The session authorization information.	
	 *
	 *	@return An array of derived record instances, potentially with 0 elements in the set.
	 */
	public IGiKbPubTool[] pubreadPubAllDerived( IGiKbPubAuthorization Authorization );

	/**
	 *	Read the derived Tool record instance identified by the unique key IdIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	Id	The Tool key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbPubTool pubreadDerivedByIdIdx( IGiKbPubAuthorization Authorization,
		short Id );

	/**
	 *	Read the derived Tool record instance identified by the unique key NameIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	Name	The Tool key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbPubTool pubreadDerivedByNameIdx( IGiKbPubAuthorization Authorization,
		String Name );

	/**
	 *	Read an array of the derived Tool record instances identified by the duplicate key ReplacesIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ReplacesId	The Tool key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbPubTool[] pubreadDerivedByReplacesIdx( IGiKbPubAuthorization Authorization,
		Short ReplacesId );

	/**
	 *	Read the specific Tool record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the Tool instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubTool pubreadRec( IGiKbPubAuthorization Authorization,
		Short PKey );

	/**
	 *	Lock the specific Tool record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the Tool instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubTool publockRec( IGiKbPubAuthorization Authorization,
		Short PKey );

	/**
	 *	Read all the specific Tool record instances.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@return All the specific Tool instances in the database accessible for the Authorization.
	 */
	public IGiKbPubTool[] pubreadAllRec( IGiKbPubAuthorization Authorization );

	/**
	 *	Read the specific Tool record instance identified by the unique key IdIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	Id	The Tool key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubTool pubreadRecByIdIdx( IGiKbPubAuthorization Authorization,
		short Id );

	/**
	 *	Read the specific Tool record instance identified by the unique key NameIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	Name	The Tool key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubTool pubreadRecByNameIdx( IGiKbPubAuthorization Authorization,
		String Name );

	/**
	 *	Read an array of the specific Tool record instances identified by the duplicate key ReplacesIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ReplacesId	The Tool key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubTool[] pubreadRecByReplacesIdx( IGiKbPubAuthorization Authorization,
		Short ReplacesId );
}
