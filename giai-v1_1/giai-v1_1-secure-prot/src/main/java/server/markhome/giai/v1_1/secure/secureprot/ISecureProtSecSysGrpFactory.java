
// Description: Java Protected Factory interface for SecSysGrp.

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
 *	ISecureProtSecSysGrpFactory protected interface for SecSysGrp
 */
public interface ISecureProtSecSysGrpFactory extends ISecurePubSecSysGrpFactory
{

	/**
	 *	Allocate a protected primary history key for SecSysGrp instances.
	 *
	 *	@return	The new instance.
	 */
	ISecureProtSecSysGrpHPKey newProtHPKey();

	/**
	 *	Allocate a public primary history key for SecSysGrp instances from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	ISecurePubSecSysGrpHPKey asPublic(ISecureProtSecSysGrpHPKey src);

	/**
	 *	Allocate a protected UNameIdx key over protected SecSysGrp instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecSysGrpByUNameIdxKey newProtByUNameIdxKey();

	/**
	 *	Allocate a public UNameIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubSecSysGrpByUNameIdxKey asPublic(ISecureProtSecSysGrpByUNameIdxKey src);

	/**
	 *	Allocate a protected SecLevelIdx key over protected SecSysGrp instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecSysGrpBySecLevelIdxKey newProtBySecLevelIdxKey();

	/**
	 *	Allocate a public SecLevelIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubSecSysGrpBySecLevelIdxKey asPublic(ISecureProtSecSysGrpBySecLevelIdxKey src);

	/**
	 *	Allocate a protected SecSysGrp interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecSysGrp newProtRec();

	/**
	 *	Allocate a public SecSysGrp interface from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubSecSysGrp asPublic(ISecureProtSecSysGrp src);

	/**
	 *	Allocate a protected SecSysGrp history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecSysGrpH newProtHRec();

	/**
	 *	Allocate a public SecSysGrp history interface implementation from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubSecSysGrpH asPublic(ISecureProtSecSysGrpH src);

}
