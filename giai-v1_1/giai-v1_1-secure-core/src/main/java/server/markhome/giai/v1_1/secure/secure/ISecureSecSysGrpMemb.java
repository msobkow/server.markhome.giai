// Description: Java 25 interface for a SecSysGrpMemb record declementation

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
 *	ISecureSecSysGrpMemb persistence instances have CodeVis Protected, meaning that any only user interfaces and application code specific to the defining schema can access it.
 */
public interface ISecureSecSysGrpMemb
{
	public static final String S_INIT_CREATED_BY = "0000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash256 INIT_CREATED_BY = CFDbKeyHash256.fromHex(S_INIT_CREATED_BY);
	public static final String S_INIT_UPDATED_BY = "0000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash256 INIT_UPDATED_BY = CFDbKeyHash256.fromHex(S_INIT_UPDATED_BY);
	public static final String S_SECSYSGRPID_INIT_VALUE = "0000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash256 SECSYSGRPID_INIT_VALUE = CFDbKeyHash256.fromHex( S_SECSYSGRPID_INIT_VALUE );
	public static final String LOGINID_INIT_VALUE = new String( "" );
	public final static int CLASS_CODE = 0xa010;
	public final static String S_CLASS_CODE = "a010";

	public int getClassCode();

	public CFDbKeyHash256 getCreatedByUserId();

	public void setCreatedByUserId( CFDbKeyHash256 value );

	public LocalDateTime getCreatedAt();

	public void setCreatedAt( LocalDateTime value );

	public CFDbKeyHash256 getUpdatedByUserId();

	public void setUpdatedByUserId( CFDbKeyHash256 value );

	public LocalDateTime getUpdatedAt();

	public void setUpdatedAt( LocalDateTime value );

	public ISecureSecSysGrpMembPKey getPKey();
	public void setPKey(ISecureSecSysGrpMembPKey pkey );
	public ISecureSecSysGrp getRequiredContainerGroup();

	public void setRequiredContainerGroup(ICFKeyHash256 argSecSysGrpId);

	public void setRequiredContainerGroup(ISecureSecSysGrp argObj);

	public void setRequiredContainerGroup(ISecureProtSecSysGrp argObj);

	public void setRequiredContainerGroup(ISecurePubSecSysGrp argObj);

	public ISecureSecUser getRequiredParentUser();

	public void setRequiredParentUser(String argLoginId);

	public void setRequiredParentUser(ISecureSecUser argObj);

	public void setRequiredParentUser(ISecureProtSecUser argObj);

	public void setRequiredParentUser(ISecurePubSecUser argObj);

	public ICFKeyHash256 getRequiredSecSysGrpId();

	public void setRequiredSecSysGrpId(ICFKeyHash256 value);

	public String getRequiredLoginId();

	public void setRequiredLoginId(String value);

	public int getRequiredRevision();
	public void setRequiredRevision( int value );

	public boolean equals( Object obj );

	public int hashCode();

	public int compareTo( Object obj );

	public void set( ISecureSecSysGrpMemb src );

	public void setSecSysGrpMemb( ISecureSecSysGrpMemb src );

	public void set( ISecureSecSysGrpMembH src );

	public void setSecSysGrpMemb( ISecureSecSysGrpMembH src );

	public void set( ISecureProtSecSysGrpMemb src );

	public void setSecSysGrpMemb( ISecureProtSecSysGrpMemb src );

	public void set( ISecureProtSecSysGrpMembH src );

	public void setSecSysGrpMemb( ISecureProtSecSysGrpMembH src );

	public String getXmlAttrFragment();

	public String toString();
}
