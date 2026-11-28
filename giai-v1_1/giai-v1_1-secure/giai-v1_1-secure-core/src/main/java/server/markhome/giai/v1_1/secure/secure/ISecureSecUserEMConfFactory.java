
// Description: Java JPA Factory interface for SecUserEMConf.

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
 *	ISecureSecUserEMConfFactory interface for SecUserEMConf
 */
public interface ISecureSecUserEMConfFactory extends ISecureProtSecUserEMConfFactory
{

	/**
	 *	Allocate a primary history key for SecUserEMConf instances.
	 *
	 *	@return	The new instance.
	 */
	ISecureSecUserEMConfHPKey newHPKey();

	/**
	 *	Allocate a protected primary history key for SecUserEMConf instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	ISecureProtSecUserEMConfHPKey asProtected(ISecureSecUserEMConfHPKey src);

	/**
	 *	Allocate a UUuid6Idx key over SecUserEMConf instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureSecUserEMConfByUUuid6IdxKey newByUUuid6IdxKey();

	/**
	 *	Allocate a protected UUuid6Idx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecUserEMConfByUUuid6IdxKey asProtected(ISecureSecUserEMConfByUUuid6IdxKey src);

	/**
	 *	Allocate a ConfEMAddrIdx key over SecUserEMConf instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureSecUserEMConfByConfEMAddrIdxKey newByConfEMAddrIdxKey();

	/**
	 *	Allocate a protected ConfEMAddrIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecUserEMConfByConfEMAddrIdxKey asProtected(ISecureSecUserEMConfByConfEMAddrIdxKey src);

	/**
	 *	Allocate a SentStampIdx key over SecUserEMConf instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureSecUserEMConfBySentStampIdxKey newBySentStampIdxKey();

	/**
	 *	Allocate a protected SentStampIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecUserEMConfBySentStampIdxKey asProtected(ISecureSecUserEMConfBySentStampIdxKey src);

	/**
	 *	Allocate a NewAcctIdx key over SecUserEMConf instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureSecUserEMConfByNewAcctIdxKey newByNewAcctIdxKey();

	/**
	 *	Allocate a protected NewAcctIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecUserEMConfByNewAcctIdxKey asProtected(ISecureSecUserEMConfByNewAcctIdxKey src);

	/**
	 *	Allocate a SecUserEMConf interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public ISecureSecUserEMConf newRec();

	/**
	 *	Allocate a protected SecUserEMConf interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecUserEMConf asProtected(ISecureSecUserEMConf src);

	/**
	 *	Allocate a SecUserEMConf history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public ISecureSecUserEMConfH newHRec();

	/**
	 *	Allocate a protected SecUserEMConf history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecUserEMConfH asProtected(ISecureSecUserEMConfH src);

}
