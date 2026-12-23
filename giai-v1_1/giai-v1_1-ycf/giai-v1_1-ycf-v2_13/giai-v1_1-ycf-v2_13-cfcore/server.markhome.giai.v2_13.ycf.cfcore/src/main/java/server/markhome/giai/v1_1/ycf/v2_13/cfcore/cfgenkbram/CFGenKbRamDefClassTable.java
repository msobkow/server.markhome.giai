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
 *	CFGenKbRamDefClassTable in-memory RAM DbIO implementation
 *	for DefClass.
 */
public class CFGenKbRamDefClassTable
	implements ICFGenKbDefClassTable
{
	private ICFGenKbSchema schema;
	private Map< CFGenKbDefClassPKey,
				CFGenKbDefClassBuff > dictByPKey
		= new HashMap< CFGenKbDefClassPKey,
				CFGenKbDefClassBuff >();
	private Map< CFGenKbDefClassByNameIdxKey,
			CFGenKbDefClassBuff > dictByNameIdx
		= new HashMap< CFGenKbDefClassByNameIdxKey,
			CFGenKbDefClassBuff >();
	private Map< CFGenKbDefClassByBaseIdxKey,
				Map< CFGenKbDefClassPKey,
					CFGenKbDefClassBuff >> dictByBaseIdx
		= new HashMap< CFGenKbDefClassByBaseIdxKey,
				Map< CFGenKbDefClassPKey,
					CFGenKbDefClassBuff >>();

	public CFGenKbRamDefClassTable( ICFGenKbSchema argSchema ) {
		schema = argSchema;
	}

	public void createDefClass( CFGenKbAuthorization Authorization,
		CFGenKbDefClassBuff Buff )
	{
		final String S_ProcName = "createDefClass";
		CFGenKbDefClassPKey pkey = schema.getFactoryDefClass().newPKey();
		pkey.setRequiredId( schema.nextDefClassIdGen() );
		Buff.setRequiredId( pkey.getRequiredId() );
		CFGenKbDefClassByNameIdxKey keyNameIdx = schema.getFactoryDefClass().newNameIdxKey();
		keyNameIdx.setRequiredName( Buff.getRequiredName() );

		CFGenKbDefClassByBaseIdxKey keyBaseIdx = schema.getFactoryDefClass().newBaseIdxKey();
		keyBaseIdx.setOptionalBaseId( Buff.getOptionalBaseId() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFLibPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		if( dictByNameIdx.containsKey( keyNameIdx ) ) {
			throw new CFLibUniqueIndexViolationException( getClass(),
				S_ProcName,
				"DefClassName",
				keyNameIdx );
		}

		// Validate foreign keys

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		dictByNameIdx.put( keyNameIdx, Buff );

		Map< CFGenKbDefClassPKey, CFGenKbDefClassBuff > subdictBaseIdx;
		if( dictByBaseIdx.containsKey( keyBaseIdx ) ) {
			subdictBaseIdx = dictByBaseIdx.get( keyBaseIdx );
		}
		else {
			subdictBaseIdx = new HashMap< CFGenKbDefClassPKey, CFGenKbDefClassBuff >();
			dictByBaseIdx.put( keyBaseIdx, subdictBaseIdx );
		}
		subdictBaseIdx.put( pkey, Buff );

	}

	public CFGenKbDefClassBuff readDerived( CFGenKbAuthorization Authorization,
		CFGenKbDefClassPKey PKey )
	{
		final String S_ProcName = "CFGenKbRamDefClass.readDerived";
		CFGenKbDefClassPKey key = schema.getFactoryDefClass().newPKey();
		key.setRequiredId( PKey.getRequiredId() );
		CFGenKbDefClassBuff buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	public CFGenKbDefClassBuff lockDerived( CFGenKbAuthorization Authorization,
		CFGenKbDefClassPKey PKey )
	{
		final String S_ProcName = "CFGenKbRamDefClass.readDerived";
		CFGenKbDefClassPKey key = schema.getFactoryDefClass().newPKey();
		key.setRequiredId( PKey.getRequiredId() );
		CFGenKbDefClassBuff buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	public CFGenKbDefClassBuff[] readAllDerived( CFGenKbAuthorization Authorization ) {
		final String S_ProcName = "CFGenKbRamDefClass.readAllDerived";
		CFGenKbDefClassBuff[] retList = new CFGenKbDefClassBuff[ dictByPKey.values().size() ];
		Iterator< CFGenKbDefClassBuff > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	public CFGenKbDefClassBuff readDerivedByNameIdx( CFGenKbAuthorization Authorization,
		String Name )
	{
		final String S_ProcName = "CFGenKbRamDefClass.readDerivedByNameIdx";
		CFGenKbDefClassByNameIdxKey key = schema.getFactoryDefClass().newNameIdxKey();
		key.setRequiredName( Name );

		CFGenKbDefClassBuff buff;
		if( dictByNameIdx.containsKey( key ) ) {
			buff = dictByNameIdx.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	public CFGenKbDefClassBuff[] readDerivedByBaseIdx( CFGenKbAuthorization Authorization,
		Short BaseId )
	{
		final String S_ProcName = "CFGenKbRamDefClass.readDerivedByBaseIdx";
		CFGenKbDefClassByBaseIdxKey key = schema.getFactoryDefClass().newBaseIdxKey();
		key.setOptionalBaseId( BaseId );

		CFGenKbDefClassBuff[] recArray;
		if( dictByBaseIdx.containsKey( key ) ) {
			Map< CFGenKbDefClassPKey, CFGenKbDefClassBuff > subdictBaseIdx
				= dictByBaseIdx.get( key );
			recArray = new CFGenKbDefClassBuff[ subdictBaseIdx.size() ];
			Iterator< CFGenKbDefClassBuff > iter = subdictBaseIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< CFGenKbDefClassPKey, CFGenKbDefClassBuff > subdictBaseIdx
				= new HashMap< CFGenKbDefClassPKey, CFGenKbDefClassBuff >();
			dictByBaseIdx.put( key, subdictBaseIdx );
			recArray = new CFGenKbDefClassBuff[0];
		}
		return( recArray );
	}

	public CFGenKbDefClassBuff readDerivedByIdIdx( CFGenKbAuthorization Authorization,
		short Id )
	{
		final String S_ProcName = "CFGenKbRamDefClass.readDerivedByIdIdx() ";
		CFGenKbDefClassPKey key = schema.getFactoryDefClass().newPKey();
		key.setRequiredId( Id );

		CFGenKbDefClassBuff buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	public CFGenKbDefClassBuff readBuff( CFGenKbAuthorization Authorization,
		CFGenKbDefClassPKey PKey )
	{
		final String S_ProcName = "CFGenKbRamDefClass.readBuff";
		CFGenKbDefClassBuff buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( ! buff.getClassCode().equals( "a914" ) ) ) {
			buff = null;
		}
		return( buff );
	}

	public CFGenKbDefClassBuff lockBuff( CFGenKbAuthorization Authorization,
		CFGenKbDefClassPKey PKey )
	{
		final String S_ProcName = "lockBuff";
		CFGenKbDefClassBuff buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( ! buff.getClassCode().equals( "a914" ) ) ) {
			buff = null;
		}
		return( buff );
	}

	public CFGenKbDefClassBuff[] readAllBuff( CFGenKbAuthorization Authorization )
	{
		final String S_ProcName = "CFGenKbRamDefClass.readAllBuff";
		CFGenKbDefClassBuff buff;
		ArrayList<CFGenKbDefClassBuff> filteredList = new ArrayList<CFGenKbDefClassBuff>();
		CFGenKbDefClassBuff[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && buff.getClassCode().equals( "a914" ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new CFGenKbDefClassBuff[0] ) );
	}

	public CFGenKbDefClassBuff readBuffByIdIdx( CFGenKbAuthorization Authorization,
		short Id )
	{
		final String S_ProcName = "CFGenKbRamDefClass.readBuffByIdIdx() ";
		CFGenKbDefClassBuff buff = readDerivedByIdIdx( Authorization,
			Id );
		if( ( buff != null ) && buff.getClassCode().equals( "a914" ) ) {
			return( (CFGenKbDefClassBuff)buff );
		}
		else {
			return( null );
		}
	}

	public CFGenKbDefClassBuff readBuffByNameIdx( CFGenKbAuthorization Authorization,
		String Name )
	{
		final String S_ProcName = "CFGenKbRamDefClass.readBuffByNameIdx() ";
		CFGenKbDefClassBuff buff = readDerivedByNameIdx( Authorization,
			Name );
		if( ( buff != null ) && buff.getClassCode().equals( "a914" ) ) {
			return( (CFGenKbDefClassBuff)buff );
		}
		else {
			return( null );
		}
	}

	public CFGenKbDefClassBuff[] readBuffByBaseIdx( CFGenKbAuthorization Authorization,
		Short BaseId )
	{
		final String S_ProcName = "CFGenKbRamDefClass.readBuffByBaseIdx() ";
		CFGenKbDefClassBuff buff;
		ArrayList<CFGenKbDefClassBuff> filteredList = new ArrayList<CFGenKbDefClassBuff>();
		CFGenKbDefClassBuff[] buffList = readDerivedByBaseIdx( Authorization,
			BaseId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && buff.getClassCode().equals( "a914" ) ) {
				filteredList.add( (CFGenKbDefClassBuff)buff );
			}
		}
		return( filteredList.toArray( new CFGenKbDefClassBuff[0] ) );
	}

	public void updateDefClass( CFGenKbAuthorization Authorization,
		CFGenKbDefClassBuff Buff )
	{
		CFGenKbDefClassPKey pkey = schema.getFactoryDefClass().newPKey();
		pkey.setRequiredId( Buff.getRequiredId() );
		CFGenKbDefClassBuff existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFLibStaleCacheDetectedException( getClass(),
				"updateDefClass",
				"Existing record not found",
				"DefClass",
				pkey );
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() ) {
			throw new CFLibCollisionDetectedException( getClass(),
				"updateDefClass",
				pkey );
		}
		Buff.setRequiredRevision( Buff.getRequiredRevision() + 1 );
		CFGenKbDefClassByNameIdxKey existingKeyNameIdx = schema.getFactoryDefClass().newNameIdxKey();
		existingKeyNameIdx.setRequiredName( existing.getRequiredName() );

		CFGenKbDefClassByNameIdxKey newKeyNameIdx = schema.getFactoryDefClass().newNameIdxKey();
		newKeyNameIdx.setRequiredName( Buff.getRequiredName() );

		CFGenKbDefClassByBaseIdxKey existingKeyBaseIdx = schema.getFactoryDefClass().newBaseIdxKey();
		existingKeyBaseIdx.setOptionalBaseId( existing.getOptionalBaseId() );

		CFGenKbDefClassByBaseIdxKey newKeyBaseIdx = schema.getFactoryDefClass().newBaseIdxKey();
		newKeyBaseIdx.setOptionalBaseId( Buff.getOptionalBaseId() );

		// Check unique indexes

		if( ! existingKeyNameIdx.equals( newKeyNameIdx ) ) {
			if( dictByNameIdx.containsKey( newKeyNameIdx ) ) {
				throw new CFLibUniqueIndexViolationException( getClass(),
					"updateDefClass",
					"DefClassName",
					newKeyNameIdx );
			}
		}

		// Validate foreign keys

		// Update is valid

		Map< CFGenKbDefClassPKey, CFGenKbDefClassBuff > subdict;

		dictByPKey.remove( pkey );
		dictByPKey.put( pkey, Buff );

		dictByNameIdx.remove( existingKeyNameIdx );
		dictByNameIdx.put( newKeyNameIdx, Buff );

		subdict = dictByBaseIdx.get( existingKeyBaseIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByBaseIdx.containsKey( newKeyBaseIdx ) ) {
			subdict = dictByBaseIdx.get( newKeyBaseIdx );
		}
		else {
			subdict = new HashMap< CFGenKbDefClassPKey, CFGenKbDefClassBuff >();
			dictByBaseIdx.put( newKeyBaseIdx, subdict );
		}
		subdict.put( pkey, Buff );

	}

	public void deleteDefClass( CFGenKbAuthorization Authorization,
		CFGenKbDefClassBuff Buff )
	{
		final String S_ProcName = "CFGenKbRamDefClassTable.deleteDefClass() ";
		String classCode;
		CFGenKbDefClassPKey pkey = schema.getFactoryDefClass().newPKey();
		pkey.setRequiredId( Buff.getRequiredId() );
		CFGenKbDefClassBuff existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFLibCollisionDetectedException( getClass(),
				"deleteDefClass",
				pkey );
		}
		CFGenKbDefClassByNameIdxKey keyNameIdx = schema.getFactoryDefClass().newNameIdxKey();
		keyNameIdx.setRequiredName( existing.getRequiredName() );

		CFGenKbDefClassByBaseIdxKey keyBaseIdx = schema.getFactoryDefClass().newBaseIdxKey();
		keyBaseIdx.setOptionalBaseId( existing.getOptionalBaseId() );

		// Validate reverse foreign keys

		if( schema.getTableGenItem().readDerivedByGenDefIdx( Authorization,
					existing.getRequiredId() ).length > 0 )
		{
			throw new CFLibDependentsDetectedException( getClass(),
				"deleteDefClass",
				"Lookup",
				"GenDef",
				"GenItem",
				pkey );
		}

		// Delete is valid
		Map< CFGenKbDefClassPKey, CFGenKbDefClassBuff > subdict;

		dictByPKey.remove( pkey );

		dictByNameIdx.remove( keyNameIdx );

		subdict = dictByBaseIdx.get( keyBaseIdx );
		subdict.remove( pkey );

	}
	public void deleteDefClassByIdIdx( CFGenKbAuthorization Authorization,
		short argId )
	{
		CFGenKbDefClassPKey key = schema.getFactoryDefClass().newPKey();
		key.setRequiredId( argId );
		deleteDefClassByIdIdx( Authorization, key );
	}

	public void deleteDefClassByIdIdx( CFGenKbAuthorization Authorization,
		CFGenKbDefClassPKey argKey )
	{
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		CFGenKbDefClassBuff cur;
		LinkedList<CFGenKbDefClassBuff> matchSet = new LinkedList<CFGenKbDefClassBuff>();
		Iterator<CFGenKbDefClassBuff> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<CFGenKbDefClassBuff> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = schema.getTableDefClass().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() );
			deleteDefClass( Authorization, cur );
		}
	}

	public void deleteDefClassByNameIdx( CFGenKbAuthorization Authorization,
		String argName )
	{
		CFGenKbDefClassByNameIdxKey key = schema.getFactoryDefClass().newNameIdxKey();
		key.setRequiredName( argName );
		deleteDefClassByNameIdx( Authorization, key );
	}

	public void deleteDefClassByNameIdx( CFGenKbAuthorization Authorization,
		CFGenKbDefClassByNameIdxKey argKey )
	{
		CFGenKbDefClassBuff cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<CFGenKbDefClassBuff> matchSet = new LinkedList<CFGenKbDefClassBuff>();
		Iterator<CFGenKbDefClassBuff> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<CFGenKbDefClassBuff> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = schema.getTableDefClass().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() );
			deleteDefClass( Authorization, cur );
		}
	}

	public void deleteDefClassByBaseIdx( CFGenKbAuthorization Authorization,
		Short argBaseId )
	{
		CFGenKbDefClassByBaseIdxKey key = schema.getFactoryDefClass().newBaseIdxKey();
		key.setOptionalBaseId( argBaseId );
		deleteDefClassByBaseIdx( Authorization, key );
	}

	public void deleteDefClassByBaseIdx( CFGenKbAuthorization Authorization,
		CFGenKbDefClassByBaseIdxKey argKey )
	{
		CFGenKbDefClassBuff cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalBaseId() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<CFGenKbDefClassBuff> matchSet = new LinkedList<CFGenKbDefClassBuff>();
		Iterator<CFGenKbDefClassBuff> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<CFGenKbDefClassBuff> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = schema.getTableDefClass().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() );
			deleteDefClass( Authorization, cur );
		}
	}

	public void releasePreparedStatements() {
	}
}
