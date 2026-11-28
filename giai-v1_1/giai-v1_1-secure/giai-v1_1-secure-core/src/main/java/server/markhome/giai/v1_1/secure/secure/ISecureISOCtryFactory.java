
// Description: Java JPA Factory interface for ISOCtry.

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
 *	ISecureISOCtryFactory interface for ISOCtry
 */
public interface ISecureISOCtryFactory extends ISecureProtISOCtryFactory
{

	/**
	 *	Allocate a primary history key for ISOCtry instances.
	 *
	 *	@return	The new instance.
	 */
	ISecureISOCtryHPKey newHPKey();

	/**
	 *	Allocate a protected primary history key for ISOCtry instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	ISecureProtISOCtryHPKey asProtected(ISecureISOCtryHPKey src);

	/**
	 *	Allocate a public primary history key for ISOCtry instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	ISecurePubISOCtryHPKey asPublic(ISecureISOCtryHPKey src);

	/**
	 *	Allocate a ISOCodeIdx key over ISOCtry instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureISOCtryByISOCodeIdxKey newByISOCodeIdxKey();

	/**
	 *	Allocate a protected ISOCodeIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtISOCtryByISOCodeIdxKey asProtected(ISecureISOCtryByISOCodeIdxKey src);

	/**
	 *	Allocate a public ISOCodeIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubISOCtryByISOCodeIdxKey asPublic(ISecureISOCtryByISOCodeIdxKey src);

	/**
	 *	Allocate a NameIdx key over ISOCtry instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureISOCtryByNameIdxKey newByNameIdxKey();

	/**
	 *	Allocate a protected NameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtISOCtryByNameIdxKey asProtected(ISecureISOCtryByNameIdxKey src);

	/**
	 *	Allocate a public NameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubISOCtryByNameIdxKey asPublic(ISecureISOCtryByNameIdxKey src);

	/**
	 *	Allocate a ISOCtry interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public ISecureISOCtry newRec();

	/**
	 *	Allocate a protected ISOCtry interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtISOCtry asProtected(ISecureISOCtry src);

	/**
	 *	Allocate a public ISOCtry interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubISOCtry asPublic(ISecureISOCtry src);

	/**
	 *	Allocate a ISOCtry history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public ISecureISOCtryH newHRec();

	/**
	 *	Allocate a protected ISOCtry history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtISOCtryH asProtected(ISecureISOCtryH src);

	/**
	 *	Allocate a public ISOCtry history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubISOCtryH asPublic(ISecureISOCtryH src);

}
