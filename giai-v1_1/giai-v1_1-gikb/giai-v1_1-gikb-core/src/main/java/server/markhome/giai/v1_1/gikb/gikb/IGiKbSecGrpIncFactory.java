
// Description: Java JPA Factory interface for SecGrpInc.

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
 *	IGiKbSecGrpIncFactory interface for SecGrpInc
 */
public interface IGiKbSecGrpIncFactory extends IGiKbProtSecGrpIncFactory
{

	/**
	 *	Allocate a primary key for SecGrpInc instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecGrpIncPKey newPKey();

	/**
	 *	Allocate a protected key for SecGrpInc instances from a private key.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecGrpIncPKey asProtected(IGiKbSecGrpIncPKey src);

	/**
	 *	Allocate a public key for SecGrpInc instances from a private key.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecGrpIncPKey asPublic(IGiKbSecGrpIncPKey src);

	/**
	 *	Allocate a primary history key for SecGrpInc instances.
	 *
	 *	@return	The new instance.
	 */
	IGiKbSecGrpIncHPKey newHPKey();

	/**
	 *	Allocate a protected primary history key for SecGrpInc instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IGiKbProtSecGrpIncHPKey asProtected(IGiKbSecGrpIncHPKey src);

	/**
	 *	Allocate a public primary history key for SecGrpInc instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IGiKbPubSecGrpIncHPKey asPublic(IGiKbSecGrpIncHPKey src);

	/**
	 *	Allocate a ClusterIdx key over SecGrpInc instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecGrpIncByClusterIdxKey newByClusterIdxKey();

	/**
	 *	Allocate a protected ClusterIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecGrpIncByClusterIdxKey asProtected(IGiKbSecGrpIncByClusterIdxKey src);

	/**
	 *	Allocate a public ClusterIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecGrpIncByClusterIdxKey asPublic(IGiKbSecGrpIncByClusterIdxKey src);

	/**
	 *	Allocate a GroupIdx key over SecGrpInc instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecGrpIncByGroupIdxKey newByGroupIdxKey();

	/**
	 *	Allocate a protected GroupIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecGrpIncByGroupIdxKey asProtected(IGiKbSecGrpIncByGroupIdxKey src);

	/**
	 *	Allocate a public GroupIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecGrpIncByGroupIdxKey asPublic(IGiKbSecGrpIncByGroupIdxKey src);

	/**
	 *	Allocate a IncludeIdx key over SecGrpInc instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecGrpIncByIncludeIdxKey newByIncludeIdxKey();

	/**
	 *	Allocate a protected IncludeIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecGrpIncByIncludeIdxKey asProtected(IGiKbSecGrpIncByIncludeIdxKey src);

	/**
	 *	Allocate a public IncludeIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecGrpIncByIncludeIdxKey asPublic(IGiKbSecGrpIncByIncludeIdxKey src);

	/**
	 *	Allocate a UIncludeIdx key over SecGrpInc instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecGrpIncByUIncludeIdxKey newByUIncludeIdxKey();

	/**
	 *	Allocate a protected UIncludeIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecGrpIncByUIncludeIdxKey asProtected(IGiKbSecGrpIncByUIncludeIdxKey src);

	/**
	 *	Allocate a public UIncludeIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecGrpIncByUIncludeIdxKey asPublic(IGiKbSecGrpIncByUIncludeIdxKey src);

	/**
	 *	Allocate a SecGrpInc interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecGrpInc newRec();

	/**
	 *	Allocate a protected SecGrpInc interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecGrpInc asProtected(IGiKbSecGrpInc src);

	/**
	 *	Allocate a public SecGrpInc interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecGrpInc asPublic(IGiKbSecGrpInc src);

	/**
	 *	Allocate a SecGrpInc history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecGrpIncH newHRec();

	/**
	 *	Allocate a protected SecGrpInc history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecGrpIncH asProtected(IGiKbSecGrpIncH src);

	/**
	 *	Allocate a public SecGrpInc history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecGrpIncH asPublic(IGiKbSecGrpIncH src);

}
