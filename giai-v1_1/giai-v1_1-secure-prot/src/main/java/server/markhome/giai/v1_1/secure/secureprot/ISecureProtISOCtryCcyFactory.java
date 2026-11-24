
// Description: Java Protected Factory interface for ISOCtryCcy.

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
 *	ISecureProtISOCtryCcyFactory protected interface for ISOCtryCcy
 */
public interface ISecureProtISOCtryCcyFactory extends ISecurePubISOCtryCcyFactory
{

	/**
	 *	Allocate a primary key for ISOCtryCcy instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtISOCtryCcyPKey newProtPKey();

	/**
	 *	Allocate a public key for ISOCtryCcy instances from a protected key.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubISOCtryCcyPKey asPublic(ISecureProtISOCtryCcyPKey src);

	/**
	 *	Allocate a protected primary history key for ISOCtryCcy instances.
	 *
	 *	@return	The new instance.
	 */
	ISecureProtISOCtryCcyHPKey newProtHPKey();

	/**
	 *	Allocate a public primary history key for ISOCtryCcy instances from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	ISecurePubISOCtryCcyHPKey asPublic(ISecureProtISOCtryCcyHPKey src);

	/**
	 *	Allocate a protected CtryIdx key over protected ISOCtryCcy instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtISOCtryCcyByCtryIdxKey newProtByCtryIdxKey();

	/**
	 *	Allocate a public CtryIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubISOCtryCcyByCtryIdxKey asPublic(ISecureProtISOCtryCcyByCtryIdxKey src);

	/**
	 *	Allocate a protected CcyIdx key over protected ISOCtryCcy instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtISOCtryCcyByCcyIdxKey newProtByCcyIdxKey();

	/**
	 *	Allocate a public CcyIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubISOCtryCcyByCcyIdxKey asPublic(ISecureProtISOCtryCcyByCcyIdxKey src);

	/**
	 *	Allocate a protected ISOCtryCcy interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtISOCtryCcy newProtRec();

	/**
	 *	Allocate a public ISOCtryCcy interface from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubISOCtryCcy asPublic(ISecureProtISOCtryCcy src);

	/**
	 *	Allocate a protected ISOCtryCcy history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtISOCtryCcyH newProtHRec();

	/**
	 *	Allocate a public ISOCtryCcy history interface implementation from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubISOCtryCcyH asPublic(ISecureProtISOCtryCcyH src);

}
