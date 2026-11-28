
// Description: Java 25 protlic DbIO interface for RuleCart.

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
 *	GiKbProtRuleCartTable protlic database interface for RuleCart has CodeVis Public, meaning that any user interface or referencing schema can access it.
 */
public interface IGiKbProtRuleCartTable
extends IGiKbPubRuleCartTable
{
	public static final String TABLE_NAME = "RuleCart";

	/**
	 *	Create the instance in the database, and update the specified record
	 *	with the assigned primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be created.
	 */
	public IGiKbProtRuleCart protcreateRuleCart( IGiKbPubAuthorization Authorization,
		IGiKbProtRuleCart rec );

	/**
	 *	Create the instance in the database, and update the specified record
	 *	with the assigned primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be created.
	 */
	public IGiKbProtRuleCart protcreateRuleCart( IGiKbPubAuthorization Authorization,
		IGiKbPubRuleCart rec );


	/**
	 *	Update the instance in the database, and update the specified record
	 *	with any calculated changes imposed by the associated stored procedure.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be updated
	 */
	public IGiKbProtRuleCart protupdateRuleCart( IGiKbPubAuthorization Authorization,
		IGiKbProtRuleCart rec );

	/**
	 *	Update the instance in the database, and update the specified record
	 *	with any calculated changes imposed by the associated stored procedure.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be updated
	 */
	public IGiKbProtRuleCart protupdateRuleCart( IGiKbPubAuthorization Authorization,
		IGiKbPubRuleCart rec );


	/**
	 *	Delete the instance from the database.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be deleted.
	 */
	public void protdeleteRuleCart( IGiKbPubAuthorization Authorization,
		IGiKbProtRuleCart rec );
	/**
	 *	Delete the RuleCart instance identified by the primary key attributes.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The RuleCart key attribute of the instance generating the id.
	 *
	 *	@param	Id	The RuleCart key attribute of the instance generating the id.
	 */
	public void protdeleteRuleCartByIdIdx( IGiKbPubAuthorization Authorization,
		long argTenantId,
		long argId );
	/**
	 *	Delete the RuleCart instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The primary key identifying the instance to be deleted.
	 */
	public void protdeleteRuleCartByIdIdx( IGiKbPubAuthorization Authorization,
		IGiKbProtRuleCartPKey argKey );
	/**
	 *	Delete the RuleCart instances identified by the key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The RuleCart key attribute of the instance generating the id.
	 */
	public void protdeleteRuleCartByTenantIdx( IGiKbPubAuthorization Authorization,
		long argTenantId );

	/**
	 *	Delete the RuleCart instances identified by the key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteRuleCartByTenantIdx( IGiKbPubAuthorization Authorization,
		IGiKbProtRuleCartByTenantIdxKey argKey );
	/**
	 *	Delete the RuleCart instances identified by the key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteRuleCartByTenantIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubRuleCartByTenantIdxKey argKey );
	/**
	 *	Delete the RuleCart instances identified by the key NameIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The RuleCart key attribute of the instance generating the id.
	 *
	 *	@param	Name	The RuleCart key attribute of the instance generating the id.
	 */
	public void protdeleteRuleCartByNameIdx( IGiKbPubAuthorization Authorization,
		long argTenantId,
		String argName );

	/**
	 *	Delete the RuleCart instances identified by the key NameIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteRuleCartByNameIdx( IGiKbPubAuthorization Authorization,
		IGiKbProtRuleCartByNameIdxKey argKey );
	/**
	 *	Delete the RuleCart instances identified by the key NameIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	public void protdeleteRuleCartByNameIdx( IGiKbPubAuthorization Authorization,
		IGiKbPubRuleCartByNameIdxKey argKey );

	/**
	 *	Delete the instance from the database.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be deleted.
	 */
	public void protdeleteRuleCart( IGiKbPubAuthorization Authorization,
		IGiKbPubRuleCart rec );


	/**
	 *	Read the derived RuleCart record instance by protected primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the RuleCart instance to be read.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbProtRuleCart protreadDerived( IGiKbPubAuthorization Authorization,
		IGiKbProtRuleCartPKey PKey );
	/**
	 *	Read the derived RuleCart record instance by protected primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the RuleCart instance to be read.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbPubRuleCart pubreadDerived( IGiKbPubAuthorization Authorization,
		IGiKbProtRuleCartPKey PKey );

	/**
	 *	Read the derived RuleCart record instance by public primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the RuleCart instance to be read.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbProtRuleCart protreadDerived( IGiKbPubAuthorization Authorization,
		IGiKbPubRuleCartPKey PKey );


	/**
	 *	Read the derived RuleCart record instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbProtRuleCart protreadDerived( IGiKbPubAuthorization Authorization,
		long TenantId,
		long Id );

	/**
	 *	Lock the derived RuleCart record instance by protected primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the RuleCart instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbProtRuleCart protlockDerived( IGiKbPubAuthorization Authorization,
		IGiKbProtRuleCartPKey PKey );
	/**
	 *	Lock the derived RuleCart record instance by protected primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the RuleCart instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbPubRuleCart publockDerived( IGiKbPubAuthorization Authorization,
		IGiKbProtRuleCartPKey PKey );

	/**
	 *	Lock the derived RuleCart record instance by public primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the RuleCart instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbProtRuleCart protlockDerived( IGiKbPubAuthorization Authorization,
		IGiKbPubRuleCartPKey PKey );


	/**
	 *	Read all RuleCart instances.
	 *
	 *	@param	Authorization	The session authorization information.	
	 *
	 *	@return An array of derived record instances, potentially with 0 elements in the set.
	 */
	public IGiKbProtRuleCart[] protreadProtAllDerived( IGiKbPubAuthorization Authorization );

	/**
	 *	Read the derived RuleCart record instance identified by the unique key IdIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The RuleCart key attribute of the instance generating the id.
	 *
	 *	@param	Id	The RuleCart key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbProtRuleCart protreadDerivedByIdIdx( IGiKbPubAuthorization Authorization,
		long TenantId,
		long Id );

	/**
	 *	Read an array of the derived RuleCart record instances identified by the duplicate key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The RuleCart key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	public IGiKbProtRuleCart[] protreadDerivedByTenantIdx( IGiKbPubAuthorization Authorization,
		long TenantId );

	/**
	 *	Read the derived RuleCart record instance identified by the unique key NameIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The RuleCart key attribute of the instance generating the id.
	 *
	 *	@param	Name	The RuleCart key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 */
	public IGiKbProtRuleCart protreadDerivedByNameIdx( IGiKbPubAuthorization Authorization,
		long TenantId,
		String Name );

	/**
	 *	Read the specific RuleCart record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the RuleCart instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtRuleCart protreadRec( IGiKbPubAuthorization Authorization,
		IGiKbProtRuleCartPKey PKey );

	/**
	 *	Read the specific RuleCart record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the RuleCart instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtRuleCart protreadRec( IGiKbPubAuthorization Authorization,
		IGiKbPubRuleCartPKey PKey );

	/**
	 *	Read the specific RuleCart record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the RuleCart instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubRuleCart pubreadRec( IGiKbPubAuthorization Authorization,
		IGiKbProtRuleCartPKey PKey );

	/**
	 *	Read the specific RuleCart record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the RuleCart instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtRuleCart protreadRec( IGiKbPubAuthorization Authorization,
		long TenantId,
		long Id );

	/**
	 *	Lock the specific RuleCart record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the RuleCart instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtRuleCart protlockRec( IGiKbPubAuthorization Authorization,
		IGiKbProtRuleCartPKey PKey );

	/**
	 *	Lock the specific RuleCart record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the RuleCart instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbPubRuleCart publockRec( IGiKbPubAuthorization Authorization,
		IGiKbProtRuleCartPKey PKey );

	/**
	 *	Lock the specific RuleCart record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the RuleCart instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtRuleCart protlockRec( IGiKbPubAuthorization Authorization,
		IGiKbPubRuleCartPKey PKey );

	/**
	 *	Read all the specific RuleCart record instances.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@return All the specific RuleCart instances in the database accessible for the Authorization.
	 */
	public IGiKbProtRuleCart[] protreadAllRec( IGiKbPubAuthorization Authorization );

	/**
	 *	Read the specific RuleCart record instance identified by the unique key IdIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The RuleCart key attribute of the instance generating the id.
	 *
	 *	@param	Id	The RuleCart key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtRuleCart protreadRecByIdIdx( IGiKbPubAuthorization Authorization,
		long TenantId,
		long Id );

	/**
	 *	Read an array of the specific RuleCart record instances identified by the duplicate key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The RuleCart key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtRuleCart[] protreadRecByTenantIdx( IGiKbPubAuthorization Authorization,
		long TenantId );

	/**
	 *	Read the specific RuleCart record instance identified by the unique key NameIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The RuleCart key attribute of the instance generating the id.
	 *
	 *	@param	Name	The RuleCart key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbProtRuleCart protreadRecByNameIdx( IGiKbPubAuthorization Authorization,
		long TenantId,
		String Name );
}
