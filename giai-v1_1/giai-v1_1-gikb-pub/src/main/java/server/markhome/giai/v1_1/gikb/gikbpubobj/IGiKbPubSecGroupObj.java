// Description: Java 25 Object interface for GiKbPub SecGroup.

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

public interface IGiKbPubSecGroupObj
	extends ICFAnyObj
{
	/**
	 *	Initially, the class code for an object is IGiKbPubSecGroup.CLASS_CODE, but the Obj layer relies on class code translation to map those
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
	 *	Realise this instance of a SecGroup.
	 *
	 *	@return	GiKbPubSecGroupObj instance which should be subsequently referenced.
	 */
	IGiKbPubSecGroupObj realise();

	/**
	 *	Forget this instance from the cache.
	 *	<p>
	 *	This method should only be invoked by implementation internals.
	 */
	void forget();

	/**
	 *	Re-read this instance by it's primary key.
	 *
	 *	@return	IGiKbPubSecGroupObj the reference to the cached or read (realised) instance.
	 */
	IGiKbPubSecGroupObj read();

	/**
	 *	Re-read this instance by it's primary key.
	 *
	 *	@return	IGiKbPubSecGroupObj the reference to the cached or read (realised) instance.
	 */
	IGiKbPubSecGroupObj read( boolean forceRead );

	/**
	 *	Initialize and return a locked edition of this SecGroup instance.
	 *
	 *	@return	The newly locked IGiKbPubSecGroupEditObj edition of this instance.
	 */
	IGiKbPubSecGroupEditObj beginEdit();

	/**
	 *	End this edition of this SecGroup instance.
	 *
	 *	@throws	CFNotSupportedException if you try to end a read-only view.
	 */
	void endEdit();

	/**
	 *	Get the current edition of this SecGroup instance.
	 *
	 *	@return	The IGiKbPubSecGroupEditObj edition of this instance.
	 */
	IGiKbPubSecGroupEditObj getEdit();

	/**
	 *	Get the current edition of this SecGroup instance as a IGiKbPubSecGroupEditObj.
	 *
	 *	@return	The IGiKbPubSecGroupEditObj edition of this instance.
	 */
	IGiKbPubSecGroupEditObj getEditAsSecGroup();

	/**
	 *	Get the IGiKbPubSecGroupTableObj table cache which manages this instance.
	 *
	 *	@return	IGiKbPubSecGroupTableObj table cache which manages this instance.
	 */
	IGiKbPubSecGroupTableObj getSecGroupTable();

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
	 *	Get the IGiKbPubSecGroup instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	IGiKbPubSecGroup instance which currently backs this object.
	 */
	IGiKbPubSecGroup getRec();

	/**
	 *	Internal use only.
	 */
	void setRec( IGiKbPubSecGroup value );

	/**
	 *	Get the IGiKbPubSecGroup instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	IGiKbPubSecGroup instance which currently backs this object.
	 */
	IGiKbPubSecGroup getSecGroupRec();

	/**
	 *	Get the primary key of this instance.
	 *
	 *	@return	IGiKbPubSecGroupPKey primary key for this instance.
	 */
	IGiKbPubSecGroupPKey getPKey();

	/**
	 *	Set the primary key of this instance.
	 *	<p>
	 *	This method should only be invoked by implementation internals.
	 *
	 *	@param IGiKbPubSecGroupPKey primary key value for this instance.
	 */
	void setPKey( IGiKbPubSecGroupPKey value );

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
	 *	Get the required IGiKbPubClusterObj instance referenced by the Cluster key.
	 *
	 *	@return	The required IGiKbPubClusterObj instance referenced by the Cluster key.
	 */
	IGiKbPubClusterObj getRequiredContainerCluster();

	/**
	 *	Get the required IGiKbPubClusterObj instance referenced by the Cluster key.
	 *
	 *	@return	The required IGiKbPubClusterObj instance referenced by the Cluster key.
	 */
	IGiKbPubClusterObj getRequiredContainerCluster( boolean forceRead );

	/**
	 *	Get the array of optional IGiKbPubSecGrpIncObj array of instances referenced by the Include key.
	 *
	 *	@return	The optional IGiKbPubSecGrpIncObj[] array of instances referenced by the Include key.
	 */
	List<IGiKbPubSecGrpIncObj> getOptionalComponentsInclude();

	/**
	 *	Get the array of optional IGiKbPubSecGrpIncObj array of instances referenced by the Include key.
	 *
	 *	@return	The optional IGiKbPubSecGrpIncObj[] array of instances referenced by the Include key.
	 */
	List<IGiKbPubSecGrpIncObj> getOptionalComponentsInclude( boolean forceRead );

	/**
	 *	Get the array of optional IGiKbPubSecGrpMembObj array of instances referenced by the Member key.
	 *
	 *	@return	The optional IGiKbPubSecGrpMembObj[] array of instances referenced by the Member key.
	 */
	List<IGiKbPubSecGrpMembObj> getOptionalComponentsMember();

	/**
	 *	Get the array of optional IGiKbPubSecGrpMembObj array of instances referenced by the Member key.
	 *
	 *	@return	The optional IGiKbPubSecGrpMembObj[] array of instances referenced by the Member key.
	 */
	List<IGiKbPubSecGrpMembObj> getOptionalComponentsMember( boolean forceRead );

	/**
	 *	Get the array of required IGiKbPubSecGrpIncObj array of instances referenced by the IncByGroup key.
	 *
	 *	@return	The required IGiKbPubSecGrpIncObj[] array of instances referenced by the IncByGroup key.
	 */
	List<IGiKbPubSecGrpIncObj> getRequiredChildrenIncByGroup();

	/**
	 *	Get the array of required IGiKbPubSecGrpIncObj array of instances referenced by the IncByGroup key.
	 *
	 *	@return	The required IGiKbPubSecGrpIncObj[] array of instances referenced by the IncByGroup key.
	 */
	List<IGiKbPubSecGrpIncObj> getRequiredChildrenIncByGroup( boolean forceRead );

	/**
	 *	Get the array of optional IGiKbPubSecGroupFormObj array of instances referenced by the Form key.
	 *
	 *	@return	The optional IGiKbPubSecGroupFormObj[] array of instances referenced by the Form key.
	 */
	List<IGiKbPubSecGroupFormObj> getOptionalComponentsForm();

	/**
	 *	Get the array of optional IGiKbPubSecGroupFormObj array of instances referenced by the Form key.
	 *
	 *	@return	The optional IGiKbPubSecGroupFormObj[] array of instances referenced by the Form key.
	 */
	List<IGiKbPubSecGroupFormObj> getOptionalComponentsForm( boolean forceRead );

	/**
	 *	Get the required long attribute ClusterId.
	 *
	 *	@return	The required long attribute ClusterId.
	 */
	long getRequiredClusterId();

	/**
	 *	Get the required int attribute SecGroupId.
	 *
	 *	@return	The required int attribute SecGroupId.
	 */
	int getRequiredSecGroupId();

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
