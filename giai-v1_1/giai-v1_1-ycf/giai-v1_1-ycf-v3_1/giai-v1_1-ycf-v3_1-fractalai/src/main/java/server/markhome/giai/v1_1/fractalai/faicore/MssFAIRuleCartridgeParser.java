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

import server.markhome.giai.v1_1.ycf.v2_13.cflib.cflib.*;
import server.markhome.giai.v1_1.ycf.v2_13.cflib.cflib.xml.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfcore.cfgenkbobj.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfcore.msscf.msscfrulesetparser.roothandler;

import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.Logger;
import org.xml.sax.Attributes;
import org.xml.sax.ContentHandler;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;

/**
 *	A RuleCartridgeParser is a JAXP 1.3 Validating XML parser
 *	for documents conforming to the MSS Generator Knowledge Base
 *	Rule Cartridge schema.
 *
 *	@see	http://generator.msobkow.com/xsd/genkb-1.0.6-cartridge.
 */
public class MssCFRuleCartridgeParser extends MssCFSaxParser implements ContentHandler {

	/**
	 *	The namespace URI of the supported schema
	 */
	public final static String	SCHEMA_XMLNS = "https://msobkow.github.io/msscf/2.0.13/xsd/cfgenkb-2.13-cartridge";

	/**
	 *	The source for loading the supported schema
	 */
	public final static String	SCHEMA_URI = "https://msobkow.github.io/msscf/2.0.13/xsd/cfgenkb-2.13-cartridge.xsd";
	public final static String	SCHEMA_HTTPS_URI = "https://msobkow.github.io/msscf/2.0.13/xsd/cfgenkb-2.13-cartridge.xsd";
	public final static String	SCHEMA_ROOT_URI = "/xsd/cfgenkb-2.13-cartridge.xsd";

	/**
	 *	The directories containing XML Rule Cartridges
	 */
	protected static ArrayList cartridgePath = new ArrayList();

	/**
	 *	The RuleCartridge names that were loaded.
	 */
	private static Map ruleCartridgeNames = new HashMap();

	/**
	 *	The ToolSet names in the order they were defined by the cartridges
	 *	loaded by a JVM.
	 */
	private static Vector toolSetNames = new Vector();

	/**
	 *	The ToolSetParser is reused.
	 */
	private MssCFToolSetParser toolSetParser = null;

	/**
	 *	The parent parser performing a UseCartridge
	 */
	private MssCFRuleCartridgeParser parentParser = null;

//	Constructors

	public MssCFRuleCartridgeParser( MssCFEngine engine, ICFLibMessageLog log ) {
		super( engine, log );
		// Deprecated by Log4J 2 debugLogger.setLevel( Level.INFO );
		setRootElementHandler( new RootHandler( this ) );
		parentParser = null;
		initParser();
		parentParser = null;
		toolSetParser = new MssCFToolSetParser( getEngine(), getLog() );
	}

	/**
	 *	Construct a sub-parser for handling UseCartridge directives.
	 *
	 *	@param	parser	The invoking RuleCartridge parser.
	 */
	public MssCFRuleCartridgeParser( MssCFRuleCartridgeParser parser ) {
		super( parser.getEngine(), parser.getLog() );
		// Deprecated by Log4J 2 debugLogger.setLevel( Level.INFO );
		setRootElementHandler( new RootHandler( this ) );
		parentParser = parser;
		initParser();

		toolSetParser = new MssCFToolSetParser( getEngine(), getLog() );
	}

//	JVM Config: CartridgePath

	/**
	 *	Add an XML rule cartridge directory the cartridge path.
	 */
	@SuppressWarnings("unchecked")
	public static void addCartridgePath( String dirname ) {
		assert ( ( dirname != null ) && ( dirname.length() > 0 ) ) : "dirname (arg 1) is null or empty";
		Iterator iter = cartridgePath.iterator();
		while( iter.hasNext() ) {
			String match = (String)iter.next();
			if( dirname.equals( match ) ) {
				return;
			}
		}
		cartridgePath.add( new String( dirname ) );
	}

