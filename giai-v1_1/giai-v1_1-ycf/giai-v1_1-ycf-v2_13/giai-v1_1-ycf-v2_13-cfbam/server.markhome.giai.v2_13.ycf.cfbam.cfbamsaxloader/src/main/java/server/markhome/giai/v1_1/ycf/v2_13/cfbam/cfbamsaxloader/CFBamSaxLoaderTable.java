/*
 *	server.markhome.giai.v1_1.ycf.v2_13.cfbam.cfbamsaxloader - Guided Intelligence Architecture Implementation v1.1 Yorkton Code Fractal 2.13 Business Application Model Generated SAX Loader
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mail:mark.sobkow@gmail.com)
 *
 *	LICENSE INFORMATION
 *
 *	The GiAI 1.1 Yorkton Code Fractal 2.13 Business Application Model Generated SAX Loader source code components are Licensed under the GiAI Ethical General Public License,
 *	Version 1.1 or later, or under a GiAI Ethical Commercial License, Version 1.1 or later (see samples for details about what capabilties each Commercial License grants.)
 *	To purchase GiAI 1.1 Ethical Commercial Licenses, contact Mark Stephen Sobkow at mail:mark.sobkow@gmail.com and negotiate terms to cover your legal requirements for your product and
 *	tool development plans, arrange payment using Canadian legal currency transfer facilities, and receive your customized Commercial License granting permission to extend, enhance, and
 *	possibly modify the licensed code.  The specific terms of the Commercial License grants are negotiated on a per-client basis.
 *
 *	GiAI 1.1 Yorkton Code Fractal 2.13 Business Application Model Generated SAX Loader Implementation is an "ethical" projects because all of the source code requires that users,
 *	developers, integrators, or distributors of any kind that rely on this code base must comply with International Human Rights Treaties as signed on to by Canada and interpreted by
 *	our Supreme Court of Canada, usually through Canadian Charter of Rights cases.  The Canadian Charter of Rights isn't a perfect document, but in combination with our Treaty Agreements
 *	and Supreme Court interpretations, it provides solid guarantees of mutual respect, a healthy environment, the opportunities for personal growth and gain, the right to own property,
 *	the right to make political and religious choices as you see fit, and to expect to be treated with a modicum of courtesy in public.  These rights don't just apply to Canadian Citizens,
 *	but to anybody who is in Canada that is a Human Being regardless of race, creed, sex, or sexual orientation.  The sole exception I impose to the usual Supreme Court of Canada rulings
 *	is that the GiAI Ethical licenses DO NOT recognize the use of the "Notwithstanding Clause" of the Canadian Constitution to override the HUMAN RIGHTS guaranteed by the Canadian
 *	Charter of Rights. Human Rights are endemic to being a human being and may NOT be overridden nor taken away at the stroke of a pen by any level of government in Canada or elsewhere.
 *
 *	No exceptions.
 *
 *	Our Human Rights are a key aspect of what it means to be Canadian.
 *
 *	Because the key technologies of GiAI are licensed under Ethical GPL and Ethical LGPL terms, only civilized nations that respect human rights as described by the Canadian
 *	Charter of Rights and interpreted by the Canadian Supreme Court are allowed access to the GiAI technology. If your nation is guilty of war crimes, genocide, invading other
 *	nations, assaulting other nations physically, psychologically, or financially, or any other similar violation of the fundamental human right to life and the pursuit of a
 *	happy, secure, safe environment to enjoy it in, you are denied access until such time as you can demonstrate consistently civilized behaviour and that the systemic Human
 *	Rights Issues with your Nation, State, Territory, Province, District, or Region have been addressed and will not recur. Until such time as the issues have been addressed,
 *	no business, organization, group, department, government, agency, or other legal entity within the boundaries of the affected legal domain has the authority to leverage
 *	or even possess GiAI technology.
 *
 *
 *	COMMERCIAL LICENSE OPTIONS
 *
 *	In the event that you purchase an Ethical Commercial Development License, your License will be terminated if your organization distributes the application source
 *	code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or if you violate International
 *	or Canadian Legal Restrictions on Software Development and Deployment, or if your nation, state, province, or territory violates human rights as described above. An
 *	Ethical Development License grants the right to leverage the GiAI technology on internal projects, usually with internal modifications and changes made to suit the
 *	business environment of the client, but not to deploy or expose the software so implemented for use by external agents of any capacity to the organization. Only
 *	direct employees of the organization may even use the resulting software.
 *
 *	In the event that you purchase an Ethical Commercial Deployment License, you are granted the rights of an Ethical Commercial Development License, and additionally granted
 *	the right to distribute unmodified GiAI code that your application needs so that the general public can access and use your application and code base, including any
 *	organizational or business partners that you may have.
 *
 *	In the event that you purchase an Ethical Commercial Distribution License, you are granted the rights of an Ethical Commercial Deployment License, and additionally
 *	granted the right to distribute GiAI code that has been customized and modified for your application needs so that the general public can access and use your application
 *	and code base.
 *
 *	In the event that you purchase an Ethical Transferrable Commercial License, you are granted the rights of an Ethical Commercial Distribution License, and additionally
 *	granted the rights to transfer your to transfer your Ethical Commercial Distribution License and Code Based to another entity of the same or smaller scope and scale of
 *	service provisioning, divesting yourself of the asset (presumably at a profit to the organization.) If the transferee serves a larger community or is a larger organization,
 *	the terms of the license have to be renegotiated and adjusted accordingly.
 *
 *	Any one of these Licenses comprises your organization's "License". You may not use these files nor derive variations of them except in compliance with the License or
 *	Commercial License applicable to the source code files in question.
 *
 *	The GiAI Ethical Library General Public License, Version 1.1, the GiAI Ethical General Public License, Version 1.1, and the Samples of the GiAI Commercial License permission
 *	grants, Version 1.1 are available at the following URL.  You should also have received samples of the various GiAI licenses with this module of application code or
 *	driver data as applicable to the module and/or sub-elements of the module.
 *
 *		https://msobkow.github.io/mark-stephen-sobkows-licenses/
 *
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GiAI-1.1-Ethical-General-Public-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GiAI-1.1-Ethical-Library-General-Public-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Ethical-Commercial-Development-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Ethical-Commercial-Deployment-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Ethical-Commercial-Distribution-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Transferrable-Ethical-Commercial-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GNU-GPL-3.0-With-Classpath-Exception-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GNU-LGPL-3.0-With-Classpath-Exception-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/APACHE-2.0-License.txt
 *
 *	You may obtain copies of the General Public License and Library General Public License at the following URL if copies have not been included with this source code module:
 *
 *	    http://gnu.org/
 *
 *	You may obtain copies of the Apache License URL if copies have not been included with this source code module:
 *
 *	    http://apache.org/
 *
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen Sobkow for a commercial license
 *	at mail:mark.sobkow@gmail.com.
 *
 *	SPDX-License-Identifier: LicenseRef-GiAI-1.1-Ethical-General-Public-License
 */

