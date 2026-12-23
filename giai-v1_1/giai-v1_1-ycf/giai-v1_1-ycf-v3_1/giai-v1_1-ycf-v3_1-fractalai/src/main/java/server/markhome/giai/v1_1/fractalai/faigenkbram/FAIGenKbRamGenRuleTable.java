/*
 *	server.markhome.giai.v1_1.ycf.v3_1.faikb.faikb - Guided Intelligence Architecture Implementation v1.1 Yorkton Code Fractal 3.1 Custom Fractal Artificial Intelligence Services
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mail:mark.sobkow@gmail.com)
 *
 *	These files are part of the Guided Intelligence Architecture Implementation Project GiAI 1.1 Yorkton Code Fractal 3.1 tool used to produce
 *	the data storage repositories that GiAI uses to track and manage world-state information.  The tool produces Java JDK 25 compatible source code
 *	with attention to the restrictions imposed by TeaVM to also produce support for JavaScript based clients. Otherwise, this is a refactoring of the 2.13 code base.
 *	When this version runs successfully and is ready to take over, the old 2.13 code base will be decommissioned.
 *
 *	The initial refactoring and rework of the old CFCore code sees it becoming the fractalai module, with all of the member classes predictably using "FAI" in their
 *	names to distinguish themselves from other code modules when in use by programmers and system implementations base on the new services available.  Only the essence
 *	of CFCore will remain in the logic of how Contexts are constructed in nested call stacks of ScopeDef references and relies on the combination of the name, the table
 *	interface of the current GenDef, and the table interface of the scoping ScopeDef to search for matching invocation candidates during processing of the system.  This
 *	core code will see a bit of modification with the use of an "expects" feature for the GenItem implementations that specify what kind of GenRule is expected by the item
 *	and how to process that particular type of GenItem when encountered.  This in turn will be used to implement a revisioning of the "switch" operative that filters the
 *	candidates found by the possible supported expects clauses, complaining if none of the expects clauses matches the data, and using the expects handler for that
 *	category of information to process the expansion of the switch operative. As the expansion is itself a compiled GelItem or GelItemSequence, it can implement whatever
 *	logic you like. I'm thinking of a highly specialized type of switch statement in the future GEL syntax:
 *
 *		switch Verb case ValueOrNameOfVerbToEvaluate minconfidence m maxcondidence x VerbToFire [case ...] [default VerbToFire]
 *
 *	Similarly, the other common GEL expansion constructs will be enhanced with confidence evaluation:
 *
 *		reference minconfidence m maxconfidence x EvalReferenceVerb nonoverlapping-minconfidence m2 nonoverlapping-maxconfidence x2 EvalReferenceVerb2 [default EvalReferenceVerbDefault]
 *
 *	Generally embedded confidence specifications on individual rules will evaluate the confidence of the current GenDef as specified by the confidence evaluation
 *	specifications for the GenDef in the system. If there is a confidence calculation specified for the rule itself, that value is considered when deciding which
 *	case(s) to fire, and if not, the default confidence calculations for the GenDef's Oid are evaluated to decide which case(s) to fire. Note that at least one of
 *	minconfidence and maxconfidence must be specified in all cases, that minconfidence must be less than or equal to maxconfidence, and that the system groups the
 *	confidence cases by minconfidence, sub-sorted by maxconfidence, and evaluates any qualified expansion firings in that sequence of operation. There is no longer
 *	going to be a presumption of only firing one expansion in response to a rule being triggered.  Personally, I think this is the most powerful Guided Intelligence
 *	Architecture Implementation feature to ever be added since the concept of CFCore was initially proven viable, and, once suitably tuned, highly performant.
 *
 *		minconfidence m maxconfidence x VerbToFire nonoverlapping-minconfidence m2 nonoverlapping-maxconfidence x2 VerbToFire2 [default VerbToFireDefault]
 *
 *	GiAI 1.1 Yorkton Code Fractal 3.1 Custom Fractal Artificial Intelligence Services is an "ethical" project because all of the source code requires that users, developers,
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
 *	SPDX-License-Identifier: LicenseRef-GiAI-1.1-Ethical-Library-General-Public-License
 */

package server.markhome.giai.v1_1.ycf.v3_1.faikb.faikb;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.util.*;
import org.apache.commons.codec.binary.Base64;
import server.markhome.giai.v1_1.ycf.v2_13.cflib.cflib.*;
import server.markhome.giai.v1_1.ycf.v2_13.cflib.cflib.xml.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfcore.cfgenkb.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfcore.cfgenkbobj.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfcore.cfgenkbobj.*;

/*
 *	CFGenKbRamGenRuleTable in-memory RAM DbIO implementation
 *	for GenRule.
 */
