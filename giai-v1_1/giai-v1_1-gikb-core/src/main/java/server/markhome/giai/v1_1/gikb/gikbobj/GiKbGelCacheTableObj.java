// Description: Java 25 Table Object implementation for GelCache.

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

package server.markhome.giai.v1_1.gikb.gikbobj;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;

import server.markhome.giai.v1_1.gikb.gikbpub.*;
import server.markhome.giai.v1_1.gikb.gikbprot.*;
import server.markhome.giai.v1_1.gikb.gikb.*;
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;
import server.markhome.giai.v1_1.gikb.gikbprotobj.*;

public class GiKbGelCacheTableObj
	implements IGiKbGelCacheTableObj
{
	protected IGiKbSchemaObj schema;
	protected static int runtimeClassCode = IGiKbGelCache.CLASS_CODE;
	protected static final int backingClassCode = IGiKbGelCache.CLASS_CODE;
	private Map<IGiKbGelCachePKey, IGiKbGelCacheObj> members;
	private Map<IGiKbGelCachePKey, IGiKbGelCacheObj> allGelCache;
	private Map< IGiKbGelCacheByTenantIdxKey,
		Map<IGiKbGelCachePKey, IGiKbGelCacheObj > > indexByTenantIdx;
	private Map< IGiKbGelCacheByAltIdxKey,
		IGiKbGelCacheObj > indexByAltIdx;
	public static String TABLE_NAME = "GelCache";
	public static String TABLE_DBNAME = "gelcache";

	public GiKbGelCacheTableObj() {
		schema = null;
		members = new HashMap<IGiKbGelCachePKey, IGiKbGelCacheObj>();
		allGelCache = null;
		indexByTenantIdx = null;
		indexByAltIdx = null;
	}

	public GiKbGelCacheTableObj( IGiKbSchemaObj argSchema ) {
		schema = (IGiKbSchemaObj)argSchema;
		members = new HashMap<IGiKbGelCachePKey, IGiKbGelCacheObj>();
		allGelCache = null;
		indexByTenantIdx = null;
		indexByAltIdx = null;
	}
	
	/**
	 *	Get class code always returns the runtime class code for the objects, which is not stable until the application is done initializing and registering its objects.
	 *
	 *	@return runtime classcode
	 */ 
	@Override
	public int getClassCode() {
		return GiKbGelCacheTableObj.getRuntimeClassCode();
	}	

	/**
	 *	Get the backing store schema's class code, which is hard-coded into the object hierarchy.
	 *
	 *	@return The hardcoded backing store class code for this object, which is only valid in that schema.
	 */
	public static int getBackingClassCode() {
		return( backingClassCode );
	}

	/**
	 *	Get the runtime class code for this table; this value is only stable after the application is fully initialized.
	 *
	 *	@return runtimeClassCode
	 */
	public static int getRuntimeClassCode() {
		return( runtimeClassCode );
	}

	/**
	 *	Set the runtime class code for this table; this is done only during application initialization by the SchemaObj's <tt>initClassCodes()</tt> static method,
	 *	which will only set the class codes once and never again.  Once set, the class codes are immutable within the application.
	 *	Application programmers should never invoke this method, so it has package access only.
	 *
	 *	@param	argNewClassCode	The runtime class code to be used by clients and integrated application logic to identify this table of this schema.
	 */
	static void setRuntimeClassCode(int argNewClassCode ) {
		if (argNewClassCode <= 0) {
			throw new CFArgumentUnderflowException(GiKbGelCacheTableObj.class, "setRuntimeClassCode", 1, "argNewClassCode", argNewClassCode, 1);
		}
		runtimeClassCode = argNewClassCode;
	}

	@Override
	public IGiKbSchemaObj getSchema() {
		return( schema );
	}

	@Override
	public void setSchema( IGiKbSchemaObj value ) {
		schema = (IGiKbSchemaObj)value;
	}

	@Override
	public String getTableName() {
		return( TABLE_NAME );
	}

	@Override
	public String getTableDbName() {
		return( TABLE_DBNAME );
	}

	@Override
	public Class getObjQualifyingClass() {
		return( null );
	}


	@Override
	public void minimizeMemory() {
		allGelCache = null;
		indexByTenantIdx = null;
		indexByAltIdx = null;
		List<IGiKbGelCacheObj> toForget = new LinkedList<IGiKbGelCacheObj>();
		IGiKbGelCacheObj cur = null;
		Iterator<IGiKbGelCacheObj> iter = members.values().iterator();
		while( iter.hasNext() ) {
			cur = iter.next();
			toForget.add( cur );
		}
		iter = toForget.iterator();
		while( iter.hasNext() ) {
			cur = iter.next();
			cur.forget();
		}
	}
	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	GiKbGelCacheObj.
	 */
	@Override
	public IGiKbGelCacheObj newInstance() {
		IGiKbGelCacheObj inst = new GiKbGelCacheObj( schema );
		return( inst );
	}

	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	GiKbGelCacheObj.
	 */
	@Override
	public IGiKbGelCacheEditObj newEditInstance( IGiKbGelCacheObj orig ) {
		IGiKbGelCacheEditObj edit = new GiKbGelCacheEditObj( orig );
		return( edit );
	}

	@Override
	public IGiKbGelCacheObj constructByClassCode( int backingClassCode ) {
		IGiKbGelCacheObj obj = null;
		if( backingClassCode == IGiKbGelCache.CLASS_CODE) {
			obj = ((IGiKbSchemaObj)schema).getGelCacheTableObj().newInstance();
		}
		return( obj );
	}

	@Override
	public IGiKbGelCacheObj realiseGelCache( IGiKbGelCacheObj Obj ) {
		IGiKbGelCacheObj obj = Obj;
		IGiKbGelCachePKey pkey = obj.getPKey();
		IGiKbGelCacheObj keepObj = null;
		if( members.containsKey( pkey ) && ( null != members.get( pkey ) ) ) {
			IGiKbGelCacheObj existingObj = members.get( pkey );
			keepObj = existingObj;

			/*
			 *	We always rebind the data because if we're being called, some index has
			 *	been updated and is refreshing it's data, which may or may not have changed
			 */

			// Detach object from alternate and duplicate indexes, leave PKey alone

			if( indexByTenantIdx != null ) {
				IGiKbGelCacheByTenantIdxKey keyTenantIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelCache().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<IGiKbGelCachePKey, IGiKbGelCacheObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.remove( keepObj.getPKey() );
					if( mapTenantIdx.size() <= 0 ) {
						indexByTenantIdx.remove( keyTenantIdx );
					}
				}
			}

			if( indexByAltIdx != null ) {
				IGiKbGelCacheByAltIdxKey keyAltIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelCache().newByAltIdxKey();
				keyAltIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyAltIdx.setRequiredCacheName( keepObj.getRequiredCacheName() );
				indexByAltIdx.remove( keyAltIdx );
			}

			keepObj.setRec( Obj.getRec() );
			// Attach new object to alternate and duplicate indexes -- PKey stay stable

			if( indexByTenantIdx != null ) {
				IGiKbGelCacheByTenantIdxKey keyTenantIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelCache().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<IGiKbGelCachePKey, IGiKbGelCacheObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByAltIdx != null ) {
				IGiKbGelCacheByAltIdxKey keyAltIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelCache().newByAltIdxKey();
				keyAltIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyAltIdx.setRequiredCacheName( keepObj.getRequiredCacheName() );
				indexByAltIdx.put( keyAltIdx, keepObj );
			}

			if( allGelCache != null ) {
				allGelCache.put( keepObj.getPKey(), keepObj );
			}
		}
		else {
			keepObj = obj;
			keepObj.setIsNew( false );

			// Attach new object to PKey, all, alternate, and duplicate indexes
			members.put( keepObj.getPKey(), keepObj );
			if( allGelCache != null ) {
				allGelCache.put( keepObj.getPKey(), keepObj );
			}

			if( indexByTenantIdx != null ) {
				IGiKbGelCacheByTenantIdxKey keyTenantIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelCache().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<IGiKbGelCachePKey, IGiKbGelCacheObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByAltIdx != null ) {
				IGiKbGelCacheByAltIdxKey keyAltIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelCache().newByAltIdxKey();
				keyAltIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyAltIdx.setRequiredCacheName( keepObj.getRequiredCacheName() );
				indexByAltIdx.put( keyAltIdx, keepObj );
			}

		}
		return( keepObj );
	}

	@Override
	public IGiKbGelCacheObj createGelCache( IGiKbGelCacheObj Obj ) {
		IGiKbGelCacheObj obj = Obj;
		IGiKbGelCache rec = obj.getGelCacheRec();
		schema.getGiKbBackingStore().getTableGelCache().createGelCache(
			null,
			rec );
		obj.copyRecToPKey();
		obj = obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public IGiKbGelCacheObj readGelCache( IGiKbGelCachePKey pkey ) {
		return( readGelCache( pkey, false ) );
	}

	@Override
	public IGiKbGelCacheObj readGelCache( IGiKbGelCachePKey pkey, boolean forceRead ) {
		IGiKbGelCacheObj obj = null;
		if( ( ! forceRead ) && members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		else {
			IGiKbGelCache readRec = schema.getGiKbBackingStore().getTableGelCache().readDerivedByIdIdx( null,
						pkey.getRequiredTenantId(),
						pkey.getRequiredGelCacheId() );
			if( readRec != null ) {
				obj = schema.getGelCacheTableObj().newInstance();
				obj.setPKey( readRec.getPKey() );
				obj.setRec( readRec );
				obj = (IGiKbGelCacheObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IGiKbGelCacheObj readGelCache( long TenantId,
		long GelCacheId ) {
		return( readGelCache( TenantId,
			GelCacheId, false ) );
	}

	@Override
	public IGiKbGelCacheObj readGelCache( long TenantId,
		long GelCacheId, boolean forceRead ) {
		IGiKbGelCacheObj obj = null;
		IGiKbGelCache readRec = schema.getGiKbBackingStore().getTableGelCache().readDerivedByIdIdx( null,
			TenantId,
			GelCacheId );
		if( readRec != null ) {
				obj = schema.getGelCacheTableObj().newInstance();
			obj.setPKey( readRec.getPKey() );
			obj.setRec( readRec );
			obj = (IGiKbGelCacheObj)obj.realise();
		}
		return( obj );
	}

	@Override
	public IGiKbGelCacheObj readCachedGelCache( IGiKbGelCachePKey pkey ) {
		IGiKbGelCacheObj obj = null;
		if( members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		return( obj );
	}

	@Override
	public void reallyDeepDisposeGelCache( IGiKbGelCacheObj obj )
	{
		final String S_ProcName = "GiKbGelCacheTableObj.reallyDeepDisposeGelCache() ";
		String classCode;
		if( obj == null ) {
			return;
		}
		IGiKbGelCachePKey pkey = obj.getPKey();
		IGiKbGelCacheObj existing = readCachedGelCache( pkey );
		if( existing == null ) {
			return;
		}
		members.remove( pkey );
		IGiKbGelCacheByTenantIdxKey keyTenantIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelCache().newByTenantIdxKey();
		keyTenantIdx.setRequiredTenantId( existing.getRequiredTenantId() );

		IGiKbGelCacheByAltIdxKey keyAltIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelCache().newByAltIdxKey();
		keyAltIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		keyAltIdx.setRequiredCacheName( existing.getRequiredCacheName() );



		if( indexByTenantIdx != null ) {
			if( indexByTenantIdx.containsKey( keyTenantIdx ) ) {
				indexByTenantIdx.get( keyTenantIdx ).remove( pkey );
				if( indexByTenantIdx.get( keyTenantIdx ).size() <= 0 ) {
					indexByTenantIdx.remove( keyTenantIdx );
				}
			}
		}

		if( indexByAltIdx != null ) {
			indexByAltIdx.remove( keyAltIdx );
		}


	}
	@Override
	public void deepDisposeGelCache( IGiKbGelCachePKey pkey ) {
		IGiKbGelCacheObj obj = readCachedGelCache( pkey );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public IGiKbGelCacheObj lockGelCache( IGiKbGelCachePKey pkey ) {
		IGiKbGelCacheObj locked = null;
		IGiKbGelCache lockRec = schema.getGiKbBackingStore().getTableGelCache().lockDerived( null, pkey );
		if( lockRec != null ) {
				locked = schema.getGelCacheTableObj().newInstance();
			locked.setRec( lockRec );
			locked.setPKey( lockRec.getPKey() );
			locked = (IGiKbGelCacheObj)locked.realise();
		}
		else {
			throw new CFCollisionDetectedException( getClass(), "lockGelCache", pkey );
		}
		return( locked );
	}

	@Override
	public List<IGiKbGelCacheObj> readAllGelCache() {
		return( readAllGelCache( false ) );
	}

	@Override
	public List<IGiKbGelCacheObj> readAllGelCache( boolean forceRead ) {
		final String S_ProcName = "readAllGelCache";
		if( ( allGelCache == null ) || forceRead ) {
			Map<IGiKbGelCachePKey, IGiKbGelCacheObj> map = new HashMap<IGiKbGelCachePKey,IGiKbGelCacheObj>();
			allGelCache = map;
			IGiKbGelCache[] recList = schema.getGiKbBackingStore().getTableGelCache().readAllDerived( null );
			IGiKbGelCache rec;
			IGiKbGelCacheObj obj;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGelCacheObj realised = (IGiKbGelCacheObj)obj.realise();
			}
		}
		int len = allGelCache.size();
		IGiKbGelCacheObj arr[] = new IGiKbGelCacheObj[len];
		Iterator<IGiKbGelCacheObj> valIter = allGelCache.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<IGiKbGelCacheObj> arrayList = new ArrayList<IGiKbGelCacheObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGelCacheObj> cmp = new Comparator<IGiKbGelCacheObj>() {
			@Override
			public int compare( IGiKbGelCacheObj lhs, IGiKbGelCacheObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbGelCachePKey lhsPKey = lhs.getPKey();
					IGiKbGelCachePKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbGelCacheObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGelCacheObj> readCachedAllGelCache() {
		final String S_ProcName = "readCachedAllGelCache";
		ArrayList<IGiKbGelCacheObj> arrayList = new ArrayList<IGiKbGelCacheObj>();
		if( allGelCache != null ) {
			int len = allGelCache.size();
			IGiKbGelCacheObj arr[] = new IGiKbGelCacheObj[len];
			Iterator<IGiKbGelCacheObj> valIter = allGelCache.values().iterator();
			int idx = 0;
			while( ( idx < len ) && valIter.hasNext() ) {
				arr[idx++] = valIter.next();
			}
			if( idx < len ) {
				throw new CFArgumentUnderflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
			}
			else if( valIter.hasNext() ) {
				throw new CFArgumentOverflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
			}
			for( idx = 0; idx < len; idx ++ ) {
				arrayList.add( arr[idx] );
			}
		}
		Comparator<IGiKbGelCacheObj> cmp = new Comparator<IGiKbGelCacheObj>() {
			public int compare( IGiKbGelCacheObj lhs, IGiKbGelCacheObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbGelCachePKey lhsPKey = lhs.getPKey();
					IGiKbGelCachePKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public IGiKbGelCacheObj readGelCacheByIdIdx( long TenantId,
		long GelCacheId )
	{
		return( readGelCacheByIdIdx( TenantId,
			GelCacheId,
			false ) );
	}

	@Override
	public IGiKbGelCacheObj readGelCacheByIdIdx( long TenantId,
		long GelCacheId, boolean forceRead )
	{
		IGiKbGelCachePKey pkey = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelCache().newPKey();
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredGelCacheId( GelCacheId );
		IGiKbGelCacheObj obj = readGelCache( pkey, forceRead );
		return( obj );
	}

	@Override
	public List<IGiKbGelCacheObj> readGelCacheByTenantIdx( long TenantId )
	{
		return( readGelCacheByTenantIdx( TenantId,
			false ) );
	}

	@Override
	public List<IGiKbGelCacheObj> readGelCacheByTenantIdx( long TenantId,
		boolean forceRead )
	{
		final String S_ProcName = "readGelCacheByTenantIdx";
		IGiKbGelCacheByTenantIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelCache().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		Map<IGiKbGelCachePKey, IGiKbGelCacheObj> dict;
		if( indexByTenantIdx == null ) {
			indexByTenantIdx = new HashMap< IGiKbGelCacheByTenantIdxKey,
				Map< IGiKbGelCachePKey, IGiKbGelCacheObj > >();
		}
		if( ( ! forceRead ) && indexByTenantIdx.containsKey( key ) ) {
			dict = indexByTenantIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGelCachePKey, IGiKbGelCacheObj>();
			IGiKbGelCacheObj obj;
			IGiKbGelCache[] recList = schema.getGiKbBackingStore().getTableGelCache().readDerivedByTenantIdx( null,
				TenantId );
			IGiKbGelCache rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = schema.getGelCacheTableObj().newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGelCacheObj realised = (IGiKbGelCacheObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByTenantIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGelCacheObj arr[] = new IGiKbGelCacheObj[len];
		Iterator<IGiKbGelCacheObj> valIter = dict.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<IGiKbGelCacheObj> arrayList = new ArrayList<IGiKbGelCacheObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGelCacheObj> cmp = new Comparator<IGiKbGelCacheObj>() {
			@Override
			public int compare( IGiKbGelCacheObj lhs, IGiKbGelCacheObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbGelCachePKey lhsPKey = lhs.getPKey();
					IGiKbGelCachePKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbGelCacheObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public IGiKbGelCacheObj readGelCacheByAltIdx( long TenantId,
		String CacheName )
	{
		return( readGelCacheByAltIdx( TenantId,
			CacheName,
			false ) );
	}

	@Override
	public IGiKbGelCacheObj readGelCacheByAltIdx( long TenantId,
		String CacheName, boolean forceRead )
	{
		if( indexByAltIdx == null ) {
			indexByAltIdx = new HashMap< IGiKbGelCacheByAltIdxKey,
				IGiKbGelCacheObj >();
		}
		IGiKbGelCacheByAltIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelCache().newByAltIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredCacheName( CacheName );
		IGiKbGelCacheObj obj = null;
		if( ( ! forceRead ) && indexByAltIdx.containsKey( key ) ) {
			obj = indexByAltIdx.get( key );
		}
		else {
			IGiKbGelCache rec = schema.getGiKbBackingStore().getTableGelCache().readDerivedByAltIdx( null,
				TenantId,
				CacheName );
			if( rec != null ) {
				obj = schema.getGelCacheTableObj().newInstance();
				obj.setRec( rec );
				obj.setPKey( rec.getPKey() );
				obj = (IGiKbGelCacheObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IGiKbGelCacheObj readCachedGelCacheByIdIdx( long TenantId,
		long GelCacheId )
	{
		IGiKbGelCacheObj obj = null;
		IGiKbGelCachePKey pkey = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelCache().newPKey();
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredGelCacheId( GelCacheId );
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredGelCacheId( GelCacheId );
		obj = readCachedGelCache( pkey );
		return( obj );
	}

	@Override
	public List<IGiKbGelCacheObj> readCachedGelCacheByTenantIdx( long TenantId )
	{
		final String S_ProcName = "readCachedGelCacheByTenantIdx";
		IGiKbGelCacheByTenantIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelCache().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		ArrayList<IGiKbGelCacheObj> arrayList = new ArrayList<IGiKbGelCacheObj>();
		if( indexByTenantIdx != null ) {
			Map<IGiKbGelCachePKey, IGiKbGelCacheObj> dict;
			if( indexByTenantIdx.containsKey( key ) ) {
				dict = indexByTenantIdx.get( key );
				int len = dict.size();
				IGiKbGelCacheObj arr[] = new IGiKbGelCacheObj[len];
				Iterator<IGiKbGelCacheObj> valIter = dict.values().iterator();
				int idx = 0;
				while( ( idx < len ) && valIter.hasNext() ) {
					arr[idx++] = valIter.next();
				}
				if( idx < len ) {
					throw new CFArgumentUnderflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
				}
				else if( valIter.hasNext() ) {
					throw new CFArgumentOverflowException( getClass(),
							S_ProcName,
							0,
							"idx",
							idx,
							len );
				}
				for( idx = 0; idx < len; idx ++ ) {
					arrayList.add( arr[idx] );
				}
			}
		}
		else {
			IGiKbGelCacheObj obj;
			Iterator<IGiKbGelCacheObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGelCacheObj> cmp = new Comparator<IGiKbGelCacheObj>() {
			@Override
			public int compare( IGiKbGelCacheObj lhs, IGiKbGelCacheObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbGelCachePKey lhsPKey = lhs.getPKey();
					IGiKbGelCachePKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public IGiKbGelCacheObj readCachedGelCacheByAltIdx( long TenantId,
		String CacheName )
	{
		IGiKbGelCacheObj obj = null;
		IGiKbGelCacheByAltIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelCache().newByAltIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredCacheName( CacheName );
		if( indexByAltIdx != null ) {
			if( indexByAltIdx.containsKey( key ) ) {
				obj = indexByAltIdx.get( key );
			}
			else {
				Iterator<IGiKbGelCacheObj> valIter = members.values().iterator();
				while( ( obj == null ) && valIter.hasNext() ) {
					obj = valIter.next();
					if( obj != null ) {
						if( obj.getRec().compareTo( key ) != 0 ) {
							obj = null;
						}
					}
				}
			}
		}
		else {
			Iterator<IGiKbGelCacheObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) != 0 ) {
						obj = null;
					}
				}
			}
		}
		return( obj );
	}

	@Override
	public void deepDisposeGelCacheByIdIdx( long TenantId,
		long GelCacheId )
	{
		IGiKbGelCacheObj obj = readCachedGelCacheByIdIdx( TenantId,
				GelCacheId );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public void deepDisposeGelCacheByTenantIdx( long TenantId )
	{
		final String S_ProcName = "deepDisposeGelCacheByTenantIdx";
		IGiKbGelCacheObj obj;
		List<IGiKbGelCacheObj> arrayList = readCachedGelCacheByTenantIdx( TenantId );
		if( arrayList != null )  {
			Iterator<IGiKbGelCacheObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGelCacheByAltIdx( long TenantId,
		String CacheName )
	{
		IGiKbGelCacheObj obj = readCachedGelCacheByAltIdx( TenantId,
				CacheName );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public IGiKbGelCacheObj updateGelCache( IGiKbGelCacheObj Obj ) {
		IGiKbGelCacheObj obj = Obj;
		schema.getGiKbBackingStore().getTableGelCache().updateGelCache( null,
			Obj.getGelCacheRec() );
		obj = (IGiKbGelCacheObj)Obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public void deleteGelCache( IGiKbGelCacheObj Obj ) {
		IGiKbGelCacheObj obj = Obj;
		schema.getGiKbBackingStore().getTableGelCache().deleteGelCache( null,
			obj.getGelCacheRec() );
		Obj.forget();
	}

	@Override
	public void deleteGelCacheByIdIdx( long TenantId,
		long GelCacheId )
	{
		IGiKbGelCacheObj obj = readGelCache(TenantId,
				GelCacheId);
		if( obj != null ) {
			IGiKbGelCacheEditObj editObj = (IGiKbGelCacheEditObj)obj.getEdit();
			boolean editStarted;
			if( editObj == null ) {
				editObj = (IGiKbGelCacheEditObj)obj.beginEdit();
				if( editObj != null ) {
					editStarted = true;
				}
				else {
					editStarted = false;
				}
			}
			else {
				editStarted = false;
			}
			if( editObj != null ) {
				editObj.deleteInstance();
				if( editStarted ) {
					editObj.endEdit();
				}
			}
			obj.forget();
		}
		deepDisposeGelCacheByIdIdx( TenantId,
				GelCacheId );
	}

	@Override
	public void deleteGelCacheByTenantIdx( long TenantId )
	{
		IGiKbGelCacheByTenantIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelCache().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		if( indexByTenantIdx == null ) {
			indexByTenantIdx = new HashMap< IGiKbGelCacheByTenantIdxKey,
				Map< IGiKbGelCachePKey, IGiKbGelCacheObj > >();
		}
		if( indexByTenantIdx.containsKey( key ) ) {
			Map<IGiKbGelCachePKey, IGiKbGelCacheObj> dict = indexByTenantIdx.get( key );
			schema.getGiKbBackingStore().getTableGelCache().deleteGelCacheByTenantIdx( null,
				TenantId );
			Iterator<IGiKbGelCacheObj> iter = dict.values().iterator();
			IGiKbGelCacheObj obj;
			List<IGiKbGelCacheObj> toForget = new LinkedList<IGiKbGelCacheObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByTenantIdx.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableGelCache().deleteGelCacheByTenantIdx( null,
				TenantId );
		}
		deepDisposeGelCacheByTenantIdx( TenantId );
	}

	@Override
	public void deleteGelCacheByAltIdx( long TenantId,
		String CacheName )
	{
		if( indexByAltIdx == null ) {
			indexByAltIdx = new HashMap< IGiKbGelCacheByAltIdxKey,
				IGiKbGelCacheObj >();
		}
		IGiKbGelCacheByAltIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelCache().newByAltIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredCacheName( CacheName );
		IGiKbGelCacheObj obj = null;
		if( indexByAltIdx.containsKey( key ) ) {
			obj = indexByAltIdx.get( key );
			schema.getGiKbBackingStore().getTableGelCache().deleteGelCacheByAltIdx( null,
				TenantId,
				CacheName );
			obj.forget();
		}
		else {
			schema.getGiKbBackingStore().getTableGelCache().deleteGelCacheByAltIdx( null,
				TenantId,
				CacheName );
		}
		deepDisposeGelCacheByAltIdx( TenantId,
				CacheName );
	}
}