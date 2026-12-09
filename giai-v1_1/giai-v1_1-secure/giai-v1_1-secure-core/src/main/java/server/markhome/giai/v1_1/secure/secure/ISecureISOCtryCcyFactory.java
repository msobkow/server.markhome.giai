
// Description: Java JPA Factory interface for ISOCtryCcy.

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
 *	ISecureISOCtryCcyFactory interface for ISOCtryCcy
 */
public interface ISecureISOCtryCcyFactory extends ISecureProtISOCtryCcyFactory
{

	/**
	 *	Allocate a primary key for ISOCtryCcy instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureISOCtryCcyPKey newPKey();

	/**
	 *	Allocate a protected key for ISOCtryCcy instances from a private key.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtISOCtryCcyPKey asProtected(ISecureISOCtryCcyPKey src);

	/**
	 *	Allocate a public key for ISOCtryCcy instances from a private key.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubISOCtryCcyPKey asPublic(ISecureISOCtryCcyPKey src);

	/**
	 *	Allocate a primary history key for ISOCtryCcy instances.
	 *
	 *	@return	The new instance.
	 */
	ISecureISOCtryCcyHPKey newHPKey();

	/**
	 *	Allocate a protected primary history key for ISOCtryCcy instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	ISecureProtISOCtryCcyHPKey asProtected(ISecureISOCtryCcyHPKey src);

	/**
	 *	Allocate a public primary history key for ISOCtryCcy instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	ISecurePubISOCtryCcyHPKey asPublic(ISecureISOCtryCcyHPKey src);

	/**
	 *	Allocate a CtryIdx key over ISOCtryCcy instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureISOCtryCcyByCtryIdxKey newByCtryIdxKey();

	/**
	 *	Allocate a protected CtryIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtISOCtryCcyByCtryIdxKey asProtected(ISecureISOCtryCcyByCtryIdxKey src);

	/**
	 *	Allocate a public CtryIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubISOCtryCcyByCtryIdxKey asPublic(ISecureISOCtryCcyByCtryIdxKey src);

	/**
	 *	Allocate a CcyIdx key over ISOCtryCcy instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureISOCtryCcyByCcyIdxKey newByCcyIdxKey();

	/**
	 *	Allocate a protected CcyIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtISOCtryCcyByCcyIdxKey asProtected(ISecureISOCtryCcyByCcyIdxKey src);

	/**
	 *	Allocate a public CcyIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubISOCtryCcyByCcyIdxKey asPublic(ISecureISOCtryCcyByCcyIdxKey src);

	/**
	 *	Allocate a ISOCtryCcy interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public ISecureISOCtryCcy newRec();

	/**
	 *	Allocate a protected ISOCtryCcy interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtISOCtryCcy asProtected(ISecureISOCtryCcy src);

	/**
	 *	Allocate a public ISOCtryCcy interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubISOCtryCcy asPublic(ISecureISOCtryCcy src);

	/**
	 *	Allocate a ISOCtryCcy history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public ISecureISOCtryCcyH newHRec();

	/**
	 *	Allocate a protected ISOCtryCcy history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtISOCtryCcyH asProtected(ISecureISOCtryCcyH src);

	/**
	 *	Allocate a public ISOCtryCcy history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubISOCtryCcyH asPublic(ISecureISOCtryCcyH src);

}
