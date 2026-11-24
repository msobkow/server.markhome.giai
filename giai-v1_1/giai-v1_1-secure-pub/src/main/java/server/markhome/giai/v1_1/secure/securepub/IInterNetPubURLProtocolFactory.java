
// Description: Java Public Factory interface for URLProtocol.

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

package server.markhome.giai.v1_1.secure.securepub;

import java.lang.reflect.*;
import java.net.*;
import java.rmi.*;
import java.sql.*;
import java.text.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.giai.v1_1.secure.securepub.*;

/*
 *	IInterNetPubURLProtocolFactory public interface for URLProtocol
 */
public interface IInterNetPubURLProtocolFactory
{

	/**
	 *	Allocate a public primary history key for URLProtocol instances.
	 *
	 *	@return	The new instance.
	 */
	IInterNetPubURLProtocolHPKey newPubHPKey();

	/**
	 *	Allocate a public UNameIdx key over public URLProtocol instances.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubURLProtocolByUNameIdxKey newPubByUNameIdxKey();

	/**
	 *	Allocate a public IsSecureIdx key over public URLProtocol instances.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubURLProtocolByIsSecureIdxKey newPubByIsSecureIdxKey();

	/**
	 *	Allocate a public URLProtocol interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubURLProtocol newPubRec();

	/**
	 *	Allocate a public URLProtocol history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubURLProtocolH newPubHRec();

}
