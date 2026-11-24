// Description: Java 25 Object interface for GiKbProt TSecGrpInc.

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

public interface IGiKbProtTSecGrpIncObj
	extends ICFAnyObj
{
	/**
	 *	Initially, the class code for an object is IGiKbProtTSecGrpInc.CLASS_CODE, but the Obj layer relies on class code translation to map those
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
	 *	Realise this instance of a TSecGrpInc.
	 *
	 *	@return	GiKbProtTSecGrpIncObj instance which should be subsequently referenced.
	 */
	IGiKbProtTSecGrpIncObj realise();

	/**
	 *	Forget this instance from the cache.
	 *	<p>
	 *	This method should only be invoked by implementation internals.
	 */
	void forget();

	/**
	 *	Re-read this instance by it's primary key.
	 *
	 *	@return	IGiKbProtTSecGrpIncObj the reference to the cached or read (realised) instance.
	 */
	IGiKbProtTSecGrpIncObj read();

	/**
	 *	Re-read this instance by it's primary key.
	 *
	 *	@return	IGiKbProtTSecGrpIncObj the reference to the cached or read (realised) instance.
	 */
	IGiKbProtTSecGrpIncObj read( boolean forceRead );

	/**
	 *	Initialize and return a locked edition of this TSecGrpInc instance.
	 *
	 *	@return	The newly locked IGiKbProtTSecGrpIncEditObj edition of this instance.
	 */
	IGiKbProtTSecGrpIncEditObj beginEdit();

	/**
	 *	End this edition of this TSecGrpInc instance.
	 *
	 *	@throws	CFNotSupportedException if you try to end a read-only view.
	 */
	void endEdit();

	/**
	 *	Get the current edition of this TSecGrpInc instance.
	 *
	 *	@return	The IGiKbProtTSecGrpIncEditObj edition of this instance.
	 */
	IGiKbProtTSecGrpIncEditObj getEdit();

	/**
	 *	Get the current edition of this TSecGrpInc instance as a IGiKbProtTSecGrpIncEditObj.
	 *
	 *	@return	The IGiKbProtTSecGrpIncEditObj edition of this instance.
	 */
	IGiKbProtTSecGrpIncEditObj getEditAsTSecGrpInc();

	/**
	 *	Get the IGiKbProtTSecGrpIncTableObj table cache which manages this instance.
	 *
	 *	@return	IGiKbProtTSecGrpIncTableObj table cache which manages this instance.
	 */
	IGiKbProtTSecGrpIncTableObj getTSecGrpIncTable();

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
	 *	Get the IGiKbProtTSecGrpInc instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	IGiKbProtTSecGrpInc instance which currently backs this object.
	 */
	IGiKbProtTSecGrpInc getRec();

	/**
	 *	Internal use only.
	 */
	void setRec( IGiKbProtTSecGrpInc value );

	/**
	 *	Get the IGiKbProtTSecGrpInc instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	IGiKbProtTSecGrpInc instance which currently backs this object.
	 */
	IGiKbProtTSecGrpInc getTSecGrpIncRec();

	/**
	 *	Get the primary key of this instance.
	 *
	 *	@return	IGiKbProtTSecGrpIncPKey primary key for this instance.
	 */
	IGiKbProtTSecGrpIncPKey getPKey();

	/**
	 *	Set the primary key of this instance.
	 *	<p>
	 *	This method should only be invoked by implementation internals.
	 *
	 *	@param IGiKbProtTSecGrpIncPKey primary key value for this instance.
	 */
	void setPKey( IGiKbProtTSecGrpIncPKey value );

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
	 *	Get the required IGiKbProtTenantObj instance referenced by the Tenant key.
	 *
	 *	@return	The required IGiKbProtTenantObj instance referenced by the Tenant key.
	 */
	IGiKbProtTenantObj getRequiredOwnerTenant();

	/**
	 *	Get the required IGiKbProtTenantObj instance referenced by the Tenant key.
	 *
	 *	@return	The required IGiKbProtTenantObj instance referenced by the Tenant key.
	 */
	IGiKbProtTenantObj getRequiredOwnerTenant( boolean forceRead );

	/**
	 *	Get the required IGiKbProtTSecGroupObj instance referenced by the Group key.
	 *
	 *	@return	The required IGiKbProtTSecGroupObj instance referenced by the Group key.
	 */
	IGiKbProtTSecGroupObj getRequiredContainerGroup();

	/**
	 *	Get the required IGiKbProtTSecGroupObj instance referenced by the Group key.
	 *
	 *	@return	The required IGiKbProtTSecGroupObj instance referenced by the Group key.
	 */
	IGiKbProtTSecGroupObj getRequiredContainerGroup( boolean forceRead );

	/**
	 *	Get the required IGiKbProtTSecGroupObj instance referenced by the SubGroup key.
	 *
	 *	@return	The required IGiKbProtTSecGroupObj instance referenced by the SubGroup key.
	 */
	IGiKbProtTSecGroupObj getRequiredParentSubGroup();

	/**
	 *	Get the required IGiKbProtTSecGroupObj instance referenced by the SubGroup key.
	 *
	 *	@return	The required IGiKbProtTSecGroupObj instance referenced by the SubGroup key.
	 */
	IGiKbProtTSecGroupObj getRequiredParentSubGroup( boolean forceRead );

	/**
	 *	Get the required long attribute TenantId.
	 *
	 *	@return	The required long attribute TenantId.
	 */
	long getRequiredTenantId();

	/**
	 *	Get the required long attribute TSecGrpIncId.
	 *
	 *	@return	The required long attribute TSecGrpIncId.
	 */
	long getRequiredTSecGrpIncId();

	/**
	 *	Get the required int attribute TSecGroupId.
	 *
	 *	@return	The required int attribute TSecGroupId.
	 */
	int getRequiredTSecGroupId();

	/**
	 *	Get the required int attribute IncludeGroupId.
	 *
	 *	@return	The required int attribute IncludeGroupId.
	 */
	int getRequiredIncludeGroupId();

	/**
	 *	Internal use only.
	 */
	void copyPKeyToRec();

	/**
	 *	Internal use only.
	 */
	void copyRecToPKey();

}
