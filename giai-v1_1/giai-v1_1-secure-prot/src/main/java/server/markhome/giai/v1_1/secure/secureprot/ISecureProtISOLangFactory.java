
// Description: Java Protected Factory interface for ISOLang.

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
 *	ISecureProtISOLangFactory protected interface for ISOLang
 */
public interface ISecureProtISOLangFactory extends ISecurePubISOLangFactory
{

	/**
	 *	Allocate a protected primary history key for ISOLang instances.
	 *
	 *	@return	The new instance.
	 */
	ISecureProtISOLangHPKey newProtHPKey();

	/**
	 *	Allocate a public primary history key for ISOLang instances from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	ISecurePubISOLangHPKey asPublic(ISecureProtISOLangHPKey src);

	/**
	 *	Allocate a protected Code3Idx key over protected ISOLang instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtISOLangByCode3IdxKey newProtByCode3IdxKey();

	/**
	 *	Allocate a public Code3Idx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubISOLangByCode3IdxKey asPublic(ISecureProtISOLangByCode3IdxKey src);

	/**
	 *	Allocate a protected Code2Idx key over protected ISOLang instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtISOLangByCode2IdxKey newProtByCode2IdxKey();

	/**
	 *	Allocate a public Code2Idx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubISOLangByCode2IdxKey asPublic(ISecureProtISOLangByCode2IdxKey src);

	/**
	 *	Allocate a protected ISOLang interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtISOLang newProtRec();

	/**
	 *	Allocate a public ISOLang interface from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubISOLang asPublic(ISecureProtISOLang src);

	/**
	 *	Allocate a protected ISOLang history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtISOLangH newProtHRec();

	/**
	 *	Allocate a public ISOLang history interface implementation from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubISOLangH asPublic(ISecureProtISOLangH src);

}
