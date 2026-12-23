/*
 *	server.markhome.giai.v1_1.ycf.v3_1.busmodelcust.mssbamcf - MSS Code Factory 2.13 Custom Business Application GenKb Expansion Implementations And Engine
 *
 *	server.markhome.giai.v1_1.ycf.v3_1.busmodelcust.mssbamcf - Guided Intelligence Architecture Implementation v1.1 Yorkton Code Fractal 3.1 Custom Business Application Model Code Fractal Implementation
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *
 *	LICENSE INFORMATION
 *
 *	The GiAI 1.1 Yorkton Code Fractal 3.1 Custom Business Application Model Code Fractal Implementation source code components are Licensed under the GiAI Ethical General Public License,
 *	Version 1.1 or later, or under a GiAI Ethical Commercial License purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal
 *	requirements for your product and tool development plans, arranging payment using Canadian legal currency transfer facilities, and receiving your customized Commercial License
 *	granting permission to extend and enhance the licensed code.  The specific terms of the Commercial License grants are negotiated on a per-client basis.
 *
 *	GiAI 1.1 Yorkton Code Fractal 3.1 Custom Business Application Model Code Fractal Implementation is an "ethical" project because all of the source code requires that users, developers,
 *	integrators, or distributors of any kind that rely on this code base are required to comply with International Human Rights Treaties as signed on to by Canada and interpreted by our Supreme
 *	Court of Canada, usually through Canadian Charter of Rights cases.  The Canadian Charter of Rights isn't a perfect document, but in combination with our Treaty Agreements and Supreme Court
 *	interpretations, it provides solid guarantees of mutual respect, a healthy environment, the opportunities for personal growth and gain, the right to own property, the right to make
 *	political and religious choices as you see fit, and to expect to be treated with a modicum of courtesy in public.  These rights don't just apply to Canadian Citizens, but to anybody
 *	who is in Canada that is a Human Being regardless of race, creed, sex, or sexual orientation.  The sole exception I impose to the usual Supreme Court of Canada rulings is that the
 *	GiAI Ethical licenses DO NOT recognize the use of the "Notwithstanding Clause" of the Canadian Constitution to override the HUMAN RIGHTS guaranteed by the Canadian Charter of Rights.
 *	Human Rights are endemic to being a human being and may NOT be overridden nor taken away at the stroke of a pen by any level of government in Canada or elsewhere.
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

package server.markhome.giai.v1_1.ycf.v3_1.busmodelcust.mssbamcf;

import java.util.*;

import server.markhome.giai.v1_1.ycf.v2_13.cflib.cflib.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfbam.cfbam.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfbam.cfbamobj.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfcore.cfgenkbobj.icfgenkbdefclassobj;
import server.markhome.giai.v1_1.ycf.v2_13.cfcore.msscf.msscfengine;

public class MSSBamCFIndexColObj
{
	public MSSBamCFIndexColObj() {
	}

	protected static ICFBamTableColObj probeForFromColumn( ICFBamTableObj searchTable,
		ICFBamSchema.RelationTypeEnum relationType,
		boolean isNullable,
		ICFBamValueObj typeSpec )
	{
		ICFBamRelationObj searchSuperRelation = MSSBamCFTableObj.getSuperClassRelation( searchTable );
		if( searchSuperRelation != null ) {
			ICFBamTableColObj superValue = probeForFromColumn( searchSuperRelation.getRequiredLookupToTable(),
				relationType,
				isNullable,
				typeSpec );
			if( superValue != null ) {
				return( superValue );
			}
		}

		ICFBamRelationObj relation;
		ICFBamRelationColObj relationCol;
		ICFBamIndexColObj fromCol;
		ICFBamValueObj dataCol;
		ICFBamTableColObj fromTableCol;
		Iterator<ICFBamRelationObj> iterRelations = searchTable.getOptionalComponentsRelation().iterator();
		Iterator<ICFBamRelationColObj> iterRelationColumns;

		while( iterRelations.hasNext() ) {
			relation = iterRelations.next();
			if( relation.getRequiredRelationType() == relationType ) {
				iterRelationColumns = relation.getOptionalComponentsColumns().iterator();
				while( iterRelationColumns.hasNext() ) {
					relationCol = iterRelationColumns.next();
					fromCol = relationCol.getRequiredLookupFromCol();
					dataCol = fromCol.getRequiredLookupColumn();
					if( dataCol instanceof ICFBamTableColObj ) {
						fromTableCol = (ICFBamTableColObj)dataCol;
						if( fromTableCol.getRequiredIsNullable() == isNullable ) {
							if( fromTableCol.getRequiredParentDataType() == typeSpec ) {
								return( fromTableCol );
							}
						}
					}
				}
			}
		}

		return( null );
	}

	protected static ICFBamTableColObj probeForFromColumn( ICFBamTableObj searchTable,
		String relationTypeName,
		boolean isNullable,
		ICFBamValueObj typeSpec )
	{
		ICFBamSchema.RelationTypeEnum relationType = CFBamSchema.parseRelationTypeEnum( relationTypeName ); 
		if( relationType == null ) {
			throw new CFLibNullArgumentException( CFBamIndexColObj.class,
				"probeForFromColumn",
				1,
				"Resolution of RelationType " + relationTypeName );
		}
		return( probeForFromColumn( searchTable, relationType, isNullable, typeSpec ) );
	}

	public static ICFBamValueObj getWidestLookupColumn( ICFBamIndexColObj targetIndexCol, MSSBamCFGenContext genContext )
	{
		final String S_ProcName = "CFBamIndexColObj.getWidestLookupColumn() ";

		MssCFEngine genEngine = genContext.getGenEngine();

		/*
		 *	In order to implement the named lookups, what I need
		 *	to do is iterate through the columns of the lookup,
		 *	then for each one, pop to the top tabledef and search for
		 *	a matching inherited mandatory column type and use that
		 *	to pass the argument.
		 *
		 *	If no mandatory column is found, then an optional one
		 *	will be searched for.
		 *
		 *	I think I'll call the GEL verb SatisfyWidestLookupColumn
		 *	for a scope of IndexColumn, on the assumption that you're
		 *	iterating through the columns of the LookupIndex when
		 *	invoking this specialized verb.  The widest specification
		 *	is the one closest to the base class, not the first one
		 *	encountered in the inheritance tree.  Thus this will need
		 *	to be a recursive function that only considers the current
		 *	table's columns if the superclass could not find a match.
		 *
		 *	The first pass should only consider columns which are in the
		 *	Owner relationships of the table hierarchy.  Then a second
		 *	pass which considers columns of the Container relationships
		 *	should be performed.  The required passes should be made before
		 *	any optional passes are made.
		 *
		 *	Only if we can't resolve the column using an Owner or Container
		 *	relationship should we widen the search to general columns.
		 */

		// Determine the target column type

		ICFBamValueObj targetColumn = targetIndexCol.getRequiredLookupColumn();

		ICFBamValueObj typeSpec;
		if( targetColumn instanceof ICFBamTableColObj ) {
			typeSpec = ((ICFBamTableColObj)targetColumn).getRequiredParentDataType();
		}
		else {
			genEngine.getLog().message( S_ProcName + "Can only resolve TableCol columns, not "
				+ targetColumn.getClass().getSimpleName() + " "
				+ targetColumn.getRequiredContainerScope().getObjName() + "." + targetColumn.getRequiredName() );
			return( null );
		}

		// Emulate a "poptop Table" to get the table to be searched

		String goalTypeName = "Table";
		ICFGenKbDefClassObj goalType = genEngine.getDefClassTableObj().readDefClassByNameIdx(goalTypeName);
		if( goalType == null ) {
			genEngine.getLog().message( S_ProcName + "Could not find goal class \"" + goalTypeName + "\""
				+ "\" is invalid" );
			return( null );
		}

		ICFGenKbDefClassObj	objectDefType = genEngine.getDefClassTableObj().readDefClassByNameIdx( "Object" );
		if( objectDefType == null ) {
			genEngine.getLog().message( S_ProcName + "Could not find object type \"Object\". \"" );
			return( null );
		}

		MSSBamCFGenContext goalContext = genContext;
		MSSBamCFGenContext prevContext;
		MSSBamCFGenContext topContext = null;
		String searchTypeName;
		ICFGenKbDefClassObj searchType;

		while (goalContext != null) {
			searchTypeName = goalContext.getRequiredLookupGenDef().getRequiredName();
			searchType = genEngine.getDefClassTableObj().readDefClassByNameIdx(searchTypeName);
			if( searchType == null ) {
				genEngine.getLog().message( S_ProcName + "Could not find search class \"" + searchTypeName + "\"." );
				return( null );
			}

			while ( (searchType != null ) && ( searchType != goalType )) {
				if( searchType != objectDefType ) {
					searchType = searchType.getOptionalParentBaseDefClass();
				}
				else {
					searchType = null;
				}
			}

			if (searchType != null) {
				// The goal context definition derives from the target type
				topContext = goalContext;
			}

			prevContext = (MSSBamCFGenContext)goalContext.getPrevContext();
			if (prevContext != goalContext) {
				goalContext = prevContext;
			}
			else {
				goalContext = null;
			}
		}

		if (topContext == null) {
			genEngine.getLog().message( S_ProcName + "Could not find top context with a definition derived from \"" + goalTypeName + "\"");
			return (null);
		}

		ICFBamTableObj searchTable;
		ICFLibAnyObj refDef = topContext.getGenDef();
		if( refDef instanceof ICFBamTableObj ) {
			searchTable = (ICFBamTableObj)refDef;
		}
		else {
			genEngine.getLog().message( S_ProcName + "Top context says it has a definition derived from \"" + goalTypeName + "\", but returned an "
				+ refDef.getClass().getSimpleName() );
			return (null);
		}

		// Search for the shallowest required Owner attribute derived from the specified data type
		// If not found, search for the shallowest required Container attribute derived from the specified data type
		// If not found, search for the shallowest required Parent attribute derived from the specified data type
		// If not found, search for the shallowest required Lookup attribute derived from the specified data type
		// If not found, search for the shallowest optional Owner attribute derived from the specified data type
		// If not found, search for the shallowest optional Container attribute derived from the specified data type
		// If not found, search for the shallowest optional Parent attribute derived from the specified data type
		// If not found, search for the shallowest optional Lookup attribute derived from the specified data type
		// If not found, barf

		ICFBamTableColObj matchingTableCol = probeForFromColumn( searchTable, "Owner", false, typeSpec );
		if( matchingTableCol != null ) {
			return( matchingTableCol );
		}

		matchingTableCol = probeForFromColumn( searchTable, "Container", false, typeSpec );
		if( matchingTableCol != null ) {
			return( matchingTableCol );
		}

		matchingTableCol = probeForFromColumn( searchTable, "Parent", false, typeSpec );
		if( matchingTableCol != null ) {
			return( matchingTableCol );
		}

		matchingTableCol = probeForFromColumn( searchTable, "Lookup", false, typeSpec );
		if( matchingTableCol != null ) {
			return( matchingTableCol );
		}

		matchingTableCol = probeForFromColumn( searchTable, "Owner", true, typeSpec );
		if( matchingTableCol != null ) {
			return( matchingTableCol );
		}

		matchingTableCol = probeForFromColumn( searchTable, "Container", true, typeSpec );
		if( matchingTableCol != null ) {
			return( matchingTableCol );
		}

		matchingTableCol = probeForFromColumn( searchTable, "Parent", true, typeSpec );
		if( matchingTableCol != null ) {
			return( matchingTableCol );
		}

		matchingTableCol = probeForFromColumn( searchTable, "Lookup", true, typeSpec );
		if( matchingTableCol != null ) {
			return( matchingTableCol );
		}

		genEngine.getLog().message( S_ProcName + "Could not find a matching " + searchTable.getRequiredName() + " column for type spec \"" + typeSpec.getRequiredName() + "\"" );
		return( null );
	}
}
