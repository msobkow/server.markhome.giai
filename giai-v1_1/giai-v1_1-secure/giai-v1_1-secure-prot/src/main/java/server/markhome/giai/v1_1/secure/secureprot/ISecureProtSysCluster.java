// Description: Java 25 protected interface for a SysCluster record implementation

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

import java.io.Serializable;
import java.math.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.CFXmlUtil;
import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.internet.internetpub.*;
import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.secure.secureprotobj.*;

/**
 *	ISecureProtSysCluster persistence instances have CodeVis Public, meaning that any user interface or referencing schema can access it.
 */
public interface ISecureProtSysCluster
{
	public static final int SINGLETONID_MIN_VALUE = 1;
	public static final int SINGLETONID_MAX_VALUE = 1;
	public static final int SINGLETONID_INIT_VALUE = 1;
	public static final String S_CLUSTERID_INIT_VALUE = "000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash384 CLUSTERID_INIT_VALUE = CFDbKeyHash384.fromHex( S_CLUSTERID_INIT_VALUE );
	public final static int CLASS_CODE = 0xa01f;
	public final static String S_CLASS_CODE = "a01f";

	public int getClassCode();

	public Integer getPKey();
	public void setPKey(Integer requiredSingletonId);
	public int getRequiredSingletonId();
	public void setRequiredSingletonId( int value );
	public int getRequiredRevision();
	public void setRequiredRevision( int value );

	public ISecureProtCluster getRequiredContainerCluster();

	public void setRequiredContainerCluster(ICFKeyHash384 argClusterId);


	public void setRequiredContainerCluster(ISecureProtCluster argObj);

	public void setRequiredContainerCluster(ISecurePubCluster argObj);

	public ICFKeyHash384 getRequiredClusterId();
	public void setRequiredClusterId( ICFKeyHash384 value );
	public boolean equals( Object obj );

	public int hashCode();

	public int compareTo( Object obj );

	public void set( ISecureProtSysCluster src );

	public void setSysCluster( ISecureProtSysCluster src );

	public void set( ISecureProtSysClusterH src );

	public void setSysCluster( ISecureProtSysClusterH src );

	public void set( ISecurePubSysCluster src );

	public void setSysCluster( ISecurePubSysCluster src );

	public void set( ISecurePubSysClusterH src );

	public void setSysCluster( ISecurePubSysClusterH src );

	public String getXmlAttrFragment();

	public String toString();
}
