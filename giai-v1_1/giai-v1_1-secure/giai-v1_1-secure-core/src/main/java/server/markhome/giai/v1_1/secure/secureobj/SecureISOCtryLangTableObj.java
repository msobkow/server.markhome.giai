// Description: Java 25 Table Object implementation for ISOCtryLang.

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

public class SecureISOCtryLangTableObj
	implements ISecureISOCtryLangTableObj
{
	protected IBusModelSchemaObj schema;
	protected static int runtimeClassCode = ISecureISOCtryLang.CLASS_CODE;
	protected static final int backingClassCode = ISecureISOCtryLang.CLASS_CODE;
	private Map<ISecureISOCtryLangPKey, ISecureISOCtryLangObj> members;
	private Map<ISecureISOCtryLangPKey, ISecureISOCtryLangObj> allISOCtryLang;
	private Map< ISecureISOCtryLangByCtryIdxKey,
		Map<ISecureISOCtryLangPKey, ISecureISOCtryLangObj > > indexByCtryIdx;
	private Map< ISecureISOCtryLangByLangIdxKey,
		Map<ISecureISOCtryLangPKey, ISecureISOCtryLangObj > > indexByLangIdx;
	public static String TABLE_NAME = "ISOCtryLang";
	public static String TABLE_DBNAME = "iso_cntrylng";

	public SecureISOCtryLangTableObj() {
		schema = null;
		members = new HashMap<ISecureISOCtryLangPKey, ISecureISOCtryLangObj>();
		allISOCtryLang = null;
		indexByCtryIdx = null;
		indexByLangIdx = null;
	}

	public SecureISOCtryLangTableObj( ISecureSchemaObj argSchema ) {
		schema = (IBusModelSchemaObj)argSchema;
		members = new HashMap<ISecureISOCtryLangPKey, ISecureISOCtryLangObj>();
		allISOCtryLang = null;
		indexByCtryIdx = null;
		indexByLangIdx = null;
	}
	
	/**
	 *	Get class code always returns the runtime class code for the objects, which is not stable until the application is done initializing and registering its objects.
	 *
	 *	@return runtime classcode
	 */ 
	@Override
	public int getClassCode() {
		return SecureISOCtryLangTableObj.getRuntimeClassCode();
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
			throw new CFArgumentUnderflowException(SecureISOCtryLangTableObj.class, "setRuntimeClassCode", 1, "argNewClassCode", argNewClassCode, 1);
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
		allISOCtryLang = null;
		indexByCtryIdx = null;
		indexByLangIdx = null;
		List<ISecureISOCtryLangObj> toForget = new LinkedList<ISecureISOCtryLangObj>();
		ISecureISOCtryLangObj cur = null;
		Iterator<ISecureISOCtryLangObj> iter = members.values().iterator();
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
	 *	SecureISOCtryLangObj.
	 */
	@Override
	public ISecureISOCtryLangObj newInstance() {
		ISecureISOCtryLangObj inst = new SecureISOCtryLangObj( schema );
		return( inst );
	}

	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	SecureISOCtryLangObj.
	 */
	@Override
	public ISecureISOCtryLangEditObj newEditInstance( ISecureISOCtryLangObj orig ) {
		ISecureISOCtryLangEditObj edit = new SecureISOCtryLangEditObj( orig );
		return( edit );
	}

	@Override
	public ISecureISOCtryLangObj constructByClassCode( int backingClassCode ) {
		ISecureISOCtryLangObj obj = null;
		if( backingClassCode == ISecureISOCtryLang.CLASS_CODE) {
			obj = ((ISecureSchemaObj)schema).getISOCtryLangTableObj().newInstance();
		}
		return( obj );
	}

	@Override
	public ISecureISOCtryLangObj realiseISOCtryLang( ISecureISOCtryLangObj Obj ) {
		ISecureISOCtryLangObj obj = Obj;
		ISecureISOCtryLangPKey pkey = obj.getPKey();
		ISecureISOCtryLangObj keepObj = null;
		if( members.containsKey( pkey ) && ( null != members.get( pkey ) ) ) {
			ISecureISOCtryLangObj existingObj = members.get( pkey );
			keepObj = existingObj;

			/*
			 *	We always rebind the data because if we're being called, some index has
			 *	been updated and is refreshing it's data, which may or may not have changed
			 */

			// Detach object from alternate and duplicate indexes, leave PKey alone

			if( indexByCtryIdx != null ) {
				ISecureISOCtryLangByCtryIdxKey keyCtryIdx =
					schema.getSecureBackingStore().getSecureFactory().getFactoryISOCtryLang().newByCtryIdxKey();
				keyCtryIdx.setRequiredISOCtryId( keepObj.getRequiredISOCtryId() );
				Map<ISecureISOCtryLangPKey, ISecureISOCtryLangObj > mapCtryIdx = indexByCtryIdx.get( keyCtryIdx );
				if( mapCtryIdx != null ) {
					mapCtryIdx.remove( keepObj.getPKey() );
					if( mapCtryIdx.size() <= 0 ) {
						indexByCtryIdx.remove( keyCtryIdx );
					}
				}
			}

			if( indexByLangIdx != null ) {
				ISecureISOCtryLangByLangIdxKey keyLangIdx =
					schema.getSecureBackingStore().getSecureFactory().getFactoryISOCtryLang().newByLangIdxKey();
				keyLangIdx.setRequiredISOLangId( keepObj.getRequiredISOLangId() );
				Map<ISecureISOCtryLangPKey, ISecureISOCtryLangObj > mapLangIdx = indexByLangIdx.get( keyLangIdx );
				if( mapLangIdx != null ) {
					mapLangIdx.remove( keepObj.getPKey() );
					if( mapLangIdx.size() <= 0 ) {
						indexByLangIdx.remove( keyLangIdx );
					}
				}
			}

			keepObj.setRec( Obj.getRec() );
			// Attach new object to alternate and duplicate indexes -- PKey stay stable

			if( indexByCtryIdx != null ) {
				ISecureISOCtryLangByCtryIdxKey keyCtryIdx =
					schema.getSecureBackingStore().getSecureFactory().getFactoryISOCtryLang().newByCtryIdxKey();
				keyCtryIdx.setRequiredISOCtryId( keepObj.getRequiredISOCtryId() );
				Map<ISecureISOCtryLangPKey, ISecureISOCtryLangObj > mapCtryIdx = indexByCtryIdx.get( keyCtryIdx );
				if( mapCtryIdx != null ) {
					mapCtryIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByLangIdx != null ) {
				ISecureISOCtryLangByLangIdxKey keyLangIdx =
					schema.getSecureBackingStore().getSecureFactory().getFactoryISOCtryLang().newByLangIdxKey();
				keyLangIdx.setRequiredISOLangId( keepObj.getRequiredISOLangId() );
				Map<ISecureISOCtryLangPKey, ISecureISOCtryLangObj > mapLangIdx = indexByLangIdx.get( keyLangIdx );
				if( mapLangIdx != null ) {
					mapLangIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( allISOCtryLang != null ) {
				allISOCtryLang.put( keepObj.getPKey(), keepObj );
			}
		}
		else {
			keepObj = obj;
			keepObj.setIsNew( false );

			// Attach new object to PKey, all, alternate, and duplicate indexes
			members.put( keepObj.getPKey(), keepObj );
			if( allISOCtryLang != null ) {
				allISOCtryLang.put( keepObj.getPKey(), keepObj );
			}

			if( indexByCtryIdx != null ) {
				ISecureISOCtryLangByCtryIdxKey keyCtryIdx =
					schema.getSecureBackingStore().getSecureFactory().getFactoryISOCtryLang().newByCtryIdxKey();
				keyCtryIdx.setRequiredISOCtryId( keepObj.getRequiredISOCtryId() );
				Map<ISecureISOCtryLangPKey, ISecureISOCtryLangObj > mapCtryIdx = indexByCtryIdx.get( keyCtryIdx );
				if( mapCtryIdx != null ) {
					mapCtryIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByLangIdx != null ) {
				ISecureISOCtryLangByLangIdxKey keyLangIdx =
					schema.getSecureBackingStore().getSecureFactory().getFactoryISOCtryLang().newByLangIdxKey();
				keyLangIdx.setRequiredISOLangId( keepObj.getRequiredISOLangId() );
				Map<ISecureISOCtryLangPKey, ISecureISOCtryLangObj > mapLangIdx = indexByLangIdx.get( keyLangIdx );
				if( mapLangIdx != null ) {
					mapLangIdx.put( keepObj.getPKey(), keepObj );
				}
			}

		}
		return( keepObj );
	}

	@Override
	public ISecureISOCtryLangObj createISOCtryLang( ISecureISOCtryLangObj Obj ) {
		ISecureISOCtryLangObj obj = Obj;
		ISecureISOCtryLang rec = obj.getISOCtryLangRec();
		schema.getSecureBackingStore().getTableISOCtryLang().createISOCtryLang(
			null,
			rec );
		obj.copyRecToPKey();
		obj = obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public ISecureISOCtryLangObj readISOCtryLang( ISecureISOCtryLangPKey pkey ) {
		return( readISOCtryLang( pkey, false ) );
	}

	@Override
	public ISecureISOCtryLangObj readISOCtryLang( ISecureISOCtryLangPKey pkey, boolean forceRead ) {
		ISecureISOCtryLangObj obj = null;
		if( ( ! forceRead ) && members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		else {
			ISecureISOCtryLang readRec = schema.getSecureBackingStore().getTableISOCtryLang().readDerivedByIdIdx( null,
						pkey.getRequiredISOCtryId(),
						pkey.getRequiredISOLangId() );
			if( readRec != null ) {
				obj = schema.getISOCtryLangTableObj().newInstance();
				obj.setPKey( readRec.getPKey() );
				obj.setRec( readRec );
				obj = (ISecureISOCtryLangObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public ISecureISOCtryLangObj readISOCtryLang( short ISOCtryId,
		short ISOLangId ) {
		return( readISOCtryLang( ISOCtryId,
			ISOLangId, false ) );
	}

	@Override
	public ISecureISOCtryLangObj readISOCtryLang( short ISOCtryId,
		short ISOLangId, boolean forceRead ) {
		ISecureISOCtryLangObj obj = null;
		ISecureISOCtryLang readRec = schema.getSecureBackingStore().getTableISOCtryLang().readDerivedByIdIdx( null,
			ISOCtryId,
			ISOLangId );
		if( readRec != null ) {
				obj = schema.getISOCtryLangTableObj().newInstance();
			obj.setPKey( readRec.getPKey() );
			obj.setRec( readRec );
			obj = (ISecureISOCtryLangObj)obj.realise();
		}
		return( obj );
	}

	@Override
	public ISecureISOCtryLangObj readCachedISOCtryLang( ISecureISOCtryLangPKey pkey ) {
		ISecureISOCtryLangObj obj = null;
		if( members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		return( obj );
	}

	@Override
	public void reallyDeepDisposeISOCtryLang( ISecureISOCtryLangObj obj )
	{
		final String S_ProcName = "SecureISOCtryLangTableObj.reallyDeepDisposeISOCtryLang() ";
		String classCode;
		if( obj == null ) {
			return;
		}
		ISecureISOCtryLangPKey pkey = obj.getPKey();
		ISecureISOCtryLangObj existing = readCachedISOCtryLang( pkey );
		if( existing == null ) {
			return;
		}
		members.remove( pkey );
		ISecureISOCtryLangByCtryIdxKey keyCtryIdx = schema.getSecureBackingStore().getSecureFactory().getFactoryISOCtryLang().newByCtryIdxKey();
		keyCtryIdx.setRequiredISOCtryId( existing.getRequiredISOCtryId() );

		ISecureISOCtryLangByLangIdxKey keyLangIdx = schema.getSecureBackingStore().getSecureFactory().getFactoryISOCtryLang().newByLangIdxKey();
		keyLangIdx.setRequiredISOLangId( existing.getRequiredISOLangId() );



		if( indexByCtryIdx != null ) {
			if( indexByCtryIdx.containsKey( keyCtryIdx ) ) {
				indexByCtryIdx.get( keyCtryIdx ).remove( pkey );
				if( indexByCtryIdx.get( keyCtryIdx ).size() <= 0 ) {
					indexByCtryIdx.remove( keyCtryIdx );
				}
			}
		}

		if( indexByLangIdx != null ) {
			if( indexByLangIdx.containsKey( keyLangIdx ) ) {
				indexByLangIdx.get( keyLangIdx ).remove( pkey );
				if( indexByLangIdx.get( keyLangIdx ).size() <= 0 ) {
					indexByLangIdx.remove( keyLangIdx );
				}
			}
		}


	}
	@Override
	public void deepDisposeISOCtryLang( ISecureISOCtryLangPKey pkey ) {
		ISecureISOCtryLangObj obj = readCachedISOCtryLang( pkey );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public ISecureISOCtryLangObj lockISOCtryLang( ISecureISOCtryLangPKey pkey ) {
		ISecureISOCtryLangObj locked = null;
		ISecureISOCtryLang lockRec = schema.getSecureBackingStore().getTableISOCtryLang().lockDerived( null, pkey );
		if( lockRec != null ) {
				locked = schema.getISOCtryLangTableObj().newInstance();
			locked.setRec( lockRec );
			locked.setPKey( lockRec.getPKey() );
			locked = (ISecureISOCtryLangObj)locked.realise();
		}
		else {
			throw new CFCollisionDetectedException( getClass(), "lockISOCtryLang", pkey );
		}
		return( locked );
	}

	@Override
	public List<ISecureISOCtryLangObj> readAllISOCtryLang() {
		return( readAllISOCtryLang( false ) );
	}

	@Override
	public List<ISecureISOCtryLangObj> readAllISOCtryLang( boolean forceRead ) {
		final String S_ProcName = "readAllISOCtryLang";
		if( ( allISOCtryLang == null ) || forceRead ) {
			Map<ISecureISOCtryLangPKey, ISecureISOCtryLangObj> map = new HashMap<ISecureISOCtryLangPKey,ISecureISOCtryLangObj>();
			allISOCtryLang = map;
			ISecureISOCtryLang[] recList = schema.getSecureBackingStore().getTableISOCtryLang().readAllDerived( null );
			ISecureISOCtryLang rec;
			ISecureISOCtryLangObj obj;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				ISecureISOCtryLangObj realised = (ISecureISOCtryLangObj)obj.realise();
			}
		}
		int len = allISOCtryLang.size();
		ISecureISOCtryLangObj arr[] = new ISecureISOCtryLangObj[len];
		Iterator<ISecureISOCtryLangObj> valIter = allISOCtryLang.values().iterator();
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
		ArrayList<ISecureISOCtryLangObj> arrayList = new ArrayList<ISecureISOCtryLangObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<ISecureISOCtryLangObj> cmp = new Comparator<ISecureISOCtryLangObj>() {
			@Override
			public int compare( ISecureISOCtryLangObj lhs, ISecureISOCtryLangObj rhs ) {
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
					ISecureISOCtryLangPKey lhsPKey = lhs.getPKey();
					ISecureISOCtryLangPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<ISecureISOCtryLangObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<ISecureISOCtryLangObj> readCachedAllISOCtryLang() {
		final String S_ProcName = "readCachedAllISOCtryLang";
		ArrayList<ISecureISOCtryLangObj> arrayList = new ArrayList<ISecureISOCtryLangObj>();
		if( allISOCtryLang != null ) {
			int len = allISOCtryLang.size();
			ISecureISOCtryLangObj arr[] = new ISecureISOCtryLangObj[len];
			Iterator<ISecureISOCtryLangObj> valIter = allISOCtryLang.values().iterator();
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
		Comparator<ISecureISOCtryLangObj> cmp = new Comparator<ISecureISOCtryLangObj>() {
			public int compare( ISecureISOCtryLangObj lhs, ISecureISOCtryLangObj rhs ) {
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
					ISecureISOCtryLangPKey lhsPKey = lhs.getPKey();
					ISecureISOCtryLangPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public ISecureISOCtryLangObj readISOCtryLangByIdIdx( short ISOCtryId,
		short ISOLangId )
	{
		return( readISOCtryLangByIdIdx( ISOCtryId,
			ISOLangId,
			false ) );
	}

	@Override
	public ISecureISOCtryLangObj readISOCtryLangByIdIdx( short ISOCtryId,
		short ISOLangId, boolean forceRead )
	{
		ISecureISOCtryLangPKey pkey = schema.getSecureBackingStore().getSecureFactory().getFactoryISOCtryLang().newPKey();
		pkey.setRequiredISOCtryId( ISOCtryId );
		pkey.setRequiredISOLangId( ISOLangId );
		ISecureISOCtryLangObj obj = readISOCtryLang( pkey, forceRead );
		return( obj );
	}

	@Override
	public List<ISecureISOCtryLangObj> readISOCtryLangByCtryIdx( short ISOCtryId )
	{
		return( readISOCtryLangByCtryIdx( ISOCtryId,
			false ) );
	}

	@Override
	public List<ISecureISOCtryLangObj> readISOCtryLangByCtryIdx( short ISOCtryId,
		boolean forceRead )
	{
		final String S_ProcName = "readISOCtryLangByCtryIdx";
		ISecureISOCtryLangByCtryIdxKey key = schema.getSecureBackingStore().getSecureFactory().getFactoryISOCtryLang().newByCtryIdxKey();
		key.setRequiredISOCtryId( ISOCtryId );
		Map<ISecureISOCtryLangPKey, ISecureISOCtryLangObj> dict;
		if( indexByCtryIdx == null ) {
			indexByCtryIdx = new HashMap< ISecureISOCtryLangByCtryIdxKey,
				Map< ISecureISOCtryLangPKey, ISecureISOCtryLangObj > >();
		}
		if( ( ! forceRead ) && indexByCtryIdx.containsKey( key ) ) {
			dict = indexByCtryIdx.get( key );
		}
		else {
			dict = new HashMap<ISecureISOCtryLangPKey, ISecureISOCtryLangObj>();
			ISecureISOCtryLangObj obj;
			ISecureISOCtryLang[] recList = schema.getSecureBackingStore().getTableISOCtryLang().readDerivedByCtryIdx( null,
				ISOCtryId );
			ISecureISOCtryLang rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = schema.getISOCtryLangTableObj().newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				ISecureISOCtryLangObj realised = (ISecureISOCtryLangObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByCtryIdx.put( key, dict );
		}
		int len = dict.size();
		ISecureISOCtryLangObj arr[] = new ISecureISOCtryLangObj[len];
		Iterator<ISecureISOCtryLangObj> valIter = dict.values().iterator();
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
		ArrayList<ISecureISOCtryLangObj> arrayList = new ArrayList<ISecureISOCtryLangObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<ISecureISOCtryLangObj> cmp = new Comparator<ISecureISOCtryLangObj>() {
			@Override
			public int compare( ISecureISOCtryLangObj lhs, ISecureISOCtryLangObj rhs ) {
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
					ISecureISOCtryLangPKey lhsPKey = lhs.getPKey();
					ISecureISOCtryLangPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<ISecureISOCtryLangObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<ISecureISOCtryLangObj> readISOCtryLangByLangIdx( short ISOLangId )
	{
		return( readISOCtryLangByLangIdx( ISOLangId,
			false ) );
	}

	@Override
	public List<ISecureISOCtryLangObj> readISOCtryLangByLangIdx( short ISOLangId,
		boolean forceRead )
	{
		final String S_ProcName = "readISOCtryLangByLangIdx";
		ISecureISOCtryLangByLangIdxKey key = schema.getSecureBackingStore().getSecureFactory().getFactoryISOCtryLang().newByLangIdxKey();
		key.setRequiredISOLangId( ISOLangId );
		Map<ISecureISOCtryLangPKey, ISecureISOCtryLangObj> dict;
		if( indexByLangIdx == null ) {
			indexByLangIdx = new HashMap< ISecureISOCtryLangByLangIdxKey,
				Map< ISecureISOCtryLangPKey, ISecureISOCtryLangObj > >();
		}
		if( ( ! forceRead ) && indexByLangIdx.containsKey( key ) ) {
			dict = indexByLangIdx.get( key );
		}
		else {
			dict = new HashMap<ISecureISOCtryLangPKey, ISecureISOCtryLangObj>();
			ISecureISOCtryLangObj obj;
			ISecureISOCtryLang[] recList = schema.getSecureBackingStore().getTableISOCtryLang().readDerivedByLangIdx( null,
				ISOLangId );
			ISecureISOCtryLang rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = schema.getISOCtryLangTableObj().newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				ISecureISOCtryLangObj realised = (ISecureISOCtryLangObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByLangIdx.put( key, dict );
		}
		int len = dict.size();
		ISecureISOCtryLangObj arr[] = new ISecureISOCtryLangObj[len];
		Iterator<ISecureISOCtryLangObj> valIter = dict.values().iterator();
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
		ArrayList<ISecureISOCtryLangObj> arrayList = new ArrayList<ISecureISOCtryLangObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<ISecureISOCtryLangObj> cmp = new Comparator<ISecureISOCtryLangObj>() {
			@Override
			public int compare( ISecureISOCtryLangObj lhs, ISecureISOCtryLangObj rhs ) {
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
					ISecureISOCtryLangPKey lhsPKey = lhs.getPKey();
					ISecureISOCtryLangPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<ISecureISOCtryLangObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public ISecureISOCtryLangObj readCachedISOCtryLangByIdIdx( short ISOCtryId,
		short ISOLangId )
	{
		ISecureISOCtryLangObj obj = null;
		ISecureISOCtryLangPKey pkey = schema.getSecureBackingStore().getSecureFactory().getFactoryISOCtryLang().newPKey();
		pkey.setRequiredISOCtryId( ISOCtryId );
		pkey.setRequiredISOLangId( ISOLangId );
		pkey.setRequiredISOCtryId( ISOCtryId );
		pkey.setRequiredISOLangId( ISOLangId );
		obj = readCachedISOCtryLang( pkey );
		return( obj );
	}

	@Override
	public List<ISecureISOCtryLangObj> readCachedISOCtryLangByCtryIdx( short ISOCtryId )
	{
		final String S_ProcName = "readCachedISOCtryLangByCtryIdx";
		ISecureISOCtryLangByCtryIdxKey key = schema.getSecureBackingStore().getSecureFactory().getFactoryISOCtryLang().newByCtryIdxKey();
		key.setRequiredISOCtryId( ISOCtryId );
		ArrayList<ISecureISOCtryLangObj> arrayList = new ArrayList<ISecureISOCtryLangObj>();
		if( indexByCtryIdx != null ) {
			Map<ISecureISOCtryLangPKey, ISecureISOCtryLangObj> dict;
			if( indexByCtryIdx.containsKey( key ) ) {
				dict = indexByCtryIdx.get( key );
				int len = dict.size();
				ISecureISOCtryLangObj arr[] = new ISecureISOCtryLangObj[len];
				Iterator<ISecureISOCtryLangObj> valIter = dict.values().iterator();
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
			ISecureISOCtryLangObj obj;
			Iterator<ISecureISOCtryLangObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<ISecureISOCtryLangObj> cmp = new Comparator<ISecureISOCtryLangObj>() {
			@Override
			public int compare( ISecureISOCtryLangObj lhs, ISecureISOCtryLangObj rhs ) {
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
					ISecureISOCtryLangPKey lhsPKey = lhs.getPKey();
					ISecureISOCtryLangPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public List<ISecureISOCtryLangObj> readCachedISOCtryLangByLangIdx( short ISOLangId )
	{
		final String S_ProcName = "readCachedISOCtryLangByLangIdx";
		ISecureISOCtryLangByLangIdxKey key = schema.getSecureBackingStore().getSecureFactory().getFactoryISOCtryLang().newByLangIdxKey();
		key.setRequiredISOLangId( ISOLangId );
		ArrayList<ISecureISOCtryLangObj> arrayList = new ArrayList<ISecureISOCtryLangObj>();
		if( indexByLangIdx != null ) {
			Map<ISecureISOCtryLangPKey, ISecureISOCtryLangObj> dict;
			if( indexByLangIdx.containsKey( key ) ) {
				dict = indexByLangIdx.get( key );
				int len = dict.size();
				ISecureISOCtryLangObj arr[] = new ISecureISOCtryLangObj[len];
				Iterator<ISecureISOCtryLangObj> valIter = dict.values().iterator();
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
			ISecureISOCtryLangObj obj;
			Iterator<ISecureISOCtryLangObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<ISecureISOCtryLangObj> cmp = new Comparator<ISecureISOCtryLangObj>() {
			@Override
			public int compare( ISecureISOCtryLangObj lhs, ISecureISOCtryLangObj rhs ) {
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
					ISecureISOCtryLangPKey lhsPKey = lhs.getPKey();
					ISecureISOCtryLangPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public void deepDisposeISOCtryLangByIdIdx( short ISOCtryId,
		short ISOLangId )
	{
		ISecureISOCtryLangObj obj = readCachedISOCtryLangByIdIdx( ISOCtryId,
				ISOLangId );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public void deepDisposeISOCtryLangByCtryIdx( short ISOCtryId )
	{
		final String S_ProcName = "deepDisposeISOCtryLangByCtryIdx";
		ISecureISOCtryLangObj obj;
		List<ISecureISOCtryLangObj> arrayList = readCachedISOCtryLangByCtryIdx( ISOCtryId );
		if( arrayList != null )  {
			Iterator<ISecureISOCtryLangObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeISOCtryLangByLangIdx( short ISOLangId )
	{
		final String S_ProcName = "deepDisposeISOCtryLangByLangIdx";
		ISecureISOCtryLangObj obj;
		List<ISecureISOCtryLangObj> arrayList = readCachedISOCtryLangByLangIdx( ISOLangId );
		if( arrayList != null )  {
			Iterator<ISecureISOCtryLangObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public ISecureISOCtryLangObj updateISOCtryLang( ISecureISOCtryLangObj Obj ) {
		ISecureISOCtryLangObj obj = Obj;
		schema.getSecureBackingStore().getTableISOCtryLang().updateISOCtryLang( null,
			Obj.getISOCtryLangRec() );
		obj = (ISecureISOCtryLangObj)Obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public void deleteISOCtryLang( ISecureISOCtryLangObj Obj ) {
		ISecureISOCtryLangObj obj = Obj;
		schema.getSecureBackingStore().getTableISOCtryLang().deleteISOCtryLang( null,
			obj.getISOCtryLangRec() );
		Obj.forget();
	}

	@Override
	public void deleteISOCtryLangByIdIdx( short ISOCtryId,
		short ISOLangId )
	{
		ISecureISOCtryLangObj obj = readISOCtryLang(ISOCtryId,
				ISOLangId);
		if( obj != null ) {
			ISecureISOCtryLangEditObj editObj = (ISecureISOCtryLangEditObj)obj.getEdit();
			boolean editStarted;
			if( editObj == null ) {
				editObj = (ISecureISOCtryLangEditObj)obj.beginEdit();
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
		deepDisposeISOCtryLangByIdIdx( ISOCtryId,
				ISOLangId );
	}

	@Override
	public void deleteISOCtryLangByCtryIdx( short ISOCtryId )
	{
		ISecureISOCtryLangByCtryIdxKey key = schema.getSecureBackingStore().getSecureFactory().getFactoryISOCtryLang().newByCtryIdxKey();
		key.setRequiredISOCtryId( ISOCtryId );
		if( indexByCtryIdx == null ) {
			indexByCtryIdx = new HashMap< ISecureISOCtryLangByCtryIdxKey,
				Map< ISecureISOCtryLangPKey, ISecureISOCtryLangObj > >();
		}
		if( indexByCtryIdx.containsKey( key ) ) {
			Map<ISecureISOCtryLangPKey, ISecureISOCtryLangObj> dict = indexByCtryIdx.get( key );
			schema.getSecureBackingStore().getTableISOCtryLang().deleteISOCtryLangByCtryIdx( null,
				ISOCtryId );
			Iterator<ISecureISOCtryLangObj> iter = dict.values().iterator();
			ISecureISOCtryLangObj obj;
			List<ISecureISOCtryLangObj> toForget = new LinkedList<ISecureISOCtryLangObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByCtryIdx.remove( key );
		}
		else {
			schema.getSecureBackingStore().getTableISOCtryLang().deleteISOCtryLangByCtryIdx( null,
				ISOCtryId );
		}
		deepDisposeISOCtryLangByCtryIdx( ISOCtryId );
	}

	@Override
	public void deleteISOCtryLangByLangIdx( short ISOLangId )
	{
		ISecureISOCtryLangByLangIdxKey key = schema.getSecureBackingStore().getSecureFactory().getFactoryISOCtryLang().newByLangIdxKey();
		key.setRequiredISOLangId( ISOLangId );
		if( indexByLangIdx == null ) {
			indexByLangIdx = new HashMap< ISecureISOCtryLangByLangIdxKey,
				Map< ISecureISOCtryLangPKey, ISecureISOCtryLangObj > >();
		}
		if( indexByLangIdx.containsKey( key ) ) {
			Map<ISecureISOCtryLangPKey, ISecureISOCtryLangObj> dict = indexByLangIdx.get( key );
			schema.getSecureBackingStore().getTableISOCtryLang().deleteISOCtryLangByLangIdx( null,
				ISOLangId );
			Iterator<ISecureISOCtryLangObj> iter = dict.values().iterator();
			ISecureISOCtryLangObj obj;
			List<ISecureISOCtryLangObj> toForget = new LinkedList<ISecureISOCtryLangObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByLangIdx.remove( key );
		}
		else {
			schema.getSecureBackingStore().getTableISOCtryLang().deleteISOCtryLangByLangIdx( null,
				ISOLangId );
		}
		deepDisposeISOCtryLangByLangIdx( ISOLangId );
	}
}