// Description: Java 25 protected interface for a SecUser record implementation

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
 *	ISecureProtSecUser persistence instances have CodeVis Public, meaning that any user interface or referencing schema can access it.
 */
public interface ISecureProtSecUser
{
	public static final ISecurePubSchema.SecAccountStatusEnum ACCOUNTSTATUS_MIN_VALUE = ISecurePubSchema.SecAccountStatusEnum.System;
	public static final ISecurePubSchema.SecAccountStatusEnum ACCOUNTSTATUS_MAX_VALUE = ISecurePubSchema.SecAccountStatusEnum.Locked;
	public static final String S_INIT_CREATED_BY = "0000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash256 INIT_CREATED_BY = CFDbKeyHash256.fromHex(S_INIT_CREATED_BY);
	public static final String S_INIT_UPDATED_BY = "0000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash256 INIT_UPDATED_BY = CFDbKeyHash256.fromHex(S_INIT_UPDATED_BY);
	public static final String S_SECUSERID_INIT_VALUE = "000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash384 SECUSERID_INIT_VALUE = CFDbKeyHash384.fromHex( S_SECUSERID_INIT_VALUE );
	public static final String LOGINID_INIT_VALUE = new String( "" );
	public static final ISecurePubSchema.SecAccountStatusEnum ACCOUNTSTATUS_INIT_VALUE = ISecurePubSchema.ordinalToSecAccountStatusEnum( 5 );
	public static final String DFLTSYSGRPNAME_INIT_VALUE = new String( "" );
	public static final String DFLTCLUSGRPNAME_INIT_VALUE = new String( "" );
	public static final String DFLTTENTGRPNAME_INIT_VALUE = new String( "" );
	public static final String EMAILADDRESS_INIT_VALUE = new String( "" );
	public final static int CLASS_CODE = 0xa009;
	public final static String S_CLASS_CODE = "a009";

	public int getClassCode();

	public CFDbKeyHash256 getCreatedByUserId();

	public void setCreatedByUserId( CFDbKeyHash256 value );

	public LocalDateTime getCreatedAt();

	public void setCreatedAt( LocalDateTime value );

	public CFDbKeyHash256 getUpdatedByUserId();

	public void setUpdatedByUserId( CFDbKeyHash256 value );

	public LocalDateTime getUpdatedAt();

	public void setUpdatedAt( LocalDateTime value );

	public CFDbKeyHash384 getPKey();
	public void setPKey(CFDbKeyHash384 requiredSecUserId);
	public List<ISecureProtSecSession> getOptionalComponentsSecSess();

	public List<ISecureProtSecSession> getOptionalChildrenSecProxy();

	public ISecureProtSecUserEMConf getOptionalComponentsEMConf();

	public ISecureProtSecUserPWReset getOptionalComponentsPWReset();

	public ICFKeyHash384 getRequiredSecUserId();
	public void setRequiredSecUserId( ICFKeyHash384 value );
	public int getRequiredRevision();
	public void setRequiredRevision( int value );

	public List<ISecureProtSecSysGrpMemb> getOptionalChildrenSysSecGrpMemb();

	public List<ISecureProtSecClusGrpMemb> getOptionalChildrenClusSecGrpMemb();

	public List<ISecureProtSecTentGrpMemb> getOptionalChildrenTentSecGrpMemb();

	public String getRequiredLoginId();
	public void setRequiredLoginId( String value );
	public ISecurePubSchema.SecAccountStatusEnum getRequiredAccountStatus();
	public void setRequiredAccountStatus( ISecurePubSchema.SecAccountStatusEnum value );
	public String getOptionalDfltSysGrpName();
	public void setOptionalDfltSysGrpName( String value );
	public String getOptionalDfltClusGrpName();
	public void setOptionalDfltClusGrpName( String value );
	public String getOptionalDfltTentGrpName();
	public void setOptionalDfltTentGrpName( String value );
	public String getRequiredEMailAddress();
	public void setRequiredEMailAddress( String value );
	public boolean equals( Object obj );

	public int hashCode();

	public int compareTo( Object obj );

	public void set( ISecureProtSecUser src );

	public void setSecUser( ISecureProtSecUser src );

	public void set( ISecureProtSecUserH src );

	public void setSecUser( ISecureProtSecUserH src );

	public void set( ISecurePubSecUser src );

	public void setSecUser( ISecurePubSecUser src );

	public void set( ISecurePubSecUserH src );

	public void setSecUser( ISecurePubSecUserH src );

	public String getXmlAttrFragment();

	public String toString();
}
