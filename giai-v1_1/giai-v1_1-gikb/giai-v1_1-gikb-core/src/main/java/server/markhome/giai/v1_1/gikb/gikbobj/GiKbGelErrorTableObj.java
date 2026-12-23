// Description: Java 25 Table Object implementation for GelError.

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

public class GiKbGelErrorTableObj
	implements IGiKbGelErrorTableObj
{
	protected IGiKbSchemaObj schema;
	protected static int runtimeClassCode = IGiKbGelError.CLASS_CODE;
	protected static final int backingClassCode = IGiKbGelError.CLASS_CODE;
	private Map<IGiKbGelInstructionPKey, IGiKbGelErrorObj> members;
	private Map<IGiKbGelInstructionPKey, IGiKbGelErrorObj> allGelError;
	private Map< IGiKbGelInstructionByTenantIdxKey,
		Map<IGiKbGelInstructionPKey, IGiKbGelErrorObj > > indexByTenantIdx;
	private Map< IGiKbGelInstructionByGelCacheIdxKey,
		Map<IGiKbGelInstructionPKey, IGiKbGelErrorObj > > indexByGelCacheIdx;
	private Map< IGiKbGelInstructionByChainIdxKey,
		Map<IGiKbGelInstructionPKey, IGiKbGelErrorObj > > indexByChainIdx;
	public static String TABLE_NAME = "GelError";
	public static String TABLE_DBNAME = "gelerror";

	public GiKbGelErrorTableObj() {
		schema = null;
		members = new HashMap<IGiKbGelInstructionPKey, IGiKbGelErrorObj>();
		allGelError = null;
		indexByTenantIdx = null;
		indexByGelCacheIdx = null;
		indexByChainIdx = null;
	}

	public GiKbGelErrorTableObj( IGiKbSchemaObj argSchema ) {
		schema = (IGiKbSchemaObj)argSchema;
		members = new HashMap<IGiKbGelInstructionPKey, IGiKbGelErrorObj>();
		allGelError = null;
		indexByTenantIdx = null;
		indexByGelCacheIdx = null;
		indexByChainIdx = null;
	}
	
	/**
	 *	Get class code always returns the runtime class code for the objects, which is not stable until the application is done initializing and registering its objects.
	 *
	 *	@return runtime classcode
	 */ 
	@Override
	public int getClassCode() {
		return GiKbGelErrorTableObj.getRuntimeClassCode();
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
			throw new CFArgumentUnderflowException(GiKbGelErrorTableObj.class, "setRuntimeClassCode", 1, "argNewClassCode", argNewClassCode, 1);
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
		allGelError = null;
		indexByTenantIdx = null;
		indexByGelCacheIdx = null;
		indexByChainIdx = null;
		List<IGiKbGelErrorObj> toForget = new LinkedList<IGiKbGelErrorObj>();
		IGiKbGelErrorObj cur = null;
		Iterator<IGiKbGelErrorObj> iter = members.values().iterator();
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
	 *	GiKbGelErrorObj.
	 */
	@Override
	public IGiKbGelErrorObj newInstance() {
		IGiKbGelErrorObj inst = new GiKbGelErrorObj( schema );
		return( inst );
	}

	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	GiKbGelErrorObj.
	 */
	@Override
	public IGiKbGelErrorEditObj newEditInstance( IGiKbGelErrorObj orig ) {
		IGiKbGelErrorEditObj edit = new GiKbGelErrorEditObj( orig );
		return( edit );
	}

	@Override
	public IGiKbGelErrorObj realiseGelError( IGiKbGelErrorObj Obj ) {
		IGiKbGelErrorObj obj = Obj;
		IGiKbGelInstructionPKey pkey = obj.getPKey();
		IGiKbGelErrorObj keepObj = null;
		if( members.containsKey( pkey ) && ( null != members.get( pkey ) ) ) {
			IGiKbGelErrorObj existingObj = members.get( pkey );
			keepObj = existingObj;

			/*
			 *	We always rebind the data because if we're being called, some index has
			 *	been updated and is refreshing it's data, which may or may not have changed
			 */

			// Detach object from alternate and duplicate indexes, leave PKey alone

			if( indexByTenantIdx != null ) {
				IGiKbGelInstructionByTenantIdxKey keyTenantIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelErrorObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					indexByTenantIdx.remove( keyTenantIdx );
				}
			}

			if( indexByGelCacheIdx != null ) {
				IGiKbGelInstructionByGelCacheIdxKey keyGelCacheIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByGelCacheIdxKey();
				keyGelCacheIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyGelCacheIdx.setRequiredGelCacheId( keepObj.getRequiredGelCacheId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelErrorObj > mapGelCacheIdx = indexByGelCacheIdx.get( keyGelCacheIdx );
				if( mapGelCacheIdx != null ) {
					indexByGelCacheIdx.remove( keyGelCacheIdx );
				}
			}

			if( indexByChainIdx != null ) {
				IGiKbGelInstructionByChainIdxKey keyChainIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByChainIdxKey();
				keyChainIdx.setOptionalChainInstTenantId( keepObj.getOptionalChainInstTenantId() );
				keyChainIdx.setOptionalChainInstGelCacheId( keepObj.getOptionalChainInstGelCacheId() );
				keyChainIdx.setOptionalChainInstGelInstId( keepObj.getOptionalChainInstGelInstId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelErrorObj > mapChainIdx = indexByChainIdx.get( keyChainIdx );
				if( mapChainIdx != null ) {
					indexByChainIdx.remove( keyChainIdx );
				}
			}
			// Keep passing the new object because it's the one with the record
			// that the base table needs to copy to the existing object from
			// the cache.
			keepObj = (IGiKbGelErrorObj)schema.getGelBoilerplateTableObj().realiseGelBoilerplate( Obj );

			// Attach new object to alternate and duplicate indexes -- PKey stay stable

			if( indexByTenantIdx != null ) {
				IGiKbGelInstructionByTenantIdxKey keyTenantIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelErrorObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByGelCacheIdx != null ) {
				IGiKbGelInstructionByGelCacheIdxKey keyGelCacheIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByGelCacheIdxKey();
				keyGelCacheIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyGelCacheIdx.setRequiredGelCacheId( keepObj.getRequiredGelCacheId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelErrorObj > mapGelCacheIdx = indexByGelCacheIdx.get( keyGelCacheIdx );
				if( mapGelCacheIdx != null ) {
					mapGelCacheIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByChainIdx != null ) {
				IGiKbGelInstructionByChainIdxKey keyChainIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByChainIdxKey();
				keyChainIdx.setOptionalChainInstTenantId( keepObj.getOptionalChainInstTenantId() );
				keyChainIdx.setOptionalChainInstGelCacheId( keepObj.getOptionalChainInstGelCacheId() );
				keyChainIdx.setOptionalChainInstGelInstId( keepObj.getOptionalChainInstGelInstId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelErrorObj > mapChainIdx = indexByChainIdx.get( keyChainIdx );
				if( mapChainIdx != null ) {
					mapChainIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( allGelError != null ) {
				allGelError.put( keepObj.getPKey(), keepObj );
			}
		}
		else {
			keepObj = obj;
			keepObj = (IGiKbGelErrorObj)schema.getGelBoilerplateTableObj().realiseGelBoilerplate( keepObj );

			// Attach new object to PKey, all, alternate, and duplicate indexes
			members.put( keepObj.getPKey(), keepObj );
			if( allGelError != null ) {
				allGelError.put( keepObj.getPKey(), keepObj );
			}

			if( indexByTenantIdx != null ) {
				IGiKbGelInstructionByTenantIdxKey keyTenantIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelErrorObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByGelCacheIdx != null ) {
				IGiKbGelInstructionByGelCacheIdxKey keyGelCacheIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByGelCacheIdxKey();
				keyGelCacheIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyGelCacheIdx.setRequiredGelCacheId( keepObj.getRequiredGelCacheId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelErrorObj > mapGelCacheIdx = indexByGelCacheIdx.get( keyGelCacheIdx );
				if( mapGelCacheIdx != null ) {
					mapGelCacheIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByChainIdx != null ) {
				IGiKbGelInstructionByChainIdxKey keyChainIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByChainIdxKey();
				keyChainIdx.setOptionalChainInstTenantId( keepObj.getOptionalChainInstTenantId() );
				keyChainIdx.setOptionalChainInstGelCacheId( keepObj.getOptionalChainInstGelCacheId() );
				keyChainIdx.setOptionalChainInstGelInstId( keepObj.getOptionalChainInstGelInstId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelErrorObj > mapChainIdx = indexByChainIdx.get( keyChainIdx );
				if( mapChainIdx != null ) {
					mapChainIdx.put( keepObj.getPKey(), keepObj );
				}
			}

		}
		return( keepObj );
	}

	@Override
	public IGiKbGelErrorObj createGelError( IGiKbGelErrorObj Obj ) {
		IGiKbGelErrorObj obj = Obj;
		IGiKbGelError rec = obj.getGelErrorRec();
		schema.getGiKbBackingStore().getTableGelError().createGelError(
			null,
			rec );
		obj.copyRecToPKey();
		if( obj.getClassCode() == runtimeClassCode ) {
			obj = (IGiKbGelErrorObj)(obj.realise());
		}
		obj.endEdit();
		return( obj );
	}

	@Override
	public IGiKbGelErrorObj readGelError( IGiKbGelInstructionPKey pkey ) {
		return( readGelError( pkey, false ) );
	}

	@Override
	public IGiKbGelErrorObj readGelError( IGiKbGelInstructionPKey pkey, boolean forceRead ) {
		IGiKbGelErrorObj obj = null;
		if( ( ! forceRead ) && members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		else {
			IGiKbGelError readRec = schema.getGiKbBackingStore().getTableGelError().readDerivedByPIdx( null,
						pkey.getRequiredTenantId(),
						pkey.getRequiredGelCacheId(),
						pkey.getRequiredGelInstId() );
			if( readRec != null ) {
				obj = (IGiKbGelErrorObj)schema.getGelInstructionTableObj().constructByClassCode( readRec.getClassCode() );
				obj.setPKey( readRec.getPKey() );
				obj.setRec( readRec );
				obj = (IGiKbGelErrorObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IGiKbGelErrorObj readGelError( long TenantId,
		long GelCacheId,
		long GelInstId ) {
		return( readGelError( TenantId,
			GelCacheId,
			GelInstId, false ) );
	}

	@Override
	public IGiKbGelErrorObj readGelError( long TenantId,
		long GelCacheId,
		long GelInstId, boolean forceRead ) {
		IGiKbGelErrorObj obj = null;
		IGiKbGelError readRec = schema.getGiKbBackingStore().getTableGelError().readDerivedByPIdx( null,
			TenantId,
			GelCacheId,
			GelInstId );
		if( readRec != null ) {
				obj = (IGiKbGelErrorObj)schema.getGelInstructionTableObj().constructByClassCode( readRec.getClassCode() );
			obj.setPKey( readRec.getPKey() );
			obj.setRec( readRec );
			obj = (IGiKbGelErrorObj)obj.realise();
		}
		return( obj );
	}

	@Override
	public IGiKbGelErrorObj readCachedGelError( IGiKbGelInstructionPKey pkey ) {
		IGiKbGelErrorObj obj = null;
		if( members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		return( obj );
	}

	@Override
	public void reallyDeepDisposeGelError( IGiKbGelErrorObj obj )
	{
		final String S_ProcName = "GiKbGelErrorTableObj.reallyDeepDisposeGelError() ";
		String classCode;
		if( obj == null ) {
			return;
		}
		IGiKbGelInstructionPKey pkey = obj.getPKey();
		IGiKbGelErrorObj existing = readCachedGelError( pkey );
		if( existing == null ) {
			return;
		}
		members.remove( pkey );



		schema.getGelBoilerplateTableObj().reallyDeepDisposeGelBoilerplate( obj );
	}
	@Override
	public void deepDisposeGelError( IGiKbGelInstructionPKey pkey ) {
		IGiKbGelErrorObj obj = readCachedGelError( pkey );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public IGiKbGelErrorObj lockGelError( IGiKbGelInstructionPKey pkey ) {
		IGiKbGelErrorObj locked = null;
		IGiKbGelError lockRec = schema.getGiKbBackingStore().getTableGelError().lockDerived( null, pkey );
		if( lockRec != null ) {
				locked = (IGiKbGelErrorObj)schema.getGelInstructionTableObj().constructByClassCode( lockRec.getClassCode() );
			locked.setRec( lockRec );
			locked.setPKey( lockRec.getPKey() );
			locked = (IGiKbGelErrorObj)locked.realise();
		}
		else {
			throw new CFCollisionDetectedException( getClass(), "lockGelError", pkey );
		}
		return( locked );
	}

	@Override
	public List<IGiKbGelErrorObj> readAllGelError() {
		return( readAllGelError( false ) );
	}

	@Override
	public List<IGiKbGelErrorObj> readAllGelError( boolean forceRead ) {
		final String S_ProcName = "readAllGelError";
		if( ( allGelError == null ) || forceRead ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelErrorObj> map = new HashMap<IGiKbGelInstructionPKey,IGiKbGelErrorObj>();
			allGelError = map;
			IGiKbGelError[] recList = schema.getGiKbBackingStore().getTableGelError().readAllDerived( null );
			IGiKbGelError rec;
			IGiKbGelErrorObj obj;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGelErrorObj)schema.getGelInstructionTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGelErrorObj realised = (IGiKbGelErrorObj)obj.realise();
			}
		}
		int len = allGelError.size();
		IGiKbGelErrorObj arr[] = new IGiKbGelErrorObj[len];
		Iterator<IGiKbGelErrorObj> valIter = allGelError.values().iterator();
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
		ArrayList<IGiKbGelErrorObj> arrayList = new ArrayList<IGiKbGelErrorObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGelErrorObj> cmp = new Comparator<IGiKbGelErrorObj>() {
			@Override
			public int compare( IGiKbGelErrorObj lhs, IGiKbGelErrorObj rhs ) {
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
					IGiKbGelInstructionPKey lhsPKey = lhs.getPKey();
					IGiKbGelInstructionPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbGelErrorObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGelErrorObj> readCachedAllGelError() {
		final String S_ProcName = "readCachedAllGelError";
		ArrayList<IGiKbGelErrorObj> arrayList = new ArrayList<IGiKbGelErrorObj>();
		if( allGelError != null ) {
			int len = allGelError.size();
			IGiKbGelErrorObj arr[] = new IGiKbGelErrorObj[len];
			Iterator<IGiKbGelErrorObj> valIter = allGelError.values().iterator();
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
		Comparator<IGiKbGelErrorObj> cmp = new Comparator<IGiKbGelErrorObj>() {
			public int compare( IGiKbGelErrorObj lhs, IGiKbGelErrorObj rhs ) {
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
					IGiKbGelInstructionPKey lhsPKey = lhs.getPKey();
					IGiKbGelInstructionPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public IGiKbGelErrorObj readGelErrorByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		return( readGelErrorByPIdx( TenantId,
			GelCacheId,
			GelInstId,
			false ) );
	}

	@Override
	public IGiKbGelErrorObj readGelErrorByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId, boolean forceRead )
	{
		IGiKbGelInstructionPKey pkey = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newPKey();
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredGelCacheId( GelCacheId );
		pkey.setRequiredGelInstId( GelInstId );
		IGiKbGelErrorObj obj = readGelError( pkey, forceRead );
		return( obj );
	}

	@Override
	public List<IGiKbGelErrorObj> readGelErrorByTenantIdx( long TenantId )
	{
		return( readGelErrorByTenantIdx( TenantId,
			false ) );
	}

	@Override
	public List<IGiKbGelErrorObj> readGelErrorByTenantIdx( long TenantId,
		boolean forceRead )
	{
		final String S_ProcName = "readGelErrorByTenantIdx";
		IGiKbGelInstructionByTenantIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		Map<IGiKbGelInstructionPKey, IGiKbGelErrorObj> dict;
		if( indexByTenantIdx == null ) {
			indexByTenantIdx = new HashMap< IGiKbGelInstructionByTenantIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelErrorObj > >();
		}
		if( ( ! forceRead ) && indexByTenantIdx.containsKey( key ) ) {
			dict = indexByTenantIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGelInstructionPKey, IGiKbGelErrorObj>();
			IGiKbGelInstructionObj obj;
			IGiKbGelInstruction[] recList = schema.getGiKbBackingStore().getTableGelInstruction().readDerivedByTenantIdx( null,
				TenantId );
			IGiKbGelInstruction rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGelErrorObj)schema.getGelInstructionTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGelErrorObj realised = (IGiKbGelErrorObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByTenantIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGelErrorObj arr[] = new IGiKbGelErrorObj[len];
		Iterator<IGiKbGelErrorObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGelErrorObj> arrayList = new ArrayList<IGiKbGelErrorObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGelErrorObj> cmp = new Comparator<IGiKbGelErrorObj>() {
			@Override
			public int compare( IGiKbGelErrorObj lhs, IGiKbGelErrorObj rhs ) {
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
					IGiKbGelInstructionPKey lhsPKey = lhs.getPKey();
					IGiKbGelInstructionPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbGelErrorObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGelErrorObj> readGelErrorByGelCacheIdx( long TenantId,
		long GelCacheId )
	{
		return( readGelErrorByGelCacheIdx( TenantId,
			GelCacheId,
			false ) );
	}

	@Override
	public List<IGiKbGelErrorObj> readGelErrorByGelCacheIdx( long TenantId,
		long GelCacheId,
		boolean forceRead )
	{
		final String S_ProcName = "readGelErrorByGelCacheIdx";
		IGiKbGelInstructionByGelCacheIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByGelCacheIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		Map<IGiKbGelInstructionPKey, IGiKbGelErrorObj> dict;
		if( indexByGelCacheIdx == null ) {
			indexByGelCacheIdx = new HashMap< IGiKbGelInstructionByGelCacheIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelErrorObj > >();
		}
		if( ( ! forceRead ) && indexByGelCacheIdx.containsKey( key ) ) {
			dict = indexByGelCacheIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGelInstructionPKey, IGiKbGelErrorObj>();
			IGiKbGelInstructionObj obj;
			IGiKbGelInstruction[] recList = schema.getGiKbBackingStore().getTableGelInstruction().readDerivedByGelCacheIdx( null,
				TenantId,
				GelCacheId );
			IGiKbGelInstruction rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGelErrorObj)schema.getGelInstructionTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGelErrorObj realised = (IGiKbGelErrorObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByGelCacheIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGelErrorObj arr[] = new IGiKbGelErrorObj[len];
		Iterator<IGiKbGelErrorObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGelErrorObj> arrayList = new ArrayList<IGiKbGelErrorObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGelErrorObj> cmp = new Comparator<IGiKbGelErrorObj>() {
			@Override
			public int compare( IGiKbGelErrorObj lhs, IGiKbGelErrorObj rhs ) {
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
					IGiKbGelInstructionPKey lhsPKey = lhs.getPKey();
					IGiKbGelInstructionPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbGelErrorObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGelErrorObj> readGelErrorByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId )
	{
		return( readGelErrorByChainIdx( ChainInstTenantId,
			ChainInstGelCacheId,
			ChainInstGelInstId,
			false ) );
	}

	@Override
	public List<IGiKbGelErrorObj> readGelErrorByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId,
		boolean forceRead )
	{
		final String S_ProcName = "readGelErrorByChainIdx";
		IGiKbGelInstructionByChainIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByChainIdxKey();
		key.setOptionalChainInstTenantId( ChainInstTenantId );
		key.setOptionalChainInstGelCacheId( ChainInstGelCacheId );
		key.setOptionalChainInstGelInstId( ChainInstGelInstId );
		Map<IGiKbGelInstructionPKey, IGiKbGelErrorObj> dict;
		if( indexByChainIdx == null ) {
			indexByChainIdx = new HashMap< IGiKbGelInstructionByChainIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelErrorObj > >();
		}
		if( ( ! forceRead ) && indexByChainIdx.containsKey( key ) ) {
			dict = indexByChainIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGelInstructionPKey, IGiKbGelErrorObj>();
			IGiKbGelInstructionObj obj;
			IGiKbGelInstruction[] recList = schema.getGiKbBackingStore().getTableGelInstruction().readDerivedByChainIdx( null,
				ChainInstTenantId,
				ChainInstGelCacheId,
				ChainInstGelInstId );
			IGiKbGelInstruction rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGelErrorObj)schema.getGelInstructionTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGelErrorObj realised = (IGiKbGelErrorObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByChainIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGelErrorObj arr[] = new IGiKbGelErrorObj[len];
		Iterator<IGiKbGelErrorObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGelErrorObj> arrayList = new ArrayList<IGiKbGelErrorObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGelErrorObj> cmp = new Comparator<IGiKbGelErrorObj>() {
			@Override
			public int compare( IGiKbGelErrorObj lhs, IGiKbGelErrorObj rhs ) {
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
					IGiKbGelInstructionPKey lhsPKey = lhs.getPKey();
					IGiKbGelInstructionPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbGelErrorObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public IGiKbGelErrorObj readCachedGelErrorByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		IGiKbGelErrorObj obj = null;
		IGiKbGelInstructionPKey pkey = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newPKey();
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredGelCacheId( GelCacheId );
		pkey.setRequiredGelInstId( GelInstId );
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredGelCacheId( GelCacheId );
		pkey.setRequiredGelInstId( GelInstId );
		obj = readCachedGelError( pkey );
		return( obj );
	}

	@Override
	public List<IGiKbGelErrorObj> readCachedGelErrorByTenantIdx( long TenantId )
	{
		final String S_ProcName = "readCachedGelErrorByTenantIdx";
		IGiKbGelInstructionByTenantIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		ArrayList<IGiKbGelErrorObj> arrayList = new ArrayList<IGiKbGelErrorObj>();
		if( indexByTenantIdx != null ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelErrorObj> dict;
			if( indexByTenantIdx.containsKey( key ) ) {
				dict = indexByTenantIdx.get( key );
				int len = dict.size();
				IGiKbGelErrorObj arr[] = new IGiKbGelErrorObj[len];
				Iterator<IGiKbGelErrorObj> valIter = dict.values().iterator();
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
			IGiKbGelErrorObj obj;
			Iterator<IGiKbGelErrorObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGelErrorObj> cmp = new Comparator<IGiKbGelErrorObj>() {
			@Override
			public int compare( IGiKbGelErrorObj lhs, IGiKbGelErrorObj rhs ) {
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
					IGiKbGelInstructionPKey lhsPKey = lhs.getPKey();
					IGiKbGelInstructionPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public List<IGiKbGelErrorObj> readCachedGelErrorByGelCacheIdx( long TenantId,
		long GelCacheId )
	{
		final String S_ProcName = "readCachedGelErrorByGelCacheIdx";
		IGiKbGelInstructionByGelCacheIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByGelCacheIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		ArrayList<IGiKbGelErrorObj> arrayList = new ArrayList<IGiKbGelErrorObj>();
		if( indexByGelCacheIdx != null ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelErrorObj> dict;
			if( indexByGelCacheIdx.containsKey( key ) ) {
				dict = indexByGelCacheIdx.get( key );
				int len = dict.size();
				IGiKbGelErrorObj arr[] = new IGiKbGelErrorObj[len];
				Iterator<IGiKbGelErrorObj> valIter = dict.values().iterator();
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
			IGiKbGelErrorObj obj;
			Iterator<IGiKbGelErrorObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGelErrorObj> cmp = new Comparator<IGiKbGelErrorObj>() {
			@Override
			public int compare( IGiKbGelErrorObj lhs, IGiKbGelErrorObj rhs ) {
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
					IGiKbGelInstructionPKey lhsPKey = lhs.getPKey();
					IGiKbGelInstructionPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public List<IGiKbGelErrorObj> readCachedGelErrorByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId )
	{
		final String S_ProcName = "readCachedGelErrorByChainIdx";
		IGiKbGelInstructionByChainIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByChainIdxKey();
		key.setOptionalChainInstTenantId( ChainInstTenantId );
		key.setOptionalChainInstGelCacheId( ChainInstGelCacheId );
		key.setOptionalChainInstGelInstId( ChainInstGelInstId );
		ArrayList<IGiKbGelErrorObj> arrayList = new ArrayList<IGiKbGelErrorObj>();
		if( indexByChainIdx != null ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelErrorObj> dict;
			if( indexByChainIdx.containsKey( key ) ) {
				dict = indexByChainIdx.get( key );
				int len = dict.size();
				IGiKbGelErrorObj arr[] = new IGiKbGelErrorObj[len];
				Iterator<IGiKbGelErrorObj> valIter = dict.values().iterator();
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
			IGiKbGelErrorObj obj;
			Iterator<IGiKbGelErrorObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGelErrorObj> cmp = new Comparator<IGiKbGelErrorObj>() {
			@Override
			public int compare( IGiKbGelErrorObj lhs, IGiKbGelErrorObj rhs ) {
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
					IGiKbGelInstructionPKey lhsPKey = lhs.getPKey();
					IGiKbGelInstructionPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public void deepDisposeGelErrorByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		IGiKbGelErrorObj obj = readCachedGelErrorByPIdx( TenantId,
				GelCacheId,
				GelInstId );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public void deepDisposeGelErrorByTenantIdx( long TenantId )
	{
		final String S_ProcName = "deepDisposeGelErrorByTenantIdx";
		IGiKbGelErrorObj obj;
		List<IGiKbGelErrorObj> arrayList = readCachedGelErrorByTenantIdx( TenantId );
		if( arrayList != null )  {
			Iterator<IGiKbGelErrorObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGelErrorByGelCacheIdx( long TenantId,
		long GelCacheId )
	{
		final String S_ProcName = "deepDisposeGelErrorByGelCacheIdx";
		IGiKbGelErrorObj obj;
		List<IGiKbGelErrorObj> arrayList = readCachedGelErrorByGelCacheIdx( TenantId,
				GelCacheId );
		if( arrayList != null )  {
			Iterator<IGiKbGelErrorObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGelErrorByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId )
	{
		final String S_ProcName = "deepDisposeGelErrorByChainIdx";
		IGiKbGelErrorObj obj;
		List<IGiKbGelErrorObj> arrayList = readCachedGelErrorByChainIdx( ChainInstTenantId,
				ChainInstGelCacheId,
				ChainInstGelInstId );
		if( arrayList != null )  {
			Iterator<IGiKbGelErrorObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public IGiKbGelErrorObj updateGelError( IGiKbGelErrorObj Obj ) {
		IGiKbGelErrorObj obj = Obj;
		schema.getGiKbBackingStore().getTableGelError().updateGelError( null,
			Obj.getGelErrorRec() );
		if( Obj.getClassCode() == ((IGiKbSchemaObj)getSchema()).getGelErrorTableObj().getClassCode() ) {
			obj = (IGiKbGelErrorObj)Obj.realise();
		}
		obj.endEdit();
		return( obj );
	}

	@Override
	public void deleteGelError( IGiKbGelErrorObj Obj ) {
		IGiKbGelErrorObj obj = Obj;
		schema.getGiKbBackingStore().getTableGelError().deleteGelError( null,
			obj.getGelErrorRec() );
		Obj.forget();
	}

	@Override
	public void deleteGelErrorByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		IGiKbGelErrorObj obj = readGelError(TenantId,
				GelCacheId,
				GelInstId);
		if( obj != null ) {
			IGiKbGelErrorEditObj editObj = (IGiKbGelErrorEditObj)obj.getEdit();
			boolean editStarted;
			if( editObj == null ) {
				editObj = (IGiKbGelErrorEditObj)obj.beginEdit();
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
		deepDisposeGelErrorByPIdx( TenantId,
				GelCacheId,
				GelInstId );
	}

	@Override
	public void deleteGelErrorByTenantIdx( long TenantId )
	{
		IGiKbGelInstructionByTenantIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		if( indexByTenantIdx == null ) {
			indexByTenantIdx = new HashMap< IGiKbGelInstructionByTenantIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelErrorObj > >();
		}
		if( indexByTenantIdx.containsKey( key ) ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelErrorObj> dict = indexByTenantIdx.get( key );
			schema.getGiKbBackingStore().getTableGelError().deleteGelErrorByTenantIdx( null,
				TenantId );
			Iterator<IGiKbGelErrorObj> iter = dict.values().iterator();
			IGiKbGelErrorObj obj;
			List<IGiKbGelErrorObj> toForget = new LinkedList<IGiKbGelErrorObj>();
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
			schema.getGiKbBackingStore().getTableGelError().deleteGelErrorByTenantIdx( null,
				TenantId );
		}
		deepDisposeGelErrorByTenantIdx( TenantId );
	}

	@Override
	public void deleteGelErrorByGelCacheIdx( long TenantId,
		long GelCacheId )
	{
		IGiKbGelInstructionByGelCacheIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByGelCacheIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		if( indexByGelCacheIdx == null ) {
			indexByGelCacheIdx = new HashMap< IGiKbGelInstructionByGelCacheIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelErrorObj > >();
		}
		if( indexByGelCacheIdx.containsKey( key ) ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelErrorObj> dict = indexByGelCacheIdx.get( key );
			schema.getGiKbBackingStore().getTableGelError().deleteGelErrorByGelCacheIdx( null,
				TenantId,
				GelCacheId );
			Iterator<IGiKbGelErrorObj> iter = dict.values().iterator();
			IGiKbGelErrorObj obj;
			List<IGiKbGelErrorObj> toForget = new LinkedList<IGiKbGelErrorObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByGelCacheIdx.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableGelError().deleteGelErrorByGelCacheIdx( null,
				TenantId,
				GelCacheId );
		}
		deepDisposeGelErrorByGelCacheIdx( TenantId,
				GelCacheId );
	}

	@Override
	public void deleteGelErrorByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId )
	{
		IGiKbGelInstructionByChainIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByChainIdxKey();
		key.setOptionalChainInstTenantId( ChainInstTenantId );
		key.setOptionalChainInstGelCacheId( ChainInstGelCacheId );
		key.setOptionalChainInstGelInstId( ChainInstGelInstId );
		if( indexByChainIdx == null ) {
			indexByChainIdx = new HashMap< IGiKbGelInstructionByChainIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelErrorObj > >();
		}
		if( indexByChainIdx.containsKey( key ) ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelErrorObj> dict = indexByChainIdx.get( key );
			schema.getGiKbBackingStore().getTableGelError().deleteGelErrorByChainIdx( null,
				ChainInstTenantId,
				ChainInstGelCacheId,
				ChainInstGelInstId );
			Iterator<IGiKbGelErrorObj> iter = dict.values().iterator();
			IGiKbGelErrorObj obj;
			List<IGiKbGelErrorObj> toForget = new LinkedList<IGiKbGelErrorObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByChainIdx.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableGelError().deleteGelErrorByChainIdx( null,
				ChainInstTenantId,
				ChainInstGelCacheId,
				ChainInstGelInstId );
		}
		deepDisposeGelErrorByChainIdx( ChainInstTenantId,
				ChainInstGelCacheId,
				ChainInstGelInstId );
	}
}
