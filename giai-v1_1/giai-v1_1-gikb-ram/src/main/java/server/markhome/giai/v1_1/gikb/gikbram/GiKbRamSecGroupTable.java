
// Description: Java 25 in-memory RAM DbIO implementation for SecGroup.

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
 *	GiKbRamSecGroupTable in-memory RAM DbIO implementation
 *	for SecGroup.
 */
public class GiKbRamSecGroupTable
	implements IGiKbSecGroupTable
{
	private IGiKbSchema schema;
	private Map< IGiKbSecGroupPKey,
				GiKbBuffSecGroup > dictByPKey
		= new HashMap< IGiKbSecGroupPKey,
				GiKbBuffSecGroup >();
	private Map< GiKbBuffSecGroupByClusterIdxKey,
				Map< GiKbBuffSecGroupPKey,
					GiKbBuffSecGroup >> dictByClusterIdx
		= new HashMap< GiKbBuffSecGroupByClusterIdxKey,
				Map< GiKbBuffSecGroupPKey,
					GiKbBuffSecGroup >>();
	private Map< GiKbBuffSecGroupByClusterVisIdxKey,
				Map< GiKbBuffSecGroupPKey,
					GiKbBuffSecGroup >> dictByClusterVisIdx
		= new HashMap< GiKbBuffSecGroupByClusterVisIdxKey,
				Map< GiKbBuffSecGroupPKey,
					GiKbBuffSecGroup >>();
	private Map< GiKbBuffSecGroupByUNameIdxKey,
			GiKbBuffSecGroup > dictByUNameIdx
		= new HashMap< GiKbBuffSecGroupByUNameIdxKey,
			GiKbBuffSecGroup >();

	public GiKbRamSecGroupTable( IGiKbSchema argSchema ) {
		schema = argSchema;
	}

	public GiKbBuffSecGroup ensureRec(IGiKbSecGroup rec) {
		return (((GiKbBuffSecGroupFactoryService)(schema.getGiKbBuffFactory().getFactorySecGroup())).ensureRec(rec));
	}

	@Override
	public IGiKbSecGroup createSecGroup( IGiKbAuthorization Authorization,
		IGiKbSecGroup iBuff )
	{
		final String S_ProcName = "createSecGroup";
		
		GiKbBuffSecGroup Buff = (GiKbBuffSecGroup)ensureRec(iBuff);
		GiKbBuffSecGroupPKey pkey = (GiKbBuffSecGroupPKey)(schema.getGiKbBuffFactory().getFactorySecGroup().newPKey());
		pkey.setRequiredClusterId(Buff.getRequiredClusterId());
		pkey.setRequiredClusterId( Buff.getRequiredClusterId() );
		pkey.setRequiredSecGroupId( schema.nextSecGroupIdGen() );
		Buff.setRequiredContainerCluster( pkey.getRequiredClusterId() );
		Buff.setRequiredClusterId( pkey.getRequiredClusterId() );
		Buff.setRequiredSecGroupId( pkey.getRequiredSecGroupId() );
		GiKbBuffSecGroupByClusterIdxKey keyClusterIdx = (GiKbBuffSecGroupByClusterIdxKey)schema.getGiKbBuffFactory().getFactorySecGroup().newByClusterIdxKey();
		keyClusterIdx.setRequiredClusterId( Buff.getRequiredClusterId() );

		GiKbBuffSecGroupByClusterVisIdxKey keyClusterVisIdx = (GiKbBuffSecGroupByClusterVisIdxKey)schema.getGiKbBuffFactory().getFactorySecGroup().newByClusterVisIdxKey();
		keyClusterVisIdx.setRequiredClusterId( Buff.getRequiredClusterId() );
		keyClusterVisIdx.setRequiredIsVisible( Buff.getRequiredIsVisible() );

		GiKbBuffSecGroupByUNameIdxKey keyUNameIdx = (GiKbBuffSecGroupByUNameIdxKey)schema.getGiKbBuffFactory().getFactorySecGroup().newByUNameIdxKey();
		keyUNameIdx.setRequiredClusterId( Buff.getRequiredClusterId() );
		keyUNameIdx.setRequiredName( Buff.getRequiredName() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		if( dictByUNameIdx.containsKey( keyUNameIdx ) ) {
			throw new CFUniqueIndexViolationException( getClass(),
				S_ProcName,
				"SecGroupUNameIdx",
				"SecGroupUNameIdx",
				keyUNameIdx );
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
						"SecGroupCluster",
						"SecGroupCluster",
						"Cluster",
						"Cluster",
						null );
				}
			}
		}

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		Map< GiKbBuffSecGroupPKey, GiKbBuffSecGroup > subdictClusterIdx;
		if( dictByClusterIdx.containsKey( keyClusterIdx ) ) {
			subdictClusterIdx = dictByClusterIdx.get( keyClusterIdx );
		}
		else {
			subdictClusterIdx = new HashMap< GiKbBuffSecGroupPKey, GiKbBuffSecGroup >();
			dictByClusterIdx.put( keyClusterIdx, subdictClusterIdx );
		}
		subdictClusterIdx.put( pkey, Buff );

		Map< GiKbBuffSecGroupPKey, GiKbBuffSecGroup > subdictClusterVisIdx;
		if( dictByClusterVisIdx.containsKey( keyClusterVisIdx ) ) {
			subdictClusterVisIdx = dictByClusterVisIdx.get( keyClusterVisIdx );
		}
		else {
			subdictClusterVisIdx = new HashMap< GiKbBuffSecGroupPKey, GiKbBuffSecGroup >();
			dictByClusterVisIdx.put( keyClusterVisIdx, subdictClusterVisIdx );
		}
		subdictClusterVisIdx.put( pkey, Buff );

		dictByUNameIdx.put( keyUNameIdx, Buff );

		if (Buff == null) {
			return( null );
		}
		else {
			int classCode = Buff.getClassCode();
			if (classCode == IGiKbSecGroup.CLASS_CODE) {
				GiKbBuffSecGroup retbuff = ((GiKbBuffSecGroup)(schema.getGiKbBuffFactory().getFactorySecGroup().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public IGiKbSecGroup readDerived( IGiKbAuthorization Authorization,
		long ClusterId,
		int SecGroupId )
	{
		{	$implCommaIJavaOptAtomType$ testClusterId = ClusterId;
			if (testClusterId == null) {
				return( null );
			}
		}
		{	$implCommaIJavaOptAtomType$ testSecGroupId = SecGroupId;
			if (testSecGroupId == null) {
				return( null );
			}
		}
		GiKbBuffSecGroupPKey key = (GiKbBuffSecGroupPKey)(schema.getGiKbBuffFactory().getFactorySecGroup().newPKey());
		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecGroupId( SecGroupId );
		return( readDerived( Authorization, key ) );
	}

	public IGiKbSecGroup readDerived( IGiKbAuthorization Authorization,
		IGiKbSecGroupPKey PKey )
	{
		final String S_ProcName = "GiKbRamSecGroup.readDerived";
		GiKbBuffSecGroupPKey key = (GiKbBuffSecGroupPKey)(schema.getGiKbBuffFactory().getFactorySecGroup().newPKey());
		key.setRequiredClusterId( PKey.getRequiredClusterId() );
		key.setRequiredSecGroupId( PKey.getRequiredSecGroupId() );
		IGiKbSecGroup buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbSecGroup lockDerived( IGiKbAuthorization Authorization,
		IGiKbSecGroupPKey PKey )
	{
		final String S_ProcName = "GiKbRamSecGroup.lockDerived";
		GiKbBuffSecGroupPKey key = (GiKbBuffSecGroupPKey)(schema.getGiKbBuffFactory().getFactorySecGroup().newPKey());
		key.setRequiredClusterId( PKey.getRequiredClusterId() );
		key.setRequiredSecGroupId( PKey.getRequiredSecGroupId() );
		IGiKbSecGroup buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbSecGroup[] readAllDerived( IGiKbAuthorization Authorization ) {
		final String S_ProcName = "GiKbRamSecGroup.readAllDerived";
		IGiKbSecGroup[] retList = new IGiKbSecGroup[ dictByPKey.values().size() ];
		Iterator< GiKbBuffSecGroup > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public IGiKbSecGroup[] readDerivedByClusterIdx( IGiKbAuthorization Authorization,
		long ClusterId )
	{
		final String S_ProcName = "GiKbRamSecGroup.readDerivedByClusterIdx";
		GiKbBuffSecGroupByClusterIdxKey key = (GiKbBuffSecGroupByClusterIdxKey)schema.getGiKbBuffFactory().getFactorySecGroup().newByClusterIdxKey();

		key.setRequiredClusterId( ClusterId );
		IGiKbSecGroup[] recArray;
		if( dictByClusterIdx.containsKey( key ) ) {
			Map< GiKbBuffSecGroupPKey, GiKbBuffSecGroup > subdictClusterIdx
				= dictByClusterIdx.get( key );
			recArray = new IGiKbSecGroup[ subdictClusterIdx.size() ];
			Iterator< GiKbBuffSecGroup > iter = subdictClusterIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffSecGroupPKey, GiKbBuffSecGroup > subdictClusterIdx
				= new HashMap< GiKbBuffSecGroupPKey, GiKbBuffSecGroup >();
			dictByClusterIdx.put( key, subdictClusterIdx );
			recArray = new IGiKbSecGroup[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbSecGroup[] readDerivedByClusterVisIdx( IGiKbAuthorization Authorization,
		long ClusterId,
		boolean IsVisible )
	{
		final String S_ProcName = "GiKbRamSecGroup.readDerivedByClusterVisIdx";
		GiKbBuffSecGroupByClusterVisIdxKey key = (GiKbBuffSecGroupByClusterVisIdxKey)schema.getGiKbBuffFactory().getFactorySecGroup().newByClusterVisIdxKey();

		key.setRequiredClusterId( ClusterId );
		key.setRequiredIsVisible( IsVisible );
		IGiKbSecGroup[] recArray;
		if( dictByClusterVisIdx.containsKey( key ) ) {
			Map< GiKbBuffSecGroupPKey, GiKbBuffSecGroup > subdictClusterVisIdx
				= dictByClusterVisIdx.get( key );
			recArray = new IGiKbSecGroup[ subdictClusterVisIdx.size() ];
			Iterator< GiKbBuffSecGroup > iter = subdictClusterVisIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffSecGroupPKey, GiKbBuffSecGroup > subdictClusterVisIdx
				= new HashMap< GiKbBuffSecGroupPKey, GiKbBuffSecGroup >();
			dictByClusterVisIdx.put( key, subdictClusterVisIdx );
			recArray = new IGiKbSecGroup[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbSecGroup readDerivedByUNameIdx( IGiKbAuthorization Authorization,
		long ClusterId,
		String Name )
	{
		final String S_ProcName = "GiKbRamSecGroup.readDerivedByUNameIdx";
		GiKbBuffSecGroupByUNameIdxKey key = (GiKbBuffSecGroupByUNameIdxKey)schema.getGiKbBuffFactory().getFactorySecGroup().newByUNameIdxKey();

		key.setRequiredClusterId( ClusterId );
		key.setRequiredName( Name );
		IGiKbSecGroup buff;
		if( dictByUNameIdx.containsKey( key ) ) {
			buff = dictByUNameIdx.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbSecGroup readDerivedByIdIdx( IGiKbAuthorization Authorization,
		long ClusterId,
		int SecGroupId )
	{
		final String S_ProcName = "GiKbRamSecGroup.readDerivedByIdIdx() ";
		GiKbBuffSecGroupPKey key = (GiKbBuffSecGroupPKey)(schema.getGiKbBuffFactory().getFactorySecGroup().newPKey());
		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecGroupId( SecGroupId );
		IGiKbSecGroup buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbSecGroup readRec( IGiKbAuthorization Authorization,
		long ClusterId,
		int SecGroupId )
	{
		GiKbBuffSecGroupPKey key = (GiKbBuffSecGroupPKey)(schema.getGiKbBuffFactory().getFactorySecGroup().newPKey());
		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecGroupId( SecGroupId );
		return( readRec( Authorization, key ) );
	}

	@Override
	public IGiKbSecGroup readRec( IGiKbAuthorization Authorization,
		IGiKbSecGroupPKey PKey )
	{
		final String S_ProcName = "GiKbRamSecGroup.readRec";
		IGiKbSecGroup buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbSecGroup.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbSecGroup lockRec( IGiKbAuthorization Authorization,
		IGiKbSecGroupPKey PKey )
	{
		final String S_ProcName = "lockRec";
		IGiKbSecGroup buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbSecGroup.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbSecGroup[] readAllRec( IGiKbAuthorization Authorization )
	{
		final String S_ProcName = "GiKbRamSecGroup.readAllRec";
		IGiKbSecGroup buff;
		ArrayList<IGiKbSecGroup> filteredList = new ArrayList<IGiKbSecGroup>();
		IGiKbSecGroup[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbSecGroup.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new IGiKbSecGroup[0] ) );
	}

	@Override
	public IGiKbSecGroup readRecByIdIdx( IGiKbAuthorization Authorization,
		long ClusterId,
		int SecGroupId )
	{
		final String S_ProcName = "GiKbRamSecGroup.readRecByIdIdx() ";
		IGiKbSecGroup buff = readDerivedByIdIdx( Authorization,
			ClusterId,
			SecGroupId );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbSecGroup.CLASS_CODE ) ) {
			return( (IGiKbSecGroup)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbSecGroup[] readRecByClusterIdx( IGiKbAuthorization Authorization,
		long ClusterId )
	{
		final String S_ProcName = "GiKbRamSecGroup.readRecByClusterIdx() ";
		IGiKbSecGroup buff;
		ArrayList<IGiKbSecGroup> filteredList = new ArrayList<IGiKbSecGroup>();
		IGiKbSecGroup[] buffList = readDerivedByClusterIdx( Authorization,
			ClusterId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbSecGroup.CLASS_CODE ) ) {
				filteredList.add( (IGiKbSecGroup)buff );
			}
		}
		return( filteredList.toArray( new IGiKbSecGroup[0] ) );
	}

	@Override
	public IGiKbSecGroup[] readRecByClusterVisIdx( IGiKbAuthorization Authorization,
		long ClusterId,
		boolean IsVisible )
	{
		final String S_ProcName = "GiKbRamSecGroup.readRecByClusterVisIdx() ";
		IGiKbSecGroup buff;
		ArrayList<IGiKbSecGroup> filteredList = new ArrayList<IGiKbSecGroup>();
		IGiKbSecGroup[] buffList = readDerivedByClusterVisIdx( Authorization,
			ClusterId,
			IsVisible );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbSecGroup.CLASS_CODE ) ) {
				filteredList.add( (IGiKbSecGroup)buff );
			}
		}
		return( filteredList.toArray( new IGiKbSecGroup[0] ) );
	}

	@Override
	public IGiKbSecGroup readRecByUNameIdx( IGiKbAuthorization Authorization,
		long ClusterId,
		String Name )
	{
		final String S_ProcName = "GiKbRamSecGroup.readRecByUNameIdx() ";
		IGiKbSecGroup buff = readDerivedByUNameIdx( Authorization,
			ClusterId,
			Name );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbSecGroup.CLASS_CODE ) ) {
			return( (IGiKbSecGroup)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbSecGroup updateSecGroup( IGiKbAuthorization Authorization,
		IGiKbSecGroup iBuff )
	{
		GiKbBuffSecGroup Buff = (GiKbBuffSecGroup)ensureRec(iBuff);
		GiKbBuffSecGroupPKey pkey = (GiKbBuffSecGroupPKey)(schema.getGiKbBuffFactory().getFactorySecGroup().newPKey());
		pkey = (GiKbBuffSecGroupPKey)Buff.getPKey();
		GiKbBuffSecGroup existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updateSecGroup",
				"Existing record not found",
				"Existing record not found",
				"SecGroup",
				"SecGroup",
				pkey );
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() ) {
			throw new CFCollisionDetectedException( getClass(),
				"updateSecGroup",
				pkey );
		}
		Buff.setRequiredRevision( Buff.getRequiredRevision() + 1 );
		GiKbBuffSecGroupByClusterIdxKey existingKeyClusterIdx = (GiKbBuffSecGroupByClusterIdxKey)schema.getGiKbBuffFactory().getFactorySecGroup().newByClusterIdxKey();
		existingKeyClusterIdx.setRequiredClusterId( existing.getRequiredClusterId() );

		GiKbBuffSecGroupByClusterIdxKey newKeyClusterIdx = (GiKbBuffSecGroupByClusterIdxKey)schema.getGiKbBuffFactory().getFactorySecGroup().newByClusterIdxKey();
		newKeyClusterIdx.setRequiredClusterId( Buff.getRequiredClusterId() );

		GiKbBuffSecGroupByClusterVisIdxKey existingKeyClusterVisIdx = (GiKbBuffSecGroupByClusterVisIdxKey)schema.getGiKbBuffFactory().getFactorySecGroup().newByClusterVisIdxKey();
		existingKeyClusterVisIdx.setRequiredClusterId( existing.getRequiredClusterId() );
		existingKeyClusterVisIdx.setRequiredIsVisible( existing.getRequiredIsVisible() );

		GiKbBuffSecGroupByClusterVisIdxKey newKeyClusterVisIdx = (GiKbBuffSecGroupByClusterVisIdxKey)schema.getGiKbBuffFactory().getFactorySecGroup().newByClusterVisIdxKey();
		newKeyClusterVisIdx.setRequiredClusterId( Buff.getRequiredClusterId() );
		newKeyClusterVisIdx.setRequiredIsVisible( Buff.getRequiredIsVisible() );

		GiKbBuffSecGroupByUNameIdxKey existingKeyUNameIdx = (GiKbBuffSecGroupByUNameIdxKey)schema.getGiKbBuffFactory().getFactorySecGroup().newByUNameIdxKey();
		existingKeyUNameIdx.setRequiredClusterId( existing.getRequiredClusterId() );
		existingKeyUNameIdx.setRequiredName( existing.getRequiredName() );

		GiKbBuffSecGroupByUNameIdxKey newKeyUNameIdx = (GiKbBuffSecGroupByUNameIdxKey)schema.getGiKbBuffFactory().getFactorySecGroup().newByUNameIdxKey();
		newKeyUNameIdx.setRequiredClusterId( Buff.getRequiredClusterId() );
		newKeyUNameIdx.setRequiredName( Buff.getRequiredName() );

		// Check unique indexes

		if( ! existingKeyUNameIdx.equals( newKeyUNameIdx ) ) {
			if( dictByUNameIdx.containsKey( newKeyUNameIdx ) ) {
				throw new CFUniqueIndexViolationException( getClass(),
					"updateSecGroup",
					"SecGroupUNameIdx",
					"SecGroupUNameIdx",
					newKeyUNameIdx );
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
						"updateSecGroup",
						"Container",
						"Container",
						"SecGroupCluster",
						"SecGroupCluster",
						"Cluster",
						"Cluster",
						null );
				}
			}
		}

		// Update is valid

		Map< GiKbBuffSecGroupPKey, GiKbBuffSecGroup > subdict;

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
			subdict = new HashMap< GiKbBuffSecGroupPKey, GiKbBuffSecGroup >();
			dictByClusterIdx.put( newKeyClusterIdx, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictByClusterVisIdx.get( existingKeyClusterVisIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByClusterVisIdx.containsKey( newKeyClusterVisIdx ) ) {
			subdict = dictByClusterVisIdx.get( newKeyClusterVisIdx );
		}
		else {
			subdict = new HashMap< GiKbBuffSecGroupPKey, GiKbBuffSecGroup >();
			dictByClusterVisIdx.put( newKeyClusterVisIdx, subdict );
		}
		subdict.put( pkey, Buff );

		dictByUNameIdx.remove( existingKeyUNameIdx );
		dictByUNameIdx.put( newKeyUNameIdx, Buff );

		return(Buff);
	}

	@Override
	public void deleteSecGroup( IGiKbAuthorization Authorization,
		IGiKbSecGroup iBuff )
	{
		final String S_ProcName = "GiKbRamSecGroupTable.deleteSecGroup() ";
		GiKbBuffSecGroup Buff = (GiKbBuffSecGroup)ensureRec(iBuff);
		int classCode;
		GiKbBuffSecGroupPKey pkey = (GiKbBuffSecGroupPKey)(Buff.getPKey());
		GiKbBuffSecGroup existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deleteSecGroup",
				pkey );
		}
					schema.getTableSecGroupForm().deleteSecGroupFormByGroupIdx( Authorization,
						existing.getRequiredClusterId(),
						existing.getRequiredSecGroupId() );
					schema.getTableSecGrpInc().deleteSecGrpIncByIncludeIdx( Authorization,
						existing.getRequiredClusterId(),
						existing.getRequiredSecGroupId() );
					schema.getTableSecGrpMemb().deleteSecGrpMembByGroupIdx( Authorization,
						existing.getRequiredClusterId(),
						existing.getRequiredSecGroupId() );
					schema.getTableSecGrpInc().deleteSecGrpIncByGroupIdx( Authorization,
						existing.getRequiredClusterId(),
						existing.getRequiredSecGroupId() );
		GiKbBuffSecGroupByClusterIdxKey keyClusterIdx = (GiKbBuffSecGroupByClusterIdxKey)schema.getGiKbBuffFactory().getFactorySecGroup().newByClusterIdxKey();
		keyClusterIdx.setRequiredClusterId( existing.getRequiredClusterId() );

		GiKbBuffSecGroupByClusterVisIdxKey keyClusterVisIdx = (GiKbBuffSecGroupByClusterVisIdxKey)schema.getGiKbBuffFactory().getFactorySecGroup().newByClusterVisIdxKey();
		keyClusterVisIdx.setRequiredClusterId( existing.getRequiredClusterId() );
		keyClusterVisIdx.setRequiredIsVisible( existing.getRequiredIsVisible() );

		GiKbBuffSecGroupByUNameIdxKey keyUNameIdx = (GiKbBuffSecGroupByUNameIdxKey)schema.getGiKbBuffFactory().getFactorySecGroup().newByUNameIdxKey();
		keyUNameIdx.setRequiredClusterId( existing.getRequiredClusterId() );
		keyUNameIdx.setRequiredName( existing.getRequiredName() );

		// Validate reverse foreign keys

		// Delete is valid
		Map< GiKbBuffSecGroupPKey, GiKbBuffSecGroup > subdict;

		dictByPKey.remove( pkey );

		subdict = dictByClusterIdx.get( keyClusterIdx );
		subdict.remove( pkey );

		subdict = dictByClusterVisIdx.get( keyClusterVisIdx );
		subdict.remove( pkey );

		dictByUNameIdx.remove( keyUNameIdx );

	}
	@Override
	public void deleteSecGroupByIdIdx( IGiKbAuthorization Authorization,
		long ClusterId,
		int SecGroupId )
	{
		GiKbBuffSecGroupPKey key = (GiKbBuffSecGroupPKey)(schema.getGiKbBuffFactory().getFactorySecGroup().newPKey());
		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecGroupId( SecGroupId );
		deleteSecGroupByIdIdx( Authorization, key );
	}

	@Override
	public void deleteSecGroupByIdIdx( IGiKbAuthorization Authorization,
		IGiKbSecGroupPKey PKey )
	{
		GiKbBuffSecGroupPKey key = (GiKbBuffSecGroupPKey)(schema.getGiKbBuffFactory().getFactorySecGroup().newPKey());
		key.setRequiredClusterId( PKey.getRequiredClusterId() );
		key.setRequiredSecGroupId( PKey.getRequiredSecGroupId() );
		GiKbBuffSecGroupPKey argKey = key;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		GiKbBuffSecGroup cur;
		LinkedList<GiKbBuffSecGroup> matchSet = new LinkedList<GiKbBuffSecGroup>();
		Iterator<GiKbBuffSecGroup> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffSecGroup> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffSecGroup)(schema.getTableSecGroup().readDerivedByIdIdx( Authorization,
				cur.getRequiredClusterId(),
				cur.getRequiredSecGroupId() ));
			deleteSecGroup( Authorization, cur );
		}
	}

	@Override
	public void deleteSecGroupByClusterIdx( IGiKbAuthorization Authorization,
		long argClusterId )
	{
		GiKbBuffSecGroupByClusterIdxKey key = (GiKbBuffSecGroupByClusterIdxKey)schema.getGiKbBuffFactory().getFactorySecGroup().newByClusterIdxKey();
		key.setRequiredClusterId( argClusterId );
		deleteSecGroupByClusterIdx( Authorization, key );
	}

	@Override
	public void deleteSecGroupByClusterIdx( IGiKbAuthorization Authorization,
		IGiKbSecGroupByClusterIdxKey argKey )
	{
		GiKbBuffSecGroup cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffSecGroup> matchSet = new LinkedList<GiKbBuffSecGroup>();
		Iterator<GiKbBuffSecGroup> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffSecGroup> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffSecGroup)(schema.getTableSecGroup().readDerivedByIdIdx( Authorization,
				cur.getRequiredClusterId(),
				cur.getRequiredSecGroupId() ));
			deleteSecGroup( Authorization, cur );
		}
	}

	@Override
	public void deleteSecGroupByClusterVisIdx( IGiKbAuthorization Authorization,
		long argClusterId,
		boolean argIsVisible )
	{
		GiKbBuffSecGroupByClusterVisIdxKey key = (GiKbBuffSecGroupByClusterVisIdxKey)schema.getGiKbBuffFactory().getFactorySecGroup().newByClusterVisIdxKey();
		key.setRequiredClusterId( argClusterId );
		key.setRequiredIsVisible( argIsVisible );
		deleteSecGroupByClusterVisIdx( Authorization, key );
	}

	@Override
	public void deleteSecGroupByClusterVisIdx( IGiKbAuthorization Authorization,
		IGiKbSecGroupByClusterVisIdxKey argKey )
	{
		GiKbBuffSecGroup cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffSecGroup> matchSet = new LinkedList<GiKbBuffSecGroup>();
		Iterator<GiKbBuffSecGroup> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffSecGroup> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffSecGroup)(schema.getTableSecGroup().readDerivedByIdIdx( Authorization,
				cur.getRequiredClusterId(),
				cur.getRequiredSecGroupId() ));
			deleteSecGroup( Authorization, cur );
		}
	}

	@Override
	public void deleteSecGroupByUNameIdx( IGiKbAuthorization Authorization,
		long argClusterId,
		String argName )
	{
		GiKbBuffSecGroupByUNameIdxKey key = (GiKbBuffSecGroupByUNameIdxKey)schema.getGiKbBuffFactory().getFactorySecGroup().newByUNameIdxKey();
		key.setRequiredClusterId( argClusterId );
		key.setRequiredName( argName );
		deleteSecGroupByUNameIdx( Authorization, key );
	}

	@Override
	public void deleteSecGroupByUNameIdx( IGiKbAuthorization Authorization,
		IGiKbSecGroupByUNameIdxKey argKey )
	{
		GiKbBuffSecGroup cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffSecGroup> matchSet = new LinkedList<GiKbBuffSecGroup>();
		Iterator<GiKbBuffSecGroup> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffSecGroup> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffSecGroup)(schema.getTableSecGroup().readDerivedByIdIdx( Authorization,
				cur.getRequiredClusterId(),
				cur.getRequiredSecGroupId() ));
			deleteSecGroup( Authorization, cur );
		}
	}
}
