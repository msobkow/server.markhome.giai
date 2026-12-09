
// Description: Java JPA Factory interface for TopDomain.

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
 *	IInterNetTopDomainFactory interface for TopDomain
 */
public interface IInterNetTopDomainFactory extends IInterNetProtTopDomainFactory
{

	/**
	 *	Allocate a primary history key for TopDomain instances.
	 *
	 *	@return	The new instance.
	 */
	IInterNetTopDomainHPKey newHPKey();

	/**
	 *	Allocate a protected primary history key for TopDomain instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IInterNetProtTopDomainHPKey asProtected(IInterNetTopDomainHPKey src);

	/**
	 *	Allocate a public primary history key for TopDomain instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IInterNetPubTopDomainHPKey asPublic(IInterNetTopDomainHPKey src);

	/**
	 *	Allocate a TenantIdx key over TopDomain instances.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetTopDomainByTenantIdxKey newByTenantIdxKey();

	/**
	 *	Allocate a protected TenantIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtTopDomainByTenantIdxKey asProtected(IInterNetTopDomainByTenantIdxKey src);

	/**
	 *	Allocate a public TenantIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubTopDomainByTenantIdxKey asPublic(IInterNetTopDomainByTenantIdxKey src);

	/**
	 *	Allocate a TldIdx key over TopDomain instances.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetTopDomainByTldIdxKey newByTldIdxKey();

	/**
	 *	Allocate a protected TldIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtTopDomainByTldIdxKey asProtected(IInterNetTopDomainByTldIdxKey src);

	/**
	 *	Allocate a public TldIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubTopDomainByTldIdxKey asPublic(IInterNetTopDomainByTldIdxKey src);

	/**
	 *	Allocate a NameIdx key over TopDomain instances.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetTopDomainByNameIdxKey newByNameIdxKey();

	/**
	 *	Allocate a protected NameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtTopDomainByNameIdxKey asProtected(IInterNetTopDomainByNameIdxKey src);

	/**
	 *	Allocate a public NameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubTopDomainByNameIdxKey asPublic(IInterNetTopDomainByNameIdxKey src);

	/**
	 *	Allocate a TopDomain interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetTopDomain newRec();

	/**
	 *	Allocate a protected TopDomain interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtTopDomain asProtected(IInterNetTopDomain src);

	/**
	 *	Allocate a public TopDomain interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubTopDomain asPublic(IInterNetTopDomain src);

	/**
	 *	Allocate a TopDomain history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetTopDomainH newHRec();

	/**
	 *	Allocate a protected TopDomain history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtTopDomainH asProtected(IInterNetTopDomainH src);

	/**
	 *	Allocate a public TopDomain history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubTopDomainH asPublic(IInterNetTopDomainH src);

}
