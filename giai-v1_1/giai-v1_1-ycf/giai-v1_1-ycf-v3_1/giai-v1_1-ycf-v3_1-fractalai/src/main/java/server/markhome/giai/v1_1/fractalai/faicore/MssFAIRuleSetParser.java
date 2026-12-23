/*
 *	server.markhome.giai.v1_1.ycf.v3_1.faikb.faikb - Guided Intelligence Architecture Implementation v1.1 Yorkton Code Fractal 3.1 Custom Fractal Artificial Intelligence Services
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mail:mark.sobkow@gmail.com)
 *
 *	These files are part of the Guided Intelligence Architecture Implementation Project GiAI 1.1 Yorkton Code Fractal 3.1 tool used to produce
 *	the data storage repositories that GiAI uses to track and manage world-state information.  The tool produces Java JDK 25 compatible source code
 *	with attention to the restrictions imposed by TeaVM to also produce support for JavaScript based clients. Otherwise, this is a refactoring of the 2.13 code base.
 *	When this version runs successfully and is ready to take over, the old 2.13 code base will be decommissioned.
 *
 *	The initial refactoring and rework of the old CFCore code sees it becoming the fractalai module, with all of the member classes predictably using "FAI" in their
 *	names to distinguish themselves from other code modules when in use by programmers and system implementations base on the new services available.  Only the essence
 *	of CFCore will remain in the logic of how Contexts are constructed in nested call stacks of ScopeDef references and relies on the combination of the name, the table
 *	interface of the current GenDef, and the table interface of the scoping ScopeDef to search for matching invocation candidates during processing of the system.  This
 *	core code will see a bit of modification with the use of an "expects" feature for the GenItem implementations that specify what kind of GenRule is expected by the item
 *	and how to process that particular type of GenItem when encountered.  This in turn will be used to implement a revisioning of the "switch" operative that filters the
 *	candidates found by the possible supported expects clauses, complaining if none of the expects clauses matches the data, and using the expects handler for that
 *	category of information to process the expansion of the switch operative. As the expansion is itself a compiled GelItem or GelItemSequence, it can implement whatever
 *	logic you like. I'm thinking of a highly specialized type of switch statement in the future GEL syntax:
 *
 *		switch Verb case ValueOrNameOfVerbToEvaluate minconfidence m maxcondidence x VerbToFire [case ...] [default VerbToFire]
 *
 *	Similarly, the other common GEL expansion constructs will be enhanced with confidence evaluation:
 *
 *		reference minconfidence m maxconfidence x EvalReferenceVerb nonoverlapping-minconfidence m2 nonoverlapping-maxconfidence x2 EvalReferenceVerb2 [default EvalReferenceVerbDefault]
 *
 *	Generally embedded confidence specifications on individual rules will evaluate the confidence of the current GenDef as specified by the confidence evaluation
 *	specifications for the GenDef in the system. If there is a confidence calculation specified for the rule itself, that value is considered when deciding which
 *	case(s) to fire, and if not, the default confidence calculations for the GenDef's Oid are evaluated to decide which case(s) to fire. Note that at least one of
 *	minconfidence and maxconfidence must be specified in all cases, that minconfidence must be less than or equal to maxconfidence, and that the system groups the
 *	confidence cases by minconfidence, sub-sorted by maxconfidence, and evaluates any qualified expansion firings in that sequence of operation. There is no longer
 *	going to be a presumption of only firing one expansion in response to a rule being triggered.  Personally, I think this is the most powerful Guided Intelligence
 *	Architecture Implementation feature to ever be added since the concept of CFCore was initially proven viable, and, once suitably tuned, highly performant.
 *
 *		minconfidence m maxconfidence x VerbToFire nonoverlapping-minconfidence m2 nonoverlapping-maxconfidence x2 VerbToFire2 [default VerbToFireDefault]
 *
 *	GiAI 1.1 Yorkton Code Fractal 3.1 Custom Fractal Artificial Intelligence Services is an "ethical" project because all of the source code requires that users, developers,
 *	integrators, or distributors of any kind that rely on this code base are required to comply with International Human Rights Treaties as signed on to by Canada and interpreted by our Supreme
 *	Court of Canada, usually through Canadian Charter of Rights cases.  The Canadian Charter of Rights isn't a perfect document, but in combination with our Treaty Agreements and Supreme Court
 *	interpretations, it provides solid guarantees of mutual respect, a healthy environment, the opportunities for personal growth and gain, the right to own property, the right to make
 *	political and religious choices as you see fit, and to expect to be treated with a modicum of courtesy in public.  These rights don't just apply to Canadian Citizens, but to anybody
 *	who is in Canada that is a Human Being regardless of race, creed, sex, or sexual orientation.  The sole exception I impose to the usual Supreme Court of Canada rulings is that the
 *	GiAI Ethical licenses DO NOT recognize the use of the "Notwithstanding Clause" of the Canadian Constitution to override the HUMAN RIGHTS guaranteed by the Canadian Charter of Rights.
 *	Human Rights are endemic to being a human being and may NOT be overridden nor taken away at the stroke of a pen by any level of government in Canada or elsewhere.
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
 *	SPDX-License-Identifier: LicenseRef-GiAI-1.1-Ethical-Library-General-Public-License
 */

package server.markhome.giai.v1_1.ycf.v3_1.faikb.faikb;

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

import server.markhome.giai.v1_1.ycf.v2_13.cflib.cflib.*;
import server.markhome.giai.v1_1.ycf.v2_13.cflib.cflib.xml.*;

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