	/**
	 *	Get an iteration of the cartridge path directories.
	 *
	 *	@return Iteration of Strings.
	 */
	public static Iterator getCartridgePathIterator() {
		Iterator iter = cartridgePath.iterator();
		return( iter );
	}

//	Runtime: Load a RuleCartridge

	/**
	 *	Load a RuleCartridge.
	 *
	 *	@param	cartridgeName	The name of the cartridge to be loaded
	 */
	public void loadRuleCartridge( String cartridgeName ) {

//		Get the cartridge path to be searched

		String ruleCartridgeFileName = null;
		String ruleCartridgeRootDir = null;
		InputStream ruleCartridgeManifestXml = null;

		Iterator iterPath = getCartridgePathIterator();
		while( ( ruleCartridgeManifestXml == null ) && iterPath.hasNext() ) {

			String cartridgeDir = (String)iterPath.next();
			int cartridgeDirLen = cartridgeDir.length();
			assert cartridgeDirLen > 0 : "CartridgeDir entry is empty";
			char cartridgeDirTail = cartridgeDir.charAt( cartridgeDirLen - 1 );
			if( ( cartridgeDirTail == '/' ) || ( cartridgeDirTail ==  '\\' ) ) {
				ruleCartridgeRootDir = new String( cartridgeDir + cartridgeName + File.separator );
			}
			else {
				ruleCartridgeRootDir = new String( cartridgeDir + File.separator + cartridgeName + File.separator );
			}

			ruleCartridgeFileName = ruleCartridgeRootDir + "rulecartridge.xml";
			if( ruleCartridgeRootDir.startsWith( "jar:" ) ) {
				try {
					URL url = new URL( ruleCartridgeFileName );
					if( url != null ) {
						ruleCartridgeManifestXml = url.openStream();
						if( ruleCartridgeManifestXml == null ) {
							ruleCartridgeFileName = null;
							ruleCartridgeRootDir = null;
						}
					}
				}
				catch( MalformedURLException e ) {
					ruleCartridgeManifestXml = null;
					ruleCartridgeFileName = null;
					ruleCartridgeRootDir = null;
				}
				catch( IOException e ) {
					ruleCartridgeManifestXml = null;
					ruleCartridgeFileName = null;
					ruleCartridgeRootDir = null;
				}

			}
			else {
				try {
					ruleCartridgeManifestXml = new FileInputStream( ruleCartridgeFileName );
				}
				catch( FileNotFoundException e ) {
					ruleCartridgeManifestXml = null;
					ruleCartridgeFileName = null;
					ruleCartridgeRootDir = null;
				}
			}
		}

//		If we didn't find it yet, try a resource search

		if( ruleCartridgeManifestXml == null ) {
			String resName = "/cartridge-1.11/" + cartridgeName + "/rulecartridge.xml";
			URL url = cfEngine.getClass().getResource( resName );
			if( url != null ) {
				String urlString = url.toString();
				int lastSlash = urlString.lastIndexOf( '/' );
				ruleCartridgeRootDir = urlString.substring( 0, lastSlash );
				ruleCartridgeManifestXml = cfEngine.getClass().getResourceAsStream( urlString );
			}
			else {
				resName = "cartridge-1.11/" + cartridgeName + "/rulecartridge.xml";
				url = cfEngine.getClass().getResource( resName );
				if( url != null ) {
					String urlString = url.toString();
					int lastSlash = urlString.lastIndexOf( '/' );
					ruleCartridgeRootDir = urlString.substring( 0, lastSlash );
					ruleCartridgeManifestXml = cfEngine.getClass().getResourceAsStream( urlString );
				}
			}
		}

//		Did we find the cartridge?

		if( ruleCartridgeManifestXml == null ) {
			throw new RuntimeException( new FileNotFoundException( "Could not locate Rule Cartridge \"" + cartridgeName + "\"" ) ); 
		}

//		Parse the cartridge

		try {
			parse( ruleCartridgeManifestXml, ruleCartridgeRootDir );
		}
		finally {
			try {
				ruleCartridgeManifestXml.close();
			}
			catch( Exception e ) {
				throw new RuntimeException( getLocationInfo() + "Could not close Rule Cartridge \"" + cartridgeName + "\"", e ); 
			}
		}
	}

//	Accessors: ToolSetNames