public class CFGenKbRamGenRuleTable
	implements ICFGenKbGenRuleTable
{
	private ICFGenKbSchema schema;
	private Map< CFGenKbGenItemPKey,
				CFGenKbGenRuleBuff > dictByPKey
		= new HashMap< CFGenKbGenItemPKey,
				CFGenKbGenRuleBuff >();
	private Map< CFGenKbGenRuleByBodyIdxKey,
				Map< CFGenKbGenItemPKey,
					CFGenKbGenRuleBuff >> dictByBodyIdx
		= new HashMap< CFGenKbGenRuleByBodyIdxKey,
				Map< CFGenKbGenItemPKey,
					CFGenKbGenRuleBuff >>();

	public CFGenKbRamGenRuleTable( ICFGenKbSchema argSchema ) {
		schema = argSchema;
	}

	public void createGenRule( CFGenKbAuthorization Authorization,
		CFGenKbGenRuleBuff Buff )
	{
		final String S_ProcName = "createGenRule";
		schema.getTableGenItem().createGenItem( Authorization,
			Buff );
		CFGenKbGenItemPKey pkey = schema.getFactoryGenItem().newPKey();
		pkey.setClassCode( Buff.getClassCode() );
		pkey.setRequiredTenantId( Buff.getRequiredTenantId() );
		pkey.setRequiredCartridgeId( Buff.getRequiredCartridgeId() );
		pkey.setRequiredItemId( Buff.getRequiredItemId() );
		CFGenKbGenRuleByBodyIdxKey keyBodyIdx = schema.getFactoryGenRule().newBodyIdxKey();
		keyBodyIdx.setOptionalBodyTenantId( Buff.getOptionalBodyTenantId() );
		keyBodyIdx.setOptionalBodyGelCacheId( Buff.getOptionalBodyGelCacheId() );
		keyBodyIdx.setOptionalBodyGelId( Buff.getOptionalBodyGelId() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFLibPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		// Validate foreign keys

		{
			boolean allNull = true;
			allNull = false;
			allNull = false;
			allNull = false;
			if( ! allNull ) {
				if( null == schema.getTableGenItem().readDerivedByItemIdIdx( Authorization,
						Buff.getRequiredTenantId(),
						Buff.getRequiredCartridgeId(),
						Buff.getRequiredItemId() ) )
				{
					throw new CFLibUnresolvedRelationException( getClass(),
						S_ProcName,
						"Superclass",
						"SuperClass",
						"GenItem",
						null );
				}
			}
		}

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		Map< CFGenKbGenItemPKey, CFGenKbGenRuleBuff > subdictBodyIdx;
		if( dictByBodyIdx.containsKey( keyBodyIdx ) ) {
			subdictBodyIdx = dictByBodyIdx.get( keyBodyIdx );
		}
		else {
			subdictBodyIdx = new HashMap< CFGenKbGenItemPKey, CFGenKbGenRuleBuff >();
			dictByBodyIdx.put( keyBodyIdx, subdictBodyIdx );
		}
		subdictBodyIdx.put( pkey, Buff );

	}

	public CFGenKbGenRuleBuff readDerived( CFGenKbAuthorization Authorization,
		CFGenKbGenItemPKey PKey )
	{
		final String S_ProcName = "CFGenKbRamGenRule.readDerived";
		CFGenKbGenItemPKey key = schema.getFactoryGenItem().newPKey();
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredCartridgeId( PKey.getRequiredCartridgeId() );
		key.setRequiredItemId( PKey.getRequiredItemId() );
		CFGenKbGenRuleBuff buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	public CFGenKbGenRuleBuff lockDerived( CFGenKbAuthorization Authorization,
		CFGenKbGenItemPKey PKey )
	{
		final String S_ProcName = "CFGenKbRamGenRule.readDerived";
		CFGenKbGenItemPKey key = schema.getFactoryGenItem().newPKey();
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredCartridgeId( PKey.getRequiredCartridgeId() );
		key.setRequiredItemId( PKey.getRequiredItemId() );
		CFGenKbGenRuleBuff buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	public CFGenKbGenRuleBuff[] readAllDerived( CFGenKbAuthorization Authorization ) {
		final String S_ProcName = "CFGenKbRamGenRule.readAllDerived";
		CFGenKbGenRuleBuff[] retList = new CFGenKbGenRuleBuff[ dictByPKey.values().size() ];
		Iterator< CFGenKbGenRuleBuff > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	public CFGenKbGenRuleBuff[] readDerivedByTenantIdx( CFGenKbAuthorization Authorization,
		long TenantId )
	{
		final String S_ProcName = "CFGenKbRamGenItem.readDerivedByTenantIdx";
		CFGenKbGenItemBuff buffList[] = schema.getTableGenItem().readDerivedByTenantIdx( Authorization,
			TenantId );
		if( buffList == null ) {
			return( null );
		}
		else {
			CFGenKbGenItemBuff buff;
			ArrayList<CFGenKbGenRuleBuff> filteredList = new ArrayList<CFGenKbGenRuleBuff>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof CFGenKbGenRuleBuff ) ) {
					filteredList.add( (CFGenKbGenRuleBuff)buff );
				}
			}
			return( filteredList.toArray( new CFGenKbGenRuleBuff[0] ) );
		}
	}

	public CFGenKbGenRuleBuff[] readDerivedByCartIdx( CFGenKbAuthorization Authorization,
		long TenantId,
		long CartridgeId )
	{
		final String S_ProcName = "CFGenKbRamGenItem.readDerivedByCartIdx";
		CFGenKbGenItemBuff buffList[] = schema.getTableGenItem().readDerivedByCartIdx( Authorization,
			TenantId,
			CartridgeId );
		if( buffList == null ) {
			return( null );
		}
		else {
			CFGenKbGenItemBuff buff;
			ArrayList<CFGenKbGenRuleBuff> filteredList = new ArrayList<CFGenKbGenRuleBuff>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof CFGenKbGenRuleBuff ) ) {
					filteredList.add( (CFGenKbGenRuleBuff)buff );
				}
			}
			return( filteredList.toArray( new CFGenKbGenRuleBuff[0] ) );
		}
	}

	public CFGenKbGenRuleBuff[] readDerivedByRuleTypeIdx( CFGenKbAuthorization Authorization,
		short RuleTypeId )
	{
		final String S_ProcName = "CFGenKbRamGenItem.readDerivedByRuleTypeIdx";
		CFGenKbGenItemBuff buffList[] = schema.getTableGenItem().readDerivedByRuleTypeIdx( Authorization,
			RuleTypeId );
		if( buffList == null ) {
			return( null );
		}
		else {
			CFGenKbGenItemBuff buff;
			ArrayList<CFGenKbGenRuleBuff> filteredList = new ArrayList<CFGenKbGenRuleBuff>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof CFGenKbGenRuleBuff ) ) {
					filteredList.add( (CFGenKbGenRuleBuff)buff );
				}
			}
			return( filteredList.toArray( new CFGenKbGenRuleBuff[0] ) );
		}
	}

	public CFGenKbGenRuleBuff[] readDerivedByToolSetIdx( CFGenKbAuthorization Authorization,
		short ToolSetId )
	{
		final String S_ProcName = "CFGenKbRamGenItem.readDerivedByToolSetIdx";
		CFGenKbGenItemBuff buffList[] = schema.getTableGenItem().readDerivedByToolSetIdx( Authorization,
			ToolSetId );
		if( buffList == null ) {
			return( null );
		}
		else {
			CFGenKbGenItemBuff buff;
			ArrayList<CFGenKbGenRuleBuff> filteredList = new ArrayList<CFGenKbGenRuleBuff>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof CFGenKbGenRuleBuff ) ) {
					filteredList.add( (CFGenKbGenRuleBuff)buff );
				}
			}
			return( filteredList.toArray( new CFGenKbGenRuleBuff[0] ) );
		}
	}

	public CFGenKbGenRuleBuff[] readDerivedByScopeIdx( CFGenKbAuthorization Authorization,
		Short ScopeDefId )
	{
		final String S_ProcName = "CFGenKbRamGenItem.readDerivedByScopeIdx";
		CFGenKbGenItemBuff buffList[] = schema.getTableGenItem().readDerivedByScopeIdx( Authorization,
			ScopeDefId );
		if( buffList == null ) {
			return( null );
		}
		else {
			CFGenKbGenItemBuff buff;
			ArrayList<CFGenKbGenRuleBuff> filteredList = new ArrayList<CFGenKbGenRuleBuff>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof CFGenKbGenRuleBuff ) ) {
					filteredList.add( (CFGenKbGenRuleBuff)buff );
				}
			}
			return( filteredList.toArray( new CFGenKbGenRuleBuff[0] ) );
		}
	}

	public CFGenKbGenRuleBuff[] readDerivedByGenDefIdx( CFGenKbAuthorization Authorization,
		short GenDefId )
	{
		final String S_ProcName = "CFGenKbRamGenItem.readDerivedByGenDefIdx";
		CFGenKbGenItemBuff buffList[] = schema.getTableGenItem().readDerivedByGenDefIdx( Authorization,
			GenDefId );
		if( buffList == null ) {
			return( null );
		}
		else {
			CFGenKbGenItemBuff buff;
			ArrayList<CFGenKbGenRuleBuff> filteredList = new ArrayList<CFGenKbGenRuleBuff>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof CFGenKbGenRuleBuff ) ) {
					filteredList.add( (CFGenKbGenRuleBuff)buff );
				}
			}
			return( filteredList.toArray( new CFGenKbGenRuleBuff[0] ) );
		}
	}

	public CFGenKbGenRuleBuff readDerivedByAltIdx( CFGenKbAuthorization Authorization,
		String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId )
	{
		final String S_ProcName = "CFGenKbRamGenItem.readDerivedByAltIdx";
		CFGenKbGenItemBuff buff = schema.getTableGenItem().readDerivedByAltIdx( Authorization,
			Name,
			ToolSetId,
			ScopeDefId,
			GenDefId );
		if( buff == null ) {
			return( null );
		}
		else if( buff instanceof CFGenKbGenRuleBuff ) {
			return( (CFGenKbGenRuleBuff)buff );
		}
		else {
			return( null );
		}
	}

	public CFGenKbGenRuleBuff[] readDerivedByGelExecIdx( CFGenKbAuthorization Authorization,
		Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId )
	{
		final String S_ProcName = "CFGenKbRamGenItem.readDerivedByGelExecIdx";
		CFGenKbGenItemBuff buffList[] = schema.getTableGenItem().readDerivedByGelExecIdx( Authorization,
			GelExecutableTenantId,
			GelExecutableGelCacheId,
			GelExecutableId );
		if( buffList == null ) {
			return( null );
		}
		else {
			CFGenKbGenItemBuff buff;
			ArrayList<CFGenKbGenRuleBuff> filteredList = new ArrayList<CFGenKbGenRuleBuff>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof CFGenKbGenRuleBuff ) ) {
					filteredList.add( (CFGenKbGenRuleBuff)buff );
				}
			}
			return( filteredList.toArray( new CFGenKbGenRuleBuff[0] ) );
		}
	}

	public CFGenKbGenRuleBuff[] readDerivedByProbeIdx( CFGenKbAuthorization Authorization,
		Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId )
	{
		final String S_ProcName = "CFGenKbRamGenItem.readDerivedByProbeIdx";
		CFGenKbGenItemBuff buffList[] = schema.getTableGenItem().readDerivedByProbeIdx( Authorization,
			ProbeTenantId,
			ProbeCartridgeId,
			ProbeGenItemId );
		if( buffList == null ) {
			return( null );
		}
		else {
			CFGenKbGenItemBuff buff;
			ArrayList<CFGenKbGenRuleBuff> filteredList = new ArrayList<CFGenKbGenRuleBuff>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof CFGenKbGenRuleBuff ) ) {
					filteredList.add( (CFGenKbGenRuleBuff)buff );
				}
			}
			return( filteredList.toArray( new CFGenKbGenRuleBuff[0] ) );
		}
	}

	public CFGenKbGenRuleBuff[] readDerivedByBodyIdx( CFGenKbAuthorization Authorization,
		Long BodyTenantId,
		Long BodyGelCacheId,
		Long BodyGelId )
	{
		final String S_ProcName = "CFGenKbRamGenRule.readDerivedByBodyIdx";
		CFGenKbGenRuleByBodyIdxKey key = schema.getFactoryGenRule().newBodyIdxKey();
		key.setOptionalBodyTenantId( BodyTenantId );
		key.setOptionalBodyGelCacheId( BodyGelCacheId );
		key.setOptionalBodyGelId( BodyGelId );

		CFGenKbGenRuleBuff[] recArray;
		if( dictByBodyIdx.containsKey( key ) ) {
			Map< CFGenKbGenItemPKey, CFGenKbGenRuleBuff > subdictBodyIdx
				= dictByBodyIdx.get( key );
			recArray = new CFGenKbGenRuleBuff[ subdictBodyIdx.size() ];
			Iterator< CFGenKbGenRuleBuff > iter = subdictBodyIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< CFGenKbGenItemPKey, CFGenKbGenRuleBuff > subdictBodyIdx
				= new HashMap< CFGenKbGenItemPKey, CFGenKbGenRuleBuff >();
			dictByBodyIdx.put( key, subdictBodyIdx );
			recArray = new CFGenKbGenRuleBuff[0];
		}
		return( recArray );
	}

	public CFGenKbGenRuleBuff readDerivedByItemIdIdx( CFGenKbAuthorization Authorization,
		long TenantId,
		long CartridgeId,
		long ItemId )
	{
		final String S_ProcName = "CFGenKbRamGenItem.readDerivedByItemIdIdx() ";
		CFGenKbGenItemPKey key = schema.getFactoryGenItem().newPKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredCartridgeId( CartridgeId );
		key.setRequiredItemId( ItemId );

		CFGenKbGenRuleBuff buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	public CFGenKbGenRuleBuff readBuff( CFGenKbAuthorization Authorization,
		CFGenKbGenItemPKey PKey )
	{
		final String S_ProcName = "CFGenKbRamGenRule.readBuff";
		CFGenKbGenRuleBuff buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( ! buff.getClassCode().equals( "a923" ) ) ) {
			buff = null;
		}
		return( buff );
	}

	public CFGenKbGenRuleBuff lockBuff( CFGenKbAuthorization Authorization,
		CFGenKbGenItemPKey PKey )
	{
		final String S_ProcName = "lockBuff";
		CFGenKbGenRuleBuff buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( ! buff.getClassCode().equals( "a923" ) ) ) {
			buff = null;
		}
		return( buff );
	}

	public CFGenKbGenRuleBuff[] readAllBuff( CFGenKbAuthorization Authorization )
	{
		final String S_ProcName = "CFGenKbRamGenRule.readAllBuff";
		CFGenKbGenRuleBuff buff;
		ArrayList<CFGenKbGenRuleBuff> filteredList = new ArrayList<CFGenKbGenRuleBuff>();
		CFGenKbGenRuleBuff[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && buff.getClassCode().equals( "a923" ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new CFGenKbGenRuleBuff[0] ) );
	}

	public CFGenKbGenRuleBuff readBuffByItemIdIdx( CFGenKbAuthorization Authorization,
		long TenantId,
		long CartridgeId,
		long ItemId )
	{
		final String S_ProcName = "CFGenKbRamGenItem.readBuffByItemIdIdx() ";
		CFGenKbGenRuleBuff buff = readDerivedByItemIdIdx( Authorization,
			TenantId,
			CartridgeId,
			ItemId );
		if( ( buff != null ) && buff.getClassCode().equals( "a920" ) ) {
			return( (CFGenKbGenRuleBuff)buff );
		}
		else {
			return( null );
		}
	}

	public CFGenKbGenRuleBuff[] readBuffByTenantIdx( CFGenKbAuthorization Authorization,
		long TenantId )
	{
		final String S_ProcName = "CFGenKbRamGenItem.readBuffByTenantIdx() ";
		CFGenKbGenRuleBuff buff;
		ArrayList<CFGenKbGenRuleBuff> filteredList = new ArrayList<CFGenKbGenRuleBuff>();
		CFGenKbGenRuleBuff[] buffList = readDerivedByTenantIdx( Authorization,
			TenantId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && buff.getClassCode().equals( "a920" ) ) {
				filteredList.add( (CFGenKbGenRuleBuff)buff );
			}
		}
		return( filteredList.toArray( new CFGenKbGenRuleBuff[0] ) );
	}

	public CFGenKbGenRuleBuff[] readBuffByCartIdx( CFGenKbAuthorization Authorization,
		long TenantId,
		long CartridgeId )
	{
		final String S_ProcName = "CFGenKbRamGenItem.readBuffByCartIdx() ";
		CFGenKbGenRuleBuff buff;
		ArrayList<CFGenKbGenRuleBuff> filteredList = new ArrayList<CFGenKbGenRuleBuff>();
		CFGenKbGenRuleBuff[] buffList = readDerivedByCartIdx( Authorization,
			TenantId,
			CartridgeId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && buff.getClassCode().equals( "a920" ) ) {
				filteredList.add( (CFGenKbGenRuleBuff)buff );
			}
		}
		return( filteredList.toArray( new CFGenKbGenRuleBuff[0] ) );
	}

	public CFGenKbGenRuleBuff[] readBuffByRuleTypeIdx( CFGenKbAuthorization Authorization,
		short RuleTypeId )
	{
		final String S_ProcName = "CFGenKbRamGenItem.readBuffByRuleTypeIdx() ";
		CFGenKbGenRuleBuff buff;
		ArrayList<CFGenKbGenRuleBuff> filteredList = new ArrayList<CFGenKbGenRuleBuff>();
		CFGenKbGenRuleBuff[] buffList = readDerivedByRuleTypeIdx( Authorization,
			RuleTypeId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && buff.getClassCode().equals( "a920" ) ) {
				filteredList.add( (CFGenKbGenRuleBuff)buff );
			}
		}
		return( filteredList.toArray( new CFGenKbGenRuleBuff[0] ) );
	}

	public CFGenKbGenRuleBuff[] readBuffByToolSetIdx( CFGenKbAuthorization Authorization,
		short ToolSetId )
	{
		final String S_ProcName = "CFGenKbRamGenItem.readBuffByToolSetIdx() ";
		CFGenKbGenRuleBuff buff;
		ArrayList<CFGenKbGenRuleBuff> filteredList = new ArrayList<CFGenKbGenRuleBuff>();
		CFGenKbGenRuleBuff[] buffList = readDerivedByToolSetIdx( Authorization,
			ToolSetId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && buff.getClassCode().equals( "a920" ) ) {
				filteredList.add( (CFGenKbGenRuleBuff)buff );
			}
		}
		return( filteredList.toArray( new CFGenKbGenRuleBuff[0] ) );
	}

	public CFGenKbGenRuleBuff[] readBuffByScopeIdx( CFGenKbAuthorization Authorization,
		Short ScopeDefId )
	{
		final String S_ProcName = "CFGenKbRamGenItem.readBuffByScopeIdx() ";
		CFGenKbGenRuleBuff buff;
		ArrayList<CFGenKbGenRuleBuff> filteredList = new ArrayList<CFGenKbGenRuleBuff>();
		CFGenKbGenRuleBuff[] buffList = readDerivedByScopeIdx( Authorization,
			ScopeDefId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && buff.getClassCode().equals( "a920" ) ) {
				filteredList.add( (CFGenKbGenRuleBuff)buff );
			}
		}
		return( filteredList.toArray( new CFGenKbGenRuleBuff[0] ) );
	}

	public CFGenKbGenRuleBuff[] readBuffByGenDefIdx( CFGenKbAuthorization Authorization,
		short GenDefId )
	{
		final String S_ProcName = "CFGenKbRamGenItem.readBuffByGenDefIdx() ";
		CFGenKbGenRuleBuff buff;
		ArrayList<CFGenKbGenRuleBuff> filteredList = new ArrayList<CFGenKbGenRuleBuff>();
		CFGenKbGenRuleBuff[] buffList = readDerivedByGenDefIdx( Authorization,
			GenDefId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && buff.getClassCode().equals( "a920" ) ) {
				filteredList.add( (CFGenKbGenRuleBuff)buff );
			}
		}
		return( filteredList.toArray( new CFGenKbGenRuleBuff[0] ) );
	}

	public CFGenKbGenRuleBuff readBuffByAltIdx( CFGenKbAuthorization Authorization,
		String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId )
	{
		final String S_ProcName = "CFGenKbRamGenItem.readBuffByAltIdx() ";
		CFGenKbGenRuleBuff buff = readDerivedByAltIdx( Authorization,
			Name,
			ToolSetId,
			ScopeDefId,
			GenDefId );
		if( ( buff != null ) && buff.getClassCode().equals( "a920" ) ) {
			return( (CFGenKbGenRuleBuff)buff );
		}
		else {
			return( null );
		}
	}

	public CFGenKbGenRuleBuff[] readBuffByGelExecIdx( CFGenKbAuthorization Authorization,
		Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId )
	{
		final String S_ProcName = "CFGenKbRamGenItem.readBuffByGelExecIdx() ";
		CFGenKbGenRuleBuff buff;
		ArrayList<CFGenKbGenRuleBuff> filteredList = new ArrayList<CFGenKbGenRuleBuff>();
		CFGenKbGenRuleBuff[] buffList = readDerivedByGelExecIdx( Authorization,
			GelExecutableTenantId,
			GelExecutableGelCacheId,
			GelExecutableId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && buff.getClassCode().equals( "a920" ) ) {
				filteredList.add( (CFGenKbGenRuleBuff)buff );
			}
		}
		return( filteredList.toArray( new CFGenKbGenRuleBuff[0] ) );
	}

	public CFGenKbGenRuleBuff[] readBuffByProbeIdx( CFGenKbAuthorization Authorization,
		Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId )
	{
		final String S_ProcName = "CFGenKbRamGenItem.readBuffByProbeIdx() ";
		CFGenKbGenRuleBuff buff;
		ArrayList<CFGenKbGenRuleBuff> filteredList = new ArrayList<CFGenKbGenRuleBuff>();
		CFGenKbGenRuleBuff[] buffList = readDerivedByProbeIdx( Authorization,
			ProbeTenantId,
			ProbeCartridgeId,
			ProbeGenItemId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && buff.getClassCode().equals( "a920" ) ) {
				filteredList.add( (CFGenKbGenRuleBuff)buff );
			}
		}
		return( filteredList.toArray( new CFGenKbGenRuleBuff[0] ) );
	}

	public CFGenKbGenRuleBuff[] readBuffByBodyIdx( CFGenKbAuthorization Authorization,
		Long BodyTenantId,
		Long BodyGelCacheId,
		Long BodyGelId )
	{
		final String S_ProcName = "CFGenKbRamGenRule.readBuffByBodyIdx() ";
		CFGenKbGenRuleBuff buff;
		ArrayList<CFGenKbGenRuleBuff> filteredList = new ArrayList<CFGenKbGenRuleBuff>();
		CFGenKbGenRuleBuff[] buffList = readDerivedByBodyIdx( Authorization,
			BodyTenantId,
			BodyGelCacheId,
			BodyGelId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && buff.getClassCode().equals( "a923" ) ) {
				filteredList.add( (CFGenKbGenRuleBuff)buff );
			}
		}
		return( filteredList.toArray( new CFGenKbGenRuleBuff[0] ) );
	}

	/**
	 *	Read a page array of the specific GenRule buffer instances identified by the duplicate key BodyIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argBodyTenantId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	argBodyGelCacheId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@param	argBodyGelId	The GenRule key attribute of the instance generating the id.
	 *
	 *	@return An array of derived buffer instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFLibNotSupportedException thrown by client-side implementations.
	 */
	public CFGenKbGenRuleBuff[] pageBuffByBodyIdx( CFGenKbAuthorization Authorization,
		Long BodyTenantId,
		Long BodyGelCacheId,
		Long BodyGelId,
		Long priorTenantId,
		Long priorCartridgeId,
		Long priorItemId )
	{
		final String S_ProcName = "pageBuffByBodyIdx";
		throw new CFLibNotImplementedYetException( getClass(), S_ProcName );
	}

	public void updateGenRule( CFGenKbAuthorization Authorization,
		CFGenKbGenRuleBuff Buff )
	{
		schema.getTableGenItem().updateGenItem( Authorization,
			Buff );
		CFGenKbGenItemPKey pkey = schema.getFactoryGenItem().newPKey();
		pkey.setRequiredTenantId( Buff.getRequiredTenantId() );
		pkey.setRequiredCartridgeId( Buff.getRequiredCartridgeId() );
		pkey.setRequiredItemId( Buff.getRequiredItemId() );
		CFGenKbGenRuleBuff existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFLibStaleCacheDetectedException( getClass(),
				"updateGenRule",
				"Existing record not found",
				"GenRule",
				pkey );
		}
		CFGenKbGenRuleByBodyIdxKey existingKeyBodyIdx = schema.getFactoryGenRule().newBodyIdxKey();
		existingKeyBodyIdx.setOptionalBodyTenantId( existing.getOptionalBodyTenantId() );
		existingKeyBodyIdx.setOptionalBodyGelCacheId( existing.getOptionalBodyGelCacheId() );
		existingKeyBodyIdx.setOptionalBodyGelId( existing.getOptionalBodyGelId() );

		CFGenKbGenRuleByBodyIdxKey newKeyBodyIdx = schema.getFactoryGenRule().newBodyIdxKey();
		newKeyBodyIdx.setOptionalBodyTenantId( Buff.getOptionalBodyTenantId() );
		newKeyBodyIdx.setOptionalBodyGelCacheId( Buff.getOptionalBodyGelCacheId() );
		newKeyBodyIdx.setOptionalBodyGelId( Buff.getOptionalBodyGelId() );

		// Check unique indexes

		// Validate foreign keys

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableGenItem().readDerivedByItemIdIdx( Authorization,
						Buff.getRequiredTenantId(),
						Buff.getRequiredCartridgeId(),
						Buff.getRequiredItemId() ) )
				{
					throw new CFLibUnresolvedRelationException( getClass(),
						"updateGenRule",
						"Superclass",
						"SuperClass",
						"GenItem",
						null );
				}
			}
		}

		// Update is valid

		Map< CFGenKbGenItemPKey, CFGenKbGenRuleBuff > subdict;

		dictByPKey.remove( pkey );
		dictByPKey.put( pkey, Buff );

		subdict = dictByBodyIdx.get( existingKeyBodyIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByBodyIdx.containsKey( newKeyBodyIdx ) ) {
			subdict = dictByBodyIdx.get( newKeyBodyIdx );
		}
		else {
			subdict = new HashMap< CFGenKbGenItemPKey, CFGenKbGenRuleBuff >();
			dictByBodyIdx.put( newKeyBodyIdx, subdict );
		}
		subdict.put( pkey, Buff );

	}

	public void deleteGenRule( CFGenKbAuthorization Authorization,
		CFGenKbGenRuleBuff Buff )
	{
		final String S_ProcName = "CFGenKbRamGenRuleTable.deleteGenRule() ";
		String classCode;
		CFGenKbGenItemPKey pkey = schema.getFactoryGenItem().newPKey();
		pkey.setRequiredTenantId( Buff.getRequiredTenantId() );
		pkey.setRequiredCartridgeId( Buff.getRequiredCartridgeId() );
		pkey.setRequiredItemId( Buff.getRequiredItemId() );
		CFGenKbGenRuleBuff existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFLibCollisionDetectedException( getClass(),
				"deleteGenRule",
				pkey );
		}
		// Short circuit self-referential code to prevent stack overflows
		if( null != schema.getTableGelExecutable().readDerivedByPIdx( Authorization,
						existing.getOptionalBodyTenantId(),
						existing.getOptionalBodyGelCacheId(),
						existing.getOptionalBodyGelId() ) ) {
			schema.getTableGelExecutable().deleteGelExecutableByPIdx( Authorization,
						existing.getOptionalBodyTenantId(),
						existing.getOptionalBodyGelCacheId(),
						existing.getOptionalBodyGelId() );
		}
		// Short circuit self-referential code to prevent stack overflows
		if( null != schema.getTableGelExecutable().readDerivedByPIdx( Authorization,
						existing.getOptionalGelExecutableTenantId(),
						existing.getOptionalGelExecutableGelCacheId(),
						existing.getOptionalGelExecutableId() ) ) {
			schema.getTableGelExecutable().deleteGelExecutableByPIdx( Authorization,
						existing.getOptionalGelExecutableTenantId(),
						existing.getOptionalGelExecutableGelCacheId(),
						existing.getOptionalGelExecutableId() );
		}
		CFGenKbGenRuleByBodyIdxKey keyBodyIdx = schema.getFactoryGenRule().newBodyIdxKey();
		keyBodyIdx.setOptionalBodyTenantId( existing.getOptionalBodyTenantId() );
		keyBodyIdx.setOptionalBodyGelCacheId( existing.getOptionalBodyGelCacheId() );
		keyBodyIdx.setOptionalBodyGelId( existing.getOptionalBodyGelId() );

		// Validate reverse foreign keys

		if( schema.getTableGenTrunc().readDerivedByItemIdIdx( Authorization,
					existing.getRequiredTenantId(),
					existing.getRequiredCartridgeId(),
					existing.getRequiredItemId() ) != null )
		{
			throw new CFLibDependentsDetectedException( getClass(),
				"deleteGenRule",
				"Superclass",
				"SuperClass",
				"GenTrunc",
				pkey );
		}

		if( schema.getTableGenFile().readDerivedByItemIdIdx( Authorization,
					existing.getRequiredTenantId(),
					existing.getRequiredCartridgeId(),
					existing.getRequiredItemId() ) != null )
		{
			throw new CFLibDependentsDetectedException( getClass(),
				"deleteGenRule",
				"Superclass",
				"SuperClass",
				"GenFile",
				pkey );
		}

		// Delete is valid
		Map< CFGenKbGenItemPKey, CFGenKbGenRuleBuff > subdict;

		dictByPKey.remove( pkey );

		subdict = dictByBodyIdx.get( keyBodyIdx );
		subdict.remove( pkey );

		schema.getTableGenItem().deleteGenItem( Authorization,
			Buff );
	}
	public void deleteGenRuleByBodyIdx( CFGenKbAuthorization Authorization,
		Long argBodyTenantId,
		Long argBodyGelCacheId,
		Long argBodyGelId )
	{
		CFGenKbGenRuleByBodyIdxKey key = schema.getFactoryGenRule().newBodyIdxKey();
		key.setOptionalBodyTenantId( argBodyTenantId );
		key.setOptionalBodyGelCacheId( argBodyGelCacheId );
		key.setOptionalBodyGelId( argBodyGelId );
		deleteGenRuleByBodyIdx( Authorization, key );
	}

	public void deleteGenRuleByBodyIdx( CFGenKbAuthorization Authorization,
		CFGenKbGenRuleByBodyIdxKey argKey )
	{
		final String S_ProcName = "deleteGenRuleByBodyIdx";
		CFGenKbGenRuleBuff cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalBodyTenantId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalBodyGelCacheId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalBodyGelId() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<CFGenKbGenRuleBuff> matchSet = new LinkedList<CFGenKbGenRuleBuff>();
		Iterator<CFGenKbGenRuleBuff> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<CFGenKbGenRuleBuff> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = schema.getTableGenRule().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() );
			String subClassCode = cur.getClassCode();
			if( "a923".equals( subClassCode ) ) {
				schema.getTableGenRule().deleteGenRule( Authorization, cur );
			}
			else if( "a924".equals( subClassCode ) ) {
				schema.getTableGenTrunc().deleteGenTrunc( Authorization, (CFGenKbGenTruncBuff)cur );
			}
			else if( "a932".equals( subClassCode ) ) {
				schema.getTableGenFile().deleteGenFile( Authorization, (CFGenKbGenFileBuff)cur );
			}
			else {
				throw new CFLibUnsupportedClassException( getClass(),
					S_ProcName,
					"subClassCode",
					cur,
					"Instance of or subclass of GenRule must not be \"" + subClassCode + "\"" );
			}
		}
	}

	public void deleteGenRuleByItemIdIdx( CFGenKbAuthorization Authorization,
		long argTenantId,
		long argCartridgeId,
		long argItemId )
	{
		CFGenKbGenItemPKey key = schema.getFactoryGenItem().newPKey();
		key.setRequiredTenantId( argTenantId );
		key.setRequiredCartridgeId( argCartridgeId );
		key.setRequiredItemId( argItemId );
		deleteGenRuleByItemIdIdx( Authorization, key );
	}

	public void deleteGenRuleByItemIdIdx( CFGenKbAuthorization Authorization,
		CFGenKbGenItemPKey argKey )
	{
		final String S_ProcName = "deleteGenRuleByItemIdIdx";
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		CFGenKbGenRuleBuff cur;
		LinkedList<CFGenKbGenRuleBuff> matchSet = new LinkedList<CFGenKbGenRuleBuff>();
		Iterator<CFGenKbGenRuleBuff> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<CFGenKbGenRuleBuff> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = schema.getTableGenRule().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() );
			String subClassCode = cur.getClassCode();
			if( "a923".equals( subClassCode ) ) {
				schema.getTableGenRule().deleteGenRule( Authorization, cur );
			}
			else if( "a924".equals( subClassCode ) ) {
				schema.getTableGenTrunc().deleteGenTrunc( Authorization, (CFGenKbGenTruncBuff)cur );
			}
			else if( "a932".equals( subClassCode ) ) {
				schema.getTableGenFile().deleteGenFile( Authorization, (CFGenKbGenFileBuff)cur );
			}
			else {
				throw new CFLibUnsupportedClassException( getClass(),
					S_ProcName,
					"subClassCode",
					cur,
					"Instance of or subclass of GenRule must not be \"" + subClassCode + "\"" );
			}
		}
	}

	public void deleteGenRuleByTenantIdx( CFGenKbAuthorization Authorization,
		long argTenantId )
	{
		CFGenKbGenItemByTenantIdxKey key = schema.getFactoryGenItem().newTenantIdxKey();
		key.setRequiredTenantId( argTenantId );
		deleteGenRuleByTenantIdx( Authorization, key );
	}

	public void deleteGenRuleByTenantIdx( CFGenKbAuthorization Authorization,
		CFGenKbGenItemByTenantIdxKey argKey )
	{
		final String S_ProcName = "deleteGenRuleByTenantIdx";
		CFGenKbGenRuleBuff cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<CFGenKbGenRuleBuff> matchSet = new LinkedList<CFGenKbGenRuleBuff>();
		Iterator<CFGenKbGenRuleBuff> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<CFGenKbGenRuleBuff> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = schema.getTableGenRule().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() );
			String subClassCode = cur.getClassCode();
			if( "a923".equals( subClassCode ) ) {
				schema.getTableGenRule().deleteGenRule( Authorization, cur );
			}
			else if( "a924".equals( subClassCode ) ) {
				schema.getTableGenTrunc().deleteGenTrunc( Authorization, (CFGenKbGenTruncBuff)cur );
			}
			else if( "a932".equals( subClassCode ) ) {
				schema.getTableGenFile().deleteGenFile( Authorization, (CFGenKbGenFileBuff)cur );
			}
			else {
				throw new CFLibUnsupportedClassException( getClass(),
					S_ProcName,
					"subClassCode",
					cur,
					"Instance of or subclass of GenRule must not be \"" + subClassCode + "\"" );
			}
		}
	}

	public void deleteGenRuleByCartIdx( CFGenKbAuthorization Authorization,
		long argTenantId,
		long argCartridgeId )
	{
		CFGenKbGenItemByCartIdxKey key = schema.getFactoryGenItem().newCartIdxKey();
		key.setRequiredTenantId( argTenantId );
		key.setRequiredCartridgeId( argCartridgeId );
		deleteGenRuleByCartIdx( Authorization, key );
	}

	public void deleteGenRuleByCartIdx( CFGenKbAuthorization Authorization,
		CFGenKbGenItemByCartIdxKey argKey )
	{
		final String S_ProcName = "deleteGenRuleByCartIdx";
		CFGenKbGenRuleBuff cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<CFGenKbGenRuleBuff> matchSet = new LinkedList<CFGenKbGenRuleBuff>();
		Iterator<CFGenKbGenRuleBuff> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<CFGenKbGenRuleBuff> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = schema.getTableGenRule().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() );
			String subClassCode = cur.getClassCode();
			if( "a923".equals( subClassCode ) ) {
				schema.getTableGenRule().deleteGenRule( Authorization, cur );
			}
			else if( "a924".equals( subClassCode ) ) {
				schema.getTableGenTrunc().deleteGenTrunc( Authorization, (CFGenKbGenTruncBuff)cur );
			}
			else if( "a932".equals( subClassCode ) ) {
				schema.getTableGenFile().deleteGenFile( Authorization, (CFGenKbGenFileBuff)cur );
			}
			else {
				throw new CFLibUnsupportedClassException( getClass(),
					S_ProcName,
					"subClassCode",
					cur,
					"Instance of or subclass of GenRule must not be \"" + subClassCode + "\"" );
			}
		}
	}

	public void deleteGenRuleByRuleTypeIdx( CFGenKbAuthorization Authorization,
		short argRuleTypeId )
	{
		CFGenKbGenItemByRuleTypeIdxKey key = schema.getFactoryGenItem().newRuleTypeIdxKey();
		key.setRequiredRuleTypeId( argRuleTypeId );
		deleteGenRuleByRuleTypeIdx( Authorization, key );
	}

	public void deleteGenRuleByRuleTypeIdx( CFGenKbAuthorization Authorization,
		CFGenKbGenItemByRuleTypeIdxKey argKey )
	{
		final String S_ProcName = "deleteGenRuleByRuleTypeIdx";
		CFGenKbGenRuleBuff cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<CFGenKbGenRuleBuff> matchSet = new LinkedList<CFGenKbGenRuleBuff>();
		Iterator<CFGenKbGenRuleBuff> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<CFGenKbGenRuleBuff> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = schema.getTableGenRule().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() );
			String subClassCode = cur.getClassCode();
			if( "a923".equals( subClassCode ) ) {
				schema.getTableGenRule().deleteGenRule( Authorization, cur );
			}
			else if( "a924".equals( subClassCode ) ) {
				schema.getTableGenTrunc().deleteGenTrunc( Authorization, (CFGenKbGenTruncBuff)cur );
			}
			else if( "a932".equals( subClassCode ) ) {
				schema.getTableGenFile().deleteGenFile( Authorization, (CFGenKbGenFileBuff)cur );
			}
			else {
				throw new CFLibUnsupportedClassException( getClass(),
					S_ProcName,
					"subClassCode",
					cur,
					"Instance of or subclass of GenRule must not be \"" + subClassCode + "\"" );
			}
		}
	}

	public void deleteGenRuleByToolSetIdx( CFGenKbAuthorization Authorization,
		short argToolSetId )
	{
		CFGenKbGenItemByToolSetIdxKey key = schema.getFactoryGenItem().newToolSetIdxKey();
		key.setRequiredToolSetId( argToolSetId );
		deleteGenRuleByToolSetIdx( Authorization, key );
	}

	public void deleteGenRuleByToolSetIdx( CFGenKbAuthorization Authorization,
		CFGenKbGenItemByToolSetIdxKey argKey )
	{
		final String S_ProcName = "deleteGenRuleByToolSetIdx";
		CFGenKbGenRuleBuff cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<CFGenKbGenRuleBuff> matchSet = new LinkedList<CFGenKbGenRuleBuff>();
		Iterator<CFGenKbGenRuleBuff> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<CFGenKbGenRuleBuff> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = schema.getTableGenRule().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() );
			String subClassCode = cur.getClassCode();
			if( "a923".equals( subClassCode ) ) {
				schema.getTableGenRule().deleteGenRule( Authorization, cur );
			}
			else if( "a924".equals( subClassCode ) ) {
				schema.getTableGenTrunc().deleteGenTrunc( Authorization, (CFGenKbGenTruncBuff)cur );
			}
			else if( "a932".equals( subClassCode ) ) {
				schema.getTableGenFile().deleteGenFile( Authorization, (CFGenKbGenFileBuff)cur );
			}
			else {
				throw new CFLibUnsupportedClassException( getClass(),
					S_ProcName,
					"subClassCode",
					cur,
					"Instance of or subclass of GenRule must not be \"" + subClassCode + "\"" );
			}
		}
	}

	public void deleteGenRuleByScopeIdx( CFGenKbAuthorization Authorization,
		Short argScopeDefId )
	{
		CFGenKbGenItemByScopeIdxKey key = schema.getFactoryGenItem().newScopeIdxKey();
		key.setOptionalScopeDefId( argScopeDefId );
		deleteGenRuleByScopeIdx( Authorization, key );
	}

	public void deleteGenRuleByScopeIdx( CFGenKbAuthorization Authorization,
		CFGenKbGenItemByScopeIdxKey argKey )
	{
		final String S_ProcName = "deleteGenRuleByScopeIdx";
		CFGenKbGenRuleBuff cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalScopeDefId() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<CFGenKbGenRuleBuff> matchSet = new LinkedList<CFGenKbGenRuleBuff>();
		Iterator<CFGenKbGenRuleBuff> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<CFGenKbGenRuleBuff> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = schema.getTableGenRule().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() );
			String subClassCode = cur.getClassCode();
			if( "a923".equals( subClassCode ) ) {
				schema.getTableGenRule().deleteGenRule( Authorization, cur );
			}
			else if( "a924".equals( subClassCode ) ) {
				schema.getTableGenTrunc().deleteGenTrunc( Authorization, (CFGenKbGenTruncBuff)cur );
			}
			else if( "a932".equals( subClassCode ) ) {
				schema.getTableGenFile().deleteGenFile( Authorization, (CFGenKbGenFileBuff)cur );
			}
			else {
				throw new CFLibUnsupportedClassException( getClass(),
					S_ProcName,
					"subClassCode",
					cur,
					"Instance of or subclass of GenRule must not be \"" + subClassCode + "\"" );
			}
		}
	}

	public void deleteGenRuleByGenDefIdx( CFGenKbAuthorization Authorization,
		short argGenDefId )
	{
		CFGenKbGenItemByGenDefIdxKey key = schema.getFactoryGenItem().newGenDefIdxKey();
		key.setRequiredGenDefId( argGenDefId );
		deleteGenRuleByGenDefIdx( Authorization, key );
	}

	public void deleteGenRuleByGenDefIdx( CFGenKbAuthorization Authorization,
		CFGenKbGenItemByGenDefIdxKey argKey )
	{
		final String S_ProcName = "deleteGenRuleByGenDefIdx";
		CFGenKbGenRuleBuff cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<CFGenKbGenRuleBuff> matchSet = new LinkedList<CFGenKbGenRuleBuff>();
		Iterator<CFGenKbGenRuleBuff> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<CFGenKbGenRuleBuff> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = schema.getTableGenRule().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() );
			String subClassCode = cur.getClassCode();
			if( "a923".equals( subClassCode ) ) {
				schema.getTableGenRule().deleteGenRule( Authorization, cur );
			}
			else if( "a924".equals( subClassCode ) ) {
				schema.getTableGenTrunc().deleteGenTrunc( Authorization, (CFGenKbGenTruncBuff)cur );
			}
			else if( "a932".equals( subClassCode ) ) {
				schema.getTableGenFile().deleteGenFile( Authorization, (CFGenKbGenFileBuff)cur );
			}
			else {
				throw new CFLibUnsupportedClassException( getClass(),
					S_ProcName,
					"subClassCode",
					cur,
					"Instance of or subclass of GenRule must not be \"" + subClassCode + "\"" );
			}
		}
	}

	public void deleteGenRuleByAltIdx( CFGenKbAuthorization Authorization,
		String argName,
		short argToolSetId,
		Short argScopeDefId,
		short argGenDefId )
	{
		CFGenKbGenItemByAltIdxKey key = schema.getFactoryGenItem().newAltIdxKey();
		key.setRequiredName( argName );
		key.setRequiredToolSetId( argToolSetId );
		key.setOptionalScopeDefId( argScopeDefId );
		key.setRequiredGenDefId( argGenDefId );
		deleteGenRuleByAltIdx( Authorization, key );
	}

	public void deleteGenRuleByAltIdx( CFGenKbAuthorization Authorization,
		CFGenKbGenItemByAltIdxKey argKey )
	{
		final String S_ProcName = "deleteGenRuleByAltIdx";
		CFGenKbGenRuleBuff cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( argKey.getOptionalScopeDefId() != null ) {
			anyNotNull = true;
		}
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<CFGenKbGenRuleBuff> matchSet = new LinkedList<CFGenKbGenRuleBuff>();
		Iterator<CFGenKbGenRuleBuff> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<CFGenKbGenRuleBuff> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = schema.getTableGenRule().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() );
			String subClassCode = cur.getClassCode();
			if( "a923".equals( subClassCode ) ) {
				schema.getTableGenRule().deleteGenRule( Authorization, cur );
			}
			else if( "a924".equals( subClassCode ) ) {
				schema.getTableGenTrunc().deleteGenTrunc( Authorization, (CFGenKbGenTruncBuff)cur );
			}
			else if( "a932".equals( subClassCode ) ) {
				schema.getTableGenFile().deleteGenFile( Authorization, (CFGenKbGenFileBuff)cur );
			}
			else {
				throw new CFLibUnsupportedClassException( getClass(),
					S_ProcName,
					"subClassCode",
					cur,
					"Instance of or subclass of GenRule must not be \"" + subClassCode + "\"" );
			}
		}
	}

	public void deleteGenRuleByGelExecIdx( CFGenKbAuthorization Authorization,
		Long argGelExecutableTenantId,
		Long argGelExecutableGelCacheId,
		Long argGelExecutableId )
	{
		CFGenKbGenItemByGelExecIdxKey key = schema.getFactoryGenItem().newGelExecIdxKey();
		key.setOptionalGelExecutableTenantId( argGelExecutableTenantId );
		key.setOptionalGelExecutableGelCacheId( argGelExecutableGelCacheId );
		key.setOptionalGelExecutableId( argGelExecutableId );
		deleteGenRuleByGelExecIdx( Authorization, key );
	}

	public void deleteGenRuleByGelExecIdx( CFGenKbAuthorization Authorization,
		CFGenKbGenItemByGelExecIdxKey argKey )
	{
		final String S_ProcName = "deleteGenRuleByGelExecIdx";
		CFGenKbGenRuleBuff cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalGelExecutableTenantId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalGelExecutableGelCacheId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalGelExecutableId() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<CFGenKbGenRuleBuff> matchSet = new LinkedList<CFGenKbGenRuleBuff>();
		Iterator<CFGenKbGenRuleBuff> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<CFGenKbGenRuleBuff> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = schema.getTableGenRule().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() );
			String subClassCode = cur.getClassCode();
			if( "a923".equals( subClassCode ) ) {
				schema.getTableGenRule().deleteGenRule( Authorization, cur );
			}
			else if( "a924".equals( subClassCode ) ) {
				schema.getTableGenTrunc().deleteGenTrunc( Authorization, (CFGenKbGenTruncBuff)cur );
			}
			else if( "a932".equals( subClassCode ) ) {
				schema.getTableGenFile().deleteGenFile( Authorization, (CFGenKbGenFileBuff)cur );
			}
			else {
				throw new CFLibUnsupportedClassException( getClass(),
					S_ProcName,
					"subClassCode",
					cur,
					"Instance of or subclass of GenRule must not be \"" + subClassCode + "\"" );
			}
		}
	}

	public void deleteGenRuleByProbeIdx( CFGenKbAuthorization Authorization,
		Long argProbeTenantId,
		Long argProbeCartridgeId,
		Long argProbeGenItemId )
	{
		CFGenKbGenItemByProbeIdxKey key = schema.getFactoryGenItem().newProbeIdxKey();
		key.setOptionalProbeTenantId( argProbeTenantId );
		key.setOptionalProbeCartridgeId( argProbeCartridgeId );
		key.setOptionalProbeGenItemId( argProbeGenItemId );
		deleteGenRuleByProbeIdx( Authorization, key );
	}

	public void deleteGenRuleByProbeIdx( CFGenKbAuthorization Authorization,
		CFGenKbGenItemByProbeIdxKey argKey )
	{
		final String S_ProcName = "deleteGenRuleByProbeIdx";
		CFGenKbGenRuleBuff cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalProbeTenantId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalProbeCartridgeId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalProbeGenItemId() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<CFGenKbGenRuleBuff> matchSet = new LinkedList<CFGenKbGenRuleBuff>();
		Iterator<CFGenKbGenRuleBuff> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<CFGenKbGenRuleBuff> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = schema.getTableGenRule().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() );
			String subClassCode = cur.getClassCode();
			if( "a923".equals( subClassCode ) ) {
				schema.getTableGenRule().deleteGenRule( Authorization, cur );
			}
			else if( "a924".equals( subClassCode ) ) {
				schema.getTableGenTrunc().deleteGenTrunc( Authorization, (CFGenKbGenTruncBuff)cur );
			}
			else if( "a932".equals( subClassCode ) ) {
				schema.getTableGenFile().deleteGenFile( Authorization, (CFGenKbGenFileBuff)cur );
			}
			else {
				throw new CFLibUnsupportedClassException( getClass(),
					S_ProcName,
					"subClassCode",
					cur,
					"Instance of or subclass of GenRule must not be \"" + subClassCode + "\"" );
			}
		}
	}

	public void releasePreparedStatements() {
	}
}fcgenkbram;
