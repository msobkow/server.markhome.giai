// Description: Java 25 Object interface for SecurePub SecSession.

/*
 *	server.markhome.giai.Secure
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation 1.1 Secure - Security Services
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow mark.sobkow@gmail.com
 *	
 *	These files are part of Guided Intelligence Architecture Implementation Security Services.
 *	
 *	Licensed under the Apache License, Version 2.0 (the "License"); you may not use this
 *	file except in compliance with the License.  You may obtain a copy of the License at
 *	
 *	http://www.apache.org/licenses/LICENSE-2.0
 *	
 *	Yorkton Code Fractal Security Services is distributed in the hope that it will be useful,
 *	but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY
 *	or FITNESS FOR A PARTICULAR PURPOSE express or implied unless required by
 *	Canadian Software Standards or International Law or Treaties.
 *	
 *	See the License for the specific language governing permissions and limitations under
 *	the License.
 *	
 */

package server.markhome.giai.v1_1.secure.securepubobj;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.giai.v1_1.secure.securepub.*;

public interface ISecurePubSecSessionObj
	extends ICFAnyObj
{
	/**
	 *	Initially, the class code for an object is ISecurePubSecSession.CLASS_CODE, but the Obj layer relies on class code translation to map those
	 *	backing store entities to a runtime set of front-facing classcodes that the clients download and use when talking to the server implementing this code base.
	 *
	 *	@return The runtime class code used by this object. Only after the system is fully booted are these values stable and reliable.
	 */
	int getClassCode();
	/**
	 *	Realise this instance of a SecSession.
	 *
	 *	@return	SecurePubSecSessionObj instance which should be subsequently referenced.
	 */
	ISecurePubSecSessionObj realise();

	/**
	 *	Forget this instance from the cache.
	 *	<p>
	 *	This method should only be invoked by implementation internals.
	 */
	void forget();

	/**
	 *	Re-read this instance by it's primary key.
	 *
	 *	@return	ISecurePubSecSessionObj the reference to the cached or read (realised) instance.
	 */
	ISecurePubSecSessionObj read();

	/**
	 *	Re-read this instance by it's primary key.
	 *
	 *	@return	ISecurePubSecSessionObj the reference to the cached or read (realised) instance.
	 */
	ISecurePubSecSessionObj read( boolean forceRead );

	/**
	 *	Initialize and return a locked edition of this SecSession instance.
	 *
	 *	@return	The newly locked ISecurePubSecSessionEditObj edition of this instance.
	 */
	ISecurePubSecSessionEditObj beginEdit();

	/**
	 *	End this edition of this SecSession instance.
	 *
	 *	@throws	CFNotSupportedException if you try to end a read-only view.
	 */
	void endEdit();

	/**
	 *	Get the current edition of this SecSession instance.
	 *
	 *	@return	The ISecurePubSecSessionEditObj edition of this instance.
	 */
	ISecurePubSecSessionEditObj getEdit();

	/**
	 *	Get the current edition of this SecSession instance as a ISecurePubSecSessionEditObj.
	 *
	 *	@return	The ISecurePubSecSessionEditObj edition of this instance.
	 */
	ISecurePubSecSessionEditObj getEditAsSecSession();

	/**
	 *	Get the ISecurePubSecSessionTableObj table cache which manages this instance.
	 *
	 *	@return	ISecurePubSecSessionTableObj table cache which manages this instance.
	 */
	ISecurePubSecSessionTableObj getSecSessionTable();

	/**
	 *	Get the ISecurePubSchemaObj schema cache which manages this instance.
	 *
	 *	@return	ISecurePubSchemaObj schema cache which manages this instance.
	 */
	ISecurePubSchemaObj getSchema();

	/**
	 *	Set the ISecurePubSchemaObj schema cache which manages this instance.
	 *	Should only be used to install overloads of the buff implementation wired specifically to a transport implementation
	 *	that eventually hits a server running a JPA backend.
	 *
	 *	@param schema	ISecurePubSchemaObj schema cache which manages this instance.
	 */
	void setSchema(ISecurePubSchemaObj schema);

	/**
	 *	Get the ISecurePubSecSession instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	ISecurePubSecSession instance which currently backs this object.
	 */
	ISecurePubSecSession getRec();

	/**
	 *	Internal use only.
	 */
	void setRec( ISecurePubSecSession value );

	/**
	 *	Get the ISecurePubSecSession instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	ISecurePubSecSession instance which currently backs this object.
	 */
	ISecurePubSecSession getSecSessionRec();

	/**
	 *	Get the primary key of this instance.
	 *
	 *	@return	ICFKeyHash256 primary key for this instance.
	 */
	ICFKeyHash256 getPKey();

	/**
	 *	Set the primary key of this instance.
	 *	<p>
	 *	This method should only be invoked by implementation internals.
	 *
	 *	@param ICFKeyHash256 primary key value for this instance.
	 */
	void setPKey( ICFKeyHash256 value );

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
	 *	Get the required ISecurePubSecUserObj instance referenced by the SecUser key.
	 *
	 *	@return	The required ISecurePubSecUserObj instance referenced by the SecUser key.
	 */
	ISecurePubSecUserObj getRequiredContainerSecUser();

	/**
	 *	Get the required ISecurePubSecUserObj instance referenced by the SecUser key.
	 *
	 *	@return	The required ISecurePubSecUserObj instance referenced by the SecUser key.
	 */
	ISecurePubSecUserObj getRequiredContainerSecUser( boolean forceRead );

	/**
	 *	Get the required CFDbKeyHash256 attribute SecSessionId.
	 *
	 *	@return	The required CFDbKeyHash256 attribute SecSessionId.
	 */
	CFDbKeyHash256 getRequiredSecSessionId();

	/**
	 *	Get the required CFDbKeyHash256 attribute SecUserId.
	 *
	 *	@return	The required CFDbKeyHash256 attribute SecUserId.
	 */
	CFDbKeyHash256 getRequiredSecUserId();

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
	 *	Internal use only.
	 */
	void copyPKeyToRec();

	/**
	 *	Internal use only.
	 */
	void copyRecToPKey();

}
