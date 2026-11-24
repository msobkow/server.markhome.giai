
// Description: Java JPA Factory interface for SecGrpMemb.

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
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;

import server.markhome.giai.v1_1.gikb.gikbprotobj.*;

/*
 *	IGiKbSecGrpMembFactory interface for SecGrpMemb
 */
public interface IGiKbSecGrpMembFactory extends IGiKbProtSecGrpMembFactory
{

	/**
	 *	Allocate a primary key for SecGrpMemb instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecGrpMembPKey newPKey();

	/**
	 *	Allocate a protected key for SecGrpMemb instances from a private key.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecGrpMembPKey asProtected(IGiKbSecGrpMembPKey src);

	/**
	 *	Allocate a public key for SecGrpMemb instances from a private key.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecGrpMembPKey asPublic(IGiKbSecGrpMembPKey src);

	/**
	 *	Allocate a primary history key for SecGrpMemb instances.
	 *
	 *	@return	The new instance.
	 */
	IGiKbSecGrpMembHPKey newHPKey();

	/**
	 *	Allocate a protected primary history key for SecGrpMemb instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IGiKbProtSecGrpMembHPKey asProtected(IGiKbSecGrpMembHPKey src);

	/**
	 *	Allocate a public primary history key for SecGrpMemb instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IGiKbPubSecGrpMembHPKey asPublic(IGiKbSecGrpMembHPKey src);

	/**
	 *	Allocate a ClusterIdx key over SecGrpMemb instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecGrpMembByClusterIdxKey newByClusterIdxKey();

	/**
	 *	Allocate a protected ClusterIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecGrpMembByClusterIdxKey asProtected(IGiKbSecGrpMembByClusterIdxKey src);

	/**
	 *	Allocate a public ClusterIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecGrpMembByClusterIdxKey asPublic(IGiKbSecGrpMembByClusterIdxKey src);

	/**
	 *	Allocate a GroupIdx key over SecGrpMemb instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecGrpMembByGroupIdxKey newByGroupIdxKey();

	/**
	 *	Allocate a protected GroupIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecGrpMembByGroupIdxKey asProtected(IGiKbSecGrpMembByGroupIdxKey src);

	/**
	 *	Allocate a public GroupIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecGrpMembByGroupIdxKey asPublic(IGiKbSecGrpMembByGroupIdxKey src);

	/**
	 *	Allocate a UserIdx key over SecGrpMemb instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecGrpMembByUserIdxKey newByUserIdxKey();

	/**
	 *	Allocate a protected UserIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecGrpMembByUserIdxKey asProtected(IGiKbSecGrpMembByUserIdxKey src);

	/**
	 *	Allocate a public UserIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecGrpMembByUserIdxKey asPublic(IGiKbSecGrpMembByUserIdxKey src);

	/**
	 *	Allocate a UUserIdx key over SecGrpMemb instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecGrpMembByUUserIdxKey newByUUserIdxKey();

	/**
	 *	Allocate a protected UUserIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecGrpMembByUUserIdxKey asProtected(IGiKbSecGrpMembByUUserIdxKey src);

	/**
	 *	Allocate a public UUserIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecGrpMembByUUserIdxKey asPublic(IGiKbSecGrpMembByUUserIdxKey src);

	/**
	 *	Allocate a SecGrpMemb interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecGrpMemb newRec();

	/**
	 *	Allocate a protected SecGrpMemb interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecGrpMemb asProtected(IGiKbSecGrpMemb src);

	/**
	 *	Allocate a public SecGrpMemb interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecGrpMemb asPublic(IGiKbSecGrpMemb src);

	/**
	 *	Allocate a SecGrpMemb history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecGrpMembH newHRec();

	/**
	 *	Allocate a protected SecGrpMemb history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecGrpMembH asProtected(IGiKbSecGrpMembH src);

	/**
	 *	Allocate a public SecGrpMemb history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecGrpMembH asPublic(IGiKbSecGrpMembH src);

}
