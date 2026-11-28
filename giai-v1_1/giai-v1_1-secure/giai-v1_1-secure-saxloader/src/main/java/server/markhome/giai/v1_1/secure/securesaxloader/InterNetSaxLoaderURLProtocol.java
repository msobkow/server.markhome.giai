
// Description: Java 25 XML SAX Element Handler for URLProtocol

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

package server.markhome.giai.v1_1.secure.securesaxloader;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.xml.sax.*;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.Inz;
import server.markhome.cf.*;
import server.markhome.giai.v1_1.secure.secure.*;
import server.markhome.giai.v1_1.internet.internet.*;
import server.markhome.giai.v1_1.secure.secureobj.*;
import server.markhome.giai.v1_1.internet.internetobj.*;

/*
 *	InterNetSaxLoaderURLProtocolParse XML SAX Element Handler implementation
 *	for URLProtocol.
 */
public class InterNetSaxLoaderURLProtocol
	extends CFLibXmlCoreElementHandler
{
	public InterNetSaxLoaderURLProtocol( InterNetSaxLoader saxLoader ) {
		super( saxLoader );
	}

	public void startElement(
		String		uri,
		String		localName,
		String		qName,
		Attributes	attrs )
	throws SAXException
	{
		final String S_ProcName = "startElement";
		IInterNetURLProtocolObj origBuff = null;
		IInterNetURLProtocolEditObj editBuff = null;
		// Common XML Attributes
		String attrId = null;
		// URLProtocol Attributes
		String attrName = null;
		String attrDescription = null;
		String attrIsSecure = null;
		// URLProtocol References
		// Attribute Extraction
		String attrLocalName;
		int numAttrs;
		int idxAttr;
		final String S_LocalName = "LocalName";
		try {
			assert qName.equals( "URLProtocol" );

			InterNetSaxLoader saxLoader = (InterNetSaxLoader)getParser();
			if( saxLoader == null ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"getParser()" );
			}

			IInterNetSchemaObj schemaObj = saxLoader.getSchemaObj();
			if( schemaObj == null ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"getParser().getSchemaObj()" );
			}

			// Instantiate an edit buffer for the parsed information
			origBuff = (IInterNetURLProtocolObj)schemaObj.getURLProtocolTableObj().newInstance();
			editBuff = (IInterNetURLProtocolEditObj)origBuff.beginEdit();

			// Extract Attributes
			numAttrs = attrs.getLength();
			for( idxAttr = 0; idxAttr < numAttrs; idxAttr++ ) {
				attrLocalName = attrs.getLocalName( idxAttr );
				if( attrLocalName.equals( "Id" ) ) {
					if( attrId != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrId = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "Name" ) ) {
					if( attrName != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrName = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "Description" ) ) {
					if( attrDescription != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrDescription = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "IsSecure" ) ) {
					if( attrIsSecure != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrIsSecure = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "schemaLocation" ) ) {
					// ignored
				}
				else {
					throw IYCFUnrecognizedAttributeException.getService().getInstance( getClass(),
						S_ProcName,
						getParser().getLocationInfo(),
						attrLocalName );
				}
			}

			// Ensure that required attributes have values
			if( attrName == null ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"Name" );
			}
			if( attrDescription == null ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"Description" );
			}
			if( ( attrIsSecure == null ) || ( attrIsSecure.length() <= 0 ) ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"IsSecure" );
			}

			// Save named attributes to context
			CFLibXmlCoreContext curContext = getParser().getCurContext();
			curContext.putNamedValue( "Id", attrId );
			curContext.putNamedValue( "Name", attrName );
			curContext.putNamedValue( "Description", attrDescription );
			curContext.putNamedValue( "IsSecure", attrIsSecure );

			// Convert string attributes to native Java types
			// and apply the converted attributes to the editBuff.

			Integer natId;
			if( ( attrId != null ) && ( attrId.length() > 0 ) ) {
				natId = Integer.valueOf( Integer.parseInt( attrId ) );
			}
			else {
				natId = null;
			}
			String natName = attrName;
			editBuff.setRequiredName( natName );

			String natDescription = attrDescription;
			editBuff.setRequiredDescription( natDescription );

			boolean natIsSecure;
			if( attrIsSecure.equals( "true" ) || attrIsSecure.equals( "yes" ) || attrIsSecure.equals( "1" ) ) {
				natIsSecure = true;
			}
			else if( attrIsSecure.equals( "false" ) || attrIsSecure.equals( "no" ) || attrIsSecure.equals( "0" ) ) {
				natIsSecure = false;
			}
			else {
				throw IYCFUsageException.getService().getInstance( getClass(),
					S_ProcName,
					String.format(Inz.x("cflib.xml.CFLibXmlUtil.XmlBooleanInvalid"), "IsSecure", attrIsSecure),
					String.format(Inz.s("cflib.xml.CFLibXmlUtil.XmlBooleanInvalid"), "IsSecure", attrIsSecure));
			}
			editBuff.setRequiredIsSecure( natIsSecure );

			// Get the scope/container object

			CFLibXmlCoreContext parentContext = curContext.getPrevContext();
			Object scopeObj;
			if( parentContext != null ) {
				scopeObj = parentContext.getNamedValue( "Object" );
			}
			else {
				scopeObj = null;
			}

			InterNetSaxLoader.LoaderBehaviourEnum loaderBehaviour = saxLoader.getURLProtocolLoaderBehaviour();
			IInterNetURLProtocolEditObj editURLProtocol = null;
			IInterNetURLProtocolObj origURLProtocol = (IInterNetURLProtocolObj)schemaObj.getURLProtocolTableObj().readURLProtocolByUNameIdx( editBuff.getRequiredName() );
			if( origURLProtocol == null ) {
				editURLProtocol = editBuff;
			}
			else {
				switch( loaderBehaviour ) {
					case Insert:
						break;
					case Update:
						editURLProtocol = (IInterNetURLProtocolEditObj)origURLProtocol.beginEdit();
						editURLProtocol.setRequiredName( editBuff.getRequiredName() );
						editURLProtocol.setRequiredDescription( editBuff.getRequiredDescription() );
						editURLProtocol.setRequiredIsSecure( editBuff.getRequiredIsSecure() );
						break;
					case Replace:
						editURLProtocol = (IInterNetURLProtocolEditObj)origURLProtocol.beginEdit();
						editURLProtocol.deleteInstance();
						editURLProtocol = null;
						origURLProtocol = null;
						editURLProtocol = editBuff;
						break;
				}
			}

			if( editURLProtocol != null ) {
				if( origURLProtocol != null ) {
					editURLProtocol.update();
				}
				else {
					origURLProtocol = (IInterNetURLProtocolObj)editURLProtocol.create();
				}
				editURLProtocol = null;
			}

			curContext.putNamedValue( "Object", origURLProtocol );
		}
		catch( RuntimeException e ) {
			throw new SAXException( "Near " + getParser().getLocationInfo() + ": Caught and rethrew " + e.getClass().getName() + " - " + e.getMessage(),
				e );
		}
		catch( Error e ) {
			throw new SAXException( "Near " + getParser().getLocationInfo() + ": Caught and rethrew " + e.getClass().getName() + " - " + e.getMessage() );
		}
	}

	public void endElement(
		String		uri,
		String		localName,
		String		qName )
	throws SAXException
	{
	}
}
