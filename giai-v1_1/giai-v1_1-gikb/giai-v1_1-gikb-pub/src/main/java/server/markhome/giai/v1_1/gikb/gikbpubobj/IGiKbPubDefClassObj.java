// Description: Java 25 Object interface for GiKbPub DefClass.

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

public interface IGiKbPubDefClassObj
	extends ICFAnyObj
{
	/**
	 *	Initially, the class code for an object is IGiKbPubDefClass.CLASS_CODE, but the Obj layer relies on class code translation to map those
	 *	backing store entities to a runtime set of front-facing classcodes that the clients download and use when talking to the server implementing this code base.
	 *
	 *	@return The runtime class code used by this object. Only after the system is fully booted are these values stable and reliable.
	 */
	int getClassCode();
	/**
	 *	Realise this instance of a DefClass.
	 *
	 *	@return	GiKbPubDefClassObj instance which should be subsequently referenced.
	 */
	IGiKbPubDefClassObj realise();

	/**
	 *	Forget this instance from the cache.
	 *	<p>
	 *	This method should only be invoked by implementation internals.
	 */
	void forget();

	/**
	 *	Re-read this instance by it's primary key.
	 *
	 *	@return	IGiKbPubDefClassObj the reference to the cached or read (realised) instance.
	 */
	IGiKbPubDefClassObj read();

	/**
	 *	Re-read this instance by it's primary key.
	 *
	 *	@return	IGiKbPubDefClassObj the reference to the cached or read (realised) instance.
	 */
	IGiKbPubDefClassObj read( boolean forceRead );

	/**
	 *	Initialize and return a locked edition of this DefClass instance.
	 *
	 *	@return	The newly locked IGiKbPubDefClassEditObj edition of this instance.
	 */
	IGiKbPubDefClassEditObj beginEdit();

	/**
	 *	End this edition of this DefClass instance.
	 *
	 *	@throws	CFNotSupportedException if you try to end a read-only view.
	 */
	void endEdit();

	/**
	 *	Get the current edition of this DefClass instance.
	 *
	 *	@return	The IGiKbPubDefClassEditObj edition of this instance.
	 */
	IGiKbPubDefClassEditObj getEdit();

	/**
	 *	Get the current edition of this DefClass instance as a IGiKbPubDefClassEditObj.
	 *
	 *	@return	The IGiKbPubDefClassEditObj edition of this instance.
	 */
	IGiKbPubDefClassEditObj getEditAsDefClass();

	/**
	 *	Get the IGiKbPubDefClassTableObj table cache which manages this instance.
	 *
	 *	@return	IGiKbPubDefClassTableObj table cache which manages this instance.
	 */
	IGiKbPubDefClassTableObj getDefClassTable();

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
	 *	Get the IGiKbPubDefClass instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	IGiKbPubDefClass instance which currently backs this object.
	 */
	IGiKbPubDefClass getRec();

	/**
	 *	Internal use only.
	 */
	void setRec( IGiKbPubDefClass value );

	/**
	 *	Get the IGiKbPubDefClass instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	IGiKbPubDefClass instance which currently backs this object.
	 */
	IGiKbPubDefClass getDefClassRec();

	/**
	 *	Get the primary key of this instance.
	 *
	 *	@return	Short primary key for this instance.
	 */
	Short getPKey();

	/**
	 *	Set the primary key of this instance.
	 *	<p>
	 *	This method should only be invoked by implementation internals.
	 *
	 *	@param Short primary key value for this instance.
	 */
	void setPKey( Short value );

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
	 *	Get the optional IGiKbPubDefClassObj instance referenced by the BaseDefClass key.
	 *
	 *	@return	The optional IGiKbPubDefClassObj instance referenced by the BaseDefClass key.
	 */
	IGiKbPubDefClassObj getOptionalParentBaseDefClass();

	/**
	 *	Get the optional IGiKbPubDefClassObj instance referenced by the BaseDefClass key.
	 *
	 *	@return	The optional IGiKbPubDefClassObj instance referenced by the BaseDefClass key.
	 */
	IGiKbPubDefClassObj getOptionalParentBaseDefClass( boolean forceRead );

	/**
	 *	Get the required short attribute Id.
	 *
	 *	@return	The required short attribute Id.
	 */
	short getRequiredId();

	/**
	 *	Get the required String attribute Name.
	 *
	 *	@return	The required String attribute Name.
	 */
	String getRequiredName();

	/**
	 *	Get the optional Short attribute BaseId.
	 *
	 *	@return	The optional Short attribute BaseId.
	 */
	Short getOptionalBaseId();

	/**
	 *	Internal use only.
	 */
	void copyPKeyToRec();

	/**
	 *	Internal use only.
	 */
	void copyRecToPKey();

}
