
// Description: Java 25 in-memory RAM DbIO implementation for GelCache.

/*
 *	server.markhome.giai.GiKb
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	server.markhome.giai.gikb - Guided Intelligence Architecture Implementation v1.1.42 GiKB - Guided Intelligence Knowledge Base
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *	
 *	Licensed under the GNU General Public License, Version 3.0 or later with classpath exception, or under a Commercial License
 *	purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal
 *	requirements for your product and tool development plans, arrange payment using Canadian legal currency transfer facilities,
 *	and receive your customized Commercial License granting permission to extend and enhance the GNU GPL 3.0 or later licensed
 *	code base that comprises the Guided Intelligence Knowledge Base definition and implementation.
 *	
 *	In the event that you purchase a Commercial Development License, your License will be terminated if your organization distributes the application source
 *	code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or if you violate
 *	International or Canadian Legal Restrictions on Software Development and Deployment.
 *	
 *	In the event that you purchase a Commercial Distribution License, your License will be terminated if your oganization is rebranded, merged, or restructured.
 *	
 *	In the event that you purchase a Transferrable Commercial License, your License is only terminated if your organization develops or produces illegal software
 *	tools and technologies according to International Treaty Law, or Laws of the Country of Canada, in accordance with the legal restrictions on Canadian Application
 *	Source Code Development, Deployment, and Distribution.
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
 *	You may obtain a copy of the General Public License at:
 *	
 *		http://gnu.org/
 *	
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *	
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen Sobkow
 *	for a commercial license at mark.sobkow@gmail.com.
 *	
 *	SPDX-License-Identifier: GPL-3.0-or-later
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-development-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-deployment-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-distribution-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-transferrable-ethical-license
 */

package server.markhome.giai.v1_1.gikb.gikbram;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;

import server.markhome.giai.v1_1.gikb.gikb.*;
import server.markhome.giai.v1_1.gikb.gikb.buff.*;
import server.markhome.giai.v1_1.gikb.gikbobj.*;

/*
 *	GiKbRamGelCacheTable in-memory RAM DbIO implementation
 *	for GelCache.
 */