	/**
	 *	Get the list of ToolSet names for the cartridge.
	 *
	 *	@return	String array of ToolSet names
	 */
	public static String[] getToolSetNames() {
		int numElts = toolSetNames.size();
		if( numElts <= 0 ) {
			return null;
		}

		String retval[] = new String[ numElts ];
		for( int idx = 0; idx < numElts; idx ++ ) {
			retval[idx] = new String( (String)toolSetNames.get( idx ) );
		}

		return( retval );
	}

	/**
	 *	Reset the list of ToolSet names.
	 */
	public static void resetToolSetNames() {
		toolSetNames.clear();
	}

	/**
	 *	Add a ToolSet name.
	 *
	 *	@param	name	The name of the ToolSet to add to the list.
	 */
	@SuppressWarnings("unchecked")
	public static String addToolSetName( String name ) {
		assert name != null;
		String ret;
		Iterator iter = toolSetNames.iterator();
		while( iter.hasNext() ) {
			ret = (String)iter.next();
			if( name.equals( ret ) ) {
				return( ret );
			}
		}
		ret = new String( name );
		toolSetNames.add( ret );
		return( ret );
	}

//	Accessors: RuleCartridgeNames

	/**
	 *	Get the list of RuleCartridge names for the cartridge.
	 *
	 *	@return	String array of RuleCartridge names
	 */
	public static String[] getRuleCartridgeNames() {
		int numElts = ruleCartridgeNames.size();
		if( numElts <= 0 ) {
			return null;
		}

		String retval[] = new String[ numElts ];
		for( int idx = 0; idx < numElts; idx ++ ) {
			retval[idx] = new String( (String)ruleCartridgeNames.get( idx ) );
		}

		return( retval );
	}

	/**
	 *	Reset the list of RuleCartridge names.
	 */
	public static void resetRuleCartridgeNames() {
		ruleCartridgeNames.clear();
	}

	/**
	 *	Add a RuleCartridge name.
	 *
	 *	@param	name	The name of the RuleCartridge to add to the list.
	 */
	@SuppressWarnings("unchecked")
	public static String addRuleCartridgeName( String name ) {
		assert name != null;
		String ret;
		Iterator iter = ruleCartridgeNames.keySet().iterator();
		while( iter.hasNext() ) {
			ret = (String)iter.next();
			if( name.equals( ret ) ) {
				return( ret );
			}
		}
		ret = new String( name );
		ruleCartridgeNames.put( ret, ret );
		return( ret );
	}

	/**
	 *	Was the specified RuleCartridge name loaded?
	 *
	 *	@param	name	The name of the RuleCartridge to check for
	 *
	 *	@return	True if the specified name was previously loaded.
	 */
	public static boolean isRuleCartridgeNameLoaded( String name ) {
		if( ruleCartridgeNames.containsKey( name ) ) {
			return( true );
		}
		else {
			return( false );
		}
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
		super.startDocument();

		String documentRootDir = getDocumentRootDir();
		if( documentRootDir != null ) {
			getLog().message( "Loading Rule Cartridge from document directory \""
				+ documentRootDir
				+ "\"\n" );
		}
		else {
			getLog().message( "ERROR: Rule Cartridge document directory could not be determined\n" );
		}
	}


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
		public RootHandler( MssCFRuleCartridgeParser coreParser ) {
			super( coreParser );
			addElementHandler( "RuleCartridge", new RuleCartridgeHandler( coreParser ) );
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



	class RuleCartridgeHandler extends CFLibXmlCoreElementHandler {

		/**
		 *	Construct an XML Core Element Handler owned by the
		 *	specified parser.
		 *	<p>
		 *	The logger associated with the parser is used for
		 *	processing messages.
		 *
		 *	@param	coreParser	The parser which owns this instance.
		 */
		public RuleCartridgeHandler( MssCFRuleCartridgeParser coreParser ) {
			super( coreParser );
			addElementHandler( "UseCartridge", new UseCartridgeHandler( coreParser ) );
			addElementHandler( "Tool", new ToolHandler( coreParser ) );
			addElementHandler( "ToolSet", new ToolSetHandler( coreParser ) );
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
			String	attrName = null;
			String	attrRevision = null;
			String	attrDescr = null;

			String	attrLocalName;
			int		numAttrs;
			int		idxAttr;

			assert qName.equals( "RuleCartridge" );

			numAttrs = attrs.getLength();
			for( idxAttr = 0; idxAttr < numAttrs; idxAttr++ ) {
				attrLocalName = attrs.getLocalName( idxAttr );
				if( attrLocalName.equals( "Name" ) ) {
					assert attrName == null : "Duplicate attribute \"Name\" detected";
					attrName = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "Revision" ) ) {
					assert attrRevision == null : "Duplicate attribute \"Revision\" detected";
					attrRevision = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "Descr" ) ) {
					assert attrDescr == null : "Duplicate attribute \"Descr\" detected";
					attrDescr = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "schemaLocation" ) ) {
					// ignored
				}
				else {
					assert false : "Unrecognized attribute \"" + attrLocalName + "\"";
				}
			}

