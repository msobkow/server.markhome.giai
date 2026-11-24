
// Description: Java 25 in-memory RAM DbIO implementation for RuleType.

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
 *	GiKbRamRuleTypeTable in-memory RAM DbIO implementation
 *	for RuleType.
 */
public class GiKbRamRuleTypeTable
	implements IGiKbRuleTypeTable
{
	private IGiKbSchema schema;
	private Map< $implCommaIJavaOptAtomType$,
				GiKbBuffRuleType > dictByPKey
		= new HashMap< $implCommaIJavaOptAtomType$,
				GiKbBuffRuleType >();
	private Map< GiKbBuffRuleTypeByNameIdxKey,
			GiKbBuffRuleType > dictByNameIdx
		= new HashMap< GiKbBuffRuleTypeByNameIdxKey,
			GiKbBuffRuleType >();

	public GiKbRamRuleTypeTable( IGiKbSchema argSchema ) {
		schema = argSchema;
	}

	public GiKbBuffRuleType ensureRec(IGiKbRuleType rec) {
		return (((GiKbBuffRuleTypeFactoryService)(schema.getGiKbBuffFactory().getFactoryRuleType())).ensureRec(rec));
	}

	@Override
	public IGiKbRuleType createRuleType( IGiKbAuthorization Authorization,
		IGiKbRuleType iBuff )
	{
		final String S_ProcName = "createRuleType";
		
		GiKbBuffRuleType Buff = (GiKbBuffRuleType)ensureRec(iBuff);
		$implCommaIJavaOptAtomType$ pkey;
		pkey = schema.nextRuleTypeIdGen();
		Buff.setRequiredId( pkey );
		GiKbBuffRuleTypeByNameIdxKey keyNameIdx = (GiKbBuffRuleTypeByNameIdxKey)schema.getGiKbBuffFactory().getFactoryRuleType().newByNameIdxKey();
		keyNameIdx.setRequiredName( Buff.getRequiredName() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		if( dictByNameIdx.containsKey( keyNameIdx ) ) {
			throw new CFUniqueIndexViolationException( getClass(),
				S_ProcName,
				"RuleTypeName",
				"RuleTypeName",
				keyNameIdx );
		}

		// Validate foreign keys

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		dictByNameIdx.put( keyNameIdx, Buff );

		if (Buff == null) {
			return( null );
		}
		else {
			int classCode = Buff.getClassCode();
			if (classCode == IGiKbRuleType.CLASS_CODE) {
				GiKbBuffRuleType retbuff = ((GiKbBuffRuleType)(schema.getGiKbBuffFactory().getFactoryRuleType().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public IGiKbRuleType readDerived( IGiKbAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "GiKbRamRuleType.readDerived";
		IGiKbRuleType buff;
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
	public IGiKbRuleType lockDerived( IGiKbAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "GiKbRamRuleType.lockDerived";
		IGiKbRuleType buff;
		if( dictByPKey.containsKey( PKey ) ) {
			buff = dictByPKey.get( PKey );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbRuleType[] readAllDerived( IGiKbAuthorization Authorization ) {
		final String S_ProcName = "GiKbRamRuleType.readAllDerived";
		IGiKbRuleType[] retList = new IGiKbRuleType[ dictByPKey.values().size() ];
		Iterator< GiKbBuffRuleType > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public IGiKbRuleType readDerivedByNameIdx( IGiKbAuthorization Authorization,
		String Name )
	{
		final String S_ProcName = "GiKbRamRuleType.readDerivedByNameIdx";
		GiKbBuffRuleTypeByNameIdxKey key = (GiKbBuffRuleTypeByNameIdxKey)schema.getGiKbBuffFactory().getFactoryRuleType().newByNameIdxKey();

		key.setRequiredName( Name );
		IGiKbRuleType buff;
		if( dictByNameIdx.containsKey( key ) ) {
			buff = dictByNameIdx.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbRuleType readDerivedByIdIdx( IGiKbAuthorization Authorization,
		short Id )
	{
		final String S_ProcName = "GiKbRamRuleType.readDerivedByIdIdx() ";
		IGiKbRuleType buff;
		if( dictByPKey.containsKey( Id ) ) {
			buff = dictByPKey.get( Id );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbRuleType readRec( IGiKbAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "GiKbRamRuleType.readRec";
		IGiKbRuleType buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbRuleType.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbRuleType lockRec( IGiKbAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "lockRec";
		IGiKbRuleType buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbRuleType.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbRuleType[] readAllRec( IGiKbAuthorization Authorization )
	{
		final String S_ProcName = "GiKbRamRuleType.readAllRec";
		IGiKbRuleType buff;
		ArrayList<IGiKbRuleType> filteredList = new ArrayList<IGiKbRuleType>();
		IGiKbRuleType[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbRuleType.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new IGiKbRuleType[0] ) );
	}

	@Override
	public IGiKbRuleType readRecByIdIdx( IGiKbAuthorization Authorization,
		short Id )
	{
		final String S_ProcName = "GiKbRamRuleType.readRecByIdIdx() ";
		IGiKbRuleType buff = readDerivedByIdIdx( Authorization,
			Id );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbRuleType.CLASS_CODE ) ) {
			return( (IGiKbRuleType)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbRuleType readRecByNameIdx( IGiKbAuthorization Authorization,
		String Name )
	{
		final String S_ProcName = "GiKbRamRuleType.readRecByNameIdx() ";
		IGiKbRuleType buff = readDerivedByNameIdx( Authorization,
			Name );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbRuleType.CLASS_CODE ) ) {
			return( (IGiKbRuleType)buff );
		}
		else {
			return( null );
		}
	}

	public IGiKbRuleType updateRuleType( IGiKbAuthorization Authorization,
		IGiKbRuleType iBuff )
	{
		GiKbBuffRuleType Buff = (GiKbBuffRuleType)ensureRec(iBuff);
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)Buff.getPKey();
		GiKbBuffRuleType existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updateRuleType",
				"Existing record not found",
				"Existing record not found",
				"RuleType",
				"RuleType",
				pkey );
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() ) {
			throw new CFCollisionDetectedException( getClass(),
				"updateRuleType",
				pkey );
		}
		Buff.setRequiredRevision( Buff.getRequiredRevision() + 1 );
		GiKbBuffRuleTypeByNameIdxKey existingKeyNameIdx = (GiKbBuffRuleTypeByNameIdxKey)schema.getGiKbBuffFactory().getFactoryRuleType().newByNameIdxKey();
		existingKeyNameIdx.setRequiredName( existing.getRequiredName() );

		GiKbBuffRuleTypeByNameIdxKey newKeyNameIdx = (GiKbBuffRuleTypeByNameIdxKey)schema.getGiKbBuffFactory().getFactoryRuleType().newByNameIdxKey();
		newKeyNameIdx.setRequiredName( Buff.getRequiredName() );

		// Check unique indexes

		if( ! existingKeyNameIdx.equals( newKeyNameIdx ) ) {
			if( dictByNameIdx.containsKey( newKeyNameIdx ) ) {
				throw new CFUniqueIndexViolationException( getClass(),
					"updateRuleType",
					"RuleTypeName",
					"RuleTypeName",
					newKeyNameIdx );
			}
		}

		// Validate foreign keys

		// Update is valid

		Map< $implCommaIJavaOptAtomType$, GiKbBuffRuleType > subdict;

		dictByPKey.remove( pkey );
		dictByPKey.put( pkey, Buff );

		dictByNameIdx.remove( existingKeyNameIdx );
		dictByNameIdx.put( newKeyNameIdx, Buff );

		return(Buff);
	}

	@Override
	public void deleteRuleType( IGiKbAuthorization Authorization,
		IGiKbRuleType iBuff )
	{
		final String S_ProcName = "GiKbRamRuleTypeTable.deleteRuleType() ";
		GiKbBuffRuleType Buff = (GiKbBuffRuleType)ensureRec(iBuff);
		int classCode;
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)(Buff.getPKey());
		GiKbBuffRuleType existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deleteRuleType",
				pkey );
		}
		GiKbBuffRuleTypeByNameIdxKey keyNameIdx = (GiKbBuffRuleTypeByNameIdxKey)schema.getGiKbBuffFactory().getFactoryRuleType().newByNameIdxKey();
		keyNameIdx.setRequiredName( existing.getRequiredName() );

		// Validate reverse foreign keys

		if( schema.getTableGenItem().readDerivedByRuleTypeIdx( Authorization,
					existing.getRequiredId() ).length > 0 )
		{
			throw new CFDependentsDetectedException( getClass(),
				"deleteRuleType",
				"Lookup",
				"Lookup",
				"RuleType",
				"RuleType",
				"GenItem",
				"GenItem",
				pkey );
		}

		// Delete is valid
		Map< $implCommaIJavaOptAtomType$, GiKbBuffRuleType > subdict;

		dictByPKey.remove( pkey );

		dictByNameIdx.remove( keyNameIdx );

	}
	@Override
	public void deleteRuleTypeByIdIdx( IGiKbAuthorization Authorization,
		$implCommaIJavaOptAtomType$ argKey )
	{
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		GiKbBuffRuleType cur;
		LinkedList<GiKbBuffRuleType> matchSet = new LinkedList<GiKbBuffRuleType>();
		Iterator<GiKbBuffRuleType> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffRuleType> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffRuleType)(schema.getTableRuleType().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteRuleType( Authorization, cur );
		}
	}

	@Override
	public void deleteRuleTypeByNameIdx( IGiKbAuthorization Authorization,
		String argName )
	{
		GiKbBuffRuleTypeByNameIdxKey key = (GiKbBuffRuleTypeByNameIdxKey)schema.getGiKbBuffFactory().getFactoryRuleType().newByNameIdxKey();
		key.setRequiredName( argName );
		deleteRuleTypeByNameIdx( Authorization, key );
	}

	@Override
	public void deleteRuleTypeByNameIdx( IGiKbAuthorization Authorization,
		IGiKbRuleTypeByNameIdxKey argKey )
	{
		GiKbBuffRuleType cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffRuleType> matchSet = new LinkedList<GiKbBuffRuleType>();
		Iterator<GiKbBuffRuleType> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffRuleType> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffRuleType)(schema.getTableRuleType().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteRuleType( Authorization, cur );
		}
	}
}
