
// Description: Java JPA Factory interface for SecClusRole.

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
 *	ISecureSecClusRoleFactory interface for SecClusRole
 */
public interface ISecureSecClusRoleFactory extends ISecureProtSecClusRoleFactory
{

	/**
	 *	Allocate a primary history key for SecClusRole instances.
	 *
	 *	@return	The new instance.
	 */
	ISecureSecClusRoleHPKey newHPKey();

	/**
	 *	Allocate a protected primary history key for SecClusRole instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	ISecureProtSecClusRoleHPKey asProtected(ISecureSecClusRoleHPKey src);

	/**
	 *	Allocate a ClusterIdx key over SecClusRole instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureSecClusRoleByClusterIdxKey newByClusterIdxKey();

	/**
	 *	Allocate a protected ClusterIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecClusRoleByClusterIdxKey asProtected(ISecureSecClusRoleByClusterIdxKey src);

	/**
	 *	Allocate a NameIdx key over SecClusRole instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureSecClusRoleByNameIdxKey newByNameIdxKey();

	/**
	 *	Allocate a protected NameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecClusRoleByNameIdxKey asProtected(ISecureSecClusRoleByNameIdxKey src);

	/**
	 *	Allocate a UNameIdx key over SecClusRole instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureSecClusRoleByUNameIdxKey newByUNameIdxKey();

	/**
	 *	Allocate a protected UNameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecClusRoleByUNameIdxKey asProtected(ISecureSecClusRoleByUNameIdxKey src);

	/**
	 *	Allocate a SecClusRole interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public ISecureSecClusRole newRec();

	/**
	 *	Allocate a protected SecClusRole interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecClusRole asProtected(ISecureSecClusRole src);

	/**
	 *	Allocate a SecClusRole history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public ISecureSecClusRoleH newHRec();

	/**
	 *	Allocate a protected SecClusRole history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecClusRoleH asProtected(ISecureSecClusRoleH src);

}
