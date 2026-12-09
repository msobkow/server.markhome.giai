// Description: Java 25 Object interface for InterNetProt MajorVersion.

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

package server.markhome.giai.v1_1.internet.internetprotobj;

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
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;

public interface IInterNetProtMajorVersionObj
	extends ICFAnyObj
{
	/**
	 *	Initially, the class code for an object is IInterNetProtMajorVersion.CLASS_CODE, but the Obj layer relies on class code translation to map those
	 *	backing store entities to a runtime set of front-facing classcodes that the clients download and use when talking to the server implementing this code base.
	 *
	 *	@return The runtime class code used by this object. Only after the system is fully booted are these values stable and reliable.
	 */
	int getClassCode();
	/**
	 *	Get the user who created this instance.
	 *
	 *	@return	The ISecurePubSecUserObj instance who created this instance.
	 */
	ISecurePubSecUserObj getCreatedBy();

	/**
	 *	Get the LocalDateTime this instance was created.
	 *
	 *	@return	The LocalDateTime value for the creation time of the instance.
	 */
	LocalDateTime getCreatedAt();

	/**
	 *	Get the user who updated this instance.
	 *
	 *	@return	The ISecurePubSecUserObj instance who updated this instance.
	 */
	ISecurePubSecUserObj getUpdatedBy();

	/**
	 *	Get the LocalDateTime date-time this instance was updated.
	 *
	 *	@return	The LocalDateTime value for the create time of the instance.
	 */
	LocalDateTime getUpdatedAt();
	/**
	 *	Realise this instance of a MajorVersion.
	 *
	 *	@return	InterNetProtMajorVersionObj instance which should be subsequently referenced.
	 */
	IInterNetProtMajorVersionObj realise();

	/**
	 *	Forget this instance from the cache.
	 *	<p>
	 *	This method should only be invoked by implementation internals.
	 */
	void forget();

	/**
	 *	Re-read this instance by it's primary key.
	 *
	 *	@return	IInterNetProtMajorVersionObj the reference to the cached or read (realised) instance.
	 */
	IInterNetProtMajorVersionObj read();

	/**
	 *	Re-read this instance by it's primary key.
	 *
	 *	@return	IInterNetProtMajorVersionObj the reference to the cached or read (realised) instance.
	 */
	IInterNetProtMajorVersionObj read( boolean forceRead );

	/**
	 *	Initialize and return a locked edition of this MajorVersion instance.
	 *
	 *	@return	The newly locked IInterNetProtMajorVersionEditObj edition of this instance.
	 */
	IInterNetProtMajorVersionEditObj beginEdit();

	/**
	 *	End this edition of this MajorVersion instance.
	 *
	 *	@throws	CFNotSupportedException if you try to end a read-only view.
	 */
	void endEdit();

	/**
	 *	Get the current edition of this MajorVersion instance.
	 *
	 *	@return	The IInterNetProtMajorVersionEditObj edition of this instance.
	 */
	IInterNetProtMajorVersionEditObj getEdit();

	/**
	 *	Get the current edition of this MajorVersion instance as a IInterNetProtMajorVersionEditObj.
	 *
	 *	@return	The IInterNetProtMajorVersionEditObj edition of this instance.
	 */
	IInterNetProtMajorVersionEditObj getEditAsMajorVersion();

	/**
	 *	Get the IInterNetProtMajorVersionTableObj table cache which manages this instance.
	 *
	 *	@return	IInterNetProtMajorVersionTableObj table cache which manages this instance.
	 */
	IInterNetProtMajorVersionTableObj getMajorVersionTable();

	/**
	 *	Get the IInterNetProtSchemaObj schema cache which manages this instance.
	 *
	 *	@return	IInterNetProtSchemaObj schema cache which manages this instance.
	 */
	IInterNetProtSchemaObj getSchema();

	/**
	 *	Set the IInterNetProtSchemaObj schema cache which manages this instance.
	 *	Should only be used to install overloads of the buff implementation wired specifically to a transport implementation
	 *	that eventually hits a server running a JPA backend.
	 *
	 *	@param schema	IInterNetProtSchemaObj schema cache which manages this instance.
	 */
	void setSchema(IInterNetProtSchemaObj schema);

	/**
	 *	Get the IInterNetProtMajorVersion instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	IInterNetProtMajorVersion instance which currently backs this object.
	 */
	IInterNetProtMajorVersion getRec();

	/**
	 *	Internal use only.
	 */
	void setRec( IInterNetProtMajorVersion value );

	/**
	 *	Get the IInterNetProtMajorVersion instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	IInterNetProtMajorVersion instance which currently backs this object.
	 */
	IInterNetProtMajorVersion getMajorVersionRec();

	/**
	 *	Get the primary key of this instance.
	 *
	 *	@return	CFDbKeyHash384 primary key for this instance.
	 */
	CFDbKeyHash384 getPKey();

	/**
	 *	Set the primary key of this instance.
	 *	<p>
	 *	This method should only be invoked by implementation internals.
	 *
	 *	@param CFDbKeyHash384 primary key value for this instance.
	 */
	void setPKey( CFDbKeyHash384 value );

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
	 *	Get the required IInterNetProtTenantObj instance referenced by the Tenant key.
	 *
	 *	@return	The required IInterNetProtTenantObj instance referenced by the Tenant key.
	 */
	ISecurePubTenantObj getRequiredOwnerTenant();

	/**
	 *	Get the required ISecureProtTenantObj instance referenced by the Tenant key.
	 *
	 *	@return	The required ISecureProtTenantObj instance referenced by the Tenant key.
	 */
	ISecurePubTenantObj getRequiredOwnerTenant( boolean forceRead );

	/**
	 *	Get the required IInterNetProtSubProjectObj instance referenced by the ParentSPrj key.
	 *
	 *	@return	The required IInterNetProtSubProjectObj instance referenced by the ParentSPrj key.
	 */
	IInterNetProtSubProjectObj getRequiredContainerParentSPrj();

	/**
	 *	Get the required IInterNetProtSubProjectObj instance referenced by the ParentSPrj key.
	 *
	 *	@return	The required IInterNetProtSubProjectObj instance referenced by the ParentSPrj key.
	 */
	IInterNetProtSubProjectObj getRequiredContainerParentSPrj( boolean forceRead );

	/**
	 *	Get the array of optional IInterNetProtMinorVersionObj array of instances referenced by the MinorVer key.
	 *
	 *	@return	The optional IInterNetProtMinorVersionObj[] array of instances referenced by the MinorVer key.
	 */
	List<IInterNetProtMinorVersionObj> getOptionalComponentsMinorVer();

	/**
	 *	Get the array of optional IInterNetProtMinorVersionObj array of instances referenced by the MinorVer key.
	 *
	 *	@return	The optional IInterNetProtMinorVersionObj[] array of instances referenced by the MinorVer key.
	 */
	List<IInterNetProtMinorVersionObj> getOptionalComponentsMinorVer( boolean forceRead );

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
	 *	Get the required ICFKeyHash384 attribute SubProjectId.
	 *
	 *	@return	The required ICFKeyHash384 attribute SubProjectId.
	 */
	ICFKeyHash384 getRequiredSubProjectId();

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
