
// Description: Java 25 in-memory RAM DbIO implementation for SecGroupForm.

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
 *	GiKbRamSecGroupFormTable in-memory RAM DbIO implementation
 *	for SecGroupForm.
 */
public class GiKbRamSecGroupFormTable
	implements IGiKbSecGroupFormTable
{
	private IGiKbSchema schema;
	private Map< IGiKbSecGroupFormPKey,
				GiKbBuffSecGroupForm > dictByPKey
		= new HashMap< IGiKbSecGroupFormPKey,
				GiKbBuffSecGroupForm >();
	private Map< GiKbBuffSecGroupFormByClusterIdxKey,
				Map< GiKbBuffSecGroupFormPKey,
					GiKbBuffSecGroupForm >> dictByClusterIdx
		= new HashMap< GiKbBuffSecGroupFormByClusterIdxKey,
				Map< GiKbBuffSecGroupFormPKey,
					GiKbBuffSecGroupForm >>();
	private Map< GiKbBuffSecGroupFormByGroupIdxKey,
				Map< GiKbBuffSecGroupFormPKey,
					GiKbBuffSecGroupForm >> dictByGroupIdx
		= new HashMap< GiKbBuffSecGroupFormByGroupIdxKey,
				Map< GiKbBuffSecGroupFormPKey,
					GiKbBuffSecGroupForm >>();
	private Map< GiKbBuffSecGroupFormByAppIdxKey,
				Map< GiKbBuffSecGroupFormPKey,
					GiKbBuffSecGroupForm >> dictByAppIdx
		= new HashMap< GiKbBuffSecGroupFormByAppIdxKey,
				Map< GiKbBuffSecGroupFormPKey,
					GiKbBuffSecGroupForm >>();
	private Map< GiKbBuffSecGroupFormByFormIdxKey,
				Map< GiKbBuffSecGroupFormPKey,
					GiKbBuffSecGroupForm >> dictByFormIdx
		= new HashMap< GiKbBuffSecGroupFormByFormIdxKey,
				Map< GiKbBuffSecGroupFormPKey,
					GiKbBuffSecGroupForm >>();
	private Map< GiKbBuffSecGroupFormByUFormIdxKey,
			GiKbBuffSecGroupForm > dictByUFormIdx
		= new HashMap< GiKbBuffSecGroupFormByUFormIdxKey,
			GiKbBuffSecGroupForm >();

	public GiKbRamSecGroupFormTable( IGiKbSchema argSchema ) {
		schema = argSchema;
	}

	public GiKbBuffSecGroupForm ensureRec(IGiKbSecGroupForm rec) {
		return (((GiKbBuffSecGroupFormFactoryService)(schema.getGiKbBuffFactory().getFactorySecGroupForm())).ensureRec(rec));
	}

	@Override
	public IGiKbSecGroupForm createSecGroupForm( IGiKbAuthorization Authorization,
		IGiKbSecGroupForm iBuff )
	{
		final String S_ProcName = "createSecGroupForm";
		
		GiKbBuffSecGroupForm Buff = (GiKbBuffSecGroupForm)ensureRec(iBuff);
		GiKbBuffSecGroupFormPKey pkey = (GiKbBuffSecGroupFormPKey)(schema.getGiKbBuffFactory().getFactorySecGroupForm().newPKey());
		pkey.setRequiredClusterId(Buff.getRequiredClusterId());
		pkey.setRequiredClusterId( Buff.getRequiredClusterId() );
		pkey.setRequiredSecGroupFormId( schema.nextSecGroupFormIdGen() );
		Buff.setRequiredOwnerCluster( pkey.getRequiredClusterId() );
		Buff.setRequiredClusterId( pkey.getRequiredClusterId() );
		Buff.setRequiredSecGroupFormId( pkey.getRequiredSecGroupFormId() );
		GiKbBuffSecGroupFormByClusterIdxKey keyClusterIdx = (GiKbBuffSecGroupFormByClusterIdxKey)schema.getGiKbBuffFactory().getFactorySecGroupForm().newByClusterIdxKey();
		keyClusterIdx.setRequiredClusterId( Buff.getRequiredClusterId() );

		GiKbBuffSecGroupFormByGroupIdxKey keyGroupIdx = (GiKbBuffSecGroupFormByGroupIdxKey)schema.getGiKbBuffFactory().getFactorySecGroupForm().newByGroupIdxKey();
		keyGroupIdx.setRequiredClusterId( Buff.getRequiredClusterId() );
		keyGroupIdx.setRequiredSecGroupId( Buff.getRequiredSecGroupId() );

		GiKbBuffSecGroupFormByAppIdxKey keyAppIdx = (GiKbBuffSecGroupFormByAppIdxKey)schema.getGiKbBuffFactory().getFactorySecGroupForm().newByAppIdxKey();
		keyAppIdx.setRequiredClusterId( Buff.getRequiredClusterId() );
		keyAppIdx.setRequiredSecAppId( Buff.getRequiredSecAppId() );

		GiKbBuffSecGroupFormByFormIdxKey keyFormIdx = (GiKbBuffSecGroupFormByFormIdxKey)schema.getGiKbBuffFactory().getFactorySecGroupForm().newByFormIdxKey();
		keyFormIdx.setRequiredClusterId( Buff.getRequiredClusterId() );
		keyFormIdx.setRequiredSecFormId( Buff.getRequiredSecFormId() );

		GiKbBuffSecGroupFormByUFormIdxKey keyUFormIdx = (GiKbBuffSecGroupFormByUFormIdxKey)schema.getGiKbBuffFactory().getFactorySecGroupForm().newByUFormIdxKey();
		keyUFormIdx.setRequiredClusterId( Buff.getRequiredClusterId() );
		keyUFormIdx.setRequiredSecGroupId( Buff.getRequiredSecGroupId() );
		keyUFormIdx.setRequiredSecFormId( Buff.getRequiredSecFormId() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		if( dictByUFormIdx.containsKey( keyUFormIdx ) ) {
			throw new CFUniqueIndexViolationException( getClass(),
				S_ProcName,
				"SecGroupFormUFormIdx",
				"SecGroupFormUFormIdx",
				keyUFormIdx );
		}

		// Validate foreign keys

		{
			boolean allNull = true;
			allNull = false;
			if( ! allNull ) {
				if( null == schema.getTableCluster().readDerivedByIdIdx( Authorization,
						Buff.getRequiredClusterId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						S_ProcName,
						"Owner",
						"Owner",
						"SecGroupFormCluster",
						"SecGroupFormCluster",
						"Cluster",
						"Cluster",
						null );
				}
			}
		}

		{
			boolean allNull = true;
			allNull = false;
			allNull = false;
			if( ! allNull ) {
				if( null == schema.getTableSecGroup().readDerivedByIdIdx( Authorization,
						Buff.getRequiredClusterId(),
						Buff.getRequiredSecGroupId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						S_ProcName,
						"Container",
						"Container",
						"SecGroupFormGroup",
						"SecGroupFormGroup",
						"SecGroup",
						"SecGroup",
						null );
				}
			}
		}

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		Map< GiKbBuffSecGroupFormPKey, GiKbBuffSecGroupForm > subdictClusterIdx;
		if( dictByClusterIdx.containsKey( keyClusterIdx ) ) {
			subdictClusterIdx = dictByClusterIdx.get( keyClusterIdx );
		}
		else {
			subdictClusterIdx = new HashMap< GiKbBuffSecGroupFormPKey, GiKbBuffSecGroupForm >();
			dictByClusterIdx.put( keyClusterIdx, subdictClusterIdx );
		}
		subdictClusterIdx.put( pkey, Buff );

		Map< GiKbBuffSecGroupFormPKey, GiKbBuffSecGroupForm > subdictGroupIdx;
		if( dictByGroupIdx.containsKey( keyGroupIdx ) ) {
			subdictGroupIdx = dictByGroupIdx.get( keyGroupIdx );
		}
		else {
			subdictGroupIdx = new HashMap< GiKbBuffSecGroupFormPKey, GiKbBuffSecGroupForm >();
			dictByGroupIdx.put( keyGroupIdx, subdictGroupIdx );
		}
		subdictGroupIdx.put( pkey, Buff );

		Map< GiKbBuffSecGroupFormPKey, GiKbBuffSecGroupForm > subdictAppIdx;
		if( dictByAppIdx.containsKey( keyAppIdx ) ) {
			subdictAppIdx = dictByAppIdx.get( keyAppIdx );
		}
		else {
			subdictAppIdx = new HashMap< GiKbBuffSecGroupFormPKey, GiKbBuffSecGroupForm >();
			dictByAppIdx.put( keyAppIdx, subdictAppIdx );
		}
		subdictAppIdx.put( pkey, Buff );

		Map< GiKbBuffSecGroupFormPKey, GiKbBuffSecGroupForm > subdictFormIdx;
		if( dictByFormIdx.containsKey( keyFormIdx ) ) {
			subdictFormIdx = dictByFormIdx.get( keyFormIdx );
		}
		else {
			subdictFormIdx = new HashMap< GiKbBuffSecGroupFormPKey, GiKbBuffSecGroupForm >();
			dictByFormIdx.put( keyFormIdx, subdictFormIdx );
		}
		subdictFormIdx.put( pkey, Buff );

		dictByUFormIdx.put( keyUFormIdx, Buff );

		if (Buff == null) {
			return( null );
		}
		else {
			int classCode = Buff.getClassCode();
			if (classCode == IGiKbSecGroupForm.CLASS_CODE) {
				GiKbBuffSecGroupForm retbuff = ((GiKbBuffSecGroupForm)(schema.getGiKbBuffFactory().getFactorySecGroupForm().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public IGiKbSecGroupForm readDerived( IGiKbAuthorization Authorization,
		long ClusterId,
		long SecGroupFormId )
	{
		{	$implCommaIJavaOptAtomType$ testClusterId = ClusterId;
			if (testClusterId == null) {
				return( null );
			}
		}
		{	$implCommaIJavaOptAtomType$ testSecGroupFormId = SecGroupFormId;
			if (testSecGroupFormId == null) {
				return( null );
			}
		}
		GiKbBuffSecGroupFormPKey key = (GiKbBuffSecGroupFormPKey)(schema.getGiKbBuffFactory().getFactorySecGroupForm().newPKey());
		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecGroupFormId( SecGroupFormId );
		return( readDerived( Authorization, key ) );
	}

	public IGiKbSecGroupForm readDerived( IGiKbAuthorization Authorization,
		IGiKbSecGroupFormPKey PKey )
	{
		final String S_ProcName = "GiKbRamSecGroupForm.readDerived";
		GiKbBuffSecGroupFormPKey key = (GiKbBuffSecGroupFormPKey)(schema.getGiKbBuffFactory().getFactorySecGroupForm().newPKey());
		key.setRequiredClusterId( PKey.getRequiredClusterId() );
		key.setRequiredSecGroupFormId( PKey.getRequiredSecGroupFormId() );
		IGiKbSecGroupForm buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbSecGroupForm lockDerived( IGiKbAuthorization Authorization,
		IGiKbSecGroupFormPKey PKey )
	{
		final String S_ProcName = "GiKbRamSecGroupForm.lockDerived";
		GiKbBuffSecGroupFormPKey key = (GiKbBuffSecGroupFormPKey)(schema.getGiKbBuffFactory().getFactorySecGroupForm().newPKey());
		key.setRequiredClusterId( PKey.getRequiredClusterId() );
		key.setRequiredSecGroupFormId( PKey.getRequiredSecGroupFormId() );
		IGiKbSecGroupForm buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbSecGroupForm[] readAllDerived( IGiKbAuthorization Authorization ) {
		final String S_ProcName = "GiKbRamSecGroupForm.readAllDerived";
		IGiKbSecGroupForm[] retList = new IGiKbSecGroupForm[ dictByPKey.values().size() ];
		Iterator< GiKbBuffSecGroupForm > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public IGiKbSecGroupForm[] readDerivedByClusterIdx( IGiKbAuthorization Authorization,
		long ClusterId )
	{
		final String S_ProcName = "GiKbRamSecGroupForm.readDerivedByClusterIdx";
		GiKbBuffSecGroupFormByClusterIdxKey key = (GiKbBuffSecGroupFormByClusterIdxKey)schema.getGiKbBuffFactory().getFactorySecGroupForm().newByClusterIdxKey();

		key.setRequiredClusterId( ClusterId );
		IGiKbSecGroupForm[] recArray;
		if( dictByClusterIdx.containsKey( key ) ) {
			Map< GiKbBuffSecGroupFormPKey, GiKbBuffSecGroupForm > subdictClusterIdx
				= dictByClusterIdx.get( key );
			recArray = new IGiKbSecGroupForm[ subdictClusterIdx.size() ];
			Iterator< GiKbBuffSecGroupForm > iter = subdictClusterIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffSecGroupFormPKey, GiKbBuffSecGroupForm > subdictClusterIdx
				= new HashMap< GiKbBuffSecGroupFormPKey, GiKbBuffSecGroupForm >();
			dictByClusterIdx.put( key, subdictClusterIdx );
			recArray = new IGiKbSecGroupForm[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbSecGroupForm[] readDerivedByGroupIdx( IGiKbAuthorization Authorization,
		long ClusterId,
		int SecGroupId )
	{
		final String S_ProcName = "GiKbRamSecGroupForm.readDerivedByGroupIdx";
		GiKbBuffSecGroupFormByGroupIdxKey key = (GiKbBuffSecGroupFormByGroupIdxKey)schema.getGiKbBuffFactory().getFactorySecGroupForm().newByGroupIdxKey();

		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecGroupId( SecGroupId );
		IGiKbSecGroupForm[] recArray;
		if( dictByGroupIdx.containsKey( key ) ) {
			Map< GiKbBuffSecGroupFormPKey, GiKbBuffSecGroupForm > subdictGroupIdx
				= dictByGroupIdx.get( key );
			recArray = new IGiKbSecGroupForm[ subdictGroupIdx.size() ];
			Iterator< GiKbBuffSecGroupForm > iter = subdictGroupIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffSecGroupFormPKey, GiKbBuffSecGroupForm > subdictGroupIdx
				= new HashMap< GiKbBuffSecGroupFormPKey, GiKbBuffSecGroupForm >();
			dictByGroupIdx.put( key, subdictGroupIdx );
			recArray = new IGiKbSecGroupForm[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbSecGroupForm[] readDerivedByAppIdx( IGiKbAuthorization Authorization,
		long ClusterId,
		int SecAppId )
	{
		final String S_ProcName = "GiKbRamSecGroupForm.readDerivedByAppIdx";
		GiKbBuffSecGroupFormByAppIdxKey key = (GiKbBuffSecGroupFormByAppIdxKey)schema.getGiKbBuffFactory().getFactorySecGroupForm().newByAppIdxKey();

		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecAppId( SecAppId );
		IGiKbSecGroupForm[] recArray;
		if( dictByAppIdx.containsKey( key ) ) {
			Map< GiKbBuffSecGroupFormPKey, GiKbBuffSecGroupForm > subdictAppIdx
				= dictByAppIdx.get( key );
			recArray = new IGiKbSecGroupForm[ subdictAppIdx.size() ];
			Iterator< GiKbBuffSecGroupForm > iter = subdictAppIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffSecGroupFormPKey, GiKbBuffSecGroupForm > subdictAppIdx
				= new HashMap< GiKbBuffSecGroupFormPKey, GiKbBuffSecGroupForm >();
			dictByAppIdx.put( key, subdictAppIdx );
			recArray = new IGiKbSecGroupForm[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbSecGroupForm[] readDerivedByFormIdx( IGiKbAuthorization Authorization,
		long ClusterId,
		int SecFormId )
	{
		final String S_ProcName = "GiKbRamSecGroupForm.readDerivedByFormIdx";
		GiKbBuffSecGroupFormByFormIdxKey key = (GiKbBuffSecGroupFormByFormIdxKey)schema.getGiKbBuffFactory().getFactorySecGroupForm().newByFormIdxKey();

		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecFormId( SecFormId );
		IGiKbSecGroupForm[] recArray;
		if( dictByFormIdx.containsKey( key ) ) {
			Map< GiKbBuffSecGroupFormPKey, GiKbBuffSecGroupForm > subdictFormIdx
				= dictByFormIdx.get( key );
			recArray = new IGiKbSecGroupForm[ subdictFormIdx.size() ];
			Iterator< GiKbBuffSecGroupForm > iter = subdictFormIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffSecGroupFormPKey, GiKbBuffSecGroupForm > subdictFormIdx
				= new HashMap< GiKbBuffSecGroupFormPKey, GiKbBuffSecGroupForm >();
			dictByFormIdx.put( key, subdictFormIdx );
			recArray = new IGiKbSecGroupForm[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbSecGroupForm readDerivedByUFormIdx( IGiKbAuthorization Authorization,
		long ClusterId,
		int SecGroupId,
		int SecFormId )
	{
		final String S_ProcName = "GiKbRamSecGroupForm.readDerivedByUFormIdx";
		GiKbBuffSecGroupFormByUFormIdxKey key = (GiKbBuffSecGroupFormByUFormIdxKey)schema.getGiKbBuffFactory().getFactorySecGroupForm().newByUFormIdxKey();

		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecGroupId( SecGroupId );
		key.setRequiredSecFormId( SecFormId );
		IGiKbSecGroupForm buff;
		if( dictByUFormIdx.containsKey( key ) ) {
			buff = dictByUFormIdx.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbSecGroupForm readDerivedByIdIdx( IGiKbAuthorization Authorization,
		long ClusterId,
		long SecGroupFormId )
	{
		final String S_ProcName = "GiKbRamSecGroupForm.readDerivedByIdIdx() ";
		GiKbBuffSecGroupFormPKey key = (GiKbBuffSecGroupFormPKey)(schema.getGiKbBuffFactory().getFactorySecGroupForm().newPKey());
		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecGroupFormId( SecGroupFormId );
		IGiKbSecGroupForm buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbSecGroupForm readRec( IGiKbAuthorization Authorization,
		long ClusterId,
		long SecGroupFormId )
	{
		GiKbBuffSecGroupFormPKey key = (GiKbBuffSecGroupFormPKey)(schema.getGiKbBuffFactory().getFactorySecGroupForm().newPKey());
		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecGroupFormId( SecGroupFormId );
		return( readRec( Authorization, key ) );
	}

	@Override
	public IGiKbSecGroupForm readRec( IGiKbAuthorization Authorization,
		IGiKbSecGroupFormPKey PKey )
	{
		final String S_ProcName = "GiKbRamSecGroupForm.readRec";
		IGiKbSecGroupForm buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbSecGroupForm.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbSecGroupForm lockRec( IGiKbAuthorization Authorization,
		IGiKbSecGroupFormPKey PKey )
	{
		final String S_ProcName = "lockRec";
		IGiKbSecGroupForm buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbSecGroupForm.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbSecGroupForm[] readAllRec( IGiKbAuthorization Authorization )
	{
		final String S_ProcName = "GiKbRamSecGroupForm.readAllRec";
		IGiKbSecGroupForm buff;
		ArrayList<IGiKbSecGroupForm> filteredList = new ArrayList<IGiKbSecGroupForm>();
		IGiKbSecGroupForm[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbSecGroupForm.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new IGiKbSecGroupForm[0] ) );
	}

	@Override
	public IGiKbSecGroupForm readRecByIdIdx( IGiKbAuthorization Authorization,
		long ClusterId,
		long SecGroupFormId )
	{
		final String S_ProcName = "GiKbRamSecGroupForm.readRecByIdIdx() ";
		IGiKbSecGroupForm buff = readDerivedByIdIdx( Authorization,
			ClusterId,
			SecGroupFormId );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbSecGroupForm.CLASS_CODE ) ) {
			return( (IGiKbSecGroupForm)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbSecGroupForm[] readRecByClusterIdx( IGiKbAuthorization Authorization,
		long ClusterId )
	{
		final String S_ProcName = "GiKbRamSecGroupForm.readRecByClusterIdx() ";
		IGiKbSecGroupForm buff;
		ArrayList<IGiKbSecGroupForm> filteredList = new ArrayList<IGiKbSecGroupForm>();
		IGiKbSecGroupForm[] buffList = readDerivedByClusterIdx( Authorization,
			ClusterId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbSecGroupForm.CLASS_CODE ) ) {
				filteredList.add( (IGiKbSecGroupForm)buff );
			}
		}
		return( filteredList.toArray( new IGiKbSecGroupForm[0] ) );
	}

	@Override
	public IGiKbSecGroupForm[] readRecByGroupIdx( IGiKbAuthorization Authorization,
		long ClusterId,
		int SecGroupId )
	{
		final String S_ProcName = "GiKbRamSecGroupForm.readRecByGroupIdx() ";
		IGiKbSecGroupForm buff;
		ArrayList<IGiKbSecGroupForm> filteredList = new ArrayList<IGiKbSecGroupForm>();
		IGiKbSecGroupForm[] buffList = readDerivedByGroupIdx( Authorization,
			ClusterId,
			SecGroupId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbSecGroupForm.CLASS_CODE ) ) {
				filteredList.add( (IGiKbSecGroupForm)buff );
			}
		}
		return( filteredList.toArray( new IGiKbSecGroupForm[0] ) );
	}

	@Override
	public IGiKbSecGroupForm[] readRecByAppIdx( IGiKbAuthorization Authorization,
		long ClusterId,
		int SecAppId )
	{
		final String S_ProcName = "GiKbRamSecGroupForm.readRecByAppIdx() ";
		IGiKbSecGroupForm buff;
		ArrayList<IGiKbSecGroupForm> filteredList = new ArrayList<IGiKbSecGroupForm>();
		IGiKbSecGroupForm[] buffList = readDerivedByAppIdx( Authorization,
			ClusterId,
			SecAppId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbSecGroupForm.CLASS_CODE ) ) {
				filteredList.add( (IGiKbSecGroupForm)buff );
			}
		}
		return( filteredList.toArray( new IGiKbSecGroupForm[0] ) );
	}

	@Override
	public IGiKbSecGroupForm[] readRecByFormIdx( IGiKbAuthorization Authorization,
		long ClusterId,
		int SecFormId )
	{
		final String S_ProcName = "GiKbRamSecGroupForm.readRecByFormIdx() ";
		IGiKbSecGroupForm buff;
		ArrayList<IGiKbSecGroupForm> filteredList = new ArrayList<IGiKbSecGroupForm>();
		IGiKbSecGroupForm[] buffList = readDerivedByFormIdx( Authorization,
			ClusterId,
			SecFormId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbSecGroupForm.CLASS_CODE ) ) {
				filteredList.add( (IGiKbSecGroupForm)buff );
			}
		}
		return( filteredList.toArray( new IGiKbSecGroupForm[0] ) );
	}

	@Override
	public IGiKbSecGroupForm readRecByUFormIdx( IGiKbAuthorization Authorization,
		long ClusterId,
		int SecGroupId,
		int SecFormId )
	{
		final String S_ProcName = "GiKbRamSecGroupForm.readRecByUFormIdx() ";
		IGiKbSecGroupForm buff = readDerivedByUFormIdx( Authorization,
			ClusterId,
			SecGroupId,
			SecFormId );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbSecGroupForm.CLASS_CODE ) ) {
			return( (IGiKbSecGroupForm)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbSecGroupForm updateSecGroupForm( IGiKbAuthorization Authorization,
		IGiKbSecGroupForm iBuff )
	{
		GiKbBuffSecGroupForm Buff = (GiKbBuffSecGroupForm)ensureRec(iBuff);
		GiKbBuffSecGroupFormPKey pkey = (GiKbBuffSecGroupFormPKey)(schema.getGiKbBuffFactory().getFactorySecGroupForm().newPKey());
		pkey = (GiKbBuffSecGroupFormPKey)Buff.getPKey();
		GiKbBuffSecGroupForm existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updateSecGroupForm",
				"Existing record not found",
				"Existing record not found",
				"SecGroupForm",
				"SecGroupForm",
				pkey );
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() ) {
			throw new CFCollisionDetectedException( getClass(),
				"updateSecGroupForm",
				pkey );
		}
		Buff.setRequiredRevision( Buff.getRequiredRevision() + 1 );
		GiKbBuffSecGroupFormByClusterIdxKey existingKeyClusterIdx = (GiKbBuffSecGroupFormByClusterIdxKey)schema.getGiKbBuffFactory().getFactorySecGroupForm().newByClusterIdxKey();
		existingKeyClusterIdx.setRequiredClusterId( existing.getRequiredClusterId() );

		GiKbBuffSecGroupFormByClusterIdxKey newKeyClusterIdx = (GiKbBuffSecGroupFormByClusterIdxKey)schema.getGiKbBuffFactory().getFactorySecGroupForm().newByClusterIdxKey();
		newKeyClusterIdx.setRequiredClusterId( Buff.getRequiredClusterId() );

		GiKbBuffSecGroupFormByGroupIdxKey existingKeyGroupIdx = (GiKbBuffSecGroupFormByGroupIdxKey)schema.getGiKbBuffFactory().getFactorySecGroupForm().newByGroupIdxKey();
		existingKeyGroupIdx.setRequiredClusterId( existing.getRequiredClusterId() );
		existingKeyGroupIdx.setRequiredSecGroupId( existing.getRequiredSecGroupId() );

		GiKbBuffSecGroupFormByGroupIdxKey newKeyGroupIdx = (GiKbBuffSecGroupFormByGroupIdxKey)schema.getGiKbBuffFactory().getFactorySecGroupForm().newByGroupIdxKey();
		newKeyGroupIdx.setRequiredClusterId( Buff.getRequiredClusterId() );
		newKeyGroupIdx.setRequiredSecGroupId( Buff.getRequiredSecGroupId() );

		GiKbBuffSecGroupFormByAppIdxKey existingKeyAppIdx = (GiKbBuffSecGroupFormByAppIdxKey)schema.getGiKbBuffFactory().getFactorySecGroupForm().newByAppIdxKey();
		existingKeyAppIdx.setRequiredClusterId( existing.getRequiredClusterId() );
		existingKeyAppIdx.setRequiredSecAppId( existing.getRequiredSecAppId() );

		GiKbBuffSecGroupFormByAppIdxKey newKeyAppIdx = (GiKbBuffSecGroupFormByAppIdxKey)schema.getGiKbBuffFactory().getFactorySecGroupForm().newByAppIdxKey();
		newKeyAppIdx.setRequiredClusterId( Buff.getRequiredClusterId() );
		newKeyAppIdx.setRequiredSecAppId( Buff.getRequiredSecAppId() );

		GiKbBuffSecGroupFormByFormIdxKey existingKeyFormIdx = (GiKbBuffSecGroupFormByFormIdxKey)schema.getGiKbBuffFactory().getFactorySecGroupForm().newByFormIdxKey();
		existingKeyFormIdx.setRequiredClusterId( existing.getRequiredClusterId() );
		existingKeyFormIdx.setRequiredSecFormId( existing.getRequiredSecFormId() );

		GiKbBuffSecGroupFormByFormIdxKey newKeyFormIdx = (GiKbBuffSecGroupFormByFormIdxKey)schema.getGiKbBuffFactory().getFactorySecGroupForm().newByFormIdxKey();
		newKeyFormIdx.setRequiredClusterId( Buff.getRequiredClusterId() );
		newKeyFormIdx.setRequiredSecFormId( Buff.getRequiredSecFormId() );

		GiKbBuffSecGroupFormByUFormIdxKey existingKeyUFormIdx = (GiKbBuffSecGroupFormByUFormIdxKey)schema.getGiKbBuffFactory().getFactorySecGroupForm().newByUFormIdxKey();
		existingKeyUFormIdx.setRequiredClusterId( existing.getRequiredClusterId() );
		existingKeyUFormIdx.setRequiredSecGroupId( existing.getRequiredSecGroupId() );
		existingKeyUFormIdx.setRequiredSecFormId( existing.getRequiredSecFormId() );

		GiKbBuffSecGroupFormByUFormIdxKey newKeyUFormIdx = (GiKbBuffSecGroupFormByUFormIdxKey)schema.getGiKbBuffFactory().getFactorySecGroupForm().newByUFormIdxKey();
		newKeyUFormIdx.setRequiredClusterId( Buff.getRequiredClusterId() );
		newKeyUFormIdx.setRequiredSecGroupId( Buff.getRequiredSecGroupId() );
		newKeyUFormIdx.setRequiredSecFormId( Buff.getRequiredSecFormId() );

		// Check unique indexes

		if( ! existingKeyUFormIdx.equals( newKeyUFormIdx ) ) {
			if( dictByUFormIdx.containsKey( newKeyUFormIdx ) ) {
				throw new CFUniqueIndexViolationException( getClass(),
					"updateSecGroupForm",
					"SecGroupFormUFormIdx",
					"SecGroupFormUFormIdx",
					newKeyUFormIdx );
			}
		}

		// Validate foreign keys

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableCluster().readDerivedByIdIdx( Authorization,
						Buff.getRequiredClusterId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						"updateSecGroupForm",
						"Owner",
						"Owner",
						"SecGroupFormCluster",
						"SecGroupFormCluster",
						"Cluster",
						"Cluster",
						null );
				}
			}
		}

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableSecGroup().readDerivedByIdIdx( Authorization,
						Buff.getRequiredClusterId(),
						Buff.getRequiredSecGroupId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						"updateSecGroupForm",
						"Container",
						"Container",
						"SecGroupFormGroup",
						"SecGroupFormGroup",
						"SecGroup",
						"SecGroup",
						null );
				}
			}
		}

		// Update is valid

		Map< GiKbBuffSecGroupFormPKey, GiKbBuffSecGroupForm > subdict;

		dictByPKey.remove( pkey );
		dictByPKey.put( pkey, Buff );

		subdict = dictByClusterIdx.get( existingKeyClusterIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByClusterIdx.containsKey( newKeyClusterIdx ) ) {
			subdict = dictByClusterIdx.get( newKeyClusterIdx );
		}
		else {
			subdict = new HashMap< GiKbBuffSecGroupFormPKey, GiKbBuffSecGroupForm >();
			dictByClusterIdx.put( newKeyClusterIdx, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictByGroupIdx.get( existingKeyGroupIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByGroupIdx.containsKey( newKeyGroupIdx ) ) {
			subdict = dictByGroupIdx.get( newKeyGroupIdx );
		}
		else {
			subdict = new HashMap< GiKbBuffSecGroupFormPKey, GiKbBuffSecGroupForm >();
			dictByGroupIdx.put( newKeyGroupIdx, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictByAppIdx.get( existingKeyAppIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByAppIdx.containsKey( newKeyAppIdx ) ) {
			subdict = dictByAppIdx.get( newKeyAppIdx );
		}
		else {
			subdict = new HashMap< GiKbBuffSecGroupFormPKey, GiKbBuffSecGroupForm >();
			dictByAppIdx.put( newKeyAppIdx, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictByFormIdx.get( existingKeyFormIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByFormIdx.containsKey( newKeyFormIdx ) ) {
			subdict = dictByFormIdx.get( newKeyFormIdx );
		}
		else {
			subdict = new HashMap< GiKbBuffSecGroupFormPKey, GiKbBuffSecGroupForm >();
			dictByFormIdx.put( newKeyFormIdx, subdict );
		}
		subdict.put( pkey, Buff );

		dictByUFormIdx.remove( existingKeyUFormIdx );
		dictByUFormIdx.put( newKeyUFormIdx, Buff );

		return(Buff);
	}

	@Override
	public void deleteSecGroupForm( IGiKbAuthorization Authorization,
		IGiKbSecGroupForm iBuff )
	{
		final String S_ProcName = "GiKbRamSecGroupFormTable.deleteSecGroupForm() ";
		GiKbBuffSecGroupForm Buff = (GiKbBuffSecGroupForm)ensureRec(iBuff);
		int classCode;
		GiKbBuffSecGroupFormPKey pkey = (GiKbBuffSecGroupFormPKey)(Buff.getPKey());
		GiKbBuffSecGroupForm existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deleteSecGroupForm",
				pkey );
		}
		GiKbBuffSecGroupFormByClusterIdxKey keyClusterIdx = (GiKbBuffSecGroupFormByClusterIdxKey)schema.getGiKbBuffFactory().getFactorySecGroupForm().newByClusterIdxKey();
		keyClusterIdx.setRequiredClusterId( existing.getRequiredClusterId() );

		GiKbBuffSecGroupFormByGroupIdxKey keyGroupIdx = (GiKbBuffSecGroupFormByGroupIdxKey)schema.getGiKbBuffFactory().getFactorySecGroupForm().newByGroupIdxKey();
		keyGroupIdx.setRequiredClusterId( existing.getRequiredClusterId() );
		keyGroupIdx.setRequiredSecGroupId( existing.getRequiredSecGroupId() );

		GiKbBuffSecGroupFormByAppIdxKey keyAppIdx = (GiKbBuffSecGroupFormByAppIdxKey)schema.getGiKbBuffFactory().getFactorySecGroupForm().newByAppIdxKey();
		keyAppIdx.setRequiredClusterId( existing.getRequiredClusterId() );
		keyAppIdx.setRequiredSecAppId( existing.getRequiredSecAppId() );

		GiKbBuffSecGroupFormByFormIdxKey keyFormIdx = (GiKbBuffSecGroupFormByFormIdxKey)schema.getGiKbBuffFactory().getFactorySecGroupForm().newByFormIdxKey();
		keyFormIdx.setRequiredClusterId( existing.getRequiredClusterId() );
		keyFormIdx.setRequiredSecFormId( existing.getRequiredSecFormId() );

		GiKbBuffSecGroupFormByUFormIdxKey keyUFormIdx = (GiKbBuffSecGroupFormByUFormIdxKey)schema.getGiKbBuffFactory().getFactorySecGroupForm().newByUFormIdxKey();
		keyUFormIdx.setRequiredClusterId( existing.getRequiredClusterId() );
		keyUFormIdx.setRequiredSecGroupId( existing.getRequiredSecGroupId() );
		keyUFormIdx.setRequiredSecFormId( existing.getRequiredSecFormId() );

		// Validate reverse foreign keys

		// Delete is valid
		Map< GiKbBuffSecGroupFormPKey, GiKbBuffSecGroupForm > subdict;

		dictByPKey.remove( pkey );

		subdict = dictByClusterIdx.get( keyClusterIdx );
		subdict.remove( pkey );

		subdict = dictByGroupIdx.get( keyGroupIdx );
		subdict.remove( pkey );

		subdict = dictByAppIdx.get( keyAppIdx );
		subdict.remove( pkey );

		subdict = dictByFormIdx.get( keyFormIdx );
		subdict.remove( pkey );

		dictByUFormIdx.remove( keyUFormIdx );

	}
	@Override
	public void deleteSecGroupFormByIdIdx( IGiKbAuthorization Authorization,
		long ClusterId,
		long SecGroupFormId )
	{
		GiKbBuffSecGroupFormPKey key = (GiKbBuffSecGroupFormPKey)(schema.getGiKbBuffFactory().getFactorySecGroupForm().newPKey());
		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecGroupFormId( SecGroupFormId );
		deleteSecGroupFormByIdIdx( Authorization, key );
	}

	@Override
	public void deleteSecGroupFormByIdIdx( IGiKbAuthorization Authorization,
		IGiKbSecGroupFormPKey PKey )
	{
		GiKbBuffSecGroupFormPKey key = (GiKbBuffSecGroupFormPKey)(schema.getGiKbBuffFactory().getFactorySecGroupForm().newPKey());
		key.setRequiredClusterId( PKey.getRequiredClusterId() );
		key.setRequiredSecGroupFormId( PKey.getRequiredSecGroupFormId() );
		GiKbBuffSecGroupFormPKey argKey = key;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		GiKbBuffSecGroupForm cur;
		LinkedList<GiKbBuffSecGroupForm> matchSet = new LinkedList<GiKbBuffSecGroupForm>();
		Iterator<GiKbBuffSecGroupForm> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffSecGroupForm> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffSecGroupForm)(schema.getTableSecGroupForm().readDerivedByIdIdx( Authorization,
				cur.getRequiredClusterId(),
				cur.getRequiredSecGroupFormId() ));
			deleteSecGroupForm( Authorization, cur );
		}
	}

	@Override
	public void deleteSecGroupFormByClusterIdx( IGiKbAuthorization Authorization,
		long argClusterId )
	{
		GiKbBuffSecGroupFormByClusterIdxKey key = (GiKbBuffSecGroupFormByClusterIdxKey)schema.getGiKbBuffFactory().getFactorySecGroupForm().newByClusterIdxKey();
		key.setRequiredClusterId( argClusterId );
		deleteSecGroupFormByClusterIdx( Authorization, key );
	}

	@Override
	public void deleteSecGroupFormByClusterIdx( IGiKbAuthorization Authorization,
		IGiKbSecGroupFormByClusterIdxKey argKey )
	{
		GiKbBuffSecGroupForm cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffSecGroupForm> matchSet = new LinkedList<GiKbBuffSecGroupForm>();
		Iterator<GiKbBuffSecGroupForm> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffSecGroupForm> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffSecGroupForm)(schema.getTableSecGroupForm().readDerivedByIdIdx( Authorization,
				cur.getRequiredClusterId(),
				cur.getRequiredSecGroupFormId() ));
			deleteSecGroupForm( Authorization, cur );
		}
	}

	@Override
	public void deleteSecGroupFormByGroupIdx( IGiKbAuthorization Authorization,
		long argClusterId,
		int argSecGroupId )
	{
		GiKbBuffSecGroupFormByGroupIdxKey key = (GiKbBuffSecGroupFormByGroupIdxKey)schema.getGiKbBuffFactory().getFactorySecGroupForm().newByGroupIdxKey();
		key.setRequiredClusterId( argClusterId );
		key.setRequiredSecGroupId( argSecGroupId );
		deleteSecGroupFormByGroupIdx( Authorization, key );
	}

	@Override
	public void deleteSecGroupFormByGroupIdx( IGiKbAuthorization Authorization,
		IGiKbSecGroupFormByGroupIdxKey argKey )
	{
		GiKbBuffSecGroupForm cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffSecGroupForm> matchSet = new LinkedList<GiKbBuffSecGroupForm>();
		Iterator<GiKbBuffSecGroupForm> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffSecGroupForm> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffSecGroupForm)(schema.getTableSecGroupForm().readDerivedByIdIdx( Authorization,
				cur.getRequiredClusterId(),
				cur.getRequiredSecGroupFormId() ));
			deleteSecGroupForm( Authorization, cur );
		}
	}

	@Override
	public void deleteSecGroupFormByAppIdx( IGiKbAuthorization Authorization,
		long argClusterId,
		int argSecAppId )
	{
		GiKbBuffSecGroupFormByAppIdxKey key = (GiKbBuffSecGroupFormByAppIdxKey)schema.getGiKbBuffFactory().getFactorySecGroupForm().newByAppIdxKey();
		key.setRequiredClusterId( argClusterId );
		key.setRequiredSecAppId( argSecAppId );
		deleteSecGroupFormByAppIdx( Authorization, key );
	}

	@Override
	public void deleteSecGroupFormByAppIdx( IGiKbAuthorization Authorization,
		IGiKbSecGroupFormByAppIdxKey argKey )
	{
		GiKbBuffSecGroupForm cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffSecGroupForm> matchSet = new LinkedList<GiKbBuffSecGroupForm>();
		Iterator<GiKbBuffSecGroupForm> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffSecGroupForm> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffSecGroupForm)(schema.getTableSecGroupForm().readDerivedByIdIdx( Authorization,
				cur.getRequiredClusterId(),
				cur.getRequiredSecGroupFormId() ));
			deleteSecGroupForm( Authorization, cur );
		}
	}

	@Override
	public void deleteSecGroupFormByFormIdx( IGiKbAuthorization Authorization,
		long argClusterId,
		int argSecFormId )
	{
		GiKbBuffSecGroupFormByFormIdxKey key = (GiKbBuffSecGroupFormByFormIdxKey)schema.getGiKbBuffFactory().getFactorySecGroupForm().newByFormIdxKey();
		key.setRequiredClusterId( argClusterId );
		key.setRequiredSecFormId( argSecFormId );
		deleteSecGroupFormByFormIdx( Authorization, key );
	}

	@Override
	public void deleteSecGroupFormByFormIdx( IGiKbAuthorization Authorization,
		IGiKbSecGroupFormByFormIdxKey argKey )
	{
		GiKbBuffSecGroupForm cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffSecGroupForm> matchSet = new LinkedList<GiKbBuffSecGroupForm>();
		Iterator<GiKbBuffSecGroupForm> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffSecGroupForm> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffSecGroupForm)(schema.getTableSecGroupForm().readDerivedByIdIdx( Authorization,
				cur.getRequiredClusterId(),
				cur.getRequiredSecGroupFormId() ));
			deleteSecGroupForm( Authorization, cur );
		}
	}

	@Override
	public void deleteSecGroupFormByUFormIdx( IGiKbAuthorization Authorization,
		long argClusterId,
		int argSecGroupId,
		int argSecFormId )
	{
		GiKbBuffSecGroupFormByUFormIdxKey key = (GiKbBuffSecGroupFormByUFormIdxKey)schema.getGiKbBuffFactory().getFactorySecGroupForm().newByUFormIdxKey();
		key.setRequiredClusterId( argClusterId );
		key.setRequiredSecGroupId( argSecGroupId );
		key.setRequiredSecFormId( argSecFormId );
		deleteSecGroupFormByUFormIdx( Authorization, key );
	}

	@Override
	public void deleteSecGroupFormByUFormIdx( IGiKbAuthorization Authorization,
		IGiKbSecGroupFormByUFormIdxKey argKey )
	{
		GiKbBuffSecGroupForm cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffSecGroupForm> matchSet = new LinkedList<GiKbBuffSecGroupForm>();
		Iterator<GiKbBuffSecGroupForm> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffSecGroupForm> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffSecGroupForm)(schema.getTableSecGroupForm().readDerivedByIdIdx( Authorization,
				cur.getRequiredClusterId(),
				cur.getRequiredSecGroupFormId() ));
			deleteSecGroupForm( Authorization, cur );
		}
	}
}
