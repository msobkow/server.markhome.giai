
// Description: Java 25 in-memory RAM DbIO implementation for Tool.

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
 *	GiKbRamToolTable in-memory RAM DbIO implementation
 *	for Tool.
 */
public class GiKbRamToolTable
	implements IGiKbToolTable
{
	private IGiKbSchema schema;
	private Map< $implCommaIJavaOptAtomType$,
				GiKbBuffTool > dictByPKey
		= new HashMap< $implCommaIJavaOptAtomType$,
				GiKbBuffTool >();
	private Map< GiKbBuffToolByNameIdxKey,
			GiKbBuffTool > dictByNameIdx
		= new HashMap< GiKbBuffToolByNameIdxKey,
			GiKbBuffTool >();
	private Map< GiKbBuffToolByReplacesIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					GiKbBuffTool >> dictByReplacesIdx
		= new HashMap< GiKbBuffToolByReplacesIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					GiKbBuffTool >>();

	public GiKbRamToolTable( IGiKbSchema argSchema ) {
		schema = argSchema;
	}

	public GiKbBuffTool ensureRec(IGiKbTool rec) {
		return (((GiKbBuffToolFactoryService)(schema.getGiKbBuffFactory().getFactoryTool())).ensureRec(rec));
	}

	@Override
	public IGiKbTool createTool( IGiKbAuthorization Authorization,
		IGiKbTool iBuff )
	{
		final String S_ProcName = "createTool";
		
		GiKbBuffTool Buff = (GiKbBuffTool)ensureRec(iBuff);
		$implCommaIJavaOptAtomType$ pkey;
		pkey = schema.nextToolIdGen();
		Buff.setRequiredId( pkey );
		GiKbBuffToolByNameIdxKey keyNameIdx = (GiKbBuffToolByNameIdxKey)schema.getGiKbBuffFactory().getFactoryTool().newByNameIdxKey();
		keyNameIdx.setRequiredName( Buff.getRequiredName() );

		GiKbBuffToolByReplacesIdxKey keyReplacesIdx = (GiKbBuffToolByReplacesIdxKey)schema.getGiKbBuffFactory().getFactoryTool().newByReplacesIdxKey();
		keyReplacesIdx.setOptionalReplacesId( Buff.getOptionalReplacesId() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		if( dictByNameIdx.containsKey( keyNameIdx ) ) {
			throw new CFUniqueIndexViolationException( getClass(),
				S_ProcName,
				"ToolName",
				"ToolName",
				keyNameIdx );
		}

		// Validate foreign keys

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		dictByNameIdx.put( keyNameIdx, Buff );

		Map< $implCommaIJavaOptAtomType$, GiKbBuffTool > subdictReplacesIdx;
		if( dictByReplacesIdx.containsKey( keyReplacesIdx ) ) {
			subdictReplacesIdx = dictByReplacesIdx.get( keyReplacesIdx );
		}
		else {
			subdictReplacesIdx = new HashMap< $implCommaIJavaOptAtomType$, GiKbBuffTool >();
			dictByReplacesIdx.put( keyReplacesIdx, subdictReplacesIdx );
		}
		subdictReplacesIdx.put( pkey, Buff );

		if (Buff == null) {
			return( null );
		}
		else {
			int classCode = Buff.getClassCode();
			if (classCode == IGiKbTool.CLASS_CODE) {
				GiKbBuffTool retbuff = ((GiKbBuffTool)(schema.getGiKbBuffFactory().getFactoryTool().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public IGiKbTool readDerived( IGiKbAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "GiKbRamTool.readDerived";
		IGiKbTool buff;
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
	public IGiKbTool lockDerived( IGiKbAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "GiKbRamTool.lockDerived";
		IGiKbTool buff;
		if( dictByPKey.containsKey( PKey ) ) {
			buff = dictByPKey.get( PKey );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbTool[] readAllDerived( IGiKbAuthorization Authorization ) {
		final String S_ProcName = "GiKbRamTool.readAllDerived";
		IGiKbTool[] retList = new IGiKbTool[ dictByPKey.values().size() ];
		Iterator< GiKbBuffTool > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public IGiKbTool readDerivedByNameIdx( IGiKbAuthorization Authorization,
		String Name )
	{
		final String S_ProcName = "GiKbRamTool.readDerivedByNameIdx";
		GiKbBuffToolByNameIdxKey key = (GiKbBuffToolByNameIdxKey)schema.getGiKbBuffFactory().getFactoryTool().newByNameIdxKey();

		key.setRequiredName( Name );
		IGiKbTool buff;
		if( dictByNameIdx.containsKey( key ) ) {
			buff = dictByNameIdx.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbTool[] readDerivedByReplacesIdx( IGiKbAuthorization Authorization,
		Short ReplacesId )
	{
		final String S_ProcName = "GiKbRamTool.readDerivedByReplacesIdx";
		GiKbBuffToolByReplacesIdxKey key = (GiKbBuffToolByReplacesIdxKey)schema.getGiKbBuffFactory().getFactoryTool().newByReplacesIdxKey();

		key.setOptionalReplacesId( ReplacesId );
		IGiKbTool[] recArray;
		if( dictByReplacesIdx.containsKey( key ) ) {
			Map< $implCommaIJavaOptAtomType$, GiKbBuffTool > subdictReplacesIdx
				= dictByReplacesIdx.get( key );
			recArray = new IGiKbTool[ subdictReplacesIdx.size() ];
			Iterator< GiKbBuffTool > iter = subdictReplacesIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< $implCommaIJavaOptAtomType$, GiKbBuffTool > subdictReplacesIdx
				= new HashMap< $implCommaIJavaOptAtomType$, GiKbBuffTool >();
			dictByReplacesIdx.put( key, subdictReplacesIdx );
			recArray = new IGiKbTool[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbTool readDerivedByIdIdx( IGiKbAuthorization Authorization,
		short Id )
	{
		final String S_ProcName = "GiKbRamTool.readDerivedByIdIdx() ";
		IGiKbTool buff;
		if( dictByPKey.containsKey( Id ) ) {
			buff = dictByPKey.get( Id );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbTool readRec( IGiKbAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "GiKbRamTool.readRec";
		IGiKbTool buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbTool.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbTool lockRec( IGiKbAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "lockRec";
		IGiKbTool buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbTool.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbTool[] readAllRec( IGiKbAuthorization Authorization )
	{
		final String S_ProcName = "GiKbRamTool.readAllRec";
		IGiKbTool buff;
		ArrayList<IGiKbTool> filteredList = new ArrayList<IGiKbTool>();
		IGiKbTool[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbTool.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new IGiKbTool[0] ) );
	}

	@Override
	public IGiKbTool readRecByIdIdx( IGiKbAuthorization Authorization,
		short Id )
	{
		final String S_ProcName = "GiKbRamTool.readRecByIdIdx() ";
		IGiKbTool buff = readDerivedByIdIdx( Authorization,
			Id );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbTool.CLASS_CODE ) ) {
			return( (IGiKbTool)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbTool readRecByNameIdx( IGiKbAuthorization Authorization,
		String Name )
	{
		final String S_ProcName = "GiKbRamTool.readRecByNameIdx() ";
		IGiKbTool buff = readDerivedByNameIdx( Authorization,
			Name );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbTool.CLASS_CODE ) ) {
			return( (IGiKbTool)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbTool[] readRecByReplacesIdx( IGiKbAuthorization Authorization,
		Short ReplacesId )
	{
		final String S_ProcName = "GiKbRamTool.readRecByReplacesIdx() ";
		IGiKbTool buff;
		ArrayList<IGiKbTool> filteredList = new ArrayList<IGiKbTool>();
		IGiKbTool[] buffList = readDerivedByReplacesIdx( Authorization,
			ReplacesId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbTool.CLASS_CODE ) ) {
				filteredList.add( (IGiKbTool)buff );
			}
		}
		return( filteredList.toArray( new IGiKbTool[0] ) );
	}

	public IGiKbTool updateTool( IGiKbAuthorization Authorization,
		IGiKbTool iBuff )
	{
		GiKbBuffTool Buff = (GiKbBuffTool)ensureRec(iBuff);
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)Buff.getPKey();
		GiKbBuffTool existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updateTool",
				"Existing record not found",
				"Existing record not found",
				"Tool",
				"Tool",
				pkey );
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() ) {
			throw new CFCollisionDetectedException( getClass(),
				"updateTool",
				pkey );
		}
		Buff.setRequiredRevision( Buff.getRequiredRevision() + 1 );
		GiKbBuffToolByNameIdxKey existingKeyNameIdx = (GiKbBuffToolByNameIdxKey)schema.getGiKbBuffFactory().getFactoryTool().newByNameIdxKey();
		existingKeyNameIdx.setRequiredName( existing.getRequiredName() );

		GiKbBuffToolByNameIdxKey newKeyNameIdx = (GiKbBuffToolByNameIdxKey)schema.getGiKbBuffFactory().getFactoryTool().newByNameIdxKey();
		newKeyNameIdx.setRequiredName( Buff.getRequiredName() );

		GiKbBuffToolByReplacesIdxKey existingKeyReplacesIdx = (GiKbBuffToolByReplacesIdxKey)schema.getGiKbBuffFactory().getFactoryTool().newByReplacesIdxKey();
		existingKeyReplacesIdx.setOptionalReplacesId( existing.getOptionalReplacesId() );

		GiKbBuffToolByReplacesIdxKey newKeyReplacesIdx = (GiKbBuffToolByReplacesIdxKey)schema.getGiKbBuffFactory().getFactoryTool().newByReplacesIdxKey();
		newKeyReplacesIdx.setOptionalReplacesId( Buff.getOptionalReplacesId() );

		// Check unique indexes

		if( ! existingKeyNameIdx.equals( newKeyNameIdx ) ) {
			if( dictByNameIdx.containsKey( newKeyNameIdx ) ) {
				throw new CFUniqueIndexViolationException( getClass(),
					"updateTool",
					"ToolName",
					"ToolName",
					newKeyNameIdx );
			}
		}

		// Validate foreign keys

		// Update is valid

		Map< $implCommaIJavaOptAtomType$, GiKbBuffTool > subdict;

		dictByPKey.remove( pkey );
		dictByPKey.put( pkey, Buff );

		dictByNameIdx.remove( existingKeyNameIdx );
		dictByNameIdx.put( newKeyNameIdx, Buff );

		subdict = dictByReplacesIdx.get( existingKeyReplacesIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByReplacesIdx.containsKey( newKeyReplacesIdx ) ) {
			subdict = dictByReplacesIdx.get( newKeyReplacesIdx );
		}
		else {
			subdict = new HashMap< $implCommaIJavaOptAtomType$, GiKbBuffTool >();
			dictByReplacesIdx.put( newKeyReplacesIdx, subdict );
		}
		subdict.put( pkey, Buff );

		return(Buff);
	}

	@Override
	public void deleteTool( IGiKbAuthorization Authorization,
		IGiKbTool iBuff )
	{
		final String S_ProcName = "GiKbRamToolTable.deleteTool() ";
		GiKbBuffTool Buff = (GiKbBuffTool)ensureRec(iBuff);
		int classCode;
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)(Buff.getPKey());
		GiKbBuffTool existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deleteTool",
				pkey );
		}
		GiKbBuffToolByNameIdxKey keyNameIdx = (GiKbBuffToolByNameIdxKey)schema.getGiKbBuffFactory().getFactoryTool().newByNameIdxKey();
		keyNameIdx.setRequiredName( existing.getRequiredName() );

		GiKbBuffToolByReplacesIdxKey keyReplacesIdx = (GiKbBuffToolByReplacesIdxKey)schema.getGiKbBuffFactory().getFactoryTool().newByReplacesIdxKey();
		keyReplacesIdx.setOptionalReplacesId( existing.getOptionalReplacesId() );

		// Validate reverse foreign keys

		if( schema.getTableToolSet().readDerivedByTool0Idx( Authorization,
					existing.getRequiredId() ).length > 0 )
		{
			throw new CFDependentsDetectedException( getClass(),
				"deleteTool",
				"Lookup",
				"Lookup",
				"Tool0",
				"Tool0",
				"ToolSet",
				"ToolSet",
				pkey );
		}

		// Delete is valid
		Map< $implCommaIJavaOptAtomType$, GiKbBuffTool > subdict;

		dictByPKey.remove( pkey );

		dictByNameIdx.remove( keyNameIdx );

		subdict = dictByReplacesIdx.get( keyReplacesIdx );
		subdict.remove( pkey );

	}
	@Override
	public void deleteToolByIdIdx( IGiKbAuthorization Authorization,
		$implCommaIJavaOptAtomType$ argKey )
	{
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		GiKbBuffTool cur;
		LinkedList<GiKbBuffTool> matchSet = new LinkedList<GiKbBuffTool>();
		Iterator<GiKbBuffTool> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffTool> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffTool)(schema.getTableTool().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteTool( Authorization, cur );
		}
	}

	@Override
	public void deleteToolByNameIdx( IGiKbAuthorization Authorization,
		String argName )
	{
		GiKbBuffToolByNameIdxKey key = (GiKbBuffToolByNameIdxKey)schema.getGiKbBuffFactory().getFactoryTool().newByNameIdxKey();
		key.setRequiredName( argName );
		deleteToolByNameIdx( Authorization, key );
	}

	@Override
	public void deleteToolByNameIdx( IGiKbAuthorization Authorization,
		IGiKbToolByNameIdxKey argKey )
	{
		GiKbBuffTool cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffTool> matchSet = new LinkedList<GiKbBuffTool>();
		Iterator<GiKbBuffTool> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffTool> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffTool)(schema.getTableTool().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteTool( Authorization, cur );
		}
	}

	@Override
	public void deleteToolByReplacesIdx( IGiKbAuthorization Authorization,
		Short argReplacesId )
	{
		GiKbBuffToolByReplacesIdxKey key = (GiKbBuffToolByReplacesIdxKey)schema.getGiKbBuffFactory().getFactoryTool().newByReplacesIdxKey();
		key.setOptionalReplacesId( argReplacesId );
		deleteToolByReplacesIdx( Authorization, key );
	}

	@Override
	public void deleteToolByReplacesIdx( IGiKbAuthorization Authorization,
		IGiKbToolByReplacesIdxKey argKey )
	{
		GiKbBuffTool cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalReplacesId() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffTool> matchSet = new LinkedList<GiKbBuffTool>();
		Iterator<GiKbBuffTool> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffTool> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffTool)(schema.getTableTool().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteTool( Authorization, cur );
		}
	}
}
