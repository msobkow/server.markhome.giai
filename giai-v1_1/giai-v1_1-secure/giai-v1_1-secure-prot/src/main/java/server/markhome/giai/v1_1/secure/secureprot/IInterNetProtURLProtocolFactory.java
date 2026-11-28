
// Description: Java Protected Factory interface for URLProtocol.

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

package server.markhome.giai.v1_1.secure.secureprot;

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
import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.internet.internetpub.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.internet.internetprotobj.*;

/*
 *	IInterNetProtURLProtocolFactory protected interface for URLProtocol
 */
public interface IInterNetProtURLProtocolFactory extends IInterNetPubURLProtocolFactory
{

	/**
	 *	Allocate a protected primary history key for URLProtocol instances.
	 *
	 *	@return	The new instance.
	 */
	IInterNetProtURLProtocolHPKey newProtHPKey();

	/**
	 *	Allocate a public primary history key for URLProtocol instances from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	IInterNetPubURLProtocolHPKey asPublic(IInterNetProtURLProtocolHPKey src);

	/**
	 *	Allocate a protected UNameIdx key over protected URLProtocol instances.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtURLProtocolByUNameIdxKey newProtByUNameIdxKey();

	/**
	 *	Allocate a public UNameIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubURLProtocolByUNameIdxKey asPublic(IInterNetProtURLProtocolByUNameIdxKey src);

	/**
	 *	Allocate a protected IsSecureIdx key over protected URLProtocol instances.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtURLProtocolByIsSecureIdxKey newProtByIsSecureIdxKey();

	/**
	 *	Allocate a public IsSecureIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubURLProtocolByIsSecureIdxKey asPublic(IInterNetProtURLProtocolByIsSecureIdxKey src);

	/**
	 *	Allocate a protected URLProtocol interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtURLProtocol newProtRec();

	/**
	 *	Allocate a public URLProtocol interface from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubURLProtocol asPublic(IInterNetProtURLProtocol src);

	/**
	 *	Allocate a protected URLProtocol history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtURLProtocolH newProtHRec();

	/**
	 *	Allocate a public URLProtocol history interface implementation from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubURLProtocolH asPublic(IInterNetProtURLProtocolH src);

}
