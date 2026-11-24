
// Description: Java 25 XML SAX Element Handler for SecUser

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
 *	GiKbSaxLoaderSecUserParse XML SAX Element Handler implementation
 *	for SecUser.
 */
public class GiKbSaxLoaderSecUser
	extends CFLibXmlCoreElementHandler
{
	public GiKbSaxLoaderSecUser( GiKbSaxLoader saxLoader ) {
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
		IGiKbSecUserObj origBuff = null;
		IGiKbSecUserEditObj editBuff = null;
		// Common XML Attributes
		String attrId = null;
		// SecUser Attributes
		String attrLoginId = null;
		String attrEMailAddress = null;
		String attrEMailConfirmUuid = null;
		String attrPasswordHash = null;
		String attrPasswordResetUuid = null;
		String attrDefDev = null;
		// SecUser References
		IGiKbSecDeviceObj refDefDev = null;
		// Attribute Extraction
		String attrLocalName;
		int numAttrs;
		int idxAttr;
		final String S_LocalName = "LocalName";
		try {
			assert qName.equals( "SecUser" );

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
			origBuff = (IGiKbSecUserObj)schemaObj.getSecUserTableObj().newInstance();
			editBuff = (IGiKbSecUserEditObj)origBuff.beginEdit();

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
				else if( attrLocalName.equals( "LoginId" ) ) {
					if( attrLoginId != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrLoginId = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "EMailAddress" ) ) {
					if( attrEMailAddress != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrEMailAddress = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "EMailConfirmUuid" ) ) {
					if( attrEMailConfirmUuid != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrEMailConfirmUuid = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "PasswordHash" ) ) {
					if( attrPasswordHash != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrPasswordHash = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "PasswordResetUuid" ) ) {
					if( attrPasswordResetUuid != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrPasswordResetUuid = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "DefDev" ) ) {
					if( attrDefDev != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrDefDev = attrs.getValue( idxAttr );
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
			if( attrLoginId == null ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"LoginId" );
			}
			if( attrEMailAddress == null ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"EMailAddress" );
			}
			if( attrPasswordHash == null ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"PasswordHash" );
			}

			// Save named attributes to context
			CFLibXmlCoreContext curContext = getParser().getCurContext();
			curContext.putNamedValue( "Id", attrId );
			curContext.putNamedValue( "LoginId", attrLoginId );
			curContext.putNamedValue( "EMailAddress", attrEMailAddress );
			curContext.putNamedValue( "EMailConfirmUuid", attrEMailConfirmUuid );
			curContext.putNamedValue( "PasswordHash", attrPasswordHash );
			curContext.putNamedValue( "PasswordResetUuid", attrPasswordResetUuid );
			curContext.putNamedValue( "DefDev", attrDefDev );

			// Convert string attributes to native Java types
			// and apply the converted attributes to the editBuff.

			Integer natId;
			if( ( attrId != null ) && ( attrId.length() > 0 ) ) {
				natId = Integer.valueOf( Integer.parseInt( attrId ) );
			}
			else {
				natId = null;
			}
			String natLoginId = attrLoginId;
			editBuff.setRequiredLoginId( natLoginId );

			String natEMailAddress = attrEMailAddress;
			editBuff.setRequiredEMailAddress( natEMailAddress );

			UUID natEMailConfirmUuid;
			if( ( attrEMailConfirmUuid == null ) || ( attrEMailConfirmUuid.length() <= 0 ) ) {
				natEMailConfirmUuid = null;
			}
			else {
				natEMailConfirmUuid = UUID.fromString( attrEMailConfirmUuid );
			}
			editBuff.setOptionalEMailConfirmUuid( natEMailConfirmUuid );

			String natPasswordHash = attrPasswordHash;
			editBuff.setRequiredPasswordHash( natPasswordHash );

			UUID natPasswordResetUuid;
			if( ( attrPasswordResetUuid == null ) || ( attrPasswordResetUuid.length() <= 0 ) ) {
				natPasswordResetUuid = null;
			}
			else {
				natPasswordResetUuid = UUID.fromString( attrPasswordResetUuid );
			}
			editBuff.setOptionalPasswordResetUuid( natPasswordResetUuid );

			// Get the scope/container object

			CFLibXmlCoreContext parentContext = curContext.getPrevContext();
			Object scopeObj;
			if( parentContext != null ) {
				scopeObj = parentContext.getNamedValue( "Object" );
			}
			else {
				scopeObj = null;
			}

			// Lookup refDefDev by key name value attr
			if( ( attrDefDev != null ) && ( attrDefDev.length() > 0 ) ) {
				refDefDev = (IGiKbSecDeviceObj)schemaObj.getSecDeviceTableObj().readSecDeviceByNameIdx( editBuff.getOptionalDfltDevUserId(),
				attrDefDev );
				if( refDefDev == null ) {
					throw IYCFNullArgumentException.getService().getInstance( getClass(),
						S_ProcName,
						0,
						"Resolve DefDev reference named \"" + attrDefDev + "\" to table SecDevice" );
				}
			}
			else {
				refDefDev = null;
			}
			editBuff.setOptionalLookupDefDev( refDefDev );

			GiKbSaxLoader.LoaderBehaviourEnum loaderBehaviour = saxLoader.getSecUserLoaderBehaviour();
			IGiKbSecUserEditObj editSecUser = null;
			IGiKbSecUserObj origSecUser = (IGiKbSecUserObj)schemaObj.getSecUserTableObj().readSecUserByULoginIdx( editBuff.getRequiredLoginId() );
			if( origSecUser == null ) {
				editSecUser = editBuff;
			}
			else {
				switch( loaderBehaviour ) {
					case Insert:
						break;
					case Update:
						editSecUser = (IGiKbSecUserEditObj)origSecUser.beginEdit();
						editSecUser.setRequiredLoginId( editBuff.getRequiredLoginId() );
						editSecUser.setRequiredEMailAddress( editBuff.getRequiredEMailAddress() );
						editSecUser.setOptionalEMailConfirmUuid( editBuff.getOptionalEMailConfirmUuid() );
						editSecUser.setRequiredPasswordHash( editBuff.getRequiredPasswordHash() );
						editSecUser.setOptionalPasswordResetUuid( editBuff.getOptionalPasswordResetUuid() );
						editSecUser.setOptionalLookupDefDev( editBuff.getOptionalLookupDefDev() );
						break;
					case Replace:
						editSecUser = (IGiKbSecUserEditObj)origSecUser.beginEdit();
						editSecUser.deleteInstance();
						editSecUser = null;
						origSecUser = null;
						editSecUser = editBuff;
						break;
				}
			}

			if( editSecUser != null ) {
				if( origSecUser != null ) {
					editSecUser.update();
				}
				else {
					origSecUser = (IGiKbSecUserObj)editSecUser.create();
				}
				editSecUser = null;
			}

			curContext.putNamedValue( "Object", origSecUser );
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
