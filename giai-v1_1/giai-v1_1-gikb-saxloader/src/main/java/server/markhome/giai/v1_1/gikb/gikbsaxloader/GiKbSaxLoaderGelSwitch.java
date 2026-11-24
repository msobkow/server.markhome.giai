
// Description: Java 25 XML SAX Element Handler for GelSwitch

/*
 *	server.markhome.giai.GiKb
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation 1.1 Fractal GiKb
 *	
 *	Copyright 2016-2027 Mark Stephen Sobkow
 *	
 *	This file is part of the Guided Intelligence Architecture Implementation 1.1 Fractal GiKb.
 *	
 *	Guided Intelligence Architecture Implementation Fractal GiKb is available under dual commercial
 *	license from Mark Stephen Sobkow, or under the terms of the GNU General Public License, Version 3
 *	or later with classpath exception.
 *	
 *	Yorkton Code Fractal GiKb is free software: you can redistribute it and/or
 *	modify it under the terms of the GNU General Public License as published by the Free
 *	Software Foundation, either version 3 of the License, or (at your option) any later version.
 *	
 *	Guided Intelligence Architecture Implementation Fractal GiKb is distributed in the hope that it will be useful,
 *	but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A
 *	PARTICULAR PURPOSE express or implied unless required by Canadian Software Standards or
 *	International Law and Treaties.
 *	
 *	You should have received a copy of the GNU General Public License along with
 *	Guided Intelligence Architecture Implementation Fractal GiKb.  If not, see https://www.gnu.org/licenses/.
 *	
 *	If you wish to modify and use this code without publishing your changes,
 *	or integrate it with proprietary code, please contact Mark Stephen Sobkow
 *	for a commercial license at mark.sobkow@gmail.com
 */

package server.markhome.giai.v1_1.gikb.gikbsaxloader;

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
import server.markhome.giai.v1_1.gikb.gikb.*;
import server.markhome.giai.v1_1.gikb.gikbobj.*;

/*
 *	GiKbSaxLoaderGelSwitchParse XML SAX Element Handler implementation
 *	for GelSwitch.
 */
public class GiKbSaxLoaderGelSwitch
	extends CFLibXmlCoreElementHandler
{
	public GiKbSaxLoaderGelSwitch( GiKbSaxLoader saxLoader ) {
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
		IGiKbGelSwitchObj origBuff = null;
		IGiKbGelSwitchEditObj editBuff = null;
		// Common XML Attributes
		String attrId = null;
		// GelInstruction Attributes
		String attrSourceText = null;
		// GelInstruction References
		IGiKbTenantObj refTenant = null;
		IGiKbGelCacheObj refGelCache = null;
		IGiKbGelInstructionObj refChainInst = null;
		// GelSwitch Attributes
		String attrValueExpansion = null;
		String attrNilExpansion = null;
		String attrEmptyExpansion = null;
		String attrDefaultExpansion = null;
		// GelSwitch References
		// Attribute Extraction
		String attrLocalName;
		int numAttrs;
		int idxAttr;
		final String S_LocalName = "LocalName";
		try {
			assert qName.equals( "GelSwitch" );

			GiKbSaxLoader saxLoader = (GiKbSaxLoader)getParser();
			if( saxLoader == null ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"getParser()" );
			}

			IGiKbSchemaObj schemaObj = saxLoader.getSchemaObj();
			if( schemaObj == null ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"getParser().getSchemaObj()" );
			}

			// Instantiate an edit buffer for the parsed information
			origBuff = (IGiKbGelSwitchObj)schemaObj.getGelSwitchTableObj().newInstance();
			editBuff = (IGiKbGelSwitchEditObj)origBuff.beginEdit();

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
				else if( attrLocalName.equals( "SourceText" ) ) {
					if( attrSourceText != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrSourceText = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "ValueExpansion" ) ) {
					if( attrValueExpansion != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrValueExpansion = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "NilExpansion" ) ) {
					if( attrNilExpansion != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrNilExpansion = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "EmptyExpansion" ) ) {
					if( attrEmptyExpansion != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrEmptyExpansion = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "DefaultExpansion" ) ) {
					if( attrDefaultExpansion != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrDefaultExpansion = attrs.getValue( idxAttr );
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
			if( attrSourceText == null ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"SourceText" );
			}
			if( attrValueExpansion == null ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"ValueExpansion" );
			}
			if( attrDefaultExpansion == null ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"DefaultExpansion" );
			}

			// Save named attributes to context
			CFLibXmlCoreContext curContext = getParser().getCurContext();
			curContext.putNamedValue( "Id", attrId );
			curContext.putNamedValue( "SourceText", attrSourceText );
			curContext.putNamedValue( "ValueExpansion", attrValueExpansion );
			curContext.putNamedValue( "NilExpansion", attrNilExpansion );
			curContext.putNamedValue( "EmptyExpansion", attrEmptyExpansion );
			curContext.putNamedValue( "DefaultExpansion", attrDefaultExpansion );

			// Convert string attributes to native Java types
			// and apply the converted attributes to the editBuff.

			Integer natId;
			if( ( attrId != null ) && ( attrId.length() > 0 ) ) {
				natId = Integer.valueOf( Integer.parseInt( attrId ) );
			}
			else {
				natId = null;
			}
			String natSourceText = attrSourceText;
			editBuff.setRequiredSourceText( natSourceText );

			String natValueExpansion = attrValueExpansion;
			editBuff.setRequiredValueExpansion( natValueExpansion );

			String natNilExpansion = attrNilExpansion;
			editBuff.setOptionalNilExpansion( natNilExpansion );

			String natEmptyExpansion = attrEmptyExpansion;
			editBuff.setOptionalEmptyExpansion( natEmptyExpansion );

			String natDefaultExpansion = attrDefaultExpansion;
			editBuff.setRequiredDefaultExpansion( natDefaultExpansion );

			// Get the scope/container object

			CFLibXmlCoreContext parentContext = curContext.getPrevContext();
			Object scopeObj;
			if( parentContext != null ) {
				scopeObj = parentContext.getNamedValue( "Object" );
			}
			else {
				scopeObj = null;
			}

			// Resolve and apply required Container reference

			if( scopeObj == null ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"scopeObj" );
			}
			else if( scopeObj instanceof IGiKbGelCacheObj ) {
				refGelCache = (IGiKbGelCacheObj) scopeObj;
				editBuff.setRequiredContainerGelCache( refGelCache );
				refTenant = (IGiKbTenantObj)editBuff.getRequiredOwnerTenant();
			}
			else {
				throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
					S_ProcName,
					"scopeObj",
					scopeObj,
					"IGiKbGelCacheObj" );
			}

			// Resolve and apply Owner reference

			if( refTenant == null ) {
				if( scopeObj instanceof IGiKbTenantObj ) {
					refTenant = (IGiKbTenantObj) scopeObj;
					editBuff.setRequiredOwnerTenant( refTenant );
				}
				else {
					throw IYCFNullArgumentException.getService().getInstance( getClass(),
						S_ProcName,
						0,
						"Owner<Tenant>" );
				}
			}

			IGiKbGelSwitchObj origGelSwitch;
			IGiKbGelSwitchEditObj editGelSwitch = editBuff;
			origGelSwitch = (IGiKbGelSwitchObj)editGelSwitch.create();
			editGelSwitch = null;

			curContext.putNamedValue( "Object", origGelSwitch );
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
