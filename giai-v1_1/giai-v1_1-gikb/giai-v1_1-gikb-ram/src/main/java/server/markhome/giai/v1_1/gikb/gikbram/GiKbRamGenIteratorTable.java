
// Description: Java 25 in-memory RAM DbIO implementation for GenIterator.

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
 *	GiKbRamGenIteratorTable in-memory RAM DbIO implementation
 *	for GenIterator.
 */
public class GiKbRamGenIteratorTable
	implements IGiKbGenIteratorTable
{
	private IGiKbSchema schema;
	private Map< IGiKbGenItemPKey,
				GiKbBuffGenIterator > dictByPKey
		= new HashMap< IGiKbGenItemPKey,
				GiKbBuffGenIterator >();

	public GiKbRamGenIteratorTable( IGiKbSchema argSchema ) {
		schema = argSchema;
	}

	public GiKbBuffGenItem ensureRec(IGiKbGenItem rec) {
		if (rec == null) {
			return( null );
		}
		else {
			return (((GiKbBuffGenItemFactoryService)(schema.getGiKbBuffFactory().getFactoryGenItem())).ensureRec(rec));
		}
	}

	@Override
	public IGiKbGenIterator createGenIterator( IGiKbAuthorization Authorization,
		IGiKbGenIterator iBuff )
	{
		final String S_ProcName = "createGenIterator";
		
		GiKbBuffGenIterator Buff = (GiKbBuffGenIterator)(schema.getTableGenItem().createGenItem( Authorization,
			iBuff ));
		GiKbBuffGenItemPKey pkey = (GiKbBuffGenItemPKey)(schema.getGiKbBuffFactory().getFactoryGenItem().newPKey());
		pkey = (GiKbBuffGenItemPKey)Buff.getPKey();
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
				if( null == schema.getTableGenItem().readDerivedByItemIdIdx( Authorization,
						Buff.getRequiredTenantId(),
						Buff.getRequiredCartridgeId(),
						Buff.getRequiredItemId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						S_ProcName,
						"Superclass",
						"Superclass",
						"SuperClass",
						"SuperClass",
						"GenItem",
						"GenItem",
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
			if (classCode == IGiKbGenIterator.CLASS_CODE) {
				GiKbBuffGenIterator retbuff = ((GiKbBuffGenIterator)(schema.getGiKbBuffFactory().getFactoryGenIterator().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public IGiKbGenIterator readDerived( IGiKbAuthorization Authorization,
		long TenantId,
		long CartridgeId,
		long ItemId )
	{
		{	$implCommaIJavaOptAtomType$ testTenantId = TenantId;
			if (testTenantId == null) {
				return( null );
			}
		}
		{	$implCommaIJavaOptAtomType$ testCartridgeId = CartridgeId;
			if (testCartridgeId == null) {
				return( null );
			}
		}
		{	$implCommaIJavaOptAtomType$ testItemId = ItemId;
			if (testItemId == null) {
				return( null );
			}
		}
		GiKbBuffGenItemPKey key = (GiKbBuffGenItemPKey)(schema.getGiKbBuffFactory().getFactoryGenItem().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredCartridgeId( CartridgeId );
		key.setRequiredItemId( ItemId );
		return( readDerived( Authorization, key ) );
	}

	public IGiKbGenIterator readDerived( IGiKbAuthorization Authorization,
		IGiKbGenItemPKey PKey )
	{
		final String S_ProcName = "GiKbRamGenIterator.readDerived";
		GiKbBuffGenItemPKey key = (GiKbBuffGenItemPKey)(schema.getGiKbBuffFactory().getFactoryGenItem().newPKey());
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredCartridgeId( PKey.getRequiredCartridgeId() );
		key.setRequiredItemId( PKey.getRequiredItemId() );
		IGiKbGenIterator buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGenIterator lockDerived( IGiKbAuthorization Authorization,
		IGiKbGenItemPKey PKey )
	{
		final String S_ProcName = "GiKbRamGenIterator.lockDerived";
		GiKbBuffGenItemPKey key = (GiKbBuffGenItemPKey)(schema.getGiKbBuffFactory().getFactoryGenItem().newPKey());
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredCartridgeId( PKey.getRequiredCartridgeId() );
		key.setRequiredItemId( PKey.getRequiredItemId() );
		IGiKbGenIterator buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGenIterator[] readAllDerived( IGiKbAuthorization Authorization ) {
		final String S_ProcName = "GiKbRamGenIterator.readAllDerived";
		IGiKbGenIterator[] retList = new IGiKbGenIterator[ dictByPKey.values().size() ];
		Iterator< GiKbBuffGenIterator > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public IGiKbGenIterator[] readDerivedByTenantIdx( IGiKbAuthorization Authorization,
		long TenantId )
	{
		final String S_ProcName = "GiKbRamGenItem.readDerivedByTenantIdx";
		IGiKbGenItem buffList[] = schema.getTableGenItem().readDerivedByTenantIdx( Authorization,
			TenantId );
		if( buffList == null ) {
			return( null );
		}
		else {
			IGiKbGenItem buff;
			ArrayList<IGiKbGenIterator> filteredList = new ArrayList<IGiKbGenIterator>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IGiKbGenIterator ) ) {
					filteredList.add( (IGiKbGenIterator)buff );
				}
			}
			return( filteredList.toArray( new IGiKbGenIterator[0] ) );
		}
	}

	@Override
	public IGiKbGenIterator[] readDerivedByCartIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long CartridgeId )
	{
		final String S_ProcName = "GiKbRamGenItem.readDerivedByCartIdx";
		IGiKbGenItem buffList[] = schema.getTableGenItem().readDerivedByCartIdx( Authorization,
			TenantId,
			CartridgeId );
		if( buffList == null ) {
			return( null );
		}
		else {
			IGiKbGenItem buff;
			ArrayList<IGiKbGenIterator> filteredList = new ArrayList<IGiKbGenIterator>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IGiKbGenIterator ) ) {
					filteredList.add( (IGiKbGenIterator)buff );
				}
			}
			return( filteredList.toArray( new IGiKbGenIterator[0] ) );
		}
	}

	@Override
	public IGiKbGenIterator[] readDerivedByRuleTypeIdx( IGiKbAuthorization Authorization,
		short RuleTypeId )
	{
		final String S_ProcName = "GiKbRamGenItem.readDerivedByRuleTypeIdx";
		IGiKbGenItem buffList[] = schema.getTableGenItem().readDerivedByRuleTypeIdx( Authorization,
			RuleTypeId );
		if( buffList == null ) {
			return( null );
		}
		else {
			IGiKbGenItem buff;
			ArrayList<IGiKbGenIterator> filteredList = new ArrayList<IGiKbGenIterator>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IGiKbGenIterator ) ) {
					filteredList.add( (IGiKbGenIterator)buff );
				}
			}
			return( filteredList.toArray( new IGiKbGenIterator[0] ) );
		}
	}

	@Override
	public IGiKbGenIterator[] readDerivedByToolSetIdx( IGiKbAuthorization Authorization,
		short ToolSetId )
	{
		final String S_ProcName = "GiKbRamGenItem.readDerivedByToolSetIdx";
		IGiKbGenItem buffList[] = schema.getTableGenItem().readDerivedByToolSetIdx( Authorization,
			ToolSetId );
		if( buffList == null ) {
			return( null );
		}
		else {
			IGiKbGenItem buff;
			ArrayList<IGiKbGenIterator> filteredList = new ArrayList<IGiKbGenIterator>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IGiKbGenIterator ) ) {
					filteredList.add( (IGiKbGenIterator)buff );
				}
			}
			return( filteredList.toArray( new IGiKbGenIterator[0] ) );
		}
	}

	@Override
	public IGiKbGenIterator[] readDerivedByScopeIdx( IGiKbAuthorization Authorization,
		Short ScopeDefId )
	{
		final String S_ProcName = "GiKbRamGenItem.readDerivedByScopeIdx";
		IGiKbGenItem buffList[] = schema.getTableGenItem().readDerivedByScopeIdx( Authorization,
			ScopeDefId );
		if( buffList == null ) {
			return( null );
		}
		else {
			IGiKbGenItem buff;
			ArrayList<IGiKbGenIterator> filteredList = new ArrayList<IGiKbGenIterator>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IGiKbGenIterator ) ) {
					filteredList.add( (IGiKbGenIterator)buff );
				}
			}
			return( filteredList.toArray( new IGiKbGenIterator[0] ) );
		}
	}

	@Override
	public IGiKbGenIterator[] readDerivedByGenDefIdx( IGiKbAuthorization Authorization,
		short GenDefId )
	{
		final String S_ProcName = "GiKbRamGenItem.readDerivedByGenDefIdx";
		IGiKbGenItem buffList[] = schema.getTableGenItem().readDerivedByGenDefIdx( Authorization,
			GenDefId );
		if( buffList == null ) {
			return( null );
		}
		else {
			IGiKbGenItem buff;
			ArrayList<IGiKbGenIterator> filteredList = new ArrayList<IGiKbGenIterator>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IGiKbGenIterator ) ) {
					filteredList.add( (IGiKbGenIterator)buff );
				}
			}
			return( filteredList.toArray( new IGiKbGenIterator[0] ) );
		}
	}

	@Override
	public IGiKbGenIterator readDerivedByAltIdx( IGiKbAuthorization Authorization,
		String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId )
	{
		final String S_ProcName = "GiKbRamGenItem.readDerivedByAltIdx";
		IGiKbGenItem buff = schema.getTableGenItem().readDerivedByAltIdx( Authorization,
			Name,
			ToolSetId,
			ScopeDefId,
			GenDefId );
		if( buff == null ) {
			return( null );
		}
		else if( buff instanceof IGiKbGenIterator ) {
			return( (IGiKbGenIterator)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbGenIterator[] readDerivedByGelExecIdx( IGiKbAuthorization Authorization,
		Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId )
	{
		final String S_ProcName = "GiKbRamGenItem.readDerivedByGelExecIdx";
		IGiKbGenItem buffList[] = schema.getTableGenItem().readDerivedByGelExecIdx( Authorization,
			GelExecutableTenantId,
			GelExecutableGelCacheId,
			GelExecutableId );
		if( buffList == null ) {
			return( null );
		}
		else {
			IGiKbGenItem buff;
			ArrayList<IGiKbGenIterator> filteredList = new ArrayList<IGiKbGenIterator>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IGiKbGenIterator ) ) {
					filteredList.add( (IGiKbGenIterator)buff );
				}
			}
			return( filteredList.toArray( new IGiKbGenIterator[0] ) );
		}
	}

	@Override
	public IGiKbGenIterator[] readDerivedByProbeIdx( IGiKbAuthorization Authorization,
		Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId )
	{
		final String S_ProcName = "GiKbRamGenItem.readDerivedByProbeIdx";
		IGiKbGenItem buffList[] = schema.getTableGenItem().readDerivedByProbeIdx( Authorization,
			ProbeTenantId,
			ProbeCartridgeId,
			ProbeGenItemId );
		if( buffList == null ) {
			return( null );
		}
		else {
			IGiKbGenItem buff;
			ArrayList<IGiKbGenIterator> filteredList = new ArrayList<IGiKbGenIterator>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IGiKbGenIterator ) ) {
					filteredList.add( (IGiKbGenIterator)buff );
				}
			}
			return( filteredList.toArray( new IGiKbGenIterator[0] ) );
		}
	}

	@Override
	public IGiKbGenIterator readDerivedByItemIdIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long CartridgeId,
		long ItemId )
	{
		final String S_ProcName = "GiKbRamGenItem.readDerivedByItemIdIdx() ";
		GiKbBuffGenItemPKey key = (GiKbBuffGenItemPKey)(schema.getGiKbBuffFactory().getFactoryGenItem().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredCartridgeId( CartridgeId );
		key.setRequiredItemId( ItemId );
		IGiKbGenIterator buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGenIterator readRec( IGiKbAuthorization Authorization,
		long TenantId,
		long CartridgeId,
		long ItemId )
	{
		GiKbBuffGenItemPKey key = (GiKbBuffGenItemPKey)(schema.getGiKbBuffFactory().getFactoryGenItem().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredCartridgeId( CartridgeId );
		key.setRequiredItemId( ItemId );
		return( readRec( Authorization, key ) );
	}

	@Override
	public IGiKbGenIterator readRec( IGiKbAuthorization Authorization,
		IGiKbGenItemPKey PKey )
	{
		final String S_ProcName = "GiKbRamGenIterator.readRec";
		IGiKbGenIterator buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbGenIterator.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGenIterator lockRec( IGiKbAuthorization Authorization,
		IGiKbGenItemPKey PKey )
	{
		final String S_ProcName = "lockRec";
		IGiKbGenIterator buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbGenIterator.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGenIterator[] readAllRec( IGiKbAuthorization Authorization )
	{
		final String S_ProcName = "GiKbRamGenIterator.readAllRec";
		IGiKbGenIterator buff;
		ArrayList<IGiKbGenIterator> filteredList = new ArrayList<IGiKbGenIterator>();
		IGiKbGenIterator[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGenIterator.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new IGiKbGenIterator[0] ) );
	}

	@Override
	public IGiKbGenIterator readRecByItemIdIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long CartridgeId,
		long ItemId )
	{
		final String S_ProcName = "GiKbRamGenItem.readRecByItemIdIdx() ";
		IGiKbGenIterator buff = readDerivedByItemIdIdx( Authorization,
			TenantId,
			CartridgeId,
			ItemId );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbGenItem.CLASS_CODE ) ) {
			return( (IGiKbGenIterator)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbGenIterator[] readRecByTenantIdx( IGiKbAuthorization Authorization,
		long TenantId )
	{
		final String S_ProcName = "GiKbRamGenItem.readRecByTenantIdx() ";
		IGiKbGenIterator buff;
		ArrayList<IGiKbGenIterator> filteredList = new ArrayList<IGiKbGenIterator>();
		IGiKbGenIterator[] buffList = readDerivedByTenantIdx( Authorization,
			TenantId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGenItem.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGenIterator)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGenIterator[0] ) );
	}

	@Override
	public IGiKbGenIterator[] readRecByCartIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long CartridgeId )
	{
		final String S_ProcName = "GiKbRamGenItem.readRecByCartIdx() ";
		IGiKbGenIterator buff;
		ArrayList<IGiKbGenIterator> filteredList = new ArrayList<IGiKbGenIterator>();
		IGiKbGenIterator[] buffList = readDerivedByCartIdx( Authorization,
			TenantId,
			CartridgeId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGenItem.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGenIterator)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGenIterator[0] ) );
	}

	@Override
	public IGiKbGenIterator[] readRecByRuleTypeIdx( IGiKbAuthorization Authorization,
		short RuleTypeId )
	{
		final String S_ProcName = "GiKbRamGenItem.readRecByRuleTypeIdx() ";
		IGiKbGenIterator buff;
		ArrayList<IGiKbGenIterator> filteredList = new ArrayList<IGiKbGenIterator>();
		IGiKbGenIterator[] buffList = readDerivedByRuleTypeIdx( Authorization,
			RuleTypeId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGenItem.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGenIterator)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGenIterator[0] ) );
	}

	@Override
	public IGiKbGenIterator[] readRecByToolSetIdx( IGiKbAuthorization Authorization,
		short ToolSetId )
	{
		final String S_ProcName = "GiKbRamGenItem.readRecByToolSetIdx() ";
		IGiKbGenIterator buff;
		ArrayList<IGiKbGenIterator> filteredList = new ArrayList<IGiKbGenIterator>();
		IGiKbGenIterator[] buffList = readDerivedByToolSetIdx( Authorization,
			ToolSetId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGenItem.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGenIterator)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGenIterator[0] ) );
	}

	@Override
	public IGiKbGenIterator[] readRecByScopeIdx( IGiKbAuthorization Authorization,
		Short ScopeDefId )
	{
		final String S_ProcName = "GiKbRamGenItem.readRecByScopeIdx() ";
		IGiKbGenIterator buff;
		ArrayList<IGiKbGenIterator> filteredList = new ArrayList<IGiKbGenIterator>();
		IGiKbGenIterator[] buffList = readDerivedByScopeIdx( Authorization,
			ScopeDefId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGenItem.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGenIterator)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGenIterator[0] ) );
	}

	@Override
	public IGiKbGenIterator[] readRecByGenDefIdx( IGiKbAuthorization Authorization,
		short GenDefId )
	{
		final String S_ProcName = "GiKbRamGenItem.readRecByGenDefIdx() ";
		IGiKbGenIterator buff;
		ArrayList<IGiKbGenIterator> filteredList = new ArrayList<IGiKbGenIterator>();
		IGiKbGenIterator[] buffList = readDerivedByGenDefIdx( Authorization,
			GenDefId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGenItem.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGenIterator)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGenIterator[0] ) );
	}

	@Override
	public IGiKbGenIterator readRecByAltIdx( IGiKbAuthorization Authorization,
		String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId )
	{
		final String S_ProcName = "GiKbRamGenItem.readRecByAltIdx() ";
		IGiKbGenIterator buff = readDerivedByAltIdx( Authorization,
			Name,
			ToolSetId,
			ScopeDefId,
			GenDefId );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbGenItem.CLASS_CODE ) ) {
			return( (IGiKbGenIterator)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbGenIterator[] readRecByGelExecIdx( IGiKbAuthorization Authorization,
		Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId )
	{
		final String S_ProcName = "GiKbRamGenItem.readRecByGelExecIdx() ";
		IGiKbGenIterator buff;
		ArrayList<IGiKbGenIterator> filteredList = new ArrayList<IGiKbGenIterator>();
		IGiKbGenIterator[] buffList = readDerivedByGelExecIdx( Authorization,
			GelExecutableTenantId,
			GelExecutableGelCacheId,
			GelExecutableId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGenItem.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGenIterator)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGenIterator[0] ) );
	}

	@Override
	public IGiKbGenIterator[] readRecByProbeIdx( IGiKbAuthorization Authorization,
		Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId )
	{
		final String S_ProcName = "GiKbRamGenItem.readRecByProbeIdx() ";
		IGiKbGenIterator buff;
		ArrayList<IGiKbGenIterator> filteredList = new ArrayList<IGiKbGenIterator>();
		IGiKbGenIterator[] buffList = readDerivedByProbeIdx( Authorization,
			ProbeTenantId,
			ProbeCartridgeId,
			ProbeGenItemId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGenItem.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGenIterator)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGenIterator[0] ) );
	}

	@Override
	public IGiKbGenIterator updateGenIterator( IGiKbAuthorization Authorization,
		IGiKbGenIterator iBuff )
	{
		GiKbBuffGenIterator Buff = (GiKbBuffGenIterator)(schema.getTableGenItem().updateGenItem( Authorization,	iBuff ));
		GiKbBuffGenItemPKey pkey = (GiKbBuffGenItemPKey)(schema.getGiKbBuffFactory().getFactoryGenItem().newPKey());
		pkey = (GiKbBuffGenItemPKey)Buff.getPKey();
		GiKbBuffGenIterator existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updateGenIterator",
				"Existing record not found",
				"Existing record not found",
				"GenIterator",
				"GenIterator",
				pkey );
		}
		// Check unique indexes

		// Validate foreign keys

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableGenItem().readDerivedByItemIdIdx( Authorization,
						Buff.getRequiredTenantId(),
						Buff.getRequiredCartridgeId(),
						Buff.getRequiredItemId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						"updateGenIterator",
						"Superclass",
						"Superclass",
						"SuperClass",
						"SuperClass",
						"GenItem",
						"GenItem",
						null );
				}
			}
		}

		// Update is valid

		Map< GiKbBuffGenItemPKey, GiKbBuffGenIterator > subdict;

		dictByPKey.remove( pkey );
		dictByPKey.put( pkey, Buff );

		return(Buff);
	}

	@Override
	public void deleteGenIterator( IGiKbAuthorization Authorization,
		IGiKbGenIterator iBuff )
	{
		final String S_ProcName = "GiKbRamGenIteratorTable.deleteGenIterator() ";
		GiKbBuffGenIterator Buff = (GiKbBuffGenIterator)ensureRec(iBuff);
		int classCode;
		GiKbBuffGenItemPKey pkey = (GiKbBuffGenItemPKey)(Buff.getPKey());
		GiKbBuffGenIterator existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deleteGenIterator",
				pkey );
		}
		// Short circuit self-referential code to prevent stack overflows
		if( null != schema.getTableGelExecutable().readDerivedByPIdx( Authorization,
						existing.getOptionalGelExecutableTenantId(),
						existing.getOptionalGelExecutableGelCacheId(),
						existing.getOptionalGelExecutableId() ) ) {
			schema.getTableGelExecutable().deleteGelExecutableByPIdx( Authorization,
						existing.getOptionalGelExecutableTenantId(),
						existing.getOptionalGelExecutableGelCacheId(),
						existing.getOptionalGelExecutableId() );
		}
		// Validate reverse foreign keys

		// Delete is valid
		Map< GiKbBuffGenItemPKey, GiKbBuffGenIterator > subdict;

		dictByPKey.remove( pkey );

		schema.getTableGenItem().deleteGenItem( Authorization,
			Buff );
	}
	@Override
	public void deleteGenIteratorByItemIdIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long CartridgeId,
		long ItemId )
	{
		GiKbBuffGenItemPKey key = (GiKbBuffGenItemPKey)(schema.getGiKbBuffFactory().getFactoryGenItem().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredCartridgeId( CartridgeId );
		key.setRequiredItemId( ItemId );
		deleteGenIteratorByItemIdIdx( Authorization, key );
	}

	@Override
	public void deleteGenIteratorByItemIdIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemPKey PKey )
	{
		GiKbBuffGenItemPKey key = (GiKbBuffGenItemPKey)(schema.getGiKbBuffFactory().getFactoryGenItem().newPKey());
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredCartridgeId( PKey.getRequiredCartridgeId() );
		key.setRequiredItemId( PKey.getRequiredItemId() );
		GiKbBuffGenItemPKey argKey = key;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		GiKbBuffGenIterator cur;
		LinkedList<GiKbBuffGenIterator> matchSet = new LinkedList<GiKbBuffGenIterator>();
		Iterator<GiKbBuffGenIterator> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGenIterator> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGenIterator)(schema.getTableGenIterator().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() ));
			deleteGenIterator( Authorization, cur );
		}
	}

	@Override
	public void deleteGenIteratorByTenantIdx( IGiKbAuthorization Authorization,
		long argTenantId )
	{
		GiKbBuffGenItemByTenantIdxKey key = (GiKbBuffGenItemByTenantIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByTenantIdxKey();
		key.setRequiredTenantId( argTenantId );
		deleteGenIteratorByTenantIdx( Authorization, key );
	}

	@Override
	public void deleteGenIteratorByTenantIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByTenantIdxKey argKey )
	{
		GiKbBuffGenIterator cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGenIterator> matchSet = new LinkedList<GiKbBuffGenIterator>();
		Iterator<GiKbBuffGenIterator> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGenIterator> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGenIterator)(schema.getTableGenIterator().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() ));
			deleteGenIterator( Authorization, cur );
		}
	}

	@Override
	public void deleteGenIteratorByCartIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		long argCartridgeId )
	{
		GiKbBuffGenItemByCartIdxKey key = (GiKbBuffGenItemByCartIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByCartIdxKey();
		key.setRequiredTenantId( argTenantId );
		key.setRequiredCartridgeId( argCartridgeId );
		deleteGenIteratorByCartIdx( Authorization, key );
	}

	@Override
	public void deleteGenIteratorByCartIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByCartIdxKey argKey )
	{
		GiKbBuffGenIterator cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGenIterator> matchSet = new LinkedList<GiKbBuffGenIterator>();
		Iterator<GiKbBuffGenIterator> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGenIterator> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGenIterator)(schema.getTableGenIterator().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() ));
			deleteGenIterator( Authorization, cur );
		}
	}

	@Override
	public void deleteGenIteratorByRuleTypeIdx( IGiKbAuthorization Authorization,
		short argRuleTypeId )
	{
		GiKbBuffGenItemByRuleTypeIdxKey key = (GiKbBuffGenItemByRuleTypeIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByRuleTypeIdxKey();
		key.setRequiredRuleTypeId( argRuleTypeId );
		deleteGenIteratorByRuleTypeIdx( Authorization, key );
	}

	@Override
	public void deleteGenIteratorByRuleTypeIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByRuleTypeIdxKey argKey )
	{
		GiKbBuffGenIterator cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGenIterator> matchSet = new LinkedList<GiKbBuffGenIterator>();
		Iterator<GiKbBuffGenIterator> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGenIterator> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGenIterator)(schema.getTableGenIterator().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() ));
			deleteGenIterator( Authorization, cur );
		}
	}

	@Override
	public void deleteGenIteratorByToolSetIdx( IGiKbAuthorization Authorization,
		short argToolSetId )
	{
		GiKbBuffGenItemByToolSetIdxKey key = (GiKbBuffGenItemByToolSetIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByToolSetIdxKey();
		key.setRequiredToolSetId( argToolSetId );
		deleteGenIteratorByToolSetIdx( Authorization, key );
	}

	@Override
	public void deleteGenIteratorByToolSetIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByToolSetIdxKey argKey )
	{
		GiKbBuffGenIterator cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGenIterator> matchSet = new LinkedList<GiKbBuffGenIterator>();
		Iterator<GiKbBuffGenIterator> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGenIterator> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGenIterator)(schema.getTableGenIterator().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() ));
			deleteGenIterator( Authorization, cur );
		}
	}

	@Override
	public void deleteGenIteratorByScopeIdx( IGiKbAuthorization Authorization,
		Short argScopeDefId )
	{
		GiKbBuffGenItemByScopeIdxKey key = (GiKbBuffGenItemByScopeIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByScopeIdxKey();
		key.setOptionalScopeDefId( argScopeDefId );
		deleteGenIteratorByScopeIdx( Authorization, key );
	}

	@Override
	public void deleteGenIteratorByScopeIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByScopeIdxKey argKey )
	{
		GiKbBuffGenIterator cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalScopeDefId() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGenIterator> matchSet = new LinkedList<GiKbBuffGenIterator>();
		Iterator<GiKbBuffGenIterator> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGenIterator> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGenIterator)(schema.getTableGenIterator().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() ));
			deleteGenIterator( Authorization, cur );
		}
	}

	@Override
	public void deleteGenIteratorByGenDefIdx( IGiKbAuthorization Authorization,
		short argGenDefId )
	{
		GiKbBuffGenItemByGenDefIdxKey key = (GiKbBuffGenItemByGenDefIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByGenDefIdxKey();
		key.setRequiredGenDefId( argGenDefId );
		deleteGenIteratorByGenDefIdx( Authorization, key );
	}

	@Override
	public void deleteGenIteratorByGenDefIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByGenDefIdxKey argKey )
	{
		GiKbBuffGenIterator cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGenIterator> matchSet = new LinkedList<GiKbBuffGenIterator>();
		Iterator<GiKbBuffGenIterator> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGenIterator> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGenIterator)(schema.getTableGenIterator().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() ));
			deleteGenIterator( Authorization, cur );
		}
	}

	@Override
	public void deleteGenIteratorByAltIdx( IGiKbAuthorization Authorization,
		String argName,
		short argToolSetId,
		Short argScopeDefId,
		short argGenDefId )
	{
		GiKbBuffGenItemByAltIdxKey key = (GiKbBuffGenItemByAltIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByAltIdxKey();
		key.setRequiredName( argName );
		key.setRequiredToolSetId( argToolSetId );
		key.setOptionalScopeDefId( argScopeDefId );
		key.setRequiredGenDefId( argGenDefId );
		deleteGenIteratorByAltIdx( Authorization, key );
	}

	@Override
	public void deleteGenIteratorByAltIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByAltIdxKey argKey )
	{
		GiKbBuffGenIterator cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( argKey.getOptionalScopeDefId() != null ) {
			anyNotNull = true;
		}
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGenIterator> matchSet = new LinkedList<GiKbBuffGenIterator>();
		Iterator<GiKbBuffGenIterator> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGenIterator> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGenIterator)(schema.getTableGenIterator().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() ));
			deleteGenIterator( Authorization, cur );
		}
	}

	@Override
	public void deleteGenIteratorByGelExecIdx( IGiKbAuthorization Authorization,
		Long argGelExecutableTenantId,
		Long argGelExecutableGelCacheId,
		Long argGelExecutableId )
	{
		GiKbBuffGenItemByGelExecIdxKey key = (GiKbBuffGenItemByGelExecIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByGelExecIdxKey();
		key.setOptionalGelExecutableTenantId( argGelExecutableTenantId );
		key.setOptionalGelExecutableGelCacheId( argGelExecutableGelCacheId );
		key.setOptionalGelExecutableId( argGelExecutableId );
		deleteGenIteratorByGelExecIdx( Authorization, key );
	}

	@Override
	public void deleteGenIteratorByGelExecIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByGelExecIdxKey argKey )
	{
		GiKbBuffGenIterator cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalGelExecutableTenantId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalGelExecutableGelCacheId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalGelExecutableId() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGenIterator> matchSet = new LinkedList<GiKbBuffGenIterator>();
		Iterator<GiKbBuffGenIterator> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGenIterator> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGenIterator)(schema.getTableGenIterator().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() ));
			deleteGenIterator( Authorization, cur );
		}
	}

	@Override
	public void deleteGenIteratorByProbeIdx( IGiKbAuthorization Authorization,
		Long argProbeTenantId,
		Long argProbeCartridgeId,
		Long argProbeGenItemId )
	{
		GiKbBuffGenItemByProbeIdxKey key = (GiKbBuffGenItemByProbeIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByProbeIdxKey();
		key.setOptionalProbeTenantId( argProbeTenantId );
		key.setOptionalProbeCartridgeId( argProbeCartridgeId );
		key.setOptionalProbeGenItemId( argProbeGenItemId );
		deleteGenIteratorByProbeIdx( Authorization, key );
	}

	@Override
	public void deleteGenIteratorByProbeIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByProbeIdxKey argKey )
	{
		GiKbBuffGenIterator cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalProbeTenantId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalProbeCartridgeId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalProbeGenItemId() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGenIterator> matchSet = new LinkedList<GiKbBuffGenIterator>();
		Iterator<GiKbBuffGenIterator> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGenIterator> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGenIterator)(schema.getTableGenIterator().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() ));
			deleteGenIterator( Authorization, cur );
		}
	}
}
