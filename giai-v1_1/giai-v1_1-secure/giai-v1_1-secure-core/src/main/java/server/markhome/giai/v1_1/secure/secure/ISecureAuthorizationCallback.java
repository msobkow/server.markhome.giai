// Description: Java 25 Private Authorization Callback Interface.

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
import java.io.*;
import java.net.*;
import java.sql.*;
import java.text.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.giai.v1_1.secure.securepub.ISecurePubAuthorization;
import server.markhome.giai.v1_1.secure.securepub.ISecurePubAuthorizationCallback;
import server.markhome.giai.v1_1.secure.secureprot.ISecureProtAuthorization;
import server.markhome.giai.v1_1.secure.secureprot.ISecureProtAuthorizationCallback;

/*
 *	An ISecureAuthorizationCallback is callback method hook for locating the currently applicable authorization object at runtime.
 */
public interface ISecureAuthorizationCallback extends ISecureProtAuthorizationCallback
{
	/**
	 *	Get the currently effective private authorization to be used for processing on behalf of the user behind the scenes.
	 *
	 *	@return	The currently effective private authorization. May be null if there is no currently active user session, in which case some code uses a default system session or rejects the request.
	 */
	public ISecureAuthorization getEffectiveAuthorization();

	/**
	 *	Get the currently effective protected authorization to be used for processing on behalf of the user behind the scenes.
	 *
	 *	@return	The currently effective protected authorization. May be null if there is no currently active user session, in which case some code uses a default system session or rejects the request.
	 */
	@Override
	public default ISecureProtAuthorization getEffectiveProtAuthorization() {
		return(getEffectiveAuthorization());
	}

	/**
	 *	Get the currently effective public authorization to be used for processing on behalf of the user behind the scenes.
	 *
	 *	@return	The currently effective public authorization. May be null if there is no currently active user session, in which case some code uses a default system session or rejects the request.
	 */
	@Override
	public default ISecurePubAuthorization getEffectivePubAuthorization() {
		return(getEffectiveAuthorization());
	}
}
