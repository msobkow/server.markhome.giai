// Description: Java 25 Table Object implementation for SecUserPassword.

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

package server.markhome.giai.v1_1.secure.secureobj;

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
import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.secure.secureprot.*;
import server.markhome.giai.v1_1.secure.secure.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.secure.secureprotobj.*;

public class SecureSecUserPasswordTableObj
	implements ISecureSecUserPasswordTableObj
{
	protected IMovMemSysSchemaObj schema;
	protected static int runtimeClassCode = ISecureSecUserPassword.CLASS_CODE;
	protected static final int backingClassCode = ISecureSecUserPassword.CLASS_CODE;
	private Map<$implCommaIJavaOptAtomType$, ISecureSecUserPasswordObj> members;
	private Map<$implCommaIJavaOptAtomType$, ISecureSecUserPasswordObj> allSecUserPassword;
	private Map< ISecureSecUserPasswordBySetStampIdxKey,
		Map<$implCommaIJavaOptAtomType$, ISecureSecUserPasswordObj > > indexBySetStampIdx;
	public static String TABLE_NAME = "SecUserPassword";
	public static String TABLE_DBNAME = "secuserpw";

	public SecureSecUserPasswordTableObj() {
		schema = null;
		members = new HashMap<$implCommaIJavaOptAtomType$, ISecureSecUserPasswordObj>();
		allSecUserPassword = null;
		indexBySetStampIdx = null;
	}

	public SecureSecUserPasswordTableObj( ISecureSchemaObj argSchema ) {
		schema = (IMovMemSysSchemaObj)argSchema;
		members = new HashMap<$implCommaIJavaOptAtomType$, ISecureSecUserPasswordObj>();
		allSecUserPassword = null;
		indexBySetStampIdx = null;
	}
	
	/**
	 *	Get class code always returns the runtime class code for the objects, which is not stable until the application is done initializing and registering its objects.
	 *
	 *	@return runtime classcode
	 */ 
	@Override
	public int getClassCode() {
		return SecureSecUserPasswordTableObj.getRuntimeClassCode();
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
			throw new CFArgumentUnderflowException(SecureSecUserPasswordTableObj.class, "setRuntimeClassCode", 1, "argNewClassCode", argNewClassCode, 1);
		}
		runtimeClassCode = argNewClassCode;
	}

	@Override
	public ISecureSchemaObj getSchema() {
		return( schema );
	}

	@Override
	public void setSchema( ISecureSchemaObj value ) {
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
		return( null );
	}


	@Override
	public void minimizeMemory() {
		allSecUserPassword = null;
		indexBySetStampIdx = null;
		List<ISecureSecUserPasswordObj> toForget = new LinkedList<ISecureSecUserPasswordObj>();
		ISecureSecUserPasswordObj cur = null;
		Iterator<ISecureSecUserPasswordObj> iter = members.values().iterator();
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
	 *	SecureSecUserPasswordObj.
	 */
	@Override
	public ISecureSecUserPasswordObj newInstance() {
		ISecureSecUserPasswordObj inst = new SecureSecUserPasswordObj( schema );
		return( inst );
	}

	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	SecureSecUserPasswordObj.
	 */
	@Override
	public ISecureSecUserPasswordEditObj newEditInstance( ISecureSecUserPasswordObj orig ) {
		ISecureSecUserPasswordEditObj edit = new SecureSecUserPasswordEditObj( orig );
		return( edit );
	}

	@Override
	public ISecureSecUserPasswordObj constructByClassCode( int backingClassCode ) {
		ISecureSecUserPasswordObj obj = null;
		if( backingClassCode == ISecureSecUserPassword.CLASS_CODE) {
			obj = ((ISecureSchemaObj)schema).getSecUserPasswordTableObj().newInstance();
		}
		return( obj );
	}

	@Override
	public ISecureSecUserPasswordObj realiseSecUserPassword( ISecureSecUserPasswordObj Obj ) {
		ISecureSecUserPasswordObj obj = Obj;
		$implCommaIJavaOptAtomType$ pkey = obj.getPKey();
		ISecureSecUserPasswordObj keepObj = null;
		if( members.containsKey( pkey ) && ( null != members.get( pkey ) ) ) {
			ISecureSecUserPasswordObj existingObj = members.get( pkey );
			keepObj = existingObj;

			/*
			 *	We always rebind the data because if we're being called, some index has
			 *	been updated and is refreshing it's data, which may or may not have changed
			 */

			// Detach object from alternate and duplicate indexes, leave PKey alone

			if( indexBySetStampIdx != null ) {
				ISecureSecUserPasswordBySetStampIdxKey keySetStampIdx =
					schema.getSecureBackingStore().getSecureFactory().getFactorySecUserPassword().newBySetStampIdxKey();
				keySetStampIdx.setRequiredPWSetStamp( keepObj.getRequiredPWSetStamp() );
				Map<$implCommaIJavaOptAtomType$, ISecureSecUserPasswordObj > mapSetStampIdx = indexBySetStampIdx.get( keySetStampIdx );
				if( mapSetStampIdx != null ) {
					mapSetStampIdx.remove( keepObj.getPKey() );
					if( mapSetStampIdx.size() <= 0 ) {
						indexBySetStampIdx.remove( keySetStampIdx );
					}
				}
			}

			keepObj.setRec( Obj.getRec() );
			// Attach new object to alternate and duplicate indexes -- PKey stay stable

			if( indexBySetStampIdx != null ) {
				ISecureSecUserPasswordBySetStampIdxKey keySetStampIdx =
					schema.getSecureBackingStore().getSecureFactory().getFactorySecUserPassword().newBySetStampIdxKey();
				keySetStampIdx.setRequiredPWSetStamp( keepObj.getRequiredPWSetStamp() );
				Map<$implCommaIJavaOptAtomType$, ISecureSecUserPasswordObj > mapSetStampIdx = indexBySetStampIdx.get( keySetStampIdx );
				if( mapSetStampIdx != null ) {
					mapSetStampIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( allSecUserPassword != null ) {
				allSecUserPassword.put( keepObj.getPKey(), keepObj );
			}
		}
		else {
			keepObj = obj;
			keepObj.setIsNew( false );

			// Attach new object to PKey, all, alternate, and duplicate indexes
			members.put( keepObj.getPKey(), keepObj );
			if( allSecUserPassword != null ) {
				allSecUserPassword.put( keepObj.getPKey(), keepObj );
			}

			if( indexBySetStampIdx != null ) {
				ISecureSecUserPasswordBySetStampIdxKey keySetStampIdx =
					schema.getSecureBackingStore().getSecureFactory().getFactorySecUserPassword().newBySetStampIdxKey();
				keySetStampIdx.setRequiredPWSetStamp( keepObj.getRequiredPWSetStamp() );
				Map<$implCommaIJavaOptAtomType$, ISecureSecUserPasswordObj > mapSetStampIdx = indexBySetStampIdx.get( keySetStampIdx );
				if( mapSetStampIdx != null ) {
					mapSetStampIdx.put( keepObj.getPKey(), keepObj );
				}
			}

		}
		return( keepObj );
	}

	@Override
	public ISecureSecUserPasswordObj createSecUserPassword( ISecureSecUserPasswordObj Obj ) {
		ISecureSecUserPasswordObj obj = Obj;
		ISecureSecUserPassword rec = obj.getSecUserPasswordRec();
		schema.getSecureBackingStore().getTableSecUserPassword().createSecUserPassword(
			null,
			rec );
		obj.copyRecToPKey();
		obj = obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public ISecureSecUserPasswordObj readSecUserPassword( $implCommaIJavaOptAtomType$ pkey ) {
		return( readSecUserPassword( pkey, false ) );
	}

	@Override
	public ISecureSecUserPasswordObj readSecUserPassword( $implCommaIJavaOptAtomType$ pkey, boolean forceRead ) {
		ISecureSecUserPasswordObj obj = null;
		if( ( ! forceRead ) && members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		else {
			ISecureSecUserPassword readRec = schema.getSecureBackingStore().getTableSecUserPassword().readDerivedByIdIdx( null,
						pkey );
			if( readRec != null ) {
				obj = schema.getSecUserPasswordTableObj().newInstance();
				obj.setPKey( readRec.getPKey() );
				obj.setRec( readRec );
				obj = (ISecureSecUserPasswordObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public ISecureSecUserPasswordObj readCachedSecUserPassword( $implCommaIJavaOptAtomType$ pkey ) {
		ISecureSecUserPasswordObj obj = null;
		if( members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		return( obj );
	}

	@Override
	public void reallyDeepDisposeSecUserPassword( ISecureSecUserPasswordObj obj )
	{
		final String S_ProcName = "SecureSecUserPasswordTableObj.reallyDeepDisposeSecUserPassword() ";
		String classCode;
		if( obj == null ) {
			return;
		}
		$implCommaIJavaOptAtomType$ pkey = obj.getPKey();
		ISecureSecUserPasswordObj existing = readCachedSecUserPassword( pkey );
		if( existing == null ) {
			return;
		}
		members.remove( pkey );
		ISecureSecUserPasswordBySetStampIdxKey keySetStampIdx = schema.getSecureBackingStore().getSecureFactory().getFactorySecUserPassword().newBySetStampIdxKey();
		keySetStampIdx.setRequiredPWSetStamp( existing.getRequiredPWSetStamp() );



		if( indexBySetStampIdx != null ) {
			if( indexBySetStampIdx.containsKey( keySetStampIdx ) ) {
				indexBySetStampIdx.get( keySetStampIdx ).remove( pkey );
				if( indexBySetStampIdx.get( keySetStampIdx ).size() <= 0 ) {
					indexBySetStampIdx.remove( keySetStampIdx );
				}
			}
		}


	}
	@Override
	public void deepDisposeSecUserPassword( $implCommaIJavaOptAtomType$ pkey ) {
		ISecureSecUserPasswordObj obj = readCachedSecUserPassword( pkey );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public ISecureSecUserPasswordObj lockSecUserPassword( $implCommaIJavaOptAtomType$ pkey ) {
		ISecureSecUserPasswordObj locked = null;
		ISecureSecUserPassword lockRec = schema.getSecureBackingStore().getTableSecUserPassword().lockDerived( null, pkey );
		if( lockRec != null ) {
				locked = schema.getSecUserPasswordTableObj().newInstance();
			locked.setRec( lockRec );
			locked.setPKey( lockRec.getPKey() );
			locked = (ISecureSecUserPasswordObj)locked.realise();
		}
		else {
			throw new CFCollisionDetectedException( getClass(), "lockSecUserPassword", pkey );
		}
		return( locked );
	}

	@Override
	public List<ISecureSecUserPasswordObj> readAllSecUserPassword() {
		return( readAllSecUserPassword( false ) );
	}

	@Override
	public List<ISecureSecUserPasswordObj> readAllSecUserPassword( boolean forceRead ) {
		final String S_ProcName = "readAllSecUserPassword";
		if( ( allSecUserPassword == null ) || forceRead ) {
			Map<$implCommaIJavaOptAtomType$, ISecureSecUserPasswordObj> map = new HashMap<$implCommaIJavaOptAtomType$,ISecureSecUserPasswordObj>();
			allSecUserPassword = map;
			ISecureSecUserPassword[] recList = schema.getSecureBackingStore().getTableSecUserPassword().readAllDerived( null );
			ISecureSecUserPassword rec;
			ISecureSecUserPasswordObj obj;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				ISecureSecUserPasswordObj realised = (ISecureSecUserPasswordObj)obj.realise();
			}
		}
		int len = allSecUserPassword.size();
		ISecureSecUserPasswordObj arr[] = new ISecureSecUserPasswordObj[len];
		Iterator<ISecureSecUserPasswordObj> valIter = allSecUserPassword.values().iterator();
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
		ArrayList<ISecureSecUserPasswordObj> arrayList = new ArrayList<ISecureSecUserPasswordObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<ISecureSecUserPasswordObj> cmp = new Comparator<ISecureSecUserPasswordObj>() {
			@Override
			public int compare( ISecureSecUserPasswordObj lhs, ISecureSecUserPasswordObj rhs ) {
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
		List<ISecureSecUserPasswordObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<ISecureSecUserPasswordObj> readCachedAllSecUserPassword() {
		final String S_ProcName = "readCachedAllSecUserPassword";
		ArrayList<ISecureSecUserPasswordObj> arrayList = new ArrayList<ISecureSecUserPasswordObj>();
		if( allSecUserPassword != null ) {
			int len = allSecUserPassword.size();
			ISecureSecUserPasswordObj arr[] = new ISecureSecUserPasswordObj[len];
			Iterator<ISecureSecUserPasswordObj> valIter = allSecUserPassword.values().iterator();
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
		Comparator<ISecureSecUserPasswordObj> cmp = new Comparator<ISecureSecUserPasswordObj>() {
			public int compare( ISecureSecUserPasswordObj lhs, ISecureSecUserPasswordObj rhs ) {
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
	public ISecureSecUserPasswordObj readSecUserPasswordByIdIdx( ICFKeyHash384 SecUserId )
	{
		return( readSecUserPasswordByIdIdx( SecUserId,
			false ) );
	}

	@Override
	public ISecureSecUserPasswordObj readSecUserPasswordByIdIdx( ICFKeyHash384 SecUserId, boolean forceRead )
	{
		ISecureSecUserPasswordObj obj = readSecUserPassword( SecUserId, forceRead );
		return( obj );
	}

	@Override
	public List<ISecureSecUserPasswordObj> readSecUserPasswordBySetStampIdx( LocalDateTime PWSetStamp )
	{
		return( readSecUserPasswordBySetStampIdx( PWSetStamp,
			false ) );
	}

	@Override
	public List<ISecureSecUserPasswordObj> readSecUserPasswordBySetStampIdx( LocalDateTime PWSetStamp,
		boolean forceRead )
	{
		final String S_ProcName = "readSecUserPasswordBySetStampIdx";
		ISecureSecUserPasswordBySetStampIdxKey key = schema.getSecureBackingStore().getSecureFactory().getFactorySecUserPassword().newBySetStampIdxKey();
		key.setRequiredPWSetStamp( PWSetStamp );
		Map<$implCommaIJavaOptAtomType$, ISecureSecUserPasswordObj> dict;
		if( indexBySetStampIdx == null ) {
			indexBySetStampIdx = new HashMap< ISecureSecUserPasswordBySetStampIdxKey,
				Map< $implCommaIJavaOptAtomType$, ISecureSecUserPasswordObj > >();
		}
		if( ( ! forceRead ) && indexBySetStampIdx.containsKey( key ) ) {
			dict = indexBySetStampIdx.get( key );
		}
		else {
			dict = new HashMap<$implCommaIJavaOptAtomType$, ISecureSecUserPasswordObj>();
			ISecureSecUserPasswordObj obj;
			ISecureSecUserPassword[] recList = schema.getSecureBackingStore().getTableSecUserPassword().readDerivedBySetStampIdx( null,
				PWSetStamp );
			ISecureSecUserPassword rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = schema.getSecUserPasswordTableObj().newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				ISecureSecUserPasswordObj realised = (ISecureSecUserPasswordObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexBySetStampIdx.put( key, dict );
		}
		int len = dict.size();
		ISecureSecUserPasswordObj arr[] = new ISecureSecUserPasswordObj[len];
		Iterator<ISecureSecUserPasswordObj> valIter = dict.values().iterator();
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
		ArrayList<ISecureSecUserPasswordObj> arrayList = new ArrayList<ISecureSecUserPasswordObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<ISecureSecUserPasswordObj> cmp = new Comparator<ISecureSecUserPasswordObj>() {
			@Override
			public int compare( ISecureSecUserPasswordObj lhs, ISecureSecUserPasswordObj rhs ) {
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
		List<ISecureSecUserPasswordObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public ISecureSecUserPasswordObj readCachedSecUserPasswordByIdIdx( ICFKeyHash384 SecUserId )
	{
		ISecureSecUserPasswordObj obj = null;
		obj = readCachedSecUserPassword( SecUserId );
		return( obj );
	}

	@Override
	public List<ISecureSecUserPasswordObj> readCachedSecUserPasswordBySetStampIdx( LocalDateTime PWSetStamp )
	{
		final String S_ProcName = "readCachedSecUserPasswordBySetStampIdx";
		ISecureSecUserPasswordBySetStampIdxKey key = schema.getSecureBackingStore().getSecureFactory().getFactorySecUserPassword().newBySetStampIdxKey();
		key.setRequiredPWSetStamp( PWSetStamp );
		ArrayList<ISecureSecUserPasswordObj> arrayList = new ArrayList<ISecureSecUserPasswordObj>();
		if( indexBySetStampIdx != null ) {
			Map<$implCommaIJavaOptAtomType$, ISecureSecUserPasswordObj> dict;
			if( indexBySetStampIdx.containsKey( key ) ) {
				dict = indexBySetStampIdx.get( key );
				int len = dict.size();
				ISecureSecUserPasswordObj arr[] = new ISecureSecUserPasswordObj[len];
				Iterator<ISecureSecUserPasswordObj> valIter = dict.values().iterator();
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
			ISecureSecUserPasswordObj obj;
			Iterator<ISecureSecUserPasswordObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<ISecureSecUserPasswordObj> cmp = new Comparator<ISecureSecUserPasswordObj>() {
			@Override
			public int compare( ISecureSecUserPasswordObj lhs, ISecureSecUserPasswordObj rhs ) {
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
	public void deepDisposeSecUserPasswordByIdIdx( ICFKeyHash384 SecUserId )
	{
		ISecureSecUserPasswordObj obj = readCachedSecUserPasswordByIdIdx( SecUserId );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public void deepDisposeSecUserPasswordBySetStampIdx( LocalDateTime PWSetStamp )
	{
		final String S_ProcName = "deepDisposeSecUserPasswordBySetStampIdx";
		ISecureSecUserPasswordObj obj;
		List<ISecureSecUserPasswordObj> arrayList = readCachedSecUserPasswordBySetStampIdx( PWSetStamp );
		if( arrayList != null )  {
			Iterator<ISecureSecUserPasswordObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public ISecureSecUserPasswordObj updateSecUserPassword( ISecureSecUserPasswordObj Obj ) {
		ISecureSecUserPasswordObj obj = Obj;
		schema.getSecureBackingStore().getTableSecUserPassword().updateSecUserPassword( null,
			Obj.getSecUserPasswordRec() );
		obj = (ISecureSecUserPasswordObj)Obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public void deleteSecUserPassword( ISecureSecUserPasswordObj Obj ) {
		ISecureSecUserPasswordObj obj = Obj;
		schema.getSecureBackingStore().getTableSecUserPassword().deleteSecUserPassword( null,
			obj.getSecUserPasswordRec() );
		Obj.forget();
	}

	@Override
	public void deleteSecUserPasswordByIdIdx( ICFKeyHash384 SecUserId )
	{
		ISecureSecUserPasswordObj obj = readSecUserPassword(SecUserId);
		if( obj != null ) {
			ISecureSecUserPasswordEditObj editObj = (ISecureSecUserPasswordEditObj)obj.getEdit();
			boolean editStarted;
			if( editObj == null ) {
				editObj = (ISecureSecUserPasswordEditObj)obj.beginEdit();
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
		deepDisposeSecUserPasswordByIdIdx( SecUserId );
	}

	@Override
	public void deleteSecUserPasswordBySetStampIdx( LocalDateTime PWSetStamp )
	{
		ISecureSecUserPasswordBySetStampIdxKey key = schema.getSecureBackingStore().getSecureFactory().getFactorySecUserPassword().newBySetStampIdxKey();
		key.setRequiredPWSetStamp( PWSetStamp );
		if( indexBySetStampIdx == null ) {
			indexBySetStampIdx = new HashMap< ISecureSecUserPasswordBySetStampIdxKey,
				Map< $implCommaIJavaOptAtomType$, ISecureSecUserPasswordObj > >();
		}
		if( indexBySetStampIdx.containsKey( key ) ) {
			Map<$implCommaIJavaOptAtomType$, ISecureSecUserPasswordObj> dict = indexBySetStampIdx.get( key );
			schema.getSecureBackingStore().getTableSecUserPassword().deleteSecUserPasswordBySetStampIdx( null,
				PWSetStamp );
			Iterator<ISecureSecUserPasswordObj> iter = dict.values().iterator();
			ISecureSecUserPasswordObj obj;
			List<ISecureSecUserPasswordObj> toForget = new LinkedList<ISecureSecUserPasswordObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexBySetStampIdx.remove( key );
		}
		else {
			schema.getSecureBackingStore().getTableSecUserPassword().deleteSecUserPasswordBySetStampIdx( null,
				PWSetStamp );
		}
		deepDisposeSecUserPasswordBySetStampIdx( PWSetStamp );
	}
}
