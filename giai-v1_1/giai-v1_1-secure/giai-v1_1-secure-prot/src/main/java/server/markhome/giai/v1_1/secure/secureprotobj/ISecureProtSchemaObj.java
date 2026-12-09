// Description: Java 25 Protected Schema Object interface for SecureProt.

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

package server.markhome.giai.v1_1.secure.secureprotobj;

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
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;

public interface ISecureProtSchemaObj
{
	ISecureProtAuthorization getAuthorization();
	void setAuthorization( ISecureProtAuthorization value );

	String getSchemaName();

	void setSecClusterName( String value );
	ISecureProtClusterObj getSecCluster();
	void setSecCluster( ISecureProtClusterObj value );

	void setSecTenantName( String value );
	ISecureProtTenantObj getSecTenant();
	void setSecTenant( ISecureProtTenantObj value );

	void setSecUserName( String value );
	ISecurePubSecUserObj getSecUser();
	void setSecUser( ISecurePubSecUserObj value );

	void setSecSessionId( CFDbKeyHash256 value );
	ISecurePubSecSessionObj getSecSession();
	void setSecSession( ISecurePubSecSessionObj value );

	void logout();

	void minimizeMemory();

	public ISecureProtSchema getSecureProtBackingStore();
	public void setSecureProtBackingStore(ISecureProtSchema secureprotBackingStore);

	/**
	 *	Get the Cluster interface for the schema.
	 *
	 *	@return	The ISecureProtClusterTableObj interface implementation for the schema.
	 */
	ISecureProtClusterTableObj getClusterTableObj();

	/**
	 *	Get the ISOCcy interface for the schema.
	 *
	 *	@return	The ISecureProtISOCcyTableObj interface implementation for the schema.
	 */
	ISecureProtISOCcyTableObj getISOCcyTableObj();

	/**
	 *	Get the ISOCtry interface for the schema.
	 *
	 *	@return	The ISecureProtISOCtryTableObj interface implementation for the schema.
	 */
	ISecureProtISOCtryTableObj getISOCtryTableObj();

	/**
	 *	Get the ISOCtryCcy interface for the schema.
	 *
	 *	@return	The ISecureProtISOCtryCcyTableObj interface implementation for the schema.
	 */
	ISecureProtISOCtryCcyTableObj getISOCtryCcyTableObj();

	/**
	 *	Get the ISOCtryLang interface for the schema.
	 *
	 *	@return	The ISecureProtISOCtryLangTableObj interface implementation for the schema.
	 */
	ISecureProtISOCtryLangTableObj getISOCtryLangTableObj();

	/**
	 *	Get the ISOLang interface for the schema.
	 *
	 *	@return	The ISecureProtISOLangTableObj interface implementation for the schema.
	 */
	ISecureProtISOLangTableObj getISOLangTableObj();

	/**
	 *	Get the ISOTZone interface for the schema.
	 *
	 *	@return	The ISecureProtISOTZoneTableObj interface implementation for the schema.
	 */
	ISecureProtISOTZoneTableObj getISOTZoneTableObj();

	/**
	 *	Get the SecClusGrp interface for the schema.
	 *
	 *	@return	The ISecureProtSecClusGrpTableObj interface implementation for the schema.
	 */
	ISecureProtSecClusGrpTableObj getSecClusGrpTableObj();

	/**
	 *	Get the SecClusGrpMemb interface for the schema.
	 *
	 *	@return	The ISecureProtSecClusGrpMembTableObj interface implementation for the schema.
	 */
	ISecureProtSecClusGrpMembTableObj getSecClusGrpMembTableObj();

	/**
	 *	Get the SecClusRole interface for the schema.
	 *
	 *	@return	The ISecureProtSecClusRoleTableObj interface implementation for the schema.
	 */
	ISecureProtSecClusRoleTableObj getSecClusRoleTableObj();

	/**
	 *	Get the SecClusRoleMemb interface for the schema.
	 *
	 *	@return	The ISecureProtSecClusRoleMembTableObj interface implementation for the schema.
	 */
	ISecureProtSecClusRoleMembTableObj getSecClusRoleMembTableObj();

	/**
	 *	Get the SecSession interface for the schema.
	 *
	 *	@return	The ISecureProtSecSessionTableObj interface implementation for the schema.
	 */
	ISecureProtSecSessionTableObj getSecSessionTableObj();

