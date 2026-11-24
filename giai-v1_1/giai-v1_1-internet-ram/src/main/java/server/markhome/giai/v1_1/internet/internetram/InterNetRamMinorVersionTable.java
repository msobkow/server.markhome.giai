
// Description: Java 25 in-memory RAM DbIO implementation for MinorVersion.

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
 *	InterNetRamMinorVersionTable in-memory RAM DbIO implementation
 *	for MinorVersion.
 */
public class InterNetRamMinorVersionTable
	implements IInterNetMinorVersionTable
{
	private IInterNetSchema schema;
	private Map< $implCommaIJavaOptAtomType$,
				InterNetBuffMinorVersion > dictByPKey
		= new HashMap< $implCommaIJavaOptAtomType$,
				InterNetBuffMinorVersion >();
	private Map< InterNetBuffMinorVersionByTenantIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					InterNetBuffMinorVersion >> dictByTenantIdx
		= new HashMap< InterNetBuffMinorVersionByTenantIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					InterNetBuffMinorVersion >>();
	private Map< InterNetBuffMinorVersionByMajorVerIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					InterNetBuffMinorVersion >> dictByMajorVerIdx
		= new HashMap< InterNetBuffMinorVersionByMajorVerIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					InterNetBuffMinorVersion >>();
	private Map< InterNetBuffMinorVersionByNameIdxKey,
			InterNetBuffMinorVersion > dictByNameIdx
		= new HashMap< InterNetBuffMinorVersionByNameIdxKey,
			InterNetBuffMinorVersion >();

	public InterNetRamMinorVersionTable( IInterNetSchema argSchema ) {
		schema = argSchema;
	}

	public InterNetBuffMinorVersion ensureRec(IInterNetMinorVersion rec) {
		return (((InterNetBuffMinorVersionFactoryService)(schema.getInterNetBuffFactory().getFactoryMinorVersion())).ensureRec(rec));
	}

	@Override
	public IInterNetMinorVersion createMinorVersion( ISecureAuthorization Authorization,
		IInterNetMinorVersion iBuff )
	{
		final String S_ProcName = "createMinorVersion";
		
		InterNetBuffMinorVersion Buff = (InterNetBuffMinorVersion)ensureRec(iBuff);
		$implCommaIJavaOptAtomType$ pkey;
		pkey = schema.nextMinorVersionIdGen();
		Buff.setRequiredId( pkey );
		InterNetBuffMinorVersionByTenantIdxKey keyTenantIdx = (InterNetBuffMinorVersionByTenantIdxKey)schema.getInterNetBuffFactory().getFactoryMinorVersion().newByTenantIdxKey();
		keyTenantIdx.setRequiredTenantId( Buff.getRequiredTenantId() );

		InterNetBuffMinorVersionByMajorVerIdxKey keyMajorVerIdx = (InterNetBuffMinorVersionByMajorVerIdxKey)schema.getInterNetBuffFactory().getFactoryMinorVersion().newByMajorVerIdxKey();
		keyMajorVerIdx.setRequiredMajorVersionId( Buff.getRequiredMajorVersionId() );

		InterNetBuffMinorVersionByNameIdxKey keyNameIdx = (InterNetBuffMinorVersionByNameIdxKey)schema.getInterNetBuffFactory().getFactoryMinorVersion().newByNameIdxKey();
		keyNameIdx.setRequiredMajorVersionId( Buff.getRequiredMajorVersionId() );
		keyNameIdx.setRequiredName( Buff.getRequiredName() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		if( dictByNameIdx.containsKey( keyNameIdx ) ) {
			throw new CFUniqueIndexViolationException( getClass(),
				S_ProcName,
				"MinorVersionNameIdx",
				"MinorVersionNameIdx",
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

		{
			boolean allNull = true;
			allNull = false;
			if( ! allNull ) {
				if( null == schema.getTableMajorVersion().readDerivedByIdIdx( Authorization,
						Buff.getRequiredMajorVersionId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						S_ProcName,
						"Container",
						"Container",
						"ParentMajorVersion",
						"ParentMajorVersion",
						"MajorVersion",
						"MajorVersion",
						null );
				}
			}
		}

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		Map< $implCommaIJavaOptAtomType$, InterNetBuffMinorVersion > subdictTenantIdx;
		if( dictByTenantIdx.containsKey( keyTenantIdx ) ) {
			subdictTenantIdx = dictByTenantIdx.get( keyTenantIdx );
		}
		else {
			subdictTenantIdx = new HashMap< $implCommaIJavaOptAtomType$, InterNetBuffMinorVersion >();
			dictByTenantIdx.put( keyTenantIdx, subdictTenantIdx );
		}
		subdictTenantIdx.put( pkey, Buff );

		Map< $implCommaIJavaOptAtomType$, InterNetBuffMinorVersion > subdictMajorVerIdx;
		if( dictByMajorVerIdx.containsKey( keyMajorVerIdx ) ) {
			subdictMajorVerIdx = dictByMajorVerIdx.get( keyMajorVerIdx );
		}
		else {
			subdictMajorVerIdx = new HashMap< $implCommaIJavaOptAtomType$, InterNetBuffMinorVersion >();
			dictByMajorVerIdx.put( keyMajorVerIdx, subdictMajorVerIdx );
		}
		subdictMajorVerIdx.put( pkey, Buff );

		dictByNameIdx.put( keyNameIdx, Buff );

		if (Buff == null) {
			return( null );
		}
		else {
			int classCode = Buff.getClassCode();
			if (classCode == IInterNetMinorVersion.CLASS_CODE) {
				InterNetBuffMinorVersion retbuff = ((InterNetBuffMinorVersion)(schema.getInterNetBuffFactory().getFactoryMinorVersion().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public IInterNetMinorVersion readDerived( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "InterNetRamMinorVersion.readDerived";
		IInterNetMinorVersion buff;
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
	public IInterNetMinorVersion lockDerived( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "InterNetRamMinorVersion.lockDerived";
		IInterNetMinorVersion buff;
		if( dictByPKey.containsKey( PKey ) ) {
			buff = dictByPKey.get( PKey );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IInterNetMinorVersion[] readAllDerived( ISecureAuthorization Authorization ) {
		final String S_ProcName = "InterNetRamMinorVersion.readAllDerived";
		IInterNetMinorVersion[] retList = new IInterNetMinorVersion[ dictByPKey.values().size() ];
		Iterator< InterNetBuffMinorVersion > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public IInterNetMinorVersion[] readDerivedByTenantIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 TenantId )
	{
		final String S_ProcName = "InterNetRamMinorVersion.readDerivedByTenantIdx";
		InterNetBuffMinorVersionByTenantIdxKey key = (InterNetBuffMinorVersionByTenantIdxKey)schema.getInterNetBuffFactory().getFactoryMinorVersion().newByTenantIdxKey();

		key.setRequiredTenantId( TenantId );
		IInterNetMinorVersion[] recArray;
		if( dictByTenantIdx.containsKey( key ) ) {
			Map< $implCommaIJavaOptAtomType$, InterNetBuffMinorVersion > subdictTenantIdx
				= dictByTenantIdx.get( key );
			recArray = new IInterNetMinorVersion[ subdictTenantIdx.size() ];
			Iterator< InterNetBuffMinorVersion > iter = subdictTenantIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< $implCommaIJavaOptAtomType$, InterNetBuffMinorVersion > subdictTenantIdx
				= new HashMap< $implCommaIJavaOptAtomType$, InterNetBuffMinorVersion >();
			dictByTenantIdx.put( key, subdictTenantIdx );
			recArray = new IInterNetMinorVersion[0];
		}
		return( recArray );
	}

	@Override
	public IInterNetMinorVersion[] readDerivedByMajorVerIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 MajorVersionId )
	{
		final String S_ProcName = "InterNetRamMinorVersion.readDerivedByMajorVerIdx";
		InterNetBuffMinorVersionByMajorVerIdxKey key = (InterNetBuffMinorVersionByMajorVerIdxKey)schema.getInterNetBuffFactory().getFactoryMinorVersion().newByMajorVerIdxKey();

		key.setRequiredMajorVersionId( MajorVersionId );
		IInterNetMinorVersion[] recArray;
		if( dictByMajorVerIdx.containsKey( key ) ) {
			Map< $implCommaIJavaOptAtomType$, InterNetBuffMinorVersion > subdictMajorVerIdx
				= dictByMajorVerIdx.get( key );
			recArray = new IInterNetMinorVersion[ subdictMajorVerIdx.size() ];
			Iterator< InterNetBuffMinorVersion > iter = subdictMajorVerIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< $implCommaIJavaOptAtomType$, InterNetBuffMinorVersion > subdictMajorVerIdx
				= new HashMap< $implCommaIJavaOptAtomType$, InterNetBuffMinorVersion >();
			dictByMajorVerIdx.put( key, subdictMajorVerIdx );
			recArray = new IInterNetMinorVersion[0];
		}
		return( recArray );
	}

	@Override
	public IInterNetMinorVersion readDerivedByNameIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 MajorVersionId,
		String Name )
	{
		final String S_ProcName = "InterNetRamMinorVersion.readDerivedByNameIdx";
		InterNetBuffMinorVersionByNameIdxKey key = (InterNetBuffMinorVersionByNameIdxKey)schema.getInterNetBuffFactory().getFactoryMinorVersion().newByNameIdxKey();

		key.setRequiredMajorVersionId( MajorVersionId );
		key.setRequiredName( Name );
		IInterNetMinorVersion buff;
		if( dictByNameIdx.containsKey( key ) ) {
			buff = dictByNameIdx.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IInterNetMinorVersion readDerivedByIdIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 Id )
	{
		final String S_ProcName = "InterNetRamMinorVersion.readDerivedByIdIdx() ";
		IInterNetMinorVersion buff;
		if( dictByPKey.containsKey( Id ) ) {
			buff = dictByPKey.get( Id );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IInterNetMinorVersion readRec( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "InterNetRamMinorVersion.readRec";
		IInterNetMinorVersion buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IInterNetMinorVersion.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IInterNetMinorVersion lockRec( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "lockRec";
		IInterNetMinorVersion buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IInterNetMinorVersion.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IInterNetMinorVersion[] readAllRec( ISecureAuthorization Authorization )
	{
		final String S_ProcName = "InterNetRamMinorVersion.readAllRec";
		IInterNetMinorVersion buff;
		ArrayList<IInterNetMinorVersion> filteredList = new ArrayList<IInterNetMinorVersion>();
		IInterNetMinorVersion[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IInterNetMinorVersion.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new IInterNetMinorVersion[0] ) );
	}

	@Override
	public IInterNetMinorVersion readRecByIdIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 Id )
	{
		final String S_ProcName = "InterNetRamMinorVersion.readRecByIdIdx() ";
		IInterNetMinorVersion buff = readDerivedByIdIdx( Authorization,
			Id );
		if( ( buff != null ) && ( buff.getClassCode() == IInterNetMinorVersion.CLASS_CODE ) ) {
			return( (IInterNetMinorVersion)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IInterNetMinorVersion[] readRecByTenantIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 TenantId )
	{
		final String S_ProcName = "InterNetRamMinorVersion.readRecByTenantIdx() ";
		IInterNetMinorVersion buff;
		ArrayList<IInterNetMinorVersion> filteredList = new ArrayList<IInterNetMinorVersion>();
		IInterNetMinorVersion[] buffList = readDerivedByTenantIdx( Authorization,
			TenantId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IInterNetMinorVersion.CLASS_CODE ) ) {
				filteredList.add( (IInterNetMinorVersion)buff );
			}
		}
		return( filteredList.toArray( new IInterNetMinorVersion[0] ) );
	}

	@Override
	public IInterNetMinorVersion[] readRecByMajorVerIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 MajorVersionId )
	{
		final String S_ProcName = "InterNetRamMinorVersion.readRecByMajorVerIdx() ";
		IInterNetMinorVersion buff;
		ArrayList<IInterNetMinorVersion> filteredList = new ArrayList<IInterNetMinorVersion>();
		IInterNetMinorVersion[] buffList = readDerivedByMajorVerIdx( Authorization,
			MajorVersionId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IInterNetMinorVersion.CLASS_CODE ) ) {
				filteredList.add( (IInterNetMinorVersion)buff );
			}
		}
		return( filteredList.toArray( new IInterNetMinorVersion[0] ) );
	}

	@Override
	public IInterNetMinorVersion readRecByNameIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 MajorVersionId,
		String Name )
	{
		final String S_ProcName = "InterNetRamMinorVersion.readRecByNameIdx() ";
		IInterNetMinorVersion buff = readDerivedByNameIdx( Authorization,
			MajorVersionId,
			Name );
		if( ( buff != null ) && ( buff.getClassCode() == IInterNetMinorVersion.CLASS_CODE ) ) {
			return( (IInterNetMinorVersion)buff );
		}
		else {
			return( null );
		}
	}

	public IInterNetMinorVersion updateMinorVersion( ISecureAuthorization Authorization,
		IInterNetMinorVersion iBuff )
	{
		InterNetBuffMinorVersion Buff = (InterNetBuffMinorVersion)ensureRec(iBuff);
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)Buff.getPKey();
		InterNetBuffMinorVersion existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updateMinorVersion",
				"Existing record not found",
				"Existing record not found",
				"MinorVersion",
				"MinorVersion",
				pkey );
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() ) {
			throw new CFCollisionDetectedException( getClass(),
				"updateMinorVersion",
				pkey );
		}
		Buff.setRequiredRevision( Buff.getRequiredRevision() + 1 );
		InterNetBuffMinorVersionByTenantIdxKey existingKeyTenantIdx = (InterNetBuffMinorVersionByTenantIdxKey)schema.getInterNetBuffFactory().getFactoryMinorVersion().newByTenantIdxKey();
		existingKeyTenantIdx.setRequiredTenantId( existing.getRequiredTenantId() );

		InterNetBuffMinorVersionByTenantIdxKey newKeyTenantIdx = (InterNetBuffMinorVersionByTenantIdxKey)schema.getInterNetBuffFactory().getFactoryMinorVersion().newByTenantIdxKey();
		newKeyTenantIdx.setRequiredTenantId( Buff.getRequiredTenantId() );

		InterNetBuffMinorVersionByMajorVerIdxKey existingKeyMajorVerIdx = (InterNetBuffMinorVersionByMajorVerIdxKey)schema.getInterNetBuffFactory().getFactoryMinorVersion().newByMajorVerIdxKey();
		existingKeyMajorVerIdx.setRequiredMajorVersionId( existing.getRequiredMajorVersionId() );

		InterNetBuffMinorVersionByMajorVerIdxKey newKeyMajorVerIdx = (InterNetBuffMinorVersionByMajorVerIdxKey)schema.getInterNetBuffFactory().getFactoryMinorVersion().newByMajorVerIdxKey();
		newKeyMajorVerIdx.setRequiredMajorVersionId( Buff.getRequiredMajorVersionId() );

		InterNetBuffMinorVersionByNameIdxKey existingKeyNameIdx = (InterNetBuffMinorVersionByNameIdxKey)schema.getInterNetBuffFactory().getFactoryMinorVersion().newByNameIdxKey();
		existingKeyNameIdx.setRequiredMajorVersionId( existing.getRequiredMajorVersionId() );
		existingKeyNameIdx.setRequiredName( existing.getRequiredName() );

		InterNetBuffMinorVersionByNameIdxKey newKeyNameIdx = (InterNetBuffMinorVersionByNameIdxKey)schema.getInterNetBuffFactory().getFactoryMinorVersion().newByNameIdxKey();
		newKeyNameIdx.setRequiredMajorVersionId( Buff.getRequiredMajorVersionId() );
		newKeyNameIdx.setRequiredName( Buff.getRequiredName() );

		// Check unique indexes

		if( ! existingKeyNameIdx.equals( newKeyNameIdx ) ) {
			if( dictByNameIdx.containsKey( newKeyNameIdx ) ) {
				throw new CFUniqueIndexViolationException( getClass(),
					"updateMinorVersion",
					"MinorVersionNameIdx",
					"MinorVersionNameIdx",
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
						"updateMinorVersion",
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

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableMajorVersion().readDerivedByIdIdx( Authorization,
						Buff.getRequiredMajorVersionId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						"updateMinorVersion",
						"Container",
						"Container",
						"ParentMajorVersion",
						"ParentMajorVersion",
						"MajorVersion",
						"MajorVersion",
						null );
				}
			}
		}

		// Update is valid

		Map< $implCommaIJavaOptAtomType$, InterNetBuffMinorVersion > subdict;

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
			subdict = new HashMap< $implCommaIJavaOptAtomType$, InterNetBuffMinorVersion >();
			dictByTenantIdx.put( newKeyTenantIdx, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictByMajorVerIdx.get( existingKeyMajorVerIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByMajorVerIdx.containsKey( newKeyMajorVerIdx ) ) {
			subdict = dictByMajorVerIdx.get( newKeyMajorVerIdx );
		}
		else {
			subdict = new HashMap< $implCommaIJavaOptAtomType$, InterNetBuffMinorVersion >();
			dictByMajorVerIdx.put( newKeyMajorVerIdx, subdict );
		}
		subdict.put( pkey, Buff );

		dictByNameIdx.remove( existingKeyNameIdx );
		dictByNameIdx.put( newKeyNameIdx, Buff );

		return(Buff);
	}

	@Override
	public void deleteMinorVersion( ISecureAuthorization Authorization,
		IInterNetMinorVersion iBuff )
	{
		final String S_ProcName = "InterNetRamMinorVersionTable.deleteMinorVersion() ";
		InterNetBuffMinorVersion Buff = (InterNetBuffMinorVersion)ensureRec(iBuff);
		int classCode;
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)(Buff.getPKey());
		InterNetBuffMinorVersion existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deleteMinorVersion",
				pkey );
		}
		InterNetBuffMinorVersionByTenantIdxKey keyTenantIdx = (InterNetBuffMinorVersionByTenantIdxKey)schema.getInterNetBuffFactory().getFactoryMinorVersion().newByTenantIdxKey();
		keyTenantIdx.setRequiredTenantId( existing.getRequiredTenantId() );

		InterNetBuffMinorVersionByMajorVerIdxKey keyMajorVerIdx = (InterNetBuffMinorVersionByMajorVerIdxKey)schema.getInterNetBuffFactory().getFactoryMinorVersion().newByMajorVerIdxKey();
		keyMajorVerIdx.setRequiredMajorVersionId( existing.getRequiredMajorVersionId() );

		InterNetBuffMinorVersionByNameIdxKey keyNameIdx = (InterNetBuffMinorVersionByNameIdxKey)schema.getInterNetBuffFactory().getFactoryMinorVersion().newByNameIdxKey();
		keyNameIdx.setRequiredMajorVersionId( existing.getRequiredMajorVersionId() );
		keyNameIdx.setRequiredName( existing.getRequiredName() );

		// Validate reverse foreign keys

		// Delete is valid
		Map< $implCommaIJavaOptAtomType$, InterNetBuffMinorVersion > subdict;

		dictByPKey.remove( pkey );

		subdict = dictByTenantIdx.get( keyTenantIdx );
		subdict.remove( pkey );

		subdict = dictByMajorVerIdx.get( keyMajorVerIdx );
		subdict.remove( pkey );

		dictByNameIdx.remove( keyNameIdx );

	}
	@Override
	public void deleteMinorVersionByIdIdx( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ argKey )
	{
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		InterNetBuffMinorVersion cur;
		LinkedList<InterNetBuffMinorVersion> matchSet = new LinkedList<InterNetBuffMinorVersion>();
		Iterator<InterNetBuffMinorVersion> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<InterNetBuffMinorVersion> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (InterNetBuffMinorVersion)(schema.getTableMinorVersion().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteMinorVersion( Authorization, cur );
		}
	}

	@Override
	public void deleteMinorVersionByTenantIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 argTenantId )
	{
		InterNetBuffMinorVersionByTenantIdxKey key = (InterNetBuffMinorVersionByTenantIdxKey)schema.getInterNetBuffFactory().getFactoryMinorVersion().newByTenantIdxKey();
		key.setRequiredTenantId( argTenantId );
		deleteMinorVersionByTenantIdx( Authorization, key );
	}

	@Override
	public void deleteMinorVersionByTenantIdx( ISecureAuthorization Authorization,
		IInterNetMinorVersionByTenantIdxKey argKey )
	{
		InterNetBuffMinorVersion cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<InterNetBuffMinorVersion> matchSet = new LinkedList<InterNetBuffMinorVersion>();
		Iterator<InterNetBuffMinorVersion> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<InterNetBuffMinorVersion> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (InterNetBuffMinorVersion)(schema.getTableMinorVersion().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteMinorVersion( Authorization, cur );
		}
	}

	@Override
	public void deleteMinorVersionByMajorVerIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 argMajorVersionId )
	{
		InterNetBuffMinorVersionByMajorVerIdxKey key = (InterNetBuffMinorVersionByMajorVerIdxKey)schema.getInterNetBuffFactory().getFactoryMinorVersion().newByMajorVerIdxKey();
		key.setRequiredMajorVersionId( argMajorVersionId );
		deleteMinorVersionByMajorVerIdx( Authorization, key );
	}

	@Override
	public void deleteMinorVersionByMajorVerIdx( ISecureAuthorization Authorization,
		IInterNetMinorVersionByMajorVerIdxKey argKey )
	{
		InterNetBuffMinorVersion cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<InterNetBuffMinorVersion> matchSet = new LinkedList<InterNetBuffMinorVersion>();
		Iterator<InterNetBuffMinorVersion> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<InterNetBuffMinorVersion> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (InterNetBuffMinorVersion)(schema.getTableMinorVersion().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteMinorVersion( Authorization, cur );
		}
	}

	@Override
	public void deleteMinorVersionByNameIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 argMajorVersionId,
		String argName )
	{
		InterNetBuffMinorVersionByNameIdxKey key = (InterNetBuffMinorVersionByNameIdxKey)schema.getInterNetBuffFactory().getFactoryMinorVersion().newByNameIdxKey();
		key.setRequiredMajorVersionId( argMajorVersionId );
		key.setRequiredName( argName );
		deleteMinorVersionByNameIdx( Authorization, key );
	}

	@Override
	public void deleteMinorVersionByNameIdx( ISecureAuthorization Authorization,
		IInterNetMinorVersionByNameIdxKey argKey )
	{
		InterNetBuffMinorVersion cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<InterNetBuffMinorVersion> matchSet = new LinkedList<InterNetBuffMinorVersion>();
		Iterator<InterNetBuffMinorVersion> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<InterNetBuffMinorVersion> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (InterNetBuffMinorVersion)(schema.getTableMinorVersion().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteMinorVersion( Authorization, cur );
		}
	}
}
