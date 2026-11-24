// Description: Java 25 Protected Schema Object interface for InterNetProt.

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

package server.markhome.giai.v1_1.secure.secureprotobj;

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
import server.markhome.giai.v1_1.internet.internetprot.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;

public interface IInterNetProtSchemaObj
	extends ISecurePubSchemaObj
{
	public ISecurePubSchema getSecureProtBackingStore();
	public void setSecureProtBackingStore(ISecurePubSchema secureprotBackingStore);

	public IInterNetProtSchema getInterNetProtBackingStore();
	public void setInterNetProtBackingStore(IInterNetProtSchema internetprotBackingStore);

	/**
	 *	Get the License interface for the schema.
	 *
	 *	@return	The IInterNetProtLicenseTableObj interface implementation for the schema.
	 */
	IInterNetProtLicenseTableObj getLicenseTableObj();

	/**
	 *	Get the MajorVersion interface for the schema.
	 *
	 *	@return	The IInterNetProtMajorVersionTableObj interface implementation for the schema.
	 */
	IInterNetProtMajorVersionTableObj getMajorVersionTableObj();

	/**
	 *	Get the MimeType interface for the schema.
	 *
	 *	@return	The IInterNetProtMimeTypeTableObj interface implementation for the schema.
	 */
	IInterNetProtMimeTypeTableObj getMimeTypeTableObj();

	/**
	 *	Get the MinorVersion interface for the schema.
	 *
	 *	@return	The IInterNetProtMinorVersionTableObj interface implementation for the schema.
	 */
	IInterNetProtMinorVersionTableObj getMinorVersionTableObj();

	/**
	 *	Get the SubProject interface for the schema.
	 *
	 *	@return	The IInterNetProtSubProjectTableObj interface implementation for the schema.
	 */
	IInterNetProtSubProjectTableObj getSubProjectTableObj();

	/**
	 *	Get the Tld interface for the schema.
	 *
	 *	@return	The IInterNetProtTldTableObj interface implementation for the schema.
	 */
	IInterNetProtTldTableObj getTldTableObj();

	/**
	 *	Get the TopDomain interface for the schema.
	 *
	 *	@return	The IInterNetProtTopDomainTableObj interface implementation for the schema.
	 */
	IInterNetProtTopDomainTableObj getTopDomainTableObj();

	/**
	 *	Get the TopProject interface for the schema.
	 *
	 *	@return	The IInterNetProtTopProjectTableObj interface implementation for the schema.
	 */
	IInterNetProtTopProjectTableObj getTopProjectTableObj();

	/**
	 *	Get the URLProtocol interface for the schema.
	 *
	 *	@return	The IInterNetProtURLProtocolTableObj interface implementation for the schema.
	 */
	IInterNetProtURLProtocolTableObj getURLProtocolTableObj();
}
