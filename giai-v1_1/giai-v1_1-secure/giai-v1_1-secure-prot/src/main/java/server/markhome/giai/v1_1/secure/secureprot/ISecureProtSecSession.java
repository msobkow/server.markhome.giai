// Description: Java 25 protected interface for a SecSession record implementation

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
 *	ISecureProtSecSession persistence instances have CodeVis Public, meaning that any user interface or referencing schema can access it.
 */
public interface ISecureProtSecSession
{
	public static final String S_SECSESSIONID_INIT_VALUE = "000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash384 SECSESSIONID_INIT_VALUE = CFDbKeyHash384.fromHex( S_SECSESSIONID_INIT_VALUE );
	public static final String S_SECUSERID_INIT_VALUE = "000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash384 SECUSERID_INIT_VALUE = CFDbKeyHash384.fromHex( S_SECUSERID_INIT_VALUE );
	public static final LocalDateTime START_INIT_VALUE = CFXmlUtil.parseTimestamp("2020-01-01T00:00:00");
	public static final String S_SECPROXYID_INIT_VALUE = "000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash384 SECPROXYID_INIT_VALUE = CFDbKeyHash384.fromHex( S_SECPROXYID_INIT_VALUE );
	public final static int CLASS_CODE = 0xa01e;
	public final static String S_CLASS_CODE = "a01e";

	public int getClassCode();

	public CFDbKeyHash384 getPKey();
	public void setPKey(CFDbKeyHash384 requiredSecSessionId);
	public ICFKeyHash384 getRequiredSecSessionId();
	public void setRequiredSecSessionId( ICFKeyHash384 value );
	public int getRequiredRevision();
	public void setRequiredRevision( int value );

	public ISecureProtSecUser getRequiredContainerSecUser();

	public void setRequiredContainerSecUser(ICFKeyHash384 argSecUserId);


	public void setRequiredContainerSecUser(ISecureProtSecUser argObj);

	public void setRequiredContainerSecUser(ISecurePubSecUser argObj);

	public ISecureProtSecUser getRequiredParentSecProxy();

	public void setRequiredParentSecProxy(ICFKeyHash384 argSecProxyId);


	public void setRequiredParentSecProxy(ISecureProtSecUser argObj);

	public void setRequiredParentSecProxy(ISecurePubSecUser argObj);

	public ICFKeyHash384 getRequiredSecUserId();
	public void setRequiredSecUserId( ICFKeyHash384 value );
	public LocalDateTime getRequiredStart();
	public void setRequiredStart( LocalDateTime value );
	public LocalDateTime getOptionalFinish();
	public void setOptionalFinish( LocalDateTime value );
	public ICFKeyHash384 getOptionalSecProxyId();
	public void setOptionalSecProxyId( ICFKeyHash384 value );
	public boolean equals( Object obj );

	public int hashCode();

	public int compareTo( Object obj );

	public void set( ISecureProtSecSession src );

	public void setSecSession( ISecureProtSecSession src );

	public void set( ISecureProtSecSessionH src );

	public void setSecSession( ISecureProtSecSessionH src );

	public void set( ISecurePubSecSession src );

	public void setSecSession( ISecurePubSecSession src );

	public void set( ISecurePubSecSessionH src );

	public void setSecSession( ISecurePubSecSessionH src );

	public String getXmlAttrFragment();

	public String toString();
}
