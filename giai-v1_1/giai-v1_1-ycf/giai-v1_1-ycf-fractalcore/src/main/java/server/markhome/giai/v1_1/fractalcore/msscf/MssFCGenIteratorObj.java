/*
 *	server.markhome.giai.v1_1.ycf - Guided Intelligence Architecture Implementation Yorkton Code Fractal 1.1.42
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *
 *	These files are part of the Guided Intelligence Architecture Implementation Project GiAI Yorkton Code Fractal 1.1.42 tool used to produce
 *	the data storage repositories that GiAI uses to track and manage world-state information.  The tool produces Java JDK 25 compatible source code
 *	with attention to the restrictions imposed by TeaVM to also produce support for JavaScript based clients.  This code base is a direct copy and refactor
 *	pass of the Alpha 20 202611290000 code that was released for Yorkton Code Fractal 2.13.42-alpha20-202611290000; only the names of the packages, directories,
 *	licensing, and virtually everything else has changed, but the essence of how the Fractal operates and provides its functionality is unchanged.  Once this version
 *	successfully runs the knowledge base and models for the GiAI 1.1 systems, Alpha 21 will be released based on this variant of the code, and the code under
 *	The github repository git://github.com/msobkow/server.markhome.giai.giaiycf will be decommissioned and no longer included in the line and source counts for
 *	the project.
 *
 *	The old 2.13 foundation library CFLib and its sub-packages becomes the foundation of the giai-v1_1-ycf-core Service interfaces and implementations; they are
 *	Licensed under the GNU Librery General Public License, Version 3.0 or later, or under a Commercial License purchased from Mark Stephen Sobkow by contacting
 *	him at mark.sobkow@gmai.com negotiating terms to cover your legal requirements for your product and tool development plans, arrange payment using Canadian
 *	legal currency transfer facilities, and receive your customized Commercial License granting permission to extend and enhance the GNU Library GPL 3.0 or
 *	later and GNU GPL 3.0 or later licensed code base.
 *
 *	Most other GiAI code is licensed under the GNU General Public License, Version 3.0 or later, or under a Commercial License purchesed from Mark Sobkow
 *	as described above, with the sole exception of the GiAISecure and GiAIInterNet Schema Definitions and their fractal and hand-written implementations,
 *	which are Licensed under the Apache 2.0 License, as they are used to form the foundations for code used to secure end development applications and systems
 *	according to national and local security considerations, and to access the InterNet according to any security restrictions required by the duly elected
 *	government of the nation in question and the implementation of the security considerations.
 *
 *	In the event that you purchase a Commercial Development License, your License will be terminated if your organization distributes the application
 *	source code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or
 *	if you violate International or Canadian Legal Restrictions on Software Development and Deployment.
 *
 *	In the event that you purchase a Commercial Distribution License, your License will be terminated if your oganization is rebranded, merged, or restructured.
 *
 *	In the event that you purchase a Transferrable Commercial License, your License is only terminated if your organization develops or produces illegal software
 *	tools and technologies according to International Treaty Law, or Laws of the Country of Canada, in accordance with the legal restrictions on Canadian
 *	Application Source Code Development, Deployment, and Distribution.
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
 *	You may obtain a copy of the Open Source Licenses supported at:
 *
    http://gnu.org/
    http://apache.org/
 *
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen
 *	Sobkow for a commercial license at mark.sobkow@gmail.com.
 *
 *	SPDX-License-Identifier: Apache-2.0-or-later
 *	SPDX-License-Identifier: LGPL-3.0-or-later
 *	SPDX-License-Identifier: GPL-3.0-or-later
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-development-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-deployment-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-distribution-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-transferrable-ethical-license
 */

package server.markhome.giai.v1_1.ycf.msscf;

import java.lang.reflect.*;
import java.io.*;
import java.net.*;
import java.security.cert.*;
import java.text.*;
import java.util.*;

import org.msscf.msscf.v2_13.cflib.CFLib.*;
import org.msscf.msscf.v2_13.cflib.CFLib.xml.*;
import org.msscf.msscf.v2_13.cfcore.CFGenKb.*;
import org.msscf.msscf.v2_13.cfcore.CFGenKbObj.*;
import org.msscf.msscf.v2_13.cfcore.CFGenKbObj.*;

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
}msscf;
