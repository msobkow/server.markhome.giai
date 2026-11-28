
// Description: Java 25 in-memory RAM DbIO implementation for GelReference.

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
 *	GiKbRamGelReferenceTable in-memory RAM DbIO implementation
 *	for GelReference.
 */
public class GiKbRamGelReferenceTable
	implements IGiKbGelReferenceTable
{
	private IGiKbSchema schema;
	private Map< IGiKbGelInstructionPKey,
				GiKbBuffGelReference > dictByPKey
		= new HashMap< IGiKbGelInstructionPKey,
				GiKbBuffGelReference >();
	private Map< GiKbBuffGelReferenceByRemainderIdxKey,
				Map< GiKbBuffGelInstructionPKey,
					GiKbBuffGelReference >> dictByRemainderIdx
		= new HashMap< GiKbBuffGelReferenceByRemainderIdxKey,
				Map< GiKbBuffGelInstructionPKey,
					GiKbBuffGelReference >>();

	public GiKbRamGelReferenceTable( IGiKbSchema argSchema ) {
		schema = argSchema;
	}

	public GiKbBuffGelInstruction ensureRec(IGiKbGelInstruction rec) {
		if (rec == null) {
			return( null );
		}
		else {
			return (((GiKbBuffGelInstructionFactoryService)(schema.getGiKbBuffFactory().getFactoryGelInstruction())).ensureRec(rec));
		}
	}

	@Override
	public IGiKbGelReference createGelReference( IGiKbAuthorization Authorization,
		IGiKbGelReference iBuff )
	{
		final String S_ProcName = "createGelReference";
		
		GiKbBuffGelReference Buff = (GiKbBuffGelReference)(schema.getTableGelInstruction().createGelInstruction( Authorization,
			iBuff ));
		GiKbBuffGelInstructionPKey pkey = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		pkey = (GiKbBuffGelInstructionPKey)Buff.getPKey();
		GiKbBuffGelReferenceByRemainderIdxKey keyRemainderIdx = (GiKbBuffGelReferenceByRemainderIdxKey)schema.getGiKbBuffFactory().getFactoryGelReference().newByRemainderIdxKey();
		keyRemainderIdx.setOptionalRemainderTenantId( Buff.getOptionalRemainderTenantId() );
		keyRemainderIdx.setRequiredRemainderGelCacheId( Buff.getRequiredRemainderGelCacheId() );
		keyRemainderIdx.setOptionalRemainderInstId( Buff.getOptionalRemainderInstId() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		// Validate foreign keys

		{
			boolean allNull = true;
			allNull = false;
			allNull = false;
			allNull = false;
			if( ! allNull ) {
				if( null == schema.getTableGelInstruction().readDerivedByPIdx( Authorization,
						Buff.getRequiredTenantId(),
						Buff.getRequiredGelCacheId(),
						Buff.getRequiredGelInstId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						S_ProcName,
						"Superclass",
						"Superclass",
						"SuperClass",
						"SuperClass",
						"GelInstruction",
						"GelInstruction",
						null );
				}
			}
		}

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		Map< GiKbBuffGelInstructionPKey, GiKbBuffGelReference > subdictRemainderIdx;
		if( dictByRemainderIdx.containsKey( keyRemainderIdx ) ) {
			subdictRemainderIdx = dictByRemainderIdx.get( keyRemainderIdx );
		}
		else {
			subdictRemainderIdx = new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelReference >();
			dictByRemainderIdx.put( keyRemainderIdx, subdictRemainderIdx );
		}
		subdictRemainderIdx.put( pkey, Buff );

		if (Buff == null) {
			return( null );
		}
		else {
			int classCode = Buff.getClassCode();
			if (classCode == IGiKbGelReference.CLASS_CODE) {
				GiKbBuffGelReference retbuff = ((GiKbBuffGelReference)(schema.getGiKbBuffFactory().getFactoryGelReference().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public IGiKbGelReference readDerived( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId )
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
		{	$implCommaIJavaOptAtomType$ testGelInstId = GelInstId;
			if (testGelInstId == null) {
				return( null );
			}
		}
		GiKbBuffGelInstructionPKey key = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		key.setRequiredGelInstId( GelInstId );
		return( readDerived( Authorization, key ) );
	}

	public IGiKbGelReference readDerived( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey PKey )
	{
		final String S_ProcName = "GiKbRamGelReference.readDerived";
		GiKbBuffGelInstructionPKey key = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredGelCacheId( PKey.getRequiredGelCacheId() );
		key.setRequiredGelInstId( PKey.getRequiredGelInstId() );
		IGiKbGelReference buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGelReference lockDerived( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey PKey )
	{
		final String S_ProcName = "GiKbRamGelReference.lockDerived";
		GiKbBuffGelInstructionPKey key = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredGelCacheId( PKey.getRequiredGelCacheId() );
		key.setRequiredGelInstId( PKey.getRequiredGelInstId() );
		IGiKbGelReference buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGelReference[] readAllDerived( IGiKbAuthorization Authorization ) {
		final String S_ProcName = "GiKbRamGelReference.readAllDerived";
		IGiKbGelReference[] retList = new IGiKbGelReference[ dictByPKey.values().size() ];
		Iterator< GiKbBuffGelReference > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public IGiKbGelReference[] readDerivedByTenantIdx( IGiKbAuthorization Authorization,
		long TenantId )
	{
		final String S_ProcName = "GiKbRamGelInstruction.readDerivedByTenantIdx";
		IGiKbGelInstruction buffList[] = schema.getTableGelInstruction().readDerivedByTenantIdx( Authorization,
			TenantId );
		if( buffList == null ) {
			return( null );
		}
		else {
			IGiKbGelInstruction buff;
			ArrayList<IGiKbGelReference> filteredList = new ArrayList<IGiKbGelReference>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IGiKbGelReference ) ) {
					filteredList.add( (IGiKbGelReference)buff );
				}
			}
			return( filteredList.toArray( new IGiKbGelReference[0] ) );
		}
	}

	@Override
	public IGiKbGelReference[] readDerivedByGelCacheIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId )
	{
		final String S_ProcName = "GiKbRamGelInstruction.readDerivedByGelCacheIdx";
		IGiKbGelInstruction buffList[] = schema.getTableGelInstruction().readDerivedByGelCacheIdx( Authorization,
			TenantId,
			GelCacheId );
		if( buffList == null ) {
			return( null );
		}
		else {
			IGiKbGelInstruction buff;
			ArrayList<IGiKbGelReference> filteredList = new ArrayList<IGiKbGelReference>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IGiKbGelReference ) ) {
					filteredList.add( (IGiKbGelReference)buff );
				}
			}
			return( filteredList.toArray( new IGiKbGelReference[0] ) );
		}
	}

	@Override
	public IGiKbGelReference[] readDerivedByChainIdx( IGiKbAuthorization Authorization,
		Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId )
	{
		final String S_ProcName = "GiKbRamGelInstruction.readDerivedByChainIdx";
		IGiKbGelInstruction buffList[] = schema.getTableGelInstruction().readDerivedByChainIdx( Authorization,
			ChainInstTenantId,
			ChainInstGelCacheId,
			ChainInstGelInstId );
		if( buffList == null ) {
			return( null );
		}
		else {
			IGiKbGelInstruction buff;
			ArrayList<IGiKbGelReference> filteredList = new ArrayList<IGiKbGelReference>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IGiKbGelReference ) ) {
					filteredList.add( (IGiKbGelReference)buff );
				}
			}
			return( filteredList.toArray( new IGiKbGelReference[0] ) );
		}
	}

	@Override
	public IGiKbGelReference[] readDerivedByRemainderIdx( IGiKbAuthorization Authorization,
		Long RemainderTenantId,
		long RemainderGelCacheId,
		Long RemainderInstId )
	{
		final String S_ProcName = "GiKbRamGelReference.readDerivedByRemainderIdx";
		GiKbBuffGelReferenceByRemainderIdxKey key = (GiKbBuffGelReferenceByRemainderIdxKey)schema.getGiKbBuffFactory().getFactoryGelReference().newByRemainderIdxKey();

		key.setOptionalRemainderTenantId( RemainderTenantId );
		key.setRequiredRemainderGelCacheId( RemainderGelCacheId );
		key.setOptionalRemainderInstId( RemainderInstId );
		IGiKbGelReference[] recArray;
		if( dictByRemainderIdx.containsKey( key ) ) {
			Map< GiKbBuffGelInstructionPKey, GiKbBuffGelReference > subdictRemainderIdx
				= dictByRemainderIdx.get( key );
			recArray = new IGiKbGelReference[ subdictRemainderIdx.size() ];
			Iterator< GiKbBuffGelReference > iter = subdictRemainderIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffGelInstructionPKey, GiKbBuffGelReference > subdictRemainderIdx
				= new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelReference >();
			dictByRemainderIdx.put( key, subdictRemainderIdx );
			recArray = new IGiKbGelReference[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbGelReference readDerivedByPIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		final String S_ProcName = "GiKbRamGelInstruction.readDerivedByPIdx() ";
		GiKbBuffGelInstructionPKey key = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		key.setRequiredGelInstId( GelInstId );
		IGiKbGelReference buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGelReference readRec( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		GiKbBuffGelInstructionPKey key = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		key.setRequiredGelInstId( GelInstId );
		return( readRec( Authorization, key ) );
	}

	@Override
	public IGiKbGelReference readRec( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey PKey )
	{
		final String S_ProcName = "GiKbRamGelReference.readRec";
		IGiKbGelReference buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbGelReference.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGelReference lockRec( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey PKey )
	{
		final String S_ProcName = "lockRec";
		IGiKbGelReference buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbGelReference.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGelReference[] readAllRec( IGiKbAuthorization Authorization )
	{
		final String S_ProcName = "GiKbRamGelReference.readAllRec";
		IGiKbGelReference buff;
		ArrayList<IGiKbGelReference> filteredList = new ArrayList<IGiKbGelReference>();
		IGiKbGelReference[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelReference.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new IGiKbGelReference[0] ) );
	}

	@Override
	public IGiKbGelReference readRecByPIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		final String S_ProcName = "GiKbRamGelInstruction.readRecByPIdx() ";
		IGiKbGelReference buff = readDerivedByPIdx( Authorization,
			TenantId,
			GelCacheId,
			GelInstId );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelInstruction.CLASS_CODE ) ) {
			return( (IGiKbGelReference)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbGelReference[] readRecByTenantIdx( IGiKbAuthorization Authorization,
		long TenantId )
	{
		final String S_ProcName = "GiKbRamGelInstruction.readRecByTenantIdx() ";
		IGiKbGelReference buff;
		ArrayList<IGiKbGelReference> filteredList = new ArrayList<IGiKbGelReference>();
		IGiKbGelReference[] buffList = readDerivedByTenantIdx( Authorization,
			TenantId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelInstruction.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGelReference)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGelReference[0] ) );
	}

	@Override
	public IGiKbGelReference[] readRecByGelCacheIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId )
	{
		final String S_ProcName = "GiKbRamGelInstruction.readRecByGelCacheIdx() ";
		IGiKbGelReference buff;
		ArrayList<IGiKbGelReference> filteredList = new ArrayList<IGiKbGelReference>();
		IGiKbGelReference[] buffList = readDerivedByGelCacheIdx( Authorization,
			TenantId,
			GelCacheId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelInstruction.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGelReference)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGelReference[0] ) );
	}

	@Override
	public IGiKbGelReference[] readRecByChainIdx( IGiKbAuthorization Authorization,
		Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId )
	{
		final String S_ProcName = "GiKbRamGelInstruction.readRecByChainIdx() ";
		IGiKbGelReference buff;
		ArrayList<IGiKbGelReference> filteredList = new ArrayList<IGiKbGelReference>();
		IGiKbGelReference[] buffList = readDerivedByChainIdx( Authorization,
			ChainInstTenantId,
			ChainInstGelCacheId,
			ChainInstGelInstId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelInstruction.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGelReference)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGelReference[0] ) );
	}

	@Override
	public IGiKbGelReference[] readRecByRemainderIdx( IGiKbAuthorization Authorization,
		Long RemainderTenantId,
		long RemainderGelCacheId,
		Long RemainderInstId )
	{
		final String S_ProcName = "GiKbRamGelReference.readRecByRemainderIdx() ";
		IGiKbGelReference buff;
		ArrayList<IGiKbGelReference> filteredList = new ArrayList<IGiKbGelReference>();
		IGiKbGelReference[] buffList = readDerivedByRemainderIdx( Authorization,
			RemainderTenantId,
			RemainderGelCacheId,
			RemainderInstId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelReference.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGelReference)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGelReference[0] ) );
	}

	@Override
	public IGiKbGelReference updateGelReference( IGiKbAuthorization Authorization,
		IGiKbGelReference iBuff )
	{
		GiKbBuffGelReference Buff = (GiKbBuffGelReference)(schema.getTableGelInstruction().updateGelInstruction( Authorization,	iBuff ));
		GiKbBuffGelInstructionPKey pkey = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		pkey = (GiKbBuffGelInstructionPKey)Buff.getPKey();
		GiKbBuffGelReference existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updateGelReference",
				"Existing record not found",
				"Existing record not found",
				"GelReference",
				"GelReference",
				pkey );
		}
		GiKbBuffGelReferenceByRemainderIdxKey existingKeyRemainderIdx = (GiKbBuffGelReferenceByRemainderIdxKey)schema.getGiKbBuffFactory().getFactoryGelReference().newByRemainderIdxKey();
		existingKeyRemainderIdx.setOptionalRemainderTenantId( existing.getOptionalRemainderTenantId() );
		existingKeyRemainderIdx.setRequiredRemainderGelCacheId( existing.getRequiredRemainderGelCacheId() );
		existingKeyRemainderIdx.setOptionalRemainderInstId( existing.getOptionalRemainderInstId() );

		GiKbBuffGelReferenceByRemainderIdxKey newKeyRemainderIdx = (GiKbBuffGelReferenceByRemainderIdxKey)schema.getGiKbBuffFactory().getFactoryGelReference().newByRemainderIdxKey();
		newKeyRemainderIdx.setOptionalRemainderTenantId( Buff.getOptionalRemainderTenantId() );
		newKeyRemainderIdx.setRequiredRemainderGelCacheId( Buff.getRequiredRemainderGelCacheId() );
		newKeyRemainderIdx.setOptionalRemainderInstId( Buff.getOptionalRemainderInstId() );

		// Check unique indexes

		// Validate foreign keys

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableGelInstruction().readDerivedByPIdx( Authorization,
						Buff.getRequiredTenantId(),
						Buff.getRequiredGelCacheId(),
						Buff.getRequiredGelInstId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						"updateGelReference",
						"Superclass",
						"Superclass",
						"SuperClass",
						"SuperClass",
						"GelInstruction",
						"GelInstruction",
						null );
				}
			}
		}

		// Update is valid

		Map< GiKbBuffGelInstructionPKey, GiKbBuffGelReference > subdict;

		dictByPKey.remove( pkey );
		dictByPKey.put( pkey, Buff );

		subdict = dictByRemainderIdx.get( existingKeyRemainderIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByRemainderIdx.containsKey( newKeyRemainderIdx ) ) {
			subdict = dictByRemainderIdx.get( newKeyRemainderIdx );
		}
		else {
			subdict = new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelReference >();
			dictByRemainderIdx.put( newKeyRemainderIdx, subdict );
		}
		subdict.put( pkey, Buff );

		return(Buff);
	}

	@Override
	public void deleteGelReference( IGiKbAuthorization Authorization,
		IGiKbGelReference iBuff )
	{
		final String S_ProcName = "GiKbRamGelReferenceTable.deleteGelReference() ";
		GiKbBuffGelReference Buff = (GiKbBuffGelReference)ensureRec(iBuff);
		int classCode;
		GiKbBuffGelInstructionPKey pkey = (GiKbBuffGelInstructionPKey)(Buff.getPKey());
		GiKbBuffGelReference existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deleteGelReference",
				pkey );
		}
					schema.getTableGelInstruction().deleteGelInstructionByPIdx( Authorization,
						existing.getOptionalRemainderTenantId(),
						existing.getRequiredRemainderGelCacheId(),
						existing.getOptionalRemainderInstId() );
		GiKbBuffGelReferenceByRemainderIdxKey keyRemainderIdx = (GiKbBuffGelReferenceByRemainderIdxKey)schema.getGiKbBuffFactory().getFactoryGelReference().newByRemainderIdxKey();
		keyRemainderIdx.setOptionalRemainderTenantId( existing.getOptionalRemainderTenantId() );
		keyRemainderIdx.setRequiredRemainderGelCacheId( existing.getRequiredRemainderGelCacheId() );
		keyRemainderIdx.setOptionalRemainderInstId( existing.getOptionalRemainderInstId() );

		// Validate reverse foreign keys

		// Delete is valid
		Map< GiKbBuffGelInstructionPKey, GiKbBuffGelReference > subdict;

		dictByPKey.remove( pkey );

		subdict = dictByRemainderIdx.get( keyRemainderIdx );
		subdict.remove( pkey );

		schema.getTableGelInstruction().deleteGelInstruction( Authorization,
			Buff );
	}
	@Override
	public void deleteGelReferenceByRemainderIdx( IGiKbAuthorization Authorization,
		Long argRemainderTenantId,
		long argRemainderGelCacheId,
		Long argRemainderInstId )
	{
		GiKbBuffGelReferenceByRemainderIdxKey key = (GiKbBuffGelReferenceByRemainderIdxKey)schema.getGiKbBuffFactory().getFactoryGelReference().newByRemainderIdxKey();
		key.setOptionalRemainderTenantId( argRemainderTenantId );
		key.setRequiredRemainderGelCacheId( argRemainderGelCacheId );
		key.setOptionalRemainderInstId( argRemainderInstId );
		deleteGelReferenceByRemainderIdx( Authorization, key );
	}

	@Override
	public void deleteGelReferenceByRemainderIdx( IGiKbAuthorization Authorization,
		IGiKbGelReferenceByRemainderIdxKey argKey )
	{
		GiKbBuffGelReference cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalRemainderTenantId() != null ) {
			anyNotNull = true;
		}
		anyNotNull = true;
		if( argKey.getOptionalRemainderInstId() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGelReference> matchSet = new LinkedList<GiKbBuffGelReference>();
		Iterator<GiKbBuffGelReference> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGelReference> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGelReference)(schema.getTableGelReference().readDerivedByPIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId(),
				cur.getRequiredGelInstId() ));
			deleteGelReference( Authorization, cur );
		}
	}

	@Override
	public void deleteGelReferenceByPIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		GiKbBuffGelInstructionPKey key = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		key.setRequiredGelInstId( GelInstId );
		deleteGelReferenceByPIdx( Authorization, key );
	}

	@Override
	public void deleteGelReferenceByPIdx( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey PKey )
	{
		GiKbBuffGelInstructionPKey key = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredGelCacheId( PKey.getRequiredGelCacheId() );
		key.setRequiredGelInstId( PKey.getRequiredGelInstId() );
		GiKbBuffGelInstructionPKey argKey = key;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		GiKbBuffGelReference cur;
		LinkedList<GiKbBuffGelReference> matchSet = new LinkedList<GiKbBuffGelReference>();
		Iterator<GiKbBuffGelReference> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGelReference> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGelReference)(schema.getTableGelReference().readDerivedByPIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId(),
				cur.getRequiredGelInstId() ));
			deleteGelReference( Authorization, cur );
		}
	}

	@Override
	public void deleteGelReferenceByTenantIdx( IGiKbAuthorization Authorization,
		long argTenantId )
	{
		GiKbBuffGelInstructionByTenantIdxKey key = (GiKbBuffGelInstructionByTenantIdxKey)schema.getGiKbBuffFactory().getFactoryGelInstruction().newByTenantIdxKey();
		key.setRequiredTenantId( argTenantId );
		deleteGelReferenceByTenantIdx( Authorization, key );
	}

	@Override
	public void deleteGelReferenceByTenantIdx( IGiKbAuthorization Authorization,
		IGiKbGelInstructionByTenantIdxKey argKey )
	{
		GiKbBuffGelReference cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGelReference> matchSet = new LinkedList<GiKbBuffGelReference>();
		Iterator<GiKbBuffGelReference> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGelReference> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGelReference)(schema.getTableGelReference().readDerivedByPIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId(),
				cur.getRequiredGelInstId() ));
			deleteGelReference( Authorization, cur );
		}
	}

	@Override
	public void deleteGelReferenceByGelCacheIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		long argGelCacheId )
	{
		GiKbBuffGelInstructionByGelCacheIdxKey key = (GiKbBuffGelInstructionByGelCacheIdxKey)schema.getGiKbBuffFactory().getFactoryGelInstruction().newByGelCacheIdxKey();
		key.setRequiredTenantId( argTenantId );
		key.setRequiredGelCacheId( argGelCacheId );
		deleteGelReferenceByGelCacheIdx( Authorization, key );
	}

	@Override
	public void deleteGelReferenceByGelCacheIdx( IGiKbAuthorization Authorization,
		IGiKbGelInstructionByGelCacheIdxKey argKey )
	{
		GiKbBuffGelReference cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGelReference> matchSet = new LinkedList<GiKbBuffGelReference>();
		Iterator<GiKbBuffGelReference> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGelReference> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGelReference)(schema.getTableGelReference().readDerivedByPIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId(),
				cur.getRequiredGelInstId() ));
			deleteGelReference( Authorization, cur );
		}
	}

	@Override
	public void deleteGelReferenceByChainIdx( IGiKbAuthorization Authorization,
		Long argChainInstTenantId,
		Long argChainInstGelCacheId,
		Long argChainInstGelInstId )
	{
		GiKbBuffGelInstructionByChainIdxKey key = (GiKbBuffGelInstructionByChainIdxKey)schema.getGiKbBuffFactory().getFactoryGelInstruction().newByChainIdxKey();
		key.setOptionalChainInstTenantId( argChainInstTenantId );
		key.setOptionalChainInstGelCacheId( argChainInstGelCacheId );
		key.setOptionalChainInstGelInstId( argChainInstGelInstId );
		deleteGelReferenceByChainIdx( Authorization, key );
	}

	@Override
	public void deleteGelReferenceByChainIdx( IGiKbAuthorization Authorization,
		IGiKbGelInstructionByChainIdxKey argKey )
	{
		GiKbBuffGelReference cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalChainInstTenantId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalChainInstGelCacheId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalChainInstGelInstId() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGelReference> matchSet = new LinkedList<GiKbBuffGelReference>();
		Iterator<GiKbBuffGelReference> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGelReference> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGelReference)(schema.getTableGelReference().readDerivedByPIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId(),
				cur.getRequiredGelInstId() ));
			deleteGelReference( Authorization, cur );
		}
	}
}
