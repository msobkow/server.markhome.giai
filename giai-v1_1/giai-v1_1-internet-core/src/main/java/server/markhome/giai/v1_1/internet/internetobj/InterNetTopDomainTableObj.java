// Description: Java 25 Table Object implementation for TopDomain.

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

package server.markhome.giai.v1_1.internet.internetobj;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;

import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.internet.internetpub.*;
import server.markhome.giai.v1_1.internet.internetpub.*;
import server.markhome.giai.v1_1.internet.internetprot.*;
import server.markhome.giai.v1_1.internet.internet.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.internet.internetprotobj.*;

public class InterNetTopDomainTableObj
	implements IInterNetTopDomainTableObj
{
	protected IBusModelSchemaObj schema;
	protected static int runtimeClassCode = IInterNetTopDomain.CLASS_CODE;
	protected static final int backingClassCode = IInterNetTopDomain.CLASS_CODE;
	private Map<$implCommaIJavaOptAtomType$, IInterNetTopDomainObj> members;
	private Map<$implCommaIJavaOptAtomType$, IInterNetTopDomainObj> allTopDomain;
	private Map< IInterNetTopDomainByTenantIdxKey,
		Map<$implCommaIJavaOptAtomType$, IInterNetTopDomainObj > > indexByTenantIdx;
	private Map< IInterNetTopDomainByTldIdxKey,
		Map<$implCommaIJavaOptAtomType$, IInterNetTopDomainObj > > indexByTldIdx;
	private Map< IInterNetTopDomainByNameIdxKey,
		IInterNetTopDomainObj > indexByNameIdx;
	public static String TABLE_NAME = "TopDomain";
	public static String TABLE_DBNAME = "tdomdef";

	public InterNetTopDomainTableObj() {
		schema = null;
		members = new HashMap<$implCommaIJavaOptAtomType$, IInterNetTopDomainObj>();
		allTopDomain = null;
		indexByTenantIdx = null;
		indexByTldIdx = null;
		indexByNameIdx = null;
	}

	public InterNetTopDomainTableObj( IInterNetSchemaObj argSchema ) {
		schema = (IBusModelSchemaObj)argSchema;
		members = new HashMap<$implCommaIJavaOptAtomType$, IInterNetTopDomainObj>();
		allTopDomain = null;
		indexByTenantIdx = null;
		indexByTldIdx = null;
		indexByNameIdx = null;
	}
	
	/**
	 *	Get class code always returns the runtime class code for the objects, which is not stable until the application is done initializing and registering its objects.
	 *
	 *	@return runtime classcode
	 */ 
	@Override
	public int getClassCode() {
		return InterNetTopDomainTableObj.getRuntimeClassCode();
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
			throw new CFArgumentUnderflowException(InterNetTopDomainTableObj.class, "setRuntimeClassCode", 1, "argNewClassCode", argNewClassCode, 1);
		}
		runtimeClassCode = argNewClassCode;
	}

	@Override
	public IInterNetSchemaObj getSchema() {
		return( schema );
	}

	@Override
	public void setSchema( IInterNetSchemaObj value ) {
		schema = (IBusModelSchemaObj)value;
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
		return( IInterNetTenantObj.class );
	}


	@Override
	public void minimizeMemory() {
		allTopDomain = null;
		indexByTenantIdx = null;
		indexByTldIdx = null;
		indexByNameIdx = null;
		List<IInterNetTopDomainObj> toForget = new LinkedList<IInterNetTopDomainObj>();
		IInterNetTopDomainObj cur = null;
		Iterator<IInterNetTopDomainObj> iter = members.values().iterator();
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
	 *	InterNetTopDomainObj.
	 */
	@Override
	public IInterNetTopDomainObj newInstance() {
		IInterNetTopDomainObj inst = new InterNetTopDomainObj( schema );
		return( inst );
	}

	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	InterNetTopDomainObj.
	 */
	@Override
	public IInterNetTopDomainEditObj newEditInstance( IInterNetTopDomainObj orig ) {
		IInterNetTopDomainEditObj edit = new InterNetTopDomainEditObj( orig );
		return( edit );
	}

	@Override
	public IInterNetTopDomainObj constructByClassCode( int backingClassCode ) {
		IInterNetTopDomainObj obj = null;
		if( backingClassCode == IInterNetTopDomain.CLASS_CODE) {
			obj = ((IInterNetSchemaObj)schema).getTopDomainTableObj().newInstance();
		}
		return( obj );
	}

	@Override
	public IInterNetTopDomainObj realiseTopDomain( IInterNetTopDomainObj Obj ) {
		IInterNetTopDomainObj obj = Obj;
		$implCommaIJavaOptAtomType$ pkey = obj.getPKey();
		IInterNetTopDomainObj keepObj = null;
		if( members.containsKey( pkey ) && ( null != members.get( pkey ) ) ) {
			IInterNetTopDomainObj existingObj = members.get( pkey );
			keepObj = existingObj;

			/*
			 *	We always rebind the data because if we're being called, some index has
			 *	been updated and is refreshing it's data, which may or may not have changed
			 */

			// Detach object from alternate and duplicate indexes, leave PKey alone

			if( indexByTenantIdx != null ) {
				IInterNetTopDomainByTenantIdxKey keyTenantIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactoryTopDomain().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<$implCommaIJavaOptAtomType$, IInterNetTopDomainObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.remove( keepObj.getPKey() );
					if( mapTenantIdx.size() <= 0 ) {
						indexByTenantIdx.remove( keyTenantIdx );
					}
				}
			}

			if( indexByTldIdx != null ) {
				IInterNetTopDomainByTldIdxKey keyTldIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactoryTopDomain().newByTldIdxKey();
				keyTldIdx.setRequiredTldId( keepObj.getRequiredTldId() );
				Map<$implCommaIJavaOptAtomType$, IInterNetTopDomainObj > mapTldIdx = indexByTldIdx.get( keyTldIdx );
				if( mapTldIdx != null ) {
					mapTldIdx.remove( keepObj.getPKey() );
					if( mapTldIdx.size() <= 0 ) {
						indexByTldIdx.remove( keyTldIdx );
					}
				}
			}

			if( indexByNameIdx != null ) {
				IInterNetTopDomainByNameIdxKey keyNameIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactoryTopDomain().newByNameIdxKey();
				keyNameIdx.setRequiredTldId( keepObj.getRequiredTldId() );
				keyNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByNameIdx.remove( keyNameIdx );
			}

			keepObj.setRec( Obj.getRec() );
			// Attach new object to alternate and duplicate indexes -- PKey stay stable

			if( indexByTenantIdx != null ) {
				IInterNetTopDomainByTenantIdxKey keyTenantIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactoryTopDomain().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<$implCommaIJavaOptAtomType$, IInterNetTopDomainObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByTldIdx != null ) {
				IInterNetTopDomainByTldIdxKey keyTldIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactoryTopDomain().newByTldIdxKey();
				keyTldIdx.setRequiredTldId( keepObj.getRequiredTldId() );
				Map<$implCommaIJavaOptAtomType$, IInterNetTopDomainObj > mapTldIdx = indexByTldIdx.get( keyTldIdx );
				if( mapTldIdx != null ) {
					mapTldIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByNameIdx != null ) {
				IInterNetTopDomainByNameIdxKey keyNameIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactoryTopDomain().newByNameIdxKey();
				keyNameIdx.setRequiredTldId( keepObj.getRequiredTldId() );
				keyNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByNameIdx.put( keyNameIdx, keepObj );
			}

			if( allTopDomain != null ) {
				allTopDomain.put( keepObj.getPKey(), keepObj );
			}
		}
		else {
			keepObj = obj;
			keepObj.setIsNew( false );

			// Attach new object to PKey, all, alternate, and duplicate indexes
			members.put( keepObj.getPKey(), keepObj );
			if( allTopDomain != null ) {
				allTopDomain.put( keepObj.getPKey(), keepObj );
			}

			if( indexByTenantIdx != null ) {
				IInterNetTopDomainByTenantIdxKey keyTenantIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactoryTopDomain().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<$implCommaIJavaOptAtomType$, IInterNetTopDomainObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByTldIdx != null ) {
				IInterNetTopDomainByTldIdxKey keyTldIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactoryTopDomain().newByTldIdxKey();
				keyTldIdx.setRequiredTldId( keepObj.getRequiredTldId() );
				Map<$implCommaIJavaOptAtomType$, IInterNetTopDomainObj > mapTldIdx = indexByTldIdx.get( keyTldIdx );
				if( mapTldIdx != null ) {
					mapTldIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByNameIdx != null ) {
				IInterNetTopDomainByNameIdxKey keyNameIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactoryTopDomain().newByNameIdxKey();
				keyNameIdx.setRequiredTldId( keepObj.getRequiredTldId() );
				keyNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByNameIdx.put( keyNameIdx, keepObj );
			}

		}
		return( keepObj );
	}

	@Override
	public IInterNetTopDomainObj createTopDomain( IInterNetTopDomainObj Obj ) {
		IInterNetTopDomainObj obj = Obj;
		IInterNetTopDomain rec = obj.getTopDomainRec();
		schema.getInterNetBackingStore().getTableTopDomain().createTopDomain(
			null,
			rec );
		obj.copyRecToPKey();
		obj = obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public IInterNetTopDomainObj readTopDomain( $implCommaIJavaOptAtomType$ pkey ) {
		return( readTopDomain( pkey, false ) );
	}

	@Override
	public IInterNetTopDomainObj readTopDomain( $implCommaIJavaOptAtomType$ pkey, boolean forceRead ) {
		IInterNetTopDomainObj obj = null;
		if( ( ! forceRead ) && members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		else {
			IInterNetTopDomain readRec = schema.getInterNetBackingStore().getTableTopDomain().readDerivedByIdIdx( null,
						pkey );
			if( readRec != null ) {
				obj = schema.getTopDomainTableObj().newInstance();
				obj.setPKey( readRec.getPKey() );
				obj.setRec( readRec );
				obj = (IInterNetTopDomainObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IInterNetTopDomainObj readCachedTopDomain( $implCommaIJavaOptAtomType$ pkey ) {
		IInterNetTopDomainObj obj = null;
		if( members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		return( obj );
	}

	@Override
	public void reallyDeepDisposeTopDomain( IInterNetTopDomainObj obj )
	{
		final String S_ProcName = "InterNetTopDomainTableObj.reallyDeepDisposeTopDomain() ";
		String classCode;
		if( obj == null ) {
			return;
		}
		$implCommaIJavaOptAtomType$ pkey = obj.getPKey();
		IInterNetTopDomainObj existing = readCachedTopDomain( pkey );
		if( existing == null ) {
			return;
		}
		members.remove( pkey );
		IInterNetTopDomainByTenantIdxKey keyTenantIdx = schema.getInterNetBackingStore().getInterNetFactory().getFactoryTopDomain().newByTenantIdxKey();
		keyTenantIdx.setRequiredTenantId( existing.getRequiredTenantId() );

		IInterNetTopDomainByTldIdxKey keyTldIdx = schema.getInterNetBackingStore().getInterNetFactory().getFactoryTopDomain().newByTldIdxKey();
		keyTldIdx.setRequiredTldId( existing.getRequiredTldId() );

		IInterNetTopDomainByNameIdxKey keyNameIdx = schema.getInterNetBackingStore().getInterNetFactory().getFactoryTopDomain().newByNameIdxKey();
		keyNameIdx.setRequiredTldId( existing.getRequiredTldId() );
		keyNameIdx.setRequiredName( existing.getRequiredName() );


					schema.getTopProjectTableObj().deepDisposeTopProjectByTopDomainIdx( existing.getRequiredId() );

		if( indexByTenantIdx != null ) {
			if( indexByTenantIdx.containsKey( keyTenantIdx ) ) {
				indexByTenantIdx.get( keyTenantIdx ).remove( pkey );
				if( indexByTenantIdx.get( keyTenantIdx ).size() <= 0 ) {
					indexByTenantIdx.remove( keyTenantIdx );
				}
			}
		}

		if( indexByTldIdx != null ) {
			if( indexByTldIdx.containsKey( keyTldIdx ) ) {
				indexByTldIdx.get( keyTldIdx ).remove( pkey );
				if( indexByTldIdx.get( keyTldIdx ).size() <= 0 ) {
					indexByTldIdx.remove( keyTldIdx );
				}
			}
		}

		if( indexByNameIdx != null ) {
			indexByNameIdx.remove( keyNameIdx );
		}


	}
	@Override
	public void deepDisposeTopDomain( $implCommaIJavaOptAtomType$ pkey ) {
		IInterNetTopDomainObj obj = readCachedTopDomain( pkey );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public IInterNetTopDomainObj lockTopDomain( $implCommaIJavaOptAtomType$ pkey ) {
		IInterNetTopDomainObj locked = null;
		IInterNetTopDomain lockRec = schema.getInterNetBackingStore().getTableTopDomain().lockDerived( null, pkey );
		if( lockRec != null ) {
				locked = schema.getTopDomainTableObj().newInstance();
			locked.setRec( lockRec );
			locked.setPKey( lockRec.getPKey() );
			locked = (IInterNetTopDomainObj)locked.realise();
		}
		else {
			throw new CFCollisionDetectedException( getClass(), "lockTopDomain", pkey );
		}
		return( locked );
	}

	@Override
	public List<IInterNetTopDomainObj> readAllTopDomain() {
		return( readAllTopDomain( false ) );
	}

	@Override
	public List<IInterNetTopDomainObj> readAllTopDomain( boolean forceRead ) {
		final String S_ProcName = "readAllTopDomain";
		if( ( allTopDomain == null ) || forceRead ) {
			Map<$implCommaIJavaOptAtomType$, IInterNetTopDomainObj> map = new HashMap<$implCommaIJavaOptAtomType$,IInterNetTopDomainObj>();
			allTopDomain = map;
			IInterNetTopDomain[] recList = schema.getInterNetBackingStore().getTableTopDomain().readAllDerived( null );
			IInterNetTopDomain rec;
			IInterNetTopDomainObj obj;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IInterNetTopDomainObj realised = (IInterNetTopDomainObj)obj.realise();
			}
		}
		int len = allTopDomain.size();
		IInterNetTopDomainObj arr[] = new IInterNetTopDomainObj[len];
		Iterator<IInterNetTopDomainObj> valIter = allTopDomain.values().iterator();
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
		ArrayList<IInterNetTopDomainObj> arrayList = new ArrayList<IInterNetTopDomainObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IInterNetTopDomainObj> cmp = new Comparator<IInterNetTopDomainObj>() {
			@Override
			public int compare( IInterNetTopDomainObj lhs, IInterNetTopDomainObj rhs ) {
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
					$implCommaIJavaOptAtomType$ lhsPKey = lhs.getPKey();
					$implCommaIJavaOptAtomType$ rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IInterNetTopDomainObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IInterNetTopDomainObj> readCachedAllTopDomain() {
		final String S_ProcName = "readCachedAllTopDomain";
		ArrayList<IInterNetTopDomainObj> arrayList = new ArrayList<IInterNetTopDomainObj>();
		if( allTopDomain != null ) {
			int len = allTopDomain.size();
			IInterNetTopDomainObj arr[] = new IInterNetTopDomainObj[len];
			Iterator<IInterNetTopDomainObj> valIter = allTopDomain.values().iterator();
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
		Comparator<IInterNetTopDomainObj> cmp = new Comparator<IInterNetTopDomainObj>() {
			public int compare( IInterNetTopDomainObj lhs, IInterNetTopDomainObj rhs ) {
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
					$implCommaIJavaOptAtomType$ lhsPKey = lhs.getPKey();
					$implCommaIJavaOptAtomType$ rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public IInterNetTopDomainObj readTopDomainByIdIdx( ICFKeyHash256 Id )
	{
		return( readTopDomainByIdIdx( Id,
			false ) );
	}

	@Override
	public IInterNetTopDomainObj readTopDomainByIdIdx( ICFKeyHash256 Id, boolean forceRead )
	{
		IInterNetTopDomainObj obj = readTopDomain( Id, forceRead );
		return( obj );
	}

	@Override
	public List<IInterNetTopDomainObj> readTopDomainByTenantIdx( ICFKeyHash256 TenantId )
	{
		return( readTopDomainByTenantIdx( TenantId,
			false ) );
	}

	@Override
	public List<IInterNetTopDomainObj> readTopDomainByTenantIdx( ICFKeyHash256 TenantId,
		boolean forceRead )
	{
		final String S_ProcName = "readTopDomainByTenantIdx";
		IInterNetTopDomainByTenantIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactoryTopDomain().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		Map<$implCommaIJavaOptAtomType$, IInterNetTopDomainObj> dict;
		if( indexByTenantIdx == null ) {
			indexByTenantIdx = new HashMap< IInterNetTopDomainByTenantIdxKey,
				Map< $implCommaIJavaOptAtomType$, IInterNetTopDomainObj > >();
		}
		if( ( ! forceRead ) && indexByTenantIdx.containsKey( key ) ) {
			dict = indexByTenantIdx.get( key );
		}
		else {
			dict = new HashMap<$implCommaIJavaOptAtomType$, IInterNetTopDomainObj>();
			IInterNetTopDomainObj obj;
			IInterNetTopDomain[] recList = schema.getInterNetBackingStore().getTableTopDomain().readDerivedByTenantIdx( null,
				TenantId );
			IInterNetTopDomain rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = schema.getTopDomainTableObj().newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IInterNetTopDomainObj realised = (IInterNetTopDomainObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByTenantIdx.put( key, dict );
		}
		int len = dict.size();
		IInterNetTopDomainObj arr[] = new IInterNetTopDomainObj[len];
		Iterator<IInterNetTopDomainObj> valIter = dict.values().iterator();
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
		ArrayList<IInterNetTopDomainObj> arrayList = new ArrayList<IInterNetTopDomainObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IInterNetTopDomainObj> cmp = new Comparator<IInterNetTopDomainObj>() {
			@Override
			public int compare( IInterNetTopDomainObj lhs, IInterNetTopDomainObj rhs ) {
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
					$implCommaIJavaOptAtomType$ lhsPKey = lhs.getPKey();
					$implCommaIJavaOptAtomType$ rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IInterNetTopDomainObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IInterNetTopDomainObj> readTopDomainByTldIdx( ICFKeyHash256 TldId )
	{
		return( readTopDomainByTldIdx( TldId,
			false ) );
	}

	@Override
	public List<IInterNetTopDomainObj> readTopDomainByTldIdx( ICFKeyHash256 TldId,
		boolean forceRead )
	{
		final String S_ProcName = "readTopDomainByTldIdx";
		IInterNetTopDomainByTldIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactoryTopDomain().newByTldIdxKey();
		key.setRequiredTldId( TldId );
		Map<$implCommaIJavaOptAtomType$, IInterNetTopDomainObj> dict;
		if( indexByTldIdx == null ) {
			indexByTldIdx = new HashMap< IInterNetTopDomainByTldIdxKey,
				Map< $implCommaIJavaOptAtomType$, IInterNetTopDomainObj > >();
		}
		if( ( ! forceRead ) && indexByTldIdx.containsKey( key ) ) {
			dict = indexByTldIdx.get( key );
		}
		else {
			dict = new HashMap<$implCommaIJavaOptAtomType$, IInterNetTopDomainObj>();
			IInterNetTopDomainObj obj;
			IInterNetTopDomain[] recList = schema.getInterNetBackingStore().getTableTopDomain().readDerivedByTldIdx( null,
				TldId );
			IInterNetTopDomain rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = schema.getTopDomainTableObj().newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IInterNetTopDomainObj realised = (IInterNetTopDomainObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByTldIdx.put( key, dict );
		}
		int len = dict.size();
		IInterNetTopDomainObj arr[] = new IInterNetTopDomainObj[len];
		Iterator<IInterNetTopDomainObj> valIter = dict.values().iterator();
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
		ArrayList<IInterNetTopDomainObj> arrayList = new ArrayList<IInterNetTopDomainObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IInterNetTopDomainObj> cmp = new Comparator<IInterNetTopDomainObj>() {
			@Override
			public int compare( IInterNetTopDomainObj lhs, IInterNetTopDomainObj rhs ) {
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
					$implCommaIJavaOptAtomType$ lhsPKey = lhs.getPKey();
					$implCommaIJavaOptAtomType$ rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IInterNetTopDomainObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public IInterNetTopDomainObj readTopDomainByNameIdx( ICFKeyHash256 TldId,
		String Name )
	{
		return( readTopDomainByNameIdx( TldId,
			Name,
			false ) );
	}

	@Override
	public IInterNetTopDomainObj readTopDomainByNameIdx( ICFKeyHash256 TldId,
		String Name, boolean forceRead )
	{
		if( indexByNameIdx == null ) {
			indexByNameIdx = new HashMap< IInterNetTopDomainByNameIdxKey,
				IInterNetTopDomainObj >();
		}
		IInterNetTopDomainByNameIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactoryTopDomain().newByNameIdxKey();
		key.setRequiredTldId( TldId );
		key.setRequiredName( Name );
		IInterNetTopDomainObj obj = null;
		if( ( ! forceRead ) && indexByNameIdx.containsKey( key ) ) {
			obj = indexByNameIdx.get( key );
		}
		else {
			IInterNetTopDomain rec = schema.getInterNetBackingStore().getTableTopDomain().readDerivedByNameIdx( null,
				TldId,
				Name );
			if( rec != null ) {
				obj = schema.getTopDomainTableObj().newInstance();
				obj.setRec( rec );
				obj.setPKey( rec.getPKey() );
				obj = (IInterNetTopDomainObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IInterNetTopDomainObj readCachedTopDomainByIdIdx( ICFKeyHash256 Id )
	{
		IInterNetTopDomainObj obj = null;
		obj = readCachedTopDomain( Id );
		return( obj );
	}

	@Override
	public List<IInterNetTopDomainObj> readCachedTopDomainByTenantIdx( ICFKeyHash256 TenantId )
	{
		final String S_ProcName = "readCachedTopDomainByTenantIdx";
		IInterNetTopDomainByTenantIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactoryTopDomain().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		ArrayList<IInterNetTopDomainObj> arrayList = new ArrayList<IInterNetTopDomainObj>();
		if( indexByTenantIdx != null ) {
			Map<$implCommaIJavaOptAtomType$, IInterNetTopDomainObj> dict;
			if( indexByTenantIdx.containsKey( key ) ) {
				dict = indexByTenantIdx.get( key );
				int len = dict.size();
				IInterNetTopDomainObj arr[] = new IInterNetTopDomainObj[len];
				Iterator<IInterNetTopDomainObj> valIter = dict.values().iterator();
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
			IInterNetTopDomainObj obj;
			Iterator<IInterNetTopDomainObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IInterNetTopDomainObj> cmp = new Comparator<IInterNetTopDomainObj>() {
			@Override
			public int compare( IInterNetTopDomainObj lhs, IInterNetTopDomainObj rhs ) {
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
					$implCommaIJavaOptAtomType$ lhsPKey = lhs.getPKey();
					$implCommaIJavaOptAtomType$ rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public List<IInterNetTopDomainObj> readCachedTopDomainByTldIdx( ICFKeyHash256 TldId )
	{
		final String S_ProcName = "readCachedTopDomainByTldIdx";
		IInterNetTopDomainByTldIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactoryTopDomain().newByTldIdxKey();
		key.setRequiredTldId( TldId );
		ArrayList<IInterNetTopDomainObj> arrayList = new ArrayList<IInterNetTopDomainObj>();
		if( indexByTldIdx != null ) {
			Map<$implCommaIJavaOptAtomType$, IInterNetTopDomainObj> dict;
			if( indexByTldIdx.containsKey( key ) ) {
				dict = indexByTldIdx.get( key );
				int len = dict.size();
				IInterNetTopDomainObj arr[] = new IInterNetTopDomainObj[len];
				Iterator<IInterNetTopDomainObj> valIter = dict.values().iterator();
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
			IInterNetTopDomainObj obj;
			Iterator<IInterNetTopDomainObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IInterNetTopDomainObj> cmp = new Comparator<IInterNetTopDomainObj>() {
			@Override
			public int compare( IInterNetTopDomainObj lhs, IInterNetTopDomainObj rhs ) {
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
					$implCommaIJavaOptAtomType$ lhsPKey = lhs.getPKey();
					$implCommaIJavaOptAtomType$ rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public IInterNetTopDomainObj readCachedTopDomainByNameIdx( ICFKeyHash256 TldId,
		String Name )
	{
		IInterNetTopDomainObj obj = null;
		IInterNetTopDomainByNameIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactoryTopDomain().newByNameIdxKey();
		key.setRequiredTldId( TldId );
		key.setRequiredName( Name );
		if( indexByNameIdx != null ) {
			if( indexByNameIdx.containsKey( key ) ) {
				obj = indexByNameIdx.get( key );
			}
			else {
				Iterator<IInterNetTopDomainObj> valIter = members.values().iterator();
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
			Iterator<IInterNetTopDomainObj> valIter = members.values().iterator();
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
	public void deepDisposeTopDomainByIdIdx( ICFKeyHash256 Id )
	{
		IInterNetTopDomainObj obj = readCachedTopDomainByIdIdx( Id );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public void deepDisposeTopDomainByTenantIdx( ICFKeyHash256 TenantId )
	{
		final String S_ProcName = "deepDisposeTopDomainByTenantIdx";
		IInterNetTopDomainObj obj;
		List<IInterNetTopDomainObj> arrayList = readCachedTopDomainByTenantIdx( TenantId );
		if( arrayList != null )  {
			Iterator<IInterNetTopDomainObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeTopDomainByTldIdx( ICFKeyHash256 TldId )
	{
		final String S_ProcName = "deepDisposeTopDomainByTldIdx";
		IInterNetTopDomainObj obj;
		List<IInterNetTopDomainObj> arrayList = readCachedTopDomainByTldIdx( TldId );
		if( arrayList != null )  {
			Iterator<IInterNetTopDomainObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeTopDomainByNameIdx( ICFKeyHash256 TldId,
		String Name )
	{
		IInterNetTopDomainObj obj = readCachedTopDomainByNameIdx( TldId,
				Name );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public IInterNetTopDomainObj updateTopDomain( IInterNetTopDomainObj Obj ) {
		IInterNetTopDomainObj obj = Obj;
		schema.getInterNetBackingStore().getTableTopDomain().updateTopDomain( null,
			Obj.getTopDomainRec() );
		obj = (IInterNetTopDomainObj)Obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public void deleteTopDomain( IInterNetTopDomainObj Obj ) {
		IInterNetTopDomainObj obj = Obj;
		schema.getInterNetBackingStore().getTableTopDomain().deleteTopDomain( null,
			obj.getTopDomainRec() );
		Obj.forget();
	}

	@Override
	public void deleteTopDomainByIdIdx( ICFKeyHash256 Id )
	{
		IInterNetTopDomainObj obj = readTopDomain(Id);
		if( obj != null ) {
			IInterNetTopDomainEditObj editObj = (IInterNetTopDomainEditObj)obj.getEdit();
			boolean editStarted;
			if( editObj == null ) {
				editObj = (IInterNetTopDomainEditObj)obj.beginEdit();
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
		deepDisposeTopDomainByIdIdx( Id );
	}

	@Override
	public void deleteTopDomainByTenantIdx( ICFKeyHash256 TenantId )
	{
		IInterNetTopDomainByTenantIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactoryTopDomain().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		if( indexByTenantIdx == null ) {
			indexByTenantIdx = new HashMap< IInterNetTopDomainByTenantIdxKey,
				Map< $implCommaIJavaOptAtomType$, IInterNetTopDomainObj > >();
		}
		if( indexByTenantIdx.containsKey( key ) ) {
			Map<$implCommaIJavaOptAtomType$, IInterNetTopDomainObj> dict = indexByTenantIdx.get( key );
			schema.getInterNetBackingStore().getTableTopDomain().deleteTopDomainByTenantIdx( null,
				TenantId );
			Iterator<IInterNetTopDomainObj> iter = dict.values().iterator();
			IInterNetTopDomainObj obj;
			List<IInterNetTopDomainObj> toForget = new LinkedList<IInterNetTopDomainObj>();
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
			schema.getInterNetBackingStore().getTableTopDomain().deleteTopDomainByTenantIdx( null,
				TenantId );
		}
		deepDisposeTopDomainByTenantIdx( TenantId );
	}

	@Override
	public void deleteTopDomainByTldIdx( ICFKeyHash256 TldId )
	{
		IInterNetTopDomainByTldIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactoryTopDomain().newByTldIdxKey();
		key.setRequiredTldId( TldId );
		if( indexByTldIdx == null ) {
			indexByTldIdx = new HashMap< IInterNetTopDomainByTldIdxKey,
				Map< $implCommaIJavaOptAtomType$, IInterNetTopDomainObj > >();
		}
		if( indexByTldIdx.containsKey( key ) ) {
			Map<$implCommaIJavaOptAtomType$, IInterNetTopDomainObj> dict = indexByTldIdx.get( key );
			schema.getInterNetBackingStore().getTableTopDomain().deleteTopDomainByTldIdx( null,
				TldId );
			Iterator<IInterNetTopDomainObj> iter = dict.values().iterator();
			IInterNetTopDomainObj obj;
			List<IInterNetTopDomainObj> toForget = new LinkedList<IInterNetTopDomainObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByTldIdx.remove( key );
		}
		else {
			schema.getInterNetBackingStore().getTableTopDomain().deleteTopDomainByTldIdx( null,
				TldId );
		}
		deepDisposeTopDomainByTldIdx( TldId );
	}

	@Override
	public void deleteTopDomainByNameIdx( ICFKeyHash256 TldId,
		String Name )
	{
		if( indexByNameIdx == null ) {
			indexByNameIdx = new HashMap< IInterNetTopDomainByNameIdxKey,
				IInterNetTopDomainObj >();
		}
		IInterNetTopDomainByNameIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactoryTopDomain().newByNameIdxKey();
		key.setRequiredTldId( TldId );
		key.setRequiredName( Name );
		IInterNetTopDomainObj obj = null;
		if( indexByNameIdx.containsKey( key ) ) {
			obj = indexByNameIdx.get( key );
			schema.getInterNetBackingStore().getTableTopDomain().deleteTopDomainByNameIdx( null,
				TldId,
				Name );
			obj.forget();
		}
		else {
			schema.getInterNetBackingStore().getTableTopDomain().deleteTopDomainByNameIdx( null,
				TldId,
				Name );
		}
		deepDisposeTopDomainByNameIdx( TldId,
				Name );
	}
}