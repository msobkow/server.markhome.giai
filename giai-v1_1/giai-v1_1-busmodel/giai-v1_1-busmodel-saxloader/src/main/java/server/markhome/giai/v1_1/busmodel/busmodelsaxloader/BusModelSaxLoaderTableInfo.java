
// Description: Java 25 XML SAX Element Handler for TableInfo

/*
 *	server.markhome.giai.BusModel
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	server.markhome.giai.busmodel - Guided Intelligence Architecture Implementation v1.1.42 BusModel - Business Model
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *	
 *	Licensed under the GNU General Public License, Version 3.0 or later with classpath exception, or under a Commercial License
 *	purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal
 *	requirements for your product and tool development plans, arrange payment using Canadian legal currency transfer facilities,
 *	and receive your customized Commercial License granting permission to extend and enhance the GNU GPL 3.0 or later licensed
 *	code base that comprises the Guided Intelligence Business Model definition and implementation.
 *	
 *	In the event that you purchase a Commercial Development License, your License will be terminated if your organization distributes the application source
 *	code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or if you violate
 *	International or Canadian Legal Restrictions on Software Development and Deployment.
 *	
 *	In the event that you purchase a Commercial Distribution License, your License will be terminated if your oganization is rebranded, merged, or restructured.
 *	
 *	In the event that you purchase a Transferrable Commercial License, your License is only terminated if your organization develops or produces illegal software
 *	tools and technologies according to International Treaty Law, or Laws of the Country of Canada, in accordance with the legal restrictions on Canadian Application
 *	Source Code Development, Deployment, and Distribution.
 *	
 *	Any one of these Licenses comprises your organization's "License". You may not use these files nor derive variations of them except in compliance with the
 *	License or Commercial License applicable to the source code files in question.
 *	
 *	Samples of the Commercial License permission grants are available at the following URL.  You should also have received samples of the commercial licenses with
 *	this module of application code or configuration and driver data.
 *	
 *		https://msobkow.github.io/mark-stephen-sobkows-licenses/
 *		file:sample-giai-v1_1-ethical-development-license.txt
 *		file:sample-giai-v1_1-ethical-deployment-license.txt
 *		file:sample-giai-v1_1-ethical-distribution-license.txt
 *		file:sample-giai-v1_1-transferrable-ethical-license.txt
 *	
 *	but do not actually grant any permissions to your organization as they have not yet been negotiated for, paid for, or delivered to your organization; they are
 *	only examples of what permissions the Commercial Licenses grant.
 *	
 *	You may obtain a copy of the General Public License at:
 *	
 *		http://gnu.org/
 *	
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *	
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen Sobkow
 *	for a commercial license at mark.sobkow@gmail.com.
 *	
 *	SPDX-License-Identifier: GPL-3.0-or-later
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-development-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-deployment-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-distribution-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-transferrable-ethical-license
 */

package server.markhome.giai.v1_1.busmodel.busmodelsaxloader;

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
import server.markhome.giai.v1_1.fractal.gikb.*;
import server.markhome.giai.v1_1.busmodel.busmodel.*;
import server.markhome.giai.v1_1.secure.secureobj.*;
import server.markhome.giai.v1_1.internet.internetobj.*;
import server.markhome.giai.v1_1.fractal.gikbobj.*;
import server.markhome.giai.v1_1.busmodel.busmodelobj.*;

/*
 *	BusModelSaxLoaderTableInfoParse XML SAX Element Handler implementation
 *	for TableInfo.
 */
