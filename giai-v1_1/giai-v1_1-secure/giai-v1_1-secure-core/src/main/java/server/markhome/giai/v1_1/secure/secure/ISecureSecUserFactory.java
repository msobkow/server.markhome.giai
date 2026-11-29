
// Description: Java JPA Factory interface for SecUser.

/*
 *	server.markhome.giai.BusModel
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model
 *	
 *	Copyright 2016-2027 Mark Stephen Sobkow
 *	
 *	This file is part of the Yorkton Code Fractal Business Model.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model
 *	is available under dual commercial license from Mark Stephen Sobkow, or under the terms
 *	of the GNU General Public License, Version 3 or later with classpath exception.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model is
 *	free software: you can redistribute it and/or modify it under the terms of the GNU General
 *	Public License as published by the Free Software Foundation, either version 3 of the License, or
 *	(at your option) any later version.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model is
 *	distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY; without even
 *	the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE express or
 *	implied unless required by Canadian Software Standards or International Law and Treaties.
 *	
 *	You should have received a copy of the GNU General Public License along with
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model.
 *	If not, see https://www.gnu.org/licenses/.
 *	
 *	If you wish to modify and use this code without publishing your changes, or integrate
 *	it with proprietary code, please contact Mark Stephen Sobkow for a commercial license
 *	at mark.sobkow@gmail.com
 *	
 */

package server.markhome.giai.v1_1.secure.secure;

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

import server.markhome.giai.v1_1.secure.secureprotobj.*;

/*
 *	ISecureSecUserFactory interface for SecUser
 */
public interface ISecureSecUserFactory extends ISecureProtSecUserFactory
{

	/**
	 *	Allocate a primary history key for SecUser instances.
	 *
	 *	@return	The new instance.
	 */
	ISecureSecUserHPKey newHPKey();

	/**
	 *	Allocate a protected primary history key for SecUser instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	ISecureProtSecUserHPKey asProtected(ISecureSecUserHPKey src);

	/**
	 *	Allocate a public primary history key for SecUser instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	ISecurePubSecUserHPKey asPublic(ISecureSecUserHPKey src);

	/**
	 *	Allocate a ULoginIdx key over SecUser instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureSecUserByULoginIdxKey newByULoginIdxKey();

	/**
	 *	Allocate a protected ULoginIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecUserByULoginIdxKey asProtected(ISecureSecUserByULoginIdxKey src);

	/**
	 *	Allocate a public ULoginIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubSecUserByULoginIdxKey asPublic(ISecureSecUserByULoginIdxKey src);

	/**
	 *	Allocate a EMAddrIdx key over SecUser instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureSecUserByEMAddrIdxKey newByEMAddrIdxKey();

	/**
	 *	Allocate a protected EMAddrIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecUserByEMAddrIdxKey asProtected(ISecureSecUserByEMAddrIdxKey src);

	/**
	 *	Allocate a SecUser interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public ISecureSecUser newRec();

	/**
	 *	Allocate a protected SecUser interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecUser asProtected(ISecureSecUser src);

	/**
	 *	Allocate a public SecUser interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubSecUser asPublic(ISecureSecUser src);

	/**
	 *	Allocate a SecUser history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public ISecureSecUserH newHRec();

	/**
	 *	Allocate a protected SecUser history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecUserH asProtected(ISecureSecUserH src);

	/**
	 *	Allocate a public SecUser history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubSecUserH asPublic(ISecureSecUserH src);

}
