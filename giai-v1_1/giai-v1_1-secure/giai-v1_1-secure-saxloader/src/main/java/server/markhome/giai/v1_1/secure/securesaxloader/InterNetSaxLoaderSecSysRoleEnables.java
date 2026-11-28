
// Description: Java 25 XML SAX Element Handler for SecSysRoleEnables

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
 *	InterNetSaxLoaderSecSysRoleEnablesParse XML SAX Element Handler implementation
 *	for SecSysRoleEnables.
 */
public class InterNetSaxLoaderSecSysRoleEnables
	extends CFLibXmlCoreElementHandler
{
	public InterNetSaxLoaderSecSysRoleEnables( InterNetSaxLoader saxLoader ) {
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
		IInterNetSecSysRoleEnablesObj origBuff = null;
		IInterNetSecSysRoleEnablesEditObj editBuff = null;
		// Common XML Attributes
		String attrId = null;
		// SecSysRoleEnables Attributes
		String attrEnableGroup = null;
		// SecSysRoleEnables References
		IInterNetSecSysRoleObj refSysRole = null;
		IInterNetSecSysGrpObj refEnableGroup = null;
		// Attribute Extraction
		String attrLocalName;
		int numAttrs;
		int idxAttr;
		final String S_LocalName = "LocalName";
		try {
			assert qName.equals( "SecSysRoleEnables" );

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
			origBuff = (IInterNetSecSysRoleEnablesObj)schemaObj.getSecSysRoleEnablesTableObj().newInstance();
			editBuff = (IInterNetSecSysRoleEnablesEditObj)origBuff.beginEdit();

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
				else if( attrLocalName.equals( "EnableGroup" ) ) {
					if( attrEnableGroup != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrEnableGroup = attrs.getValue( idxAttr );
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
			if( ( attrEnableGroup == null ) || ( attrEnableGroup.length() <= 0 ) ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"EnableGroup" );
			}

			// Save named attributes to context
			CFLibXmlCoreContext curContext = getParser().getCurContext();
			curContext.putNamedValue( "Id", attrId );
			curContext.putNamedValue( "EnableGroup", attrEnableGroup );

			// Convert string attributes to native Java types
			// and apply the converted attributes to the editBuff.

			Integer natId;
			if( ( attrId != null ) && ( attrId.length() > 0 ) ) {
				natId = Integer.valueOf( Integer.parseInt( attrId ) );
			}
			else {
				natId = null;
			}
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
			else if( scopeObj instanceof IInterNetSecSysRoleObj ) {
				refSysRole = (IInterNetSecSysRoleObj) scopeObj;
				editBuff.setRequiredContainerSysRole( refSysRole );
			}
			else {
				throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
					S_ProcName,
					"scopeObj",
					scopeObj,
					"IInterNetSecSysRoleObj" );
			}

			// Lookup refEnableGroup by key name value attr
			if( ( attrEnableGroup != null ) && ( attrEnableGroup.length() > 0 ) ) {
				refEnableGroup = (IInterNetSecSysGrpObj)schemaObj.getSecSysGrpTableObj().readSecSysGrpByUNameIdx( attrEnableGroup );
				if( refEnableGroup == null ) {
					throw IYCFNullArgumentException.getService().getInstance( getClass(),
						S_ProcName,
						0,
						"Resolve EnableGroup reference named \"" + attrEnableGroup + "\" to table SecSysGrp" );
				}
			}
			else {
				refEnableGroup = null;
			}
			editBuff.setRequiredParentEnableGroup( refEnableGroup );

			InterNetSaxLoader.LoaderBehaviourEnum loaderBehaviour = saxLoader.getSecSysRoleEnablesLoaderBehaviour();
			IInterNetSecSysRoleEnablesEditObj editSecSysRoleEnables = null;
			IInterNetSecSysRoleEnablesObj origSecSysRoleEnables = (IInterNetSecSysRoleEnablesObj)schemaObj.getSecSysRoleEnablesTableObj().readSecSysRoleEnablesByIdIdx( refSysRole.getRequiredSecSysRoleId(),
			refEnableGroup.getRequiredName() );
			if( origSecSysRoleEnables == null ) {
				editSecSysRoleEnables = editBuff;
			}
			else {
				switch( loaderBehaviour ) {
					case Insert:
						break;
					case Update:
						editSecSysRoleEnables = (IInterNetSecSysRoleEnablesEditObj)origSecSysRoleEnables.beginEdit();
						editSecSysRoleEnables.setRequiredParentEnableGroup( editBuff.getRequiredParentEnableGroup() );
						break;
					case Replace:
						editSecSysRoleEnables = (IInterNetSecSysRoleEnablesEditObj)origSecSysRoleEnables.beginEdit();
						editSecSysRoleEnables.deleteInstance();
						editSecSysRoleEnables = null;
						origSecSysRoleEnables = null;
						editSecSysRoleEnables = editBuff;
						break;
				}
			}

			if( editSecSysRoleEnables != null ) {
				if( origSecSysRoleEnables != null ) {
					editSecSysRoleEnables.update();
				}
				else {
					origSecSysRoleEnables = (IInterNetSecSysRoleEnablesObj)editSecSysRoleEnables.create();
				}
				editSecSysRoleEnables = null;
			}

			curContext.putNamedValue( "Object", origSecSysRoleEnables );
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
