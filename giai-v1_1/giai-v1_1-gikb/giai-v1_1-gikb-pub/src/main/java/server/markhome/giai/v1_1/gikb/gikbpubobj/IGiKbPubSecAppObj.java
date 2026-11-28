// Description: Java 25 Object interface for GiKbPub SecApp.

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

public interface IGiKbPubSecAppObj
	extends ICFAnyObj
{
	/**
	 *	Initially, the class code for an object is IGiKbPubSecApp.CLASS_CODE, but the Obj layer relies on class code translation to map those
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
	 *	Realise this instance of a SecApp.
	 *
	 *	@return	GiKbPubSecAppObj instance which should be subsequently referenced.
	 */
	IGiKbPubSecAppObj realise();

	/**
	 *	Forget this instance from the cache.
	 *	<p>
	 *	This method should only be invoked by implementation internals.
	 */
	void forget();

	/**
	 *	Re-read this instance by it's primary key.
	 *
	 *	@return	IGiKbPubSecAppObj the reference to the cached or read (realised) instance.
	 */
	IGiKbPubSecAppObj read();

	/**
	 *	Re-read this instance by it's primary key.
	 *
	 *	@return	IGiKbPubSecAppObj the reference to the cached or read (realised) instance.
	 */
	IGiKbPubSecAppObj read( boolean forceRead );

	/**
	 *	Initialize and return a locked edition of this SecApp instance.
	 *
	 *	@return	The newly locked IGiKbPubSecAppEditObj edition of this instance.
	 */
	IGiKbPubSecAppEditObj beginEdit();

	/**
	 *	End this edition of this SecApp instance.
	 *
	 *	@throws	CFNotSupportedException if you try to end a read-only view.
	 */
	void endEdit();

	/**
	 *	Get the current edition of this SecApp instance.
	 *
	 *	@return	The IGiKbPubSecAppEditObj edition of this instance.
	 */
	IGiKbPubSecAppEditObj getEdit();

	/**
	 *	Get the current edition of this SecApp instance as a IGiKbPubSecAppEditObj.
	 *
	 *	@return	The IGiKbPubSecAppEditObj edition of this instance.
	 */
	IGiKbPubSecAppEditObj getEditAsSecApp();

	/**
	 *	Get the IGiKbPubSecAppTableObj table cache which manages this instance.
	 *
	 *	@return	IGiKbPubSecAppTableObj table cache which manages this instance.
	 */
	IGiKbPubSecAppTableObj getSecAppTable();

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
	 *	Get the IGiKbPubSecApp instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	IGiKbPubSecApp instance which currently backs this object.
	 */
	IGiKbPubSecApp getRec();

	/**
	 *	Internal use only.
	 */
	void setRec( IGiKbPubSecApp value );

	/**
	 *	Get the IGiKbPubSecApp instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	IGiKbPubSecApp instance which currently backs this object.
	 */
	IGiKbPubSecApp getSecAppRec();

	/**
	 *	Get the primary key of this instance.
	 *
	 *	@return	IGiKbPubSecAppPKey primary key for this instance.
	 */
	IGiKbPubSecAppPKey getPKey();

	/**
	 *	Set the primary key of this instance.
	 *	<p>
	 *	This method should only be invoked by implementation internals.
	 *
	 *	@param IGiKbPubSecAppPKey primary key value for this instance.
	 */
	void setPKey( IGiKbPubSecAppPKey value );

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
	 *	Get the array of optional IGiKbPubSecFormObj array of instances referenced by the Form key.
	 *
	 *	@return	The optional IGiKbPubSecFormObj[] array of instances referenced by the Form key.
	 */
	List<IGiKbPubSecFormObj> getOptionalComponentsForm();

	/**
	 *	Get the array of optional IGiKbPubSecFormObj array of instances referenced by the Form key.
	 *
	 *	@return	The optional IGiKbPubSecFormObj[] array of instances referenced by the Form key.
	 */
	List<IGiKbPubSecFormObj> getOptionalComponentsForm( boolean forceRead );

	/**
	 *	Get the required long attribute ClusterId.
	 *
	 *	@return	The required long attribute ClusterId.
	 */
	long getRequiredClusterId();

	/**
	 *	Get the required int attribute SecAppId.
	 *
	 *	@return	The required int attribute SecAppId.
	 */
	int getRequiredSecAppId();

	/**
	 *	Get the required String attribute JEEMountName.
	 *
	 *	@return	The required String attribute JEEMountName.
	 */
	String getRequiredJEEMountName();

	/**
	 *	Internal use only.
	 */
	void copyPKeyToRec();

	/**
	 *	Internal use only.
	 */
	void copyRecToPKey();

}
