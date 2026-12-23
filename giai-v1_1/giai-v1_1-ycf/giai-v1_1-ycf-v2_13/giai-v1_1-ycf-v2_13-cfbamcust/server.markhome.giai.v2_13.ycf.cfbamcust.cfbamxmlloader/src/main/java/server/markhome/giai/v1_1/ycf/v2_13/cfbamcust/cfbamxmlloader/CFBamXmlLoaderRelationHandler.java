/*
 *	server.markhome.giai.v1_1.ycf.v2_13.cfbamcust.cfbamxmlloader - Guided Intelligence Architecture Implementation v1.1 Yorkton Code Fractal 2.13 Business Application Model Custom Code
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mail:mark.sobkow@gmail.com)
 *
 *	LICENSE INFORMATION
 *
 *	The GiAI 1.1 Yorkton Code Fractal 2.13 Business Application Model Custom Code components are Licensed under the GiAI Ethical General Public License, Version 1.1 or later,
 *	or under a GiAI Ethical Commercial License, Version 1.1 or later (see samples for details about what capabilties each Commercial License grants.) To purchase GiAI 1.1 Ethical Commercial
 *	Licenses, contact Mark Stephen Sobkow at mail:mark.sobkow@gmail.com and negotiate terms to cover your legal requirements for your product and tool development plans, arrange payment
 *	using Canadian legal currency transfer facilities, and receive your customized Commercial License granting permission to extend, enhance, and possibly modify the licensed code.  The
 *	specific terms of the Commercial License grants are negotiated on a per-client basis.
 *
 *	GiAI 1.1 Yorkton Code Fractal 2.13 Business Application Model Custom Code is an "ethical" projects because all of the source code requires that users, developers, integrators, or distributors
 *	of any kind that rely on this code base to comply with International Human Rights Treaties as signed on to by Canada and interpreted by our Supreme Court of Canada, usually through Canadian
 *	Charter of Rights cases.  The Canadian Charter of Rights isn't a perfect document, but in combination with our Treaty Agreements and Supreme Court interpretations, it provides solid guarantees
 *	of mutual respect, a healthy environment, the opportunities for personal growth and gain, the right to own property, the right to make political and religious choices as you see fit, and to
 *	expect to be treated with a modicum of courtesy in public.  These rights don't just apply to Canadian Citizens, but to anybody who is in Canada that is a Human Being regardless of race,
 *	creed, sex, or sexual orientation.  The sole exception I impose to the usual Supreme Court of Canada rulings is that the GiAI Ethical licenses DO NOT recognize the use of the "Notwithstanding
 *	Clause" of the Canadian Constitution to override the HUMAN RIGHTS guaranteed by the Canadian Charter of Rights. Human Rights are endemic to being a human being and may NOT be overridden nor
 *	taken away at the stroke of a pen by any level of government in Canada or elsewhere.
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

package server.markhome.giai.v1_1.ycf.v2_13.cfbamcust.cfbamxmlloader;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.util.*;

import org.msscf.msscf.v2_13.cflib.CFLib.*;
import org.msscf.msscf.v2_13.cflib.CFLib.xml.*;

import org.apache.commons.codec.binary.Base64;
import org.xml.sax.*;

import org.msscf.msscf.v2_13.cfbam.CFBam.*;
import org.msscf.msscf.v2_13.cfbam.CFBamObj.*;

/*
 *	CFBamXmlLoaderRelationParse XML SAX Element Handler implementation
 *	for Relation.
 */
