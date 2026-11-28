
// Description: Java 25 in-memory RAM DbIO implementation for GelExecutable.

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
 *	GiKbRamGelExecutableTable in-memory RAM DbIO implementation
 *	for GelExecutable.
 */
public class GiKbRamGelExecutableTable
	implements IGiKbGelExecutableTable
{
	private IGiKbSchema schema;
	private Map< IGiKbGelInstructionPKey,
				GiKbBuffGelExecutable > dictByPKey
		= new HashMap< IGiKbGelInstructionPKey,
				GiKbBuffGelExecutable >();
	private Map< GiKbBuffGelExecutableByGenItemIdxKey,
				Map< GiKbBuffGelInstructionPKey,
					GiKbBuffGelExecutable >> dictByGenItemIdx
		= new HashMap< GiKbBuffGelExecutableByGenItemIdxKey,
				Map< GiKbBuffGelInstructionPKey,
					GiKbBuffGelExecutable >>();

	public GiKbRamGelExecutableTable( IGiKbSchema argSchema ) {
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
	public IGiKbGelExecutable createGelExecutable( IGiKbAuthorization Authorization,
		IGiKbGelExecutable iBuff )
	{
		final String S_ProcName = "createGelExecutable";
		
		GiKbBuffGelExecutable Buff = (GiKbBuffGelExecutable)(schema.getTableGelSequence().createGelSequence( Authorization,
			iBuff ));
		GiKbBuffGelInstructionPKey pkey = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		pkey = (GiKbBuffGelInstructionPKey)Buff.getPKey();
		GiKbBuffGelExecutableByGenItemIdxKey keyGenItemIdx = (GiKbBuffGelExecutableByGenItemIdxKey)schema.getGiKbBuffFactory().getFactoryGelExecutable().newByGenItemIdxKey();
		keyGenItemIdx.setRequiredTenantId( Buff.getRequiredTenantId() );
		keyGenItemIdx.setRequiredGelCacheId( Buff.getRequiredGelCacheId() );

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
				if( null == schema.getTableGelSequence().readDerivedByPIdx( Authorization,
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
						"GelSequence",
						"GelSequence",
						null );
				}
			}
		}

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		Map< GiKbBuffGelInstructionPKey, GiKbBuffGelExecutable > subdictGenItemIdx;
		if( dictByGenItemIdx.containsKey( keyGenItemIdx ) ) {
			subdictGenItemIdx = dictByGenItemIdx.get( keyGenItemIdx );
		}
		else {
			subdictGenItemIdx = new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelExecutable >();
			dictByGenItemIdx.put( keyGenItemIdx, subdictGenItemIdx );
		}
		subdictGenItemIdx.put( pkey, Buff );

		if (Buff == null) {
			return( null );
		}
		else {
			int classCode = Buff.getClassCode();
			if (classCode == IGiKbGelExecutable.CLASS_CODE) {
				GiKbBuffGelExecutable retbuff = ((GiKbBuffGelExecutable)(schema.getGiKbBuffFactory().getFactoryGelExecutable().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public IGiKbGelExecutable readDerived( IGiKbAuthorization Authorization,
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

	public IGiKbGelExecutable readDerived( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey PKey )
	{
		final String S_ProcName = "GiKbRamGelExecutable.readDerived";
		GiKbBuffGelInstructionPKey key = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredGelCacheId( PKey.getRequiredGelCacheId() );
		key.setRequiredGelInstId( PKey.getRequiredGelInstId() );
		IGiKbGelExecutable buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGelExecutable lockDerived( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey PKey )
	{
		final String S_ProcName = "GiKbRamGelExecutable.lockDerived";
		GiKbBuffGelInstructionPKey key = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredGelCacheId( PKey.getRequiredGelCacheId() );
		key.setRequiredGelInstId( PKey.getRequiredGelInstId() );
		IGiKbGelExecutable buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGelExecutable[] readAllDerived( IGiKbAuthorization Authorization ) {
		final String S_ProcName = "GiKbRamGelExecutable.readAllDerived";
		IGiKbGelExecutable[] retList = new IGiKbGelExecutable[ dictByPKey.values().size() ];
		Iterator< GiKbBuffGelExecutable > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public IGiKbGelExecutable[] readDerivedByTenantIdx( IGiKbAuthorization Authorization,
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
			ArrayList<IGiKbGelExecutable> filteredList = new ArrayList<IGiKbGelExecutable>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IGiKbGelExecutable ) ) {
					filteredList.add( (IGiKbGelExecutable)buff );
				}
			}
			return( filteredList.toArray( new IGiKbGelExecutable[0] ) );
		}
	}

	@Override
	public IGiKbGelExecutable[] readDerivedByGelCacheIdx( IGiKbAuthorization Authorization,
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
			ArrayList<IGiKbGelExecutable> filteredList = new ArrayList<IGiKbGelExecutable>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IGiKbGelExecutable ) ) {
					filteredList.add( (IGiKbGelExecutable)buff );
				}
			}
			return( filteredList.toArray( new IGiKbGelExecutable[0] ) );
		}
	}

	@Override
	public IGiKbGelExecutable[] readDerivedByChainIdx( IGiKbAuthorization Authorization,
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
			ArrayList<IGiKbGelExecutable> filteredList = new ArrayList<IGiKbGelExecutable>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IGiKbGelExecutable ) ) {
					filteredList.add( (IGiKbGelExecutable)buff );
				}
			}
			return( filteredList.toArray( new IGiKbGelExecutable[0] ) );
		}
	}

	@Override
	public IGiKbGelExecutable[] readDerivedByFirstInstIdx( IGiKbAuthorization Authorization,
		Long FirstInstTenantId,
		Long FirstInstGelCacheId,
		Long FirstInstId )
	{
		final String S_ProcName = "GiKbRamGelSequence.readDerivedByFirstInstIdx";
		IGiKbGelSequence buffList[] = schema.getTableGelSequence().readDerivedByFirstInstIdx( Authorization,
			FirstInstTenantId,
			FirstInstGelCacheId,
			FirstInstId );
		if( buffList == null ) {
			return( null );
		}
		else {
			IGiKbGelSequence buff;
			ArrayList<IGiKbGelExecutable> filteredList = new ArrayList<IGiKbGelExecutable>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IGiKbGelExecutable ) ) {
					filteredList.add( (IGiKbGelExecutable)buff );
				}
			}
			return( filteredList.toArray( new IGiKbGelExecutable[0] ) );
		}
	}

	@Override
	public IGiKbGelExecutable[] readDerivedByLastInstIdx( IGiKbAuthorization Authorization,
		Long LastInstTenantId,
		Long LastInstGelCacheId,
		Long LastInstId )
	{
		final String S_ProcName = "GiKbRamGelSequence.readDerivedByLastInstIdx";
		IGiKbGelSequence buffList[] = schema.getTableGelSequence().readDerivedByLastInstIdx( Authorization,
			LastInstTenantId,
			LastInstGelCacheId,
			LastInstId );
		if( buffList == null ) {
			return( null );
		}
		else {
			IGiKbGelSequence buff;
			ArrayList<IGiKbGelExecutable> filteredList = new ArrayList<IGiKbGelExecutable>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IGiKbGelExecutable ) ) {
					filteredList.add( (IGiKbGelExecutable)buff );
				}
			}
			return( filteredList.toArray( new IGiKbGelExecutable[0] ) );
		}
	}

	@Override
	public IGiKbGelExecutable[] readDerivedByGenItemIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId )
	{
		final String S_ProcName = "GiKbRamGelExecutable.readDerivedByGenItemIdx";
		GiKbBuffGelExecutableByGenItemIdxKey key = (GiKbBuffGelExecutableByGenItemIdxKey)schema.getGiKbBuffFactory().getFactoryGelExecutable().newByGenItemIdxKey();

		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		IGiKbGelExecutable[] recArray;
		if( dictByGenItemIdx.containsKey( key ) ) {
			Map< GiKbBuffGelInstructionPKey, GiKbBuffGelExecutable > subdictGenItemIdx
				= dictByGenItemIdx.get( key );
			recArray = new IGiKbGelExecutable[ subdictGenItemIdx.size() ];
			Iterator< GiKbBuffGelExecutable > iter = subdictGenItemIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffGelInstructionPKey, GiKbBuffGelExecutable > subdictGenItemIdx
				= new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelExecutable >();
			dictByGenItemIdx.put( key, subdictGenItemIdx );
			recArray = new IGiKbGelExecutable[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbGelExecutable readDerivedByPIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		final String S_ProcName = "GiKbRamGelInstruction.readDerivedByPIdx() ";
		GiKbBuffGelInstructionPKey key = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		key.setRequiredGelInstId( GelInstId );
		IGiKbGelExecutable buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGelExecutable readRec( IGiKbAuthorization Authorization,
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
	public IGiKbGelExecutable readRec( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey PKey )
	{
		final String S_ProcName = "GiKbRamGelExecutable.readRec";
		IGiKbGelExecutable buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbGelExecutable.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGelExecutable lockRec( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey PKey )
	{
		final String S_ProcName = "lockRec";
		IGiKbGelExecutable buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbGelExecutable.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGelExecutable[] readAllRec( IGiKbAuthorization Authorization )
	{
		final String S_ProcName = "GiKbRamGelExecutable.readAllRec";
		IGiKbGelExecutable buff;
		ArrayList<IGiKbGelExecutable> filteredList = new ArrayList<IGiKbGelExecutable>();
		IGiKbGelExecutable[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelExecutable.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new IGiKbGelExecutable[0] ) );
	}

	@Override
	public IGiKbGelExecutable readRecByPIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		final String S_ProcName = "GiKbRamGelInstruction.readRecByPIdx() ";
		IGiKbGelExecutable buff = readDerivedByPIdx( Authorization,
			TenantId,
			GelCacheId,
			GelInstId );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelInstruction.CLASS_CODE ) ) {
			return( (IGiKbGelExecutable)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbGelExecutable[] readRecByTenantIdx( IGiKbAuthorization Authorization,
		long TenantId )
	{
		final String S_ProcName = "GiKbRamGelInstruction.readRecByTenantIdx() ";
		IGiKbGelExecutable buff;
		ArrayList<IGiKbGelExecutable> filteredList = new ArrayList<IGiKbGelExecutable>();
		IGiKbGelExecutable[] buffList = readDerivedByTenantIdx( Authorization,
			TenantId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelInstruction.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGelExecutable)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGelExecutable[0] ) );
	}

	@Override
	public IGiKbGelExecutable[] readRecByGelCacheIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId )
	{
		final String S_ProcName = "GiKbRamGelInstruction.readRecByGelCacheIdx() ";
		IGiKbGelExecutable buff;
		ArrayList<IGiKbGelExecutable> filteredList = new ArrayList<IGiKbGelExecutable>();
		IGiKbGelExecutable[] buffList = readDerivedByGelCacheIdx( Authorization,
			TenantId,
			GelCacheId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelInstruction.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGelExecutable)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGelExecutable[0] ) );
	}

	@Override
	public IGiKbGelExecutable[] readRecByChainIdx( IGiKbAuthorization Authorization,
		Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId )
	{
		final String S_ProcName = "GiKbRamGelInstruction.readRecByChainIdx() ";
		IGiKbGelExecutable buff;
		ArrayList<IGiKbGelExecutable> filteredList = new ArrayList<IGiKbGelExecutable>();
		IGiKbGelExecutable[] buffList = readDerivedByChainIdx( Authorization,
			ChainInstTenantId,
			ChainInstGelCacheId,
			ChainInstGelInstId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelInstruction.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGelExecutable)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGelExecutable[0] ) );
	}

	@Override
	public IGiKbGelExecutable[] readRecByFirstInstIdx( IGiKbAuthorization Authorization,
		Long FirstInstTenantId,
		Long FirstInstGelCacheId,
		Long FirstInstId )
	{
		final String S_ProcName = "GiKbRamGelSequence.readRecByFirstInstIdx() ";
		IGiKbGelExecutable buff;
		ArrayList<IGiKbGelExecutable> filteredList = new ArrayList<IGiKbGelExecutable>();
		IGiKbGelExecutable[] buffList = readDerivedByFirstInstIdx( Authorization,
			FirstInstTenantId,
			FirstInstGelCacheId,
			FirstInstId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelSequence.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGelExecutable)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGelExecutable[0] ) );
	}

	@Override
	public IGiKbGelExecutable[] readRecByLastInstIdx( IGiKbAuthorization Authorization,
		Long LastInstTenantId,
		Long LastInstGelCacheId,
		Long LastInstId )
	{
		final String S_ProcName = "GiKbRamGelSequence.readRecByLastInstIdx() ";
		IGiKbGelExecutable buff;
		ArrayList<IGiKbGelExecutable> filteredList = new ArrayList<IGiKbGelExecutable>();
		IGiKbGelExecutable[] buffList = readDerivedByLastInstIdx( Authorization,
			LastInstTenantId,
			LastInstGelCacheId,
			LastInstId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelSequence.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGelExecutable)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGelExecutable[0] ) );
	}

	@Override
	public IGiKbGelExecutable[] readRecByGenItemIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId )
	{
		final String S_ProcName = "GiKbRamGelExecutable.readRecByGenItemIdx() ";
		IGiKbGelExecutable buff;
		ArrayList<IGiKbGelExecutable> filteredList = new ArrayList<IGiKbGelExecutable>();
		IGiKbGelExecutable[] buffList = readDerivedByGenItemIdx( Authorization,
			TenantId,
			GelCacheId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelExecutable.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGelExecutable)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGelExecutable[0] ) );
	}

	@Override
	public IGiKbGelExecutable updateGelExecutable( IGiKbAuthorization Authorization,
		IGiKbGelExecutable iBuff )
	{
		GiKbBuffGelExecutable Buff = (GiKbBuffGelExecutable)(schema.getTableGelSequence().updateGelSequence( Authorization,	iBuff ));
		GiKbBuffGelInstructionPKey pkey = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		pkey = (GiKbBuffGelInstructionPKey)Buff.getPKey();
		GiKbBuffGelExecutable existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updateGelExecutable",
				"Existing record not found",
				"Existing record not found",
				"GelExecutable",
				"GelExecutable",
				pkey );
		}
		GiKbBuffGelExecutableByGenItemIdxKey existingKeyGenItemIdx = (GiKbBuffGelExecutableByGenItemIdxKey)schema.getGiKbBuffFactory().getFactoryGelExecutable().newByGenItemIdxKey();
		existingKeyGenItemIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		existingKeyGenItemIdx.setRequiredGelCacheId( existing.getRequiredGelCacheId() );

		GiKbBuffGelExecutableByGenItemIdxKey newKeyGenItemIdx = (GiKbBuffGelExecutableByGenItemIdxKey)schema.getGiKbBuffFactory().getFactoryGelExecutable().newByGenItemIdxKey();
		newKeyGenItemIdx.setRequiredTenantId( Buff.getRequiredTenantId() );
		newKeyGenItemIdx.setRequiredGelCacheId( Buff.getRequiredGelCacheId() );

		// Check unique indexes

		// Validate foreign keys

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableGelSequence().readDerivedByPIdx( Authorization,
						Buff.getRequiredTenantId(),
						Buff.getRequiredGelCacheId(),
						Buff.getRequiredGelInstId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						"updateGelExecutable",
						"Superclass",
						"Superclass",
						"SuperClass",
						"SuperClass",
						"GelSequence",
						"GelSequence",
						null );
				}
			}
		}

		// Update is valid

		Map< GiKbBuffGelInstructionPKey, GiKbBuffGelExecutable > subdict;

		dictByPKey.remove( pkey );
		dictByPKey.put( pkey, Buff );

		subdict = dictByGenItemIdx.get( existingKeyGenItemIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByGenItemIdx.containsKey( newKeyGenItemIdx ) ) {
			subdict = dictByGenItemIdx.get( newKeyGenItemIdx );
		}
		else {
			subdict = new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelExecutable >();
			dictByGenItemIdx.put( newKeyGenItemIdx, subdict );
		}
		subdict.put( pkey, Buff );

		return(Buff);
	}

	@Override
	public void deleteGelExecutable( IGiKbAuthorization Authorization,
		IGiKbGelExecutable iBuff )
	{
		final String S_ProcName = "GiKbRamGelExecutableTable.deleteGelExecutable() ";
		GiKbBuffGelExecutable Buff = (GiKbBuffGelExecutable)ensureRec(iBuff);
		int classCode;
		GiKbBuffGelInstructionPKey pkey = (GiKbBuffGelInstructionPKey)(Buff.getPKey());
		GiKbBuffGelExecutable existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deleteGelExecutable",
				pkey );
		}
		GiKbBuffGelExecutable editSubobj = (GiKbBuffGelExecutable)(schema.getTableGelExecutable().readDerivedByPIdx( Authorization,
			existing.getRequiredTenantId(),
			existing.getRequiredGelCacheId(),
			existing.getRequiredGelInstId() ));
			editSubobj.setOptionalLookupFirstInst((Long)null, (Long)null, (Long)null);
			editSubobj.setOptionalLookupLastInst((Long)null, (Long)null, (Long)null);
		classCode = editSubobj.getClassCode();
		if( classCode == IGiKbGelExecutable.CLASS_CODE ) {
			schema.getTableGelExecutable().updateGelExecutable( Authorization, editSubobj );
		}
		else {
			throw new CFUnsupportedClassException(getClass(), S_ProcName, "-delete-clear-root-subobject-refs-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
		}
		existing = editSubobj;
		// Short circuit self-referential code to prevent stack overflows
		Object arrCheckGelCalls[] = schema.getTableGelCall().readDerivedBySeqIdx( Authorization,
						existing.getRequiredTenantId(),
						existing.getRequiredGelCacheId(),
						existing.getRequiredGelInstId() );
		if( arrCheckGelCalls.length > 0 ) {
			schema.getTableGelCall().deleteGelCallBySeqIdx( Authorization,
						existing.getRequiredTenantId(),
						existing.getRequiredGelCacheId(),
						existing.getRequiredGelInstId() );
		}
		GiKbBuffGelExecutableByGenItemIdxKey keyGenItemIdx = (GiKbBuffGelExecutableByGenItemIdxKey)schema.getGiKbBuffFactory().getFactoryGelExecutable().newByGenItemIdxKey();
		keyGenItemIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		keyGenItemIdx.setRequiredGelCacheId( existing.getRequiredGelCacheId() );

		// Validate reverse foreign keys

		// Delete is valid
		Map< GiKbBuffGelInstructionPKey, GiKbBuffGelExecutable > subdict;

		dictByPKey.remove( pkey );

		subdict = dictByGenItemIdx.get( keyGenItemIdx );
		subdict.remove( pkey );

		schema.getTableGelSequence().deleteGelSequence( Authorization,
			Buff );
	}
	@Override
	public void deleteGelExecutableByGenItemIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		long argGelCacheId )
	{
		GiKbBuffGelExecutableByGenItemIdxKey key = (GiKbBuffGelExecutableByGenItemIdxKey)schema.getGiKbBuffFactory().getFactoryGelExecutable().newByGenItemIdxKey();
		key.setRequiredTenantId( argTenantId );
		key.setRequiredGelCacheId( argGelCacheId );
		deleteGelExecutableByGenItemIdx( Authorization, key );
	}

	@Override
	public void deleteGelExecutableByGenItemIdx( IGiKbAuthorization Authorization,
		IGiKbGelExecutableByGenItemIdxKey argKey )
	{
		GiKbBuffGelExecutable cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGelExecutable> matchSet = new LinkedList<GiKbBuffGelExecutable>();
		Iterator<GiKbBuffGelExecutable> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGelExecutable> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGelExecutable)(schema.getTableGelExecutable().readDerivedByPIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId(),
				cur.getRequiredGelInstId() ));
			deleteGelExecutable( Authorization, cur );
		}
	}

	@Override
	public void deleteGelExecutableByFirstInstIdx( IGiKbAuthorization Authorization,
		Long argFirstInstTenantId,
		Long argFirstInstGelCacheId,
		Long argFirstInstId )
	{
		GiKbBuffGelSequenceByFirstInstIdxKey key = (GiKbBuffGelSequenceByFirstInstIdxKey)schema.getGiKbBuffFactory().getFactoryGelSequence().newByFirstInstIdxKey();
		key.setOptionalFirstInstTenantId( argFirstInstTenantId );
		key.setOptionalFirstInstGelCacheId( argFirstInstGelCacheId );
		key.setOptionalFirstInstId( argFirstInstId );
		deleteGelExecutableByFirstInstIdx( Authorization, key );
	}

	@Override
	public void deleteGelExecutableByFirstInstIdx( IGiKbAuthorization Authorization,
		IGiKbGelSequenceByFirstInstIdxKey argKey )
	{
		GiKbBuffGelExecutable cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalFirstInstTenantId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalFirstInstGelCacheId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalFirstInstId() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGelExecutable> matchSet = new LinkedList<GiKbBuffGelExecutable>();
		Iterator<GiKbBuffGelExecutable> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGelExecutable> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGelExecutable)(schema.getTableGelExecutable().readDerivedByPIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId(),
				cur.getRequiredGelInstId() ));
			deleteGelExecutable( Authorization, cur );
		}
	}

	@Override
	public void deleteGelExecutableByLastInstIdx( IGiKbAuthorization Authorization,
		Long argLastInstTenantId,
		Long argLastInstGelCacheId,
		Long argLastInstId )
	{
		GiKbBuffGelSequenceByLastInstIdxKey key = (GiKbBuffGelSequenceByLastInstIdxKey)schema.getGiKbBuffFactory().getFactoryGelSequence().newByLastInstIdxKey();
		key.setOptionalLastInstTenantId( argLastInstTenantId );
		key.setOptionalLastInstGelCacheId( argLastInstGelCacheId );
		key.setOptionalLastInstId( argLastInstId );
		deleteGelExecutableByLastInstIdx( Authorization, key );
	}

	@Override
	public void deleteGelExecutableByLastInstIdx( IGiKbAuthorization Authorization,
		IGiKbGelSequenceByLastInstIdxKey argKey )
	{
		GiKbBuffGelExecutable cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalLastInstTenantId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalLastInstGelCacheId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalLastInstId() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGelExecutable> matchSet = new LinkedList<GiKbBuffGelExecutable>();
		Iterator<GiKbBuffGelExecutable> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGelExecutable> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGelExecutable)(schema.getTableGelExecutable().readDerivedByPIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId(),
				cur.getRequiredGelInstId() ));
			deleteGelExecutable( Authorization, cur );
		}
	}

	@Override
	public void deleteGelExecutableByPIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		GiKbBuffGelInstructionPKey key = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		key.setRequiredGelInstId( GelInstId );
		deleteGelExecutableByPIdx( Authorization, key );
	}

	@Override
	public void deleteGelExecutableByPIdx( IGiKbAuthorization Authorization,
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
		GiKbBuffGelExecutable cur;
		LinkedList<GiKbBuffGelExecutable> matchSet = new LinkedList<GiKbBuffGelExecutable>();
		Iterator<GiKbBuffGelExecutable> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGelExecutable> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGelExecutable)(schema.getTableGelExecutable().readDerivedByPIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId(),
				cur.getRequiredGelInstId() ));
			deleteGelExecutable( Authorization, cur );
		}
	}

	@Override
	public void deleteGelExecutableByTenantIdx( IGiKbAuthorization Authorization,
		long argTenantId )
	{
		GiKbBuffGelInstructionByTenantIdxKey key = (GiKbBuffGelInstructionByTenantIdxKey)schema.getGiKbBuffFactory().getFactoryGelInstruction().newByTenantIdxKey();
		key.setRequiredTenantId( argTenantId );
		deleteGelExecutableByTenantIdx( Authorization, key );
	}

	@Override
	public void deleteGelExecutableByTenantIdx( IGiKbAuthorization Authorization,
		IGiKbGelInstructionByTenantIdxKey argKey )
	{
		GiKbBuffGelExecutable cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGelExecutable> matchSet = new LinkedList<GiKbBuffGelExecutable>();
		Iterator<GiKbBuffGelExecutable> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGelExecutable> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGelExecutable)(schema.getTableGelExecutable().readDerivedByPIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId(),
				cur.getRequiredGelInstId() ));
			deleteGelExecutable( Authorization, cur );
		}
	}

	@Override
	public void deleteGelExecutableByGelCacheIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		long argGelCacheId )
	{
		GiKbBuffGelInstructionByGelCacheIdxKey key = (GiKbBuffGelInstructionByGelCacheIdxKey)schema.getGiKbBuffFactory().getFactoryGelInstruction().newByGelCacheIdxKey();
		key.setRequiredTenantId( argTenantId );
		key.setRequiredGelCacheId( argGelCacheId );
		deleteGelExecutableByGelCacheIdx( Authorization, key );
	}

	@Override
	public void deleteGelExecutableByGelCacheIdx( IGiKbAuthorization Authorization,
		IGiKbGelInstructionByGelCacheIdxKey argKey )
	{
		GiKbBuffGelExecutable cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGelExecutable> matchSet = new LinkedList<GiKbBuffGelExecutable>();
		Iterator<GiKbBuffGelExecutable> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGelExecutable> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGelExecutable)(schema.getTableGelExecutable().readDerivedByPIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId(),
				cur.getRequiredGelInstId() ));
			deleteGelExecutable( Authorization, cur );
		}
	}

	@Override
	public void deleteGelExecutableByChainIdx( IGiKbAuthorization Authorization,
		Long argChainInstTenantId,
		Long argChainInstGelCacheId,
		Long argChainInstGelInstId )
	{
		GiKbBuffGelInstructionByChainIdxKey key = (GiKbBuffGelInstructionByChainIdxKey)schema.getGiKbBuffFactory().getFactoryGelInstruction().newByChainIdxKey();
		key.setOptionalChainInstTenantId( argChainInstTenantId );
		key.setOptionalChainInstGelCacheId( argChainInstGelCacheId );
		key.setOptionalChainInstGelInstId( argChainInstGelInstId );
		deleteGelExecutableByChainIdx( Authorization, key );
	}

	@Override
	public void deleteGelExecutableByChainIdx( IGiKbAuthorization Authorization,
		IGiKbGelInstructionByChainIdxKey argKey )
	{
		GiKbBuffGelExecutable cur;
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
		LinkedList<GiKbBuffGelExecutable> matchSet = new LinkedList<GiKbBuffGelExecutable>();
		Iterator<GiKbBuffGelExecutable> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGelExecutable> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGelExecutable)(schema.getTableGelExecutable().readDerivedByPIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId(),
				cur.getRequiredGelInstId() ));
			deleteGelExecutable( Authorization, cur );
		}
	}
}
