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
 *	CFGenKbRamGelCacheTable in-memory RAM DbIO implementation
 *	for GelCache.
 */
public class CFGenKbRamGelCacheTable
	implements ICFGenKbGelCacheTable
{
	private ICFGenKbSchema schema;
	private Map< CFGenKbGelCachePKey,
				CFGenKbGelCacheBuff > dictByPKey
		= new HashMap< CFGenKbGelCachePKey,
				CFGenKbGelCacheBuff >();
	private Map< CFGenKbGelCacheByTenantIdxKey,
				Map< CFGenKbGelCachePKey,
					CFGenKbGelCacheBuff >> dictByTenantIdx
		= new HashMap< CFGenKbGelCacheByTenantIdxKey,
				Map< CFGenKbGelCachePKey,
					CFGenKbGelCacheBuff >>();
	private Map< CFGenKbGelCacheByAltIdxKey,
			CFGenKbGelCacheBuff > dictByAltIdx
		= new HashMap< CFGenKbGelCacheByAltIdxKey,
			CFGenKbGelCacheBuff >();

	public CFGenKbRamGelCacheTable( ICFGenKbSchema argSchema ) {
		schema = argSchema;
	}

	public void createGelCache( CFGenKbAuthorization Authorization,
		CFGenKbGelCacheBuff Buff )
	{
		final String S_ProcName = "createGelCache";
		CFGenKbGelCachePKey pkey = schema.getFactoryGelCache().newPKey();
		pkey.setRequiredTenantId( Buff.getRequiredTenantId() );
		pkey.setRequiredGelCacheId( ((CFGenKbRamTenantTable)schema.getTableTenant()).nextGelCacheIdGen( Authorization,
			Buff.getRequiredTenantId() ) );
		Buff.setRequiredTenantId( pkey.getRequiredTenantId() );
		Buff.setRequiredGelCacheId( pkey.getRequiredGelCacheId() );
		CFGenKbGelCacheByTenantIdxKey keyTenantIdx = schema.getFactoryGelCache().newTenantIdxKey();
		keyTenantIdx.setRequiredTenantId( Buff.getRequiredTenantId() );

		CFGenKbGelCacheByAltIdxKey keyAltIdx = schema.getFactoryGelCache().newAltIdxKey();
		keyAltIdx.setRequiredTenantId( Buff.getRequiredTenantId() );
		keyAltIdx.setRequiredCacheName( Buff.getRequiredCacheName() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFLibPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		if( dictByAltIdx.containsKey( keyAltIdx ) ) {
			throw new CFLibUniqueIndexViolationException( getClass(),
				S_ProcName,
				"GelCacheAltIdIdx",
				keyAltIdx );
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

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		Map< CFGenKbGelCachePKey, CFGenKbGelCacheBuff > subdictTenantIdx;
		if( dictByTenantIdx.containsKey( keyTenantIdx ) ) {
			subdictTenantIdx = dictByTenantIdx.get( keyTenantIdx );
		}
		else {
			subdictTenantIdx = new HashMap< CFGenKbGelCachePKey, CFGenKbGelCacheBuff >();
			dictByTenantIdx.put( keyTenantIdx, subdictTenantIdx );
		}
		subdictTenantIdx.put( pkey, Buff );

		dictByAltIdx.put( keyAltIdx, Buff );

	}

	public CFGenKbGelCacheBuff readDerived( CFGenKbAuthorization Authorization,
		CFGenKbGelCachePKey PKey )
	{
		final String S_ProcName = "CFGenKbRamGelCache.readDerived";
		CFGenKbGelCachePKey key = schema.getFactoryGelCache().newPKey();
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredGelCacheId( PKey.getRequiredGelCacheId() );
		CFGenKbGelCacheBuff buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	public CFGenKbGelCacheBuff lockDerived( CFGenKbAuthorization Authorization,
		CFGenKbGelCachePKey PKey )
	{
		final String S_ProcName = "CFGenKbRamGelCache.readDerived";
		CFGenKbGelCachePKey key = schema.getFactoryGelCache().newPKey();
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredGelCacheId( PKey.getRequiredGelCacheId() );
		CFGenKbGelCacheBuff buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	public CFGenKbGelCacheBuff[] readAllDerived( CFGenKbAuthorization Authorization ) {
		final String S_ProcName = "CFGenKbRamGelCache.readAllDerived";
		CFGenKbGelCacheBuff[] retList = new CFGenKbGelCacheBuff[ dictByPKey.values().size() ];
		Iterator< CFGenKbGelCacheBuff > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	public CFGenKbGelCacheBuff[] readDerivedByTenantIdx( CFGenKbAuthorization Authorization,
		long TenantId )
	{
		final String S_ProcName = "CFGenKbRamGelCache.readDerivedByTenantIdx";
		CFGenKbGelCacheByTenantIdxKey key = schema.getFactoryGelCache().newTenantIdxKey();
		key.setRequiredTenantId( TenantId );

		CFGenKbGelCacheBuff[] recArray;
		if( dictByTenantIdx.containsKey( key ) ) {
			Map< CFGenKbGelCachePKey, CFGenKbGelCacheBuff > subdictTenantIdx
				= dictByTenantIdx.get( key );
			recArray = new CFGenKbGelCacheBuff[ subdictTenantIdx.size() ];
			Iterator< CFGenKbGelCacheBuff > iter = subdictTenantIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< CFGenKbGelCachePKey, CFGenKbGelCacheBuff > subdictTenantIdx
				= new HashMap< CFGenKbGelCachePKey, CFGenKbGelCacheBuff >();
			dictByTenantIdx.put( key, subdictTenantIdx );
			recArray = new CFGenKbGelCacheBuff[0];
		}
		return( recArray );
	}

	public CFGenKbGelCacheBuff readDerivedByAltIdx( CFGenKbAuthorization Authorization,
		long TenantId,
		String CacheName )
	{
		final String S_ProcName = "CFGenKbRamGelCache.readDerivedByAltIdx";
		CFGenKbGelCacheByAltIdxKey key = schema.getFactoryGelCache().newAltIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredCacheName( CacheName );

		CFGenKbGelCacheBuff buff;
		if( dictByAltIdx.containsKey( key ) ) {
			buff = dictByAltIdx.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	public CFGenKbGelCacheBuff readDerivedByIdIdx( CFGenKbAuthorization Authorization,
		long TenantId,
		long GelCacheId )
	{
		final String S_ProcName = "CFGenKbRamGelCache.readDerivedByIdIdx() ";
		CFGenKbGelCachePKey key = schema.getFactoryGelCache().newPKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );

		CFGenKbGelCacheBuff buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	public CFGenKbGelCacheBuff readBuff( CFGenKbAuthorization Authorization,
		CFGenKbGelCachePKey PKey )
	{
		final String S_ProcName = "CFGenKbRamGelCache.readBuff";
		CFGenKbGelCacheBuff buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( ! buff.getClassCode().equals( "a915" ) ) ) {
			buff = null;
		}
		return( buff );
	}

	public CFGenKbGelCacheBuff lockBuff( CFGenKbAuthorization Authorization,
		CFGenKbGelCachePKey PKey )
	{
		final String S_ProcName = "lockBuff";
		CFGenKbGelCacheBuff buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( ! buff.getClassCode().equals( "a915" ) ) ) {
			buff = null;
		}
		return( buff );
	}

	public CFGenKbGelCacheBuff[] readAllBuff( CFGenKbAuthorization Authorization )
	{
		final String S_ProcName = "CFGenKbRamGelCache.readAllBuff";
		CFGenKbGelCacheBuff buff;
		ArrayList<CFGenKbGelCacheBuff> filteredList = new ArrayList<CFGenKbGelCacheBuff>();
		CFGenKbGelCacheBuff[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && buff.getClassCode().equals( "a915" ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new CFGenKbGelCacheBuff[0] ) );
	}

	public CFGenKbGelCacheBuff readBuffByIdIdx( CFGenKbAuthorization Authorization,
		long TenantId,
		long GelCacheId )
	{
		final String S_ProcName = "CFGenKbRamGelCache.readBuffByIdIdx() ";
		CFGenKbGelCacheBuff buff = readDerivedByIdIdx( Authorization,
			TenantId,
			GelCacheId );
		if( ( buff != null ) && buff.getClassCode().equals( "a915" ) ) {
			return( (CFGenKbGelCacheBuff)buff );
		}
		else {
			return( null );
		}
	}

	public CFGenKbGelCacheBuff[] readBuffByTenantIdx( CFGenKbAuthorization Authorization,
		long TenantId )
	{
		final String S_ProcName = "CFGenKbRamGelCache.readBuffByTenantIdx() ";
		CFGenKbGelCacheBuff buff;
		ArrayList<CFGenKbGelCacheBuff> filteredList = new ArrayList<CFGenKbGelCacheBuff>();
		CFGenKbGelCacheBuff[] buffList = readDerivedByTenantIdx( Authorization,
			TenantId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && buff.getClassCode().equals( "a915" ) ) {
				filteredList.add( (CFGenKbGelCacheBuff)buff );
			}
		}
		return( filteredList.toArray( new CFGenKbGelCacheBuff[0] ) );
	}

	public CFGenKbGelCacheBuff readBuffByAltIdx( CFGenKbAuthorization Authorization,
		long TenantId,
		String CacheName )
	{
		final String S_ProcName = "CFGenKbRamGelCache.readBuffByAltIdx() ";
		CFGenKbGelCacheBuff buff = readDerivedByAltIdx( Authorization,
			TenantId,
			CacheName );
		if( ( buff != null ) && buff.getClassCode().equals( "a915" ) ) {
			return( (CFGenKbGelCacheBuff)buff );
		}
		else {
			return( null );
		}
	}

	public void updateGelCache( CFGenKbAuthorization Authorization,
		CFGenKbGelCacheBuff Buff )
	{
		CFGenKbGelCachePKey pkey = schema.getFactoryGelCache().newPKey();
		pkey.setRequiredTenantId( Buff.getRequiredTenantId() );
		pkey.setRequiredGelCacheId( Buff.getRequiredGelCacheId() );
		CFGenKbGelCacheBuff existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFLibStaleCacheDetectedException( getClass(),
				"updateGelCache",
				"Existing record not found",
				"GelCache",
				pkey );
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() ) {
			throw new CFLibCollisionDetectedException( getClass(),
				"updateGelCache",
				pkey );
		}
		Buff.setRequiredRevision( Buff.getRequiredRevision() + 1 );
		CFGenKbGelCacheByTenantIdxKey existingKeyTenantIdx = schema.getFactoryGelCache().newTenantIdxKey();
		existingKeyTenantIdx.setRequiredTenantId( existing.getRequiredTenantId() );

		CFGenKbGelCacheByTenantIdxKey newKeyTenantIdx = schema.getFactoryGelCache().newTenantIdxKey();
		newKeyTenantIdx.setRequiredTenantId( Buff.getRequiredTenantId() );

		CFGenKbGelCacheByAltIdxKey existingKeyAltIdx = schema.getFactoryGelCache().newAltIdxKey();
		existingKeyAltIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		existingKeyAltIdx.setRequiredCacheName( existing.getRequiredCacheName() );

		CFGenKbGelCacheByAltIdxKey newKeyAltIdx = schema.getFactoryGelCache().newAltIdxKey();
		newKeyAltIdx.setRequiredTenantId( Buff.getRequiredTenantId() );
		newKeyAltIdx.setRequiredCacheName( Buff.getRequiredCacheName() );

		// Check unique indexes

		if( ! existingKeyAltIdx.equals( newKeyAltIdx ) ) {
			if( dictByAltIdx.containsKey( newKeyAltIdx ) ) {
				throw new CFLibUniqueIndexViolationException( getClass(),
					"updateGelCache",
					"GelCacheAltIdIdx",
					newKeyAltIdx );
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
						"updateGelCache",
						"Owner",
						"Tenant",
						"Tenant",
						null );
				}
			}
		}

		// Update is valid

		Map< CFGenKbGelCachePKey, CFGenKbGelCacheBuff > subdict;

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
			subdict = new HashMap< CFGenKbGelCachePKey, CFGenKbGelCacheBuff >();
			dictByTenantIdx.put( newKeyTenantIdx, subdict );
		}
		subdict.put( pkey, Buff );

		dictByAltIdx.remove( existingKeyAltIdx );
		dictByAltIdx.put( newKeyAltIdx, Buff );

	}

	public void deleteGelCache( CFGenKbAuthorization Authorization,
		CFGenKbGelCacheBuff Buff )
	{
		final String S_ProcName = "CFGenKbRamGelCacheTable.deleteGelCache() ";
		String classCode;
		CFGenKbGelCachePKey pkey = schema.getFactoryGelCache().newPKey();
		pkey.setRequiredTenantId( Buff.getRequiredTenantId() );
		pkey.setRequiredGelCacheId( Buff.getRequiredGelCacheId() );
		CFGenKbGelCacheBuff existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFLibCollisionDetectedException( getClass(),
				"deleteGelCache",
				pkey );
		}
		CFGenKbGelCacheByTenantIdxKey keyTenantIdx = schema.getFactoryGelCache().newTenantIdxKey();
		keyTenantIdx.setRequiredTenantId( existing.getRequiredTenantId() );

		CFGenKbGelCacheByAltIdxKey keyAltIdx = schema.getFactoryGelCache().newAltIdxKey();
		keyAltIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		keyAltIdx.setRequiredCacheName( existing.getRequiredCacheName() );

		// Validate reverse foreign keys

		// Delete is valid
		Map< CFGenKbGelCachePKey, CFGenKbGelCacheBuff > subdict;

		dictByPKey.remove( pkey );

		subdict = dictByTenantIdx.get( keyTenantIdx );
		subdict.remove( pkey );

		dictByAltIdx.remove( keyAltIdx );

	}
	public void deleteGelCacheByIdIdx( CFGenKbAuthorization Authorization,
		long argTenantId,
		long argGelCacheId )
	{
		CFGenKbGelCachePKey key = schema.getFactoryGelCache().newPKey();
		key.setRequiredTenantId( argTenantId );
		key.setRequiredGelCacheId( argGelCacheId );
		deleteGelCacheByIdIdx( Authorization, key );
	}

	public void deleteGelCacheByIdIdx( CFGenKbAuthorization Authorization,
		CFGenKbGelCachePKey argKey )
	{
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		CFGenKbGelCacheBuff cur;
		LinkedList<CFGenKbGelCacheBuff> matchSet = new LinkedList<CFGenKbGelCacheBuff>();
		Iterator<CFGenKbGelCacheBuff> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<CFGenKbGelCacheBuff> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = schema.getTableGelCache().readDerivedByIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId() );
			deleteGelCache( Authorization, cur );
		}
	}

	public void deleteGelCacheByTenantIdx( CFGenKbAuthorization Authorization,
		long argTenantId )
	{
		CFGenKbGelCacheByTenantIdxKey key = schema.getFactoryGelCache().newTenantIdxKey();
		key.setRequiredTenantId( argTenantId );
		deleteGelCacheByTenantIdx( Authorization, key );
	}

	public void deleteGelCacheByTenantIdx( CFGenKbAuthorization Authorization,
		CFGenKbGelCacheByTenantIdxKey argKey )
	{
		CFGenKbGelCacheBuff cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<CFGenKbGelCacheBuff> matchSet = new LinkedList<CFGenKbGelCacheBuff>();
		Iterator<CFGenKbGelCacheBuff> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<CFGenKbGelCacheBuff> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = schema.getTableGelCache().readDerivedByIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId() );
			deleteGelCache( Authorization, cur );
		}
	}

	public void deleteGelCacheByAltIdx( CFGenKbAuthorization Authorization,
		long argTenantId,
		String argCacheName )
	{
		CFGenKbGelCacheByAltIdxKey key = schema.getFactoryGelCache().newAltIdxKey();
		key.setRequiredTenantId( argTenantId );
		key.setRequiredCacheName( argCacheName );
		deleteGelCacheByAltIdx( Authorization, key );
	}

	public void deleteGelCacheByAltIdx( CFGenKbAuthorization Authorization,
		CFGenKbGelCacheByAltIdxKey argKey )
	{
		CFGenKbGelCacheBuff cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<CFGenKbGelCacheBuff> matchSet = new LinkedList<CFGenKbGelCacheBuff>();
		Iterator<CFGenKbGelCacheBuff> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<CFGenKbGelCacheBuff> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = schema.getTableGelCache().readDerivedByIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId() );
			deleteGelCache( Authorization, cur );
		}
	}

	public void releasePreparedStatements() {
	}
}fcgenkbram;
