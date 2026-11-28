
// Description: Java 25 in-memory RAM DbIO implementation for SecApp.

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
 *	GiKbRamSecAppTable in-memory RAM DbIO implementation
 *	for SecApp.
 */
public class GiKbRamSecAppTable
	implements IGiKbSecAppTable
{
	private IGiKbSchema schema;
	private Map< IGiKbSecAppPKey,
				GiKbBuffSecApp > dictByPKey
		= new HashMap< IGiKbSecAppPKey,
				GiKbBuffSecApp >();
	private Map< GiKbBuffSecAppByClusterIdxKey,
				Map< GiKbBuffSecAppPKey,
					GiKbBuffSecApp >> dictByClusterIdx
		= new HashMap< GiKbBuffSecAppByClusterIdxKey,
				Map< GiKbBuffSecAppPKey,
					GiKbBuffSecApp >>();
	private Map< GiKbBuffSecAppByUJEEMountIdxKey,
			GiKbBuffSecApp > dictByUJEEMountIdx
		= new HashMap< GiKbBuffSecAppByUJEEMountIdxKey,
			GiKbBuffSecApp >();

	public GiKbRamSecAppTable( IGiKbSchema argSchema ) {
		schema = argSchema;
	}

	public GiKbBuffSecApp ensureRec(IGiKbSecApp rec) {
		return (((GiKbBuffSecAppFactoryService)(schema.getGiKbBuffFactory().getFactorySecApp())).ensureRec(rec));
	}

	@Override
	public IGiKbSecApp createSecApp( IGiKbAuthorization Authorization,
		IGiKbSecApp iBuff )
	{
		final String S_ProcName = "createSecApp";
		
		GiKbBuffSecApp Buff = (GiKbBuffSecApp)ensureRec(iBuff);
		GiKbBuffSecAppPKey pkey = (GiKbBuffSecAppPKey)(schema.getGiKbBuffFactory().getFactorySecApp().newPKey());
		pkey.setRequiredClusterId(Buff.getRequiredClusterId());
		pkey.setRequiredClusterId( Buff.getRequiredClusterId() );
		pkey.setRequiredSecAppId( schema.nextSecAppIdGen() );
		Buff.setRequiredContainerCluster( pkey.getRequiredClusterId() );
		Buff.setRequiredClusterId( pkey.getRequiredClusterId() );
		Buff.setRequiredSecAppId( pkey.getRequiredSecAppId() );
		GiKbBuffSecAppByClusterIdxKey keyClusterIdx = (GiKbBuffSecAppByClusterIdxKey)schema.getGiKbBuffFactory().getFactorySecApp().newByClusterIdxKey();
		keyClusterIdx.setRequiredClusterId( Buff.getRequiredClusterId() );

		GiKbBuffSecAppByUJEEMountIdxKey keyUJEEMountIdx = (GiKbBuffSecAppByUJEEMountIdxKey)schema.getGiKbBuffFactory().getFactorySecApp().newByUJEEMountIdxKey();
		keyUJEEMountIdx.setRequiredClusterId( Buff.getRequiredClusterId() );
		keyUJEEMountIdx.setRequiredJEEMountName( Buff.getRequiredJEEMountName() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		if( dictByUJEEMountIdx.containsKey( keyUJEEMountIdx ) ) {
			throw new CFUniqueIndexViolationException( getClass(),
				S_ProcName,
				"SecAppUJEEMountIdx",
				"SecAppUJEEMountIdx",
				keyUJEEMountIdx );
		}

		// Validate foreign keys

		{
			boolean allNull = true;
			allNull = false;
			if( ! allNull ) {
				if( null == schema.getTableCluster().readDerivedByIdIdx( Authorization,
						Buff.getRequiredClusterId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						S_ProcName,
						"Container",
						"Container",
						"SecAppCluster",
						"SecAppCluster",
						"Cluster",
						"Cluster",
						null );
				}
			}
		}

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		Map< GiKbBuffSecAppPKey, GiKbBuffSecApp > subdictClusterIdx;
		if( dictByClusterIdx.containsKey( keyClusterIdx ) ) {
			subdictClusterIdx = dictByClusterIdx.get( keyClusterIdx );
		}
		else {
			subdictClusterIdx = new HashMap< GiKbBuffSecAppPKey, GiKbBuffSecApp >();
			dictByClusterIdx.put( keyClusterIdx, subdictClusterIdx );
		}
		subdictClusterIdx.put( pkey, Buff );

		dictByUJEEMountIdx.put( keyUJEEMountIdx, Buff );

		if (Buff == null) {
			return( null );
		}
		else {
			int classCode = Buff.getClassCode();
			if (classCode == IGiKbSecApp.CLASS_CODE) {
				GiKbBuffSecApp retbuff = ((GiKbBuffSecApp)(schema.getGiKbBuffFactory().getFactorySecApp().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public IGiKbSecApp readDerived( IGiKbAuthorization Authorization,
		long ClusterId,
		int SecAppId )
	{
		{	$implCommaIJavaOptAtomType$ testClusterId = ClusterId;
			if (testClusterId == null) {
				return( null );
			}
		}
		{	$implCommaIJavaOptAtomType$ testSecAppId = SecAppId;
			if (testSecAppId == null) {
				return( null );
			}
		}
		GiKbBuffSecAppPKey key = (GiKbBuffSecAppPKey)(schema.getGiKbBuffFactory().getFactorySecApp().newPKey());
		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecAppId( SecAppId );
		return( readDerived( Authorization, key ) );
	}

	public IGiKbSecApp readDerived( IGiKbAuthorization Authorization,
		IGiKbSecAppPKey PKey )
	{
		final String S_ProcName = "GiKbRamSecApp.readDerived";
		GiKbBuffSecAppPKey key = (GiKbBuffSecAppPKey)(schema.getGiKbBuffFactory().getFactorySecApp().newPKey());
		key.setRequiredClusterId( PKey.getRequiredClusterId() );
		key.setRequiredSecAppId( PKey.getRequiredSecAppId() );
		IGiKbSecApp buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbSecApp lockDerived( IGiKbAuthorization Authorization,
		IGiKbSecAppPKey PKey )
	{
		final String S_ProcName = "GiKbRamSecApp.lockDerived";
		GiKbBuffSecAppPKey key = (GiKbBuffSecAppPKey)(schema.getGiKbBuffFactory().getFactorySecApp().newPKey());
		key.setRequiredClusterId( PKey.getRequiredClusterId() );
		key.setRequiredSecAppId( PKey.getRequiredSecAppId() );
		IGiKbSecApp buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbSecApp[] readAllDerived( IGiKbAuthorization Authorization ) {
		final String S_ProcName = "GiKbRamSecApp.readAllDerived";
		IGiKbSecApp[] retList = new IGiKbSecApp[ dictByPKey.values().size() ];
		Iterator< GiKbBuffSecApp > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public IGiKbSecApp[] readDerivedByClusterIdx( IGiKbAuthorization Authorization,
		long ClusterId )
	{
		final String S_ProcName = "GiKbRamSecApp.readDerivedByClusterIdx";
		GiKbBuffSecAppByClusterIdxKey key = (GiKbBuffSecAppByClusterIdxKey)schema.getGiKbBuffFactory().getFactorySecApp().newByClusterIdxKey();

		key.setRequiredClusterId( ClusterId );
		IGiKbSecApp[] recArray;
		if( dictByClusterIdx.containsKey( key ) ) {
			Map< GiKbBuffSecAppPKey, GiKbBuffSecApp > subdictClusterIdx
				= dictByClusterIdx.get( key );
			recArray = new IGiKbSecApp[ subdictClusterIdx.size() ];
			Iterator< GiKbBuffSecApp > iter = subdictClusterIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffSecAppPKey, GiKbBuffSecApp > subdictClusterIdx
				= new HashMap< GiKbBuffSecAppPKey, GiKbBuffSecApp >();
			dictByClusterIdx.put( key, subdictClusterIdx );
			recArray = new IGiKbSecApp[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbSecApp readDerivedByUJEEMountIdx( IGiKbAuthorization Authorization,
		long ClusterId,
		String JEEMountName )
	{
		final String S_ProcName = "GiKbRamSecApp.readDerivedByUJEEMountIdx";
		GiKbBuffSecAppByUJEEMountIdxKey key = (GiKbBuffSecAppByUJEEMountIdxKey)schema.getGiKbBuffFactory().getFactorySecApp().newByUJEEMountIdxKey();

		key.setRequiredClusterId( ClusterId );
		key.setRequiredJEEMountName( JEEMountName );
		IGiKbSecApp buff;
		if( dictByUJEEMountIdx.containsKey( key ) ) {
			buff = dictByUJEEMountIdx.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbSecApp readDerivedByIdIdx( IGiKbAuthorization Authorization,
		long ClusterId,
		int SecAppId )
	{
		final String S_ProcName = "GiKbRamSecApp.readDerivedByIdIdx() ";
		GiKbBuffSecAppPKey key = (GiKbBuffSecAppPKey)(schema.getGiKbBuffFactory().getFactorySecApp().newPKey());
		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecAppId( SecAppId );
		IGiKbSecApp buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbSecApp readRec( IGiKbAuthorization Authorization,
		long ClusterId,
		int SecAppId )
	{
		GiKbBuffSecAppPKey key = (GiKbBuffSecAppPKey)(schema.getGiKbBuffFactory().getFactorySecApp().newPKey());
		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecAppId( SecAppId );
		return( readRec( Authorization, key ) );
	}

	@Override
	public IGiKbSecApp readRec( IGiKbAuthorization Authorization,
		IGiKbSecAppPKey PKey )
	{
		final String S_ProcName = "GiKbRamSecApp.readRec";
		IGiKbSecApp buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbSecApp.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbSecApp lockRec( IGiKbAuthorization Authorization,
		IGiKbSecAppPKey PKey )
	{
		final String S_ProcName = "lockRec";
		IGiKbSecApp buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbSecApp.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbSecApp[] readAllRec( IGiKbAuthorization Authorization )
	{
		final String S_ProcName = "GiKbRamSecApp.readAllRec";
		IGiKbSecApp buff;
		ArrayList<IGiKbSecApp> filteredList = new ArrayList<IGiKbSecApp>();
		IGiKbSecApp[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbSecApp.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new IGiKbSecApp[0] ) );
	}

	@Override
	public IGiKbSecApp readRecByIdIdx( IGiKbAuthorization Authorization,
		long ClusterId,
		int SecAppId )
	{
		final String S_ProcName = "GiKbRamSecApp.readRecByIdIdx() ";
		IGiKbSecApp buff = readDerivedByIdIdx( Authorization,
			ClusterId,
			SecAppId );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbSecApp.CLASS_CODE ) ) {
			return( (IGiKbSecApp)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbSecApp[] readRecByClusterIdx( IGiKbAuthorization Authorization,
		long ClusterId )
	{
		final String S_ProcName = "GiKbRamSecApp.readRecByClusterIdx() ";
		IGiKbSecApp buff;
		ArrayList<IGiKbSecApp> filteredList = new ArrayList<IGiKbSecApp>();
		IGiKbSecApp[] buffList = readDerivedByClusterIdx( Authorization,
			ClusterId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbSecApp.CLASS_CODE ) ) {
				filteredList.add( (IGiKbSecApp)buff );
			}
		}
		return( filteredList.toArray( new IGiKbSecApp[0] ) );
	}

	@Override
	public IGiKbSecApp readRecByUJEEMountIdx( IGiKbAuthorization Authorization,
		long ClusterId,
		String JEEMountName )
	{
		final String S_ProcName = "GiKbRamSecApp.readRecByUJEEMountIdx() ";
		IGiKbSecApp buff = readDerivedByUJEEMountIdx( Authorization,
			ClusterId,
			JEEMountName );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbSecApp.CLASS_CODE ) ) {
			return( (IGiKbSecApp)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbSecApp updateSecApp( IGiKbAuthorization Authorization,
		IGiKbSecApp iBuff )
	{
		GiKbBuffSecApp Buff = (GiKbBuffSecApp)ensureRec(iBuff);
		GiKbBuffSecAppPKey pkey = (GiKbBuffSecAppPKey)(schema.getGiKbBuffFactory().getFactorySecApp().newPKey());
		pkey = (GiKbBuffSecAppPKey)Buff.getPKey();
		GiKbBuffSecApp existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updateSecApp",
				"Existing record not found",
				"Existing record not found",
				"SecApp",
				"SecApp",
				pkey );
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() ) {
			throw new CFCollisionDetectedException( getClass(),
				"updateSecApp",
				pkey );
		}
		Buff.setRequiredRevision( Buff.getRequiredRevision() + 1 );
		GiKbBuffSecAppByClusterIdxKey existingKeyClusterIdx = (GiKbBuffSecAppByClusterIdxKey)schema.getGiKbBuffFactory().getFactorySecApp().newByClusterIdxKey();
		existingKeyClusterIdx.setRequiredClusterId( existing.getRequiredClusterId() );

		GiKbBuffSecAppByClusterIdxKey newKeyClusterIdx = (GiKbBuffSecAppByClusterIdxKey)schema.getGiKbBuffFactory().getFactorySecApp().newByClusterIdxKey();
		newKeyClusterIdx.setRequiredClusterId( Buff.getRequiredClusterId() );

		GiKbBuffSecAppByUJEEMountIdxKey existingKeyUJEEMountIdx = (GiKbBuffSecAppByUJEEMountIdxKey)schema.getGiKbBuffFactory().getFactorySecApp().newByUJEEMountIdxKey();
		existingKeyUJEEMountIdx.setRequiredClusterId( existing.getRequiredClusterId() );
		existingKeyUJEEMountIdx.setRequiredJEEMountName( existing.getRequiredJEEMountName() );

		GiKbBuffSecAppByUJEEMountIdxKey newKeyUJEEMountIdx = (GiKbBuffSecAppByUJEEMountIdxKey)schema.getGiKbBuffFactory().getFactorySecApp().newByUJEEMountIdxKey();
		newKeyUJEEMountIdx.setRequiredClusterId( Buff.getRequiredClusterId() );
		newKeyUJEEMountIdx.setRequiredJEEMountName( Buff.getRequiredJEEMountName() );

		// Check unique indexes

		if( ! existingKeyUJEEMountIdx.equals( newKeyUJEEMountIdx ) ) {
			if( dictByUJEEMountIdx.containsKey( newKeyUJEEMountIdx ) ) {
				throw new CFUniqueIndexViolationException( getClass(),
					"updateSecApp",
					"SecAppUJEEMountIdx",
					"SecAppUJEEMountIdx",
					newKeyUJEEMountIdx );
			}
		}

		// Validate foreign keys

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableCluster().readDerivedByIdIdx( Authorization,
						Buff.getRequiredClusterId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						"updateSecApp",
						"Container",
						"Container",
						"SecAppCluster",
						"SecAppCluster",
						"Cluster",
						"Cluster",
						null );
				}
			}
		}

		// Update is valid

		Map< GiKbBuffSecAppPKey, GiKbBuffSecApp > subdict;

		dictByPKey.remove( pkey );
		dictByPKey.put( pkey, Buff );

		subdict = dictByClusterIdx.get( existingKeyClusterIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByClusterIdx.containsKey( newKeyClusterIdx ) ) {
			subdict = dictByClusterIdx.get( newKeyClusterIdx );
		}
		else {
			subdict = new HashMap< GiKbBuffSecAppPKey, GiKbBuffSecApp >();
			dictByClusterIdx.put( newKeyClusterIdx, subdict );
		}
		subdict.put( pkey, Buff );

		dictByUJEEMountIdx.remove( existingKeyUJEEMountIdx );
		dictByUJEEMountIdx.put( newKeyUJEEMountIdx, Buff );

		return(Buff);
	}

	@Override
	public void deleteSecApp( IGiKbAuthorization Authorization,
		IGiKbSecApp iBuff )
	{
		final String S_ProcName = "GiKbRamSecAppTable.deleteSecApp() ";
		GiKbBuffSecApp Buff = (GiKbBuffSecApp)ensureRec(iBuff);
		int classCode;
		GiKbBuffSecAppPKey pkey = (GiKbBuffSecAppPKey)(Buff.getPKey());
		GiKbBuffSecApp existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deleteSecApp",
				pkey );
		}
					schema.getTableSecForm().deleteSecFormBySecAppIdx( Authorization,
						existing.getRequiredClusterId(),
						existing.getRequiredSecAppId() );
		GiKbBuffSecAppByClusterIdxKey keyClusterIdx = (GiKbBuffSecAppByClusterIdxKey)schema.getGiKbBuffFactory().getFactorySecApp().newByClusterIdxKey();
		keyClusterIdx.setRequiredClusterId( existing.getRequiredClusterId() );

		GiKbBuffSecAppByUJEEMountIdxKey keyUJEEMountIdx = (GiKbBuffSecAppByUJEEMountIdxKey)schema.getGiKbBuffFactory().getFactorySecApp().newByUJEEMountIdxKey();
		keyUJEEMountIdx.setRequiredClusterId( existing.getRequiredClusterId() );
		keyUJEEMountIdx.setRequiredJEEMountName( existing.getRequiredJEEMountName() );

		// Validate reverse foreign keys

		// Delete is valid
		Map< GiKbBuffSecAppPKey, GiKbBuffSecApp > subdict;

		dictByPKey.remove( pkey );

		subdict = dictByClusterIdx.get( keyClusterIdx );
		subdict.remove( pkey );

		dictByUJEEMountIdx.remove( keyUJEEMountIdx );

	}
	@Override
	public void deleteSecAppByIdIdx( IGiKbAuthorization Authorization,
		long ClusterId,
		int SecAppId )
	{
		GiKbBuffSecAppPKey key = (GiKbBuffSecAppPKey)(schema.getGiKbBuffFactory().getFactorySecApp().newPKey());
		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecAppId( SecAppId );
		deleteSecAppByIdIdx( Authorization, key );
	}

	@Override
	public void deleteSecAppByIdIdx( IGiKbAuthorization Authorization,
		IGiKbSecAppPKey PKey )
	{
		GiKbBuffSecAppPKey key = (GiKbBuffSecAppPKey)(schema.getGiKbBuffFactory().getFactorySecApp().newPKey());
		key.setRequiredClusterId( PKey.getRequiredClusterId() );
		key.setRequiredSecAppId( PKey.getRequiredSecAppId() );
		GiKbBuffSecAppPKey argKey = key;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		GiKbBuffSecApp cur;
		LinkedList<GiKbBuffSecApp> matchSet = new LinkedList<GiKbBuffSecApp>();
		Iterator<GiKbBuffSecApp> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffSecApp> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffSecApp)(schema.getTableSecApp().readDerivedByIdIdx( Authorization,
				cur.getRequiredClusterId(),
				cur.getRequiredSecAppId() ));
			deleteSecApp( Authorization, cur );
		}
	}

	@Override
	public void deleteSecAppByClusterIdx( IGiKbAuthorization Authorization,
		long argClusterId )
	{
		GiKbBuffSecAppByClusterIdxKey key = (GiKbBuffSecAppByClusterIdxKey)schema.getGiKbBuffFactory().getFactorySecApp().newByClusterIdxKey();
		key.setRequiredClusterId( argClusterId );
		deleteSecAppByClusterIdx( Authorization, key );
	}

	@Override
	public void deleteSecAppByClusterIdx( IGiKbAuthorization Authorization,
		IGiKbSecAppByClusterIdxKey argKey )
	{
		GiKbBuffSecApp cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffSecApp> matchSet = new LinkedList<GiKbBuffSecApp>();
		Iterator<GiKbBuffSecApp> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffSecApp> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffSecApp)(schema.getTableSecApp().readDerivedByIdIdx( Authorization,
				cur.getRequiredClusterId(),
				cur.getRequiredSecAppId() ));
			deleteSecApp( Authorization, cur );
		}
	}

	@Override
	public void deleteSecAppByUJEEMountIdx( IGiKbAuthorization Authorization,
		long argClusterId,
		String argJEEMountName )
	{
		GiKbBuffSecAppByUJEEMountIdxKey key = (GiKbBuffSecAppByUJEEMountIdxKey)schema.getGiKbBuffFactory().getFactorySecApp().newByUJEEMountIdxKey();
		key.setRequiredClusterId( argClusterId );
		key.setRequiredJEEMountName( argJEEMountName );
		deleteSecAppByUJEEMountIdx( Authorization, key );
	}

	@Override
	public void deleteSecAppByUJEEMountIdx( IGiKbAuthorization Authorization,
		IGiKbSecAppByUJEEMountIdxKey argKey )
	{
		GiKbBuffSecApp cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffSecApp> matchSet = new LinkedList<GiKbBuffSecApp>();
		Iterator<GiKbBuffSecApp> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffSecApp> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffSecApp)(schema.getTableSecApp().readDerivedByIdIdx( Authorization,
				cur.getRequiredClusterId(),
				cur.getRequiredSecAppId() ));
			deleteSecApp( Authorization, cur );
		}
	}
}
