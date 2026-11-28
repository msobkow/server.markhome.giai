
// Description: Java JPA Factory interface for URLProtocol.

/*
 *	server.markhome.giai.BusModel
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model
 *	
 *	Copyright 2016-2027 Mark Stephen Sobkow
 *	
 *	This file is part of the Yorkton Code Fractal Business Model.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model
 *	is available under dual commercial license from Mark Stephen Sobkow, or under the terms
 *	of the GNU General Public License, Version 3 or later with classpath exception.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model is
 *	free software: you can redistribute it and/or modify it under the terms of the GNU General
 *	Public License as published by the Free Software Foundation, either version 3 of the License, or
 *	(at your option) any later version.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model is
 *	distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY; without even
 *	the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE express or
 *	implied unless required by Canadian Software Standards or International Law and Treaties.
 *	
 *	You should have received a copy of the GNU General Public License along with
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model.
 *	If not, see https://www.gnu.org/licenses/.
 *	
 *	If you wish to modify and use this code without publishing your changes, or integrate
 *	it with proprietary code, please contact Mark Stephen Sobkow for a commercial license
 *	at mark.sobkow@gmail.com
 *	
 */

package server.markhome.giai.v1_1.internet.internet;

import java.lang.reflect.*;
import java.net.*;
import java.rmi.*;
import java.sql.*;
import java.text.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;

import server.markhome.giai.v1_1.internet.internetprotobj.*;

/*
 *	IInterNetURLProtocolFactory interface for URLProtocol
 */
public interface IInterNetURLProtocolFactory extends IInterNetProtURLProtocolFactory
{

	/**
	 *	Allocate a primary history key for URLProtocol instances.
	 *
	 *	@return	The new instance.
	 */
	IInterNetURLProtocolHPKey newHPKey();

	/**
	 *	Allocate a protected primary history key for URLProtocol instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IInterNetProtURLProtocolHPKey asProtected(IInterNetURLProtocolHPKey src);

	/**
	 *	Allocate a public primary history key for URLProtocol instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IInterNetPubURLProtocolHPKey asPublic(IInterNetURLProtocolHPKey src);

	/**
	 *	Allocate a UNameIdx key over URLProtocol instances.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetURLProtocolByUNameIdxKey newByUNameIdxKey();

	/**
	 *	Allocate a protected UNameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtURLProtocolByUNameIdxKey asProtected(IInterNetURLProtocolByUNameIdxKey src);

	/**
	 *	Allocate a public UNameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubURLProtocolByUNameIdxKey asPublic(IInterNetURLProtocolByUNameIdxKey src);

	/**
	 *	Allocate a IsSecureIdx key over URLProtocol instances.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetURLProtocolByIsSecureIdxKey newByIsSecureIdxKey();

	/**
	 *	Allocate a protected IsSecureIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtURLProtocolByIsSecureIdxKey asProtected(IInterNetURLProtocolByIsSecureIdxKey src);

	/**
	 *	Allocate a public IsSecureIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubURLProtocolByIsSecureIdxKey asPublic(IInterNetURLProtocolByIsSecureIdxKey src);

	/**
	 *	Allocate a URLProtocol interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetURLProtocol newRec();

	/**
	 *	Allocate a protected URLProtocol interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtURLProtocol asProtected(IInterNetURLProtocol src);

	/**
	 *	Allocate a public URLProtocol interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubURLProtocol asPublic(IInterNetURLProtocol src);

	/**
	 *	Allocate a URLProtocol history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetURLProtocolH newHRec();

	/**
	 *	Allocate a protected URLProtocol history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtURLProtocolH asProtected(IInterNetURLProtocolH src);

	/**
	 *	Allocate a public URLProtocol history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubURLProtocolH asPublic(IInterNetURLProtocolH src);

}
