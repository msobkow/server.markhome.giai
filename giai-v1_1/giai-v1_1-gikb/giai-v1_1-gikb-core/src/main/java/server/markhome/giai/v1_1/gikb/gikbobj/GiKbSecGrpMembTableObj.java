// Description: Java 25 Table Object implementation for SecGrpMemb.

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

public class GiKbSecGrpMembTableObj
	implements IGiKbSecGrpMembTableObj
{
	protected IGiKbSchemaObj schema;
	protected static int runtimeClassCode = IGiKbSecGrpMemb.CLASS_CODE;
	protected static final int backingClassCode = IGiKbSecGrpMemb.CLASS_CODE;
	private Map<IGiKbSecGrpMembPKey, IGiKbSecGrpMembObj> members;
	private Map<IGiKbSecGrpMembPKey, IGiKbSecGrpMembObj> allSecGrpMemb;
	private Map< IGiKbSecGrpMembByClusterIdxKey,
		Map<IGiKbSecGrpMembPKey, IGiKbSecGrpMembObj > > indexByClusterIdx;
	private Map< IGiKbSecGrpMembByGroupIdxKey,
		Map<IGiKbSecGrpMembPKey, IGiKbSecGrpMembObj > > indexByGroupIdx;
	private Map< IGiKbSecGrpMembByUserIdxKey,
		Map<IGiKbSecGrpMembPKey, IGiKbSecGrpMembObj > > indexByUserIdx;
	private Map< IGiKbSecGrpMembByUUserIdxKey,
		IGiKbSecGrpMembObj > indexByUUserIdx;
	public static String TABLE_NAME = "SecGrpMemb";
	public static String TABLE_DBNAME = "secmemb";

	public GiKbSecGrpMembTableObj() {
		schema = null;
		members = new HashMap<IGiKbSecGrpMembPKey, IGiKbSecGrpMembObj>();
		allSecGrpMemb = null;
		indexByClusterIdx = null;
		indexByGroupIdx = null;
		indexByUserIdx = null;
		indexByUUserIdx = null;
	}

	public GiKbSecGrpMembTableObj( IGiKbSchemaObj argSchema ) {
		schema = (IGiKbSchemaObj)argSchema;
		members = new HashMap<IGiKbSecGrpMembPKey, IGiKbSecGrpMembObj>();
		allSecGrpMemb = null;
		indexByClusterIdx = null;
		indexByGroupIdx = null;
		indexByUserIdx = null;
		indexByUUserIdx = null;
	}
	
	/**
	 *	Get class code always returns the runtime class code for the objects, which is not stable until the application is done initializing and registering its objects.
	 *
	 *	@return runtime classcode
	 */ 
	@Override
	public int getClassCode() {
		return GiKbSecGrpMembTableObj.getRuntimeClassCode();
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
			throw new CFArgumentUnderflowException(GiKbSecGrpMembTableObj.class, "setRuntimeClassCode", 1, "argNewClassCode", argNewClassCode, 1);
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
		allSecGrpMemb = null;
		indexByClusterIdx = null;
		indexByGroupIdx = null;
		indexByUserIdx = null;
		indexByUUserIdx = null;
		List<IGiKbSecGrpMembObj> toForget = new LinkedList<IGiKbSecGrpMembObj>();
		IGiKbSecGrpMembObj cur = null;
		Iterator<IGiKbSecGrpMembObj> iter = members.values().iterator();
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
	 *	GiKbSecGrpMembObj.
	 */
	@Override
	public IGiKbSecGrpMembObj newInstance() {
		IGiKbSecGrpMembObj inst = new GiKbSecGrpMembObj( schema );
		return( inst );
	}

	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	GiKbSecGrpMembObj.
	 */
	@Override
	public IGiKbSecGrpMembEditObj newEditInstance( IGiKbSecGrpMembObj orig ) {
		IGiKbSecGrpMembEditObj edit = new GiKbSecGrpMembEditObj( orig );
		return( edit );
	}

	@Override
	public IGiKbSecGrpMembObj constructByClassCode( int backingClassCode ) {
		IGiKbSecGrpMembObj obj = null;
		if( backingClassCode == IGiKbSecGrpMemb.CLASS_CODE) {
			obj = ((IGiKbSchemaObj)schema).getSecGrpMembTableObj().newInstance();
		}
		return( obj );
	}

	@Override
	public IGiKbSecGrpMembObj realiseSecGrpMemb( IGiKbSecGrpMembObj Obj ) {
		IGiKbSecGrpMembObj obj = Obj;
		IGiKbSecGrpMembPKey pkey = obj.getPKey();
		IGiKbSecGrpMembObj keepObj = null;
		if( members.containsKey( pkey ) && ( null != members.get( pkey ) ) ) {
			IGiKbSecGrpMembObj existingObj = members.get( pkey );
			keepObj = existingObj;

			/*
			 *	We always rebind the data because if we're being called, some index has
			 *	been updated and is refreshing it's data, which may or may not have changed
			 */

			// Detach object from alternate and duplicate indexes, leave PKey alone

			if( indexByClusterIdx != null ) {
				IGiKbSecGrpMembByClusterIdxKey keyClusterIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGrpMemb().newByClusterIdxKey();
				keyClusterIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				Map<IGiKbSecGrpMembPKey, IGiKbSecGrpMembObj > mapClusterIdx = indexByClusterIdx.get( keyClusterIdx );
				if( mapClusterIdx != null ) {
					mapClusterIdx.remove( keepObj.getPKey() );
					if( mapClusterIdx.size() <= 0 ) {
						indexByClusterIdx.remove( keyClusterIdx );
					}
				}
			}

			if( indexByGroupIdx != null ) {
				IGiKbSecGrpMembByGroupIdxKey keyGroupIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGrpMemb().newByGroupIdxKey();
				keyGroupIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				keyGroupIdx.setRequiredSecGroupId( keepObj.getRequiredSecGroupId() );
				Map<IGiKbSecGrpMembPKey, IGiKbSecGrpMembObj > mapGroupIdx = indexByGroupIdx.get( keyGroupIdx );
				if( mapGroupIdx != null ) {
					mapGroupIdx.remove( keepObj.getPKey() );
					if( mapGroupIdx.size() <= 0 ) {
						indexByGroupIdx.remove( keyGroupIdx );
					}
				}
			}

			if( indexByUserIdx != null ) {
				IGiKbSecGrpMembByUserIdxKey keyUserIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGrpMemb().newByUserIdxKey();
				keyUserIdx.setRequiredSecUserId( keepObj.getRequiredSecUserId() );
				Map<IGiKbSecGrpMembPKey, IGiKbSecGrpMembObj > mapUserIdx = indexByUserIdx.get( keyUserIdx );
				if( mapUserIdx != null ) {
					mapUserIdx.remove( keepObj.getPKey() );
					if( mapUserIdx.size() <= 0 ) {
						indexByUserIdx.remove( keyUserIdx );
					}
				}
			}

			if( indexByUUserIdx != null ) {
				IGiKbSecGrpMembByUUserIdxKey keyUUserIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGrpMemb().newByUUserIdxKey();
				keyUUserIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				keyUUserIdx.setRequiredSecGroupId( keepObj.getRequiredSecGroupId() );
				keyUUserIdx.setRequiredSecUserId( keepObj.getRequiredSecUserId() );
				indexByUUserIdx.remove( keyUUserIdx );
			}

			keepObj.setRec( Obj.getRec() );
			// Attach new object to alternate and duplicate indexes -- PKey stay stable

			if( indexByClusterIdx != null ) {
				IGiKbSecGrpMembByClusterIdxKey keyClusterIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGrpMemb().newByClusterIdxKey();
				keyClusterIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				Map<IGiKbSecGrpMembPKey, IGiKbSecGrpMembObj > mapClusterIdx = indexByClusterIdx.get( keyClusterIdx );
				if( mapClusterIdx != null ) {
					mapClusterIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByGroupIdx != null ) {
				IGiKbSecGrpMembByGroupIdxKey keyGroupIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGrpMemb().newByGroupIdxKey();
				keyGroupIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				keyGroupIdx.setRequiredSecGroupId( keepObj.getRequiredSecGroupId() );
				Map<IGiKbSecGrpMembPKey, IGiKbSecGrpMembObj > mapGroupIdx = indexByGroupIdx.get( keyGroupIdx );
				if( mapGroupIdx != null ) {
					mapGroupIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByUserIdx != null ) {
				IGiKbSecGrpMembByUserIdxKey keyUserIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGrpMemb().newByUserIdxKey();
				keyUserIdx.setRequiredSecUserId( keepObj.getRequiredSecUserId() );
				Map<IGiKbSecGrpMembPKey, IGiKbSecGrpMembObj > mapUserIdx = indexByUserIdx.get( keyUserIdx );
				if( mapUserIdx != null ) {
					mapUserIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByUUserIdx != null ) {
				IGiKbSecGrpMembByUUserIdxKey keyUUserIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGrpMemb().newByUUserIdxKey();
				keyUUserIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				keyUUserIdx.setRequiredSecGroupId( keepObj.getRequiredSecGroupId() );
				keyUUserIdx.setRequiredSecUserId( keepObj.getRequiredSecUserId() );
				indexByUUserIdx.put( keyUUserIdx, keepObj );
			}

			if( allSecGrpMemb != null ) {
				allSecGrpMemb.put( keepObj.getPKey(), keepObj );
			}
		}
		else {
			keepObj = obj;
			keepObj.setIsNew( false );

			// Attach new object to PKey, all, alternate, and duplicate indexes
			members.put( keepObj.getPKey(), keepObj );
			if( allSecGrpMemb != null ) {
				allSecGrpMemb.put( keepObj.getPKey(), keepObj );
			}

			if( indexByClusterIdx != null ) {
				IGiKbSecGrpMembByClusterIdxKey keyClusterIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGrpMemb().newByClusterIdxKey();
				keyClusterIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				Map<IGiKbSecGrpMembPKey, IGiKbSecGrpMembObj > mapClusterIdx = indexByClusterIdx.get( keyClusterIdx );
				if( mapClusterIdx != null ) {
					mapClusterIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByGroupIdx != null ) {
				IGiKbSecGrpMembByGroupIdxKey keyGroupIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGrpMemb().newByGroupIdxKey();
				keyGroupIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				keyGroupIdx.setRequiredSecGroupId( keepObj.getRequiredSecGroupId() );
				Map<IGiKbSecGrpMembPKey, IGiKbSecGrpMembObj > mapGroupIdx = indexByGroupIdx.get( keyGroupIdx );
				if( mapGroupIdx != null ) {
					mapGroupIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByUserIdx != null ) {
				IGiKbSecGrpMembByUserIdxKey keyUserIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGrpMemb().newByUserIdxKey();
				keyUserIdx.setRequiredSecUserId( keepObj.getRequiredSecUserId() );
				Map<IGiKbSecGrpMembPKey, IGiKbSecGrpMembObj > mapUserIdx = indexByUserIdx.get( keyUserIdx );
				if( mapUserIdx != null ) {
					mapUserIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByUUserIdx != null ) {
				IGiKbSecGrpMembByUUserIdxKey keyUUserIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGrpMemb().newByUUserIdxKey();
				keyUUserIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				keyUUserIdx.setRequiredSecGroupId( keepObj.getRequiredSecGroupId() );
				keyUUserIdx.setRequiredSecUserId( keepObj.getRequiredSecUserId() );
				indexByUUserIdx.put( keyUUserIdx, keepObj );
			}

		}
		return( keepObj );
	}

	@Override
	public IGiKbSecGrpMembObj createSecGrpMemb( IGiKbSecGrpMembObj Obj ) {
		IGiKbSecGrpMembObj obj = Obj;
		IGiKbSecGrpMemb rec = obj.getSecGrpMembRec();
		schema.getGiKbBackingStore().getTableSecGrpMemb().createSecGrpMemb(
			null,
			rec );
		obj.copyRecToPKey();
		obj = obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public IGiKbSecGrpMembObj readSecGrpMemb( IGiKbSecGrpMembPKey pkey ) {
		return( readSecGrpMemb( pkey, false ) );
	}

	@Override
	public IGiKbSecGrpMembObj readSecGrpMemb( IGiKbSecGrpMembPKey pkey, boolean forceRead ) {
		IGiKbSecGrpMembObj obj = null;
		if( ( ! forceRead ) && members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		else {
			IGiKbSecGrpMemb readRec = schema.getGiKbBackingStore().getTableSecGrpMemb().readDerivedByIdIdx( null,
						pkey.getRequiredClusterId(),
						pkey.getRequiredSecGrpMembId() );
			if( readRec != null ) {
				obj = schema.getSecGrpMembTableObj().newInstance();
				obj.setPKey( readRec.getPKey() );
				obj.setRec( readRec );
				obj = (IGiKbSecGrpMembObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IGiKbSecGrpMembObj readSecGrpMemb( long ClusterId,
		long SecGrpMembId ) {
		return( readSecGrpMemb( ClusterId,
			SecGrpMembId, false ) );
	}

	@Override
	public IGiKbSecGrpMembObj readSecGrpMemb( long ClusterId,
		long SecGrpMembId, boolean forceRead ) {
		IGiKbSecGrpMembObj obj = null;
		IGiKbSecGrpMemb readRec = schema.getGiKbBackingStore().getTableSecGrpMemb().readDerivedByIdIdx( null,
			ClusterId,
			SecGrpMembId );
		if( readRec != null ) {
				obj = schema.getSecGrpMembTableObj().newInstance();
			obj.setPKey( readRec.getPKey() );
			obj.setRec( readRec );
			obj = (IGiKbSecGrpMembObj)obj.realise();
		}
		return( obj );
	}

	@Override
	public IGiKbSecGrpMembObj readCachedSecGrpMemb( IGiKbSecGrpMembPKey pkey ) {
		IGiKbSecGrpMembObj obj = null;
		if( members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		return( obj );
	}

	@Override
	public void reallyDeepDisposeSecGrpMemb( IGiKbSecGrpMembObj obj )
	{
		final String S_ProcName = "GiKbSecGrpMembTableObj.reallyDeepDisposeSecGrpMemb() ";
		String classCode;
		if( obj == null ) {
			return;
		}
		IGiKbSecGrpMembPKey pkey = obj.getPKey();
		IGiKbSecGrpMembObj existing = readCachedSecGrpMemb( pkey );
		if( existing == null ) {
			return;
		}
		members.remove( pkey );
		IGiKbSecGrpMembByClusterIdxKey keyClusterIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGrpMemb().newByClusterIdxKey();
		keyClusterIdx.setRequiredClusterId( existing.getRequiredClusterId() );

		IGiKbSecGrpMembByGroupIdxKey keyGroupIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGrpMemb().newByGroupIdxKey();
		keyGroupIdx.setRequiredClusterId( existing.getRequiredClusterId() );
		keyGroupIdx.setRequiredSecGroupId( existing.getRequiredSecGroupId() );

		IGiKbSecGrpMembByUserIdxKey keyUserIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGrpMemb().newByUserIdxKey();
		keyUserIdx.setRequiredSecUserId( existing.getRequiredSecUserId() );

		IGiKbSecGrpMembByUUserIdxKey keyUUserIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGrpMemb().newByUUserIdxKey();
		keyUUserIdx.setRequiredClusterId( existing.getRequiredClusterId() );
		keyUUserIdx.setRequiredSecGroupId( existing.getRequiredSecGroupId() );
		keyUUserIdx.setRequiredSecUserId( existing.getRequiredSecUserId() );



		if( indexByClusterIdx != null ) {
			if( indexByClusterIdx.containsKey( keyClusterIdx ) ) {
				indexByClusterIdx.get( keyClusterIdx ).remove( pkey );
				if( indexByClusterIdx.get( keyClusterIdx ).size() <= 0 ) {
					indexByClusterIdx.remove( keyClusterIdx );
				}
			}
		}

		if( indexByGroupIdx != null ) {
			if( indexByGroupIdx.containsKey( keyGroupIdx ) ) {
				indexByGroupIdx.get( keyGroupIdx ).remove( pkey );
				if( indexByGroupIdx.get( keyGroupIdx ).size() <= 0 ) {
					indexByGroupIdx.remove( keyGroupIdx );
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

		if( indexByUUserIdx != null ) {
			indexByUUserIdx.remove( keyUUserIdx );
		}


	}
	@Override
	public void deepDisposeSecGrpMemb( IGiKbSecGrpMembPKey pkey ) {
		IGiKbSecGrpMembObj obj = readCachedSecGrpMemb( pkey );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public IGiKbSecGrpMembObj lockSecGrpMemb( IGiKbSecGrpMembPKey pkey ) {
		IGiKbSecGrpMembObj locked = null;
		IGiKbSecGrpMemb lockRec = schema.getGiKbBackingStore().getTableSecGrpMemb().lockDerived( null, pkey );
		if( lockRec != null ) {
				locked = schema.getSecGrpMembTableObj().newInstance();
			locked.setRec( lockRec );
			locked.setPKey( lockRec.getPKey() );
			locked = (IGiKbSecGrpMembObj)locked.realise();
		}
		else {
			throw new CFCollisionDetectedException( getClass(), "lockSecGrpMemb", pkey );
		}
		return( locked );
	}

	@Override
	public List<IGiKbSecGrpMembObj> readAllSecGrpMemb() {
		return( readAllSecGrpMemb( false ) );
	}

	@Override
	public List<IGiKbSecGrpMembObj> readAllSecGrpMemb( boolean forceRead ) {
		final String S_ProcName = "readAllSecGrpMemb";
		if( ( allSecGrpMemb == null ) || forceRead ) {
			Map<IGiKbSecGrpMembPKey, IGiKbSecGrpMembObj> map = new HashMap<IGiKbSecGrpMembPKey,IGiKbSecGrpMembObj>();
			allSecGrpMemb = map;
			IGiKbSecGrpMemb[] recList = schema.getGiKbBackingStore().getTableSecGrpMemb().readAllDerived( null );
			IGiKbSecGrpMemb rec;
			IGiKbSecGrpMembObj obj;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbSecGrpMembObj realised = (IGiKbSecGrpMembObj)obj.realise();
			}
		}
		int len = allSecGrpMemb.size();
		IGiKbSecGrpMembObj arr[] = new IGiKbSecGrpMembObj[len];
		Iterator<IGiKbSecGrpMembObj> valIter = allSecGrpMemb.values().iterator();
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
		ArrayList<IGiKbSecGrpMembObj> arrayList = new ArrayList<IGiKbSecGrpMembObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbSecGrpMembObj> cmp = new Comparator<IGiKbSecGrpMembObj>() {
			@Override
			public int compare( IGiKbSecGrpMembObj lhs, IGiKbSecGrpMembObj rhs ) {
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
					IGiKbSecGrpMembPKey lhsPKey = lhs.getPKey();
					IGiKbSecGrpMembPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbSecGrpMembObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbSecGrpMembObj> readCachedAllSecGrpMemb() {
		final String S_ProcName = "readCachedAllSecGrpMemb";
		ArrayList<IGiKbSecGrpMembObj> arrayList = new ArrayList<IGiKbSecGrpMembObj>();
		if( allSecGrpMemb != null ) {
			int len = allSecGrpMemb.size();
			IGiKbSecGrpMembObj arr[] = new IGiKbSecGrpMembObj[len];
			Iterator<IGiKbSecGrpMembObj> valIter = allSecGrpMemb.values().iterator();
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
		Comparator<IGiKbSecGrpMembObj> cmp = new Comparator<IGiKbSecGrpMembObj>() {
			public int compare( IGiKbSecGrpMembObj lhs, IGiKbSecGrpMembObj rhs ) {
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
					IGiKbSecGrpMembPKey lhsPKey = lhs.getPKey();
					IGiKbSecGrpMembPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public IGiKbSecGrpMembObj readSecGrpMembByIdIdx( long ClusterId,
		long SecGrpMembId )
	{
		return( readSecGrpMembByIdIdx( ClusterId,
			SecGrpMembId,
			false ) );
	}

	@Override
	public IGiKbSecGrpMembObj readSecGrpMembByIdIdx( long ClusterId,
		long SecGrpMembId, boolean forceRead )
	{
		IGiKbSecGrpMembPKey pkey = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGrpMemb().newPKey();
		pkey.setRequiredClusterId( ClusterId );
		pkey.setRequiredSecGrpMembId( SecGrpMembId );
		IGiKbSecGrpMembObj obj = readSecGrpMemb( pkey, forceRead );
		return( obj );
	}

	@Override
	public List<IGiKbSecGrpMembObj> readSecGrpMembByClusterIdx( long ClusterId )
	{
		return( readSecGrpMembByClusterIdx( ClusterId,
			false ) );
	}

	@Override
	public List<IGiKbSecGrpMembObj> readSecGrpMembByClusterIdx( long ClusterId,
		boolean forceRead )
	{
		final String S_ProcName = "readSecGrpMembByClusterIdx";
		IGiKbSecGrpMembByClusterIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGrpMemb().newByClusterIdxKey();
		key.setRequiredClusterId( ClusterId );
		Map<IGiKbSecGrpMembPKey, IGiKbSecGrpMembObj> dict;
		if( indexByClusterIdx == null ) {
			indexByClusterIdx = new HashMap< IGiKbSecGrpMembByClusterIdxKey,
				Map< IGiKbSecGrpMembPKey, IGiKbSecGrpMembObj > >();
		}
		if( ( ! forceRead ) && indexByClusterIdx.containsKey( key ) ) {
			dict = indexByClusterIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbSecGrpMembPKey, IGiKbSecGrpMembObj>();
			IGiKbSecGrpMembObj obj;
			IGiKbSecGrpMemb[] recList = schema.getGiKbBackingStore().getTableSecGrpMemb().readDerivedByClusterIdx( null,
				ClusterId );
			IGiKbSecGrpMemb rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = schema.getSecGrpMembTableObj().newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbSecGrpMembObj realised = (IGiKbSecGrpMembObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByClusterIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbSecGrpMembObj arr[] = new IGiKbSecGrpMembObj[len];
		Iterator<IGiKbSecGrpMembObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbSecGrpMembObj> arrayList = new ArrayList<IGiKbSecGrpMembObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbSecGrpMembObj> cmp = new Comparator<IGiKbSecGrpMembObj>() {
			@Override
			public int compare( IGiKbSecGrpMembObj lhs, IGiKbSecGrpMembObj rhs ) {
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
					IGiKbSecGrpMembPKey lhsPKey = lhs.getPKey();
					IGiKbSecGrpMembPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbSecGrpMembObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbSecGrpMembObj> readSecGrpMembByGroupIdx( long ClusterId,
		int SecGroupId )
	{
		return( readSecGrpMembByGroupIdx( ClusterId,
			SecGroupId,
			false ) );
	}

	@Override
	public List<IGiKbSecGrpMembObj> readSecGrpMembByGroupIdx( long ClusterId,
		int SecGroupId,
		boolean forceRead )
	{
		final String S_ProcName = "readSecGrpMembByGroupIdx";
		IGiKbSecGrpMembByGroupIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGrpMemb().newByGroupIdxKey();
		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecGroupId( SecGroupId );
		Map<IGiKbSecGrpMembPKey, IGiKbSecGrpMembObj> dict;
		if( indexByGroupIdx == null ) {
			indexByGroupIdx = new HashMap< IGiKbSecGrpMembByGroupIdxKey,
				Map< IGiKbSecGrpMembPKey, IGiKbSecGrpMembObj > >();
		}
		if( ( ! forceRead ) && indexByGroupIdx.containsKey( key ) ) {
			dict = indexByGroupIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbSecGrpMembPKey, IGiKbSecGrpMembObj>();
			IGiKbSecGrpMembObj obj;
			IGiKbSecGrpMemb[] recList = schema.getGiKbBackingStore().getTableSecGrpMemb().readDerivedByGroupIdx( null,
				ClusterId,
				SecGroupId );
			IGiKbSecGrpMemb rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = schema.getSecGrpMembTableObj().newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbSecGrpMembObj realised = (IGiKbSecGrpMembObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByGroupIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbSecGrpMembObj arr[] = new IGiKbSecGrpMembObj[len];
		Iterator<IGiKbSecGrpMembObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbSecGrpMembObj> arrayList = new ArrayList<IGiKbSecGrpMembObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbSecGrpMembObj> cmp = new Comparator<IGiKbSecGrpMembObj>() {
			@Override
			public int compare( IGiKbSecGrpMembObj lhs, IGiKbSecGrpMembObj rhs ) {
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
					IGiKbSecGrpMembPKey lhsPKey = lhs.getPKey();
					IGiKbSecGrpMembPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbSecGrpMembObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbSecGrpMembObj> readSecGrpMembByUserIdx( UUID SecUserId )
	{
		return( readSecGrpMembByUserIdx( SecUserId,
			false ) );
	}

	@Override
	public List<IGiKbSecGrpMembObj> readSecGrpMembByUserIdx( UUID SecUserId,
		boolean forceRead )
	{
		final String S_ProcName = "readSecGrpMembByUserIdx";
		IGiKbSecGrpMembByUserIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGrpMemb().newByUserIdxKey();
		key.setRequiredSecUserId( SecUserId );
		Map<IGiKbSecGrpMembPKey, IGiKbSecGrpMembObj> dict;
		if( indexByUserIdx == null ) {
			indexByUserIdx = new HashMap< IGiKbSecGrpMembByUserIdxKey,
				Map< IGiKbSecGrpMembPKey, IGiKbSecGrpMembObj > >();
		}
		if( ( ! forceRead ) && indexByUserIdx.containsKey( key ) ) {
			dict = indexByUserIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbSecGrpMembPKey, IGiKbSecGrpMembObj>();
			IGiKbSecGrpMembObj obj;
			IGiKbSecGrpMemb[] recList = schema.getGiKbBackingStore().getTableSecGrpMemb().readDerivedByUserIdx( null,
				SecUserId );
			IGiKbSecGrpMemb rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = schema.getSecGrpMembTableObj().newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbSecGrpMembObj realised = (IGiKbSecGrpMembObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByUserIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbSecGrpMembObj arr[] = new IGiKbSecGrpMembObj[len];
		Iterator<IGiKbSecGrpMembObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbSecGrpMembObj> arrayList = new ArrayList<IGiKbSecGrpMembObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbSecGrpMembObj> cmp = new Comparator<IGiKbSecGrpMembObj>() {
			@Override
			public int compare( IGiKbSecGrpMembObj lhs, IGiKbSecGrpMembObj rhs ) {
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
					IGiKbSecGrpMembPKey lhsPKey = lhs.getPKey();
					IGiKbSecGrpMembPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbSecGrpMembObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public IGiKbSecGrpMembObj readSecGrpMembByUUserIdx( long ClusterId,
		int SecGroupId,
		UUID SecUserId )
	{
		return( readSecGrpMembByUUserIdx( ClusterId,
			SecGroupId,
			SecUserId,
			false ) );
	}

	@Override
	public IGiKbSecGrpMembObj readSecGrpMembByUUserIdx( long ClusterId,
		int SecGroupId,
		UUID SecUserId, boolean forceRead )
	{
		if( indexByUUserIdx == null ) {
			indexByUUserIdx = new HashMap< IGiKbSecGrpMembByUUserIdxKey,
				IGiKbSecGrpMembObj >();
		}
		IGiKbSecGrpMembByUUserIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGrpMemb().newByUUserIdxKey();
		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecGroupId( SecGroupId );
		key.setRequiredSecUserId( SecUserId );
		IGiKbSecGrpMembObj obj = null;
		if( ( ! forceRead ) && indexByUUserIdx.containsKey( key ) ) {
			obj = indexByUUserIdx.get( key );
		}
		else {
			IGiKbSecGrpMemb rec = schema.getGiKbBackingStore().getTableSecGrpMemb().readDerivedByUUserIdx( null,
				ClusterId,
				SecGroupId,
				SecUserId );
			if( rec != null ) {
				obj = schema.getSecGrpMembTableObj().newInstance();
				obj.setRec( rec );
				obj.setPKey( rec.getPKey() );
				obj = (IGiKbSecGrpMembObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IGiKbSecGrpMembObj readCachedSecGrpMembByIdIdx( long ClusterId,
		long SecGrpMembId )
	{
		IGiKbSecGrpMembObj obj = null;
		IGiKbSecGrpMembPKey pkey = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGrpMemb().newPKey();
		pkey.setRequiredClusterId( ClusterId );
		pkey.setRequiredSecGrpMembId( SecGrpMembId );
		pkey.setRequiredClusterId( ClusterId );
		pkey.setRequiredSecGrpMembId( SecGrpMembId );
		obj = readCachedSecGrpMemb( pkey );
		return( obj );
	}

	@Override
	public List<IGiKbSecGrpMembObj> readCachedSecGrpMembByClusterIdx( long ClusterId )
	{
		final String S_ProcName = "readCachedSecGrpMembByClusterIdx";
		IGiKbSecGrpMembByClusterIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGrpMemb().newByClusterIdxKey();
		key.setRequiredClusterId( ClusterId );
		ArrayList<IGiKbSecGrpMembObj> arrayList = new ArrayList<IGiKbSecGrpMembObj>();
		if( indexByClusterIdx != null ) {
			Map<IGiKbSecGrpMembPKey, IGiKbSecGrpMembObj> dict;
			if( indexByClusterIdx.containsKey( key ) ) {
				dict = indexByClusterIdx.get( key );
				int len = dict.size();
				IGiKbSecGrpMembObj arr[] = new IGiKbSecGrpMembObj[len];
				Iterator<IGiKbSecGrpMembObj> valIter = dict.values().iterator();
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
			IGiKbSecGrpMembObj obj;
			Iterator<IGiKbSecGrpMembObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbSecGrpMembObj> cmp = new Comparator<IGiKbSecGrpMembObj>() {
			@Override
			public int compare( IGiKbSecGrpMembObj lhs, IGiKbSecGrpMembObj rhs ) {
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
					IGiKbSecGrpMembPKey lhsPKey = lhs.getPKey();
					IGiKbSecGrpMembPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public List<IGiKbSecGrpMembObj> readCachedSecGrpMembByGroupIdx( long ClusterId,
		int SecGroupId )
	{
		final String S_ProcName = "readCachedSecGrpMembByGroupIdx";
		IGiKbSecGrpMembByGroupIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGrpMemb().newByGroupIdxKey();
		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecGroupId( SecGroupId );
		ArrayList<IGiKbSecGrpMembObj> arrayList = new ArrayList<IGiKbSecGrpMembObj>();
		if( indexByGroupIdx != null ) {
			Map<IGiKbSecGrpMembPKey, IGiKbSecGrpMembObj> dict;
			if( indexByGroupIdx.containsKey( key ) ) {
				dict = indexByGroupIdx.get( key );
				int len = dict.size();
				IGiKbSecGrpMembObj arr[] = new IGiKbSecGrpMembObj[len];
				Iterator<IGiKbSecGrpMembObj> valIter = dict.values().iterator();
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
			IGiKbSecGrpMembObj obj;
			Iterator<IGiKbSecGrpMembObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbSecGrpMembObj> cmp = new Comparator<IGiKbSecGrpMembObj>() {
			@Override
			public int compare( IGiKbSecGrpMembObj lhs, IGiKbSecGrpMembObj rhs ) {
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
					IGiKbSecGrpMembPKey lhsPKey = lhs.getPKey();
					IGiKbSecGrpMembPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public List<IGiKbSecGrpMembObj> readCachedSecGrpMembByUserIdx( UUID SecUserId )
	{
		final String S_ProcName = "readCachedSecGrpMembByUserIdx";
		IGiKbSecGrpMembByUserIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGrpMemb().newByUserIdxKey();
		key.setRequiredSecUserId( SecUserId );
		ArrayList<IGiKbSecGrpMembObj> arrayList = new ArrayList<IGiKbSecGrpMembObj>();
		if( indexByUserIdx != null ) {
			Map<IGiKbSecGrpMembPKey, IGiKbSecGrpMembObj> dict;
			if( indexByUserIdx.containsKey( key ) ) {
				dict = indexByUserIdx.get( key );
				int len = dict.size();
				IGiKbSecGrpMembObj arr[] = new IGiKbSecGrpMembObj[len];
				Iterator<IGiKbSecGrpMembObj> valIter = dict.values().iterator();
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
			IGiKbSecGrpMembObj obj;
			Iterator<IGiKbSecGrpMembObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbSecGrpMembObj> cmp = new Comparator<IGiKbSecGrpMembObj>() {
			@Override
			public int compare( IGiKbSecGrpMembObj lhs, IGiKbSecGrpMembObj rhs ) {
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
					IGiKbSecGrpMembPKey lhsPKey = lhs.getPKey();
					IGiKbSecGrpMembPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public IGiKbSecGrpMembObj readCachedSecGrpMembByUUserIdx( long ClusterId,
		int SecGroupId,
		UUID SecUserId )
	{
		IGiKbSecGrpMembObj obj = null;
		IGiKbSecGrpMembByUUserIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGrpMemb().newByUUserIdxKey();
		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecGroupId( SecGroupId );
		key.setRequiredSecUserId( SecUserId );
		if( indexByUUserIdx != null ) {
			if( indexByUUserIdx.containsKey( key ) ) {
				obj = indexByUUserIdx.get( key );
			}
			else {
				Iterator<IGiKbSecGrpMembObj> valIter = members.values().iterator();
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
			Iterator<IGiKbSecGrpMembObj> valIter = members.values().iterator();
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
	public void deepDisposeSecGrpMembByIdIdx( long ClusterId,
		long SecGrpMembId )
	{
		IGiKbSecGrpMembObj obj = readCachedSecGrpMembByIdIdx( ClusterId,
				SecGrpMembId );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public void deepDisposeSecGrpMembByClusterIdx( long ClusterId )
	{
		final String S_ProcName = "deepDisposeSecGrpMembByClusterIdx";
		IGiKbSecGrpMembObj obj;
		List<IGiKbSecGrpMembObj> arrayList = readCachedSecGrpMembByClusterIdx( ClusterId );
		if( arrayList != null )  {
			Iterator<IGiKbSecGrpMembObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeSecGrpMembByGroupIdx( long ClusterId,
		int SecGroupId )
	{
		final String S_ProcName = "deepDisposeSecGrpMembByGroupIdx";
		IGiKbSecGrpMembObj obj;
		List<IGiKbSecGrpMembObj> arrayList = readCachedSecGrpMembByGroupIdx( ClusterId,
				SecGroupId );
		if( arrayList != null )  {
			Iterator<IGiKbSecGrpMembObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeSecGrpMembByUserIdx( UUID SecUserId )
	{
		final String S_ProcName = "deepDisposeSecGrpMembByUserIdx";
		IGiKbSecGrpMembObj obj;
		List<IGiKbSecGrpMembObj> arrayList = readCachedSecGrpMembByUserIdx( SecUserId );
		if( arrayList != null )  {
			Iterator<IGiKbSecGrpMembObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeSecGrpMembByUUserIdx( long ClusterId,
		int SecGroupId,
		UUID SecUserId )
	{
		IGiKbSecGrpMembObj obj = readCachedSecGrpMembByUUserIdx( ClusterId,
				SecGroupId,
				SecUserId );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public IGiKbSecGrpMembObj updateSecGrpMemb( IGiKbSecGrpMembObj Obj ) {
		IGiKbSecGrpMembObj obj = Obj;
		schema.getGiKbBackingStore().getTableSecGrpMemb().updateSecGrpMemb( null,
			Obj.getSecGrpMembRec() );
		obj = (IGiKbSecGrpMembObj)Obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public void deleteSecGrpMemb( IGiKbSecGrpMembObj Obj ) {
		IGiKbSecGrpMembObj obj = Obj;
		schema.getGiKbBackingStore().getTableSecGrpMemb().deleteSecGrpMemb( null,
			obj.getSecGrpMembRec() );
		Obj.forget();
	}

	@Override
	public void deleteSecGrpMembByIdIdx( long ClusterId,
		long SecGrpMembId )
	{
		IGiKbSecGrpMembObj obj = readSecGrpMemb(ClusterId,
				SecGrpMembId);
		if( obj != null ) {
			IGiKbSecGrpMembEditObj editObj = (IGiKbSecGrpMembEditObj)obj.getEdit();
			boolean editStarted;
			if( editObj == null ) {
				editObj = (IGiKbSecGrpMembEditObj)obj.beginEdit();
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
		deepDisposeSecGrpMembByIdIdx( ClusterId,
				SecGrpMembId );
	}

	@Override
	public void deleteSecGrpMembByClusterIdx( long ClusterId )
	{
		IGiKbSecGrpMembByClusterIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGrpMemb().newByClusterIdxKey();
		key.setRequiredClusterId( ClusterId );
		if( indexByClusterIdx == null ) {
			indexByClusterIdx = new HashMap< IGiKbSecGrpMembByClusterIdxKey,
				Map< IGiKbSecGrpMembPKey, IGiKbSecGrpMembObj > >();
		}
		if( indexByClusterIdx.containsKey( key ) ) {
			Map<IGiKbSecGrpMembPKey, IGiKbSecGrpMembObj> dict = indexByClusterIdx.get( key );
			schema.getGiKbBackingStore().getTableSecGrpMemb().deleteSecGrpMembByClusterIdx( null,
				ClusterId );
			Iterator<IGiKbSecGrpMembObj> iter = dict.values().iterator();
			IGiKbSecGrpMembObj obj;
			List<IGiKbSecGrpMembObj> toForget = new LinkedList<IGiKbSecGrpMembObj>();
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
			schema.getGiKbBackingStore().getTableSecGrpMemb().deleteSecGrpMembByClusterIdx( null,
				ClusterId );
		}
		deepDisposeSecGrpMembByClusterIdx( ClusterId );
	}

	@Override
	public void deleteSecGrpMembByGroupIdx( long ClusterId,
		int SecGroupId )
	{
		IGiKbSecGrpMembByGroupIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGrpMemb().newByGroupIdxKey();
		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecGroupId( SecGroupId );
		if( indexByGroupIdx == null ) {
			indexByGroupIdx = new HashMap< IGiKbSecGrpMembByGroupIdxKey,
				Map< IGiKbSecGrpMembPKey, IGiKbSecGrpMembObj > >();
		}
		if( indexByGroupIdx.containsKey( key ) ) {
			Map<IGiKbSecGrpMembPKey, IGiKbSecGrpMembObj> dict = indexByGroupIdx.get( key );
			schema.getGiKbBackingStore().getTableSecGrpMemb().deleteSecGrpMembByGroupIdx( null,
				ClusterId,
				SecGroupId );
			Iterator<IGiKbSecGrpMembObj> iter = dict.values().iterator();
			IGiKbSecGrpMembObj obj;
			List<IGiKbSecGrpMembObj> toForget = new LinkedList<IGiKbSecGrpMembObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByGroupIdx.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableSecGrpMemb().deleteSecGrpMembByGroupIdx( null,
				ClusterId,
				SecGroupId );
		}
		deepDisposeSecGrpMembByGroupIdx( ClusterId,
				SecGroupId );
	}

	@Override
	public void deleteSecGrpMembByUserIdx( UUID SecUserId )
	{
		IGiKbSecGrpMembByUserIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGrpMemb().newByUserIdxKey();
		key.setRequiredSecUserId( SecUserId );
		if( indexByUserIdx == null ) {
			indexByUserIdx = new HashMap< IGiKbSecGrpMembByUserIdxKey,
				Map< IGiKbSecGrpMembPKey, IGiKbSecGrpMembObj > >();
		}
		if( indexByUserIdx.containsKey( key ) ) {
			Map<IGiKbSecGrpMembPKey, IGiKbSecGrpMembObj> dict = indexByUserIdx.get( key );
			schema.getGiKbBackingStore().getTableSecGrpMemb().deleteSecGrpMembByUserIdx( null,
				SecUserId );
			Iterator<IGiKbSecGrpMembObj> iter = dict.values().iterator();
			IGiKbSecGrpMembObj obj;
			List<IGiKbSecGrpMembObj> toForget = new LinkedList<IGiKbSecGrpMembObj>();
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
			schema.getGiKbBackingStore().getTableSecGrpMemb().deleteSecGrpMembByUserIdx( null,
				SecUserId );
		}
		deepDisposeSecGrpMembByUserIdx( SecUserId );
	}

	@Override
	public void deleteSecGrpMembByUUserIdx( long ClusterId,
		int SecGroupId,
		UUID SecUserId )
	{
		if( indexByUUserIdx == null ) {
			indexByUUserIdx = new HashMap< IGiKbSecGrpMembByUUserIdxKey,
				IGiKbSecGrpMembObj >();
		}
		IGiKbSecGrpMembByUUserIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGrpMemb().newByUUserIdxKey();
		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecGroupId( SecGroupId );
		key.setRequiredSecUserId( SecUserId );
		IGiKbSecGrpMembObj obj = null;
		if( indexByUUserIdx.containsKey( key ) ) {
			obj = indexByUUserIdx.get( key );
			schema.getGiKbBackingStore().getTableSecGrpMemb().deleteSecGrpMembByUUserIdx( null,
				ClusterId,
				SecGroupId,
				SecUserId );
			obj.forget();
		}
		else {
			schema.getGiKbBackingStore().getTableSecGrpMemb().deleteSecGrpMembByUUserIdx( null,
				ClusterId,
				SecGroupId,
				SecUserId );
		}
		deepDisposeSecGrpMembByUUserIdx( ClusterId,
				SecGroupId,
				SecUserId );
	}
}
