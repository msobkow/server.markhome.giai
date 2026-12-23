/*
 *	server.markhome.giai.v1_1.ycf.v3_1.secure.secure - MSS Code Factory 2.13 Fractally Defined Security Interfaces And Implementations
 *	(the "Commercial License") from Mark Stephen Sobkow. You may not use this file nor derive variations
 *	of it except in compliance with the License or Commercial License.
 *
 *
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GiAI-1.1-Ethical-General-Public-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GiAI-1.1-Ethical-Library-General-Public-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Ethical-Commercial-Development-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Ethical-Commercial-Deployment-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Ethical-Commercial-Distribution-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Transferrable-Ethical-Commercial-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GNU-GPL-3.0-With-Classpath-Exception-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GNU-LGPL-3.0-With-Classpath-Exception-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/APACHE-2.0-License.txt
 *
 *	You may obtain a copy of the License at:
 *
 *	    http://gnu.org/
 *
 *	The terms of the Commercial Licenses are tailored to the needs of the client.
 *
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses
 *	is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or
 *	implied.  See the Licenses for the specific language governing permissions and limitations under the Licenses.
 *
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code,
 *	please contact Mark Stephen Sobkow for a commercial license at mark.sobkow@gmail.com
 *
 *	SPDX-License-Identifier: GPL-3.0
 */

package server.markhome.giai.v1_1.ycf.v3_1.secure.secure;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.util.*;
import server.markhome.giai.v1_1.ycf.v2_13.cflib.cflib.*;
import server.markhome.giai.v1_1.ycf.v2_13.cflib.cflib.xml.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfsec.cfsec.*;

public interface ICFSecSchemaObj
{
	CFSecAuthorization getAuthorization();
	void setAuthorization( CFSecAuthorization value );

	ICFSecSchema getBackingStore();
	void setBackingStore( ICFSecSchema value );

	String getSchemaName();

	void setSecClusterName( String value );
	ICFSecClusterObj getSecCluster();
	void setSecCluster( ICFSecClusterObj value );

	void setSecTenantName( String value );
	ICFSecTenantObj getSecTenant();
	void setSecTenant( ICFSecTenantObj value );

	void setSecUserName( String value );
	ICFSecSecUserObj getSecUser();
	void setSecUser( ICFSecSecUserObj value );

	void setSecSessionId( UUID value );
	ICFSecSecSessionObj getSecSession();
	void setSecSession( ICFSecSecSessionObj value );

	boolean isConnected();
	boolean connect();
	boolean connect( String username, String password );
	boolean connect( String clusterName, String tenantName, String secUserName, String password );
	void disconnect( boolean doCommit );
	void logout();

	void minimizeMemory();

	String fileImport( String fileName, String fileContent );

	/**
	 *	When you first connect to a database, you can opt to specify a database
	 *	name to be used by the session.
	 */
	String getDbSchemaName();

	/**
	 *	PostgreSQL coerces database schema names to lowercase for consistency.
	 */
	String getLowerDbSchemaName();

	/**
	 *	When you set the database name, the database-specific implementation
	 *	of this method does a "commit; use database"-type sequence to change
	 *	to the target database.  This should be specified globally for all
	 *	database connections in a given cluster, so that all of
	 *	the application implementation clients are using the same database instance
	 *	regardless of what's been provided by the cust client implementation,
	 *	be it as a Java application or a web interface written using JEE.
	 */
	void setDbSchemaName( String argDbSchemaName );

	/**
	 *	If a transaction is already opened for the schema connection,
	 *	return false.  If a new transaction is successfully opened,
	 *	return true.  Otherwise throw a RuntimeException detailing
	 *	why a transaction could not be initiated.
	 *
	 *	This permits the database persistence implementations to
	 *	switch between participating in an existing transaction
	 *	or implementing an implicit atomic transaction that is
	 *	committed or rolled back before the method returns:
	 *
	 *		boolean txnInitiated = false;
	 *		try {
	 *			txnInitiated = schema.beginTransaction();
	 *			... business logic and presentation code ...
	 *			if( txnInitiated ) {
	 *				schema.commit();
	 *			}
	 *		}
	 *		catch( RuntimeException e ) {
	 *			if( txnInitiated ) {
	 *				try {
	 *					schema.rollback();
	 *				}
	 *				catch( RuntimeException e ) {
	 *				}
	 *			}
	 *			... report exception or throw exception with cause ...
	 *		}
	 *
	 *	As the current web-form focused implementation will be managing
	 *	the transactions in the Servlet page response, I don't need to
	 *	implement the atomic transaction wrappers yet.
	 */
	boolean isTransactionOpen();
	boolean beginTransaction();
	void commit();
	void rollback();

	/**
	 *	Release any prepared statements acquired by this connection.
	 *	<p>
	 *	Resets the prepared statements so they can acquire the new value of
	 *	<tt>setDbSchemaName()</tt>.
	 */
	void releasePreparedStatements();
	/**
	 *	Get the Cluster interface for the schema.
	 *
	 *	@return	The ICFSecClusterTableObj interface implementation for the schema.
	 */
	ICFSecClusterTableObj getClusterTableObj();

	/**
	 *	Get the HostNode interface for the schema.
	 *
	 *	@return	The ICFSecHostNodeTableObj interface implementation for the schema.
	 */
	ICFSecHostNodeTableObj getHostNodeTableObj();

