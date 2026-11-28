
// Description: Java Protected Factory interface for SecUser.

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
 *	ISecureProtSecUserFactory protected interface for SecUser
 */
public interface ISecureProtSecUserFactory extends ISecurePubSecUserFactory
{

	/**
	 *	Allocate a protected primary history key for SecUser instances.
	 *
	 *	@return	The new instance.
	 */
	ISecureProtSecUserHPKey newProtHPKey();

	/**
	 *	Allocate a public primary history key for SecUser instances from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	ISecurePubSecUserHPKey asPublic(ISecureProtSecUserHPKey src);

	/**
	 *	Allocate a protected ULoginIdx key over protected SecUser instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecUserByULoginIdxKey newProtByULoginIdxKey();

	/**
	 *	Allocate a public ULoginIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubSecUserByULoginIdxKey asPublic(ISecureProtSecUserByULoginIdxKey src);

	/**
	 *	Allocate a protected EMAddrIdx key over protected SecUser instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecUserByEMAddrIdxKey newProtByEMAddrIdxKey();

	/**
	 *	Allocate a protected SecUser interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecUser newProtRec();

	/**
	 *	Allocate a public SecUser interface from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubSecUser asPublic(ISecureProtSecUser src);

	/**
	 *	Allocate a protected SecUser history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecUserH newProtHRec();

	/**
	 *	Allocate a public SecUser history interface implementation from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubSecUserH asPublic(ISecureProtSecUserH src);

}
