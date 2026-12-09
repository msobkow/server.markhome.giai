// Description: Java 25 Object interface for Secure Cluster.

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
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.secure.secureprotobj.*;

public interface ISecureClusterObj
	extends ICFAnyObj
{
	/**
	 *	Initially, the class code for an object is ISecureCluster.CLASS_CODE, but the Obj layer relies on class code translation to map those
	 *	backing store entities to a runtime set of front-facing classcodes that the clients download and use when talking to the server implementing this code base.
	 *
	 *	@return The runtime class code used by this object. Only after the system is fully booted are these values stable and reliable.
	 */
	int getClassCode();
	/**
	 *	Get the user who created this instance.
	 *
	 *	@return	The ISecureSecUserObj instance who created this instance.
	 */
	ISecureSecUserObj getCreatedBy();

	/**
	 *	Get the LocalDateTime this instance was created.
	 *
	 *	@return	The LocalDateTime value for the creation time of the instance.
	 */
	LocalDateTime getCreatedAt();

	/**
	 *	Get the user who updated this instance.
	 *
	 *	@return	The ISecureSecUserObj instance who updated this instance.
	 */
	ISecureSecUserObj getUpdatedBy();

	/**
	 *	Get the LocalDateTime date-time this instance was updated.
	 *
	 *	@return	The LocalDateTime value for the create time of the instance.
	 */
	LocalDateTime getUpdatedAt();
	/**
	 *	Realise this instance of a Cluster.
	 *
	 *	@return	SecureClusterObj instance which should be subsequently referenced.
	 */
	ISecureClusterObj realise();

	/**
	 *	Forget this instance from the cache.
	 *	<p>
	 *	This method should only be invoked by implementation internals.
	 */
	void forget();

	/**
	 *	Re-read this instance by it's primary key.
	 *
	 *	@return	ISecureClusterObj the reference to the cached or read (realised) instance.
	 */
	ISecureClusterObj read();

	/**
	 *	Re-read this instance by it's primary key.
	 *
	 *	@return	ISecureClusterObj the reference to the cached or read (realised) instance.
	 */
	ISecureClusterObj read( boolean forceRead );

	/**
	 *	Initialize and return a locked edition of this Cluster instance.
	 *
	 *	@return	The newly locked ISecureClusterEditObj edition of this instance.
	 */
	ISecureClusterEditObj beginEdit();

	/**
	 *	End this edition of this Cluster instance.
	 *
	 *	@throws	CFNotSupportedException if you try to end a read-only view.
	 */
	void endEdit();

	/**
	 *	Get the current edition of this Cluster instance.
	 *
	 *	@return	The ISecureClusterEditObj edition of this instance.
	 */
	ISecureClusterEditObj getEdit();

	/**
	 *	Get the current edition of this Cluster instance as a ISecureClusterEditObj.
	 *
	 *	@return	The ISecureClusterEditObj edition of this instance.
	 */
	ISecureClusterEditObj getEditAsCluster();

	/**
	 *	Get the ISecureClusterTableObj table cache which manages this instance.
	 *
	 *	@return	ISecureClusterTableObj table cache which manages this instance.
	 */
	ISecureClusterTableObj getClusterTable();

	/**
	 *	Get the ISecureSchemaObj schema cache which manages this instance.
	 *
	 *	@return	ISecureSchemaObj schema cache which manages this instance.
	 */
	ISecureSchemaObj getSchema();

	/**
	 *	Set the ISecureSchemaObj schema cache which manages this instance.
	 *	Should only be used to install overloads of the buff implementation wired specifically to a transport implementation
	 *	that eventually hits a server running a JPA backend.
	 *
	 *	@param schema	ISecureSchemaObj schema cache which manages this instance.
	 */
	void setSchema(ISecureSchemaObj schema);

	/**
	 *	Get the ISecureCluster instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	ISecureCluster instance which currently backs this object.
	 */
	ISecureCluster getRec();

	/**
	 *	Internal use only.
	 */
	void setRec( ISecureCluster value );

	/**
	 *	Get the ISecureCluster instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	ISecureCluster instance which currently backs this object.
	 */
	ISecureCluster getClusterRec();

	/**
	 *	Get the primary key of this instance.
	 *
	 *	@return	$implCommaIJavaOptAtomType$ primary key for this instance.
	 */
	$implCommaIJavaOptAtomType$ getPKey();

	/**
	 *	Set the primary key of this instance.
	 *	<p>
	 *	This method should only be invoked by implementation internals.
	 *
	 *	@param $implCommaIJavaOptAtomType$ primary key value for this instance.
	 */
	void setPKey( $implCommaIJavaOptAtomType$ value );

	/**
	 *	Is this a new instance?
	 *
	 *	@return	True if this is a new instance, otherwise false if it has
	 *		been read, locked, or created.
	 */
	boolean getIsNew();

	/**
	 *	Indicate whether this is a new instance.
	 *	<p>
	 *	This method should only be used by implementation internals.
	 *
	 *	@param	True if this is a new instance, otherwise false.
	 */
	void setIsNew( boolean value );

	/**
	 *	Get the array of optional ISecureTenantObj array of instances referenced by the Tenant key.
	 *
	 *	@return	The optional ISecureTenantObj[] array of instances referenced by the Tenant key.
	 */
	List<ISecureTenantObj> getOptionalComponentsTenant();

	/**
	 *	Get the array of optional ISecureTenantObj array of instances referenced by the Tenant key.
	 *
	 *	@return	The optional ISecureTenantObj[] array of instances referenced by the Tenant key.
	 */
	List<ISecureTenantObj> getOptionalComponentsTenant( boolean forceRead );

	/**
	 *	Get the array of optional ISecureSecClusGrpObj array of instances referenced by the SecGroup key.
	 *
	 *	@return	The optional ISecureSecClusGrpObj[] array of instances referenced by the SecGroup key.
	 */
	List<ISecureSecClusGrpObj> getOptionalComponentsSecGroup();

	/**
	 *	Get the array of optional ISecureSecClusGrpObj array of instances referenced by the SecGroup key.
	 *
	 *	@return	The optional ISecureSecClusGrpObj[] array of instances referenced by the SecGroup key.
	 */
	List<ISecureSecClusGrpObj> getOptionalComponentsSecGroup( boolean forceRead );

	/**
	 *	Get the array of optional ISecureSecClusRoleObj array of instances referenced by the SecRole key.
	 *
	 *	@return	The optional ISecureSecClusRoleObj[] array of instances referenced by the SecRole key.
	 */
	List<ISecureSecClusRoleObj> getOptionalComponentsSecRole();

	/**
	 *	Get the array of optional ISecureSecClusRoleObj array of instances referenced by the SecRole key.
	 *
	 *	@return	The optional ISecureSecClusRoleObj[] array of instances referenced by the SecRole key.
	 */
	List<ISecureSecClusRoleObj> getOptionalComponentsSecRole( boolean forceRead );

	/**
	 *	Get the array of optional ISecureSysClusterObj array of instances referenced by the SysCluster key.
	 *
	 *	@return	The optional ISecureSysClusterObj[] array of instances referenced by the SysCluster key.
	 */
	List<ISecureSysClusterObj> getOptionalComponentsSysCluster();

	/**
	 *	Get the array of optional ISecureSysClusterObj array of instances referenced by the SysCluster key.
	 *
	 *	@return	The optional ISecureSysClusterObj[] array of instances referenced by the SysCluster key.
	 */
	List<ISecureSysClusterObj> getOptionalComponentsSysCluster( boolean forceRead );

	/**
	 *	Get the required ICFKeyHash384 attribute Id.
	 *
	 *	@return	The required ICFKeyHash384 attribute Id.
	 */
	ICFKeyHash384 getRequiredId();

	/**
	 *	Get the required String attribute FullDomName.
	 *
	 *	@return	The required String attribute FullDomName.
	 */
	String getRequiredFullDomName();

	/**
	 *	Get the required String attribute Description.
	 *
	 *	@return	The required String attribute Description.
	 */
	String getRequiredDescription();

	/**
	 *	Internal use only.
	 */
	void copyPKeyToRec();

	/**
	 *	Internal use only.
	 */
	void copyRecToPKey();

}
