// Description: Java 25 Public Secure TableData Implementation

/*
 *	com.tournamenthouse.mms.MovMemSys
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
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

package server.markhome.giai.v1_1.secure.securepub;

import java.lang.reflect.*;
import java.io.*;
import java.net.*;
import java.sql.*;
import java.text.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.giai.v1_1.secure.securepubobj.ISecurePubClusterObj;
import server.markhome.giai.v1_1.secure.securepubobj.ISecurePubTenantObj;
import server.markhome.giai.v1_1.secure.securepubobj.ISecurePubSecSessionObj;

/*
 *	The SecurePubTableData objects are passed in to the Secure schema implementation to be bound
 *	to the 
 */
public class SecurePubTableData implements Serializable
{
	protected final String schemaName;
	protected final String tableName;
	protected final String superName;
	protected final boolean history;
	protected final boolean mutable;
	protected final String scope;
	protected final String codeVis;

	public SecurePubTableData(String schemaName, String tableName, String superName, boolean history, boolean mutable, String scope, String codeVis) {
		this.schemaName = schemaName;
		this.tableName = tableName;
		this.superName = superName;
		this.history = history;
		this.mutable = mutable;
		this.scope = scope;
		this.codeVis = codeVis;
	}

	public String getTableName() {
		return tableName;
	}

	public String getSuperName() {
		return superName;
	}

	public String getSchemaName() {
		return schemaName;
	}

	public boolean hasHistory() {
		return history;
	}

	public boolean isMutable() {
		return mutable;
	}

	public String getScope() {
		return scope;
	}

	public String getCodeVis() {
		return codeVis;
	}
}
