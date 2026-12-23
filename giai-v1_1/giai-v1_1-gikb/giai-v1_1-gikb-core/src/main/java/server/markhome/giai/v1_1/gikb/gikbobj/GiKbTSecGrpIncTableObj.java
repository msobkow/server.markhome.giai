// Description: Java 25 Table Object implementation for TSecGrpInc.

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

public class GiKbTSecGrpIncTableObj
	implements IGiKbTSecGrpIncTableObj
{
	protected IGiKbSchemaObj schema;
	protected static int runtimeClassCode = IGiKbTSecGrpInc.CLASS_CODE;
	protected static final int backingClassCode = IGiKbTSecGrpInc.CLASS_CODE;
	private Map<IGiKbTSecGrpIncPKey, IGiKbTSecGrpIncObj> members;
	private Map<IGiKbTSecGrpIncPKey, IGiKbTSecGrpIncObj> allTSecGrpInc;
	private Map< IGiKbTSecGrpIncByTenantIdxKey,
		Map<IGiKbTSecGrpIncPKey, IGiKbTSecGrpIncObj > > indexByTenantIdx;
	private Map< IGiKbTSecGrpIncByGroupIdxKey,
		Map<IGiKbTSecGrpIncPKey, IGiKbTSecGrpIncObj > > indexByGroupIdx;
	private Map< IGiKbTSecGrpIncByIncludeIdxKey,
		Map<IGiKbTSecGrpIncPKey, IGiKbTSecGrpIncObj > > indexByIncludeIdx;
	private Map< IGiKbTSecGrpIncByUIncludeIdxKey,
		IGiKbTSecGrpIncObj > indexByUIncludeIdx;
	public static String TABLE_NAME = "TSecGrpInc";
	public static String TABLE_DBNAME = "tsecinc";

	public GiKbTSecGrpIncTableObj() {
		schema = null;
		members = new HashMap<IGiKbTSecGrpIncPKey, IGiKbTSecGrpIncObj>();
		allTSecGrpInc = null;
		indexByTenantIdx = null;
		indexByGroupIdx = null;
		indexByIncludeIdx = null;
		indexByUIncludeIdx = null;
	}

	public GiKbTSecGrpIncTableObj( IGiKbSchemaObj argSchema ) {
		schema = (IGiKbSchemaObj)argSchema;
		members = new HashMap<IGiKbTSecGrpIncPKey, IGiKbTSecGrpIncObj>();
		allTSecGrpInc = null;
		indexByTenantIdx = null;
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
		return GiKbTSecGrpIncTableObj.getRuntimeClassCode();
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
			throw new CFArgumentUnderflowException(GiKbTSecGrpIncTableObj.class, "setRuntimeClassCode", 1, "argNewClassCode", argNewClassCode, 1);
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
		allTSecGrpInc = null;
		indexByTenantIdx = null;
		indexByGroupIdx = null;
		indexByIncludeIdx = null;
		indexByUIncludeIdx = null;
		List<IGiKbTSecGrpIncObj> toForget = new LinkedList<IGiKbTSecGrpIncObj>();
		IGiKbTSecGrpIncObj cur = null;
		Iterator<IGiKbTSecGrpIncObj> iter = members.values().iterator();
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
	 *	GiKbTSecGrpIncObj.
	 */
	@Override
	public IGiKbTSecGrpIncObj newInstance() {
		IGiKbTSecGrpIncObj inst = new GiKbTSecGrpIncObj( schema );
		return( inst );
	}

	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	GiKbTSecGrpIncObj.
	 */
	@Override
	public IGiKbTSecGrpIncEditObj newEditInstance( IGiKbTSecGrpIncObj orig ) {
		IGiKbTSecGrpIncEditObj edit = new GiKbTSecGrpIncEditObj( orig );
		return( edit );
	}

	@Override
	public IGiKbTSecGrpIncObj constructByClassCode( int backingClassCode ) {
		IGiKbTSecGrpIncObj obj = null;
		if( backingClassCode == IGiKbTSecGrpInc.CLASS_CODE) {
			obj = ((IGiKbSchemaObj)schema).getTSecGrpIncTableObj().newInstance();
		}
		return( obj );
	}

	@Override
	public IGiKbTSecGrpIncObj realiseTSecGrpInc( IGiKbTSecGrpIncObj Obj ) {
		IGiKbTSecGrpIncObj obj = Obj;
		IGiKbTSecGrpIncPKey pkey = obj.getPKey();
		IGiKbTSecGrpIncObj keepObj = null;
		if( members.containsKey( pkey ) && ( null != members.get( pkey ) ) ) {
			IGiKbTSecGrpIncObj existingObj = members.get( pkey );
			keepObj = existingObj;

			/*
			 *	We always rebind the data because if we're being called, some index has
			 *	been updated and is refreshing it's data, which may or may not have changed
			 */

			// Detach object from alternate and duplicate indexes, leave PKey alone

			if( indexByTenantIdx != null ) {
				IGiKbTSecGrpIncByTenantIdxKey keyTenantIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGrpInc().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<IGiKbTSecGrpIncPKey, IGiKbTSecGrpIncObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.remove( keepObj.getPKey() );
					if( mapTenantIdx.size() <= 0 ) {
						indexByTenantIdx.remove( keyTenantIdx );
					}
				}
			}

			if( indexByGroupIdx != null ) {
				IGiKbTSecGrpIncByGroupIdxKey keyGroupIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGrpInc().newByGroupIdxKey();
				keyGroupIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyGroupIdx.setRequiredTSecGroupId( keepObj.getRequiredTSecGroupId() );
				Map<IGiKbTSecGrpIncPKey, IGiKbTSecGrpIncObj > mapGroupIdx = indexByGroupIdx.get( keyGroupIdx );
				if( mapGroupIdx != null ) {
					mapGroupIdx.remove( keepObj.getPKey() );
					if( mapGroupIdx.size() <= 0 ) {
						indexByGroupIdx.remove( keyGroupIdx );
					}
				}
			}

			if( indexByIncludeIdx != null ) {
				IGiKbTSecGrpIncByIncludeIdxKey keyIncludeIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGrpInc().newByIncludeIdxKey();
				keyIncludeIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyIncludeIdx.setRequiredIncludeGroupId( keepObj.getRequiredIncludeGroupId() );
				Map<IGiKbTSecGrpIncPKey, IGiKbTSecGrpIncObj > mapIncludeIdx = indexByIncludeIdx.get( keyIncludeIdx );
				if( mapIncludeIdx != null ) {
					mapIncludeIdx.remove( keepObj.getPKey() );
					if( mapIncludeIdx.size() <= 0 ) {
						indexByIncludeIdx.remove( keyIncludeIdx );
					}
				}
			}

			if( indexByUIncludeIdx != null ) {
				IGiKbTSecGrpIncByUIncludeIdxKey keyUIncludeIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGrpInc().newByUIncludeIdxKey();
				keyUIncludeIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyUIncludeIdx.setRequiredTSecGroupId( keepObj.getRequiredTSecGroupId() );
				keyUIncludeIdx.setRequiredIncludeGroupId( keepObj.getRequiredIncludeGroupId() );
				indexByUIncludeIdx.remove( keyUIncludeIdx );
			}

			keepObj.setRec( Obj.getRec() );
			// Attach new object to alternate and duplicate indexes -- PKey stay stable

			if( indexByTenantIdx != null ) {
				IGiKbTSecGrpIncByTenantIdxKey keyTenantIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGrpInc().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<IGiKbTSecGrpIncPKey, IGiKbTSecGrpIncObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByGroupIdx != null ) {
				IGiKbTSecGrpIncByGroupIdxKey keyGroupIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGrpInc().newByGroupIdxKey();
				keyGroupIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyGroupIdx.setRequiredTSecGroupId( keepObj.getRequiredTSecGroupId() );
				Map<IGiKbTSecGrpIncPKey, IGiKbTSecGrpIncObj > mapGroupIdx = indexByGroupIdx.get( keyGroupIdx );
				if( mapGroupIdx != null ) {
					mapGroupIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByIncludeIdx != null ) {
				IGiKbTSecGrpIncByIncludeIdxKey keyIncludeIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGrpInc().newByIncludeIdxKey();
				keyIncludeIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyIncludeIdx.setRequiredIncludeGroupId( keepObj.getRequiredIncludeGroupId() );
				Map<IGiKbTSecGrpIncPKey, IGiKbTSecGrpIncObj > mapIncludeIdx = indexByIncludeIdx.get( keyIncludeIdx );
				if( mapIncludeIdx != null ) {
					mapIncludeIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByUIncludeIdx != null ) {
				IGiKbTSecGrpIncByUIncludeIdxKey keyUIncludeIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGrpInc().newByUIncludeIdxKey();
				keyUIncludeIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyUIncludeIdx.setRequiredTSecGroupId( keepObj.getRequiredTSecGroupId() );
				keyUIncludeIdx.setRequiredIncludeGroupId( keepObj.getRequiredIncludeGroupId() );
				indexByUIncludeIdx.put( keyUIncludeIdx, keepObj );
			}

			if( allTSecGrpInc != null ) {
				allTSecGrpInc.put( keepObj.getPKey(), keepObj );
			}
		}
		else {
			keepObj = obj;
			keepObj.setIsNew( false );

			// Attach new object to PKey, all, alternate, and duplicate indexes
			members.put( keepObj.getPKey(), keepObj );
			if( allTSecGrpInc != null ) {
				allTSecGrpInc.put( keepObj.getPKey(), keepObj );
			}

			if( indexByTenantIdx != null ) {
				IGiKbTSecGrpIncByTenantIdxKey keyTenantIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGrpInc().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<IGiKbTSecGrpIncPKey, IGiKbTSecGrpIncObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByGroupIdx != null ) {
				IGiKbTSecGrpIncByGroupIdxKey keyGroupIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGrpInc().newByGroupIdxKey();
				keyGroupIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyGroupIdx.setRequiredTSecGroupId( keepObj.getRequiredTSecGroupId() );
				Map<IGiKbTSecGrpIncPKey, IGiKbTSecGrpIncObj > mapGroupIdx = indexByGroupIdx.get( keyGroupIdx );
				if( mapGroupIdx != null ) {
					mapGroupIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByIncludeIdx != null ) {
				IGiKbTSecGrpIncByIncludeIdxKey keyIncludeIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGrpInc().newByIncludeIdxKey();
				keyIncludeIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyIncludeIdx.setRequiredIncludeGroupId( keepObj.getRequiredIncludeGroupId() );
				Map<IGiKbTSecGrpIncPKey, IGiKbTSecGrpIncObj > mapIncludeIdx = indexByIncludeIdx.get( keyIncludeIdx );
				if( mapIncludeIdx != null ) {
					mapIncludeIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByUIncludeIdx != null ) {
				IGiKbTSecGrpIncByUIncludeIdxKey keyUIncludeIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGrpInc().newByUIncludeIdxKey();
				keyUIncludeIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyUIncludeIdx.setRequiredTSecGroupId( keepObj.getRequiredTSecGroupId() );
				keyUIncludeIdx.setRequiredIncludeGroupId( keepObj.getRequiredIncludeGroupId() );
				indexByUIncludeIdx.put( keyUIncludeIdx, keepObj );
			}

		}
		return( keepObj );
	}

	@Override
	public IGiKbTSecGrpIncObj createTSecGrpInc( IGiKbTSecGrpIncObj Obj ) {
		IGiKbTSecGrpIncObj obj = Obj;
		IGiKbTSecGrpInc rec = obj.getTSecGrpIncRec();
		schema.getGiKbBackingStore().getTableTSecGrpInc().createTSecGrpInc(
			null,
			rec );
		obj.copyRecToPKey();
		obj = obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public IGiKbTSecGrpIncObj readTSecGrpInc( IGiKbTSecGrpIncPKey pkey ) {
		return( readTSecGrpInc( pkey, false ) );
	}

	@Override
	public IGiKbTSecGrpIncObj readTSecGrpInc( IGiKbTSecGrpIncPKey pkey, boolean forceRead ) {
		IGiKbTSecGrpIncObj obj = null;
		if( ( ! forceRead ) && members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		else {
			IGiKbTSecGrpInc readRec = schema.getGiKbBackingStore().getTableTSecGrpInc().readDerivedByIdIdx( null,
						pkey.getRequiredTenantId(),
						pkey.getRequiredTSecGrpIncId() );
			if( readRec != null ) {
				obj = schema.getTSecGrpIncTableObj().newInstance();
				obj.setPKey( readRec.getPKey() );
				obj.setRec( readRec );
				obj = (IGiKbTSecGrpIncObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IGiKbTSecGrpIncObj readTSecGrpInc( long TenantId,
		long TSecGrpIncId ) {
		return( readTSecGrpInc( TenantId,
			TSecGrpIncId, false ) );
	}

	@Override
	public IGiKbTSecGrpIncObj readTSecGrpInc( long TenantId,
		long TSecGrpIncId, boolean forceRead ) {
		IGiKbTSecGrpIncObj obj = null;
		IGiKbTSecGrpInc readRec = schema.getGiKbBackingStore().getTableTSecGrpInc().readDerivedByIdIdx( null,
			TenantId,
			TSecGrpIncId );
		if( readRec != null ) {
				obj = schema.getTSecGrpIncTableObj().newInstance();
			obj.setPKey( readRec.getPKey() );
			obj.setRec( readRec );
			obj = (IGiKbTSecGrpIncObj)obj.realise();
		}
		return( obj );
	}

	@Override
	public IGiKbTSecGrpIncObj readCachedTSecGrpInc( IGiKbTSecGrpIncPKey pkey ) {
		IGiKbTSecGrpIncObj obj = null;
		if( members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		return( obj );
	}

	@Override
	public void reallyDeepDisposeTSecGrpInc( IGiKbTSecGrpIncObj obj )
	{
		final String S_ProcName = "GiKbTSecGrpIncTableObj.reallyDeepDisposeTSecGrpInc() ";
		String classCode;
		if( obj == null ) {
			return;
		}
		IGiKbTSecGrpIncPKey pkey = obj.getPKey();
		IGiKbTSecGrpIncObj existing = readCachedTSecGrpInc( pkey );
		if( existing == null ) {
			return;
		}
		members.remove( pkey );
		IGiKbTSecGrpIncByTenantIdxKey keyTenantIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGrpInc().newByTenantIdxKey();
		keyTenantIdx.setRequiredTenantId( existing.getRequiredTenantId() );

		IGiKbTSecGrpIncByGroupIdxKey keyGroupIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGrpInc().newByGroupIdxKey();
		keyGroupIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		keyGroupIdx.setRequiredTSecGroupId( existing.getRequiredTSecGroupId() );

		IGiKbTSecGrpIncByIncludeIdxKey keyIncludeIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGrpInc().newByIncludeIdxKey();
		keyIncludeIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		keyIncludeIdx.setRequiredIncludeGroupId( existing.getRequiredIncludeGroupId() );

		IGiKbTSecGrpIncByUIncludeIdxKey keyUIncludeIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGrpInc().newByUIncludeIdxKey();
		keyUIncludeIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		keyUIncludeIdx.setRequiredTSecGroupId( existing.getRequiredTSecGroupId() );
		keyUIncludeIdx.setRequiredIncludeGroupId( existing.getRequiredIncludeGroupId() );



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
	public void deepDisposeTSecGrpInc( IGiKbTSecGrpIncPKey pkey ) {
		IGiKbTSecGrpIncObj obj = readCachedTSecGrpInc( pkey );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public IGiKbTSecGrpIncObj lockTSecGrpInc( IGiKbTSecGrpIncPKey pkey ) {
		IGiKbTSecGrpIncObj locked = null;
		IGiKbTSecGrpInc lockRec = schema.getGiKbBackingStore().getTableTSecGrpInc().lockDerived( null, pkey );
		if( lockRec != null ) {
				locked = schema.getTSecGrpIncTableObj().newInstance();
			locked.setRec( lockRec );
			locked.setPKey( lockRec.getPKey() );
			locked = (IGiKbTSecGrpIncObj)locked.realise();
		}
		else {
			throw new CFCollisionDetectedException( getClass(), "lockTSecGrpInc", pkey );
		}
		return( locked );
	}

	@Override
	public List<IGiKbTSecGrpIncObj> readAllTSecGrpInc() {
		return( readAllTSecGrpInc( false ) );
	}

	@Override
	public List<IGiKbTSecGrpIncObj> readAllTSecGrpInc( boolean forceRead ) {
		final String S_ProcName = "readAllTSecGrpInc";
		if( ( allTSecGrpInc == null ) || forceRead ) {
			Map<IGiKbTSecGrpIncPKey, IGiKbTSecGrpIncObj> map = new HashMap<IGiKbTSecGrpIncPKey,IGiKbTSecGrpIncObj>();
			allTSecGrpInc = map;
			IGiKbTSecGrpInc[] recList = schema.getGiKbBackingStore().getTableTSecGrpInc().readAllDerived( null );
			IGiKbTSecGrpInc rec;
			IGiKbTSecGrpIncObj obj;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbTSecGrpIncObj realised = (IGiKbTSecGrpIncObj)obj.realise();
			}
		}
		int len = allTSecGrpInc.size();
		IGiKbTSecGrpIncObj arr[] = new IGiKbTSecGrpIncObj[len];
		Iterator<IGiKbTSecGrpIncObj> valIter = allTSecGrpInc.values().iterator();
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
		ArrayList<IGiKbTSecGrpIncObj> arrayList = new ArrayList<IGiKbTSecGrpIncObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbTSecGrpIncObj> cmp = new Comparator<IGiKbTSecGrpIncObj>() {
			@Override
			public int compare( IGiKbTSecGrpIncObj lhs, IGiKbTSecGrpIncObj rhs ) {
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
					IGiKbTSecGrpIncPKey lhsPKey = lhs.getPKey();
					IGiKbTSecGrpIncPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbTSecGrpIncObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbTSecGrpIncObj> readCachedAllTSecGrpInc() {
		final String S_ProcName = "readCachedAllTSecGrpInc";
		ArrayList<IGiKbTSecGrpIncObj> arrayList = new ArrayList<IGiKbTSecGrpIncObj>();
		if( allTSecGrpInc != null ) {
			int len = allTSecGrpInc.size();
			IGiKbTSecGrpIncObj arr[] = new IGiKbTSecGrpIncObj[len];
			Iterator<IGiKbTSecGrpIncObj> valIter = allTSecGrpInc.values().iterator();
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
		Comparator<IGiKbTSecGrpIncObj> cmp = new Comparator<IGiKbTSecGrpIncObj>() {
			public int compare( IGiKbTSecGrpIncObj lhs, IGiKbTSecGrpIncObj rhs ) {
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
					IGiKbTSecGrpIncPKey lhsPKey = lhs.getPKey();
					IGiKbTSecGrpIncPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public IGiKbTSecGrpIncObj readTSecGrpIncByIdIdx( long TenantId,
		long TSecGrpIncId )
	{
		return( readTSecGrpIncByIdIdx( TenantId,
			TSecGrpIncId,
			false ) );
	}

	@Override
	public IGiKbTSecGrpIncObj readTSecGrpIncByIdIdx( long TenantId,
		long TSecGrpIncId, boolean forceRead )
	{
		IGiKbTSecGrpIncPKey pkey = schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGrpInc().newPKey();
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredTSecGrpIncId( TSecGrpIncId );
		IGiKbTSecGrpIncObj obj = readTSecGrpInc( pkey, forceRead );
		return( obj );
	}

	@Override
	public List<IGiKbTSecGrpIncObj> readTSecGrpIncByTenantIdx( long TenantId )
	{
		return( readTSecGrpIncByTenantIdx( TenantId,
			false ) );
	}

	@Override
	public List<IGiKbTSecGrpIncObj> readTSecGrpIncByTenantIdx( long TenantId,
		boolean forceRead )
	{
		final String S_ProcName = "readTSecGrpIncByTenantIdx";
		IGiKbTSecGrpIncByTenantIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGrpInc().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		Map<IGiKbTSecGrpIncPKey, IGiKbTSecGrpIncObj> dict;
		if( indexByTenantIdx == null ) {
			indexByTenantIdx = new HashMap< IGiKbTSecGrpIncByTenantIdxKey,
				Map< IGiKbTSecGrpIncPKey, IGiKbTSecGrpIncObj > >();
		}
		if( ( ! forceRead ) && indexByTenantIdx.containsKey( key ) ) {
			dict = indexByTenantIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbTSecGrpIncPKey, IGiKbTSecGrpIncObj>();
			IGiKbTSecGrpIncObj obj;
			IGiKbTSecGrpInc[] recList = schema.getGiKbBackingStore().getTableTSecGrpInc().readDerivedByTenantIdx( null,
				TenantId );
			IGiKbTSecGrpInc rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = schema.getTSecGrpIncTableObj().newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbTSecGrpIncObj realised = (IGiKbTSecGrpIncObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByTenantIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbTSecGrpIncObj arr[] = new IGiKbTSecGrpIncObj[len];
		Iterator<IGiKbTSecGrpIncObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbTSecGrpIncObj> arrayList = new ArrayList<IGiKbTSecGrpIncObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbTSecGrpIncObj> cmp = new Comparator<IGiKbTSecGrpIncObj>() {
			@Override
			public int compare( IGiKbTSecGrpIncObj lhs, IGiKbTSecGrpIncObj rhs ) {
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
					IGiKbTSecGrpIncPKey lhsPKey = lhs.getPKey();
					IGiKbTSecGrpIncPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbTSecGrpIncObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbTSecGrpIncObj> readTSecGrpIncByGroupIdx( long TenantId,
		int TSecGroupId )
	{
		return( readTSecGrpIncByGroupIdx( TenantId,
			TSecGroupId,
			false ) );
	}

	@Override
	public List<IGiKbTSecGrpIncObj> readTSecGrpIncByGroupIdx( long TenantId,
		int TSecGroupId,
		boolean forceRead )
	{
		final String S_ProcName = "readTSecGrpIncByGroupIdx";
		IGiKbTSecGrpIncByGroupIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGrpInc().newByGroupIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredTSecGroupId( TSecGroupId );
		Map<IGiKbTSecGrpIncPKey, IGiKbTSecGrpIncObj> dict;
		if( indexByGroupIdx == null ) {
			indexByGroupIdx = new HashMap< IGiKbTSecGrpIncByGroupIdxKey,
				Map< IGiKbTSecGrpIncPKey, IGiKbTSecGrpIncObj > >();
		}
		if( ( ! forceRead ) && indexByGroupIdx.containsKey( key ) ) {
			dict = indexByGroupIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbTSecGrpIncPKey, IGiKbTSecGrpIncObj>();
			IGiKbTSecGrpIncObj obj;
			IGiKbTSecGrpInc[] recList = schema.getGiKbBackingStore().getTableTSecGrpInc().readDerivedByGroupIdx( null,
				TenantId,
				TSecGroupId );
			IGiKbTSecGrpInc rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = schema.getTSecGrpIncTableObj().newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbTSecGrpIncObj realised = (IGiKbTSecGrpIncObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByGroupIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbTSecGrpIncObj arr[] = new IGiKbTSecGrpIncObj[len];
		Iterator<IGiKbTSecGrpIncObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbTSecGrpIncObj> arrayList = new ArrayList<IGiKbTSecGrpIncObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbTSecGrpIncObj> cmp = new Comparator<IGiKbTSecGrpIncObj>() {
			@Override
			public int compare( IGiKbTSecGrpIncObj lhs, IGiKbTSecGrpIncObj rhs ) {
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
					IGiKbTSecGrpIncPKey lhsPKey = lhs.getPKey();
					IGiKbTSecGrpIncPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbTSecGrpIncObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbTSecGrpIncObj> readTSecGrpIncByIncludeIdx( long TenantId,
		int IncludeGroupId )
	{
		return( readTSecGrpIncByIncludeIdx( TenantId,
			IncludeGroupId,
			false ) );
	}

	@Override
	public List<IGiKbTSecGrpIncObj> readTSecGrpIncByIncludeIdx( long TenantId,
		int IncludeGroupId,
		boolean forceRead )
	{
		final String S_ProcName = "readTSecGrpIncByIncludeIdx";
		IGiKbTSecGrpIncByIncludeIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGrpInc().newByIncludeIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredIncludeGroupId( IncludeGroupId );
		Map<IGiKbTSecGrpIncPKey, IGiKbTSecGrpIncObj> dict;
		if( indexByIncludeIdx == null ) {
			indexByIncludeIdx = new HashMap< IGiKbTSecGrpIncByIncludeIdxKey,
				Map< IGiKbTSecGrpIncPKey, IGiKbTSecGrpIncObj > >();
		}
		if( ( ! forceRead ) && indexByIncludeIdx.containsKey( key ) ) {
			dict = indexByIncludeIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbTSecGrpIncPKey, IGiKbTSecGrpIncObj>();
			IGiKbTSecGrpIncObj obj;
			IGiKbTSecGrpInc[] recList = schema.getGiKbBackingStore().getTableTSecGrpInc().readDerivedByIncludeIdx( null,
				TenantId,
				IncludeGroupId );
			IGiKbTSecGrpInc rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = schema.getTSecGrpIncTableObj().newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbTSecGrpIncObj realised = (IGiKbTSecGrpIncObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByIncludeIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbTSecGrpIncObj arr[] = new IGiKbTSecGrpIncObj[len];
		Iterator<IGiKbTSecGrpIncObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbTSecGrpIncObj> arrayList = new ArrayList<IGiKbTSecGrpIncObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbTSecGrpIncObj> cmp = new Comparator<IGiKbTSecGrpIncObj>() {
			@Override
			public int compare( IGiKbTSecGrpIncObj lhs, IGiKbTSecGrpIncObj rhs ) {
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
					IGiKbTSecGrpIncPKey lhsPKey = lhs.getPKey();
					IGiKbTSecGrpIncPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbTSecGrpIncObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public IGiKbTSecGrpIncObj readTSecGrpIncByUIncludeIdx( long TenantId,
		int TSecGroupId,
		int IncludeGroupId )
	{
		return( readTSecGrpIncByUIncludeIdx( TenantId,
			TSecGroupId,
			IncludeGroupId,
			false ) );
	}

	@Override
	public IGiKbTSecGrpIncObj readTSecGrpIncByUIncludeIdx( long TenantId,
		int TSecGroupId,
		int IncludeGroupId, boolean forceRead )
	{
		if( indexByUIncludeIdx == null ) {
			indexByUIncludeIdx = new HashMap< IGiKbTSecGrpIncByUIncludeIdxKey,
				IGiKbTSecGrpIncObj >();
		}
		IGiKbTSecGrpIncByUIncludeIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGrpInc().newByUIncludeIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredTSecGroupId( TSecGroupId );
		key.setRequiredIncludeGroupId( IncludeGroupId );
		IGiKbTSecGrpIncObj obj = null;
		if( ( ! forceRead ) && indexByUIncludeIdx.containsKey( key ) ) {
			obj = indexByUIncludeIdx.get( key );
		}
		else {
			IGiKbTSecGrpInc rec = schema.getGiKbBackingStore().getTableTSecGrpInc().readDerivedByUIncludeIdx( null,
				TenantId,
				TSecGroupId,
				IncludeGroupId );
			if( rec != null ) {
				obj = schema.getTSecGrpIncTableObj().newInstance();
				obj.setRec( rec );
				obj.setPKey( rec.getPKey() );
				obj = (IGiKbTSecGrpIncObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IGiKbTSecGrpIncObj readCachedTSecGrpIncByIdIdx( long TenantId,
		long TSecGrpIncId )
	{
		IGiKbTSecGrpIncObj obj = null;
		IGiKbTSecGrpIncPKey pkey = schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGrpInc().newPKey();
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredTSecGrpIncId( TSecGrpIncId );
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredTSecGrpIncId( TSecGrpIncId );
		obj = readCachedTSecGrpInc( pkey );
		return( obj );
	}

	@Override
	public List<IGiKbTSecGrpIncObj> readCachedTSecGrpIncByTenantIdx( long TenantId )
	{
		final String S_ProcName = "readCachedTSecGrpIncByTenantIdx";
		IGiKbTSecGrpIncByTenantIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGrpInc().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		ArrayList<IGiKbTSecGrpIncObj> arrayList = new ArrayList<IGiKbTSecGrpIncObj>();
		if( indexByTenantIdx != null ) {
			Map<IGiKbTSecGrpIncPKey, IGiKbTSecGrpIncObj> dict;
			if( indexByTenantIdx.containsKey( key ) ) {
				dict = indexByTenantIdx.get( key );
				int len = dict.size();
				IGiKbTSecGrpIncObj arr[] = new IGiKbTSecGrpIncObj[len];
				Iterator<IGiKbTSecGrpIncObj> valIter = dict.values().iterator();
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
			IGiKbTSecGrpIncObj obj;
			Iterator<IGiKbTSecGrpIncObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbTSecGrpIncObj> cmp = new Comparator<IGiKbTSecGrpIncObj>() {
			@Override
			public int compare( IGiKbTSecGrpIncObj lhs, IGiKbTSecGrpIncObj rhs ) {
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
					IGiKbTSecGrpIncPKey lhsPKey = lhs.getPKey();
					IGiKbTSecGrpIncPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public List<IGiKbTSecGrpIncObj> readCachedTSecGrpIncByGroupIdx( long TenantId,
		int TSecGroupId )
	{
		final String S_ProcName = "readCachedTSecGrpIncByGroupIdx";
		IGiKbTSecGrpIncByGroupIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGrpInc().newByGroupIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredTSecGroupId( TSecGroupId );
		ArrayList<IGiKbTSecGrpIncObj> arrayList = new ArrayList<IGiKbTSecGrpIncObj>();
		if( indexByGroupIdx != null ) {
			Map<IGiKbTSecGrpIncPKey, IGiKbTSecGrpIncObj> dict;
			if( indexByGroupIdx.containsKey( key ) ) {
				dict = indexByGroupIdx.get( key );
				int len = dict.size();
				IGiKbTSecGrpIncObj arr[] = new IGiKbTSecGrpIncObj[len];
				Iterator<IGiKbTSecGrpIncObj> valIter = dict.values().iterator();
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
			IGiKbTSecGrpIncObj obj;
			Iterator<IGiKbTSecGrpIncObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbTSecGrpIncObj> cmp = new Comparator<IGiKbTSecGrpIncObj>() {
			@Override
			public int compare( IGiKbTSecGrpIncObj lhs, IGiKbTSecGrpIncObj rhs ) {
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
					IGiKbTSecGrpIncPKey lhsPKey = lhs.getPKey();
					IGiKbTSecGrpIncPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public List<IGiKbTSecGrpIncObj> readCachedTSecGrpIncByIncludeIdx( long TenantId,
		int IncludeGroupId )
	{
		final String S_ProcName = "readCachedTSecGrpIncByIncludeIdx";
		IGiKbTSecGrpIncByIncludeIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGrpInc().newByIncludeIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredIncludeGroupId( IncludeGroupId );
		ArrayList<IGiKbTSecGrpIncObj> arrayList = new ArrayList<IGiKbTSecGrpIncObj>();
		if( indexByIncludeIdx != null ) {
			Map<IGiKbTSecGrpIncPKey, IGiKbTSecGrpIncObj> dict;
			if( indexByIncludeIdx.containsKey( key ) ) {
				dict = indexByIncludeIdx.get( key );
				int len = dict.size();
				IGiKbTSecGrpIncObj arr[] = new IGiKbTSecGrpIncObj[len];
				Iterator<IGiKbTSecGrpIncObj> valIter = dict.values().iterator();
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
			IGiKbTSecGrpIncObj obj;
			Iterator<IGiKbTSecGrpIncObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbTSecGrpIncObj> cmp = new Comparator<IGiKbTSecGrpIncObj>() {
			@Override
			public int compare( IGiKbTSecGrpIncObj lhs, IGiKbTSecGrpIncObj rhs ) {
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
					IGiKbTSecGrpIncPKey lhsPKey = lhs.getPKey();
					IGiKbTSecGrpIncPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public IGiKbTSecGrpIncObj readCachedTSecGrpIncByUIncludeIdx( long TenantId,
		int TSecGroupId,
		int IncludeGroupId )
	{
		IGiKbTSecGrpIncObj obj = null;
		IGiKbTSecGrpIncByUIncludeIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGrpInc().newByUIncludeIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredTSecGroupId( TSecGroupId );
		key.setRequiredIncludeGroupId( IncludeGroupId );
		if( indexByUIncludeIdx != null ) {
			if( indexByUIncludeIdx.containsKey( key ) ) {
				obj = indexByUIncludeIdx.get( key );
			}
			else {
				Iterator<IGiKbTSecGrpIncObj> valIter = members.values().iterator();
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
			Iterator<IGiKbTSecGrpIncObj> valIter = members.values().iterator();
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
	public void deepDisposeTSecGrpIncByIdIdx( long TenantId,
		long TSecGrpIncId )
	{
		IGiKbTSecGrpIncObj obj = readCachedTSecGrpIncByIdIdx( TenantId,
				TSecGrpIncId );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public void deepDisposeTSecGrpIncByTenantIdx( long TenantId )
	{
		final String S_ProcName = "deepDisposeTSecGrpIncByTenantIdx";
		IGiKbTSecGrpIncObj obj;
		List<IGiKbTSecGrpIncObj> arrayList = readCachedTSecGrpIncByTenantIdx( TenantId );
		if( arrayList != null )  {
			Iterator<IGiKbTSecGrpIncObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeTSecGrpIncByGroupIdx( long TenantId,
		int TSecGroupId )
	{
		final String S_ProcName = "deepDisposeTSecGrpIncByGroupIdx";
		IGiKbTSecGrpIncObj obj;
		List<IGiKbTSecGrpIncObj> arrayList = readCachedTSecGrpIncByGroupIdx( TenantId,
				TSecGroupId );
		if( arrayList != null )  {
			Iterator<IGiKbTSecGrpIncObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeTSecGrpIncByIncludeIdx( long TenantId,
		int IncludeGroupId )
	{
		final String S_ProcName = "deepDisposeTSecGrpIncByIncludeIdx";
		IGiKbTSecGrpIncObj obj;
		List<IGiKbTSecGrpIncObj> arrayList = readCachedTSecGrpIncByIncludeIdx( TenantId,
				IncludeGroupId );
		if( arrayList != null )  {
			Iterator<IGiKbTSecGrpIncObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeTSecGrpIncByUIncludeIdx( long TenantId,
		int TSecGroupId,
		int IncludeGroupId )
	{
		IGiKbTSecGrpIncObj obj = readCachedTSecGrpIncByUIncludeIdx( TenantId,
				TSecGroupId,
				IncludeGroupId );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public IGiKbTSecGrpIncObj updateTSecGrpInc( IGiKbTSecGrpIncObj Obj ) {
		IGiKbTSecGrpIncObj obj = Obj;
		schema.getGiKbBackingStore().getTableTSecGrpInc().updateTSecGrpInc( null,
			Obj.getTSecGrpIncRec() );
		obj = (IGiKbTSecGrpIncObj)Obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public void deleteTSecGrpInc( IGiKbTSecGrpIncObj Obj ) {
		IGiKbTSecGrpIncObj obj = Obj;
		schema.getGiKbBackingStore().getTableTSecGrpInc().deleteTSecGrpInc( null,
			obj.getTSecGrpIncRec() );
		Obj.forget();
	}

	@Override
	public void deleteTSecGrpIncByIdIdx( long TenantId,
		long TSecGrpIncId )
	{
		IGiKbTSecGrpIncObj obj = readTSecGrpInc(TenantId,
				TSecGrpIncId);
		if( obj != null ) {
			IGiKbTSecGrpIncEditObj editObj = (IGiKbTSecGrpIncEditObj)obj.getEdit();
			boolean editStarted;
			if( editObj == null ) {
				editObj = (IGiKbTSecGrpIncEditObj)obj.beginEdit();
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
		deepDisposeTSecGrpIncByIdIdx( TenantId,
				TSecGrpIncId );
	}

	@Override
	public void deleteTSecGrpIncByTenantIdx( long TenantId )
	{
		IGiKbTSecGrpIncByTenantIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGrpInc().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		if( indexByTenantIdx == null ) {
			indexByTenantIdx = new HashMap< IGiKbTSecGrpIncByTenantIdxKey,
				Map< IGiKbTSecGrpIncPKey, IGiKbTSecGrpIncObj > >();
		}
		if( indexByTenantIdx.containsKey( key ) ) {
			Map<IGiKbTSecGrpIncPKey, IGiKbTSecGrpIncObj> dict = indexByTenantIdx.get( key );
			schema.getGiKbBackingStore().getTableTSecGrpInc().deleteTSecGrpIncByTenantIdx( null,
				TenantId );
			Iterator<IGiKbTSecGrpIncObj> iter = dict.values().iterator();
			IGiKbTSecGrpIncObj obj;
			List<IGiKbTSecGrpIncObj> toForget = new LinkedList<IGiKbTSecGrpIncObj>();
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
			schema.getGiKbBackingStore().getTableTSecGrpInc().deleteTSecGrpIncByTenantIdx( null,
				TenantId );
		}
		deepDisposeTSecGrpIncByTenantIdx( TenantId );
	}

	@Override
	public void deleteTSecGrpIncByGroupIdx( long TenantId,
		int TSecGroupId )
	{
		IGiKbTSecGrpIncByGroupIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGrpInc().newByGroupIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredTSecGroupId( TSecGroupId );
		if( indexByGroupIdx == null ) {
			indexByGroupIdx = new HashMap< IGiKbTSecGrpIncByGroupIdxKey,
				Map< IGiKbTSecGrpIncPKey, IGiKbTSecGrpIncObj > >();
		}
		if( indexByGroupIdx.containsKey( key ) ) {
			Map<IGiKbTSecGrpIncPKey, IGiKbTSecGrpIncObj> dict = indexByGroupIdx.get( key );
			schema.getGiKbBackingStore().getTableTSecGrpInc().deleteTSecGrpIncByGroupIdx( null,
				TenantId,
				TSecGroupId );
			Iterator<IGiKbTSecGrpIncObj> iter = dict.values().iterator();
			IGiKbTSecGrpIncObj obj;
			List<IGiKbTSecGrpIncObj> toForget = new LinkedList<IGiKbTSecGrpIncObj>();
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
			schema.getGiKbBackingStore().getTableTSecGrpInc().deleteTSecGrpIncByGroupIdx( null,
				TenantId,
				TSecGroupId );
		}
		deepDisposeTSecGrpIncByGroupIdx( TenantId,
				TSecGroupId );
	}

	@Override
	public void deleteTSecGrpIncByIncludeIdx( long TenantId,
		int IncludeGroupId )
	{
		IGiKbTSecGrpIncByIncludeIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGrpInc().newByIncludeIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredIncludeGroupId( IncludeGroupId );
		if( indexByIncludeIdx == null ) {
			indexByIncludeIdx = new HashMap< IGiKbTSecGrpIncByIncludeIdxKey,
				Map< IGiKbTSecGrpIncPKey, IGiKbTSecGrpIncObj > >();
		}
		if( indexByIncludeIdx.containsKey( key ) ) {
			Map<IGiKbTSecGrpIncPKey, IGiKbTSecGrpIncObj> dict = indexByIncludeIdx.get( key );
			schema.getGiKbBackingStore().getTableTSecGrpInc().deleteTSecGrpIncByIncludeIdx( null,
				TenantId,
				IncludeGroupId );
			Iterator<IGiKbTSecGrpIncObj> iter = dict.values().iterator();
			IGiKbTSecGrpIncObj obj;
			List<IGiKbTSecGrpIncObj> toForget = new LinkedList<IGiKbTSecGrpIncObj>();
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
			schema.getGiKbBackingStore().getTableTSecGrpInc().deleteTSecGrpIncByIncludeIdx( null,
				TenantId,
				IncludeGroupId );
		}
		deepDisposeTSecGrpIncByIncludeIdx( TenantId,
				IncludeGroupId );
	}

	@Override
	public void deleteTSecGrpIncByUIncludeIdx( long TenantId,
		int TSecGroupId,
		int IncludeGroupId )
	{
		if( indexByUIncludeIdx == null ) {
			indexByUIncludeIdx = new HashMap< IGiKbTSecGrpIncByUIncludeIdxKey,
				IGiKbTSecGrpIncObj >();
		}
		IGiKbTSecGrpIncByUIncludeIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryTSecGrpInc().newByUIncludeIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredTSecGroupId( TSecGroupId );
		key.setRequiredIncludeGroupId( IncludeGroupId );
		IGiKbTSecGrpIncObj obj = null;
		if( indexByUIncludeIdx.containsKey( key ) ) {
			obj = indexByUIncludeIdx.get( key );
			schema.getGiKbBackingStore().getTableTSecGrpInc().deleteTSecGrpIncByUIncludeIdx( null,
				TenantId,
				TSecGroupId,
				IncludeGroupId );
			obj.forget();
		}
		else {
			schema.getGiKbBackingStore().getTableTSecGrpInc().deleteTSecGrpIncByUIncludeIdx( null,
				TenantId,
				TSecGroupId,
				IncludeGroupId );
		}
		deepDisposeTSecGrpIncByUIncludeIdx( TenantId,
				TSecGroupId,
				IncludeGroupId );
	}
}
