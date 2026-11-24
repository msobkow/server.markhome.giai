
// Description: Java 25 in-memory RAM DbIO implementation for MimeType.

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
 *	InterNetRamMimeTypeTable in-memory RAM DbIO implementation
 *	for MimeType.
 */
public class InterNetRamMimeTypeTable
	implements IInterNetMimeTypeTable
{
	private IInterNetSchema schema;
	private Map< $implCommaIJavaOptAtomType$,
				InterNetBuffMimeType > dictByPKey
		= new HashMap< $implCommaIJavaOptAtomType$,
				InterNetBuffMimeType >();
	private Map< InterNetBuffMimeTypeByUNameIdxKey,
			InterNetBuffMimeType > dictByUNameIdx
		= new HashMap< InterNetBuffMimeTypeByUNameIdxKey,
			InterNetBuffMimeType >();

	public InterNetRamMimeTypeTable( IInterNetSchema argSchema ) {
		schema = argSchema;
	}

	public InterNetBuffMimeType ensureRec(IInterNetMimeType rec) {
		return (((InterNetBuffMimeTypeFactoryService)(schema.getInterNetBuffFactory().getFactoryMimeType())).ensureRec(rec));
	}

	@Override
	public IInterNetMimeType createMimeType( ISecureAuthorization Authorization,
		IInterNetMimeType iBuff )
	{
		final String S_ProcName = "createMimeType";
		
		InterNetBuffMimeType Buff = (InterNetBuffMimeType)ensureRec(iBuff);
		$implCommaIJavaOptAtomType$ pkey;
		pkey = schema.nextMimeTypeIdGen();
		Buff.setRequiredMimeTypeId( pkey );
		InterNetBuffMimeTypeByUNameIdxKey keyUNameIdx = (InterNetBuffMimeTypeByUNameIdxKey)schema.getInterNetBuffFactory().getFactoryMimeType().newByUNameIdxKey();
		keyUNameIdx.setRequiredName( Buff.getRequiredName() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		if( dictByUNameIdx.containsKey( keyUNameIdx ) ) {
			throw new CFUniqueIndexViolationException( getClass(),
				S_ProcName,
				"MimeTypeUNameIdx",
				"MimeTypeUNameIdx",
				keyUNameIdx );
		}

		// Validate foreign keys

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		dictByUNameIdx.put( keyUNameIdx, Buff );

		if (Buff == null) {
			return( null );
		}
		else {
			int classCode = Buff.getClassCode();
			if (classCode == IInterNetMimeType.CLASS_CODE) {
				InterNetBuffMimeType retbuff = ((InterNetBuffMimeType)(schema.getInterNetBuffFactory().getFactoryMimeType().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public IInterNetMimeType readDerived( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "InterNetRamMimeType.readDerived";
		IInterNetMimeType buff;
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
	public IInterNetMimeType lockDerived( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "InterNetRamMimeType.lockDerived";
		IInterNetMimeType buff;
		if( dictByPKey.containsKey( PKey ) ) {
			buff = dictByPKey.get( PKey );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IInterNetMimeType[] readAllDerived( ISecureAuthorization Authorization ) {
		final String S_ProcName = "InterNetRamMimeType.readAllDerived";
		IInterNetMimeType[] retList = new IInterNetMimeType[ dictByPKey.values().size() ];
		Iterator< InterNetBuffMimeType > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public IInterNetMimeType readDerivedByUNameIdx( ISecureAuthorization Authorization,
		String Name )
	{
		final String S_ProcName = "InterNetRamMimeType.readDerivedByUNameIdx";
		InterNetBuffMimeTypeByUNameIdxKey key = (InterNetBuffMimeTypeByUNameIdxKey)schema.getInterNetBuffFactory().getFactoryMimeType().newByUNameIdxKey();

		key.setRequiredName( Name );
		IInterNetMimeType buff;
		if( dictByUNameIdx.containsKey( key ) ) {
			buff = dictByUNameIdx.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IInterNetMimeType readDerivedByIdIdx( ISecureAuthorization Authorization,
		int MimeTypeId )
	{
		final String S_ProcName = "InterNetRamMimeType.readDerivedByIdIdx() ";
		IInterNetMimeType buff;
		if( dictByPKey.containsKey( MimeTypeId ) ) {
			buff = dictByPKey.get( MimeTypeId );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IInterNetMimeType readRec( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "InterNetRamMimeType.readRec";
		IInterNetMimeType buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IInterNetMimeType.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IInterNetMimeType lockRec( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "lockRec";
		IInterNetMimeType buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IInterNetMimeType.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IInterNetMimeType[] readAllRec( ISecureAuthorization Authorization )
	{
		final String S_ProcName = "InterNetRamMimeType.readAllRec";
		IInterNetMimeType buff;
		ArrayList<IInterNetMimeType> filteredList = new ArrayList<IInterNetMimeType>();
		IInterNetMimeType[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IInterNetMimeType.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new IInterNetMimeType[0] ) );
	}

	@Override
	public IInterNetMimeType readRecByIdIdx( ISecureAuthorization Authorization,
		int MimeTypeId )
	{
		final String S_ProcName = "InterNetRamMimeType.readRecByIdIdx() ";
		IInterNetMimeType buff = readDerivedByIdIdx( Authorization,
			MimeTypeId );
		if( ( buff != null ) && ( buff.getClassCode() == IInterNetMimeType.CLASS_CODE ) ) {
			return( (IInterNetMimeType)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IInterNetMimeType readRecByUNameIdx( ISecureAuthorization Authorization,
		String Name )
	{
		final String S_ProcName = "InterNetRamMimeType.readRecByUNameIdx() ";
		IInterNetMimeType buff = readDerivedByUNameIdx( Authorization,
			Name );
		if( ( buff != null ) && ( buff.getClassCode() == IInterNetMimeType.CLASS_CODE ) ) {
			return( (IInterNetMimeType)buff );
		}
		else {
			return( null );
		}
	}

	public IInterNetMimeType updateMimeType( ISecureAuthorization Authorization,
		IInterNetMimeType iBuff )
	{
		InterNetBuffMimeType Buff = (InterNetBuffMimeType)ensureRec(iBuff);
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)Buff.getPKey();
		InterNetBuffMimeType existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updateMimeType",
				"Existing record not found",
				"Existing record not found",
				"MimeType",
				"MimeType",
				pkey );
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() ) {
			throw new CFCollisionDetectedException( getClass(),
				"updateMimeType",
				pkey );
		}
		Buff.setRequiredRevision( Buff.getRequiredRevision() + 1 );
		InterNetBuffMimeTypeByUNameIdxKey existingKeyUNameIdx = (InterNetBuffMimeTypeByUNameIdxKey)schema.getInterNetBuffFactory().getFactoryMimeType().newByUNameIdxKey();
		existingKeyUNameIdx.setRequiredName( existing.getRequiredName() );

		InterNetBuffMimeTypeByUNameIdxKey newKeyUNameIdx = (InterNetBuffMimeTypeByUNameIdxKey)schema.getInterNetBuffFactory().getFactoryMimeType().newByUNameIdxKey();
		newKeyUNameIdx.setRequiredName( Buff.getRequiredName() );

		// Check unique indexes

		if( ! existingKeyUNameIdx.equals( newKeyUNameIdx ) ) {
			if( dictByUNameIdx.containsKey( newKeyUNameIdx ) ) {
				throw new CFUniqueIndexViolationException( getClass(),
					"updateMimeType",
					"MimeTypeUNameIdx",
					"MimeTypeUNameIdx",
					newKeyUNameIdx );
			}
		}

		// Validate foreign keys

		// Update is valid

		Map< $implCommaIJavaOptAtomType$, InterNetBuffMimeType > subdict;

		dictByPKey.remove( pkey );
		dictByPKey.put( pkey, Buff );

		dictByUNameIdx.remove( existingKeyUNameIdx );
		dictByUNameIdx.put( newKeyUNameIdx, Buff );

		return(Buff);
	}

	@Override
	public void deleteMimeType( ISecureAuthorization Authorization,
		IInterNetMimeType iBuff )
	{
		final String S_ProcName = "InterNetRamMimeTypeTable.deleteMimeType() ";
		InterNetBuffMimeType Buff = (InterNetBuffMimeType)ensureRec(iBuff);
		int classCode;
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)(Buff.getPKey());
		InterNetBuffMimeType existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deleteMimeType",
				pkey );
		}
		InterNetBuffMimeTypeByUNameIdxKey keyUNameIdx = (InterNetBuffMimeTypeByUNameIdxKey)schema.getInterNetBuffFactory().getFactoryMimeType().newByUNameIdxKey();
		keyUNameIdx.setRequiredName( existing.getRequiredName() );

		// Validate reverse foreign keys

		// Delete is valid
		Map< $implCommaIJavaOptAtomType$, InterNetBuffMimeType > subdict;

		dictByPKey.remove( pkey );

		dictByUNameIdx.remove( keyUNameIdx );

	}
	@Override
	public void deleteMimeTypeByIdIdx( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ argKey )
	{
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		InterNetBuffMimeType cur;
		LinkedList<InterNetBuffMimeType> matchSet = new LinkedList<InterNetBuffMimeType>();
		Iterator<InterNetBuffMimeType> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<InterNetBuffMimeType> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (InterNetBuffMimeType)(schema.getTableMimeType().readDerivedByIdIdx( Authorization,
				cur.getRequiredMimeTypeId() ));
			deleteMimeType( Authorization, cur );
		}
	}

	@Override
	public void deleteMimeTypeByUNameIdx( ISecureAuthorization Authorization,
		String argName )
	{
		InterNetBuffMimeTypeByUNameIdxKey key = (InterNetBuffMimeTypeByUNameIdxKey)schema.getInterNetBuffFactory().getFactoryMimeType().newByUNameIdxKey();
		key.setRequiredName( argName );
		deleteMimeTypeByUNameIdx( Authorization, key );
	}

	@Override
	public void deleteMimeTypeByUNameIdx( ISecureAuthorization Authorization,
		IInterNetMimeTypeByUNameIdxKey argKey )
	{
		InterNetBuffMimeType cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<InterNetBuffMimeType> matchSet = new LinkedList<InterNetBuffMimeType>();
		Iterator<InterNetBuffMimeType> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<InterNetBuffMimeType> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (InterNetBuffMimeType)(schema.getTableMimeType().readDerivedByIdIdx( Authorization,
				cur.getRequiredMimeTypeId() ));
			deleteMimeType( Authorization, cur );
		}
	}
}
