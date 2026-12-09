// Description: Java 25 protected interface for a TableInfo record implementation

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
 *	ISecureProtTableInfo persistence instances have CodeVis Public, meaning that any user interface or referencing schema can access it.
 */
public interface ISecureProtTableInfo
{
	public static final int TABLEINFOID_MIN_VALUE = 0;
	public static final int BACKINGCLASSCODE_MIN_VALUE = 0;
	public static final int RUNTIMECLASSCODE_MIN_VALUE = 0;
	public static final int TABLEINFOID_INIT_VALUE = 0;
	public static final String SCHEMANAME_INIT_VALUE = new String( "" );
	public static final String TABLENAME_INIT_VALUE = new String( "" );
	public static final String SUPERNAME_INIT_VALUE = new String( "" );
	public static final int BACKINGCLASSCODE_INIT_VALUE = 0;
	public static final int RUNTIMECLASSCODE_INIT_VALUE = 0;
	public final static boolean HASHISTORY_INIT_VALUE = false;
	public final static boolean ISMUTABLE_INIT_VALUE = false;
	public static final String SECSCOPENAME_INIT_VALUE = new String( "" );
	public static final String CODEVIS_INIT_VALUE = new String( "" );
	public final static int CLASS_CODE = 0xa020;
	public final static String S_CLASS_CODE = "a020";

	public int getClassCode();

	public Integer getPKey();
	public void setPKey(Integer requiredTableInfoId);
	public int getRequiredTableInfoId();
	public void setRequiredTableInfoId( int value );
	public int getRequiredRevision();
	public void setRequiredRevision( int value );

	public ISecureProtTableInfo getOptionalParentSuperRef();

	public void setOptionalParentSuperRef(String argSuperName);


	public void setOptionalParentSuperRef(ISecureProtTableInfo argObj);

	public void setOptionalParentSuperRef(ISecurePubTableInfo argObj);

	public List<ISecureProtTableInfo> getOptionalChildrenSubRefs();

	public String getRequiredSchemaName();
	public void setRequiredSchemaName( String value );
	public String getRequiredTableName();
	public void setRequiredTableName( String value );
	public String getOptionalSuperName();
	public void setOptionalSuperName( String value );
	public int getRequiredBackingClassCode();
	public void setRequiredBackingClassCode( int value );
	public int getRequiredRuntimeClassCode();
	public void setRequiredRuntimeClassCode( int value );
	public boolean getRequiredHasHistory();
	public void setRequiredHasHistory( boolean value );
	public boolean getRequiredIsMutable();
	public void setRequiredIsMutable( boolean value );
	public String getRequiredSecScopeName();
	public void setRequiredSecScopeName( String value );
	public String getRequiredCodeVis();
	public void setRequiredCodeVis( String value );
	public boolean equals( Object obj );

	public int hashCode();

	public int compareTo( Object obj );

	public void set( ISecureProtTableInfo src );

	public void setTableInfo( ISecureProtTableInfo src );

	public void set( ISecureProtTableInfoH src );

	public void setTableInfo( ISecureProtTableInfoH src );

	public void set( ISecurePubTableInfo src );

	public void setTableInfo( ISecurePubTableInfo src );

	public void set( ISecurePubTableInfoH src );

	public void setTableInfo( ISecurePubTableInfoH src );

	public String getXmlAttrFragment();

	public String toString();
}
