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
 *	CFGenKbRamToolTable in-memory RAM DbIO implementation
 *	for Tool.
 */
public class CFGenKbRamToolTable
	implements ICFGenKbToolTable
{
	private ICFGenKbSchema schema;
	private Map< CFGenKbToolPKey,
				CFGenKbToolBuff > dictByPKey
		= new HashMap< CFGenKbToolPKey,
				CFGenKbToolBuff >();
	private Map< CFGenKbToolByNameIdxKey,
			CFGenKbToolBuff > dictByNameIdx
		= new HashMap< CFGenKbToolByNameIdxKey,
			CFGenKbToolBuff >();
	private Map< CFGenKbToolByReplacesIdxKey,
				Map< CFGenKbToolPKey,
					CFGenKbToolBuff >> dictByReplacesIdx
		= new HashMap< CFGenKbToolByReplacesIdxKey,
				Map< CFGenKbToolPKey,
					CFGenKbToolBuff >>();

	public CFGenKbRamToolTable( ICFGenKbSchema argSchema ) {
		schema = argSchema;
	}

	public void createTool( CFGenKbAuthorization Authorization,
		CFGenKbToolBuff Buff )
	{
		final String S_ProcName = "createTool";
		CFGenKbToolPKey pkey = schema.getFactoryTool().newPKey();
		pkey.setRequiredId( schema.nextToolIdGen() );
		Buff.setRequiredId( pkey.getRequiredId() );
		CFGenKbToolByNameIdxKey keyNameIdx = schema.getFactoryTool().newNameIdxKey();
		keyNameIdx.setRequiredName( Buff.getRequiredName() );

		CFGenKbToolByReplacesIdxKey keyReplacesIdx = schema.getFactoryTool().newReplacesIdxKey();
		keyReplacesIdx.setOptionalReplacesId( Buff.getOptionalReplacesId() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFLibPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		if( dictByNameIdx.containsKey( keyNameIdx ) ) {
			throw new CFLibUniqueIndexViolationException( getClass(),
				S_ProcName,
				"ToolName",
				keyNameIdx );
		}

		// Validate foreign keys

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		dictByNameIdx.put( keyNameIdx, Buff );

		Map< CFGenKbToolPKey, CFGenKbToolBuff > subdictReplacesIdx;
		if( dictByReplacesIdx.containsKey( keyReplacesIdx ) ) {
			subdictReplacesIdx = dictByReplacesIdx.get( keyReplacesIdx );
		}
		else {
			subdictReplacesIdx = new HashMap< CFGenKbToolPKey, CFGenKbToolBuff >();
			dictByReplacesIdx.put( keyReplacesIdx, subdictReplacesIdx );
		}
		subdictReplacesIdx.put( pkey, Buff );

	}

	public CFGenKbToolBuff readDerived( CFGenKbAuthorization Authorization,
		CFGenKbToolPKey PKey )
	{
		final String S_ProcName = "CFGenKbRamTool.readDerived";
		CFGenKbToolPKey key = schema.getFactoryTool().newPKey();
		key.setRequiredId( PKey.getRequiredId() );
		CFGenKbToolBuff buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	public CFGenKbToolBuff lockDerived( CFGenKbAuthorization Authorization,
		CFGenKbToolPKey PKey )
	{
		final String S_ProcName = "CFGenKbRamTool.readDerived";
		CFGenKbToolPKey key = schema.getFactoryTool().newPKey();
		key.setRequiredId( PKey.getRequiredId() );
		CFGenKbToolBuff buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	public CFGenKbToolBuff[] readAllDerived( CFGenKbAuthorization Authorization ) {
		final String S_ProcName = "CFGenKbRamTool.readAllDerived";
		CFGenKbToolBuff[] retList = new CFGenKbToolBuff[ dictByPKey.values().size() ];
		Iterator< CFGenKbToolBuff > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	public CFGenKbToolBuff readDerivedByNameIdx( CFGenKbAuthorization Authorization,
		String Name )
	{
		final String S_ProcName = "CFGenKbRamTool.readDerivedByNameIdx";
		CFGenKbToolByNameIdxKey key = schema.getFactoryTool().newNameIdxKey();
		key.setRequiredName( Name );

		CFGenKbToolBuff buff;
		if( dictByNameIdx.containsKey( key ) ) {
			buff = dictByNameIdx.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	public CFGenKbToolBuff[] readDerivedByReplacesIdx( CFGenKbAuthorization Authorization,
		Short ReplacesId )
	{
		final String S_ProcName = "CFGenKbRamTool.readDerivedByReplacesIdx";
		CFGenKbToolByReplacesIdxKey key = schema.getFactoryTool().newReplacesIdxKey();
		key.setOptionalReplacesId( ReplacesId );

		CFGenKbToolBuff[] recArray;
		if( dictByReplacesIdx.containsKey( key ) ) {
			Map< CFGenKbToolPKey, CFGenKbToolBuff > subdictReplacesIdx
				= dictByReplacesIdx.get( key );
			recArray = new CFGenKbToolBuff[ subdictReplacesIdx.size() ];
			Iterator< CFGenKbToolBuff > iter = subdictReplacesIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< CFGenKbToolPKey, CFGenKbToolBuff > subdictReplacesIdx
				= new HashMap< CFGenKbToolPKey, CFGenKbToolBuff >();
			dictByReplacesIdx.put( key, subdictReplacesIdx );
			recArray = new CFGenKbToolBuff[0];
		}
		return( recArray );
	}

	public CFGenKbToolBuff readDerivedByIdIdx( CFGenKbAuthorization Authorization,
		short Id )
	{
		final String S_ProcName = "CFGenKbRamTool.readDerivedByIdIdx() ";
		CFGenKbToolPKey key = schema.getFactoryTool().newPKey();
		key.setRequiredId( Id );

		CFGenKbToolBuff buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	public CFGenKbToolBuff readBuff( CFGenKbAuthorization Authorization,
		CFGenKbToolPKey PKey )
	{
		final String S_ProcName = "CFGenKbRamTool.readBuff";
		CFGenKbToolBuff buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( ! buff.getClassCode().equals( "a927" ) ) ) {
			buff = null;
		}
		return( buff );
	}

	public CFGenKbToolBuff lockBuff( CFGenKbAuthorization Authorization,
		CFGenKbToolPKey PKey )
	{
		final String S_ProcName = "lockBuff";
		CFGenKbToolBuff buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( ! buff.getClassCode().equals( "a927" ) ) ) {
			buff = null;
		}
		return( buff );
	}

	public CFGenKbToolBuff[] readAllBuff( CFGenKbAuthorization Authorization )
	{
		final String S_ProcName = "CFGenKbRamTool.readAllBuff";
		CFGenKbToolBuff buff;
		ArrayList<CFGenKbToolBuff> filteredList = new ArrayList<CFGenKbToolBuff>();
		CFGenKbToolBuff[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && buff.getClassCode().equals( "a927" ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new CFGenKbToolBuff[0] ) );
	}

	public CFGenKbToolBuff readBuffByIdIdx( CFGenKbAuthorization Authorization,
		short Id )
	{
		final String S_ProcName = "CFGenKbRamTool.readBuffByIdIdx() ";
		CFGenKbToolBuff buff = readDerivedByIdIdx( Authorization,
			Id );
		if( ( buff != null ) && buff.getClassCode().equals( "a927" ) ) {
			return( (CFGenKbToolBuff)buff );
		}
		else {
			return( null );
		}
	}

	public CFGenKbToolBuff readBuffByNameIdx( CFGenKbAuthorization Authorization,
		String Name )
	{
		final String S_ProcName = "CFGenKbRamTool.readBuffByNameIdx() ";
		CFGenKbToolBuff buff = readDerivedByNameIdx( Authorization,
			Name );
		if( ( buff != null ) && buff.getClassCode().equals( "a927" ) ) {
			return( (CFGenKbToolBuff)buff );
		}
		else {
			return( null );
		}
	}

	public CFGenKbToolBuff[] readBuffByReplacesIdx( CFGenKbAuthorization Authorization,
		Short ReplacesId )
	{
		final String S_ProcName = "CFGenKbRamTool.readBuffByReplacesIdx() ";
		CFGenKbToolBuff buff;
		ArrayList<CFGenKbToolBuff> filteredList = new ArrayList<CFGenKbToolBuff>();
		CFGenKbToolBuff[] buffList = readDerivedByReplacesIdx( Authorization,
			ReplacesId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && buff.getClassCode().equals( "a927" ) ) {
				filteredList.add( (CFGenKbToolBuff)buff );
			}
		}
		return( filteredList.toArray( new CFGenKbToolBuff[0] ) );
	}

	public void updateTool( CFGenKbAuthorization Authorization,
		CFGenKbToolBuff Buff )
	{
		CFGenKbToolPKey pkey = schema.getFactoryTool().newPKey();
		pkey.setRequiredId( Buff.getRequiredId() );
		CFGenKbToolBuff existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFLibStaleCacheDetectedException( getClass(),
				"updateTool",
				"Existing record not found",
				"Tool",
				pkey );
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() ) {
			throw new CFLibCollisionDetectedException( getClass(),
				"updateTool",
				pkey );
		}
		Buff.setRequiredRevision( Buff.getRequiredRevision() + 1 );
		CFGenKbToolByNameIdxKey existingKeyNameIdx = schema.getFactoryTool().newNameIdxKey();
		existingKeyNameIdx.setRequiredName( existing.getRequiredName() );

		CFGenKbToolByNameIdxKey newKeyNameIdx = schema.getFactoryTool().newNameIdxKey();
		newKeyNameIdx.setRequiredName( Buff.getRequiredName() );

		CFGenKbToolByReplacesIdxKey existingKeyReplacesIdx = schema.getFactoryTool().newReplacesIdxKey();
		existingKeyReplacesIdx.setOptionalReplacesId( existing.getOptionalReplacesId() );

		CFGenKbToolByReplacesIdxKey newKeyReplacesIdx = schema.getFactoryTool().newReplacesIdxKey();
		newKeyReplacesIdx.setOptionalReplacesId( Buff.getOptionalReplacesId() );

		// Check unique indexes

		if( ! existingKeyNameIdx.equals( newKeyNameIdx ) ) {
			if( dictByNameIdx.containsKey( newKeyNameIdx ) ) {
				throw new CFLibUniqueIndexViolationException( getClass(),
					"updateTool",
					"ToolName",
					newKeyNameIdx );
			}
		}

		// Validate foreign keys

		// Update is valid

		Map< CFGenKbToolPKey, CFGenKbToolBuff > subdict;

		dictByPKey.remove( pkey );
		dictByPKey.put( pkey, Buff );

		dictByNameIdx.remove( existingKeyNameIdx );
		dictByNameIdx.put( newKeyNameIdx, Buff );

		subdict = dictByReplacesIdx.get( existingKeyReplacesIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByReplacesIdx.containsKey( newKeyReplacesIdx ) ) {
			subdict = dictByReplacesIdx.get( newKeyReplacesIdx );
		}
		else {
			subdict = new HashMap< CFGenKbToolPKey, CFGenKbToolBuff >();
			dictByReplacesIdx.put( newKeyReplacesIdx, subdict );
		}
		subdict.put( pkey, Buff );

	}

	public void deleteTool( CFGenKbAuthorization Authorization,
		CFGenKbToolBuff Buff )
	{
		final String S_ProcName = "CFGenKbRamToolTable.deleteTool() ";
		String classCode;
		CFGenKbToolPKey pkey = schema.getFactoryTool().newPKey();
		pkey.setRequiredId( Buff.getRequiredId() );
		CFGenKbToolBuff existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFLibCollisionDetectedException( getClass(),
				"deleteTool",
				pkey );
		}
		CFGenKbToolByNameIdxKey keyNameIdx = schema.getFactoryTool().newNameIdxKey();
		keyNameIdx.setRequiredName( existing.getRequiredName() );

		CFGenKbToolByReplacesIdxKey keyReplacesIdx = schema.getFactoryTool().newReplacesIdxKey();
		keyReplacesIdx.setOptionalReplacesId( existing.getOptionalReplacesId() );

		// Validate reverse foreign keys

		if( schema.getTableToolSet().readDerivedByTool0Idx( Authorization,
					existing.getRequiredId() ).length > 0 )
		{
			throw new CFLibDependentsDetectedException( getClass(),
				"deleteTool",
				"Lookup",
				"Tool0",
				"ToolSet",
				pkey );
		}

		// Delete is valid
		Map< CFGenKbToolPKey, CFGenKbToolBuff > subdict;

		dictByPKey.remove( pkey );

		dictByNameIdx.remove( keyNameIdx );

		subdict = dictByReplacesIdx.get( keyReplacesIdx );
		subdict.remove( pkey );

	}
	public void deleteToolByIdIdx( CFGenKbAuthorization Authorization,
		short argId )
	{
		CFGenKbToolPKey key = schema.getFactoryTool().newPKey();
		key.setRequiredId( argId );
		deleteToolByIdIdx( Authorization, key );
	}

	public void deleteToolByIdIdx( CFGenKbAuthorization Authorization,
		CFGenKbToolPKey argKey )
	{
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		CFGenKbToolBuff cur;
		LinkedList<CFGenKbToolBuff> matchSet = new LinkedList<CFGenKbToolBuff>();
		Iterator<CFGenKbToolBuff> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<CFGenKbToolBuff> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = schema.getTableTool().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() );
			deleteTool( Authorization, cur );
		}
	}

	public void deleteToolByNameIdx( CFGenKbAuthorization Authorization,
		String argName )
	{
		CFGenKbToolByNameIdxKey key = schema.getFactoryTool().newNameIdxKey();
		key.setRequiredName( argName );
		deleteToolByNameIdx( Authorization, key );
	}

	public void deleteToolByNameIdx( CFGenKbAuthorization Authorization,
		CFGenKbToolByNameIdxKey argKey )
	{
		CFGenKbToolBuff cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<CFGenKbToolBuff> matchSet = new LinkedList<CFGenKbToolBuff>();
		Iterator<CFGenKbToolBuff> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<CFGenKbToolBuff> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = schema.getTableTool().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() );
			deleteTool( Authorization, cur );
		}
	}

	public void deleteToolByReplacesIdx( CFGenKbAuthorization Authorization,
		Short argReplacesId )
	{
		CFGenKbToolByReplacesIdxKey key = schema.getFactoryTool().newReplacesIdxKey();
		key.setOptionalReplacesId( argReplacesId );
		deleteToolByReplacesIdx( Authorization, key );
	}

	public void deleteToolByReplacesIdx( CFGenKbAuthorization Authorization,
		CFGenKbToolByReplacesIdxKey argKey )
	{
		CFGenKbToolBuff cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalReplacesId() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<CFGenKbToolBuff> matchSet = new LinkedList<CFGenKbToolBuff>();
		Iterator<CFGenKbToolBuff> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<CFGenKbToolBuff> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = schema.getTableTool().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() );
			deleteTool( Authorization, cur );
		}
	}

	public void releasePreparedStatements() {
	}
}fcgenkbram;
