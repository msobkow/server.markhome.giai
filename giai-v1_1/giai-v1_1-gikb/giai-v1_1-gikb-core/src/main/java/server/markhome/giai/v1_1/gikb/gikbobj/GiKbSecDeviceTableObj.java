// Description: Java 25 Table Object implementation for SecDevice.

/*
 *	server.markhome.giai.GiKb
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	server.markhome.giai.gikb - Guided Intelligence Architecture Implementation v1.1.42 GiKB - Guided Intelligence Knowledge Base
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *	
 *	Licensed under the GNU General Public License, Version 3.0 or later with classpath exception, or under a Commercial License
 *	purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal
 *	requirements for your product and tool development plans, arrange payment using Canadian legal currency transfer facilities,
 *	and receive your customized Commercial License granting permission to extend and enhance the GNU GPL 3.0 or later licensed
 *	code base that comprises the Guided Intelligence Knowledge Base definition and implementation.
 *	
 *	In the event that you purchase a Commercial Development License, your License will be terminated if your organization distributes the application source
 *	code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or if you violate
 *	International or Canadian Legal Restrictions on Software Development and Deployment.
 *	
 *	In the event that you purchase a Commercial Distribution License, your License will be terminated if your oganization is rebranded, merged, or restructured.
 *	
 *	In the event that you purchase a Transferrable Commercial License, your License is only terminated if your organization develops or produces illegal software
 *	tools and technologies according to International Treaty Law, or Laws of the Country of Canada, in accordance with the legal restrictions on Canadian Application
 *	Source Code Development, Deployment, and Distribution.
 *	
 *	Any one of these Licenses comprises your organization's "License". You may not use these files nor derive variations of them except in compliance with the
 *	License or Commercial License applicable to the source code files in question.
 *	
 *	Samples of the Commercial License permission grants are available at the following URL.  You should also have received samples of the commercial licenses with
 *	this module of application code or configuration and driver data.
 *	
 *		https://msobkow.github.io/mark-stephen-sobkows-licenses/
 *		file:sample-giai-v1_1-ethical-development-license.txt
 *		file:sample-giai-v1_1-ethical-deployment-license.txt
 *		file:sample-giai-v1_1-ethical-distribution-license.txt
 *		file:sample-giai-v1_1-transferrable-ethical-license.txt
 *	
 *	but do not actually grant any permissions to your organization as they have not yet been negotiated for, paid for, or delivered to your organization; they are
 *	only examples of what permissions the Commercial Licenses grant.
 *	
 *	You may obtain a copy of the General Public License at:
 *	
 *		http://gnu.org/
 *	
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *	
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen Sobkow
 *	for a commercial license at mark.sobkow@gmail.com.
 *	
 *	SPDX-License-Identifier: GPL-3.0-or-later
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-development-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-deployment-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-distribution-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-transferrable-ethical-license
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

public class GiKbSecDeviceTableObj
	implements IGiKbSecDeviceTableObj
{
	protected IGiKbSchemaObj schema;
	protected static int runtimeClassCode = IGiKbSecDevice.CLASS_CODE;
	protected static final int backingClassCode = IGiKbSecDevice.CLASS_CODE;
	private Map<IGiKbSecDevicePKey, IGiKbSecDeviceObj> members;
	private Map<IGiKbSecDevicePKey, IGiKbSecDeviceObj> allSecDevice;
	private Map< IGiKbSecDeviceByNameIdxKey,
		IGiKbSecDeviceObj > indexByNameIdx;
	private Map< IGiKbSecDeviceByUserIdxKey,
		Map<IGiKbSecDevicePKey, IGiKbSecDeviceObj > > indexByUserIdx;
	public static String TABLE_NAME = "SecDevice";
	public static String TABLE_DBNAME = "secdev";

	public GiKbSecDeviceTableObj() {
		schema = null;
		members = new HashMap<IGiKbSecDevicePKey, IGiKbSecDeviceObj>();
		allSecDevice = null;
		indexByNameIdx = null;
		indexByUserIdx = null;
	}

	public GiKbSecDeviceTableObj( IGiKbSchemaObj argSchema ) {
		schema = (IGiKbSchemaObj)argSchema;
		members = new HashMap<IGiKbSecDevicePKey, IGiKbSecDeviceObj>();
		allSecDevice = null;
		indexByNameIdx = null;
		indexByUserIdx = null;
	}
	
	/**
	 *	Get class code always returns the runtime class code for the objects, which is not stable until the application is done initializing and registering its objects.
	 *
	 *	@return runtime classcode
	 */ 
	@Override
	public int getClassCode() {
		return GiKbSecDeviceTableObj.getRuntimeClassCode();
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
			throw new CFArgumentUnderflowException(GiKbSecDeviceTableObj.class, "setRuntimeClassCode", 1, "argNewClassCode", argNewClassCode, 1);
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
		allSecDevice = null;
		indexByNameIdx = null;
		indexByUserIdx = null;
		List<IGiKbSecDeviceObj> toForget = new LinkedList<IGiKbSecDeviceObj>();
		IGiKbSecDeviceObj cur = null;
		Iterator<IGiKbSecDeviceObj> iter = members.values().iterator();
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
	 *	GiKbSecDeviceObj.
	 */
	@Override
	public IGiKbSecDeviceObj newInstance() {
		IGiKbSecDeviceObj inst = new GiKbSecDeviceObj( schema );
		return( inst );
	}

	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	GiKbSecDeviceObj.
	 */
	@Override
	public IGiKbSecDeviceEditObj newEditInstance( IGiKbSecDeviceObj orig ) {
		IGiKbSecDeviceEditObj edit = new GiKbSecDeviceEditObj( orig );
		return( edit );
	}

	@Override
	public IGiKbSecDeviceObj constructByClassCode( int backingClassCode ) {
		IGiKbSecDeviceObj obj = null;
		if( backingClassCode == IGiKbSecDevice.CLASS_CODE) {
			obj = ((IGiKbSchemaObj)schema).getSecDeviceTableObj().newInstance();
		}
		return( obj );
	}

	@Override
	public IGiKbSecDeviceObj realiseSecDevice( IGiKbSecDeviceObj Obj ) {
		IGiKbSecDeviceObj obj = Obj;
		IGiKbSecDevicePKey pkey = obj.getPKey();
		IGiKbSecDeviceObj keepObj = null;
		if( members.containsKey( pkey ) && ( null != members.get( pkey ) ) ) {
			IGiKbSecDeviceObj existingObj = members.get( pkey );
			keepObj = existingObj;

			/*
			 *	We always rebind the data because if we're being called, some index has
			 *	been updated and is refreshing it's data, which may or may not have changed
			 */

			// Detach object from alternate and duplicate indexes, leave PKey alone

			if( indexByNameIdx != null ) {
				IGiKbSecDeviceByNameIdxKey keyNameIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecDevice().newByNameIdxKey();
				keyNameIdx.setRequiredSecUserId( keepObj.getRequiredSecUserId() );
				keyNameIdx.setRequiredDevName( keepObj.getRequiredDevName() );
				indexByNameIdx.remove( keyNameIdx );
			}

			if( indexByUserIdx != null ) {
				IGiKbSecDeviceByUserIdxKey keyUserIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecDevice().newByUserIdxKey();
				keyUserIdx.setRequiredSecUserId( keepObj.getRequiredSecUserId() );
				Map<IGiKbSecDevicePKey, IGiKbSecDeviceObj > mapUserIdx = indexByUserIdx.get( keyUserIdx );
				if( mapUserIdx != null ) {
					mapUserIdx.remove( keepObj.getPKey() );
					if( mapUserIdx.size() <= 0 ) {
						indexByUserIdx.remove( keyUserIdx );
					}
				}
			}

			keepObj.setRec( Obj.getRec() );
			// Attach new object to alternate and duplicate indexes -- PKey stay stable

			if( indexByNameIdx != null ) {
				IGiKbSecDeviceByNameIdxKey keyNameIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecDevice().newByNameIdxKey();
				keyNameIdx.setRequiredSecUserId( keepObj.getRequiredSecUserId() );
				keyNameIdx.setRequiredDevName( keepObj.getRequiredDevName() );
				indexByNameIdx.put( keyNameIdx, keepObj );
			}

			if( indexByUserIdx != null ) {
				IGiKbSecDeviceByUserIdxKey keyUserIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecDevice().newByUserIdxKey();
				keyUserIdx.setRequiredSecUserId( keepObj.getRequiredSecUserId() );
				Map<IGiKbSecDevicePKey, IGiKbSecDeviceObj > mapUserIdx = indexByUserIdx.get( keyUserIdx );
				if( mapUserIdx != null ) {
					mapUserIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( allSecDevice != null ) {
				allSecDevice.put( keepObj.getPKey(), keepObj );
			}
		}
		else {
			keepObj = obj;
			keepObj.setIsNew( false );

			// Attach new object to PKey, all, alternate, and duplicate indexes
			members.put( keepObj.getPKey(), keepObj );
			if( allSecDevice != null ) {
				allSecDevice.put( keepObj.getPKey(), keepObj );
			}

			if( indexByNameIdx != null ) {
				IGiKbSecDeviceByNameIdxKey keyNameIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecDevice().newByNameIdxKey();
				keyNameIdx.setRequiredSecUserId( keepObj.getRequiredSecUserId() );
				keyNameIdx.setRequiredDevName( keepObj.getRequiredDevName() );
				indexByNameIdx.put( keyNameIdx, keepObj );
			}

			if( indexByUserIdx != null ) {
				IGiKbSecDeviceByUserIdxKey keyUserIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecDevice().newByUserIdxKey();
				keyUserIdx.setRequiredSecUserId( keepObj.getRequiredSecUserId() );
				Map<IGiKbSecDevicePKey, IGiKbSecDeviceObj > mapUserIdx = indexByUserIdx.get( keyUserIdx );
				if( mapUserIdx != null ) {
					mapUserIdx.put( keepObj.getPKey(), keepObj );
				}
			}

		}
		return( keepObj );
	}

	@Override
	public IGiKbSecDeviceObj createSecDevice( IGiKbSecDeviceObj Obj ) {
		IGiKbSecDeviceObj obj = Obj;
		IGiKbSecDevice rec = obj.getSecDeviceRec();
		schema.getGiKbBackingStore().getTableSecDevice().createSecDevice(
			null,
			rec );
		obj.copyRecToPKey();
		obj = obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public IGiKbSecDeviceObj readSecDevice( IGiKbSecDevicePKey pkey ) {
		return( readSecDevice( pkey, false ) );
	}

	@Override
	public IGiKbSecDeviceObj readSecDevice( IGiKbSecDevicePKey pkey, boolean forceRead ) {
		IGiKbSecDeviceObj obj = null;
		if( ( ! forceRead ) && members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		else {
			IGiKbSecDevice readRec = schema.getGiKbBackingStore().getTableSecDevice().readDerivedByIdIdx( null,
						pkey.getRequiredSecUserId(),
						pkey.getRequiredDevName() );
			if( readRec != null ) {
				obj = schema.getSecDeviceTableObj().newInstance();
				obj.setPKey( readRec.getPKey() );
				obj.setRec( readRec );
				obj = (IGiKbSecDeviceObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IGiKbSecDeviceObj readSecDevice( UUID SecUserId,
		String DevName ) {
		return( readSecDevice( SecUserId,
			DevName, false ) );
	}

	@Override
	public IGiKbSecDeviceObj readSecDevice( UUID SecUserId,
		String DevName, boolean forceRead ) {
		IGiKbSecDeviceObj obj = null;
		IGiKbSecDevice readRec = schema.getGiKbBackingStore().getTableSecDevice().readDerivedByIdIdx( null,
			SecUserId,
			DevName );
		if( readRec != null ) {
				obj = schema.getSecDeviceTableObj().newInstance();
			obj.setPKey( readRec.getPKey() );
			obj.setRec( readRec );
			obj = (IGiKbSecDeviceObj)obj.realise();
		}
		return( obj );
	}

	@Override
	public IGiKbSecDeviceObj readCachedSecDevice( IGiKbSecDevicePKey pkey ) {
		IGiKbSecDeviceObj obj = null;
		if( members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		return( obj );
	}

	@Override
	public void reallyDeepDisposeSecDevice( IGiKbSecDeviceObj obj )
	{
		final String S_ProcName = "GiKbSecDeviceTableObj.reallyDeepDisposeSecDevice() ";
		String classCode;
		if( obj == null ) {
			return;
		}
		IGiKbSecDevicePKey pkey = obj.getPKey();
		IGiKbSecDeviceObj existing = readCachedSecDevice( pkey );
		if( existing == null ) {
			return;
		}
		members.remove( pkey );
		IGiKbSecDeviceByNameIdxKey keyNameIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecDevice().newByNameIdxKey();
		keyNameIdx.setRequiredSecUserId( existing.getRequiredSecUserId() );
		keyNameIdx.setRequiredDevName( existing.getRequiredDevName() );

		IGiKbSecDeviceByUserIdxKey keyUserIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecDevice().newByUserIdxKey();
		keyUserIdx.setRequiredSecUserId( existing.getRequiredSecUserId() );



		if( indexByNameIdx != null ) {
			indexByNameIdx.remove( keyNameIdx );
		}

		if( indexByUserIdx != null ) {
			if( indexByUserIdx.containsKey( keyUserIdx ) ) {
				indexByUserIdx.get( keyUserIdx ).remove( pkey );
				if( indexByUserIdx.get( keyUserIdx ).size() <= 0 ) {
					indexByUserIdx.remove( keyUserIdx );
				}
			}
		}


	}
	@Override
	public void deepDisposeSecDevice( IGiKbSecDevicePKey pkey ) {
		IGiKbSecDeviceObj obj = readCachedSecDevice( pkey );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public IGiKbSecDeviceObj lockSecDevice( IGiKbSecDevicePKey pkey ) {
		IGiKbSecDeviceObj locked = null;
		IGiKbSecDevice lockRec = schema.getGiKbBackingStore().getTableSecDevice().lockDerived( null, pkey );
		if( lockRec != null ) {
				locked = schema.getSecDeviceTableObj().newInstance();
			locked.setRec( lockRec );
			locked.setPKey( lockRec.getPKey() );
			locked = (IGiKbSecDeviceObj)locked.realise();
		}
		else {
			throw new CFCollisionDetectedException( getClass(), "lockSecDevice", pkey );
		}
		return( locked );
	}

	@Override
	public List<IGiKbSecDeviceObj> readAllSecDevice() {
		return( readAllSecDevice( false ) );
	}

	@Override
	public List<IGiKbSecDeviceObj> readAllSecDevice( boolean forceRead ) {
		final String S_ProcName = "readAllSecDevice";
		if( ( allSecDevice == null ) || forceRead ) {
			Map<IGiKbSecDevicePKey, IGiKbSecDeviceObj> map = new HashMap<IGiKbSecDevicePKey,IGiKbSecDeviceObj>();
			allSecDevice = map;
			IGiKbSecDevice[] recList = schema.getGiKbBackingStore().getTableSecDevice().readAllDerived( null );
			IGiKbSecDevice rec;
			IGiKbSecDeviceObj obj;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbSecDeviceObj realised = (IGiKbSecDeviceObj)obj.realise();
			}
		}
		int len = allSecDevice.size();
		IGiKbSecDeviceObj arr[] = new IGiKbSecDeviceObj[len];
		Iterator<IGiKbSecDeviceObj> valIter = allSecDevice.values().iterator();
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
		ArrayList<IGiKbSecDeviceObj> arrayList = new ArrayList<IGiKbSecDeviceObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbSecDeviceObj> cmp = new Comparator<IGiKbSecDeviceObj>() {
			@Override
			public int compare( IGiKbSecDeviceObj lhs, IGiKbSecDeviceObj rhs ) {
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
					IGiKbSecDevicePKey lhsPKey = lhs.getPKey();
					IGiKbSecDevicePKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbSecDeviceObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbSecDeviceObj> readCachedAllSecDevice() {
		final String S_ProcName = "readCachedAllSecDevice";
		ArrayList<IGiKbSecDeviceObj> arrayList = new ArrayList<IGiKbSecDeviceObj>();
		if( allSecDevice != null ) {
			int len = allSecDevice.size();
			IGiKbSecDeviceObj arr[] = new IGiKbSecDeviceObj[len];
			Iterator<IGiKbSecDeviceObj> valIter = allSecDevice.values().iterator();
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
		Comparator<IGiKbSecDeviceObj> cmp = new Comparator<IGiKbSecDeviceObj>() {
			public int compare( IGiKbSecDeviceObj lhs, IGiKbSecDeviceObj rhs ) {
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
					IGiKbSecDevicePKey lhsPKey = lhs.getPKey();
					IGiKbSecDevicePKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public IGiKbSecDeviceObj readSecDeviceByIdIdx( UUID SecUserId,
		String DevName )
	{
		return( readSecDeviceByIdIdx( SecUserId,
			DevName,
			false ) );
	}

	@Override
	public IGiKbSecDeviceObj readSecDeviceByIdIdx( UUID SecUserId,
		String DevName, boolean forceRead )
	{
		IGiKbSecDevicePKey pkey = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecDevice().newPKey();
		pkey.setRequiredSecUserId( SecUserId );
		pkey.setRequiredDevName( DevName );
		IGiKbSecDeviceObj obj = readSecDevice( pkey, forceRead );
		return( obj );
	}

	@Override
	public IGiKbSecDeviceObj readSecDeviceByNameIdx( UUID SecUserId,
		String DevName )
	{
		return( readSecDeviceByNameIdx( SecUserId,
			DevName,
			false ) );
	}

	@Override
	public IGiKbSecDeviceObj readSecDeviceByNameIdx( UUID SecUserId,
		String DevName, boolean forceRead )
	{
		if( indexByNameIdx == null ) {
			indexByNameIdx = new HashMap< IGiKbSecDeviceByNameIdxKey,
				IGiKbSecDeviceObj >();
		}
		IGiKbSecDeviceByNameIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecDevice().newByNameIdxKey();
		key.setRequiredSecUserId( SecUserId );
		key.setRequiredDevName( DevName );
		IGiKbSecDeviceObj obj = null;
		if( ( ! forceRead ) && indexByNameIdx.containsKey( key ) ) {
			obj = indexByNameIdx.get( key );
		}
		else {
			IGiKbSecDevice rec = schema.getGiKbBackingStore().getTableSecDevice().readDerivedByNameIdx( null,
				SecUserId,
				DevName );
			if( rec != null ) {
				obj = schema.getSecDeviceTableObj().newInstance();
				obj.setRec( rec );
				obj.setPKey( rec.getPKey() );
				obj = (IGiKbSecDeviceObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public List<IGiKbSecDeviceObj> readSecDeviceByUserIdx( UUID SecUserId )
	{
		return( readSecDeviceByUserIdx( SecUserId,
			false ) );
	}

	@Override
	public List<IGiKbSecDeviceObj> readSecDeviceByUserIdx( UUID SecUserId,
		boolean forceRead )
	{
		final String S_ProcName = "readSecDeviceByUserIdx";
		IGiKbSecDeviceByUserIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecDevice().newByUserIdxKey();
		key.setRequiredSecUserId( SecUserId );
		Map<IGiKbSecDevicePKey, IGiKbSecDeviceObj> dict;
		if( indexByUserIdx == null ) {
			indexByUserIdx = new HashMap< IGiKbSecDeviceByUserIdxKey,
				Map< IGiKbSecDevicePKey, IGiKbSecDeviceObj > >();
		}
		if( ( ! forceRead ) && indexByUserIdx.containsKey( key ) ) {
			dict = indexByUserIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbSecDevicePKey, IGiKbSecDeviceObj>();
			IGiKbSecDeviceObj obj;
			IGiKbSecDevice[] recList = schema.getGiKbBackingStore().getTableSecDevice().readDerivedByUserIdx( null,
				SecUserId );
			IGiKbSecDevice rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = schema.getSecDeviceTableObj().newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbSecDeviceObj realised = (IGiKbSecDeviceObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByUserIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbSecDeviceObj arr[] = new IGiKbSecDeviceObj[len];
		Iterator<IGiKbSecDeviceObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbSecDeviceObj> arrayList = new ArrayList<IGiKbSecDeviceObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbSecDeviceObj> cmp = new Comparator<IGiKbSecDeviceObj>() {
			@Override
			public int compare( IGiKbSecDeviceObj lhs, IGiKbSecDeviceObj rhs ) {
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
					IGiKbSecDevicePKey lhsPKey = lhs.getPKey();
					IGiKbSecDevicePKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbSecDeviceObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public IGiKbSecDeviceObj readCachedSecDeviceByIdIdx( UUID SecUserId,
		String DevName )
	{
		IGiKbSecDeviceObj obj = null;
		IGiKbSecDevicePKey pkey = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecDevice().newPKey();
		pkey.setRequiredSecUserId( SecUserId );
		pkey.setRequiredDevName( DevName );
		pkey.setRequiredSecUserId( SecUserId );
		pkey.setRequiredDevName( DevName );
		obj = readCachedSecDevice( pkey );
		return( obj );
	}

	@Override
	public IGiKbSecDeviceObj readCachedSecDeviceByNameIdx( UUID SecUserId,
		String DevName )
	{
		IGiKbSecDeviceObj obj = null;
		IGiKbSecDeviceByNameIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecDevice().newByNameIdxKey();
		key.setRequiredSecUserId( SecUserId );
		key.setRequiredDevName( DevName );
		if( indexByNameIdx != null ) {
			if( indexByNameIdx.containsKey( key ) ) {
				obj = indexByNameIdx.get( key );
			}
			else {
				Iterator<IGiKbSecDeviceObj> valIter = members.values().iterator();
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
			Iterator<IGiKbSecDeviceObj> valIter = members.values().iterator();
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
	public List<IGiKbSecDeviceObj> readCachedSecDeviceByUserIdx( UUID SecUserId )
	{
		final String S_ProcName = "readCachedSecDeviceByUserIdx";
		IGiKbSecDeviceByUserIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecDevice().newByUserIdxKey();
		key.setRequiredSecUserId( SecUserId );
		ArrayList<IGiKbSecDeviceObj> arrayList = new ArrayList<IGiKbSecDeviceObj>();
		if( indexByUserIdx != null ) {
			Map<IGiKbSecDevicePKey, IGiKbSecDeviceObj> dict;
			if( indexByUserIdx.containsKey( key ) ) {
				dict = indexByUserIdx.get( key );
				int len = dict.size();
				IGiKbSecDeviceObj arr[] = new IGiKbSecDeviceObj[len];
				Iterator<IGiKbSecDeviceObj> valIter = dict.values().iterator();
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
			IGiKbSecDeviceObj obj;
			Iterator<IGiKbSecDeviceObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbSecDeviceObj> cmp = new Comparator<IGiKbSecDeviceObj>() {
			@Override
			public int compare( IGiKbSecDeviceObj lhs, IGiKbSecDeviceObj rhs ) {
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
					IGiKbSecDevicePKey lhsPKey = lhs.getPKey();
					IGiKbSecDevicePKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public void deepDisposeSecDeviceByIdIdx( UUID SecUserId,
		String DevName )
	{
		IGiKbSecDeviceObj obj = readCachedSecDeviceByIdIdx( SecUserId,
				DevName );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public void deepDisposeSecDeviceByNameIdx( UUID SecUserId,
		String DevName )
	{
		IGiKbSecDeviceObj obj = readCachedSecDeviceByNameIdx( SecUserId,
				DevName );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public void deepDisposeSecDeviceByUserIdx( UUID SecUserId )
	{
		final String S_ProcName = "deepDisposeSecDeviceByUserIdx";
		IGiKbSecDeviceObj obj;
		List<IGiKbSecDeviceObj> arrayList = readCachedSecDeviceByUserIdx( SecUserId );
		if( arrayList != null )  {
			Iterator<IGiKbSecDeviceObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public IGiKbSecDeviceObj updateSecDevice( IGiKbSecDeviceObj Obj ) {
		IGiKbSecDeviceObj obj = Obj;
		schema.getGiKbBackingStore().getTableSecDevice().updateSecDevice( null,
			Obj.getSecDeviceRec() );
		obj = (IGiKbSecDeviceObj)Obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public void deleteSecDevice( IGiKbSecDeviceObj Obj ) {
		IGiKbSecDeviceObj obj = Obj;
		schema.getGiKbBackingStore().getTableSecDevice().deleteSecDevice( null,
			obj.getSecDeviceRec() );
		Obj.forget();
	}

	@Override
	public void deleteSecDeviceByIdIdx( UUID SecUserId,
		String DevName )
	{
		IGiKbSecDeviceObj obj = readSecDevice(SecUserId,
				DevName);
		if( obj != null ) {
			IGiKbSecDeviceEditObj editObj = (IGiKbSecDeviceEditObj)obj.getEdit();
			boolean editStarted;
			if( editObj == null ) {
				editObj = (IGiKbSecDeviceEditObj)obj.beginEdit();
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
		deepDisposeSecDeviceByIdIdx( SecUserId,
				DevName );
	}

	@Override
	public void deleteSecDeviceByNameIdx( UUID SecUserId,
		String DevName )
	{
		if( indexByNameIdx == null ) {
			indexByNameIdx = new HashMap< IGiKbSecDeviceByNameIdxKey,
				IGiKbSecDeviceObj >();
		}
		IGiKbSecDeviceByNameIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecDevice().newByNameIdxKey();
		key.setRequiredSecUserId( SecUserId );
		key.setRequiredDevName( DevName );
		IGiKbSecDeviceObj obj = null;
		if( indexByNameIdx.containsKey( key ) ) {
			obj = indexByNameIdx.get( key );
			schema.getGiKbBackingStore().getTableSecDevice().deleteSecDeviceByNameIdx( null,
				SecUserId,
				DevName );
			obj.forget();
		}
		else {
			schema.getGiKbBackingStore().getTableSecDevice().deleteSecDeviceByNameIdx( null,
				SecUserId,
				DevName );
		}
		deepDisposeSecDeviceByNameIdx( SecUserId,
				DevName );
	}

	@Override
	public void deleteSecDeviceByUserIdx( UUID SecUserId )
	{
		IGiKbSecDeviceByUserIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecDevice().newByUserIdxKey();
		key.setRequiredSecUserId( SecUserId );
		if( indexByUserIdx == null ) {
			indexByUserIdx = new HashMap< IGiKbSecDeviceByUserIdxKey,
				Map< IGiKbSecDevicePKey, IGiKbSecDeviceObj > >();
		}
		if( indexByUserIdx.containsKey( key ) ) {
			Map<IGiKbSecDevicePKey, IGiKbSecDeviceObj> dict = indexByUserIdx.get( key );
			schema.getGiKbBackingStore().getTableSecDevice().deleteSecDeviceByUserIdx( null,
				SecUserId );
			Iterator<IGiKbSecDeviceObj> iter = dict.values().iterator();
			IGiKbSecDeviceObj obj;
			List<IGiKbSecDeviceObj> toForget = new LinkedList<IGiKbSecDeviceObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByUserIdx.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableSecDevice().deleteSecDeviceByUserIdx( null,
				SecUserId );
		}
		deepDisposeSecDeviceByUserIdx( SecUserId );
	}
}
