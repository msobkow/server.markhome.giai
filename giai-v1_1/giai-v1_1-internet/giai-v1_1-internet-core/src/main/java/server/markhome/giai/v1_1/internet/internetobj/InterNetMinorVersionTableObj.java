// Description: Java 25 Table Object implementation for MinorVersion.

/*
 *	com.tournamenthouse.mms.MovMemSys
 *
 *	Copyright (c) 2021-2027 Robert Pomedli rpomedli@tournamenthouse.com
 *	
 *	Tournamenthouse International Movement Memory System (MMS) 1.1
 *	
 *	This file and related directories are part of The Tournamenthouse International
 *	Movement Memory System, Version 1.1.
 *	
 *	This file and related directories consist of proprietary software copyright
 *	and owned by Robert Pomedli of Tournamenthouse.com headquartered in Orleans,
 *	Ontario, Canada, and produced in accordance with Canadian Legal requirements.
 *	
 *	All rights reserved. You may not possess, review, reference, or use this
 *	file or the subdirectories below unless authorized in writing by Robert Pomedli.
 *	
 *	Unless required by applicable law or agreed to in writing, software
 *	distributed under the License is distributed on an "AS IS" BASIS,
 *	WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied,
 *	unless required by the Canadian Legal System or international Treaties that
 *	Canada has signed on to.
 *	
 *	See the License for the specific language governing permissions and
 *	limitations under the License.
 *	
 *	This project incorporates and requires the giai-core 1.1 services from Mark
 *	Stephen Sobkow's projects:
 *	
 *		git clone git://github.com/msobkow/server.markhome.giai.giai-core.git
 *	
 *	Tournamenthouse International and Robert Pomedli are granted a Commercial Distribution
 *	License for giai-core by Mark Stephen Sobkow effective 2026-12-01T00:00:00Z as described
 *	by the sample license included with this project source, allowing them to distribute
 *	modified versions of the giai-core source code if they so require.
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

public class InterNetMinorVersionTableObj
	implements IInterNetMinorVersionTableObj
{
	protected IMovMemSysSchemaObj schema;
	protected static int runtimeClassCode = IInterNetMinorVersion.CLASS_CODE;
	protected static final int backingClassCode = IInterNetMinorVersion.CLASS_CODE;
	private Map<$implCommaIJavaOptAtomType$, IInterNetMinorVersionObj> members;
	private Map<$implCommaIJavaOptAtomType$, IInterNetMinorVersionObj> allMinorVersion;
	private Map< IInterNetMinorVersionByTenantIdxKey,
		Map<$implCommaIJavaOptAtomType$, IInterNetMinorVersionObj > > indexByTenantIdx;
	private Map< IInterNetMinorVersionByMajorVerIdxKey,
		Map<$implCommaIJavaOptAtomType$, IInterNetMinorVersionObj > > indexByMajorVerIdx;
	private Map< IInterNetMinorVersionByNameIdxKey,
		IInterNetMinorVersionObj > indexByNameIdx;
	public static String TABLE_NAME = "MinorVersion";
	public static String TABLE_DBNAME = "mnvrdef";

	public InterNetMinorVersionTableObj() {
		schema = null;
		members = new HashMap<$implCommaIJavaOptAtomType$, IInterNetMinorVersionObj>();
		allMinorVersion = null;
		indexByTenantIdx = null;
		indexByMajorVerIdx = null;
		indexByNameIdx = null;
	}

	public InterNetMinorVersionTableObj( IInterNetSchemaObj argSchema ) {
		schema = (IMovMemSysSchemaObj)argSchema;
		members = new HashMap<$implCommaIJavaOptAtomType$, IInterNetMinorVersionObj>();
		allMinorVersion = null;
		indexByTenantIdx = null;
		indexByMajorVerIdx = null;
		indexByNameIdx = null;
	}
	
	/**
	 *	Get class code always returns the runtime class code for the objects, which is not stable until the application is done initializing and registering its objects.
	 *
	 *	@return runtime classcode
	 */ 
	@Override
	public int getClassCode() {
		return InterNetMinorVersionTableObj.getRuntimeClassCode();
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
			throw new CFArgumentUnderflowException(InterNetMinorVersionTableObj.class, "setRuntimeClassCode", 1, "argNewClassCode", argNewClassCode, 1);
		}
		runtimeClassCode = argNewClassCode;
	}

	@Override
	public IInterNetSchemaObj getSchema() {
		return( schema );
	}

	@Override
	public void setSchema( IInterNetSchemaObj value ) {
		schema = (IMovMemSysSchemaObj)value;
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
		allMinorVersion = null;
		indexByTenantIdx = null;
		indexByMajorVerIdx = null;
		indexByNameIdx = null;
		List<IInterNetMinorVersionObj> toForget = new LinkedList<IInterNetMinorVersionObj>();
		IInterNetMinorVersionObj cur = null;
		Iterator<IInterNetMinorVersionObj> iter = members.values().iterator();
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
	 *	InterNetMinorVersionObj.
	 */
	@Override
	public IInterNetMinorVersionObj newInstance() {
		IInterNetMinorVersionObj inst = new InterNetMinorVersionObj( schema );
		return( inst );
	}

	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	InterNetMinorVersionObj.
	 */
	@Override
	public IInterNetMinorVersionEditObj newEditInstance( IInterNetMinorVersionObj orig ) {
		IInterNetMinorVersionEditObj edit = new InterNetMinorVersionEditObj( orig );
		return( edit );
	}

	@Override
	public IInterNetMinorVersionObj constructByClassCode( int backingClassCode ) {
		IInterNetMinorVersionObj obj = null;
		if( backingClassCode == IInterNetMinorVersion.CLASS_CODE) {
			obj = ((IInterNetSchemaObj)schema).getMinorVersionTableObj().newInstance();
		}
		return( obj );
	}

	@Override
	public IInterNetMinorVersionObj realiseMinorVersion( IInterNetMinorVersionObj Obj ) {
		IInterNetMinorVersionObj obj = Obj;
		$implCommaIJavaOptAtomType$ pkey = obj.getPKey();
		IInterNetMinorVersionObj keepObj = null;
		if( members.containsKey( pkey ) && ( null != members.get( pkey ) ) ) {
			IInterNetMinorVersionObj existingObj = members.get( pkey );
			keepObj = existingObj;

			/*
			 *	We always rebind the data because if we're being called, some index has
			 *	been updated and is refreshing it's data, which may or may not have changed
			 */

			// Detach object from alternate and duplicate indexes, leave PKey alone

			if( indexByTenantIdx != null ) {
				IInterNetMinorVersionByTenantIdxKey keyTenantIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactoryMinorVersion().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<$implCommaIJavaOptAtomType$, IInterNetMinorVersionObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.remove( keepObj.getPKey() );
					if( mapTenantIdx.size() <= 0 ) {
						indexByTenantIdx.remove( keyTenantIdx );
					}
				}
			}

			if( indexByMajorVerIdx != null ) {
				IInterNetMinorVersionByMajorVerIdxKey keyMajorVerIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactoryMinorVersion().newByMajorVerIdxKey();
				keyMajorVerIdx.setRequiredMajorVersionId( keepObj.getRequiredMajorVersionId() );
				Map<$implCommaIJavaOptAtomType$, IInterNetMinorVersionObj > mapMajorVerIdx = indexByMajorVerIdx.get( keyMajorVerIdx );
				if( mapMajorVerIdx != null ) {
					mapMajorVerIdx.remove( keepObj.getPKey() );
					if( mapMajorVerIdx.size() <= 0 ) {
						indexByMajorVerIdx.remove( keyMajorVerIdx );
					}
				}
			}

			if( indexByNameIdx != null ) {
				IInterNetMinorVersionByNameIdxKey keyNameIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactoryMinorVersion().newByNameIdxKey();
				keyNameIdx.setRequiredMajorVersionId( keepObj.getRequiredMajorVersionId() );
				keyNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByNameIdx.remove( keyNameIdx );
			}

			keepObj.setRec( Obj.getRec() );
			// Attach new object to alternate and duplicate indexes -- PKey stay stable

			if( indexByTenantIdx != null ) {
				IInterNetMinorVersionByTenantIdxKey keyTenantIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactoryMinorVersion().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<$implCommaIJavaOptAtomType$, IInterNetMinorVersionObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByMajorVerIdx != null ) {
				IInterNetMinorVersionByMajorVerIdxKey keyMajorVerIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactoryMinorVersion().newByMajorVerIdxKey();
				keyMajorVerIdx.setRequiredMajorVersionId( keepObj.getRequiredMajorVersionId() );
				Map<$implCommaIJavaOptAtomType$, IInterNetMinorVersionObj > mapMajorVerIdx = indexByMajorVerIdx.get( keyMajorVerIdx );
				if( mapMajorVerIdx != null ) {
					mapMajorVerIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByNameIdx != null ) {
				IInterNetMinorVersionByNameIdxKey keyNameIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactoryMinorVersion().newByNameIdxKey();
				keyNameIdx.setRequiredMajorVersionId( keepObj.getRequiredMajorVersionId() );
				keyNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByNameIdx.put( keyNameIdx, keepObj );
			}

			if( allMinorVersion != null ) {
				allMinorVersion.put( keepObj.getPKey(), keepObj );
			}
		}
		else {
			keepObj = obj;
			keepObj.setIsNew( false );

			// Attach new object to PKey, all, alternate, and duplicate indexes
			members.put( keepObj.getPKey(), keepObj );
			if( allMinorVersion != null ) {
				allMinorVersion.put( keepObj.getPKey(), keepObj );
			}

			if( indexByTenantIdx != null ) {
				IInterNetMinorVersionByTenantIdxKey keyTenantIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactoryMinorVersion().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<$implCommaIJavaOptAtomType$, IInterNetMinorVersionObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByMajorVerIdx != null ) {
				IInterNetMinorVersionByMajorVerIdxKey keyMajorVerIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactoryMinorVersion().newByMajorVerIdxKey();
				keyMajorVerIdx.setRequiredMajorVersionId( keepObj.getRequiredMajorVersionId() );
				Map<$implCommaIJavaOptAtomType$, IInterNetMinorVersionObj > mapMajorVerIdx = indexByMajorVerIdx.get( keyMajorVerIdx );
				if( mapMajorVerIdx != null ) {
					mapMajorVerIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByNameIdx != null ) {
				IInterNetMinorVersionByNameIdxKey keyNameIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactoryMinorVersion().newByNameIdxKey();
				keyNameIdx.setRequiredMajorVersionId( keepObj.getRequiredMajorVersionId() );
				keyNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByNameIdx.put( keyNameIdx, keepObj );
			}

		}
		return( keepObj );
	}

	@Override
	public IInterNetMinorVersionObj createMinorVersion( IInterNetMinorVersionObj Obj ) {
		IInterNetMinorVersionObj obj = Obj;
		IInterNetMinorVersion rec = obj.getMinorVersionRec();
		schema.getInterNetBackingStore().getTableMinorVersion().createMinorVersion(
			null,
			rec );
		obj.copyRecToPKey();
		obj = obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public IInterNetMinorVersionObj readMinorVersion( $implCommaIJavaOptAtomType$ pkey ) {
		return( readMinorVersion( pkey, false ) );
	}

	@Override
	public IInterNetMinorVersionObj readMinorVersion( $implCommaIJavaOptAtomType$ pkey, boolean forceRead ) {
		IInterNetMinorVersionObj obj = null;
		if( ( ! forceRead ) && members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		else {
			IInterNetMinorVersion readRec = schema.getInterNetBackingStore().getTableMinorVersion().readDerivedByIdIdx( null,
						pkey );
			if( readRec != null ) {
				obj = schema.getMinorVersionTableObj().newInstance();
				obj.setPKey( readRec.getPKey() );
				obj.setRec( readRec );
				obj = (IInterNetMinorVersionObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IInterNetMinorVersionObj readCachedMinorVersion( $implCommaIJavaOptAtomType$ pkey ) {
		IInterNetMinorVersionObj obj = null;
		if( members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		return( obj );
	}

	@Override
	public void reallyDeepDisposeMinorVersion( IInterNetMinorVersionObj obj )
	{
		final String S_ProcName = "InterNetMinorVersionTableObj.reallyDeepDisposeMinorVersion() ";
		String classCode;
		if( obj == null ) {
			return;
		}
		$implCommaIJavaOptAtomType$ pkey = obj.getPKey();
		IInterNetMinorVersionObj existing = readCachedMinorVersion( pkey );
		if( existing == null ) {
			return;
		}
		members.remove( pkey );
		IInterNetMinorVersionByTenantIdxKey keyTenantIdx = schema.getInterNetBackingStore().getInterNetFactory().getFactoryMinorVersion().newByTenantIdxKey();
		keyTenantIdx.setRequiredTenantId( existing.getRequiredTenantId() );

		IInterNetMinorVersionByMajorVerIdxKey keyMajorVerIdx = schema.getInterNetBackingStore().getInterNetFactory().getFactoryMinorVersion().newByMajorVerIdxKey();
		keyMajorVerIdx.setRequiredMajorVersionId( existing.getRequiredMajorVersionId() );

		IInterNetMinorVersionByNameIdxKey keyNameIdx = schema.getInterNetBackingStore().getInterNetFactory().getFactoryMinorVersion().newByNameIdxKey();
		keyNameIdx.setRequiredMajorVersionId( existing.getRequiredMajorVersionId() );
		keyNameIdx.setRequiredName( existing.getRequiredName() );



		if( indexByTenantIdx != null ) {
			if( indexByTenantIdx.containsKey( keyTenantIdx ) ) {
				indexByTenantIdx.get( keyTenantIdx ).remove( pkey );
				if( indexByTenantIdx.get( keyTenantIdx ).size() <= 0 ) {
					indexByTenantIdx.remove( keyTenantIdx );
				}
			}
		}

		if( indexByMajorVerIdx != null ) {
			if( indexByMajorVerIdx.containsKey( keyMajorVerIdx ) ) {
				indexByMajorVerIdx.get( keyMajorVerIdx ).remove( pkey );
				if( indexByMajorVerIdx.get( keyMajorVerIdx ).size() <= 0 ) {
					indexByMajorVerIdx.remove( keyMajorVerIdx );
				}
			}
		}

		if( indexByNameIdx != null ) {
			indexByNameIdx.remove( keyNameIdx );
		}


	}
	@Override
	public void deepDisposeMinorVersion( $implCommaIJavaOptAtomType$ pkey ) {
		IInterNetMinorVersionObj obj = readCachedMinorVersion( pkey );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public IInterNetMinorVersionObj lockMinorVersion( $implCommaIJavaOptAtomType$ pkey ) {
		IInterNetMinorVersionObj locked = null;
		IInterNetMinorVersion lockRec = schema.getInterNetBackingStore().getTableMinorVersion().lockDerived( null, pkey );
		if( lockRec != null ) {
				locked = schema.getMinorVersionTableObj().newInstance();
			locked.setRec( lockRec );
			locked.setPKey( lockRec.getPKey() );
			locked = (IInterNetMinorVersionObj)locked.realise();
		}
		else {
			throw new CFCollisionDetectedException( getClass(), "lockMinorVersion", pkey );
		}
		return( locked );
	}

	@Override
	public List<IInterNetMinorVersionObj> readAllMinorVersion() {
		return( readAllMinorVersion( false ) );
	}

	@Override
	public List<IInterNetMinorVersionObj> readAllMinorVersion( boolean forceRead ) {
		final String S_ProcName = "readAllMinorVersion";
		if( ( allMinorVersion == null ) || forceRead ) {
			Map<$implCommaIJavaOptAtomType$, IInterNetMinorVersionObj> map = new HashMap<$implCommaIJavaOptAtomType$,IInterNetMinorVersionObj>();
			allMinorVersion = map;
			IInterNetMinorVersion[] recList = schema.getInterNetBackingStore().getTableMinorVersion().readAllDerived( null );
			IInterNetMinorVersion rec;
			IInterNetMinorVersionObj obj;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IInterNetMinorVersionObj realised = (IInterNetMinorVersionObj)obj.realise();
			}
		}
		int len = allMinorVersion.size();
		IInterNetMinorVersionObj arr[] = new IInterNetMinorVersionObj[len];
		Iterator<IInterNetMinorVersionObj> valIter = allMinorVersion.values().iterator();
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
		ArrayList<IInterNetMinorVersionObj> arrayList = new ArrayList<IInterNetMinorVersionObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IInterNetMinorVersionObj> cmp = new Comparator<IInterNetMinorVersionObj>() {
			@Override
			public int compare( IInterNetMinorVersionObj lhs, IInterNetMinorVersionObj rhs ) {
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
		List<IInterNetMinorVersionObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IInterNetMinorVersionObj> readCachedAllMinorVersion() {
		final String S_ProcName = "readCachedAllMinorVersion";
		ArrayList<IInterNetMinorVersionObj> arrayList = new ArrayList<IInterNetMinorVersionObj>();
		if( allMinorVersion != null ) {
			int len = allMinorVersion.size();
			IInterNetMinorVersionObj arr[] = new IInterNetMinorVersionObj[len];
			Iterator<IInterNetMinorVersionObj> valIter = allMinorVersion.values().iterator();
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
		Comparator<IInterNetMinorVersionObj> cmp = new Comparator<IInterNetMinorVersionObj>() {
			public int compare( IInterNetMinorVersionObj lhs, IInterNetMinorVersionObj rhs ) {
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
	public IInterNetMinorVersionObj readMinorVersionByIdIdx( ICFKeyHash384 Id )
	{
		return( readMinorVersionByIdIdx( Id,
			false ) );
	}

	@Override
	public IInterNetMinorVersionObj readMinorVersionByIdIdx( ICFKeyHash384 Id, boolean forceRead )
	{
		IInterNetMinorVersionObj obj = readMinorVersion( Id, forceRead );
		return( obj );
	}

	@Override
	public List<IInterNetMinorVersionObj> readMinorVersionByTenantIdx( ICFKeyHash384 TenantId )
	{
		return( readMinorVersionByTenantIdx( TenantId,
			false ) );
	}

	@Override
	public List<IInterNetMinorVersionObj> readMinorVersionByTenantIdx( ICFKeyHash384 TenantId,
		boolean forceRead )
	{
		final String S_ProcName = "readMinorVersionByTenantIdx";
		IInterNetMinorVersionByTenantIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactoryMinorVersion().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		Map<$implCommaIJavaOptAtomType$, IInterNetMinorVersionObj> dict;
		if( indexByTenantIdx == null ) {
			indexByTenantIdx = new HashMap< IInterNetMinorVersionByTenantIdxKey,
				Map< $implCommaIJavaOptAtomType$, IInterNetMinorVersionObj > >();
		}
		if( ( ! forceRead ) && indexByTenantIdx.containsKey( key ) ) {
			dict = indexByTenantIdx.get( key );
		}
		else {
			dict = new HashMap<$implCommaIJavaOptAtomType$, IInterNetMinorVersionObj>();
			IInterNetMinorVersionObj obj;
			IInterNetMinorVersion[] recList = schema.getInterNetBackingStore().getTableMinorVersion().readDerivedByTenantIdx( null,
				TenantId );
			IInterNetMinorVersion rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = schema.getMinorVersionTableObj().newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IInterNetMinorVersionObj realised = (IInterNetMinorVersionObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByTenantIdx.put( key, dict );
		}
		int len = dict.size();
		IInterNetMinorVersionObj arr[] = new IInterNetMinorVersionObj[len];
		Iterator<IInterNetMinorVersionObj> valIter = dict.values().iterator();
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
		ArrayList<IInterNetMinorVersionObj> arrayList = new ArrayList<IInterNetMinorVersionObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IInterNetMinorVersionObj> cmp = new Comparator<IInterNetMinorVersionObj>() {
			@Override
			public int compare( IInterNetMinorVersionObj lhs, IInterNetMinorVersionObj rhs ) {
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
		List<IInterNetMinorVersionObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IInterNetMinorVersionObj> readMinorVersionByMajorVerIdx( ICFKeyHash384 MajorVersionId )
	{
		return( readMinorVersionByMajorVerIdx( MajorVersionId,
			false ) );
	}

	@Override
	public List<IInterNetMinorVersionObj> readMinorVersionByMajorVerIdx( ICFKeyHash384 MajorVersionId,
		boolean forceRead )
	{
		final String S_ProcName = "readMinorVersionByMajorVerIdx";
		IInterNetMinorVersionByMajorVerIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactoryMinorVersion().newByMajorVerIdxKey();
		key.setRequiredMajorVersionId( MajorVersionId );
		Map<$implCommaIJavaOptAtomType$, IInterNetMinorVersionObj> dict;
		if( indexByMajorVerIdx == null ) {
			indexByMajorVerIdx = new HashMap< IInterNetMinorVersionByMajorVerIdxKey,
				Map< $implCommaIJavaOptAtomType$, IInterNetMinorVersionObj > >();
		}
		if( ( ! forceRead ) && indexByMajorVerIdx.containsKey( key ) ) {
			dict = indexByMajorVerIdx.get( key );
		}
		else {
			dict = new HashMap<$implCommaIJavaOptAtomType$, IInterNetMinorVersionObj>();
			IInterNetMinorVersionObj obj;
			IInterNetMinorVersion[] recList = schema.getInterNetBackingStore().getTableMinorVersion().readDerivedByMajorVerIdx( null,
				MajorVersionId );
			IInterNetMinorVersion rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = schema.getMinorVersionTableObj().newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IInterNetMinorVersionObj realised = (IInterNetMinorVersionObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByMajorVerIdx.put( key, dict );
		}
		int len = dict.size();
		IInterNetMinorVersionObj arr[] = new IInterNetMinorVersionObj[len];
		Iterator<IInterNetMinorVersionObj> valIter = dict.values().iterator();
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
		ArrayList<IInterNetMinorVersionObj> arrayList = new ArrayList<IInterNetMinorVersionObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IInterNetMinorVersionObj> cmp = new Comparator<IInterNetMinorVersionObj>() {
			@Override
			public int compare( IInterNetMinorVersionObj lhs, IInterNetMinorVersionObj rhs ) {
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
		List<IInterNetMinorVersionObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public IInterNetMinorVersionObj readMinorVersionByNameIdx( ICFKeyHash384 MajorVersionId,
		String Name )
	{
		return( readMinorVersionByNameIdx( MajorVersionId,
			Name,
			false ) );
	}

	@Override
	public IInterNetMinorVersionObj readMinorVersionByNameIdx( ICFKeyHash384 MajorVersionId,
		String Name, boolean forceRead )
	{
		if( indexByNameIdx == null ) {
			indexByNameIdx = new HashMap< IInterNetMinorVersionByNameIdxKey,
				IInterNetMinorVersionObj >();
		}
		IInterNetMinorVersionByNameIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactoryMinorVersion().newByNameIdxKey();
		key.setRequiredMajorVersionId( MajorVersionId );
		key.setRequiredName( Name );
		IInterNetMinorVersionObj obj = null;
		if( ( ! forceRead ) && indexByNameIdx.containsKey( key ) ) {
			obj = indexByNameIdx.get( key );
		}
		else {
			IInterNetMinorVersion rec = schema.getInterNetBackingStore().getTableMinorVersion().readDerivedByNameIdx( null,
				MajorVersionId,
				Name );
			if( rec != null ) {
				obj = schema.getMinorVersionTableObj().newInstance();
				obj.setRec( rec );
				obj.setPKey( rec.getPKey() );
				obj = (IInterNetMinorVersionObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IInterNetMinorVersionObj readCachedMinorVersionByIdIdx( ICFKeyHash384 Id )
	{
		IInterNetMinorVersionObj obj = null;
		obj = readCachedMinorVersion( Id );
		return( obj );
	}

	@Override
	public List<IInterNetMinorVersionObj> readCachedMinorVersionByTenantIdx( ICFKeyHash384 TenantId )
	{
		final String S_ProcName = "readCachedMinorVersionByTenantIdx";
		IInterNetMinorVersionByTenantIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactoryMinorVersion().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		ArrayList<IInterNetMinorVersionObj> arrayList = new ArrayList<IInterNetMinorVersionObj>();
		if( indexByTenantIdx != null ) {
			Map<$implCommaIJavaOptAtomType$, IInterNetMinorVersionObj> dict;
			if( indexByTenantIdx.containsKey( key ) ) {
				dict = indexByTenantIdx.get( key );
				int len = dict.size();
				IInterNetMinorVersionObj arr[] = new IInterNetMinorVersionObj[len];
				Iterator<IInterNetMinorVersionObj> valIter = dict.values().iterator();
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
			IInterNetMinorVersionObj obj;
			Iterator<IInterNetMinorVersionObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IInterNetMinorVersionObj> cmp = new Comparator<IInterNetMinorVersionObj>() {
			@Override
			public int compare( IInterNetMinorVersionObj lhs, IInterNetMinorVersionObj rhs ) {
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
	public List<IInterNetMinorVersionObj> readCachedMinorVersionByMajorVerIdx( ICFKeyHash384 MajorVersionId )
	{
		final String S_ProcName = "readCachedMinorVersionByMajorVerIdx";
		IInterNetMinorVersionByMajorVerIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactoryMinorVersion().newByMajorVerIdxKey();
		key.setRequiredMajorVersionId( MajorVersionId );
		ArrayList<IInterNetMinorVersionObj> arrayList = new ArrayList<IInterNetMinorVersionObj>();
		if( indexByMajorVerIdx != null ) {
			Map<$implCommaIJavaOptAtomType$, IInterNetMinorVersionObj> dict;
			if( indexByMajorVerIdx.containsKey( key ) ) {
				dict = indexByMajorVerIdx.get( key );
				int len = dict.size();
				IInterNetMinorVersionObj arr[] = new IInterNetMinorVersionObj[len];
				Iterator<IInterNetMinorVersionObj> valIter = dict.values().iterator();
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
			IInterNetMinorVersionObj obj;
			Iterator<IInterNetMinorVersionObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IInterNetMinorVersionObj> cmp = new Comparator<IInterNetMinorVersionObj>() {
			@Override
			public int compare( IInterNetMinorVersionObj lhs, IInterNetMinorVersionObj rhs ) {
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
	public IInterNetMinorVersionObj readCachedMinorVersionByNameIdx( ICFKeyHash384 MajorVersionId,
		String Name )
	{
		IInterNetMinorVersionObj obj = null;
		IInterNetMinorVersionByNameIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactoryMinorVersion().newByNameIdxKey();
		key.setRequiredMajorVersionId( MajorVersionId );
		key.setRequiredName( Name );
		if( indexByNameIdx != null ) {
			if( indexByNameIdx.containsKey( key ) ) {
				obj = indexByNameIdx.get( key );
			}
			else {
				Iterator<IInterNetMinorVersionObj> valIter = members.values().iterator();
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
			Iterator<IInterNetMinorVersionObj> valIter = members.values().iterator();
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
	public void deepDisposeMinorVersionByIdIdx( ICFKeyHash384 Id )
	{
		IInterNetMinorVersionObj obj = readCachedMinorVersionByIdIdx( Id );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public void deepDisposeMinorVersionByTenantIdx( ICFKeyHash384 TenantId )
	{
		final String S_ProcName = "deepDisposeMinorVersionByTenantIdx";
		IInterNetMinorVersionObj obj;
		List<IInterNetMinorVersionObj> arrayList = readCachedMinorVersionByTenantIdx( TenantId );
		if( arrayList != null )  {
			Iterator<IInterNetMinorVersionObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeMinorVersionByMajorVerIdx( ICFKeyHash384 MajorVersionId )
	{
		final String S_ProcName = "deepDisposeMinorVersionByMajorVerIdx";
		IInterNetMinorVersionObj obj;
		List<IInterNetMinorVersionObj> arrayList = readCachedMinorVersionByMajorVerIdx( MajorVersionId );
		if( arrayList != null )  {
			Iterator<IInterNetMinorVersionObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeMinorVersionByNameIdx( ICFKeyHash384 MajorVersionId,
		String Name )
	{
		IInterNetMinorVersionObj obj = readCachedMinorVersionByNameIdx( MajorVersionId,
				Name );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public IInterNetMinorVersionObj updateMinorVersion( IInterNetMinorVersionObj Obj ) {
		IInterNetMinorVersionObj obj = Obj;
		schema.getInterNetBackingStore().getTableMinorVersion().updateMinorVersion( null,
			Obj.getMinorVersionRec() );
		obj = (IInterNetMinorVersionObj)Obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public void deleteMinorVersion( IInterNetMinorVersionObj Obj ) {
		IInterNetMinorVersionObj obj = Obj;
		schema.getInterNetBackingStore().getTableMinorVersion().deleteMinorVersion( null,
			obj.getMinorVersionRec() );
		Obj.forget();
	}

	@Override
	public void deleteMinorVersionByIdIdx( ICFKeyHash384 Id )
	{
		IInterNetMinorVersionObj obj = readMinorVersion(Id);
		if( obj != null ) {
			IInterNetMinorVersionEditObj editObj = (IInterNetMinorVersionEditObj)obj.getEdit();
			boolean editStarted;
			if( editObj == null ) {
				editObj = (IInterNetMinorVersionEditObj)obj.beginEdit();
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
		deepDisposeMinorVersionByIdIdx( Id );
	}

	@Override
	public void deleteMinorVersionByTenantIdx( ICFKeyHash384 TenantId )
	{
		IInterNetMinorVersionByTenantIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactoryMinorVersion().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		if( indexByTenantIdx == null ) {
			indexByTenantIdx = new HashMap< IInterNetMinorVersionByTenantIdxKey,
				Map< $implCommaIJavaOptAtomType$, IInterNetMinorVersionObj > >();
		}
		if( indexByTenantIdx.containsKey( key ) ) {
			Map<$implCommaIJavaOptAtomType$, IInterNetMinorVersionObj> dict = indexByTenantIdx.get( key );
			schema.getInterNetBackingStore().getTableMinorVersion().deleteMinorVersionByTenantIdx( null,
				TenantId );
			Iterator<IInterNetMinorVersionObj> iter = dict.values().iterator();
			IInterNetMinorVersionObj obj;
			List<IInterNetMinorVersionObj> toForget = new LinkedList<IInterNetMinorVersionObj>();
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
			schema.getInterNetBackingStore().getTableMinorVersion().deleteMinorVersionByTenantIdx( null,
				TenantId );
		}
		deepDisposeMinorVersionByTenantIdx( TenantId );
	}

	@Override
	public void deleteMinorVersionByMajorVerIdx( ICFKeyHash384 MajorVersionId )
	{
		IInterNetMinorVersionByMajorVerIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactoryMinorVersion().newByMajorVerIdxKey();
		key.setRequiredMajorVersionId( MajorVersionId );
		if( indexByMajorVerIdx == null ) {
			indexByMajorVerIdx = new HashMap< IInterNetMinorVersionByMajorVerIdxKey,
				Map< $implCommaIJavaOptAtomType$, IInterNetMinorVersionObj > >();
		}
		if( indexByMajorVerIdx.containsKey( key ) ) {
			Map<$implCommaIJavaOptAtomType$, IInterNetMinorVersionObj> dict = indexByMajorVerIdx.get( key );
			schema.getInterNetBackingStore().getTableMinorVersion().deleteMinorVersionByMajorVerIdx( null,
				MajorVersionId );
			Iterator<IInterNetMinorVersionObj> iter = dict.values().iterator();
			IInterNetMinorVersionObj obj;
			List<IInterNetMinorVersionObj> toForget = new LinkedList<IInterNetMinorVersionObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByMajorVerIdx.remove( key );
		}
		else {
			schema.getInterNetBackingStore().getTableMinorVersion().deleteMinorVersionByMajorVerIdx( null,
				MajorVersionId );
		}
		deepDisposeMinorVersionByMajorVerIdx( MajorVersionId );
	}

	@Override
	public void deleteMinorVersionByNameIdx( ICFKeyHash384 MajorVersionId,
		String Name )
	{
		if( indexByNameIdx == null ) {
			indexByNameIdx = new HashMap< IInterNetMinorVersionByNameIdxKey,
				IInterNetMinorVersionObj >();
		}
		IInterNetMinorVersionByNameIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactoryMinorVersion().newByNameIdxKey();
		key.setRequiredMajorVersionId( MajorVersionId );
		key.setRequiredName( Name );
		IInterNetMinorVersionObj obj = null;
		if( indexByNameIdx.containsKey( key ) ) {
			obj = indexByNameIdx.get( key );
			schema.getInterNetBackingStore().getTableMinorVersion().deleteMinorVersionByNameIdx( null,
				MajorVersionId,
				Name );
			obj.forget();
		}
		else {
			schema.getInterNetBackingStore().getTableMinorVersion().deleteMinorVersionByNameIdx( null,
				MajorVersionId,
				Name );
		}
		deepDisposeMinorVersionByNameIdx( MajorVersionId,
				Name );
	}
}
