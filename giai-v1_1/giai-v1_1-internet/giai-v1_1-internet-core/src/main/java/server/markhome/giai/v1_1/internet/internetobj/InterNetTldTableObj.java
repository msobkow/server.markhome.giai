// Description: Java 25 Table Object implementation for Tld.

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

public class InterNetTldTableObj
	implements IInterNetTldTableObj
{
	protected IMovMemSysSchemaObj schema;
	protected static int runtimeClassCode = IInterNetTld.CLASS_CODE;
	protected static final int backingClassCode = IInterNetTld.CLASS_CODE;
	private Map<$implCommaIJavaOptAtomType$, IInterNetTldObj> members;
	private Map<$implCommaIJavaOptAtomType$, IInterNetTldObj> allTld;
	private Map< IInterNetTldByTenantIdxKey,
		Map<$implCommaIJavaOptAtomType$, IInterNetTldObj > > indexByTenantIdx;
	private Map< IInterNetTldByNameIdxKey,
		IInterNetTldObj > indexByNameIdx;
	public static String TABLE_NAME = "Tld";
	public static String TABLE_DBNAME = "tlddef";

	public InterNetTldTableObj() {
		schema = null;
		members = new HashMap<$implCommaIJavaOptAtomType$, IInterNetTldObj>();
		allTld = null;
		indexByTenantIdx = null;
		indexByNameIdx = null;
	}

	public InterNetTldTableObj( IInterNetSchemaObj argSchema ) {
		schema = (IMovMemSysSchemaObj)argSchema;
		members = new HashMap<$implCommaIJavaOptAtomType$, IInterNetTldObj>();
		allTld = null;
		indexByTenantIdx = null;
		indexByNameIdx = null;
	}
	
	/**
	 *	Get class code always returns the runtime class code for the objects, which is not stable until the application is done initializing and registering its objects.
	 *
	 *	@return runtime classcode
	 */ 
	@Override
	public int getClassCode() {
		return InterNetTldTableObj.getRuntimeClassCode();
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
			throw new CFArgumentUnderflowException(InterNetTldTableObj.class, "setRuntimeClassCode", 1, "argNewClassCode", argNewClassCode, 1);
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
		allTld = null;
		indexByTenantIdx = null;
		indexByNameIdx = null;
		List<IInterNetTldObj> toForget = new LinkedList<IInterNetTldObj>();
		IInterNetTldObj cur = null;
		Iterator<IInterNetTldObj> iter = members.values().iterator();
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
	 *	InterNetTldObj.
	 */
	@Override
	public IInterNetTldObj newInstance() {
		IInterNetTldObj inst = new InterNetTldObj( schema );
		return( inst );
	}

	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	InterNetTldObj.
	 */
	@Override
	public IInterNetTldEditObj newEditInstance( IInterNetTldObj orig ) {
		IInterNetTldEditObj edit = new InterNetTldEditObj( orig );
		return( edit );
	}

	@Override
	public IInterNetTldObj constructByClassCode( int backingClassCode ) {
		IInterNetTldObj obj = null;
		if( backingClassCode == IInterNetTld.CLASS_CODE) {
			obj = ((IInterNetSchemaObj)schema).getTldTableObj().newInstance();
		}
		return( obj );
	}

	@Override
	public IInterNetTldObj realiseTld( IInterNetTldObj Obj ) {
		IInterNetTldObj obj = Obj;
		$implCommaIJavaOptAtomType$ pkey = obj.getPKey();
		IInterNetTldObj keepObj = null;
		if( members.containsKey( pkey ) && ( null != members.get( pkey ) ) ) {
			IInterNetTldObj existingObj = members.get( pkey );
			keepObj = existingObj;

			/*
			 *	We always rebind the data because if we're being called, some index has
			 *	been updated and is refreshing it's data, which may or may not have changed
			 */

			// Detach object from alternate and duplicate indexes, leave PKey alone

			if( indexByTenantIdx != null ) {
				IInterNetTldByTenantIdxKey keyTenantIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactoryTld().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<$implCommaIJavaOptAtomType$, IInterNetTldObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.remove( keepObj.getPKey() );
					if( mapTenantIdx.size() <= 0 ) {
						indexByTenantIdx.remove( keyTenantIdx );
					}
				}
			}

			if( indexByNameIdx != null ) {
				IInterNetTldByNameIdxKey keyNameIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactoryTld().newByNameIdxKey();
				keyNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByNameIdx.remove( keyNameIdx );
			}

			keepObj.setRec( Obj.getRec() );
			// Attach new object to alternate and duplicate indexes -- PKey stay stable

			if( indexByTenantIdx != null ) {
				IInterNetTldByTenantIdxKey keyTenantIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactoryTld().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<$implCommaIJavaOptAtomType$, IInterNetTldObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByNameIdx != null ) {
				IInterNetTldByNameIdxKey keyNameIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactoryTld().newByNameIdxKey();
				keyNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByNameIdx.put( keyNameIdx, keepObj );
			}

			if( allTld != null ) {
				allTld.put( keepObj.getPKey(), keepObj );
			}
		}
		else {
			keepObj = obj;
			keepObj.setIsNew( false );

			// Attach new object to PKey, all, alternate, and duplicate indexes
			members.put( keepObj.getPKey(), keepObj );
			if( allTld != null ) {
				allTld.put( keepObj.getPKey(), keepObj );
			}

			if( indexByTenantIdx != null ) {
				IInterNetTldByTenantIdxKey keyTenantIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactoryTld().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<$implCommaIJavaOptAtomType$, IInterNetTldObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByNameIdx != null ) {
				IInterNetTldByNameIdxKey keyNameIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactoryTld().newByNameIdxKey();
				keyNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByNameIdx.put( keyNameIdx, keepObj );
			}

		}
		return( keepObj );
	}

	@Override
	public IInterNetTldObj createTld( IInterNetTldObj Obj ) {
		IInterNetTldObj obj = Obj;
		IInterNetTld rec = obj.getTldRec();
		schema.getInterNetBackingStore().getTableTld().createTld(
			null,
			rec );
		obj.copyRecToPKey();
		obj = obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public IInterNetTldObj readTld( $implCommaIJavaOptAtomType$ pkey ) {
		return( readTld( pkey, false ) );
	}

	@Override
	public IInterNetTldObj readTld( $implCommaIJavaOptAtomType$ pkey, boolean forceRead ) {
		IInterNetTldObj obj = null;
		if( ( ! forceRead ) && members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		else {
			IInterNetTld readRec = schema.getInterNetBackingStore().getTableTld().readDerivedByIdIdx( null,
						pkey );
			if( readRec != null ) {
				obj = schema.getTldTableObj().newInstance();
				obj.setPKey( readRec.getPKey() );
				obj.setRec( readRec );
				obj = (IInterNetTldObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IInterNetTldObj readCachedTld( $implCommaIJavaOptAtomType$ pkey ) {
		IInterNetTldObj obj = null;
		if( members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		return( obj );
	}

	@Override
	public void reallyDeepDisposeTld( IInterNetTldObj obj )
	{
		final String S_ProcName = "InterNetTldTableObj.reallyDeepDisposeTld() ";
		String classCode;
		if( obj == null ) {
			return;
		}
		$implCommaIJavaOptAtomType$ pkey = obj.getPKey();
		IInterNetTldObj existing = readCachedTld( pkey );
		if( existing == null ) {
			return;
		}
		members.remove( pkey );
		IInterNetTldByTenantIdxKey keyTenantIdx = schema.getInterNetBackingStore().getInterNetFactory().getFactoryTld().newByTenantIdxKey();
		keyTenantIdx.setRequiredTenantId( existing.getRequiredTenantId() );

		IInterNetTldByNameIdxKey keyNameIdx = schema.getInterNetBackingStore().getInterNetFactory().getFactoryTld().newByNameIdxKey();
		keyNameIdx.setRequiredName( existing.getRequiredName() );


					schema.getTopDomainTableObj().deepDisposeTopDomainByTldIdx( existing.getRequiredId() );

		if( indexByTenantIdx != null ) {
			if( indexByTenantIdx.containsKey( keyTenantIdx ) ) {
				indexByTenantIdx.get( keyTenantIdx ).remove( pkey );
				if( indexByTenantIdx.get( keyTenantIdx ).size() <= 0 ) {
					indexByTenantIdx.remove( keyTenantIdx );
				}
			}
		}

		if( indexByNameIdx != null ) {
			indexByNameIdx.remove( keyNameIdx );
		}


	}
	@Override
	public void deepDisposeTld( $implCommaIJavaOptAtomType$ pkey ) {
		IInterNetTldObj obj = readCachedTld( pkey );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public IInterNetTldObj lockTld( $implCommaIJavaOptAtomType$ pkey ) {
		IInterNetTldObj locked = null;
		IInterNetTld lockRec = schema.getInterNetBackingStore().getTableTld().lockDerived( null, pkey );
		if( lockRec != null ) {
				locked = schema.getTldTableObj().newInstance();
			locked.setRec( lockRec );
			locked.setPKey( lockRec.getPKey() );
			locked = (IInterNetTldObj)locked.realise();
		}
		else {
			throw new CFCollisionDetectedException( getClass(), "lockTld", pkey );
		}
		return( locked );
	}

	@Override
	public List<IInterNetTldObj> readAllTld() {
		return( readAllTld( false ) );
	}

	@Override
	public List<IInterNetTldObj> readAllTld( boolean forceRead ) {
		final String S_ProcName = "readAllTld";
		if( ( allTld == null ) || forceRead ) {
			Map<$implCommaIJavaOptAtomType$, IInterNetTldObj> map = new HashMap<$implCommaIJavaOptAtomType$,IInterNetTldObj>();
			allTld = map;
			IInterNetTld[] recList = schema.getInterNetBackingStore().getTableTld().readAllDerived( null );
			IInterNetTld rec;
			IInterNetTldObj obj;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IInterNetTldObj realised = (IInterNetTldObj)obj.realise();
			}
		}
		int len = allTld.size();
		IInterNetTldObj arr[] = new IInterNetTldObj[len];
		Iterator<IInterNetTldObj> valIter = allTld.values().iterator();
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
		ArrayList<IInterNetTldObj> arrayList = new ArrayList<IInterNetTldObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IInterNetTldObj> cmp = new Comparator<IInterNetTldObj>() {
			@Override
			public int compare( IInterNetTldObj lhs, IInterNetTldObj rhs ) {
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
		List<IInterNetTldObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IInterNetTldObj> readCachedAllTld() {
		final String S_ProcName = "readCachedAllTld";
		ArrayList<IInterNetTldObj> arrayList = new ArrayList<IInterNetTldObj>();
		if( allTld != null ) {
			int len = allTld.size();
			IInterNetTldObj arr[] = new IInterNetTldObj[len];
			Iterator<IInterNetTldObj> valIter = allTld.values().iterator();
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
		Comparator<IInterNetTldObj> cmp = new Comparator<IInterNetTldObj>() {
			public int compare( IInterNetTldObj lhs, IInterNetTldObj rhs ) {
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
	public IInterNetTldObj readTldByIdIdx( ICFKeyHash384 Id )
	{
		return( readTldByIdIdx( Id,
			false ) );
	}

	@Override
	public IInterNetTldObj readTldByIdIdx( ICFKeyHash384 Id, boolean forceRead )
	{
		IInterNetTldObj obj = readTld( Id, forceRead );
		return( obj );
	}

	@Override
	public List<IInterNetTldObj> readTldByTenantIdx( ICFKeyHash384 TenantId )
	{
		return( readTldByTenantIdx( TenantId,
			false ) );
	}

	@Override
	public List<IInterNetTldObj> readTldByTenantIdx( ICFKeyHash384 TenantId,
		boolean forceRead )
	{
		final String S_ProcName = "readTldByTenantIdx";
		IInterNetTldByTenantIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactoryTld().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		Map<$implCommaIJavaOptAtomType$, IInterNetTldObj> dict;
		if( indexByTenantIdx == null ) {
			indexByTenantIdx = new HashMap< IInterNetTldByTenantIdxKey,
				Map< $implCommaIJavaOptAtomType$, IInterNetTldObj > >();
		}
		if( ( ! forceRead ) && indexByTenantIdx.containsKey( key ) ) {
			dict = indexByTenantIdx.get( key );
		}
		else {
			dict = new HashMap<$implCommaIJavaOptAtomType$, IInterNetTldObj>();
			IInterNetTldObj obj;
			IInterNetTld[] recList = schema.getInterNetBackingStore().getTableTld().readDerivedByTenantIdx( null,
				TenantId );
			IInterNetTld rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = schema.getTldTableObj().newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IInterNetTldObj realised = (IInterNetTldObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByTenantIdx.put( key, dict );
		}
		int len = dict.size();
		IInterNetTldObj arr[] = new IInterNetTldObj[len];
		Iterator<IInterNetTldObj> valIter = dict.values().iterator();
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
		ArrayList<IInterNetTldObj> arrayList = new ArrayList<IInterNetTldObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IInterNetTldObj> cmp = new Comparator<IInterNetTldObj>() {
			@Override
			public int compare( IInterNetTldObj lhs, IInterNetTldObj rhs ) {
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
		List<IInterNetTldObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public IInterNetTldObj readTldByNameIdx( String Name )
	{
		return( readTldByNameIdx( Name,
			false ) );
	}

	@Override
	public IInterNetTldObj readTldByNameIdx( String Name, boolean forceRead )
	{
		if( indexByNameIdx == null ) {
			indexByNameIdx = new HashMap< IInterNetTldByNameIdxKey,
				IInterNetTldObj >();
		}
		IInterNetTldByNameIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactoryTld().newByNameIdxKey();
		key.setRequiredName( Name );
		IInterNetTldObj obj = null;
		if( ( ! forceRead ) && indexByNameIdx.containsKey( key ) ) {
			obj = indexByNameIdx.get( key );
		}
		else {
			IInterNetTld rec = schema.getInterNetBackingStore().getTableTld().readDerivedByNameIdx( null,
				Name );
			if( rec != null ) {
				obj = schema.getTldTableObj().newInstance();
				obj.setRec( rec );
				obj.setPKey( rec.getPKey() );
				obj = (IInterNetTldObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IInterNetTldObj readCachedTldByIdIdx( ICFKeyHash384 Id )
	{
		IInterNetTldObj obj = null;
		obj = readCachedTld( Id );
		return( obj );
	}

	@Override
	public List<IInterNetTldObj> readCachedTldByTenantIdx( ICFKeyHash384 TenantId )
	{
		final String S_ProcName = "readCachedTldByTenantIdx";
		IInterNetTldByTenantIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactoryTld().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		ArrayList<IInterNetTldObj> arrayList = new ArrayList<IInterNetTldObj>();
		if( indexByTenantIdx != null ) {
			Map<$implCommaIJavaOptAtomType$, IInterNetTldObj> dict;
			if( indexByTenantIdx.containsKey( key ) ) {
				dict = indexByTenantIdx.get( key );
				int len = dict.size();
				IInterNetTldObj arr[] = new IInterNetTldObj[len];
				Iterator<IInterNetTldObj> valIter = dict.values().iterator();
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
			IInterNetTldObj obj;
			Iterator<IInterNetTldObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IInterNetTldObj> cmp = new Comparator<IInterNetTldObj>() {
			@Override
			public int compare( IInterNetTldObj lhs, IInterNetTldObj rhs ) {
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
	public IInterNetTldObj readCachedTldByNameIdx( String Name )
	{
		IInterNetTldObj obj = null;
		IInterNetTldByNameIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactoryTld().newByNameIdxKey();
		key.setRequiredName( Name );
		if( indexByNameIdx != null ) {
			if( indexByNameIdx.containsKey( key ) ) {
				obj = indexByNameIdx.get( key );
			}
			else {
				Iterator<IInterNetTldObj> valIter = members.values().iterator();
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
			Iterator<IInterNetTldObj> valIter = members.values().iterator();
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
	public void deepDisposeTldByIdIdx( ICFKeyHash384 Id )
	{
		IInterNetTldObj obj = readCachedTldByIdIdx( Id );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public void deepDisposeTldByTenantIdx( ICFKeyHash384 TenantId )
	{
		final String S_ProcName = "deepDisposeTldByTenantIdx";
		IInterNetTldObj obj;
		List<IInterNetTldObj> arrayList = readCachedTldByTenantIdx( TenantId );
		if( arrayList != null )  {
			Iterator<IInterNetTldObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeTldByNameIdx( String Name )
	{
		IInterNetTldObj obj = readCachedTldByNameIdx( Name );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public IInterNetTldObj updateTld( IInterNetTldObj Obj ) {
		IInterNetTldObj obj = Obj;
		schema.getInterNetBackingStore().getTableTld().updateTld( null,
			Obj.getTldRec() );
		obj = (IInterNetTldObj)Obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public void deleteTld( IInterNetTldObj Obj ) {
		IInterNetTldObj obj = Obj;
		schema.getInterNetBackingStore().getTableTld().deleteTld( null,
			obj.getTldRec() );
		Obj.forget();
	}

	@Override
	public void deleteTldByIdIdx( ICFKeyHash384 Id )
	{
		IInterNetTldObj obj = readTld(Id);
		if( obj != null ) {
			IInterNetTldEditObj editObj = (IInterNetTldEditObj)obj.getEdit();
			boolean editStarted;
			if( editObj == null ) {
				editObj = (IInterNetTldEditObj)obj.beginEdit();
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
		deepDisposeTldByIdIdx( Id );
	}

	@Override
	public void deleteTldByTenantIdx( ICFKeyHash384 TenantId )
	{
		IInterNetTldByTenantIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactoryTld().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		if( indexByTenantIdx == null ) {
			indexByTenantIdx = new HashMap< IInterNetTldByTenantIdxKey,
				Map< $implCommaIJavaOptAtomType$, IInterNetTldObj > >();
		}
		if( indexByTenantIdx.containsKey( key ) ) {
			Map<$implCommaIJavaOptAtomType$, IInterNetTldObj> dict = indexByTenantIdx.get( key );
			schema.getInterNetBackingStore().getTableTld().deleteTldByTenantIdx( null,
				TenantId );
			Iterator<IInterNetTldObj> iter = dict.values().iterator();
			IInterNetTldObj obj;
			List<IInterNetTldObj> toForget = new LinkedList<IInterNetTldObj>();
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
			schema.getInterNetBackingStore().getTableTld().deleteTldByTenantIdx( null,
				TenantId );
		}
		deepDisposeTldByTenantIdx( TenantId );
	}

	@Override
	public void deleteTldByNameIdx( String Name )
	{
		if( indexByNameIdx == null ) {
			indexByNameIdx = new HashMap< IInterNetTldByNameIdxKey,
				IInterNetTldObj >();
		}
		IInterNetTldByNameIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactoryTld().newByNameIdxKey();
		key.setRequiredName( Name );
		IInterNetTldObj obj = null;
		if( indexByNameIdx.containsKey( key ) ) {
			obj = indexByNameIdx.get( key );
			schema.getInterNetBackingStore().getTableTld().deleteTldByNameIdx( null,
				Name );
			obj.forget();
		}
		else {
			schema.getInterNetBackingStore().getTableTld().deleteTldByNameIdx( null,
				Name );
		}
		deepDisposeTldByNameIdx( Name );
	}
}
