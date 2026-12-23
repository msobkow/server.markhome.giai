// Description: Java 25 Table Object implementation for SecForm.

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

public class GiKbSecFormTableObj
	implements IGiKbSecFormTableObj
{
	protected IGiKbSchemaObj schema;
	protected static int runtimeClassCode = IGiKbSecForm.CLASS_CODE;
	protected static final int backingClassCode = IGiKbSecForm.CLASS_CODE;
	private Map<IGiKbSecFormPKey, IGiKbSecFormObj> members;
	private Map<IGiKbSecFormPKey, IGiKbSecFormObj> allSecForm;
	private Map< IGiKbSecFormByClusterIdxKey,
		Map<IGiKbSecFormPKey, IGiKbSecFormObj > > indexByClusterIdx;
	private Map< IGiKbSecFormBySecAppIdxKey,
		Map<IGiKbSecFormPKey, IGiKbSecFormObj > > indexBySecAppIdx;
	private Map< IGiKbSecFormByUJEEServletIdxKey,
		IGiKbSecFormObj > indexByUJEEServletIdx;
	public static String TABLE_NAME = "SecForm";
	public static String TABLE_DBNAME = "secform";

	public GiKbSecFormTableObj() {
		schema = null;
		members = new HashMap<IGiKbSecFormPKey, IGiKbSecFormObj>();
		allSecForm = null;
		indexByClusterIdx = null;
		indexBySecAppIdx = null;
		indexByUJEEServletIdx = null;
	}

	public GiKbSecFormTableObj( IGiKbSchemaObj argSchema ) {
		schema = (IGiKbSchemaObj)argSchema;
		members = new HashMap<IGiKbSecFormPKey, IGiKbSecFormObj>();
		allSecForm = null;
		indexByClusterIdx = null;
		indexBySecAppIdx = null;
		indexByUJEEServletIdx = null;
	}
	
	/**
	 *	Get class code always returns the runtime class code for the objects, which is not stable until the application is done initializing and registering its objects.
	 *
	 *	@return runtime classcode
	 */ 
	@Override
	public int getClassCode() {
		return GiKbSecFormTableObj.getRuntimeClassCode();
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
			throw new CFArgumentUnderflowException(GiKbSecFormTableObj.class, "setRuntimeClassCode", 1, "argNewClassCode", argNewClassCode, 1);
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
		allSecForm = null;
		indexByClusterIdx = null;
		indexBySecAppIdx = null;
		indexByUJEEServletIdx = null;
		List<IGiKbSecFormObj> toForget = new LinkedList<IGiKbSecFormObj>();
		IGiKbSecFormObj cur = null;
		Iterator<IGiKbSecFormObj> iter = members.values().iterator();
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
	 *	GiKbSecFormObj.
	 */
	@Override
	public IGiKbSecFormObj newInstance() {
		IGiKbSecFormObj inst = new GiKbSecFormObj( schema );
		return( inst );
	}

	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	GiKbSecFormObj.
	 */
	@Override
	public IGiKbSecFormEditObj newEditInstance( IGiKbSecFormObj orig ) {
		IGiKbSecFormEditObj edit = new GiKbSecFormEditObj( orig );
		return( edit );
	}

	@Override
	public IGiKbSecFormObj constructByClassCode( int backingClassCode ) {
		IGiKbSecFormObj obj = null;
		if( backingClassCode == IGiKbSecForm.CLASS_CODE) {
			obj = ((IGiKbSchemaObj)schema).getSecFormTableObj().newInstance();
		}
		return( obj );
	}

	@Override
	public IGiKbSecFormObj realiseSecForm( IGiKbSecFormObj Obj ) {
		IGiKbSecFormObj obj = Obj;
		IGiKbSecFormPKey pkey = obj.getPKey();
		IGiKbSecFormObj keepObj = null;
		if( members.containsKey( pkey ) && ( null != members.get( pkey ) ) ) {
			IGiKbSecFormObj existingObj = members.get( pkey );
			keepObj = existingObj;

			/*
			 *	We always rebind the data because if we're being called, some index has
			 *	been updated and is refreshing it's data, which may or may not have changed
			 */

			// Detach object from alternate and duplicate indexes, leave PKey alone

			if( indexByClusterIdx != null ) {
				IGiKbSecFormByClusterIdxKey keyClusterIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecForm().newByClusterIdxKey();
				keyClusterIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				Map<IGiKbSecFormPKey, IGiKbSecFormObj > mapClusterIdx = indexByClusterIdx.get( keyClusterIdx );
				if( mapClusterIdx != null ) {
					mapClusterIdx.remove( keepObj.getPKey() );
					if( mapClusterIdx.size() <= 0 ) {
						indexByClusterIdx.remove( keyClusterIdx );
					}
				}
			}

			if( indexBySecAppIdx != null ) {
				IGiKbSecFormBySecAppIdxKey keySecAppIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecForm().newBySecAppIdxKey();
				keySecAppIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				keySecAppIdx.setRequiredSecAppId( keepObj.getRequiredSecAppId() );
				Map<IGiKbSecFormPKey, IGiKbSecFormObj > mapSecAppIdx = indexBySecAppIdx.get( keySecAppIdx );
				if( mapSecAppIdx != null ) {
					mapSecAppIdx.remove( keepObj.getPKey() );
					if( mapSecAppIdx.size() <= 0 ) {
						indexBySecAppIdx.remove( keySecAppIdx );
					}
				}
			}

			if( indexByUJEEServletIdx != null ) {
				IGiKbSecFormByUJEEServletIdxKey keyUJEEServletIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecForm().newByUJEEServletIdxKey();
				keyUJEEServletIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				keyUJEEServletIdx.setRequiredSecAppId( keepObj.getRequiredSecAppId() );
				keyUJEEServletIdx.setRequiredJEEServletMapName( keepObj.getRequiredJEEServletMapName() );
				indexByUJEEServletIdx.remove( keyUJEEServletIdx );
			}

			keepObj.setRec( Obj.getRec() );
			// Attach new object to alternate and duplicate indexes -- PKey stay stable

			if( indexByClusterIdx != null ) {
				IGiKbSecFormByClusterIdxKey keyClusterIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecForm().newByClusterIdxKey();
				keyClusterIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				Map<IGiKbSecFormPKey, IGiKbSecFormObj > mapClusterIdx = indexByClusterIdx.get( keyClusterIdx );
				if( mapClusterIdx != null ) {
					mapClusterIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexBySecAppIdx != null ) {
				IGiKbSecFormBySecAppIdxKey keySecAppIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecForm().newBySecAppIdxKey();
				keySecAppIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				keySecAppIdx.setRequiredSecAppId( keepObj.getRequiredSecAppId() );
				Map<IGiKbSecFormPKey, IGiKbSecFormObj > mapSecAppIdx = indexBySecAppIdx.get( keySecAppIdx );
				if( mapSecAppIdx != null ) {
					mapSecAppIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByUJEEServletIdx != null ) {
				IGiKbSecFormByUJEEServletIdxKey keyUJEEServletIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecForm().newByUJEEServletIdxKey();
				keyUJEEServletIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				keyUJEEServletIdx.setRequiredSecAppId( keepObj.getRequiredSecAppId() );
				keyUJEEServletIdx.setRequiredJEEServletMapName( keepObj.getRequiredJEEServletMapName() );
				indexByUJEEServletIdx.put( keyUJEEServletIdx, keepObj );
			}

			if( allSecForm != null ) {
				allSecForm.put( keepObj.getPKey(), keepObj );
			}
		}
		else {
			keepObj = obj;
			keepObj.setIsNew( false );

			// Attach new object to PKey, all, alternate, and duplicate indexes
			members.put( keepObj.getPKey(), keepObj );
			if( allSecForm != null ) {
				allSecForm.put( keepObj.getPKey(), keepObj );
			}

			if( indexByClusterIdx != null ) {
				IGiKbSecFormByClusterIdxKey keyClusterIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecForm().newByClusterIdxKey();
				keyClusterIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				Map<IGiKbSecFormPKey, IGiKbSecFormObj > mapClusterIdx = indexByClusterIdx.get( keyClusterIdx );
				if( mapClusterIdx != null ) {
					mapClusterIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexBySecAppIdx != null ) {
				IGiKbSecFormBySecAppIdxKey keySecAppIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecForm().newBySecAppIdxKey();
				keySecAppIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				keySecAppIdx.setRequiredSecAppId( keepObj.getRequiredSecAppId() );
				Map<IGiKbSecFormPKey, IGiKbSecFormObj > mapSecAppIdx = indexBySecAppIdx.get( keySecAppIdx );
				if( mapSecAppIdx != null ) {
					mapSecAppIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByUJEEServletIdx != null ) {
				IGiKbSecFormByUJEEServletIdxKey keyUJEEServletIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecForm().newByUJEEServletIdxKey();
				keyUJEEServletIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				keyUJEEServletIdx.setRequiredSecAppId( keepObj.getRequiredSecAppId() );
				keyUJEEServletIdx.setRequiredJEEServletMapName( keepObj.getRequiredJEEServletMapName() );
				indexByUJEEServletIdx.put( keyUJEEServletIdx, keepObj );
			}

		}
		return( keepObj );
	}

	@Override
	public IGiKbSecFormObj createSecForm( IGiKbSecFormObj Obj ) {
		IGiKbSecFormObj obj = Obj;
		IGiKbSecForm rec = obj.getSecFormRec();
		schema.getGiKbBackingStore().getTableSecForm().createSecForm(
			null,
			rec );
		obj.copyRecToPKey();
		obj = obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public IGiKbSecFormObj readSecForm( IGiKbSecFormPKey pkey ) {
		return( readSecForm( pkey, false ) );
	}

	@Override
	public IGiKbSecFormObj readSecForm( IGiKbSecFormPKey pkey, boolean forceRead ) {
		IGiKbSecFormObj obj = null;
		if( ( ! forceRead ) && members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		else {
			IGiKbSecForm readRec = schema.getGiKbBackingStore().getTableSecForm().readDerivedByIdIdx( null,
						pkey.getRequiredClusterId(),
						pkey.getRequiredSecFormId() );
			if( readRec != null ) {
				obj = schema.getSecFormTableObj().newInstance();
				obj.setPKey( readRec.getPKey() );
				obj.setRec( readRec );
				obj = (IGiKbSecFormObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IGiKbSecFormObj readSecForm( long ClusterId,
		int SecFormId ) {
		return( readSecForm( ClusterId,
			SecFormId, false ) );
	}

	@Override
	public IGiKbSecFormObj readSecForm( long ClusterId,
		int SecFormId, boolean forceRead ) {
		IGiKbSecFormObj obj = null;
		IGiKbSecForm readRec = schema.getGiKbBackingStore().getTableSecForm().readDerivedByIdIdx( null,
			ClusterId,
			SecFormId );
		if( readRec != null ) {
				obj = schema.getSecFormTableObj().newInstance();
			obj.setPKey( readRec.getPKey() );
			obj.setRec( readRec );
			obj = (IGiKbSecFormObj)obj.realise();
		}
		return( obj );
	}

	@Override
	public IGiKbSecFormObj readCachedSecForm( IGiKbSecFormPKey pkey ) {
		IGiKbSecFormObj obj = null;
		if( members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		return( obj );
	}

	@Override
	public void reallyDeepDisposeSecForm( IGiKbSecFormObj obj )
	{
		final String S_ProcName = "GiKbSecFormTableObj.reallyDeepDisposeSecForm() ";
		String classCode;
		if( obj == null ) {
			return;
		}
		IGiKbSecFormPKey pkey = obj.getPKey();
		IGiKbSecFormObj existing = readCachedSecForm( pkey );
		if( existing == null ) {
			return;
		}
		members.remove( pkey );
		IGiKbSecFormByClusterIdxKey keyClusterIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecForm().newByClusterIdxKey();
		keyClusterIdx.setRequiredClusterId( existing.getRequiredClusterId() );

		IGiKbSecFormBySecAppIdxKey keySecAppIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecForm().newBySecAppIdxKey();
		keySecAppIdx.setRequiredClusterId( existing.getRequiredClusterId() );
		keySecAppIdx.setRequiredSecAppId( existing.getRequiredSecAppId() );

		IGiKbSecFormByUJEEServletIdxKey keyUJEEServletIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecForm().newByUJEEServletIdxKey();
		keyUJEEServletIdx.setRequiredClusterId( existing.getRequiredClusterId() );
		keyUJEEServletIdx.setRequiredSecAppId( existing.getRequiredSecAppId() );
		keyUJEEServletIdx.setRequiredJEEServletMapName( existing.getRequiredJEEServletMapName() );



		if( indexByClusterIdx != null ) {
			if( indexByClusterIdx.containsKey( keyClusterIdx ) ) {
				indexByClusterIdx.get( keyClusterIdx ).remove( pkey );
				if( indexByClusterIdx.get( keyClusterIdx ).size() <= 0 ) {
					indexByClusterIdx.remove( keyClusterIdx );
				}
			}
		}

		if( indexBySecAppIdx != null ) {
			if( indexBySecAppIdx.containsKey( keySecAppIdx ) ) {
				indexBySecAppIdx.get( keySecAppIdx ).remove( pkey );
				if( indexBySecAppIdx.get( keySecAppIdx ).size() <= 0 ) {
					indexBySecAppIdx.remove( keySecAppIdx );
				}
			}
		}

		if( indexByUJEEServletIdx != null ) {
			indexByUJEEServletIdx.remove( keyUJEEServletIdx );
		}


	}
	@Override
	public void deepDisposeSecForm( IGiKbSecFormPKey pkey ) {
		IGiKbSecFormObj obj = readCachedSecForm( pkey );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public IGiKbSecFormObj lockSecForm( IGiKbSecFormPKey pkey ) {
		IGiKbSecFormObj locked = null;
		IGiKbSecForm lockRec = schema.getGiKbBackingStore().getTableSecForm().lockDerived( null, pkey );
		if( lockRec != null ) {
				locked = schema.getSecFormTableObj().newInstance();
			locked.setRec( lockRec );
			locked.setPKey( lockRec.getPKey() );
			locked = (IGiKbSecFormObj)locked.realise();
		}
		else {
			throw new CFCollisionDetectedException( getClass(), "lockSecForm", pkey );
		}
		return( locked );
	}

	@Override
	public List<IGiKbSecFormObj> readAllSecForm() {
		return( readAllSecForm( false ) );
	}

	@Override
	public List<IGiKbSecFormObj> readAllSecForm( boolean forceRead ) {
		final String S_ProcName = "readAllSecForm";
		if( ( allSecForm == null ) || forceRead ) {
			Map<IGiKbSecFormPKey, IGiKbSecFormObj> map = new HashMap<IGiKbSecFormPKey,IGiKbSecFormObj>();
			allSecForm = map;
			IGiKbSecForm[] recList = schema.getGiKbBackingStore().getTableSecForm().readAllDerived( null );
			IGiKbSecForm rec;
			IGiKbSecFormObj obj;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbSecFormObj realised = (IGiKbSecFormObj)obj.realise();
			}
		}
		int len = allSecForm.size();
		IGiKbSecFormObj arr[] = new IGiKbSecFormObj[len];
		Iterator<IGiKbSecFormObj> valIter = allSecForm.values().iterator();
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
		ArrayList<IGiKbSecFormObj> arrayList = new ArrayList<IGiKbSecFormObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbSecFormObj> cmp = new Comparator<IGiKbSecFormObj>() {
			@Override
			public int compare( IGiKbSecFormObj lhs, IGiKbSecFormObj rhs ) {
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
					IGiKbSecFormPKey lhsPKey = lhs.getPKey();
					IGiKbSecFormPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbSecFormObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbSecFormObj> readCachedAllSecForm() {
		final String S_ProcName = "readCachedAllSecForm";
		ArrayList<IGiKbSecFormObj> arrayList = new ArrayList<IGiKbSecFormObj>();
		if( allSecForm != null ) {
			int len = allSecForm.size();
			IGiKbSecFormObj arr[] = new IGiKbSecFormObj[len];
			Iterator<IGiKbSecFormObj> valIter = allSecForm.values().iterator();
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
		Comparator<IGiKbSecFormObj> cmp = new Comparator<IGiKbSecFormObj>() {
			public int compare( IGiKbSecFormObj lhs, IGiKbSecFormObj rhs ) {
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
					IGiKbSecFormPKey lhsPKey = lhs.getPKey();
					IGiKbSecFormPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public IGiKbSecFormObj readSecFormByIdIdx( long ClusterId,
		int SecFormId )
	{
		return( readSecFormByIdIdx( ClusterId,
			SecFormId,
			false ) );
	}

	@Override
	public IGiKbSecFormObj readSecFormByIdIdx( long ClusterId,
		int SecFormId, boolean forceRead )
	{
		IGiKbSecFormPKey pkey = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecForm().newPKey();
		pkey.setRequiredClusterId( ClusterId );
		pkey.setRequiredSecFormId( SecFormId );
		IGiKbSecFormObj obj = readSecForm( pkey, forceRead );
		return( obj );
	}

	@Override
	public List<IGiKbSecFormObj> readSecFormByClusterIdx( long ClusterId )
	{
		return( readSecFormByClusterIdx( ClusterId,
			false ) );
	}

	@Override
	public List<IGiKbSecFormObj> readSecFormByClusterIdx( long ClusterId,
		boolean forceRead )
	{
		final String S_ProcName = "readSecFormByClusterIdx";
		IGiKbSecFormByClusterIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecForm().newByClusterIdxKey();
		key.setRequiredClusterId( ClusterId );
		Map<IGiKbSecFormPKey, IGiKbSecFormObj> dict;
		if( indexByClusterIdx == null ) {
			indexByClusterIdx = new HashMap< IGiKbSecFormByClusterIdxKey,
				Map< IGiKbSecFormPKey, IGiKbSecFormObj > >();
		}
		if( ( ! forceRead ) && indexByClusterIdx.containsKey( key ) ) {
			dict = indexByClusterIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbSecFormPKey, IGiKbSecFormObj>();
			IGiKbSecFormObj obj;
			IGiKbSecForm[] recList = schema.getGiKbBackingStore().getTableSecForm().readDerivedByClusterIdx( null,
				ClusterId );
			IGiKbSecForm rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = schema.getSecFormTableObj().newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbSecFormObj realised = (IGiKbSecFormObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByClusterIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbSecFormObj arr[] = new IGiKbSecFormObj[len];
		Iterator<IGiKbSecFormObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbSecFormObj> arrayList = new ArrayList<IGiKbSecFormObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbSecFormObj> cmp = new Comparator<IGiKbSecFormObj>() {
			@Override
			public int compare( IGiKbSecFormObj lhs, IGiKbSecFormObj rhs ) {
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
					IGiKbSecFormPKey lhsPKey = lhs.getPKey();
					IGiKbSecFormPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbSecFormObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbSecFormObj> readSecFormBySecAppIdx( long ClusterId,
		int SecAppId )
	{
		return( readSecFormBySecAppIdx( ClusterId,
			SecAppId,
			false ) );
	}

	@Override
	public List<IGiKbSecFormObj> readSecFormBySecAppIdx( long ClusterId,
		int SecAppId,
		boolean forceRead )
	{
		final String S_ProcName = "readSecFormBySecAppIdx";
		IGiKbSecFormBySecAppIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecForm().newBySecAppIdxKey();
		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecAppId( SecAppId );
		Map<IGiKbSecFormPKey, IGiKbSecFormObj> dict;
		if( indexBySecAppIdx == null ) {
			indexBySecAppIdx = new HashMap< IGiKbSecFormBySecAppIdxKey,
				Map< IGiKbSecFormPKey, IGiKbSecFormObj > >();
		}
		if( ( ! forceRead ) && indexBySecAppIdx.containsKey( key ) ) {
			dict = indexBySecAppIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbSecFormPKey, IGiKbSecFormObj>();
			IGiKbSecFormObj obj;
			IGiKbSecForm[] recList = schema.getGiKbBackingStore().getTableSecForm().readDerivedBySecAppIdx( null,
				ClusterId,
				SecAppId );
			IGiKbSecForm rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = schema.getSecFormTableObj().newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbSecFormObj realised = (IGiKbSecFormObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexBySecAppIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbSecFormObj arr[] = new IGiKbSecFormObj[len];
		Iterator<IGiKbSecFormObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbSecFormObj> arrayList = new ArrayList<IGiKbSecFormObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbSecFormObj> cmp = new Comparator<IGiKbSecFormObj>() {
			@Override
			public int compare( IGiKbSecFormObj lhs, IGiKbSecFormObj rhs ) {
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
					IGiKbSecFormPKey lhsPKey = lhs.getPKey();
					IGiKbSecFormPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbSecFormObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public IGiKbSecFormObj readSecFormByUJEEServletIdx( long ClusterId,
		int SecAppId,
		String JEEServletMapName )
	{
		return( readSecFormByUJEEServletIdx( ClusterId,
			SecAppId,
			JEEServletMapName,
			false ) );
	}

	@Override
	public IGiKbSecFormObj readSecFormByUJEEServletIdx( long ClusterId,
		int SecAppId,
		String JEEServletMapName, boolean forceRead )
	{
		if( indexByUJEEServletIdx == null ) {
			indexByUJEEServletIdx = new HashMap< IGiKbSecFormByUJEEServletIdxKey,
				IGiKbSecFormObj >();
		}
		IGiKbSecFormByUJEEServletIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecForm().newByUJEEServletIdxKey();
		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecAppId( SecAppId );
		key.setRequiredJEEServletMapName( JEEServletMapName );
		IGiKbSecFormObj obj = null;
		if( ( ! forceRead ) && indexByUJEEServletIdx.containsKey( key ) ) {
			obj = indexByUJEEServletIdx.get( key );
		}
		else {
			IGiKbSecForm rec = schema.getGiKbBackingStore().getTableSecForm().readDerivedByUJEEServletIdx( null,
				ClusterId,
				SecAppId,
				JEEServletMapName );
			if( rec != null ) {
				obj = schema.getSecFormTableObj().newInstance();
				obj.setRec( rec );
				obj.setPKey( rec.getPKey() );
				obj = (IGiKbSecFormObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IGiKbSecFormObj readCachedSecFormByIdIdx( long ClusterId,
		int SecFormId )
	{
		IGiKbSecFormObj obj = null;
		IGiKbSecFormPKey pkey = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecForm().newPKey();
		pkey.setRequiredClusterId( ClusterId );
		pkey.setRequiredSecFormId( SecFormId );
		pkey.setRequiredClusterId( ClusterId );
		pkey.setRequiredSecFormId( SecFormId );
		obj = readCachedSecForm( pkey );
		return( obj );
	}

	@Override
	public List<IGiKbSecFormObj> readCachedSecFormByClusterIdx( long ClusterId )
	{
		final String S_ProcName = "readCachedSecFormByClusterIdx";
		IGiKbSecFormByClusterIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecForm().newByClusterIdxKey();
		key.setRequiredClusterId( ClusterId );
		ArrayList<IGiKbSecFormObj> arrayList = new ArrayList<IGiKbSecFormObj>();
		if( indexByClusterIdx != null ) {
			Map<IGiKbSecFormPKey, IGiKbSecFormObj> dict;
			if( indexByClusterIdx.containsKey( key ) ) {
				dict = indexByClusterIdx.get( key );
				int len = dict.size();
				IGiKbSecFormObj arr[] = new IGiKbSecFormObj[len];
				Iterator<IGiKbSecFormObj> valIter = dict.values().iterator();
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
			IGiKbSecFormObj obj;
			Iterator<IGiKbSecFormObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbSecFormObj> cmp = new Comparator<IGiKbSecFormObj>() {
			@Override
			public int compare( IGiKbSecFormObj lhs, IGiKbSecFormObj rhs ) {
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
					IGiKbSecFormPKey lhsPKey = lhs.getPKey();
					IGiKbSecFormPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public List<IGiKbSecFormObj> readCachedSecFormBySecAppIdx( long ClusterId,
		int SecAppId )
	{
		final String S_ProcName = "readCachedSecFormBySecAppIdx";
		IGiKbSecFormBySecAppIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecForm().newBySecAppIdxKey();
		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecAppId( SecAppId );
		ArrayList<IGiKbSecFormObj> arrayList = new ArrayList<IGiKbSecFormObj>();
		if( indexBySecAppIdx != null ) {
			Map<IGiKbSecFormPKey, IGiKbSecFormObj> dict;
			if( indexBySecAppIdx.containsKey( key ) ) {
				dict = indexBySecAppIdx.get( key );
				int len = dict.size();
				IGiKbSecFormObj arr[] = new IGiKbSecFormObj[len];
				Iterator<IGiKbSecFormObj> valIter = dict.values().iterator();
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
			IGiKbSecFormObj obj;
			Iterator<IGiKbSecFormObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbSecFormObj> cmp = new Comparator<IGiKbSecFormObj>() {
			@Override
			public int compare( IGiKbSecFormObj lhs, IGiKbSecFormObj rhs ) {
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
					IGiKbSecFormPKey lhsPKey = lhs.getPKey();
					IGiKbSecFormPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public IGiKbSecFormObj readCachedSecFormByUJEEServletIdx( long ClusterId,
		int SecAppId,
		String JEEServletMapName )
	{
		IGiKbSecFormObj obj = null;
		IGiKbSecFormByUJEEServletIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecForm().newByUJEEServletIdxKey();
		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecAppId( SecAppId );
		key.setRequiredJEEServletMapName( JEEServletMapName );
		if( indexByUJEEServletIdx != null ) {
			if( indexByUJEEServletIdx.containsKey( key ) ) {
				obj = indexByUJEEServletIdx.get( key );
			}
			else {
				Iterator<IGiKbSecFormObj> valIter = members.values().iterator();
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
			Iterator<IGiKbSecFormObj> valIter = members.values().iterator();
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
	public void deepDisposeSecFormByIdIdx( long ClusterId,
		int SecFormId )
	{
		IGiKbSecFormObj obj = readCachedSecFormByIdIdx( ClusterId,
				SecFormId );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public void deepDisposeSecFormByClusterIdx( long ClusterId )
	{
		final String S_ProcName = "deepDisposeSecFormByClusterIdx";
		IGiKbSecFormObj obj;
		List<IGiKbSecFormObj> arrayList = readCachedSecFormByClusterIdx( ClusterId );
		if( arrayList != null )  {
			Iterator<IGiKbSecFormObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeSecFormBySecAppIdx( long ClusterId,
		int SecAppId )
	{
		final String S_ProcName = "deepDisposeSecFormBySecAppIdx";
		IGiKbSecFormObj obj;
		List<IGiKbSecFormObj> arrayList = readCachedSecFormBySecAppIdx( ClusterId,
				SecAppId );
		if( arrayList != null )  {
			Iterator<IGiKbSecFormObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeSecFormByUJEEServletIdx( long ClusterId,
		int SecAppId,
		String JEEServletMapName )
	{
		IGiKbSecFormObj obj = readCachedSecFormByUJEEServletIdx( ClusterId,
				SecAppId,
				JEEServletMapName );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public IGiKbSecFormObj updateSecForm( IGiKbSecFormObj Obj ) {
		IGiKbSecFormObj obj = Obj;
		schema.getGiKbBackingStore().getTableSecForm().updateSecForm( null,
			Obj.getSecFormRec() );
		obj = (IGiKbSecFormObj)Obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public void deleteSecForm( IGiKbSecFormObj Obj ) {
		IGiKbSecFormObj obj = Obj;
		schema.getGiKbBackingStore().getTableSecForm().deleteSecForm( null,
			obj.getSecFormRec() );
		Obj.forget();
	}

	@Override
	public void deleteSecFormByIdIdx( long ClusterId,
		int SecFormId )
	{
		IGiKbSecFormObj obj = readSecForm(ClusterId,
				SecFormId);
		if( obj != null ) {
			IGiKbSecFormEditObj editObj = (IGiKbSecFormEditObj)obj.getEdit();
			boolean editStarted;
			if( editObj == null ) {
				editObj = (IGiKbSecFormEditObj)obj.beginEdit();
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
		deepDisposeSecFormByIdIdx( ClusterId,
				SecFormId );
	}

	@Override
	public void deleteSecFormByClusterIdx( long ClusterId )
	{
		IGiKbSecFormByClusterIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecForm().newByClusterIdxKey();
		key.setRequiredClusterId( ClusterId );
		if( indexByClusterIdx == null ) {
			indexByClusterIdx = new HashMap< IGiKbSecFormByClusterIdxKey,
				Map< IGiKbSecFormPKey, IGiKbSecFormObj > >();
		}
		if( indexByClusterIdx.containsKey( key ) ) {
			Map<IGiKbSecFormPKey, IGiKbSecFormObj> dict = indexByClusterIdx.get( key );
			schema.getGiKbBackingStore().getTableSecForm().deleteSecFormByClusterIdx( null,
				ClusterId );
			Iterator<IGiKbSecFormObj> iter = dict.values().iterator();
			IGiKbSecFormObj obj;
			List<IGiKbSecFormObj> toForget = new LinkedList<IGiKbSecFormObj>();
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
			schema.getGiKbBackingStore().getTableSecForm().deleteSecFormByClusterIdx( null,
				ClusterId );
		}
		deepDisposeSecFormByClusterIdx( ClusterId );
	}

	@Override
	public void deleteSecFormBySecAppIdx( long ClusterId,
		int SecAppId )
	{
		IGiKbSecFormBySecAppIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecForm().newBySecAppIdxKey();
		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecAppId( SecAppId );
		if( indexBySecAppIdx == null ) {
			indexBySecAppIdx = new HashMap< IGiKbSecFormBySecAppIdxKey,
				Map< IGiKbSecFormPKey, IGiKbSecFormObj > >();
		}
		if( indexBySecAppIdx.containsKey( key ) ) {
			Map<IGiKbSecFormPKey, IGiKbSecFormObj> dict = indexBySecAppIdx.get( key );
			schema.getGiKbBackingStore().getTableSecForm().deleteSecFormBySecAppIdx( null,
				ClusterId,
				SecAppId );
			Iterator<IGiKbSecFormObj> iter = dict.values().iterator();
			IGiKbSecFormObj obj;
			List<IGiKbSecFormObj> toForget = new LinkedList<IGiKbSecFormObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexBySecAppIdx.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableSecForm().deleteSecFormBySecAppIdx( null,
				ClusterId,
				SecAppId );
		}
		deepDisposeSecFormBySecAppIdx( ClusterId,
				SecAppId );
	}

	@Override
	public void deleteSecFormByUJEEServletIdx( long ClusterId,
		int SecAppId,
		String JEEServletMapName )
	{
		if( indexByUJEEServletIdx == null ) {
			indexByUJEEServletIdx = new HashMap< IGiKbSecFormByUJEEServletIdxKey,
				IGiKbSecFormObj >();
		}
		IGiKbSecFormByUJEEServletIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecForm().newByUJEEServletIdxKey();
		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecAppId( SecAppId );
		key.setRequiredJEEServletMapName( JEEServletMapName );
		IGiKbSecFormObj obj = null;
		if( indexByUJEEServletIdx.containsKey( key ) ) {
			obj = indexByUJEEServletIdx.get( key );
			schema.getGiKbBackingStore().getTableSecForm().deleteSecFormByUJEEServletIdx( null,
				ClusterId,
				SecAppId,
				JEEServletMapName );
			obj.forget();
		}
		else {
			schema.getGiKbBackingStore().getTableSecForm().deleteSecFormByUJEEServletIdx( null,
				ClusterId,
				SecAppId,
				JEEServletMapName );
		}
		deepDisposeSecFormByUJEEServletIdx( ClusterId,
				SecAppId,
				JEEServletMapName );
	}
}
