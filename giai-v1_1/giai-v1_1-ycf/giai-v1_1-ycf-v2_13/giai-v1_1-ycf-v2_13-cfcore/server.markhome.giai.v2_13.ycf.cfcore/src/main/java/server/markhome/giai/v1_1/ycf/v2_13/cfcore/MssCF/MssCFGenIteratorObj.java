/*
 *	server.markhome.giai.v1_1.ycf.v2_13.cfcore - Guided Intelligence Architecture Implementation v1.1 Yorkton Code Fractal 2.13 Code Fractal Core
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mail:mark.sobkow@gmail.com)
 *
 *	LICENSE INFORMATION
 *
 *	The GiAI 1.1 Yorkton Code Fractal 2.13 Code Fractal Core source code components are Licensed under the GiAI Ethical General Public License, Version 1.1 or later,
 *	or under a GiAI Ethical Commercial License, Version 1.1 or later (see samples for details about what capabilties each Commercial License grants.) To purchase GiAI 1.1 Ethical Commercial
 *	Licenses, contact Mark Stephen Sobkow at mail:mark.sobkow@gmail.com and negotiate terms to cover your legal requirements for your product and tool development plans, arrange payment
 *	using Canadian legal currency transfer facilities, and receive your customized Commercial License granting permission to extend, enhance, and possibly modify the licensed code.  The
 *	specific terms of the Commercial License grants are negotiated on a per-client basis.
 *
 *	GiAI 1.1 Yorkton Code Fractal 2.13 Code Fractal Core is an "ethical" projects because all of the source code requires that users, developers, integrators, or distributors of any kind that
 *	rely on this code base are required to comply with International Human Rights Treaties as signed on to by Canada and interpreted by our Supreme Court of Canada, usually through Canadian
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

package server.markhome.giai.v1_1.ycf.v2_13.cfcore;

import java.lang.reflect.*;
import java.io.*;
import java.net.*;
import java.security.cert.*;
import java.text.*;
import java.util.*;

import server.markhome.giai.v1_1.ycf.v2_13.cflib.cflib.*;
import server.markhome.giai.v1_1.ycf.v2_13.cflib.cflib.xml.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfcore.cfgenkb.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfcore.cfgenkbobj.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfcore.cfgenkbobj.*;

public class MssCFGenIteratorObj
extends CFGenKbGenIteratorObj
{
	protected ICFGenKbDefClassObj detailClass = null;
	public ICFGenKbDefClassObj getDetailClass() {
		return (detailClass);
	}

	public void setDetailClass( ICFGenKbDefClassObj value ) {
		final String S_ProcName = "MssCFGenIteratorObj.setDetailClass() ";
		if (value == null)
		{
			throw new RuntimeException(S_ProcName + "CFGenIteratorObj.DetailClass.Set() argument is null");
		}
		detailClass = value;
	}

	protected ICFGenKbDefClassObj requiredLookupDetailDef = null;
	public ICFGenKbDefClassObj getRequiredLookupDetailDef() {
		return (requiredLookupDetailDef);
	}

	public void setRequiredLookupDetailDef( ICFGenKbDefClassObj value ) {
		requiredLookupDetailDef = value;
	}

	public MssCFGenIteratorObj() {
		super();
	}

	public MssCFGenIteratorObj(MssCFEngine schema) {
		super( schema );
	}

	public MssCFGenIteratorObj(
		MssCFEngine engine,
		String toolset,
		String scopeDefClassName,
		String genDefClassName,
		String itemName,
		String detailClassName )
	{
		super( engine );

		requiredLookupToolSet = schema.getToolSetTableObj().readToolSetByNameIdx(toolset);
		CFGenKbGenItemBuff genItemRec = getGenItemBuff();

		genItemRec.setRequiredToolSetId( requiredLookupToolSet.getRequiredId() );

		if (scopeDefClassName != null && scopeDefClassName.length() > 0) {
			if (scopeDefClassName.equals("*")) {
				scopeDefClassName = "Object";
			}
			else {
				scopeDefClassName = engine.fixGenDefName( scopeDefClassName );
			}
			optionalLookupScopeDef = schema.getDefClassTableObj().readDefClassByNameIdx(scopeDefClassName);
			genItemRec.setOptionalScopeDefId( optionalLookupScopeDef.getRequiredId() );
		}
		else {
			optionalLookupScopeDef = null;
			genItemRec.setOptionalScopeDefId( null );
		}

		genDefClassName = engine.fixGenDefName( genDefClassName );
		requiredLookupGenDef = schema.getDefClassTableObj().readDefClassByNameIdx(genDefClassName);
		genItemRec.setRequiredGenDefId( requiredLookupGenDef.getRequiredId() );

		genItemRec.setRequiredName( itemName );

		requiredLookupDetailDef = schema.getDefClassTableObj().readDefClassByNameIdx( detailClassName );
	}

	/**
	 *	Get an enumeration of the members of the detail set/list
	 *
	 *	@return	Enumeration
	 */
	public ListIterator<ICFLibAnyObj> enumerateDetails(MssCFGenContext genContext) {
		final String S_ProcName = "MssCFGenIteratorObj.enumerateDetails() ";
		throw new RuntimeException( S_ProcName + "Override not implemented yet");
	}

	/**
	 *	Iterators should NOT be expanded like other items.
	 *
	 *	@return	String
	 */
	public String expandBody( MssCFGenContext genContext ) {
		final String S_ProcName = "MssCFGenIteratorObj.expandBody() ";
		throw new RuntimeException( S_ProcName + "MssCFGenIterator instances can not be expanded directly" );
	}	

	/**
	 *	Expanding an iterator using Each syntax requires a rule to be applied for each element
	 *	of the iteration.
	 *
	 *	@param		genContext		The CFGenContext of the iteration
	 *	@param		body				The String defining the body to expand for each element.
	 *
	 *	@return	String
	 */
	public String expandEach( MssCFGenContext genContext, String body )
	{
		String subExpansion = null;
		MssCFGenContext subContext = null;
		String subClassName = null;
		ICFLibAnyObj elt = null;
		Iterator<ICFLibAnyObj>	e;
		List<ICFLibAnyObj> v = null;
		String ret = "";
		final String S_ProcName = "CFGenIteratorObj.expandEach() ";

		if( genContext == null ) {
			throw new RuntimeException( S_ProcName + "genContext is null" );
		}

		if( ( body == null ) || ( 0 == body.length()) ) {
			throw new RuntimeException( S_ProcName + "body is null" );
		}

		//	getDetailList() is used to ensure that the element list is of the proper detail type

		v = getDetailList( genContext );
		if( v == null ) {
			throw new RuntimeException( S_ProcName + "getDetailList() returned a null vector" );
		}

		//	Get the attributes of the generation context for creating sub-contexts

		subClassName = getDetailClass().getRequiredName();

		ICFGenKbGenItemObj genItem;
		e = v.iterator();
		while( e.hasNext() ) {
			elt = e.next();
			if( elt instanceof ICFGenKbGenItemObj ) {
				genItem = (ICFGenKbGenItemObj)elt;
				subContext = genContext.getGenEngine().getGenContextFactory().newGenContext( genContext.getGeneratingBuild(),
					genContext,
					subClassName,
					elt );
				subExpansion = subContext.expandItemBody( genItem );
				if( subExpansion != null ) {
					ret = ret + subExpansion;
				}
			}
			else {
				throw new RuntimeException( S_ProcName + "Expected element to be an ICFGenKbGenItemObj, not a " + elt.getClass().getSimpleName() );
			}
		}

		//	Return the final expansion string

		return( ret );
	}	

	/**
	 *	Get a vector of the enumerated details so that the expansion engine knows how many details there are.
	 *	Ideally the elements of the enumerateDetails() enumeration would check to ensure that the elements
	 *	are instances of _DetailClass.  Unfortunately the <tt>instanceof</tt> operator only works with a
	 *	constant Class, not a dynamic Class instance.
	 *
	 *	@param		genContext		CFGenContext
	 *
	 *	@return	Vector
	 */
	public List<ICFLibAnyObj> getDetailList( MssCFGenContext genContext ){
		ICFLibAnyObj elt;
		List<ICFLibAnyObj> ret = null;
		ListIterator<ICFLibAnyObj> e;
		final String S_ProcName = "CFGenIteratorObj.getDetailList() ";

		if( genContext == null ) {
			throw new RuntimeException( S_ProcName + "genContext is null" );
		}

		e = enumerateDetails( genContext );
		ret = new ArrayList<ICFLibAnyObj>();

		while( e.hasNext() ) {
			elt = e.next();
			ret.add( elt );
		}

		return( ret );
	}
}
