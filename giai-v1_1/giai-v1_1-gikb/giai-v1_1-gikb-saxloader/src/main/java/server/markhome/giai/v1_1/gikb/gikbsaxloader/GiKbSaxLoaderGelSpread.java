
// Description: Java 25 XML SAX Element Handler for GelSpread

/*
 *	server.markhome.giai.GiKb
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	server.markhome.giai.gikb - Guided Intelligence Architecture Implementation v1.1.42 GiKB - Guided Intelligence Knowledge Base
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *	
 *	Licensed under the GNU General Public License, Version 3.0 or later with classpath exception, or under a Commercial License
 *	purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal
 *	requirements for your product and tool development plans, arrange payment using Canadian legal currency transfer facilities,
 *	and receive your customized Commercial License granting permission to extend and enhance the GNU GPL 3.0 or later licensed
 *	code base that comprises the Guided Intelligence Knowledge Base definition and implementation.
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
