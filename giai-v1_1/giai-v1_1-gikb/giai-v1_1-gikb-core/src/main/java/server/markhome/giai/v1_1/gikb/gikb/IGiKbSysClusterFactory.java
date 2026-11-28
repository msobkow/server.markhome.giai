
// Description: Java JPA Factory interface for SysCluster.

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
 *	IGiKbSysClusterFactory interface for SysCluster
 */
public interface IGiKbSysClusterFactory extends IGiKbProtSysClusterFactory
{

	/**
	 *	Allocate a primary history key for SysCluster instances.
	 *
	 *	@return	The new instance.
	 */
	IGiKbSysClusterHPKey newHPKey();

	/**
	 *	Allocate a protected primary history key for SysCluster instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IGiKbProtSysClusterHPKey asProtected(IGiKbSysClusterHPKey src);

	/**
	 *	Allocate a public primary history key for SysCluster instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IGiKbPubSysClusterHPKey asPublic(IGiKbSysClusterHPKey src);

	/**
	 *	Allocate a ClusterIdx key over SysCluster instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSysClusterByClusterIdxKey newByClusterIdxKey();

	/**
	 *	Allocate a protected ClusterIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSysClusterByClusterIdxKey asProtected(IGiKbSysClusterByClusterIdxKey src);

	/**
	 *	Allocate a public ClusterIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSysClusterByClusterIdxKey asPublic(IGiKbSysClusterByClusterIdxKey src);

	/**
	 *	Allocate a SysCluster interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSysCluster newRec();

	/**
	 *	Allocate a protected SysCluster interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSysCluster asProtected(IGiKbSysCluster src);

	/**
	 *	Allocate a public SysCluster interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSysCluster asPublic(IGiKbSysCluster src);

	/**
	 *	Allocate a SysCluster history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSysClusterH newHRec();

	/**
	 *	Allocate a protected SysCluster history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSysClusterH asProtected(IGiKbSysClusterH src);

	/**
	 *	Allocate a public SysCluster history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSysClusterH asPublic(IGiKbSysClusterH src);

}