public class GiKbRamGelCacheTable
	implements IGiKbGelCacheTable
{
	private IGiKbSchema schema;
	private Map< IGiKbGelCachePKey,
				GiKbBuffGelCache > dictByPKey
		= new HashMap< IGiKbGelCachePKey,
				GiKbBuffGelCache >();
	private Map< GiKbBuffGelCacheByTenantIdxKey,
				Map< GiKbBuffGelCachePKey,
					GiKbBuffGelCache >> dictByTenantIdx
		= new HashMap< GiKbBuffGelCacheByTenantIdxKey,
				Map< GiKbBuffGelCachePKey,
					GiKbBuffGelCache >>();
	private Map< GiKbBuffGelCacheByAltIdxKey,
			GiKbBuffGelCache > dictByAltIdx
		= new HashMap< GiKbBuffGelCacheByAltIdxKey,
			GiKbBuffGelCache >();

	public GiKbRamGelCacheTable( IGiKbSchema argSchema ) {
		schema = argSchema;
	}

	public GiKbBuffGelCache ensureRec(IGiKbGelCache rec) {
		return (((GiKbBuffGelCacheFactoryService)(schema.getGiKbBuffFactory().getFactoryGelCache())).ensureRec(rec));
	}

	@Override
	public IGiKbGelCache createGelCache( IGiKbAuthorization Authorization,
		IGiKbGelCache iBuff )
	{
		final String S_ProcName = "createGelCache";
		
		GiKbBuffGelCache Buff = (GiKbBuffGelCache)ensureRec(iBuff);
		GiKbBuffGelCachePKey pkey = (GiKbBuffGelCachePKey)(schema.getGiKbBuffFactory().getFactoryGelCache().newPKey());
		pkey.setRequiredTenantId(Buff.getRequiredTenantId());
		pkey.setRequiredTenantId( Buff.getRequiredTenantId() );
		pkey.setRequiredGelCacheId( schema.nextGelCacheIdGen() );
		Buff.setRequiredOwnerTenant( pkey.getRequiredTenantId() );
		Buff.setRequiredTenantId( pkey.getRequiredTenantId() );
		Buff.setRequiredGelCacheId( pkey.getRequiredGelCacheId() );
		GiKbBuffGelCacheByTenantIdxKey keyTenantIdx = (GiKbBuffGelCacheByTenantIdxKey)schema.getGiKbBuffFactory().getFactoryGelCache().newByTenantIdxKey();
		keyTenantIdx.setRequiredTenantId( Buff.getRequiredTenantId() );

		GiKbBuffGelCacheByAltIdxKey keyAltIdx = (GiKbBuffGelCacheByAltIdxKey)schema.getGiKbBuffFactory().getFactoryGelCache().newByAltIdxKey();
		keyAltIdx.setRequiredTenantId( Buff.getRequiredTenantId() );
		keyAltIdx.setRequiredCacheName( Buff.getRequiredCacheName() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		if( dictByAltIdx.containsKey( keyAltIdx ) ) {
			throw new CFUniqueIndexViolationException( getClass(),
				S_ProcName,
				"GelCacheAltIdIdx",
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
					throw new CFUnresolvedRelationException( getClass(),
						S_ProcName,
						"Owner",
						"Owner",
						"Tenant",
						"Tenant",
						"Tenant",
						"Tenant",
						null );
				}
			}
		}

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		Map< GiKbBuffGelCachePKey, GiKbBuffGelCache > subdictTenantIdx;
		if( dictByTenantIdx.containsKey( keyTenantIdx ) ) {
			subdictTenantIdx = dictByTenantIdx.get( keyTenantIdx );
		}
		else {
			subdictTenantIdx = new HashMap< GiKbBuffGelCachePKey, GiKbBuffGelCache >();
			dictByTenantIdx.put( keyTenantIdx, subdictTenantIdx );
		}
		subdictTenantIdx.put( pkey, Buff );

		dictByAltIdx.put( keyAltIdx, Buff );

		if (Buff == null) {
			return( null );
		}
		else {
			int classCode = Buff.getClassCode();
			if (classCode == IGiKbGelCache.CLASS_CODE) {
				GiKbBuffGelCache retbuff = ((GiKbBuffGelCache)(schema.getGiKbBuffFactory().getFactoryGelCache().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public IGiKbGelCache readDerived( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId )
	{
		{	$implCommaIJavaOptAtomType$ testTenantId = TenantId;
			if (testTenantId == null) {
				return( null );
			}
		}
		{	$implCommaIJavaOptAtomType$ testGelCacheId = GelCacheId;
			if (testGelCacheId == null) {
				return( null );
			}
		}
		GiKbBuffGelCachePKey key = (GiKbBuffGelCachePKey)(schema.getGiKbBuffFactory().getFactoryGelCache().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		return( readDerived( Authorization, key ) );
	}

	public IGiKbGelCache readDerived( IGiKbAuthorization Authorization,
		IGiKbGelCachePKey PKey )
	{
		final String S_ProcName = "GiKbRamGelCache.readDerived";
		GiKbBuffGelCachePKey key = (GiKbBuffGelCachePKey)(schema.getGiKbBuffFactory().getFactoryGelCache().newPKey());
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredGelCacheId( PKey.getRequiredGelCacheId() );
		IGiKbGelCache buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGelCache lockDerived( IGiKbAuthorization Authorization,
		IGiKbGelCachePKey PKey )
	{
		final String S_ProcName = "GiKbRamGelCache.lockDerived";
		GiKbBuffGelCachePKey key = (GiKbBuffGelCachePKey)(schema.getGiKbBuffFactory().getFactoryGelCache().newPKey());
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredGelCacheId( PKey.getRequiredGelCacheId() );
		IGiKbGelCache buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGelCache[] readAllDerived( IGiKbAuthorization Authorization ) {
		final String S_ProcName = "GiKbRamGelCache.readAllDerived";
		IGiKbGelCache[] retList = new IGiKbGelCache[ dictByPKey.values().size() ];
		Iterator< GiKbBuffGelCache > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public IGiKbGelCache[] readDerivedByTenantIdx( IGiKbAuthorization Authorization,
		long TenantId )
	{
		final String S_ProcName = "GiKbRamGelCache.readDerivedByTenantIdx";
		GiKbBuffGelCacheByTenantIdxKey key = (GiKbBuffGelCacheByTenantIdxKey)schema.getGiKbBuffFactory().getFactoryGelCache().newByTenantIdxKey();

		key.setRequiredTenantId( TenantId );
		IGiKbGelCache[] recArray;
		if( dictByTenantIdx.containsKey( key ) ) {
			Map< GiKbBuffGelCachePKey, GiKbBuffGelCache > subdictTenantIdx
				= dictByTenantIdx.get( key );
			recArray = new IGiKbGelCache[ subdictTenantIdx.size() ];
			Iterator< GiKbBuffGelCache > iter = subdictTenantIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffGelCachePKey, GiKbBuffGelCache > subdictTenantIdx
				= new HashMap< GiKbBuffGelCachePKey, GiKbBuffGelCache >();
			dictByTenantIdx.put( key, subdictTenantIdx );
			recArray = new IGiKbGelCache[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbGelCache readDerivedByAltIdx( IGiKbAuthorization Authorization,
		long TenantId,
		String CacheName )
	{
		final String S_ProcName = "GiKbRamGelCache.readDerivedByAltIdx";
		GiKbBuffGelCacheByAltIdxKey key = (GiKbBuffGelCacheByAltIdxKey)schema.getGiKbBuffFactory().getFactoryGelCache().newByAltIdxKey();

		key.setRequiredTenantId( TenantId );
		key.setRequiredCacheName( CacheName );
		IGiKbGelCache buff;
		if( dictByAltIdx.containsKey( key ) ) {
			buff = dictByAltIdx.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGelCache readDerivedByIdIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId )
	{
		final String S_ProcName = "GiKbRamGelCache.readDerivedByIdIdx() ";
		GiKbBuffGelCachePKey key = (GiKbBuffGelCachePKey)(schema.getGiKbBuffFactory().getFactoryGelCache().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		IGiKbGelCache buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGelCache readRec( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId )
	{
		GiKbBuffGelCachePKey key = (GiKbBuffGelCachePKey)(schema.getGiKbBuffFactory().getFactoryGelCache().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		return( readRec( Authorization, key ) );
	}

	@Override
	public IGiKbGelCache readRec( IGiKbAuthorization Authorization,
		IGiKbGelCachePKey PKey )
	{
		final String S_ProcName = "GiKbRamGelCache.readRec";
		IGiKbGelCache buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbGelCache.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGelCache lockRec( IGiKbAuthorization Authorization,
		IGiKbGelCachePKey PKey )
	{
		final String S_ProcName = "lockRec";
		IGiKbGelCache buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbGelCache.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGelCache[] readAllRec( IGiKbAuthorization Authorization )
	{
		final String S_ProcName = "GiKbRamGelCache.readAllRec";
		IGiKbGelCache buff;
		ArrayList<IGiKbGelCache> filteredList = new ArrayList<IGiKbGelCache>();
		IGiKbGelCache[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelCache.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new IGiKbGelCache[0] ) );
	}

	@Override
	public IGiKbGelCache readRecByIdIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId )
	{
		final String S_ProcName = "GiKbRamGelCache.readRecByIdIdx() ";
		IGiKbGelCache buff = readDerivedByIdIdx( Authorization,
			TenantId,
			GelCacheId );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelCache.CLASS_CODE ) ) {
			return( (IGiKbGelCache)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbGelCache[] readRecByTenantIdx( IGiKbAuthorization Authorization,
		long TenantId )
	{
		final String S_ProcName = "GiKbRamGelCache.readRecByTenantIdx() ";
		IGiKbGelCache buff;
		ArrayList<IGiKbGelCache> filteredList = new ArrayList<IGiKbGelCache>();
		IGiKbGelCache[] buffList = readDerivedByTenantIdx( Authorization,
			TenantId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelCache.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGelCache)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGelCache[0] ) );
	}

	@Override
	public IGiKbGelCache readRecByAltIdx( IGiKbAuthorization Authorization,
		long TenantId,
		String CacheName )
	{
		final String S_ProcName = "GiKbRamGelCache.readRecByAltIdx() ";
		IGiKbGelCache buff = readDerivedByAltIdx( Authorization,
			TenantId,
			CacheName );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelCache.CLASS_CODE ) ) {
			return( (IGiKbGelCache)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbGelCache updateGelCache( IGiKbAuthorization Authorization,
		IGiKbGelCache iBuff )
	{
		GiKbBuffGelCache Buff = (GiKbBuffGelCache)ensureRec(iBuff);
		GiKbBuffGelCachePKey pkey = (GiKbBuffGelCachePKey)(schema.getGiKbBuffFactory().getFactoryGelCache().newPKey());
		pkey = (GiKbBuffGelCachePKey)Buff.getPKey();
		GiKbBuffGelCache existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updateGelCache",
				"Existing record not found",
				"Existing record not found",
				"GelCache",
				"GelCache",
				pkey );
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() ) {
			throw new CFCollisionDetectedException( getClass(),
				"updateGelCache",
				pkey );
		}
		Buff.setRequiredRevision( Buff.getRequiredRevision() + 1 );
		GiKbBuffGelCacheByTenantIdxKey existingKeyTenantIdx = (GiKbBuffGelCacheByTenantIdxKey)schema.getGiKbBuffFactory().getFactoryGelCache().newByTenantIdxKey();
		existingKeyTenantIdx.setRequiredTenantId( existing.getRequiredTenantId() );

		GiKbBuffGelCacheByTenantIdxKey newKeyTenantIdx = (GiKbBuffGelCacheByTenantIdxKey)schema.getGiKbBuffFactory().getFactoryGelCache().newByTenantIdxKey();
		newKeyTenantIdx.setRequiredTenantId( Buff.getRequiredTenantId() );

		GiKbBuffGelCacheByAltIdxKey existingKeyAltIdx = (GiKbBuffGelCacheByAltIdxKey)schema.getGiKbBuffFactory().getFactoryGelCache().newByAltIdxKey();
		existingKeyAltIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		existingKeyAltIdx.setRequiredCacheName( existing.getRequiredCacheName() );

		GiKbBuffGelCacheByAltIdxKey newKeyAltIdx = (GiKbBuffGelCacheByAltIdxKey)schema.getGiKbBuffFactory().getFactoryGelCache().newByAltIdxKey();
		newKeyAltIdx.setRequiredTenantId( Buff.getRequiredTenantId() );
		newKeyAltIdx.setRequiredCacheName( Buff.getRequiredCacheName() );

		// Check unique indexes

		if( ! existingKeyAltIdx.equals( newKeyAltIdx ) ) {
			if( dictByAltIdx.containsKey( newKeyAltIdx ) ) {
				throw new CFUniqueIndexViolationException( getClass(),
					"updateGelCache",
					"GelCacheAltIdIdx",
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
					throw new CFUnresolvedRelationException( getClass(),
						"updateGelCache",
						"Owner",
						"Owner",
						"Tenant",
						"Tenant",
						"Tenant",
						"Tenant",
						null );
				}
			}
		}

		// Update is valid

		Map< GiKbBuffGelCachePKey, GiKbBuffGelCache > subdict;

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
			subdict = new HashMap< GiKbBuffGelCachePKey, GiKbBuffGelCache >();
			dictByTenantIdx.put( newKeyTenantIdx, subdict );
		}
		subdict.put( pkey, Buff );

		dictByAltIdx.remove( existingKeyAltIdx );
		dictByAltIdx.put( newKeyAltIdx, Buff );

		return(Buff);
	}

	@Override
	public void deleteGelCache( IGiKbAuthorization Authorization,
		IGiKbGelCache iBuff )
	{
		final String S_ProcName = "GiKbRamGelCacheTable.deleteGelCache() ";
		GiKbBuffGelCache Buff = (GiKbBuffGelCache)ensureRec(iBuff);
		int classCode;
		GiKbBuffGelCachePKey pkey = (GiKbBuffGelCachePKey)(Buff.getPKey());
		GiKbBuffGelCache existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deleteGelCache",
				pkey );
		}
		GiKbBuffGelCacheByTenantIdxKey keyTenantIdx = (GiKbBuffGelCacheByTenantIdxKey)schema.getGiKbBuffFactory().getFactoryGelCache().newByTenantIdxKey();
		keyTenantIdx.setRequiredTenantId( existing.getRequiredTenantId() );

		GiKbBuffGelCacheByAltIdxKey keyAltIdx = (GiKbBuffGelCacheByAltIdxKey)schema.getGiKbBuffFactory().getFactoryGelCache().newByAltIdxKey();
		keyAltIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		keyAltIdx.setRequiredCacheName( existing.getRequiredCacheName() );

		// Validate reverse foreign keys

		// Delete is valid
		Map< GiKbBuffGelCachePKey, GiKbBuffGelCache > subdict;

		dictByPKey.remove( pkey );

		subdict = dictByTenantIdx.get( keyTenantIdx );
		subdict.remove( pkey );

		dictByAltIdx.remove( keyAltIdx );

	}
	@Override
	public void deleteGelCacheByIdIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId )
	{
		GiKbBuffGelCachePKey key = (GiKbBuffGelCachePKey)(schema.getGiKbBuffFactory().getFactoryGelCache().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		deleteGelCacheByIdIdx( Authorization, key );
	}

	@Override
	public void deleteGelCacheByIdIdx( IGiKbAuthorization Authorization,
		IGiKbGelCachePKey PKey )
	{
		GiKbBuffGelCachePKey key = (GiKbBuffGelCachePKey)(schema.getGiKbBuffFactory().getFactoryGelCache().newPKey());
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredGelCacheId( PKey.getRequiredGelCacheId() );
		GiKbBuffGelCachePKey argKey = key;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		GiKbBuffGelCache cur;
		LinkedList<GiKbBuffGelCache> matchSet = new LinkedList<GiKbBuffGelCache>();
		Iterator<GiKbBuffGelCache> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGelCache> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGelCache)(schema.getTableGelCache().readDerivedByIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId() ));
			deleteGelCache( Authorization, cur );
		}
	}

	@Override
	public void deleteGelCacheByTenantIdx( IGiKbAuthorization Authorization,
		long argTenantId )
	{
		GiKbBuffGelCacheByTenantIdxKey key = (GiKbBuffGelCacheByTenantIdxKey)schema.getGiKbBuffFactory().getFactoryGelCache().newByTenantIdxKey();
		key.setRequiredTenantId( argTenantId );
		deleteGelCacheByTenantIdx( Authorization, key );
	}

	@Override
	public void deleteGelCacheByTenantIdx( IGiKbAuthorization Authorization,
		IGiKbGelCacheByTenantIdxKey argKey )
	{
		GiKbBuffGelCache cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGelCache> matchSet = new LinkedList<GiKbBuffGelCache>();
		Iterator<GiKbBuffGelCache> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGelCache> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGelCache)(schema.getTableGelCache().readDerivedByIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId() ));
			deleteGelCache( Authorization, cur );
		}
	}

	@Override
	public void deleteGelCacheByAltIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		String argCacheName )
	{
		GiKbBuffGelCacheByAltIdxKey key = (GiKbBuffGelCacheByAltIdxKey)schema.getGiKbBuffFactory().getFactoryGelCache().newByAltIdxKey();
		key.setRequiredTenantId( argTenantId );
		key.setRequiredCacheName( argCacheName );
		deleteGelCacheByAltIdx( Authorization, key );
	}

	@Override
	public void deleteGelCacheByAltIdx( IGiKbAuthorization Authorization,
		IGiKbGelCacheByAltIdxKey argKey )
	{
		GiKbBuffGelCache cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGelCache> matchSet = new LinkedList<GiKbBuffGelCache>();
		Iterator<GiKbBuffGelCache> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGelCache> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGelCache)(schema.getTableGelCache().readDerivedByIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId() ));
			deleteGelCache( Authorization, cur );
		}
	}
}
