
// Description: Java JPA Factory interface for SecSysRoleMemb.

/*
 *	com.tournamenthouse.mms.MovMemSys
 *
 *	Copyright (c) 2021-2027 Robert Pomedli rpomedli@tournamenthouse.com
 *	
 *	Tournamenthouse International Movement Memory System (MMS) 1.1
 *	
 *	This file and related directories are part of The Tournamenthouse International
 *	Movement Memory System, Version 1.1.
 *	
 *	This file and related directories consist of proprietary software copyright
 *	and owned by Robert Pomedli of Tournamenthouse.com headquartered in Orleans,
 *	Ontario, Canada, and produced in accordance with Canadian Legal requirements.
 *	
 *	All rights reserved. You may not possess, review, reference, or use this
 *	file or the subdirectories below unless authorized in writing by Robert Pomedli.
 *	
 *	Unless required by applicable law or agreed to in writing, software
 *	distributed under the License is distributed on an "AS IS" BASIS,
 *	WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied,
 *	unless required by the Canadian Legal System or international Treaties that
 *	Canada has signed on to.
 *	
 *	See the License for the specific language governing permissions and
 *	limitations under the License.
 *	
 *	This project incorporates and requires the giai-core 1.1 services from Mark
 *	Stephen Sobkow's projects:
 *	
 *		git clone git://github.com/msobkow/server.markhome.giai.giai-core.git
 *	
 *	Tournamenthouse International and Robert Pomedli are granted a Commercial Distribution
 *	License for giai-core by Mark Stephen Sobkow effective 2026-12-01T00:00:00Z as described
 *	by the sample license included with this project source, allowing them to distribute
 *	modified versions of the giai-core source code if they so require.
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
 *	ISecureSecSysRoleMembFactory interface for SecSysRoleMemb
 */
public interface ISecureSecSysRoleMembFactory extends ISecureProtSecSysRoleMembFactory
{

	/**
	 *	Allocate a primary key for SecSysRoleMemb instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureSecSysRoleMembPKey newPKey();

	/**
	 *	Allocate a protected key for SecSysRoleMemb instances from a private key.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecSysRoleMembPKey asProtected(ISecureSecSysRoleMembPKey src);

	/**
	 *	Allocate a primary history key for SecSysRoleMemb instances.
	 *
	 *	@return	The new instance.
	 */
	ISecureSecSysRoleMembHPKey newHPKey();

	/**
	 *	Allocate a protected primary history key for SecSysRoleMemb instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	ISecureProtSecSysRoleMembHPKey asProtected(ISecureSecSysRoleMembHPKey src);

	/**
	 *	Allocate a SysRoleIdx key over SecSysRoleMemb instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureSecSysRoleMembBySysRoleIdxKey newBySysRoleIdxKey();

	/**
	 *	Allocate a protected SysRoleIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecSysRoleMembBySysRoleIdxKey asProtected(ISecureSecSysRoleMembBySysRoleIdxKey src);

	/**
	 *	Allocate a LoginIdx key over SecSysRoleMemb instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureSecSysRoleMembByLoginIdxKey newByLoginIdxKey();

	/**
	 *	Allocate a protected LoginIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecSysRoleMembByLoginIdxKey asProtected(ISecureSecSysRoleMembByLoginIdxKey src);

	/**
	 *	Allocate a SecSysRoleMemb interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public ISecureSecSysRoleMemb newRec();

	/**
	 *	Allocate a protected SecSysRoleMemb interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecSysRoleMemb asProtected(ISecureSecSysRoleMemb src);

	/**
	 *	Allocate a SecSysRoleMemb history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public ISecureSecSysRoleMembH newHRec();

	/**
	 *	Allocate a protected SecSysRoleMemb history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecSysRoleMembH asProtected(ISecureSecSysRoleMembH src);

}
