
// Description: Java JPA Factory interface for SecSysGrpInc.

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
 *	ISecureSecSysGrpIncFactory interface for SecSysGrpInc
 */
public interface ISecureSecSysGrpIncFactory extends ISecureProtSecSysGrpIncFactory
{

	/**
	 *	Allocate a primary key for SecSysGrpInc instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureSecSysGrpIncPKey newPKey();

	/**
	 *	Allocate a protected key for SecSysGrpInc instances from a private key.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecSysGrpIncPKey asProtected(ISecureSecSysGrpIncPKey src);

	/**
	 *	Allocate a primary history key for SecSysGrpInc instances.
	 *
	 *	@return	The new instance.
	 */
	ISecureSecSysGrpIncHPKey newHPKey();

	/**
	 *	Allocate a protected primary history key for SecSysGrpInc instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	ISecureProtSecSysGrpIncHPKey asProtected(ISecureSecSysGrpIncHPKey src);

	/**
	 *	Allocate a SysGrpIdx key over SecSysGrpInc instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureSecSysGrpIncBySysGrpIdxKey newBySysGrpIdxKey();

	/**
	 *	Allocate a protected SysGrpIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecSysGrpIncBySysGrpIdxKey asProtected(ISecureSecSysGrpIncBySysGrpIdxKey src);

	/**
	 *	Allocate a NameIdx key over SecSysGrpInc instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureSecSysGrpIncByNameIdxKey newByNameIdxKey();

	/**
	 *	Allocate a protected NameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecSysGrpIncByNameIdxKey asProtected(ISecureSecSysGrpIncByNameIdxKey src);

	/**
	 *	Allocate a SecSysGrpInc interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public ISecureSecSysGrpInc newRec();

	/**
	 *	Allocate a protected SecSysGrpInc interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecSysGrpInc asProtected(ISecureSecSysGrpInc src);

	/**
	 *	Allocate a SecSysGrpInc history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public ISecureSecSysGrpIncH newHRec();

	/**
	 *	Allocate a protected SecSysGrpInc history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecSysGrpIncH asProtected(ISecureSecSysGrpIncH src);

}
