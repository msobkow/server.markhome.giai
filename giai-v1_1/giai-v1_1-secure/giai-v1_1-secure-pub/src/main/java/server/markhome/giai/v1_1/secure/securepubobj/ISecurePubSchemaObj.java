// Description: Java 25 Public Schema Object interface for SecurePub.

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

package server.markhome.giai.v1_1.secure.securepubobj;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;

import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.internet.internetpub.*;
import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;

public interface ISecurePubSchemaObj
{
	ISecurePubAuthorization getAuthorization();
	void setAuthorization( ISecurePubAuthorization value );

	String getSchemaName();

	void setSecClusterName( String value );
	ISecurePubClusterObj getSecCluster();
	void setSecCluster( ISecurePubClusterObj value );

	void setSecTenantName( String value );
	ISecurePubTenantObj getSecTenant();
	void setSecTenant( ISecurePubTenantObj value );

	void setSecUserName( String value );
	ISecurePubSecUserObj getSecUser();
	void setSecUser( ISecurePubSecUserObj value );

	void setSecSessionId( CFDbKeyHash256 value );
	ISecurePubSecSessionObj getSecSession();
	void setSecSession( ISecurePubSecSessionObj value );

	void logout();

	void minimizeMemory();

	public ISecurePubSchema getSecurePubBackingStore();
	public void setSecurePubBackingStore(ISecurePubSchema securepubBackingStore);

	/**
	 *	Get the Cluster interface for the schema.
	 *
	 *	@return	The ISecurePubClusterTableObj interface implementation for the schema.
	 */
	ISecurePubClusterTableObj getClusterTableObj();

	/**
	 *	Get the ISOCcy interface for the schema.
	 *
	 *	@return	The ISecurePubISOCcyTableObj interface implementation for the schema.
	 */
	ISecurePubISOCcyTableObj getISOCcyTableObj();

	/**
	 *	Get the ISOCtry interface for the schema.
	 *
	 *	@return	The ISecurePubISOCtryTableObj interface implementation for the schema.
	 */
	ISecurePubISOCtryTableObj getISOCtryTableObj();

	/**
	 *	Get the ISOCtryCcy interface for the schema.
	 *
	 *	@return	The ISecurePubISOCtryCcyTableObj interface implementation for the schema.
	 */
	ISecurePubISOCtryCcyTableObj getISOCtryCcyTableObj();

	/**
	 *	Get the ISOCtryLang interface for the schema.
	 *
	 *	@return	The ISecurePubISOCtryLangTableObj interface implementation for the schema.
	 */
	ISecurePubISOCtryLangTableObj getISOCtryLangTableObj();

	/**
	 *	Get the ISOLang interface for the schema.
	 *
	 *	@return	The ISecurePubISOLangTableObj interface implementation for the schema.
	 */
	ISecurePubISOLangTableObj getISOLangTableObj();

	/**
	 *	Get the ISOTZone interface for the schema.
	 *
	 *	@return	The ISecurePubISOTZoneTableObj interface implementation for the schema.
	 */
	ISecurePubISOTZoneTableObj getISOTZoneTableObj();

	/**
	 *	Get the SecSession interface for the schema.
	 *
	 *	@return	The ISecurePubSecSessionTableObj interface implementation for the schema.
	 */
	ISecurePubSecSessionTableObj getSecSessionTableObj();

	/**
	 *	Get the SecSysGrp interface for the schema.
	 *
	 *	@return	The ISecurePubSecSysGrpTableObj interface implementation for the schema.
	 */
	ISecurePubSecSysGrpTableObj getSecSysGrpTableObj();

	/**
	 *	Get the SecSysRole interface for the schema.
	 *
	 *	@return	The ISecurePubSecSysRoleTableObj interface implementation for the schema.
	 */
	ISecurePubSecSysRoleTableObj getSecSysRoleTableObj();

	/**
	 *	Get the SecUser interface for the schema.
	 *
	 *	@return	The ISecurePubSecUserTableObj interface implementation for the schema.
	 */
	ISecurePubSecUserTableObj getSecUserTableObj();

	/**
	 *	Get the SysCluster interface for the schema.
	 *
	 *	@return	The ISecurePubSysClusterTableObj interface implementation for the schema.
	 */
	ISecurePubSysClusterTableObj getSysClusterTableObj();

	/**
	 *	Get the TableInfo interface for the schema.
	 *
	 *	@return	The ISecurePubTableInfoTableObj interface implementation for the schema.
	 */
	ISecurePubTableInfoTableObj getTableInfoTableObj();

	/**
	 *	Get the Tenant interface for the schema.
	 *
	 *	@return	The ISecurePubTenantTableObj interface implementation for the schema.
	 */
	ISecurePubTenantTableObj getTenantTableObj();
}
