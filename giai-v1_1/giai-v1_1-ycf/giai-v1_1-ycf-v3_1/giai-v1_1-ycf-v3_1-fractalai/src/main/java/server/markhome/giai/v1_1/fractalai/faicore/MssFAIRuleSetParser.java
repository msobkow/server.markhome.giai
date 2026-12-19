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
import org.xml.sax.Attributes;
import org.xml.sax.ContentHandler;
import org.xml.sax.Locator;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;

import org.msscf.msscf.v2_13.cflib.CFLib.*;
import org.msscf.msscf.v2_13.cflib.CFLib.xml.*;

/**
 *	A RuleSetParser is a JAXP 1.3 Validating XML parser
 *	for documents conforming to the MSS Generator Knowledge Base
 *	RuleSet schema.
 *
 *	@see	http://generator.msobkow.com/xsd/genkb-1.0.6-ruleset.
 */
public class MssCFRuleSetParser extends MssCFSaxParser implements ContentHandler {

	/**
	 *	The namespace URI of the supported schema
	 */
	public final static String	SCHEMA_XMLNS = "https://msobkow.github.io/msscf/2.0.13/cfgenkb-2.13-ruleset";

	/**
	 *	The source for loading the supported schema
	 */
	public final static String	SCHEMA_URI = "https://msobkow.github.io/msscf/2.0.13/xsd/cfgenkb-2.13-ruleset.xsd";
	public final static String	SCHEMA_HTTPS_URI = "https://msobkow.github.io/msscf/2.0.13/xsd/cfgenkb-2.13-ruleset.xsd";
	public final static String	SCHEMA_ROOT_URI = "/xsd/cfgenkb-2.13-ruleset.xsd";

	/**
	 *	The default ToolSet name for parsing rules.
	 */
	private String defaultToolSet = null;

//	Constructors

	/**
	 *	Construct a default XmlCoreParser logging to the
	 *	specified Log4J Logger.
	 *
	 *	@param	jLogger - Log4J Logger
	 *	@param	toolSet	The name of the ToolSet this RuleSet
	 *					should belong to
	 */
	public MssCFRuleSetParser( MssCFEngine engine, ICFLibMessageLog jLogger ) {
		super( engine, jLogger );
		setRootElementHandler( new RootHandler( this ) );
		initParser();
	}

//	Accessors: ToolSet

	/**
	 *	Get the name of the default toolset for this rule set.
	 *
	 *	@return	The name of the default toolset.
	 */
	public String getDefaultToolSet() {
		return( defaultToolSet );
	}

	/**
	 *	Set the name of the defualt toolset.
	 *
	 *	@param	toolSet	The new default toolset value.
	 */
	public void setDefaultToolSet( String toolSet ) {
		defaultToolSet = getInternalToolSetName( toolSet );
	}

//	ContentHandler Interface

	class RootHandler extends CFLibXmlCoreElementHandler {

		/**
		 *	Construct an XML Core Element Handler owned by the
		 *	specified parser.
		 *	<p>
		 *	The logger associated with the parser is used for
		 *	processing messages.
		 *
		 *	@param	coreParser	The parser which owns this instance.
		 */
		public RootHandler( MssCFRuleSetParser coreParser ) {
			super( coreParser );
			addElementHandler( "RuleSet", new RuleSetHandler( coreParser ) );
		}

		/**
		 *	Receive notification of the beginning of an element.
		 *	<p>
		 *	@see org.xml.sax.ContentHandler
		 *
		 *	@param	uri	the Namespace URI, or the empty string if the
		 *				element has no Namespace URI or if Namespace
		 *				processing is not being performed
		 *	@param	localName	the local name (without prefix), or the
		 *						empty string if Namespace processing
		 *						is not being performed
		 *	@param	qName	the qualified name (with prefix), or the
		 *					empty string if qualified names are not available
		 *	@param	attrs	the attributes attached to the element.  If
		 *					there are no attributes, it shall be an empty
		 *					Attributes object.  The value of this object after
		 *					startElement returns is undefined.
		 *
		 *	@throws	org.xml.sax.SAXException any SAX exception, possibly
		 *			wrapping another exception
		 */
		public void startElement(
			String		uri,
			String		localName,
			String		qName,
			Attributes	attrs )
		throws SAXException
		{
		}


		/**
		 *	Receive notification of the end of an element.
		 *	<p>
		 *	@see org.xml.sax.ContentHandler
		 *
		 *	@param	uri	the Namespace URI, or the empty string if the
		 *				element has no Namespace URI or if Namespace
		 *				processing is not being performed
		 *	@param	localName	the local name (without prefix), or the
		 *						empty string if Namespace processing
		 *						is not being performed
		 *	@param	qName	the qualified name (with prefix), or the
		 *					empty string if qualified names are not available
		 *
		 *	@throws	org.xml.sax.SAXException any SAX exception, possibly
		 *			wrapping another exception
		 */
		public void endElement(
			String	uri,
			String	localName,
			String	qName)
		throws SAXException
		{
		}
	}


	class RuleSetHandler extends CFLibXmlCoreElementHandler {

		/**
		 *	Construct an XML Core Element Handler owned by the
		 *	specified parser.
		 *	<p>
		 *	The logger associated with the parser is used for
		 *	processing messages.
		 *
		 *	@param	coreParser	The parser which owns this instance.
		 */
		public RuleSetHandler( MssCFRuleSetParser coreParser ) {
			super( coreParser );
			addElementHandler( "GenRule", new GenRuleHandler( coreParser ) );
			addElementHandler( "GenTrunc", new GenTruncHandler( coreParser ) );
			addElementHandler( "GenFile", new GenFileHandler( coreParser ) );
		}

