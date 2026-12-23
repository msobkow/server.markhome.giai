// Description: Java 25 Table Object implementation for TSecGrpMemb.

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

public class GiKbTSecGrpMembTableObj
	implements IGiKbTSecGrpMembTableObj
{
	protected IGiKbSchemaObj schema;
	protected static int runtimeClassCode = IGiKbTSecGrpMemb.CLASS_CODE;
	protected static final int backingClassCode = IGiKbTSecGrpMemb.CLASS_CODE;
	private Map<IGiKbTSecGrpMembPKey, IGiKbTSecGrpMembObj> members;
	private Map<IGiKbTSecGrpMembPKey, IGiKbTSecGrpMembObj> allTSecGrpMemb;
	private Map< IGiKbTSecGrpMembByTenantIdxKey,
		Map<IGiKbTSecGrpMembPKey, IGiKbTSecGrpMembObj > > indexByTenantIdx;
	private Map< IGiKbTSecGrpMembByGroupIdxKey,
		Map<IGiKbTSecGrpMembPKey, IGiKbTSecGrpMembObj > > indexByGroupIdx;
	private Map< IGiKbTSecGrpMembByUserIdxKey,
		Map<IGiKbTSecGrpMembPKey, IGiKbTSecGrpMembObj > > indexByUserIdx;
	private Map< IGiKbTSecGrpMembByUUserIdxKey,
		IGiKbTSecGrpMembObj > indexByUUserIdx;
	public static String TABLE_NAME = "TSecGrpMemb";
	public static String TABLE_DBNAME = "tsecmemb";

	public GiKbTSecGrpMembTableObj() {
		schema = null;
		members = new HashMap<IGiKbTSecGrpMembPKey, IGiKbTSecGrpMembObj>();
		allTSecGrpMemb = null;
		indexByTenantIdx = null;
		indexByGroupIdx = null;
		indexByUserIdx = null;
		indexByUUserIdx = null;
	}

	public GiKbTSecGrpMembTableObj( IGiKbSchemaObj argSchema ) {
		schema = (IGiKbSchemaObj)argSchema;
		members = new HashMap<IGiKbTSecGrpMembPKey, IGiKbTSecGrpMembObj>();
		allTSecGrpMemb = null;
		indexByTenantIdx = null;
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
		return GiKbTSecGrpMembTableObj.getRuntimeClassCode();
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
			throw new CFArgumentUnderflowException(GiKbTSecGrpMembTableObj.class, "setRuntimeClassCode", 1, "argNewClassCode", argNewClassCode, 1);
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
		allTSecGrpMemb = null;
		indexByTenantIdx = null;
		indexByGroupIdx = null;
		indexByUserIdx = null;
		indexByUUserIdx = null;
		List<IGiKbTSecGrpMembObj> toForget = new LinkedList<IGiKbTSecGrpMembObj>();
		IGiKbTSecGrpMembObj cur = null;
		Iterator<IGiKbTSecGrpMembObj> iter = members.values().iterator();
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
	 *	GiKbTSecGrpMembObj.
	 */
	@Override
	public IGiKbTSecGrpMembObj newInstance() {
		IGiKbTSecGrpMembObj inst = new GiKbTSecGrpMembObj( schema );
		return( inst );
	}

	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	GiKbTSecGrpMembObj.
	 */
	@Override
	public IGiKbTSecGrpMembEditObj newEditInstance( IGiKbTSecGrpMembObj orig ) {
		IGiKbTSecGrpMembEditObj edit = new GiKbTSecGrpMembEditObj( orig );
		return( edit );
	}

	@Override
	public IGiKbTSecGrpMembObj constructByClassCode( int backingClassCode ) {
		IGiKbTSecGrpMembObj obj = null;
		if( backingClassCode == IGiKbTSecGrpMemb.CLASS_CODE) {
			obj = ((IGiKbSchemaObj)schema).getTSecGrpMembTableObj().newInstance();
		}
		return( obj );
	}

	@Override
	public IGiKbTSecGrpMembObj realiseTSecGrpMemb( IGiKbTSecGrpMembObj Obj ) {
		IGiKbTSecGrpMembObj obj = Obj;
		IGiKbTSecGrpMembPKey pkey = obj.getPKey();
		IGiKbTSecGrpMembObj keepObj = null;
		if( members.containsKey( pkey ) && ( null != members.get( pkey ) ) ) {
			IGiKbTSecGrpMembObj existingObj = members.get( pkey );
			keepObj = existingObj;

			/*
			 *	We always rebind the data because if we're being called, some index has
			 *	been updated and is refreshing it's data, which may or may not have changed
			 */

			// Detach object from alternate and duplicate indexes, leave PKey alone

			if( indexByTenantIdx != null ) {
				IGiKbTSecGrpMembByTenantIdxKey keyTenantIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGrpMemb().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<IGiKbTSecGrpMembPKey, IGiKbTSecGrpMembObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.remove( keepObj.getPKey() );
					if( mapTenantIdx.size() <= 0 ) {
						indexByTenantIdx.remove( keyTenantIdx );
					}
				}
			}

			if( indexByGroupIdx != null ) {
				IGiKbTSecGrpMembByGroupIdxKey keyGroupIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGrpMemb().newByGroupIdxKey();
				keyGroupIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyGroupIdx.setRequiredTSecGroupId( keepObj.getRequiredTSecGroupId() );
				Map<IGiKbTSecGrpMembPKey, IGiKbTSecGrpMembObj > mapGroupIdx = indexByGroupIdx.get( keyGroupIdx );
				if( mapGroupIdx != null ) {
					mapGroupIdx.remove( keepObj.getPKey() );
					if( mapGroupIdx.size() <= 0 ) {
						indexByGroupIdx.remove( keyGroupIdx );
					}
				}
			}

			if( indexByUserIdx != null ) {
				IGiKbTSecGrpMembByUserIdxKey keyUserIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGrpMemb().newByUserIdxKey();
				keyUserIdx.setRequiredSecUserId( keepObj.getRequiredSecUserId() );
				Map<IGiKbTSecGrpMembPKey, IGiKbTSecGrpMembObj > mapUserIdx = indexByUserIdx.get( keyUserIdx );
				if( mapUserIdx != null ) {
					mapUserIdx.remove( keepObj.getPKey() );
					if( mapUserIdx.size() <= 0 ) {
						indexByUserIdx.remove( keyUserIdx );
					}
				}
			}

			if( indexByUUserIdx != null ) {
				IGiKbTSecGrpMembByUUserIdxKey keyUUserIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGrpMemb().newByUUserIdxKey();
				keyUUserIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyUUserIdx.setRequiredTSecGroupId( keepObj.getRequiredTSecGroupId() );
				keyUUserIdx.setRequiredSecUserId( keepObj.getRequiredSecUserId() );
				indexByUUserIdx.remove( keyUUserIdx );
			}

			keepObj.setRec( Obj.getRec() );
			// Attach new object to alternate and duplicate indexes -- PKey stay stable

			if( indexByTenantIdx != null ) {
				IGiKbTSecGrpMembByTenantIdxKey keyTenantIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGrpMemb().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<IGiKbTSecGrpMembPKey, IGiKbTSecGrpMembObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByGroupIdx != null ) {
				IGiKbTSecGrpMembByGroupIdxKey keyGroupIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGrpMemb().newByGroupIdxKey();
				keyGroupIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyGroupIdx.setRequiredTSecGroupId( keepObj.getRequiredTSecGroupId() );
				Map<IGiKbTSecGrpMembPKey, IGiKbTSecGrpMembObj > mapGroupIdx = indexByGroupIdx.get( keyGroupIdx );
				if( mapGroupIdx != null ) {
					mapGroupIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByUserIdx != null ) {
				IGiKbTSecGrpMembByUserIdxKey keyUserIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGrpMemb().newByUserIdxKey();
				keyUserIdx.setRequiredSecUserId( keepObj.getRequiredSecUserId() );
				Map<IGiKbTSecGrpMembPKey, IGiKbTSecGrpMembObj > mapUserIdx = indexByUserIdx.get( keyUserIdx );
				if( mapUserIdx != null ) {
					mapUserIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByUUserIdx != null ) {
				IGiKbTSecGrpMembByUUserIdxKey keyUUserIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGrpMemb().newByUUserIdxKey();
				keyUUserIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyUUserIdx.setRequiredTSecGroupId( keepObj.getRequiredTSecGroupId() );
				keyUUserIdx.setRequiredSecUserId( keepObj.getRequiredSecUserId() );
				indexByUUserIdx.put( keyUUserIdx, keepObj );
			}

			if( allTSecGrpMemb != null ) {
				allTSecGrpMemb.put( keepObj.getPKey(), keepObj );
			}
		}
		else {
			keepObj = obj;
			keepObj.setIsNew( false );

			// Attach new object to PKey, all, alternate, and duplicate indexes
			members.put( keepObj.getPKey(), keepObj );
			if( allTSecGrpMemb != null ) {
				allTSecGrpMemb.put( keepObj.getPKey(), keepObj );
			}

			if( indexByTenantIdx != null ) {
				IGiKbTSecGrpMembByTenantIdxKey keyTenantIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGrpMemb().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<IGiKbTSecGrpMembPKey, IGiKbTSecGrpMembObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByGroupIdx != null ) {
				IGiKbTSecGrpMembByGroupIdxKey keyGroupIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGrpMemb().newByGroupIdxKey();
				keyGroupIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyGroupIdx.setRequiredTSecGroupId( keepObj.getRequiredTSecGroupId() );
				Map<IGiKbTSecGrpMembPKey, IGiKbTSecGrpMembObj > mapGroupIdx = indexByGroupIdx.get( keyGroupIdx );
				if( mapGroupIdx != null ) {
					mapGroupIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByUserIdx != null ) {
				IGiKbTSecGrpMembByUserIdxKey keyUserIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGrpMemb().newByUserIdxKey();
				keyUserIdx.setRequiredSecUserId( keepObj.getRequiredSecUserId() );
				Map<IGiKbTSecGrpMembPKey, IGiKbTSecGrpMembObj > mapUserIdx = indexByUserIdx.get( keyUserIdx );
				if( mapUserIdx != null ) {
					mapUserIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByUUserIdx != null ) {
				IGiKbTSecGrpMembByUUserIdxKey keyUUserIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGrpMemb().newByUUserIdxKey();
				keyUUserIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyUUserIdx.setRequiredTSecGroupId( keepObj.getRequiredTSecGroupId() );
				keyUUserIdx.setRequiredSecUserId( keepObj.getRequiredSecUserId() );
				indexByUUserIdx.put( keyUUserIdx, keepObj );
			}

		}
		return( keepObj );
	}

	@Override
	public IGiKbTSecGrpMembObj createTSecGrpMemb( IGiKbTSecGrpMembObj Obj ) {
		IGiKbTSecGrpMembObj obj = Obj;
		IGiKbTSecGrpMemb rec = obj.getTSecGrpMembRec();
		schema.getGiKbBackingStore().getTableTSecGrpMemb().createTSecGrpMemb(
			null,
			rec );
		obj.copyRecToPKey();
		obj = obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public IGiKbTSecGrpMembObj readTSecGrpMemb( IGiKbTSecGrpMembPKey pkey ) {
		return( readTSecGrpMemb( pkey, false ) );
	}

	@Override
	public IGiKbTSecGrpMembObj readTSecGrpMemb( IGiKbTSecGrpMembPKey pkey, boolean forceRead ) {
		IGiKbTSecGrpMembObj obj = null;
		if( ( ! forceRead ) && members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		else {
			IGiKbTSecGrpMemb readRec = schema.getGiKbBackingStore().getTableTSecGrpMemb().readDerivedByIdIdx( null,
						pkey.getRequiredTenantId(),
						pkey.getRequiredTSecGrpMembId() );
			if( readRec != null ) {
				obj = schema.getTSecGrpMembTableObj().newInstance();
				obj.setPKey( readRec.getPKey() );
				obj.setRec( readRec );
				obj = (IGiKbTSecGrpMembObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IGiKbTSecGrpMembObj readTSecGrpMemb( long TenantId,
		long TSecGrpMembId ) {
		return( readTSecGrpMemb( TenantId,
			TSecGrpMembId, false ) );
	}

	@Override
	public IGiKbTSecGrpMembObj readTSecGrpMemb( long TenantId,
		long TSecGrpMembId, boolean forceRead ) {
		IGiKbTSecGrpMembObj obj = null;
		IGiKbTSecGrpMemb readRec = schema.getGiKbBackingStore().getTableTSecGrpMemb().readDerivedByIdIdx( null,
			TenantId,
			TSecGrpMembId );
		if( readRec != null ) {
				obj = schema.getTSecGrpMembTableObj().newInstance();
			obj.setPKey( readRec.getPKey() );
			obj.setRec( readRec );
			obj = (IGiKbTSecGrpMembObj)obj.realise();
		}
		return( obj );
	}

	@Override
	public IGiKbTSecGrpMembObj readCachedTSecGrpMemb( IGiKbTSecGrpMembPKey pkey ) {
		IGiKbTSecGrpMembObj obj = null;
		if( members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		return( obj );
	}

	@Override
	public void reallyDeepDisposeTSecGrpMemb( IGiKbTSecGrpMembObj obj )
	{
		final String S_ProcName = "GiKbTSecGrpMembTableObj.reallyDeepDisposeTSecGrpMemb() ";
		String classCode;
		if( obj == null ) {
			return;
		}
		IGiKbTSecGrpMembPKey pkey = obj.getPKey();
		IGiKbTSecGrpMembObj existing = readCachedTSecGrpMemb( pkey );
		if( existing == null ) {
			return;
		}
		members.remove( pkey );
		IGiKbTSecGrpMembByTenantIdxKey keyTenantIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGrpMemb().newByTenantIdxKey();
		keyTenantIdx.setRequiredTenantId( existing.getRequiredTenantId() );

		IGiKbTSecGrpMembByGroupIdxKey keyGroupIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGrpMemb().newByGroupIdxKey();
		keyGroupIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		keyGroupIdx.setRequiredTSecGroupId( existing.getRequiredTSecGroupId() );

		IGiKbTSecGrpMembByUserIdxKey keyUserIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGrpMemb().newByUserIdxKey();
		keyUserIdx.setRequiredSecUserId( existing.getRequiredSecUserId() );

		IGiKbTSecGrpMembByUUserIdxKey keyUUserIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGrpMemb().newByUUserIdxKey();
		keyUUserIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		keyUUserIdx.setRequiredTSecGroupId( existing.getRequiredTSecGroupId() );
		keyUUserIdx.setRequiredSecUserId( existing.getRequiredSecUserId() );



		if( indexByTenantIdx != null ) {
			if( indexByTenantIdx.containsKey( keyTenantIdx ) ) {
				indexByTenantIdx.get( keyTenantIdx ).remove( pkey );
				if( indexByTenantIdx.get( keyTenantIdx ).size() <= 0 ) {
					indexByTenantIdx.remove( keyTenantIdx );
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
	public void deepDisposeTSecGrpMemb( IGiKbTSecGrpMembPKey pkey ) {
		IGiKbTSecGrpMembObj obj = readCachedTSecGrpMemb( pkey );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public IGiKbTSecGrpMembObj lockTSecGrpMemb( IGiKbTSecGrpMembPKey pkey ) {
		IGiKbTSecGrpMembObj locked = null;
		IGiKbTSecGrpMemb lockRec = schema.getGiKbBackingStore().getTableTSecGrpMemb().lockDerived( null, pkey );
		if( lockRec != null ) {
				locked = schema.getTSecGrpMembTableObj().newInstance();
			locked.setRec( lockRec );
			locked.setPKey( lockRec.getPKey() );
			locked = (IGiKbTSecGrpMembObj)locked.realise();
		}
		else {
			throw new CFCollisionDetectedException( getClass(), "lockTSecGrpMemb", pkey );
		}
		return( locked );
	}

	@Override
	public List<IGiKbTSecGrpMembObj> readAllTSecGrpMemb() {
		return( readAllTSecGrpMemb( false ) );
	}

	@Override
	public List<IGiKbTSecGrpMembObj> readAllTSecGrpMemb( boolean forceRead ) {
		final String S_ProcName = "readAllTSecGrpMemb";
		if( ( allTSecGrpMemb == null ) || forceRead ) {
			Map<IGiKbTSecGrpMembPKey, IGiKbTSecGrpMembObj> map = new HashMap<IGiKbTSecGrpMembPKey,IGiKbTSecGrpMembObj>();
			allTSecGrpMemb = map;
			IGiKbTSecGrpMemb[] recList = schema.getGiKbBackingStore().getTableTSecGrpMemb().readAllDerived( null );
			IGiKbTSecGrpMemb rec;
			IGiKbTSecGrpMembObj obj;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbTSecGrpMembObj realised = (IGiKbTSecGrpMembObj)obj.realise();
			}
		}
		int len = allTSecGrpMemb.size();
		IGiKbTSecGrpMembObj arr[] = new IGiKbTSecGrpMembObj[len];
		Iterator<IGiKbTSecGrpMembObj> valIter = allTSecGrpMemb.values().iterator();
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
		ArrayList<IGiKbTSecGrpMembObj> arrayList = new ArrayList<IGiKbTSecGrpMembObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbTSecGrpMembObj> cmp = new Comparator<IGiKbTSecGrpMembObj>() {
			@Override
			public int compare( IGiKbTSecGrpMembObj lhs, IGiKbTSecGrpMembObj rhs ) {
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
					IGiKbTSecGrpMembPKey lhsPKey = lhs.getPKey();
					IGiKbTSecGrpMembPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbTSecGrpMembObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbTSecGrpMembObj> readCachedAllTSecGrpMemb() {
		final String S_ProcName = "readCachedAllTSecGrpMemb";
		ArrayList<IGiKbTSecGrpMembObj> arrayList = new ArrayList<IGiKbTSecGrpMembObj>();
		if( allTSecGrpMemb != null ) {
			int len = allTSecGrpMemb.size();
			IGiKbTSecGrpMembObj arr[] = new IGiKbTSecGrpMembObj[len];
			Iterator<IGiKbTSecGrpMembObj> valIter = allTSecGrpMemb.values().iterator();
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
		Comparator<IGiKbTSecGrpMembObj> cmp = new Comparator<IGiKbTSecGrpMembObj>() {
			public int compare( IGiKbTSecGrpMembObj lhs, IGiKbTSecGrpMembObj rhs ) {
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
					IGiKbTSecGrpMembPKey lhsPKey = lhs.getPKey();
					IGiKbTSecGrpMembPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public IGiKbTSecGrpMembObj readTSecGrpMembByIdIdx( long TenantId,
		long TSecGrpMembId )
	{
		return( readTSecGrpMembByIdIdx( TenantId,
			TSecGrpMembId,
			false ) );
	}

	@Override
	public IGiKbTSecGrpMembObj readTSecGrpMembByIdIdx( long TenantId,
		long TSecGrpMembId, boolean forceRead )
	{
		IGiKbTSecGrpMembPKey pkey = schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGrpMemb().newPKey();
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredTSecGrpMembId( TSecGrpMembId );
		IGiKbTSecGrpMembObj obj = readTSecGrpMemb( pkey, forceRead );
		return( obj );
	}

	@Override
	public List<IGiKbTSecGrpMembObj> readTSecGrpMembByTenantIdx( long TenantId )
	{
		return( readTSecGrpMembByTenantIdx( TenantId,
			false ) );
	}

	@Override
	public List<IGiKbTSecGrpMembObj> readTSecGrpMembByTenantIdx( long TenantId,
		boolean forceRead )
	{
		final String S_ProcName = "readTSecGrpMembByTenantIdx";
		IGiKbTSecGrpMembByTenantIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGrpMemb().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		Map<IGiKbTSecGrpMembPKey, IGiKbTSecGrpMembObj> dict;
		if( indexByTenantIdx == null ) {
			indexByTenantIdx = new HashMap< IGiKbTSecGrpMembByTenantIdxKey,
				Map< IGiKbTSecGrpMembPKey, IGiKbTSecGrpMembObj > >();
		}
		if( ( ! forceRead ) && indexByTenantIdx.containsKey( key ) ) {
			dict = indexByTenantIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbTSecGrpMembPKey, IGiKbTSecGrpMembObj>();
			IGiKbTSecGrpMembObj obj;
			IGiKbTSecGrpMemb[] recList = schema.getGiKbBackingStore().getTableTSecGrpMemb().readDerivedByTenantIdx( null,
				TenantId );
			IGiKbTSecGrpMemb rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = schema.getTSecGrpMembTableObj().newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbTSecGrpMembObj realised = (IGiKbTSecGrpMembObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByTenantIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbTSecGrpMembObj arr[] = new IGiKbTSecGrpMembObj[len];
		Iterator<IGiKbTSecGrpMembObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbTSecGrpMembObj> arrayList = new ArrayList<IGiKbTSecGrpMembObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbTSecGrpMembObj> cmp = new Comparator<IGiKbTSecGrpMembObj>() {
			@Override
			public int compare( IGiKbTSecGrpMembObj lhs, IGiKbTSecGrpMembObj rhs ) {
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
					IGiKbTSecGrpMembPKey lhsPKey = lhs.getPKey();
					IGiKbTSecGrpMembPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbTSecGrpMembObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbTSecGrpMembObj> readTSecGrpMembByGroupIdx( long TenantId,
		int TSecGroupId )
	{
		return( readTSecGrpMembByGroupIdx( TenantId,
			TSecGroupId,
			false ) );
	}

	@Override
	public List<IGiKbTSecGrpMembObj> readTSecGrpMembByGroupIdx( long TenantId,
		int TSecGroupId,
		boolean forceRead )
	{
		final String S_ProcName = "readTSecGrpMembByGroupIdx";
		IGiKbTSecGrpMembByGroupIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGrpMemb().newByGroupIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredTSecGroupId( TSecGroupId );
		Map<IGiKbTSecGrpMembPKey, IGiKbTSecGrpMembObj> dict;
		if( indexByGroupIdx == null ) {
			indexByGroupIdx = new HashMap< IGiKbTSecGrpMembByGroupIdxKey,
				Map< IGiKbTSecGrpMembPKey, IGiKbTSecGrpMembObj > >();
		}
		if( ( ! forceRead ) && indexByGroupIdx.containsKey( key ) ) {
			dict = indexByGroupIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbTSecGrpMembPKey, IGiKbTSecGrpMembObj>();
			IGiKbTSecGrpMembObj obj;
			IGiKbTSecGrpMemb[] recList = schema.getGiKbBackingStore().getTableTSecGrpMemb().readDerivedByGroupIdx( null,
				TenantId,
				TSecGroupId );
			IGiKbTSecGrpMemb rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = schema.getTSecGrpMembTableObj().newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbTSecGrpMembObj realised = (IGiKbTSecGrpMembObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByGroupIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbTSecGrpMembObj arr[] = new IGiKbTSecGrpMembObj[len];
		Iterator<IGiKbTSecGrpMembObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbTSecGrpMembObj> arrayList = new ArrayList<IGiKbTSecGrpMembObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbTSecGrpMembObj> cmp = new Comparator<IGiKbTSecGrpMembObj>() {
			@Override
			public int compare( IGiKbTSecGrpMembObj lhs, IGiKbTSecGrpMembObj rhs ) {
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
					IGiKbTSecGrpMembPKey lhsPKey = lhs.getPKey();
					IGiKbTSecGrpMembPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbTSecGrpMembObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbTSecGrpMembObj> readTSecGrpMembByUserIdx( UUID SecUserId )
	{
		return( readTSecGrpMembByUserIdx( SecUserId,
			false ) );
	}

	@Override
	public List<IGiKbTSecGrpMembObj> readTSecGrpMembByUserIdx( UUID SecUserId,
		boolean forceRead )
	{
		final String S_ProcName = "readTSecGrpMembByUserIdx";
		IGiKbTSecGrpMembByUserIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGrpMemb().newByUserIdxKey();
		key.setRequiredSecUserId( SecUserId );
		Map<IGiKbTSecGrpMembPKey, IGiKbTSecGrpMembObj> dict;
		if( indexByUserIdx == null ) {
			indexByUserIdx = new HashMap< IGiKbTSecGrpMembByUserIdxKey,
				Map< IGiKbTSecGrpMembPKey, IGiKbTSecGrpMembObj > >();
		}
		if( ( ! forceRead ) && indexByUserIdx.containsKey( key ) ) {
			dict = indexByUserIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbTSecGrpMembPKey, IGiKbTSecGrpMembObj>();
			IGiKbTSecGrpMembObj obj;
			IGiKbTSecGrpMemb[] recList = schema.getGiKbBackingStore().getTableTSecGrpMemb().readDerivedByUserIdx( null,
				SecUserId );
			IGiKbTSecGrpMemb rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = schema.getTSecGrpMembTableObj().newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbTSecGrpMembObj realised = (IGiKbTSecGrpMembObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByUserIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbTSecGrpMembObj arr[] = new IGiKbTSecGrpMembObj[len];
		Iterator<IGiKbTSecGrpMembObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbTSecGrpMembObj> arrayList = new ArrayList<IGiKbTSecGrpMembObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbTSecGrpMembObj> cmp = new Comparator<IGiKbTSecGrpMembObj>() {
			@Override
			public int compare( IGiKbTSecGrpMembObj lhs, IGiKbTSecGrpMembObj rhs ) {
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
					IGiKbTSecGrpMembPKey lhsPKey = lhs.getPKey();
					IGiKbTSecGrpMembPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbTSecGrpMembObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public IGiKbTSecGrpMembObj readTSecGrpMembByUUserIdx( long TenantId,
		int TSecGroupId,
		UUID SecUserId )
	{
		return( readTSecGrpMembByUUserIdx( TenantId,
			TSecGroupId,
			SecUserId,
			false ) );
	}

	@Override
	public IGiKbTSecGrpMembObj readTSecGrpMembByUUserIdx( long TenantId,
		int TSecGroupId,
		UUID SecUserId, boolean forceRead )
	{
		if( indexByUUserIdx == null ) {
			indexByUUserIdx = new HashMap< IGiKbTSecGrpMembByUUserIdxKey,
				IGiKbTSecGrpMembObj >();
		}
		IGiKbTSecGrpMembByUUserIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGrpMemb().newByUUserIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredTSecGroupId( TSecGroupId );
		key.setRequiredSecUserId( SecUserId );
		IGiKbTSecGrpMembObj obj = null;
		if( ( ! forceRead ) && indexByUUserIdx.containsKey( key ) ) {
			obj = indexByUUserIdx.get( key );
		}
		else {
			IGiKbTSecGrpMemb rec = schema.getGiKbBackingStore().getTableTSecGrpMemb().readDerivedByUUserIdx( null,
				TenantId,
				TSecGroupId,
				SecUserId );
			if( rec != null ) {
				obj = schema.getTSecGrpMembTableObj().newInstance();
				obj.setRec( rec );
				obj.setPKey( rec.getPKey() );
				obj = (IGiKbTSecGrpMembObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IGiKbTSecGrpMembObj readCachedTSecGrpMembByIdIdx( long TenantId,
		long TSecGrpMembId )
	{
		IGiKbTSecGrpMembObj obj = null;
		IGiKbTSecGrpMembPKey pkey = schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGrpMemb().newPKey();
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredTSecGrpMembId( TSecGrpMembId );
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredTSecGrpMembId( TSecGrpMembId );
		obj = readCachedTSecGrpMemb( pkey );
		return( obj );
	}

	@Override
	public List<IGiKbTSecGrpMembObj> readCachedTSecGrpMembByTenantIdx( long TenantId )
	{
		final String S_ProcName = "readCachedTSecGrpMembByTenantIdx";
		IGiKbTSecGrpMembByTenantIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGrpMemb().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		ArrayList<IGiKbTSecGrpMembObj> arrayList = new ArrayList<IGiKbTSecGrpMembObj>();
		if( indexByTenantIdx != null ) {
			Map<IGiKbTSecGrpMembPKey, IGiKbTSecGrpMembObj> dict;
			if( indexByTenantIdx.containsKey( key ) ) {
				dict = indexByTenantIdx.get( key );
				int len = dict.size();
				IGiKbTSecGrpMembObj arr[] = new IGiKbTSecGrpMembObj[len];
				Iterator<IGiKbTSecGrpMembObj> valIter = dict.values().iterator();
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
			IGiKbTSecGrpMembObj obj;
			Iterator<IGiKbTSecGrpMembObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbTSecGrpMembObj> cmp = new Comparator<IGiKbTSecGrpMembObj>() {
			@Override
			public int compare( IGiKbTSecGrpMembObj lhs, IGiKbTSecGrpMembObj rhs ) {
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
					IGiKbTSecGrpMembPKey lhsPKey = lhs.getPKey();
					IGiKbTSecGrpMembPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public List<IGiKbTSecGrpMembObj> readCachedTSecGrpMembByGroupIdx( long TenantId,
		int TSecGroupId )
	{
		final String S_ProcName = "readCachedTSecGrpMembByGroupIdx";
		IGiKbTSecGrpMembByGroupIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGrpMemb().newByGroupIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredTSecGroupId( TSecGroupId );
		ArrayList<IGiKbTSecGrpMembObj> arrayList = new ArrayList<IGiKbTSecGrpMembObj>();
		if( indexByGroupIdx != null ) {
			Map<IGiKbTSecGrpMembPKey, IGiKbTSecGrpMembObj> dict;
			if( indexByGroupIdx.containsKey( key ) ) {
				dict = indexByGroupIdx.get( key );
				int len = dict.size();
				IGiKbTSecGrpMembObj arr[] = new IGiKbTSecGrpMembObj[len];
				Iterator<IGiKbTSecGrpMembObj> valIter = dict.values().iterator();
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
			IGiKbTSecGrpMembObj obj;
			Iterator<IGiKbTSecGrpMembObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbTSecGrpMembObj> cmp = new Comparator<IGiKbTSecGrpMembObj>() {
			@Override
			public int compare( IGiKbTSecGrpMembObj lhs, IGiKbTSecGrpMembObj rhs ) {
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
					IGiKbTSecGrpMembPKey lhsPKey = lhs.getPKey();
					IGiKbTSecGrpMembPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public List<IGiKbTSecGrpMembObj> readCachedTSecGrpMembByUserIdx( UUID SecUserId )
	{
		final String S_ProcName = "readCachedTSecGrpMembByUserIdx";
		IGiKbTSecGrpMembByUserIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGrpMemb().newByUserIdxKey();
		key.setRequiredSecUserId( SecUserId );
		ArrayList<IGiKbTSecGrpMembObj> arrayList = new ArrayList<IGiKbTSecGrpMembObj>();
		if( indexByUserIdx != null ) {
			Map<IGiKbTSecGrpMembPKey, IGiKbTSecGrpMembObj> dict;
			if( indexByUserIdx.containsKey( key ) ) {
				dict = indexByUserIdx.get( key );
				int len = dict.size();
				IGiKbTSecGrpMembObj arr[] = new IGiKbTSecGrpMembObj[len];
				Iterator<IGiKbTSecGrpMembObj> valIter = dict.values().iterator();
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
			IGiKbTSecGrpMembObj obj;
			Iterator<IGiKbTSecGrpMembObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbTSecGrpMembObj> cmp = new Comparator<IGiKbTSecGrpMembObj>() {
			@Override
			public int compare( IGiKbTSecGrpMembObj lhs, IGiKbTSecGrpMembObj rhs ) {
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
					IGiKbTSecGrpMembPKey lhsPKey = lhs.getPKey();
					IGiKbTSecGrpMembPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public IGiKbTSecGrpMembObj readCachedTSecGrpMembByUUserIdx( long TenantId,
		int TSecGroupId,
		UUID SecUserId )
	{
		IGiKbTSecGrpMembObj obj = null;
		IGiKbTSecGrpMembByUUserIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGrpMemb().newByUUserIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredTSecGroupId( TSecGroupId );
		key.setRequiredSecUserId( SecUserId );
		if( indexByUUserIdx != null ) {
			if( indexByUUserIdx.containsKey( key ) ) {
				obj = indexByUUserIdx.get( key );
			}
			else {
				Iterator<IGiKbTSecGrpMembObj> valIter = members.values().iterator();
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
			Iterator<IGiKbTSecGrpMembObj> valIter = members.values().iterator();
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
	public void deepDisposeTSecGrpMembByIdIdx( long TenantId,
		long TSecGrpMembId )
	{
		IGiKbTSecGrpMembObj obj = readCachedTSecGrpMembByIdIdx( TenantId,
				TSecGrpMembId );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public void deepDisposeTSecGrpMembByTenantIdx( long TenantId )
	{
		final String S_ProcName = "deepDisposeTSecGrpMembByTenantIdx";
		IGiKbTSecGrpMembObj obj;
		List<IGiKbTSecGrpMembObj> arrayList = readCachedTSecGrpMembByTenantIdx( TenantId );
		if( arrayList != null )  {
			Iterator<IGiKbTSecGrpMembObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeTSecGrpMembByGroupIdx( long TenantId,
		int TSecGroupId )
	{
		final String S_ProcName = "deepDisposeTSecGrpMembByGroupIdx";
		IGiKbTSecGrpMembObj obj;
		List<IGiKbTSecGrpMembObj> arrayList = readCachedTSecGrpMembByGroupIdx( TenantId,
				TSecGroupId );
		if( arrayList != null )  {
			Iterator<IGiKbTSecGrpMembObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeTSecGrpMembByUserIdx( UUID SecUserId )
	{
		final String S_ProcName = "deepDisposeTSecGrpMembByUserIdx";
		IGiKbTSecGrpMembObj obj;
		List<IGiKbTSecGrpMembObj> arrayList = readCachedTSecGrpMembByUserIdx( SecUserId );
		if( arrayList != null )  {
			Iterator<IGiKbTSecGrpMembObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeTSecGrpMembByUUserIdx( long TenantId,
		int TSecGroupId,
		UUID SecUserId )
	{
		IGiKbTSecGrpMembObj obj = readCachedTSecGrpMembByUUserIdx( TenantId,
				TSecGroupId,
				SecUserId );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public IGiKbTSecGrpMembObj updateTSecGrpMemb( IGiKbTSecGrpMembObj Obj ) {
		IGiKbTSecGrpMembObj obj = Obj;
		schema.getGiKbBackingStore().getTableTSecGrpMemb().updateTSecGrpMemb( null,
			Obj.getTSecGrpMembRec() );
		obj = (IGiKbTSecGrpMembObj)Obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public void deleteTSecGrpMemb( IGiKbTSecGrpMembObj Obj ) {
		IGiKbTSecGrpMembObj obj = Obj;
		schema.getGiKbBackingStore().getTableTSecGrpMemb().deleteTSecGrpMemb( null,
			obj.getTSecGrpMembRec() );
		Obj.forget();
	}

	@Override
	public void deleteTSecGrpMembByIdIdx( long TenantId,
		long TSecGrpMembId )
	{
		IGiKbTSecGrpMembObj obj = readTSecGrpMemb(TenantId,
				TSecGrpMembId);
		if( obj != null ) {
			IGiKbTSecGrpMembEditObj editObj = (IGiKbTSecGrpMembEditObj)obj.getEdit();
			boolean editStarted;
			if( editObj == null ) {
				editObj = (IGiKbTSecGrpMembEditObj)obj.beginEdit();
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
		deepDisposeTSecGrpMembByIdIdx( TenantId,
				TSecGrpMembId );
	}

	@Override
	public void deleteTSecGrpMembByTenantIdx( long TenantId )
	{
		IGiKbTSecGrpMembByTenantIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGrpMemb().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		if( indexByTenantIdx == null ) {
			indexByTenantIdx = new HashMap< IGiKbTSecGrpMembByTenantIdxKey,
				Map< IGiKbTSecGrpMembPKey, IGiKbTSecGrpMembObj > >();
		}
		if( indexByTenantIdx.containsKey( key ) ) {
			Map<IGiKbTSecGrpMembPKey, IGiKbTSecGrpMembObj> dict = indexByTenantIdx.get( key );
			schema.getGiKbBackingStore().getTableTSecGrpMemb().deleteTSecGrpMembByTenantIdx( null,
				TenantId );
			Iterator<IGiKbTSecGrpMembObj> iter = dict.values().iterator();
			IGiKbTSecGrpMembObj obj;
			List<IGiKbTSecGrpMembObj> toForget = new LinkedList<IGiKbTSecGrpMembObj>();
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
			schema.getGiKbBackingStore().getTableTSecGrpMemb().deleteTSecGrpMembByTenantIdx( null,
				TenantId );
		}
		deepDisposeTSecGrpMembByTenantIdx( TenantId );
	}

	@Override
	public void deleteTSecGrpMembByGroupIdx( long TenantId,
		int TSecGroupId )
	{
		IGiKbTSecGrpMembByGroupIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGrpMemb().newByGroupIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredTSecGroupId( TSecGroupId );
		if( indexByGroupIdx == null ) {
			indexByGroupIdx = new HashMap< IGiKbTSecGrpMembByGroupIdxKey,
				Map< IGiKbTSecGrpMembPKey, IGiKbTSecGrpMembObj > >();
		}
		if( indexByGroupIdx.containsKey( key ) ) {
			Map<IGiKbTSecGrpMembPKey, IGiKbTSecGrpMembObj> dict = indexByGroupIdx.get( key );
			schema.getGiKbBackingStore().getTableTSecGrpMemb().deleteTSecGrpMembByGroupIdx( null,
				TenantId,
				TSecGroupId );
			Iterator<IGiKbTSecGrpMembObj> iter = dict.values().iterator();
			IGiKbTSecGrpMembObj obj;
			List<IGiKbTSecGrpMembObj> toForget = new LinkedList<IGiKbTSecGrpMembObj>();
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
			schema.getGiKbBackingStore().getTableTSecGrpMemb().deleteTSecGrpMembByGroupIdx( null,
				TenantId,
				TSecGroupId );
		}
		deepDisposeTSecGrpMembByGroupIdx( TenantId,
				TSecGroupId );
	}

	@Override
	public void deleteTSecGrpMembByUserIdx( UUID SecUserId )
	{
		IGiKbTSecGrpMembByUserIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGrpMemb().newByUserIdxKey();
		key.setRequiredSecUserId( SecUserId );
		if( indexByUserIdx == null ) {
			indexByUserIdx = new HashMap< IGiKbTSecGrpMembByUserIdxKey,
				Map< IGiKbTSecGrpMembPKey, IGiKbTSecGrpMembObj > >();
		}
		if( indexByUserIdx.containsKey( key ) ) {
			Map<IGiKbTSecGrpMembPKey, IGiKbTSecGrpMembObj> dict = indexByUserIdx.get( key );
			schema.getGiKbBackingStore().getTableTSecGrpMemb().deleteTSecGrpMembByUserIdx( null,
				SecUserId );
			Iterator<IGiKbTSecGrpMembObj> iter = dict.values().iterator();
			IGiKbTSecGrpMembObj obj;
			List<IGiKbTSecGrpMembObj> toForget = new LinkedList<IGiKbTSecGrpMembObj>();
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
			schema.getGiKbBackingStore().getTableTSecGrpMemb().deleteTSecGrpMembByUserIdx( null,
				SecUserId );
		}
		deepDisposeTSecGrpMembByUserIdx( SecUserId );
	}

	@Override
	public void deleteTSecGrpMembByUUserIdx( long TenantId,
		int TSecGroupId,
		UUID SecUserId )
	{
		if( indexByUUserIdx == null ) {
			indexByUUserIdx = new HashMap< IGiKbTSecGrpMembByUUserIdxKey,
				IGiKbTSecGrpMembObj >();
		}
		IGiKbTSecGrpMembByUUserIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGrpMemb().newByUUserIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredTSecGroupId( TSecGroupId );
		key.setRequiredSecUserId( SecUserId );
		IGiKbTSecGrpMembObj obj = null;
		if( indexByUUserIdx.containsKey( key ) ) {
			obj = indexByUUserIdx.get( key );
			schema.getGiKbBackingStore().getTableTSecGrpMemb().deleteTSecGrpMembByUUserIdx( null,
				TenantId,
				TSecGroupId,
				SecUserId );
			obj.forget();
		}
		else {
			schema.getGiKbBackingStore().getTableTSecGrpMemb().deleteTSecGrpMembByUUserIdx( null,
				TenantId,
				TSecGroupId,
				SecUserId );
		}
		deepDisposeTSecGrpMembByUUserIdx( TenantId,
				TSecGroupId,
				SecUserId );
	}
}
