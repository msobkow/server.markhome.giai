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
 *	CFGenKbRamGelInstructionTable in-memory RAM DbIO implementation
 *	for GelInstruction.
 */
public class CFGenKbRamGelInstructionTable
	implements ICFGenKbGelInstructionTable
{
	private ICFGenKbSchema schema;
	private Map< CFGenKbGelInstructionPKey,
				CFGenKbGelInstructionBuff > dictByPKey
		= new HashMap< CFGenKbGelInstructionPKey,
				CFGenKbGelInstructionBuff >();
	private Map< CFGenKbGelInstructionByTenantIdxKey,
				Map< CFGenKbGelInstructionPKey,
					CFGenKbGelInstructionBuff >> dictByTenantIdx
		= new HashMap< CFGenKbGelInstructionByTenantIdxKey,
				Map< CFGenKbGelInstructionPKey,
					CFGenKbGelInstructionBuff >>();
	private Map< CFGenKbGelInstructionByGelCacheIdxKey,
				Map< CFGenKbGelInstructionPKey,
					CFGenKbGelInstructionBuff >> dictByGelCacheIdx
		= new HashMap< CFGenKbGelInstructionByGelCacheIdxKey,
				Map< CFGenKbGelInstructionPKey,
					CFGenKbGelInstructionBuff >>();
	private Map< CFGenKbGelInstructionByChainIdxKey,
				Map< CFGenKbGelInstructionPKey,
					CFGenKbGelInstructionBuff >> dictByChainIdx
		= new HashMap< CFGenKbGelInstructionByChainIdxKey,
				Map< CFGenKbGelInstructionPKey,
					CFGenKbGelInstructionBuff >>();

	public CFGenKbRamGelInstructionTable( ICFGenKbSchema argSchema ) {
		schema = argSchema;
	}

	public void createGelInstruction( CFGenKbAuthorization Authorization,
		CFGenKbGelInstructionBuff Buff )
	{
		final String S_ProcName = "createGelInstruction";
		CFGenKbGelInstructionPKey pkey = schema.getFactoryGelInstruction().newPKey();
		pkey.setClassCode( Buff.getClassCode() );
		pkey.setRequiredTenantId( Buff.getRequiredTenantId() );
		pkey.setRequiredGelCacheId( Buff.getRequiredGelCacheId() );
		pkey.setRequiredGelInstId( ((CFGenKbRamTenantTable)schema.getTableTenant()).nextGelInstructionIdGen( Authorization,
			Buff.getRequiredTenantId() ) );
		Buff.setRequiredTenantId( pkey.getRequiredTenantId() );
		Buff.setRequiredGelCacheId( pkey.getRequiredGelCacheId() );
		Buff.setRequiredGelInstId( pkey.getRequiredGelInstId() );
		CFGenKbGelInstructionByTenantIdxKey keyTenantIdx = schema.getFactoryGelInstruction().newTenantIdxKey();
		keyTenantIdx.setRequiredTenantId( Buff.getRequiredTenantId() );

		CFGenKbGelInstructionByGelCacheIdxKey keyGelCacheIdx = schema.getFactoryGelInstruction().newGelCacheIdxKey();
		keyGelCacheIdx.setRequiredTenantId( Buff.getRequiredTenantId() );
		keyGelCacheIdx.setRequiredGelCacheId( Buff.getRequiredGelCacheId() );

		CFGenKbGelInstructionByChainIdxKey keyChainIdx = schema.getFactoryGelInstruction().newChainIdxKey();
		keyChainIdx.setOptionalChainInstTenantId( Buff.getOptionalChainInstTenantId() );
		keyChainIdx.setOptionalChainInstGelCacheId( Buff.getOptionalChainInstGelCacheId() );
		keyChainIdx.setOptionalChainInstGelInstId( Buff.getOptionalChainInstGelInstId() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFLibPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		// Validate foreign keys

		{
			boolean allNull = true;
			allNull = false;
			if( ! allNull ) {
				if( null == schema.getTableTenant().readDerivedByIdIdx( Authorization,
						Buff.getRequiredTenantId() ) )
				{
					throw new CFLibUnresolvedRelationException( getClass(),
						S_ProcName,
						"Owner",
						"Tenant",
						"Tenant",
						null );
				}
			}
		}

		{
			boolean allNull = true;
			allNull = false;
			allNull = false;
			if( ! allNull ) {
				if( null == schema.getTableGelCache().readDerivedByIdIdx( Authorization,
						Buff.getRequiredTenantId(),
						Buff.getRequiredGelCacheId() ) )
				{
					throw new CFLibUnresolvedRelationException( getClass(),
						S_ProcName,
						"Container",
						"GelCache",
						"GelCache",
						null );
				}
			}
		}

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		Map< CFGenKbGelInstructionPKey, CFGenKbGelInstructionBuff > subdictTenantIdx;
		if( dictByTenantIdx.containsKey( keyTenantIdx ) ) {
			subdictTenantIdx = dictByTenantIdx.get( keyTenantIdx );
		}
		else {
			subdictTenantIdx = new HashMap< CFGenKbGelInstructionPKey, CFGenKbGelInstructionBuff >();
			dictByTenantIdx.put( keyTenantIdx, subdictTenantIdx );
		}
		subdictTenantIdx.put( pkey, Buff );

		Map< CFGenKbGelInstructionPKey, CFGenKbGelInstructionBuff > subdictGelCacheIdx;
		if( dictByGelCacheIdx.containsKey( keyGelCacheIdx ) ) {
			subdictGelCacheIdx = dictByGelCacheIdx.get( keyGelCacheIdx );
		}
		else {
			subdictGelCacheIdx = new HashMap< CFGenKbGelInstructionPKey, CFGenKbGelInstructionBuff >();
			dictByGelCacheIdx.put( keyGelCacheIdx, subdictGelCacheIdx );
		}
		subdictGelCacheIdx.put( pkey, Buff );

		Map< CFGenKbGelInstructionPKey, CFGenKbGelInstructionBuff > subdictChainIdx;
		if( dictByChainIdx.containsKey( keyChainIdx ) ) {
			subdictChainIdx = dictByChainIdx.get( keyChainIdx );
		}
		else {
			subdictChainIdx = new HashMap< CFGenKbGelInstructionPKey, CFGenKbGelInstructionBuff >();
			dictByChainIdx.put( keyChainIdx, subdictChainIdx );
		}
		subdictChainIdx.put( pkey, Buff );

	}

	public CFGenKbGelInstructionBuff readDerived( CFGenKbAuthorization Authorization,
		CFGenKbGelInstructionPKey PKey )
	{
		final String S_ProcName = "CFGenKbRamGelInstruction.readDerived";
		CFGenKbGelInstructionPKey key = schema.getFactoryGelInstruction().newPKey();
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredGelCacheId( PKey.getRequiredGelCacheId() );
		key.setRequiredGelInstId( PKey.getRequiredGelInstId() );
		CFGenKbGelInstructionBuff buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	public CFGenKbGelInstructionBuff lockDerived( CFGenKbAuthorization Authorization,
		CFGenKbGelInstructionPKey PKey )
	{
		final String S_ProcName = "CFGenKbRamGelInstruction.readDerived";
		CFGenKbGelInstructionPKey key = schema.getFactoryGelInstruction().newPKey();
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredGelCacheId( PKey.getRequiredGelCacheId() );
		key.setRequiredGelInstId( PKey.getRequiredGelInstId() );
		CFGenKbGelInstructionBuff buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	public CFGenKbGelInstructionBuff[] readAllDerived( CFGenKbAuthorization Authorization ) {
		final String S_ProcName = "CFGenKbRamGelInstruction.readAllDerived";
		CFGenKbGelInstructionBuff[] retList = new CFGenKbGelInstructionBuff[ dictByPKey.values().size() ];
		Iterator< CFGenKbGelInstructionBuff > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	public CFGenKbGelInstructionBuff[] readDerivedByTenantIdx( CFGenKbAuthorization Authorization,
		long TenantId )
	{
		final String S_ProcName = "CFGenKbRamGelInstruction.readDerivedByTenantIdx";
		CFGenKbGelInstructionByTenantIdxKey key = schema.getFactoryGelInstruction().newTenantIdxKey();
		key.setRequiredTenantId( TenantId );

		CFGenKbGelInstructionBuff[] recArray;
		if( dictByTenantIdx.containsKey( key ) ) {
			Map< CFGenKbGelInstructionPKey, CFGenKbGelInstructionBuff > subdictTenantIdx
				= dictByTenantIdx.get( key );
			recArray = new CFGenKbGelInstructionBuff[ subdictTenantIdx.size() ];
			Iterator< CFGenKbGelInstructionBuff > iter = subdictTenantIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< CFGenKbGelInstructionPKey, CFGenKbGelInstructionBuff > subdictTenantIdx
				= new HashMap< CFGenKbGelInstructionPKey, CFGenKbGelInstructionBuff >();
			dictByTenantIdx.put( key, subdictTenantIdx );
			recArray = new CFGenKbGelInstructionBuff[0];
		}
		return( recArray );
	}

	public CFGenKbGelInstructionBuff[] readDerivedByGelCacheIdx( CFGenKbAuthorization Authorization,
		long TenantId,
		long GelCacheId )
	{
		final String S_ProcName = "CFGenKbRamGelInstruction.readDerivedByGelCacheIdx";
		CFGenKbGelInstructionByGelCacheIdxKey key = schema.getFactoryGelInstruction().newGelCacheIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );

		CFGenKbGelInstructionBuff[] recArray;
		if( dictByGelCacheIdx.containsKey( key ) ) {
			Map< CFGenKbGelInstructionPKey, CFGenKbGelInstructionBuff > subdictGelCacheIdx
				= dictByGelCacheIdx.get( key );
			recArray = new CFGenKbGelInstructionBuff[ subdictGelCacheIdx.size() ];
			Iterator< CFGenKbGelInstructionBuff > iter = subdictGelCacheIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< CFGenKbGelInstructionPKey, CFGenKbGelInstructionBuff > subdictGelCacheIdx
				= new HashMap< CFGenKbGelInstructionPKey, CFGenKbGelInstructionBuff >();
			dictByGelCacheIdx.put( key, subdictGelCacheIdx );
			recArray = new CFGenKbGelInstructionBuff[0];
		}
		return( recArray );
	}

	public CFGenKbGelInstructionBuff[] readDerivedByChainIdx( CFGenKbAuthorization Authorization,
		Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId )
	{
		final String S_ProcName = "CFGenKbRamGelInstruction.readDerivedByChainIdx";
		CFGenKbGelInstructionByChainIdxKey key = schema.getFactoryGelInstruction().newChainIdxKey();
		key.setOptionalChainInstTenantId( ChainInstTenantId );
		key.setOptionalChainInstGelCacheId( ChainInstGelCacheId );
		key.setOptionalChainInstGelInstId( ChainInstGelInstId );

		CFGenKbGelInstructionBuff[] recArray;
		if( dictByChainIdx.containsKey( key ) ) {
			Map< CFGenKbGelInstructionPKey, CFGenKbGelInstructionBuff > subdictChainIdx
				= dictByChainIdx.get( key );
			recArray = new CFGenKbGelInstructionBuff[ subdictChainIdx.size() ];
			Iterator< CFGenKbGelInstructionBuff > iter = subdictChainIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< CFGenKbGelInstructionPKey, CFGenKbGelInstructionBuff > subdictChainIdx
				= new HashMap< CFGenKbGelInstructionPKey, CFGenKbGelInstructionBuff >();
			dictByChainIdx.put( key, subdictChainIdx );
			recArray = new CFGenKbGelInstructionBuff[0];
		}
		return( recArray );
	}

	public CFGenKbGelInstructionBuff readDerivedByPIdx( CFGenKbAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		final String S_ProcName = "CFGenKbRamGelInstruction.readDerivedByPIdx() ";
		CFGenKbGelInstructionPKey key = schema.getFactoryGelInstruction().newPKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		key.setRequiredGelInstId( GelInstId );

		CFGenKbGelInstructionBuff buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	public CFGenKbGelInstructionBuff readBuff( CFGenKbAuthorization Authorization,
		CFGenKbGelInstructionPKey PKey )
	{
		final String S_ProcName = "CFGenKbRamGelInstruction.readBuff";
		CFGenKbGelInstructionBuff buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( ! buff.getClassCode().equals( "a916" ) ) ) {
			buff = null;
		}
		return( buff );
	}

	public CFGenKbGelInstructionBuff lockBuff( CFGenKbAuthorization Authorization,
		CFGenKbGelInstructionPKey PKey )
	{
		final String S_ProcName = "lockBuff";
		CFGenKbGelInstructionBuff buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( ! buff.getClassCode().equals( "a916" ) ) ) {
			buff = null;
		}
		return( buff );
	}

	public CFGenKbGelInstructionBuff[] readAllBuff( CFGenKbAuthorization Authorization )
	{
		final String S_ProcName = "CFGenKbRamGelInstruction.readAllBuff";
		CFGenKbGelInstructionBuff buff;
		ArrayList<CFGenKbGelInstructionBuff> filteredList = new ArrayList<CFGenKbGelInstructionBuff>();
		CFGenKbGelInstructionBuff[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && buff.getClassCode().equals( "a916" ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new CFGenKbGelInstructionBuff[0] ) );
	}

	public CFGenKbGelInstructionBuff readBuffByPIdx( CFGenKbAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		final String S_ProcName = "CFGenKbRamGelInstruction.readBuffByPIdx() ";
		CFGenKbGelInstructionBuff buff = readDerivedByPIdx( Authorization,
			TenantId,
			GelCacheId,
			GelInstId );
		if( ( buff != null ) && buff.getClassCode().equals( "a916" ) ) {
			return( (CFGenKbGelInstructionBuff)buff );
		}
		else {
			return( null );
		}
	}

	public CFGenKbGelInstructionBuff[] readBuffByTenantIdx( CFGenKbAuthorization Authorization,
		long TenantId )
	{
		final String S_ProcName = "CFGenKbRamGelInstruction.readBuffByTenantIdx() ";
		CFGenKbGelInstructionBuff buff;
		ArrayList<CFGenKbGelInstructionBuff> filteredList = new ArrayList<CFGenKbGelInstructionBuff>();
		CFGenKbGelInstructionBuff[] buffList = readDerivedByTenantIdx( Authorization,
			TenantId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && buff.getClassCode().equals( "a916" ) ) {
				filteredList.add( (CFGenKbGelInstructionBuff)buff );
			}
		}
		return( filteredList.toArray( new CFGenKbGelInstructionBuff[0] ) );
	}

	public CFGenKbGelInstructionBuff[] readBuffByGelCacheIdx( CFGenKbAuthorization Authorization,
		long TenantId,
		long GelCacheId )
	{
		final String S_ProcName = "CFGenKbRamGelInstruction.readBuffByGelCacheIdx() ";
		CFGenKbGelInstructionBuff buff;
		ArrayList<CFGenKbGelInstructionBuff> filteredList = new ArrayList<CFGenKbGelInstructionBuff>();
		CFGenKbGelInstructionBuff[] buffList = readDerivedByGelCacheIdx( Authorization,
			TenantId,
			GelCacheId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && buff.getClassCode().equals( "a916" ) ) {
				filteredList.add( (CFGenKbGelInstructionBuff)buff );
			}
		}
		return( filteredList.toArray( new CFGenKbGelInstructionBuff[0] ) );
	}

	public CFGenKbGelInstructionBuff[] readBuffByChainIdx( CFGenKbAuthorization Authorization,
		Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId )
	{
		final String S_ProcName = "CFGenKbRamGelInstruction.readBuffByChainIdx() ";
		CFGenKbGelInstructionBuff buff;
		ArrayList<CFGenKbGelInstructionBuff> filteredList = new ArrayList<CFGenKbGelInstructionBuff>();
		CFGenKbGelInstructionBuff[] buffList = readDerivedByChainIdx( Authorization,
			ChainInstTenantId,
			ChainInstGelCacheId,
			ChainInstGelInstId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && buff.getClassCode().equals( "a916" ) ) {
				filteredList.add( (CFGenKbGelInstructionBuff)buff );
			}
		}
		return( filteredList.toArray( new CFGenKbGelInstructionBuff[0] ) );
	}

	public void updateGelInstruction( CFGenKbAuthorization Authorization,
		CFGenKbGelInstructionBuff Buff )
	{
		CFGenKbGelInstructionPKey pkey = schema.getFactoryGelInstruction().newPKey();
		pkey.setClassCode( Buff.getClassCode() );
		pkey.setRequiredTenantId( Buff.getRequiredTenantId() );
		pkey.setRequiredGelCacheId( Buff.getRequiredGelCacheId() );
		pkey.setRequiredGelInstId( Buff.getRequiredGelInstId() );
		CFGenKbGelInstructionBuff existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFLibStaleCacheDetectedException( getClass(),
				"updateGelInstruction",
				"Existing record not found",
				"GelInstruction",
				pkey );
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() ) {
			throw new CFLibCollisionDetectedException( getClass(),
				"updateGelInstruction",
				pkey );
		}
		Buff.setRequiredRevision( Buff.getRequiredRevision() + 1 );
		CFGenKbGelInstructionByTenantIdxKey existingKeyTenantIdx = schema.getFactoryGelInstruction().newTenantIdxKey();
		existingKeyTenantIdx.setRequiredTenantId( existing.getRequiredTenantId() );

		CFGenKbGelInstructionByTenantIdxKey newKeyTenantIdx = schema.getFactoryGelInstruction().newTenantIdxKey();
		newKeyTenantIdx.setRequiredTenantId( Buff.getRequiredTenantId() );

		CFGenKbGelInstructionByGelCacheIdxKey existingKeyGelCacheIdx = schema.getFactoryGelInstruction().newGelCacheIdxKey();
		existingKeyGelCacheIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		existingKeyGelCacheIdx.setRequiredGelCacheId( existing.getRequiredGelCacheId() );

		CFGenKbGelInstructionByGelCacheIdxKey newKeyGelCacheIdx = schema.getFactoryGelInstruction().newGelCacheIdxKey();
		newKeyGelCacheIdx.setRequiredTenantId( Buff.getRequiredTenantId() );
		newKeyGelCacheIdx.setRequiredGelCacheId( Buff.getRequiredGelCacheId() );

		CFGenKbGelInstructionByChainIdxKey existingKeyChainIdx = schema.getFactoryGelInstruction().newChainIdxKey();
		existingKeyChainIdx.setOptionalChainInstTenantId( existing.getOptionalChainInstTenantId() );
		existingKeyChainIdx.setOptionalChainInstGelCacheId( existing.getOptionalChainInstGelCacheId() );
		existingKeyChainIdx.setOptionalChainInstGelInstId( existing.getOptionalChainInstGelInstId() );

		CFGenKbGelInstructionByChainIdxKey newKeyChainIdx = schema.getFactoryGelInstruction().newChainIdxKey();
		newKeyChainIdx.setOptionalChainInstTenantId( Buff.getOptionalChainInstTenantId() );
		newKeyChainIdx.setOptionalChainInstGelCacheId( Buff.getOptionalChainInstGelCacheId() );
		newKeyChainIdx.setOptionalChainInstGelInstId( Buff.getOptionalChainInstGelInstId() );

		// Check unique indexes

		// Validate foreign keys

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableTenant().readDerivedByIdIdx( Authorization,
						Buff.getRequiredTenantId() ) )
				{
					throw new CFLibUnresolvedRelationException( getClass(),
						"updateGelInstruction",
						"Owner",
						"Tenant",
						"Tenant",
						null );
				}
			}
		}

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableGelCache().readDerivedByIdIdx( Authorization,
						Buff.getRequiredTenantId(),
						Buff.getRequiredGelCacheId() ) )
				{
					throw new CFLibUnresolvedRelationException( getClass(),
						"updateGelInstruction",
						"Container",
						"GelCache",
						"GelCache",
						null );
				}
			}
		}

		// Update is valid

		Map< CFGenKbGelInstructionPKey, CFGenKbGelInstructionBuff > subdict;

		dictByPKey.remove( pkey );
		dictByPKey.put( pkey, Buff );

		subdict = dictByTenantIdx.get( existingKeyTenantIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByTenantIdx.containsKey( newKeyTenantIdx ) ) {
			subdict = dictByTenantIdx.get( newKeyTenantIdx );
		}
		else {
			subdict = new HashMap< CFGenKbGelInstructionPKey, CFGenKbGelInstructionBuff >();
			dictByTenantIdx.put( newKeyTenantIdx, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictByGelCacheIdx.get( existingKeyGelCacheIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByGelCacheIdx.containsKey( newKeyGelCacheIdx ) ) {
			subdict = dictByGelCacheIdx.get( newKeyGelCacheIdx );
		}
		else {
			subdict = new HashMap< CFGenKbGelInstructionPKey, CFGenKbGelInstructionBuff >();
			dictByGelCacheIdx.put( newKeyGelCacheIdx, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictByChainIdx.get( existingKeyChainIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByChainIdx.containsKey( newKeyChainIdx ) ) {
			subdict = dictByChainIdx.get( newKeyChainIdx );
		}
		else {
			subdict = new HashMap< CFGenKbGelInstructionPKey, CFGenKbGelInstructionBuff >();
			dictByChainIdx.put( newKeyChainIdx, subdict );
		}
		subdict.put( pkey, Buff );

	}

	public void deleteGelInstruction( CFGenKbAuthorization Authorization,
		CFGenKbGelInstructionBuff Buff )
	{
		final String S_ProcName = "CFGenKbRamGelInstructionTable.deleteGelInstruction() ";
		String classCode;
		CFGenKbGelInstructionPKey pkey = schema.getFactoryGelInstruction().newPKey();
		pkey.setClassCode( Buff.getClassCode() );
		pkey.setRequiredTenantId( Buff.getRequiredTenantId() );
		pkey.setRequiredGelCacheId( Buff.getRequiredGelCacheId() );
		pkey.setRequiredGelInstId( Buff.getRequiredGelInstId() );
		CFGenKbGelInstructionBuff existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFLibCollisionDetectedException( getClass(),
				"deleteGelInstruction",
				pkey );
		}
		CFGenKbGelInstructionByTenantIdxKey keyTenantIdx = schema.getFactoryGelInstruction().newTenantIdxKey();
		keyTenantIdx.setRequiredTenantId( existing.getRequiredTenantId() );

		CFGenKbGelInstructionByGelCacheIdxKey keyGelCacheIdx = schema.getFactoryGelInstruction().newGelCacheIdxKey();
		keyGelCacheIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		keyGelCacheIdx.setRequiredGelCacheId( existing.getRequiredGelCacheId() );

		CFGenKbGelInstructionByChainIdxKey keyChainIdx = schema.getFactoryGelInstruction().newChainIdxKey();
		keyChainIdx.setOptionalChainInstTenantId( existing.getOptionalChainInstTenantId() );
		keyChainIdx.setOptionalChainInstGelCacheId( existing.getOptionalChainInstGelCacheId() );
		keyChainIdx.setOptionalChainInstGelInstId( existing.getOptionalChainInstGelInstId() );

		// Validate reverse foreign keys

		if( schema.getTableGelIterator().readDerivedByPIdx( Authorization,
					existing.getRequiredTenantId(),
					existing.getRequiredGelCacheId(),
					existing.getRequiredGelInstId() ) != null )
		{
			throw new CFLibDependentsDetectedException( getClass(),
				"deleteGelInstruction",
				"Superclass",
				"SuperClass",
				"GelIterator",
				pkey );
		}

		if( schema.getTableGelSpread().readDerivedByPIdx( Authorization,
					existing.getRequiredTenantId(),
					existing.getRequiredGelCacheId(),
					existing.getRequiredGelInstId() ) != null )
		{
			throw new CFLibDependentsDetectedException( getClass(),
				"deleteGelInstruction",
				"Superclass",
				"SuperClass",
				"GelSpread",
				pkey );
		}

		if( schema.getTableGelPop().readDerivedByPIdx( Authorization,
					existing.getRequiredTenantId(),
					existing.getRequiredGelCacheId(),
					existing.getRequiredGelInstId() ) != null )
		{
			throw new CFLibDependentsDetectedException( getClass(),
				"deleteGelInstruction",
				"Superclass",
				"SuperClass",
				"GelPop",
				pkey );
		}

		if( schema.getTableGelPrefixLine().readDerivedByPIdx( Authorization,
					existing.getRequiredTenantId(),
					existing.getRequiredGelCacheId(),
					existing.getRequiredGelInstId() ) != null )
		{
			throw new CFLibDependentsDetectedException( getClass(),
				"deleteGelInstruction",
				"Superclass",
				"SuperClass",
				"GelPrefixLine",
				pkey );
		}

		if( schema.getTableGelReference().readDerivedByPIdx( Authorization,
					existing.getRequiredTenantId(),
					existing.getRequiredGelCacheId(),
					existing.getRequiredGelInstId() ) != null )
		{
			throw new CFLibDependentsDetectedException( getClass(),
				"deleteGelInstruction",
				"Superclass",
				"SuperClass",
				"GelReference",
				pkey );
		}

		if( schema.getTableGelCall().readDerivedByPIdx( Authorization,
					existing.getRequiredTenantId(),
					existing.getRequiredGelCacheId(),
					existing.getRequiredGelInstId() ) != null )
		{
			throw new CFLibDependentsDetectedException( getClass(),
				"deleteGelInstruction",
				"Superclass",
				"SuperClass",
				"GelCall",
				pkey );
		}

		if( schema.getTableGelSequence().readDerivedByPIdx( Authorization,
					existing.getRequiredTenantId(),
					existing.getRequiredGelCacheId(),
					existing.getRequiredGelInstId() ) != null )
		{
			throw new CFLibDependentsDetectedException( getClass(),
				"deleteGelInstruction",
				"Superclass",
				"SuperClass",
				"GelSequence",
				pkey );
		}

		if( schema.getTableGelSwitch().readDerivedByPIdx( Authorization,
					existing.getRequiredTenantId(),
					existing.getRequiredGelCacheId(),
					existing.getRequiredGelInstId() ) != null )
		{
			throw new CFLibDependentsDetectedException( getClass(),
				"deleteGelInstruction",
				"Superclass",
				"SuperClass",
				"GelSwitch",
				pkey );
		}

		if( schema.getTableGelBoilerplate().readDerivedByPIdx( Authorization,
					existing.getRequiredTenantId(),
					existing.getRequiredGelCacheId(),
					existing.getRequiredGelInstId() ) != null )
		{
			throw new CFLibDependentsDetectedException( getClass(),
				"deleteGelInstruction",
				"Superclass",
				"SuperClass",
				"GelBoilerplate",
				pkey );
		}

		if( schema.getTableGelBuiltin().readDerivedByPIdx( Authorization,
					existing.getRequiredTenantId(),
					existing.getRequiredGelCacheId(),
					existing.getRequiredGelInstId() ) != null )
		{
			throw new CFLibDependentsDetectedException( getClass(),
				"deleteGelInstruction",
				"Superclass",
				"SuperClass",
				"GelBuiltin",
				pkey );
		}

		if( schema.getTableGelConstrain().readDerivedByPIdx( Authorization,
					existing.getRequiredTenantId(),
					existing.getRequiredGelCacheId(),
					existing.getRequiredGelInstId() ) != null )
		{
			throw new CFLibDependentsDetectedException( getClass(),
				"deleteGelInstruction",
				"Superclass",
				"SuperClass",
				"GelConstrain",
				pkey );
		}

		if( schema.getTableGelCounter().readDerivedByPIdx( Authorization,
					existing.getRequiredTenantId(),
					existing.getRequiredGelCacheId(),
					existing.getRequiredGelInstId() ) != null )
		{
			throw new CFLibDependentsDetectedException( getClass(),
				"deleteGelInstruction",
				"Superclass",
				"SuperClass",
				"GelCounter",
				pkey );
		}

		if( schema.getTableGelExpansion().readDerivedByPIdx( Authorization,
					existing.getRequiredTenantId(),
					existing.getRequiredGelCacheId(),
					existing.getRequiredGelInstId() ) != null )
		{
			throw new CFLibDependentsDetectedException( getClass(),
				"deleteGelInstruction",
				"Superclass",
				"SuperClass",
				"GelExpansion",
				pkey );
		}

		if( schema.getTableGelModifier().readDerivedByPIdx( Authorization,
					existing.getRequiredTenantId(),
					existing.getRequiredGelCacheId(),
					existing.getRequiredGelInstId() ) != null )
		{
			throw new CFLibDependentsDetectedException( getClass(),
				"deleteGelInstruction",
				"Superclass",
				"SuperClass",
				"GelModifier",
				pkey );
		}

		// Delete is valid
		Map< CFGenKbGelInstructionPKey, CFGenKbGelInstructionBuff > subdict;

		dictByPKey.remove( pkey );

		subdict = dictByTenantIdx.get( keyTenantIdx );
		subdict.remove( pkey );

		subdict = dictByGelCacheIdx.get( keyGelCacheIdx );
		subdict.remove( pkey );

		subdict = dictByChainIdx.get( keyChainIdx );
		subdict.remove( pkey );

	}
	public void deleteGelInstructionByPIdx( CFGenKbAuthorization Authorization,
		long argTenantId,
		long argGelCacheId,
		long argGelInstId )
	{
		CFGenKbGelInstructionPKey key = schema.getFactoryGelInstruction().newPKey();
		key.setRequiredTenantId( argTenantId );
		key.setRequiredGelCacheId( argGelCacheId );
		key.setRequiredGelInstId( argGelInstId );
		deleteGelInstructionByPIdx( Authorization, key );
	}

	public void deleteGelInstructionByPIdx( CFGenKbAuthorization Authorization,
		CFGenKbGelInstructionPKey argKey )
	{
		final String S_ProcName = "deleteGelInstructionByPIdx";
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		CFGenKbGelInstructionBuff cur;
		LinkedList<CFGenKbGelInstructionBuff> matchSet = new LinkedList<CFGenKbGelInstructionBuff>();
		Iterator<CFGenKbGelInstructionBuff> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<CFGenKbGelInstructionBuff> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = schema.getTableGelInstruction().readDerivedByPIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId(),
				cur.getRequiredGelInstId() );
			String subClassCode = cur.getClassCode();
			if( "a916".equals( subClassCode ) ) {
				schema.getTableGelInstruction().deleteGelInstruction( Authorization, cur );
			}
			else if( "a917".equals( subClassCode ) ) {
				schema.getTableGelIterator().deleteGelIterator( Authorization, (CFGenKbGelIteratorBuff)cur );
			}
			else if( "a918".equals( subClassCode ) ) {
				schema.getTableGelSpread().deleteGelSpread( Authorization, (CFGenKbGelSpreadBuff)cur );
			}
			else if( "a919".equals( subClassCode ) ) {
				schema.getTableGelPop().deleteGelPop( Authorization, (CFGenKbGelPopBuff)cur );
			}
			else if( "a91a".equals( subClassCode ) ) {
				schema.getTableGelPrefixLine().deleteGelPrefixLine( Authorization, (CFGenKbGelPrefixLineBuff)cur );
			}
			else if( "a91b".equals( subClassCode ) ) {
				schema.getTableGelReference().deleteGelReference( Authorization, (CFGenKbGelReferenceBuff)cur );
			}
			else if( "a91c".equals( subClassCode ) ) {
				schema.getTableGelCall().deleteGelCall( Authorization, (CFGenKbGelCallBuff)cur );
			}
			else if( "a91d".equals( subClassCode ) ) {
				schema.getTableGelSequence().deleteGelSequence( Authorization, (CFGenKbGelSequenceBuff)cur );
			}
			else if( "a92e".equals( subClassCode ) ) {
				schema.getTableGelExecutable().deleteGelExecutable( Authorization, (CFGenKbGelExecutableBuff)cur );
			}
			else if( "a91e".equals( subClassCode ) ) {
				schema.getTableGelSwitch().deleteGelSwitch( Authorization, (CFGenKbGelSwitchBuff)cur );
			}
			else if( "a929".equals( subClassCode ) ) {
				schema.getTableGelBoilerplate().deleteGelBoilerplate( Authorization, (CFGenKbGelBoilerplateBuff)cur );
			}
			else if( "a92a".equals( subClassCode ) ) {
				schema.getTableGelError().deleteGelError( Authorization, (CFGenKbGelErrorBuff)cur );
			}
			else if( "a92b".equals( subClassCode ) ) {
				schema.getTableGelBuiltin().deleteGelBuiltin( Authorization, (CFGenKbGelBuiltinBuff)cur );
			}
			else if( "a92c".equals( subClassCode ) ) {
				schema.getTableGelConstrain().deleteGelConstrain( Authorization, (CFGenKbGelConstrainBuff)cur );
			}
			else if( "a92d".equals( subClassCode ) ) {
				schema.getTableGelCounter().deleteGelCounter( Authorization, (CFGenKbGelCounterBuff)cur );
			}
			else if( "a92f".equals( subClassCode ) ) {
				schema.getTableGelExpansion().deleteGelExpansion( Authorization, (CFGenKbGelExpansionBuff)cur );
			}
			else if( "a930".equals( subClassCode ) ) {
				schema.getTableGelModifier().deleteGelModifier( Authorization, (CFGenKbGelModifierBuff)cur );
			}
			else {
				throw new CFLibUnsupportedClassException( getClass(),
					S_ProcName,
					"subClassCode",
					cur,
					"Instance of or subclass of GelInstruction must not be \"" + subClassCode + "\"" );
			}
		}
	}

	public void deleteGelInstructionByTenantIdx( CFGenKbAuthorization Authorization,
		long argTenantId )
	{
		CFGenKbGelInstructionByTenantIdxKey key = schema.getFactoryGelInstruction().newTenantIdxKey();
		key.setRequiredTenantId( argTenantId );
		deleteGelInstructionByTenantIdx( Authorization, key );
	}

	public void deleteGelInstructionByTenantIdx( CFGenKbAuthorization Authorization,
		CFGenKbGelInstructionByTenantIdxKey argKey )
	{
		final String S_ProcName = "deleteGelInstructionByTenantIdx";
		CFGenKbGelInstructionBuff cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<CFGenKbGelInstructionBuff> matchSet = new LinkedList<CFGenKbGelInstructionBuff>();
		Iterator<CFGenKbGelInstructionBuff> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<CFGenKbGelInstructionBuff> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = schema.getTableGelInstruction().readDerivedByPIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId(),
				cur.getRequiredGelInstId() );
			String subClassCode = cur.getClassCode();
			if( "a916".equals( subClassCode ) ) {
				schema.getTableGelInstruction().deleteGelInstruction( Authorization, cur );
			}
			else if( "a917".equals( subClassCode ) ) {
				schema.getTableGelIterator().deleteGelIterator( Authorization, (CFGenKbGelIteratorBuff)cur );
			}
			else if( "a918".equals( subClassCode ) ) {
				schema.getTableGelSpread().deleteGelSpread( Authorization, (CFGenKbGelSpreadBuff)cur );
			}
			else if( "a919".equals( subClassCode ) ) {
				schema.getTableGelPop().deleteGelPop( Authorization, (CFGenKbGelPopBuff)cur );
			}
			else if( "a91a".equals( subClassCode ) ) {
				schema.getTableGelPrefixLine().deleteGelPrefixLine( Authorization, (CFGenKbGelPrefixLineBuff)cur );
			}
			else if( "a91b".equals( subClassCode ) ) {
				schema.getTableGelReference().deleteGelReference( Authorization, (CFGenKbGelReferenceBuff)cur );
			}
			else if( "a91c".equals( subClassCode ) ) {
				schema.getTableGelCall().deleteGelCall( Authorization, (CFGenKbGelCallBuff)cur );
			}
			else if( "a91d".equals( subClassCode ) ) {
				schema.getTableGelSequence().deleteGelSequence( Authorization, (CFGenKbGelSequenceBuff)cur );
			}
			else if( "a92e".equals( subClassCode ) ) {
				schema.getTableGelExecutable().deleteGelExecutable( Authorization, (CFGenKbGelExecutableBuff)cur );
			}
			else if( "a91e".equals( subClassCode ) ) {
				schema.getTableGelSwitch().deleteGelSwitch( Authorization, (CFGenKbGelSwitchBuff)cur );
			}
			else if( "a929".equals( subClassCode ) ) {
				schema.getTableGelBoilerplate().deleteGelBoilerplate( Authorization, (CFGenKbGelBoilerplateBuff)cur );
			}
			else if( "a92a".equals( subClassCode ) ) {
				schema.getTableGelError().deleteGelError( Authorization, (CFGenKbGelErrorBuff)cur );
			}
			else if( "a92b".equals( subClassCode ) ) {
				schema.getTableGelBuiltin().deleteGelBuiltin( Authorization, (CFGenKbGelBuiltinBuff)cur );
			}
			else if( "a92c".equals( subClassCode ) ) {
				schema.getTableGelConstrain().deleteGelConstrain( Authorization, (CFGenKbGelConstrainBuff)cur );
			}
			else if( "a92d".equals( subClassCode ) ) {
				schema.getTableGelCounter().deleteGelCounter( Authorization, (CFGenKbGelCounterBuff)cur );
			}
			else if( "a92f".equals( subClassCode ) ) {
				schema.getTableGelExpansion().deleteGelExpansion( Authorization, (CFGenKbGelExpansionBuff)cur );
			}
			else if( "a930".equals( subClassCode ) ) {
				schema.getTableGelModifier().deleteGelModifier( Authorization, (CFGenKbGelModifierBuff)cur );
			}
			else {
				throw new CFLibUnsupportedClassException( getClass(),
					S_ProcName,
					"subClassCode",
					cur,
					"Instance of or subclass of GelInstruction must not be \"" + subClassCode + "\"" );
			}
		}
	}

	public void deleteGelInstructionByGelCacheIdx( CFGenKbAuthorization Authorization,
		long argTenantId,
		long argGelCacheId )
	{
		CFGenKbGelInstructionByGelCacheIdxKey key = schema.getFactoryGelInstruction().newGelCacheIdxKey();
		key.setRequiredTenantId( argTenantId );
		key.setRequiredGelCacheId( argGelCacheId );
		deleteGelInstructionByGelCacheIdx( Authorization, key );
	}

	public void deleteGelInstructionByGelCacheIdx( CFGenKbAuthorization Authorization,
		CFGenKbGelInstructionByGelCacheIdxKey argKey )
	{
		final String S_ProcName = "deleteGelInstructionByGelCacheIdx";
		CFGenKbGelInstructionBuff cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<CFGenKbGelInstructionBuff> matchSet = new LinkedList<CFGenKbGelInstructionBuff>();
		Iterator<CFGenKbGelInstructionBuff> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<CFGenKbGelInstructionBuff> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = schema.getTableGelInstruction().readDerivedByPIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId(),
				cur.getRequiredGelInstId() );
			String subClassCode = cur.getClassCode();
			if( "a916".equals( subClassCode ) ) {
				schema.getTableGelInstruction().deleteGelInstruction( Authorization, cur );
			}
			else if( "a917".equals( subClassCode ) ) {
				schema.getTableGelIterator().deleteGelIterator( Authorization, (CFGenKbGelIteratorBuff)cur );
			}
			else if( "a918".equals( subClassCode ) ) {
				schema.getTableGelSpread().deleteGelSpread( Authorization, (CFGenKbGelSpreadBuff)cur );
			}
			else if( "a919".equals( subClassCode ) ) {
				schema.getTableGelPop().deleteGelPop( Authorization, (CFGenKbGelPopBuff)cur );
			}
			else if( "a91a".equals( subClassCode ) ) {
				schema.getTableGelPrefixLine().deleteGelPrefixLine( Authorization, (CFGenKbGelPrefixLineBuff)cur );
			}
			else if( "a91b".equals( subClassCode ) ) {
				schema.getTableGelReference().deleteGelReference( Authorization, (CFGenKbGelReferenceBuff)cur );
			}
			else if( "a91c".equals( subClassCode ) ) {
				schema.getTableGelCall().deleteGelCall( Authorization, (CFGenKbGelCallBuff)cur );
			}
			else if( "a91d".equals( subClassCode ) ) {
				schema.getTableGelSequence().deleteGelSequence( Authorization, (CFGenKbGelSequenceBuff)cur );
			}
			else if( "a92e".equals( subClassCode ) ) {
				schema.getTableGelExecutable().deleteGelExecutable( Authorization, (CFGenKbGelExecutableBuff)cur );
			}
			else if( "a91e".equals( subClassCode ) ) {
				schema.getTableGelSwitch().deleteGelSwitch( Authorization, (CFGenKbGelSwitchBuff)cur );
			}
			else if( "a929".equals( subClassCode ) ) {
				schema.getTableGelBoilerplate().deleteGelBoilerplate( Authorization, (CFGenKbGelBoilerplateBuff)cur );
			}
			else if( "a92a".equals( subClassCode ) ) {
				schema.getTableGelError().deleteGelError( Authorization, (CFGenKbGelErrorBuff)cur );
			}
			else if( "a92b".equals( subClassCode ) ) {
				schema.getTableGelBuiltin().deleteGelBuiltin( Authorization, (CFGenKbGelBuiltinBuff)cur );
			}
			else if( "a92c".equals( subClassCode ) ) {
				schema.getTableGelConstrain().deleteGelConstrain( Authorization, (CFGenKbGelConstrainBuff)cur );
			}
			else if( "a92d".equals( subClassCode ) ) {
				schema.getTableGelCounter().deleteGelCounter( Authorization, (CFGenKbGelCounterBuff)cur );
			}
			else if( "a92f".equals( subClassCode ) ) {
				schema.getTableGelExpansion().deleteGelExpansion( Authorization, (CFGenKbGelExpansionBuff)cur );
			}
			else if( "a930".equals( subClassCode ) ) {
				schema.getTableGelModifier().deleteGelModifier( Authorization, (CFGenKbGelModifierBuff)cur );
			}
			else {
				throw new CFLibUnsupportedClassException( getClass(),
					S_ProcName,
					"subClassCode",
					cur,
					"Instance of or subclass of GelInstruction must not be \"" + subClassCode + "\"" );
			}
		}
	}

	public void deleteGelInstructionByChainIdx( CFGenKbAuthorization Authorization,
		Long argChainInstTenantId,
		Long argChainInstGelCacheId,
		Long argChainInstGelInstId )
	{
		CFGenKbGelInstructionByChainIdxKey key = schema.getFactoryGelInstruction().newChainIdxKey();
		key.setOptionalChainInstTenantId( argChainInstTenantId );
		key.setOptionalChainInstGelCacheId( argChainInstGelCacheId );
		key.setOptionalChainInstGelInstId( argChainInstGelInstId );
		deleteGelInstructionByChainIdx( Authorization, key );
	}

	public void deleteGelInstructionByChainIdx( CFGenKbAuthorization Authorization,
		CFGenKbGelInstructionByChainIdxKey argKey )
	{
		final String S_ProcName = "deleteGelInstructionByChainIdx";
		CFGenKbGelInstructionBuff cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalChainInstTenantId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalChainInstGelCacheId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalChainInstGelInstId() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<CFGenKbGelInstructionBuff> matchSet = new LinkedList<CFGenKbGelInstructionBuff>();
		Iterator<CFGenKbGelInstructionBuff> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<CFGenKbGelInstructionBuff> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = schema.getTableGelInstruction().readDerivedByPIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId(),
				cur.getRequiredGelInstId() );
			String subClassCode = cur.getClassCode();
			if( "a916".equals( subClassCode ) ) {
				schema.getTableGelInstruction().deleteGelInstruction( Authorization, cur );
			}
			else if( "a917".equals( subClassCode ) ) {
				schema.getTableGelIterator().deleteGelIterator( Authorization, (CFGenKbGelIteratorBuff)cur );
			}
			else if( "a918".equals( subClassCode ) ) {
				schema.getTableGelSpread().deleteGelSpread( Authorization, (CFGenKbGelSpreadBuff)cur );
			}
			else if( "a919".equals( subClassCode ) ) {
				schema.getTableGelPop().deleteGelPop( Authorization, (CFGenKbGelPopBuff)cur );
			}
			else if( "a91a".equals( subClassCode ) ) {
				schema.getTableGelPrefixLine().deleteGelPrefixLine( Authorization, (CFGenKbGelPrefixLineBuff)cur );
			}
			else if( "a91b".equals( subClassCode ) ) {
				schema.getTableGelReference().deleteGelReference( Authorization, (CFGenKbGelReferenceBuff)cur );
			}
			else if( "a91c".equals( subClassCode ) ) {
				schema.getTableGelCall().deleteGelCall( Authorization, (CFGenKbGelCallBuff)cur );
			}
			else if( "a91d".equals( subClassCode ) ) {
				schema.getTableGelSequence().deleteGelSequence( Authorization, (CFGenKbGelSequenceBuff)cur );
			}
			else if( "a92e".equals( subClassCode ) ) {
				schema.getTableGelExecutable().deleteGelExecutable( Authorization, (CFGenKbGelExecutableBuff)cur );
			}
			else if( "a91e".equals( subClassCode ) ) {
				schema.getTableGelSwitch().deleteGelSwitch( Authorization, (CFGenKbGelSwitchBuff)cur );
			}
			else if( "a929".equals( subClassCode ) ) {
				schema.getTableGelBoilerplate().deleteGelBoilerplate( Authorization, (CFGenKbGelBoilerplateBuff)cur );
			}
			else if( "a92a".equals( subClassCode ) ) {
				schema.getTableGelError().deleteGelError( Authorization, (CFGenKbGelErrorBuff)cur );
			}
			else if( "a92b".equals( subClassCode ) ) {
				schema.getTableGelBuiltin().deleteGelBuiltin( Authorization, (CFGenKbGelBuiltinBuff)cur );
			}
			else if( "a92c".equals( subClassCode ) ) {
				schema.getTableGelConstrain().deleteGelConstrain( Authorization, (CFGenKbGelConstrainBuff)cur );
			}
			else if( "a92d".equals( subClassCode ) ) {
				schema.getTableGelCounter().deleteGelCounter( Authorization, (CFGenKbGelCounterBuff)cur );
			}
			else if( "a92f".equals( subClassCode ) ) {
				schema.getTableGelExpansion().deleteGelExpansion( Authorization, (CFGenKbGelExpansionBuff)cur );
			}
			else if( "a930".equals( subClassCode ) ) {
				schema.getTableGelModifier().deleteGelModifier( Authorization, (CFGenKbGelModifierBuff)cur );
			}
			else {
				throw new CFLibUnsupportedClassException( getClass(),
					S_ProcName,
					"subClassCode",
					cur,
					"Instance of or subclass of GelInstruction must not be \"" + subClassCode + "\"" );
			}
		}
	}

	public void releasePreparedStatements() {
	}
}fcgenkbram;