	/**
	 *	Get the ISOCcy interface for the schema.
	 *
	 *	@return	The ICFSecISOCcyTableObj interface implementation for the schema.
	 */
	ICFSecISOCcyTableObj getISOCcyTableObj();

	/**
	 *	Get the ISOCtry interface for the schema.
	 *
	 *	@return	The ICFSecISOCtryTableObj interface implementation for the schema.
	 */
	ICFSecISOCtryTableObj getISOCtryTableObj();

	/**
	 *	Get the ISOCtryCcy interface for the schema.
	 *
	 *	@return	The ICFSecISOCtryCcyTableObj interface implementation for the schema.
	 */
	ICFSecISOCtryCcyTableObj getISOCtryCcyTableObj();

	/**
	 *	Get the ISOCtryLang interface for the schema.
	 *
	 *	@return	The ICFSecISOCtryLangTableObj interface implementation for the schema.
	 */
	ICFSecISOCtryLangTableObj getISOCtryLangTableObj();

	/**
	 *	Get the ISOLang interface for the schema.
	 *
	 *	@return	The ICFSecISOLangTableObj interface implementation for the schema.
	 */
	ICFSecISOLangTableObj getISOLangTableObj();

	/**
	 *	Get the ISOTZone interface for the schema.
	 *
	 *	@return	The ICFSecISOTZoneTableObj interface implementation for the schema.
	 */
	ICFSecISOTZoneTableObj getISOTZoneTableObj();

	/**
	 *	Get the SecApp interface for the schema.
	 *
	 *	@return	The ICFSecSecAppTableObj interface implementation for the schema.
	 */
	ICFSecSecAppTableObj getSecAppTableObj();

	/**
	 *	Get the SecDevice interface for the schema.
	 *
	 *	@return	The ICFSecSecDeviceTableObj interface implementation for the schema.
	 */
	ICFSecSecDeviceTableObj getSecDeviceTableObj();

	/**
	 *	Get the SecForm interface for the schema.
	 *
	 *	@return	The ICFSecSecFormTableObj interface implementation for the schema.
	 */
	ICFSecSecFormTableObj getSecFormTableObj();

	/**
	 *	Get the SecGroup interface for the schema.
	 *
	 *	@return	The ICFSecSecGroupTableObj interface implementation for the schema.
	 */
	ICFSecSecGroupTableObj getSecGroupTableObj();

	/**
	 *	Get the SecGroupForm interface for the schema.
	 *
	 *	@return	The ICFSecSecGroupFormTableObj interface implementation for the schema.
	 */
	ICFSecSecGroupFormTableObj getSecGroupFormTableObj();

	/**
	 *	Get the SecGrpInc interface for the schema.
	 *
	 *	@return	The ICFSecSecGrpIncTableObj interface implementation for the schema.
	 */
	ICFSecSecGrpIncTableObj getSecGrpIncTableObj();

	/**
	 *	Get the SecGrpMemb interface for the schema.
	 *
	 *	@return	The ICFSecSecGrpMembTableObj interface implementation for the schema.
	 */
	ICFSecSecGrpMembTableObj getSecGrpMembTableObj();

	/**
	 *	Get the SecSession interface for the schema.
	 *
	 *	@return	The ICFSecSecSessionTableObj interface implementation for the schema.
	 */
	ICFSecSecSessionTableObj getSecSessionTableObj();

	/**
	 *	Get the SecUser interface for the schema.
	 *
	 *	@return	The ICFSecSecUserTableObj interface implementation for the schema.
	 */
	ICFSecSecUserTableObj getSecUserTableObj();

	/**
	 *	Get the Service interface for the schema.
	 *
	 *	@return	The ICFSecServiceTableObj interface implementation for the schema.
	 */
	ICFSecServiceTableObj getServiceTableObj();

	/**
	 *	Get the ServiceType interface for the schema.
	 *
	 *	@return	The ICFSecServiceTypeTableObj interface implementation for the schema.
	 */
	ICFSecServiceTypeTableObj getServiceTypeTableObj();

	/**
	 *	Get the SysCluster interface for the schema.
	 *
	 *	@return	The ICFSecSysClusterTableObj interface implementation for the schema.
	 */
	ICFSecSysClusterTableObj getSysClusterTableObj();

	/**
	 *	Get the TSecGroup interface for the schema.
	 *
	 *	@return	The ICFSecTSecGroupTableObj interface implementation for the schema.
	 */
	ICFSecTSecGroupTableObj getTSecGroupTableObj();

	/**
	 *	Get the TSecGrpInc interface for the schema.
	 *
	 *	@return	The ICFSecTSecGrpIncTableObj interface implementation for the schema.
	 */
	ICFSecTSecGrpIncTableObj getTSecGrpIncTableObj();

	/**
	 *	Get the TSecGrpMemb interface for the schema.
	 *
	 *	@return	The ICFSecTSecGrpMembTableObj interface implementation for the schema.
	 */
	ICFSecTSecGrpMembTableObj getTSecGrpMembTableObj();

	/**
	 *	Get the Tenant interface for the schema.
	 *
	 *	@return	The ICFSecTenantTableObj interface implementation for the schema.
	 */
	ICFSecTenantTableObj getTenantTableObj();
}
