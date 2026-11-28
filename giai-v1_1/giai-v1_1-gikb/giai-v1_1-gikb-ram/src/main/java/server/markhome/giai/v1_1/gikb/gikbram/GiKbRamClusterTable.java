
// Description: Java 25 in-memory RAM DbIO implementation for Cluster.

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
 *	GiKbRamClusterTable in-memory RAM DbIO implementation
 *	for Cluster.
 */
public class GiKbRamClusterTable
	implements IGiKbClusterTable
{
	private IGiKbSchema schema;
	private Map< $implCommaIJavaOptAtomType$,
				GiKbBuffCluster > dictByPKey
		= new HashMap< $implCommaIJavaOptAtomType$,
				GiKbBuffCluster >();
	private Map< GiKbBuffClusterByUDomNameIdxKey,
			GiKbBuffCluster > dictByUDomNameIdx
		= new HashMap< GiKbBuffClusterByUDomNameIdxKey,
			GiKbBuffCluster >();
	private Map< GiKbBuffClusterByUDescrIdxKey,
			GiKbBuffCluster > dictByUDescrIdx
		= new HashMap< GiKbBuffClusterByUDescrIdxKey,
			GiKbBuffCluster >();

	public GiKbRamClusterTable( IGiKbSchema argSchema ) {
		schema = argSchema;
	}

	public GiKbBuffCluster ensureRec(IGiKbCluster rec) {
		return (((GiKbBuffClusterFactoryService)(schema.getGiKbBuffFactory().getFactoryCluster())).ensureRec(rec));
	}

	@Override
	public IGiKbCluster createCluster( IGiKbAuthorization Authorization,
		IGiKbCluster iBuff )
	{
		final String S_ProcName = "createCluster";
		
		GiKbBuffCluster Buff = (GiKbBuffCluster)ensureRec(iBuff);
		$implCommaIJavaOptAtomType$ pkey;
		pkey = schema.nextClusterIdGen();
		Buff.setRequiredId( pkey );
		GiKbBuffClusterByUDomNameIdxKey keyUDomNameIdx = (GiKbBuffClusterByUDomNameIdxKey)schema.getGiKbBuffFactory().getFactoryCluster().newByUDomNameIdxKey();
		keyUDomNameIdx.setRequiredFullDomName( Buff.getRequiredFullDomName() );

		GiKbBuffClusterByUDescrIdxKey keyUDescrIdx = (GiKbBuffClusterByUDescrIdxKey)schema.getGiKbBuffFactory().getFactoryCluster().newByUDescrIdxKey();
		keyUDescrIdx.setRequiredDescription( Buff.getRequiredDescription() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		if( dictByUDomNameIdx.containsKey( keyUDomNameIdx ) ) {
			throw new CFUniqueIndexViolationException( getClass(),
				S_ProcName,
				"ClusterUDomNameIdx",
				"ClusterUDomNameIdx",
				keyUDomNameIdx );
		}

		if( dictByUDescrIdx.containsKey( keyUDescrIdx ) ) {
			throw new CFUniqueIndexViolationException( getClass(),
				S_ProcName,
				"ClusterUDescrNameIdx",
				"ClusterUDescrNameIdx",
				keyUDescrIdx );
		}

		// Validate foreign keys

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		dictByUDomNameIdx.put( keyUDomNameIdx, Buff );

		dictByUDescrIdx.put( keyUDescrIdx, Buff );

		if (Buff == null) {
			return( null );
		}
		else {
			int classCode = Buff.getClassCode();
			if (classCode == IGiKbCluster.CLASS_CODE) {
				GiKbBuffCluster retbuff = ((GiKbBuffCluster)(schema.getGiKbBuffFactory().getFactoryCluster().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public IGiKbCluster readDerived( IGiKbAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "GiKbRamCluster.readDerived";
		IGiKbCluster buff;
		if( PKey == null ) {
			return( null );
		}
		if( dictByPKey.containsKey( PKey ) ) {
			buff = dictByPKey.get( PKey );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbCluster lockDerived( IGiKbAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "GiKbRamCluster.lockDerived";
		IGiKbCluster buff;
		if( dictByPKey.containsKey( PKey ) ) {
			buff = dictByPKey.get( PKey );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbCluster[] readAllDerived( IGiKbAuthorization Authorization ) {
		final String S_ProcName = "GiKbRamCluster.readAllDerived";
		IGiKbCluster[] retList = new IGiKbCluster[ dictByPKey.values().size() ];
		Iterator< GiKbBuffCluster > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public IGiKbCluster readDerivedByUDomNameIdx( IGiKbAuthorization Authorization,
		String FullDomName )
	{
		final String S_ProcName = "GiKbRamCluster.readDerivedByUDomNameIdx";
		GiKbBuffClusterByUDomNameIdxKey key = (GiKbBuffClusterByUDomNameIdxKey)schema.getGiKbBuffFactory().getFactoryCluster().newByUDomNameIdxKey();

		key.setRequiredFullDomName( FullDomName );
		IGiKbCluster buff;
		if( dictByUDomNameIdx.containsKey( key ) ) {
			buff = dictByUDomNameIdx.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbCluster readDerivedByUDescrIdx( IGiKbAuthorization Authorization,
		String Description )
	{
		final String S_ProcName = "GiKbRamCluster.readDerivedByUDescrIdx";
		GiKbBuffClusterByUDescrIdxKey key = (GiKbBuffClusterByUDescrIdxKey)schema.getGiKbBuffFactory().getFactoryCluster().newByUDescrIdxKey();

		key.setRequiredDescription( Description );
		IGiKbCluster buff;
		if( dictByUDescrIdx.containsKey( key ) ) {
			buff = dictByUDescrIdx.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbCluster readDerivedByIdIdx( IGiKbAuthorization Authorization,
		long Id )
	{
		final String S_ProcName = "GiKbRamCluster.readDerivedByIdIdx() ";
		IGiKbCluster buff;
		if( dictByPKey.containsKey( Id ) ) {
			buff = dictByPKey.get( Id );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbCluster readRec( IGiKbAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "GiKbRamCluster.readRec";
		IGiKbCluster buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbCluster.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbCluster lockRec( IGiKbAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "lockRec";
		IGiKbCluster buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbCluster.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbCluster[] readAllRec( IGiKbAuthorization Authorization )
	{
		final String S_ProcName = "GiKbRamCluster.readAllRec";
		IGiKbCluster buff;
		ArrayList<IGiKbCluster> filteredList = new ArrayList<IGiKbCluster>();
		IGiKbCluster[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbCluster.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new IGiKbCluster[0] ) );
	}

	@Override
	public IGiKbCluster readRecByIdIdx( IGiKbAuthorization Authorization,
		long Id )
	{
		final String S_ProcName = "GiKbRamCluster.readRecByIdIdx() ";
		IGiKbCluster buff = readDerivedByIdIdx( Authorization,
			Id );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbCluster.CLASS_CODE ) ) {
			return( (IGiKbCluster)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbCluster readRecByUDomNameIdx( IGiKbAuthorization Authorization,
		String FullDomName )
	{
		final String S_ProcName = "GiKbRamCluster.readRecByUDomNameIdx() ";
		IGiKbCluster buff = readDerivedByUDomNameIdx( Authorization,
			FullDomName );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbCluster.CLASS_CODE ) ) {
			return( (IGiKbCluster)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbCluster readRecByUDescrIdx( IGiKbAuthorization Authorization,
		String Description )
	{
		final String S_ProcName = "GiKbRamCluster.readRecByUDescrIdx() ";
		IGiKbCluster buff = readDerivedByUDescrIdx( Authorization,
			Description );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbCluster.CLASS_CODE ) ) {
			return( (IGiKbCluster)buff );
		}
		else {
			return( null );
		}
	}

	public IGiKbCluster updateCluster( IGiKbAuthorization Authorization,
		IGiKbCluster iBuff )
	{
		GiKbBuffCluster Buff = (GiKbBuffCluster)ensureRec(iBuff);
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)Buff.getPKey();
		GiKbBuffCluster existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updateCluster",
				"Existing record not found",
				"Existing record not found",
				"Cluster",
				"Cluster",
				pkey );
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() ) {
			throw new CFCollisionDetectedException( getClass(),
				"updateCluster",
				pkey );
		}
		Buff.setRequiredRevision( Buff.getRequiredRevision() + 1 );
		GiKbBuffClusterByUDomNameIdxKey existingKeyUDomNameIdx = (GiKbBuffClusterByUDomNameIdxKey)schema.getGiKbBuffFactory().getFactoryCluster().newByUDomNameIdxKey();
		existingKeyUDomNameIdx.setRequiredFullDomName( existing.getRequiredFullDomName() );

		GiKbBuffClusterByUDomNameIdxKey newKeyUDomNameIdx = (GiKbBuffClusterByUDomNameIdxKey)schema.getGiKbBuffFactory().getFactoryCluster().newByUDomNameIdxKey();
		newKeyUDomNameIdx.setRequiredFullDomName( Buff.getRequiredFullDomName() );

		GiKbBuffClusterByUDescrIdxKey existingKeyUDescrIdx = (GiKbBuffClusterByUDescrIdxKey)schema.getGiKbBuffFactory().getFactoryCluster().newByUDescrIdxKey();
		existingKeyUDescrIdx.setRequiredDescription( existing.getRequiredDescription() );

		GiKbBuffClusterByUDescrIdxKey newKeyUDescrIdx = (GiKbBuffClusterByUDescrIdxKey)schema.getGiKbBuffFactory().getFactoryCluster().newByUDescrIdxKey();
		newKeyUDescrIdx.setRequiredDescription( Buff.getRequiredDescription() );

		// Check unique indexes

		if( ! existingKeyUDomNameIdx.equals( newKeyUDomNameIdx ) ) {
			if( dictByUDomNameIdx.containsKey( newKeyUDomNameIdx ) ) {
				throw new CFUniqueIndexViolationException( getClass(),
					"updateCluster",
					"ClusterUDomNameIdx",
					"ClusterUDomNameIdx",
					newKeyUDomNameIdx );
			}
		}

		if( ! existingKeyUDescrIdx.equals( newKeyUDescrIdx ) ) {
			if( dictByUDescrIdx.containsKey( newKeyUDescrIdx ) ) {
				throw new CFUniqueIndexViolationException( getClass(),
					"updateCluster",
					"ClusterUDescrNameIdx",
					"ClusterUDescrNameIdx",
					newKeyUDescrIdx );
			}
		}

		// Validate foreign keys

		// Update is valid

		Map< $implCommaIJavaOptAtomType$, GiKbBuffCluster > subdict;

		dictByPKey.remove( pkey );
		dictByPKey.put( pkey, Buff );

		dictByUDomNameIdx.remove( existingKeyUDomNameIdx );
		dictByUDomNameIdx.put( newKeyUDomNameIdx, Buff );

		dictByUDescrIdx.remove( existingKeyUDescrIdx );
		dictByUDescrIdx.put( newKeyUDescrIdx, Buff );

		return(Buff);
	}

	@Override
	public void deleteCluster( IGiKbAuthorization Authorization,
		IGiKbCluster iBuff )
	{
		final String S_ProcName = "GiKbRamClusterTable.deleteCluster() ";
		GiKbBuffCluster Buff = (GiKbBuffCluster)ensureRec(iBuff);
		int classCode;
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)(Buff.getPKey());
		GiKbBuffCluster existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deleteCluster",
				pkey );
		}
		GiKbBuffSecGroup buffDelSecGroupForms;
		IGiKbSecGroup arrDelSecGroupForms[] = schema.getTableSecGroup().readDerivedByClusterIdx( Authorization,
			existing.getRequiredId() );
		for( int idxDelSecGroupForms = 0; idxDelSecGroupForms < arrDelSecGroupForms.length; idxDelSecGroupForms++ ) {
			buffDelSecGroupForms = (GiKbBuffSecGroup)(arrDelSecGroupForms[idxDelSecGroupForms]);
					schema.getTableSecGroupForm().deleteSecGroupFormByGroupIdx( Authorization,
						buffDelSecGroupForms.getRequiredClusterId(),
						buffDelSecGroupForms.getRequiredSecGroupId() );
		}
		GiKbBuffSecGroup buffDelSecGrpIncByGroup;
		IGiKbSecGroup arrDelSecGrpIncByGroup[] = schema.getTableSecGroup().readDerivedByClusterIdx( Authorization,
			existing.getRequiredId() );
		for( int idxDelSecGrpIncByGroup = 0; idxDelSecGrpIncByGroup < arrDelSecGrpIncByGroup.length; idxDelSecGrpIncByGroup++ ) {
			buffDelSecGrpIncByGroup = (GiKbBuffSecGroup)(arrDelSecGrpIncByGroup[idxDelSecGrpIncByGroup]);
					schema.getTableSecGrpInc().deleteSecGrpIncByIncludeIdx( Authorization,
						buffDelSecGrpIncByGroup.getRequiredClusterId(),
						buffDelSecGrpIncByGroup.getRequiredSecGroupId() );
		}
		GiKbBuffSecGroup buffDelSecGrpMembs;
		IGiKbSecGroup arrDelSecGrpMembs[] = schema.getTableSecGroup().readDerivedByClusterIdx( Authorization,
			existing.getRequiredId() );
		for( int idxDelSecGrpMembs = 0; idxDelSecGrpMembs < arrDelSecGrpMembs.length; idxDelSecGrpMembs++ ) {
			buffDelSecGrpMembs = (GiKbBuffSecGroup)(arrDelSecGrpMembs[idxDelSecGrpMembs]);
					schema.getTableSecGrpMemb().deleteSecGrpMembByGroupIdx( Authorization,
						buffDelSecGrpMembs.getRequiredClusterId(),
						buffDelSecGrpMembs.getRequiredSecGroupId() );
		}
		GiKbBuffSecGroup buffDelSecGrpIncs;
		IGiKbSecGroup arrDelSecGrpIncs[] = schema.getTableSecGroup().readDerivedByClusterIdx( Authorization,
			existing.getRequiredId() );
		for( int idxDelSecGrpIncs = 0; idxDelSecGrpIncs < arrDelSecGrpIncs.length; idxDelSecGrpIncs++ ) {
			buffDelSecGrpIncs = (GiKbBuffSecGroup)(arrDelSecGrpIncs[idxDelSecGrpIncs]);
					schema.getTableSecGrpInc().deleteSecGrpIncByGroupIdx( Authorization,
						buffDelSecGrpIncs.getRequiredClusterId(),
						buffDelSecGrpIncs.getRequiredSecGroupId() );
		}
					schema.getTableSecGroup().deleteSecGroupByClusterIdx( Authorization,
						existing.getRequiredId() );
		GiKbBuffSecApp buffDelSecAppForms;
		IGiKbSecApp arrDelSecAppForms[] = schema.getTableSecApp().readDerivedByClusterIdx( Authorization,
			existing.getRequiredId() );
		for( int idxDelSecAppForms = 0; idxDelSecAppForms < arrDelSecAppForms.length; idxDelSecAppForms++ ) {
			buffDelSecAppForms = (GiKbBuffSecApp)(arrDelSecAppForms[idxDelSecAppForms]);
					schema.getTableSecForm().deleteSecFormBySecAppIdx( Authorization,
						buffDelSecAppForms.getRequiredClusterId(),
						buffDelSecAppForms.getRequiredSecAppId() );
		}
					schema.getTableSecApp().deleteSecAppByClusterIdx( Authorization,
						existing.getRequiredId() );
					schema.getTableTenant().deleteTenantByClusterIdx( Authorization,
						existing.getRequiredId() );
					schema.getTableHostNode().deleteHostNodeByClusterIdx( Authorization,
						existing.getRequiredId() );
		GiKbBuffClusterByUDomNameIdxKey keyUDomNameIdx = (GiKbBuffClusterByUDomNameIdxKey)schema.getGiKbBuffFactory().getFactoryCluster().newByUDomNameIdxKey();
		keyUDomNameIdx.setRequiredFullDomName( existing.getRequiredFullDomName() );

		GiKbBuffClusterByUDescrIdxKey keyUDescrIdx = (GiKbBuffClusterByUDescrIdxKey)schema.getGiKbBuffFactory().getFactoryCluster().newByUDescrIdxKey();
		keyUDescrIdx.setRequiredDescription( existing.getRequiredDescription() );

		// Validate reverse foreign keys

		// Delete is valid
		Map< $implCommaIJavaOptAtomType$, GiKbBuffCluster > subdict;

		dictByPKey.remove( pkey );

		dictByUDomNameIdx.remove( keyUDomNameIdx );

		dictByUDescrIdx.remove( keyUDescrIdx );

	}
	@Override
	public void deleteClusterByIdIdx( IGiKbAuthorization Authorization,
		$implCommaIJavaOptAtomType$ argKey )
	{
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		GiKbBuffCluster cur;
		LinkedList<GiKbBuffCluster> matchSet = new LinkedList<GiKbBuffCluster>();
		Iterator<GiKbBuffCluster> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffCluster> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffCluster)(schema.getTableCluster().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteCluster( Authorization, cur );
		}
	}

	@Override
	public void deleteClusterByUDomNameIdx( IGiKbAuthorization Authorization,
		String argFullDomName )
	{
		GiKbBuffClusterByUDomNameIdxKey key = (GiKbBuffClusterByUDomNameIdxKey)schema.getGiKbBuffFactory().getFactoryCluster().newByUDomNameIdxKey();
		key.setRequiredFullDomName( argFullDomName );
		deleteClusterByUDomNameIdx( Authorization, key );
	}

	@Override
	public void deleteClusterByUDomNameIdx( IGiKbAuthorization Authorization,
		IGiKbClusterByUDomNameIdxKey argKey )
	{
		GiKbBuffCluster cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffCluster> matchSet = new LinkedList<GiKbBuffCluster>();
		Iterator<GiKbBuffCluster> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffCluster> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffCluster)(schema.getTableCluster().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteCluster( Authorization, cur );
		}
	}

	@Override
	public void deleteClusterByUDescrIdx( IGiKbAuthorization Authorization,
		String argDescription )
	{
		GiKbBuffClusterByUDescrIdxKey key = (GiKbBuffClusterByUDescrIdxKey)schema.getGiKbBuffFactory().getFactoryCluster().newByUDescrIdxKey();
		key.setRequiredDescription( argDescription );
		deleteClusterByUDescrIdx( Authorization, key );
	}

	@Override
	public void deleteClusterByUDescrIdx( IGiKbAuthorization Authorization,
		IGiKbClusterByUDescrIdxKey argKey )
	{
		GiKbBuffCluster cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffCluster> matchSet = new LinkedList<GiKbBuffCluster>();
		Iterator<GiKbBuffCluster> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffCluster> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffCluster)(schema.getTableCluster().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteCluster( Authorization, cur );
		}
	}
}
