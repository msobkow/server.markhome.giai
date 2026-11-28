// Description: Java 25 interface for a SecClusGrp record declementation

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
 *	ISecureSecClusGrp persistence instances have CodeVis Protected, meaning that any only user interfaces and application code specific to the defining schema can access it.
 */
public interface ISecureSecClusGrp
{
	public static final String S_INIT_CREATED_BY = "0000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash256 INIT_CREATED_BY = CFDbKeyHash256.fromHex(S_INIT_CREATED_BY);
	public static final String S_INIT_UPDATED_BY = "0000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash256 INIT_UPDATED_BY = CFDbKeyHash256.fromHex(S_INIT_UPDATED_BY);
	public static final String S_SECCLUSGRPID_INIT_VALUE = "0000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash256 SECCLUSGRPID_INIT_VALUE = CFDbKeyHash256.fromHex( S_SECCLUSGRPID_INIT_VALUE );
	public static final String S_CLUSTERID_INIT_VALUE = "0000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash256 CLUSTERID_INIT_VALUE = CFDbKeyHash256.fromHex( S_CLUSTERID_INIT_VALUE );
	public static final String NAME_INIT_VALUE = new String( "" );
	public final static int CLASS_CODE = 0xa011;
	public final static String S_CLASS_CODE = "a011";

	public int getClassCode();

	public CFDbKeyHash256 getCreatedByUserId();

	public void setCreatedByUserId( CFDbKeyHash256 value );

	public LocalDateTime getCreatedAt();

	public void setCreatedAt( LocalDateTime value );

	public CFDbKeyHash256 getUpdatedByUserId();

	public void setUpdatedByUserId( CFDbKeyHash256 value );

	public LocalDateTime getUpdatedAt();

	public void setUpdatedAt( LocalDateTime value );

	public $implCommaIJavaOptAtomType$ getPKey();
	public void setPKey($implCommaIJavaOptAtomType$ requiredSecClusGrpId);
	public List<ISecureSecClusGrpMemb> getOptionalChildrenMembByGrp();

	public ICFKeyHash256 getRequiredSecClusGrpId();
	public void setRequiredSecClusGrpId( ICFKeyHash256 value );
	public int getRequiredRevision();
	public void setRequiredRevision( int value );

	public ISecureCluster getRequiredOwnerCluster();

	public void setRequiredOwnerCluster(ICFKeyHash256 argClusterId);

	public void setRequiredOwnerCluster(ISecureCluster argObj);

	public void setRequiredOwnerCluster(ISecureProtCluster argObj);

	public void setRequiredOwnerCluster(ISecurePubCluster argObj);

	public ISecureSecSysGrp getRequiredContainerSysGrp();

	public void setRequiredContainerSysGrp(String argName);

	public void setRequiredContainerSysGrp(ISecureSecSysGrp argObj);

	public void setRequiredContainerSysGrp(ISecureProtSecSysGrp argObj);

	public void setRequiredContainerSysGrp(ISecurePubSecSysGrp argObj);

	public ICFKeyHash256 getRequiredClusterId();
	public void setRequiredClusterId( ICFKeyHash256 value );
	public String getRequiredName();
	public void setRequiredName( String value );
	public boolean equals( Object obj );

	public int hashCode();

	public int compareTo( Object obj );

	public void set( ISecureSecClusGrp src );

	public void setSecClusGrp( ISecureSecClusGrp src );

	public void set( ISecureSecClusGrpH src );

	public void setSecClusGrp( ISecureSecClusGrpH src );

	public void set( ISecureProtSecClusGrp src );

	public void setSecClusGrp( ISecureProtSecClusGrp src );

	public void set( ISecureProtSecClusGrpH src );

	public void setSecClusGrp( ISecureProtSecClusGrpH src );

	public String getXmlAttrFragment();

	public String toString();
}
