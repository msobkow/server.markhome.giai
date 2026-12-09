// Description: Java 25 interface for a SecUserPWHistory history primary key object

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
import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.internet.internetpub.*;
import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.secure.secureprot.*;
import server.markhome.giai.v1_1.secure.secureprotobj.*;

/**
 *	ISecureSecUserPWHistoryHPKey History Primary Key interface for SecUserPWHistory has CodeVis Private, meaning that only the back-end code for the schema implementation can access it, and even the code specific user interface cannot.
 *		requiredSecUserId	Required object attribute SecUserId.
 *		requiredPWSetStamp	Required object attribute PWSetStamp. */
public interface IMovMemSysSecUserPWHistoryHPKey
{

	public CFDbKeyHash256 getAuditClusterId();
	public void setAuditClusterId( CFDbKeyHash256 value );

	public LocalDateTime getAuditStamp();
	public void setAuditStamp( LocalDateTime value );

	public short getAuditActionId();
	public void setAuditActionId( short value );

	public int getRequiredRevision();
	public void setRequiredRevision( int value );

	public CFDbKeyHash256 getAuditSessionId();
	public void setAuditSessionId( CFDbKeyHash256 value );

	public ICFKeyHash384 getRequiredSecUserId();
	public void setRequiredSecUserId( ICFKeyHash384 value );
	public LocalDateTime getRequiredPWSetStamp();
	public void setRequiredPWSetStamp( LocalDateTime value );
	@Override
	public boolean equals( Object obj );

	@Override
	public int hashCode();

	//@Override
	public int compareTo( Object obj );

	public String getXmlAttrFragment();

	@Override
	public String toString();
}
