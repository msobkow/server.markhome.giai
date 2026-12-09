// Description: Java 25 Object interface for InterNet TopDomain.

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

package server.markhome.giai.v1_1.internet.internetobj;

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
import server.markhome.giai.v1_1.internet.internetpub.*;
import server.markhome.giai.v1_1.internet.internetprot.*;
import server.markhome.giai.v1_1.internet.internet.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.internet.internetprotobj.*;

public interface IInterNetTopDomainObj
	extends ICFAnyObj
{
	/**
	 *	Initially, the class code for an object is IInterNetTopDomain.CLASS_CODE, but the Obj layer relies on class code translation to map those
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
	 *	Realise this instance of a TopDomain.
	 *
	 *	@return	InterNetTopDomainObj instance which should be subsequently referenced.
	 */
	IInterNetTopDomainObj realise();

	/**
	 *	Forget this instance from the cache.
	 *	<p>
	 *	This method should only be invoked by implementation internals.
	 */
	void forget();

	/**
	 *	Re-read this instance by it's primary key.
	 *
	 *	@return	IInterNetTopDomainObj the reference to the cached or read (realised) instance.
	 */
	IInterNetTopDomainObj read();

	/**
	 *	Re-read this instance by it's primary key.
	 *
	 *	@return	IInterNetTopDomainObj the reference to the cached or read (realised) instance.
	 */
	IInterNetTopDomainObj read( boolean forceRead );

	/**
	 *	Initialize and return a locked edition of this TopDomain instance.
	 *
	 *	@return	The newly locked IInterNetTopDomainEditObj edition of this instance.
	 */
	IInterNetTopDomainEditObj beginEdit();

	/**
	 *	End this edition of this TopDomain instance.
	 *
	 *	@throws	CFNotSupportedException if you try to end a read-only view.
	 */
	void endEdit();

	/**
	 *	Get the current edition of this TopDomain instance.
	 *
	 *	@return	The IInterNetTopDomainEditObj edition of this instance.
	 */
	IInterNetTopDomainEditObj getEdit();

	/**
	 *	Get the current edition of this TopDomain instance as a IInterNetTopDomainEditObj.
	 *
	 *	@return	The IInterNetTopDomainEditObj edition of this instance.
	 */
	IInterNetTopDomainEditObj getEditAsTopDomain();

	/**
	 *	Get the IInterNetTopDomainTableObj table cache which manages this instance.
	 *
	 *	@return	IInterNetTopDomainTableObj table cache which manages this instance.
	 */
	IInterNetTopDomainTableObj getTopDomainTable();

	/**
	 *	Get the IInterNetSchemaObj schema cache which manages this instance.
	 *
	 *	@return	IInterNetSchemaObj schema cache which manages this instance.
	 */
	IInterNetSchemaObj getSchema();

	/**
	 *	Set the IInterNetSchemaObj schema cache which manages this instance.
	 *	Should only be used to install overloads of the buff implementation wired specifically to a transport implementation
	 *	that eventually hits a server running a JPA backend.
	 *
	 *	@param schema	IInterNetSchemaObj schema cache which manages this instance.
	 */
	void setSchema(IInterNetSchemaObj schema);

	/**
	 *	Get the IInterNetTopDomain instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	IInterNetTopDomain instance which currently backs this object.
	 */
	IInterNetTopDomain getRec();

	/**
	 *	Internal use only.
	 */
	void setRec( IInterNetTopDomain value );

	/**
	 *	Get the IInterNetTopDomain instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	IInterNetTopDomain instance which currently backs this object.
	 */
	IInterNetTopDomain getTopDomainRec();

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
	 *	Get the required IInterNetTenantObj instance referenced by the Tenant key.
	 *
	 *	@return	The required IInterNetTenantObj instance referenced by the Tenant key.
	 */
	ISecureTenantObj getRequiredOwnerTenant();

	/**
	 *	Get the required ISecureTenantObj instance referenced by the Tenant key.
	 *
	 *	@return	The required ISecureTenantObj instance referenced by the Tenant key.
	 */
	ISecureTenantObj getRequiredOwnerTenant( boolean forceRead );

	/**
	 *	Get the required IInterNetTldObj instance referenced by the ParentTld key.
	 *
	 *	@return	The required IInterNetTldObj instance referenced by the ParentTld key.
	 */
	IInterNetTldObj getRequiredContainerParentTld();

	/**
	 *	Get the required IInterNetTldObj instance referenced by the ParentTld key.
	 *
	 *	@return	The required IInterNetTldObj instance referenced by the ParentTld key.
	 */
	IInterNetTldObj getRequiredContainerParentTld( boolean forceRead );

	/**
	 *	Get the array of optional IInterNetTopProjectObj array of instances referenced by the TopProject key.
	 *
	 *	@return	The optional IInterNetTopProjectObj[] array of instances referenced by the TopProject key.
	 */
	List<IInterNetTopProjectObj> getOptionalComponentsTopProject();

	/**
	 *	Get the array of optional IInterNetTopProjectObj array of instances referenced by the TopProject key.
	 *
	 *	@return	The optional IInterNetTopProjectObj[] array of instances referenced by the TopProject key.
	 */
	List<IInterNetTopProjectObj> getOptionalComponentsTopProject( boolean forceRead );

	/**
	 *	Get the array of optional IInterNetLicenseObj array of instances referenced by the License key.
	 *
	 *	@return	The optional IInterNetLicenseObj[] array of instances referenced by the License key.
	 */
	List<IInterNetLicenseObj> getOptionalComponentsLicense();

	/**
	 *	Get the array of optional IInterNetLicenseObj array of instances referenced by the License key.
	 *
	 *	@return	The optional IInterNetLicenseObj[] array of instances referenced by the License key.
	 */
	List<IInterNetLicenseObj> getOptionalComponentsLicense( boolean forceRead );

	/**
	 *	Get the required ICFKeyHash384 attribute Id.
	 *
	 *	@return	The required ICFKeyHash384 attribute Id.
	 */
	ICFKeyHash384 getRequiredId();

	/**
	 *	Get the required ICFKeyHash384 attribute TenantId.
	 *
	 *	@return	The required ICFKeyHash384 attribute TenantId.
	 */
	ICFKeyHash384 getRequiredTenantId();

	/**
	 *	Get the required ICFKeyHash384 attribute TldId.
	 *
	 *	@return	The required ICFKeyHash384 attribute TldId.
	 */
	ICFKeyHash384 getRequiredTldId();

	/**
	 *	Get the required String attribute Name.
	 *
	 *	@return	The required String attribute Name.
	 */
	String getRequiredName();

	/**
	 *	Get the optional String attribute Description.
	 *
	 *	@return	The optional String attribute Description.
	 */
	String getOptionalDescription();

	/**
	 *	Internal use only.
	 */
	void copyPKeyToRec();

	/**
	 *	Internal use only.
	 */
	void copyRecToPKey();

}
