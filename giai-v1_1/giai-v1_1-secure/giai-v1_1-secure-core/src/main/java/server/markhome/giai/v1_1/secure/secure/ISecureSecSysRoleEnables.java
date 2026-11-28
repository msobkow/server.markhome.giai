// Description: Java 25 interface for a SecSysRoleEnables record declementation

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
 *	ISecureSecSysRoleEnables persistence instances have CodeVis Protected, meaning that any only user interfaces and application code specific to the defining schema can access it.
 */
public interface ISecureSecSysRoleEnables
{
	public static final String S_INIT_CREATED_BY = "0000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash256 INIT_CREATED_BY = CFDbKeyHash256.fromHex(S_INIT_CREATED_BY);
	public static final String S_INIT_UPDATED_BY = "0000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash256 INIT_UPDATED_BY = CFDbKeyHash256.fromHex(S_INIT_UPDATED_BY);
	public static final String S_SECSYSROLEID_INIT_VALUE = "0000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash256 SECSYSROLEID_INIT_VALUE = CFDbKeyHash256.fromHex( S_SECSYSROLEID_INIT_VALUE );
	public static final String ENABLENAME_INIT_VALUE = new String( "" );
	public final static int CLASS_CODE = 0xa018;
	public final static String S_CLASS_CODE = "a018";

	public int getClassCode();

	public CFDbKeyHash256 getCreatedByUserId();

	public void setCreatedByUserId( CFDbKeyHash256 value );

	public LocalDateTime getCreatedAt();

	public void setCreatedAt( LocalDateTime value );

	public CFDbKeyHash256 getUpdatedByUserId();

	public void setUpdatedByUserId( CFDbKeyHash256 value );

	public LocalDateTime getUpdatedAt();

	public void setUpdatedAt( LocalDateTime value );

	public ISecureSecSysRoleEnablesPKey getPKey();
	public void setPKey(ISecureSecSysRoleEnablesPKey pkey );
	public ISecureSecSysRole getRequiredContainerSysRole();

	public void setRequiredContainerSysRole(ICFKeyHash256 argSecSysRoleId);

	public void setRequiredContainerSysRole(ISecureSecSysRole argObj);

	public void setRequiredContainerSysRole(ISecureProtSecSysRole argObj);

	public void setRequiredContainerSysRole(ISecurePubSecSysRole argObj);

	public ISecureSecSysGrp getRequiredParentEnableGroup();

	public void setRequiredParentEnableGroup(String argEnableName);

	public void setRequiredParentEnableGroup(ISecureSecSysGrp argObj);

	public void setRequiredParentEnableGroup(ISecureProtSecSysGrp argObj);

	public void setRequiredParentEnableGroup(ISecurePubSecSysGrp argObj);

	public ICFKeyHash256 getRequiredSecSysRoleId();

	public void setRequiredSecSysRoleId(ICFKeyHash256 value);

	public String getRequiredEnableName();

	public void setRequiredEnableName(String value);

	public int getRequiredRevision();
	public void setRequiredRevision( int value );

	public boolean equals( Object obj );

	public int hashCode();

	public int compareTo( Object obj );

	public void set( ISecureSecSysRoleEnables src );

	public void setSecSysRoleEnables( ISecureSecSysRoleEnables src );

	public void set( ISecureSecSysRoleEnablesH src );

	public void setSecSysRoleEnables( ISecureSecSysRoleEnablesH src );

	public void set( ISecureProtSecSysRoleEnables src );

	public void setSecSysRoleEnables( ISecureProtSecSysRoleEnables src );

	public void set( ISecureProtSecSysRoleEnablesH src );

	public void setSecSysRoleEnables( ISecureProtSecSysRoleEnablesH src );

	public String getXmlAttrFragment();

	public String toString();
}
