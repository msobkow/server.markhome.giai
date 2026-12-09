
// Description: Java JPA Factory interface for ISOCtry.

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
