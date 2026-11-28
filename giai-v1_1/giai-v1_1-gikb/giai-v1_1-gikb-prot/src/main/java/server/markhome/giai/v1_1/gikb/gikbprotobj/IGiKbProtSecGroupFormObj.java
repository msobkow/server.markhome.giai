// Description: Java 25 Object interface for GiKbProt SecGroupForm.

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

public interface IGiKbProtSecGroupFormObj
	extends ICFAnyObj
{
	/**
	 *	Initially, the class code for an object is IGiKbProtSecGroupForm.CLASS_CODE, but the Obj layer relies on class code translation to map those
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
	 *	Realise this instance of a SecGroupForm.
	 *
	 *	@return	GiKbProtSecGroupFormObj instance which should be subsequently referenced.
	 */
	IGiKbProtSecGroupFormObj realise();

	/**
	 *	Forget this instance from the cache.
	 *	<p>
	 *	This method should only be invoked by implementation internals.
	 */
	void forget();

	/**
	 *	Re-read this instance by it's primary key.
	 *
	 *	@return	IGiKbProtSecGroupFormObj the reference to the cached or read (realised) instance.
	 */
	IGiKbProtSecGroupFormObj read();

	/**
	 *	Re-read this instance by it's primary key.
	 *
	 *	@return	IGiKbProtSecGroupFormObj the reference to the cached or read (realised) instance.
	 */
	IGiKbProtSecGroupFormObj read( boolean forceRead );

	/**
	 *	Initialize and return a locked edition of this SecGroupForm instance.
	 *
	 *	@return	The newly locked IGiKbProtSecGroupFormEditObj edition of this instance.
	 */
	IGiKbProtSecGroupFormEditObj beginEdit();

	/**
	 *	End this edition of this SecGroupForm instance.
	 *
	 *	@throws	CFNotSupportedException if you try to end a read-only view.
	 */
	void endEdit();

	/**
	 *	Get the current edition of this SecGroupForm instance.
	 *
	 *	@return	The IGiKbProtSecGroupFormEditObj edition of this instance.
	 */
	IGiKbProtSecGroupFormEditObj getEdit();

	/**
	 *	Get the current edition of this SecGroupForm instance as a IGiKbProtSecGroupFormEditObj.
	 *
	 *	@return	The IGiKbProtSecGroupFormEditObj edition of this instance.
	 */
	IGiKbProtSecGroupFormEditObj getEditAsSecGroupForm();

	/**
	 *	Get the IGiKbProtSecGroupFormTableObj table cache which manages this instance.
	 *
	 *	@return	IGiKbProtSecGroupFormTableObj table cache which manages this instance.
	 */
	IGiKbProtSecGroupFormTableObj getSecGroupFormTable();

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
	 *	Get the IGiKbProtSecGroupForm instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	IGiKbProtSecGroupForm instance which currently backs this object.
	 */
	IGiKbProtSecGroupForm getRec();

	/**
	 *	Internal use only.
	 */
	void setRec( IGiKbProtSecGroupForm value );

	/**
	 *	Get the IGiKbProtSecGroupForm instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	IGiKbProtSecGroupForm instance which currently backs this object.
	 */
	IGiKbProtSecGroupForm getSecGroupFormRec();

	/**
	 *	Get the primary key of this instance.
	 *
	 *	@return	IGiKbProtSecGroupFormPKey primary key for this instance.
	 */
	IGiKbProtSecGroupFormPKey getPKey();

	/**
	 *	Set the primary key of this instance.
	 *	<p>
	 *	This method should only be invoked by implementation internals.
	 *
	 *	@param IGiKbProtSecGroupFormPKey primary key value for this instance.
	 */
	void setPKey( IGiKbProtSecGroupFormPKey value );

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
	IGiKbProtClusterObj getRequiredOwnerCluster();

	/**
	 *	Get the required IGiKbProtClusterObj instance referenced by the Cluster key.
	 *
	 *	@return	The required IGiKbProtClusterObj instance referenced by the Cluster key.
	 */
	IGiKbProtClusterObj getRequiredOwnerCluster( boolean forceRead );

	/**
	 *	Get the required IGiKbProtSecGroupObj instance referenced by the Group key.
	 *
	 *	@return	The required IGiKbProtSecGroupObj instance referenced by the Group key.
	 */
	IGiKbProtSecGroupObj getRequiredContainerGroup();

	/**
	 *	Get the required IGiKbProtSecGroupObj instance referenced by the Group key.
	 *
	 *	@return	The required IGiKbProtSecGroupObj instance referenced by the Group key.
	 */
	IGiKbProtSecGroupObj getRequiredContainerGroup( boolean forceRead );

	/**
	 *	Get the required IGiKbProtSecAppObj instance referenced by the App key.
	 *
	 *	@return	The required IGiKbProtSecAppObj instance referenced by the App key.
	 */
	IGiKbProtSecAppObj getRequiredParentApp();

	/**
	 *	Get the required IGiKbProtSecAppObj instance referenced by the App key.
	 *
	 *	@return	The required IGiKbProtSecAppObj instance referenced by the App key.
	 */
	IGiKbProtSecAppObj getRequiredParentApp( boolean forceRead );

	/**
	 *	Get the required IGiKbProtSecFormObj instance referenced by the Form key.
	 *
	 *	@return	The required IGiKbProtSecFormObj instance referenced by the Form key.
	 */
	IGiKbProtSecFormObj getRequiredParentForm();

	/**
	 *	Get the required IGiKbProtSecFormObj instance referenced by the Form key.
	 *
	 *	@return	The required IGiKbProtSecFormObj instance referenced by the Form key.
	 */
	IGiKbProtSecFormObj getRequiredParentForm( boolean forceRead );

	/**
	 *	Get the required long attribute ClusterId.
	 *
	 *	@return	The required long attribute ClusterId.
	 */
	long getRequiredClusterId();

	/**
	 *	Get the required long attribute SecGroupFormId.
	 *
	 *	@return	The required long attribute SecGroupFormId.
	 */
	long getRequiredSecGroupFormId();

	/**
	 *	Get the required int attribute SecGroupId.
	 *
	 *	@return	The required int attribute SecGroupId.
	 */
	int getRequiredSecGroupId();

	/**
	 *	Get the required int attribute SecAppId.
	 *
	 *	@return	The required int attribute SecAppId.
	 */
	int getRequiredSecAppId();

	/**
	 *	Get the required int attribute SecFormId.
	 *
	 *	@return	The required int attribute SecFormId.
	 */
	int getRequiredSecFormId();

	/**
	 *	Internal use only.
	 */
	void copyPKeyToRec();

	/**
	 *	Internal use only.
	 */
	void copyRecToPKey();

}
