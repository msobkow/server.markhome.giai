
// Description: Java JPA Factory interface for SecSession.

/*
 *	com.tournamenthouse.mms.MovMemSys
 *
 *	Copyright (c) 2021-2027 Robert Pomedli rpomedli@tournamenthouse.com
 *	
 *	Tournamenthouse International Movement Memory System (MMS) 1.1
 *	
 *	This file and related directories are part of The Tournamenthouse International
 *	Movement Memory System, Version 1.1.
 *	
 *	This file and related directories consist of proprietary software copyright
 *	and owned by Robert Pomedli of Tournamenthouse.com headquartered in Orleans,
 *	Ontario, Canada, and produced in accordance with Canadian Legal requirements.
 *	
 *	All rights reserved. You may not possess, review, reference, or use this
 *	file or the subdirectories below unless authorized in writing by Robert Pomedli.
 *	
 *	Unless required by applicable law or agreed to in writing, software
 *	distributed under the License is distributed on an "AS IS" BASIS,
 *	WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied,
 *	unless required by the Canadian Legal System or international Treaties that
 *	Canada has signed on to.
 *	
 *	See the License for the specific language governing permissions and
 *	limitations under the License.
 *	
 *	This project incorporates and requires the giai-core 1.1 services from Mark
 *	Stephen Sobkow's projects:
 *	
 *		git clone git://github.com/msobkow/server.markhome.giai.giai-core.git
 *	
 *	Tournamenthouse International and Robert Pomedli are granted a Commercial Distribution
 *	License for giai-core by Mark Stephen Sobkow effective 2026-12-01T00:00:00Z as described
 *	by the sample license included with this project source, allowing them to distribute
 *	modified versions of the giai-core source code if they so require.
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
 *	ISecureSecSessionFactory interface for SecSession
 */
public interface ISecureSecSessionFactory extends ISecureProtSecSessionFactory
{

	/**
	 *	Allocate a primary history key for SecSession instances.
	 *
	 *	@return	The new instance.
	 */
	ISecureSecSessionHPKey newHPKey();

	/**
	 *	Allocate a protected primary history key for SecSession instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	ISecureProtSecSessionHPKey asProtected(ISecureSecSessionHPKey src);

	/**
	 *	Allocate a public primary history key for SecSession instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	ISecurePubSecSessionHPKey asPublic(ISecureSecSessionHPKey src);

	/**
	 *	Allocate a SecUserIdx key over SecSession instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureSecSessionBySecUserIdxKey newBySecUserIdxKey();

	/**
	 *	Allocate a protected SecUserIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecSessionBySecUserIdxKey asProtected(ISecureSecSessionBySecUserIdxKey src);

	/**
	 *	Allocate a public SecUserIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubSecSessionBySecUserIdxKey asPublic(ISecureSecSessionBySecUserIdxKey src);

	/**
	 *	Allocate a StartIdx key over SecSession instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureSecSessionByStartIdxKey newByStartIdxKey();

	/**
	 *	Allocate a protected StartIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecSessionByStartIdxKey asProtected(ISecureSecSessionByStartIdxKey src);

	/**
	 *	Allocate a public StartIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubSecSessionByStartIdxKey asPublic(ISecureSecSessionByStartIdxKey src);

	/**
	 *	Allocate a FinishIdx key over SecSession instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureSecSessionByFinishIdxKey newByFinishIdxKey();

	/**
	 *	Allocate a protected FinishIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecSessionByFinishIdxKey asProtected(ISecureSecSessionByFinishIdxKey src);

	/**
	 *	Allocate a public FinishIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubSecSessionByFinishIdxKey asPublic(ISecureSecSessionByFinishIdxKey src);

	/**
	 *	Allocate a SecProxyIdx key over SecSession instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureSecSessionBySecProxyIdxKey newBySecProxyIdxKey();

	/**
	 *	Allocate a protected SecProxyIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecSessionBySecProxyIdxKey asProtected(ISecureSecSessionBySecProxyIdxKey src);

	/**
	 *	Allocate a SecSession interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public ISecureSecSession newRec();

	/**
	 *	Allocate a protected SecSession interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecSession asProtected(ISecureSecSession src);

	/**
	 *	Allocate a public SecSession interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubSecSession asPublic(ISecureSecSession src);

	/**
	 *	Allocate a SecSession history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public ISecureSecSessionH newHRec();

	/**
	 *	Allocate a protected SecSession history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtSecSessionH asProtected(ISecureSecSessionH src);

	/**
	 *	Allocate a public SecSession history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubSecSessionH asPublic(ISecureSecSessionH src);

}