	/**
	 *	Get the SecSysGrp interface for the schema.
	 *
	 *	@return	The ISecureProtSecSysGrpTableObj interface implementation for the schema.
	 */
	ISecureProtSecSysGrpTableObj getSecSysGrpTableObj();

	/**
	 *	Get the SecSysGrpInc interface for the schema.
	 *
	 *	@return	The ISecureProtSecSysGrpIncTableObj interface implementation for the schema.
	 */
	ISecureProtSecSysGrpIncTableObj getSecSysGrpIncTableObj();

	/**
	 *	Get the SecSysGrpMemb interface for the schema.
	 *
	 *	@return	The ISecureProtSecSysGrpMembTableObj interface implementation for the schema.
	 */
	ISecureProtSecSysGrpMembTableObj getSecSysGrpMembTableObj();

	/**
	 *	Get the SecSysRole interface for the schema.
	 *
	 *	@return	The ISecureProtSecSysRoleTableObj interface implementation for the schema.
	 */
	ISecureProtSecSysRoleTableObj getSecSysRoleTableObj();

	/**
	 *	Get the SecSysRoleEnables interface for the schema.
	 *
	 *	@return	The ISecureProtSecSysRoleEnablesTableObj interface implementation for the schema.
	 */
	ISecureProtSecSysRoleEnablesTableObj getSecSysRoleEnablesTableObj();

	/**
	 *	Get the SecSysRoleMemb interface for the schema.
	 *
	 *	@return	The ISecureProtSecSysRoleMembTableObj interface implementation for the schema.
	 */
	ISecureProtSecSysRoleMembTableObj getSecSysRoleMembTableObj();

	/**
	 *	Get the SecTentGrp interface for the schema.
	 *
	 *	@return	The ISecureProtSecTentGrpTableObj interface implementation for the schema.
	 */
	ISecureProtSecTentGrpTableObj getSecTentGrpTableObj();

	/**
	 *	Get the SecTentGrpMemb interface for the schema.
	 *
	 *	@return	The ISecureProtSecTentGrpMembTableObj interface implementation for the schema.
	 */
	ISecureProtSecTentGrpMembTableObj getSecTentGrpMembTableObj();

	/**
	 *	Get the SecTentRole interface for the schema.
	 *
	 *	@return	The ISecureProtSecTentRoleTableObj interface implementation for the schema.
	 */
	ISecureProtSecTentRoleTableObj getSecTentRoleTableObj();

	/**
	 *	Get the SecTentRoleMemb interface for the schema.
	 *
	 *	@return	The ISecureProtSecTentRoleMembTableObj interface implementation for the schema.
	 */
	ISecureProtSecTentRoleMembTableObj getSecTentRoleMembTableObj();

	/**
	 *	Get the SecUser interface for the schema.
	 *
	 *	@return	The ISecureProtSecUserTableObj interface implementation for the schema.
	 */
	ISecureProtSecUserTableObj getSecUserTableObj();

	/**
	 *	Get the SecUserEMConf interface for the schema.
	 *
	 *	@return	The ISecureProtSecUserEMConfTableObj interface implementation for the schema.
	 */
	ISecureProtSecUserEMConfTableObj getSecUserEMConfTableObj();

	/**
	 *	Get the SecUserPWReset interface for the schema.
	 *
	 *	@return	The ISecureProtSecUserPWResetTableObj interface implementation for the schema.
	 */
	ISecureProtSecUserPWResetTableObj getSecUserPWResetTableObj();

	/**
	 *	Get the SysCluster interface for the schema.
	 *
	 *	@return	The ISecureProtSysClusterTableObj interface implementation for the schema.
	 */
	ISecureProtSysClusterTableObj getSysClusterTableObj();

	/**
	 *	Get the TableInfo interface for the schema.
	 *
	 *	@return	The ISecureProtTableInfoTableObj interface implementation for the schema.
	 */
	ISecureProtTableInfoTableObj getTableInfoTableObj();

	/**
	 *	Get the Tenant interface for the schema.
	 *
	 *	@return	The ISecureProtTenantTableObj interface implementation for the schema.
	 */
	ISecureProtTenantTableObj getTenantTableObj();
}
