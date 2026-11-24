// Description: Java 25 Object interface for GiKbProt Tenant.

/*
 *	server.markhome.giai.GiKb
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation 1.1 Fractal GiKb
 *	
 *	Copyright 2016-2027 Mark Stephen Sobkow
 *	
 *	This file is part of the Guided Intelligence Architecture Implementation 1.1 Fractal GiKb.
 *	
 *	Guided Intelligence Architecture Implementation Fractal GiKb is available under dual commercial
 *	license from Mark Stephen Sobkow, or under the terms of the GNU General Public License, Version 3
 *	or later with classpath exception.
 *	
 *	Yorkton Code Fractal GiKb is free software: you can redistribute it and/or
 *	modify it under the terms of the GNU General Public License as published by the Free
 *	Software Foundation, either version 3 of the License, or (at your option) any later version.
 *	
 *	Guided Intelligence Architecture Implementation Fractal GiKb is distributed in the hope that it will be useful,
 *	but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A
 *	PARTICULAR PURPOSE express or implied unless required by Canadian Software Standards or
 *	International Law and Treaties.
 *	
 *	You should have received a copy of the GNU General Public License along with
 *	Guided Intelligence Architecture Implementation Fractal GiKb.  If not, see https://www.gnu.org/licenses/.
 *	
 *	If you wish to modify and use this code without publishing your changes,
 *	or integrate it with proprietary code, please contact Mark Stephen Sobkow
 *	for a commercial license at mark.sobkow@gmail.com
 */

package server.markhome.giai.v1_1.gikb.gikbprotobj;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;

import server.markhome.giai.v1_1.gikb.gikbpub.*;
import server.markhome.giai.v1_1.gikb.gikbprot.*;
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;