public class BusModelSaxLoaderTableInfo
	extends CFLibXmlCoreElementHandler
{
	public BusModelSaxLoaderTableInfo( BusModelSaxLoader saxLoader ) {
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
		IBusModelTableInfoObj origBuff = null;
		IBusModelTableInfoEditObj editBuff = null;
		// Common XML Attributes
		String attrId = null;
		// TableInfo Attributes
		String attrSchemaName = null;
		String attrTableName = null;
		String attrBackingClassCode = null;
		String attrRuntimeClassCode = null;
		String attrHasHistory = null;
		String attrIsMutable = null;
		String attrSecScopeName = null;
		String attrCodeVis = null;
		String attrSuperRef = null;
		// TableInfo References
		IBusModelTableInfoObj refSuperRef = null;
		// Attribute Extraction
		String attrLocalName;
		int numAttrs;
		int idxAttr;
		final String S_LocalName = "LocalName";
		try {
			assert qName.equals( "TableInfo" );

			BusModelSaxLoader saxLoader = (BusModelSaxLoader)getParser();
			if( saxLoader == null ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"getParser()" );
			}

			IBusModelSchemaObj schemaObj = saxLoader.getSchemaObj();
			if( schemaObj == null ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"getParser().getSchemaObj()" );
			}

			// Instantiate an edit buffer for the parsed information
			origBuff = (IBusModelTableInfoObj)schemaObj.getTableInfoTableObj().newInstance();
			editBuff = (IBusModelTableInfoEditObj)origBuff.beginEdit();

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
				else if( attrLocalName.equals( "SchemaName" ) ) {
					if( attrSchemaName != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrSchemaName = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "TableName" ) ) {
					if( attrTableName != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrTableName = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "BackingClassCode" ) ) {
					if( attrBackingClassCode != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrBackingClassCode = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "RuntimeClassCode" ) ) {
					if( attrRuntimeClassCode != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrRuntimeClassCode = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "HasHistory" ) ) {
					if( attrHasHistory != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrHasHistory = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "IsMutable" ) ) {
					if( attrIsMutable != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrIsMutable = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "SecScopeName" ) ) {
					if( attrSecScopeName != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrSecScopeName = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "CodeVis" ) ) {
					if( attrCodeVis != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrCodeVis = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "SuperRef" ) ) {
					if( attrSuperRef != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrSuperRef = attrs.getValue( idxAttr );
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
			if( attrSchemaName == null ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"SchemaName" );
			}
			if( attrTableName == null ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"TableName" );
			}
			if( ( attrBackingClassCode == null ) || ( attrBackingClassCode.length() <= 0 ) ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"BackingClassCode" );
			}
			if( ( attrRuntimeClassCode == null ) || ( attrRuntimeClassCode.length() <= 0 ) ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"RuntimeClassCode" );
			}
			if( ( attrHasHistory == null ) || ( attrHasHistory.length() <= 0 ) ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"HasHistory" );
			}
			if( ( attrIsMutable == null ) || ( attrIsMutable.length() <= 0 ) ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"IsMutable" );
			}
			if( attrSecScopeName == null ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"SecScopeName" );
			}
			if( attrCodeVis == null ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"CodeVis" );
			}

			// Save named attributes to context
			CFLibXmlCoreContext curContext = getParser().getCurContext();
			curContext.putNamedValue( "Id", attrId );
			curContext.putNamedValue( "SchemaName", attrSchemaName );
			curContext.putNamedValue( "TableName", attrTableName );
			curContext.putNamedValue( "BackingClassCode", attrBackingClassCode );
			curContext.putNamedValue( "RuntimeClassCode", attrRuntimeClassCode );
			curContext.putNamedValue( "HasHistory", attrHasHistory );
			curContext.putNamedValue( "IsMutable", attrIsMutable );
			curContext.putNamedValue( "SecScopeName", attrSecScopeName );
			curContext.putNamedValue( "CodeVis", attrCodeVis );
			curContext.putNamedValue( "SuperRef", attrSuperRef );

			// Convert string attributes to native Java types
			// and apply the converted attributes to the editBuff.

			Integer natId;
			if( ( attrId != null ) && ( attrId.length() > 0 ) ) {
				natId = Integer.valueOf( Integer.parseInt( attrId ) );
			}
			else {
				natId = null;
			}
			String natSchemaName = attrSchemaName;
			editBuff.setRequiredSchemaName( natSchemaName );

			String natTableName = attrTableName;
			editBuff.setRequiredTableName( natTableName );

			int natBackingClassCode = Integer.parseInt( attrBackingClassCode );
			editBuff.setRequiredBackingClassCode( natBackingClassCode );

			int natRuntimeClassCode = Integer.parseInt( attrRuntimeClassCode );
			editBuff.setRequiredRuntimeClassCode( natRuntimeClassCode );

			boolean natHasHistory;
			if( attrHasHistory.equals( "true" ) || attrHasHistory.equals( "yes" ) || attrHasHistory.equals( "1" ) ) {
				natHasHistory = true;
			}
			else if( attrHasHistory.equals( "false" ) || attrHasHistory.equals( "no" ) || attrHasHistory.equals( "0" ) ) {
				natHasHistory = false;
			}
			else {
				throw IYCFUsageException.getService().getInstance( getClass(),
					S_ProcName,
					String.format(Inz.x("cflib.xml.CFLibXmlUtil.XmlBooleanInvalid"), "HasHistory", attrHasHistory),
					String.format(Inz.s("cflib.xml.CFLibXmlUtil.XmlBooleanInvalid"), "HasHistory", attrHasHistory));
			}
			editBuff.setRequiredHasHistory( natHasHistory );

			boolean natIsMutable;
			if( attrIsMutable.equals( "true" ) || attrIsMutable.equals( "yes" ) || attrIsMutable.equals( "1" ) ) {
				natIsMutable = true;
			}
			else if( attrIsMutable.equals( "false" ) || attrIsMutable.equals( "no" ) || attrIsMutable.equals( "0" ) ) {
				natIsMutable = false;
			}
			else {
				throw IYCFUsageException.getService().getInstance( getClass(),
					S_ProcName,
					String.format(Inz.x("cflib.xml.CFLibXmlUtil.XmlBooleanInvalid"), "IsMutable", attrIsMutable),
					String.format(Inz.s("cflib.xml.CFLibXmlUtil.XmlBooleanInvalid"), "IsMutable", attrIsMutable));
			}
			editBuff.setRequiredIsMutable( natIsMutable );

			String natSecScopeName = attrSecScopeName;
			editBuff.setRequiredSecScopeName( natSecScopeName );

			String natCodeVis = attrCodeVis;
			editBuff.setRequiredCodeVis( natCodeVis );

			// Get the scope/container object

			CFLibXmlCoreContext parentContext = curContext.getPrevContext();
			Object scopeObj;
			if( parentContext != null ) {
				scopeObj = parentContext.getNamedValue( "Object" );
			}
			else {
				scopeObj = null;
			}

			// Lookup refSuperRef by key name value attr
			if( ( attrSuperRef != null ) && ( attrSuperRef.length() > 0 ) ) {
				refSuperRef = (IBusModelTableInfoObj)schemaObj.getTableInfoTableObj().readTableInfoByTableNameIdx( attrSuperRef );
				if( refSuperRef == null ) {
					throw IYCFNullArgumentException.getService().getInstance( getClass(),
						S_ProcName,
						0,
						"Resolve SuperRef reference named \"" + attrSuperRef + "\" to table TableInfo" );
				}
			}
			else {
				refSuperRef = null;
			}
			editBuff.setOptionalParentSuperRef( refSuperRef );

			BusModelSaxLoader.LoaderBehaviourEnum loaderBehaviour = saxLoader.getTableInfoLoaderBehaviour();
			IBusModelTableInfoEditObj editTableInfo = null;
			IBusModelTableInfoObj origTableInfo = (IBusModelTableInfoObj)schemaObj.getTableInfoTableObj().readTableInfoByTableNameIdx( editBuff.getRequiredTableName() );
			if( origTableInfo == null ) {
				editTableInfo = editBuff;
			}
			else {
				switch( loaderBehaviour ) {
					case Insert:
						break;
					case Update:
						editTableInfo = (IBusModelTableInfoEditObj)origTableInfo.beginEdit();
						editTableInfo.setRequiredSchemaName( editBuff.getRequiredSchemaName() );
						editTableInfo.setRequiredTableName( editBuff.getRequiredTableName() );
						editTableInfo.setRequiredBackingClassCode( editBuff.getRequiredBackingClassCode() );
						editTableInfo.setRequiredRuntimeClassCode( editBuff.getRequiredRuntimeClassCode() );
						editTableInfo.setRequiredHasHistory( editBuff.getRequiredHasHistory() );
						editTableInfo.setRequiredIsMutable( editBuff.getRequiredIsMutable() );
						editTableInfo.setRequiredSecScopeName( editBuff.getRequiredSecScopeName() );
						editTableInfo.setRequiredCodeVis( editBuff.getRequiredCodeVis() );
						editTableInfo.setOptionalParentSuperRef( editBuff.getOptionalParentSuperRef() );
						break;
					case Replace:
						editTableInfo = (IBusModelTableInfoEditObj)origTableInfo.beginEdit();
						editTableInfo.deleteInstance();
						editTableInfo = null;
						origTableInfo = null;
						editTableInfo = editBuff;
						break;
				}
			}

			if( editTableInfo != null ) {
				if( origTableInfo != null ) {
					editTableInfo.update();
				}
				else {
					origTableInfo = (IBusModelTableInfoObj)editTableInfo.create();
				}
				editTableInfo = null;
			}

			curContext.putNamedValue( "Object", origTableInfo );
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
