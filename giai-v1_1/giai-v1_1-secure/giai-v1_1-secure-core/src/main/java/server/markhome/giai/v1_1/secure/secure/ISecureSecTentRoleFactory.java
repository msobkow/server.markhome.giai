
// Description: Java JPA Factory interface for SecTentRole.

/*
 *	server.markhome.giai.Secure
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation 1.1 Secure - Security Services
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow mark.sobkow@gmail.com
 *	
 *	These files are part of Guided Intelligence Architecture Implementation Security Services.
 *	
 *	Licensed under the Apache License, Version 2.0 (the "License"); you may not use this
 *	file except in compliance with the License.  You may obtain a copy of the License at
 *	
 *	http://www.apache.org/licenses/LICENSE-2.0
 *	
 *	Yorkton Code Fractal Security Services is distributed in the hope that it will be useful,
 *	but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY
 *	or FITNESS FOR A PARTICULAR PURPOSE express or implied unless required by
 *	Canadian Software Standards or International Law or Treaties.
 *	
 *	See the License for the specific language governing permissions and limitations under
 *	the License.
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
