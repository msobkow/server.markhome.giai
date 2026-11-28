
// Description: Java JPA Factory interface for SecGroup.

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
 *	IGiKbSecGroupFactory interface for SecGroup
 */
public interface IGiKbSecGroupFactory extends IGiKbProtSecGroupFactory
{

	/**
	 *	Allocate a primary key for SecGroup instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecGroupPKey newPKey();

	/**
	 *	Allocate a protected key for SecGroup instances from a private key.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecGroupPKey asProtected(IGiKbSecGroupPKey src);

	/**
	 *	Allocate a public key for SecGroup instances from a private key.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecGroupPKey asPublic(IGiKbSecGroupPKey src);

	/**
	 *	Allocate a primary history key for SecGroup instances.
	 *
	 *	@return	The new instance.
	 */
	IGiKbSecGroupHPKey newHPKey();

	/**
	 *	Allocate a protected primary history key for SecGroup instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IGiKbProtSecGroupHPKey asProtected(IGiKbSecGroupHPKey src);

	/**
	 *	Allocate a public primary history key for SecGroup instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IGiKbPubSecGroupHPKey asPublic(IGiKbSecGroupHPKey src);

	/**
	 *	Allocate a ClusterIdx key over SecGroup instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecGroupByClusterIdxKey newByClusterIdxKey();

	/**
	 *	Allocate a protected ClusterIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecGroupByClusterIdxKey asProtected(IGiKbSecGroupByClusterIdxKey src);

	/**
	 *	Allocate a public ClusterIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecGroupByClusterIdxKey asPublic(IGiKbSecGroupByClusterIdxKey src);

	/**
	 *	Allocate a ClusterVisIdx key over SecGroup instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecGroupByClusterVisIdxKey newByClusterVisIdxKey();

	/**
	 *	Allocate a protected ClusterVisIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecGroupByClusterVisIdxKey asProtected(IGiKbSecGroupByClusterVisIdxKey src);

	/**
	 *	Allocate a public ClusterVisIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecGroupByClusterVisIdxKey asPublic(IGiKbSecGroupByClusterVisIdxKey src);

	/**
	 *	Allocate a UNameIdx key over SecGroup instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecGroupByUNameIdxKey newByUNameIdxKey();

	/**
	 *	Allocate a protected UNameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecGroupByUNameIdxKey asProtected(IGiKbSecGroupByUNameIdxKey src);

	/**
	 *	Allocate a public UNameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecGroupByUNameIdxKey asPublic(IGiKbSecGroupByUNameIdxKey src);

	/**
	 *	Allocate a SecGroup interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecGroup newRec();

	/**
	 *	Allocate a protected SecGroup interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecGroup asProtected(IGiKbSecGroup src);

	/**
	 *	Allocate a public SecGroup interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecGroup asPublic(IGiKbSecGroup src);

	/**
	 *	Allocate a SecGroup history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecGroupH newHRec();

	/**
	 *	Allocate a protected SecGroup history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecGroupH asProtected(IGiKbSecGroupH src);

	/**
	 *	Allocate a public SecGroup history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecGroupH asPublic(IGiKbSecGroupH src);

}
