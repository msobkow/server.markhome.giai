// Description: Java 25 Instance Edit Object interface for InterNet TopDomain.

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
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.internet.internetpub.*;
import server.markhome.giai.v1_1.internet.internetpub.*;
import server.markhome.giai.v1_1.internet.internetprot.*;
import server.markhome.giai.v1_1.internet.internet.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.internet.internetprotobj.*;

public interface IInterNetTopDomainEditObj
	extends IInterNetTopDomainObj
{
	/*
	 *	Get the original for this edition as the base type for the class hierarchy.
	 *
	 *	@return The original, non-modifiable instance as a base IInterNetTopDomainObj.
	 */
	IInterNetTopDomainObj getOrig();

	/*
	 *	Get the original for this edition cast as the specified type.
	 *
	 *	@return The original, non-modifiable instance cast to a IInterNetTopDomainObj.
	 */
	IInterNetTopDomainObj getOrigAsTopDomain();

	/*
	 *	create() may return a different instance than the
	 *	one used to invoke the operation.  All future references
	 *	should be to the returned instance, not the original
	 *	invoker.  You should lose all references to the original
	 *	invoker.
	 *
	 *	@return The created instance.
	 */
	IInterNetTopDomainObj create();

	/*
	 *	Update the instance.
	 */
	InterNetTopDomainEditObj update();

	/*
	 *	Delete the instance.
	 */
	InterNetTopDomainEditObj deleteInstance();

	/**
	 *	Set the user who created this instance.
	 *
	 *	@param	value	The ISecureSecUserObj instance who created this instance.
	 */
	void setCreatedBy( ISecureSecUserObj value );

	/**
	 *	Set the Calendar date-time this instance was created.
	 *
	 *	@param	value	The Calendar value for the create time of the instance.
	 */
	void setCreatedAt( LocalDateTime value );

	/**
	 *	Set the user who updated this instance.
	 *
	 *	@param	value	The ISecureSecUserObj instance who updated this instance.
	 */
	void setUpdatedBy( ISecureSecUserObj value );

	/**
	 *	Set the Calendar date-time this instance was updated.
	 *
	 *	@param	value	The Calendar value for the create time of the instance.
	 */
	void setUpdatedAt( LocalDateTime value );

	/**
	 *	Get the ISecureTenantObj instance referenced by the Tenant key.
	 *
	 *	@return	The ISecureTenantObj instance referenced by the Tenant key.
	 */
	ISecureTenantObj getRequiredOwnerTenant();

	/**
	 *	Get the required ISecureTenantObj instance referenced by the Tenant key.
	 *
	 *	@return	The required ISecureTenantObj instance referenced by the Tenant key.
	 */
	ISecureTenantObj getRequiredOwnerTenant( boolean forceRead );

	/**
	 *	Set the ISecureTenantObj instance referenced by the Tenant key.
	 *
	 *	@param	value	the ISecureTenantObj instance to be referenced by the Tenant key.
	 */
	void setRequiredOwnerTenant( ISecureTenantObj value );

	/**
	 *	Get the IInterNetTldObj instance referenced by the ParentTld key.
	 *
	 *	@return	The IInterNetTldObj instance referenced by the ParentTld key.
	 */
	IInterNetTldObj getRequiredContainerParentTld();

	/**
	 *	Get the required IInterNetTldObj instance referenced by the ParentTld key.
	 *
	 *	@return	The required IInterNetTldObj instance referenced by the ParentTld key.
	 */
	IInterNetTldObj getRequiredContainerParentTld( boolean forceRead );

	/**
	 *	Set the IInterNetTldObj instance referenced by the ParentTld key.
	 *
	 *	@param	value	the IInterNetTldObj instance to be referenced by the ParentTld key.
	 */
	void setRequiredContainerParentTld( IInterNetTldObj value );

	/**
	 *	Get a list IInterNetTopProjectObj instances referenced by the TopProject key.
	 *
	 *	@return	The (potentially empty) list of IInterNetTopProjectObj instances referenced by the TopProject key.
	 */
	List<IInterNetTopProjectObj> getOptionalComponentsTopProject();

	/**
	 *	Get a list IInterNetLicenseObj instances referenced by the License key.
	 *
	 *	@return	The (potentially empty) list of IInterNetLicenseObj instances referenced by the License key.
	 */
	List<IInterNetLicenseObj> getOptionalComponentsLicense();

	/**
	 *	Get the required ICFKeyHash384 attribute Id.
	 *
	 *	@return	The required ICFKeyHash384 attribute Id.
	 */
	ICFKeyHash384 getRequiredId();

	/**
	 *	Set the required ICFKeyHash384 attribute Id.
	 *
	 *	@param value The required ICFKeyHash384 attribute Id value to be applied.
	 */
	void setRequiredId(ICFKeyHash384 value);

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
	 *	Set the required String attribute Name.
	 *
	 *	@param value The required String attribute Name value to be applied.
	 */
	void setRequiredName(String value);

	/**
	 *	Get the optional String attribute Description.
	 *
	 *	@return	The optional String attribute Description.
	 */
	String getOptionalDescription();

	/**
	 *	Set the optional String attribute Description.
	 *
	 *	@param value The optional String attribute Description value to be applied.
	 */
	void setOptionalDescription(String value);

	public void copyRecToOrig();
	public void copyOrigToRec();

}
