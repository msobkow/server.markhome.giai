
// Description: Java JPA Factory interface for SecTentRole.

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
 *	ISecureSecTentRoleFactory interface for SecTentRole
 */
public interface ISecureSecTentRoleFactory extends ISecureProtSecTentRoleFactory
{

	/**
	 *	Allocate a primary history key for SecTentRole instances.
	 *
	 *	@return	The new instance.
	 */
	ISecureSecTentRoleHPKey newHPKey();

	/**
	 *	Allocate a protected primary history key for SecTentRole instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	ISecureProtSecTentRoleHPKey asProtected(ISecureSecTentRoleHPKey src);

	/**
	 *	Allocate a TenantIdx key over SecTentRole instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureSecTentRoleByTenantIdxKey newByTenantIdxKey();

	/**
	 *	Allocate a protected TenantIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecTentRoleByTenantIdxKey asProtected(ISecureSecTentRoleByTenantIdxKey src);

	/**
	 *	Allocate a NameIdx key over SecTentRole instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureSecTentRoleByNameIdxKey newByNameIdxKey();

	/**
	 *	Allocate a protected NameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecTentRoleByNameIdxKey asProtected(ISecureSecTentRoleByNameIdxKey src);

	/**
	 *	Allocate a UNameIdx key over SecTentRole instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureSecTentRoleByUNameIdxKey newByUNameIdxKey();

	/**
	 *	Allocate a protected UNameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecTentRoleByUNameIdxKey asProtected(ISecureSecTentRoleByUNameIdxKey src);

	/**
	 *	Allocate a SecTentRole interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public ISecureSecTentRole newRec();

	/**
	 *	Allocate a protected SecTentRole interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecTentRole asProtected(ISecureSecTentRole src);

	/**
	 *	Allocate a SecTentRole history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public ISecureSecTentRoleH newHRec();

	/**
	 *	Allocate a protected SecTentRole history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecTentRoleH asProtected(ISecureSecTentRoleH src);

}
