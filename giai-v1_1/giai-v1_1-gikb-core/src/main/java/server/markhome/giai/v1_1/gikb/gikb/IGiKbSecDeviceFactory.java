
// Description: Java JPA Factory interface for SecDevice.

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
 *	IGiKbSecDeviceFactory interface for SecDevice
 */
public interface IGiKbSecDeviceFactory extends IGiKbProtSecDeviceFactory
{

	/**
	 *	Allocate a primary key for SecDevice instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecDevicePKey newPKey();

	/**
	 *	Allocate a protected key for SecDevice instances from a private key.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecDevicePKey asProtected(IGiKbSecDevicePKey src);

	/**
	 *	Allocate a public key for SecDevice instances from a private key.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecDevicePKey asPublic(IGiKbSecDevicePKey src);

	/**
	 *	Allocate a primary history key for SecDevice instances.
	 *
	 *	@return	The new instance.
	 */
	IGiKbSecDeviceHPKey newHPKey();

	/**
	 *	Allocate a protected primary history key for SecDevice instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IGiKbProtSecDeviceHPKey asProtected(IGiKbSecDeviceHPKey src);

	/**
	 *	Allocate a public primary history key for SecDevice instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IGiKbPubSecDeviceHPKey asPublic(IGiKbSecDeviceHPKey src);

	/**
	 *	Allocate a NameIdx key over SecDevice instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecDeviceByNameIdxKey newByNameIdxKey();

	/**
	 *	Allocate a protected NameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecDeviceByNameIdxKey asProtected(IGiKbSecDeviceByNameIdxKey src);

	/**
	 *	Allocate a public NameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecDeviceByNameIdxKey asPublic(IGiKbSecDeviceByNameIdxKey src);

	/**
	 *	Allocate a UserIdx key over SecDevice instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecDeviceByUserIdxKey newByUserIdxKey();

	/**
	 *	Allocate a protected UserIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecDeviceByUserIdxKey asProtected(IGiKbSecDeviceByUserIdxKey src);

	/**
	 *	Allocate a public UserIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecDeviceByUserIdxKey asPublic(IGiKbSecDeviceByUserIdxKey src);

	/**
	 *	Allocate a SecDevice interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecDevice newRec();

	/**
	 *	Allocate a protected SecDevice interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecDevice asProtected(IGiKbSecDevice src);

	/**
	 *	Allocate a public SecDevice interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecDevice asPublic(IGiKbSecDevice src);

	/**
	 *	Allocate a SecDevice history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecDeviceH newHRec();

	/**
	 *	Allocate a protected SecDevice history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecDeviceH asProtected(IGiKbSecDeviceH src);

	/**
	 *	Allocate a public SecDevice history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecDeviceH asPublic(IGiKbSecDeviceH src);

}
