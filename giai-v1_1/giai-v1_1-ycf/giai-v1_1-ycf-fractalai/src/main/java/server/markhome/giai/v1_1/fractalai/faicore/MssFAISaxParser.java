/*
 *	server.markhome.giai.v1_1.ycf - Guided Intelligence Architecture Implementation Yorkton Code Fractal 1.1.42
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *
 *	These files are part of the Guided Intelligence Architecture Implementation Project GiAI Yorkton Code Fractal 1.1.42 tool used to produce
 *	the data storage repositories that GiAI uses to track and manage world-state information.  The tool produces Java JDK 25 compatible source code
 *	with attention to the restrictions imposed by TeaVM to also produce support for JavaScript based clients.  This code base is a direct copy and refactor
 *	pass of the Alpha 20 202611290000 code that was released for Yorkton Code Fractal 2.13.42-alpha20-202611290000; only the names of the packages, directories,
 *	licensing, and virtually everything else has changed, but the essence of how the Fractal operates and provides its functionality is unchanged.  Once this version
 *	successfully runs the knowledge base and models for the GiAI 1.1 systems, Alpha 21 will be released based on this variant of the code, and the code under
 *	The github repository git://github.com/msobkow/server.markhome.giai.giaiycf will be decommissioned and no longer included in the line and source counts for
 *	the project.
 *
 *	The old 2.13 foundation library CFLib and its sub-packages becomes the foundation of the giai-v1_1-ycf-core Service interfaces and implementations; they are
 *	Licensed under the GNU Librery General Public License, Version 3.0 or later, or under a Commercial License purchased from Mark Stephen Sobkow by contacting
 *	him at mark.sobkow@gmai.com negotiating terms to cover your legal requirements for your product and tool development plans, arrange payment using Canadian
 *	legal currency transfer facilities, and receive your customized Commercial License granting permission to extend and enhance the GNU Library GPL 3.0 or
 *	later and GNU GPL 3.0 or later licensed code base.
 *
 *	Most other GiAI code is licensed under the GNU General Public License, Version 3.0 or later, or under a Commercial License purchesed from Mark Sobkow
 *	as described above, with the sole exception of the GiAISecure and GiAIInterNet Schema Definitions and their fractal and hand-written implementations,
 *	which are Licensed under the Apache 2.0 License, as they are used to form the foundations for code used to secure end development applications and systems
 *	according to national and local security considerations, and to access the InterNet according to any security restrictions required by the duly elected
 *	government of the nation in question and the implementation of the security considerations.
 *
 *	In the event that you purchase a Commercial Development License, your License will be terminated if your organization distributes the application
 *	source code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or
 *	if you violate International or Canadian Legal Restrictions on Software Development and Deployment.
 *
 *	In the event that you purchase a Commercial Distribution License, your License will be terminated if your oganization is rebranded, merged, or restructured.
 *
 *	In the event that you purchase a Transferrable Commercial License, your License is only terminated if your organization develops or produces illegal software
 *	tools and technologies according to International Treaty Law, or Laws of the Country of Canada, in accordance with the legal restrictions on Canadian
 *	Application Source Code Development, Deployment, and Distribution.
 *
 *	Any one of these Licenses comprises your organization's "License". You may not use these files nor derive variations of them except in compliance with the
 *	License or Commercial License applicable to the source code files in question.
 *
 *	Samples of the Commercial License permission grants are available at the following URL.  You should also have received samples of the commercial licenses with
 *	this module of application code or configuration and driver data.
 *
 *		https://msobkow.github.io/mark-stephen-sobkows-licenses/
 *		file:sample-giai-v1_1-ethical-development-license.txt
 *		file:sample-giai-v1_1-ethical-deployment-license.txt
 *		file:sample-giai-v1_1-ethical-distribution-license.txt
 *		file:sample-giai-v1_1-transferrable-ethical-license.txt
 *
 *	but do not actually grant any permissions to your organization as they have not yet been negotiated for, paid for, or delivered to your organization; they are
 *	only examples of what permissions the Commercial Licenses grant.
 *
 *	You may obtain a copy of the Open Source Licenses supported at:
 *
    http://gnu.org/
    http://apache.org/
 *
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen
 *	Sobkow for a commercial license at mark.sobkow@gmail.com.
 *
 *	SPDX-License-Identifier: Apache-2.0-or-later
 *	SPDX-License-Identifier: LGPL-3.0-or-later
 *	SPDX-License-Identifier: GPL-3.0-or-later
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-development-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-deployment-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-distribution-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-transferrable-ethical-license
 */

package server.markhome.giai.v1_1.ycf.msscf;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Vector;

import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.Logger;
import org.xml.sax.ContentHandler;
import org.xml.sax.Locator;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;

import org.msscf.msscf.v2_13.cflib.CFLib.*;
import org.msscf.msscf.v2_13.cflib.CFLib.xml.*;

/**
 *	A RuleCartridgeParser is a JAXP 1.3 Validating XML parser
 *	for documents conforming to the MSS Generator Knowledge Base
 *	Rule Cartridge schema.
 *
 *	@see	http://generator.msobkow.com/xsd/genkb-1.0.6-cartridge.
 */
