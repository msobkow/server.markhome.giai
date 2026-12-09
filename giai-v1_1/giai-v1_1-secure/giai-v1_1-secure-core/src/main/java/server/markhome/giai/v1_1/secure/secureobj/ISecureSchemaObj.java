// Description: Java 25 Schema Object interface for Secure.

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

package server.markhome.giai.v1_1.secure.secureobj;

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
import server.markhome.giai.v1_1.secure.secureprot.*;
import server.markhome.giai.v1_1.secure.secure.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.secure.secureprotobj.*;

public interface ISecureSchemaObj
{
	ISecureAuthorization getAuthorization();
	void setAuthorization( ISecureAuthorization value );

	String getSchemaName();

	void setSecClusterName( String value );
	ISecureClusterObj getSecCluster();
	void setSecCluster( ISecureClusterObj value );

	void setSecTenantName( String value );
	ISecureTenantObj getSecTenant();
	void setSecTenant( ISecureTenantObj value );

	void setSecUserName( String value );
	ISecureSecUserObj getSecUser();
	void setSecUser( ISecureSecUserObj value );

	void setSecSessionId( CFDbKeyHash256 value );
	ISecureSecSessionObj getSecSession();
	void setSecSession( ISecureSecSessionObj value );

	void logout();

	void minimizeMemory();

	public ISecureSchema getSecureBackingStore();
	public void setSecureBackingStore(ISecureSchema secureBackingStore);

	/**
	 *	Get the Cluster interface for the schema.
	 *
	 *	@return	The ISecureClusterTableObj interface implementation for the schema.
	 */
	ISecureClusterTableObj getClusterTableObj();

	/**
	 *	Get the ISOCcy interface for the schema.
	 *
	 *	@return	The ISecureISOCcyTableObj interface implementation for the schema.
	 */
	ISecureISOCcyTableObj getISOCcyTableObj();

	/**
	 *	Get the ISOCtry interface for the schema.
	 *
	 *	@return	The ISecureISOCtryTableObj interface implementation for the schema.
	 */
	ISecureISOCtryTableObj getISOCtryTableObj();

	/**
	 *	Get the ISOCtryCcy interface for the schema.
	 *
	 *	@return	The ISecureISOCtryCcyTableObj interface implementation for the schema.
	 */
	ISecureISOCtryCcyTableObj getISOCtryCcyTableObj();

	/**
	 *	Get the ISOCtryLang interface for the schema.
	 *
	 *	@return	The ISecureISOCtryLangTableObj interface implementation for the schema.
	 */
	ISecureISOCtryLangTableObj getISOCtryLangTableObj();

	/**
	 *	Get the ISOLang interface for the schema.
	 *
	 *	@return	The ISecureISOLangTableObj interface implementation for the schema.
	 */
	ISecureISOLangTableObj getISOLangTableObj();

	/**
	 *	Get the ISOTZone interface for the schema.
	 *
	 *	@return	The ISecureISOTZoneTableObj interface implementation for the schema.
	 */
	ISecureISOTZoneTableObj getISOTZoneTableObj();

	/**
	 *	Get the SecClusGrp interface for the schema.
	 *
	 *	@return	The ISecureSecClusGrpTableObj interface implementation for the schema.
	 */
	ISecureSecClusGrpTableObj getSecClusGrpTableObj();

	/**
	 *	Get the SecClusGrpMemb interface for the schema.
	 *
	 *	@return	The ISecureSecClusGrpMembTableObj interface implementation for the schema.
	 */
	ISecureSecClusGrpMembTableObj getSecClusGrpMembTableObj();

	/**
	 *	Get the SecClusRole interface for the schema.
	 *
	 *	@return	The ISecureSecClusRoleTableObj interface implementation for the schema.
	 */
	ISecureSecClusRoleTableObj getSecClusRoleTableObj();

	/**
	 *	Get the SecClusRoleMemb interface for the schema.
	 *
	 *	@return	The ISecureSecClusRoleMembTableObj interface implementation for the schema.
	 */
	ISecureSecClusRoleMembTableObj getSecClusRoleMembTableObj();

	/**
	 *	Get the SecSession interface for the schema.
	 *
	 *	@return	The ISecureSecSessionTableObj interface implementation for the schema.
	 */
	ISecureSecSessionTableObj getSecSessionTableObj();

