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

package server.markhome.giai.v1_1.ycf.fcgenkbram;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.util.*;
import org.apache.commons.codec.binary.Base64;
import org.msscf.msscf.v2_13.cflib.CFLib.*;
import org.msscf.msscf.v2_13.cflib.CFLib.xml.*;
import org.msscf.msscf.v2_13.cfcore.CFGenKb.*;
import org.msscf.msscf.v2_13.cfcore.CFGenKbObj.*;
import org.msscf.msscf.v2_13.cfcore.CFGenKbObj.*;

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
}fcgenkbram;
