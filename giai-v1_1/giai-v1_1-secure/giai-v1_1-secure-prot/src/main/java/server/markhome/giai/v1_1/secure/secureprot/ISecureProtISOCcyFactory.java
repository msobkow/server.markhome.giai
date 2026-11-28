
// Description: Java Protected Factory interface for ISOCcy.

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
 *	ISecureProtISOCcyFactory protected interface for ISOCcy
 */
public interface ISecureProtISOCcyFactory extends ISecurePubISOCcyFactory
{

	/**
	 *	Allocate a protected primary history key for ISOCcy instances.
	 *
	 *	@return	The new instance.
	 */
	ISecureProtISOCcyHPKey newProtHPKey();

	/**
	 *	Allocate a public primary history key for ISOCcy instances from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	ISecurePubISOCcyHPKey asPublic(ISecureProtISOCcyHPKey src);

	/**
	 *	Allocate a protected CcyCdIdx key over protected ISOCcy instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtISOCcyByCcyCdIdxKey newProtByCcyCdIdxKey();

	/**
	 *	Allocate a public CcyCdIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubISOCcyByCcyCdIdxKey asPublic(ISecureProtISOCcyByCcyCdIdxKey src);

	/**
	 *	Allocate a protected CcyNmIdx key over protected ISOCcy instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtISOCcyByCcyNmIdxKey newProtByCcyNmIdxKey();

	/**
	 *	Allocate a public CcyNmIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubISOCcyByCcyNmIdxKey asPublic(ISecureProtISOCcyByCcyNmIdxKey src);

	/**
	 *	Allocate a protected ISOCcy interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtISOCcy newProtRec();

	/**
	 *	Allocate a public ISOCcy interface from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubISOCcy asPublic(ISecureProtISOCcy src);

	/**
	 *	Allocate a protected ISOCcy history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtISOCcyH newProtHRec();

	/**
	 *	Allocate a public ISOCcy history interface implementation from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubISOCcyH asPublic(ISecureProtISOCcyH src);

}
