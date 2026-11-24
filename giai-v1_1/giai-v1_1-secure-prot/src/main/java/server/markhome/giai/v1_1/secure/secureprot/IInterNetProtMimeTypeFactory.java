
// Description: Java Protected Factory interface for MimeType.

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
 *	IInterNetProtMimeTypeFactory protected interface for MimeType
 */
public interface IInterNetProtMimeTypeFactory extends IInterNetPubMimeTypeFactory
{

	/**
	 *	Allocate a protected primary history key for MimeType instances.
	 *
	 *	@return	The new instance.
	 */
	IInterNetProtMimeTypeHPKey newProtHPKey();

	/**
	 *	Allocate a public primary history key for MimeType instances from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	IInterNetPubMimeTypeHPKey asPublic(IInterNetProtMimeTypeHPKey src);

	/**
	 *	Allocate a protected UNameIdx key over protected MimeType instances.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtMimeTypeByUNameIdxKey newProtByUNameIdxKey();

	/**
	 *	Allocate a public UNameIdx key from a protected instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubMimeTypeByUNameIdxKey asPublic(IInterNetProtMimeTypeByUNameIdxKey src);

	/**
	 *	Allocate a protected MimeType interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtMimeType newProtRec();

	/**
	 *	Allocate a public MimeType interface from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubMimeType asPublic(IInterNetProtMimeType src);

	/**
	 *	Allocate a protected MimeType history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtMimeTypeH newProtHRec();

	/**
	 *	Allocate a public MimeType history interface implementation from a protected interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubMimeTypeH asPublic(IInterNetProtMimeTypeH src);

}