package server.markhome.giai.v1_1.ycf.v2_13.cfbam.cfbamsaxloader;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.util.*;
import org.apache.commons.codec.binary.Base64;
import org.xml.sax.*;
import server.markhome.giai.v1_1.ycf.v2_13.cflib.cflib.*;
import server.markhome.giai.v1_1.ycf.v2_13.cflib.cflib.xml.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfsec.cfsec.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfint.cfint.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfbam.cfbam.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfsec.cfsecobj.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfint.cfintobj.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfbam.cfbamobj.*;

/*
 *	CFBamSaxLoaderTableParse XML SAX Element Handler implementation
 *	for Table.
 */
public class CFBamSaxLoaderTable
	extends CFLibXmlCoreElementHandler
{
	public CFBamSaxLoaderTable( CFBamSaxLoader saxLoader ) {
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
		ICFBamTableObj origBuff = null;
		ICFBamTableEditObj editBuff = null;
		// Common XML Attributes
		String attrId = null;
		// Scope Attributes
		// Scope References
		ICFBamTenantObj refTenant = null;
		// Table Attributes
		String attrName = null;
		String attrDbName = null;
		String attrShortName = null;
		String attrLabel = null;
		String attrShortDescription = null;
		String attrDescription = null;
		String attrPageData = null;
		String attrTableClassCode = null;
		String attrIsInstantiable = null;
		String attrHasHistory = null;
		String attrHasAuditColumns = null;
		String attrIsMutable = null;
		String attrIsServerOnly = null;
		String attrLoaderBehaviour = null;
		String attrSecScope = null;
		String attrCodeVis = null;
		String attrCppPgSqlTableInclude = null;
		String attrDefSchema = null;
		String attrLookupIndex = null;
		String attrAltIndex = null;
		String attrQualTable = null;
		String attrPrimaryIndex = null;
		// Table References
		ICFBamSchemaDefObj refSchemaDef = null;
		ICFBamSchemaDefObj refDefSchema = null;
		ICFBamIndexObj refLookupIndex = null;
		ICFBamIndexObj refAltIndex = null;
		ICFBamTableObj refQualTable = null;
		ICFBamIndexObj refPrimaryIndex = null;
		// Attribute Extraction
		String attrLocalName;
		int numAttrs;
		int idxAttr;
		final String S_LocalName = "LocalName";
		try {
			assert qName.equals( "Table" );

			CFBamSaxLoader saxLoader = (CFBamSaxLoader)getParser();
			if( saxLoader == null ) {
				throw new CFLibNullArgumentException( getClass(),
					S_ProcName,
					0,
					"getParser()" );
			}

			ICFBamSchemaObj schemaObj = saxLoader.getSchemaObj();
			if( schemaObj == null ) {
				throw new CFLibNullArgumentException( getClass(),
					S_ProcName,
					0,
					"getParser().getSchemaObj()" );
			}

			// Instantiate an edit buffer for the parsed information
			origBuff = (ICFBamTableObj)schemaObj.getTableTableObj().newInstance();
			editBuff = (ICFBamTableEditObj)origBuff.beginEdit();

			// Extract Attributes
			numAttrs = attrs.getLength();
			for( idxAttr = 0; idxAttr < numAttrs; idxAttr++ ) {
				attrLocalName = attrs.getLocalName( idxAttr );
				if( attrLocalName.equals( "Id" ) ) {
					if( attrId != null ) {
						throw new CFLibUniqueIndexViolationException( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrId = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "Name" ) ) {
					if( attrName != null ) {
						throw new CFLibUniqueIndexViolationException( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrName = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "DbName" ) ) {
					if( attrDbName != null ) {
						throw new CFLibUniqueIndexViolationException( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrDbName = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "ShortName" ) ) {
					if( attrShortName != null ) {
						throw new CFLibUniqueIndexViolationException( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrShortName = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "Label" ) ) {
					if( attrLabel != null ) {
						throw new CFLibUniqueIndexViolationException( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrLabel = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "ShortDescription" ) ) {
					if( attrShortDescription != null ) {
						throw new CFLibUniqueIndexViolationException( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrShortDescription = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "Description" ) ) {
					if( attrDescription != null ) {
						throw new CFLibUniqueIndexViolationException( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrDescription = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "PageData" ) ) {
					if( attrPageData != null ) {
						throw new CFLibUniqueIndexViolationException( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrPageData = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "TableClassCode" ) ) {
					if( attrTableClassCode != null ) {
						throw new CFLibUniqueIndexViolationException( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrTableClassCode = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "IsInstantiable" ) ) {
					if( attrIsInstantiable != null ) {
						throw new CFLibUniqueIndexViolationException( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrIsInstantiable = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "HasHistory" ) ) {
					if( attrHasHistory != null ) {
						throw new CFLibUniqueIndexViolationException( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrHasHistory = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "HasAuditColumns" ) ) {
					if( attrHasAuditColumns != null ) {
						throw new CFLibUniqueIndexViolationException( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrHasAuditColumns = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "IsMutable" ) ) {
					if( attrIsMutable != null ) {
						throw new CFLibUniqueIndexViolationException( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrIsMutable = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "IsServerOnly" ) ) {
					if( attrIsServerOnly != null ) {
						throw new CFLibUniqueIndexViolationException( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrIsServerOnly = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "LoaderBehaviour" ) ) {
					if( attrLoaderBehaviour != null ) {
						throw new CFLibUniqueIndexViolationException( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrLoaderBehaviour = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "SecScope" ) ) {
					if( attrSecScope != null ) {
						throw new CFLibUniqueIndexViolationException( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrSecScope = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "CodeVis" ) ) {
					if( attrCodeVis != null ) {
						throw new CFLibUniqueIndexViolationException( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrCodeVis = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "CppPgSqlTableInclude" ) ) {
					if( attrCppPgSqlTableInclude != null ) {
						throw new CFLibUniqueIndexViolationException( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrCppPgSqlTableInclude = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "DefSchema" ) ) {
					if( attrDefSchema != null ) {
						throw new CFLibUniqueIndexViolationException( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrDefSchema = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "LookupIndex" ) ) {
					if( attrLookupIndex != null ) {
						throw new CFLibUniqueIndexViolationException( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrLookupIndex = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "AltIndex" ) ) {
					if( attrAltIndex != null ) {
						throw new CFLibUniqueIndexViolationException( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrAltIndex = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "QualTable" ) ) {
					if( attrQualTable != null ) {
						throw new CFLibUniqueIndexViolationException( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrQualTable = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "PrimaryIndex" ) ) {
					if( attrPrimaryIndex != null ) {
						throw new CFLibUniqueIndexViolationException( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrPrimaryIndex = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "schemaLocation" ) ) {
					// ignored
				}
				else {
					throw new CFLibUnrecognizedAttributeException( getClass(),
						S_ProcName,
						getParser().getLocationInfo(),
						attrLocalName );
				}
			}

			// Ensure that required attributes have values
			if( attrName == null ) {
				throw new CFLibNullArgumentException( getClass(),
					S_ProcName,
					0,
					"Name" );
			}
			if( ( attrPageData == null ) || ( attrPageData.length() <= 0 ) ) {
				throw new CFLibNullArgumentException( getClass(),
					S_ProcName,
					0,
					"PageData" );
			}
			if( attrTableClassCode == null ) {
				throw new CFLibNullArgumentException( getClass(),
					S_ProcName,
					0,
					"TableClassCode" );
			}
			if( ( attrIsInstantiable == null ) || ( attrIsInstantiable.length() <= 0 ) ) {
				throw new CFLibNullArgumentException( getClass(),
					S_ProcName,
					0,
					"IsInstantiable" );
			}
			if( ( attrHasHistory == null ) || ( attrHasHistory.length() <= 0 ) ) {
				throw new CFLibNullArgumentException( getClass(),
					S_ProcName,
					0,
					"HasHistory" );
			}
			if( ( attrHasAuditColumns == null ) || ( attrHasAuditColumns.length() <= 0 ) ) {
				throw new CFLibNullArgumentException( getClass(),
					S_ProcName,
					0,
					"HasAuditColumns" );
			}
			if( ( attrIsMutable == null ) || ( attrIsMutable.length() <= 0 ) ) {
				throw new CFLibNullArgumentException( getClass(),
					S_ProcName,
					0,
					"IsMutable" );
			}
			if( ( attrIsServerOnly == null ) || ( attrIsServerOnly.length() <= 0 ) ) {
				throw new CFLibNullArgumentException( getClass(),
					S_ProcName,
					0,
					"IsServerOnly" );
			}
			if( ( attrLoaderBehaviour == null ) || ( attrLoaderBehaviour.length() <= 0 ) ) {
				throw new CFLibNullArgumentException( getClass(),
					S_ProcName,
					0,
					"LoaderBehaviour" );
			}
			if( ( attrSecScope == null ) || ( attrSecScope.length() <= 0 ) ) {
				throw new CFLibNullArgumentException( getClass(),
					S_ProcName,
					0,
					"SecScope" );
			}
			if( ( attrCodeVis == null ) || ( attrCodeVis.length() <= 0 ) ) {
				throw new CFLibNullArgumentException( getClass(),
					S_ProcName,
					0,
					"CodeVis" );
			}

			// Save named attributes to context
			CFLibXmlCoreContext curContext = getParser().getCurContext();
			curContext.putNamedValue( "Id", attrId );
			curContext.putNamedValue( "Name", attrName );
			curContext.putNamedValue( "DbName", attrDbName );
			curContext.putNamedValue( "ShortName", attrShortName );
			curContext.putNamedValue( "Label", attrLabel );
			curContext.putNamedValue( "ShortDescription", attrShortDescription );
			curContext.putNamedValue( "Description", attrDescription );
			curContext.putNamedValue( "PageData", attrPageData );
			curContext.putNamedValue( "TableClassCode", attrTableClassCode );
			curContext.putNamedValue( "IsInstantiable", attrIsInstantiable );
			curContext.putNamedValue( "HasHistory", attrHasHistory );
			curContext.putNamedValue( "HasAuditColumns", attrHasAuditColumns );
			curContext.putNamedValue( "IsMutable", attrIsMutable );
			curContext.putNamedValue( "IsServerOnly", attrIsServerOnly );
			curContext.putNamedValue( "LoaderBehaviour", attrLoaderBehaviour );
			curContext.putNamedValue( "SecScope", attrSecScope );
			curContext.putNamedValue( "CodeVis", attrCodeVis );
			curContext.putNamedValue( "CppPgSqlTableInclude", attrCppPgSqlTableInclude );
			curContext.putNamedValue( "DefSchema", attrDefSchema );
			curContext.putNamedValue( "LookupIndex", attrLookupIndex );
			curContext.putNamedValue( "AltIndex", attrAltIndex );
			curContext.putNamedValue( "QualTable", attrQualTable );
			curContext.putNamedValue( "PrimaryIndex", attrPrimaryIndex );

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

			String natDbName = attrDbName;
			editBuff.setOptionalDbName( natDbName );

			String natShortName = attrShortName;
			editBuff.setOptionalShortName( natShortName );

			String natLabel = attrLabel;
			editBuff.setOptionalLabel( natLabel );

			String natShortDescription = attrShortDescription;
			editBuff.setOptionalShortDescription( natShortDescription );

			String natDescription = attrDescription;
			editBuff.setOptionalDescription( natDescription );

			boolean natPageData;
			if( attrPageData.equals( "true" ) || attrPageData.equals( "yes" ) || attrPageData.equals( "1" ) ) {
				natPageData = true;
			}
			else if( attrPageData.equals( "false" ) || attrPageData.equals( "no" ) || attrPageData.equals( "0" ) ) {
				natPageData = false;
			}
			else {
				throw new CFLibUsageException( getClass(),
					S_ProcName,
					"Unexpected PageData value, must be one of true, false, yes, no, 1, or 0, not \"" + attrPageData + "\"" );
			}
			editBuff.setRequiredPageData( natPageData );

			String natTableClassCode = attrTableClassCode;
			editBuff.setRequiredTableClassCode( natTableClassCode );

			boolean natIsInstantiable;
			if( attrIsInstantiable.equals( "true" ) || attrIsInstantiable.equals( "yes" ) || attrIsInstantiable.equals( "1" ) ) {
				natIsInstantiable = true;
			}
			else if( attrIsInstantiable.equals( "false" ) || attrIsInstantiable.equals( "no" ) || attrIsInstantiable.equals( "0" ) ) {
				natIsInstantiable = false;
			}
			else {
				throw new CFLibUsageException( getClass(),
					S_ProcName,
					"Unexpected IsInstantiable value, must be one of true, false, yes, no, 1, or 0, not \"" + attrIsInstantiable + "\"" );
			}
			editBuff.setRequiredIsInstantiable( natIsInstantiable );

			boolean natHasHistory;
			if( attrHasHistory.equals( "true" ) || attrHasHistory.equals( "yes" ) || attrHasHistory.equals( "1" ) ) {
				natHasHistory = true;
			}
			else if( attrHasHistory.equals( "false" ) || attrHasHistory.equals( "no" ) || attrHasHistory.equals( "0" ) ) {
				natHasHistory = false;
			}
			else {
				throw new CFLibUsageException( getClass(),
					S_ProcName,
					"Unexpected HasHistory value, must be one of true, false, yes, no, 1, or 0, not \"" + attrHasHistory + "\"" );
			}
			editBuff.setRequiredHasHistory( natHasHistory );

			boolean natHasAuditColumns;
			if( attrHasAuditColumns.equals( "true" ) || attrHasAuditColumns.equals( "yes" ) || attrHasAuditColumns.equals( "1" ) ) {
				natHasAuditColumns = true;
			}
			else if( attrHasAuditColumns.equals( "false" ) || attrHasAuditColumns.equals( "no" ) || attrHasAuditColumns.equals( "0" ) ) {
				natHasAuditColumns = false;
			}
			else {
				throw new CFLibUsageException( getClass(),
					S_ProcName,
					"Unexpected HasAuditColumns value, must be one of true, false, yes, no, 1, or 0, not \"" + attrHasAuditColumns + "\"" );
			}
			editBuff.setRequiredHasAuditColumns( natHasAuditColumns );

			boolean natIsMutable;
			if( attrIsMutable.equals( "true" ) || attrIsMutable.equals( "yes" ) || attrIsMutable.equals( "1" ) ) {
				natIsMutable = true;
			}
			else if( attrIsMutable.equals( "false" ) || attrIsMutable.equals( "no" ) || attrIsMutable.equals( "0" ) ) {
				natIsMutable = false;
			}
			else {
				throw new CFLibUsageException( getClass(),
					S_ProcName,
					"Unexpected IsMutable value, must be one of true, false, yes, no, 1, or 0, not \"" + attrIsMutable + "\"" );
			}
			editBuff.setRequiredIsMutable( natIsMutable );

			boolean natIsServerOnly;
			if( attrIsServerOnly.equals( "true" ) || attrIsServerOnly.equals( "yes" ) || attrIsServerOnly.equals( "1" ) ) {
				natIsServerOnly = true;
			}
			else if( attrIsServerOnly.equals( "false" ) || attrIsServerOnly.equals( "no" ) || attrIsServerOnly.equals( "0" ) ) {
				natIsServerOnly = false;
			}
			else {
				throw new CFLibUsageException( getClass(),
					S_ProcName,
					"Unexpected IsServerOnly value, must be one of true, false, yes, no, 1, or 0, not \"" + attrIsServerOnly + "\"" );
			}
			editBuff.setRequiredIsServerOnly( natIsServerOnly );

			ICFBamSchema.LoaderBehaviourEnum natLoaderBehaviour = CFBamSchema.parseLoaderBehaviourEnum( attrLoaderBehaviour );
			editBuff.setRequiredLoaderBehaviour( natLoaderBehaviour );

			ICFBamSchema.SecScopeEnum natSecScope = CFBamSchema.parseSecScopeEnum( attrSecScope );
			editBuff.setRequiredSecScope( natSecScope );

			ICFBamSchema.CodeVisibilityEnum natCodeVis = CFBamSchema.parseCodeVisibilityEnum( attrCodeVis );
			editBuff.setRequiredCodeVis( natCodeVis );

			String natCppPgSqlTableInclude = attrCppPgSqlTableInclude;
			editBuff.setOptionalCppPgSqlTableInclude( natCppPgSqlTableInclude );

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
				throw new CFLibNullArgumentException( getClass(),
					S_ProcName,
					0,
					"scopeObj" );
			}
			else if( scopeObj instanceof ICFBamSchemaDefObj ) {
				refSchemaDef = (ICFBamSchemaDefObj) scopeObj;
				editBuff.setRequiredContainerSchemaDef( refSchemaDef );
				refTenant = (ICFBamTenantObj)editBuff.getRequiredOwnerTenant();
			}
			else {
				throw new CFLibUnsupportedClassException( getClass(),
					S_ProcName,
					"scopeObj",
					scopeObj,
					"ICFBamSchemaDefObj" );
			}

			// Resolve and apply Owner reference

			if( refTenant == null ) {
				if( scopeObj instanceof ICFBamTenantObj ) {
					refTenant = (ICFBamTenantObj) scopeObj;
					editBuff.setRequiredOwnerTenant( refTenant );
				}
				else {
					throw new CFLibNullArgumentException( getClass(),
						S_ProcName,
						0,
						"Owner<Tenant>" );
				}
			}

			// Lookup refDefSchema by qualified name
			if( ( attrDefSchema != null ) && ( attrDefSchema.length() > 0 ) ) {
				refDefSchema = (ICFBamSchemaDefObj)(editBuff.getNamedObject( schemaObj.getSchemaDefTableObj().getObjQualifyingClass(),
					attrDefSchema ) );
				if( refDefSchema == null ) {
					throw new CFLibNullArgumentException( getClass(),
						S_ProcName,
						0,
						"Resolve DefSchema reference qualified name \"" + attrDefSchema + "\" to table SchemaDef" );
				}
			}
			else {
				refDefSchema = null;
			}
			editBuff.setOptionalLookupDefSchema( refDefSchema );

			// Lookup refQualTable by qualified name
			if( ( attrQualTable != null ) && ( attrQualTable.length() > 0 ) ) {
				refQualTable = (ICFBamTableObj)(editBuff.getNamedObject( schemaObj.getTableTableObj().getObjQualifyingClass(),
					attrQualTable ) );
				if( refQualTable == null ) {
					throw new CFLibNullArgumentException( getClass(),
						S_ProcName,
						0,
						"Resolve QualTable reference qualified name \"" + attrQualTable + "\" to table Table" );
				}
			}
			else {
				refQualTable = null;
			}
			editBuff.setOptionalLookupQualTable( refQualTable );

			CFBamSaxLoader.LoaderBehaviourEnum loaderBehaviour = saxLoader.getTableLoaderBehaviour();
			ICFBamTableEditObj editTable = null;
			ICFBamTableObj origTable = (ICFBamTableObj)schemaObj.getTableTableObj().readTableByUNameIdx( refSchemaDef.getRequiredTenantId(),
			refSchemaDef.getRequiredId(),
			editBuff.getRequiredName() );
			if( origTable == null ) {
				editTable = editBuff;
			}
			else {
				switch( loaderBehaviour ) {
					case Insert:
						break;
					case Update:
						editTable = (ICFBamTableEditObj)origTable.beginEdit();
						editTable.setRequiredName( editBuff.getRequiredName() );
						editTable.setOptionalDbName( editBuff.getOptionalDbName() );
						editTable.setOptionalShortName( editBuff.getOptionalShortName() );
						editTable.setOptionalLabel( editBuff.getOptionalLabel() );
						editTable.setOptionalShortDescription( editBuff.getOptionalShortDescription() );
						editTable.setOptionalDescription( editBuff.getOptionalDescription() );
						editTable.setRequiredPageData( editBuff.getRequiredPageData() );
						editTable.setRequiredTableClassCode( editBuff.getRequiredTableClassCode() );
						editTable.setRequiredIsInstantiable( editBuff.getRequiredIsInstantiable() );
						editTable.setRequiredHasHistory( editBuff.getRequiredHasHistory() );
						editTable.setRequiredHasAuditColumns( editBuff.getRequiredHasAuditColumns() );
						editTable.setRequiredIsMutable( editBuff.getRequiredIsMutable() );
						editTable.setRequiredIsServerOnly( editBuff.getRequiredIsServerOnly() );
						editTable.setRequiredLoaderBehaviour( editBuff.getRequiredLoaderBehaviour() );
						editTable.setRequiredSecScope( editBuff.getRequiredSecScope() );
						editTable.setRequiredCodeVis( editBuff.getRequiredCodeVis() );
						editTable.setOptionalJObjMembers( editBuff.getOptionalJObjMembers() );
						editTable.setOptionalJObjInterface( editBuff.getOptionalJObjInterface() );
						editTable.setOptionalJObjImport( editBuff.getOptionalJObjImport() );
						editTable.setOptionalJObjImplementation( editBuff.getOptionalJObjImplementation() );
						editTable.setOptionalJEditObjMembers( editBuff.getOptionalJEditObjMembers() );
						editTable.setOptionalJEditObjInterface( editBuff.getOptionalJEditObjInterface() );
						editTable.setOptionalJEditObjImport( editBuff.getOptionalJEditObjImport() );
						editTable.setOptionalJEditObjImplementation( editBuff.getOptionalJEditObjImplementation() );
						editTable.setOptionalJTableImport( editBuff.getOptionalJTableImport() );
						editTable.setOptionalJTableMembers( editBuff.getOptionalJTableMembers() );
						editTable.setOptionalJTableInterface( editBuff.getOptionalJTableInterface() );
						editTable.setOptionalJTableImplementation( editBuff.getOptionalJTableImplementation() );
						editTable.setOptionalJTableObjImport( editBuff.getOptionalJTableObjImport() );
						editTable.setOptionalJTableObjMembers( editBuff.getOptionalJTableObjMembers() );
						editTable.setOptionalJTableObjInterface( editBuff.getOptionalJTableObjInterface() );
						editTable.setOptionalJTableObjImplementation( editBuff.getOptionalJTableObjImplementation() );
						editTable.setOptionalJDb2LUWTableImport( editBuff.getOptionalJDb2LUWTableImport() );
						editTable.setOptionalJDb2LUWTableMembers( editBuff.getOptionalJDb2LUWTableMembers() );
						editTable.setOptionalJDb2LUWTableImplementation( editBuff.getOptionalJDb2LUWTableImplementation() );
						editTable.setOptionalJMSSqlTableImport( editBuff.getOptionalJMSSqlTableImport() );
						editTable.setOptionalJMSSqlTableMembers( editBuff.getOptionalJMSSqlTableMembers() );
						editTable.setOptionalJMSSqlTableImplementation( editBuff.getOptionalJMSSqlTableImplementation() );
						editTable.setOptionalJMySqlTableImport( editBuff.getOptionalJMySqlTableImport() );
						editTable.setOptionalJMySqlTableMembers( editBuff.getOptionalJMySqlTableMembers() );
						editTable.setOptionalJMySqlTableImplementation( editBuff.getOptionalJMySqlTableImplementation() );
						editTable.setOptionalJOracleTableImport( editBuff.getOptionalJOracleTableImport() );
						editTable.setOptionalJOracleTableMembers( editBuff.getOptionalJOracleTableMembers() );
						editTable.setOptionalJOracleTableImplementation( editBuff.getOptionalJOracleTableImplementation() );
						editTable.setOptionalJPgSqlTableImport( editBuff.getOptionalJPgSqlTableImport() );
						editTable.setOptionalJPgSqlTableMembers( editBuff.getOptionalJPgSqlTableMembers() );
						editTable.setOptionalJPgSqlTableImplementation( editBuff.getOptionalJPgSqlTableImplementation() );
						editTable.setOptionalJRamTableImport( editBuff.getOptionalJRamTableImport() );
						editTable.setOptionalJRamTableMembers( editBuff.getOptionalJRamTableMembers() );
						editTable.setOptionalJRamTableImplementation( editBuff.getOptionalJRamTableImplementation() );
						editTable.setOptionalJSaxLoaderImport( editBuff.getOptionalJSaxLoaderImport() );
						editTable.setOptionalJSaxLoaderStartElement( editBuff.getOptionalJSaxLoaderStartElement() );
						editTable.setOptionalJSaxLoaderEndElement( editBuff.getOptionalJSaxLoaderEndElement() );
						editTable.setOptionalJXMsgTableImport( editBuff.getOptionalJXMsgTableImport() );
						editTable.setOptionalJXMsgTableFormatters( editBuff.getOptionalJXMsgTableFormatters() );
						editTable.setOptionalJXMsgRqstTableImport( editBuff.getOptionalJXMsgRqstTableImport() );
						editTable.setOptionalJXMsgRspnTableImport( editBuff.getOptionalJXMsgRspnTableImport() );
						editTable.setOptionalJXMsgClientTableImport( editBuff.getOptionalJXMsgClientTableImport() );
						editTable.setOptionalJXMsgRqstTableBody( editBuff.getOptionalJXMsgRqstTableBody() );
						editTable.setOptionalJXMsgRspnTableBody( editBuff.getOptionalJXMsgRspnTableBody() );
						editTable.setOptionalJXMsgClientTableBody( editBuff.getOptionalJXMsgClientTableBody() );
						editTable.setOptionalCppObjMembers( editBuff.getOptionalCppObjMembers() );
						editTable.setOptionalCppObjInterface( editBuff.getOptionalCppObjInterface() );
						editTable.setOptionalCppObjInclude( editBuff.getOptionalCppObjInclude() );
						editTable.setOptionalCppObjImplementation( editBuff.getOptionalCppObjImplementation() );
						editTable.setOptionalCppEditObjMembers( editBuff.getOptionalCppEditObjMembers() );
						editTable.setOptionalCppEditObjInterface( editBuff.getOptionalCppEditObjInterface() );
						editTable.setOptionalCppEditObjInclude( editBuff.getOptionalCppEditObjInclude() );
						editTable.setOptionalCppEditObjImplementation( editBuff.getOptionalCppEditObjImplementation() );
						editTable.setOptionalCppTableInclude( editBuff.getOptionalCppTableInclude() );
						editTable.setOptionalCppTableMembers( editBuff.getOptionalCppTableMembers() );
						editTable.setOptionalCppTableInterface( editBuff.getOptionalCppTableInterface() );
						editTable.setOptionalCppTableImplementation( editBuff.getOptionalCppTableImplementation() );
						editTable.setOptionalCppTableObjInclude( editBuff.getOptionalCppTableObjInclude() );
						editTable.setOptionalCppTableObjMembers( editBuff.getOptionalCppTableObjMembers() );
						editTable.setOptionalCppTableObjInterface( editBuff.getOptionalCppTableObjInterface() );
						editTable.setOptionalCppTableObjImplementation( editBuff.getOptionalCppTableObjImplementation() );
						editTable.setOptionalCppDb2LUWTableInclude( editBuff.getOptionalCppDb2LUWTableInclude() );
						editTable.setOptionalCppDb2LUWTableMembers( editBuff.getOptionalCppDb2LUWTableMembers() );
						editTable.setOptionalCppDb2LUWTableImplementation( editBuff.getOptionalCppDb2LUWTableImplementation() );
						editTable.setOptionalCppMSSqlTableInclude( editBuff.getOptionalCppMSSqlTableInclude() );
						editTable.setOptionalCppMSSqlTableMembers( editBuff.getOptionalCppMSSqlTableMembers() );
						editTable.setOptionalCppMSSqlTableImplementation( editBuff.getOptionalCppMSSqlTableImplementation() );
						editTable.setOptionalCppMySqlTableInclude( editBuff.getOptionalCppMySqlTableInclude() );
						editTable.setOptionalCppMySqlTableMembers( editBuff.getOptionalCppMySqlTableMembers() );
						editTable.setOptionalCppMySqlTableImplementation( editBuff.getOptionalCppMySqlTableImplementation() );
						editTable.setOptionalCppOracleTableInclude( editBuff.getOptionalCppOracleTableInclude() );
						editTable.setOptionalCppOracleTableMembers( editBuff.getOptionalCppOracleTableMembers() );
						editTable.setOptionalCppOracleTableImplementation( editBuff.getOptionalCppOracleTableImplementation() );
						editTable.setOptionalCppPgSqlTableInclude( editBuff.getOptionalCppPgSqlTableInclude() );
						editTable.setOptionalCppPgSqlTableMembers( editBuff.getOptionalCppPgSqlTableMembers() );
						editTable.setOptionalCppPgSqlTableImplementation( editBuff.getOptionalCppPgSqlTableImplementation() );
						editTable.setOptionalCppRamTableInclude( editBuff.getOptionalCppRamTableInclude() );
						editTable.setOptionalCppRamTableMembers( editBuff.getOptionalCppRamTableMembers() );
						editTable.setOptionalCppRamTableImplementation( editBuff.getOptionalCppRamTableImplementation() );
						editTable.setOptionalCppSaxLoaderInclude( editBuff.getOptionalCppSaxLoaderInclude() );
						editTable.setOptionalCppSaxLoaderStartElement( editBuff.getOptionalCppSaxLoaderStartElement() );
						editTable.setOptionalCppSaxLoaderEndElement( editBuff.getOptionalCppSaxLoaderEndElement() );
						editTable.setOptionalCppXMsgTableInclude( editBuff.getOptionalCppXMsgTableInclude() );
						editTable.setOptionalCppXMsgTableFormatters( editBuff.getOptionalCppXMsgTableFormatters() );
						editTable.setOptionalCppXMsgRqstTableInclude( editBuff.getOptionalCppXMsgRqstTableInclude() );
						editTable.setOptionalCppXMsgRspnTableInclude( editBuff.getOptionalCppXMsgRspnTableInclude() );
						editTable.setOptionalCppXMsgClientTableInclude( editBuff.getOptionalCppXMsgClientTableInclude() );
						editTable.setOptionalCppXMsgRqstTableBody( editBuff.getOptionalCppXMsgRqstTableBody() );
						editTable.setOptionalCppXMsgRspnTableBody( editBuff.getOptionalCppXMsgRspnTableBody() );
						editTable.setOptionalCppXMsgClientTableBody( editBuff.getOptionalCppXMsgClientTableBody() );
						editTable.setOptionalHppObjMembers( editBuff.getOptionalHppObjMembers() );
						editTable.setOptionalHppObjInterface( editBuff.getOptionalHppObjInterface() );
						editTable.setOptionalHppObjInclude( editBuff.getOptionalHppObjInclude() );
						editTable.setOptionalHppObjImplementation( editBuff.getOptionalHppObjImplementation() );
						editTable.setOptionalHppEditObjMembers( editBuff.getOptionalHppEditObjMembers() );
						editTable.setOptionalHppEditObjInterface( editBuff.getOptionalHppEditObjInterface() );
						editTable.setOptionalHppEditObjInclude( editBuff.getOptionalHppEditObjInclude() );
						editTable.setOptionalHppEditObjImplementation( editBuff.getOptionalHppEditObjImplementation() );
						editTable.setOptionalHppTableInclude( editBuff.getOptionalHppTableInclude() );
						editTable.setOptionalHppTableMembers( editBuff.getOptionalHppTableMembers() );
						editTable.setOptionalHppTableInterface( editBuff.getOptionalHppTableInterface() );
						editTable.setOptionalHppTableImplementation( editBuff.getOptionalHppTableImplementation() );
						editTable.setOptionalHppTableObjInclude( editBuff.getOptionalHppTableObjInclude() );
						editTable.setOptionalHppTableObjMembers( editBuff.getOptionalHppTableObjMembers() );
						editTable.setOptionalHppTableObjInterface( editBuff.getOptionalHppTableObjInterface() );
						editTable.setOptionalHppTableObjImplementation( editBuff.getOptionalHppTableObjImplementation() );
						editTable.setOptionalHppDb2LUWTableInclude( editBuff.getOptionalHppDb2LUWTableInclude() );
						editTable.setOptionalHppDb2LUWTableMembers( editBuff.getOptionalHppDb2LUWTableMembers() );
						editTable.setOptionalHppDb2LUWTableImplementation( editBuff.getOptionalHppDb2LUWTableImplementation() );
						editTable.setOptionalHppMSSqlTableInclude( editBuff.getOptionalHppMSSqlTableInclude() );
						editTable.setOptionalHppMSSqlTableMembers( editBuff.getOptionalHppMSSqlTableMembers() );
						editTable.setOptionalHppMSSqlTableImplementation( editBuff.getOptionalHppMSSqlTableImplementation() );
						editTable.setOptionalHppMySqlTableInclude( editBuff.getOptionalHppMySqlTableInclude() );
						editTable.setOptionalHppMySqlTableMembers( editBuff.getOptionalHppMySqlTableMembers() );
						editTable.setOptionalHppMySqlTableImplementation( editBuff.getOptionalHppMySqlTableImplementation() );
						editTable.setOptionalHppOracleTableInclude( editBuff.getOptionalHppOracleTableInclude() );
						editTable.setOptionalHppOracleTableMembers( editBuff.getOptionalHppOracleTableMembers() );
						editTable.setOptionalHppOracleTableImplementation( editBuff.getOptionalHppOracleTableImplementation() );
						editTable.setOptionalHppPgSqlTableInclude( editBuff.getOptionalHppPgSqlTableInclude() );
						editTable.setOptionalHppPgSqlTableMembers( editBuff.getOptionalHppPgSqlTableMembers() );
						editTable.setOptionalHppPgSqlTableImplementation( editBuff.getOptionalHppPgSqlTableImplementation() );
						editTable.setOptionalHppRamTableInclude( editBuff.getOptionalHppRamTableInclude() );
						editTable.setOptionalHppRamTableMembers( editBuff.getOptionalHppRamTableMembers() );
						editTable.setOptionalHppRamTableImplementation( editBuff.getOptionalHppRamTableImplementation() );
						editTable.setOptionalHppSaxLoaderInclude( editBuff.getOptionalHppSaxLoaderInclude() );
						editTable.setOptionalHppSaxLoaderStartElement( editBuff.getOptionalHppSaxLoaderStartElement() );
						editTable.setOptionalHppSaxLoaderEndElement( editBuff.getOptionalHppSaxLoaderEndElement() );
						editTable.setOptionalHppXMsgTableInclude( editBuff.getOptionalHppXMsgTableInclude() );
						editTable.setOptionalHppXMsgTableFormatters( editBuff.getOptionalHppXMsgTableFormatters() );
						editTable.setOptionalHppXMsgRqstTableInclude( editBuff.getOptionalHppXMsgRqstTableInclude() );
						editTable.setOptionalHppXMsgRspnTableInclude( editBuff.getOptionalHppXMsgRspnTableInclude() );
						editTable.setOptionalHppXMsgClientTableInclude( editBuff.getOptionalHppXMsgClientTableInclude() );
						editTable.setOptionalHppXMsgRqstTableBody( editBuff.getOptionalHppXMsgRqstTableBody() );
						editTable.setOptionalHppXMsgRspnTableBody( editBuff.getOptionalHppXMsgRspnTableBody() );
						editTable.setOptionalHppXMsgClientTableBody( editBuff.getOptionalHppXMsgClientTableBody() );
						editTable.setOptionalCsObjMembers( editBuff.getOptionalCsObjMembers() );
						editTable.setOptionalCsObjInterface( editBuff.getOptionalCsObjInterface() );
						editTable.setOptionalCsObjUsing( editBuff.getOptionalCsObjUsing() );
						editTable.setOptionalCsObjImplementation( editBuff.getOptionalCsObjImplementation() );
						editTable.setOptionalCsEditObjMembers( editBuff.getOptionalCsEditObjMembers() );
						editTable.setOptionalCsEditObjInterface( editBuff.getOptionalCsEditObjInterface() );
						editTable.setOptionalCsEditObjUsing( editBuff.getOptionalCsEditObjUsing() );
						editTable.setOptionalCsEditObjImplementation( editBuff.getOptionalCsEditObjImplementation() );
						editTable.setOptionalCsTableUsing( editBuff.getOptionalCsTableUsing() );
						editTable.setOptionalCsTableMembers( editBuff.getOptionalCsTableMembers() );
						editTable.setOptionalCsTableInterface( editBuff.getOptionalCsTableInterface() );
						editTable.setOptionalCsTableImplementation( editBuff.getOptionalCsTableImplementation() );
						editTable.setOptionalCsTableObjUsing( editBuff.getOptionalCsTableObjUsing() );
						editTable.setOptionalCsTableObjMembers( editBuff.getOptionalCsTableObjMembers() );
						editTable.setOptionalCsTableObjInterface( editBuff.getOptionalCsTableObjInterface() );
						editTable.setOptionalCsTableObjImplementation( editBuff.getOptionalCsTableObjImplementation() );
						editTable.setOptionalCsDb2LUWTableUsing( editBuff.getOptionalCsDb2LUWTableUsing() );
						editTable.setOptionalCsDb2LUWTableMembers( editBuff.getOptionalCsDb2LUWTableMembers() );
						editTable.setOptionalCsDb2LUWTableImplementation( editBuff.getOptionalCsDb2LUWTableImplementation() );
						editTable.setOptionalCsMSSqlTableUsing( editBuff.getOptionalCsMSSqlTableUsing() );
						editTable.setOptionalCsMSSqlTableMembers( editBuff.getOptionalCsMSSqlTableMembers() );
						editTable.setOptionalCsMSSqlTableImplementation( editBuff.getOptionalCsMSSqlTableImplementation() );
						editTable.setOptionalCsMySqlTableUsing( editBuff.getOptionalCsMySqlTableUsing() );
						editTable.setOptionalCsMySqlTableMembers( editBuff.getOptionalCsMySqlTableMembers() );
						editTable.setOptionalCsMySqlTableImplementation( editBuff.getOptionalCsMySqlTableImplementation() );
						editTable.setOptionalCsOracleTableUsing( editBuff.getOptionalCsOracleTableUsing() );
						editTable.setOptionalCsOracleTableMembers( editBuff.getOptionalCsOracleTableMembers() );
						editTable.setOptionalCsOracleTableImplementation( editBuff.getOptionalCsOracleTableImplementation() );
						editTable.setOptionalCsPgSqlTableUsing( editBuff.getOptionalCsPgSqlTableUsing() );
						editTable.setOptionalCsPgSqlTableMembers( editBuff.getOptionalCsPgSqlTableMembers() );
						editTable.setOptionalCsPgSqlTableImplementation( editBuff.getOptionalCsPgSqlTableImplementation() );
						editTable.setOptionalCsRamTableUsing( editBuff.getOptionalCsRamTableUsing() );
						editTable.setOptionalCsRamTableMembers( editBuff.getOptionalCsRamTableMembers() );
						editTable.setOptionalCsRamTableImplementation( editBuff.getOptionalCsRamTableImplementation() );
						editTable.setOptionalCsSaxLoaderUsing( editBuff.getOptionalCsSaxLoaderUsing() );
						editTable.setOptionalCsSaxLoaderStartElement( editBuff.getOptionalCsSaxLoaderStartElement() );
						editTable.setOptionalCsSaxLoaderEndElement( editBuff.getOptionalCsSaxLoaderEndElement() );
						editTable.setOptionalCsXMsgTableUsing( editBuff.getOptionalCsXMsgTableUsing() );
						editTable.setOptionalCsXMsgTableFormatters( editBuff.getOptionalCsXMsgTableFormatters() );
						editTable.setOptionalCsXMsgRqstTableUsing( editBuff.getOptionalCsXMsgRqstTableUsing() );
						editTable.setOptionalCsXMsgRspnTableUsing( editBuff.getOptionalCsXMsgRspnTableUsing() );
						editTable.setOptionalCsXMsgClientTableUsing( editBuff.getOptionalCsXMsgClientTableUsing() );
						editTable.setOptionalCsXMsgRqstTableBody( editBuff.getOptionalCsXMsgRqstTableBody() );
						editTable.setOptionalCsXMsgRspnTableBody( editBuff.getOptionalCsXMsgRspnTableBody() );
						editTable.setOptionalCsXMsgClientTableBody( editBuff.getOptionalCsXMsgClientTableBody() );
						editTable.setOptionalLookupDefSchema( editBuff.getOptionalLookupDefSchema() );
						editTable.setOptionalLookupLookupIndex( editBuff.getOptionalLookupLookupIndex() );
						editTable.setOptionalLookupAltIndex( editBuff.getOptionalLookupAltIndex() );
						editTable.setOptionalLookupQualTable( editBuff.getOptionalLookupQualTable() );
						editTable.setOptionalLookupPrimaryIndex( editBuff.getOptionalLookupPrimaryIndex() );
						break;
					case Replace:
						editTable = (ICFBamTableEditObj)origTable.beginEdit();
						editTable.deleteInstance();
						editTable = null;
						origTable = null;
						editTable = editBuff;
						break;
				}
			}

			if( editTable != null ) {
				if( origTable != null ) {
					editTable.update();
				}
				else {
					origTable = (ICFBamTableObj)editTable.create();
				}
				editTable = null;
			}

			curContext.putNamedValue( "Object", origTable );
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
		final String S_ProcName = "endElement";
		ICFBamTableObj origBuff = null;
		ICFBamTableEditObj editBuff = null;
		String attrLookupIndex = null;
		String attrAltIndex = null;
		String attrPrimaryIndex = null;
		ICFBamIndexObj refLookupIndex = null;
		ICFBamIndexObj refAltIndex = null;
		ICFBamIndexObj refPrimaryIndex = null;
		try {
			CFBamSaxLoader saxLoader = (CFBamSaxLoader)getParser();
			if( saxLoader == null ) {
				throw new CFLibNullArgumentException( getClass(),
					S_ProcName,
					0,
					"getParser()" );
			}

			ICFBamSchemaObj schemaObj = saxLoader.getSchemaObj();
			if( schemaObj == null ) {
				throw new CFLibNullArgumentException( getClass(),
					S_ProcName,
					0,
					"getParser().getSchemaObj()" );
			}

			CFLibXmlCoreContext curContext = getParser().getCurContext();
			if( curContext == null ) {
				throw new CFLibNullArgumentException( getClass(),
					S_ProcName,
					0,
					"curContext" );
			}

			Object obj = curContext.getNamedValue( "Object" );
			if( obj == null ) {
				throw new CFLibNullArgumentException( getClass(),
					S_ProcName,
					0,
					"obj" );
			}
			else if( obj instanceof ICFBamTableObj ) {
				origBuff = (ICFBamTableObj)obj;
			}
			else {
				throw new CFLibUnsupportedClassException( getClass(),
					S_ProcName,
					"obj",
					obj,
					"ICFBamTableObj" );
			}

			attrLookupIndex = (String)curContext.getNamedValue( "LookupIndex" );
			attrAltIndex = (String)curContext.getNamedValue( "AltIndex" );
			attrPrimaryIndex = (String)curContext.getNamedValue( "PrimaryIndex" );

			// Lookup refLookupIndex by qualified name
			if( ( attrLookupIndex != null ) && ( attrLookupIndex.length() > 0 ) ) {
				refLookupIndex = (ICFBamIndexObj)( origBuff.getNamedObject( schemaObj.getIndexTableObj().getObjQualifyingClass(),
					attrLookupIndex ) );
				if( refLookupIndex == null ) {
					throw new CFLibNullArgumentException( getClass(),
						S_ProcName,
						0,
						"Resolve LookupIndex reference qualified name \"" + attrLookupIndex + "\" to table Index" );
				}
			}
			else {
				refLookupIndex = null;
			}
			if( origBuff.getOptionalLookupLookupIndex() != refLookupIndex ) {
				if( editBuff == null ) {
					editBuff = (ICFBamTableEditObj)( origBuff.getEdit() );
					if( editBuff == null ) {
						editBuff = (ICFBamTableEditObj)( origBuff.beginEdit() );
					}
				}
				editBuff.setOptionalLookupLookupIndex( refLookupIndex );
			}

			// Lookup refAltIndex by qualified name
			if( ( attrAltIndex != null ) && ( attrAltIndex.length() > 0 ) ) {
				refAltIndex = (ICFBamIndexObj)( origBuff.getNamedObject( schemaObj.getIndexTableObj().getObjQualifyingClass(),
					attrAltIndex ) );
				if( refAltIndex == null ) {
					throw new CFLibNullArgumentException( getClass(),
						S_ProcName,
						0,
						"Resolve AltIndex reference qualified name \"" + attrAltIndex + "\" to table Index" );
				}
			}
			else {
				refAltIndex = null;
			}
			if( origBuff.getOptionalLookupAltIndex() != refAltIndex ) {
				if( editBuff == null ) {
					editBuff = (ICFBamTableEditObj)( origBuff.getEdit() );
					if( editBuff == null ) {
						editBuff = (ICFBamTableEditObj)( origBuff.beginEdit() );
					}
				}
				editBuff.setOptionalLookupAltIndex( refAltIndex );
			}

			// Lookup refPrimaryIndex by qualified name
			if( ( attrPrimaryIndex != null ) && ( attrPrimaryIndex.length() > 0 ) ) {
				refPrimaryIndex = (ICFBamIndexObj)( origBuff.getNamedObject( schemaObj.getIndexTableObj().getObjQualifyingClass(),
					attrPrimaryIndex ) );
				if( refPrimaryIndex == null ) {
					throw new CFLibNullArgumentException( getClass(),
						S_ProcName,
						0,
						"Resolve PrimaryIndex reference qualified name \"" + attrPrimaryIndex + "\" to table Index" );
				}
			}
			else {
				refPrimaryIndex = null;
			}
			if( origBuff.getOptionalLookupPrimaryIndex() != refPrimaryIndex ) {
				if( editBuff == null ) {
					editBuff = (ICFBamTableEditObj)( origBuff.getEdit() );
					if( editBuff == null ) {
						editBuff = (ICFBamTableEditObj)( origBuff.beginEdit() );
					}
				}
				editBuff.setOptionalLookupPrimaryIndex( refPrimaryIndex );
			}

			if( editBuff != null ) {
				editBuff.update();
				editBuff = null;
			}
		}
		catch( RuntimeException e ) {
			if( editBuff != null ) {
				editBuff.endEdit();
				editBuff = null;
			}
			throw new SAXException( "Near " + getParser().getLocationInfo() + ": Caught and rethrew " + e.getClass().getName() + " - " + e.getMessage(),
				e );
		}
		catch( Error e ) {
			if( editBuff != null ) {
				editBuff.endEdit();
				editBuff = null;
			}
			throw new SAXException( "Near " + getParser().getLocationInfo() + ": Caught and rethrew " + e.getClass().getName() + " - " + e.getMessage() );
		}
		if( editBuff != null ) {
			editBuff.endEdit();
			editBuff = null;
		}
	}
}
