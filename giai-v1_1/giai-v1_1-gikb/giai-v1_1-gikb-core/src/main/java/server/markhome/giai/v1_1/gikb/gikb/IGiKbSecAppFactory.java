
// Description: Java JPA Factory interface for SecApp.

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
 *	IGiKbSecAppFactory interface for SecApp
 */
public interface IGiKbSecAppFactory extends IGiKbProtSecAppFactory
{

	/**
	 *	Allocate a primary key for SecApp instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecAppPKey newPKey();

	/**
	 *	Allocate a protected key for SecApp instances from a private key.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecAppPKey asProtected(IGiKbSecAppPKey src);

	/**
	 *	Allocate a public key for SecApp instances from a private key.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecAppPKey asPublic(IGiKbSecAppPKey src);

	/**
	 *	Allocate a primary history key for SecApp instances.
	 *
	 *	@return	The new instance.
	 */
	IGiKbSecAppHPKey newHPKey();

	/**
	 *	Allocate a protected primary history key for SecApp instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IGiKbProtSecAppHPKey asProtected(IGiKbSecAppHPKey src);

	/**
	 *	Allocate a public primary history key for SecApp instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IGiKbPubSecAppHPKey asPublic(IGiKbSecAppHPKey src);

	/**
	 *	Allocate a ClusterIdx key over SecApp instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecAppByClusterIdxKey newByClusterIdxKey();

	/**
	 *	Allocate a protected ClusterIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecAppByClusterIdxKey asProtected(IGiKbSecAppByClusterIdxKey src);

	/**
	 *	Allocate a public ClusterIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecAppByClusterIdxKey asPublic(IGiKbSecAppByClusterIdxKey src);

	/**
	 *	Allocate a UJEEMountIdx key over SecApp instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecAppByUJEEMountIdxKey newByUJEEMountIdxKey();

	/**
	 *	Allocate a protected UJEEMountIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecAppByUJEEMountIdxKey asProtected(IGiKbSecAppByUJEEMountIdxKey src);

	/**
	 *	Allocate a public UJEEMountIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecAppByUJEEMountIdxKey asPublic(IGiKbSecAppByUJEEMountIdxKey src);

	/**
	 *	Allocate a SecApp interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecApp newRec();

	/**
	 *	Allocate a protected SecApp interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecApp asProtected(IGiKbSecApp src);

	/**
	 *	Allocate a public SecApp interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecApp asPublic(IGiKbSecApp src);

	/**
	 *	Allocate a SecApp history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecAppH newHRec();

	/**
	 *	Allocate a protected SecApp history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecAppH asProtected(IGiKbSecAppH src);

	/**
	 *	Allocate a public SecApp history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecAppH asPublic(IGiKbSecAppH src);

}
