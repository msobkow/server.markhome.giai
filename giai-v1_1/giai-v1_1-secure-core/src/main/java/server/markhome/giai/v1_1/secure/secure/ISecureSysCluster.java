// Description: Java 25 interface for a SysCluster record declementation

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

package server.markhome.giai.v1_1.secure.secure;

import java.io.Serializable;
import java.math.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.CFXmlUtil;

import server.markhome.giai.v1_1.secure.secureprotobj.*;

/**
 *	ISecureSysCluster persistence instances have CodeVis Public, meaning that any user interface or referencing schema can access it.
 */
public interface ISecureSysCluster
{
	public static final int SINGLETONID_MIN_VALUE = 1;
	public static final int SINGLETONID_MAX_VALUE = 1;
	public static final int SINGLETONID_INIT_VALUE = 1;
	public static final String S_CLUSTERID_INIT_VALUE = "0000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash256 CLUSTERID_INIT_VALUE = CFDbKeyHash256.fromHex( S_CLUSTERID_INIT_VALUE );
	public final static int CLASS_CODE = 0xa01f;
	public final static String S_CLASS_CODE = "a01f";

	public int getClassCode();

	public $implCommaIJavaOptAtomType$ getPKey();
	public void setPKey($implCommaIJavaOptAtomType$ requiredSingletonId);
	public int getRequiredSingletonId();
	public void setRequiredSingletonId( int value );
	public int getRequiredRevision();
	public void setRequiredRevision( int value );

	public ISecureCluster getRequiredContainerCluster();

	public void setRequiredContainerCluster(ICFKeyHash256 argClusterId);

	public void setRequiredContainerCluster(ISecureCluster argObj);

	public void setRequiredContainerCluster(ISecureProtCluster argObj);

	public void setRequiredContainerCluster(ISecurePubCluster argObj);

	public ICFKeyHash256 getRequiredClusterId();
	public void setRequiredClusterId( ICFKeyHash256 value );
	public boolean equals( Object obj );

	public int hashCode();

	public int compareTo( Object obj );

	public void set( ISecureSysCluster src );

	public void setSysCluster( ISecureSysCluster src );

	public void set( ISecureSysClusterH src );

	public void setSysCluster( ISecureSysClusterH src );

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
