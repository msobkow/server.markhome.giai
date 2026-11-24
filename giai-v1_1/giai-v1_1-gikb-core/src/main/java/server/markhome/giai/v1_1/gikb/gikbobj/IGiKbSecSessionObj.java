// Description: Java 25 Object interface for GiKb SecSession.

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

public interface IGiKbSecSessionObj
	extends ICFAnyObj
{
	/**
	 *	Initially, the class code for an object is IGiKbSecSession.CLASS_CODE, but the Obj layer relies on class code translation to map those
	 *	backing store entities to a runtime set of front-facing classcodes that the clients download and use when talking to the server implementing this code base.
	 *
	 *	@return The runtime class code used by this object. Only after the system is fully booted are these values stable and reliable.
	 */
	int getClassCode();
	/**
	 *	Realise this instance of a SecSession.
	 *
	 *	@return	GiKbSecSessionObj instance which should be subsequently referenced.
	 */
	IGiKbSecSessionObj realise();

	/**
	 *	Forget this instance from the cache.
	 *	<p>
	 *	This method should only be invoked by implementation internals.
	 */
	void forget();

	/**
	 *	Re-read this instance by it's primary key.
	 *
	 *	@return	IGiKbSecSessionObj the reference to the cached or read (realised) instance.
	 */
	IGiKbSecSessionObj read();

	/**
	 *	Re-read this instance by it's primary key.
	 *
	 *	@return	IGiKbSecSessionObj the reference to the cached or read (realised) instance.
	 */
	IGiKbSecSessionObj read( boolean forceRead );

	/**
	 *	Initialize and return a locked edition of this SecSession instance.
	 *
	 *	@return	The newly locked IGiKbSecSessionEditObj edition of this instance.
	 */
	IGiKbSecSessionEditObj beginEdit();

	/**
	 *	End this edition of this SecSession instance.
	 *
	 *	@throws	CFNotSupportedException if you try to end a read-only view.
	 */
	void endEdit();

	/**
	 *	Get the current edition of this SecSession instance.
	 *
	 *	@return	The IGiKbSecSessionEditObj edition of this instance.
	 */
	IGiKbSecSessionEditObj getEdit();

	/**
	 *	Get the current edition of this SecSession instance as a IGiKbSecSessionEditObj.
	 *
	 *	@return	The IGiKbSecSessionEditObj edition of this instance.
	 */
	IGiKbSecSessionEditObj getEditAsSecSession();

	/**
	 *	Get the IGiKbSecSessionTableObj table cache which manages this instance.
	 *
	 *	@return	IGiKbSecSessionTableObj table cache which manages this instance.
	 */
	IGiKbSecSessionTableObj getSecSessionTable();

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
	 *	Get the IGiKbSecSession instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	IGiKbSecSession instance which currently backs this object.
	 */
	IGiKbSecSession getRec();

	/**
	 *	Internal use only.
	 */
	void setRec( IGiKbSecSession value );

	/**
	 *	Get the IGiKbSecSession instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	IGiKbSecSession instance which currently backs this object.
	 */
	IGiKbSecSession getSecSessionRec();

	/**
	 *	Get the primary key of this instance.
	 *
	 *	@return	$implCommaIJavaOptAtomType$ primary key for this instance.
	 */
	$implCommaIJavaOptAtomType$ getPKey();

	/**
	 *	Set the primary key of this instance.
	 *	<p>
	 *	This method should only be invoked by implementation internals.
	 *
	 *	@param $implCommaIJavaOptAtomType$ primary key value for this instance.
	 */
	void setPKey( $implCommaIJavaOptAtomType$ value );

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
	 *	Get the required IGiKbSecUserObj instance referenced by the SecUser key.
	 *
	 *	@return	The required IGiKbSecUserObj instance referenced by the SecUser key.
	 */
	IGiKbSecUserObj getRequiredContainerSecUser();

	/**
	 *	Get the required IGiKbSecUserObj instance referenced by the SecUser key.
	 *
	 *	@return	The required IGiKbSecUserObj instance referenced by the SecUser key.
	 */
	IGiKbSecUserObj getRequiredContainerSecUser( boolean forceRead );

	/**
	 *	Get the required IGiKbSecUserObj instance referenced by the SecProxy key.
	 *
	 *	@return	The required IGiKbSecUserObj instance referenced by the SecProxy key.
	 */
	IGiKbSecUserObj getRequiredParentSecProxy();

	/**
	 *	Get the required IGiKbSecUserObj instance referenced by the SecProxy key.
	 *
	 *	@return	The required IGiKbSecUserObj instance referenced by the SecProxy key.
	 */
	IGiKbSecUserObj getRequiredParentSecProxy( boolean forceRead );

	/**
	 *	Get the required UUID attribute SecSessionId.
	 *
	 *	@return	The required UUID attribute SecSessionId.
	 */
	UUID getRequiredSecSessionId();

	/**
	 *	Get the required UUID attribute SecUserId.
	 *
	 *	@return	The required UUID attribute SecUserId.
	 */
	UUID getRequiredSecUserId();

	/**
	 *	Get the optional String attribute SecDevName.
	 *
	 *	@return	The optional String attribute SecDevName.
	 */
	String getOptionalSecDevName();

	/**
	 *	Get the required LocalDateTime attribute Start.
	 *
	 *	@return	The required LocalDateTime attribute Start.
	 */
	LocalDateTime getRequiredStart();

	/**
	 *	Get the optional LocalDateTime attribute Finish.
	 *
	 *	@return	The optional LocalDateTime attribute Finish.
	 */
	LocalDateTime getOptionalFinish();

	/**
	 *	Get the optional UUID attribute SecProxyId.
	 *
	 *	@return	The optional UUID attribute SecProxyId.
	 */
	UUID getOptionalSecProxyId();

	/**
	 *	Internal use only.
	 */
	void copyPKeyToRec();

	/**
	 *	Internal use only.
	 */
	void copyRecToPKey();

}
