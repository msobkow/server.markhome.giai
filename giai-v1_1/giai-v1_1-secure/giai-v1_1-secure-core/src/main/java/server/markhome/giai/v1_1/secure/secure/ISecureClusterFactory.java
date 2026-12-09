
// Description: Java JPA Factory interface for Cluster.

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
 *	ISecureClusterFactory interface for Cluster
 */
public interface ISecureClusterFactory extends ISecureProtClusterFactory
{

	/**
	 *	Allocate a primary history key for Cluster instances.
	 *
	 *	@return	The new instance.
	 */
	ISecureClusterHPKey newHPKey();

	/**
	 *	Allocate a protected primary history key for Cluster instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	ISecureProtClusterHPKey asProtected(ISecureClusterHPKey src);

	/**
	 *	Allocate a public primary history key for Cluster instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	ISecurePubClusterHPKey asPublic(ISecureClusterHPKey src);

	/**
	 *	Allocate a UDomNameIdx key over Cluster instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureClusterByUDomNameIdxKey newByUDomNameIdxKey();

	/**
	 *	Allocate a protected UDomNameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtClusterByUDomNameIdxKey asProtected(ISecureClusterByUDomNameIdxKey src);

	/**
	 *	Allocate a public UDomNameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubClusterByUDomNameIdxKey asPublic(ISecureClusterByUDomNameIdxKey src);

	/**
	 *	Allocate a UDescrIdx key over Cluster instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecureClusterByUDescrIdxKey newByUDescrIdxKey();

	/**
	 *	Allocate a protected UDescrIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtClusterByUDescrIdxKey asProtected(ISecureClusterByUDescrIdxKey src);

	/**
	 *	Allocate a public UDescrIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubClusterByUDescrIdxKey asPublic(ISecureClusterByUDescrIdxKey src);

	/**
	 *	Allocate a Cluster interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public ISecureCluster newRec();

	/**
	 *	Allocate a protected Cluster interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtCluster asProtected(ISecureCluster src);

	/**
	 *	Allocate a public Cluster interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubCluster asPublic(ISecureCluster src);

	/**
	 *	Allocate a Cluster history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public ISecureClusterH newHRec();

	/**
	 *	Allocate a protected Cluster history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecureProtClusterH asProtected(ISecureClusterH src);

	/**
	 *	Allocate a public Cluster history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubClusterH asPublic(ISecureClusterH src);

}
