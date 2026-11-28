
// Description: Java JPA Factory interface for TSecGrpMemb.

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
 *	IGiKbTSecGrpMembFactory interface for TSecGrpMemb
 */
public interface IGiKbTSecGrpMembFactory extends IGiKbProtTSecGrpMembFactory
{

	/**
	 *	Allocate a primary key for TSecGrpMemb instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbTSecGrpMembPKey newPKey();

	/**
	 *	Allocate a protected key for TSecGrpMemb instances from a private key.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtTSecGrpMembPKey asProtected(IGiKbTSecGrpMembPKey src);

	/**
	 *	Allocate a public key for TSecGrpMemb instances from a private key.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubTSecGrpMembPKey asPublic(IGiKbTSecGrpMembPKey src);

	/**
	 *	Allocate a primary history key for TSecGrpMemb instances.
	 *
	 *	@return	The new instance.
	 */
	IGiKbTSecGrpMembHPKey newHPKey();

	/**
	 *	Allocate a protected primary history key for TSecGrpMemb instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IGiKbProtTSecGrpMembHPKey asProtected(IGiKbTSecGrpMembHPKey src);

	/**
	 *	Allocate a public primary history key for TSecGrpMemb instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IGiKbPubTSecGrpMembHPKey asPublic(IGiKbTSecGrpMembHPKey src);

	/**
	 *	Allocate a TenantIdx key over TSecGrpMemb instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbTSecGrpMembByTenantIdxKey newByTenantIdxKey();

	/**
	 *	Allocate a protected TenantIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtTSecGrpMembByTenantIdxKey asProtected(IGiKbTSecGrpMembByTenantIdxKey src);

	/**
	 *	Allocate a public TenantIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubTSecGrpMembByTenantIdxKey asPublic(IGiKbTSecGrpMembByTenantIdxKey src);

	/**
	 *	Allocate a GroupIdx key over TSecGrpMemb instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbTSecGrpMembByGroupIdxKey newByGroupIdxKey();

	/**
	 *	Allocate a protected GroupIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtTSecGrpMembByGroupIdxKey asProtected(IGiKbTSecGrpMembByGroupIdxKey src);

	/**
	 *	Allocate a public GroupIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubTSecGrpMembByGroupIdxKey asPublic(IGiKbTSecGrpMembByGroupIdxKey src);

	/**
	 *	Allocate a UserIdx key over TSecGrpMemb instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbTSecGrpMembByUserIdxKey newByUserIdxKey();

	/**
	 *	Allocate a protected UserIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtTSecGrpMembByUserIdxKey asProtected(IGiKbTSecGrpMembByUserIdxKey src);

	/**
	 *	Allocate a public UserIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubTSecGrpMembByUserIdxKey asPublic(IGiKbTSecGrpMembByUserIdxKey src);

	/**
	 *	Allocate a UUserIdx key over TSecGrpMemb instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbTSecGrpMembByUUserIdxKey newByUUserIdxKey();

	/**
	 *	Allocate a protected UUserIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtTSecGrpMembByUUserIdxKey asProtected(IGiKbTSecGrpMembByUUserIdxKey src);

	/**
	 *	Allocate a public UUserIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubTSecGrpMembByUUserIdxKey asPublic(IGiKbTSecGrpMembByUUserIdxKey src);

	/**
	 *	Allocate a TSecGrpMemb interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbTSecGrpMemb newRec();

	/**
	 *	Allocate a protected TSecGrpMemb interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtTSecGrpMemb asProtected(IGiKbTSecGrpMemb src);

	/**
	 *	Allocate a public TSecGrpMemb interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubTSecGrpMemb asPublic(IGiKbTSecGrpMemb src);

	/**
	 *	Allocate a TSecGrpMemb history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbTSecGrpMembH newHRec();

	/**
	 *	Allocate a protected TSecGrpMemb history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtTSecGrpMembH asProtected(IGiKbTSecGrpMembH src);

	/**
	 *	Allocate a public TSecGrpMemb history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubTSecGrpMembH asPublic(IGiKbTSecGrpMembH src);

}
