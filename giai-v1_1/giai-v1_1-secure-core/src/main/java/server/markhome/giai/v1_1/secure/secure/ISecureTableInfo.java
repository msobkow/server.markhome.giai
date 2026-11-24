// Description: Java 25 interface for a TableInfo record declementation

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
 *	ISecureTableInfo persistence instances have CodeVis Public, meaning that any user interface or referencing schema can access it.
 */
public interface ISecureTableInfo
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

	public $implCommaIJavaOptAtomType$ getPKey();
	public void setPKey($implCommaIJavaOptAtomType$ requiredTableInfoId);
	public int getRequiredTableInfoId();
	public void setRequiredTableInfoId( int value );
	public int getRequiredRevision();
	public void setRequiredRevision( int value );

	public ISecureTableInfo getOptionalParentSuperRef();

	public void setOptionalParentSuperRef(String argSuperName);

	public void setOptionalParentSuperRef(ISecureTableInfo argObj);

	public void setOptionalParentSuperRef(ISecureProtTableInfo argObj);

	public void setOptionalParentSuperRef(ISecurePubTableInfo argObj);

	public List<ISecureTableInfo> getOptionalChildrenSubRefs();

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

	public void set( ISecureTableInfo src );

	public void setTableInfo( ISecureTableInfo src );

	public void set( ISecureTableInfoH src );

	public void setTableInfo( ISecureTableInfoH src );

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
