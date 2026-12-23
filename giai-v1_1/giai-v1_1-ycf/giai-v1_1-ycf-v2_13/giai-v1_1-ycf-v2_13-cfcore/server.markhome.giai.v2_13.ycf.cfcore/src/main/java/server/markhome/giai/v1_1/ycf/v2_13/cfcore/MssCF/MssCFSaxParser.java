/*
 *	server.markhome.giai.v1_1.ycf.v2_13.cfcore - Guided Intelligence Architecture Implementation v1.1 Yorkton Code Fractal 2.13 Code Fractal Core
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mail:mark.sobkow@gmail.com)
 *
 *	LICENSE INFORMATION
 *
 *	The GiAI 1.1 Yorkton Code Fractal 2.13 Code Fractal Core source code components are Licensed under the GiAI Ethical General Public License, Version 1.1 or later,
 *	or under a GiAI Ethical Commercial License, Version 1.1 or later (see samples for details about what capabilties each Commercial License grants.) To purchase GiAI 1.1 Ethical Commercial
 *	Licenses, contact Mark Stephen Sobkow at mail:mark.sobkow@gmail.com and negotiate terms to cover your legal requirements for your product and tool development plans, arrange payment
 *	using Canadian legal currency transfer facilities, and receive your customized Commercial License granting permission to extend, enhance, and possibly modify the licensed code.  The
 *	specific terms of the Commercial License grants are negotiated on a per-client basis.
 *
 *	GiAI 1.1 Yorkton Code Fractal 2.13 Code Fractal Core is an "ethical" projects because all of the source code requires that users, developers, integrators, or distributors of any kind that
 *	rely on this code base are required to comply with International Human Rights Treaties as signed on to by Canada and interpreted by our Supreme Court of Canada, usually through Canadian
 *	Charter of Rights cases.  The Canadian Charter of Rights isn't a perfect document, but in combination with our Treaty Agreements and Supreme Court interpretations, it provides solid guarantees
 *	of mutual respect, a healthy environment, the opportunities for personal growth and gain, the right to own property, the right to make political and religious choices as you see fit, and to
 *	expect to be treated with a modicum of courtesy in public.  These rights don't just apply to Canadian Citizens, but to anybody who is in Canada that is a Human Being regardless of race,
 *	creed, sex, or sexual orientation.  The sole exception I impose to the usual Supreme Court of Canada rulings is that the GiAI Ethical licenses DO NOT recognize the use of the "Notwithstanding
 *	Clause" of the Canadian Constitution to override the HUMAN RIGHTS guaranteed by the Canadian Charter of Rights. Human Rights are endemic to being a human being and may NOT be overridden nor
 *	taken away at the stroke of a pen by any level of government in Canada or elsewhere.
 *
 *	No exceptions.
 *
 *	Our Human Rights are a key aspect of what it means to be Canadian.
 *
 *	Because the key technologies of GiAI are licensed under Ethical GPL and Ethical LGPL terms, only civilized nations that respect human rights as described by the Canadian
 *	Charter of Rights and interpreted by the Canadian Supreme Court are allowed access to the GiAI technology. If your nation is guilty of war crimes, genocide, invading other
 *	nations, assaulting other nations physically, psychologically, or financially, or any other similar violation of the fundamental human right to life and the pursuit of a
 *	happy, secure, safe environment to enjoy it in, you are denied access until such time as you can demonstrate consistently civilized behaviour and that the systemic Human
 *	Rights Issues with your Nation, State, Territory, Province, District, or Region have been addressed and will not recur. Until such time as the issues have been addressed,
 *	no business, organization, group, department, government, agency, or other legal entity within the boundaries of the affected legal domain has the authority to leverage
 *	or even possess GiAI technology.
 *
 *
 *	COMMERCIAL LICENSE OPTIONS
 *
 *	In the event that you purchase an Ethical Commercial Development License, your License will be terminated if your organization distributes the application source
 *	code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or if you violate International
 *	or Canadian Legal Restrictions on Software Development and Deployment, or if your nation, state, province, or territory violates human rights as described above. An
 *	Ethical Development License grants the right to leverage the GiAI technology on internal projects, usually with internal modifications and changes made to suit the
 *	business environment of the client, but not to deploy or expose the software so implemented for use by external agents of any capacity to the organization. Only
 *	direct employees of the organization may even use the resulting software.
 *
 *	In the event that you purchase an Ethical Commercial Deployment License, you are granted the rights of an Ethical Commercial Development License, and additionally granted
 *	the right to distribute unmodified GiAI code that your application needs so that the general public can access and use your application and code base, including any
 *	organizational or business partners that you may have.
 *
 *	In the event that you purchase an Ethical Commercial Distribution License, you are granted the rights of an Ethical Commercial Deployment License, and additionally
 *	granted the right to distribute GiAI code that has been customized and modified for your application needs so that the general public can access and use your application
 *	and code base.
 *
 *	In the event that you purchase an Ethical Transferrable Commercial License, you are granted the rights of an Ethical Commercial Distribution License, and additionally
 *	granted the rights to transfer your to transfer your Ethical Commercial Distribution License and Code Based to another entity of the same or smaller scope and scale of
 *	service provisioning, divesting yourself of the asset (presumably at a profit to the organization.) If the transferee serves a larger community or is a larger organization,
 *	the terms of the license have to be renegotiated and adjusted accordingly.
 *
 *	Any one of these Licenses comprises your organization's "License". You may not use these files nor derive variations of them except in compliance with the License or
 *	Commercial License applicable to the source code files in question.
 *
 *	The GiAI Ethical Library General Public License, Version 1.1, the GiAI Ethical General Public License, Version 1.1, and the Samples of the GiAI Commercial License permission
 *	grants, Version 1.1 are available at the following URL.  You should also have received samples of the various GiAI licenses with this module of application code or
 *	driver data as applicable to the module and/or sub-elements of the module.
 *
 *		https://msobkow.github.io/mark-stephen-sobkows-licenses/
 *
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GiAI-1.1-Ethical-General-Public-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GiAI-1.1-Ethical-Library-General-Public-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Ethical-Commercial-Development-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Ethical-Commercial-Deployment-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Ethical-Commercial-Distribution-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Transferrable-Ethical-Commercial-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GNU-GPL-3.0-With-Classpath-Exception-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GNU-LGPL-3.0-With-Classpath-Exception-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/APACHE-2.0-License.txt
 *
 *	You may obtain copies of the General Public License and Library General Public License at the following URL if copies have not been included with this source code module:
 *
 *	    http://gnu.org/
 *
 *	You may obtain copies of the Apache License URL if copies have not been included with this source code module:
 *
 *	    http://apache.org/
 *
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen Sobkow for a commercial license
 *	at mail:mark.sobkow@gmail.com.
 *
 *	SPDX-License-Identifier: LicenseRef-GiAI-1.1-Ethical-General-Public-License
 */

package server.markhome.giai.v1_1.ycf.v2_13.cfcore;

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

import server.markhome.giai.v1_1.ycf.v2_13.cflib.cflib.*;
import server.markhome.giai.v1_1.ycf.v2_13.cflib.cflib.xml.*;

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
}
