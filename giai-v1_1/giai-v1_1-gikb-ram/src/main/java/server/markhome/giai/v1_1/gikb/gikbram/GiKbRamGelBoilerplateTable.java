
// Description: Java 25 in-memory RAM DbIO implementation for GelBoilerplate.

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
 *	GiKbRamGelBoilerplateTable in-memory RAM DbIO implementation
 *	for GelBoilerplate.
 */
public class GiKbRamGelBoilerplateTable
	implements IGiKbGelBoilerplateTable
{
	private IGiKbSchema schema;
	private Map< IGiKbGelInstructionPKey,
				GiKbBuffGelBoilerplate > dictByPKey
		= new HashMap< IGiKbGelInstructionPKey,
				GiKbBuffGelBoilerplate >();

	public GiKbRamGelBoilerplateTable( IGiKbSchema argSchema ) {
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
	public IGiKbGelBoilerplate createGelBoilerplate( IGiKbAuthorization Authorization,
		IGiKbGelBoilerplate iBuff )
	{
		final String S_ProcName = "createGelBoilerplate";
		
		GiKbBuffGelBoilerplate Buff = (GiKbBuffGelBoilerplate)(schema.getTableGelInstruction().createGelInstruction( Authorization,
			iBuff ));
		GiKbBuffGelInstructionPKey pkey = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		pkey = (GiKbBuffGelInstructionPKey)Buff.getPKey();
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

		if (Buff == null) {
			return( null );
		}
		else {
			int classCode = Buff.getClassCode();
			if (classCode == IGiKbGelBoilerplate.CLASS_CODE) {
				GiKbBuffGelBoilerplate retbuff = ((GiKbBuffGelBoilerplate)(schema.getGiKbBuffFactory().getFactoryGelBoilerplate().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else if (classCode == IGiKbGelError.CLASS_CODE) {
				GiKbBuffGelError retbuff = ((GiKbBuffGelError)(schema.getGiKbBuffFactory().getFactoryGelError().newRec()));
				retbuff.set((IGiKbGelError)Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public IGiKbGelBoilerplate readDerived( IGiKbAuthorization Authorization,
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

	public IGiKbGelBoilerplate readDerived( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey PKey )
	{
		final String S_ProcName = "GiKbRamGelBoilerplate.readDerived";
		GiKbBuffGelInstructionPKey key = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredGelCacheId( PKey.getRequiredGelCacheId() );
		key.setRequiredGelInstId( PKey.getRequiredGelInstId() );
		IGiKbGelBoilerplate buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGelBoilerplate lockDerived( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey PKey )
	{
		final String S_ProcName = "GiKbRamGelBoilerplate.lockDerived";
		GiKbBuffGelInstructionPKey key = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredGelCacheId( PKey.getRequiredGelCacheId() );
		key.setRequiredGelInstId( PKey.getRequiredGelInstId() );
		IGiKbGelBoilerplate buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGelBoilerplate[] readAllDerived( IGiKbAuthorization Authorization ) {
		final String S_ProcName = "GiKbRamGelBoilerplate.readAllDerived";
		IGiKbGelBoilerplate[] retList = new IGiKbGelBoilerplate[ dictByPKey.values().size() ];
		Iterator< GiKbBuffGelBoilerplate > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public IGiKbGelBoilerplate[] readDerivedByTenantIdx( IGiKbAuthorization Authorization,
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
			ArrayList<IGiKbGelBoilerplate> filteredList = new ArrayList<IGiKbGelBoilerplate>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IGiKbGelBoilerplate ) ) {
					filteredList.add( (IGiKbGelBoilerplate)buff );
				}
			}
			return( filteredList.toArray( new IGiKbGelBoilerplate[0] ) );
		}
	}

	@Override
	public IGiKbGelBoilerplate[] readDerivedByGelCacheIdx( IGiKbAuthorization Authorization,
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
			ArrayList<IGiKbGelBoilerplate> filteredList = new ArrayList<IGiKbGelBoilerplate>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IGiKbGelBoilerplate ) ) {
					filteredList.add( (IGiKbGelBoilerplate)buff );
				}
			}
			return( filteredList.toArray( new IGiKbGelBoilerplate[0] ) );
		}
	}

	@Override
	public IGiKbGelBoilerplate[] readDerivedByChainIdx( IGiKbAuthorization Authorization,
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
			ArrayList<IGiKbGelBoilerplate> filteredList = new ArrayList<IGiKbGelBoilerplate>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IGiKbGelBoilerplate ) ) {
					filteredList.add( (IGiKbGelBoilerplate)buff );
				}
			}
			return( filteredList.toArray( new IGiKbGelBoilerplate[0] ) );
		}
	}

	@Override
	public IGiKbGelBoilerplate readDerivedByPIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		final String S_ProcName = "GiKbRamGelInstruction.readDerivedByPIdx() ";
		GiKbBuffGelInstructionPKey key = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		key.setRequiredGelInstId( GelInstId );
		IGiKbGelBoilerplate buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGelBoilerplate readRec( IGiKbAuthorization Authorization,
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
	public IGiKbGelBoilerplate readRec( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey PKey )
	{
		final String S_ProcName = "GiKbRamGelBoilerplate.readRec";
		IGiKbGelBoilerplate buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbGelBoilerplate.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGelBoilerplate lockRec( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey PKey )
	{
		final String S_ProcName = "lockRec";
		IGiKbGelBoilerplate buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbGelBoilerplate.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGelBoilerplate[] readAllRec( IGiKbAuthorization Authorization )
	{
		final String S_ProcName = "GiKbRamGelBoilerplate.readAllRec";
		IGiKbGelBoilerplate buff;
		ArrayList<IGiKbGelBoilerplate> filteredList = new ArrayList<IGiKbGelBoilerplate>();
		IGiKbGelBoilerplate[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelBoilerplate.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new IGiKbGelBoilerplate[0] ) );
	}

	@Override
	public IGiKbGelBoilerplate readRecByPIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		final String S_ProcName = "GiKbRamGelInstruction.readRecByPIdx() ";
		IGiKbGelBoilerplate buff = readDerivedByPIdx( Authorization,
			TenantId,
			GelCacheId,
			GelInstId );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelInstruction.CLASS_CODE ) ) {
			return( (IGiKbGelBoilerplate)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbGelBoilerplate[] readRecByTenantIdx( IGiKbAuthorization Authorization,
		long TenantId )
	{
		final String S_ProcName = "GiKbRamGelInstruction.readRecByTenantIdx() ";
		IGiKbGelBoilerplate buff;
		ArrayList<IGiKbGelBoilerplate> filteredList = new ArrayList<IGiKbGelBoilerplate>();
		IGiKbGelBoilerplate[] buffList = readDerivedByTenantIdx( Authorization,
			TenantId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelInstruction.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGelBoilerplate)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGelBoilerplate[0] ) );
	}

	@Override
	public IGiKbGelBoilerplate[] readRecByGelCacheIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId )
	{
		final String S_ProcName = "GiKbRamGelInstruction.readRecByGelCacheIdx() ";
		IGiKbGelBoilerplate buff;
		ArrayList<IGiKbGelBoilerplate> filteredList = new ArrayList<IGiKbGelBoilerplate>();
		IGiKbGelBoilerplate[] buffList = readDerivedByGelCacheIdx( Authorization,
			TenantId,
			GelCacheId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelInstruction.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGelBoilerplate)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGelBoilerplate[0] ) );
	}

	@Override
	public IGiKbGelBoilerplate[] readRecByChainIdx( IGiKbAuthorization Authorization,
		Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId )
	{
		final String S_ProcName = "GiKbRamGelInstruction.readRecByChainIdx() ";
		IGiKbGelBoilerplate buff;
		ArrayList<IGiKbGelBoilerplate> filteredList = new ArrayList<IGiKbGelBoilerplate>();
		IGiKbGelBoilerplate[] buffList = readDerivedByChainIdx( Authorization,
			ChainInstTenantId,
			ChainInstGelCacheId,
			ChainInstGelInstId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelInstruction.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGelBoilerplate)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGelBoilerplate[0] ) );
	}

	@Override
	public IGiKbGelBoilerplate updateGelBoilerplate( IGiKbAuthorization Authorization,
		IGiKbGelBoilerplate iBuff )
	{
		GiKbBuffGelBoilerplate Buff = (GiKbBuffGelBoilerplate)(schema.getTableGelInstruction().updateGelInstruction( Authorization,	iBuff ));
		GiKbBuffGelInstructionPKey pkey = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		pkey = (GiKbBuffGelInstructionPKey)Buff.getPKey();
		GiKbBuffGelBoilerplate existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updateGelBoilerplate",
				"Existing record not found",
				"Existing record not found",
				"GelBoilerplate",
				"GelBoilerplate",
				pkey );
		}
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
						"updateGelBoilerplate",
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

		Map< GiKbBuffGelInstructionPKey, GiKbBuffGelBoilerplate > subdict;

		dictByPKey.remove( pkey );
		dictByPKey.put( pkey, Buff );

		return(Buff);
	}

	@Override
	public void deleteGelBoilerplate( IGiKbAuthorization Authorization,
		IGiKbGelBoilerplate iBuff )
	{
		final String S_ProcName = "GiKbRamGelBoilerplateTable.deleteGelBoilerplate() ";
		GiKbBuffGelBoilerplate Buff = (GiKbBuffGelBoilerplate)ensureRec(iBuff);
		int classCode;
		GiKbBuffGelInstructionPKey pkey = (GiKbBuffGelInstructionPKey)(Buff.getPKey());
		GiKbBuffGelBoilerplate existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deleteGelBoilerplate",
				pkey );
		}
		// Validate reverse foreign keys

		if( schema.getTableGelError().readDerivedByPIdx( Authorization,
					existing.getRequiredTenantId(),
					existing.getRequiredGelCacheId(),
					existing.getRequiredGelInstId() ) != null )
		{
			throw new CFDependentsDetectedException( getClass(),
				"deleteGelBoilerplate",
				"Superclass",
				"Superclass",
				"SuperClass",
				"SuperClass",
				"GelError",
				"GelError",
				pkey );
		}

		// Delete is valid
		Map< GiKbBuffGelInstructionPKey, GiKbBuffGelBoilerplate > subdict;

		dictByPKey.remove( pkey );

		schema.getTableGelInstruction().deleteGelInstruction( Authorization,
			Buff );
	}
	@Override
	public void deleteGelBoilerplateByPIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		GiKbBuffGelInstructionPKey key = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		key.setRequiredGelInstId( GelInstId );
		deleteGelBoilerplateByPIdx( Authorization, key );
	}

	@Override
	public void deleteGelBoilerplateByPIdx( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey PKey )
	{
		final String S_ProcName = "deleteGelBoilerplateByPIdx";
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
		GiKbBuffGelBoilerplate cur;
		LinkedList<GiKbBuffGelBoilerplate> matchSet = new LinkedList<GiKbBuffGelBoilerplate>();
		Iterator<GiKbBuffGelBoilerplate> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGelBoilerplate> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGelBoilerplate)(schema.getTableGelBoilerplate().readDerivedByPIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId(),
				cur.getRequiredGelInstId() ));
			int subClassCode = cur.getClassCode();
			if( IGiKbGelBoilerplate.CLASS_CODE == subClassCode ) {
				schema.getTableGelBoilerplate().deleteGelBoilerplate( Authorization, cur );
			}
			else if( IGiKbGelError.CLASS_CODE == subClassCode ) {
				schema.getTableGelError().deleteGelError( Authorization, (IGiKbGelError)cur );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-delete-by-suffix-class-walker-", (Integer)subClassCode, "Classcode not recognized: " + Integer.toString(subClassCode));
			}
		}
	}

	@Override
	public void deleteGelBoilerplateByTenantIdx( IGiKbAuthorization Authorization,
		long argTenantId )
	{
		GiKbBuffGelInstructionByTenantIdxKey key = (GiKbBuffGelInstructionByTenantIdxKey)schema.getGiKbBuffFactory().getFactoryGelInstruction().newByTenantIdxKey();
		key.setRequiredTenantId( argTenantId );
		deleteGelBoilerplateByTenantIdx( Authorization, key );
	}

	@Override
	public void deleteGelBoilerplateByTenantIdx( IGiKbAuthorization Authorization,
		IGiKbGelInstructionByTenantIdxKey argKey )
	{
		final String S_ProcName = "deleteGelBoilerplateByTenantIdx";
		GiKbBuffGelBoilerplate cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGelBoilerplate> matchSet = new LinkedList<GiKbBuffGelBoilerplate>();
		Iterator<GiKbBuffGelBoilerplate> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGelBoilerplate> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGelBoilerplate)(schema.getTableGelBoilerplate().readDerivedByPIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId(),
				cur.getRequiredGelInstId() ));
			int subClassCode = cur.getClassCode();
			if( IGiKbGelBoilerplate.CLASS_CODE == subClassCode ) {
				schema.getTableGelBoilerplate().deleteGelBoilerplate( Authorization, cur );
			}
			else if( IGiKbGelError.CLASS_CODE == subClassCode ) {
				schema.getTableGelError().deleteGelError( Authorization, (IGiKbGelError)cur );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-delete-by-suffix-class-walker-", (Integer)subClassCode, "Classcode not recognized: " + Integer.toString(subClassCode));
			}
		}
	}

	@Override
	public void deleteGelBoilerplateByGelCacheIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		long argGelCacheId )
	{
		GiKbBuffGelInstructionByGelCacheIdxKey key = (GiKbBuffGelInstructionByGelCacheIdxKey)schema.getGiKbBuffFactory().getFactoryGelInstruction().newByGelCacheIdxKey();
		key.setRequiredTenantId( argTenantId );
		key.setRequiredGelCacheId( argGelCacheId );
		deleteGelBoilerplateByGelCacheIdx( Authorization, key );
	}

	@Override
	public void deleteGelBoilerplateByGelCacheIdx( IGiKbAuthorization Authorization,
		IGiKbGelInstructionByGelCacheIdxKey argKey )
	{
		final String S_ProcName = "deleteGelBoilerplateByGelCacheIdx";
		GiKbBuffGelBoilerplate cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGelBoilerplate> matchSet = new LinkedList<GiKbBuffGelBoilerplate>();
		Iterator<GiKbBuffGelBoilerplate> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGelBoilerplate> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGelBoilerplate)(schema.getTableGelBoilerplate().readDerivedByPIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId(),
				cur.getRequiredGelInstId() ));
			int subClassCode = cur.getClassCode();
			if( IGiKbGelBoilerplate.CLASS_CODE == subClassCode ) {
				schema.getTableGelBoilerplate().deleteGelBoilerplate( Authorization, cur );
			}
			else if( IGiKbGelError.CLASS_CODE == subClassCode ) {
				schema.getTableGelError().deleteGelError( Authorization, (IGiKbGelError)cur );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-delete-by-suffix-class-walker-", (Integer)subClassCode, "Classcode not recognized: " + Integer.toString(subClassCode));
			}
		}
	}

	@Override
	public void deleteGelBoilerplateByChainIdx( IGiKbAuthorization Authorization,
		Long argChainInstTenantId,
		Long argChainInstGelCacheId,
		Long argChainInstGelInstId )
	{
		GiKbBuffGelInstructionByChainIdxKey key = (GiKbBuffGelInstructionByChainIdxKey)schema.getGiKbBuffFactory().getFactoryGelInstruction().newByChainIdxKey();
		key.setOptionalChainInstTenantId( argChainInstTenantId );
		key.setOptionalChainInstGelCacheId( argChainInstGelCacheId );
		key.setOptionalChainInstGelInstId( argChainInstGelInstId );
		deleteGelBoilerplateByChainIdx( Authorization, key );
	}

	@Override
	public void deleteGelBoilerplateByChainIdx( IGiKbAuthorization Authorization,
		IGiKbGelInstructionByChainIdxKey argKey )
	{
		final String S_ProcName = "deleteGelBoilerplateByChainIdx";
		GiKbBuffGelBoilerplate cur;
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
		LinkedList<GiKbBuffGelBoilerplate> matchSet = new LinkedList<GiKbBuffGelBoilerplate>();
		Iterator<GiKbBuffGelBoilerplate> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGelBoilerplate> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGelBoilerplate)(schema.getTableGelBoilerplate().readDerivedByPIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId(),
				cur.getRequiredGelInstId() ));
			int subClassCode = cur.getClassCode();
			if( IGiKbGelBoilerplate.CLASS_CODE == subClassCode ) {
				schema.getTableGelBoilerplate().deleteGelBoilerplate( Authorization, cur );
			}
			else if( IGiKbGelError.CLASS_CODE == subClassCode ) {
				schema.getTableGelError().deleteGelError( Authorization, (IGiKbGelError)cur );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-delete-by-suffix-class-walker-", (Integer)subClassCode, "Classcode not recognized: " + Integer.toString(subClassCode));
			}
		}
	}
}
