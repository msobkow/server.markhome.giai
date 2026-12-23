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

import server.markhome.giai.v1_1.ycf.v2_13.cflib.cflib.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfcore.msscf.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfbam.cfbamobj.*;

public class MSSBamCFGenBindBaseModelAtomClass
	extends MssCFGenBindObj
{
	@SuppressWarnings("unused")
	private static final long serialVersionUID = 1L;

	public MSSBamCFGenBindBaseModelAtomClass() {
		super();
	}

	public MSSBamCFGenBindBaseModelAtomClass(
		MSSBamCFEngine argSchema,
		String toolset,
		String scopeDefClassName,
		String genDefClassName,
		String itemName)
	{
		super( argSchema, toolset, scopeDefClassName, genDefClassName, itemName);
	}

	public String expandBody( MssCFGenContext genContext ) {
		ICFLibAnyObj genDef;
		final String S_ProcName = "expandBody";

		if (genContext == null) {
			throw new CFLibNullArgumentException( getClass(),
				S_ProcName,
				1,
				"genContext" );
		}

		genDef = genContext.getGenDef();
		if (genDef == null) {
			throw new CFLibNullArgumentException( getClass(),
				S_ProcName,
				0,
				"genContext.GenDef" );
		}

		String ret = recurseExpandBody( genDef );
		return( ret );
	}

	private String recurseExpandBody( ICFLibAnyObj genDef )
	{
		String		ret = null;
		final String S_ProcName = "recurseExpandBody";

		if( genDef instanceof ICFBamAtomObj ) {
			if( genDef instanceof ICFBamBlobDefObj ) {
				ret = "BlobDef";
			}
			else if( genDef instanceof ICFBamBoolDefObj ) {
				ret = "BoolDef";
			}
			else if (genDef instanceof ICFBamId16GenObj) {
				ret = "Id16Gen";
			}
			else if (genDef instanceof ICFBamId32GenObj) {
				ret = "Id32Gen";
			}
			else if (genDef instanceof ICFBamId64GenObj) {
				ret = "Id64Gen";
			}
			else if (genDef instanceof ICFBamDbKeyHash128GenObj) {
				ret = "DbKeyHash128Gen";
			}
			else if (genDef instanceof ICFBamDbKeyHash160GenObj) {
				ret = "DbKeyHash160Gen";
			}
			else if (genDef instanceof ICFBamDbKeyHash224GenObj) {
				ret = "DbKeyHash224Gen";
			}
			else if (genDef instanceof ICFBamDbKeyHash256GenObj) {
				ret = "DbKeyHash256Gen";
			}
			else if (genDef instanceof ICFBamDbKeyHash384GenObj) {
				ret = "DbKeyHash384Gen";
			}
			else if (genDef instanceof ICFBamDbKeyHash512GenObj) {
				ret = "DbKeyHash512Gen";
			}
			else if (genDef instanceof ICFBamUuid6GenObj) {
				ret = "Uuid6Gen";
			}
			else if (genDef instanceof ICFBamUuidGenObj) {
				ret = "UuidGen";
			}
			else if (genDef instanceof ICFBamEnumDefObj) {
				ret = "EnumDef";
			}
			else if (genDef instanceof ICFBamUInt16DefObj) {
				ret = "UInt16Def";
			}
			else if (genDef instanceof ICFBamUInt32DefObj) {
				ret = "UInt32Def";
			}
			else if (genDef instanceof ICFBamUInt64DefObj) {
				ret = "UInt64Def";
			}
			else if (genDef instanceof ICFBamInt16DefObj) {
				ret = "Int16Def";
			}
			else if( genDef instanceof ICFBamInt32DefObj ) {
				ret = "Int32Def";
			}
			else if( genDef instanceof ICFBamInt64DefObj ) {
				ret = "Int64Def";
			}
			else if( genDef instanceof ICFBamFloatDefObj ) {
				ret = "FloatDef";
			}
			else if( genDef instanceof ICFBamDoubleDefObj ) {
				ret = "DoubleDef";
			}
			else if( genDef instanceof ICFBamNumberDefObj ) {
				ret = "NumberDef";
			}
			else if (genDef instanceof ICFBamNmTokensDefObj)
			{
				ret = "NmTokensDef";
			}
			else if (genDef instanceof ICFBamNmTokenDefObj) {
				ret = "NmTokenDef";
			}
			else if (genDef instanceof ICFBamTokenDefObj) {
				ret = "TokenDef";
			}
			else if (genDef instanceof ICFBamStringDefObj) {
				ret = "StringDef";
			}
			else if( genDef instanceof ICFBamTextDefObj ) {
				ret = "TextDef";
			}
			else if( genDef instanceof ICFBamDateDefObj ) {
				ret = "DateDef";
			}
			else if( genDef instanceof ICFBamTimeDefObj ) {
				ret = "TimeDef";
			}
			else if( genDef instanceof ICFBamTimestampDefObj ) {
				ret = "TimestampDef";
			}
			else if (genDef instanceof ICFBamTZDateDefObj) {
				ret = "TZDateDef";
			}
			else if (genDef instanceof ICFBamTZTimeDefObj) {
				ret = "TZTimeDef";
			}
			else if (genDef instanceof ICFBamTZTimestampDefObj) {
				ret = "TZTimestampDef";
			}
			else if (genDef instanceof ICFBamDbKeyHash128DefObj) {
				ret = "DbKeyHash128Def";
			}
			else if (genDef instanceof ICFBamDbKeyHash160DefObj) {
				ret = "DbKeyHash160Def";
			}
			else if (genDef instanceof ICFBamDbKeyHash224DefObj) {
				ret = "DbKeyHash224Def";
			}
			else if (genDef instanceof ICFBamDbKeyHash256DefObj) {
				ret = "DbKeyHash256Def";
			}
			else if (genDef instanceof ICFBamDbKeyHash384DefObj) {
				ret = "DbKeyHash384Def";
			}
			else if (genDef instanceof ICFBamDbKeyHash512DefObj) {
				ret = "DbKeyHash512Def";
			}
			else if (genDef instanceof ICFBamUuid6DefObj) {
				ret = "Uuid6Def";
			}
			else if( genDef instanceof ICFBamUuidDefObj ) {
				ret = "UuidDef";
			}
			else
			{
				throw new RuntimeException( S_ProcName + "Instance of "
					+ genDef.getClass().getSimpleName()
					+ " is not recognized");
			}
		}
		else if( genDef instanceof ICFBamTableColObj ) {
			ICFLibAnyObj dataDef = ((ICFBamTableColObj)genDef).getRequiredParentDataType();
			if (dataDef == null)
			{
				throw new RuntimeException(S_ProcName + "TableColDef.getLookupData() is null");
			}
			ret = recurseExpandBody( dataDef );
		}
		else if( genDef instanceof ICFBamIndexColObj ) {
			ICFLibAnyObj dataDef = ((ICFBamIndexColObj)genDef).getRequiredLookupColumn();
			if (dataDef == null)
			{
				throw new RuntimeException(S_ProcName + "IndexColDef.getRequiredLookupColumn() is null");
			}
			ret = recurseExpandBody(dataDef);
		}
		else {
			throw new RuntimeException(S_ProcName + "Instance of "
				+ genDef.getClass().getSimpleName()
				+ " does not derive from a supported definition class"  );
		}

		return( ret );
	}	
}
