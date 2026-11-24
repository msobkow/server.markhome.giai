// Description: Java 25 Public Instance Edit Object interface for GiKb SecSession.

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
import org.apache.commons.text.StringEscapeUtils;

import server.markhome.giai.v1_1.gikb.gikbpub.*;

public interface IGiKbPubSecSessionEditObj
	extends IGiKbPubSecSessionObj
{
	/*
	 *	Get the original for this edition as the base type for the class hierarchy.
	 *
	 *	@return The original, non-modifiable instance as a base IGiKbPubSecSessionObj.
	 */
	IGiKbPubSecSessionObj getOrig();

	/*
	 *	Get the original for this edition cast as the specified type.
	 *
	 *	@return The original, non-modifiable instance cast to a IGiKbPubSecSessionObj.
	 */
	IGiKbPubSecSessionObj getOrigAsSecSession();

	/*
	 *	create() may return a different instance than the
	 *	one used to invoke the operation.  All future references
	 *	should be to the returned instance, not the original
	 *	invoker.  You should lose all references to the original
	 *	invoker.
	 *
	 *	@return The created instance.
	 */
	IGiKbPubSecSessionObj create();

	/*
	 *	Update the instance.
	 */
	IGiKbPubSecSessionEditObj update();

	/*
	 *	Delete the instance.
	 */
	IGiKbPubSecSessionEditObj deleteInstance();

	/**
	 *	Get the IGiKbPubSecUserObj instance referenced by the SecUser key.
	 *
	 *	@return	The IGiKbPubSecUserObj instance referenced by the SecUser key.
	 */
	IGiKbPubSecUserObj getRequiredContainerSecUser();

	/**
	 *	Get the required IGiKbPubSecUserObj instance referenced by the SecUser key.
	 *
	 *	@return	The required IGiKbPubSecUserObj instance referenced by the SecUser key.
	 */
	IGiKbPubSecUserObj getRequiredContainerSecUser( boolean forceRead );

	/**
	 *	Set the IGiKbPubSecUserObj instance referenced by the SecUser key.
	 *
	 *	@param	value	the IGiKbPubSecUserObj instance to be referenced by the SecUser key.
	 */
	void setRequiredContainerSecUser( IGiKbPubSecUserObj value );

	/**
	 *	Get the IGiKbPubSecUserObj instance referenced by the SecProxy key.
	 *
	 *	@return	The IGiKbPubSecUserObj instance referenced by the SecProxy key.
	 */
	IGiKbPubSecUserObj getRequiredParentSecProxy();

	/**
	 *	Get the required IGiKbPubSecUserObj instance referenced by the SecProxy key.
	 *
	 *	@return	The required IGiKbPubSecUserObj instance referenced by the SecProxy key.
	 */
	IGiKbPubSecUserObj getRequiredParentSecProxy( boolean forceRead );

	/**
	 *	Set the IGiKbPubSecUserObj instance referenced by the SecProxy key.
	 *
	 *	@param	value	the IGiKbPubSecUserObj instance to be referenced by the SecProxy key.
	 */
	void setRequiredParentSecProxy( IGiKbPubSecUserObj value );

	/**
	 *	Get the required UUID attribute SecSessionId.
	 *
	 *	@return	The required UUID attribute SecSessionId.
	 */
	UUID getRequiredSecSessionId();

	/**
	 *	Set the required UUID attribute SecSessionId.
	 *
	 *	@param value The required UUID attribute SecSessionId value to be applied.
	 */
	void setRequiredSecSessionId(UUID value);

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
	 *	Set the optional String attribute SecDevName.
	 *
	 *	@param value The optional String attribute SecDevName value to be applied.
	 */
	void setOptionalSecDevName(String value);

	/**
	 *	Get the required LocalDateTime attribute Start.
	 *
	 *	@return	The required LocalDateTime attribute Start.
	 */
	LocalDateTime getRequiredStart();

	/**
	 *	Set the required LocalDateTime attribute Start.
	 *
	 *	@param value The required LocalDateTime attribute Start value to be applied.
	 */
	void setRequiredStart(LocalDateTime value);

	/**
	 *	Get the optional LocalDateTime attribute Finish.
	 *
	 *	@return	The optional LocalDateTime attribute Finish.
	 */
	LocalDateTime getOptionalFinish();

	/**
	 *	Set the optional LocalDateTime attribute Finish.
	 *
	 *	@param value The optional LocalDateTime attribute Finish value to be applied.
	 */
	void setOptionalFinish(LocalDateTime value);

	/**
	 *	Get the optional UUID attribute SecProxyId.
	 *
	 *	@return	The optional UUID attribute SecProxyId.
	 */
	UUID getOptionalSecProxyId();

	public void copyRecToOrig();
	public void copyOrigToRec();

}