public abstract class MssCFSaxParser extends CFLibXmlCoreSaxParser implements ContentHandler {

	protected MssCFEngine cfEngine;

	public MssCFEngine getEngine()
	{
		return( cfEngine );
	}

	public void setEngine( MssCFEngine value )
	{
		cfEngine = value;
	}

	/**
	 *	During a cartridge parse, sub-files are automatically resolved and loaded
	 *	from the root directory where the cartridge was found.
	 */
	private String documentRootDir = null;

	/**
	 *	The source URI for locating schemas
	 */
	public final static String	BASE_SCHEMA_URI = "http://gitlab.markhome.server:8088/msscf/2.0.13/xsd/";

	/**
	 *	The source URI for locating schemas on the internet
	 */
	public final static String	BASE_SCHEMA_HTTPS_URI = "http://gitlab.markhome.server:8088/msscf/2.0.13/xsd/";

	/**
	 *	The source URI for locating schemas
	 */
	public final static String	ROOT_SCHEMA_URI = "/xsd/";

//	Constructors

	public MssCFSaxParser() {
		super();
		cfEngine = null;
	}

	public MssCFSaxParser( MssCFEngine engine ) {
		super();
		cfEngine = engine;
	}

	public MssCFSaxParser( MssCFEngine engine, ICFLibMessageLog log ) {
		super( log );
		cfEngine = engine;
	}

//	Methods

	/**
	 *	Convert an external ToolSet name to an internal ToolSet name.
	 *
	 *	@param	extToolSet	The external ToolSet name.
	 *
	 *	@return	The corresponding internal ToolSet name.
	 */
	public static String getInternalToolSetName( String extToolSet ) {
		String retval;
		if( ( extToolSet == null )
		 || ( extToolSet.length() <= 0 )
		 || extToolSet.equals( "*" )
		 || extToolSet.equals( "Object" )
		 || extToolSet.equals( "object" ) )
		{
			retval = "Object";
		}
		else {
			retval = extToolSet;
		}
		return( retval );
	}

//	ContentHandler Interface

	/**
	 *	Receive notification of the beginning of a document.
	 *	<p>
	 *	@see org.xml.sax.ContentHandler
	 *
	 *	@throws	org.xml.sax.SAXException any SAX exception, possibly
	 *			wrapping another exception
	 */
	public void startDocument()
	throws SAXException
	{
		//	Hang on to the system document name

		Locator locator = getDocumentLocator();
		String docName = locator.getSystemId();
		if( ( docName == null ) || ( docName.length() <= 0 ) ) {
			docName = locator.getPublicId();
		}

		//	Hang on to the document root directory

		if( ( docName != null ) && ( docName.length() > 0 ) ) {
			int lastSeparator = docName.lastIndexOf( File.separatorChar );
			if( lastSeparator > 0 ) {
				setDocumentRootDir( docName.substring( 0, lastSeparator ) );
			}
		}

		/*
		 *	MSS WORKING
		 *
		 *	In theory, documents can be nested or referenced by other
		 *	documents, so I really should add a document stack that
		 *	contains the element stack. 
		 */
	}


	/**
	 * Receive notification of the end of a document.
	 *	<p>
	 *	@see org.xml.sax.ContentHandler
	 *
	 *	@throws	org.xml.sax.SAXException any SAX exception, possibly
	 *			wrapping another exception
	 */
	public void endDocument()
	throws SAXException
	{
		// Dump debug information

		// Reset Document Root Directory
		setDocumentRootDir( null );

		/*
		 *	MSS WORKING
		 *
		 *	In theory, documents can be nested or referenced by other
		 *	documents, so I really should add a document stack that
		 *	contains the element stack. 
		 */
	}

//	Attributes: DocumentRootDir

	/**
	 *	Get the document root directory.
	 *	<p>
	 *	The document root directory is only valid between BEGIN/END
	 *	DOCUMENT tags.
	 *
	 *	@return	The directory containing the specified document.
	 */
	public String getDocumentRootDir() {
		return( documentRootDir );
	}

	/**
	 *	Set the document root directory name.
	 *
	 *	@param	parmDirName - The name of the document root directory.
	 */
	protected void setDocumentRootDir( String parmDirName ) {
		if( parmDirName != null ) {
			documentRootDir = new String( parmDirName );
		}
		else {
			documentRootDir = null;
		}
	}

//	Parsing documents

	/**
	 *	Parse the specified file name
	 *
	 *	@param	uri - The resource reference to be parsed
	 *	@param	docRoot - The name of the document root directory
	 */
	public void parse( String uri, String docRoot ) {
		assert docRoot != null && docRoot.length() > 0 : "docRoot (arg 2) is null or empty";
		setDocumentRootDir( docRoot );
		parse( uri );
	}

	/**
	 *	Parse the specified Stream
	 *
	 *	@param	input - The InputStream for the document to parse.
	 *	@param	docRoot - The name of the document root directory
	 */
	public void parse( InputStream inputStream, String docRoot ) {
		assert docRoot != null && docRoot.length() > 0 : "docRoot (arg 2) is null or empty";
		setDocumentRootDir( docRoot );
		parse( inputStream );
	}
}msscf;
