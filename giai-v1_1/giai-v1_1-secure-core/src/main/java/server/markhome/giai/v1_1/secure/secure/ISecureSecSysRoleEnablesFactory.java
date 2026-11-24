
// Description: Java JPA Factory interface for SecSysRoleEnables.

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
 *	ISecureSecSysRoleEnablesFactory interface for SecSysRoleEnables
 */
public interface ISecureSecSysRoleEnablesFactory extends ISecureProtSecSysRoleEnablesFactory
{

	/**
	 *	Allocate a primary key for SecSysRoleEnables instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureSecSysRoleEnablesPKey newPKey();

	/**
	 *	Allocate a protected key for SecSysRoleEnables instances from a private key.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecSysRoleEnablesPKey asProtected(ISecureSecSysRoleEnablesPKey src);

	/**
	 *	Allocate a primary history key for SecSysRoleEnables instances.
	 *
	 *	@return	The new instance.
	 */
	ISecureSecSysRoleEnablesHPKey newHPKey();

	/**
	 *	Allocate a protected primary history key for SecSysRoleEnables instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	ISecureProtSecSysRoleEnablesHPKey asProtected(ISecureSecSysRoleEnablesHPKey src);

	/**
	 *	Allocate a SysRoleIdx key over SecSysRoleEnables instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureSecSysRoleEnablesBySysRoleIdxKey newBySysRoleIdxKey();

	/**
	 *	Allocate a protected SysRoleIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecSysRoleEnablesBySysRoleIdxKey asProtected(ISecureSecSysRoleEnablesBySysRoleIdxKey src);

	/**
	 *	Allocate a NameIdx key over SecSysRoleEnables instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureSecSysRoleEnablesByNameIdxKey newByNameIdxKey();

	/**
	 *	Allocate a protected NameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecSysRoleEnablesByNameIdxKey asProtected(ISecureSecSysRoleEnablesByNameIdxKey src);

	/**
	 *	Allocate a SecSysRoleEnables interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public ISecureSecSysRoleEnables newRec();

	/**
	 *	Allocate a protected SecSysRoleEnables interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecSysRoleEnables asProtected(ISecureSecSysRoleEnables src);

	/**
	 *	Allocate a SecSysRoleEnables history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public ISecureSecSysRoleEnablesH newHRec();

	/**
	 *	Allocate a protected SecSysRoleEnables history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecSysRoleEnablesH asProtected(ISecureSecSysRoleEnablesH src);

}
