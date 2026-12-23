// Description: Java 25 Table Object implementation for SecGrpInc.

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

public class GiKbSecGrpIncTableObj
	implements IGiKbSecGrpIncTableObj
{
	protected IGiKbSchemaObj schema;
	protected static int runtimeClassCode = IGiKbSecGrpInc.CLASS_CODE;
	protected static final int backingClassCode = IGiKbSecGrpInc.CLASS_CODE;
	private Map<IGiKbSecGrpIncPKey, IGiKbSecGrpIncObj> members;
	private Map<IGiKbSecGrpIncPKey, IGiKbSecGrpIncObj> allSecGrpInc;
	private Map< IGiKbSecGrpIncByClusterIdxKey,
		Map<IGiKbSecGrpIncPKey, IGiKbSecGrpIncObj > > indexByClusterIdx;
	private Map< IGiKbSecGrpIncByGroupIdxKey,
		Map<IGiKbSecGrpIncPKey, IGiKbSecGrpIncObj > > indexByGroupIdx;
	private Map< IGiKbSecGrpIncByIncludeIdxKey,
		Map<IGiKbSecGrpIncPKey, IGiKbSecGrpIncObj > > indexByIncludeIdx;
	private Map< IGiKbSecGrpIncByUIncludeIdxKey,
		IGiKbSecGrpIncObj > indexByUIncludeIdx;
	public static String TABLE_NAME = "SecGrpInc";
	public static String TABLE_DBNAME = "secinc";

	public GiKbSecGrpIncTableObj() {
		schema = null;
		members = new HashMap<IGiKbSecGrpIncPKey, IGiKbSecGrpIncObj>();
		allSecGrpInc = null;
		indexByClusterIdx = null;
		indexByGroupIdx = null;
		indexByIncludeIdx = null;
		indexByUIncludeIdx = null;
	}

	public GiKbSecGrpIncTableObj( IGiKbSchemaObj argSchema ) {
		schema = (IGiKbSchemaObj)argSchema;
		members = new HashMap<IGiKbSecGrpIncPKey, IGiKbSecGrpIncObj>();
		allSecGrpInc = null;
		indexByClusterIdx = null;
		indexByGroupIdx = null;
		indexByIncludeIdx = null;
		indexByUIncludeIdx = null;
	}
	
	/**
	 *	Get class code always returns the runtime class code for the objects, which is not stable until the application is done initializing and registering its objects.
	 *
	 *	@return runtime classcode
	 */ 
	@Override
	public int getClassCode() {
		return GiKbSecGrpIncTableObj.getRuntimeClassCode();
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
			throw new CFArgumentUnderflowException(GiKbSecGrpIncTableObj.class, "setRuntimeClassCode", 1, "argNewClassCode", argNewClassCode, 1);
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
		allSecGrpInc = null;
		indexByClusterIdx = null;
		indexByGroupIdx = null;
		indexByIncludeIdx = null;
		indexByUIncludeIdx = null;
		List<IGiKbSecGrpIncObj> toForget = new LinkedList<IGiKbSecGrpIncObj>();
		IGiKbSecGrpIncObj cur = null;
		Iterator<IGiKbSecGrpIncObj> iter = members.values().iterator();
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
	 *	GiKbSecGrpIncObj.
	 */
	@Override
	public IGiKbSecGrpIncObj newInstance() {
		IGiKbSecGrpIncObj inst = new GiKbSecGrpIncObj( schema );
		return( inst );
	}

	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	GiKbSecGrpIncObj.
	 */
	@Override
	public IGiKbSecGrpIncEditObj newEditInstance( IGiKbSecGrpIncObj orig ) {
		IGiKbSecGrpIncEditObj edit = new GiKbSecGrpIncEditObj( orig );
		return( edit );
	}

	@Override
	public IGiKbSecGrpIncObj constructByClassCode( int backingClassCode ) {
		IGiKbSecGrpIncObj obj = null;
		if( backingClassCode == IGiKbSecGrpInc.CLASS_CODE) {
			obj = ((IGiKbSchemaObj)schema).getSecGrpIncTableObj().newInstance();
		}
		return( obj );
	}

	@Override
	public IGiKbSecGrpIncObj realiseSecGrpInc( IGiKbSecGrpIncObj Obj ) {
		IGiKbSecGrpIncObj obj = Obj;
		IGiKbSecGrpIncPKey pkey = obj.getPKey();
		IGiKbSecGrpIncObj keepObj = null;
		if( members.containsKey( pkey ) && ( null != members.get( pkey ) ) ) {
			IGiKbSecGrpIncObj existingObj = members.get( pkey );
			keepObj = existingObj;

			/*
			 *	We always rebind the data because if we're being called, some index has
			 *	been updated and is refreshing it's data, which may or may not have changed
			 */

			// Detach object from alternate and duplicate indexes, leave PKey alone

			if( indexByClusterIdx != null ) {
				IGiKbSecGrpIncByClusterIdxKey keyClusterIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGrpInc().newByClusterIdxKey();
				keyClusterIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				Map<IGiKbSecGrpIncPKey, IGiKbSecGrpIncObj > mapClusterIdx = indexByClusterIdx.get( keyClusterIdx );
				if( mapClusterIdx != null ) {
					mapClusterIdx.remove( keepObj.getPKey() );
					if( mapClusterIdx.size() <= 0 ) {
						indexByClusterIdx.remove( keyClusterIdx );
					}
				}
			}

			if( indexByGroupIdx != null ) {
				IGiKbSecGrpIncByGroupIdxKey keyGroupIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGrpInc().newByGroupIdxKey();
				keyGroupIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				keyGroupIdx.setRequiredSecGroupId( keepObj.getRequiredSecGroupId() );
				Map<IGiKbSecGrpIncPKey, IGiKbSecGrpIncObj > mapGroupIdx = indexByGroupIdx.get( keyGroupIdx );
				if( mapGroupIdx != null ) {
					mapGroupIdx.remove( keepObj.getPKey() );
					if( mapGroupIdx.size() <= 0 ) {
						indexByGroupIdx.remove( keyGroupIdx );
					}
				}
			}

			if( indexByIncludeIdx != null ) {
				IGiKbSecGrpIncByIncludeIdxKey keyIncludeIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGrpInc().newByIncludeIdxKey();
				keyIncludeIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				keyIncludeIdx.setRequiredIncludeGroupId( keepObj.getRequiredIncludeGroupId() );
				Map<IGiKbSecGrpIncPKey, IGiKbSecGrpIncObj > mapIncludeIdx = indexByIncludeIdx.get( keyIncludeIdx );
				if( mapIncludeIdx != null ) {
					mapIncludeIdx.remove( keepObj.getPKey() );
					if( mapIncludeIdx.size() <= 0 ) {
						indexByIncludeIdx.remove( keyIncludeIdx );
					}
				}
			}

			if( indexByUIncludeIdx != null ) {
				IGiKbSecGrpIncByUIncludeIdxKey keyUIncludeIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGrpInc().newByUIncludeIdxKey();
				keyUIncludeIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				keyUIncludeIdx.setRequiredSecGroupId( keepObj.getRequiredSecGroupId() );
				keyUIncludeIdx.setRequiredIncludeGroupId( keepObj.getRequiredIncludeGroupId() );
				indexByUIncludeIdx.remove( keyUIncludeIdx );
			}

			keepObj.setRec( Obj.getRec() );
			// Attach new object to alternate and duplicate indexes -- PKey stay stable

			if( indexByClusterIdx != null ) {
				IGiKbSecGrpIncByClusterIdxKey keyClusterIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGrpInc().newByClusterIdxKey();
				keyClusterIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				Map<IGiKbSecGrpIncPKey, IGiKbSecGrpIncObj > mapClusterIdx = indexByClusterIdx.get( keyClusterIdx );
				if( mapClusterIdx != null ) {
					mapClusterIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByGroupIdx != null ) {
				IGiKbSecGrpIncByGroupIdxKey keyGroupIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGrpInc().newByGroupIdxKey();
				keyGroupIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				keyGroupIdx.setRequiredSecGroupId( keepObj.getRequiredSecGroupId() );
				Map<IGiKbSecGrpIncPKey, IGiKbSecGrpIncObj > mapGroupIdx = indexByGroupIdx.get( keyGroupIdx );
				if( mapGroupIdx != null ) {
					mapGroupIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByIncludeIdx != null ) {
				IGiKbSecGrpIncByIncludeIdxKey keyIncludeIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGrpInc().newByIncludeIdxKey();
				keyIncludeIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				keyIncludeIdx.setRequiredIncludeGroupId( keepObj.getRequiredIncludeGroupId() );
				Map<IGiKbSecGrpIncPKey, IGiKbSecGrpIncObj > mapIncludeIdx = indexByIncludeIdx.get( keyIncludeIdx );
				if( mapIncludeIdx != null ) {
					mapIncludeIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByUIncludeIdx != null ) {
				IGiKbSecGrpIncByUIncludeIdxKey keyUIncludeIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGrpInc().newByUIncludeIdxKey();
				keyUIncludeIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				keyUIncludeIdx.setRequiredSecGroupId( keepObj.getRequiredSecGroupId() );
				keyUIncludeIdx.setRequiredIncludeGroupId( keepObj.getRequiredIncludeGroupId() );
				indexByUIncludeIdx.put( keyUIncludeIdx, keepObj );
			}

			if( allSecGrpInc != null ) {
				allSecGrpInc.put( keepObj.getPKey(), keepObj );
			}
		}
		else {
			keepObj = obj;
			keepObj.setIsNew( false );

			// Attach new object to PKey, all, alternate, and duplicate indexes
			members.put( keepObj.getPKey(), keepObj );
			if( allSecGrpInc != null ) {
				allSecGrpInc.put( keepObj.getPKey(), keepObj );
			}

			if( indexByClusterIdx != null ) {
				IGiKbSecGrpIncByClusterIdxKey keyClusterIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGrpInc().newByClusterIdxKey();
				keyClusterIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				Map<IGiKbSecGrpIncPKey, IGiKbSecGrpIncObj > mapClusterIdx = indexByClusterIdx.get( keyClusterIdx );
				if( mapClusterIdx != null ) {
					mapClusterIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByGroupIdx != null ) {
				IGiKbSecGrpIncByGroupIdxKey keyGroupIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGrpInc().newByGroupIdxKey();
				keyGroupIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				keyGroupIdx.setRequiredSecGroupId( keepObj.getRequiredSecGroupId() );
				Map<IGiKbSecGrpIncPKey, IGiKbSecGrpIncObj > mapGroupIdx = indexByGroupIdx.get( keyGroupIdx );
				if( mapGroupIdx != null ) {
					mapGroupIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByIncludeIdx != null ) {
				IGiKbSecGrpIncByIncludeIdxKey keyIncludeIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGrpInc().newByIncludeIdxKey();
				keyIncludeIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				keyIncludeIdx.setRequiredIncludeGroupId( keepObj.getRequiredIncludeGroupId() );
				Map<IGiKbSecGrpIncPKey, IGiKbSecGrpIncObj > mapIncludeIdx = indexByIncludeIdx.get( keyIncludeIdx );
				if( mapIncludeIdx != null ) {
					mapIncludeIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByUIncludeIdx != null ) {
				IGiKbSecGrpIncByUIncludeIdxKey keyUIncludeIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGrpInc().newByUIncludeIdxKey();
				keyUIncludeIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				keyUIncludeIdx.setRequiredSecGroupId( keepObj.getRequiredSecGroupId() );
				keyUIncludeIdx.setRequiredIncludeGroupId( keepObj.getRequiredIncludeGroupId() );
				indexByUIncludeIdx.put( keyUIncludeIdx, keepObj );
			}

		}
		return( keepObj );
	}

	@Override
	public IGiKbSecGrpIncObj createSecGrpInc( IGiKbSecGrpIncObj Obj ) {
		IGiKbSecGrpIncObj obj = Obj;
		IGiKbSecGrpInc rec = obj.getSecGrpIncRec();
		schema.getGiKbBackingStore().getTableSecGrpInc().createSecGrpInc(
			null,
			rec );
		obj.copyRecToPKey();
		obj = obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public IGiKbSecGrpIncObj readSecGrpInc( IGiKbSecGrpIncPKey pkey ) {
		return( readSecGrpInc( pkey, false ) );
	}

	@Override
	public IGiKbSecGrpIncObj readSecGrpInc( IGiKbSecGrpIncPKey pkey, boolean forceRead ) {
		IGiKbSecGrpIncObj obj = null;
		if( ( ! forceRead ) && members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		else {
			IGiKbSecGrpInc readRec = schema.getGiKbBackingStore().getTableSecGrpInc().readDerivedByIdIdx( null,
						pkey.getRequiredClusterId(),
						pkey.getRequiredSecGrpIncId() );
			if( readRec != null ) {
				obj = schema.getSecGrpIncTableObj().newInstance();
				obj.setPKey( readRec.getPKey() );
				obj.setRec( readRec );
				obj = (IGiKbSecGrpIncObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IGiKbSecGrpIncObj readSecGrpInc( long ClusterId,
		long SecGrpIncId ) {
		return( readSecGrpInc( ClusterId,
			SecGrpIncId, false ) );
	}

	@Override
	public IGiKbSecGrpIncObj readSecGrpInc( long ClusterId,
		long SecGrpIncId, boolean forceRead ) {
		IGiKbSecGrpIncObj obj = null;
		IGiKbSecGrpInc readRec = schema.getGiKbBackingStore().getTableSecGrpInc().readDerivedByIdIdx( null,
			ClusterId,
			SecGrpIncId );
		if( readRec != null ) {
				obj = schema.getSecGrpIncTableObj().newInstance();
			obj.setPKey( readRec.getPKey() );
			obj.setRec( readRec );
			obj = (IGiKbSecGrpIncObj)obj.realise();
		}
		return( obj );
	}

	@Override
	public IGiKbSecGrpIncObj readCachedSecGrpInc( IGiKbSecGrpIncPKey pkey ) {
		IGiKbSecGrpIncObj obj = null;
		if( members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		return( obj );
	}

	@Override
	public void reallyDeepDisposeSecGrpInc( IGiKbSecGrpIncObj obj )
	{
		final String S_ProcName = "GiKbSecGrpIncTableObj.reallyDeepDisposeSecGrpInc() ";
		String classCode;
		if( obj == null ) {
			return;
		}
		IGiKbSecGrpIncPKey pkey = obj.getPKey();
		IGiKbSecGrpIncObj existing = readCachedSecGrpInc( pkey );
		if( existing == null ) {
			return;
		}
		members.remove( pkey );
		IGiKbSecGrpIncByClusterIdxKey keyClusterIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGrpInc().newByClusterIdxKey();
		keyClusterIdx.setRequiredClusterId( existing.getRequiredClusterId() );

		IGiKbSecGrpIncByGroupIdxKey keyGroupIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGrpInc().newByGroupIdxKey();
		keyGroupIdx.setRequiredClusterId( existing.getRequiredClusterId() );
		keyGroupIdx.setRequiredSecGroupId( existing.getRequiredSecGroupId() );

		IGiKbSecGrpIncByIncludeIdxKey keyIncludeIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGrpInc().newByIncludeIdxKey();
		keyIncludeIdx.setRequiredClusterId( existing.getRequiredClusterId() );
		keyIncludeIdx.setRequiredIncludeGroupId( existing.getRequiredIncludeGroupId() );

		IGiKbSecGrpIncByUIncludeIdxKey keyUIncludeIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGrpInc().newByUIncludeIdxKey();
		keyUIncludeIdx.setRequiredClusterId( existing.getRequiredClusterId() );
		keyUIncludeIdx.setRequiredSecGroupId( existing.getRequiredSecGroupId() );
		keyUIncludeIdx.setRequiredIncludeGroupId( existing.getRequiredIncludeGroupId() );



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

		if( indexByIncludeIdx != null ) {
			if( indexByIncludeIdx.containsKey( keyIncludeIdx ) ) {
				indexByIncludeIdx.get( keyIncludeIdx ).remove( pkey );
				if( indexByIncludeIdx.get( keyIncludeIdx ).size() <= 0 ) {
					indexByIncludeIdx.remove( keyIncludeIdx );
				}
			}
		}

		if( indexByUIncludeIdx != null ) {
			indexByUIncludeIdx.remove( keyUIncludeIdx );
		}


	}
	@Override
	public void deepDisposeSecGrpInc( IGiKbSecGrpIncPKey pkey ) {
		IGiKbSecGrpIncObj obj = readCachedSecGrpInc( pkey );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public IGiKbSecGrpIncObj lockSecGrpInc( IGiKbSecGrpIncPKey pkey ) {
		IGiKbSecGrpIncObj locked = null;
		IGiKbSecGrpInc lockRec = schema.getGiKbBackingStore().getTableSecGrpInc().lockDerived( null, pkey );
		if( lockRec != null ) {
				locked = schema.getSecGrpIncTableObj().newInstance();
			locked.setRec( lockRec );
			locked.setPKey( lockRec.getPKey() );
			locked = (IGiKbSecGrpIncObj)locked.realise();
		}
		else {
			throw new CFCollisionDetectedException( getClass(), "lockSecGrpInc", pkey );
		}
		return( locked );
	}

	@Override
	public List<IGiKbSecGrpIncObj> readAllSecGrpInc() {
		return( readAllSecGrpInc( false ) );
	}

	@Override
	public List<IGiKbSecGrpIncObj> readAllSecGrpInc( boolean forceRead ) {
		final String S_ProcName = "readAllSecGrpInc";
		if( ( allSecGrpInc == null ) || forceRead ) {
			Map<IGiKbSecGrpIncPKey, IGiKbSecGrpIncObj> map = new HashMap<IGiKbSecGrpIncPKey,IGiKbSecGrpIncObj>();
			allSecGrpInc = map;
			IGiKbSecGrpInc[] recList = schema.getGiKbBackingStore().getTableSecGrpInc().readAllDerived( null );
			IGiKbSecGrpInc rec;
			IGiKbSecGrpIncObj obj;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbSecGrpIncObj realised = (IGiKbSecGrpIncObj)obj.realise();
			}
		}
		int len = allSecGrpInc.size();
		IGiKbSecGrpIncObj arr[] = new IGiKbSecGrpIncObj[len];
		Iterator<IGiKbSecGrpIncObj> valIter = allSecGrpInc.values().iterator();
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
		ArrayList<IGiKbSecGrpIncObj> arrayList = new ArrayList<IGiKbSecGrpIncObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbSecGrpIncObj> cmp = new Comparator<IGiKbSecGrpIncObj>() {
			@Override
			public int compare( IGiKbSecGrpIncObj lhs, IGiKbSecGrpIncObj rhs ) {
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
					IGiKbSecGrpIncPKey lhsPKey = lhs.getPKey();
					IGiKbSecGrpIncPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbSecGrpIncObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbSecGrpIncObj> readCachedAllSecGrpInc() {
		final String S_ProcName = "readCachedAllSecGrpInc";
		ArrayList<IGiKbSecGrpIncObj> arrayList = new ArrayList<IGiKbSecGrpIncObj>();
		if( allSecGrpInc != null ) {
			int len = allSecGrpInc.size();
			IGiKbSecGrpIncObj arr[] = new IGiKbSecGrpIncObj[len];
			Iterator<IGiKbSecGrpIncObj> valIter = allSecGrpInc.values().iterator();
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
		Comparator<IGiKbSecGrpIncObj> cmp = new Comparator<IGiKbSecGrpIncObj>() {
			public int compare( IGiKbSecGrpIncObj lhs, IGiKbSecGrpIncObj rhs ) {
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
					IGiKbSecGrpIncPKey lhsPKey = lhs.getPKey();
					IGiKbSecGrpIncPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public IGiKbSecGrpIncObj readSecGrpIncByIdIdx( long ClusterId,
		long SecGrpIncId )
	{
		return( readSecGrpIncByIdIdx( ClusterId,
			SecGrpIncId,
			false ) );
	}

	@Override
	public IGiKbSecGrpIncObj readSecGrpIncByIdIdx( long ClusterId,
		long SecGrpIncId, boolean forceRead )
	{
		IGiKbSecGrpIncPKey pkey = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGrpInc().newPKey();
		pkey.setRequiredClusterId( ClusterId );
		pkey.setRequiredSecGrpIncId( SecGrpIncId );
		IGiKbSecGrpIncObj obj = readSecGrpInc( pkey, forceRead );
		return( obj );
	}

	@Override
	public List<IGiKbSecGrpIncObj> readSecGrpIncByClusterIdx( long ClusterId )
	{
		return( readSecGrpIncByClusterIdx( ClusterId,
			false ) );
	}

	@Override
	public List<IGiKbSecGrpIncObj> readSecGrpIncByClusterIdx( long ClusterId,
		boolean forceRead )
	{
		final String S_ProcName = "readSecGrpIncByClusterIdx";
		IGiKbSecGrpIncByClusterIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGrpInc().newByClusterIdxKey();
		key.setRequiredClusterId( ClusterId );
		Map<IGiKbSecGrpIncPKey, IGiKbSecGrpIncObj> dict;
		if( indexByClusterIdx == null ) {
			indexByClusterIdx = new HashMap< IGiKbSecGrpIncByClusterIdxKey,
				Map< IGiKbSecGrpIncPKey, IGiKbSecGrpIncObj > >();
		}
		if( ( ! forceRead ) && indexByClusterIdx.containsKey( key ) ) {
			dict = indexByClusterIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbSecGrpIncPKey, IGiKbSecGrpIncObj>();
			IGiKbSecGrpIncObj obj;
			IGiKbSecGrpInc[] recList = schema.getGiKbBackingStore().getTableSecGrpInc().readDerivedByClusterIdx( null,
				ClusterId );
			IGiKbSecGrpInc rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = schema.getSecGrpIncTableObj().newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbSecGrpIncObj realised = (IGiKbSecGrpIncObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByClusterIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbSecGrpIncObj arr[] = new IGiKbSecGrpIncObj[len];
		Iterator<IGiKbSecGrpIncObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbSecGrpIncObj> arrayList = new ArrayList<IGiKbSecGrpIncObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbSecGrpIncObj> cmp = new Comparator<IGiKbSecGrpIncObj>() {
			@Override
			public int compare( IGiKbSecGrpIncObj lhs, IGiKbSecGrpIncObj rhs ) {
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
					IGiKbSecGrpIncPKey lhsPKey = lhs.getPKey();
					IGiKbSecGrpIncPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbSecGrpIncObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbSecGrpIncObj> readSecGrpIncByGroupIdx( long ClusterId,
		int SecGroupId )
	{
		return( readSecGrpIncByGroupIdx( ClusterId,
			SecGroupId,
			false ) );
	}

	@Override
	public List<IGiKbSecGrpIncObj> readSecGrpIncByGroupIdx( long ClusterId,
		int SecGroupId,
		boolean forceRead )
	{
		final String S_ProcName = "readSecGrpIncByGroupIdx";
		IGiKbSecGrpIncByGroupIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGrpInc().newByGroupIdxKey();
		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecGroupId( SecGroupId );
		Map<IGiKbSecGrpIncPKey, IGiKbSecGrpIncObj> dict;
		if( indexByGroupIdx == null ) {
			indexByGroupIdx = new HashMap< IGiKbSecGrpIncByGroupIdxKey,
				Map< IGiKbSecGrpIncPKey, IGiKbSecGrpIncObj > >();
		}
		if( ( ! forceRead ) && indexByGroupIdx.containsKey( key ) ) {
			dict = indexByGroupIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbSecGrpIncPKey, IGiKbSecGrpIncObj>();
			IGiKbSecGrpIncObj obj;
			IGiKbSecGrpInc[] recList = schema.getGiKbBackingStore().getTableSecGrpInc().readDerivedByGroupIdx( null,
				ClusterId,
				SecGroupId );
			IGiKbSecGrpInc rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = schema.getSecGrpIncTableObj().newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbSecGrpIncObj realised = (IGiKbSecGrpIncObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByGroupIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbSecGrpIncObj arr[] = new IGiKbSecGrpIncObj[len];
		Iterator<IGiKbSecGrpIncObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbSecGrpIncObj> arrayList = new ArrayList<IGiKbSecGrpIncObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbSecGrpIncObj> cmp = new Comparator<IGiKbSecGrpIncObj>() {
			@Override
			public int compare( IGiKbSecGrpIncObj lhs, IGiKbSecGrpIncObj rhs ) {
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
					IGiKbSecGrpIncPKey lhsPKey = lhs.getPKey();
					IGiKbSecGrpIncPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbSecGrpIncObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbSecGrpIncObj> readSecGrpIncByIncludeIdx( long ClusterId,
		int IncludeGroupId )
	{
		return( readSecGrpIncByIncludeIdx( ClusterId,
			IncludeGroupId,
			false ) );
	}

	@Override
	public List<IGiKbSecGrpIncObj> readSecGrpIncByIncludeIdx( long ClusterId,
		int IncludeGroupId,
		boolean forceRead )
	{
		final String S_ProcName = "readSecGrpIncByIncludeIdx";
		IGiKbSecGrpIncByIncludeIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGrpInc().newByIncludeIdxKey();
		key.setRequiredClusterId( ClusterId );
		key.setRequiredIncludeGroupId( IncludeGroupId );
		Map<IGiKbSecGrpIncPKey, IGiKbSecGrpIncObj> dict;
		if( indexByIncludeIdx == null ) {
			indexByIncludeIdx = new HashMap< IGiKbSecGrpIncByIncludeIdxKey,
				Map< IGiKbSecGrpIncPKey, IGiKbSecGrpIncObj > >();
		}
		if( ( ! forceRead ) && indexByIncludeIdx.containsKey( key ) ) {
			dict = indexByIncludeIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbSecGrpIncPKey, IGiKbSecGrpIncObj>();
			IGiKbSecGrpIncObj obj;
			IGiKbSecGrpInc[] recList = schema.getGiKbBackingStore().getTableSecGrpInc().readDerivedByIncludeIdx( null,
				ClusterId,
				IncludeGroupId );
			IGiKbSecGrpInc rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = schema.getSecGrpIncTableObj().newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbSecGrpIncObj realised = (IGiKbSecGrpIncObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByIncludeIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbSecGrpIncObj arr[] = new IGiKbSecGrpIncObj[len];
		Iterator<IGiKbSecGrpIncObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbSecGrpIncObj> arrayList = new ArrayList<IGiKbSecGrpIncObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbSecGrpIncObj> cmp = new Comparator<IGiKbSecGrpIncObj>() {
			@Override
			public int compare( IGiKbSecGrpIncObj lhs, IGiKbSecGrpIncObj rhs ) {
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
					IGiKbSecGrpIncPKey lhsPKey = lhs.getPKey();
					IGiKbSecGrpIncPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbSecGrpIncObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public IGiKbSecGrpIncObj readSecGrpIncByUIncludeIdx( long ClusterId,
		int SecGroupId,
		int IncludeGroupId )
	{
		return( readSecGrpIncByUIncludeIdx( ClusterId,
			SecGroupId,
			IncludeGroupId,
			false ) );
	}

	@Override
	public IGiKbSecGrpIncObj readSecGrpIncByUIncludeIdx( long ClusterId,
		int SecGroupId,
		int IncludeGroupId, boolean forceRead )
	{
		if( indexByUIncludeIdx == null ) {
			indexByUIncludeIdx = new HashMap< IGiKbSecGrpIncByUIncludeIdxKey,
				IGiKbSecGrpIncObj >();
		}
		IGiKbSecGrpIncByUIncludeIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGrpInc().newByUIncludeIdxKey();
		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecGroupId( SecGroupId );
		key.setRequiredIncludeGroupId( IncludeGroupId );
		IGiKbSecGrpIncObj obj = null;
		if( ( ! forceRead ) && indexByUIncludeIdx.containsKey( key ) ) {
			obj = indexByUIncludeIdx.get( key );
		}
		else {
			IGiKbSecGrpInc rec = schema.getGiKbBackingStore().getTableSecGrpInc().readDerivedByUIncludeIdx( null,
				ClusterId,
				SecGroupId,
				IncludeGroupId );
			if( rec != null ) {
				obj = schema.getSecGrpIncTableObj().newInstance();
				obj.setRec( rec );
				obj.setPKey( rec.getPKey() );
				obj = (IGiKbSecGrpIncObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IGiKbSecGrpIncObj readCachedSecGrpIncByIdIdx( long ClusterId,
		long SecGrpIncId )
	{
		IGiKbSecGrpIncObj obj = null;
		IGiKbSecGrpIncPKey pkey = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGrpInc().newPKey();
		pkey.setRequiredClusterId( ClusterId );
		pkey.setRequiredSecGrpIncId( SecGrpIncId );
		pkey.setRequiredClusterId( ClusterId );
		pkey.setRequiredSecGrpIncId( SecGrpIncId );
		obj = readCachedSecGrpInc( pkey );
		return( obj );
	}

	@Override
	public List<IGiKbSecGrpIncObj> readCachedSecGrpIncByClusterIdx( long ClusterId )
	{
		final String S_ProcName = "readCachedSecGrpIncByClusterIdx";
		IGiKbSecGrpIncByClusterIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGrpInc().newByClusterIdxKey();
		key.setRequiredClusterId( ClusterId );
		ArrayList<IGiKbSecGrpIncObj> arrayList = new ArrayList<IGiKbSecGrpIncObj>();
		if( indexByClusterIdx != null ) {
			Map<IGiKbSecGrpIncPKey, IGiKbSecGrpIncObj> dict;
			if( indexByClusterIdx.containsKey( key ) ) {
				dict = indexByClusterIdx.get( key );
				int len = dict.size();
				IGiKbSecGrpIncObj arr[] = new IGiKbSecGrpIncObj[len];
				Iterator<IGiKbSecGrpIncObj> valIter = dict.values().iterator();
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
			IGiKbSecGrpIncObj obj;
			Iterator<IGiKbSecGrpIncObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbSecGrpIncObj> cmp = new Comparator<IGiKbSecGrpIncObj>() {
			@Override
			public int compare( IGiKbSecGrpIncObj lhs, IGiKbSecGrpIncObj rhs ) {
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
					IGiKbSecGrpIncPKey lhsPKey = lhs.getPKey();
					IGiKbSecGrpIncPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public List<IGiKbSecGrpIncObj> readCachedSecGrpIncByGroupIdx( long ClusterId,
		int SecGroupId )
	{
		final String S_ProcName = "readCachedSecGrpIncByGroupIdx";
		IGiKbSecGrpIncByGroupIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGrpInc().newByGroupIdxKey();
		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecGroupId( SecGroupId );
		ArrayList<IGiKbSecGrpIncObj> arrayList = new ArrayList<IGiKbSecGrpIncObj>();
		if( indexByGroupIdx != null ) {
			Map<IGiKbSecGrpIncPKey, IGiKbSecGrpIncObj> dict;
			if( indexByGroupIdx.containsKey( key ) ) {
				dict = indexByGroupIdx.get( key );
				int len = dict.size();
				IGiKbSecGrpIncObj arr[] = new IGiKbSecGrpIncObj[len];
				Iterator<IGiKbSecGrpIncObj> valIter = dict.values().iterator();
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
			IGiKbSecGrpIncObj obj;
			Iterator<IGiKbSecGrpIncObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbSecGrpIncObj> cmp = new Comparator<IGiKbSecGrpIncObj>() {
			@Override
			public int compare( IGiKbSecGrpIncObj lhs, IGiKbSecGrpIncObj rhs ) {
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
					IGiKbSecGrpIncPKey lhsPKey = lhs.getPKey();
					IGiKbSecGrpIncPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public List<IGiKbSecGrpIncObj> readCachedSecGrpIncByIncludeIdx( long ClusterId,
		int IncludeGroupId )
	{
		final String S_ProcName = "readCachedSecGrpIncByIncludeIdx";
		IGiKbSecGrpIncByIncludeIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGrpInc().newByIncludeIdxKey();
		key.setRequiredClusterId( ClusterId );
		key.setRequiredIncludeGroupId( IncludeGroupId );
		ArrayList<IGiKbSecGrpIncObj> arrayList = new ArrayList<IGiKbSecGrpIncObj>();
		if( indexByIncludeIdx != null ) {
			Map<IGiKbSecGrpIncPKey, IGiKbSecGrpIncObj> dict;
			if( indexByIncludeIdx.containsKey( key ) ) {
				dict = indexByIncludeIdx.get( key );
				int len = dict.size();
				IGiKbSecGrpIncObj arr[] = new IGiKbSecGrpIncObj[len];
				Iterator<IGiKbSecGrpIncObj> valIter = dict.values().iterator();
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
			IGiKbSecGrpIncObj obj;
			Iterator<IGiKbSecGrpIncObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbSecGrpIncObj> cmp = new Comparator<IGiKbSecGrpIncObj>() {
			@Override
			public int compare( IGiKbSecGrpIncObj lhs, IGiKbSecGrpIncObj rhs ) {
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
					IGiKbSecGrpIncPKey lhsPKey = lhs.getPKey();
					IGiKbSecGrpIncPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public IGiKbSecGrpIncObj readCachedSecGrpIncByUIncludeIdx( long ClusterId,
		int SecGroupId,
		int IncludeGroupId )
	{
		IGiKbSecGrpIncObj obj = null;
		IGiKbSecGrpIncByUIncludeIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGrpInc().newByUIncludeIdxKey();
		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecGroupId( SecGroupId );
		key.setRequiredIncludeGroupId( IncludeGroupId );
		if( indexByUIncludeIdx != null ) {
			if( indexByUIncludeIdx.containsKey( key ) ) {
				obj = indexByUIncludeIdx.get( key );
			}
			else {
				Iterator<IGiKbSecGrpIncObj> valIter = members.values().iterator();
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
			Iterator<IGiKbSecGrpIncObj> valIter = members.values().iterator();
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
	public void deepDisposeSecGrpIncByIdIdx( long ClusterId,
		long SecGrpIncId )
	{
		IGiKbSecGrpIncObj obj = readCachedSecGrpIncByIdIdx( ClusterId,
				SecGrpIncId );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public void deepDisposeSecGrpIncByClusterIdx( long ClusterId )
	{
		final String S_ProcName = "deepDisposeSecGrpIncByClusterIdx";
		IGiKbSecGrpIncObj obj;
		List<IGiKbSecGrpIncObj> arrayList = readCachedSecGrpIncByClusterIdx( ClusterId );
		if( arrayList != null )  {
			Iterator<IGiKbSecGrpIncObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeSecGrpIncByGroupIdx( long ClusterId,
		int SecGroupId )
	{
		final String S_ProcName = "deepDisposeSecGrpIncByGroupIdx";
		IGiKbSecGrpIncObj obj;
		List<IGiKbSecGrpIncObj> arrayList = readCachedSecGrpIncByGroupIdx( ClusterId,
				SecGroupId );
		if( arrayList != null )  {
			Iterator<IGiKbSecGrpIncObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeSecGrpIncByIncludeIdx( long ClusterId,
		int IncludeGroupId )
	{
		final String S_ProcName = "deepDisposeSecGrpIncByIncludeIdx";
		IGiKbSecGrpIncObj obj;
		List<IGiKbSecGrpIncObj> arrayList = readCachedSecGrpIncByIncludeIdx( ClusterId,
				IncludeGroupId );
		if( arrayList != null )  {
			Iterator<IGiKbSecGrpIncObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeSecGrpIncByUIncludeIdx( long ClusterId,
		int SecGroupId,
		int IncludeGroupId )
	{
		IGiKbSecGrpIncObj obj = readCachedSecGrpIncByUIncludeIdx( ClusterId,
				SecGroupId,
				IncludeGroupId );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public IGiKbSecGrpIncObj updateSecGrpInc( IGiKbSecGrpIncObj Obj ) {
		IGiKbSecGrpIncObj obj = Obj;
		schema.getGiKbBackingStore().getTableSecGrpInc().updateSecGrpInc( null,
			Obj.getSecGrpIncRec() );
		obj = (IGiKbSecGrpIncObj)Obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public void deleteSecGrpInc( IGiKbSecGrpIncObj Obj ) {
		IGiKbSecGrpIncObj obj = Obj;
		schema.getGiKbBackingStore().getTableSecGrpInc().deleteSecGrpInc( null,
			obj.getSecGrpIncRec() );
		Obj.forget();
	}

	@Override
	public void deleteSecGrpIncByIdIdx( long ClusterId,
		long SecGrpIncId )
	{
		IGiKbSecGrpIncObj obj = readSecGrpInc(ClusterId,
				SecGrpIncId);
		if( obj != null ) {
			IGiKbSecGrpIncEditObj editObj = (IGiKbSecGrpIncEditObj)obj.getEdit();
			boolean editStarted;
			if( editObj == null ) {
				editObj = (IGiKbSecGrpIncEditObj)obj.beginEdit();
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
		deepDisposeSecGrpIncByIdIdx( ClusterId,
				SecGrpIncId );
	}

	@Override
	public void deleteSecGrpIncByClusterIdx( long ClusterId )
	{
		IGiKbSecGrpIncByClusterIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGrpInc().newByClusterIdxKey();
		key.setRequiredClusterId( ClusterId );
		if( indexByClusterIdx == null ) {
			indexByClusterIdx = new HashMap< IGiKbSecGrpIncByClusterIdxKey,
				Map< IGiKbSecGrpIncPKey, IGiKbSecGrpIncObj > >();
		}
		if( indexByClusterIdx.containsKey( key ) ) {
			Map<IGiKbSecGrpIncPKey, IGiKbSecGrpIncObj> dict = indexByClusterIdx.get( key );
			schema.getGiKbBackingStore().getTableSecGrpInc().deleteSecGrpIncByClusterIdx( null,
				ClusterId );
			Iterator<IGiKbSecGrpIncObj> iter = dict.values().iterator();
			IGiKbSecGrpIncObj obj;
			List<IGiKbSecGrpIncObj> toForget = new LinkedList<IGiKbSecGrpIncObj>();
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
			schema.getGiKbBackingStore().getTableSecGrpInc().deleteSecGrpIncByClusterIdx( null,
				ClusterId );
		}
		deepDisposeSecGrpIncByClusterIdx( ClusterId );
	}

	@Override
	public void deleteSecGrpIncByGroupIdx( long ClusterId,
		int SecGroupId )
	{
		IGiKbSecGrpIncByGroupIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGrpInc().newByGroupIdxKey();
		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecGroupId( SecGroupId );
		if( indexByGroupIdx == null ) {
			indexByGroupIdx = new HashMap< IGiKbSecGrpIncByGroupIdxKey,
				Map< IGiKbSecGrpIncPKey, IGiKbSecGrpIncObj > >();
		}
		if( indexByGroupIdx.containsKey( key ) ) {
			Map<IGiKbSecGrpIncPKey, IGiKbSecGrpIncObj> dict = indexByGroupIdx.get( key );
			schema.getGiKbBackingStore().getTableSecGrpInc().deleteSecGrpIncByGroupIdx( null,
				ClusterId,
				SecGroupId );
			Iterator<IGiKbSecGrpIncObj> iter = dict.values().iterator();
			IGiKbSecGrpIncObj obj;
			List<IGiKbSecGrpIncObj> toForget = new LinkedList<IGiKbSecGrpIncObj>();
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
			schema.getGiKbBackingStore().getTableSecGrpInc().deleteSecGrpIncByGroupIdx( null,
				ClusterId,
				SecGroupId );
		}
		deepDisposeSecGrpIncByGroupIdx( ClusterId,
				SecGroupId );
	}

	@Override
	public void deleteSecGrpIncByIncludeIdx( long ClusterId,
		int IncludeGroupId )
	{
		IGiKbSecGrpIncByIncludeIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGrpInc().newByIncludeIdxKey();
		key.setRequiredClusterId( ClusterId );
		key.setRequiredIncludeGroupId( IncludeGroupId );
		if( indexByIncludeIdx == null ) {
			indexByIncludeIdx = new HashMap< IGiKbSecGrpIncByIncludeIdxKey,
				Map< IGiKbSecGrpIncPKey, IGiKbSecGrpIncObj > >();
		}
		if( indexByIncludeIdx.containsKey( key ) ) {
			Map<IGiKbSecGrpIncPKey, IGiKbSecGrpIncObj> dict = indexByIncludeIdx.get( key );
			schema.getGiKbBackingStore().getTableSecGrpInc().deleteSecGrpIncByIncludeIdx( null,
				ClusterId,
				IncludeGroupId );
			Iterator<IGiKbSecGrpIncObj> iter = dict.values().iterator();
			IGiKbSecGrpIncObj obj;
			List<IGiKbSecGrpIncObj> toForget = new LinkedList<IGiKbSecGrpIncObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByIncludeIdx.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableSecGrpInc().deleteSecGrpIncByIncludeIdx( null,
				ClusterId,
				IncludeGroupId );
		}
		deepDisposeSecGrpIncByIncludeIdx( ClusterId,
				IncludeGroupId );
	}

	@Override
	public void deleteSecGrpIncByUIncludeIdx( long ClusterId,
		int SecGroupId,
		int IncludeGroupId )
	{
		if( indexByUIncludeIdx == null ) {
			indexByUIncludeIdx = new HashMap< IGiKbSecGrpIncByUIncludeIdxKey,
				IGiKbSecGrpIncObj >();
		}
		IGiKbSecGrpIncByUIncludeIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactorySecGrpInc().newByUIncludeIdxKey();
		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecGroupId( SecGroupId );
		key.setRequiredIncludeGroupId( IncludeGroupId );
		IGiKbSecGrpIncObj obj = null;
		if( indexByUIncludeIdx.containsKey( key ) ) {
			obj = indexByUIncludeIdx.get( key );
			schema.getGiKbBackingStore().getTableSecGrpInc().deleteSecGrpIncByUIncludeIdx( null,
				ClusterId,
				SecGroupId,
				IncludeGroupId );
			obj.forget();
		}
		else {
			schema.getGiKbBackingStore().getTableSecGrpInc().deleteSecGrpIncByUIncludeIdx( null,
				ClusterId,
				SecGroupId,
				IncludeGroupId );
		}
		deepDisposeSecGrpIncByUIncludeIdx( ClusterId,
				SecGroupId,
				IncludeGroupId );
	}
}
