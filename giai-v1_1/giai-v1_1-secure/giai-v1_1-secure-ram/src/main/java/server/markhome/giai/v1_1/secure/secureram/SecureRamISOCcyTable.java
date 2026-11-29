
// Description: Java 25 in-memory RAM DbIO implementation for ISOCcy.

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

package server.markhome.giai.v1_1.secure.secureram;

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
 *	SecureRamISOCcyTable in-memory RAM DbIO implementation
 *	for ISOCcy.
 */
public class SecureRamISOCcyTable
	implements ISecureISOCcyTable
{
	private ISecureSchema schema;
	private Map< $implCommaIJavaOptAtomType$,
				SecureBuffISOCcy > dictByPKey
		= new HashMap< $implCommaIJavaOptAtomType$,
				SecureBuffISOCcy >();
	private Map< SecureBuffISOCcyByCcyCdIdxKey,
			SecureBuffISOCcy > dictByCcyCdIdx
		= new HashMap< SecureBuffISOCcyByCcyCdIdxKey,
			SecureBuffISOCcy >();
	private Map< SecureBuffISOCcyByCcyNmIdxKey,
			SecureBuffISOCcy > dictByCcyNmIdx
		= new HashMap< SecureBuffISOCcyByCcyNmIdxKey,
			SecureBuffISOCcy >();

	public SecureRamISOCcyTable( ISecureSchema argSchema ) {
		schema = argSchema;
	}

	public SecureBuffISOCcy ensureRec(ISecureISOCcy rec) {
		return (((SecureBuffISOCcyFactoryService)(schema.getSecureBuffFactory().getFactoryISOCcy())).ensureRec(rec));
	}

	@Override
	public ISecureISOCcy createISOCcy( ISecureAuthorization Authorization,
		ISecureISOCcy iBuff )
	{
		final String S_ProcName = "createISOCcy";
		
		SecureBuffISOCcy Buff = (SecureBuffISOCcy)ensureRec(iBuff);
		$implCommaIJavaOptAtomType$ pkey;
		pkey = schema.nextISOCcyIdGen();
		Buff.setRequiredISOCcyId( pkey );
		SecureBuffISOCcyByCcyCdIdxKey keyCcyCdIdx = (SecureBuffISOCcyByCcyCdIdxKey)schema.getSecureBuffFactory().getFactoryISOCcy().newByCcyCdIdxKey();
		keyCcyCdIdx.setRequiredISOCode( Buff.getRequiredISOCode() );

		SecureBuffISOCcyByCcyNmIdxKey keyCcyNmIdx = (SecureBuffISOCcyByCcyNmIdxKey)schema.getSecureBuffFactory().getFactoryISOCcy().newByCcyNmIdxKey();
		keyCcyNmIdx.setRequiredName( Buff.getRequiredName() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		if( dictByCcyCdIdx.containsKey( keyCcyCdIdx ) ) {
			throw new CFUniqueIndexViolationException( getClass(),
				S_ProcName,
				"ISOCcyCodeIdx",
				"ISOCcyCodeIdx",
				keyCcyCdIdx );
		}

		if( dictByCcyNmIdx.containsKey( keyCcyNmIdx ) ) {
			throw new CFUniqueIndexViolationException( getClass(),
				S_ProcName,
				"ISOCcyNameIdx",
				"ISOCcyNameIdx",
				keyCcyNmIdx );
		}

		// Validate foreign keys

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		dictByCcyCdIdx.put( keyCcyCdIdx, Buff );

		dictByCcyNmIdx.put( keyCcyNmIdx, Buff );

		if (Buff == null) {
			return( null );
		}
		else {
			int classCode = Buff.getClassCode();
			if (classCode == ISecureISOCcy.CLASS_CODE) {
				SecureBuffISOCcy retbuff = ((SecureBuffISOCcy)(schema.getSecureBuffFactory().getFactoryISOCcy().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public ISecureISOCcy readDerived( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "SecureRamISOCcy.readDerived";
		ISecureISOCcy buff;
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
	public ISecureISOCcy lockDerived( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "SecureRamISOCcy.lockDerived";
		ISecureISOCcy buff;
		if( dictByPKey.containsKey( PKey ) ) {
			buff = dictByPKey.get( PKey );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public ISecureISOCcy[] readAllDerived( ISecureAuthorization Authorization ) {
		final String S_ProcName = "SecureRamISOCcy.readAllDerived";
		ISecureISOCcy[] retList = new ISecureISOCcy[ dictByPKey.values().size() ];
		Iterator< SecureBuffISOCcy > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public ISecureISOCcy readDerivedByCcyCdIdx( ISecureAuthorization Authorization,
		String ISOCode )
	{
		final String S_ProcName = "SecureRamISOCcy.readDerivedByCcyCdIdx";
		SecureBuffISOCcyByCcyCdIdxKey key = (SecureBuffISOCcyByCcyCdIdxKey)schema.getSecureBuffFactory().getFactoryISOCcy().newByCcyCdIdxKey();

		key.setRequiredISOCode( ISOCode );
		ISecureISOCcy buff;
		if( dictByCcyCdIdx.containsKey( key ) ) {
			buff = dictByCcyCdIdx.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public ISecureISOCcy readDerivedByCcyNmIdx( ISecureAuthorization Authorization,
		String Name )
	{
		final String S_ProcName = "SecureRamISOCcy.readDerivedByCcyNmIdx";
		SecureBuffISOCcyByCcyNmIdxKey key = (SecureBuffISOCcyByCcyNmIdxKey)schema.getSecureBuffFactory().getFactoryISOCcy().newByCcyNmIdxKey();

		key.setRequiredName( Name );
		ISecureISOCcy buff;
		if( dictByCcyNmIdx.containsKey( key ) ) {
			buff = dictByCcyNmIdx.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public ISecureISOCcy readDerivedByIdIdx( ISecureAuthorization Authorization,
		short ISOCcyId )
	{
		final String S_ProcName = "SecureRamISOCcy.readDerivedByIdIdx() ";
		ISecureISOCcy buff;
		if( dictByPKey.containsKey( ISOCcyId ) ) {
			buff = dictByPKey.get( ISOCcyId );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public ISecureISOCcy readRec( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "SecureRamISOCcy.readRec";
		ISecureISOCcy buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != ISecureISOCcy.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public ISecureISOCcy lockRec( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "lockRec";
		ISecureISOCcy buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != ISecureISOCcy.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public ISecureISOCcy[] readAllRec( ISecureAuthorization Authorization )
	{
		final String S_ProcName = "SecureRamISOCcy.readAllRec";
		ISecureISOCcy buff;
		ArrayList<ISecureISOCcy> filteredList = new ArrayList<ISecureISOCcy>();
		ISecureISOCcy[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == ISecureISOCcy.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new ISecureISOCcy[0] ) );
	}

	@Override
	public ISecureISOCcy readRecByIdIdx( ISecureAuthorization Authorization,
		short ISOCcyId )
	{
		final String S_ProcName = "SecureRamISOCcy.readRecByIdIdx() ";
		ISecureISOCcy buff = readDerivedByIdIdx( Authorization,
			ISOCcyId );
		if( ( buff != null ) && ( buff.getClassCode() == ISecureISOCcy.CLASS_CODE ) ) {
			return( (ISecureISOCcy)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public ISecureISOCcy readRecByCcyCdIdx( ISecureAuthorization Authorization,
		String ISOCode )
	{
		final String S_ProcName = "SecureRamISOCcy.readRecByCcyCdIdx() ";
		ISecureISOCcy buff = readDerivedByCcyCdIdx( Authorization,
			ISOCode );
		if( ( buff != null ) && ( buff.getClassCode() == ISecureISOCcy.CLASS_CODE ) ) {
			return( (ISecureISOCcy)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public ISecureISOCcy readRecByCcyNmIdx( ISecureAuthorization Authorization,
		String Name )
	{
		final String S_ProcName = "SecureRamISOCcy.readRecByCcyNmIdx() ";
		ISecureISOCcy buff = readDerivedByCcyNmIdx( Authorization,
			Name );
		if( ( buff != null ) && ( buff.getClassCode() == ISecureISOCcy.CLASS_CODE ) ) {
			return( (ISecureISOCcy)buff );
		}
		else {
			return( null );
		}
	}

	public ISecureISOCcy updateISOCcy( ISecureAuthorization Authorization,
		ISecureISOCcy iBuff )
	{
		SecureBuffISOCcy Buff = (SecureBuffISOCcy)ensureRec(iBuff);
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)Buff.getPKey();
		SecureBuffISOCcy existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updateISOCcy",
				"Existing record not found",
				"Existing record not found",
				"ISOCcy",
				"ISOCcy",
				pkey );
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() ) {
			throw new CFCollisionDetectedException( getClass(),
				"updateISOCcy",
				pkey );
		}
		Buff.setRequiredRevision( Buff.getRequiredRevision() + 1 );
		SecureBuffISOCcyByCcyCdIdxKey existingKeyCcyCdIdx = (SecureBuffISOCcyByCcyCdIdxKey)schema.getSecureBuffFactory().getFactoryISOCcy().newByCcyCdIdxKey();
		existingKeyCcyCdIdx.setRequiredISOCode( existing.getRequiredISOCode() );

		SecureBuffISOCcyByCcyCdIdxKey newKeyCcyCdIdx = (SecureBuffISOCcyByCcyCdIdxKey)schema.getSecureBuffFactory().getFactoryISOCcy().newByCcyCdIdxKey();
		newKeyCcyCdIdx.setRequiredISOCode( Buff.getRequiredISOCode() );

		SecureBuffISOCcyByCcyNmIdxKey existingKeyCcyNmIdx = (SecureBuffISOCcyByCcyNmIdxKey)schema.getSecureBuffFactory().getFactoryISOCcy().newByCcyNmIdxKey();
		existingKeyCcyNmIdx.setRequiredName( existing.getRequiredName() );

		SecureBuffISOCcyByCcyNmIdxKey newKeyCcyNmIdx = (SecureBuffISOCcyByCcyNmIdxKey)schema.getSecureBuffFactory().getFactoryISOCcy().newByCcyNmIdxKey();
		newKeyCcyNmIdx.setRequiredName( Buff.getRequiredName() );

		// Check unique indexes

		if( ! existingKeyCcyCdIdx.equals( newKeyCcyCdIdx ) ) {
			if( dictByCcyCdIdx.containsKey( newKeyCcyCdIdx ) ) {
				throw new CFUniqueIndexViolationException( getClass(),
					"updateISOCcy",
					"ISOCcyCodeIdx",
					"ISOCcyCodeIdx",
					newKeyCcyCdIdx );
			}
		}

		if( ! existingKeyCcyNmIdx.equals( newKeyCcyNmIdx ) ) {
			if( dictByCcyNmIdx.containsKey( newKeyCcyNmIdx ) ) {
				throw new CFUniqueIndexViolationException( getClass(),
					"updateISOCcy",
					"ISOCcyNameIdx",
					"ISOCcyNameIdx",
					newKeyCcyNmIdx );
			}
		}

		// Validate foreign keys

		// Update is valid

		Map< $implCommaIJavaOptAtomType$, SecureBuffISOCcy > subdict;

		dictByPKey.remove( pkey );
		dictByPKey.put( pkey, Buff );

		dictByCcyCdIdx.remove( existingKeyCcyCdIdx );
		dictByCcyCdIdx.put( newKeyCcyCdIdx, Buff );

		dictByCcyNmIdx.remove( existingKeyCcyNmIdx );
		dictByCcyNmIdx.put( newKeyCcyNmIdx, Buff );

		return(Buff);
	}

	@Override
	public void deleteISOCcy( ISecureAuthorization Authorization,
		ISecureISOCcy iBuff )
	{
		final String S_ProcName = "SecureRamISOCcyTable.deleteISOCcy() ";
		SecureBuffISOCcy Buff = (SecureBuffISOCcy)ensureRec(iBuff);
		int classCode;
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)(Buff.getPKey());
		SecureBuffISOCcy existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deleteISOCcy",
				pkey );
		}
		// Short circuit self-referential code to prevent stack overflows
		Object arrCheckISOCcyCountries[] = schema.getTableISOCtryCcy().readDerivedByCcyIdx( Authorization,
						existing.getRequiredISOCcyId() );
		if( arrCheckISOCcyCountries.length > 0 ) {
			schema.getTableISOCtryCcy().deleteISOCtryCcyByCcyIdx( Authorization,
						existing.getRequiredISOCcyId() );
		}
		SecureBuffISOCcyByCcyCdIdxKey keyCcyCdIdx = (SecureBuffISOCcyByCcyCdIdxKey)schema.getSecureBuffFactory().getFactoryISOCcy().newByCcyCdIdxKey();
		keyCcyCdIdx.setRequiredISOCode( existing.getRequiredISOCode() );

		SecureBuffISOCcyByCcyNmIdxKey keyCcyNmIdx = (SecureBuffISOCcyByCcyNmIdxKey)schema.getSecureBuffFactory().getFactoryISOCcy().newByCcyNmIdxKey();
		keyCcyNmIdx.setRequiredName( existing.getRequiredName() );

		// Validate reverse foreign keys

		// Delete is valid
		Map< $implCommaIJavaOptAtomType$, SecureBuffISOCcy > subdict;

		dictByPKey.remove( pkey );

		dictByCcyCdIdx.remove( keyCcyCdIdx );

		dictByCcyNmIdx.remove( keyCcyNmIdx );

	}
	@Override
	public void deleteISOCcyByIdIdx( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ argKey )
	{
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		SecureBuffISOCcy cur;
		LinkedList<SecureBuffISOCcy> matchSet = new LinkedList<SecureBuffISOCcy>();
		Iterator<SecureBuffISOCcy> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<SecureBuffISOCcy> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (SecureBuffISOCcy)(schema.getTableISOCcy().readDerivedByIdIdx( Authorization,
				cur.getRequiredISOCcyId() ));
			deleteISOCcy( Authorization, cur );
		}
	}

	@Override
	public void deleteISOCcyByCcyCdIdx( ISecureAuthorization Authorization,
		String argISOCode )
	{
		SecureBuffISOCcyByCcyCdIdxKey key = (SecureBuffISOCcyByCcyCdIdxKey)schema.getSecureBuffFactory().getFactoryISOCcy().newByCcyCdIdxKey();
		key.setRequiredISOCode( argISOCode );
		deleteISOCcyByCcyCdIdx( Authorization, key );
	}

	@Override
	public void deleteISOCcyByCcyCdIdx( ISecureAuthorization Authorization,
		ISecureISOCcyByCcyCdIdxKey argKey )
	{
		SecureBuffISOCcy cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<SecureBuffISOCcy> matchSet = new LinkedList<SecureBuffISOCcy>();
		Iterator<SecureBuffISOCcy> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<SecureBuffISOCcy> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (SecureBuffISOCcy)(schema.getTableISOCcy().readDerivedByIdIdx( Authorization,
				cur.getRequiredISOCcyId() ));
			deleteISOCcy( Authorization, cur );
		}
	}

	@Override
	public void deleteISOCcyByCcyNmIdx( ISecureAuthorization Authorization,
		String argName )
	{
		SecureBuffISOCcyByCcyNmIdxKey key = (SecureBuffISOCcyByCcyNmIdxKey)schema.getSecureBuffFactory().getFactoryISOCcy().newByCcyNmIdxKey();
		key.setRequiredName( argName );
		deleteISOCcyByCcyNmIdx( Authorization, key );
	}

	@Override
	public void deleteISOCcyByCcyNmIdx( ISecureAuthorization Authorization,
		ISecureISOCcyByCcyNmIdxKey argKey )
	{
		SecureBuffISOCcy cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<SecureBuffISOCcy> matchSet = new LinkedList<SecureBuffISOCcy>();
		Iterator<SecureBuffISOCcy> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<SecureBuffISOCcy> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (SecureBuffISOCcy)(schema.getTableISOCcy().readDerivedByIdIdx( Authorization,
				cur.getRequiredISOCcyId() ));
			deleteISOCcy( Authorization, cur );
		}
	}
}
