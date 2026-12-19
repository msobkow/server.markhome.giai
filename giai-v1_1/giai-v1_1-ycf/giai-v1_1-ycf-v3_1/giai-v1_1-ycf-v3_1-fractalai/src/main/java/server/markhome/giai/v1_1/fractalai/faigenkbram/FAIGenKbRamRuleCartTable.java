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
