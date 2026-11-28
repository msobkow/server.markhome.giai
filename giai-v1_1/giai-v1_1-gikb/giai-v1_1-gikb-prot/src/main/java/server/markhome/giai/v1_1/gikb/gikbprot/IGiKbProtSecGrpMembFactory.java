
// Description: Java Protected Factory interface for SecGrpMemb.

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
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.giai.v1_1.gikb.gikbpub.*;
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;
import server.markhome.giai.v1_1.gikb.gikbprotobj.*;

/*
 *	IGiKbProtSecGrpMembFactory protected interface for SecGrpMemb
 */
public interface IGiKbProtSecGrpMembFactory extends IGiKbPubSecGrpMembFactory
{

	/**
	 *	Allocate a primary key for SecGrpMemb instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecGrpMembPKey newProtPKey();

	/**
	 *	Allocate a public key for SecGrpMemb instances from a protected key.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecGrpMembPKey asPublic(IGiKbProtSecGrpMembPKey src);

	/**
	 *	Allocate a protected primary history key for SecGrpMemb instances.
	 *
	 *	@return	The new instance.
	 */
	IGiKbProtSecGrpMembHPKey newProtHPKey();

	/**
	 *	Allocate a public primary history key for SecGrpMemb instances from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	IGiKbPubSecGrpMembHPKey asPublic(IGiKbProtSecGrpMembHPKey src);

	/**
	 *	Allocate a protected ClusterIdx key over protected SecGrpMemb instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecGrpMembByClusterIdxKey newProtByClusterIdxKey();

	/**
	 *	Allocate a public ClusterIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecGrpMembByClusterIdxKey asPublic(IGiKbProtSecGrpMembByClusterIdxKey src);

	/**
	 *	Allocate a protected GroupIdx key over protected SecGrpMemb instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecGrpMembByGroupIdxKey newProtByGroupIdxKey();

	/**
	 *	Allocate a public GroupIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecGrpMembByGroupIdxKey asPublic(IGiKbProtSecGrpMembByGroupIdxKey src);

	/**
	 *	Allocate a protected UserIdx key over protected SecGrpMemb instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecGrpMembByUserIdxKey newProtByUserIdxKey();

	/**
	 *	Allocate a public UserIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecGrpMembByUserIdxKey asPublic(IGiKbProtSecGrpMembByUserIdxKey src);

	/**
	 *	Allocate a protected UUserIdx key over protected SecGrpMemb instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecGrpMembByUUserIdxKey newProtByUUserIdxKey();

	/**
	 *	Allocate a public UUserIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecGrpMembByUUserIdxKey asPublic(IGiKbProtSecGrpMembByUUserIdxKey src);

	/**
	 *	Allocate a protected SecGrpMemb interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecGrpMemb newProtRec();

	/**
	 *	Allocate a public SecGrpMemb interface from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecGrpMemb asPublic(IGiKbProtSecGrpMemb src);

	/**
	 *	Allocate a protected SecGrpMemb history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecGrpMembH newProtHRec();

	/**
	 *	Allocate a public SecGrpMemb history interface implementation from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecGrpMembH asPublic(IGiKbProtSecGrpMembH src);

}
