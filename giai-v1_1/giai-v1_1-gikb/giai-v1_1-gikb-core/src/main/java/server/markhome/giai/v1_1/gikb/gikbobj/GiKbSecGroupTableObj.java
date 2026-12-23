// Description: Java 25 Table Object implementation for SecGroup.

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

public class GiKbSecGroupTableObj
	implements IGiKbSecGroupTableObj
{
	protected IGiKbSchemaObj schema;
	protected static int runtimeClassCode = IGiKbSecGroup.CLASS_CODE;
	protected static final int backingClassCode = IGiKbSecGroup.CLASS_CODE;
	private Map<IGiKbSecGroupPKey, IGiKbSecGroupObj> members;
	private Map<IGiKbSecGroupPKey, IGiKbSecGroupObj> allSecGroup;
	private Map< IGiKbSecGroupByClusterIdxKey,
		Map<IGiKbSecGroupPKey, IGiKbSecGroupObj > > indexByClusterIdx;
	private Map< IGiKbSecGroupByClusterVisIdxKey,
		Map<IGiKbSecGroupPKey, IGiKbSecGroupObj > > indexByClusterVisIdx;
	private Map< IGiKbSecGroupByUNameIdxKey,
		IGiKbSecGroupObj > indexByUNameIdx;
	public static String TABLE_NAME = "SecGroup";
	public static String TABLE_DBNAME = "secgrp";

	public GiKbSecGroupTableObj() {
		schema = null;
		members = new HashMap<IGiKbSecGroupPKey, IGiKbSecGroupObj>();
		allSecGroup = null;
		indexByClusterIdx = null;
		indexByClusterVisIdx = null;
		indexByUNameIdx = null;
	}

	public GiKbSecGroupTableObj( IGiKbSchemaObj argSchema ) {
		schema = (IGiKbSchemaObj)argSchema;
		members = new HashMap<IGiKbSecGroupPKey, IGiKbSecGroupObj>();
		allSecGroup = null;
		indexByClusterIdx = null;
		indexByClusterVisIdx = null;
		indexByUNameIdx = null;
	}
	
	/**
	 *	Get class code always returns the runtime class code for the objects, which is not stable until the application is done initializing and registering its objects.
	 *
	 *	@return runtime classcode
	 */ 
	@Override
	public int getClassCode() {
		return GiKbSecGroupTableObj.getRuntimeClassCode();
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
			throw new CFArgumentUnderflowException(GiKbSecGroupTableObj.class, "setRuntimeClassCode", 1, "argNewClassCode", argNewClassCode, 1);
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
		allSecGroup = null;
		indexByClusterIdx = null;
		indexByClusterVisIdx = null;
		indexByUNameIdx = null;
		List<IGiKbSecGroupObj> toForget = new LinkedList<IGiKbSecGroupObj>();
		IGiKbSecGroupObj cur = null;
		Iterator<IGiKbSecGroupObj> iter = members.values().iterator();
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
	 *	GiKbSecGroupObj.
	 */
	@Override
	public IGiKbSecGroupObj newInstance() {
		IGiKbSecGroupObj inst = new GiKbSecGroupObj( schema );
		return( inst );
	}

	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	GiKbSecGroupObj.
	 */
	@Override
	public IGiKbSecGroupEditObj newEditInstance( IGiKbSecGroupObj orig ) {
		IGiKbSecGroupEditObj edit = new GiKbSecGroupEditObj( orig );
		return( edit );
	}

	@Override
	public IGiKbSecGroupObj constructByClassCode( int backingClassCode ) {
		IGiKbSecGroupObj obj = null;
		if( backingClassCode == IGiKbSecGroup.CLASS_CODE) {
			obj = ((IGiKbSchemaObj)schema).getSecGroupTableObj().newInstance();
		}
		return( obj );
	}

	@Override
	public IGiKbSecGroupObj realiseSecGroup( IGiKbSecGroupObj Obj ) {
		IGiKbSecGroupObj obj = Obj;
		IGiKbSecGroupPKey pkey = obj.getPKey();
		IGiKbSecGroupObj keepObj = null;
		if( members.containsKey( pkey ) && ( null != members.get( pkey ) ) ) {
			IGiKbSecGroupObj existingObj = members.get( pkey );
			keepObj = existingObj;

			/*
			 *	We always rebind the data because if we're being called, some index has
			 *	been updated and is refreshing it's data, which may or may not have changed
			 */

			// Detach object from alternate and duplicate indexes, leave PKey alone

			if( indexByClusterIdx != null ) {
				IGiKbSecGroupByClusterIdxKey keyClusterIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGroup().newByClusterIdxKey();
				keyClusterIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				Map<IGiKbSecGroupPKey, IGiKbSecGroupObj > mapClusterIdx = indexByClusterIdx.get( keyClusterIdx );
				if( mapClusterIdx != null ) {
					mapClusterIdx.remove( keepObj.getPKey() );
					if( mapClusterIdx.size() <= 0 ) {
						indexByClusterIdx.remove( keyClusterIdx );
					}
				}
			}

			if( indexByClusterVisIdx != null ) {
				IGiKbSecGroupByClusterVisIdxKey keyClusterVisIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGroup().newByClusterVisIdxKey();
				keyClusterVisIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				keyClusterVisIdx.setRequiredIsVisible( keepObj.getRequiredIsVisible() );
				Map<IGiKbSecGroupPKey, IGiKbSecGroupObj > mapClusterVisIdx = indexByClusterVisIdx.get( keyClusterVisIdx );
				if( mapClusterVisIdx != null ) {
					mapClusterVisIdx.remove( keepObj.getPKey() );
					if( mapClusterVisIdx.size() <= 0 ) {
						indexByClusterVisIdx.remove( keyClusterVisIdx );
					}
				}
			}

			if( indexByUNameIdx != null ) {
				IGiKbSecGroupByUNameIdxKey keyUNameIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGroup().newByUNameIdxKey();
				keyUNameIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				keyUNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByUNameIdx.remove( keyUNameIdx );
			}

			keepObj.setRec( Obj.getRec() );
			// Attach new object to alternate and duplicate indexes -- PKey stay stable

			if( indexByClusterIdx != null ) {
				IGiKbSecGroupByClusterIdxKey keyClusterIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGroup().newByClusterIdxKey();
				keyClusterIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				Map<IGiKbSecGroupPKey, IGiKbSecGroupObj > mapClusterIdx = indexByClusterIdx.get( keyClusterIdx );
				if( mapClusterIdx != null ) {
					mapClusterIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByClusterVisIdx != null ) {
				IGiKbSecGroupByClusterVisIdxKey keyClusterVisIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGroup().newByClusterVisIdxKey();
				keyClusterVisIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				keyClusterVisIdx.setRequiredIsVisible( keepObj.getRequiredIsVisible() );
				Map<IGiKbSecGroupPKey, IGiKbSecGroupObj > mapClusterVisIdx = indexByClusterVisIdx.get( keyClusterVisIdx );
				if( mapClusterVisIdx != null ) {
					mapClusterVisIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByUNameIdx != null ) {
				IGiKbSecGroupByUNameIdxKey keyUNameIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGroup().newByUNameIdxKey();
				keyUNameIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				keyUNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByUNameIdx.put( keyUNameIdx, keepObj );
			}

			if( allSecGroup != null ) {
				allSecGroup.put( keepObj.getPKey(), keepObj );
			}
		}
		else {
			keepObj = obj;
			keepObj.setIsNew( false );

			// Attach new object to PKey, all, alternate, and duplicate indexes
			members.put( keepObj.getPKey(), keepObj );
			if( allSecGroup != null ) {
				allSecGroup.put( keepObj.getPKey(), keepObj );
			}

			if( indexByClusterIdx != null ) {
				IGiKbSecGroupByClusterIdxKey keyClusterIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGroup().newByClusterIdxKey();
				keyClusterIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				Map<IGiKbSecGroupPKey, IGiKbSecGroupObj > mapClusterIdx = indexByClusterIdx.get( keyClusterIdx );
				if( mapClusterIdx != null ) {
					mapClusterIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByClusterVisIdx != null ) {
				IGiKbSecGroupByClusterVisIdxKey keyClusterVisIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGroup().newByClusterVisIdxKey();
				keyClusterVisIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				keyClusterVisIdx.setRequiredIsVisible( keepObj.getRequiredIsVisible() );
				Map<IGiKbSecGroupPKey, IGiKbSecGroupObj > mapClusterVisIdx = indexByClusterVisIdx.get( keyClusterVisIdx );
				if( mapClusterVisIdx != null ) {
					mapClusterVisIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByUNameIdx != null ) {
				IGiKbSecGroupByUNameIdxKey keyUNameIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGroup().newByUNameIdxKey();
				keyUNameIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				keyUNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByUNameIdx.put( keyUNameIdx, keepObj );
			}

		}
		return( keepObj );
	}

	@Override
	public IGiKbSecGroupObj createSecGroup( IGiKbSecGroupObj Obj ) {
		IGiKbSecGroupObj obj = Obj;
		IGiKbSecGroup rec = obj.getSecGroupRec();
		schema.getGiKbBackingStore().getTableSecGroup().createSecGroup(
			null,
			rec );
		obj.copyRecToPKey();
		obj = obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public IGiKbSecGroupObj readSecGroup( IGiKbSecGroupPKey pkey ) {
		return( readSecGroup( pkey, false ) );
	}

	@Override
	public IGiKbSecGroupObj readSecGroup( IGiKbSecGroupPKey pkey, boolean forceRead ) {
		IGiKbSecGroupObj obj = null;
		if( ( ! forceRead ) && members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		else {
			IGiKbSecGroup readRec = schema.getGiKbBackingStore().getTableSecGroup().readDerivedByIdIdx( null,
						pkey.getRequiredClusterId(),
						pkey.getRequiredSecGroupId() );
			if( readRec != null ) {
				obj = schema.getSecGroupTableObj().newInstance();
				obj.setPKey( readRec.getPKey() );
				obj.setRec( readRec );
				obj = (IGiKbSecGroupObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IGiKbSecGroupObj readSecGroup( long ClusterId,
		int SecGroupId ) {
		return( readSecGroup( ClusterId,
			SecGroupId, false ) );
	}

	@Override
	public IGiKbSecGroupObj readSecGroup( long ClusterId,
		int SecGroupId, boolean forceRead ) {
		IGiKbSecGroupObj obj = null;
		IGiKbSecGroup readRec = schema.getGiKbBackingStore().getTableSecGroup().readDerivedByIdIdx( null,
			ClusterId,
			SecGroupId );
		if( readRec != null ) {
				obj = schema.getSecGroupTableObj().newInstance();
			obj.setPKey( readRec.getPKey() );
			obj.setRec( readRec );
			obj = (IGiKbSecGroupObj)obj.realise();
		}
		return( obj );
	}

	@Override
	public IGiKbSecGroupObj readCachedSecGroup( IGiKbSecGroupPKey pkey ) {
		IGiKbSecGroupObj obj = null;
		if( members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		return( obj );
	}

	@Override
	public void reallyDeepDisposeSecGroup( IGiKbSecGroupObj obj )
	{
		final String S_ProcName = "GiKbSecGroupTableObj.reallyDeepDisposeSecGroup() ";
		String classCode;
		if( obj == null ) {
			return;
		}
		IGiKbSecGroupPKey pkey = obj.getPKey();
		IGiKbSecGroupObj existing = readCachedSecGroup( pkey );
		if( existing == null ) {
			return;
		}
		members.remove( pkey );
		IGiKbSecGroupByClusterIdxKey keyClusterIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGroup().newByClusterIdxKey();
		keyClusterIdx.setRequiredClusterId( existing.getRequiredClusterId() );

		IGiKbSecGroupByClusterVisIdxKey keyClusterVisIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGroup().newByClusterVisIdxKey();
		keyClusterVisIdx.setRequiredClusterId( existing.getRequiredClusterId() );
		keyClusterVisIdx.setRequiredIsVisible( existing.getRequiredIsVisible() );

		IGiKbSecGroupByUNameIdxKey keyUNameIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGroup().newByUNameIdxKey();
		keyUNameIdx.setRequiredClusterId( existing.getRequiredClusterId() );
		keyUNameIdx.setRequiredName( existing.getRequiredName() );


					schema.getSecGroupFormTableObj().deepDisposeSecGroupFormByGroupIdx( existing.getRequiredClusterId(),
						existing.getRequiredSecGroupId() );
					schema.getSecGrpIncTableObj().deepDisposeSecGrpIncByIncludeIdx( existing.getRequiredClusterId(),
						existing.getRequiredSecGroupId() );
					schema.getSecGrpMembTableObj().deepDisposeSecGrpMembByGroupIdx( existing.getRequiredClusterId(),
						existing.getRequiredSecGroupId() );
					schema.getSecGrpIncTableObj().deepDisposeSecGrpIncByGroupIdx( existing.getRequiredClusterId(),
						existing.getRequiredSecGroupId() );

		if( indexByClusterIdx != null ) {
			if( indexByClusterIdx.containsKey( keyClusterIdx ) ) {
				indexByClusterIdx.get( keyClusterIdx ).remove( pkey );
				if( indexByClusterIdx.get( keyClusterIdx ).size() <= 0 ) {
					indexByClusterIdx.remove( keyClusterIdx );
				}
			}
		}

		if( indexByClusterVisIdx != null ) {
			if( indexByClusterVisIdx.containsKey( keyClusterVisIdx ) ) {
				indexByClusterVisIdx.get( keyClusterVisIdx ).remove( pkey );
				if( indexByClusterVisIdx.get( keyClusterVisIdx ).size() <= 0 ) {
					indexByClusterVisIdx.remove( keyClusterVisIdx );
				}
			}
		}

		if( indexByUNameIdx != null ) {
			indexByUNameIdx.remove( keyUNameIdx );
		}


	}
	@Override
	public void deepDisposeSecGroup( IGiKbSecGroupPKey pkey ) {
		IGiKbSecGroupObj obj = readCachedSecGroup( pkey );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public IGiKbSecGroupObj lockSecGroup( IGiKbSecGroupPKey pkey ) {
		IGiKbSecGroupObj locked = null;
		IGiKbSecGroup lockRec = schema.getGiKbBackingStore().getTableSecGroup().lockDerived( null, pkey );
		if( lockRec != null ) {
				locked = schema.getSecGroupTableObj().newInstance();
			locked.setRec( lockRec );
			locked.setPKey( lockRec.getPKey() );
			locked = (IGiKbSecGroupObj)locked.realise();
		}
		else {
			throw new CFCollisionDetectedException( getClass(), "lockSecGroup", pkey );
		}
		return( locked );
	}

	@Override
	public List<IGiKbSecGroupObj> readAllSecGroup() {
		return( readAllSecGroup( false ) );
	}

	@Override
	public List<IGiKbSecGroupObj> readAllSecGroup( boolean forceRead ) {
		final String S_ProcName = "readAllSecGroup";
		if( ( allSecGroup == null ) || forceRead ) {
			Map<IGiKbSecGroupPKey, IGiKbSecGroupObj> map = new HashMap<IGiKbSecGroupPKey,IGiKbSecGroupObj>();
			allSecGroup = map;
			IGiKbSecGroup[] recList = schema.getGiKbBackingStore().getTableSecGroup().readAllDerived( null );
			IGiKbSecGroup rec;
			IGiKbSecGroupObj obj;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbSecGroupObj realised = (IGiKbSecGroupObj)obj.realise();
			}
		}
		int len = allSecGroup.size();
		IGiKbSecGroupObj arr[] = new IGiKbSecGroupObj[len];
		Iterator<IGiKbSecGroupObj> valIter = allSecGroup.values().iterator();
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
		ArrayList<IGiKbSecGroupObj> arrayList = new ArrayList<IGiKbSecGroupObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbSecGroupObj> cmp = new Comparator<IGiKbSecGroupObj>() {
			@Override
			public int compare( IGiKbSecGroupObj lhs, IGiKbSecGroupObj rhs ) {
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
					IGiKbSecGroupPKey lhsPKey = lhs.getPKey();
					IGiKbSecGroupPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbSecGroupObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbSecGroupObj> readCachedAllSecGroup() {
		final String S_ProcName = "readCachedAllSecGroup";
		ArrayList<IGiKbSecGroupObj> arrayList = new ArrayList<IGiKbSecGroupObj>();
		if( allSecGroup != null ) {
			int len = allSecGroup.size();
			IGiKbSecGroupObj arr[] = new IGiKbSecGroupObj[len];
			Iterator<IGiKbSecGroupObj> valIter = allSecGroup.values().iterator();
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
		Comparator<IGiKbSecGroupObj> cmp = new Comparator<IGiKbSecGroupObj>() {
			public int compare( IGiKbSecGroupObj lhs, IGiKbSecGroupObj rhs ) {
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
					IGiKbSecGroupPKey lhsPKey = lhs.getPKey();
					IGiKbSecGroupPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public IGiKbSecGroupObj readSecGroupByIdIdx( long ClusterId,
		int SecGroupId )
	{
		return( readSecGroupByIdIdx( ClusterId,
			SecGroupId,
			false ) );
	}

	@Override
	public IGiKbSecGroupObj readSecGroupByIdIdx( long ClusterId,
		int SecGroupId, boolean forceRead )
	{
		IGiKbSecGroupPKey pkey = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGroup().newPKey();
		pkey.setRequiredClusterId( ClusterId );
		pkey.setRequiredSecGroupId( SecGroupId );
		IGiKbSecGroupObj obj = readSecGroup( pkey, forceRead );
		return( obj );
	}

	@Override
	public List<IGiKbSecGroupObj> readSecGroupByClusterIdx( long ClusterId )
	{
		return( readSecGroupByClusterIdx( ClusterId,
			false ) );
	}

	@Override
	public List<IGiKbSecGroupObj> readSecGroupByClusterIdx( long ClusterId,
		boolean forceRead )
	{
		final String S_ProcName = "readSecGroupByClusterIdx";
		IGiKbSecGroupByClusterIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGroup().newByClusterIdxKey();
		key.setRequiredClusterId( ClusterId );
		Map<IGiKbSecGroupPKey, IGiKbSecGroupObj> dict;
		if( indexByClusterIdx == null ) {
			indexByClusterIdx = new HashMap< IGiKbSecGroupByClusterIdxKey,
				Map< IGiKbSecGroupPKey, IGiKbSecGroupObj > >();
		}
		if( ( ! forceRead ) && indexByClusterIdx.containsKey( key ) ) {
			dict = indexByClusterIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbSecGroupPKey, IGiKbSecGroupObj>();
			IGiKbSecGroupObj obj;
			IGiKbSecGroup[] recList = schema.getGiKbBackingStore().getTableSecGroup().readDerivedByClusterIdx( null,
				ClusterId );
			IGiKbSecGroup rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = schema.getSecGroupTableObj().newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbSecGroupObj realised = (IGiKbSecGroupObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByClusterIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbSecGroupObj arr[] = new IGiKbSecGroupObj[len];
		Iterator<IGiKbSecGroupObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbSecGroupObj> arrayList = new ArrayList<IGiKbSecGroupObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbSecGroupObj> cmp = new Comparator<IGiKbSecGroupObj>() {
			@Override
			public int compare( IGiKbSecGroupObj lhs, IGiKbSecGroupObj rhs ) {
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
					IGiKbSecGroupPKey lhsPKey = lhs.getPKey();
					IGiKbSecGroupPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbSecGroupObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbSecGroupObj> readSecGroupByClusterVisIdx( long ClusterId,
		boolean IsVisible )
	{
		return( readSecGroupByClusterVisIdx( ClusterId,
			IsVisible,
			false ) );
	}

	@Override
	public List<IGiKbSecGroupObj> readSecGroupByClusterVisIdx( long ClusterId,
		boolean IsVisible,
		boolean forceRead )
	{
		final String S_ProcName = "readSecGroupByClusterVisIdx";
		IGiKbSecGroupByClusterVisIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGroup().newByClusterVisIdxKey();
		key.setRequiredClusterId( ClusterId );
		key.setRequiredIsVisible( IsVisible );
		Map<IGiKbSecGroupPKey, IGiKbSecGroupObj> dict;
		if( indexByClusterVisIdx == null ) {
			indexByClusterVisIdx = new HashMap< IGiKbSecGroupByClusterVisIdxKey,
				Map< IGiKbSecGroupPKey, IGiKbSecGroupObj > >();
		}
		if( ( ! forceRead ) && indexByClusterVisIdx.containsKey( key ) ) {
			dict = indexByClusterVisIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbSecGroupPKey, IGiKbSecGroupObj>();
			IGiKbSecGroupObj obj;
			IGiKbSecGroup[] recList = schema.getGiKbBackingStore().getTableSecGroup().readDerivedByClusterVisIdx( null,
				ClusterId,
				IsVisible );
			IGiKbSecGroup rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = schema.getSecGroupTableObj().newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbSecGroupObj realised = (IGiKbSecGroupObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByClusterVisIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbSecGroupObj arr[] = new IGiKbSecGroupObj[len];
		Iterator<IGiKbSecGroupObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbSecGroupObj> arrayList = new ArrayList<IGiKbSecGroupObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbSecGroupObj> cmp = new Comparator<IGiKbSecGroupObj>() {
			@Override
			public int compare( IGiKbSecGroupObj lhs, IGiKbSecGroupObj rhs ) {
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
					IGiKbSecGroupPKey lhsPKey = lhs.getPKey();
					IGiKbSecGroupPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbSecGroupObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public IGiKbSecGroupObj readSecGroupByUNameIdx( long ClusterId,
		String Name )
	{
		return( readSecGroupByUNameIdx( ClusterId,
			Name,
			false ) );
	}

	@Override
	public IGiKbSecGroupObj readSecGroupByUNameIdx( long ClusterId,
		String Name, boolean forceRead )
	{
		if( indexByUNameIdx == null ) {
			indexByUNameIdx = new HashMap< IGiKbSecGroupByUNameIdxKey,
				IGiKbSecGroupObj >();
		}
		IGiKbSecGroupByUNameIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGroup().newByUNameIdxKey();
		key.setRequiredClusterId( ClusterId );
		key.setRequiredName( Name );
		IGiKbSecGroupObj obj = null;
		if( ( ! forceRead ) && indexByUNameIdx.containsKey( key ) ) {
			obj = indexByUNameIdx.get( key );
		}
		else {
			IGiKbSecGroup rec = schema.getGiKbBackingStore().getTableSecGroup().readDerivedByUNameIdx( null,
				ClusterId,
				Name );
			if( rec != null ) {
				obj = schema.getSecGroupTableObj().newInstance();
				obj.setRec( rec );
				obj.setPKey( rec.getPKey() );
				obj = (IGiKbSecGroupObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IGiKbSecGroupObj readCachedSecGroupByIdIdx( long ClusterId,
		int SecGroupId )
	{
		IGiKbSecGroupObj obj = null;
		IGiKbSecGroupPKey pkey = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGroup().newPKey();
		pkey.setRequiredClusterId( ClusterId );
		pkey.setRequiredSecGroupId( SecGroupId );
		pkey.setRequiredClusterId( ClusterId );
		pkey.setRequiredSecGroupId( SecGroupId );
		obj = readCachedSecGroup( pkey );
		return( obj );
	}

	@Override
	public List<IGiKbSecGroupObj> readCachedSecGroupByClusterIdx( long ClusterId )
	{
		final String S_ProcName = "readCachedSecGroupByClusterIdx";
		IGiKbSecGroupByClusterIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGroup().newByClusterIdxKey();
		key.setRequiredClusterId( ClusterId );
		ArrayList<IGiKbSecGroupObj> arrayList = new ArrayList<IGiKbSecGroupObj>();
		if( indexByClusterIdx != null ) {
			Map<IGiKbSecGroupPKey, IGiKbSecGroupObj> dict;
			if( indexByClusterIdx.containsKey( key ) ) {
				dict = indexByClusterIdx.get( key );
				int len = dict.size();
				IGiKbSecGroupObj arr[] = new IGiKbSecGroupObj[len];
				Iterator<IGiKbSecGroupObj> valIter = dict.values().iterator();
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
			IGiKbSecGroupObj obj;
			Iterator<IGiKbSecGroupObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbSecGroupObj> cmp = new Comparator<IGiKbSecGroupObj>() {
			@Override
			public int compare( IGiKbSecGroupObj lhs, IGiKbSecGroupObj rhs ) {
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
					IGiKbSecGroupPKey lhsPKey = lhs.getPKey();
					IGiKbSecGroupPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public List<IGiKbSecGroupObj> readCachedSecGroupByClusterVisIdx( long ClusterId,
		boolean IsVisible )
	{
		final String S_ProcName = "readCachedSecGroupByClusterVisIdx";
		IGiKbSecGroupByClusterVisIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGroup().newByClusterVisIdxKey();
		key.setRequiredClusterId( ClusterId );
		key.setRequiredIsVisible( IsVisible );
		ArrayList<IGiKbSecGroupObj> arrayList = new ArrayList<IGiKbSecGroupObj>();
		if( indexByClusterVisIdx != null ) {
			Map<IGiKbSecGroupPKey, IGiKbSecGroupObj> dict;
			if( indexByClusterVisIdx.containsKey( key ) ) {
				dict = indexByClusterVisIdx.get( key );
				int len = dict.size();
				IGiKbSecGroupObj arr[] = new IGiKbSecGroupObj[len];
				Iterator<IGiKbSecGroupObj> valIter = dict.values().iterator();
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
			IGiKbSecGroupObj obj;
			Iterator<IGiKbSecGroupObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbSecGroupObj> cmp = new Comparator<IGiKbSecGroupObj>() {
			@Override
			public int compare( IGiKbSecGroupObj lhs, IGiKbSecGroupObj rhs ) {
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
					IGiKbSecGroupPKey lhsPKey = lhs.getPKey();
					IGiKbSecGroupPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public IGiKbSecGroupObj readCachedSecGroupByUNameIdx( long ClusterId,
		String Name )
	{
		IGiKbSecGroupObj obj = null;
		IGiKbSecGroupByUNameIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGroup().newByUNameIdxKey();
		key.setRequiredClusterId( ClusterId );
		key.setRequiredName( Name );
		if( indexByUNameIdx != null ) {
			if( indexByUNameIdx.containsKey( key ) ) {
				obj = indexByUNameIdx.get( key );
			}
			else {
				Iterator<IGiKbSecGroupObj> valIter = members.values().iterator();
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
			Iterator<IGiKbSecGroupObj> valIter = members.values().iterator();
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
	public void deepDisposeSecGroupByIdIdx( long ClusterId,
		int SecGroupId )
	{
		IGiKbSecGroupObj obj = readCachedSecGroupByIdIdx( ClusterId,
				SecGroupId );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public void deepDisposeSecGroupByClusterIdx( long ClusterId )
	{
		final String S_ProcName = "deepDisposeSecGroupByClusterIdx";
		IGiKbSecGroupObj obj;
		List<IGiKbSecGroupObj> arrayList = readCachedSecGroupByClusterIdx( ClusterId );
		if( arrayList != null )  {
			Iterator<IGiKbSecGroupObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeSecGroupByClusterVisIdx( long ClusterId,
		boolean IsVisible )
	{
		final String S_ProcName = "deepDisposeSecGroupByClusterVisIdx";
		IGiKbSecGroupObj obj;
		List<IGiKbSecGroupObj> arrayList = readCachedSecGroupByClusterVisIdx( ClusterId,
				IsVisible );
		if( arrayList != null )  {
			Iterator<IGiKbSecGroupObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeSecGroupByUNameIdx( long ClusterId,
		String Name )
	{
		IGiKbSecGroupObj obj = readCachedSecGroupByUNameIdx( ClusterId,
				Name );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public IGiKbSecGroupObj updateSecGroup( IGiKbSecGroupObj Obj ) {
		IGiKbSecGroupObj obj = Obj;
		schema.getGiKbBackingStore().getTableSecGroup().updateSecGroup( null,
			Obj.getSecGroupRec() );
		obj = (IGiKbSecGroupObj)Obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public void deleteSecGroup( IGiKbSecGroupObj Obj ) {
		IGiKbSecGroupObj obj = Obj;
		schema.getGiKbBackingStore().getTableSecGroup().deleteSecGroup( null,
			obj.getSecGroupRec() );
		Obj.forget();
	}

	@Override
	public void deleteSecGroupByIdIdx( long ClusterId,
		int SecGroupId )
	{
		IGiKbSecGroupObj obj = readSecGroup(ClusterId,
				SecGroupId);
		if( obj != null ) {
			IGiKbSecGroupEditObj editObj = (IGiKbSecGroupEditObj)obj.getEdit();
			boolean editStarted;
			if( editObj == null ) {
				editObj = (IGiKbSecGroupEditObj)obj.beginEdit();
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
		deepDisposeSecGroupByIdIdx( ClusterId,
				SecGroupId );
	}

	@Override
	public void deleteSecGroupByClusterIdx( long ClusterId )
	{
		IGiKbSecGroupByClusterIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGroup().newByClusterIdxKey();
		key.setRequiredClusterId( ClusterId );
		if( indexByClusterIdx == null ) {
			indexByClusterIdx = new HashMap< IGiKbSecGroupByClusterIdxKey,
				Map< IGiKbSecGroupPKey, IGiKbSecGroupObj > >();
		}
		if( indexByClusterIdx.containsKey( key ) ) {
			Map<IGiKbSecGroupPKey, IGiKbSecGroupObj> dict = indexByClusterIdx.get( key );
			schema.getGiKbBackingStore().getTableSecGroup().deleteSecGroupByClusterIdx( null,
				ClusterId );
			Iterator<IGiKbSecGroupObj> iter = dict.values().iterator();
			IGiKbSecGroupObj obj;
			List<IGiKbSecGroupObj> toForget = new LinkedList<IGiKbSecGroupObj>();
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
			schema.getGiKbBackingStore().getTableSecGroup().deleteSecGroupByClusterIdx( null,
				ClusterId );
		}
		deepDisposeSecGroupByClusterIdx( ClusterId );
	}

	@Override
	public void deleteSecGroupByClusterVisIdx( long ClusterId,
		boolean IsVisible )
	{
		IGiKbSecGroupByClusterVisIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGroup().newByClusterVisIdxKey();
		key.setRequiredClusterId( ClusterId );
		key.setRequiredIsVisible( IsVisible );
		if( indexByClusterVisIdx == null ) {
			indexByClusterVisIdx = new HashMap< IGiKbSecGroupByClusterVisIdxKey,
				Map< IGiKbSecGroupPKey, IGiKbSecGroupObj > >();
		}
		if( indexByClusterVisIdx.containsKey( key ) ) {
			Map<IGiKbSecGroupPKey, IGiKbSecGroupObj> dict = indexByClusterVisIdx.get( key );
			schema.getGiKbBackingStore().getTableSecGroup().deleteSecGroupByClusterVisIdx( null,
				ClusterId,
				IsVisible );
			Iterator<IGiKbSecGroupObj> iter = dict.values().iterator();
			IGiKbSecGroupObj obj;
			List<IGiKbSecGroupObj> toForget = new LinkedList<IGiKbSecGroupObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByClusterVisIdx.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableSecGroup().deleteSecGroupByClusterVisIdx( null,
				ClusterId,
				IsVisible );
		}
		deepDisposeSecGroupByClusterVisIdx( ClusterId,
				IsVisible );
	}

	@Override
	public void deleteSecGroupByUNameIdx( long ClusterId,
		String Name )
	{
		if( indexByUNameIdx == null ) {
			indexByUNameIdx = new HashMap< IGiKbSecGroupByUNameIdxKey,
				IGiKbSecGroupObj >();
		}
		IGiKbSecGroupByUNameIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGroup().newByUNameIdxKey();
		key.setRequiredClusterId( ClusterId );
		key.setRequiredName( Name );
		IGiKbSecGroupObj obj = null;
		if( indexByUNameIdx.containsKey( key ) ) {
			obj = indexByUNameIdx.get( key );
			schema.getGiKbBackingStore().getTableSecGroup().deleteSecGroupByUNameIdx( null,
				ClusterId,
				Name );
			obj.forget();
		}
		else {
			schema.getGiKbBackingStore().getTableSecGroup().deleteSecGroupByUNameIdx( null,
				ClusterId,
				Name );
		}
		deepDisposeSecGroupByUNameIdx( ClusterId,
				Name );
	}
}
