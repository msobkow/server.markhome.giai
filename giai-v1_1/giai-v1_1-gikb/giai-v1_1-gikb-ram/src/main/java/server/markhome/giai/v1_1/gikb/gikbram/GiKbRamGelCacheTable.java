
// Description: Java 25 in-memory RAM DbIO implementation for GelCache.

/*
 *	server.markhome.giai.GiKb
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation 1.1 Fractal GiKb
 *	
 *	Copyright 2016-2027 Mark Stephen Sobkow
 *	
 *	This file is part of the Guided Intelligence Architecture Implementation 1.1 Fractal GiKb.
 *	
 *	Guided Intelligence Architecture Implementation Fractal GiKb is available under dual commercial
 *	license from Mark Stephen Sobkow, or under the terms of the GNU General Public License, Version 3
 *	or later with classpath exception.
 *	
 *	Yorkton Code Fractal GiKb is free software: you can redistribute it and/or
 *	modify it under the terms of the GNU General Public License as published by the Free
 *	Software Foundation, either version 3 of the License, or (at your option) any later version.
 *	
 *	Guided Intelligence Architecture Implementation Fractal GiKb is distributed in the hope that it will be useful,
 *	but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A
 *	PARTICULAR PURPOSE express or implied unless required by Canadian Software Standards or
 *	International Law and Treaties.
 *	
 *	You should have received a copy of the GNU General Public License along with
 *	Guided Intelligence Architecture Implementation Fractal GiKb.  If not, see https://www.gnu.org/licenses/.
 *	
 *	If you wish to modify and use this code without publishing your changes,
 *	or integrate it with proprietary code, please contact Mark Stephen Sobkow
 *	for a commercial license at mark.sobkow@gmail.com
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