	/**
	 *	Get the SecSysGrp interface for the schema.
	 *
	 *	@return	The ISecureSecSysGrpTableObj interface implementation for the schema.
	 */
	ISecureSecSysGrpTableObj getSecSysGrpTableObj();

	/**
	 *	Get the SecSysGrpInc interface for the schema.
	 *
	 *	@return	The ISecureSecSysGrpIncTableObj interface implementation for the schema.
	 */
	ISecureSecSysGrpIncTableObj getSecSysGrpIncTableObj();

	/**
	 *	Get the SecSysGrpMemb interface for the schema.
	 *
	 *	@return	The ISecureSecSysGrpMembTableObj interface implementation for the schema.
	 */
	ISecureSecSysGrpMembTableObj getSecSysGrpMembTableObj();

	/**
	 *	Get the SecSysRole interface for the schema.
	 *
	 *	@return	The ISecureSecSysRoleTableObj interface implementation for the schema.
	 */
	ISecureSecSysRoleTableObj getSecSysRoleTableObj();

	/**
	 *	Get the SecSysRoleEnables interface for the schema.
	 *
	 *	@return	The ISecureSecSysRoleEnablesTableObj interface implementation for the schema.
	 */
	ISecureSecSysRoleEnablesTableObj getSecSysRoleEnablesTableObj();

	/**
	 *	Get the SecSysRoleMemb interface for the schema.
	 *
	 *	@return	The ISecureSecSysRoleMembTableObj interface implementation for the schema.
	 */
	ISecureSecSysRoleMembTableObj getSecSysRoleMembTableObj();

	/**
	 *	Get the SecTentGrp interface for the schema.
	 *
	 *	@return	The ISecureSecTentGrpTableObj interface implementation for the schema.
	 */
	ISecureSecTentGrpTableObj getSecTentGrpTableObj();

	/**
	 *	Get the SecTentGrpMemb interface for the schema.
	 *
	 *	@return	The ISecureSecTentGrpMembTableObj interface implementation for the schema.
	 */
	ISecureSecTentGrpMembTableObj getSecTentGrpMembTableObj();

	/**
	 *	Get the SecTentRole interface for the schema.
	 *
	 *	@return	The ISecureSecTentRoleTableObj interface implementation for the schema.
	 */
	ISecureSecTentRoleTableObj getSecTentRoleTableObj();

	/**
	 *	Get the SecTentRoleMemb interface for the schema.
	 *
	 *	@return	The ISecureSecTentRoleMembTableObj interface implementation for the schema.
	 */
	ISecureSecTentRoleMembTableObj getSecTentRoleMembTableObj();

	/**
	 *	Get the SecUser interface for the schema.
	 *
	 *	@return	The ISecureSecUserTableObj interface implementation for the schema.
	 */
	ISecureSecUserTableObj getSecUserTableObj();

	/**
	 *	Get the SecUserEMConf interface for the schema.
	 *
	 *	@return	The ISecureSecUserEMConfTableObj interface implementation for the schema.
	 */
	ISecureSecUserEMConfTableObj getSecUserEMConfTableObj();

	/**
	 *	Get the SecUserPWHistory interface for the schema.
	 *
	 *	@return	The ISecureSecUserPWHistoryTableObj interface implementation for the schema.
	 */
	ISecureSecUserPWHistoryTableObj getSecUserPWHistoryTableObj();

	/**
	 *	Get the SecUserPWReset interface for the schema.
	 *
	 *	@return	The ISecureSecUserPWResetTableObj interface implementation for the schema.
	 */
	ISecureSecUserPWResetTableObj getSecUserPWResetTableObj();

	/**
	 *	Get the SecUserPassword interface for the schema.
	 *
	 *	@return	The ISecureSecUserPasswordTableObj interface implementation for the schema.
	 */
	ISecureSecUserPasswordTableObj getSecUserPasswordTableObj();

	/**
	 *	Get the SysCluster interface for the schema.
	 *
	 *	@return	The ISecureSysClusterTableObj interface implementation for the schema.
	 */
	ISecureSysClusterTableObj getSysClusterTableObj();

	/**
	 *	Get the TableInfo interface for the schema.
	 *
	 *	@return	The ISecureTableInfoTableObj interface implementation for the schema.
	 */
	ISecureTableInfoTableObj getTableInfoTableObj();

	/**
	 *	Get the Tenant interface for the schema.
	 *
	 *	@return	The ISecureTenantTableObj interface implementation for the schema.
	 */
	ISecureTenantTableObj getTenantTableObj();
}