public interface IGiKbProtTenantObj
	extends ICFAnyObj
{
	/**
	 *	Initially, the class code for an object is IGiKbProtTenant.CLASS_CODE, but the Obj layer relies on class code translation to map those
	 *	backing store entities to a runtime set of front-facing classcodes that the clients download and use when talking to the server implementing this code base.
	 *
	 *	@return The runtime class code used by this object. Only after the system is fully booted are these values stable and reliable.
	 */
	int getClassCode();
	/**
	 *	Get the user who created this instance.
	 *
	 *	@return	The IGiKbProtSecUserObj instance who created this instance.
	 */
	IGiKbProtSecUserObj getCreatedBy();

	/**
	 *	Get the LocalDateTime this instance was created.
	 *
	 *	@return	The LocalDateTime value for the creation time of the instance.
	 */
	LocalDateTime getCreatedAt();

	/**
	 *	Get the user who updated this instance.
	 *
	 *	@return	The IGiKbProtSecUserObj instance who updated this instance.
	 */
	IGiKbProtSecUserObj getUpdatedBy();

	/**
	 *	Get the LocalDateTime date-time this instance was updated.
	 *
	 *	@return	The LocalDateTime value for the create time of the instance.
	 */
	LocalDateTime getUpdatedAt();
	/**
	 *	Realise this instance of a Tenant.
	 *
	 *	@return	GiKbProtTenantObj instance which should be subsequently referenced.
	 */
	IGiKbProtTenantObj realise();

	/**
	 *	Forget this instance from the cache.
	 *	<p>
	 *	This method should only be invoked by implementation internals.
	 */
	void forget();

	/**
	 *	Re-read this instance by it's primary key.
	 *
	 *	@return	IGiKbProtTenantObj the reference to the cached or read (realised) instance.
	 */
	IGiKbProtTenantObj read();

	/**
	 *	Re-read this instance by it's primary key.
	 *
	 *	@return	IGiKbProtTenantObj the reference to the cached or read (realised) instance.
	 */
	IGiKbProtTenantObj read( boolean forceRead );

	/**
	 *	Initialize and return a locked edition of this Tenant instance.
	 *
	 *	@return	The newly locked IGiKbProtTenantEditObj edition of this instance.
	 */
	IGiKbProtTenantEditObj beginEdit();

	/**
	 *	End this edition of this Tenant instance.
	 *
	 *	@throws	CFNotSupportedException if you try to end a read-only view.
	 */
	void endEdit();

	/**
	 *	Get the current edition of this Tenant instance.
	 *
	 *	@return	The IGiKbProtTenantEditObj edition of this instance.
	 */
	IGiKbProtTenantEditObj getEdit();

	/**
	 *	Get the current edition of this Tenant instance as a IGiKbProtTenantEditObj.
	 *
	 *	@return	The IGiKbProtTenantEditObj edition of this instance.
	 */
	IGiKbProtTenantEditObj getEditAsTenant();

	/**
	 *	Get the IGiKbProtTenantTableObj table cache which manages this instance.
	 *
	 *	@return	IGiKbProtTenantTableObj table cache which manages this instance.
	 */
	IGiKbProtTenantTableObj getTenantTable();

	/**
	 *	Get the IGiKbProtSchemaObj schema cache which manages this instance.
	 *
	 *	@return	IGiKbProtSchemaObj schema cache which manages this instance.
	 */
	IGiKbProtSchemaObj getSchema();

	/**
	 *	Set the IGiKbProtSchemaObj schema cache which manages this instance.
	 *	Should only be used to install overloads of the buff implementation wired specifically to a transport implementation
	 *	that eventually hits a server running a JPA backend.
	 *
	 *	@param schema	IGiKbProtSchemaObj schema cache which manages this instance.
	 */
	void setSchema(IGiKbProtSchemaObj schema);

	/**
	 *	Get the IGiKbProtTenant instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	IGiKbProtTenant instance which currently backs this object.
	 */
	IGiKbProtTenant getRec();

	/**
	 *	Internal use only.
	 */
	void setRec( IGiKbProtTenant value );

	/**
	 *	Get the IGiKbProtTenant instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	IGiKbProtTenant instance which currently backs this object.
	 */
	IGiKbProtTenant getTenantRec();

	/**
	 *	Get the primary key of this instance.
	 *
	 *	@return	Long primary key for this instance.
	 */
	Long getPKey();

	/**
	 *	Set the primary key of this instance.
	 *	<p>
	 *	This method should only be invoked by implementation internals.
	 *
	 *	@param Long primary key value for this instance.
	 */
	void setPKey( Long value );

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
	 *	Get the required IGiKbProtClusterObj instance referenced by the Cluster key.
	 *
	 *	@return	The required IGiKbProtClusterObj instance referenced by the Cluster key.
	 */
	IGiKbProtClusterObj getRequiredContainerCluster();

	/**
	 *	Get the required IGiKbProtClusterObj instance referenced by the Cluster key.
	 *
	 *	@return	The required IGiKbProtClusterObj instance referenced by the Cluster key.
	 */
	IGiKbProtClusterObj getRequiredContainerCluster( boolean forceRead );

	/**
	 *	Get the array of optional IGiKbProtTSecGroupObj array of instances referenced by the TSecGroup key.
	 *
	 *	@return	The optional IGiKbProtTSecGroupObj[] array of instances referenced by the TSecGroup key.
	 */
	List<IGiKbProtTSecGroupObj> getOptionalComponentsTSecGroup();

	/**
	 *	Get the array of optional IGiKbProtTSecGroupObj array of instances referenced by the TSecGroup key.
	 *
	 *	@return	The optional IGiKbProtTSecGroupObj[] array of instances referenced by the TSecGroup key.
	 */
	List<IGiKbProtTSecGroupObj> getOptionalComponentsTSecGroup( boolean forceRead );

	/**
	 *	Get the array of optional IGiKbProtRuleCartObj array of instances referenced by the RuleCart key.
	 *
	 *	@return	The optional IGiKbProtRuleCartObj[] array of instances referenced by the RuleCart key.
	 */
	List<IGiKbProtRuleCartObj> getOptionalComponentsRuleCart();

	/**
	 *	Get the array of optional IGiKbProtRuleCartObj array of instances referenced by the RuleCart key.
	 *
	 *	@return	The optional IGiKbProtRuleCartObj[] array of instances referenced by the RuleCart key.
	 */
	List<IGiKbProtRuleCartObj> getOptionalComponentsRuleCart( boolean forceRead );

	/**
	 *	Get the required long attribute ClusterId.
	 *
	 *	@return	The required long attribute ClusterId.
	 */
	long getRequiredClusterId();

	/**
	 *	Get the required long attribute Id.
	 *
	 *	@return	The required long attribute Id.
	 */
	long getRequiredId();

	/**
	 *	Get the required String attribute TenantName.
	 *
	 *	@return	The required String attribute TenantName.
	 */
	String getRequiredTenantName();

	/**
	 *	Internal use only.
	 */
	void copyPKeyToRec();

	/**
	 *	Internal use only.
	 */
	void copyRecToPKey();

}
