
// Description: Java JPA Factory interface for SubProject.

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
 *	IInterNetSubProjectFactory interface for SubProject
 */
public interface IInterNetSubProjectFactory extends IInterNetProtSubProjectFactory
{

	/**
	 *	Allocate a primary history key for SubProject instances.
	 *
	 *	@return	The new instance.
	 */
	IInterNetSubProjectHPKey newHPKey();

	/**
	 *	Allocate a protected primary history key for SubProject instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IInterNetProtSubProjectHPKey asProtected(IInterNetSubProjectHPKey src);

	/**
	 *	Allocate a public primary history key for SubProject instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IInterNetPubSubProjectHPKey asPublic(IInterNetSubProjectHPKey src);

	/**
	 *	Allocate a TenantIdx key over SubProject instances.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetSubProjectByTenantIdxKey newByTenantIdxKey();

	/**
	 *	Allocate a protected TenantIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtSubProjectByTenantIdxKey asProtected(IInterNetSubProjectByTenantIdxKey src);

	/**
	 *	Allocate a public TenantIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubSubProjectByTenantIdxKey asPublic(IInterNetSubProjectByTenantIdxKey src);

	/**
	 *	Allocate a TopProjectIdx key over SubProject instances.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetSubProjectByTopProjectIdxKey newByTopProjectIdxKey();

	/**
	 *	Allocate a protected TopProjectIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtSubProjectByTopProjectIdxKey asProtected(IInterNetSubProjectByTopProjectIdxKey src);

	/**
	 *	Allocate a public TopProjectIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubSubProjectByTopProjectIdxKey asPublic(IInterNetSubProjectByTopProjectIdxKey src);

	/**
	 *	Allocate a NameIdx key over SubProject instances.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetSubProjectByNameIdxKey newByNameIdxKey();

	/**
	 *	Allocate a protected NameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtSubProjectByNameIdxKey asProtected(IInterNetSubProjectByNameIdxKey src);

	/**
	 *	Allocate a public NameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubSubProjectByNameIdxKey asPublic(IInterNetSubProjectByNameIdxKey src);

	/**
	 *	Allocate a SubProject interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetSubProject newRec();

	/**
	 *	Allocate a protected SubProject interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtSubProject asProtected(IInterNetSubProject src);

	/**
	 *	Allocate a public SubProject interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubSubProject asPublic(IInterNetSubProject src);

	/**
	 *	Allocate a SubProject history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetSubProjectH newHRec();

	/**
	 *	Allocate a protected SubProject history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtSubProjectH asProtected(IInterNetSubProjectH src);

	/**
	 *	Allocate a public SubProject history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubSubProjectH asPublic(IInterNetSubProjectH src);

}
