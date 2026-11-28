
// Description: Java Public Factory interface for SecGrpMemb.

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
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;

/*
 *	IGiKbPubSecGrpMembFactory public interface for SecGrpMemb
 */
public interface IGiKbPubSecGrpMembFactory
{

	/**
	 *	Allocate a primary key for SecGrpMemb instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecGrpMembPKey newPubPKey();

	/**
	 *	Allocate a public primary history key for SecGrpMemb instances.
	 *
	 *	@return	The new instance.
	 */
	IGiKbPubSecGrpMembHPKey newPubHPKey();

	/**
	 *	Allocate a public ClusterIdx key over public SecGrpMemb instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecGrpMembByClusterIdxKey newPubByClusterIdxKey();

	/**
	 *	Allocate a public GroupIdx key over public SecGrpMemb instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecGrpMembByGroupIdxKey newPubByGroupIdxKey();

	/**
	 *	Allocate a public UserIdx key over public SecGrpMemb instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecGrpMembByUserIdxKey newPubByUserIdxKey();

	/**
	 *	Allocate a public UUserIdx key over public SecGrpMemb instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecGrpMembByUUserIdxKey newPubByUUserIdxKey();

	/**
	 *	Allocate a public SecGrpMemb interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecGrpMemb newPubRec();

	/**
	 *	Allocate a public SecGrpMemb history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecGrpMembH newPubHRec();

}
