
// Description: Java JPA Factory interface for SecSysRole.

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
 *	ISecureSecSysRoleFactory interface for SecSysRole
 */
public interface ISecureSecSysRoleFactory extends ISecureProtSecSysRoleFactory
{

	/**
	 *	Allocate a primary history key for SecSysRole instances.
	 *
	 *	@return	The new instance.
	 */
	ISecureSecSysRoleHPKey newHPKey();

	/**
	 *	Allocate a protected primary history key for SecSysRole instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	ISecureProtSecSysRoleHPKey asProtected(ISecureSecSysRoleHPKey src);

	/**
	 *	Allocate a public primary history key for SecSysRole instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	ISecurePubSecSysRoleHPKey asPublic(ISecureSecSysRoleHPKey src);

	/**
	 *	Allocate a UNameIdx key over SecSysRole instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureSecSysRoleByUNameIdxKey newByUNameIdxKey();

	/**
	 *	Allocate a protected UNameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecSysRoleByUNameIdxKey asProtected(ISecureSecSysRoleByUNameIdxKey src);

	/**
	 *	Allocate a public UNameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubSecSysRoleByUNameIdxKey asPublic(ISecureSecSysRoleByUNameIdxKey src);

	/**
	 *	Allocate a SecSysRole interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public ISecureSecSysRole newRec();

	/**
	 *	Allocate a protected SecSysRole interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecSysRole asProtected(ISecureSecSysRole src);

	/**
	 *	Allocate a public SecSysRole interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubSecSysRole asPublic(ISecureSecSysRole src);

	/**
	 *	Allocate a SecSysRole history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public ISecureSecSysRoleH newHRec();

	/**
	 *	Allocate a protected SecSysRole history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecSysRoleH asProtected(ISecureSecSysRoleH src);

	/**
	 *	Allocate a public SecSysRole history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubSecSysRoleH asPublic(ISecureSecSysRoleH src);

}
