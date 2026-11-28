
// Description: Java Protected Factory interface for Tenant.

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

package server.markhome.giai.v1_1.secure.secureprot;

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
import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.secure.secureprotobj.*;

/*
 *	ISecureProtTenantFactory protected interface for Tenant
 */
public interface ISecureProtTenantFactory extends ISecurePubTenantFactory
{

	/**
	 *	Allocate a protected primary history key for Tenant instances.
	 *
	 *	@return	The new instance.
	 */
	ISecureProtTenantHPKey newProtHPKey();

	/**
	 *	Allocate a public primary history key for Tenant instances from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	ISecurePubTenantHPKey asPublic(ISecureProtTenantHPKey src);

	/**
	 *	Allocate a protected ClusterIdx key over protected Tenant instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtTenantByClusterIdxKey newProtByClusterIdxKey();

	/**
	 *	Allocate a public ClusterIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubTenantByClusterIdxKey asPublic(ISecureProtTenantByClusterIdxKey src);

	/**
	 *	Allocate a protected UNameIdx key over protected Tenant instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtTenantByUNameIdxKey newProtByUNameIdxKey();

	/**
	 *	Allocate a public UNameIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubTenantByUNameIdxKey asPublic(ISecureProtTenantByUNameIdxKey src);

	/**
	 *	Allocate a protected Tenant interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtTenant newProtRec();

	/**
	 *	Allocate a public Tenant interface from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubTenant asPublic(ISecureProtTenant src);

	/**
	 *	Allocate a protected Tenant history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtTenantH newProtHRec();

	/**
	 *	Allocate a public Tenant history interface implementation from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubTenantH asPublic(ISecureProtTenantH src);

}
