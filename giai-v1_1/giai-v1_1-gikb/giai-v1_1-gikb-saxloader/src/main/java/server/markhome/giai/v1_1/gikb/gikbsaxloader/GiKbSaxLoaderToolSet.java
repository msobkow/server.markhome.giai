
// Description: Java 25 XML SAX Element Handler for ToolSet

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
 *	GiKbSaxLoaderToolSetParse XML SAX Element Handler implementation
 *	for ToolSet.
 */
public class GiKbSaxLoaderToolSet
	extends CFLibXmlCoreElementHandler
{
	public GiKbSaxLoaderToolSet( GiKbSaxLoader saxLoader ) {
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
		IGiKbToolSetObj origBuff = null;
		IGiKbToolSetEditObj editBuff = null;
		// Common XML Attributes
		String attrId = null;
		// ToolSet Attributes
		String attrName = null;
		String attrDescr = null;
		String attrRevisionString = null;
		String attrIsSupported = null;
		String attrGenerate = null;
		String attrTool0 = null;
		String attrTool1 = null;
		String attrTool2 = null;
		String attrTool3 = null;
		String attrTool4 = null;
		String attrTool5 = null;
		String attrTool6 = null;
		String attrTool7 = null;
		// ToolSet References
		IGiKbToolObj refTool0 = null;
		IGiKbToolObj refTool1 = null;
		IGiKbToolObj refTool2 = null;
		IGiKbToolObj refTool3 = null;
		IGiKbToolObj refTool4 = null;
		IGiKbToolObj refTool5 = null;
		IGiKbToolObj refTool6 = null;
		IGiKbToolObj refTool7 = null;
		// Attribute Extraction
		String attrLocalName;
		int numAttrs;
		int idxAttr;
		final String S_LocalName = "LocalName";
		try {
			assert qName.equals( "ToolSet" );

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
			origBuff = (IGiKbToolSetObj)schemaObj.getToolSetTableObj().newInstance();
			editBuff = (IGiKbToolSetEditObj)origBuff.beginEdit();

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
				else if( attrLocalName.equals( "Descr" ) ) {
					if( attrDescr != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrDescr = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "RevisionString" ) ) {
					if( attrRevisionString != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrRevisionString = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "IsSupported" ) ) {
					if( attrIsSupported != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrIsSupported = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "Generate" ) ) {
					if( attrGenerate != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrGenerate = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "Tool0" ) ) {
					if( attrTool0 != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrTool0 = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "Tool1" ) ) {
					if( attrTool1 != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrTool1 = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "Tool2" ) ) {
					if( attrTool2 != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrTool2 = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "Tool3" ) ) {
					if( attrTool3 != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrTool3 = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "Tool4" ) ) {
					if( attrTool4 != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrTool4 = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "Tool5" ) ) {
					if( attrTool5 != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrTool5 = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "Tool6" ) ) {
					if( attrTool6 != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrTool6 = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "Tool7" ) ) {
					if( attrTool7 != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrTool7 = attrs.getValue( idxAttr );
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
			if( ( attrIsSupported == null ) || ( attrIsSupported.length() <= 0 ) ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"IsSupported" );
			}
			if( ( attrGenerate == null ) || ( attrGenerate.length() <= 0 ) ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"Generate" );
			}
			if( ( attrTool0 == null ) || ( attrTool0.length() <= 0 ) ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"Tool0" );
			}

			// Save named attributes to context
			CFLibXmlCoreContext curContext = getParser().getCurContext();
			curContext.putNamedValue( "Id", attrId );
			curContext.putNamedValue( "Name", attrName );
			curContext.putNamedValue( "Descr", attrDescr );
			curContext.putNamedValue( "RevisionString", attrRevisionString );
			curContext.putNamedValue( "IsSupported", attrIsSupported );
			curContext.putNamedValue( "Generate", attrGenerate );
			curContext.putNamedValue( "Tool0", attrTool0 );
			curContext.putNamedValue( "Tool1", attrTool1 );
			curContext.putNamedValue( "Tool2", attrTool2 );
			curContext.putNamedValue( "Tool3", attrTool3 );
			curContext.putNamedValue( "Tool4", attrTool4 );
			curContext.putNamedValue( "Tool5", attrTool5 );
			curContext.putNamedValue( "Tool6", attrTool6 );
			curContext.putNamedValue( "Tool7", attrTool7 );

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

			String natDescr = attrDescr;
			editBuff.setOptionalDescr( natDescr );

			String natRevisionString = attrRevisionString;
			editBuff.setOptionalRevisionString( natRevisionString );

			boolean natIsSupported;
			if( attrIsSupported.equals( "true" ) || attrIsSupported.equals( "yes" ) || attrIsSupported.equals( "1" ) ) {
				natIsSupported = true;
			}
			else if( attrIsSupported.equals( "false" ) || attrIsSupported.equals( "no" ) || attrIsSupported.equals( "0" ) ) {
				natIsSupported = false;
			}
			else {
				throw IYCFUsageException.getService().getInstance( getClass(),
					S_ProcName,
					String.format(Inz.x("cflib.xml.CFLibXmlUtil.XmlBooleanInvalid"), "IsSupported", attrIsSupported),
					String.format(Inz.s("cflib.xml.CFLibXmlUtil.XmlBooleanInvalid"), "IsSupported", attrIsSupported));
			}
			editBuff.setRequiredIsSupported( natIsSupported );

			boolean natGenerate;
			if( attrGenerate.equals( "true" ) || attrGenerate.equals( "yes" ) || attrGenerate.equals( "1" ) ) {
				natGenerate = true;
			}
			else if( attrGenerate.equals( "false" ) || attrGenerate.equals( "no" ) || attrGenerate.equals( "0" ) ) {
				natGenerate = false;
			}
			else {
				throw IYCFUsageException.getService().getInstance( getClass(),
					S_ProcName,
					String.format(Inz.x("cflib.xml.CFLibXmlUtil.XmlBooleanInvalid"), "Generate", attrGenerate),
					String.format(Inz.s("cflib.xml.CFLibXmlUtil.XmlBooleanInvalid"), "Generate", attrGenerate));
			}
			editBuff.setRequiredGenerate( natGenerate );

			// Get the scope/container object

			CFLibXmlCoreContext parentContext = curContext.getPrevContext();
			Object scopeObj;
			if( parentContext != null ) {
				scopeObj = parentContext.getNamedValue( "Object" );
			}
			else {
				scopeObj = null;
			}

			// Lookup refTool0 by key name value attr
			if( ( attrTool0 != null ) && ( attrTool0.length() > 0 ) ) {
				refTool0 = (IGiKbToolObj)schemaObj.getToolTableObj().readToolByNameIdx( attrTool0 );
				if( refTool0 == null ) {
					throw IYCFNullArgumentException.getService().getInstance( getClass(),
						S_ProcName,
						0,
						"Resolve Tool0 reference named \"" + attrTool0 + "\" to table Tool" );
				}
			}
			else {
				refTool0 = null;
			}
			editBuff.setRequiredLookupTool0( refTool0 );

			// Lookup refTool1 by key name value attr
			if( ( attrTool1 != null ) && ( attrTool1.length() > 0 ) ) {
				refTool1 = (IGiKbToolObj)schemaObj.getToolTableObj().readToolByNameIdx( attrTool1 );
				if( refTool1 == null ) {
					throw IYCFNullArgumentException.getService().getInstance( getClass(),
						S_ProcName,
						0,
						"Resolve Tool1 reference named \"" + attrTool1 + "\" to table Tool" );
				}
			}
			else {
				refTool1 = null;
			}
			editBuff.setOptionalLookupTool1( refTool1 );

			// Lookup refTool2 by key name value attr
			if( ( attrTool2 != null ) && ( attrTool2.length() > 0 ) ) {
				refTool2 = (IGiKbToolObj)schemaObj.getToolTableObj().readToolByNameIdx( attrTool2 );
				if( refTool2 == null ) {
					throw IYCFNullArgumentException.getService().getInstance( getClass(),
						S_ProcName,
						0,
						"Resolve Tool2 reference named \"" + attrTool2 + "\" to table Tool" );
				}
			}
			else {
				refTool2 = null;
			}
			editBuff.setOptionalLookupTool2( refTool2 );

			// Lookup refTool3 by key name value attr
			if( ( attrTool3 != null ) && ( attrTool3.length() > 0 ) ) {
				refTool3 = (IGiKbToolObj)schemaObj.getToolTableObj().readToolByNameIdx( attrTool3 );
				if( refTool3 == null ) {
					throw IYCFNullArgumentException.getService().getInstance( getClass(),
						S_ProcName,
						0,
						"Resolve Tool3 reference named \"" + attrTool3 + "\" to table Tool" );
				}
			}
			else {
				refTool3 = null;
			}
			editBuff.setOptionalLookupTool3( refTool3 );

			// Lookup refTool4 by key name value attr
			if( ( attrTool4 != null ) && ( attrTool4.length() > 0 ) ) {
				refTool4 = (IGiKbToolObj)schemaObj.getToolTableObj().readToolByNameIdx( attrTool4 );
				if( refTool4 == null ) {
					throw IYCFNullArgumentException.getService().getInstance( getClass(),
						S_ProcName,
						0,
						"Resolve Tool4 reference named \"" + attrTool4 + "\" to table Tool" );
				}
			}
			else {
				refTool4 = null;
			}
			editBuff.setOptionalLookupTool4( refTool4 );

			// Lookup refTool5 by key name value attr
			if( ( attrTool5 != null ) && ( attrTool5.length() > 0 ) ) {
				refTool5 = (IGiKbToolObj)schemaObj.getToolTableObj().readToolByNameIdx( attrTool5 );
				if( refTool5 == null ) {
					throw IYCFNullArgumentException.getService().getInstance( getClass(),
						S_ProcName,
						0,
						"Resolve Tool5 reference named \"" + attrTool5 + "\" to table Tool" );
				}
			}
			else {
				refTool5 = null;
			}
			editBuff.setOptionalLookupTool5( refTool5 );

			// Lookup refTool6 by key name value attr
			if( ( attrTool6 != null ) && ( attrTool6.length() > 0 ) ) {
				refTool6 = (IGiKbToolObj)schemaObj.getToolTableObj().readToolByNameIdx( attrTool6 );
				if( refTool6 == null ) {
					throw IYCFNullArgumentException.getService().getInstance( getClass(),
						S_ProcName,
						0,
						"Resolve Tool6 reference named \"" + attrTool6 + "\" to table Tool" );
				}
			}
			else {
				refTool6 = null;
			}
			editBuff.setOptionalLookupTool6( refTool6 );

			// Lookup refTool7 by key name value attr
			if( ( attrTool7 != null ) && ( attrTool7.length() > 0 ) ) {
				refTool7 = (IGiKbToolObj)schemaObj.getToolTableObj().readToolByNameIdx( attrTool7 );
				if( refTool7 == null ) {
					throw IYCFNullArgumentException.getService().getInstance( getClass(),
						S_ProcName,
						0,
						"Resolve Tool7 reference named \"" + attrTool7 + "\" to table Tool" );
				}
			}
			else {
				refTool7 = null;
			}
			editBuff.setOptionalLookupTool7( refTool7 );

			GiKbSaxLoader.LoaderBehaviourEnum loaderBehaviour = saxLoader.getToolSetLoaderBehaviour();
			IGiKbToolSetEditObj editToolSet = null;
			IGiKbToolSetObj origToolSet = (IGiKbToolSetObj)schemaObj.getToolSetTableObj().readToolSetByNameIdx( editBuff.getRequiredName() );
			if( origToolSet == null ) {
				editToolSet = editBuff;
			}
			else {
				switch( loaderBehaviour ) {
					case Insert:
						break;
					case Update:
						editToolSet = (IGiKbToolSetEditObj)origToolSet.beginEdit();
						editToolSet.setRequiredName( editBuff.getRequiredName() );
						editToolSet.setOptionalDescr( editBuff.getOptionalDescr() );
						editToolSet.setOptionalRevisionString( editBuff.getOptionalRevisionString() );
						editToolSet.setRequiredIsSupported( editBuff.getRequiredIsSupported() );
						editToolSet.setRequiredGenerate( editBuff.getRequiredGenerate() );
						editToolSet.setRequiredLookupTool0( editBuff.getRequiredLookupTool0() );
						editToolSet.setOptionalLookupTool1( editBuff.getOptionalLookupTool1() );
						editToolSet.setOptionalLookupTool2( editBuff.getOptionalLookupTool2() );
						editToolSet.setOptionalLookupTool3( editBuff.getOptionalLookupTool3() );
						editToolSet.setOptionalLookupTool4( editBuff.getOptionalLookupTool4() );
						editToolSet.setOptionalLookupTool5( editBuff.getOptionalLookupTool5() );
						editToolSet.setOptionalLookupTool6( editBuff.getOptionalLookupTool6() );
						editToolSet.setOptionalLookupTool7( editBuff.getOptionalLookupTool7() );
						break;
					case Replace:
						editToolSet = (IGiKbToolSetEditObj)origToolSet.beginEdit();
						editToolSet.deleteInstance();
						editToolSet = null;
						origToolSet = null;
						editToolSet = editBuff;
						break;
				}
			}

			if( editToolSet != null ) {
				if( origToolSet != null ) {
					editToolSet.update();
				}
				else {
					origToolSet = (IGiKbToolSetObj)editToolSet.create();
				}
				editToolSet = null;
			}

			curContext.putNamedValue( "Object", origToolSet );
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
