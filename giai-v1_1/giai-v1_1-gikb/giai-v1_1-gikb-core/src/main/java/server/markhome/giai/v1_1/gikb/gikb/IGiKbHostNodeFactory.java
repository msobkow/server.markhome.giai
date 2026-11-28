
// Description: Java JPA Factory interface for HostNode.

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
 *	IGiKbHostNodeFactory interface for HostNode
 */
public interface IGiKbHostNodeFactory extends IGiKbProtHostNodeFactory
{

	/**
	 *	Allocate a primary key for HostNode instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbHostNodePKey newPKey();

	/**
	 *	Allocate a protected key for HostNode instances from a private key.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtHostNodePKey asProtected(IGiKbHostNodePKey src);

	/**
	 *	Allocate a public key for HostNode instances from a private key.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubHostNodePKey asPublic(IGiKbHostNodePKey src);

	/**
	 *	Allocate a primary history key for HostNode instances.
	 *
	 *	@return	The new instance.
	 */
	IGiKbHostNodeHPKey newHPKey();

	/**
	 *	Allocate a protected primary history key for HostNode instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IGiKbProtHostNodeHPKey asProtected(IGiKbHostNodeHPKey src);

	/**
	 *	Allocate a public primary history key for HostNode instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IGiKbPubHostNodeHPKey asPublic(IGiKbHostNodeHPKey src);

	/**
	 *	Allocate a ClusterIdx key over HostNode instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbHostNodeByClusterIdxKey newByClusterIdxKey();

	/**
	 *	Allocate a protected ClusterIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtHostNodeByClusterIdxKey asProtected(IGiKbHostNodeByClusterIdxKey src);

	/**
	 *	Allocate a public ClusterIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubHostNodeByClusterIdxKey asPublic(IGiKbHostNodeByClusterIdxKey src);

	/**
	 *	Allocate a UDescrIdx key over HostNode instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbHostNodeByUDescrIdxKey newByUDescrIdxKey();

	/**
	 *	Allocate a protected UDescrIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtHostNodeByUDescrIdxKey asProtected(IGiKbHostNodeByUDescrIdxKey src);

	/**
	 *	Allocate a public UDescrIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubHostNodeByUDescrIdxKey asPublic(IGiKbHostNodeByUDescrIdxKey src);

	/**
	 *	Allocate a HostNameIdx key over HostNode instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbHostNodeByHostNameIdxKey newByHostNameIdxKey();

	/**
	 *	Allocate a protected HostNameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtHostNodeByHostNameIdxKey asProtected(IGiKbHostNodeByHostNameIdxKey src);

	/**
	 *	Allocate a public HostNameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubHostNodeByHostNameIdxKey asPublic(IGiKbHostNodeByHostNameIdxKey src);

	/**
	 *	Allocate a HostNode interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbHostNode newRec();

	/**
	 *	Allocate a protected HostNode interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtHostNode asProtected(IGiKbHostNode src);

	/**
	 *	Allocate a public HostNode interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubHostNode asPublic(IGiKbHostNode src);

	/**
	 *	Allocate a HostNode history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbHostNodeH newHRec();

	/**
	 *	Allocate a protected HostNode history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtHostNodeH asProtected(IGiKbHostNodeH src);

	/**
	 *	Allocate a public HostNode history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubHostNodeH asPublic(IGiKbHostNodeH src);

}
