// Description: Java 25 Table Object implementation for GelSwitchLimb.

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

public class GiKbGelSwitchLimbTableObj
	implements IGiKbGelSwitchLimbTableObj
{
	protected IGiKbSchemaObj schema;
	protected static int runtimeClassCode = IGiKbGelSwitchLimb.CLASS_CODE;
	protected static final int backingClassCode = IGiKbGelSwitchLimb.CLASS_CODE;
	private Map<IGiKbGelSwitchLimbPKey, IGiKbGelSwitchLimbObj> members;
	private Map<IGiKbGelSwitchLimbPKey, IGiKbGelSwitchLimbObj> allGelSwitchLimb;
	private Map< IGiKbGelSwitchLimbByTenantIdxKey,
		Map<IGiKbGelSwitchLimbPKey, IGiKbGelSwitchLimbObj > > indexByTenantIdx;
	private Map< IGiKbGelSwitchLimbBySwitchIdxKey,
		Map<IGiKbGelSwitchLimbPKey, IGiKbGelSwitchLimbObj > > indexBySwitchIdx;
	public static String TABLE_NAME = "GelSwitchLimb";
	public static String TABLE_DBNAME = "gellimb";

	public GiKbGelSwitchLimbTableObj() {
		schema = null;
		members = new HashMap<IGiKbGelSwitchLimbPKey, IGiKbGelSwitchLimbObj>();
		allGelSwitchLimb = null;
		indexByTenantIdx = null;
		indexBySwitchIdx = null;
	}

	public GiKbGelSwitchLimbTableObj( IGiKbSchemaObj argSchema ) {
		schema = (IGiKbSchemaObj)argSchema;
		members = new HashMap<IGiKbGelSwitchLimbPKey, IGiKbGelSwitchLimbObj>();
		allGelSwitchLimb = null;
		indexByTenantIdx = null;
		indexBySwitchIdx = null;
	}
	
	/**
	 *	Get class code always returns the runtime class code for the objects, which is not stable until the application is done initializing and registering its objects.
	 *
	 *	@return runtime classcode
	 */ 
	@Override
	public int getClassCode() {
		return GiKbGelSwitchLimbTableObj.getRuntimeClassCode();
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
			throw new CFArgumentUnderflowException(GiKbGelSwitchLimbTableObj.class, "setRuntimeClassCode", 1, "argNewClassCode", argNewClassCode, 1);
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
		allGelSwitchLimb = null;
		indexByTenantIdx = null;
		indexBySwitchIdx = null;
		List<IGiKbGelSwitchLimbObj> toForget = new LinkedList<IGiKbGelSwitchLimbObj>();
		IGiKbGelSwitchLimbObj cur = null;
		Iterator<IGiKbGelSwitchLimbObj> iter = members.values().iterator();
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
	 *	GiKbGelSwitchLimbObj.
	 */
	@Override
	public IGiKbGelSwitchLimbObj newInstance() {
		IGiKbGelSwitchLimbObj inst = new GiKbGelSwitchLimbObj( schema );
		return( inst );
	}

	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	GiKbGelSwitchLimbObj.
	 */
	@Override
	public IGiKbGelSwitchLimbEditObj newEditInstance( IGiKbGelSwitchLimbObj orig ) {
		IGiKbGelSwitchLimbEditObj edit = new GiKbGelSwitchLimbEditObj( orig );
		return( edit );
	}

	@Override
	public IGiKbGelSwitchLimbObj constructByClassCode( int backingClassCode ) {
		IGiKbGelSwitchLimbObj obj = null;
		if( backingClassCode == IGiKbGelSwitchLimb.CLASS_CODE) {
			obj = ((IGiKbSchemaObj)schema).getGelSwitchLimbTableObj().newInstance();
		}
		return( obj );
	}

	@Override
	public IGiKbGelSwitchLimbObj realiseGelSwitchLimb( IGiKbGelSwitchLimbObj Obj ) {
		IGiKbGelSwitchLimbObj obj = Obj;
		IGiKbGelSwitchLimbPKey pkey = obj.getPKey();
		IGiKbGelSwitchLimbObj keepObj = null;
		if( members.containsKey( pkey ) && ( null != members.get( pkey ) ) ) {
			IGiKbGelSwitchLimbObj existingObj = members.get( pkey );
			keepObj = existingObj;

			/*
			 *	We always rebind the data because if we're being called, some index has
			 *	been updated and is refreshing it's data, which may or may not have changed
			 */

			// Detach object from alternate and duplicate indexes, leave PKey alone

			if( indexByTenantIdx != null ) {
				IGiKbGelSwitchLimbByTenantIdxKey keyTenantIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSwitchLimb().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<IGiKbGelSwitchLimbPKey, IGiKbGelSwitchLimbObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.remove( keepObj.getPKey() );
					if( mapTenantIdx.size() <= 0 ) {
						indexByTenantIdx.remove( keyTenantIdx );
					}
				}
			}

			if( indexBySwitchIdx != null ) {
				IGiKbGelSwitchLimbBySwitchIdxKey keySwitchIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSwitchLimb().newBySwitchIdxKey();
				keySwitchIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keySwitchIdx.setRequiredGelCacheId( keepObj.getRequiredGelCacheId() );
				keySwitchIdx.setRequiredGelInstId( keepObj.getRequiredGelInstId() );
				Map<IGiKbGelSwitchLimbPKey, IGiKbGelSwitchLimbObj > mapSwitchIdx = indexBySwitchIdx.get( keySwitchIdx );
				if( mapSwitchIdx != null ) {
					mapSwitchIdx.remove( keepObj.getPKey() );
					if( mapSwitchIdx.size() <= 0 ) {
						indexBySwitchIdx.remove( keySwitchIdx );
					}
				}
			}

			keepObj.setRec( Obj.getRec() );
			// Attach new object to alternate and duplicate indexes -- PKey stay stable

			if( indexByTenantIdx != null ) {
				IGiKbGelSwitchLimbByTenantIdxKey keyTenantIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSwitchLimb().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<IGiKbGelSwitchLimbPKey, IGiKbGelSwitchLimbObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexBySwitchIdx != null ) {
				IGiKbGelSwitchLimbBySwitchIdxKey keySwitchIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSwitchLimb().newBySwitchIdxKey();
				keySwitchIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keySwitchIdx.setRequiredGelCacheId( keepObj.getRequiredGelCacheId() );
				keySwitchIdx.setRequiredGelInstId( keepObj.getRequiredGelInstId() );
				Map<IGiKbGelSwitchLimbPKey, IGiKbGelSwitchLimbObj > mapSwitchIdx = indexBySwitchIdx.get( keySwitchIdx );
				if( mapSwitchIdx != null ) {
					mapSwitchIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( allGelSwitchLimb != null ) {
				allGelSwitchLimb.put( keepObj.getPKey(), keepObj );
			}
		}
		else {
			keepObj = obj;
			keepObj.setIsNew( false );

			// Attach new object to PKey, all, alternate, and duplicate indexes
			members.put( keepObj.getPKey(), keepObj );
			if( allGelSwitchLimb != null ) {
				allGelSwitchLimb.put( keepObj.getPKey(), keepObj );
			}

			if( indexByTenantIdx != null ) {
				IGiKbGelSwitchLimbByTenantIdxKey keyTenantIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSwitchLimb().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<IGiKbGelSwitchLimbPKey, IGiKbGelSwitchLimbObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexBySwitchIdx != null ) {
				IGiKbGelSwitchLimbBySwitchIdxKey keySwitchIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSwitchLimb().newBySwitchIdxKey();
				keySwitchIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keySwitchIdx.setRequiredGelCacheId( keepObj.getRequiredGelCacheId() );
				keySwitchIdx.setRequiredGelInstId( keepObj.getRequiredGelInstId() );
				Map<IGiKbGelSwitchLimbPKey, IGiKbGelSwitchLimbObj > mapSwitchIdx = indexBySwitchIdx.get( keySwitchIdx );
				if( mapSwitchIdx != null ) {
					mapSwitchIdx.put( keepObj.getPKey(), keepObj );
				}
			}

		}
		return( keepObj );
	}

	@Override
	public IGiKbGelSwitchLimbObj createGelSwitchLimb( IGiKbGelSwitchLimbObj Obj ) {
		IGiKbGelSwitchLimbObj obj = Obj;
		IGiKbGelSwitchLimb rec = obj.getGelSwitchLimbRec();
		schema.getGiKbBackingStore().getTableGelSwitchLimb().createGelSwitchLimb(
			null,
			rec );
		obj.copyRecToPKey();
		obj = obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public IGiKbGelSwitchLimbObj readGelSwitchLimb( IGiKbGelSwitchLimbPKey pkey ) {
		return( readGelSwitchLimb( pkey, false ) );
	}

	@Override
	public IGiKbGelSwitchLimbObj readGelSwitchLimb( IGiKbGelSwitchLimbPKey pkey, boolean forceRead ) {
		IGiKbGelSwitchLimbObj obj = null;
		if( ( ! forceRead ) && members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		else {
			IGiKbGelSwitchLimb readRec = schema.getGiKbBackingStore().getTableGelSwitchLimb().readDerivedByPIdx( null,
						pkey.getRequiredTenantId(),
						pkey.getRequiredGelCacheId(),
						pkey.getRequiredGelInstId(),
						pkey.getRequiredLimbName() );
			if( readRec != null ) {
				obj = schema.getGelSwitchLimbTableObj().newInstance();
				obj.setPKey( readRec.getPKey() );
				obj.setRec( readRec );
				obj = (IGiKbGelSwitchLimbObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IGiKbGelSwitchLimbObj readGelSwitchLimb( long TenantId,
		long GelCacheId,
		long GelInstId,
		String LimbName ) {
		return( readGelSwitchLimb( TenantId,
			GelCacheId,
			GelInstId,
			LimbName, false ) );
	}

	@Override
	public IGiKbGelSwitchLimbObj readGelSwitchLimb( long TenantId,
		long GelCacheId,
		long GelInstId,
		String LimbName, boolean forceRead ) {
		IGiKbGelSwitchLimbObj obj = null;
		IGiKbGelSwitchLimb readRec = schema.getGiKbBackingStore().getTableGelSwitchLimb().readDerivedByPIdx( null,
			TenantId,
			GelCacheId,
			GelInstId,
			LimbName );
		if( readRec != null ) {
				obj = schema.getGelSwitchLimbTableObj().newInstance();
			obj.setPKey( readRec.getPKey() );
			obj.setRec( readRec );
			obj = (IGiKbGelSwitchLimbObj)obj.realise();
		}
		return( obj );
	}

	@Override
	public IGiKbGelSwitchLimbObj readCachedGelSwitchLimb( IGiKbGelSwitchLimbPKey pkey ) {
		IGiKbGelSwitchLimbObj obj = null;
		if( members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		return( obj );
	}

	@Override
	public void reallyDeepDisposeGelSwitchLimb( IGiKbGelSwitchLimbObj obj )
	{
		final String S_ProcName = "GiKbGelSwitchLimbTableObj.reallyDeepDisposeGelSwitchLimb() ";
		String classCode;
		if( obj == null ) {
			return;
		}
		IGiKbGelSwitchLimbPKey pkey = obj.getPKey();
		IGiKbGelSwitchLimbObj existing = readCachedGelSwitchLimb( pkey );
		if( existing == null ) {
			return;
		}
		members.remove( pkey );
		IGiKbGelSwitchLimbByTenantIdxKey keyTenantIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSwitchLimb().newByTenantIdxKey();
		keyTenantIdx.setRequiredTenantId( existing.getRequiredTenantId() );

		IGiKbGelSwitchLimbBySwitchIdxKey keySwitchIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSwitchLimb().newBySwitchIdxKey();
		keySwitchIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		keySwitchIdx.setRequiredGelCacheId( existing.getRequiredGelCacheId() );
		keySwitchIdx.setRequiredGelInstId( existing.getRequiredGelInstId() );



		if( indexByTenantIdx != null ) {
			if( indexByTenantIdx.containsKey( keyTenantIdx ) ) {
				indexByTenantIdx.get( keyTenantIdx ).remove( pkey );
				if( indexByTenantIdx.get( keyTenantIdx ).size() <= 0 ) {
					indexByTenantIdx.remove( keyTenantIdx );
				}
			}
		}

		if( indexBySwitchIdx != null ) {
			if( indexBySwitchIdx.containsKey( keySwitchIdx ) ) {
				indexBySwitchIdx.get( keySwitchIdx ).remove( pkey );
				if( indexBySwitchIdx.get( keySwitchIdx ).size() <= 0 ) {
					indexBySwitchIdx.remove( keySwitchIdx );
				}
			}
		}


	}
	@Override
	public void deepDisposeGelSwitchLimb( IGiKbGelSwitchLimbPKey pkey ) {
		IGiKbGelSwitchLimbObj obj = readCachedGelSwitchLimb( pkey );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public IGiKbGelSwitchLimbObj lockGelSwitchLimb( IGiKbGelSwitchLimbPKey pkey ) {
		IGiKbGelSwitchLimbObj locked = null;
		IGiKbGelSwitchLimb lockRec = schema.getGiKbBackingStore().getTableGelSwitchLimb().lockDerived( null, pkey );
		if( lockRec != null ) {
				locked = schema.getGelSwitchLimbTableObj().newInstance();
			locked.setRec( lockRec );
			locked.setPKey( lockRec.getPKey() );
			locked = (IGiKbGelSwitchLimbObj)locked.realise();
		}
		else {
			throw new CFCollisionDetectedException( getClass(), "lockGelSwitchLimb", pkey );
		}
		return( locked );
	}

	@Override
	public List<IGiKbGelSwitchLimbObj> readAllGelSwitchLimb() {
		return( readAllGelSwitchLimb( false ) );
	}

	@Override
	public List<IGiKbGelSwitchLimbObj> readAllGelSwitchLimb( boolean forceRead ) {
		final String S_ProcName = "readAllGelSwitchLimb";
		if( ( allGelSwitchLimb == null ) || forceRead ) {
			Map<IGiKbGelSwitchLimbPKey, IGiKbGelSwitchLimbObj> map = new HashMap<IGiKbGelSwitchLimbPKey,IGiKbGelSwitchLimbObj>();
			allGelSwitchLimb = map;
			IGiKbGelSwitchLimb[] recList = schema.getGiKbBackingStore().getTableGelSwitchLimb().readAllDerived( null );
			IGiKbGelSwitchLimb rec;
			IGiKbGelSwitchLimbObj obj;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGelSwitchLimbObj realised = (IGiKbGelSwitchLimbObj)obj.realise();
			}
		}
		int len = allGelSwitchLimb.size();
		IGiKbGelSwitchLimbObj arr[] = new IGiKbGelSwitchLimbObj[len];
		Iterator<IGiKbGelSwitchLimbObj> valIter = allGelSwitchLimb.values().iterator();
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
		ArrayList<IGiKbGelSwitchLimbObj> arrayList = new ArrayList<IGiKbGelSwitchLimbObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGelSwitchLimbObj> cmp = new Comparator<IGiKbGelSwitchLimbObj>() {
			@Override
			public int compare( IGiKbGelSwitchLimbObj lhs, IGiKbGelSwitchLimbObj rhs ) {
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
					IGiKbGelSwitchLimbPKey lhsPKey = lhs.getPKey();
					IGiKbGelSwitchLimbPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbGelSwitchLimbObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGelSwitchLimbObj> readCachedAllGelSwitchLimb() {
		final String S_ProcName = "readCachedAllGelSwitchLimb";
		ArrayList<IGiKbGelSwitchLimbObj> arrayList = new ArrayList<IGiKbGelSwitchLimbObj>();
		if( allGelSwitchLimb != null ) {
			int len = allGelSwitchLimb.size();
			IGiKbGelSwitchLimbObj arr[] = new IGiKbGelSwitchLimbObj[len];
			Iterator<IGiKbGelSwitchLimbObj> valIter = allGelSwitchLimb.values().iterator();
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
		Comparator<IGiKbGelSwitchLimbObj> cmp = new Comparator<IGiKbGelSwitchLimbObj>() {
			public int compare( IGiKbGelSwitchLimbObj lhs, IGiKbGelSwitchLimbObj rhs ) {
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
					IGiKbGelSwitchLimbPKey lhsPKey = lhs.getPKey();
					IGiKbGelSwitchLimbPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public IGiKbGelSwitchLimbObj readGelSwitchLimbByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId,
		String LimbName )
	{
		return( readGelSwitchLimbByPIdx( TenantId,
			GelCacheId,
			GelInstId,
			LimbName,
			false ) );
	}

	@Override
	public IGiKbGelSwitchLimbObj readGelSwitchLimbByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId,
		String LimbName, boolean forceRead )
	{
		IGiKbGelSwitchLimbPKey pkey = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSwitchLimb().newPKey();
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredGelCacheId( GelCacheId );
		pkey.setRequiredGelInstId( GelInstId );
		pkey.setRequiredLimbName( LimbName );
		IGiKbGelSwitchLimbObj obj = readGelSwitchLimb( pkey, forceRead );
		return( obj );
	}

	@Override
	public List<IGiKbGelSwitchLimbObj> readGelSwitchLimbByTenantIdx( long TenantId )
	{
		return( readGelSwitchLimbByTenantIdx( TenantId,
			false ) );
	}

	@Override
	public List<IGiKbGelSwitchLimbObj> readGelSwitchLimbByTenantIdx( long TenantId,
		boolean forceRead )
	{
		final String S_ProcName = "readGelSwitchLimbByTenantIdx";
		IGiKbGelSwitchLimbByTenantIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSwitchLimb().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		Map<IGiKbGelSwitchLimbPKey, IGiKbGelSwitchLimbObj> dict;
		if( indexByTenantIdx == null ) {
			indexByTenantIdx = new HashMap< IGiKbGelSwitchLimbByTenantIdxKey,
				Map< IGiKbGelSwitchLimbPKey, IGiKbGelSwitchLimbObj > >();
		}
		if( ( ! forceRead ) && indexByTenantIdx.containsKey( key ) ) {
			dict = indexByTenantIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGelSwitchLimbPKey, IGiKbGelSwitchLimbObj>();
			IGiKbGelSwitchLimbObj obj;
			IGiKbGelSwitchLimb[] recList = schema.getGiKbBackingStore().getTableGelSwitchLimb().readDerivedByTenantIdx( null,
				TenantId );
			IGiKbGelSwitchLimb rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = schema.getGelSwitchLimbTableObj().newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGelSwitchLimbObj realised = (IGiKbGelSwitchLimbObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByTenantIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGelSwitchLimbObj arr[] = new IGiKbGelSwitchLimbObj[len];
		Iterator<IGiKbGelSwitchLimbObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGelSwitchLimbObj> arrayList = new ArrayList<IGiKbGelSwitchLimbObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGelSwitchLimbObj> cmp = new Comparator<IGiKbGelSwitchLimbObj>() {
			@Override
			public int compare( IGiKbGelSwitchLimbObj lhs, IGiKbGelSwitchLimbObj rhs ) {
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
					IGiKbGelSwitchLimbPKey lhsPKey = lhs.getPKey();
					IGiKbGelSwitchLimbPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbGelSwitchLimbObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGelSwitchLimbObj> readGelSwitchLimbBySwitchIdx( long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		return( readGelSwitchLimbBySwitchIdx( TenantId,
			GelCacheId,
			GelInstId,
			false ) );
	}

	@Override
	public List<IGiKbGelSwitchLimbObj> readGelSwitchLimbBySwitchIdx( long TenantId,
		long GelCacheId,
		long GelInstId,
		boolean forceRead )
	{
		final String S_ProcName = "readGelSwitchLimbBySwitchIdx";
		IGiKbGelSwitchLimbBySwitchIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSwitchLimb().newBySwitchIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		key.setRequiredGelInstId( GelInstId );
		Map<IGiKbGelSwitchLimbPKey, IGiKbGelSwitchLimbObj> dict;
		if( indexBySwitchIdx == null ) {
			indexBySwitchIdx = new HashMap< IGiKbGelSwitchLimbBySwitchIdxKey,
				Map< IGiKbGelSwitchLimbPKey, IGiKbGelSwitchLimbObj > >();
		}
		if( ( ! forceRead ) && indexBySwitchIdx.containsKey( key ) ) {
			dict = indexBySwitchIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGelSwitchLimbPKey, IGiKbGelSwitchLimbObj>();
			IGiKbGelSwitchLimbObj obj;
			IGiKbGelSwitchLimb[] recList = schema.getGiKbBackingStore().getTableGelSwitchLimb().readDerivedBySwitchIdx( null,
				TenantId,
				GelCacheId,
				GelInstId );
			IGiKbGelSwitchLimb rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = schema.getGelSwitchLimbTableObj().newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGelSwitchLimbObj realised = (IGiKbGelSwitchLimbObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexBySwitchIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGelSwitchLimbObj arr[] = new IGiKbGelSwitchLimbObj[len];
		Iterator<IGiKbGelSwitchLimbObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGelSwitchLimbObj> arrayList = new ArrayList<IGiKbGelSwitchLimbObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGelSwitchLimbObj> cmp = new Comparator<IGiKbGelSwitchLimbObj>() {
			@Override
			public int compare( IGiKbGelSwitchLimbObj lhs, IGiKbGelSwitchLimbObj rhs ) {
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
					IGiKbGelSwitchLimbPKey lhsPKey = lhs.getPKey();
					IGiKbGelSwitchLimbPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbGelSwitchLimbObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public IGiKbGelSwitchLimbObj readCachedGelSwitchLimbByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId,
		String LimbName )
	{
		IGiKbGelSwitchLimbObj obj = null;
		IGiKbGelSwitchLimbPKey pkey = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSwitchLimb().newPKey();
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredGelCacheId( GelCacheId );
		pkey.setRequiredGelInstId( GelInstId );
		pkey.setRequiredLimbName( LimbName );
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredGelCacheId( GelCacheId );
		pkey.setRequiredGelInstId( GelInstId );
		pkey.setRequiredLimbName( LimbName );
		obj = readCachedGelSwitchLimb( pkey );
		return( obj );
	}

	@Override
	public List<IGiKbGelSwitchLimbObj> readCachedGelSwitchLimbByTenantIdx( long TenantId )
	{
		final String S_ProcName = "readCachedGelSwitchLimbByTenantIdx";
		IGiKbGelSwitchLimbByTenantIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSwitchLimb().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		ArrayList<IGiKbGelSwitchLimbObj> arrayList = new ArrayList<IGiKbGelSwitchLimbObj>();
		if( indexByTenantIdx != null ) {
			Map<IGiKbGelSwitchLimbPKey, IGiKbGelSwitchLimbObj> dict;
			if( indexByTenantIdx.containsKey( key ) ) {
				dict = indexByTenantIdx.get( key );
				int len = dict.size();
				IGiKbGelSwitchLimbObj arr[] = new IGiKbGelSwitchLimbObj[len];
				Iterator<IGiKbGelSwitchLimbObj> valIter = dict.values().iterator();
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
			IGiKbGelSwitchLimbObj obj;
			Iterator<IGiKbGelSwitchLimbObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGelSwitchLimbObj> cmp = new Comparator<IGiKbGelSwitchLimbObj>() {
			@Override
			public int compare( IGiKbGelSwitchLimbObj lhs, IGiKbGelSwitchLimbObj rhs ) {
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
					IGiKbGelSwitchLimbPKey lhsPKey = lhs.getPKey();
					IGiKbGelSwitchLimbPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public List<IGiKbGelSwitchLimbObj> readCachedGelSwitchLimbBySwitchIdx( long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		final String S_ProcName = "readCachedGelSwitchLimbBySwitchIdx";
		IGiKbGelSwitchLimbBySwitchIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSwitchLimb().newBySwitchIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		key.setRequiredGelInstId( GelInstId );
		ArrayList<IGiKbGelSwitchLimbObj> arrayList = new ArrayList<IGiKbGelSwitchLimbObj>();
		if( indexBySwitchIdx != null ) {
			Map<IGiKbGelSwitchLimbPKey, IGiKbGelSwitchLimbObj> dict;
			if( indexBySwitchIdx.containsKey( key ) ) {
				dict = indexBySwitchIdx.get( key );
				int len = dict.size();
				IGiKbGelSwitchLimbObj arr[] = new IGiKbGelSwitchLimbObj[len];
				Iterator<IGiKbGelSwitchLimbObj> valIter = dict.values().iterator();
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
			IGiKbGelSwitchLimbObj obj;
			Iterator<IGiKbGelSwitchLimbObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGelSwitchLimbObj> cmp = new Comparator<IGiKbGelSwitchLimbObj>() {
			@Override
			public int compare( IGiKbGelSwitchLimbObj lhs, IGiKbGelSwitchLimbObj rhs ) {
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
					IGiKbGelSwitchLimbPKey lhsPKey = lhs.getPKey();
					IGiKbGelSwitchLimbPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public void deepDisposeGelSwitchLimbByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId,
		String LimbName )
	{
		IGiKbGelSwitchLimbObj obj = readCachedGelSwitchLimbByPIdx( TenantId,
				GelCacheId,
				GelInstId,
				LimbName );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public void deepDisposeGelSwitchLimbByTenantIdx( long TenantId )
	{
		final String S_ProcName = "deepDisposeGelSwitchLimbByTenantIdx";
		IGiKbGelSwitchLimbObj obj;
		List<IGiKbGelSwitchLimbObj> arrayList = readCachedGelSwitchLimbByTenantIdx( TenantId );
		if( arrayList != null )  {
			Iterator<IGiKbGelSwitchLimbObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGelSwitchLimbBySwitchIdx( long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		final String S_ProcName = "deepDisposeGelSwitchLimbBySwitchIdx";
		IGiKbGelSwitchLimbObj obj;
		List<IGiKbGelSwitchLimbObj> arrayList = readCachedGelSwitchLimbBySwitchIdx( TenantId,
				GelCacheId,
				GelInstId );
		if( arrayList != null )  {
			Iterator<IGiKbGelSwitchLimbObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public IGiKbGelSwitchLimbObj updateGelSwitchLimb( IGiKbGelSwitchLimbObj Obj ) {
		IGiKbGelSwitchLimbObj obj = Obj;
		schema.getGiKbBackingStore().getTableGelSwitchLimb().updateGelSwitchLimb( null,
			Obj.getGelSwitchLimbRec() );
		obj = (IGiKbGelSwitchLimbObj)Obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public void deleteGelSwitchLimb( IGiKbGelSwitchLimbObj Obj ) {
		IGiKbGelSwitchLimbObj obj = Obj;
		schema.getGiKbBackingStore().getTableGelSwitchLimb().deleteGelSwitchLimb( null,
			obj.getGelSwitchLimbRec() );
		Obj.forget();
	}

	@Override
	public void deleteGelSwitchLimbByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId,
		String LimbName )
	{
		IGiKbGelSwitchLimbObj obj = readGelSwitchLimb(TenantId,
				GelCacheId,
				GelInstId,
				LimbName);
		if( obj != null ) {
			IGiKbGelSwitchLimbEditObj editObj = (IGiKbGelSwitchLimbEditObj)obj.getEdit();
			boolean editStarted;
			if( editObj == null ) {
				editObj = (IGiKbGelSwitchLimbEditObj)obj.beginEdit();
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
		deepDisposeGelSwitchLimbByPIdx( TenantId,
				GelCacheId,
				GelInstId,
				LimbName );
	}

	@Override
	public void deleteGelSwitchLimbByTenantIdx( long TenantId )
	{
		IGiKbGelSwitchLimbByTenantIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSwitchLimb().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		if( indexByTenantIdx == null ) {
			indexByTenantIdx = new HashMap< IGiKbGelSwitchLimbByTenantIdxKey,
				Map< IGiKbGelSwitchLimbPKey, IGiKbGelSwitchLimbObj > >();
		}
		if( indexByTenantIdx.containsKey( key ) ) {
			Map<IGiKbGelSwitchLimbPKey, IGiKbGelSwitchLimbObj> dict = indexByTenantIdx.get( key );
			schema.getGiKbBackingStore().getTableGelSwitchLimb().deleteGelSwitchLimbByTenantIdx( null,
				TenantId );
			Iterator<IGiKbGelSwitchLimbObj> iter = dict.values().iterator();
			IGiKbGelSwitchLimbObj obj;
			List<IGiKbGelSwitchLimbObj> toForget = new LinkedList<IGiKbGelSwitchLimbObj>();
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
			schema.getGiKbBackingStore().getTableGelSwitchLimb().deleteGelSwitchLimbByTenantIdx( null,
				TenantId );
		}
		deepDisposeGelSwitchLimbByTenantIdx( TenantId );
	}

	@Override
	public void deleteGelSwitchLimbBySwitchIdx( long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		IGiKbGelSwitchLimbBySwitchIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSwitchLimb().newBySwitchIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		key.setRequiredGelInstId( GelInstId );
		if( indexBySwitchIdx == null ) {
			indexBySwitchIdx = new HashMap< IGiKbGelSwitchLimbBySwitchIdxKey,
				Map< IGiKbGelSwitchLimbPKey, IGiKbGelSwitchLimbObj > >();
		}
		if( indexBySwitchIdx.containsKey( key ) ) {
			Map<IGiKbGelSwitchLimbPKey, IGiKbGelSwitchLimbObj> dict = indexBySwitchIdx.get( key );
			schema.getGiKbBackingStore().getTableGelSwitchLimb().deleteGelSwitchLimbBySwitchIdx( null,
				TenantId,
				GelCacheId,
				GelInstId );
			Iterator<IGiKbGelSwitchLimbObj> iter = dict.values().iterator();
			IGiKbGelSwitchLimbObj obj;
			List<IGiKbGelSwitchLimbObj> toForget = new LinkedList<IGiKbGelSwitchLimbObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexBySwitchIdx.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableGelSwitchLimb().deleteGelSwitchLimbBySwitchIdx( null,
				TenantId,
				GelCacheId,
				GelInstId );
		}
		deepDisposeGelSwitchLimbBySwitchIdx( TenantId,
				GelCacheId,
				GelInstId );
	}
}
