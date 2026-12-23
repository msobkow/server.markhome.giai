// Description: Java 25 Table Object implementation for SecApp.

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

public class GiKbSecAppTableObj
	implements IGiKbSecAppTableObj
{
	protected IGiKbSchemaObj schema;
	protected static int runtimeClassCode = IGiKbSecApp.CLASS_CODE;
	protected static final int backingClassCode = IGiKbSecApp.CLASS_CODE;
	private Map<IGiKbSecAppPKey, IGiKbSecAppObj> members;
	private Map<IGiKbSecAppPKey, IGiKbSecAppObj> allSecApp;
	private Map< IGiKbSecAppByClusterIdxKey,
		Map<IGiKbSecAppPKey, IGiKbSecAppObj > > indexByClusterIdx;
	private Map< IGiKbSecAppByUJEEMountIdxKey,
		IGiKbSecAppObj > indexByUJEEMountIdx;
	public static String TABLE_NAME = "SecApp";
	public static String TABLE_DBNAME = "secapp";

	public GiKbSecAppTableObj() {
		schema = null;
		members = new HashMap<IGiKbSecAppPKey, IGiKbSecAppObj>();
		allSecApp = null;
		indexByClusterIdx = null;
		indexByUJEEMountIdx = null;
	}

	public GiKbSecAppTableObj( IGiKbSchemaObj argSchema ) {
		schema = (IGiKbSchemaObj)argSchema;
		members = new HashMap<IGiKbSecAppPKey, IGiKbSecAppObj>();
		allSecApp = null;
		indexByClusterIdx = null;
		indexByUJEEMountIdx = null;
	}
	
	/**
	 *	Get class code always returns the runtime class code for the objects, which is not stable until the application is done initializing and registering its objects.
	 *
	 *	@return runtime classcode
	 */ 
	@Override
	public int getClassCode() {
		return GiKbSecAppTableObj.getRuntimeClassCode();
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
			throw new CFArgumentUnderflowException(GiKbSecAppTableObj.class, "setRuntimeClassCode", 1, "argNewClassCode", argNewClassCode, 1);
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
		allSecApp = null;
		indexByClusterIdx = null;
		indexByUJEEMountIdx = null;
		List<IGiKbSecAppObj> toForget = new LinkedList<IGiKbSecAppObj>();
		IGiKbSecAppObj cur = null;
		Iterator<IGiKbSecAppObj> iter = members.values().iterator();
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
	 *	GiKbSecAppObj.
	 */
	@Override
	public IGiKbSecAppObj newInstance() {
		IGiKbSecAppObj inst = new GiKbSecAppObj( schema );
		return( inst );
	}

	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	GiKbSecAppObj.
	 */
	@Override
	public IGiKbSecAppEditObj newEditInstance( IGiKbSecAppObj orig ) {
		IGiKbSecAppEditObj edit = new GiKbSecAppEditObj( orig );
		return( edit );
	}

	@Override
	public IGiKbSecAppObj constructByClassCode( int backingClassCode ) {
		IGiKbSecAppObj obj = null;
		if( backingClassCode == IGiKbSecApp.CLASS_CODE) {
			obj = ((IGiKbSchemaObj)schema).getSecAppTableObj().newInstance();
		}
		return( obj );
	}

	@Override
	public IGiKbSecAppObj realiseSecApp( IGiKbSecAppObj Obj ) {
		IGiKbSecAppObj obj = Obj;
		IGiKbSecAppPKey pkey = obj.getPKey();
		IGiKbSecAppObj keepObj = null;
		if( members.containsKey( pkey ) && ( null != members.get( pkey ) ) ) {
			IGiKbSecAppObj existingObj = members.get( pkey );
			keepObj = existingObj;

			/*
			 *	We always rebind the data because if we're being called, some index has
			 *	been updated and is refreshing it's data, which may or may not have changed
			 */

			// Detach object from alternate and duplicate indexes, leave PKey alone

			if( indexByClusterIdx != null ) {
				IGiKbSecAppByClusterIdxKey keyClusterIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecApp().newByClusterIdxKey();
				keyClusterIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				Map<IGiKbSecAppPKey, IGiKbSecAppObj > mapClusterIdx = indexByClusterIdx.get( keyClusterIdx );
				if( mapClusterIdx != null ) {
					mapClusterIdx.remove( keepObj.getPKey() );
					if( mapClusterIdx.size() <= 0 ) {
						indexByClusterIdx.remove( keyClusterIdx );
					}
				}
			}

			if( indexByUJEEMountIdx != null ) {
				IGiKbSecAppByUJEEMountIdxKey keyUJEEMountIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecApp().newByUJEEMountIdxKey();
				keyUJEEMountIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				keyUJEEMountIdx.setRequiredJEEMountName( keepObj.getRequiredJEEMountName() );
				indexByUJEEMountIdx.remove( keyUJEEMountIdx );
			}

			keepObj.setRec( Obj.getRec() );
			// Attach new object to alternate and duplicate indexes -- PKey stay stable

			if( indexByClusterIdx != null ) {
				IGiKbSecAppByClusterIdxKey keyClusterIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecApp().newByClusterIdxKey();
				keyClusterIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				Map<IGiKbSecAppPKey, IGiKbSecAppObj > mapClusterIdx = indexByClusterIdx.get( keyClusterIdx );
				if( mapClusterIdx != null ) {
					mapClusterIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByUJEEMountIdx != null ) {
				IGiKbSecAppByUJEEMountIdxKey keyUJEEMountIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecApp().newByUJEEMountIdxKey();
				keyUJEEMountIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				keyUJEEMountIdx.setRequiredJEEMountName( keepObj.getRequiredJEEMountName() );
				indexByUJEEMountIdx.put( keyUJEEMountIdx, keepObj );
			}

			if( allSecApp != null ) {
				allSecApp.put( keepObj.getPKey(), keepObj );
			}
		}
		else {
			keepObj = obj;
			keepObj.setIsNew( false );

			// Attach new object to PKey, all, alternate, and duplicate indexes
			members.put( keepObj.getPKey(), keepObj );
			if( allSecApp != null ) {
				allSecApp.put( keepObj.getPKey(), keepObj );
			}

			if( indexByClusterIdx != null ) {
				IGiKbSecAppByClusterIdxKey keyClusterIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecApp().newByClusterIdxKey();
				keyClusterIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				Map<IGiKbSecAppPKey, IGiKbSecAppObj > mapClusterIdx = indexByClusterIdx.get( keyClusterIdx );
				if( mapClusterIdx != null ) {
					mapClusterIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByUJEEMountIdx != null ) {
				IGiKbSecAppByUJEEMountIdxKey keyUJEEMountIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecApp().newByUJEEMountIdxKey();
				keyUJEEMountIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				keyUJEEMountIdx.setRequiredJEEMountName( keepObj.getRequiredJEEMountName() );
				indexByUJEEMountIdx.put( keyUJEEMountIdx, keepObj );
			}

		}
		return( keepObj );
	}

	@Override
	public IGiKbSecAppObj createSecApp( IGiKbSecAppObj Obj ) {
		IGiKbSecAppObj obj = Obj;
		IGiKbSecApp rec = obj.getSecAppRec();
		schema.getGiKbBackingStore().getTableSecApp().createSecApp(
			null,
			rec );
		obj.copyRecToPKey();
		obj = obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public IGiKbSecAppObj readSecApp( IGiKbSecAppPKey pkey ) {
		return( readSecApp( pkey, false ) );
	}

	@Override
	public IGiKbSecAppObj readSecApp( IGiKbSecAppPKey pkey, boolean forceRead ) {
		IGiKbSecAppObj obj = null;
		if( ( ! forceRead ) && members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		else {
			IGiKbSecApp readRec = schema.getGiKbBackingStore().getTableSecApp().readDerivedByIdIdx( null,
						pkey.getRequiredClusterId(),
						pkey.getRequiredSecAppId() );
			if( readRec != null ) {
				obj = schema.getSecAppTableObj().newInstance();
				obj.setPKey( readRec.getPKey() );
				obj.setRec( readRec );
				obj = (IGiKbSecAppObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IGiKbSecAppObj readSecApp( long ClusterId,
		int SecAppId ) {
		return( readSecApp( ClusterId,
			SecAppId, false ) );
	}

	@Override
	public IGiKbSecAppObj readSecApp( long ClusterId,
		int SecAppId, boolean forceRead ) {
		IGiKbSecAppObj obj = null;
		IGiKbSecApp readRec = schema.getGiKbBackingStore().getTableSecApp().readDerivedByIdIdx( null,
			ClusterId,
			SecAppId );
		if( readRec != null ) {
				obj = schema.getSecAppTableObj().newInstance();
			obj.setPKey( readRec.getPKey() );
			obj.setRec( readRec );
			obj = (IGiKbSecAppObj)obj.realise();
		}
		return( obj );
	}

	@Override
	public IGiKbSecAppObj readCachedSecApp( IGiKbSecAppPKey pkey ) {
		IGiKbSecAppObj obj = null;
		if( members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		return( obj );
	}

	@Override
	public void reallyDeepDisposeSecApp( IGiKbSecAppObj obj )
	{
		final String S_ProcName = "GiKbSecAppTableObj.reallyDeepDisposeSecApp() ";
		String classCode;
		if( obj == null ) {
			return;
		}
		IGiKbSecAppPKey pkey = obj.getPKey();
		IGiKbSecAppObj existing = readCachedSecApp( pkey );
		if( existing == null ) {
			return;
		}
		members.remove( pkey );
		IGiKbSecAppByClusterIdxKey keyClusterIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecApp().newByClusterIdxKey();
		keyClusterIdx.setRequiredClusterId( existing.getRequiredClusterId() );

		IGiKbSecAppByUJEEMountIdxKey keyUJEEMountIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecApp().newByUJEEMountIdxKey();
		keyUJEEMountIdx.setRequiredClusterId( existing.getRequiredClusterId() );
		keyUJEEMountIdx.setRequiredJEEMountName( existing.getRequiredJEEMountName() );


					schema.getSecFormTableObj().deepDisposeSecFormBySecAppIdx( existing.getRequiredClusterId(),
						existing.getRequiredSecAppId() );

		if( indexByClusterIdx != null ) {
			if( indexByClusterIdx.containsKey( keyClusterIdx ) ) {
				indexByClusterIdx.get( keyClusterIdx ).remove( pkey );
				if( indexByClusterIdx.get( keyClusterIdx ).size() <= 0 ) {
					indexByClusterIdx.remove( keyClusterIdx );
				}
			}
		}

		if( indexByUJEEMountIdx != null ) {
			indexByUJEEMountIdx.remove( keyUJEEMountIdx );
		}


	}
	@Override
	public void deepDisposeSecApp( IGiKbSecAppPKey pkey ) {
		IGiKbSecAppObj obj = readCachedSecApp( pkey );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public IGiKbSecAppObj lockSecApp( IGiKbSecAppPKey pkey ) {
		IGiKbSecAppObj locked = null;
		IGiKbSecApp lockRec = schema.getGiKbBackingStore().getTableSecApp().lockDerived( null, pkey );
		if( lockRec != null ) {
				locked = schema.getSecAppTableObj().newInstance();
			locked.setRec( lockRec );
			locked.setPKey( lockRec.getPKey() );
			locked = (IGiKbSecAppObj)locked.realise();
		}
		else {
			throw new CFCollisionDetectedException( getClass(), "lockSecApp", pkey );
		}
		return( locked );
	}

	@Override
	public List<IGiKbSecAppObj> readAllSecApp() {
		return( readAllSecApp( false ) );
	}

	@Override
	public List<IGiKbSecAppObj> readAllSecApp( boolean forceRead ) {
		final String S_ProcName = "readAllSecApp";
		if( ( allSecApp == null ) || forceRead ) {
			Map<IGiKbSecAppPKey, IGiKbSecAppObj> map = new HashMap<IGiKbSecAppPKey,IGiKbSecAppObj>();
			allSecApp = map;
			IGiKbSecApp[] recList = schema.getGiKbBackingStore().getTableSecApp().readAllDerived( null );
			IGiKbSecApp rec;
			IGiKbSecAppObj obj;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbSecAppObj realised = (IGiKbSecAppObj)obj.realise();
			}
		}
		int len = allSecApp.size();
		IGiKbSecAppObj arr[] = new IGiKbSecAppObj[len];
		Iterator<IGiKbSecAppObj> valIter = allSecApp.values().iterator();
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
		ArrayList<IGiKbSecAppObj> arrayList = new ArrayList<IGiKbSecAppObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbSecAppObj> cmp = new Comparator<IGiKbSecAppObj>() {
			@Override
			public int compare( IGiKbSecAppObj lhs, IGiKbSecAppObj rhs ) {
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
					IGiKbSecAppPKey lhsPKey = lhs.getPKey();
					IGiKbSecAppPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbSecAppObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbSecAppObj> readCachedAllSecApp() {
		final String S_ProcName = "readCachedAllSecApp";
		ArrayList<IGiKbSecAppObj> arrayList = new ArrayList<IGiKbSecAppObj>();
		if( allSecApp != null ) {
			int len = allSecApp.size();
			IGiKbSecAppObj arr[] = new IGiKbSecAppObj[len];
			Iterator<IGiKbSecAppObj> valIter = allSecApp.values().iterator();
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
		Comparator<IGiKbSecAppObj> cmp = new Comparator<IGiKbSecAppObj>() {
			public int compare( IGiKbSecAppObj lhs, IGiKbSecAppObj rhs ) {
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
					IGiKbSecAppPKey lhsPKey = lhs.getPKey();
					IGiKbSecAppPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public IGiKbSecAppObj readSecAppByIdIdx( long ClusterId,
		int SecAppId )
	{
		return( readSecAppByIdIdx( ClusterId,
			SecAppId,
			false ) );
	}

	@Override
	public IGiKbSecAppObj readSecAppByIdIdx( long ClusterId,
		int SecAppId, boolean forceRead )
	{
		IGiKbSecAppPKey pkey = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecApp().newPKey();
		pkey.setRequiredClusterId( ClusterId );
		pkey.setRequiredSecAppId( SecAppId );
		IGiKbSecAppObj obj = readSecApp( pkey, forceRead );
		return( obj );
	}

	@Override
	public List<IGiKbSecAppObj> readSecAppByClusterIdx( long ClusterId )
	{
		return( readSecAppByClusterIdx( ClusterId,
			false ) );
	}

	@Override
	public List<IGiKbSecAppObj> readSecAppByClusterIdx( long ClusterId,
		boolean forceRead )
	{
		final String S_ProcName = "readSecAppByClusterIdx";
		IGiKbSecAppByClusterIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecApp().newByClusterIdxKey();
		key.setRequiredClusterId( ClusterId );
		Map<IGiKbSecAppPKey, IGiKbSecAppObj> dict;
		if( indexByClusterIdx == null ) {
			indexByClusterIdx = new HashMap< IGiKbSecAppByClusterIdxKey,
				Map< IGiKbSecAppPKey, IGiKbSecAppObj > >();
		}
		if( ( ! forceRead ) && indexByClusterIdx.containsKey( key ) ) {
			dict = indexByClusterIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbSecAppPKey, IGiKbSecAppObj>();
			IGiKbSecAppObj obj;
			IGiKbSecApp[] recList = schema.getGiKbBackingStore().getTableSecApp().readDerivedByClusterIdx( null,
				ClusterId );
			IGiKbSecApp rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = schema.getSecAppTableObj().newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbSecAppObj realised = (IGiKbSecAppObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByClusterIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbSecAppObj arr[] = new IGiKbSecAppObj[len];
		Iterator<IGiKbSecAppObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbSecAppObj> arrayList = new ArrayList<IGiKbSecAppObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbSecAppObj> cmp = new Comparator<IGiKbSecAppObj>() {
			@Override
			public int compare( IGiKbSecAppObj lhs, IGiKbSecAppObj rhs ) {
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
					IGiKbSecAppPKey lhsPKey = lhs.getPKey();
					IGiKbSecAppPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbSecAppObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public IGiKbSecAppObj readSecAppByUJEEMountIdx( long ClusterId,
		String JEEMountName )
	{
		return( readSecAppByUJEEMountIdx( ClusterId,
			JEEMountName,
			false ) );
	}

	@Override
	public IGiKbSecAppObj readSecAppByUJEEMountIdx( long ClusterId,
		String JEEMountName, boolean forceRead )
	{
		if( indexByUJEEMountIdx == null ) {
			indexByUJEEMountIdx = new HashMap< IGiKbSecAppByUJEEMountIdxKey,
				IGiKbSecAppObj >();
		}
		IGiKbSecAppByUJEEMountIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecApp().newByUJEEMountIdxKey();
		key.setRequiredClusterId( ClusterId );
		key.setRequiredJEEMountName( JEEMountName );
		IGiKbSecAppObj obj = null;
		if( ( ! forceRead ) && indexByUJEEMountIdx.containsKey( key ) ) {
			obj = indexByUJEEMountIdx.get( key );
		}
		else {
			IGiKbSecApp rec = schema.getGiKbBackingStore().getTableSecApp().readDerivedByUJEEMountIdx( null,
				ClusterId,
				JEEMountName );
			if( rec != null ) {
				obj = schema.getSecAppTableObj().newInstance();
				obj.setRec( rec );
				obj.setPKey( rec.getPKey() );
				obj = (IGiKbSecAppObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IGiKbSecAppObj readCachedSecAppByIdIdx( long ClusterId,
		int SecAppId )
	{
		IGiKbSecAppObj obj = null;
		IGiKbSecAppPKey pkey = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecApp().newPKey();
		pkey.setRequiredClusterId( ClusterId );
		pkey.setRequiredSecAppId( SecAppId );
		pkey.setRequiredClusterId( ClusterId );
		pkey.setRequiredSecAppId( SecAppId );
		obj = readCachedSecApp( pkey );
		return( obj );
	}

	@Override
	public List<IGiKbSecAppObj> readCachedSecAppByClusterIdx( long ClusterId )
	{
		final String S_ProcName = "readCachedSecAppByClusterIdx";
		IGiKbSecAppByClusterIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecApp().newByClusterIdxKey();
		key.setRequiredClusterId( ClusterId );
		ArrayList<IGiKbSecAppObj> arrayList = new ArrayList<IGiKbSecAppObj>();
		if( indexByClusterIdx != null ) {
			Map<IGiKbSecAppPKey, IGiKbSecAppObj> dict;
			if( indexByClusterIdx.containsKey( key ) ) {
				dict = indexByClusterIdx.get( key );
				int len = dict.size();
				IGiKbSecAppObj arr[] = new IGiKbSecAppObj[len];
				Iterator<IGiKbSecAppObj> valIter = dict.values().iterator();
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
			IGiKbSecAppObj obj;
			Iterator<IGiKbSecAppObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbSecAppObj> cmp = new Comparator<IGiKbSecAppObj>() {
			@Override
			public int compare( IGiKbSecAppObj lhs, IGiKbSecAppObj rhs ) {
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
					IGiKbSecAppPKey lhsPKey = lhs.getPKey();
					IGiKbSecAppPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public IGiKbSecAppObj readCachedSecAppByUJEEMountIdx( long ClusterId,
		String JEEMountName )
	{
		IGiKbSecAppObj obj = null;
		IGiKbSecAppByUJEEMountIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecApp().newByUJEEMountIdxKey();
		key.setRequiredClusterId( ClusterId );
		key.setRequiredJEEMountName( JEEMountName );
		if( indexByUJEEMountIdx != null ) {
			if( indexByUJEEMountIdx.containsKey( key ) ) {
				obj = indexByUJEEMountIdx.get( key );
			}
			else {
				Iterator<IGiKbSecAppObj> valIter = members.values().iterator();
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
			Iterator<IGiKbSecAppObj> valIter = members.values().iterator();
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
	public void deepDisposeSecAppByIdIdx( long ClusterId,
		int SecAppId )
	{
		IGiKbSecAppObj obj = readCachedSecAppByIdIdx( ClusterId,
				SecAppId );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public void deepDisposeSecAppByClusterIdx( long ClusterId )
	{
		final String S_ProcName = "deepDisposeSecAppByClusterIdx";
		IGiKbSecAppObj obj;
		List<IGiKbSecAppObj> arrayList = readCachedSecAppByClusterIdx( ClusterId );
		if( arrayList != null )  {
			Iterator<IGiKbSecAppObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeSecAppByUJEEMountIdx( long ClusterId,
		String JEEMountName )
	{
		IGiKbSecAppObj obj = readCachedSecAppByUJEEMountIdx( ClusterId,
				JEEMountName );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public IGiKbSecAppObj updateSecApp( IGiKbSecAppObj Obj ) {
		IGiKbSecAppObj obj = Obj;
		schema.getGiKbBackingStore().getTableSecApp().updateSecApp( null,
			Obj.getSecAppRec() );
		obj = (IGiKbSecAppObj)Obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public void deleteSecApp( IGiKbSecAppObj Obj ) {
		IGiKbSecAppObj obj = Obj;
		schema.getGiKbBackingStore().getTableSecApp().deleteSecApp( null,
			obj.getSecAppRec() );
		Obj.forget();
	}

	@Override
	public void deleteSecAppByIdIdx( long ClusterId,
		int SecAppId )
	{
		IGiKbSecAppObj obj = readSecApp(ClusterId,
				SecAppId);
		if( obj != null ) {
			IGiKbSecAppEditObj editObj = (IGiKbSecAppEditObj)obj.getEdit();
			boolean editStarted;
			if( editObj == null ) {
				editObj = (IGiKbSecAppEditObj)obj.beginEdit();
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
		deepDisposeSecAppByIdIdx( ClusterId,
				SecAppId );
	}

	@Override
	public void deleteSecAppByClusterIdx( long ClusterId )
	{
		IGiKbSecAppByClusterIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecApp().newByClusterIdxKey();
		key.setRequiredClusterId( ClusterId );
		if( indexByClusterIdx == null ) {
			indexByClusterIdx = new HashMap< IGiKbSecAppByClusterIdxKey,
				Map< IGiKbSecAppPKey, IGiKbSecAppObj > >();
		}
		if( indexByClusterIdx.containsKey( key ) ) {
			Map<IGiKbSecAppPKey, IGiKbSecAppObj> dict = indexByClusterIdx.get( key );
			schema.getGiKbBackingStore().getTableSecApp().deleteSecAppByClusterIdx( null,
				ClusterId );
			Iterator<IGiKbSecAppObj> iter = dict.values().iterator();
			IGiKbSecAppObj obj;
			List<IGiKbSecAppObj> toForget = new LinkedList<IGiKbSecAppObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByClusterIdx.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableSecApp().deleteSecAppByClusterIdx( null,
				ClusterId );
		}
		deepDisposeSecAppByClusterIdx( ClusterId );
	}

	@Override
	public void deleteSecAppByUJEEMountIdx( long ClusterId,
		String JEEMountName )
	{
		if( indexByUJEEMountIdx == null ) {
			indexByUJEEMountIdx = new HashMap< IGiKbSecAppByUJEEMountIdxKey,
				IGiKbSecAppObj >();
		}
		IGiKbSecAppByUJEEMountIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecApp().newByUJEEMountIdxKey();
		key.setRequiredClusterId( ClusterId );
		key.setRequiredJEEMountName( JEEMountName );
		IGiKbSecAppObj obj = null;
		if( indexByUJEEMountIdx.containsKey( key ) ) {
			obj = indexByUJEEMountIdx.get( key );
			schema.getGiKbBackingStore().getTableSecApp().deleteSecAppByUJEEMountIdx( null,
				ClusterId,
				JEEMountName );
			obj.forget();
		}
		else {
			schema.getGiKbBackingStore().getTableSecApp().deleteSecAppByUJEEMountIdx( null,
				ClusterId,
				JEEMountName );
		}
		deepDisposeSecAppByUJEEMountIdx( ClusterId,
				JEEMountName );
	}
}
