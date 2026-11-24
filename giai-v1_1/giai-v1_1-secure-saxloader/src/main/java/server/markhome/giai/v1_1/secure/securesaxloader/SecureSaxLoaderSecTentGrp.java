
// Description: Java 25 XML SAX Element Handler for SecTentGrp

/*
 *	server.markhome.giai.Secure
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation 1.1 Secure - Security Services
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow mark.sobkow@gmail.com
 *	
 *	These files are part of Guided Intelligence Architecture Implementation Security Services.
 *	
 *	Licensed under the Apache License, Version 2.0 (the "License"); you may not use this
 *	file except in compliance with the License.  You may obtain a copy of the License at
 *	
 *	http://www.apache.org/licenses/LICENSE-2.0
 *	
 *	Yorkton Code Fractal Security Services is distributed in the hope that it will be useful,
 *	but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY
 *	or FITNESS FOR A PARTICULAR PURPOSE express or implied unless required by
 *	Canadian Software Standards or International Law or Treaties.
 *	
 *	See the License for the specific language governing permissions and limitations under
 *	the License.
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
import server.markhome.giai.v1_1.secure.secureobj.*;

/*
 *	SecureSaxLoaderSecTentGrpParse XML SAX Element Handler implementation
 *	for SecTentGrp.
 */
public class SecureSaxLoaderSecTentGrp
	extends CFLibXmlCoreElementHandler
{
	public SecureSaxLoaderSecTentGrp( SecureSaxLoader saxLoader ) {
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
		ISecureSecTentGrpObj origBuff = null;
		ISecureSecTentGrpEditObj editBuff = null;
		// Common XML Attributes
		String attrId = null;
		// SecTentGrp Attributes
		// SecTentGrp References
		ISecureTenantObj refTenant = null;
		ISecureSecSysGrpObj refSysGrp = null;
		// Attribute Extraction
		String attrLocalName;
		int numAttrs;
		int idxAttr;
		final String S_LocalName = "LocalName";
		try {
			assert qName.equals( "SecTentGrp" );

			SecureSaxLoader saxLoader = (SecureSaxLoader)getParser();
			if( saxLoader == null ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"getParser()" );
			}

			ISecureSchemaObj schemaObj = saxLoader.getSchemaObj();
			if( schemaObj == null ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"getParser().getSchemaObj()" );
			}

			// Instantiate an edit buffer for the parsed information
			origBuff = (ISecureSecTentGrpObj)schemaObj.getSecTentGrpTableObj().newInstance();
			editBuff = (ISecureSecTentGrpEditObj)origBuff.beginEdit();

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

			// Save named attributes to context
			CFLibXmlCoreContext curContext = getParser().getCurContext();
			curContext.putNamedValue( "Id", attrId );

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
			else if( scopeObj instanceof ISecureSecSysGrpObj ) {
				refSysGrp = (ISecureSecSysGrpObj) scopeObj;
				editBuff.setRequiredContainerSysGrp( refSysGrp );
				refTenant = (ISecureTenantObj)editBuff.getRequiredOwnerTenant();
			}
			else {
				throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
					S_ProcName,
					"scopeObj",
					scopeObj,
					"ISecureSecSysGrpObj" );
			}

			// Resolve and apply Owner reference

			if( refTenant == null ) {
				if( scopeObj instanceof ISecureTenantObj ) {
					refTenant = (ISecureTenantObj) scopeObj;
					editBuff.setRequiredOwnerTenant( refTenant );
				}
				else {
					throw IYCFNullArgumentException.getService().getInstance( getClass(),
						S_ProcName,
						0,
						"Owner<Tenant>" );
				}
			}

			SecureSaxLoader.LoaderBehaviourEnum loaderBehaviour = saxLoader.getSecTentGrpLoaderBehaviour();
			ISecureSecTentGrpEditObj editSecTentGrp = null;
			ISecureSecTentGrpObj origSecTentGrp = (ISecureSecTentGrpObj)schemaObj.getSecTentGrpTableObj().readSecTentGrpByUNameIdx( refTenant.getRequiredId(),
			refSysGrp.getRequiredName() );
			if( origSecTentGrp == null ) {
				editSecTentGrp = editBuff;
			}
			else {
				switch( loaderBehaviour ) {
					case Insert:
						break;
					case Update:
						editSecTentGrp = (ISecureSecTentGrpEditObj)origSecTentGrp.beginEdit();
						break;
					case Replace:
						editSecTentGrp = (ISecureSecTentGrpEditObj)origSecTentGrp.beginEdit();
						editSecTentGrp.deleteInstance();
						editSecTentGrp = null;
						origSecTentGrp = null;
						editSecTentGrp = editBuff;
						break;
				}
			}

			if( editSecTentGrp != null ) {
				if( origSecTentGrp != null ) {
					editSecTentGrp.update();
				}
				else {
					origSecTentGrp = (ISecureSecTentGrpObj)editSecTentGrp.create();
				}
				editSecTentGrp = null;
			}

			curContext.putNamedValue( "Object", origSecTentGrp );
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
