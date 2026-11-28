
// Description: Java 25 DbIO interface for DefClass.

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

package server.markhome.giai.v1_1.gikb.gikb;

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

import server.markhome.giai.v1_1.gikb.gikbprotobj.*;

/*
 *	GiKbDefClassTable database interface for DefClass has CodeVis Public, meaning that any user interface or referencing schema can access it.
 */
public interface IGiKbDefClassTable
{
	public static final String TABLE_NAME = "DefClass";

	/**
	 *	Create the instance in the database, and update the specified record
	 *	with the assigned primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be created.
	 */
	IGiKbDefClass createDefClass( IGiKbAuthorization Authorization,
		IGiKbDefClass rec );


	/**
	 *	Update the instance in the database, and update the specified record
	 *	with any calculated changes imposed by the associated stored procedure.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be updated
	 */
	IGiKbDefClass updateDefClass( IGiKbAuthorization Authorization,
		IGiKbDefClass rec );


	/**
	 *	Delete the instance from the database.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be deleted.
	 */
	void deleteDefClass( IGiKbAuthorization Authorization,
		IGiKbDefClass rec );
	/**
	 *	Delete the DefClass instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The primary key identifying the instance to be deleted.
	 */
	void deleteDefClassByIdIdx( IGiKbAuthorization Authorization,
		$implCommaIJavaOptAtomType$ argKey );
	/**
	 *	Delete the DefClass instances identified by the key NameIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	Name	The DefClass key attribute of the instance generating the id.
	 */
	void deleteDefClassByNameIdx( IGiKbAuthorization Authorization,
		String argName );

	/**
	 *	Delete the DefClass instances identified by the key NameIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	void deleteDefClassByNameIdx( IGiKbAuthorization Authorization,
		IGiKbDefClassByNameIdxKey argKey );
	/**
	 *	Delete the DefClass instances identified by the key BaseIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	BaseId	The DefClass key attribute of the instance generating the id.
	 */
	void deleteDefClassByBaseIdx( IGiKbAuthorization Authorization,
		Short argBaseId );

	/**
	 *	Delete the DefClass instances identified by the key BaseIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	void deleteDefClassByBaseIdx( IGiKbAuthorization Authorization,
		IGiKbDefClassByBaseIdxKey argKey );


	/**
	 *	Read the derived DefClass record instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the DefClass instance to be read.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	IGiKbDefClass readDerived( IGiKbAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey );

	/**
	 *	Lock the derived DefClass record instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the DefClass instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	IGiKbDefClass lockDerived( IGiKbAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey );

	/**
	 *	Read all DefClass instances.
	 *
	 *	@param	Authorization	The session authorization information.	
	 *
	 *	@return An array of derived record instances, potentially with 0 elements in the set.
	 */
	IGiKbDefClass[] readAllDerived( IGiKbAuthorization Authorization );

	/**
	 *	Read the derived DefClass record instance identified by the unique key IdIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	Id	The DefClass key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 */
	IGiKbDefClass readDerivedByIdIdx( IGiKbAuthorization Authorization,
		short Id );

	/**
	 *	Read the derived DefClass record instance identified by the unique key NameIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	Name	The DefClass key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 */
	IGiKbDefClass readDerivedByNameIdx( IGiKbAuthorization Authorization,
		String Name );

	/**
	 *	Read an array of the derived DefClass record instances identified by the duplicate key BaseIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	BaseId	The DefClass key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	IGiKbDefClass[] readDerivedByBaseIdx( IGiKbAuthorization Authorization,
		Short BaseId );

	/**
	 *	Read the specific DefClass record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the DefClass instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	IGiKbDefClass readRec( IGiKbAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey );

	/**
	 *	Lock the specific DefClass record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the DefClass instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	IGiKbDefClass lockRec( IGiKbAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey );

	/**
	 *	Read all the specific DefClass record instances.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@return All the specific DefClass instances in the database accessible for the Authorization.
	 */
	IGiKbDefClass[] readAllRec( IGiKbAuthorization Authorization );

	/**
	 *	Read the specific DefClass record instance identified by the unique key IdIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	Id	The DefClass key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	IGiKbDefClass readRecByIdIdx( IGiKbAuthorization Authorization,
		short Id );

	/**
	 *	Read the specific DefClass record instance identified by the unique key NameIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	Name	The DefClass key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	IGiKbDefClass readRecByNameIdx( IGiKbAuthorization Authorization,
		String Name );

	/**
	 *	Read an array of the specific DefClass record instances identified by the duplicate key BaseIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	BaseId	The DefClass key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	IGiKbDefClass[] readRecByBaseIdx( IGiKbAuthorization Authorization,
		Short BaseId );
}
