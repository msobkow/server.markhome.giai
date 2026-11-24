
// Description: Java 25 public DbIO interface for ToolSet.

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
 *	GiKbPubToolSetTable public database interface for ToolSet has CodeVis Public, meaning that any user interface or referencing schema can access it.
 */
public interface IGiKbPubToolSetTable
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
	public IGiKbPubToolSet pubcreateToolSet( IGiKbPubAuthorization Authorization,
		IGiKbPubToolSet rec );


	/**
	 *	Update the instance in the database, and update the specified record
	 *	with any calculated changes imposed by the associated stored procedure.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be updated
	 */
	public IGiKbPubToolSet pubupdateToolSet( IGiKbPubAuthorization Authorization,
		IGiKbPubToolSet rec );


	/**
	 *	Delete the instance from the database.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be deleted.
	 */
	public void pubdeleteToolSet( IGiKbPubAuthorization Authorization,
		IGiKbPubToolSet rec );
	/**
	 *	Delete the ToolSet instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The primary key identifying the instance to be deleted.
	 */
	public void pubdeleteToolSetByIdIdx( IGiKbPubAuthorization Authorization,
		Short argKey );
	/**
	 *	Delete the ToolSet instances identified by the key NameIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	Name	The ToolSet key attribute of the instance generating the id.
	 */
	public void pubdeleteToolSetByNameIdx( IGiKbPubAuthorization Authorization,
		String argName );

	/**
	 *	Delete the ToolSet instances identified by the key NameIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void pubdeleteToolSetByNameIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubToolSetByNameIdxKey argKey );
	/**
	 *	Delete the ToolSet instances identified by the key Tool0Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ToolId0	The ToolSet key attribute of the instance generating the id.
	 */
	public void pubdeleteToolSetByTool0Idx( IGiKbPubAuthorization Authorization,
		short argToolId0 );

	/**
	 *	Delete the ToolSet instances identified by the key Tool0Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void pubdeleteToolSetByTool0Idx( IGiKbPubAuthorization Authorization,
		IGiKbPubToolSetByTool0IdxKey argKey );
	/**
	 *	Delete the ToolSet instances identified by the key Tool1Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ToolId1	The ToolSet key attribute of the instance generating the id.
	 */
	public void pubdeleteToolSetByTool1Idx( IGiKbPubAuthorization Authorization,
		Short argToolId1 );

	/**
	 *	Delete the ToolSet instances identified by the key Tool1Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void pubdeleteToolSetByTool1Idx( IGiKbPubAuthorization Authorization,
		IGiKbPubToolSetByTool1IdxKey argKey );
	/**
	 *	Delete the ToolSet instances identified by the key Tool2Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ToolId2	The ToolSet key attribute of the instance generating the id.
	 */
	public void pubdeleteToolSetByTool2Idx( IGiKbPubAuthorization Authorization,
		Short argToolId2 );

	/**
	 *	Delete the ToolSet instances identified by the key Tool2Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void pubdeleteToolSetByTool2Idx( IGiKbPubAuthorization Authorization,
		IGiKbPubToolSetByTool2IdxKey argKey );
	/**
	 *	Delete the ToolSet instances identified by the key Tool3Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ToolId3	The ToolSet key attribute of the instance generating the id.
	 */
	public void pubdeleteToolSetByTool3Idx( IGiKbPubAuthorization Authorization,
		Short argToolId3 );

	/**
	 *	Delete the ToolSet instances identified by the key Tool3Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void pubdeleteToolSetByTool3Idx( IGiKbPubAuthorization Authorization,
		IGiKbPubToolSetByTool3IdxKey argKey );
	/**
	 *	Delete the ToolSet instances identified by the key Tool4Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ToolId4	The ToolSet key attribute of the instance generating the id.
	 */
	public void pubdeleteToolSetByTool4Idx( IGiKbPubAuthorization Authorization,
		Short argToolId4 );

	/**
	 *	Delete the ToolSet instances identified by the key Tool4Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void pubdeleteToolSetByTool4Idx( IGiKbPubAuthorization Authorization,
		IGiKbPubToolSetByTool4IdxKey argKey );
	/**
	 *	Delete the ToolSet instances identified by the key Tool5Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ToolId5	The ToolSet key attribute of the instance generating the id.
	 */
	public void pubdeleteToolSetByTool5Idx( IGiKbPubAuthorization Authorization,
		Short argToolId5 );

	/**
	 *	Delete the ToolSet instances identified by the key Tool5Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void pubdeleteToolSetByTool5Idx( IGiKbPubAuthorization Authorization,
		IGiKbPubToolSetByTool5IdxKey argKey );
	/**
	 *	Delete the ToolSet instances identified by the key Tool6Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ToolId6	The ToolSet key attribute of the instance generating the id.
	 */
	public void pubdeleteToolSetByTool6Idx( IGiKbPubAuthorization Authorization,
		Short argToolId6 );

	/**
	 *	Delete the ToolSet instances identified by the key Tool6Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void pubdeleteToolSetByTool6Idx( IGiKbPubAuthorization Authorization,
		IGiKbPubToolSetByTool6IdxKey argKey );
	/**
	 *	Delete the ToolSet instances identified by the key Tool7Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ToolId7	The ToolSet key attribute of the instance generating the id.
	 */
	public void pubdeleteToolSetByTool7Idx( IGiKbPubAuthorization Authorization,
		Short argToolId7 );

	/**
	 *	Delete the ToolSet instances identified by the key Tool7Idx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void pubdeleteToolSetByTool7Idx( IGiKbPubAuthorization Authorization,
		IGiKbPubToolSetByTool7IdxKey argKey );


	/**
	 *	Read the derived ToolSet record instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the ToolSet instance to be read.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbPubToolSet pubreadDerived( IGiKbPubAuthorization Authorization,
		Short PKey );

	/**
	 *	Lock the derived ToolSet record instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the ToolSet instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbPubToolSet publockDerived( IGiKbPubAuthorization Authorization,
		Short PKey );

	/**
	 *	Read all ToolSet instances.
	 *
	 *	@param	Authorization	The session authorization information.	
	 *
	 *	@return An array of derived record instances, potentially with 0 elements in the set.
	 */
	public IGiKbPubToolSet[] pubreadPubAllDerived( IGiKbPubAuthorization Authorization );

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
	public IGiKbPubToolSet pubreadDerivedByIdIdx( IGiKbPubAuthorization Authorization,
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
	public IGiKbPubToolSet pubreadDerivedByNameIdx( IGiKbPubAuthorization Authorization,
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
	public IGiKbPubToolSet[] pubreadDerivedByTool0Idx( IGiKbPubAuthorization Authorization,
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
	public IGiKbPubToolSet[] pubreadDerivedByTool1Idx( IGiKbPubAuthorization Authorization,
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
	public IGiKbPubToolSet[] pubreadDerivedByTool2Idx( IGiKbPubAuthorization Authorization,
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
	public IGiKbPubToolSet[] pubreadDerivedByTool3Idx( IGiKbPubAuthorization Authorization,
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
	public IGiKbPubToolSet[] pubreadDerivedByTool4Idx( IGiKbPubAuthorization Authorization,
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
	public IGiKbPubToolSet[] pubreadDerivedByTool5Idx( IGiKbPubAuthorization Authorization,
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
	public IGiKbPubToolSet[] pubreadDerivedByTool6Idx( IGiKbPubAuthorization Authorization,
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
	public IGiKbPubToolSet[] pubreadDerivedByTool7Idx( IGiKbPubAuthorization Authorization,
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
	public IGiKbPubToolSet pubreadRec( IGiKbPubAuthorization Authorization,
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
	public IGiKbPubToolSet publockRec( IGiKbPubAuthorization Authorization,
		Short PKey );

	/**
	 *	Read all the specific ToolSet record instances.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@return All the specific ToolSet instances in the database accessible for the Authorization.
	 */
	public IGiKbPubToolSet[] pubreadAllRec( IGiKbPubAuthorization Authorization );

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
	public IGiKbPubToolSet pubreadRecByIdIdx( IGiKbPubAuthorization Authorization,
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
	public IGiKbPubToolSet pubreadRecByNameIdx( IGiKbPubAuthorization Authorization,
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
	public IGiKbPubToolSet[] pubreadRecByTool0Idx( IGiKbPubAuthorization Authorization,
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
	public IGiKbPubToolSet[] pubreadRecByTool1Idx( IGiKbPubAuthorization Authorization,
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
	public IGiKbPubToolSet[] pubreadRecByTool2Idx( IGiKbPubAuthorization Authorization,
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
	public IGiKbPubToolSet[] pubreadRecByTool3Idx( IGiKbPubAuthorization Authorization,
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
	public IGiKbPubToolSet[] pubreadRecByTool4Idx( IGiKbPubAuthorization Authorization,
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
	public IGiKbPubToolSet[] pubreadRecByTool5Idx( IGiKbPubAuthorization Authorization,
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
	public IGiKbPubToolSet[] pubreadRecByTool6Idx( IGiKbPubAuthorization Authorization,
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
	public IGiKbPubToolSet[] pubreadRecByTool7Idx( IGiKbPubAuthorization Authorization,
		Short ToolId7 );
}