		/**
		 *	Receive notification of the beginning of an element.
		 *	<p>
		 *	@see org.xml.sax.ContentHandler
		 *
		 *	@param	uri	the Namespace URI, or the empty string if the
		 *				element has no Namespace URI or if Namespace
		 *				processing is not being performed
		 *	@param	localName	the local name (without prefix), or the
		 *						empty string if Namespace processing
		 *						is not being performed
		 *	@param	qName	the qualified name (with prefix), or the
		 *					empty string if qualified names are not available
		 *	@param	attrs	the attributes attached to the element.  If
		 *					there are no attributes, it shall be an empty
		 *					Attributes object.  The value of this object after
		 *					startElement returns is undefined.
		 *
		 *	@throws	org.xml.sax.SAXException any SAX exception, possibly
		 *			wrapping another exception
		 */
		public void startElement(
			String		uri,
			String		localName,
			String		qName,
			Attributes	attrs )
		throws SAXException
		{
			String	attrToolSet = null;
			String	attrName = null;
			String	attrRevision = null;
			String	attrDescr = null;

			String	attrLocalName;
			int		numAttrs;
			int		idxAttr;

			assert qName.equals( "RuleSet" );
			assert getLog() != null : "getLog() returned null";

			numAttrs = attrs.getLength();
			for( idxAttr = 0; idxAttr < numAttrs; idxAttr++ ) {
				attrLocalName = attrs.getLocalName( idxAttr );
				if( attrLocalName.equals( "Descr" ) ) {
					assert attrDescr == null : "Duplicate attribute \"Descr\" detected";
					attrDescr = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "Name" ) ) {
					assert attrName == null : "Duplicate attribute \"Name\" detected";
					attrName = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "Revision" ) ) {
					assert attrRevision == null : "Duplicate attribute \"Revision\" detected";
					attrRevision = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "ToolSet" ) ) {
					assert attrToolSet == null : "Duplicate attribute \"ToolSet\" detected";
					attrToolSet = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "schemaLocation" ) ) {
					// ignored
				}
				else {
					assert false : "Unrecognized attribute \"" + attrLocalName + "\"";
				}
			}

			assert ( attrToolSet != null ) && ( attrToolSet.length() > 0 ) : "Missing attribute \"ToolSet\"";
			assert ( attrName != null ) && ( attrName.length() > 0 ) : "Missing attribute \"Name\"";
			assert ( attrDescr != null ) && ( attrDescr.length() > 0 ) : "Missing attribute \"Descr\"";

			if( ( attrRevision != null ) && ( attrRevision.length() > 0 ) ) {
				getLog().message( "\t\tLoading " + attrToolSet + " RuleSet \"" + attrName
					+ "\", Revision = \"" + attrRevision
					+ "\", Descr=\"" + attrDescr + "\"\n" );
			}
			else {
				getLog().message( "\t\tLoading " + attrToolSet + " RuleSet \"" + attrName
					+ "\", Descr=\"" + attrDescr + "\"\n" );
			}

			String defaultToolSet = ((MssCFRuleSetParser)getParser()).getDefaultToolSet();

			String useToolSet;

			if( attrToolSet == null ) {
				useToolSet = defaultToolSet;
			}
			else {
				useToolSet = getInternalToolSetName( attrToolSet );
			}

			if( ( useToolSet != defaultToolSet )
			 && ( ! useToolSet.equals( defaultToolSet ) ) )
			{
				StringBuffer buff = new StringBuffer( "\t\t\tExpected ToolSet " );
				if( defaultToolSet != null ) {
					buff.append( '\"' );
					buff.append( defaultToolSet );
					buff.append( "\", not " );
				}
				else {
					buff.append( "null, not " );
				}

				if( useToolSet != null ) {
					buff.append( '\"' );
					buff.append( useToolSet );
					buff.append( "\"\n" );
				}
				else {
					buff.append( "null\n" );
				}

				getLog().message( "ERROR: " + buff.toString() );

				setDefaultToolSet( useToolSet );
			}

			/*
			 *	MSS WORKING -- Add code to instantiate and populate mapped object.
			 */
		}


		/**
		 *	Receive notification of the end of an element.
		 *	<p>
		 *	@see org.xml.sax.ContentHandler
		 *
		 *	@param	uri	the Namespace URI, or the empty string if the
		 *				element has no Namespace URI or if Namespace
		 *				processing is not being performed
		 *	@param	localName	the local name (without prefix), or the
		 *						empty string if Namespace processing
		 *						is not being performed
		 *	@param	qName	the qualified name (with prefix), or the
		 *					empty string if qualified names are not available
		 *
		 *	@throws	org.xml.sax.SAXException any SAX exception, possibly
		 *			wrapping another exception
		 */
		public void endElement(
			String	uri,
			String	localName,
			String	qName)
		throws SAXException
		{
		}
	}


	class GenRuleHandler extends CFLibXmlCoreElementHandler {

		/**
		 *	Construct an XML Core Element Handler owned by the
		 *	specified parser.
		 *	<p>
		 *	The logger associated with the parser is used for
		 *	processing messages.
		 *
		 *	@param	coreParser	The parser which owns this instance.
		 */
		public GenRuleHandler( MssCFRuleSetParser coreParser ) {
			super( coreParser );
		}

		/**
		 *	Receive notification of the beginning of an element.
		 *	<p>
		 *	@see org.xml.sax.ContentHandler
		 *
		 *	@param	uri	the Namespace URI, or the empty string if the
		 *				element has no Namespace URI or if Namespace
		 *				processing is not being performed
		 *	@param	localName	the local name (without prefix), or the
		 *						empty string if Namespace processing
		 *						is not being performed
		 *	@param	qName	the qualified name (with prefix), or the
		 *					empty string if qualified names are not available
		 *	@param	attrs	the attributes attached to the element.  If
		 *					there are no attributes, it shall be an empty
		 *					Attributes object.  The value of this object after
		 *					startElement returns is undefined.
		 *
		 *	@throws	org.xml.sax.SAXException any SAX exception, possibly
		 *			wrapping another exception
		 */
		public void startElement(
			String		uri,
			String		localName,
			String		qName,
			Attributes	attrs )
		throws SAXException
		{
			String	attrId = null;
			String	attrName = null;
			String	attrToolSet = null;
			String	attrScopeDef = null;
			String	attrGenDef = null;

			String	attrLocalName;
			int		numAttrs;
			int		idxAttr;

			final String S_ProcName = "startElement";

			assert qName.equals( "GenRule" );
			assert getLog() != null : "getLog() returned null";

			numAttrs = attrs.getLength();
			for( idxAttr = 0; idxAttr < numAttrs; idxAttr++ ) {
				attrLocalName = attrs.getLocalName( idxAttr );
				if( attrLocalName.equals( "Name" ) ) {
					assert attrName == null : "Duplicate attribute \"Name\" detected";
					attrName = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "ScopeDef" ) ) {
					assert attrScopeDef == null : "Duplicate attribute \"ScopeDef\" detected";
					attrScopeDef = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "GenDef" ) ) {
					assert attrGenDef == null : "Duplicate attribute \"GenDef\" detected";
					attrGenDef = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "ToolSet" ) ) {
					assert attrToolSet == null : "Duplicate attribute \"ToolSet\" detected";
					attrToolSet = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "Id" ) ) {
					assert attrId == null : "Duplicate attribute \"Id\" detected";
					attrId = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "schemaLocation" ) ) {
					// ignored
				}
				else {
					assert false : "Unrecognized attribute \"" + attrLocalName + "\"";
				}
			}

			assert ( attrName != null ) && ( attrName.length() > 0 ) : "Missing attribute \"Name\"";
			assert ( attrGenDef != null ) && ( attrGenDef.length() > 0 ) : "Missing attribute \"GenDef\"";

			String defaultToolSet = getDefaultToolSet();
			assert defaultToolSet != null : "defaultToolSet is null!";

			String useToolSet;
			if( attrToolSet == null ) {
				useToolSet = defaultToolSet;
			}
			else {
				useToolSet = getInternalToolSetName( attrToolSet );
			}

			if( useToolSet != null ) {
				if( ( useToolSet != defaultToolSet )
				 && ( ! useToolSet.equals( defaultToolSet ) ) )
				{
					StringBuffer buff = new StringBuffer( "\t\t\t\tExpected ToolSet \"" );
					buff.append( defaultToolSet );
					buff.append( "\", not \"" );
					buff.append( useToolSet );
					buff.append( "\", encountered near " );
					getParser().appendLocatorInformation( buff );
					buff.append( '\n' );
					getLog().message( "ERROR: " +  buff.toString() );
				}
			}
			else if( defaultToolSet != null ) {
				StringBuffer buff = new StringBuffer( "\t\t\t\tExpected ToolSet \"" );
				buff.append( defaultToolSet );
				buff.append( "\", not null, encountered near " );
				getParser().appendLocatorInformation( buff );
				buff.append( '\n' );
				getLog().message( "ERROR: " +  buff.toString() );
			}

			CFLibXmlCoreContext curContext = getParser().getCurContext();
			curContext.putNamedValue( "Id", attrId );
			curContext.putNamedValue( "Name", attrName );
			curContext.putNamedValue( "ToolSet", useToolSet );
			curContext.putNamedValue( "ScopeDef", attrScopeDef );
			curContext.putNamedValue( "GenDef", attrGenDef );

			String xmlFormattedNearLocation = getParser().getFormattedNearLocation();
			curContext.putNamedValue( "XmlFormattedNearLocation", xmlFormattedNearLocation );
		}


		/**
		 *	Receive notification of the end of an element.
		 *	<p>
		 *	@see org.xml.sax.ContentHandler
		 *
		 *	@param	uri	the Namespace URI, or the empty string if the
		 *				element has no Namespace URI or if Namespace
		 *				processing is not being performed
		 *	@param	localName	the local name (without prefix), or the
		 *						empty string if Namespace processing
		 *						is not being performed
		 *	@param	qName	the qualified name (with prefix), or the
		 *					empty string if qualified names are not available
		 *
		 *	@throws	org.xml.sax.SAXException any SAX exception, possibly
		 *			wrapping another exception
		 */
		public void endElement(
			String	uri,
			String	localName,
			String	qName)
		throws SAXException
		{
			CFLibXmlCoreContext curContext = getParser().getCurContext();
//			String attrId = (String)curContext.getNamedValue( "Id" );
			String attrName = (String)curContext.getNamedValue( "Name" );
			String useToolSet = (String)curContext.getNamedValue( "ToolSet" );
			String attrScopeDef = (String)curContext.getNamedValue( "ScopeDef" );
			String attrGenDef = (String)curContext.getNamedValue( "GenDef" );
			String attrText = curContext.getElementText();
			String xmlFormattedNearLocation = (String)curContext.getNamedValue( "XmlFormattedNearLocation" );
			assert xmlFormattedNearLocation != null : "xmlFormattedNearLocation is null";

			String useScopeDef;
			if( ( attrScopeDef == null ) || ( attrScopeDef.length() <= 0 ) ) {
				useScopeDef = null;
			}
			else if( attrScopeDef.equals( "*" ) ) {
				useScopeDef = attrScopeDef;
			}
			else {
				useScopeDef = new String( attrScopeDef );
			}

			String useGenDef;
			if( ( attrGenDef == null ) || ( attrGenDef.length() <= 0 ) ) {
				useGenDef = null;
			}
			else if( attrGenDef.equals( "*" ) ) {
				useGenDef = attrGenDef;
			}
			else {
				useGenDef = new String( attrGenDef );
			}

//			if( true ) {
			if( false ) {
				StringBuffer buff = getParser().appendLocatorInformation( new StringBuffer( "\t\t\t" ) );

				buff.append( " defineRule( DefinedNear=\"" );
				buff.append( xmlFormattedNearLocation );

				buff.append( "\", ToolSet=" );
				if( useToolSet != null ) {
					buff.append( '"' );
					buff.append( useToolSet );
					buff.append( "\", ScopeDef=" );
				}
				else {
					buff.append( "null, ScopeDef=" );
				}

				if( useScopeDef != null ) {
					buff.append( '"' );
					buff.append( useScopeDef );
					buff.append( "\", GenDef=" );
				}
				else {
					buff.append( "null, GenDef=" );
				}

				if( useGenDef != null ) {
					buff.append( '"' );
					buff.append( useGenDef );
					buff.append( "\", Name=" );
				}
				else {
					buff.append( "null, Name=" );
				}

				if( attrName != null ) {
					buff.append( '"' );
					buff.append( attrName );
					buff.append( "\", ExpansionBody=" );
				}
				else {
					buff.append( "null, ExpansionBody=" );
				}

				if( attrText != null ) {
					buff.append( "populated )\n" );
				}
				else {
					buff.append( "null )\n" );
				}

				getLog().message( "DEBUG: " + buff.toString() );
			}

			//MssCFGenRuleObj rule = 
			getEngine().defineRule( xmlFormattedNearLocation,
				useToolSet,
				useScopeDef,
				useGenDef,
				attrName,
				attrText );

			return;
		}
	}

	class GenTruncHandler extends CFLibXmlCoreElementHandler {

		/**
		 *	Construct an XML Core Element Handler owned by the
		 *	specified parser.
		 *	<p>
		 *	The logger associated with the parser is used for
		 *	processing messages.
		 *
		 *	@param	coreParser	The parser which owns this instance.
		 */
		public GenTruncHandler( MssCFRuleSetParser coreParser ) {
			super( coreParser );
		}

		/**
		 *	Receive notification of the beginning of an element.
		 *	<p>
		 *	@see org.xml.sax.ContentHandler
		 *
		 *	@param	uri	the Namespace URI, or the empty string if the
		 *				element has no Namespace URI or if Namespace
		 *				processing is not being performed
		 *	@param	localName	the local name (without prefix), or the
		 *						empty string if Namespace processing
		 *						is not being performed
		 *	@param	qName	the qualified name (with prefix), or the
		 *					empty string if qualified names are not available
		 *	@param	attrs	the attributes attached to the element.  If
		 *					there are no attributes, it shall be an empty
		 *					Attributes object.  The value of this object after
		 *					startElement returns is undefined.
		 *
		 *	@throws	org.xml.sax.SAXException any SAX exception, possibly
		 *			wrapping another exception
		 */
		public void startElement(
			String		uri,
			String		localName,
			String		qName,
			Attributes	attrs )
		throws SAXException
		{
			String	attrId = null;
			String	attrName = null;
			String	attrToolSet = null;
			String	attrScopeDef = null;
			String	attrGenDef = null;
			String	attrTruncateAt = null;

			String	attrLocalName;
			int		numAttrs;
			int		idxAttr;

			assert qName.equals( "GenTrunc" );
			assert getLog() != null : "getLog() returned null";

			numAttrs = attrs.getLength();
			for( idxAttr = 0; idxAttr < numAttrs; idxAttr++ ) {
				attrLocalName = attrs.getLocalName( idxAttr );
				if( attrLocalName.equals( "Name" ) ) {
					assert attrName == null : "Duplicate attribute \"Name\" detected";
					attrName = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "ScopeDef" ) ) {
					assert attrScopeDef == null : "Duplicate attribute \"ScopeDef\" detected";
					attrScopeDef = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "GenDef" ) ) {
					assert attrGenDef == null : "Duplicate attribute \"GenDef\" detected";
					attrGenDef = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "TruncateAt" ) ) {
					assert attrTruncateAt == null : "Duplicate attribute \"TruncateAt\" detected";
					attrTruncateAt = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "ToolSet" ) ) {
					assert attrToolSet == null : "Duplicate attribute \"ToolSet\" detected";
					attrToolSet = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "Id" ) ) {
					assert attrId == null : "Duplicate attribute \"Id\" detected";
					attrId = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "schemaLocation" ) ) {
					// ignored
				}
				else {
					assert false : "Unrecognized attribute \"" + attrLocalName + "\"";
				}
			}

			assert ( attrName != null ) && ( attrName.length() > 0 ) : "Missing attribute \"Name\"";
			assert ( attrGenDef != null ) && ( attrGenDef.length() > 0 ) : "Missing attribute \"GenDef\"";
			assert ( attrTruncateAt != null ) && ( attrTruncateAt.length() > 0 ) : "Missing attribute \"TruncateAt\"";

			String defaultToolSet = getDefaultToolSet();

			String useToolSet;
			if( attrToolSet == null ) {
				useToolSet = defaultToolSet;
			}
			else {
				useToolSet = getInternalToolSetName( attrToolSet );
			}

			int intTruncateAt = Integer.parseInt( attrTruncateAt );

			if( useToolSet != null ) {
				if( ! useToolSet.equals( defaultToolSet ) ) {
					StringBuffer buff = new StringBuffer( "\t\t\t\tExpected ToolSet \"" );
					buff.append( defaultToolSet );
					buff.append( "\", not \"" );
					buff.append( useToolSet );
					buff.append( "\", encountered near " );
					getParser().appendLocatorInformation( buff );
					buff.append( '\n' );
					getLog().message( "ERROR: " +  buff.toString() );
				}
			}
			else if( defaultToolSet != null ) {
				StringBuffer buff = new StringBuffer( "\t\t\t\tExpected ToolSet \"" );
				buff.append( defaultToolSet );
				buff.append( "\", not null, encountered near " );
				getParser().appendLocatorInformation( buff );
				buff.append( '\n' );
				getLog().message( "ERROR: " +  buff.toString() );
			}

			CFLibXmlCoreContext curContext = getParser().getCurContext();
			curContext.putNamedValue( "Id", attrId );
			curContext.putNamedValue( "Name", attrName );
			curContext.putNamedValue( "ToolSet", useToolSet );
			curContext.putNamedValue( "ScopeDef", attrScopeDef );
			curContext.putNamedValue( "GenDef", attrGenDef );
			curContext.putNamedValue( "TruncateAt", attrTruncateAt );

			String xmlFormattedNearLocation = getParser().getFormattedNearLocation();
			curContext.putNamedValue( "XmlFormattedNearLocation", xmlFormattedNearLocation );
		}


		/**
		 *	Receive notification of the end of an element.
		 *	<p>
		 *	@see org.xml.sax.ContentHandler
		 *
		 *	@param	uri	the Namespace URI, or the empty string if the
		 *				element has no Namespace URI or if Namespace
		 *				processing is not being performed
		 *	@param	localName	the local name (without prefix), or the
		 *						empty string if Namespace processing
		 *						is not being performed
		 *	@param	qName	the qualified name (with prefix), or the
		 *					empty string if qualified names are not available
		 *
		 *	@throws	org.xml.sax.SAXException any SAX exception, possibly
		 *			wrapping another exception
		 */
		public void endElement(
			String	uri,
			String	localName,
			String	qName)
		throws SAXException
		{

			CFLibXmlCoreContext curContext = getParser().getCurContext();
//			String attrId = (String)curContext.getNamedValue( "Id" );
			String attrName = (String)curContext.getNamedValue( "Name" );
			String useToolSet = (String)curContext.getNamedValue( "ToolSet" );
			String attrScopeDef = (String)curContext.getNamedValue( "ScopeDef" );
			String attrGenDef = (String)curContext.getNamedValue( "GenDef" );
			String attrTruncateAt = (String)curContext.getNamedValue( "TruncateAt" );
			String attrText = curContext.getElementText();
			String xmlFormattedNearLocation = (String)curContext.getNamedValue( "XmlFormattedNearLocation" );

			String useScopeDef;
			if( ( attrScopeDef == null ) || ( attrScopeDef.length() <= 0 ) ) {
				useScopeDef = null;
			}
			else if( attrScopeDef.equals( "*" ) ) {
				useScopeDef = attrScopeDef;
			}
			else {
				useScopeDef = attrScopeDef;
			}

			String useGenDef;
			if( ( attrGenDef == null ) || ( attrGenDef.length() <= 0 ) ) {
				useGenDef = null;
			}
			else if( attrGenDef.equals( "*" ) ) {
				useGenDef = attrGenDef;
			}
			else {
				useGenDef = attrGenDef;
			}

			int truncateAt = Integer.parseInt( attrTruncateAt );

//			if( true ) {
			if( false ) {
				StringBuffer buff = getParser().appendLocatorInformation( new StringBuffer( "\t\t\t" ) );

				buff.append( " defineTrunc( ToolSet=" );

				if( useToolSet != null ) {
					buff.append( '"' );
					buff.append( useToolSet );
					buff.append( "\", ScopeDef=" );
				}
				else {
					buff.append( "null, ScopeDef=" );
				}

				if( useScopeDef != null ) {
					buff.append( '"' );
					buff.append( useScopeDef );
					buff.append( "\", GenDef=" );
				}
				else {
					buff.append( "null, GenDef=" );
				}

				if( useGenDef != null ) {
					buff.append( '"' );
					buff.append( useGenDef );
					buff.append( "\", Name=" );
				}
				else {
					buff.append( "null, Name=" );
				}

				if( attrName != null ) {
					buff.append( '"' );
					buff.append( attrName );
					buff.append( "\", TruncateAt=" );
				}
				else {
					buff.append( "null, TruncateAt=" );
				}

				buff.append( truncateAt );
				buff.append( ", ExpansionBody=" );

				if( attrText != null ) {
					buff.append( "populated )\n" );
				}
				else {
					buff.append( "null )\n" );
				}

				getLog().message( "DEBUG: " + buff.toString() );
			}

			// MssCFGenTruncObj trunc = 
			getEngine().defineTrunc( xmlFormattedNearLocation,
				useToolSet,
				useScopeDef,
				useGenDef,
				attrName,
				attrText,
				truncateAt );

			return;
		}
	}

	class GenFileHandler extends CFLibXmlCoreElementHandler {

		/**
		 *	Construct an XML Core Element Handler owned by the
		 *	specified parser.
		 *	<p>
		 *	The logger associated with the parser is used for
		 *	processing messages.
		 *
		 *	@param	coreParser	The parser which owns this instance.
		 */
		public GenFileHandler( MssCFRuleSetParser coreParser ) {
			super( coreParser );
		}

		/**
		 *	Receive notification of the beginning of an element.
		 *	<p>
		 *	@see org.xml.sax.ContentHandler
		 *
		 *	@param	uri	the Namespace URI, or the empty string if the
		 *				element has no Namespace URI or if Namespace
		 *				processing is not being performed
		 *	@param	localName	the local name (without prefix), or the
		 *						empty string if Namespace processing
		 *						is not being performed
		 *	@param	qName	the qualified name (with prefix), or the
		 *					empty string if qualified names are not available
		 *	@param	attrs	the attributes attached to the element.  If
		 *					there are no attributes, it shall be an empty
		 *					Attributes object.  The value of this object after
		 *					startElement returns is undefined.
		 *
		 *	@throws	org.xml.sax.SAXException any SAX exception, possibly
		 *			wrapping another exception
		 */
		public void startElement(
			String		uri,
			String		localName,
			String		qName,
			Attributes	attrs )
		throws SAXException
		{
			String	attrId = null;
			String	attrName = null;
			String	attrToolSet = null;
			String	attrScopeDef = null;
			String	attrGenDef = null;
			String	attrSourceBundle = null;
			String	attrGenerateOnce = null;
			String	attrModuleName = null;
			String	attrBasePackageName = null;
			String	attrSubPackageName = null;
			String	attrExpansionClassName = null;
			String	attrExpansionKeyName = null;
			String	attrExpansionFileName = null;
			String	attrLocalName;
			int		numAttrs;
			int		idxAttr;

			assert qName.equals( "GenFile" );
			assert getLog() != null : "getLog() returned null";

			numAttrs = attrs.getLength();
			for( idxAttr = 0; idxAttr < numAttrs; idxAttr++ ) {
				attrLocalName = attrs.getLocalName( idxAttr );
				if( attrLocalName.equals( "Name" ) ) {
					assert attrName == null : "Duplicate attribute \"Name\" detected";
					attrName = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "ScopeDef" ) ) {
					assert attrScopeDef == null : "Duplicate attribute \"ScopeDef\" detected";
					attrScopeDef = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "GenDef" ) ) {
					assert attrGenDef == null : "Duplicate attribute \"GenDef\" detected";
					attrGenDef = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "SourceBundle" ) ) {
					assert attrSourceBundle == null : "Duplicate attribute \"SourceBundle\" detected";
					attrSourceBundle = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "BasePackageName" ) ) {
					assert attrBasePackageName == null : "Duplicate attribute \"BasePackageName\" detected";
					attrBasePackageName = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "GenerateOnce" ) ) {
					assert attrGenerateOnce == null : "Duplicate attribute \"GenerateOnce\" detected";
					attrGenerateOnce = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "ModuleName" ) ) {
					assert attrModuleName == null : "Duplicate attribute \"ModuleName\" detected";
					attrModuleName = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "SubPackageName" ) ) {
					assert attrSubPackageName == null : "Duplicate attribute \"SubPackageName\" detected";
					attrSubPackageName = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "ExpansionClassName" ) ) {
					assert attrExpansionClassName == null : "Duplicate attribute \"ExpansionClassName\" detected";
					attrExpansionClassName = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "ExpansionKeyName" ) ) {
					assert attrExpansionKeyName == null : "Duplicate attribute \"ExpansionKeyName\" detected";
					attrExpansionKeyName = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "ExpansionFileName" ) ) {
					assert attrExpansionFileName == null : "Duplicate attribute \"ExpansionFileName\" detected";
					attrExpansionFileName = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "ToolSet" ) ) {
					assert attrToolSet == null : "Duplicate attribute \"ToolSet\" detected";
					attrToolSet = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "Id" ) ) {
					assert attrId == null : "Duplicate attribute \"Id\" detected";
					attrId = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "schemaLocation" ) ) {
					// ignored
				}
				else {
					assert false : "Unrecognized attribute \"" + attrLocalName + "\"";
				}
			}

			assert ( attrName != null ) && ( attrName.length() > 0 ) : "Missing attribute \"Name\"";
			assert ( attrGenDef != null ) && ( attrGenDef.length() > 0 ) : "Missing attribute \"GenDef\"";

			String useToolSet;
			if( attrToolSet != null ) {
				if( attrToolSet.equals("*") || attrToolSet.equals( "object" ) ) {
					useToolSet = "Object";
				}
				else {
					useToolSet = attrToolSet;
				}
			}
			else {
				useToolSet = getDefaultToolSet();
			}

			if( useToolSet != null ) {
				String defaultToolSet = getDefaultToolSet();
				if( ! useToolSet.equals( defaultToolSet ) ) {
					StringBuffer buff = new StringBuffer( "\t\t\t\tExpected ToolSet \"" );
					buff.append( defaultToolSet );
					buff.append( "\", not \"" );
					buff.append( useToolSet );
					buff.append( "\", encountered near " );
					getParser().appendLocatorInformation( buff );
					buff.append( '\n' );
					getLog().message( "ERROR: " +  buff.toString() );
				}
			}

			String defaultToolSet = getDefaultToolSet();
			if( useToolSet != null ) {
				if( ! useToolSet.equals( defaultToolSet ) ) {
					StringBuffer buff = new StringBuffer( "\t\t\t\tExpected ToolSet \"" );
					buff.append( defaultToolSet );
					buff.append( "\", not \"" );
					buff.append( useToolSet );
					buff.append( "\", encountered near " );
					getParser().appendLocatorInformation( buff );
					buff.append( '\n' );
					getLog().message( "ERROR: " +  buff.toString() );
				}
			}
			else if( defaultToolSet != null ) {
				StringBuffer buff = new StringBuffer( "\t\t\t\tExpected ToolSet \"" );
				buff.append( defaultToolSet );
				buff.append( "\", not null, encountered near " );
				getParser().appendLocatorInformation( buff );
				buff.append( '\n' );
				getLog().message( "ERROR: " +  buff.toString() );
			}

			CFLibXmlCoreContext curContext = getParser().getCurContext();
			curContext.putNamedValue( "Id", attrId );
			curContext.putNamedValue( "Name", attrName );
			curContext.putNamedValue( "ToolSet", attrToolSet );
			curContext.putNamedValue( "ScopeDef", attrScopeDef );
			curContext.putNamedValue( "GenDef", attrGenDef );
			curContext.putNamedValue( "SourceBundle", attrSourceBundle );
			curContext.putNamedValue( "GenerateOnce", attrGenerateOnce );
			curContext.putNamedValue( "ModuleName", attrModuleName );
			curContext.putNamedValue( "BasePackageName", attrBasePackageName );
			curContext.putNamedValue( "SubPackageName", attrSubPackageName );
			curContext.putNamedValue( "ExpansionClassName", attrExpansionClassName );
			curContext.putNamedValue( "ExpansionKeyName", attrExpansionKeyName );
			curContext.putNamedValue( "ExpansionFileName", attrExpansionFileName );

			String xmlFormattedNearLocation = getParser().getFormattedNearLocation();
			curContext.putNamedValue( "XmlFormattedNearLocation", xmlFormattedNearLocation );
		}


		/**
		 *	Receive notification of the end of an element.
		 *	<p>
		 *	@see org.xml.sax.ContentHandler
		 *
		 *	@param	uri	the Namespace URI, or the empty string if the
		 *				element has no Namespace URI or if Namespace
		 *				processing is not being performed
		 *	@param	localName	the local name (without prefix), or the
		 *						empty string if Namespace processing
		 *						is not being performed
		 *	@param	qName	the qualified name (with prefix), or the
		 *					empty string if qualified names are not available
		 *
		 *	@throws	org.xml.sax.SAXException any SAX exception, possibly
		 *			wrapping another exception
		 */
		public void endElement(
			String	uri,
			String	localName,
			String	qName)
		throws SAXException
		{
			CFLibXmlCoreContext curContext = getParser().getCurContext();
//			String attrId = (String)curContext.getNamedValue( "Id" );
			String attrName = (String)curContext.getNamedValue( "Name" );
			String attrToolSet = (String)curContext.getNamedValue( "ToolSet" );
			String attrScopeDef = (String)curContext.getNamedValue( "ScopeDef" );
			String attrGenDef = (String)curContext.getNamedValue( "GenDef" );
			String attrSourceBundle = (String)curContext.getNamedValue( "SourceBundle" );
			String attrGenerateOnce = (String)curContext.getNamedValue( "GenerateOnce"  );
			String attrModuleName = (String)curContext.getNamedValue( "ModuleName"  );
			String attrBasePackageName = (String)curContext.getNamedValue( "BasePackageName"  );
			String attrSubPackageName = (String)curContext.getNamedValue( "SubPackageName"  );
			String attrExpansionClassName = (String)curContext.getNamedValue( "ExpansionClassName"  );
			String attrExpansionKeyName = (String)curContext.getNamedValue( "ExpansionKeyName"  );
			String attrExpansionFileName = (String)curContext.getNamedValue( "ExpansionFileName"  );
			String attrText = curContext.getElementText();
			String xmlFormattedNearLocation = (String)curContext.getNamedValue( "XmlFormattedNearLocation" );

			String useToolSet;
			if( attrToolSet != null ) {
				if( attrToolSet.equals("*") || attrToolSet.equals( "object" ) ) {
					useToolSet = "Object";
				}
				else {
					useToolSet = attrToolSet;
				}
			}
			else {
				useToolSet = getDefaultToolSet();
			}

			String useScopeDef;
			if( ( attrScopeDef == null ) || ( attrScopeDef.length() <= 0 ) ) {
				useScopeDef = null;
			}
			else if( attrScopeDef.equals( "*" ) 
					|| attrScopeDef.equals( "Object" )
					|| attrScopeDef.equals( "object" ) ) {
				useScopeDef = attrScopeDef;
			}
			else {
				useScopeDef = attrScopeDef;
			}

			String useGenDef;
			if( ( attrGenDef == null ) || ( attrGenDef.length() <= 0 ) ) {
				useGenDef = null;
			}
			else if( attrGenDef.equals( "*" ) ) {
				useGenDef = attrGenDef;
			}
			else {
				useGenDef = attrGenDef;
			}

//			if( true ) {
			if( false ) {
				StringBuffer buff = getParser().appendLocatorInformation( new StringBuffer( "\t\t\t" ) );

				buff.append( " defineFile( ToolSet=" );

				if( useToolSet != null ) {
					buff.append( '"' );
					buff.append( useToolSet );
					buff.append( "\", ScopeDef=" );
				}
				else {
					buff.append( "null, ScopeDef=" );
				}

				if( useScopeDef != null ) {
					buff.append( '"' );
					buff.append( useScopeDef );
					buff.append( "\", GenDef=" );
				}
				else {
					buff.append( "null, GenDef=" );
				}

				if( useGenDef != null ) {
					buff.append( '"' );
					buff.append( useGenDef );
					buff.append( "\", Name=" );
				}
				else {
					buff.append( "null, Name=" );
				}

				if( attrName != null ) {
					buff.append( '"' );
					buff.append( attrName );
					buff.append( "\", SourceBundle=" );
				}
				else {
					buff.append( "null, SourceBundle=" );
				}

				if( attrSourceBundle != null ) {
					buff.append( '"' );
					buff.append( attrSourceBundle );
					buff.append( "\", GenerateOnce=" );
				}
				else {
					buff.append( "null, GenerateOnce=" );
				}

				if( attrGenerateOnce != null ) {
					buff.append( '"' );
					buff.append( attrGenerateOnce );
					buff.append( "\", ModuleName=" );
				}
				else {
					buff.append( "null, ModuleName=" );
				}

				if( attrModuleName != null ) {
					buff.append( '"' );
					buff.append( attrModuleName );
					buff.append( "\", BasePackageName=" );
				}
				else {
					buff.append( "null, BasePackageName=" );
				}

				if( attrBasePackageName != null ) {
					buff.append( '"' );
					buff.append( attrBasePackageName );
					buff.append( "\", SubPackageName=" );
				}
				else {
					buff.append( "null, SubPackageName=" );
				}

				if( attrSubPackageName != null ) {
					buff.append( '"' );
					buff.append( attrSubPackageName );
					buff.append( "\", ExpansionClassName=" );
				}
				else {
					buff.append( "null, ExpansionClassName=" );
				}

				if( attrExpansionClassName != null ) {
					buff.append( '"' );
					buff.append( attrExpansionClassName );
					buff.append( "\", ExpansionKeyName=" );
				}
				else {
					buff.append( "null, ExpansionKeyName=" );
				}

				if( attrExpansionKeyName != null ) {
					buff.append( '"' );
					buff.append( attrExpansionKeyName );
					buff.append( "\", ExpansionFileName=" );
				}
				else {
					buff.append( "null, ExpansionFileName=" );
				}

				if( attrExpansionFileName != null ) {
					buff.append( '"' );
					buff.append( attrExpansionFileName );
					buff.append( "\", ExpansionBody=" );
				}
				else {
					buff.append( "null, ExpansionBody=" );
				}

				if( attrText != null ) {
					buff.append( '"' );
					buff.append( attrText );
					buff.append( "\" )\n" );
				}
				else {
					buff.append( "null )\n" );
				}

				getLog().message( "DEBUG: " + buff.toString() );
			}

			//MssCFGenFileObj genFile =
			getEngine().defineFile( xmlFormattedNearLocation,
				useToolSet,
				useScopeDef,
				useGenDef,
				attrName,
				attrText,
				attrGenerateOnce,
				attrSourceBundle,
				attrModuleName,
				attrBasePackageName,
				attrSubPackageName,
				attrExpansionClassName,
				attrExpansionKeyName,
				attrExpansionFileName );

			return;
		}
	}

	protected void parse( String uri ) {
		assert ( uri != null ) && ( uri.length() > 0 ) : "uri (parm 1) is null or empty";
		assert saxParser != null : "Parser must be initialized first";
		assert getLog() != null : "getLog() returned null";

        try {
    		saxParser.reset();
    		saxParser.parse( uri, this );
        }
        catch (SAXParseException e) {
            // ignore
        }
        catch (SAXException e) {
        	Exception nested;
    		nested = e.getException();
    		if( nested == null ) {
    			nested = e;
    		}
    		if( getLog() != null ) {
    			getLog().message( "CFLibXmlCoreSaxParser.parse() Ignored exception " + getFormattedNearLocation() + nested.getClass().getSimpleName() + " " + nested.getMessage() + "\n" );
    		}
    		else {
    			System.err.append( "ERROR: CFLibXmlCoreSaxParser.parse() Ignored exception " + getFormattedNearLocation() + nested.getClass().getSimpleName() + " " + nested.getMessage() + "\n" );
    		}
    		CFLib.beep();
        }
		catch( FileNotFoundException e ) {
			if( getLog() != null ) {
				getLog().message( "CFLibXmlCoreSaxParser.parse() Could not find file \"" + uri + "\"\n" );
			}
			else {
				System.err.append( "ERROR: CFLibXmlCoreSaxParser.parse() Could not find file \"" + uri + "\"\n" );
			}
    		CFLib.beep();
		}
		catch (Exception e) {
			if( getLog() != null ) {
				getLog().message( "CFLibXmlCoreSaxParser.parser() Ignored exception " + getFormattedNearLocation() + e.getClass().getSimpleName() + " " + e.getMessage() + "\n" );
			}
			else {
				System.err.append( "ERROR: CFLibXmlCoreSaxParser.parser() Ignored exception " + getFormattedNearLocation() + e.getClass().getSimpleName() + " " + e.getMessage() + "\n" );
			}
    		CFLib.beep();
		}
	}

	protected void parse( InputStream inputStream ) {
		assert inputStream != null : "inputStream (arg 1) is null";
		assert saxParser != null : "Parser must be initialized first";
		assert getLog() != null : "getLog() returned null";

        try {
    		saxParser.reset();
    		saxParser.parse( inputStream, this );
        }
        catch (SAXParseException e) {
        	Exception nested;
    		nested = e.getException();
    		if( nested == null ) {
    			nested = e;
    		}
    		if( getLog() != null ) {
    			getLog().message( "CFLibXmlCoreSaxParser.parse() Ignored SAXParseException exception " + nested.getClass().getSimpleName() + " " + nested.getMessage() + "\n" );
    		}
    		else {
    			System.err.append( "ERROR: CFLibXmlCoreSaxParser.parse() Ignored SAXParseException exception " + nested.getClass().getSimpleName() + " " + nested.getMessage() + "\n" );
    		}
    		CFLib.beep();
        }
        catch (SAXException e) {
        	Exception nested;
    		nested = e.getException();
    		if( nested == null ) {
    			nested = e;
    		}
    		if( getLog() != null ) {
    			getLog().message( "CFLibXmlCoreSaxParser.parse() Ignored exception " + getFormattedNearLocation() + nested.getClass().getSimpleName() + " " + nested.getMessage() + "\n" );
    		}
    		else {
    			System.err.append( "ERROR: CFLibXmlCoreSaxParser.parse() Ignored exception " + getFormattedNearLocation() + nested.getClass().getSimpleName() + " " + nested.getMessage() + "\n" );
    		}
    		CFLib.beep();
        }
		catch (Exception e) {
			if( getLog() != null ) {
				getLog().message( "CFLibXmlCoreSaxParser.parser() Ignored exception " + getFormattedNearLocation() + e.getClass().getSimpleName() + " " + e.getMessage() + "\n" );
			}
			else {
				System.err.append( "ERROR: CFLibXmlCoreSaxParser.parser() Ignored exception " + getFormattedNearLocation() + e.getClass().getSimpleName() + " " + e.getMessage() + "\n" );
			}
    		CFLib.beep();
		}
	}

}msscf;
