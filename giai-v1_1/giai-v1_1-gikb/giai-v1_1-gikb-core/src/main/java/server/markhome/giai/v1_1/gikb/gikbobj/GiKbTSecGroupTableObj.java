// Description: Java 25 Table Object implementation for TSecGroup.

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

public class GiKbTSecGroupTableObj
	implements IGiKbTSecGroupTableObj
{
	protected IGiKbSchemaObj schema;
	protected static int runtimeClassCode = IGiKbTSecGroup.CLASS_CODE;
	protected static final int backingClassCode = IGiKbTSecGroup.CLASS_CODE;
	private Map<IGiKbTSecGroupPKey, IGiKbTSecGroupObj> members;
	private Map<IGiKbTSecGroupPKey, IGiKbTSecGroupObj> allTSecGroup;
	private Map< IGiKbTSecGroupByTenantIdxKey,
		Map<IGiKbTSecGroupPKey, IGiKbTSecGroupObj > > indexByTenantIdx;
	private Map< IGiKbTSecGroupByTenantVisIdxKey,
		Map<IGiKbTSecGroupPKey, IGiKbTSecGroupObj > > indexByTenantVisIdx;
	private Map< IGiKbTSecGroupByUNameIdxKey,
		IGiKbTSecGroupObj > indexByUNameIdx;
	public static String TABLE_NAME = "TSecGroup";
	public static String TABLE_DBNAME = "tsecgrp";

	public GiKbTSecGroupTableObj() {
		schema = null;
		members = new HashMap<IGiKbTSecGroupPKey, IGiKbTSecGroupObj>();
		allTSecGroup = null;
		indexByTenantIdx = null;
		indexByTenantVisIdx = null;
		indexByUNameIdx = null;
	}

	public GiKbTSecGroupTableObj( IGiKbSchemaObj argSchema ) {
		schema = (IGiKbSchemaObj)argSchema;
		members = new HashMap<IGiKbTSecGroupPKey, IGiKbTSecGroupObj>();
		allTSecGroup = null;
		indexByTenantIdx = null;
		indexByTenantVisIdx = null;
		indexByUNameIdx = null;
	}
	
	/**
	 *	Get class code always returns the runtime class code for the objects, which is not stable until the application is done initializing and registering its objects.
	 *
	 *	@return runtime classcode
	 */ 
	@Override
	public int getClassCode() {
		return GiKbTSecGroupTableObj.getRuntimeClassCode();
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
			throw new CFArgumentUnderflowException(GiKbTSecGroupTableObj.class, "setRuntimeClassCode", 1, "argNewClassCode", argNewClassCode, 1);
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
		allTSecGroup = null;
		indexByTenantIdx = null;
		indexByTenantVisIdx = null;
		indexByUNameIdx = null;
		List<IGiKbTSecGroupObj> toForget = new LinkedList<IGiKbTSecGroupObj>();
		IGiKbTSecGroupObj cur = null;
		Iterator<IGiKbTSecGroupObj> iter = members.values().iterator();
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
	 *	GiKbTSecGroupObj.
	 */
	@Override
	public IGiKbTSecGroupObj newInstance() {
		IGiKbTSecGroupObj inst = new GiKbTSecGroupObj( schema );
		return( inst );
	}

	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	GiKbTSecGroupObj.
	 */
	@Override
	public IGiKbTSecGroupEditObj newEditInstance( IGiKbTSecGroupObj orig ) {
		IGiKbTSecGroupEditObj edit = new GiKbTSecGroupEditObj( orig );
		return( edit );
	}

	@Override
	public IGiKbTSecGroupObj constructByClassCode( int backingClassCode ) {
		IGiKbTSecGroupObj obj = null;
		if( backingClassCode == IGiKbTSecGroup.CLASS_CODE) {
			obj = ((IGiKbSchemaObj)schema).getTSecGroupTableObj().newInstance();
		}
		return( obj );
	}

	@Override
	public IGiKbTSecGroupObj realiseTSecGroup( IGiKbTSecGroupObj Obj ) {
		IGiKbTSecGroupObj obj = Obj;
		IGiKbTSecGroupPKey pkey = obj.getPKey();
		IGiKbTSecGroupObj keepObj = null;
		if( members.containsKey( pkey ) && ( null != members.get( pkey ) ) ) {
			IGiKbTSecGroupObj existingObj = members.get( pkey );
			keepObj = existingObj;

			/*
			 *	We always rebind the data because if we're being called, some index has
			 *	been updated and is refreshing it's data, which may or may not have changed
			 */

			// Detach object from alternate and duplicate indexes, leave PKey alone

			if( indexByTenantIdx != null ) {
				IGiKbTSecGroupByTenantIdxKey keyTenantIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGroup().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<IGiKbTSecGroupPKey, IGiKbTSecGroupObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.remove( keepObj.getPKey() );
					if( mapTenantIdx.size() <= 0 ) {
						indexByTenantIdx.remove( keyTenantIdx );
					}
				}
			}

			if( indexByTenantVisIdx != null ) {
				IGiKbTSecGroupByTenantVisIdxKey keyTenantVisIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGroup().newByTenantVisIdxKey();
				keyTenantVisIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyTenantVisIdx.setRequiredIsVisible( keepObj.getRequiredIsVisible() );
				Map<IGiKbTSecGroupPKey, IGiKbTSecGroupObj > mapTenantVisIdx = indexByTenantVisIdx.get( keyTenantVisIdx );
				if( mapTenantVisIdx != null ) {
					mapTenantVisIdx.remove( keepObj.getPKey() );
					if( mapTenantVisIdx.size() <= 0 ) {
						indexByTenantVisIdx.remove( keyTenantVisIdx );
					}
				}
			}

			if( indexByUNameIdx != null ) {
				IGiKbTSecGroupByUNameIdxKey keyUNameIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGroup().newByUNameIdxKey();
				keyUNameIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyUNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByUNameIdx.remove( keyUNameIdx );
			}

			keepObj.setRec( Obj.getRec() );
			// Attach new object to alternate and duplicate indexes -- PKey stay stable

			if( indexByTenantIdx != null ) {
				IGiKbTSecGroupByTenantIdxKey keyTenantIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGroup().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<IGiKbTSecGroupPKey, IGiKbTSecGroupObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByTenantVisIdx != null ) {
				IGiKbTSecGroupByTenantVisIdxKey keyTenantVisIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGroup().newByTenantVisIdxKey();
				keyTenantVisIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyTenantVisIdx.setRequiredIsVisible( keepObj.getRequiredIsVisible() );
				Map<IGiKbTSecGroupPKey, IGiKbTSecGroupObj > mapTenantVisIdx = indexByTenantVisIdx.get( keyTenantVisIdx );
				if( mapTenantVisIdx != null ) {
					mapTenantVisIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByUNameIdx != null ) {
				IGiKbTSecGroupByUNameIdxKey keyUNameIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGroup().newByUNameIdxKey();
				keyUNameIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyUNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByUNameIdx.put( keyUNameIdx, keepObj );
			}

			if( allTSecGroup != null ) {
				allTSecGroup.put( keepObj.getPKey(), keepObj );
			}
		}
		else {
			keepObj = obj;
			keepObj.setIsNew( false );

			// Attach new object to PKey, all, alternate, and duplicate indexes
			members.put( keepObj.getPKey(), keepObj );
			if( allTSecGroup != null ) {
				allTSecGroup.put( keepObj.getPKey(), keepObj );
			}

			if( indexByTenantIdx != null ) {
				IGiKbTSecGroupByTenantIdxKey keyTenantIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGroup().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<IGiKbTSecGroupPKey, IGiKbTSecGroupObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByTenantVisIdx != null ) {
				IGiKbTSecGroupByTenantVisIdxKey keyTenantVisIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGroup().newByTenantVisIdxKey();
				keyTenantVisIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyTenantVisIdx.setRequiredIsVisible( keepObj.getRequiredIsVisible() );
				Map<IGiKbTSecGroupPKey, IGiKbTSecGroupObj > mapTenantVisIdx = indexByTenantVisIdx.get( keyTenantVisIdx );
				if( mapTenantVisIdx != null ) {
					mapTenantVisIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByUNameIdx != null ) {
				IGiKbTSecGroupByUNameIdxKey keyUNameIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGroup().newByUNameIdxKey();
				keyUNameIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyUNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByUNameIdx.put( keyUNameIdx, keepObj );
			}

		}
		return( keepObj );
	}

	@Override
	public IGiKbTSecGroupObj createTSecGroup( IGiKbTSecGroupObj Obj ) {
		IGiKbTSecGroupObj obj = Obj;
		IGiKbTSecGroup rec = obj.getTSecGroupRec();
		schema.getGiKbBackingStore().getTableTSecGroup().createTSecGroup(
			null,
			rec );
		obj.copyRecToPKey();
		obj = obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public IGiKbTSecGroupObj readTSecGroup( IGiKbTSecGroupPKey pkey ) {
		return( readTSecGroup( pkey, false ) );
	}

	@Override
	public IGiKbTSecGroupObj readTSecGroup( IGiKbTSecGroupPKey pkey, boolean forceRead ) {
		IGiKbTSecGroupObj obj = null;
		if( ( ! forceRead ) && members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		else {
			IGiKbTSecGroup readRec = schema.getGiKbBackingStore().getTableTSecGroup().readDerivedByIdIdx( null,
						pkey.getRequiredTenantId(),
						pkey.getRequiredTSecGroupId() );
			if( readRec != null ) {
				obj = schema.getTSecGroupTableObj().newInstance();
				obj.setPKey( readRec.getPKey() );
				obj.setRec( readRec );
				obj = (IGiKbTSecGroupObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IGiKbTSecGroupObj readTSecGroup( long TenantId,
		int TSecGroupId ) {
		return( readTSecGroup( TenantId,
			TSecGroupId, false ) );
	}

	@Override
	public IGiKbTSecGroupObj readTSecGroup( long TenantId,
		int TSecGroupId, boolean forceRead ) {
		IGiKbTSecGroupObj obj = null;
		IGiKbTSecGroup readRec = schema.getGiKbBackingStore().getTableTSecGroup().readDerivedByIdIdx( null,
			TenantId,
			TSecGroupId );
		if( readRec != null ) {
				obj = schema.getTSecGroupTableObj().newInstance();
			obj.setPKey( readRec.getPKey() );
			obj.setRec( readRec );
			obj = (IGiKbTSecGroupObj)obj.realise();
		}
		return( obj );
	}

	@Override
	public IGiKbTSecGroupObj readCachedTSecGroup( IGiKbTSecGroupPKey pkey ) {
		IGiKbTSecGroupObj obj = null;
		if( members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		return( obj );
	}

	@Override
	public void reallyDeepDisposeTSecGroup( IGiKbTSecGroupObj obj )
	{
		final String S_ProcName = "GiKbTSecGroupTableObj.reallyDeepDisposeTSecGroup() ";
		String classCode;
		if( obj == null ) {
			return;
		}
		IGiKbTSecGroupPKey pkey = obj.getPKey();
		IGiKbTSecGroupObj existing = readCachedTSecGroup( pkey );
		if( existing == null ) {
			return;
		}
		members.remove( pkey );
		IGiKbTSecGroupByTenantIdxKey keyTenantIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGroup().newByTenantIdxKey();
		keyTenantIdx.setRequiredTenantId( existing.getRequiredTenantId() );

		IGiKbTSecGroupByTenantVisIdxKey keyTenantVisIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGroup().newByTenantVisIdxKey();
		keyTenantVisIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		keyTenantVisIdx.setRequiredIsVisible( existing.getRequiredIsVisible() );

		IGiKbTSecGroupByUNameIdxKey keyUNameIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGroup().newByUNameIdxKey();
		keyUNameIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		keyUNameIdx.setRequiredName( existing.getRequiredName() );


					schema.getTSecGrpIncTableObj().deepDisposeTSecGrpIncByIncludeIdx( existing.getRequiredTenantId(),
						existing.getRequiredTSecGroupId() );
					schema.getTSecGrpMembTableObj().deepDisposeTSecGrpMembByGroupIdx( existing.getRequiredTenantId(),
						existing.getRequiredTSecGroupId() );
					schema.getTSecGrpIncTableObj().deepDisposeTSecGrpIncByGroupIdx( existing.getRequiredTenantId(),
						existing.getRequiredTSecGroupId() );

		if( indexByTenantIdx != null ) {
			if( indexByTenantIdx.containsKey( keyTenantIdx ) ) {
				indexByTenantIdx.get( keyTenantIdx ).remove( pkey );
				if( indexByTenantIdx.get( keyTenantIdx ).size() <= 0 ) {
					indexByTenantIdx.remove( keyTenantIdx );
				}
			}
		}

		if( indexByTenantVisIdx != null ) {
			if( indexByTenantVisIdx.containsKey( keyTenantVisIdx ) ) {
				indexByTenantVisIdx.get( keyTenantVisIdx ).remove( pkey );
				if( indexByTenantVisIdx.get( keyTenantVisIdx ).size() <= 0 ) {
					indexByTenantVisIdx.remove( keyTenantVisIdx );
				}
			}
		}

		if( indexByUNameIdx != null ) {
			indexByUNameIdx.remove( keyUNameIdx );
		}


	}
	@Override
	public void deepDisposeTSecGroup( IGiKbTSecGroupPKey pkey ) {
		IGiKbTSecGroupObj obj = readCachedTSecGroup( pkey );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public IGiKbTSecGroupObj lockTSecGroup( IGiKbTSecGroupPKey pkey ) {
		IGiKbTSecGroupObj locked = null;
		IGiKbTSecGroup lockRec = schema.getGiKbBackingStore().getTableTSecGroup().lockDerived( null, pkey );
		if( lockRec != null ) {
				locked = schema.getTSecGroupTableObj().newInstance();
			locked.setRec( lockRec );
			locked.setPKey( lockRec.getPKey() );
			locked = (IGiKbTSecGroupObj)locked.realise();
		}
		else {
			throw new CFCollisionDetectedException( getClass(), "lockTSecGroup", pkey );
		}
		return( locked );
	}

	@Override
	public List<IGiKbTSecGroupObj> readAllTSecGroup() {
		return( readAllTSecGroup( false ) );
	}

	@Override
	public List<IGiKbTSecGroupObj> readAllTSecGroup( boolean forceRead ) {
		final String S_ProcName = "readAllTSecGroup";
		if( ( allTSecGroup == null ) || forceRead ) {
			Map<IGiKbTSecGroupPKey, IGiKbTSecGroupObj> map = new HashMap<IGiKbTSecGroupPKey,IGiKbTSecGroupObj>();
			allTSecGroup = map;
			IGiKbTSecGroup[] recList = schema.getGiKbBackingStore().getTableTSecGroup().readAllDerived( null );
			IGiKbTSecGroup rec;
			IGiKbTSecGroupObj obj;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbTSecGroupObj realised = (IGiKbTSecGroupObj)obj.realise();
			}
		}
		int len = allTSecGroup.size();
		IGiKbTSecGroupObj arr[] = new IGiKbTSecGroupObj[len];
		Iterator<IGiKbTSecGroupObj> valIter = allTSecGroup.values().iterator();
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
		ArrayList<IGiKbTSecGroupObj> arrayList = new ArrayList<IGiKbTSecGroupObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbTSecGroupObj> cmp = new Comparator<IGiKbTSecGroupObj>() {
			@Override
			public int compare( IGiKbTSecGroupObj lhs, IGiKbTSecGroupObj rhs ) {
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
					IGiKbTSecGroupPKey lhsPKey = lhs.getPKey();
					IGiKbTSecGroupPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbTSecGroupObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbTSecGroupObj> readCachedAllTSecGroup() {
		final String S_ProcName = "readCachedAllTSecGroup";
		ArrayList<IGiKbTSecGroupObj> arrayList = new ArrayList<IGiKbTSecGroupObj>();
		if( allTSecGroup != null ) {
			int len = allTSecGroup.size();
			IGiKbTSecGroupObj arr[] = new IGiKbTSecGroupObj[len];
			Iterator<IGiKbTSecGroupObj> valIter = allTSecGroup.values().iterator();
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
		Comparator<IGiKbTSecGroupObj> cmp = new Comparator<IGiKbTSecGroupObj>() {
			public int compare( IGiKbTSecGroupObj lhs, IGiKbTSecGroupObj rhs ) {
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
					IGiKbTSecGroupPKey lhsPKey = lhs.getPKey();
					IGiKbTSecGroupPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public IGiKbTSecGroupObj readTSecGroupByIdIdx( long TenantId,
		int TSecGroupId )
	{
		return( readTSecGroupByIdIdx( TenantId,
			TSecGroupId,
			false ) );
	}

	@Override
	public IGiKbTSecGroupObj readTSecGroupByIdIdx( long TenantId,
		int TSecGroupId, boolean forceRead )
	{
		IGiKbTSecGroupPKey pkey = schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGroup().newPKey();
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredTSecGroupId( TSecGroupId );
		IGiKbTSecGroupObj obj = readTSecGroup( pkey, forceRead );
		return( obj );
	}

	@Override
	public List<IGiKbTSecGroupObj> readTSecGroupByTenantIdx( long TenantId )
	{
		return( readTSecGroupByTenantIdx( TenantId,
			false ) );
	}

	@Override
	public List<IGiKbTSecGroupObj> readTSecGroupByTenantIdx( long TenantId,
		boolean forceRead )
	{
		final String S_ProcName = "readTSecGroupByTenantIdx";
		IGiKbTSecGroupByTenantIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGroup().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		Map<IGiKbTSecGroupPKey, IGiKbTSecGroupObj> dict;
		if( indexByTenantIdx == null ) {
			indexByTenantIdx = new HashMap< IGiKbTSecGroupByTenantIdxKey,
				Map< IGiKbTSecGroupPKey, IGiKbTSecGroupObj > >();
		}
		if( ( ! forceRead ) && indexByTenantIdx.containsKey( key ) ) {
			dict = indexByTenantIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbTSecGroupPKey, IGiKbTSecGroupObj>();
			IGiKbTSecGroupObj obj;
			IGiKbTSecGroup[] recList = schema.getGiKbBackingStore().getTableTSecGroup().readDerivedByTenantIdx( null,
				TenantId );
			IGiKbTSecGroup rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = schema.getTSecGroupTableObj().newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbTSecGroupObj realised = (IGiKbTSecGroupObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByTenantIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbTSecGroupObj arr[] = new IGiKbTSecGroupObj[len];
		Iterator<IGiKbTSecGroupObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbTSecGroupObj> arrayList = new ArrayList<IGiKbTSecGroupObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbTSecGroupObj> cmp = new Comparator<IGiKbTSecGroupObj>() {
			@Override
			public int compare( IGiKbTSecGroupObj lhs, IGiKbTSecGroupObj rhs ) {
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
					IGiKbTSecGroupPKey lhsPKey = lhs.getPKey();
					IGiKbTSecGroupPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbTSecGroupObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbTSecGroupObj> readTSecGroupByTenantVisIdx( long TenantId,
		boolean IsVisible )
	{
		return( readTSecGroupByTenantVisIdx( TenantId,
			IsVisible,
			false ) );
	}

	@Override
	public List<IGiKbTSecGroupObj> readTSecGroupByTenantVisIdx( long TenantId,
		boolean IsVisible,
		boolean forceRead )
	{
		final String S_ProcName = "readTSecGroupByTenantVisIdx";
		IGiKbTSecGroupByTenantVisIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGroup().newByTenantVisIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredIsVisible( IsVisible );
		Map<IGiKbTSecGroupPKey, IGiKbTSecGroupObj> dict;
		if( indexByTenantVisIdx == null ) {
			indexByTenantVisIdx = new HashMap< IGiKbTSecGroupByTenantVisIdxKey,
				Map< IGiKbTSecGroupPKey, IGiKbTSecGroupObj > >();
		}
		if( ( ! forceRead ) && indexByTenantVisIdx.containsKey( key ) ) {
			dict = indexByTenantVisIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbTSecGroupPKey, IGiKbTSecGroupObj>();
			IGiKbTSecGroupObj obj;
			IGiKbTSecGroup[] recList = schema.getGiKbBackingStore().getTableTSecGroup().readDerivedByTenantVisIdx( null,
				TenantId,
				IsVisible );
			IGiKbTSecGroup rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = schema.getTSecGroupTableObj().newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbTSecGroupObj realised = (IGiKbTSecGroupObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByTenantVisIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbTSecGroupObj arr[] = new IGiKbTSecGroupObj[len];
		Iterator<IGiKbTSecGroupObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbTSecGroupObj> arrayList = new ArrayList<IGiKbTSecGroupObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbTSecGroupObj> cmp = new Comparator<IGiKbTSecGroupObj>() {
			@Override
			public int compare( IGiKbTSecGroupObj lhs, IGiKbTSecGroupObj rhs ) {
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
					IGiKbTSecGroupPKey lhsPKey = lhs.getPKey();
					IGiKbTSecGroupPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbTSecGroupObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public IGiKbTSecGroupObj readTSecGroupByUNameIdx( long TenantId,
		String Name )
	{
		return( readTSecGroupByUNameIdx( TenantId,
			Name,
			false ) );
	}

	@Override
	public IGiKbTSecGroupObj readTSecGroupByUNameIdx( long TenantId,
		String Name, boolean forceRead )
	{
		if( indexByUNameIdx == null ) {
			indexByUNameIdx = new HashMap< IGiKbTSecGroupByUNameIdxKey,
				IGiKbTSecGroupObj >();
		}
		IGiKbTSecGroupByUNameIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGroup().newByUNameIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredName( Name );
		IGiKbTSecGroupObj obj = null;
		if( ( ! forceRead ) && indexByUNameIdx.containsKey( key ) ) {
			obj = indexByUNameIdx.get( key );
		}
		else {
			IGiKbTSecGroup rec = schema.getGiKbBackingStore().getTableTSecGroup().readDerivedByUNameIdx( null,
				TenantId,
				Name );
			if( rec != null ) {
				obj = schema.getTSecGroupTableObj().newInstance();
				obj.setRec( rec );
				obj.setPKey( rec.getPKey() );
				obj = (IGiKbTSecGroupObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IGiKbTSecGroupObj readCachedTSecGroupByIdIdx( long TenantId,
		int TSecGroupId )
	{
		IGiKbTSecGroupObj obj = null;
		IGiKbTSecGroupPKey pkey = schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGroup().newPKey();
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredTSecGroupId( TSecGroupId );
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredTSecGroupId( TSecGroupId );
		obj = readCachedTSecGroup( pkey );
		return( obj );
	}

	@Override
	public List<IGiKbTSecGroupObj> readCachedTSecGroupByTenantIdx( long TenantId )
	{
		final String S_ProcName = "readCachedTSecGroupByTenantIdx";
		IGiKbTSecGroupByTenantIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGroup().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		ArrayList<IGiKbTSecGroupObj> arrayList = new ArrayList<IGiKbTSecGroupObj>();
		if( indexByTenantIdx != null ) {
			Map<IGiKbTSecGroupPKey, IGiKbTSecGroupObj> dict;
			if( indexByTenantIdx.containsKey( key ) ) {
				dict = indexByTenantIdx.get( key );
				int len = dict.size();
				IGiKbTSecGroupObj arr[] = new IGiKbTSecGroupObj[len];
				Iterator<IGiKbTSecGroupObj> valIter = dict.values().iterator();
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
			IGiKbTSecGroupObj obj;
			Iterator<IGiKbTSecGroupObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbTSecGroupObj> cmp = new Comparator<IGiKbTSecGroupObj>() {
			@Override
			public int compare( IGiKbTSecGroupObj lhs, IGiKbTSecGroupObj rhs ) {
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
					IGiKbTSecGroupPKey lhsPKey = lhs.getPKey();
					IGiKbTSecGroupPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public List<IGiKbTSecGroupObj> readCachedTSecGroupByTenantVisIdx( long TenantId,
		boolean IsVisible )
	{
		final String S_ProcName = "readCachedTSecGroupByTenantVisIdx";
		IGiKbTSecGroupByTenantVisIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGroup().newByTenantVisIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredIsVisible( IsVisible );
		ArrayList<IGiKbTSecGroupObj> arrayList = new ArrayList<IGiKbTSecGroupObj>();
		if( indexByTenantVisIdx != null ) {
			Map<IGiKbTSecGroupPKey, IGiKbTSecGroupObj> dict;
			if( indexByTenantVisIdx.containsKey( key ) ) {
				dict = indexByTenantVisIdx.get( key );
				int len = dict.size();
				IGiKbTSecGroupObj arr[] = new IGiKbTSecGroupObj[len];
				Iterator<IGiKbTSecGroupObj> valIter = dict.values().iterator();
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
			IGiKbTSecGroupObj obj;
			Iterator<IGiKbTSecGroupObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbTSecGroupObj> cmp = new Comparator<IGiKbTSecGroupObj>() {
			@Override
			public int compare( IGiKbTSecGroupObj lhs, IGiKbTSecGroupObj rhs ) {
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
					IGiKbTSecGroupPKey lhsPKey = lhs.getPKey();
					IGiKbTSecGroupPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public IGiKbTSecGroupObj readCachedTSecGroupByUNameIdx( long TenantId,
		String Name )
	{
		IGiKbTSecGroupObj obj = null;
		IGiKbTSecGroupByUNameIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGroup().newByUNameIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredName( Name );
		if( indexByUNameIdx != null ) {
			if( indexByUNameIdx.containsKey( key ) ) {
				obj = indexByUNameIdx.get( key );
			}
			else {
				Iterator<IGiKbTSecGroupObj> valIter = members.values().iterator();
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
			Iterator<IGiKbTSecGroupObj> valIter = members.values().iterator();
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
	public void deepDisposeTSecGroupByIdIdx( long TenantId,
		int TSecGroupId )
	{
		IGiKbTSecGroupObj obj = readCachedTSecGroupByIdIdx( TenantId,
				TSecGroupId );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public void deepDisposeTSecGroupByTenantIdx( long TenantId )
	{
		final String S_ProcName = "deepDisposeTSecGroupByTenantIdx";
		IGiKbTSecGroupObj obj;
		List<IGiKbTSecGroupObj> arrayList = readCachedTSecGroupByTenantIdx( TenantId );
		if( arrayList != null )  {
			Iterator<IGiKbTSecGroupObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeTSecGroupByTenantVisIdx( long TenantId,
		boolean IsVisible )
	{
		final String S_ProcName = "deepDisposeTSecGroupByTenantVisIdx";
		IGiKbTSecGroupObj obj;
		List<IGiKbTSecGroupObj> arrayList = readCachedTSecGroupByTenantVisIdx( TenantId,
				IsVisible );
		if( arrayList != null )  {
			Iterator<IGiKbTSecGroupObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeTSecGroupByUNameIdx( long TenantId,
		String Name )
	{
		IGiKbTSecGroupObj obj = readCachedTSecGroupByUNameIdx( TenantId,
				Name );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public IGiKbTSecGroupObj updateTSecGroup( IGiKbTSecGroupObj Obj ) {
		IGiKbTSecGroupObj obj = Obj;
		schema.getGiKbBackingStore().getTableTSecGroup().updateTSecGroup( null,
			Obj.getTSecGroupRec() );
		obj = (IGiKbTSecGroupObj)Obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public void deleteTSecGroup( IGiKbTSecGroupObj Obj ) {
		IGiKbTSecGroupObj obj = Obj;
		schema.getGiKbBackingStore().getTableTSecGroup().deleteTSecGroup( null,
			obj.getTSecGroupRec() );
		Obj.forget();
	}

	@Override
	public void deleteTSecGroupByIdIdx( long TenantId,
		int TSecGroupId )
	{
		IGiKbTSecGroupObj obj = readTSecGroup(TenantId,
				TSecGroupId);
		if( obj != null ) {
			IGiKbTSecGroupEditObj editObj = (IGiKbTSecGroupEditObj)obj.getEdit();
			boolean editStarted;
			if( editObj == null ) {
				editObj = (IGiKbTSecGroupEditObj)obj.beginEdit();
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
		deepDisposeTSecGroupByIdIdx( TenantId,
				TSecGroupId );
	}

	@Override
	public void deleteTSecGroupByTenantIdx( long TenantId )
	{
		IGiKbTSecGroupByTenantIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGroup().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		if( indexByTenantIdx == null ) {
			indexByTenantIdx = new HashMap< IGiKbTSecGroupByTenantIdxKey,
				Map< IGiKbTSecGroupPKey, IGiKbTSecGroupObj > >();
		}
		if( indexByTenantIdx.containsKey( key ) ) {
			Map<IGiKbTSecGroupPKey, IGiKbTSecGroupObj> dict = indexByTenantIdx.get( key );
			schema.getGiKbBackingStore().getTableTSecGroup().deleteTSecGroupByTenantIdx( null,
				TenantId );
			Iterator<IGiKbTSecGroupObj> iter = dict.values().iterator();
			IGiKbTSecGroupObj obj;
			List<IGiKbTSecGroupObj> toForget = new LinkedList<IGiKbTSecGroupObj>();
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
			schema.getGiKbBackingStore().getTableTSecGroup().deleteTSecGroupByTenantIdx( null,
				TenantId );
		}
		deepDisposeTSecGroupByTenantIdx( TenantId );
	}

	@Override
	public void deleteTSecGroupByTenantVisIdx( long TenantId,
		boolean IsVisible )
	{
		IGiKbTSecGroupByTenantVisIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGroup().newByTenantVisIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredIsVisible( IsVisible );
		if( indexByTenantVisIdx == null ) {
			indexByTenantVisIdx = new HashMap< IGiKbTSecGroupByTenantVisIdxKey,
				Map< IGiKbTSecGroupPKey, IGiKbTSecGroupObj > >();
		}
		if( indexByTenantVisIdx.containsKey( key ) ) {
			Map<IGiKbTSecGroupPKey, IGiKbTSecGroupObj> dict = indexByTenantVisIdx.get( key );
			schema.getGiKbBackingStore().getTableTSecGroup().deleteTSecGroupByTenantVisIdx( null,
				TenantId,
				IsVisible );
			Iterator<IGiKbTSecGroupObj> iter = dict.values().iterator();
			IGiKbTSecGroupObj obj;
			List<IGiKbTSecGroupObj> toForget = new LinkedList<IGiKbTSecGroupObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByTenantVisIdx.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableTSecGroup().deleteTSecGroupByTenantVisIdx( null,
				TenantId,
				IsVisible );
		}
		deepDisposeTSecGroupByTenantVisIdx( TenantId,
				IsVisible );
	}

	@Override
	public void deleteTSecGroupByUNameIdx( long TenantId,
		String Name )
	{
		if( indexByUNameIdx == null ) {
			indexByUNameIdx = new HashMap< IGiKbTSecGroupByUNameIdxKey,
				IGiKbTSecGroupObj >();
		}
		IGiKbTSecGroupByUNameIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGroup().newByUNameIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredName( Name );
		IGiKbTSecGroupObj obj = null;
		if( indexByUNameIdx.containsKey( key ) ) {
			obj = indexByUNameIdx.get( key );
			schema.getGiKbBackingStore().getTableTSecGroup().deleteTSecGroupByUNameIdx( null,
				TenantId,
				Name );
			obj.forget();
		}
		else {
			schema.getGiKbBackingStore().getTableTSecGroup().deleteTSecGroupByUNameIdx( null,
				TenantId,
				Name );
		}
		deepDisposeTSecGroupByUNameIdx( TenantId,
				Name );
	}
}
