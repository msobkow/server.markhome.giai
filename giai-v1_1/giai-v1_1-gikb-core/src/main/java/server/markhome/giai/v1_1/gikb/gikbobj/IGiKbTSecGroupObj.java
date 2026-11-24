// Description: Java 25 Object interface for GiKb TSecGroup.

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

package server.markhome.giai.v1_1.gikb.gikbobj;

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
import server.markhome.giai.v1_1.gikb.gikb.*;
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;
import server.markhome.giai.v1_1.gikb.gikbprotobj.*;

public interface IGiKbTSecGroupObj
	extends ICFAnyObj
{
	/**
	 *	Initially, the class code for an object is IGiKbTSecGroup.CLASS_CODE, but the Obj layer relies on class code translation to map those
	 *	backing store entities to a runtime set of front-facing classcodes that the clients download and use when talking to the server implementing this code base.
	 *
	 *	@return The runtime class code used by this object. Only after the system is fully booted are these values stable and reliable.
	 */
	int getClassCode();
	/**
	 *	Get the user who created this instance.
	 *
	 *	@return	The IGiKbSecUserObj instance who created this instance.
	 */
	IGiKbSecUserObj getCreatedBy();

	/**
	 *	Get the LocalDateTime this instance was created.
	 *
	 *	@return	The LocalDateTime value for the creation time of the instance.
	 */
	LocalDateTime getCreatedAt();

	/**
	 *	Get the user who updated this instance.
	 *
	 *	@return	The IGiKbSecUserObj instance who updated this instance.
	 */
	IGiKbSecUserObj getUpdatedBy();

	/**
	 *	Get the LocalDateTime date-time this instance was updated.
	 *
	 *	@return	The LocalDateTime value for the create time of the instance.
	 */
	LocalDateTime getUpdatedAt();
	/**
	 *	Realise this instance of a TSecGroup.
	 *
	 *	@return	GiKbTSecGroupObj instance which should be subsequently referenced.
	 */
	IGiKbTSecGroupObj realise();

	/**
	 *	Forget this instance from the cache.
	 *	<p>
	 *	This method should only be invoked by implementation internals.
	 */
	void forget();

	/**
	 *	Re-read this instance by it's primary key.
	 *
	 *	@return	IGiKbTSecGroupObj the reference to the cached or read (realised) instance.
	 */
	IGiKbTSecGroupObj read();

	/**
	 *	Re-read this instance by it's primary key.
	 *
	 *	@return	IGiKbTSecGroupObj the reference to the cached or read (realised) instance.
	 */
	IGiKbTSecGroupObj read( boolean forceRead );

	/**
	 *	Initialize and return a locked edition of this TSecGroup instance.
	 *
	 *	@return	The newly locked IGiKbTSecGroupEditObj edition of this instance.
	 */
	IGiKbTSecGroupEditObj beginEdit();

	/**
	 *	End this edition of this TSecGroup instance.
	 *
	 *	@throws	CFNotSupportedException if you try to end a read-only view.
	 */
	void endEdit();

	/**
	 *	Get the current edition of this TSecGroup instance.
	 *
	 *	@return	The IGiKbTSecGroupEditObj edition of this instance.
	 */
	IGiKbTSecGroupEditObj getEdit();

	/**
	 *	Get the current edition of this TSecGroup instance as a IGiKbTSecGroupEditObj.
	 *
	 *	@return	The IGiKbTSecGroupEditObj edition of this instance.
	 */
	IGiKbTSecGroupEditObj getEditAsTSecGroup();

	/**
	 *	Get the IGiKbTSecGroupTableObj table cache which manages this instance.
	 *
	 *	@return	IGiKbTSecGroupTableObj table cache which manages this instance.
	 */
	IGiKbTSecGroupTableObj getTSecGroupTable();

	/**
	 *	Get the IGiKbSchemaObj schema cache which manages this instance.
	 *
	 *	@return	IGiKbSchemaObj schema cache which manages this instance.
	 */
	IGiKbSchemaObj getSchema();

	/**
	 *	Set the IGiKbSchemaObj schema cache which manages this instance.
	 *	Should only be used to install overloads of the buff implementation wired specifically to a transport implementation
	 *	that eventually hits a server running a JPA backend.
	 *
	 *	@param schema	IGiKbSchemaObj schema cache which manages this instance.
	 */
	void setSchema(IGiKbSchemaObj schema);

	/**
	 *	Get the IGiKbTSecGroup instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	IGiKbTSecGroup instance which currently backs this object.
	 */
	IGiKbTSecGroup getRec();

	/**
	 *	Internal use only.
	 */
	void setRec( IGiKbTSecGroup value );

	/**
	 *	Get the IGiKbTSecGroup instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	IGiKbTSecGroup instance which currently backs this object.
	 */
	IGiKbTSecGroup getTSecGroupRec();

	/**
	 *	Get the primary key of this instance.
	 *
	 *	@return	IGiKbTSecGroupPKey primary key for this instance.
	 */
	IGiKbTSecGroupPKey getPKey();

	/**
	 *	Set the primary key of this instance.
	 *	<p>
	 *	This method should only be invoked by implementation internals.
	 *
	 *	@param IGiKbTSecGroupPKey primary key value for this instance.
	 */
	void setPKey( IGiKbTSecGroupPKey value );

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
	 *	Get the required IGiKbTenantObj instance referenced by the Tenant key.
	 *
	 *	@return	The required IGiKbTenantObj instance referenced by the Tenant key.
	 */
	IGiKbTenantObj getRequiredContainerTenant();

	/**
	 *	Get the required IGiKbTenantObj instance referenced by the Tenant key.
	 *
	 *	@return	The required IGiKbTenantObj instance referenced by the Tenant key.
	 */
	IGiKbTenantObj getRequiredContainerTenant( boolean forceRead );

	/**
	 *	Get the array of optional IGiKbTSecGrpIncObj array of instances referenced by the Include key.
	 *
	 *	@return	The optional IGiKbTSecGrpIncObj[] array of instances referenced by the Include key.
	 */
	List<IGiKbTSecGrpIncObj> getOptionalComponentsInclude();

	/**
	 *	Get the array of optional IGiKbTSecGrpIncObj array of instances referenced by the Include key.
	 *
	 *	@return	The optional IGiKbTSecGrpIncObj[] array of instances referenced by the Include key.
	 */
	List<IGiKbTSecGrpIncObj> getOptionalComponentsInclude( boolean forceRead );

	/**
	 *	Get the array of optional IGiKbTSecGrpMembObj array of instances referenced by the Member key.
	 *
	 *	@return	The optional IGiKbTSecGrpMembObj[] array of instances referenced by the Member key.
	 */
	List<IGiKbTSecGrpMembObj> getOptionalComponentsMember();

	/**
	 *	Get the array of optional IGiKbTSecGrpMembObj array of instances referenced by the Member key.
	 *
	 *	@return	The optional IGiKbTSecGrpMembObj[] array of instances referenced by the Member key.
	 */
	List<IGiKbTSecGrpMembObj> getOptionalComponentsMember( boolean forceRead );

	/**
	 *	Get the array of required IGiKbTSecGrpIncObj array of instances referenced by the IncByGroup key.
	 *
	 *	@return	The required IGiKbTSecGrpIncObj[] array of instances referenced by the IncByGroup key.
	 */
	List<IGiKbTSecGrpIncObj> getRequiredChildrenIncByGroup();

	/**
	 *	Get the array of required IGiKbTSecGrpIncObj array of instances referenced by the IncByGroup key.
	 *
	 *	@return	The required IGiKbTSecGrpIncObj[] array of instances referenced by the IncByGroup key.
	 */
	List<IGiKbTSecGrpIncObj> getRequiredChildrenIncByGroup( boolean forceRead );

	/**
	 *	Get the required long attribute TenantId.
	 *
	 *	@return	The required long attribute TenantId.
	 */
	long getRequiredTenantId();

	/**
	 *	Get the required int attribute TSecGroupId.
	 *
	 *	@return	The required int attribute TSecGroupId.
	 */
	int getRequiredTSecGroupId();

	/**
	 *	Get the required String attribute Name.
	 *
	 *	@return	The required String attribute Name.
	 */
	String getRequiredName();

	/**
	 *	Get the required boolean attribute IsVisible.
	 *
	 *	@return	The required boolean attribute IsVisible.
	 */
	boolean getRequiredIsVisible();

	/**
	 *	Internal use only.
	 */
	void copyPKeyToRec();

	/**
	 *	Internal use only.
	 */
	void copyRecToPKey();

}
