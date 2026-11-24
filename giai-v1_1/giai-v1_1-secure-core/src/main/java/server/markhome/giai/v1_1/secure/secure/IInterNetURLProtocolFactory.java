
// Description: Java JPA Factory interface for URLProtocol.

/*
 *	server.markhome.giai.InterNet
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation Internet Essentials
 *	
 *	This file is part of Guided Intelligence Architecture Implementation.
 *	
 *	Licensed under the Apache License, Version 2.0 (the "License"); you may not use this
 *	file except in compliance with the License.  You may obtain a copy of the License at
 *	
 *	http://www.apache.org/licenses/LICENSE-2.0
 *	
 *	Guided Intelligence Architecture Implementation InterNet Essentials is distributed in
 *	the hope that it will be useful, but WITHOUT ANY WARRANTY; without even the implied
 *	warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE express or implied unless
 *	required by Canadian Software Standards or International Law or Treaties.
 *	
 */

package server.markhome.giai.v1_1.secure.secure;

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
