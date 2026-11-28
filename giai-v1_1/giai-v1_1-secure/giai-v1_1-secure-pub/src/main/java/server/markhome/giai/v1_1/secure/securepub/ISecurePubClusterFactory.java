
// Description: Java Public Factory interface for Cluster.

/*
 *	server.markhome.giai.Secure
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation 1.1 Secure - Security Services
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow mark.sobkow@gmail.com
 *	
 *	These files are part of Guided Intelligence Architecture Implementation Security Services.
 *	
 *	Licensed under the Apache License, Version 2.0 (the "License"); you may not use this
 *	file except in compliance with the License.  You may obtain a copy of the License at
 *	
 *	http://www.apache.org/licenses/LICENSE-2.0
 *	
 *	Yorkton Code Fractal Security Services is distributed in the hope that it will be useful,
 *	but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY
 *	or FITNESS FOR A PARTICULAR PURPOSE express or implied unless required by
 *	Canadian Software Standards or International Law or Treaties.
 *	
 *	See the License for the specific language governing permissions and limitations under
 *	the License.
 *	
 */

package server.markhome.giai.v1_1.secure.securepub;

import java.lang.reflect.*;
import java.net.*;
import java.rmi.*;
import java.sql.*;
import java.text.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;

/*
 *	ISecurePubClusterFactory public interface for Cluster
 */
public interface ISecurePubClusterFactory
{

	/**
	 *	Allocate a public primary history key for Cluster instances.
	 *
	 *	@return	The new instance.
	 */
	ISecurePubClusterHPKey newPubHPKey();

	/**
	 *	Allocate a public UDomNameIdx key over public Cluster instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubClusterByUDomNameIdxKey newPubByUDomNameIdxKey();

	/**
	 *	Allocate a public UDescrIdx key over public Cluster instances.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubClusterByUDescrIdxKey newPubByUDescrIdxKey();

	/**
	 *	Allocate a public Cluster interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubCluster newPubRec();

	/**
	 *	Allocate a public Cluster history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public ISecurePubClusterH newPubHRec();

}