			assert ( attrName != null ) && ( attrName.length() > 0 ) : "Missing attribute \"Name\"";
			assert ( attrRevision != null ) && ( attrRevision.length() > 0 ) : "Missing attribute \"Revision\"";
			assert ( attrDescr != null ) && ( attrDescr.length() > 0 ) : "Missing attribute \"Descr\"";

			getLog().message( "Loading RuleCartridge Name=\"" + attrName
				+ "\", Revision = \"" + attrRevision
				+ "\", Descr=\"" + attrDescr + "\"\n" ); 

			/*
			 *	MSS WORKING -- Add code to instantiate and populate mapped object.
			 */

			addRuleCartridgeName( attrName );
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

	class UseCartridgeHandler extends CFLibXmlCoreElementHandler {

		/**
		 *	Construct an XML Core Element Handler owned by the
		 *	specified parser.
		 *	<p>
		 *	The logger associated with the parser is used for
		 *	processing messages.
		 *
		 *	@param	coreParser	The parser which owns this instance.
		 */
		public UseCartridgeHandler( MssCFRuleCartridgeParser coreParser ) {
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
			String	attrName = null;

			String	attrLocalName;
			int		numAttrs;
			int		idxAttr;

			assert qName.equals( "UseCartridge" );

			numAttrs = attrs.getLength();
			for( idxAttr = 0; idxAttr < numAttrs; idxAttr++ ) {
				attrLocalName = attrs.getLocalName( idxAttr );
				if( attrLocalName.equals( "Name" ) ) {
					assert attrName == null : "Duplicate attribute \"Name\" detected";
					attrName = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "schemaLocation" ) ) {
					// ignored
				}
				else {
					assert false : "Unrecognized attribute \"" + attrLocalName + "\"";
				}
			}

			assert ( attrName != null ) && ( attrName.length() > 0 ) : "Missing attribute \"Name\"";

			if( ! MssCFRuleCartridgeParser.isRuleCartridgeNameLoaded( attrName ) ) {
				MssCFRuleCartridgeParser subParser = new MssCFRuleCartridgeParser( getEngine(), getLog() );
				subParser.loadRuleCartridge( attrName );
			}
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

	class ToolHandler extends CFLibXmlCoreElementHandler {

		/**
		 *	Construct an XML Core Element Handler owned by the
		 *	specified parser.
		 *	<p>
		 *	The logger associated with the parser is used for
		 *	processing messages.
		 *
		 *	@param	coreParser	The parser which owns this instance.
		 */
		public ToolHandler( MssCFRuleCartridgeParser coreParser ) {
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
			String	attrName = null;
			String	attrReplaces = null;

			String	attrLocalName;
			int		numAttrs;
			int		idxAttr;

			assert qName.equals( "Tool" );

			numAttrs = attrs.getLength();
			for( idxAttr = 0; idxAttr < numAttrs; idxAttr++ ) {
				attrLocalName = attrs.getLocalName( idxAttr );
				if( attrLocalName.equals( "Name" ) ) {
					assert attrName == null : "Duplicate attribute \"Name\" detected";
					attrName = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "Replaces" ) ) {
					assert attrReplaces == null : "Duplicate attribute \"Replaces\" detected";
					attrReplaces = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "schemaLocation" ) ) {
					// ignored
				}
				else {
					assert false : "Unrecognized attribute \"" + attrLocalName + "\"";
				}
			}

