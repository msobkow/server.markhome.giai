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
 *	CFGenKbRamRuleCartTable in-memory RAM DbIO implementation
 *	for RuleCart.
 */
public class CFGenKbRamRuleCartTable
	implements ICFGenKbRuleCartTable
{
	private ICFGenKbSchema schema;
	private Map< CFGenKbRuleCartPKey,
				CFGenKbRuleCartBuff > dictByPKey
		= new HashMap< CFGenKbRuleCartPKey,
				CFGenKbRuleCartBuff >();
	private Map< CFGenKbRuleCartByTenantIdxKey,
				Map< CFGenKbRuleCartPKey,
					CFGenKbRuleCartBuff >> dictByTenantIdx
		= new HashMap< CFGenKbRuleCartByTenantIdxKey,
				Map< CFGenKbRuleCartPKey,
					CFGenKbRuleCartBuff >>();
	private Map< CFGenKbRuleCartByNameIdxKey,
			CFGenKbRuleCartBuff > dictByNameIdx
		= new HashMap< CFGenKbRuleCartByNameIdxKey,
			CFGenKbRuleCartBuff >();

	public CFGenKbRamRuleCartTable( ICFGenKbSchema argSchema ) {
		schema = argSchema;
	}

	public void createRuleCart( CFGenKbAuthorization Authorization,
		CFGenKbRuleCartBuff Buff )
	{
		final String S_ProcName = "createRuleCart";
		CFGenKbRuleCartPKey pkey = schema.getFactoryRuleCart().newPKey();
		pkey.setRequiredTenantId( Buff.getRequiredTenantId() );
		pkey.setRequiredId( ((CFGenKbRamTenantTable)schema.getTableTenant()).nextRuleCartIdGen( Authorization,
			Buff.getRequiredTenantId() ) );
		Buff.setRequiredTenantId( pkey.getRequiredTenantId() );
		Buff.setRequiredId( pkey.getRequiredId() );
		CFGenKbRuleCartByTenantIdxKey keyTenantIdx = schema.getFactoryRuleCart().newTenantIdxKey();
		keyTenantIdx.setRequiredTenantId( Buff.getRequiredTenantId() );

		CFGenKbRuleCartByNameIdxKey keyNameIdx = schema.getFactoryRuleCart().newNameIdxKey();
		keyNameIdx.setRequiredTenantId( Buff.getRequiredTenantId() );
		keyNameIdx.setRequiredName( Buff.getRequiredName() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFLibPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		if( dictByNameIdx.containsKey( keyNameIdx ) ) {
			throw new CFLibUniqueIndexViolationException( getClass(),
				S_ProcName,
				"RuleCartName",
				keyNameIdx );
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
						"Container",
						"Tenant",
						"Tenant",
						null );
				}
			}
		}

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		Map< CFGenKbRuleCartPKey, CFGenKbRuleCartBuff > subdictTenantIdx;
		if( dictByTenantIdx.containsKey( keyTenantIdx ) ) {
			subdictTenantIdx = dictByTenantIdx.get( keyTenantIdx );
		}
		else {
			subdictTenantIdx = new HashMap< CFGenKbRuleCartPKey, CFGenKbRuleCartBuff >();
			dictByTenantIdx.put( keyTenantIdx, subdictTenantIdx );
		}
		subdictTenantIdx.put( pkey, Buff );

		dictByNameIdx.put( keyNameIdx, Buff );

	}

	public CFGenKbRuleCartBuff readDerived( CFGenKbAuthorization Authorization,
		CFGenKbRuleCartPKey PKey )
	{
		final String S_ProcName = "CFGenKbRamRuleCart.readDerived";
		CFGenKbRuleCartPKey key = schema.getFactoryRuleCart().newPKey();
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredId( PKey.getRequiredId() );
		CFGenKbRuleCartBuff buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	public CFGenKbRuleCartBuff lockDerived( CFGenKbAuthorization Authorization,
		CFGenKbRuleCartPKey PKey )
	{
		final String S_ProcName = "CFGenKbRamRuleCart.readDerived";
		CFGenKbRuleCartPKey key = schema.getFactoryRuleCart().newPKey();
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredId( PKey.getRequiredId() );
		CFGenKbRuleCartBuff buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	public CFGenKbRuleCartBuff[] readAllDerived( CFGenKbAuthorization Authorization ) {
		final String S_ProcName = "CFGenKbRamRuleCart.readAllDerived";
		CFGenKbRuleCartBuff[] retList = new CFGenKbRuleCartBuff[ dictByPKey.values().size() ];
		Iterator< CFGenKbRuleCartBuff > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	public CFGenKbRuleCartBuff[] readDerivedByTenantIdx( CFGenKbAuthorization Authorization,
		long TenantId )
	{
		final String S_ProcName = "CFGenKbRamRuleCart.readDerivedByTenantIdx";
		CFGenKbRuleCartByTenantIdxKey key = schema.getFactoryRuleCart().newTenantIdxKey();
		key.setRequiredTenantId( TenantId );

		CFGenKbRuleCartBuff[] recArray;
		if( dictByTenantIdx.containsKey( key ) ) {
			Map< CFGenKbRuleCartPKey, CFGenKbRuleCartBuff > subdictTenantIdx
				= dictByTenantIdx.get( key );
			recArray = new CFGenKbRuleCartBuff[ subdictTenantIdx.size() ];
			Iterator< CFGenKbRuleCartBuff > iter = subdictTenantIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< CFGenKbRuleCartPKey, CFGenKbRuleCartBuff > subdictTenantIdx
				= new HashMap< CFGenKbRuleCartPKey, CFGenKbRuleCartBuff >();
			dictByTenantIdx.put( key, subdictTenantIdx );
			recArray = new CFGenKbRuleCartBuff[0];
		}
		return( recArray );
	}

	public CFGenKbRuleCartBuff readDerivedByNameIdx( CFGenKbAuthorization Authorization,
		long TenantId,
		String Name )
	{
		final String S_ProcName = "CFGenKbRamRuleCart.readDerivedByNameIdx";
		CFGenKbRuleCartByNameIdxKey key = schema.getFactoryRuleCart().newNameIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredName( Name );

		CFGenKbRuleCartBuff buff;
		if( dictByNameIdx.containsKey( key ) ) {
			buff = dictByNameIdx.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	public CFGenKbRuleCartBuff readDerivedByIdIdx( CFGenKbAuthorization Authorization,
		long TenantId,
		long Id )
	{
		final String S_ProcName = "CFGenKbRamRuleCart.readDerivedByIdIdx() ";
		CFGenKbRuleCartPKey key = schema.getFactoryRuleCart().newPKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredId( Id );

		CFGenKbRuleCartBuff buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	public CFGenKbRuleCartBuff readBuff( CFGenKbAuthorization Authorization,
		CFGenKbRuleCartPKey PKey )
	{
		final String S_ProcName = "CFGenKbRamRuleCart.readBuff";
		CFGenKbRuleCartBuff buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( ! buff.getClassCode().equals( "a925" ) ) ) {
			buff = null;
		}
		return( buff );
	}

	public CFGenKbRuleCartBuff lockBuff( CFGenKbAuthorization Authorization,
		CFGenKbRuleCartPKey PKey )
	{
		final String S_ProcName = "lockBuff";
		CFGenKbRuleCartBuff buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( ! buff.getClassCode().equals( "a925" ) ) ) {
			buff = null;
		}
		return( buff );
	}

	public CFGenKbRuleCartBuff[] readAllBuff( CFGenKbAuthorization Authorization )
	{
		final String S_ProcName = "CFGenKbRamRuleCart.readAllBuff";
		CFGenKbRuleCartBuff buff;
		ArrayList<CFGenKbRuleCartBuff> filteredList = new ArrayList<CFGenKbRuleCartBuff>();
		CFGenKbRuleCartBuff[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && buff.getClassCode().equals( "a925" ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new CFGenKbRuleCartBuff[0] ) );
	}

	public CFGenKbRuleCartBuff readBuffByIdIdx( CFGenKbAuthorization Authorization,
		long TenantId,
		long Id )
	{
		final String S_ProcName = "CFGenKbRamRuleCart.readBuffByIdIdx() ";
		CFGenKbRuleCartBuff buff = readDerivedByIdIdx( Authorization,
			TenantId,
			Id );
		if( ( buff != null ) && buff.getClassCode().equals( "a925" ) ) {
			return( (CFGenKbRuleCartBuff)buff );
		}
		else {
			return( null );
		}
	}

	public CFGenKbRuleCartBuff[] readBuffByTenantIdx( CFGenKbAuthorization Authorization,
		long TenantId )
	{
		final String S_ProcName = "CFGenKbRamRuleCart.readBuffByTenantIdx() ";
		CFGenKbRuleCartBuff buff;
		ArrayList<CFGenKbRuleCartBuff> filteredList = new ArrayList<CFGenKbRuleCartBuff>();
		CFGenKbRuleCartBuff[] buffList = readDerivedByTenantIdx( Authorization,
			TenantId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && buff.getClassCode().equals( "a925" ) ) {
				filteredList.add( (CFGenKbRuleCartBuff)buff );
			}
		}
		return( filteredList.toArray( new CFGenKbRuleCartBuff[0] ) );
	}

	public CFGenKbRuleCartBuff readBuffByNameIdx( CFGenKbAuthorization Authorization,
		long TenantId,
		String Name )
	{
		final String S_ProcName = "CFGenKbRamRuleCart.readBuffByNameIdx() ";
		CFGenKbRuleCartBuff buff = readDerivedByNameIdx( Authorization,
			TenantId,
			Name );
		if( ( buff != null ) && buff.getClassCode().equals( "a925" ) ) {
			return( (CFGenKbRuleCartBuff)buff );
		}
		else {
			return( null );
		}
	}

	public void updateRuleCart( CFGenKbAuthorization Authorization,
		CFGenKbRuleCartBuff Buff )
	{
		CFGenKbRuleCartPKey pkey = schema.getFactoryRuleCart().newPKey();
		pkey.setRequiredTenantId( Buff.getRequiredTenantId() );
		pkey.setRequiredId( Buff.getRequiredId() );
		CFGenKbRuleCartBuff existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFLibStaleCacheDetectedException( getClass(),
				"updateRuleCart",
				"Existing record not found",
				"RuleCart",
				pkey );
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() ) {
			throw new CFLibCollisionDetectedException( getClass(),
				"updateRuleCart",
				pkey );
		}
		Buff.setRequiredRevision( Buff.getRequiredRevision() + 1 );
		CFGenKbRuleCartByTenantIdxKey existingKeyTenantIdx = schema.getFactoryRuleCart().newTenantIdxKey();
		existingKeyTenantIdx.setRequiredTenantId( existing.getRequiredTenantId() );

		CFGenKbRuleCartByTenantIdxKey newKeyTenantIdx = schema.getFactoryRuleCart().newTenantIdxKey();
		newKeyTenantIdx.setRequiredTenantId( Buff.getRequiredTenantId() );

		CFGenKbRuleCartByNameIdxKey existingKeyNameIdx = schema.getFactoryRuleCart().newNameIdxKey();
		existingKeyNameIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		existingKeyNameIdx.setRequiredName( existing.getRequiredName() );

		CFGenKbRuleCartByNameIdxKey newKeyNameIdx = schema.getFactoryRuleCart().newNameIdxKey();
		newKeyNameIdx.setRequiredTenantId( Buff.getRequiredTenantId() );
		newKeyNameIdx.setRequiredName( Buff.getRequiredName() );

		// Check unique indexes

		if( ! existingKeyNameIdx.equals( newKeyNameIdx ) ) {
			if( dictByNameIdx.containsKey( newKeyNameIdx ) ) {
				throw new CFLibUniqueIndexViolationException( getClass(),
					"updateRuleCart",
					"RuleCartName",
					newKeyNameIdx );
			}
		}

		// Validate foreign keys

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableTenant().readDerivedByIdIdx( Authorization,
						Buff.getRequiredTenantId() ) )
				{
					throw new CFLibUnresolvedRelationException( getClass(),
						"updateRuleCart",
						"Container",
						"Tenant",
						"Tenant",
						null );
				}
			}
		}

		// Update is valid

		Map< CFGenKbRuleCartPKey, CFGenKbRuleCartBuff > subdict;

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
			subdict = new HashMap< CFGenKbRuleCartPKey, CFGenKbRuleCartBuff >();
			dictByTenantIdx.put( newKeyTenantIdx, subdict );
		}
		subdict.put( pkey, Buff );

		dictByNameIdx.remove( existingKeyNameIdx );
		dictByNameIdx.put( newKeyNameIdx, Buff );

	}

	public void deleteRuleCart( CFGenKbAuthorization Authorization,
		CFGenKbRuleCartBuff Buff )
	{
		final String S_ProcName = "CFGenKbRamRuleCartTable.deleteRuleCart() ";
		String classCode;
		CFGenKbRuleCartPKey pkey = schema.getFactoryRuleCart().newPKey();
		pkey.setRequiredTenantId( Buff.getRequiredTenantId() );
		pkey.setRequiredId( Buff.getRequiredId() );
		CFGenKbRuleCartBuff existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFLibCollisionDetectedException( getClass(),
				"deleteRuleCart",
				pkey );
		}
					schema.getTableGenItem().deleteGenItemByCartIdx( Authorization,
						existing.getRequiredTenantId(),
						existing.getRequiredId() );
		CFGenKbRuleCartByTenantIdxKey keyTenantIdx = schema.getFactoryRuleCart().newTenantIdxKey();
		keyTenantIdx.setRequiredTenantId( existing.getRequiredTenantId() );

		CFGenKbRuleCartByNameIdxKey keyNameIdx = schema.getFactoryRuleCart().newNameIdxKey();
		keyNameIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		keyNameIdx.setRequiredName( existing.getRequiredName() );

		// Validate reverse foreign keys

		// Delete is valid
		Map< CFGenKbRuleCartPKey, CFGenKbRuleCartBuff > subdict;

		dictByPKey.remove( pkey );

		subdict = dictByTenantIdx.get( keyTenantIdx );
		subdict.remove( pkey );

		dictByNameIdx.remove( keyNameIdx );

	}
	public void deleteRuleCartByIdIdx( CFGenKbAuthorization Authorization,
		long argTenantId,
		long argId )
	{
		CFGenKbRuleCartPKey key = schema.getFactoryRuleCart().newPKey();
		key.setRequiredTenantId( argTenantId );
		key.setRequiredId( argId );
		deleteRuleCartByIdIdx( Authorization, key );
	}

	public void deleteRuleCartByIdIdx( CFGenKbAuthorization Authorization,
		CFGenKbRuleCartPKey argKey )
	{
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		CFGenKbRuleCartBuff cur;
		LinkedList<CFGenKbRuleCartBuff> matchSet = new LinkedList<CFGenKbRuleCartBuff>();
		Iterator<CFGenKbRuleCartBuff> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<CFGenKbRuleCartBuff> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = schema.getTableRuleCart().readDerivedByIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredId() );
			deleteRuleCart( Authorization, cur );
		}
	}

	public void deleteRuleCartByTenantIdx( CFGenKbAuthorization Authorization,
		long argTenantId )
	{
		CFGenKbRuleCartByTenantIdxKey key = schema.getFactoryRuleCart().newTenantIdxKey();
		key.setRequiredTenantId( argTenantId );
		deleteRuleCartByTenantIdx( Authorization, key );
	}

	public void deleteRuleCartByTenantIdx( CFGenKbAuthorization Authorization,
		CFGenKbRuleCartByTenantIdxKey argKey )
	{
		CFGenKbRuleCartBuff cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<CFGenKbRuleCartBuff> matchSet = new LinkedList<CFGenKbRuleCartBuff>();
		Iterator<CFGenKbRuleCartBuff> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<CFGenKbRuleCartBuff> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = schema.getTableRuleCart().readDerivedByIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredId() );
			deleteRuleCart( Authorization, cur );
		}
	}

	public void deleteRuleCartByNameIdx( CFGenKbAuthorization Authorization,
		long argTenantId,
		String argName )
	{
		CFGenKbRuleCartByNameIdxKey key = schema.getFactoryRuleCart().newNameIdxKey();
		key.setRequiredTenantId( argTenantId );
		key.setRequiredName( argName );
		deleteRuleCartByNameIdx( Authorization, key );
	}

	public void deleteRuleCartByNameIdx( CFGenKbAuthorization Authorization,
		CFGenKbRuleCartByNameIdxKey argKey )
	{
		CFGenKbRuleCartBuff cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<CFGenKbRuleCartBuff> matchSet = new LinkedList<CFGenKbRuleCartBuff>();
		Iterator<CFGenKbRuleCartBuff> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<CFGenKbRuleCartBuff> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = schema.getTableRuleCart().readDerivedByIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredId() );
			deleteRuleCart( Authorization, cur );
		}
	}

	public void releasePreparedStatements() {
	}
}fcgenkbram;
