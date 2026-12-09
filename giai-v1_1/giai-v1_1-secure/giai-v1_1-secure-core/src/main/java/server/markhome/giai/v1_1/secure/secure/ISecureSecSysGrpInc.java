// Description: Java 25 interface for a SecSysGrpInc record declementation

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
 *	ISecureSecSysGrpInc persistence instances have CodeVis Protected, meaning that any only user interfaces and application code specific to the defining schema can access it.
 */
public interface ISecureSecSysGrpInc
{
	public static final String S_INIT_CREATED_BY = "0000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash256 INIT_CREATED_BY = CFDbKeyHash256.fromHex(S_INIT_CREATED_BY);
	public static final String S_INIT_UPDATED_BY = "0000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash256 INIT_UPDATED_BY = CFDbKeyHash256.fromHex(S_INIT_UPDATED_BY);
	public static final String S_SECSYSGRPID_INIT_VALUE = "000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash384 SECSYSGRPID_INIT_VALUE = CFDbKeyHash384.fromHex( S_SECSYSGRPID_INIT_VALUE );
	public static final String INCLNAME_INIT_VALUE = new String( "" );
	public final static int CLASS_CODE = 0xa00f;
	public final static String S_CLASS_CODE = "a00f";

	public int getClassCode();

	public CFDbKeyHash256 getCreatedByUserId();

	public void setCreatedByUserId( CFDbKeyHash256 value );

	public LocalDateTime getCreatedAt();

	public void setCreatedAt( LocalDateTime value );

	public CFDbKeyHash256 getUpdatedByUserId();

	public void setUpdatedByUserId( CFDbKeyHash256 value );

	public LocalDateTime getUpdatedAt();

	public void setUpdatedAt( LocalDateTime value );

	public ISecureSecSysGrpIncPKey getPKey();
	public void setPKey(ISecureSecSysGrpIncPKey pkey );
	public ISecureSecSysGrp getRequiredContainerGroup();

	public void setRequiredContainerGroup(ICFKeyHash384 argSecSysGrpId);

	public void setRequiredContainerGroup(ISecureSecSysGrp argObj);

	public void setRequiredContainerGroup(ISecureProtSecSysGrp argObj);

	public void setRequiredContainerGroup(ISecurePubSecSysGrp argObj);

	public ISecureSecSysGrp getRequiredParentSubGroup();

	public void setRequiredParentSubGroup(String argInclName);

	public void setRequiredParentSubGroup(ISecureSecSysGrp argObj);

	public void setRequiredParentSubGroup(ISecureProtSecSysGrp argObj);

	public void setRequiredParentSubGroup(ISecurePubSecSysGrp argObj);

	public ICFKeyHash384 getRequiredSecSysGrpId();

	public void setRequiredSecSysGrpId(ICFKeyHash384 value);

	public String getRequiredInclName();

	public void setRequiredInclName(String value);

	public int getRequiredRevision();
	public void setRequiredRevision( int value );

	public boolean equals( Object obj );

	public int hashCode();

	public int compareTo( Object obj );

	public void set( ISecureSecSysGrpInc src );

	public void setSecSysGrpInc( ISecureSecSysGrpInc src );

	public void set( ISecureSecSysGrpIncH src );

	public void setSecSysGrpInc( ISecureSecSysGrpIncH src );

	public void set( ISecureProtSecSysGrpInc src );

	public void setSecSysGrpInc( ISecureProtSecSysGrpInc src );

	public void set( ISecureProtSecSysGrpIncH src );

	public void setSecSysGrpInc( ISecureProtSecSysGrpIncH src );

	public String getXmlAttrFragment();

	public String toString();
}