			assert ( attrName != null ) && ( attrName.length() > 0 ) : "Missing attribute \"Name\"";

			StringBuffer buff;

			ICFGenKbToolObj tool = getEngine().getToolTableObj().readToolByNameIdx( attrName );
			if( tool != null ) {
//				tool.setToolIsSupportedValue( true );
				buff = new StringBuffer( "\tEnabled Tool \"" );
			}
			else {
				tool = getEngine().defineTool( attrName );
				buff = new StringBuffer( "\tDefined Tool \"" );
			}

			buff.append( attrName );
			buff.append( '\"' );
			if( ( attrReplaces != null ) && ( attrReplaces.length() > 0 ) ) {
				buff.append( " replaces \"" );
				buff.append( attrReplaces );
				buff.append( "\"\n" );
			}
			else {
				buff.append( '\n' );
			}

			getLog().message( buff.toString() ); 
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

	class ToolSetHandler extends CFLibXmlCoreElementHandler {

		/**
		 *	Construct an XML Core Element Handler owned by the
		 *	specified parser.
		 *	<p>
		 *	The logger associated with the parser is used for
		 *	processing messages.
		 *
		 *	@param	coreParser	The parser which owns this instance.
		 */
		public ToolSetHandler( MssCFRuleCartridgeParser coreParser ) {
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
			String	attrName = null;

			String	attrLocalName;
			int		numAttrs;
			int		idxAttr;

			assert qName.equals( "ToolSet" );

			numAttrs = attrs.getLength();
			for( idxAttr = 0; idxAttr < numAttrs; idxAttr++ ) {
				attrLocalName = attrs.getLocalName( idxAttr );
				if( attrLocalName.equals( "Name" ) ) {
					assert attrName == null : "Duplicate attribute \"Name\" detected";
					attrName = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "schemaLocation" ) ) {
					// ignored
				}
				else {
					assert false : "Unrecognized attribute \"" + attrLocalName + "\"";
				}
			}

			assert ( attrName != null ) && ( attrName.length() > 0 ) : "Missing attribute \"Name\"";

			String toolSetDocRoot = new String( getDocumentRootDir() + attrName + "/" );
			String toolSetManifestName = new String( toolSetDocRoot + "toolset.xml" );
			InputStream toolSetManifestXml = null;

			if( toolSetDocRoot.startsWith( "jar:" ) ) {
				try {
					URL url = new URL( toolSetManifestName );
					if( url != null ) {
						toolSetManifestXml = url.openStream();
						if( toolSetManifestXml == null ) {
							toolSetManifestName = null;
							toolSetDocRoot = null;
						}
					}
				}
				catch( MalformedURLException e ) {
					toolSetManifestXml = null;
					toolSetManifestName = null;
					toolSetDocRoot = null;
				}
				catch( IOException e ) {
					toolSetManifestXml = null;
					toolSetManifestName = null;
					toolSetDocRoot = null;
				}
			}
			else {
				try {
					toolSetManifestXml = new FileInputStream( toolSetManifestName );
				}
				catch( FileNotFoundException e ) {
					toolSetManifestXml = null;
					getLog().message( "ERROR: \tCould not find ToolSet manifest \"" + toolSetManifestName + "\"\n" );
					CFLib.beep();
					return;
				}
			}

			try {
				addToolSetName( getInternalToolSetName( attrName ) );
				toolSetParser.setLog( getLog() );
				toolSetParser.parse( toolSetManifestXml, toolSetDocRoot );
			}
			catch( Exception e ) {
				getLog().message( "ERROR: " + getLocationInfo() + "\tCould not load ToolSet \"" + attrName + "\"\n" );
				CFLib.beep();
			}
			finally {
				if( toolSetManifestXml != null ) {
					try {
						toolSetManifestXml.close();
					}
					catch( Exception e ) {
					}

					toolSetManifestXml = null;
				}
			}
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

	protected void parse( String uri ) {
		assert ( uri != null ) && ( uri.length() > 0 ) : "uri (parm 1) is null or empty";
		assert saxParser != null : "Parser must be initialized first";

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
