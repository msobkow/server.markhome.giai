
// Description: Java JPA Factory interface for SecSysGrp.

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
 *	ISecureSecSysGrpFactory interface for SecSysGrp
 */
public interface ISecureSecSysGrpFactory extends ISecureProtSecSysGrpFactory
{

	/**
	 *	Allocate a primary history key for SecSysGrp instances.
	 *
	 *	@return	The new instance.
	 */
	ISecureSecSysGrpHPKey newHPKey();

	/**
	 *	Allocate a protected primary history key for SecSysGrp instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	ISecureProtSecSysGrpHPKey asProtected(ISecureSecSysGrpHPKey src);

	/**
	 *	Allocate a public primary history key for SecSysGrp instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	ISecurePubSecSysGrpHPKey asPublic(ISecureSecSysGrpHPKey src);

	/**
	 *	Allocate a UNameIdx key over SecSysGrp instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureSecSysGrpByUNameIdxKey newByUNameIdxKey();

	/**
	 *	Allocate a protected UNameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecSysGrpByUNameIdxKey asProtected(ISecureSecSysGrpByUNameIdxKey src);

	/**
	 *	Allocate a public UNameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubSecSysGrpByUNameIdxKey asPublic(ISecureSecSysGrpByUNameIdxKey src);

	/**
	 *	Allocate a SecLevelIdx key over SecSysGrp instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureSecSysGrpBySecLevelIdxKey newBySecLevelIdxKey();

	/**
	 *	Allocate a protected SecLevelIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecSysGrpBySecLevelIdxKey asProtected(ISecureSecSysGrpBySecLevelIdxKey src);

	/**
	 *	Allocate a public SecLevelIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubSecSysGrpBySecLevelIdxKey asPublic(ISecureSecSysGrpBySecLevelIdxKey src);

	/**
	 *	Allocate a SecSysGrp interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public ISecureSecSysGrp newRec();

	/**
	 *	Allocate a protected SecSysGrp interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecSysGrp asProtected(ISecureSecSysGrp src);

	/**
	 *	Allocate a public SecSysGrp interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubSecSysGrp asPublic(ISecureSecSysGrp src);

	/**
	 *	Allocate a SecSysGrp history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public ISecureSecSysGrpH newHRec();

	/**
	 *	Allocate a protected SecSysGrp history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecSysGrpH asProtected(ISecureSecSysGrpH src);

	/**
	 *	Allocate a public SecSysGrp history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubSecSysGrpH asPublic(ISecureSecSysGrpH src);

}
