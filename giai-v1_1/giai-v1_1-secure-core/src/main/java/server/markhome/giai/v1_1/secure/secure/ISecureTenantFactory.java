
// Description: Java JPA Factory interface for Tenant.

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
 *	ISecureTenantFactory interface for Tenant
 */
public interface ISecureTenantFactory extends ISecureProtTenantFactory
{

	/**
	 *	Allocate a primary history key for Tenant instances.
	 *
	 *	@return	The new instance.
	 */
	ISecureTenantHPKey newHPKey();

	/**
	 *	Allocate a protected primary history key for Tenant instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	ISecureProtTenantHPKey asProtected(ISecureTenantHPKey src);

	/**
	 *	Allocate a public primary history key for Tenant instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	ISecurePubTenantHPKey asPublic(ISecureTenantHPKey src);

	/**
	 *	Allocate a ClusterIdx key over Tenant instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureTenantByClusterIdxKey newByClusterIdxKey();

	/**
	 *	Allocate a protected ClusterIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtTenantByClusterIdxKey asProtected(ISecureTenantByClusterIdxKey src);

	/**
	 *	Allocate a public ClusterIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubTenantByClusterIdxKey asPublic(ISecureTenantByClusterIdxKey src);

	/**
	 *	Allocate a UNameIdx key over Tenant instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureTenantByUNameIdxKey newByUNameIdxKey();

	/**
	 *	Allocate a protected UNameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtTenantByUNameIdxKey asProtected(ISecureTenantByUNameIdxKey src);

	/**
	 *	Allocate a public UNameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubTenantByUNameIdxKey asPublic(ISecureTenantByUNameIdxKey src);

	/**
	 *	Allocate a Tenant interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public ISecureTenant newRec();

	/**
	 *	Allocate a protected Tenant interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtTenant asProtected(ISecureTenant src);

	/**
	 *	Allocate a public Tenant interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubTenant asPublic(ISecureTenant src);

	/**
	 *	Allocate a Tenant history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public ISecureTenantH newHRec();

	/**
	 *	Allocate a protected Tenant history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtTenantH asProtected(ISecureTenantH src);

	/**
	 *	Allocate a public Tenant history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubTenantH asPublic(ISecureTenantH src);

}
