
// Description: Java JPA Factory interface for SecTentRoleMemb.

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
 *	ISecureSecTentRoleMembFactory interface for SecTentRoleMemb
 */
public interface ISecureSecTentRoleMembFactory extends ISecureProtSecTentRoleMembFactory
{

	/**
	 *	Allocate a primary key for SecTentRoleMemb instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureSecTentRoleMembPKey newPKey();

	/**
	 *	Allocate a protected key for SecTentRoleMemb instances from a private key.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecTentRoleMembPKey asProtected(ISecureSecTentRoleMembPKey src);

	/**
	 *	Allocate a primary history key for SecTentRoleMemb instances.
	 *
	 *	@return	The new instance.
	 */
	ISecureSecTentRoleMembHPKey newHPKey();

	/**
	 *	Allocate a protected primary history key for SecTentRoleMemb instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	ISecureProtSecTentRoleMembHPKey asProtected(ISecureSecTentRoleMembHPKey src);

	/**
	 *	Allocate a TentRoleIdx key over SecTentRoleMemb instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureSecTentRoleMembByTentRoleIdxKey newByTentRoleIdxKey();

	/**
	 *	Allocate a protected TentRoleIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecTentRoleMembByTentRoleIdxKey asProtected(ISecureSecTentRoleMembByTentRoleIdxKey src);

	/**
	 *	Allocate a UserIdx key over SecTentRoleMemb instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureSecTentRoleMembByUserIdxKey newByUserIdxKey();

	/**
	 *	Allocate a protected UserIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecTentRoleMembByUserIdxKey asProtected(ISecureSecTentRoleMembByUserIdxKey src);

	/**
	 *	Allocate a SecTentRoleMemb interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public ISecureSecTentRoleMemb newRec();

	/**
	 *	Allocate a protected SecTentRoleMemb interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecTentRoleMemb asProtected(ISecureSecTentRoleMemb src);

	/**
	 *	Allocate a SecTentRoleMemb history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public ISecureSecTentRoleMembH newHRec();

	/**
	 *	Allocate a protected SecTentRoleMemb history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecTentRoleMembH asProtected(ISecureSecTentRoleMembH src);

}
