
// Description: Java 25 in-memory RAM DbIO implementation for Tld.

/*
 *	server.markhome.giai.BusModel
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model
 *	
 *	Copyright 2016-2027 Mark Stephen Sobkow
 *	
 *	This file is part of the Yorkton Code Fractal Business Model.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model
 *	is available under dual commercial license from Mark Stephen Sobkow, or under the terms
 *	of the GNU General Public License, Version 3 or later with classpath exception.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model is
 *	free software: you can redistribute it and/or modify it under the terms of the GNU General
 *	Public License as published by the Free Software Foundation, either version 3 of the License, or
 *	(at your option) any later version.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model is
 *	distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY; without even
 *	the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE express or
 *	implied unless required by Canadian Software Standards or International Law and Treaties.
 *	
 *	You should have received a copy of the GNU General Public License along with
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model.
 *	If not, see https://www.gnu.org/licenses/.
 *	
 *	If you wish to modify and use this code without publishing your changes, or integrate
 *	it with proprietary code, please contact Mark Stephen Sobkow for a commercial license
 *	at mark.sobkow@gmail.com
 *	
 */

package server.markhome.giai.v1_1.internet.internetram;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;

import server.markhome.giai.v1_1.secure.secure.*;
import server.markhome.giai.v1_1.internet.internet.*;
import server.markhome.giai.v1_1.busmodel.busmodel.*;
import server.markhome.giai.v1_1.secure.secure.buff.*;
import server.markhome.giai.v1_1.internet.internet.buff.*;
import server.markhome.giai.v1_1.busmodel.busmodel.buff.*;
import server.markhome.giai.v1_1.secure.secureobj.*;
import server.markhome.giai.v1_1.internet.internetobj.*;
import server.markhome.giai.v1_1.busmodel.busmodelobj.*;

/*
 *	InterNetRamTldTable in-memory RAM DbIO implementation
 *	for Tld.
 */
