
// Description: Java 25 XML SAX Element Handler for SecUserEMConf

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
 *	SecureSaxLoaderSecUserEMConfParse XML SAX Element Handler implementation
 *	for SecUserEMConf.
 */
public class SecureSaxLoaderSecUserEMConf
	extends CFLibXmlCoreElementHandler
{
	public SecureSaxLoaderSecUserEMConf( SecureSaxLoader saxLoader ) {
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
		ISecureSecUserEMConfObj origBuff = null;
		ISecureSecUserEMConfEditObj editBuff = null;
		// Common XML Attributes
		String attrId = null;
		// SecUserEMConf Attributes
		String attrConfirmEMailAddr = null;
		String attrEMailSentStamp = null;
		String attrEMConfirmationUuid6 = null;
		String attrNewAccount = null;
		// SecUserEMConf References
		ISecureSecUserObj refUser = null;
		// Attribute Extraction
		String attrLocalName;
		int numAttrs;
		int idxAttr;
		final String S_LocalName = "LocalName";
		try {
			assert qName.equals( "SecUserEMConf" );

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
			origBuff = (ISecureSecUserEMConfObj)schemaObj.getSecUserEMConfTableObj().newInstance();
			editBuff = (ISecureSecUserEMConfEditObj)origBuff.beginEdit();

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
				else if( attrLocalName.equals( "ConfirmEMailAddr" ) ) {
					if( attrConfirmEMailAddr != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrConfirmEMailAddr = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "EMailSentStamp" ) ) {
					if( attrEMailSentStamp != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrEMailSentStamp = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "EMConfirmationUuid6" ) ) {
					if( attrEMConfirmationUuid6 != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrEMConfirmationUuid6 = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "NewAccount" ) ) {
					if( attrNewAccount != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrNewAccount = attrs.getValue( idxAttr );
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
			if( attrConfirmEMailAddr == null ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"ConfirmEMailAddr" );
			}
			if( ( attrEMailSentStamp == null ) || ( attrEMailSentStamp.length() <= 0 ) ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"EMailSentStamp" );
			}
			if( ( attrEMConfirmationUuid6 == null ) || ( attrEMConfirmationUuid6.length() <= 0 ) ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"EMConfirmationUuid6" );
			}
			if( ( attrNewAccount == null ) || ( attrNewAccount.length() <= 0 ) ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"NewAccount" );
			}

			// Save named attributes to context
			CFLibXmlCoreContext curContext = getParser().getCurContext();
			curContext.putNamedValue( "Id", attrId );
			curContext.putNamedValue( "ConfirmEMailAddr", attrConfirmEMailAddr );
			curContext.putNamedValue( "EMailSentStamp", attrEMailSentStamp );
			curContext.putNamedValue( "EMConfirmationUuid6", attrEMConfirmationUuid6 );
			curContext.putNamedValue( "NewAccount", attrNewAccount );

			// Convert string attributes to native Java types
			// and apply the converted attributes to the editBuff.

			Integer natId;
			if( ( attrId != null ) && ( attrId.length() > 0 ) ) {
				natId = Integer.valueOf( Integer.parseInt( attrId ) );
			}
			else {
				natId = null;
			}
			String natConfirmEMailAddr = attrConfirmEMailAddr;
			editBuff.setRequiredConfirmEMailAddr( natConfirmEMailAddr );

			LocalDateTime natEMailSentStamp;
			try {
				natEMailSentStamp = CFLibXmlUtil.parseTimestamp( attrEMailSentStamp );
			}
			catch( RuntimeException e ) {
				throw IYCFInvalidArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"EMailSentStamp",
					e );
			}
			editBuff.setRequiredEMailSentStamp( natEMailSentStamp );

			CFLibUuid6 natEMConfirmationUuid6;
			try {
				natEMConfirmationUuid6 = CFLibUuid6.fromString( attrEMConfirmationUuid6 );
			}
			catch( RuntimeException e ) {
				throw IYCFInvalidArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"EMConfirmationUuid6",
					e );
			}
			editBuff.setRequiredEMConfirmationUuid6( natEMConfirmationUuid6 );

			boolean natNewAccount;
			if( attrNewAccount.equals( "true" ) || attrNewAccount.equals( "yes" ) || attrNewAccount.equals( "1" ) ) {
				natNewAccount = true;
			}
			else if( attrNewAccount.equals( "false" ) || attrNewAccount.equals( "no" ) || attrNewAccount.equals( "0" ) ) {
				natNewAccount = false;
			}
			else {
				throw IYCFUsageException.getService().getInstance( getClass(),
					S_ProcName,
					String.format(Inz.x("cflib.xml.CFLibXmlUtil.XmlBooleanInvalid"), "NewAccount", attrNewAccount),
					String.format(Inz.s("cflib.xml.CFLibXmlUtil.XmlBooleanInvalid"), "NewAccount", attrNewAccount));
			}
			editBuff.setRequiredNewAccount( natNewAccount );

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
			else if( scopeObj instanceof ISecureSecUserObj ) {
				refUser = (ISecureSecUserObj) scopeObj;
				editBuff.setRequiredContainerUser( refUser );
			}
			else {
				throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
					S_ProcName,
					"scopeObj",
					scopeObj,
					"ISecureSecUserObj" );
			}

			SecureSaxLoader.LoaderBehaviourEnum loaderBehaviour = saxLoader.getSecUserEMConfLoaderBehaviour();
			ISecureSecUserEMConfEditObj editSecUserEMConf = null;
			ISecureSecUserEMConfObj origSecUserEMConf = (ISecureSecUserEMConfObj)schemaObj.getSecUserEMConfTableObj().readSecUserEMConfByUUuid6Idx( editBuff.getRequiredEMConfirmationUuid6() );
			if( origSecUserEMConf == null ) {
				editSecUserEMConf = editBuff;
			}
			else {
				switch( loaderBehaviour ) {
					case Insert:
						break;
					case Update:
						editSecUserEMConf = (ISecureSecUserEMConfEditObj)origSecUserEMConf.beginEdit();
						editSecUserEMConf.setRequiredConfirmEMailAddr( editBuff.getRequiredConfirmEMailAddr() );
						editSecUserEMConf.setRequiredEMailSentStamp( editBuff.getRequiredEMailSentStamp() );
						editSecUserEMConf.setRequiredEMConfirmationUuid6( editBuff.getRequiredEMConfirmationUuid6() );
						editSecUserEMConf.setRequiredNewAccount( editBuff.getRequiredNewAccount() );
						break;
					case Replace:
						editSecUserEMConf = (ISecureSecUserEMConfEditObj)origSecUserEMConf.beginEdit();
						editSecUserEMConf.deleteInstance();
						editSecUserEMConf = null;
						origSecUserEMConf = null;
						editSecUserEMConf = editBuff;
						break;
				}
			}

			if( editSecUserEMConf != null ) {
				if( origSecUserEMConf != null ) {
					editSecUserEMConf.update();
				}
				else {
					origSecUserEMConf = (ISecureSecUserEMConfObj)editSecUserEMConf.create();
				}
				editSecUserEMConf = null;
			}

			curContext.putNamedValue( "Object", origSecUserEMConf );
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
