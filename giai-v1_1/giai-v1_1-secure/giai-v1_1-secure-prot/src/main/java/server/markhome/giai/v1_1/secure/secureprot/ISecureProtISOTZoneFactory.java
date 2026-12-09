
// Description: Java Protected Factory interface for ISOTZone.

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
import server.markhome.giai.v1_1.internet.internetpub.*;
import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.secure.secureprotobj.*;

/*
 *	ISecureProtISOTZoneFactory protected interface for ISOTZone
 */
public interface ISecureProtISOTZoneFactory extends ISecurePubISOTZoneFactory
{

	/**
	 *	Allocate a protected primary history key for ISOTZone instances.
	 *
	 *	@return	The new instance.
	 */
	ISecureProtISOTZoneHPKey newProtHPKey();

	/**
	 *	Allocate a public primary history key for ISOTZone instances from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	ISecurePubISOTZoneHPKey asPublic(ISecureProtISOTZoneHPKey src);

	/**
	 *	Allocate a protected OffsetIdx key over protected ISOTZone instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtISOTZoneByOffsetIdxKey newProtByOffsetIdxKey();

	/**
	 *	Allocate a public OffsetIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubISOTZoneByOffsetIdxKey asPublic(ISecureProtISOTZoneByOffsetIdxKey src);

	/**
	 *	Allocate a protected UTZNameIdx key over protected ISOTZone instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtISOTZoneByUTZNameIdxKey newProtByUTZNameIdxKey();

	/**
	 *	Allocate a public UTZNameIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubISOTZoneByUTZNameIdxKey asPublic(ISecureProtISOTZoneByUTZNameIdxKey src);

	/**
	 *	Allocate a protected Iso8601Idx key over protected ISOTZone instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtISOTZoneByIso8601IdxKey newProtByIso8601IdxKey();

	/**
	 *	Allocate a public Iso8601Idx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubISOTZoneByIso8601IdxKey asPublic(ISecureProtISOTZoneByIso8601IdxKey src);

	/**
	 *	Allocate a protected ISOTZone interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtISOTZone newProtRec();

	/**
	 *	Allocate a public ISOTZone interface from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubISOTZone asPublic(ISecureProtISOTZone src);

	/**
	 *	Allocate a protected ISOTZone history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtISOTZoneH newProtHRec();

	/**
	 *	Allocate a public ISOTZone history interface implementation from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubISOTZoneH asPublic(ISecureProtISOTZoneH src);

}
