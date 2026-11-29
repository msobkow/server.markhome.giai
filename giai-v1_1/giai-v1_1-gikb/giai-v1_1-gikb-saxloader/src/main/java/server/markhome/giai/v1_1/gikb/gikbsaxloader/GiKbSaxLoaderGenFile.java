
// Description: Java 25 XML SAX Element Handler for GenFile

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
 *	GiKbSaxLoaderGenFileParse XML SAX Element Handler implementation
 *	for GenFile.
 */
public class GiKbSaxLoaderGenFile
	extends CFLibXmlCoreElementHandler
{
	public GiKbSaxLoaderGenFile( GiKbSaxLoader saxLoader ) {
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
		IGiKbGenFileObj origBuff = null;
		IGiKbGenFileEditObj editBuff = null;
		// Common XML Attributes
		String attrId = null;
		// GenItem Attributes
		String attrName = null;
		String attrGelExecutableTenantId = null;
		String attrGelExecutableGelCacheId = null;
		String attrGelExecutableId = null;
		String attrRuleType = null;
		String attrToolSet = null;
		String attrScopeDef = null;
		String attrGenDef = null;
		// GenItem References
		IGiKbTenantObj refTenant = null;
		IGiKbRuleCartObj refCartridge = null;
		IGiKbRuleTypeObj refRuleType = null;
		IGiKbToolSetObj refToolSet = null;
		IGiKbDefClassObj refScopeDef = null;
		IGiKbDefClassObj refGenDef = null;
		IGiKbGenItemObj refProbe = null;
		// GenRule Attributes
		String attrDefinedNear = null;
		String attrBody = null;
		String attrBodyTenantId = null;
		String attrBodyGelCacheId = null;
		String attrBodyGelId = null;
		// GenRule References
		// GenFile Attributes
		String attrGenerateOnce = null;
		String attrSourceBundle = null;
		String attrSourceBundleTenantId = null;
		String attrSourceBundleGelCacheId = null;
		String attrSourceBundleGelId = null;
		String attrModuleName = null;
		String attrModuleNameTenantId = null;
		String attrModuleNameGelCacheId = null;
		String attrModuleNameGelId = null;
		String attrBasePackageName = null;
		String attrBasePackageTenantId = null;
		String attrBasePackageGelCacheId = null;
		String attrBasePackageGelId = null;
		String attrSubPackageName = null;
		String attrSubPackageTenantId = null;
		String attrSubPackageGelCacheId = null;
		String attrSubPackageGelId = null;
		String attrExpansionClassName = null;
		String attrExpansionClassNameTenantId = null;
		String attrExpansionClassNameGelCacheId = null;
		String attrExpansionClassNameGelId = null;
		String attrExpansionKeyName = null;
		String attrExpansionKeyNameTenantId = null;
		String attrExpansionKeyNameGelCacheId = null;
		String attrExpansionKeyNameGelId = null;
		String attrExpansionFileName = null;
		String attrExpansionFileNameTenantId = null;
		String attrExpansionFileNameGelCacheId = null;
		String attrExpansionFileNameGelId = null;
		// GenFile References
		// Attribute Extraction
		String attrLocalName;
		int numAttrs;
		int idxAttr;
		final String S_LocalName = "LocalName";
		try {
			assert qName.equals( "GenFile" );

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
			origBuff = (IGiKbGenFileObj)schemaObj.getGenFileTableObj().newInstance();
			editBuff = (IGiKbGenFileEditObj)origBuff.beginEdit();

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
				else if( attrLocalName.equals( "GelExecutableTenantId" ) ) {
					if( attrGelExecutableTenantId != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrGelExecutableTenantId = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "GelExecutableGelCacheId" ) ) {
					if( attrGelExecutableGelCacheId != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrGelExecutableGelCacheId = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "GelExecutableId" ) ) {
					if( attrGelExecutableId != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrGelExecutableId = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "RuleType" ) ) {
					if( attrRuleType != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrRuleType = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "ToolSet" ) ) {
					if( attrToolSet != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrToolSet = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "ScopeDef" ) ) {
					if( attrScopeDef != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrScopeDef = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "GenDef" ) ) {
					if( attrGenDef != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrGenDef = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "DefinedNear" ) ) {
					if( attrDefinedNear != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrDefinedNear = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "Body" ) ) {
					if( attrBody != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrBody = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "BodyTenantId" ) ) {
					if( attrBodyTenantId != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrBodyTenantId = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "BodyGelCacheId" ) ) {
					if( attrBodyGelCacheId != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrBodyGelCacheId = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "BodyGelId" ) ) {
					if( attrBodyGelId != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrBodyGelId = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "GenerateOnce" ) ) {
					if( attrGenerateOnce != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrGenerateOnce = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "SourceBundle" ) ) {
					if( attrSourceBundle != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrSourceBundle = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "SourceBundleTenantId" ) ) {
					if( attrSourceBundleTenantId != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrSourceBundleTenantId = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "SourceBundleGelCacheId" ) ) {
					if( attrSourceBundleGelCacheId != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrSourceBundleGelCacheId = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "SourceBundleGelId" ) ) {
					if( attrSourceBundleGelId != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrSourceBundleGelId = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "ModuleName" ) ) {
					if( attrModuleName != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrModuleName = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "ModuleNameTenantId" ) ) {
					if( attrModuleNameTenantId != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrModuleNameTenantId = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "ModuleNameGelCacheId" ) ) {
					if( attrModuleNameGelCacheId != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrModuleNameGelCacheId = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "ModuleNameGelId" ) ) {
					if( attrModuleNameGelId != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrModuleNameGelId = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "BasePackageName" ) ) {
					if( attrBasePackageName != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrBasePackageName = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "BasePackageTenantId" ) ) {
					if( attrBasePackageTenantId != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrBasePackageTenantId = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "BasePackageGelCacheId" ) ) {
					if( attrBasePackageGelCacheId != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrBasePackageGelCacheId = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "BasePackageGelId" ) ) {
					if( attrBasePackageGelId != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrBasePackageGelId = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "SubPackageName" ) ) {
					if( attrSubPackageName != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrSubPackageName = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "SubPackageTenantId" ) ) {
					if( attrSubPackageTenantId != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrSubPackageTenantId = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "SubPackageGelCacheId" ) ) {
					if( attrSubPackageGelCacheId != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrSubPackageGelCacheId = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "SubPackageGelId" ) ) {
					if( attrSubPackageGelId != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrSubPackageGelId = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "ExpansionClassName" ) ) {
					if( attrExpansionClassName != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrExpansionClassName = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "ExpansionClassNameTenantId" ) ) {
					if( attrExpansionClassNameTenantId != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrExpansionClassNameTenantId = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "ExpansionClassNameGelCacheId" ) ) {
					if( attrExpansionClassNameGelCacheId != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrExpansionClassNameGelCacheId = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "ExpansionClassNameGelId" ) ) {
					if( attrExpansionClassNameGelId != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrExpansionClassNameGelId = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "ExpansionKeyName" ) ) {
					if( attrExpansionKeyName != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrExpansionKeyName = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "ExpansionKeyNameTenantId" ) ) {
					if( attrExpansionKeyNameTenantId != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrExpansionKeyNameTenantId = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "ExpansionKeyNameGelCacheId" ) ) {
					if( attrExpansionKeyNameGelCacheId != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrExpansionKeyNameGelCacheId = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "ExpansionKeyNameGelId" ) ) {
					if( attrExpansionKeyNameGelId != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrExpansionKeyNameGelId = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "ExpansionFileName" ) ) {
					if( attrExpansionFileName != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrExpansionFileName = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "ExpansionFileNameTenantId" ) ) {
					if( attrExpansionFileNameTenantId != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrExpansionFileNameTenantId = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "ExpansionFileNameGelCacheId" ) ) {
					if( attrExpansionFileNameGelCacheId != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrExpansionFileNameGelCacheId = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "ExpansionFileNameGelId" ) ) {
					if( attrExpansionFileNameGelId != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrExpansionFileNameGelId = attrs.getValue( idxAttr );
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
			if( ( attrRuleType == null ) || ( attrRuleType.length() <= 0 ) ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"RuleType" );
			}
			if( ( attrToolSet == null ) || ( attrToolSet.length() <= 0 ) ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"ToolSet" );
			}
			if( ( attrGenDef == null ) || ( attrGenDef.length() <= 0 ) ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"GenDef" );
			}
			if( attrDefinedNear == null ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"DefinedNear" );
			}
			if( attrBody == null ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"Body" );
			}

			// Save named attributes to context
			CFLibXmlCoreContext curContext = getParser().getCurContext();
			curContext.putNamedValue( "Id", attrId );
			curContext.putNamedValue( "Name", attrName );
			curContext.putNamedValue( "GelExecutableTenantId", attrGelExecutableTenantId );
			curContext.putNamedValue( "GelExecutableGelCacheId", attrGelExecutableGelCacheId );
			curContext.putNamedValue( "GelExecutableId", attrGelExecutableId );
			curContext.putNamedValue( "RuleType", attrRuleType );
			curContext.putNamedValue( "ToolSet", attrToolSet );
			curContext.putNamedValue( "ScopeDef", attrScopeDef );
			curContext.putNamedValue( "GenDef", attrGenDef );
			curContext.putNamedValue( "DefinedNear", attrDefinedNear );
			curContext.putNamedValue( "Body", attrBody );
			curContext.putNamedValue( "BodyTenantId", attrBodyTenantId );
			curContext.putNamedValue( "BodyGelCacheId", attrBodyGelCacheId );
			curContext.putNamedValue( "BodyGelId", attrBodyGelId );
			curContext.putNamedValue( "GenerateOnce", attrGenerateOnce );
			curContext.putNamedValue( "SourceBundle", attrSourceBundle );
			curContext.putNamedValue( "SourceBundleTenantId", attrSourceBundleTenantId );
			curContext.putNamedValue( "SourceBundleGelCacheId", attrSourceBundleGelCacheId );
			curContext.putNamedValue( "SourceBundleGelId", attrSourceBundleGelId );
			curContext.putNamedValue( "ModuleName", attrModuleName );
			curContext.putNamedValue( "ModuleNameTenantId", attrModuleNameTenantId );
			curContext.putNamedValue( "ModuleNameGelCacheId", attrModuleNameGelCacheId );
			curContext.putNamedValue( "ModuleNameGelId", attrModuleNameGelId );
			curContext.putNamedValue( "BasePackageName", attrBasePackageName );
			curContext.putNamedValue( "BasePackageTenantId", attrBasePackageTenantId );
			curContext.putNamedValue( "BasePackageGelCacheId", attrBasePackageGelCacheId );
			curContext.putNamedValue( "BasePackageGelId", attrBasePackageGelId );
			curContext.putNamedValue( "SubPackageName", attrSubPackageName );
			curContext.putNamedValue( "SubPackageTenantId", attrSubPackageTenantId );
			curContext.putNamedValue( "SubPackageGelCacheId", attrSubPackageGelCacheId );
			curContext.putNamedValue( "SubPackageGelId", attrSubPackageGelId );
			curContext.putNamedValue( "ExpansionClassName", attrExpansionClassName );
			curContext.putNamedValue( "ExpansionClassNameTenantId", attrExpansionClassNameTenantId );
			curContext.putNamedValue( "ExpansionClassNameGelCacheId", attrExpansionClassNameGelCacheId );
			curContext.putNamedValue( "ExpansionClassNameGelId", attrExpansionClassNameGelId );
			curContext.putNamedValue( "ExpansionKeyName", attrExpansionKeyName );
			curContext.putNamedValue( "ExpansionKeyNameTenantId", attrExpansionKeyNameTenantId );
			curContext.putNamedValue( "ExpansionKeyNameGelCacheId", attrExpansionKeyNameGelCacheId );
			curContext.putNamedValue( "ExpansionKeyNameGelId", attrExpansionKeyNameGelId );
			curContext.putNamedValue( "ExpansionFileName", attrExpansionFileName );
			curContext.putNamedValue( "ExpansionFileNameTenantId", attrExpansionFileNameTenantId );
			curContext.putNamedValue( "ExpansionFileNameGelCacheId", attrExpansionFileNameGelCacheId );
			curContext.putNamedValue( "ExpansionFileNameGelId", attrExpansionFileNameGelId );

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

			Long natGelExecutableTenantId;
			if( ( attrGelExecutableTenantId == null ) || ( attrGelExecutableTenantId.length() <= 0 ) ) {
				natGelExecutableTenantId = null;
			}
			else {
				natGelExecutableTenantId = Long.valueOf( Long.parseLong( attrGelExecutableTenantId ) );
			}
			editBuff.setOptionalGelExecutableTenantId( natGelExecutableTenantId );

			Long natGelExecutableGelCacheId;
			if( ( attrGelExecutableGelCacheId == null ) || ( attrGelExecutableGelCacheId.length() <= 0 ) ) {
				natGelExecutableGelCacheId = null;
			}
			else {
				natGelExecutableGelCacheId = Long.valueOf( Long.parseLong( attrGelExecutableGelCacheId ) );
			}
			editBuff.setOptionalGelExecutableGelCacheId( natGelExecutableGelCacheId );

			Long natGelExecutableId;
			if( ( attrGelExecutableId == null ) || ( attrGelExecutableId.length() <= 0 ) ) {
				natGelExecutableId = null;
			}
			else {
				natGelExecutableId = Long.valueOf( Long.parseLong( attrGelExecutableId ) );
			}
			editBuff.setOptionalGelExecutableId( natGelExecutableId );

			String natDefinedNear = attrDefinedNear;
			editBuff.setRequiredDefinedNear( natDefinedNear );

			String natBody = attrBody;
			editBuff.setRequiredBody( natBody );

			Long natBodyTenantId;
			if( ( attrBodyTenantId == null ) || ( attrBodyTenantId.length() <= 0 ) ) {
				natBodyTenantId = null;
			}
			else {
				natBodyTenantId = Long.valueOf( Long.parseLong( attrBodyTenantId ) );
			}
			editBuff.setOptionalBodyTenantId( natBodyTenantId );

			Long natBodyGelCacheId;
			if( ( attrBodyGelCacheId == null ) || ( attrBodyGelCacheId.length() <= 0 ) ) {
				natBodyGelCacheId = null;
			}
			else {
				natBodyGelCacheId = Long.valueOf( Long.parseLong( attrBodyGelCacheId ) );
			}
			editBuff.setOptionalBodyGelCacheId( natBodyGelCacheId );

			Long natBodyGelId;
			if( ( attrBodyGelId == null ) || ( attrBodyGelId.length() <= 0 ) ) {
				natBodyGelId = null;
			}
			else {
				natBodyGelId = Long.valueOf( Long.parseLong( attrBodyGelId ) );
			}
			editBuff.setOptionalBodyGelId( natBodyGelId );

			String natGenerateOnce = attrGenerateOnce;
			editBuff.setOptionalGenerateOnce( natGenerateOnce );

			String natSourceBundle = attrSourceBundle;
			editBuff.setOptionalSourceBundle( natSourceBundle );

			Long natSourceBundleTenantId;
			if( ( attrSourceBundleTenantId == null ) || ( attrSourceBundleTenantId.length() <= 0 ) ) {
				natSourceBundleTenantId = null;
			}
			else {
				natSourceBundleTenantId = Long.valueOf( Long.parseLong( attrSourceBundleTenantId ) );
			}
			editBuff.setOptionalSourceBundleTenantId( natSourceBundleTenantId );

			Long natSourceBundleGelCacheId;
			if( ( attrSourceBundleGelCacheId == null ) || ( attrSourceBundleGelCacheId.length() <= 0 ) ) {
				natSourceBundleGelCacheId = null;
			}
			else {
				natSourceBundleGelCacheId = Long.valueOf( Long.parseLong( attrSourceBundleGelCacheId ) );
			}
			editBuff.setOptionalSourceBundleGelCacheId( natSourceBundleGelCacheId );

			Long natSourceBundleGelId;
			if( ( attrSourceBundleGelId == null ) || ( attrSourceBundleGelId.length() <= 0 ) ) {
				natSourceBundleGelId = null;
			}
			else {
				natSourceBundleGelId = Long.valueOf( Long.parseLong( attrSourceBundleGelId ) );
			}
			editBuff.setOptionalSourceBundleGelId( natSourceBundleGelId );

			String natModuleName = attrModuleName;
			editBuff.setOptionalModuleName( natModuleName );

			Long natModuleNameTenantId;
			if( ( attrModuleNameTenantId == null ) || ( attrModuleNameTenantId.length() <= 0 ) ) {
				natModuleNameTenantId = null;
			}
			else {
				natModuleNameTenantId = Long.valueOf( Long.parseLong( attrModuleNameTenantId ) );
			}
			editBuff.setOptionalModuleNameTenantId( natModuleNameTenantId );

			Long natModuleNameGelCacheId;
			if( ( attrModuleNameGelCacheId == null ) || ( attrModuleNameGelCacheId.length() <= 0 ) ) {
				natModuleNameGelCacheId = null;
			}
			else {
				natModuleNameGelCacheId = Long.valueOf( Long.parseLong( attrModuleNameGelCacheId ) );
			}
			editBuff.setOptionalModuleNameGelCacheId( natModuleNameGelCacheId );

			Long natModuleNameGelId;
			if( ( attrModuleNameGelId == null ) || ( attrModuleNameGelId.length() <= 0 ) ) {
				natModuleNameGelId = null;
			}
			else {
				natModuleNameGelId = Long.valueOf( Long.parseLong( attrModuleNameGelId ) );
			}
			editBuff.setOptionalModuleNameGelId( natModuleNameGelId );

			String natBasePackageName = attrBasePackageName;
			editBuff.setOptionalBasePackageName( natBasePackageName );

			Long natBasePackageTenantId;
			if( ( attrBasePackageTenantId == null ) || ( attrBasePackageTenantId.length() <= 0 ) ) {
				natBasePackageTenantId = null;
			}
			else {
				natBasePackageTenantId = Long.valueOf( Long.parseLong( attrBasePackageTenantId ) );
			}
			editBuff.setOptionalBasePackageTenantId( natBasePackageTenantId );

			Long natBasePackageGelCacheId;
			if( ( attrBasePackageGelCacheId == null ) || ( attrBasePackageGelCacheId.length() <= 0 ) ) {
				natBasePackageGelCacheId = null;
			}
			else {
				natBasePackageGelCacheId = Long.valueOf( Long.parseLong( attrBasePackageGelCacheId ) );
			}
			editBuff.setOptionalBasePackageGelCacheId( natBasePackageGelCacheId );

			Long natBasePackageGelId;
			if( ( attrBasePackageGelId == null ) || ( attrBasePackageGelId.length() <= 0 ) ) {
				natBasePackageGelId = null;
			}
			else {
				natBasePackageGelId = Long.valueOf( Long.parseLong( attrBasePackageGelId ) );
			}
			editBuff.setOptionalBasePackageGelId( natBasePackageGelId );

			String natSubPackageName = attrSubPackageName;
			editBuff.setOptionalSubPackageName( natSubPackageName );

			Long natSubPackageTenantId;
			if( ( attrSubPackageTenantId == null ) || ( attrSubPackageTenantId.length() <= 0 ) ) {
				natSubPackageTenantId = null;
			}
			else {
				natSubPackageTenantId = Long.valueOf( Long.parseLong( attrSubPackageTenantId ) );
			}
			editBuff.setOptionalSubPackageTenantId( natSubPackageTenantId );

			Long natSubPackageGelCacheId;
			if( ( attrSubPackageGelCacheId == null ) || ( attrSubPackageGelCacheId.length() <= 0 ) ) {
				natSubPackageGelCacheId = null;
			}
			else {
				natSubPackageGelCacheId = Long.valueOf( Long.parseLong( attrSubPackageGelCacheId ) );
			}
			editBuff.setOptionalSubPackageGelCacheId( natSubPackageGelCacheId );

			Long natSubPackageGelId;
			if( ( attrSubPackageGelId == null ) || ( attrSubPackageGelId.length() <= 0 ) ) {
				natSubPackageGelId = null;
			}
			else {
				natSubPackageGelId = Long.valueOf( Long.parseLong( attrSubPackageGelId ) );
			}
			editBuff.setOptionalSubPackageGelId( natSubPackageGelId );

			String natExpansionClassName = attrExpansionClassName;
			editBuff.setOptionalExpansionClassName( natExpansionClassName );

			Long natExpansionClassNameTenantId;
			if( ( attrExpansionClassNameTenantId == null ) || ( attrExpansionClassNameTenantId.length() <= 0 ) ) {
				natExpansionClassNameTenantId = null;
			}
			else {
				natExpansionClassNameTenantId = Long.valueOf( Long.parseLong( attrExpansionClassNameTenantId ) );
			}
			editBuff.setOptionalExpansionClassNameTenantId( natExpansionClassNameTenantId );

			Long natExpansionClassNameGelCacheId;
			if( ( attrExpansionClassNameGelCacheId == null ) || ( attrExpansionClassNameGelCacheId.length() <= 0 ) ) {
				natExpansionClassNameGelCacheId = null;
			}
			else {
				natExpansionClassNameGelCacheId = Long.valueOf( Long.parseLong( attrExpansionClassNameGelCacheId ) );
			}
			editBuff.setOptionalExpansionClassNameGelCacheId( natExpansionClassNameGelCacheId );

			Long natExpansionClassNameGelId;
			if( ( attrExpansionClassNameGelId == null ) || ( attrExpansionClassNameGelId.length() <= 0 ) ) {
				natExpansionClassNameGelId = null;
			}
			else {
				natExpansionClassNameGelId = Long.valueOf( Long.parseLong( attrExpansionClassNameGelId ) );
			}
			editBuff.setOptionalExpansionClassNameGelId( natExpansionClassNameGelId );

			String natExpansionKeyName = attrExpansionKeyName;
			editBuff.setOptionalExpansionKeyName( natExpansionKeyName );

			Long natExpansionKeyNameTenantId;
			if( ( attrExpansionKeyNameTenantId == null ) || ( attrExpansionKeyNameTenantId.length() <= 0 ) ) {
				natExpansionKeyNameTenantId = null;
			}
			else {
				natExpansionKeyNameTenantId = Long.valueOf( Long.parseLong( attrExpansionKeyNameTenantId ) );
			}
			editBuff.setOptionalExpansionKeyNameTenantId( natExpansionKeyNameTenantId );

			Long natExpansionKeyNameGelCacheId;
			if( ( attrExpansionKeyNameGelCacheId == null ) || ( attrExpansionKeyNameGelCacheId.length() <= 0 ) ) {
				natExpansionKeyNameGelCacheId = null;
			}
			else {
				natExpansionKeyNameGelCacheId = Long.valueOf( Long.parseLong( attrExpansionKeyNameGelCacheId ) );
			}
			editBuff.setOptionalExpansionKeyNameGelCacheId( natExpansionKeyNameGelCacheId );

			Long natExpansionKeyNameGelId;
			if( ( attrExpansionKeyNameGelId == null ) || ( attrExpansionKeyNameGelId.length() <= 0 ) ) {
				natExpansionKeyNameGelId = null;
			}
			else {
				natExpansionKeyNameGelId = Long.valueOf( Long.parseLong( attrExpansionKeyNameGelId ) );
			}
			editBuff.setOptionalExpansionKeyNameGelId( natExpansionKeyNameGelId );

			String natExpansionFileName = attrExpansionFileName;
			editBuff.setOptionalExpansionFileName( natExpansionFileName );

			Long natExpansionFileNameTenantId;
			if( ( attrExpansionFileNameTenantId == null ) || ( attrExpansionFileNameTenantId.length() <= 0 ) ) {
				natExpansionFileNameTenantId = null;
			}
			else {
				natExpansionFileNameTenantId = Long.valueOf( Long.parseLong( attrExpansionFileNameTenantId ) );
			}
			editBuff.setOptionalExpansionFileNameTenantId( natExpansionFileNameTenantId );

			Long natExpansionFileNameGelCacheId;
			if( ( attrExpansionFileNameGelCacheId == null ) || ( attrExpansionFileNameGelCacheId.length() <= 0 ) ) {
				natExpansionFileNameGelCacheId = null;
			}
			else {
				natExpansionFileNameGelCacheId = Long.valueOf( Long.parseLong( attrExpansionFileNameGelCacheId ) );
			}
			editBuff.setOptionalExpansionFileNameGelCacheId( natExpansionFileNameGelCacheId );

			Long natExpansionFileNameGelId;
			if( ( attrExpansionFileNameGelId == null ) || ( attrExpansionFileNameGelId.length() <= 0 ) ) {
				natExpansionFileNameGelId = null;
			}
			else {
				natExpansionFileNameGelId = Long.valueOf( Long.parseLong( attrExpansionFileNameGelId ) );
			}
			editBuff.setOptionalExpansionFileNameGelId( natExpansionFileNameGelId );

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
			else if( scopeObj instanceof IGiKbRuleCartObj ) {
				refCartridge = (IGiKbRuleCartObj) scopeObj;
				editBuff.setRequiredContainerCartridge( refCartridge );
				refTenant = (IGiKbTenantObj)editBuff.getRequiredOwnerTenant();
			}
			else {
				throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
					S_ProcName,
					"scopeObj",
					scopeObj,
					"IGiKbRuleCartObj" );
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

			// Lookup refRuleType by key name value attr
			if( ( attrRuleType != null ) && ( attrRuleType.length() > 0 ) ) {
				refRuleType = (IGiKbRuleTypeObj)schemaObj.getRuleTypeTableObj().readRuleTypeByNameIdx( attrRuleType );
				if( refRuleType == null ) {
					throw IYCFNullArgumentException.getService().getInstance( getClass(),
						S_ProcName,
						0,
						"Resolve RuleType reference named \"" + attrRuleType + "\" to table RuleType" );
				}
			}
			else {
				refRuleType = null;
			}
			editBuff.setRequiredLookupRuleType( refRuleType );

			// Lookup refToolSet by key name value attr
			if( ( attrToolSet != null ) && ( attrToolSet.length() > 0 ) ) {
				refToolSet = (IGiKbToolSetObj)schemaObj.getToolSetTableObj().readToolSetByNameIdx( attrToolSet );
				if( refToolSet == null ) {
					throw IYCFNullArgumentException.getService().getInstance( getClass(),
						S_ProcName,
						0,
						"Resolve ToolSet reference named \"" + attrToolSet + "\" to table ToolSet" );
				}
			}
			else {
				refToolSet = null;
			}
			editBuff.setRequiredLookupToolSet( refToolSet );

			// Lookup refScopeDef by key name value attr
			if( ( attrScopeDef != null ) && ( attrScopeDef.length() > 0 ) ) {
				refScopeDef = (IGiKbDefClassObj)schemaObj.getDefClassTableObj().readDefClassByNameIdx( attrScopeDef );
				if( refScopeDef == null ) {
					throw IYCFNullArgumentException.getService().getInstance( getClass(),
						S_ProcName,
						0,
						"Resolve ScopeDef reference named \"" + attrScopeDef + "\" to table DefClass" );
				}
			}
			else {
				refScopeDef = null;
			}
			editBuff.setOptionalLookupScopeDef( refScopeDef );

			// Lookup refGenDef by key name value attr
			if( ( attrGenDef != null ) && ( attrGenDef.length() > 0 ) ) {
				refGenDef = (IGiKbDefClassObj)schemaObj.getDefClassTableObj().readDefClassByNameIdx( attrGenDef );
				if( refGenDef == null ) {
					throw IYCFNullArgumentException.getService().getInstance( getClass(),
						S_ProcName,
						0,
						"Resolve GenDef reference named \"" + attrGenDef + "\" to table DefClass" );
				}
			}
			else {
				refGenDef = null;
			}
			editBuff.setRequiredLookupGenDef( refGenDef );

			IGiKbGenFileObj origGenFile;
			IGiKbGenFileEditObj editGenFile = editBuff;
			origGenFile = (IGiKbGenFileObj)editGenFile.create();
			editGenFile = null;

			curContext.putNamedValue( "Object", origGenFile );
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
