
// Description: Java JPA Factory interface for MinorVersion.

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

package server.markhome.giai.v1_1.internet.internet;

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

import server.markhome.giai.v1_1.internet.internetprotobj.*;

/*
 *	IInterNetMinorVersionFactory interface for MinorVersion
 */
public interface IInterNetMinorVersionFactory extends IInterNetProtMinorVersionFactory
{

	/**
	 *	Allocate a primary history key for MinorVersion instances.
	 *
	 *	@return	The new instance.
	 */
	IInterNetMinorVersionHPKey newHPKey();

	/**
	 *	Allocate a protected primary history key for MinorVersion instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IInterNetProtMinorVersionHPKey asProtected(IInterNetMinorVersionHPKey src);

	/**
	 *	Allocate a public primary history key for MinorVersion instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IInterNetPubMinorVersionHPKey asPublic(IInterNetMinorVersionHPKey src);

	/**
	 *	Allocate a TenantIdx key over MinorVersion instances.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetMinorVersionByTenantIdxKey newByTenantIdxKey();

	/**
	 *	Allocate a protected TenantIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtMinorVersionByTenantIdxKey asProtected(IInterNetMinorVersionByTenantIdxKey src);

	/**
	 *	Allocate a public TenantIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubMinorVersionByTenantIdxKey asPublic(IInterNetMinorVersionByTenantIdxKey src);

	/**
	 *	Allocate a MajorVerIdx key over MinorVersion instances.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetMinorVersionByMajorVerIdxKey newByMajorVerIdxKey();

	/**
	 *	Allocate a protected MajorVerIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtMinorVersionByMajorVerIdxKey asProtected(IInterNetMinorVersionByMajorVerIdxKey src);

	/**
	 *	Allocate a public MajorVerIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubMinorVersionByMajorVerIdxKey asPublic(IInterNetMinorVersionByMajorVerIdxKey src);

	/**
	 *	Allocate a NameIdx key over MinorVersion instances.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetMinorVersionByNameIdxKey newByNameIdxKey();

	/**
	 *	Allocate a protected NameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtMinorVersionByNameIdxKey asProtected(IInterNetMinorVersionByNameIdxKey src);

	/**
	 *	Allocate a public NameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubMinorVersionByNameIdxKey asPublic(IInterNetMinorVersionByNameIdxKey src);

	/**
	 *	Allocate a MinorVersion interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetMinorVersion newRec();

	/**
	 *	Allocate a protected MinorVersion interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtMinorVersion asProtected(IInterNetMinorVersion src);

	/**
	 *	Allocate a public MinorVersion interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubMinorVersion asPublic(IInterNetMinorVersion src);

	/**
	 *	Allocate a MinorVersion history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetMinorVersionH newHRec();

	/**
	 *	Allocate a protected MinorVersion history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtMinorVersionH asProtected(IInterNetMinorVersionH src);

	/**
	 *	Allocate a public MinorVersion history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubMinorVersionH asPublic(IInterNetMinorVersionH src);

}
