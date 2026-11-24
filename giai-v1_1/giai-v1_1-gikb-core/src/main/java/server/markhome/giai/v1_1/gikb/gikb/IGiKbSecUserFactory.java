
// Description: Java JPA Factory interface for SecUser.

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
 *	IGiKbSecUserFactory interface for SecUser
 */
public interface IGiKbSecUserFactory extends IGiKbProtSecUserFactory
{

	/**
	 *	Allocate a primary history key for SecUser instances.
	 *
	 *	@return	The new instance.
	 */
	IGiKbSecUserHPKey newHPKey();

	/**
	 *	Allocate a protected primary history key for SecUser instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IGiKbProtSecUserHPKey asProtected(IGiKbSecUserHPKey src);

	/**
	 *	Allocate a public primary history key for SecUser instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IGiKbPubSecUserHPKey asPublic(IGiKbSecUserHPKey src);

	/**
	 *	Allocate a ULoginIdx key over SecUser instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecUserByULoginIdxKey newByULoginIdxKey();

	/**
	 *	Allocate a protected ULoginIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecUserByULoginIdxKey asProtected(IGiKbSecUserByULoginIdxKey src);

	/**
	 *	Allocate a public ULoginIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecUserByULoginIdxKey asPublic(IGiKbSecUserByULoginIdxKey src);

	/**
	 *	Allocate a EMConfIdx key over SecUser instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecUserByEMConfIdxKey newByEMConfIdxKey();

	/**
	 *	Allocate a protected EMConfIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecUserByEMConfIdxKey asProtected(IGiKbSecUserByEMConfIdxKey src);

	/**
	 *	Allocate a public EMConfIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecUserByEMConfIdxKey asPublic(IGiKbSecUserByEMConfIdxKey src);

	/**
	 *	Allocate a PwdResetIdx key over SecUser instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecUserByPwdResetIdxKey newByPwdResetIdxKey();

	/**
	 *	Allocate a protected PwdResetIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecUserByPwdResetIdxKey asProtected(IGiKbSecUserByPwdResetIdxKey src);

	/**
	 *	Allocate a public PwdResetIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecUserByPwdResetIdxKey asPublic(IGiKbSecUserByPwdResetIdxKey src);

	/**
	 *	Allocate a DefDevIdx key over SecUser instances.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecUserByDefDevIdxKey newByDefDevIdxKey();

	/**
	 *	Allocate a protected DefDevIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecUserByDefDevIdxKey asProtected(IGiKbSecUserByDefDevIdxKey src);

	/**
	 *	Allocate a public DefDevIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecUserByDefDevIdxKey asPublic(IGiKbSecUserByDefDevIdxKey src);

	/**
	 *	Allocate a SecUser interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecUser newRec();

	/**
	 *	Allocate a protected SecUser interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecUser asProtected(IGiKbSecUser src);

	/**
	 *	Allocate a public SecUser interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecUser asPublic(IGiKbSecUser src);

	/**
	 *	Allocate a SecUser history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbSecUserH newHRec();

	/**
	 *	Allocate a protected SecUser history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbProtSecUserH asProtected(IGiKbSecUserH src);

	/**
	 *	Allocate a public SecUser history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IGiKbPubSecUserH asPublic(IGiKbSecUserH src);

}
