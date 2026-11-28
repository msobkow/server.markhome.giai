// Description: Java 25 Table Object implementation for GelExpansion.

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

public class GiKbGelExpansionTableObj
	implements IGiKbGelExpansionTableObj
{
	protected IGiKbSchemaObj schema;
	protected static int runtimeClassCode = IGiKbGelExpansion.CLASS_CODE;
	protected static final int backingClassCode = IGiKbGelExpansion.CLASS_CODE;
	private Map<IGiKbGelInstructionPKey, IGiKbGelExpansionObj> members;
	private Map<IGiKbGelInstructionPKey, IGiKbGelExpansionObj> allGelExpansion;
	private Map< IGiKbGelInstructionByTenantIdxKey,
		Map<IGiKbGelInstructionPKey, IGiKbGelExpansionObj > > indexByTenantIdx;
	private Map< IGiKbGelInstructionByGelCacheIdxKey,
		Map<IGiKbGelInstructionPKey, IGiKbGelExpansionObj > > indexByGelCacheIdx;
	private Map< IGiKbGelInstructionByChainIdxKey,
		Map<IGiKbGelInstructionPKey, IGiKbGelExpansionObj > > indexByChainIdx;
	public static String TABLE_NAME = "GelExpansion";
	public static String TABLE_DBNAME = "gelexpansion";

	public GiKbGelExpansionTableObj() {
		schema = null;
		members = new HashMap<IGiKbGelInstructionPKey, IGiKbGelExpansionObj>();
		allGelExpansion = null;
		indexByTenantIdx = null;
		indexByGelCacheIdx = null;
		indexByChainIdx = null;
	}

	public GiKbGelExpansionTableObj( IGiKbSchemaObj argSchema ) {
		schema = (IGiKbSchemaObj)argSchema;
		members = new HashMap<IGiKbGelInstructionPKey, IGiKbGelExpansionObj>();
		allGelExpansion = null;
		indexByTenantIdx = null;
		indexByGelCacheIdx = null;
		indexByChainIdx = null;
	}
	
	/**
	 *	Get class code always returns the runtime class code for the objects, which is not stable until the application is done initializing and registering its objects.
	 *
	 *	@return runtime classcode
	 */ 
	@Override
	public int getClassCode() {
		return GiKbGelExpansionTableObj.getRuntimeClassCode();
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
			throw new CFArgumentUnderflowException(GiKbGelExpansionTableObj.class, "setRuntimeClassCode", 1, "argNewClassCode", argNewClassCode, 1);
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
		allGelExpansion = null;
		indexByTenantIdx = null;
		indexByGelCacheIdx = null;
		indexByChainIdx = null;
		List<IGiKbGelExpansionObj> toForget = new LinkedList<IGiKbGelExpansionObj>();
		IGiKbGelExpansionObj cur = null;
		Iterator<IGiKbGelExpansionObj> iter = members.values().iterator();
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
	 *	GiKbGelExpansionObj.
	 */
	@Override
	public IGiKbGelExpansionObj newInstance() {
		IGiKbGelExpansionObj inst = new GiKbGelExpansionObj( schema );
		return( inst );
	}

	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	GiKbGelExpansionObj.
	 */
	@Override
	public IGiKbGelExpansionEditObj newEditInstance( IGiKbGelExpansionObj orig ) {
		IGiKbGelExpansionEditObj edit = new GiKbGelExpansionEditObj( orig );
		return( edit );
	}

	@Override
	public IGiKbGelExpansionObj realiseGelExpansion( IGiKbGelExpansionObj Obj ) {
		IGiKbGelExpansionObj obj = Obj;
		IGiKbGelInstructionPKey pkey = obj.getPKey();
		IGiKbGelExpansionObj keepObj = null;
		if( members.containsKey( pkey ) && ( null != members.get( pkey ) ) ) {
			IGiKbGelExpansionObj existingObj = members.get( pkey );
			keepObj = existingObj;

			/*
			 *	We always rebind the data because if we're being called, some index has
			 *	been updated and is refreshing it's data, which may or may not have changed
			 */

			// Detach object from alternate and duplicate indexes, leave PKey alone

			if( indexByTenantIdx != null ) {
				IGiKbGelInstructionByTenantIdxKey keyTenantIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelExpansionObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					indexByTenantIdx.remove( keyTenantIdx );
				}
			}

			if( indexByGelCacheIdx != null ) {
				IGiKbGelInstructionByGelCacheIdxKey keyGelCacheIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByGelCacheIdxKey();
				keyGelCacheIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyGelCacheIdx.setRequiredGelCacheId( keepObj.getRequiredGelCacheId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelExpansionObj > mapGelCacheIdx = indexByGelCacheIdx.get( keyGelCacheIdx );
				if( mapGelCacheIdx != null ) {
					indexByGelCacheIdx.remove( keyGelCacheIdx );
				}
			}

			if( indexByChainIdx != null ) {
				IGiKbGelInstructionByChainIdxKey keyChainIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByChainIdxKey();
				keyChainIdx.setOptionalChainInstTenantId( keepObj.getOptionalChainInstTenantId() );
				keyChainIdx.setOptionalChainInstGelCacheId( keepObj.getOptionalChainInstGelCacheId() );
				keyChainIdx.setOptionalChainInstGelInstId( keepObj.getOptionalChainInstGelInstId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelExpansionObj > mapChainIdx = indexByChainIdx.get( keyChainIdx );
				if( mapChainIdx != null ) {
					indexByChainIdx.remove( keyChainIdx );
				}
			}
			// Keep passing the new object because it's the one with the record
			// that the base table needs to copy to the existing object from
			// the cache.
			keepObj = (IGiKbGelExpansionObj)schema.getGelInstructionTableObj().realiseGelInstruction( Obj );

			// Attach new object to alternate and duplicate indexes -- PKey stay stable

			if( indexByTenantIdx != null ) {
				IGiKbGelInstructionByTenantIdxKey keyTenantIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelExpansionObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByGelCacheIdx != null ) {
				IGiKbGelInstructionByGelCacheIdxKey keyGelCacheIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByGelCacheIdxKey();
				keyGelCacheIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyGelCacheIdx.setRequiredGelCacheId( keepObj.getRequiredGelCacheId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelExpansionObj > mapGelCacheIdx = indexByGelCacheIdx.get( keyGelCacheIdx );
				if( mapGelCacheIdx != null ) {
					mapGelCacheIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByChainIdx != null ) {
				IGiKbGelInstructionByChainIdxKey keyChainIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByChainIdxKey();
				keyChainIdx.setOptionalChainInstTenantId( keepObj.getOptionalChainInstTenantId() );
				keyChainIdx.setOptionalChainInstGelCacheId( keepObj.getOptionalChainInstGelCacheId() );
				keyChainIdx.setOptionalChainInstGelInstId( keepObj.getOptionalChainInstGelInstId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelExpansionObj > mapChainIdx = indexByChainIdx.get( keyChainIdx );
				if( mapChainIdx != null ) {
					mapChainIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( allGelExpansion != null ) {
				allGelExpansion.put( keepObj.getPKey(), keepObj );
			}
		}
		else {
			keepObj = obj;
			keepObj = (IGiKbGelExpansionObj)schema.getGelInstructionTableObj().realiseGelInstruction( keepObj );

			// Attach new object to PKey, all, alternate, and duplicate indexes
			members.put( keepObj.getPKey(), keepObj );
			if( allGelExpansion != null ) {
				allGelExpansion.put( keepObj.getPKey(), keepObj );
			}

			if( indexByTenantIdx != null ) {
				IGiKbGelInstructionByTenantIdxKey keyTenantIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelExpansionObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByGelCacheIdx != null ) {
				IGiKbGelInstructionByGelCacheIdxKey keyGelCacheIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByGelCacheIdxKey();
				keyGelCacheIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyGelCacheIdx.setRequiredGelCacheId( keepObj.getRequiredGelCacheId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelExpansionObj > mapGelCacheIdx = indexByGelCacheIdx.get( keyGelCacheIdx );
				if( mapGelCacheIdx != null ) {
					mapGelCacheIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByChainIdx != null ) {
				IGiKbGelInstructionByChainIdxKey keyChainIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByChainIdxKey();
				keyChainIdx.setOptionalChainInstTenantId( keepObj.getOptionalChainInstTenantId() );
				keyChainIdx.setOptionalChainInstGelCacheId( keepObj.getOptionalChainInstGelCacheId() );
				keyChainIdx.setOptionalChainInstGelInstId( keepObj.getOptionalChainInstGelInstId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelExpansionObj > mapChainIdx = indexByChainIdx.get( keyChainIdx );
				if( mapChainIdx != null ) {
					mapChainIdx.put( keepObj.getPKey(), keepObj );
				}
			}

		}
		return( keepObj );
	}

	@Override
	public IGiKbGelExpansionObj createGelExpansion( IGiKbGelExpansionObj Obj ) {
		IGiKbGelExpansionObj obj = Obj;
		IGiKbGelExpansion rec = obj.getGelExpansionRec();
		schema.getGiKbBackingStore().getTableGelExpansion().createGelExpansion(
			null,
			rec );
		obj.copyRecToPKey();
		if( obj.getClassCode() == runtimeClassCode ) {
			obj = (IGiKbGelExpansionObj)(obj.realise());
		}
		obj.endEdit();
		return( obj );
	}

	@Override
	public IGiKbGelExpansionObj readGelExpansion( IGiKbGelInstructionPKey pkey ) {
		return( readGelExpansion( pkey, false ) );
	}

	@Override
	public IGiKbGelExpansionObj readGelExpansion( IGiKbGelInstructionPKey pkey, boolean forceRead ) {
		IGiKbGelExpansionObj obj = null;
		if( ( ! forceRead ) && members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		else {
			IGiKbGelExpansion readRec = schema.getGiKbBackingStore().getTableGelExpansion().readDerivedByPIdx( null,
						pkey.getRequiredTenantId(),
						pkey.getRequiredGelCacheId(),
						pkey.getRequiredGelInstId() );
			if( readRec != null ) {
				obj = (IGiKbGelExpansionObj)schema.getGelInstructionTableObj().constructByClassCode( readRec.getClassCode() );
				obj.setPKey( readRec.getPKey() );
				obj.setRec( readRec );
				obj = (IGiKbGelExpansionObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IGiKbGelExpansionObj readGelExpansion( long TenantId,
		long GelCacheId,
		long GelInstId ) {
		return( readGelExpansion( TenantId,
			GelCacheId,
			GelInstId, false ) );
	}

	@Override
	public IGiKbGelExpansionObj readGelExpansion( long TenantId,
		long GelCacheId,
		long GelInstId, boolean forceRead ) {
		IGiKbGelExpansionObj obj = null;
		IGiKbGelExpansion readRec = schema.getGiKbBackingStore().getTableGelExpansion().readDerivedByPIdx( null,
			TenantId,
			GelCacheId,
			GelInstId );
		if( readRec != null ) {
				obj = (IGiKbGelExpansionObj)schema.getGelInstructionTableObj().constructByClassCode( readRec.getClassCode() );
			obj.setPKey( readRec.getPKey() );
			obj.setRec( readRec );
			obj = (IGiKbGelExpansionObj)obj.realise();
		}
		return( obj );
	}

	@Override
	public IGiKbGelExpansionObj readCachedGelExpansion( IGiKbGelInstructionPKey pkey ) {
		IGiKbGelExpansionObj obj = null;
		if( members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		return( obj );
	}

	@Override
	public void reallyDeepDisposeGelExpansion( IGiKbGelExpansionObj obj )
	{
		final String S_ProcName = "GiKbGelExpansionTableObj.reallyDeepDisposeGelExpansion() ";
		String classCode;
		if( obj == null ) {
			return;
		}
		IGiKbGelInstructionPKey pkey = obj.getPKey();
		IGiKbGelExpansionObj existing = readCachedGelExpansion( pkey );
		if( existing == null ) {
			return;
		}
		members.remove( pkey );



		schema.getGelInstructionTableObj().reallyDeepDisposeGelInstruction( obj );
	}
	@Override
	public void deepDisposeGelExpansion( IGiKbGelInstructionPKey pkey ) {
		IGiKbGelExpansionObj obj = readCachedGelExpansion( pkey );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public IGiKbGelExpansionObj lockGelExpansion( IGiKbGelInstructionPKey pkey ) {
		IGiKbGelExpansionObj locked = null;
		IGiKbGelExpansion lockRec = schema.getGiKbBackingStore().getTableGelExpansion().lockDerived( null, pkey );
		if( lockRec != null ) {
				locked = (IGiKbGelExpansionObj)schema.getGelInstructionTableObj().constructByClassCode( lockRec.getClassCode() );
			locked.setRec( lockRec );
			locked.setPKey( lockRec.getPKey() );
			locked = (IGiKbGelExpansionObj)locked.realise();
		}
		else {
			throw new CFCollisionDetectedException( getClass(), "lockGelExpansion", pkey );
		}
		return( locked );
	}

	@Override
	public List<IGiKbGelExpansionObj> readAllGelExpansion() {
		return( readAllGelExpansion( false ) );
	}

	@Override
	public List<IGiKbGelExpansionObj> readAllGelExpansion( boolean forceRead ) {
		final String S_ProcName = "readAllGelExpansion";
		if( ( allGelExpansion == null ) || forceRead ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelExpansionObj> map = new HashMap<IGiKbGelInstructionPKey,IGiKbGelExpansionObj>();
			allGelExpansion = map;
			IGiKbGelExpansion[] recList = schema.getGiKbBackingStore().getTableGelExpansion().readAllDerived( null );
			IGiKbGelExpansion rec;
			IGiKbGelExpansionObj obj;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGelExpansionObj)schema.getGelInstructionTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGelExpansionObj realised = (IGiKbGelExpansionObj)obj.realise();
			}
		}
		int len = allGelExpansion.size();
		IGiKbGelExpansionObj arr[] = new IGiKbGelExpansionObj[len];
		Iterator<IGiKbGelExpansionObj> valIter = allGelExpansion.values().iterator();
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
		ArrayList<IGiKbGelExpansionObj> arrayList = new ArrayList<IGiKbGelExpansionObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGelExpansionObj> cmp = new Comparator<IGiKbGelExpansionObj>() {
			@Override
			public int compare( IGiKbGelExpansionObj lhs, IGiKbGelExpansionObj rhs ) {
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
					IGiKbGelInstructionPKey lhsPKey = lhs.getPKey();
					IGiKbGelInstructionPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbGelExpansionObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGelExpansionObj> readCachedAllGelExpansion() {
		final String S_ProcName = "readCachedAllGelExpansion";
		ArrayList<IGiKbGelExpansionObj> arrayList = new ArrayList<IGiKbGelExpansionObj>();
		if( allGelExpansion != null ) {
			int len = allGelExpansion.size();
			IGiKbGelExpansionObj arr[] = new IGiKbGelExpansionObj[len];
			Iterator<IGiKbGelExpansionObj> valIter = allGelExpansion.values().iterator();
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
		Comparator<IGiKbGelExpansionObj> cmp = new Comparator<IGiKbGelExpansionObj>() {
			public int compare( IGiKbGelExpansionObj lhs, IGiKbGelExpansionObj rhs ) {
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
					IGiKbGelInstructionPKey lhsPKey = lhs.getPKey();
					IGiKbGelInstructionPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public IGiKbGelExpansionObj readGelExpansionByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		return( readGelExpansionByPIdx( TenantId,
			GelCacheId,
			GelInstId,
			false ) );
	}

	@Override
	public IGiKbGelExpansionObj readGelExpansionByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId, boolean forceRead )
	{
		IGiKbGelInstructionPKey pkey = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newPKey();
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredGelCacheId( GelCacheId );
		pkey.setRequiredGelInstId( GelInstId );
		IGiKbGelExpansionObj obj = readGelExpansion( pkey, forceRead );
		return( obj );
	}

	@Override
	public List<IGiKbGelExpansionObj> readGelExpansionByTenantIdx( long TenantId )
	{
		return( readGelExpansionByTenantIdx( TenantId,
			false ) );
	}

	@Override
	public List<IGiKbGelExpansionObj> readGelExpansionByTenantIdx( long TenantId,
		boolean forceRead )
	{
		final String S_ProcName = "readGelExpansionByTenantIdx";
		IGiKbGelInstructionByTenantIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		Map<IGiKbGelInstructionPKey, IGiKbGelExpansionObj> dict;
		if( indexByTenantIdx == null ) {
			indexByTenantIdx = new HashMap< IGiKbGelInstructionByTenantIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelExpansionObj > >();
		}
		if( ( ! forceRead ) && indexByTenantIdx.containsKey( key ) ) {
			dict = indexByTenantIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGelInstructionPKey, IGiKbGelExpansionObj>();
			IGiKbGelInstructionObj obj;
			IGiKbGelInstruction[] recList = schema.getGiKbBackingStore().getTableGelInstruction().readDerivedByTenantIdx( null,
				TenantId );
			IGiKbGelInstruction rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGelExpansionObj)schema.getGelInstructionTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGelExpansionObj realised = (IGiKbGelExpansionObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByTenantIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGelExpansionObj arr[] = new IGiKbGelExpansionObj[len];
		Iterator<IGiKbGelExpansionObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGelExpansionObj> arrayList = new ArrayList<IGiKbGelExpansionObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGelExpansionObj> cmp = new Comparator<IGiKbGelExpansionObj>() {
			@Override
			public int compare( IGiKbGelExpansionObj lhs, IGiKbGelExpansionObj rhs ) {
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
					IGiKbGelInstructionPKey lhsPKey = lhs.getPKey();
					IGiKbGelInstructionPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbGelExpansionObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGelExpansionObj> readGelExpansionByGelCacheIdx( long TenantId,
		long GelCacheId )
	{
		return( readGelExpansionByGelCacheIdx( TenantId,
			GelCacheId,
			false ) );
	}

	@Override
	public List<IGiKbGelExpansionObj> readGelExpansionByGelCacheIdx( long TenantId,
		long GelCacheId,
		boolean forceRead )
	{
		final String S_ProcName = "readGelExpansionByGelCacheIdx";
		IGiKbGelInstructionByGelCacheIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByGelCacheIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		Map<IGiKbGelInstructionPKey, IGiKbGelExpansionObj> dict;
		if( indexByGelCacheIdx == null ) {
			indexByGelCacheIdx = new HashMap< IGiKbGelInstructionByGelCacheIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelExpansionObj > >();
		}
		if( ( ! forceRead ) && indexByGelCacheIdx.containsKey( key ) ) {
			dict = indexByGelCacheIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGelInstructionPKey, IGiKbGelExpansionObj>();
			IGiKbGelInstructionObj obj;
			IGiKbGelInstruction[] recList = schema.getGiKbBackingStore().getTableGelInstruction().readDerivedByGelCacheIdx( null,
				TenantId,
				GelCacheId );
			IGiKbGelInstruction rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGelExpansionObj)schema.getGelInstructionTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGelExpansionObj realised = (IGiKbGelExpansionObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByGelCacheIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGelExpansionObj arr[] = new IGiKbGelExpansionObj[len];
		Iterator<IGiKbGelExpansionObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGelExpansionObj> arrayList = new ArrayList<IGiKbGelExpansionObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGelExpansionObj> cmp = new Comparator<IGiKbGelExpansionObj>() {
			@Override
			public int compare( IGiKbGelExpansionObj lhs, IGiKbGelExpansionObj rhs ) {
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
					IGiKbGelInstructionPKey lhsPKey = lhs.getPKey();
					IGiKbGelInstructionPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbGelExpansionObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGelExpansionObj> readGelExpansionByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId )
	{
		return( readGelExpansionByChainIdx( ChainInstTenantId,
			ChainInstGelCacheId,
			ChainInstGelInstId,
			false ) );
	}

	@Override
	public List<IGiKbGelExpansionObj> readGelExpansionByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId,
		boolean forceRead )
	{
		final String S_ProcName = "readGelExpansionByChainIdx";
		IGiKbGelInstructionByChainIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByChainIdxKey();
		key.setOptionalChainInstTenantId( ChainInstTenantId );
		key.setOptionalChainInstGelCacheId( ChainInstGelCacheId );
		key.setOptionalChainInstGelInstId( ChainInstGelInstId );
		Map<IGiKbGelInstructionPKey, IGiKbGelExpansionObj> dict;
		if( indexByChainIdx == null ) {
			indexByChainIdx = new HashMap< IGiKbGelInstructionByChainIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelExpansionObj > >();
		}
		if( ( ! forceRead ) && indexByChainIdx.containsKey( key ) ) {
			dict = indexByChainIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGelInstructionPKey, IGiKbGelExpansionObj>();
			IGiKbGelInstructionObj obj;
			IGiKbGelInstruction[] recList = schema.getGiKbBackingStore().getTableGelInstruction().readDerivedByChainIdx( null,
				ChainInstTenantId,
				ChainInstGelCacheId,
				ChainInstGelInstId );
			IGiKbGelInstruction rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGelExpansionObj)schema.getGelInstructionTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGelExpansionObj realised = (IGiKbGelExpansionObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByChainIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGelExpansionObj arr[] = new IGiKbGelExpansionObj[len];
		Iterator<IGiKbGelExpansionObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGelExpansionObj> arrayList = new ArrayList<IGiKbGelExpansionObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGelExpansionObj> cmp = new Comparator<IGiKbGelExpansionObj>() {
			@Override
			public int compare( IGiKbGelExpansionObj lhs, IGiKbGelExpansionObj rhs ) {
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
					IGiKbGelInstructionPKey lhsPKey = lhs.getPKey();
					IGiKbGelInstructionPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbGelExpansionObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public IGiKbGelExpansionObj readCachedGelExpansionByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		IGiKbGelExpansionObj obj = null;
		IGiKbGelInstructionPKey pkey = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newPKey();
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredGelCacheId( GelCacheId );
		pkey.setRequiredGelInstId( GelInstId );
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredGelCacheId( GelCacheId );
		pkey.setRequiredGelInstId( GelInstId );
		obj = readCachedGelExpansion( pkey );
		return( obj );
	}

	@Override
	public List<IGiKbGelExpansionObj> readCachedGelExpansionByTenantIdx( long TenantId )
	{
		final String S_ProcName = "readCachedGelExpansionByTenantIdx";
		IGiKbGelInstructionByTenantIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		ArrayList<IGiKbGelExpansionObj> arrayList = new ArrayList<IGiKbGelExpansionObj>();
		if( indexByTenantIdx != null ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelExpansionObj> dict;
			if( indexByTenantIdx.containsKey( key ) ) {
				dict = indexByTenantIdx.get( key );
				int len = dict.size();
				IGiKbGelExpansionObj arr[] = new IGiKbGelExpansionObj[len];
				Iterator<IGiKbGelExpansionObj> valIter = dict.values().iterator();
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
			IGiKbGelExpansionObj obj;
			Iterator<IGiKbGelExpansionObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGelExpansionObj> cmp = new Comparator<IGiKbGelExpansionObj>() {
			@Override
			public int compare( IGiKbGelExpansionObj lhs, IGiKbGelExpansionObj rhs ) {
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
					IGiKbGelInstructionPKey lhsPKey = lhs.getPKey();
					IGiKbGelInstructionPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public List<IGiKbGelExpansionObj> readCachedGelExpansionByGelCacheIdx( long TenantId,
		long GelCacheId )
	{
		final String S_ProcName = "readCachedGelExpansionByGelCacheIdx";
		IGiKbGelInstructionByGelCacheIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByGelCacheIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		ArrayList<IGiKbGelExpansionObj> arrayList = new ArrayList<IGiKbGelExpansionObj>();
		if( indexByGelCacheIdx != null ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelExpansionObj> dict;
			if( indexByGelCacheIdx.containsKey( key ) ) {
				dict = indexByGelCacheIdx.get( key );
				int len = dict.size();
				IGiKbGelExpansionObj arr[] = new IGiKbGelExpansionObj[len];
				Iterator<IGiKbGelExpansionObj> valIter = dict.values().iterator();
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
			IGiKbGelExpansionObj obj;
			Iterator<IGiKbGelExpansionObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGelExpansionObj> cmp = new Comparator<IGiKbGelExpansionObj>() {
			@Override
			public int compare( IGiKbGelExpansionObj lhs, IGiKbGelExpansionObj rhs ) {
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
					IGiKbGelInstructionPKey lhsPKey = lhs.getPKey();
					IGiKbGelInstructionPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public List<IGiKbGelExpansionObj> readCachedGelExpansionByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId )
	{
		final String S_ProcName = "readCachedGelExpansionByChainIdx";
		IGiKbGelInstructionByChainIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByChainIdxKey();
		key.setOptionalChainInstTenantId( ChainInstTenantId );
		key.setOptionalChainInstGelCacheId( ChainInstGelCacheId );
		key.setOptionalChainInstGelInstId( ChainInstGelInstId );
		ArrayList<IGiKbGelExpansionObj> arrayList = new ArrayList<IGiKbGelExpansionObj>();
		if( indexByChainIdx != null ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelExpansionObj> dict;
			if( indexByChainIdx.containsKey( key ) ) {
				dict = indexByChainIdx.get( key );
				int len = dict.size();
				IGiKbGelExpansionObj arr[] = new IGiKbGelExpansionObj[len];
				Iterator<IGiKbGelExpansionObj> valIter = dict.values().iterator();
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
			IGiKbGelExpansionObj obj;
			Iterator<IGiKbGelExpansionObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGelExpansionObj> cmp = new Comparator<IGiKbGelExpansionObj>() {
			@Override
			public int compare( IGiKbGelExpansionObj lhs, IGiKbGelExpansionObj rhs ) {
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
					IGiKbGelInstructionPKey lhsPKey = lhs.getPKey();
					IGiKbGelInstructionPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public void deepDisposeGelExpansionByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		IGiKbGelExpansionObj obj = readCachedGelExpansionByPIdx( TenantId,
				GelCacheId,
				GelInstId );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public void deepDisposeGelExpansionByTenantIdx( long TenantId )
	{
		final String S_ProcName = "deepDisposeGelExpansionByTenantIdx";
		IGiKbGelExpansionObj obj;
		List<IGiKbGelExpansionObj> arrayList = readCachedGelExpansionByTenantIdx( TenantId );
		if( arrayList != null )  {
			Iterator<IGiKbGelExpansionObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGelExpansionByGelCacheIdx( long TenantId,
		long GelCacheId )
	{
		final String S_ProcName = "deepDisposeGelExpansionByGelCacheIdx";
		IGiKbGelExpansionObj obj;
		List<IGiKbGelExpansionObj> arrayList = readCachedGelExpansionByGelCacheIdx( TenantId,
				GelCacheId );
		if( arrayList != null )  {
			Iterator<IGiKbGelExpansionObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGelExpansionByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId )
	{
		final String S_ProcName = "deepDisposeGelExpansionByChainIdx";
		IGiKbGelExpansionObj obj;
		List<IGiKbGelExpansionObj> arrayList = readCachedGelExpansionByChainIdx( ChainInstTenantId,
				ChainInstGelCacheId,
				ChainInstGelInstId );
		if( arrayList != null )  {
			Iterator<IGiKbGelExpansionObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public IGiKbGelExpansionObj updateGelExpansion( IGiKbGelExpansionObj Obj ) {
		IGiKbGelExpansionObj obj = Obj;
		schema.getGiKbBackingStore().getTableGelExpansion().updateGelExpansion( null,
			Obj.getGelExpansionRec() );
		if( Obj.getClassCode() == ((IGiKbSchemaObj)getSchema()).getGelExpansionTableObj().getClassCode() ) {
			obj = (IGiKbGelExpansionObj)Obj.realise();
		}
		obj.endEdit();
		return( obj );
	}

	@Override
	public void deleteGelExpansion( IGiKbGelExpansionObj Obj ) {
		IGiKbGelExpansionObj obj = Obj;
		schema.getGiKbBackingStore().getTableGelExpansion().deleteGelExpansion( null,
			obj.getGelExpansionRec() );
		Obj.forget();
	}

	@Override
	public void deleteGelExpansionByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		IGiKbGelExpansionObj obj = readGelExpansion(TenantId,
				GelCacheId,
				GelInstId);
		if( obj != null ) {
			IGiKbGelExpansionEditObj editObj = (IGiKbGelExpansionEditObj)obj.getEdit();
			boolean editStarted;
			if( editObj == null ) {
				editObj = (IGiKbGelExpansionEditObj)obj.beginEdit();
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
		deepDisposeGelExpansionByPIdx( TenantId,
				GelCacheId,
				GelInstId );
	}

	@Override
	public void deleteGelExpansionByTenantIdx( long TenantId )
	{
		IGiKbGelInstructionByTenantIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		if( indexByTenantIdx == null ) {
			indexByTenantIdx = new HashMap< IGiKbGelInstructionByTenantIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelExpansionObj > >();
		}
		if( indexByTenantIdx.containsKey( key ) ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelExpansionObj> dict = indexByTenantIdx.get( key );
			schema.getGiKbBackingStore().getTableGelExpansion().deleteGelExpansionByTenantIdx( null,
				TenantId );
			Iterator<IGiKbGelExpansionObj> iter = dict.values().iterator();
			IGiKbGelExpansionObj obj;
			List<IGiKbGelExpansionObj> toForget = new LinkedList<IGiKbGelExpansionObj>();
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
			schema.getGiKbBackingStore().getTableGelExpansion().deleteGelExpansionByTenantIdx( null,
				TenantId );
		}
		deepDisposeGelExpansionByTenantIdx( TenantId );
	}

	@Override
	public void deleteGelExpansionByGelCacheIdx( long TenantId,
		long GelCacheId )
	{
		IGiKbGelInstructionByGelCacheIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByGelCacheIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		if( indexByGelCacheIdx == null ) {
			indexByGelCacheIdx = new HashMap< IGiKbGelInstructionByGelCacheIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelExpansionObj > >();
		}
		if( indexByGelCacheIdx.containsKey( key ) ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelExpansionObj> dict = indexByGelCacheIdx.get( key );
			schema.getGiKbBackingStore().getTableGelExpansion().deleteGelExpansionByGelCacheIdx( null,
				TenantId,
				GelCacheId );
			Iterator<IGiKbGelExpansionObj> iter = dict.values().iterator();
			IGiKbGelExpansionObj obj;
			List<IGiKbGelExpansionObj> toForget = new LinkedList<IGiKbGelExpansionObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByGelCacheIdx.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableGelExpansion().deleteGelExpansionByGelCacheIdx( null,
				TenantId,
				GelCacheId );
		}
		deepDisposeGelExpansionByGelCacheIdx( TenantId,
				GelCacheId );
	}

	@Override
	public void deleteGelExpansionByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId )
	{
		IGiKbGelInstructionByChainIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByChainIdxKey();
		key.setOptionalChainInstTenantId( ChainInstTenantId );
		key.setOptionalChainInstGelCacheId( ChainInstGelCacheId );
		key.setOptionalChainInstGelInstId( ChainInstGelInstId );
		if( indexByChainIdx == null ) {
			indexByChainIdx = new HashMap< IGiKbGelInstructionByChainIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelExpansionObj > >();
		}
		if( indexByChainIdx.containsKey( key ) ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelExpansionObj> dict = indexByChainIdx.get( key );
			schema.getGiKbBackingStore().getTableGelExpansion().deleteGelExpansionByChainIdx( null,
				ChainInstTenantId,
				ChainInstGelCacheId,
				ChainInstGelInstId );
			Iterator<IGiKbGelExpansionObj> iter = dict.values().iterator();
			IGiKbGelExpansionObj obj;
			List<IGiKbGelExpansionObj> toForget = new LinkedList<IGiKbGelExpansionObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByChainIdx.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableGelExpansion().deleteGelExpansionByChainIdx( null,
				ChainInstTenantId,
				ChainInstGelCacheId,
				ChainInstGelInstId );
		}
		deepDisposeGelExpansionByChainIdx( ChainInstTenantId,
				ChainInstGelCacheId,
				ChainInstGelInstId );
	}
}