public class CFBamXmlLoaderRelationHandler
	extends CFLibXmlCoreElementHandler
{
	public CFBamXmlLoaderRelationHandler( CFBamXmlLoader saxLoader ) {
		super( saxLoader );
	}

	public void startElement(
		String		uri,
		String		localName,
		String		qName,
		Attributes	attrs )
	throws SAXException
	{
		try {
			// Common XML Attributes
			String	attrId = null;
			// Scope Attributes
			// Scope References
			ICFBamTenantObj refTenant = null;
			// Relation Attributes
			String	attrName = null;
			String	attrShortName = null;
			String	attrLabel = null;
			String	attrShortDescription = null;
			String	attrDescription = null;
			String	attrDbName = null;
			String	attrSuffix = null;
			String	attrIsRequired = null;
			String	attrIsXsdContainer = null;
			String	attrIsLateResolver = null;
			String	attrRelationType = null;
			String	attrFromIndex = null;
			String	attrToIndex = null;
			String	attrNarrowed = null;
			String	attrPopDepChain = null;
			String	attrAllowAddendum = null;
			String	attrCodeVis = null;
			// Relation References
			ICFBamTenantObj refRelTenant = null;
			ICFBamSchema.RelationTypeEnum refRelationType = null;
			ICFBamTableObj refFromTable = null;
			ICFBamIndexObj refFromIndex = null;
			ICFBamTableObj refToTable = null;
			ICFBamIndexObj refToIndex = null;
			ICFBamRelationObj refNarrowed = null;
			// Attribute Extraction
			String	attrLocalName;
			int		numAttrs;
			int		idxAttr;
			final String S_ProcName = "startElement";
			final String S_LocalName = "LocalName";

			assert qName.equals( "Relation" );

			CFBamXmlLoader saxLoader = (CFBamXmlLoader)getParser();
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
			ICFBamRelationEditObj editBuff = (ICFBamRelationEditObj)schemaObj.getRelationTableObj().newInstance().beginEdit();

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
				else if( attrLocalName.equals( "DbName" ) ) {
					if( attrDbName != null ) {
						throw new CFLibUniqueIndexViolationException( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrDbName = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "Suffix" ) ) {
					if( attrSuffix != null ) {
						throw new CFLibUniqueIndexViolationException( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrSuffix = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "IsRequired" ) ) {
					if( attrIsRequired != null ) {
						throw new CFLibUniqueIndexViolationException( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrIsRequired = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "IsXsdContainer" ) ) {
					if( attrIsXsdContainer != null ) {
						throw new CFLibUniqueIndexViolationException( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrIsXsdContainer = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "IsLateResolver" ) ) {
					if( attrIsLateResolver != null ) {
						throw new CFLibUniqueIndexViolationException( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrIsLateResolver = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "RelationType" ) ) {
					if( attrRelationType != null ) {
						throw new CFLibUniqueIndexViolationException( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrRelationType = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "FromIndex" ) ) {
					if( attrFromIndex != null ) {
						throw new CFLibUniqueIndexViolationException( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrFromIndex = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "ToIndex" ) ) {
					if( attrToIndex != null ) {
						throw new CFLibUniqueIndexViolationException( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrToIndex = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "Narrowed" ) ) {
					if( attrNarrowed != null ) {
						throw new CFLibUniqueIndexViolationException( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrNarrowed = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "PopDepChain" ) ) {
					if( attrPopDepChain != null ) {
						throw new CFLibUniqueIndexViolationException( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrPopDepChain = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "AllowAddendum" ) ) {
					if( attrAllowAddendum != null ) {
						throw new CFLibUniqueIndexViolationException( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrAllowAddendum = attrs.getValue( idxAttr );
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
			if( ( attrIsRequired == null ) || ( attrIsRequired.length() <= 0 ) ) {
				throw new CFLibNullArgumentException( getClass(),
					S_ProcName,
					0,
					"IsRequired" );
			}
			if( ( attrIsXsdContainer == null ) || ( attrIsXsdContainer.length() <= 0 ) ) {
				attrIsXsdContainer = "false";
			}
			if( ( attrIsLateResolver == null ) || ( attrIsLateResolver.length() <= 0 ) ) {
				attrIsLateResolver = "false";
			}
			if( ( attrRelationType == null ) || ( attrRelationType.length() <= 0 ) ) {
				throw new CFLibNullArgumentException( getClass(),
					S_ProcName,
					0,
					"RelationType" );
			}
			if( ( attrFromIndex == null ) || ( attrFromIndex.length() <= 0 ) ) {
				throw new CFLibNullArgumentException( getClass(),
					S_ProcName,
					0,
					"FromIndex" );
			}
			if( ( attrToIndex == null ) || ( attrToIndex.length() <= 0 ) ) {
				throw new CFLibNullArgumentException( getClass(),
					S_ProcName,
					0,
					"ToIndex" );
			}
			if( ( attrCodeVis == null ) || ( attrCodeVis.length() <= 0 ) ) {
				attrCodeVis = ICFBamSchema.CodeVisibilityEnum.Public.name();
			}

			// Save named attributes to context
			CFLibXmlCoreContext curContext = getParser().getCurContext();
			if( ! CFBamXmlLoader.getProcessSchema( curContext ) ) {
				return;
			}

			curContext.putNamedValue( "Id", attrId );
			curContext.putNamedValue( "Name", attrName );
			curContext.putNamedValue( "ShortName", attrShortName );
			curContext.putNamedValue( "Label", attrLabel );
			curContext.putNamedValue( "ShortDescription", attrShortDescription );
			curContext.putNamedValue( "Description", attrDescription );
			curContext.putNamedValue( "DbName", attrDbName );
			curContext.putNamedValue( "Suffix", attrSuffix );
			curContext.putNamedValue( "IsRequired", attrIsRequired );
			curContext.putNamedValue( "IsXsdContainer", attrIsXsdContainer );
			curContext.putNamedValue( "IsLateResolver", attrIsLateResolver );
			curContext.putNamedValue( "RelationType", attrRelationType );
			curContext.putNamedValue( "FromIndex", attrFromIndex );
			curContext.putNamedValue( "ToIndex", attrToIndex );
			curContext.putNamedValue( "Narrowed", attrNarrowed );
			curContext.putNamedValue( "PopDepChain", attrPopDepChain );
			curContext.putNamedValue( "AllowAddendum", attrAllowAddendum );
			curContext.putNamedValue( "CodeVis", attrCodeVis );

			// Convert string attributes to native Cafe types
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

			String natShortName = attrShortName;
			editBuff.setOptionalShortName( natShortName );

			String natLabel = attrLabel;
			editBuff.setOptionalLabel( natLabel );

			String natShortDescription = attrShortDescription;
			editBuff.setOptionalShortDescription( natShortDescription );

			String natDescription = attrDescription;
			editBuff.setOptionalDescription( natDescription );

			String natDbName = attrDbName;
			editBuff.setOptionalDbName( natDbName );

			String natSuffix = attrSuffix;
			editBuff.setOptionalSuffix( natSuffix );

			boolean natIsRequired;
			if( attrIsRequired.equals( "true" ) || attrIsRequired.equals( "yes" ) || attrIsRequired.equals( "1" ) ) {
				natIsRequired = true;
			}
			else if( attrIsRequired.equals( "false" ) || attrIsRequired.equals( "no" ) || attrIsRequired.equals( "0" ) ) {
				natIsRequired = false;
			}
			else {
				throw new CFLibUsageException( getClass(),
					S_ProcName,
					"Unexpected IsRequired value, must be one of true, false, yes, no, 1, or 0, not \"" + attrIsRequired + "\"" );
			}
			editBuff.setRequiredIsRequired( natIsRequired );

			boolean natIsXsdContainer;
			if( attrIsXsdContainer.equals( "true" ) || attrIsXsdContainer.equals( "yes" ) || attrIsXsdContainer.equals( "1" ) ) {
				natIsXsdContainer = true;
			}
			else if( attrIsXsdContainer.equals( "false" ) || attrIsXsdContainer.equals( "no" ) || attrIsXsdContainer.equals( "0" ) ) {
				natIsXsdContainer = false;
			}
			else {
				throw new CFLibUsageException( getClass(),
					S_ProcName,
					"Unexpected IsXsdContainer value, must be one of true, false, yes, no, 1, or 0, not \"" + attrIsXsdContainer + "\"" );
			}
			editBuff.setRequiredIsXsdContainer( natIsXsdContainer );

			boolean natIsLateResolver;
			if( attrIsLateResolver.equals( "true" ) || attrIsLateResolver.equals( "yes" ) || attrIsLateResolver.equals( "1" ) ) {
				natIsLateResolver = true;
			}
			else if( attrIsLateResolver.equals( "false" ) || attrIsLateResolver.equals( "no" ) || attrIsLateResolver.equals( "0" ) ) {
				natIsLateResolver = false;
			}
			else {
				throw new CFLibUsageException( getClass(),
					S_ProcName,
					"Unexpected IsLateResolver value, must be one of true, false, yes, no, 1, or 0, not \"" + attrIsLateResolver + "\"" );
			}
			editBuff.setRequiredIsLateResolver( natIsLateResolver );

			boolean natAllowAddendum;
			if( ( attrAllowAddendum == null ) || ( attrAllowAddendum.length() <= 0 ) ) {
				natAllowAddendum = false;
			}
			else if( attrAllowAddendum.equals( "true" ) || attrAllowAddendum.equals( "yes" ) || attrAllowAddendum.equals( "1" ) ) {
				natAllowAddendum = true;
			}
			else if( attrAllowAddendum.equals( "false" ) || attrAllowAddendum.equals( "no" ) || attrAllowAddendum.equals( "0" ) ) {
				natAllowAddendum = false;
			}
			else {
				throw new CFLibUsageException( getClass(),
					S_ProcName,
					"Unexpected AllowAddendum value, must be one of true, false, yes, no, 1, or 0, not \"" + attrAllowAddendum + "\"" );
			}
			editBuff.setRequiredAllowAddendum( natAllowAddendum );

			ICFBamSchema.CodeVisibilityEnum natCodeVis = CFBamSchema.parseCodeVisibilityEnum( attrCodeVis );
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

			// Resolve and apply required Container reference

			if( scopeObj == null ) {
				throw new CFLibNullArgumentException( getClass(),
					S_ProcName,
					0,
					"scopeObj" );
			}
			else if( scopeObj instanceof ICFBamTableObj ) {
				refFromTable = (ICFBamTableObj) scopeObj;
				editBuff.setRequiredContainerFromTable( refFromTable );
				refRelTenant = (ICFBamTenantObj)editBuff.getRequiredOwnerRelTenant();
			}
			else {
				throw new CFLibUnsupportedClassException( getClass(),
					S_ProcName,
					"scopeObj",
					scopeObj,
					"ICFBamTableObj" );
			}

			// Resolve and apply Owner reference

			if( refRelTenant == null ) {
				if( scopeObj instanceof ICFBamTenantObj ) {
					refRelTenant = (ICFBamTenantObj) scopeObj;
					editBuff.setRequiredOwnerRelTenant( refRelTenant );
				}
				else {
					throw new CFLibNullArgumentException( getClass(),
						S_ProcName,
						0,
						"Owner<RelTenant>" );
				}
			}

			refTenant = refRelTenant;
			// Lookup refRelationType by key name value attr
			if( ( attrRelationType != null ) && ( attrRelationType.length() > 0 ) ) {
				refRelationType = CFBamSchema.parseRelationTypeEnum( attrRelationType );
				if( refRelationType == null ) {
					throw new CFLibNullArgumentException( getClass(),
						S_ProcName,
						0,
						"Resolve RelationType reference named \"" + attrRelationType + "\" to table RelationType" );
				}
			}
			else {
				refRelationType = null;
			}
			editBuff.setRequiredRelationType( refRelationType );

			// Lookup refFromIndex by qualified name
			if( ( attrFromIndex != null ) && ( attrFromIndex.length() > 0 ) ) {
				refFromIndex = (ICFBamIndexObj)(refFromTable.getNamedObject( attrFromIndex ) );
				if( refFromIndex == null ) {
					throw new CFLibNullArgumentException( getClass(),
						S_ProcName,
						0,
						"Resolve FromIndex reference qualified name \"" + attrFromIndex + "\" to table Index" );
				}
			}
			else {
				refFromIndex = null;
			}
			editBuff.setRequiredLookupFromIndex( refFromIndex );

			// Lookup refToIndex by qualified name
			if( ( attrToIndex != null ) && ( attrToIndex.length() > 0 ) ) {
				refToIndex = (ICFBamIndexObj)(editBuff.getNamedObject( schemaObj.getIndexTableObj().getObjQualifyingClass(),
					attrToIndex ) );
				if( refToIndex == null ) {
					throw new CFLibNullArgumentException( getClass(),
						S_ProcName,
						0,
						"Resolve ToIndex reference qualified name \"" + attrToIndex + "\" to table Index" );
				}
			}
			else {
				refToIndex = null;
			}
			editBuff.setRequiredLookupToIndex( refToIndex );
			editBuff.setRequiredLookupToTable( refToIndex.getRequiredContainerTable() );

			// Lookup refNarrowed by qualified name
			if( ( attrNarrowed != null ) && ( attrNarrowed.length() > 0 ) ) {
				refNarrowed = (ICFBamRelationObj)(editBuff.getNamedObject( schemaObj.getRelationTableObj().getObjQualifyingClass(),
					attrNarrowed ) );
				if( refNarrowed == null ) {
					throw new CFLibNullArgumentException( getClass(),
						S_ProcName,
						0,
						"Resolve Narrowed reference qualified name \"" + attrNarrowed + "\" to table Relation" );
				}
			}
			else {
				refNarrowed = null;
			}
			editBuff.setOptionalLookupNarrowed( refNarrowed );

			ICFBamRelationEditObj editRelation = editBuff;
			ICFBamRelationObj origRelation = (ICFBamRelationObj)editRelation.create();
			editRelation = null;

			curContext.putNamedValue( "Object", origRelation );

			int firstDot;
			ICFBamRelationTableObj relationTable = schemaObj.getRelationTableObj();

			if( attrPopDepChain != null ) {
				ICFBamTableObj curTable = refFromTable;
				firstDot = attrPopDepChain.indexOf( '.' );
				String nextRelationName;
				String remainder;
				if( firstDot > 0 ) {
					nextRelationName = attrPopDepChain.substring( 0, firstDot );
					remainder = attrPopDepChain.substring( firstDot + 1 );
				}
				else {
					nextRelationName = attrPopDepChain;
					remainder = null;
				}
				ICFBamRelationObj resolvedRelation = resolveInheritedRelation( relationTable, curTable, nextRelationName );
				if( resolvedRelation == null ) {
					throw new CFLibRuntimeException( getClass(),
							S_ProcName,
							getParser().getLocationInfo() + "Relation \""
								+ nextRelationName
								+ "\" not found for table \""
								+ curTable.getRequiredContainerSchemaDef().getRequiredName()
								+ "."
								+ curTable.getRequiredName()
								+ "\"" );
				}
				ICFBamPopTopDepObj origTopDep = schemaObj.getPopTopDepTableObj().newInstance();
				ICFBamPopTopDepEditObj editTopDep = (ICFBamPopTopDepEditObj)origTopDep.beginEdit();
				editTopDep.setRequiredOwnerTenant( refFromTable.getRequiredOwnerTenant() );
				editTopDep.setRequiredContainerContRelation( origRelation );
				editTopDep.setRequiredName( "PopTopDep_" + resolvedRelation.getRequiredName() );
				editTopDep.setRequiredLookupRelation( resolvedRelation );
				origTopDep = (ICFBamPopTopDepObj)editTopDep.create();

				if( remainder != null ) {
					curTable = origTopDep.getRequiredLookupRelation().getRequiredLookupToTable();
					firstDot = remainder.indexOf( '.' );
					if( firstDot > 0 ) {
						nextRelationName = remainder.substring( 0, firstDot );
						remainder = remainder.substring( firstDot + 1 );
					}
					else {
						nextRelationName = remainder;
						remainder = null;
					}
					resolvedRelation = resolveInheritedRelation( relationTable, curTable, nextRelationName );
					if( resolvedRelation == null ) {
						throw new CFLibRuntimeException( getClass(),
								S_ProcName,
								getParser().getLocationInfo() + "Relation \""
									+ nextRelationName
									+ "\" not found for table \""
									+ curTable.getRequiredContainerSchemaDef().getRequiredName()
									+ "."
									+ curTable.getRequiredName()
									+ "\"" );
					}
					ICFBamPopSubDep1Obj origSubDep1 = schemaObj.getPopSubDep1TableObj().newInstance();
					ICFBamPopSubDep1EditObj editSubDep1 = (ICFBamPopSubDep1EditObj)origSubDep1.beginEdit();
					editSubDep1.setRequiredOwnerTenant( refFromTable.getRequiredOwnerTenant() );
					editSubDep1.setRequiredContainerContPopTopDep( origTopDep );
					editSubDep1.setRequiredName( resolvedRelation.getRequiredName() );
					editSubDep1.setRequiredLookupRelation( resolvedRelation );
					origSubDep1 = (ICFBamPopSubDep1Obj)editSubDep1.create();

					if( remainder != null ) {
						curTable = origSubDep1.getRequiredLookupRelation().getRequiredLookupToTable();
						firstDot = remainder.indexOf( '.' );
						if( firstDot > 0 ) {
							nextRelationName = remainder.substring( 0, firstDot );
							remainder = remainder.substring( firstDot + 1 );
						}
						else {
							nextRelationName = remainder;
							remainder = null;
						}
						resolvedRelation = resolveInheritedRelation( relationTable, curTable, nextRelationName );
						if( resolvedRelation == null ) {
							throw new CFLibRuntimeException( getClass(),
									S_ProcName,
									getParser().getLocationInfo() + "Relation \""
										+ nextRelationName
										+ "\" not found for table \""
										+ curTable.getRequiredContainerSchemaDef().getRequiredName()
										+ "."
										+ curTable.getRequiredName()
										+ "\"" );
						}
						ICFBamPopSubDep2Obj origSubDep2 = schemaObj.getPopSubDep2TableObj().newInstance();
						ICFBamPopSubDep2EditObj editSubDep2 = (ICFBamPopSubDep2EditObj)origSubDep2.beginEdit();
						editSubDep2.setRequiredOwnerTenant( refFromTable.getRequiredOwnerTenant() );
						editSubDep2.setRequiredContainerPopSubDep1( origSubDep1 );
						editSubDep2.setRequiredName( resolvedRelation.getRequiredName() );
						editSubDep2.setRequiredLookupRelation( resolvedRelation );
						origSubDep2 = (ICFBamPopSubDep2Obj)editSubDep2.create();

						if( remainder != null ) {
							curTable = origSubDep2.getRequiredLookupRelation().getRequiredLookupToTable();
							firstDot = remainder.indexOf( '.' );
							if( firstDot > 0 ) {
								throw new CFLibRuntimeException( getClass(),
									S_ProcName,
									"Relation PopDepChain is invalid -- only 4 levels of indirection are supported" );
							}
							else {
								nextRelationName = remainder;
								remainder = null;
							}
							resolvedRelation = resolveInheritedRelation( relationTable, curTable, nextRelationName );
							if( resolvedRelation == null ) {
								throw new CFLibRuntimeException( getClass(),
										S_ProcName,
										getParser().getLocationInfo() + "Relation \""
											+ nextRelationName
											+ "\" not found for table \""
											+ curTable.getRequiredContainerSchemaDef().getRequiredName()
											+ "."
											+ curTable.getRequiredName()
											+ "\"" );
							}
							ICFBamPopSubDep3Obj origSubDep3 = schemaObj.getPopSubDep3TableObj().newInstance();
							ICFBamPopSubDep3EditObj editSubDep3 = (ICFBamPopSubDep3EditObj)origSubDep3.beginEdit();
							editSubDep3.setRequiredOwnerTenant( refFromTable.getRequiredOwnerTenant() );
							editSubDep3.setRequiredContainerPopSubDep2( origSubDep2 );
							editSubDep3.setRequiredName( resolvedRelation.getRequiredName() );
							editSubDep3.setRequiredLookupRelation( resolvedRelation );
							origSubDep3 = (ICFBamPopSubDep3Obj)editSubDep3.create();
						}
					}
				}
			}
		}
		catch( RuntimeException e ) {
			throw new RuntimeException( "Near " + getParser().getLocationInfo() + ": Caught and rethrew " + e.getClass().getSimpleName() + " - " + e.getMessage(),
				e );
		}
		catch( Error e ) {
			throw new Error( "Near " + getParser().getLocationInfo() + ": Caught and rethrew " + e.getClass().getSimpleName() + " - " + e.getMessage(),
				e );
		}
	}

	protected ICFBamRelationObj resolveInheritedRelation( ICFBamRelationTableObj relationTable, ICFBamTableObj tbl, String relName ) {
		ICFBamRelationObj curRelation;
		ICFBamRelationObj superRelation;
		ICFBamRelationObj retval = null;
		ICFBamTableObj curTable = tbl;
		while( ( retval == null ) && ( curTable != null ) ) {
			retval = relationTable.readRelationByUNameIdx( curTable.getRequiredTenantId(),
					curTable.getRequiredId(),
					relName );
			if( retval == null ) {
				Iterator<ICFBamRelationObj> relIter = curTable.getOptionalComponentsRelation().iterator();
				superRelation = null;
				while( ( superRelation == null ) && relIter.hasNext() ) {
					curRelation = relIter.next();
					if( curRelation.getRequiredRelationType() == ICFBamSchema.RelationTypeEnum.Superclass ) {
						superRelation = curRelation;
					}
				}
				if( superRelation != null ) {
					curTable = superRelation.getRequiredLookupToTable();
				}
				else {
					curTable = null;
				}
			}
		}
		return( retval );
	}

	public void endElement(
		String		uri,
		String		localName,
		String		qName )
	throws SAXException
	{
	}
}
