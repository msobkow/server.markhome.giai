// Description: Java 25 Public Schema Object interface for InterNetPub.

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
import server.markhome.giai.v1_1.internet.internetpub.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;

public interface IInterNetPubSchemaObj
	extends ISecurePubSchemaObj
{
	public ISecurePubSchema getSecurePubBackingStore();
	public void setSecurePubBackingStore(ISecurePubSchema securepubBackingStore);

	public IInterNetPubSchema getInterNetPubBackingStore();
	public void setInterNetPubBackingStore(IInterNetPubSchema internetpubBackingStore);

	/**
	 *	Get the License interface for the schema.
	 *
	 *	@return	The IInterNetPubLicenseTableObj interface implementation for the schema.
	 */
	IInterNetPubLicenseTableObj getLicenseTableObj();

	/**
	 *	Get the MajorVersion interface for the schema.
	 *
	 *	@return	The IInterNetPubMajorVersionTableObj interface implementation for the schema.
	 */
	IInterNetPubMajorVersionTableObj getMajorVersionTableObj();

	/**
	 *	Get the MimeType interface for the schema.
	 *
	 *	@return	The IInterNetPubMimeTypeTableObj interface implementation for the schema.
	 */
	IInterNetPubMimeTypeTableObj getMimeTypeTableObj();

	/**
	 *	Get the MinorVersion interface for the schema.
	 *
	 *	@return	The IInterNetPubMinorVersionTableObj interface implementation for the schema.
	 */
	IInterNetPubMinorVersionTableObj getMinorVersionTableObj();

	/**
	 *	Get the SubProject interface for the schema.
	 *
	 *	@return	The IInterNetPubSubProjectTableObj interface implementation for the schema.
	 */
	IInterNetPubSubProjectTableObj getSubProjectTableObj();

	/**
	 *	Get the Tld interface for the schema.
	 *
	 *	@return	The IInterNetPubTldTableObj interface implementation for the schema.
	 */
	IInterNetPubTldTableObj getTldTableObj();

	/**
	 *	Get the TopDomain interface for the schema.
	 *
	 *	@return	The IInterNetPubTopDomainTableObj interface implementation for the schema.
	 */
	IInterNetPubTopDomainTableObj getTopDomainTableObj();

	/**
	 *	Get the TopProject interface for the schema.
	 *
	 *	@return	The IInterNetPubTopProjectTableObj interface implementation for the schema.
	 */
	IInterNetPubTopProjectTableObj getTopProjectTableObj();

	/**
	 *	Get the URLProtocol interface for the schema.
	 *
	 *	@return	The IInterNetPubURLProtocolTableObj interface implementation for the schema.
	 */
	IInterNetPubURLProtocolTableObj getURLProtocolTableObj();
}