public class InterNetRamTldTable
	implements IInterNetTldTable
{
	private IInterNetSchema schema;
	private Map< $implCommaIJavaOptAtomType$,
				InterNetBuffTld > dictByPKey
		= new HashMap< $implCommaIJavaOptAtomType$,
				InterNetBuffTld >();
	private Map< InterNetBuffTldByTenantIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					InterNetBuffTld >> dictByTenantIdx
		= new HashMap< InterNetBuffTldByTenantIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					InterNetBuffTld >>();
	private Map< InterNetBuffTldByNameIdxKey,
			InterNetBuffTld > dictByNameIdx
		= new HashMap< InterNetBuffTldByNameIdxKey,
			InterNetBuffTld >();

	public InterNetRamTldTable( IInterNetSchema argSchema ) {
		schema = argSchema;
	}

	public InterNetBuffTld ensureRec(IInterNetTld rec) {
		return (((InterNetBuffTldFactoryService)(schema.getInterNetBuffFactory().getFactoryTld())).ensureRec(rec));
	}

	@Override
	public IInterNetTld createTld( ISecureAuthorization Authorization,
		IInterNetTld iBuff )
	{
		final String S_ProcName = "createTld";
		
		InterNetBuffTld Buff = (InterNetBuffTld)ensureRec(iBuff);
		$implCommaIJavaOptAtomType$ pkey;
		pkey = schema.nextTldIdGen();
		Buff.setRequiredId( pkey );
		InterNetBuffTldByTenantIdxKey keyTenantIdx = (InterNetBuffTldByTenantIdxKey)schema.getInterNetBuffFactory().getFactoryTld().newByTenantIdxKey();
		keyTenantIdx.setRequiredTenantId( Buff.getRequiredTenantId() );

		InterNetBuffTldByNameIdxKey keyNameIdx = (InterNetBuffTldByNameIdxKey)schema.getInterNetBuffFactory().getFactoryTld().newByNameIdxKey();
		keyNameIdx.setRequiredName( Buff.getRequiredName() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		if( dictByNameIdx.containsKey( keyNameIdx ) ) {
			throw new CFUniqueIndexViolationException( getClass(),
				S_ProcName,
				"TldNameIdx",
				"TldNameIdx",
				keyNameIdx );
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
						"Container",
						"Container",
						"TldTenant",
						"TldTenant",
						"Tenant",
						"Tenant",
						null );
				}
			}
		}

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		Map< $implCommaIJavaOptAtomType$, InterNetBuffTld > subdictTenantIdx;
		if( dictByTenantIdx.containsKey( keyTenantIdx ) ) {
			subdictTenantIdx = dictByTenantIdx.get( keyTenantIdx );
		}
		else {
			subdictTenantIdx = new HashMap< $implCommaIJavaOptAtomType$, InterNetBuffTld >();
			dictByTenantIdx.put( keyTenantIdx, subdictTenantIdx );
		}
		subdictTenantIdx.put( pkey, Buff );

		dictByNameIdx.put( keyNameIdx, Buff );

		if (Buff == null) {
			return( null );
		}
		else {
			int classCode = Buff.getClassCode();
			if (classCode == IInterNetTld.CLASS_CODE) {
				InterNetBuffTld retbuff = ((InterNetBuffTld)(schema.getInterNetBuffFactory().getFactoryTld().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public IInterNetTld readDerived( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "InterNetRamTld.readDerived";
		IInterNetTld buff;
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
	public IInterNetTld lockDerived( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "InterNetRamTld.lockDerived";
		IInterNetTld buff;
		if( dictByPKey.containsKey( PKey ) ) {
			buff = dictByPKey.get( PKey );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IInterNetTld[] readAllDerived( ISecureAuthorization Authorization ) {
		final String S_ProcName = "InterNetRamTld.readAllDerived";
		IInterNetTld[] retList = new IInterNetTld[ dictByPKey.values().size() ];
		Iterator< InterNetBuffTld > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public IInterNetTld[] readDerivedByTenantIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 TenantId )
	{
		final String S_ProcName = "InterNetRamTld.readDerivedByTenantIdx";
		InterNetBuffTldByTenantIdxKey key = (InterNetBuffTldByTenantIdxKey)schema.getInterNetBuffFactory().getFactoryTld().newByTenantIdxKey();

		key.setRequiredTenantId( TenantId );
		IInterNetTld[] recArray;
		if( dictByTenantIdx.containsKey( key ) ) {
			Map< $implCommaIJavaOptAtomType$, InterNetBuffTld > subdictTenantIdx
				= dictByTenantIdx.get( key );
			recArray = new IInterNetTld[ subdictTenantIdx.size() ];
			Iterator< InterNetBuffTld > iter = subdictTenantIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< $implCommaIJavaOptAtomType$, InterNetBuffTld > subdictTenantIdx
				= new HashMap< $implCommaIJavaOptAtomType$, InterNetBuffTld >();
			dictByTenantIdx.put( key, subdictTenantIdx );
			recArray = new IInterNetTld[0];
		}
		return( recArray );
	}

	@Override
	public IInterNetTld readDerivedByNameIdx( ISecureAuthorization Authorization,
		String Name )
	{
		final String S_ProcName = "InterNetRamTld.readDerivedByNameIdx";
		InterNetBuffTldByNameIdxKey key = (InterNetBuffTldByNameIdxKey)schema.getInterNetBuffFactory().getFactoryTld().newByNameIdxKey();

		key.setRequiredName( Name );
		IInterNetTld buff;
		if( dictByNameIdx.containsKey( key ) ) {
			buff = dictByNameIdx.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IInterNetTld readDerivedByIdIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 Id )
	{
		final String S_ProcName = "InterNetRamTld.readDerivedByIdIdx() ";
		IInterNetTld buff;
		if( dictByPKey.containsKey( Id ) ) {
			buff = dictByPKey.get( Id );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IInterNetTld readRec( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "InterNetRamTld.readRec";
		IInterNetTld buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IInterNetTld.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IInterNetTld lockRec( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "lockRec";
		IInterNetTld buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IInterNetTld.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IInterNetTld[] readAllRec( ISecureAuthorization Authorization )
	{
		final String S_ProcName = "InterNetRamTld.readAllRec";
		IInterNetTld buff;
		ArrayList<IInterNetTld> filteredList = new ArrayList<IInterNetTld>();
		IInterNetTld[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IInterNetTld.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new IInterNetTld[0] ) );
	}

	@Override
	public IInterNetTld readRecByIdIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 Id )
	{
		final String S_ProcName = "InterNetRamTld.readRecByIdIdx() ";
		IInterNetTld buff = readDerivedByIdIdx( Authorization,
			Id );
		if( ( buff != null ) && ( buff.getClassCode() == IInterNetTld.CLASS_CODE ) ) {
			return( (IInterNetTld)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IInterNetTld[] readRecByTenantIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 TenantId )
	{
		final String S_ProcName = "InterNetRamTld.readRecByTenantIdx() ";
		IInterNetTld buff;
		ArrayList<IInterNetTld> filteredList = new ArrayList<IInterNetTld>();
		IInterNetTld[] buffList = readDerivedByTenantIdx( Authorization,
			TenantId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IInterNetTld.CLASS_CODE ) ) {
				filteredList.add( (IInterNetTld)buff );
			}
		}
		return( filteredList.toArray( new IInterNetTld[0] ) );
	}

	@Override
	public IInterNetTld readRecByNameIdx( ISecureAuthorization Authorization,
		String Name )
	{
		final String S_ProcName = "InterNetRamTld.readRecByNameIdx() ";
		IInterNetTld buff = readDerivedByNameIdx( Authorization,
			Name );
		if( ( buff != null ) && ( buff.getClassCode() == IInterNetTld.CLASS_CODE ) ) {
			return( (IInterNetTld)buff );
		}
		else {
			return( null );
		}
	}

	public IInterNetTld updateTld( ISecureAuthorization Authorization,
		IInterNetTld iBuff )
	{
		InterNetBuffTld Buff = (InterNetBuffTld)ensureRec(iBuff);
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)Buff.getPKey();
		InterNetBuffTld existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updateTld",
				"Existing record not found",
				"Existing record not found",
				"Tld",
				"Tld",
				pkey );
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() ) {
			throw new CFCollisionDetectedException( getClass(),
				"updateTld",
				pkey );
		}
		Buff.setRequiredRevision( Buff.getRequiredRevision() + 1 );
		InterNetBuffTldByTenantIdxKey existingKeyTenantIdx = (InterNetBuffTldByTenantIdxKey)schema.getInterNetBuffFactory().getFactoryTld().newByTenantIdxKey();
		existingKeyTenantIdx.setRequiredTenantId( existing.getRequiredTenantId() );

		InterNetBuffTldByTenantIdxKey newKeyTenantIdx = (InterNetBuffTldByTenantIdxKey)schema.getInterNetBuffFactory().getFactoryTld().newByTenantIdxKey();
		newKeyTenantIdx.setRequiredTenantId( Buff.getRequiredTenantId() );

		InterNetBuffTldByNameIdxKey existingKeyNameIdx = (InterNetBuffTldByNameIdxKey)schema.getInterNetBuffFactory().getFactoryTld().newByNameIdxKey();
		existingKeyNameIdx.setRequiredName( existing.getRequiredName() );

		InterNetBuffTldByNameIdxKey newKeyNameIdx = (InterNetBuffTldByNameIdxKey)schema.getInterNetBuffFactory().getFactoryTld().newByNameIdxKey();
		newKeyNameIdx.setRequiredName( Buff.getRequiredName() );

		// Check unique indexes

		if( ! existingKeyNameIdx.equals( newKeyNameIdx ) ) {
			if( dictByNameIdx.containsKey( newKeyNameIdx ) ) {
				throw new CFUniqueIndexViolationException( getClass(),
					"updateTld",
					"TldNameIdx",
					"TldNameIdx",
					newKeyNameIdx );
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
						"updateTld",
						"Container",
						"Container",
						"TldTenant",
						"TldTenant",
						"Tenant",
						"Tenant",
						null );
				}
			}
		}

		// Update is valid

		Map< $implCommaIJavaOptAtomType$, InterNetBuffTld > subdict;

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
			subdict = new HashMap< $implCommaIJavaOptAtomType$, InterNetBuffTld >();
			dictByTenantIdx.put( newKeyTenantIdx, subdict );
		}
		subdict.put( pkey, Buff );

		dictByNameIdx.remove( existingKeyNameIdx );
		dictByNameIdx.put( newKeyNameIdx, Buff );

		return(Buff);
	}

	@Override
	public void deleteTld( ISecureAuthorization Authorization,
		IInterNetTld iBuff )
	{
		final String S_ProcName = "InterNetRamTldTable.deleteTld() ";
		InterNetBuffTld Buff = (InterNetBuffTld)ensureRec(iBuff);
		int classCode;
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)(Buff.getPKey());
		InterNetBuffTld existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deleteTld",
				pkey );
		}
					schema.getTableTopDomain().deleteTopDomainByTldIdx( Authorization,
						existing.getRequiredId() );
		InterNetBuffTldByTenantIdxKey keyTenantIdx = (InterNetBuffTldByTenantIdxKey)schema.getInterNetBuffFactory().getFactoryTld().newByTenantIdxKey();
		keyTenantIdx.setRequiredTenantId( existing.getRequiredTenantId() );

		InterNetBuffTldByNameIdxKey keyNameIdx = (InterNetBuffTldByNameIdxKey)schema.getInterNetBuffFactory().getFactoryTld().newByNameIdxKey();
		keyNameIdx.setRequiredName( existing.getRequiredName() );

		// Validate reverse foreign keys

		// Delete is valid
		Map< $implCommaIJavaOptAtomType$, InterNetBuffTld > subdict;

		dictByPKey.remove( pkey );

		subdict = dictByTenantIdx.get( keyTenantIdx );
		subdict.remove( pkey );

		dictByNameIdx.remove( keyNameIdx );

	}
	@Override
	public void deleteTldByIdIdx( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ argKey )
	{
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		InterNetBuffTld cur;
		LinkedList<InterNetBuffTld> matchSet = new LinkedList<InterNetBuffTld>();
		Iterator<InterNetBuffTld> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<InterNetBuffTld> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (InterNetBuffTld)(schema.getTableTld().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteTld( Authorization, cur );
		}
	}

	@Override
	public void deleteTldByTenantIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 argTenantId )
	{
		InterNetBuffTldByTenantIdxKey key = (InterNetBuffTldByTenantIdxKey)schema.getInterNetBuffFactory().getFactoryTld().newByTenantIdxKey();
		key.setRequiredTenantId( argTenantId );
		deleteTldByTenantIdx( Authorization, key );
	}

	@Override
	public void deleteTldByTenantIdx( ISecureAuthorization Authorization,
		IInterNetTldByTenantIdxKey argKey )
	{
		InterNetBuffTld cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<InterNetBuffTld> matchSet = new LinkedList<InterNetBuffTld>();
		Iterator<InterNetBuffTld> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<InterNetBuffTld> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (InterNetBuffTld)(schema.getTableTld().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteTld( Authorization, cur );
		}
	}

	@Override
	public void deleteTldByNameIdx( ISecureAuthorization Authorization,
		String argName )
	{
		InterNetBuffTldByNameIdxKey key = (InterNetBuffTldByNameIdxKey)schema.getInterNetBuffFactory().getFactoryTld().newByNameIdxKey();
		key.setRequiredName( argName );
		deleteTldByNameIdx( Authorization, key );
	}

	@Override
	public void deleteTldByNameIdx( ISecureAuthorization Authorization,
		IInterNetTldByNameIdxKey argKey )
	{
		InterNetBuffTld cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<InterNetBuffTld> matchSet = new LinkedList<InterNetBuffTld>();
		Iterator<InterNetBuffTld> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<InterNetBuffTld> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (InterNetBuffTld)(schema.getTableTld().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteTld( Authorization, cur );
		}
	}
}
