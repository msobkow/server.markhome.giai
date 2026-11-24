// Description: Java 25 Object interface for GiKbPub Cluster.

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

package server.markhome.giai.v1_1.gikb.gikbpubobj;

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

public interface IGiKbPubClusterObj
	extends ICFAnyObj
{
	/**
	 *	Initially, the class code for an object is IGiKbPubCluster.CLASS_CODE, but the Obj layer relies on class code translation to map those
	 *	backing store entities to a runtime set of front-facing classcodes that the clients download and use when talking to the server implementing this code base.
	 *
	 *	@return The runtime class code used by this object. Only after the system is fully booted are these values stable and reliable.
	 */
	int getClassCode();
	/**
	 *	Get the user who created this instance.
	 *
	 *	@return	The IGiKbPubSecUserObj instance who created this instance.
	 */
	IGiKbPubSecUserObj getCreatedBy();

	/**
	 *	Get the LocalDateTime this instance was created.
	 *
	 *	@return	The LocalDateTime value for the creation time of the instance.
	 */
	LocalDateTime getCreatedAt();

	/**
	 *	Get the user who updated this instance.
	 *
	 *	@return	The IGiKbPubSecUserObj instance who updated this instance.
	 */
	IGiKbPubSecUserObj getUpdatedBy();

	/**
	 *	Get the LocalDateTime date-time this instance was updated.
	 *
	 *	@return	The LocalDateTime value for the create time of the instance.
	 */
	LocalDateTime getUpdatedAt();
	/**
	 *	Realise this instance of a Cluster.
	 *
	 *	@return	GiKbPubClusterObj instance which should be subsequently referenced.
	 */
	IGiKbPubClusterObj realise();

	/**
	 *	Forget this instance from the cache.
	 *	<p>
	 *	This method should only be invoked by implementation internals.
	 */
	void forget();

	/**
	 *	Re-read this instance by it's primary key.
	 *
	 *	@return	IGiKbPubClusterObj the reference to the cached or read (realised) instance.
	 */
	IGiKbPubClusterObj read();

	/**
	 *	Re-read this instance by it's primary key.
	 *
	 *	@return	IGiKbPubClusterObj the reference to the cached or read (realised) instance.
	 */
	IGiKbPubClusterObj read( boolean forceRead );

	/**
	 *	Initialize and return a locked edition of this Cluster instance.
	 *
	 *	@return	The newly locked IGiKbPubClusterEditObj edition of this instance.
	 */
	IGiKbPubClusterEditObj beginEdit();

	/**
	 *	End this edition of this Cluster instance.
	 *
	 *	@throws	CFNotSupportedException if you try to end a read-only view.
	 */
	void endEdit();

	/**
	 *	Get the current edition of this Cluster instance.
	 *
	 *	@return	The IGiKbPubClusterEditObj edition of this instance.
	 */
	IGiKbPubClusterEditObj getEdit();

	/**
	 *	Get the current edition of this Cluster instance as a IGiKbPubClusterEditObj.
	 *
	 *	@return	The IGiKbPubClusterEditObj edition of this instance.
	 */
	IGiKbPubClusterEditObj getEditAsCluster();

	/**
	 *	Get the IGiKbPubClusterTableObj table cache which manages this instance.
	 *
	 *	@return	IGiKbPubClusterTableObj table cache which manages this instance.
	 */
	IGiKbPubClusterTableObj getClusterTable();

	/**
	 *	Get the IGiKbPubSchemaObj schema cache which manages this instance.
	 *
	 *	@return	IGiKbPubSchemaObj schema cache which manages this instance.
	 */
	IGiKbPubSchemaObj getSchema();

	/**
	 *	Set the IGiKbPubSchemaObj schema cache which manages this instance.
	 *	Should only be used to install overloads of the buff implementation wired specifically to a transport implementation
	 *	that eventually hits a server running a JPA backend.
	 *
	 *	@param schema	IGiKbPubSchemaObj schema cache which manages this instance.
	 */
	void setSchema(IGiKbPubSchemaObj schema);

	/**
	 *	Get the IGiKbPubCluster instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	IGiKbPubCluster instance which currently backs this object.
	 */
	IGiKbPubCluster getRec();

	/**
	 *	Internal use only.
	 */
	void setRec( IGiKbPubCluster value );

	/**
	 *	Get the IGiKbPubCluster instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	IGiKbPubCluster instance which currently backs this object.
	 */
	IGiKbPubCluster getClusterRec();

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
	 *	Get the array of optional IGiKbPubHostNodeObj array of instances referenced by the HostNode key.
	 *
	 *	@return	The optional IGiKbPubHostNodeObj[] array of instances referenced by the HostNode key.
	 */
	List<IGiKbPubHostNodeObj> getOptionalComponentsHostNode();

	/**
	 *	Get the array of optional IGiKbPubHostNodeObj array of instances referenced by the HostNode key.
	 *
	 *	@return	The optional IGiKbPubHostNodeObj[] array of instances referenced by the HostNode key.
	 */
	List<IGiKbPubHostNodeObj> getOptionalComponentsHostNode( boolean forceRead );

	/**
	 *	Get the array of optional IGiKbPubTenantObj array of instances referenced by the Tenant key.
	 *
	 *	@return	The optional IGiKbPubTenantObj[] array of instances referenced by the Tenant key.
	 */
	List<IGiKbPubTenantObj> getOptionalComponentsTenant();

	/**
	 *	Get the array of optional IGiKbPubTenantObj array of instances referenced by the Tenant key.
	 *
	 *	@return	The optional IGiKbPubTenantObj[] array of instances referenced by the Tenant key.
	 */
	List<IGiKbPubTenantObj> getOptionalComponentsTenant( boolean forceRead );

	/**
	 *	Get the array of optional IGiKbPubSecAppObj array of instances referenced by the SecApp key.
	 *
	 *	@return	The optional IGiKbPubSecAppObj[] array of instances referenced by the SecApp key.
	 */
	List<IGiKbPubSecAppObj> getOptionalComponentsSecApp();

	/**
	 *	Get the array of optional IGiKbPubSecAppObj array of instances referenced by the SecApp key.
	 *
	 *	@return	The optional IGiKbPubSecAppObj[] array of instances referenced by the SecApp key.
	 */
	List<IGiKbPubSecAppObj> getOptionalComponentsSecApp( boolean forceRead );

	/**
	 *	Get the array of optional IGiKbPubSecGroupObj array of instances referenced by the SecGroup key.
	 *
	 *	@return	The optional IGiKbPubSecGroupObj[] array of instances referenced by the SecGroup key.
	 */
	List<IGiKbPubSecGroupObj> getOptionalComponentsSecGroup();

	/**
	 *	Get the array of optional IGiKbPubSecGroupObj array of instances referenced by the SecGroup key.
	 *
	 *	@return	The optional IGiKbPubSecGroupObj[] array of instances referenced by the SecGroup key.
	 */
	List<IGiKbPubSecGroupObj> getOptionalComponentsSecGroup( boolean forceRead );

	/**
	 *	Get the array of optional IGiKbPubSysClusterObj array of instances referenced by the SysCluster key.
	 *
	 *	@return	The optional IGiKbPubSysClusterObj[] array of instances referenced by the SysCluster key.
	 */
	List<IGiKbPubSysClusterObj> getOptionalComponentsSysCluster();

	/**
	 *	Get the array of optional IGiKbPubSysClusterObj array of instances referenced by the SysCluster key.
	 *
	 *	@return	The optional IGiKbPubSysClusterObj[] array of instances referenced by the SysCluster key.
	 */
	List<IGiKbPubSysClusterObj> getOptionalComponentsSysCluster( boolean forceRead );

	/**
	 *	Get the required long attribute Id.
	 *
	 *	@return	The required long attribute Id.
	 */
	long getRequiredId();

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
