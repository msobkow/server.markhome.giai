
// Description: Java JPA Factory interface for ISOTZone.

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
 *	ISecureISOTZoneFactory interface for ISOTZone
 */
public interface ISecureISOTZoneFactory extends ISecureProtISOTZoneFactory
{

	/**
	 *	Allocate a primary history key for ISOTZone instances.
	 *
	 *	@return	The new instance.
	 */
	ISecureISOTZoneHPKey newHPKey();

	/**
	 *	Allocate a protected primary history key for ISOTZone instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	ISecureProtISOTZoneHPKey asProtected(ISecureISOTZoneHPKey src);

	/**
	 *	Allocate a public primary history key for ISOTZone instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	ISecurePubISOTZoneHPKey asPublic(ISecureISOTZoneHPKey src);

	/**
	 *	Allocate a OffsetIdx key over ISOTZone instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureISOTZoneByOffsetIdxKey newByOffsetIdxKey();

	/**
	 *	Allocate a protected OffsetIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtISOTZoneByOffsetIdxKey asProtected(ISecureISOTZoneByOffsetIdxKey src);

	/**
	 *	Allocate a public OffsetIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubISOTZoneByOffsetIdxKey asPublic(ISecureISOTZoneByOffsetIdxKey src);

	/**
	 *	Allocate a UTZNameIdx key over ISOTZone instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureISOTZoneByUTZNameIdxKey newByUTZNameIdxKey();

	/**
	 *	Allocate a protected UTZNameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtISOTZoneByUTZNameIdxKey asProtected(ISecureISOTZoneByUTZNameIdxKey src);

	/**
	 *	Allocate a public UTZNameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubISOTZoneByUTZNameIdxKey asPublic(ISecureISOTZoneByUTZNameIdxKey src);

	/**
	 *	Allocate a Iso8601Idx key over ISOTZone instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureISOTZoneByIso8601IdxKey newByIso8601IdxKey();

	/**
	 *	Allocate a protected Iso8601Idx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtISOTZoneByIso8601IdxKey asProtected(ISecureISOTZoneByIso8601IdxKey src);

	/**
	 *	Allocate a public Iso8601Idx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubISOTZoneByIso8601IdxKey asPublic(ISecureISOTZoneByIso8601IdxKey src);

	/**
	 *	Allocate a ISOTZone interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public ISecureISOTZone newRec();

	/**
	 *	Allocate a protected ISOTZone interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtISOTZone asProtected(ISecureISOTZone src);

	/**
	 *	Allocate a public ISOTZone interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubISOTZone asPublic(ISecureISOTZone src);

	/**
	 *	Allocate a ISOTZone history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public ISecureISOTZoneH newHRec();

	/**
	 *	Allocate a protected ISOTZone history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtISOTZoneH asProtected(ISecureISOTZoneH src);

	/**
	 *	Allocate a public ISOTZone history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubISOTZoneH asPublic(ISecureISOTZoneH src);

}
