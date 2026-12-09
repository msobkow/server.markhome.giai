
// Description: Java JPA Factory interface for Tld.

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
 *	IInterNetTldFactory interface for Tld
 */
public interface IInterNetTldFactory extends IInterNetProtTldFactory
{

	/**
	 *	Allocate a primary history key for Tld instances.
	 *
	 *	@return	The new instance.
	 */
	IInterNetTldHPKey newHPKey();

	/**
	 *	Allocate a protected primary history key for Tld instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IInterNetProtTldHPKey asProtected(IInterNetTldHPKey src);

	/**
	 *	Allocate a public primary history key for Tld instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IInterNetPubTldHPKey asPublic(IInterNetTldHPKey src);

	/**
	 *	Allocate a TenantIdx key over Tld instances.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetTldByTenantIdxKey newByTenantIdxKey();

	/**
	 *	Allocate a protected TenantIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtTldByTenantIdxKey asProtected(IInterNetTldByTenantIdxKey src);

	/**
	 *	Allocate a public TenantIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubTldByTenantIdxKey asPublic(IInterNetTldByTenantIdxKey src);

	/**
	 *	Allocate a NameIdx key over Tld instances.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetTldByNameIdxKey newByNameIdxKey();

	/**
	 *	Allocate a protected NameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtTldByNameIdxKey asProtected(IInterNetTldByNameIdxKey src);

	/**
	 *	Allocate a public NameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubTldByNameIdxKey asPublic(IInterNetTldByNameIdxKey src);

	/**
	 *	Allocate a Tld interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetTld newRec();

	/**
	 *	Allocate a protected Tld interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtTld asProtected(IInterNetTld src);

	/**
	 *	Allocate a public Tld interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubTld asPublic(IInterNetTld src);

	/**
	 *	Allocate a Tld history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetTldH newHRec();

	/**
	 *	Allocate a protected Tld history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtTldH asProtected(IInterNetTldH src);

	/**
	 *	Allocate a public Tld history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubTldH asPublic(IInterNetTldH src);

}
