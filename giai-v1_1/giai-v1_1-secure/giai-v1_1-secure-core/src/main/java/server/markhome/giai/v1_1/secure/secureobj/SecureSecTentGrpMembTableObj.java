// Description: Java 25 Table Object implementation for SecTentGrpMemb.

/*
 *	server.markhome.giai.BusModel
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	server.markhome.giai.busmodel - Guided Intelligence Architecture Implementation v1.1.42 BusModel - Business Model
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *	
 *	Licensed under the GNU General Public License, Version 3.0 or later with classpath exception, or under a Commercial License
 *	purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal
 *	requirements for your product and tool development plans, arrange payment using Canadian legal currency transfer facilities,
 *	and receive your customized Commercial License granting permission to extend and enhance the GNU GPL 3.0 or later licensed
 *	code base that comprises the Guided Intelligence Business Model definition and implementation.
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

public class SecureSecTentGrpMembTableObj
	implements ISecureSecTentGrpMembTableObj
{
	protected IBusModelSchemaObj schema;
	protected static int runtimeClassCode = ISecureSecTentGrpMemb.CLASS_CODE;
	protected static final int backingClassCode = ISecureSecTentGrpMemb.CLASS_CODE;
	private Map<ISecureSecTentGrpMembPKey, ISecureSecTentGrpMembObj> members;
	private Map<ISecureSecTentGrpMembPKey, ISecureSecTentGrpMembObj> allSecTentGrpMemb;
	private Map< ISecureSecTentGrpMembByTentGrpIdxKey,
		Map<ISecureSecTentGrpMembPKey, ISecureSecTentGrpMembObj > > indexByTentGrpIdx;
	private Map< ISecureSecTentGrpMembByUserIdxKey,
		Map<ISecureSecTentGrpMembPKey, ISecureSecTentGrpMembObj > > indexByUserIdx;
	public static String TABLE_NAME = "SecTentGrpMemb";
	public static String TABLE_DBNAME = "sectentgrpmemb";

	public SecureSecTentGrpMembTableObj() {
		schema = null;
		members = new HashMap<ISecureSecTentGrpMembPKey, ISecureSecTentGrpMembObj>();
		allSecTentGrpMemb = null;
		indexByTentGrpIdx = null;
		indexByUserIdx = null;
	}

	public SecureSecTentGrpMembTableObj( ISecureSchemaObj argSchema ) {
		schema = (IBusModelSchemaObj)argSchema;
		members = new HashMap<ISecureSecTentGrpMembPKey, ISecureSecTentGrpMembObj>();
		allSecTentGrpMemb = null;
		indexByTentGrpIdx = null;
		indexByUserIdx = null;
	}
	
	/**
	 *	Get class code always returns the runtime class code for the objects, which is not stable until the application is done initializing and registering its objects.
	 *
	 *	@return runtime classcode
	 */ 
	@Override
	public int getClassCode() {
		return SecureSecTentGrpMembTableObj.getRuntimeClassCode();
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
			throw new CFArgumentUnderflowException(SecureSecTentGrpMembTableObj.class, "setRuntimeClassCode", 1, "argNewClassCode", argNewClassCode, 1);
		}
		runtimeClassCode = argNewClassCode;
	}

	@Override
	public ISecureSchemaObj getSchema() {
		return( schema );
	}

	@Override
	public void setSchema( ISecureSchemaObj value ) {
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
		return( null );
	}


	@Override
	public void minimizeMemory() {
		allSecTentGrpMemb = null;
		indexByTentGrpIdx = null;
		indexByUserIdx = null;
		List<ISecureSecTentGrpMembObj> toForget = new LinkedList<ISecureSecTentGrpMembObj>();
		ISecureSecTentGrpMembObj cur = null;
		Iterator<ISecureSecTentGrpMembObj> iter = members.values().iterator();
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
	 *	SecureSecTentGrpMembObj.
	 */
	@Override
	public ISecureSecTentGrpMembObj newInstance() {
		ISecureSecTentGrpMembObj inst = new SecureSecTentGrpMembObj( schema );
		return( inst );
	}

	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	SecureSecTentGrpMembObj.
	 */
	@Override
	public ISecureSecTentGrpMembEditObj newEditInstance( ISecureSecTentGrpMembObj orig ) {
		ISecureSecTentGrpMembEditObj edit = new SecureSecTentGrpMembEditObj( orig );
		return( edit );
	}

	@Override
	public ISecureSecTentGrpMembObj constructByClassCode( int backingClassCode ) {
		ISecureSecTentGrpMembObj obj = null;
		if( backingClassCode == ISecureSecTentGrpMemb.CLASS_CODE) {
			obj = ((ISecureSchemaObj)schema).getSecTentGrpMembTableObj().newInstance();
		}
		return( obj );
	}

	@Override
	public ISecureSecTentGrpMembObj realiseSecTentGrpMemb( ISecureSecTentGrpMembObj Obj ) {
		ISecureSecTentGrpMembObj obj = Obj;
		ISecureSecTentGrpMembPKey pkey = obj.getPKey();
		ISecureSecTentGrpMembObj keepObj = null;
		if( members.containsKey( pkey ) && ( null != members.get( pkey ) ) ) {
			ISecureSecTentGrpMembObj existingObj = members.get( pkey );
			keepObj = existingObj;

			/*
			 *	We always rebind the data because if we're being called, some index has
			 *	been updated and is refreshing it's data, which may or may not have changed
			 */

			// Detach object from alternate and duplicate indexes, leave PKey alone

			if( indexByTentGrpIdx != null ) {
				ISecureSecTentGrpMembByTentGrpIdxKey keyTentGrpIdx =
					schema.getSecureBackingStore().getSecureFactory().getFactorySecTentGrpMemb().newByTentGrpIdxKey();
				keyTentGrpIdx.setRequiredSecTentGrpId( keepObj.getRequiredSecTentGrpId() );
				Map<ISecureSecTentGrpMembPKey, ISecureSecTentGrpMembObj > mapTentGrpIdx = indexByTentGrpIdx.get( keyTentGrpIdx );
				if( mapTentGrpIdx != null ) {
					mapTentGrpIdx.remove( keepObj.getPKey() );
					if( mapTentGrpIdx.size() <= 0 ) {
						indexByTentGrpIdx.remove( keyTentGrpIdx );
					}
				}
			}

			if( indexByUserIdx != null ) {
				ISecureSecTentGrpMembByUserIdxKey keyUserIdx =
					schema.getSecureBackingStore().getSecureFactory().getFactorySecTentGrpMemb().newByUserIdxKey();
				keyUserIdx.setRequiredLoginId( keepObj.getRequiredLoginId() );
				Map<ISecureSecTentGrpMembPKey, ISecureSecTentGrpMembObj > mapUserIdx = indexByUserIdx.get( keyUserIdx );
				if( mapUserIdx != null ) {
					mapUserIdx.remove( keepObj.getPKey() );
					if( mapUserIdx.size() <= 0 ) {
						indexByUserIdx.remove( keyUserIdx );
					}
				}
			}

			keepObj.setRec( Obj.getRec() );
			// Attach new object to alternate and duplicate indexes -- PKey stay stable

			if( indexByTentGrpIdx != null ) {
				ISecureSecTentGrpMembByTentGrpIdxKey keyTentGrpIdx =
					schema.getSecureBackingStore().getSecureFactory().getFactorySecTentGrpMemb().newByTentGrpIdxKey();
				keyTentGrpIdx.setRequiredSecTentGrpId( keepObj.getRequiredSecTentGrpId() );
				Map<ISecureSecTentGrpMembPKey, ISecureSecTentGrpMembObj > mapTentGrpIdx = indexByTentGrpIdx.get( keyTentGrpIdx );
				if( mapTentGrpIdx != null ) {
					mapTentGrpIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByUserIdx != null ) {
				ISecureSecTentGrpMembByUserIdxKey keyUserIdx =
					schema.getSecureBackingStore().getSecureFactory().getFactorySecTentGrpMemb().newByUserIdxKey();
				keyUserIdx.setRequiredLoginId( keepObj.getRequiredLoginId() );
				Map<ISecureSecTentGrpMembPKey, ISecureSecTentGrpMembObj > mapUserIdx = indexByUserIdx.get( keyUserIdx );
				if( mapUserIdx != null ) {
					mapUserIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( allSecTentGrpMemb != null ) {
				allSecTentGrpMemb.put( keepObj.getPKey(), keepObj );
			}
		}
		else {
			keepObj = obj;
			keepObj.setIsNew( false );

			// Attach new object to PKey, all, alternate, and duplicate indexes
			members.put( keepObj.getPKey(), keepObj );
			if( allSecTentGrpMemb != null ) {
				allSecTentGrpMemb.put( keepObj.getPKey(), keepObj );
			}

			if( indexByTentGrpIdx != null ) {
				ISecureSecTentGrpMembByTentGrpIdxKey keyTentGrpIdx =
					schema.getSecureBackingStore().getSecureFactory().getFactorySecTentGrpMemb().newByTentGrpIdxKey();
				keyTentGrpIdx.setRequiredSecTentGrpId( keepObj.getRequiredSecTentGrpId() );
				Map<ISecureSecTentGrpMembPKey, ISecureSecTentGrpMembObj > mapTentGrpIdx = indexByTentGrpIdx.get( keyTentGrpIdx );
				if( mapTentGrpIdx != null ) {
					mapTentGrpIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByUserIdx != null ) {
				ISecureSecTentGrpMembByUserIdxKey keyUserIdx =
					schema.getSecureBackingStore().getSecureFactory().getFactorySecTentGrpMemb().newByUserIdxKey();
				keyUserIdx.setRequiredLoginId( keepObj.getRequiredLoginId() );
				Map<ISecureSecTentGrpMembPKey, ISecureSecTentGrpMembObj > mapUserIdx = indexByUserIdx.get( keyUserIdx );
				if( mapUserIdx != null ) {
					mapUserIdx.put( keepObj.getPKey(), keepObj );
				}
			}

		}
		return( keepObj );
	}

	@Override
	public ISecureSecTentGrpMembObj createSecTentGrpMemb( ISecureSecTentGrpMembObj Obj ) {
		ISecureSecTentGrpMembObj obj = Obj;
		ISecureSecTentGrpMemb rec = obj.getSecTentGrpMembRec();
		schema.getSecureBackingStore().getTableSecTentGrpMemb().createSecTentGrpMemb(
			null,
			rec );
		obj.copyRecToPKey();
		obj = obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public ISecureSecTentGrpMembObj readSecTentGrpMemb( ISecureSecTentGrpMembPKey pkey ) {
		return( readSecTentGrpMemb( pkey, false ) );
	}

	@Override
	public ISecureSecTentGrpMembObj readSecTentGrpMemb( ISecureSecTentGrpMembPKey pkey, boolean forceRead ) {
		ISecureSecTentGrpMembObj obj = null;
		if( ( ! forceRead ) && members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		else {
			ISecureSecTentGrpMemb readRec = schema.getSecureBackingStore().getTableSecTentGrpMemb().readDerivedByIdIdx( null,
						pkey.getRequiredSecTentGrpId(),
						pkey.getRequiredLoginId() );
			if( readRec != null ) {
				obj = schema.getSecTentGrpMembTableObj().newInstance();
				obj.setPKey( readRec.getPKey() );
				obj.setRec( readRec );
				obj = (ISecureSecTentGrpMembObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public ISecureSecTentGrpMembObj readSecTentGrpMemb( ICFKeyHash256 SecTentGrpId,
		String LoginId ) {
		return( readSecTentGrpMemb( SecTentGrpId,
			LoginId, false ) );
	}

	@Override
	public ISecureSecTentGrpMembObj readSecTentGrpMemb( ICFKeyHash256 SecTentGrpId,
		String LoginId, boolean forceRead ) {
		ISecureSecTentGrpMembObj obj = null;
		ISecureSecTentGrpMemb readRec = schema.getSecureBackingStore().getTableSecTentGrpMemb().readDerivedByIdIdx( null,
			SecTentGrpId,
			LoginId );
		if( readRec != null ) {
				obj = schema.getSecTentGrpMembTableObj().newInstance();
			obj.setPKey( readRec.getPKey() );
			obj.setRec( readRec );
			obj = (ISecureSecTentGrpMembObj)obj.realise();
		}
		return( obj );
	}

	@Override
	public ISecureSecTentGrpMembObj readCachedSecTentGrpMemb( ISecureSecTentGrpMembPKey pkey ) {
		ISecureSecTentGrpMembObj obj = null;
		if( members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		return( obj );
	}

	@Override
	public void reallyDeepDisposeSecTentGrpMemb( ISecureSecTentGrpMembObj obj )
	{
		final String S_ProcName = "SecureSecTentGrpMembTableObj.reallyDeepDisposeSecTentGrpMemb() ";
		String classCode;
		if( obj == null ) {
			return;
		}
		ISecureSecTentGrpMembPKey pkey = obj.getPKey();
		ISecureSecTentGrpMembObj existing = readCachedSecTentGrpMemb( pkey );
		if( existing == null ) {
			return;
		}
		members.remove( pkey );
		ISecureSecTentGrpMembByTentGrpIdxKey keyTentGrpIdx = schema.getSecureBackingStore().getSecureFactory().getFactorySecTentGrpMemb().newByTentGrpIdxKey();
		keyTentGrpIdx.setRequiredSecTentGrpId( existing.getRequiredSecTentGrpId() );

		ISecureSecTentGrpMembByUserIdxKey keyUserIdx = schema.getSecureBackingStore().getSecureFactory().getFactorySecTentGrpMemb().newByUserIdxKey();
		keyUserIdx.setRequiredLoginId( existing.getRequiredLoginId() );



		if( indexByTentGrpIdx != null ) {
			if( indexByTentGrpIdx.containsKey( keyTentGrpIdx ) ) {
				indexByTentGrpIdx.get( keyTentGrpIdx ).remove( pkey );
				if( indexByTentGrpIdx.get( keyTentGrpIdx ).size() <= 0 ) {
					indexByTentGrpIdx.remove( keyTentGrpIdx );
				}
			}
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
	public void deepDisposeSecTentGrpMemb( ISecureSecTentGrpMembPKey pkey ) {
		ISecureSecTentGrpMembObj obj = readCachedSecTentGrpMemb( pkey );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public ISecureSecTentGrpMembObj lockSecTentGrpMemb( ISecureSecTentGrpMembPKey pkey ) {
		ISecureSecTentGrpMembObj locked = null;
		ISecureSecTentGrpMemb lockRec = schema.getSecureBackingStore().getTableSecTentGrpMemb().lockDerived( null, pkey );
		if( lockRec != null ) {
				locked = schema.getSecTentGrpMembTableObj().newInstance();
			locked.setRec( lockRec );
			locked.setPKey( lockRec.getPKey() );
			locked = (ISecureSecTentGrpMembObj)locked.realise();
		}
		else {
			throw new CFCollisionDetectedException( getClass(), "lockSecTentGrpMemb", pkey );
		}
		return( locked );
	}

	@Override
	public List<ISecureSecTentGrpMembObj> readAllSecTentGrpMemb() {
		return( readAllSecTentGrpMemb( false ) );
	}

	@Override
	public List<ISecureSecTentGrpMembObj> readAllSecTentGrpMemb( boolean forceRead ) {
		final String S_ProcName = "readAllSecTentGrpMemb";
		if( ( allSecTentGrpMemb == null ) || forceRead ) {
			Map<ISecureSecTentGrpMembPKey, ISecureSecTentGrpMembObj> map = new HashMap<ISecureSecTentGrpMembPKey,ISecureSecTentGrpMembObj>();
			allSecTentGrpMemb = map;
			ISecureSecTentGrpMemb[] recList = schema.getSecureBackingStore().getTableSecTentGrpMemb().readAllDerived( null );
			ISecureSecTentGrpMemb rec;
			ISecureSecTentGrpMembObj obj;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				ISecureSecTentGrpMembObj realised = (ISecureSecTentGrpMembObj)obj.realise();
			}
		}
		int len = allSecTentGrpMemb.size();
		ISecureSecTentGrpMembObj arr[] = new ISecureSecTentGrpMembObj[len];
		Iterator<ISecureSecTentGrpMembObj> valIter = allSecTentGrpMemb.values().iterator();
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
		ArrayList<ISecureSecTentGrpMembObj> arrayList = new ArrayList<ISecureSecTentGrpMembObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<ISecureSecTentGrpMembObj> cmp = new Comparator<ISecureSecTentGrpMembObj>() {
			@Override
			public int compare( ISecureSecTentGrpMembObj lhs, ISecureSecTentGrpMembObj rhs ) {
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
					ISecureSecTentGrpMembPKey lhsPKey = lhs.getPKey();
					ISecureSecTentGrpMembPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<ISecureSecTentGrpMembObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<ISecureSecTentGrpMembObj> readCachedAllSecTentGrpMemb() {
		final String S_ProcName = "readCachedAllSecTentGrpMemb";
		ArrayList<ISecureSecTentGrpMembObj> arrayList = new ArrayList<ISecureSecTentGrpMembObj>();
		if( allSecTentGrpMemb != null ) {
			int len = allSecTentGrpMemb.size();
			ISecureSecTentGrpMembObj arr[] = new ISecureSecTentGrpMembObj[len];
			Iterator<ISecureSecTentGrpMembObj> valIter = allSecTentGrpMemb.values().iterator();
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
		Comparator<ISecureSecTentGrpMembObj> cmp = new Comparator<ISecureSecTentGrpMembObj>() {
			public int compare( ISecureSecTentGrpMembObj lhs, ISecureSecTentGrpMembObj rhs ) {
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
					ISecureSecTentGrpMembPKey lhsPKey = lhs.getPKey();
					ISecureSecTentGrpMembPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public ISecureSecTentGrpMembObj readSecTentGrpMembByIdIdx( ICFKeyHash256 SecTentGrpId,
		String LoginId )
	{
		return( readSecTentGrpMembByIdIdx( SecTentGrpId,
			LoginId,
			false ) );
	}

	@Override
	public ISecureSecTentGrpMembObj readSecTentGrpMembByIdIdx( ICFKeyHash256 SecTentGrpId,
		String LoginId, boolean forceRead )
	{
		ISecureSecTentGrpMembPKey pkey = schema.getSecureBackingStore().getSecureFactory().getFactorySecTentGrpMemb().newPKey();
		pkey.setRequiredSecTentGrpId( SecTentGrpId );
		pkey.setRequiredLoginId( LoginId );
		ISecureSecTentGrpMembObj obj = readSecTentGrpMemb( pkey, forceRead );
		return( obj );
	}

	@Override
	public List<ISecureSecTentGrpMembObj> readSecTentGrpMembByTentGrpIdx( ICFKeyHash256 SecTentGrpId )
	{
		return( readSecTentGrpMembByTentGrpIdx( SecTentGrpId,
			false ) );
	}

	@Override
	public List<ISecureSecTentGrpMembObj> readSecTentGrpMembByTentGrpIdx( ICFKeyHash256 SecTentGrpId,
		boolean forceRead )
	{
		final String S_ProcName = "readSecTentGrpMembByTentGrpIdx";
		ISecureSecTentGrpMembByTentGrpIdxKey key = schema.getSecureBackingStore().getSecureFactory().getFactorySecTentGrpMemb().newByTentGrpIdxKey();
		key.setRequiredSecTentGrpId( SecTentGrpId );
		Map<ISecureSecTentGrpMembPKey, ISecureSecTentGrpMembObj> dict;
		if( indexByTentGrpIdx == null ) {
			indexByTentGrpIdx = new HashMap< ISecureSecTentGrpMembByTentGrpIdxKey,
				Map< ISecureSecTentGrpMembPKey, ISecureSecTentGrpMembObj > >();
		}
		if( ( ! forceRead ) && indexByTentGrpIdx.containsKey( key ) ) {
			dict = indexByTentGrpIdx.get( key );
		}
		else {
			dict = new HashMap<ISecureSecTentGrpMembPKey, ISecureSecTentGrpMembObj>();
			ISecureSecTentGrpMembObj obj;
			ISecureSecTentGrpMemb[] recList = schema.getSecureBackingStore().getTableSecTentGrpMemb().readDerivedByTentGrpIdx( null,
				SecTentGrpId );
			ISecureSecTentGrpMemb rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = schema.getSecTentGrpMembTableObj().newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				ISecureSecTentGrpMembObj realised = (ISecureSecTentGrpMembObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByTentGrpIdx.put( key, dict );
		}
		int len = dict.size();
		ISecureSecTentGrpMembObj arr[] = new ISecureSecTentGrpMembObj[len];
		Iterator<ISecureSecTentGrpMembObj> valIter = dict.values().iterator();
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
		ArrayList<ISecureSecTentGrpMembObj> arrayList = new ArrayList<ISecureSecTentGrpMembObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<ISecureSecTentGrpMembObj> cmp = new Comparator<ISecureSecTentGrpMembObj>() {
			@Override
			public int compare( ISecureSecTentGrpMembObj lhs, ISecureSecTentGrpMembObj rhs ) {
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
					ISecureSecTentGrpMembPKey lhsPKey = lhs.getPKey();
					ISecureSecTentGrpMembPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<ISecureSecTentGrpMembObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<ISecureSecTentGrpMembObj> readSecTentGrpMembByUserIdx( String LoginId )
	{
		return( readSecTentGrpMembByUserIdx( LoginId,
			false ) );
	}

	@Override
	public List<ISecureSecTentGrpMembObj> readSecTentGrpMembByUserIdx( String LoginId,
		boolean forceRead )
	{
		final String S_ProcName = "readSecTentGrpMembByUserIdx";
		ISecureSecTentGrpMembByUserIdxKey key = schema.getSecureBackingStore().getSecureFactory().getFactorySecTentGrpMemb().newByUserIdxKey();
		key.setRequiredLoginId( LoginId );
		Map<ISecureSecTentGrpMembPKey, ISecureSecTentGrpMembObj> dict;
		if( indexByUserIdx == null ) {
			indexByUserIdx = new HashMap< ISecureSecTentGrpMembByUserIdxKey,
				Map< ISecureSecTentGrpMembPKey, ISecureSecTentGrpMembObj > >();
		}
		if( ( ! forceRead ) && indexByUserIdx.containsKey( key ) ) {
			dict = indexByUserIdx.get( key );
		}
		else {
			dict = new HashMap<ISecureSecTentGrpMembPKey, ISecureSecTentGrpMembObj>();
			ISecureSecTentGrpMembObj obj;
			ISecureSecTentGrpMemb[] recList = schema.getSecureBackingStore().getTableSecTentGrpMemb().readDerivedByUserIdx( null,
				LoginId );
			ISecureSecTentGrpMemb rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = schema.getSecTentGrpMembTableObj().newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				ISecureSecTentGrpMembObj realised = (ISecureSecTentGrpMembObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByUserIdx.put( key, dict );
		}
		int len = dict.size();
		ISecureSecTentGrpMembObj arr[] = new ISecureSecTentGrpMembObj[len];
		Iterator<ISecureSecTentGrpMembObj> valIter = dict.values().iterator();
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
		ArrayList<ISecureSecTentGrpMembObj> arrayList = new ArrayList<ISecureSecTentGrpMembObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<ISecureSecTentGrpMembObj> cmp = new Comparator<ISecureSecTentGrpMembObj>() {
			@Override
			public int compare( ISecureSecTentGrpMembObj lhs, ISecureSecTentGrpMembObj rhs ) {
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
					ISecureSecTentGrpMembPKey lhsPKey = lhs.getPKey();
					ISecureSecTentGrpMembPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<ISecureSecTentGrpMembObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public ISecureSecTentGrpMembObj readCachedSecTentGrpMembByIdIdx( ICFKeyHash256 SecTentGrpId,
		String LoginId )
	{
		ISecureSecTentGrpMembObj obj = null;
		ISecureSecTentGrpMembPKey pkey = schema.getSecureBackingStore().getSecureFactory().getFactorySecTentGrpMemb().newPKey();
		pkey.setRequiredSecTentGrpId( SecTentGrpId );
		pkey.setRequiredLoginId( LoginId );
		pkey.setRequiredSecTentGrpId( SecTentGrpId );
		pkey.setRequiredLoginId( LoginId );
		obj = readCachedSecTentGrpMemb( pkey );
		return( obj );
	}

	@Override
	public List<ISecureSecTentGrpMembObj> readCachedSecTentGrpMembByTentGrpIdx( ICFKeyHash256 SecTentGrpId )
	{
		final String S_ProcName = "readCachedSecTentGrpMembByTentGrpIdx";
		ISecureSecTentGrpMembByTentGrpIdxKey key = schema.getSecureBackingStore().getSecureFactory().getFactorySecTentGrpMemb().newByTentGrpIdxKey();
		key.setRequiredSecTentGrpId( SecTentGrpId );
		ArrayList<ISecureSecTentGrpMembObj> arrayList = new ArrayList<ISecureSecTentGrpMembObj>();
		if( indexByTentGrpIdx != null ) {
			Map<ISecureSecTentGrpMembPKey, ISecureSecTentGrpMembObj> dict;
			if( indexByTentGrpIdx.containsKey( key ) ) {
				dict = indexByTentGrpIdx.get( key );
				int len = dict.size();
				ISecureSecTentGrpMembObj arr[] = new ISecureSecTentGrpMembObj[len];
				Iterator<ISecureSecTentGrpMembObj> valIter = dict.values().iterator();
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
			ISecureSecTentGrpMembObj obj;
			Iterator<ISecureSecTentGrpMembObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<ISecureSecTentGrpMembObj> cmp = new Comparator<ISecureSecTentGrpMembObj>() {
			@Override
			public int compare( ISecureSecTentGrpMembObj lhs, ISecureSecTentGrpMembObj rhs ) {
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
					ISecureSecTentGrpMembPKey lhsPKey = lhs.getPKey();
					ISecureSecTentGrpMembPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public List<ISecureSecTentGrpMembObj> readCachedSecTentGrpMembByUserIdx( String LoginId )
	{
		final String S_ProcName = "readCachedSecTentGrpMembByUserIdx";
		ISecureSecTentGrpMembByUserIdxKey key = schema.getSecureBackingStore().getSecureFactory().getFactorySecTentGrpMemb().newByUserIdxKey();
		key.setRequiredLoginId( LoginId );
		ArrayList<ISecureSecTentGrpMembObj> arrayList = new ArrayList<ISecureSecTentGrpMembObj>();
		if( indexByUserIdx != null ) {
			Map<ISecureSecTentGrpMembPKey, ISecureSecTentGrpMembObj> dict;
			if( indexByUserIdx.containsKey( key ) ) {
				dict = indexByUserIdx.get( key );
				int len = dict.size();
				ISecureSecTentGrpMembObj arr[] = new ISecureSecTentGrpMembObj[len];
				Iterator<ISecureSecTentGrpMembObj> valIter = dict.values().iterator();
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
			ISecureSecTentGrpMembObj obj;
			Iterator<ISecureSecTentGrpMembObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<ISecureSecTentGrpMembObj> cmp = new Comparator<ISecureSecTentGrpMembObj>() {
			@Override
			public int compare( ISecureSecTentGrpMembObj lhs, ISecureSecTentGrpMembObj rhs ) {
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
					ISecureSecTentGrpMembPKey lhsPKey = lhs.getPKey();
					ISecureSecTentGrpMembPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public void deepDisposeSecTentGrpMembByIdIdx( ICFKeyHash256 SecTentGrpId,
		String LoginId )
	{
		ISecureSecTentGrpMembObj obj = readCachedSecTentGrpMembByIdIdx( SecTentGrpId,
				LoginId );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public void deepDisposeSecTentGrpMembByTentGrpIdx( ICFKeyHash256 SecTentGrpId )
	{
		final String S_ProcName = "deepDisposeSecTentGrpMembByTentGrpIdx";
		ISecureSecTentGrpMembObj obj;
		List<ISecureSecTentGrpMembObj> arrayList = readCachedSecTentGrpMembByTentGrpIdx( SecTentGrpId );
		if( arrayList != null )  {
			Iterator<ISecureSecTentGrpMembObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeSecTentGrpMembByUserIdx( String LoginId )
	{
		final String S_ProcName = "deepDisposeSecTentGrpMembByUserIdx";
		ISecureSecTentGrpMembObj obj;
		List<ISecureSecTentGrpMembObj> arrayList = readCachedSecTentGrpMembByUserIdx( LoginId );
		if( arrayList != null )  {
			Iterator<ISecureSecTentGrpMembObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public ISecureSecTentGrpMembObj updateSecTentGrpMemb( ISecureSecTentGrpMembObj Obj ) {
		ISecureSecTentGrpMembObj obj = Obj;
		schema.getSecureBackingStore().getTableSecTentGrpMemb().updateSecTentGrpMemb( null,
			Obj.getSecTentGrpMembRec() );
		obj = (ISecureSecTentGrpMembObj)Obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public void deleteSecTentGrpMemb( ISecureSecTentGrpMembObj Obj ) {
		ISecureSecTentGrpMembObj obj = Obj;
		schema.getSecureBackingStore().getTableSecTentGrpMemb().deleteSecTentGrpMemb( null,
			obj.getSecTentGrpMembRec() );
		Obj.forget();
	}

	@Override
	public void deleteSecTentGrpMembByIdIdx( ICFKeyHash256 SecTentGrpId,
		String LoginId )
	{
		ISecureSecTentGrpMembObj obj = readSecTentGrpMemb(SecTentGrpId,
				LoginId);
		if( obj != null ) {
			ISecureSecTentGrpMembEditObj editObj = (ISecureSecTentGrpMembEditObj)obj.getEdit();
			boolean editStarted;
			if( editObj == null ) {
				editObj = (ISecureSecTentGrpMembEditObj)obj.beginEdit();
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
		deepDisposeSecTentGrpMembByIdIdx( SecTentGrpId,
				LoginId );
	}

	@Override
	public void deleteSecTentGrpMembByTentGrpIdx( ICFKeyHash256 SecTentGrpId )
	{
		ISecureSecTentGrpMembByTentGrpIdxKey key = schema.getSecureBackingStore().getSecureFactory().getFactorySecTentGrpMemb().newByTentGrpIdxKey();
		key.setRequiredSecTentGrpId( SecTentGrpId );
		if( indexByTentGrpIdx == null ) {
			indexByTentGrpIdx = new HashMap< ISecureSecTentGrpMembByTentGrpIdxKey,
				Map< ISecureSecTentGrpMembPKey, ISecureSecTentGrpMembObj > >();
		}
		if( indexByTentGrpIdx.containsKey( key ) ) {
			Map<ISecureSecTentGrpMembPKey, ISecureSecTentGrpMembObj> dict = indexByTentGrpIdx.get( key );
			schema.getSecureBackingStore().getTableSecTentGrpMemb().deleteSecTentGrpMembByTentGrpIdx( null,
				SecTentGrpId );
			Iterator<ISecureSecTentGrpMembObj> iter = dict.values().iterator();
			ISecureSecTentGrpMembObj obj;
			List<ISecureSecTentGrpMembObj> toForget = new LinkedList<ISecureSecTentGrpMembObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByTentGrpIdx.remove( key );
		}
		else {
			schema.getSecureBackingStore().getTableSecTentGrpMemb().deleteSecTentGrpMembByTentGrpIdx( null,
				SecTentGrpId );
		}
		deepDisposeSecTentGrpMembByTentGrpIdx( SecTentGrpId );
	}

	@Override
	public void deleteSecTentGrpMembByUserIdx( String LoginId )
	{
		ISecureSecTentGrpMembByUserIdxKey key = schema.getSecureBackingStore().getSecureFactory().getFactorySecTentGrpMemb().newByUserIdxKey();
		key.setRequiredLoginId( LoginId );
		if( indexByUserIdx == null ) {
			indexByUserIdx = new HashMap< ISecureSecTentGrpMembByUserIdxKey,
				Map< ISecureSecTentGrpMembPKey, ISecureSecTentGrpMembObj > >();
		}
		if( indexByUserIdx.containsKey( key ) ) {
			Map<ISecureSecTentGrpMembPKey, ISecureSecTentGrpMembObj> dict = indexByUserIdx.get( key );
			schema.getSecureBackingStore().getTableSecTentGrpMemb().deleteSecTentGrpMembByUserIdx( null,
				LoginId );
			Iterator<ISecureSecTentGrpMembObj> iter = dict.values().iterator();
			ISecureSecTentGrpMembObj obj;
			List<ISecureSecTentGrpMembObj> toForget = new LinkedList<ISecureSecTentGrpMembObj>();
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
			schema.getSecureBackingStore().getTableSecTentGrpMemb().deleteSecTentGrpMembByUserIdx( null,
				LoginId );
		}
		deepDisposeSecTentGrpMembByUserIdx( LoginId );
	}
}