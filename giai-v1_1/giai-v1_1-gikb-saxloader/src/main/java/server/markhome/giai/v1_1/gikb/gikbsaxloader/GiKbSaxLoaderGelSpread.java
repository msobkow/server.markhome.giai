
// Description: Java 25 XML SAX Element Handler for GelSpread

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
 *	GiKbSaxLoaderGelSpreadParse XML SAX Element Handler implementation
 *	for GelSpread.
 */
public class GiKbSaxLoaderGelSpread
	extends CFLibXmlCoreElementHandler
{
	public GiKbSaxLoaderGelSpread( GiKbSaxLoader saxLoader ) {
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
		IGiKbGelSpreadObj origBuff = null;
		IGiKbGelSpreadEditObj editBuff = null;
		// Common XML Attributes
		String attrId = null;
		// GelInstruction Attributes
		String attrSourceText = null;
		// GelInstruction References
		IGiKbTenantObj refTenant = null;
		IGiKbGelCacheObj refGelCache = null;
		IGiKbGelInstructionObj refChainInst = null;
		// GelSpread Attributes
		String attrIteratorName = null;
		String attrExpandBetween = null;
		String attrExpandBefore = null;
		String attrExpandFirst = null;
		String attrExpandEach = null;
		String attrExpandLast = null;
		String attrExpandLone = null;
		String attrExpandEmpty = null;
		String attrExpandAfter = null;
		// GelSpread References
		// Attribute Extraction
		String attrLocalName;
		int numAttrs;
		int idxAttr;
		final String S_LocalName = "LocalName";
		try {
			assert qName.equals( "GelSpread" );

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
			origBuff = (IGiKbGelSpreadObj)schemaObj.getGelSpreadTableObj().newInstance();
			editBuff = (IGiKbGelSpreadEditObj)origBuff.beginEdit();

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
				else if( attrLocalName.equals( "IteratorName" ) ) {
					if( attrIteratorName != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrIteratorName = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "ExpandBetween" ) ) {
					if( attrExpandBetween != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrExpandBetween = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "ExpandBefore" ) ) {
					if( attrExpandBefore != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrExpandBefore = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "ExpandFirst" ) ) {
					if( attrExpandFirst != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrExpandFirst = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "ExpandEach" ) ) {
					if( attrExpandEach != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrExpandEach = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "ExpandLast" ) ) {
					if( attrExpandLast != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrExpandLast = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "ExpandLone" ) ) {
					if( attrExpandLone != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrExpandLone = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "ExpandEmpty" ) ) {
					if( attrExpandEmpty != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrExpandEmpty = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "ExpandAfter" ) ) {
					if( attrExpandAfter != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrExpandAfter = attrs.getValue( idxAttr );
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
			if( attrIteratorName == null ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"IteratorName" );
			}
			if( attrExpandEach == null ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"ExpandEach" );
			}

			// Save named attributes to context
			CFLibXmlCoreContext curContext = getParser().getCurContext();
			curContext.putNamedValue( "Id", attrId );
			curContext.putNamedValue( "SourceText", attrSourceText );
			curContext.putNamedValue( "IteratorName", attrIteratorName );
			curContext.putNamedValue( "ExpandBetween", attrExpandBetween );
			curContext.putNamedValue( "ExpandBefore", attrExpandBefore );
			curContext.putNamedValue( "ExpandFirst", attrExpandFirst );
			curContext.putNamedValue( "ExpandEach", attrExpandEach );
			curContext.putNamedValue( "ExpandLast", attrExpandLast );
			curContext.putNamedValue( "ExpandLone", attrExpandLone );
			curContext.putNamedValue( "ExpandEmpty", attrExpandEmpty );
			curContext.putNamedValue( "ExpandAfter", attrExpandAfter );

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

			String natIteratorName = attrIteratorName;
			editBuff.setRequiredIteratorName( natIteratorName );

			String natExpandBetween = attrExpandBetween;
			editBuff.setOptionalExpandBetween( natExpandBetween );

			String natExpandBefore = attrExpandBefore;
			editBuff.setOptionalExpandBefore( natExpandBefore );

			String natExpandFirst = attrExpandFirst;
			editBuff.setOptionalExpandFirst( natExpandFirst );

			String natExpandEach = attrExpandEach;
			editBuff.setRequiredExpandEach( natExpandEach );

			String natExpandLast = attrExpandLast;
			editBuff.setOptionalExpandLast( natExpandLast );

			String natExpandLone = attrExpandLone;
			editBuff.setOptionalExpandLone( natExpandLone );

			String natExpandEmpty = attrExpandEmpty;
			editBuff.setOptionalExpandEmpty( natExpandEmpty );

			String natExpandAfter = attrExpandAfter;
			editBuff.setOptionalExpandAfter( natExpandAfter );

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

			IGiKbGelSpreadObj origGelSpread;
			IGiKbGelSpreadEditObj editGelSpread = editBuff;
			origGelSpread = (IGiKbGelSpreadObj)editGelSpread.create();
			editGelSpread = null;

			curContext.putNamedValue( "Object", origGelSpread );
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
